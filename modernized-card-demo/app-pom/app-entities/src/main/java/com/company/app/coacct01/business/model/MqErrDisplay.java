package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity MqErrDisplay.
 * 
 * <p>About 'mqErrorPara' field, <br>
 * </p>
 * 
 * <p>About 'mqApplReturnMessage' field, <br>
 * </p>
 * 
 * <p>About 'mqApplConditionCode' field, <br>
 * </p>
 * 
 * <p>About 'mqApplReasonCode' field, <br>
 * </p>
 * 
 * <p>About 'mqApplQueueName' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class MqErrDisplay extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary mqErrorPara = new Elementary(root,new AlphanumericType(25));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(root,new AlphanumericType(2)," ");
	private final Elementary mqApplReturnMessage = new Elementary(root,new AlphanumericType(25));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(root,new AlphanumericType(2)," ");
	private final Elementary mqApplConditionCode = new Elementary(root,new ZonedType(2, 0, false));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(root,new AlphanumericType(2)," ");
	private final Elementary mqApplReasonCode = new Elementary(root,new ZonedType(5, 0, false));
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(root,new AlphanumericType(2)," ");
	private final Elementary mqApplQueueName = new Elementary(root,new AlphanumericType(48));
	
	/**
	 * Instantiate a new MqErrDisplay with a default record.
	 * @param configuration the configuration
	 */
	public MqErrDisplay(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MqErrDisplay bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MqErrDisplay(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqErrorPara.
	 * @return the mqErrorPara attribute reference
	 */
	public ElementaryRangeReference getMqErrorParaReference() {
		return mqErrorPara.getReference();
	}

	/**
	 * Getter for mqErrorPara attribute.
	 * @return mqErrorPara attribute
	 */
	public String getMqErrorPara() {
		return mqErrorPara.getValue();
	}

	/**
	 * Setter for mqErrorPara attribute.
	 * @param mqErrorPara the new value of mqErrorPara
	 */
	public void setMqErrorPara(String mqErrorPara) {
		this.mqErrorPara.setValue(mqErrorPara);
	}
	/**
	 * Gets the reference for attribute mqApplReturnMessage.
	 * @return the mqApplReturnMessage attribute reference
	 */
	public ElementaryRangeReference getMqApplReturnMessageReference() {
		return mqApplReturnMessage.getReference();
	}

	/**
	 * Getter for mqApplReturnMessage attribute.
	 * @return mqApplReturnMessage attribute
	 */
	public String getMqApplReturnMessage() {
		return mqApplReturnMessage.getValue();
	}

	/**
	 * Setter for mqApplReturnMessage attribute.
	 * @param mqApplReturnMessage the new value of mqApplReturnMessage
	 */
	public void setMqApplReturnMessage(String mqApplReturnMessage) {
		this.mqApplReturnMessage.setValue(mqApplReturnMessage);
	}
	/**
	 * Gets the reference for attribute mqApplConditionCode.
	 * @return the mqApplConditionCode attribute reference
	 */
	public ElementaryRangeReference getMqApplConditionCodeReference() {
		return mqApplConditionCode.getReference();
	}

	/**
	 * Getter for mqApplConditionCode attribute.
	 * @return mqApplConditionCode attribute
	 */
	public int getMqApplConditionCode() {
		return mqApplConditionCode.getValue();
	}

	/**
	 * Setter for mqApplConditionCode attribute.
	 * @param mqApplConditionCode the new value of mqApplConditionCode
	 */
	public void setMqApplConditionCode(int mqApplConditionCode) {
		this.mqApplConditionCode.setValue(mqApplConditionCode);
	}
	/**
	 * Gets the reference for attribute mqApplReasonCode.
	 * @return the mqApplReasonCode attribute reference
	 */
	public ElementaryRangeReference getMqApplReasonCodeReference() {
		return mqApplReasonCode.getReference();
	}

	/**
	 * Getter for mqApplReasonCode attribute.
	 * @return mqApplReasonCode attribute
	 */
	public int getMqApplReasonCode() {
		return mqApplReasonCode.getValue();
	}

	/**
	 * Setter for mqApplReasonCode attribute.
	 * @param mqApplReasonCode the new value of mqApplReasonCode
	 */
	public void setMqApplReasonCode(int mqApplReasonCode) {
		this.mqApplReasonCode.setValue(mqApplReasonCode);
	}
	/**
	 * Gets the reference for attribute mqApplQueueName.
	 * @return the mqApplQueueName attribute reference
	 */
	public ElementaryRangeReference getMqApplQueueNameReference() {
		return mqApplQueueName.getReference();
	}

	/**
	 * Getter for mqApplQueueName attribute.
	 * @return mqApplQueueName attribute
	 */
	public String getMqApplQueueName() {
		return mqApplQueueName.getValue();
	}

	/**
	 * Setter for mqApplQueueName attribute.
	 * @param mqApplQueueName the new value of mqApplQueueName
	 */
	public void setMqApplQueueName(String mqApplQueueName) {
		this.mqApplQueueName.setValue(mqApplQueueName);
	}
}
