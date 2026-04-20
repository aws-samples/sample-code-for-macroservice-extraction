package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqiih.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqiihStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQIIH Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqiihVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqiihCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqiihLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqiihCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqiihNone' field, <br>
 *  * Flags<br></p>
 * 
 * <p>About 'mqiihPassExpiration' field, <br>
 * </p>
 * 
 * <p>About 'mqiihUnlimitedExpiration' field, <br>
 * </p>
 * 
 * <p>About 'mqiihReplyFormatNone' field, <br>
 * </p>
 * 
 * <p>About 'mqiihIgnorePurg' field, <br>
 * </p>
 * 
 * <p>About 'mqiihCm0RequestResponse' field, <br>
 * </p>
 * 
 * <p>About 'mqiautNone' field, <br>
 *  * Authenticator<br></p>
 * 
 * <p>About 'mqitiiNone' field, <br>
 *  * Transaction Instance Identifier<br></p>
 * 
 * <p>About 'mqitsInConversation' field, <br>
 *  * Transaction States<br></p>
 * 
 * <p>About 'mqitsNotInConversation' field, <br>
 * </p>
 * 
 * <p>About 'mqitsArchitected' field, <br>
 * </p>
 * 
 * <p>About 'mqicmCommitThenSend' field, <br>
 *  * Commit Modes<br></p>
 * 
 * <p>About 'mqicmSendThenCommit' field, <br>
 * </p>
 * 
 * <p>About 'mqissCheck' field, <br>
 *  * Security Scopes<br></p>
 * 
 * <p>About 'mqissFull' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqiih extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQIIH Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqiihStrucId = new Elementary(root,new AlphanumericType(4),"IIH ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqiihVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqiihCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqiihLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("84"));
	private final Elementary mqiihCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("84"));
	
	/**
	 * * Flags
	 */
	private final Elementary mqiihNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqiihPassExpiration = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqiihUnlimitedExpiration = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqiihReplyFormatNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqiihIgnorePurg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqiihCm0RequestResponse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	
	/**
	 * * Authenticator
	 */
	private final Elementary mqiautNone = new Elementary(root,new AlphanumericType(8)," ");
	
	/**
	 * * Transaction Instance Identifier
	 */
	private final Elementary mqitiiNone = new Elementary(root,new AlphanumericType(16),Record.LOW_VALUES);
	
	/**
	 * * Transaction States
	 */
	private final Elementary mqitsInConversation = new Elementary(root,new AlphanumericType(1),"C");
	private final Elementary mqitsNotInConversation = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary mqitsArchitected = new Elementary(root,new AlphanumericType(1),"A");
	
	/**
	 * * Commit Modes
	 */
	private final Elementary mqicmCommitThenSend = new Elementary(root,new AlphanumericType(1),"0");
	private final Elementary mqicmSendThenCommit = new Elementary(root,new AlphanumericType(1),"1");
	
	/**
	 * * Security Scopes
	 */
	private final Elementary mqissCheck = new Elementary(root,new AlphanumericType(1),"C");
	private final Elementary mqissFull = new Elementary(root,new AlphanumericType(1),"F");
	
	/**
	 * Instantiate a new CmqvMqiih with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqiih(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqiih bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqiih(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqiihStrucId.
	 * @return the mqiihStrucId attribute reference
	 */
	public ElementaryRangeReference getMqiihStrucIdReference() {
		return mqiihStrucId.getReference();
	}

	/**
	 * Getter for mqiihStrucId attribute.
	 * @return mqiihStrucId attribute
	 */
	public String getMqiihStrucId() {
		return mqiihStrucId.getValue();
	}

	/**
	 * Setter for mqiihStrucId attribute.
	 * @param mqiihStrucId the new value of mqiihStrucId
	 */
	public void setMqiihStrucId(String mqiihStrucId) {
		this.mqiihStrucId.setValue(mqiihStrucId);
	}
	/**
	 * Gets the reference for attribute mqiihVersion1.
	 * @return the mqiihVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqiihVersion1Reference() {
		return mqiihVersion1.getReference();
	}

	/**
	 * Getter for mqiihVersion1 attribute.
	 * @return mqiihVersion1 attribute
	 */
	public int getMqiihVersion1() {
		return mqiihVersion1.getValue();
	}

	/**
	 * Setter for mqiihVersion1 attribute.
	 * @param mqiihVersion1 the new value of mqiihVersion1
	 */
	public void setMqiihVersion1(int mqiihVersion1) {
		this.mqiihVersion1.setValue(mqiihVersion1);
	}
	/**
	 * Gets the reference for attribute mqiihCurrentVersion.
	 * @return the mqiihCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqiihCurrentVersionReference() {
		return mqiihCurrentVersion.getReference();
	}

	/**
	 * Getter for mqiihCurrentVersion attribute.
	 * @return mqiihCurrentVersion attribute
	 */
	public int getMqiihCurrentVersion() {
		return mqiihCurrentVersion.getValue();
	}

	/**
	 * Setter for mqiihCurrentVersion attribute.
	 * @param mqiihCurrentVersion the new value of mqiihCurrentVersion
	 */
	public void setMqiihCurrentVersion(int mqiihCurrentVersion) {
		this.mqiihCurrentVersion.setValue(mqiihCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqiihLength1.
	 * @return the mqiihLength1 attribute reference
	 */
	public ElementaryRangeReference getMqiihLength1Reference() {
		return mqiihLength1.getReference();
	}

	/**
	 * Getter for mqiihLength1 attribute.
	 * @return mqiihLength1 attribute
	 */
	public int getMqiihLength1() {
		return mqiihLength1.getValue();
	}

	/**
	 * Setter for mqiihLength1 attribute.
	 * @param mqiihLength1 the new value of mqiihLength1
	 */
	public void setMqiihLength1(int mqiihLength1) {
		this.mqiihLength1.setValue(mqiihLength1);
	}
	/**
	 * Gets the reference for attribute mqiihCurrentLength.
	 * @return the mqiihCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqiihCurrentLengthReference() {
		return mqiihCurrentLength.getReference();
	}

	/**
	 * Getter for mqiihCurrentLength attribute.
	 * @return mqiihCurrentLength attribute
	 */
	public int getMqiihCurrentLength() {
		return mqiihCurrentLength.getValue();
	}

	/**
	 * Setter for mqiihCurrentLength attribute.
	 * @param mqiihCurrentLength the new value of mqiihCurrentLength
	 */
	public void setMqiihCurrentLength(int mqiihCurrentLength) {
		this.mqiihCurrentLength.setValue(mqiihCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqiihNone.
	 * @return the mqiihNone attribute reference
	 */
	public ElementaryRangeReference getMqiihNoneReference() {
		return mqiihNone.getReference();
	}

	/**
	 * Getter for mqiihNone attribute.
	 * @return mqiihNone attribute
	 */
	public int getMqiihNone() {
		return mqiihNone.getValue();
	}

	/**
	 * Setter for mqiihNone attribute.
	 * @param mqiihNone the new value of mqiihNone
	 */
	public void setMqiihNone(int mqiihNone) {
		this.mqiihNone.setValue(mqiihNone);
	}
	/**
	 * Gets the reference for attribute mqiihPassExpiration.
	 * @return the mqiihPassExpiration attribute reference
	 */
	public ElementaryRangeReference getMqiihPassExpirationReference() {
		return mqiihPassExpiration.getReference();
	}

	/**
	 * Getter for mqiihPassExpiration attribute.
	 * @return mqiihPassExpiration attribute
	 */
	public int getMqiihPassExpiration() {
		return mqiihPassExpiration.getValue();
	}

	/**
	 * Setter for mqiihPassExpiration attribute.
	 * @param mqiihPassExpiration the new value of mqiihPassExpiration
	 */
	public void setMqiihPassExpiration(int mqiihPassExpiration) {
		this.mqiihPassExpiration.setValue(mqiihPassExpiration);
	}
	/**
	 * Gets the reference for attribute mqiihUnlimitedExpiration.
	 * @return the mqiihUnlimitedExpiration attribute reference
	 */
	public ElementaryRangeReference getMqiihUnlimitedExpirationReference() {
		return mqiihUnlimitedExpiration.getReference();
	}

	/**
	 * Getter for mqiihUnlimitedExpiration attribute.
	 * @return mqiihUnlimitedExpiration attribute
	 */
	public int getMqiihUnlimitedExpiration() {
		return mqiihUnlimitedExpiration.getValue();
	}

	/**
	 * Setter for mqiihUnlimitedExpiration attribute.
	 * @param mqiihUnlimitedExpiration the new value of mqiihUnlimitedExpiration
	 */
	public void setMqiihUnlimitedExpiration(int mqiihUnlimitedExpiration) {
		this.mqiihUnlimitedExpiration.setValue(mqiihUnlimitedExpiration);
	}
	/**
	 * Gets the reference for attribute mqiihReplyFormatNone.
	 * @return the mqiihReplyFormatNone attribute reference
	 */
	public ElementaryRangeReference getMqiihReplyFormatNoneReference() {
		return mqiihReplyFormatNone.getReference();
	}

	/**
	 * Getter for mqiihReplyFormatNone attribute.
	 * @return mqiihReplyFormatNone attribute
	 */
	public int getMqiihReplyFormatNone() {
		return mqiihReplyFormatNone.getValue();
	}

	/**
	 * Setter for mqiihReplyFormatNone attribute.
	 * @param mqiihReplyFormatNone the new value of mqiihReplyFormatNone
	 */
	public void setMqiihReplyFormatNone(int mqiihReplyFormatNone) {
		this.mqiihReplyFormatNone.setValue(mqiihReplyFormatNone);
	}
	/**
	 * Gets the reference for attribute mqiihIgnorePurg.
	 * @return the mqiihIgnorePurg attribute reference
	 */
	public ElementaryRangeReference getMqiihIgnorePurgReference() {
		return mqiihIgnorePurg.getReference();
	}

	/**
	 * Getter for mqiihIgnorePurg attribute.
	 * @return mqiihIgnorePurg attribute
	 */
	public int getMqiihIgnorePurg() {
		return mqiihIgnorePurg.getValue();
	}

	/**
	 * Setter for mqiihIgnorePurg attribute.
	 * @param mqiihIgnorePurg the new value of mqiihIgnorePurg
	 */
	public void setMqiihIgnorePurg(int mqiihIgnorePurg) {
		this.mqiihIgnorePurg.setValue(mqiihIgnorePurg);
	}
	/**
	 * Gets the reference for attribute mqiihCm0RequestResponse.
	 * @return the mqiihCm0RequestResponse attribute reference
	 */
	public ElementaryRangeReference getMqiihCm0RequestResponseReference() {
		return mqiihCm0RequestResponse.getReference();
	}

	/**
	 * Getter for mqiihCm0RequestResponse attribute.
	 * @return mqiihCm0RequestResponse attribute
	 */
	public int getMqiihCm0RequestResponse() {
		return mqiihCm0RequestResponse.getValue();
	}

	/**
	 * Setter for mqiihCm0RequestResponse attribute.
	 * @param mqiihCm0RequestResponse the new value of mqiihCm0RequestResponse
	 */
	public void setMqiihCm0RequestResponse(int mqiihCm0RequestResponse) {
		this.mqiihCm0RequestResponse.setValue(mqiihCm0RequestResponse);
	}
	/**
	 * Gets the reference for attribute mqiautNone.
	 * @return the mqiautNone attribute reference
	 */
	public ElementaryRangeReference getMqiautNoneReference() {
		return mqiautNone.getReference();
	}

	/**
	 * Getter for mqiautNone attribute.
	 * @return mqiautNone attribute
	 */
	public String getMqiautNone() {
		return mqiautNone.getValue();
	}

	/**
	 * Setter for mqiautNone attribute.
	 * @param mqiautNone the new value of mqiautNone
	 */
	public void setMqiautNone(String mqiautNone) {
		this.mqiautNone.setValue(mqiautNone);
	}
	/**
	 * Gets the reference for attribute mqitiiNone.
	 * @return the mqitiiNone attribute reference
	 */
	public ElementaryRangeReference getMqitiiNoneReference() {
		return mqitiiNone.getReference();
	}

	/**
	 * Getter for mqitiiNone attribute.
	 * @return mqitiiNone attribute
	 */
	public String getMqitiiNone() {
		return mqitiiNone.getValue();
	}

	/**
	 * Setter for mqitiiNone attribute.
	 * @param mqitiiNone the new value of mqitiiNone
	 */
	public void setMqitiiNone(String mqitiiNone) {
		this.mqitiiNone.setValue(mqitiiNone);
	}
	/**
	 * Gets the reference for attribute mqitsInConversation.
	 * @return the mqitsInConversation attribute reference
	 */
	public ElementaryRangeReference getMqitsInConversationReference() {
		return mqitsInConversation.getReference();
	}

	/**
	 * Getter for mqitsInConversation attribute.
	 * @return mqitsInConversation attribute
	 */
	public String getMqitsInConversation() {
		return mqitsInConversation.getValue();
	}

	/**
	 * Setter for mqitsInConversation attribute.
	 * @param mqitsInConversation the new value of mqitsInConversation
	 */
	public void setMqitsInConversation(String mqitsInConversation) {
		this.mqitsInConversation.setValue(mqitsInConversation);
	}
	/**
	 * Gets the reference for attribute mqitsNotInConversation.
	 * @return the mqitsNotInConversation attribute reference
	 */
	public ElementaryRangeReference getMqitsNotInConversationReference() {
		return mqitsNotInConversation.getReference();
	}

	/**
	 * Getter for mqitsNotInConversation attribute.
	 * @return mqitsNotInConversation attribute
	 */
	public String getMqitsNotInConversation() {
		return mqitsNotInConversation.getValue();
	}

	/**
	 * Setter for mqitsNotInConversation attribute.
	 * @param mqitsNotInConversation the new value of mqitsNotInConversation
	 */
	public void setMqitsNotInConversation(String mqitsNotInConversation) {
		this.mqitsNotInConversation.setValue(mqitsNotInConversation);
	}
	/**
	 * Gets the reference for attribute mqitsArchitected.
	 * @return the mqitsArchitected attribute reference
	 */
	public ElementaryRangeReference getMqitsArchitectedReference() {
		return mqitsArchitected.getReference();
	}

	/**
	 * Getter for mqitsArchitected attribute.
	 * @return mqitsArchitected attribute
	 */
	public String getMqitsArchitected() {
		return mqitsArchitected.getValue();
	}

	/**
	 * Setter for mqitsArchitected attribute.
	 * @param mqitsArchitected the new value of mqitsArchitected
	 */
	public void setMqitsArchitected(String mqitsArchitected) {
		this.mqitsArchitected.setValue(mqitsArchitected);
	}
	/**
	 * Gets the reference for attribute mqicmCommitThenSend.
	 * @return the mqicmCommitThenSend attribute reference
	 */
	public ElementaryRangeReference getMqicmCommitThenSendReference() {
		return mqicmCommitThenSend.getReference();
	}

	/**
	 * Getter for mqicmCommitThenSend attribute.
	 * @return mqicmCommitThenSend attribute
	 */
	public String getMqicmCommitThenSend() {
		return mqicmCommitThenSend.getValue();
	}

	/**
	 * Setter for mqicmCommitThenSend attribute.
	 * @param mqicmCommitThenSend the new value of mqicmCommitThenSend
	 */
	public void setMqicmCommitThenSend(String mqicmCommitThenSend) {
		this.mqicmCommitThenSend.setValue(mqicmCommitThenSend);
	}
	/**
	 * Gets the reference for attribute mqicmSendThenCommit.
	 * @return the mqicmSendThenCommit attribute reference
	 */
	public ElementaryRangeReference getMqicmSendThenCommitReference() {
		return mqicmSendThenCommit.getReference();
	}

	/**
	 * Getter for mqicmSendThenCommit attribute.
	 * @return mqicmSendThenCommit attribute
	 */
	public String getMqicmSendThenCommit() {
		return mqicmSendThenCommit.getValue();
	}

	/**
	 * Setter for mqicmSendThenCommit attribute.
	 * @param mqicmSendThenCommit the new value of mqicmSendThenCommit
	 */
	public void setMqicmSendThenCommit(String mqicmSendThenCommit) {
		this.mqicmSendThenCommit.setValue(mqicmSendThenCommit);
	}
	/**
	 * Gets the reference for attribute mqissCheck.
	 * @return the mqissCheck attribute reference
	 */
	public ElementaryRangeReference getMqissCheckReference() {
		return mqissCheck.getReference();
	}

	/**
	 * Getter for mqissCheck attribute.
	 * @return mqissCheck attribute
	 */
	public String getMqissCheck() {
		return mqissCheck.getValue();
	}

	/**
	 * Setter for mqissCheck attribute.
	 * @param mqissCheck the new value of mqissCheck
	 */
	public void setMqissCheck(String mqissCheck) {
		this.mqissCheck.setValue(mqissCheck);
	}
	/**
	 * Gets the reference for attribute mqissFull.
	 * @return the mqissFull attribute reference
	 */
	public ElementaryRangeReference getMqissFullReference() {
		return mqissFull.getReference();
	}

	/**
	 * Getter for mqissFull attribute.
	 * @return mqissFull attribute
	 */
	public String getMqissFull() {
		return mqissFull.getValue();
	}

	/**
	 * Setter for mqissFull attribute.
	 * @param mqissFull the new value of mqissFull
	 */
	public void setMqissFull(String mqissFull) {
		this.mqissFull.setValue(mqissFull);
	}
}
