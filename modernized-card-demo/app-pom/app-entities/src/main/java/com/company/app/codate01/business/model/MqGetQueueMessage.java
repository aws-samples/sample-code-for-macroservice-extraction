package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MqGetQueueMessage.
<pre>
 * 
 * Legacy Documentation:<br>
 *  ****************************************************************<br>
 *  *  End of CMQV                                                 *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'mqtm' field, <br>uml entity: com.company.app.codate01.business.model.Mqtm
 * <br></p>
 * 
 * @see RecordEntity
 */
public class MqGetQueueMessage extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *                                                              *
	 * *                      IBM MQ for Generic                      *
	 * *                                                              *
	 * *  FILE NAME:      CMQTML                                      *
	 * *                                                              *
	 * *  DESCRIPTION:    MQTM Structure -- Trigger Message           *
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
	 * *  FUNCTION:       This file declares the structure MQTM,      *
	 * *                  which is used by the main MQI.              *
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
	 * * CMQTML                                                       *
	 * * <END_BUILDINFO>                                              *
	 * ****************************************************************
	 * * MQTM structure
	 */
	private final Group mqtm = new Group(root);
	
	/**
	 * * Structure identifier
	 */
	private final Elementary mqtmStrucid = new Elementary(mqtm,new AlphanumericType(4));
	
	/**
	 * * Structure version number
	 */
	private final Elementary mqtmVersion = new Elementary(mqtm,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * * Name of triggered queue
	 */
	private final Elementary mqtmQname = new Elementary(mqtm,new AlphanumericType(48));
	
	/**
	 * * Name of process object
	 */
	private final Elementary mqtmProcessname = new Elementary(mqtm,new AlphanumericType(48));
	
	/**
	 * * Trigger data
	 */
	private final Elementary mqtmTriggerdata = new Elementary(mqtm,new AlphanumericType(64));
	
	/**
	 * * Application type
	 */
	private final Elementary mqtmAppltype = new Elementary(mqtm,new BinaryType(9, 0, "STD", false, false, true));
	
	/**
	 * * Application identifier
	 */
	private final Elementary mqtmApplid = new Elementary(mqtm,new AlphanumericType(256));
	
	/**
	 * * Environment data
	 */
	private final Elementary mqtmEnvdata = new Elementary(mqtm,new AlphanumericType(128));
	
	/**
	 * * User data
	 */
	private final Elementary mqtmUserdata = new Elementary(mqtm,new AlphanumericType(128));
	
	/**
	 * Instantiate a new MqGetQueueMessage with a default record.
	 * @param configuration the configuration
	 */
	public MqGetQueueMessage(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqGetQueueMessage bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqGetQueueMessage(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute mqtm.
	 * @return the mqtm attribute reference
	 */
	public RangeReference getMqtmReference() {
		return mqtm.getReference();
	}	
				
	/**
	 * Setter for mqtm .
	 */
   	public void setMqtm(RangeReference reference) {
       	mqtm.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqtmStrucid.
	 * @return the mqtmStrucid attribute reference
	 */
	public ElementaryRangeReference getMqtmStrucidReference() {
		return mqtmStrucid.getReference();
	}

	/**
	 * Getter for mqtmStrucid attribute.
	 * @return mqtmStrucid attribute
	 */
	public String getMqtmStrucid() {
		return mqtmStrucid.getValue();
	}

	/**
	 * Setter for mqtmStrucid attribute.
	 * @param mqtmStrucid the new value of mqtmStrucid
	 */
	public void setMqtmStrucid(String mqtmStrucid) {
		this.mqtmStrucid.setValue(mqtmStrucid);
	}
	/**
	 * Gets the reference for attribute mqtmVersion.
	 * @return the mqtmVersion attribute reference
	 */
	public ElementaryRangeReference getMqtmVersionReference() {
		return mqtmVersion.getReference();
	}

	/**
	 * Getter for mqtmVersion attribute.
	 * @return mqtmVersion attribute
	 */
	public int getMqtmVersion() {
		return mqtmVersion.getValue();
	}

	/**
	 * Setter for mqtmVersion attribute.
	 * @param mqtmVersion the new value of mqtmVersion
	 */
	public void setMqtmVersion(int mqtmVersion) {
		this.mqtmVersion.setValue(mqtmVersion);
	}
	/**
	 * Gets the reference for attribute mqtmQname.
	 * @return the mqtmQname attribute reference
	 */
	public ElementaryRangeReference getMqtmQnameReference() {
		return mqtmQname.getReference();
	}

	/**
	 * Getter for mqtmQname attribute.
	 * @return mqtmQname attribute
	 */
	public String getMqtmQname() {
		return mqtmQname.getValue();
	}

	/**
	 * Setter for mqtmQname attribute.
	 * @param mqtmQname the new value of mqtmQname
	 */
	public void setMqtmQname(String mqtmQname) {
		this.mqtmQname.setValue(mqtmQname);
	}
	/**
	 * Gets the reference for attribute mqtmProcessname.
	 * @return the mqtmProcessname attribute reference
	 */
	public ElementaryRangeReference getMqtmProcessnameReference() {
		return mqtmProcessname.getReference();
	}

	/**
	 * Getter for mqtmProcessname attribute.
	 * @return mqtmProcessname attribute
	 */
	public String getMqtmProcessname() {
		return mqtmProcessname.getValue();
	}

	/**
	 * Setter for mqtmProcessname attribute.
	 * @param mqtmProcessname the new value of mqtmProcessname
	 */
	public void setMqtmProcessname(String mqtmProcessname) {
		this.mqtmProcessname.setValue(mqtmProcessname);
	}
	/**
	 * Gets the reference for attribute mqtmTriggerdata.
	 * @return the mqtmTriggerdata attribute reference
	 */
	public ElementaryRangeReference getMqtmTriggerdataReference() {
		return mqtmTriggerdata.getReference();
	}

	/**
	 * Getter for mqtmTriggerdata attribute.
	 * @return mqtmTriggerdata attribute
	 */
	public String getMqtmTriggerdata() {
		return mqtmTriggerdata.getValue();
	}

	/**
	 * Setter for mqtmTriggerdata attribute.
	 * @param mqtmTriggerdata the new value of mqtmTriggerdata
	 */
	public void setMqtmTriggerdata(String mqtmTriggerdata) {
		this.mqtmTriggerdata.setValue(mqtmTriggerdata);
	}
	/**
	 * Gets the reference for attribute mqtmAppltype.
	 * @return the mqtmAppltype attribute reference
	 */
	public ElementaryRangeReference getMqtmAppltypeReference() {
		return mqtmAppltype.getReference();
	}

	/**
	 * Getter for mqtmAppltype attribute.
	 * @return mqtmAppltype attribute
	 */
	public int getMqtmAppltype() {
		return mqtmAppltype.getValue();
	}

	/**
	 * Setter for mqtmAppltype attribute.
	 * @param mqtmAppltype the new value of mqtmAppltype
	 */
	public void setMqtmAppltype(int mqtmAppltype) {
		this.mqtmAppltype.setValue(mqtmAppltype);
	}
	/**
	 * Gets the reference for attribute mqtmApplid.
	 * @return the mqtmApplid attribute reference
	 */
	public ElementaryRangeReference getMqtmApplidReference() {
		return mqtmApplid.getReference();
	}

	/**
	 * Getter for mqtmApplid attribute.
	 * @return mqtmApplid attribute
	 */
	public String getMqtmApplid() {
		return mqtmApplid.getValue();
	}

	/**
	 * Setter for mqtmApplid attribute.
	 * @param mqtmApplid the new value of mqtmApplid
	 */
	public void setMqtmApplid(String mqtmApplid) {
		this.mqtmApplid.setValue(mqtmApplid);
	}
	/**
	 * Gets the reference for attribute mqtmEnvdata.
	 * @return the mqtmEnvdata attribute reference
	 */
	public ElementaryRangeReference getMqtmEnvdataReference() {
		return mqtmEnvdata.getReference();
	}

	/**
	 * Getter for mqtmEnvdata attribute.
	 * @return mqtmEnvdata attribute
	 */
	public String getMqtmEnvdata() {
		return mqtmEnvdata.getValue();
	}

	/**
	 * Setter for mqtmEnvdata attribute.
	 * @param mqtmEnvdata the new value of mqtmEnvdata
	 */
	public void setMqtmEnvdata(String mqtmEnvdata) {
		this.mqtmEnvdata.setValue(mqtmEnvdata);
	}
	/**
	 * Gets the reference for attribute mqtmUserdata.
	 * @return the mqtmUserdata attribute reference
	 */
	public ElementaryRangeReference getMqtmUserdataReference() {
		return mqtmUserdata.getReference();
	}

	/**
	 * Getter for mqtmUserdata attribute.
	 * @return mqtmUserdata attribute
	 */
	public String getMqtmUserdata() {
		return mqtmUserdata.getValue();
	}

	/**
	 * Setter for mqtmUserdata attribute.
	 * @param mqtmUserdata the new value of mqtmUserdata
	 */
	public void setMqtmUserdata(String mqtmUserdata) {
		this.mqtmUserdata.setValue(mqtmUserdata);
	}
}
