/**
 */
package simplepdl.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import simplepdl.Consommateur;
import simplepdl.Ressources;
import simplepdl.SimplepdlPackage;
import simplepdl.WorkDefinition;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Consommateur</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link simplepdl.impl.ConsommateurImpl#getConsommation <em>Consommation</em>}</li>
 *   <li>{@link simplepdl.impl.ConsommateurImpl#getRessources <em>Ressources</em>}</li>
 *   <li>{@link simplepdl.impl.ConsommateurImpl#getWorkdefinition <em>Workdefinition</em>}</li>
 *   <li>{@link simplepdl.impl.ConsommateurImpl#isConsomme <em>Consomme</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ConsommateurImpl extends ProcessElementImpl implements Consommateur {
	/**
	 * The default value of the '{@link #getConsommation() <em>Consommation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConsommation()
	 * @generated
	 * @ordered
	 */
	protected static final int CONSOMMATION_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getConsommation() <em>Consommation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConsommation()
	 * @generated
	 * @ordered
	 */
	protected int consommation = CONSOMMATION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getRessources() <em>Ressources</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRessources()
	 * @generated
	 * @ordered
	 */
	protected Ressources ressources;

	/**
	 * The cached value of the '{@link #getWorkdefinition() <em>Workdefinition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWorkdefinition()
	 * @generated
	 * @ordered
	 */
	protected WorkDefinition workdefinition;

	/**
	 * The default value of the '{@link #isConsomme() <em>Consomme</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isConsomme()
	 * @generated
	 * @ordered
	 */
	protected static final boolean CONSOMME_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isConsomme() <em>Consomme</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isConsomme()
	 * @generated
	 * @ordered
	 */
	protected boolean consomme = CONSOMME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ConsommateurImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SimplepdlPackage.Literals.CONSOMMATEUR;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getConsommation() {
		return consommation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConsommation(int newConsommation) {
		int oldConsommation = consommation;
		consommation = newConsommation;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SimplepdlPackage.CONSOMMATEUR__CONSOMMATION, oldConsommation, consommation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Ressources getRessources() {
		if (ressources != null && ressources.eIsProxy()) {
			InternalEObject oldRessources = (InternalEObject)ressources;
			ressources = (Ressources)eResolveProxy(oldRessources);
			if (ressources != oldRessources) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SimplepdlPackage.CONSOMMATEUR__RESSOURCES, oldRessources, ressources));
			}
		}
		return ressources;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Ressources basicGetRessources() {
		return ressources;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetRessources(Ressources newRessources, NotificationChain msgs) {
		Ressources oldRessources = ressources;
		ressources = newRessources;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, SimplepdlPackage.CONSOMMATEUR__RESSOURCES, oldRessources, newRessources);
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
	public void setRessources(Ressources newRessources) {
		if (newRessources != ressources) {
			NotificationChain msgs = null;
			if (ressources != null)
				msgs = ((InternalEObject)ressources).eInverseRemove(this, SimplepdlPackage.RESSOURCES__CONSOMMATEUR, Ressources.class, msgs);
			if (newRessources != null)
				msgs = ((InternalEObject)newRessources).eInverseAdd(this, SimplepdlPackage.RESSOURCES__CONSOMMATEUR, Ressources.class, msgs);
			msgs = basicSetRessources(newRessources, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SimplepdlPackage.CONSOMMATEUR__RESSOURCES, newRessources, newRessources));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public WorkDefinition getWorkdefinition() {
		if (workdefinition != null && workdefinition.eIsProxy()) {
			InternalEObject oldWorkdefinition = (InternalEObject)workdefinition;
			workdefinition = (WorkDefinition)eResolveProxy(oldWorkdefinition);
			if (workdefinition != oldWorkdefinition) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION, oldWorkdefinition, workdefinition));
			}
		}
		return workdefinition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WorkDefinition basicGetWorkdefinition() {
		return workdefinition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetWorkdefinition(WorkDefinition newWorkdefinition, NotificationChain msgs) {
		WorkDefinition oldWorkdefinition = workdefinition;
		workdefinition = newWorkdefinition;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION, oldWorkdefinition, newWorkdefinition);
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
	public void setWorkdefinition(WorkDefinition newWorkdefinition) {
		if (newWorkdefinition != workdefinition) {
			NotificationChain msgs = null;
			if (workdefinition != null)
				msgs = ((InternalEObject)workdefinition).eInverseRemove(this, SimplepdlPackage.WORK_DEFINITION__CONSOMMATEUR, WorkDefinition.class, msgs);
			if (newWorkdefinition != null)
				msgs = ((InternalEObject)newWorkdefinition).eInverseAdd(this, SimplepdlPackage.WORK_DEFINITION__CONSOMMATEUR, WorkDefinition.class, msgs);
			msgs = basicSetWorkdefinition(newWorkdefinition, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION, newWorkdefinition, newWorkdefinition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isConsomme() {
		return consomme;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConsomme(boolean newConsomme) {
		boolean oldConsomme = consomme;
		consomme = newConsomme;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SimplepdlPackage.CONSOMMATEUR__CONSOMME, oldConsomme, consomme));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case SimplepdlPackage.CONSOMMATEUR__RESSOURCES:
				if (ressources != null)
					msgs = ((InternalEObject)ressources).eInverseRemove(this, SimplepdlPackage.RESSOURCES__CONSOMMATEUR, Ressources.class, msgs);
				return basicSetRessources((Ressources)otherEnd, msgs);
			case SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION:
				if (workdefinition != null)
					msgs = ((InternalEObject)workdefinition).eInverseRemove(this, SimplepdlPackage.WORK_DEFINITION__CONSOMMATEUR, WorkDefinition.class, msgs);
				return basicSetWorkdefinition((WorkDefinition)otherEnd, msgs);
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
			case SimplepdlPackage.CONSOMMATEUR__RESSOURCES:
				return basicSetRessources(null, msgs);
			case SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION:
				return basicSetWorkdefinition(null, msgs);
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
			case SimplepdlPackage.CONSOMMATEUR__CONSOMMATION:
				return getConsommation();
			case SimplepdlPackage.CONSOMMATEUR__RESSOURCES:
				if (resolve) return getRessources();
				return basicGetRessources();
			case SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION:
				if (resolve) return getWorkdefinition();
				return basicGetWorkdefinition();
			case SimplepdlPackage.CONSOMMATEUR__CONSOMME:
				return isConsomme();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case SimplepdlPackage.CONSOMMATEUR__CONSOMMATION:
				setConsommation((Integer)newValue);
				return;
			case SimplepdlPackage.CONSOMMATEUR__RESSOURCES:
				setRessources((Ressources)newValue);
				return;
			case SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION:
				setWorkdefinition((WorkDefinition)newValue);
				return;
			case SimplepdlPackage.CONSOMMATEUR__CONSOMME:
				setConsomme((Boolean)newValue);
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
			case SimplepdlPackage.CONSOMMATEUR__CONSOMMATION:
				setConsommation(CONSOMMATION_EDEFAULT);
				return;
			case SimplepdlPackage.CONSOMMATEUR__RESSOURCES:
				setRessources((Ressources)null);
				return;
			case SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION:
				setWorkdefinition((WorkDefinition)null);
				return;
			case SimplepdlPackage.CONSOMMATEUR__CONSOMME:
				setConsomme(CONSOMME_EDEFAULT);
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
			case SimplepdlPackage.CONSOMMATEUR__CONSOMMATION:
				return consommation != CONSOMMATION_EDEFAULT;
			case SimplepdlPackage.CONSOMMATEUR__RESSOURCES:
				return ressources != null;
			case SimplepdlPackage.CONSOMMATEUR__WORKDEFINITION:
				return workdefinition != null;
			case SimplepdlPackage.CONSOMMATEUR__CONSOMME:
				return consomme != CONSOMME_EDEFAULT;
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
		result.append(" (consommation: ");
		result.append(consommation);
		result.append(", consomme: ");
		result.append(consomme);
		result.append(')');
		return result.toString();
	}

} //ConsommateurImpl
