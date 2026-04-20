package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqop.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqopStart' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQCTL and MQCB Functions<br>
 *  ****************************************************************<br>
 *  * Operation codes for MQCTL<br></p>
 * 
 * <p>About 'mqopStartWait' field, <br>
 * </p>
 * 
 * <p>About 'mqopStop' field, <br>
 * </p>
 * 
 * <p>About 'mqopRegister' field, <br>
 *  * Operation codes for MQCB<br></p>
 * 
 * <p>About 'mqopDeregister' field, <br>
 * </p>
 * 
 * <p>About 'mqopSuspend' field, <br>
 *  * Operation codes for MQCTL and MQCB<br></p>
 * 
 * <p>About 'mqopResume' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqop extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQCTL and MQCB Functions
	 * ****************************************************************
	 * * Operation codes for MQCTL
	 */
	private final Elementary mqopStart = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqopStartWait = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqopStop = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * Operation codes for MQCB
	 */
	private final Elementary mqopRegister = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqopDeregister = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	
	/**
	 * * Operation codes for MQCTL and MQCB
	 */
	private final Elementary mqopSuspend = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqopResume = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("131072"));
	
	/**
	 * Instantiate a new CmqvMqop with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqop(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqop bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqop(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqopStart.
	 * @return the mqopStart attribute reference
	 */
	public ElementaryRangeReference getMqopStartReference() {
		return mqopStart.getReference();
	}

	/**
	 * Getter for mqopStart attribute.
	 * @return mqopStart attribute
	 */
	public int getMqopStart() {
		return mqopStart.getValue();
	}

	/**
	 * Setter for mqopStart attribute.
	 * @param mqopStart the new value of mqopStart
	 */
	public void setMqopStart(int mqopStart) {
		this.mqopStart.setValue(mqopStart);
	}
	/**
	 * Gets the reference for attribute mqopStartWait.
	 * @return the mqopStartWait attribute reference
	 */
	public ElementaryRangeReference getMqopStartWaitReference() {
		return mqopStartWait.getReference();
	}

	/**
	 * Getter for mqopStartWait attribute.
	 * @return mqopStartWait attribute
	 */
	public int getMqopStartWait() {
		return mqopStartWait.getValue();
	}

	/**
	 * Setter for mqopStartWait attribute.
	 * @param mqopStartWait the new value of mqopStartWait
	 */
	public void setMqopStartWait(int mqopStartWait) {
		this.mqopStartWait.setValue(mqopStartWait);
	}
	/**
	 * Gets the reference for attribute mqopStop.
	 * @return the mqopStop attribute reference
	 */
	public ElementaryRangeReference getMqopStopReference() {
		return mqopStop.getReference();
	}

	/**
	 * Getter for mqopStop attribute.
	 * @return mqopStop attribute
	 */
	public int getMqopStop() {
		return mqopStop.getValue();
	}

	/**
	 * Setter for mqopStop attribute.
	 * @param mqopStop the new value of mqopStop
	 */
	public void setMqopStop(int mqopStop) {
		this.mqopStop.setValue(mqopStop);
	}
	/**
	 * Gets the reference for attribute mqopRegister.
	 * @return the mqopRegister attribute reference
	 */
	public ElementaryRangeReference getMqopRegisterReference() {
		return mqopRegister.getReference();
	}

	/**
	 * Getter for mqopRegister attribute.
	 * @return mqopRegister attribute
	 */
	public int getMqopRegister() {
		return mqopRegister.getValue();
	}

	/**
	 * Setter for mqopRegister attribute.
	 * @param mqopRegister the new value of mqopRegister
	 */
	public void setMqopRegister(int mqopRegister) {
		this.mqopRegister.setValue(mqopRegister);
	}
	/**
	 * Gets the reference for attribute mqopDeregister.
	 * @return the mqopDeregister attribute reference
	 */
	public ElementaryRangeReference getMqopDeregisterReference() {
		return mqopDeregister.getReference();
	}

	/**
	 * Getter for mqopDeregister attribute.
	 * @return mqopDeregister attribute
	 */
	public int getMqopDeregister() {
		return mqopDeregister.getValue();
	}

	/**
	 * Setter for mqopDeregister attribute.
	 * @param mqopDeregister the new value of mqopDeregister
	 */
	public void setMqopDeregister(int mqopDeregister) {
		this.mqopDeregister.setValue(mqopDeregister);
	}
	/**
	 * Gets the reference for attribute mqopSuspend.
	 * @return the mqopSuspend attribute reference
	 */
	public ElementaryRangeReference getMqopSuspendReference() {
		return mqopSuspend.getReference();
	}

	/**
	 * Getter for mqopSuspend attribute.
	 * @return mqopSuspend attribute
	 */
	public int getMqopSuspend() {
		return mqopSuspend.getValue();
	}

	/**
	 * Setter for mqopSuspend attribute.
	 * @param mqopSuspend the new value of mqopSuspend
	 */
	public void setMqopSuspend(int mqopSuspend) {
		this.mqopSuspend.setValue(mqopSuspend);
	}
	/**
	 * Gets the reference for attribute mqopResume.
	 * @return the mqopResume attribute reference
	 */
	public ElementaryRangeReference getMqopResumeReference() {
		return mqopResume.getReference();
	}

	/**
	 * Getter for mqopResume attribute.
	 * @return mqopResume attribute
	 */
	public int getMqopResume() {
		return mqopResume.getValue();
	}

	/**
	 * Setter for mqopResume attribute.
	 * @param mqopResume the new value of mqopResume
	 */
	public void setMqopResume(int mqopResume) {
		this.mqopResume.setValue(mqopResume);
	}
}
