package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqwih.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqwihStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQWIH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqwihVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqwihCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqwihLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqwihCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqwihNone' field, <br>
 *  * Flags<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqwih extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQWIH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqwihStrucId = new Elementary(root,new AlphanumericType(4),"WIH ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqwihVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqwihCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqwihLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("120"));
	private final Elementary mqwihCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("120"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqwihNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqwih with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqwih(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqwih bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqwih(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqwihStrucId.
	 * @return the mqwihStrucId attribute reference
	 */
	public ElementaryRangeReference getMqwihStrucIdReference() {
		return mqwihStrucId.getReference();
	}

	/**
	 * Getter for mqwihStrucId attribute.
	 * @return mqwihStrucId attribute
	 */
	public String getMqwihStrucId() {
		return mqwihStrucId.getValue();
	}

	/**
	 * Setter for mqwihStrucId attribute.
	 * @param mqwihStrucId the new value of mqwihStrucId
	 */
	public void setMqwihStrucId(String mqwihStrucId) {
		this.mqwihStrucId.setValue(mqwihStrucId);
	}
	/**
	 * Gets the reference for attribute mqwihVersion1.
	 * @return the mqwihVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqwihVersion1Reference() {
		return mqwihVersion1.getReference();
	}

	/**
	 * Getter for mqwihVersion1 attribute.
	 * @return mqwihVersion1 attribute
	 */
	public int getMqwihVersion1() {
		return mqwihVersion1.getValue();
	}

	/**
	 * Setter for mqwihVersion1 attribute.
	 * @param mqwihVersion1 the new value of mqwihVersion1
	 */
	public void setMqwihVersion1(int mqwihVersion1) {
		this.mqwihVersion1.setValue(mqwihVersion1);
	}
	/**
	 * Gets the reference for attribute mqwihCurrentVersion.
	 * @return the mqwihCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqwihCurrentVersionReference() {
		return mqwihCurrentVersion.getReference();
	}

	/**
	 * Getter for mqwihCurrentVersion attribute.
	 * @return mqwihCurrentVersion attribute
	 */
	public int getMqwihCurrentVersion() {
		return mqwihCurrentVersion.getValue();
	}

	/**
	 * Setter for mqwihCurrentVersion attribute.
	 * @param mqwihCurrentVersion the new value of mqwihCurrentVersion
	 */
	public void setMqwihCurrentVersion(int mqwihCurrentVersion) {
		this.mqwihCurrentVersion.setValue(mqwihCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqwihLength1.
	 * @return the mqwihLength1 attribute reference
	 */
	public ElementaryRangeReference getMqwihLength1Reference() {
		return mqwihLength1.getReference();
	}

	/**
	 * Getter for mqwihLength1 attribute.
	 * @return mqwihLength1 attribute
	 */
	public int getMqwihLength1() {
		return mqwihLength1.getValue();
	}

	/**
	 * Setter for mqwihLength1 attribute.
	 * @param mqwihLength1 the new value of mqwihLength1
	 */
	public void setMqwihLength1(int mqwihLength1) {
		this.mqwihLength1.setValue(mqwihLength1);
	}
	/**
	 * Gets the reference for attribute mqwihCurrentLength.
	 * @return the mqwihCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqwihCurrentLengthReference() {
		return mqwihCurrentLength.getReference();
	}

	/**
	 * Getter for mqwihCurrentLength attribute.
	 * @return mqwihCurrentLength attribute
	 */
	public int getMqwihCurrentLength() {
		return mqwihCurrentLength.getValue();
	}

	/**
	 * Setter for mqwihCurrentLength attribute.
	 * @param mqwihCurrentLength the new value of mqwihCurrentLength
	 */
	public void setMqwihCurrentLength(int mqwihCurrentLength) {
		this.mqwihCurrentLength.setValue(mqwihCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqwihNone.
	 * @return the mqwihNone attribute reference
	 */
	public ElementaryRangeReference getMqwihNoneReference() {
		return mqwihNone.getReference();
	}

	/**
	 * Getter for mqwihNone attribute.
	 * @return mqwihNone attribute
	 */
	public int getMqwihNone() {
		return mqwihNone.getValue();
	}

	/**
	 * Setter for mqwihNone attribute.
	 * @param mqwihNone the new value of mqwihNone
	 */
	public void setMqwihNone(int mqwihNone) {
		this.mqwihNone.setValue(mqwihNone);
	}
}
