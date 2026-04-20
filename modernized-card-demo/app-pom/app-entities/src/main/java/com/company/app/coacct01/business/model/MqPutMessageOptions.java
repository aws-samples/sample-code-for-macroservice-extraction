package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PointerType;
import java.math.BigDecimal;
/**
 * Data simplifier entity MqPutMessageOptions.
<pre>
 * 
 * Legacy Documentation:<br>
 *  * Ver:4 **<br>
 *  ****************************************************************<br>
 *  *  End of CMQGMOV                                              *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'mqpmo' field, <br>uml entity: com.company.app.coacct01.business.model.Mqpmo
 * <br></p>
 * 
 * @see RecordEntity
 */
public class MqPutMessageOptions extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *                                                              *
	 * *                      IBM MQ for Generic                      *
	 * *                                                              *
	 * *  FILE NAME:      CMQPMOV                                     *
	 * *                                                              *
	 * *  DESCRIPTION:    MQPMO Structure -- Put Message Options      *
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
	 * *  FUNCTION:       This file declares the structure MQPMO,     *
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
	 * * CMQPMOV                                                      *
	 * * <END_BUILDINFO>                                              *
	 * ****************************************************************
	 * * MQPMO structure
	 */
	private final Group mqpmo = new Group(root);
	
	/**
	 * * Structure identifier
	 */
	private final Elementary mqpmoStrucid = new Elementary(mqpmo,new AlphanumericType(4),"PMO ");
	
	/**
	 * * Structure version number
	 */
	private final Elementary mqpmoVersion = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Options that control the action of MQPUT and MQPUT1
	 */
	private final Elementary mqpmoOptions = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Reserved
	 */
	private final Elementary mqpmoTimeout = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Object handle of input queue
	 */
	private final Elementary mqpmoContext = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Number of messages sent successfully to local queues
	 */
	private final Elementary mqpmoKnowndestcount = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Number of messages sent successfully to remote queues
	 */
	private final Elementary mqpmoUnknowndestcount = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Number of messages that could not be sent
	 */
	private final Elementary mqpmoInvaliddestcount = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Resolved name of destination queue
	 */
	private final Elementary mqpmoResolvedqname = new Elementary(mqpmo,new AlphanumericType(48)," ");
	
	/**
	 * * Resolved name of destination queue manager
	 */
	private final Elementary mqpmoResolvedqmgrname = new Elementary(mqpmo,new AlphanumericType(48)," ");
	
	/**
	 * * Ver:1 **
	 * * Number of put message records or response records present
	 */
	private final Elementary mqpmoRecspresent = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Flags indicating which MQPMR fields are present
	 */
	private final Elementary mqpmoPutmsgrecfields = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Offset of first put message record from start of MQPMO
	 */
	private final Elementary mqpmoPutmsgrecoffset = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Offset of first response record from start of MQPMO
	 */
	private final Elementary mqpmoResponserecoffset = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Address of first put message record
	 */
	private final Elementary mqpmoPutmsgrecptr = new Elementary(mqpmo,new PointerType(getConfiguration()),new BigDecimal("0"));
	
	/**
	 * * Address of first response record
	 */
	private final Elementary mqpmoResponserecptr = new Elementary(mqpmo,new PointerType(getConfiguration()),new BigDecimal("0"));
	
	/**
	 * * Ver:2 **
	 * * Original message handle
	 */
	private final Elementary mqpmoOriginalmsghandle = new Elementary(mqpmo,new BinaryType(18, 0, "STD", false, false, true),new BigDecimal("0"));
	
	/**
	 * * New message handle
	 */
	private final Elementary mqpmoNewmsghandle = new Elementary(mqpmo,new BinaryType(18, 0, "STD", false, false, true),new BigDecimal("0"));
	
	/**
	 * * The action being performed
	 */
	private final Elementary mqpmoAction = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Publication level
	 */
	private final Elementary mqpmoPublevel = new Elementary(mqpmo,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("9"));
	
	/**
	 * Instantiate a new MqPutMessageOptions with a default record.
	 * @param configuration the configuration
	 */
	public MqPutMessageOptions(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqPutMessageOptions bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqPutMessageOptions(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute mqpmo.
	 * @return the mqpmo attribute reference
	 */
	public RangeReference getMqpmoReference() {
		return mqpmo.getReference();
	}	
				
	/**
	 * Setter for mqpmo .
	 */
   	public void setMqpmo(RangeReference reference) {
       	mqpmo.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqpmoStrucid.
	 * @return the mqpmoStrucid attribute reference
	 */
	public ElementaryRangeReference getMqpmoStrucidReference() {
		return mqpmoStrucid.getReference();
	}

	/**
	 * Getter for mqpmoStrucid attribute.
	 * @return mqpmoStrucid attribute
	 */
	public String getMqpmoStrucid() {
		return mqpmoStrucid.getValue();
	}

	/**
	 * Setter for mqpmoStrucid attribute.
	 * @param mqpmoStrucid the new value of mqpmoStrucid
	 */
	public void setMqpmoStrucid(String mqpmoStrucid) {
		this.mqpmoStrucid.setValue(mqpmoStrucid);
	}
	/**
	 * Gets the reference for attribute mqpmoVersion.
	 * @return the mqpmoVersion attribute reference
	 */
	public ElementaryRangeReference getMqpmoVersionReference() {
		return mqpmoVersion.getReference();
	}

	/**
	 * Getter for mqpmoVersion attribute.
	 * @return mqpmoVersion attribute
	 */
	public int getMqpmoVersion() {
		return mqpmoVersion.getValue();
	}

	/**
	 * Setter for mqpmoVersion attribute.
	 * @param mqpmoVersion the new value of mqpmoVersion
	 */
	public void setMqpmoVersion(int mqpmoVersion) {
		this.mqpmoVersion.setValue(mqpmoVersion);
	}
	/**
	 * Gets the reference for attribute mqpmoOptions.
	 * @return the mqpmoOptions attribute reference
	 */
	public ElementaryRangeReference getMqpmoOptionsReference() {
		return mqpmoOptions.getReference();
	}

	/**
	 * Getter for mqpmoOptions attribute.
	 * @return mqpmoOptions attribute
	 */
	public int getMqpmoOptions() {
		return mqpmoOptions.getValue();
	}

	/**
	 * Setter for mqpmoOptions attribute.
	 * @param mqpmoOptions the new value of mqpmoOptions
	 */
	public void setMqpmoOptions(int mqpmoOptions) {
		this.mqpmoOptions.setValue(mqpmoOptions);
	}
	/**
	 * Gets the reference for attribute mqpmoTimeout.
	 * @return the mqpmoTimeout attribute reference
	 */
	public ElementaryRangeReference getMqpmoTimeoutReference() {
		return mqpmoTimeout.getReference();
	}

	/**
	 * Getter for mqpmoTimeout attribute.
	 * @return mqpmoTimeout attribute
	 */
	public int getMqpmoTimeout() {
		return mqpmoTimeout.getValue();
	}

	/**
	 * Setter for mqpmoTimeout attribute.
	 * @param mqpmoTimeout the new value of mqpmoTimeout
	 */
	public void setMqpmoTimeout(int mqpmoTimeout) {
		this.mqpmoTimeout.setValue(mqpmoTimeout);
	}
	/**
	 * Gets the reference for attribute mqpmoContext.
	 * @return the mqpmoContext attribute reference
	 */
	public ElementaryRangeReference getMqpmoContextReference() {
		return mqpmoContext.getReference();
	}

	/**
	 * Getter for mqpmoContext attribute.
	 * @return mqpmoContext attribute
	 */
	public int getMqpmoContext() {
		return mqpmoContext.getValue();
	}

	/**
	 * Setter for mqpmoContext attribute.
	 * @param mqpmoContext the new value of mqpmoContext
	 */
	public void setMqpmoContext(int mqpmoContext) {
		this.mqpmoContext.setValue(mqpmoContext);
	}
	/**
	 * Gets the reference for attribute mqpmoKnowndestcount.
	 * @return the mqpmoKnowndestcount attribute reference
	 */
	public ElementaryRangeReference getMqpmoKnowndestcountReference() {
		return mqpmoKnowndestcount.getReference();
	}

	/**
	 * Getter for mqpmoKnowndestcount attribute.
	 * @return mqpmoKnowndestcount attribute
	 */
	public int getMqpmoKnowndestcount() {
		return mqpmoKnowndestcount.getValue();
	}

	/**
	 * Setter for mqpmoKnowndestcount attribute.
	 * @param mqpmoKnowndestcount the new value of mqpmoKnowndestcount
	 */
	public void setMqpmoKnowndestcount(int mqpmoKnowndestcount) {
		this.mqpmoKnowndestcount.setValue(mqpmoKnowndestcount);
	}
	/**
	 * Gets the reference for attribute mqpmoUnknowndestcount.
	 * @return the mqpmoUnknowndestcount attribute reference
	 */
	public ElementaryRangeReference getMqpmoUnknowndestcountReference() {
		return mqpmoUnknowndestcount.getReference();
	}

	/**
	 * Getter for mqpmoUnknowndestcount attribute.
	 * @return mqpmoUnknowndestcount attribute
	 */
	public int getMqpmoUnknowndestcount() {
		return mqpmoUnknowndestcount.getValue();
	}

	/**
	 * Setter for mqpmoUnknowndestcount attribute.
	 * @param mqpmoUnknowndestcount the new value of mqpmoUnknowndestcount
	 */
	public void setMqpmoUnknowndestcount(int mqpmoUnknowndestcount) {
		this.mqpmoUnknowndestcount.setValue(mqpmoUnknowndestcount);
	}
	/**
	 * Gets the reference for attribute mqpmoInvaliddestcount.
	 * @return the mqpmoInvaliddestcount attribute reference
	 */
	public ElementaryRangeReference getMqpmoInvaliddestcountReference() {
		return mqpmoInvaliddestcount.getReference();
	}

	/**
	 * Getter for mqpmoInvaliddestcount attribute.
	 * @return mqpmoInvaliddestcount attribute
	 */
	public int getMqpmoInvaliddestcount() {
		return mqpmoInvaliddestcount.getValue();
	}

	/**
	 * Setter for mqpmoInvaliddestcount attribute.
	 * @param mqpmoInvaliddestcount the new value of mqpmoInvaliddestcount
	 */
	public void setMqpmoInvaliddestcount(int mqpmoInvaliddestcount) {
		this.mqpmoInvaliddestcount.setValue(mqpmoInvaliddestcount);
	}
	/**
	 * Gets the reference for attribute mqpmoResolvedqname.
	 * @return the mqpmoResolvedqname attribute reference
	 */
	public ElementaryRangeReference getMqpmoResolvedqnameReference() {
		return mqpmoResolvedqname.getReference();
	}

	/**
	 * Getter for mqpmoResolvedqname attribute.
	 * @return mqpmoResolvedqname attribute
	 */
	public String getMqpmoResolvedqname() {
		return mqpmoResolvedqname.getValue();
	}

	/**
	 * Setter for mqpmoResolvedqname attribute.
	 * @param mqpmoResolvedqname the new value of mqpmoResolvedqname
	 */
	public void setMqpmoResolvedqname(String mqpmoResolvedqname) {
		this.mqpmoResolvedqname.setValue(mqpmoResolvedqname);
	}
	/**
	 * Gets the reference for attribute mqpmoResolvedqmgrname.
	 * @return the mqpmoResolvedqmgrname attribute reference
	 */
	public ElementaryRangeReference getMqpmoResolvedqmgrnameReference() {
		return mqpmoResolvedqmgrname.getReference();
	}

	/**
	 * Getter for mqpmoResolvedqmgrname attribute.
	 * @return mqpmoResolvedqmgrname attribute
	 */
	public String getMqpmoResolvedqmgrname() {
		return mqpmoResolvedqmgrname.getValue();
	}

	/**
	 * Setter for mqpmoResolvedqmgrname attribute.
	 * @param mqpmoResolvedqmgrname the new value of mqpmoResolvedqmgrname
	 */
	public void setMqpmoResolvedqmgrname(String mqpmoResolvedqmgrname) {
		this.mqpmoResolvedqmgrname.setValue(mqpmoResolvedqmgrname);
	}
	/**
	 * Gets the reference for attribute mqpmoRecspresent.
	 * @return the mqpmoRecspresent attribute reference
	 */
	public ElementaryRangeReference getMqpmoRecspresentReference() {
		return mqpmoRecspresent.getReference();
	}

	/**
	 * Getter for mqpmoRecspresent attribute.
	 * @return mqpmoRecspresent attribute
	 */
	public int getMqpmoRecspresent() {
		return mqpmoRecspresent.getValue();
	}

	/**
	 * Setter for mqpmoRecspresent attribute.
	 * @param mqpmoRecspresent the new value of mqpmoRecspresent
	 */
	public void setMqpmoRecspresent(int mqpmoRecspresent) {
		this.mqpmoRecspresent.setValue(mqpmoRecspresent);
	}
	/**
	 * Gets the reference for attribute mqpmoPutmsgrecfields.
	 * @return the mqpmoPutmsgrecfields attribute reference
	 */
	public ElementaryRangeReference getMqpmoPutmsgrecfieldsReference() {
		return mqpmoPutmsgrecfields.getReference();
	}

	/**
	 * Getter for mqpmoPutmsgrecfields attribute.
	 * @return mqpmoPutmsgrecfields attribute
	 */
	public int getMqpmoPutmsgrecfields() {
		return mqpmoPutmsgrecfields.getValue();
	}

	/**
	 * Setter for mqpmoPutmsgrecfields attribute.
	 * @param mqpmoPutmsgrecfields the new value of mqpmoPutmsgrecfields
	 */
	public void setMqpmoPutmsgrecfields(int mqpmoPutmsgrecfields) {
		this.mqpmoPutmsgrecfields.setValue(mqpmoPutmsgrecfields);
	}
	/**
	 * Gets the reference for attribute mqpmoPutmsgrecoffset.
	 * @return the mqpmoPutmsgrecoffset attribute reference
	 */
	public ElementaryRangeReference getMqpmoPutmsgrecoffsetReference() {
		return mqpmoPutmsgrecoffset.getReference();
	}

	/**
	 * Getter for mqpmoPutmsgrecoffset attribute.
	 * @return mqpmoPutmsgrecoffset attribute
	 */
	public int getMqpmoPutmsgrecoffset() {
		return mqpmoPutmsgrecoffset.getValue();
	}

	/**
	 * Setter for mqpmoPutmsgrecoffset attribute.
	 * @param mqpmoPutmsgrecoffset the new value of mqpmoPutmsgrecoffset
	 */
	public void setMqpmoPutmsgrecoffset(int mqpmoPutmsgrecoffset) {
		this.mqpmoPutmsgrecoffset.setValue(mqpmoPutmsgrecoffset);
	}
	/**
	 * Gets the reference for attribute mqpmoResponserecoffset.
	 * @return the mqpmoResponserecoffset attribute reference
	 */
	public ElementaryRangeReference getMqpmoResponserecoffsetReference() {
		return mqpmoResponserecoffset.getReference();
	}

	/**
	 * Getter for mqpmoResponserecoffset attribute.
	 * @return mqpmoResponserecoffset attribute
	 */
	public int getMqpmoResponserecoffset() {
		return mqpmoResponserecoffset.getValue();
	}

	/**
	 * Setter for mqpmoResponserecoffset attribute.
	 * @param mqpmoResponserecoffset the new value of mqpmoResponserecoffset
	 */
	public void setMqpmoResponserecoffset(int mqpmoResponserecoffset) {
		this.mqpmoResponserecoffset.setValue(mqpmoResponserecoffset);
	}
	/**
	 * Gets the reference for attribute mqpmoPutmsgrecptr.
	 * @return the mqpmoPutmsgrecptr attribute reference
	 */
	public ElementaryRangeReference getMqpmoPutmsgrecptrReference() {
		return mqpmoPutmsgrecptr.getReference();
	}

	/**
	 * Getter for mqpmoPutmsgrecptr attribute.
	 * @return mqpmoPutmsgrecptr attribute
	 */
	public Integer getMqpmoPutmsgrecptr() {
		return mqpmoPutmsgrecptr.getValue();
	}

	/**
	 * Setter for mqpmoPutmsgrecptr attribute.
	 * @param mqpmoPutmsgrecptr the new value of mqpmoPutmsgrecptr
	 */
	public void setMqpmoPutmsgrecptr(Integer mqpmoPutmsgrecptr) {
		this.mqpmoPutmsgrecptr.setValue(mqpmoPutmsgrecptr);
	}
	/**
	 * Gets the reference for attribute mqpmoResponserecptr.
	 * @return the mqpmoResponserecptr attribute reference
	 */
	public ElementaryRangeReference getMqpmoResponserecptrReference() {
		return mqpmoResponserecptr.getReference();
	}

	/**
	 * Getter for mqpmoResponserecptr attribute.
	 * @return mqpmoResponserecptr attribute
	 */
	public Integer getMqpmoResponserecptr() {
		return mqpmoResponserecptr.getValue();
	}

	/**
	 * Setter for mqpmoResponserecptr attribute.
	 * @param mqpmoResponserecptr the new value of mqpmoResponserecptr
	 */
	public void setMqpmoResponserecptr(Integer mqpmoResponserecptr) {
		this.mqpmoResponserecptr.setValue(mqpmoResponserecptr);
	}
	/**
	 * Gets the reference for attribute mqpmoOriginalmsghandle.
	 * @return the mqpmoOriginalmsghandle attribute reference
	 */
	public ElementaryRangeReference getMqpmoOriginalmsghandleReference() {
		return mqpmoOriginalmsghandle.getReference();
	}

	/**
	 * Getter for mqpmoOriginalmsghandle attribute.
	 * @return mqpmoOriginalmsghandle attribute
	 */
	public long getMqpmoOriginalmsghandle() {
		return mqpmoOriginalmsghandle.getValue();
	}

	/**
	 * Setter for mqpmoOriginalmsghandle attribute.
	 * @param mqpmoOriginalmsghandle the new value of mqpmoOriginalmsghandle
	 */
	public void setMqpmoOriginalmsghandle(long mqpmoOriginalmsghandle) {
		this.mqpmoOriginalmsghandle.setValue(mqpmoOriginalmsghandle);
	}
	/**
	 * Gets the reference for attribute mqpmoNewmsghandle.
	 * @return the mqpmoNewmsghandle attribute reference
	 */
	public ElementaryRangeReference getMqpmoNewmsghandleReference() {
		return mqpmoNewmsghandle.getReference();
	}

	/**
	 * Getter for mqpmoNewmsghandle attribute.
	 * @return mqpmoNewmsghandle attribute
	 */
	public long getMqpmoNewmsghandle() {
		return mqpmoNewmsghandle.getValue();
	}

	/**
	 * Setter for mqpmoNewmsghandle attribute.
	 * @param mqpmoNewmsghandle the new value of mqpmoNewmsghandle
	 */
	public void setMqpmoNewmsghandle(long mqpmoNewmsghandle) {
		this.mqpmoNewmsghandle.setValue(mqpmoNewmsghandle);
	}
	/**
	 * Gets the reference for attribute mqpmoAction.
	 * @return the mqpmoAction attribute reference
	 */
	public ElementaryRangeReference getMqpmoActionReference() {
		return mqpmoAction.getReference();
	}

	/**
	 * Getter for mqpmoAction attribute.
	 * @return mqpmoAction attribute
	 */
	public int getMqpmoAction() {
		return mqpmoAction.getValue();
	}

	/**
	 * Setter for mqpmoAction attribute.
	 * @param mqpmoAction the new value of mqpmoAction
	 */
	public void setMqpmoAction(int mqpmoAction) {
		this.mqpmoAction.setValue(mqpmoAction);
	}
	/**
	 * Gets the reference for attribute mqpmoPublevel.
	 * @return the mqpmoPublevel attribute reference
	 */
	public ElementaryRangeReference getMqpmoPublevelReference() {
		return mqpmoPublevel.getReference();
	}

	/**
	 * Getter for mqpmoPublevel attribute.
	 * @return mqpmoPublevel attribute
	 */
	public int getMqpmoPublevel() {
		return mqpmoPublevel.getValue();
	}

	/**
	 * Setter for mqpmoPublevel attribute.
	 * @param mqpmoPublevel the new value of mqpmoPublevel
	 */
	public void setMqpmoPublevel(int mqpmoPublevel) {
		this.mqpmoPublevel.setValue(mqpmoPublevel);
	}
}
