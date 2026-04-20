package com.company.app.copaus1c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.FixedArray;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity PendingAuthSummary.
<pre>
 * 
 * Legacy Documentation:<br>
 *  <br>
 *   Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:58 CDT<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *    IMS SEGMENT LAYOUT<br>
 *  ----------------------------------------------------------------*<br>
 *  - PENDING AUTHORIZATION SUMMARY SEGMENT - ROOT<br>
</pre>
 * 
 * <p>About 'paAcctId' field, <br>
 *  ****************************************************************<br>
 *     IMS SEGMENT - PENDING AUTHORIZATION SUMMARY<br>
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
 * <p>About 'paCustId' field, <br>
 * </p>
 * 
 * <p>About 'paAuthStatus' field, <br>
 * </p>
 * 
 * <p>About 'paAccountStatus' field, <br>
 * </p>
 * 
 * <p>About 'paCreditLimit' field, <br>
 * </p>
 * 
 * <p>About 'paCashLimit' field, <br>
 * </p>
 * 
 * <p>About 'paCreditBalance' field, <br>
 * </p>
 * 
 * <p>About 'paCashBalance' field, <br>
 * </p>
 * 
 * <p>About 'paApprovedAuthCnt' field, <br>
 * </p>
 * 
 * <p>About 'paDeclinedAuthCnt' field, <br>
 * </p>
 * 
 * <p>About 'paApprovedAuthAmt' field, <br>
 * </p>
 * 
 * <p>About 'paDeclinedAuthAmt' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class PendingAuthSummary extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * IMS SEGMENT - PENDING AUTHORIZATION SUMMARY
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
	private final Elementary paAcctId = new Elementary(root,new PackedType(11, 0, false, false, true));
	private final Elementary paCustId = new Elementary(root,new ZonedType(9, 0, false));
	private final Elementary paAuthStatus = new Elementary(root,new AlphanumericType(1));
	private final Elementary paAccountStatus = new Elementary(root,new FixedArray(5),new AlphanumericType(2));
	private final Elementary paCreditLimit = new Elementary(root,new PackedType(9, 2, false, false, true));
	private final Elementary paCashLimit = new Elementary(root,new PackedType(9, 2, false, false, true));
	private final Elementary paCreditBalance = new Elementary(root,new PackedType(9, 2, false, false, true));
	private final Elementary paCashBalance = new Elementary(root,new PackedType(9, 2, false, false, true));
	private final Elementary paApprovedAuthCnt = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary paDeclinedAuthCnt = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary paApprovedAuthAmt = new Elementary(root,new PackedType(9, 2, false, false, true));
	private final Elementary paDeclinedAuthAmt = new Elementary(root,new PackedType(9, 2, false, false, true));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(34));
	
	/**
	 * Instantiate a new PendingAuthSummary with a default record.
	 * @param configuration the configuration
	 */
	public PendingAuthSummary(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new PendingAuthSummary bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public PendingAuthSummary(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute paAcctId.
	 * @return the paAcctId attribute reference
	 */
	public ElementaryRangeReference getPaAcctIdReference() {
		return paAcctId.getReference();
	}

	/**
	 * Getter for paAcctId attribute.
	 * @return paAcctId attribute
	 */
	public long getPaAcctId() {
		return paAcctId.getValue();
	}

	/**
	 * Setter for paAcctId attribute.
	 * @param paAcctId the new value of paAcctId
	 */
	public void setPaAcctId(long paAcctId) {
		this.paAcctId.setValue(paAcctId);
	}
	/**
	 * Gets the reference for attribute paCustId.
	 * @return the paCustId attribute reference
	 */
	public ElementaryRangeReference getPaCustIdReference() {
		return paCustId.getReference();
	}

	/**
	 * Getter for paCustId attribute.
	 * @return paCustId attribute
	 */
	public int getPaCustId() {
		return paCustId.getValue();
	}

	/**
	 * Setter for paCustId attribute.
	 * @param paCustId the new value of paCustId
	 */
	public void setPaCustId(int paCustId) {
		this.paCustId.setValue(paCustId);
	}
	/**
	 * Gets the reference for attribute paAuthStatus.
	 * @return the paAuthStatus attribute reference
	 */
	public ElementaryRangeReference getPaAuthStatusReference() {
		return paAuthStatus.getReference();
	}

	/**
	 * Getter for paAuthStatus attribute.
	 * @return paAuthStatus attribute
	 */
	public String getPaAuthStatus() {
		return paAuthStatus.getValue();
	}

	/**
	 * Setter for paAuthStatus attribute.
	 * @param paAuthStatus the new value of paAuthStatus
	 */
	public void setPaAuthStatus(String paAuthStatus) {
		this.paAuthStatus.setValue(paAuthStatus);
	}
	/**
	 * Indexed getter for paAccountStatus attribute.
	 * @param indexes the indexes
	 * @return paAccountStatus attribute
	 */
	public ElementaryRangeReference getItemFromPaAccountStatusReference(Integer... indexes) {
		return paAccountStatus.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for paAccountStatus attribute.
	 * @param indexes the indexes
	 * @return paAccountStatus attribute
	 */
	public String getItemFromPaAccountStatus(Integer... indexes) {
		return paAccountStatus.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for paAccountStatus attribute.
	 * @param paAccountStatus the new value of paAccountStatus for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromPaAccountStatus(String paAccountStatus,Integer... indexes) {
		this.paAccountStatus.setIndexedValue(paAccountStatus,indexes);
	}
	
	/**
	 * Collection size getter for paAccountStatus attribute.
	 * @return  the collection size for attributepaAccountStatus
	 */
	public int getPaAccountStatusSize(){
		return paAccountStatus.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for paAccountStatus attribute.
	 * @param indexes the indexes
	 * @return paAccountStatus attribute
	 */
	public ElementaryRangeReference getPaAccountStatusReference() {
		return paAccountStatus.getReference();
	}
	
	/**
	 * Indexed getter for paAccountStatus attribute.
	 * @param indexes the indexes
	 * @return paAccountStatus attribute
	 */
	public String getPaAccountStatus() {
		return paAccountStatus.getValue();
	}
	
	/**
	 * Indexed setter for paAccountStatus attribute.
	 * @param paAccountStatus the new value of paAccountStatus for given indexes
	 * @param indexes the indexes
	 */
	public void setPaAccountStatus(String paAccountStatus) {
		this.paAccountStatus.setValue(paAccountStatus);
	}
	
	/**
	 * Gets the reference for attribute paCreditLimit.
	 * @return the paCreditLimit attribute reference
	 */
	public ElementaryRangeReference getPaCreditLimitReference() {
		return paCreditLimit.getReference();
	}

	/**
	 * Getter for paCreditLimit attribute.
	 * @return paCreditLimit attribute
	 */
	public BigDecimal getPaCreditLimit() {
		return paCreditLimit.getValue();
	}

	/**
	 * Setter for paCreditLimit attribute.
	 * @param paCreditLimit the new value of paCreditLimit
	 */
	public void setPaCreditLimit(BigDecimal paCreditLimit) {
		this.paCreditLimit.setValue(paCreditLimit);
	}
	/**
	 * Gets the reference for attribute paCashLimit.
	 * @return the paCashLimit attribute reference
	 */
	public ElementaryRangeReference getPaCashLimitReference() {
		return paCashLimit.getReference();
	}

	/**
	 * Getter for paCashLimit attribute.
	 * @return paCashLimit attribute
	 */
	public BigDecimal getPaCashLimit() {
		return paCashLimit.getValue();
	}

	/**
	 * Setter for paCashLimit attribute.
	 * @param paCashLimit the new value of paCashLimit
	 */
	public void setPaCashLimit(BigDecimal paCashLimit) {
		this.paCashLimit.setValue(paCashLimit);
	}
	/**
	 * Gets the reference for attribute paCreditBalance.
	 * @return the paCreditBalance attribute reference
	 */
	public ElementaryRangeReference getPaCreditBalanceReference() {
		return paCreditBalance.getReference();
	}

	/**
	 * Getter for paCreditBalance attribute.
	 * @return paCreditBalance attribute
	 */
	public BigDecimal getPaCreditBalance() {
		return paCreditBalance.getValue();
	}

	/**
	 * Setter for paCreditBalance attribute.
	 * @param paCreditBalance the new value of paCreditBalance
	 */
	public void setPaCreditBalance(BigDecimal paCreditBalance) {
		this.paCreditBalance.setValue(paCreditBalance);
	}
	/**
	 * Gets the reference for attribute paCashBalance.
	 * @return the paCashBalance attribute reference
	 */
	public ElementaryRangeReference getPaCashBalanceReference() {
		return paCashBalance.getReference();
	}

	/**
	 * Getter for paCashBalance attribute.
	 * @return paCashBalance attribute
	 */
	public BigDecimal getPaCashBalance() {
		return paCashBalance.getValue();
	}

	/**
	 * Setter for paCashBalance attribute.
	 * @param paCashBalance the new value of paCashBalance
	 */
	public void setPaCashBalance(BigDecimal paCashBalance) {
		this.paCashBalance.setValue(paCashBalance);
	}
	/**
	 * Gets the reference for attribute paApprovedAuthCnt.
	 * @return the paApprovedAuthCnt attribute reference
	 */
	public ElementaryRangeReference getPaApprovedAuthCntReference() {
		return paApprovedAuthCnt.getReference();
	}

	/**
	 * Getter for paApprovedAuthCnt attribute.
	 * @return paApprovedAuthCnt attribute
	 */
	public int getPaApprovedAuthCnt() {
		return paApprovedAuthCnt.getValue();
	}

	/**
	 * Setter for paApprovedAuthCnt attribute.
	 * @param paApprovedAuthCnt the new value of paApprovedAuthCnt
	 */
	public void setPaApprovedAuthCnt(int paApprovedAuthCnt) {
		this.paApprovedAuthCnt.setValue(paApprovedAuthCnt);
	}
	/**
	 * Gets the reference for attribute paDeclinedAuthCnt.
	 * @return the paDeclinedAuthCnt attribute reference
	 */
	public ElementaryRangeReference getPaDeclinedAuthCntReference() {
		return paDeclinedAuthCnt.getReference();
	}

	/**
	 * Getter for paDeclinedAuthCnt attribute.
	 * @return paDeclinedAuthCnt attribute
	 */
	public int getPaDeclinedAuthCnt() {
		return paDeclinedAuthCnt.getValue();
	}

	/**
	 * Setter for paDeclinedAuthCnt attribute.
	 * @param paDeclinedAuthCnt the new value of paDeclinedAuthCnt
	 */
	public void setPaDeclinedAuthCnt(int paDeclinedAuthCnt) {
		this.paDeclinedAuthCnt.setValue(paDeclinedAuthCnt);
	}
	/**
	 * Gets the reference for attribute paApprovedAuthAmt.
	 * @return the paApprovedAuthAmt attribute reference
	 */
	public ElementaryRangeReference getPaApprovedAuthAmtReference() {
		return paApprovedAuthAmt.getReference();
	}

	/**
	 * Getter for paApprovedAuthAmt attribute.
	 * @return paApprovedAuthAmt attribute
	 */
	public BigDecimal getPaApprovedAuthAmt() {
		return paApprovedAuthAmt.getValue();
	}

	/**
	 * Setter for paApprovedAuthAmt attribute.
	 * @param paApprovedAuthAmt the new value of paApprovedAuthAmt
	 */
	public void setPaApprovedAuthAmt(BigDecimal paApprovedAuthAmt) {
		this.paApprovedAuthAmt.setValue(paApprovedAuthAmt);
	}
	/**
	 * Gets the reference for attribute paDeclinedAuthAmt.
	 * @return the paDeclinedAuthAmt attribute reference
	 */
	public ElementaryRangeReference getPaDeclinedAuthAmtReference() {
		return paDeclinedAuthAmt.getReference();
	}

	/**
	 * Getter for paDeclinedAuthAmt attribute.
	 * @return paDeclinedAuthAmt attribute
	 */
	public BigDecimal getPaDeclinedAuthAmt() {
		return paDeclinedAuthAmt.getValue();
	}

	/**
	 * Setter for paDeclinedAuthAmt attribute.
	 * @param paDeclinedAuthAmt the new value of paDeclinedAuthAmt
	 */
	public void setPaDeclinedAuthAmt(BigDecimal paDeclinedAuthAmt) {
		this.paDeclinedAuthAmt.setValue(paDeclinedAuthAmt);
	}
}
