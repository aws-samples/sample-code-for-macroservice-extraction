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
 * Data simplifier entity WsReplyQueueSts.
 * 
 * <p>About 'wsReplyQueueSts' field, <br>
 * </p>
 * 
 * <p>About 'replyQueueOpen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsReplyQueueSts extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsReplyQueueSts = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName replyQueueOpen=new ConditionName(wsReplyQueueSts,"Y");
	
	/**
	 * Instantiate a new WsReplyQueueSts with a default record.
	 * @param configuration the configuration
	 */
	public WsReplyQueueSts(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsReplyQueueSts bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsReplyQueueSts(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsReplyQueueSts.
	 * @return the wsReplyQueueSts attribute reference
	 */
	public ElementaryRangeReference getWsReplyQueueStsReference() {
		return wsReplyQueueSts.getReference();
	}

	/**
	 * Getter for wsReplyQueueSts attribute.
	 * @return wsReplyQueueSts attribute
	 */
	public String getWsReplyQueueSts() {
		return wsReplyQueueSts.getValue();
	}

	/**
	 * Setter for wsReplyQueueSts attribute.
	 * @param wsReplyQueueSts the new value of wsReplyQueueSts
	 */
	public void setWsReplyQueueSts(String wsReplyQueueSts) {
		this.wsReplyQueueSts.setValue(wsReplyQueueSts);
	}
	/**
	 * Gets the reference for attribute replyQueueOpen.
	 * @return the replyQueueOpen attribute reference
	 */
	public ConditionReference getReplyQueueOpenReference() {
		return wsReplyQueueSts.getCondition(replyQueueOpen);	
	}

	/**
	 * Getter for replyQueueOpen attribute.
	 * @return replyQueueOpen attribute
	 */
	public boolean isReplyQueueOpen() {
		return getReplyQueueOpenReference().getValue();	
	}

	/**
	 * Setter for replyQueueOpen attribute.
	 * @param replyQueueOpen the new value of replyQueueOpen
	 */
	public void setReplyQueueOpen(boolean replyQueueOpen) {
		getReplyQueueOpenReference().setValue(replyQueueOpen);	
	}
}
