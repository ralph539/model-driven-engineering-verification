package PetriNet.validation;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import PetriNet.*;
import PetriNet.util.PetriNetSwitch;

/**
 * Réalise la validation d'un EObject issu de PetriNet (en théorie, d'un modèle de réseau complet).
 * Cette classe visite le modèle et utilise les caseXXX pour rediriger l'algo vers la
 * bonne méthode.
 * Attention, lorsqu'une classe est un parent il faut aller faire la visite des enfants
 * manuellement (cf. caseNoeuds typiquement).
 * 
 * @author Ralph Khairallah et Baptiste Rembert
 * @version 0.2
 */
public class PetriNetValidator extends PetriNetSwitch<Boolean> {

    /** Expression régulière qui correspond à un identifiant bien formé. */
    private static final String IDENT_REGEX = "^[A-Za-z_][A-Za-z0-9_]*$";

    /** Résultat de la validation (état interne réinitialisé à chaque nouvelle validation). */
    private ValidationResult result = null;

    /** Construire un validateur. */
    public PetriNetValidator() {}

    /**
     * Lancer la validation et compiler les résultats dans un ValidationResult.
     * Cette méthode se charge de créer un résultat de validation vide puis de
     * visiter les éléments présents dans la ressource.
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
     * Méthode appelée lorsque l'objet visité est un Noeuds (racine du réseau).
     * Cette méthode amorce aussi la visite des éléments enfants.
     */
    @Override
    public Boolean caseNoeuds(Noeuds object) {
        // Nom du réseau valide
        this.result.recordIfFailed(
            object.getName() != null && object.getName().matches(IDENT_REGEX),
            object,
            "Le nom du réseau de Petri ne respecte pas les conventions Java."
        );

        // Unicité des noms pour les places et transitions
        var placeNames = new java.util.HashSet<String>();
        var transNames = new java.util.HashSet<String>();

        for (Noeud n : object.getNoeud()) {
            if (n instanceof Places p) {
                if (p.getName() != null)
                    this.result.recordIfFailed(placeNames.add(p.getName()), p,
                        "Le nom de la place (" + p.getName() + ") n'est pas unique.");
            } else if (n instanceof Transitions t) {
                if (t.getName() != null)
                    this.result.recordIfFailed(transNames.add(t.getName()), t,
                        "Le nom de la transition (" + t.getName() + ") n'est pas unique.");
            }
            // visite récursive : uniquement pour Places et Transitions (pas pour Arcs)
            if (!(n instanceof Arcs))
                this.doSwitch(n);
        }

        // Validation explicite des arcs (pour éviter les doublons)
        object.getNoeud().stream()
            .filter(n -> n instanceof Arcs)
            .map(n -> (Arcs) n)
            .forEach(this::caseArcs);

        return null;
    }

    /**
     * Méthode appelée lorsque l'objet visité est une Place.
     */
    @Override
    public Boolean casePlaces(Places object) {
        // Doit appartenir à un Noeuds
        this.result.recordIfFailed(
            object.getNoeuds() != null,
            object,
            "La place '" + object.getName() + "' doit appartenir à un conteneur (Noeuds)."
        );

        // Nom valide
        this.result.recordIfFailed(
            object.getName() != null && object.getName().matches(IDENT_REGEX),
            object,
            "Le nom de la place est invalide."
        );

        // Jetons >= 0
        this.result.recordIfFailed(
            object.getJetons() >= 0,
            object,
            "Le nombre de jetons doit être supérieur ou égal à zéro."
        );

        // Arcs non nuls
        this.result.recordIfFailed(
            object.getArcs() != null && !object.getArcs().isEmpty(),
            object,
            "La place '" + object.getName() + "' doit être connectée à au moins un arc."
        );

        return null;
    }

    /**
     * Méthode appelée lorsque l'objet visité est une Transition.
     */
    @Override
    public Boolean caseTransitions(Transitions object) {
        // Doit appartenir à un Noeuds
        this.result.recordIfFailed(
            object.getNoeuds() != null,
            object,
            "La transition '" + object.getName() + "' doit appartenir à un conteneur (Noeuds)."
        );

        // Nom valide
        this.result.recordIfFailed(
            object.getName() != null && object.getName().matches(IDENT_REGEX),
            object,
            "Le nom de la transition est invalide."
        );

        // Arcs non nuls
        this.result.recordIfFailed(
            object.getArcs() != null && !object.getArcs().isEmpty(),
            object,
            "La transition '" + object.getName() + "' doit être connectée à au moins un arc."
        );

        return null;
    }

    /**
     * Méthode appelée lorsque l'objet visité est un Arc.
     */
    @Override
    public Boolean caseArcs(Arcs object) {
        // Doit appartenir à un Noeuds
        this.result.recordIfFailed(
            object.getNoeuds() != null,
            object,
            "L'arc '" + object.getName() + "' doit appartenir à un conteneur (Noeuds)."
        );

        // Nom valide (facultatif mais utile)
        this.result.recordIfFailed(
            object.getName() != null && object.getName().matches(IDENT_REGEX),
            object,
            "Le nom de l'arc est invalide."
        );

        // Extrémités définies
        this.result.recordIfFailed(
            object.getPlaces() != null,
            object,
            "L'arc doit être relié à une place (extrémité manquante)."
        );
        this.result.recordIfFailed(
            object.getTransitions() != null,
            object,
            "L'arc doit être relié à une transition (extrémité manquante)."
        );

        // Cohérence directionnelle
        if (object.isPlace2transition()) {
            this.result.recordIfFailed(
                object.getPlaces() != null && object.getTransitions() != null,
                object,
                "L'arc P→T doit avoir une place source et une transition cible."
            );
        } else {
            this.result.recordIfFailed(
                object.getPlaces() != null && object.getTransitions() != null,
                object,
                "L'arc T→P doit avoir une transition source et une place cible."
            );
        }

        // Envoie >= 1 (poids)
        this.result.recordIfFailed(
            object.getEnvoie() >= 1,
            object,
            "Le poids (envoie) d'un arc doit être supérieur ou égal à 1."
        );

        return null;
    }

    /**
     * Cas par défaut, lorsque l'objet visité ne correspond pas à un des autres cas.
     */
    @Override
    public Boolean defaultCase(EObject object) {
        return null;
    }
}
