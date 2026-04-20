package com.company.app.cobswait.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity ParmValue.
 * 
 * <p>About 'parmValue' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class ParmValue extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary parmValue = new Elementary(root,new AlphanumericType(8));
	
	/**
	 * Instantiate a new ParmValue with a default record.
	 * @param configuration the configuration
	 */
	public ParmValue(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new ParmValue bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public ParmValue(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute parmValue.
	 * @return the parmValue attribute reference
	 */
	public ElementaryRangeReference getParmValueReference() {
		return parmValue.getReference();
	}

	/**
	 * Getter for parmValue attribute.
	 * @return parmValue attribute
	 */
	public String getParmValue() {
		return parmValue.getValue();
	}

	/**
	 * Setter for parmValue attribute.
	 * @param parmValue the new value of parmValue
	 */
	public void setParmValue(String parmValue) {
		this.parmValue.setValue(parmValue);
	}
}
