package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity VbrcfileStatus.
 * 
 * <p>About 'vbrcfileStat1' field, <br>
 * </p>
 * 
 * <p>About 'vbrcfileStat2' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class VbrcfileStatus extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary vbrcfileStat1 = new Elementary(root,new AlphanumericType(1));
	private final Elementary vbrcfileStat2 = new Elementary(root,new AlphanumericType(1));
	
	/**
	 * Instantiate a new VbrcfileStatus with a default record.
	 * @param configuration the configuration
	 */
	public VbrcfileStatus(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new VbrcfileStatus bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public VbrcfileStatus(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute vbrcfileStat1.
	 * @return the vbrcfileStat1 attribute reference
	 */
	public ElementaryRangeReference getVbrcfileStat1Reference() {
		return vbrcfileStat1.getReference();
	}

	/**
	 * Getter for vbrcfileStat1 attribute.
	 * @return vbrcfileStat1 attribute
	 */
	public String getVbrcfileStat1() {
		return vbrcfileStat1.getValue();
	}

	/**
	 * Setter for vbrcfileStat1 attribute.
	 * @param vbrcfileStat1 the new value of vbrcfileStat1
	 */
	public void setVbrcfileStat1(String vbrcfileStat1) {
		this.vbrcfileStat1.setValue(vbrcfileStat1);
	}
	/**
	 * Gets the reference for attribute vbrcfileStat2.
	 * @return the vbrcfileStat2 attribute reference
	 */
	public ElementaryRangeReference getVbrcfileStat2Reference() {
		return vbrcfileStat2.getReference();
	}

	/**
	 * Getter for vbrcfileStat2 attribute.
	 * @return vbrcfileStat2 attribute
	 */
	public String getVbrcfileStat2() {
		return vbrcfileStat2.getValue();
	}

	/**
	 * Setter for vbrcfileStat2 attribute.
	 * @param vbrcfileStat2 the new value of vbrcfileStat2
	 */
	public void setVbrcfileStat2(String vbrcfileStat2) {
		this.vbrcfileStat2.setValue(vbrcfileStat2);
	}
}
