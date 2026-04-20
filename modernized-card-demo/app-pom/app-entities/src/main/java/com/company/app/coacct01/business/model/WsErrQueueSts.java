package com.company.app.coacct01.business.model;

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
 * Data simplifier entity WsErrQueueSts.
 * 
 * <p>About 'wsErrQueueSts' field, <br>
 * </p>
 * 
 * <p>About 'errQueueOpen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsErrQueueSts extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsErrQueueSts = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName errQueueOpen=new ConditionName(wsErrQueueSts,"Y");
	
	/**
	 * Instantiate a new WsErrQueueSts with a default record.
	 * @param configuration the configuration
	 */
	public WsErrQueueSts(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsErrQueueSts bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsErrQueueSts(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsErrQueueSts.
	 * @return the wsErrQueueSts attribute reference
	 */
	public ElementaryRangeReference getWsErrQueueStsReference() {
		return wsErrQueueSts.getReference();
	}

	/**
	 * Getter for wsErrQueueSts attribute.
	 * @return wsErrQueueSts attribute
	 */
	public String getWsErrQueueSts() {
		return wsErrQueueSts.getValue();
	}

	/**
	 * Setter for wsErrQueueSts attribute.
	 * @param wsErrQueueSts the new value of wsErrQueueSts
	 */
	public void setWsErrQueueSts(String wsErrQueueSts) {
		this.wsErrQueueSts.setValue(wsErrQueueSts);
	}
	/**
	 * Gets the reference for attribute errQueueOpen.
	 * @return the errQueueOpen attribute reference
	 */
	public ConditionReference getErrQueueOpenReference() {
		return wsErrQueueSts.getCondition(errQueueOpen);	
	}

	/**
	 * Getter for errQueueOpen attribute.
	 * @return errQueueOpen attribute
	 */
	public boolean isErrQueueOpen() {
		return getErrQueueOpenReference().getValue();	
	}

	/**
	 * Setter for errQueueOpen attribute.
	 * @param errQueueOpen the new value of errQueueOpen
	 */
	public void setErrQueueOpen(boolean errQueueOpen) {
		getErrQueueOpenReference().setValue(errQueueOpen);	
	}
}
