package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity InputQueueHandle.
 * 
 * <p>About 'inputQueueHandle' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class InputQueueHandle extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary inputQueueHandle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new InputQueueHandle with a default record.
	 * @param configuration the configuration
	 */
	public InputQueueHandle(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new InputQueueHandle bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public InputQueueHandle(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute inputQueueHandle.
	 * @return the inputQueueHandle attribute reference
	 */
	public ElementaryRangeReference getInputQueueHandleReference() {
		return inputQueueHandle.getReference();
	}

	/**
	 * Getter for inputQueueHandle attribute.
	 * @return inputQueueHandle attribute
	 */
	public int getInputQueueHandle() {
		return inputQueueHandle.getValue();
	}

	/**
	 * Setter for inputQueueHandle attribute.
	 * @param inputQueueHandle the new value of inputQueueHandle
	 */
	public void setInputQueueHandle(int inputQueueHandle) {
		this.inputQueueHandle.setValue(inputQueueHandle);
	}
}
