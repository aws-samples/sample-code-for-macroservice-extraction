package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqsco.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqscoStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSCO Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqscoVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqscoVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqscoVersion3' field, <br>
 * </p>
 * 
 * <p>About 'mqscoVersion4' field, <br>
 * </p>
 * 
 * <p>About 'mqscoVersion5' field, <br>
 * </p>
 * 
 * <p>About 'mqscoCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqscoLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqscoLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqscoLength3' field, <br>
 * </p>
 * 
 * <p>About 'mqscoLength4' field, <br>
 * </p>
 * 
 * <p>About 'mqscoLength5' field, <br>
 * </p>
 * 
 * <p>About 'mqscoCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSuiteBNotAvailable' field, <br>
 *  * SuiteB Type<br></p>
 * 
 * <p>About 'mqSuiteBNone' field, <br>
 * </p>
 * 
 * <p>About 'mqSuiteB128Bit' field, <br>
 * </p>
 * 
 * <p>About 'mqSuiteB192Bit' field, <br>
 * </p>
 * 
 * <p>About 'mqscoResetCountDefault' field, <br>
 *  * Key Reset Count<br></p>
 * 
 * <p>About 'mqCertValPolicyDefault' field, <br>
 *  * Certificate Validation Policy Type<br></p>
 * 
 * <p>About 'mqCertValPolicyAny' field, <br>
 * </p>
 * 
 * <p>About 'mqCertValPolicyRfc5280' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqsco extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSCO Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqscoStrucId = new Elementary(root,new AlphanumericType(4),"SCO ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqscoVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqscoVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqscoVersion3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqscoVersion4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqscoVersion5 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqscoCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqscoLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("532"));
	private final Elementary mqscoLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("540"));
	private final Elementary mqscoLength3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("556"));
	private final Elementary mqscoLength4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("560"));
	private final Elementary mqscoLength5 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("624"));
	private final Elementary mqscoCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("624"));
	
	/**
	 * * SuiteB Type
	 */
	private final Elementary mqSuiteBNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqSuiteBNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqSuiteB128Bit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqSuiteB192Bit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Key Reset Count
	 */
	private final Elementary mqscoResetCountDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Certificate Validation Policy Type
	 */
	private final Elementary mqCertValPolicyDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqCertValPolicyAny = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqCertValPolicyRfc5280 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * Instantiate a new CmqvMqsco with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqsco(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqsco bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqsco(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqscoStrucId.
	 * @return the mqscoStrucId attribute reference
	 */
	public ElementaryRangeReference getMqscoStrucIdReference() {
		return mqscoStrucId.getReference();
	}

	/**
	 * Getter for mqscoStrucId attribute.
	 * @return mqscoStrucId attribute
	 */
	public String getMqscoStrucId() {
		return mqscoStrucId.getValue();
	}

	/**
	 * Setter for mqscoStrucId attribute.
	 * @param mqscoStrucId the new value of mqscoStrucId
	 */
	public void setMqscoStrucId(String mqscoStrucId) {
		this.mqscoStrucId.setValue(mqscoStrucId);
	}
	/**
	 * Gets the reference for attribute mqscoVersion1.
	 * @return the mqscoVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqscoVersion1Reference() {
		return mqscoVersion1.getReference();
	}

	/**
	 * Getter for mqscoVersion1 attribute.
	 * @return mqscoVersion1 attribute
	 */
	public int getMqscoVersion1() {
		return mqscoVersion1.getValue();
	}

	/**
	 * Setter for mqscoVersion1 attribute.
	 * @param mqscoVersion1 the new value of mqscoVersion1
	 */
	public void setMqscoVersion1(int mqscoVersion1) {
		this.mqscoVersion1.setValue(mqscoVersion1);
	}
	/**
	 * Gets the reference for attribute mqscoVersion2.
	 * @return the mqscoVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqscoVersion2Reference() {
		return mqscoVersion2.getReference();
	}

	/**
	 * Getter for mqscoVersion2 attribute.
	 * @return mqscoVersion2 attribute
	 */
	public int getMqscoVersion2() {
		return mqscoVersion2.getValue();
	}

	/**
	 * Setter for mqscoVersion2 attribute.
	 * @param mqscoVersion2 the new value of mqscoVersion2
	 */
	public void setMqscoVersion2(int mqscoVersion2) {
		this.mqscoVersion2.setValue(mqscoVersion2);
	}
	/**
	 * Gets the reference for attribute mqscoVersion3.
	 * @return the mqscoVersion3 attribute reference
	 */
	public ElementaryRangeReference getMqscoVersion3Reference() {
		return mqscoVersion3.getReference();
	}

	/**
	 * Getter for mqscoVersion3 attribute.
	 * @return mqscoVersion3 attribute
	 */
	public int getMqscoVersion3() {
		return mqscoVersion3.getValue();
	}

	/**
	 * Setter for mqscoVersion3 attribute.
	 * @param mqscoVersion3 the new value of mqscoVersion3
	 */
	public void setMqscoVersion3(int mqscoVersion3) {
		this.mqscoVersion3.setValue(mqscoVersion3);
	}
	/**
	 * Gets the reference for attribute mqscoVersion4.
	 * @return the mqscoVersion4 attribute reference
	 */
	public ElementaryRangeReference getMqscoVersion4Reference() {
		return mqscoVersion4.getReference();
	}

	/**
	 * Getter for mqscoVersion4 attribute.
	 * @return mqscoVersion4 attribute
	 */
	public int getMqscoVersion4() {
		return mqscoVersion4.getValue();
	}

	/**
	 * Setter for mqscoVersion4 attribute.
	 * @param mqscoVersion4 the new value of mqscoVersion4
	 */
	public void setMqscoVersion4(int mqscoVersion4) {
		this.mqscoVersion4.setValue(mqscoVersion4);
	}
	/**
	 * Gets the reference for attribute mqscoVersion5.
	 * @return the mqscoVersion5 attribute reference
	 */
	public ElementaryRangeReference getMqscoVersion5Reference() {
		return mqscoVersion5.getReference();
	}

	/**
	 * Getter for mqscoVersion5 attribute.
	 * @return mqscoVersion5 attribute
	 */
	public int getMqscoVersion5() {
		return mqscoVersion5.getValue();
	}

	/**
	 * Setter for mqscoVersion5 attribute.
	 * @param mqscoVersion5 the new value of mqscoVersion5
	 */
	public void setMqscoVersion5(int mqscoVersion5) {
		this.mqscoVersion5.setValue(mqscoVersion5);
	}
	/**
	 * Gets the reference for attribute mqscoCurrentVersion.
	 * @return the mqscoCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqscoCurrentVersionReference() {
		return mqscoCurrentVersion.getReference();
	}

	/**
	 * Getter for mqscoCurrentVersion attribute.
	 * @return mqscoCurrentVersion attribute
	 */
	public int getMqscoCurrentVersion() {
		return mqscoCurrentVersion.getValue();
	}

	/**
	 * Setter for mqscoCurrentVersion attribute.
	 * @param mqscoCurrentVersion the new value of mqscoCurrentVersion
	 */
	public void setMqscoCurrentVersion(int mqscoCurrentVersion) {
		this.mqscoCurrentVersion.setValue(mqscoCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqscoLength1.
	 * @return the mqscoLength1 attribute reference
	 */
	public ElementaryRangeReference getMqscoLength1Reference() {
		return mqscoLength1.getReference();
	}

	/**
	 * Getter for mqscoLength1 attribute.
	 * @return mqscoLength1 attribute
	 */
	public int getMqscoLength1() {
		return mqscoLength1.getValue();
	}

	/**
	 * Setter for mqscoLength1 attribute.
	 * @param mqscoLength1 the new value of mqscoLength1
	 */
	public void setMqscoLength1(int mqscoLength1) {
		this.mqscoLength1.setValue(mqscoLength1);
	}
	/**
	 * Gets the reference for attribute mqscoLength2.
	 * @return the mqscoLength2 attribute reference
	 */
	public ElementaryRangeReference getMqscoLength2Reference() {
		return mqscoLength2.getReference();
	}

	/**
	 * Getter for mqscoLength2 attribute.
	 * @return mqscoLength2 attribute
	 */
	public int getMqscoLength2() {
		return mqscoLength2.getValue();
	}

	/**
	 * Setter for mqscoLength2 attribute.
	 * @param mqscoLength2 the new value of mqscoLength2
	 */
	public void setMqscoLength2(int mqscoLength2) {
		this.mqscoLength2.setValue(mqscoLength2);
	}
	/**
	 * Gets the reference for attribute mqscoLength3.
	 * @return the mqscoLength3 attribute reference
	 */
	public ElementaryRangeReference getMqscoLength3Reference() {
		return mqscoLength3.getReference();
	}

	/**
	 * Getter for mqscoLength3 attribute.
	 * @return mqscoLength3 attribute
	 */
	public int getMqscoLength3() {
		return mqscoLength3.getValue();
	}

	/**
	 * Setter for mqscoLength3 attribute.
	 * @param mqscoLength3 the new value of mqscoLength3
	 */
	public void setMqscoLength3(int mqscoLength3) {
		this.mqscoLength3.setValue(mqscoLength3);
	}
	/**
	 * Gets the reference for attribute mqscoLength4.
	 * @return the mqscoLength4 attribute reference
	 */
	public ElementaryRangeReference getMqscoLength4Reference() {
		return mqscoLength4.getReference();
	}

	/**
	 * Getter for mqscoLength4 attribute.
	 * @return mqscoLength4 attribute
	 */
	public int getMqscoLength4() {
		return mqscoLength4.getValue();
	}

	/**
	 * Setter for mqscoLength4 attribute.
	 * @param mqscoLength4 the new value of mqscoLength4
	 */
	public void setMqscoLength4(int mqscoLength4) {
		this.mqscoLength4.setValue(mqscoLength4);
	}
	/**
	 * Gets the reference for attribute mqscoLength5.
	 * @return the mqscoLength5 attribute reference
	 */
	public ElementaryRangeReference getMqscoLength5Reference() {
		return mqscoLength5.getReference();
	}

	/**
	 * Getter for mqscoLength5 attribute.
	 * @return mqscoLength5 attribute
	 */
	public int getMqscoLength5() {
		return mqscoLength5.getValue();
	}

	/**
	 * Setter for mqscoLength5 attribute.
	 * @param mqscoLength5 the new value of mqscoLength5
	 */
	public void setMqscoLength5(int mqscoLength5) {
		this.mqscoLength5.setValue(mqscoLength5);
	}
	/**
	 * Gets the reference for attribute mqscoCurrentLength.
	 * @return the mqscoCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqscoCurrentLengthReference() {
		return mqscoCurrentLength.getReference();
	}

	/**
	 * Getter for mqscoCurrentLength attribute.
	 * @return mqscoCurrentLength attribute
	 */
	public int getMqscoCurrentLength() {
		return mqscoCurrentLength.getValue();
	}

	/**
	 * Setter for mqscoCurrentLength attribute.
	 * @param mqscoCurrentLength the new value of mqscoCurrentLength
	 */
	public void setMqscoCurrentLength(int mqscoCurrentLength) {
		this.mqscoCurrentLength.setValue(mqscoCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqSuiteBNotAvailable.
	 * @return the mqSuiteBNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqSuiteBNotAvailableReference() {
		return mqSuiteBNotAvailable.getReference();
	}

	/**
	 * Getter for mqSuiteBNotAvailable attribute.
	 * @return mqSuiteBNotAvailable attribute
	 */
	public int getMqSuiteBNotAvailable() {
		return mqSuiteBNotAvailable.getValue();
	}

	/**
	 * Setter for mqSuiteBNotAvailable attribute.
	 * @param mqSuiteBNotAvailable the new value of mqSuiteBNotAvailable
	 */
	public void setMqSuiteBNotAvailable(int mqSuiteBNotAvailable) {
		this.mqSuiteBNotAvailable.setValue(mqSuiteBNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqSuiteBNone.
	 * @return the mqSuiteBNone attribute reference
	 */
	public ElementaryRangeReference getMqSuiteBNoneReference() {
		return mqSuiteBNone.getReference();
	}

	/**
	 * Getter for mqSuiteBNone attribute.
	 * @return mqSuiteBNone attribute
	 */
	public int getMqSuiteBNone() {
		return mqSuiteBNone.getValue();
	}

	/**
	 * Setter for mqSuiteBNone attribute.
	 * @param mqSuiteBNone the new value of mqSuiteBNone
	 */
	public void setMqSuiteBNone(int mqSuiteBNone) {
		this.mqSuiteBNone.setValue(mqSuiteBNone);
	}
	/**
	 * Gets the reference for attribute mqSuiteB128Bit.
	 * @return the mqSuiteB128Bit attribute reference
	 */
	public ElementaryRangeReference getMqSuiteB128BitReference() {
		return mqSuiteB128Bit.getReference();
	}

	/**
	 * Getter for mqSuiteB128Bit attribute.
	 * @return mqSuiteB128Bit attribute
	 */
	public int getMqSuiteB128Bit() {
		return mqSuiteB128Bit.getValue();
	}

	/**
	 * Setter for mqSuiteB128Bit attribute.
	 * @param mqSuiteB128Bit the new value of mqSuiteB128Bit
	 */
	public void setMqSuiteB128Bit(int mqSuiteB128Bit) {
		this.mqSuiteB128Bit.setValue(mqSuiteB128Bit);
	}
	/**
	 * Gets the reference for attribute mqSuiteB192Bit.
	 * @return the mqSuiteB192Bit attribute reference
	 */
	public ElementaryRangeReference getMqSuiteB192BitReference() {
		return mqSuiteB192Bit.getReference();
	}

	/**
	 * Getter for mqSuiteB192Bit attribute.
	 * @return mqSuiteB192Bit attribute
	 */
	public int getMqSuiteB192Bit() {
		return mqSuiteB192Bit.getValue();
	}

	/**
	 * Setter for mqSuiteB192Bit attribute.
	 * @param mqSuiteB192Bit the new value of mqSuiteB192Bit
	 */
	public void setMqSuiteB192Bit(int mqSuiteB192Bit) {
		this.mqSuiteB192Bit.setValue(mqSuiteB192Bit);
	}
	/**
	 * Gets the reference for attribute mqscoResetCountDefault.
	 * @return the mqscoResetCountDefault attribute reference
	 */
	public ElementaryRangeReference getMqscoResetCountDefaultReference() {
		return mqscoResetCountDefault.getReference();
	}

	/**
	 * Getter for mqscoResetCountDefault attribute.
	 * @return mqscoResetCountDefault attribute
	 */
	public int getMqscoResetCountDefault() {
		return mqscoResetCountDefault.getValue();
	}

	/**
	 * Setter for mqscoResetCountDefault attribute.
	 * @param mqscoResetCountDefault the new value of mqscoResetCountDefault
	 */
	public void setMqscoResetCountDefault(int mqscoResetCountDefault) {
		this.mqscoResetCountDefault.setValue(mqscoResetCountDefault);
	}
	/**
	 * Gets the reference for attribute mqCertValPolicyDefault.
	 * @return the mqCertValPolicyDefault attribute reference
	 */
	public ElementaryRangeReference getMqCertValPolicyDefaultReference() {
		return mqCertValPolicyDefault.getReference();
	}

	/**
	 * Getter for mqCertValPolicyDefault attribute.
	 * @return mqCertValPolicyDefault attribute
	 */
	public int getMqCertValPolicyDefault() {
		return mqCertValPolicyDefault.getValue();
	}

	/**
	 * Setter for mqCertValPolicyDefault attribute.
	 * @param mqCertValPolicyDefault the new value of mqCertValPolicyDefault
	 */
	public void setMqCertValPolicyDefault(int mqCertValPolicyDefault) {
		this.mqCertValPolicyDefault.setValue(mqCertValPolicyDefault);
	}
	/**
	 * Gets the reference for attribute mqCertValPolicyAny.
	 * @return the mqCertValPolicyAny attribute reference
	 */
	public ElementaryRangeReference getMqCertValPolicyAnyReference() {
		return mqCertValPolicyAny.getReference();
	}

	/**
	 * Getter for mqCertValPolicyAny attribute.
	 * @return mqCertValPolicyAny attribute
	 */
	public int getMqCertValPolicyAny() {
		return mqCertValPolicyAny.getValue();
	}

	/**
	 * Setter for mqCertValPolicyAny attribute.
	 * @param mqCertValPolicyAny the new value of mqCertValPolicyAny
	 */
	public void setMqCertValPolicyAny(int mqCertValPolicyAny) {
		this.mqCertValPolicyAny.setValue(mqCertValPolicyAny);
	}
	/**
	 * Gets the reference for attribute mqCertValPolicyRfc5280.
	 * @return the mqCertValPolicyRfc5280 attribute reference
	 */
	public ElementaryRangeReference getMqCertValPolicyRfc5280Reference() {
		return mqCertValPolicyRfc5280.getReference();
	}

	/**
	 * Getter for mqCertValPolicyRfc5280 attribute.
	 * @return mqCertValPolicyRfc5280 attribute
	 */
	public int getMqCertValPolicyRfc5280() {
		return mqCertValPolicyRfc5280.getValue();
	}

	/**
	 * Setter for mqCertValPolicyRfc5280 attribute.
	 * @param mqCertValPolicyRfc5280 the new value of mqCertValPolicyRfc5280
	 */
	public void setMqCertValPolicyRfc5280(int mqCertValPolicyRfc5280) {
		this.mqCertValPolicyRfc5280.setValue(mqCertValPolicyRfc5280);
	}
}
