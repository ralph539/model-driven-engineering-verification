/**
 */
package PetriNet;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transitions</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link PetriNet.Transitions#getArcs <em>Arcs</em>}</li>
 *   <li>{@link PetriNet.Transitions#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see PetriNet.PetriNetPackage#getTransitions()
 * @model
 * @generated
 */
public interface Transitions extends Noeud {
	/**
	 * Returns the value of the '<em><b>Arcs</b></em>' reference list.
	 * The list contents are of type {@link PetriNet.Arcs}.
	 * It is bidirectional and its opposite is '{@link PetriNet.Arcs#getTransitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Arcs</em>' reference list.
	 * @see PetriNet.PetriNetPackage#getTransitions_Arcs()
	 * @see PetriNet.Arcs#getTransitions
	 * @model opposite="transitions"
	 * @generated
	 */
	EList<Arcs> getArcs();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see PetriNet.PetriNetPackage#getTransitions_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link PetriNet.Transitions#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

} // Transitions
