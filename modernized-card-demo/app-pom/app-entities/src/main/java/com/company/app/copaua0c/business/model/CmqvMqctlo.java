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
 * Data simplifier entity CmqvMqctlo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqctloStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCTLO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqctloVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqctloCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqctloLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqctloCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqctloNone' field, <br>
 *  * Consumer Control Options<br></p>
 * 
 * <p>About 'mqctloThreadAffinity' field, <br>
 * </p>
 * 
 * <p>About 'mqctloFailIfQuiescing' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqctlo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCTLO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqctloStrucId = new Elementary(root,new AlphanumericType(4),"CTLO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqctloVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqctloCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqctloLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqctloCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	
	/**
	 * * Consumer Control Options
	 */
	private final Elementary mqctloNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqctloThreadAffinity = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqctloFailIfQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	
	/**
	 * Instantiate a new CmqvMqctlo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqctlo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqctlo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqctlo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqctloStrucId.
	 * @return the mqctloStrucId attribute reference
	 */
	public ElementaryRangeReference getMqctloStrucIdReference() {
		return mqctloStrucId.getReference();
	}

	/**
	 * Getter for mqctloStrucId attribute.
	 * @return mqctloStrucId attribute
	 */
	public String getMqctloStrucId() {
		return mqctloStrucId.getValue();
	}

	/**
	 * Setter for mqctloStrucId attribute.
	 * @param mqctloStrucId the new value of mqctloStrucId
	 */
	public void setMqctloStrucId(String mqctloStrucId) {
		this.mqctloStrucId.setValue(mqctloStrucId);
	}
	/**
	 * Gets the reference for attribute mqctloVersion1.
	 * @return the mqctloVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqctloVersion1Reference() {
		return mqctloVersion1.getReference();
	}

	/**
	 * Getter for mqctloVersion1 attribute.
	 * @return mqctloVersion1 attribute
	 */
	public int getMqctloVersion1() {
		return mqctloVersion1.getValue();
	}

	/**
	 * Setter for mqctloVersion1 attribute.
	 * @param mqctloVersion1 the new value of mqctloVersion1
	 */
	public void setMqctloVersion1(int mqctloVersion1) {
		this.mqctloVersion1.setValue(mqctloVersion1);
	}
	/**
	 * Gets the reference for attribute mqctloCurrentVersion.
	 * @return the mqctloCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqctloCurrentVersionReference() {
		return mqctloCurrentVersion.getReference();
	}

	/**
	 * Getter for mqctloCurrentVersion attribute.
	 * @return mqctloCurrentVersion attribute
	 */
	public int getMqctloCurrentVersion() {
		return mqctloCurrentVersion.getValue();
	}

	/**
	 * Setter for mqctloCurrentVersion attribute.
	 * @param mqctloCurrentVersion the new value of mqctloCurrentVersion
	 */
	public void setMqctloCurrentVersion(int mqctloCurrentVersion) {
		this.mqctloCurrentVersion.setValue(mqctloCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqctloLength1.
	 * @return the mqctloLength1 attribute reference
	 */
	public ElementaryRangeReference getMqctloLength1Reference() {
		return mqctloLength1.getReference();
	}

	/**
	 * Getter for mqctloLength1 attribute.
	 * @return mqctloLength1 attribute
	 */
	public int getMqctloLength1() {
		return mqctloLength1.getValue();
	}

	/**
	 * Setter for mqctloLength1 attribute.
	 * @param mqctloLength1 the new value of mqctloLength1
	 */
	public void setMqctloLength1(int mqctloLength1) {
		this.mqctloLength1.setValue(mqctloLength1);
	}
	/**
	 * Gets the reference for attribute mqctloCurrentLength.
	 * @return the mqctloCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqctloCurrentLengthReference() {
		return mqctloCurrentLength.getReference();
	}

	/**
	 * Getter for mqctloCurrentLength attribute.
	 * @return mqctloCurrentLength attribute
	 */
	public int getMqctloCurrentLength() {
		return mqctloCurrentLength.getValue();
	}

	/**
	 * Setter for mqctloCurrentLength attribute.
	 * @param mqctloCurrentLength the new value of mqctloCurrentLength
	 */
	public void setMqctloCurrentLength(int mqctloCurrentLength) {
		this.mqctloCurrentLength.setValue(mqctloCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqctloNone.
	 * @return the mqctloNone attribute reference
	 */
	public ElementaryRangeReference getMqctloNoneReference() {
		return mqctloNone.getReference();
	}

	/**
	 * Getter for mqctloNone attribute.
	 * @return mqctloNone attribute
	 */
	public int getMqctloNone() {
		return mqctloNone.getValue();
	}

	/**
	 * Setter for mqctloNone attribute.
	 * @param mqctloNone the new value of mqctloNone
	 */
	public void setMqctloNone(int mqctloNone) {
		this.mqctloNone.setValue(mqctloNone);
	}
	/**
	 * Gets the reference for attribute mqctloThreadAffinity.
	 * @return the mqctloThreadAffinity attribute reference
	 */
	public ElementaryRangeReference getMqctloThreadAffinityReference() {
		return mqctloThreadAffinity.getReference();
	}

	/**
	 * Getter for mqctloThreadAffinity attribute.
	 * @return mqctloThreadAffinity attribute
	 */
	public int getMqctloThreadAffinity() {
		return mqctloThreadAffinity.getValue();
	}

	/**
	 * Setter for mqctloThreadAffinity attribute.
	 * @param mqctloThreadAffinity the new value of mqctloThreadAffinity
	 */
	public void setMqctloThreadAffinity(int mqctloThreadAffinity) {
		this.mqctloThreadAffinity.setValue(mqctloThreadAffinity);
	}
	/**
	 * Gets the reference for attribute mqctloFailIfQuiescing.
	 * @return the mqctloFailIfQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqctloFailIfQuiescingReference() {
		return mqctloFailIfQuiescing.getReference();
	}

	/**
	 * Getter for mqctloFailIfQuiescing attribute.
	 * @return mqctloFailIfQuiescing attribute
	 */
	public int getMqctloFailIfQuiescing() {
		return mqctloFailIfQuiescing.getValue();
	}

	/**
	 * Setter for mqctloFailIfQuiescing attribute.
	 * @param mqctloFailIfQuiescing the new value of mqctloFailIfQuiescing
	 */
	public void setMqctloFailIfQuiescing(int mqctloFailIfQuiescing) {
		this.mqctloFailIfQuiescing.setValue(mqctloFailIfQuiescing);
	}
}
