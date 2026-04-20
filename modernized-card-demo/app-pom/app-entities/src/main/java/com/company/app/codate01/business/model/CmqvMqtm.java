package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqtm.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqtmStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQTM Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqtmVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqtmCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqtmLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqtmCurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqtm extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQTM Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqtmStrucId = new Elementary(root,new AlphanumericType(4),"TM  ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqtmVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqtmCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqtmLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("684"));
	private final Elementary mqtmCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("684"));
	
	/**
	 * Instantiate a new CmqvMqtm with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqtm(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqtm bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqtm(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqtmStrucId.
	 * @return the mqtmStrucId attribute reference
	 */
	public ElementaryRangeReference getMqtmStrucIdReference() {
		return mqtmStrucId.getReference();
	}

	/**
	 * Getter for mqtmStrucId attribute.
	 * @return mqtmStrucId attribute
	 */
	public String getMqtmStrucId() {
		return mqtmStrucId.getValue();
	}

	/**
	 * Setter for mqtmStrucId attribute.
	 * @param mqtmStrucId the new value of mqtmStrucId
	 */
	public void setMqtmStrucId(String mqtmStrucId) {
		this.mqtmStrucId.setValue(mqtmStrucId);
	}
	/**
	 * Gets the reference for attribute mqtmVersion1.
	 * @return the mqtmVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqtmVersion1Reference() {
		return mqtmVersion1.getReference();
	}

	/**
	 * Getter for mqtmVersion1 attribute.
	 * @return mqtmVersion1 attribute
	 */
	public int getMqtmVersion1() {
		return mqtmVersion1.getValue();
	}

	/**
	 * Setter for mqtmVersion1 attribute.
	 * @param mqtmVersion1 the new value of mqtmVersion1
	 */
	public void setMqtmVersion1(int mqtmVersion1) {
		this.mqtmVersion1.setValue(mqtmVersion1);
	}
	/**
	 * Gets the reference for attribute mqtmCurrentVersion.
	 * @return the mqtmCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqtmCurrentVersionReference() {
		return mqtmCurrentVersion.getReference();
	}

	/**
	 * Getter for mqtmCurrentVersion attribute.
	 * @return mqtmCurrentVersion attribute
	 */
	public int getMqtmCurrentVersion() {
		return mqtmCurrentVersion.getValue();
	}

	/**
	 * Setter for mqtmCurrentVersion attribute.
	 * @param mqtmCurrentVersion the new value of mqtmCurrentVersion
	 */
	public void setMqtmCurrentVersion(int mqtmCurrentVersion) {
		this.mqtmCurrentVersion.setValue(mqtmCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqtmLength1.
	 * @return the mqtmLength1 attribute reference
	 */
	public ElementaryRangeReference getMqtmLength1Reference() {
		return mqtmLength1.getReference();
	}

	/**
	 * Getter for mqtmLength1 attribute.
	 * @return mqtmLength1 attribute
	 */
	public int getMqtmLength1() {
		return mqtmLength1.getValue();
	}

	/**
	 * Setter for mqtmLength1 attribute.
	 * @param mqtmLength1 the new value of mqtmLength1
	 */
	public void setMqtmLength1(int mqtmLength1) {
		this.mqtmLength1.setValue(mqtmLength1);
	}
	/**
	 * Gets the reference for attribute mqtmCurrentLength.
	 * @return the mqtmCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqtmCurrentLengthReference() {
		return mqtmCurrentLength.getReference();
	}

	/**
	 * Getter for mqtmCurrentLength attribute.
	 * @return mqtmCurrentLength attribute
	 */
	public int getMqtmCurrentLength() {
		return mqtmCurrentLength.getValue();
	}

	/**
	 * Setter for mqtmCurrentLength attribute.
	 * @param mqtmCurrentLength the new value of mqtmCurrentLength
	 */
	public void setMqtmCurrentLength(int mqtmCurrentLength) {
		this.mqtmCurrentLength.setValue(mqtmCurrentLength);
	}
}
