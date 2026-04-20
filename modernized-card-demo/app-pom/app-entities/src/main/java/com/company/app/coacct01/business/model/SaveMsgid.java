package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity SaveMsgid.
 * 
 * <p>About 'saveMsgid' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class SaveMsgid extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary saveMsgid = new Elementary(root,new AlphanumericType(24));
	
	/**
	 * Instantiate a new SaveMsgid with a default record.
	 * @param configuration the configuration
	 */
	public SaveMsgid(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new SaveMsgid bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public SaveMsgid(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute saveMsgid.
	 * @return the saveMsgid attribute reference
	 */
	public ElementaryRangeReference getSaveMsgidReference() {
		return saveMsgid.getReference();
	}

	/**
	 * Getter for saveMsgid attribute.
	 * @return saveMsgid attribute
	 */
	public String getSaveMsgid() {
		return saveMsgid.getValue();
	}

	/**
	 * Setter for saveMsgid attribute.
	 * @param saveMsgid the new value of saveMsgid
	 */
	public void setSaveMsgid(String saveMsgid) {
		this.saveMsgid.setValue(saveMsgid);
	}
}
