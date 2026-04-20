package com.company.app.dbunldgs.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
/**
 * Data simplifier entity Opfil2Rec.
 * 
 * <p>About 'rootSegKey' field, <br>
 * </p>
 * 
 * <p>About 'childSegRec' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Opfil2Rec extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary rootSegKey = new Elementary(root,new PackedType(11, 0, false, false, true));
	private final Elementary childSegRec = new Elementary(root,new AlphanumericType(200));
	
	/**
	 * Instantiate a new Opfil2Rec with a default record.
	 * @param configuration the configuration
	 */
	public Opfil2Rec(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Opfil2Rec bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Opfil2Rec(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute rootSegKey.
	 * @return the rootSegKey attribute reference
	 */
	public ElementaryRangeReference getRootSegKeyReference() {
		return rootSegKey.getReference();
	}

	/**
	 * Getter for rootSegKey attribute.
	 * @return rootSegKey attribute
	 */
	public long getRootSegKey() {
		return rootSegKey.getValue();
	}

	/**
	 * Setter for rootSegKey attribute.
	 * @param rootSegKey the new value of rootSegKey
	 */
	public void setRootSegKey(long rootSegKey) {
		this.rootSegKey.setValue(rootSegKey);
	}
	/**
	 * Gets the reference for attribute childSegRec.
	 * @return the childSegRec attribute reference
	 */
	public ElementaryRangeReference getChildSegRecReference() {
		return childSegRec.getReference();
	}

	/**
	 * Getter for childSegRec attribute.
	 * @return childSegRec attribute
	 */
	public String getChildSegRec() {
		return childSegRec.getValue();
	}

	/**
	 * Setter for childSegRec attribute.
	 * @param childSegRec the new value of childSegRec
	 */
	public void setChildSegRec(String childSegRec) {
		this.childSegRec.setValue(childSegRec);
	}
}
