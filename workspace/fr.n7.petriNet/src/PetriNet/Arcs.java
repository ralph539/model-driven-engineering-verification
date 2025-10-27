/**
 */
package PetriNet;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Arcs</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link PetriNet.Arcs#getPlaces <em>Places</em>}</li>
 *   <li>{@link PetriNet.Arcs#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link PetriNet.Arcs#getName <em>Name</em>}</li>
 *   <li>{@link PetriNet.Arcs#isReadArc <em>Read Arc</em>}</li>
 *   <li>{@link PetriNet.Arcs#isPlace2transition <em>Place2transition</em>}</li>
 *   <li>{@link PetriNet.Arcs#getEnvoie <em>Envoie</em>}</li>
 * </ul>
 *
 * @see PetriNet.PetriNetPackage#getArcs()
 * @model
 * @generated
 */
public interface Arcs extends Noeud {
	/**
	 * Returns the value of the '<em><b>Places</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link PetriNet.Places#getArcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Places</em>' reference.
	 * @see #setPlaces(Places)
	 * @see PetriNet.PetriNetPackage#getArcs_Places()
	 * @see PetriNet.Places#getArcs
	 * @model opposite="arcs" required="true"
	 * @generated
	 */
	Places getPlaces();

	/**
	 * Sets the value of the '{@link PetriNet.Arcs#getPlaces <em>Places</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Places</em>' reference.
	 * @see #getPlaces()
	 * @generated
	 */
	void setPlaces(Places value);

	/**
	 * Returns the value of the '<em><b>Transitions</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link PetriNet.Transitions#getArcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transitions</em>' reference.
	 * @see #setTransitions(Transitions)
	 * @see PetriNet.PetriNetPackage#getArcs_Transitions()
	 * @see PetriNet.Transitions#getArcs
	 * @model opposite="arcs" required="true"
	 * @generated
	 */
	Transitions getTransitions();

	/**
	 * Sets the value of the '{@link PetriNet.Arcs#getTransitions <em>Transitions</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transitions</em>' reference.
	 * @see #getTransitions()
	 * @generated
	 */
	void setTransitions(Transitions value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see PetriNet.PetriNetPackage#getArcs_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link PetriNet.Arcs#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Read Arc</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Read Arc</em>' attribute.
	 * @see #setReadArc(boolean)
	 * @see PetriNet.PetriNetPackage#getArcs_ReadArc()
	 * @model required="true"
	 * @generated
	 */
	boolean isReadArc();

	/**
	 * Sets the value of the '{@link PetriNet.Arcs#isReadArc <em>Read Arc</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Read Arc</em>' attribute.
	 * @see #isReadArc()
	 * @generated
	 */
	void setReadArc(boolean value);

	/**
	 * Returns the value of the '<em><b>Place2transition</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Place2transition</em>' attribute.
	 * @see #setPlace2transition(boolean)
	 * @see PetriNet.PetriNetPackage#getArcs_Place2transition()
	 * @model default="false" required="true"
	 * @generated
	 */
	boolean isPlace2transition();

	/**
	 * Sets the value of the '{@link PetriNet.Arcs#isPlace2transition <em>Place2transition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Place2transition</em>' attribute.
	 * @see #isPlace2transition()
	 * @generated
	 */
	void setPlace2transition(boolean value);

	/**
	 * Returns the value of the '<em><b>Envoie</b></em>' attribute.
	 * The default value is <code>"1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Envoie</em>' attribute.
	 * @see #setEnvoie(int)
	 * @see PetriNet.PetriNetPackage#getArcs_Envoie()
	 * @model default="1" required="true"
	 * @generated
	 */
	int getEnvoie();

	/**
	 * Sets the value of the '{@link PetriNet.Arcs#getEnvoie <em>Envoie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Envoie</em>' attribute.
	 * @see #getEnvoie()
	 * @generated
	 */
	void setEnvoie(int value);

} // Arcs
