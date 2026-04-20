package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity CodatecnRec.
<pre>
 * 
 * Legacy Documentation:<br>
 *  <br>
 *   Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:59 CDT<br>
 *  <br>
 *  ****************************************************************<br>
 *   Copyright Amazon.com, Inc. or its affiliates.<br>
 *   All Rights Reserved.<br>
 *  <br>
 *   Licensed under the Apache License, Version 2.0 (the "License").<br>
 *   You may not use this file except in compliance with the License.<br>
 *   You may obtain a copy of the License at<br>
 *  <br>
 *      http://www.apache.org/licenses/LICENSE-2.0<br>
 *  <br>
 *   Unless required by applicable law or agreed to in writing,<br>
 *   software distributed under the License is distributed on an<br>
 *   "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,<br>
 *   either express or implied. See the License for the specific<br>
 *   language governing permissions and limitations under the License<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'codatecnInRec' field, <br>uml entity: com.company.app.cbact01c.business.model.CodatecnInRec
 * <br></p>
 * 
 * <p>About 'codatecnOutRec' field, <br>uml entity: com.company.app.cbact01c.business.model.CodatecnOutRec
 * <br></p>
 * 
 * <p>About 'codatecnErrorMsg' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CodatecnRec extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Group codatecnInRec = new Group(root);
	private final Elementary codatecnType = new Elementary(codatecnInRec,new AlphanumericType(1));
	private final ConditionName yyyymmddIn=new ConditionName(codatecnType,"1");
	private final ConditionName yyyyMmDdIn1=new ConditionName(codatecnType,"2");
	private final Union union = new Union(codatecnInRec);
	private final Elementary codatecnInpDate = new Elementary(union,new AlphanumericType(20));
	private final Group codatecn1inp = new Group(union);
	private final Elementary codatecn1yyyy = new Elementary(codatecn1inp,new AlphanumericType(4));
	private final Elementary codatecn1mm = new Elementary(codatecn1inp,new AlphanumericType(2));
	private final Elementary codatecn1dd = new Elementary(codatecn1inp,new AlphanumericType(2));
	private final Elementary codatecn1fil = new Elementary(codatecn1inp,new AlphanumericType(12));
	private final Group codatecn2inp = new Group(union);
	private final Elementary codatecn1oYyyy = new Elementary(codatecn2inp,new AlphanumericType(4));
	private final Elementary codatecn1iS1 = new Elementary(codatecn2inp,new AlphanumericType(1));
	private final Elementary codatecn1mm1 = new Elementary(codatecn2inp,new AlphanumericType(2));
	private final Elementary codatecn1iS2 = new Elementary(codatecn2inp,new AlphanumericType(1));
	private final Elementary codatecn2yy = new Elementary(codatecn2inp,new AlphanumericType(2));
	private final Elementary codatecn2fil = new Elementary(codatecn2inp,new AlphanumericType(10));
	private final Group codatecnOutRec = new Group(root);
	private final Elementary codatecnOuttype = new Elementary(codatecnOutRec,new AlphanumericType(1));
	private final ConditionName yyyyMmDdOp=new ConditionName(codatecnOuttype,"1");
	private final ConditionName yyyymmddOp1=new ConditionName(codatecnOuttype,"2");
	private final Union union1 = new Union(codatecnOutRec);
	private final Elementary codatecn0utDate = new Elementary(union1,new AlphanumericType(20));
	private final Group codatecn1out = new Group(union1);
	private final Elementary codatecn1oYyyy1 = new Elementary(codatecn1out,new AlphanumericType(4));
	private final Elementary codatecn1oS1 = new Elementary(codatecn1out,new AlphanumericType(1));
	private final Elementary codatecn1oMm = new Elementary(codatecn1out,new AlphanumericType(2));
	private final Elementary codatecn1oS2 = new Elementary(codatecn1out,new AlphanumericType(1));
	private final Elementary codatecn1oDd = new Elementary(codatecn1out,new AlphanumericType(2));
	private final Elementary codatecn1OFIl = new Elementary(codatecn1out,new AlphanumericType(10));
	private final Group codatecn2out = new Group(union1);
	private final Elementary codatecn2oYyyy = new Elementary(codatecn2out,new AlphanumericType(4));
	private final Elementary codatecn2oMm = new Elementary(codatecn2out,new AlphanumericType(2));
	private final Elementary codatecn2oDd = new Elementary(codatecn2out,new AlphanumericType(2));
	private final Elementary codatecn2OFIl = new Elementary(codatecn2out,new AlphanumericType(12));
	private final Elementary codatecnErrorMsg = new Elementary(root,new AlphanumericType(38));
	
	/**
	 * Instantiate a new CodatecnRec with a default record.
	 * @param configuration the configuration
	 */
	public CodatecnRec(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CodatecnRec bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CodatecnRec(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute codatecnInRec.
	 * @return the codatecnInRec attribute reference
	 */
	public RangeReference getCodatecnInRecReference() {
		return codatecnInRec.getReference();
	}	
				
	/**
	 * Setter for codatecnInRec .
	 */
   	public void setCodatecnInRec(RangeReference reference) {
       	codatecnInRec.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute codatecnType.
	 * @return the codatecnType attribute reference
	 */
	public ElementaryRangeReference getCodatecnTypeReference() {
		return codatecnType.getReference();
	}

	/**
	 * Getter for codatecnType attribute.
	 * @return codatecnType attribute
	 */
	public String getCodatecnType() {
		return codatecnType.getValue();
	}

	/**
	 * Setter for codatecnType attribute.
	 * @param codatecnType the new value of codatecnType
	 */
	public void setCodatecnType(String codatecnType) {
		this.codatecnType.setValue(codatecnType);
	}
	/**
	 * Gets the reference for attribute yyyymmddIn.
	 * @return the yyyymmddIn attribute reference
	 */
	public ConditionReference getYyyymmddInReference() {
		return codatecnType.getCondition(yyyymmddIn);	
	}

	/**
	 * Getter for yyyymmddIn attribute.
	 * @return yyyymmddIn attribute
	 */
	public boolean isYyyymmddIn() {
		return getYyyymmddInReference().getValue();	
	}

	/**
	 * Setter for yyyymmddIn attribute.
	 * @param yyyymmddIn the new value of yyyymmddIn
	 */
	public void setYyyymmddIn(boolean yyyymmddIn) {
		getYyyymmddInReference().setValue(yyyymmddIn);	
	}
	/**
	 * Gets the reference for attribute yyyyMmDdIn1.
	 * @return the yyyyMmDdIn1 attribute reference
	 */
	public ConditionReference getYyyyMmDdIn1Reference() {
		return codatecnType.getCondition(yyyyMmDdIn1);	
	}

	/**
	 * Getter for yyyyMmDdIn1 attribute.
	 * @return yyyyMmDdIn1 attribute
	 */
	public boolean isYyyyMmDdIn1() {
		return getYyyyMmDdIn1Reference().getValue();	
	}

	/**
	 * Setter for yyyyMmDdIn1 attribute.
	 * @param yyyyMmDdIn1 the new value of yyyyMmDdIn1
	 */
	public void setYyyyMmDdIn1(boolean yyyyMmDdIn1) {
		getYyyyMmDdIn1Reference().setValue(yyyyMmDdIn1);	
	}
	/**
	 * Gets the reference for attribute codatecnInpDate.
	 * @return the codatecnInpDate attribute reference
	 */
	public ElementaryRangeReference getCodatecnInpDateReference() {
		return codatecnInpDate.getReference();
	}

	/**
	 * Getter for codatecnInpDate attribute.
	 * @return codatecnInpDate attribute
	 */
	public String getCodatecnInpDate() {
		return codatecnInpDate.getValue();
	}

	/**
	 * Setter for codatecnInpDate attribute.
	 * @param codatecnInpDate the new value of codatecnInpDate
	 */
	public void setCodatecnInpDate(String codatecnInpDate) {
		this.codatecnInpDate.setValue(codatecnInpDate);
	}
	
	/**
	 * Gets the reference for attribute codatecn1inp.
	 * @return the codatecn1inp attribute reference
	 */
	public RangeReference getCodatecn1inpReference() {
		return codatecn1inp.getReference();
	}	
				
	/**
	 * Setter for codatecn1inp .
	 */
   	public void setCodatecn1inp(RangeReference reference) {
       	codatecn1inp.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute codatecn1yyyy.
	 * @return the codatecn1yyyy attribute reference
	 */
	public ElementaryRangeReference getCodatecn1yyyyReference() {
		return codatecn1yyyy.getReference();
	}

	/**
	 * Getter for codatecn1yyyy attribute.
	 * @return codatecn1yyyy attribute
	 */
	public String getCodatecn1yyyy() {
		return codatecn1yyyy.getValue();
	}

	/**
	 * Setter for codatecn1yyyy attribute.
	 * @param codatecn1yyyy the new value of codatecn1yyyy
	 */
	public void setCodatecn1yyyy(String codatecn1yyyy) {
		this.codatecn1yyyy.setValue(codatecn1yyyy);
	}
	/**
	 * Gets the reference for attribute codatecn1mm.
	 * @return the codatecn1mm attribute reference
	 */
	public ElementaryRangeReference getCodatecn1mmReference() {
		return codatecn1mm.getReference();
	}

	/**
	 * Getter for codatecn1mm attribute.
	 * @return codatecn1mm attribute
	 */
	public String getCodatecn1mm() {
		return codatecn1mm.getValue();
	}

	/**
	 * Setter for codatecn1mm attribute.
	 * @param codatecn1mm the new value of codatecn1mm
	 */
	public void setCodatecn1mm(String codatecn1mm) {
		this.codatecn1mm.setValue(codatecn1mm);
	}
	/**
	 * Gets the reference for attribute codatecn1dd.
	 * @return the codatecn1dd attribute reference
	 */
	public ElementaryRangeReference getCodatecn1ddReference() {
		return codatecn1dd.getReference();
	}

	/**
	 * Getter for codatecn1dd attribute.
	 * @return codatecn1dd attribute
	 */
	public String getCodatecn1dd() {
		return codatecn1dd.getValue();
	}

	/**
	 * Setter for codatecn1dd attribute.
	 * @param codatecn1dd the new value of codatecn1dd
	 */
	public void setCodatecn1dd(String codatecn1dd) {
		this.codatecn1dd.setValue(codatecn1dd);
	}
	/**
	 * Gets the reference for attribute codatecn1fil.
	 * @return the codatecn1fil attribute reference
	 */
	public ElementaryRangeReference getCodatecn1filReference() {
		return codatecn1fil.getReference();
	}

	/**
	 * Getter for codatecn1fil attribute.
	 * @return codatecn1fil attribute
	 */
	public String getCodatecn1fil() {
		return codatecn1fil.getValue();
	}

	/**
	 * Setter for codatecn1fil attribute.
	 * @param codatecn1fil the new value of codatecn1fil
	 */
	public void setCodatecn1fil(String codatecn1fil) {
		this.codatecn1fil.setValue(codatecn1fil);
	}
	
	/**
	 * Gets the reference for attribute codatecn2inp.
	 * @return the codatecn2inp attribute reference
	 */
	public RangeReference getCodatecn2inpReference() {
		return codatecn2inp.getReference();
	}	
				
	/**
	 * Setter for codatecn2inp .
	 */
   	public void setCodatecn2inp(RangeReference reference) {
       	codatecn2inp.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute codatecn1oYyyy.
	 * @return the codatecn1oYyyy attribute reference
	 */
	public ElementaryRangeReference getCodatecn1oYyyyReference() {
		return codatecn1oYyyy.getReference();
	}

	/**
	 * Getter for codatecn1oYyyy attribute.
	 * @return codatecn1oYyyy attribute
	 */
	public String getCodatecn1oYyyy() {
		return codatecn1oYyyy.getValue();
	}

	/**
	 * Setter for codatecn1oYyyy attribute.
	 * @param codatecn1oYyyy the new value of codatecn1oYyyy
	 */
	public void setCodatecn1oYyyy(String codatecn1oYyyy) {
		this.codatecn1oYyyy.setValue(codatecn1oYyyy);
	}
	/**
	 * Gets the reference for attribute codatecn1iS1.
	 * @return the codatecn1iS1 attribute reference
	 */
	public ElementaryRangeReference getCodatecn1iS1Reference() {
		return codatecn1iS1.getReference();
	}

	/**
	 * Getter for codatecn1iS1 attribute.
	 * @return codatecn1iS1 attribute
	 */
	public String getCodatecn1iS1() {
		return codatecn1iS1.getValue();
	}

	/**
	 * Setter for codatecn1iS1 attribute.
	 * @param codatecn1iS1 the new value of codatecn1iS1
	 */
	public void setCodatecn1iS1(String codatecn1iS1) {
		this.codatecn1iS1.setValue(codatecn1iS1);
	}
	/**
	 * Gets the reference for attribute codatecn1mm1.
	 * @return the codatecn1mm1 attribute reference
	 */
	public ElementaryRangeReference getCodatecn1mm1Reference() {
		return codatecn1mm1.getReference();
	}

	/**
	 * Getter for codatecn1mm1 attribute.
	 * @return codatecn1mm1 attribute
	 */
	public String getCodatecn1mm1() {
		return codatecn1mm1.getValue();
	}

	/**
	 * Setter for codatecn1mm1 attribute.
	 * @param codatecn1mm1 the new value of codatecn1mm1
	 */
	public void setCodatecn1mm1(String codatecn1mm1) {
		this.codatecn1mm1.setValue(codatecn1mm1);
	}
	/**
	 * Gets the reference for attribute codatecn1iS2.
	 * @return the codatecn1iS2 attribute reference
	 */
	public ElementaryRangeReference getCodatecn1iS2Reference() {
		return codatecn1iS2.getReference();
	}

	/**
	 * Getter for codatecn1iS2 attribute.
	 * @return codatecn1iS2 attribute
	 */
	public String getCodatecn1iS2() {
		return codatecn1iS2.getValue();
	}

	/**
	 * Setter for codatecn1iS2 attribute.
	 * @param codatecn1iS2 the new value of codatecn1iS2
	 */
	public void setCodatecn1iS2(String codatecn1iS2) {
		this.codatecn1iS2.setValue(codatecn1iS2);
	}
	/**
	 * Gets the reference for attribute codatecn2yy.
	 * @return the codatecn2yy attribute reference
	 */
	public ElementaryRangeReference getCodatecn2yyReference() {
		return codatecn2yy.getReference();
	}

	/**
	 * Getter for codatecn2yy attribute.
	 * @return codatecn2yy attribute
	 */
	public String getCodatecn2yy() {
		return codatecn2yy.getValue();
	}

	/**
	 * Setter for codatecn2yy attribute.
	 * @param codatecn2yy the new value of codatecn2yy
	 */
	public void setCodatecn2yy(String codatecn2yy) {
		this.codatecn2yy.setValue(codatecn2yy);
	}
	/**
	 * Gets the reference for attribute codatecn2fil.
	 * @return the codatecn2fil attribute reference
	 */
	public ElementaryRangeReference getCodatecn2filReference() {
		return codatecn2fil.getReference();
	}

	/**
	 * Getter for codatecn2fil attribute.
	 * @return codatecn2fil attribute
	 */
	public String getCodatecn2fil() {
		return codatecn2fil.getValue();
	}

	/**
	 * Setter for codatecn2fil attribute.
	 * @param codatecn2fil the new value of codatecn2fil
	 */
	public void setCodatecn2fil(String codatecn2fil) {
		this.codatecn2fil.setValue(codatecn2fil);
	}
	
	/**
	 * Gets the reference for attribute codatecnOutRec.
	 * @return the codatecnOutRec attribute reference
	 */
	public RangeReference getCodatecnOutRecReference() {
		return codatecnOutRec.getReference();
	}	
				
	/**
	 * Setter for codatecnOutRec .
	 */
   	public void setCodatecnOutRec(RangeReference reference) {
       	codatecnOutRec.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute codatecnOuttype.
	 * @return the codatecnOuttype attribute reference
	 */
	public ElementaryRangeReference getCodatecnOuttypeReference() {
		return codatecnOuttype.getReference();
	}

	/**
	 * Getter for codatecnOuttype attribute.
	 * @return codatecnOuttype attribute
	 */
	public String getCodatecnOuttype() {
		return codatecnOuttype.getValue();
	}

	/**
	 * Setter for codatecnOuttype attribute.
	 * @param codatecnOuttype the new value of codatecnOuttype
	 */
	public void setCodatecnOuttype(String codatecnOuttype) {
		this.codatecnOuttype.setValue(codatecnOuttype);
	}
	/**
	 * Gets the reference for attribute yyyyMmDdOp.
	 * @return the yyyyMmDdOp attribute reference
	 */
	public ConditionReference getYyyyMmDdOpReference() {
		return codatecnOuttype.getCondition(yyyyMmDdOp);	
	}

	/**
	 * Getter for yyyyMmDdOp attribute.
	 * @return yyyyMmDdOp attribute
	 */
	public boolean isYyyyMmDdOp() {
		return getYyyyMmDdOpReference().getValue();	
	}

	/**
	 * Setter for yyyyMmDdOp attribute.
	 * @param yyyyMmDdOp the new value of yyyyMmDdOp
	 */
	public void setYyyyMmDdOp(boolean yyyyMmDdOp) {
		getYyyyMmDdOpReference().setValue(yyyyMmDdOp);	
	}
	/**
	 * Gets the reference for attribute yyyymmddOp1.
	 * @return the yyyymmddOp1 attribute reference
	 */
	public ConditionReference getYyyymmddOp1Reference() {
		return codatecnOuttype.getCondition(yyyymmddOp1);	
	}

	/**
	 * Getter for yyyymmddOp1 attribute.
	 * @return yyyymmddOp1 attribute
	 */
	public boolean isYyyymmddOp1() {
		return getYyyymmddOp1Reference().getValue();	
	}

	/**
	 * Setter for yyyymmddOp1 attribute.
	 * @param yyyymmddOp1 the new value of yyyymmddOp1
	 */
	public void setYyyymmddOp1(boolean yyyymmddOp1) {
		getYyyymmddOp1Reference().setValue(yyyymmddOp1);	
	}
	/**
	 * Gets the reference for attribute codatecn0utDate.
	 * @return the codatecn0utDate attribute reference
	 */
	public ElementaryRangeReference getCodatecn0utDateReference() {
		return codatecn0utDate.getReference();
	}

	/**
	 * Getter for codatecn0utDate attribute.
	 * @return codatecn0utDate attribute
	 */
	public String getCodatecn0utDate() {
		return codatecn0utDate.getValue();
	}

	/**
	 * Setter for codatecn0utDate attribute.
	 * @param codatecn0utDate the new value of codatecn0utDate
	 */
	public void setCodatecn0utDate(String codatecn0utDate) {
		this.codatecn0utDate.setValue(codatecn0utDate);
	}
	
	/**
	 * Gets the reference for attribute codatecn1out.
	 * @return the codatecn1out attribute reference
	 */
	public RangeReference getCodatecn1outReference() {
		return codatecn1out.getReference();
	}	
				
	/**
	 * Setter for codatecn1out .
	 */
   	public void setCodatecn1out(RangeReference reference) {
       	codatecn1out.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute codatecn1oYyyy1.
	 * @return the codatecn1oYyyy1 attribute reference
	 */
	public ElementaryRangeReference getCodatecn1oYyyy1Reference() {
		return codatecn1oYyyy1.getReference();
	}

	/**
	 * Getter for codatecn1oYyyy1 attribute.
	 * @return codatecn1oYyyy1 attribute
	 */
	public String getCodatecn1oYyyy1() {
		return codatecn1oYyyy1.getValue();
	}

	/**
	 * Setter for codatecn1oYyyy1 attribute.
	 * @param codatecn1oYyyy1 the new value of codatecn1oYyyy1
	 */
	public void setCodatecn1oYyyy1(String codatecn1oYyyy1) {
		this.codatecn1oYyyy1.setValue(codatecn1oYyyy1);
	}
	/**
	 * Gets the reference for attribute codatecn1oS1.
	 * @return the codatecn1oS1 attribute reference
	 */
	public ElementaryRangeReference getCodatecn1oS1Reference() {
		return codatecn1oS1.getReference();
	}

	/**
	 * Getter for codatecn1oS1 attribute.
	 * @return codatecn1oS1 attribute
	 */
	public String getCodatecn1oS1() {
		return codatecn1oS1.getValue();
	}

	/**
	 * Setter for codatecn1oS1 attribute.
	 * @param codatecn1oS1 the new value of codatecn1oS1
	 */
	public void setCodatecn1oS1(String codatecn1oS1) {
		this.codatecn1oS1.setValue(codatecn1oS1);
	}
	/**
	 * Gets the reference for attribute codatecn1oMm.
	 * @return the codatecn1oMm attribute reference
	 */
	public ElementaryRangeReference getCodatecn1oMmReference() {
		return codatecn1oMm.getReference();
	}

	/**
	 * Getter for codatecn1oMm attribute.
	 * @return codatecn1oMm attribute
	 */
	public String getCodatecn1oMm() {
		return codatecn1oMm.getValue();
	}

	/**
	 * Setter for codatecn1oMm attribute.
	 * @param codatecn1oMm the new value of codatecn1oMm
	 */
	public void setCodatecn1oMm(String codatecn1oMm) {
		this.codatecn1oMm.setValue(codatecn1oMm);
	}
	/**
	 * Gets the reference for attribute codatecn1oS2.
	 * @return the codatecn1oS2 attribute reference
	 */
	public ElementaryRangeReference getCodatecn1oS2Reference() {
		return codatecn1oS2.getReference();
	}

	/**
	 * Getter for codatecn1oS2 attribute.
	 * @return codatecn1oS2 attribute
	 */
	public String getCodatecn1oS2() {
		return codatecn1oS2.getValue();
	}

	/**
	 * Setter for codatecn1oS2 attribute.
	 * @param codatecn1oS2 the new value of codatecn1oS2
	 */
	public void setCodatecn1oS2(String codatecn1oS2) {
		this.codatecn1oS2.setValue(codatecn1oS2);
	}
	/**
	 * Gets the reference for attribute codatecn1oDd.
	 * @return the codatecn1oDd attribute reference
	 */
	public ElementaryRangeReference getCodatecn1oDdReference() {
		return codatecn1oDd.getReference();
	}

	/**
	 * Getter for codatecn1oDd attribute.
	 * @return codatecn1oDd attribute
	 */
	public String getCodatecn1oDd() {
		return codatecn1oDd.getValue();
	}

	/**
	 * Setter for codatecn1oDd attribute.
	 * @param codatecn1oDd the new value of codatecn1oDd
	 */
	public void setCodatecn1oDd(String codatecn1oDd) {
		this.codatecn1oDd.setValue(codatecn1oDd);
	}
	/**
	 * Gets the reference for attribute codatecn1OFIl.
	 * @return the codatecn1OFIl attribute reference
	 */
	public ElementaryRangeReference getCodatecn1OFIlReference() {
		return codatecn1OFIl.getReference();
	}

	/**
	 * Getter for codatecn1OFIl attribute.
	 * @return codatecn1OFIl attribute
	 */
	public String getCodatecn1OFIl() {
		return codatecn1OFIl.getValue();
	}

	/**
	 * Setter for codatecn1OFIl attribute.
	 * @param codatecn1OFIl the new value of codatecn1OFIl
	 */
	public void setCodatecn1OFIl(String codatecn1OFIl) {
		this.codatecn1OFIl.setValue(codatecn1OFIl);
	}
	
	/**
	 * Gets the reference for attribute codatecn2out.
	 * @return the codatecn2out attribute reference
	 */
	public RangeReference getCodatecn2outReference() {
		return codatecn2out.getReference();
	}	
				
	/**
	 * Setter for codatecn2out .
	 */
   	public void setCodatecn2out(RangeReference reference) {
       	codatecn2out.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute codatecn2oYyyy.
	 * @return the codatecn2oYyyy attribute reference
	 */
	public ElementaryRangeReference getCodatecn2oYyyyReference() {
		return codatecn2oYyyy.getReference();
	}

	/**
	 * Getter for codatecn2oYyyy attribute.
	 * @return codatecn2oYyyy attribute
	 */
	public String getCodatecn2oYyyy() {
		return codatecn2oYyyy.getValue();
	}

	/**
	 * Setter for codatecn2oYyyy attribute.
	 * @param codatecn2oYyyy the new value of codatecn2oYyyy
	 */
	public void setCodatecn2oYyyy(String codatecn2oYyyy) {
		this.codatecn2oYyyy.setValue(codatecn2oYyyy);
	}
	/**
	 * Gets the reference for attribute codatecn2oMm.
	 * @return the codatecn2oMm attribute reference
	 */
	public ElementaryRangeReference getCodatecn2oMmReference() {
		return codatecn2oMm.getReference();
	}

	/**
	 * Getter for codatecn2oMm attribute.
	 * @return codatecn2oMm attribute
	 */
	public String getCodatecn2oMm() {
		return codatecn2oMm.getValue();
	}

	/**
	 * Setter for codatecn2oMm attribute.
	 * @param codatecn2oMm the new value of codatecn2oMm
	 */
	public void setCodatecn2oMm(String codatecn2oMm) {
		this.codatecn2oMm.setValue(codatecn2oMm);
	}
	/**
	 * Gets the reference for attribute codatecn2oDd.
	 * @return the codatecn2oDd attribute reference
	 */
	public ElementaryRangeReference getCodatecn2oDdReference() {
		return codatecn2oDd.getReference();
	}

	/**
	 * Getter for codatecn2oDd attribute.
	 * @return codatecn2oDd attribute
	 */
	public String getCodatecn2oDd() {
		return codatecn2oDd.getValue();
	}

	/**
	 * Setter for codatecn2oDd attribute.
	 * @param codatecn2oDd the new value of codatecn2oDd
	 */
	public void setCodatecn2oDd(String codatecn2oDd) {
		this.codatecn2oDd.setValue(codatecn2oDd);
	}
	/**
	 * Gets the reference for attribute codatecn2OFIl.
	 * @return the codatecn2OFIl attribute reference
	 */
	public ElementaryRangeReference getCodatecn2OFIlReference() {
		return codatecn2OFIl.getReference();
	}

	/**
	 * Getter for codatecn2OFIl attribute.
	 * @return codatecn2OFIl attribute
	 */
	public String getCodatecn2OFIl() {
		return codatecn2OFIl.getValue();
	}

	/**
	 * Setter for codatecn2OFIl attribute.
	 * @param codatecn2OFIl the new value of codatecn2OFIl
	 */
	public void setCodatecn2OFIl(String codatecn2OFIl) {
		this.codatecn2OFIl.setValue(codatecn2OFIl);
	}
	/**
	 * Gets the reference for attribute codatecnErrorMsg.
	 * @return the codatecnErrorMsg attribute reference
	 */
	public ElementaryRangeReference getCodatecnErrorMsgReference() {
		return codatecnErrorMsg.getReference();
	}

	/**
	 * Getter for codatecnErrorMsg attribute.
	 * @return codatecnErrorMsg attribute
	 */
	public String getCodatecnErrorMsg() {
		return codatecnErrorMsg.getValue();
	}

	/**
	 * Setter for codatecnErrorMsg attribute.
	 * @param codatecnErrorMsg the new value of codatecnErrorMsg
	 */
	public void setCodatecnErrorMsg(String codatecnErrorMsg) {
		this.codatecnErrorMsg.setValue(codatecnErrorMsg);
	}
}
