package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity W02PutBuffer.
 * 
 * <p>About 'w02PutBuffer' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W02PutBuffer extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w02PutBuffer = new Elementary(root,new AlphanumericType(200));
	
	/**
	 * Instantiate a new W02PutBuffer with a default record.
	 * @param configuration the configuration
	 */
	public W02PutBuffer(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W02PutBuffer bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W02PutBuffer(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w02PutBuffer.
	 * @return the w02PutBuffer attribute reference
	 */
	public ElementaryRangeReference getW02PutBufferReference() {
		return w02PutBuffer.getReference();
	}

	/**
	 * Getter for w02PutBuffer attribute.
	 * @return w02PutBuffer attribute
	 */
	public String getW02PutBuffer() {
		return w02PutBuffer.getValue();
	}

	/**
	 * Setter for w02PutBuffer attribute.
	 * @param w02PutBuffer the new value of w02PutBuffer
	 */
	public void setW02PutBuffer(String w02PutBuffer) {
		this.w02PutBuffer.setValue(w02PutBuffer);
	}
}
