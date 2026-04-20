package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity ArryfileStatus.
 * 
 * <p>About 'arryfileStat1' field, <br>
 * </p>
 * 
 * <p>About 'arryfileStat2' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class ArryfileStatus extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary arryfileStat1 = new Elementary(root,new AlphanumericType(1));
	private final Elementary arryfileStat2 = new Elementary(root,new AlphanumericType(1));
	
	/**
	 * Instantiate a new ArryfileStatus with a default record.
	 * @param configuration the configuration
	 */
	public ArryfileStatus(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new ArryfileStatus bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public ArryfileStatus(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute arryfileStat1.
	 * @return the arryfileStat1 attribute reference
	 */
	public ElementaryRangeReference getArryfileStat1Reference() {
		return arryfileStat1.getReference();
	}

	/**
	 * Getter for arryfileStat1 attribute.
	 * @return arryfileStat1 attribute
	 */
	public String getArryfileStat1() {
		return arryfileStat1.getValue();
	}

	/**
	 * Setter for arryfileStat1 attribute.
	 * @param arryfileStat1 the new value of arryfileStat1
	 */
	public void setArryfileStat1(String arryfileStat1) {
		this.arryfileStat1.setValue(arryfileStat1);
	}
	/**
	 * Gets the reference for attribute arryfileStat2.
	 * @return the arryfileStat2 attribute reference
	 */
	public ElementaryRangeReference getArryfileStat2Reference() {
		return arryfileStat2.getReference();
	}

	/**
	 * Getter for arryfileStat2 attribute.
	 * @return arryfileStat2 attribute
	 */
	public String getArryfileStat2() {
		return arryfileStat2.getValue();
	}

	/**
	 * Setter for arryfileStat2 attribute.
	 * @param arryfileStat2 the new value of arryfileStat2
	 */
	public void setArryfileStat2(String arryfileStat2) {
		this.arryfileStat2.setValue(arryfileStat2);
	}
}
