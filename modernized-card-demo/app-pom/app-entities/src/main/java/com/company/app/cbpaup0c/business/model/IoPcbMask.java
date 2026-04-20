package com.company.app.cbpaup0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity IoPcbMask.
<pre>
 * 
 * Legacy Documentation:<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
 *   PCB MASKS FOLLOW<br>
</pre>
 * 
 * <p>About 'ioPcbMask' field, <br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
 *   PCB MASKS FOLLOW<br></p>
 * 
 * @see RecordEntity
 */
public class IoPcbMask extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * 
	 * ----------------------------------------------------------------*
	 * ----------------------------------------------------------------*
	 * PCB MASKS FOLLOW
	 */
	private final Elementary ioPcbMask = new Elementary(root,new AlphanumericType(1));
	
	/**
	 * Instantiate a new IoPcbMask with a default record.
	 * @param configuration the configuration
	 */
	public IoPcbMask(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new IoPcbMask bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public IoPcbMask(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute ioPcbMask.
	 * @return the ioPcbMask attribute reference
	 */
	public ElementaryRangeReference getIoPcbMaskReference() {
		return ioPcbMask.getReference();
	}

	/**
	 * Getter for ioPcbMask attribute.
	 * @return ioPcbMask attribute
	 */
	public String getIoPcbMask() {
		return ioPcbMask.getValue();
	}

	/**
	 * Setter for ioPcbMask attribute.
	 * @param ioPcbMask the new value of ioPcbMask
	 */
	public void setIoPcbMask(String ioPcbMask) {
		this.ioPcbMask.setValue(ioPcbMask);
	}
}
