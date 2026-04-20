package com.company.app.paudbunl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity Pautbpcb.
<pre>
 * 
 * Legacy Documentation:<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
 *   PCB MASKS FOLLOW<br>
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
 * <p>About 'pautDbdname' field, <br>
 * </p>
 * 
 * <p>About 'pautSegLevel' field, <br>
 * </p>
 * 
 * <p>About 'pautPcbStatus' field, <br>
 * </p>
 * 
 * <p>About 'pautPcbProcopt' field, <br>
 * </p>
 * 
 * <p>About 'pautSegName' field, <br>
 * </p>
 * 
 * <p>About 'pautKeyfbName' field, <br>
 * </p>
 * 
 * <p>About 'pautNumSensegs' field, <br>
 * </p>
 * 
 * <p>About 'pautKeyfb' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Pautbpcb extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary pautDbdname = new Elementary(root,new AlphanumericType(8));
	private final Elementary pautSegLevel = new Elementary(root,new AlphanumericType(2));
	private final Elementary pautPcbStatus = new Elementary(root,new AlphanumericType(2));
	private final Elementary pautPcbProcopt = new Elementary(root,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary pautSegName = new Elementary(root,new AlphanumericType(8));
	private final Elementary pautKeyfbName = new Elementary(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary pautNumSensegs = new Elementary(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary pautKeyfb = new Elementary(root,new AlphanumericType(255));
	
	/**
	 * Instantiate a new Pautbpcb with a default record.
	 * @param configuration the configuration
	 */
	public Pautbpcb(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Pautbpcb bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Pautbpcb(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute pautDbdname.
	 * @return the pautDbdname attribute reference
	 */
	public ElementaryRangeReference getPautDbdnameReference() {
		return pautDbdname.getReference();
	}

	/**
	 * Getter for pautDbdname attribute.
	 * @return pautDbdname attribute
	 */
	public String getPautDbdname() {
		return pautDbdname.getValue();
	}

	/**
	 * Setter for pautDbdname attribute.
	 * @param pautDbdname the new value of pautDbdname
	 */
	public void setPautDbdname(String pautDbdname) {
		this.pautDbdname.setValue(pautDbdname);
	}
	/**
	 * Gets the reference for attribute pautSegLevel.
	 * @return the pautSegLevel attribute reference
	 */
	public ElementaryRangeReference getPautSegLevelReference() {
		return pautSegLevel.getReference();
	}

	/**
	 * Getter for pautSegLevel attribute.
	 * @return pautSegLevel attribute
	 */
	public String getPautSegLevel() {
		return pautSegLevel.getValue();
	}

	/**
	 * Setter for pautSegLevel attribute.
	 * @param pautSegLevel the new value of pautSegLevel
	 */
	public void setPautSegLevel(String pautSegLevel) {
		this.pautSegLevel.setValue(pautSegLevel);
	}
	/**
	 * Gets the reference for attribute pautPcbStatus.
	 * @return the pautPcbStatus attribute reference
	 */
	public ElementaryRangeReference getPautPcbStatusReference() {
		return pautPcbStatus.getReference();
	}

	/**
	 * Getter for pautPcbStatus attribute.
	 * @return pautPcbStatus attribute
	 */
	public String getPautPcbStatus() {
		return pautPcbStatus.getValue();
	}

	/**
	 * Setter for pautPcbStatus attribute.
	 * @param pautPcbStatus the new value of pautPcbStatus
	 */
	public void setPautPcbStatus(String pautPcbStatus) {
		this.pautPcbStatus.setValue(pautPcbStatus);
	}
	/**
	 * Gets the reference for attribute pautPcbProcopt.
	 * @return the pautPcbProcopt attribute reference
	 */
	public ElementaryRangeReference getPautPcbProcoptReference() {
		return pautPcbProcopt.getReference();
	}

	/**
	 * Getter for pautPcbProcopt attribute.
	 * @return pautPcbProcopt attribute
	 */
	public String getPautPcbProcopt() {
		return pautPcbProcopt.getValue();
	}

	/**
	 * Setter for pautPcbProcopt attribute.
	 * @param pautPcbProcopt the new value of pautPcbProcopt
	 */
	public void setPautPcbProcopt(String pautPcbProcopt) {
		this.pautPcbProcopt.setValue(pautPcbProcopt);
	}
	/**
	 * Gets the reference for attribute pautSegName.
	 * @return the pautSegName attribute reference
	 */
	public ElementaryRangeReference getPautSegNameReference() {
		return pautSegName.getReference();
	}

	/**
	 * Getter for pautSegName attribute.
	 * @return pautSegName attribute
	 */
	public String getPautSegName() {
		return pautSegName.getValue();
	}

	/**
	 * Setter for pautSegName attribute.
	 * @param pautSegName the new value of pautSegName
	 */
	public void setPautSegName(String pautSegName) {
		this.pautSegName.setValue(pautSegName);
	}
	/**
	 * Gets the reference for attribute pautKeyfbName.
	 * @return the pautKeyfbName attribute reference
	 */
	public ElementaryRangeReference getPautKeyfbNameReference() {
		return pautKeyfbName.getReference();
	}

	/**
	 * Getter for pautKeyfbName attribute.
	 * @return pautKeyfbName attribute
	 */
	public int getPautKeyfbName() {
		return pautKeyfbName.getValue();
	}

	/**
	 * Setter for pautKeyfbName attribute.
	 * @param pautKeyfbName the new value of pautKeyfbName
	 */
	public void setPautKeyfbName(int pautKeyfbName) {
		this.pautKeyfbName.setValue(pautKeyfbName);
	}
	/**
	 * Gets the reference for attribute pautNumSensegs.
	 * @return the pautNumSensegs attribute reference
	 */
	public ElementaryRangeReference getPautNumSensegsReference() {
		return pautNumSensegs.getReference();
	}

	/**
	 * Getter for pautNumSensegs attribute.
	 * @return pautNumSensegs attribute
	 */
	public int getPautNumSensegs() {
		return pautNumSensegs.getValue();
	}

	/**
	 * Setter for pautNumSensegs attribute.
	 * @param pautNumSensegs the new value of pautNumSensegs
	 */
	public void setPautNumSensegs(int pautNumSensegs) {
		this.pautNumSensegs.setValue(pautNumSensegs);
	}
	/**
	 * Gets the reference for attribute pautKeyfb.
	 * @return the pautKeyfb attribute reference
	 */
	public ElementaryRangeReference getPautKeyfbReference() {
		return pautKeyfb.getReference();
	}

	/**
	 * Getter for pautKeyfb attribute.
	 * @return pautKeyfb attribute
	 */
	public String getPautKeyfb() {
		return pautKeyfb.getValue();
	}

	/**
	 * Setter for pautKeyfb attribute.
	 * @param pautKeyfb the new value of pautKeyfb
	 */
	public void setPautKeyfb(String pautKeyfb) {
		this.pautKeyfb.setValue(pautKeyfb);
	}
}
