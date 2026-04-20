package com.company.app.cbpaup0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity PgmPcbMask.
 * 
 * <p>About 'pgmPcbMask' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class PgmPcbMask extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary pgmPcbMask = new Elementary(root,new AlphanumericType(1));
	
	/**
	 * Instantiate a new PgmPcbMask with a default record.
	 * @param configuration the configuration
	 */
	public PgmPcbMask(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new PgmPcbMask bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public PgmPcbMask(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute pgmPcbMask.
	 * @return the pgmPcbMask attribute reference
	 */
	public ElementaryRangeReference getPgmPcbMaskReference() {
		return pgmPcbMask.getReference();
	}

	/**
	 * Getter for pgmPcbMask attribute.
	 * @return pgmPcbMask attribute
	 */
	public String getPgmPcbMask() {
		return pgmPcbMask.getValue();
	}

	/**
	 * Setter for pgmPcbMask attribute.
	 * @param pgmPcbMask the new value of pgmPcbMask
	 */
	public void setPgmPcbMask(String pgmPcbMask) {
		this.pgmPcbMask.setValue(pgmPcbMask);
	}
}
