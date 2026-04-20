package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity QueueInfo.
<pre>
 * 
 * Legacy Documentation:<br>
 *  ****************************************************************<br>
 *  *  End of CMQTML                                               *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'qmgrName' field, <br>
 * </p>
 * 
 * <p>About 'inputQueueName' field, <br>
 * </p>
 * 
 * <p>About 'replyQueueName' field, <br>
 * </p>
 * 
 * <p>About 'errorQueueName' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class QueueInfo extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary qmgrName = new Elementary(root,new AlphanumericType(48)," ");
	private final Elementary inputQueueName = new Elementary(root,new AlphanumericType(48)," ");
	private final Elementary replyQueueName = new Elementary(root,new AlphanumericType(48)," ");
	private final Elementary errorQueueName = new Elementary(root,new AlphanumericType(48)," ");
	
	/**
	 * Instantiate a new QueueInfo with a default record.
	 * @param configuration the configuration
	 */
	public QueueInfo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new QueueInfo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public QueueInfo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute qmgrName.
	 * @return the qmgrName attribute reference
	 */
	public ElementaryRangeReference getQmgrNameReference() {
		return qmgrName.getReference();
	}

	/**
	 * Getter for qmgrName attribute.
	 * @return qmgrName attribute
	 */
	public String getQmgrName() {
		return qmgrName.getValue();
	}

	/**
	 * Setter for qmgrName attribute.
	 * @param qmgrName the new value of qmgrName
	 */
	public void setQmgrName(String qmgrName) {
		this.qmgrName.setValue(qmgrName);
	}
	/**
	 * Gets the reference for attribute inputQueueName.
	 * @return the inputQueueName attribute reference
	 */
	public ElementaryRangeReference getInputQueueNameReference() {
		return inputQueueName.getReference();
	}

	/**
	 * Getter for inputQueueName attribute.
	 * @return inputQueueName attribute
	 */
	public String getInputQueueName() {
		return inputQueueName.getValue();
	}

	/**
	 * Setter for inputQueueName attribute.
	 * @param inputQueueName the new value of inputQueueName
	 */
	public void setInputQueueName(String inputQueueName) {
		this.inputQueueName.setValue(inputQueueName);
	}
	/**
	 * Gets the reference for attribute replyQueueName.
	 * @return the replyQueueName attribute reference
	 */
	public ElementaryRangeReference getReplyQueueNameReference() {
		return replyQueueName.getReference();
	}

	/**
	 * Getter for replyQueueName attribute.
	 * @return replyQueueName attribute
	 */
	public String getReplyQueueName() {
		return replyQueueName.getValue();
	}

	/**
	 * Setter for replyQueueName attribute.
	 * @param replyQueueName the new value of replyQueueName
	 */
	public void setReplyQueueName(String replyQueueName) {
		this.replyQueueName.setValue(replyQueueName);
	}
	/**
	 * Gets the reference for attribute errorQueueName.
	 * @return the errorQueueName attribute reference
	 */
	public ElementaryRangeReference getErrorQueueNameReference() {
		return errorQueueName.getReference();
	}

	/**
	 * Getter for errorQueueName attribute.
	 * @return errorQueueName attribute
	 */
	public String getErrorQueueName() {
		return errorQueueName.getValue();
	}

	/**
	 * Setter for errorQueueName attribute.
	 * @param errorQueueName the new value of errorQueueName
	 */
	public void setErrorQueueName(String errorQueueName) {
		this.errorQueueName.setValue(errorQueueName);
	}
}
