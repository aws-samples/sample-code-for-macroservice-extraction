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
 * Data simplifier entity MqmConstants.
<pre>
 * 
 * Legacy Documentation:<br>
 *  * Ver:2 **<br>
 *  ****************************************************************<br>
 *  *  End of CMQMDV                                               *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'mqairStrucId' field, <br>
 *  ****************************************************************<br>
 *  *                                                              *<br>
 *  *                      IBM MQ for Generic                      *<br>
 *  *                                                              *<br>
 *  *  FILE NAME:      CMQV                                        *<br>
 *  *                                                              *<br>
 *  *  DESCRIPTION:    Declarations for Main MQI                   *<br>
 *  *                                                              *<br>
 *  ****************************************************************<br>
 *  *  <copyright                                                  *<br>
 *  *  notice="lm-source-program"                                  *<br>
 *  *  pids="5724-H72,5655-R36,5724-L26"                           *<br>
 *  *  years="1993,2020"                                           *<br>
 *  *  crc="1616507131" >                                          *<br>
 *  *  Licensed Materials - Property of IBM                        *<br>
 *  *                                                              *<br>
 *  *  5724-H72                                                    *<br>
 *  *                                                              *<br>
 *  *  (C) Copyright IBM Corp. 1993, 2020 All Rights Reserved.     *<br>
 *  *                                                              *<br>
 *  *  US Government Users Restricted Rights - Use, duplication or *<br>
 *  *  disclosure restricted by GSA ADP Schedule Contract with     *<br>
 *  *  IBM Corp.                                                   *<br>
 *  *  </copyright>                                                *<br>
 *  ****************************************************************<br>
 *  *                                                              *<br>
 *  *  FUNCTION:       This file declares the functions,           *<br>
 *  *                  structures and named constants for the      *<br>
 *  *                  main MQI.                                   *<br>
 *  *                                                              *<br>
 *  *  PROCESSOR:      COBOL                                       *<br>
 *  *                                                              *<br>
 *  ****************************************************************<br>
 *  ****************************************************************<br>
 *  * <BEGIN_BUILDINFO>                                            *<br>
 *  * Generated on:  18/03/20 11:28                                *<br>
 *  * Build Level:   p915-L200318.DE                               *<br>
 *  * Build Type:    Production                                    *<br>
 *  * Pointer Size:  32 Bit                                        *<br>
 *  * Source File:                                                 *<br>
 *  * CMQV                                                         *<br>
 *  * <END_BUILDINFO>                                              *<br>
 *  ****************************************************************<br>
 *  ****************************************************************<br>
 *  *  Values Related to MQAIR Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqairVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqairVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqairCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqairLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqairLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqairCurrentLength' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqmConstants extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *                                                              *
	 * *                      IBM MQ for Generic                      *
	 * *                                                              *
	 * *  FILE NAME:      CMQV                                        *
	 * *                                                              *
	 * *  DESCRIPTION:    Declarations for Main MQI                   *
	 * *                                                              *
	 * ****************************************************************
	 * *  <copyright                                                  *
	 * *  notice="lm-source-program"                                  *
	 * *  pids="5724-H72,5655-R36,5724-L26"                           *
	 * *  years="1993,2020"                                           *
	 * *  crc="1616507131" >                                          *
	 * *  Licensed Materials - Property of IBM                        *
	 * *                                                              *
	 * *  5724-H72                                                    *
	 * *                                                              *
	 * *  (C) Copyright IBM Corp. 1993, 2020 All Rights Reserved.     *
	 * *                                                              *
	 * *  US Government Users Restricted Rights - Use, duplication or *
	 * *  disclosure restricted by GSA ADP Schedule Contract with     *
	 * *  IBM Corp.                                                   *
	 * *  </copyright>                                                *
	 * ****************************************************************
	 * *                                                              *
	 * *  FUNCTION:       This file declares the functions,           *
	 * *                  structures and named constants for the      *
	 * *                  main MQI.                                   *
	 * *                                                              *
	 * *  PROCESSOR:      COBOL                                       *
	 * *                                                              *
	 * ****************************************************************
	 * ****************************************************************
	 * * <BEGIN_BUILDINFO>                                            *
	 * * Generated on:  18/03/20 11:28                                *
	 * * Build Level:   p915-L200318.DE                               *
	 * * Build Type:    Production                                    *
	 * * Pointer Size:  32 Bit                                        *
	 * * Source File:                                                 *
	 * * CMQV                                                         *
	 * * <END_BUILDINFO>                                              *
	 * ****************************************************************
	 * ****************************************************************
	 * *  Values Related to MQAIR Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqairStrucId = new Elementary(root,new AlphanumericType(4),"AIR ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqairVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqairVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqairCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqairLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("320"));
	private final Elementary mqairLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("576"));
	private final Elementary mqairCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("576"));
	
	/**
	 * Instantiate a new MqmConstants with a default record.
	 * @param configuration the configuration
	 */
	public MqmConstants(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqmConstants bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqmConstants(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqairStrucId.
	 * @return the mqairStrucId attribute reference
	 */
	public ElementaryRangeReference getMqairStrucIdReference() {
		return mqairStrucId.getReference();
	}

	/**
	 * Getter for mqairStrucId attribute.
	 * @return mqairStrucId attribute
	 */
	public String getMqairStrucId() {
		return mqairStrucId.getValue();
	}

	/**
	 * Setter for mqairStrucId attribute.
	 * @param mqairStrucId the new value of mqairStrucId
	 */
	public void setMqairStrucId(String mqairStrucId) {
		this.mqairStrucId.setValue(mqairStrucId);
	}
	/**
	 * Gets the reference for attribute mqairVersion1.
	 * @return the mqairVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqairVersion1Reference() {
		return mqairVersion1.getReference();
	}

	/**
	 * Getter for mqairVersion1 attribute.
	 * @return mqairVersion1 attribute
	 */
	public int getMqairVersion1() {
		return mqairVersion1.getValue();
	}

	/**
	 * Setter for mqairVersion1 attribute.
	 * @param mqairVersion1 the new value of mqairVersion1
	 */
	public void setMqairVersion1(int mqairVersion1) {
		this.mqairVersion1.setValue(mqairVersion1);
	}
	/**
	 * Gets the reference for attribute mqairVersion2.
	 * @return the mqairVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqairVersion2Reference() {
		return mqairVersion2.getReference();
	}

	/**
	 * Getter for mqairVersion2 attribute.
	 * @return mqairVersion2 attribute
	 */
	public int getMqairVersion2() {
		return mqairVersion2.getValue();
	}

	/**
	 * Setter for mqairVersion2 attribute.
	 * @param mqairVersion2 the new value of mqairVersion2
	 */
	public void setMqairVersion2(int mqairVersion2) {
		this.mqairVersion2.setValue(mqairVersion2);
	}
	/**
	 * Gets the reference for attribute mqairCurrentVersion.
	 * @return the mqairCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqairCurrentVersionReference() {
		return mqairCurrentVersion.getReference();
	}

	/**
	 * Getter for mqairCurrentVersion attribute.
	 * @return mqairCurrentVersion attribute
	 */
	public int getMqairCurrentVersion() {
		return mqairCurrentVersion.getValue();
	}

	/**
	 * Setter for mqairCurrentVersion attribute.
	 * @param mqairCurrentVersion the new value of mqairCurrentVersion
	 */
	public void setMqairCurrentVersion(int mqairCurrentVersion) {
		this.mqairCurrentVersion.setValue(mqairCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqairLength1.
	 * @return the mqairLength1 attribute reference
	 */
	public ElementaryRangeReference getMqairLength1Reference() {
		return mqairLength1.getReference();
	}

	/**
	 * Getter for mqairLength1 attribute.
	 * @return mqairLength1 attribute
	 */
	public int getMqairLength1() {
		return mqairLength1.getValue();
	}

	/**
	 * Setter for mqairLength1 attribute.
	 * @param mqairLength1 the new value of mqairLength1
	 */
	public void setMqairLength1(int mqairLength1) {
		this.mqairLength1.setValue(mqairLength1);
	}
	/**
	 * Gets the reference for attribute mqairLength2.
	 * @return the mqairLength2 attribute reference
	 */
	public ElementaryRangeReference getMqairLength2Reference() {
		return mqairLength2.getReference();
	}

	/**
	 * Getter for mqairLength2 attribute.
	 * @return mqairLength2 attribute
	 */
	public int getMqairLength2() {
		return mqairLength2.getValue();
	}

	/**
	 * Setter for mqairLength2 attribute.
	 * @param mqairLength2 the new value of mqairLength2
	 */
	public void setMqairLength2(int mqairLength2) {
		this.mqairLength2.setValue(mqairLength2);
	}
	/**
	 * Gets the reference for attribute mqairCurrentLength.
	 * @return the mqairCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqairCurrentLengthReference() {
		return mqairCurrentLength.getReference();
	}

	/**
	 * Getter for mqairCurrentLength attribute.
	 * @return mqairCurrentLength attribute
	 */
	public int getMqairCurrentLength() {
		return mqairCurrentLength.getValue();
	}

	/**
	 * Setter for mqairCurrentLength attribute.
	 * @param mqairCurrentLength the new value of mqairCurrentLength
	 */
	public void setMqairCurrentLength(int mqairCurrentLength) {
		this.mqairCurrentLength.setValue(mqairCurrentLength);
	}
}
