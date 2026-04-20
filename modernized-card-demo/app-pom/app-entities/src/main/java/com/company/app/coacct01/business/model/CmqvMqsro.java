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
 * Data simplifier entity CmqvMqsro.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqsroStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSRO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqsroVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqsroCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqsroLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqsroCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqsroNone' field, <br>
 *  * Subscription Request Options<br></p>
 * 
 * <p>About 'mqsroFailIfQuiescing' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqsro extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSRO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqsroStrucId = new Elementary(root,new AlphanumericType(4),"SRO ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqsroVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsroCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqsroLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqsroCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	
	/**
	 * * Subscription Request Options
	 */
	private final Elementary mqsroNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsroFailIfQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	
	/**
	 * Instantiate a new CmqvMqsro with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqsro(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqsro bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqsro(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqsroStrucId.
	 * @return the mqsroStrucId attribute reference
	 */
	public ElementaryRangeReference getMqsroStrucIdReference() {
		return mqsroStrucId.getReference();
	}

	/**
	 * Getter for mqsroStrucId attribute.
	 * @return mqsroStrucId attribute
	 */
	public String getMqsroStrucId() {
		return mqsroStrucId.getValue();
	}

	/**
	 * Setter for mqsroStrucId attribute.
	 * @param mqsroStrucId the new value of mqsroStrucId
	 */
	public void setMqsroStrucId(String mqsroStrucId) {
		this.mqsroStrucId.setValue(mqsroStrucId);
	}
	/**
	 * Gets the reference for attribute mqsroVersion1.
	 * @return the mqsroVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqsroVersion1Reference() {
		return mqsroVersion1.getReference();
	}

	/**
	 * Getter for mqsroVersion1 attribute.
	 * @return mqsroVersion1 attribute
	 */
	public int getMqsroVersion1() {
		return mqsroVersion1.getValue();
	}

	/**
	 * Setter for mqsroVersion1 attribute.
	 * @param mqsroVersion1 the new value of mqsroVersion1
	 */
	public void setMqsroVersion1(int mqsroVersion1) {
		this.mqsroVersion1.setValue(mqsroVersion1);
	}
	/**
	 * Gets the reference for attribute mqsroCurrentVersion.
	 * @return the mqsroCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqsroCurrentVersionReference() {
		return mqsroCurrentVersion.getReference();
	}

	/**
	 * Getter for mqsroCurrentVersion attribute.
	 * @return mqsroCurrentVersion attribute
	 */
	public int getMqsroCurrentVersion() {
		return mqsroCurrentVersion.getValue();
	}

	/**
	 * Setter for mqsroCurrentVersion attribute.
	 * @param mqsroCurrentVersion the new value of mqsroCurrentVersion
	 */
	public void setMqsroCurrentVersion(int mqsroCurrentVersion) {
		this.mqsroCurrentVersion.setValue(mqsroCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqsroLength1.
	 * @return the mqsroLength1 attribute reference
	 */
	public ElementaryRangeReference getMqsroLength1Reference() {
		return mqsroLength1.getReference();
	}

	/**
	 * Getter for mqsroLength1 attribute.
	 * @return mqsroLength1 attribute
	 */
	public int getMqsroLength1() {
		return mqsroLength1.getValue();
	}

	/**
	 * Setter for mqsroLength1 attribute.
	 * @param mqsroLength1 the new value of mqsroLength1
	 */
	public void setMqsroLength1(int mqsroLength1) {
		this.mqsroLength1.setValue(mqsroLength1);
	}
	/**
	 * Gets the reference for attribute mqsroCurrentLength.
	 * @return the mqsroCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqsroCurrentLengthReference() {
		return mqsroCurrentLength.getReference();
	}

	/**
	 * Getter for mqsroCurrentLength attribute.
	 * @return mqsroCurrentLength attribute
	 */
	public int getMqsroCurrentLength() {
		return mqsroCurrentLength.getValue();
	}

	/**
	 * Setter for mqsroCurrentLength attribute.
	 * @param mqsroCurrentLength the new value of mqsroCurrentLength
	 */
	public void setMqsroCurrentLength(int mqsroCurrentLength) {
		this.mqsroCurrentLength.setValue(mqsroCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqsroNone.
	 * @return the mqsroNone attribute reference
	 */
	public ElementaryRangeReference getMqsroNoneReference() {
		return mqsroNone.getReference();
	}

	/**
	 * Getter for mqsroNone attribute.
	 * @return mqsroNone attribute
	 */
	public int getMqsroNone() {
		return mqsroNone.getValue();
	}

	/**
	 * Setter for mqsroNone attribute.
	 * @param mqsroNone the new value of mqsroNone
	 */
	public void setMqsroNone(int mqsroNone) {
		this.mqsroNone.setValue(mqsroNone);
	}
	/**
	 * Gets the reference for attribute mqsroFailIfQuiescing.
	 * @return the mqsroFailIfQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqsroFailIfQuiescingReference() {
		return mqsroFailIfQuiescing.getReference();
	}

	/**
	 * Getter for mqsroFailIfQuiescing attribute.
	 * @return mqsroFailIfQuiescing attribute
	 */
	public int getMqsroFailIfQuiescing() {
		return mqsroFailIfQuiescing.getValue();
	}

	/**
	 * Setter for mqsroFailIfQuiescing attribute.
	 * @param mqsroFailIfQuiescing the new value of mqsroFailIfQuiescing
	 */
	public void setMqsroFailIfQuiescing(int mqsroFailIfQuiescing) {
		this.mqsroFailIfQuiescing.setValue(mqsroFailIfQuiescing);
	}
}
