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
 * Data simplifier entity CmqvMqcmho.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqcmhoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCMHO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqcmhoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqcmhoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcmhoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqcmhoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqcmhoDefaultValidation' field, <br>
 *  * Create Message Handle Options<br></p>
 * 
 * <p>About 'mqcmhoNoValidation' field, <br>
 * </p>
 * 
 * <p>About 'mqcmhoValidate' field, <br>
 * </p>
 * 
 * <p>About 'mqcmhoNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqcmho extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCMHO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqcmhoStrucId = new Elementary(root,new AlphanumericType(4),"CMHO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqcmhoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcmhoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqcmhoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqcmhoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	
	/**
	 * * Create Message Handle Options
	 */
	private final Elementary mqcmhoDefaultValidation = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcmhoNoValidation = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcmhoValidate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcmhoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqcmho with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqcmho(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqcmho bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqcmho(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqcmhoStrucId.
	 * @return the mqcmhoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqcmhoStrucIdReference() {
		return mqcmhoStrucId.getReference();
	}

	/**
	 * Getter for mqcmhoStrucId attribute.
	 * @return mqcmhoStrucId attribute
	 */
	public String getMqcmhoStrucId() {
		return mqcmhoStrucId.getValue();
	}

	/**
	 * Setter for mqcmhoStrucId attribute.
	 * @param mqcmhoStrucId the new value of mqcmhoStrucId
	 */
	public void setMqcmhoStrucId(String mqcmhoStrucId) {
		this.mqcmhoStrucId.setValue(mqcmhoStrucId);
	}
	/**
	 * Gets the reference for attribute mqcmhoVersion1.
	 * @return the mqcmhoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqcmhoVersion1Reference() {
		return mqcmhoVersion1.getReference();
	}

	/**
	 * Getter for mqcmhoVersion1 attribute.
	 * @return mqcmhoVersion1 attribute
	 */
	public int getMqcmhoVersion1() {
		return mqcmhoVersion1.getValue();
	}

	/**
	 * Setter for mqcmhoVersion1 attribute.
	 * @param mqcmhoVersion1 the new value of mqcmhoVersion1
	 */
	public void setMqcmhoVersion1(int mqcmhoVersion1) {
		this.mqcmhoVersion1.setValue(mqcmhoVersion1);
	}
	/**
	 * Gets the reference for attribute mqcmhoCurrentVersion.
	 * @return the mqcmhoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqcmhoCurrentVersionReference() {
		return mqcmhoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqcmhoCurrentVersion attribute.
	 * @return mqcmhoCurrentVersion attribute
	 */
	public int getMqcmhoCurrentVersion() {
		return mqcmhoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqcmhoCurrentVersion attribute.
	 * @param mqcmhoCurrentVersion the new value of mqcmhoCurrentVersion
	 */
	public void setMqcmhoCurrentVersion(int mqcmhoCurrentVersion) {
		this.mqcmhoCurrentVersion.setValue(mqcmhoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqcmhoLength1.
	 * @return the mqcmhoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqcmhoLength1Reference() {
		return mqcmhoLength1.getReference();
	}

	/**
	 * Getter for mqcmhoLength1 attribute.
	 * @return mqcmhoLength1 attribute
	 */
	public int getMqcmhoLength1() {
		return mqcmhoLength1.getValue();
	}

	/**
	 * Setter for mqcmhoLength1 attribute.
	 * @param mqcmhoLength1 the new value of mqcmhoLength1
	 */
	public void setMqcmhoLength1(int mqcmhoLength1) {
		this.mqcmhoLength1.setValue(mqcmhoLength1);
	}
	/**
	 * Gets the reference for attribute mqcmhoCurrentLength.
	 * @return the mqcmhoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqcmhoCurrentLengthReference() {
		return mqcmhoCurrentLength.getReference();
	}

	/**
	 * Getter for mqcmhoCurrentLength attribute.
	 * @return mqcmhoCurrentLength attribute
	 */
	public int getMqcmhoCurrentLength() {
		return mqcmhoCurrentLength.getValue();
	}

	/**
	 * Setter for mqcmhoCurrentLength attribute.
	 * @param mqcmhoCurrentLength the new value of mqcmhoCurrentLength
	 */
	public void setMqcmhoCurrentLength(int mqcmhoCurrentLength) {
		this.mqcmhoCurrentLength.setValue(mqcmhoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqcmhoDefaultValidation.
	 * @return the mqcmhoDefaultValidation attribute reference
	 */
	public ElementaryRangeReference getMqcmhoDefaultValidationReference() {
		return mqcmhoDefaultValidation.getReference();
	}

	/**
	 * Getter for mqcmhoDefaultValidation attribute.
	 * @return mqcmhoDefaultValidation attribute
	 */
	public int getMqcmhoDefaultValidation() {
		return mqcmhoDefaultValidation.getValue();
	}

	/**
	 * Setter for mqcmhoDefaultValidation attribute.
	 * @param mqcmhoDefaultValidation the new value of mqcmhoDefaultValidation
	 */
	public void setMqcmhoDefaultValidation(int mqcmhoDefaultValidation) {
		this.mqcmhoDefaultValidation.setValue(mqcmhoDefaultValidation);
	}
	/**
	 * Gets the reference for attribute mqcmhoNoValidation.
	 * @return the mqcmhoNoValidation attribute reference
	 */
	public ElementaryRangeReference getMqcmhoNoValidationReference() {
		return mqcmhoNoValidation.getReference();
	}

	/**
	 * Getter for mqcmhoNoValidation attribute.
	 * @return mqcmhoNoValidation attribute
	 */
	public int getMqcmhoNoValidation() {
		return mqcmhoNoValidation.getValue();
	}

	/**
	 * Setter for mqcmhoNoValidation attribute.
	 * @param mqcmhoNoValidation the new value of mqcmhoNoValidation
	 */
	public void setMqcmhoNoValidation(int mqcmhoNoValidation) {
		this.mqcmhoNoValidation.setValue(mqcmhoNoValidation);
	}
	/**
	 * Gets the reference for attribute mqcmhoValidate.
	 * @return the mqcmhoValidate attribute reference
	 */
	public ElementaryRangeReference getMqcmhoValidateReference() {
		return mqcmhoValidate.getReference();
	}

	/**
	 * Getter for mqcmhoValidate attribute.
	 * @return mqcmhoValidate attribute
	 */
	public int getMqcmhoValidate() {
		return mqcmhoValidate.getValue();
	}

	/**
	 * Setter for mqcmhoValidate attribute.
	 * @param mqcmhoValidate the new value of mqcmhoValidate
	 */
	public void setMqcmhoValidate(int mqcmhoValidate) {
		this.mqcmhoValidate.setValue(mqcmhoValidate);
	}
	/**
	 * Gets the reference for attribute mqcmhoNone.
	 * @return the mqcmhoNone attribute reference
	 */
	public ElementaryRangeReference getMqcmhoNoneReference() {
		return mqcmhoNone.getReference();
	}

	/**
	 * Getter for mqcmhoNone attribute.
	 * @return mqcmhoNone attribute
	 */
	public int getMqcmhoNone() {
		return mqcmhoNone.getValue();
	}

	/**
	 * Setter for mqcmhoNone attribute.
	 * @param mqcmhoNone the new value of mqcmhoNone
	 */
	public void setMqcmhoNone(int mqcmhoNone) {
		this.mqcmhoNone.setValue(mqcmhoNone);
	}
}
