package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqConditionCode.
 * 
 * <p>About 'mqConditionCode' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqConditionCode extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqConditionCode = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new MqConditionCode with a default record.
	 * @param configuration the configuration
	 */
	public MqConditionCode(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqConditionCode bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqConditionCode(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqConditionCode.
	 * @return the mqConditionCode attribute reference
	 */
	public ElementaryRangeReference getMqConditionCodeReference() {
		return mqConditionCode.getReference();
	}

	/**
	 * Getter for mqConditionCode attribute.
	 * @return mqConditionCode attribute
	 */
	public int getMqConditionCode() {
		return mqConditionCode.getValue();
	}

	/**
	 * Setter for mqConditionCode attribute.
	 * @param mqConditionCode the new value of mqConditionCode
	 */
	public void setMqConditionCode(int mqConditionCode) {
		this.mqConditionCode.setValue(mqConditionCode);
	}
}
