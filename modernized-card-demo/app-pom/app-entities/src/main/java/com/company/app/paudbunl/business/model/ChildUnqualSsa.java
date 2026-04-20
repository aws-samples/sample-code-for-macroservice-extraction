package com.company.app.paudbunl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity ChildUnqualSsa.
 * @see RecordEntity
 */
public class ChildUnqualSsa extends RecordEntity {

	private final Group root = new Group(getData()); 
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(8),"PAUTDTL1");
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(root,new AlphanumericType(1)," ");
	
	/**
	 * Instantiate a new ChildUnqualSsa with a default record.
	 * @param configuration the configuration
	 */
	public ChildUnqualSsa(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new ChildUnqualSsa bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public ChildUnqualSsa(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

}
