package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqqt.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqqtLocal' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to Queue Attributes<br>
 *  ****************************************************************<br>
 *  * Queue Types<br></p>
 * 
 * <p>About 'mqqtModel' field, <br>
 * </p>
 * 
 * <p>About 'mqqtAlias' field, <br>
 * </p>
 * 
 * <p>About 'mqqtRemote' field, <br>
 * </p>
 * 
 * <p>About 'mqqtCluster' field, <br>
 * </p>
 * 
 * <p>About 'mqcqtLocalQ' field, <br>
 *  * Cluster Queue Types<br></p>
 * 
 * <p>About 'mqcqtAliasQ' field, <br>
 * </p>
 * 
 * <p>About 'mqcqtRemoteQ' field, <br>
 * </p>
 * 
 * <p>About 'mqcqtQMgrAlias' field, <br>
 * </p>
 * 
 * <p>About 'mqqtAll' field, <br>
 *  * Extended Queue Types<br></p>
 * 
 * <p>About 'mqqdtPredefined' field, <br>
 *  * Queue Definition Types<br></p>
 * 
 * <p>About 'mqqdtPermanentDynamic' field, <br>
 * </p>
 * 
 * <p>About 'mqqdtTemporaryDynamic' field, <br>
 * </p>
 * 
 * <p>About 'mqqdtSharedDynamic' field, <br>
 * </p>
 * 
 * <p>About 'mqqaGetInhibited' field, <br>
 *  * Inhibit Get Values<br></p>
 * 
 * <p>About 'mqqaGetAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqqaPutInhibited' field, <br>
 *  * Inhibit Put Values<br></p>
 * 
 * <p>About 'mqqaPutAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqqaShareable' field, <br>
 *  * Queue Shareability<br></p>
 * 
 * <p>About 'mqqaNotShareable' field, <br>
 * </p>
 * 
 * <p>About 'mqqaBackoutHardened' field, <br>
 *  * Back-Out Hardening<br></p>
 * 
 * <p>About 'mqqaBackoutNotHardened' field, <br>
 * </p>
 * 
 * <p>About 'mqmdsPriority' field, <br>
 *  * Message Delivery Sequence<br></p>
 * 
 * <p>About 'mqmdsFifo' field, <br>
 * </p>
 * 
 * <p>About 'mqnpmClassNormal' field, <br>
 *  * Nonpersistent Message Class<br></p>
 * 
 * <p>About 'mqnpmClassHigh' field, <br>
 * </p>
 * 
 * <p>About 'mqtcOff' field, <br>
 *  * Trigger Controls<br></p>
 * 
 * <p>About 'mqtcOn' field, <br>
 * </p>
 * 
 * <p>About 'mqttNone' field, <br>
 *  * Trigger Types<br></p>
 * 
 * <p>About 'mqttFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqttEvery' field, <br>
 * </p>
 * 
 * <p>About 'mqttDepth' field, <br>
 * </p>
 * 
 * <p>About 'mqtriggerRestartNo' field, <br>
 *  * Trigger Restart<br></p>
 * 
 * <p>About 'mqtriggerRestartYes' field, <br>
 * </p>
 * 
 * <p>About 'mqusNormal' field, <br>
 *  * Queue Usages<br></p>
 * 
 * <p>About 'mqusTransmission' field, <br>
 * </p>
 * 
 * <p>About 'mqdlSupported' field, <br>
 *  * Distribution Lists<br></p>
 * 
 * <p>About 'mqdlNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqitNone' field, <br>
 *  * Index Types<br></p>
 * 
 * <p>About 'mqitMsgId' field, <br>
 * </p>
 * 
 * <p>About 'mqitCorrelId' field, <br>
 * </p>
 * 
 * <p>About 'mqitMsgToken' field, <br>
 * </p>
 * 
 * <p>About 'mqitGroupId' field, <br>
 * </p>
 * 
 * <p>About 'mqbndBindOnOpen' field, <br>
 *  * Default Bindings<br></p>
 * 
 * <p>About 'mqbndBindNotFixed' field, <br>
 * </p>
 * 
 * <p>About 'mqbndBindOnGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqqsgdAll' field, <br>
 *  * Queue Sharing Group Dispositions<br></p>
 * 
 * <p>About 'mqqsgdQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqqsgdCopy' field, <br>
 * </p>
 * 
 * <p>About 'mqqsgdShared' field, <br>
 * </p>
 * 
 * <p>About 'mqqsgdGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqqsgdPrivate' field, <br>
 * </p>
 * 
 * <p>About 'mqqsgdLive' field, <br>
 * </p>
 * 
 * <p>About 'mqreorgDisabled' field, <br>
 *  * Reorganization Controls<br></p>
 * 
 * <p>About 'mqreorgEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqqfsDefault' field, <br>
 *  * Max queue file size values<br></p>
 * 
 * <p>About 'mqreadaNo' field, <br>
 *  * Read Ahead Values<br></p>
 * 
 * <p>About 'mqreadaYes' field, <br>
 * </p>
 * 
 * <p>About 'mqreadaDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqreadaInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqreadaBacklog' field, <br>
 * </p>
 * 
 * <p>About 'mqpropCompatibility' field, <br>
 *  * Queue and Channel Property Control Values<br></p>
 * 
 * <p>About 'mqpropNone' field, <br>
 * </p>
 * 
 * <p>About 'mqpropAll' field, <br>
 * </p>
 * 
 * <p>About 'mqpropForceMqrfh2' field, <br>
 * </p>
 * 
 * <p>About 'mqpropV6compat' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqqt extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to Queue Attributes
	 * ****************************************************************
	 * * Queue Types
	 */
	private final Elementary mqqtLocal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqtModel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqqtAlias = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqqtRemote = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqqtCluster = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	
	/**
	 * * Cluster Queue Types
	 */
	private final Elementary mqcqtLocalQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcqtAliasQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcqtRemoteQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqcqtQMgrAlias = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Extended Queue Types
	 */
	private final Elementary mqqtAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1001"));
	
	/**
	 * * Queue Definition Types
	 */
	private final Elementary mqqdtPredefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqdtPermanentDynamic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqqdtTemporaryDynamic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqqdtSharedDynamic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Inhibit Get Values
	 */
	private final Elementary mqqaGetInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqaGetAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Inhibit Put Values
	 */
	private final Elementary mqqaPutInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqaPutAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Queue Shareability
	 */
	private final Elementary mqqaShareable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqaNotShareable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Back-Out Hardening
	 */
	private final Elementary mqqaBackoutHardened = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqaBackoutNotHardened = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Message Delivery Sequence
	 */
	private final Elementary mqmdsPriority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmdsFifo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Nonpersistent Message Class
	 */
	private final Elementary mqnpmClassNormal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqnpmClassHigh = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("10"));
	
	/**
	 * * Trigger Controls
	 */
	private final Elementary mqtcOff = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtcOn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Trigger Types
	 */
	private final Elementary mqttNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqttFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqttEvery = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqttDepth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * Trigger Restart
	 */
	private final Elementary mqtriggerRestartNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtriggerRestartYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Queue Usages
	 */
	private final Elementary mqusNormal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqusTransmission = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Distribution Lists
	 */
	private final Elementary mqdlSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdlNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Index Types
	 */
	private final Elementary mqitNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqitMsgId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqitCorrelId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqitMsgToken = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqitGroupId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	
	/**
	 * * Default Bindings
	 */
	private final Elementary mqbndBindOnOpen = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqbndBindNotFixed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqbndBindOnGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Queue Sharing Group Dispositions
	 */
	private final Elementary mqqsgdAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqqsgdQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqqsgdCopy = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqsgdShared = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqqsgdGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqqsgdPrivate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqqsgdLive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	
	/**
	 * * Reorganization Controls
	 */
	private final Elementary mqreorgDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqreorgEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Max queue file size values
	 */
	private final Elementary mqqfsDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Read Ahead Values
	 */
	private final Elementary mqreadaNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqreadaYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqreadaDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqreadaInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqreadaBacklog = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Queue and Channel Property Control Values
	 */
	private final Elementary mqpropCompatibility = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqpropNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqpropAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqpropForceMqrfh2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqpropV6compat = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * Instantiate a new CmqvMqqt with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqqt(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqqt bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqqt(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqqtLocal.
	 * @return the mqqtLocal attribute reference
	 */
	public ElementaryRangeReference getMqqtLocalReference() {
		return mqqtLocal.getReference();
	}

	/**
	 * Getter for mqqtLocal attribute.
	 * @return mqqtLocal attribute
	 */
	public int getMqqtLocal() {
		return mqqtLocal.getValue();
	}

	/**
	 * Setter for mqqtLocal attribute.
	 * @param mqqtLocal the new value of mqqtLocal
	 */
	public void setMqqtLocal(int mqqtLocal) {
		this.mqqtLocal.setValue(mqqtLocal);
	}
	/**
	 * Gets the reference for attribute mqqtModel.
	 * @return the mqqtModel attribute reference
	 */
	public ElementaryRangeReference getMqqtModelReference() {
		return mqqtModel.getReference();
	}

	/**
	 * Getter for mqqtModel attribute.
	 * @return mqqtModel attribute
	 */
	public int getMqqtModel() {
		return mqqtModel.getValue();
	}

	/**
	 * Setter for mqqtModel attribute.
	 * @param mqqtModel the new value of mqqtModel
	 */
	public void setMqqtModel(int mqqtModel) {
		this.mqqtModel.setValue(mqqtModel);
	}
	/**
	 * Gets the reference for attribute mqqtAlias.
	 * @return the mqqtAlias attribute reference
	 */
	public ElementaryRangeReference getMqqtAliasReference() {
		return mqqtAlias.getReference();
	}

	/**
	 * Getter for mqqtAlias attribute.
	 * @return mqqtAlias attribute
	 */
	public int getMqqtAlias() {
		return mqqtAlias.getValue();
	}

	/**
	 * Setter for mqqtAlias attribute.
	 * @param mqqtAlias the new value of mqqtAlias
	 */
	public void setMqqtAlias(int mqqtAlias) {
		this.mqqtAlias.setValue(mqqtAlias);
	}
	/**
	 * Gets the reference for attribute mqqtRemote.
	 * @return the mqqtRemote attribute reference
	 */
	public ElementaryRangeReference getMqqtRemoteReference() {
		return mqqtRemote.getReference();
	}

	/**
	 * Getter for mqqtRemote attribute.
	 * @return mqqtRemote attribute
	 */
	public int getMqqtRemote() {
		return mqqtRemote.getValue();
	}

	/**
	 * Setter for mqqtRemote attribute.
	 * @param mqqtRemote the new value of mqqtRemote
	 */
	public void setMqqtRemote(int mqqtRemote) {
		this.mqqtRemote.setValue(mqqtRemote);
	}
	/**
	 * Gets the reference for attribute mqqtCluster.
	 * @return the mqqtCluster attribute reference
	 */
	public ElementaryRangeReference getMqqtClusterReference() {
		return mqqtCluster.getReference();
	}

	/**
	 * Getter for mqqtCluster attribute.
	 * @return mqqtCluster attribute
	 */
	public int getMqqtCluster() {
		return mqqtCluster.getValue();
	}

	/**
	 * Setter for mqqtCluster attribute.
	 * @param mqqtCluster the new value of mqqtCluster
	 */
	public void setMqqtCluster(int mqqtCluster) {
		this.mqqtCluster.setValue(mqqtCluster);
	}
	/**
	 * Gets the reference for attribute mqcqtLocalQ.
	 * @return the mqcqtLocalQ attribute reference
	 */
	public ElementaryRangeReference getMqcqtLocalQReference() {
		return mqcqtLocalQ.getReference();
	}

	/**
	 * Getter for mqcqtLocalQ attribute.
	 * @return mqcqtLocalQ attribute
	 */
	public int getMqcqtLocalQ() {
		return mqcqtLocalQ.getValue();
	}

	/**
	 * Setter for mqcqtLocalQ attribute.
	 * @param mqcqtLocalQ the new value of mqcqtLocalQ
	 */
	public void setMqcqtLocalQ(int mqcqtLocalQ) {
		this.mqcqtLocalQ.setValue(mqcqtLocalQ);
	}
	/**
	 * Gets the reference for attribute mqcqtAliasQ.
	 * @return the mqcqtAliasQ attribute reference
	 */
	public ElementaryRangeReference getMqcqtAliasQReference() {
		return mqcqtAliasQ.getReference();
	}

	/**
	 * Getter for mqcqtAliasQ attribute.
	 * @return mqcqtAliasQ attribute
	 */
	public int getMqcqtAliasQ() {
		return mqcqtAliasQ.getValue();
	}

	/**
	 * Setter for mqcqtAliasQ attribute.
	 * @param mqcqtAliasQ the new value of mqcqtAliasQ
	 */
	public void setMqcqtAliasQ(int mqcqtAliasQ) {
		this.mqcqtAliasQ.setValue(mqcqtAliasQ);
	}
	/**
	 * Gets the reference for attribute mqcqtRemoteQ.
	 * @return the mqcqtRemoteQ attribute reference
	 */
	public ElementaryRangeReference getMqcqtRemoteQReference() {
		return mqcqtRemoteQ.getReference();
	}

	/**
	 * Getter for mqcqtRemoteQ attribute.
	 * @return mqcqtRemoteQ attribute
	 */
	public int getMqcqtRemoteQ() {
		return mqcqtRemoteQ.getValue();
	}

	/**
	 * Setter for mqcqtRemoteQ attribute.
	 * @param mqcqtRemoteQ the new value of mqcqtRemoteQ
	 */
	public void setMqcqtRemoteQ(int mqcqtRemoteQ) {
		this.mqcqtRemoteQ.setValue(mqcqtRemoteQ);
	}
	/**
	 * Gets the reference for attribute mqcqtQMgrAlias.
	 * @return the mqcqtQMgrAlias attribute reference
	 */
	public ElementaryRangeReference getMqcqtQMgrAliasReference() {
		return mqcqtQMgrAlias.getReference();
	}

	/**
	 * Getter for mqcqtQMgrAlias attribute.
	 * @return mqcqtQMgrAlias attribute
	 */
	public int getMqcqtQMgrAlias() {
		return mqcqtQMgrAlias.getValue();
	}

	/**
	 * Setter for mqcqtQMgrAlias attribute.
	 * @param mqcqtQMgrAlias the new value of mqcqtQMgrAlias
	 */
	public void setMqcqtQMgrAlias(int mqcqtQMgrAlias) {
		this.mqcqtQMgrAlias.setValue(mqcqtQMgrAlias);
	}
	/**
	 * Gets the reference for attribute mqqtAll.
	 * @return the mqqtAll attribute reference
	 */
	public ElementaryRangeReference getMqqtAllReference() {
		return mqqtAll.getReference();
	}

	/**
	 * Getter for mqqtAll attribute.
	 * @return mqqtAll attribute
	 */
	public int getMqqtAll() {
		return mqqtAll.getValue();
	}

	/**
	 * Setter for mqqtAll attribute.
	 * @param mqqtAll the new value of mqqtAll
	 */
	public void setMqqtAll(int mqqtAll) {
		this.mqqtAll.setValue(mqqtAll);
	}
	/**
	 * Gets the reference for attribute mqqdtPredefined.
	 * @return the mqqdtPredefined attribute reference
	 */
	public ElementaryRangeReference getMqqdtPredefinedReference() {
		return mqqdtPredefined.getReference();
	}

	/**
	 * Getter for mqqdtPredefined attribute.
	 * @return mqqdtPredefined attribute
	 */
	public int getMqqdtPredefined() {
		return mqqdtPredefined.getValue();
	}

	/**
	 * Setter for mqqdtPredefined attribute.
	 * @param mqqdtPredefined the new value of mqqdtPredefined
	 */
	public void setMqqdtPredefined(int mqqdtPredefined) {
		this.mqqdtPredefined.setValue(mqqdtPredefined);
	}
	/**
	 * Gets the reference for attribute mqqdtPermanentDynamic.
	 * @return the mqqdtPermanentDynamic attribute reference
	 */
	public ElementaryRangeReference getMqqdtPermanentDynamicReference() {
		return mqqdtPermanentDynamic.getReference();
	}

	/**
	 * Getter for mqqdtPermanentDynamic attribute.
	 * @return mqqdtPermanentDynamic attribute
	 */
	public int getMqqdtPermanentDynamic() {
		return mqqdtPermanentDynamic.getValue();
	}

	/**
	 * Setter for mqqdtPermanentDynamic attribute.
	 * @param mqqdtPermanentDynamic the new value of mqqdtPermanentDynamic
	 */
	public void setMqqdtPermanentDynamic(int mqqdtPermanentDynamic) {
		this.mqqdtPermanentDynamic.setValue(mqqdtPermanentDynamic);
	}
	/**
	 * Gets the reference for attribute mqqdtTemporaryDynamic.
	 * @return the mqqdtTemporaryDynamic attribute reference
	 */
	public ElementaryRangeReference getMqqdtTemporaryDynamicReference() {
		return mqqdtTemporaryDynamic.getReference();
	}

	/**
	 * Getter for mqqdtTemporaryDynamic attribute.
	 * @return mqqdtTemporaryDynamic attribute
	 */
	public int getMqqdtTemporaryDynamic() {
		return mqqdtTemporaryDynamic.getValue();
	}

	/**
	 * Setter for mqqdtTemporaryDynamic attribute.
	 * @param mqqdtTemporaryDynamic the new value of mqqdtTemporaryDynamic
	 */
	public void setMqqdtTemporaryDynamic(int mqqdtTemporaryDynamic) {
		this.mqqdtTemporaryDynamic.setValue(mqqdtTemporaryDynamic);
	}
	/**
	 * Gets the reference for attribute mqqdtSharedDynamic.
	 * @return the mqqdtSharedDynamic attribute reference
	 */
	public ElementaryRangeReference getMqqdtSharedDynamicReference() {
		return mqqdtSharedDynamic.getReference();
	}

	/**
	 * Getter for mqqdtSharedDynamic attribute.
	 * @return mqqdtSharedDynamic attribute
	 */
	public int getMqqdtSharedDynamic() {
		return mqqdtSharedDynamic.getValue();
	}

	/**
	 * Setter for mqqdtSharedDynamic attribute.
	 * @param mqqdtSharedDynamic the new value of mqqdtSharedDynamic
	 */
	public void setMqqdtSharedDynamic(int mqqdtSharedDynamic) {
		this.mqqdtSharedDynamic.setValue(mqqdtSharedDynamic);
	}
	/**
	 * Gets the reference for attribute mqqaGetInhibited.
	 * @return the mqqaGetInhibited attribute reference
	 */
	public ElementaryRangeReference getMqqaGetInhibitedReference() {
		return mqqaGetInhibited.getReference();
	}

	/**
	 * Getter for mqqaGetInhibited attribute.
	 * @return mqqaGetInhibited attribute
	 */
	public int getMqqaGetInhibited() {
		return mqqaGetInhibited.getValue();
	}

	/**
	 * Setter for mqqaGetInhibited attribute.
	 * @param mqqaGetInhibited the new value of mqqaGetInhibited
	 */
	public void setMqqaGetInhibited(int mqqaGetInhibited) {
		this.mqqaGetInhibited.setValue(mqqaGetInhibited);
	}
	/**
	 * Gets the reference for attribute mqqaGetAllowed.
	 * @return the mqqaGetAllowed attribute reference
	 */
	public ElementaryRangeReference getMqqaGetAllowedReference() {
		return mqqaGetAllowed.getReference();
	}

	/**
	 * Getter for mqqaGetAllowed attribute.
	 * @return mqqaGetAllowed attribute
	 */
	public int getMqqaGetAllowed() {
		return mqqaGetAllowed.getValue();
	}

	/**
	 * Setter for mqqaGetAllowed attribute.
	 * @param mqqaGetAllowed the new value of mqqaGetAllowed
	 */
	public void setMqqaGetAllowed(int mqqaGetAllowed) {
		this.mqqaGetAllowed.setValue(mqqaGetAllowed);
	}
	/**
	 * Gets the reference for attribute mqqaPutInhibited.
	 * @return the mqqaPutInhibited attribute reference
	 */
	public ElementaryRangeReference getMqqaPutInhibitedReference() {
		return mqqaPutInhibited.getReference();
	}

	/**
	 * Getter for mqqaPutInhibited attribute.
	 * @return mqqaPutInhibited attribute
	 */
	public int getMqqaPutInhibited() {
		return mqqaPutInhibited.getValue();
	}

	/**
	 * Setter for mqqaPutInhibited attribute.
	 * @param mqqaPutInhibited the new value of mqqaPutInhibited
	 */
	public void setMqqaPutInhibited(int mqqaPutInhibited) {
		this.mqqaPutInhibited.setValue(mqqaPutInhibited);
	}
	/**
	 * Gets the reference for attribute mqqaPutAllowed.
	 * @return the mqqaPutAllowed attribute reference
	 */
	public ElementaryRangeReference getMqqaPutAllowedReference() {
		return mqqaPutAllowed.getReference();
	}

	/**
	 * Getter for mqqaPutAllowed attribute.
	 * @return mqqaPutAllowed attribute
	 */
	public int getMqqaPutAllowed() {
		return mqqaPutAllowed.getValue();
	}

	/**
	 * Setter for mqqaPutAllowed attribute.
	 * @param mqqaPutAllowed the new value of mqqaPutAllowed
	 */
	public void setMqqaPutAllowed(int mqqaPutAllowed) {
		this.mqqaPutAllowed.setValue(mqqaPutAllowed);
	}
	/**
	 * Gets the reference for attribute mqqaShareable.
	 * @return the mqqaShareable attribute reference
	 */
	public ElementaryRangeReference getMqqaShareableReference() {
		return mqqaShareable.getReference();
	}

	/**
	 * Getter for mqqaShareable attribute.
	 * @return mqqaShareable attribute
	 */
	public int getMqqaShareable() {
		return mqqaShareable.getValue();
	}

	/**
	 * Setter for mqqaShareable attribute.
	 * @param mqqaShareable the new value of mqqaShareable
	 */
	public void setMqqaShareable(int mqqaShareable) {
		this.mqqaShareable.setValue(mqqaShareable);
	}
	/**
	 * Gets the reference for attribute mqqaNotShareable.
	 * @return the mqqaNotShareable attribute reference
	 */
	public ElementaryRangeReference getMqqaNotShareableReference() {
		return mqqaNotShareable.getReference();
	}

	/**
	 * Getter for mqqaNotShareable attribute.
	 * @return mqqaNotShareable attribute
	 */
	public int getMqqaNotShareable() {
		return mqqaNotShareable.getValue();
	}

	/**
	 * Setter for mqqaNotShareable attribute.
	 * @param mqqaNotShareable the new value of mqqaNotShareable
	 */
	public void setMqqaNotShareable(int mqqaNotShareable) {
		this.mqqaNotShareable.setValue(mqqaNotShareable);
	}
	/**
	 * Gets the reference for attribute mqqaBackoutHardened.
	 * @return the mqqaBackoutHardened attribute reference
	 */
	public ElementaryRangeReference getMqqaBackoutHardenedReference() {
		return mqqaBackoutHardened.getReference();
	}

	/**
	 * Getter for mqqaBackoutHardened attribute.
	 * @return mqqaBackoutHardened attribute
	 */
	public int getMqqaBackoutHardened() {
		return mqqaBackoutHardened.getValue();
	}

	/**
	 * Setter for mqqaBackoutHardened attribute.
	 * @param mqqaBackoutHardened the new value of mqqaBackoutHardened
	 */
	public void setMqqaBackoutHardened(int mqqaBackoutHardened) {
		this.mqqaBackoutHardened.setValue(mqqaBackoutHardened);
	}
	/**
	 * Gets the reference for attribute mqqaBackoutNotHardened.
	 * @return the mqqaBackoutNotHardened attribute reference
	 */
	public ElementaryRangeReference getMqqaBackoutNotHardenedReference() {
		return mqqaBackoutNotHardened.getReference();
	}

	/**
	 * Getter for mqqaBackoutNotHardened attribute.
	 * @return mqqaBackoutNotHardened attribute
	 */
	public int getMqqaBackoutNotHardened() {
		return mqqaBackoutNotHardened.getValue();
	}

	/**
	 * Setter for mqqaBackoutNotHardened attribute.
	 * @param mqqaBackoutNotHardened the new value of mqqaBackoutNotHardened
	 */
	public void setMqqaBackoutNotHardened(int mqqaBackoutNotHardened) {
		this.mqqaBackoutNotHardened.setValue(mqqaBackoutNotHardened);
	}
	/**
	 * Gets the reference for attribute mqmdsPriority.
	 * @return the mqmdsPriority attribute reference
	 */
	public ElementaryRangeReference getMqmdsPriorityReference() {
		return mqmdsPriority.getReference();
	}

	/**
	 * Getter for mqmdsPriority attribute.
	 * @return mqmdsPriority attribute
	 */
	public int getMqmdsPriority() {
		return mqmdsPriority.getValue();
	}

	/**
	 * Setter for mqmdsPriority attribute.
	 * @param mqmdsPriority the new value of mqmdsPriority
	 */
	public void setMqmdsPriority(int mqmdsPriority) {
		this.mqmdsPriority.setValue(mqmdsPriority);
	}
	/**
	 * Gets the reference for attribute mqmdsFifo.
	 * @return the mqmdsFifo attribute reference
	 */
	public ElementaryRangeReference getMqmdsFifoReference() {
		return mqmdsFifo.getReference();
	}

	/**
	 * Getter for mqmdsFifo attribute.
	 * @return mqmdsFifo attribute
	 */
	public int getMqmdsFifo() {
		return mqmdsFifo.getValue();
	}

	/**
	 * Setter for mqmdsFifo attribute.
	 * @param mqmdsFifo the new value of mqmdsFifo
	 */
	public void setMqmdsFifo(int mqmdsFifo) {
		this.mqmdsFifo.setValue(mqmdsFifo);
	}
	/**
	 * Gets the reference for attribute mqnpmClassNormal.
	 * @return the mqnpmClassNormal attribute reference
	 */
	public ElementaryRangeReference getMqnpmClassNormalReference() {
		return mqnpmClassNormal.getReference();
	}

	/**
	 * Getter for mqnpmClassNormal attribute.
	 * @return mqnpmClassNormal attribute
	 */
	public int getMqnpmClassNormal() {
		return mqnpmClassNormal.getValue();
	}

	/**
	 * Setter for mqnpmClassNormal attribute.
	 * @param mqnpmClassNormal the new value of mqnpmClassNormal
	 */
	public void setMqnpmClassNormal(int mqnpmClassNormal) {
		this.mqnpmClassNormal.setValue(mqnpmClassNormal);
	}
	/**
	 * Gets the reference for attribute mqnpmClassHigh.
	 * @return the mqnpmClassHigh attribute reference
	 */
	public ElementaryRangeReference getMqnpmClassHighReference() {
		return mqnpmClassHigh.getReference();
	}

	/**
	 * Getter for mqnpmClassHigh attribute.
	 * @return mqnpmClassHigh attribute
	 */
	public int getMqnpmClassHigh() {
		return mqnpmClassHigh.getValue();
	}

	/**
	 * Setter for mqnpmClassHigh attribute.
	 * @param mqnpmClassHigh the new value of mqnpmClassHigh
	 */
	public void setMqnpmClassHigh(int mqnpmClassHigh) {
		this.mqnpmClassHigh.setValue(mqnpmClassHigh);
	}
	/**
	 * Gets the reference for attribute mqtcOff.
	 * @return the mqtcOff attribute reference
	 */
	public ElementaryRangeReference getMqtcOffReference() {
		return mqtcOff.getReference();
	}

	/**
	 * Getter for mqtcOff attribute.
	 * @return mqtcOff attribute
	 */
	public int getMqtcOff() {
		return mqtcOff.getValue();
	}

	/**
	 * Setter for mqtcOff attribute.
	 * @param mqtcOff the new value of mqtcOff
	 */
	public void setMqtcOff(int mqtcOff) {
		this.mqtcOff.setValue(mqtcOff);
	}
	/**
	 * Gets the reference for attribute mqtcOn.
	 * @return the mqtcOn attribute reference
	 */
	public ElementaryRangeReference getMqtcOnReference() {
		return mqtcOn.getReference();
	}

	/**
	 * Getter for mqtcOn attribute.
	 * @return mqtcOn attribute
	 */
	public int getMqtcOn() {
		return mqtcOn.getValue();
	}

	/**
	 * Setter for mqtcOn attribute.
	 * @param mqtcOn the new value of mqtcOn
	 */
	public void setMqtcOn(int mqtcOn) {
		this.mqtcOn.setValue(mqtcOn);
	}
	/**
	 * Gets the reference for attribute mqttNone.
	 * @return the mqttNone attribute reference
	 */
	public ElementaryRangeReference getMqttNoneReference() {
		return mqttNone.getReference();
	}

	/**
	 * Getter for mqttNone attribute.
	 * @return mqttNone attribute
	 */
	public int getMqttNone() {
		return mqttNone.getValue();
	}

	/**
	 * Setter for mqttNone attribute.
	 * @param mqttNone the new value of mqttNone
	 */
	public void setMqttNone(int mqttNone) {
		this.mqttNone.setValue(mqttNone);
	}
	/**
	 * Gets the reference for attribute mqttFirst.
	 * @return the mqttFirst attribute reference
	 */
	public ElementaryRangeReference getMqttFirstReference() {
		return mqttFirst.getReference();
	}

	/**
	 * Getter for mqttFirst attribute.
	 * @return mqttFirst attribute
	 */
	public int getMqttFirst() {
		return mqttFirst.getValue();
	}

	/**
	 * Setter for mqttFirst attribute.
	 * @param mqttFirst the new value of mqttFirst
	 */
	public void setMqttFirst(int mqttFirst) {
		this.mqttFirst.setValue(mqttFirst);
	}
	/**
	 * Gets the reference for attribute mqttEvery.
	 * @return the mqttEvery attribute reference
	 */
	public ElementaryRangeReference getMqttEveryReference() {
		return mqttEvery.getReference();
	}

	/**
	 * Getter for mqttEvery attribute.
	 * @return mqttEvery attribute
	 */
	public int getMqttEvery() {
		return mqttEvery.getValue();
	}

	/**
	 * Setter for mqttEvery attribute.
	 * @param mqttEvery the new value of mqttEvery
	 */
	public void setMqttEvery(int mqttEvery) {
		this.mqttEvery.setValue(mqttEvery);
	}
	/**
	 * Gets the reference for attribute mqttDepth.
	 * @return the mqttDepth attribute reference
	 */
	public ElementaryRangeReference getMqttDepthReference() {
		return mqttDepth.getReference();
	}

	/**
	 * Getter for mqttDepth attribute.
	 * @return mqttDepth attribute
	 */
	public int getMqttDepth() {
		return mqttDepth.getValue();
	}

	/**
	 * Setter for mqttDepth attribute.
	 * @param mqttDepth the new value of mqttDepth
	 */
	public void setMqttDepth(int mqttDepth) {
		this.mqttDepth.setValue(mqttDepth);
	}
	/**
	 * Gets the reference for attribute mqtriggerRestartNo.
	 * @return the mqtriggerRestartNo attribute reference
	 */
	public ElementaryRangeReference getMqtriggerRestartNoReference() {
		return mqtriggerRestartNo.getReference();
	}

	/**
	 * Getter for mqtriggerRestartNo attribute.
	 * @return mqtriggerRestartNo attribute
	 */
	public int getMqtriggerRestartNo() {
		return mqtriggerRestartNo.getValue();
	}

	/**
	 * Setter for mqtriggerRestartNo attribute.
	 * @param mqtriggerRestartNo the new value of mqtriggerRestartNo
	 */
	public void setMqtriggerRestartNo(int mqtriggerRestartNo) {
		this.mqtriggerRestartNo.setValue(mqtriggerRestartNo);
	}
	/**
	 * Gets the reference for attribute mqtriggerRestartYes.
	 * @return the mqtriggerRestartYes attribute reference
	 */
	public ElementaryRangeReference getMqtriggerRestartYesReference() {
		return mqtriggerRestartYes.getReference();
	}

	/**
	 * Getter for mqtriggerRestartYes attribute.
	 * @return mqtriggerRestartYes attribute
	 */
	public int getMqtriggerRestartYes() {
		return mqtriggerRestartYes.getValue();
	}

	/**
	 * Setter for mqtriggerRestartYes attribute.
	 * @param mqtriggerRestartYes the new value of mqtriggerRestartYes
	 */
	public void setMqtriggerRestartYes(int mqtriggerRestartYes) {
		this.mqtriggerRestartYes.setValue(mqtriggerRestartYes);
	}
	/**
	 * Gets the reference for attribute mqusNormal.
	 * @return the mqusNormal attribute reference
	 */
	public ElementaryRangeReference getMqusNormalReference() {
		return mqusNormal.getReference();
	}

	/**
	 * Getter for mqusNormal attribute.
	 * @return mqusNormal attribute
	 */
	public int getMqusNormal() {
		return mqusNormal.getValue();
	}

	/**
	 * Setter for mqusNormal attribute.
	 * @param mqusNormal the new value of mqusNormal
	 */
	public void setMqusNormal(int mqusNormal) {
		this.mqusNormal.setValue(mqusNormal);
	}
	/**
	 * Gets the reference for attribute mqusTransmission.
	 * @return the mqusTransmission attribute reference
	 */
	public ElementaryRangeReference getMqusTransmissionReference() {
		return mqusTransmission.getReference();
	}

	/**
	 * Getter for mqusTransmission attribute.
	 * @return mqusTransmission attribute
	 */
	public int getMqusTransmission() {
		return mqusTransmission.getValue();
	}

	/**
	 * Setter for mqusTransmission attribute.
	 * @param mqusTransmission the new value of mqusTransmission
	 */
	public void setMqusTransmission(int mqusTransmission) {
		this.mqusTransmission.setValue(mqusTransmission);
	}
	/**
	 * Gets the reference for attribute mqdlSupported.
	 * @return the mqdlSupported attribute reference
	 */
	public ElementaryRangeReference getMqdlSupportedReference() {
		return mqdlSupported.getReference();
	}

	/**
	 * Getter for mqdlSupported attribute.
	 * @return mqdlSupported attribute
	 */
	public int getMqdlSupported() {
		return mqdlSupported.getValue();
	}

	/**
	 * Setter for mqdlSupported attribute.
	 * @param mqdlSupported the new value of mqdlSupported
	 */
	public void setMqdlSupported(int mqdlSupported) {
		this.mqdlSupported.setValue(mqdlSupported);
	}
	/**
	 * Gets the reference for attribute mqdlNotSupported.
	 * @return the mqdlNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqdlNotSupportedReference() {
		return mqdlNotSupported.getReference();
	}

	/**
	 * Getter for mqdlNotSupported attribute.
	 * @return mqdlNotSupported attribute
	 */
	public int getMqdlNotSupported() {
		return mqdlNotSupported.getValue();
	}

	/**
	 * Setter for mqdlNotSupported attribute.
	 * @param mqdlNotSupported the new value of mqdlNotSupported
	 */
	public void setMqdlNotSupported(int mqdlNotSupported) {
		this.mqdlNotSupported.setValue(mqdlNotSupported);
	}
	/**
	 * Gets the reference for attribute mqitNone.
	 * @return the mqitNone attribute reference
	 */
	public ElementaryRangeReference getMqitNoneReference() {
		return mqitNone.getReference();
	}

	/**
	 * Getter for mqitNone attribute.
	 * @return mqitNone attribute
	 */
	public int getMqitNone() {
		return mqitNone.getValue();
	}

	/**
	 * Setter for mqitNone attribute.
	 * @param mqitNone the new value of mqitNone
	 */
	public void setMqitNone(int mqitNone) {
		this.mqitNone.setValue(mqitNone);
	}
	/**
	 * Gets the reference for attribute mqitMsgId.
	 * @return the mqitMsgId attribute reference
	 */
	public ElementaryRangeReference getMqitMsgIdReference() {
		return mqitMsgId.getReference();
	}

	/**
	 * Getter for mqitMsgId attribute.
	 * @return mqitMsgId attribute
	 */
	public int getMqitMsgId() {
		return mqitMsgId.getValue();
	}

	/**
	 * Setter for mqitMsgId attribute.
	 * @param mqitMsgId the new value of mqitMsgId
	 */
	public void setMqitMsgId(int mqitMsgId) {
		this.mqitMsgId.setValue(mqitMsgId);
	}
	/**
	 * Gets the reference for attribute mqitCorrelId.
	 * @return the mqitCorrelId attribute reference
	 */
	public ElementaryRangeReference getMqitCorrelIdReference() {
		return mqitCorrelId.getReference();
	}

	/**
	 * Getter for mqitCorrelId attribute.
	 * @return mqitCorrelId attribute
	 */
	public int getMqitCorrelId() {
		return mqitCorrelId.getValue();
	}

	/**
	 * Setter for mqitCorrelId attribute.
	 * @param mqitCorrelId the new value of mqitCorrelId
	 */
	public void setMqitCorrelId(int mqitCorrelId) {
		this.mqitCorrelId.setValue(mqitCorrelId);
	}
	/**
	 * Gets the reference for attribute mqitMsgToken.
	 * @return the mqitMsgToken attribute reference
	 */
	public ElementaryRangeReference getMqitMsgTokenReference() {
		return mqitMsgToken.getReference();
	}

	/**
	 * Getter for mqitMsgToken attribute.
	 * @return mqitMsgToken attribute
	 */
	public int getMqitMsgToken() {
		return mqitMsgToken.getValue();
	}

	/**
	 * Setter for mqitMsgToken attribute.
	 * @param mqitMsgToken the new value of mqitMsgToken
	 */
	public void setMqitMsgToken(int mqitMsgToken) {
		this.mqitMsgToken.setValue(mqitMsgToken);
	}
	/**
	 * Gets the reference for attribute mqitGroupId.
	 * @return the mqitGroupId attribute reference
	 */
	public ElementaryRangeReference getMqitGroupIdReference() {
		return mqitGroupId.getReference();
	}

	/**
	 * Getter for mqitGroupId attribute.
	 * @return mqitGroupId attribute
	 */
	public int getMqitGroupId() {
		return mqitGroupId.getValue();
	}

	/**
	 * Setter for mqitGroupId attribute.
	 * @param mqitGroupId the new value of mqitGroupId
	 */
	public void setMqitGroupId(int mqitGroupId) {
		this.mqitGroupId.setValue(mqitGroupId);
	}
	/**
	 * Gets the reference for attribute mqbndBindOnOpen.
	 * @return the mqbndBindOnOpen attribute reference
	 */
	public ElementaryRangeReference getMqbndBindOnOpenReference() {
		return mqbndBindOnOpen.getReference();
	}

	/**
	 * Getter for mqbndBindOnOpen attribute.
	 * @return mqbndBindOnOpen attribute
	 */
	public int getMqbndBindOnOpen() {
		return mqbndBindOnOpen.getValue();
	}

	/**
	 * Setter for mqbndBindOnOpen attribute.
	 * @param mqbndBindOnOpen the new value of mqbndBindOnOpen
	 */
	public void setMqbndBindOnOpen(int mqbndBindOnOpen) {
		this.mqbndBindOnOpen.setValue(mqbndBindOnOpen);
	}
	/**
	 * Gets the reference for attribute mqbndBindNotFixed.
	 * @return the mqbndBindNotFixed attribute reference
	 */
	public ElementaryRangeReference getMqbndBindNotFixedReference() {
		return mqbndBindNotFixed.getReference();
	}

	/**
	 * Getter for mqbndBindNotFixed attribute.
	 * @return mqbndBindNotFixed attribute
	 */
	public int getMqbndBindNotFixed() {
		return mqbndBindNotFixed.getValue();
	}

	/**
	 * Setter for mqbndBindNotFixed attribute.
	 * @param mqbndBindNotFixed the new value of mqbndBindNotFixed
	 */
	public void setMqbndBindNotFixed(int mqbndBindNotFixed) {
		this.mqbndBindNotFixed.setValue(mqbndBindNotFixed);
	}
	/**
	 * Gets the reference for attribute mqbndBindOnGroup.
	 * @return the mqbndBindOnGroup attribute reference
	 */
	public ElementaryRangeReference getMqbndBindOnGroupReference() {
		return mqbndBindOnGroup.getReference();
	}

	/**
	 * Getter for mqbndBindOnGroup attribute.
	 * @return mqbndBindOnGroup attribute
	 */
	public int getMqbndBindOnGroup() {
		return mqbndBindOnGroup.getValue();
	}

	/**
	 * Setter for mqbndBindOnGroup attribute.
	 * @param mqbndBindOnGroup the new value of mqbndBindOnGroup
	 */
	public void setMqbndBindOnGroup(int mqbndBindOnGroup) {
		this.mqbndBindOnGroup.setValue(mqbndBindOnGroup);
	}
	/**
	 * Gets the reference for attribute mqqsgdAll.
	 * @return the mqqsgdAll attribute reference
	 */
	public ElementaryRangeReference getMqqsgdAllReference() {
		return mqqsgdAll.getReference();
	}

	/**
	 * Getter for mqqsgdAll attribute.
	 * @return mqqsgdAll attribute
	 */
	public int getMqqsgdAll() {
		return mqqsgdAll.getValue();
	}

	/**
	 * Setter for mqqsgdAll attribute.
	 * @param mqqsgdAll the new value of mqqsgdAll
	 */
	public void setMqqsgdAll(int mqqsgdAll) {
		this.mqqsgdAll.setValue(mqqsgdAll);
	}
	/**
	 * Gets the reference for attribute mqqsgdQMgr.
	 * @return the mqqsgdQMgr attribute reference
	 */
	public ElementaryRangeReference getMqqsgdQMgrReference() {
		return mqqsgdQMgr.getReference();
	}

	/**
	 * Getter for mqqsgdQMgr attribute.
	 * @return mqqsgdQMgr attribute
	 */
	public int getMqqsgdQMgr() {
		return mqqsgdQMgr.getValue();
	}

	/**
	 * Setter for mqqsgdQMgr attribute.
	 * @param mqqsgdQMgr the new value of mqqsgdQMgr
	 */
	public void setMqqsgdQMgr(int mqqsgdQMgr) {
		this.mqqsgdQMgr.setValue(mqqsgdQMgr);
	}
	/**
	 * Gets the reference for attribute mqqsgdCopy.
	 * @return the mqqsgdCopy attribute reference
	 */
	public ElementaryRangeReference getMqqsgdCopyReference() {
		return mqqsgdCopy.getReference();
	}

	/**
	 * Getter for mqqsgdCopy attribute.
	 * @return mqqsgdCopy attribute
	 */
	public int getMqqsgdCopy() {
		return mqqsgdCopy.getValue();
	}

	/**
	 * Setter for mqqsgdCopy attribute.
	 * @param mqqsgdCopy the new value of mqqsgdCopy
	 */
	public void setMqqsgdCopy(int mqqsgdCopy) {
		this.mqqsgdCopy.setValue(mqqsgdCopy);
	}
	/**
	 * Gets the reference for attribute mqqsgdShared.
	 * @return the mqqsgdShared attribute reference
	 */
	public ElementaryRangeReference getMqqsgdSharedReference() {
		return mqqsgdShared.getReference();
	}

	/**
	 * Getter for mqqsgdShared attribute.
	 * @return mqqsgdShared attribute
	 */
	public int getMqqsgdShared() {
		return mqqsgdShared.getValue();
	}

	/**
	 * Setter for mqqsgdShared attribute.
	 * @param mqqsgdShared the new value of mqqsgdShared
	 */
	public void setMqqsgdShared(int mqqsgdShared) {
		this.mqqsgdShared.setValue(mqqsgdShared);
	}
	/**
	 * Gets the reference for attribute mqqsgdGroup.
	 * @return the mqqsgdGroup attribute reference
	 */
	public ElementaryRangeReference getMqqsgdGroupReference() {
		return mqqsgdGroup.getReference();
	}

	/**
	 * Getter for mqqsgdGroup attribute.
	 * @return mqqsgdGroup attribute
	 */
	public int getMqqsgdGroup() {
		return mqqsgdGroup.getValue();
	}

	/**
	 * Setter for mqqsgdGroup attribute.
	 * @param mqqsgdGroup the new value of mqqsgdGroup
	 */
	public void setMqqsgdGroup(int mqqsgdGroup) {
		this.mqqsgdGroup.setValue(mqqsgdGroup);
	}
	/**
	 * Gets the reference for attribute mqqsgdPrivate.
	 * @return the mqqsgdPrivate attribute reference
	 */
	public ElementaryRangeReference getMqqsgdPrivateReference() {
		return mqqsgdPrivate.getReference();
	}

	/**
	 * Getter for mqqsgdPrivate attribute.
	 * @return mqqsgdPrivate attribute
	 */
	public int getMqqsgdPrivate() {
		return mqqsgdPrivate.getValue();
	}

	/**
	 * Setter for mqqsgdPrivate attribute.
	 * @param mqqsgdPrivate the new value of mqqsgdPrivate
	 */
	public void setMqqsgdPrivate(int mqqsgdPrivate) {
		this.mqqsgdPrivate.setValue(mqqsgdPrivate);
	}
	/**
	 * Gets the reference for attribute mqqsgdLive.
	 * @return the mqqsgdLive attribute reference
	 */
	public ElementaryRangeReference getMqqsgdLiveReference() {
		return mqqsgdLive.getReference();
	}

	/**
	 * Getter for mqqsgdLive attribute.
	 * @return mqqsgdLive attribute
	 */
	public int getMqqsgdLive() {
		return mqqsgdLive.getValue();
	}

	/**
	 * Setter for mqqsgdLive attribute.
	 * @param mqqsgdLive the new value of mqqsgdLive
	 */
	public void setMqqsgdLive(int mqqsgdLive) {
		this.mqqsgdLive.setValue(mqqsgdLive);
	}
	/**
	 * Gets the reference for attribute mqreorgDisabled.
	 * @return the mqreorgDisabled attribute reference
	 */
	public ElementaryRangeReference getMqreorgDisabledReference() {
		return mqreorgDisabled.getReference();
	}

	/**
	 * Getter for mqreorgDisabled attribute.
	 * @return mqreorgDisabled attribute
	 */
	public int getMqreorgDisabled() {
		return mqreorgDisabled.getValue();
	}

	/**
	 * Setter for mqreorgDisabled attribute.
	 * @param mqreorgDisabled the new value of mqreorgDisabled
	 */
	public void setMqreorgDisabled(int mqreorgDisabled) {
		this.mqreorgDisabled.setValue(mqreorgDisabled);
	}
	/**
	 * Gets the reference for attribute mqreorgEnabled.
	 * @return the mqreorgEnabled attribute reference
	 */
	public ElementaryRangeReference getMqreorgEnabledReference() {
		return mqreorgEnabled.getReference();
	}

	/**
	 * Getter for mqreorgEnabled attribute.
	 * @return mqreorgEnabled attribute
	 */
	public int getMqreorgEnabled() {
		return mqreorgEnabled.getValue();
	}

	/**
	 * Setter for mqreorgEnabled attribute.
	 * @param mqreorgEnabled the new value of mqreorgEnabled
	 */
	public void setMqreorgEnabled(int mqreorgEnabled) {
		this.mqreorgEnabled.setValue(mqreorgEnabled);
	}
	/**
	 * Gets the reference for attribute mqqfsDefault.
	 * @return the mqqfsDefault attribute reference
	 */
	public ElementaryRangeReference getMqqfsDefaultReference() {
		return mqqfsDefault.getReference();
	}

	/**
	 * Getter for mqqfsDefault attribute.
	 * @return mqqfsDefault attribute
	 */
	public int getMqqfsDefault() {
		return mqqfsDefault.getValue();
	}

	/**
	 * Setter for mqqfsDefault attribute.
	 * @param mqqfsDefault the new value of mqqfsDefault
	 */
	public void setMqqfsDefault(int mqqfsDefault) {
		this.mqqfsDefault.setValue(mqqfsDefault);
	}
	/**
	 * Gets the reference for attribute mqreadaNo.
	 * @return the mqreadaNo attribute reference
	 */
	public ElementaryRangeReference getMqreadaNoReference() {
		return mqreadaNo.getReference();
	}

	/**
	 * Getter for mqreadaNo attribute.
	 * @return mqreadaNo attribute
	 */
	public int getMqreadaNo() {
		return mqreadaNo.getValue();
	}

	/**
	 * Setter for mqreadaNo attribute.
	 * @param mqreadaNo the new value of mqreadaNo
	 */
	public void setMqreadaNo(int mqreadaNo) {
		this.mqreadaNo.setValue(mqreadaNo);
	}
	/**
	 * Gets the reference for attribute mqreadaYes.
	 * @return the mqreadaYes attribute reference
	 */
	public ElementaryRangeReference getMqreadaYesReference() {
		return mqreadaYes.getReference();
	}

	/**
	 * Getter for mqreadaYes attribute.
	 * @return mqreadaYes attribute
	 */
	public int getMqreadaYes() {
		return mqreadaYes.getValue();
	}

	/**
	 * Setter for mqreadaYes attribute.
	 * @param mqreadaYes the new value of mqreadaYes
	 */
	public void setMqreadaYes(int mqreadaYes) {
		this.mqreadaYes.setValue(mqreadaYes);
	}
	/**
	 * Gets the reference for attribute mqreadaDisabled.
	 * @return the mqreadaDisabled attribute reference
	 */
	public ElementaryRangeReference getMqreadaDisabledReference() {
		return mqreadaDisabled.getReference();
	}

	/**
	 * Getter for mqreadaDisabled attribute.
	 * @return mqreadaDisabled attribute
	 */
	public int getMqreadaDisabled() {
		return mqreadaDisabled.getValue();
	}

	/**
	 * Setter for mqreadaDisabled attribute.
	 * @param mqreadaDisabled the new value of mqreadaDisabled
	 */
	public void setMqreadaDisabled(int mqreadaDisabled) {
		this.mqreadaDisabled.setValue(mqreadaDisabled);
	}
	/**
	 * Gets the reference for attribute mqreadaInhibited.
	 * @return the mqreadaInhibited attribute reference
	 */
	public ElementaryRangeReference getMqreadaInhibitedReference() {
		return mqreadaInhibited.getReference();
	}

	/**
	 * Getter for mqreadaInhibited attribute.
	 * @return mqreadaInhibited attribute
	 */
	public int getMqreadaInhibited() {
		return mqreadaInhibited.getValue();
	}

	/**
	 * Setter for mqreadaInhibited attribute.
	 * @param mqreadaInhibited the new value of mqreadaInhibited
	 */
	public void setMqreadaInhibited(int mqreadaInhibited) {
		this.mqreadaInhibited.setValue(mqreadaInhibited);
	}
	/**
	 * Gets the reference for attribute mqreadaBacklog.
	 * @return the mqreadaBacklog attribute reference
	 */
	public ElementaryRangeReference getMqreadaBacklogReference() {
		return mqreadaBacklog.getReference();
	}

	/**
	 * Getter for mqreadaBacklog attribute.
	 * @return mqreadaBacklog attribute
	 */
	public int getMqreadaBacklog() {
		return mqreadaBacklog.getValue();
	}

	/**
	 * Setter for mqreadaBacklog attribute.
	 * @param mqreadaBacklog the new value of mqreadaBacklog
	 */
	public void setMqreadaBacklog(int mqreadaBacklog) {
		this.mqreadaBacklog.setValue(mqreadaBacklog);
	}
	/**
	 * Gets the reference for attribute mqpropCompatibility.
	 * @return the mqpropCompatibility attribute reference
	 */
	public ElementaryRangeReference getMqpropCompatibilityReference() {
		return mqpropCompatibility.getReference();
	}

	/**
	 * Getter for mqpropCompatibility attribute.
	 * @return mqpropCompatibility attribute
	 */
	public int getMqpropCompatibility() {
		return mqpropCompatibility.getValue();
	}

	/**
	 * Setter for mqpropCompatibility attribute.
	 * @param mqpropCompatibility the new value of mqpropCompatibility
	 */
	public void setMqpropCompatibility(int mqpropCompatibility) {
		this.mqpropCompatibility.setValue(mqpropCompatibility);
	}
	/**
	 * Gets the reference for attribute mqpropNone.
	 * @return the mqpropNone attribute reference
	 */
	public ElementaryRangeReference getMqpropNoneReference() {
		return mqpropNone.getReference();
	}

	/**
	 * Getter for mqpropNone attribute.
	 * @return mqpropNone attribute
	 */
	public int getMqpropNone() {
		return mqpropNone.getValue();
	}

	/**
	 * Setter for mqpropNone attribute.
	 * @param mqpropNone the new value of mqpropNone
	 */
	public void setMqpropNone(int mqpropNone) {
		this.mqpropNone.setValue(mqpropNone);
	}
	/**
	 * Gets the reference for attribute mqpropAll.
	 * @return the mqpropAll attribute reference
	 */
	public ElementaryRangeReference getMqpropAllReference() {
		return mqpropAll.getReference();
	}

	/**
	 * Getter for mqpropAll attribute.
	 * @return mqpropAll attribute
	 */
	public int getMqpropAll() {
		return mqpropAll.getValue();
	}

	/**
	 * Setter for mqpropAll attribute.
	 * @param mqpropAll the new value of mqpropAll
	 */
	public void setMqpropAll(int mqpropAll) {
		this.mqpropAll.setValue(mqpropAll);
	}
	/**
	 * Gets the reference for attribute mqpropForceMqrfh2.
	 * @return the mqpropForceMqrfh2 attribute reference
	 */
	public ElementaryRangeReference getMqpropForceMqrfh2Reference() {
		return mqpropForceMqrfh2.getReference();
	}

	/**
	 * Getter for mqpropForceMqrfh2 attribute.
	 * @return mqpropForceMqrfh2 attribute
	 */
	public int getMqpropForceMqrfh2() {
		return mqpropForceMqrfh2.getValue();
	}

	/**
	 * Setter for mqpropForceMqrfh2 attribute.
	 * @param mqpropForceMqrfh2 the new value of mqpropForceMqrfh2
	 */
	public void setMqpropForceMqrfh2(int mqpropForceMqrfh2) {
		this.mqpropForceMqrfh2.setValue(mqpropForceMqrfh2);
	}
	/**
	 * Gets the reference for attribute mqpropV6compat.
	 * @return the mqpropV6compat attribute reference
	 */
	public ElementaryRangeReference getMqpropV6compatReference() {
		return mqpropV6compat.getReference();
	}

	/**
	 * Getter for mqpropV6compat attribute.
	 * @return mqpropV6compat attribute
	 */
	public int getMqpropV6compat() {
		return mqpropV6compat.getValue();
	}

	/**
	 * Setter for mqpropV6compat attribute.
	 * @param mqpropV6compat the new value of mqpropV6compat
	 */
	public void setMqpropV6compat(int mqpropV6compat) {
		this.mqpropV6compat.setValue(mqpropV6compat);
	}
}
