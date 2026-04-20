package com.company.app.cbstm03a.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity AlignPsa.
 * 
 * <p>About 'alignPsa' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class AlignPsa extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary alignPsa = new Elementary(root,new BinaryType(16, 0, "STD", false));
	
	/**
	 * Instantiate a new AlignPsa with a default record.
	 * @param configuration the configuration
	 */
	public AlignPsa(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new AlignPsa bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public AlignPsa(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute alignPsa.
	 * @return the alignPsa attribute reference
	 */
	public ElementaryRangeReference getAlignPsaReference() {
		return alignPsa.getReference();
	}

	/**
	 * Getter for alignPsa attribute.
	 * @return alignPsa attribute
	 */
	public long getAlignPsa() {
		return alignPsa.getValue();
	}

	/**
	 * Setter for alignPsa attribute.
	 * @param alignPsa the new value of alignPsa
	 */
	public void setAlignPsa(long alignPsa) {
		this.alignPsa.setValue(alignPsa);
	}
}
