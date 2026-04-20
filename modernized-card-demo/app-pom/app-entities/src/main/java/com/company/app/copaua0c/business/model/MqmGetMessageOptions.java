package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import java.math.BigDecimal;
/**
 * Data simplifier entity MqmGetMessageOptions.
<pre>
 * 
 * Legacy Documentation:<br>
 *  * Ver:3 **<br>
 *  ****************************************************************<br>
 *  *  End of CMQPMOV                                              *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'mqgmo' field, <br>uml entity: com.company.app.copaua0c.business.model.Mqgmo
 * <br></p>
 * 
 * @see RecordEntity
 */
public class MqmGetMessageOptions extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *                                                              *
	 * *                      IBM MQ for Generic                      *
	 * *                                                              *
	 * *  FILE NAME:      CMQGMOV                                     *
	 * *                                                              *
	 * *  DESCRIPTION:    MQGMO Structure -- Get Message Options      *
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
	 * *  FUNCTION:       This file declares the structure MQGMO,     *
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
	 * * CMQGMOV                                                      *
	 * * <END_BUILDINFO>                                              *
	 * ****************************************************************
	 * * MQGMO structure
	 */
	private final Group mqgmo = new Group(root);
	
	/**
	 * * Structure identifier
	 */
	private final Elementary mqgmoStrucid = new Elementary(mqgmo,new AlphanumericType(4),"GMO ");
	
	/**
	 * * Structure version number
	 */
	private final Elementary mqgmoVersion = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Options that control the action of MQGET
	 */
	private final Elementary mqgmoOptions = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Wait interval
	 */
	private final Elementary mqgmoWaitinterval = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Signal
	 */
	private final Elementary mqgmoSignal1 = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Signal identifier
	 */
	private final Elementary mqgmoSignal2 = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Resolved name of destination queue
	 */
	private final Elementary mqgmoResolvedqname = new Elementary(mqgmo,new AlphanumericType(48)," ");
	
	/**
	 * * Ver:1 **
	 * * Options controlling selection criteria used for MQGET
	 */
	private final Elementary mqgmoMatchoptions = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * Flag indicating whether message retrieved is in a group
	 */
	private final Elementary mqgmoGroupstatus = new Elementary(mqgmo,new AlphanumericType(1)," ");
	
	/**
	 * * Flag indicating whether message retrieved is a segment of a
	 * * logical message
	 */
	private final Elementary mqgmoSegmentstatus = new Elementary(mqgmo,new AlphanumericType(1)," ");
	
	/**
	 * * Flag indicating whether further segmentation is allowed for
	 * * the message retrieved
	 */
	private final Elementary mqgmoSegmentation = new Elementary(mqgmo,new AlphanumericType(1)," ");
	
	/**
	 * * Reserved
	 */
	private final Elementary mqgmoReserved1 = new Elementary(mqgmo,new AlphanumericType(1)," ");
	
	/**
	 * * Ver:2 **
	 * * Message token
	 */
	private final Elementary mqgmoMsgtoken = new Elementary(mqgmo,new AlphanumericType(16),Record.LOW_VALUES);
	
	/**
	 * * Length of message data returned (bytes)
	 */
	private final Elementary mqgmoReturnedlength = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Ver:3 **
	 * * Reserved
	 */
	private final Elementary mqgmoReserved2 = new Elementary(mqgmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Message handle
	 */
	private final Elementary mqgmoMsghandle = new Elementary(mqgmo,new BinaryType(18, 0, "STD", false, false, true),new BigDecimal("0"));
	
	/**
	 * Instantiate a new MqmGetMessageOptions with a default record.
	 * @param configuration the configuration
	 */
	public MqmGetMessageOptions(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqmGetMessageOptions bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqmGetMessageOptions(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute mqgmo.
	 * @return the mqgmo attribute reference
	 */
	public RangeReference getMqgmoReference() {
		return mqgmo.getReference();
	}	
				
	/**
	 * Setter for mqgmo .
	 */
   	public void setMqgmo(RangeReference reference) {
       	mqgmo.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqgmoStrucid.
	 * @return the mqgmoStrucid attribute reference
	 */
	public ElementaryRangeReference getMqgmoStrucidReference() {
		return mqgmoStrucid.getReference();
	}

	/**
	 * Getter for mqgmoStrucid attribute.
	 * @return mqgmoStrucid attribute
	 */
	public String getMqgmoStrucid() {
		return mqgmoStrucid.getValue();
	}

	/**
	 * Setter for mqgmoStrucid attribute.
	 * @param mqgmoStrucid the new value of mqgmoStrucid
	 */
	public void setMqgmoStrucid(String mqgmoStrucid) {
		this.mqgmoStrucid.setValue(mqgmoStrucid);
	}
	/**
	 * Gets the reference for attribute mqgmoVersion.
	 * @return the mqgmoVersion attribute reference
	 */
	public ElementaryRangeReference getMqgmoVersionReference() {
		return mqgmoVersion.getReference();
	}

	/**
	 * Getter for mqgmoVersion attribute.
	 * @return mqgmoVersion attribute
	 */
	public int getMqgmoVersion() {
		return mqgmoVersion.getValue();
	}

	/**
	 * Setter for mqgmoVersion attribute.
	 * @param mqgmoVersion the new value of mqgmoVersion
	 */
	public void setMqgmoVersion(int mqgmoVersion) {
		this.mqgmoVersion.setValue(mqgmoVersion);
	}
	/**
	 * Gets the reference for attribute mqgmoOptions.
	 * @return the mqgmoOptions attribute reference
	 */
	public ElementaryRangeReference getMqgmoOptionsReference() {
		return mqgmoOptions.getReference();
	}

	/**
	 * Getter for mqgmoOptions attribute.
	 * @return mqgmoOptions attribute
	 */
	public int getMqgmoOptions() {
		return mqgmoOptions.getValue();
	}

	/**
	 * Setter for mqgmoOptions attribute.
	 * @param mqgmoOptions the new value of mqgmoOptions
	 */
	public void setMqgmoOptions(int mqgmoOptions) {
		this.mqgmoOptions.setValue(mqgmoOptions);
	}
	/**
	 * Gets the reference for attribute mqgmoWaitinterval.
	 * @return the mqgmoWaitinterval attribute reference
	 */
	public ElementaryRangeReference getMqgmoWaitintervalReference() {
		return mqgmoWaitinterval.getReference();
	}

	/**
	 * Getter for mqgmoWaitinterval attribute.
	 * @return mqgmoWaitinterval attribute
	 */
	public int getMqgmoWaitinterval() {
		return mqgmoWaitinterval.getValue();
	}

	/**
	 * Setter for mqgmoWaitinterval attribute.
	 * @param mqgmoWaitinterval the new value of mqgmoWaitinterval
	 */
	public void setMqgmoWaitinterval(int mqgmoWaitinterval) {
		this.mqgmoWaitinterval.setValue(mqgmoWaitinterval);
	}
	/**
	 * Gets the reference for attribute mqgmoSignal1.
	 * @return the mqgmoSignal1 attribute reference
	 */
	public ElementaryRangeReference getMqgmoSignal1Reference() {
		return mqgmoSignal1.getReference();
	}

	/**
	 * Getter for mqgmoSignal1 attribute.
	 * @return mqgmoSignal1 attribute
	 */
	public int getMqgmoSignal1() {
		return mqgmoSignal1.getValue();
	}

	/**
	 * Setter for mqgmoSignal1 attribute.
	 * @param mqgmoSignal1 the new value of mqgmoSignal1
	 */
	public void setMqgmoSignal1(int mqgmoSignal1) {
		this.mqgmoSignal1.setValue(mqgmoSignal1);
	}
	/**
	 * Gets the reference for attribute mqgmoSignal2.
	 * @return the mqgmoSignal2 attribute reference
	 */
	public ElementaryRangeReference getMqgmoSignal2Reference() {
		return mqgmoSignal2.getReference();
	}

	/**
	 * Getter for mqgmoSignal2 attribute.
	 * @return mqgmoSignal2 attribute
	 */
	public int getMqgmoSignal2() {
		return mqgmoSignal2.getValue();
	}

	/**
	 * Setter for mqgmoSignal2 attribute.
	 * @param mqgmoSignal2 the new value of mqgmoSignal2
	 */
	public void setMqgmoSignal2(int mqgmoSignal2) {
		this.mqgmoSignal2.setValue(mqgmoSignal2);
	}
	/**
	 * Gets the reference for attribute mqgmoResolvedqname.
	 * @return the mqgmoResolvedqname attribute reference
	 */
	public ElementaryRangeReference getMqgmoResolvedqnameReference() {
		return mqgmoResolvedqname.getReference();
	}

	/**
	 * Getter for mqgmoResolvedqname attribute.
	 * @return mqgmoResolvedqname attribute
	 */
	public String getMqgmoResolvedqname() {
		return mqgmoResolvedqname.getValue();
	}

	/**
	 * Setter for mqgmoResolvedqname attribute.
	 * @param mqgmoResolvedqname the new value of mqgmoResolvedqname
	 */
	public void setMqgmoResolvedqname(String mqgmoResolvedqname) {
		this.mqgmoResolvedqname.setValue(mqgmoResolvedqname);
	}
	/**
	 * Gets the reference for attribute mqgmoMatchoptions.
	 * @return the mqgmoMatchoptions attribute reference
	 */
	public ElementaryRangeReference getMqgmoMatchoptionsReference() {
		return mqgmoMatchoptions.getReference();
	}

	/**
	 * Getter for mqgmoMatchoptions attribute.
	 * @return mqgmoMatchoptions attribute
	 */
	public int getMqgmoMatchoptions() {
		return mqgmoMatchoptions.getValue();
	}

	/**
	 * Setter for mqgmoMatchoptions attribute.
	 * @param mqgmoMatchoptions the new value of mqgmoMatchoptions
	 */
	public void setMqgmoMatchoptions(int mqgmoMatchoptions) {
		this.mqgmoMatchoptions.setValue(mqgmoMatchoptions);
	}
	/**
	 * Gets the reference for attribute mqgmoGroupstatus.
	 * @return the mqgmoGroupstatus attribute reference
	 */
	public ElementaryRangeReference getMqgmoGroupstatusReference() {
		return mqgmoGroupstatus.getReference();
	}

	/**
	 * Getter for mqgmoGroupstatus attribute.
	 * @return mqgmoGroupstatus attribute
	 */
	public String getMqgmoGroupstatus() {
		return mqgmoGroupstatus.getValue();
	}

	/**
	 * Setter for mqgmoGroupstatus attribute.
	 * @param mqgmoGroupstatus the new value of mqgmoGroupstatus
	 */
	public void setMqgmoGroupstatus(String mqgmoGroupstatus) {
		this.mqgmoGroupstatus.setValue(mqgmoGroupstatus);
	}
	/**
	 * Gets the reference for attribute mqgmoSegmentstatus.
	 * @return the mqgmoSegmentstatus attribute reference
	 */
	public ElementaryRangeReference getMqgmoSegmentstatusReference() {
		return mqgmoSegmentstatus.getReference();
	}

	/**
	 * Getter for mqgmoSegmentstatus attribute.
	 * @return mqgmoSegmentstatus attribute
	 */
	public String getMqgmoSegmentstatus() {
		return mqgmoSegmentstatus.getValue();
	}

	/**
	 * Setter for mqgmoSegmentstatus attribute.
	 * @param mqgmoSegmentstatus the new value of mqgmoSegmentstatus
	 */
	public void setMqgmoSegmentstatus(String mqgmoSegmentstatus) {
		this.mqgmoSegmentstatus.setValue(mqgmoSegmentstatus);
	}
	/**
	 * Gets the reference for attribute mqgmoSegmentation.
	 * @return the mqgmoSegmentation attribute reference
	 */
	public ElementaryRangeReference getMqgmoSegmentationReference() {
		return mqgmoSegmentation.getReference();
	}

	/**
	 * Getter for mqgmoSegmentation attribute.
	 * @return mqgmoSegmentation attribute
	 */
	public String getMqgmoSegmentation() {
		return mqgmoSegmentation.getValue();
	}

	/**
	 * Setter for mqgmoSegmentation attribute.
	 * @param mqgmoSegmentation the new value of mqgmoSegmentation
	 */
	public void setMqgmoSegmentation(String mqgmoSegmentation) {
		this.mqgmoSegmentation.setValue(mqgmoSegmentation);
	}
	/**
	 * Gets the reference for attribute mqgmoReserved1.
	 * @return the mqgmoReserved1 attribute reference
	 */
	public ElementaryRangeReference getMqgmoReserved1Reference() {
		return mqgmoReserved1.getReference();
	}

	/**
	 * Getter for mqgmoReserved1 attribute.
	 * @return mqgmoReserved1 attribute
	 */
	public String getMqgmoReserved1() {
		return mqgmoReserved1.getValue();
	}

	/**
	 * Setter for mqgmoReserved1 attribute.
	 * @param mqgmoReserved1 the new value of mqgmoReserved1
	 */
	public void setMqgmoReserved1(String mqgmoReserved1) {
		this.mqgmoReserved1.setValue(mqgmoReserved1);
	}
	/**
	 * Gets the reference for attribute mqgmoMsgtoken.
	 * @return the mqgmoMsgtoken attribute reference
	 */
	public ElementaryRangeReference getMqgmoMsgtokenReference() {
		return mqgmoMsgtoken.getReference();
	}

	/**
	 * Getter for mqgmoMsgtoken attribute.
	 * @return mqgmoMsgtoken attribute
	 */
	public String getMqgmoMsgtoken() {
		return mqgmoMsgtoken.getValue();
	}

	/**
	 * Setter for mqgmoMsgtoken attribute.
	 * @param mqgmoMsgtoken the new value of mqgmoMsgtoken
	 */
	public void setMqgmoMsgtoken(String mqgmoMsgtoken) {
		this.mqgmoMsgtoken.setValue(mqgmoMsgtoken);
	}
	/**
	 * Gets the reference for attribute mqgmoReturnedlength.
	 * @return the mqgmoReturnedlength attribute reference
	 */
	public ElementaryRangeReference getMqgmoReturnedlengthReference() {
		return mqgmoReturnedlength.getReference();
	}

	/**
	 * Getter for mqgmoReturnedlength attribute.
	 * @return mqgmoReturnedlength attribute
	 */
	public int getMqgmoReturnedlength() {
		return mqgmoReturnedlength.getValue();
	}

	/**
	 * Setter for mqgmoReturnedlength attribute.
	 * @param mqgmoReturnedlength the new value of mqgmoReturnedlength
	 */
	public void setMqgmoReturnedlength(int mqgmoReturnedlength) {
		this.mqgmoReturnedlength.setValue(mqgmoReturnedlength);
	}
	/**
	 * Gets the reference for attribute mqgmoReserved2.
	 * @return the mqgmoReserved2 attribute reference
	 */
	public ElementaryRangeReference getMqgmoReserved2Reference() {
		return mqgmoReserved2.getReference();
	}

	/**
	 * Getter for mqgmoReserved2 attribute.
	 * @return mqgmoReserved2 attribute
	 */
	public int getMqgmoReserved2() {
		return mqgmoReserved2.getValue();
	}

	/**
	 * Setter for mqgmoReserved2 attribute.
	 * @param mqgmoReserved2 the new value of mqgmoReserved2
	 */
	public void setMqgmoReserved2(int mqgmoReserved2) {
		this.mqgmoReserved2.setValue(mqgmoReserved2);
	}
	/**
	 * Gets the reference for attribute mqgmoMsghandle.
	 * @return the mqgmoMsghandle attribute reference
	 */
	public ElementaryRangeReference getMqgmoMsghandleReference() {
		return mqgmoMsghandle.getReference();
	}

	/**
	 * Getter for mqgmoMsghandle attribute.
	 * @return mqgmoMsghandle attribute
	 */
	public long getMqgmoMsghandle() {
		return mqgmoMsghandle.getValue();
	}

	/**
	 * Setter for mqgmoMsghandle attribute.
	 * @param mqgmoMsghandle the new value of mqgmoMsghandle
	 */
	public void setMqgmoMsghandle(long mqgmoMsghandle) {
		this.mqgmoMsghandle.setValue(mqgmoMsghandle);
	}
}
