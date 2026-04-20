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
 * Data simplifier entity CmqvMqbmho.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqbmhoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQBMHO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqbmhoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqbmhoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqbmhoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqbmhoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqbmhoNone' field, <br>
 *  * Buffer To Message Handle Options<br></p>
 * 
 * <p>About 'mqbmhoDeleteProperties' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqbmho extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQBMHO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqbmhoStrucId = new Elementary(root,new AlphanumericType(4),"BMHO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqbmhoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqbmhoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqbmhoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqbmhoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	
	/**
	 * * Buffer To Message Handle Options
	 */
	private final Elementary mqbmhoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqbmhoDeleteProperties = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * Instantiate a new CmqvMqbmho with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqbmho(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqbmho bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqbmho(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqbmhoStrucId.
	 * @return the mqbmhoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqbmhoStrucIdReference() {
		return mqbmhoStrucId.getReference();
	}

	/**
	 * Getter for mqbmhoStrucId attribute.
	 * @return mqbmhoStrucId attribute
	 */
	public String getMqbmhoStrucId() {
		return mqbmhoStrucId.getValue();
	}

	/**
	 * Setter for mqbmhoStrucId attribute.
	 * @param mqbmhoStrucId the new value of mqbmhoStrucId
	 */
	public void setMqbmhoStrucId(String mqbmhoStrucId) {
		this.mqbmhoStrucId.setValue(mqbmhoStrucId);
	}
	/**
	 * Gets the reference for attribute mqbmhoVersion1.
	 * @return the mqbmhoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqbmhoVersion1Reference() {
		return mqbmhoVersion1.getReference();
	}

	/**
	 * Getter for mqbmhoVersion1 attribute.
	 * @return mqbmhoVersion1 attribute
	 */
	public int getMqbmhoVersion1() {
		return mqbmhoVersion1.getValue();
	}

	/**
	 * Setter for mqbmhoVersion1 attribute.
	 * @param mqbmhoVersion1 the new value of mqbmhoVersion1
	 */
	public void setMqbmhoVersion1(int mqbmhoVersion1) {
		this.mqbmhoVersion1.setValue(mqbmhoVersion1);
	}
	/**
	 * Gets the reference for attribute mqbmhoCurrentVersion.
	 * @return the mqbmhoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqbmhoCurrentVersionReference() {
		return mqbmhoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqbmhoCurrentVersion attribute.
	 * @return mqbmhoCurrentVersion attribute
	 */
	public int getMqbmhoCurrentVersion() {
		return mqbmhoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqbmhoCurrentVersion attribute.
	 * @param mqbmhoCurrentVersion the new value of mqbmhoCurrentVersion
	 */
	public void setMqbmhoCurrentVersion(int mqbmhoCurrentVersion) {
		this.mqbmhoCurrentVersion.setValue(mqbmhoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqbmhoLength1.
	 * @return the mqbmhoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqbmhoLength1Reference() {
		return mqbmhoLength1.getReference();
	}

	/**
	 * Getter for mqbmhoLength1 attribute.
	 * @return mqbmhoLength1 attribute
	 */
	public int getMqbmhoLength1() {
		return mqbmhoLength1.getValue();
	}

	/**
	 * Setter for mqbmhoLength1 attribute.
	 * @param mqbmhoLength1 the new value of mqbmhoLength1
	 */
	public void setMqbmhoLength1(int mqbmhoLength1) {
		this.mqbmhoLength1.setValue(mqbmhoLength1);
	}
	/**
	 * Gets the reference for attribute mqbmhoCurrentLength.
	 * @return the mqbmhoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqbmhoCurrentLengthReference() {
		return mqbmhoCurrentLength.getReference();
	}

	/**
	 * Getter for mqbmhoCurrentLength attribute.
	 * @return mqbmhoCurrentLength attribute
	 */
	public int getMqbmhoCurrentLength() {
		return mqbmhoCurrentLength.getValue();
	}

	/**
	 * Setter for mqbmhoCurrentLength attribute.
	 * @param mqbmhoCurrentLength the new value of mqbmhoCurrentLength
	 */
	public void setMqbmhoCurrentLength(int mqbmhoCurrentLength) {
		this.mqbmhoCurrentLength.setValue(mqbmhoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqbmhoNone.
	 * @return the mqbmhoNone attribute reference
	 */
	public ElementaryRangeReference getMqbmhoNoneReference() {
		return mqbmhoNone.getReference();
	}

	/**
	 * Getter for mqbmhoNone attribute.
	 * @return mqbmhoNone attribute
	 */
	public int getMqbmhoNone() {
		return mqbmhoNone.getValue();
	}

	/**
	 * Setter for mqbmhoNone attribute.
	 * @param mqbmhoNone the new value of mqbmhoNone
	 */
	public void setMqbmhoNone(int mqbmhoNone) {
		this.mqbmhoNone.setValue(mqbmhoNone);
	}
	/**
	 * Gets the reference for attribute mqbmhoDeleteProperties.
	 * @return the mqbmhoDeleteProperties attribute reference
	 */
	public ElementaryRangeReference getMqbmhoDeletePropertiesReference() {
		return mqbmhoDeleteProperties.getReference();
	}

	/**
	 * Getter for mqbmhoDeleteProperties attribute.
	 * @return mqbmhoDeleteProperties attribute
	 */
	public int getMqbmhoDeleteProperties() {
		return mqbmhoDeleteProperties.getValue();
	}

	/**
	 * Setter for mqbmhoDeleteProperties attribute.
	 * @param mqbmhoDeleteProperties the new value of mqbmhoDeleteProperties
	 */
	public void setMqbmhoDeleteProperties(int mqbmhoDeleteProperties) {
		this.mqbmhoDeleteProperties.setValue(mqbmhoDeleteProperties);
	}
}
