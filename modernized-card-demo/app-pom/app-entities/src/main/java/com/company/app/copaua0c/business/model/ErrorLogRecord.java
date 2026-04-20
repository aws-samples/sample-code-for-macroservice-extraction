package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity ErrorLogRecord.
<pre>
 * 
 * Legacy Documentation:<br>
 *  - APPLICTION ERROR LOG LAYOUT<br>
 *  ****************************************************************<br>
 *     PENDING AUTHORIZATION ERROR LOGS<br>
 *  ****************************************************************<br>
 *   Copyright Amazon.com, Inc. or its affiliates.<br>
 *   All Rights Reserved.<br>
 *  <br>
 *   Licensed under the Apache License, Version 2.0 (the "License").<br>
 *   You may not use this file except in compliance with the License.<br>
 *   You may obtain a copy of the License at<br>
 *  <br>
 *      http://www.apache.org/licenses/LICENSE-2.0<br>
 *  <br>
 *   Unless required by applicable law or agreed to in writing,<br>
 *   software distributed under the License is distributed on an<br>
 *   "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,<br>
 *   either express or implied. See the License for the specific<br>
 *   language governing permissions and limitations under the License<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'errDate' field, <br>
 * </p>
 * 
 * <p>About 'errTime' field, <br>
 * </p>
 * 
 * <p>About 'errApplication' field, <br>
 * </p>
 * 
 * <p>About 'errProgram' field, <br>
 * </p>
 * 
 * <p>About 'errLocation' field, <br>
 * </p>
 * 
 * <p>About 'errLevel' field, <br>
 * </p>
 * 
 * <p>About 'errLog' field, <br>
 * </p>
 * 
 * <p>About 'errInfo' field, <br>
 * </p>
 * 
 * <p>About 'errWarning' field, <br>
 * </p>
 * 
 * <p>About 'errCritical' field, <br>
 * </p>
 * 
 * <p>About 'errSubsystem' field, <br>
 * </p>
 * 
 * <p>About 'errApp' field, <br>
 * </p>
 * 
 * <p>About 'errCics' field, <br>
 * </p>
 * 
 * <p>About 'errIms' field, <br>
 * </p>
 * 
 * <p>About 'errDb2' field, <br>
 * </p>
 * 
 * <p>About 'errMq' field, <br>
 * </p>
 * 
 * <p>About 'errFile' field, <br>
 * </p>
 * 
 * <p>About 'errCode1' field, <br>
 * </p>
 * 
 * <p>About 'errCode2' field, <br>
 * </p>
 * 
 * <p>About 'errMessage' field, <br>
 * </p>
 * 
 * <p>About 'errEventKey' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class ErrorLogRecord extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary errDate = new Elementary(root,new AlphanumericType(6));
	private final Elementary errTime = new Elementary(root,new AlphanumericType(6));
	private final Elementary errApplication = new Elementary(root,new AlphanumericType(8));
	private final Elementary errProgram = new Elementary(root,new AlphanumericType(8));
	private final Elementary errLocation = new Elementary(root,new AlphanumericType(4));
	private final Elementary errLevel = new Elementary(root,new AlphanumericType(1));
	private final ConditionName errLog=new ConditionName(errLevel,"L");
	private final ConditionName errInfo=new ConditionName(errLevel,"I");
	private final ConditionName errWarning=new ConditionName(errLevel,"W");
	private final ConditionName errCritical=new ConditionName(errLevel,"C");
	private final Elementary errSubsystem = new Elementary(root,new AlphanumericType(1));
	private final ConditionName errApp=new ConditionName(errSubsystem,"A");
	private final ConditionName errCics=new ConditionName(errSubsystem,"C");
	private final ConditionName errIms=new ConditionName(errSubsystem,"I");
	private final ConditionName errDb2=new ConditionName(errSubsystem,"D");
	private final ConditionName errMq=new ConditionName(errSubsystem,"M");
	private final ConditionName errFile=new ConditionName(errSubsystem,"F");
	private final Elementary errCode1 = new Elementary(root,new AlphanumericType(9));
	private final Elementary errCode2 = new Elementary(root,new AlphanumericType(9));
	private final Elementary errMessage = new Elementary(root,new AlphanumericType(50));
	private final Elementary errEventKey = new Elementary(root,new AlphanumericType(20));
	
	/**
	 * Instantiate a new ErrorLogRecord with a default record.
	 * @param configuration the configuration
	 */
	public ErrorLogRecord(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new ErrorLogRecord bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public ErrorLogRecord(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute errDate.
	 * @return the errDate attribute reference
	 */
	public ElementaryRangeReference getErrDateReference() {
		return errDate.getReference();
	}

	/**
	 * Getter for errDate attribute.
	 * @return errDate attribute
	 */
	public String getErrDate() {
		return errDate.getValue();
	}

	/**
	 * Setter for errDate attribute.
	 * @param errDate the new value of errDate
	 */
	public void setErrDate(String errDate) {
		this.errDate.setValue(errDate);
	}
	/**
	 * Gets the reference for attribute errTime.
	 * @return the errTime attribute reference
	 */
	public ElementaryRangeReference getErrTimeReference() {
		return errTime.getReference();
	}

	/**
	 * Getter for errTime attribute.
	 * @return errTime attribute
	 */
	public String getErrTime() {
		return errTime.getValue();
	}

	/**
	 * Setter for errTime attribute.
	 * @param errTime the new value of errTime
	 */
	public void setErrTime(String errTime) {
		this.errTime.setValue(errTime);
	}
	/**
	 * Gets the reference for attribute errApplication.
	 * @return the errApplication attribute reference
	 */
	public ElementaryRangeReference getErrApplicationReference() {
		return errApplication.getReference();
	}

	/**
	 * Getter for errApplication attribute.
	 * @return errApplication attribute
	 */
	public String getErrApplication() {
		return errApplication.getValue();
	}

	/**
	 * Setter for errApplication attribute.
	 * @param errApplication the new value of errApplication
	 */
	public void setErrApplication(String errApplication) {
		this.errApplication.setValue(errApplication);
	}
	/**
	 * Gets the reference for attribute errProgram.
	 * @return the errProgram attribute reference
	 */
	public ElementaryRangeReference getErrProgramReference() {
		return errProgram.getReference();
	}

	/**
	 * Getter for errProgram attribute.
	 * @return errProgram attribute
	 */
	public String getErrProgram() {
		return errProgram.getValue();
	}

	/**
	 * Setter for errProgram attribute.
	 * @param errProgram the new value of errProgram
	 */
	public void setErrProgram(String errProgram) {
		this.errProgram.setValue(errProgram);
	}
	/**
	 * Gets the reference for attribute errLocation.
	 * @return the errLocation attribute reference
	 */
	public ElementaryRangeReference getErrLocationReference() {
		return errLocation.getReference();
	}

	/**
	 * Getter for errLocation attribute.
	 * @return errLocation attribute
	 */
	public String getErrLocation() {
		return errLocation.getValue();
	}

	/**
	 * Setter for errLocation attribute.
	 * @param errLocation the new value of errLocation
	 */
	public void setErrLocation(String errLocation) {
		this.errLocation.setValue(errLocation);
	}
	/**
	 * Gets the reference for attribute errLevel.
	 * @return the errLevel attribute reference
	 */
	public ElementaryRangeReference getErrLevelReference() {
		return errLevel.getReference();
	}

	/**
	 * Getter for errLevel attribute.
	 * @return errLevel attribute
	 */
	public String getErrLevel() {
		return errLevel.getValue();
	}

	/**
	 * Setter for errLevel attribute.
	 * @param errLevel the new value of errLevel
	 */
	public void setErrLevel(String errLevel) {
		this.errLevel.setValue(errLevel);
	}
	/**
	 * Gets the reference for attribute errLog.
	 * @return the errLog attribute reference
	 */
	public ConditionReference getErrLogReference() {
		return errLevel.getCondition(errLog);	
	}

	/**
	 * Getter for errLog attribute.
	 * @return errLog attribute
	 */
	public boolean isErrLog() {
		return getErrLogReference().getValue();	
	}

	/**
	 * Setter for errLog attribute.
	 * @param errLog the new value of errLog
	 */
	public void setErrLog(boolean errLog) {
		getErrLogReference().setValue(errLog);	
	}
	/**
	 * Gets the reference for attribute errInfo.
	 * @return the errInfo attribute reference
	 */
	public ConditionReference getErrInfoReference() {
		return errLevel.getCondition(errInfo);	
	}

	/**
	 * Getter for errInfo attribute.
	 * @return errInfo attribute
	 */
	public boolean isErrInfo() {
		return getErrInfoReference().getValue();	
	}

	/**
	 * Setter for errInfo attribute.
	 * @param errInfo the new value of errInfo
	 */
	public void setErrInfo(boolean errInfo) {
		getErrInfoReference().setValue(errInfo);	
	}
	/**
	 * Gets the reference for attribute errWarning.
	 * @return the errWarning attribute reference
	 */
	public ConditionReference getErrWarningReference() {
		return errLevel.getCondition(errWarning);	
	}

	/**
	 * Getter for errWarning attribute.
	 * @return errWarning attribute
	 */
	public boolean isErrWarning() {
		return getErrWarningReference().getValue();	
	}

	/**
	 * Setter for errWarning attribute.
	 * @param errWarning the new value of errWarning
	 */
	public void setErrWarning(boolean errWarning) {
		getErrWarningReference().setValue(errWarning);	
	}
	/**
	 * Gets the reference for attribute errCritical.
	 * @return the errCritical attribute reference
	 */
	public ConditionReference getErrCriticalReference() {
		return errLevel.getCondition(errCritical);	
	}

	/**
	 * Getter for errCritical attribute.
	 * @return errCritical attribute
	 */
	public boolean isErrCritical() {
		return getErrCriticalReference().getValue();	
	}

	/**
	 * Setter for errCritical attribute.
	 * @param errCritical the new value of errCritical
	 */
	public void setErrCritical(boolean errCritical) {
		getErrCriticalReference().setValue(errCritical);	
	}
	/**
	 * Gets the reference for attribute errSubsystem.
	 * @return the errSubsystem attribute reference
	 */
	public ElementaryRangeReference getErrSubsystemReference() {
		return errSubsystem.getReference();
	}

	/**
	 * Getter for errSubsystem attribute.
	 * @return errSubsystem attribute
	 */
	public String getErrSubsystem() {
		return errSubsystem.getValue();
	}

	/**
	 * Setter for errSubsystem attribute.
	 * @param errSubsystem the new value of errSubsystem
	 */
	public void setErrSubsystem(String errSubsystem) {
		this.errSubsystem.setValue(errSubsystem);
	}
	/**
	 * Gets the reference for attribute errApp.
	 * @return the errApp attribute reference
	 */
	public ConditionReference getErrAppReference() {
		return errSubsystem.getCondition(errApp);	
	}

	/**
	 * Getter for errApp attribute.
	 * @return errApp attribute
	 */
	public boolean isErrApp() {
		return getErrAppReference().getValue();	
	}

	/**
	 * Setter for errApp attribute.
	 * @param errApp the new value of errApp
	 */
	public void setErrApp(boolean errApp) {
		getErrAppReference().setValue(errApp);	
	}
	/**
	 * Gets the reference for attribute errCics.
	 * @return the errCics attribute reference
	 */
	public ConditionReference getErrCicsReference() {
		return errSubsystem.getCondition(errCics);	
	}

	/**
	 * Getter for errCics attribute.
	 * @return errCics attribute
	 */
	public boolean isErrCics() {
		return getErrCicsReference().getValue();	
	}

	/**
	 * Setter for errCics attribute.
	 * @param errCics the new value of errCics
	 */
	public void setErrCics(boolean errCics) {
		getErrCicsReference().setValue(errCics);	
	}
	/**
	 * Gets the reference for attribute errIms.
	 * @return the errIms attribute reference
	 */
	public ConditionReference getErrImsReference() {
		return errSubsystem.getCondition(errIms);	
	}

	/**
	 * Getter for errIms attribute.
	 * @return errIms attribute
	 */
	public boolean isErrIms() {
		return getErrImsReference().getValue();	
	}

	/**
	 * Setter for errIms attribute.
	 * @param errIms the new value of errIms
	 */
	public void setErrIms(boolean errIms) {
		getErrImsReference().setValue(errIms);	
	}
	/**
	 * Gets the reference for attribute errDb2.
	 * @return the errDb2 attribute reference
	 */
	public ConditionReference getErrDb2Reference() {
		return errSubsystem.getCondition(errDb2);	
	}

	/**
	 * Getter for errDb2 attribute.
	 * @return errDb2 attribute
	 */
	public boolean isErrDb2() {
		return getErrDb2Reference().getValue();	
	}

	/**
	 * Setter for errDb2 attribute.
	 * @param errDb2 the new value of errDb2
	 */
	public void setErrDb2(boolean errDb2) {
		getErrDb2Reference().setValue(errDb2);	
	}
	/**
	 * Gets the reference for attribute errMq.
	 * @return the errMq attribute reference
	 */
	public ConditionReference getErrMqReference() {
		return errSubsystem.getCondition(errMq);	
	}

	/**
	 * Getter for errMq attribute.
	 * @return errMq attribute
	 */
	public boolean isErrMq() {
		return getErrMqReference().getValue();	
	}

	/**
	 * Setter for errMq attribute.
	 * @param errMq the new value of errMq
	 */
	public void setErrMq(boolean errMq) {
		getErrMqReference().setValue(errMq);	
	}
	/**
	 * Gets the reference for attribute errFile.
	 * @return the errFile attribute reference
	 */
	public ConditionReference getErrFileReference() {
		return errSubsystem.getCondition(errFile);	
	}

	/**
	 * Getter for errFile attribute.
	 * @return errFile attribute
	 */
	public boolean isErrFile() {
		return getErrFileReference().getValue();	
	}

	/**
	 * Setter for errFile attribute.
	 * @param errFile the new value of errFile
	 */
	public void setErrFile(boolean errFile) {
		getErrFileReference().setValue(errFile);	
	}
	/**
	 * Gets the reference for attribute errCode1.
	 * @return the errCode1 attribute reference
	 */
	public ElementaryRangeReference getErrCode1Reference() {
		return errCode1.getReference();
	}

	/**
	 * Getter for errCode1 attribute.
	 * @return errCode1 attribute
	 */
	public String getErrCode1() {
		return errCode1.getValue();
	}

	/**
	 * Setter for errCode1 attribute.
	 * @param errCode1 the new value of errCode1
	 */
	public void setErrCode1(String errCode1) {
		this.errCode1.setValue(errCode1);
	}
	/**
	 * Gets the reference for attribute errCode2.
	 * @return the errCode2 attribute reference
	 */
	public ElementaryRangeReference getErrCode2Reference() {
		return errCode2.getReference();
	}

	/**
	 * Getter for errCode2 attribute.
	 * @return errCode2 attribute
	 */
	public String getErrCode2() {
		return errCode2.getValue();
	}

	/**
	 * Setter for errCode2 attribute.
	 * @param errCode2 the new value of errCode2
	 */
	public void setErrCode2(String errCode2) {
		this.errCode2.setValue(errCode2);
	}
	/**
	 * Gets the reference for attribute errMessage.
	 * @return the errMessage attribute reference
	 */
	public ElementaryRangeReference getErrMessageReference() {
		return errMessage.getReference();
	}

	/**
	 * Getter for errMessage attribute.
	 * @return errMessage attribute
	 */
	public String getErrMessage() {
		return errMessage.getValue();
	}

	/**
	 * Setter for errMessage attribute.
	 * @param errMessage the new value of errMessage
	 */
	public void setErrMessage(String errMessage) {
		this.errMessage.setValue(errMessage);
	}
	/**
	 * Gets the reference for attribute errEventKey.
	 * @return the errEventKey attribute reference
	 */
	public ElementaryRangeReference getErrEventKeyReference() {
		return errEventKey.getReference();
	}

	/**
	 * Getter for errEventKey attribute.
	 * @return errEventKey attribute
	 */
	public String getErrEventKey() {
		return errEventKey.getValue();
	}

	/**
	 * Setter for errEventKey attribute.
	 * @param errEventKey the new value of errEventKey
	 */
	public void setErrEventKey(String errEventKey) {
		this.errEventKey.setValue(errEventKey);
	}
}
