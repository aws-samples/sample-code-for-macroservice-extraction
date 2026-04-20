package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqOptions.
 * 
 * <p>About 'mqOptions' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqOptions extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqOptions = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new MqOptions with a default record.
	 * @param configuration the configuration
	 */
	public MqOptions(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqOptions bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqOptions(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqOptions.
	 * @return the mqOptions attribute reference
	 */
	public ElementaryRangeReference getMqOptionsReference() {
		return mqOptions.getReference();
	}

	/**
	 * Getter for mqOptions attribute.
	 * @return mqOptions attribute
	 */
	public int getMqOptions() {
		return mqOptions.getValue();
	}

	/**
	 * Setter for mqOptions attribute.
	 * @param mqOptions the new value of mqOptions
	 */
	public void setMqOptions(int mqOptions) {
		this.mqOptions.setValue(mqOptions);
	}
}
