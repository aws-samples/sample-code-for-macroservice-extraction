package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.NumericEditedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity PendingAuthRequest.
<pre>
 * 
 * Legacy Documentation:<br>
 *  * Ver:4 **<br>
 *  ****************************************************************<br>
 *  *  End of CMQGMOV                                              *<br>
 *  ****************************************************************<br>
 *  ----------------------------------------------------------------*<br>
 *    STAGING COPYBOOKS<br>
 *  ----------------------------------------------------------------*<br>
 *  - PENDING AUTHORIZATION REQUEST LAYOUT<br>
</pre>
 * 
 * <p>About 'paRqAuthDate' field, <br>
 *  ****************************************************************<br>
 *     PENDING AUTHORIZATION REQUEST<br>
 *  ****************************************************************<br>
 *   Copyright Amazon.com, Inc. or its affiliates.<br>
 *   All Rights Reserved.<br>
 *  <br>
 *   Licensed under the Apache License, Version 2.0 (the "License").<br>
 *   You may not use this file except in compliance with the License.<br>
 *   You may obtain a copy of the License at<br>
 *  <br>
 *      http://www.apache.org/licenses/LICENSE-2.0<br>
 *  <br>
 *   Unless required by applicable law or agreed to in writing,<br>
 *   software distributed under the License is distributed on an<br>
 *   "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,<br>
 *   either express or implied. See the License for the specific<br>
 *   language governing permissions and limitations under the License<br>
 *  ****************************************************************<br></p>
 * 
 * <p>About 'paRqAuthTime' field, <br>
 * </p>
 * 
 * <p>About 'paRqCardNum' field, <br>
 * </p>
 * 
 * <p>About 'paRqAuthType' field, <br>
 * </p>
 * 
 * <p>About 'paRqCardExpiryDate' field, <br>
 * </p>
 * 
 * <p>About 'paRqMessageType' field, <br>
 * </p>
 * 
 * <p>About 'paRqMessageSource' field, <br>
 * </p>
 * 
 * <p>About 'paRqProcessingCode' field, <br>
 * </p>
 * 
 * <p>About 'paRqTransactionAmt' field, <br>
 * </p>
 * 
 * <p>About 'paRqMerchantCatagoryCode' field, <br>
 * </p>
 * 
 * <p>About 'paRqAcqrCountryCode' field, <br>
 * </p>
 * 
 * <p>About 'paRqPosEntryMode' field, <br>
 * </p>
 * 
 * <p>About 'paRqMerchantId' field, <br>
 * </p>
 * 
 * <p>About 'paRqMerchantName' field, <br>
 * </p>
 * 
 * <p>About 'paRqMerchantCity' field, <br>
 * </p>
 * 
 * <p>About 'paRqMerchantState' field, <br>
 * </p>
 * 
 * <p>About 'paRqMerchantZip' field, <br>
 * </p>
 * 
 * <p>About 'paRqTransactionId' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class PendingAuthRequest extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * PENDING AUTHORIZATION REQUEST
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
	private final Elementary paRqAuthDate = new Elementary(root,new AlphanumericType(6));
	private final Elementary paRqAuthTime = new Elementary(root,new AlphanumericType(6));
	private final Elementary paRqCardNum = new Elementary(root,new AlphanumericType(16));
	private final Elementary paRqAuthType = new Elementary(root,new AlphanumericType(4));
	private final Elementary paRqCardExpiryDate = new Elementary(root,new AlphanumericType(4));
	private final Elementary paRqMessageType = new Elementary(root,new AlphanumericType(6));
	private final Elementary paRqMessageSource = new Elementary(root,new AlphanumericType(6));
	private final Elementary paRqProcessingCode = new Elementary(root,new ZonedType(6, 0, false));
	private final Elementary paRqTransactionAmt = new Elementary(root,new NumericEditedType("+9(10).99"));
	private final Elementary paRqMerchantCatagoryCode = new Elementary(root,new AlphanumericType(4));
	private final Elementary paRqAcqrCountryCode = new Elementary(root,new AlphanumericType(3));
	private final Elementary paRqPosEntryMode = new Elementary(root,new ZonedType(2, 0, false));
	private final Elementary paRqMerchantId = new Elementary(root,new AlphanumericType(15));
	private final Elementary paRqMerchantName = new Elementary(root,new AlphanumericType(22));
	private final Elementary paRqMerchantCity = new Elementary(root,new AlphanumericType(13));
	private final Elementary paRqMerchantState = new Elementary(root,new AlphanumericType(2));
	private final Elementary paRqMerchantZip = new Elementary(root,new AlphanumericType(9));
	private final Elementary paRqTransactionId = new Elementary(root,new AlphanumericType(15));
	
	/**
	 * Instantiate a new PendingAuthRequest with a default record.
	 * @param configuration the configuration
	 */
	public PendingAuthRequest(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new PendingAuthRequest bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public PendingAuthRequest(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute paRqAuthDate.
	 * @return the paRqAuthDate attribute reference
	 */
	public ElementaryRangeReference getPaRqAuthDateReference() {
		return paRqAuthDate.getReference();
	}

	/**
	 * Getter for paRqAuthDate attribute.
	 * @return paRqAuthDate attribute
	 */
	public String getPaRqAuthDate() {
		return paRqAuthDate.getValue();
	}

	/**
	 * Setter for paRqAuthDate attribute.
	 * @param paRqAuthDate the new value of paRqAuthDate
	 */
	public void setPaRqAuthDate(String paRqAuthDate) {
		this.paRqAuthDate.setValue(paRqAuthDate);
	}
	/**
	 * Gets the reference for attribute paRqAuthTime.
	 * @return the paRqAuthTime attribute reference
	 */
	public ElementaryRangeReference getPaRqAuthTimeReference() {
		return paRqAuthTime.getReference();
	}

	/**
	 * Getter for paRqAuthTime attribute.
	 * @return paRqAuthTime attribute
	 */
	public String getPaRqAuthTime() {
		return paRqAuthTime.getValue();
	}

	/**
	 * Setter for paRqAuthTime attribute.
	 * @param paRqAuthTime the new value of paRqAuthTime
	 */
	public void setPaRqAuthTime(String paRqAuthTime) {
		this.paRqAuthTime.setValue(paRqAuthTime);
	}
	/**
	 * Gets the reference for attribute paRqCardNum.
	 * @return the paRqCardNum attribute reference
	 */
	public ElementaryRangeReference getPaRqCardNumReference() {
		return paRqCardNum.getReference();
	}

	/**
	 * Getter for paRqCardNum attribute.
	 * @return paRqCardNum attribute
	 */
	public String getPaRqCardNum() {
		return paRqCardNum.getValue();
	}

	/**
	 * Setter for paRqCardNum attribute.
	 * @param paRqCardNum the new value of paRqCardNum
	 */
	public void setPaRqCardNum(String paRqCardNum) {
		this.paRqCardNum.setValue(paRqCardNum);
	}
	/**
	 * Gets the reference for attribute paRqAuthType.
	 * @return the paRqAuthType attribute reference
	 */
	public ElementaryRangeReference getPaRqAuthTypeReference() {
		return paRqAuthType.getReference();
	}

	/**
	 * Getter for paRqAuthType attribute.
	 * @return paRqAuthType attribute
	 */
	public String getPaRqAuthType() {
		return paRqAuthType.getValue();
	}

	/**
	 * Setter for paRqAuthType attribute.
	 * @param paRqAuthType the new value of paRqAuthType
	 */
	public void setPaRqAuthType(String paRqAuthType) {
		this.paRqAuthType.setValue(paRqAuthType);
	}
	/**
	 * Gets the reference for attribute paRqCardExpiryDate.
	 * @return the paRqCardExpiryDate attribute reference
	 */
	public ElementaryRangeReference getPaRqCardExpiryDateReference() {
		return paRqCardExpiryDate.getReference();
	}

	/**
	 * Getter for paRqCardExpiryDate attribute.
	 * @return paRqCardExpiryDate attribute
	 */
	public String getPaRqCardExpiryDate() {
		return paRqCardExpiryDate.getValue();
	}

	/**
	 * Setter for paRqCardExpiryDate attribute.
	 * @param paRqCardExpiryDate the new value of paRqCardExpiryDate
	 */
	public void setPaRqCardExpiryDate(String paRqCardExpiryDate) {
		this.paRqCardExpiryDate.setValue(paRqCardExpiryDate);
	}
	/**
	 * Gets the reference for attribute paRqMessageType.
	 * @return the paRqMessageType attribute reference
	 */
	public ElementaryRangeReference getPaRqMessageTypeReference() {
		return paRqMessageType.getReference();
	}

	/**
	 * Getter for paRqMessageType attribute.
	 * @return paRqMessageType attribute
	 */
	public String getPaRqMessageType() {
		return paRqMessageType.getValue();
	}

	/**
	 * Setter for paRqMessageType attribute.
	 * @param paRqMessageType the new value of paRqMessageType
	 */
	public void setPaRqMessageType(String paRqMessageType) {
		this.paRqMessageType.setValue(paRqMessageType);
	}
	/**
	 * Gets the reference for attribute paRqMessageSource.
	 * @return the paRqMessageSource attribute reference
	 */
	public ElementaryRangeReference getPaRqMessageSourceReference() {
		return paRqMessageSource.getReference();
	}

	/**
	 * Getter for paRqMessageSource attribute.
	 * @return paRqMessageSource attribute
	 */
	public String getPaRqMessageSource() {
		return paRqMessageSource.getValue();
	}

	/**
	 * Setter for paRqMessageSource attribute.
	 * @param paRqMessageSource the new value of paRqMessageSource
	 */
	public void setPaRqMessageSource(String paRqMessageSource) {
		this.paRqMessageSource.setValue(paRqMessageSource);
	}
	/**
	 * Gets the reference for attribute paRqProcessingCode.
	 * @return the paRqProcessingCode attribute reference
	 */
	public ElementaryRangeReference getPaRqProcessingCodeReference() {
		return paRqProcessingCode.getReference();
	}

	/**
	 * Getter for paRqProcessingCode attribute.
	 * @return paRqProcessingCode attribute
	 */
	public int getPaRqProcessingCode() {
		return paRqProcessingCode.getValue();
	}

	/**
	 * Setter for paRqProcessingCode attribute.
	 * @param paRqProcessingCode the new value of paRqProcessingCode
	 */
	public void setPaRqProcessingCode(int paRqProcessingCode) {
		this.paRqProcessingCode.setValue(paRqProcessingCode);
	}
	/**
	 * Gets the reference for attribute paRqTransactionAmt.
	 * @return the paRqTransactionAmt attribute reference
	 */
	public ElementaryRangeReference getPaRqTransactionAmtReference() {
		return paRqTransactionAmt.getReference();
	}

	/**
	 * Getter for paRqTransactionAmt attribute.
	 * @return paRqTransactionAmt attribute
	 */
	public String getPaRqTransactionAmt() {
		return paRqTransactionAmt.getValue();
	}

	/**
	 * Setter for paRqTransactionAmt attribute.
	 * @param paRqTransactionAmt the new value of paRqTransactionAmt
	 */
	public void setPaRqTransactionAmt(String paRqTransactionAmt) {
		this.paRqTransactionAmt.setValue(paRqTransactionAmt);
	}
	/**
	 * Gets the reference for attribute paRqMerchantCatagoryCode.
	 * @return the paRqMerchantCatagoryCode attribute reference
	 */
	public ElementaryRangeReference getPaRqMerchantCatagoryCodeReference() {
		return paRqMerchantCatagoryCode.getReference();
	}

	/**
	 * Getter for paRqMerchantCatagoryCode attribute.
	 * @return paRqMerchantCatagoryCode attribute
	 */
	public String getPaRqMerchantCatagoryCode() {
		return paRqMerchantCatagoryCode.getValue();
	}

	/**
	 * Setter for paRqMerchantCatagoryCode attribute.
	 * @param paRqMerchantCatagoryCode the new value of paRqMerchantCatagoryCode
	 */
	public void setPaRqMerchantCatagoryCode(String paRqMerchantCatagoryCode) {
		this.paRqMerchantCatagoryCode.setValue(paRqMerchantCatagoryCode);
	}
	/**
	 * Gets the reference for attribute paRqAcqrCountryCode.
	 * @return the paRqAcqrCountryCode attribute reference
	 */
	public ElementaryRangeReference getPaRqAcqrCountryCodeReference() {
		return paRqAcqrCountryCode.getReference();
	}

	/**
	 * Getter for paRqAcqrCountryCode attribute.
	 * @return paRqAcqrCountryCode attribute
	 */
	public String getPaRqAcqrCountryCode() {
		return paRqAcqrCountryCode.getValue();
	}

	/**
	 * Setter for paRqAcqrCountryCode attribute.
	 * @param paRqAcqrCountryCode the new value of paRqAcqrCountryCode
	 */
	public void setPaRqAcqrCountryCode(String paRqAcqrCountryCode) {
		this.paRqAcqrCountryCode.setValue(paRqAcqrCountryCode);
	}
	/**
	 * Gets the reference for attribute paRqPosEntryMode.
	 * @return the paRqPosEntryMode attribute reference
	 */
	public ElementaryRangeReference getPaRqPosEntryModeReference() {
		return paRqPosEntryMode.getReference();
	}

	/**
	 * Getter for paRqPosEntryMode attribute.
	 * @return paRqPosEntryMode attribute
	 */
	public int getPaRqPosEntryMode() {
		return paRqPosEntryMode.getValue();
	}

	/**
	 * Setter for paRqPosEntryMode attribute.
	 * @param paRqPosEntryMode the new value of paRqPosEntryMode
	 */
	public void setPaRqPosEntryMode(int paRqPosEntryMode) {
		this.paRqPosEntryMode.setValue(paRqPosEntryMode);
	}
	/**
	 * Gets the reference for attribute paRqMerchantId.
	 * @return the paRqMerchantId attribute reference
	 */
	public ElementaryRangeReference getPaRqMerchantIdReference() {
		return paRqMerchantId.getReference();
	}

	/**
	 * Getter for paRqMerchantId attribute.
	 * @return paRqMerchantId attribute
	 */
	public String getPaRqMerchantId() {
		return paRqMerchantId.getValue();
	}

	/**
	 * Setter for paRqMerchantId attribute.
	 * @param paRqMerchantId the new value of paRqMerchantId
	 */
	public void setPaRqMerchantId(String paRqMerchantId) {
		this.paRqMerchantId.setValue(paRqMerchantId);
	}
	/**
	 * Gets the reference for attribute paRqMerchantName.
	 * @return the paRqMerchantName attribute reference
	 */
	public ElementaryRangeReference getPaRqMerchantNameReference() {
		return paRqMerchantName.getReference();
	}

	/**
	 * Getter for paRqMerchantName attribute.
	 * @return paRqMerchantName attribute
	 */
	public String getPaRqMerchantName() {
		return paRqMerchantName.getValue();
	}

	/**
	 * Setter for paRqMerchantName attribute.
	 * @param paRqMerchantName the new value of paRqMerchantName
	 */
	public void setPaRqMerchantName(String paRqMerchantName) {
		this.paRqMerchantName.setValue(paRqMerchantName);
	}
	/**
	 * Gets the reference for attribute paRqMerchantCity.
	 * @return the paRqMerchantCity attribute reference
	 */
	public ElementaryRangeReference getPaRqMerchantCityReference() {
		return paRqMerchantCity.getReference();
	}

	/**
	 * Getter for paRqMerchantCity attribute.
	 * @return paRqMerchantCity attribute
	 */
	public String getPaRqMerchantCity() {
		return paRqMerchantCity.getValue();
	}

	/**
	 * Setter for paRqMerchantCity attribute.
	 * @param paRqMerchantCity the new value of paRqMerchantCity
	 */
	public void setPaRqMerchantCity(String paRqMerchantCity) {
		this.paRqMerchantCity.setValue(paRqMerchantCity);
	}
	/**
	 * Gets the reference for attribute paRqMerchantState.
	 * @return the paRqMerchantState attribute reference
	 */
	public ElementaryRangeReference getPaRqMerchantStateReference() {
		return paRqMerchantState.getReference();
	}

	/**
	 * Getter for paRqMerchantState attribute.
	 * @return paRqMerchantState attribute
	 */
	public String getPaRqMerchantState() {
		return paRqMerchantState.getValue();
	}

	/**
	 * Setter for paRqMerchantState attribute.
	 * @param paRqMerchantState the new value of paRqMerchantState
	 */
	public void setPaRqMerchantState(String paRqMerchantState) {
		this.paRqMerchantState.setValue(paRqMerchantState);
	}
	/**
	 * Gets the reference for attribute paRqMerchantZip.
	 * @return the paRqMerchantZip attribute reference
	 */
	public ElementaryRangeReference getPaRqMerchantZipReference() {
		return paRqMerchantZip.getReference();
	}

	/**
	 * Getter for paRqMerchantZip attribute.
	 * @return paRqMerchantZip attribute
	 */
	public String getPaRqMerchantZip() {
		return paRqMerchantZip.getValue();
	}

	/**
	 * Setter for paRqMerchantZip attribute.
	 * @param paRqMerchantZip the new value of paRqMerchantZip
	 */
	public void setPaRqMerchantZip(String paRqMerchantZip) {
		this.paRqMerchantZip.setValue(paRqMerchantZip);
	}
	/**
	 * Gets the reference for attribute paRqTransactionId.
	 * @return the paRqTransactionId attribute reference
	 */
	public ElementaryRangeReference getPaRqTransactionIdReference() {
		return paRqTransactionId.getReference();
	}

	/**
	 * Getter for paRqTransactionId attribute.
	 * @return paRqTransactionId attribute
	 */
	public String getPaRqTransactionId() {
		return paRqTransactionId.getValue();
	}

	/**
	 * Setter for paRqTransactionId attribute.
	 * @param paRqTransactionId the new value of paRqTransactionId
	 */
	public void setPaRqTransactionId(String paRqTransactionId) {
		this.paRqTransactionId.setValue(paRqTransactionId);
	}
}
