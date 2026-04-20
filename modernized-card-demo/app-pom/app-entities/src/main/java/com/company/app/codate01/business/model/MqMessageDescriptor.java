package com.company.app.codate01.business.model;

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
/**
 * Data simplifier entity MqMessageDescriptor.
<pre>
 * 
 * Legacy Documentation:<br>
 *  * Ver:3 **<br>
 *  ****************************************************************<br>
 *  *  End of CMQPMOV                                              *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'mqmd' field, <br>uml entity: com.company.app.codate01.business.model.Mqmd
 * <br></p>
 * 
 * @see RecordEntity
 */
public class MqMessageDescriptor extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *                                                              *
	 * *                      IBM MQ for Generic                      *
	 * *                                                              *
	 * *  FILE NAME:      CMQMDV                                      *
	 * *                                                              *
	 * *  DESCRIPTION:    MQMD Structure -- Message Descriptor        *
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
	 * *  FUNCTION:       This file declares the structure MQMD,      *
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
	 * * CMQMDV                                                       *
	 * * <END_BUILDINFO>                                              *
	 * ****************************************************************
	 * * MQMD structure
	 */
	private final Group mqmd = new Group(root);
	
	/**
	 * * Structure identifier
	 */
	private final Elementary mqmdStrucid = new Elementary(mqmd,new AlphanumericType(4),"MD  ");
	
	/**
	 * * Structure version number
	 */
	private final Elementary mqmdVersion = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Options for report messages
	 */
	private final Elementary mqmdReport = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Message type
	 */
	private final Elementary mqmdMsgtype = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	
	/**
	 * * Message lifetime
	 */
	private final Elementary mqmdExpiry = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Feedback or reason code
	 */
	private final Elementary mqmdFeedback = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Numeric encoding of message data
	 */
	private final Elementary mqmdEncoding = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("273"));
	
	/**
	 * * Character set identifier of message data
	 */
	private final Elementary mqmdCodedcharsetid = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Format name of message data
	 */
	private final Elementary mqmdFormat = new Elementary(mqmd,new AlphanumericType(8)," ");
	
	/**
	 * * Message priority
	 */
	private final Elementary mqmdPriority = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Message persistence
	 */
	private final Elementary mqmdPersistence = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Message identifier
	 */
	private final Elementary mqmdMsgid = new Elementary(mqmd,new AlphanumericType(24),Record.LOW_VALUES);
	
	/**
	 * * Correlation identifier
	 */
	private final Elementary mqmdCorrelid = new Elementary(mqmd,new AlphanumericType(24),Record.LOW_VALUES);
	
	/**
	 * * Backout counter
	 */
	private final Elementary mqmdBackoutcount = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Name of reply queue
	 */
	private final Elementary mqmdReplytoq = new Elementary(mqmd,new AlphanumericType(48)," ");
	
	/**
	 * * Name of reply queue manager
	 */
	private final Elementary mqmdReplytoqmgr = new Elementary(mqmd,new AlphanumericType(48)," ");
	
	/**
	 * * User identifier
	 */
	private final Elementary mqmdUseridentifier = new Elementary(mqmd,new AlphanumericType(12)," ");
	
	/**
	 * * Accounting token
	 */
	private final Elementary mqmdAccountingtoken = new Elementary(mqmd,new AlphanumericType(32),Record.LOW_VALUES);
	
	/**
	 * * Application data relating to identity
	 */
	private final Elementary mqmdApplidentitydata = new Elementary(mqmd,new AlphanumericType(32)," ");
	
	/**
	 * * Type of application that put the message
	 */
	private final Elementary mqmdPutappltype = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Name of application that put the message
	 */
	private final Elementary mqmdPutapplname = new Elementary(mqmd,new AlphanumericType(28)," ");
	
	/**
	 * * Date when message was put
	 */
	private final Elementary mqmdPutdate = new Elementary(mqmd,new AlphanumericType(8)," ");
	
	/**
	 * * Time when message was put
	 */
	private final Elementary mqmdPuttime = new Elementary(mqmd,new AlphanumericType(8)," ");
	
	/**
	 * * Application data relating to origin
	 */
	private final Elementary mqmdApplorigindata = new Elementary(mqmd,new AlphanumericType(4)," ");
	
	/**
	 * * Ver:1 **
	 * * Group identifier
	 */
	private final Elementary mqmdGroupid = new Elementary(mqmd,new AlphanumericType(24),Record.LOW_VALUES);
	
	/**
	 * * Sequence number of logical message within group
	 */
	private final Elementary mqmdMsgseqnumber = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Offset of data in physical message from start of logical
	 * * message
	 */
	private final Elementary mqmdOffset = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Message flags
	 */
	private final Elementary mqmdMsgflags = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Length of original message
	 */
	private final Elementary mqmdOriginallength = new Elementary(mqmd,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * Instantiate a new MqMessageDescriptor with a default record.
	 * @param configuration the configuration
	 */
	public MqMessageDescriptor(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqMessageDescriptor bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqMessageDescriptor(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute mqmd.
	 * @return the mqmd attribute reference
	 */
	public RangeReference getMqmdReference() {
		return mqmd.getReference();
	}	
				
	/**
	 * Setter for mqmd .
	 */
   	public void setMqmd(RangeReference reference) {
       	mqmd.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqmdStrucid.
	 * @return the mqmdStrucid attribute reference
	 */
	public ElementaryRangeReference getMqmdStrucidReference() {
		return mqmdStrucid.getReference();
	}

	/**
	 * Getter for mqmdStrucid attribute.
	 * @return mqmdStrucid attribute
	 */
	public String getMqmdStrucid() {
		return mqmdStrucid.getValue();
	}

	/**
	 * Setter for mqmdStrucid attribute.
	 * @param mqmdStrucid the new value of mqmdStrucid
	 */
	public void setMqmdStrucid(String mqmdStrucid) {
		this.mqmdStrucid.setValue(mqmdStrucid);
	}
	/**
	 * Gets the reference for attribute mqmdVersion.
	 * @return the mqmdVersion attribute reference
	 */
	public ElementaryRangeReference getMqmdVersionReference() {
		return mqmdVersion.getReference();
	}

	/**
	 * Getter for mqmdVersion attribute.
	 * @return mqmdVersion attribute
	 */
	public int getMqmdVersion() {
		return mqmdVersion.getValue();
	}

	/**
	 * Setter for mqmdVersion attribute.
	 * @param mqmdVersion the new value of mqmdVersion
	 */
	public void setMqmdVersion(int mqmdVersion) {
		this.mqmdVersion.setValue(mqmdVersion);
	}
	/**
	 * Gets the reference for attribute mqmdReport.
	 * @return the mqmdReport attribute reference
	 */
	public ElementaryRangeReference getMqmdReportReference() {
		return mqmdReport.getReference();
	}

	/**
	 * Getter for mqmdReport attribute.
	 * @return mqmdReport attribute
	 */
	public int getMqmdReport() {
		return mqmdReport.getValue();
	}

	/**
	 * Setter for mqmdReport attribute.
	 * @param mqmdReport the new value of mqmdReport
	 */
	public void setMqmdReport(int mqmdReport) {
		this.mqmdReport.setValue(mqmdReport);
	}
	/**
	 * Gets the reference for attribute mqmdMsgtype.
	 * @return the mqmdMsgtype attribute reference
	 */
	public ElementaryRangeReference getMqmdMsgtypeReference() {
		return mqmdMsgtype.getReference();
	}

	/**
	 * Getter for mqmdMsgtype attribute.
	 * @return mqmdMsgtype attribute
	 */
	public int getMqmdMsgtype() {
		return mqmdMsgtype.getValue();
	}

	/**
	 * Setter for mqmdMsgtype attribute.
	 * @param mqmdMsgtype the new value of mqmdMsgtype
	 */
	public void setMqmdMsgtype(int mqmdMsgtype) {
		this.mqmdMsgtype.setValue(mqmdMsgtype);
	}
	/**
	 * Gets the reference for attribute mqmdExpiry.
	 * @return the mqmdExpiry attribute reference
	 */
	public ElementaryRangeReference getMqmdExpiryReference() {
		return mqmdExpiry.getReference();
	}

	/**
	 * Getter for mqmdExpiry attribute.
	 * @return mqmdExpiry attribute
	 */
	public int getMqmdExpiry() {
		return mqmdExpiry.getValue();
	}

	/**
	 * Setter for mqmdExpiry attribute.
	 * @param mqmdExpiry the new value of mqmdExpiry
	 */
	public void setMqmdExpiry(int mqmdExpiry) {
		this.mqmdExpiry.setValue(mqmdExpiry);
	}
	/**
	 * Gets the reference for attribute mqmdFeedback.
	 * @return the mqmdFeedback attribute reference
	 */
	public ElementaryRangeReference getMqmdFeedbackReference() {
		return mqmdFeedback.getReference();
	}

	/**
	 * Getter for mqmdFeedback attribute.
	 * @return mqmdFeedback attribute
	 */
	public int getMqmdFeedback() {
		return mqmdFeedback.getValue();
	}

	/**
	 * Setter for mqmdFeedback attribute.
	 * @param mqmdFeedback the new value of mqmdFeedback
	 */
	public void setMqmdFeedback(int mqmdFeedback) {
		this.mqmdFeedback.setValue(mqmdFeedback);
	}
	/**
	 * Gets the reference for attribute mqmdEncoding.
	 * @return the mqmdEncoding attribute reference
	 */
	public ElementaryRangeReference getMqmdEncodingReference() {
		return mqmdEncoding.getReference();
	}

	/**
	 * Getter for mqmdEncoding attribute.
	 * @return mqmdEncoding attribute
	 */
	public int getMqmdEncoding() {
		return mqmdEncoding.getValue();
	}

	/**
	 * Setter for mqmdEncoding attribute.
	 * @param mqmdEncoding the new value of mqmdEncoding
	 */
	public void setMqmdEncoding(int mqmdEncoding) {
		this.mqmdEncoding.setValue(mqmdEncoding);
	}
	/**
	 * Gets the reference for attribute mqmdCodedcharsetid.
	 * @return the mqmdCodedcharsetid attribute reference
	 */
	public ElementaryRangeReference getMqmdCodedcharsetidReference() {
		return mqmdCodedcharsetid.getReference();
	}

	/**
	 * Getter for mqmdCodedcharsetid attribute.
	 * @return mqmdCodedcharsetid attribute
	 */
	public int getMqmdCodedcharsetid() {
		return mqmdCodedcharsetid.getValue();
	}

	/**
	 * Setter for mqmdCodedcharsetid attribute.
	 * @param mqmdCodedcharsetid the new value of mqmdCodedcharsetid
	 */
	public void setMqmdCodedcharsetid(int mqmdCodedcharsetid) {
		this.mqmdCodedcharsetid.setValue(mqmdCodedcharsetid);
	}
	/**
	 * Gets the reference for attribute mqmdFormat.
	 * @return the mqmdFormat attribute reference
	 */
	public ElementaryRangeReference getMqmdFormatReference() {
		return mqmdFormat.getReference();
	}

	/**
	 * Getter for mqmdFormat attribute.
	 * @return mqmdFormat attribute
	 */
	public String getMqmdFormat() {
		return mqmdFormat.getValue();
	}

	/**
	 * Setter for mqmdFormat attribute.
	 * @param mqmdFormat the new value of mqmdFormat
	 */
	public void setMqmdFormat(String mqmdFormat) {
		this.mqmdFormat.setValue(mqmdFormat);
	}
	/**
	 * Gets the reference for attribute mqmdPriority.
	 * @return the mqmdPriority attribute reference
	 */
	public ElementaryRangeReference getMqmdPriorityReference() {
		return mqmdPriority.getReference();
	}

	/**
	 * Getter for mqmdPriority attribute.
	 * @return mqmdPriority attribute
	 */
	public int getMqmdPriority() {
		return mqmdPriority.getValue();
	}

	/**
	 * Setter for mqmdPriority attribute.
	 * @param mqmdPriority the new value of mqmdPriority
	 */
	public void setMqmdPriority(int mqmdPriority) {
		this.mqmdPriority.setValue(mqmdPriority);
	}
	/**
	 * Gets the reference for attribute mqmdPersistence.
	 * @return the mqmdPersistence attribute reference
	 */
	public ElementaryRangeReference getMqmdPersistenceReference() {
		return mqmdPersistence.getReference();
	}

	/**
	 * Getter for mqmdPersistence attribute.
	 * @return mqmdPersistence attribute
	 */
	public int getMqmdPersistence() {
		return mqmdPersistence.getValue();
	}

	/**
	 * Setter for mqmdPersistence attribute.
	 * @param mqmdPersistence the new value of mqmdPersistence
	 */
	public void setMqmdPersistence(int mqmdPersistence) {
		this.mqmdPersistence.setValue(mqmdPersistence);
	}
	/**
	 * Gets the reference for attribute mqmdMsgid.
	 * @return the mqmdMsgid attribute reference
	 */
	public ElementaryRangeReference getMqmdMsgidReference() {
		return mqmdMsgid.getReference();
	}

	/**
	 * Getter for mqmdMsgid attribute.
	 * @return mqmdMsgid attribute
	 */
	public String getMqmdMsgid() {
		return mqmdMsgid.getValue();
	}

	/**
	 * Setter for mqmdMsgid attribute.
	 * @param mqmdMsgid the new value of mqmdMsgid
	 */
	public void setMqmdMsgid(String mqmdMsgid) {
		this.mqmdMsgid.setValue(mqmdMsgid);
	}
	/**
	 * Gets the reference for attribute mqmdCorrelid.
	 * @return the mqmdCorrelid attribute reference
	 */
	public ElementaryRangeReference getMqmdCorrelidReference() {
		return mqmdCorrelid.getReference();
	}

	/**
	 * Getter for mqmdCorrelid attribute.
	 * @return mqmdCorrelid attribute
	 */
	public String getMqmdCorrelid() {
		return mqmdCorrelid.getValue();
	}

	/**
	 * Setter for mqmdCorrelid attribute.
	 * @param mqmdCorrelid the new value of mqmdCorrelid
	 */
	public void setMqmdCorrelid(String mqmdCorrelid) {
		this.mqmdCorrelid.setValue(mqmdCorrelid);
	}
	/**
	 * Gets the reference for attribute mqmdBackoutcount.
	 * @return the mqmdBackoutcount attribute reference
	 */
	public ElementaryRangeReference getMqmdBackoutcountReference() {
		return mqmdBackoutcount.getReference();
	}

	/**
	 * Getter for mqmdBackoutcount attribute.
	 * @return mqmdBackoutcount attribute
	 */
	public int getMqmdBackoutcount() {
		return mqmdBackoutcount.getValue();
	}

	/**
	 * Setter for mqmdBackoutcount attribute.
	 * @param mqmdBackoutcount the new value of mqmdBackoutcount
	 */
	public void setMqmdBackoutcount(int mqmdBackoutcount) {
		this.mqmdBackoutcount.setValue(mqmdBackoutcount);
	}
	/**
	 * Gets the reference for attribute mqmdReplytoq.
	 * @return the mqmdReplytoq attribute reference
	 */
	public ElementaryRangeReference getMqmdReplytoqReference() {
		return mqmdReplytoq.getReference();
	}

	/**
	 * Getter for mqmdReplytoq attribute.
	 * @return mqmdReplytoq attribute
	 */
	public String getMqmdReplytoq() {
		return mqmdReplytoq.getValue();
	}

	/**
	 * Setter for mqmdReplytoq attribute.
	 * @param mqmdReplytoq the new value of mqmdReplytoq
	 */
	public void setMqmdReplytoq(String mqmdReplytoq) {
		this.mqmdReplytoq.setValue(mqmdReplytoq);
	}
	/**
	 * Gets the reference for attribute mqmdReplytoqmgr.
	 * @return the mqmdReplytoqmgr attribute reference
	 */
	public ElementaryRangeReference getMqmdReplytoqmgrReference() {
		return mqmdReplytoqmgr.getReference();
	}

	/**
	 * Getter for mqmdReplytoqmgr attribute.
	 * @return mqmdReplytoqmgr attribute
	 */
	public String getMqmdReplytoqmgr() {
		return mqmdReplytoqmgr.getValue();
	}

	/**
	 * Setter for mqmdReplytoqmgr attribute.
	 * @param mqmdReplytoqmgr the new value of mqmdReplytoqmgr
	 */
	public void setMqmdReplytoqmgr(String mqmdReplytoqmgr) {
		this.mqmdReplytoqmgr.setValue(mqmdReplytoqmgr);
	}
	/**
	 * Gets the reference for attribute mqmdUseridentifier.
	 * @return the mqmdUseridentifier attribute reference
	 */
	public ElementaryRangeReference getMqmdUseridentifierReference() {
		return mqmdUseridentifier.getReference();
	}

	/**
	 * Getter for mqmdUseridentifier attribute.
	 * @return mqmdUseridentifier attribute
	 */
	public String getMqmdUseridentifier() {
		return mqmdUseridentifier.getValue();
	}

	/**
	 * Setter for mqmdUseridentifier attribute.
	 * @param mqmdUseridentifier the new value of mqmdUseridentifier
	 */
	public void setMqmdUseridentifier(String mqmdUseridentifier) {
		this.mqmdUseridentifier.setValue(mqmdUseridentifier);
	}
	/**
	 * Gets the reference for attribute mqmdAccountingtoken.
	 * @return the mqmdAccountingtoken attribute reference
	 */
	public ElementaryRangeReference getMqmdAccountingtokenReference() {
		return mqmdAccountingtoken.getReference();
	}

	/**
	 * Getter for mqmdAccountingtoken attribute.
	 * @return mqmdAccountingtoken attribute
	 */
	public String getMqmdAccountingtoken() {
		return mqmdAccountingtoken.getValue();
	}

	/**
	 * Setter for mqmdAccountingtoken attribute.
	 * @param mqmdAccountingtoken the new value of mqmdAccountingtoken
	 */
	public void setMqmdAccountingtoken(String mqmdAccountingtoken) {
		this.mqmdAccountingtoken.setValue(mqmdAccountingtoken);
	}
	/**
	 * Gets the reference for attribute mqmdApplidentitydata.
	 * @return the mqmdApplidentitydata attribute reference
	 */
	public ElementaryRangeReference getMqmdApplidentitydataReference() {
		return mqmdApplidentitydata.getReference();
	}

	/**
	 * Getter for mqmdApplidentitydata attribute.
	 * @return mqmdApplidentitydata attribute
	 */
	public String getMqmdApplidentitydata() {
		return mqmdApplidentitydata.getValue();
	}

	/**
	 * Setter for mqmdApplidentitydata attribute.
	 * @param mqmdApplidentitydata the new value of mqmdApplidentitydata
	 */
	public void setMqmdApplidentitydata(String mqmdApplidentitydata) {
		this.mqmdApplidentitydata.setValue(mqmdApplidentitydata);
	}
	/**
	 * Gets the reference for attribute mqmdPutappltype.
	 * @return the mqmdPutappltype attribute reference
	 */
	public ElementaryRangeReference getMqmdPutappltypeReference() {
		return mqmdPutappltype.getReference();
	}

	/**
	 * Getter for mqmdPutappltype attribute.
	 * @return mqmdPutappltype attribute
	 */
	public int getMqmdPutappltype() {
		return mqmdPutappltype.getValue();
	}

	/**
	 * Setter for mqmdPutappltype attribute.
	 * @param mqmdPutappltype the new value of mqmdPutappltype
	 */
	public void setMqmdPutappltype(int mqmdPutappltype) {
		this.mqmdPutappltype.setValue(mqmdPutappltype);
	}
	/**
	 * Gets the reference for attribute mqmdPutapplname.
	 * @return the mqmdPutapplname attribute reference
	 */
	public ElementaryRangeReference getMqmdPutapplnameReference() {
		return mqmdPutapplname.getReference();
	}

	/**
	 * Getter for mqmdPutapplname attribute.
	 * @return mqmdPutapplname attribute
	 */
	public String getMqmdPutapplname() {
		return mqmdPutapplname.getValue();
	}

	/**
	 * Setter for mqmdPutapplname attribute.
	 * @param mqmdPutapplname the new value of mqmdPutapplname
	 */
	public void setMqmdPutapplname(String mqmdPutapplname) {
		this.mqmdPutapplname.setValue(mqmdPutapplname);
	}
	/**
	 * Gets the reference for attribute mqmdPutdate.
	 * @return the mqmdPutdate attribute reference
	 */
	public ElementaryRangeReference getMqmdPutdateReference() {
		return mqmdPutdate.getReference();
	}

	/**
	 * Getter for mqmdPutdate attribute.
	 * @return mqmdPutdate attribute
	 */
	public String getMqmdPutdate() {
		return mqmdPutdate.getValue();
	}

	/**
	 * Setter for mqmdPutdate attribute.
	 * @param mqmdPutdate the new value of mqmdPutdate
	 */
	public void setMqmdPutdate(String mqmdPutdate) {
		this.mqmdPutdate.setValue(mqmdPutdate);
	}
	/**
	 * Gets the reference for attribute mqmdPuttime.
	 * @return the mqmdPuttime attribute reference
	 */
	public ElementaryRangeReference getMqmdPuttimeReference() {
		return mqmdPuttime.getReference();
	}

	/**
	 * Getter for mqmdPuttime attribute.
	 * @return mqmdPuttime attribute
	 */
	public String getMqmdPuttime() {
		return mqmdPuttime.getValue();
	}

	/**
	 * Setter for mqmdPuttime attribute.
	 * @param mqmdPuttime the new value of mqmdPuttime
	 */
	public void setMqmdPuttime(String mqmdPuttime) {
		this.mqmdPuttime.setValue(mqmdPuttime);
	}
	/**
	 * Gets the reference for attribute mqmdApplorigindata.
	 * @return the mqmdApplorigindata attribute reference
	 */
	public ElementaryRangeReference getMqmdApplorigindataReference() {
		return mqmdApplorigindata.getReference();
	}

	/**
	 * Getter for mqmdApplorigindata attribute.
	 * @return mqmdApplorigindata attribute
	 */
	public String getMqmdApplorigindata() {
		return mqmdApplorigindata.getValue();
	}

	/**
	 * Setter for mqmdApplorigindata attribute.
	 * @param mqmdApplorigindata the new value of mqmdApplorigindata
	 */
	public void setMqmdApplorigindata(String mqmdApplorigindata) {
		this.mqmdApplorigindata.setValue(mqmdApplorigindata);
	}
	/**
	 * Gets the reference for attribute mqmdGroupid.
	 * @return the mqmdGroupid attribute reference
	 */
	public ElementaryRangeReference getMqmdGroupidReference() {
		return mqmdGroupid.getReference();
	}

	/**
	 * Getter for mqmdGroupid attribute.
	 * @return mqmdGroupid attribute
	 */
	public String getMqmdGroupid() {
		return mqmdGroupid.getValue();
	}

	/**
	 * Setter for mqmdGroupid attribute.
	 * @param mqmdGroupid the new value of mqmdGroupid
	 */
	public void setMqmdGroupid(String mqmdGroupid) {
		this.mqmdGroupid.setValue(mqmdGroupid);
	}
	/**
	 * Gets the reference for attribute mqmdMsgseqnumber.
	 * @return the mqmdMsgseqnumber attribute reference
	 */
	public ElementaryRangeReference getMqmdMsgseqnumberReference() {
		return mqmdMsgseqnumber.getReference();
	}

	/**
	 * Getter for mqmdMsgseqnumber attribute.
	 * @return mqmdMsgseqnumber attribute
	 */
	public int getMqmdMsgseqnumber() {
		return mqmdMsgseqnumber.getValue();
	}

	/**
	 * Setter for mqmdMsgseqnumber attribute.
	 * @param mqmdMsgseqnumber the new value of mqmdMsgseqnumber
	 */
	public void setMqmdMsgseqnumber(int mqmdMsgseqnumber) {
		this.mqmdMsgseqnumber.setValue(mqmdMsgseqnumber);
	}
	/**
	 * Gets the reference for attribute mqmdOffset.
	 * @return the mqmdOffset attribute reference
	 */
	public ElementaryRangeReference getMqmdOffsetReference() {
		return mqmdOffset.getReference();
	}

	/**
	 * Getter for mqmdOffset attribute.
	 * @return mqmdOffset attribute
	 */
	public int getMqmdOffset() {
		return mqmdOffset.getValue();
	}

	/**
	 * Setter for mqmdOffset attribute.
	 * @param mqmdOffset the new value of mqmdOffset
	 */
	public void setMqmdOffset(int mqmdOffset) {
		this.mqmdOffset.setValue(mqmdOffset);
	}
	/**
	 * Gets the reference for attribute mqmdMsgflags.
	 * @return the mqmdMsgflags attribute reference
	 */
	public ElementaryRangeReference getMqmdMsgflagsReference() {
		return mqmdMsgflags.getReference();
	}

	/**
	 * Getter for mqmdMsgflags attribute.
	 * @return mqmdMsgflags attribute
	 */
	public int getMqmdMsgflags() {
		return mqmdMsgflags.getValue();
	}

	/**
	 * Setter for mqmdMsgflags attribute.
	 * @param mqmdMsgflags the new value of mqmdMsgflags
	 */
	public void setMqmdMsgflags(int mqmdMsgflags) {
		this.mqmdMsgflags.setValue(mqmdMsgflags);
	}
	/**
	 * Gets the reference for attribute mqmdOriginallength.
	 * @return the mqmdOriginallength attribute reference
	 */
	public ElementaryRangeReference getMqmdOriginallengthReference() {
		return mqmdOriginallength.getReference();
	}

	/**
	 * Getter for mqmdOriginallength attribute.
	 * @return mqmdOriginallength attribute
	 */
	public int getMqmdOriginallength() {
		return mqmdOriginallength.getValue();
	}

	/**
	 * Setter for mqmdOriginallength attribute.
	 * @param mqmdOriginallength the new value of mqmdOriginallength
	 */
	public void setMqmdOriginallength(int mqmdOriginallength) {
		this.mqmdOriginallength.setValue(mqmdOriginallength);
	}
}
