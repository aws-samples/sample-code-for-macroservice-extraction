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
 * Data simplifier entity CmqvMqmde.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqmdeStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQMDE Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqmdeVersion2' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqmdeCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqmdeLength2' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqmdeCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqmdefNone' field, <br>
 *  * Flags<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqmde extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQMDE Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqmdeStrucId = new Elementary(root,new AlphanumericType(4),"MDE ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqmdeVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqmdeCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqmdeLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("72"));
	private final Elementary mqmdeCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("72"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqmdefNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqmde with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqmde(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqmde bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqmde(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqmdeStrucId.
	 * @return the mqmdeStrucId attribute reference
	 */
	public ElementaryRangeReference getMqmdeStrucIdReference() {
		return mqmdeStrucId.getReference();
	}

	/**
	 * Getter for mqmdeStrucId attribute.
	 * @return mqmdeStrucId attribute
	 */
	public String getMqmdeStrucId() {
		return mqmdeStrucId.getValue();
	}

	/**
	 * Setter for mqmdeStrucId attribute.
	 * @param mqmdeStrucId the new value of mqmdeStrucId
	 */
	public void setMqmdeStrucId(String mqmdeStrucId) {
		this.mqmdeStrucId.setValue(mqmdeStrucId);
	}
	/**
	 * Gets the reference for attribute mqmdeVersion2.
	 * @return the mqmdeVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqmdeVersion2Reference() {
		return mqmdeVersion2.getReference();
	}

	/**
	 * Getter for mqmdeVersion2 attribute.
	 * @return mqmdeVersion2 attribute
	 */
	public int getMqmdeVersion2() {
		return mqmdeVersion2.getValue();
	}

	/**
	 * Setter for mqmdeVersion2 attribute.
	 * @param mqmdeVersion2 the new value of mqmdeVersion2
	 */
	public void setMqmdeVersion2(int mqmdeVersion2) {
		this.mqmdeVersion2.setValue(mqmdeVersion2);
	}
	/**
	 * Gets the reference for attribute mqmdeCurrentVersion.
	 * @return the mqmdeCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqmdeCurrentVersionReference() {
		return mqmdeCurrentVersion.getReference();
	}

	/**
	 * Getter for mqmdeCurrentVersion attribute.
	 * @return mqmdeCurrentVersion attribute
	 */
	public int getMqmdeCurrentVersion() {
		return mqmdeCurrentVersion.getValue();
	}

	/**
	 * Setter for mqmdeCurrentVersion attribute.
	 * @param mqmdeCurrentVersion the new value of mqmdeCurrentVersion
	 */
	public void setMqmdeCurrentVersion(int mqmdeCurrentVersion) {
		this.mqmdeCurrentVersion.setValue(mqmdeCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqmdeLength2.
	 * @return the mqmdeLength2 attribute reference
	 */
	public ElementaryRangeReference getMqmdeLength2Reference() {
		return mqmdeLength2.getReference();
	}

	/**
	 * Getter for mqmdeLength2 attribute.
	 * @return mqmdeLength2 attribute
	 */
	public int getMqmdeLength2() {
		return mqmdeLength2.getValue();
	}

	/**
	 * Setter for mqmdeLength2 attribute.
	 * @param mqmdeLength2 the new value of mqmdeLength2
	 */
	public void setMqmdeLength2(int mqmdeLength2) {
		this.mqmdeLength2.setValue(mqmdeLength2);
	}
	/**
	 * Gets the reference for attribute mqmdeCurrentLength.
	 * @return the mqmdeCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqmdeCurrentLengthReference() {
		return mqmdeCurrentLength.getReference();
	}

	/**
	 * Getter for mqmdeCurrentLength attribute.
	 * @return mqmdeCurrentLength attribute
	 */
	public int getMqmdeCurrentLength() {
		return mqmdeCurrentLength.getValue();
	}

	/**
	 * Setter for mqmdeCurrentLength attribute.
	 * @param mqmdeCurrentLength the new value of mqmdeCurrentLength
	 */
	public void setMqmdeCurrentLength(int mqmdeCurrentLength) {
		this.mqmdeCurrentLength.setValue(mqmdeCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqmdefNone.
	 * @return the mqmdefNone attribute reference
	 */
	public ElementaryRangeReference getMqmdefNoneReference() {
		return mqmdefNone.getReference();
	}

	/**
	 * Getter for mqmdefNone attribute.
	 * @return mqmdefNone attribute
	 */
	public int getMqmdefNone() {
		return mqmdefNone.getValue();
	}

	/**
	 * Setter for mqmdefNone attribute.
	 * @param mqmdefNone the new value of mqmdefNone
	 */
	public void setMqmdefNone(int mqmdefNone) {
		this.mqmdefNone.setValue(mqmdefNone);
	}
}
