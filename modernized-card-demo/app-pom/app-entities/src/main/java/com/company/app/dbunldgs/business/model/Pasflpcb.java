package com.company.app.dbunldgs.business.model;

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
 * Data simplifier entity Pasflpcb.
<pre>
 * 
 * Legacy Documentation:<br>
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
 * <p>About 'pasflDbdname' field, <br>
 * </p>
 * 
 * <p>About 'pasflSegLevel' field, <br>
 * </p>
 * 
 * <p>About 'pasflPcbStatus' field, <br>
 * </p>
 * 
 * <p>About 'pasflPcbProcopt' field, <br>
 * </p>
 * 
 * <p>About 'pasflSegName' field, <br>
 * </p>
 * 
 * <p>About 'pasflKeyfbName' field, <br>
 * </p>
 * 
 * <p>About 'pasflNumSensegs' field, <br>
 * </p>
 * 
 * <p>About 'pasflKeyfb' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Pasflpcb extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary pasflDbdname = new Elementary(root,new AlphanumericType(8));
	private final Elementary pasflSegLevel = new Elementary(root,new AlphanumericType(2));
	private final Elementary pasflPcbStatus = new Elementary(root,new AlphanumericType(2));
	private final Elementary pasflPcbProcopt = new Elementary(root,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary pasflSegName = new Elementary(root,new AlphanumericType(8));
	private final Elementary pasflKeyfbName = new Elementary(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary pasflNumSensegs = new Elementary(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary pasflKeyfb = new Elementary(root,new AlphanumericType(100));
	
	/**
	 * Instantiate a new Pasflpcb with a default record.
	 * @param configuration the configuration
	 */
	public Pasflpcb(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Pasflpcb bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Pasflpcb(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute pasflDbdname.
	 * @return the pasflDbdname attribute reference
	 */
	public ElementaryRangeReference getPasflDbdnameReference() {
		return pasflDbdname.getReference();
	}

	/**
	 * Getter for pasflDbdname attribute.
	 * @return pasflDbdname attribute
	 */
	public String getPasflDbdname() {
		return pasflDbdname.getValue();
	}

	/**
	 * Setter for pasflDbdname attribute.
	 * @param pasflDbdname the new value of pasflDbdname
	 */
	public void setPasflDbdname(String pasflDbdname) {
		this.pasflDbdname.setValue(pasflDbdname);
	}
	/**
	 * Gets the reference for attribute pasflSegLevel.
	 * @return the pasflSegLevel attribute reference
	 */
	public ElementaryRangeReference getPasflSegLevelReference() {
		return pasflSegLevel.getReference();
	}

	/**
	 * Getter for pasflSegLevel attribute.
	 * @return pasflSegLevel attribute
	 */
	public String getPasflSegLevel() {
		return pasflSegLevel.getValue();
	}

	/**
	 * Setter for pasflSegLevel attribute.
	 * @param pasflSegLevel the new value of pasflSegLevel
	 */
	public void setPasflSegLevel(String pasflSegLevel) {
		this.pasflSegLevel.setValue(pasflSegLevel);
	}
	/**
	 * Gets the reference for attribute pasflPcbStatus.
	 * @return the pasflPcbStatus attribute reference
	 */
	public ElementaryRangeReference getPasflPcbStatusReference() {
		return pasflPcbStatus.getReference();
	}

	/**
	 * Getter for pasflPcbStatus attribute.
	 * @return pasflPcbStatus attribute
	 */
	public String getPasflPcbStatus() {
		return pasflPcbStatus.getValue();
	}

	/**
	 * Setter for pasflPcbStatus attribute.
	 * @param pasflPcbStatus the new value of pasflPcbStatus
	 */
	public void setPasflPcbStatus(String pasflPcbStatus) {
		this.pasflPcbStatus.setValue(pasflPcbStatus);
	}
	/**
	 * Gets the reference for attribute pasflPcbProcopt.
	 * @return the pasflPcbProcopt attribute reference
	 */
	public ElementaryRangeReference getPasflPcbProcoptReference() {
		return pasflPcbProcopt.getReference();
	}

	/**
	 * Getter for pasflPcbProcopt attribute.
	 * @return pasflPcbProcopt attribute
	 */
	public String getPasflPcbProcopt() {
		return pasflPcbProcopt.getValue();
	}

	/**
	 * Setter for pasflPcbProcopt attribute.
	 * @param pasflPcbProcopt the new value of pasflPcbProcopt
	 */
	public void setPasflPcbProcopt(String pasflPcbProcopt) {
		this.pasflPcbProcopt.setValue(pasflPcbProcopt);
	}
	/**
	 * Gets the reference for attribute pasflSegName.
	 * @return the pasflSegName attribute reference
	 */
	public ElementaryRangeReference getPasflSegNameReference() {
		return pasflSegName.getReference();
	}

	/**
	 * Getter for pasflSegName attribute.
	 * @return pasflSegName attribute
	 */
	public String getPasflSegName() {
		return pasflSegName.getValue();
	}

	/**
	 * Setter for pasflSegName attribute.
	 * @param pasflSegName the new value of pasflSegName
	 */
	public void setPasflSegName(String pasflSegName) {
		this.pasflSegName.setValue(pasflSegName);
	}
	/**
	 * Gets the reference for attribute pasflKeyfbName.
	 * @return the pasflKeyfbName attribute reference
	 */
	public ElementaryRangeReference getPasflKeyfbNameReference() {
		return pasflKeyfbName.getReference();
	}

	/**
	 * Getter for pasflKeyfbName attribute.
	 * @return pasflKeyfbName attribute
	 */
	public int getPasflKeyfbName() {
		return pasflKeyfbName.getValue();
	}

	/**
	 * Setter for pasflKeyfbName attribute.
	 * @param pasflKeyfbName the new value of pasflKeyfbName
	 */
	public void setPasflKeyfbName(int pasflKeyfbName) {
		this.pasflKeyfbName.setValue(pasflKeyfbName);
	}
	/**
	 * Gets the reference for attribute pasflNumSensegs.
	 * @return the pasflNumSensegs attribute reference
	 */
	public ElementaryRangeReference getPasflNumSensegsReference() {
		return pasflNumSensegs.getReference();
	}

	/**
	 * Getter for pasflNumSensegs attribute.
	 * @return pasflNumSensegs attribute
	 */
	public int getPasflNumSensegs() {
		return pasflNumSensegs.getValue();
	}

	/**
	 * Setter for pasflNumSensegs attribute.
	 * @param pasflNumSensegs the new value of pasflNumSensegs
	 */
	public void setPasflNumSensegs(int pasflNumSensegs) {
		this.pasflNumSensegs.setValue(pasflNumSensegs);
	}
	/**
	 * Gets the reference for attribute pasflKeyfb.
	 * @return the pasflKeyfb attribute reference
	 */
	public ElementaryRangeReference getPasflKeyfbReference() {
		return pasflKeyfb.getReference();
	}

	/**
	 * Getter for pasflKeyfb attribute.
	 * @return pasflKeyfb attribute
	 */
	public String getPasflKeyfb() {
		return pasflKeyfb.getValue();
	}

	/**
	 * Setter for pasflKeyfb attribute.
	 * @param pasflKeyfb the new value of pasflKeyfb
	 */
	public void setPasflKeyfb(String pasflKeyfb) {
		this.pasflKeyfb.setValue(pasflKeyfb);
	}
}
