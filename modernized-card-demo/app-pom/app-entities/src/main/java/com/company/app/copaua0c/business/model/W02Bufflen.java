package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity W02Bufflen.
 * 
 * <p>About 'w02Bufflen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W02Bufflen extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w02Bufflen = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * Instantiate a new W02Bufflen with a default record.
	 * @param configuration the configuration
	 */
	public W02Bufflen(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W02Bufflen bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W02Bufflen(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w02Bufflen.
	 * @return the w02Bufflen attribute reference
	 */
	public ElementaryRangeReference getW02BufflenReference() {
		return w02Bufflen.getReference();
	}

	/**
	 * Getter for w02Bufflen attribute.
	 * @return w02Bufflen attribute
	 */
	public int getW02Bufflen() {
		return w02Bufflen.getValue();
	}

	/**
	 * Setter for w02Bufflen attribute.
	 * @param w02Bufflen the new value of w02Bufflen
	 */
	public void setW02Bufflen(int w02Bufflen) {
		this.w02Bufflen.setValue(w02Bufflen);
	}
}
