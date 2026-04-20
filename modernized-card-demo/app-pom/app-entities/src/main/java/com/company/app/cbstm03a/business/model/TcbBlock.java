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
 * Data simplifier entity TcbBlock.
 * 
 * <p>About 'tiotPoint' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class TcbBlock extends RecordEntity {

	private final Group root = new Group(getData()); 
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(12));
	private final Elementary tiotPoint = new Elementary(root,new PointerType(getConfiguration()));
	
	/**
	 * Instantiate a new TcbBlock with a default record.
	 * @param configuration the configuration
	 */
	public TcbBlock(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new TcbBlock bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public TcbBlock(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute tiotPoint.
	 * @return the tiotPoint attribute reference
	 */
	public ElementaryRangeReference getTiotPointReference() {
		return tiotPoint.getReference();
	}

	/**
	 * Getter for tiotPoint attribute.
	 * @return tiotPoint attribute
	 */
	public Integer getTiotPoint() {
		return tiotPoint.getValue();
	}

	/**
	 * Setter for tiotPoint attribute.
	 * @param tiotPoint the new value of tiotPoint
	 */
	public void setTiotPoint(Integer tiotPoint) {
		this.tiotPoint.setValue(tiotPoint);
	}
}
