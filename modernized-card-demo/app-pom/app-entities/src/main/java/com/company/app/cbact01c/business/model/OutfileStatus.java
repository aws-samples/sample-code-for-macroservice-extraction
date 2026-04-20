package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity OutfileStatus.
 * 
 * <p>About 'outfileStat1' field, <br>
 * </p>
 * 
 * <p>About 'outfileStat2' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class OutfileStatus extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary outfileStat1 = new Elementary(root,new AlphanumericType(1));
	private final Elementary outfileStat2 = new Elementary(root,new AlphanumericType(1));
	
	/**
	 * Instantiate a new OutfileStatus with a default record.
	 * @param configuration the configuration
	 */
	public OutfileStatus(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new OutfileStatus bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public OutfileStatus(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute outfileStat1.
	 * @return the outfileStat1 attribute reference
	 */
	public ElementaryRangeReference getOutfileStat1Reference() {
		return outfileStat1.getReference();
	}

	/**
	 * Getter for outfileStat1 attribute.
	 * @return outfileStat1 attribute
	 */
	public String getOutfileStat1() {
		return outfileStat1.getValue();
	}

	/**
	 * Setter for outfileStat1 attribute.
	 * @param outfileStat1 the new value of outfileStat1
	 */
	public void setOutfileStat1(String outfileStat1) {
		this.outfileStat1.setValue(outfileStat1);
	}
	/**
	 * Gets the reference for attribute outfileStat2.
	 * @return the outfileStat2 attribute reference
	 */
	public ElementaryRangeReference getOutfileStat2Reference() {
		return outfileStat2.getReference();
	}

	/**
	 * Getter for outfileStat2 attribute.
	 * @return outfileStat2 attribute
	 */
	public String getOutfileStat2() {
		return outfileStat2.getValue();
	}

	/**
	 * Setter for outfileStat2 attribute.
	 * @param outfileStat2 the new value of outfileStat2
	 */
	public void setOutfileStat2(String outfileStat2) {
		this.outfileStat2.setValue(outfileStat2);
	}
}
