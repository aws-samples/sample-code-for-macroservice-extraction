package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqho.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqhoUnusableHobj' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCLOSE Function<br>
 *  ****************************************************************<br>
 *  * Object Handle<br></p>
 * 
 * <p>About 'mqhoNone' field, <br>
 * </p>
 * 
 * <p>About 'mqcoImmediate' field, <br>
 *  * Close Options<br></p>
 * 
 * <p>About 'mqcoNone' field, <br>
 * </p>
 * 
 * <p>About 'mqcoDelete' field, <br>
 * </p>
 * 
 * <p>About 'mqcoDeletePurge' field, <br>
 * </p>
 * 
 * <p>About 'mqcoKeepSub' field, <br>
 * </p>
 * 
 * <p>About 'mqcoRemoveSub' field, <br>
 * </p>
 * 
 * <p>About 'mqcoQuiesce' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqho extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCLOSE Function
	 * ****************************************************************
	 * * Object Handle
	 */
	private final Elementary mqhoUnusableHobj = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqhoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Close Options
	 */
	private final Elementary mqcoImmediate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcoDelete = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcoDeletePurge = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcoKeepSub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqcoRemoveSub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqcoQuiesce = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	
	/**
	 * Instantiate a new CmqvMqho with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqho(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqho bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqho(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqhoUnusableHobj.
	 * @return the mqhoUnusableHobj attribute reference
	 */
	public ElementaryRangeReference getMqhoUnusableHobjReference() {
		return mqhoUnusableHobj.getReference();
	}

	/**
	 * Getter for mqhoUnusableHobj attribute.
	 * @return mqhoUnusableHobj attribute
	 */
	public int getMqhoUnusableHobj() {
		return mqhoUnusableHobj.getValue();
	}

	/**
	 * Setter for mqhoUnusableHobj attribute.
	 * @param mqhoUnusableHobj the new value of mqhoUnusableHobj
	 */
	public void setMqhoUnusableHobj(int mqhoUnusableHobj) {
		this.mqhoUnusableHobj.setValue(mqhoUnusableHobj);
	}
	/**
	 * Gets the reference for attribute mqhoNone.
	 * @return the mqhoNone attribute reference
	 */
	public ElementaryRangeReference getMqhoNoneReference() {
		return mqhoNone.getReference();
	}

	/**
	 * Getter for mqhoNone attribute.
	 * @return mqhoNone attribute
	 */
	public int getMqhoNone() {
		return mqhoNone.getValue();
	}

	/**
	 * Setter for mqhoNone attribute.
	 * @param mqhoNone the new value of mqhoNone
	 */
	public void setMqhoNone(int mqhoNone) {
		this.mqhoNone.setValue(mqhoNone);
	}
	/**
	 * Gets the reference for attribute mqcoImmediate.
	 * @return the mqcoImmediate attribute reference
	 */
	public ElementaryRangeReference getMqcoImmediateReference() {
		return mqcoImmediate.getReference();
	}

	/**
	 * Getter for mqcoImmediate attribute.
	 * @return mqcoImmediate attribute
	 */
	public int getMqcoImmediate() {
		return mqcoImmediate.getValue();
	}

	/**
	 * Setter for mqcoImmediate attribute.
	 * @param mqcoImmediate the new value of mqcoImmediate
	 */
	public void setMqcoImmediate(int mqcoImmediate) {
		this.mqcoImmediate.setValue(mqcoImmediate);
	}
	/**
	 * Gets the reference for attribute mqcoNone.
	 * @return the mqcoNone attribute reference
	 */
	public ElementaryRangeReference getMqcoNoneReference() {
		return mqcoNone.getReference();
	}

	/**
	 * Getter for mqcoNone attribute.
	 * @return mqcoNone attribute
	 */
	public int getMqcoNone() {
		return mqcoNone.getValue();
	}

	/**
	 * Setter for mqcoNone attribute.
	 * @param mqcoNone the new value of mqcoNone
	 */
	public void setMqcoNone(int mqcoNone) {
		this.mqcoNone.setValue(mqcoNone);
	}
	/**
	 * Gets the reference for attribute mqcoDelete.
	 * @return the mqcoDelete attribute reference
	 */
	public ElementaryRangeReference getMqcoDeleteReference() {
		return mqcoDelete.getReference();
	}

	/**
	 * Getter for mqcoDelete attribute.
	 * @return mqcoDelete attribute
	 */
	public int getMqcoDelete() {
		return mqcoDelete.getValue();
	}

	/**
	 * Setter for mqcoDelete attribute.
	 * @param mqcoDelete the new value of mqcoDelete
	 */
	public void setMqcoDelete(int mqcoDelete) {
		this.mqcoDelete.setValue(mqcoDelete);
	}
	/**
	 * Gets the reference for attribute mqcoDeletePurge.
	 * @return the mqcoDeletePurge attribute reference
	 */
	public ElementaryRangeReference getMqcoDeletePurgeReference() {
		return mqcoDeletePurge.getReference();
	}

	/**
	 * Getter for mqcoDeletePurge attribute.
	 * @return mqcoDeletePurge attribute
	 */
	public int getMqcoDeletePurge() {
		return mqcoDeletePurge.getValue();
	}

	/**
	 * Setter for mqcoDeletePurge attribute.
	 * @param mqcoDeletePurge the new value of mqcoDeletePurge
	 */
	public void setMqcoDeletePurge(int mqcoDeletePurge) {
		this.mqcoDeletePurge.setValue(mqcoDeletePurge);
	}
	/**
	 * Gets the reference for attribute mqcoKeepSub.
	 * @return the mqcoKeepSub attribute reference
	 */
	public ElementaryRangeReference getMqcoKeepSubReference() {
		return mqcoKeepSub.getReference();
	}

	/**
	 * Getter for mqcoKeepSub attribute.
	 * @return mqcoKeepSub attribute
	 */
	public int getMqcoKeepSub() {
		return mqcoKeepSub.getValue();
	}

	/**
	 * Setter for mqcoKeepSub attribute.
	 * @param mqcoKeepSub the new value of mqcoKeepSub
	 */
	public void setMqcoKeepSub(int mqcoKeepSub) {
		this.mqcoKeepSub.setValue(mqcoKeepSub);
	}
	/**
	 * Gets the reference for attribute mqcoRemoveSub.
	 * @return the mqcoRemoveSub attribute reference
	 */
	public ElementaryRangeReference getMqcoRemoveSubReference() {
		return mqcoRemoveSub.getReference();
	}

	/**
	 * Getter for mqcoRemoveSub attribute.
	 * @return mqcoRemoveSub attribute
	 */
	public int getMqcoRemoveSub() {
		return mqcoRemoveSub.getValue();
	}

	/**
	 * Setter for mqcoRemoveSub attribute.
	 * @param mqcoRemoveSub the new value of mqcoRemoveSub
	 */
	public void setMqcoRemoveSub(int mqcoRemoveSub) {
		this.mqcoRemoveSub.setValue(mqcoRemoveSub);
	}
	/**
	 * Gets the reference for attribute mqcoQuiesce.
	 * @return the mqcoQuiesce attribute reference
	 */
	public ElementaryRangeReference getMqcoQuiesceReference() {
		return mqcoQuiesce.getReference();
	}

	/**
	 * Getter for mqcoQuiesce attribute.
	 * @return mqcoQuiesce attribute
	 */
	public int getMqcoQuiesce() {
		return mqcoQuiesce.getValue();
	}

	/**
	 * Setter for mqcoQuiesce attribute.
	 * @param mqcoQuiesce the new value of mqcoQuiesce
	 */
	public void setMqcoQuiesce(int mqcoQuiesce) {
		this.mqcoQuiesce.setValue(mqcoQuiesce);
	}
}
