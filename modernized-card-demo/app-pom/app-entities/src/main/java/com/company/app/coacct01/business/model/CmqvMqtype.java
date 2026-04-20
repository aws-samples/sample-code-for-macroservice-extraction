package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqtype.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqtypeAsSet' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSETMP Function<br>
 *  ****************************************************************<br>
 *  * Property data types<br></p>
 * 
 * <p>About 'mqtypeNull' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeBoolean' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeByteString' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeInt8' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeInt16' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeInt32' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeLong' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeInt64' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeFloat32' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeFloat64' field, <br>
 * </p>
 * 
 * <p>About 'mqtypeString' field, <br>
 * </p>
 * 
 * <p>About 'mqvlNullTerminated' field, <br>
 *  * Property value lengths<br></p>
 * 
 * <p>About 'mqvlEmptyString' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqtype extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSETMP Function
	 * ****************************************************************
	 * * Property data types
	 */
	private final Elementary mqtypeAsSet = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtypeNull = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqtypeBoolean = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqtypeByteString = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqtypeInt8 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqtypeInt16 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqtypeInt32 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqtypeLong = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqtypeInt64 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqtypeFloat32 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqtypeFloat64 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqtypeString = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	
	/**
	 * * Property value lengths
	 */
	private final Elementary mqvlNullTerminated = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqvlEmptyString = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new CmqvMqtype with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqtype(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqtype bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqtype(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqtypeAsSet.
	 * @return the mqtypeAsSet attribute reference
	 */
	public ElementaryRangeReference getMqtypeAsSetReference() {
		return mqtypeAsSet.getReference();
	}

	/**
	 * Getter for mqtypeAsSet attribute.
	 * @return mqtypeAsSet attribute
	 */
	public int getMqtypeAsSet() {
		return mqtypeAsSet.getValue();
	}

	/**
	 * Setter for mqtypeAsSet attribute.
	 * @param mqtypeAsSet the new value of mqtypeAsSet
	 */
	public void setMqtypeAsSet(int mqtypeAsSet) {
		this.mqtypeAsSet.setValue(mqtypeAsSet);
	}
	/**
	 * Gets the reference for attribute mqtypeNull.
	 * @return the mqtypeNull attribute reference
	 */
	public ElementaryRangeReference getMqtypeNullReference() {
		return mqtypeNull.getReference();
	}

	/**
	 * Getter for mqtypeNull attribute.
	 * @return mqtypeNull attribute
	 */
	public int getMqtypeNull() {
		return mqtypeNull.getValue();
	}

	/**
	 * Setter for mqtypeNull attribute.
	 * @param mqtypeNull the new value of mqtypeNull
	 */
	public void setMqtypeNull(int mqtypeNull) {
		this.mqtypeNull.setValue(mqtypeNull);
	}
	/**
	 * Gets the reference for attribute mqtypeBoolean.
	 * @return the mqtypeBoolean attribute reference
	 */
	public ElementaryRangeReference getMqtypeBooleanReference() {
		return mqtypeBoolean.getReference();
	}

	/**
	 * Getter for mqtypeBoolean attribute.
	 * @return mqtypeBoolean attribute
	 */
	public int getMqtypeBoolean() {
		return mqtypeBoolean.getValue();
	}

	/**
	 * Setter for mqtypeBoolean attribute.
	 * @param mqtypeBoolean the new value of mqtypeBoolean
	 */
	public void setMqtypeBoolean(int mqtypeBoolean) {
		this.mqtypeBoolean.setValue(mqtypeBoolean);
	}
	/**
	 * Gets the reference for attribute mqtypeByteString.
	 * @return the mqtypeByteString attribute reference
	 */
	public ElementaryRangeReference getMqtypeByteStringReference() {
		return mqtypeByteString.getReference();
	}

	/**
	 * Getter for mqtypeByteString attribute.
	 * @return mqtypeByteString attribute
	 */
	public int getMqtypeByteString() {
		return mqtypeByteString.getValue();
	}

	/**
	 * Setter for mqtypeByteString attribute.
	 * @param mqtypeByteString the new value of mqtypeByteString
	 */
	public void setMqtypeByteString(int mqtypeByteString) {
		this.mqtypeByteString.setValue(mqtypeByteString);
	}
	/**
	 * Gets the reference for attribute mqtypeInt8.
	 * @return the mqtypeInt8 attribute reference
	 */
	public ElementaryRangeReference getMqtypeInt8Reference() {
		return mqtypeInt8.getReference();
	}

	/**
	 * Getter for mqtypeInt8 attribute.
	 * @return mqtypeInt8 attribute
	 */
	public int getMqtypeInt8() {
		return mqtypeInt8.getValue();
	}

	/**
	 * Setter for mqtypeInt8 attribute.
	 * @param mqtypeInt8 the new value of mqtypeInt8
	 */
	public void setMqtypeInt8(int mqtypeInt8) {
		this.mqtypeInt8.setValue(mqtypeInt8);
	}
	/**
	 * Gets the reference for attribute mqtypeInt16.
	 * @return the mqtypeInt16 attribute reference
	 */
	public ElementaryRangeReference getMqtypeInt16Reference() {
		return mqtypeInt16.getReference();
	}

	/**
	 * Getter for mqtypeInt16 attribute.
	 * @return mqtypeInt16 attribute
	 */
	public int getMqtypeInt16() {
		return mqtypeInt16.getValue();
	}

	/**
	 * Setter for mqtypeInt16 attribute.
	 * @param mqtypeInt16 the new value of mqtypeInt16
	 */
	public void setMqtypeInt16(int mqtypeInt16) {
		this.mqtypeInt16.setValue(mqtypeInt16);
	}
	/**
	 * Gets the reference for attribute mqtypeInt32.
	 * @return the mqtypeInt32 attribute reference
	 */
	public ElementaryRangeReference getMqtypeInt32Reference() {
		return mqtypeInt32.getReference();
	}

	/**
	 * Getter for mqtypeInt32 attribute.
	 * @return mqtypeInt32 attribute
	 */
	public int getMqtypeInt32() {
		return mqtypeInt32.getValue();
	}

	/**
	 * Setter for mqtypeInt32 attribute.
	 * @param mqtypeInt32 the new value of mqtypeInt32
	 */
	public void setMqtypeInt32(int mqtypeInt32) {
		this.mqtypeInt32.setValue(mqtypeInt32);
	}
	/**
	 * Gets the reference for attribute mqtypeLong.
	 * @return the mqtypeLong attribute reference
	 */
	public ElementaryRangeReference getMqtypeLongReference() {
		return mqtypeLong.getReference();
	}

	/**
	 * Getter for mqtypeLong attribute.
	 * @return mqtypeLong attribute
	 */
	public int getMqtypeLong() {
		return mqtypeLong.getValue();
	}

	/**
	 * Setter for mqtypeLong attribute.
	 * @param mqtypeLong the new value of mqtypeLong
	 */
	public void setMqtypeLong(int mqtypeLong) {
		this.mqtypeLong.setValue(mqtypeLong);
	}
	/**
	 * Gets the reference for attribute mqtypeInt64.
	 * @return the mqtypeInt64 attribute reference
	 */
	public ElementaryRangeReference getMqtypeInt64Reference() {
		return mqtypeInt64.getReference();
	}

	/**
	 * Getter for mqtypeInt64 attribute.
	 * @return mqtypeInt64 attribute
	 */
	public int getMqtypeInt64() {
		return mqtypeInt64.getValue();
	}

	/**
	 * Setter for mqtypeInt64 attribute.
	 * @param mqtypeInt64 the new value of mqtypeInt64
	 */
	public void setMqtypeInt64(int mqtypeInt64) {
		this.mqtypeInt64.setValue(mqtypeInt64);
	}
	/**
	 * Gets the reference for attribute mqtypeFloat32.
	 * @return the mqtypeFloat32 attribute reference
	 */
	public ElementaryRangeReference getMqtypeFloat32Reference() {
		return mqtypeFloat32.getReference();
	}

	/**
	 * Getter for mqtypeFloat32 attribute.
	 * @return mqtypeFloat32 attribute
	 */
	public int getMqtypeFloat32() {
		return mqtypeFloat32.getValue();
	}

	/**
	 * Setter for mqtypeFloat32 attribute.
	 * @param mqtypeFloat32 the new value of mqtypeFloat32
	 */
	public void setMqtypeFloat32(int mqtypeFloat32) {
		this.mqtypeFloat32.setValue(mqtypeFloat32);
	}
	/**
	 * Gets the reference for attribute mqtypeFloat64.
	 * @return the mqtypeFloat64 attribute reference
	 */
	public ElementaryRangeReference getMqtypeFloat64Reference() {
		return mqtypeFloat64.getReference();
	}

	/**
	 * Getter for mqtypeFloat64 attribute.
	 * @return mqtypeFloat64 attribute
	 */
	public int getMqtypeFloat64() {
		return mqtypeFloat64.getValue();
	}

	/**
	 * Setter for mqtypeFloat64 attribute.
	 * @param mqtypeFloat64 the new value of mqtypeFloat64
	 */
	public void setMqtypeFloat64(int mqtypeFloat64) {
		this.mqtypeFloat64.setValue(mqtypeFloat64);
	}
	/**
	 * Gets the reference for attribute mqtypeString.
	 * @return the mqtypeString attribute reference
	 */
	public ElementaryRangeReference getMqtypeStringReference() {
		return mqtypeString.getReference();
	}

	/**
	 * Getter for mqtypeString attribute.
	 * @return mqtypeString attribute
	 */
	public int getMqtypeString() {
		return mqtypeString.getValue();
	}

	/**
	 * Setter for mqtypeString attribute.
	 * @param mqtypeString the new value of mqtypeString
	 */
	public void setMqtypeString(int mqtypeString) {
		this.mqtypeString.setValue(mqtypeString);
	}
	/**
	 * Gets the reference for attribute mqvlNullTerminated.
	 * @return the mqvlNullTerminated attribute reference
	 */
	public ElementaryRangeReference getMqvlNullTerminatedReference() {
		return mqvlNullTerminated.getReference();
	}

	/**
	 * Getter for mqvlNullTerminated attribute.
	 * @return mqvlNullTerminated attribute
	 */
	public int getMqvlNullTerminated() {
		return mqvlNullTerminated.getValue();
	}

	/**
	 * Setter for mqvlNullTerminated attribute.
	 * @param mqvlNullTerminated the new value of mqvlNullTerminated
	 */
	public void setMqvlNullTerminated(int mqvlNullTerminated) {
		this.mqvlNullTerminated.setValue(mqvlNullTerminated);
	}
	/**
	 * Gets the reference for attribute mqvlEmptyString.
	 * @return the mqvlEmptyString attribute reference
	 */
	public ElementaryRangeReference getMqvlEmptyStringReference() {
		return mqvlEmptyString.getReference();
	}

	/**
	 * Getter for mqvlEmptyString attribute.
	 * @return mqvlEmptyString attribute
	 */
	public int getMqvlEmptyString() {
		return mqvlEmptyString.getValue();
	}

	/**
	 * Setter for mqvlEmptyString attribute.
	 * @param mqvlEmptyString the new value of mqvlEmptyString
	 */
	public void setMqvlEmptyString(int mqvlEmptyString) {
		this.mqvlEmptyString.setValue(mqvlEmptyString);
	}
}
