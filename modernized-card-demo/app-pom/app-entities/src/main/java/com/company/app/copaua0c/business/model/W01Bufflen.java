package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity W01Bufflen.
 * 
 * <p>About 'w01Bufflen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W01Bufflen extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w01Bufflen = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * Instantiate a new W01Bufflen with a default record.
	 * @param configuration the configuration
	 */
	public W01Bufflen(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W01Bufflen bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W01Bufflen(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w01Bufflen.
	 * @return the w01Bufflen attribute reference
	 */
	public ElementaryRangeReference getW01BufflenReference() {
		return w01Bufflen.getReference();
	}

	/**
	 * Getter for w01Bufflen attribute.
	 * @return w01Bufflen attribute
	 */
	public int getW01Bufflen() {
		return w01Bufflen.getValue();
	}

	/**
	 * Setter for w01Bufflen attribute.
	 * @param w01Bufflen the new value of w01Bufflen
	 */
	public void setW01Bufflen(int w01Bufflen) {
		this.w01Bufflen.setValue(w01Bufflen);
	}
}
