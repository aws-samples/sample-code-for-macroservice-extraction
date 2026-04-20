package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqso.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqsoNone' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQSUB Function<br>
 *  ****************************************************************<br>
 *  * Subscribe Options<br></p>
 * 
 * <p>About 'mqsoNonDurable' field, <br>
 * </p>
 * 
 * <p>About 'mqsoReadAheadAsQDef' field, <br>
 * </p>
 * 
 * <p>About 'mqsoAlter' field, <br>
 * </p>
 * 
 * <p>About 'mqsoCreate' field, <br>
 * </p>
 * 
 * <p>About 'mqsoResume' field, <br>
 * </p>
 * 
 * <p>About 'mqsoDurable' field, <br>
 * </p>
 * 
 * <p>About 'mqsoGroupSub' field, <br>
 * </p>
 * 
 * <p>About 'mqsoManaged' field, <br>
 * </p>
 * 
 * <p>About 'mqsoSetIdentityContext' field, <br>
 * </p>
 * 
 * <p>About 'mqsoNoMulticast' field, <br>
 * </p>
 * 
 * <p>About 'mqsoFixedUserid' field, <br>
 * </p>
 * 
 * <p>About 'mqsoAnyUserid' field, <br>
 * </p>
 * 
 * <p>About 'mqsoPublicationsOnRequest' field, <br>
 * </p>
 * 
 * <p>About 'mqsoNewPublicationsOnly' field, <br>
 * </p>
 * 
 * <p>About 'mqsoFailIfQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqsoAlternateUserAuthority' field, <br>
 * </p>
 * 
 * <p>About 'mqsoWildcardChar' field, <br>
 * </p>
 * 
 * <p>About 'mqsoWildcardTopic' field, <br>
 * </p>
 * 
 * <p>About 'mqsoSetCorrelId' field, <br>
 * </p>
 * 
 * <p>About 'mqsoScopeQmgr' field, <br>
 * </p>
 * 
 * <p>About 'mqsoNoReadAhead' field, <br>
 * </p>
 * 
 * <p>About 'mqsoReadAhead' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqso extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQSUB Function
	 * ****************************************************************
	 * * Subscribe Options
	 */
	private final Elementary mqsoNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsoNonDurable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsoReadAheadAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsoAlter = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsoCreate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqsoResume = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqsoDurable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqsoGroupSub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqsoManaged = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqsoSetIdentityContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqsoNoMulticast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqsoFixedUserid = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqsoAnyUserid = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqsoPublicationsOnRequest = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqsoNewPublicationsOnly = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4096"));
	private final Elementary mqsoFailIfQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8192"));
	private final Elementary mqsoAlternateUserAuthority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262144"));
	private final Elementary mqsoWildcardChar = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1048576"));
	private final Elementary mqsoWildcardTopic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097152"));
	private final Elementary mqsoSetCorrelId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4194304"));
	private final Elementary mqsoScopeQmgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("67108864"));
	private final Elementary mqsoNoReadAhead = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("134217728"));
	private final Elementary mqsoReadAhead = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("268435456"));
	
	/**
	 * Instantiate a new CmqvMqso with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqso(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqso bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqso(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqsoNone.
	 * @return the mqsoNone attribute reference
	 */
	public ElementaryRangeReference getMqsoNoneReference() {
		return mqsoNone.getReference();
	}

	/**
	 * Getter for mqsoNone attribute.
	 * @return mqsoNone attribute
	 */
	public int getMqsoNone() {
		return mqsoNone.getValue();
	}

	/**
	 * Setter for mqsoNone attribute.
	 * @param mqsoNone the new value of mqsoNone
	 */
	public void setMqsoNone(int mqsoNone) {
		this.mqsoNone.setValue(mqsoNone);
	}
	/**
	 * Gets the reference for attribute mqsoNonDurable.
	 * @return the mqsoNonDurable attribute reference
	 */
	public ElementaryRangeReference getMqsoNonDurableReference() {
		return mqsoNonDurable.getReference();
	}

	/**
	 * Getter for mqsoNonDurable attribute.
	 * @return mqsoNonDurable attribute
	 */
	public int getMqsoNonDurable() {
		return mqsoNonDurable.getValue();
	}

	/**
	 * Setter for mqsoNonDurable attribute.
	 * @param mqsoNonDurable the new value of mqsoNonDurable
	 */
	public void setMqsoNonDurable(int mqsoNonDurable) {
		this.mqsoNonDurable.setValue(mqsoNonDurable);
	}
	/**
	 * Gets the reference for attribute mqsoReadAheadAsQDef.
	 * @return the mqsoReadAheadAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqsoReadAheadAsQDefReference() {
		return mqsoReadAheadAsQDef.getReference();
	}

	/**
	 * Getter for mqsoReadAheadAsQDef attribute.
	 * @return mqsoReadAheadAsQDef attribute
	 */
	public int getMqsoReadAheadAsQDef() {
		return mqsoReadAheadAsQDef.getValue();
	}

	/**
	 * Setter for mqsoReadAheadAsQDef attribute.
	 * @param mqsoReadAheadAsQDef the new value of mqsoReadAheadAsQDef
	 */
	public void setMqsoReadAheadAsQDef(int mqsoReadAheadAsQDef) {
		this.mqsoReadAheadAsQDef.setValue(mqsoReadAheadAsQDef);
	}
	/**
	 * Gets the reference for attribute mqsoAlter.
	 * @return the mqsoAlter attribute reference
	 */
	public ElementaryRangeReference getMqsoAlterReference() {
		return mqsoAlter.getReference();
	}

	/**
	 * Getter for mqsoAlter attribute.
	 * @return mqsoAlter attribute
	 */
	public int getMqsoAlter() {
		return mqsoAlter.getValue();
	}

	/**
	 * Setter for mqsoAlter attribute.
	 * @param mqsoAlter the new value of mqsoAlter
	 */
	public void setMqsoAlter(int mqsoAlter) {
		this.mqsoAlter.setValue(mqsoAlter);
	}
	/**
	 * Gets the reference for attribute mqsoCreate.
	 * @return the mqsoCreate attribute reference
	 */
	public ElementaryRangeReference getMqsoCreateReference() {
		return mqsoCreate.getReference();
	}

	/**
	 * Getter for mqsoCreate attribute.
	 * @return mqsoCreate attribute
	 */
	public int getMqsoCreate() {
		return mqsoCreate.getValue();
	}

	/**
	 * Setter for mqsoCreate attribute.
	 * @param mqsoCreate the new value of mqsoCreate
	 */
	public void setMqsoCreate(int mqsoCreate) {
		this.mqsoCreate.setValue(mqsoCreate);
	}
	/**
	 * Gets the reference for attribute mqsoResume.
	 * @return the mqsoResume attribute reference
	 */
	public ElementaryRangeReference getMqsoResumeReference() {
		return mqsoResume.getReference();
	}

	/**
	 * Getter for mqsoResume attribute.
	 * @return mqsoResume attribute
	 */
	public int getMqsoResume() {
		return mqsoResume.getValue();
	}

	/**
	 * Setter for mqsoResume attribute.
	 * @param mqsoResume the new value of mqsoResume
	 */
	public void setMqsoResume(int mqsoResume) {
		this.mqsoResume.setValue(mqsoResume);
	}
	/**
	 * Gets the reference for attribute mqsoDurable.
	 * @return the mqsoDurable attribute reference
	 */
	public ElementaryRangeReference getMqsoDurableReference() {
		return mqsoDurable.getReference();
	}

	/**
	 * Getter for mqsoDurable attribute.
	 * @return mqsoDurable attribute
	 */
	public int getMqsoDurable() {
		return mqsoDurable.getValue();
	}

	/**
	 * Setter for mqsoDurable attribute.
	 * @param mqsoDurable the new value of mqsoDurable
	 */
	public void setMqsoDurable(int mqsoDurable) {
		this.mqsoDurable.setValue(mqsoDurable);
	}
	/**
	 * Gets the reference for attribute mqsoGroupSub.
	 * @return the mqsoGroupSub attribute reference
	 */
	public ElementaryRangeReference getMqsoGroupSubReference() {
		return mqsoGroupSub.getReference();
	}

	/**
	 * Getter for mqsoGroupSub attribute.
	 * @return mqsoGroupSub attribute
	 */
	public int getMqsoGroupSub() {
		return mqsoGroupSub.getValue();
	}

	/**
	 * Setter for mqsoGroupSub attribute.
	 * @param mqsoGroupSub the new value of mqsoGroupSub
	 */
	public void setMqsoGroupSub(int mqsoGroupSub) {
		this.mqsoGroupSub.setValue(mqsoGroupSub);
	}
	/**
	 * Gets the reference for attribute mqsoManaged.
	 * @return the mqsoManaged attribute reference
	 */
	public ElementaryRangeReference getMqsoManagedReference() {
		return mqsoManaged.getReference();
	}

	/**
	 * Getter for mqsoManaged attribute.
	 * @return mqsoManaged attribute
	 */
	public int getMqsoManaged() {
		return mqsoManaged.getValue();
	}

	/**
	 * Setter for mqsoManaged attribute.
	 * @param mqsoManaged the new value of mqsoManaged
	 */
	public void setMqsoManaged(int mqsoManaged) {
		this.mqsoManaged.setValue(mqsoManaged);
	}
	/**
	 * Gets the reference for attribute mqsoSetIdentityContext.
	 * @return the mqsoSetIdentityContext attribute reference
	 */
	public ElementaryRangeReference getMqsoSetIdentityContextReference() {
		return mqsoSetIdentityContext.getReference();
	}

	/**
	 * Getter for mqsoSetIdentityContext attribute.
	 * @return mqsoSetIdentityContext attribute
	 */
	public int getMqsoSetIdentityContext() {
		return mqsoSetIdentityContext.getValue();
	}

	/**
	 * Setter for mqsoSetIdentityContext attribute.
	 * @param mqsoSetIdentityContext the new value of mqsoSetIdentityContext
	 */
	public void setMqsoSetIdentityContext(int mqsoSetIdentityContext) {
		this.mqsoSetIdentityContext.setValue(mqsoSetIdentityContext);
	}
	/**
	 * Gets the reference for attribute mqsoNoMulticast.
	 * @return the mqsoNoMulticast attribute reference
	 */
	public ElementaryRangeReference getMqsoNoMulticastReference() {
		return mqsoNoMulticast.getReference();
	}

	/**
	 * Getter for mqsoNoMulticast attribute.
	 * @return mqsoNoMulticast attribute
	 */
	public int getMqsoNoMulticast() {
		return mqsoNoMulticast.getValue();
	}

	/**
	 * Setter for mqsoNoMulticast attribute.
	 * @param mqsoNoMulticast the new value of mqsoNoMulticast
	 */
	public void setMqsoNoMulticast(int mqsoNoMulticast) {
		this.mqsoNoMulticast.setValue(mqsoNoMulticast);
	}
	/**
	 * Gets the reference for attribute mqsoFixedUserid.
	 * @return the mqsoFixedUserid attribute reference
	 */
	public ElementaryRangeReference getMqsoFixedUseridReference() {
		return mqsoFixedUserid.getReference();
	}

	/**
	 * Getter for mqsoFixedUserid attribute.
	 * @return mqsoFixedUserid attribute
	 */
	public int getMqsoFixedUserid() {
		return mqsoFixedUserid.getValue();
	}

	/**
	 * Setter for mqsoFixedUserid attribute.
	 * @param mqsoFixedUserid the new value of mqsoFixedUserid
	 */
	public void setMqsoFixedUserid(int mqsoFixedUserid) {
		this.mqsoFixedUserid.setValue(mqsoFixedUserid);
	}
	/**
	 * Gets the reference for attribute mqsoAnyUserid.
	 * @return the mqsoAnyUserid attribute reference
	 */
	public ElementaryRangeReference getMqsoAnyUseridReference() {
		return mqsoAnyUserid.getReference();
	}

	/**
	 * Getter for mqsoAnyUserid attribute.
	 * @return mqsoAnyUserid attribute
	 */
	public int getMqsoAnyUserid() {
		return mqsoAnyUserid.getValue();
	}

	/**
	 * Setter for mqsoAnyUserid attribute.
	 * @param mqsoAnyUserid the new value of mqsoAnyUserid
	 */
	public void setMqsoAnyUserid(int mqsoAnyUserid) {
		this.mqsoAnyUserid.setValue(mqsoAnyUserid);
	}
	/**
	 * Gets the reference for attribute mqsoPublicationsOnRequest.
	 * @return the mqsoPublicationsOnRequest attribute reference
	 */
	public ElementaryRangeReference getMqsoPublicationsOnRequestReference() {
		return mqsoPublicationsOnRequest.getReference();
	}

	/**
	 * Getter for mqsoPublicationsOnRequest attribute.
	 * @return mqsoPublicationsOnRequest attribute
	 */
	public int getMqsoPublicationsOnRequest() {
		return mqsoPublicationsOnRequest.getValue();
	}

	/**
	 * Setter for mqsoPublicationsOnRequest attribute.
	 * @param mqsoPublicationsOnRequest the new value of mqsoPublicationsOnRequest
	 */
	public void setMqsoPublicationsOnRequest(int mqsoPublicationsOnRequest) {
		this.mqsoPublicationsOnRequest.setValue(mqsoPublicationsOnRequest);
	}
	/**
	 * Gets the reference for attribute mqsoNewPublicationsOnly.
	 * @return the mqsoNewPublicationsOnly attribute reference
	 */
	public ElementaryRangeReference getMqsoNewPublicationsOnlyReference() {
		return mqsoNewPublicationsOnly.getReference();
	}

	/**
	 * Getter for mqsoNewPublicationsOnly attribute.
	 * @return mqsoNewPublicationsOnly attribute
	 */
	public int getMqsoNewPublicationsOnly() {
		return mqsoNewPublicationsOnly.getValue();
	}

	/**
	 * Setter for mqsoNewPublicationsOnly attribute.
	 * @param mqsoNewPublicationsOnly the new value of mqsoNewPublicationsOnly
	 */
	public void setMqsoNewPublicationsOnly(int mqsoNewPublicationsOnly) {
		this.mqsoNewPublicationsOnly.setValue(mqsoNewPublicationsOnly);
	}
	/**
	 * Gets the reference for attribute mqsoFailIfQuiescing.
	 * @return the mqsoFailIfQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqsoFailIfQuiescingReference() {
		return mqsoFailIfQuiescing.getReference();
	}

	/**
	 * Getter for mqsoFailIfQuiescing attribute.
	 * @return mqsoFailIfQuiescing attribute
	 */
	public int getMqsoFailIfQuiescing() {
		return mqsoFailIfQuiescing.getValue();
	}

	/**
	 * Setter for mqsoFailIfQuiescing attribute.
	 * @param mqsoFailIfQuiescing the new value of mqsoFailIfQuiescing
	 */
	public void setMqsoFailIfQuiescing(int mqsoFailIfQuiescing) {
		this.mqsoFailIfQuiescing.setValue(mqsoFailIfQuiescing);
	}
	/**
	 * Gets the reference for attribute mqsoAlternateUserAuthority.
	 * @return the mqsoAlternateUserAuthority attribute reference
	 */
	public ElementaryRangeReference getMqsoAlternateUserAuthorityReference() {
		return mqsoAlternateUserAuthority.getReference();
	}

	/**
	 * Getter for mqsoAlternateUserAuthority attribute.
	 * @return mqsoAlternateUserAuthority attribute
	 */
	public int getMqsoAlternateUserAuthority() {
		return mqsoAlternateUserAuthority.getValue();
	}

	/**
	 * Setter for mqsoAlternateUserAuthority attribute.
	 * @param mqsoAlternateUserAuthority the new value of mqsoAlternateUserAuthority
	 */
	public void setMqsoAlternateUserAuthority(int mqsoAlternateUserAuthority) {
		this.mqsoAlternateUserAuthority.setValue(mqsoAlternateUserAuthority);
	}
	/**
	 * Gets the reference for attribute mqsoWildcardChar.
	 * @return the mqsoWildcardChar attribute reference
	 */
	public ElementaryRangeReference getMqsoWildcardCharReference() {
		return mqsoWildcardChar.getReference();
	}

	/**
	 * Getter for mqsoWildcardChar attribute.
	 * @return mqsoWildcardChar attribute
	 */
	public int getMqsoWildcardChar() {
		return mqsoWildcardChar.getValue();
	}

	/**
	 * Setter for mqsoWildcardChar attribute.
	 * @param mqsoWildcardChar the new value of mqsoWildcardChar
	 */
	public void setMqsoWildcardChar(int mqsoWildcardChar) {
		this.mqsoWildcardChar.setValue(mqsoWildcardChar);
	}
	/**
	 * Gets the reference for attribute mqsoWildcardTopic.
	 * @return the mqsoWildcardTopic attribute reference
	 */
	public ElementaryRangeReference getMqsoWildcardTopicReference() {
		return mqsoWildcardTopic.getReference();
	}

	/**
	 * Getter for mqsoWildcardTopic attribute.
	 * @return mqsoWildcardTopic attribute
	 */
	public int getMqsoWildcardTopic() {
		return mqsoWildcardTopic.getValue();
	}

	/**
	 * Setter for mqsoWildcardTopic attribute.
	 * @param mqsoWildcardTopic the new value of mqsoWildcardTopic
	 */
	public void setMqsoWildcardTopic(int mqsoWildcardTopic) {
		this.mqsoWildcardTopic.setValue(mqsoWildcardTopic);
	}
	/**
	 * Gets the reference for attribute mqsoSetCorrelId.
	 * @return the mqsoSetCorrelId attribute reference
	 */
	public ElementaryRangeReference getMqsoSetCorrelIdReference() {
		return mqsoSetCorrelId.getReference();
	}

	/**
	 * Getter for mqsoSetCorrelId attribute.
	 * @return mqsoSetCorrelId attribute
	 */
	public int getMqsoSetCorrelId() {
		return mqsoSetCorrelId.getValue();
	}

	/**
	 * Setter for mqsoSetCorrelId attribute.
	 * @param mqsoSetCorrelId the new value of mqsoSetCorrelId
	 */
	public void setMqsoSetCorrelId(int mqsoSetCorrelId) {
		this.mqsoSetCorrelId.setValue(mqsoSetCorrelId);
	}
	/**
	 * Gets the reference for attribute mqsoScopeQmgr.
	 * @return the mqsoScopeQmgr attribute reference
	 */
	public ElementaryRangeReference getMqsoScopeQmgrReference() {
		return mqsoScopeQmgr.getReference();
	}

	/**
	 * Getter for mqsoScopeQmgr attribute.
	 * @return mqsoScopeQmgr attribute
	 */
	public int getMqsoScopeQmgr() {
		return mqsoScopeQmgr.getValue();
	}

	/**
	 * Setter for mqsoScopeQmgr attribute.
	 * @param mqsoScopeQmgr the new value of mqsoScopeQmgr
	 */
	public void setMqsoScopeQmgr(int mqsoScopeQmgr) {
		this.mqsoScopeQmgr.setValue(mqsoScopeQmgr);
	}
	/**
	 * Gets the reference for attribute mqsoNoReadAhead.
	 * @return the mqsoNoReadAhead attribute reference
	 */
	public ElementaryRangeReference getMqsoNoReadAheadReference() {
		return mqsoNoReadAhead.getReference();
	}

	/**
	 * Getter for mqsoNoReadAhead attribute.
	 * @return mqsoNoReadAhead attribute
	 */
	public int getMqsoNoReadAhead() {
		return mqsoNoReadAhead.getValue();
	}

	/**
	 * Setter for mqsoNoReadAhead attribute.
	 * @param mqsoNoReadAhead the new value of mqsoNoReadAhead
	 */
	public void setMqsoNoReadAhead(int mqsoNoReadAhead) {
		this.mqsoNoReadAhead.setValue(mqsoNoReadAhead);
	}
	/**
	 * Gets the reference for attribute mqsoReadAhead.
	 * @return the mqsoReadAhead attribute reference
	 */
	public ElementaryRangeReference getMqsoReadAheadReference() {
		return mqsoReadAhead.getReference();
	}

	/**
	 * Getter for mqsoReadAhead attribute.
	 * @return mqsoReadAhead attribute
	 */
	public int getMqsoReadAhead() {
		return mqsoReadAhead.getValue();
	}

	/**
	 * Setter for mqsoReadAhead attribute.
	 * @param mqsoReadAhead the new value of mqsoReadAhead
	 */
	public void setMqsoReadAhead(int mqsoReadAhead) {
		this.mqsoReadAhead.setValue(mqsoReadAhead);
	}
}
