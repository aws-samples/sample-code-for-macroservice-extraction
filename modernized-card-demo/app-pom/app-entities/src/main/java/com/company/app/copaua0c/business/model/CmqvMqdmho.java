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
 * Data simplifier entity CmqvMqdmho.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqdmhoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQDMHO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqdmhoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqdmhoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqdmhoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqdmhoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqdmhoNone' field, <br>
 *  * Delete Message Handle Options<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqdmho extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQDMHO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqdmhoStrucId = new Elementary(root,new AlphanumericType(4),"DMHO");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqdmhoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdmhoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqdmhoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqdmhoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	
	/**
	 * * Delete Message Handle Options
	 */
	private final Elementary mqdmhoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqdmho with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqdmho(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqdmho bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqdmho(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqdmhoStrucId.
	 * @return the mqdmhoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqdmhoStrucIdReference() {
		return mqdmhoStrucId.getReference();
	}

	/**
	 * Getter for mqdmhoStrucId attribute.
	 * @return mqdmhoStrucId attribute
	 */
	public String getMqdmhoStrucId() {
		return mqdmhoStrucId.getValue();
	}

	/**
	 * Setter for mqdmhoStrucId attribute.
	 * @param mqdmhoStrucId the new value of mqdmhoStrucId
	 */
	public void setMqdmhoStrucId(String mqdmhoStrucId) {
		this.mqdmhoStrucId.setValue(mqdmhoStrucId);
	}
	/**
	 * Gets the reference for attribute mqdmhoVersion1.
	 * @return the mqdmhoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqdmhoVersion1Reference() {
		return mqdmhoVersion1.getReference();
	}

	/**
	 * Getter for mqdmhoVersion1 attribute.
	 * @return mqdmhoVersion1 attribute
	 */
	public int getMqdmhoVersion1() {
		return mqdmhoVersion1.getValue();
	}

	/**
	 * Setter for mqdmhoVersion1 attribute.
	 * @param mqdmhoVersion1 the new value of mqdmhoVersion1
	 */
	public void setMqdmhoVersion1(int mqdmhoVersion1) {
		this.mqdmhoVersion1.setValue(mqdmhoVersion1);
	}
	/**
	 * Gets the reference for attribute mqdmhoCurrentVersion.
	 * @return the mqdmhoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqdmhoCurrentVersionReference() {
		return mqdmhoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqdmhoCurrentVersion attribute.
	 * @return mqdmhoCurrentVersion attribute
	 */
	public int getMqdmhoCurrentVersion() {
		return mqdmhoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqdmhoCurrentVersion attribute.
	 * @param mqdmhoCurrentVersion the new value of mqdmhoCurrentVersion
	 */
	public void setMqdmhoCurrentVersion(int mqdmhoCurrentVersion) {
		this.mqdmhoCurrentVersion.setValue(mqdmhoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqdmhoLength1.
	 * @return the mqdmhoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqdmhoLength1Reference() {
		return mqdmhoLength1.getReference();
	}

	/**
	 * Getter for mqdmhoLength1 attribute.
	 * @return mqdmhoLength1 attribute
	 */
	public int getMqdmhoLength1() {
		return mqdmhoLength1.getValue();
	}

	/**
	 * Setter for mqdmhoLength1 attribute.
	 * @param mqdmhoLength1 the new value of mqdmhoLength1
	 */
	public void setMqdmhoLength1(int mqdmhoLength1) {
		this.mqdmhoLength1.setValue(mqdmhoLength1);
	}
	/**
	 * Gets the reference for attribute mqdmhoCurrentLength.
	 * @return the mqdmhoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqdmhoCurrentLengthReference() {
		return mqdmhoCurrentLength.getReference();
	}

	/**
	 * Getter for mqdmhoCurrentLength attribute.
	 * @return mqdmhoCurrentLength attribute
	 */
	public int getMqdmhoCurrentLength() {
		return mqdmhoCurrentLength.getValue();
	}

	/**
	 * Setter for mqdmhoCurrentLength attribute.
	 * @param mqdmhoCurrentLength the new value of mqdmhoCurrentLength
	 */
	public void setMqdmhoCurrentLength(int mqdmhoCurrentLength) {
		this.mqdmhoCurrentLength.setValue(mqdmhoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqdmhoNone.
	 * @return the mqdmhoNone attribute reference
	 */
	public ElementaryRangeReference getMqdmhoNoneReference() {
		return mqdmhoNone.getReference();
	}

	/**
	 * Getter for mqdmhoNone attribute.
	 * @return mqdmhoNone attribute
	 */
	public int getMqdmhoNone() {
		return mqdmhoNone.getValue();
	}

	/**
	 * Setter for mqdmhoNone attribute.
	 * @param mqdmhoNone the new value of mqdmhoNone
	 */
	public void setMqdmhoNone(int mqdmhoNone) {
		this.mqdmhoNone.setValue(mqdmhoNone);
	}
}
