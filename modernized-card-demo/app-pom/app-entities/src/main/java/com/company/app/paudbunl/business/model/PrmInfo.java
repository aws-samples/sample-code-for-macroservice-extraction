package com.company.app.paudbunl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity PrmInfo.
 * 
 * <p>About 'pExpiryDays' field, <br>
 * </p>
 * 
 * <p>About 'pChkpFreq' field, <br>
 * </p>
 * 
 * <p>About 'pChkpDisFreq' field, <br>
 * </p>
 * 
 * <p>About 'pDebugFlag' field, <br>
 * </p>
 * 
 * <p>About 'debugOn' field, <br>
 * </p>
 * 
 * <p>About 'debugOff' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class PrmInfo extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary pExpiryDays = new Elementary(root,new ZonedType(2, 0, false));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(1));
	private final Elementary pChkpFreq = new Elementary(root,new AlphanumericType(5));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(root,new AlphanumericType(1));
	private final Elementary pChkpDisFreq = new Elementary(root,new AlphanumericType(5));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(root,new AlphanumericType(1));
	private final Elementary pDebugFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName debugOn=new ConditionName(pDebugFlag,"Y");
	private final ConditionName debugOff=new ConditionName(pDebugFlag,"N");
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(root,new AlphanumericType(1));
	
	/**
	 * Instantiate a new PrmInfo with a default record.
	 * @param configuration the configuration
	 */
	public PrmInfo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new PrmInfo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public PrmInfo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute pExpiryDays.
	 * @return the pExpiryDays attribute reference
	 */
	public ElementaryRangeReference getPExpiryDaysReference() {
		return pExpiryDays.getReference();
	}

	/**
	 * Getter for pExpiryDays attribute.
	 * @return pExpiryDays attribute
	 */
	public int getPExpiryDays() {
		return pExpiryDays.getValue();
	}

	/**
	 * Setter for pExpiryDays attribute.
	 * @param pExpiryDays the new value of pExpiryDays
	 */
	public void setPExpiryDays(int pExpiryDays) {
		this.pExpiryDays.setValue(pExpiryDays);
	}
	/**
	 * Gets the reference for attribute pChkpFreq.
	 * @return the pChkpFreq attribute reference
	 */
	public ElementaryRangeReference getPChkpFreqReference() {
		return pChkpFreq.getReference();
	}

	/**
	 * Getter for pChkpFreq attribute.
	 * @return pChkpFreq attribute
	 */
	public String getPChkpFreq() {
		return pChkpFreq.getValue();
	}

	/**
	 * Setter for pChkpFreq attribute.
	 * @param pChkpFreq the new value of pChkpFreq
	 */
	public void setPChkpFreq(String pChkpFreq) {
		this.pChkpFreq.setValue(pChkpFreq);
	}
	/**
	 * Gets the reference for attribute pChkpDisFreq.
	 * @return the pChkpDisFreq attribute reference
	 */
	public ElementaryRangeReference getPChkpDisFreqReference() {
		return pChkpDisFreq.getReference();
	}

	/**
	 * Getter for pChkpDisFreq attribute.
	 * @return pChkpDisFreq attribute
	 */
	public String getPChkpDisFreq() {
		return pChkpDisFreq.getValue();
	}

	/**
	 * Setter for pChkpDisFreq attribute.
	 * @param pChkpDisFreq the new value of pChkpDisFreq
	 */
	public void setPChkpDisFreq(String pChkpDisFreq) {
		this.pChkpDisFreq.setValue(pChkpDisFreq);
	}
	/**
	 * Gets the reference for attribute pDebugFlag.
	 * @return the pDebugFlag attribute reference
	 */
	public ElementaryRangeReference getPDebugFlagReference() {
		return pDebugFlag.getReference();
	}

	/**
	 * Getter for pDebugFlag attribute.
	 * @return pDebugFlag attribute
	 */
	public String getPDebugFlag() {
		return pDebugFlag.getValue();
	}

	/**
	 * Setter for pDebugFlag attribute.
	 * @param pDebugFlag the new value of pDebugFlag
	 */
	public void setPDebugFlag(String pDebugFlag) {
		this.pDebugFlag.setValue(pDebugFlag);
	}
	/**
	 * Gets the reference for attribute debugOn.
	 * @return the debugOn attribute reference
	 */
	public ConditionReference getDebugOnReference() {
		return pDebugFlag.getCondition(debugOn);	
	}

	/**
	 * Getter for debugOn attribute.
	 * @return debugOn attribute
	 */
	public boolean isDebugOn() {
		return getDebugOnReference().getValue();	
	}

	/**
	 * Setter for debugOn attribute.
	 * @param debugOn the new value of debugOn
	 */
	public void setDebugOn(boolean debugOn) {
		getDebugOnReference().setValue(debugOn);	
	}
	/**
	 * Gets the reference for attribute debugOff.
	 * @return the debugOff attribute reference
	 */
	public ConditionReference getDebugOffReference() {
		return pDebugFlag.getCondition(debugOff);	
	}

	/**
	 * Getter for debugOff attribute.
	 * @return debugOff attribute
	 */
	public boolean isDebugOff() {
		return getDebugOffReference().getValue();	
	}

	/**
	 * Setter for debugOff attribute.
	 * @param debugOff the new value of debugOff
	 */
	public void setDebugOff(boolean debugOff) {
		getDebugOffReference().setValue(debugOff);	
	}
}
