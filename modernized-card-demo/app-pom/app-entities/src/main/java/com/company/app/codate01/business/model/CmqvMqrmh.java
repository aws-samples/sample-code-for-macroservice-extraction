package com.company.app.codate01.business.model;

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
 * Data simplifier entity CmqvMqrmh.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqrmhStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQRMH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqrmhVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqrmhCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqrmhLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqrmhCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqrmhfLast' field, <br>
 *  * Flags<br></p>
 * 
 * <p>About 'mqrmhfNotLast' field, <br>
 * </p>
 * 
 * <p>About 'mqoiiNone' field, <br>
 *  * Object Instance Identifier<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqrmh extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQRMH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqrmhStrucId = new Elementary(root,new AlphanumericType(4),"RMH ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqrmhVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqrmhCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqrmhLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("108"));
	private final Elementary mqrmhCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("108"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqrmhfLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqrmhfNotLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Object Instance Identifier
	 */
	private final Elementary mqoiiNone = new Elementary(root,new AlphanumericType(24),Record.LOW_VALUES);
	
	/**
	 * Instantiate a new CmqvMqrmh with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqrmh(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqrmh bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqrmh(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqrmhStrucId.
	 * @return the mqrmhStrucId attribute reference
	 */
	public ElementaryRangeReference getMqrmhStrucIdReference() {
		return mqrmhStrucId.getReference();
	}

	/**
	 * Getter for mqrmhStrucId attribute.
	 * @return mqrmhStrucId attribute
	 */
	public String getMqrmhStrucId() {
		return mqrmhStrucId.getValue();
	}

	/**
	 * Setter for mqrmhStrucId attribute.
	 * @param mqrmhStrucId the new value of mqrmhStrucId
	 */
	public void setMqrmhStrucId(String mqrmhStrucId) {
		this.mqrmhStrucId.setValue(mqrmhStrucId);
	}
	/**
	 * Gets the reference for attribute mqrmhVersion1.
	 * @return the mqrmhVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqrmhVersion1Reference() {
		return mqrmhVersion1.getReference();
	}

	/**
	 * Getter for mqrmhVersion1 attribute.
	 * @return mqrmhVersion1 attribute
	 */
	public int getMqrmhVersion1() {
		return mqrmhVersion1.getValue();
	}

	/**
	 * Setter for mqrmhVersion1 attribute.
	 * @param mqrmhVersion1 the new value of mqrmhVersion1
	 */
	public void setMqrmhVersion1(int mqrmhVersion1) {
		this.mqrmhVersion1.setValue(mqrmhVersion1);
	}
	/**
	 * Gets the reference for attribute mqrmhCurrentVersion.
	 * @return the mqrmhCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqrmhCurrentVersionReference() {
		return mqrmhCurrentVersion.getReference();
	}

	/**
	 * Getter for mqrmhCurrentVersion attribute.
	 * @return mqrmhCurrentVersion attribute
	 */
	public int getMqrmhCurrentVersion() {
		return mqrmhCurrentVersion.getValue();
	}

	/**
	 * Setter for mqrmhCurrentVersion attribute.
	 * @param mqrmhCurrentVersion the new value of mqrmhCurrentVersion
	 */
	public void setMqrmhCurrentVersion(int mqrmhCurrentVersion) {
		this.mqrmhCurrentVersion.setValue(mqrmhCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqrmhLength1.
	 * @return the mqrmhLength1 attribute reference
	 */
	public ElementaryRangeReference getMqrmhLength1Reference() {
		return mqrmhLength1.getReference();
	}

	/**
	 * Getter for mqrmhLength1 attribute.
	 * @return mqrmhLength1 attribute
	 */
	public int getMqrmhLength1() {
		return mqrmhLength1.getValue();
	}

	/**
	 * Setter for mqrmhLength1 attribute.
	 * @param mqrmhLength1 the new value of mqrmhLength1
	 */
	public void setMqrmhLength1(int mqrmhLength1) {
		this.mqrmhLength1.setValue(mqrmhLength1);
	}
	/**
	 * Gets the reference for attribute mqrmhCurrentLength.
	 * @return the mqrmhCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqrmhCurrentLengthReference() {
		return mqrmhCurrentLength.getReference();
	}

	/**
	 * Getter for mqrmhCurrentLength attribute.
	 * @return mqrmhCurrentLength attribute
	 */
	public int getMqrmhCurrentLength() {
		return mqrmhCurrentLength.getValue();
	}

	/**
	 * Setter for mqrmhCurrentLength attribute.
	 * @param mqrmhCurrentLength the new value of mqrmhCurrentLength
	 */
	public void setMqrmhCurrentLength(int mqrmhCurrentLength) {
		this.mqrmhCurrentLength.setValue(mqrmhCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqrmhfLast.
	 * @return the mqrmhfLast attribute reference
	 */
	public ElementaryRangeReference getMqrmhfLastReference() {
		return mqrmhfLast.getReference();
	}

	/**
	 * Getter for mqrmhfLast attribute.
	 * @return mqrmhfLast attribute
	 */
	public int getMqrmhfLast() {
		return mqrmhfLast.getValue();
	}

	/**
	 * Setter for mqrmhfLast attribute.
	 * @param mqrmhfLast the new value of mqrmhfLast
	 */
	public void setMqrmhfLast(int mqrmhfLast) {
		this.mqrmhfLast.setValue(mqrmhfLast);
	}
	/**
	 * Gets the reference for attribute mqrmhfNotLast.
	 * @return the mqrmhfNotLast attribute reference
	 */
	public ElementaryRangeReference getMqrmhfNotLastReference() {
		return mqrmhfNotLast.getReference();
	}

	/**
	 * Getter for mqrmhfNotLast attribute.
	 * @return mqrmhfNotLast attribute
	 */
	public int getMqrmhfNotLast() {
		return mqrmhfNotLast.getValue();
	}

	/**
	 * Setter for mqrmhfNotLast attribute.
	 * @param mqrmhfNotLast the new value of mqrmhfNotLast
	 */
	public void setMqrmhfNotLast(int mqrmhfNotLast) {
		this.mqrmhfNotLast.setValue(mqrmhfNotLast);
	}
	/**
	 * Gets the reference for attribute mqoiiNone.
	 * @return the mqoiiNone attribute reference
	 */
	public ElementaryRangeReference getMqoiiNoneReference() {
		return mqoiiNone.getReference();
	}

	/**
	 * Getter for mqoiiNone attribute.
	 * @return mqoiiNone attribute
	 */
	public String getMqoiiNone() {
		return mqoiiNone.getValue();
	}

	/**
	 * Setter for mqoiiNone attribute.
	 * @param mqoiiNone the new value of mqoiiNone
	 */
	public void setMqoiiNone(String mqoiiNone) {
		this.mqoiiNone.setValue(mqoiiNone);
	}
}
