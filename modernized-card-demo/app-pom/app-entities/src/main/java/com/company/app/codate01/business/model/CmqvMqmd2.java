package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqmd2.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqmd2Length1' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQMD2 Structure<br>
 *  ****************************************************************<br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqmd2Length2' field, <br>
 * </p>
 * 
 * <p>About 'mqmd2CurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqmd2 extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQMD2 Structure
	 * ****************************************************************
	 * * Structure Length
	 */
	private final Elementary mqmd2Length1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("324"));
	private final Elementary mqmd2Length2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("364"));
	private final Elementary mqmd2CurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("364"));
	
	/**
	 * Instantiate a new CmqvMqmd2 with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqmd2(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqmd2 bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqmd2(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqmd2Length1.
	 * @return the mqmd2Length1 attribute reference
	 */
	public ElementaryRangeReference getMqmd2Length1Reference() {
		return mqmd2Length1.getReference();
	}

	/**
	 * Getter for mqmd2Length1 attribute.
	 * @return mqmd2Length1 attribute
	 */
	public int getMqmd2Length1() {
		return mqmd2Length1.getValue();
	}

	/**
	 * Setter for mqmd2Length1 attribute.
	 * @param mqmd2Length1 the new value of mqmd2Length1
	 */
	public void setMqmd2Length1(int mqmd2Length1) {
		this.mqmd2Length1.setValue(mqmd2Length1);
	}
	/**
	 * Gets the reference for attribute mqmd2Length2.
	 * @return the mqmd2Length2 attribute reference
	 */
	public ElementaryRangeReference getMqmd2Length2Reference() {
		return mqmd2Length2.getReference();
	}

	/**
	 * Getter for mqmd2Length2 attribute.
	 * @return mqmd2Length2 attribute
	 */
	public int getMqmd2Length2() {
		return mqmd2Length2.getValue();
	}

	/**
	 * Setter for mqmd2Length2 attribute.
	 * @param mqmd2Length2 the new value of mqmd2Length2
	 */
	public void setMqmd2Length2(int mqmd2Length2) {
		this.mqmd2Length2.setValue(mqmd2Length2);
	}
	/**
	 * Gets the reference for attribute mqmd2CurrentLength.
	 * @return the mqmd2CurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqmd2CurrentLengthReference() {
		return mqmd2CurrentLength.getReference();
	}

	/**
	 * Getter for mqmd2CurrentLength attribute.
	 * @return mqmd2CurrentLength attribute
	 */
	public int getMqmd2CurrentLength() {
		return mqmd2CurrentLength.getValue();
	}

	/**
	 * Setter for mqmd2CurrentLength attribute.
	 * @param mqmd2CurrentLength the new value of mqmd2CurrentLength
	 */
	public void setMqmd2CurrentLength(int mqmd2CurrentLength) {
		this.mqmd2CurrentLength.setValue(mqmd2CurrentLength);
	}
}
