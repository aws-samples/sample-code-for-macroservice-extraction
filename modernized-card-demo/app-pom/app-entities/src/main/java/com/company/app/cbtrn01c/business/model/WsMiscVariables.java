package com.company.app.cbtrn01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsMiscVariables.
 * 
 * <p>About 'wsXrefReadStatus' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctReadStatus' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsMiscVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsXrefReadStatus = new Elementary(root,new ZonedType(4, 0, false));
	private final Elementary wsAcctReadStatus = new Elementary(root,new ZonedType(4, 0, false));
	
	/**
	 * Instantiate a new WsMiscVariables with a default record.
	 * @param configuration the configuration
	 */
	public WsMiscVariables(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsMiscVariables bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsMiscVariables(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsXrefReadStatus.
	 * @return the wsXrefReadStatus attribute reference
	 */
	public ElementaryRangeReference getWsXrefReadStatusReference() {
		return wsXrefReadStatus.getReference();
	}

	/**
	 * Getter for wsXrefReadStatus attribute.
	 * @return wsXrefReadStatus attribute
	 */
	public int getWsXrefReadStatus() {
		return wsXrefReadStatus.getValue();
	}

	/**
	 * Setter for wsXrefReadStatus attribute.
	 * @param wsXrefReadStatus the new value of wsXrefReadStatus
	 */
	public void setWsXrefReadStatus(int wsXrefReadStatus) {
		this.wsXrefReadStatus.setValue(wsXrefReadStatus);
	}
	/**
	 * Gets the reference for attribute wsAcctReadStatus.
	 * @return the wsAcctReadStatus attribute reference
	 */
	public ElementaryRangeReference getWsAcctReadStatusReference() {
		return wsAcctReadStatus.getReference();
	}

	/**
	 * Getter for wsAcctReadStatus attribute.
	 * @return wsAcctReadStatus attribute
	 */
	public int getWsAcctReadStatus() {
		return wsAcctReadStatus.getValue();
	}

	/**
	 * Setter for wsAcctReadStatus attribute.
	 * @param wsAcctReadStatus the new value of wsAcctReadStatus
	 */
	public void setWsAcctReadStatus(int wsAcctReadStatus) {
		this.wsAcctReadStatus.setValue(wsAcctReadStatus);
	}
}
