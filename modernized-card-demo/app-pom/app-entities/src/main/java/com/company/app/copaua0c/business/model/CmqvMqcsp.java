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
 * Data simplifier entity CmqvMqcsp.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqcspStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCSP Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqcspVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqcspCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcspLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqcspCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqcspAuthNone' field, <br>
 *  * Authentication Types<br></p>
 * 
 * <p>About 'mqcspAuthUserIdAndPwd' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqcsp extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCSP Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqcspStrucId = new Elementary(root,new AlphanumericType(4),"CSP ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqcspVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcspCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqcspLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqcspCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	
	/**
	 * * Authentication Types
	 */
	private final Elementary mqcspAuthNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcspAuthUserIdAndPwd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * Instantiate a new CmqvMqcsp with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqcsp(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqcsp bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqcsp(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqcspStrucId.
	 * @return the mqcspStrucId attribute reference
	 */
	public ElementaryRangeReference getMqcspStrucIdReference() {
		return mqcspStrucId.getReference();
	}

	/**
	 * Getter for mqcspStrucId attribute.
	 * @return mqcspStrucId attribute
	 */
	public String getMqcspStrucId() {
		return mqcspStrucId.getValue();
	}

	/**
	 * Setter for mqcspStrucId attribute.
	 * @param mqcspStrucId the new value of mqcspStrucId
	 */
	public void setMqcspStrucId(String mqcspStrucId) {
		this.mqcspStrucId.setValue(mqcspStrucId);
	}
	/**
	 * Gets the reference for attribute mqcspVersion1.
	 * @return the mqcspVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqcspVersion1Reference() {
		return mqcspVersion1.getReference();
	}

	/**
	 * Getter for mqcspVersion1 attribute.
	 * @return mqcspVersion1 attribute
	 */
	public int getMqcspVersion1() {
		return mqcspVersion1.getValue();
	}

	/**
	 * Setter for mqcspVersion1 attribute.
	 * @param mqcspVersion1 the new value of mqcspVersion1
	 */
	public void setMqcspVersion1(int mqcspVersion1) {
		this.mqcspVersion1.setValue(mqcspVersion1);
	}
	/**
	 * Gets the reference for attribute mqcspCurrentVersion.
	 * @return the mqcspCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqcspCurrentVersionReference() {
		return mqcspCurrentVersion.getReference();
	}

	/**
	 * Getter for mqcspCurrentVersion attribute.
	 * @return mqcspCurrentVersion attribute
	 */
	public int getMqcspCurrentVersion() {
		return mqcspCurrentVersion.getValue();
	}

	/**
	 * Setter for mqcspCurrentVersion attribute.
	 * @param mqcspCurrentVersion the new value of mqcspCurrentVersion
	 */
	public void setMqcspCurrentVersion(int mqcspCurrentVersion) {
		this.mqcspCurrentVersion.setValue(mqcspCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqcspLength1.
	 * @return the mqcspLength1 attribute reference
	 */
	public ElementaryRangeReference getMqcspLength1Reference() {
		return mqcspLength1.getReference();
	}

	/**
	 * Getter for mqcspLength1 attribute.
	 * @return mqcspLength1 attribute
	 */
	public int getMqcspLength1() {
		return mqcspLength1.getValue();
	}

	/**
	 * Setter for mqcspLength1 attribute.
	 * @param mqcspLength1 the new value of mqcspLength1
	 */
	public void setMqcspLength1(int mqcspLength1) {
		this.mqcspLength1.setValue(mqcspLength1);
	}
	/**
	 * Gets the reference for attribute mqcspCurrentLength.
	 * @return the mqcspCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqcspCurrentLengthReference() {
		return mqcspCurrentLength.getReference();
	}

	/**
	 * Getter for mqcspCurrentLength attribute.
	 * @return mqcspCurrentLength attribute
	 */
	public int getMqcspCurrentLength() {
		return mqcspCurrentLength.getValue();
	}

	/**
	 * Setter for mqcspCurrentLength attribute.
	 * @param mqcspCurrentLength the new value of mqcspCurrentLength
	 */
	public void setMqcspCurrentLength(int mqcspCurrentLength) {
		this.mqcspCurrentLength.setValue(mqcspCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqcspAuthNone.
	 * @return the mqcspAuthNone attribute reference
	 */
	public ElementaryRangeReference getMqcspAuthNoneReference() {
		return mqcspAuthNone.getReference();
	}

	/**
	 * Getter for mqcspAuthNone attribute.
	 * @return mqcspAuthNone attribute
	 */
	public int getMqcspAuthNone() {
		return mqcspAuthNone.getValue();
	}

	/**
	 * Setter for mqcspAuthNone attribute.
	 * @param mqcspAuthNone the new value of mqcspAuthNone
	 */
	public void setMqcspAuthNone(int mqcspAuthNone) {
		this.mqcspAuthNone.setValue(mqcspAuthNone);
	}
	/**
	 * Gets the reference for attribute mqcspAuthUserIdAndPwd.
	 * @return the mqcspAuthUserIdAndPwd attribute reference
	 */
	public ElementaryRangeReference getMqcspAuthUserIdAndPwdReference() {
		return mqcspAuthUserIdAndPwd.getReference();
	}

	/**
	 * Getter for mqcspAuthUserIdAndPwd attribute.
	 * @return mqcspAuthUserIdAndPwd attribute
	 */
	public int getMqcspAuthUserIdAndPwd() {
		return mqcspAuthUserIdAndPwd.getValue();
	}

	/**
	 * Setter for mqcspAuthUserIdAndPwd attribute.
	 * @param mqcspAuthUserIdAndPwd the new value of mqcspAuthUserIdAndPwd
	 */
	public void setMqcspAuthUserIdAndPwd(int mqcspAuthUserIdAndPwd) {
		this.mqcspAuthUserIdAndPwd.setValue(mqcspAuthUserIdAndPwd);
	}
}
