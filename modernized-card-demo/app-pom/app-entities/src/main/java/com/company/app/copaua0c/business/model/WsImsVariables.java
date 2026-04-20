package com.company.app.copaua0c.business.model;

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
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity WsImsVariables.
 * 
 * <p>About 'psbName' field, <br>
 * </p>
 * 
 * <p>About 'pcbOffset' field, <br>uml entity: com.company.app.copaua0c.business.model.PcbOffset
 * <br></p>
 * 
 * <p>About 'imsReturnCode' field, <br>
 * </p>
 * 
 * <p>About 'statusOk' field, <br>
 * </p>
 * 
 * <p>About 'segmentNotFound' field, <br>
 * </p>
 * 
 * <p>About 'duplicateSegmentFound' field, <br>
 * </p>
 * 
 * <p>About 'wrongParentage' field, <br>
 * </p>
 * 
 * <p>About 'endOfDb' field, <br>
 * </p>
 * 
 * <p>About 'databaseUnavailable' field, <br>
 * </p>
 * 
 * <p>About 'psbScheduledMoreThanOnce' field, <br>
 * </p>
 * 
 * <p>About 'couldNotSchedulePsb' field, <br>
 * </p>
 * 
 * <p>About 'retryCondition' field, <br>
 * </p>
 * 
 * <p>About 'wsImsPsbSchdFlg' field, <br>
 * </p>
 * 
 * <p>About 'imsPsbSchd' field, <br>
 * </p>
 * 
 * <p>About 'imsPsbNotSchd' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsImsVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary psbName = new Elementary(root,new AlphanumericType(8),"PSBPAUTB");
	private final Group pcbOffset = new Group(root);
	private final Elementary pautPcbNum = new Elementary(pcbOffset,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("1"));
	private final Elementary imsReturnCode = new Elementary(root,new AlphanumericType(2));
	private final ConditionName statusOk=new ConditionName(imsReturnCode,"  ",
	"FW");
	private final ConditionName segmentNotFound=new ConditionName(imsReturnCode,"GE");
	private final ConditionName duplicateSegmentFound=new ConditionName(imsReturnCode,"II");
	private final ConditionName wrongParentage=new ConditionName(imsReturnCode,"GP");
	private final ConditionName endOfDb=new ConditionName(imsReturnCode,"GB");
	private final ConditionName databaseUnavailable=new ConditionName(imsReturnCode,"BA");
	private final ConditionName psbScheduledMoreThanOnce=new ConditionName(imsReturnCode,"TC");
	private final ConditionName couldNotSchedulePsb=new ConditionName(imsReturnCode,"TE");
	private final ConditionName retryCondition=new ConditionName(imsReturnCode,"BA",
	"FH",
	"TE");
	private final Elementary wsImsPsbSchdFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName imsPsbSchd=new ConditionName(wsImsPsbSchdFlg,"Y");
	private final ConditionName imsPsbNotSchd=new ConditionName(wsImsPsbSchdFlg,"N");
	
	/**
	 * Instantiate a new WsImsVariables with a default record.
	 * @param configuration the configuration
	 */
	public WsImsVariables(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsImsVariables bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsImsVariables(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute psbName.
	 * @return the psbName attribute reference
	 */
	public ElementaryRangeReference getPsbNameReference() {
		return psbName.getReference();
	}

	/**
	 * Getter for psbName attribute.
	 * @return psbName attribute
	 */
	public String getPsbName() {
		return psbName.getValue();
	}

	/**
	 * Setter for psbName attribute.
	 * @param psbName the new value of psbName
	 */
	public void setPsbName(String psbName) {
		this.psbName.setValue(psbName);
	}
	
	/**
	 * Gets the reference for attribute pcbOffset.
	 * @return the pcbOffset attribute reference
	 */
	public RangeReference getPcbOffsetReference() {
		return pcbOffset.getReference();
	}	
				
	/**
	 * Setter for pcbOffset .
	 */
   	public void setPcbOffset(RangeReference reference) {
       	pcbOffset.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute pautPcbNum.
	 * @return the pautPcbNum attribute reference
	 */
	public ElementaryRangeReference getPautPcbNumReference() {
		return pautPcbNum.getReference();
	}

	/**
	 * Getter for pautPcbNum attribute.
	 * @return pautPcbNum attribute
	 */
	public int getPautPcbNum() {
		return pautPcbNum.getValue();
	}

	/**
	 * Setter for pautPcbNum attribute.
	 * @param pautPcbNum the new value of pautPcbNum
	 */
	public void setPautPcbNum(int pautPcbNum) {
		this.pautPcbNum.setValue(pautPcbNum);
	}
	/**
	 * Gets the reference for attribute imsReturnCode.
	 * @return the imsReturnCode attribute reference
	 */
	public ElementaryRangeReference getImsReturnCodeReference() {
		return imsReturnCode.getReference();
	}

	/**
	 * Getter for imsReturnCode attribute.
	 * @return imsReturnCode attribute
	 */
	public String getImsReturnCode() {
		return imsReturnCode.getValue();
	}

	/**
	 * Setter for imsReturnCode attribute.
	 * @param imsReturnCode the new value of imsReturnCode
	 */
	public void setImsReturnCode(String imsReturnCode) {
		this.imsReturnCode.setValue(imsReturnCode);
	}
	/**
	 * Gets the reference for attribute statusOk.
	 * @return the statusOk attribute reference
	 */
	public ConditionReference getStatusOkReference() {
		return imsReturnCode.getCondition(statusOk);	
	}

	/**
	 * Getter for statusOk attribute.
	 * @return statusOk attribute
	 */
	public boolean isStatusOk() {
		return getStatusOkReference().getValue();	
	}

	/**
	 * Setter for statusOk attribute.
	 * @param statusOk the new value of statusOk
	 */
	public void setStatusOk(boolean statusOk) {
		getStatusOkReference().setValue(statusOk);	
	}
	/**
	 * Gets the reference for attribute segmentNotFound.
	 * @return the segmentNotFound attribute reference
	 */
	public ConditionReference getSegmentNotFoundReference() {
		return imsReturnCode.getCondition(segmentNotFound);	
	}

	/**
	 * Getter for segmentNotFound attribute.
	 * @return segmentNotFound attribute
	 */
	public boolean isSegmentNotFound() {
		return getSegmentNotFoundReference().getValue();	
	}

	/**
	 * Setter for segmentNotFound attribute.
	 * @param segmentNotFound the new value of segmentNotFound
	 */
	public void setSegmentNotFound(boolean segmentNotFound) {
		getSegmentNotFoundReference().setValue(segmentNotFound);	
	}
	/**
	 * Gets the reference for attribute duplicateSegmentFound.
	 * @return the duplicateSegmentFound attribute reference
	 */
	public ConditionReference getDuplicateSegmentFoundReference() {
		return imsReturnCode.getCondition(duplicateSegmentFound);	
	}

	/**
	 * Getter for duplicateSegmentFound attribute.
	 * @return duplicateSegmentFound attribute
	 */
	public boolean isDuplicateSegmentFound() {
		return getDuplicateSegmentFoundReference().getValue();	
	}

	/**
	 * Setter for duplicateSegmentFound attribute.
	 * @param duplicateSegmentFound the new value of duplicateSegmentFound
	 */
	public void setDuplicateSegmentFound(boolean duplicateSegmentFound) {
		getDuplicateSegmentFoundReference().setValue(duplicateSegmentFound);	
	}
	/**
	 * Gets the reference for attribute wrongParentage.
	 * @return the wrongParentage attribute reference
	 */
	public ConditionReference getWrongParentageReference() {
		return imsReturnCode.getCondition(wrongParentage);	
	}

	/**
	 * Getter for wrongParentage attribute.
	 * @return wrongParentage attribute
	 */
	public boolean isWrongParentage() {
		return getWrongParentageReference().getValue();	
	}

	/**
	 * Setter for wrongParentage attribute.
	 * @param wrongParentage the new value of wrongParentage
	 */
	public void setWrongParentage(boolean wrongParentage) {
		getWrongParentageReference().setValue(wrongParentage);	
	}
	/**
	 * Gets the reference for attribute endOfDb.
	 * @return the endOfDb attribute reference
	 */
	public ConditionReference getEndOfDbReference() {
		return imsReturnCode.getCondition(endOfDb);	
	}

	/**
	 * Getter for endOfDb attribute.
	 * @return endOfDb attribute
	 */
	public boolean isEndOfDb() {
		return getEndOfDbReference().getValue();	
	}

	/**
	 * Setter for endOfDb attribute.
	 * @param endOfDb the new value of endOfDb
	 */
	public void setEndOfDb(boolean endOfDb) {
		getEndOfDbReference().setValue(endOfDb);	
	}
	/**
	 * Gets the reference for attribute databaseUnavailable.
	 * @return the databaseUnavailable attribute reference
	 */
	public ConditionReference getDatabaseUnavailableReference() {
		return imsReturnCode.getCondition(databaseUnavailable);	
	}

	/**
	 * Getter for databaseUnavailable attribute.
	 * @return databaseUnavailable attribute
	 */
	public boolean isDatabaseUnavailable() {
		return getDatabaseUnavailableReference().getValue();	
	}

	/**
	 * Setter for databaseUnavailable attribute.
	 * @param databaseUnavailable the new value of databaseUnavailable
	 */
	public void setDatabaseUnavailable(boolean databaseUnavailable) {
		getDatabaseUnavailableReference().setValue(databaseUnavailable);	
	}
	/**
	 * Gets the reference for attribute psbScheduledMoreThanOnce.
	 * @return the psbScheduledMoreThanOnce attribute reference
	 */
	public ConditionReference getPsbScheduledMoreThanOnceReference() {
		return imsReturnCode.getCondition(psbScheduledMoreThanOnce);	
	}

	/**
	 * Getter for psbScheduledMoreThanOnce attribute.
	 * @return psbScheduledMoreThanOnce attribute
	 */
	public boolean isPsbScheduledMoreThanOnce() {
		return getPsbScheduledMoreThanOnceReference().getValue();	
	}

	/**
	 * Setter for psbScheduledMoreThanOnce attribute.
	 * @param psbScheduledMoreThanOnce the new value of psbScheduledMoreThanOnce
	 */
	public void setPsbScheduledMoreThanOnce(boolean psbScheduledMoreThanOnce) {
		getPsbScheduledMoreThanOnceReference().setValue(psbScheduledMoreThanOnce);	
	}
	/**
	 * Gets the reference for attribute couldNotSchedulePsb.
	 * @return the couldNotSchedulePsb attribute reference
	 */
	public ConditionReference getCouldNotSchedulePsbReference() {
		return imsReturnCode.getCondition(couldNotSchedulePsb);	
	}

	/**
	 * Getter for couldNotSchedulePsb attribute.
	 * @return couldNotSchedulePsb attribute
	 */
	public boolean isCouldNotSchedulePsb() {
		return getCouldNotSchedulePsbReference().getValue();	
	}

	/**
	 * Setter for couldNotSchedulePsb attribute.
	 * @param couldNotSchedulePsb the new value of couldNotSchedulePsb
	 */
	public void setCouldNotSchedulePsb(boolean couldNotSchedulePsb) {
		getCouldNotSchedulePsbReference().setValue(couldNotSchedulePsb);	
	}
	/**
	 * Gets the reference for attribute retryCondition.
	 * @return the retryCondition attribute reference
	 */
	public ConditionReference getRetryConditionReference() {
		return imsReturnCode.getCondition(retryCondition);	
	}

	/**
	 * Getter for retryCondition attribute.
	 * @return retryCondition attribute
	 */
	public boolean isRetryCondition() {
		return getRetryConditionReference().getValue();	
	}

	/**
	 * Setter for retryCondition attribute.
	 * @param retryCondition the new value of retryCondition
	 */
	public void setRetryCondition(boolean retryCondition) {
		getRetryConditionReference().setValue(retryCondition);	
	}
	/**
	 * Gets the reference for attribute wsImsPsbSchdFlg.
	 * @return the wsImsPsbSchdFlg attribute reference
	 */
	public ElementaryRangeReference getWsImsPsbSchdFlgReference() {
		return wsImsPsbSchdFlg.getReference();
	}

	/**
	 * Getter for wsImsPsbSchdFlg attribute.
	 * @return wsImsPsbSchdFlg attribute
	 */
	public String getWsImsPsbSchdFlg() {
		return wsImsPsbSchdFlg.getValue();
	}

	/**
	 * Setter for wsImsPsbSchdFlg attribute.
	 * @param wsImsPsbSchdFlg the new value of wsImsPsbSchdFlg
	 */
	public void setWsImsPsbSchdFlg(String wsImsPsbSchdFlg) {
		this.wsImsPsbSchdFlg.setValue(wsImsPsbSchdFlg);
	}
	/**
	 * Gets the reference for attribute imsPsbSchd.
	 * @return the imsPsbSchd attribute reference
	 */
	public ConditionReference getImsPsbSchdReference() {
		return wsImsPsbSchdFlg.getCondition(imsPsbSchd);	
	}

	/**
	 * Getter for imsPsbSchd attribute.
	 * @return imsPsbSchd attribute
	 */
	public boolean isImsPsbSchd() {
		return getImsPsbSchdReference().getValue();	
	}

	/**
	 * Setter for imsPsbSchd attribute.
	 * @param imsPsbSchd the new value of imsPsbSchd
	 */
	public void setImsPsbSchd(boolean imsPsbSchd) {
		getImsPsbSchdReference().setValue(imsPsbSchd);	
	}
	/**
	 * Gets the reference for attribute imsPsbNotSchd.
	 * @return the imsPsbNotSchd attribute reference
	 */
	public ConditionReference getImsPsbNotSchdReference() {
		return wsImsPsbSchdFlg.getCondition(imsPsbNotSchd);	
	}

	/**
	 * Getter for imsPsbNotSchd attribute.
	 * @return imsPsbNotSchd attribute
	 */
	public boolean isImsPsbNotSchd() {
		return getImsPsbNotSchdReference().getValue();	
	}

	/**
	 * Setter for imsPsbNotSchd attribute.
	 * @param imsPsbNotSchd the new value of imsPsbNotSchd
	 */
	public void setImsPsbNotSchd(boolean imsPsbNotSchd) {
		getImsPsbNotSchdReference().setValue(imsPsbNotSchd);	
	}
}
