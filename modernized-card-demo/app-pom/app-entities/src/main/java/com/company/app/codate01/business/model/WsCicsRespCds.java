package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsCicsRespCds.
 * 
 * <p>About 'wsCicsResp1Cd' field, <br>
 * </p>
 * 
 * <p>About 'wsCicsResp2Cd' field, <br>
 * </p>
 * 
 * <p>About 'wsCicsResp1CdD' field, <br>
 * </p>
 * 
 * <p>About 'wsCicsResp2CdD' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsCicsRespCds extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsCicsResp1Cd = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsCicsResp2Cd = new Elementary(root,new BinaryType(8, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsCicsResp1CdD = new Elementary(root,new ZonedType(8, 0, false),Integer.valueOf("0"));
	private final Elementary wsCicsResp2CdD = new Elementary(root,new ZonedType(8, 0, false),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new WsCicsRespCds with a default record.
	 * @param configuration the configuration
	 */
	public WsCicsRespCds(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsCicsRespCds bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsCicsRespCds(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsCicsResp1Cd.
	 * @return the wsCicsResp1Cd attribute reference
	 */
	public ElementaryRangeReference getWsCicsResp1CdReference() {
		return wsCicsResp1Cd.getReference();
	}

	/**
	 * Getter for wsCicsResp1Cd attribute.
	 * @return wsCicsResp1Cd attribute
	 */
	public int getWsCicsResp1Cd() {
		return wsCicsResp1Cd.getValue();
	}

	/**
	 * Setter for wsCicsResp1Cd attribute.
	 * @param wsCicsResp1Cd the new value of wsCicsResp1Cd
	 */
	public void setWsCicsResp1Cd(int wsCicsResp1Cd) {
		this.wsCicsResp1Cd.setValue(wsCicsResp1Cd);
	}
	/**
	 * Gets the reference for attribute wsCicsResp2Cd.
	 * @return the wsCicsResp2Cd attribute reference
	 */
	public ElementaryRangeReference getWsCicsResp2CdReference() {
		return wsCicsResp2Cd.getReference();
	}

	/**
	 * Getter for wsCicsResp2Cd attribute.
	 * @return wsCicsResp2Cd attribute
	 */
	public int getWsCicsResp2Cd() {
		return wsCicsResp2Cd.getValue();
	}

	/**
	 * Setter for wsCicsResp2Cd attribute.
	 * @param wsCicsResp2Cd the new value of wsCicsResp2Cd
	 */
	public void setWsCicsResp2Cd(int wsCicsResp2Cd) {
		this.wsCicsResp2Cd.setValue(wsCicsResp2Cd);
	}
	/**
	 * Gets the reference for attribute wsCicsResp1CdD.
	 * @return the wsCicsResp1CdD attribute reference
	 */
	public ElementaryRangeReference getWsCicsResp1CdDReference() {
		return wsCicsResp1CdD.getReference();
	}

	/**
	 * Getter for wsCicsResp1CdD attribute.
	 * @return wsCicsResp1CdD attribute
	 */
	public int getWsCicsResp1CdD() {
		return wsCicsResp1CdD.getValue();
	}

	/**
	 * Setter for wsCicsResp1CdD attribute.
	 * @param wsCicsResp1CdD the new value of wsCicsResp1CdD
	 */
	public void setWsCicsResp1CdD(int wsCicsResp1CdD) {
		this.wsCicsResp1CdD.setValue(wsCicsResp1CdD);
	}
	/**
	 * Gets the reference for attribute wsCicsResp2CdD.
	 * @return the wsCicsResp2CdD attribute reference
	 */
	public ElementaryRangeReference getWsCicsResp2CdDReference() {
		return wsCicsResp2CdD.getReference();
	}

	/**
	 * Getter for wsCicsResp2CdD attribute.
	 * @return wsCicsResp2CdD attribute
	 */
	public int getWsCicsResp2CdD() {
		return wsCicsResp2CdD.getValue();
	}

	/**
	 * Setter for wsCicsResp2CdD attribute.
	 * @param wsCicsResp2CdD the new value of wsCicsResp2CdD
	 */
	public void setWsCicsResp2CdD(int wsCicsResp2CdD) {
		this.wsCicsResp2CdD.setValue(wsCicsResp2CdD);
	}
}
