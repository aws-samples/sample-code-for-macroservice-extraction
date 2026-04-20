package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity ErrorQueueHandle.
 * 
 * <p>About 'errorQueueHandle' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class ErrorQueueHandle extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary errorQueueHandle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new ErrorQueueHandle with a default record.
	 * @param configuration the configuration
	 */
	public ErrorQueueHandle(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new ErrorQueueHandle bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public ErrorQueueHandle(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute errorQueueHandle.
	 * @return the errorQueueHandle attribute reference
	 */
	public ElementaryRangeReference getErrorQueueHandleReference() {
		return errorQueueHandle.getReference();
	}

	/**
	 * Getter for errorQueueHandle attribute.
	 * @return errorQueueHandle attribute
	 */
	public int getErrorQueueHandle() {
		return errorQueueHandle.getValue();
	}

	/**
	 * Setter for errorQueueHandle attribute.
	 * @param errorQueueHandle the new value of errorQueueHandle
	 */
	public void setErrorQueueHandle(int errorQueueHandle) {
		this.errorQueueHandle.setValue(errorQueueHandle);
	}
}
