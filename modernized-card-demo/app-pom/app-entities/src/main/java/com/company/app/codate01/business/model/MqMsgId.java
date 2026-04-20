package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity MqMsgId.
 * 
 * <p>About 'mqMsgId' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqMsgId extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqMsgId = new Elementary(root,new AlphanumericType(24));
	
	/**
	 * Instantiate a new MqMsgId with a default record.
	 * @param configuration the configuration
	 */
	public MqMsgId(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqMsgId bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqMsgId(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqMsgId.
	 * @return the mqMsgId attribute reference
	 */
	public ElementaryRangeReference getMqMsgIdReference() {
		return mqMsgId.getReference();
	}

	/**
	 * Getter for mqMsgId attribute.
	 * @return mqMsgId attribute
	 */
	public String getMqMsgId() {
		return mqMsgId.getValue();
	}

	/**
	 * Setter for mqMsgId attribute.
	 * @param mqMsgId the new value of mqMsgId
	 */
	public void setMqMsgId(String mqMsgId) {
		this.mqMsgId.setValue(mqMsgId);
	}
}
