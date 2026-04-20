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
 * Data simplifier entity CmqvMqcbd.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqcbdStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCBD Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqcbdVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqcbdCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqcbdCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdoNone' field, <br>
 *  * Callback Options<br></p>
 * 
 * <p>About 'mqcbdoStartCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdoStopCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdoRegisterCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdoDeregisterCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdoFailIfQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdoEventCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdoMcEventCall' field, <br>
 * </p>
 * 
 * <p>About 'mqcbtMessageConsumer' field, <br>
 *  * This is the type of the Callback Function<br></p>
 * 
 * <p>About 'mqcbtEventHandler' field, <br>
 * </p>
 * 
 * <p>About 'mqcbdFullMsgLength' field, <br>
 *  * Buffer size values<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqcbd extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCBD Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqcbdStrucId = new Elementary(root,new AlphanumericType(4),"CBD ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqcbdVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcbdCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqcbdLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("156"));
	private final Elementary mqcbdCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("156"));
	
	/**
	 * * Callback Options
	 */
	private final Elementary mqcbdoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcbdoStartCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcbdoStopCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcbdoRegisterCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqcbdoDeregisterCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqcbdoFailIfQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	private final Elementary mqcbdoEventCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16384"));
	private final Elementary mqcbdoMcEventCall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32768"));
	
	/**
	 * * This is the type of the Callback Function
	 */
	private final Elementary mqcbtMessageConsumer = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcbtEventHandler = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Buffer size values
	 */
	private final Elementary mqcbdFullMsgLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * Instantiate a new CmqvMqcbd with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqcbd(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqcbd bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqcbd(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqcbdStrucId.
	 * @return the mqcbdStrucId attribute reference
	 */
	public ElementaryRangeReference getMqcbdStrucIdReference() {
		return mqcbdStrucId.getReference();
	}

	/**
	 * Getter for mqcbdStrucId attribute.
	 * @return mqcbdStrucId attribute
	 */
	public String getMqcbdStrucId() {
		return mqcbdStrucId.getValue();
	}

	/**
	 * Setter for mqcbdStrucId attribute.
	 * @param mqcbdStrucId the new value of mqcbdStrucId
	 */
	public void setMqcbdStrucId(String mqcbdStrucId) {
		this.mqcbdStrucId.setValue(mqcbdStrucId);
	}
	/**
	 * Gets the reference for attribute mqcbdVersion1.
	 * @return the mqcbdVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqcbdVersion1Reference() {
		return mqcbdVersion1.getReference();
	}

	/**
	 * Getter for mqcbdVersion1 attribute.
	 * @return mqcbdVersion1 attribute
	 */
	public int getMqcbdVersion1() {
		return mqcbdVersion1.getValue();
	}

	/**
	 * Setter for mqcbdVersion1 attribute.
	 * @param mqcbdVersion1 the new value of mqcbdVersion1
	 */
	public void setMqcbdVersion1(int mqcbdVersion1) {
		this.mqcbdVersion1.setValue(mqcbdVersion1);
	}
	/**
	 * Gets the reference for attribute mqcbdCurrentVersion.
	 * @return the mqcbdCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqcbdCurrentVersionReference() {
		return mqcbdCurrentVersion.getReference();
	}

	/**
	 * Getter for mqcbdCurrentVersion attribute.
	 * @return mqcbdCurrentVersion attribute
	 */
	public int getMqcbdCurrentVersion() {
		return mqcbdCurrentVersion.getValue();
	}

	/**
	 * Setter for mqcbdCurrentVersion attribute.
	 * @param mqcbdCurrentVersion the new value of mqcbdCurrentVersion
	 */
	public void setMqcbdCurrentVersion(int mqcbdCurrentVersion) {
		this.mqcbdCurrentVersion.setValue(mqcbdCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqcbdLength1.
	 * @return the mqcbdLength1 attribute reference
	 */
	public ElementaryRangeReference getMqcbdLength1Reference() {
		return mqcbdLength1.getReference();
	}

	/**
	 * Getter for mqcbdLength1 attribute.
	 * @return mqcbdLength1 attribute
	 */
	public int getMqcbdLength1() {
		return mqcbdLength1.getValue();
	}

	/**
	 * Setter for mqcbdLength1 attribute.
	 * @param mqcbdLength1 the new value of mqcbdLength1
	 */
	public void setMqcbdLength1(int mqcbdLength1) {
		this.mqcbdLength1.setValue(mqcbdLength1);
	}
	/**
	 * Gets the reference for attribute mqcbdCurrentLength.
	 * @return the mqcbdCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqcbdCurrentLengthReference() {
		return mqcbdCurrentLength.getReference();
	}

	/**
	 * Getter for mqcbdCurrentLength attribute.
	 * @return mqcbdCurrentLength attribute
	 */
	public int getMqcbdCurrentLength() {
		return mqcbdCurrentLength.getValue();
	}

	/**
	 * Setter for mqcbdCurrentLength attribute.
	 * @param mqcbdCurrentLength the new value of mqcbdCurrentLength
	 */
	public void setMqcbdCurrentLength(int mqcbdCurrentLength) {
		this.mqcbdCurrentLength.setValue(mqcbdCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqcbdoNone.
	 * @return the mqcbdoNone attribute reference
	 */
	public ElementaryRangeReference getMqcbdoNoneReference() {
		return mqcbdoNone.getReference();
	}

	/**
	 * Getter for mqcbdoNone attribute.
	 * @return mqcbdoNone attribute
	 */
	public int getMqcbdoNone() {
		return mqcbdoNone.getValue();
	}

	/**
	 * Setter for mqcbdoNone attribute.
	 * @param mqcbdoNone the new value of mqcbdoNone
	 */
	public void setMqcbdoNone(int mqcbdoNone) {
		this.mqcbdoNone.setValue(mqcbdoNone);
	}
	/**
	 * Gets the reference for attribute mqcbdoStartCall.
	 * @return the mqcbdoStartCall attribute reference
	 */
	public ElementaryRangeReference getMqcbdoStartCallReference() {
		return mqcbdoStartCall.getReference();
	}

	/**
	 * Getter for mqcbdoStartCall attribute.
	 * @return mqcbdoStartCall attribute
	 */
	public int getMqcbdoStartCall() {
		return mqcbdoStartCall.getValue();
	}

	/**
	 * Setter for mqcbdoStartCall attribute.
	 * @param mqcbdoStartCall the new value of mqcbdoStartCall
	 */
	public void setMqcbdoStartCall(int mqcbdoStartCall) {
		this.mqcbdoStartCall.setValue(mqcbdoStartCall);
	}
	/**
	 * Gets the reference for attribute mqcbdoStopCall.
	 * @return the mqcbdoStopCall attribute reference
	 */
	public ElementaryRangeReference getMqcbdoStopCallReference() {
		return mqcbdoStopCall.getReference();
	}

	/**
	 * Getter for mqcbdoStopCall attribute.
	 * @return mqcbdoStopCall attribute
	 */
	public int getMqcbdoStopCall() {
		return mqcbdoStopCall.getValue();
	}

	/**
	 * Setter for mqcbdoStopCall attribute.
	 * @param mqcbdoStopCall the new value of mqcbdoStopCall
	 */
	public void setMqcbdoStopCall(int mqcbdoStopCall) {
		this.mqcbdoStopCall.setValue(mqcbdoStopCall);
	}
	/**
	 * Gets the reference for attribute mqcbdoRegisterCall.
	 * @return the mqcbdoRegisterCall attribute reference
	 */
	public ElementaryRangeReference getMqcbdoRegisterCallReference() {
		return mqcbdoRegisterCall.getReference();
	}

	/**
	 * Getter for mqcbdoRegisterCall attribute.
	 * @return mqcbdoRegisterCall attribute
	 */
	public int getMqcbdoRegisterCall() {
		return mqcbdoRegisterCall.getValue();
	}

	/**
	 * Setter for mqcbdoRegisterCall attribute.
	 * @param mqcbdoRegisterCall the new value of mqcbdoRegisterCall
	 */
	public void setMqcbdoRegisterCall(int mqcbdoRegisterCall) {
		this.mqcbdoRegisterCall.setValue(mqcbdoRegisterCall);
	}
	/**
	 * Gets the reference for attribute mqcbdoDeregisterCall.
	 * @return the mqcbdoDeregisterCall attribute reference
	 */
	public ElementaryRangeReference getMqcbdoDeregisterCallReference() {
		return mqcbdoDeregisterCall.getReference();
	}

	/**
	 * Getter for mqcbdoDeregisterCall attribute.
	 * @return mqcbdoDeregisterCall attribute
	 */
	public int getMqcbdoDeregisterCall() {
		return mqcbdoDeregisterCall.getValue();
	}

	/**
	 * Setter for mqcbdoDeregisterCall attribute.
	 * @param mqcbdoDeregisterCall the new value of mqcbdoDeregisterCall
	 */
	public void setMqcbdoDeregisterCall(int mqcbdoDeregisterCall) {
		this.mqcbdoDeregisterCall.setValue(mqcbdoDeregisterCall);
	}
	/**
	 * Gets the reference for attribute mqcbdoFailIfQuiescing.
	 * @return the mqcbdoFailIfQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqcbdoFailIfQuiescingReference() {
		return mqcbdoFailIfQuiescing.getReference();
	}

	/**
	 * Getter for mqcbdoFailIfQuiescing attribute.
	 * @return mqcbdoFailIfQuiescing attribute
	 */
	public int getMqcbdoFailIfQuiescing() {
		return mqcbdoFailIfQuiescing.getValue();
	}

	/**
	 * Setter for mqcbdoFailIfQuiescing attribute.
	 * @param mqcbdoFailIfQuiescing the new value of mqcbdoFailIfQuiescing
	 */
	public void setMqcbdoFailIfQuiescing(int mqcbdoFailIfQuiescing) {
		this.mqcbdoFailIfQuiescing.setValue(mqcbdoFailIfQuiescing);
	}
	/**
	 * Gets the reference for attribute mqcbdoEventCall.
	 * @return the mqcbdoEventCall attribute reference
	 */
	public ElementaryRangeReference getMqcbdoEventCallReference() {
		return mqcbdoEventCall.getReference();
	}

	/**
	 * Getter for mqcbdoEventCall attribute.
	 * @return mqcbdoEventCall attribute
	 */
	public int getMqcbdoEventCall() {
		return mqcbdoEventCall.getValue();
	}

	/**
	 * Setter for mqcbdoEventCall attribute.
	 * @param mqcbdoEventCall the new value of mqcbdoEventCall
	 */
	public void setMqcbdoEventCall(int mqcbdoEventCall) {
		this.mqcbdoEventCall.setValue(mqcbdoEventCall);
	}
	/**
	 * Gets the reference for attribute mqcbdoMcEventCall.
	 * @return the mqcbdoMcEventCall attribute reference
	 */
	public ElementaryRangeReference getMqcbdoMcEventCallReference() {
		return mqcbdoMcEventCall.getReference();
	}

	/**
	 * Getter for mqcbdoMcEventCall attribute.
	 * @return mqcbdoMcEventCall attribute
	 */
	public int getMqcbdoMcEventCall() {
		return mqcbdoMcEventCall.getValue();
	}

	/**
	 * Setter for mqcbdoMcEventCall attribute.
	 * @param mqcbdoMcEventCall the new value of mqcbdoMcEventCall
	 */
	public void setMqcbdoMcEventCall(int mqcbdoMcEventCall) {
		this.mqcbdoMcEventCall.setValue(mqcbdoMcEventCall);
	}
	/**
	 * Gets the reference for attribute mqcbtMessageConsumer.
	 * @return the mqcbtMessageConsumer attribute reference
	 */
	public ElementaryRangeReference getMqcbtMessageConsumerReference() {
		return mqcbtMessageConsumer.getReference();
	}

	/**
	 * Getter for mqcbtMessageConsumer attribute.
	 * @return mqcbtMessageConsumer attribute
	 */
	public int getMqcbtMessageConsumer() {
		return mqcbtMessageConsumer.getValue();
	}

	/**
	 * Setter for mqcbtMessageConsumer attribute.
	 * @param mqcbtMessageConsumer the new value of mqcbtMessageConsumer
	 */
	public void setMqcbtMessageConsumer(int mqcbtMessageConsumer) {
		this.mqcbtMessageConsumer.setValue(mqcbtMessageConsumer);
	}
	/**
	 * Gets the reference for attribute mqcbtEventHandler.
	 * @return the mqcbtEventHandler attribute reference
	 */
	public ElementaryRangeReference getMqcbtEventHandlerReference() {
		return mqcbtEventHandler.getReference();
	}

	/**
	 * Getter for mqcbtEventHandler attribute.
	 * @return mqcbtEventHandler attribute
	 */
	public int getMqcbtEventHandler() {
		return mqcbtEventHandler.getValue();
	}

	/**
	 * Setter for mqcbtEventHandler attribute.
	 * @param mqcbtEventHandler the new value of mqcbtEventHandler
	 */
	public void setMqcbtEventHandler(int mqcbtEventHandler) {
		this.mqcbtEventHandler.setValue(mqcbtEventHandler);
	}
	/**
	 * Gets the reference for attribute mqcbdFullMsgLength.
	 * @return the mqcbdFullMsgLength attribute reference
	 */
	public ElementaryRangeReference getMqcbdFullMsgLengthReference() {
		return mqcbdFullMsgLength.getReference();
	}

	/**
	 * Getter for mqcbdFullMsgLength attribute.
	 * @return mqcbdFullMsgLength attribute
	 */
	public int getMqcbdFullMsgLength() {
		return mqcbdFullMsgLength.getValue();
	}

	/**
	 * Setter for mqcbdFullMsgLength attribute.
	 * @param mqcbdFullMsgLength the new value of mqcbdFullMsgLength
	 */
	public void setMqcbdFullMsgLength(int mqcbdFullMsgLength) {
		this.mqcbdFullMsgLength.setValue(mqcbdFullMsgLength);
	}
}
