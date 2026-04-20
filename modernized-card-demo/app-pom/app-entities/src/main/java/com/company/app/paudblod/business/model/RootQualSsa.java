package com.company.app.paudblod.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
/**
 * Data simplifier entity RootQualSsa.
 * 
 * <p>About 'qualSsaSegName' field, <br>
 * </p>
 * 
 * <p>About 'qualSsaKeyField' field, <br>
 * </p>
 * 
 * <p>About 'qualSsaRelOper' field, <br>
 * </p>
 * 
 * <p>About 'qualSsaKeyValue' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class RootQualSsa extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary qualSsaSegName = new Elementary(root,new AlphanumericType(8),"PAUTSUM0");
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(1),"(");
	private final Elementary qualSsaKeyField = new Elementary(root,new AlphanumericType(8),"ACCNTID ");
	private final Elementary qualSsaRelOper = new Elementary(root,new AlphanumericType(2),"EQ");
	private final Elementary qualSsaKeyValue = new Elementary(root,new PackedType(11, 0, false, false, true));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(root,new AlphanumericType(1),")");
	
	/**
	 * Instantiate a new RootQualSsa with a default record.
	 * @param configuration the configuration
	 */
	public RootQualSsa(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new RootQualSsa bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public RootQualSsa(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute qualSsaSegName.
	 * @return the qualSsaSegName attribute reference
	 */
	public ElementaryRangeReference getQualSsaSegNameReference() {
		return qualSsaSegName.getReference();
	}

	/**
	 * Getter for qualSsaSegName attribute.
	 * @return qualSsaSegName attribute
	 */
	public String getQualSsaSegName() {
		return qualSsaSegName.getValue();
	}

	/**
	 * Setter for qualSsaSegName attribute.
	 * @param qualSsaSegName the new value of qualSsaSegName
	 */
	public void setQualSsaSegName(String qualSsaSegName) {
		this.qualSsaSegName.setValue(qualSsaSegName);
	}
	/**
	 * Gets the reference for attribute qualSsaKeyField.
	 * @return the qualSsaKeyField attribute reference
	 */
	public ElementaryRangeReference getQualSsaKeyFieldReference() {
		return qualSsaKeyField.getReference();
	}

	/**
	 * Getter for qualSsaKeyField attribute.
	 * @return qualSsaKeyField attribute
	 */
	public String getQualSsaKeyField() {
		return qualSsaKeyField.getValue();
	}

	/**
	 * Setter for qualSsaKeyField attribute.
	 * @param qualSsaKeyField the new value of qualSsaKeyField
	 */
	public void setQualSsaKeyField(String qualSsaKeyField) {
		this.qualSsaKeyField.setValue(qualSsaKeyField);
	}
	/**
	 * Gets the reference for attribute qualSsaRelOper.
	 * @return the qualSsaRelOper attribute reference
	 */
	public ElementaryRangeReference getQualSsaRelOperReference() {
		return qualSsaRelOper.getReference();
	}

	/**
	 * Getter for qualSsaRelOper attribute.
	 * @return qualSsaRelOper attribute
	 */
	public String getQualSsaRelOper() {
		return qualSsaRelOper.getValue();
	}

	/**
	 * Setter for qualSsaRelOper attribute.
	 * @param qualSsaRelOper the new value of qualSsaRelOper
	 */
	public void setQualSsaRelOper(String qualSsaRelOper) {
		this.qualSsaRelOper.setValue(qualSsaRelOper);
	}
	/**
	 * Gets the reference for attribute qualSsaKeyValue.
	 * @return the qualSsaKeyValue attribute reference
	 */
	public ElementaryRangeReference getQualSsaKeyValueReference() {
		return qualSsaKeyValue.getReference();
	}

	/**
	 * Getter for qualSsaKeyValue attribute.
	 * @return qualSsaKeyValue attribute
	 */
	public long getQualSsaKeyValue() {
		return qualSsaKeyValue.getValue();
	}

	/**
	 * Setter for qualSsaKeyValue attribute.
	 * @param qualSsaKeyValue the new value of qualSsaKeyValue
	 */
	public void setQualSsaKeyValue(long qualSsaKeyValue) {
		this.qualSsaKeyValue.setValue(qualSsaKeyValue);
	}
}
