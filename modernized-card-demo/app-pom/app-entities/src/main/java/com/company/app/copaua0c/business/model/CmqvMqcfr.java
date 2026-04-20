package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqcfr.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqcfrYes' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to CF-Structure Attributes<br>
 *  ****************************************************************<br>
 *  * CF Recoverability<br></p>
 * 
 * <p>About 'mqcfrNo' field, <br>
 * </p>
 * 
 * <p>About 'mqrecautoNo' field, <br>
 *  * CF Automatic Recovery<br></p>
 * 
 * <p>About 'mqrecautoYes' field, <br>
 * </p>
 * 
 * <p>About 'mqcfconlosTerminate' field, <br>
 *  * CF Loss of Connectivity Action<br></p>
 * 
 * <p>About 'mqcfconlosTolerate' field, <br>
 * </p>
 * 
 * <p>About 'mqcfconlosAsqmgr' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqcfr extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to CF-Structure Attributes
	 * ****************************************************************
	 * * CF Recoverability
	 */
	private final Elementary mqcfrYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcfrNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * CF Automatic Recovery
	 */
	private final Elementary mqrecautoNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqrecautoYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * CF Loss of Connectivity Action
	 */
	private final Elementary mqcfconlosTerminate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcfconlosTolerate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcfconlosAsqmgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * Instantiate a new CmqvMqcfr with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqcfr(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqcfr bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqcfr(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqcfrYes.
	 * @return the mqcfrYes attribute reference
	 */
	public ElementaryRangeReference getMqcfrYesReference() {
		return mqcfrYes.getReference();
	}

	/**
	 * Getter for mqcfrYes attribute.
	 * @return mqcfrYes attribute
	 */
	public int getMqcfrYes() {
		return mqcfrYes.getValue();
	}

	/**
	 * Setter for mqcfrYes attribute.
	 * @param mqcfrYes the new value of mqcfrYes
	 */
	public void setMqcfrYes(int mqcfrYes) {
		this.mqcfrYes.setValue(mqcfrYes);
	}
	/**
	 * Gets the reference for attribute mqcfrNo.
	 * @return the mqcfrNo attribute reference
	 */
	public ElementaryRangeReference getMqcfrNoReference() {
		return mqcfrNo.getReference();
	}

	/**
	 * Getter for mqcfrNo attribute.
	 * @return mqcfrNo attribute
	 */
	public int getMqcfrNo() {
		return mqcfrNo.getValue();
	}

	/**
	 * Setter for mqcfrNo attribute.
	 * @param mqcfrNo the new value of mqcfrNo
	 */
	public void setMqcfrNo(int mqcfrNo) {
		this.mqcfrNo.setValue(mqcfrNo);
	}
	/**
	 * Gets the reference for attribute mqrecautoNo.
	 * @return the mqrecautoNo attribute reference
	 */
	public ElementaryRangeReference getMqrecautoNoReference() {
		return mqrecautoNo.getReference();
	}

	/**
	 * Getter for mqrecautoNo attribute.
	 * @return mqrecautoNo attribute
	 */
	public int getMqrecautoNo() {
		return mqrecautoNo.getValue();
	}

	/**
	 * Setter for mqrecautoNo attribute.
	 * @param mqrecautoNo the new value of mqrecautoNo
	 */
	public void setMqrecautoNo(int mqrecautoNo) {
		this.mqrecautoNo.setValue(mqrecautoNo);
	}
	/**
	 * Gets the reference for attribute mqrecautoYes.
	 * @return the mqrecautoYes attribute reference
	 */
	public ElementaryRangeReference getMqrecautoYesReference() {
		return mqrecautoYes.getReference();
	}

	/**
	 * Getter for mqrecautoYes attribute.
	 * @return mqrecautoYes attribute
	 */
	public int getMqrecautoYes() {
		return mqrecautoYes.getValue();
	}

	/**
	 * Setter for mqrecautoYes attribute.
	 * @param mqrecautoYes the new value of mqrecautoYes
	 */
	public void setMqrecautoYes(int mqrecautoYes) {
		this.mqrecautoYes.setValue(mqrecautoYes);
	}
	/**
	 * Gets the reference for attribute mqcfconlosTerminate.
	 * @return the mqcfconlosTerminate attribute reference
	 */
	public ElementaryRangeReference getMqcfconlosTerminateReference() {
		return mqcfconlosTerminate.getReference();
	}

	/**
	 * Getter for mqcfconlosTerminate attribute.
	 * @return mqcfconlosTerminate attribute
	 */
	public int getMqcfconlosTerminate() {
		return mqcfconlosTerminate.getValue();
	}

	/**
	 * Setter for mqcfconlosTerminate attribute.
	 * @param mqcfconlosTerminate the new value of mqcfconlosTerminate
	 */
	public void setMqcfconlosTerminate(int mqcfconlosTerminate) {
		this.mqcfconlosTerminate.setValue(mqcfconlosTerminate);
	}
	/**
	 * Gets the reference for attribute mqcfconlosTolerate.
	 * @return the mqcfconlosTolerate attribute reference
	 */
	public ElementaryRangeReference getMqcfconlosTolerateReference() {
		return mqcfconlosTolerate.getReference();
	}

	/**
	 * Getter for mqcfconlosTolerate attribute.
	 * @return mqcfconlosTolerate attribute
	 */
	public int getMqcfconlosTolerate() {
		return mqcfconlosTolerate.getValue();
	}

	/**
	 * Setter for mqcfconlosTolerate attribute.
	 * @param mqcfconlosTolerate the new value of mqcfconlosTolerate
	 */
	public void setMqcfconlosTolerate(int mqcfconlosTolerate) {
		this.mqcfconlosTolerate.setValue(mqcfconlosTolerate);
	}
	/**
	 * Gets the reference for attribute mqcfconlosAsqmgr.
	 * @return the mqcfconlosAsqmgr attribute reference
	 */
	public ElementaryRangeReference getMqcfconlosAsqmgrReference() {
		return mqcfconlosAsqmgr.getReference();
	}

	/**
	 * Getter for mqcfconlosAsqmgr attribute.
	 * @return mqcfconlosAsqmgr attribute
	 */
	public int getMqcfconlosAsqmgr() {
		return mqcfconlosAsqmgr.getValue();
	}

	/**
	 * Setter for mqcfconlosAsqmgr attribute.
	 * @param mqcfconlosAsqmgr the new value of mqcfconlosAsqmgr
	 */
	public void setMqcfconlosAsqmgr(int mqcfconlosAsqmgr) {
		this.mqcfconlosAsqmgr.setValue(mqcfconlosAsqmgr);
	}
}
