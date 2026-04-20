package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity W02Datalen.
 * 
 * <p>About 'w02Datalen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W02Datalen extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w02Datalen = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * Instantiate a new W02Datalen with a default record.
	 * @param configuration the configuration
	 */
	public W02Datalen(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W02Datalen bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W02Datalen(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w02Datalen.
	 * @return the w02Datalen attribute reference
	 */
	public ElementaryRangeReference getW02DatalenReference() {
		return w02Datalen.getReference();
	}

	/**
	 * Getter for w02Datalen attribute.
	 * @return w02Datalen attribute
	 */
	public int getW02Datalen() {
		return w02Datalen.getValue();
	}

	/**
	 * Setter for w02Datalen attribute.
	 * @param w02Datalen the new value of w02Datalen
	 */
	public void setW02Datalen(int w02Datalen) {
		this.w02Datalen.setValue(w02Datalen);
	}
}
