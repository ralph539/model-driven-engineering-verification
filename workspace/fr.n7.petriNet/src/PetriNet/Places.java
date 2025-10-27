/**
 */
package PetriNet;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Places</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link PetriNet.Places#getJetons <em>Jetons</em>}</li>
 *   <li>{@link PetriNet.Places#getArcs <em>Arcs</em>}</li>
 *   <li>{@link PetriNet.Places#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see PetriNet.PetriNetPackage#getPlaces()
 * @model
 * @generated
 */
public interface Places extends Noeud {
	/**
	 * Returns the value of the '<em><b>Jetons</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Jetons</em>' attribute.
	 * @see #setJetons(int)
	 * @see PetriNet.PetriNetPackage#getPlaces_Jetons()
	 * @model required="true"
	 * @generated
	 */
	int getJetons();

	/**
	 * Sets the value of the '{@link PetriNet.Places#getJetons <em>Jetons</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Jetons</em>' attribute.
	 * @see #getJetons()
	 * @generated
	 */
	void setJetons(int value);

	/**
	 * Returns the value of the '<em><b>Arcs</b></em>' reference list.
	 * The list contents are of type {@link PetriNet.Arcs}.
	 * It is bidirectional and its opposite is '{@link PetriNet.Arcs#getPlaces <em>Places</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Arcs</em>' reference list.
	 * @see PetriNet.PetriNetPackage#getPlaces_Arcs()
	 * @see PetriNet.Arcs#getPlaces
	 * @model opposite="places" required="true"
	 * @generated
	 */
	EList<Arcs> getArcs();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see PetriNet.PetriNetPackage#getPlaces_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link PetriNet.Places#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

} // Places
