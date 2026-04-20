package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqmd1.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqmd1Length1' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQMD1 Structure<br>
 *  ****************************************************************<br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqmd1CurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqmd1 extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQMD1 Structure
	 * ****************************************************************
	 * * Structure Length
	 */
	private final Elementary mqmd1Length1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("324"));
	private final Elementary mqmd1CurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("324"));
	
	/**
	 * Instantiate a new CmqvMqmd1 with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqmd1(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqmd1 bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqmd1(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqmd1Length1.
	 * @return the mqmd1Length1 attribute reference
	 */
	public ElementaryRangeReference getMqmd1Length1Reference() {
		return mqmd1Length1.getReference();
	}

	/**
	 * Getter for mqmd1Length1 attribute.
	 * @return mqmd1Length1 attribute
	 */
	public int getMqmd1Length1() {
		return mqmd1Length1.getValue();
	}

	/**
	 * Setter for mqmd1Length1 attribute.
	 * @param mqmd1Length1 the new value of mqmd1Length1
	 */
	public void setMqmd1Length1(int mqmd1Length1) {
		this.mqmd1Length1.setValue(mqmd1Length1);
	}
	/**
	 * Gets the reference for attribute mqmd1CurrentLength.
	 * @return the mqmd1CurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqmd1CurrentLengthReference() {
		return mqmd1CurrentLength.getReference();
	}

	/**
	 * Getter for mqmd1CurrentLength attribute.
	 * @return mqmd1CurrentLength attribute
	 */
	public int getMqmd1CurrentLength() {
		return mqmd1CurrentLength.getValue();
	}

	/**
	 * Setter for mqmd1CurrentLength attribute.
	 * @param mqmd1CurrentLength the new value of mqmd1CurrentLength
	 */
	public void setMqmd1CurrentLength(int mqmd1CurrentLength) {
		this.mqmd1CurrentLength.setValue(mqmd1CurrentLength);
	}
}
