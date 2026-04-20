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
 * Data simplifier entity CmqvMqtmc.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqtmcStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQTMC2 Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqtmc2Length1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqtmc2Length2' field, <br>
 * </p>
 * 
 * <p>About 'mqtmc2CurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqtmcVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqtmcVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqtmcCurrentVersion' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqtmc extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQTMC2 Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqtmcStrucId = new Elementary(root,new AlphanumericType(4),"TMC ");
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqtmc2Length1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("684"));
	private final Elementary mqtmc2Length2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("732"));
	private final Elementary mqtmc2CurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("732"));
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqtmcVersion1 = new Elementary(root,new AlphanumericType(4),"   1");
	private final Elementary mqtmcVersion2 = new Elementary(root,new AlphanumericType(4),"   2");
	private final Elementary mqtmcCurrentVersion = new Elementary(root,new AlphanumericType(4),"   2");
	
	/**
	 * Instantiate a new CmqvMqtmc with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqtmc(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqtmc bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqtmc(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqtmcStrucId.
	 * @return the mqtmcStrucId attribute reference
	 */
	public ElementaryRangeReference getMqtmcStrucIdReference() {
		return mqtmcStrucId.getReference();
	}

	/**
	 * Getter for mqtmcStrucId attribute.
	 * @return mqtmcStrucId attribute
	 */
	public String getMqtmcStrucId() {
		return mqtmcStrucId.getValue();
	}

	/**
	 * Setter for mqtmcStrucId attribute.
	 * @param mqtmcStrucId the new value of mqtmcStrucId
	 */
	public void setMqtmcStrucId(String mqtmcStrucId) {
		this.mqtmcStrucId.setValue(mqtmcStrucId);
	}
	/**
	 * Gets the reference for attribute mqtmc2Length1.
	 * @return the mqtmc2Length1 attribute reference
	 */
	public ElementaryRangeReference getMqtmc2Length1Reference() {
		return mqtmc2Length1.getReference();
	}

	/**
	 * Getter for mqtmc2Length1 attribute.
	 * @return mqtmc2Length1 attribute
	 */
	public int getMqtmc2Length1() {
		return mqtmc2Length1.getValue();
	}

	/**
	 * Setter for mqtmc2Length1 attribute.
	 * @param mqtmc2Length1 the new value of mqtmc2Length1
	 */
	public void setMqtmc2Length1(int mqtmc2Length1) {
		this.mqtmc2Length1.setValue(mqtmc2Length1);
	}
	/**
	 * Gets the reference for attribute mqtmc2Length2.
	 * @return the mqtmc2Length2 attribute reference
	 */
	public ElementaryRangeReference getMqtmc2Length2Reference() {
		return mqtmc2Length2.getReference();
	}

	/**
	 * Getter for mqtmc2Length2 attribute.
	 * @return mqtmc2Length2 attribute
	 */
	public int getMqtmc2Length2() {
		return mqtmc2Length2.getValue();
	}

	/**
	 * Setter for mqtmc2Length2 attribute.
	 * @param mqtmc2Length2 the new value of mqtmc2Length2
	 */
	public void setMqtmc2Length2(int mqtmc2Length2) {
		this.mqtmc2Length2.setValue(mqtmc2Length2);
	}
	/**
	 * Gets the reference for attribute mqtmc2CurrentLength.
	 * @return the mqtmc2CurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqtmc2CurrentLengthReference() {
		return mqtmc2CurrentLength.getReference();
	}

	/**
	 * Getter for mqtmc2CurrentLength attribute.
	 * @return mqtmc2CurrentLength attribute
	 */
	public int getMqtmc2CurrentLength() {
		return mqtmc2CurrentLength.getValue();
	}

	/**
	 * Setter for mqtmc2CurrentLength attribute.
	 * @param mqtmc2CurrentLength the new value of mqtmc2CurrentLength
	 */
	public void setMqtmc2CurrentLength(int mqtmc2CurrentLength) {
		this.mqtmc2CurrentLength.setValue(mqtmc2CurrentLength);
	}
	/**
	 * Gets the reference for attribute mqtmcVersion1.
	 * @return the mqtmcVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqtmcVersion1Reference() {
		return mqtmcVersion1.getReference();
	}

	/**
	 * Getter for mqtmcVersion1 attribute.
	 * @return mqtmcVersion1 attribute
	 */
	public String getMqtmcVersion1() {
		return mqtmcVersion1.getValue();
	}

	/**
	 * Setter for mqtmcVersion1 attribute.
	 * @param mqtmcVersion1 the new value of mqtmcVersion1
	 */
	public void setMqtmcVersion1(String mqtmcVersion1) {
		this.mqtmcVersion1.setValue(mqtmcVersion1);
	}
	/**
	 * Gets the reference for attribute mqtmcVersion2.
	 * @return the mqtmcVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqtmcVersion2Reference() {
		return mqtmcVersion2.getReference();
	}

	/**
	 * Getter for mqtmcVersion2 attribute.
	 * @return mqtmcVersion2 attribute
	 */
	public String getMqtmcVersion2() {
		return mqtmcVersion2.getValue();
	}

	/**
	 * Setter for mqtmcVersion2 attribute.
	 * @param mqtmcVersion2 the new value of mqtmcVersion2
	 */
	public void setMqtmcVersion2(String mqtmcVersion2) {
		this.mqtmcVersion2.setValue(mqtmcVersion2);
	}
	/**
	 * Gets the reference for attribute mqtmcCurrentVersion.
	 * @return the mqtmcCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqtmcCurrentVersionReference() {
		return mqtmcCurrentVersion.getReference();
	}

	/**
	 * Getter for mqtmcCurrentVersion attribute.
	 * @return mqtmcCurrentVersion attribute
	 */
	public String getMqtmcCurrentVersion() {
		return mqtmcCurrentVersion.getValue();
	}

	/**
	 * Setter for mqtmcCurrentVersion attribute.
	 * @param mqtmcCurrentVersion the new value of mqtmcCurrentVersion
	 */
	public void setMqtmcCurrentVersion(String mqtmcCurrentVersion) {
		this.mqtmcCurrentVersion.setValue(mqtmcCurrentVersion);
	}
}
