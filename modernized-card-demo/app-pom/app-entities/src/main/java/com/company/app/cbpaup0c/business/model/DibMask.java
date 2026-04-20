package com.company.app.cbpaup0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity DibMask.
<pre>
 * 
 * Legacy Documentation:<br>
 *  *****************************************************************<br>
 *   Program     : CBPAUP0C.CBL<br>
 *   Application : CardDemo - Authorization Module<br>
 *   Type        : BATCH COBOL IMS Program<br>
 *   Function    : Delete Expired Pending Authoriation Messages<br>
 *  *****************************************************************<br>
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
 *  *****************************************************************<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *     The DL/I interface block (DIB)<br>
</pre>
 * 
 * <p>About 'dibver' field, <br>
 * </p>
 * 
 * <p>About 'dibstat' field, <br>
 * </p>
 * 
 * <p>About 'dibsegm' field, <br>
 * </p>
 * 
 * <p>About 'dibseglv' field, <br>
 * </p>
 * 
 * <p>About 'dibkfbl' field, <br>
 * </p>
 * 
 * <p>About 'dibdbdnm' field, <br>
 * </p>
 * 
 * <p>About 'dibdborg' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class DibMask extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary dibver = new Elementary(root,new AlphanumericType(2));
	private final Elementary dibstat = new Elementary(root,new AlphanumericType(2));
	private final Elementary dibsegm = new Elementary(root,new AlphanumericType(8));
	private final Elementary dibseglv = new Elementary(root,new AlphanumericType(2));
	private final Elementary dibkfbl = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true));
	private final Elementary dibdbdnm = new Elementary(root,new AlphanumericType(8));
	private final Elementary dibdborg = new Elementary(root,new AlphanumericType(8));
	
	/**
	 * Instantiate a new DibMask with a default record.
	 * @param configuration the configuration
	 */
	public DibMask(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new DibMask bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public DibMask(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute dibver.
	 * @return the dibver attribute reference
	 */
	public ElementaryRangeReference getDibverReference() {
		return dibver.getReference();
	}

	/**
	 * Getter for dibver attribute.
	 * @return dibver attribute
	 */
	public String getDibver() {
		return dibver.getValue();
	}

	/**
	 * Setter for dibver attribute.
	 * @param dibver the new value of dibver
	 */
	public void setDibver(String dibver) {
		this.dibver.setValue(dibver);
	}
	/**
	 * Gets the reference for attribute dibstat.
	 * @return the dibstat attribute reference
	 */
	public ElementaryRangeReference getDibstatReference() {
		return dibstat.getReference();
	}

	/**
	 * Getter for dibstat attribute.
	 * @return dibstat attribute
	 */
	public String getDibstat() {
		return dibstat.getValue();
	}

	/**
	 * Setter for dibstat attribute.
	 * @param dibstat the new value of dibstat
	 */
	public void setDibstat(String dibstat) {
		this.dibstat.setValue(dibstat);
	}
	/**
	 * Gets the reference for attribute dibsegm.
	 * @return the dibsegm attribute reference
	 */
	public ElementaryRangeReference getDibsegmReference() {
		return dibsegm.getReference();
	}

	/**
	 * Getter for dibsegm attribute.
	 * @return dibsegm attribute
	 */
	public String getDibsegm() {
		return dibsegm.getValue();
	}

	/**
	 * Setter for dibsegm attribute.
	 * @param dibsegm the new value of dibsegm
	 */
	public void setDibsegm(String dibsegm) {
		this.dibsegm.setValue(dibsegm);
	}
	/**
	 * Gets the reference for attribute dibseglv.
	 * @return the dibseglv attribute reference
	 */
	public ElementaryRangeReference getDibseglvReference() {
		return dibseglv.getReference();
	}

	/**
	 * Getter for dibseglv attribute.
	 * @return dibseglv attribute
	 */
	public String getDibseglv() {
		return dibseglv.getValue();
	}

	/**
	 * Setter for dibseglv attribute.
	 * @param dibseglv the new value of dibseglv
	 */
	public void setDibseglv(String dibseglv) {
		this.dibseglv.setValue(dibseglv);
	}
	/**
	 * Gets the reference for attribute dibkfbl.
	 * @return the dibkfbl attribute reference
	 */
	public ElementaryRangeReference getDibkfblReference() {
		return dibkfbl.getReference();
	}

	/**
	 * Getter for dibkfbl attribute.
	 * @return dibkfbl attribute
	 */
	public int getDibkfbl() {
		return dibkfbl.getValue();
	}

	/**
	 * Setter for dibkfbl attribute.
	 * @param dibkfbl the new value of dibkfbl
	 */
	public void setDibkfbl(int dibkfbl) {
		this.dibkfbl.setValue(dibkfbl);
	}
	/**
	 * Gets the reference for attribute dibdbdnm.
	 * @return the dibdbdnm attribute reference
	 */
	public ElementaryRangeReference getDibdbdnmReference() {
		return dibdbdnm.getReference();
	}

	/**
	 * Getter for dibdbdnm attribute.
	 * @return dibdbdnm attribute
	 */
	public String getDibdbdnm() {
		return dibdbdnm.getValue();
	}

	/**
	 * Setter for dibdbdnm attribute.
	 * @param dibdbdnm the new value of dibdbdnm
	 */
	public void setDibdbdnm(String dibdbdnm) {
		this.dibdbdnm.setValue(dibdbdnm);
	}
	/**
	 * Gets the reference for attribute dibdborg.
	 * @return the dibdborg attribute reference
	 */
	public ElementaryRangeReference getDibdborgReference() {
		return dibdborg.getReference();
	}

	/**
	 * Getter for dibdborg attribute.
	 * @return dibdborg attribute
	 */
	public String getDibdborg() {
		return dibdborg.getValue();
	}

	/**
	 * Setter for dibdborg attribute.
	 * @param dibdborg the new value of dibdborg
	 */
	public void setDibdborg(String dibdborg) {
		this.dibdborg.setValue(dibdborg);
	}
}
