/**
 */
package simplepdl;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Consommateur</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link simplepdl.Consommateur#getConsommation <em>Consommation</em>}</li>
 *   <li>{@link simplepdl.Consommateur#getRessources <em>Ressources</em>}</li>
 *   <li>{@link simplepdl.Consommateur#getWorkdefinition <em>Workdefinition</em>}</li>
 *   <li>{@link simplepdl.Consommateur#isConsomme <em>Consomme</em>}</li>
 * </ul>
 *
 * @see simplepdl.SimplepdlPackage#getConsommateur()
 * @model
 * @generated
 */
public interface Consommateur extends ProcessElement {
	/**
	 * Returns the value of the '<em><b>Consommation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Consommation</em>' attribute.
	 * @see #setConsommation(int)
	 * @see simplepdl.SimplepdlPackage#getConsommateur_Consommation()
	 * @model required="true"
	 * @generated
	 */
	int getConsommation();

	/**
	 * Sets the value of the '{@link simplepdl.Consommateur#getConsommation <em>Consommation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Consommation</em>' attribute.
	 * @see #getConsommation()
	 * @generated
	 */
	void setConsommation(int value);

	/**
	 * Returns the value of the '<em><b>Ressources</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link simplepdl.Ressources#getConsommateur <em>Consommateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ressources</em>' reference.
	 * @see #setRessources(Ressources)
	 * @see simplepdl.SimplepdlPackage#getConsommateur_Ressources()
	 * @see simplepdl.Ressources#getConsommateur
	 * @model opposite="consommateur" required="true"
	 * @generated
	 */
	Ressources getRessources();

	/**
	 * Sets the value of the '{@link simplepdl.Consommateur#getRessources <em>Ressources</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ressources</em>' reference.
	 * @see #getRessources()
	 * @generated
	 */
	void setRessources(Ressources value);

	/**
	 * Returns the value of the '<em><b>Workdefinition</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link simplepdl.WorkDefinition#getConsommateur <em>Consommateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Workdefinition</em>' reference.
	 * @see #setWorkdefinition(WorkDefinition)
	 * @see simplepdl.SimplepdlPackage#getConsommateur_Workdefinition()
	 * @see simplepdl.WorkDefinition#getConsommateur
	 * @model opposite="consommateur" required="true"
	 * @generated
	 */
	WorkDefinition getWorkdefinition();

	/**
	 * Sets the value of the '{@link simplepdl.Consommateur#getWorkdefinition <em>Workdefinition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Workdefinition</em>' reference.
	 * @see #getWorkdefinition()
	 * @generated
	 */
	void setWorkdefinition(WorkDefinition value);

	/**
	 * Returns the value of the '<em><b>Consomme</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Consomme</em>' attribute.
	 * @see #setConsomme(boolean)
	 * @see simplepdl.SimplepdlPackage#getConsommateur_Consomme()
	 * @model
	 * @generated
	 */
	boolean isConsomme();

	/**
	 * Sets the value of the '{@link simplepdl.Consommateur#isConsomme <em>Consomme</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Consomme</em>' attribute.
	 * @see #isConsomme()
	 * @generated
	 */
	void setConsomme(boolean value);

} // Consommateur
