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
 * Data simplifier entity CmqvMqimpo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqimpoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQIMPO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqimpoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqimpoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqimpoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqimpoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqimpoConvertType' field, <br>
 *  * Inquire Message Property Options<br></p>
 * 
 * <p>About 'mqimpoQueryLength' field, <br>
 * </p>
 * 
 * <p>About 'mqimpoInqFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqimpoInqNext' field, <br>
 * </p>
 * 
 * <p>About 'mqimpoInqPropUnderCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqimpoConvertValue' field, <br>
 * </p>
 * 
 * <p>About 'mqimpoNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqimpo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQIMPO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqimpoStrucId = new Elementary(root,new AlphanumericType(4),"IMPO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqimpoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqimpoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqimpoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("60"));
	private final Elementary mqimpoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("60"));
	
	/**
	 * * Inquire Message Property Options
	 */
	private final Elementary mqimpoConvertType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqimpoQueryLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqimpoInqFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqimpoInqNext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqimpoInqPropUnderCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqimpoConvertValue = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqimpoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqimpo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqimpo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqimpo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqimpo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqimpoStrucId.
	 * @return the mqimpoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqimpoStrucIdReference() {
		return mqimpoStrucId.getReference();
	}

	/**
	 * Getter for mqimpoStrucId attribute.
	 * @return mqimpoStrucId attribute
	 */
	public String getMqimpoStrucId() {
		return mqimpoStrucId.getValue();
	}

	/**
	 * Setter for mqimpoStrucId attribute.
	 * @param mqimpoStrucId the new value of mqimpoStrucId
	 */
	public void setMqimpoStrucId(String mqimpoStrucId) {
		this.mqimpoStrucId.setValue(mqimpoStrucId);
	}
	/**
	 * Gets the reference for attribute mqimpoVersion1.
	 * @return the mqimpoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqimpoVersion1Reference() {
		return mqimpoVersion1.getReference();
	}

	/**
	 * Getter for mqimpoVersion1 attribute.
	 * @return mqimpoVersion1 attribute
	 */
	public int getMqimpoVersion1() {
		return mqimpoVersion1.getValue();
	}

	/**
	 * Setter for mqimpoVersion1 attribute.
	 * @param mqimpoVersion1 the new value of mqimpoVersion1
	 */
	public void setMqimpoVersion1(int mqimpoVersion1) {
		this.mqimpoVersion1.setValue(mqimpoVersion1);
	}
	/**
	 * Gets the reference for attribute mqimpoCurrentVersion.
	 * @return the mqimpoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqimpoCurrentVersionReference() {
		return mqimpoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqimpoCurrentVersion attribute.
	 * @return mqimpoCurrentVersion attribute
	 */
	public int getMqimpoCurrentVersion() {
		return mqimpoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqimpoCurrentVersion attribute.
	 * @param mqimpoCurrentVersion the new value of mqimpoCurrentVersion
	 */
	public void setMqimpoCurrentVersion(int mqimpoCurrentVersion) {
		this.mqimpoCurrentVersion.setValue(mqimpoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqimpoLength1.
	 * @return the mqimpoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqimpoLength1Reference() {
		return mqimpoLength1.getReference();
	}

	/**
	 * Getter for mqimpoLength1 attribute.
	 * @return mqimpoLength1 attribute
	 */
	public int getMqimpoLength1() {
		return mqimpoLength1.getValue();
	}

	/**
	 * Setter for mqimpoLength1 attribute.
	 * @param mqimpoLength1 the new value of mqimpoLength1
	 */
	public void setMqimpoLength1(int mqimpoLength1) {
		this.mqimpoLength1.setValue(mqimpoLength1);
	}
	/**
	 * Gets the reference for attribute mqimpoCurrentLength.
	 * @return the mqimpoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqimpoCurrentLengthReference() {
		return mqimpoCurrentLength.getReference();
	}

	/**
	 * Getter for mqimpoCurrentLength attribute.
	 * @return mqimpoCurrentLength attribute
	 */
	public int getMqimpoCurrentLength() {
		return mqimpoCurrentLength.getValue();
	}

	/**
	 * Setter for mqimpoCurrentLength attribute.
	 * @param mqimpoCurrentLength the new value of mqimpoCurrentLength
	 */
	public void setMqimpoCurrentLength(int mqimpoCurrentLength) {
		this.mqimpoCurrentLength.setValue(mqimpoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqimpoConvertType.
	 * @return the mqimpoConvertType attribute reference
	 */
	public ElementaryRangeReference getMqimpoConvertTypeReference() {
		return mqimpoConvertType.getReference();
	}

	/**
	 * Getter for mqimpoConvertType attribute.
	 * @return mqimpoConvertType attribute
	 */
	public int getMqimpoConvertType() {
		return mqimpoConvertType.getValue();
	}

	/**
	 * Setter for mqimpoConvertType attribute.
	 * @param mqimpoConvertType the new value of mqimpoConvertType
	 */
	public void setMqimpoConvertType(int mqimpoConvertType) {
		this.mqimpoConvertType.setValue(mqimpoConvertType);
	}
	/**
	 * Gets the reference for attribute mqimpoQueryLength.
	 * @return the mqimpoQueryLength attribute reference
	 */
	public ElementaryRangeReference getMqimpoQueryLengthReference() {
		return mqimpoQueryLength.getReference();
	}

	/**
	 * Getter for mqimpoQueryLength attribute.
	 * @return mqimpoQueryLength attribute
	 */
	public int getMqimpoQueryLength() {
		return mqimpoQueryLength.getValue();
	}

	/**
	 * Setter for mqimpoQueryLength attribute.
	 * @param mqimpoQueryLength the new value of mqimpoQueryLength
	 */
	public void setMqimpoQueryLength(int mqimpoQueryLength) {
		this.mqimpoQueryLength.setValue(mqimpoQueryLength);
	}
	/**
	 * Gets the reference for attribute mqimpoInqFirst.
	 * @return the mqimpoInqFirst attribute reference
	 */
	public ElementaryRangeReference getMqimpoInqFirstReference() {
		return mqimpoInqFirst.getReference();
	}

	/**
	 * Getter for mqimpoInqFirst attribute.
	 * @return mqimpoInqFirst attribute
	 */
	public int getMqimpoInqFirst() {
		return mqimpoInqFirst.getValue();
	}

	/**
	 * Setter for mqimpoInqFirst attribute.
	 * @param mqimpoInqFirst the new value of mqimpoInqFirst
	 */
	public void setMqimpoInqFirst(int mqimpoInqFirst) {
		this.mqimpoInqFirst.setValue(mqimpoInqFirst);
	}
	/**
	 * Gets the reference for attribute mqimpoInqNext.
	 * @return the mqimpoInqNext attribute reference
	 */
	public ElementaryRangeReference getMqimpoInqNextReference() {
		return mqimpoInqNext.getReference();
	}

	/**
	 * Getter for mqimpoInqNext attribute.
	 * @return mqimpoInqNext attribute
	 */
	public int getMqimpoInqNext() {
		return mqimpoInqNext.getValue();
	}

	/**
	 * Setter for mqimpoInqNext attribute.
	 * @param mqimpoInqNext the new value of mqimpoInqNext
	 */
	public void setMqimpoInqNext(int mqimpoInqNext) {
		this.mqimpoInqNext.setValue(mqimpoInqNext);
	}
	/**
	 * Gets the reference for attribute mqimpoInqPropUnderCursor.
	 * @return the mqimpoInqPropUnderCursor attribute reference
	 */
	public ElementaryRangeReference getMqimpoInqPropUnderCursorReference() {
		return mqimpoInqPropUnderCursor.getReference();
	}

	/**
	 * Getter for mqimpoInqPropUnderCursor attribute.
	 * @return mqimpoInqPropUnderCursor attribute
	 */
	public int getMqimpoInqPropUnderCursor() {
		return mqimpoInqPropUnderCursor.getValue();
	}

	/**
	 * Setter for mqimpoInqPropUnderCursor attribute.
	 * @param mqimpoInqPropUnderCursor the new value of mqimpoInqPropUnderCursor
	 */
	public void setMqimpoInqPropUnderCursor(int mqimpoInqPropUnderCursor) {
		this.mqimpoInqPropUnderCursor.setValue(mqimpoInqPropUnderCursor);
	}
	/**
	 * Gets the reference for attribute mqimpoConvertValue.
	 * @return the mqimpoConvertValue attribute reference
	 */
	public ElementaryRangeReference getMqimpoConvertValueReference() {
		return mqimpoConvertValue.getReference();
	}

	/**
	 * Getter for mqimpoConvertValue attribute.
	 * @return mqimpoConvertValue attribute
	 */
	public int getMqimpoConvertValue() {
		return mqimpoConvertValue.getValue();
	}

	/**
	 * Setter for mqimpoConvertValue attribute.
	 * @param mqimpoConvertValue the new value of mqimpoConvertValue
	 */
	public void setMqimpoConvertValue(int mqimpoConvertValue) {
		this.mqimpoConvertValue.setValue(mqimpoConvertValue);
	}
	/**
	 * Gets the reference for attribute mqimpoNone.
	 * @return the mqimpoNone attribute reference
	 */
	public ElementaryRangeReference getMqimpoNoneReference() {
		return mqimpoNone.getReference();
	}

	/**
	 * Getter for mqimpoNone attribute.
	 * @return mqimpoNone attribute
	 */
	public int getMqimpoNone() {
		return mqimpoNone.getValue();
	}

	/**
	 * Setter for mqimpoNone attribute.
	 * @param mqimpoNone the new value of mqimpoNone
	 */
	public void setMqimpoNone(int mqimpoNone) {
		this.mqimpoNone.setValue(mqimpoNone);
	}
}
