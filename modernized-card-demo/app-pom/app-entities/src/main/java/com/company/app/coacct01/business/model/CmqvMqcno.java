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
 * Data simplifier entity CmqvMqcno.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqcnoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCNO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqcnoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqcnoVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoVersion3' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoVersion4' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoVersion5' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoVersion6' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoVersion7' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqcnoLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoLength3' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoLength4' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoLength5' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoLength6' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoLength7' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoStandardBinding' field, <br>
 *  * Connect Options<br></p>
 * 
 * <p>About 'mqcnoFastpathBinding' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoSerializeConnTagQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoSerializeConnTagQsg' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoRestrictConnTagQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoRestrictConnTagQsg' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoHandleShareNone' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoHandleShareBlock' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoHandleShareNoBlock' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoSharedBinding' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoIsolatedBinding' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoLocalBinding' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoClientBinding' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoAccountingMqiEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoAccountingMqiDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoAccountingQEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoAccountingQDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoNoConvSharing' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoAllConvsShare' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoCdForOutputOnly' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoUseCdSelection' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoGenerateConnTag' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoReconnectAsDef' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoReconnect' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoReconnectDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoReconnectQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoActivityTraceEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoActivityTraceDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqcnoNone' field, <br>
 * </p>
 * 
 * <p>About 'mqctNone' field, <br>
 *  * Queue Manager Connection Tag<br></p>
 * 
 * <p>About 'mqconnidNone' field, <br>
 *  * Connection Identifier<br></p>
 * 
 * <p>About 'mqanNone' field, <br>
 *  * Application Name<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqcno extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCNO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqcnoStrucId = new Elementary(root,new AlphanumericType(4),"CNO ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqcnoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcnoVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcnoVersion3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqcnoVersion4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcnoVersion5 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqcnoVersion6 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqcnoVersion7 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	private final Elementary mqcnoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqcnoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqcnoLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqcnoLength3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("148"));
	private final Elementary mqcnoLength4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("156"));
	private final Elementary mqcnoLength5 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("188"));
	private final Elementary mqcnoLength6 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("208"));
	private final Elementary mqcnoLength7 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("240"));
	private final Elementary mqcnoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("240"));
	
	/**
	 * * Connect Options
	 */
	private final Elementary mqcnoStandardBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcnoFastpathBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcnoSerializeConnTagQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcnoSerializeConnTagQsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcnoRestrictConnTagQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqcnoRestrictConnTagQsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqcnoHandleShareNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqcnoHandleShareBlock = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqcnoHandleShareNoBlock = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqcnoSharedBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqcnoIsolatedBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqcnoLocalBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqcnoClientBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqcnoAccountingMqiEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4096"));
	private final Elementary mqcnoAccountingMqiDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	private final Elementary mqcnoAccountingQEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16384"));
	private final Elementary mqcnoAccountingQDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32768"));
	private final Elementary mqcnoNoConvSharing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqcnoAllConvsShare = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262144"));
	private final Elementary mqcnoCdForOutputOnly = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("524288"));
	private final Elementary mqcnoUseCdSelection = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1048576"));
	private final Elementary mqcnoGenerateConnTag = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097152"));
	private final Elementary mqcnoReconnectAsDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcnoReconnect = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16777216"));
	private final Elementary mqcnoReconnectDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("33554432"));
	private final Elementary mqcnoReconnectQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("67108864"));
	private final Elementary mqcnoActivityTraceEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("134217728"));
	private final Elementary mqcnoActivityTraceDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("268435456"));
	private final Elementary mqcnoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Queue Manager Connection Tag
	 */
	private final Elementary mqctNone = new Elementary(root,new AlphanumericType(128),Record.LOW_VALUES);
	
	/**
	 * * Connection Identifier
	 */
	private final Elementary mqconnidNone = new Elementary(root,new AlphanumericType(24),Record.LOW_VALUES);
	
	/**
	 * * Application Name
	 */
	private final Elementary mqanNone = new Elementary(root,new AlphanumericType(28)," ");
	
	/**
	 * Instantiate a new CmqvMqcno with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqcno(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqcno bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqcno(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqcnoStrucId.
	 * @return the mqcnoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqcnoStrucIdReference() {
		return mqcnoStrucId.getReference();
	}

	/**
	 * Getter for mqcnoStrucId attribute.
	 * @return mqcnoStrucId attribute
	 */
	public String getMqcnoStrucId() {
		return mqcnoStrucId.getValue();
	}

	/**
	 * Setter for mqcnoStrucId attribute.
	 * @param mqcnoStrucId the new value of mqcnoStrucId
	 */
	public void setMqcnoStrucId(String mqcnoStrucId) {
		this.mqcnoStrucId.setValue(mqcnoStrucId);
	}
	/**
	 * Gets the reference for attribute mqcnoVersion1.
	 * @return the mqcnoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqcnoVersion1Reference() {
		return mqcnoVersion1.getReference();
	}

	/**
	 * Getter for mqcnoVersion1 attribute.
	 * @return mqcnoVersion1 attribute
	 */
	public int getMqcnoVersion1() {
		return mqcnoVersion1.getValue();
	}

	/**
	 * Setter for mqcnoVersion1 attribute.
	 * @param mqcnoVersion1 the new value of mqcnoVersion1
	 */
	public void setMqcnoVersion1(int mqcnoVersion1) {
		this.mqcnoVersion1.setValue(mqcnoVersion1);
	}
	/**
	 * Gets the reference for attribute mqcnoVersion2.
	 * @return the mqcnoVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqcnoVersion2Reference() {
		return mqcnoVersion2.getReference();
	}

	/**
	 * Getter for mqcnoVersion2 attribute.
	 * @return mqcnoVersion2 attribute
	 */
	public int getMqcnoVersion2() {
		return mqcnoVersion2.getValue();
	}

	/**
	 * Setter for mqcnoVersion2 attribute.
	 * @param mqcnoVersion2 the new value of mqcnoVersion2
	 */
	public void setMqcnoVersion2(int mqcnoVersion2) {
		this.mqcnoVersion2.setValue(mqcnoVersion2);
	}
	/**
	 * Gets the reference for attribute mqcnoVersion3.
	 * @return the mqcnoVersion3 attribute reference
	 */
	public ElementaryRangeReference getMqcnoVersion3Reference() {
		return mqcnoVersion3.getReference();
	}

	/**
	 * Getter for mqcnoVersion3 attribute.
	 * @return mqcnoVersion3 attribute
	 */
	public int getMqcnoVersion3() {
		return mqcnoVersion3.getValue();
	}

	/**
	 * Setter for mqcnoVersion3 attribute.
	 * @param mqcnoVersion3 the new value of mqcnoVersion3
	 */
	public void setMqcnoVersion3(int mqcnoVersion3) {
		this.mqcnoVersion3.setValue(mqcnoVersion3);
	}
	/**
	 * Gets the reference for attribute mqcnoVersion4.
	 * @return the mqcnoVersion4 attribute reference
	 */
	public ElementaryRangeReference getMqcnoVersion4Reference() {
		return mqcnoVersion4.getReference();
	}

	/**
	 * Getter for mqcnoVersion4 attribute.
	 * @return mqcnoVersion4 attribute
	 */
	public int getMqcnoVersion4() {
		return mqcnoVersion4.getValue();
	}

	/**
	 * Setter for mqcnoVersion4 attribute.
	 * @param mqcnoVersion4 the new value of mqcnoVersion4
	 */
	public void setMqcnoVersion4(int mqcnoVersion4) {
		this.mqcnoVersion4.setValue(mqcnoVersion4);
	}
	/**
	 * Gets the reference for attribute mqcnoVersion5.
	 * @return the mqcnoVersion5 attribute reference
	 */
	public ElementaryRangeReference getMqcnoVersion5Reference() {
		return mqcnoVersion5.getReference();
	}

	/**
	 * Getter for mqcnoVersion5 attribute.
	 * @return mqcnoVersion5 attribute
	 */
	public int getMqcnoVersion5() {
		return mqcnoVersion5.getValue();
	}

	/**
	 * Setter for mqcnoVersion5 attribute.
	 * @param mqcnoVersion5 the new value of mqcnoVersion5
	 */
	public void setMqcnoVersion5(int mqcnoVersion5) {
		this.mqcnoVersion5.setValue(mqcnoVersion5);
	}
	/**
	 * Gets the reference for attribute mqcnoVersion6.
	 * @return the mqcnoVersion6 attribute reference
	 */
	public ElementaryRangeReference getMqcnoVersion6Reference() {
		return mqcnoVersion6.getReference();
	}

	/**
	 * Getter for mqcnoVersion6 attribute.
	 * @return mqcnoVersion6 attribute
	 */
	public int getMqcnoVersion6() {
		return mqcnoVersion6.getValue();
	}

	/**
	 * Setter for mqcnoVersion6 attribute.
	 * @param mqcnoVersion6 the new value of mqcnoVersion6
	 */
	public void setMqcnoVersion6(int mqcnoVersion6) {
		this.mqcnoVersion6.setValue(mqcnoVersion6);
	}
	/**
	 * Gets the reference for attribute mqcnoVersion7.
	 * @return the mqcnoVersion7 attribute reference
	 */
	public ElementaryRangeReference getMqcnoVersion7Reference() {
		return mqcnoVersion7.getReference();
	}

	/**
	 * Getter for mqcnoVersion7 attribute.
	 * @return mqcnoVersion7 attribute
	 */
	public int getMqcnoVersion7() {
		return mqcnoVersion7.getValue();
	}

	/**
	 * Setter for mqcnoVersion7 attribute.
	 * @param mqcnoVersion7 the new value of mqcnoVersion7
	 */
	public void setMqcnoVersion7(int mqcnoVersion7) {
		this.mqcnoVersion7.setValue(mqcnoVersion7);
	}
	/**
	 * Gets the reference for attribute mqcnoCurrentVersion.
	 * @return the mqcnoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqcnoCurrentVersionReference() {
		return mqcnoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqcnoCurrentVersion attribute.
	 * @return mqcnoCurrentVersion attribute
	 */
	public int getMqcnoCurrentVersion() {
		return mqcnoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqcnoCurrentVersion attribute.
	 * @param mqcnoCurrentVersion the new value of mqcnoCurrentVersion
	 */
	public void setMqcnoCurrentVersion(int mqcnoCurrentVersion) {
		this.mqcnoCurrentVersion.setValue(mqcnoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqcnoLength1.
	 * @return the mqcnoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqcnoLength1Reference() {
		return mqcnoLength1.getReference();
	}

	/**
	 * Getter for mqcnoLength1 attribute.
	 * @return mqcnoLength1 attribute
	 */
	public int getMqcnoLength1() {
		return mqcnoLength1.getValue();
	}

	/**
	 * Setter for mqcnoLength1 attribute.
	 * @param mqcnoLength1 the new value of mqcnoLength1
	 */
	public void setMqcnoLength1(int mqcnoLength1) {
		this.mqcnoLength1.setValue(mqcnoLength1);
	}
	/**
	 * Gets the reference for attribute mqcnoLength2.
	 * @return the mqcnoLength2 attribute reference
	 */
	public ElementaryRangeReference getMqcnoLength2Reference() {
		return mqcnoLength2.getReference();
	}

	/**
	 * Getter for mqcnoLength2 attribute.
	 * @return mqcnoLength2 attribute
	 */
	public int getMqcnoLength2() {
		return mqcnoLength2.getValue();
	}

	/**
	 * Setter for mqcnoLength2 attribute.
	 * @param mqcnoLength2 the new value of mqcnoLength2
	 */
	public void setMqcnoLength2(int mqcnoLength2) {
		this.mqcnoLength2.setValue(mqcnoLength2);
	}
	/**
	 * Gets the reference for attribute mqcnoLength3.
	 * @return the mqcnoLength3 attribute reference
	 */
	public ElementaryRangeReference getMqcnoLength3Reference() {
		return mqcnoLength3.getReference();
	}

	/**
	 * Getter for mqcnoLength3 attribute.
	 * @return mqcnoLength3 attribute
	 */
	public int getMqcnoLength3() {
		return mqcnoLength3.getValue();
	}

	/**
	 * Setter for mqcnoLength3 attribute.
	 * @param mqcnoLength3 the new value of mqcnoLength3
	 */
	public void setMqcnoLength3(int mqcnoLength3) {
		this.mqcnoLength3.setValue(mqcnoLength3);
	}
	/**
	 * Gets the reference for attribute mqcnoLength4.
	 * @return the mqcnoLength4 attribute reference
	 */
	public ElementaryRangeReference getMqcnoLength4Reference() {
		return mqcnoLength4.getReference();
	}

	/**
	 * Getter for mqcnoLength4 attribute.
	 * @return mqcnoLength4 attribute
	 */
	public int getMqcnoLength4() {
		return mqcnoLength4.getValue();
	}

	/**
	 * Setter for mqcnoLength4 attribute.
	 * @param mqcnoLength4 the new value of mqcnoLength4
	 */
	public void setMqcnoLength4(int mqcnoLength4) {
		this.mqcnoLength4.setValue(mqcnoLength4);
	}
	/**
	 * Gets the reference for attribute mqcnoLength5.
	 * @return the mqcnoLength5 attribute reference
	 */
	public ElementaryRangeReference getMqcnoLength5Reference() {
		return mqcnoLength5.getReference();
	}

	/**
	 * Getter for mqcnoLength5 attribute.
	 * @return mqcnoLength5 attribute
	 */
	public int getMqcnoLength5() {
		return mqcnoLength5.getValue();
	}

	/**
	 * Setter for mqcnoLength5 attribute.
	 * @param mqcnoLength5 the new value of mqcnoLength5
	 */
	public void setMqcnoLength5(int mqcnoLength5) {
		this.mqcnoLength5.setValue(mqcnoLength5);
	}
	/**
	 * Gets the reference for attribute mqcnoLength6.
	 * @return the mqcnoLength6 attribute reference
	 */
	public ElementaryRangeReference getMqcnoLength6Reference() {
		return mqcnoLength6.getReference();
	}

	/**
	 * Getter for mqcnoLength6 attribute.
	 * @return mqcnoLength6 attribute
	 */
	public int getMqcnoLength6() {
		return mqcnoLength6.getValue();
	}

	/**
	 * Setter for mqcnoLength6 attribute.
	 * @param mqcnoLength6 the new value of mqcnoLength6
	 */
	public void setMqcnoLength6(int mqcnoLength6) {
		this.mqcnoLength6.setValue(mqcnoLength6);
	}
	/**
	 * Gets the reference for attribute mqcnoLength7.
	 * @return the mqcnoLength7 attribute reference
	 */
	public ElementaryRangeReference getMqcnoLength7Reference() {
		return mqcnoLength7.getReference();
	}

	/**
	 * Getter for mqcnoLength7 attribute.
	 * @return mqcnoLength7 attribute
	 */
	public int getMqcnoLength7() {
		return mqcnoLength7.getValue();
	}

	/**
	 * Setter for mqcnoLength7 attribute.
	 * @param mqcnoLength7 the new value of mqcnoLength7
	 */
	public void setMqcnoLength7(int mqcnoLength7) {
		this.mqcnoLength7.setValue(mqcnoLength7);
	}
	/**
	 * Gets the reference for attribute mqcnoCurrentLength.
	 * @return the mqcnoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqcnoCurrentLengthReference() {
		return mqcnoCurrentLength.getReference();
	}

	/**
	 * Getter for mqcnoCurrentLength attribute.
	 * @return mqcnoCurrentLength attribute
	 */
	public int getMqcnoCurrentLength() {
		return mqcnoCurrentLength.getValue();
	}

	/**
	 * Setter for mqcnoCurrentLength attribute.
	 * @param mqcnoCurrentLength the new value of mqcnoCurrentLength
	 */
	public void setMqcnoCurrentLength(int mqcnoCurrentLength) {
		this.mqcnoCurrentLength.setValue(mqcnoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqcnoStandardBinding.
	 * @return the mqcnoStandardBinding attribute reference
	 */
	public ElementaryRangeReference getMqcnoStandardBindingReference() {
		return mqcnoStandardBinding.getReference();
	}

	/**
	 * Getter for mqcnoStandardBinding attribute.
	 * @return mqcnoStandardBinding attribute
	 */
	public int getMqcnoStandardBinding() {
		return mqcnoStandardBinding.getValue();
	}

	/**
	 * Setter for mqcnoStandardBinding attribute.
	 * @param mqcnoStandardBinding the new value of mqcnoStandardBinding
	 */
	public void setMqcnoStandardBinding(int mqcnoStandardBinding) {
		this.mqcnoStandardBinding.setValue(mqcnoStandardBinding);
	}
	/**
	 * Gets the reference for attribute mqcnoFastpathBinding.
	 * @return the mqcnoFastpathBinding attribute reference
	 */
	public ElementaryRangeReference getMqcnoFastpathBindingReference() {
		return mqcnoFastpathBinding.getReference();
	}

	/**
	 * Getter for mqcnoFastpathBinding attribute.
	 * @return mqcnoFastpathBinding attribute
	 */
	public int getMqcnoFastpathBinding() {
		return mqcnoFastpathBinding.getValue();
	}

	/**
	 * Setter for mqcnoFastpathBinding attribute.
	 * @param mqcnoFastpathBinding the new value of mqcnoFastpathBinding
	 */
	public void setMqcnoFastpathBinding(int mqcnoFastpathBinding) {
		this.mqcnoFastpathBinding.setValue(mqcnoFastpathBinding);
	}
	/**
	 * Gets the reference for attribute mqcnoSerializeConnTagQMgr.
	 * @return the mqcnoSerializeConnTagQMgr attribute reference
	 */
	public ElementaryRangeReference getMqcnoSerializeConnTagQMgrReference() {
		return mqcnoSerializeConnTagQMgr.getReference();
	}

	/**
	 * Getter for mqcnoSerializeConnTagQMgr attribute.
	 * @return mqcnoSerializeConnTagQMgr attribute
	 */
	public int getMqcnoSerializeConnTagQMgr() {
		return mqcnoSerializeConnTagQMgr.getValue();
	}

	/**
	 * Setter for mqcnoSerializeConnTagQMgr attribute.
	 * @param mqcnoSerializeConnTagQMgr the new value of mqcnoSerializeConnTagQMgr
	 */
	public void setMqcnoSerializeConnTagQMgr(int mqcnoSerializeConnTagQMgr) {
		this.mqcnoSerializeConnTagQMgr.setValue(mqcnoSerializeConnTagQMgr);
	}
	/**
	 * Gets the reference for attribute mqcnoSerializeConnTagQsg.
	 * @return the mqcnoSerializeConnTagQsg attribute reference
	 */
	public ElementaryRangeReference getMqcnoSerializeConnTagQsgReference() {
		return mqcnoSerializeConnTagQsg.getReference();
	}

	/**
	 * Getter for mqcnoSerializeConnTagQsg attribute.
	 * @return mqcnoSerializeConnTagQsg attribute
	 */
	public int getMqcnoSerializeConnTagQsg() {
		return mqcnoSerializeConnTagQsg.getValue();
	}

	/**
	 * Setter for mqcnoSerializeConnTagQsg attribute.
	 * @param mqcnoSerializeConnTagQsg the new value of mqcnoSerializeConnTagQsg
	 */
	public void setMqcnoSerializeConnTagQsg(int mqcnoSerializeConnTagQsg) {
		this.mqcnoSerializeConnTagQsg.setValue(mqcnoSerializeConnTagQsg);
	}
	/**
	 * Gets the reference for attribute mqcnoRestrictConnTagQMgr.
	 * @return the mqcnoRestrictConnTagQMgr attribute reference
	 */
	public ElementaryRangeReference getMqcnoRestrictConnTagQMgrReference() {
		return mqcnoRestrictConnTagQMgr.getReference();
	}

	/**
	 * Getter for mqcnoRestrictConnTagQMgr attribute.
	 * @return mqcnoRestrictConnTagQMgr attribute
	 */
	public int getMqcnoRestrictConnTagQMgr() {
		return mqcnoRestrictConnTagQMgr.getValue();
	}

	/**
	 * Setter for mqcnoRestrictConnTagQMgr attribute.
	 * @param mqcnoRestrictConnTagQMgr the new value of mqcnoRestrictConnTagQMgr
	 */
	public void setMqcnoRestrictConnTagQMgr(int mqcnoRestrictConnTagQMgr) {
		this.mqcnoRestrictConnTagQMgr.setValue(mqcnoRestrictConnTagQMgr);
	}
	/**
	 * Gets the reference for attribute mqcnoRestrictConnTagQsg.
	 * @return the mqcnoRestrictConnTagQsg attribute reference
	 */
	public ElementaryRangeReference getMqcnoRestrictConnTagQsgReference() {
		return mqcnoRestrictConnTagQsg.getReference();
	}

	/**
	 * Getter for mqcnoRestrictConnTagQsg attribute.
	 * @return mqcnoRestrictConnTagQsg attribute
	 */
	public int getMqcnoRestrictConnTagQsg() {
		return mqcnoRestrictConnTagQsg.getValue();
	}

	/**
	 * Setter for mqcnoRestrictConnTagQsg attribute.
	 * @param mqcnoRestrictConnTagQsg the new value of mqcnoRestrictConnTagQsg
	 */
	public void setMqcnoRestrictConnTagQsg(int mqcnoRestrictConnTagQsg) {
		this.mqcnoRestrictConnTagQsg.setValue(mqcnoRestrictConnTagQsg);
	}
	/**
	 * Gets the reference for attribute mqcnoHandleShareNone.
	 * @return the mqcnoHandleShareNone attribute reference
	 */
	public ElementaryRangeReference getMqcnoHandleShareNoneReference() {
		return mqcnoHandleShareNone.getReference();
	}

	/**
	 * Getter for mqcnoHandleShareNone attribute.
	 * @return mqcnoHandleShareNone attribute
	 */
	public int getMqcnoHandleShareNone() {
		return mqcnoHandleShareNone.getValue();
	}

	/**
	 * Setter for mqcnoHandleShareNone attribute.
	 * @param mqcnoHandleShareNone the new value of mqcnoHandleShareNone
	 */
	public void setMqcnoHandleShareNone(int mqcnoHandleShareNone) {
		this.mqcnoHandleShareNone.setValue(mqcnoHandleShareNone);
	}
	/**
	 * Gets the reference for attribute mqcnoHandleShareBlock.
	 * @return the mqcnoHandleShareBlock attribute reference
	 */
	public ElementaryRangeReference getMqcnoHandleShareBlockReference() {
		return mqcnoHandleShareBlock.getReference();
	}

	/**
	 * Getter for mqcnoHandleShareBlock attribute.
	 * @return mqcnoHandleShareBlock attribute
	 */
	public int getMqcnoHandleShareBlock() {
		return mqcnoHandleShareBlock.getValue();
	}

	/**
	 * Setter for mqcnoHandleShareBlock attribute.
	 * @param mqcnoHandleShareBlock the new value of mqcnoHandleShareBlock
	 */
	public void setMqcnoHandleShareBlock(int mqcnoHandleShareBlock) {
		this.mqcnoHandleShareBlock.setValue(mqcnoHandleShareBlock);
	}
	/**
	 * Gets the reference for attribute mqcnoHandleShareNoBlock.
	 * @return the mqcnoHandleShareNoBlock attribute reference
	 */
	public ElementaryRangeReference getMqcnoHandleShareNoBlockReference() {
		return mqcnoHandleShareNoBlock.getReference();
	}

	/**
	 * Getter for mqcnoHandleShareNoBlock attribute.
	 * @return mqcnoHandleShareNoBlock attribute
	 */
	public int getMqcnoHandleShareNoBlock() {
		return mqcnoHandleShareNoBlock.getValue();
	}

	/**
	 * Setter for mqcnoHandleShareNoBlock attribute.
	 * @param mqcnoHandleShareNoBlock the new value of mqcnoHandleShareNoBlock
	 */
	public void setMqcnoHandleShareNoBlock(int mqcnoHandleShareNoBlock) {
		this.mqcnoHandleShareNoBlock.setValue(mqcnoHandleShareNoBlock);
	}
	/**
	 * Gets the reference for attribute mqcnoSharedBinding.
	 * @return the mqcnoSharedBinding attribute reference
	 */
	public ElementaryRangeReference getMqcnoSharedBindingReference() {
		return mqcnoSharedBinding.getReference();
	}

	/**
	 * Getter for mqcnoSharedBinding attribute.
	 * @return mqcnoSharedBinding attribute
	 */
	public int getMqcnoSharedBinding() {
		return mqcnoSharedBinding.getValue();
	}

	/**
	 * Setter for mqcnoSharedBinding attribute.
	 * @param mqcnoSharedBinding the new value of mqcnoSharedBinding
	 */
	public void setMqcnoSharedBinding(int mqcnoSharedBinding) {
		this.mqcnoSharedBinding.setValue(mqcnoSharedBinding);
	}
	/**
	 * Gets the reference for attribute mqcnoIsolatedBinding.
	 * @return the mqcnoIsolatedBinding attribute reference
	 */
	public ElementaryRangeReference getMqcnoIsolatedBindingReference() {
		return mqcnoIsolatedBinding.getReference();
	}

	/**
	 * Getter for mqcnoIsolatedBinding attribute.
	 * @return mqcnoIsolatedBinding attribute
	 */
	public int getMqcnoIsolatedBinding() {
		return mqcnoIsolatedBinding.getValue();
	}

	/**
	 * Setter for mqcnoIsolatedBinding attribute.
	 * @param mqcnoIsolatedBinding the new value of mqcnoIsolatedBinding
	 */
	public void setMqcnoIsolatedBinding(int mqcnoIsolatedBinding) {
		this.mqcnoIsolatedBinding.setValue(mqcnoIsolatedBinding);
	}
	/**
	 * Gets the reference for attribute mqcnoLocalBinding.
	 * @return the mqcnoLocalBinding attribute reference
	 */
	public ElementaryRangeReference getMqcnoLocalBindingReference() {
		return mqcnoLocalBinding.getReference();
	}

	/**
	 * Getter for mqcnoLocalBinding attribute.
	 * @return mqcnoLocalBinding attribute
	 */
	public int getMqcnoLocalBinding() {
		return mqcnoLocalBinding.getValue();
	}

	/**
	 * Setter for mqcnoLocalBinding attribute.
	 * @param mqcnoLocalBinding the new value of mqcnoLocalBinding
	 */
	public void setMqcnoLocalBinding(int mqcnoLocalBinding) {
		this.mqcnoLocalBinding.setValue(mqcnoLocalBinding);
	}
	/**
	 * Gets the reference for attribute mqcnoClientBinding.
	 * @return the mqcnoClientBinding attribute reference
	 */
	public ElementaryRangeReference getMqcnoClientBindingReference() {
		return mqcnoClientBinding.getReference();
	}

	/**
	 * Getter for mqcnoClientBinding attribute.
	 * @return mqcnoClientBinding attribute
	 */
	public int getMqcnoClientBinding() {
		return mqcnoClientBinding.getValue();
	}

	/**
	 * Setter for mqcnoClientBinding attribute.
	 * @param mqcnoClientBinding the new value of mqcnoClientBinding
	 */
	public void setMqcnoClientBinding(int mqcnoClientBinding) {
		this.mqcnoClientBinding.setValue(mqcnoClientBinding);
	}
	/**
	 * Gets the reference for attribute mqcnoAccountingMqiEnabled.
	 * @return the mqcnoAccountingMqiEnabled attribute reference
	 */
	public ElementaryRangeReference getMqcnoAccountingMqiEnabledReference() {
		return mqcnoAccountingMqiEnabled.getReference();
	}

	/**
	 * Getter for mqcnoAccountingMqiEnabled attribute.
	 * @return mqcnoAccountingMqiEnabled attribute
	 */
	public int getMqcnoAccountingMqiEnabled() {
		return mqcnoAccountingMqiEnabled.getValue();
	}

	/**
	 * Setter for mqcnoAccountingMqiEnabled attribute.
	 * @param mqcnoAccountingMqiEnabled the new value of mqcnoAccountingMqiEnabled
	 */
	public void setMqcnoAccountingMqiEnabled(int mqcnoAccountingMqiEnabled) {
		this.mqcnoAccountingMqiEnabled.setValue(mqcnoAccountingMqiEnabled);
	}
	/**
	 * Gets the reference for attribute mqcnoAccountingMqiDisabled.
	 * @return the mqcnoAccountingMqiDisabled attribute reference
	 */
	public ElementaryRangeReference getMqcnoAccountingMqiDisabledReference() {
		return mqcnoAccountingMqiDisabled.getReference();
	}

	/**
	 * Getter for mqcnoAccountingMqiDisabled attribute.
	 * @return mqcnoAccountingMqiDisabled attribute
	 */
	public int getMqcnoAccountingMqiDisabled() {
		return mqcnoAccountingMqiDisabled.getValue();
	}

	/**
	 * Setter for mqcnoAccountingMqiDisabled attribute.
	 * @param mqcnoAccountingMqiDisabled the new value of mqcnoAccountingMqiDisabled
	 */
	public void setMqcnoAccountingMqiDisabled(int mqcnoAccountingMqiDisabled) {
		this.mqcnoAccountingMqiDisabled.setValue(mqcnoAccountingMqiDisabled);
	}
	/**
	 * Gets the reference for attribute mqcnoAccountingQEnabled.
	 * @return the mqcnoAccountingQEnabled attribute reference
	 */
	public ElementaryRangeReference getMqcnoAccountingQEnabledReference() {
		return mqcnoAccountingQEnabled.getReference();
	}

	/**
	 * Getter for mqcnoAccountingQEnabled attribute.
	 * @return mqcnoAccountingQEnabled attribute
	 */
	public int getMqcnoAccountingQEnabled() {
		return mqcnoAccountingQEnabled.getValue();
	}

	/**
	 * Setter for mqcnoAccountingQEnabled attribute.
	 * @param mqcnoAccountingQEnabled the new value of mqcnoAccountingQEnabled
	 */
	public void setMqcnoAccountingQEnabled(int mqcnoAccountingQEnabled) {
		this.mqcnoAccountingQEnabled.setValue(mqcnoAccountingQEnabled);
	}
	/**
	 * Gets the reference for attribute mqcnoAccountingQDisabled.
	 * @return the mqcnoAccountingQDisabled attribute reference
	 */
	public ElementaryRangeReference getMqcnoAccountingQDisabledReference() {
		return mqcnoAccountingQDisabled.getReference();
	}

	/**
	 * Getter for mqcnoAccountingQDisabled attribute.
	 * @return mqcnoAccountingQDisabled attribute
	 */
	public int getMqcnoAccountingQDisabled() {
		return mqcnoAccountingQDisabled.getValue();
	}

	/**
	 * Setter for mqcnoAccountingQDisabled attribute.
	 * @param mqcnoAccountingQDisabled the new value of mqcnoAccountingQDisabled
	 */
	public void setMqcnoAccountingQDisabled(int mqcnoAccountingQDisabled) {
		this.mqcnoAccountingQDisabled.setValue(mqcnoAccountingQDisabled);
	}
	/**
	 * Gets the reference for attribute mqcnoNoConvSharing.
	 * @return the mqcnoNoConvSharing attribute reference
	 */
	public ElementaryRangeReference getMqcnoNoConvSharingReference() {
		return mqcnoNoConvSharing.getReference();
	}

	/**
	 * Getter for mqcnoNoConvSharing attribute.
	 * @return mqcnoNoConvSharing attribute
	 */
	public int getMqcnoNoConvSharing() {
		return mqcnoNoConvSharing.getValue();
	}

	/**
	 * Setter for mqcnoNoConvSharing attribute.
	 * @param mqcnoNoConvSharing the new value of mqcnoNoConvSharing
	 */
	public void setMqcnoNoConvSharing(int mqcnoNoConvSharing) {
		this.mqcnoNoConvSharing.setValue(mqcnoNoConvSharing);
	}
	/**
	 * Gets the reference for attribute mqcnoAllConvsShare.
	 * @return the mqcnoAllConvsShare attribute reference
	 */
	public ElementaryRangeReference getMqcnoAllConvsShareReference() {
		return mqcnoAllConvsShare.getReference();
	}

	/**
	 * Getter for mqcnoAllConvsShare attribute.
	 * @return mqcnoAllConvsShare attribute
	 */
	public int getMqcnoAllConvsShare() {
		return mqcnoAllConvsShare.getValue();
	}

	/**
	 * Setter for mqcnoAllConvsShare attribute.
	 * @param mqcnoAllConvsShare the new value of mqcnoAllConvsShare
	 */
	public void setMqcnoAllConvsShare(int mqcnoAllConvsShare) {
		this.mqcnoAllConvsShare.setValue(mqcnoAllConvsShare);
	}
	/**
	 * Gets the reference for attribute mqcnoCdForOutputOnly.
	 * @return the mqcnoCdForOutputOnly attribute reference
	 */
	public ElementaryRangeReference getMqcnoCdForOutputOnlyReference() {
		return mqcnoCdForOutputOnly.getReference();
	}

	/**
	 * Getter for mqcnoCdForOutputOnly attribute.
	 * @return mqcnoCdForOutputOnly attribute
	 */
	public int getMqcnoCdForOutputOnly() {
		return mqcnoCdForOutputOnly.getValue();
	}

	/**
	 * Setter for mqcnoCdForOutputOnly attribute.
	 * @param mqcnoCdForOutputOnly the new value of mqcnoCdForOutputOnly
	 */
	public void setMqcnoCdForOutputOnly(int mqcnoCdForOutputOnly) {
		this.mqcnoCdForOutputOnly.setValue(mqcnoCdForOutputOnly);
	}
	/**
	 * Gets the reference for attribute mqcnoUseCdSelection.
	 * @return the mqcnoUseCdSelection attribute reference
	 */
	public ElementaryRangeReference getMqcnoUseCdSelectionReference() {
		return mqcnoUseCdSelection.getReference();
	}

	/**
	 * Getter for mqcnoUseCdSelection attribute.
	 * @return mqcnoUseCdSelection attribute
	 */
	public int getMqcnoUseCdSelection() {
		return mqcnoUseCdSelection.getValue();
	}

	/**
	 * Setter for mqcnoUseCdSelection attribute.
	 * @param mqcnoUseCdSelection the new value of mqcnoUseCdSelection
	 */
	public void setMqcnoUseCdSelection(int mqcnoUseCdSelection) {
		this.mqcnoUseCdSelection.setValue(mqcnoUseCdSelection);
	}
	/**
	 * Gets the reference for attribute mqcnoGenerateConnTag.
	 * @return the mqcnoGenerateConnTag attribute reference
	 */
	public ElementaryRangeReference getMqcnoGenerateConnTagReference() {
		return mqcnoGenerateConnTag.getReference();
	}

	/**
	 * Getter for mqcnoGenerateConnTag attribute.
	 * @return mqcnoGenerateConnTag attribute
	 */
	public int getMqcnoGenerateConnTag() {
		return mqcnoGenerateConnTag.getValue();
	}

	/**
	 * Setter for mqcnoGenerateConnTag attribute.
	 * @param mqcnoGenerateConnTag the new value of mqcnoGenerateConnTag
	 */
	public void setMqcnoGenerateConnTag(int mqcnoGenerateConnTag) {
		this.mqcnoGenerateConnTag.setValue(mqcnoGenerateConnTag);
	}
	/**
	 * Gets the reference for attribute mqcnoReconnectAsDef.
	 * @return the mqcnoReconnectAsDef attribute reference
	 */
	public ElementaryRangeReference getMqcnoReconnectAsDefReference() {
		return mqcnoReconnectAsDef.getReference();
	}

	/**
	 * Getter for mqcnoReconnectAsDef attribute.
	 * @return mqcnoReconnectAsDef attribute
	 */
	public int getMqcnoReconnectAsDef() {
		return mqcnoReconnectAsDef.getValue();
	}

	/**
	 * Setter for mqcnoReconnectAsDef attribute.
	 * @param mqcnoReconnectAsDef the new value of mqcnoReconnectAsDef
	 */
	public void setMqcnoReconnectAsDef(int mqcnoReconnectAsDef) {
		this.mqcnoReconnectAsDef.setValue(mqcnoReconnectAsDef);
	}
	/**
	 * Gets the reference for attribute mqcnoReconnect.
	 * @return the mqcnoReconnect attribute reference
	 */
	public ElementaryRangeReference getMqcnoReconnectReference() {
		return mqcnoReconnect.getReference();
	}

	/**
	 * Getter for mqcnoReconnect attribute.
	 * @return mqcnoReconnect attribute
	 */
	public int getMqcnoReconnect() {
		return mqcnoReconnect.getValue();
	}

	/**
	 * Setter for mqcnoReconnect attribute.
	 * @param mqcnoReconnect the new value of mqcnoReconnect
	 */
	public void setMqcnoReconnect(int mqcnoReconnect) {
		this.mqcnoReconnect.setValue(mqcnoReconnect);
	}
	/**
	 * Gets the reference for attribute mqcnoReconnectDisabled.
	 * @return the mqcnoReconnectDisabled attribute reference
	 */
	public ElementaryRangeReference getMqcnoReconnectDisabledReference() {
		return mqcnoReconnectDisabled.getReference();
	}

	/**
	 * Getter for mqcnoReconnectDisabled attribute.
	 * @return mqcnoReconnectDisabled attribute
	 */
	public int getMqcnoReconnectDisabled() {
		return mqcnoReconnectDisabled.getValue();
	}

	/**
	 * Setter for mqcnoReconnectDisabled attribute.
	 * @param mqcnoReconnectDisabled the new value of mqcnoReconnectDisabled
	 */
	public void setMqcnoReconnectDisabled(int mqcnoReconnectDisabled) {
		this.mqcnoReconnectDisabled.setValue(mqcnoReconnectDisabled);
	}
	/**
	 * Gets the reference for attribute mqcnoReconnectQMgr.
	 * @return the mqcnoReconnectQMgr attribute reference
	 */
	public ElementaryRangeReference getMqcnoReconnectQMgrReference() {
		return mqcnoReconnectQMgr.getReference();
	}

	/**
	 * Getter for mqcnoReconnectQMgr attribute.
	 * @return mqcnoReconnectQMgr attribute
	 */
	public int getMqcnoReconnectQMgr() {
		return mqcnoReconnectQMgr.getValue();
	}

	/**
	 * Setter for mqcnoReconnectQMgr attribute.
	 * @param mqcnoReconnectQMgr the new value of mqcnoReconnectQMgr
	 */
	public void setMqcnoReconnectQMgr(int mqcnoReconnectQMgr) {
		this.mqcnoReconnectQMgr.setValue(mqcnoReconnectQMgr);
	}
	/**
	 * Gets the reference for attribute mqcnoActivityTraceEnabled.
	 * @return the mqcnoActivityTraceEnabled attribute reference
	 */
	public ElementaryRangeReference getMqcnoActivityTraceEnabledReference() {
		return mqcnoActivityTraceEnabled.getReference();
	}

	/**
	 * Getter for mqcnoActivityTraceEnabled attribute.
	 * @return mqcnoActivityTraceEnabled attribute
	 */
	public int getMqcnoActivityTraceEnabled() {
		return mqcnoActivityTraceEnabled.getValue();
	}

	/**
	 * Setter for mqcnoActivityTraceEnabled attribute.
	 * @param mqcnoActivityTraceEnabled the new value of mqcnoActivityTraceEnabled
	 */
	public void setMqcnoActivityTraceEnabled(int mqcnoActivityTraceEnabled) {
		this.mqcnoActivityTraceEnabled.setValue(mqcnoActivityTraceEnabled);
	}
	/**
	 * Gets the reference for attribute mqcnoActivityTraceDisabled.
	 * @return the mqcnoActivityTraceDisabled attribute reference
	 */
	public ElementaryRangeReference getMqcnoActivityTraceDisabledReference() {
		return mqcnoActivityTraceDisabled.getReference();
	}

	/**
	 * Getter for mqcnoActivityTraceDisabled attribute.
	 * @return mqcnoActivityTraceDisabled attribute
	 */
	public int getMqcnoActivityTraceDisabled() {
		return mqcnoActivityTraceDisabled.getValue();
	}

	/**
	 * Setter for mqcnoActivityTraceDisabled attribute.
	 * @param mqcnoActivityTraceDisabled the new value of mqcnoActivityTraceDisabled
	 */
	public void setMqcnoActivityTraceDisabled(int mqcnoActivityTraceDisabled) {
		this.mqcnoActivityTraceDisabled.setValue(mqcnoActivityTraceDisabled);
	}
	/**
	 * Gets the reference for attribute mqcnoNone.
	 * @return the mqcnoNone attribute reference
	 */
	public ElementaryRangeReference getMqcnoNoneReference() {
		return mqcnoNone.getReference();
	}

	/**
	 * Getter for mqcnoNone attribute.
	 * @return mqcnoNone attribute
	 */
	public int getMqcnoNone() {
		return mqcnoNone.getValue();
	}

	/**
	 * Setter for mqcnoNone attribute.
	 * @param mqcnoNone the new value of mqcnoNone
	 */
	public void setMqcnoNone(int mqcnoNone) {
		this.mqcnoNone.setValue(mqcnoNone);
	}
	/**
	 * Gets the reference for attribute mqctNone.
	 * @return the mqctNone attribute reference
	 */
	public ElementaryRangeReference getMqctNoneReference() {
		return mqctNone.getReference();
	}

	/**
	 * Getter for mqctNone attribute.
	 * @return mqctNone attribute
	 */
	public String getMqctNone() {
		return mqctNone.getValue();
	}

	/**
	 * Setter for mqctNone attribute.
	 * @param mqctNone the new value of mqctNone
	 */
	public void setMqctNone(String mqctNone) {
		this.mqctNone.setValue(mqctNone);
	}
	/**
	 * Gets the reference for attribute mqconnidNone.
	 * @return the mqconnidNone attribute reference
	 */
	public ElementaryRangeReference getMqconnidNoneReference() {
		return mqconnidNone.getReference();
	}

	/**
	 * Getter for mqconnidNone attribute.
	 * @return mqconnidNone attribute
	 */
	public String getMqconnidNone() {
		return mqconnidNone.getValue();
	}

	/**
	 * Setter for mqconnidNone attribute.
	 * @param mqconnidNone the new value of mqconnidNone
	 */
	public void setMqconnidNone(String mqconnidNone) {
		this.mqconnidNone.setValue(mqconnidNone);
	}
	/**
	 * Gets the reference for attribute mqanNone.
	 * @return the mqanNone attribute reference
	 */
	public ElementaryRangeReference getMqanNoneReference() {
		return mqanNone.getReference();
	}

	/**
	 * Getter for mqanNone attribute.
	 * @return mqanNone attribute
	 */
	public String getMqanNone() {
		return mqanNone.getValue();
	}

	/**
	 * Setter for mqanNone attribute.
	 * @param mqanNone the new value of mqanNone
	 */
	public void setMqanNone(String mqanNone) {
		this.mqanNone.setValue(mqanNone);
	}
}
