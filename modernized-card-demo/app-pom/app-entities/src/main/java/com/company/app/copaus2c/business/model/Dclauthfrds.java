package com.company.app.copaus2c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity Dclauthfrds.
<pre>
 * 
 * Legacy Documentation:<br>
 *  ****************************************************************<br>
 *   COBOL DECLARATION FOR TABLE AWSTSSC.AUTHFRDS                   *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'cardNum' field, <br>
 * </p>
 * 
 * <p>About 'authTs' field, <br>
 * </p>
 * 
 * <p>About 'authType' field, <br>
 * </p>
 * 
 * <p>About 'cardExpiryDate' field, <br>
 * </p>
 * 
 * <p>About 'messageType' field, <br>
 * </p>
 * 
 * <p>About 'messageSource' field, <br>
 * </p>
 * 
 * <p>About 'authIdCode' field, <br>
 * </p>
 * 
 * <p>About 'authRespCode' field, <br>
 * </p>
 * 
 * <p>About 'authRespReason' field, <br>
 * </p>
 * 
 * <p>About 'processingCode' field, <br>
 * </p>
 * 
 * <p>About 'transactionAmt' field, <br>
 * </p>
 * 
 * <p>About 'approvedAmt' field, <br>
 * </p>
 * 
 * <p>About 'merchantCatagoryCode' field, <br>
 * </p>
 * 
 * <p>About 'acqrCountryCode' field, <br>
 * </p>
 * 
 * <p>About 'posEntryMode' field, <br>
 * </p>
 * 
 * <p>About 'merchantId' field, <br>
 * </p>
 * 
 * <p>About 'merchantName' field, <br>uml entity: com.company.app.copaus2c.business.model.MerchantName
 * <br></p>
 * 
 * <p>About 'merchantCity' field, <br>
 * </p>
 * 
 * <p>About 'merchantState' field, <br>
 * </p>
 * 
 * <p>About 'merchantZip' field, <br>
 * </p>
 * 
 * <p>About 'transactionId' field, <br>
 * </p>
 * 
 * <p>About 'matchStatus' field, <br>
 * </p>
 * 
 * <p>About 'authFraud' field, <br>
 * </p>
 * 
 * <p>About 'fraudRptDate' field, <br>
 * </p>
 * 
 * <p>About 'acctId' field, <br>
 * </p>
 * 
 * <p>About 'custId' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Dclauthfrds extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary cardNum = new Elementary(root,new AlphanumericType(16));
	private final Elementary authTs = new Elementary(root,new AlphanumericType(26));
	private final Elementary authType = new Elementary(root,new AlphanumericType(4));
	private final Elementary cardExpiryDate = new Elementary(root,new AlphanumericType(4));
	private final Elementary messageType = new Elementary(root,new AlphanumericType(6));
	private final Elementary messageSource = new Elementary(root,new AlphanumericType(6));
	private final Elementary authIdCode = new Elementary(root,new AlphanumericType(6));
	private final Elementary authRespCode = new Elementary(root,new AlphanumericType(2));
	private final Elementary authRespReason = new Elementary(root,new AlphanumericType(4));
	private final Elementary processingCode = new Elementary(root,new AlphanumericType(6));
	private final Elementary transactionAmt = new Elementary(root,new PackedType(10, 2, false, false, true));
	private final Elementary approvedAmt = new Elementary(root,new PackedType(10, 2, false, false, true));
	private final Elementary merchantCatagoryCode = new Elementary(root,new AlphanumericType(4));
	private final Elementary acqrCountryCode = new Elementary(root,new AlphanumericType(3));
	private final Elementary posEntryMode = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary merchantId = new Elementary(root,new AlphanumericType(15));
	private final Group merchantName = new Group(root);
	private final Elementary merchantNameLen = new Elementary(merchantName,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary merchantNameText = new Elementary(merchantName,new AlphanumericType(22));
	private final Elementary merchantCity = new Elementary(root,new AlphanumericType(13));
	private final Elementary merchantState = new Elementary(root,new AlphanumericType(2));
	private final Elementary merchantZip = new Elementary(root,new AlphanumericType(9));
	private final Elementary transactionId = new Elementary(root,new AlphanumericType(15));
	private final Elementary matchStatus = new Elementary(root,new AlphanumericType(1));
	private final Elementary authFraud = new Elementary(root,new AlphanumericType(1));
	private final Elementary fraudRptDate = new Elementary(root,new AlphanumericType(10));
	private final Elementary acctId = new Elementary(root,new PackedType(11, 0, false, false, true));
	private final Elementary custId = new Elementary(root,new PackedType(9, 0, false, false, true));
	
	/**
	 * Instantiate a new Dclauthfrds with a default record.
	 * @param configuration the configuration
	 */
	public Dclauthfrds(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Dclauthfrds bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Dclauthfrds(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute cardNum.
	 * @return the cardNum attribute reference
	 */
	public ElementaryRangeReference getCardNumReference() {
		return cardNum.getReference();
	}

	/**
	 * Getter for cardNum attribute.
	 * @return cardNum attribute
	 */
	public String getCardNum() {
		return cardNum.getValue();
	}

	/**
	 * Setter for cardNum attribute.
	 * @param cardNum the new value of cardNum
	 */
	public void setCardNum(String cardNum) {
		this.cardNum.setValue(cardNum);
	}
	/**
	 * Gets the reference for attribute authTs.
	 * @return the authTs attribute reference
	 */
	public ElementaryRangeReference getAuthTsReference() {
		return authTs.getReference();
	}

	/**
	 * Getter for authTs attribute.
	 * @return authTs attribute
	 */
	public String getAuthTs() {
		return authTs.getValue();
	}

	/**
	 * Setter for authTs attribute.
	 * @param authTs the new value of authTs
	 */
	public void setAuthTs(String authTs) {
		this.authTs.setValue(authTs);
	}
	/**
	 * Gets the reference for attribute authType.
	 * @return the authType attribute reference
	 */
	public ElementaryRangeReference getAuthTypeReference() {
		return authType.getReference();
	}

	/**
	 * Getter for authType attribute.
	 * @return authType attribute
	 */
	public String getAuthType() {
		return authType.getValue();
	}

	/**
	 * Setter for authType attribute.
	 * @param authType the new value of authType
	 */
	public void setAuthType(String authType) {
		this.authType.setValue(authType);
	}
	/**
	 * Gets the reference for attribute cardExpiryDate.
	 * @return the cardExpiryDate attribute reference
	 */
	public ElementaryRangeReference getCardExpiryDateReference() {
		return cardExpiryDate.getReference();
	}

	/**
	 * Getter for cardExpiryDate attribute.
	 * @return cardExpiryDate attribute
	 */
	public String getCardExpiryDate() {
		return cardExpiryDate.getValue();
	}

	/**
	 * Setter for cardExpiryDate attribute.
	 * @param cardExpiryDate the new value of cardExpiryDate
	 */
	public void setCardExpiryDate(String cardExpiryDate) {
		this.cardExpiryDate.setValue(cardExpiryDate);
	}
	/**
	 * Gets the reference for attribute messageType.
	 * @return the messageType attribute reference
	 */
	public ElementaryRangeReference getMessageTypeReference() {
		return messageType.getReference();
	}

	/**
	 * Getter for messageType attribute.
	 * @return messageType attribute
	 */
	public String getMessageType() {
		return messageType.getValue();
	}

	/**
	 * Setter for messageType attribute.
	 * @param messageType the new value of messageType
	 */
	public void setMessageType(String messageType) {
		this.messageType.setValue(messageType);
	}
	/**
	 * Gets the reference for attribute messageSource.
	 * @return the messageSource attribute reference
	 */
	public ElementaryRangeReference getMessageSourceReference() {
		return messageSource.getReference();
	}

	/**
	 * Getter for messageSource attribute.
	 * @return messageSource attribute
	 */
	public String getMessageSource() {
		return messageSource.getValue();
	}

	/**
	 * Setter for messageSource attribute.
	 * @param messageSource the new value of messageSource
	 */
	public void setMessageSource(String messageSource) {
		this.messageSource.setValue(messageSource);
	}
	/**
	 * Gets the reference for attribute authIdCode.
	 * @return the authIdCode attribute reference
	 */
	public ElementaryRangeReference getAuthIdCodeReference() {
		return authIdCode.getReference();
	}

	/**
	 * Getter for authIdCode attribute.
	 * @return authIdCode attribute
	 */
	public String getAuthIdCode() {
		return authIdCode.getValue();
	}

	/**
	 * Setter for authIdCode attribute.
	 * @param authIdCode the new value of authIdCode
	 */
	public void setAuthIdCode(String authIdCode) {
		this.authIdCode.setValue(authIdCode);
	}
	/**
	 * Gets the reference for attribute authRespCode.
	 * @return the authRespCode attribute reference
	 */
	public ElementaryRangeReference getAuthRespCodeReference() {
		return authRespCode.getReference();
	}

	/**
	 * Getter for authRespCode attribute.
	 * @return authRespCode attribute
	 */
	public String getAuthRespCode() {
		return authRespCode.getValue();
	}

	/**
	 * Setter for authRespCode attribute.
	 * @param authRespCode the new value of authRespCode
	 */
	public void setAuthRespCode(String authRespCode) {
		this.authRespCode.setValue(authRespCode);
	}
	/**
	 * Gets the reference for attribute authRespReason.
	 * @return the authRespReason attribute reference
	 */
	public ElementaryRangeReference getAuthRespReasonReference() {
		return authRespReason.getReference();
	}

	/**
	 * Getter for authRespReason attribute.
	 * @return authRespReason attribute
	 */
	public String getAuthRespReason() {
		return authRespReason.getValue();
	}

	/**
	 * Setter for authRespReason attribute.
	 * @param authRespReason the new value of authRespReason
	 */
	public void setAuthRespReason(String authRespReason) {
		this.authRespReason.setValue(authRespReason);
	}
	/**
	 * Gets the reference for attribute processingCode.
	 * @return the processingCode attribute reference
	 */
	public ElementaryRangeReference getProcessingCodeReference() {
		return processingCode.getReference();
	}

	/**
	 * Getter for processingCode attribute.
	 * @return processingCode attribute
	 */
	public String getProcessingCode() {
		return processingCode.getValue();
	}

	/**
	 * Setter for processingCode attribute.
	 * @param processingCode the new value of processingCode
	 */
	public void setProcessingCode(String processingCode) {
		this.processingCode.setValue(processingCode);
	}
	/**
	 * Gets the reference for attribute transactionAmt.
	 * @return the transactionAmt attribute reference
	 */
	public ElementaryRangeReference getTransactionAmtReference() {
		return transactionAmt.getReference();
	}

	/**
	 * Getter for transactionAmt attribute.
	 * @return transactionAmt attribute
	 */
	public BigDecimal getTransactionAmt() {
		return transactionAmt.getValue();
	}

	/**
	 * Setter for transactionAmt attribute.
	 * @param transactionAmt the new value of transactionAmt
	 */
	public void setTransactionAmt(BigDecimal transactionAmt) {
		this.transactionAmt.setValue(transactionAmt);
	}
	/**
	 * Gets the reference for attribute approvedAmt.
	 * @return the approvedAmt attribute reference
	 */
	public ElementaryRangeReference getApprovedAmtReference() {
		return approvedAmt.getReference();
	}

	/**
	 * Getter for approvedAmt attribute.
	 * @return approvedAmt attribute
	 */
	public BigDecimal getApprovedAmt() {
		return approvedAmt.getValue();
	}

	/**
	 * Setter for approvedAmt attribute.
	 * @param approvedAmt the new value of approvedAmt
	 */
	public void setApprovedAmt(BigDecimal approvedAmt) {
		this.approvedAmt.setValue(approvedAmt);
	}
	/**
	 * Gets the reference for attribute merchantCatagoryCode.
	 * @return the merchantCatagoryCode attribute reference
	 */
	public ElementaryRangeReference getMerchantCatagoryCodeReference() {
		return merchantCatagoryCode.getReference();
	}

	/**
	 * Getter for merchantCatagoryCode attribute.
	 * @return merchantCatagoryCode attribute
	 */
	public String getMerchantCatagoryCode() {
		return merchantCatagoryCode.getValue();
	}

	/**
	 * Setter for merchantCatagoryCode attribute.
	 * @param merchantCatagoryCode the new value of merchantCatagoryCode
	 */
	public void setMerchantCatagoryCode(String merchantCatagoryCode) {
		this.merchantCatagoryCode.setValue(merchantCatagoryCode);
	}
	/**
	 * Gets the reference for attribute acqrCountryCode.
	 * @return the acqrCountryCode attribute reference
	 */
	public ElementaryRangeReference getAcqrCountryCodeReference() {
		return acqrCountryCode.getReference();
	}

	/**
	 * Getter for acqrCountryCode attribute.
	 * @return acqrCountryCode attribute
	 */
	public String getAcqrCountryCode() {
		return acqrCountryCode.getValue();
	}

	/**
	 * Setter for acqrCountryCode attribute.
	 * @param acqrCountryCode the new value of acqrCountryCode
	 */
	public void setAcqrCountryCode(String acqrCountryCode) {
		this.acqrCountryCode.setValue(acqrCountryCode);
	}
	/**
	 * Gets the reference for attribute posEntryMode.
	 * @return the posEntryMode attribute reference
	 */
	public ElementaryRangeReference getPosEntryModeReference() {
		return posEntryMode.getReference();
	}

	/**
	 * Getter for posEntryMode attribute.
	 * @return posEntryMode attribute
	 */
	public int getPosEntryMode() {
		return posEntryMode.getValue();
	}

	/**
	 * Setter for posEntryMode attribute.
	 * @param posEntryMode the new value of posEntryMode
	 */
	public void setPosEntryMode(int posEntryMode) {
		this.posEntryMode.setValue(posEntryMode);
	}
	/**
	 * Gets the reference for attribute merchantId.
	 * @return the merchantId attribute reference
	 */
	public ElementaryRangeReference getMerchantIdReference() {
		return merchantId.getReference();
	}

	/**
	 * Getter for merchantId attribute.
	 * @return merchantId attribute
	 */
	public String getMerchantId() {
		return merchantId.getValue();
	}

	/**
	 * Setter for merchantId attribute.
	 * @param merchantId the new value of merchantId
	 */
	public void setMerchantId(String merchantId) {
		this.merchantId.setValue(merchantId);
	}
	
	/**
	 * Gets the reference for attribute merchantName.
	 * @return the merchantName attribute reference
	 */
	public RangeReference getMerchantNameReference() {
		return merchantName.getReference();
	}	
				
	/**
	 * Setter for merchantName .
	 */
   	public void setMerchantName(RangeReference reference) {
       	merchantName.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute merchantNameLen.
	 * @return the merchantNameLen attribute reference
	 */
	public ElementaryRangeReference getMerchantNameLenReference() {
		return merchantNameLen.getReference();
	}

	/**
	 * Getter for merchantNameLen attribute.
	 * @return merchantNameLen attribute
	 */
	public int getMerchantNameLen() {
		return merchantNameLen.getValue();
	}

	/**
	 * Setter for merchantNameLen attribute.
	 * @param merchantNameLen the new value of merchantNameLen
	 */
	public void setMerchantNameLen(int merchantNameLen) {
		this.merchantNameLen.setValue(merchantNameLen);
	}
	/**
	 * Gets the reference for attribute merchantNameText.
	 * @return the merchantNameText attribute reference
	 */
	public ElementaryRangeReference getMerchantNameTextReference() {
		return merchantNameText.getReference();
	}

	/**
	 * Getter for merchantNameText attribute.
	 * @return merchantNameText attribute
	 */
	public String getMerchantNameText() {
		return merchantNameText.getValue();
	}

	/**
	 * Setter for merchantNameText attribute.
	 * @param merchantNameText the new value of merchantNameText
	 */
	public void setMerchantNameText(String merchantNameText) {
		this.merchantNameText.setValue(merchantNameText);
	}
	/**
	 * Gets the reference for attribute merchantCity.
	 * @return the merchantCity attribute reference
	 */
	public ElementaryRangeReference getMerchantCityReference() {
		return merchantCity.getReference();
	}

	/**
	 * Getter for merchantCity attribute.
	 * @return merchantCity attribute
	 */
	public String getMerchantCity() {
		return merchantCity.getValue();
	}

	/**
	 * Setter for merchantCity attribute.
	 * @param merchantCity the new value of merchantCity
	 */
	public void setMerchantCity(String merchantCity) {
		this.merchantCity.setValue(merchantCity);
	}
	/**
	 * Gets the reference for attribute merchantState.
	 * @return the merchantState attribute reference
	 */
	public ElementaryRangeReference getMerchantStateReference() {
		return merchantState.getReference();
	}

	/**
	 * Getter for merchantState attribute.
	 * @return merchantState attribute
	 */
	public String getMerchantState() {
		return merchantState.getValue();
	}

	/**
	 * Setter for merchantState attribute.
	 * @param merchantState the new value of merchantState
	 */
	public void setMerchantState(String merchantState) {
		this.merchantState.setValue(merchantState);
	}
	/**
	 * Gets the reference for attribute merchantZip.
	 * @return the merchantZip attribute reference
	 */
	public ElementaryRangeReference getMerchantZipReference() {
		return merchantZip.getReference();
	}

	/**
	 * Getter for merchantZip attribute.
	 * @return merchantZip attribute
	 */
	public String getMerchantZip() {
		return merchantZip.getValue();
	}

	/**
	 * Setter for merchantZip attribute.
	 * @param merchantZip the new value of merchantZip
	 */
	public void setMerchantZip(String merchantZip) {
		this.merchantZip.setValue(merchantZip);
	}
	/**
	 * Gets the reference for attribute transactionId.
	 * @return the transactionId attribute reference
	 */
	public ElementaryRangeReference getTransactionIdReference() {
		return transactionId.getReference();
	}

	/**
	 * Getter for transactionId attribute.
	 * @return transactionId attribute
	 */
	public String getTransactionId() {
		return transactionId.getValue();
	}

	/**
	 * Setter for transactionId attribute.
	 * @param transactionId the new value of transactionId
	 */
	public void setTransactionId(String transactionId) {
		this.transactionId.setValue(transactionId);
	}
	/**
	 * Gets the reference for attribute matchStatus.
	 * @return the matchStatus attribute reference
	 */
	public ElementaryRangeReference getMatchStatusReference() {
		return matchStatus.getReference();
	}

	/**
	 * Getter for matchStatus attribute.
	 * @return matchStatus attribute
	 */
	public String getMatchStatus() {
		return matchStatus.getValue();
	}

	/**
	 * Setter for matchStatus attribute.
	 * @param matchStatus the new value of matchStatus
	 */
	public void setMatchStatus(String matchStatus) {
		this.matchStatus.setValue(matchStatus);
	}
	/**
	 * Gets the reference for attribute authFraud.
	 * @return the authFraud attribute reference
	 */
	public ElementaryRangeReference getAuthFraudReference() {
		return authFraud.getReference();
	}

	/**
	 * Getter for authFraud attribute.
	 * @return authFraud attribute
	 */
	public String getAuthFraud() {
		return authFraud.getValue();
	}

	/**
	 * Setter for authFraud attribute.
	 * @param authFraud the new value of authFraud
	 */
	public void setAuthFraud(String authFraud) {
		this.authFraud.setValue(authFraud);
	}
	/**
	 * Gets the reference for attribute fraudRptDate.
	 * @return the fraudRptDate attribute reference
	 */
	public ElementaryRangeReference getFraudRptDateReference() {
		return fraudRptDate.getReference();
	}

	/**
	 * Getter for fraudRptDate attribute.
	 * @return fraudRptDate attribute
	 */
	public String getFraudRptDate() {
		return fraudRptDate.getValue();
	}

	/**
	 * Setter for fraudRptDate attribute.
	 * @param fraudRptDate the new value of fraudRptDate
	 */
	public void setFraudRptDate(String fraudRptDate) {
		this.fraudRptDate.setValue(fraudRptDate);
	}
	/**
	 * Gets the reference for attribute acctId.
	 * @return the acctId attribute reference
	 */
	public ElementaryRangeReference getAcctIdReference() {
		return acctId.getReference();
	}

	/**
	 * Getter for acctId attribute.
	 * @return acctId attribute
	 */
	public long getAcctId() {
		return acctId.getValue();
	}

	/**
	 * Setter for acctId attribute.
	 * @param acctId the new value of acctId
	 */
	public void setAcctId(long acctId) {
		this.acctId.setValue(acctId);
	}
	/**
	 * Gets the reference for attribute custId.
	 * @return the custId attribute reference
	 */
	public ElementaryRangeReference getCustIdReference() {
		return custId.getReference();
	}

	/**
	 * Getter for custId attribute.
	 * @return custId attribute
	 */
	public int getCustId() {
		return custId.getValue();
	}

	/**
	 * Setter for custId attribute.
	 * @param custId the new value of custId
	 */
	public void setCustId(int custId) {
		this.custId.setValue(custId);
	}
}
