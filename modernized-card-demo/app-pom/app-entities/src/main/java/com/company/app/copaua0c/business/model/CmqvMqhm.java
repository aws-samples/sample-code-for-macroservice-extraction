package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import java.math.BigDecimal;
/**
 * Data simplifier entity CmqvMqhm.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqhmUnusableHmsg' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQDLTMH Function<br>
 *  ****************************************************************<br>
 *  * Message handle<br></p>
 * 
 * <p>About 'mqhmNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqhm extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQDLTMH Function
	 * ****************************************************************
	 * * Message handle
	 */
	private final Elementary mqhmUnusableHmsg = new Elementary(root,new BinaryType(18, 0, "STD", false, false, true),new BigDecimal("-1"));
	private final Elementary mqhmNone = new Elementary(root,new BinaryType(18, 0, "STD", false, false, true),new BigDecimal("0"));
	
	/**
	 * Instantiate a new CmqvMqhm with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqhm(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqhm bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqhm(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqhmUnusableHmsg.
	 * @return the mqhmUnusableHmsg attribute reference
	 */
	public ElementaryRangeReference getMqhmUnusableHmsgReference() {
		return mqhmUnusableHmsg.getReference();
	}

	/**
	 * Getter for mqhmUnusableHmsg attribute.
	 * @return mqhmUnusableHmsg attribute
	 */
	public long getMqhmUnusableHmsg() {
		return mqhmUnusableHmsg.getValue();
	}

	/**
	 * Setter for mqhmUnusableHmsg attribute.
	 * @param mqhmUnusableHmsg the new value of mqhmUnusableHmsg
	 */
	public void setMqhmUnusableHmsg(long mqhmUnusableHmsg) {
		this.mqhmUnusableHmsg.setValue(mqhmUnusableHmsg);
	}
	/**
	 * Gets the reference for attribute mqhmNone.
	 * @return the mqhmNone attribute reference
	 */
	public ElementaryRangeReference getMqhmNoneReference() {
		return mqhmNone.getReference();
	}

	/**
	 * Getter for mqhmNone attribute.
	 * @return mqhmNone attribute
	 */
	public long getMqhmNone() {
		return mqhmNone.getValue();
	}

	/**
	 * Setter for mqhmNone attribute.
	 * @param mqhmNone the new value of mqhmNone
	 */
	public void setMqhmNone(long mqhmNone) {
		this.mqhmNone.setValue(mqhmNone);
	}
}
