package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.NumericEditedType;
/**
 * Data simplifier entity PendingAuthResponse.
<pre>
 * 
 * Legacy Documentation:<br>
 *  - PENDING AUTHORIZATION RESPONSE LAYOUT<br>
</pre>
 * 
 * <p>About 'paRlCardNum' field, <br>
 *  ****************************************************************<br>
 *     PENDING AUTHORIZATION RESPONSE<br>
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
 * <p>About 'paRlTransactionId' field, <br>
 * </p>
 * 
 * <p>About 'paRlAuthIdCode' field, <br>
 * </p>
 * 
 * <p>About 'paRlAuthRespCode' field, <br>
 * </p>
 * 
 * <p>About 'paRlAuthRespReason' field, <br>
 * </p>
 * 
 * <p>About 'paRlApprovedAmt' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class PendingAuthResponse extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * PENDING AUTHORIZATION RESPONSE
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
	private final Elementary paRlCardNum = new Elementary(root,new AlphanumericType(16));
	private final Elementary paRlTransactionId = new Elementary(root,new AlphanumericType(15));
	private final Elementary paRlAuthIdCode = new Elementary(root,new AlphanumericType(6));
	private final Elementary paRlAuthRespCode = new Elementary(root,new AlphanumericType(2));
	private final Elementary paRlAuthRespReason = new Elementary(root,new AlphanumericType(4));
	private final Elementary paRlApprovedAmt = new Elementary(root,new NumericEditedType("+9(10).99"));
	
	/**
	 * Instantiate a new PendingAuthResponse with a default record.
	 * @param configuration the configuration
	 */
	public PendingAuthResponse(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new PendingAuthResponse bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public PendingAuthResponse(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute paRlCardNum.
	 * @return the paRlCardNum attribute reference
	 */
	public ElementaryRangeReference getPaRlCardNumReference() {
		return paRlCardNum.getReference();
	}

	/**
	 * Getter for paRlCardNum attribute.
	 * @return paRlCardNum attribute
	 */
	public String getPaRlCardNum() {
		return paRlCardNum.getValue();
	}

	/**
	 * Setter for paRlCardNum attribute.
	 * @param paRlCardNum the new value of paRlCardNum
	 */
	public void setPaRlCardNum(String paRlCardNum) {
		this.paRlCardNum.setValue(paRlCardNum);
	}
	/**
	 * Gets the reference for attribute paRlTransactionId.
	 * @return the paRlTransactionId attribute reference
	 */
	public ElementaryRangeReference getPaRlTransactionIdReference() {
		return paRlTransactionId.getReference();
	}

	/**
	 * Getter for paRlTransactionId attribute.
	 * @return paRlTransactionId attribute
	 */
	public String getPaRlTransactionId() {
		return paRlTransactionId.getValue();
	}

	/**
	 * Setter for paRlTransactionId attribute.
	 * @param paRlTransactionId the new value of paRlTransactionId
	 */
	public void setPaRlTransactionId(String paRlTransactionId) {
		this.paRlTransactionId.setValue(paRlTransactionId);
	}
	/**
	 * Gets the reference for attribute paRlAuthIdCode.
	 * @return the paRlAuthIdCode attribute reference
	 */
	public ElementaryRangeReference getPaRlAuthIdCodeReference() {
		return paRlAuthIdCode.getReference();
	}

	/**
	 * Getter for paRlAuthIdCode attribute.
	 * @return paRlAuthIdCode attribute
	 */
	public String getPaRlAuthIdCode() {
		return paRlAuthIdCode.getValue();
	}

	/**
	 * Setter for paRlAuthIdCode attribute.
	 * @param paRlAuthIdCode the new value of paRlAuthIdCode
	 */
	public void setPaRlAuthIdCode(String paRlAuthIdCode) {
		this.paRlAuthIdCode.setValue(paRlAuthIdCode);
	}
	/**
	 * Gets the reference for attribute paRlAuthRespCode.
	 * @return the paRlAuthRespCode attribute reference
	 */
	public ElementaryRangeReference getPaRlAuthRespCodeReference() {
		return paRlAuthRespCode.getReference();
	}

	/**
	 * Getter for paRlAuthRespCode attribute.
	 * @return paRlAuthRespCode attribute
	 */
	public String getPaRlAuthRespCode() {
		return paRlAuthRespCode.getValue();
	}

	/**
	 * Setter for paRlAuthRespCode attribute.
	 * @param paRlAuthRespCode the new value of paRlAuthRespCode
	 */
	public void setPaRlAuthRespCode(String paRlAuthRespCode) {
		this.paRlAuthRespCode.setValue(paRlAuthRespCode);
	}
	/**
	 * Gets the reference for attribute paRlAuthRespReason.
	 * @return the paRlAuthRespReason attribute reference
	 */
	public ElementaryRangeReference getPaRlAuthRespReasonReference() {
		return paRlAuthRespReason.getReference();
	}

	/**
	 * Getter for paRlAuthRespReason attribute.
	 * @return paRlAuthRespReason attribute
	 */
	public String getPaRlAuthRespReason() {
		return paRlAuthRespReason.getValue();
	}

	/**
	 * Setter for paRlAuthRespReason attribute.
	 * @param paRlAuthRespReason the new value of paRlAuthRespReason
	 */
	public void setPaRlAuthRespReason(String paRlAuthRespReason) {
		this.paRlAuthRespReason.setValue(paRlAuthRespReason);
	}
	/**
	 * Gets the reference for attribute paRlApprovedAmt.
	 * @return the paRlApprovedAmt attribute reference
	 */
	public ElementaryRangeReference getPaRlApprovedAmtReference() {
		return paRlApprovedAmt.getReference();
	}

	/**
	 * Getter for paRlApprovedAmt attribute.
	 * @return paRlApprovedAmt attribute
	 */
	public String getPaRlApprovedAmt() {
		return paRlApprovedAmt.getValue();
	}

	/**
	 * Setter for paRlApprovedAmt attribute.
	 * @param paRlApprovedAmt the new value of paRlApprovedAmt
	 */
	public void setPaRlApprovedAmt(String paRlApprovedAmt) {
		this.paRlApprovedAmt.setValue(paRlApprovedAmt);
	}
}
