package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.FixedArray;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file ArryFile.
 * 
 * <p>About 'arrArrayRec' field, <br>uml entity: com.company.app.cbact01c.business.model.ArrArrayRec
 * <br></p>
 * 
 */
@Component("com.company.app.cbact01c.business.model.ArryFile")
@Lazy
@Scope("prototype")
public class ArryFile extends RecordEntity {

	private final Group root = new Group(getData());
	private final Group arrArrayRec = new Group(root);
	private final Elementary arrAcctId = new Elementary(arrArrayRec,new ZonedType(11, 0, false));
	private final Group arrAcctBal = new Group(arrArrayRec,new FixedArray(5));
	private final Elementary arrAcctCurrBal = new Elementary(arrAcctBal,new ZonedType(10, 2, false, false, true));
	private final Elementary arrAcctCurrCycDebit = new Elementary(arrAcctBal,new PackedType(10, 2, false, false, true));
	private final Elementary arrFiller = new Elementary(arrArrayRec,new AlphanumericType(4));
	 
	/**
	 * Instantiate a new ArryFile.
	 * @param configuration the configuration
	 */
	public ArryFile(@Qualifier("Cbact01cContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
	
	/**
	 * Gets the reference for attribute arrArrayRec.
	 * @return the arrArrayRec attribute reference
	 */
	public RangeReference getArrArrayRecReference() {
		return arrArrayRec.getReference();
	}	
				
	/**
	 * Setter for arrArrayRec .
	 */
   	public void setArrArrayRec(RangeReference reference) {
       	arrArrayRec.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute arrAcctId.
	 * @return the arrAcctId attribute reference
	 */
	public ElementaryRangeReference getArrAcctIdReference() {
		return arrAcctId.getReference();
	}

	/**
	 * Getter for arrAcctId attribute.
	 * @return arrAcctId attribute
	 */
	public long getArrAcctId() {
		return arrAcctId.getValue();
	}

	/**
	 * Setter for arrAcctId attribute.
	 * @param arrAcctId the new value of arrAcctId
	 */
	public void setArrAcctId(long arrAcctId) {
		this.arrAcctId.setValue(arrAcctId);
	}
	/**
	 * Indexed getter for group arrAcctBal attribute.
	 * @param indexes the indexes
	 * @return arrAcctBal attribute
	 */
	public RangeReference getItemFromArrAcctBalReference(Integer... indexes){
		return arrAcctBal.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group arrAcctBal attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromArrAcctBal( RangeReference rangeReference, Integer... indexes){
		arrAcctBal.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group arrAcctBal attribute.
	 * @return  the collection size for attribute arrAcctBal
	 */
	public int getArrAcctBalSize(){	
		return arrAcctBal.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute arrAcctBal.
	 * @return the arrAcctBal attribute reference
	 */
	public RangeReference getArrAcctBalReference() {
		return arrAcctBal.getReference();
	}			
	
	/**
	 * Indexed getter for arrAcctCurrBal attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrBal attribute
	 */
	public ElementaryRangeReference getItemFromArrAcctCurrBalReference(Integer... indexes) {
		return arrAcctCurrBal.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for arrAcctCurrBal attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrBal attribute
	 */
	public BigDecimal getItemFromArrAcctCurrBal(Integer... indexes) {
		return arrAcctCurrBal.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for arrAcctCurrBal attribute.
	 * @param arrAcctCurrBal the new value of arrAcctCurrBal for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromArrAcctCurrBal(BigDecimal arrAcctCurrBal,Integer... indexes) {
		this.arrAcctCurrBal.setIndexedValue(arrAcctCurrBal,indexes);
	}
	
	/**
	 * Collection size getter for arrAcctCurrBal attribute.
	 * @return  the collection size for attributearrAcctCurrBal
	 */
	public int getArrAcctCurrBalSize(){
		return arrAcctCurrBal.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for arrAcctCurrBal attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrBal attribute
	 */
	public ElementaryRangeReference getArrAcctCurrBalReference() {
		return arrAcctCurrBal.getReference();
	}
	
	/**
	 * Indexed getter for arrAcctCurrBal attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrBal attribute
	 */
	public BigDecimal getArrAcctCurrBal() {
		return arrAcctCurrBal.getValue();
	}
	
	/**
	 * Indexed setter for arrAcctCurrBal attribute.
	 * @param arrAcctCurrBal the new value of arrAcctCurrBal for given indexes
	 * @param indexes the indexes
	 */
	public void setArrAcctCurrBal(BigDecimal arrAcctCurrBal) {
		this.arrAcctCurrBal.setValue(arrAcctCurrBal);
	}
	
	/**
	 * Indexed getter for arrAcctCurrCycDebit attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrCycDebit attribute
	 */
	public ElementaryRangeReference getItemFromArrAcctCurrCycDebitReference(Integer... indexes) {
		return arrAcctCurrCycDebit.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for arrAcctCurrCycDebit attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrCycDebit attribute
	 */
	public BigDecimal getItemFromArrAcctCurrCycDebit(Integer... indexes) {
		return arrAcctCurrCycDebit.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for arrAcctCurrCycDebit attribute.
	 * @param arrAcctCurrCycDebit the new value of arrAcctCurrCycDebit for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromArrAcctCurrCycDebit(BigDecimal arrAcctCurrCycDebit,Integer... indexes) {
		this.arrAcctCurrCycDebit.setIndexedValue(arrAcctCurrCycDebit,indexes);
	}
	
	/**
	 * Collection size getter for arrAcctCurrCycDebit attribute.
	 * @return  the collection size for attributearrAcctCurrCycDebit
	 */
	public int getArrAcctCurrCycDebitSize(){
		return arrAcctCurrCycDebit.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for arrAcctCurrCycDebit attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrCycDebit attribute
	 */
	public ElementaryRangeReference getArrAcctCurrCycDebitReference() {
		return arrAcctCurrCycDebit.getReference();
	}
	
	/**
	 * Indexed getter for arrAcctCurrCycDebit attribute.
	 * @param indexes the indexes
	 * @return arrAcctCurrCycDebit attribute
	 */
	public BigDecimal getArrAcctCurrCycDebit() {
		return arrAcctCurrCycDebit.getValue();
	}
	
	/**
	 * Indexed setter for arrAcctCurrCycDebit attribute.
	 * @param arrAcctCurrCycDebit the new value of arrAcctCurrCycDebit for given indexes
	 * @param indexes the indexes
	 */
	public void setArrAcctCurrCycDebit(BigDecimal arrAcctCurrCycDebit) {
		this.arrAcctCurrCycDebit.setValue(arrAcctCurrCycDebit);
	}
	
	/**
	 * Gets the reference for attribute arrFiller.
	 * @return the arrFiller attribute reference
	 */
	public ElementaryRangeReference getArrFillerReference() {
		return arrFiller.getReference();
	}

	/**
	 * Getter for arrFiller attribute.
	 * @return arrFiller attribute
	 */
	public String getArrFiller() {
		return arrFiller.getValue();
	}

	/**
	 * Setter for arrFiller attribute.
	 * @param arrFiller the new value of arrFiller
	 */
	public void setArrFiller(String arrFiller) {
		this.arrFiller.setValue(arrFiller);
	}
}
