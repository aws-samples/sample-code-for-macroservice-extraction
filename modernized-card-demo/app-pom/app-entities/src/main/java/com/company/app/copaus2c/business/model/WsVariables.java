package com.company.app.copaus2c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.NumericEditedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity WsVariables.
<pre>
 * 
 * Legacy Documentation:<br>
 *  *****************************************************************<br>
 *   Program     : COPAUS2C.CBL<br>
 *   Application : CardDemo - Authorization Module<br>
 *   Type        : CICS COBOL IMS DB2 Program<br>
 *   Function    : Mark Authorization Message Fraud<br>
 *  *****************************************************************<br>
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
 *  *****************************************************************<br>
</pre>
 * 
 * <p>About 'wsPgmname' field, <br>
 * </p>
 * 
 * <p>About 'wsLength' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthTime' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthTimeAn' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthTs' field, <br>uml entity: com.company.app.copaus2c.business.model.WsAuthTs
 * <br></p>
 * 
 * <p>About 'wsErrFlg' field, <br>
 * </p>
 * 
 * <p>About 'errFlgOn' field, <br>
 * </p>
 * 
 * <p>About 'errFlgOf' field, <br>
 * </p>
 * 
 * <p>About 'wsSqlcode' field, <br>
 * </p>
 * 
 * <p>About 'wsSqlstate' field, <br>
 * </p>
 * 
 * <p>About 'wsAbsTime' field, <br>
 * </p>
 * 
 * <p>About 'wsCurDate' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsPgmname = new Elementary(root,new AlphanumericType(8),"COPAUS2C");
	private final Elementary wsLength = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Union union = new Union(root);
	private final Elementary wsAuthTime = new Elementary(union,new ZonedType(9, 0, false));
	private final Elementary wsAuthTimeAn = new Elementary(union,new AlphanumericType(9));
	private final Group wsAuthTs = new Group(root);
	private final Elementary wsAuthYy = new Elementary(wsAuthTs,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(wsAuthTs,new AlphanumericType(1),"-");
	private final Elementary wsAuthMm = new Elementary(wsAuthTs,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(wsAuthTs,new AlphanumericType(1),"-");
	private final Elementary wsAuthDd = new Elementary(wsAuthTs,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(wsAuthTs,new AlphanumericType(1)," ");
	private final Elementary wsAuthHh = new Elementary(wsAuthTs,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(wsAuthTs,new AlphanumericType(1),".");
	private final Elementary wsAuthMi = new Elementary(wsAuthTs,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler4 = new Filler(wsAuthTs,new AlphanumericType(1),".");
	private final Elementary wsAuthSs = new Elementary(wsAuthTs,new AlphanumericType(2));
	private final Elementary wsAuthSss = new Elementary(wsAuthTs,new AlphanumericType(3));
	@SuppressWarnings("unused")
	private final Filler filler5 = new Filler(wsAuthTs,new AlphanumericType(3),"000");
	private final Elementary wsErrFlg = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName errFlgOn=new ConditionName(wsErrFlg,"Y");
	private final ConditionName errFlgOf=new ConditionName(wsErrFlg,"N");
	private final Elementary wsSqlcode = new Elementary(root,new NumericEditedType("+9(06)"));
	private final Elementary wsSqlstate = new Elementary(root,new NumericEditedType("+9(09)"));
	private final Elementary wsAbsTime = new Elementary(root,new PackedType(15, 0, false, false, true),new BigDecimal("0"));
	private final Elementary wsCurDate = new Elementary(root,new AlphanumericType(8)," ");
	
	/**
	 * Instantiate a new WsVariables with a default record.
	 * @param configuration the configuration
	 */
	public WsVariables(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsVariables bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsVariables(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsPgmname.
	 * @return the wsPgmname attribute reference
	 */
	public ElementaryRangeReference getWsPgmnameReference() {
		return wsPgmname.getReference();
	}

	/**
	 * Getter for wsPgmname attribute.
	 * @return wsPgmname attribute
	 */
	public String getWsPgmname() {
		return wsPgmname.getValue();
	}

	/**
	 * Setter for wsPgmname attribute.
	 * @param wsPgmname the new value of wsPgmname
	 */
	public void setWsPgmname(String wsPgmname) {
		this.wsPgmname.setValue(wsPgmname);
	}
	/**
	 * Gets the reference for attribute wsLength.
	 * @return the wsLength attribute reference
	 */
	public ElementaryRangeReference getWsLengthReference() {
		return wsLength.getReference();
	}

	/**
	 * Getter for wsLength attribute.
	 * @return wsLength attribute
	 */
	public int getWsLength() {
		return wsLength.getValue();
	}

	/**
	 * Setter for wsLength attribute.
	 * @param wsLength the new value of wsLength
	 */
	public void setWsLength(int wsLength) {
		this.wsLength.setValue(wsLength);
	}
	/**
	 * Gets the reference for attribute wsAuthTime.
	 * @return the wsAuthTime attribute reference
	 */
	public ElementaryRangeReference getWsAuthTimeReference() {
		return wsAuthTime.getReference();
	}

	/**
	 * Getter for wsAuthTime attribute.
	 * @return wsAuthTime attribute
	 */
	public int getWsAuthTime() {
		return wsAuthTime.getValue();
	}

	/**
	 * Setter for wsAuthTime attribute.
	 * @param wsAuthTime the new value of wsAuthTime
	 */
	public void setWsAuthTime(int wsAuthTime) {
		this.wsAuthTime.setValue(wsAuthTime);
	}
	/**
	 * Gets the reference for attribute wsAuthTimeAn.
	 * @return the wsAuthTimeAn attribute reference
	 */
	public ElementaryRangeReference getWsAuthTimeAnReference() {
		return wsAuthTimeAn.getReference();
	}

	/**
	 * Getter for wsAuthTimeAn attribute.
	 * @return wsAuthTimeAn attribute
	 */
	public String getWsAuthTimeAn() {
		return wsAuthTimeAn.getValue();
	}

	/**
	 * Setter for wsAuthTimeAn attribute.
	 * @param wsAuthTimeAn the new value of wsAuthTimeAn
	 */
	public void setWsAuthTimeAn(String wsAuthTimeAn) {
		this.wsAuthTimeAn.setValue(wsAuthTimeAn);
	}
	
	/**
	 * Gets the reference for attribute wsAuthTs.
	 * @return the wsAuthTs attribute reference
	 */
	public RangeReference getWsAuthTsReference() {
		return wsAuthTs.getReference();
	}	
				
	/**
	 * Setter for wsAuthTs .
	 */
   	public void setWsAuthTs(RangeReference reference) {
       	wsAuthTs.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsAuthYy.
	 * @return the wsAuthYy attribute reference
	 */
	public ElementaryRangeReference getWsAuthYyReference() {
		return wsAuthYy.getReference();
	}

	/**
	 * Getter for wsAuthYy attribute.
	 * @return wsAuthYy attribute
	 */
	public String getWsAuthYy() {
		return wsAuthYy.getValue();
	}

	/**
	 * Setter for wsAuthYy attribute.
	 * @param wsAuthYy the new value of wsAuthYy
	 */
	public void setWsAuthYy(String wsAuthYy) {
		this.wsAuthYy.setValue(wsAuthYy);
	}
	/**
	 * Gets the reference for attribute wsAuthMm.
	 * @return the wsAuthMm attribute reference
	 */
	public ElementaryRangeReference getWsAuthMmReference() {
		return wsAuthMm.getReference();
	}

	/**
	 * Getter for wsAuthMm attribute.
	 * @return wsAuthMm attribute
	 */
	public String getWsAuthMm() {
		return wsAuthMm.getValue();
	}

	/**
	 * Setter for wsAuthMm attribute.
	 * @param wsAuthMm the new value of wsAuthMm
	 */
	public void setWsAuthMm(String wsAuthMm) {
		this.wsAuthMm.setValue(wsAuthMm);
	}
	/**
	 * Gets the reference for attribute wsAuthDd.
	 * @return the wsAuthDd attribute reference
	 */
	public ElementaryRangeReference getWsAuthDdReference() {
		return wsAuthDd.getReference();
	}

	/**
	 * Getter for wsAuthDd attribute.
	 * @return wsAuthDd attribute
	 */
	public String getWsAuthDd() {
		return wsAuthDd.getValue();
	}

	/**
	 * Setter for wsAuthDd attribute.
	 * @param wsAuthDd the new value of wsAuthDd
	 */
	public void setWsAuthDd(String wsAuthDd) {
		this.wsAuthDd.setValue(wsAuthDd);
	}
	/**
	 * Gets the reference for attribute wsAuthHh.
	 * @return the wsAuthHh attribute reference
	 */
	public ElementaryRangeReference getWsAuthHhReference() {
		return wsAuthHh.getReference();
	}

	/**
	 * Getter for wsAuthHh attribute.
	 * @return wsAuthHh attribute
	 */
	public String getWsAuthHh() {
		return wsAuthHh.getValue();
	}

	/**
	 * Setter for wsAuthHh attribute.
	 * @param wsAuthHh the new value of wsAuthHh
	 */
	public void setWsAuthHh(String wsAuthHh) {
		this.wsAuthHh.setValue(wsAuthHh);
	}
	/**
	 * Gets the reference for attribute wsAuthMi.
	 * @return the wsAuthMi attribute reference
	 */
	public ElementaryRangeReference getWsAuthMiReference() {
		return wsAuthMi.getReference();
	}

	/**
	 * Getter for wsAuthMi attribute.
	 * @return wsAuthMi attribute
	 */
	public String getWsAuthMi() {
		return wsAuthMi.getValue();
	}

	/**
	 * Setter for wsAuthMi attribute.
	 * @param wsAuthMi the new value of wsAuthMi
	 */
	public void setWsAuthMi(String wsAuthMi) {
		this.wsAuthMi.setValue(wsAuthMi);
	}
	/**
	 * Gets the reference for attribute wsAuthSs.
	 * @return the wsAuthSs attribute reference
	 */
	public ElementaryRangeReference getWsAuthSsReference() {
		return wsAuthSs.getReference();
	}

	/**
	 * Getter for wsAuthSs attribute.
	 * @return wsAuthSs attribute
	 */
	public String getWsAuthSs() {
		return wsAuthSs.getValue();
	}

	/**
	 * Setter for wsAuthSs attribute.
	 * @param wsAuthSs the new value of wsAuthSs
	 */
	public void setWsAuthSs(String wsAuthSs) {
		this.wsAuthSs.setValue(wsAuthSs);
	}
	/**
	 * Gets the reference for attribute wsAuthSss.
	 * @return the wsAuthSss attribute reference
	 */
	public ElementaryRangeReference getWsAuthSssReference() {
		return wsAuthSss.getReference();
	}

	/**
	 * Getter for wsAuthSss attribute.
	 * @return wsAuthSss attribute
	 */
	public String getWsAuthSss() {
		return wsAuthSss.getValue();
	}

	/**
	 * Setter for wsAuthSss attribute.
	 * @param wsAuthSss the new value of wsAuthSss
	 */
	public void setWsAuthSss(String wsAuthSss) {
		this.wsAuthSss.setValue(wsAuthSss);
	}
	/**
	 * Gets the reference for attribute wsErrFlg.
	 * @return the wsErrFlg attribute reference
	 */
	public ElementaryRangeReference getWsErrFlgReference() {
		return wsErrFlg.getReference();
	}

	/**
	 * Getter for wsErrFlg attribute.
	 * @return wsErrFlg attribute
	 */
	public String getWsErrFlg() {
		return wsErrFlg.getValue();
	}

	/**
	 * Setter for wsErrFlg attribute.
	 * @param wsErrFlg the new value of wsErrFlg
	 */
	public void setWsErrFlg(String wsErrFlg) {
		this.wsErrFlg.setValue(wsErrFlg);
	}
	/**
	 * Gets the reference for attribute errFlgOn.
	 * @return the errFlgOn attribute reference
	 */
	public ConditionReference getErrFlgOnReference() {
		return wsErrFlg.getCondition(errFlgOn);	
	}

	/**
	 * Getter for errFlgOn attribute.
	 * @return errFlgOn attribute
	 */
	public boolean isErrFlgOn() {
		return getErrFlgOnReference().getValue();	
	}

	/**
	 * Setter for errFlgOn attribute.
	 * @param errFlgOn the new value of errFlgOn
	 */
	public void setErrFlgOn(boolean errFlgOn) {
		getErrFlgOnReference().setValue(errFlgOn);	
	}
	/**
	 * Gets the reference for attribute errFlgOf.
	 * @return the errFlgOf attribute reference
	 */
	public ConditionReference getErrFlgOfReference() {
		return wsErrFlg.getCondition(errFlgOf);	
	}

	/**
	 * Getter for errFlgOf attribute.
	 * @return errFlgOf attribute
	 */
	public boolean isErrFlgOf() {
		return getErrFlgOfReference().getValue();	
	}

	/**
	 * Setter for errFlgOf attribute.
	 * @param errFlgOf the new value of errFlgOf
	 */
	public void setErrFlgOf(boolean errFlgOf) {
		getErrFlgOfReference().setValue(errFlgOf);	
	}
	/**
	 * Gets the reference for attribute wsSqlcode.
	 * @return the wsSqlcode attribute reference
	 */
	public ElementaryRangeReference getWsSqlcodeReference() {
		return wsSqlcode.getReference();
	}

	/**
	 * Getter for wsSqlcode attribute.
	 * @return wsSqlcode attribute
	 */
	public String getWsSqlcode() {
		return wsSqlcode.getValue();
	}

	/**
	 * Setter for wsSqlcode attribute.
	 * @param wsSqlcode the new value of wsSqlcode
	 */
	public void setWsSqlcode(String wsSqlcode) {
		this.wsSqlcode.setValue(wsSqlcode);
	}
	/**
	 * Gets the reference for attribute wsSqlstate.
	 * @return the wsSqlstate attribute reference
	 */
	public ElementaryRangeReference getWsSqlstateReference() {
		return wsSqlstate.getReference();
	}

	/**
	 * Getter for wsSqlstate attribute.
	 * @return wsSqlstate attribute
	 */
	public String getWsSqlstate() {
		return wsSqlstate.getValue();
	}

	/**
	 * Setter for wsSqlstate attribute.
	 * @param wsSqlstate the new value of wsSqlstate
	 */
	public void setWsSqlstate(String wsSqlstate) {
		this.wsSqlstate.setValue(wsSqlstate);
	}
	/**
	 * Gets the reference for attribute wsAbsTime.
	 * @return the wsAbsTime attribute reference
	 */
	public ElementaryRangeReference getWsAbsTimeReference() {
		return wsAbsTime.getReference();
	}

	/**
	 * Getter for wsAbsTime attribute.
	 * @return wsAbsTime attribute
	 */
	public long getWsAbsTime() {
		return wsAbsTime.getValue();
	}

	/**
	 * Setter for wsAbsTime attribute.
	 * @param wsAbsTime the new value of wsAbsTime
	 */
	public void setWsAbsTime(long wsAbsTime) {
		this.wsAbsTime.setValue(wsAbsTime);
	}
	/**
	 * Gets the reference for attribute wsCurDate.
	 * @return the wsCurDate attribute reference
	 */
	public ElementaryRangeReference getWsCurDateReference() {
		return wsCurDate.getReference();
	}

	/**
	 * Getter for wsCurDate attribute.
	 * @return wsCurDate attribute
	 */
	public String getWsCurDate() {
		return wsCurDate.getValue();
	}

	/**
	 * Setter for wsCurDate attribute.
	 * @param wsCurDate the new value of wsCurDate
	 */
	public void setWsCurDate(String wsCurDate) {
		this.wsCurDate.setValue(wsCurDate);
	}
}
