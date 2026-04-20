package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity Dfhcommarea.
 * 
 * <p>About 'dfhcommarea' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Dfhcommarea extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary dfhcommarea = new Elementary(root,new AlphanumericType(1));
	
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
	 * Gets the reference for attribute dfhcommarea.
	 * @return the dfhcommarea attribute reference
	 */
	public ElementaryRangeReference getDfhcommareaReference() {
		return dfhcommarea.getReference();
	}

	/**
	 * Getter for dfhcommarea attribute.
	 * @return dfhcommarea attribute
	 */
	public String getDfhcommarea() {
		return dfhcommarea.getValue();
	}

	/**
	 * Setter for dfhcommarea attribute.
	 * @param dfhcommarea the new value of dfhcommarea
	 */
	public void setDfhcommarea(String dfhcommarea) {
		this.dfhcommarea.setValue(dfhcommarea);
	}
}
