package com.company.app.cotrtlic.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.FixedArray;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity WsThisProgcommarea.
<pre>
 * 
 * Legacy Documentation:<br>
 *  <br>
 *   Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:57 CDT<br>
 *  <br>
</pre>
 * 
 * <p>About 'wsCaTypeCd' field, <br>
 * </p>
 * 
 * <p>About 'wsCaTypeCdN' field, <br>
 * </p>
 * 
 * <p>About 'wsCaTypeDesc' field, <br>
 * </p>
 * 
 * <p>About 'wsCaAllRowsOut' field, <br>
 * </p>
 * 
 * <p>About 'wsCaScreenRowsOut' field, <br>uml entity: com.company.app.cotrtlic.business.model.wsCaScreenRowsOut
 * <br></p>
 * 
 * <p>About 'wsCaRowSelected' field, <br>
 * </p>
 * 
 * <p>About 'wsCaPagingVariables' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsCaPagingVariables
 * <br></p>
 * 
 * <p>About 'wsCaDeleteFlag' field, <br>
 * </p>
 * 
 * <p>About 'caDeleteNotRequested' field, <br>
 * </p>
 * 
 * <p>About 'caDeleteRequested' field, <br>
 * </p>
 * 
 * <p>About 'caDeleteSucceeded' field, <br>
 * </p>
 * 
 * <p>About 'wsCaUpdateFlag' field, <br>
 * </p>
 * 
 * <p>About 'caUpdateNotRequested' field, <br>
 * </p>
 * 
 * <p>About 'caUpdateRequested' field, <br>
 * </p>
 * 
 * <p>About 'caUpdateSucceeded' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsThisProgcommarea extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Union union = new Union(root);
	private final Elementary wsCaTypeCd = new Elementary(union,new AlphanumericType(2)," ");
	private final Elementary wsCaTypeCdN = new Elementary(union,new ZonedType(2, 0, false));
	private final Elementary wsCaTypeDesc = new Elementary(root,new AlphanumericType(50));
	private final Group group = new Group(root);
	private final Union union1 = new Union(group);
	private final Elementary wsCaAllRowsOut = new Elementary(union1,new AlphanumericType(364));
	private final Group group1 = new Group(union1);
	private final Group wsCaScreenRowsOut = new Group(group1,new FixedArray(7));
	private final Group wsCaEachRowOut = new Group(wsCaScreenRowsOut);
	private final Elementary wsCaRowTrCodeOut = new Elementary(wsCaEachRowOut,new AlphanumericType(2));
	private final Elementary wsCaRowTrDescOut = new Elementary(wsCaEachRowOut,new AlphanumericType(50));
	private final Elementary wsCaRowSelected = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Group wsCaPagingVariables = new Group(root);
	private final Group wsCaLastTtypekey = new Group(wsCaPagingVariables);
	private final Elementary wsCaLastTrCode = new Elementary(wsCaLastTtypekey,new AlphanumericType(2));
	private final Group wsCaFirstTtypekey = new Group(wsCaPagingVariables);
	private final Elementary wsCaFirstTrCode = new Elementary(wsCaFirstTtypekey,new AlphanumericType(2));
	private final Elementary wsCaScreenNum = new Elementary(wsCaPagingVariables,new ZonedType(1, 0, false));
	private final ConditionName caFirstPage=new ConditionName(wsCaScreenNum,new BigDecimal("1"));
	private final Elementary wsCaLastPageDisplayed = new Elementary(wsCaPagingVariables,new ZonedType(1, 0, false));
	private final ConditionName caLastPageShown=new ConditionName(wsCaLastPageDisplayed,new BigDecimal("0"));
	private final ConditionName caLastPageNotShown=new ConditionName(wsCaLastPageDisplayed,new BigDecimal("9"));
	private final Elementary wsCaNextPageInd = new Elementary(wsCaPagingVariables,new AlphanumericType(1));
	private final ConditionName caNextPageNotExists=new ConditionName(wsCaNextPageInd,Record.LOW_VALUES);
	private final ConditionName caNextPageExists=new ConditionName(wsCaNextPageInd,"Y");
	private final Elementary wsCaDeleteFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName caDeleteNotRequested=new ConditionName(wsCaDeleteFlag,Record.LOW_VALUES);
	private final ConditionName caDeleteRequested=new ConditionName(wsCaDeleteFlag,"Y");
	private final ConditionName caDeleteSucceeded=new ConditionName(wsCaDeleteFlag,Record.LOW_VALUES);
	private final Elementary wsCaUpdateFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName caUpdateNotRequested=new ConditionName(wsCaUpdateFlag,Record.LOW_VALUES);
	private final ConditionName caUpdateRequested=new ConditionName(wsCaUpdateFlag,"Y");
	private final ConditionName caUpdateSucceeded=new ConditionName(wsCaUpdateFlag,Record.LOW_VALUES);
	
	/**
	 * Instantiate a new WsThisProgcommarea with a default record.
	 * @param configuration the configuration
	 */
	public WsThisProgcommarea(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsThisProgcommarea bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsThisProgcommarea(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsCaTypeCd.
	 * @return the wsCaTypeCd attribute reference
	 */
	public ElementaryRangeReference getWsCaTypeCdReference() {
		return wsCaTypeCd.getReference();
	}

	/**
	 * Getter for wsCaTypeCd attribute.
	 * @return wsCaTypeCd attribute
	 */
	public String getWsCaTypeCd() {
		return wsCaTypeCd.getValue();
	}

	/**
	 * Setter for wsCaTypeCd attribute.
	 * @param wsCaTypeCd the new value of wsCaTypeCd
	 */
	public void setWsCaTypeCd(String wsCaTypeCd) {
		this.wsCaTypeCd.setValue(wsCaTypeCd);
	}
	/**
	 * Gets the reference for attribute wsCaTypeCdN.
	 * @return the wsCaTypeCdN attribute reference
	 */
	public ElementaryRangeReference getWsCaTypeCdNReference() {
		return wsCaTypeCdN.getReference();
	}

	/**
	 * Getter for wsCaTypeCdN attribute.
	 * @return wsCaTypeCdN attribute
	 */
	public int getWsCaTypeCdN() {
		return wsCaTypeCdN.getValue();
	}

	/**
	 * Setter for wsCaTypeCdN attribute.
	 * @param wsCaTypeCdN the new value of wsCaTypeCdN
	 */
	public void setWsCaTypeCdN(int wsCaTypeCdN) {
		this.wsCaTypeCdN.setValue(wsCaTypeCdN);
	}
	/**
	 * Gets the reference for attribute wsCaTypeDesc.
	 * @return the wsCaTypeDesc attribute reference
	 */
	public ElementaryRangeReference getWsCaTypeDescReference() {
		return wsCaTypeDesc.getReference();
	}

	/**
	 * Getter for wsCaTypeDesc attribute.
	 * @return wsCaTypeDesc attribute
	 */
	public String getWsCaTypeDesc() {
		return wsCaTypeDesc.getValue();
	}

	/**
	 * Setter for wsCaTypeDesc attribute.
	 * @param wsCaTypeDesc the new value of wsCaTypeDesc
	 */
	public void setWsCaTypeDesc(String wsCaTypeDesc) {
		this.wsCaTypeDesc.setValue(wsCaTypeDesc);
	}
	/**
	 * Gets the reference for attribute wsCaAllRowsOut.
	 * @return the wsCaAllRowsOut attribute reference
	 */
	public ElementaryRangeReference getWsCaAllRowsOutReference() {
		return wsCaAllRowsOut.getReference();
	}

	/**
	 * Getter for wsCaAllRowsOut attribute.
	 * @return wsCaAllRowsOut attribute
	 */
	public String getWsCaAllRowsOut() {
		return wsCaAllRowsOut.getValue();
	}

	/**
	 * Setter for wsCaAllRowsOut attribute.
	 * @param wsCaAllRowsOut the new value of wsCaAllRowsOut
	 */
	public void setWsCaAllRowsOut(String wsCaAllRowsOut) {
		this.wsCaAllRowsOut.setValue(wsCaAllRowsOut);
	}
	/**
	 * Indexed getter for group wsCaScreenRowsOut attribute.
	 * @param indexes the indexes
	 * @return wsCaScreenRowsOut attribute
	 */
	public RangeReference getItemFromWsCaScreenRowsOutReference(Integer... indexes){
		return wsCaScreenRowsOut.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsCaScreenRowsOut attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsCaScreenRowsOut( RangeReference rangeReference, Integer... indexes){
		wsCaScreenRowsOut.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsCaScreenRowsOut attribute.
	 * @return  the collection size for attribute wsCaScreenRowsOut
	 */
	public int getWsCaScreenRowsOutSize(){	
		return wsCaScreenRowsOut.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsCaScreenRowsOut.
	 * @return the wsCaScreenRowsOut attribute reference
	 */
	public RangeReference getWsCaScreenRowsOutReference() {
		return wsCaScreenRowsOut.getReference();
	}			
	
	/**
	 * Indexed getter for group wsCaEachRowOut attribute.
	 * @param indexes the indexes
	 * @return wsCaEachRowOut attribute
	 */
	public RangeReference getItemFromWsCaEachRowOutReference(Integer... indexes){
		return wsCaEachRowOut.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsCaEachRowOut attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsCaEachRowOut( RangeReference rangeReference, Integer... indexes){
		wsCaEachRowOut.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsCaEachRowOut attribute.
	 * @return  the collection size for attribute wsCaEachRowOut
	 */
	public int getWsCaEachRowOutSize(){	
		return wsCaEachRowOut.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsCaEachRowOut.
	 * @return the wsCaEachRowOut attribute reference
	 */
	public RangeReference getWsCaEachRowOutReference() {
		return wsCaEachRowOut.getReference();
	}			
	
	/**
	 * Indexed getter for wsCaRowTrCodeOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrCodeOut attribute
	 */
	public ElementaryRangeReference getItemFromWsCaRowTrCodeOutReference(Integer... indexes) {
		return wsCaRowTrCodeOut.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsCaRowTrCodeOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrCodeOut attribute
	 */
	public String getItemFromWsCaRowTrCodeOut(Integer... indexes) {
		return wsCaRowTrCodeOut.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsCaRowTrCodeOut attribute.
	 * @param wsCaRowTrCodeOut the new value of wsCaRowTrCodeOut for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsCaRowTrCodeOut(String wsCaRowTrCodeOut,Integer... indexes) {
		this.wsCaRowTrCodeOut.setIndexedValue(wsCaRowTrCodeOut,indexes);
	}
	
	/**
	 * Collection size getter for wsCaRowTrCodeOut attribute.
	 * @return  the collection size for attributewsCaRowTrCodeOut
	 */
	public int getWsCaRowTrCodeOutSize(){
		return wsCaRowTrCodeOut.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsCaRowTrCodeOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrCodeOut attribute
	 */
	public ElementaryRangeReference getWsCaRowTrCodeOutReference() {
		return wsCaRowTrCodeOut.getReference();
	}
	
	/**
	 * Indexed getter for wsCaRowTrCodeOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrCodeOut attribute
	 */
	public String getWsCaRowTrCodeOut() {
		return wsCaRowTrCodeOut.getValue();
	}
	
	/**
	 * Indexed setter for wsCaRowTrCodeOut attribute.
	 * @param wsCaRowTrCodeOut the new value of wsCaRowTrCodeOut for given indexes
	 * @param indexes the indexes
	 */
	public void setWsCaRowTrCodeOut(String wsCaRowTrCodeOut) {
		this.wsCaRowTrCodeOut.setValue(wsCaRowTrCodeOut);
	}
	
	/**
	 * Indexed getter for wsCaRowTrDescOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrDescOut attribute
	 */
	public ElementaryRangeReference getItemFromWsCaRowTrDescOutReference(Integer... indexes) {
		return wsCaRowTrDescOut.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsCaRowTrDescOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrDescOut attribute
	 */
	public String getItemFromWsCaRowTrDescOut(Integer... indexes) {
		return wsCaRowTrDescOut.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsCaRowTrDescOut attribute.
	 * @param wsCaRowTrDescOut the new value of wsCaRowTrDescOut for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsCaRowTrDescOut(String wsCaRowTrDescOut,Integer... indexes) {
		this.wsCaRowTrDescOut.setIndexedValue(wsCaRowTrDescOut,indexes);
	}
	
	/**
	 * Collection size getter for wsCaRowTrDescOut attribute.
	 * @return  the collection size for attributewsCaRowTrDescOut
	 */
	public int getWsCaRowTrDescOutSize(){
		return wsCaRowTrDescOut.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsCaRowTrDescOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrDescOut attribute
	 */
	public ElementaryRangeReference getWsCaRowTrDescOutReference() {
		return wsCaRowTrDescOut.getReference();
	}
	
	/**
	 * Indexed getter for wsCaRowTrDescOut attribute.
	 * @param indexes the indexes
	 * @return wsCaRowTrDescOut attribute
	 */
	public String getWsCaRowTrDescOut() {
		return wsCaRowTrDescOut.getValue();
	}
	
	/**
	 * Indexed setter for wsCaRowTrDescOut attribute.
	 * @param wsCaRowTrDescOut the new value of wsCaRowTrDescOut for given indexes
	 * @param indexes the indexes
	 */
	public void setWsCaRowTrDescOut(String wsCaRowTrDescOut) {
		this.wsCaRowTrDescOut.setValue(wsCaRowTrDescOut);
	}
	
	/**
	 * Gets the reference for attribute wsCaRowSelected.
	 * @return the wsCaRowSelected attribute reference
	 */
	public ElementaryRangeReference getWsCaRowSelectedReference() {
		return wsCaRowSelected.getReference();
	}

	/**
	 * Getter for wsCaRowSelected attribute.
	 * @return wsCaRowSelected attribute
	 */
	public int getWsCaRowSelected() {
		return wsCaRowSelected.getValue();
	}

	/**
	 * Setter for wsCaRowSelected attribute.
	 * @param wsCaRowSelected the new value of wsCaRowSelected
	 */
	public void setWsCaRowSelected(int wsCaRowSelected) {
		this.wsCaRowSelected.setValue(wsCaRowSelected);
	}
	
	/**
	 * Gets the reference for attribute wsCaPagingVariables.
	 * @return the wsCaPagingVariables attribute reference
	 */
	public RangeReference getWsCaPagingVariablesReference() {
		return wsCaPagingVariables.getReference();
	}	
				
	/**
	 * Setter for wsCaPagingVariables .
	 */
   	public void setWsCaPagingVariables(RangeReference reference) {
       	wsCaPagingVariables.getReference().setBytes(reference.getBytes());
   	}
 
	
	/**
	 * Gets the reference for attribute wsCaLastTtypekey.
	 * @return the wsCaLastTtypekey attribute reference
	 */
	public RangeReference getWsCaLastTtypekeyReference() {
		return wsCaLastTtypekey.getReference();
	}	
				
	/**
	 * Setter for wsCaLastTtypekey .
	 */
   	public void setWsCaLastTtypekey(RangeReference reference) {
       	wsCaLastTtypekey.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsCaLastTrCode.
	 * @return the wsCaLastTrCode attribute reference
	 */
	public ElementaryRangeReference getWsCaLastTrCodeReference() {
		return wsCaLastTrCode.getReference();
	}

	/**
	 * Getter for wsCaLastTrCode attribute.
	 * @return wsCaLastTrCode attribute
	 */
	public String getWsCaLastTrCode() {
		return wsCaLastTrCode.getValue();
	}

	/**
	 * Setter for wsCaLastTrCode attribute.
	 * @param wsCaLastTrCode the new value of wsCaLastTrCode
	 */
	public void setWsCaLastTrCode(String wsCaLastTrCode) {
		this.wsCaLastTrCode.setValue(wsCaLastTrCode);
	}
	
	/**
	 * Gets the reference for attribute wsCaFirstTtypekey.
	 * @return the wsCaFirstTtypekey attribute reference
	 */
	public RangeReference getWsCaFirstTtypekeyReference() {
		return wsCaFirstTtypekey.getReference();
	}	
				
	/**
	 * Setter for wsCaFirstTtypekey .
	 */
   	public void setWsCaFirstTtypekey(RangeReference reference) {
       	wsCaFirstTtypekey.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsCaFirstTrCode.
	 * @return the wsCaFirstTrCode attribute reference
	 */
	public ElementaryRangeReference getWsCaFirstTrCodeReference() {
		return wsCaFirstTrCode.getReference();
	}

	/**
	 * Getter for wsCaFirstTrCode attribute.
	 * @return wsCaFirstTrCode attribute
	 */
	public String getWsCaFirstTrCode() {
		return wsCaFirstTrCode.getValue();
	}

	/**
	 * Setter for wsCaFirstTrCode attribute.
	 * @param wsCaFirstTrCode the new value of wsCaFirstTrCode
	 */
	public void setWsCaFirstTrCode(String wsCaFirstTrCode) {
		this.wsCaFirstTrCode.setValue(wsCaFirstTrCode);
	}
	/**
	 * Gets the reference for attribute wsCaScreenNum.
	 * @return the wsCaScreenNum attribute reference
	 */
	public ElementaryRangeReference getWsCaScreenNumReference() {
		return wsCaScreenNum.getReference();
	}

	/**
	 * Getter for wsCaScreenNum attribute.
	 * @return wsCaScreenNum attribute
	 */
	public int getWsCaScreenNum() {
		return wsCaScreenNum.getValue();
	}

	/**
	 * Setter for wsCaScreenNum attribute.
	 * @param wsCaScreenNum the new value of wsCaScreenNum
	 */
	public void setWsCaScreenNum(int wsCaScreenNum) {
		this.wsCaScreenNum.setValue(wsCaScreenNum);
	}
	/**
	 * Gets the reference for attribute caFirstPage.
	 * @return the caFirstPage attribute reference
	 */
	public ConditionReference getCaFirstPageReference() {
		return wsCaScreenNum.getCondition(caFirstPage);	
	}

	/**
	 * Getter for caFirstPage attribute.
	 * @return caFirstPage attribute
	 */
	public boolean isCaFirstPage() {
		return getCaFirstPageReference().getValue();	
	}

	/**
	 * Setter for caFirstPage attribute.
	 * @param caFirstPage the new value of caFirstPage
	 */
	public void setCaFirstPage(boolean caFirstPage) {
		getCaFirstPageReference().setValue(caFirstPage);	
	}
	/**
	 * Gets the reference for attribute wsCaLastPageDisplayed.
	 * @return the wsCaLastPageDisplayed attribute reference
	 */
	public ElementaryRangeReference getWsCaLastPageDisplayedReference() {
		return wsCaLastPageDisplayed.getReference();
	}

	/**
	 * Getter for wsCaLastPageDisplayed attribute.
	 * @return wsCaLastPageDisplayed attribute
	 */
	public int getWsCaLastPageDisplayed() {
		return wsCaLastPageDisplayed.getValue();
	}

	/**
	 * Setter for wsCaLastPageDisplayed attribute.
	 * @param wsCaLastPageDisplayed the new value of wsCaLastPageDisplayed
	 */
	public void setWsCaLastPageDisplayed(int wsCaLastPageDisplayed) {
		this.wsCaLastPageDisplayed.setValue(wsCaLastPageDisplayed);
	}
	/**
	 * Gets the reference for attribute caLastPageShown.
	 * @return the caLastPageShown attribute reference
	 */
	public ConditionReference getCaLastPageShownReference() {
		return wsCaLastPageDisplayed.getCondition(caLastPageShown);	
	}

	/**
	 * Getter for caLastPageShown attribute.
	 * @return caLastPageShown attribute
	 */
	public boolean isCaLastPageShown() {
		return getCaLastPageShownReference().getValue();	
	}

	/**
	 * Setter for caLastPageShown attribute.
	 * @param caLastPageShown the new value of caLastPageShown
	 */
	public void setCaLastPageShown(boolean caLastPageShown) {
		getCaLastPageShownReference().setValue(caLastPageShown);	
	}
	/**
	 * Gets the reference for attribute caLastPageNotShown.
	 * @return the caLastPageNotShown attribute reference
	 */
	public ConditionReference getCaLastPageNotShownReference() {
		return wsCaLastPageDisplayed.getCondition(caLastPageNotShown);	
	}

	/**
	 * Getter for caLastPageNotShown attribute.
	 * @return caLastPageNotShown attribute
	 */
	public boolean isCaLastPageNotShown() {
		return getCaLastPageNotShownReference().getValue();	
	}

	/**
	 * Setter for caLastPageNotShown attribute.
	 * @param caLastPageNotShown the new value of caLastPageNotShown
	 */
	public void setCaLastPageNotShown(boolean caLastPageNotShown) {
		getCaLastPageNotShownReference().setValue(caLastPageNotShown);	
	}
	/**
	 * Gets the reference for attribute wsCaNextPageInd.
	 * @return the wsCaNextPageInd attribute reference
	 */
	public ElementaryRangeReference getWsCaNextPageIndReference() {
		return wsCaNextPageInd.getReference();
	}

	/**
	 * Getter for wsCaNextPageInd attribute.
	 * @return wsCaNextPageInd attribute
	 */
	public String getWsCaNextPageInd() {
		return wsCaNextPageInd.getValue();
	}

	/**
	 * Setter for wsCaNextPageInd attribute.
	 * @param wsCaNextPageInd the new value of wsCaNextPageInd
	 */
	public void setWsCaNextPageInd(String wsCaNextPageInd) {
		this.wsCaNextPageInd.setValue(wsCaNextPageInd);
	}
	/**
	 * Gets the reference for attribute caNextPageNotExists.
	 * @return the caNextPageNotExists attribute reference
	 */
	public ConditionReference getCaNextPageNotExistsReference() {
		return wsCaNextPageInd.getCondition(caNextPageNotExists);	
	}

	/**
	 * Getter for caNextPageNotExists attribute.
	 * @return caNextPageNotExists attribute
	 */
	public boolean isCaNextPageNotExists() {
		return getCaNextPageNotExistsReference().getValue();	
	}

	/**
	 * Setter for caNextPageNotExists attribute.
	 * @param caNextPageNotExists the new value of caNextPageNotExists
	 */
	public void setCaNextPageNotExists(boolean caNextPageNotExists) {
		getCaNextPageNotExistsReference().setValue(caNextPageNotExists);	
	}
	/**
	 * Gets the reference for attribute caNextPageExists.
	 * @return the caNextPageExists attribute reference
	 */
	public ConditionReference getCaNextPageExistsReference() {
		return wsCaNextPageInd.getCondition(caNextPageExists);	
	}

	/**
	 * Getter for caNextPageExists attribute.
	 * @return caNextPageExists attribute
	 */
	public boolean isCaNextPageExists() {
		return getCaNextPageExistsReference().getValue();	
	}

	/**
	 * Setter for caNextPageExists attribute.
	 * @param caNextPageExists the new value of caNextPageExists
	 */
	public void setCaNextPageExists(boolean caNextPageExists) {
		getCaNextPageExistsReference().setValue(caNextPageExists);	
	}
	/**
	 * Gets the reference for attribute wsCaDeleteFlag.
	 * @return the wsCaDeleteFlag attribute reference
	 */
	public ElementaryRangeReference getWsCaDeleteFlagReference() {
		return wsCaDeleteFlag.getReference();
	}

	/**
	 * Getter for wsCaDeleteFlag attribute.
	 * @return wsCaDeleteFlag attribute
	 */
	public String getWsCaDeleteFlag() {
		return wsCaDeleteFlag.getValue();
	}

	/**
	 * Setter for wsCaDeleteFlag attribute.
	 * @param wsCaDeleteFlag the new value of wsCaDeleteFlag
	 */
	public void setWsCaDeleteFlag(String wsCaDeleteFlag) {
		this.wsCaDeleteFlag.setValue(wsCaDeleteFlag);
	}
	/**
	 * Gets the reference for attribute caDeleteNotRequested.
	 * @return the caDeleteNotRequested attribute reference
	 */
	public ConditionReference getCaDeleteNotRequestedReference() {
		return wsCaDeleteFlag.getCondition(caDeleteNotRequested);	
	}

	/**
	 * Getter for caDeleteNotRequested attribute.
	 * @return caDeleteNotRequested attribute
	 */
	public boolean isCaDeleteNotRequested() {
		return getCaDeleteNotRequestedReference().getValue();	
	}

	/**
	 * Setter for caDeleteNotRequested attribute.
	 * @param caDeleteNotRequested the new value of caDeleteNotRequested
	 */
	public void setCaDeleteNotRequested(boolean caDeleteNotRequested) {
		getCaDeleteNotRequestedReference().setValue(caDeleteNotRequested);	
	}
	/**
	 * Gets the reference for attribute caDeleteRequested.
	 * @return the caDeleteRequested attribute reference
	 */
	public ConditionReference getCaDeleteRequestedReference() {
		return wsCaDeleteFlag.getCondition(caDeleteRequested);	
	}

	/**
	 * Getter for caDeleteRequested attribute.
	 * @return caDeleteRequested attribute
	 */
	public boolean isCaDeleteRequested() {
		return getCaDeleteRequestedReference().getValue();	
	}

	/**
	 * Setter for caDeleteRequested attribute.
	 * @param caDeleteRequested the new value of caDeleteRequested
	 */
	public void setCaDeleteRequested(boolean caDeleteRequested) {
		getCaDeleteRequestedReference().setValue(caDeleteRequested);	
	}
	/**
	 * Gets the reference for attribute caDeleteSucceeded.
	 * @return the caDeleteSucceeded attribute reference
	 */
	public ConditionReference getCaDeleteSucceededReference() {
		return wsCaDeleteFlag.getCondition(caDeleteSucceeded);	
	}

	/**
	 * Getter for caDeleteSucceeded attribute.
	 * @return caDeleteSucceeded attribute
	 */
	public boolean isCaDeleteSucceeded() {
		return getCaDeleteSucceededReference().getValue();	
	}

	/**
	 * Setter for caDeleteSucceeded attribute.
	 * @param caDeleteSucceeded the new value of caDeleteSucceeded
	 */
	public void setCaDeleteSucceeded(boolean caDeleteSucceeded) {
		getCaDeleteSucceededReference().setValue(caDeleteSucceeded);	
	}
	/**
	 * Gets the reference for attribute wsCaUpdateFlag.
	 * @return the wsCaUpdateFlag attribute reference
	 */
	public ElementaryRangeReference getWsCaUpdateFlagReference() {
		return wsCaUpdateFlag.getReference();
	}

	/**
	 * Getter for wsCaUpdateFlag attribute.
	 * @return wsCaUpdateFlag attribute
	 */
	public String getWsCaUpdateFlag() {
		return wsCaUpdateFlag.getValue();
	}

	/**
	 * Setter for wsCaUpdateFlag attribute.
	 * @param wsCaUpdateFlag the new value of wsCaUpdateFlag
	 */
	public void setWsCaUpdateFlag(String wsCaUpdateFlag) {
		this.wsCaUpdateFlag.setValue(wsCaUpdateFlag);
	}
	/**
	 * Gets the reference for attribute caUpdateNotRequested.
	 * @return the caUpdateNotRequested attribute reference
	 */
	public ConditionReference getCaUpdateNotRequestedReference() {
		return wsCaUpdateFlag.getCondition(caUpdateNotRequested);	
	}

	/**
	 * Getter for caUpdateNotRequested attribute.
	 * @return caUpdateNotRequested attribute
	 */
	public boolean isCaUpdateNotRequested() {
		return getCaUpdateNotRequestedReference().getValue();	
	}

	/**
	 * Setter for caUpdateNotRequested attribute.
	 * @param caUpdateNotRequested the new value of caUpdateNotRequested
	 */
	public void setCaUpdateNotRequested(boolean caUpdateNotRequested) {
		getCaUpdateNotRequestedReference().setValue(caUpdateNotRequested);	
	}
	/**
	 * Gets the reference for attribute caUpdateRequested.
	 * @return the caUpdateRequested attribute reference
	 */
	public ConditionReference getCaUpdateRequestedReference() {
		return wsCaUpdateFlag.getCondition(caUpdateRequested);	
	}

	/**
	 * Getter for caUpdateRequested attribute.
	 * @return caUpdateRequested attribute
	 */
	public boolean isCaUpdateRequested() {
		return getCaUpdateRequestedReference().getValue();	
	}

	/**
	 * Setter for caUpdateRequested attribute.
	 * @param caUpdateRequested the new value of caUpdateRequested
	 */
	public void setCaUpdateRequested(boolean caUpdateRequested) {
		getCaUpdateRequestedReference().setValue(caUpdateRequested);	
	}
	/**
	 * Gets the reference for attribute caUpdateSucceeded.
	 * @return the caUpdateSucceeded attribute reference
	 */
	public ConditionReference getCaUpdateSucceededReference() {
		return wsCaUpdateFlag.getCondition(caUpdateSucceeded);	
	}

	/**
	 * Getter for caUpdateSucceeded attribute.
	 * @return caUpdateSucceeded attribute
	 */
	public boolean isCaUpdateSucceeded() {
		return getCaUpdateSucceededReference().getValue();	
	}

	/**
	 * Setter for caUpdateSucceeded attribute.
	 * @param caUpdateSucceeded the new value of caUpdateSucceeded
	 */
	public void setCaUpdateSucceeded(boolean caUpdateSucceeded) {
		getCaUpdateSucceededReference().setValue(caUpdateSucceeded);	
	}
}
