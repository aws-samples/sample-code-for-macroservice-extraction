package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity OutputQueueHandle.
 * 
 * <p>About 'outputQueueHandle' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class OutputQueueHandle extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary outputQueueHandle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new OutputQueueHandle with a default record.
	 * @param configuration the configuration
	 */
	public OutputQueueHandle(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new OutputQueueHandle bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public OutputQueueHandle(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute outputQueueHandle.
	 * @return the outputQueueHandle attribute reference
	 */
	public ElementaryRangeReference getOutputQueueHandleReference() {
		return outputQueueHandle.getReference();
	}

	/**
	 * Getter for outputQueueHandle attribute.
	 * @return outputQueueHandle attribute
	 */
	public int getOutputQueueHandle() {
		return outputQueueHandle.getValue();
	}

	/**
	 * Setter for outputQueueHandle attribute.
	 * @param outputQueueHandle the new value of outputQueueHandle
	 */
	public void setOutputQueueHandle(int outputQueueHandle) {
		this.outputQueueHandle.setValue(outputQueueHandle);
	}
}
