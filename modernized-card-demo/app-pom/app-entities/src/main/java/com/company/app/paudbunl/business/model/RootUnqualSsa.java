package com.company.app.paudbunl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity RootUnqualSsa.
 * @see RecordEntity
 */
public class RootUnqualSsa extends RecordEntity {

	private final Group root = new Group(getData()); 
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(8),"PAUTSUM0");
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(root,new AlphanumericType(1)," ");
	
	/**
	 * Instantiate a new RootUnqualSsa with a default record.
	 * @param configuration the configuration
	 */
	public RootUnqualSsa(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new RootUnqualSsa bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public RootUnqualSsa(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

}
