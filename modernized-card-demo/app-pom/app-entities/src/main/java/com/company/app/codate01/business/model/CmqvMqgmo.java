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
 * Data simplifier entity CmqvMqgmo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqgmoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQGMO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqgmoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqgmoVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoVersion3' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoVersion4' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqgmoLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoLength3' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoLength4' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoWait' field, <br>
 *  * Get Message Options<br></p>
 * 
 * <p>About 'mqgmoNoWait' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoSetSignal' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoFailIfQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoSyncpoint' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoSyncpointIfPersistent' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoNoSyncpoint' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoMarkSkipBackout' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoBrowseFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoBrowseNext' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoBrowseMsgUnderCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoMsgUnderCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoLock' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoUnlock' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoAcceptTruncatedMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoConvert' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoLogicalOrder' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoCompleteMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoAllMsgsAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoAllSegmentsAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoMarkBrowseHandle' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoMarkBrowseCoOp' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoUnmarkBrowseCoOp' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoUnmarkBrowseHandle' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoUnmarkedBrowseMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoPropertiesForceMqrfh2' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoNoProperties' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoPropertiesInHandle' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoPropertiesCompatibility' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoPropertiesAsQDef' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoNone' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoBrowseHandle' field, <br>
 * </p>
 * 
 * <p>About 'mqgmoBrowseCoOp' field, <br>
 * </p>
 * 
 * <p>About 'mqwiUnlimited' field, <br>
 *  * Wait Interval<br></p>
 * 
 * <p>About 'mqecMsgArrived' field, <br>
 *  * Signal Values<br></p>
 * 
 * <p>About 'mqecWaitIntervalExpired' field, <br>
 * </p>
 * 
 * <p>About 'mqecWaitCanceled' field, <br>
 * </p>
 * 
 * <p>About 'mqecQMgrQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqecConnectionQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqmoMatchMsgId' field, <br>
 *  * Match Options<br></p>
 * 
 * <p>About 'mqmoMatchCorrelId' field, <br>
 * </p>
 * 
 * <p>About 'mqmoMatchGroupId' field, <br>
 * </p>
 * 
 * <p>About 'mqmoMatchMsgSeqNumber' field, <br>
 * </p>
 * 
 * <p>About 'mqmoMatchOffset' field, <br>
 * </p>
 * 
 * <p>About 'mqmoMatchMsgToken' field, <br>
 * </p>
 * 
 * <p>About 'mqmoNone' field, <br>
 * </p>
 * 
 * <p>About 'mqgsNotInGroup' field, <br>
 *  * Group Status<br></p>
 * 
 * <p>About 'mqgsMsgInGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqgsLastMsgInGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqssNotASegment' field, <br>
 *  * Segment Status<br></p>
 * 
 * <p>About 'mqssSegment' field, <br>
 * </p>
 * 
 * <p>About 'mqssLastSegment' field, <br>
 * </p>
 * 
 * <p>About 'mqsegInhibited' field, <br>
 *  * Segmentation<br></p>
 * 
 * <p>About 'mqsegAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqmtokNone' field, <br>
 *  * Message Token<br></p>
 * 
 * <p>About 'mqrlUndefined' field, <br>
 *  * Returned Length<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqgmo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQGMO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqgmoStrucId = new Elementary(root,new AlphanumericType(4),"GMO ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqgmoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqgmoVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqgmoVersion3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqgmoVersion4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqgmoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqgmoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("72"));
	private final Elementary mqgmoLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("80"));
	private final Elementary mqgmoLength3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("100"));
	private final Elementary mqgmoLength4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("112"));
	private final Elementary mqgmoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("112"));
	
	/**
	 * * Get Message Options
	 */
	private final Elementary mqgmoWait = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqgmoNoWait = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqgmoSetSignal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqgmoFailIfQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	private final Elementary mqgmoSyncpoint = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqgmoSyncpointIfPersistent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4096"));
	private final Elementary mqgmoNoSyncpoint = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqgmoMarkSkipBackout = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqgmoBrowseFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqgmoBrowseNext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqgmoBrowseMsgUnderCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqgmoMsgUnderCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqgmoLock = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqgmoUnlock = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqgmoAcceptTruncatedMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqgmoConvert = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16384"));
	private final Elementary mqgmoLogicalOrder = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32768"));
	private final Elementary mqgmoCompleteMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqgmoAllMsgsAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("131072"));
	private final Elementary mqgmoAllSegmentsAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262144"));
	private final Elementary mqgmoMarkBrowseHandle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1048576"));
	private final Elementary mqgmoMarkBrowseCoOp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097152"));
	private final Elementary mqgmoUnmarkBrowseCoOp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4194304"));
	private final Elementary mqgmoUnmarkBrowseHandle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8388608"));
	private final Elementary mqgmoUnmarkedBrowseMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16777216"));
	private final Elementary mqgmoPropertiesForceMqrfh2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("33554432"));
	private final Elementary mqgmoNoProperties = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("67108864"));
	private final Elementary mqgmoPropertiesInHandle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("134217728"));
	private final Elementary mqgmoPropertiesCompatibility = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("268435456"));
	private final Elementary mqgmoPropertiesAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqgmoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqgmoBrowseHandle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("17825808"));
	private final Elementary mqgmoBrowseCoOp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("18874384"));
	
	/**
	 * * Wait Interval
	 */
	private final Elementary mqwiUnlimited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Signal Values
	 */
	private final Elementary mqecMsgArrived = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqecWaitIntervalExpired = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqecWaitCanceled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqecQMgrQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqecConnectionQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	
	/**
	 * * Match Options
	 */
	private final Elementary mqmoMatchMsgId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmoMatchCorrelId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqmoMatchGroupId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqmoMatchMsgSeqNumber = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqmoMatchOffset = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqmoMatchMsgToken = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqmoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Group Status
	 */
	private final Elementary mqgsNotInGroup = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary mqgsMsgInGroup = new Elementary(root,new AlphanumericType(1),"G");
	private final Elementary mqgsLastMsgInGroup = new Elementary(root,new AlphanumericType(1),"L");
	
	/**
	 * * Segment Status
	 */
	private final Elementary mqssNotASegment = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary mqssSegment = new Elementary(root,new AlphanumericType(1),"S");
	private final Elementary mqssLastSegment = new Elementary(root,new AlphanumericType(1),"L");
	
	/**
	 * * Segmentation
	 */
	private final Elementary mqsegInhibited = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary mqsegAllowed = new Elementary(root,new AlphanumericType(1),"A");
	
	/**
	 * * Message Token
	 */
	private final Elementary mqmtokNone = new Elementary(root,new AlphanumericType(16),Record.LOW_VALUES);
	
	/**
	 * * Returned Length
	 */
	private final Elementary mqrlUndefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * Instantiate a new CmqvMqgmo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqgmo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqgmo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqgmo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqgmoStrucId.
	 * @return the mqgmoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqgmoStrucIdReference() {
		return mqgmoStrucId.getReference();
	}

	/**
	 * Getter for mqgmoStrucId attribute.
	 * @return mqgmoStrucId attribute
	 */
	public String getMqgmoStrucId() {
		return mqgmoStrucId.getValue();
	}

	/**
	 * Setter for mqgmoStrucId attribute.
	 * @param mqgmoStrucId the new value of mqgmoStrucId
	 */
	public void setMqgmoStrucId(String mqgmoStrucId) {
		this.mqgmoStrucId.setValue(mqgmoStrucId);
	}
	/**
	 * Gets the reference for attribute mqgmoVersion1.
	 * @return the mqgmoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqgmoVersion1Reference() {
		return mqgmoVersion1.getReference();
	}

	/**
	 * Getter for mqgmoVersion1 attribute.
	 * @return mqgmoVersion1 attribute
	 */
	public int getMqgmoVersion1() {
		return mqgmoVersion1.getValue();
	}

	/**
	 * Setter for mqgmoVersion1 attribute.
	 * @param mqgmoVersion1 the new value of mqgmoVersion1
	 */
	public void setMqgmoVersion1(int mqgmoVersion1) {
		this.mqgmoVersion1.setValue(mqgmoVersion1);
	}
	/**
	 * Gets the reference for attribute mqgmoVersion2.
	 * @return the mqgmoVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqgmoVersion2Reference() {
		return mqgmoVersion2.getReference();
	}

	/**
	 * Getter for mqgmoVersion2 attribute.
	 * @return mqgmoVersion2 attribute
	 */
	public int getMqgmoVersion2() {
		return mqgmoVersion2.getValue();
	}

	/**
	 * Setter for mqgmoVersion2 attribute.
	 * @param mqgmoVersion2 the new value of mqgmoVersion2
	 */
	public void setMqgmoVersion2(int mqgmoVersion2) {
		this.mqgmoVersion2.setValue(mqgmoVersion2);
	}
	/**
	 * Gets the reference for attribute mqgmoVersion3.
	 * @return the mqgmoVersion3 attribute reference
	 */
	public ElementaryRangeReference getMqgmoVersion3Reference() {
		return mqgmoVersion3.getReference();
	}

	/**
	 * Getter for mqgmoVersion3 attribute.
	 * @return mqgmoVersion3 attribute
	 */
	public int getMqgmoVersion3() {
		return mqgmoVersion3.getValue();
	}

	/**
	 * Setter for mqgmoVersion3 attribute.
	 * @param mqgmoVersion3 the new value of mqgmoVersion3
	 */
	public void setMqgmoVersion3(int mqgmoVersion3) {
		this.mqgmoVersion3.setValue(mqgmoVersion3);
	}
	/**
	 * Gets the reference for attribute mqgmoVersion4.
	 * @return the mqgmoVersion4 attribute reference
	 */
	public ElementaryRangeReference getMqgmoVersion4Reference() {
		return mqgmoVersion4.getReference();
	}

	/**
	 * Getter for mqgmoVersion4 attribute.
	 * @return mqgmoVersion4 attribute
	 */
	public int getMqgmoVersion4() {
		return mqgmoVersion4.getValue();
	}

	/**
	 * Setter for mqgmoVersion4 attribute.
	 * @param mqgmoVersion4 the new value of mqgmoVersion4
	 */
	public void setMqgmoVersion4(int mqgmoVersion4) {
		this.mqgmoVersion4.setValue(mqgmoVersion4);
	}
	/**
	 * Gets the reference for attribute mqgmoCurrentVersion.
	 * @return the mqgmoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqgmoCurrentVersionReference() {
		return mqgmoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqgmoCurrentVersion attribute.
	 * @return mqgmoCurrentVersion attribute
	 */
	public int getMqgmoCurrentVersion() {
		return mqgmoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqgmoCurrentVersion attribute.
	 * @param mqgmoCurrentVersion the new value of mqgmoCurrentVersion
	 */
	public void setMqgmoCurrentVersion(int mqgmoCurrentVersion) {
		this.mqgmoCurrentVersion.setValue(mqgmoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqgmoLength1.
	 * @return the mqgmoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqgmoLength1Reference() {
		return mqgmoLength1.getReference();
	}

	/**
	 * Getter for mqgmoLength1 attribute.
	 * @return mqgmoLength1 attribute
	 */
	public int getMqgmoLength1() {
		return mqgmoLength1.getValue();
	}

	/**
	 * Setter for mqgmoLength1 attribute.
	 * @param mqgmoLength1 the new value of mqgmoLength1
	 */
	public void setMqgmoLength1(int mqgmoLength1) {
		this.mqgmoLength1.setValue(mqgmoLength1);
	}
	/**
	 * Gets the reference for attribute mqgmoLength2.
	 * @return the mqgmoLength2 attribute reference
	 */
	public ElementaryRangeReference getMqgmoLength2Reference() {
		return mqgmoLength2.getReference();
	}

	/**
	 * Getter for mqgmoLength2 attribute.
	 * @return mqgmoLength2 attribute
	 */
	public int getMqgmoLength2() {
		return mqgmoLength2.getValue();
	}

	/**
	 * Setter for mqgmoLength2 attribute.
	 * @param mqgmoLength2 the new value of mqgmoLength2
	 */
	public void setMqgmoLength2(int mqgmoLength2) {
		this.mqgmoLength2.setValue(mqgmoLength2);
	}
	/**
	 * Gets the reference for attribute mqgmoLength3.
	 * @return the mqgmoLength3 attribute reference
	 */
	public ElementaryRangeReference getMqgmoLength3Reference() {
		return mqgmoLength3.getReference();
	}

	/**
	 * Getter for mqgmoLength3 attribute.
	 * @return mqgmoLength3 attribute
	 */
	public int getMqgmoLength3() {
		return mqgmoLength3.getValue();
	}

	/**
	 * Setter for mqgmoLength3 attribute.
	 * @param mqgmoLength3 the new value of mqgmoLength3
	 */
	public void setMqgmoLength3(int mqgmoLength3) {
		this.mqgmoLength3.setValue(mqgmoLength3);
	}
	/**
	 * Gets the reference for attribute mqgmoLength4.
	 * @return the mqgmoLength4 attribute reference
	 */
	public ElementaryRangeReference getMqgmoLength4Reference() {
		return mqgmoLength4.getReference();
	}

	/**
	 * Getter for mqgmoLength4 attribute.
	 * @return mqgmoLength4 attribute
	 */
	public int getMqgmoLength4() {
		return mqgmoLength4.getValue();
	}

	/**
	 * Setter for mqgmoLength4 attribute.
	 * @param mqgmoLength4 the new value of mqgmoLength4
	 */
	public void setMqgmoLength4(int mqgmoLength4) {
		this.mqgmoLength4.setValue(mqgmoLength4);
	}
	/**
	 * Gets the reference for attribute mqgmoCurrentLength.
	 * @return the mqgmoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqgmoCurrentLengthReference() {
		return mqgmoCurrentLength.getReference();
	}

	/**
	 * Getter for mqgmoCurrentLength attribute.
	 * @return mqgmoCurrentLength attribute
	 */
	public int getMqgmoCurrentLength() {
		return mqgmoCurrentLength.getValue();
	}

	/**
	 * Setter for mqgmoCurrentLength attribute.
	 * @param mqgmoCurrentLength the new value of mqgmoCurrentLength
	 */
	public void setMqgmoCurrentLength(int mqgmoCurrentLength) {
		this.mqgmoCurrentLength.setValue(mqgmoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqgmoWait.
	 * @return the mqgmoWait attribute reference
	 */
	public ElementaryRangeReference getMqgmoWaitReference() {
		return mqgmoWait.getReference();
	}

	/**
	 * Getter for mqgmoWait attribute.
	 * @return mqgmoWait attribute
	 */
	public int getMqgmoWait() {
		return mqgmoWait.getValue();
	}

	/**
	 * Setter for mqgmoWait attribute.
	 * @param mqgmoWait the new value of mqgmoWait
	 */
	public void setMqgmoWait(int mqgmoWait) {
		this.mqgmoWait.setValue(mqgmoWait);
	}
	/**
	 * Gets the reference for attribute mqgmoNoWait.
	 * @return the mqgmoNoWait attribute reference
	 */
	public ElementaryRangeReference getMqgmoNoWaitReference() {
		return mqgmoNoWait.getReference();
	}

	/**
	 * Getter for mqgmoNoWait attribute.
	 * @return mqgmoNoWait attribute
	 */
	public int getMqgmoNoWait() {
		return mqgmoNoWait.getValue();
	}

	/**
	 * Setter for mqgmoNoWait attribute.
	 * @param mqgmoNoWait the new value of mqgmoNoWait
	 */
	public void setMqgmoNoWait(int mqgmoNoWait) {
		this.mqgmoNoWait.setValue(mqgmoNoWait);
	}
	/**
	 * Gets the reference for attribute mqgmoSetSignal.
	 * @return the mqgmoSetSignal attribute reference
	 */
	public ElementaryRangeReference getMqgmoSetSignalReference() {
		return mqgmoSetSignal.getReference();
	}

	/**
	 * Getter for mqgmoSetSignal attribute.
	 * @return mqgmoSetSignal attribute
	 */
	public int getMqgmoSetSignal() {
		return mqgmoSetSignal.getValue();
	}

	/**
	 * Setter for mqgmoSetSignal attribute.
	 * @param mqgmoSetSignal the new value of mqgmoSetSignal
	 */
	public void setMqgmoSetSignal(int mqgmoSetSignal) {
		this.mqgmoSetSignal.setValue(mqgmoSetSignal);
	}
	/**
	 * Gets the reference for attribute mqgmoFailIfQuiescing.
	 * @return the mqgmoFailIfQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqgmoFailIfQuiescingReference() {
		return mqgmoFailIfQuiescing.getReference();
	}

	/**
	 * Getter for mqgmoFailIfQuiescing attribute.
	 * @return mqgmoFailIfQuiescing attribute
	 */
	public int getMqgmoFailIfQuiescing() {
		return mqgmoFailIfQuiescing.getValue();
	}

	/**
	 * Setter for mqgmoFailIfQuiescing attribute.
	 * @param mqgmoFailIfQuiescing the new value of mqgmoFailIfQuiescing
	 */
	public void setMqgmoFailIfQuiescing(int mqgmoFailIfQuiescing) {
		this.mqgmoFailIfQuiescing.setValue(mqgmoFailIfQuiescing);
	}
	/**
	 * Gets the reference for attribute mqgmoSyncpoint.
	 * @return the mqgmoSyncpoint attribute reference
	 */
	public ElementaryRangeReference getMqgmoSyncpointReference() {
		return mqgmoSyncpoint.getReference();
	}

	/**
	 * Getter for mqgmoSyncpoint attribute.
	 * @return mqgmoSyncpoint attribute
	 */
	public int getMqgmoSyncpoint() {
		return mqgmoSyncpoint.getValue();
	}

	/**
	 * Setter for mqgmoSyncpoint attribute.
	 * @param mqgmoSyncpoint the new value of mqgmoSyncpoint
	 */
	public void setMqgmoSyncpoint(int mqgmoSyncpoint) {
		this.mqgmoSyncpoint.setValue(mqgmoSyncpoint);
	}
	/**
	 * Gets the reference for attribute mqgmoSyncpointIfPersistent.
	 * @return the mqgmoSyncpointIfPersistent attribute reference
	 */
	public ElementaryRangeReference getMqgmoSyncpointIfPersistentReference() {
		return mqgmoSyncpointIfPersistent.getReference();
	}

	/**
	 * Getter for mqgmoSyncpointIfPersistent attribute.
	 * @return mqgmoSyncpointIfPersistent attribute
	 */
	public int getMqgmoSyncpointIfPersistent() {
		return mqgmoSyncpointIfPersistent.getValue();
	}

	/**
	 * Setter for mqgmoSyncpointIfPersistent attribute.
	 * @param mqgmoSyncpointIfPersistent the new value of mqgmoSyncpointIfPersistent
	 */
	public void setMqgmoSyncpointIfPersistent(int mqgmoSyncpointIfPersistent) {
		this.mqgmoSyncpointIfPersistent.setValue(mqgmoSyncpointIfPersistent);
	}
	/**
	 * Gets the reference for attribute mqgmoNoSyncpoint.
	 * @return the mqgmoNoSyncpoint attribute reference
	 */
	public ElementaryRangeReference getMqgmoNoSyncpointReference() {
		return mqgmoNoSyncpoint.getReference();
	}

	/**
	 * Getter for mqgmoNoSyncpoint attribute.
	 * @return mqgmoNoSyncpoint attribute
	 */
	public int getMqgmoNoSyncpoint() {
		return mqgmoNoSyncpoint.getValue();
	}

	/**
	 * Setter for mqgmoNoSyncpoint attribute.
	 * @param mqgmoNoSyncpoint the new value of mqgmoNoSyncpoint
	 */
	public void setMqgmoNoSyncpoint(int mqgmoNoSyncpoint) {
		this.mqgmoNoSyncpoint.setValue(mqgmoNoSyncpoint);
	}
	/**
	 * Gets the reference for attribute mqgmoMarkSkipBackout.
	 * @return the mqgmoMarkSkipBackout attribute reference
	 */
	public ElementaryRangeReference getMqgmoMarkSkipBackoutReference() {
		return mqgmoMarkSkipBackout.getReference();
	}

	/**
	 * Getter for mqgmoMarkSkipBackout attribute.
	 * @return mqgmoMarkSkipBackout attribute
	 */
	public int getMqgmoMarkSkipBackout() {
		return mqgmoMarkSkipBackout.getValue();
	}

	/**
	 * Setter for mqgmoMarkSkipBackout attribute.
	 * @param mqgmoMarkSkipBackout the new value of mqgmoMarkSkipBackout
	 */
	public void setMqgmoMarkSkipBackout(int mqgmoMarkSkipBackout) {
		this.mqgmoMarkSkipBackout.setValue(mqgmoMarkSkipBackout);
	}
	/**
	 * Gets the reference for attribute mqgmoBrowseFirst.
	 * @return the mqgmoBrowseFirst attribute reference
	 */
	public ElementaryRangeReference getMqgmoBrowseFirstReference() {
		return mqgmoBrowseFirst.getReference();
	}

	/**
	 * Getter for mqgmoBrowseFirst attribute.
	 * @return mqgmoBrowseFirst attribute
	 */
	public int getMqgmoBrowseFirst() {
		return mqgmoBrowseFirst.getValue();
	}

	/**
	 * Setter for mqgmoBrowseFirst attribute.
	 * @param mqgmoBrowseFirst the new value of mqgmoBrowseFirst
	 */
	public void setMqgmoBrowseFirst(int mqgmoBrowseFirst) {
		this.mqgmoBrowseFirst.setValue(mqgmoBrowseFirst);
	}
	/**
	 * Gets the reference for attribute mqgmoBrowseNext.
	 * @return the mqgmoBrowseNext attribute reference
	 */
	public ElementaryRangeReference getMqgmoBrowseNextReference() {
		return mqgmoBrowseNext.getReference();
	}

	/**
	 * Getter for mqgmoBrowseNext attribute.
	 * @return mqgmoBrowseNext attribute
	 */
	public int getMqgmoBrowseNext() {
		return mqgmoBrowseNext.getValue();
	}

	/**
	 * Setter for mqgmoBrowseNext attribute.
	 * @param mqgmoBrowseNext the new value of mqgmoBrowseNext
	 */
	public void setMqgmoBrowseNext(int mqgmoBrowseNext) {
		this.mqgmoBrowseNext.setValue(mqgmoBrowseNext);
	}
	/**
	 * Gets the reference for attribute mqgmoBrowseMsgUnderCursor.
	 * @return the mqgmoBrowseMsgUnderCursor attribute reference
	 */
	public ElementaryRangeReference getMqgmoBrowseMsgUnderCursorReference() {
		return mqgmoBrowseMsgUnderCursor.getReference();
	}

	/**
	 * Getter for mqgmoBrowseMsgUnderCursor attribute.
	 * @return mqgmoBrowseMsgUnderCursor attribute
	 */
	public int getMqgmoBrowseMsgUnderCursor() {
		return mqgmoBrowseMsgUnderCursor.getValue();
	}

	/**
	 * Setter for mqgmoBrowseMsgUnderCursor attribute.
	 * @param mqgmoBrowseMsgUnderCursor the new value of mqgmoBrowseMsgUnderCursor
	 */
	public void setMqgmoBrowseMsgUnderCursor(int mqgmoBrowseMsgUnderCursor) {
		this.mqgmoBrowseMsgUnderCursor.setValue(mqgmoBrowseMsgUnderCursor);
	}
	/**
	 * Gets the reference for attribute mqgmoMsgUnderCursor.
	 * @return the mqgmoMsgUnderCursor attribute reference
	 */
	public ElementaryRangeReference getMqgmoMsgUnderCursorReference() {
		return mqgmoMsgUnderCursor.getReference();
	}

	/**
	 * Getter for mqgmoMsgUnderCursor attribute.
	 * @return mqgmoMsgUnderCursor attribute
	 */
	public int getMqgmoMsgUnderCursor() {
		return mqgmoMsgUnderCursor.getValue();
	}

	/**
	 * Setter for mqgmoMsgUnderCursor attribute.
	 * @param mqgmoMsgUnderCursor the new value of mqgmoMsgUnderCursor
	 */
	public void setMqgmoMsgUnderCursor(int mqgmoMsgUnderCursor) {
		this.mqgmoMsgUnderCursor.setValue(mqgmoMsgUnderCursor);
	}
	/**
	 * Gets the reference for attribute mqgmoLock.
	 * @return the mqgmoLock attribute reference
	 */
	public ElementaryRangeReference getMqgmoLockReference() {
		return mqgmoLock.getReference();
	}

	/**
	 * Getter for mqgmoLock attribute.
	 * @return mqgmoLock attribute
	 */
	public int getMqgmoLock() {
		return mqgmoLock.getValue();
	}

	/**
	 * Setter for mqgmoLock attribute.
	 * @param mqgmoLock the new value of mqgmoLock
	 */
	public void setMqgmoLock(int mqgmoLock) {
		this.mqgmoLock.setValue(mqgmoLock);
	}
	/**
	 * Gets the reference for attribute mqgmoUnlock.
	 * @return the mqgmoUnlock attribute reference
	 */
	public ElementaryRangeReference getMqgmoUnlockReference() {
		return mqgmoUnlock.getReference();
	}

	/**
	 * Getter for mqgmoUnlock attribute.
	 * @return mqgmoUnlock attribute
	 */
	public int getMqgmoUnlock() {
		return mqgmoUnlock.getValue();
	}

	/**
	 * Setter for mqgmoUnlock attribute.
	 * @param mqgmoUnlock the new value of mqgmoUnlock
	 */
	public void setMqgmoUnlock(int mqgmoUnlock) {
		this.mqgmoUnlock.setValue(mqgmoUnlock);
	}
	/**
	 * Gets the reference for attribute mqgmoAcceptTruncatedMsg.
	 * @return the mqgmoAcceptTruncatedMsg attribute reference
	 */
	public ElementaryRangeReference getMqgmoAcceptTruncatedMsgReference() {
		return mqgmoAcceptTruncatedMsg.getReference();
	}

	/**
	 * Getter for mqgmoAcceptTruncatedMsg attribute.
	 * @return mqgmoAcceptTruncatedMsg attribute
	 */
	public int getMqgmoAcceptTruncatedMsg() {
		return mqgmoAcceptTruncatedMsg.getValue();
	}

	/**
	 * Setter for mqgmoAcceptTruncatedMsg attribute.
	 * @param mqgmoAcceptTruncatedMsg the new value of mqgmoAcceptTruncatedMsg
	 */
	public void setMqgmoAcceptTruncatedMsg(int mqgmoAcceptTruncatedMsg) {
		this.mqgmoAcceptTruncatedMsg.setValue(mqgmoAcceptTruncatedMsg);
	}
	/**
	 * Gets the reference for attribute mqgmoConvert.
	 * @return the mqgmoConvert attribute reference
	 */
	public ElementaryRangeReference getMqgmoConvertReference() {
		return mqgmoConvert.getReference();
	}

	/**
	 * Getter for mqgmoConvert attribute.
	 * @return mqgmoConvert attribute
	 */
	public int getMqgmoConvert() {
		return mqgmoConvert.getValue();
	}

	/**
	 * Setter for mqgmoConvert attribute.
	 * @param mqgmoConvert the new value of mqgmoConvert
	 */
	public void setMqgmoConvert(int mqgmoConvert) {
		this.mqgmoConvert.setValue(mqgmoConvert);
	}
	/**
	 * Gets the reference for attribute mqgmoLogicalOrder.
	 * @return the mqgmoLogicalOrder attribute reference
	 */
	public ElementaryRangeReference getMqgmoLogicalOrderReference() {
		return mqgmoLogicalOrder.getReference();
	}

	/**
	 * Getter for mqgmoLogicalOrder attribute.
	 * @return mqgmoLogicalOrder attribute
	 */
	public int getMqgmoLogicalOrder() {
		return mqgmoLogicalOrder.getValue();
	}

	/**
	 * Setter for mqgmoLogicalOrder attribute.
	 * @param mqgmoLogicalOrder the new value of mqgmoLogicalOrder
	 */
	public void setMqgmoLogicalOrder(int mqgmoLogicalOrder) {
		this.mqgmoLogicalOrder.setValue(mqgmoLogicalOrder);
	}
	/**
	 * Gets the reference for attribute mqgmoCompleteMsg.
	 * @return the mqgmoCompleteMsg attribute reference
	 */
	public ElementaryRangeReference getMqgmoCompleteMsgReference() {
		return mqgmoCompleteMsg.getReference();
	}

	/**
	 * Getter for mqgmoCompleteMsg attribute.
	 * @return mqgmoCompleteMsg attribute
	 */
	public int getMqgmoCompleteMsg() {
		return mqgmoCompleteMsg.getValue();
	}

	/**
	 * Setter for mqgmoCompleteMsg attribute.
	 * @param mqgmoCompleteMsg the new value of mqgmoCompleteMsg
	 */
	public void setMqgmoCompleteMsg(int mqgmoCompleteMsg) {
		this.mqgmoCompleteMsg.setValue(mqgmoCompleteMsg);
	}
	/**
	 * Gets the reference for attribute mqgmoAllMsgsAvailable.
	 * @return the mqgmoAllMsgsAvailable attribute reference
	 */
	public ElementaryRangeReference getMqgmoAllMsgsAvailableReference() {
		return mqgmoAllMsgsAvailable.getReference();
	}

	/**
	 * Getter for mqgmoAllMsgsAvailable attribute.
	 * @return mqgmoAllMsgsAvailable attribute
	 */
	public int getMqgmoAllMsgsAvailable() {
		return mqgmoAllMsgsAvailable.getValue();
	}

	/**
	 * Setter for mqgmoAllMsgsAvailable attribute.
	 * @param mqgmoAllMsgsAvailable the new value of mqgmoAllMsgsAvailable
	 */
	public void setMqgmoAllMsgsAvailable(int mqgmoAllMsgsAvailable) {
		this.mqgmoAllMsgsAvailable.setValue(mqgmoAllMsgsAvailable);
	}
	/**
	 * Gets the reference for attribute mqgmoAllSegmentsAvailable.
	 * @return the mqgmoAllSegmentsAvailable attribute reference
	 */
	public ElementaryRangeReference getMqgmoAllSegmentsAvailableReference() {
		return mqgmoAllSegmentsAvailable.getReference();
	}

	/**
	 * Getter for mqgmoAllSegmentsAvailable attribute.
	 * @return mqgmoAllSegmentsAvailable attribute
	 */
	public int getMqgmoAllSegmentsAvailable() {
		return mqgmoAllSegmentsAvailable.getValue();
	}

	/**
	 * Setter for mqgmoAllSegmentsAvailable attribute.
	 * @param mqgmoAllSegmentsAvailable the new value of mqgmoAllSegmentsAvailable
	 */
	public void setMqgmoAllSegmentsAvailable(int mqgmoAllSegmentsAvailable) {
		this.mqgmoAllSegmentsAvailable.setValue(mqgmoAllSegmentsAvailable);
	}
	/**
	 * Gets the reference for attribute mqgmoMarkBrowseHandle.
	 * @return the mqgmoMarkBrowseHandle attribute reference
	 */
	public ElementaryRangeReference getMqgmoMarkBrowseHandleReference() {
		return mqgmoMarkBrowseHandle.getReference();
	}

	/**
	 * Getter for mqgmoMarkBrowseHandle attribute.
	 * @return mqgmoMarkBrowseHandle attribute
	 */
	public int getMqgmoMarkBrowseHandle() {
		return mqgmoMarkBrowseHandle.getValue();
	}

	/**
	 * Setter for mqgmoMarkBrowseHandle attribute.
	 * @param mqgmoMarkBrowseHandle the new value of mqgmoMarkBrowseHandle
	 */
	public void setMqgmoMarkBrowseHandle(int mqgmoMarkBrowseHandle) {
		this.mqgmoMarkBrowseHandle.setValue(mqgmoMarkBrowseHandle);
	}
	/**
	 * Gets the reference for attribute mqgmoMarkBrowseCoOp.
	 * @return the mqgmoMarkBrowseCoOp attribute reference
	 */
	public ElementaryRangeReference getMqgmoMarkBrowseCoOpReference() {
		return mqgmoMarkBrowseCoOp.getReference();
	}

	/**
	 * Getter for mqgmoMarkBrowseCoOp attribute.
	 * @return mqgmoMarkBrowseCoOp attribute
	 */
	public int getMqgmoMarkBrowseCoOp() {
		return mqgmoMarkBrowseCoOp.getValue();
	}

	/**
	 * Setter for mqgmoMarkBrowseCoOp attribute.
	 * @param mqgmoMarkBrowseCoOp the new value of mqgmoMarkBrowseCoOp
	 */
	public void setMqgmoMarkBrowseCoOp(int mqgmoMarkBrowseCoOp) {
		this.mqgmoMarkBrowseCoOp.setValue(mqgmoMarkBrowseCoOp);
	}
	/**
	 * Gets the reference for attribute mqgmoUnmarkBrowseCoOp.
	 * @return the mqgmoUnmarkBrowseCoOp attribute reference
	 */
	public ElementaryRangeReference getMqgmoUnmarkBrowseCoOpReference() {
		return mqgmoUnmarkBrowseCoOp.getReference();
	}

	/**
	 * Getter for mqgmoUnmarkBrowseCoOp attribute.
	 * @return mqgmoUnmarkBrowseCoOp attribute
	 */
	public int getMqgmoUnmarkBrowseCoOp() {
		return mqgmoUnmarkBrowseCoOp.getValue();
	}

	/**
	 * Setter for mqgmoUnmarkBrowseCoOp attribute.
	 * @param mqgmoUnmarkBrowseCoOp the new value of mqgmoUnmarkBrowseCoOp
	 */
	public void setMqgmoUnmarkBrowseCoOp(int mqgmoUnmarkBrowseCoOp) {
		this.mqgmoUnmarkBrowseCoOp.setValue(mqgmoUnmarkBrowseCoOp);
	}
	/**
	 * Gets the reference for attribute mqgmoUnmarkBrowseHandle.
	 * @return the mqgmoUnmarkBrowseHandle attribute reference
	 */
	public ElementaryRangeReference getMqgmoUnmarkBrowseHandleReference() {
		return mqgmoUnmarkBrowseHandle.getReference();
	}

	/**
	 * Getter for mqgmoUnmarkBrowseHandle attribute.
	 * @return mqgmoUnmarkBrowseHandle attribute
	 */
	public int getMqgmoUnmarkBrowseHandle() {
		return mqgmoUnmarkBrowseHandle.getValue();
	}

	/**
	 * Setter for mqgmoUnmarkBrowseHandle attribute.
	 * @param mqgmoUnmarkBrowseHandle the new value of mqgmoUnmarkBrowseHandle
	 */
	public void setMqgmoUnmarkBrowseHandle(int mqgmoUnmarkBrowseHandle) {
		this.mqgmoUnmarkBrowseHandle.setValue(mqgmoUnmarkBrowseHandle);
	}
	/**
	 * Gets the reference for attribute mqgmoUnmarkedBrowseMsg.
	 * @return the mqgmoUnmarkedBrowseMsg attribute reference
	 */
	public ElementaryRangeReference getMqgmoUnmarkedBrowseMsgReference() {
		return mqgmoUnmarkedBrowseMsg.getReference();
	}

	/**
	 * Getter for mqgmoUnmarkedBrowseMsg attribute.
	 * @return mqgmoUnmarkedBrowseMsg attribute
	 */
	public int getMqgmoUnmarkedBrowseMsg() {
		return mqgmoUnmarkedBrowseMsg.getValue();
	}

	/**
	 * Setter for mqgmoUnmarkedBrowseMsg attribute.
	 * @param mqgmoUnmarkedBrowseMsg the new value of mqgmoUnmarkedBrowseMsg
	 */
	public void setMqgmoUnmarkedBrowseMsg(int mqgmoUnmarkedBrowseMsg) {
		this.mqgmoUnmarkedBrowseMsg.setValue(mqgmoUnmarkedBrowseMsg);
	}
	/**
	 * Gets the reference for attribute mqgmoPropertiesForceMqrfh2.
	 * @return the mqgmoPropertiesForceMqrfh2 attribute reference
	 */
	public ElementaryRangeReference getMqgmoPropertiesForceMqrfh2Reference() {
		return mqgmoPropertiesForceMqrfh2.getReference();
	}

	/**
	 * Getter for mqgmoPropertiesForceMqrfh2 attribute.
	 * @return mqgmoPropertiesForceMqrfh2 attribute
	 */
	public int getMqgmoPropertiesForceMqrfh2() {
		return mqgmoPropertiesForceMqrfh2.getValue();
	}

	/**
	 * Setter for mqgmoPropertiesForceMqrfh2 attribute.
	 * @param mqgmoPropertiesForceMqrfh2 the new value of mqgmoPropertiesForceMqrfh2
	 */
	public void setMqgmoPropertiesForceMqrfh2(int mqgmoPropertiesForceMqrfh2) {
		this.mqgmoPropertiesForceMqrfh2.setValue(mqgmoPropertiesForceMqrfh2);
	}
	/**
	 * Gets the reference for attribute mqgmoNoProperties.
	 * @return the mqgmoNoProperties attribute reference
	 */
	public ElementaryRangeReference getMqgmoNoPropertiesReference() {
		return mqgmoNoProperties.getReference();
	}

	/**
	 * Getter for mqgmoNoProperties attribute.
	 * @return mqgmoNoProperties attribute
	 */
	public int getMqgmoNoProperties() {
		return mqgmoNoProperties.getValue();
	}

	/**
	 * Setter for mqgmoNoProperties attribute.
	 * @param mqgmoNoProperties the new value of mqgmoNoProperties
	 */
	public void setMqgmoNoProperties(int mqgmoNoProperties) {
		this.mqgmoNoProperties.setValue(mqgmoNoProperties);
	}
	/**
	 * Gets the reference for attribute mqgmoPropertiesInHandle.
	 * @return the mqgmoPropertiesInHandle attribute reference
	 */
	public ElementaryRangeReference getMqgmoPropertiesInHandleReference() {
		return mqgmoPropertiesInHandle.getReference();
	}

	/**
	 * Getter for mqgmoPropertiesInHandle attribute.
	 * @return mqgmoPropertiesInHandle attribute
	 */
	public int getMqgmoPropertiesInHandle() {
		return mqgmoPropertiesInHandle.getValue();
	}

	/**
	 * Setter for mqgmoPropertiesInHandle attribute.
	 * @param mqgmoPropertiesInHandle the new value of mqgmoPropertiesInHandle
	 */
	public void setMqgmoPropertiesInHandle(int mqgmoPropertiesInHandle) {
		this.mqgmoPropertiesInHandle.setValue(mqgmoPropertiesInHandle);
	}
	/**
	 * Gets the reference for attribute mqgmoPropertiesCompatibility.
	 * @return the mqgmoPropertiesCompatibility attribute reference
	 */
	public ElementaryRangeReference getMqgmoPropertiesCompatibilityReference() {
		return mqgmoPropertiesCompatibility.getReference();
	}

	/**
	 * Getter for mqgmoPropertiesCompatibility attribute.
	 * @return mqgmoPropertiesCompatibility attribute
	 */
	public int getMqgmoPropertiesCompatibility() {
		return mqgmoPropertiesCompatibility.getValue();
	}

	/**
	 * Setter for mqgmoPropertiesCompatibility attribute.
	 * @param mqgmoPropertiesCompatibility the new value of mqgmoPropertiesCompatibility
	 */
	public void setMqgmoPropertiesCompatibility(int mqgmoPropertiesCompatibility) {
		this.mqgmoPropertiesCompatibility.setValue(mqgmoPropertiesCompatibility);
	}
	/**
	 * Gets the reference for attribute mqgmoPropertiesAsQDef.
	 * @return the mqgmoPropertiesAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqgmoPropertiesAsQDefReference() {
		return mqgmoPropertiesAsQDef.getReference();
	}

	/**
	 * Getter for mqgmoPropertiesAsQDef attribute.
	 * @return mqgmoPropertiesAsQDef attribute
	 */
	public int getMqgmoPropertiesAsQDef() {
		return mqgmoPropertiesAsQDef.getValue();
	}

	/**
	 * Setter for mqgmoPropertiesAsQDef attribute.
	 * @param mqgmoPropertiesAsQDef the new value of mqgmoPropertiesAsQDef
	 */
	public void setMqgmoPropertiesAsQDef(int mqgmoPropertiesAsQDef) {
		this.mqgmoPropertiesAsQDef.setValue(mqgmoPropertiesAsQDef);
	}
	/**
	 * Gets the reference for attribute mqgmoNone.
	 * @return the mqgmoNone attribute reference
	 */
	public ElementaryRangeReference getMqgmoNoneReference() {
		return mqgmoNone.getReference();
	}

	/**
	 * Getter for mqgmoNone attribute.
	 * @return mqgmoNone attribute
	 */
	public int getMqgmoNone() {
		return mqgmoNone.getValue();
	}

	/**
	 * Setter for mqgmoNone attribute.
	 * @param mqgmoNone the new value of mqgmoNone
	 */
	public void setMqgmoNone(int mqgmoNone) {
		this.mqgmoNone.setValue(mqgmoNone);
	}
	/**
	 * Gets the reference for attribute mqgmoBrowseHandle.
	 * @return the mqgmoBrowseHandle attribute reference
	 */
	public ElementaryRangeReference getMqgmoBrowseHandleReference() {
		return mqgmoBrowseHandle.getReference();
	}

	/**
	 * Getter for mqgmoBrowseHandle attribute.
	 * @return mqgmoBrowseHandle attribute
	 */
	public int getMqgmoBrowseHandle() {
		return mqgmoBrowseHandle.getValue();
	}

	/**
	 * Setter for mqgmoBrowseHandle attribute.
	 * @param mqgmoBrowseHandle the new value of mqgmoBrowseHandle
	 */
	public void setMqgmoBrowseHandle(int mqgmoBrowseHandle) {
		this.mqgmoBrowseHandle.setValue(mqgmoBrowseHandle);
	}
	/**
	 * Gets the reference for attribute mqgmoBrowseCoOp.
	 * @return the mqgmoBrowseCoOp attribute reference
	 */
	public ElementaryRangeReference getMqgmoBrowseCoOpReference() {
		return mqgmoBrowseCoOp.getReference();
	}

	/**
	 * Getter for mqgmoBrowseCoOp attribute.
	 * @return mqgmoBrowseCoOp attribute
	 */
	public int getMqgmoBrowseCoOp() {
		return mqgmoBrowseCoOp.getValue();
	}

	/**
	 * Setter for mqgmoBrowseCoOp attribute.
	 * @param mqgmoBrowseCoOp the new value of mqgmoBrowseCoOp
	 */
	public void setMqgmoBrowseCoOp(int mqgmoBrowseCoOp) {
		this.mqgmoBrowseCoOp.setValue(mqgmoBrowseCoOp);
	}
	/**
	 * Gets the reference for attribute mqwiUnlimited.
	 * @return the mqwiUnlimited attribute reference
	 */
	public ElementaryRangeReference getMqwiUnlimitedReference() {
		return mqwiUnlimited.getReference();
	}

	/**
	 * Getter for mqwiUnlimited attribute.
	 * @return mqwiUnlimited attribute
	 */
	public int getMqwiUnlimited() {
		return mqwiUnlimited.getValue();
	}

	/**
	 * Setter for mqwiUnlimited attribute.
	 * @param mqwiUnlimited the new value of mqwiUnlimited
	 */
	public void setMqwiUnlimited(int mqwiUnlimited) {
		this.mqwiUnlimited.setValue(mqwiUnlimited);
	}
	/**
	 * Gets the reference for attribute mqecMsgArrived.
	 * @return the mqecMsgArrived attribute reference
	 */
	public ElementaryRangeReference getMqecMsgArrivedReference() {
		return mqecMsgArrived.getReference();
	}

	/**
	 * Getter for mqecMsgArrived attribute.
	 * @return mqecMsgArrived attribute
	 */
	public int getMqecMsgArrived() {
		return mqecMsgArrived.getValue();
	}

	/**
	 * Setter for mqecMsgArrived attribute.
	 * @param mqecMsgArrived the new value of mqecMsgArrived
	 */
	public void setMqecMsgArrived(int mqecMsgArrived) {
		this.mqecMsgArrived.setValue(mqecMsgArrived);
	}
	/**
	 * Gets the reference for attribute mqecWaitIntervalExpired.
	 * @return the mqecWaitIntervalExpired attribute reference
	 */
	public ElementaryRangeReference getMqecWaitIntervalExpiredReference() {
		return mqecWaitIntervalExpired.getReference();
	}

	/**
	 * Getter for mqecWaitIntervalExpired attribute.
	 * @return mqecWaitIntervalExpired attribute
	 */
	public int getMqecWaitIntervalExpired() {
		return mqecWaitIntervalExpired.getValue();
	}

	/**
	 * Setter for mqecWaitIntervalExpired attribute.
	 * @param mqecWaitIntervalExpired the new value of mqecWaitIntervalExpired
	 */
	public void setMqecWaitIntervalExpired(int mqecWaitIntervalExpired) {
		this.mqecWaitIntervalExpired.setValue(mqecWaitIntervalExpired);
	}
	/**
	 * Gets the reference for attribute mqecWaitCanceled.
	 * @return the mqecWaitCanceled attribute reference
	 */
	public ElementaryRangeReference getMqecWaitCanceledReference() {
		return mqecWaitCanceled.getReference();
	}

	/**
	 * Getter for mqecWaitCanceled attribute.
	 * @return mqecWaitCanceled attribute
	 */
	public int getMqecWaitCanceled() {
		return mqecWaitCanceled.getValue();
	}

	/**
	 * Setter for mqecWaitCanceled attribute.
	 * @param mqecWaitCanceled the new value of mqecWaitCanceled
	 */
	public void setMqecWaitCanceled(int mqecWaitCanceled) {
		this.mqecWaitCanceled.setValue(mqecWaitCanceled);
	}
	/**
	 * Gets the reference for attribute mqecQMgrQuiescing.
	 * @return the mqecQMgrQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqecQMgrQuiescingReference() {
		return mqecQMgrQuiescing.getReference();
	}

	/**
	 * Getter for mqecQMgrQuiescing attribute.
	 * @return mqecQMgrQuiescing attribute
	 */
	public int getMqecQMgrQuiescing() {
		return mqecQMgrQuiescing.getValue();
	}

	/**
	 * Setter for mqecQMgrQuiescing attribute.
	 * @param mqecQMgrQuiescing the new value of mqecQMgrQuiescing
	 */
	public void setMqecQMgrQuiescing(int mqecQMgrQuiescing) {
		this.mqecQMgrQuiescing.setValue(mqecQMgrQuiescing);
	}
	/**
	 * Gets the reference for attribute mqecConnectionQuiescing.
	 * @return the mqecConnectionQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqecConnectionQuiescingReference() {
		return mqecConnectionQuiescing.getReference();
	}

	/**
	 * Getter for mqecConnectionQuiescing attribute.
	 * @return mqecConnectionQuiescing attribute
	 */
	public int getMqecConnectionQuiescing() {
		return mqecConnectionQuiescing.getValue();
	}

	/**
	 * Setter for mqecConnectionQuiescing attribute.
	 * @param mqecConnectionQuiescing the new value of mqecConnectionQuiescing
	 */
	public void setMqecConnectionQuiescing(int mqecConnectionQuiescing) {
		this.mqecConnectionQuiescing.setValue(mqecConnectionQuiescing);
	}
	/**
	 * Gets the reference for attribute mqmoMatchMsgId.
	 * @return the mqmoMatchMsgId attribute reference
	 */
	public ElementaryRangeReference getMqmoMatchMsgIdReference() {
		return mqmoMatchMsgId.getReference();
	}

	/**
	 * Getter for mqmoMatchMsgId attribute.
	 * @return mqmoMatchMsgId attribute
	 */
	public int getMqmoMatchMsgId() {
		return mqmoMatchMsgId.getValue();
	}

	/**
	 * Setter for mqmoMatchMsgId attribute.
	 * @param mqmoMatchMsgId the new value of mqmoMatchMsgId
	 */
	public void setMqmoMatchMsgId(int mqmoMatchMsgId) {
		this.mqmoMatchMsgId.setValue(mqmoMatchMsgId);
	}
	/**
	 * Gets the reference for attribute mqmoMatchCorrelId.
	 * @return the mqmoMatchCorrelId attribute reference
	 */
	public ElementaryRangeReference getMqmoMatchCorrelIdReference() {
		return mqmoMatchCorrelId.getReference();
	}

	/**
	 * Getter for mqmoMatchCorrelId attribute.
	 * @return mqmoMatchCorrelId attribute
	 */
	public int getMqmoMatchCorrelId() {
		return mqmoMatchCorrelId.getValue();
	}

	/**
	 * Setter for mqmoMatchCorrelId attribute.
	 * @param mqmoMatchCorrelId the new value of mqmoMatchCorrelId
	 */
	public void setMqmoMatchCorrelId(int mqmoMatchCorrelId) {
		this.mqmoMatchCorrelId.setValue(mqmoMatchCorrelId);
	}
	/**
	 * Gets the reference for attribute mqmoMatchGroupId.
	 * @return the mqmoMatchGroupId attribute reference
	 */
	public ElementaryRangeReference getMqmoMatchGroupIdReference() {
		return mqmoMatchGroupId.getReference();
	}

	/**
	 * Getter for mqmoMatchGroupId attribute.
	 * @return mqmoMatchGroupId attribute
	 */
	public int getMqmoMatchGroupId() {
		return mqmoMatchGroupId.getValue();
	}

	/**
	 * Setter for mqmoMatchGroupId attribute.
	 * @param mqmoMatchGroupId the new value of mqmoMatchGroupId
	 */
	public void setMqmoMatchGroupId(int mqmoMatchGroupId) {
		this.mqmoMatchGroupId.setValue(mqmoMatchGroupId);
	}
	/**
	 * Gets the reference for attribute mqmoMatchMsgSeqNumber.
	 * @return the mqmoMatchMsgSeqNumber attribute reference
	 */
	public ElementaryRangeReference getMqmoMatchMsgSeqNumberReference() {
		return mqmoMatchMsgSeqNumber.getReference();
	}

	/**
	 * Getter for mqmoMatchMsgSeqNumber attribute.
	 * @return mqmoMatchMsgSeqNumber attribute
	 */
	public int getMqmoMatchMsgSeqNumber() {
		return mqmoMatchMsgSeqNumber.getValue();
	}

	/**
	 * Setter for mqmoMatchMsgSeqNumber attribute.
	 * @param mqmoMatchMsgSeqNumber the new value of mqmoMatchMsgSeqNumber
	 */
	public void setMqmoMatchMsgSeqNumber(int mqmoMatchMsgSeqNumber) {
		this.mqmoMatchMsgSeqNumber.setValue(mqmoMatchMsgSeqNumber);
	}
	/**
	 * Gets the reference for attribute mqmoMatchOffset.
	 * @return the mqmoMatchOffset attribute reference
	 */
	public ElementaryRangeReference getMqmoMatchOffsetReference() {
		return mqmoMatchOffset.getReference();
	}

	/**
	 * Getter for mqmoMatchOffset attribute.
	 * @return mqmoMatchOffset attribute
	 */
	public int getMqmoMatchOffset() {
		return mqmoMatchOffset.getValue();
	}

	/**
	 * Setter for mqmoMatchOffset attribute.
	 * @param mqmoMatchOffset the new value of mqmoMatchOffset
	 */
	public void setMqmoMatchOffset(int mqmoMatchOffset) {
		this.mqmoMatchOffset.setValue(mqmoMatchOffset);
	}
	/**
	 * Gets the reference for attribute mqmoMatchMsgToken.
	 * @return the mqmoMatchMsgToken attribute reference
	 */
	public ElementaryRangeReference getMqmoMatchMsgTokenReference() {
		return mqmoMatchMsgToken.getReference();
	}

	/**
	 * Getter for mqmoMatchMsgToken attribute.
	 * @return mqmoMatchMsgToken attribute
	 */
	public int getMqmoMatchMsgToken() {
		return mqmoMatchMsgToken.getValue();
	}

	/**
	 * Setter for mqmoMatchMsgToken attribute.
	 * @param mqmoMatchMsgToken the new value of mqmoMatchMsgToken
	 */
	public void setMqmoMatchMsgToken(int mqmoMatchMsgToken) {
		this.mqmoMatchMsgToken.setValue(mqmoMatchMsgToken);
	}
	/**
	 * Gets the reference for attribute mqmoNone.
	 * @return the mqmoNone attribute reference
	 */
	public ElementaryRangeReference getMqmoNoneReference() {
		return mqmoNone.getReference();
	}

	/**
	 * Getter for mqmoNone attribute.
	 * @return mqmoNone attribute
	 */
	public int getMqmoNone() {
		return mqmoNone.getValue();
	}

	/**
	 * Setter for mqmoNone attribute.
	 * @param mqmoNone the new value of mqmoNone
	 */
	public void setMqmoNone(int mqmoNone) {
		this.mqmoNone.setValue(mqmoNone);
	}
	/**
	 * Gets the reference for attribute mqgsNotInGroup.
	 * @return the mqgsNotInGroup attribute reference
	 */
	public ElementaryRangeReference getMqgsNotInGroupReference() {
		return mqgsNotInGroup.getReference();
	}

	/**
	 * Getter for mqgsNotInGroup attribute.
	 * @return mqgsNotInGroup attribute
	 */
	public String getMqgsNotInGroup() {
		return mqgsNotInGroup.getValue();
	}

	/**
	 * Setter for mqgsNotInGroup attribute.
	 * @param mqgsNotInGroup the new value of mqgsNotInGroup
	 */
	public void setMqgsNotInGroup(String mqgsNotInGroup) {
		this.mqgsNotInGroup.setValue(mqgsNotInGroup);
	}
	/**
	 * Gets the reference for attribute mqgsMsgInGroup.
	 * @return the mqgsMsgInGroup attribute reference
	 */
	public ElementaryRangeReference getMqgsMsgInGroupReference() {
		return mqgsMsgInGroup.getReference();
	}

	/**
	 * Getter for mqgsMsgInGroup attribute.
	 * @return mqgsMsgInGroup attribute
	 */
	public String getMqgsMsgInGroup() {
		return mqgsMsgInGroup.getValue();
	}

	/**
	 * Setter for mqgsMsgInGroup attribute.
	 * @param mqgsMsgInGroup the new value of mqgsMsgInGroup
	 */
	public void setMqgsMsgInGroup(String mqgsMsgInGroup) {
		this.mqgsMsgInGroup.setValue(mqgsMsgInGroup);
	}
	/**
	 * Gets the reference for attribute mqgsLastMsgInGroup.
	 * @return the mqgsLastMsgInGroup attribute reference
	 */
	public ElementaryRangeReference getMqgsLastMsgInGroupReference() {
		return mqgsLastMsgInGroup.getReference();
	}

	/**
	 * Getter for mqgsLastMsgInGroup attribute.
	 * @return mqgsLastMsgInGroup attribute
	 */
	public String getMqgsLastMsgInGroup() {
		return mqgsLastMsgInGroup.getValue();
	}

	/**
	 * Setter for mqgsLastMsgInGroup attribute.
	 * @param mqgsLastMsgInGroup the new value of mqgsLastMsgInGroup
	 */
	public void setMqgsLastMsgInGroup(String mqgsLastMsgInGroup) {
		this.mqgsLastMsgInGroup.setValue(mqgsLastMsgInGroup);
	}
	/**
	 * Gets the reference for attribute mqssNotASegment.
	 * @return the mqssNotASegment attribute reference
	 */
	public ElementaryRangeReference getMqssNotASegmentReference() {
		return mqssNotASegment.getReference();
	}

	/**
	 * Getter for mqssNotASegment attribute.
	 * @return mqssNotASegment attribute
	 */
	public String getMqssNotASegment() {
		return mqssNotASegment.getValue();
	}

	/**
	 * Setter for mqssNotASegment attribute.
	 * @param mqssNotASegment the new value of mqssNotASegment
	 */
	public void setMqssNotASegment(String mqssNotASegment) {
		this.mqssNotASegment.setValue(mqssNotASegment);
	}
	/**
	 * Gets the reference for attribute mqssSegment.
	 * @return the mqssSegment attribute reference
	 */
	public ElementaryRangeReference getMqssSegmentReference() {
		return mqssSegment.getReference();
	}

	/**
	 * Getter for mqssSegment attribute.
	 * @return mqssSegment attribute
	 */
	public String getMqssSegment() {
		return mqssSegment.getValue();
	}

	/**
	 * Setter for mqssSegment attribute.
	 * @param mqssSegment the new value of mqssSegment
	 */
	public void setMqssSegment(String mqssSegment) {
		this.mqssSegment.setValue(mqssSegment);
	}
	/**
	 * Gets the reference for attribute mqssLastSegment.
	 * @return the mqssLastSegment attribute reference
	 */
	public ElementaryRangeReference getMqssLastSegmentReference() {
		return mqssLastSegment.getReference();
	}

	/**
	 * Getter for mqssLastSegment attribute.
	 * @return mqssLastSegment attribute
	 */
	public String getMqssLastSegment() {
		return mqssLastSegment.getValue();
	}

	/**
	 * Setter for mqssLastSegment attribute.
	 * @param mqssLastSegment the new value of mqssLastSegment
	 */
	public void setMqssLastSegment(String mqssLastSegment) {
		this.mqssLastSegment.setValue(mqssLastSegment);
	}
	/**
	 * Gets the reference for attribute mqsegInhibited.
	 * @return the mqsegInhibited attribute reference
	 */
	public ElementaryRangeReference getMqsegInhibitedReference() {
		return mqsegInhibited.getReference();
	}

	/**
	 * Getter for mqsegInhibited attribute.
	 * @return mqsegInhibited attribute
	 */
	public String getMqsegInhibited() {
		return mqsegInhibited.getValue();
	}

	/**
	 * Setter for mqsegInhibited attribute.
	 * @param mqsegInhibited the new value of mqsegInhibited
	 */
	public void setMqsegInhibited(String mqsegInhibited) {
		this.mqsegInhibited.setValue(mqsegInhibited);
	}
	/**
	 * Gets the reference for attribute mqsegAllowed.
	 * @return the mqsegAllowed attribute reference
	 */
	public ElementaryRangeReference getMqsegAllowedReference() {
		return mqsegAllowed.getReference();
	}

	/**
	 * Getter for mqsegAllowed attribute.
	 * @return mqsegAllowed attribute
	 */
	public String getMqsegAllowed() {
		return mqsegAllowed.getValue();
	}

	/**
	 * Setter for mqsegAllowed attribute.
	 * @param mqsegAllowed the new value of mqsegAllowed
	 */
	public void setMqsegAllowed(String mqsegAllowed) {
		this.mqsegAllowed.setValue(mqsegAllowed);
	}
	/**
	 * Gets the reference for attribute mqmtokNone.
	 * @return the mqmtokNone attribute reference
	 */
	public ElementaryRangeReference getMqmtokNoneReference() {
		return mqmtokNone.getReference();
	}

	/**
	 * Getter for mqmtokNone attribute.
	 * @return mqmtokNone attribute
	 */
	public String getMqmtokNone() {
		return mqmtokNone.getValue();
	}

	/**
	 * Setter for mqmtokNone attribute.
	 * @param mqmtokNone the new value of mqmtokNone
	 */
	public void setMqmtokNone(String mqmtokNone) {
		this.mqmtokNone.setValue(mqmtokNone);
	}
	/**
	 * Gets the reference for attribute mqrlUndefined.
	 * @return the mqrlUndefined attribute reference
	 */
	public ElementaryRangeReference getMqrlUndefinedReference() {
		return mqrlUndefined.getReference();
	}

	/**
	 * Getter for mqrlUndefined attribute.
	 * @return mqrlUndefined attribute
	 */
	public int getMqrlUndefined() {
		return mqrlUndefined.getValue();
	}

	/**
	 * Setter for mqrlUndefined attribute.
	 * @param mqrlUndefined the new value of mqrlUndefined
	 */
	public void setMqrlUndefined(int mqrlUndefined) {
		this.mqrlUndefined.setValue(mqrlUndefined);
	}
}
