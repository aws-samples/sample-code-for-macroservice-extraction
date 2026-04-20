package com.company.app.cbstm03a.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PointerType;
/**
 * Data simplifier entity PsaBlock.
 * 
 * <p>About 'tcbPoint' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class PsaBlock extends RecordEntity {

	private final Group root = new Group(getData()); 
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(536));
	private final Elementary tcbPoint = new Elementary(root,new PointerType(getConfiguration()));
	
	/**
	 * Instantiate a new PsaBlock with a default record.
	 * @param configuration the configuration
	 */
	public PsaBlock(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new PsaBlock bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public PsaBlock(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute tcbPoint.
	 * @return the tcbPoint attribute reference
	 */
	public ElementaryRangeReference getTcbPointReference() {
		return tcbPoint.getReference();
	}

	/**
	 * Getter for tcbPoint attribute.
	 * @return tcbPoint attribute
	 */
	public Integer getTcbPoint() {
		return tcbPoint.getValue();
	}

	/**
	 * Setter for tcbPoint attribute.
	 * @param tcbPoint the new value of tcbPoint
	 */
	public void setTcbPoint(Integer tcbPoint) {
		this.tcbPoint.setValue(tcbPoint);
	}
}
