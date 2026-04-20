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
 * Data simplifier entity CmqvMqpmo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqpmoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQPMO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqpmoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqpmoVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoVersion3' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqpmoLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoLength3' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoSyncpoint' field, <br>
 *  * Put Message Options<br></p>
 * 
 * <p>About 'mqpmoNoSyncpoint' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoDefaultContext' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoNewMsgId' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoNewCorrelId' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoPassIdentityContext' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoPassAllContext' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoSetIdentityContext' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoSetAllContext' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoAlternateUserAuthority' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoFailIfQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoNoContext' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoLogicalOrder' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoAsyncResponse' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoSyncResponse' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoResolveLocalQ' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoWarnIfNoSubsMatched' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoRetain' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoMdForOutputOnly' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoScopeQmgr' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoSuppressReplyto' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoNotOwnSubs' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoResponseAsQDef' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoResponseAsTopicDef' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoNone' field, <br>
 * </p>
 * 
 * <p>About 'mqpmoPubOptionsMask' field, <br>
 *  * Put Message Options for publish mask<br></p>
 * 
 * <p>About 'mqpmrfMsgId' field, <br>
 *  * Put Message Record Fields<br></p>
 * 
 * <p>About 'mqpmrfCorrelId' field, <br>
 * </p>
 * 
 * <p>About 'mqpmrfGroupId' field, <br>
 * </p>
 * 
 * <p>About 'mqpmrfFeedback' field, <br>
 * </p>
 * 
 * <p>About 'mqpmrfAccountingToken' field, <br>
 * </p>
 * 
 * <p>About 'mqpmrfNone' field, <br>
 * </p>
 * 
 * <p>About 'mqactpNew' field, <br>
 *  * Action<br></p>
 * 
 * <p>About 'mqactpForward' field, <br>
 * </p>
 * 
 * <p>About 'mqactpReply' field, <br>
 * </p>
 * 
 * <p>About 'mqactpReport' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqpmo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQPMO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqpmoStrucId = new Elementary(root,new AlphanumericType(4),"PMO ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqpmoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqpmoVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqpmoVersion3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqpmoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqpmoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqpmoLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("152"));
	private final Elementary mqpmoLength3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("176"));
	private final Elementary mqpmoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("176"));
	
	/**
	 * * Put Message Options
	 */
	private final Elementary mqpmoSyncpoint = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqpmoNoSyncpoint = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqpmoDefaultContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqpmoNewMsgId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqpmoNewCorrelId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqpmoPassIdentityContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqpmoPassAllContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqpmoSetIdentityContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqpmoSetAllContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqpmoAlternateUserAuthority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4096"));
	private final Elementary mqpmoFailIfQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	private final Elementary mqpmoNoContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16384"));
	private final Elementary mqpmoLogicalOrder = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32768"));
	private final Elementary mqpmoAsyncResponse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqpmoSyncResponse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("131072"));
	private final Elementary mqpmoResolveLocalQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262144"));
	private final Elementary mqpmoWarnIfNoSubsMatched = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("524288"));
	private final Elementary mqpmoRetain = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097152"));
	private final Elementary mqpmoMdForOutputOnly = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8388608"));
	private final Elementary mqpmoScopeQmgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("67108864"));
	private final Elementary mqpmoSuppressReplyto = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("134217728"));
	private final Elementary mqpmoNotOwnSubs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("268435456"));
	private final Elementary mqpmoResponseAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqpmoResponseAsTopicDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqpmoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Put Message Options for publish mask
	 */
	private final Elementary mqpmoPubOptionsMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097152"));
	
	/**
	 * * Put Message Record Fields
	 */
	private final Elementary mqpmrfMsgId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqpmrfCorrelId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqpmrfGroupId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqpmrfFeedback = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqpmrfAccountingToken = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqpmrfNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Action
	 */
	private final Elementary mqactpNew = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqactpForward = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqactpReply = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqactpReport = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * Instantiate a new CmqvMqpmo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqpmo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqpmo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqpmo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqpmoStrucId.
	 * @return the mqpmoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqpmoStrucIdReference() {
		return mqpmoStrucId.getReference();
	}

	/**
	 * Getter for mqpmoStrucId attribute.
	 * @return mqpmoStrucId attribute
	 */
	public String getMqpmoStrucId() {
		return mqpmoStrucId.getValue();
	}

	/**
	 * Setter for mqpmoStrucId attribute.
	 * @param mqpmoStrucId the new value of mqpmoStrucId
	 */
	public void setMqpmoStrucId(String mqpmoStrucId) {
		this.mqpmoStrucId.setValue(mqpmoStrucId);
	}
	/**
	 * Gets the reference for attribute mqpmoVersion1.
	 * @return the mqpmoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqpmoVersion1Reference() {
		return mqpmoVersion1.getReference();
	}

	/**
	 * Getter for mqpmoVersion1 attribute.
	 * @return mqpmoVersion1 attribute
	 */
	public int getMqpmoVersion1() {
		return mqpmoVersion1.getValue();
	}

	/**
	 * Setter for mqpmoVersion1 attribute.
	 * @param mqpmoVersion1 the new value of mqpmoVersion1
	 */
	public void setMqpmoVersion1(int mqpmoVersion1) {
		this.mqpmoVersion1.setValue(mqpmoVersion1);
	}
	/**
	 * Gets the reference for attribute mqpmoVersion2.
	 * @return the mqpmoVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqpmoVersion2Reference() {
		return mqpmoVersion2.getReference();
	}

	/**
	 * Getter for mqpmoVersion2 attribute.
	 * @return mqpmoVersion2 attribute
	 */
	public int getMqpmoVersion2() {
		return mqpmoVersion2.getValue();
	}

	/**
	 * Setter for mqpmoVersion2 attribute.
	 * @param mqpmoVersion2 the new value of mqpmoVersion2
	 */
	public void setMqpmoVersion2(int mqpmoVersion2) {
		this.mqpmoVersion2.setValue(mqpmoVersion2);
	}
	/**
	 * Gets the reference for attribute mqpmoVersion3.
	 * @return the mqpmoVersion3 attribute reference
	 */
	public ElementaryRangeReference getMqpmoVersion3Reference() {
		return mqpmoVersion3.getReference();
	}

	/**
	 * Getter for mqpmoVersion3 attribute.
	 * @return mqpmoVersion3 attribute
	 */
	public int getMqpmoVersion3() {
		return mqpmoVersion3.getValue();
	}

	/**
	 * Setter for mqpmoVersion3 attribute.
	 * @param mqpmoVersion3 the new value of mqpmoVersion3
	 */
	public void setMqpmoVersion3(int mqpmoVersion3) {
		this.mqpmoVersion3.setValue(mqpmoVersion3);
	}
	/**
	 * Gets the reference for attribute mqpmoCurrentVersion.
	 * @return the mqpmoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqpmoCurrentVersionReference() {
		return mqpmoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqpmoCurrentVersion attribute.
	 * @return mqpmoCurrentVersion attribute
	 */
	public int getMqpmoCurrentVersion() {
		return mqpmoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqpmoCurrentVersion attribute.
	 * @param mqpmoCurrentVersion the new value of mqpmoCurrentVersion
	 */
	public void setMqpmoCurrentVersion(int mqpmoCurrentVersion) {
		this.mqpmoCurrentVersion.setValue(mqpmoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqpmoLength1.
	 * @return the mqpmoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqpmoLength1Reference() {
		return mqpmoLength1.getReference();
	}

	/**
	 * Getter for mqpmoLength1 attribute.
	 * @return mqpmoLength1 attribute
	 */
	public int getMqpmoLength1() {
		return mqpmoLength1.getValue();
	}

	/**
	 * Setter for mqpmoLength1 attribute.
	 * @param mqpmoLength1 the new value of mqpmoLength1
	 */
	public void setMqpmoLength1(int mqpmoLength1) {
		this.mqpmoLength1.setValue(mqpmoLength1);
	}
	/**
	 * Gets the reference for attribute mqpmoLength2.
	 * @return the mqpmoLength2 attribute reference
	 */
	public ElementaryRangeReference getMqpmoLength2Reference() {
		return mqpmoLength2.getReference();
	}

	/**
	 * Getter for mqpmoLength2 attribute.
	 * @return mqpmoLength2 attribute
	 */
	public int getMqpmoLength2() {
		return mqpmoLength2.getValue();
	}

	/**
	 * Setter for mqpmoLength2 attribute.
	 * @param mqpmoLength2 the new value of mqpmoLength2
	 */
	public void setMqpmoLength2(int mqpmoLength2) {
		this.mqpmoLength2.setValue(mqpmoLength2);
	}
	/**
	 * Gets the reference for attribute mqpmoLength3.
	 * @return the mqpmoLength3 attribute reference
	 */
	public ElementaryRangeReference getMqpmoLength3Reference() {
		return mqpmoLength3.getReference();
	}

	/**
	 * Getter for mqpmoLength3 attribute.
	 * @return mqpmoLength3 attribute
	 */
	public int getMqpmoLength3() {
		return mqpmoLength3.getValue();
	}

	/**
	 * Setter for mqpmoLength3 attribute.
	 * @param mqpmoLength3 the new value of mqpmoLength3
	 */
	public void setMqpmoLength3(int mqpmoLength3) {
		this.mqpmoLength3.setValue(mqpmoLength3);
	}
	/**
	 * Gets the reference for attribute mqpmoCurrentLength.
	 * @return the mqpmoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqpmoCurrentLengthReference() {
		return mqpmoCurrentLength.getReference();
	}

	/**
	 * Getter for mqpmoCurrentLength attribute.
	 * @return mqpmoCurrentLength attribute
	 */
	public int getMqpmoCurrentLength() {
		return mqpmoCurrentLength.getValue();
	}

	/**
	 * Setter for mqpmoCurrentLength attribute.
	 * @param mqpmoCurrentLength the new value of mqpmoCurrentLength
	 */
	public void setMqpmoCurrentLength(int mqpmoCurrentLength) {
		this.mqpmoCurrentLength.setValue(mqpmoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqpmoSyncpoint.
	 * @return the mqpmoSyncpoint attribute reference
	 */
	public ElementaryRangeReference getMqpmoSyncpointReference() {
		return mqpmoSyncpoint.getReference();
	}

	/**
	 * Getter for mqpmoSyncpoint attribute.
	 * @return mqpmoSyncpoint attribute
	 */
	public int getMqpmoSyncpoint() {
		return mqpmoSyncpoint.getValue();
	}

	/**
	 * Setter for mqpmoSyncpoint attribute.
	 * @param mqpmoSyncpoint the new value of mqpmoSyncpoint
	 */
	public void setMqpmoSyncpoint(int mqpmoSyncpoint) {
		this.mqpmoSyncpoint.setValue(mqpmoSyncpoint);
	}
	/**
	 * Gets the reference for attribute mqpmoNoSyncpoint.
	 * @return the mqpmoNoSyncpoint attribute reference
	 */
	public ElementaryRangeReference getMqpmoNoSyncpointReference() {
		return mqpmoNoSyncpoint.getReference();
	}

	/**
	 * Getter for mqpmoNoSyncpoint attribute.
	 * @return mqpmoNoSyncpoint attribute
	 */
	public int getMqpmoNoSyncpoint() {
		return mqpmoNoSyncpoint.getValue();
	}

	/**
	 * Setter for mqpmoNoSyncpoint attribute.
	 * @param mqpmoNoSyncpoint the new value of mqpmoNoSyncpoint
	 */
	public void setMqpmoNoSyncpoint(int mqpmoNoSyncpoint) {
		this.mqpmoNoSyncpoint.setValue(mqpmoNoSyncpoint);
	}
	/**
	 * Gets the reference for attribute mqpmoDefaultContext.
	 * @return the mqpmoDefaultContext attribute reference
	 */
	public ElementaryRangeReference getMqpmoDefaultContextReference() {
		return mqpmoDefaultContext.getReference();
	}

	/**
	 * Getter for mqpmoDefaultContext attribute.
	 * @return mqpmoDefaultContext attribute
	 */
	public int getMqpmoDefaultContext() {
		return mqpmoDefaultContext.getValue();
	}

	/**
	 * Setter for mqpmoDefaultContext attribute.
	 * @param mqpmoDefaultContext the new value of mqpmoDefaultContext
	 */
	public void setMqpmoDefaultContext(int mqpmoDefaultContext) {
		this.mqpmoDefaultContext.setValue(mqpmoDefaultContext);
	}
	/**
	 * Gets the reference for attribute mqpmoNewMsgId.
	 * @return the mqpmoNewMsgId attribute reference
	 */
	public ElementaryRangeReference getMqpmoNewMsgIdReference() {
		return mqpmoNewMsgId.getReference();
	}

	/**
	 * Getter for mqpmoNewMsgId attribute.
	 * @return mqpmoNewMsgId attribute
	 */
	public int getMqpmoNewMsgId() {
		return mqpmoNewMsgId.getValue();
	}

	/**
	 * Setter for mqpmoNewMsgId attribute.
	 * @param mqpmoNewMsgId the new value of mqpmoNewMsgId
	 */
	public void setMqpmoNewMsgId(int mqpmoNewMsgId) {
		this.mqpmoNewMsgId.setValue(mqpmoNewMsgId);
	}
	/**
	 * Gets the reference for attribute mqpmoNewCorrelId.
	 * @return the mqpmoNewCorrelId attribute reference
	 */
	public ElementaryRangeReference getMqpmoNewCorrelIdReference() {
		return mqpmoNewCorrelId.getReference();
	}

	/**
	 * Getter for mqpmoNewCorrelId attribute.
	 * @return mqpmoNewCorrelId attribute
	 */
	public int getMqpmoNewCorrelId() {
		return mqpmoNewCorrelId.getValue();
	}

	/**
	 * Setter for mqpmoNewCorrelId attribute.
	 * @param mqpmoNewCorrelId the new value of mqpmoNewCorrelId
	 */
	public void setMqpmoNewCorrelId(int mqpmoNewCorrelId) {
		this.mqpmoNewCorrelId.setValue(mqpmoNewCorrelId);
	}
	/**
	 * Gets the reference for attribute mqpmoPassIdentityContext.
	 * @return the mqpmoPassIdentityContext attribute reference
	 */
	public ElementaryRangeReference getMqpmoPassIdentityContextReference() {
		return mqpmoPassIdentityContext.getReference();
	}

	/**
	 * Getter for mqpmoPassIdentityContext attribute.
	 * @return mqpmoPassIdentityContext attribute
	 */
	public int getMqpmoPassIdentityContext() {
		return mqpmoPassIdentityContext.getValue();
	}

	/**
	 * Setter for mqpmoPassIdentityContext attribute.
	 * @param mqpmoPassIdentityContext the new value of mqpmoPassIdentityContext
	 */
	public void setMqpmoPassIdentityContext(int mqpmoPassIdentityContext) {
		this.mqpmoPassIdentityContext.setValue(mqpmoPassIdentityContext);
	}
	/**
	 * Gets the reference for attribute mqpmoPassAllContext.
	 * @return the mqpmoPassAllContext attribute reference
	 */
	public ElementaryRangeReference getMqpmoPassAllContextReference() {
		return mqpmoPassAllContext.getReference();
	}

	/**
	 * Getter for mqpmoPassAllContext attribute.
	 * @return mqpmoPassAllContext attribute
	 */
	public int getMqpmoPassAllContext() {
		return mqpmoPassAllContext.getValue();
	}

	/**
	 * Setter for mqpmoPassAllContext attribute.
	 * @param mqpmoPassAllContext the new value of mqpmoPassAllContext
	 */
	public void setMqpmoPassAllContext(int mqpmoPassAllContext) {
		this.mqpmoPassAllContext.setValue(mqpmoPassAllContext);
	}
	/**
	 * Gets the reference for attribute mqpmoSetIdentityContext.
	 * @return the mqpmoSetIdentityContext attribute reference
	 */
	public ElementaryRangeReference getMqpmoSetIdentityContextReference() {
		return mqpmoSetIdentityContext.getReference();
	}

	/**
	 * Getter for mqpmoSetIdentityContext attribute.
	 * @return mqpmoSetIdentityContext attribute
	 */
	public int getMqpmoSetIdentityContext() {
		return mqpmoSetIdentityContext.getValue();
	}

	/**
	 * Setter for mqpmoSetIdentityContext attribute.
	 * @param mqpmoSetIdentityContext the new value of mqpmoSetIdentityContext
	 */
	public void setMqpmoSetIdentityContext(int mqpmoSetIdentityContext) {
		this.mqpmoSetIdentityContext.setValue(mqpmoSetIdentityContext);
	}
	/**
	 * Gets the reference for attribute mqpmoSetAllContext.
	 * @return the mqpmoSetAllContext attribute reference
	 */
	public ElementaryRangeReference getMqpmoSetAllContextReference() {
		return mqpmoSetAllContext.getReference();
	}

	/**
	 * Getter for mqpmoSetAllContext attribute.
	 * @return mqpmoSetAllContext attribute
	 */
	public int getMqpmoSetAllContext() {
		return mqpmoSetAllContext.getValue();
	}

	/**
	 * Setter for mqpmoSetAllContext attribute.
	 * @param mqpmoSetAllContext the new value of mqpmoSetAllContext
	 */
	public void setMqpmoSetAllContext(int mqpmoSetAllContext) {
		this.mqpmoSetAllContext.setValue(mqpmoSetAllContext);
	}
	/**
	 * Gets the reference for attribute mqpmoAlternateUserAuthority.
	 * @return the mqpmoAlternateUserAuthority attribute reference
	 */
	public ElementaryRangeReference getMqpmoAlternateUserAuthorityReference() {
		return mqpmoAlternateUserAuthority.getReference();
	}

	/**
	 * Getter for mqpmoAlternateUserAuthority attribute.
	 * @return mqpmoAlternateUserAuthority attribute
	 */
	public int getMqpmoAlternateUserAuthority() {
		return mqpmoAlternateUserAuthority.getValue();
	}

	/**
	 * Setter for mqpmoAlternateUserAuthority attribute.
	 * @param mqpmoAlternateUserAuthority the new value of mqpmoAlternateUserAuthority
	 */
	public void setMqpmoAlternateUserAuthority(int mqpmoAlternateUserAuthority) {
		this.mqpmoAlternateUserAuthority.setValue(mqpmoAlternateUserAuthority);
	}
	/**
	 * Gets the reference for attribute mqpmoFailIfQuiescing.
	 * @return the mqpmoFailIfQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqpmoFailIfQuiescingReference() {
		return mqpmoFailIfQuiescing.getReference();
	}

	/**
	 * Getter for mqpmoFailIfQuiescing attribute.
	 * @return mqpmoFailIfQuiescing attribute
	 */
	public int getMqpmoFailIfQuiescing() {
		return mqpmoFailIfQuiescing.getValue();
	}

	/**
	 * Setter for mqpmoFailIfQuiescing attribute.
	 * @param mqpmoFailIfQuiescing the new value of mqpmoFailIfQuiescing
	 */
	public void setMqpmoFailIfQuiescing(int mqpmoFailIfQuiescing) {
		this.mqpmoFailIfQuiescing.setValue(mqpmoFailIfQuiescing);
	}
	/**
	 * Gets the reference for attribute mqpmoNoContext.
	 * @return the mqpmoNoContext attribute reference
	 */
	public ElementaryRangeReference getMqpmoNoContextReference() {
		return mqpmoNoContext.getReference();
	}

	/**
	 * Getter for mqpmoNoContext attribute.
	 * @return mqpmoNoContext attribute
	 */
	public int getMqpmoNoContext() {
		return mqpmoNoContext.getValue();
	}

	/**
	 * Setter for mqpmoNoContext attribute.
	 * @param mqpmoNoContext the new value of mqpmoNoContext
	 */
	public void setMqpmoNoContext(int mqpmoNoContext) {
		this.mqpmoNoContext.setValue(mqpmoNoContext);
	}
	/**
	 * Gets the reference for attribute mqpmoLogicalOrder.
	 * @return the mqpmoLogicalOrder attribute reference
	 */
	public ElementaryRangeReference getMqpmoLogicalOrderReference() {
		return mqpmoLogicalOrder.getReference();
	}

	/**
	 * Getter for mqpmoLogicalOrder attribute.
	 * @return mqpmoLogicalOrder attribute
	 */
	public int getMqpmoLogicalOrder() {
		return mqpmoLogicalOrder.getValue();
	}

	/**
	 * Setter for mqpmoLogicalOrder attribute.
	 * @param mqpmoLogicalOrder the new value of mqpmoLogicalOrder
	 */
	public void setMqpmoLogicalOrder(int mqpmoLogicalOrder) {
		this.mqpmoLogicalOrder.setValue(mqpmoLogicalOrder);
	}
	/**
	 * Gets the reference for attribute mqpmoAsyncResponse.
	 * @return the mqpmoAsyncResponse attribute reference
	 */
	public ElementaryRangeReference getMqpmoAsyncResponseReference() {
		return mqpmoAsyncResponse.getReference();
	}

	/**
	 * Getter for mqpmoAsyncResponse attribute.
	 * @return mqpmoAsyncResponse attribute
	 */
	public int getMqpmoAsyncResponse() {
		return mqpmoAsyncResponse.getValue();
	}

	/**
	 * Setter for mqpmoAsyncResponse attribute.
	 * @param mqpmoAsyncResponse the new value of mqpmoAsyncResponse
	 */
	public void setMqpmoAsyncResponse(int mqpmoAsyncResponse) {
		this.mqpmoAsyncResponse.setValue(mqpmoAsyncResponse);
	}
	/**
	 * Gets the reference for attribute mqpmoSyncResponse.
	 * @return the mqpmoSyncResponse attribute reference
	 */
	public ElementaryRangeReference getMqpmoSyncResponseReference() {
		return mqpmoSyncResponse.getReference();
	}

	/**
	 * Getter for mqpmoSyncResponse attribute.
	 * @return mqpmoSyncResponse attribute
	 */
	public int getMqpmoSyncResponse() {
		return mqpmoSyncResponse.getValue();
	}

	/**
	 * Setter for mqpmoSyncResponse attribute.
	 * @param mqpmoSyncResponse the new value of mqpmoSyncResponse
	 */
	public void setMqpmoSyncResponse(int mqpmoSyncResponse) {
		this.mqpmoSyncResponse.setValue(mqpmoSyncResponse);
	}
	/**
	 * Gets the reference for attribute mqpmoResolveLocalQ.
	 * @return the mqpmoResolveLocalQ attribute reference
	 */
	public ElementaryRangeReference getMqpmoResolveLocalQReference() {
		return mqpmoResolveLocalQ.getReference();
	}

	/**
	 * Getter for mqpmoResolveLocalQ attribute.
	 * @return mqpmoResolveLocalQ attribute
	 */
	public int getMqpmoResolveLocalQ() {
		return mqpmoResolveLocalQ.getValue();
	}

	/**
	 * Setter for mqpmoResolveLocalQ attribute.
	 * @param mqpmoResolveLocalQ the new value of mqpmoResolveLocalQ
	 */
	public void setMqpmoResolveLocalQ(int mqpmoResolveLocalQ) {
		this.mqpmoResolveLocalQ.setValue(mqpmoResolveLocalQ);
	}
	/**
	 * Gets the reference for attribute mqpmoWarnIfNoSubsMatched.
	 * @return the mqpmoWarnIfNoSubsMatched attribute reference
	 */
	public ElementaryRangeReference getMqpmoWarnIfNoSubsMatchedReference() {
		return mqpmoWarnIfNoSubsMatched.getReference();
	}

	/**
	 * Getter for mqpmoWarnIfNoSubsMatched attribute.
	 * @return mqpmoWarnIfNoSubsMatched attribute
	 */
	public int getMqpmoWarnIfNoSubsMatched() {
		return mqpmoWarnIfNoSubsMatched.getValue();
	}

	/**
	 * Setter for mqpmoWarnIfNoSubsMatched attribute.
	 * @param mqpmoWarnIfNoSubsMatched the new value of mqpmoWarnIfNoSubsMatched
	 */
	public void setMqpmoWarnIfNoSubsMatched(int mqpmoWarnIfNoSubsMatched) {
		this.mqpmoWarnIfNoSubsMatched.setValue(mqpmoWarnIfNoSubsMatched);
	}
	/**
	 * Gets the reference for attribute mqpmoRetain.
	 * @return the mqpmoRetain attribute reference
	 */
	public ElementaryRangeReference getMqpmoRetainReference() {
		return mqpmoRetain.getReference();
	}

	/**
	 * Getter for mqpmoRetain attribute.
	 * @return mqpmoRetain attribute
	 */
	public int getMqpmoRetain() {
		return mqpmoRetain.getValue();
	}

	/**
	 * Setter for mqpmoRetain attribute.
	 * @param mqpmoRetain the new value of mqpmoRetain
	 */
	public void setMqpmoRetain(int mqpmoRetain) {
		this.mqpmoRetain.setValue(mqpmoRetain);
	}
	/**
	 * Gets the reference for attribute mqpmoMdForOutputOnly.
	 * @return the mqpmoMdForOutputOnly attribute reference
	 */
	public ElementaryRangeReference getMqpmoMdForOutputOnlyReference() {
		return mqpmoMdForOutputOnly.getReference();
	}

	/**
	 * Getter for mqpmoMdForOutputOnly attribute.
	 * @return mqpmoMdForOutputOnly attribute
	 */
	public int getMqpmoMdForOutputOnly() {
		return mqpmoMdForOutputOnly.getValue();
	}

	/**
	 * Setter for mqpmoMdForOutputOnly attribute.
	 * @param mqpmoMdForOutputOnly the new value of mqpmoMdForOutputOnly
	 */
	public void setMqpmoMdForOutputOnly(int mqpmoMdForOutputOnly) {
		this.mqpmoMdForOutputOnly.setValue(mqpmoMdForOutputOnly);
	}
	/**
	 * Gets the reference for attribute mqpmoScopeQmgr.
	 * @return the mqpmoScopeQmgr attribute reference
	 */
	public ElementaryRangeReference getMqpmoScopeQmgrReference() {
		return mqpmoScopeQmgr.getReference();
	}

	/**
	 * Getter for mqpmoScopeQmgr attribute.
	 * @return mqpmoScopeQmgr attribute
	 */
	public int getMqpmoScopeQmgr() {
		return mqpmoScopeQmgr.getValue();
	}

	/**
	 * Setter for mqpmoScopeQmgr attribute.
	 * @param mqpmoScopeQmgr the new value of mqpmoScopeQmgr
	 */
	public void setMqpmoScopeQmgr(int mqpmoScopeQmgr) {
		this.mqpmoScopeQmgr.setValue(mqpmoScopeQmgr);
	}
	/**
	 * Gets the reference for attribute mqpmoSuppressReplyto.
	 * @return the mqpmoSuppressReplyto attribute reference
	 */
	public ElementaryRangeReference getMqpmoSuppressReplytoReference() {
		return mqpmoSuppressReplyto.getReference();
	}

	/**
	 * Getter for mqpmoSuppressReplyto attribute.
	 * @return mqpmoSuppressReplyto attribute
	 */
	public int getMqpmoSuppressReplyto() {
		return mqpmoSuppressReplyto.getValue();
	}

	/**
	 * Setter for mqpmoSuppressReplyto attribute.
	 * @param mqpmoSuppressReplyto the new value of mqpmoSuppressReplyto
	 */
	public void setMqpmoSuppressReplyto(int mqpmoSuppressReplyto) {
		this.mqpmoSuppressReplyto.setValue(mqpmoSuppressReplyto);
	}
	/**
	 * Gets the reference for attribute mqpmoNotOwnSubs.
	 * @return the mqpmoNotOwnSubs attribute reference
	 */
	public ElementaryRangeReference getMqpmoNotOwnSubsReference() {
		return mqpmoNotOwnSubs.getReference();
	}

	/**
	 * Getter for mqpmoNotOwnSubs attribute.
	 * @return mqpmoNotOwnSubs attribute
	 */
	public int getMqpmoNotOwnSubs() {
		return mqpmoNotOwnSubs.getValue();
	}

	/**
	 * Setter for mqpmoNotOwnSubs attribute.
	 * @param mqpmoNotOwnSubs the new value of mqpmoNotOwnSubs
	 */
	public void setMqpmoNotOwnSubs(int mqpmoNotOwnSubs) {
		this.mqpmoNotOwnSubs.setValue(mqpmoNotOwnSubs);
	}
	/**
	 * Gets the reference for attribute mqpmoResponseAsQDef.
	 * @return the mqpmoResponseAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqpmoResponseAsQDefReference() {
		return mqpmoResponseAsQDef.getReference();
	}

	/**
	 * Getter for mqpmoResponseAsQDef attribute.
	 * @return mqpmoResponseAsQDef attribute
	 */
	public int getMqpmoResponseAsQDef() {
		return mqpmoResponseAsQDef.getValue();
	}

	/**
	 * Setter for mqpmoResponseAsQDef attribute.
	 * @param mqpmoResponseAsQDef the new value of mqpmoResponseAsQDef
	 */
	public void setMqpmoResponseAsQDef(int mqpmoResponseAsQDef) {
		this.mqpmoResponseAsQDef.setValue(mqpmoResponseAsQDef);
	}
	/**
	 * Gets the reference for attribute mqpmoResponseAsTopicDef.
	 * @return the mqpmoResponseAsTopicDef attribute reference
	 */
	public ElementaryRangeReference getMqpmoResponseAsTopicDefReference() {
		return mqpmoResponseAsTopicDef.getReference();
	}

	/**
	 * Getter for mqpmoResponseAsTopicDef attribute.
	 * @return mqpmoResponseAsTopicDef attribute
	 */
	public int getMqpmoResponseAsTopicDef() {
		return mqpmoResponseAsTopicDef.getValue();
	}

	/**
	 * Setter for mqpmoResponseAsTopicDef attribute.
	 * @param mqpmoResponseAsTopicDef the new value of mqpmoResponseAsTopicDef
	 */
	public void setMqpmoResponseAsTopicDef(int mqpmoResponseAsTopicDef) {
		this.mqpmoResponseAsTopicDef.setValue(mqpmoResponseAsTopicDef);
	}
	/**
	 * Gets the reference for attribute mqpmoNone.
	 * @return the mqpmoNone attribute reference
	 */
	public ElementaryRangeReference getMqpmoNoneReference() {
		return mqpmoNone.getReference();
	}

	/**
	 * Getter for mqpmoNone attribute.
	 * @return mqpmoNone attribute
	 */
	public int getMqpmoNone() {
		return mqpmoNone.getValue();
	}

	/**
	 * Setter for mqpmoNone attribute.
	 * @param mqpmoNone the new value of mqpmoNone
	 */
	public void setMqpmoNone(int mqpmoNone) {
		this.mqpmoNone.setValue(mqpmoNone);
	}
	/**
	 * Gets the reference for attribute mqpmoPubOptionsMask.
	 * @return the mqpmoPubOptionsMask attribute reference
	 */
	public ElementaryRangeReference getMqpmoPubOptionsMaskReference() {
		return mqpmoPubOptionsMask.getReference();
	}

	/**
	 * Getter for mqpmoPubOptionsMask attribute.
	 * @return mqpmoPubOptionsMask attribute
	 */
	public int getMqpmoPubOptionsMask() {
		return mqpmoPubOptionsMask.getValue();
	}

	/**
	 * Setter for mqpmoPubOptionsMask attribute.
	 * @param mqpmoPubOptionsMask the new value of mqpmoPubOptionsMask
	 */
	public void setMqpmoPubOptionsMask(int mqpmoPubOptionsMask) {
		this.mqpmoPubOptionsMask.setValue(mqpmoPubOptionsMask);
	}
	/**
	 * Gets the reference for attribute mqpmrfMsgId.
	 * @return the mqpmrfMsgId attribute reference
	 */
	public ElementaryRangeReference getMqpmrfMsgIdReference() {
		return mqpmrfMsgId.getReference();
	}

	/**
	 * Getter for mqpmrfMsgId attribute.
	 * @return mqpmrfMsgId attribute
	 */
	public int getMqpmrfMsgId() {
		return mqpmrfMsgId.getValue();
	}

	/**
	 * Setter for mqpmrfMsgId attribute.
	 * @param mqpmrfMsgId the new value of mqpmrfMsgId
	 */
	public void setMqpmrfMsgId(int mqpmrfMsgId) {
		this.mqpmrfMsgId.setValue(mqpmrfMsgId);
	}
	/**
	 * Gets the reference for attribute mqpmrfCorrelId.
	 * @return the mqpmrfCorrelId attribute reference
	 */
	public ElementaryRangeReference getMqpmrfCorrelIdReference() {
		return mqpmrfCorrelId.getReference();
	}

	/**
	 * Getter for mqpmrfCorrelId attribute.
	 * @return mqpmrfCorrelId attribute
	 */
	public int getMqpmrfCorrelId() {
		return mqpmrfCorrelId.getValue();
	}

	/**
	 * Setter for mqpmrfCorrelId attribute.
	 * @param mqpmrfCorrelId the new value of mqpmrfCorrelId
	 */
	public void setMqpmrfCorrelId(int mqpmrfCorrelId) {
		this.mqpmrfCorrelId.setValue(mqpmrfCorrelId);
	}
	/**
	 * Gets the reference for attribute mqpmrfGroupId.
	 * @return the mqpmrfGroupId attribute reference
	 */
	public ElementaryRangeReference getMqpmrfGroupIdReference() {
		return mqpmrfGroupId.getReference();
	}

	/**
	 * Getter for mqpmrfGroupId attribute.
	 * @return mqpmrfGroupId attribute
	 */
	public int getMqpmrfGroupId() {
		return mqpmrfGroupId.getValue();
	}

	/**
	 * Setter for mqpmrfGroupId attribute.
	 * @param mqpmrfGroupId the new value of mqpmrfGroupId
	 */
	public void setMqpmrfGroupId(int mqpmrfGroupId) {
		this.mqpmrfGroupId.setValue(mqpmrfGroupId);
	}
	/**
	 * Gets the reference for attribute mqpmrfFeedback.
	 * @return the mqpmrfFeedback attribute reference
	 */
	public ElementaryRangeReference getMqpmrfFeedbackReference() {
		return mqpmrfFeedback.getReference();
	}

	/**
	 * Getter for mqpmrfFeedback attribute.
	 * @return mqpmrfFeedback attribute
	 */
	public int getMqpmrfFeedback() {
		return mqpmrfFeedback.getValue();
	}

	/**
	 * Setter for mqpmrfFeedback attribute.
	 * @param mqpmrfFeedback the new value of mqpmrfFeedback
	 */
	public void setMqpmrfFeedback(int mqpmrfFeedback) {
		this.mqpmrfFeedback.setValue(mqpmrfFeedback);
	}
	/**
	 * Gets the reference for attribute mqpmrfAccountingToken.
	 * @return the mqpmrfAccountingToken attribute reference
	 */
	public ElementaryRangeReference getMqpmrfAccountingTokenReference() {
		return mqpmrfAccountingToken.getReference();
	}

	/**
	 * Getter for mqpmrfAccountingToken attribute.
	 * @return mqpmrfAccountingToken attribute
	 */
	public int getMqpmrfAccountingToken() {
		return mqpmrfAccountingToken.getValue();
	}

	/**
	 * Setter for mqpmrfAccountingToken attribute.
	 * @param mqpmrfAccountingToken the new value of mqpmrfAccountingToken
	 */
	public void setMqpmrfAccountingToken(int mqpmrfAccountingToken) {
		this.mqpmrfAccountingToken.setValue(mqpmrfAccountingToken);
	}
	/**
	 * Gets the reference for attribute mqpmrfNone.
	 * @return the mqpmrfNone attribute reference
	 */
	public ElementaryRangeReference getMqpmrfNoneReference() {
		return mqpmrfNone.getReference();
	}

	/**
	 * Getter for mqpmrfNone attribute.
	 * @return mqpmrfNone attribute
	 */
	public int getMqpmrfNone() {
		return mqpmrfNone.getValue();
	}

	/**
	 * Setter for mqpmrfNone attribute.
	 * @param mqpmrfNone the new value of mqpmrfNone
	 */
	public void setMqpmrfNone(int mqpmrfNone) {
		this.mqpmrfNone.setValue(mqpmrfNone);
	}
	/**
	 * Gets the reference for attribute mqactpNew.
	 * @return the mqactpNew attribute reference
	 */
	public ElementaryRangeReference getMqactpNewReference() {
		return mqactpNew.getReference();
	}

	/**
	 * Getter for mqactpNew attribute.
	 * @return mqactpNew attribute
	 */
	public int getMqactpNew() {
		return mqactpNew.getValue();
	}

	/**
	 * Setter for mqactpNew attribute.
	 * @param mqactpNew the new value of mqactpNew
	 */
	public void setMqactpNew(int mqactpNew) {
		this.mqactpNew.setValue(mqactpNew);
	}
	/**
	 * Gets the reference for attribute mqactpForward.
	 * @return the mqactpForward attribute reference
	 */
	public ElementaryRangeReference getMqactpForwardReference() {
		return mqactpForward.getReference();
	}

	/**
	 * Getter for mqactpForward attribute.
	 * @return mqactpForward attribute
	 */
	public int getMqactpForward() {
		return mqactpForward.getValue();
	}

	/**
	 * Setter for mqactpForward attribute.
	 * @param mqactpForward the new value of mqactpForward
	 */
	public void setMqactpForward(int mqactpForward) {
		this.mqactpForward.setValue(mqactpForward);
	}
	/**
	 * Gets the reference for attribute mqactpReply.
	 * @return the mqactpReply attribute reference
	 */
	public ElementaryRangeReference getMqactpReplyReference() {
		return mqactpReply.getReference();
	}

	/**
	 * Getter for mqactpReply attribute.
	 * @return mqactpReply attribute
	 */
	public int getMqactpReply() {
		return mqactpReply.getValue();
	}

	/**
	 * Setter for mqactpReply attribute.
	 * @param mqactpReply the new value of mqactpReply
	 */
	public void setMqactpReply(int mqactpReply) {
		this.mqactpReply.setValue(mqactpReply);
	}
	/**
	 * Gets the reference for attribute mqactpReport.
	 * @return the mqactpReport attribute reference
	 */
	public ElementaryRangeReference getMqactpReportReference() {
		return mqactpReport.getReference();
	}

	/**
	 * Getter for mqactpReport attribute.
	 * @return mqactpReport attribute
	 */
	public int getMqactpReport() {
		return mqactpReport.getValue();
	}

	/**
	 * Setter for mqactpReport attribute.
	 * @param mqactpReport the new value of mqactpReport
	 */
	public void setMqactpReport(int mqactpReport) {
		this.mqactpReport.setValue(mqactpReport);
	}
}
