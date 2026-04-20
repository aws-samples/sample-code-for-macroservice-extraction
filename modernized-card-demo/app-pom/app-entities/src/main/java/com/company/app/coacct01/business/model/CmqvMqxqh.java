package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqxqh.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqxqhStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQXQH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqxqhVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqxqhCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqxqhLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqxqhCurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqxqh extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQXQH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqxqhStrucId = new Elementary(root,new AlphanumericType(4),"XQH ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqxqhVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqxqhCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqxqhLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("428"));
	private final Elementary mqxqhCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("428"));
	
	/**
	 * Instantiate a new CmqvMqxqh with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqxqh(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqxqh bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqxqh(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqxqhStrucId.
	 * @return the mqxqhStrucId attribute reference
	 */
	public ElementaryRangeReference getMqxqhStrucIdReference() {
		return mqxqhStrucId.getReference();
	}

	/**
	 * Getter for mqxqhStrucId attribute.
	 * @return mqxqhStrucId attribute
	 */
	public String getMqxqhStrucId() {
		return mqxqhStrucId.getValue();
	}

	/**
	 * Setter for mqxqhStrucId attribute.
	 * @param mqxqhStrucId the new value of mqxqhStrucId
	 */
	public void setMqxqhStrucId(String mqxqhStrucId) {
		this.mqxqhStrucId.setValue(mqxqhStrucId);
	}
	/**
	 * Gets the reference for attribute mqxqhVersion1.
	 * @return the mqxqhVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqxqhVersion1Reference() {
		return mqxqhVersion1.getReference();
	}

	/**
	 * Getter for mqxqhVersion1 attribute.
	 * @return mqxqhVersion1 attribute
	 */
	public int getMqxqhVersion1() {
		return mqxqhVersion1.getValue();
	}

	/**
	 * Setter for mqxqhVersion1 attribute.
	 * @param mqxqhVersion1 the new value of mqxqhVersion1
	 */
	public void setMqxqhVersion1(int mqxqhVersion1) {
		this.mqxqhVersion1.setValue(mqxqhVersion1);
	}
	/**
	 * Gets the reference for attribute mqxqhCurrentVersion.
	 * @return the mqxqhCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqxqhCurrentVersionReference() {
		return mqxqhCurrentVersion.getReference();
	}

	/**
	 * Getter for mqxqhCurrentVersion attribute.
	 * @return mqxqhCurrentVersion attribute
	 */
	public int getMqxqhCurrentVersion() {
		return mqxqhCurrentVersion.getValue();
	}

	/**
	 * Setter for mqxqhCurrentVersion attribute.
	 * @param mqxqhCurrentVersion the new value of mqxqhCurrentVersion
	 */
	public void setMqxqhCurrentVersion(int mqxqhCurrentVersion) {
		this.mqxqhCurrentVersion.setValue(mqxqhCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqxqhLength1.
	 * @return the mqxqhLength1 attribute reference
	 */
	public ElementaryRangeReference getMqxqhLength1Reference() {
		return mqxqhLength1.getReference();
	}

	/**
	 * Getter for mqxqhLength1 attribute.
	 * @return mqxqhLength1 attribute
	 */
	public int getMqxqhLength1() {
		return mqxqhLength1.getValue();
	}

	/**
	 * Setter for mqxqhLength1 attribute.
	 * @param mqxqhLength1 the new value of mqxqhLength1
	 */
	public void setMqxqhLength1(int mqxqhLength1) {
		this.mqxqhLength1.setValue(mqxqhLength1);
	}
	/**
	 * Gets the reference for attribute mqxqhCurrentLength.
	 * @return the mqxqhCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqxqhCurrentLengthReference() {
		return mqxqhCurrentLength.getReference();
	}

	/**
	 * Getter for mqxqhCurrentLength attribute.
	 * @return mqxqhCurrentLength attribute
	 */
	public int getMqxqhCurrentLength() {
		return mqxqhCurrentLength.getValue();
	}

	/**
	 * Setter for mqxqhCurrentLength attribute.
	 * @param mqxqhCurrentLength the new value of mqxqhCurrentLength
	 */
	public void setMqxqhCurrentLength(int mqxqhCurrentLength) {
		this.mqxqhCurrentLength.setValue(mqxqhCurrentLength);
	}
}
