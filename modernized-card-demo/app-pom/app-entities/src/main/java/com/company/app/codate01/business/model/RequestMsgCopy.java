package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity RequestMsgCopy.
 * 
 * <p>About 'wsFunc' field, <br>
 * </p>
 * 
 * <p>About 'wsKey' field, <br>
 * </p>
 * 
 * <p>About 'wsFiller' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class RequestMsgCopy extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsFunc = new Elementary(root,new AlphanumericType(4)," ");
	private final Elementary wsKey = new Elementary(root,new ZonedType(11, 0, false),new BigDecimal("0"));
	private final Elementary wsFiller = new Elementary(root,new AlphanumericType(985)," ");
	
	/**
	 * Instantiate a new RequestMsgCopy with a default record.
	 * @param configuration the configuration
	 */
	public RequestMsgCopy(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new RequestMsgCopy bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public RequestMsgCopy(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsFunc.
	 * @return the wsFunc attribute reference
	 */
	public ElementaryRangeReference getWsFuncReference() {
		return wsFunc.getReference();
	}

	/**
	 * Getter for wsFunc attribute.
	 * @return wsFunc attribute
	 */
	public String getWsFunc() {
		return wsFunc.getValue();
	}

	/**
	 * Setter for wsFunc attribute.
	 * @param wsFunc the new value of wsFunc
	 */
	public void setWsFunc(String wsFunc) {
		this.wsFunc.setValue(wsFunc);
	}
	/**
	 * Gets the reference for attribute wsKey.
	 * @return the wsKey attribute reference
	 */
	public ElementaryRangeReference getWsKeyReference() {
		return wsKey.getReference();
	}

	/**
	 * Getter for wsKey attribute.
	 * @return wsKey attribute
	 */
	public long getWsKey() {
		return wsKey.getValue();
	}

	/**
	 * Setter for wsKey attribute.
	 * @param wsKey the new value of wsKey
	 */
	public void setWsKey(long wsKey) {
		this.wsKey.setValue(wsKey);
	}
	/**
	 * Gets the reference for attribute wsFiller.
	 * @return the wsFiller attribute reference
	 */
	public ElementaryRangeReference getWsFillerReference() {
		return wsFiller.getReference();
	}

	/**
	 * Getter for wsFiller attribute.
	 * @return wsFiller attribute
	 */
	public String getWsFiller() {
		return wsFiller.getValue();
	}

	/**
	 * Setter for wsFiller attribute.
	 * @param wsFiller the new value of wsFiller
	 */
	public void setWsFiller(String wsFiller) {
		this.wsFiller.setValue(wsFiller);
	}
}
