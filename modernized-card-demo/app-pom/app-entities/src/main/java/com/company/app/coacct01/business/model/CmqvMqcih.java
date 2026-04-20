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
 * Data simplifier entity CmqvMqcih.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqcihStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCIH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqcihVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqcihVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqcihCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcihLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqcihLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqcihCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqcihNone' field, <br>
 *  * Flags<br></p>
 * 
 * <p>About 'mqcihPassExpiration' field, <br>
 * </p>
 * 
 * <p>About 'mqcihUnlimitedExpiration' field, <br>
 * </p>
 * 
 * <p>About 'mqcihReplyWithoutNulls' field, <br>
 * </p>
 * 
 * <p>About 'mqcihReplyWithNulls' field, <br>
 * </p>
 * 
 * <p>About 'mqcihSyncOnReturn' field, <br>
 * </p>
 * 
 * <p>About 'mqcihNoSyncOnReturn' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcOk' field, <br>
 *  * Return Codes<br></p>
 * 
 * <p>About 'mqcrcCicsExecError' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcMqApiError' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcBridgeError' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcBridgeAbend' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcApplicationAbend' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcSecurityError' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcProgramNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcBridgeTimeout' field, <br>
 * </p>
 * 
 * <p>About 'mqcrcTransidNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqcuowcOnly' field, <br>
 *  * Unit-of-Work Controls<br></p>
 * 
 * <p>About 'mqcuowcContinue' field, <br>
 * </p>
 * 
 * <p>About 'mqcuowcFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqcuowcMiddle' field, <br>
 * </p>
 * 
 * <p>About 'mqcuowcLast' field, <br>
 * </p>
 * 
 * <p>About 'mqcuowcCommit' field, <br>
 * </p>
 * 
 * <p>About 'mqcuowcBackout' field, <br>
 * </p>
 * 
 * <p>About 'mqcgwiDefault' field, <br>
 *  * Get Wait Interval<br></p>
 * 
 * <p>About 'mqcltProgram' field, <br>
 *  * Link Types<br></p>
 * 
 * <p>About 'mqcltTransaction' field, <br>
 * </p>
 * 
 * <p>About 'mqcodlAsInput' field, <br>
 *  * Output Data Length<br></p>
 * 
 * <p>About 'mqcadsdNone' field, <br>
 *  * ADS Descriptors<br></p>
 * 
 * <p>About 'mqcadsdSend' field, <br>
 * </p>
 * 
 * <p>About 'mqcadsdRecv' field, <br>
 * </p>
 * 
 * <p>About 'mqcadsdMsgformat' field, <br>
 * </p>
 * 
 * <p>About 'mqcctYes' field, <br>
 *  * Conversational Task Options<br></p>
 * 
 * <p>About 'mqcctNo' field, <br>
 * </p>
 * 
 * <p>About 'mqctesNosync' field, <br>
 *  * Task End Status<br></p>
 * 
 * <p>About 'mqctesCommit' field, <br>
 * </p>
 * 
 * <p>About 'mqctesBackout' field, <br>
 * </p>
 * 
 * <p>About 'mqctesEndtask' field, <br>
 * </p>
 * 
 * <p>About 'mqcfacNone' field, <br>
 *  * Facility<br></p>
 * 
 * <p>About 'mqcfuncMqconn' field, <br>
 *  * Functions<br></p>
 * 
 * <p>About 'mqcfuncMqget' field, <br>
 * </p>
 * 
 * <p>About 'mqcfuncMqinq' field, <br>
 * </p>
 * 
 * <p>About 'mqcfuncMqopen' field, <br>
 * </p>
 * 
 * <p>About 'mqcfuncMqput' field, <br>
 * </p>
 * 
 * <p>About 'mqcfuncMqput1' field, <br>
 * </p>
 * 
 * <p>About 'mqcfuncNone' field, <br>
 * </p>
 * 
 * <p>About 'mqcscStart' field, <br>
 *  * Start Codes<br></p>
 * 
 * <p>About 'mqcscStartdata' field, <br>
 * </p>
 * 
 * <p>About 'mqcscTerminput' field, <br>
 * </p>
 * 
 * <p>About 'mqcscNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqcih extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCIH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqcihStrucId = new Elementary(root,new AlphanumericType(4),"CIH ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqcihVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcihVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcihCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqcihLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("164"));
	private final Elementary mqcihLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("180"));
	private final Elementary mqcihCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("180"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqcihNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcihPassExpiration = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcihUnlimitedExpiration = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcihReplyWithoutNulls = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcihReplyWithNulls = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcihSyncOnReturn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcihNoSyncOnReturn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Return Codes
	 */
	private final Elementary mqcrcOk = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcrcCicsExecError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcrcMqApiError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcrcBridgeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqcrcBridgeAbend = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcrcApplicationAbend = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqcrcSecurityError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqcrcProgramNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	private final Elementary mqcrcBridgeTimeout = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqcrcTransidNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("9"));
	
	/**
	 * * Unit-of-Work Controls
	 */
	private final Elementary mqcuowcOnly = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("273"));
	private final Elementary mqcuowcContinue = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqcuowcFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("17"));
	private final Elementary mqcuowcMiddle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqcuowcLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("272"));
	private final Elementary mqcuowcCommit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqcuowcBackout = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4352"));
	
	/**
	 * * Get Wait Interval
	 */
	private final Elementary mqcgwiDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-2"));
	
	/**
	 * * Link Types
	 */
	private final Elementary mqcltProgram = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcltTransaction = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Output Data Length
	 */
	private final Elementary mqcodlAsInput = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * ADS Descriptors
	 */
	private final Elementary mqcadsdNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcadsdSend = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcadsdRecv = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqcadsdMsgformat = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	
	/**
	 * * Conversational Task Options
	 */
	private final Elementary mqcctYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcctNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Task End Status
	 */
	private final Elementary mqctesNosync = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqctesCommit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqctesBackout = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4352"));
	private final Elementary mqctesEndtask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	
	/**
	 * * Facility
	 */
	private final Elementary mqcfacNone = new Elementary(root,new AlphanumericType(8),Record.LOW_VALUES);
	
	/**
	 * * Functions
	 */
	private final Elementary mqcfuncMqconn = new Elementary(root,new AlphanumericType(4),"CONN");
	private final Elementary mqcfuncMqget = new Elementary(root,new AlphanumericType(4),"GET ");
	private final Elementary mqcfuncMqinq = new Elementary(root,new AlphanumericType(4),"INQ ");
	private final Elementary mqcfuncMqopen = new Elementary(root,new AlphanumericType(4),"OPEN");
	private final Elementary mqcfuncMqput = new Elementary(root,new AlphanumericType(4),"PUT ");
	private final Elementary mqcfuncMqput1 = new Elementary(root,new AlphanumericType(4),"PUT1");
	private final Elementary mqcfuncNone = new Elementary(root,new AlphanumericType(4)," ");
	
	/**
	 * * Start Codes
	 */
	private final Elementary mqcscStart = new Elementary(root,new AlphanumericType(4),"S   ");
	private final Elementary mqcscStartdata = new Elementary(root,new AlphanumericType(4),"SD  ");
	private final Elementary mqcscTerminput = new Elementary(root,new AlphanumericType(4),"TD  ");
	private final Elementary mqcscNone = new Elementary(root,new AlphanumericType(4)," ");
	
	/**
	 * Instantiate a new CmqvMqcih with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqcih(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqcih bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqcih(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqcihStrucId.
	 * @return the mqcihStrucId attribute reference
	 */
	public ElementaryRangeReference getMqcihStrucIdReference() {
		return mqcihStrucId.getReference();
	}

	/**
	 * Getter for mqcihStrucId attribute.
	 * @return mqcihStrucId attribute
	 */
	public String getMqcihStrucId() {
		return mqcihStrucId.getValue();
	}

	/**
	 * Setter for mqcihStrucId attribute.
	 * @param mqcihStrucId the new value of mqcihStrucId
	 */
	public void setMqcihStrucId(String mqcihStrucId) {
		this.mqcihStrucId.setValue(mqcihStrucId);
	}
	/**
	 * Gets the reference for attribute mqcihVersion1.
	 * @return the mqcihVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqcihVersion1Reference() {
		return mqcihVersion1.getReference();
	}

	/**
	 * Getter for mqcihVersion1 attribute.
	 * @return mqcihVersion1 attribute
	 */
	public int getMqcihVersion1() {
		return mqcihVersion1.getValue();
	}

	/**
	 * Setter for mqcihVersion1 attribute.
	 * @param mqcihVersion1 the new value of mqcihVersion1
	 */
	public void setMqcihVersion1(int mqcihVersion1) {
		this.mqcihVersion1.setValue(mqcihVersion1);
	}
	/**
	 * Gets the reference for attribute mqcihVersion2.
	 * @return the mqcihVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqcihVersion2Reference() {
		return mqcihVersion2.getReference();
	}

	/**
	 * Getter for mqcihVersion2 attribute.
	 * @return mqcihVersion2 attribute
	 */
	public int getMqcihVersion2() {
		return mqcihVersion2.getValue();
	}

	/**
	 * Setter for mqcihVersion2 attribute.
	 * @param mqcihVersion2 the new value of mqcihVersion2
	 */
	public void setMqcihVersion2(int mqcihVersion2) {
		this.mqcihVersion2.setValue(mqcihVersion2);
	}
	/**
	 * Gets the reference for attribute mqcihCurrentVersion.
	 * @return the mqcihCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqcihCurrentVersionReference() {
		return mqcihCurrentVersion.getReference();
	}

	/**
	 * Getter for mqcihCurrentVersion attribute.
	 * @return mqcihCurrentVersion attribute
	 */
	public int getMqcihCurrentVersion() {
		return mqcihCurrentVersion.getValue();
	}

	/**
	 * Setter for mqcihCurrentVersion attribute.
	 * @param mqcihCurrentVersion the new value of mqcihCurrentVersion
	 */
	public void setMqcihCurrentVersion(int mqcihCurrentVersion) {
		this.mqcihCurrentVersion.setValue(mqcihCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqcihLength1.
	 * @return the mqcihLength1 attribute reference
	 */
	public ElementaryRangeReference getMqcihLength1Reference() {
		return mqcihLength1.getReference();
	}

	/**
	 * Getter for mqcihLength1 attribute.
	 * @return mqcihLength1 attribute
	 */
	public int getMqcihLength1() {
		return mqcihLength1.getValue();
	}

	/**
	 * Setter for mqcihLength1 attribute.
	 * @param mqcihLength1 the new value of mqcihLength1
	 */
	public void setMqcihLength1(int mqcihLength1) {
		this.mqcihLength1.setValue(mqcihLength1);
	}
	/**
	 * Gets the reference for attribute mqcihLength2.
	 * @return the mqcihLength2 attribute reference
	 */
	public ElementaryRangeReference getMqcihLength2Reference() {
		return mqcihLength2.getReference();
	}

	/**
	 * Getter for mqcihLength2 attribute.
	 * @return mqcihLength2 attribute
	 */
	public int getMqcihLength2() {
		return mqcihLength2.getValue();
	}

	/**
	 * Setter for mqcihLength2 attribute.
	 * @param mqcihLength2 the new value of mqcihLength2
	 */
	public void setMqcihLength2(int mqcihLength2) {
		this.mqcihLength2.setValue(mqcihLength2);
	}
	/**
	 * Gets the reference for attribute mqcihCurrentLength.
	 * @return the mqcihCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqcihCurrentLengthReference() {
		return mqcihCurrentLength.getReference();
	}

	/**
	 * Getter for mqcihCurrentLength attribute.
	 * @return mqcihCurrentLength attribute
	 */
	public int getMqcihCurrentLength() {
		return mqcihCurrentLength.getValue();
	}

	/**
	 * Setter for mqcihCurrentLength attribute.
	 * @param mqcihCurrentLength the new value of mqcihCurrentLength
	 */
	public void setMqcihCurrentLength(int mqcihCurrentLength) {
		this.mqcihCurrentLength.setValue(mqcihCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqcihNone.
	 * @return the mqcihNone attribute reference
	 */
	public ElementaryRangeReference getMqcihNoneReference() {
		return mqcihNone.getReference();
	}

	/**
	 * Getter for mqcihNone attribute.
	 * @return mqcihNone attribute
	 */
	public int getMqcihNone() {
		return mqcihNone.getValue();
	}

	/**
	 * Setter for mqcihNone attribute.
	 * @param mqcihNone the new value of mqcihNone
	 */
	public void setMqcihNone(int mqcihNone) {
		this.mqcihNone.setValue(mqcihNone);
	}
	/**
	 * Gets the reference for attribute mqcihPassExpiration.
	 * @return the mqcihPassExpiration attribute reference
	 */
	public ElementaryRangeReference getMqcihPassExpirationReference() {
		return mqcihPassExpiration.getReference();
	}

	/**
	 * Getter for mqcihPassExpiration attribute.
	 * @return mqcihPassExpiration attribute
	 */
	public int getMqcihPassExpiration() {
		return mqcihPassExpiration.getValue();
	}

	/**
	 * Setter for mqcihPassExpiration attribute.
	 * @param mqcihPassExpiration the new value of mqcihPassExpiration
	 */
	public void setMqcihPassExpiration(int mqcihPassExpiration) {
		this.mqcihPassExpiration.setValue(mqcihPassExpiration);
	}
	/**
	 * Gets the reference for attribute mqcihUnlimitedExpiration.
	 * @return the mqcihUnlimitedExpiration attribute reference
	 */
	public ElementaryRangeReference getMqcihUnlimitedExpirationReference() {
		return mqcihUnlimitedExpiration.getReference();
	}

	/**
	 * Getter for mqcihUnlimitedExpiration attribute.
	 * @return mqcihUnlimitedExpiration attribute
	 */
	public int getMqcihUnlimitedExpiration() {
		return mqcihUnlimitedExpiration.getValue();
	}

	/**
	 * Setter for mqcihUnlimitedExpiration attribute.
	 * @param mqcihUnlimitedExpiration the new value of mqcihUnlimitedExpiration
	 */
	public void setMqcihUnlimitedExpiration(int mqcihUnlimitedExpiration) {
		this.mqcihUnlimitedExpiration.setValue(mqcihUnlimitedExpiration);
	}
	/**
	 * Gets the reference for attribute mqcihReplyWithoutNulls.
	 * @return the mqcihReplyWithoutNulls attribute reference
	 */
	public ElementaryRangeReference getMqcihReplyWithoutNullsReference() {
		return mqcihReplyWithoutNulls.getReference();
	}

	/**
	 * Getter for mqcihReplyWithoutNulls attribute.
	 * @return mqcihReplyWithoutNulls attribute
	 */
	public int getMqcihReplyWithoutNulls() {
		return mqcihReplyWithoutNulls.getValue();
	}

	/**
	 * Setter for mqcihReplyWithoutNulls attribute.
	 * @param mqcihReplyWithoutNulls the new value of mqcihReplyWithoutNulls
	 */
	public void setMqcihReplyWithoutNulls(int mqcihReplyWithoutNulls) {
		this.mqcihReplyWithoutNulls.setValue(mqcihReplyWithoutNulls);
	}
	/**
	 * Gets the reference for attribute mqcihReplyWithNulls.
	 * @return the mqcihReplyWithNulls attribute reference
	 */
	public ElementaryRangeReference getMqcihReplyWithNullsReference() {
		return mqcihReplyWithNulls.getReference();
	}

	/**
	 * Getter for mqcihReplyWithNulls attribute.
	 * @return mqcihReplyWithNulls attribute
	 */
	public int getMqcihReplyWithNulls() {
		return mqcihReplyWithNulls.getValue();
	}

	/**
	 * Setter for mqcihReplyWithNulls attribute.
	 * @param mqcihReplyWithNulls the new value of mqcihReplyWithNulls
	 */
	public void setMqcihReplyWithNulls(int mqcihReplyWithNulls) {
		this.mqcihReplyWithNulls.setValue(mqcihReplyWithNulls);
	}
	/**
	 * Gets the reference for attribute mqcihSyncOnReturn.
	 * @return the mqcihSyncOnReturn attribute reference
	 */
	public ElementaryRangeReference getMqcihSyncOnReturnReference() {
		return mqcihSyncOnReturn.getReference();
	}

	/**
	 * Getter for mqcihSyncOnReturn attribute.
	 * @return mqcihSyncOnReturn attribute
	 */
	public int getMqcihSyncOnReturn() {
		return mqcihSyncOnReturn.getValue();
	}

	/**
	 * Setter for mqcihSyncOnReturn attribute.
	 * @param mqcihSyncOnReturn the new value of mqcihSyncOnReturn
	 */
	public void setMqcihSyncOnReturn(int mqcihSyncOnReturn) {
		this.mqcihSyncOnReturn.setValue(mqcihSyncOnReturn);
	}
	/**
	 * Gets the reference for attribute mqcihNoSyncOnReturn.
	 * @return the mqcihNoSyncOnReturn attribute reference
	 */
	public ElementaryRangeReference getMqcihNoSyncOnReturnReference() {
		return mqcihNoSyncOnReturn.getReference();
	}

	/**
	 * Getter for mqcihNoSyncOnReturn attribute.
	 * @return mqcihNoSyncOnReturn attribute
	 */
	public int getMqcihNoSyncOnReturn() {
		return mqcihNoSyncOnReturn.getValue();
	}

	/**
	 * Setter for mqcihNoSyncOnReturn attribute.
	 * @param mqcihNoSyncOnReturn the new value of mqcihNoSyncOnReturn
	 */
	public void setMqcihNoSyncOnReturn(int mqcihNoSyncOnReturn) {
		this.mqcihNoSyncOnReturn.setValue(mqcihNoSyncOnReturn);
	}
	/**
	 * Gets the reference for attribute mqcrcOk.
	 * @return the mqcrcOk attribute reference
	 */
	public ElementaryRangeReference getMqcrcOkReference() {
		return mqcrcOk.getReference();
	}

	/**
	 * Getter for mqcrcOk attribute.
	 * @return mqcrcOk attribute
	 */
	public int getMqcrcOk() {
		return mqcrcOk.getValue();
	}

	/**
	 * Setter for mqcrcOk attribute.
	 * @param mqcrcOk the new value of mqcrcOk
	 */
	public void setMqcrcOk(int mqcrcOk) {
		this.mqcrcOk.setValue(mqcrcOk);
	}
	/**
	 * Gets the reference for attribute mqcrcCicsExecError.
	 * @return the mqcrcCicsExecError attribute reference
	 */
	public ElementaryRangeReference getMqcrcCicsExecErrorReference() {
		return mqcrcCicsExecError.getReference();
	}

	/**
	 * Getter for mqcrcCicsExecError attribute.
	 * @return mqcrcCicsExecError attribute
	 */
	public int getMqcrcCicsExecError() {
		return mqcrcCicsExecError.getValue();
	}

	/**
	 * Setter for mqcrcCicsExecError attribute.
	 * @param mqcrcCicsExecError the new value of mqcrcCicsExecError
	 */
	public void setMqcrcCicsExecError(int mqcrcCicsExecError) {
		this.mqcrcCicsExecError.setValue(mqcrcCicsExecError);
	}
	/**
	 * Gets the reference for attribute mqcrcMqApiError.
	 * @return the mqcrcMqApiError attribute reference
	 */
	public ElementaryRangeReference getMqcrcMqApiErrorReference() {
		return mqcrcMqApiError.getReference();
	}

	/**
	 * Getter for mqcrcMqApiError attribute.
	 * @return mqcrcMqApiError attribute
	 */
	public int getMqcrcMqApiError() {
		return mqcrcMqApiError.getValue();
	}

	/**
	 * Setter for mqcrcMqApiError attribute.
	 * @param mqcrcMqApiError the new value of mqcrcMqApiError
	 */
	public void setMqcrcMqApiError(int mqcrcMqApiError) {
		this.mqcrcMqApiError.setValue(mqcrcMqApiError);
	}
	/**
	 * Gets the reference for attribute mqcrcBridgeError.
	 * @return the mqcrcBridgeError attribute reference
	 */
	public ElementaryRangeReference getMqcrcBridgeErrorReference() {
		return mqcrcBridgeError.getReference();
	}

	/**
	 * Getter for mqcrcBridgeError attribute.
	 * @return mqcrcBridgeError attribute
	 */
	public int getMqcrcBridgeError() {
		return mqcrcBridgeError.getValue();
	}

	/**
	 * Setter for mqcrcBridgeError attribute.
	 * @param mqcrcBridgeError the new value of mqcrcBridgeError
	 */
	public void setMqcrcBridgeError(int mqcrcBridgeError) {
		this.mqcrcBridgeError.setValue(mqcrcBridgeError);
	}
	/**
	 * Gets the reference for attribute mqcrcBridgeAbend.
	 * @return the mqcrcBridgeAbend attribute reference
	 */
	public ElementaryRangeReference getMqcrcBridgeAbendReference() {
		return mqcrcBridgeAbend.getReference();
	}

	/**
	 * Getter for mqcrcBridgeAbend attribute.
	 * @return mqcrcBridgeAbend attribute
	 */
	public int getMqcrcBridgeAbend() {
		return mqcrcBridgeAbend.getValue();
	}

	/**
	 * Setter for mqcrcBridgeAbend attribute.
	 * @param mqcrcBridgeAbend the new value of mqcrcBridgeAbend
	 */
	public void setMqcrcBridgeAbend(int mqcrcBridgeAbend) {
		this.mqcrcBridgeAbend.setValue(mqcrcBridgeAbend);
	}
	/**
	 * Gets the reference for attribute mqcrcApplicationAbend.
	 * @return the mqcrcApplicationAbend attribute reference
	 */
	public ElementaryRangeReference getMqcrcApplicationAbendReference() {
		return mqcrcApplicationAbend.getReference();
	}

	/**
	 * Getter for mqcrcApplicationAbend attribute.
	 * @return mqcrcApplicationAbend attribute
	 */
	public int getMqcrcApplicationAbend() {
		return mqcrcApplicationAbend.getValue();
	}

	/**
	 * Setter for mqcrcApplicationAbend attribute.
	 * @param mqcrcApplicationAbend the new value of mqcrcApplicationAbend
	 */
	public void setMqcrcApplicationAbend(int mqcrcApplicationAbend) {
		this.mqcrcApplicationAbend.setValue(mqcrcApplicationAbend);
	}
	/**
	 * Gets the reference for attribute mqcrcSecurityError.
	 * @return the mqcrcSecurityError attribute reference
	 */
	public ElementaryRangeReference getMqcrcSecurityErrorReference() {
		return mqcrcSecurityError.getReference();
	}

	/**
	 * Getter for mqcrcSecurityError attribute.
	 * @return mqcrcSecurityError attribute
	 */
	public int getMqcrcSecurityError() {
		return mqcrcSecurityError.getValue();
	}

	/**
	 * Setter for mqcrcSecurityError attribute.
	 * @param mqcrcSecurityError the new value of mqcrcSecurityError
	 */
	public void setMqcrcSecurityError(int mqcrcSecurityError) {
		this.mqcrcSecurityError.setValue(mqcrcSecurityError);
	}
	/**
	 * Gets the reference for attribute mqcrcProgramNotAvailable.
	 * @return the mqcrcProgramNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqcrcProgramNotAvailableReference() {
		return mqcrcProgramNotAvailable.getReference();
	}

	/**
	 * Getter for mqcrcProgramNotAvailable attribute.
	 * @return mqcrcProgramNotAvailable attribute
	 */
	public int getMqcrcProgramNotAvailable() {
		return mqcrcProgramNotAvailable.getValue();
	}

	/**
	 * Setter for mqcrcProgramNotAvailable attribute.
	 * @param mqcrcProgramNotAvailable the new value of mqcrcProgramNotAvailable
	 */
	public void setMqcrcProgramNotAvailable(int mqcrcProgramNotAvailable) {
		this.mqcrcProgramNotAvailable.setValue(mqcrcProgramNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqcrcBridgeTimeout.
	 * @return the mqcrcBridgeTimeout attribute reference
	 */
	public ElementaryRangeReference getMqcrcBridgeTimeoutReference() {
		return mqcrcBridgeTimeout.getReference();
	}

	/**
	 * Getter for mqcrcBridgeTimeout attribute.
	 * @return mqcrcBridgeTimeout attribute
	 */
	public int getMqcrcBridgeTimeout() {
		return mqcrcBridgeTimeout.getValue();
	}

	/**
	 * Setter for mqcrcBridgeTimeout attribute.
	 * @param mqcrcBridgeTimeout the new value of mqcrcBridgeTimeout
	 */
	public void setMqcrcBridgeTimeout(int mqcrcBridgeTimeout) {
		this.mqcrcBridgeTimeout.setValue(mqcrcBridgeTimeout);
	}
	/**
	 * Gets the reference for attribute mqcrcTransidNotAvailable.
	 * @return the mqcrcTransidNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqcrcTransidNotAvailableReference() {
		return mqcrcTransidNotAvailable.getReference();
	}

	/**
	 * Getter for mqcrcTransidNotAvailable attribute.
	 * @return mqcrcTransidNotAvailable attribute
	 */
	public int getMqcrcTransidNotAvailable() {
		return mqcrcTransidNotAvailable.getValue();
	}

	/**
	 * Setter for mqcrcTransidNotAvailable attribute.
	 * @param mqcrcTransidNotAvailable the new value of mqcrcTransidNotAvailable
	 */
	public void setMqcrcTransidNotAvailable(int mqcrcTransidNotAvailable) {
		this.mqcrcTransidNotAvailable.setValue(mqcrcTransidNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqcuowcOnly.
	 * @return the mqcuowcOnly attribute reference
	 */
	public ElementaryRangeReference getMqcuowcOnlyReference() {
		return mqcuowcOnly.getReference();
	}

	/**
	 * Getter for mqcuowcOnly attribute.
	 * @return mqcuowcOnly attribute
	 */
	public int getMqcuowcOnly() {
		return mqcuowcOnly.getValue();
	}

	/**
	 * Setter for mqcuowcOnly attribute.
	 * @param mqcuowcOnly the new value of mqcuowcOnly
	 */
	public void setMqcuowcOnly(int mqcuowcOnly) {
		this.mqcuowcOnly.setValue(mqcuowcOnly);
	}
	/**
	 * Gets the reference for attribute mqcuowcContinue.
	 * @return the mqcuowcContinue attribute reference
	 */
	public ElementaryRangeReference getMqcuowcContinueReference() {
		return mqcuowcContinue.getReference();
	}

	/**
	 * Getter for mqcuowcContinue attribute.
	 * @return mqcuowcContinue attribute
	 */
	public int getMqcuowcContinue() {
		return mqcuowcContinue.getValue();
	}

	/**
	 * Setter for mqcuowcContinue attribute.
	 * @param mqcuowcContinue the new value of mqcuowcContinue
	 */
	public void setMqcuowcContinue(int mqcuowcContinue) {
		this.mqcuowcContinue.setValue(mqcuowcContinue);
	}
	/**
	 * Gets the reference for attribute mqcuowcFirst.
	 * @return the mqcuowcFirst attribute reference
	 */
	public ElementaryRangeReference getMqcuowcFirstReference() {
		return mqcuowcFirst.getReference();
	}

	/**
	 * Getter for mqcuowcFirst attribute.
	 * @return mqcuowcFirst attribute
	 */
	public int getMqcuowcFirst() {
		return mqcuowcFirst.getValue();
	}

	/**
	 * Setter for mqcuowcFirst attribute.
	 * @param mqcuowcFirst the new value of mqcuowcFirst
	 */
	public void setMqcuowcFirst(int mqcuowcFirst) {
		this.mqcuowcFirst.setValue(mqcuowcFirst);
	}
	/**
	 * Gets the reference for attribute mqcuowcMiddle.
	 * @return the mqcuowcMiddle attribute reference
	 */
	public ElementaryRangeReference getMqcuowcMiddleReference() {
		return mqcuowcMiddle.getReference();
	}

	/**
	 * Getter for mqcuowcMiddle attribute.
	 * @return mqcuowcMiddle attribute
	 */
	public int getMqcuowcMiddle() {
		return mqcuowcMiddle.getValue();
	}

	/**
	 * Setter for mqcuowcMiddle attribute.
	 * @param mqcuowcMiddle the new value of mqcuowcMiddle
	 */
	public void setMqcuowcMiddle(int mqcuowcMiddle) {
		this.mqcuowcMiddle.setValue(mqcuowcMiddle);
	}
	/**
	 * Gets the reference for attribute mqcuowcLast.
	 * @return the mqcuowcLast attribute reference
	 */
	public ElementaryRangeReference getMqcuowcLastReference() {
		return mqcuowcLast.getReference();
	}

	/**
	 * Getter for mqcuowcLast attribute.
	 * @return mqcuowcLast attribute
	 */
	public int getMqcuowcLast() {
		return mqcuowcLast.getValue();
	}

	/**
	 * Setter for mqcuowcLast attribute.
	 * @param mqcuowcLast the new value of mqcuowcLast
	 */
	public void setMqcuowcLast(int mqcuowcLast) {
		this.mqcuowcLast.setValue(mqcuowcLast);
	}
	/**
	 * Gets the reference for attribute mqcuowcCommit.
	 * @return the mqcuowcCommit attribute reference
	 */
	public ElementaryRangeReference getMqcuowcCommitReference() {
		return mqcuowcCommit.getReference();
	}

	/**
	 * Getter for mqcuowcCommit attribute.
	 * @return mqcuowcCommit attribute
	 */
	public int getMqcuowcCommit() {
		return mqcuowcCommit.getValue();
	}

	/**
	 * Setter for mqcuowcCommit attribute.
	 * @param mqcuowcCommit the new value of mqcuowcCommit
	 */
	public void setMqcuowcCommit(int mqcuowcCommit) {
		this.mqcuowcCommit.setValue(mqcuowcCommit);
	}
	/**
	 * Gets the reference for attribute mqcuowcBackout.
	 * @return the mqcuowcBackout attribute reference
	 */
	public ElementaryRangeReference getMqcuowcBackoutReference() {
		return mqcuowcBackout.getReference();
	}

	/**
	 * Getter for mqcuowcBackout attribute.
	 * @return mqcuowcBackout attribute
	 */
	public int getMqcuowcBackout() {
		return mqcuowcBackout.getValue();
	}

	/**
	 * Setter for mqcuowcBackout attribute.
	 * @param mqcuowcBackout the new value of mqcuowcBackout
	 */
	public void setMqcuowcBackout(int mqcuowcBackout) {
		this.mqcuowcBackout.setValue(mqcuowcBackout);
	}
	/**
	 * Gets the reference for attribute mqcgwiDefault.
	 * @return the mqcgwiDefault attribute reference
	 */
	public ElementaryRangeReference getMqcgwiDefaultReference() {
		return mqcgwiDefault.getReference();
	}

	/**
	 * Getter for mqcgwiDefault attribute.
	 * @return mqcgwiDefault attribute
	 */
	public int getMqcgwiDefault() {
		return mqcgwiDefault.getValue();
	}

	/**
	 * Setter for mqcgwiDefault attribute.
	 * @param mqcgwiDefault the new value of mqcgwiDefault
	 */
	public void setMqcgwiDefault(int mqcgwiDefault) {
		this.mqcgwiDefault.setValue(mqcgwiDefault);
	}
	/**
	 * Gets the reference for attribute mqcltProgram.
	 * @return the mqcltProgram attribute reference
	 */
	public ElementaryRangeReference getMqcltProgramReference() {
		return mqcltProgram.getReference();
	}

	/**
	 * Getter for mqcltProgram attribute.
	 * @return mqcltProgram attribute
	 */
	public int getMqcltProgram() {
		return mqcltProgram.getValue();
	}

	/**
	 * Setter for mqcltProgram attribute.
	 * @param mqcltProgram the new value of mqcltProgram
	 */
	public void setMqcltProgram(int mqcltProgram) {
		this.mqcltProgram.setValue(mqcltProgram);
	}
	/**
	 * Gets the reference for attribute mqcltTransaction.
	 * @return the mqcltTransaction attribute reference
	 */
	public ElementaryRangeReference getMqcltTransactionReference() {
		return mqcltTransaction.getReference();
	}

	/**
	 * Getter for mqcltTransaction attribute.
	 * @return mqcltTransaction attribute
	 */
	public int getMqcltTransaction() {
		return mqcltTransaction.getValue();
	}

	/**
	 * Setter for mqcltTransaction attribute.
	 * @param mqcltTransaction the new value of mqcltTransaction
	 */
	public void setMqcltTransaction(int mqcltTransaction) {
		this.mqcltTransaction.setValue(mqcltTransaction);
	}
	/**
	 * Gets the reference for attribute mqcodlAsInput.
	 * @return the mqcodlAsInput attribute reference
	 */
	public ElementaryRangeReference getMqcodlAsInputReference() {
		return mqcodlAsInput.getReference();
	}

	/**
	 * Getter for mqcodlAsInput attribute.
	 * @return mqcodlAsInput attribute
	 */
	public int getMqcodlAsInput() {
		return mqcodlAsInput.getValue();
	}

	/**
	 * Setter for mqcodlAsInput attribute.
	 * @param mqcodlAsInput the new value of mqcodlAsInput
	 */
	public void setMqcodlAsInput(int mqcodlAsInput) {
		this.mqcodlAsInput.setValue(mqcodlAsInput);
	}
	/**
	 * Gets the reference for attribute mqcadsdNone.
	 * @return the mqcadsdNone attribute reference
	 */
	public ElementaryRangeReference getMqcadsdNoneReference() {
		return mqcadsdNone.getReference();
	}

	/**
	 * Getter for mqcadsdNone attribute.
	 * @return mqcadsdNone attribute
	 */
	public int getMqcadsdNone() {
		return mqcadsdNone.getValue();
	}

	/**
	 * Setter for mqcadsdNone attribute.
	 * @param mqcadsdNone the new value of mqcadsdNone
	 */
	public void setMqcadsdNone(int mqcadsdNone) {
		this.mqcadsdNone.setValue(mqcadsdNone);
	}
	/**
	 * Gets the reference for attribute mqcadsdSend.
	 * @return the mqcadsdSend attribute reference
	 */
	public ElementaryRangeReference getMqcadsdSendReference() {
		return mqcadsdSend.getReference();
	}

	/**
	 * Getter for mqcadsdSend attribute.
	 * @return mqcadsdSend attribute
	 */
	public int getMqcadsdSend() {
		return mqcadsdSend.getValue();
	}

	/**
	 * Setter for mqcadsdSend attribute.
	 * @param mqcadsdSend the new value of mqcadsdSend
	 */
	public void setMqcadsdSend(int mqcadsdSend) {
		this.mqcadsdSend.setValue(mqcadsdSend);
	}
	/**
	 * Gets the reference for attribute mqcadsdRecv.
	 * @return the mqcadsdRecv attribute reference
	 */
	public ElementaryRangeReference getMqcadsdRecvReference() {
		return mqcadsdRecv.getReference();
	}

	/**
	 * Getter for mqcadsdRecv attribute.
	 * @return mqcadsdRecv attribute
	 */
	public int getMqcadsdRecv() {
		return mqcadsdRecv.getValue();
	}

	/**
	 * Setter for mqcadsdRecv attribute.
	 * @param mqcadsdRecv the new value of mqcadsdRecv
	 */
	public void setMqcadsdRecv(int mqcadsdRecv) {
		this.mqcadsdRecv.setValue(mqcadsdRecv);
	}
	/**
	 * Gets the reference for attribute mqcadsdMsgformat.
	 * @return the mqcadsdMsgformat attribute reference
	 */
	public ElementaryRangeReference getMqcadsdMsgformatReference() {
		return mqcadsdMsgformat.getReference();
	}

	/**
	 * Getter for mqcadsdMsgformat attribute.
	 * @return mqcadsdMsgformat attribute
	 */
	public int getMqcadsdMsgformat() {
		return mqcadsdMsgformat.getValue();
	}

	/**
	 * Setter for mqcadsdMsgformat attribute.
	 * @param mqcadsdMsgformat the new value of mqcadsdMsgformat
	 */
	public void setMqcadsdMsgformat(int mqcadsdMsgformat) {
		this.mqcadsdMsgformat.setValue(mqcadsdMsgformat);
	}
	/**
	 * Gets the reference for attribute mqcctYes.
	 * @return the mqcctYes attribute reference
	 */
	public ElementaryRangeReference getMqcctYesReference() {
		return mqcctYes.getReference();
	}

	/**
	 * Getter for mqcctYes attribute.
	 * @return mqcctYes attribute
	 */
	public int getMqcctYes() {
		return mqcctYes.getValue();
	}

	/**
	 * Setter for mqcctYes attribute.
	 * @param mqcctYes the new value of mqcctYes
	 */
	public void setMqcctYes(int mqcctYes) {
		this.mqcctYes.setValue(mqcctYes);
	}
	/**
	 * Gets the reference for attribute mqcctNo.
	 * @return the mqcctNo attribute reference
	 */
	public ElementaryRangeReference getMqcctNoReference() {
		return mqcctNo.getReference();
	}

	/**
	 * Getter for mqcctNo attribute.
	 * @return mqcctNo attribute
	 */
	public int getMqcctNo() {
		return mqcctNo.getValue();
	}

	/**
	 * Setter for mqcctNo attribute.
	 * @param mqcctNo the new value of mqcctNo
	 */
	public void setMqcctNo(int mqcctNo) {
		this.mqcctNo.setValue(mqcctNo);
	}
	/**
	 * Gets the reference for attribute mqctesNosync.
	 * @return the mqctesNosync attribute reference
	 */
	public ElementaryRangeReference getMqctesNosyncReference() {
		return mqctesNosync.getReference();
	}

	/**
	 * Getter for mqctesNosync attribute.
	 * @return mqctesNosync attribute
	 */
	public int getMqctesNosync() {
		return mqctesNosync.getValue();
	}

	/**
	 * Setter for mqctesNosync attribute.
	 * @param mqctesNosync the new value of mqctesNosync
	 */
	public void setMqctesNosync(int mqctesNosync) {
		this.mqctesNosync.setValue(mqctesNosync);
	}
	/**
	 * Gets the reference for attribute mqctesCommit.
	 * @return the mqctesCommit attribute reference
	 */
	public ElementaryRangeReference getMqctesCommitReference() {
		return mqctesCommit.getReference();
	}

	/**
	 * Getter for mqctesCommit attribute.
	 * @return mqctesCommit attribute
	 */
	public int getMqctesCommit() {
		return mqctesCommit.getValue();
	}

	/**
	 * Setter for mqctesCommit attribute.
	 * @param mqctesCommit the new value of mqctesCommit
	 */
	public void setMqctesCommit(int mqctesCommit) {
		this.mqctesCommit.setValue(mqctesCommit);
	}
	/**
	 * Gets the reference for attribute mqctesBackout.
	 * @return the mqctesBackout attribute reference
	 */
	public ElementaryRangeReference getMqctesBackoutReference() {
		return mqctesBackout.getReference();
	}

	/**
	 * Getter for mqctesBackout attribute.
	 * @return mqctesBackout attribute
	 */
	public int getMqctesBackout() {
		return mqctesBackout.getValue();
	}

	/**
	 * Setter for mqctesBackout attribute.
	 * @param mqctesBackout the new value of mqctesBackout
	 */
	public void setMqctesBackout(int mqctesBackout) {
		this.mqctesBackout.setValue(mqctesBackout);
	}
	/**
	 * Gets the reference for attribute mqctesEndtask.
	 * @return the mqctesEndtask attribute reference
	 */
	public ElementaryRangeReference getMqctesEndtaskReference() {
		return mqctesEndtask.getReference();
	}

	/**
	 * Getter for mqctesEndtask attribute.
	 * @return mqctesEndtask attribute
	 */
	public int getMqctesEndtask() {
		return mqctesEndtask.getValue();
	}

	/**
	 * Setter for mqctesEndtask attribute.
	 * @param mqctesEndtask the new value of mqctesEndtask
	 */
	public void setMqctesEndtask(int mqctesEndtask) {
		this.mqctesEndtask.setValue(mqctesEndtask);
	}
	/**
	 * Gets the reference for attribute mqcfacNone.
	 * @return the mqcfacNone attribute reference
	 */
	public ElementaryRangeReference getMqcfacNoneReference() {
		return mqcfacNone.getReference();
	}

	/**
	 * Getter for mqcfacNone attribute.
	 * @return mqcfacNone attribute
	 */
	public String getMqcfacNone() {
		return mqcfacNone.getValue();
	}

	/**
	 * Setter for mqcfacNone attribute.
	 * @param mqcfacNone the new value of mqcfacNone
	 */
	public void setMqcfacNone(String mqcfacNone) {
		this.mqcfacNone.setValue(mqcfacNone);
	}
	/**
	 * Gets the reference for attribute mqcfuncMqconn.
	 * @return the mqcfuncMqconn attribute reference
	 */
	public ElementaryRangeReference getMqcfuncMqconnReference() {
		return mqcfuncMqconn.getReference();
	}

	/**
	 * Getter for mqcfuncMqconn attribute.
	 * @return mqcfuncMqconn attribute
	 */
	public String getMqcfuncMqconn() {
		return mqcfuncMqconn.getValue();
	}

	/**
	 * Setter for mqcfuncMqconn attribute.
	 * @param mqcfuncMqconn the new value of mqcfuncMqconn
	 */
	public void setMqcfuncMqconn(String mqcfuncMqconn) {
		this.mqcfuncMqconn.setValue(mqcfuncMqconn);
	}
	/**
	 * Gets the reference for attribute mqcfuncMqget.
	 * @return the mqcfuncMqget attribute reference
	 */
	public ElementaryRangeReference getMqcfuncMqgetReference() {
		return mqcfuncMqget.getReference();
	}

	/**
	 * Getter for mqcfuncMqget attribute.
	 * @return mqcfuncMqget attribute
	 */
	public String getMqcfuncMqget() {
		return mqcfuncMqget.getValue();
	}

	/**
	 * Setter for mqcfuncMqget attribute.
	 * @param mqcfuncMqget the new value of mqcfuncMqget
	 */
	public void setMqcfuncMqget(String mqcfuncMqget) {
		this.mqcfuncMqget.setValue(mqcfuncMqget);
	}
	/**
	 * Gets the reference for attribute mqcfuncMqinq.
	 * @return the mqcfuncMqinq attribute reference
	 */
	public ElementaryRangeReference getMqcfuncMqinqReference() {
		return mqcfuncMqinq.getReference();
	}

	/**
	 * Getter for mqcfuncMqinq attribute.
	 * @return mqcfuncMqinq attribute
	 */
	public String getMqcfuncMqinq() {
		return mqcfuncMqinq.getValue();
	}

	/**
	 * Setter for mqcfuncMqinq attribute.
	 * @param mqcfuncMqinq the new value of mqcfuncMqinq
	 */
	public void setMqcfuncMqinq(String mqcfuncMqinq) {
		this.mqcfuncMqinq.setValue(mqcfuncMqinq);
	}
	/**
	 * Gets the reference for attribute mqcfuncMqopen.
	 * @return the mqcfuncMqopen attribute reference
	 */
	public ElementaryRangeReference getMqcfuncMqopenReference() {
		return mqcfuncMqopen.getReference();
	}

	/**
	 * Getter for mqcfuncMqopen attribute.
	 * @return mqcfuncMqopen attribute
	 */
	public String getMqcfuncMqopen() {
		return mqcfuncMqopen.getValue();
	}

	/**
	 * Setter for mqcfuncMqopen attribute.
	 * @param mqcfuncMqopen the new value of mqcfuncMqopen
	 */
	public void setMqcfuncMqopen(String mqcfuncMqopen) {
		this.mqcfuncMqopen.setValue(mqcfuncMqopen);
	}
	/**
	 * Gets the reference for attribute mqcfuncMqput.
	 * @return the mqcfuncMqput attribute reference
	 */
	public ElementaryRangeReference getMqcfuncMqputReference() {
		return mqcfuncMqput.getReference();
	}

	/**
	 * Getter for mqcfuncMqput attribute.
	 * @return mqcfuncMqput attribute
	 */
	public String getMqcfuncMqput() {
		return mqcfuncMqput.getValue();
	}

	/**
	 * Setter for mqcfuncMqput attribute.
	 * @param mqcfuncMqput the new value of mqcfuncMqput
	 */
	public void setMqcfuncMqput(String mqcfuncMqput) {
		this.mqcfuncMqput.setValue(mqcfuncMqput);
	}
	/**
	 * Gets the reference for attribute mqcfuncMqput1.
	 * @return the mqcfuncMqput1 attribute reference
	 */
	public ElementaryRangeReference getMqcfuncMqput1Reference() {
		return mqcfuncMqput1.getReference();
	}

	/**
	 * Getter for mqcfuncMqput1 attribute.
	 * @return mqcfuncMqput1 attribute
	 */
	public String getMqcfuncMqput1() {
		return mqcfuncMqput1.getValue();
	}

	/**
	 * Setter for mqcfuncMqput1 attribute.
	 * @param mqcfuncMqput1 the new value of mqcfuncMqput1
	 */
	public void setMqcfuncMqput1(String mqcfuncMqput1) {
		this.mqcfuncMqput1.setValue(mqcfuncMqput1);
	}
	/**
	 * Gets the reference for attribute mqcfuncNone.
	 * @return the mqcfuncNone attribute reference
	 */
	public ElementaryRangeReference getMqcfuncNoneReference() {
		return mqcfuncNone.getReference();
	}

	/**
	 * Getter for mqcfuncNone attribute.
	 * @return mqcfuncNone attribute
	 */
	public String getMqcfuncNone() {
		return mqcfuncNone.getValue();
	}

	/**
	 * Setter for mqcfuncNone attribute.
	 * @param mqcfuncNone the new value of mqcfuncNone
	 */
	public void setMqcfuncNone(String mqcfuncNone) {
		this.mqcfuncNone.setValue(mqcfuncNone);
	}
	/**
	 * Gets the reference for attribute mqcscStart.
	 * @return the mqcscStart attribute reference
	 */
	public ElementaryRangeReference getMqcscStartReference() {
		return mqcscStart.getReference();
	}

	/**
	 * Getter for mqcscStart attribute.
	 * @return mqcscStart attribute
	 */
	public String getMqcscStart() {
		return mqcscStart.getValue();
	}

	/**
	 * Setter for mqcscStart attribute.
	 * @param mqcscStart the new value of mqcscStart
	 */
	public void setMqcscStart(String mqcscStart) {
		this.mqcscStart.setValue(mqcscStart);
	}
	/**
	 * Gets the reference for attribute mqcscStartdata.
	 * @return the mqcscStartdata attribute reference
	 */
	public ElementaryRangeReference getMqcscStartdataReference() {
		return mqcscStartdata.getReference();
	}

	/**
	 * Getter for mqcscStartdata attribute.
	 * @return mqcscStartdata attribute
	 */
	public String getMqcscStartdata() {
		return mqcscStartdata.getValue();
	}

	/**
	 * Setter for mqcscStartdata attribute.
	 * @param mqcscStartdata the new value of mqcscStartdata
	 */
	public void setMqcscStartdata(String mqcscStartdata) {
		this.mqcscStartdata.setValue(mqcscStartdata);
	}
	/**
	 * Gets the reference for attribute mqcscTerminput.
	 * @return the mqcscTerminput attribute reference
	 */
	public ElementaryRangeReference getMqcscTerminputReference() {
		return mqcscTerminput.getReference();
	}

	/**
	 * Getter for mqcscTerminput attribute.
	 * @return mqcscTerminput attribute
	 */
	public String getMqcscTerminput() {
		return mqcscTerminput.getValue();
	}

	/**
	 * Setter for mqcscTerminput attribute.
	 * @param mqcscTerminput the new value of mqcscTerminput
	 */
	public void setMqcscTerminput(String mqcscTerminput) {
		this.mqcscTerminput.setValue(mqcscTerminput);
	}
	/**
	 * Gets the reference for attribute mqcscNone.
	 * @return the mqcscNone attribute reference
	 */
	public ElementaryRangeReference getMqcscNoneReference() {
		return mqcscNone.getReference();
	}

	/**
	 * Getter for mqcscNone attribute.
	 * @return mqcscNone attribute
	 */
	public String getMqcscNone() {
		return mqcscNone.getValue();
	}

	/**
	 * Setter for mqcscNone attribute.
	 * @param mqcscNone the new value of mqcscNone
	 */
	public void setMqcscNone(String mqcscNone) {
		this.mqcscNone.setValue(mqcscNone);
	}
}
