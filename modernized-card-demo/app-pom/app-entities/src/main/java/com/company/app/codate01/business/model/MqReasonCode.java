package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqReasonCode.
 * 
 * <p>About 'mqReasonCode' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqReasonCode extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqReasonCode = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new MqReasonCode with a default record.
	 * @param configuration the configuration
	 */
	public MqReasonCode(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqReasonCode bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqReasonCode(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqReasonCode.
	 * @return the mqReasonCode attribute reference
	 */
	public ElementaryRangeReference getMqReasonCodeReference() {
		return mqReasonCode.getReference();
	}

	/**
	 * Getter for mqReasonCode attribute.
	 * @return mqReasonCode attribute
	 */
	public int getMqReasonCode() {
		return mqReasonCode.getValue();
	}

	/**
	 * Setter for mqReasonCode attribute.
	 * @param mqReasonCode the new value of mqReasonCode
	 */
	public void setMqReasonCode(int mqReasonCode) {
		this.mqReasonCode.setValue(mqReasonCode);
	}
}
