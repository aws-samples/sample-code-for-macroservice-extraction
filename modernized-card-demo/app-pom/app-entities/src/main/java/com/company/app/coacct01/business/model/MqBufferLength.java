package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqBufferLength.
 * 
 * <p>About 'mqBufferLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqBufferLength extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqBufferLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * Instantiate a new MqBufferLength with a default record.
	 * @param configuration the configuration
	 */
	public MqBufferLength(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqBufferLength bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqBufferLength(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqBufferLength.
	 * @return the mqBufferLength attribute reference
	 */
	public ElementaryRangeReference getMqBufferLengthReference() {
		return mqBufferLength.getReference();
	}

	/**
	 * Getter for mqBufferLength attribute.
	 * @return mqBufferLength attribute
	 */
	public int getMqBufferLength() {
		return mqBufferLength.getValue();
	}

	/**
	 * Setter for mqBufferLength attribute.
	 * @param mqBufferLength the new value of mqBufferLength
	 */
	public void setMqBufferLength(int mqBufferLength) {
		this.mqBufferLength.setValue(mqBufferLength);
	}
}
