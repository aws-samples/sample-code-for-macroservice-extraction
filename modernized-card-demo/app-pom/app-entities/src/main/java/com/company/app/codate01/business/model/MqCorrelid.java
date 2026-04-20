package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity MqCorrelid.
 * 
 * <p>About 'mqCorrelid' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqCorrelid extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqCorrelid = new Elementary(root,new AlphanumericType(24));
	
	/**
	 * Instantiate a new MqCorrelid with a default record.
	 * @param configuration the configuration
	 */
	public MqCorrelid(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqCorrelid bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqCorrelid(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqCorrelid.
	 * @return the mqCorrelid attribute reference
	 */
	public ElementaryRangeReference getMqCorrelidReference() {
		return mqCorrelid.getReference();
	}

	/**
	 * Getter for mqCorrelid attribute.
	 * @return mqCorrelid attribute
	 */
	public String getMqCorrelid() {
		return mqCorrelid.getValue();
	}

	/**
	 * Setter for mqCorrelid attribute.
	 * @param mqCorrelid the new value of mqCorrelid
	 */
	public void setMqCorrelid(String mqCorrelid) {
		this.mqCorrelid.setValue(mqCorrelid);
	}
}
