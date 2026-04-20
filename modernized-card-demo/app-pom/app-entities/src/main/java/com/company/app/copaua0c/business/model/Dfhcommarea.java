package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity Dfhcommarea.
<pre>
 * 
 * Legacy Documentation:<br>
 *   ------------------------------------------------------------- *<br>
</pre>
 * 
 * <p>About 'lkCommarea' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Dfhcommarea extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary lkCommarea = new Elementary(root,new AlphanumericType(4096));
	
	/**
	 * Instantiate a new Dfhcommarea with a default record.
	 * @param configuration the configuration
	 */
	public Dfhcommarea(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Dfhcommarea bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Dfhcommarea(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute lkCommarea.
	 * @return the lkCommarea attribute reference
	 */
	public ElementaryRangeReference getLkCommareaReference() {
		return lkCommarea.getReference();
	}

	/**
	 * Getter for lkCommarea attribute.
	 * @return lkCommarea attribute
	 */
	public String getLkCommarea() {
		return lkCommarea.getValue();
	}

	/**
	 * Setter for lkCommarea attribute.
	 * @param lkCommarea the new value of lkCommarea
	 */
	public void setLkCommarea(String lkCommarea) {
		this.lkCommarea.setValue(lkCommarea);
	}
}
