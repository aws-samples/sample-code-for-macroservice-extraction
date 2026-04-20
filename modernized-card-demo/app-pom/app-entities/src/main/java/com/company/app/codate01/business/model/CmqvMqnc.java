package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqnc.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqncMaxNamelistNameCount' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to Namelist Attributes<br>
 *  ****************************************************************<br>
 *  * Name Count<br></p>
 * 
 * <p>About 'mqntNone' field, <br>
 *  * Namelist Types<br></p>
 * 
 * <p>About 'mqntQ' field, <br>
 * </p>
 * 
 * <p>About 'mqntCluster' field, <br>
 * </p>
 * 
 * <p>About 'mqntAuthInfo' field, <br>
 * </p>
 * 
 * <p>About 'mqntAll' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqnc extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to Namelist Attributes
	 * ****************************************************************
	 * * Name Count
	 */
	private final Elementary mqncMaxNamelistNameCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	
	/**
	 * * Namelist Types
	 */
	private final Elementary mqntNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqntQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqntCluster = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqntAuthInfo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqntAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1001"));
	
	/**
	 * Instantiate a new CmqvMqnc with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqnc(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqnc bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqnc(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqncMaxNamelistNameCount.
	 * @return the mqncMaxNamelistNameCount attribute reference
	 */
	public ElementaryRangeReference getMqncMaxNamelistNameCountReference() {
		return mqncMaxNamelistNameCount.getReference();
	}

	/**
	 * Getter for mqncMaxNamelistNameCount attribute.
	 * @return mqncMaxNamelistNameCount attribute
	 */
	public int getMqncMaxNamelistNameCount() {
		return mqncMaxNamelistNameCount.getValue();
	}

	/**
	 * Setter for mqncMaxNamelistNameCount attribute.
	 * @param mqncMaxNamelistNameCount the new value of mqncMaxNamelistNameCount
	 */
	public void setMqncMaxNamelistNameCount(int mqncMaxNamelistNameCount) {
		this.mqncMaxNamelistNameCount.setValue(mqncMaxNamelistNameCount);
	}
	/**
	 * Gets the reference for attribute mqntNone.
	 * @return the mqntNone attribute reference
	 */
	public ElementaryRangeReference getMqntNoneReference() {
		return mqntNone.getReference();
	}

	/**
	 * Getter for mqntNone attribute.
	 * @return mqntNone attribute
	 */
	public int getMqntNone() {
		return mqntNone.getValue();
	}

	/**
	 * Setter for mqntNone attribute.
	 * @param mqntNone the new value of mqntNone
	 */
	public void setMqntNone(int mqntNone) {
		this.mqntNone.setValue(mqntNone);
	}
	/**
	 * Gets the reference for attribute mqntQ.
	 * @return the mqntQ attribute reference
	 */
	public ElementaryRangeReference getMqntQReference() {
		return mqntQ.getReference();
	}

	/**
	 * Getter for mqntQ attribute.
	 * @return mqntQ attribute
	 */
	public int getMqntQ() {
		return mqntQ.getValue();
	}

	/**
	 * Setter for mqntQ attribute.
	 * @param mqntQ the new value of mqntQ
	 */
	public void setMqntQ(int mqntQ) {
		this.mqntQ.setValue(mqntQ);
	}
	/**
	 * Gets the reference for attribute mqntCluster.
	 * @return the mqntCluster attribute reference
	 */
	public ElementaryRangeReference getMqntClusterReference() {
		return mqntCluster.getReference();
	}

	/**
	 * Getter for mqntCluster attribute.
	 * @return mqntCluster attribute
	 */
	public int getMqntCluster() {
		return mqntCluster.getValue();
	}

	/**
	 * Setter for mqntCluster attribute.
	 * @param mqntCluster the new value of mqntCluster
	 */
	public void setMqntCluster(int mqntCluster) {
		this.mqntCluster.setValue(mqntCluster);
	}
	/**
	 * Gets the reference for attribute mqntAuthInfo.
	 * @return the mqntAuthInfo attribute reference
	 */
	public ElementaryRangeReference getMqntAuthInfoReference() {
		return mqntAuthInfo.getReference();
	}

	/**
	 * Getter for mqntAuthInfo attribute.
	 * @return mqntAuthInfo attribute
	 */
	public int getMqntAuthInfo() {
		return mqntAuthInfo.getValue();
	}

	/**
	 * Setter for mqntAuthInfo attribute.
	 * @param mqntAuthInfo the new value of mqntAuthInfo
	 */
	public void setMqntAuthInfo(int mqntAuthInfo) {
		this.mqntAuthInfo.setValue(mqntAuthInfo);
	}
	/**
	 * Gets the reference for attribute mqntAll.
	 * @return the mqntAll attribute reference
	 */
	public ElementaryRangeReference getMqntAllReference() {
		return mqntAll.getReference();
	}

	/**
	 * Getter for mqntAll attribute.
	 * @return mqntAll attribute
	 */
	public int getMqntAll() {
		return mqntAll.getValue();
	}

	/**
	 * Setter for mqntAll attribute.
	 * @param mqntAll the new value of mqntAll
	 */
	public void setMqntAll(int mqntAll) {
		this.mqntAll.setValue(mqntAll);
	}
}
