/**
 */
package PetriNet.impl;

import PetriNet.Arcs;
import PetriNet.PetriNetPackage;
import PetriNet.Places;
import PetriNet.Transitions;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Arcs</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link PetriNet.impl.ArcsImpl#getPlaces <em>Places</em>}</li>
 *   <li>{@link PetriNet.impl.ArcsImpl#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link PetriNet.impl.ArcsImpl#getName <em>Name</em>}</li>
 *   <li>{@link PetriNet.impl.ArcsImpl#isReadArc <em>Read Arc</em>}</li>
 *   <li>{@link PetriNet.impl.ArcsImpl#isPlace2transition <em>Place2transition</em>}</li>
 *   <li>{@link PetriNet.impl.ArcsImpl#getEnvoie <em>Envoie</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ArcsImpl extends NoeudImpl implements Arcs {
	/**
	 * The cached value of the '{@link #getPlaces() <em>Places</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPlaces()
	 * @generated
	 * @ordered
	 */
	protected Places places;

	/**
	 * The cached value of the '{@link #getTransitions() <em>Transitions</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransitions()
	 * @generated
	 * @ordered
	 */
	protected Transitions transitions;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #isReadArc() <em>Read Arc</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isReadArc()
	 * @generated
	 * @ordered
	 */
	protected static final boolean READ_ARC_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isReadArc() <em>Read Arc</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isReadArc()
	 * @generated
	 * @ordered
	 */
	protected boolean readArc = READ_ARC_EDEFAULT;

	/**
	 * The default value of the '{@link #isPlace2transition() <em>Place2transition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isPlace2transition()
	 * @generated
	 * @ordered
	 */
	protected static final boolean PLACE2TRANSITION_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isPlace2transition() <em>Place2transition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isPlace2transition()
	 * @generated
	 * @ordered
	 */
	protected boolean place2transition = PLACE2TRANSITION_EDEFAULT;

	/**
	 * The default value of the '{@link #getEnvoie() <em>Envoie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnvoie()
	 * @generated
	 * @ordered
	 */
	protected static final int ENVOIE_EDEFAULT = 1;

	/**
	 * The cached value of the '{@link #getEnvoie() <em>Envoie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnvoie()
	 * @generated
	 * @ordered
	 */
	protected int envoie = ENVOIE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ArcsImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PetriNetPackage.Literals.ARCS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Places getPlaces() {
		if (places != null && places.eIsProxy()) {
			InternalEObject oldPlaces = (InternalEObject)places;
			places = (Places)eResolveProxy(oldPlaces);
			if (places != oldPlaces) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PetriNetPackage.ARCS__PLACES, oldPlaces, places));
			}
		}
		return places;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Places basicGetPlaces() {
		return places;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPlaces(Places newPlaces, NotificationChain msgs) {
		Places oldPlaces = places;
		places = newPlaces;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__PLACES, oldPlaces, newPlaces);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPlaces(Places newPlaces) {
		if (newPlaces != places) {
			NotificationChain msgs = null;
			if (places != null)
				msgs = ((InternalEObject)places).eInverseRemove(this, PetriNetPackage.PLACES__ARCS, Places.class, msgs);
			if (newPlaces != null)
				msgs = ((InternalEObject)newPlaces).eInverseAdd(this, PetriNetPackage.PLACES__ARCS, Places.class, msgs);
			msgs = basicSetPlaces(newPlaces, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__PLACES, newPlaces, newPlaces));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Transitions getTransitions() {
		if (transitions != null && transitions.eIsProxy()) {
			InternalEObject oldTransitions = (InternalEObject)transitions;
			transitions = (Transitions)eResolveProxy(oldTransitions);
			if (transitions != oldTransitions) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PetriNetPackage.ARCS__TRANSITIONS, oldTransitions, transitions));
			}
		}
		return transitions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Transitions basicGetTransitions() {
		return transitions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTransitions(Transitions newTransitions, NotificationChain msgs) {
		Transitions oldTransitions = transitions;
		transitions = newTransitions;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__TRANSITIONS, oldTransitions, newTransitions);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTransitions(Transitions newTransitions) {
		if (newTransitions != transitions) {
			NotificationChain msgs = null;
			if (transitions != null)
				msgs = ((InternalEObject)transitions).eInverseRemove(this, PetriNetPackage.TRANSITIONS__ARCS, Transitions.class, msgs);
			if (newTransitions != null)
				msgs = ((InternalEObject)newTransitions).eInverseAdd(this, PetriNetPackage.TRANSITIONS__ARCS, Transitions.class, msgs);
			msgs = basicSetTransitions(newTransitions, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__TRANSITIONS, newTransitions, newTransitions));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isReadArc() {
		return readArc;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReadArc(boolean newReadArc) {
		boolean oldReadArc = readArc;
		readArc = newReadArc;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__READ_ARC, oldReadArc, readArc));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isPlace2transition() {
		return place2transition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPlace2transition(boolean newPlace2transition) {
		boolean oldPlace2transition = place2transition;
		place2transition = newPlace2transition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__PLACE2TRANSITION, oldPlace2transition, place2transition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getEnvoie() {
		return envoie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEnvoie(int newEnvoie) {
		int oldEnvoie = envoie;
		envoie = newEnvoie;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__ENVOIE, oldEnvoie, envoie));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PetriNetPackage.ARCS__PLACES:
				if (places != null)
					msgs = ((InternalEObject)places).eInverseRemove(this, PetriNetPackage.PLACES__ARCS, Places.class, msgs);
				return basicSetPlaces((Places)otherEnd, msgs);
			case PetriNetPackage.ARCS__TRANSITIONS:
				if (transitions != null)
					msgs = ((InternalEObject)transitions).eInverseRemove(this, PetriNetPackage.TRANSITIONS__ARCS, Transitions.class, msgs);
				return basicSetTransitions((Transitions)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PetriNetPackage.ARCS__PLACES:
				return basicSetPlaces(null, msgs);
			case PetriNetPackage.ARCS__TRANSITIONS:
				return basicSetTransitions(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PetriNetPackage.ARCS__PLACES:
				if (resolve) return getPlaces();
				return basicGetPlaces();
			case PetriNetPackage.ARCS__TRANSITIONS:
				if (resolve) return getTransitions();
				return basicGetTransitions();
			case PetriNetPackage.ARCS__NAME:
				return getName();
			case PetriNetPackage.ARCS__READ_ARC:
				return isReadArc();
			case PetriNetPackage.ARCS__PLACE2TRANSITION:
				return isPlace2transition();
			case PetriNetPackage.ARCS__ENVOIE:
				return getEnvoie();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PetriNetPackage.ARCS__PLACES:
				setPlaces((Places)newValue);
				return;
			case PetriNetPackage.ARCS__TRANSITIONS:
				setTransitions((Transitions)newValue);
				return;
			case PetriNetPackage.ARCS__NAME:
				setName((String)newValue);
				return;
			case PetriNetPackage.ARCS__READ_ARC:
				setReadArc((Boolean)newValue);
				return;
			case PetriNetPackage.ARCS__PLACE2TRANSITION:
				setPlace2transition((Boolean)newValue);
				return;
			case PetriNetPackage.ARCS__ENVOIE:
				setEnvoie((Integer)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case PetriNetPackage.ARCS__PLACES:
				setPlaces((Places)null);
				return;
			case PetriNetPackage.ARCS__TRANSITIONS:
				setTransitions((Transitions)null);
				return;
			case PetriNetPackage.ARCS__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PetriNetPackage.ARCS__READ_ARC:
				setReadArc(READ_ARC_EDEFAULT);
				return;
			case PetriNetPackage.ARCS__PLACE2TRANSITION:
				setPlace2transition(PLACE2TRANSITION_EDEFAULT);
				return;
			case PetriNetPackage.ARCS__ENVOIE:
				setEnvoie(ENVOIE_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case PetriNetPackage.ARCS__PLACES:
				return places != null;
			case PetriNetPackage.ARCS__TRANSITIONS:
				return transitions != null;
			case PetriNetPackage.ARCS__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PetriNetPackage.ARCS__READ_ARC:
				return readArc != READ_ARC_EDEFAULT;
			case PetriNetPackage.ARCS__PLACE2TRANSITION:
				return place2transition != PLACE2TRANSITION_EDEFAULT;
			case PetriNetPackage.ARCS__ENVOIE:
				return envoie != ENVOIE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", readArc: ");
		result.append(readArc);
		result.append(", place2transition: ");
		result.append(place2transition);
		result.append(", envoie: ");
		result.append(envoie);
		result.append(')');
		return result.toString();
	}

} //ArcsImpl
