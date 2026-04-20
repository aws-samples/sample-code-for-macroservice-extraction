package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity SaveReply2q.
 * 
 * <p>About 'saveReply2q' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class SaveReply2q extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary saveReply2q = new Elementary(root,new AlphanumericType(48));
	
	/**
	 * Instantiate a new SaveReply2q with a default record.
	 * @param configuration the configuration
	 */
	public SaveReply2q(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new SaveReply2q bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public SaveReply2q(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute saveReply2q.
	 * @return the saveReply2q attribute reference
	 */
	public ElementaryRangeReference getSaveReply2qReference() {
		return saveReply2q.getReference();
	}

	/**
	 * Getter for saveReply2q attribute.
	 * @return saveReply2q attribute
	 */
	public String getSaveReply2q() {
		return saveReply2q.getValue();
	}

	/**
	 * Setter for saveReply2q attribute.
	 * @param saveReply2q the new value of saveReply2q
	 */
	public void setSaveReply2q(String saveReply2q) {
		this.saveReply2q.setValue(saveReply2q);
	}
}
