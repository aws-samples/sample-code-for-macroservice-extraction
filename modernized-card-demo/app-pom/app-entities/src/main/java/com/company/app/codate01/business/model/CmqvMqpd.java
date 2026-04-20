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
 * Data simplifier entity CmqvMqpd.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqpdStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQPD Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqpdVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqpdCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqpdLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqpdCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqpdNone' field, <br>
 *  * Property Descriptor Options<br></p>
 * 
 * <p>About 'mqpdSupportOptional' field, <br>
 *  * Property Support Options<br></p>
 * 
 * <p>About 'mqpdSupportRequired' field, <br>
 * </p>
 * 
 * <p>About 'mqpdSupportRequiredIfLocal' field, <br>
 * </p>
 * 
 * <p>About 'mqpdRejectUnsupMask' field, <br>
 * </p>
 * 
 * <p>About 'mqpdAcceptUnsupIfXmitMask' field, <br>
 * </p>
 * 
 * <p>About 'mqpdAcceptUnsupMask' field, <br>
 * </p>
 * 
 * <p>About 'mqpdNoContext' field, <br>
 *  * Property Context<br></p>
 * 
 * <p>About 'mqpdUserContext' field, <br>
 * </p>
 * 
 * <p>About 'mqcopyNone' field, <br>
 *  * Property Copy Options<br></p>
 * 
 * <p>About 'mqcopyAll' field, <br>
 * </p>
 * 
 * <p>About 'mqcopyForward' field, <br>
 * </p>
 * 
 * <p>About 'mqcopyPublish' field, <br>
 * </p>
 * 
 * <p>About 'mqcopyReply' field, <br>
 * </p>
 * 
 * <p>About 'mqcopyReport' field, <br>
 * </p>
 * 
 * <p>About 'mqcopyDefault' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqpd extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQPD Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqpdStrucId = new Elementary(root,new AlphanumericType(4),"PD  ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqpdVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqpdCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqpdLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqpdCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	
	/**
	 * * Property Descriptor Options
	 */
	private final Elementary mqpdNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Property Support Options
	 */
	private final Elementary mqpdSupportOptional = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqpdSupportRequired = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1048576"));
	private final Elementary mqpdSupportRequiredIfLocal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqpdRejectUnsupMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1048576"));
	private final Elementary mqpdAcceptUnsupIfXmitMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1047552"));
	private final Elementary mqpdAcceptUnsupMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1023"));
	
	/**
	 * * Property Context
	 */
	private final Elementary mqpdNoContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqpdUserContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Property Copy Options
	 */
	private final Elementary mqcopyNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcopyAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcopyForward = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcopyPublish = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcopyReply = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqcopyReport = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqcopyDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("22"));
	
	/**
	 * Instantiate a new CmqvMqpd with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqpd(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqpd bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqpd(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqpdStrucId.
	 * @return the mqpdStrucId attribute reference
	 */
	public ElementaryRangeReference getMqpdStrucIdReference() {
		return mqpdStrucId.getReference();
	}

	/**
	 * Getter for mqpdStrucId attribute.
	 * @return mqpdStrucId attribute
	 */
	public String getMqpdStrucId() {
		return mqpdStrucId.getValue();
	}

	/**
	 * Setter for mqpdStrucId attribute.
	 * @param mqpdStrucId the new value of mqpdStrucId
	 */
	public void setMqpdStrucId(String mqpdStrucId) {
		this.mqpdStrucId.setValue(mqpdStrucId);
	}
	/**
	 * Gets the reference for attribute mqpdVersion1.
	 * @return the mqpdVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqpdVersion1Reference() {
		return mqpdVersion1.getReference();
	}

	/**
	 * Getter for mqpdVersion1 attribute.
	 * @return mqpdVersion1 attribute
	 */
	public int getMqpdVersion1() {
		return mqpdVersion1.getValue();
	}

	/**
	 * Setter for mqpdVersion1 attribute.
	 * @param mqpdVersion1 the new value of mqpdVersion1
	 */
	public void setMqpdVersion1(int mqpdVersion1) {
		this.mqpdVersion1.setValue(mqpdVersion1);
	}
	/**
	 * Gets the reference for attribute mqpdCurrentVersion.
	 * @return the mqpdCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqpdCurrentVersionReference() {
		return mqpdCurrentVersion.getReference();
	}

	/**
	 * Getter for mqpdCurrentVersion attribute.
	 * @return mqpdCurrentVersion attribute
	 */
	public int getMqpdCurrentVersion() {
		return mqpdCurrentVersion.getValue();
	}

	/**
	 * Setter for mqpdCurrentVersion attribute.
	 * @param mqpdCurrentVersion the new value of mqpdCurrentVersion
	 */
	public void setMqpdCurrentVersion(int mqpdCurrentVersion) {
		this.mqpdCurrentVersion.setValue(mqpdCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqpdLength1.
	 * @return the mqpdLength1 attribute reference
	 */
	public ElementaryRangeReference getMqpdLength1Reference() {
		return mqpdLength1.getReference();
	}

	/**
	 * Getter for mqpdLength1 attribute.
	 * @return mqpdLength1 attribute
	 */
	public int getMqpdLength1() {
		return mqpdLength1.getValue();
	}

	/**
	 * Setter for mqpdLength1 attribute.
	 * @param mqpdLength1 the new value of mqpdLength1
	 */
	public void setMqpdLength1(int mqpdLength1) {
		this.mqpdLength1.setValue(mqpdLength1);
	}
	/**
	 * Gets the reference for attribute mqpdCurrentLength.
	 * @return the mqpdCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqpdCurrentLengthReference() {
		return mqpdCurrentLength.getReference();
	}

	/**
	 * Getter for mqpdCurrentLength attribute.
	 * @return mqpdCurrentLength attribute
	 */
	public int getMqpdCurrentLength() {
		return mqpdCurrentLength.getValue();
	}

	/**
	 * Setter for mqpdCurrentLength attribute.
	 * @param mqpdCurrentLength the new value of mqpdCurrentLength
	 */
	public void setMqpdCurrentLength(int mqpdCurrentLength) {
		this.mqpdCurrentLength.setValue(mqpdCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqpdNone.
	 * @return the mqpdNone attribute reference
	 */
	public ElementaryRangeReference getMqpdNoneReference() {
		return mqpdNone.getReference();
	}

	/**
	 * Getter for mqpdNone attribute.
	 * @return mqpdNone attribute
	 */
	public int getMqpdNone() {
		return mqpdNone.getValue();
	}

	/**
	 * Setter for mqpdNone attribute.
	 * @param mqpdNone the new value of mqpdNone
	 */
	public void setMqpdNone(int mqpdNone) {
		this.mqpdNone.setValue(mqpdNone);
	}
	/**
	 * Gets the reference for attribute mqpdSupportOptional.
	 * @return the mqpdSupportOptional attribute reference
	 */
	public ElementaryRangeReference getMqpdSupportOptionalReference() {
		return mqpdSupportOptional.getReference();
	}

	/**
	 * Getter for mqpdSupportOptional attribute.
	 * @return mqpdSupportOptional attribute
	 */
	public int getMqpdSupportOptional() {
		return mqpdSupportOptional.getValue();
	}

	/**
	 * Setter for mqpdSupportOptional attribute.
	 * @param mqpdSupportOptional the new value of mqpdSupportOptional
	 */
	public void setMqpdSupportOptional(int mqpdSupportOptional) {
		this.mqpdSupportOptional.setValue(mqpdSupportOptional);
	}
	/**
	 * Gets the reference for attribute mqpdSupportRequired.
	 * @return the mqpdSupportRequired attribute reference
	 */
	public ElementaryRangeReference getMqpdSupportRequiredReference() {
		return mqpdSupportRequired.getReference();
	}

	/**
	 * Getter for mqpdSupportRequired attribute.
	 * @return mqpdSupportRequired attribute
	 */
	public int getMqpdSupportRequired() {
		return mqpdSupportRequired.getValue();
	}

	/**
	 * Setter for mqpdSupportRequired attribute.
	 * @param mqpdSupportRequired the new value of mqpdSupportRequired
	 */
	public void setMqpdSupportRequired(int mqpdSupportRequired) {
		this.mqpdSupportRequired.setValue(mqpdSupportRequired);
	}
	/**
	 * Gets the reference for attribute mqpdSupportRequiredIfLocal.
	 * @return the mqpdSupportRequiredIfLocal attribute reference
	 */
	public ElementaryRangeReference getMqpdSupportRequiredIfLocalReference() {
		return mqpdSupportRequiredIfLocal.getReference();
	}

	/**
	 * Getter for mqpdSupportRequiredIfLocal attribute.
	 * @return mqpdSupportRequiredIfLocal attribute
	 */
	public int getMqpdSupportRequiredIfLocal() {
		return mqpdSupportRequiredIfLocal.getValue();
	}

	/**
	 * Setter for mqpdSupportRequiredIfLocal attribute.
	 * @param mqpdSupportRequiredIfLocal the new value of mqpdSupportRequiredIfLocal
	 */
	public void setMqpdSupportRequiredIfLocal(int mqpdSupportRequiredIfLocal) {
		this.mqpdSupportRequiredIfLocal.setValue(mqpdSupportRequiredIfLocal);
	}
	/**
	 * Gets the reference for attribute mqpdRejectUnsupMask.
	 * @return the mqpdRejectUnsupMask attribute reference
	 */
	public ElementaryRangeReference getMqpdRejectUnsupMaskReference() {
		return mqpdRejectUnsupMask.getReference();
	}

	/**
	 * Getter for mqpdRejectUnsupMask attribute.
	 * @return mqpdRejectUnsupMask attribute
	 */
	public int getMqpdRejectUnsupMask() {
		return mqpdRejectUnsupMask.getValue();
	}

	/**
	 * Setter for mqpdRejectUnsupMask attribute.
	 * @param mqpdRejectUnsupMask the new value of mqpdRejectUnsupMask
	 */
	public void setMqpdRejectUnsupMask(int mqpdRejectUnsupMask) {
		this.mqpdRejectUnsupMask.setValue(mqpdRejectUnsupMask);
	}
	/**
	 * Gets the reference for attribute mqpdAcceptUnsupIfXmitMask.
	 * @return the mqpdAcceptUnsupIfXmitMask attribute reference
	 */
	public ElementaryRangeReference getMqpdAcceptUnsupIfXmitMaskReference() {
		return mqpdAcceptUnsupIfXmitMask.getReference();
	}

	/**
	 * Getter for mqpdAcceptUnsupIfXmitMask attribute.
	 * @return mqpdAcceptUnsupIfXmitMask attribute
	 */
	public int getMqpdAcceptUnsupIfXmitMask() {
		return mqpdAcceptUnsupIfXmitMask.getValue();
	}

	/**
	 * Setter for mqpdAcceptUnsupIfXmitMask attribute.
	 * @param mqpdAcceptUnsupIfXmitMask the new value of mqpdAcceptUnsupIfXmitMask
	 */
	public void setMqpdAcceptUnsupIfXmitMask(int mqpdAcceptUnsupIfXmitMask) {
		this.mqpdAcceptUnsupIfXmitMask.setValue(mqpdAcceptUnsupIfXmitMask);
	}
	/**
	 * Gets the reference for attribute mqpdAcceptUnsupMask.
	 * @return the mqpdAcceptUnsupMask attribute reference
	 */
	public ElementaryRangeReference getMqpdAcceptUnsupMaskReference() {
		return mqpdAcceptUnsupMask.getReference();
	}

	/**
	 * Getter for mqpdAcceptUnsupMask attribute.
	 * @return mqpdAcceptUnsupMask attribute
	 */
	public int getMqpdAcceptUnsupMask() {
		return mqpdAcceptUnsupMask.getValue();
	}

	/**
	 * Setter for mqpdAcceptUnsupMask attribute.
	 * @param mqpdAcceptUnsupMask the new value of mqpdAcceptUnsupMask
	 */
	public void setMqpdAcceptUnsupMask(int mqpdAcceptUnsupMask) {
		this.mqpdAcceptUnsupMask.setValue(mqpdAcceptUnsupMask);
	}
	/**
	 * Gets the reference for attribute mqpdNoContext.
	 * @return the mqpdNoContext attribute reference
	 */
	public ElementaryRangeReference getMqpdNoContextReference() {
		return mqpdNoContext.getReference();
	}

	/**
	 * Getter for mqpdNoContext attribute.
	 * @return mqpdNoContext attribute
	 */
	public int getMqpdNoContext() {
		return mqpdNoContext.getValue();
	}

	/**
	 * Setter for mqpdNoContext attribute.
	 * @param mqpdNoContext the new value of mqpdNoContext
	 */
	public void setMqpdNoContext(int mqpdNoContext) {
		this.mqpdNoContext.setValue(mqpdNoContext);
	}
	/**
	 * Gets the reference for attribute mqpdUserContext.
	 * @return the mqpdUserContext attribute reference
	 */
	public ElementaryRangeReference getMqpdUserContextReference() {
		return mqpdUserContext.getReference();
	}

	/**
	 * Getter for mqpdUserContext attribute.
	 * @return mqpdUserContext attribute
	 */
	public int getMqpdUserContext() {
		return mqpdUserContext.getValue();
	}

	/**
	 * Setter for mqpdUserContext attribute.
	 * @param mqpdUserContext the new value of mqpdUserContext
	 */
	public void setMqpdUserContext(int mqpdUserContext) {
		this.mqpdUserContext.setValue(mqpdUserContext);
	}
	/**
	 * Gets the reference for attribute mqcopyNone.
	 * @return the mqcopyNone attribute reference
	 */
	public ElementaryRangeReference getMqcopyNoneReference() {
		return mqcopyNone.getReference();
	}

	/**
	 * Getter for mqcopyNone attribute.
	 * @return mqcopyNone attribute
	 */
	public int getMqcopyNone() {
		return mqcopyNone.getValue();
	}

	/**
	 * Setter for mqcopyNone attribute.
	 * @param mqcopyNone the new value of mqcopyNone
	 */
	public void setMqcopyNone(int mqcopyNone) {
		this.mqcopyNone.setValue(mqcopyNone);
	}
	/**
	 * Gets the reference for attribute mqcopyAll.
	 * @return the mqcopyAll attribute reference
	 */
	public ElementaryRangeReference getMqcopyAllReference() {
		return mqcopyAll.getReference();
	}

	/**
	 * Getter for mqcopyAll attribute.
	 * @return mqcopyAll attribute
	 */
	public int getMqcopyAll() {
		return mqcopyAll.getValue();
	}

	/**
	 * Setter for mqcopyAll attribute.
	 * @param mqcopyAll the new value of mqcopyAll
	 */
	public void setMqcopyAll(int mqcopyAll) {
		this.mqcopyAll.setValue(mqcopyAll);
	}
	/**
	 * Gets the reference for attribute mqcopyForward.
	 * @return the mqcopyForward attribute reference
	 */
	public ElementaryRangeReference getMqcopyForwardReference() {
		return mqcopyForward.getReference();
	}

	/**
	 * Getter for mqcopyForward attribute.
	 * @return mqcopyForward attribute
	 */
	public int getMqcopyForward() {
		return mqcopyForward.getValue();
	}

	/**
	 * Setter for mqcopyForward attribute.
	 * @param mqcopyForward the new value of mqcopyForward
	 */
	public void setMqcopyForward(int mqcopyForward) {
		this.mqcopyForward.setValue(mqcopyForward);
	}
	/**
	 * Gets the reference for attribute mqcopyPublish.
	 * @return the mqcopyPublish attribute reference
	 */
	public ElementaryRangeReference getMqcopyPublishReference() {
		return mqcopyPublish.getReference();
	}

	/**
	 * Getter for mqcopyPublish attribute.
	 * @return mqcopyPublish attribute
	 */
	public int getMqcopyPublish() {
		return mqcopyPublish.getValue();
	}

	/**
	 * Setter for mqcopyPublish attribute.
	 * @param mqcopyPublish the new value of mqcopyPublish
	 */
	public void setMqcopyPublish(int mqcopyPublish) {
		this.mqcopyPublish.setValue(mqcopyPublish);
	}
	/**
	 * Gets the reference for attribute mqcopyReply.
	 * @return the mqcopyReply attribute reference
	 */
	public ElementaryRangeReference getMqcopyReplyReference() {
		return mqcopyReply.getReference();
	}

	/**
	 * Getter for mqcopyReply attribute.
	 * @return mqcopyReply attribute
	 */
	public int getMqcopyReply() {
		return mqcopyReply.getValue();
	}

	/**
	 * Setter for mqcopyReply attribute.
	 * @param mqcopyReply the new value of mqcopyReply
	 */
	public void setMqcopyReply(int mqcopyReply) {
		this.mqcopyReply.setValue(mqcopyReply);
	}
	/**
	 * Gets the reference for attribute mqcopyReport.
	 * @return the mqcopyReport attribute reference
	 */
	public ElementaryRangeReference getMqcopyReportReference() {
		return mqcopyReport.getReference();
	}

	/**
	 * Getter for mqcopyReport attribute.
	 * @return mqcopyReport attribute
	 */
	public int getMqcopyReport() {
		return mqcopyReport.getValue();
	}

	/**
	 * Setter for mqcopyReport attribute.
	 * @param mqcopyReport the new value of mqcopyReport
	 */
	public void setMqcopyReport(int mqcopyReport) {
		this.mqcopyReport.setValue(mqcopyReport);
	}
	/**
	 * Gets the reference for attribute mqcopyDefault.
	 * @return the mqcopyDefault attribute reference
	 */
	public ElementaryRangeReference getMqcopyDefaultReference() {
		return mqcopyDefault.getReference();
	}

	/**
	 * Getter for mqcopyDefault attribute.
	 * @return mqcopyDefault attribute
	 */
	public int getMqcopyDefault() {
		return mqcopyDefault.getValue();
	}

	/**
	 * Setter for mqcopyDefault attribute.
	 * @param mqcopyDefault the new value of mqcopyDefault
	 */
	public void setMqcopyDefault(int mqcopyDefault) {
		this.mqcopyDefault.setValue(mqcopyDefault);
	}
}
