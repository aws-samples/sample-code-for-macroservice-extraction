package com.company.app.copaus2c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity Dfhcommarea.
 * 
 * <p>About 'wsAcctId' field, <br>
 * </p>
 * 
 * <p>About 'wsCustId' field, <br>
 * </p>
 * 
 * <p>About 'wsFraudAuthRecord' field, <br>uml entity: com.company.app.copaus2c.business.model.WsFraudAuthRecord
 * <br></p>
 * 
 * <p>About 'wsFraudStatusRecord' field, <br>uml entity: com.company.app.copaus2c.business.model.WsFraudStatusRecord
 * <br></p>
 * 
 * @see RecordEntity
 */
public class Dfhcommarea extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsAcctId = new Elementary(root,new ZonedType(11, 0, false));
	private final Elementary wsCustId = new Elementary(root,new ZonedType(9, 0, false));
	private final Group wsFraudAuthRecord = new Group(root);
	
	/**
	 * ****************************************************************
	 * IMS SEGMENT - PENDING AUTHORIZATION DETAILS
	 * ****************************************************************
	 * Copyright Amazon.com, Inc. or its affiliates.
	 * All Rights Reserved.
	 * 
	 * Licensed under the Apache License, Version 2.0 (the "License").
	 * You may not use this file except in compliance with the License.
	 * You may obtain a copy of the License at
	 * 
	 * http://www.apache.org/licenses/LICENSE-2.0
	 * 
	 * Unless required by applicable law or agreed to in writing,
	 * software distributed under the License is distributed on an
	 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
	 * either express or implied. See the License for the specific
	 * language governing permissions and limitations under the License
	 * ****************************************************************
	 */
	private final Group paAuthorizationKey = new Group(wsFraudAuthRecord);
	private final Elementary paAuthDate9c = new Elementary(paAuthorizationKey,new PackedType(5, 0, false, false, true));
	private final Elementary paAuthTime9c = new Elementary(paAuthorizationKey,new PackedType(9, 0, false, false, true));
	private final Elementary paAuthOrigDate = new Elementary(wsFraudAuthRecord,new AlphanumericType(6));
	private final Elementary paAuthOrigTime = new Elementary(wsFraudAuthRecord,new AlphanumericType(6));
	private final Elementary paCardNum = new Elementary(wsFraudAuthRecord,new AlphanumericType(16));
	private final Elementary paAuthType = new Elementary(wsFraudAuthRecord,new AlphanumericType(4));
	private final Elementary paCardExpiryDate = new Elementary(wsFraudAuthRecord,new AlphanumericType(4));
	private final Elementary paMessageType = new Elementary(wsFraudAuthRecord,new AlphanumericType(6));
	private final Elementary paMessageSource = new Elementary(wsFraudAuthRecord,new AlphanumericType(6));
	private final Elementary paAuthIdCode = new Elementary(wsFraudAuthRecord,new AlphanumericType(6));
	private final Elementary paAuthRespCode = new Elementary(wsFraudAuthRecord,new AlphanumericType(2));
	private final ConditionName paAuthApproved=new ConditionName(paAuthRespCode,"00");
	private final Elementary paAuthRespReason = new Elementary(wsFraudAuthRecord,new AlphanumericType(4));
	private final Elementary paProcessingCode = new Elementary(wsFraudAuthRecord,new ZonedType(6, 0, false));
	private final Elementary paTransactionAmt = new Elementary(wsFraudAuthRecord,new PackedType(10, 2, false, false, true));
	private final Elementary paApprovedAmt = new Elementary(wsFraudAuthRecord,new PackedType(10, 2, false, false, true));
	private final Elementary paMerchantCatagoryCode = new Elementary(wsFraudAuthRecord,new AlphanumericType(4));
	private final Elementary paAcqrCountryCode = new Elementary(wsFraudAuthRecord,new AlphanumericType(3));
	private final Elementary paPosEntryMode = new Elementary(wsFraudAuthRecord,new ZonedType(2, 0, false));
	private final Elementary paMerchantId = new Elementary(wsFraudAuthRecord,new AlphanumericType(15));
	private final Elementary paMerchantName = new Elementary(wsFraudAuthRecord,new AlphanumericType(22));
	private final Elementary paMerchantCity = new Elementary(wsFraudAuthRecord,new AlphanumericType(13));
	private final Elementary paMerchantState = new Elementary(wsFraudAuthRecord,new AlphanumericType(2));
	private final Elementary paMerchantZip = new Elementary(wsFraudAuthRecord,new AlphanumericType(9));
	private final Elementary paTransactionId = new Elementary(wsFraudAuthRecord,new AlphanumericType(15));
	private final Elementary paMatchStatus = new Elementary(wsFraudAuthRecord,new AlphanumericType(1));
	private final ConditionName paMatchPending=new ConditionName(paMatchStatus,"P");
	private final ConditionName paMatchAuthDeclined=new ConditionName(paMatchStatus,"D");
	private final ConditionName paMatchPendingExpired=new ConditionName(paMatchStatus,"E");
	private final ConditionName paMatchedWithTran=new ConditionName(paMatchStatus,"M");
	private final Elementary paAuthFraud = new Elementary(wsFraudAuthRecord,new AlphanumericType(1));
	private final ConditionName paFraudConfirmed=new ConditionName(paAuthFraud,"F");
	private final ConditionName paFraudRemoved=new ConditionName(paAuthFraud,"R");
	private final Elementary paFraudRptDate = new Elementary(wsFraudAuthRecord,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(wsFraudAuthRecord,new AlphanumericType(17));
	private final Group wsFraudStatusRecord = new Group(root);
	private final Elementary wsFrdAction = new Elementary(wsFraudStatusRecord,new AlphanumericType(1));
	private final ConditionName wsReportFraud=new ConditionName(wsFrdAction,"F");
	private final ConditionName wsRemoveFraud=new ConditionName(wsFrdAction,"R");
	private final Elementary wsFrdUpdateStatus = new Elementary(wsFraudStatusRecord,new AlphanumericType(1));
	private final ConditionName wsFrdUpdtSuccess=new ConditionName(wsFrdUpdateStatus,"S");
	private final ConditionName wsFrdUpdtFailed=new ConditionName(wsFrdUpdateStatus,"F");
	private final Elementary wsFrdActMsg = new Elementary(wsFraudStatusRecord,new AlphanumericType(50));
	
	/**
	 * Instantiate a new Dfhcommarea with a default record.
	 * @param configuration the configuration
	 */
	public Dfhcommarea(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Dfhcommarea bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Dfhcommarea(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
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
	 * Gets the reference for attribute wsCustId.
	 * @return the wsCustId attribute reference
	 */
	public ElementaryRangeReference getWsCustIdReference() {
		return wsCustId.getReference();
	}

	/**
	 * Getter for wsCustId attribute.
	 * @return wsCustId attribute
	 */
	public int getWsCustId() {
		return wsCustId.getValue();
	}

	/**
	 * Setter for wsCustId attribute.
	 * @param wsCustId the new value of wsCustId
	 */
	public void setWsCustId(int wsCustId) {
		this.wsCustId.setValue(wsCustId);
	}
	
	/**
	 * Gets the reference for attribute wsFraudAuthRecord.
	 * @return the wsFraudAuthRecord attribute reference
	 */
	public RangeReference getWsFraudAuthRecordReference() {
		return wsFraudAuthRecord.getReference();
	}	
				
	/**
	 * Setter for wsFraudAuthRecord .
	 */
   	public void setWsFraudAuthRecord(RangeReference reference) {
       	wsFraudAuthRecord.getReference().setBytes(reference.getBytes());
   	}
 
	
	/**
	 * Gets the reference for attribute paAuthorizationKey.
	 * @return the paAuthorizationKey attribute reference
	 */
	public RangeReference getPaAuthorizationKeyReference() {
		return paAuthorizationKey.getReference();
	}	
				
	/**
	 * Setter for paAuthorizationKey .
	 */
   	public void setPaAuthorizationKey(RangeReference reference) {
       	paAuthorizationKey.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute paAuthDate9c.
	 * @return the paAuthDate9c attribute reference
	 */
	public ElementaryRangeReference getPaAuthDate9cReference() {
		return paAuthDate9c.getReference();
	}

	/**
	 * Getter for paAuthDate9c attribute.
	 * @return paAuthDate9c attribute
	 */
	public int getPaAuthDate9c() {
		return paAuthDate9c.getValue();
	}

	/**
	 * Setter for paAuthDate9c attribute.
	 * @param paAuthDate9c the new value of paAuthDate9c
	 */
	public void setPaAuthDate9c(int paAuthDate9c) {
		this.paAuthDate9c.setValue(paAuthDate9c);
	}
	/**
	 * Gets the reference for attribute paAuthTime9c.
	 * @return the paAuthTime9c attribute reference
	 */
	public ElementaryRangeReference getPaAuthTime9cReference() {
		return paAuthTime9c.getReference();
	}

	/**
	 * Getter for paAuthTime9c attribute.
	 * @return paAuthTime9c attribute
	 */
	public int getPaAuthTime9c() {
		return paAuthTime9c.getValue();
	}

	/**
	 * Setter for paAuthTime9c attribute.
	 * @param paAuthTime9c the new value of paAuthTime9c
	 */
	public void setPaAuthTime9c(int paAuthTime9c) {
		this.paAuthTime9c.setValue(paAuthTime9c);
	}
	/**
	 * Gets the reference for attribute paAuthOrigDate.
	 * @return the paAuthOrigDate attribute reference
	 */
	public ElementaryRangeReference getPaAuthOrigDateReference() {
		return paAuthOrigDate.getReference();
	}

	/**
	 * Getter for paAuthOrigDate attribute.
	 * @return paAuthOrigDate attribute
	 */
	public String getPaAuthOrigDate() {
		return paAuthOrigDate.getValue();
	}

	/**
	 * Setter for paAuthOrigDate attribute.
	 * @param paAuthOrigDate the new value of paAuthOrigDate
	 */
	public void setPaAuthOrigDate(String paAuthOrigDate) {
		this.paAuthOrigDate.setValue(paAuthOrigDate);
	}
	/**
	 * Gets the reference for attribute paAuthOrigTime.
	 * @return the paAuthOrigTime attribute reference
	 */
	public ElementaryRangeReference getPaAuthOrigTimeReference() {
		return paAuthOrigTime.getReference();
	}

	/**
	 * Getter for paAuthOrigTime attribute.
	 * @return paAuthOrigTime attribute
	 */
	public String getPaAuthOrigTime() {
		return paAuthOrigTime.getValue();
	}

	/**
	 * Setter for paAuthOrigTime attribute.
	 * @param paAuthOrigTime the new value of paAuthOrigTime
	 */
	public void setPaAuthOrigTime(String paAuthOrigTime) {
		this.paAuthOrigTime.setValue(paAuthOrigTime);
	}
	/**
	 * Gets the reference for attribute paCardNum.
	 * @return the paCardNum attribute reference
	 */
	public ElementaryRangeReference getPaCardNumReference() {
		return paCardNum.getReference();
	}

	/**
	 * Getter for paCardNum attribute.
	 * @return paCardNum attribute
	 */
	public String getPaCardNum() {
		return paCardNum.getValue();
	}

	/**
	 * Setter for paCardNum attribute.
	 * @param paCardNum the new value of paCardNum
	 */
	public void setPaCardNum(String paCardNum) {
		this.paCardNum.setValue(paCardNum);
	}
	/**
	 * Gets the reference for attribute paAuthType.
	 * @return the paAuthType attribute reference
	 */
	public ElementaryRangeReference getPaAuthTypeReference() {
		return paAuthType.getReference();
	}

	/**
	 * Getter for paAuthType attribute.
	 * @return paAuthType attribute
	 */
	public String getPaAuthType() {
		return paAuthType.getValue();
	}

	/**
	 * Setter for paAuthType attribute.
	 * @param paAuthType the new value of paAuthType
	 */
	public void setPaAuthType(String paAuthType) {
		this.paAuthType.setValue(paAuthType);
	}
	/**
	 * Gets the reference for attribute paCardExpiryDate.
	 * @return the paCardExpiryDate attribute reference
	 */
	public ElementaryRangeReference getPaCardExpiryDateReference() {
		return paCardExpiryDate.getReference();
	}

	/**
	 * Getter for paCardExpiryDate attribute.
	 * @return paCardExpiryDate attribute
	 */
	public String getPaCardExpiryDate() {
		return paCardExpiryDate.getValue();
	}

	/**
	 * Setter for paCardExpiryDate attribute.
	 * @param paCardExpiryDate the new value of paCardExpiryDate
	 */
	public void setPaCardExpiryDate(String paCardExpiryDate) {
		this.paCardExpiryDate.setValue(paCardExpiryDate);
	}
	/**
	 * Gets the reference for attribute paMessageType.
	 * @return the paMessageType attribute reference
	 */
	public ElementaryRangeReference getPaMessageTypeReference() {
		return paMessageType.getReference();
	}

	/**
	 * Getter for paMessageType attribute.
	 * @return paMessageType attribute
	 */
	public String getPaMessageType() {
		return paMessageType.getValue();
	}

	/**
	 * Setter for paMessageType attribute.
	 * @param paMessageType the new value of paMessageType
	 */
	public void setPaMessageType(String paMessageType) {
		this.paMessageType.setValue(paMessageType);
	}
	/**
	 * Gets the reference for attribute paMessageSource.
	 * @return the paMessageSource attribute reference
	 */
	public ElementaryRangeReference getPaMessageSourceReference() {
		return paMessageSource.getReference();
	}

	/**
	 * Getter for paMessageSource attribute.
	 * @return paMessageSource attribute
	 */
	public String getPaMessageSource() {
		return paMessageSource.getValue();
	}

	/**
	 * Setter for paMessageSource attribute.
	 * @param paMessageSource the new value of paMessageSource
	 */
	public void setPaMessageSource(String paMessageSource) {
		this.paMessageSource.setValue(paMessageSource);
	}
	/**
	 * Gets the reference for attribute paAuthIdCode.
	 * @return the paAuthIdCode attribute reference
	 */
	public ElementaryRangeReference getPaAuthIdCodeReference() {
		return paAuthIdCode.getReference();
	}

	/**
	 * Getter for paAuthIdCode attribute.
	 * @return paAuthIdCode attribute
	 */
	public String getPaAuthIdCode() {
		return paAuthIdCode.getValue();
	}

	/**
	 * Setter for paAuthIdCode attribute.
	 * @param paAuthIdCode the new value of paAuthIdCode
	 */
	public void setPaAuthIdCode(String paAuthIdCode) {
		this.paAuthIdCode.setValue(paAuthIdCode);
	}
	/**
	 * Gets the reference for attribute paAuthRespCode.
	 * @return the paAuthRespCode attribute reference
	 */
	public ElementaryRangeReference getPaAuthRespCodeReference() {
		return paAuthRespCode.getReference();
	}

	/**
	 * Getter for paAuthRespCode attribute.
	 * @return paAuthRespCode attribute
	 */
	public String getPaAuthRespCode() {
		return paAuthRespCode.getValue();
	}

	/**
	 * Setter for paAuthRespCode attribute.
	 * @param paAuthRespCode the new value of paAuthRespCode
	 */
	public void setPaAuthRespCode(String paAuthRespCode) {
		this.paAuthRespCode.setValue(paAuthRespCode);
	}
	/**
	 * Gets the reference for attribute paAuthApproved.
	 * @return the paAuthApproved attribute reference
	 */
	public ConditionReference getPaAuthApprovedReference() {
		return paAuthRespCode.getCondition(paAuthApproved);	
	}

	/**
	 * Getter for paAuthApproved attribute.
	 * @return paAuthApproved attribute
	 */
	public boolean isPaAuthApproved() {
		return getPaAuthApprovedReference().getValue();	
	}

	/**
	 * Setter for paAuthApproved attribute.
	 * @param paAuthApproved the new value of paAuthApproved
	 */
	public void setPaAuthApproved(boolean paAuthApproved) {
		getPaAuthApprovedReference().setValue(paAuthApproved);	
	}
	/**
	 * Gets the reference for attribute paAuthRespReason.
	 * @return the paAuthRespReason attribute reference
	 */
	public ElementaryRangeReference getPaAuthRespReasonReference() {
		return paAuthRespReason.getReference();
	}

	/**
	 * Getter for paAuthRespReason attribute.
	 * @return paAuthRespReason attribute
	 */
	public String getPaAuthRespReason() {
		return paAuthRespReason.getValue();
	}

	/**
	 * Setter for paAuthRespReason attribute.
	 * @param paAuthRespReason the new value of paAuthRespReason
	 */
	public void setPaAuthRespReason(String paAuthRespReason) {
		this.paAuthRespReason.setValue(paAuthRespReason);
	}
	/**
	 * Gets the reference for attribute paProcessingCode.
	 * @return the paProcessingCode attribute reference
	 */
	public ElementaryRangeReference getPaProcessingCodeReference() {
		return paProcessingCode.getReference();
	}

	/**
	 * Getter for paProcessingCode attribute.
	 * @return paProcessingCode attribute
	 */
	public int getPaProcessingCode() {
		return paProcessingCode.getValue();
	}

	/**
	 * Setter for paProcessingCode attribute.
	 * @param paProcessingCode the new value of paProcessingCode
	 */
	public void setPaProcessingCode(int paProcessingCode) {
		this.paProcessingCode.setValue(paProcessingCode);
	}
	/**
	 * Gets the reference for attribute paTransactionAmt.
	 * @return the paTransactionAmt attribute reference
	 */
	public ElementaryRangeReference getPaTransactionAmtReference() {
		return paTransactionAmt.getReference();
	}

	/**
	 * Getter for paTransactionAmt attribute.
	 * @return paTransactionAmt attribute
	 */
	public BigDecimal getPaTransactionAmt() {
		return paTransactionAmt.getValue();
	}

	/**
	 * Setter for paTransactionAmt attribute.
	 * @param paTransactionAmt the new value of paTransactionAmt
	 */
	public void setPaTransactionAmt(BigDecimal paTransactionAmt) {
		this.paTransactionAmt.setValue(paTransactionAmt);
	}
	/**
	 * Gets the reference for attribute paApprovedAmt.
	 * @return the paApprovedAmt attribute reference
	 */
	public ElementaryRangeReference getPaApprovedAmtReference() {
		return paApprovedAmt.getReference();
	}

	/**
	 * Getter for paApprovedAmt attribute.
	 * @return paApprovedAmt attribute
	 */
	public BigDecimal getPaApprovedAmt() {
		return paApprovedAmt.getValue();
	}

	/**
	 * Setter for paApprovedAmt attribute.
	 * @param paApprovedAmt the new value of paApprovedAmt
	 */
	public void setPaApprovedAmt(BigDecimal paApprovedAmt) {
		this.paApprovedAmt.setValue(paApprovedAmt);
	}
	/**
	 * Gets the reference for attribute paMerchantCatagoryCode.
	 * @return the paMerchantCatagoryCode attribute reference
	 */
	public ElementaryRangeReference getPaMerchantCatagoryCodeReference() {
		return paMerchantCatagoryCode.getReference();
	}

	/**
	 * Getter for paMerchantCatagoryCode attribute.
	 * @return paMerchantCatagoryCode attribute
	 */
	public String getPaMerchantCatagoryCode() {
		return paMerchantCatagoryCode.getValue();
	}

	/**
	 * Setter for paMerchantCatagoryCode attribute.
	 * @param paMerchantCatagoryCode the new value of paMerchantCatagoryCode
	 */
	public void setPaMerchantCatagoryCode(String paMerchantCatagoryCode) {
		this.paMerchantCatagoryCode.setValue(paMerchantCatagoryCode);
	}
	/**
	 * Gets the reference for attribute paAcqrCountryCode.
	 * @return the paAcqrCountryCode attribute reference
	 */
	public ElementaryRangeReference getPaAcqrCountryCodeReference() {
		return paAcqrCountryCode.getReference();
	}

	/**
	 * Getter for paAcqrCountryCode attribute.
	 * @return paAcqrCountryCode attribute
	 */
	public String getPaAcqrCountryCode() {
		return paAcqrCountryCode.getValue();
	}

	/**
	 * Setter for paAcqrCountryCode attribute.
	 * @param paAcqrCountryCode the new value of paAcqrCountryCode
	 */
	public void setPaAcqrCountryCode(String paAcqrCountryCode) {
		this.paAcqrCountryCode.setValue(paAcqrCountryCode);
	}
	/**
	 * Gets the reference for attribute paPosEntryMode.
	 * @return the paPosEntryMode attribute reference
	 */
	public ElementaryRangeReference getPaPosEntryModeReference() {
		return paPosEntryMode.getReference();
	}

	/**
	 * Getter for paPosEntryMode attribute.
	 * @return paPosEntryMode attribute
	 */
	public int getPaPosEntryMode() {
		return paPosEntryMode.getValue();
	}

	/**
	 * Setter for paPosEntryMode attribute.
	 * @param paPosEntryMode the new value of paPosEntryMode
	 */
	public void setPaPosEntryMode(int paPosEntryMode) {
		this.paPosEntryMode.setValue(paPosEntryMode);
	}
	/**
	 * Gets the reference for attribute paMerchantId.
	 * @return the paMerchantId attribute reference
	 */
	public ElementaryRangeReference getPaMerchantIdReference() {
		return paMerchantId.getReference();
	}

	/**
	 * Getter for paMerchantId attribute.
	 * @return paMerchantId attribute
	 */
	public String getPaMerchantId() {
		return paMerchantId.getValue();
	}

	/**
	 * Setter for paMerchantId attribute.
	 * @param paMerchantId the new value of paMerchantId
	 */
	public void setPaMerchantId(String paMerchantId) {
		this.paMerchantId.setValue(paMerchantId);
	}
	/**
	 * Gets the reference for attribute paMerchantName.
	 * @return the paMerchantName attribute reference
	 */
	public ElementaryRangeReference getPaMerchantNameReference() {
		return paMerchantName.getReference();
	}

	/**
	 * Getter for paMerchantName attribute.
	 * @return paMerchantName attribute
	 */
	public String getPaMerchantName() {
		return paMerchantName.getValue();
	}

	/**
	 * Setter for paMerchantName attribute.
	 * @param paMerchantName the new value of paMerchantName
	 */
	public void setPaMerchantName(String paMerchantName) {
		this.paMerchantName.setValue(paMerchantName);
	}
	/**
	 * Gets the reference for attribute paMerchantCity.
	 * @return the paMerchantCity attribute reference
	 */
	public ElementaryRangeReference getPaMerchantCityReference() {
		return paMerchantCity.getReference();
	}

	/**
	 * Getter for paMerchantCity attribute.
	 * @return paMerchantCity attribute
	 */
	public String getPaMerchantCity() {
		return paMerchantCity.getValue();
	}

	/**
	 * Setter for paMerchantCity attribute.
	 * @param paMerchantCity the new value of paMerchantCity
	 */
	public void setPaMerchantCity(String paMerchantCity) {
		this.paMerchantCity.setValue(paMerchantCity);
	}
	/**
	 * Gets the reference for attribute paMerchantState.
	 * @return the paMerchantState attribute reference
	 */
	public ElementaryRangeReference getPaMerchantStateReference() {
		return paMerchantState.getReference();
	}

	/**
	 * Getter for paMerchantState attribute.
	 * @return paMerchantState attribute
	 */
	public String getPaMerchantState() {
		return paMerchantState.getValue();
	}

	/**
	 * Setter for paMerchantState attribute.
	 * @param paMerchantState the new value of paMerchantState
	 */
	public void setPaMerchantState(String paMerchantState) {
		this.paMerchantState.setValue(paMerchantState);
	}
	/**
	 * Gets the reference for attribute paMerchantZip.
	 * @return the paMerchantZip attribute reference
	 */
	public ElementaryRangeReference getPaMerchantZipReference() {
		return paMerchantZip.getReference();
	}

	/**
	 * Getter for paMerchantZip attribute.
	 * @return paMerchantZip attribute
	 */
	public String getPaMerchantZip() {
		return paMerchantZip.getValue();
	}

	/**
	 * Setter for paMerchantZip attribute.
	 * @param paMerchantZip the new value of paMerchantZip
	 */
	public void setPaMerchantZip(String paMerchantZip) {
		this.paMerchantZip.setValue(paMerchantZip);
	}
	/**
	 * Gets the reference for attribute paTransactionId.
	 * @return the paTransactionId attribute reference
	 */
	public ElementaryRangeReference getPaTransactionIdReference() {
		return paTransactionId.getReference();
	}

	/**
	 * Getter for paTransactionId attribute.
	 * @return paTransactionId attribute
	 */
	public String getPaTransactionId() {
		return paTransactionId.getValue();
	}

	/**
	 * Setter for paTransactionId attribute.
	 * @param paTransactionId the new value of paTransactionId
	 */
	public void setPaTransactionId(String paTransactionId) {
		this.paTransactionId.setValue(paTransactionId);
	}
	/**
	 * Gets the reference for attribute paMatchStatus.
	 * @return the paMatchStatus attribute reference
	 */
	public ElementaryRangeReference getPaMatchStatusReference() {
		return paMatchStatus.getReference();
	}

	/**
	 * Getter for paMatchStatus attribute.
	 * @return paMatchStatus attribute
	 */
	public String getPaMatchStatus() {
		return paMatchStatus.getValue();
	}

	/**
	 * Setter for paMatchStatus attribute.
	 * @param paMatchStatus the new value of paMatchStatus
	 */
	public void setPaMatchStatus(String paMatchStatus) {
		this.paMatchStatus.setValue(paMatchStatus);
	}
	/**
	 * Gets the reference for attribute paMatchPending.
	 * @return the paMatchPending attribute reference
	 */
	public ConditionReference getPaMatchPendingReference() {
		return paMatchStatus.getCondition(paMatchPending);	
	}

	/**
	 * Getter for paMatchPending attribute.
	 * @return paMatchPending attribute
	 */
	public boolean isPaMatchPending() {
		return getPaMatchPendingReference().getValue();	
	}

	/**
	 * Setter for paMatchPending attribute.
	 * @param paMatchPending the new value of paMatchPending
	 */
	public void setPaMatchPending(boolean paMatchPending) {
		getPaMatchPendingReference().setValue(paMatchPending);	
	}
	/**
	 * Gets the reference for attribute paMatchAuthDeclined.
	 * @return the paMatchAuthDeclined attribute reference
	 */
	public ConditionReference getPaMatchAuthDeclinedReference() {
		return paMatchStatus.getCondition(paMatchAuthDeclined);	
	}

	/**
	 * Getter for paMatchAuthDeclined attribute.
	 * @return paMatchAuthDeclined attribute
	 */
	public boolean isPaMatchAuthDeclined() {
		return getPaMatchAuthDeclinedReference().getValue();	
	}

	/**
	 * Setter for paMatchAuthDeclined attribute.
	 * @param paMatchAuthDeclined the new value of paMatchAuthDeclined
	 */
	public void setPaMatchAuthDeclined(boolean paMatchAuthDeclined) {
		getPaMatchAuthDeclinedReference().setValue(paMatchAuthDeclined);	
	}
	/**
	 * Gets the reference for attribute paMatchPendingExpired.
	 * @return the paMatchPendingExpired attribute reference
	 */
	public ConditionReference getPaMatchPendingExpiredReference() {
		return paMatchStatus.getCondition(paMatchPendingExpired);	
	}

	/**
	 * Getter for paMatchPendingExpired attribute.
	 * @return paMatchPendingExpired attribute
	 */
	public boolean isPaMatchPendingExpired() {
		return getPaMatchPendingExpiredReference().getValue();	
	}

	/**
	 * Setter for paMatchPendingExpired attribute.
	 * @param paMatchPendingExpired the new value of paMatchPendingExpired
	 */
	public void setPaMatchPendingExpired(boolean paMatchPendingExpired) {
		getPaMatchPendingExpiredReference().setValue(paMatchPendingExpired);	
	}
	/**
	 * Gets the reference for attribute paMatchedWithTran.
	 * @return the paMatchedWithTran attribute reference
	 */
	public ConditionReference getPaMatchedWithTranReference() {
		return paMatchStatus.getCondition(paMatchedWithTran);	
	}

	/**
	 * Getter for paMatchedWithTran attribute.
	 * @return paMatchedWithTran attribute
	 */
	public boolean isPaMatchedWithTran() {
		return getPaMatchedWithTranReference().getValue();	
	}

	/**
	 * Setter for paMatchedWithTran attribute.
	 * @param paMatchedWithTran the new value of paMatchedWithTran
	 */
	public void setPaMatchedWithTran(boolean paMatchedWithTran) {
		getPaMatchedWithTranReference().setValue(paMatchedWithTran);	
	}
	/**
	 * Gets the reference for attribute paAuthFraud.
	 * @return the paAuthFraud attribute reference
	 */
	public ElementaryRangeReference getPaAuthFraudReference() {
		return paAuthFraud.getReference();
	}

	/**
	 * Getter for paAuthFraud attribute.
	 * @return paAuthFraud attribute
	 */
	public String getPaAuthFraud() {
		return paAuthFraud.getValue();
	}

	/**
	 * Setter for paAuthFraud attribute.
	 * @param paAuthFraud the new value of paAuthFraud
	 */
	public void setPaAuthFraud(String paAuthFraud) {
		this.paAuthFraud.setValue(paAuthFraud);
	}
	/**
	 * Gets the reference for attribute paFraudConfirmed.
	 * @return the paFraudConfirmed attribute reference
	 */
	public ConditionReference getPaFraudConfirmedReference() {
		return paAuthFraud.getCondition(paFraudConfirmed);	
	}

	/**
	 * Getter for paFraudConfirmed attribute.
	 * @return paFraudConfirmed attribute
	 */
	public boolean isPaFraudConfirmed() {
		return getPaFraudConfirmedReference().getValue();	
	}

	/**
	 * Setter for paFraudConfirmed attribute.
	 * @param paFraudConfirmed the new value of paFraudConfirmed
	 */
	public void setPaFraudConfirmed(boolean paFraudConfirmed) {
		getPaFraudConfirmedReference().setValue(paFraudConfirmed);	
	}
	/**
	 * Gets the reference for attribute paFraudRemoved.
	 * @return the paFraudRemoved attribute reference
	 */
	public ConditionReference getPaFraudRemovedReference() {
		return paAuthFraud.getCondition(paFraudRemoved);	
	}

	/**
	 * Getter for paFraudRemoved attribute.
	 * @return paFraudRemoved attribute
	 */
	public boolean isPaFraudRemoved() {
		return getPaFraudRemovedReference().getValue();	
	}

	/**
	 * Setter for paFraudRemoved attribute.
	 * @param paFraudRemoved the new value of paFraudRemoved
	 */
	public void setPaFraudRemoved(boolean paFraudRemoved) {
		getPaFraudRemovedReference().setValue(paFraudRemoved);	
	}
	/**
	 * Gets the reference for attribute paFraudRptDate.
	 * @return the paFraudRptDate attribute reference
	 */
	public ElementaryRangeReference getPaFraudRptDateReference() {
		return paFraudRptDate.getReference();
	}

	/**
	 * Getter for paFraudRptDate attribute.
	 * @return paFraudRptDate attribute
	 */
	public String getPaFraudRptDate() {
		return paFraudRptDate.getValue();
	}

	/**
	 * Setter for paFraudRptDate attribute.
	 * @param paFraudRptDate the new value of paFraudRptDate
	 */
	public void setPaFraudRptDate(String paFraudRptDate) {
		this.paFraudRptDate.setValue(paFraudRptDate);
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
