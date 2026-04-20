package com.company.app.copaus1c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsFraudData.
 * 
 * <p>About 'wsFrdAcctId' field, <br>
 * </p>
 * 
 * <p>About 'wsFrdCustId' field, <br>
 * </p>
 * 
 * <p>About 'wsFraudAuthRecord' field, <br>
 * </p>
 * 
 * <p>About 'wsFraudStatusRecord' field, <br>uml entity: com.company.app.copaus1c.business.model.WsFraudStatusRecord
 * <br></p>
 * 
 * @see RecordEntity
 */
public class WsFraudData extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsFrdAcctId = new Elementary(root,new ZonedType(11, 0, false));
	private final Elementary wsFrdCustId = new Elementary(root,new ZonedType(9, 0, false));
	private final Elementary wsFraudAuthRecord = new Elementary(root,new AlphanumericType(200));
	private final Group wsFraudStatusRecord = new Group(root);
	private final Elementary wsFrdAction = new Elementary(wsFraudStatusRecord,new AlphanumericType(1));
	private final ConditionName wsReportFraud=new ConditionName(wsFrdAction,"F");
	private final ConditionName wsRemoveFraud=new ConditionName(wsFrdAction,"R");
	private final Elementary wsFrdUpdateStatus = new Elementary(wsFraudStatusRecord,new AlphanumericType(1));
	private final ConditionName wsFrdUpdtSuccess=new ConditionName(wsFrdUpdateStatus,"S");
	private final ConditionName wsFrdUpdtFailed=new ConditionName(wsFrdUpdateStatus,"F");
	private final Elementary wsFrdActMsg = new Elementary(wsFraudStatusRecord,new AlphanumericType(50));
	
	/**
	 * Instantiate a new WsFraudData with a default record.
	 * @param configuration the configuration
	 */
	public WsFraudData(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsFraudData bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsFraudData(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsFrdAcctId.
	 * @return the wsFrdAcctId attribute reference
	 */
	public ElementaryRangeReference getWsFrdAcctIdReference() {
		return wsFrdAcctId.getReference();
	}

	/**
	 * Getter for wsFrdAcctId attribute.
	 * @return wsFrdAcctId attribute
	 */
	public long getWsFrdAcctId() {
		return wsFrdAcctId.getValue();
	}

	/**
	 * Setter for wsFrdAcctId attribute.
	 * @param wsFrdAcctId the new value of wsFrdAcctId
	 */
	public void setWsFrdAcctId(long wsFrdAcctId) {
		this.wsFrdAcctId.setValue(wsFrdAcctId);
	}
	/**
	 * Gets the reference for attribute wsFrdCustId.
	 * @return the wsFrdCustId attribute reference
	 */
	public ElementaryRangeReference getWsFrdCustIdReference() {
		return wsFrdCustId.getReference();
	}

	/**
	 * Getter for wsFrdCustId attribute.
	 * @return wsFrdCustId attribute
	 */
	public int getWsFrdCustId() {
		return wsFrdCustId.getValue();
	}

	/**
	 * Setter for wsFrdCustId attribute.
	 * @param wsFrdCustId the new value of wsFrdCustId
	 */
	public void setWsFrdCustId(int wsFrdCustId) {
		this.wsFrdCustId.setValue(wsFrdCustId);
	}
	/**
	 * Gets the reference for attribute wsFraudAuthRecord.
	 * @return the wsFraudAuthRecord attribute reference
	 */
	public ElementaryRangeReference getWsFraudAuthRecordReference() {
		return wsFraudAuthRecord.getReference();
	}

	/**
	 * Getter for wsFraudAuthRecord attribute.
	 * @return wsFraudAuthRecord attribute
	 */
	public String getWsFraudAuthRecord() {
		return wsFraudAuthRecord.getValue();
	}

	/**
	 * Setter for wsFraudAuthRecord attribute.
	 * @param wsFraudAuthRecord the new value of wsFraudAuthRecord
	 */
	public void setWsFraudAuthRecord(String wsFraudAuthRecord) {
		this.wsFraudAuthRecord.setValue(wsFraudAuthRecord);
	}
	
	/**
	 * Gets the reference for attribute wsFraudStatusRecord.
	 * @return the wsFraudStatusRecord attribute reference
	 */
	public RangeReference getWsFraudStatusRecordReference() {
		return wsFraudStatusRecord.getReference();
	}	
				
	/**
	 * Setter for wsFraudStatusRecord .
	 */
   	public void setWsFraudStatusRecord(RangeReference reference) {
       	wsFraudStatusRecord.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsFrdAction.
	 * @return the wsFrdAction attribute reference
	 */
	public ElementaryRangeReference getWsFrdActionReference() {
		return wsFrdAction.getReference();
	}

	/**
	 * Getter for wsFrdAction attribute.
	 * @return wsFrdAction attribute
	 */
	public String getWsFrdAction() {
		return wsFrdAction.getValue();
	}

	/**
	 * Setter for wsFrdAction attribute.
	 * @param wsFrdAction the new value of wsFrdAction
	 */
	public void setWsFrdAction(String wsFrdAction) {
		this.wsFrdAction.setValue(wsFrdAction);
	}
	/**
	 * Gets the reference for attribute wsReportFraud.
	 * @return the wsReportFraud attribute reference
	 */
	public ConditionReference getWsReportFraudReference() {
		return wsFrdAction.getCondition(wsReportFraud);	
	}

	/**
	 * Getter for wsReportFraud attribute.
	 * @return wsReportFraud attribute
	 */
	public boolean isWsReportFraud() {
		return getWsReportFraudReference().getValue();	
	}

	/**
	 * Setter for wsReportFraud attribute.
	 * @param wsReportFraud the new value of wsReportFraud
	 */
	public void setWsReportFraud(boolean wsReportFraud) {
		getWsReportFraudReference().setValue(wsReportFraud);	
	}
	/**
	 * Gets the reference for attribute wsRemoveFraud.
	 * @return the wsRemoveFraud attribute reference
	 */
	public ConditionReference getWsRemoveFraudReference() {
		return wsFrdAction.getCondition(wsRemoveFraud);	
	}

	/**
	 * Getter for wsRemoveFraud attribute.
	 * @return wsRemoveFraud attribute
	 */
	public boolean isWsRemoveFraud() {
		return getWsRemoveFraudReference().getValue();	
	}

	/**
	 * Setter for wsRemoveFraud attribute.
	 * @param wsRemoveFraud the new value of wsRemoveFraud
	 */
	public void setWsRemoveFraud(boolean wsRemoveFraud) {
		getWsRemoveFraudReference().setValue(wsRemoveFraud);	
	}
	/**
	 * Gets the reference for attribute wsFrdUpdateStatus.
	 * @return the wsFrdUpdateStatus attribute reference
	 */
	public ElementaryRangeReference getWsFrdUpdateStatusReference() {
		return wsFrdUpdateStatus.getReference();
	}

	/**
	 * Getter for wsFrdUpdateStatus attribute.
	 * @return wsFrdUpdateStatus attribute
	 */
	public String getWsFrdUpdateStatus() {
		return wsFrdUpdateStatus.getValue();
	}

	/**
	 * Setter for wsFrdUpdateStatus attribute.
	 * @param wsFrdUpdateStatus the new value of wsFrdUpdateStatus
	 */
	public void setWsFrdUpdateStatus(String wsFrdUpdateStatus) {
		this.wsFrdUpdateStatus.setValue(wsFrdUpdateStatus);
	}
	/**
	 * Gets the reference for attribute wsFrdUpdtSuccess.
	 * @return the wsFrdUpdtSuccess attribute reference
	 */
	public ConditionReference getWsFrdUpdtSuccessReference() {
		return wsFrdUpdateStatus.getCondition(wsFrdUpdtSuccess);	
	}

	/**
	 * Getter for wsFrdUpdtSuccess attribute.
	 * @return wsFrdUpdtSuccess attribute
	 */
	public boolean isWsFrdUpdtSuccess() {
		return getWsFrdUpdtSuccessReference().getValue();	
	}

	/**
	 * Setter for wsFrdUpdtSuccess attribute.
	 * @param wsFrdUpdtSuccess the new value of wsFrdUpdtSuccess
	 */
	public void setWsFrdUpdtSuccess(boolean wsFrdUpdtSuccess) {
		getWsFrdUpdtSuccessReference().setValue(wsFrdUpdtSuccess);	
	}
	/**
	 * Gets the reference for attribute wsFrdUpdtFailed.
	 * @return the wsFrdUpdtFailed attribute reference
	 */
	public ConditionReference getWsFrdUpdtFailedReference() {
		return wsFrdUpdateStatus.getCondition(wsFrdUpdtFailed);	
	}

	/**
	 * Getter for wsFrdUpdtFailed attribute.
	 * @return wsFrdUpdtFailed attribute
	 */
	public boolean isWsFrdUpdtFailed() {
		return getWsFrdUpdtFailedReference().getValue();	
	}

	/**
	 * Setter for wsFrdUpdtFailed attribute.
	 * @param wsFrdUpdtFailed the new value of wsFrdUpdtFailed
	 */
	public void setWsFrdUpdtFailed(boolean wsFrdUpdtFailed) {
		getWsFrdUpdtFailedReference().setValue(wsFrdUpdtFailed);	
	}
	/**
	 * Gets the reference for attribute wsFrdActMsg.
	 * @return the wsFrdActMsg attribute reference
	 */
	public ElementaryRangeReference getWsFrdActMsgReference() {
		return wsFrdActMsg.getReference();
	}

	/**
	 * Getter for wsFrdActMsg attribute.
	 * @return wsFrdActMsg attribute
	 */
	public String getWsFrdActMsg() {
		return wsFrdActMsg.getValue();
	}

	/**
	 * Setter for wsFrdActMsg attribute.
	 * @param wsFrdActMsg the new value of wsFrdActMsg
	 */
	public void setWsFrdActMsg(String wsFrdActMsg) {
		this.wsFrdActMsg.setValue(wsFrdActMsg);
	}
}
