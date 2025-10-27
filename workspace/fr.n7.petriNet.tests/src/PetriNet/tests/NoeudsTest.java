/**
 */
package PetriNet.tests;

import PetriNet.Noeuds;
import PetriNet.PetriNetFactory;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Noeuds</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class NoeudsTest extends TestCase {

	/**
	 * The fixture for this Noeuds test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Noeuds fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(NoeudsTest.class);
	}

	/**
	 * Constructs a new Noeuds test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NoeudsTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Noeuds test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Noeuds fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Noeuds test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Noeuds getFixture() {
		return fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(PetriNetFactory.eINSTANCE.createNoeuds());
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#tearDown()
	 * @generated
	 */
	@Override
	protected void tearDown() throws Exception {
		setFixture(null);
	}

} //NoeudsTest
