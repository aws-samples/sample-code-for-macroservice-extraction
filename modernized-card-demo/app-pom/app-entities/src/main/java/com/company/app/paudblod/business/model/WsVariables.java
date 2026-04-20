package com.company.app.paudblod.business.model;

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
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsVariables.
<pre>
 * 
 * Legacy Documentation:<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
</pre>
 * 
 * <p>About 'wsPgmname' field, <br>
 * </p>
 * 
 * <p>About 'currentDate' field, <br>
 * </p>
 * 
 * <p>About 'currentYyddd' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthDate' field, <br>
 * </p>
 * 
 * <p>About 'wsExpiryDays' field, <br>
 * </p>
 * 
 * <p>About 'wsDayDiff' field, <br>
 * </p>
 * 
 * <p>About 'idx' field, <br>
 * </p>
 * 
 * <p>About 'wsCurrAppId' field, <br>
 * </p>
 * 
 * <p>About 'wsNoChkp' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthSmryProcCnt' field, <br>
 * </p>
 * 
 * <p>About 'wsTotRecWritten' field, <br>
 * </p>
 * 
 * <p>About 'wsNoSumryRead' field, <br>
 * </p>
 * 
 * <p>About 'wsNoSumryDeleted' field, <br>
 * </p>
 * 
 * <p>About 'wsNoDtlRead' field, <br>
 * </p>
 * 
 * <p>About 'wsNoDtlDeleted' field, <br>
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
 * <p>About 'wsEndOfAuthdbFlag' field, <br>
 * </p>
 * 
 * <p>About 'endOfAuthdb' field, <br>
 * </p>
 * 
 * <p>About 'notEndOfAuthdb' field, <br>
 * </p>
 * 
 * <p>About 'wsMoreAuthsFlag' field, <br>
 * </p>
 * 
 * <p>About 'moreAuths' field, <br>
 * </p>
 * 
 * <p>About 'noMoreAuths' field, <br>
 * </p>
 * 
 * <p>About 'wsEndOfInfile1' field, <br>
 * </p>
 * 
 * <p>About 'wsEndOfInfile2' field, <br>
 * </p>
 * 
 * <p>About 'wsInfileStatus' field, <br>
 * </p>
 * 
 * <p>About 'wsInfil1Status' field, <br>
 * </p>
 * 
 * <p>About 'wsInfil2Status' field, <br>
 * </p>
 * 
 * <p>About 'endRootSegFile' field, <br>
 * </p>
 * 
 * <p>About 'endChildSegFile' field, <br>
 * </p>
 * 
 * <p>About 'wsCustidStatus' field, <br>
 * </p>
 * 
 * <p>About 'endOfFile' field, <br>
 * </p>
 * 
 * <p>About 'wkChkptId' field, <br>uml entity: com.company.app.paudblod.business.model.WkChkptId
 * <br></p>
 * 
 * @see RecordEntity
 */
public class WsVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsPgmname = new Elementary(root,new AlphanumericType(8),"IMSUNLOD");
	private final Elementary currentDate = new Elementary(root,new ZonedType(6, 0, false));
	private final Elementary currentYyddd = new Elementary(root,new ZonedType(5, 0, false));
	private final Elementary wsAuthDate = new Elementary(root,new ZonedType(5, 0, false));
	private final Elementary wsExpiryDays = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary wsDayDiff = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary idx = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary wsCurrAppId = new Elementary(root,new ZonedType(11, 0, false));
	
	/**
	 * 
	 */
	private final Elementary wsNoChkp = new Elementary(root,new ZonedType(8, 0, false),Integer.valueOf("0"));
	private final Elementary wsAuthSmryProcCnt = new Elementary(root,new ZonedType(8, 0, false),Integer.valueOf("0"));
	private final Elementary wsTotRecWritten = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsNoSumryRead = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsNoSumryDeleted = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsNoDtlRead = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsNoDtlDeleted = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * 
	 */
	private final Elementary wsErrFlg = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName errFlgOn=new ConditionName(wsErrFlg,"Y");
	private final ConditionName errFlgOff=new ConditionName(wsErrFlg,"N");
	private final Elementary wsEndOfAuthdbFlag = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName endOfAuthdb=new ConditionName(wsEndOfAuthdbFlag,"Y");
	private final ConditionName notEndOfAuthdb=new ConditionName(wsEndOfAuthdbFlag,"N");
	private final Elementary wsMoreAuthsFlag = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName moreAuths=new ConditionName(wsMoreAuthsFlag,"Y");
	private final ConditionName noMoreAuths=new ConditionName(wsMoreAuthsFlag,"N");
	private final Elementary wsEndOfInfile1 = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary wsEndOfInfile2 = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary wsInfileStatus = new Elementary(root,new AlphanumericType(2)," ");
	private final Elementary wsInfil1Status = new Elementary(root,new AlphanumericType(2)," ");
	private final Elementary wsInfil2Status = new Elementary(root,new AlphanumericType(2)," ");
	private final Elementary endRootSegFile = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary endChildSegFile = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary wsCustidStatus = new Elementary(root,new AlphanumericType(2)," ");
	private final ConditionName endOfFile=new ConditionName(wsCustidStatus,"10");
	
	/**
	 * 
	 */
	private final Group wkChkptId = new Group(root);
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(wkChkptId,new AlphanumericType(4),"RMAD");
	private final Elementary wkChkptIdCtr = new Elementary(wkChkptId,new ZonedType(4, 0, false),Short.valueOf("0"));
	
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
	 * Gets the reference for attribute wsPgmname.
	 * @return the wsPgmname attribute reference
	 */
	public ElementaryRangeReference getWsPgmnameReference() {
		return wsPgmname.getReference();
	}

	/**
	 * Getter for wsPgmname attribute.
	 * @return wsPgmname attribute
	 */
	public String getWsPgmname() {
		return wsPgmname.getValue();
	}

	/**
	 * Setter for wsPgmname attribute.
	 * @param wsPgmname the new value of wsPgmname
	 */
	public void setWsPgmname(String wsPgmname) {
		this.wsPgmname.setValue(wsPgmname);
	}
	/**
	 * Gets the reference for attribute currentDate.
	 * @return the currentDate attribute reference
	 */
	public ElementaryRangeReference getCurrentDateReference() {
		return currentDate.getReference();
	}

	/**
	 * Getter for currentDate attribute.
	 * @return currentDate attribute
	 */
	public int getCurrentDate() {
		return currentDate.getValue();
	}

	/**
	 * Setter for currentDate attribute.
	 * @param currentDate the new value of currentDate
	 */
	public void setCurrentDate(int currentDate) {
		this.currentDate.setValue(currentDate);
	}
	/**
	 * Gets the reference for attribute currentYyddd.
	 * @return the currentYyddd attribute reference
	 */
	public ElementaryRangeReference getCurrentYydddReference() {
		return currentYyddd.getReference();
	}

	/**
	 * Getter for currentYyddd attribute.
	 * @return currentYyddd attribute
	 */
	public int getCurrentYyddd() {
		return currentYyddd.getValue();
	}

	/**
	 * Setter for currentYyddd attribute.
	 * @param currentYyddd the new value of currentYyddd
	 */
	public void setCurrentYyddd(int currentYyddd) {
		this.currentYyddd.setValue(currentYyddd);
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
	public int getWsAuthDate() {
		return wsAuthDate.getValue();
	}

	/**
	 * Setter for wsAuthDate attribute.
	 * @param wsAuthDate the new value of wsAuthDate
	 */
	public void setWsAuthDate(int wsAuthDate) {
		this.wsAuthDate.setValue(wsAuthDate);
	}
	/**
	 * Gets the reference for attribute wsExpiryDays.
	 * @return the wsExpiryDays attribute reference
	 */
	public ElementaryRangeReference getWsExpiryDaysReference() {
		return wsExpiryDays.getReference();
	}

	/**
	 * Getter for wsExpiryDays attribute.
	 * @return wsExpiryDays attribute
	 */
	public int getWsExpiryDays() {
		return wsExpiryDays.getValue();
	}

	/**
	 * Setter for wsExpiryDays attribute.
	 * @param wsExpiryDays the new value of wsExpiryDays
	 */
	public void setWsExpiryDays(int wsExpiryDays) {
		this.wsExpiryDays.setValue(wsExpiryDays);
	}
	/**
	 * Gets the reference for attribute wsDayDiff.
	 * @return the wsDayDiff attribute reference
	 */
	public ElementaryRangeReference getWsDayDiffReference() {
		return wsDayDiff.getReference();
	}

	/**
	 * Getter for wsDayDiff attribute.
	 * @return wsDayDiff attribute
	 */
	public int getWsDayDiff() {
		return wsDayDiff.getValue();
	}

	/**
	 * Setter for wsDayDiff attribute.
	 * @param wsDayDiff the new value of wsDayDiff
	 */
	public void setWsDayDiff(int wsDayDiff) {
		this.wsDayDiff.setValue(wsDayDiff);
	}
	/**
	 * Gets the reference for attribute idx.
	 * @return the idx attribute reference
	 */
	public ElementaryRangeReference getIdxReference() {
		return idx.getReference();
	}

	/**
	 * Getter for idx attribute.
	 * @return idx attribute
	 */
	public int getIdx() {
		return idx.getValue();
	}

	/**
	 * Setter for idx attribute.
	 * @param idx the new value of idx
	 */
	public void setIdx(int idx) {
		this.idx.setValue(idx);
	}
	/**
	 * Gets the reference for attribute wsCurrAppId.
	 * @return the wsCurrAppId attribute reference
	 */
	public ElementaryRangeReference getWsCurrAppIdReference() {
		return wsCurrAppId.getReference();
	}

	/**
	 * Getter for wsCurrAppId attribute.
	 * @return wsCurrAppId attribute
	 */
	public long getWsCurrAppId() {
		return wsCurrAppId.getValue();
	}

	/**
	 * Setter for wsCurrAppId attribute.
	 * @param wsCurrAppId the new value of wsCurrAppId
	 */
	public void setWsCurrAppId(long wsCurrAppId) {
		this.wsCurrAppId.setValue(wsCurrAppId);
	}
	/**
	 * Gets the reference for attribute wsNoChkp.
	 * @return the wsNoChkp attribute reference
	 */
	public ElementaryRangeReference getWsNoChkpReference() {
		return wsNoChkp.getReference();
	}

	/**
	 * Getter for wsNoChkp attribute.
	 * @return wsNoChkp attribute
	 */
	public int getWsNoChkp() {
		return wsNoChkp.getValue();
	}

	/**
	 * Setter for wsNoChkp attribute.
	 * @param wsNoChkp the new value of wsNoChkp
	 */
	public void setWsNoChkp(int wsNoChkp) {
		this.wsNoChkp.setValue(wsNoChkp);
	}
	/**
	 * Gets the reference for attribute wsAuthSmryProcCnt.
	 * @return the wsAuthSmryProcCnt attribute reference
	 */
	public ElementaryRangeReference getWsAuthSmryProcCntReference() {
		return wsAuthSmryProcCnt.getReference();
	}

	/**
	 * Getter for wsAuthSmryProcCnt attribute.
	 * @return wsAuthSmryProcCnt attribute
	 */
	public int getWsAuthSmryProcCnt() {
		return wsAuthSmryProcCnt.getValue();
	}

	/**
	 * Setter for wsAuthSmryProcCnt attribute.
	 * @param wsAuthSmryProcCnt the new value of wsAuthSmryProcCnt
	 */
	public void setWsAuthSmryProcCnt(int wsAuthSmryProcCnt) {
		this.wsAuthSmryProcCnt.setValue(wsAuthSmryProcCnt);
	}
	/**
	 * Gets the reference for attribute wsTotRecWritten.
	 * @return the wsTotRecWritten attribute reference
	 */
	public ElementaryRangeReference getWsTotRecWrittenReference() {
		return wsTotRecWritten.getReference();
	}

	/**
	 * Getter for wsTotRecWritten attribute.
	 * @return wsTotRecWritten attribute
	 */
	public int getWsTotRecWritten() {
		return wsTotRecWritten.getValue();
	}

	/**
	 * Setter for wsTotRecWritten attribute.
	 * @param wsTotRecWritten the new value of wsTotRecWritten
	 */
	public void setWsTotRecWritten(int wsTotRecWritten) {
		this.wsTotRecWritten.setValue(wsTotRecWritten);
	}
	/**
	 * Gets the reference for attribute wsNoSumryRead.
	 * @return the wsNoSumryRead attribute reference
	 */
	public ElementaryRangeReference getWsNoSumryReadReference() {
		return wsNoSumryRead.getReference();
	}

	/**
	 * Getter for wsNoSumryRead attribute.
	 * @return wsNoSumryRead attribute
	 */
	public int getWsNoSumryRead() {
		return wsNoSumryRead.getValue();
	}

	/**
	 * Setter for wsNoSumryRead attribute.
	 * @param wsNoSumryRead the new value of wsNoSumryRead
	 */
	public void setWsNoSumryRead(int wsNoSumryRead) {
		this.wsNoSumryRead.setValue(wsNoSumryRead);
	}
	/**
	 * Gets the reference for attribute wsNoSumryDeleted.
	 * @return the wsNoSumryDeleted attribute reference
	 */
	public ElementaryRangeReference getWsNoSumryDeletedReference() {
		return wsNoSumryDeleted.getReference();
	}

	/**
	 * Getter for wsNoSumryDeleted attribute.
	 * @return wsNoSumryDeleted attribute
	 */
	public int getWsNoSumryDeleted() {
		return wsNoSumryDeleted.getValue();
	}

	/**
	 * Setter for wsNoSumryDeleted attribute.
	 * @param wsNoSumryDeleted the new value of wsNoSumryDeleted
	 */
	public void setWsNoSumryDeleted(int wsNoSumryDeleted) {
		this.wsNoSumryDeleted.setValue(wsNoSumryDeleted);
	}
	/**
	 * Gets the reference for attribute wsNoDtlRead.
	 * @return the wsNoDtlRead attribute reference
	 */
	public ElementaryRangeReference getWsNoDtlReadReference() {
		return wsNoDtlRead.getReference();
	}

	/**
	 * Getter for wsNoDtlRead attribute.
	 * @return wsNoDtlRead attribute
	 */
	public int getWsNoDtlRead() {
		return wsNoDtlRead.getValue();
	}

	/**
	 * Setter for wsNoDtlRead attribute.
	 * @param wsNoDtlRead the new value of wsNoDtlRead
	 */
	public void setWsNoDtlRead(int wsNoDtlRead) {
		this.wsNoDtlRead.setValue(wsNoDtlRead);
	}
	/**
	 * Gets the reference for attribute wsNoDtlDeleted.
	 * @return the wsNoDtlDeleted attribute reference
	 */
	public ElementaryRangeReference getWsNoDtlDeletedReference() {
		return wsNoDtlDeleted.getReference();
	}

	/**
	 * Getter for wsNoDtlDeleted attribute.
	 * @return wsNoDtlDeleted attribute
	 */
	public int getWsNoDtlDeleted() {
		return wsNoDtlDeleted.getValue();
	}

	/**
	 * Setter for wsNoDtlDeleted attribute.
	 * @param wsNoDtlDeleted the new value of wsNoDtlDeleted
	 */
	public void setWsNoDtlDeleted(int wsNoDtlDeleted) {
		this.wsNoDtlDeleted.setValue(wsNoDtlDeleted);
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
	 * Gets the reference for attribute wsEndOfAuthdbFlag.
	 * @return the wsEndOfAuthdbFlag attribute reference
	 */
	public ElementaryRangeReference getWsEndOfAuthdbFlagReference() {
		return wsEndOfAuthdbFlag.getReference();
	}

	/**
	 * Getter for wsEndOfAuthdbFlag attribute.
	 * @return wsEndOfAuthdbFlag attribute
	 */
	public String getWsEndOfAuthdbFlag() {
		return wsEndOfAuthdbFlag.getValue();
	}

	/**
	 * Setter for wsEndOfAuthdbFlag attribute.
	 * @param wsEndOfAuthdbFlag the new value of wsEndOfAuthdbFlag
	 */
	public void setWsEndOfAuthdbFlag(String wsEndOfAuthdbFlag) {
		this.wsEndOfAuthdbFlag.setValue(wsEndOfAuthdbFlag);
	}
	/**
	 * Gets the reference for attribute endOfAuthdb.
	 * @return the endOfAuthdb attribute reference
	 */
	public ConditionReference getEndOfAuthdbReference() {
		return wsEndOfAuthdbFlag.getCondition(endOfAuthdb);	
	}

	/**
	 * Getter for endOfAuthdb attribute.
	 * @return endOfAuthdb attribute
	 */
	public boolean isEndOfAuthdb() {
		return getEndOfAuthdbReference().getValue();	
	}

	/**
	 * Setter for endOfAuthdb attribute.
	 * @param endOfAuthdb the new value of endOfAuthdb
	 */
	public void setEndOfAuthdb(boolean endOfAuthdb) {
		getEndOfAuthdbReference().setValue(endOfAuthdb);	
	}
	/**
	 * Gets the reference for attribute notEndOfAuthdb.
	 * @return the notEndOfAuthdb attribute reference
	 */
	public ConditionReference getNotEndOfAuthdbReference() {
		return wsEndOfAuthdbFlag.getCondition(notEndOfAuthdb);	
	}

	/**
	 * Getter for notEndOfAuthdb attribute.
	 * @return notEndOfAuthdb attribute
	 */
	public boolean isNotEndOfAuthdb() {
		return getNotEndOfAuthdbReference().getValue();	
	}

	/**
	 * Setter for notEndOfAuthdb attribute.
	 * @param notEndOfAuthdb the new value of notEndOfAuthdb
	 */
	public void setNotEndOfAuthdb(boolean notEndOfAuthdb) {
		getNotEndOfAuthdbReference().setValue(notEndOfAuthdb);	
	}
	/**
	 * Gets the reference for attribute wsMoreAuthsFlag.
	 * @return the wsMoreAuthsFlag attribute reference
	 */
	public ElementaryRangeReference getWsMoreAuthsFlagReference() {
		return wsMoreAuthsFlag.getReference();
	}

	/**
	 * Getter for wsMoreAuthsFlag attribute.
	 * @return wsMoreAuthsFlag attribute
	 */
	public String getWsMoreAuthsFlag() {
		return wsMoreAuthsFlag.getValue();
	}

	/**
	 * Setter for wsMoreAuthsFlag attribute.
	 * @param wsMoreAuthsFlag the new value of wsMoreAuthsFlag
	 */
	public void setWsMoreAuthsFlag(String wsMoreAuthsFlag) {
		this.wsMoreAuthsFlag.setValue(wsMoreAuthsFlag);
	}
	/**
	 * Gets the reference for attribute moreAuths.
	 * @return the moreAuths attribute reference
	 */
	public ConditionReference getMoreAuthsReference() {
		return wsMoreAuthsFlag.getCondition(moreAuths);	
	}

	/**
	 * Getter for moreAuths attribute.
	 * @return moreAuths attribute
	 */
	public boolean isMoreAuths() {
		return getMoreAuthsReference().getValue();	
	}

	/**
	 * Setter for moreAuths attribute.
	 * @param moreAuths the new value of moreAuths
	 */
	public void setMoreAuths(boolean moreAuths) {
		getMoreAuthsReference().setValue(moreAuths);	
	}
	/**
	 * Gets the reference for attribute noMoreAuths.
	 * @return the noMoreAuths attribute reference
	 */
	public ConditionReference getNoMoreAuthsReference() {
		return wsMoreAuthsFlag.getCondition(noMoreAuths);	
	}

	/**
	 * Getter for noMoreAuths attribute.
	 * @return noMoreAuths attribute
	 */
	public boolean isNoMoreAuths() {
		return getNoMoreAuthsReference().getValue();	
	}

	/**
	 * Setter for noMoreAuths attribute.
	 * @param noMoreAuths the new value of noMoreAuths
	 */
	public void setNoMoreAuths(boolean noMoreAuths) {
		getNoMoreAuthsReference().setValue(noMoreAuths);	
	}
	/**
	 * Gets the reference for attribute wsEndOfInfile1.
	 * @return the wsEndOfInfile1 attribute reference
	 */
	public ElementaryRangeReference getWsEndOfInfile1Reference() {
		return wsEndOfInfile1.getReference();
	}

	/**
	 * Getter for wsEndOfInfile1 attribute.
	 * @return wsEndOfInfile1 attribute
	 */
	public String getWsEndOfInfile1() {
		return wsEndOfInfile1.getValue();
	}

	/**
	 * Setter for wsEndOfInfile1 attribute.
	 * @param wsEndOfInfile1 the new value of wsEndOfInfile1
	 */
	public void setWsEndOfInfile1(String wsEndOfInfile1) {
		this.wsEndOfInfile1.setValue(wsEndOfInfile1);
	}
	/**
	 * Gets the reference for attribute wsEndOfInfile2.
	 * @return the wsEndOfInfile2 attribute reference
	 */
	public ElementaryRangeReference getWsEndOfInfile2Reference() {
		return wsEndOfInfile2.getReference();
	}

	/**
	 * Getter for wsEndOfInfile2 attribute.
	 * @return wsEndOfInfile2 attribute
	 */
	public String getWsEndOfInfile2() {
		return wsEndOfInfile2.getValue();
	}

	/**
	 * Setter for wsEndOfInfile2 attribute.
	 * @param wsEndOfInfile2 the new value of wsEndOfInfile2
	 */
	public void setWsEndOfInfile2(String wsEndOfInfile2) {
		this.wsEndOfInfile2.setValue(wsEndOfInfile2);
	}
	/**
	 * Gets the reference for attribute wsInfileStatus.
	 * @return the wsInfileStatus attribute reference
	 */
	public ElementaryRangeReference getWsInfileStatusReference() {
		return wsInfileStatus.getReference();
	}

	/**
	 * Getter for wsInfileStatus attribute.
	 * @return wsInfileStatus attribute
	 */
	public String getWsInfileStatus() {
		return wsInfileStatus.getValue();
	}

	/**
	 * Setter for wsInfileStatus attribute.
	 * @param wsInfileStatus the new value of wsInfileStatus
	 */
	public void setWsInfileStatus(String wsInfileStatus) {
		this.wsInfileStatus.setValue(wsInfileStatus);
	}
	/**
	 * Gets the reference for attribute wsInfil1Status.
	 * @return the wsInfil1Status attribute reference
	 */
	public ElementaryRangeReference getWsInfil1StatusReference() {
		return wsInfil1Status.getReference();
	}

	/**
	 * Getter for wsInfil1Status attribute.
	 * @return wsInfil1Status attribute
	 */
	public String getWsInfil1Status() {
		return wsInfil1Status.getValue();
	}

	/**
	 * Setter for wsInfil1Status attribute.
	 * @param wsInfil1Status the new value of wsInfil1Status
	 */
	public void setWsInfil1Status(String wsInfil1Status) {
		this.wsInfil1Status.setValue(wsInfil1Status);
	}
	/**
	 * Gets the reference for attribute wsInfil2Status.
	 * @return the wsInfil2Status attribute reference
	 */
	public ElementaryRangeReference getWsInfil2StatusReference() {
		return wsInfil2Status.getReference();
	}

	/**
	 * Getter for wsInfil2Status attribute.
	 * @return wsInfil2Status attribute
	 */
	public String getWsInfil2Status() {
		return wsInfil2Status.getValue();
	}

	/**
	 * Setter for wsInfil2Status attribute.
	 * @param wsInfil2Status the new value of wsInfil2Status
	 */
	public void setWsInfil2Status(String wsInfil2Status) {
		this.wsInfil2Status.setValue(wsInfil2Status);
	}
	/**
	 * Gets the reference for attribute endRootSegFile.
	 * @return the endRootSegFile attribute reference
	 */
	public ElementaryRangeReference getEndRootSegFileReference() {
		return endRootSegFile.getReference();
	}

	/**
	 * Getter for endRootSegFile attribute.
	 * @return endRootSegFile attribute
	 */
	public String getEndRootSegFile() {
		return endRootSegFile.getValue();
	}

	/**
	 * Setter for endRootSegFile attribute.
	 * @param endRootSegFile the new value of endRootSegFile
	 */
	public void setEndRootSegFile(String endRootSegFile) {
		this.endRootSegFile.setValue(endRootSegFile);
	}
	/**
	 * Gets the reference for attribute endChildSegFile.
	 * @return the endChildSegFile attribute reference
	 */
	public ElementaryRangeReference getEndChildSegFileReference() {
		return endChildSegFile.getReference();
	}

	/**
	 * Getter for endChildSegFile attribute.
	 * @return endChildSegFile attribute
	 */
	public String getEndChildSegFile() {
		return endChildSegFile.getValue();
	}

	/**
	 * Setter for endChildSegFile attribute.
	 * @param endChildSegFile the new value of endChildSegFile
	 */
	public void setEndChildSegFile(String endChildSegFile) {
		this.endChildSegFile.setValue(endChildSegFile);
	}
	/**
	 * Gets the reference for attribute wsCustidStatus.
	 * @return the wsCustidStatus attribute reference
	 */
	public ElementaryRangeReference getWsCustidStatusReference() {
		return wsCustidStatus.getReference();
	}

	/**
	 * Getter for wsCustidStatus attribute.
	 * @return wsCustidStatus attribute
	 */
	public String getWsCustidStatus() {
		return wsCustidStatus.getValue();
	}

	/**
	 * Setter for wsCustidStatus attribute.
	 * @param wsCustidStatus the new value of wsCustidStatus
	 */
	public void setWsCustidStatus(String wsCustidStatus) {
		this.wsCustidStatus.setValue(wsCustidStatus);
	}
	/**
	 * Gets the reference for attribute endOfFile.
	 * @return the endOfFile attribute reference
	 */
	public ConditionReference getEndOfFileReference() {
		return wsCustidStatus.getCondition(endOfFile);	
	}

	/**
	 * Getter for endOfFile attribute.
	 * @return endOfFile attribute
	 */
	public boolean isEndOfFile() {
		return getEndOfFileReference().getValue();	
	}

	/**
	 * Setter for endOfFile attribute.
	 * @param endOfFile the new value of endOfFile
	 */
	public void setEndOfFile(boolean endOfFile) {
		getEndOfFileReference().setValue(endOfFile);	
	}
	
	/**
	 * Gets the reference for attribute wkChkptId.
	 * @return the wkChkptId attribute reference
	 */
	public RangeReference getWkChkptIdReference() {
		return wkChkptId.getReference();
	}	
				
	/**
	 * Setter for wkChkptId .
	 */
   	public void setWkChkptId(RangeReference reference) {
       	wkChkptId.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wkChkptIdCtr.
	 * @return the wkChkptIdCtr attribute reference
	 */
	public ElementaryRangeReference getWkChkptIdCtrReference() {
		return wkChkptIdCtr.getReference();
	}

	/**
	 * Getter for wkChkptIdCtr attribute.
	 * @return wkChkptIdCtr attribute
	 */
	public int getWkChkptIdCtr() {
		return wkChkptIdCtr.getValue();
	}

	/**
	 * Setter for wkChkptIdCtr attribute.
	 * @param wkChkptIdCtr the new value of wkChkptIdCtr
	 */
	public void setWkChkptIdCtr(int wkChkptIdCtr) {
		this.wkChkptIdCtr.setValue(wkChkptIdCtr);
	}
}
