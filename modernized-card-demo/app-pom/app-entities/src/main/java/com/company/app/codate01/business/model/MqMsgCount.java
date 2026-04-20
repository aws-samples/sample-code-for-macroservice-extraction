package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity MqMsgCount.
 * 
 * <p>About 'mqMsgCount' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqMsgCount extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqMsgCount = new Elementary(root,new ZonedType(9, 0, false));
	
	/**
	 * Instantiate a new MqMsgCount with a default record.
	 * @param configuration the configuration
	 */
	public MqMsgCount(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqMsgCount bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqMsgCount(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqMsgCount.
	 * @return the mqMsgCount attribute reference
	 */
	public ElementaryRangeReference getMqMsgCountReference() {
		return mqMsgCount.getReference();
	}

	/**
	 * Getter for mqMsgCount attribute.
	 * @return mqMsgCount attribute
	 */
	public int getMqMsgCount() {
		return mqMsgCount.getValue();
	}

	/**
	 * Setter for mqMsgCount attribute.
	 * @param mqMsgCount the new value of mqMsgCount
	 */
	public void setMqMsgCount(int mqMsgCount) {
		this.mqMsgCount.setValue(mqMsgCount);
	}
}
