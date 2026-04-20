package com.company.app.copaus1c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.FixedArray;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity WsTables.
 * 
 * <p>About 'wsDeclineReasonTable' field, <br>uml entity: com.company.app.copaus1c.business.model.WsDeclineReasonTable
 * <br></p>
 * 
 * <p>About 'wsDeclineReasonTab' field, <br>uml entity: com.company.app.copaus1c.business.model.wsDeclineReasonTab
 * <br></p>
 * 
 * @see RecordEntity
 */
public class WsTables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Union union = new Union(root);
	private final Group wsDeclineReasonTable = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"0000APPROVED");
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"3100INVALID CARD");
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"4100INSUFFICNT FUND");
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"4200CARD NOT ACTIVE");
	@SuppressWarnings("unused")
	private final Filler filler4 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"4300ACCOUNT CLOSED");
	@SuppressWarnings("unused")
	private final Filler filler5 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"4400EXCED DAILY LMT");
	@SuppressWarnings("unused")
	private final Filler filler6 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"5100CARD FRAUD");
	@SuppressWarnings("unused")
	private final Filler filler7 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"5200MERCHANT FRAUD");
	@SuppressWarnings("unused")
	private final Filler filler8 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"5300LOST CARD");
	@SuppressWarnings("unused")
	private final Filler filler9 = new Filler(wsDeclineReasonTable,new AlphanumericType(20),"9000UNKNOWN");
	private final Group wsDeclineReasonTab = new Group(union,new FixedArray(10));
	private final Elementary declCode = new Elementary(wsDeclineReasonTab,new AlphanumericType(4));
	private final Elementary declDesc = new Elementary(wsDeclineReasonTab,new AlphanumericType(16));
	
	/**
	 * Instantiate a new WsTables with a default record.
	 * @param configuration the configuration
	 */
	public WsTables(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsTables bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsTables(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute wsDeclineReasonTable.
	 * @return the wsDeclineReasonTable attribute reference
	 */
	public RangeReference getWsDeclineReasonTableReference() {
		return wsDeclineReasonTable.getReference();
	}	
				
	/**
	 * Setter for wsDeclineReasonTable .
	 */
   	public void setWsDeclineReasonTable(RangeReference reference) {
       	wsDeclineReasonTable.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Indexed getter for group wsDeclineReasonTab attribute.
	 * @param indexes the indexes
	 * @return wsDeclineReasonTab attribute
	 */
	public RangeReference getItemFromWsDeclineReasonTabReference(Integer... indexes){
		return wsDeclineReasonTab.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsDeclineReasonTab attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsDeclineReasonTab( RangeReference rangeReference, Integer... indexes){
		wsDeclineReasonTab.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsDeclineReasonTab attribute.
	 * @return  the collection size for attribute wsDeclineReasonTab
	 */
	public int getWsDeclineReasonTabSize(){	
		return wsDeclineReasonTab.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsDeclineReasonTab.
	 * @return the wsDeclineReasonTab attribute reference
	 */
	public RangeReference getWsDeclineReasonTabReference() {
		return wsDeclineReasonTab.getReference();
	}			
	
	/**
	 * Indexed getter for declCode attribute.
	 * @param indexes the indexes
	 * @return declCode attribute
	 */
	public ElementaryRangeReference getItemFromDeclCodeReference(Integer... indexes) {
		return declCode.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for declCode attribute.
	 * @param indexes the indexes
	 * @return declCode attribute
	 */
	public String getItemFromDeclCode(Integer... indexes) {
		return declCode.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for declCode attribute.
	 * @param declCode the new value of declCode for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromDeclCode(String declCode,Integer... indexes) {
		this.declCode.setIndexedValue(declCode,indexes);
	}
	
	/**
	 * Collection size getter for declCode attribute.
	 * @return  the collection size for attributedeclCode
	 */
	public int getDeclCodeSize(){
		return declCode.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for declCode attribute.
	 * @param indexes the indexes
	 * @return declCode attribute
	 */
	public ElementaryRangeReference getDeclCodeReference() {
		return declCode.getReference();
	}
	
	/**
	 * Indexed getter for declCode attribute.
	 * @param indexes the indexes
	 * @return declCode attribute
	 */
	public String getDeclCode() {
		return declCode.getValue();
	}
	
	/**
	 * Indexed setter for declCode attribute.
	 * @param declCode the new value of declCode for given indexes
	 * @param indexes the indexes
	 */
	public void setDeclCode(String declCode) {
		this.declCode.setValue(declCode);
	}
	
	/**
	 * Indexed getter for declDesc attribute.
	 * @param indexes the indexes
	 * @return declDesc attribute
	 */
	public ElementaryRangeReference getItemFromDeclDescReference(Integer... indexes) {
		return declDesc.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for declDesc attribute.
	 * @param indexes the indexes
	 * @return declDesc attribute
	 */
	public String getItemFromDeclDesc(Integer... indexes) {
		return declDesc.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for declDesc attribute.
	 * @param declDesc the new value of declDesc for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromDeclDesc(String declDesc,Integer... indexes) {
		this.declDesc.setIndexedValue(declDesc,indexes);
	}
	
	/**
	 * Collection size getter for declDesc attribute.
	 * @return  the collection size for attributedeclDesc
	 */
	public int getDeclDescSize(){
		return declDesc.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for declDesc attribute.
	 * @param indexes the indexes
	 * @return declDesc attribute
	 */
	public ElementaryRangeReference getDeclDescReference() {
		return declDesc.getReference();
	}
	
	/**
	 * Indexed getter for declDesc attribute.
	 * @param indexes the indexes
	 * @return declDesc attribute
	 */
	public String getDeclDesc() {
		return declDesc.getValue();
	}
	
	/**
	 * Indexed setter for declDesc attribute.
	 * @param declDesc the new value of declDesc for given indexes
	 * @param indexes the indexes
	 */
	public void setDeclDesc(String declDesc) {
		this.declDesc.setValue(declDesc);
	}
	
}
