package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqrfh2.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqrfh2Length2' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQRFH2 Structure<br>
 *  ****************************************************************<br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqrfh2CurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqrfh2 extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQRFH2 Structure
	 * ****************************************************************
	 * * Structure Length
	 */
	private final Elementary mqrfh2Length2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("36"));
	private final Elementary mqrfh2CurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("36"));
	
	/**
	 * Instantiate a new CmqvMqrfh2 with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqrfh2(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqrfh2 bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqrfh2(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqrfh2Length2.
	 * @return the mqrfh2Length2 attribute reference
	 */
	public ElementaryRangeReference getMqrfh2Length2Reference() {
		return mqrfh2Length2.getReference();
	}

	/**
	 * Getter for mqrfh2Length2 attribute.
	 * @return mqrfh2Length2 attribute
	 */
	public int getMqrfh2Length2() {
		return mqrfh2Length2.getValue();
	}

	/**
	 * Setter for mqrfh2Length2 attribute.
	 * @param mqrfh2Length2 the new value of mqrfh2Length2
	 */
	public void setMqrfh2Length2(int mqrfh2Length2) {
		this.mqrfh2Length2.setValue(mqrfh2Length2);
	}
	/**
	 * Gets the reference for attribute mqrfh2CurrentLength.
	 * @return the mqrfh2CurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqrfh2CurrentLengthReference() {
		return mqrfh2CurrentLength.getReference();
	}

	/**
	 * Getter for mqrfh2CurrentLength attribute.
	 * @return mqrfh2CurrentLength attribute
	 */
	public int getMqrfh2CurrentLength() {
		return mqrfh2CurrentLength.getValue();
	}

	/**
	 * Setter for mqrfh2CurrentLength attribute.
	 * @param mqrfh2CurrentLength the new value of mqrfh2CurrentLength
	 */
	public void setMqrfh2CurrentLength(int mqrfh2CurrentLength) {
		this.mqrfh2CurrentLength.setValue(mqrfh2CurrentLength);
	}
}
