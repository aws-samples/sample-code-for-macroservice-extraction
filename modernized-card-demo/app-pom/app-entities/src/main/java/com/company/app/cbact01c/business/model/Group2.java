package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity Group2.
 * 
 * <p>About 'wsAcctReissueDate' field, <br>uml entity: com.company.app.cbact01c.business.model.WsAcctReissueDate
 * <br></p>
 * 
 * <p>About 'wsReissueDate' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Group2 extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Union union = new Union(root);
	private final Group wsAcctReissueDate = new Group(union);
	private final Elementary wsAcctReissueYyyy = new Elementary(wsAcctReissueDate,new AlphanumericType(4));
	private final Elementary wsFiller1 = new Elementary(wsAcctReissueDate,new AlphanumericType(1));
	private final Elementary wsAcctReissueMm = new Elementary(wsAcctReissueDate,new AlphanumericType(2));
	private final Elementary wsFiller2 = new Elementary(wsAcctReissueDate,new AlphanumericType(1));
	private final Elementary wsAcctReissueDd = new Elementary(wsAcctReissueDate,new AlphanumericType(2));
	private final Elementary wsReissueDate = new Elementary(union,new AlphanumericType(10));
	
	/**
	 * Instantiate a new Group2 with a default record.
	 * @param configuration the configuration
	 */
	public Group2(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Group2 bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Group2(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute wsAcctReissueDate.
	 * @return the wsAcctReissueDate attribute reference
	 */
	public RangeReference getWsAcctReissueDateReference() {
		return wsAcctReissueDate.getReference();
	}	
				
	/**
	 * Setter for wsAcctReissueDate .
	 */
   	public void setWsAcctReissueDate(RangeReference reference) {
       	wsAcctReissueDate.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsAcctReissueYyyy.
	 * @return the wsAcctReissueYyyy attribute reference
	 */
	public ElementaryRangeReference getWsAcctReissueYyyyReference() {
		return wsAcctReissueYyyy.getReference();
	}

	/**
	 * Getter for wsAcctReissueYyyy attribute.
	 * @return wsAcctReissueYyyy attribute
	 */
	public String getWsAcctReissueYyyy() {
		return wsAcctReissueYyyy.getValue();
	}

	/**
	 * Setter for wsAcctReissueYyyy attribute.
	 * @param wsAcctReissueYyyy the new value of wsAcctReissueYyyy
	 */
	public void setWsAcctReissueYyyy(String wsAcctReissueYyyy) {
		this.wsAcctReissueYyyy.setValue(wsAcctReissueYyyy);
	}
	/**
	 * Gets the reference for attribute wsFiller1.
	 * @return the wsFiller1 attribute reference
	 */
	public ElementaryRangeReference getWsFiller1Reference() {
		return wsFiller1.getReference();
	}

	/**
	 * Getter for wsFiller1 attribute.
	 * @return wsFiller1 attribute
	 */
	public String getWsFiller1() {
		return wsFiller1.getValue();
	}

	/**
	 * Setter for wsFiller1 attribute.
	 * @param wsFiller1 the new value of wsFiller1
	 */
	public void setWsFiller1(String wsFiller1) {
		this.wsFiller1.setValue(wsFiller1);
	}
	/**
	 * Gets the reference for attribute wsAcctReissueMm.
	 * @return the wsAcctReissueMm attribute reference
	 */
	public ElementaryRangeReference getWsAcctReissueMmReference() {
		return wsAcctReissueMm.getReference();
	}

	/**
	 * Getter for wsAcctReissueMm attribute.
	 * @return wsAcctReissueMm attribute
	 */
	public String getWsAcctReissueMm() {
		return wsAcctReissueMm.getValue();
	}

	/**
	 * Setter for wsAcctReissueMm attribute.
	 * @param wsAcctReissueMm the new value of wsAcctReissueMm
	 */
	public void setWsAcctReissueMm(String wsAcctReissueMm) {
		this.wsAcctReissueMm.setValue(wsAcctReissueMm);
	}
	/**
	 * Gets the reference for attribute wsFiller2.
	 * @return the wsFiller2 attribute reference
	 */
	public ElementaryRangeReference getWsFiller2Reference() {
		return wsFiller2.getReference();
	}

	/**
	 * Getter for wsFiller2 attribute.
	 * @return wsFiller2 attribute
	 */
	public String getWsFiller2() {
		return wsFiller2.getValue();
	}

	/**
	 * Setter for wsFiller2 attribute.
	 * @param wsFiller2 the new value of wsFiller2
	 */
	public void setWsFiller2(String wsFiller2) {
		this.wsFiller2.setValue(wsFiller2);
	}
	/**
	 * Gets the reference for attribute wsAcctReissueDd.
	 * @return the wsAcctReissueDd attribute reference
	 */
	public ElementaryRangeReference getWsAcctReissueDdReference() {
		return wsAcctReissueDd.getReference();
	}

	/**
	 * Getter for wsAcctReissueDd attribute.
	 * @return wsAcctReissueDd attribute
	 */
	public String getWsAcctReissueDd() {
		return wsAcctReissueDd.getValue();
	}

	/**
	 * Setter for wsAcctReissueDd attribute.
	 * @param wsAcctReissueDd the new value of wsAcctReissueDd
	 */
	public void setWsAcctReissueDd(String wsAcctReissueDd) {
		this.wsAcctReissueDd.setValue(wsAcctReissueDd);
	}
	/**
	 * Gets the reference for attribute wsReissueDate.
	 * @return the wsReissueDate attribute reference
	 */
	public ElementaryRangeReference getWsReissueDateReference() {
		return wsReissueDate.getReference();
	}

	/**
	 * Getter for wsReissueDate attribute.
	 * @return wsReissueDate attribute
	 */
	public String getWsReissueDate() {
		return wsReissueDate.getValue();
	}

	/**
	 * Setter for wsReissueDate attribute.
	 * @param wsReissueDate the new value of wsReissueDate
	 */
	public void setWsReissueDate(String wsReissueDate) {
		this.wsReissueDate.setValue(wsReissueDate);
	}
}
