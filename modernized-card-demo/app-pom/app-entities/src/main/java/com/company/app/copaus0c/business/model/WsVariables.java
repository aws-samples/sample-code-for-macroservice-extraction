package com.company.app.copaus0c.business.model;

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
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsVariables.
 * 
 * <p>About 'wsPgmAuthSmry' field, <br>
 * </p>
 * 
 * <p>About 'wsPgmAuthDtl' field, <br>
 * </p>
 * 
 * <p>About 'wsPgmMenu' field, <br>
 * </p>
 * 
 * <p>About 'wsCicsTranid' field, <br>
 * </p>
 * 
 * <p>About 'wsMessage' field, <br>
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
 * <p>About 'wsCardxrefnameAcctPath' field, <br>
 * </p>
 * 
 * <p>About 'wsCcxrefFile' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctId' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthKeySave' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthAprvStat' field, <br>
 * </p>
 * 
 * <p>About 'wsRespCd' field, <br>
 * </p>
 * 
 * <p>About 'wsReasCd' field, <br>
 * </p>
 * 
 * <p>About 'wsRespCdDis' field, <br>
 * </p>
 * 
 * <p>About 'wsReasCdDis' field, <br>
 * </p>
 * 
 * <p>About 'wsRecCount' field, <br>
 * </p>
 * 
 * <p>About 'wsIdx' field, <br>
 * </p>
 * 
 * <p>About 'wsPageNum' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthAmt' field, <br>
 * </p>
 * 
 * <p>About 'wsDisplayAmt12' field, <br>
 * </p>
 * 
 * <p>About 'wsDisplayAmt9' field, <br>
 * </p>
 * 
 * <p>About 'wsDisplayCount' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthDate' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthTime' field, <br>
 * </p>
 * 
 * <p>About 'wsXrefRid' field, <br>uml entity: com.company.app.copaus0c.business.model.WsXrefRid
 * <br></p>
 * 
 * @see RecordEntity
 */
public class WsVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsPgmAuthSmry = new Elementary(root,new AlphanumericType(8),"COPAUS0C");
	private final Elementary wsPgmAuthDtl = new Elementary(root,new AlphanumericType(8),"COPAUS1C");
	private final Elementary wsPgmMenu = new Elementary(root,new AlphanumericType(8),"COMEN01C");
	private final Elementary wsCicsTranid = new Elementary(root,new AlphanumericType(4),"CPVS");
	private final Elementary wsMessage = new Elementary(root,new AlphanumericType(80)," ");
	private final Elementary wsAcctfilename = new Elementary(root,new AlphanumericType(8),"ACCTDAT ");
	private final Elementary wsCustfilename = new Elementary(root,new AlphanumericType(8),"CUSTDAT ");
	private final Elementary wsCardfilename = new Elementary(root,new AlphanumericType(8),"CARDDAT ");
	private final Elementary wsCardxrefnameAcctPath = new Elementary(root,new AlphanumericType(8),"CXACAIX ");
	private final Elementary wsCcxrefFile = new Elementary(root,new AlphanumericType(8),"CCXREF  ");
	private final Elementary wsAcctId = new Elementary(root,new AlphanumericType(11));
	private final Elementary wsAuthKeySave = new Elementary(root,new AlphanumericType(8));
	private final Elementary wsAuthAprvStat = new Elementary(root,new AlphanumericType(1));
	private final Elementary wsRespCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsReasCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsRespCdDis = new Elementary(root,new ZonedType(9, 0, false));
	private final Elementary wsReasCdDis = new Elementary(root,new ZonedType(9, 0, false));
	private final Elementary wsRecCount = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Elementary wsIdx = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Elementary wsPageNum = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Elementary wsAuthAmt = new Elementary(root,new NumericEditedType("-zzzzzzz9.99"));
	private final Elementary wsDisplayAmt12 = new Elementary(root,new NumericEditedType("-zzzzzzz9.99"));
	private final Elementary wsDisplayAmt9 = new Elementary(root,new NumericEditedType("-zzzz9.99"));
	private final Elementary wsDisplayCount = new Elementary(root,new ZonedType(3, 0, false));
	private final Elementary wsAuthDate = new Elementary(root,new AlphanumericType(8),"00/00/00");
	private final Elementary wsAuthTime = new Elementary(root,new AlphanumericType(8),"00:00:00");
	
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
	 * Gets the reference for attribute wsPgmMenu.
	 * @return the wsPgmMenu attribute reference
	 */
	public ElementaryRangeReference getWsPgmMenuReference() {
		return wsPgmMenu.getReference();
	}

	/**
	 * Getter for wsPgmMenu attribute.
	 * @return wsPgmMenu attribute
	 */
	public String getWsPgmMenu() {
		return wsPgmMenu.getValue();
	}

	/**
	 * Setter for wsPgmMenu attribute.
	 * @param wsPgmMenu the new value of wsPgmMenu
	 */
	public void setWsPgmMenu(String wsPgmMenu) {
		this.wsPgmMenu.setValue(wsPgmMenu);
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
	 * Gets the reference for attribute wsCardxrefnameAcctPath.
	 * @return the wsCardxrefnameAcctPath attribute reference
	 */
	public ElementaryRangeReference getWsCardxrefnameAcctPathReference() {
		return wsCardxrefnameAcctPath.getReference();
	}

	/**
	 * Getter for wsCardxrefnameAcctPath attribute.
	 * @return wsCardxrefnameAcctPath attribute
	 */
	public String getWsCardxrefnameAcctPath() {
		return wsCardxrefnameAcctPath.getValue();
	}

	/**
	 * Setter for wsCardxrefnameAcctPath attribute.
	 * @param wsCardxrefnameAcctPath the new value of wsCardxrefnameAcctPath
	 */
	public void setWsCardxrefnameAcctPath(String wsCardxrefnameAcctPath) {
		this.wsCardxrefnameAcctPath.setValue(wsCardxrefnameAcctPath);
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
	public String getWsAcctId() {
		return wsAcctId.getValue();
	}

	/**
	 * Setter for wsAcctId attribute.
	 * @param wsAcctId the new value of wsAcctId
	 */
	public void setWsAcctId(String wsAcctId) {
		this.wsAcctId.setValue(wsAcctId);
	}
	/**
	 * Gets the reference for attribute wsAuthKeySave.
	 * @return the wsAuthKeySave attribute reference
	 */
	public ElementaryRangeReference getWsAuthKeySaveReference() {
		return wsAuthKeySave.getReference();
	}

	/**
	 * Getter for wsAuthKeySave attribute.
	 * @return wsAuthKeySave attribute
	 */
	public String getWsAuthKeySave() {
		return wsAuthKeySave.getValue();
	}

	/**
	 * Setter for wsAuthKeySave attribute.
	 * @param wsAuthKeySave the new value of wsAuthKeySave
	 */
	public void setWsAuthKeySave(String wsAuthKeySave) {
		this.wsAuthKeySave.setValue(wsAuthKeySave);
	}
	/**
	 * Gets the reference for attribute wsAuthAprvStat.
	 * @return the wsAuthAprvStat attribute reference
	 */
	public ElementaryRangeReference getWsAuthAprvStatReference() {
		return wsAuthAprvStat.getReference();
	}

	/**
	 * Getter for wsAuthAprvStat attribute.
	 * @return wsAuthAprvStat attribute
	 */
	public String getWsAuthAprvStat() {
		return wsAuthAprvStat.getValue();
	}

	/**
	 * Setter for wsAuthAprvStat attribute.
	 * @param wsAuthAprvStat the new value of wsAuthAprvStat
	 */
	public void setWsAuthAprvStat(String wsAuthAprvStat) {
		this.wsAuthAprvStat.setValue(wsAuthAprvStat);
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
	 * Gets the reference for attribute wsRespCdDis.
	 * @return the wsRespCdDis attribute reference
	 */
	public ElementaryRangeReference getWsRespCdDisReference() {
		return wsRespCdDis.getReference();
	}

	/**
	 * Getter for wsRespCdDis attribute.
	 * @return wsRespCdDis attribute
	 */
	public int getWsRespCdDis() {
		return wsRespCdDis.getValue();
	}

	/**
	 * Setter for wsRespCdDis attribute.
	 * @param wsRespCdDis the new value of wsRespCdDis
	 */
	public void setWsRespCdDis(int wsRespCdDis) {
		this.wsRespCdDis.setValue(wsRespCdDis);
	}
	/**
	 * Gets the reference for attribute wsReasCdDis.
	 * @return the wsReasCdDis attribute reference
	 */
	public ElementaryRangeReference getWsReasCdDisReference() {
		return wsReasCdDis.getReference();
	}

	/**
	 * Getter for wsReasCdDis attribute.
	 * @return wsReasCdDis attribute
	 */
	public int getWsReasCdDis() {
		return wsReasCdDis.getValue();
	}

	/**
	 * Setter for wsReasCdDis attribute.
	 * @param wsReasCdDis the new value of wsReasCdDis
	 */
	public void setWsReasCdDis(int wsReasCdDis) {
		this.wsReasCdDis.setValue(wsReasCdDis);
	}
	/**
	 * Gets the reference for attribute wsRecCount.
	 * @return the wsRecCount attribute reference
	 */
	public ElementaryRangeReference getWsRecCountReference() {
		return wsRecCount.getReference();
	}

	/**
	 * Getter for wsRecCount attribute.
	 * @return wsRecCount attribute
	 */
	public int getWsRecCount() {
		return wsRecCount.getValue();
	}

	/**
	 * Setter for wsRecCount attribute.
	 * @param wsRecCount the new value of wsRecCount
	 */
	public void setWsRecCount(int wsRecCount) {
		this.wsRecCount.setValue(wsRecCount);
	}
	/**
	 * Gets the reference for attribute wsIdx.
	 * @return the wsIdx attribute reference
	 */
	public ElementaryRangeReference getWsIdxReference() {
		return wsIdx.getReference();
	}

	/**
	 * Getter for wsIdx attribute.
	 * @return wsIdx attribute
	 */
	public int getWsIdx() {
		return wsIdx.getValue();
	}

	/**
	 * Setter for wsIdx attribute.
	 * @param wsIdx the new value of wsIdx
	 */
	public void setWsIdx(int wsIdx) {
		this.wsIdx.setValue(wsIdx);
	}
	/**
	 * Gets the reference for attribute wsPageNum.
	 * @return the wsPageNum attribute reference
	 */
	public ElementaryRangeReference getWsPageNumReference() {
		return wsPageNum.getReference();
	}

	/**
	 * Getter for wsPageNum attribute.
	 * @return wsPageNum attribute
	 */
	public int getWsPageNum() {
		return wsPageNum.getValue();
	}

	/**
	 * Setter for wsPageNum attribute.
	 * @param wsPageNum the new value of wsPageNum
	 */
	public void setWsPageNum(int wsPageNum) {
		this.wsPageNum.setValue(wsPageNum);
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
	 * Gets the reference for attribute wsDisplayAmt12.
	 * @return the wsDisplayAmt12 attribute reference
	 */
	public ElementaryRangeReference getWsDisplayAmt12Reference() {
		return wsDisplayAmt12.getReference();
	}

	/**
	 * Getter for wsDisplayAmt12 attribute.
	 * @return wsDisplayAmt12 attribute
	 */
	public String getWsDisplayAmt12() {
		return wsDisplayAmt12.getValue();
	}

	/**
	 * Setter for wsDisplayAmt12 attribute.
	 * @param wsDisplayAmt12 the new value of wsDisplayAmt12
	 */
	public void setWsDisplayAmt12(String wsDisplayAmt12) {
		this.wsDisplayAmt12.setValue(wsDisplayAmt12);
	}
	/**
	 * Gets the reference for attribute wsDisplayAmt9.
	 * @return the wsDisplayAmt9 attribute reference
	 */
	public ElementaryRangeReference getWsDisplayAmt9Reference() {
		return wsDisplayAmt9.getReference();
	}

	/**
	 * Getter for wsDisplayAmt9 attribute.
	 * @return wsDisplayAmt9 attribute
	 */
	public String getWsDisplayAmt9() {
		return wsDisplayAmt9.getValue();
	}

	/**
	 * Setter for wsDisplayAmt9 attribute.
	 * @param wsDisplayAmt9 the new value of wsDisplayAmt9
	 */
	public void setWsDisplayAmt9(String wsDisplayAmt9) {
		this.wsDisplayAmt9.setValue(wsDisplayAmt9);
	}
	/**
	 * Gets the reference for attribute wsDisplayCount.
	 * @return the wsDisplayCount attribute reference
	 */
	public ElementaryRangeReference getWsDisplayCountReference() {
		return wsDisplayCount.getReference();
	}

	/**
	 * Getter for wsDisplayCount attribute.
	 * @return wsDisplayCount attribute
	 */
	public int getWsDisplayCount() {
		return wsDisplayCount.getValue();
	}

	/**
	 * Setter for wsDisplayCount attribute.
	 * @param wsDisplayCount the new value of wsDisplayCount
	 */
	public void setWsDisplayCount(int wsDisplayCount) {
		this.wsDisplayCount.setValue(wsDisplayCount);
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
