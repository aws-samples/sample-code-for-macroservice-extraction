package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsRecdLen.
 * 
 * <p>About 'wsRecdLen' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsRecdLen extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsRecdLen = new Elementary(root,new ZonedType(4, 0, false));
	
	/**
	 * Instantiate a new WsRecdLen with a default record.
	 * @param configuration the configuration
	 */
	public WsRecdLen(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsRecdLen bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsRecdLen(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsRecdLen.
	 * @return the wsRecdLen attribute reference
	 */
	public ElementaryRangeReference getWsRecdLenReference() {
		return wsRecdLen.getReference();
	}

	/**
	 * Getter for wsRecdLen attribute.
	 * @return wsRecdLen attribute
	 */
	public int getWsRecdLen() {
		return wsRecdLen.getValue();
	}

	/**
	 * Setter for wsRecdLen attribute.
	 * @param wsRecdLen the new value of wsRecdLen
	 */
	public void setWsRecdLen(int wsRecdLen) {
		this.wsRecdLen.setValue(wsRecdLen);
	}
}
