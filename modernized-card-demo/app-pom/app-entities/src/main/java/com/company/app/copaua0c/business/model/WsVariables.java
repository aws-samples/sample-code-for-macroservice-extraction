package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.NumericEditedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity WsVariables.
 * 
 * <p>About 'wsPgmAuth' field, <br>
 * </p>
 * 
 * <p>About 'wsCicsTranid' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctfilename' field, <br>
 * </p>
 * 
 * <p>About 'wsCustfilename' field, <br>
 * </p>
 * 
 * <p>About 'wsCardfilename' field, <br>
 * </p>
 * 
 * <p>About 'wsCardfilenameAcctPath' field, <br>
 * </p>
 * 
 * <p>About 'wsCcxrefFile' field, <br>
 * </p>
 * 
 * <p>About 'wsReqstsProcessLimit' field, <br>
 * </p>
 * 
 * <p>About 'wsMsgProcessed' field, <br>
 * </p>
 * 
 * <p>About 'wsRequestQname' field, <br>
 * </p>
 * 
 * <p>About 'wsReplyQname' field, <br>
 * </p>
 * 
 * <p>About 'wsSaveCorrelid' field, <br>
 * </p>
 * 
 * <p>About 'wsRespLength' field, <br>
 * </p>
 * 
 * <p>About 'wsRespCd' field, <br>
 * </p>
 * 
 * <p>About 'wsReasCd' field, <br>
 * </p>
 * 
 * <p>About 'wsAbsTime' field, <br>
 * </p>
 * 
 * <p>About 'wsCurDateX6' field, <br>
 * </p>
 * 
 * <p>About 'wsCurTimeX6' field, <br>
 * </p>
 * 
 * <p>About 'wsCurTimeN6' field, <br>
 * </p>
 * 
 * <p>About 'wsCurTimeMs' field, <br>
 * </p>
 * 
 * <p>About 'wsYyddd' field, <br>
 * </p>
 * 
 * <p>About 'wsTimeWithMs' field, <br>
 * </p>
 * 
 * <p>About 'wsOptions' field, <br>
 * </p>
 * 
 * <p>About 'wsCompcode' field, <br>
 * </p>
 * 
 * <p>About 'wsReason' field, <br>
 * </p>
 * 
 * <p>About 'wsWaitInterval' field, <br>
 * </p>
 * 
 * <p>About 'wsCodeDisplay' field, <br>
 * </p>
 * 
 * <p>About 'wsAvailableAmt' field, <br>
 * </p>
 * 
 * <p>About 'wsTransactionAmtAn' field, <br>
 * </p>
 * 
 * <p>About 'wsTransactionAmt' field, <br>
 * </p>
 * 
 * <p>About 'wsApprovedAmt' field, <br>
 * </p>
 * 
 * <p>About 'wsApprovedAmtDis' field, <br>
 * </p>
 * 
 * <p>About 'wsTriggerData' field, <br>
 * </p>
 * 
 * <p>About 'wsXrefRid' field, <br>uml entity: com.company.app.copaua0c.business.model.WsXrefRid
 * <br></p>
 * 
 * @see RecordEntity
 */
public class WsVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsPgmAuth = new Elementary(root,new AlphanumericType(8),"COPAUA0C");
	private final Elementary wsCicsTranid = new Elementary(root,new AlphanumericType(4),"CP00");
	private final Elementary wsAcctfilename = new Elementary(root,new AlphanumericType(8),"ACCTDAT ");
	private final Elementary wsCustfilename = new Elementary(root,new AlphanumericType(8),"CUSTDAT ");
	private final Elementary wsCardfilename = new Elementary(root,new AlphanumericType(8),"CARDDAT ");
	private final Elementary wsCardfilenameAcctPath = new Elementary(root,new AlphanumericType(8),"CARDAIX ");
	private final Elementary wsCcxrefFile = new Elementary(root,new AlphanumericType(8),"CCXREF  ");
	private final Elementary wsReqstsProcessLimit = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("500"));
	private final Elementary wsMsgProcessed = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Elementary wsRequestQname = new Elementary(root,new AlphanumericType(48));
	private final Elementary wsReplyQname = new Elementary(root,new AlphanumericType(48));
	private final Elementary wsSaveCorrelid = new Elementary(root,new AlphanumericType(24));
	private final Elementary wsRespLength = new Elementary(root,new ZonedType(4, 0, false, false, true),Short.valueOf("1"));
	private final Elementary wsRespCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsReasCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsAbsTime = new Elementary(root,new PackedType(15, 0, false, false, true),new BigDecimal("0"));
	private final Elementary wsCurDateX6 = new Elementary(root,new AlphanumericType(6)," ");
	private final Elementary wsCurTimeX6 = new Elementary(root,new AlphanumericType(6)," ");
	private final Elementary wsCurTimeN6 = new Elementary(root,new ZonedType(6, 0, false),Integer.valueOf("0"));
	private final Elementary wsCurTimeMs = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true));
	private final Elementary wsYyddd = new Elementary(root,new ZonedType(5, 0, false));
	private final Elementary wsTimeWithMs = new Elementary(root,new PackedType(9, 0, false, false, true));
	private final Elementary wsOptions = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	private final Elementary wsCompcode = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	private final Elementary wsReason = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	private final Elementary wsWaitInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true));
	private final Elementary wsCodeDisplay = new Elementary(root,new ZonedType(9, 0, false));
	private final Elementary wsAvailableAmt = new Elementary(root,new PackedType(9, 2, false, false, true));
	private final Elementary wsTransactionAmtAn = new Elementary(root,new AlphanumericType(13));
	private final Elementary wsTransactionAmt = new Elementary(root,new ZonedType(10, 2, false, false, true));
	private final Elementary wsApprovedAmt = new Elementary(root,new ZonedType(10, 2, false, false, true));
	private final Elementary wsApprovedAmtDis = new Elementary(root,new NumericEditedType("-zzzzzzzzz9.99"));
	private final Elementary wsTriggerData = new Elementary(root,new AlphanumericType(64));
	
	/**
	 * ****************************************************************
	 * File and data Handling
	 * ****************************************************************
	 */
	private final Group wsXrefRid = new Group(root);
	private final Elementary wsCardRidCardnum = new Elementary(wsXrefRid,new AlphanumericType(16));
	private final Union union = new Union(wsXrefRid);
	private final Elementary wsCardRidCustId = new Elementary(union,new ZonedType(9, 0, false));
	private final Elementary wsCardRidCustIdX = new Elementary(union,new AlphanumericType(9));
	private final Union union1 = new Union(wsXrefRid);
	private final Elementary wsCardRidAcctId = new Elementary(union1,new ZonedType(11, 0, false));
	private final Elementary wsCardRidAcctIdX = new Elementary(union1,new AlphanumericType(11));
	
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
	 * Gets the reference for attribute wsPgmAuth.
	 * @return the wsPgmAuth attribute reference
	 */
	public ElementaryRangeReference getWsPgmAuthReference() {
		return wsPgmAuth.getReference();
	}

	/**
	 * Getter for wsPgmAuth attribute.
	 * @return wsPgmAuth attribute
	 */
	public String getWsPgmAuth() {
		return wsPgmAuth.getValue();
	}

	/**
	 * Setter for wsPgmAuth attribute.
	 * @param wsPgmAuth the new value of wsPgmAuth
	 */
	public void setWsPgmAuth(String wsPgmAuth) {
		this.wsPgmAuth.setValue(wsPgmAuth);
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
	 * Gets the reference for attribute wsAcctfilename.
	 * @return the wsAcctfilename attribute reference
	 */
	public ElementaryRangeReference getWsAcctfilenameReference() {
		return wsAcctfilename.getReference();
	}

	/**
	 * Getter for wsAcctfilename attribute.
	 * @return wsAcctfilename attribute
	 */
	public String getWsAcctfilename() {
		return wsAcctfilename.getValue();
	}

	/**
	 * Setter for wsAcctfilename attribute.
	 * @param wsAcctfilename the new value of wsAcctfilename
	 */
	public void setWsAcctfilename(String wsAcctfilename) {
		this.wsAcctfilename.setValue(wsAcctfilename);
	}
	/**
	 * Gets the reference for attribute wsCustfilename.
	 * @return the wsCustfilename attribute reference
	 */
	public ElementaryRangeReference getWsCustfilenameReference() {
		return wsCustfilename.getReference();
	}

	/**
	 * Getter for wsCustfilename attribute.
	 * @return wsCustfilename attribute
	 */
	public String getWsCustfilename() {
		return wsCustfilename.getValue();
	}

	/**
	 * Setter for wsCustfilename attribute.
	 * @param wsCustfilename the new value of wsCustfilename
	 */
	public void setWsCustfilename(String wsCustfilename) {
		this.wsCustfilename.setValue(wsCustfilename);
	}
	/**
	 * Gets the reference for attribute wsCardfilename.
	 * @return the wsCardfilename attribute reference
	 */
	public ElementaryRangeReference getWsCardfilenameReference() {
		return wsCardfilename.getReference();
	}

	/**
	 * Getter for wsCardfilename attribute.
	 * @return wsCardfilename attribute
	 */
	public String getWsCardfilename() {
		return wsCardfilename.getValue();
	}

	/**
	 * Setter for wsCardfilename attribute.
	 * @param wsCardfilename the new value of wsCardfilename
	 */
	public void setWsCardfilename(String wsCardfilename) {
		this.wsCardfilename.setValue(wsCardfilename);
	}
	/**
	 * Gets the reference for attribute wsCardfilenameAcctPath.
	 * @return the wsCardfilenameAcctPath attribute reference
	 */
	public ElementaryRangeReference getWsCardfilenameAcctPathReference() {
		return wsCardfilenameAcctPath.getReference();
	}

	/**
	 * Getter for wsCardfilenameAcctPath attribute.
	 * @return wsCardfilenameAcctPath attribute
	 */
	public String getWsCardfilenameAcctPath() {
		return wsCardfilenameAcctPath.getValue();
	}

	/**
	 * Setter for wsCardfilenameAcctPath attribute.
	 * @param wsCardfilenameAcctPath the new value of wsCardfilenameAcctPath
	 */
	public void setWsCardfilenameAcctPath(String wsCardfilenameAcctPath) {
		this.wsCardfilenameAcctPath.setValue(wsCardfilenameAcctPath);
	}
	/**
	 * Gets the reference for attribute wsCcxrefFile.
	 * @return the wsCcxrefFile attribute reference
	 */
	public ElementaryRangeReference getWsCcxrefFileReference() {
		return wsCcxrefFile.getReference();
	}

	/**
	 * Getter for wsCcxrefFile attribute.
	 * @return wsCcxrefFile attribute
	 */
	public String getWsCcxrefFile() {
		return wsCcxrefFile.getValue();
	}

	/**
	 * Setter for wsCcxrefFile attribute.
	 * @param wsCcxrefFile the new value of wsCcxrefFile
	 */
	public void setWsCcxrefFile(String wsCcxrefFile) {
		this.wsCcxrefFile.setValue(wsCcxrefFile);
	}
	/**
	 * Gets the reference for attribute wsReqstsProcessLimit.
	 * @return the wsReqstsProcessLimit attribute reference
	 */
	public ElementaryRangeReference getWsReqstsProcessLimitReference() {
		return wsReqstsProcessLimit.getReference();
	}

	/**
	 * Getter for wsReqstsProcessLimit attribute.
	 * @return wsReqstsProcessLimit attribute
	 */
	public int getWsReqstsProcessLimit() {
		return wsReqstsProcessLimit.getValue();
	}

	/**
	 * Setter for wsReqstsProcessLimit attribute.
	 * @param wsReqstsProcessLimit the new value of wsReqstsProcessLimit
	 */
	public void setWsReqstsProcessLimit(int wsReqstsProcessLimit) {
		this.wsReqstsProcessLimit.setValue(wsReqstsProcessLimit);
	}
	/**
	 * Gets the reference for attribute wsMsgProcessed.
	 * @return the wsMsgProcessed attribute reference
	 */
	public ElementaryRangeReference getWsMsgProcessedReference() {
		return wsMsgProcessed.getReference();
	}

	/**
	 * Getter for wsMsgProcessed attribute.
	 * @return wsMsgProcessed attribute
	 */
	public int getWsMsgProcessed() {
		return wsMsgProcessed.getValue();
	}

	/**
	 * Setter for wsMsgProcessed attribute.
	 * @param wsMsgProcessed the new value of wsMsgProcessed
	 */
	public void setWsMsgProcessed(int wsMsgProcessed) {
		this.wsMsgProcessed.setValue(wsMsgProcessed);
	}
	/**
	 * Gets the reference for attribute wsRequestQname.
	 * @return the wsRequestQname attribute reference
	 */
	public ElementaryRangeReference getWsRequestQnameReference() {
		return wsRequestQname.getReference();
	}

	/**
	 * Getter for wsRequestQname attribute.
	 * @return wsRequestQname attribute
	 */
	public String getWsRequestQname() {
		return wsRequestQname.getValue();
	}

	/**
	 * Setter for wsRequestQname attribute.
	 * @param wsRequestQname the new value of wsRequestQname
	 */
	public void setWsRequestQname(String wsRequestQname) {
		this.wsRequestQname.setValue(wsRequestQname);
	}
	/**
	 * Gets the reference for attribute wsReplyQname.
	 * @return the wsReplyQname attribute reference
	 */
	public ElementaryRangeReference getWsReplyQnameReference() {
		return wsReplyQname.getReference();
	}

	/**
	 * Getter for wsReplyQname attribute.
	 * @return wsReplyQname attribute
	 */
	public String getWsReplyQname() {
		return wsReplyQname.getValue();
	}

	/**
	 * Setter for wsReplyQname attribute.
	 * @param wsReplyQname the new value of wsReplyQname
	 */
	public void setWsReplyQname(String wsReplyQname) {
		this.wsReplyQname.setValue(wsReplyQname);
	}
	/**
	 * Gets the reference for attribute wsSaveCorrelid.
	 * @return the wsSaveCorrelid attribute reference
	 */
	public ElementaryRangeReference getWsSaveCorrelidReference() {
		return wsSaveCorrelid.getReference();
	}

	/**
	 * Getter for wsSaveCorrelid attribute.
	 * @return wsSaveCorrelid attribute
	 */
	public String getWsSaveCorrelid() {
		return wsSaveCorrelid.getValue();
	}

	/**
	 * Setter for wsSaveCorrelid attribute.
	 * @param wsSaveCorrelid the new value of wsSaveCorrelid
	 */
	public void setWsSaveCorrelid(String wsSaveCorrelid) {
		this.wsSaveCorrelid.setValue(wsSaveCorrelid);
	}
	/**
	 * Gets the reference for attribute wsRespLength.
	 * @return the wsRespLength attribute reference
	 */
	public ElementaryRangeReference getWsRespLengthReference() {
		return wsRespLength.getReference();
	}

	/**
	 * Getter for wsRespLength attribute.
	 * @return wsRespLength attribute
	 */
	public int getWsRespLength() {
		return wsRespLength.getValue();
	}

	/**
	 * Setter for wsRespLength attribute.
	 * @param wsRespLength the new value of wsRespLength
	 */
	public void setWsRespLength(int wsRespLength) {
		this.wsRespLength.setValue(wsRespLength);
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
	 * Gets the reference for attribute wsAbsTime.
	 * @return the wsAbsTime attribute reference
	 */
	public ElementaryRangeReference getWsAbsTimeReference() {
		return wsAbsTime.getReference();
	}

	/**
	 * Getter for wsAbsTime attribute.
	 * @return wsAbsTime attribute
	 */
	public long getWsAbsTime() {
		return wsAbsTime.getValue();
	}

	/**
	 * Setter for wsAbsTime attribute.
	 * @param wsAbsTime the new value of wsAbsTime
	 */
	public void setWsAbsTime(long wsAbsTime) {
		this.wsAbsTime.setValue(wsAbsTime);
	}
	/**
	 * Gets the reference for attribute wsCurDateX6.
	 * @return the wsCurDateX6 attribute reference
	 */
	public ElementaryRangeReference getWsCurDateX6Reference() {
		return wsCurDateX6.getReference();
	}

	/**
	 * Getter for wsCurDateX6 attribute.
	 * @return wsCurDateX6 attribute
	 */
	public String getWsCurDateX6() {
		return wsCurDateX6.getValue();
	}

	/**
	 * Setter for wsCurDateX6 attribute.
	 * @param wsCurDateX6 the new value of wsCurDateX6
	 */
	public void setWsCurDateX6(String wsCurDateX6) {
		this.wsCurDateX6.setValue(wsCurDateX6);
	}
	/**
	 * Gets the reference for attribute wsCurTimeX6.
	 * @return the wsCurTimeX6 attribute reference
	 */
	public ElementaryRangeReference getWsCurTimeX6Reference() {
		return wsCurTimeX6.getReference();
	}

	/**
	 * Getter for wsCurTimeX6 attribute.
	 * @return wsCurTimeX6 attribute
	 */
	public String getWsCurTimeX6() {
		return wsCurTimeX6.getValue();
	}

	/**
	 * Setter for wsCurTimeX6 attribute.
	 * @param wsCurTimeX6 the new value of wsCurTimeX6
	 */
	public void setWsCurTimeX6(String wsCurTimeX6) {
		this.wsCurTimeX6.setValue(wsCurTimeX6);
	}
	/**
	 * Gets the reference for attribute wsCurTimeN6.
	 * @return the wsCurTimeN6 attribute reference
	 */
	public ElementaryRangeReference getWsCurTimeN6Reference() {
		return wsCurTimeN6.getReference();
	}

	/**
	 * Getter for wsCurTimeN6 attribute.
	 * @return wsCurTimeN6 attribute
	 */
	public int getWsCurTimeN6() {
		return wsCurTimeN6.getValue();
	}

	/**
	 * Setter for wsCurTimeN6 attribute.
	 * @param wsCurTimeN6 the new value of wsCurTimeN6
	 */
	public void setWsCurTimeN6(int wsCurTimeN6) {
		this.wsCurTimeN6.setValue(wsCurTimeN6);
	}
	/**
	 * Gets the reference for attribute wsCurTimeMs.
	 * @return the wsCurTimeMs attribute reference
	 */
	public ElementaryRangeReference getWsCurTimeMsReference() {
		return wsCurTimeMs.getReference();
	}

	/**
	 * Getter for wsCurTimeMs attribute.
	 * @return wsCurTimeMs attribute
	 */
	public int getWsCurTimeMs() {
		return wsCurTimeMs.getValue();
	}

	/**
	 * Setter for wsCurTimeMs attribute.
	 * @param wsCurTimeMs the new value of wsCurTimeMs
	 */
	public void setWsCurTimeMs(int wsCurTimeMs) {
		this.wsCurTimeMs.setValue(wsCurTimeMs);
	}
	/**
	 * Gets the reference for attribute wsYyddd.
	 * @return the wsYyddd attribute reference
	 */
	public ElementaryRangeReference getWsYydddReference() {
		return wsYyddd.getReference();
	}

	/**
	 * Getter for wsYyddd attribute.
	 * @return wsYyddd attribute
	 */
	public int getWsYyddd() {
		return wsYyddd.getValue();
	}

	/**
	 * Setter for wsYyddd attribute.
	 * @param wsYyddd the new value of wsYyddd
	 */
	public void setWsYyddd(int wsYyddd) {
		this.wsYyddd.setValue(wsYyddd);
	}
	/**
	 * Gets the reference for attribute wsTimeWithMs.
	 * @return the wsTimeWithMs attribute reference
	 */
	public ElementaryRangeReference getWsTimeWithMsReference() {
		return wsTimeWithMs.getReference();
	}

	/**
	 * Getter for wsTimeWithMs attribute.
	 * @return wsTimeWithMs attribute
	 */
	public int getWsTimeWithMs() {
		return wsTimeWithMs.getValue();
	}

	/**
	 * Setter for wsTimeWithMs attribute.
	 * @param wsTimeWithMs the new value of wsTimeWithMs
	 */
	public void setWsTimeWithMs(int wsTimeWithMs) {
		this.wsTimeWithMs.setValue(wsTimeWithMs);
	}
	/**
	 * Gets the reference for attribute wsOptions.
	 * @return the wsOptions attribute reference
	 */
	public ElementaryRangeReference getWsOptionsReference() {
		return wsOptions.getReference();
	}

	/**
	 * Getter for wsOptions attribute.
	 * @return wsOptions attribute
	 */
	public int getWsOptions() {
		return wsOptions.getValue();
	}

	/**
	 * Setter for wsOptions attribute.
	 * @param wsOptions the new value of wsOptions
	 */
	public void setWsOptions(int wsOptions) {
		this.wsOptions.setValue(wsOptions);
	}
	/**
	 * Gets the reference for attribute wsCompcode.
	 * @return the wsCompcode attribute reference
	 */
	public ElementaryRangeReference getWsCompcodeReference() {
		return wsCompcode.getReference();
	}

	/**
	 * Getter for wsCompcode attribute.
	 * @return wsCompcode attribute
	 */
	public int getWsCompcode() {
		return wsCompcode.getValue();
	}

	/**
	 * Setter for wsCompcode attribute.
	 * @param wsCompcode the new value of wsCompcode
	 */
	public void setWsCompcode(int wsCompcode) {
		this.wsCompcode.setValue(wsCompcode);
	}
	/**
	 * Gets the reference for attribute wsReason.
	 * @return the wsReason attribute reference
	 */
	public ElementaryRangeReference getWsReasonReference() {
		return wsReason.getReference();
	}

	/**
	 * Getter for wsReason attribute.
	 * @return wsReason attribute
	 */
	public int getWsReason() {
		return wsReason.getValue();
	}

	/**
	 * Setter for wsReason attribute.
	 * @param wsReason the new value of wsReason
	 */
	public void setWsReason(int wsReason) {
		this.wsReason.setValue(wsReason);
	}
	/**
	 * Gets the reference for attribute wsWaitInterval.
	 * @return the wsWaitInterval attribute reference
	 */
	public ElementaryRangeReference getWsWaitIntervalReference() {
		return wsWaitInterval.getReference();
	}

	/**
	 * Getter for wsWaitInterval attribute.
	 * @return wsWaitInterval attribute
	 */
	public int getWsWaitInterval() {
		return wsWaitInterval.getValue();
	}

	/**
	 * Setter for wsWaitInterval attribute.
	 * @param wsWaitInterval the new value of wsWaitInterval
	 */
	public void setWsWaitInterval(int wsWaitInterval) {
		this.wsWaitInterval.setValue(wsWaitInterval);
	}
	/**
	 * Gets the reference for attribute wsCodeDisplay.
	 * @return the wsCodeDisplay attribute reference
	 */
	public ElementaryRangeReference getWsCodeDisplayReference() {
		return wsCodeDisplay.getReference();
	}

	/**
	 * Getter for wsCodeDisplay attribute.
	 * @return wsCodeDisplay attribute
	 */
	public int getWsCodeDisplay() {
		return wsCodeDisplay.getValue();
	}

	/**
	 * Setter for wsCodeDisplay attribute.
	 * @param wsCodeDisplay the new value of wsCodeDisplay
	 */
	public void setWsCodeDisplay(int wsCodeDisplay) {
		this.wsCodeDisplay.setValue(wsCodeDisplay);
	}
	/**
	 * Gets the reference for attribute wsAvailableAmt.
	 * @return the wsAvailableAmt attribute reference
	 */
	public ElementaryRangeReference getWsAvailableAmtReference() {
		return wsAvailableAmt.getReference();
	}

	/**
	 * Getter for wsAvailableAmt attribute.
	 * @return wsAvailableAmt attribute
	 */
	public BigDecimal getWsAvailableAmt() {
		return wsAvailableAmt.getValue();
	}

	/**
	 * Setter for wsAvailableAmt attribute.
	 * @param wsAvailableAmt the new value of wsAvailableAmt
	 */
	public void setWsAvailableAmt(BigDecimal wsAvailableAmt) {
		this.wsAvailableAmt.setValue(wsAvailableAmt);
	}
	/**
	 * Gets the reference for attribute wsTransactionAmtAn.
	 * @return the wsTransactionAmtAn attribute reference
	 */
	public ElementaryRangeReference getWsTransactionAmtAnReference() {
		return wsTransactionAmtAn.getReference();
	}

	/**
	 * Getter for wsTransactionAmtAn attribute.
	 * @return wsTransactionAmtAn attribute
	 */
	public String getWsTransactionAmtAn() {
		return wsTransactionAmtAn.getValue();
	}

	/**
	 * Setter for wsTransactionAmtAn attribute.
	 * @param wsTransactionAmtAn the new value of wsTransactionAmtAn
	 */
	public void setWsTransactionAmtAn(String wsTransactionAmtAn) {
		this.wsTransactionAmtAn.setValue(wsTransactionAmtAn);
	}
	/**
	 * Gets the reference for attribute wsTransactionAmt.
	 * @return the wsTransactionAmt attribute reference
	 */
	public ElementaryRangeReference getWsTransactionAmtReference() {
		return wsTransactionAmt.getReference();
	}

	/**
	 * Getter for wsTransactionAmt attribute.
	 * @return wsTransactionAmt attribute
	 */
	public BigDecimal getWsTransactionAmt() {
		return wsTransactionAmt.getValue();
	}

	/**
	 * Setter for wsTransactionAmt attribute.
	 * @param wsTransactionAmt the new value of wsTransactionAmt
	 */
	public void setWsTransactionAmt(BigDecimal wsTransactionAmt) {
		this.wsTransactionAmt.setValue(wsTransactionAmt);
	}
	/**
	 * Gets the reference for attribute wsApprovedAmt.
	 * @return the wsApprovedAmt attribute reference
	 */
	public ElementaryRangeReference getWsApprovedAmtReference() {
		return wsApprovedAmt.getReference();
	}

	/**
	 * Getter for wsApprovedAmt attribute.
	 * @return wsApprovedAmt attribute
	 */
	public BigDecimal getWsApprovedAmt() {
		return wsApprovedAmt.getValue();
	}

	/**
	 * Setter for wsApprovedAmt attribute.
	 * @param wsApprovedAmt the new value of wsApprovedAmt
	 */
	public void setWsApprovedAmt(BigDecimal wsApprovedAmt) {
		this.wsApprovedAmt.setValue(wsApprovedAmt);
	}
	/**
	 * Gets the reference for attribute wsApprovedAmtDis.
	 * @return the wsApprovedAmtDis attribute reference
	 */
	public ElementaryRangeReference getWsApprovedAmtDisReference() {
		return wsApprovedAmtDis.getReference();
	}

	/**
	 * Getter for wsApprovedAmtDis attribute.
	 * @return wsApprovedAmtDis attribute
	 */
	public String getWsApprovedAmtDis() {
		return wsApprovedAmtDis.getValue();
	}

	/**
	 * Setter for wsApprovedAmtDis attribute.
	 * @param wsApprovedAmtDis the new value of wsApprovedAmtDis
	 */
	public void setWsApprovedAmtDis(String wsApprovedAmtDis) {
		this.wsApprovedAmtDis.setValue(wsApprovedAmtDis);
	}
	/**
	 * Gets the reference for attribute wsTriggerData.
	 * @return the wsTriggerData attribute reference
	 */
	public ElementaryRangeReference getWsTriggerDataReference() {
		return wsTriggerData.getReference();
	}

	/**
	 * Getter for wsTriggerData attribute.
	 * @return wsTriggerData attribute
	 */
	public String getWsTriggerData() {
		return wsTriggerData.getValue();
	}

	/**
	 * Setter for wsTriggerData attribute.
	 * @param wsTriggerData the new value of wsTriggerData
	 */
	public void setWsTriggerData(String wsTriggerData) {
		this.wsTriggerData.setValue(wsTriggerData);
	}
	
	/**
	 * Gets the reference for attribute wsXrefRid.
	 * @return the wsXrefRid attribute reference
	 */
	public RangeReference getWsXrefRidReference() {
		return wsXrefRid.getReference();
	}	
				
	/**
	 * Setter for wsXrefRid .
	 */
   	public void setWsXrefRid(RangeReference reference) {
       	wsXrefRid.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsCardRidCardnum.
	 * @return the wsCardRidCardnum attribute reference
	 */
	public ElementaryRangeReference getWsCardRidCardnumReference() {
		return wsCardRidCardnum.getReference();
	}

	/**
	 * Getter for wsCardRidCardnum attribute.
	 * @return wsCardRidCardnum attribute
	 */
	public String getWsCardRidCardnum() {
		return wsCardRidCardnum.getValue();
	}

	/**
	 * Setter for wsCardRidCardnum attribute.
	 * @param wsCardRidCardnum the new value of wsCardRidCardnum
	 */
	public void setWsCardRidCardnum(String wsCardRidCardnum) {
		this.wsCardRidCardnum.setValue(wsCardRidCardnum);
	}
	/**
	 * Gets the reference for attribute wsCardRidCustId.
	 * @return the wsCardRidCustId attribute reference
	 */
	public ElementaryRangeReference getWsCardRidCustIdReference() {
		return wsCardRidCustId.getReference();
	}

	/**
	 * Getter for wsCardRidCustId attribute.
	 * @return wsCardRidCustId attribute
	 */
	public int getWsCardRidCustId() {
		return wsCardRidCustId.getValue();
	}

	/**
	 * Setter for wsCardRidCustId attribute.
	 * @param wsCardRidCustId the new value of wsCardRidCustId
	 */
	public void setWsCardRidCustId(int wsCardRidCustId) {
		this.wsCardRidCustId.setValue(wsCardRidCustId);
	}
	/**
	 * Gets the reference for attribute wsCardRidCustIdX.
	 * @return the wsCardRidCustIdX attribute reference
	 */
	public ElementaryRangeReference getWsCardRidCustIdXReference() {
		return wsCardRidCustIdX.getReference();
	}

	/**
	 * Getter for wsCardRidCustIdX attribute.
	 * @return wsCardRidCustIdX attribute
	 */
	public String getWsCardRidCustIdX() {
		return wsCardRidCustIdX.getValue();
	}

	/**
	 * Setter for wsCardRidCustIdX attribute.
	 * @param wsCardRidCustIdX the new value of wsCardRidCustIdX
	 */
	public void setWsCardRidCustIdX(String wsCardRidCustIdX) {
		this.wsCardRidCustIdX.setValue(wsCardRidCustIdX);
	}
	/**
	 * Gets the reference for attribute wsCardRidAcctId.
	 * @return the wsCardRidAcctId attribute reference
	 */
	public ElementaryRangeReference getWsCardRidAcctIdReference() {
		return wsCardRidAcctId.getReference();
	}

	/**
	 * Getter for wsCardRidAcctId attribute.
	 * @return wsCardRidAcctId attribute
	 */
	public long getWsCardRidAcctId() {
		return wsCardRidAcctId.getValue();
	}

	/**
	 * Setter for wsCardRidAcctId attribute.
	 * @param wsCardRidAcctId the new value of wsCardRidAcctId
	 */
	public void setWsCardRidAcctId(long wsCardRidAcctId) {
		this.wsCardRidAcctId.setValue(wsCardRidAcctId);
	}
	/**
	 * Gets the reference for attribute wsCardRidAcctIdX.
	 * @return the wsCardRidAcctIdX attribute reference
	 */
	public ElementaryRangeReference getWsCardRidAcctIdXReference() {
		return wsCardRidAcctIdX.getReference();
	}

	/**
	 * Getter for wsCardRidAcctIdX attribute.
	 * @return wsCardRidAcctIdX attribute
	 */
	public String getWsCardRidAcctIdX() {
		return wsCardRidAcctIdX.getValue();
	}

	/**
	 * Setter for wsCardRidAcctIdX attribute.
	 * @param wsCardRidAcctIdX the new value of wsCardRidAcctIdX
	 */
	public void setWsCardRidAcctIdX(String wsCardRidAcctIdX) {
		this.wsCardRidAcctIdX.setValue(wsCardRidAcctIdX);
	}
}
