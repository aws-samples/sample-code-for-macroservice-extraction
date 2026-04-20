package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity VbrcRec1.
 * 
 * <p>About 'vb1AcctId' field, <br>
 * </p>
 * 
 * <p>About 'vb1AcctActiveStatus' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class VbrcRec1 extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary vb1AcctId = new Elementary(root,new ZonedType(11, 0, false));
	private final Elementary vb1AcctActiveStatus = new Elementary(root,new AlphanumericType(1));
	
	/**
	 * Instantiate a new VbrcRec1 with a default record.
	 * @param configuration the configuration
	 */
	public VbrcRec1(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new VbrcRec1 bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public VbrcRec1(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute vb1AcctId.
	 * @return the vb1AcctId attribute reference
	 */
	public ElementaryRangeReference getVb1AcctIdReference() {
		return vb1AcctId.getReference();
	}

	/**
	 * Getter for vb1AcctId attribute.
	 * @return vb1AcctId attribute
	 */
	public long getVb1AcctId() {
		return vb1AcctId.getValue();
	}

	/**
	 * Setter for vb1AcctId attribute.
	 * @param vb1AcctId the new value of vb1AcctId
	 */
	public void setVb1AcctId(long vb1AcctId) {
		this.vb1AcctId.setValue(vb1AcctId);
	}
	/**
	 * Gets the reference for attribute vb1AcctActiveStatus.
	 * @return the vb1AcctActiveStatus attribute reference
	 */
	public ElementaryRangeReference getVb1AcctActiveStatusReference() {
		return vb1AcctActiveStatus.getReference();
	}

	/**
	 * Getter for vb1AcctActiveStatus attribute.
	 * @return vb1AcctActiveStatus attribute
	 */
	public String getVb1AcctActiveStatus() {
		return vb1AcctActiveStatus.getValue();
	}

	/**
	 * Setter for vb1AcctActiveStatus attribute.
	 * @param vb1AcctActiveStatus the new value of vb1AcctActiveStatus
	 */
	public void setVb1AcctActiveStatus(String vb1AcctActiveStatus) {
		this.vb1AcctActiveStatus.setValue(vb1AcctActiveStatus);
	}
}
