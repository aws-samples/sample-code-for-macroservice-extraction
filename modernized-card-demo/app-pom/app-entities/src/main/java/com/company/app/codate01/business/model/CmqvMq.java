package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMq.
<pre>
 * 
 * Legacy Documentation:<br>
 *  *<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqMqttMaxKeepAlive' field, <br>
 *  ****************************************************************<br>
 *  *  Constants for MQ Extended Reach<br>
 *  ****************************************************************<br>
 *  * General Constants<br></p>
 * 
 * <p>About 'mqSslKeyPassphraseLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMq extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Constants for MQ Extended Reach
	 * ****************************************************************
	 * * General Constants
	 */
	private final Elementary mqMqttMaxKeepAlive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqSslKeyPassphraseLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	
	/**
	 * Instantiate a new CmqvMq with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMq(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMq bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMq(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqMqttMaxKeepAlive.
	 * @return the mqMqttMaxKeepAlive attribute reference
	 */
	public ElementaryRangeReference getMqMqttMaxKeepAliveReference() {
		return mqMqttMaxKeepAlive.getReference();
	}

	/**
	 * Getter for mqMqttMaxKeepAlive attribute.
	 * @return mqMqttMaxKeepAlive attribute
	 */
	public int getMqMqttMaxKeepAlive() {
		return mqMqttMaxKeepAlive.getValue();
	}

	/**
	 * Setter for mqMqttMaxKeepAlive attribute.
	 * @param mqMqttMaxKeepAlive the new value of mqMqttMaxKeepAlive
	 */
	public void setMqMqttMaxKeepAlive(int mqMqttMaxKeepAlive) {
		this.mqMqttMaxKeepAlive.setValue(mqMqttMaxKeepAlive);
	}
	/**
	 * Gets the reference for attribute mqSslKeyPassphraseLength.
	 * @return the mqSslKeyPassphraseLength attribute reference
	 */
	public ElementaryRangeReference getMqSslKeyPassphraseLengthReference() {
		return mqSslKeyPassphraseLength.getReference();
	}

	/**
	 * Getter for mqSslKeyPassphraseLength attribute.
	 * @return mqSslKeyPassphraseLength attribute
	 */
	public int getMqSslKeyPassphraseLength() {
		return mqSslKeyPassphraseLength.getValue();
	}

	/**
	 * Setter for mqSslKeyPassphraseLength attribute.
	 * @param mqSslKeyPassphraseLength the new value of mqSslKeyPassphraseLength
	 */
	public void setMqSslKeyPassphraseLength(int mqSslKeyPassphraseLength) {
		this.mqSslKeyPassphraseLength.setValue(mqSslKeyPassphraseLength);
	}
}
