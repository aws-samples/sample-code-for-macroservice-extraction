package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqmhbo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqmhboStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQMHBO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqmhboVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqmhboCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqmhboLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqmhboCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqmhboPropertiesInMqrfh2' field, <br>
 *  * Message Handle To Buffer Options<br></p>
 * 
 * <p>About 'mqmhboDeleteProperties' field, <br>
 * </p>
 * 
 * <p>About 'mqmhboNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqmhbo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQMHBO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqmhboStrucId = new Elementary(root,new AlphanumericType(4),"MHBO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqmhboVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmhboCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqmhboLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqmhboCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	
	/**
	 * * Message Handle To Buffer Options
	 */
	private final Elementary mqmhboPropertiesInMqrfh2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmhboDeleteProperties = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqmhboNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqmhbo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqmhbo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqmhbo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqmhbo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqmhboStrucId.
	 * @return the mqmhboStrucId attribute reference
	 */
	public ElementaryRangeReference getMqmhboStrucIdReference() {
		return mqmhboStrucId.getReference();
	}

	/**
	 * Getter for mqmhboStrucId attribute.
	 * @return mqmhboStrucId attribute
	 */
	public String getMqmhboStrucId() {
		return mqmhboStrucId.getValue();
	}

	/**
	 * Setter for mqmhboStrucId attribute.
	 * @param mqmhboStrucId the new value of mqmhboStrucId
	 */
	public void setMqmhboStrucId(String mqmhboStrucId) {
		this.mqmhboStrucId.setValue(mqmhboStrucId);
	}
	/**
	 * Gets the reference for attribute mqmhboVersion1.
	 * @return the mqmhboVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqmhboVersion1Reference() {
		return mqmhboVersion1.getReference();
	}

	/**
	 * Getter for mqmhboVersion1 attribute.
	 * @return mqmhboVersion1 attribute
	 */
	public int getMqmhboVersion1() {
		return mqmhboVersion1.getValue();
	}

	/**
	 * Setter for mqmhboVersion1 attribute.
	 * @param mqmhboVersion1 the new value of mqmhboVersion1
	 */
	public void setMqmhboVersion1(int mqmhboVersion1) {
		this.mqmhboVersion1.setValue(mqmhboVersion1);
	}
	/**
	 * Gets the reference for attribute mqmhboCurrentVersion.
	 * @return the mqmhboCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqmhboCurrentVersionReference() {
		return mqmhboCurrentVersion.getReference();
	}

	/**
	 * Getter for mqmhboCurrentVersion attribute.
	 * @return mqmhboCurrentVersion attribute
	 */
	public int getMqmhboCurrentVersion() {
		return mqmhboCurrentVersion.getValue();
	}

	/**
	 * Setter for mqmhboCurrentVersion attribute.
	 * @param mqmhboCurrentVersion the new value of mqmhboCurrentVersion
	 */
	public void setMqmhboCurrentVersion(int mqmhboCurrentVersion) {
		this.mqmhboCurrentVersion.setValue(mqmhboCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqmhboLength1.
	 * @return the mqmhboLength1 attribute reference
	 */
	public ElementaryRangeReference getMqmhboLength1Reference() {
		return mqmhboLength1.getReference();
	}

	/**
	 * Getter for mqmhboLength1 attribute.
	 * @return mqmhboLength1 attribute
	 */
	public int getMqmhboLength1() {
		return mqmhboLength1.getValue();
	}

	/**
	 * Setter for mqmhboLength1 attribute.
	 * @param mqmhboLength1 the new value of mqmhboLength1
	 */
	public void setMqmhboLength1(int mqmhboLength1) {
		this.mqmhboLength1.setValue(mqmhboLength1);
	}
	/**
	 * Gets the reference for attribute mqmhboCurrentLength.
	 * @return the mqmhboCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqmhboCurrentLengthReference() {
		return mqmhboCurrentLength.getReference();
	}

	/**
	 * Getter for mqmhboCurrentLength attribute.
	 * @return mqmhboCurrentLength attribute
	 */
	public int getMqmhboCurrentLength() {
		return mqmhboCurrentLength.getValue();
	}

	/**
	 * Setter for mqmhboCurrentLength attribute.
	 * @param mqmhboCurrentLength the new value of mqmhboCurrentLength
	 */
	public void setMqmhboCurrentLength(int mqmhboCurrentLength) {
		this.mqmhboCurrentLength.setValue(mqmhboCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqmhboPropertiesInMqrfh2.
	 * @return the mqmhboPropertiesInMqrfh2 attribute reference
	 */
	public ElementaryRangeReference getMqmhboPropertiesInMqrfh2Reference() {
		return mqmhboPropertiesInMqrfh2.getReference();
	}

	/**
	 * Getter for mqmhboPropertiesInMqrfh2 attribute.
	 * @return mqmhboPropertiesInMqrfh2 attribute
	 */
	public int getMqmhboPropertiesInMqrfh2() {
		return mqmhboPropertiesInMqrfh2.getValue();
	}

	/**
	 * Setter for mqmhboPropertiesInMqrfh2 attribute.
	 * @param mqmhboPropertiesInMqrfh2 the new value of mqmhboPropertiesInMqrfh2
	 */
	public void setMqmhboPropertiesInMqrfh2(int mqmhboPropertiesInMqrfh2) {
		this.mqmhboPropertiesInMqrfh2.setValue(mqmhboPropertiesInMqrfh2);
	}
	/**
	 * Gets the reference for attribute mqmhboDeleteProperties.
	 * @return the mqmhboDeleteProperties attribute reference
	 */
	public ElementaryRangeReference getMqmhboDeletePropertiesReference() {
		return mqmhboDeleteProperties.getReference();
	}

	/**
	 * Getter for mqmhboDeleteProperties attribute.
	 * @return mqmhboDeleteProperties attribute
	 */
	public int getMqmhboDeleteProperties() {
		return mqmhboDeleteProperties.getValue();
	}

	/**
	 * Setter for mqmhboDeleteProperties attribute.
	 * @param mqmhboDeleteProperties the new value of mqmhboDeleteProperties
	 */
	public void setMqmhboDeleteProperties(int mqmhboDeleteProperties) {
		this.mqmhboDeleteProperties.setValue(mqmhboDeleteProperties);
	}
	/**
	 * Gets the reference for attribute mqmhboNone.
	 * @return the mqmhboNone attribute reference
	 */
	public ElementaryRangeReference getMqmhboNoneReference() {
		return mqmhboNone.getReference();
	}

	/**
	 * Getter for mqmhboNone attribute.
	 * @return mqmhboNone attribute
	 */
	public int getMqmhboNone() {
		return mqmhboNone.getValue();
	}

	/**
	 * Setter for mqmhboNone attribute.
	 * @param mqmhboNone the new value of mqmhboNone
	 */
	public void setMqmhboNone(int mqmhboNone) {
		this.mqmhboNone.setValue(mqmhboNone);
	}
}
