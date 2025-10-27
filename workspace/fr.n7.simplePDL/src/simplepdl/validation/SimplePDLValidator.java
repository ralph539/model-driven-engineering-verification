package simplepdl.validation;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import simplepdl.Ressources;
import simplepdl.Guidance;
import simplepdl.ProcessElement;
import simplepdl.SimplepdlPackage;
import simplepdl.WorkDefinition;
import simplepdl.WorkSequence;
import simplepdl.Consommateur;

import simplepdl.util.SimplepdlSwitch;

/**
 * Réalise la validation d'un EObject issu de SimplePDL (en théorie, d'un process).
 * Cet classe visite le modèle et utilise les caseXXX pour rediriger l'algo vers la
 * bonne méthode.
 * Attention, lorsqu'une classe est un parent il faut aller faire la visite des enfants
 * manuellement (cf. caseProcess typiquement).
 * 
 * La classe Switch exige un paramètre de généricité (et gère une partie de la visite à
 * base de comparaison à null). Ici le paramètre est un booléen mais en réalité on ne
 * s'en sert pas...
 * 
 * @author Guillaume Dupont
 * @version 0.1
 */
public class SimplePDLValidator extends SimplepdlSwitch<Boolean> {
	/**
	 * Expression régulière qui correspond à un identifiant bien formé.
	 */
	private static final String IDENT_REGEX = "^[A-Za-z_][A-Za-z0-9_]*$";
	
	/**
	 * Résultat de la validation (état interne réinitialisé à chaque nouvelle validation).
	 */
	private ValidationResult result = null;
	
	/**
	 * Construire un validateur
	 */
	public SimplePDLValidator() {}
	
	/**
	 * Lancer la validation et compiler les résultats dans un ValidationResult.
	 * Cette méthode se charge de créer un résultat de validation vide puis de
	 *  visiter les process présents dans la ressource.
	 * @param resource resource à valider
	 * @return résultat de validation
	 */
	public ValidationResult validate(Resource resource) {
		this.result = new ValidationResult();
		
		for (EObject object : resource.getContents()) {
			this.doSwitch(object);
		}
		
		return this.result;
	}


	/**
	 * Méthode appelée lorsque l'objet visité est un Process.
	 * Cet méthode amorce aussi la visite des éléments enfants.
	 * @param object élément visité
	 * @return résultat de validation (null ici, ce qui permet de poursuivre la visite
	 * vers les classes parentes, le cas échéant)
	 */
	@Override
	public Boolean caseProcess(simplepdl.Process object) {
		// Contraintes sur process
		this.result.recordIfFailed(
				object.getName() != null && object.getName().matches(IDENT_REGEX), 
				object, 
				"Le nom du process ne respecte pas les conventions Java");
		
		// Visite
		for (ProcessElement pe : object.getProcessElements()) {
			this.doSwitch(pe);
		}
		
		return null;
	}

	/**
	 * Méthode appelée lorsque l'objet visité est un ProcessElement (ou un sous type).
	 * @param object élément visité
	 * @return résultat de validation (null ici, ce qui permet de poursuivre la visite
	 * vers les classes parentes, le cas échéant)
	 */
	@Override
	public Boolean caseProcessElement(ProcessElement object) {
		return null;
	}

	/**
	 * Méthode appelée lorsque l'objet visité est une WorkDefinition.
	 * @param object élément visité
	 * @return résultat de validation (null ici, ce qui permet de poursuivre la visite
	 * vers les classes parentes, le cas échéant)
	 */
	@Override
	public Boolean caseWorkDefinition(WorkDefinition object) {
	    // Nom non nul, conforme et d'au moins 2 caractères
	    this.result.recordIfFailed(
	        object.getName() != null 
	        && !object.getName().isBlank()
	        && object.getName().matches(IDENT_REGEX)
	        && object.getName().length() >= 2,
	        object,
	        "Le nom de l'activité doit comporter au moins deux caractères et respecter les conventions Java."
	    );

	    // Unicité (seulement si le nom est valide)
	    if (object.getName() != null && !object.getName().isBlank()) {
	        this.result.recordIfFailed(
	            object.getProcess().getProcessElements().stream()
	                .filter(p -> p.eClass().getClassifierID() == SimplepdlPackage.WORK_DEFINITION)
	                .allMatch(pe -> (pe.equals(object) 
	                    || !((WorkDefinition) pe).getName().equals(object.getName()))),
	            object,
	            "Le nom de l'activité (" + object.getName() + ") n'est pas unique."
	        );
	    }

	    return null;
	}

	
	/**
	 * Méthode appelée lorsque l'objet visité est une Ressources.
	 * @param object élément visité
	 * @return résultat de validation (null ici, ce qui permet de poursuivre la visite
	 * vers les classes parentes, le cas échéant)
	 */
	@Override
    public Boolean caseRessources(Ressources object) {
        // Nom valide
        this.result.recordIfFailed(
                object.getName() != null && object.getName().matches(IDENT_REGEX),
                object,
                "Le nom de la ressource (" + object.getName() + ") est invalide."
        );

        // Quantité > 0
        this.result.recordIfFailed(
                object.getQuantite() > 0,
                object,
                "La ressource '" + object.getName() + "' doit avoir une quantité strictement positive."
        );

        // Lien vers consommateur(s)
        if (object.getConsommateur() != null && !object.getConsommateur().isEmpty()) {
            for (Consommateur c : object.getConsommateur()) {
                this.doSwitch(c);
            }
        }

        return null;
    }




	/**
	 * Méthode appelée lorsque l'objet visité est une WorkSequence.
	 * @param object élément visité
	 * @return résultat de validation (null ici, ce qui permet de poursuivre la visite
	 * vers les classes parentes, le cas échéant)
	 */
	@Override
	public Boolean caseWorkSequence(WorkSequence object) {
	    // Vérifie que predecessor et successor existent
	    this.result.recordIfFailed(
	        object.getPredecessor() != null,
	        object,
	        "La WorkSequence doit avoir un prédécesseur défini."
	    );

	    this.result.recordIfFailed(
	        object.getSuccessor() != null,
	        object,
	        "La WorkSequence doit avoir un successeur défini."
	    );

	    // Vérifie que la dépendance ne relie pas une activité à elle-même
	    if (object.getPredecessor() != null && object.getSuccessor() != null) {
	        this.result.recordIfFailed(
	            !object.getPredecessor().equals(object.getSuccessor()),
	            object,
	            "La dépendance relie l'activité " + object.getPredecessor().getName() + " à elle-même."
	        );
	    }

	    // Vérifie qu’il n’y a pas deux dépendances identiques entre mêmes activités
	    boolean uniqueDependency = object.getPredecessor() != null && object.getSuccessor() != null &&
	        object.getPredecessor().getProcess().getProcessElements().stream()
	            .filter(p -> p.eClass().getClassifierID() == SimplepdlPackage.WORK_SEQUENCE)
	            .map(p -> (WorkSequence) p)
	            .filter(ws -> !ws.equals(object))
	            .noneMatch(ws ->
	                ws.getPredecessor() != null &&
	                ws.getSuccessor() != null &&
	                ws.getPredecessor().equals(object.getPredecessor()) &&
	                ws.getSuccessor().equals(object.getSuccessor()) &&
	                ws.getLinkType() == object.getLinkType()
	            );

	    this.result.recordIfFailed(
	        uniqueDependency,
	        object,
	        "Deux dépendances de même type entre "
	        + (object.getPredecessor() != null ? object.getPredecessor().getName() : "??")
	        + " et "
	        + (object.getSuccessor() != null ? object.getSuccessor().getName() : "??")
	        + " sont interdites."
	    );

	    return null;
	}


	/**
	 * Méthode appelée lorsque l'objet visité est une Guidance.
	 * @param object élément visité
	 * @return résultat de validation (null ici, ce qui permet de poursuivre la visite
	 * vers les classes parentes, le cas échéant)
	 */
	@Override
	public Boolean caseGuidance(Guidance object) {
	    this.result.recordIfFailed(
	        object.getName() != null && !object.getName().isBlank(),
	        object,
	        "La guidance doit avoir un nom non vide."
	    );
	    return null;
	}
	
	/**
	 * Méthode appelée lorsque l'objet visité est un Consommateur.
	 * @param object élément visité
	 * @return résultat de validation (null ici, ce qui permet de poursuivre la visite
	 * vers les classes parentes, le cas échéant)
	 */
	 @Override
	    public Boolean caseConsommateur(Consommateur object) {
	        // Lien obligatoire avec ressource
	        this.result.recordIfFailed(
	                object.getRessources() != null,
	                object,
	                "Le consommateur doit être lié à une ressource."
	        );

	        // Lien obligatoire avec activité
	        this.result.recordIfFailed(
	                object.getWorkdefinition() != null,
	                object,
	                "Le consommateur doit être lié à une activité (WorkDefinition)."
	        );

	        // Consommation > 0
	        this.result.recordIfFailed(
	                object.getConsommation() > 0,
	                object,
	                "La consommation doit être strictement positive."
	        );

	        // Consommation ≤ quantité disponible
	        if (object.getRessources() != null) {
	            this.result.recordIfFailed(
	                    object.getConsommation() <= object.getRessources().getQuantite(),
	                    object,
	                    "La consommation (" + object.getConsommation() + ") dépasse la quantité disponible (" + object.getRessources().getQuantite() + ")."
	            );
	        }

	        return null;
	    }



	/**
	 * Cas par défaut, lorsque l'objet visité ne correspond pas à un des autres cas.
	 * Cette méthode est aussi appelée lorsqu'une méthode renvoie null (comme une sorte de
	 * fallback).
	 * On pourrait implémenter le switch différemment, en ne renvoyant null dans les autres
	 * méthodes que si la contrainte ne sert à rien, et se servir de cette méthode pour
	 * identifier les éléments étrangers (qui de toute façon ne doivent pas exister).
	 * C'est aussi la méthode appelée si on ne redéfini pas un des caseXXX.
	 * @param object objet visité
	 * @return résultat, null ici
	 */
	@Override
	public Boolean defaultCase(EObject object) {
		return null;
	}
	
	
}
