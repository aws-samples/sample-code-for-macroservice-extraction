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
 * Data simplifier entity CmqvMqdh.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqdhStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQDH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqdhVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqdhCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqdhLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqdhCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqdhfNewMsgIds' field, <br>
 *  * Flags<br></p>
 * 
 * <p>About 'mqdhfNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqdh extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQDH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqdhStrucId = new Elementary(root,new AlphanumericType(4),"DH  ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqdhVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdhCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqdhLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqdhCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqdhfNewMsgIds = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdhfNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqdh with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqdh(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqdh bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqdh(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqdhStrucId.
	 * @return the mqdhStrucId attribute reference
	 */
	public ElementaryRangeReference getMqdhStrucIdReference() {
		return mqdhStrucId.getReference();
	}

	/**
	 * Getter for mqdhStrucId attribute.
	 * @return mqdhStrucId attribute
	 */
	public String getMqdhStrucId() {
		return mqdhStrucId.getValue();
	}

	/**
	 * Setter for mqdhStrucId attribute.
	 * @param mqdhStrucId the new value of mqdhStrucId
	 */
	public void setMqdhStrucId(String mqdhStrucId) {
		this.mqdhStrucId.setValue(mqdhStrucId);
	}
	/**
	 * Gets the reference for attribute mqdhVersion1.
	 * @return the mqdhVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqdhVersion1Reference() {
		return mqdhVersion1.getReference();
	}

	/**
	 * Getter for mqdhVersion1 attribute.
	 * @return mqdhVersion1 attribute
	 */
	public int getMqdhVersion1() {
		return mqdhVersion1.getValue();
	}

	/**
	 * Setter for mqdhVersion1 attribute.
	 * @param mqdhVersion1 the new value of mqdhVersion1
	 */
	public void setMqdhVersion1(int mqdhVersion1) {
		this.mqdhVersion1.setValue(mqdhVersion1);
	}
	/**
	 * Gets the reference for attribute mqdhCurrentVersion.
	 * @return the mqdhCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqdhCurrentVersionReference() {
		return mqdhCurrentVersion.getReference();
	}

	/**
	 * Getter for mqdhCurrentVersion attribute.
	 * @return mqdhCurrentVersion attribute
	 */
	public int getMqdhCurrentVersion() {
		return mqdhCurrentVersion.getValue();
	}

	/**
	 * Setter for mqdhCurrentVersion attribute.
	 * @param mqdhCurrentVersion the new value of mqdhCurrentVersion
	 */
	public void setMqdhCurrentVersion(int mqdhCurrentVersion) {
		this.mqdhCurrentVersion.setValue(mqdhCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqdhLength1.
	 * @return the mqdhLength1 attribute reference
	 */
	public ElementaryRangeReference getMqdhLength1Reference() {
		return mqdhLength1.getReference();
	}

	/**
	 * Getter for mqdhLength1 attribute.
	 * @return mqdhLength1 attribute
	 */
	public int getMqdhLength1() {
		return mqdhLength1.getValue();
	}

	/**
	 * Setter for mqdhLength1 attribute.
	 * @param mqdhLength1 the new value of mqdhLength1
	 */
	public void setMqdhLength1(int mqdhLength1) {
		this.mqdhLength1.setValue(mqdhLength1);
	}
	/**
	 * Gets the reference for attribute mqdhCurrentLength.
	 * @return the mqdhCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqdhCurrentLengthReference() {
		return mqdhCurrentLength.getReference();
	}

	/**
	 * Getter for mqdhCurrentLength attribute.
	 * @return mqdhCurrentLength attribute
	 */
	public int getMqdhCurrentLength() {
		return mqdhCurrentLength.getValue();
	}

	/**
	 * Setter for mqdhCurrentLength attribute.
	 * @param mqdhCurrentLength the new value of mqdhCurrentLength
	 */
	public void setMqdhCurrentLength(int mqdhCurrentLength) {
		this.mqdhCurrentLength.setValue(mqdhCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqdhfNewMsgIds.
	 * @return the mqdhfNewMsgIds attribute reference
	 */
	public ElementaryRangeReference getMqdhfNewMsgIdsReference() {
		return mqdhfNewMsgIds.getReference();
	}

	/**
	 * Getter for mqdhfNewMsgIds attribute.
	 * @return mqdhfNewMsgIds attribute
	 */
	public int getMqdhfNewMsgIds() {
		return mqdhfNewMsgIds.getValue();
	}

	/**
	 * Setter for mqdhfNewMsgIds attribute.
	 * @param mqdhfNewMsgIds the new value of mqdhfNewMsgIds
	 */
	public void setMqdhfNewMsgIds(int mqdhfNewMsgIds) {
		this.mqdhfNewMsgIds.setValue(mqdhfNewMsgIds);
	}
	/**
	 * Gets the reference for attribute mqdhfNone.
	 * @return the mqdhfNone attribute reference
	 */
	public ElementaryRangeReference getMqdhfNoneReference() {
		return mqdhfNone.getReference();
	}

	/**
	 * Getter for mqdhfNone attribute.
	 * @return mqdhfNone attribute
	 */
	public int getMqdhfNone() {
		return mqdhfNone.getValue();
	}

	/**
	 * Setter for mqdhfNone attribute.
	 * @param mqdhfNone the new value of mqdhfNone
	 */
	public void setMqdhfNone(int mqdhfNone) {
		this.mqdhfNone.setValue(mqdhfNone);
	}
}
