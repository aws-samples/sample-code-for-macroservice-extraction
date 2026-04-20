package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqDataLength.
 * 
 * <p>About 'mqDataLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqDataLength extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * Instantiate a new MqDataLength with a default record.
	 * @param configuration the configuration
	 */
	public MqDataLength(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqDataLength bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqDataLength(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqDataLength.
	 * @return the mqDataLength attribute reference
	 */
	public ElementaryRangeReference getMqDataLengthReference() {
		return mqDataLength.getReference();
	}

	/**
	 * Getter for mqDataLength attribute.
	 * @return mqDataLength attribute
	 */
	public int getMqDataLength() {
		return mqDataLength.getValue();
	}

	/**
	 * Setter for mqDataLength attribute.
	 * @param mqDataLength the new value of mqDataLength
	 */
	public void setMqDataLength(int mqDataLength) {
		this.mqDataLength.setValue(mqDataLength);
	}
}
