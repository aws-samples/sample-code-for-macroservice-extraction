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
 * Data simplifier entity CmqvMqod.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqodStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQOD Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqodVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqodVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqodVersion3' field, <br>
 * </p>
 * 
 * <p>About 'mqodVersion4' field, <br>
 * </p>
 * 
 * <p>About 'mqodCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqodLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqodLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqodLength3' field, <br>
 * </p>
 * 
 * <p>About 'mqodLength4' field, <br>
 * </p>
 * 
 * <p>About 'mqodCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqomNo' field, <br>
 *  * Obsolete DB2 Messages options on Inquire Group<br></p>
 * 
 * <p>About 'mqomYes' field, <br>
 * </p>
 * 
 * <p>About 'mqotNone' field, <br>
 *  * Object Types<br></p>
 * 
 * <p>About 'mqotQ' field, <br>
 * </p>
 * 
 * <p>About 'mqotNamelist' field, <br>
 * </p>
 * 
 * <p>About 'mqotProcess' field, <br>
 * </p>
 * 
 * <p>About 'mqotStorageClass' field, <br>
 * </p>
 * 
 * <p>About 'mqotQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqotChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotAuthInfo' field, <br>
 * </p>
 * 
 * <p>About 'mqotTopic' field, <br>
 * </p>
 * 
 * <p>About 'mqotCommInfo' field, <br>
 * </p>
 * 
 * <p>About 'mqotCfStruc' field, <br>
 * </p>
 * 
 * <p>About 'mqotListener' field, <br>
 * </p>
 * 
 * <p>About 'mqotService' field, <br>
 * </p>
 * 
 * <p>About 'mqotReserved1' field, <br>
 * </p>
 * 
 * <p>About 'mqotAll' field, <br>
 *  * Extended Object Types<br></p>
 * 
 * <p>About 'mqotAliasQ' field, <br>
 * </p>
 * 
 * <p>About 'mqotModelQ' field, <br>
 * </p>
 * 
 * <p>About 'mqotLocalQ' field, <br>
 * </p>
 * 
 * <p>About 'mqotRemoteQ' field, <br>
 * </p>
 * 
 * <p>About 'mqotSenderChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotServerChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotRequesterChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotReceiverChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotCurrentChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotSavedChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotSvrconnChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotClntconnChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotShortChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotChlauth' field, <br>
 * </p>
 * 
 * <p>About 'mqotRemoteQMgrName' field, <br>
 * </p>
 * 
 * <p>About 'mqotProtPolicy' field, <br>
 * </p>
 * 
 * <p>About 'mqotTtChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotAmqpChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqotAuthRec' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqod extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQOD Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqodStrucId = new Elementary(root,new AlphanumericType(4),"OD  ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqodVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqodVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqodVersion3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqodVersion4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqodCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqodLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("168"));
	private final Elementary mqodLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("200"));
	private final Elementary mqodLength3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("336"));
	private final Elementary mqodLength4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("400"));
	private final Elementary mqodCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("400"));
	
	/**
	 * * Obsolete DB2 Messages options on Inquire Group
	 */
	private final Elementary mqomNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqomYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Object Types
	 */
	private final Elementary mqotNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqotQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqotNamelist = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqotProcess = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqotStorageClass = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqotQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqotChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqotAuthInfo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	private final Elementary mqotTopic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqotCommInfo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("9"));
	private final Elementary mqotCfStruc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("10"));
	private final Elementary mqotListener = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("11"));
	private final Elementary mqotService = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqotReserved1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("999"));
	
	/**
	 * * Extended Object Types
	 */
	private final Elementary mqotAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1001"));
	private final Elementary mqotAliasQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1002"));
	private final Elementary mqotModelQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1003"));
	private final Elementary mqotLocalQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1004"));
	private final Elementary mqotRemoteQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1005"));
	private final Elementary mqotSenderChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1007"));
	private final Elementary mqotServerChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1008"));
	private final Elementary mqotRequesterChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1009"));
	private final Elementary mqotReceiverChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1010"));
	private final Elementary mqotCurrentChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1011"));
	private final Elementary mqotSavedChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1012"));
	private final Elementary mqotSvrconnChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1013"));
	private final Elementary mqotClntconnChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1014"));
	private final Elementary mqotShortChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1015"));
	private final Elementary mqotChlauth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1016"));
	private final Elementary mqotRemoteQMgrName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1017"));
	private final Elementary mqotProtPolicy = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1019"));
	private final Elementary mqotTtChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1020"));
	private final Elementary mqotAmqpChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1021"));
	private final Elementary mqotAuthRec = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1022"));
	
	/**
	 * Instantiate a new CmqvMqod with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqod(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqod bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqod(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqodStrucId.
	 * @return the mqodStrucId attribute reference
	 */
	public ElementaryRangeReference getMqodStrucIdReference() {
		return mqodStrucId.getReference();
	}

	/**
	 * Getter for mqodStrucId attribute.
	 * @return mqodStrucId attribute
	 */
	public String getMqodStrucId() {
		return mqodStrucId.getValue();
	}

	/**
	 * Setter for mqodStrucId attribute.
	 * @param mqodStrucId the new value of mqodStrucId
	 */
	public void setMqodStrucId(String mqodStrucId) {
		this.mqodStrucId.setValue(mqodStrucId);
	}
	/**
	 * Gets the reference for attribute mqodVersion1.
	 * @return the mqodVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqodVersion1Reference() {
		return mqodVersion1.getReference();
	}

	/**
	 * Getter for mqodVersion1 attribute.
	 * @return mqodVersion1 attribute
	 */
	public int getMqodVersion1() {
		return mqodVersion1.getValue();
	}

	/**
	 * Setter for mqodVersion1 attribute.
	 * @param mqodVersion1 the new value of mqodVersion1
	 */
	public void setMqodVersion1(int mqodVersion1) {
		this.mqodVersion1.setValue(mqodVersion1);
	}
	/**
	 * Gets the reference for attribute mqodVersion2.
	 * @return the mqodVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqodVersion2Reference() {
		return mqodVersion2.getReference();
	}

	/**
	 * Getter for mqodVersion2 attribute.
	 * @return mqodVersion2 attribute
	 */
	public int getMqodVersion2() {
		return mqodVersion2.getValue();
	}

	/**
	 * Setter for mqodVersion2 attribute.
	 * @param mqodVersion2 the new value of mqodVersion2
	 */
	public void setMqodVersion2(int mqodVersion2) {
		this.mqodVersion2.setValue(mqodVersion2);
	}
	/**
	 * Gets the reference for attribute mqodVersion3.
	 * @return the mqodVersion3 attribute reference
	 */
	public ElementaryRangeReference getMqodVersion3Reference() {
		return mqodVersion3.getReference();
	}

	/**
	 * Getter for mqodVersion3 attribute.
	 * @return mqodVersion3 attribute
	 */
	public int getMqodVersion3() {
		return mqodVersion3.getValue();
	}

	/**
	 * Setter for mqodVersion3 attribute.
	 * @param mqodVersion3 the new value of mqodVersion3
	 */
	public void setMqodVersion3(int mqodVersion3) {
		this.mqodVersion3.setValue(mqodVersion3);
	}
	/**
	 * Gets the reference for attribute mqodVersion4.
	 * @return the mqodVersion4 attribute reference
	 */
	public ElementaryRangeReference getMqodVersion4Reference() {
		return mqodVersion4.getReference();
	}

	/**
	 * Getter for mqodVersion4 attribute.
	 * @return mqodVersion4 attribute
	 */
	public int getMqodVersion4() {
		return mqodVersion4.getValue();
	}

	/**
	 * Setter for mqodVersion4 attribute.
	 * @param mqodVersion4 the new value of mqodVersion4
	 */
	public void setMqodVersion4(int mqodVersion4) {
		this.mqodVersion4.setValue(mqodVersion4);
	}
	/**
	 * Gets the reference for attribute mqodCurrentVersion.
	 * @return the mqodCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqodCurrentVersionReference() {
		return mqodCurrentVersion.getReference();
	}

	/**
	 * Getter for mqodCurrentVersion attribute.
	 * @return mqodCurrentVersion attribute
	 */
	public int getMqodCurrentVersion() {
		return mqodCurrentVersion.getValue();
	}

	/**
	 * Setter for mqodCurrentVersion attribute.
	 * @param mqodCurrentVersion the new value of mqodCurrentVersion
	 */
	public void setMqodCurrentVersion(int mqodCurrentVersion) {
		this.mqodCurrentVersion.setValue(mqodCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqodLength1.
	 * @return the mqodLength1 attribute reference
	 */
	public ElementaryRangeReference getMqodLength1Reference() {
		return mqodLength1.getReference();
	}

	/**
	 * Getter for mqodLength1 attribute.
	 * @return mqodLength1 attribute
	 */
	public int getMqodLength1() {
		return mqodLength1.getValue();
	}

	/**
	 * Setter for mqodLength1 attribute.
	 * @param mqodLength1 the new value of mqodLength1
	 */
	public void setMqodLength1(int mqodLength1) {
		this.mqodLength1.setValue(mqodLength1);
	}
	/**
	 * Gets the reference for attribute mqodLength2.
	 * @return the mqodLength2 attribute reference
	 */
	public ElementaryRangeReference getMqodLength2Reference() {
		return mqodLength2.getReference();
	}

	/**
	 * Getter for mqodLength2 attribute.
	 * @return mqodLength2 attribute
	 */
	public int getMqodLength2() {
		return mqodLength2.getValue();
	}

	/**
	 * Setter for mqodLength2 attribute.
	 * @param mqodLength2 the new value of mqodLength2
	 */
	public void setMqodLength2(int mqodLength2) {
		this.mqodLength2.setValue(mqodLength2);
	}
	/**
	 * Gets the reference for attribute mqodLength3.
	 * @return the mqodLength3 attribute reference
	 */
	public ElementaryRangeReference getMqodLength3Reference() {
		return mqodLength3.getReference();
	}

	/**
	 * Getter for mqodLength3 attribute.
	 * @return mqodLength3 attribute
	 */
	public int getMqodLength3() {
		return mqodLength3.getValue();
	}

	/**
	 * Setter for mqodLength3 attribute.
	 * @param mqodLength3 the new value of mqodLength3
	 */
	public void setMqodLength3(int mqodLength3) {
		this.mqodLength3.setValue(mqodLength3);
	}
	/**
	 * Gets the reference for attribute mqodLength4.
	 * @return the mqodLength4 attribute reference
	 */
	public ElementaryRangeReference getMqodLength4Reference() {
		return mqodLength4.getReference();
	}

	/**
	 * Getter for mqodLength4 attribute.
	 * @return mqodLength4 attribute
	 */
	public int getMqodLength4() {
		return mqodLength4.getValue();
	}

	/**
	 * Setter for mqodLength4 attribute.
	 * @param mqodLength4 the new value of mqodLength4
	 */
	public void setMqodLength4(int mqodLength4) {
		this.mqodLength4.setValue(mqodLength4);
	}
	/**
	 * Gets the reference for attribute mqodCurrentLength.
	 * @return the mqodCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqodCurrentLengthReference() {
		return mqodCurrentLength.getReference();
	}

	/**
	 * Getter for mqodCurrentLength attribute.
	 * @return mqodCurrentLength attribute
	 */
	public int getMqodCurrentLength() {
		return mqodCurrentLength.getValue();
	}

	/**
	 * Setter for mqodCurrentLength attribute.
	 * @param mqodCurrentLength the new value of mqodCurrentLength
	 */
	public void setMqodCurrentLength(int mqodCurrentLength) {
		this.mqodCurrentLength.setValue(mqodCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqomNo.
	 * @return the mqomNo attribute reference
	 */
	public ElementaryRangeReference getMqomNoReference() {
		return mqomNo.getReference();
	}

	/**
	 * Getter for mqomNo attribute.
	 * @return mqomNo attribute
	 */
	public int getMqomNo() {
		return mqomNo.getValue();
	}

	/**
	 * Setter for mqomNo attribute.
	 * @param mqomNo the new value of mqomNo
	 */
	public void setMqomNo(int mqomNo) {
		this.mqomNo.setValue(mqomNo);
	}
	/**
	 * Gets the reference for attribute mqomYes.
	 * @return the mqomYes attribute reference
	 */
	public ElementaryRangeReference getMqomYesReference() {
		return mqomYes.getReference();
	}

	/**
	 * Getter for mqomYes attribute.
	 * @return mqomYes attribute
	 */
	public int getMqomYes() {
		return mqomYes.getValue();
	}

	/**
	 * Setter for mqomYes attribute.
	 * @param mqomYes the new value of mqomYes
	 */
	public void setMqomYes(int mqomYes) {
		this.mqomYes.setValue(mqomYes);
	}
	/**
	 * Gets the reference for attribute mqotNone.
	 * @return the mqotNone attribute reference
	 */
	public ElementaryRangeReference getMqotNoneReference() {
		return mqotNone.getReference();
	}

	/**
	 * Getter for mqotNone attribute.
	 * @return mqotNone attribute
	 */
	public int getMqotNone() {
		return mqotNone.getValue();
	}

	/**
	 * Setter for mqotNone attribute.
	 * @param mqotNone the new value of mqotNone
	 */
	public void setMqotNone(int mqotNone) {
		this.mqotNone.setValue(mqotNone);
	}
	/**
	 * Gets the reference for attribute mqotQ.
	 * @return the mqotQ attribute reference
	 */
	public ElementaryRangeReference getMqotQReference() {
		return mqotQ.getReference();
	}

	/**
	 * Getter for mqotQ attribute.
	 * @return mqotQ attribute
	 */
	public int getMqotQ() {
		return mqotQ.getValue();
	}

	/**
	 * Setter for mqotQ attribute.
	 * @param mqotQ the new value of mqotQ
	 */
	public void setMqotQ(int mqotQ) {
		this.mqotQ.setValue(mqotQ);
	}
	/**
	 * Gets the reference for attribute mqotNamelist.
	 * @return the mqotNamelist attribute reference
	 */
	public ElementaryRangeReference getMqotNamelistReference() {
		return mqotNamelist.getReference();
	}

	/**
	 * Getter for mqotNamelist attribute.
	 * @return mqotNamelist attribute
	 */
	public int getMqotNamelist() {
		return mqotNamelist.getValue();
	}

	/**
	 * Setter for mqotNamelist attribute.
	 * @param mqotNamelist the new value of mqotNamelist
	 */
	public void setMqotNamelist(int mqotNamelist) {
		this.mqotNamelist.setValue(mqotNamelist);
	}
	/**
	 * Gets the reference for attribute mqotProcess.
	 * @return the mqotProcess attribute reference
	 */
	public ElementaryRangeReference getMqotProcessReference() {
		return mqotProcess.getReference();
	}

	/**
	 * Getter for mqotProcess attribute.
	 * @return mqotProcess attribute
	 */
	public int getMqotProcess() {
		return mqotProcess.getValue();
	}

	/**
	 * Setter for mqotProcess attribute.
	 * @param mqotProcess the new value of mqotProcess
	 */
	public void setMqotProcess(int mqotProcess) {
		this.mqotProcess.setValue(mqotProcess);
	}
	/**
	 * Gets the reference for attribute mqotStorageClass.
	 * @return the mqotStorageClass attribute reference
	 */
	public ElementaryRangeReference getMqotStorageClassReference() {
		return mqotStorageClass.getReference();
	}

	/**
	 * Getter for mqotStorageClass attribute.
	 * @return mqotStorageClass attribute
	 */
	public int getMqotStorageClass() {
		return mqotStorageClass.getValue();
	}

	/**
	 * Setter for mqotStorageClass attribute.
	 * @param mqotStorageClass the new value of mqotStorageClass
	 */
	public void setMqotStorageClass(int mqotStorageClass) {
		this.mqotStorageClass.setValue(mqotStorageClass);
	}
	/**
	 * Gets the reference for attribute mqotQMgr.
	 * @return the mqotQMgr attribute reference
	 */
	public ElementaryRangeReference getMqotQMgrReference() {
		return mqotQMgr.getReference();
	}

	/**
	 * Getter for mqotQMgr attribute.
	 * @return mqotQMgr attribute
	 */
	public int getMqotQMgr() {
		return mqotQMgr.getValue();
	}

	/**
	 * Setter for mqotQMgr attribute.
	 * @param mqotQMgr the new value of mqotQMgr
	 */
	public void setMqotQMgr(int mqotQMgr) {
		this.mqotQMgr.setValue(mqotQMgr);
	}
	/**
	 * Gets the reference for attribute mqotChannel.
	 * @return the mqotChannel attribute reference
	 */
	public ElementaryRangeReference getMqotChannelReference() {
		return mqotChannel.getReference();
	}

	/**
	 * Getter for mqotChannel attribute.
	 * @return mqotChannel attribute
	 */
	public int getMqotChannel() {
		return mqotChannel.getValue();
	}

	/**
	 * Setter for mqotChannel attribute.
	 * @param mqotChannel the new value of mqotChannel
	 */
	public void setMqotChannel(int mqotChannel) {
		this.mqotChannel.setValue(mqotChannel);
	}
	/**
	 * Gets the reference for attribute mqotAuthInfo.
	 * @return the mqotAuthInfo attribute reference
	 */
	public ElementaryRangeReference getMqotAuthInfoReference() {
		return mqotAuthInfo.getReference();
	}

	/**
	 * Getter for mqotAuthInfo attribute.
	 * @return mqotAuthInfo attribute
	 */
	public int getMqotAuthInfo() {
		return mqotAuthInfo.getValue();
	}

	/**
	 * Setter for mqotAuthInfo attribute.
	 * @param mqotAuthInfo the new value of mqotAuthInfo
	 */
	public void setMqotAuthInfo(int mqotAuthInfo) {
		this.mqotAuthInfo.setValue(mqotAuthInfo);
	}
	/**
	 * Gets the reference for attribute mqotTopic.
	 * @return the mqotTopic attribute reference
	 */
	public ElementaryRangeReference getMqotTopicReference() {
		return mqotTopic.getReference();
	}

	/**
	 * Getter for mqotTopic attribute.
	 * @return mqotTopic attribute
	 */
	public int getMqotTopic() {
		return mqotTopic.getValue();
	}

	/**
	 * Setter for mqotTopic attribute.
	 * @param mqotTopic the new value of mqotTopic
	 */
	public void setMqotTopic(int mqotTopic) {
		this.mqotTopic.setValue(mqotTopic);
	}
	/**
	 * Gets the reference for attribute mqotCommInfo.
	 * @return the mqotCommInfo attribute reference
	 */
	public ElementaryRangeReference getMqotCommInfoReference() {
		return mqotCommInfo.getReference();
	}

	/**
	 * Getter for mqotCommInfo attribute.
	 * @return mqotCommInfo attribute
	 */
	public int getMqotCommInfo() {
		return mqotCommInfo.getValue();
	}

	/**
	 * Setter for mqotCommInfo attribute.
	 * @param mqotCommInfo the new value of mqotCommInfo
	 */
	public void setMqotCommInfo(int mqotCommInfo) {
		this.mqotCommInfo.setValue(mqotCommInfo);
	}
	/**
	 * Gets the reference for attribute mqotCfStruc.
	 * @return the mqotCfStruc attribute reference
	 */
	public ElementaryRangeReference getMqotCfStrucReference() {
		return mqotCfStruc.getReference();
	}

	/**
	 * Getter for mqotCfStruc attribute.
	 * @return mqotCfStruc attribute
	 */
	public int getMqotCfStruc() {
		return mqotCfStruc.getValue();
	}

	/**
	 * Setter for mqotCfStruc attribute.
	 * @param mqotCfStruc the new value of mqotCfStruc
	 */
	public void setMqotCfStruc(int mqotCfStruc) {
		this.mqotCfStruc.setValue(mqotCfStruc);
	}
	/**
	 * Gets the reference for attribute mqotListener.
	 * @return the mqotListener attribute reference
	 */
	public ElementaryRangeReference getMqotListenerReference() {
		return mqotListener.getReference();
	}

	/**
	 * Getter for mqotListener attribute.
	 * @return mqotListener attribute
	 */
	public int getMqotListener() {
		return mqotListener.getValue();
	}

	/**
	 * Setter for mqotListener attribute.
	 * @param mqotListener the new value of mqotListener
	 */
	public void setMqotListener(int mqotListener) {
		this.mqotListener.setValue(mqotListener);
	}
	/**
	 * Gets the reference for attribute mqotService.
	 * @return the mqotService attribute reference
	 */
	public ElementaryRangeReference getMqotServiceReference() {
		return mqotService.getReference();
	}

	/**
	 * Getter for mqotService attribute.
	 * @return mqotService attribute
	 */
	public int getMqotService() {
		return mqotService.getValue();
	}

	/**
	 * Setter for mqotService attribute.
	 * @param mqotService the new value of mqotService
	 */
	public void setMqotService(int mqotService) {
		this.mqotService.setValue(mqotService);
	}
	/**
	 * Gets the reference for attribute mqotReserved1.
	 * @return the mqotReserved1 attribute reference
	 */
	public ElementaryRangeReference getMqotReserved1Reference() {
		return mqotReserved1.getReference();
	}

	/**
	 * Getter for mqotReserved1 attribute.
	 * @return mqotReserved1 attribute
	 */
	public int getMqotReserved1() {
		return mqotReserved1.getValue();
	}

	/**
	 * Setter for mqotReserved1 attribute.
	 * @param mqotReserved1 the new value of mqotReserved1
	 */
	public void setMqotReserved1(int mqotReserved1) {
		this.mqotReserved1.setValue(mqotReserved1);
	}
	/**
	 * Gets the reference for attribute mqotAll.
	 * @return the mqotAll attribute reference
	 */
	public ElementaryRangeReference getMqotAllReference() {
		return mqotAll.getReference();
	}

	/**
	 * Getter for mqotAll attribute.
	 * @return mqotAll attribute
	 */
	public int getMqotAll() {
		return mqotAll.getValue();
	}

	/**
	 * Setter for mqotAll attribute.
	 * @param mqotAll the new value of mqotAll
	 */
	public void setMqotAll(int mqotAll) {
		this.mqotAll.setValue(mqotAll);
	}
	/**
	 * Gets the reference for attribute mqotAliasQ.
	 * @return the mqotAliasQ attribute reference
	 */
	public ElementaryRangeReference getMqotAliasQReference() {
		return mqotAliasQ.getReference();
	}

	/**
	 * Getter for mqotAliasQ attribute.
	 * @return mqotAliasQ attribute
	 */
	public int getMqotAliasQ() {
		return mqotAliasQ.getValue();
	}

	/**
	 * Setter for mqotAliasQ attribute.
	 * @param mqotAliasQ the new value of mqotAliasQ
	 */
	public void setMqotAliasQ(int mqotAliasQ) {
		this.mqotAliasQ.setValue(mqotAliasQ);
	}
	/**
	 * Gets the reference for attribute mqotModelQ.
	 * @return the mqotModelQ attribute reference
	 */
	public ElementaryRangeReference getMqotModelQReference() {
		return mqotModelQ.getReference();
	}

	/**
	 * Getter for mqotModelQ attribute.
	 * @return mqotModelQ attribute
	 */
	public int getMqotModelQ() {
		return mqotModelQ.getValue();
	}

	/**
	 * Setter for mqotModelQ attribute.
	 * @param mqotModelQ the new value of mqotModelQ
	 */
	public void setMqotModelQ(int mqotModelQ) {
		this.mqotModelQ.setValue(mqotModelQ);
	}
	/**
	 * Gets the reference for attribute mqotLocalQ.
	 * @return the mqotLocalQ attribute reference
	 */
	public ElementaryRangeReference getMqotLocalQReference() {
		return mqotLocalQ.getReference();
	}

	/**
	 * Getter for mqotLocalQ attribute.
	 * @return mqotLocalQ attribute
	 */
	public int getMqotLocalQ() {
		return mqotLocalQ.getValue();
	}

	/**
	 * Setter for mqotLocalQ attribute.
	 * @param mqotLocalQ the new value of mqotLocalQ
	 */
	public void setMqotLocalQ(int mqotLocalQ) {
		this.mqotLocalQ.setValue(mqotLocalQ);
	}
	/**
	 * Gets the reference for attribute mqotRemoteQ.
	 * @return the mqotRemoteQ attribute reference
	 */
	public ElementaryRangeReference getMqotRemoteQReference() {
		return mqotRemoteQ.getReference();
	}

	/**
	 * Getter for mqotRemoteQ attribute.
	 * @return mqotRemoteQ attribute
	 */
	public int getMqotRemoteQ() {
		return mqotRemoteQ.getValue();
	}

	/**
	 * Setter for mqotRemoteQ attribute.
	 * @param mqotRemoteQ the new value of mqotRemoteQ
	 */
	public void setMqotRemoteQ(int mqotRemoteQ) {
		this.mqotRemoteQ.setValue(mqotRemoteQ);
	}
	/**
	 * Gets the reference for attribute mqotSenderChannel.
	 * @return the mqotSenderChannel attribute reference
	 */
	public ElementaryRangeReference getMqotSenderChannelReference() {
		return mqotSenderChannel.getReference();
	}

	/**
	 * Getter for mqotSenderChannel attribute.
	 * @return mqotSenderChannel attribute
	 */
	public int getMqotSenderChannel() {
		return mqotSenderChannel.getValue();
	}

	/**
	 * Setter for mqotSenderChannel attribute.
	 * @param mqotSenderChannel the new value of mqotSenderChannel
	 */
	public void setMqotSenderChannel(int mqotSenderChannel) {
		this.mqotSenderChannel.setValue(mqotSenderChannel);
	}
	/**
	 * Gets the reference for attribute mqotServerChannel.
	 * @return the mqotServerChannel attribute reference
	 */
	public ElementaryRangeReference getMqotServerChannelReference() {
		return mqotServerChannel.getReference();
	}

	/**
	 * Getter for mqotServerChannel attribute.
	 * @return mqotServerChannel attribute
	 */
	public int getMqotServerChannel() {
		return mqotServerChannel.getValue();
	}

	/**
	 * Setter for mqotServerChannel attribute.
	 * @param mqotServerChannel the new value of mqotServerChannel
	 */
	public void setMqotServerChannel(int mqotServerChannel) {
		this.mqotServerChannel.setValue(mqotServerChannel);
	}
	/**
	 * Gets the reference for attribute mqotRequesterChannel.
	 * @return the mqotRequesterChannel attribute reference
	 */
	public ElementaryRangeReference getMqotRequesterChannelReference() {
		return mqotRequesterChannel.getReference();
	}

	/**
	 * Getter for mqotRequesterChannel attribute.
	 * @return mqotRequesterChannel attribute
	 */
	public int getMqotRequesterChannel() {
		return mqotRequesterChannel.getValue();
	}

	/**
	 * Setter for mqotRequesterChannel attribute.
	 * @param mqotRequesterChannel the new value of mqotRequesterChannel
	 */
	public void setMqotRequesterChannel(int mqotRequesterChannel) {
		this.mqotRequesterChannel.setValue(mqotRequesterChannel);
	}
	/**
	 * Gets the reference for attribute mqotReceiverChannel.
	 * @return the mqotReceiverChannel attribute reference
	 */
	public ElementaryRangeReference getMqotReceiverChannelReference() {
		return mqotReceiverChannel.getReference();
	}

	/**
	 * Getter for mqotReceiverChannel attribute.
	 * @return mqotReceiverChannel attribute
	 */
	public int getMqotReceiverChannel() {
		return mqotReceiverChannel.getValue();
	}

	/**
	 * Setter for mqotReceiverChannel attribute.
	 * @param mqotReceiverChannel the new value of mqotReceiverChannel
	 */
	public void setMqotReceiverChannel(int mqotReceiverChannel) {
		this.mqotReceiverChannel.setValue(mqotReceiverChannel);
	}
	/**
	 * Gets the reference for attribute mqotCurrentChannel.
	 * @return the mqotCurrentChannel attribute reference
	 */
	public ElementaryRangeReference getMqotCurrentChannelReference() {
		return mqotCurrentChannel.getReference();
	}

	/**
	 * Getter for mqotCurrentChannel attribute.
	 * @return mqotCurrentChannel attribute
	 */
	public int getMqotCurrentChannel() {
		return mqotCurrentChannel.getValue();
	}

	/**
	 * Setter for mqotCurrentChannel attribute.
	 * @param mqotCurrentChannel the new value of mqotCurrentChannel
	 */
	public void setMqotCurrentChannel(int mqotCurrentChannel) {
		this.mqotCurrentChannel.setValue(mqotCurrentChannel);
	}
	/**
	 * Gets the reference for attribute mqotSavedChannel.
	 * @return the mqotSavedChannel attribute reference
	 */
	public ElementaryRangeReference getMqotSavedChannelReference() {
		return mqotSavedChannel.getReference();
	}

	/**
	 * Getter for mqotSavedChannel attribute.
	 * @return mqotSavedChannel attribute
	 */
	public int getMqotSavedChannel() {
		return mqotSavedChannel.getValue();
	}

	/**
	 * Setter for mqotSavedChannel attribute.
	 * @param mqotSavedChannel the new value of mqotSavedChannel
	 */
	public void setMqotSavedChannel(int mqotSavedChannel) {
		this.mqotSavedChannel.setValue(mqotSavedChannel);
	}
	/**
	 * Gets the reference for attribute mqotSvrconnChannel.
	 * @return the mqotSvrconnChannel attribute reference
	 */
	public ElementaryRangeReference getMqotSvrconnChannelReference() {
		return mqotSvrconnChannel.getReference();
	}

	/**
	 * Getter for mqotSvrconnChannel attribute.
	 * @return mqotSvrconnChannel attribute
	 */
	public int getMqotSvrconnChannel() {
		return mqotSvrconnChannel.getValue();
	}

	/**
	 * Setter for mqotSvrconnChannel attribute.
	 * @param mqotSvrconnChannel the new value of mqotSvrconnChannel
	 */
	public void setMqotSvrconnChannel(int mqotSvrconnChannel) {
		this.mqotSvrconnChannel.setValue(mqotSvrconnChannel);
	}
	/**
	 * Gets the reference for attribute mqotClntconnChannel.
	 * @return the mqotClntconnChannel attribute reference
	 */
	public ElementaryRangeReference getMqotClntconnChannelReference() {
		return mqotClntconnChannel.getReference();
	}

	/**
	 * Getter for mqotClntconnChannel attribute.
	 * @return mqotClntconnChannel attribute
	 */
	public int getMqotClntconnChannel() {
		return mqotClntconnChannel.getValue();
	}

	/**
	 * Setter for mqotClntconnChannel attribute.
	 * @param mqotClntconnChannel the new value of mqotClntconnChannel
	 */
	public void setMqotClntconnChannel(int mqotClntconnChannel) {
		this.mqotClntconnChannel.setValue(mqotClntconnChannel);
	}
	/**
	 * Gets the reference for attribute mqotShortChannel.
	 * @return the mqotShortChannel attribute reference
	 */
	public ElementaryRangeReference getMqotShortChannelReference() {
		return mqotShortChannel.getReference();
	}

	/**
	 * Getter for mqotShortChannel attribute.
	 * @return mqotShortChannel attribute
	 */
	public int getMqotShortChannel() {
		return mqotShortChannel.getValue();
	}

	/**
	 * Setter for mqotShortChannel attribute.
	 * @param mqotShortChannel the new value of mqotShortChannel
	 */
	public void setMqotShortChannel(int mqotShortChannel) {
		this.mqotShortChannel.setValue(mqotShortChannel);
	}
	/**
	 * Gets the reference for attribute mqotChlauth.
	 * @return the mqotChlauth attribute reference
	 */
	public ElementaryRangeReference getMqotChlauthReference() {
		return mqotChlauth.getReference();
	}

	/**
	 * Getter for mqotChlauth attribute.
	 * @return mqotChlauth attribute
	 */
	public int getMqotChlauth() {
		return mqotChlauth.getValue();
	}

	/**
	 * Setter for mqotChlauth attribute.
	 * @param mqotChlauth the new value of mqotChlauth
	 */
	public void setMqotChlauth(int mqotChlauth) {
		this.mqotChlauth.setValue(mqotChlauth);
	}
	/**
	 * Gets the reference for attribute mqotRemoteQMgrName.
	 * @return the mqotRemoteQMgrName attribute reference
	 */
	public ElementaryRangeReference getMqotRemoteQMgrNameReference() {
		return mqotRemoteQMgrName.getReference();
	}

	/**
	 * Getter for mqotRemoteQMgrName attribute.
	 * @return mqotRemoteQMgrName attribute
	 */
	public int getMqotRemoteQMgrName() {
		return mqotRemoteQMgrName.getValue();
	}

	/**
	 * Setter for mqotRemoteQMgrName attribute.
	 * @param mqotRemoteQMgrName the new value of mqotRemoteQMgrName
	 */
	public void setMqotRemoteQMgrName(int mqotRemoteQMgrName) {
		this.mqotRemoteQMgrName.setValue(mqotRemoteQMgrName);
	}
	/**
	 * Gets the reference for attribute mqotProtPolicy.
	 * @return the mqotProtPolicy attribute reference
	 */
	public ElementaryRangeReference getMqotProtPolicyReference() {
		return mqotProtPolicy.getReference();
	}

	/**
	 * Getter for mqotProtPolicy attribute.
	 * @return mqotProtPolicy attribute
	 */
	public int getMqotProtPolicy() {
		return mqotProtPolicy.getValue();
	}

	/**
	 * Setter for mqotProtPolicy attribute.
	 * @param mqotProtPolicy the new value of mqotProtPolicy
	 */
	public void setMqotProtPolicy(int mqotProtPolicy) {
		this.mqotProtPolicy.setValue(mqotProtPolicy);
	}
	/**
	 * Gets the reference for attribute mqotTtChannel.
	 * @return the mqotTtChannel attribute reference
	 */
	public ElementaryRangeReference getMqotTtChannelReference() {
		return mqotTtChannel.getReference();
	}

	/**
	 * Getter for mqotTtChannel attribute.
	 * @return mqotTtChannel attribute
	 */
	public int getMqotTtChannel() {
		return mqotTtChannel.getValue();
	}

	/**
	 * Setter for mqotTtChannel attribute.
	 * @param mqotTtChannel the new value of mqotTtChannel
	 */
	public void setMqotTtChannel(int mqotTtChannel) {
		this.mqotTtChannel.setValue(mqotTtChannel);
	}
	/**
	 * Gets the reference for attribute mqotAmqpChannel.
	 * @return the mqotAmqpChannel attribute reference
	 */
	public ElementaryRangeReference getMqotAmqpChannelReference() {
		return mqotAmqpChannel.getReference();
	}

	/**
	 * Getter for mqotAmqpChannel attribute.
	 * @return mqotAmqpChannel attribute
	 */
	public int getMqotAmqpChannel() {
		return mqotAmqpChannel.getValue();
	}

	/**
	 * Setter for mqotAmqpChannel attribute.
	 * @param mqotAmqpChannel the new value of mqotAmqpChannel
	 */
	public void setMqotAmqpChannel(int mqotAmqpChannel) {
		this.mqotAmqpChannel.setValue(mqotAmqpChannel);
	}
	/**
	 * Gets the reference for attribute mqotAuthRec.
	 * @return the mqotAuthRec attribute reference
	 */
	public ElementaryRangeReference getMqotAuthRecReference() {
		return mqotAuthRec.getReference();
	}

	/**
	 * Getter for mqotAuthRec attribute.
	 * @return mqotAuthRec attribute
	 */
	public int getMqotAuthRec() {
		return mqotAuthRec.getValue();
	}

	/**
	 * Setter for mqotAuthRec attribute.
	 * @param mqotAuthRec the new value of mqotAuthRec
	 */
	public void setMqotAuthRec(int mqotAuthRec) {
		this.mqotAuthRec.setValue(mqotAuthRec);
	}
}
