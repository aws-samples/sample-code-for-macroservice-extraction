package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity ReplyMessage.
 * 
 * <p>About 'replyMessage' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class ReplyMessage extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary replyMessage = new Elementary(root,new AlphanumericType(1000));
	
	/**
	 * Instantiate a new ReplyMessage with a default record.
	 * @param configuration the configuration
	 */
	public ReplyMessage(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new ReplyMessage bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public ReplyMessage(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute replyMessage.
	 * @return the replyMessage attribute reference
	 */
	public ElementaryRangeReference getReplyMessageReference() {
		return replyMessage.getReference();
	}

	/**
	 * Getter for replyMessage attribute.
	 * @return replyMessage attribute
	 */
	public String getReplyMessage() {
		return replyMessage.getValue();
	}

	/**
	 * Setter for replyMessage attribute.
	 * @param replyMessage the new value of replyMessage
	 */
	public void setReplyMessage(String replyMessage) {
		this.replyMessage.setValue(replyMessage);
	}
}
