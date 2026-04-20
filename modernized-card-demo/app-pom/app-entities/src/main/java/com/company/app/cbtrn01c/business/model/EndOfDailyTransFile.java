package com.company.app.cbtrn01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity EndOfDailyTransFile.
 * 
 * <p>About 'endOfDailyTransFile' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class EndOfDailyTransFile extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary endOfDailyTransFile = new Elementary(root,new AlphanumericType(1),"N");
	
	/**
	 * Instantiate a new EndOfDailyTransFile with a default record.
	 * @param configuration the configuration
	 */
	public EndOfDailyTransFile(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new EndOfDailyTransFile bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public EndOfDailyTransFile(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute endOfDailyTransFile.
	 * @return the endOfDailyTransFile attribute reference
	 */
	public ElementaryRangeReference getEndOfDailyTransFileReference() {
		return endOfDailyTransFile.getReference();
	}

	/**
	 * Getter for endOfDailyTransFile attribute.
	 * @return endOfDailyTransFile attribute
	 */
	public String getEndOfDailyTransFile() {
		return endOfDailyTransFile.getValue();
	}

	/**
	 * Setter for endOfDailyTransFile attribute.
	 * @param endOfDailyTransFile the new value of endOfDailyTransFile
	 */
	public void setEndOfDailyTransFile(String endOfDailyTransFile) {
		this.endOfDailyTransFile.setValue(endOfDailyTransFile);
	}
}
