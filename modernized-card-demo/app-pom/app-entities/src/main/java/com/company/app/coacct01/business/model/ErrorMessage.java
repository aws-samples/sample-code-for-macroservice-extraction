package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity ErrorMessage.
 * 
 * <p>About 'errorMessage' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class ErrorMessage extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary errorMessage = new Elementary(root,new AlphanumericType(1000));
	
	/**
	 * Instantiate a new ErrorMessage with a default record.
	 * @param configuration the configuration
	 */
	public ErrorMessage(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new ErrorMessage bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public ErrorMessage(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute errorMessage.
	 * @return the errorMessage attribute reference
	 */
	public ElementaryRangeReference getErrorMessageReference() {
		return errorMessage.getReference();
	}

	/**
	 * Getter for errorMessage attribute.
	 * @return errorMessage attribute
	 */
	public String getErrorMessage() {
		return errorMessage.getValue();
	}

	/**
	 * Setter for errorMessage attribute.
	 * @param errorMessage the new value of errorMessage
	 */
	public void setErrorMessage(String errorMessage) {
		this.errorMessage.setValue(errorMessage);
	}
}
