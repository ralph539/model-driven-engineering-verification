/**
 */
package PetriNet;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Noeud</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link PetriNet.Noeud#getNoeuds <em>Noeuds</em>}</li>
 * </ul>
 *
 * @see PetriNet.PetriNetPackage#getNoeud()
 * @model abstract="true"
 * @generated
 */
public interface Noeud extends EObject {
	/**
	 * Returns the value of the '<em><b>Noeuds</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link PetriNet.Noeuds#getNoeud <em>Noeud</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Noeuds</em>' container reference.
	 * @see #setNoeuds(Noeuds)
	 * @see PetriNet.PetriNetPackage#getNoeud_Noeuds()
	 * @see PetriNet.Noeuds#getNoeud
	 * @model opposite="noeud" required="true" transient="false"
	 * @generated
	 */
	Noeuds getNoeuds();

	/**
	 * Sets the value of the '{@link PetriNet.Noeud#getNoeuds <em>Noeuds</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Noeuds</em>' container reference.
	 * @see #getNoeuds()
	 * @generated
	 */
	void setNoeuds(Noeuds value);

} // Noeud
