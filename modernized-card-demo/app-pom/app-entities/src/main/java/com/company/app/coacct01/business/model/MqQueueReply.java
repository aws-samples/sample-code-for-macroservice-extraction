package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity MqQueueReply.
 * 
 * <p>About 'mqQueueReply' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqQueueReply extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqQueueReply = new Elementary(root,new AlphanumericType(48));
	
	/**
	 * Instantiate a new MqQueueReply with a default record.
	 * @param configuration the configuration
	 */
	public MqQueueReply(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqQueueReply bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqQueueReply(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqQueueReply.
	 * @return the mqQueueReply attribute reference
	 */
	public ElementaryRangeReference getMqQueueReplyReference() {
		return mqQueueReply.getReference();
	}

	/**
	 * Getter for mqQueueReply attribute.
	 * @return mqQueueReply attribute
	 */
	public String getMqQueueReply() {
		return mqQueueReply.getValue();
	}

	/**
	 * Setter for mqQueueReply attribute.
	 * @param mqQueueReply the new value of mqQueueReply
	 */
	public void setMqQueueReply(String mqQueueReply) {
		this.mqQueueReply.setValue(mqQueueReply);
	}
}
