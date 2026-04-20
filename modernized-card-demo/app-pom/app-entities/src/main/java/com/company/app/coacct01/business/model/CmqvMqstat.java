package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqstat.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqstatTypeAsyncError' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSTAT Function<br>
 *  ****************************************************************<br>
 *  * Stat Options<br></p>
 * 
 * <p>About 'mqstatTypeReconnection' field, <br>
 * </p>
 * 
 * <p>About 'mqstatTypeReconnectionError' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqstat extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSTAT Function
	 * ****************************************************************
	 * * Stat Options
	 */
	private final Elementary mqstatTypeAsyncError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqstatTypeReconnection = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqstatTypeReconnectionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * Instantiate a new CmqvMqstat with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqstat(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqstat bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqstat(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqstatTypeAsyncError.
	 * @return the mqstatTypeAsyncError attribute reference
	 */
	public ElementaryRangeReference getMqstatTypeAsyncErrorReference() {
		return mqstatTypeAsyncError.getReference();
	}

	/**
	 * Getter for mqstatTypeAsyncError attribute.
	 * @return mqstatTypeAsyncError attribute
	 */
	public int getMqstatTypeAsyncError() {
		return mqstatTypeAsyncError.getValue();
	}

	/**
	 * Setter for mqstatTypeAsyncError attribute.
	 * @param mqstatTypeAsyncError the new value of mqstatTypeAsyncError
	 */
	public void setMqstatTypeAsyncError(int mqstatTypeAsyncError) {
		this.mqstatTypeAsyncError.setValue(mqstatTypeAsyncError);
	}
	/**
	 * Gets the reference for attribute mqstatTypeReconnection.
	 * @return the mqstatTypeReconnection attribute reference
	 */
	public ElementaryRangeReference getMqstatTypeReconnectionReference() {
		return mqstatTypeReconnection.getReference();
	}

	/**
	 * Getter for mqstatTypeReconnection attribute.
	 * @return mqstatTypeReconnection attribute
	 */
	public int getMqstatTypeReconnection() {
		return mqstatTypeReconnection.getValue();
	}

	/**
	 * Setter for mqstatTypeReconnection attribute.
	 * @param mqstatTypeReconnection the new value of mqstatTypeReconnection
	 */
	public void setMqstatTypeReconnection(int mqstatTypeReconnection) {
		this.mqstatTypeReconnection.setValue(mqstatTypeReconnection);
	}
	/**
	 * Gets the reference for attribute mqstatTypeReconnectionError.
	 * @return the mqstatTypeReconnectionError attribute reference
	 */
	public ElementaryRangeReference getMqstatTypeReconnectionErrorReference() {
		return mqstatTypeReconnectionError.getReference();
	}

	/**
	 * Getter for mqstatTypeReconnectionError attribute.
	 * @return mqstatTypeReconnectionError attribute
	 */
	public int getMqstatTypeReconnectionError() {
		return mqstatTypeReconnectionError.getValue();
	}

	/**
	 * Setter for mqstatTypeReconnectionError attribute.
	 * @param mqstatTypeReconnectionError the new value of mqstatTypeReconnectionError
	 */
	public void setMqstatTypeReconnectionError(int mqstatTypeReconnectionError) {
		this.mqstatTypeReconnectionError.setValue(mqstatTypeReconnectionError);
	}
}
