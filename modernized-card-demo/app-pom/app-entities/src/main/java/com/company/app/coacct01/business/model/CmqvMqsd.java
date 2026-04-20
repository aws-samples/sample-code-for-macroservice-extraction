package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqsd.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqsdStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSD Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqsdVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqsdCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqsdLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqsdCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqsidNone' field, <br>
 *  * Security Identifier<br></p>
 * 
 * <p>About 'mqsidtNone' field, <br>
 *  * Security Identifier Types<br></p>
 * 
 * <p>About 'mqsidtNtSecurityId' field, <br>
 * </p>
 * 
 * <p>About 'mqsidtWasSecurityId' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqsd extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSD Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqsdStrucId = new Elementary(root,new AlphanumericType(4),"SD  ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqsdVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsdCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqsdLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("312"));
	private final Elementary mqsdCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("312"));
	
	/**
	 * * Security Identifier
	 */
	private final Elementary mqsidNone = new Elementary(root,new AlphanumericType(40),Record.LOW_VALUES);
	
	/**
	 * * Security Identifier Types
	 */
	private final Elementary mqsidtNone = new Elementary(root,new AlphanumericType(1),Record.LOW_VALUES);
	private final Elementary mqsidtNtSecurityId = new Elementary(root,new AlphanumericType(1),hexBytes("01"));
	private final Elementary mqsidtWasSecurityId = new Elementary(root,new AlphanumericType(1),hexBytes("02"));
	
	/**
	 * Instantiate a new CmqvMqsd with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqsd(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqsd bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqsd(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqsdStrucId.
	 * @return the mqsdStrucId attribute reference
	 */
	public ElementaryRangeReference getMqsdStrucIdReference() {
		return mqsdStrucId.getReference();
	}

	/**
	 * Getter for mqsdStrucId attribute.
	 * @return mqsdStrucId attribute
	 */
	public String getMqsdStrucId() {
		return mqsdStrucId.getValue();
	}

	/**
	 * Setter for mqsdStrucId attribute.
	 * @param mqsdStrucId the new value of mqsdStrucId
	 */
	public void setMqsdStrucId(String mqsdStrucId) {
		this.mqsdStrucId.setValue(mqsdStrucId);
	}
	/**
	 * Gets the reference for attribute mqsdVersion1.
	 * @return the mqsdVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqsdVersion1Reference() {
		return mqsdVersion1.getReference();
	}

	/**
	 * Getter for mqsdVersion1 attribute.
	 * @return mqsdVersion1 attribute
	 */
	public int getMqsdVersion1() {
		return mqsdVersion1.getValue();
	}

	/**
	 * Setter for mqsdVersion1 attribute.
	 * @param mqsdVersion1 the new value of mqsdVersion1
	 */
	public void setMqsdVersion1(int mqsdVersion1) {
		this.mqsdVersion1.setValue(mqsdVersion1);
	}
	/**
	 * Gets the reference for attribute mqsdCurrentVersion.
	 * @return the mqsdCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqsdCurrentVersionReference() {
		return mqsdCurrentVersion.getReference();
	}

	/**
	 * Getter for mqsdCurrentVersion attribute.
	 * @return mqsdCurrentVersion attribute
	 */
	public int getMqsdCurrentVersion() {
		return mqsdCurrentVersion.getValue();
	}

	/**
	 * Setter for mqsdCurrentVersion attribute.
	 * @param mqsdCurrentVersion the new value of mqsdCurrentVersion
	 */
	public void setMqsdCurrentVersion(int mqsdCurrentVersion) {
		this.mqsdCurrentVersion.setValue(mqsdCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqsdLength1.
	 * @return the mqsdLength1 attribute reference
	 */
	public ElementaryRangeReference getMqsdLength1Reference() {
		return mqsdLength1.getReference();
	}

	/**
	 * Getter for mqsdLength1 attribute.
	 * @return mqsdLength1 attribute
	 */
	public int getMqsdLength1() {
		return mqsdLength1.getValue();
	}

	/**
	 * Setter for mqsdLength1 attribute.
	 * @param mqsdLength1 the new value of mqsdLength1
	 */
	public void setMqsdLength1(int mqsdLength1) {
		this.mqsdLength1.setValue(mqsdLength1);
	}
	/**
	 * Gets the reference for attribute mqsdCurrentLength.
	 * @return the mqsdCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqsdCurrentLengthReference() {
		return mqsdCurrentLength.getReference();
	}

	/**
	 * Getter for mqsdCurrentLength attribute.
	 * @return mqsdCurrentLength attribute
	 */
	public int getMqsdCurrentLength() {
		return mqsdCurrentLength.getValue();
	}

	/**
	 * Setter for mqsdCurrentLength attribute.
	 * @param mqsdCurrentLength the new value of mqsdCurrentLength
	 */
	public void setMqsdCurrentLength(int mqsdCurrentLength) {
		this.mqsdCurrentLength.setValue(mqsdCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqsidNone.
	 * @return the mqsidNone attribute reference
	 */
	public ElementaryRangeReference getMqsidNoneReference() {
		return mqsidNone.getReference();
	}

	/**
	 * Getter for mqsidNone attribute.
	 * @return mqsidNone attribute
	 */
	public String getMqsidNone() {
		return mqsidNone.getValue();
	}

	/**
	 * Setter for mqsidNone attribute.
	 * @param mqsidNone the new value of mqsidNone
	 */
	public void setMqsidNone(String mqsidNone) {
		this.mqsidNone.setValue(mqsidNone);
	}
	/**
	 * Gets the reference for attribute mqsidtNone.
	 * @return the mqsidtNone attribute reference
	 */
	public ElementaryRangeReference getMqsidtNoneReference() {
		return mqsidtNone.getReference();
	}

	/**
	 * Getter for mqsidtNone attribute.
	 * @return mqsidtNone attribute
	 */
	public String getMqsidtNone() {
		return mqsidtNone.getValue();
	}

	/**
	 * Setter for mqsidtNone attribute.
	 * @param mqsidtNone the new value of mqsidtNone
	 */
	public void setMqsidtNone(String mqsidtNone) {
		this.mqsidtNone.setValue(mqsidtNone);
	}
	/**
	 * Gets the reference for attribute mqsidtNtSecurityId.
	 * @return the mqsidtNtSecurityId attribute reference
	 */
	public ElementaryRangeReference getMqsidtNtSecurityIdReference() {
		return mqsidtNtSecurityId.getReference();
	}

	/**
	 * Getter for mqsidtNtSecurityId attribute.
	 * @return mqsidtNtSecurityId attribute
	 */
	public String getMqsidtNtSecurityId() {
		return mqsidtNtSecurityId.getValue();
	}

	/**
	 * Setter for mqsidtNtSecurityId attribute.
	 * @param mqsidtNtSecurityId the new value of mqsidtNtSecurityId
	 */
	public void setMqsidtNtSecurityId(String mqsidtNtSecurityId) {
		this.mqsidtNtSecurityId.setValue(mqsidtNtSecurityId);
	}
	/**
	 * Gets the reference for attribute mqsidtWasSecurityId.
	 * @return the mqsidtWasSecurityId attribute reference
	 */
	public ElementaryRangeReference getMqsidtWasSecurityIdReference() {
		return mqsidtWasSecurityId.getReference();
	}

	/**
	 * Getter for mqsidtWasSecurityId attribute.
	 * @return mqsidtWasSecurityId attribute
	 */
	public String getMqsidtWasSecurityId() {
		return mqsidtWasSecurityId.getValue();
	}

	/**
	 * Setter for mqsidtWasSecurityId attribute.
	 * @param mqsidtWasSecurityId the new value of mqsidtWasSecurityId
	 */
	public void setMqsidtWasSecurityId(String mqsidtWasSecurityId) {
		this.mqsidtWasSecurityId.setValue(mqsidtWasSecurityId);
	}
}
