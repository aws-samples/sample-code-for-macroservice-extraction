package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqvs.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqvsNullTerminated' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCHARV Structure<br>
 *  ****************************************************************<br>
 *  * Variable String Length<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqvs extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCHARV Structure
	 * ****************************************************************
	 * * Variable String Length
	 */
	private final Elementary mqvsNullTerminated = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * Instantiate a new CmqvMqvs with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqvs(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqvs bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqvs(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqvsNullTerminated.
	 * @return the mqvsNullTerminated attribute reference
	 */
	public ElementaryRangeReference getMqvsNullTerminatedReference() {
		return mqvsNullTerminated.getReference();
	}

	/**
	 * Getter for mqvsNullTerminated attribute.
	 * @return mqvsNullTerminated attribute
	 */
	public int getMqvsNullTerminated() {
		return mqvsNullTerminated.getValue();
	}

	/**
	 * Setter for mqvsNullTerminated attribute.
	 * @param mqvsNullTerminated the new value of mqvsNullTerminated
	 */
	public void setMqvsNullTerminated(int mqvsNullTerminated) {
		this.mqvsNullTerminated.setValue(mqvsNullTerminated);
	}
}
