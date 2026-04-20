package com.company.app.copaus1c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.NumericEditedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsVariables.
 * 
 * <p>About 'wsPgmAuthDtl' field, <br>
 * </p>
 * 
 * <p>About 'wsPgmAuthSmry' field, <br>
 * </p>
 * 
 * <p>About 'wsPgmAuthFraud' field, <br>
 * </p>
 * 
 * <p>About 'wsCicsTranid' field, <br>
 * </p>
 * 
 * <p>About 'wsMessage' field, <br>
 * </p>
 * 
 * <p>About 'wsErrFlg' field, <br>
 * </p>
 * 
 * <p>About 'errFlgOn' field, <br>
 * </p>
 * 
 * <p>About 'errFlgOff' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthsEof' field, <br>
 * </p>
 * 
 * <p>About 'authsEof' field, <br>
 * </p>
 * 
 * <p>About 'authsNotEof' field, <br>
 * </p>
 * 
 * <p>About 'wsSendEraseFlg' field, <br>
 * </p>
 * 
 * <p>About 'sendEraseYes' field, <br>
 * </p>
 * 
 * <p>About 'sendEraseNo' field, <br>
 * </p>
 * 
 * <p>About 'wsRespCd' field, <br>
 * </p>
 * 
 * <p>About 'wsReasCd' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctId' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthKey' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthAmt' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthDate' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthTime' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsPgmAuthDtl = new Elementary(root,new AlphanumericType(8),"COPAUS1C");
	private final Elementary wsPgmAuthSmry = new Elementary(root,new AlphanumericType(8),"COPAUS0C");
	private final Elementary wsPgmAuthFraud = new Elementary(root,new AlphanumericType(8),"COPAUS2C");
	private final Elementary wsCicsTranid = new Elementary(root,new AlphanumericType(4),"CPVD");
	private final Elementary wsMessage = new Elementary(root,new AlphanumericType(80)," ");
	private final Elementary wsErrFlg = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName errFlgOn=new ConditionName(wsErrFlg,"Y");
	private final ConditionName errFlgOff=new ConditionName(wsErrFlg,"N");
	private final Elementary wsAuthsEof = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName authsEof=new ConditionName(wsAuthsEof,"Y");
	private final ConditionName authsNotEof=new ConditionName(wsAuthsEof,"N");
	private final Elementary wsSendEraseFlg = new Elementary(root,new AlphanumericType(1),"Y");
	private final ConditionName sendEraseYes=new ConditionName(wsSendEraseFlg,"Y");
	private final ConditionName sendEraseNo=new ConditionName(wsSendEraseFlg,"N");
	private final Elementary wsRespCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsReasCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsAcctId = new Elementary(root,new ZonedType(11, 0, false));
	private final Elementary wsAuthKey = new Elementary(root,new AlphanumericType(8));
	private final Elementary wsAuthAmt = new Elementary(root,new NumericEditedType("-zzzzzzz9.99"));
	private final Elementary wsAuthDate = new Elementary(root,new AlphanumericType(8),"00/00/00");
	private final Elementary wsAuthTime = new Elementary(root,new AlphanumericType(8),"00:00:00");
	
	/**
	 * Instantiate a new WsVariables with a default record.
	 * @param configuration the configuration
	 */
	public WsVariables(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsVariables bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsVariables(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsPgmAuthDtl.
	 * @return the wsPgmAuthDtl attribute reference
	 */
	public ElementaryRangeReference getWsPgmAuthDtlReference() {
		return wsPgmAuthDtl.getReference();
	}

	/**
	 * Getter for wsPgmAuthDtl attribute.
	 * @return wsPgmAuthDtl attribute
	 */
	public String getWsPgmAuthDtl() {
		return wsPgmAuthDtl.getValue();
	}

	/**
	 * Setter for wsPgmAuthDtl attribute.
	 * @param wsPgmAuthDtl the new value of wsPgmAuthDtl
	 */
	public void setWsPgmAuthDtl(String wsPgmAuthDtl) {
		this.wsPgmAuthDtl.setValue(wsPgmAuthDtl);
	}
	/**
	 * Gets the reference for attribute wsPgmAuthSmry.
	 * @return the wsPgmAuthSmry attribute reference
	 */
	public ElementaryRangeReference getWsPgmAuthSmryReference() {
		return wsPgmAuthSmry.getReference();
	}

	/**
	 * Getter for wsPgmAuthSmry attribute.
	 * @return wsPgmAuthSmry attribute
	 */
	public String getWsPgmAuthSmry() {
		return wsPgmAuthSmry.getValue();
	}

	/**
	 * Setter for wsPgmAuthSmry attribute.
	 * @param wsPgmAuthSmry the new value of wsPgmAuthSmry
	 */
	public void setWsPgmAuthSmry(String wsPgmAuthSmry) {
		this.wsPgmAuthSmry.setValue(wsPgmAuthSmry);
	}
	/**
	 * Gets the reference for attribute wsPgmAuthFraud.
	 * @return the wsPgmAuthFraud attribute reference
	 */
	public ElementaryRangeReference getWsPgmAuthFraudReference() {
		return wsPgmAuthFraud.getReference();
	}

	/**
	 * Getter for wsPgmAuthFraud attribute.
	 * @return wsPgmAuthFraud attribute
	 */
	public String getWsPgmAuthFraud() {
		return wsPgmAuthFraud.getValue();
	}

	/**
	 * Setter for wsPgmAuthFraud attribute.
	 * @param wsPgmAuthFraud the new value of wsPgmAuthFraud
	 */
	public void setWsPgmAuthFraud(String wsPgmAuthFraud) {
		this.wsPgmAuthFraud.setValue(wsPgmAuthFraud);
	}
	/**
	 * Gets the reference for attribute wsCicsTranid.
	 * @return the wsCicsTranid attribute reference
	 */
	public ElementaryRangeReference getWsCicsTranidReference() {
		return wsCicsTranid.getReference();
	}

	/**
	 * Getter for wsCicsTranid attribute.
	 * @return wsCicsTranid attribute
	 */
	public String getWsCicsTranid() {
		return wsCicsTranid.getValue();
	}

	/**
	 * Setter for wsCicsTranid attribute.
	 * @param wsCicsTranid the new value of wsCicsTranid
	 */
	public void setWsCicsTranid(String wsCicsTranid) {
		this.wsCicsTranid.setValue(wsCicsTranid);
	}
	/**
	 * Gets the reference for attribute wsMessage.
	 * @return the wsMessage attribute reference
	 */
	public ElementaryRangeReference getWsMessageReference() {
		return wsMessage.getReference();
	}

	/**
	 * Getter for wsMessage attribute.
	 * @return wsMessage attribute
	 */
	public String getWsMessage() {
		return wsMessage.getValue();
	}

	/**
	 * Setter for wsMessage attribute.
	 * @param wsMessage the new value of wsMessage
	 */
	public void setWsMessage(String wsMessage) {
		this.wsMessage.setValue(wsMessage);
	}
	/**
	 * Gets the reference for attribute wsErrFlg.
	 * @return the wsErrFlg attribute reference
	 */
	public ElementaryRangeReference getWsErrFlgReference() {
		return wsErrFlg.getReference();
	}

	/**
	 * Getter for wsErrFlg attribute.
	 * @return wsErrFlg attribute
	 */
	public String getWsErrFlg() {
		return wsErrFlg.getValue();
	}

	/**
	 * Setter for wsErrFlg attribute.
	 * @param wsErrFlg the new value of wsErrFlg
	 */
	public void setWsErrFlg(String wsErrFlg) {
		this.wsErrFlg.setValue(wsErrFlg);
	}
	/**
	 * Gets the reference for attribute errFlgOn.
	 * @return the errFlgOn attribute reference
	 */
	public ConditionReference getErrFlgOnReference() {
		return wsErrFlg.getCondition(errFlgOn);	
	}

	/**
	 * Getter for errFlgOn attribute.
	 * @return errFlgOn attribute
	 */
	public boolean isErrFlgOn() {
		return getErrFlgOnReference().getValue();	
	}

	/**
	 * Setter for errFlgOn attribute.
	 * @param errFlgOn the new value of errFlgOn
	 */
	public void setErrFlgOn(boolean errFlgOn) {
		getErrFlgOnReference().setValue(errFlgOn);	
	}
	/**
	 * Gets the reference for attribute errFlgOff.
	 * @return the errFlgOff attribute reference
	 */
	public ConditionReference getErrFlgOffReference() {
		return wsErrFlg.getCondition(errFlgOff);	
	}

	/**
	 * Getter for errFlgOff attribute.
	 * @return errFlgOff attribute
	 */
	public boolean isErrFlgOff() {
		return getErrFlgOffReference().getValue();	
	}

	/**
	 * Setter for errFlgOff attribute.
	 * @param errFlgOff the new value of errFlgOff
	 */
	public void setErrFlgOff(boolean errFlgOff) {
		getErrFlgOffReference().setValue(errFlgOff);	
	}
	/**
	 * Gets the reference for attribute wsAuthsEof.
	 * @return the wsAuthsEof attribute reference
	 */
	public ElementaryRangeReference getWsAuthsEofReference() {
		return wsAuthsEof.getReference();
	}

	/**
	 * Getter for wsAuthsEof attribute.
	 * @return wsAuthsEof attribute
	 */
	public String getWsAuthsEof() {
		return wsAuthsEof.getValue();
	}

	/**
	 * Setter for wsAuthsEof attribute.
	 * @param wsAuthsEof the new value of wsAuthsEof
	 */
	public void setWsAuthsEof(String wsAuthsEof) {
		this.wsAuthsEof.setValue(wsAuthsEof);
	}
	/**
	 * Gets the reference for attribute authsEof.
	 * @return the authsEof attribute reference
	 */
	public ConditionReference getAuthsEofReference() {
		return wsAuthsEof.getCondition(authsEof);	
	}

	/**
	 * Getter for authsEof attribute.
	 * @return authsEof attribute
	 */
	public boolean isAuthsEof() {
		return getAuthsEofReference().getValue();	
	}

	/**
	 * Setter for authsEof attribute.
	 * @param authsEof the new value of authsEof
	 */
	public void setAuthsEof(boolean authsEof) {
		getAuthsEofReference().setValue(authsEof);	
	}
	/**
	 * Gets the reference for attribute authsNotEof.
	 * @return the authsNotEof attribute reference
	 */
	public ConditionReference getAuthsNotEofReference() {
		return wsAuthsEof.getCondition(authsNotEof);	
	}

	/**
	 * Getter for authsNotEof attribute.
	 * @return authsNotEof attribute
	 */
	public boolean isAuthsNotEof() {
		return getAuthsNotEofReference().getValue();	
	}

	/**
	 * Setter for authsNotEof attribute.
	 * @param authsNotEof the new value of authsNotEof
	 */
	public void setAuthsNotEof(boolean authsNotEof) {
		getAuthsNotEofReference().setValue(authsNotEof);	
	}
	/**
	 * Gets the reference for attribute wsSendEraseFlg.
	 * @return the wsSendEraseFlg attribute reference
	 */
	public ElementaryRangeReference getWsSendEraseFlgReference() {
		return wsSendEraseFlg.getReference();
	}

	/**
	 * Getter for wsSendEraseFlg attribute.
	 * @return wsSendEraseFlg attribute
	 */
	public String getWsSendEraseFlg() {
		return wsSendEraseFlg.getValue();
	}

	/**
	 * Setter for wsSendEraseFlg attribute.
	 * @param wsSendEraseFlg the new value of wsSendEraseFlg
	 */
	public void setWsSendEraseFlg(String wsSendEraseFlg) {
		this.wsSendEraseFlg.setValue(wsSendEraseFlg);
	}
	/**
	 * Gets the reference for attribute sendEraseYes.
	 * @return the sendEraseYes attribute reference
	 */
	public ConditionReference getSendEraseYesReference() {
		return wsSendEraseFlg.getCondition(sendEraseYes);	
	}

	/**
	 * Getter for sendEraseYes attribute.
	 * @return sendEraseYes attribute
	 */
	public boolean isSendEraseYes() {
		return getSendEraseYesReference().getValue();	
	}

	/**
	 * Setter for sendEraseYes attribute.
	 * @param sendEraseYes the new value of sendEraseYes
	 */
	public void setSendEraseYes(boolean sendEraseYes) {
		getSendEraseYesReference().setValue(sendEraseYes);	
	}
	/**
	 * Gets the reference for attribute sendEraseNo.
	 * @return the sendEraseNo attribute reference
	 */
	public ConditionReference getSendEraseNoReference() {
		return wsSendEraseFlg.getCondition(sendEraseNo);	
	}

	/**
	 * Getter for sendEraseNo attribute.
	 * @return sendEraseNo attribute
	 */
	public boolean isSendEraseNo() {
		return getSendEraseNoReference().getValue();	
	}

	/**
	 * Setter for sendEraseNo attribute.
	 * @param sendEraseNo the new value of sendEraseNo
	 */
	public void setSendEraseNo(boolean sendEraseNo) {
		getSendEraseNoReference().setValue(sendEraseNo);	
	}
	/**
	 * Gets the reference for attribute wsRespCd.
	 * @return the wsRespCd attribute reference
	 */
	public ElementaryRangeReference getWsRespCdReference() {
		return wsRespCd.getReference();
	}

	/**
	 * Getter for wsRespCd attribute.
	 * @return wsRespCd attribute
	 */
	public int getWsRespCd() {
		return wsRespCd.getValue();
	}

	/**
	 * Setter for wsRespCd attribute.
	 * @param wsRespCd the new value of wsRespCd
	 */
	public void setWsRespCd(int wsRespCd) {
		this.wsRespCd.setValue(wsRespCd);
	}
	/**
	 * Gets the reference for attribute wsReasCd.
	 * @return the wsReasCd attribute reference
	 */
	public ElementaryRangeReference getWsReasCdReference() {
		return wsReasCd.getReference();
	}

	/**
	 * Getter for wsReasCd attribute.
	 * @return wsReasCd attribute
	 */
	public int getWsReasCd() {
		return wsReasCd.getValue();
	}

	/**
	 * Setter for wsReasCd attribute.
	 * @param wsReasCd the new value of wsReasCd
	 */
	public void setWsReasCd(int wsReasCd) {
		this.wsReasCd.setValue(wsReasCd);
	}
	/**
	 * Gets the reference for attribute wsAcctId.
	 * @return the wsAcctId attribute reference
	 */
	public ElementaryRangeReference getWsAcctIdReference() {
		return wsAcctId.getReference();
	}

	/**
	 * Getter for wsAcctId attribute.
	 * @return wsAcctId attribute
	 */
	public long getWsAcctId() {
		return wsAcctId.getValue();
	}

	/**
	 * Setter for wsAcctId attribute.
	 * @param wsAcctId the new value of wsAcctId
	 */
	public void setWsAcctId(long wsAcctId) {
		this.wsAcctId.setValue(wsAcctId);
	}
	/**
	 * Gets the reference for attribute wsAuthKey.
	 * @return the wsAuthKey attribute reference
	 */
	public ElementaryRangeReference getWsAuthKeyReference() {
		return wsAuthKey.getReference();
	}

	/**
	 * Getter for wsAuthKey attribute.
	 * @return wsAuthKey attribute
	 */
	public String getWsAuthKey() {
		return wsAuthKey.getValue();
	}

	/**
	 * Setter for wsAuthKey attribute.
	 * @param wsAuthKey the new value of wsAuthKey
	 */
	public void setWsAuthKey(String wsAuthKey) {
		this.wsAuthKey.setValue(wsAuthKey);
	}
	/**
	 * Gets the reference for attribute wsAuthAmt.
	 * @return the wsAuthAmt attribute reference
	 */
	public ElementaryRangeReference getWsAuthAmtReference() {
		return wsAuthAmt.getReference();
	}

	/**
	 * Getter for wsAuthAmt attribute.
	 * @return wsAuthAmt attribute
	 */
	public String getWsAuthAmt() {
		return wsAuthAmt.getValue();
	}

	/**
	 * Setter for wsAuthAmt attribute.
	 * @param wsAuthAmt the new value of wsAuthAmt
	 */
	public void setWsAuthAmt(String wsAuthAmt) {
		this.wsAuthAmt.setValue(wsAuthAmt);
	}
	/**
	 * Gets the reference for attribute wsAuthDate.
	 * @return the wsAuthDate attribute reference
	 */
	public ElementaryRangeReference getWsAuthDateReference() {
		return wsAuthDate.getReference();
	}

	/**
	 * Getter for wsAuthDate attribute.
	 * @return wsAuthDate attribute
	 */
	public String getWsAuthDate() {
		return wsAuthDate.getValue();
	}

	/**
	 * Setter for wsAuthDate attribute.
	 * @param wsAuthDate the new value of wsAuthDate
	 */
	public void setWsAuthDate(String wsAuthDate) {
		this.wsAuthDate.setValue(wsAuthDate);
	}
	/**
	 * Gets the reference for attribute wsAuthTime.
	 * @return the wsAuthTime attribute reference
	 */
	public ElementaryRangeReference getWsAuthTimeReference() {
		return wsAuthTime.getReference();
	}

	/**
	 * Getter for wsAuthTime attribute.
	 * @return wsAuthTime attribute
	 */
	public String getWsAuthTime() {
		return wsAuthTime.getValue();
	}

	/**
	 * Setter for wsAuthTime attribute.
	 * @param wsAuthTime the new value of wsAuthTime
	 */
	public void setWsAuthTime(String wsAuthTime) {
		this.wsAuthTime.setValue(wsAuthTime);
	}
}
