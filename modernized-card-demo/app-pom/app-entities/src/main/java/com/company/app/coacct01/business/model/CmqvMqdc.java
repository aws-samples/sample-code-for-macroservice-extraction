package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqdc.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqdcManaged' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to Subscription Attributes<br>
 *  ****************************************************************<br>
 *  * Destination Class<br></p>
 * 
 * <p>About 'mqdcProvided' field, <br>
 * </p>
 * 
 * <p>About 'mqpspropNone' field, <br>
 *  * Pub/Sub Message Properties<br></p>
 * 
 * <p>About 'mqpspropCompat' field, <br>
 * </p>
 * 
 * <p>About 'mqpspropRfh2' field, <br>
 * </p>
 * 
 * <p>About 'mqpspropMsgprop' field, <br>
 * </p>
 * 
 * <p>About 'mqruPublishOnRequest' field, <br>
 *  * Request Only<br></p>
 * 
 * <p>About 'mqruPublishAll' field, <br>
 * </p>
 * 
 * <p>About 'mqsubDurableAll' field, <br>
 *  * Durable Subscriptions<br></p>
 * 
 * <p>About 'mqsubDurableYes' field, <br>
 * </p>
 * 
 * <p>About 'mqsubDurableNo' field, <br>
 * </p>
 * 
 * <p>About 'mqtscopeQmgr' field, <br>
 *  * Subscription Scope<br></p>
 * 
 * <p>About 'mqtscopeAll' field, <br>
 * </p>
 * 
 * <p>About 'mqvuFixedUser' field, <br>
 *  * Variable User ID<br></p>
 * 
 * <p>About 'mqvuAnyUser' field, <br>
 * </p>
 * 
 * <p>About 'mqwsDefault' field, <br>
 *  * Wildcard Schema<br></p>
 * 
 * <p>About 'mqwsChar' field, <br>
 * </p>
 * 
 * <p>About 'mqwsTopic' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqdc extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to Subscription Attributes
	 * ****************************************************************
	 * * Destination Class
	 */
	private final Elementary mqdcManaged = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdcProvided = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Pub/Sub Message Properties
	 */
	private final Elementary mqpspropNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqpspropCompat = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqpspropRfh2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqpspropMsgprop = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * Request Only
	 */
	private final Elementary mqruPublishOnRequest = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqruPublishAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Durable Subscriptions
	 */
	private final Elementary mqsubDurableAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqsubDurableYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsubDurableNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Subscription Scope
	 */
	private final Elementary mqtscopeQmgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqtscopeAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Variable User ID
	 */
	private final Elementary mqvuFixedUser = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqvuAnyUser = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Wildcard Schema
	 */
	private final Elementary mqwsDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqwsChar = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqwsTopic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * Instantiate a new CmqvMqdc with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqdc(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqdc bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqdc(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqdcManaged.
	 * @return the mqdcManaged attribute reference
	 */
	public ElementaryRangeReference getMqdcManagedReference() {
		return mqdcManaged.getReference();
	}

	/**
	 * Getter for mqdcManaged attribute.
	 * @return mqdcManaged attribute
	 */
	public int getMqdcManaged() {
		return mqdcManaged.getValue();
	}

	/**
	 * Setter for mqdcManaged attribute.
	 * @param mqdcManaged the new value of mqdcManaged
	 */
	public void setMqdcManaged(int mqdcManaged) {
		this.mqdcManaged.setValue(mqdcManaged);
	}
	/**
	 * Gets the reference for attribute mqdcProvided.
	 * @return the mqdcProvided attribute reference
	 */
	public ElementaryRangeReference getMqdcProvidedReference() {
		return mqdcProvided.getReference();
	}

	/**
	 * Getter for mqdcProvided attribute.
	 * @return mqdcProvided attribute
	 */
	public int getMqdcProvided() {
		return mqdcProvided.getValue();
	}

	/**
	 * Setter for mqdcProvided attribute.
	 * @param mqdcProvided the new value of mqdcProvided
	 */
	public void setMqdcProvided(int mqdcProvided) {
		this.mqdcProvided.setValue(mqdcProvided);
	}
	/**
	 * Gets the reference for attribute mqpspropNone.
	 * @return the mqpspropNone attribute reference
	 */
	public ElementaryRangeReference getMqpspropNoneReference() {
		return mqpspropNone.getReference();
	}

	/**
	 * Getter for mqpspropNone attribute.
	 * @return mqpspropNone attribute
	 */
	public int getMqpspropNone() {
		return mqpspropNone.getValue();
	}

	/**
	 * Setter for mqpspropNone attribute.
	 * @param mqpspropNone the new value of mqpspropNone
	 */
	public void setMqpspropNone(int mqpspropNone) {
		this.mqpspropNone.setValue(mqpspropNone);
	}
	/**
	 * Gets the reference for attribute mqpspropCompat.
	 * @return the mqpspropCompat attribute reference
	 */
	public ElementaryRangeReference getMqpspropCompatReference() {
		return mqpspropCompat.getReference();
	}

	/**
	 * Getter for mqpspropCompat attribute.
	 * @return mqpspropCompat attribute
	 */
	public int getMqpspropCompat() {
		return mqpspropCompat.getValue();
	}

	/**
	 * Setter for mqpspropCompat attribute.
	 * @param mqpspropCompat the new value of mqpspropCompat
	 */
	public void setMqpspropCompat(int mqpspropCompat) {
		this.mqpspropCompat.setValue(mqpspropCompat);
	}
	/**
	 * Gets the reference for attribute mqpspropRfh2.
	 * @return the mqpspropRfh2 attribute reference
	 */
	public ElementaryRangeReference getMqpspropRfh2Reference() {
		return mqpspropRfh2.getReference();
	}

	/**
	 * Getter for mqpspropRfh2 attribute.
	 * @return mqpspropRfh2 attribute
	 */
	public int getMqpspropRfh2() {
		return mqpspropRfh2.getValue();
	}

	/**
	 * Setter for mqpspropRfh2 attribute.
	 * @param mqpspropRfh2 the new value of mqpspropRfh2
	 */
	public void setMqpspropRfh2(int mqpspropRfh2) {
		this.mqpspropRfh2.setValue(mqpspropRfh2);
	}
	/**
	 * Gets the reference for attribute mqpspropMsgprop.
	 * @return the mqpspropMsgprop attribute reference
	 */
	public ElementaryRangeReference getMqpspropMsgpropReference() {
		return mqpspropMsgprop.getReference();
	}

	/**
	 * Getter for mqpspropMsgprop attribute.
	 * @return mqpspropMsgprop attribute
	 */
	public int getMqpspropMsgprop() {
		return mqpspropMsgprop.getValue();
	}

	/**
	 * Setter for mqpspropMsgprop attribute.
	 * @param mqpspropMsgprop the new value of mqpspropMsgprop
	 */
	public void setMqpspropMsgprop(int mqpspropMsgprop) {
		this.mqpspropMsgprop.setValue(mqpspropMsgprop);
	}
	/**
	 * Gets the reference for attribute mqruPublishOnRequest.
	 * @return the mqruPublishOnRequest attribute reference
	 */
	public ElementaryRangeReference getMqruPublishOnRequestReference() {
		return mqruPublishOnRequest.getReference();
	}

	/**
	 * Getter for mqruPublishOnRequest attribute.
	 * @return mqruPublishOnRequest attribute
	 */
	public int getMqruPublishOnRequest() {
		return mqruPublishOnRequest.getValue();
	}

	/**
	 * Setter for mqruPublishOnRequest attribute.
	 * @param mqruPublishOnRequest the new value of mqruPublishOnRequest
	 */
	public void setMqruPublishOnRequest(int mqruPublishOnRequest) {
		this.mqruPublishOnRequest.setValue(mqruPublishOnRequest);
	}
	/**
	 * Gets the reference for attribute mqruPublishAll.
	 * @return the mqruPublishAll attribute reference
	 */
	public ElementaryRangeReference getMqruPublishAllReference() {
		return mqruPublishAll.getReference();
	}

	/**
	 * Getter for mqruPublishAll attribute.
	 * @return mqruPublishAll attribute
	 */
	public int getMqruPublishAll() {
		return mqruPublishAll.getValue();
	}

	/**
	 * Setter for mqruPublishAll attribute.
	 * @param mqruPublishAll the new value of mqruPublishAll
	 */
	public void setMqruPublishAll(int mqruPublishAll) {
		this.mqruPublishAll.setValue(mqruPublishAll);
	}
	/**
	 * Gets the reference for attribute mqsubDurableAll.
	 * @return the mqsubDurableAll attribute reference
	 */
	public ElementaryRangeReference getMqsubDurableAllReference() {
		return mqsubDurableAll.getReference();
	}

	/**
	 * Getter for mqsubDurableAll attribute.
	 * @return mqsubDurableAll attribute
	 */
	public int getMqsubDurableAll() {
		return mqsubDurableAll.getValue();
	}

	/**
	 * Setter for mqsubDurableAll attribute.
	 * @param mqsubDurableAll the new value of mqsubDurableAll
	 */
	public void setMqsubDurableAll(int mqsubDurableAll) {
		this.mqsubDurableAll.setValue(mqsubDurableAll);
	}
	/**
	 * Gets the reference for attribute mqsubDurableYes.
	 * @return the mqsubDurableYes attribute reference
	 */
	public ElementaryRangeReference getMqsubDurableYesReference() {
		return mqsubDurableYes.getReference();
	}

	/**
	 * Getter for mqsubDurableYes attribute.
	 * @return mqsubDurableYes attribute
	 */
	public int getMqsubDurableYes() {
		return mqsubDurableYes.getValue();
	}

	/**
	 * Setter for mqsubDurableYes attribute.
	 * @param mqsubDurableYes the new value of mqsubDurableYes
	 */
	public void setMqsubDurableYes(int mqsubDurableYes) {
		this.mqsubDurableYes.setValue(mqsubDurableYes);
	}
	/**
	 * Gets the reference for attribute mqsubDurableNo.
	 * @return the mqsubDurableNo attribute reference
	 */
	public ElementaryRangeReference getMqsubDurableNoReference() {
		return mqsubDurableNo.getReference();
	}

	/**
	 * Getter for mqsubDurableNo attribute.
	 * @return mqsubDurableNo attribute
	 */
	public int getMqsubDurableNo() {
		return mqsubDurableNo.getValue();
	}

	/**
	 * Setter for mqsubDurableNo attribute.
	 * @param mqsubDurableNo the new value of mqsubDurableNo
	 */
	public void setMqsubDurableNo(int mqsubDurableNo) {
		this.mqsubDurableNo.setValue(mqsubDurableNo);
	}
	/**
	 * Gets the reference for attribute mqtscopeQmgr.
	 * @return the mqtscopeQmgr attribute reference
	 */
	public ElementaryRangeReference getMqtscopeQmgrReference() {
		return mqtscopeQmgr.getReference();
	}

	/**
	 * Getter for mqtscopeQmgr attribute.
	 * @return mqtscopeQmgr attribute
	 */
	public int getMqtscopeQmgr() {
		return mqtscopeQmgr.getValue();
	}

	/**
	 * Setter for mqtscopeQmgr attribute.
	 * @param mqtscopeQmgr the new value of mqtscopeQmgr
	 */
	public void setMqtscopeQmgr(int mqtscopeQmgr) {
		this.mqtscopeQmgr.setValue(mqtscopeQmgr);
	}
	/**
	 * Gets the reference for attribute mqtscopeAll.
	 * @return the mqtscopeAll attribute reference
	 */
	public ElementaryRangeReference getMqtscopeAllReference() {
		return mqtscopeAll.getReference();
	}

	/**
	 * Getter for mqtscopeAll attribute.
	 * @return mqtscopeAll attribute
	 */
	public int getMqtscopeAll() {
		return mqtscopeAll.getValue();
	}

	/**
	 * Setter for mqtscopeAll attribute.
	 * @param mqtscopeAll the new value of mqtscopeAll
	 */
	public void setMqtscopeAll(int mqtscopeAll) {
		this.mqtscopeAll.setValue(mqtscopeAll);
	}
	/**
	 * Gets the reference for attribute mqvuFixedUser.
	 * @return the mqvuFixedUser attribute reference
	 */
	public ElementaryRangeReference getMqvuFixedUserReference() {
		return mqvuFixedUser.getReference();
	}

	/**
	 * Getter for mqvuFixedUser attribute.
	 * @return mqvuFixedUser attribute
	 */
	public int getMqvuFixedUser() {
		return mqvuFixedUser.getValue();
	}

	/**
	 * Setter for mqvuFixedUser attribute.
	 * @param mqvuFixedUser the new value of mqvuFixedUser
	 */
	public void setMqvuFixedUser(int mqvuFixedUser) {
		this.mqvuFixedUser.setValue(mqvuFixedUser);
	}
	/**
	 * Gets the reference for attribute mqvuAnyUser.
	 * @return the mqvuAnyUser attribute reference
	 */
	public ElementaryRangeReference getMqvuAnyUserReference() {
		return mqvuAnyUser.getReference();
	}

	/**
	 * Getter for mqvuAnyUser attribute.
	 * @return mqvuAnyUser attribute
	 */
	public int getMqvuAnyUser() {
		return mqvuAnyUser.getValue();
	}

	/**
	 * Setter for mqvuAnyUser attribute.
	 * @param mqvuAnyUser the new value of mqvuAnyUser
	 */
	public void setMqvuAnyUser(int mqvuAnyUser) {
		this.mqvuAnyUser.setValue(mqvuAnyUser);
	}
	/**
	 * Gets the reference for attribute mqwsDefault.
	 * @return the mqwsDefault attribute reference
	 */
	public ElementaryRangeReference getMqwsDefaultReference() {
		return mqwsDefault.getReference();
	}

	/**
	 * Getter for mqwsDefault attribute.
	 * @return mqwsDefault attribute
	 */
	public int getMqwsDefault() {
		return mqwsDefault.getValue();
	}

	/**
	 * Setter for mqwsDefault attribute.
	 * @param mqwsDefault the new value of mqwsDefault
	 */
	public void setMqwsDefault(int mqwsDefault) {
		this.mqwsDefault.setValue(mqwsDefault);
	}
	/**
	 * Gets the reference for attribute mqwsChar.
	 * @return the mqwsChar attribute reference
	 */
	public ElementaryRangeReference getMqwsCharReference() {
		return mqwsChar.getReference();
	}

	/**
	 * Getter for mqwsChar attribute.
	 * @return mqwsChar attribute
	 */
	public int getMqwsChar() {
		return mqwsChar.getValue();
	}

	/**
	 * Setter for mqwsChar attribute.
	 * @param mqwsChar the new value of mqwsChar
	 */
	public void setMqwsChar(int mqwsChar) {
		this.mqwsChar.setValue(mqwsChar);
	}
	/**
	 * Gets the reference for attribute mqwsTopic.
	 * @return the mqwsTopic attribute reference
	 */
	public ElementaryRangeReference getMqwsTopicReference() {
		return mqwsTopic.getReference();
	}

	/**
	 * Getter for mqwsTopic attribute.
	 * @return mqwsTopic attribute
	 */
	public int getMqwsTopic() {
		return mqwsTopic.getValue();
	}

	/**
	 * Setter for mqwsTopic attribute.
	 * @param mqwsTopic the new value of mqwsTopic
	 */
	public void setMqwsTopic(int mqwsTopic) {
		this.mqwsTopic.setValue(mqwsTopic);
	}
}
