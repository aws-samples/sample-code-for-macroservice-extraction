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
 * Data simplifier entity CmqvMqcbc.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqcbcStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCBC Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqcbcVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqcbcVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqcbcCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcbcLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqcbcLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqcbcCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqcbcfNone' field, <br>
 *  * Flags<br></p>
 * 
 * <p>About 'mqcbcfReadaBufferEmpty' field, <br>
 * </p>
 * 
 * <p>About 'mqcbctStartCall' field, <br>
 *  * Callback type<br></p>
 * 
 * <p>About 'mqcbctStopCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbctRegisterCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbctDeregisterCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbctEventCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbctMsgRemoved' field, <br>
 * </p>
 * 
 * <p>About 'mqcbctMsgNotRemoved' field, <br>
 * </p>
 * 
 * <p>About 'mqcbctMcEventCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcsNone' field, <br>
 *  * Consumer state<br></p>
 * 
 * <p>About 'mqcsSuspendedTemporary' field, <br>
 * </p>
 * 
 * <p>About 'mqcsSuspendedUserAction' field, <br>
 * </p>
 * 
 * <p>About 'mqcsSuspended' field, <br>
 * </p>
 * 
 * <p>About 'mqcsStopped' field, <br>
 * </p>
 * 
 * <p>About 'mqrdNoReconnect' field, <br>
 *  * Reconnect delay<br></p>
 * 
 * <p>About 'mqrdNoDelay' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqcbc extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCBC Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqcbcStrucId = new Elementary(root,new AlphanumericType(4),"CBC ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqcbcVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcbcVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcbcCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqcbcLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqcbcLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("52"));
	private final Elementary mqcbcCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("52"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqcbcfNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcbcfReadaBufferEmpty = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Callback type
	 */
	private final Elementary mqcbctStartCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcbctStopCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcbctRegisterCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqcbctDeregisterCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcbctEventCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqcbctMsgRemoved = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqcbctMsgNotRemoved = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	private final Elementary mqcbctMcEventCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	
	/**
	 * * Consumer state
	 */
	private final Elementary mqcsNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcsSuspendedTemporary = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcsSuspendedUserAction = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcsSuspended = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqcsStopped = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Reconnect delay
	 */
	private final Elementary mqrdNoReconnect = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqrdNoDelay = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqcbc with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqcbc(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqcbc bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqcbc(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqcbcStrucId.
	 * @return the mqcbcStrucId attribute reference
	 */
	public ElementaryRangeReference getMqcbcStrucIdReference() {
		return mqcbcStrucId.getReference();
	}

	/**
	 * Getter for mqcbcStrucId attribute.
	 * @return mqcbcStrucId attribute
	 */
	public String getMqcbcStrucId() {
		return mqcbcStrucId.getValue();
	}

	/**
	 * Setter for mqcbcStrucId attribute.
	 * @param mqcbcStrucId the new value of mqcbcStrucId
	 */
	public void setMqcbcStrucId(String mqcbcStrucId) {
		this.mqcbcStrucId.setValue(mqcbcStrucId);
	}
	/**
	 * Gets the reference for attribute mqcbcVersion1.
	 * @return the mqcbcVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqcbcVersion1Reference() {
		return mqcbcVersion1.getReference();
	}

	/**
	 * Getter for mqcbcVersion1 attribute.
	 * @return mqcbcVersion1 attribute
	 */
	public int getMqcbcVersion1() {
		return mqcbcVersion1.getValue();
	}

	/**
	 * Setter for mqcbcVersion1 attribute.
	 * @param mqcbcVersion1 the new value of mqcbcVersion1
	 */
	public void setMqcbcVersion1(int mqcbcVersion1) {
		this.mqcbcVersion1.setValue(mqcbcVersion1);
	}
	/**
	 * Gets the reference for attribute mqcbcVersion2.
	 * @return the mqcbcVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqcbcVersion2Reference() {
		return mqcbcVersion2.getReference();
	}

	/**
	 * Getter for mqcbcVersion2 attribute.
	 * @return mqcbcVersion2 attribute
	 */
	public int getMqcbcVersion2() {
		return mqcbcVersion2.getValue();
	}

	/**
	 * Setter for mqcbcVersion2 attribute.
	 * @param mqcbcVersion2 the new value of mqcbcVersion2
	 */
	public void setMqcbcVersion2(int mqcbcVersion2) {
		this.mqcbcVersion2.setValue(mqcbcVersion2);
	}
	/**
	 * Gets the reference for attribute mqcbcCurrentVersion.
	 * @return the mqcbcCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqcbcCurrentVersionReference() {
		return mqcbcCurrentVersion.getReference();
	}

	/**
	 * Getter for mqcbcCurrentVersion attribute.
	 * @return mqcbcCurrentVersion attribute
	 */
	public int getMqcbcCurrentVersion() {
		return mqcbcCurrentVersion.getValue();
	}

	/**
	 * Setter for mqcbcCurrentVersion attribute.
	 * @param mqcbcCurrentVersion the new value of mqcbcCurrentVersion
	 */
	public void setMqcbcCurrentVersion(int mqcbcCurrentVersion) {
		this.mqcbcCurrentVersion.setValue(mqcbcCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqcbcLength1.
	 * @return the mqcbcLength1 attribute reference
	 */
	public ElementaryRangeReference getMqcbcLength1Reference() {
		return mqcbcLength1.getReference();
	}

	/**
	 * Getter for mqcbcLength1 attribute.
	 * @return mqcbcLength1 attribute
	 */
	public int getMqcbcLength1() {
		return mqcbcLength1.getValue();
	}

	/**
	 * Setter for mqcbcLength1 attribute.
	 * @param mqcbcLength1 the new value of mqcbcLength1
	 */
	public void setMqcbcLength1(int mqcbcLength1) {
		this.mqcbcLength1.setValue(mqcbcLength1);
	}
	/**
	 * Gets the reference for attribute mqcbcLength2.
	 * @return the mqcbcLength2 attribute reference
	 */
	public ElementaryRangeReference getMqcbcLength2Reference() {
		return mqcbcLength2.getReference();
	}

	/**
	 * Getter for mqcbcLength2 attribute.
	 * @return mqcbcLength2 attribute
	 */
	public int getMqcbcLength2() {
		return mqcbcLength2.getValue();
	}

	/**
	 * Setter for mqcbcLength2 attribute.
	 * @param mqcbcLength2 the new value of mqcbcLength2
	 */
	public void setMqcbcLength2(int mqcbcLength2) {
		this.mqcbcLength2.setValue(mqcbcLength2);
	}
	/**
	 * Gets the reference for attribute mqcbcCurrentLength.
	 * @return the mqcbcCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqcbcCurrentLengthReference() {
		return mqcbcCurrentLength.getReference();
	}

	/**
	 * Getter for mqcbcCurrentLength attribute.
	 * @return mqcbcCurrentLength attribute
	 */
	public int getMqcbcCurrentLength() {
		return mqcbcCurrentLength.getValue();
	}

	/**
	 * Setter for mqcbcCurrentLength attribute.
	 * @param mqcbcCurrentLength the new value of mqcbcCurrentLength
	 */
	public void setMqcbcCurrentLength(int mqcbcCurrentLength) {
		this.mqcbcCurrentLength.setValue(mqcbcCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqcbcfNone.
	 * @return the mqcbcfNone attribute reference
	 */
	public ElementaryRangeReference getMqcbcfNoneReference() {
		return mqcbcfNone.getReference();
	}

	/**
	 * Getter for mqcbcfNone attribute.
	 * @return mqcbcfNone attribute
	 */
	public int getMqcbcfNone() {
		return mqcbcfNone.getValue();
	}

	/**
	 * Setter for mqcbcfNone attribute.
	 * @param mqcbcfNone the new value of mqcbcfNone
	 */
	public void setMqcbcfNone(int mqcbcfNone) {
		this.mqcbcfNone.setValue(mqcbcfNone);
	}
	/**
	 * Gets the reference for attribute mqcbcfReadaBufferEmpty.
	 * @return the mqcbcfReadaBufferEmpty attribute reference
	 */
	public ElementaryRangeReference getMqcbcfReadaBufferEmptyReference() {
		return mqcbcfReadaBufferEmpty.getReference();
	}

	/**
	 * Getter for mqcbcfReadaBufferEmpty attribute.
	 * @return mqcbcfReadaBufferEmpty attribute
	 */
	public int getMqcbcfReadaBufferEmpty() {
		return mqcbcfReadaBufferEmpty.getValue();
	}

	/**
	 * Setter for mqcbcfReadaBufferEmpty attribute.
	 * @param mqcbcfReadaBufferEmpty the new value of mqcbcfReadaBufferEmpty
	 */
	public void setMqcbcfReadaBufferEmpty(int mqcbcfReadaBufferEmpty) {
		this.mqcbcfReadaBufferEmpty.setValue(mqcbcfReadaBufferEmpty);
	}
	/**
	 * Gets the reference for attribute mqcbctStartCall.
	 * @return the mqcbctStartCall attribute reference
	 */
	public ElementaryRangeReference getMqcbctStartCallReference() {
		return mqcbctStartCall.getReference();
	}

	/**
	 * Getter for mqcbctStartCall attribute.
	 * @return mqcbctStartCall attribute
	 */
	public int getMqcbctStartCall() {
		return mqcbctStartCall.getValue();
	}

	/**
	 * Setter for mqcbctStartCall attribute.
	 * @param mqcbctStartCall the new value of mqcbctStartCall
	 */
	public void setMqcbctStartCall(int mqcbctStartCall) {
		this.mqcbctStartCall.setValue(mqcbctStartCall);
	}
	/**
	 * Gets the reference for attribute mqcbctStopCall.
	 * @return the mqcbctStopCall attribute reference
	 */
	public ElementaryRangeReference getMqcbctStopCallReference() {
		return mqcbctStopCall.getReference();
	}

	/**
	 * Getter for mqcbctStopCall attribute.
	 * @return mqcbctStopCall attribute
	 */
	public int getMqcbctStopCall() {
		return mqcbctStopCall.getValue();
	}

	/**
	 * Setter for mqcbctStopCall attribute.
	 * @param mqcbctStopCall the new value of mqcbctStopCall
	 */
	public void setMqcbctStopCall(int mqcbctStopCall) {
		this.mqcbctStopCall.setValue(mqcbctStopCall);
	}
	/**
	 * Gets the reference for attribute mqcbctRegisterCall.
	 * @return the mqcbctRegisterCall attribute reference
	 */
	public ElementaryRangeReference getMqcbctRegisterCallReference() {
		return mqcbctRegisterCall.getReference();
	}

	/**
	 * Getter for mqcbctRegisterCall attribute.
	 * @return mqcbctRegisterCall attribute
	 */
	public int getMqcbctRegisterCall() {
		return mqcbctRegisterCall.getValue();
	}

	/**
	 * Setter for mqcbctRegisterCall attribute.
	 * @param mqcbctRegisterCall the new value of mqcbctRegisterCall
	 */
	public void setMqcbctRegisterCall(int mqcbctRegisterCall) {
		this.mqcbctRegisterCall.setValue(mqcbctRegisterCall);
	}
	/**
	 * Gets the reference for attribute mqcbctDeregisterCall.
	 * @return the mqcbctDeregisterCall attribute reference
	 */
	public ElementaryRangeReference getMqcbctDeregisterCallReference() {
		return mqcbctDeregisterCall.getReference();
	}

	/**
	 * Getter for mqcbctDeregisterCall attribute.
	 * @return mqcbctDeregisterCall attribute
	 */
	public int getMqcbctDeregisterCall() {
		return mqcbctDeregisterCall.getValue();
	}

	/**
	 * Setter for mqcbctDeregisterCall attribute.
	 * @param mqcbctDeregisterCall the new value of mqcbctDeregisterCall
	 */
	public void setMqcbctDeregisterCall(int mqcbctDeregisterCall) {
		this.mqcbctDeregisterCall.setValue(mqcbctDeregisterCall);
	}
	/**
	 * Gets the reference for attribute mqcbctEventCall.
	 * @return the mqcbctEventCall attribute reference
	 */
	public ElementaryRangeReference getMqcbctEventCallReference() {
		return mqcbctEventCall.getReference();
	}

	/**
	 * Getter for mqcbctEventCall attribute.
	 * @return mqcbctEventCall attribute
	 */
	public int getMqcbctEventCall() {
		return mqcbctEventCall.getValue();
	}

	/**
	 * Setter for mqcbctEventCall attribute.
	 * @param mqcbctEventCall the new value of mqcbctEventCall
	 */
	public void setMqcbctEventCall(int mqcbctEventCall) {
		this.mqcbctEventCall.setValue(mqcbctEventCall);
	}
	/**
	 * Gets the reference for attribute mqcbctMsgRemoved.
	 * @return the mqcbctMsgRemoved attribute reference
	 */
	public ElementaryRangeReference getMqcbctMsgRemovedReference() {
		return mqcbctMsgRemoved.getReference();
	}

	/**
	 * Getter for mqcbctMsgRemoved attribute.
	 * @return mqcbctMsgRemoved attribute
	 */
	public int getMqcbctMsgRemoved() {
		return mqcbctMsgRemoved.getValue();
	}

	/**
	 * Setter for mqcbctMsgRemoved attribute.
	 * @param mqcbctMsgRemoved the new value of mqcbctMsgRemoved
	 */
	public void setMqcbctMsgRemoved(int mqcbctMsgRemoved) {
		this.mqcbctMsgRemoved.setValue(mqcbctMsgRemoved);
	}
	/**
	 * Gets the reference for attribute mqcbctMsgNotRemoved.
	 * @return the mqcbctMsgNotRemoved attribute reference
	 */
	public ElementaryRangeReference getMqcbctMsgNotRemovedReference() {
		return mqcbctMsgNotRemoved.getReference();
	}

	/**
	 * Getter for mqcbctMsgNotRemoved attribute.
	 * @return mqcbctMsgNotRemoved attribute
	 */
	public int getMqcbctMsgNotRemoved() {
		return mqcbctMsgNotRemoved.getValue();
	}

	/**
	 * Setter for mqcbctMsgNotRemoved attribute.
	 * @param mqcbctMsgNotRemoved the new value of mqcbctMsgNotRemoved
	 */
	public void setMqcbctMsgNotRemoved(int mqcbctMsgNotRemoved) {
		this.mqcbctMsgNotRemoved.setValue(mqcbctMsgNotRemoved);
	}
	/**
	 * Gets the reference for attribute mqcbctMcEventCall.
	 * @return the mqcbctMcEventCall attribute reference
	 */
	public ElementaryRangeReference getMqcbctMcEventCallReference() {
		return mqcbctMcEventCall.getReference();
	}

	/**
	 * Getter for mqcbctMcEventCall attribute.
	 * @return mqcbctMcEventCall attribute
	 */
	public int getMqcbctMcEventCall() {
		return mqcbctMcEventCall.getValue();
	}

	/**
	 * Setter for mqcbctMcEventCall attribute.
	 * @param mqcbctMcEventCall the new value of mqcbctMcEventCall
	 */
	public void setMqcbctMcEventCall(int mqcbctMcEventCall) {
		this.mqcbctMcEventCall.setValue(mqcbctMcEventCall);
	}
	/**
	 * Gets the reference for attribute mqcsNone.
	 * @return the mqcsNone attribute reference
	 */
	public ElementaryRangeReference getMqcsNoneReference() {
		return mqcsNone.getReference();
	}

	/**
	 * Getter for mqcsNone attribute.
	 * @return mqcsNone attribute
	 */
	public int getMqcsNone() {
		return mqcsNone.getValue();
	}

	/**
	 * Setter for mqcsNone attribute.
	 * @param mqcsNone the new value of mqcsNone
	 */
	public void setMqcsNone(int mqcsNone) {
		this.mqcsNone.setValue(mqcsNone);
	}
	/**
	 * Gets the reference for attribute mqcsSuspendedTemporary.
	 * @return the mqcsSuspendedTemporary attribute reference
	 */
	public ElementaryRangeReference getMqcsSuspendedTemporaryReference() {
		return mqcsSuspendedTemporary.getReference();
	}

	/**
	 * Getter for mqcsSuspendedTemporary attribute.
	 * @return mqcsSuspendedTemporary attribute
	 */
	public int getMqcsSuspendedTemporary() {
		return mqcsSuspendedTemporary.getValue();
	}

	/**
	 * Setter for mqcsSuspendedTemporary attribute.
	 * @param mqcsSuspendedTemporary the new value of mqcsSuspendedTemporary
	 */
	public void setMqcsSuspendedTemporary(int mqcsSuspendedTemporary) {
		this.mqcsSuspendedTemporary.setValue(mqcsSuspendedTemporary);
	}
	/**
	 * Gets the reference for attribute mqcsSuspendedUserAction.
	 * @return the mqcsSuspendedUserAction attribute reference
	 */
	public ElementaryRangeReference getMqcsSuspendedUserActionReference() {
		return mqcsSuspendedUserAction.getReference();
	}

	/**
	 * Getter for mqcsSuspendedUserAction attribute.
	 * @return mqcsSuspendedUserAction attribute
	 */
	public int getMqcsSuspendedUserAction() {
		return mqcsSuspendedUserAction.getValue();
	}

	/**
	 * Setter for mqcsSuspendedUserAction attribute.
	 * @param mqcsSuspendedUserAction the new value of mqcsSuspendedUserAction
	 */
	public void setMqcsSuspendedUserAction(int mqcsSuspendedUserAction) {
		this.mqcsSuspendedUserAction.setValue(mqcsSuspendedUserAction);
	}
	/**
	 * Gets the reference for attribute mqcsSuspended.
	 * @return the mqcsSuspended attribute reference
	 */
	public ElementaryRangeReference getMqcsSuspendedReference() {
		return mqcsSuspended.getReference();
	}

	/**
	 * Getter for mqcsSuspended attribute.
	 * @return mqcsSuspended attribute
	 */
	public int getMqcsSuspended() {
		return mqcsSuspended.getValue();
	}

	/**
	 * Setter for mqcsSuspended attribute.
	 * @param mqcsSuspended the new value of mqcsSuspended
	 */
	public void setMqcsSuspended(int mqcsSuspended) {
		this.mqcsSuspended.setValue(mqcsSuspended);
	}
	/**
	 * Gets the reference for attribute mqcsStopped.
	 * @return the mqcsStopped attribute reference
	 */
	public ElementaryRangeReference getMqcsStoppedReference() {
		return mqcsStopped.getReference();
	}

	/**
	 * Getter for mqcsStopped attribute.
	 * @return mqcsStopped attribute
	 */
	public int getMqcsStopped() {
		return mqcsStopped.getValue();
	}

	/**
	 * Setter for mqcsStopped attribute.
	 * @param mqcsStopped the new value of mqcsStopped
	 */
	public void setMqcsStopped(int mqcsStopped) {
		this.mqcsStopped.setValue(mqcsStopped);
	}
	/**
	 * Gets the reference for attribute mqrdNoReconnect.
	 * @return the mqrdNoReconnect attribute reference
	 */
	public ElementaryRangeReference getMqrdNoReconnectReference() {
		return mqrdNoReconnect.getReference();
	}

	/**
	 * Getter for mqrdNoReconnect attribute.
	 * @return mqrdNoReconnect attribute
	 */
	public int getMqrdNoReconnect() {
		return mqrdNoReconnect.getValue();
	}

	/**
	 * Setter for mqrdNoReconnect attribute.
	 * @param mqrdNoReconnect the new value of mqrdNoReconnect
	 */
	public void setMqrdNoReconnect(int mqrdNoReconnect) {
		this.mqrdNoReconnect.setValue(mqrdNoReconnect);
	}
	/**
	 * Gets the reference for attribute mqrdNoDelay.
	 * @return the mqrdNoDelay attribute reference
	 */
	public ElementaryRangeReference getMqrdNoDelayReference() {
		return mqrdNoDelay.getReference();
	}

	/**
	 * Getter for mqrdNoDelay attribute.
	 * @return mqrdNoDelay attribute
	 */
	public int getMqrdNoDelay() {
		return mqrdNoDelay.getValue();
	}

	/**
	 * Setter for mqrdNoDelay attribute.
	 * @param mqrdNoDelay the new value of mqrdNoDelay
	 */
	public void setMqrdNoDelay(int mqrdNoDelay) {
		this.mqrdNoDelay.setValue(mqrdNoDelay);
	}
}
