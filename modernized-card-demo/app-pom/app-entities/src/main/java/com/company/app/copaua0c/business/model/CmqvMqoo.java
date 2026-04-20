package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqoo.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqooBindAsQDef' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQOPEN Function<br>
 *  ****************************************************************<br>
 *  * Open Options<br></p>
 * 
 * <p>About 'mqooReadAheadAsQDef' field, <br>
 * </p>
 * 
 * <p>About 'mqooInputAsQDef' field, <br>
 * </p>
 * 
 * <p>About 'mqooInputShared' field, <br>
 * </p>
 * 
 * <p>About 'mqooInputExclusive' field, <br>
 * </p>
 * 
 * <p>About 'mqooBrowse' field, <br>
 * </p>
 * 
 * <p>About 'mqooOutput' field, <br>
 * </p>
 * 
 * <p>About 'mqooInquire' field, <br>
 * </p>
 * 
 * <p>About 'mqooSet' field, <br>
 * </p>
 * 
 * <p>About 'mqooSaveAllContext' field, <br>
 * </p>
 * 
 * <p>About 'mqooPassIdentityContext' field, <br>
 * </p>
 * 
 * <p>About 'mqooPassAllContext' field, <br>
 * </p>
 * 
 * <p>About 'mqooSetIdentityContext' field, <br>
 * </p>
 * 
 * <p>About 'mqooSetAllContext' field, <br>
 * </p>
 * 
 * <p>About 'mqooAlternateUserAuthority' field, <br>
 * </p>
 * 
 * <p>About 'mqooFailIfQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqooBindOnOpen' field, <br>
 * </p>
 * 
 * <p>About 'mqooBindOnGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqooBindNotFixed' field, <br>
 * </p>
 * 
 * <p>About 'mqooCoOp' field, <br>
 * </p>
 * 
 * <p>About 'mqooNoReadAhead' field, <br>
 * </p>
 * 
 * <p>About 'mqooReadAhead' field, <br>
 * </p>
 * 
 * <p>About 'mqooNoMulticast' field, <br>
 * </p>
 * 
 * <p>About 'mqooResolveLocalQ' field, <br>
 * </p>
 * 
 * <p>About 'mqooResolveLocalTopic' field, <br>
 * </p>
 * 
 * <p>About 'mqooResolveNames' field, <br>
 *  * Following used in C++ only<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqoo extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQOPEN Function
	 * ****************************************************************
	 * * Open Options
	 */
	private final Elementary mqooBindAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqooReadAheadAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqooInputAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqooInputShared = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqooInputExclusive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqooBrowse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqooOutput = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqooInquire = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqooSet = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqooSaveAllContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqooPassIdentityContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqooPassAllContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqooSetIdentityContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqooSetAllContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqooAlternateUserAuthority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4096"));
	private final Elementary mqooFailIfQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	private final Elementary mqooBindOnOpen = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16384"));
	private final Elementary mqooBindOnGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4194304"));
	private final Elementary mqooBindNotFixed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32768"));
	private final Elementary mqooCoOp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("131072"));
	private final Elementary mqooNoReadAhead = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("524288"));
	private final Elementary mqooReadAhead = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1048576"));
	private final Elementary mqooNoMulticast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097152"));
	private final Elementary mqooResolveLocalQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262144"));
	private final Elementary mqooResolveLocalTopic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262144"));
	
	/**
	 * * Following used in C++ only
	 */
	private final Elementary mqooResolveNames = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	
	/**
	 * Instantiate a new CmqvMqoo with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqoo(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqoo bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqoo(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqooBindAsQDef.
	 * @return the mqooBindAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqooBindAsQDefReference() {
		return mqooBindAsQDef.getReference();
	}

	/**
	 * Getter for mqooBindAsQDef attribute.
	 * @return mqooBindAsQDef attribute
	 */
	public int getMqooBindAsQDef() {
		return mqooBindAsQDef.getValue();
	}

	/**
	 * Setter for mqooBindAsQDef attribute.
	 * @param mqooBindAsQDef the new value of mqooBindAsQDef
	 */
	public void setMqooBindAsQDef(int mqooBindAsQDef) {
		this.mqooBindAsQDef.setValue(mqooBindAsQDef);
	}
	/**
	 * Gets the reference for attribute mqooReadAheadAsQDef.
	 * @return the mqooReadAheadAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqooReadAheadAsQDefReference() {
		return mqooReadAheadAsQDef.getReference();
	}

	/**
	 * Getter for mqooReadAheadAsQDef attribute.
	 * @return mqooReadAheadAsQDef attribute
	 */
	public int getMqooReadAheadAsQDef() {
		return mqooReadAheadAsQDef.getValue();
	}

	/**
	 * Setter for mqooReadAheadAsQDef attribute.
	 * @param mqooReadAheadAsQDef the new value of mqooReadAheadAsQDef
	 */
	public void setMqooReadAheadAsQDef(int mqooReadAheadAsQDef) {
		this.mqooReadAheadAsQDef.setValue(mqooReadAheadAsQDef);
	}
	/**
	 * Gets the reference for attribute mqooInputAsQDef.
	 * @return the mqooInputAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqooInputAsQDefReference() {
		return mqooInputAsQDef.getReference();
	}

	/**
	 * Getter for mqooInputAsQDef attribute.
	 * @return mqooInputAsQDef attribute
	 */
	public int getMqooInputAsQDef() {
		return mqooInputAsQDef.getValue();
	}

	/**
	 * Setter for mqooInputAsQDef attribute.
	 * @param mqooInputAsQDef the new value of mqooInputAsQDef
	 */
	public void setMqooInputAsQDef(int mqooInputAsQDef) {
		this.mqooInputAsQDef.setValue(mqooInputAsQDef);
	}
	/**
	 * Gets the reference for attribute mqooInputShared.
	 * @return the mqooInputShared attribute reference
	 */
	public ElementaryRangeReference getMqooInputSharedReference() {
		return mqooInputShared.getReference();
	}

	/**
	 * Getter for mqooInputShared attribute.
	 * @return mqooInputShared attribute
	 */
	public int getMqooInputShared() {
		return mqooInputShared.getValue();
	}

	/**
	 * Setter for mqooInputShared attribute.
	 * @param mqooInputShared the new value of mqooInputShared
	 */
	public void setMqooInputShared(int mqooInputShared) {
		this.mqooInputShared.setValue(mqooInputShared);
	}
	/**
	 * Gets the reference for attribute mqooInputExclusive.
	 * @return the mqooInputExclusive attribute reference
	 */
	public ElementaryRangeReference getMqooInputExclusiveReference() {
		return mqooInputExclusive.getReference();
	}

	/**
	 * Getter for mqooInputExclusive attribute.
	 * @return mqooInputExclusive attribute
	 */
	public int getMqooInputExclusive() {
		return mqooInputExclusive.getValue();
	}

	/**
	 * Setter for mqooInputExclusive attribute.
	 * @param mqooInputExclusive the new value of mqooInputExclusive
	 */
	public void setMqooInputExclusive(int mqooInputExclusive) {
		this.mqooInputExclusive.setValue(mqooInputExclusive);
	}
	/**
	 * Gets the reference for attribute mqooBrowse.
	 * @return the mqooBrowse attribute reference
	 */
	public ElementaryRangeReference getMqooBrowseReference() {
		return mqooBrowse.getReference();
	}

	/**
	 * Getter for mqooBrowse attribute.
	 * @return mqooBrowse attribute
	 */
	public int getMqooBrowse() {
		return mqooBrowse.getValue();
	}

	/**
	 * Setter for mqooBrowse attribute.
	 * @param mqooBrowse the new value of mqooBrowse
	 */
	public void setMqooBrowse(int mqooBrowse) {
		this.mqooBrowse.setValue(mqooBrowse);
	}
	/**
	 * Gets the reference for attribute mqooOutput.
	 * @return the mqooOutput attribute reference
	 */
	public ElementaryRangeReference getMqooOutputReference() {
		return mqooOutput.getReference();
	}

	/**
	 * Getter for mqooOutput attribute.
	 * @return mqooOutput attribute
	 */
	public int getMqooOutput() {
		return mqooOutput.getValue();
	}

	/**
	 * Setter for mqooOutput attribute.
	 * @param mqooOutput the new value of mqooOutput
	 */
	public void setMqooOutput(int mqooOutput) {
		this.mqooOutput.setValue(mqooOutput);
	}
	/**
	 * Gets the reference for attribute mqooInquire.
	 * @return the mqooInquire attribute reference
	 */
	public ElementaryRangeReference getMqooInquireReference() {
		return mqooInquire.getReference();
	}

	/**
	 * Getter for mqooInquire attribute.
	 * @return mqooInquire attribute
	 */
	public int getMqooInquire() {
		return mqooInquire.getValue();
	}

	/**
	 * Setter for mqooInquire attribute.
	 * @param mqooInquire the new value of mqooInquire
	 */
	public void setMqooInquire(int mqooInquire) {
		this.mqooInquire.setValue(mqooInquire);
	}
	/**
	 * Gets the reference for attribute mqooSet.
	 * @return the mqooSet attribute reference
	 */
	public ElementaryRangeReference getMqooSetReference() {
		return mqooSet.getReference();
	}

	/**
	 * Getter for mqooSet attribute.
	 * @return mqooSet attribute
	 */
	public int getMqooSet() {
		return mqooSet.getValue();
	}

	/**
	 * Setter for mqooSet attribute.
	 * @param mqooSet the new value of mqooSet
	 */
	public void setMqooSet(int mqooSet) {
		this.mqooSet.setValue(mqooSet);
	}
	/**
	 * Gets the reference for attribute mqooSaveAllContext.
	 * @return the mqooSaveAllContext attribute reference
	 */
	public ElementaryRangeReference getMqooSaveAllContextReference() {
		return mqooSaveAllContext.getReference();
	}

	/**
	 * Getter for mqooSaveAllContext attribute.
	 * @return mqooSaveAllContext attribute
	 */
	public int getMqooSaveAllContext() {
		return mqooSaveAllContext.getValue();
	}

	/**
	 * Setter for mqooSaveAllContext attribute.
	 * @param mqooSaveAllContext the new value of mqooSaveAllContext
	 */
	public void setMqooSaveAllContext(int mqooSaveAllContext) {
		this.mqooSaveAllContext.setValue(mqooSaveAllContext);
	}
	/**
	 * Gets the reference for attribute mqooPassIdentityContext.
	 * @return the mqooPassIdentityContext attribute reference
	 */
	public ElementaryRangeReference getMqooPassIdentityContextReference() {
		return mqooPassIdentityContext.getReference();
	}

	/**
	 * Getter for mqooPassIdentityContext attribute.
	 * @return mqooPassIdentityContext attribute
	 */
	public int getMqooPassIdentityContext() {
		return mqooPassIdentityContext.getValue();
	}

	/**
	 * Setter for mqooPassIdentityContext attribute.
	 * @param mqooPassIdentityContext the new value of mqooPassIdentityContext
	 */
	public void setMqooPassIdentityContext(int mqooPassIdentityContext) {
		this.mqooPassIdentityContext.setValue(mqooPassIdentityContext);
	}
	/**
	 * Gets the reference for attribute mqooPassAllContext.
	 * @return the mqooPassAllContext attribute reference
	 */
	public ElementaryRangeReference getMqooPassAllContextReference() {
		return mqooPassAllContext.getReference();
	}

	/**
	 * Getter for mqooPassAllContext attribute.
	 * @return mqooPassAllContext attribute
	 */
	public int getMqooPassAllContext() {
		return mqooPassAllContext.getValue();
	}

	/**
	 * Setter for mqooPassAllContext attribute.
	 * @param mqooPassAllContext the new value of mqooPassAllContext
	 */
	public void setMqooPassAllContext(int mqooPassAllContext) {
		this.mqooPassAllContext.setValue(mqooPassAllContext);
	}
	/**
	 * Gets the reference for attribute mqooSetIdentityContext.
	 * @return the mqooSetIdentityContext attribute reference
	 */
	public ElementaryRangeReference getMqooSetIdentityContextReference() {
		return mqooSetIdentityContext.getReference();
	}

	/**
	 * Getter for mqooSetIdentityContext attribute.
	 * @return mqooSetIdentityContext attribute
	 */
	public int getMqooSetIdentityContext() {
		return mqooSetIdentityContext.getValue();
	}

	/**
	 * Setter for mqooSetIdentityContext attribute.
	 * @param mqooSetIdentityContext the new value of mqooSetIdentityContext
	 */
	public void setMqooSetIdentityContext(int mqooSetIdentityContext) {
		this.mqooSetIdentityContext.setValue(mqooSetIdentityContext);
	}
	/**
	 * Gets the reference for attribute mqooSetAllContext.
	 * @return the mqooSetAllContext attribute reference
	 */
	public ElementaryRangeReference getMqooSetAllContextReference() {
		return mqooSetAllContext.getReference();
	}

	/**
	 * Getter for mqooSetAllContext attribute.
	 * @return mqooSetAllContext attribute
	 */
	public int getMqooSetAllContext() {
		return mqooSetAllContext.getValue();
	}

	/**
	 * Setter for mqooSetAllContext attribute.
	 * @param mqooSetAllContext the new value of mqooSetAllContext
	 */
	public void setMqooSetAllContext(int mqooSetAllContext) {
		this.mqooSetAllContext.setValue(mqooSetAllContext);
	}
	/**
	 * Gets the reference for attribute mqooAlternateUserAuthority.
	 * @return the mqooAlternateUserAuthority attribute reference
	 */
	public ElementaryRangeReference getMqooAlternateUserAuthorityReference() {
		return mqooAlternateUserAuthority.getReference();
	}

	/**
	 * Getter for mqooAlternateUserAuthority attribute.
	 * @return mqooAlternateUserAuthority attribute
	 */
	public int getMqooAlternateUserAuthority() {
		return mqooAlternateUserAuthority.getValue();
	}

	/**
	 * Setter for mqooAlternateUserAuthority attribute.
	 * @param mqooAlternateUserAuthority the new value of mqooAlternateUserAuthority
	 */
	public void setMqooAlternateUserAuthority(int mqooAlternateUserAuthority) {
		this.mqooAlternateUserAuthority.setValue(mqooAlternateUserAuthority);
	}
	/**
	 * Gets the reference for attribute mqooFailIfQuiescing.
	 * @return the mqooFailIfQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqooFailIfQuiescingReference() {
		return mqooFailIfQuiescing.getReference();
	}

	/**
	 * Getter for mqooFailIfQuiescing attribute.
	 * @return mqooFailIfQuiescing attribute
	 */
	public int getMqooFailIfQuiescing() {
		return mqooFailIfQuiescing.getValue();
	}

	/**
	 * Setter for mqooFailIfQuiescing attribute.
	 * @param mqooFailIfQuiescing the new value of mqooFailIfQuiescing
	 */
	public void setMqooFailIfQuiescing(int mqooFailIfQuiescing) {
		this.mqooFailIfQuiescing.setValue(mqooFailIfQuiescing);
	}
	/**
	 * Gets the reference for attribute mqooBindOnOpen.
	 * @return the mqooBindOnOpen attribute reference
	 */
	public ElementaryRangeReference getMqooBindOnOpenReference() {
		return mqooBindOnOpen.getReference();
	}

	/**
	 * Getter for mqooBindOnOpen attribute.
	 * @return mqooBindOnOpen attribute
	 */
	public int getMqooBindOnOpen() {
		return mqooBindOnOpen.getValue();
	}

	/**
	 * Setter for mqooBindOnOpen attribute.
	 * @param mqooBindOnOpen the new value of mqooBindOnOpen
	 */
	public void setMqooBindOnOpen(int mqooBindOnOpen) {
		this.mqooBindOnOpen.setValue(mqooBindOnOpen);
	}
	/**
	 * Gets the reference for attribute mqooBindOnGroup.
	 * @return the mqooBindOnGroup attribute reference
	 */
	public ElementaryRangeReference getMqooBindOnGroupReference() {
		return mqooBindOnGroup.getReference();
	}

	/**
	 * Getter for mqooBindOnGroup attribute.
	 * @return mqooBindOnGroup attribute
	 */
	public int getMqooBindOnGroup() {
		return mqooBindOnGroup.getValue();
	}

	/**
	 * Setter for mqooBindOnGroup attribute.
	 * @param mqooBindOnGroup the new value of mqooBindOnGroup
	 */
	public void setMqooBindOnGroup(int mqooBindOnGroup) {
		this.mqooBindOnGroup.setValue(mqooBindOnGroup);
	}
	/**
	 * Gets the reference for attribute mqooBindNotFixed.
	 * @return the mqooBindNotFixed attribute reference
	 */
	public ElementaryRangeReference getMqooBindNotFixedReference() {
		return mqooBindNotFixed.getReference();
	}

	/**
	 * Getter for mqooBindNotFixed attribute.
	 * @return mqooBindNotFixed attribute
	 */
	public int getMqooBindNotFixed() {
		return mqooBindNotFixed.getValue();
	}

	/**
	 * Setter for mqooBindNotFixed attribute.
	 * @param mqooBindNotFixed the new value of mqooBindNotFixed
	 */
	public void setMqooBindNotFixed(int mqooBindNotFixed) {
		this.mqooBindNotFixed.setValue(mqooBindNotFixed);
	}
	/**
	 * Gets the reference for attribute mqooCoOp.
	 * @return the mqooCoOp attribute reference
	 */
	public ElementaryRangeReference getMqooCoOpReference() {
		return mqooCoOp.getReference();
	}

	/**
	 * Getter for mqooCoOp attribute.
	 * @return mqooCoOp attribute
	 */
	public int getMqooCoOp() {
		return mqooCoOp.getValue();
	}

	/**
	 * Setter for mqooCoOp attribute.
	 * @param mqooCoOp the new value of mqooCoOp
	 */
	public void setMqooCoOp(int mqooCoOp) {
		this.mqooCoOp.setValue(mqooCoOp);
	}
	/**
	 * Gets the reference for attribute mqooNoReadAhead.
	 * @return the mqooNoReadAhead attribute reference
	 */
	public ElementaryRangeReference getMqooNoReadAheadReference() {
		return mqooNoReadAhead.getReference();
	}

	/**
	 * Getter for mqooNoReadAhead attribute.
	 * @return mqooNoReadAhead attribute
	 */
	public int getMqooNoReadAhead() {
		return mqooNoReadAhead.getValue();
	}

	/**
	 * Setter for mqooNoReadAhead attribute.
	 * @param mqooNoReadAhead the new value of mqooNoReadAhead
	 */
	public void setMqooNoReadAhead(int mqooNoReadAhead) {
		this.mqooNoReadAhead.setValue(mqooNoReadAhead);
	}
	/**
	 * Gets the reference for attribute mqooReadAhead.
	 * @return the mqooReadAhead attribute reference
	 */
	public ElementaryRangeReference getMqooReadAheadReference() {
		return mqooReadAhead.getReference();
	}

	/**
	 * Getter for mqooReadAhead attribute.
	 * @return mqooReadAhead attribute
	 */
	public int getMqooReadAhead() {
		return mqooReadAhead.getValue();
	}

	/**
	 * Setter for mqooReadAhead attribute.
	 * @param mqooReadAhead the new value of mqooReadAhead
	 */
	public void setMqooReadAhead(int mqooReadAhead) {
		this.mqooReadAhead.setValue(mqooReadAhead);
	}
	/**
	 * Gets the reference for attribute mqooNoMulticast.
	 * @return the mqooNoMulticast attribute reference
	 */
	public ElementaryRangeReference getMqooNoMulticastReference() {
		return mqooNoMulticast.getReference();
	}

	/**
	 * Getter for mqooNoMulticast attribute.
	 * @return mqooNoMulticast attribute
	 */
	public int getMqooNoMulticast() {
		return mqooNoMulticast.getValue();
	}

	/**
	 * Setter for mqooNoMulticast attribute.
	 * @param mqooNoMulticast the new value of mqooNoMulticast
	 */
	public void setMqooNoMulticast(int mqooNoMulticast) {
		this.mqooNoMulticast.setValue(mqooNoMulticast);
	}
	/**
	 * Gets the reference for attribute mqooResolveLocalQ.
	 * @return the mqooResolveLocalQ attribute reference
	 */
	public ElementaryRangeReference getMqooResolveLocalQReference() {
		return mqooResolveLocalQ.getReference();
	}

	/**
	 * Getter for mqooResolveLocalQ attribute.
	 * @return mqooResolveLocalQ attribute
	 */
	public int getMqooResolveLocalQ() {
		return mqooResolveLocalQ.getValue();
	}

	/**
	 * Setter for mqooResolveLocalQ attribute.
	 * @param mqooResolveLocalQ the new value of mqooResolveLocalQ
	 */
	public void setMqooResolveLocalQ(int mqooResolveLocalQ) {
		this.mqooResolveLocalQ.setValue(mqooResolveLocalQ);
	}
	/**
	 * Gets the reference for attribute mqooResolveLocalTopic.
	 * @return the mqooResolveLocalTopic attribute reference
	 */
	public ElementaryRangeReference getMqooResolveLocalTopicReference() {
		return mqooResolveLocalTopic.getReference();
	}

	/**
	 * Getter for mqooResolveLocalTopic attribute.
	 * @return mqooResolveLocalTopic attribute
	 */
	public int getMqooResolveLocalTopic() {
		return mqooResolveLocalTopic.getValue();
	}

	/**
	 * Setter for mqooResolveLocalTopic attribute.
	 * @param mqooResolveLocalTopic the new value of mqooResolveLocalTopic
	 */
	public void setMqooResolveLocalTopic(int mqooResolveLocalTopic) {
		this.mqooResolveLocalTopic.setValue(mqooResolveLocalTopic);
	}
	/**
	 * Gets the reference for attribute mqooResolveNames.
	 * @return the mqooResolveNames attribute reference
	 */
	public ElementaryRangeReference getMqooResolveNamesReference() {
		return mqooResolveNames.getReference();
	}

	/**
	 * Getter for mqooResolveNames attribute.
	 * @return mqooResolveNames attribute
	 */
	public int getMqooResolveNames() {
		return mqooResolveNames.getValue();
	}

	/**
	 * Setter for mqooResolveNames attribute.
	 * @param mqooResolveNames the new value of mqooResolveNames
	 */
	public void setMqooResolveNames(int mqooResolveNames) {
		this.mqooResolveNames.setValue(mqooResolveNames);
	}
}
