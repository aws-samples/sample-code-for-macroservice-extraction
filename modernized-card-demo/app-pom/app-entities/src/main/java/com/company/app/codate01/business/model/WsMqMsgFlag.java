package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity WsMqMsgFlag.
 * 
 * <p>About 'wsMqMsgFlag' field, <br>
 * </p>
 * 
 * <p>About 'noMoreMsgs' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsMqMsgFlag extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsMqMsgFlag = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName noMoreMsgs=new ConditionName(wsMqMsgFlag,"Y");
	
	/**
	 * Instantiate a new WsMqMsgFlag with a default record.
	 * @param configuration the configuration
	 */
	public WsMqMsgFlag(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsMqMsgFlag bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsMqMsgFlag(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsMqMsgFlag.
	 * @return the wsMqMsgFlag attribute reference
	 */
	public ElementaryRangeReference getWsMqMsgFlagReference() {
		return wsMqMsgFlag.getReference();
	}

	/**
	 * Getter for wsMqMsgFlag attribute.
	 * @return wsMqMsgFlag attribute
	 */
	public String getWsMqMsgFlag() {
		return wsMqMsgFlag.getValue();
	}

	/**
	 * Setter for wsMqMsgFlag attribute.
	 * @param wsMqMsgFlag the new value of wsMqMsgFlag
	 */
	public void setWsMqMsgFlag(String wsMqMsgFlag) {
		this.wsMqMsgFlag.setValue(wsMqMsgFlag);
	}
	/**
	 * Gets the reference for attribute noMoreMsgs.
	 * @return the noMoreMsgs attribute reference
	 */
	public ConditionReference getNoMoreMsgsReference() {
		return wsMqMsgFlag.getCondition(noMoreMsgs);	
	}

	/**
	 * Getter for noMoreMsgs attribute.
	 * @return noMoreMsgs attribute
	 */
	public boolean isNoMoreMsgs() {
		return getNoMoreMsgsReference().getValue();	
	}

	/**
	 * Setter for noMoreMsgs attribute.
	 * @param noMoreMsgs the new value of noMoreMsgs
	 */
	public void setNoMoreMsgs(boolean noMoreMsgs) {
		getNoMoreMsgsReference().setValue(noMoreMsgs);	
	}
}
