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
 * Data simplifier entity CmqvMqrfh.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqrfhStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQRFH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqrfhVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqrfhVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqrfhStrucLengthFixed' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqrfhStrucLengthFixed2' field, <br>
 * </p>
 * 
 * <p>About 'mqrfhLength1' field, <br>
 * </p>
 * 
 * <p>About 'mqrfhCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqrfhNone' field, <br>
 *  * Flags<br></p>
 * 
 * <p>About 'mqrfhNoFlags' field, <br>
 * </p>
 * 
 * <p>About 'mqrfhFlagsRestrictedMask' field, <br>
 * </p>
 * 
 * <p>About 'mqnvsApplType' field, <br>
 *  * MQRFH2 flags in the restricted mask are reserved for MQ use:<br>
 *  * 0x80000000 - MQRFH_INTERNAL - This flag indicates the RFH2<br>
 *  * header was created by IBM MQ for internal use.<br>
 *  * Names for Name/Value String<br></p>
 * 
 * <p>About 'mqnvsMsgType' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqrfh extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQRFH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqrfhStrucId = new Elementary(root,new AlphanumericType(4),"RFH ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqrfhVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqrfhVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqrfhStrucLengthFixed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqrfhStrucLengthFixed2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("36"));
	private final Elementary mqrfhLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqrfhCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqrfhNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqrfhNoFlags = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqrfhFlagsRestrictedMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-65536"));
	
	/**
	 * * MQRFH2 flags in the restricted mask are reserved for MQ use:
	 * * 0x80000000 - MQRFH_INTERNAL - This flag indicates the RFH2
	 * * header was created by IBM MQ for internal use.
	 * * Names for Name/Value String
	 */
	private final Elementary mqnvsApplType = new Elementary(root,new AlphanumericType(12),"OPT_APP_GRP ");
	private final Elementary mqnvsMsgType = new Elementary(root,new AlphanumericType(13),"OPT_MSG_TYPE ");
	
	/**
	 * Instantiate a new CmqvMqrfh with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqrfh(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqrfh bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqrfh(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqrfhStrucId.
	 * @return the mqrfhStrucId attribute reference
	 */
	public ElementaryRangeReference getMqrfhStrucIdReference() {
		return mqrfhStrucId.getReference();
	}

	/**
	 * Getter for mqrfhStrucId attribute.
	 * @return mqrfhStrucId attribute
	 */
	public String getMqrfhStrucId() {
		return mqrfhStrucId.getValue();
	}

	/**
	 * Setter for mqrfhStrucId attribute.
	 * @param mqrfhStrucId the new value of mqrfhStrucId
	 */
	public void setMqrfhStrucId(String mqrfhStrucId) {
		this.mqrfhStrucId.setValue(mqrfhStrucId);
	}
	/**
	 * Gets the reference for attribute mqrfhVersion1.
	 * @return the mqrfhVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqrfhVersion1Reference() {
		return mqrfhVersion1.getReference();
	}

	/**
	 * Getter for mqrfhVersion1 attribute.
	 * @return mqrfhVersion1 attribute
	 */
	public int getMqrfhVersion1() {
		return mqrfhVersion1.getValue();
	}

	/**
	 * Setter for mqrfhVersion1 attribute.
	 * @param mqrfhVersion1 the new value of mqrfhVersion1
	 */
	public void setMqrfhVersion1(int mqrfhVersion1) {
		this.mqrfhVersion1.setValue(mqrfhVersion1);
	}
	/**
	 * Gets the reference for attribute mqrfhVersion2.
	 * @return the mqrfhVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqrfhVersion2Reference() {
		return mqrfhVersion2.getReference();
	}

	/**
	 * Getter for mqrfhVersion2 attribute.
	 * @return mqrfhVersion2 attribute
	 */
	public int getMqrfhVersion2() {
		return mqrfhVersion2.getValue();
	}

	/**
	 * Setter for mqrfhVersion2 attribute.
	 * @param mqrfhVersion2 the new value of mqrfhVersion2
	 */
	public void setMqrfhVersion2(int mqrfhVersion2) {
		this.mqrfhVersion2.setValue(mqrfhVersion2);
	}
	/**
	 * Gets the reference for attribute mqrfhStrucLengthFixed.
	 * @return the mqrfhStrucLengthFixed attribute reference
	 */
	public ElementaryRangeReference getMqrfhStrucLengthFixedReference() {
		return mqrfhStrucLengthFixed.getReference();
	}

	/**
	 * Getter for mqrfhStrucLengthFixed attribute.
	 * @return mqrfhStrucLengthFixed attribute
	 */
	public int getMqrfhStrucLengthFixed() {
		return mqrfhStrucLengthFixed.getValue();
	}

	/**
	 * Setter for mqrfhStrucLengthFixed attribute.
	 * @param mqrfhStrucLengthFixed the new value of mqrfhStrucLengthFixed
	 */
	public void setMqrfhStrucLengthFixed(int mqrfhStrucLengthFixed) {
		this.mqrfhStrucLengthFixed.setValue(mqrfhStrucLengthFixed);
	}
	/**
	 * Gets the reference for attribute mqrfhStrucLengthFixed2.
	 * @return the mqrfhStrucLengthFixed2 attribute reference
	 */
	public ElementaryRangeReference getMqrfhStrucLengthFixed2Reference() {
		return mqrfhStrucLengthFixed2.getReference();
	}

	/**
	 * Getter for mqrfhStrucLengthFixed2 attribute.
	 * @return mqrfhStrucLengthFixed2 attribute
	 */
	public int getMqrfhStrucLengthFixed2() {
		return mqrfhStrucLengthFixed2.getValue();
	}

	/**
	 * Setter for mqrfhStrucLengthFixed2 attribute.
	 * @param mqrfhStrucLengthFixed2 the new value of mqrfhStrucLengthFixed2
	 */
	public void setMqrfhStrucLengthFixed2(int mqrfhStrucLengthFixed2) {
		this.mqrfhStrucLengthFixed2.setValue(mqrfhStrucLengthFixed2);
	}
	/**
	 * Gets the reference for attribute mqrfhLength1.
	 * @return the mqrfhLength1 attribute reference
	 */
	public ElementaryRangeReference getMqrfhLength1Reference() {
		return mqrfhLength1.getReference();
	}

	/**
	 * Getter for mqrfhLength1 attribute.
	 * @return mqrfhLength1 attribute
	 */
	public int getMqrfhLength1() {
		return mqrfhLength1.getValue();
	}

	/**
	 * Setter for mqrfhLength1 attribute.
	 * @param mqrfhLength1 the new value of mqrfhLength1
	 */
	public void setMqrfhLength1(int mqrfhLength1) {
		this.mqrfhLength1.setValue(mqrfhLength1);
	}
	/**
	 * Gets the reference for attribute mqrfhCurrentLength.
	 * @return the mqrfhCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqrfhCurrentLengthReference() {
		return mqrfhCurrentLength.getReference();
	}

	/**
	 * Getter for mqrfhCurrentLength attribute.
	 * @return mqrfhCurrentLength attribute
	 */
	public int getMqrfhCurrentLength() {
		return mqrfhCurrentLength.getValue();
	}

	/**
	 * Setter for mqrfhCurrentLength attribute.
	 * @param mqrfhCurrentLength the new value of mqrfhCurrentLength
	 */
	public void setMqrfhCurrentLength(int mqrfhCurrentLength) {
		this.mqrfhCurrentLength.setValue(mqrfhCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqrfhNone.
	 * @return the mqrfhNone attribute reference
	 */
	public ElementaryRangeReference getMqrfhNoneReference() {
		return mqrfhNone.getReference();
	}

	/**
	 * Getter for mqrfhNone attribute.
	 * @return mqrfhNone attribute
	 */
	public int getMqrfhNone() {
		return mqrfhNone.getValue();
	}

	/**
	 * Setter for mqrfhNone attribute.
	 * @param mqrfhNone the new value of mqrfhNone
	 */
	public void setMqrfhNone(int mqrfhNone) {
		this.mqrfhNone.setValue(mqrfhNone);
	}
	/**
	 * Gets the reference for attribute mqrfhNoFlags.
	 * @return the mqrfhNoFlags attribute reference
	 */
	public ElementaryRangeReference getMqrfhNoFlagsReference() {
		return mqrfhNoFlags.getReference();
	}

	/**
	 * Getter for mqrfhNoFlags attribute.
	 * @return mqrfhNoFlags attribute
	 */
	public int getMqrfhNoFlags() {
		return mqrfhNoFlags.getValue();
	}

	/**
	 * Setter for mqrfhNoFlags attribute.
	 * @param mqrfhNoFlags the new value of mqrfhNoFlags
	 */
	public void setMqrfhNoFlags(int mqrfhNoFlags) {
		this.mqrfhNoFlags.setValue(mqrfhNoFlags);
	}
	/**
	 * Gets the reference for attribute mqrfhFlagsRestrictedMask.
	 * @return the mqrfhFlagsRestrictedMask attribute reference
	 */
	public ElementaryRangeReference getMqrfhFlagsRestrictedMaskReference() {
		return mqrfhFlagsRestrictedMask.getReference();
	}

	/**
	 * Getter for mqrfhFlagsRestrictedMask attribute.
	 * @return mqrfhFlagsRestrictedMask attribute
	 */
	public int getMqrfhFlagsRestrictedMask() {
		return mqrfhFlagsRestrictedMask.getValue();
	}

	/**
	 * Setter for mqrfhFlagsRestrictedMask attribute.
	 * @param mqrfhFlagsRestrictedMask the new value of mqrfhFlagsRestrictedMask
	 */
	public void setMqrfhFlagsRestrictedMask(int mqrfhFlagsRestrictedMask) {
		this.mqrfhFlagsRestrictedMask.setValue(mqrfhFlagsRestrictedMask);
	}
	/**
	 * Gets the reference for attribute mqnvsApplType.
	 * @return the mqnvsApplType attribute reference
	 */
	public ElementaryRangeReference getMqnvsApplTypeReference() {
		return mqnvsApplType.getReference();
	}

	/**
	 * Getter for mqnvsApplType attribute.
	 * @return mqnvsApplType attribute
	 */
	public String getMqnvsApplType() {
		return mqnvsApplType.getValue();
	}

	/**
	 * Setter for mqnvsApplType attribute.
	 * @param mqnvsApplType the new value of mqnvsApplType
	 */
	public void setMqnvsApplType(String mqnvsApplType) {
		this.mqnvsApplType.setValue(mqnvsApplType);
	}
	/**
	 * Gets the reference for attribute mqnvsMsgType.
	 * @return the mqnvsMsgType attribute reference
	 */
	public ElementaryRangeReference getMqnvsMsgTypeReference() {
		return mqnvsMsgType.getReference();
	}

	/**
	 * Getter for mqnvsMsgType attribute.
	 * @return mqnvsMsgType attribute
	 */
	public String getMqnvsMsgType() {
		return mqnvsMsgType.getValue();
	}

	/**
	 * Setter for mqnvsMsgType attribute.
	 * @param mqnvsMsgType the new value of mqnvsMsgType
	 */
	public void setMqnvsMsgType(String mqnvsMsgType) {
		this.mqnvsMsgType.setValue(mqnvsMsgType);
	}
}
