package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity W02HconnReply.
 * 
 * <p>About 'w02HconnReply' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class W02HconnReply extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary w02HconnReply = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new W02HconnReply with a default record.
	 * @param configuration the configuration
	 */
	public W02HconnReply(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new W02HconnReply bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public W02HconnReply(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute w02HconnReply.
	 * @return the w02HconnReply attribute reference
	 */
	public ElementaryRangeReference getW02HconnReplyReference() {
		return w02HconnReply.getReference();
	}

	/**
	 * Getter for w02HconnReply attribute.
	 * @return w02HconnReply attribute
	 */
	public int getW02HconnReply() {
		return w02HconnReply.getValue();
	}

	/**
	 * Setter for w02HconnReply attribute.
	 * @param w02HconnReply the new value of w02HconnReply
	 */
	public void setW02HconnReply(int w02HconnReply) {
		this.w02HconnReply.setValue(w02HconnReply);
	}
}
