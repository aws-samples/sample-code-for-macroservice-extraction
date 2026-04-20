package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqsr.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqsrActionPublication' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSUBRQ Function<br>
 *  ****************************************************************<br>
 *  * Action<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqsr extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSUBRQ Function
	 * ****************************************************************
	 * * Action
	 */
	private final Elementary mqsrActionPublication = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * Instantiate a new CmqvMqsr with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqsr(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqsr bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqsr(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqsrActionPublication.
	 * @return the mqsrActionPublication attribute reference
	 */
	public ElementaryRangeReference getMqsrActionPublicationReference() {
		return mqsrActionPublication.getReference();
	}

	/**
	 * Getter for mqsrActionPublication attribute.
	 * @return mqsrActionPublication attribute
	 */
	public int getMqsrActionPublication() {
		return mqsrActionPublication.getValue();
	}

	/**
	 * Setter for mqsrActionPublication attribute.
	 * @param mqsrActionPublication the new value of mqsrActionPublication
	 */
	public void setMqsrActionPublication(int mqsrActionPublication) {
		this.mqsrActionPublication.setValue(mqsrActionPublication);
	}
}
