package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity W01HconnRequest.
 * 
 * <p>About 'w01HconnRequest' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W01HconnRequest extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w01HconnRequest = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new W01HconnRequest with a default record.
	 * @param configuration the configuration
	 */
	public W01HconnRequest(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W01HconnRequest bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W01HconnRequest(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w01HconnRequest.
	 * @return the w01HconnRequest attribute reference
	 */
	public ElementaryRangeReference getW01HconnRequestReference() {
		return w01HconnRequest.getReference();
	}

	/**
	 * Getter for w01HconnRequest attribute.
	 * @return w01HconnRequest attribute
	 */
	public int getW01HconnRequest() {
		return w01HconnRequest.getValue();
	}

	/**
	 * Setter for w01HconnRequest attribute.
	 * @param w01HconnRequest the new value of w01HconnRequest
	 */
	public void setW01HconnRequest(int w01HconnRequest) {
		this.w01HconnRequest.setValue(w01HconnRequest);
	}
}
