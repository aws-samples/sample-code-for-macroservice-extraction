package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity SaveCorelid.
 * 
 * <p>About 'saveCorelid' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class SaveCorelid extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary saveCorelid = new Elementary(root,new AlphanumericType(24));
	
	/**
	 * Instantiate a new SaveCorelid with a default record.
	 * @param configuration the configuration
	 */
	public SaveCorelid(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new SaveCorelid bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public SaveCorelid(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute saveCorelid.
	 * @return the saveCorelid attribute reference
	 */
	public ElementaryRangeReference getSaveCorelidReference() {
		return saveCorelid.getReference();
	}

	/**
	 * Getter for saveCorelid attribute.
	 * @return saveCorelid attribute
	 */
	public String getSaveCorelid() {
		return saveCorelid.getValue();
	}

	/**
	 * Setter for saveCorelid attribute.
	 * @param saveCorelid the new value of saveCorelid
	 */
	public void setSaveCorelid(String saveCorelid) {
		this.saveCorelid.setValue(saveCorelid);
	}
}
