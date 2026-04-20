package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity QueueMessage.
 * 
 * <p>About 'queueMessage' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class QueueMessage extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary queueMessage = new Elementary(root,new AlphanumericType(1000));
	
	/**
	 * Instantiate a new QueueMessage with a default record.
	 * @param configuration the configuration
	 */
	public QueueMessage(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new QueueMessage bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public QueueMessage(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute queueMessage.
	 * @return the queueMessage attribute reference
	 */
	public ElementaryRangeReference getQueueMessageReference() {
		return queueMessage.getReference();
	}

	/**
	 * Getter for queueMessage attribute.
	 * @return queueMessage attribute
	 */
	public String getQueueMessage() {
		return queueMessage.getValue();
	}

	/**
	 * Setter for queueMessage attribute.
	 * @param queueMessage the new value of queueMessage
	 */
	public void setQueueMessage(String queueMessage) {
		this.queueMessage.setValue(queueMessage);
	}
}
