package com.company.app.cbstm03a.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity TiotBlock.
 * 
 * <p>About 'tiotnjob' field, <br>
 * </p>
 * 
 * <p>About 'tiotjstp' field, <br>
 * </p>
 * 
 * <p>About 'tiotpstp' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class TiotBlock extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary tiotnjob = new Elementary(root,new AlphanumericType(8));
	private final Elementary tiotjstp = new Elementary(root,new AlphanumericType(8));
	private final Elementary tiotpstp = new Elementary(root,new AlphanumericType(8));
	
	/**
	 * Instantiate a new TiotBlock with a default record.
	 * @param configuration the configuration
	 */
	public TiotBlock(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new TiotBlock bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public TiotBlock(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute tiotnjob.
	 * @return the tiotnjob attribute reference
	 */
	public ElementaryRangeReference getTiotnjobReference() {
		return tiotnjob.getReference();
	}

	/**
	 * Getter for tiotnjob attribute.
	 * @return tiotnjob attribute
	 */
	public String getTiotnjob() {
		return tiotnjob.getValue();
	}

	/**
	 * Setter for tiotnjob attribute.
	 * @param tiotnjob the new value of tiotnjob
	 */
	public void setTiotnjob(String tiotnjob) {
		this.tiotnjob.setValue(tiotnjob);
	}
	/**
	 * Gets the reference for attribute tiotjstp.
	 * @return the tiotjstp attribute reference
	 */
	public ElementaryRangeReference getTiotjstpReference() {
		return tiotjstp.getReference();
	}

	/**
	 * Getter for tiotjstp attribute.
	 * @return tiotjstp attribute
	 */
	public String getTiotjstp() {
		return tiotjstp.getValue();
	}

	/**
	 * Setter for tiotjstp attribute.
	 * @param tiotjstp the new value of tiotjstp
	 */
	public void setTiotjstp(String tiotjstp) {
		this.tiotjstp.setValue(tiotjstp);
	}
	/**
	 * Gets the reference for attribute tiotpstp.
	 * @return the tiotpstp attribute reference
	 */
	public ElementaryRangeReference getTiotpstpReference() {
		return tiotpstp.getReference();
	}

	/**
	 * Getter for tiotpstp attribute.
	 * @return tiotpstp attribute
	 */
	public String getTiotpstp() {
		return tiotpstp.getValue();
	}

	/**
	 * Setter for tiotpstp attribute.
	 * @param tiotpstp the new value of tiotpstp
	 */
	public void setTiotpstp(String tiotpstp) {
		this.tiotpstp.setValue(tiotpstp);
	}
}
