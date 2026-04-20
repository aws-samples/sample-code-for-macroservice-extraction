package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqHconn.
 * 
 * <p>About 'mqHconn' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqHconn extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqHconn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new MqHconn with a default record.
	 * @param configuration the configuration
	 */
	public MqHconn(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqHconn bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqHconn(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqHconn.
	 * @return the mqHconn attribute reference
	 */
	public ElementaryRangeReference getMqHconnReference() {
		return mqHconn.getReference();
	}

	/**
	 * Getter for mqHconn attribute.
	 * @return mqHconn attribute
	 */
	public int getMqHconn() {
		return mqHconn.getValue();
	}

	/**
	 * Setter for mqHconn attribute.
	 * @param mqHconn the new value of mqHconn
	 */
	public void setMqHconn(int mqHconn) {
		this.mqHconn.setValue(mqHconn);
	}
}
