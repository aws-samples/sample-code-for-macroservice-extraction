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
 * Data simplifier entity WsRespQueueSts.
 * 
 * <p>About 'wsRespQueueSts' field, <br>
 * </p>
 * 
 * <p>About 'respQueueOpen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsRespQueueSts extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsRespQueueSts = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName respQueueOpen=new ConditionName(wsRespQueueSts,"Y");
	
	/**
	 * Instantiate a new WsRespQueueSts with a default record.
	 * @param configuration the configuration
	 */
	public WsRespQueueSts(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsRespQueueSts bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsRespQueueSts(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsRespQueueSts.
	 * @return the wsRespQueueSts attribute reference
	 */
	public ElementaryRangeReference getWsRespQueueStsReference() {
		return wsRespQueueSts.getReference();
	}

	/**
	 * Getter for wsRespQueueSts attribute.
	 * @return wsRespQueueSts attribute
	 */
	public String getWsRespQueueSts() {
		return wsRespQueueSts.getValue();
	}

	/**
	 * Setter for wsRespQueueSts attribute.
	 * @param wsRespQueueSts the new value of wsRespQueueSts
	 */
	public void setWsRespQueueSts(String wsRespQueueSts) {
		this.wsRespQueueSts.setValue(wsRespQueueSts);
	}
	/**
	 * Gets the reference for attribute respQueueOpen.
	 * @return the respQueueOpen attribute reference
	 */
	public ConditionReference getRespQueueOpenReference() {
		return wsRespQueueSts.getCondition(respQueueOpen);	
	}

	/**
	 * Getter for respQueueOpen attribute.
	 * @return respQueueOpen attribute
	 */
	public boolean isRespQueueOpen() {
		return getRespQueueOpenReference().getValue();	
	}

	/**
	 * Setter for respQueueOpen attribute.
	 * @param respQueueOpen the new value of respQueueOpen
	 */
	public void setRespQueueOpen(boolean respQueueOpen) {
		getRespQueueOpenReference().setValue(respQueueOpen);	
	}
}
