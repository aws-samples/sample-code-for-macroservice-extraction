package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqdlv.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqdlvAsParent' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to Topic Attributes<br>
 *  ****************************************************************<br>
 *  * Persistent/Non-persistent Message Delivery<br></p>
 * 
 * <p>About 'mqdlvAll' field, <br>
 * </p>
 * 
 * <p>About 'mqdlvAllDur' field, <br>
 * </p>
 * 
 * <p>About 'mqdlvAllAvail' field, <br>
 * </p>
 * 
 * <p>About 'mqmasterNo' field, <br>
 *  * Master administration<br></p>
 * 
 * <p>About 'mqmasterYes' field, <br>
 * </p>
 * 
 * <p>About 'mqscopeAll' field, <br>
 *  * Publish scope<br></p>
 * 
 * <p>About 'mqscopeAsParent' field, <br>
 * </p>
 * 
 * <p>About 'mqscopeQmgr' field, <br>
 * </p>
 * 
 * <p>About 'mqsubDurableAsParent' field, <br>
 *  * Durable subscriptions<br></p>
 * 
 * <p>About 'mqsubDurableAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqsubDurableInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqtaBlock' field, <br>
 *  * Wildcards<br></p>
 * 
 * <p>About 'mqtaPassthru' field, <br>
 * </p>
 * 
 * <p>About 'mqtaSubAsParent' field, <br>
 *  * Subscriptions Allowed<br></p>
 * 
 * <p>About 'mqtaSubInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqtaSubAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqtaProxySubForce' field, <br>
 *  * Proxy Sub Propagation<br></p>
 * 
 * <p>About 'mqtaProxySubFirstuse' field, <br>
 * </p>
 * 
 * <p>About 'mqtaPubAsParent' field, <br>
 *  * Publications Allowed<br></p>
 * 
 * <p>About 'mqtaPubInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqtaPubAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqtoptLocal' field, <br>
 *  * Topic Type<br></p>
 * 
 * <p>About 'mqtoptCluster' field, <br>
 * </p>
 * 
 * <p>About 'mqtoptAll' field, <br>
 * </p>
 * 
 * <p>About 'mqmcAsParent' field, <br>
 *  * Multicast<br></p>
 * 
 * <p>About 'mqmcEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqmcDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqmcOnly' field, <br>
 * </p>
 * 
 * <p>About 'mqcitMulticast' field, <br>
 *  * CommInfo Type<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqdlv extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to Topic Attributes
	 * ****************************************************************
	 * * Persistent/Non-persistent Message Delivery
	 */
	private final Elementary mqdlvAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqdlvAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdlvAllDur = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqdlvAllAvail = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * Master administration
	 */
	private final Elementary mqmasterNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmasterYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Publish scope
	 */
	private final Elementary mqscopeAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqscopeAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqscopeQmgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Durable subscriptions
	 */
	private final Elementary mqsubDurableAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsubDurableAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsubDurableInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Wildcards
	 */
	private final Elementary mqtaBlock = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqtaPassthru = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Subscriptions Allowed
	 */
	private final Elementary mqtaSubAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtaSubInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqtaSubAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Proxy Sub Propagation
	 */
	private final Elementary mqtaProxySubForce = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqtaProxySubFirstuse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Publications Allowed
	 */
	private final Elementary mqtaPubAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtaPubInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqtaPubAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Topic Type
	 */
	private final Elementary mqtoptLocal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtoptCluster = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqtoptAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Multicast
	 */
	private final Elementary mqmcAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmcEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmcDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqmcOnly = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * CommInfo Type
	 */
	private final Elementary mqcitMulticast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * Instantiate a new CmqvMqdlv with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqdlv(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqdlv bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqdlv(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqdlvAsParent.
	 * @return the mqdlvAsParent attribute reference
	 */
	public ElementaryRangeReference getMqdlvAsParentReference() {
		return mqdlvAsParent.getReference();
	}

	/**
	 * Getter for mqdlvAsParent attribute.
	 * @return mqdlvAsParent attribute
	 */
	public int getMqdlvAsParent() {
		return mqdlvAsParent.getValue();
	}

	/**
	 * Setter for mqdlvAsParent attribute.
	 * @param mqdlvAsParent the new value of mqdlvAsParent
	 */
	public void setMqdlvAsParent(int mqdlvAsParent) {
		this.mqdlvAsParent.setValue(mqdlvAsParent);
	}
	/**
	 * Gets the reference for attribute mqdlvAll.
	 * @return the mqdlvAll attribute reference
	 */
	public ElementaryRangeReference getMqdlvAllReference() {
		return mqdlvAll.getReference();
	}

	/**
	 * Getter for mqdlvAll attribute.
	 * @return mqdlvAll attribute
	 */
	public int getMqdlvAll() {
		return mqdlvAll.getValue();
	}

	/**
	 * Setter for mqdlvAll attribute.
	 * @param mqdlvAll the new value of mqdlvAll
	 */
	public void setMqdlvAll(int mqdlvAll) {
		this.mqdlvAll.setValue(mqdlvAll);
	}
	/**
	 * Gets the reference for attribute mqdlvAllDur.
	 * @return the mqdlvAllDur attribute reference
	 */
	public ElementaryRangeReference getMqdlvAllDurReference() {
		return mqdlvAllDur.getReference();
	}

	/**
	 * Getter for mqdlvAllDur attribute.
	 * @return mqdlvAllDur attribute
	 */
	public int getMqdlvAllDur() {
		return mqdlvAllDur.getValue();
	}

	/**
	 * Setter for mqdlvAllDur attribute.
	 * @param mqdlvAllDur the new value of mqdlvAllDur
	 */
	public void setMqdlvAllDur(int mqdlvAllDur) {
		this.mqdlvAllDur.setValue(mqdlvAllDur);
	}
	/**
	 * Gets the reference for attribute mqdlvAllAvail.
	 * @return the mqdlvAllAvail attribute reference
	 */
	public ElementaryRangeReference getMqdlvAllAvailReference() {
		return mqdlvAllAvail.getReference();
	}

	/**
	 * Getter for mqdlvAllAvail attribute.
	 * @return mqdlvAllAvail attribute
	 */
	public int getMqdlvAllAvail() {
		return mqdlvAllAvail.getValue();
	}

	/**
	 * Setter for mqdlvAllAvail attribute.
	 * @param mqdlvAllAvail the new value of mqdlvAllAvail
	 */
	public void setMqdlvAllAvail(int mqdlvAllAvail) {
		this.mqdlvAllAvail.setValue(mqdlvAllAvail);
	}
	/**
	 * Gets the reference for attribute mqmasterNo.
	 * @return the mqmasterNo attribute reference
	 */
	public ElementaryRangeReference getMqmasterNoReference() {
		return mqmasterNo.getReference();
	}

	/**
	 * Getter for mqmasterNo attribute.
	 * @return mqmasterNo attribute
	 */
	public int getMqmasterNo() {
		return mqmasterNo.getValue();
	}

	/**
	 * Setter for mqmasterNo attribute.
	 * @param mqmasterNo the new value of mqmasterNo
	 */
	public void setMqmasterNo(int mqmasterNo) {
		this.mqmasterNo.setValue(mqmasterNo);
	}
	/**
	 * Gets the reference for attribute mqmasterYes.
	 * @return the mqmasterYes attribute reference
	 */
	public ElementaryRangeReference getMqmasterYesReference() {
		return mqmasterYes.getReference();
	}

	/**
	 * Getter for mqmasterYes attribute.
	 * @return mqmasterYes attribute
	 */
	public int getMqmasterYes() {
		return mqmasterYes.getValue();
	}

	/**
	 * Setter for mqmasterYes attribute.
	 * @param mqmasterYes the new value of mqmasterYes
	 */
	public void setMqmasterYes(int mqmasterYes) {
		this.mqmasterYes.setValue(mqmasterYes);
	}
	/**
	 * Gets the reference for attribute mqscopeAll.
	 * @return the mqscopeAll attribute reference
	 */
	public ElementaryRangeReference getMqscopeAllReference() {
		return mqscopeAll.getReference();
	}

	/**
	 * Getter for mqscopeAll attribute.
	 * @return mqscopeAll attribute
	 */
	public int getMqscopeAll() {
		return mqscopeAll.getValue();
	}

	/**
	 * Setter for mqscopeAll attribute.
	 * @param mqscopeAll the new value of mqscopeAll
	 */
	public void setMqscopeAll(int mqscopeAll) {
		this.mqscopeAll.setValue(mqscopeAll);
	}
	/**
	 * Gets the reference for attribute mqscopeAsParent.
	 * @return the mqscopeAsParent attribute reference
	 */
	public ElementaryRangeReference getMqscopeAsParentReference() {
		return mqscopeAsParent.getReference();
	}

	/**
	 * Getter for mqscopeAsParent attribute.
	 * @return mqscopeAsParent attribute
	 */
	public int getMqscopeAsParent() {
		return mqscopeAsParent.getValue();
	}

	/**
	 * Setter for mqscopeAsParent attribute.
	 * @param mqscopeAsParent the new value of mqscopeAsParent
	 */
	public void setMqscopeAsParent(int mqscopeAsParent) {
		this.mqscopeAsParent.setValue(mqscopeAsParent);
	}
	/**
	 * Gets the reference for attribute mqscopeQmgr.
	 * @return the mqscopeQmgr attribute reference
	 */
	public ElementaryRangeReference getMqscopeQmgrReference() {
		return mqscopeQmgr.getReference();
	}

	/**
	 * Getter for mqscopeQmgr attribute.
	 * @return mqscopeQmgr attribute
	 */
	public int getMqscopeQmgr() {
		return mqscopeQmgr.getValue();
	}

	/**
	 * Setter for mqscopeQmgr attribute.
	 * @param mqscopeQmgr the new value of mqscopeQmgr
	 */
	public void setMqscopeQmgr(int mqscopeQmgr) {
		this.mqscopeQmgr.setValue(mqscopeQmgr);
	}
	/**
	 * Gets the reference for attribute mqsubDurableAsParent.
	 * @return the mqsubDurableAsParent attribute reference
	 */
	public ElementaryRangeReference getMqsubDurableAsParentReference() {
		return mqsubDurableAsParent.getReference();
	}

	/**
	 * Getter for mqsubDurableAsParent attribute.
	 * @return mqsubDurableAsParent attribute
	 */
	public int getMqsubDurableAsParent() {
		return mqsubDurableAsParent.getValue();
	}

	/**
	 * Setter for mqsubDurableAsParent attribute.
	 * @param mqsubDurableAsParent the new value of mqsubDurableAsParent
	 */
	public void setMqsubDurableAsParent(int mqsubDurableAsParent) {
		this.mqsubDurableAsParent.setValue(mqsubDurableAsParent);
	}
	/**
	 * Gets the reference for attribute mqsubDurableAllowed.
	 * @return the mqsubDurableAllowed attribute reference
	 */
	public ElementaryRangeReference getMqsubDurableAllowedReference() {
		return mqsubDurableAllowed.getReference();
	}

	/**
	 * Getter for mqsubDurableAllowed attribute.
	 * @return mqsubDurableAllowed attribute
	 */
	public int getMqsubDurableAllowed() {
		return mqsubDurableAllowed.getValue();
	}

	/**
	 * Setter for mqsubDurableAllowed attribute.
	 * @param mqsubDurableAllowed the new value of mqsubDurableAllowed
	 */
	public void setMqsubDurableAllowed(int mqsubDurableAllowed) {
		this.mqsubDurableAllowed.setValue(mqsubDurableAllowed);
	}
	/**
	 * Gets the reference for attribute mqsubDurableInhibited.
	 * @return the mqsubDurableInhibited attribute reference
	 */
	public ElementaryRangeReference getMqsubDurableInhibitedReference() {
		return mqsubDurableInhibited.getReference();
	}

	/**
	 * Getter for mqsubDurableInhibited attribute.
	 * @return mqsubDurableInhibited attribute
	 */
	public int getMqsubDurableInhibited() {
		return mqsubDurableInhibited.getValue();
	}

	/**
	 * Setter for mqsubDurableInhibited attribute.
	 * @param mqsubDurableInhibited the new value of mqsubDurableInhibited
	 */
	public void setMqsubDurableInhibited(int mqsubDurableInhibited) {
		this.mqsubDurableInhibited.setValue(mqsubDurableInhibited);
	}
	/**
	 * Gets the reference for attribute mqtaBlock.
	 * @return the mqtaBlock attribute reference
	 */
	public ElementaryRangeReference getMqtaBlockReference() {
		return mqtaBlock.getReference();
	}

	/**
	 * Getter for mqtaBlock attribute.
	 * @return mqtaBlock attribute
	 */
	public int getMqtaBlock() {
		return mqtaBlock.getValue();
	}

	/**
	 * Setter for mqtaBlock attribute.
	 * @param mqtaBlock the new value of mqtaBlock
	 */
	public void setMqtaBlock(int mqtaBlock) {
		this.mqtaBlock.setValue(mqtaBlock);
	}
	/**
	 * Gets the reference for attribute mqtaPassthru.
	 * @return the mqtaPassthru attribute reference
	 */
	public ElementaryRangeReference getMqtaPassthruReference() {
		return mqtaPassthru.getReference();
	}

	/**
	 * Getter for mqtaPassthru attribute.
	 * @return mqtaPassthru attribute
	 */
	public int getMqtaPassthru() {
		return mqtaPassthru.getValue();
	}

	/**
	 * Setter for mqtaPassthru attribute.
	 * @param mqtaPassthru the new value of mqtaPassthru
	 */
	public void setMqtaPassthru(int mqtaPassthru) {
		this.mqtaPassthru.setValue(mqtaPassthru);
	}
	/**
	 * Gets the reference for attribute mqtaSubAsParent.
	 * @return the mqtaSubAsParent attribute reference
	 */
	public ElementaryRangeReference getMqtaSubAsParentReference() {
		return mqtaSubAsParent.getReference();
	}

	/**
	 * Getter for mqtaSubAsParent attribute.
	 * @return mqtaSubAsParent attribute
	 */
	public int getMqtaSubAsParent() {
		return mqtaSubAsParent.getValue();
	}

	/**
	 * Setter for mqtaSubAsParent attribute.
	 * @param mqtaSubAsParent the new value of mqtaSubAsParent
	 */
	public void setMqtaSubAsParent(int mqtaSubAsParent) {
		this.mqtaSubAsParent.setValue(mqtaSubAsParent);
	}
	/**
	 * Gets the reference for attribute mqtaSubInhibited.
	 * @return the mqtaSubInhibited attribute reference
	 */
	public ElementaryRangeReference getMqtaSubInhibitedReference() {
		return mqtaSubInhibited.getReference();
	}

	/**
	 * Getter for mqtaSubInhibited attribute.
	 * @return mqtaSubInhibited attribute
	 */
	public int getMqtaSubInhibited() {
		return mqtaSubInhibited.getValue();
	}

	/**
	 * Setter for mqtaSubInhibited attribute.
	 * @param mqtaSubInhibited the new value of mqtaSubInhibited
	 */
	public void setMqtaSubInhibited(int mqtaSubInhibited) {
		this.mqtaSubInhibited.setValue(mqtaSubInhibited);
	}
	/**
	 * Gets the reference for attribute mqtaSubAllowed.
	 * @return the mqtaSubAllowed attribute reference
	 */
	public ElementaryRangeReference getMqtaSubAllowedReference() {
		return mqtaSubAllowed.getReference();
	}

	/**
	 * Getter for mqtaSubAllowed attribute.
	 * @return mqtaSubAllowed attribute
	 */
	public int getMqtaSubAllowed() {
		return mqtaSubAllowed.getValue();
	}

	/**
	 * Setter for mqtaSubAllowed attribute.
	 * @param mqtaSubAllowed the new value of mqtaSubAllowed
	 */
	public void setMqtaSubAllowed(int mqtaSubAllowed) {
		this.mqtaSubAllowed.setValue(mqtaSubAllowed);
	}
	/**
	 * Gets the reference for attribute mqtaProxySubForce.
	 * @return the mqtaProxySubForce attribute reference
	 */
	public ElementaryRangeReference getMqtaProxySubForceReference() {
		return mqtaProxySubForce.getReference();
	}

	/**
	 * Getter for mqtaProxySubForce attribute.
	 * @return mqtaProxySubForce attribute
	 */
	public int getMqtaProxySubForce() {
		return mqtaProxySubForce.getValue();
	}

	/**
	 * Setter for mqtaProxySubForce attribute.
	 * @param mqtaProxySubForce the new value of mqtaProxySubForce
	 */
	public void setMqtaProxySubForce(int mqtaProxySubForce) {
		this.mqtaProxySubForce.setValue(mqtaProxySubForce);
	}
	/**
	 * Gets the reference for attribute mqtaProxySubFirstuse.
	 * @return the mqtaProxySubFirstuse attribute reference
	 */
	public ElementaryRangeReference getMqtaProxySubFirstuseReference() {
		return mqtaProxySubFirstuse.getReference();
	}

	/**
	 * Getter for mqtaProxySubFirstuse attribute.
	 * @return mqtaProxySubFirstuse attribute
	 */
	public int getMqtaProxySubFirstuse() {
		return mqtaProxySubFirstuse.getValue();
	}

	/**
	 * Setter for mqtaProxySubFirstuse attribute.
	 * @param mqtaProxySubFirstuse the new value of mqtaProxySubFirstuse
	 */
	public void setMqtaProxySubFirstuse(int mqtaProxySubFirstuse) {
		this.mqtaProxySubFirstuse.setValue(mqtaProxySubFirstuse);
	}
	/**
	 * Gets the reference for attribute mqtaPubAsParent.
	 * @return the mqtaPubAsParent attribute reference
	 */
	public ElementaryRangeReference getMqtaPubAsParentReference() {
		return mqtaPubAsParent.getReference();
	}

	/**
	 * Getter for mqtaPubAsParent attribute.
	 * @return mqtaPubAsParent attribute
	 */
	public int getMqtaPubAsParent() {
		return mqtaPubAsParent.getValue();
	}

	/**
	 * Setter for mqtaPubAsParent attribute.
	 * @param mqtaPubAsParent the new value of mqtaPubAsParent
	 */
	public void setMqtaPubAsParent(int mqtaPubAsParent) {
		this.mqtaPubAsParent.setValue(mqtaPubAsParent);
	}
	/**
	 * Gets the reference for attribute mqtaPubInhibited.
	 * @return the mqtaPubInhibited attribute reference
	 */
	public ElementaryRangeReference getMqtaPubInhibitedReference() {
		return mqtaPubInhibited.getReference();
	}

	/**
	 * Getter for mqtaPubInhibited attribute.
	 * @return mqtaPubInhibited attribute
	 */
	public int getMqtaPubInhibited() {
		return mqtaPubInhibited.getValue();
	}

	/**
	 * Setter for mqtaPubInhibited attribute.
	 * @param mqtaPubInhibited the new value of mqtaPubInhibited
	 */
	public void setMqtaPubInhibited(int mqtaPubInhibited) {
		this.mqtaPubInhibited.setValue(mqtaPubInhibited);
	}
	/**
	 * Gets the reference for attribute mqtaPubAllowed.
	 * @return the mqtaPubAllowed attribute reference
	 */
	public ElementaryRangeReference getMqtaPubAllowedReference() {
		return mqtaPubAllowed.getReference();
	}

	/**
	 * Getter for mqtaPubAllowed attribute.
	 * @return mqtaPubAllowed attribute
	 */
	public int getMqtaPubAllowed() {
		return mqtaPubAllowed.getValue();
	}

	/**
	 * Setter for mqtaPubAllowed attribute.
	 * @param mqtaPubAllowed the new value of mqtaPubAllowed
	 */
	public void setMqtaPubAllowed(int mqtaPubAllowed) {
		this.mqtaPubAllowed.setValue(mqtaPubAllowed);
	}
	/**
	 * Gets the reference for attribute mqtoptLocal.
	 * @return the mqtoptLocal attribute reference
	 */
	public ElementaryRangeReference getMqtoptLocalReference() {
		return mqtoptLocal.getReference();
	}

	/**
	 * Getter for mqtoptLocal attribute.
	 * @return mqtoptLocal attribute
	 */
	public int getMqtoptLocal() {
		return mqtoptLocal.getValue();
	}

	/**
	 * Setter for mqtoptLocal attribute.
	 * @param mqtoptLocal the new value of mqtoptLocal
	 */
	public void setMqtoptLocal(int mqtoptLocal) {
		this.mqtoptLocal.setValue(mqtoptLocal);
	}
	/**
	 * Gets the reference for attribute mqtoptCluster.
	 * @return the mqtoptCluster attribute reference
	 */
	public ElementaryRangeReference getMqtoptClusterReference() {
		return mqtoptCluster.getReference();
	}

	/**
	 * Getter for mqtoptCluster attribute.
	 * @return mqtoptCluster attribute
	 */
	public int getMqtoptCluster() {
		return mqtoptCluster.getValue();
	}

	/**
	 * Setter for mqtoptCluster attribute.
	 * @param mqtoptCluster the new value of mqtoptCluster
	 */
	public void setMqtoptCluster(int mqtoptCluster) {
		this.mqtoptCluster.setValue(mqtoptCluster);
	}
	/**
	 * Gets the reference for attribute mqtoptAll.
	 * @return the mqtoptAll attribute reference
	 */
	public ElementaryRangeReference getMqtoptAllReference() {
		return mqtoptAll.getReference();
	}

	/**
	 * Getter for mqtoptAll attribute.
	 * @return mqtoptAll attribute
	 */
	public int getMqtoptAll() {
		return mqtoptAll.getValue();
	}

	/**
	 * Setter for mqtoptAll attribute.
	 * @param mqtoptAll the new value of mqtoptAll
	 */
	public void setMqtoptAll(int mqtoptAll) {
		this.mqtoptAll.setValue(mqtoptAll);
	}
	/**
	 * Gets the reference for attribute mqmcAsParent.
	 * @return the mqmcAsParent attribute reference
	 */
	public ElementaryRangeReference getMqmcAsParentReference() {
		return mqmcAsParent.getReference();
	}

	/**
	 * Getter for mqmcAsParent attribute.
	 * @return mqmcAsParent attribute
	 */
	public int getMqmcAsParent() {
		return mqmcAsParent.getValue();
	}

	/**
	 * Setter for mqmcAsParent attribute.
	 * @param mqmcAsParent the new value of mqmcAsParent
	 */
	public void setMqmcAsParent(int mqmcAsParent) {
		this.mqmcAsParent.setValue(mqmcAsParent);
	}
	/**
	 * Gets the reference for attribute mqmcEnabled.
	 * @return the mqmcEnabled attribute reference
	 */
	public ElementaryRangeReference getMqmcEnabledReference() {
		return mqmcEnabled.getReference();
	}

	/**
	 * Getter for mqmcEnabled attribute.
	 * @return mqmcEnabled attribute
	 */
	public int getMqmcEnabled() {
		return mqmcEnabled.getValue();
	}

	/**
	 * Setter for mqmcEnabled attribute.
	 * @param mqmcEnabled the new value of mqmcEnabled
	 */
	public void setMqmcEnabled(int mqmcEnabled) {
		this.mqmcEnabled.setValue(mqmcEnabled);
	}
	/**
	 * Gets the reference for attribute mqmcDisabled.
	 * @return the mqmcDisabled attribute reference
	 */
	public ElementaryRangeReference getMqmcDisabledReference() {
		return mqmcDisabled.getReference();
	}

	/**
	 * Getter for mqmcDisabled attribute.
	 * @return mqmcDisabled attribute
	 */
	public int getMqmcDisabled() {
		return mqmcDisabled.getValue();
	}

	/**
	 * Setter for mqmcDisabled attribute.
	 * @param mqmcDisabled the new value of mqmcDisabled
	 */
	public void setMqmcDisabled(int mqmcDisabled) {
		this.mqmcDisabled.setValue(mqmcDisabled);
	}
	/**
	 * Gets the reference for attribute mqmcOnly.
	 * @return the mqmcOnly attribute reference
	 */
	public ElementaryRangeReference getMqmcOnlyReference() {
		return mqmcOnly.getReference();
	}

	/**
	 * Getter for mqmcOnly attribute.
	 * @return mqmcOnly attribute
	 */
	public int getMqmcOnly() {
		return mqmcOnly.getValue();
	}

	/**
	 * Setter for mqmcOnly attribute.
	 * @param mqmcOnly the new value of mqmcOnly
	 */
	public void setMqmcOnly(int mqmcOnly) {
		this.mqmcOnly.setValue(mqmcOnly);
	}
	/**
	 * Gets the reference for attribute mqcitMulticast.
	 * @return the mqcitMulticast attribute reference
	 */
	public ElementaryRangeReference getMqcitMulticastReference() {
		return mqcitMulticast.getReference();
	}

	/**
	 * Getter for mqcitMulticast attribute.
	 * @return mqcitMulticast attribute
	 */
	public int getMqcitMulticast() {
		return mqcitMulticast.getValue();
	}

	/**
	 * Setter for mqcitMulticast attribute.
	 * @param mqcitMulticast the new value of mqcitMulticast
	 */
	public void setMqcitMulticast(int mqcitMulticast) {
		this.mqcitMulticast.setValue(mqcitMulticast);
	}
}
