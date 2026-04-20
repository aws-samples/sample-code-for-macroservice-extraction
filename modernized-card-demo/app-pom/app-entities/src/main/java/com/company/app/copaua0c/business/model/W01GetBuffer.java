package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity W01GetBuffer.
 * 
 * <p>About 'w01GetBuffer' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W01GetBuffer extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w01GetBuffer = new Elementary(root,new AlphanumericType(500));
	
	/**
	 * Instantiate a new W01GetBuffer with a default record.
	 * @param configuration the configuration
	 */
	public W01GetBuffer(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W01GetBuffer bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W01GetBuffer(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w01GetBuffer.
	 * @return the w01GetBuffer attribute reference
	 */
	public ElementaryRangeReference getW01GetBufferReference() {
		return w01GetBuffer.getReference();
	}

	/**
	 * Getter for w01GetBuffer attribute.
	 * @return w01GetBuffer attribute
	 */
	public String getW01GetBuffer() {
		return w01GetBuffer.getValue();
	}

	/**
	 * Setter for w01GetBuffer attribute.
	 * @param w01GetBuffer the new value of w01GetBuffer
	 */
	public void setW01GetBuffer(String w01GetBuffer) {
		this.w01GetBuffer.setValue(w01GetBuffer);
	}
}
