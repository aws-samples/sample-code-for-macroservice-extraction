package com.company.app.cotrtlic.business.model;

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
 * Data simplifier entity WsConstants.
<pre>
 * 
 * Legacy Documentation:<br>
 *  ****************************************************************<br>
 *   Program:     COTRTLIC.CBL                                     *<br>
 *   Layer:       Business logic                                   *<br>
 *   Function:    List Transaction Type for updates and deletes    *<br>
 *                Demonstrates paging with cursors in Db2          *<br>
 *                and Simple, select, delete and update use cases  *<br>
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
 *  *****************************************************************<br>
 *  ****************************************************************<br>
 *   Literals and Constants<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'litThispgm' field, <br>
 * </p>
 * 
 * <p>About 'litThistranid' field, <br>
 * </p>
 * 
 * <p>About 'litThismapset' field, <br>
 * </p>
 * 
 * <p>About 'litThismap' field, <br>
 * </p>
 * 
 * <p>About 'litAdminpgm' field, <br>
 * </p>
 * 
 * <p>About 'litAdmintranid' field, <br>
 * </p>
 * 
 * <p>About 'litAdminmapset' field, <br>
 * </p>
 * 
 * <p>About 'litAddtpgm' field, <br>
 * </p>
 * 
 * <p>About 'litAddttranid' field, <br>
 * </p>
 * 
 * <p>About 'litAddtmapset' field, <br>
 * </p>
 * 
 * <p>About 'litAddtmap' field, <br>
 * </p>
 * 
 * <p>About 'litDsntiac' field, <br>
 * </p>
 * 
 * <p>About 'litAsterisk' field, <br>
 * </p>
 * 
 * <p>About 'litTrantypeTable' field, <br>
 * </p>
 * 
 * <p>About 'litDeleteFlag' field, <br>
 * </p>
 * 
 * <p>About 'litUpdateFlag' field, <br>
 * </p>
 * 
 * <p>About 'wsMaxScreenLines' field, <br>
 * </p>
 * 
 * <p>About 'litAllAlphanumFromX' field, <br>uml entity: com.company.app.cotrtlic.business.model.LitAllAlphanumFromX
 * <br></p>
 * 
 * @see RecordEntity
 */
public class WsConstants extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary litThispgm = new Elementary(root,new AlphanumericType(8),"COTRTLIC");
	private final Elementary litThistranid = new Elementary(root,new AlphanumericType(4),"CTLI");
	private final Elementary litThismapset = new Elementary(root,new AlphanumericType(7),"COTRTLI");
	private final Elementary litThismap = new Elementary(root,new AlphanumericType(7),"CTRTLIA");
	private final Elementary litAdminpgm = new Elementary(root,new AlphanumericType(8),"COADM01C");
	private final Elementary litAdmintranid = new Elementary(root,new AlphanumericType(4),"CA00");
	private final Elementary litAdminmapset = new Elementary(root,new AlphanumericType(7),"COADM01");
	private final Elementary litAddtpgm = new Elementary(root,new AlphanumericType(8),"COTRTUPC");
	private final Elementary litAddttranid = new Elementary(root,new AlphanumericType(4),"CTTU");
	private final Elementary litAddtmapset = new Elementary(root,new AlphanumericType(7),"COTRTUP");
	private final Elementary litAddtmap = new Elementary(root,new AlphanumericType(7),"CTRTUPA");
	private final Elementary litDsntiac = new Elementary(root,new AlphanumericType(7),"DSNTIAC");
	private final Elementary litAsterisk = new Elementary(root,new AlphanumericType(7),"*");
	private final Elementary litTrantypeTable = new Elementary(root,new AlphanumericType(30),"TRANSACTION_TYPE ");
	private final Elementary litDeleteFlag = new Elementary(root,new AlphanumericType(1),"D");
	private final Elementary litUpdateFlag = new Elementary(root,new AlphanumericType(1),"U");
	private final Elementary wsMaxScreenLines = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("7"));
	
	/**
	 * ****************************************************************
	 * Literals for use in INSPECT statements
	 * ****************************************************************
	 */
	private final Group litAllAlphanumFromX = new Group(root);
	private final Group litAllAlphaFromX = new Group(litAllAlphanumFromX);
	private final Elementary litUpper = new Elementary(litAllAlphaFromX,new AlphanumericType(26),"ABCDEFGHIJKLMNOPQRSTUVWXYZ");
	private final Elementary litLower = new Elementary(litAllAlphaFromX,new AlphanumericType(26),"abcdefghijklmnopqrstuvwxyz");
	private final Elementary litNumbers = new Elementary(litAllAlphanumFromX,new AlphanumericType(10),"0123456789");
	
	/**
	 * Instantiate a new WsConstants with a default record.
	 * @param configuration the configuration
	 */
	public WsConstants(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsConstants bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsConstants(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute litThispgm.
	 * @return the litThispgm attribute reference
	 */
	public ElementaryRangeReference getLitThispgmReference() {
		return litThispgm.getReference();
	}

	/**
	 * Getter for litThispgm attribute.
	 * @return litThispgm attribute
	 */
	public String getLitThispgm() {
		return litThispgm.getValue();
	}

	/**
	 * Setter for litThispgm attribute.
	 * @param litThispgm the new value of litThispgm
	 */
	public void setLitThispgm(String litThispgm) {
		this.litThispgm.setValue(litThispgm);
	}
	/**
	 * Gets the reference for attribute litThistranid.
	 * @return the litThistranid attribute reference
	 */
	public ElementaryRangeReference getLitThistranidReference() {
		return litThistranid.getReference();
	}

	/**
	 * Getter for litThistranid attribute.
	 * @return litThistranid attribute
	 */
	public String getLitThistranid() {
		return litThistranid.getValue();
	}

	/**
	 * Setter for litThistranid attribute.
	 * @param litThistranid the new value of litThistranid
	 */
	public void setLitThistranid(String litThistranid) {
		this.litThistranid.setValue(litThistranid);
	}
	/**
	 * Gets the reference for attribute litThismapset.
	 * @return the litThismapset attribute reference
	 */
	public ElementaryRangeReference getLitThismapsetReference() {
		return litThismapset.getReference();
	}

	/**
	 * Getter for litThismapset attribute.
	 * @return litThismapset attribute
	 */
	public String getLitThismapset() {
		return litThismapset.getValue();
	}

	/**
	 * Setter for litThismapset attribute.
	 * @param litThismapset the new value of litThismapset
	 */
	public void setLitThismapset(String litThismapset) {
		this.litThismapset.setValue(litThismapset);
	}
	/**
	 * Gets the reference for attribute litThismap.
	 * @return the litThismap attribute reference
	 */
	public ElementaryRangeReference getLitThismapReference() {
		return litThismap.getReference();
	}

	/**
	 * Getter for litThismap attribute.
	 * @return litThismap attribute
	 */
	public String getLitThismap() {
		return litThismap.getValue();
	}

	/**
	 * Setter for litThismap attribute.
	 * @param litThismap the new value of litThismap
	 */
	public void setLitThismap(String litThismap) {
		this.litThismap.setValue(litThismap);
	}
	/**
	 * Gets the reference for attribute litAdminpgm.
	 * @return the litAdminpgm attribute reference
	 */
	public ElementaryRangeReference getLitAdminpgmReference() {
		return litAdminpgm.getReference();
	}

	/**
	 * Getter for litAdminpgm attribute.
	 * @return litAdminpgm attribute
	 */
	public String getLitAdminpgm() {
		return litAdminpgm.getValue();
	}

	/**
	 * Setter for litAdminpgm attribute.
	 * @param litAdminpgm the new value of litAdminpgm
	 */
	public void setLitAdminpgm(String litAdminpgm) {
		this.litAdminpgm.setValue(litAdminpgm);
	}
	/**
	 * Gets the reference for attribute litAdmintranid.
	 * @return the litAdmintranid attribute reference
	 */
	public ElementaryRangeReference getLitAdmintranidReference() {
		return litAdmintranid.getReference();
	}

	/**
	 * Getter for litAdmintranid attribute.
	 * @return litAdmintranid attribute
	 */
	public String getLitAdmintranid() {
		return litAdmintranid.getValue();
	}

	/**
	 * Setter for litAdmintranid attribute.
	 * @param litAdmintranid the new value of litAdmintranid
	 */
	public void setLitAdmintranid(String litAdmintranid) {
		this.litAdmintranid.setValue(litAdmintranid);
	}
	/**
	 * Gets the reference for attribute litAdminmapset.
	 * @return the litAdminmapset attribute reference
	 */
	public ElementaryRangeReference getLitAdminmapsetReference() {
		return litAdminmapset.getReference();
	}

	/**
	 * Getter for litAdminmapset attribute.
	 * @return litAdminmapset attribute
	 */
	public String getLitAdminmapset() {
		return litAdminmapset.getValue();
	}

	/**
	 * Setter for litAdminmapset attribute.
	 * @param litAdminmapset the new value of litAdminmapset
	 */
	public void setLitAdminmapset(String litAdminmapset) {
		this.litAdminmapset.setValue(litAdminmapset);
	}
	/**
	 * Gets the reference for attribute litAddtpgm.
	 * @return the litAddtpgm attribute reference
	 */
	public ElementaryRangeReference getLitAddtpgmReference() {
		return litAddtpgm.getReference();
	}

	/**
	 * Getter for litAddtpgm attribute.
	 * @return litAddtpgm attribute
	 */
	public String getLitAddtpgm() {
		return litAddtpgm.getValue();
	}

	/**
	 * Setter for litAddtpgm attribute.
	 * @param litAddtpgm the new value of litAddtpgm
	 */
	public void setLitAddtpgm(String litAddtpgm) {
		this.litAddtpgm.setValue(litAddtpgm);
	}
	/**
	 * Gets the reference for attribute litAddttranid.
	 * @return the litAddttranid attribute reference
	 */
	public ElementaryRangeReference getLitAddttranidReference() {
		return litAddttranid.getReference();
	}

	/**
	 * Getter for litAddttranid attribute.
	 * @return litAddttranid attribute
	 */
	public String getLitAddttranid() {
		return litAddttranid.getValue();
	}

	/**
	 * Setter for litAddttranid attribute.
	 * @param litAddttranid the new value of litAddttranid
	 */
	public void setLitAddttranid(String litAddttranid) {
		this.litAddttranid.setValue(litAddttranid);
	}
	/**
	 * Gets the reference for attribute litAddtmapset.
	 * @return the litAddtmapset attribute reference
	 */
	public ElementaryRangeReference getLitAddtmapsetReference() {
		return litAddtmapset.getReference();
	}

	/**
	 * Getter for litAddtmapset attribute.
	 * @return litAddtmapset attribute
	 */
	public String getLitAddtmapset() {
		return litAddtmapset.getValue();
	}

	/**
	 * Setter for litAddtmapset attribute.
	 * @param litAddtmapset the new value of litAddtmapset
	 */
	public void setLitAddtmapset(String litAddtmapset) {
		this.litAddtmapset.setValue(litAddtmapset);
	}
	/**
	 * Gets the reference for attribute litAddtmap.
	 * @return the litAddtmap attribute reference
	 */
	public ElementaryRangeReference getLitAddtmapReference() {
		return litAddtmap.getReference();
	}

	/**
	 * Getter for litAddtmap attribute.
	 * @return litAddtmap attribute
	 */
	public String getLitAddtmap() {
		return litAddtmap.getValue();
	}

	/**
	 * Setter for litAddtmap attribute.
	 * @param litAddtmap the new value of litAddtmap
	 */
	public void setLitAddtmap(String litAddtmap) {
		this.litAddtmap.setValue(litAddtmap);
	}
	/**
	 * Gets the reference for attribute litDsntiac.
	 * @return the litDsntiac attribute reference
	 */
	public ElementaryRangeReference getLitDsntiacReference() {
		return litDsntiac.getReference();
	}

	/**
	 * Getter for litDsntiac attribute.
	 * @return litDsntiac attribute
	 */
	public String getLitDsntiac() {
		return litDsntiac.getValue();
	}

	/**
	 * Setter for litDsntiac attribute.
	 * @param litDsntiac the new value of litDsntiac
	 */
	public void setLitDsntiac(String litDsntiac) {
		this.litDsntiac.setValue(litDsntiac);
	}
	/**
	 * Gets the reference for attribute litAsterisk.
	 * @return the litAsterisk attribute reference
	 */
	public ElementaryRangeReference getLitAsteriskReference() {
		return litAsterisk.getReference();
	}

	/**
	 * Getter for litAsterisk attribute.
	 * @return litAsterisk attribute
	 */
	public String getLitAsterisk() {
		return litAsterisk.getValue();
	}

	/**
	 * Setter for litAsterisk attribute.
	 * @param litAsterisk the new value of litAsterisk
	 */
	public void setLitAsterisk(String litAsterisk) {
		this.litAsterisk.setValue(litAsterisk);
	}
	/**
	 * Gets the reference for attribute litTrantypeTable.
	 * @return the litTrantypeTable attribute reference
	 */
	public ElementaryRangeReference getLitTrantypeTableReference() {
		return litTrantypeTable.getReference();
	}

	/**
	 * Getter for litTrantypeTable attribute.
	 * @return litTrantypeTable attribute
	 */
	public String getLitTrantypeTable() {
		return litTrantypeTable.getValue();
	}

	/**
	 * Setter for litTrantypeTable attribute.
	 * @param litTrantypeTable the new value of litTrantypeTable
	 */
	public void setLitTrantypeTable(String litTrantypeTable) {
		this.litTrantypeTable.setValue(litTrantypeTable);
	}
	/**
	 * Gets the reference for attribute litDeleteFlag.
	 * @return the litDeleteFlag attribute reference
	 */
	public ElementaryRangeReference getLitDeleteFlagReference() {
		return litDeleteFlag.getReference();
	}

	/**
	 * Getter for litDeleteFlag attribute.
	 * @return litDeleteFlag attribute
	 */
	public String getLitDeleteFlag() {
		return litDeleteFlag.getValue();
	}

	/**
	 * Setter for litDeleteFlag attribute.
	 * @param litDeleteFlag the new value of litDeleteFlag
	 */
	public void setLitDeleteFlag(String litDeleteFlag) {
		this.litDeleteFlag.setValue(litDeleteFlag);
	}
	/**
	 * Gets the reference for attribute litUpdateFlag.
	 * @return the litUpdateFlag attribute reference
	 */
	public ElementaryRangeReference getLitUpdateFlagReference() {
		return litUpdateFlag.getReference();
	}

	/**
	 * Getter for litUpdateFlag attribute.
	 * @return litUpdateFlag attribute
	 */
	public String getLitUpdateFlag() {
		return litUpdateFlag.getValue();
	}

	/**
	 * Setter for litUpdateFlag attribute.
	 * @param litUpdateFlag the new value of litUpdateFlag
	 */
	public void setLitUpdateFlag(String litUpdateFlag) {
		this.litUpdateFlag.setValue(litUpdateFlag);
	}
	/**
	 * Gets the reference for attribute wsMaxScreenLines.
	 * @return the wsMaxScreenLines attribute reference
	 */
	public ElementaryRangeReference getWsMaxScreenLinesReference() {
		return wsMaxScreenLines.getReference();
	}

	/**
	 * Getter for wsMaxScreenLines attribute.
	 * @return wsMaxScreenLines attribute
	 */
	public int getWsMaxScreenLines() {
		return wsMaxScreenLines.getValue();
	}

	/**
	 * Setter for wsMaxScreenLines attribute.
	 * @param wsMaxScreenLines the new value of wsMaxScreenLines
	 */
	public void setWsMaxScreenLines(int wsMaxScreenLines) {
		this.wsMaxScreenLines.setValue(wsMaxScreenLines);
	}
	
	/**
	 * Gets the reference for attribute litAllAlphanumFromX.
	 * @return the litAllAlphanumFromX attribute reference
	 */
	public RangeReference getLitAllAlphanumFromXReference() {
		return litAllAlphanumFromX.getReference();
	}	
				
	/**
	 * Setter for litAllAlphanumFromX .
	 */
   	public void setLitAllAlphanumFromX(RangeReference reference) {
       	litAllAlphanumFromX.getReference().setBytes(reference.getBytes());
   	}
 
	
	/**
	 * Gets the reference for attribute litAllAlphaFromX.
	 * @return the litAllAlphaFromX attribute reference
	 */
	public RangeReference getLitAllAlphaFromXReference() {
		return litAllAlphaFromX.getReference();
	}	
				
	/**
	 * Setter for litAllAlphaFromX .
	 */
   	public void setLitAllAlphaFromX(RangeReference reference) {
       	litAllAlphaFromX.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute litUpper.
	 * @return the litUpper attribute reference
	 */
	public ElementaryRangeReference getLitUpperReference() {
		return litUpper.getReference();
	}

	/**
	 * Getter for litUpper attribute.
	 * @return litUpper attribute
	 */
	public String getLitUpper() {
		return litUpper.getValue();
	}

	/**
	 * Setter for litUpper attribute.
	 * @param litUpper the new value of litUpper
	 */
	public void setLitUpper(String litUpper) {
		this.litUpper.setValue(litUpper);
	}
	/**
	 * Gets the reference for attribute litLower.
	 * @return the litLower attribute reference
	 */
	public ElementaryRangeReference getLitLowerReference() {
		return litLower.getReference();
	}

	/**
	 * Getter for litLower attribute.
	 * @return litLower attribute
	 */
	public String getLitLower() {
		return litLower.getValue();
	}

	/**
	 * Setter for litLower attribute.
	 * @param litLower the new value of litLower
	 */
	public void setLitLower(String litLower) {
		this.litLower.setValue(litLower);
	}
	/**
	 * Gets the reference for attribute litNumbers.
	 * @return the litNumbers attribute reference
	 */
	public ElementaryRangeReference getLitNumbersReference() {
		return litNumbers.getReference();
	}

	/**
	 * Getter for litNumbers attribute.
	 * @return litNumbers attribute
	 */
	public String getLitNumbers() {
		return litNumbers.getValue();
	}

	/**
	 * Setter for litNumbers attribute.
	 * @param litNumbers the new value of litNumbers
	 */
	public void setLitNumbers(String litNumbers) {
		this.litNumbers.setValue(litNumbers);
	}
}
