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
 * Data simplifier entity CmqvMqsmpo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqsmpoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSMPO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqsmpoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqsmpoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqsmpoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqsmpoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqsmpoSetFirst' field, <br>
 *  * Set Message Property Options<br></p>
 * 
 * <p>About 'mqsmpoSetPropUnderCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqsmpoSetPropAfterCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqsmpoAppendProperty' field, <br>
 * </p>
 * 
 * <p>About 'mqsmpoSetPropBeforeCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqsmpoNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqsmpo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSMPO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqsmpoStrucId = new Elementary(root,new AlphanumericType(4),"SMPO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqsmpoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsmpoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqsmpoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqsmpoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	
	/**
	 * * Set Message Property Options
	 */
	private final Elementary mqsmpoSetFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsmpoSetPropUnderCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsmpoSetPropAfterCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqsmpoAppendProperty = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqsmpoSetPropBeforeCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqsmpoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqsmpo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqsmpo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqsmpo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqsmpo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqsmpoStrucId.
	 * @return the mqsmpoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqsmpoStrucIdReference() {
		return mqsmpoStrucId.getReference();
	}

	/**
	 * Getter for mqsmpoStrucId attribute.
	 * @return mqsmpoStrucId attribute
	 */
	public String getMqsmpoStrucId() {
		return mqsmpoStrucId.getValue();
	}

	/**
	 * Setter for mqsmpoStrucId attribute.
	 * @param mqsmpoStrucId the new value of mqsmpoStrucId
	 */
	public void setMqsmpoStrucId(String mqsmpoStrucId) {
		this.mqsmpoStrucId.setValue(mqsmpoStrucId);
	}
	/**
	 * Gets the reference for attribute mqsmpoVersion1.
	 * @return the mqsmpoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqsmpoVersion1Reference() {
		return mqsmpoVersion1.getReference();
	}

	/**
	 * Getter for mqsmpoVersion1 attribute.
	 * @return mqsmpoVersion1 attribute
	 */
	public int getMqsmpoVersion1() {
		return mqsmpoVersion1.getValue();
	}

	/**
	 * Setter for mqsmpoVersion1 attribute.
	 * @param mqsmpoVersion1 the new value of mqsmpoVersion1
	 */
	public void setMqsmpoVersion1(int mqsmpoVersion1) {
		this.mqsmpoVersion1.setValue(mqsmpoVersion1);
	}
	/**
	 * Gets the reference for attribute mqsmpoCurrentVersion.
	 * @return the mqsmpoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqsmpoCurrentVersionReference() {
		return mqsmpoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqsmpoCurrentVersion attribute.
	 * @return mqsmpoCurrentVersion attribute
	 */
	public int getMqsmpoCurrentVersion() {
		return mqsmpoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqsmpoCurrentVersion attribute.
	 * @param mqsmpoCurrentVersion the new value of mqsmpoCurrentVersion
	 */
	public void setMqsmpoCurrentVersion(int mqsmpoCurrentVersion) {
		this.mqsmpoCurrentVersion.setValue(mqsmpoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqsmpoLength1.
	 * @return the mqsmpoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqsmpoLength1Reference() {
		return mqsmpoLength1.getReference();
	}

	/**
	 * Getter for mqsmpoLength1 attribute.
	 * @return mqsmpoLength1 attribute
	 */
	public int getMqsmpoLength1() {
		return mqsmpoLength1.getValue();
	}

	/**
	 * Setter for mqsmpoLength1 attribute.
	 * @param mqsmpoLength1 the new value of mqsmpoLength1
	 */
	public void setMqsmpoLength1(int mqsmpoLength1) {
		this.mqsmpoLength1.setValue(mqsmpoLength1);
	}
	/**
	 * Gets the reference for attribute mqsmpoCurrentLength.
	 * @return the mqsmpoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqsmpoCurrentLengthReference() {
		return mqsmpoCurrentLength.getReference();
	}

	/**
	 * Getter for mqsmpoCurrentLength attribute.
	 * @return mqsmpoCurrentLength attribute
	 */
	public int getMqsmpoCurrentLength() {
		return mqsmpoCurrentLength.getValue();
	}

	/**
	 * Setter for mqsmpoCurrentLength attribute.
	 * @param mqsmpoCurrentLength the new value of mqsmpoCurrentLength
	 */
	public void setMqsmpoCurrentLength(int mqsmpoCurrentLength) {
		this.mqsmpoCurrentLength.setValue(mqsmpoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqsmpoSetFirst.
	 * @return the mqsmpoSetFirst attribute reference
	 */
	public ElementaryRangeReference getMqsmpoSetFirstReference() {
		return mqsmpoSetFirst.getReference();
	}

	/**
	 * Getter for mqsmpoSetFirst attribute.
	 * @return mqsmpoSetFirst attribute
	 */
	public int getMqsmpoSetFirst() {
		return mqsmpoSetFirst.getValue();
	}

	/**
	 * Setter for mqsmpoSetFirst attribute.
	 * @param mqsmpoSetFirst the new value of mqsmpoSetFirst
	 */
	public void setMqsmpoSetFirst(int mqsmpoSetFirst) {
		this.mqsmpoSetFirst.setValue(mqsmpoSetFirst);
	}
	/**
	 * Gets the reference for attribute mqsmpoSetPropUnderCursor.
	 * @return the mqsmpoSetPropUnderCursor attribute reference
	 */
	public ElementaryRangeReference getMqsmpoSetPropUnderCursorReference() {
		return mqsmpoSetPropUnderCursor.getReference();
	}

	/**
	 * Getter for mqsmpoSetPropUnderCursor attribute.
	 * @return mqsmpoSetPropUnderCursor attribute
	 */
	public int getMqsmpoSetPropUnderCursor() {
		return mqsmpoSetPropUnderCursor.getValue();
	}

	/**
	 * Setter for mqsmpoSetPropUnderCursor attribute.
	 * @param mqsmpoSetPropUnderCursor the new value of mqsmpoSetPropUnderCursor
	 */
	public void setMqsmpoSetPropUnderCursor(int mqsmpoSetPropUnderCursor) {
		this.mqsmpoSetPropUnderCursor.setValue(mqsmpoSetPropUnderCursor);
	}
	/**
	 * Gets the reference for attribute mqsmpoSetPropAfterCursor.
	 * @return the mqsmpoSetPropAfterCursor attribute reference
	 */
	public ElementaryRangeReference getMqsmpoSetPropAfterCursorReference() {
		return mqsmpoSetPropAfterCursor.getReference();
	}

	/**
	 * Getter for mqsmpoSetPropAfterCursor attribute.
	 * @return mqsmpoSetPropAfterCursor attribute
	 */
	public int getMqsmpoSetPropAfterCursor() {
		return mqsmpoSetPropAfterCursor.getValue();
	}

	/**
	 * Setter for mqsmpoSetPropAfterCursor attribute.
	 * @param mqsmpoSetPropAfterCursor the new value of mqsmpoSetPropAfterCursor
	 */
	public void setMqsmpoSetPropAfterCursor(int mqsmpoSetPropAfterCursor) {
		this.mqsmpoSetPropAfterCursor.setValue(mqsmpoSetPropAfterCursor);
	}
	/**
	 * Gets the reference for attribute mqsmpoAppendProperty.
	 * @return the mqsmpoAppendProperty attribute reference
	 */
	public ElementaryRangeReference getMqsmpoAppendPropertyReference() {
		return mqsmpoAppendProperty.getReference();
	}

	/**
	 * Getter for mqsmpoAppendProperty attribute.
	 * @return mqsmpoAppendProperty attribute
	 */
	public int getMqsmpoAppendProperty() {
		return mqsmpoAppendProperty.getValue();
	}

	/**
	 * Setter for mqsmpoAppendProperty attribute.
	 * @param mqsmpoAppendProperty the new value of mqsmpoAppendProperty
	 */
	public void setMqsmpoAppendProperty(int mqsmpoAppendProperty) {
		this.mqsmpoAppendProperty.setValue(mqsmpoAppendProperty);
	}
	/**
	 * Gets the reference for attribute mqsmpoSetPropBeforeCursor.
	 * @return the mqsmpoSetPropBeforeCursor attribute reference
	 */
	public ElementaryRangeReference getMqsmpoSetPropBeforeCursorReference() {
		return mqsmpoSetPropBeforeCursor.getReference();
	}

	/**
	 * Getter for mqsmpoSetPropBeforeCursor attribute.
	 * @return mqsmpoSetPropBeforeCursor attribute
	 */
	public int getMqsmpoSetPropBeforeCursor() {
		return mqsmpoSetPropBeforeCursor.getValue();
	}

	/**
	 * Setter for mqsmpoSetPropBeforeCursor attribute.
	 * @param mqsmpoSetPropBeforeCursor the new value of mqsmpoSetPropBeforeCursor
	 */
	public void setMqsmpoSetPropBeforeCursor(int mqsmpoSetPropBeforeCursor) {
		this.mqsmpoSetPropBeforeCursor.setValue(mqsmpoSetPropBeforeCursor);
	}
	/**
	 * Gets the reference for attribute mqsmpoNone.
	 * @return the mqsmpoNone attribute reference
	 */
	public ElementaryRangeReference getMqsmpoNoneReference() {
		return mqsmpoNone.getReference();
	}

	/**
	 * Getter for mqsmpoNone attribute.
	 * @return mqsmpoNone attribute
	 */
	public int getMqsmpoNone() {
		return mqsmpoNone.getValue();
	}

	/**
	 * Setter for mqsmpoNone attribute.
	 * @param mqsmpoNone the new value of mqsmpoNone
	 */
	public void setMqsmpoNone(int mqsmpoNone) {
		this.mqsmpoNone.setValue(mqsmpoNone);
	}
}
