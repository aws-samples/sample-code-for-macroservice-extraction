package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity RequestMessage.
 * 
 * <p>About 'requestMessage' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class RequestMessage extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary requestMessage = new Elementary(root,new AlphanumericType(1000));
	
	/**
	 * Instantiate a new RequestMessage with a default record.
	 * @param configuration the configuration
	 */
	public RequestMessage(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new RequestMessage bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public RequestMessage(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute requestMessage.
	 * @return the requestMessage attribute reference
	 */
	public ElementaryRangeReference getRequestMessageReference() {
		return requestMessage.getReference();
	}

	/**
	 * Getter for requestMessage attribute.
	 * @return requestMessage attribute
	 */
	public String getRequestMessage() {
		return requestMessage.getValue();
	}

	/**
	 * Setter for requestMessage attribute.
	 * @param requestMessage the new value of requestMessage
	 */
	public void setRequestMessage(String requestMessage) {
		this.requestMessage.setValue(requestMessage);
	}
}
