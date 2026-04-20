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
 * Data simplifier entity CmqvMqdlh.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqdlhStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQDLH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqdlhVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqdlhCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqdlhLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqdlhCurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqdlh extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQDLH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqdlhStrucId = new Elementary(root,new AlphanumericType(4),"DLH ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqdlhVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdlhCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqdlhLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("172"));
	private final Elementary mqdlhCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("172"));
	
	/**
	 * Instantiate a new CmqvMqdlh with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqdlh(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqdlh bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqdlh(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqdlhStrucId.
	 * @return the mqdlhStrucId attribute reference
	 */
	public ElementaryRangeReference getMqdlhStrucIdReference() {
		return mqdlhStrucId.getReference();
	}

	/**
	 * Getter for mqdlhStrucId attribute.
	 * @return mqdlhStrucId attribute
	 */
	public String getMqdlhStrucId() {
		return mqdlhStrucId.getValue();
	}

	/**
	 * Setter for mqdlhStrucId attribute.
	 * @param mqdlhStrucId the new value of mqdlhStrucId
	 */
	public void setMqdlhStrucId(String mqdlhStrucId) {
		this.mqdlhStrucId.setValue(mqdlhStrucId);
	}
	/**
	 * Gets the reference for attribute mqdlhVersion1.
	 * @return the mqdlhVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqdlhVersion1Reference() {
		return mqdlhVersion1.getReference();
	}

	/**
	 * Getter for mqdlhVersion1 attribute.
	 * @return mqdlhVersion1 attribute
	 */
	public int getMqdlhVersion1() {
		return mqdlhVersion1.getValue();
	}

	/**
	 * Setter for mqdlhVersion1 attribute.
	 * @param mqdlhVersion1 the new value of mqdlhVersion1
	 */
	public void setMqdlhVersion1(int mqdlhVersion1) {
		this.mqdlhVersion1.setValue(mqdlhVersion1);
	}
	/**
	 * Gets the reference for attribute mqdlhCurrentVersion.
	 * @return the mqdlhCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqdlhCurrentVersionReference() {
		return mqdlhCurrentVersion.getReference();
	}

	/**
	 * Getter for mqdlhCurrentVersion attribute.
	 * @return mqdlhCurrentVersion attribute
	 */
	public int getMqdlhCurrentVersion() {
		return mqdlhCurrentVersion.getValue();
	}

	/**
	 * Setter for mqdlhCurrentVersion attribute.
	 * @param mqdlhCurrentVersion the new value of mqdlhCurrentVersion
	 */
	public void setMqdlhCurrentVersion(int mqdlhCurrentVersion) {
		this.mqdlhCurrentVersion.setValue(mqdlhCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqdlhLength1.
	 * @return the mqdlhLength1 attribute reference
	 */
	public ElementaryRangeReference getMqdlhLength1Reference() {
		return mqdlhLength1.getReference();
	}

	/**
	 * Getter for mqdlhLength1 attribute.
	 * @return mqdlhLength1 attribute
	 */
	public int getMqdlhLength1() {
		return mqdlhLength1.getValue();
	}

	/**
	 * Setter for mqdlhLength1 attribute.
	 * @param mqdlhLength1 the new value of mqdlhLength1
	 */
	public void setMqdlhLength1(int mqdlhLength1) {
		this.mqdlhLength1.setValue(mqdlhLength1);
	}
	/**
	 * Gets the reference for attribute mqdlhCurrentLength.
	 * @return the mqdlhCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqdlhCurrentLengthReference() {
		return mqdlhCurrentLength.getReference();
	}

	/**
	 * Getter for mqdlhCurrentLength attribute.
	 * @return mqdlhCurrentLength attribute
	 */
	public int getMqdlhCurrentLength() {
		return mqdlhCurrentLength.getValue();
	}

	/**
	 * Setter for mqdlhCurrentLength attribute.
	 * @param mqdlhCurrentLength the new value of mqdlhCurrentLength
	 */
	public void setMqdlhCurrentLength(int mqdlhCurrentLength) {
		this.mqdlhCurrentLength.setValue(mqdlhCurrentLength);
	}
}
