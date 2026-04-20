package com.company.app.cbstm03a.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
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
/**
 * Data simplifier entity TiotEntry.
 * 
 * <p>About 'tiotSeg' field, <br>uml entity: com.company.app.cbstm03a.business.model.TiotSeg
 * <br></p>
 * 
 * <p>About 'endOfTiot' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class TiotEntry extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Group tiotSeg = new Group(root);
	private final Elementary tioLen = new Elementary(tiotSeg,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(tiotSeg,new AlphanumericType(3));
	private final Elementary tiocddnm = new Elementary(tiotSeg,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(tiotSeg,new AlphanumericType(5));
	private final Elementary ucbAddr = new Elementary(tiotSeg,new AlphanumericType(3));
	private final ConditionName nullUcb=new ConditionName(ucbAddr,Record.LOW_VALUES);
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(root,new AlphanumericType(4));
	private final ConditionName endOfTiot=new ConditionName(filler2,Record.LOW_VALUES);
	
	/**
	 * Instantiate a new TiotEntry with a default record.
	 * @param configuration the configuration
	 */
	public TiotEntry(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new TiotEntry bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public TiotEntry(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute tiotSeg.
	 * @return the tiotSeg attribute reference
	 */
	public RangeReference getTiotSegReference() {
		return tiotSeg.getReference();
	}	
				
	/**
	 * Setter for tiotSeg .
	 */
   	public void setTiotSeg(RangeReference reference) {
       	tiotSeg.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute tioLen.
	 * @return the tioLen attribute reference
	 */
	public ElementaryRangeReference getTioLenReference() {
		return tioLen.getReference();
	}

	/**
	 * Getter for tioLen attribute.
	 * @return tioLen attribute
	 */
	public String getTioLen() {
		return tioLen.getValue();
	}

	/**
	 * Setter for tioLen attribute.
	 * @param tioLen the new value of tioLen
	 */
	public void setTioLen(String tioLen) {
		this.tioLen.setValue(tioLen);
	}
	/**
	 * Gets the reference for attribute tiocddnm.
	 * @return the tiocddnm attribute reference
	 */
	public ElementaryRangeReference getTiocddnmReference() {
		return tiocddnm.getReference();
	}

	/**
	 * Getter for tiocddnm attribute.
	 * @return tiocddnm attribute
	 */
	public String getTiocddnm() {
		return tiocddnm.getValue();
	}

	/**
	 * Setter for tiocddnm attribute.
	 * @param tiocddnm the new value of tiocddnm
	 */
	public void setTiocddnm(String tiocddnm) {
		this.tiocddnm.setValue(tiocddnm);
	}
	/**
	 * Gets the reference for attribute ucbAddr.
	 * @return the ucbAddr attribute reference
	 */
	public ElementaryRangeReference getUcbAddrReference() {
		return ucbAddr.getReference();
	}

	/**
	 * Getter for ucbAddr attribute.
	 * @return ucbAddr attribute
	 */
	public String getUcbAddr() {
		return ucbAddr.getValue();
	}

	/**
	 * Setter for ucbAddr attribute.
	 * @param ucbAddr the new value of ucbAddr
	 */
	public void setUcbAddr(String ucbAddr) {
		this.ucbAddr.setValue(ucbAddr);
	}
	/**
	 * Gets the reference for attribute nullUcb.
	 * @return the nullUcb attribute reference
	 */
	public ConditionReference getNullUcbReference() {
		return ucbAddr.getCondition(nullUcb);	
	}

	/**
	 * Getter for nullUcb attribute.
	 * @return nullUcb attribute
	 */
	public boolean isNullUcb() {
		return getNullUcbReference().getValue();	
	}

	/**
	 * Setter for nullUcb attribute.
	 * @param nullUcb the new value of nullUcb
	 */
	public void setNullUcb(boolean nullUcb) {
		getNullUcbReference().setValue(nullUcb);	
	}
	/**
	 * Gets the reference for attribute endOfTiot.
	 * @return the endOfTiot attribute reference
	 */
	public ConditionReference getEndOfTiotReference() {
		return filler2.getCondition(endOfTiot);	
	}

	/**
	 * Getter for endOfTiot attribute.
	 * @return endOfTiot attribute
	 */
	public boolean isEndOfTiot() {
		return getEndOfTiotReference().getValue();	
	}

	/**
	 * Setter for endOfTiot attribute.
	 * @param endOfTiot the new value of endOfTiot
	 */
	public void setEndOfTiot(boolean endOfTiot) {
		getEndOfTiotReference().setValue(endOfTiot);	
	}
}
