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
 * Data simplifier entity Padflpcb.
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
 * <p>About 'padflDbdname' field, <br>
 * </p>
 * 
 * <p>About 'padflSegLevel' field, <br>
 * </p>
 * 
 * <p>About 'padflPcbStatus' field, <br>
 * </p>
 * 
 * <p>About 'padflPcbProcopt' field, <br>
 * </p>
 * 
 * <p>About 'padflSegName' field, <br>
 * </p>
 * 
 * <p>About 'padflKeyfbName' field, <br>
 * </p>
 * 
 * <p>About 'padflNumSensegs' field, <br>
 * </p>
 * 
 * <p>About 'padflKeyfb' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Padflpcb extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary padflDbdname = new Elementary(root,new AlphanumericType(8));
	private final Elementary padflSegLevel = new Elementary(root,new AlphanumericType(2));
	private final Elementary padflPcbStatus = new Elementary(root,new AlphanumericType(2));
	private final Elementary padflPcbProcopt = new Elementary(root,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary padflSegName = new Elementary(root,new AlphanumericType(8));
	private final Elementary padflKeyfbName = new Elementary(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary padflNumSensegs = new Elementary(root,new BinaryType(5, 0, "STD", false, false, true));
	private final Elementary padflKeyfb = new Elementary(root,new AlphanumericType(255));
	
	/**
	 * Instantiate a new Padflpcb with a default record.
	 * @param configuration the configuration
	 */
	public Padflpcb(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Padflpcb bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Padflpcb(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute padflDbdname.
	 * @return the padflDbdname attribute reference
	 */
	public ElementaryRangeReference getPadflDbdnameReference() {
		return padflDbdname.getReference();
	}

	/**
	 * Getter for padflDbdname attribute.
	 * @return padflDbdname attribute
	 */
	public String getPadflDbdname() {
		return padflDbdname.getValue();
	}

	/**
	 * Setter for padflDbdname attribute.
	 * @param padflDbdname the new value of padflDbdname
	 */
	public void setPadflDbdname(String padflDbdname) {
		this.padflDbdname.setValue(padflDbdname);
	}
	/**
	 * Gets the reference for attribute padflSegLevel.
	 * @return the padflSegLevel attribute reference
	 */
	public ElementaryRangeReference getPadflSegLevelReference() {
		return padflSegLevel.getReference();
	}

	/**
	 * Getter for padflSegLevel attribute.
	 * @return padflSegLevel attribute
	 */
	public String getPadflSegLevel() {
		return padflSegLevel.getValue();
	}

	/**
	 * Setter for padflSegLevel attribute.
	 * @param padflSegLevel the new value of padflSegLevel
	 */
	public void setPadflSegLevel(String padflSegLevel) {
		this.padflSegLevel.setValue(padflSegLevel);
	}
	/**
	 * Gets the reference for attribute padflPcbStatus.
	 * @return the padflPcbStatus attribute reference
	 */
	public ElementaryRangeReference getPadflPcbStatusReference() {
		return padflPcbStatus.getReference();
	}

	/**
	 * Getter for padflPcbStatus attribute.
	 * @return padflPcbStatus attribute
	 */
	public String getPadflPcbStatus() {
		return padflPcbStatus.getValue();
	}

	/**
	 * Setter for padflPcbStatus attribute.
	 * @param padflPcbStatus the new value of padflPcbStatus
	 */
	public void setPadflPcbStatus(String padflPcbStatus) {
		this.padflPcbStatus.setValue(padflPcbStatus);
	}
	/**
	 * Gets the reference for attribute padflPcbProcopt.
	 * @return the padflPcbProcopt attribute reference
	 */
	public ElementaryRangeReference getPadflPcbProcoptReference() {
		return padflPcbProcopt.getReference();
	}

	/**
	 * Getter for padflPcbProcopt attribute.
	 * @return padflPcbProcopt attribute
	 */
	public String getPadflPcbProcopt() {
		return padflPcbProcopt.getValue();
	}

	/**
	 * Setter for padflPcbProcopt attribute.
	 * @param padflPcbProcopt the new value of padflPcbProcopt
	 */
	public void setPadflPcbProcopt(String padflPcbProcopt) {
		this.padflPcbProcopt.setValue(padflPcbProcopt);
	}
	/**
	 * Gets the reference for attribute padflSegName.
	 * @return the padflSegName attribute reference
	 */
	public ElementaryRangeReference getPadflSegNameReference() {
		return padflSegName.getReference();
	}

	/**
	 * Getter for padflSegName attribute.
	 * @return padflSegName attribute
	 */
	public String getPadflSegName() {
		return padflSegName.getValue();
	}

	/**
	 * Setter for padflSegName attribute.
	 * @param padflSegName the new value of padflSegName
	 */
	public void setPadflSegName(String padflSegName) {
		this.padflSegName.setValue(padflSegName);
	}
	/**
	 * Gets the reference for attribute padflKeyfbName.
	 * @return the padflKeyfbName attribute reference
	 */
	public ElementaryRangeReference getPadflKeyfbNameReference() {
		return padflKeyfbName.getReference();
	}

	/**
	 * Getter for padflKeyfbName attribute.
	 * @return padflKeyfbName attribute
	 */
	public int getPadflKeyfbName() {
		return padflKeyfbName.getValue();
	}

	/**
	 * Setter for padflKeyfbName attribute.
	 * @param padflKeyfbName the new value of padflKeyfbName
	 */
	public void setPadflKeyfbName(int padflKeyfbName) {
		this.padflKeyfbName.setValue(padflKeyfbName);
	}
	/**
	 * Gets the reference for attribute padflNumSensegs.
	 * @return the padflNumSensegs attribute reference
	 */
	public ElementaryRangeReference getPadflNumSensegsReference() {
		return padflNumSensegs.getReference();
	}

	/**
	 * Getter for padflNumSensegs attribute.
	 * @return padflNumSensegs attribute
	 */
	public int getPadflNumSensegs() {
		return padflNumSensegs.getValue();
	}

	/**
	 * Setter for padflNumSensegs attribute.
	 * @param padflNumSensegs the new value of padflNumSensegs
	 */
	public void setPadflNumSensegs(int padflNumSensegs) {
		this.padflNumSensegs.setValue(padflNumSensegs);
	}
	/**
	 * Gets the reference for attribute padflKeyfb.
	 * @return the padflKeyfb attribute reference
	 */
	public ElementaryRangeReference getPadflKeyfbReference() {
		return padflKeyfb.getReference();
	}

	/**
	 * Getter for padflKeyfb attribute.
	 * @return padflKeyfb attribute
	 */
	public String getPadflKeyfb() {
		return padflKeyfb.getValue();
	}

	/**
	 * Setter for padflKeyfb attribute.
	 * @param padflKeyfb the new value of padflKeyfb
	 */
	public void setPadflKeyfb(String padflKeyfb) {
		this.padflKeyfb.setValue(padflKeyfb);
	}
}
