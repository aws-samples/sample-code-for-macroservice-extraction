package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity W01HobjRequest.
 * 
 * <p>About 'w01HobjRequest' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W01HobjRequest extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w01HobjRequest = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * Instantiate a new W01HobjRequest with a default record.
	 * @param configuration the configuration
	 */
	public W01HobjRequest(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W01HobjRequest bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W01HobjRequest(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w01HobjRequest.
	 * @return the w01HobjRequest attribute reference
	 */
	public ElementaryRangeReference getW01HobjRequestReference() {
		return w01HobjRequest.getReference();
	}

	/**
	 * Getter for w01HobjRequest attribute.
	 * @return w01HobjRequest attribute
	 */
	public int getW01HobjRequest() {
		return w01HobjRequest.getValue();
	}

	/**
	 * Setter for w01HobjRequest attribute.
	 * @param w01HobjRequest the new value of w01HobjRequest
	 */
	public void setW01HobjRequest(int w01HobjRequest) {
		this.w01HobjRequest.setValue(w01HobjRequest);
	}
}
