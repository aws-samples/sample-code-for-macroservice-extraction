package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity MqBuffer.
 * 
 * <p>About 'mqBuffer' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqBuffer extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqBuffer = new Elementary(root,new AlphanumericType(1000));
	
	/**
	 * Instantiate a new MqBuffer with a default record.
	 * @param configuration the configuration
	 */
	public MqBuffer(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqBuffer bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqBuffer(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqBuffer.
	 * @return the mqBuffer attribute reference
	 */
	public ElementaryRangeReference getMqBufferReference() {
		return mqBuffer.getReference();
	}

	/**
	 * Getter for mqBuffer attribute.
	 * @return mqBuffer attribute
	 */
	public String getMqBuffer() {
		return mqBuffer.getValue();
	}

	/**
	 * Setter for mqBuffer attribute.
	 * @param mqBuffer the new value of mqBuffer
	 */
	public void setMqBuffer(String mqBuffer) {
		this.mqBuffer.setValue(mqBuffer);
	}
}
