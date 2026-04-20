package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqsts.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqstsStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSTS Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqstsVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqstsVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqstsCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqstsLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqstsLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqstsCurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqsts extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSTS Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqstsStrucId = new Elementary(root,new AlphanumericType(4),"STAT");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqstsVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqstsVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqstsCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqstsLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("224"));
	private final Elementary mqstsLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("272"));
	private final Elementary mqstsCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("272"));
	
	/**
	 * Instantiate a new CmqvMqsts with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqsts(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqsts bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqsts(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqstsStrucId.
	 * @return the mqstsStrucId attribute reference
	 */
	public ElementaryRangeReference getMqstsStrucIdReference() {
		return mqstsStrucId.getReference();
	}

	/**
	 * Getter for mqstsStrucId attribute.
	 * @return mqstsStrucId attribute
	 */
	public String getMqstsStrucId() {
		return mqstsStrucId.getValue();
	}

	/**
	 * Setter for mqstsStrucId attribute.
	 * @param mqstsStrucId the new value of mqstsStrucId
	 */
	public void setMqstsStrucId(String mqstsStrucId) {
		this.mqstsStrucId.setValue(mqstsStrucId);
	}
	/**
	 * Gets the reference for attribute mqstsVersion1.
	 * @return the mqstsVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqstsVersion1Reference() {
		return mqstsVersion1.getReference();
	}

	/**
	 * Getter for mqstsVersion1 attribute.
	 * @return mqstsVersion1 attribute
	 */
	public int getMqstsVersion1() {
		return mqstsVersion1.getValue();
	}

	/**
	 * Setter for mqstsVersion1 attribute.
	 * @param mqstsVersion1 the new value of mqstsVersion1
	 */
	public void setMqstsVersion1(int mqstsVersion1) {
		this.mqstsVersion1.setValue(mqstsVersion1);
	}
	/**
	 * Gets the reference for attribute mqstsVersion2.
	 * @return the mqstsVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqstsVersion2Reference() {
		return mqstsVersion2.getReference();
	}

	/**
	 * Getter for mqstsVersion2 attribute.
	 * @return mqstsVersion2 attribute
	 */
	public int getMqstsVersion2() {
		return mqstsVersion2.getValue();
	}

	/**
	 * Setter for mqstsVersion2 attribute.
	 * @param mqstsVersion2 the new value of mqstsVersion2
	 */
	public void setMqstsVersion2(int mqstsVersion2) {
		this.mqstsVersion2.setValue(mqstsVersion2);
	}
	/**
	 * Gets the reference for attribute mqstsCurrentVersion.
	 * @return the mqstsCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqstsCurrentVersionReference() {
		return mqstsCurrentVersion.getReference();
	}

	/**
	 * Getter for mqstsCurrentVersion attribute.
	 * @return mqstsCurrentVersion attribute
	 */
	public int getMqstsCurrentVersion() {
		return mqstsCurrentVersion.getValue();
	}

	/**
	 * Setter for mqstsCurrentVersion attribute.
	 * @param mqstsCurrentVersion the new value of mqstsCurrentVersion
	 */
	public void setMqstsCurrentVersion(int mqstsCurrentVersion) {
		this.mqstsCurrentVersion.setValue(mqstsCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqstsLength1.
	 * @return the mqstsLength1 attribute reference
	 */
	public ElementaryRangeReference getMqstsLength1Reference() {
		return mqstsLength1.getReference();
	}

	/**
	 * Getter for mqstsLength1 attribute.
	 * @return mqstsLength1 attribute
	 */
	public int getMqstsLength1() {
		return mqstsLength1.getValue();
	}

	/**
	 * Setter for mqstsLength1 attribute.
	 * @param mqstsLength1 the new value of mqstsLength1
	 */
	public void setMqstsLength1(int mqstsLength1) {
		this.mqstsLength1.setValue(mqstsLength1);
	}
	/**
	 * Gets the reference for attribute mqstsLength2.
	 * @return the mqstsLength2 attribute reference
	 */
	public ElementaryRangeReference getMqstsLength2Reference() {
		return mqstsLength2.getReference();
	}

	/**
	 * Getter for mqstsLength2 attribute.
	 * @return mqstsLength2 attribute
	 */
	public int getMqstsLength2() {
		return mqstsLength2.getValue();
	}

	/**
	 * Setter for mqstsLength2 attribute.
	 * @param mqstsLength2 the new value of mqstsLength2
	 */
	public void setMqstsLength2(int mqstsLength2) {
		this.mqstsLength2.setValue(mqstsLength2);
	}
	/**
	 * Gets the reference for attribute mqstsCurrentLength.
	 * @return the mqstsCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqstsCurrentLengthReference() {
		return mqstsCurrentLength.getReference();
	}

	/**
	 * Getter for mqstsCurrentLength attribute.
	 * @return mqstsCurrentLength attribute
	 */
	public int getMqstsCurrentLength() {
		return mqstsCurrentLength.getValue();
	}

	/**
	 * Setter for mqstsCurrentLength attribute.
	 * @param mqstsCurrentLength the new value of mqstsCurrentLength
	 */
	public void setMqstsCurrentLength(int mqstsCurrentLength) {
		this.mqstsCurrentLength.setValue(mqstsCurrentLength);
	}
}
