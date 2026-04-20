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
 * Data simplifier entity CmqvMqdmpo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqdmpoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQDMPO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqdmpoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqdmpoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqdmpoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqdmpoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqdmpoDelFirst' field, <br>
 *  * Delete Message Property Options<br></p>
 * 
 * <p>About 'mqdmpoDelPropUnderCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqdmpoNone' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqdmpo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQDMPO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqdmpoStrucId = new Elementary(root,new AlphanumericType(4),"DMPO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqdmpoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdmpoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqdmpoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqdmpoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	
	/**
	 * * Delete Message Property Options
	 */
	private final Elementary mqdmpoDelFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqdmpoDelPropUnderCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdmpoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqdmpo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqdmpo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqdmpo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqdmpo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqdmpoStrucId.
	 * @return the mqdmpoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqdmpoStrucIdReference() {
		return mqdmpoStrucId.getReference();
	}

	/**
	 * Getter for mqdmpoStrucId attribute.
	 * @return mqdmpoStrucId attribute
	 */
	public String getMqdmpoStrucId() {
		return mqdmpoStrucId.getValue();
	}

	/**
	 * Setter for mqdmpoStrucId attribute.
	 * @param mqdmpoStrucId the new value of mqdmpoStrucId
	 */
	public void setMqdmpoStrucId(String mqdmpoStrucId) {
		this.mqdmpoStrucId.setValue(mqdmpoStrucId);
	}
	/**
	 * Gets the reference for attribute mqdmpoVersion1.
	 * @return the mqdmpoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqdmpoVersion1Reference() {
		return mqdmpoVersion1.getReference();
	}

	/**
	 * Getter for mqdmpoVersion1 attribute.
	 * @return mqdmpoVersion1 attribute
	 */
	public int getMqdmpoVersion1() {
		return mqdmpoVersion1.getValue();
	}

	/**
	 * Setter for mqdmpoVersion1 attribute.
	 * @param mqdmpoVersion1 the new value of mqdmpoVersion1
	 */
	public void setMqdmpoVersion1(int mqdmpoVersion1) {
		this.mqdmpoVersion1.setValue(mqdmpoVersion1);
	}
	/**
	 * Gets the reference for attribute mqdmpoCurrentVersion.
	 * @return the mqdmpoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqdmpoCurrentVersionReference() {
		return mqdmpoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqdmpoCurrentVersion attribute.
	 * @return mqdmpoCurrentVersion attribute
	 */
	public int getMqdmpoCurrentVersion() {
		return mqdmpoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqdmpoCurrentVersion attribute.
	 * @param mqdmpoCurrentVersion the new value of mqdmpoCurrentVersion
	 */
	public void setMqdmpoCurrentVersion(int mqdmpoCurrentVersion) {
		this.mqdmpoCurrentVersion.setValue(mqdmpoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqdmpoLength1.
	 * @return the mqdmpoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqdmpoLength1Reference() {
		return mqdmpoLength1.getReference();
	}

	/**
	 * Getter for mqdmpoLength1 attribute.
	 * @return mqdmpoLength1 attribute
	 */
	public int getMqdmpoLength1() {
		return mqdmpoLength1.getValue();
	}

	/**
	 * Setter for mqdmpoLength1 attribute.
	 * @param mqdmpoLength1 the new value of mqdmpoLength1
	 */
	public void setMqdmpoLength1(int mqdmpoLength1) {
		this.mqdmpoLength1.setValue(mqdmpoLength1);
	}
	/**
	 * Gets the reference for attribute mqdmpoCurrentLength.
	 * @return the mqdmpoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqdmpoCurrentLengthReference() {
		return mqdmpoCurrentLength.getReference();
	}

	/**
	 * Getter for mqdmpoCurrentLength attribute.
	 * @return mqdmpoCurrentLength attribute
	 */
	public int getMqdmpoCurrentLength() {
		return mqdmpoCurrentLength.getValue();
	}

	/**
	 * Setter for mqdmpoCurrentLength attribute.
	 * @param mqdmpoCurrentLength the new value of mqdmpoCurrentLength
	 */
	public void setMqdmpoCurrentLength(int mqdmpoCurrentLength) {
		this.mqdmpoCurrentLength.setValue(mqdmpoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqdmpoDelFirst.
	 * @return the mqdmpoDelFirst attribute reference
	 */
	public ElementaryRangeReference getMqdmpoDelFirstReference() {
		return mqdmpoDelFirst.getReference();
	}

	/**
	 * Getter for mqdmpoDelFirst attribute.
	 * @return mqdmpoDelFirst attribute
	 */
	public int getMqdmpoDelFirst() {
		return mqdmpoDelFirst.getValue();
	}

	/**
	 * Setter for mqdmpoDelFirst attribute.
	 * @param mqdmpoDelFirst the new value of mqdmpoDelFirst
	 */
	public void setMqdmpoDelFirst(int mqdmpoDelFirst) {
		this.mqdmpoDelFirst.setValue(mqdmpoDelFirst);
	}
	/**
	 * Gets the reference for attribute mqdmpoDelPropUnderCursor.
	 * @return the mqdmpoDelPropUnderCursor attribute reference
	 */
	public ElementaryRangeReference getMqdmpoDelPropUnderCursorReference() {
		return mqdmpoDelPropUnderCursor.getReference();
	}

	/**
	 * Getter for mqdmpoDelPropUnderCursor attribute.
	 * @return mqdmpoDelPropUnderCursor attribute
	 */
	public int getMqdmpoDelPropUnderCursor() {
		return mqdmpoDelPropUnderCursor.getValue();
	}

	/**
	 * Setter for mqdmpoDelPropUnderCursor attribute.
	 * @param mqdmpoDelPropUnderCursor the new value of mqdmpoDelPropUnderCursor
	 */
	public void setMqdmpoDelPropUnderCursor(int mqdmpoDelPropUnderCursor) {
		this.mqdmpoDelPropUnderCursor.setValue(mqdmpoDelPropUnderCursor);
	}
	/**
	 * Gets the reference for attribute mqdmpoNone.
	 * @return the mqdmpoNone attribute reference
	 */
	public ElementaryRangeReference getMqdmpoNoneReference() {
		return mqdmpoNone.getReference();
	}

	/**
	 * Getter for mqdmpoNone attribute.
	 * @return mqdmpoNone attribute
	 */
	public int getMqdmpoNone() {
		return mqdmpoNone.getValue();
	}

	/**
	 * Setter for mqdmpoNone attribute.
	 * @param mqdmpoNone the new value of mqdmpoNone
	 */
	public void setMqdmpoNone(int mqdmpoNone) {
		this.mqdmpoNone.setValue(mqdmpoNone);
	}
}
