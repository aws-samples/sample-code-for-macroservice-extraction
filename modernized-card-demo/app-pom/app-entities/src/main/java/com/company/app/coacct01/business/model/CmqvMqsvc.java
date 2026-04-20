package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqsvc.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqsvcTypeCommand' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to Service Attributes<br>
 *  ****************************************************************<br>
 *  * Service Types<br></p>
 * 
 * <p>About 'mqsvcTypeServer' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqsvc extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to Service Attributes
	 * ****************************************************************
	 * * Service Types
	 */
	private final Elementary mqsvcTypeCommand = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsvcTypeServer = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * Instantiate a new CmqvMqsvc with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqsvc(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqsvc bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqsvc(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqsvcTypeCommand.
	 * @return the mqsvcTypeCommand attribute reference
	 */
	public ElementaryRangeReference getMqsvcTypeCommandReference() {
		return mqsvcTypeCommand.getReference();
	}

	/**
	 * Getter for mqsvcTypeCommand attribute.
	 * @return mqsvcTypeCommand attribute
	 */
	public int getMqsvcTypeCommand() {
		return mqsvcTypeCommand.getValue();
	}

	/**
	 * Setter for mqsvcTypeCommand attribute.
	 * @param mqsvcTypeCommand the new value of mqsvcTypeCommand
	 */
	public void setMqsvcTypeCommand(int mqsvcTypeCommand) {
		this.mqsvcTypeCommand.setValue(mqsvcTypeCommand);
	}
	/**
	 * Gets the reference for attribute mqsvcTypeServer.
	 * @return the mqsvcTypeServer attribute reference
	 */
	public ElementaryRangeReference getMqsvcTypeServerReference() {
		return mqsvcTypeServer.getReference();
	}

	/**
	 * Getter for mqsvcTypeServer attribute.
	 * @return mqsvcTypeServer attribute
	 */
	public int getMqsvcTypeServer() {
		return mqsvcTypeServer.getValue();
	}

	/**
	 * Setter for mqsvcTypeServer attribute.
	 * @param mqsvcTypeServer the new value of mqsvcTypeServer
	 */
	public void setMqsvcTypeServer(int mqsvcTypeServer) {
		this.mqsvcTypeServer.setValue(mqsvcTypeServer);
	}
}
