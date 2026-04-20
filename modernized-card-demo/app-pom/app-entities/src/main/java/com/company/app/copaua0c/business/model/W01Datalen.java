package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity W01Datalen.
 * 
 * <p>About 'w01Datalen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W01Datalen extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w01Datalen = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * Instantiate a new W01Datalen with a default record.
	 * @param configuration the configuration
	 */
	public W01Datalen(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W01Datalen bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W01Datalen(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w01Datalen.
	 * @return the w01Datalen attribute reference
	 */
	public ElementaryRangeReference getW01DatalenReference() {
		return w01Datalen.getReference();
	}

	/**
	 * Getter for w01Datalen attribute.
	 * @return w01Datalen attribute
	 */
	public int getW01Datalen() {
		return w01Datalen.getValue();
	}

	/**
	 * Setter for w01Datalen attribute.
	 * @param w01Datalen the new value of w01Datalen
	 */
	public void setW01Datalen(int w01Datalen) {
		this.w01Datalen.setValue(w01Datalen);
	}
}
