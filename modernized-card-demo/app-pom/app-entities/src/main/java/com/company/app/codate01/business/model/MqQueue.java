package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity MqQueue.
<pre>
 * 
 * Legacy Documentation:<br>
 *  **********************************************<br>
 *  *             MQ FIELDS                     **<br>
 *  **********************************************<br>
</pre>
 * 
 * <p>About 'mqQueue' field, <br>
 *  **********************************************<br>
 *  *             MQ FIELDS                     **<br>
 *  **********************************************<br></p>
 * 
 * @see RecordEntity
 */
public class MqQueue extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * **********************************************
	 * *             MQ FIELDS                     **
	 * **********************************************
	 */
	private final Elementary mqQueue = new Elementary(root,new AlphanumericType(48));
	
	/**
	 * Instantiate a new MqQueue with a default record.
	 * @param configuration the configuration
	 */
	public MqQueue(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqQueue bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqQueue(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqQueue.
	 * @return the mqQueue attribute reference
	 */
	public ElementaryRangeReference getMqQueueReference() {
		return mqQueue.getReference();
	}

	/**
	 * Getter for mqQueue attribute.
	 * @return mqQueue attribute
	 */
	public String getMqQueue() {
		return mqQueue.getValue();
	}

	/**
	 * Setter for mqQueue attribute.
	 * @param mqQueue the new value of mqQueue
	 */
	public void setMqQueue(String mqQueue) {
		this.mqQueue.setValue(mqQueue);
	}
}
