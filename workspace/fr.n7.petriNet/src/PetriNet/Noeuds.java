/**
 */
package PetriNet;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Noeuds</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link PetriNet.Noeuds#getNoeud <em>Noeud</em>}</li>
 *   <li>{@link PetriNet.Noeuds#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see PetriNet.PetriNetPackage#getNoeuds()
 * @model
 * @generated
 */
public interface Noeuds extends EObject {
	/**
	 * Returns the value of the '<em><b>Noeud</b></em>' containment reference list.
	 * The list contents are of type {@link PetriNet.Noeud}.
	 * It is bidirectional and its opposite is '{@link PetriNet.Noeud#getNoeuds <em>Noeuds</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Noeud</em>' containment reference list.
	 * @see PetriNet.PetriNetPackage#getNoeuds_Noeud()
	 * @see PetriNet.Noeud#getNoeuds
	 * @model opposite="noeuds" containment="true"
	 * @generated
	 */
	EList<Noeud> getNoeud();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see PetriNet.PetriNetPackage#getNoeuds_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link PetriNet.Noeuds#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

} // Noeuds
