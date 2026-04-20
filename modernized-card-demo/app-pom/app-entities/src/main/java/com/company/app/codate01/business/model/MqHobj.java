package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqHobj.
 * 
 * <p>About 'mqHobj' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqHobj extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqHobj = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new MqHobj with a default record.
	 * @param configuration the configuration
	 */
	public MqHobj(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqHobj bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqHobj(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqHobj.
	 * @return the mqHobj attribute reference
	 */
	public ElementaryRangeReference getMqHobjReference() {
		return mqHobj.getReference();
	}

	/**
	 * Getter for mqHobj attribute.
	 * @return mqHobj attribute
	 */
	public int getMqHobj() {
		return mqHobj.getValue();
	}

	/**
	 * Setter for mqHobj attribute.
	 * @param mqHobj the new value of mqHobj
	 */
	public void setMqHobj(int mqHobj) {
		this.mqHobj.setValue(mqHobj);
	}
}
