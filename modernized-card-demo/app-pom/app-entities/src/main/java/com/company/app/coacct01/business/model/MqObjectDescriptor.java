package com.company.app.coacct01.business.model;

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
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PointerType;
import java.math.BigDecimal;
/**
 * Data simplifier entity MqObjectDescriptor.
<pre>
 * 
 * Legacy Documentation:<br>
 *  * Ver:2 **<br>
 *  ****************************************************************<br>
 *  *  End of CMQMDV                                               *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'mqod' field, <br>uml entity: com.company.app.coacct01.business.model.Mqod
 * <br></p>
 * 
 * @see RecordEntity
 */
public class MqObjectDescriptor extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *                                                              *
	 * *                      IBM MQ for Generic                      *
	 * *                                                              *
	 * *  FILE NAME:      CMQODV                                      *
	 * *                                                              *
	 * *  DESCRIPTION:    MQOD Structure -- Object descriptor         *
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
	 * *  FUNCTION:       This file declares the structure MQOD,      *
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
	 * * CMQODV                                                       *
	 * * <END_BUILDINFO>                                              *
	 * ****************************************************************
	 * * MQOD structure
	 */
	private final Group mqod = new Group(root);
	
	/**
	 * * Structure identifier
	 */
	private final Elementary mqodStrucid = new Elementary(mqod,new AlphanumericType(4),"OD  ");
	
	/**
	 * * Structure version number
	 */
	private final Elementary mqodVersion = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Object type
	 */
	private final Elementary mqodObjecttype = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Object name
	 */
	private final Elementary mqodObjectname = new Elementary(mqod,new AlphanumericType(48)," ");
	
	/**
	 * * Object queue manager name
	 */
	private final Elementary mqodObjectqmgrname = new Elementary(mqod,new AlphanumericType(48)," ");
	
	/**
	 * * Dynamic queue name
	 */
	private final Elementary mqodDynamicqname = new Elementary(mqod,new AlphanumericType(48),"AMQ.*");
	
	/**
	 * * Alternate user identifier
	 */
	private final Elementary mqodAlternateuserid = new Elementary(mqod,new AlphanumericType(12)," ");
	
	/**
	 * * Ver:1 **
	 * * Number of object records present
	 */
	private final Elementary mqodRecspresent = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Number of local queues opened successfully
	 */
	private final Elementary mqodKnowndestcount = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Number of remote queues opened
	 */
	private final Elementary mqodUnknowndestcount = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Number of queues that failed to open
	 */
	private final Elementary mqodInvaliddestcount = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Offset of first object record from start of MQOD
	 */
	private final Elementary mqodObjectrecoffset = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Offset of first response record from start of MQOD
	 */
	private final Elementary mqodResponserecoffset = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Address of first object record
	 */
	private final Elementary mqodObjectrecptr = new Elementary(mqod,new PointerType(getConfiguration()),new BigDecimal("0"));
	
	/**
	 * * Address of first response record
	 */
	private final Elementary mqodResponserecptr = new Elementary(mqod,new PointerType(getConfiguration()),new BigDecimal("0"));
	
	/**
	 * * Ver:2 **
	 * * Alternate security identifier
	 */
	private final Elementary mqodAlternatesecurityid = new Elementary(mqod,new AlphanumericType(40),Record.LOW_VALUES);
	
	/**
	 * * Resolved queue name
	 */
	private final Elementary mqodResolvedqname = new Elementary(mqod,new AlphanumericType(48)," ");
	
	/**
	 * * Resolved queue manager name
	 */
	private final Elementary mqodResolvedqmgrname = new Elementary(mqod,new AlphanumericType(48)," ");
	
	/**
	 * * Ver:3 **
	 * * Object long name
	 */
	private final Group mqodObjectstring = new Group(mqod);
	
	/**
	 * * Address of variable length string
	 */
	private final Elementary mqodObjectstringVsptr = new Elementary(mqodObjectstring,new PointerType(getConfiguration()),new BigDecimal("0"));
	
	/**
	 * * Offset of variable length string
	 */
	private final Elementary mqodObjectstringVsoffset = new Elementary(mqodObjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Size of buffer
	 */
	private final Elementary mqodObjectstringVsbufsize = new Elementary(mqodObjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Length of variable length string
	 */
	private final Elementary mqodObjectstringVslength = new Elementary(mqodObjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * CCSID of variable length string
	 */
	private final Elementary mqodObjectstringVsccsid = new Elementary(mqodObjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	
	/**
	 * * Message Selector
	 */
	private final Group mqodSelectionstring = new Group(mqod);
	
	/**
	 * * Address of variable length string
	 */
	private final Elementary mqodSelectionstringVsptr = new Elementary(mqodSelectionstring,new PointerType(getConfiguration()),new BigDecimal("0"));
	
	/**
	 * * Offset of variable length string
	 */
	private final Elementary mqodSelectionstringVsoffset = new Elementary(mqodSelectionstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Size of buffer
	 */
	private final Elementary mqodSelectionstringVsbufsize = new Elementary(mqodSelectionstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Length of variable length string
	 */
	private final Elementary mqodSelectionstringVslength = new Elementary(mqodSelectionstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * CCSID of variable length string
	 */
	private final Elementary mqodSelectionstringVsccsid = new Elementary(mqodSelectionstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	
	/**
	 * * Resolved long object name
	 */
	private final Group mqodResobjectstring = new Group(mqod);
	
	/**
	 * * Address of variable length string
	 */
	private final Elementary mqodResobjectstringVsptr = new Elementary(mqodResobjectstring,new PointerType(getConfiguration()),new BigDecimal("0"));
	
	/**
	 * * Offset of variable length string
	 */
	private final Elementary mqodResobjectstringVsoffset = new Elementary(mqodResobjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Size of buffer
	 */
	private final Elementary mqodResobjectstringVsbufsize = new Elementary(mqodResobjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Length of variable length string
	 */
	private final Elementary mqodResobjectstringVslength = new Elementary(mqodResobjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * CCSID of variable length string
	 */
	private final Elementary mqodResobjectstringVsccsid = new Elementary(mqodResobjectstring,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	
	/**
	 * * Alias queue resolved object type
	 */
	private final Elementary mqodResolvedtype = new Elementary(mqod,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new MqObjectDescriptor with a default record.
	 * @param configuration the configuration
	 */
	public MqObjectDescriptor(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqObjectDescriptor bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqObjectDescriptor(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute mqod.
	 * @return the mqod attribute reference
	 */
	public RangeReference getMqodReference() {
		return mqod.getReference();
	}	
				
	/**
	 * Setter for mqod .
	 */
   	public void setMqod(RangeReference reference) {
       	mqod.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqodStrucid.
	 * @return the mqodStrucid attribute reference
	 */
	public ElementaryRangeReference getMqodStrucidReference() {
		return mqodStrucid.getReference();
	}

	/**
	 * Getter for mqodStrucid attribute.
	 * @return mqodStrucid attribute
	 */
	public String getMqodStrucid() {
		return mqodStrucid.getValue();
	}

	/**
	 * Setter for mqodStrucid attribute.
	 * @param mqodStrucid the new value of mqodStrucid
	 */
	public void setMqodStrucid(String mqodStrucid) {
		this.mqodStrucid.setValue(mqodStrucid);
	}
	/**
	 * Gets the reference for attribute mqodVersion.
	 * @return the mqodVersion attribute reference
	 */
	public ElementaryRangeReference getMqodVersionReference() {
		return mqodVersion.getReference();
	}

	/**
	 * Getter for mqodVersion attribute.
	 * @return mqodVersion attribute
	 */
	public int getMqodVersion() {
		return mqodVersion.getValue();
	}

	/**
	 * Setter for mqodVersion attribute.
	 * @param mqodVersion the new value of mqodVersion
	 */
	public void setMqodVersion(int mqodVersion) {
		this.mqodVersion.setValue(mqodVersion);
	}
	/**
	 * Gets the reference for attribute mqodObjecttype.
	 * @return the mqodObjecttype attribute reference
	 */
	public ElementaryRangeReference getMqodObjecttypeReference() {
		return mqodObjecttype.getReference();
	}

	/**
	 * Getter for mqodObjecttype attribute.
	 * @return mqodObjecttype attribute
	 */
	public int getMqodObjecttype() {
		return mqodObjecttype.getValue();
	}

	/**
	 * Setter for mqodObjecttype attribute.
	 * @param mqodObjecttype the new value of mqodObjecttype
	 */
	public void setMqodObjecttype(int mqodObjecttype) {
		this.mqodObjecttype.setValue(mqodObjecttype);
	}
	/**
	 * Gets the reference for attribute mqodObjectname.
	 * @return the mqodObjectname attribute reference
	 */
	public ElementaryRangeReference getMqodObjectnameReference() {
		return mqodObjectname.getReference();
	}

	/**
	 * Getter for mqodObjectname attribute.
	 * @return mqodObjectname attribute
	 */
	public String getMqodObjectname() {
		return mqodObjectname.getValue();
	}

	/**
	 * Setter for mqodObjectname attribute.
	 * @param mqodObjectname the new value of mqodObjectname
	 */
	public void setMqodObjectname(String mqodObjectname) {
		this.mqodObjectname.setValue(mqodObjectname);
	}
	/**
	 * Gets the reference for attribute mqodObjectqmgrname.
	 * @return the mqodObjectqmgrname attribute reference
	 */
	public ElementaryRangeReference getMqodObjectqmgrnameReference() {
		return mqodObjectqmgrname.getReference();
	}

	/**
	 * Getter for mqodObjectqmgrname attribute.
	 * @return mqodObjectqmgrname attribute
	 */
	public String getMqodObjectqmgrname() {
		return mqodObjectqmgrname.getValue();
	}

	/**
	 * Setter for mqodObjectqmgrname attribute.
	 * @param mqodObjectqmgrname the new value of mqodObjectqmgrname
	 */
	public void setMqodObjectqmgrname(String mqodObjectqmgrname) {
		this.mqodObjectqmgrname.setValue(mqodObjectqmgrname);
	}
	/**
	 * Gets the reference for attribute mqodDynamicqname.
	 * @return the mqodDynamicqname attribute reference
	 */
	public ElementaryRangeReference getMqodDynamicqnameReference() {
		return mqodDynamicqname.getReference();
	}

	/**
	 * Getter for mqodDynamicqname attribute.
	 * @return mqodDynamicqname attribute
	 */
	public String getMqodDynamicqname() {
		return mqodDynamicqname.getValue();
	}

	/**
	 * Setter for mqodDynamicqname attribute.
	 * @param mqodDynamicqname the new value of mqodDynamicqname
	 */
	public void setMqodDynamicqname(String mqodDynamicqname) {
		this.mqodDynamicqname.setValue(mqodDynamicqname);
	}
	/**
	 * Gets the reference for attribute mqodAlternateuserid.
	 * @return the mqodAlternateuserid attribute reference
	 */
	public ElementaryRangeReference getMqodAlternateuseridReference() {
		return mqodAlternateuserid.getReference();
	}

	/**
	 * Getter for mqodAlternateuserid attribute.
	 * @return mqodAlternateuserid attribute
	 */
	public String getMqodAlternateuserid() {
		return mqodAlternateuserid.getValue();
	}

	/**
	 * Setter for mqodAlternateuserid attribute.
	 * @param mqodAlternateuserid the new value of mqodAlternateuserid
	 */
	public void setMqodAlternateuserid(String mqodAlternateuserid) {
		this.mqodAlternateuserid.setValue(mqodAlternateuserid);
	}
	/**
	 * Gets the reference for attribute mqodRecspresent.
	 * @return the mqodRecspresent attribute reference
	 */
	public ElementaryRangeReference getMqodRecspresentReference() {
		return mqodRecspresent.getReference();
	}

	/**
	 * Getter for mqodRecspresent attribute.
	 * @return mqodRecspresent attribute
	 */
	public int getMqodRecspresent() {
		return mqodRecspresent.getValue();
	}

	/**
	 * Setter for mqodRecspresent attribute.
	 * @param mqodRecspresent the new value of mqodRecspresent
	 */
	public void setMqodRecspresent(int mqodRecspresent) {
		this.mqodRecspresent.setValue(mqodRecspresent);
	}
	/**
	 * Gets the reference for attribute mqodKnowndestcount.
	 * @return the mqodKnowndestcount attribute reference
	 */
	public ElementaryRangeReference getMqodKnowndestcountReference() {
		return mqodKnowndestcount.getReference();
	}

	/**
	 * Getter for mqodKnowndestcount attribute.
	 * @return mqodKnowndestcount attribute
	 */
	public int getMqodKnowndestcount() {
		return mqodKnowndestcount.getValue();
	}

	/**
	 * Setter for mqodKnowndestcount attribute.
	 * @param mqodKnowndestcount the new value of mqodKnowndestcount
	 */
	public void setMqodKnowndestcount(int mqodKnowndestcount) {
		this.mqodKnowndestcount.setValue(mqodKnowndestcount);
	}
	/**
	 * Gets the reference for attribute mqodUnknowndestcount.
	 * @return the mqodUnknowndestcount attribute reference
	 */
	public ElementaryRangeReference getMqodUnknowndestcountReference() {
		return mqodUnknowndestcount.getReference();
	}

	/**
	 * Getter for mqodUnknowndestcount attribute.
	 * @return mqodUnknowndestcount attribute
	 */
	public int getMqodUnknowndestcount() {
		return mqodUnknowndestcount.getValue();
	}

	/**
	 * Setter for mqodUnknowndestcount attribute.
	 * @param mqodUnknowndestcount the new value of mqodUnknowndestcount
	 */
	public void setMqodUnknowndestcount(int mqodUnknowndestcount) {
		this.mqodUnknowndestcount.setValue(mqodUnknowndestcount);
	}
	/**
	 * Gets the reference for attribute mqodInvaliddestcount.
	 * @return the mqodInvaliddestcount attribute reference
	 */
	public ElementaryRangeReference getMqodInvaliddestcountReference() {
		return mqodInvaliddestcount.getReference();
	}

	/**
	 * Getter for mqodInvaliddestcount attribute.
	 * @return mqodInvaliddestcount attribute
	 */
	public int getMqodInvaliddestcount() {
		return mqodInvaliddestcount.getValue();
	}

	/**
	 * Setter for mqodInvaliddestcount attribute.
	 * @param mqodInvaliddestcount the new value of mqodInvaliddestcount
	 */
	public void setMqodInvaliddestcount(int mqodInvaliddestcount) {
		this.mqodInvaliddestcount.setValue(mqodInvaliddestcount);
	}
	/**
	 * Gets the reference for attribute mqodObjectrecoffset.
	 * @return the mqodObjectrecoffset attribute reference
	 */
	public ElementaryRangeReference getMqodObjectrecoffsetReference() {
		return mqodObjectrecoffset.getReference();
	}

	/**
	 * Getter for mqodObjectrecoffset attribute.
	 * @return mqodObjectrecoffset attribute
	 */
	public int getMqodObjectrecoffset() {
		return mqodObjectrecoffset.getValue();
	}

	/**
	 * Setter for mqodObjectrecoffset attribute.
	 * @param mqodObjectrecoffset the new value of mqodObjectrecoffset
	 */
	public void setMqodObjectrecoffset(int mqodObjectrecoffset) {
		this.mqodObjectrecoffset.setValue(mqodObjectrecoffset);
	}
	/**
	 * Gets the reference for attribute mqodResponserecoffset.
	 * @return the mqodResponserecoffset attribute reference
	 */
	public ElementaryRangeReference getMqodResponserecoffsetReference() {
		return mqodResponserecoffset.getReference();
	}

	/**
	 * Getter for mqodResponserecoffset attribute.
	 * @return mqodResponserecoffset attribute
	 */
	public int getMqodResponserecoffset() {
		return mqodResponserecoffset.getValue();
	}

	/**
	 * Setter for mqodResponserecoffset attribute.
	 * @param mqodResponserecoffset the new value of mqodResponserecoffset
	 */
	public void setMqodResponserecoffset(int mqodResponserecoffset) {
		this.mqodResponserecoffset.setValue(mqodResponserecoffset);
	}
	/**
	 * Gets the reference for attribute mqodObjectrecptr.
	 * @return the mqodObjectrecptr attribute reference
	 */
	public ElementaryRangeReference getMqodObjectrecptrReference() {
		return mqodObjectrecptr.getReference();
	}

	/**
	 * Getter for mqodObjectrecptr attribute.
	 * @return mqodObjectrecptr attribute
	 */
	public Integer getMqodObjectrecptr() {
		return mqodObjectrecptr.getValue();
	}

	/**
	 * Setter for mqodObjectrecptr attribute.
	 * @param mqodObjectrecptr the new value of mqodObjectrecptr
	 */
	public void setMqodObjectrecptr(Integer mqodObjectrecptr) {
		this.mqodObjectrecptr.setValue(mqodObjectrecptr);
	}
	/**
	 * Gets the reference for attribute mqodResponserecptr.
	 * @return the mqodResponserecptr attribute reference
	 */
	public ElementaryRangeReference getMqodResponserecptrReference() {
		return mqodResponserecptr.getReference();
	}

	/**
	 * Getter for mqodResponserecptr attribute.
	 * @return mqodResponserecptr attribute
	 */
	public Integer getMqodResponserecptr() {
		return mqodResponserecptr.getValue();
	}

	/**
	 * Setter for mqodResponserecptr attribute.
	 * @param mqodResponserecptr the new value of mqodResponserecptr
	 */
	public void setMqodResponserecptr(Integer mqodResponserecptr) {
		this.mqodResponserecptr.setValue(mqodResponserecptr);
	}
	/**
	 * Gets the reference for attribute mqodAlternatesecurityid.
	 * @return the mqodAlternatesecurityid attribute reference
	 */
	public ElementaryRangeReference getMqodAlternatesecurityidReference() {
		return mqodAlternatesecurityid.getReference();
	}

	/**
	 * Getter for mqodAlternatesecurityid attribute.
	 * @return mqodAlternatesecurityid attribute
	 */
	public String getMqodAlternatesecurityid() {
		return mqodAlternatesecurityid.getValue();
	}

	/**
	 * Setter for mqodAlternatesecurityid attribute.
	 * @param mqodAlternatesecurityid the new value of mqodAlternatesecurityid
	 */
	public void setMqodAlternatesecurityid(String mqodAlternatesecurityid) {
		this.mqodAlternatesecurityid.setValue(mqodAlternatesecurityid);
	}
	/**
	 * Gets the reference for attribute mqodResolvedqname.
	 * @return the mqodResolvedqname attribute reference
	 */
	public ElementaryRangeReference getMqodResolvedqnameReference() {
		return mqodResolvedqname.getReference();
	}

	/**
	 * Getter for mqodResolvedqname attribute.
	 * @return mqodResolvedqname attribute
	 */
	public String getMqodResolvedqname() {
		return mqodResolvedqname.getValue();
	}

	/**
	 * Setter for mqodResolvedqname attribute.
	 * @param mqodResolvedqname the new value of mqodResolvedqname
	 */
	public void setMqodResolvedqname(String mqodResolvedqname) {
		this.mqodResolvedqname.setValue(mqodResolvedqname);
	}
	/**
	 * Gets the reference for attribute mqodResolvedqmgrname.
	 * @return the mqodResolvedqmgrname attribute reference
	 */
	public ElementaryRangeReference getMqodResolvedqmgrnameReference() {
		return mqodResolvedqmgrname.getReference();
	}

	/**
	 * Getter for mqodResolvedqmgrname attribute.
	 * @return mqodResolvedqmgrname attribute
	 */
	public String getMqodResolvedqmgrname() {
		return mqodResolvedqmgrname.getValue();
	}

	/**
	 * Setter for mqodResolvedqmgrname attribute.
	 * @param mqodResolvedqmgrname the new value of mqodResolvedqmgrname
	 */
	public void setMqodResolvedqmgrname(String mqodResolvedqmgrname) {
		this.mqodResolvedqmgrname.setValue(mqodResolvedqmgrname);
	}
	
	/**
	 * Gets the reference for attribute mqodObjectstring.
	 * @return the mqodObjectstring attribute reference
	 */
	public RangeReference getMqodObjectstringReference() {
		return mqodObjectstring.getReference();
	}	
				
	/**
	 * Setter for mqodObjectstring .
	 */
   	public void setMqodObjectstring(RangeReference reference) {
       	mqodObjectstring.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqodObjectstringVsptr.
	 * @return the mqodObjectstringVsptr attribute reference
	 */
	public ElementaryRangeReference getMqodObjectstringVsptrReference() {
		return mqodObjectstringVsptr.getReference();
	}

	/**
	 * Getter for mqodObjectstringVsptr attribute.
	 * @return mqodObjectstringVsptr attribute
	 */
	public Integer getMqodObjectstringVsptr() {
		return mqodObjectstringVsptr.getValue();
	}

	/**
	 * Setter for mqodObjectstringVsptr attribute.
	 * @param mqodObjectstringVsptr the new value of mqodObjectstringVsptr
	 */
	public void setMqodObjectstringVsptr(Integer mqodObjectstringVsptr) {
		this.mqodObjectstringVsptr.setValue(mqodObjectstringVsptr);
	}
	/**
	 * Gets the reference for attribute mqodObjectstringVsoffset.
	 * @return the mqodObjectstringVsoffset attribute reference
	 */
	public ElementaryRangeReference getMqodObjectstringVsoffsetReference() {
		return mqodObjectstringVsoffset.getReference();
	}

	/**
	 * Getter for mqodObjectstringVsoffset attribute.
	 * @return mqodObjectstringVsoffset attribute
	 */
	public int getMqodObjectstringVsoffset() {
		return mqodObjectstringVsoffset.getValue();
	}

	/**
	 * Setter for mqodObjectstringVsoffset attribute.
	 * @param mqodObjectstringVsoffset the new value of mqodObjectstringVsoffset
	 */
	public void setMqodObjectstringVsoffset(int mqodObjectstringVsoffset) {
		this.mqodObjectstringVsoffset.setValue(mqodObjectstringVsoffset);
	}
	/**
	 * Gets the reference for attribute mqodObjectstringVsbufsize.
	 * @return the mqodObjectstringVsbufsize attribute reference
	 */
	public ElementaryRangeReference getMqodObjectstringVsbufsizeReference() {
		return mqodObjectstringVsbufsize.getReference();
	}

	/**
	 * Getter for mqodObjectstringVsbufsize attribute.
	 * @return mqodObjectstringVsbufsize attribute
	 */
	public int getMqodObjectstringVsbufsize() {
		return mqodObjectstringVsbufsize.getValue();
	}

	/**
	 * Setter for mqodObjectstringVsbufsize attribute.
	 * @param mqodObjectstringVsbufsize the new value of mqodObjectstringVsbufsize
	 */
	public void setMqodObjectstringVsbufsize(int mqodObjectstringVsbufsize) {
		this.mqodObjectstringVsbufsize.setValue(mqodObjectstringVsbufsize);
	}
	/**
	 * Gets the reference for attribute mqodObjectstringVslength.
	 * @return the mqodObjectstringVslength attribute reference
	 */
	public ElementaryRangeReference getMqodObjectstringVslengthReference() {
		return mqodObjectstringVslength.getReference();
	}

	/**
	 * Getter for mqodObjectstringVslength attribute.
	 * @return mqodObjectstringVslength attribute
	 */
	public int getMqodObjectstringVslength() {
		return mqodObjectstringVslength.getValue();
	}

	/**
	 * Setter for mqodObjectstringVslength attribute.
	 * @param mqodObjectstringVslength the new value of mqodObjectstringVslength
	 */
	public void setMqodObjectstringVslength(int mqodObjectstringVslength) {
		this.mqodObjectstringVslength.setValue(mqodObjectstringVslength);
	}
	/**
	 * Gets the reference for attribute mqodObjectstringVsccsid.
	 * @return the mqodObjectstringVsccsid attribute reference
	 */
	public ElementaryRangeReference getMqodObjectstringVsccsidReference() {
		return mqodObjectstringVsccsid.getReference();
	}

	/**
	 * Getter for mqodObjectstringVsccsid attribute.
	 * @return mqodObjectstringVsccsid attribute
	 */
	public int getMqodObjectstringVsccsid() {
		return mqodObjectstringVsccsid.getValue();
	}

	/**
	 * Setter for mqodObjectstringVsccsid attribute.
	 * @param mqodObjectstringVsccsid the new value of mqodObjectstringVsccsid
	 */
	public void setMqodObjectstringVsccsid(int mqodObjectstringVsccsid) {
		this.mqodObjectstringVsccsid.setValue(mqodObjectstringVsccsid);
	}
	
	/**
	 * Gets the reference for attribute mqodSelectionstring.
	 * @return the mqodSelectionstring attribute reference
	 */
	public RangeReference getMqodSelectionstringReference() {
		return mqodSelectionstring.getReference();
	}	
				
	/**
	 * Setter for mqodSelectionstring .
	 */
   	public void setMqodSelectionstring(RangeReference reference) {
       	mqodSelectionstring.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqodSelectionstringVsptr.
	 * @return the mqodSelectionstringVsptr attribute reference
	 */
	public ElementaryRangeReference getMqodSelectionstringVsptrReference() {
		return mqodSelectionstringVsptr.getReference();
	}

	/**
	 * Getter for mqodSelectionstringVsptr attribute.
	 * @return mqodSelectionstringVsptr attribute
	 */
	public Integer getMqodSelectionstringVsptr() {
		return mqodSelectionstringVsptr.getValue();
	}

	/**
	 * Setter for mqodSelectionstringVsptr attribute.
	 * @param mqodSelectionstringVsptr the new value of mqodSelectionstringVsptr
	 */
	public void setMqodSelectionstringVsptr(Integer mqodSelectionstringVsptr) {
		this.mqodSelectionstringVsptr.setValue(mqodSelectionstringVsptr);
	}
	/**
	 * Gets the reference for attribute mqodSelectionstringVsoffset.
	 * @return the mqodSelectionstringVsoffset attribute reference
	 */
	public ElementaryRangeReference getMqodSelectionstringVsoffsetReference() {
		return mqodSelectionstringVsoffset.getReference();
	}

	/**
	 * Getter for mqodSelectionstringVsoffset attribute.
	 * @return mqodSelectionstringVsoffset attribute
	 */
	public int getMqodSelectionstringVsoffset() {
		return mqodSelectionstringVsoffset.getValue();
	}

	/**
	 * Setter for mqodSelectionstringVsoffset attribute.
	 * @param mqodSelectionstringVsoffset the new value of mqodSelectionstringVsoffset
	 */
	public void setMqodSelectionstringVsoffset(int mqodSelectionstringVsoffset) {
		this.mqodSelectionstringVsoffset.setValue(mqodSelectionstringVsoffset);
	}
	/**
	 * Gets the reference for attribute mqodSelectionstringVsbufsize.
	 * @return the mqodSelectionstringVsbufsize attribute reference
	 */
	public ElementaryRangeReference getMqodSelectionstringVsbufsizeReference() {
		return mqodSelectionstringVsbufsize.getReference();
	}

	/**
	 * Getter for mqodSelectionstringVsbufsize attribute.
	 * @return mqodSelectionstringVsbufsize attribute
	 */
	public int getMqodSelectionstringVsbufsize() {
		return mqodSelectionstringVsbufsize.getValue();
	}

	/**
	 * Setter for mqodSelectionstringVsbufsize attribute.
	 * @param mqodSelectionstringVsbufsize the new value of mqodSelectionstringVsbufsize
	 */
	public void setMqodSelectionstringVsbufsize(int mqodSelectionstringVsbufsize) {
		this.mqodSelectionstringVsbufsize.setValue(mqodSelectionstringVsbufsize);
	}
	/**
	 * Gets the reference for attribute mqodSelectionstringVslength.
	 * @return the mqodSelectionstringVslength attribute reference
	 */
	public ElementaryRangeReference getMqodSelectionstringVslengthReference() {
		return mqodSelectionstringVslength.getReference();
	}

	/**
	 * Getter for mqodSelectionstringVslength attribute.
	 * @return mqodSelectionstringVslength attribute
	 */
	public int getMqodSelectionstringVslength() {
		return mqodSelectionstringVslength.getValue();
	}

	/**
	 * Setter for mqodSelectionstringVslength attribute.
	 * @param mqodSelectionstringVslength the new value of mqodSelectionstringVslength
	 */
	public void setMqodSelectionstringVslength(int mqodSelectionstringVslength) {
		this.mqodSelectionstringVslength.setValue(mqodSelectionstringVslength);
	}
	/**
	 * Gets the reference for attribute mqodSelectionstringVsccsid.
	 * @return the mqodSelectionstringVsccsid attribute reference
	 */
	public ElementaryRangeReference getMqodSelectionstringVsccsidReference() {
		return mqodSelectionstringVsccsid.getReference();
	}

	/**
	 * Getter for mqodSelectionstringVsccsid attribute.
	 * @return mqodSelectionstringVsccsid attribute
	 */
	public int getMqodSelectionstringVsccsid() {
		return mqodSelectionstringVsccsid.getValue();
	}

	/**
	 * Setter for mqodSelectionstringVsccsid attribute.
	 * @param mqodSelectionstringVsccsid the new value of mqodSelectionstringVsccsid
	 */
	public void setMqodSelectionstringVsccsid(int mqodSelectionstringVsccsid) {
		this.mqodSelectionstringVsccsid.setValue(mqodSelectionstringVsccsid);
	}
	
	/**
	 * Gets the reference for attribute mqodResobjectstring.
	 * @return the mqodResobjectstring attribute reference
	 */
	public RangeReference getMqodResobjectstringReference() {
		return mqodResobjectstring.getReference();
	}	
				
	/**
	 * Setter for mqodResobjectstring .
	 */
   	public void setMqodResobjectstring(RangeReference reference) {
       	mqodResobjectstring.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute mqodResobjectstringVsptr.
	 * @return the mqodResobjectstringVsptr attribute reference
	 */
	public ElementaryRangeReference getMqodResobjectstringVsptrReference() {
		return mqodResobjectstringVsptr.getReference();
	}

	/**
	 * Getter for mqodResobjectstringVsptr attribute.
	 * @return mqodResobjectstringVsptr attribute
	 */
	public Integer getMqodResobjectstringVsptr() {
		return mqodResobjectstringVsptr.getValue();
	}

	/**
	 * Setter for mqodResobjectstringVsptr attribute.
	 * @param mqodResobjectstringVsptr the new value of mqodResobjectstringVsptr
	 */
	public void setMqodResobjectstringVsptr(Integer mqodResobjectstringVsptr) {
		this.mqodResobjectstringVsptr.setValue(mqodResobjectstringVsptr);
	}
	/**
	 * Gets the reference for attribute mqodResobjectstringVsoffset.
	 * @return the mqodResobjectstringVsoffset attribute reference
	 */
	public ElementaryRangeReference getMqodResobjectstringVsoffsetReference() {
		return mqodResobjectstringVsoffset.getReference();
	}

	/**
	 * Getter for mqodResobjectstringVsoffset attribute.
	 * @return mqodResobjectstringVsoffset attribute
	 */
	public int getMqodResobjectstringVsoffset() {
		return mqodResobjectstringVsoffset.getValue();
	}

	/**
	 * Setter for mqodResobjectstringVsoffset attribute.
	 * @param mqodResobjectstringVsoffset the new value of mqodResobjectstringVsoffset
	 */
	public void setMqodResobjectstringVsoffset(int mqodResobjectstringVsoffset) {
		this.mqodResobjectstringVsoffset.setValue(mqodResobjectstringVsoffset);
	}
	/**
	 * Gets the reference for attribute mqodResobjectstringVsbufsize.
	 * @return the mqodResobjectstringVsbufsize attribute reference
	 */
	public ElementaryRangeReference getMqodResobjectstringVsbufsizeReference() {
		return mqodResobjectstringVsbufsize.getReference();
	}

	/**
	 * Getter for mqodResobjectstringVsbufsize attribute.
	 * @return mqodResobjectstringVsbufsize attribute
	 */
	public int getMqodResobjectstringVsbufsize() {
		return mqodResobjectstringVsbufsize.getValue();
	}

	/**
	 * Setter for mqodResobjectstringVsbufsize attribute.
	 * @param mqodResobjectstringVsbufsize the new value of mqodResobjectstringVsbufsize
	 */
	public void setMqodResobjectstringVsbufsize(int mqodResobjectstringVsbufsize) {
		this.mqodResobjectstringVsbufsize.setValue(mqodResobjectstringVsbufsize);
	}
	/**
	 * Gets the reference for attribute mqodResobjectstringVslength.
	 * @return the mqodResobjectstringVslength attribute reference
	 */
	public ElementaryRangeReference getMqodResobjectstringVslengthReference() {
		return mqodResobjectstringVslength.getReference();
	}

	/**
	 * Getter for mqodResobjectstringVslength attribute.
	 * @return mqodResobjectstringVslength attribute
	 */
	public int getMqodResobjectstringVslength() {
		return mqodResobjectstringVslength.getValue();
	}

	/**
	 * Setter for mqodResobjectstringVslength attribute.
	 * @param mqodResobjectstringVslength the new value of mqodResobjectstringVslength
	 */
	public void setMqodResobjectstringVslength(int mqodResobjectstringVslength) {
		this.mqodResobjectstringVslength.setValue(mqodResobjectstringVslength);
	}
	/**
	 * Gets the reference for attribute mqodResobjectstringVsccsid.
	 * @return the mqodResobjectstringVsccsid attribute reference
	 */
	public ElementaryRangeReference getMqodResobjectstringVsccsidReference() {
		return mqodResobjectstringVsccsid.getReference();
	}

	/**
	 * Getter for mqodResobjectstringVsccsid attribute.
	 * @return mqodResobjectstringVsccsid attribute
	 */
	public int getMqodResobjectstringVsccsid() {
		return mqodResobjectstringVsccsid.getValue();
	}

	/**
	 * Setter for mqodResobjectstringVsccsid attribute.
	 * @param mqodResobjectstringVsccsid the new value of mqodResobjectstringVsccsid
	 */
	public void setMqodResobjectstringVsccsid(int mqodResobjectstringVsccsid) {
		this.mqodResobjectstringVsccsid.setValue(mqodResobjectstringVsccsid);
	}
	/**
	 * Gets the reference for attribute mqodResolvedtype.
	 * @return the mqodResolvedtype attribute reference
	 */
	public ElementaryRangeReference getMqodResolvedtypeReference() {
		return mqodResolvedtype.getReference();
	}

	/**
	 * Getter for mqodResolvedtype attribute.
	 * @return mqodResolvedtype attribute
	 */
	public int getMqodResolvedtype() {
		return mqodResolvedtype.getValue();
	}

	/**
	 * Setter for mqodResolvedtype attribute.
	 * @param mqodResolvedtype the new value of mqodResolvedtype
	 */
	public void setMqodResolvedtype(int mqodResolvedtype) {
		this.mqodResolvedtype.setValue(mqodResolvedtype);
	}
}
