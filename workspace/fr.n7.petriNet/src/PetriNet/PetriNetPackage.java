/**
 */
package PetriNet;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see PetriNet.PetriNetFactory
 * @model kind="package"
 * @generated
 */
public interface PetriNetPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "PetriNet";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://PetriNet";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "PetriNet";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	PetriNetPackage eINSTANCE = PetriNet.impl.PetriNetPackageImpl.init();

	/**
	 * The meta object id for the '{@link PetriNet.impl.NoeudImpl <em>Noeud</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see PetriNet.impl.NoeudImpl
	 * @see PetriNet.impl.PetriNetPackageImpl#getNoeud()
	 * @generated
	 */
	int NOEUD = 3;

	/**
	 * The feature id for the '<em><b>Noeuds</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOEUD__NOEUDS = 0;

	/**
	 * The number of structural features of the '<em>Noeud</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOEUD_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Noeud</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOEUD_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link PetriNet.impl.ArcsImpl <em>Arcs</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see PetriNet.impl.ArcsImpl
	 * @see PetriNet.impl.PetriNetPackageImpl#getArcs()
	 * @generated
	 */
	int ARCS = 0;

	/**
	 * The feature id for the '<em><b>Noeuds</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__NOEUDS = NOEUD__NOEUDS;

	/**
	 * The feature id for the '<em><b>Places</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__PLACES = NOEUD_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Transitions</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__TRANSITIONS = NOEUD_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__NAME = NOEUD_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Read Arc</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__READ_ARC = NOEUD_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Place2transition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__PLACE2TRANSITION = NOEUD_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Envoie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__ENVOIE = NOEUD_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Arcs</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS_FEATURE_COUNT = NOEUD_FEATURE_COUNT + 6;

	/**
	 * The number of operations of the '<em>Arcs</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS_OPERATION_COUNT = NOEUD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link PetriNet.impl.PlacesImpl <em>Places</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see PetriNet.impl.PlacesImpl
	 * @see PetriNet.impl.PetriNetPackageImpl#getPlaces()
	 * @generated
	 */
	int PLACES = 1;

	/**
	 * The feature id for the '<em><b>Noeuds</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__NOEUDS = NOEUD__NOEUDS;

	/**
	 * The feature id for the '<em><b>Jetons</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__JETONS = NOEUD_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Arcs</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__ARCS = NOEUD_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__NAME = NOEUD_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Places</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES_FEATURE_COUNT = NOEUD_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Places</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES_OPERATION_COUNT = NOEUD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link PetriNet.impl.TransitionsImpl <em>Transitions</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see PetriNet.impl.TransitionsImpl
	 * @see PetriNet.impl.PetriNetPackageImpl#getTransitions()
	 * @generated
	 */
	int TRANSITIONS = 2;

	/**
	 * The feature id for the '<em><b>Noeuds</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS__NOEUDS = NOEUD__NOEUDS;

	/**
	 * The feature id for the '<em><b>Arcs</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS__ARCS = NOEUD_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS__NAME = NOEUD_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Transitions</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS_FEATURE_COUNT = NOEUD_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Transitions</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS_OPERATION_COUNT = NOEUD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link PetriNet.impl.NoeudsImpl <em>Noeuds</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see PetriNet.impl.NoeudsImpl
	 * @see PetriNet.impl.PetriNetPackageImpl#getNoeuds()
	 * @generated
	 */
	int NOEUDS = 4;

	/**
	 * The feature id for the '<em><b>Noeud</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOEUDS__NOEUD = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOEUDS__NAME = 1;

	/**
	 * The number of structural features of the '<em>Noeuds</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOEUDS_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Noeuds</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOEUDS_OPERATION_COUNT = 0;


	/**
	 * Returns the meta object for class '{@link PetriNet.Arcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Arcs</em>'.
	 * @see PetriNet.Arcs
	 * @generated
	 */
	EClass getArcs();

	/**
	 * Returns the meta object for the reference '{@link PetriNet.Arcs#getPlaces <em>Places</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Places</em>'.
	 * @see PetriNet.Arcs#getPlaces()
	 * @see #getArcs()
	 * @generated
	 */
	EReference getArcs_Places();

	/**
	 * Returns the meta object for the reference '{@link PetriNet.Arcs#getTransitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Transitions</em>'.
	 * @see PetriNet.Arcs#getTransitions()
	 * @see #getArcs()
	 * @generated
	 */
	EReference getArcs_Transitions();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Arcs#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see PetriNet.Arcs#getName()
	 * @see #getArcs()
	 * @generated
	 */
	EAttribute getArcs_Name();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Arcs#isReadArc <em>Read Arc</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Read Arc</em>'.
	 * @see PetriNet.Arcs#isReadArc()
	 * @see #getArcs()
	 * @generated
	 */
	EAttribute getArcs_ReadArc();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Arcs#isPlace2transition <em>Place2transition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Place2transition</em>'.
	 * @see PetriNet.Arcs#isPlace2transition()
	 * @see #getArcs()
	 * @generated
	 */
	EAttribute getArcs_Place2transition();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Arcs#getEnvoie <em>Envoie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Envoie</em>'.
	 * @see PetriNet.Arcs#getEnvoie()
	 * @see #getArcs()
	 * @generated
	 */
	EAttribute getArcs_Envoie();

	/**
	 * Returns the meta object for class '{@link PetriNet.Places <em>Places</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Places</em>'.
	 * @see PetriNet.Places
	 * @generated
	 */
	EClass getPlaces();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Places#getJetons <em>Jetons</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Jetons</em>'.
	 * @see PetriNet.Places#getJetons()
	 * @see #getPlaces()
	 * @generated
	 */
	EAttribute getPlaces_Jetons();

	/**
	 * Returns the meta object for the reference list '{@link PetriNet.Places#getArcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Arcs</em>'.
	 * @see PetriNet.Places#getArcs()
	 * @see #getPlaces()
	 * @generated
	 */
	EReference getPlaces_Arcs();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Places#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see PetriNet.Places#getName()
	 * @see #getPlaces()
	 * @generated
	 */
	EAttribute getPlaces_Name();

	/**
	 * Returns the meta object for class '{@link PetriNet.Transitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transitions</em>'.
	 * @see PetriNet.Transitions
	 * @generated
	 */
	EClass getTransitions();

	/**
	 * Returns the meta object for the reference list '{@link PetriNet.Transitions#getArcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Arcs</em>'.
	 * @see PetriNet.Transitions#getArcs()
	 * @see #getTransitions()
	 * @generated
	 */
	EReference getTransitions_Arcs();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Transitions#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see PetriNet.Transitions#getName()
	 * @see #getTransitions()
	 * @generated
	 */
	EAttribute getTransitions_Name();

	/**
	 * Returns the meta object for class '{@link PetriNet.Noeud <em>Noeud</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Noeud</em>'.
	 * @see PetriNet.Noeud
	 * @generated
	 */
	EClass getNoeud();

	/**
	 * Returns the meta object for the container reference '{@link PetriNet.Noeud#getNoeuds <em>Noeuds</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Noeuds</em>'.
	 * @see PetriNet.Noeud#getNoeuds()
	 * @see #getNoeud()
	 * @generated
	 */
	EReference getNoeud_Noeuds();

	/**
	 * Returns the meta object for class '{@link PetriNet.Noeuds <em>Noeuds</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Noeuds</em>'.
	 * @see PetriNet.Noeuds
	 * @generated
	 */
	EClass getNoeuds();

	/**
	 * Returns the meta object for the containment reference list '{@link PetriNet.Noeuds#getNoeud <em>Noeud</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Noeud</em>'.
	 * @see PetriNet.Noeuds#getNoeud()
	 * @see #getNoeuds()
	 * @generated
	 */
	EReference getNoeuds_Noeud();

	/**
	 * Returns the meta object for the attribute '{@link PetriNet.Noeuds#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see PetriNet.Noeuds#getName()
	 * @see #getNoeuds()
	 * @generated
	 */
	EAttribute getNoeuds_Name();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	PetriNetFactory getPetriNetFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link PetriNet.impl.ArcsImpl <em>Arcs</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see PetriNet.impl.ArcsImpl
		 * @see PetriNet.impl.PetriNetPackageImpl#getArcs()
		 * @generated
		 */
		EClass ARCS = eINSTANCE.getArcs();

		/**
		 * The meta object literal for the '<em><b>Places</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ARCS__PLACES = eINSTANCE.getArcs_Places();

		/**
		 * The meta object literal for the '<em><b>Transitions</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ARCS__TRANSITIONS = eINSTANCE.getArcs_Transitions();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARCS__NAME = eINSTANCE.getArcs_Name();

		/**
		 * The meta object literal for the '<em><b>Read Arc</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARCS__READ_ARC = eINSTANCE.getArcs_ReadArc();

		/**
		 * The meta object literal for the '<em><b>Place2transition</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARCS__PLACE2TRANSITION = eINSTANCE.getArcs_Place2transition();

		/**
		 * The meta object literal for the '<em><b>Envoie</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARCS__ENVOIE = eINSTANCE.getArcs_Envoie();

		/**
		 * The meta object literal for the '{@link PetriNet.impl.PlacesImpl <em>Places</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see PetriNet.impl.PlacesImpl
		 * @see PetriNet.impl.PetriNetPackageImpl#getPlaces()
		 * @generated
		 */
		EClass PLACES = eINSTANCE.getPlaces();

		/**
		 * The meta object literal for the '<em><b>Jetons</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PLACES__JETONS = eINSTANCE.getPlaces_Jetons();

		/**
		 * The meta object literal for the '<em><b>Arcs</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PLACES__ARCS = eINSTANCE.getPlaces_Arcs();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PLACES__NAME = eINSTANCE.getPlaces_Name();

		/**
		 * The meta object literal for the '{@link PetriNet.impl.TransitionsImpl <em>Transitions</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see PetriNet.impl.TransitionsImpl
		 * @see PetriNet.impl.PetriNetPackageImpl#getTransitions()
		 * @generated
		 */
		EClass TRANSITIONS = eINSTANCE.getTransitions();

		/**
		 * The meta object literal for the '<em><b>Arcs</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSITIONS__ARCS = eINSTANCE.getTransitions_Arcs();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSITIONS__NAME = eINSTANCE.getTransitions_Name();

		/**
		 * The meta object literal for the '{@link PetriNet.impl.NoeudImpl <em>Noeud</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see PetriNet.impl.NoeudImpl
		 * @see PetriNet.impl.PetriNetPackageImpl#getNoeud()
		 * @generated
		 */
		EClass NOEUD = eINSTANCE.getNoeud();

		/**
		 * The meta object literal for the '<em><b>Noeuds</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOEUD__NOEUDS = eINSTANCE.getNoeud_Noeuds();

		/**
		 * The meta object literal for the '{@link PetriNet.impl.NoeudsImpl <em>Noeuds</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see PetriNet.impl.NoeudsImpl
		 * @see PetriNet.impl.PetriNetPackageImpl#getNoeuds()
		 * @generated
		 */
		EClass NOEUDS = eINSTANCE.getNoeuds();

		/**
		 * The meta object literal for the '<em><b>Noeud</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOEUDS__NOEUD = eINSTANCE.getNoeuds_Noeud();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NOEUDS__NAME = eINSTANCE.getNoeuds_Name();

	}

} //PetriNetPackage
