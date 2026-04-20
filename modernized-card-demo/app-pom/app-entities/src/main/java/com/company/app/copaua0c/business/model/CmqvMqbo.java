package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqbo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqboStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQBO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqboVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqboCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqboLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqboCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqboNone' field, <br>
 *  * Begin Options<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqbo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQBO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqboStrucId = new Elementary(root,new AlphanumericType(4),"BO  ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqboVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqboCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqboLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqboCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	
	/**
	 * * Begin Options
	 */
	private final Elementary mqboNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqbo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqbo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqbo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqbo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqboStrucId.
	 * @return the mqboStrucId attribute reference
	 */
	public ElementaryRangeReference getMqboStrucIdReference() {
		return mqboStrucId.getReference();
	}

	/**
	 * Getter for mqboStrucId attribute.
	 * @return mqboStrucId attribute
	 */
	public String getMqboStrucId() {
		return mqboStrucId.getValue();
	}

	/**
	 * Setter for mqboStrucId attribute.
	 * @param mqboStrucId the new value of mqboStrucId
	 */
	public void setMqboStrucId(String mqboStrucId) {
		this.mqboStrucId.setValue(mqboStrucId);
	}
	/**
	 * Gets the reference for attribute mqboVersion1.
	 * @return the mqboVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqboVersion1Reference() {
		return mqboVersion1.getReference();
	}

	/**
	 * Getter for mqboVersion1 attribute.
	 * @return mqboVersion1 attribute
	 */
	public int getMqboVersion1() {
		return mqboVersion1.getValue();
	}

	/**
	 * Setter for mqboVersion1 attribute.
	 * @param mqboVersion1 the new value of mqboVersion1
	 */
	public void setMqboVersion1(int mqboVersion1) {
		this.mqboVersion1.setValue(mqboVersion1);
	}
	/**
	 * Gets the reference for attribute mqboCurrentVersion.
	 * @return the mqboCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqboCurrentVersionReference() {
		return mqboCurrentVersion.getReference();
	}

	/**
	 * Getter for mqboCurrentVersion attribute.
	 * @return mqboCurrentVersion attribute
	 */
	public int getMqboCurrentVersion() {
		return mqboCurrentVersion.getValue();
	}

	/**
	 * Setter for mqboCurrentVersion attribute.
	 * @param mqboCurrentVersion the new value of mqboCurrentVersion
	 */
	public void setMqboCurrentVersion(int mqboCurrentVersion) {
		this.mqboCurrentVersion.setValue(mqboCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqboLength1.
	 * @return the mqboLength1 attribute reference
	 */
	public ElementaryRangeReference getMqboLength1Reference() {
		return mqboLength1.getReference();
	}

	/**
	 * Getter for mqboLength1 attribute.
	 * @return mqboLength1 attribute
	 */
	public int getMqboLength1() {
		return mqboLength1.getValue();
	}

	/**
	 * Setter for mqboLength1 attribute.
	 * @param mqboLength1 the new value of mqboLength1
	 */
	public void setMqboLength1(int mqboLength1) {
		this.mqboLength1.setValue(mqboLength1);
	}
	/**
	 * Gets the reference for attribute mqboCurrentLength.
	 * @return the mqboCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqboCurrentLengthReference() {
		return mqboCurrentLength.getReference();
	}

	/**
	 * Getter for mqboCurrentLength attribute.
	 * @return mqboCurrentLength attribute
	 */
	public int getMqboCurrentLength() {
		return mqboCurrentLength.getValue();
	}

	/**
	 * Setter for mqboCurrentLength attribute.
	 * @param mqboCurrentLength the new value of mqboCurrentLength
	 */
	public void setMqboCurrentLength(int mqboCurrentLength) {
		this.mqboCurrentLength.setValue(mqboCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqboNone.
	 * @return the mqboNone attribute reference
	 */
	public ElementaryRangeReference getMqboNoneReference() {
		return mqboNone.getReference();
	}

	/**
	 * Getter for mqboNone attribute.
	 * @return mqboNone attribute
	 */
	public int getMqboNone() {
		return mqboNone.getValue();
	}

	/**
	 * Setter for mqboNone attribute.
	 * @param mqboNone the new value of mqboNone
	 */
	public void setMqboNone(int mqboNone) {
		this.mqboNone.setValue(mqboNone);
	}
}
