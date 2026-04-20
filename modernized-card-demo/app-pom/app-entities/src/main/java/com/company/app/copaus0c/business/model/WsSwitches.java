package com.company.app.copaus0c.business.model;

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
 * Data simplifier entity WsSwitches.
 * 
 * <p>About 'wsXrefReadFlg' field, <br>
 * </p>
 * 
 * <p>About 'acctNfoundXref' field, <br>
 * </p>
 * 
 * <p>About 'acctFoundXref' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctMasterReadFlg' field, <br>
 * </p>
 * 
 * <p>About 'foundAcctInMstr' field, <br>
 * </p>
 * 
 * <p>About 'nfoundAcctInMstr' field, <br>
 * </p>
 * 
 * <p>About 'wsCustMasterReadFlg' field, <br>
 * </p>
 * 
 * <p>About 'foundCustInMstr' field, <br>
 * </p>
 * 
 * <p>About 'nfoundCustInMstr' field, <br>
 * </p>
 * 
 * <p>About 'wsPautSmrySegFlg' field, <br>
 * </p>
 * 
 * <p>About 'foundPautSmrySeg' field, <br>
 * </p>
 * 
 * <p>About 'nfoundPautSmrySeg' field, <br>
 * </p>
 * 
 * <p>About 'wsErrFlg' field, <br>
 * </p>
 * 
 * <p>About 'errFlgOn' field, <br>
 * </p>
 * 
 * <p>About 'errFlgOff' field, <br>
 * </p>
 * 
 * <p>About 'wsAuthsEof' field, <br>
 * </p>
 * 
 * <p>About 'authsEof' field, <br>
 * </p>
 * 
 * <p>About 'authsNotEof' field, <br>
 * </p>
 * 
 * <p>About 'wsSendEraseFlg' field, <br>
 * </p>
 * 
 * <p>About 'sendEraseYes' field, <br>
 * </p>
 * 
 * <p>About 'sendEraseNo' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsSwitches extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsXrefReadFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName acctNfoundXref=new ConditionName(wsXrefReadFlg,"N");
	private final ConditionName acctFoundXref=new ConditionName(wsXrefReadFlg,"Y");
	private final Elementary wsAcctMasterReadFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName foundAcctInMstr=new ConditionName(wsAcctMasterReadFlg,"Y");
	private final ConditionName nfoundAcctInMstr=new ConditionName(wsAcctMasterReadFlg,"N");
	private final Elementary wsCustMasterReadFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName foundCustInMstr=new ConditionName(wsCustMasterReadFlg,"Y");
	private final ConditionName nfoundCustInMstr=new ConditionName(wsCustMasterReadFlg,"N");
	private final Elementary wsPautSmrySegFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName foundPautSmrySeg=new ConditionName(wsPautSmrySegFlg,"Y");
	private final ConditionName nfoundPautSmrySeg=new ConditionName(wsPautSmrySegFlg,"N");
	private final Elementary wsErrFlg = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName errFlgOn=new ConditionName(wsErrFlg,"Y");
	private final ConditionName errFlgOff=new ConditionName(wsErrFlg,"N");
	private final Elementary wsAuthsEof = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName authsEof=new ConditionName(wsAuthsEof,"Y");
	private final ConditionName authsNotEof=new ConditionName(wsAuthsEof,"N");
	private final Elementary wsSendEraseFlg = new Elementary(root,new AlphanumericType(1),"Y");
	private final ConditionName sendEraseYes=new ConditionName(wsSendEraseFlg,"Y");
	private final ConditionName sendEraseNo=new ConditionName(wsSendEraseFlg,"N");
	
	/**
	 * Instantiate a new WsSwitches with a default record.
	 * @param configuration the configuration
	 */
	public WsSwitches(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsSwitches bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsSwitches(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsXrefReadFlg.
	 * @return the wsXrefReadFlg attribute reference
	 */
	public ElementaryRangeReference getWsXrefReadFlgReference() {
		return wsXrefReadFlg.getReference();
	}

	/**
	 * Getter for wsXrefReadFlg attribute.
	 * @return wsXrefReadFlg attribute
	 */
	public String getWsXrefReadFlg() {
		return wsXrefReadFlg.getValue();
	}

	/**
	 * Setter for wsXrefReadFlg attribute.
	 * @param wsXrefReadFlg the new value of wsXrefReadFlg
	 */
	public void setWsXrefReadFlg(String wsXrefReadFlg) {
		this.wsXrefReadFlg.setValue(wsXrefReadFlg);
	}
	/**
	 * Gets the reference for attribute acctNfoundXref.
	 * @return the acctNfoundXref attribute reference
	 */
	public ConditionReference getAcctNfoundXrefReference() {
		return wsXrefReadFlg.getCondition(acctNfoundXref);	
	}

	/**
	 * Getter for acctNfoundXref attribute.
	 * @return acctNfoundXref attribute
	 */
	public boolean isAcctNfoundXref() {
		return getAcctNfoundXrefReference().getValue();	
	}

	/**
	 * Setter for acctNfoundXref attribute.
	 * @param acctNfoundXref the new value of acctNfoundXref
	 */
	public void setAcctNfoundXref(boolean acctNfoundXref) {
		getAcctNfoundXrefReference().setValue(acctNfoundXref);	
	}
	/**
	 * Gets the reference for attribute acctFoundXref.
	 * @return the acctFoundXref attribute reference
	 */
	public ConditionReference getAcctFoundXrefReference() {
		return wsXrefReadFlg.getCondition(acctFoundXref);	
	}

	/**
	 * Getter for acctFoundXref attribute.
	 * @return acctFoundXref attribute
	 */
	public boolean isAcctFoundXref() {
		return getAcctFoundXrefReference().getValue();	
	}

	/**
	 * Setter for acctFoundXref attribute.
	 * @param acctFoundXref the new value of acctFoundXref
	 */
	public void setAcctFoundXref(boolean acctFoundXref) {
		getAcctFoundXrefReference().setValue(acctFoundXref);	
	}
	/**
	 * Gets the reference for attribute wsAcctMasterReadFlg.
	 * @return the wsAcctMasterReadFlg attribute reference
	 */
	public ElementaryRangeReference getWsAcctMasterReadFlgReference() {
		return wsAcctMasterReadFlg.getReference();
	}

	/**
	 * Getter for wsAcctMasterReadFlg attribute.
	 * @return wsAcctMasterReadFlg attribute
	 */
	public String getWsAcctMasterReadFlg() {
		return wsAcctMasterReadFlg.getValue();
	}

	/**
	 * Setter for wsAcctMasterReadFlg attribute.
	 * @param wsAcctMasterReadFlg the new value of wsAcctMasterReadFlg
	 */
	public void setWsAcctMasterReadFlg(String wsAcctMasterReadFlg) {
		this.wsAcctMasterReadFlg.setValue(wsAcctMasterReadFlg);
	}
	/**
	 * Gets the reference for attribute foundAcctInMstr.
	 * @return the foundAcctInMstr attribute reference
	 */
	public ConditionReference getFoundAcctInMstrReference() {
		return wsAcctMasterReadFlg.getCondition(foundAcctInMstr);	
	}

	/**
	 * Getter for foundAcctInMstr attribute.
	 * @return foundAcctInMstr attribute
	 */
	public boolean isFoundAcctInMstr() {
		return getFoundAcctInMstrReference().getValue();	
	}

	/**
	 * Setter for foundAcctInMstr attribute.
	 * @param foundAcctInMstr the new value of foundAcctInMstr
	 */
	public void setFoundAcctInMstr(boolean foundAcctInMstr) {
		getFoundAcctInMstrReference().setValue(foundAcctInMstr);	
	}
	/**
	 * Gets the reference for attribute nfoundAcctInMstr.
	 * @return the nfoundAcctInMstr attribute reference
	 */
	public ConditionReference getNfoundAcctInMstrReference() {
		return wsAcctMasterReadFlg.getCondition(nfoundAcctInMstr);	
	}

	/**
	 * Getter for nfoundAcctInMstr attribute.
	 * @return nfoundAcctInMstr attribute
	 */
	public boolean isNfoundAcctInMstr() {
		return getNfoundAcctInMstrReference().getValue();	
	}

	/**
	 * Setter for nfoundAcctInMstr attribute.
	 * @param nfoundAcctInMstr the new value of nfoundAcctInMstr
	 */
	public void setNfoundAcctInMstr(boolean nfoundAcctInMstr) {
		getNfoundAcctInMstrReference().setValue(nfoundAcctInMstr);	
	}
	/**
	 * Gets the reference for attribute wsCustMasterReadFlg.
	 * @return the wsCustMasterReadFlg attribute reference
	 */
	public ElementaryRangeReference getWsCustMasterReadFlgReference() {
		return wsCustMasterReadFlg.getReference();
	}

	/**
	 * Getter for wsCustMasterReadFlg attribute.
	 * @return wsCustMasterReadFlg attribute
	 */
	public String getWsCustMasterReadFlg() {
		return wsCustMasterReadFlg.getValue();
	}

	/**
	 * Setter for wsCustMasterReadFlg attribute.
	 * @param wsCustMasterReadFlg the new value of wsCustMasterReadFlg
	 */
	public void setWsCustMasterReadFlg(String wsCustMasterReadFlg) {
		this.wsCustMasterReadFlg.setValue(wsCustMasterReadFlg);
	}
	/**
	 * Gets the reference for attribute foundCustInMstr.
	 * @return the foundCustInMstr attribute reference
	 */
	public ConditionReference getFoundCustInMstrReference() {
		return wsCustMasterReadFlg.getCondition(foundCustInMstr);	
	}

	/**
	 * Getter for foundCustInMstr attribute.
	 * @return foundCustInMstr attribute
	 */
	public boolean isFoundCustInMstr() {
		return getFoundCustInMstrReference().getValue();	
	}

	/**
	 * Setter for foundCustInMstr attribute.
	 * @param foundCustInMstr the new value of foundCustInMstr
	 */
	public void setFoundCustInMstr(boolean foundCustInMstr) {
		getFoundCustInMstrReference().setValue(foundCustInMstr);	
	}
	/**
	 * Gets the reference for attribute nfoundCustInMstr.
	 * @return the nfoundCustInMstr attribute reference
	 */
	public ConditionReference getNfoundCustInMstrReference() {
		return wsCustMasterReadFlg.getCondition(nfoundCustInMstr);	
	}

	/**
	 * Getter for nfoundCustInMstr attribute.
	 * @return nfoundCustInMstr attribute
	 */
	public boolean isNfoundCustInMstr() {
		return getNfoundCustInMstrReference().getValue();	
	}

	/**
	 * Setter for nfoundCustInMstr attribute.
	 * @param nfoundCustInMstr the new value of nfoundCustInMstr
	 */
	public void setNfoundCustInMstr(boolean nfoundCustInMstr) {
		getNfoundCustInMstrReference().setValue(nfoundCustInMstr);	
	}
	/**
	 * Gets the reference for attribute wsPautSmrySegFlg.
	 * @return the wsPautSmrySegFlg attribute reference
	 */
	public ElementaryRangeReference getWsPautSmrySegFlgReference() {
		return wsPautSmrySegFlg.getReference();
	}

	/**
	 * Getter for wsPautSmrySegFlg attribute.
	 * @return wsPautSmrySegFlg attribute
	 */
	public String getWsPautSmrySegFlg() {
		return wsPautSmrySegFlg.getValue();
	}

	/**
	 * Setter for wsPautSmrySegFlg attribute.
	 * @param wsPautSmrySegFlg the new value of wsPautSmrySegFlg
	 */
	public void setWsPautSmrySegFlg(String wsPautSmrySegFlg) {
		this.wsPautSmrySegFlg.setValue(wsPautSmrySegFlg);
	}
	/**
	 * Gets the reference for attribute foundPautSmrySeg.
	 * @return the foundPautSmrySeg attribute reference
	 */
	public ConditionReference getFoundPautSmrySegReference() {
		return wsPautSmrySegFlg.getCondition(foundPautSmrySeg);	
	}

	/**
	 * Getter for foundPautSmrySeg attribute.
	 * @return foundPautSmrySeg attribute
	 */
	public boolean isFoundPautSmrySeg() {
		return getFoundPautSmrySegReference().getValue();	
	}

	/**
	 * Setter for foundPautSmrySeg attribute.
	 * @param foundPautSmrySeg the new value of foundPautSmrySeg
	 */
	public void setFoundPautSmrySeg(boolean foundPautSmrySeg) {
		getFoundPautSmrySegReference().setValue(foundPautSmrySeg);	
	}
	/**
	 * Gets the reference for attribute nfoundPautSmrySeg.
	 * @return the nfoundPautSmrySeg attribute reference
	 */
	public ConditionReference getNfoundPautSmrySegReference() {
		return wsPautSmrySegFlg.getCondition(nfoundPautSmrySeg);	
	}

	/**
	 * Getter for nfoundPautSmrySeg attribute.
	 * @return nfoundPautSmrySeg attribute
	 */
	public boolean isNfoundPautSmrySeg() {
		return getNfoundPautSmrySegReference().getValue();	
	}

	/**
	 * Setter for nfoundPautSmrySeg attribute.
	 * @param nfoundPautSmrySeg the new value of nfoundPautSmrySeg
	 */
	public void setNfoundPautSmrySeg(boolean nfoundPautSmrySeg) {
		getNfoundPautSmrySegReference().setValue(nfoundPautSmrySeg);	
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
	 * Gets the reference for attribute errFlgOff.
	 * @return the errFlgOff attribute reference
	 */
	public ConditionReference getErrFlgOffReference() {
		return wsErrFlg.getCondition(errFlgOff);	
	}

	/**
	 * Getter for errFlgOff attribute.
	 * @return errFlgOff attribute
	 */
	public boolean isErrFlgOff() {
		return getErrFlgOffReference().getValue();	
	}

	/**
	 * Setter for errFlgOff attribute.
	 * @param errFlgOff the new value of errFlgOff
	 */
	public void setErrFlgOff(boolean errFlgOff) {
		getErrFlgOffReference().setValue(errFlgOff);	
	}
	/**
	 * Gets the reference for attribute wsAuthsEof.
	 * @return the wsAuthsEof attribute reference
	 */
	public ElementaryRangeReference getWsAuthsEofReference() {
		return wsAuthsEof.getReference();
	}

	/**
	 * Getter for wsAuthsEof attribute.
	 * @return wsAuthsEof attribute
	 */
	public String getWsAuthsEof() {
		return wsAuthsEof.getValue();
	}

	/**
	 * Setter for wsAuthsEof attribute.
	 * @param wsAuthsEof the new value of wsAuthsEof
	 */
	public void setWsAuthsEof(String wsAuthsEof) {
		this.wsAuthsEof.setValue(wsAuthsEof);
	}
	/**
	 * Gets the reference for attribute authsEof.
	 * @return the authsEof attribute reference
	 */
	public ConditionReference getAuthsEofReference() {
		return wsAuthsEof.getCondition(authsEof);	
	}

	/**
	 * Getter for authsEof attribute.
	 * @return authsEof attribute
	 */
	public boolean isAuthsEof() {
		return getAuthsEofReference().getValue();	
	}

	/**
	 * Setter for authsEof attribute.
	 * @param authsEof the new value of authsEof
	 */
	public void setAuthsEof(boolean authsEof) {
		getAuthsEofReference().setValue(authsEof);	
	}
	/**
	 * Gets the reference for attribute authsNotEof.
	 * @return the authsNotEof attribute reference
	 */
	public ConditionReference getAuthsNotEofReference() {
		return wsAuthsEof.getCondition(authsNotEof);	
	}

	/**
	 * Getter for authsNotEof attribute.
	 * @return authsNotEof attribute
	 */
	public boolean isAuthsNotEof() {
		return getAuthsNotEofReference().getValue();	
	}

	/**
	 * Setter for authsNotEof attribute.
	 * @param authsNotEof the new value of authsNotEof
	 */
	public void setAuthsNotEof(boolean authsNotEof) {
		getAuthsNotEofReference().setValue(authsNotEof);	
	}
	/**
	 * Gets the reference for attribute wsSendEraseFlg.
	 * @return the wsSendEraseFlg attribute reference
	 */
	public ElementaryRangeReference getWsSendEraseFlgReference() {
		return wsSendEraseFlg.getReference();
	}

	/**
	 * Getter for wsSendEraseFlg attribute.
	 * @return wsSendEraseFlg attribute
	 */
	public String getWsSendEraseFlg() {
		return wsSendEraseFlg.getValue();
	}

	/**
	 * Setter for wsSendEraseFlg attribute.
	 * @param wsSendEraseFlg the new value of wsSendEraseFlg
	 */
	public void setWsSendEraseFlg(String wsSendEraseFlg) {
		this.wsSendEraseFlg.setValue(wsSendEraseFlg);
	}
	/**
	 * Gets the reference for attribute sendEraseYes.
	 * @return the sendEraseYes attribute reference
	 */
	public ConditionReference getSendEraseYesReference() {
		return wsSendEraseFlg.getCondition(sendEraseYes);	
	}

	/**
	 * Getter for sendEraseYes attribute.
	 * @return sendEraseYes attribute
	 */
	public boolean isSendEraseYes() {
		return getSendEraseYesReference().getValue();	
	}

	/**
	 * Setter for sendEraseYes attribute.
	 * @param sendEraseYes the new value of sendEraseYes
	 */
	public void setSendEraseYes(boolean sendEraseYes) {
		getSendEraseYesReference().setValue(sendEraseYes);	
	}
	/**
	 * Gets the reference for attribute sendEraseNo.
	 * @return the sendEraseNo attribute reference
	 */
	public ConditionReference getSendEraseNoReference() {
		return wsSendEraseFlg.getCondition(sendEraseNo);	
	}

	/**
	 * Getter for sendEraseNo attribute.
	 * @return sendEraseNo attribute
	 */
	public boolean isSendEraseNo() {
		return getSendEraseNoReference().getValue();	
	}

	/**
	 * Setter for sendEraseNo attribute.
	 * @param sendEraseNo the new value of sendEraseNo
	 */
	public void setSendEraseNo(boolean sendEraseNo) {
		getSendEraseNoReference().setValue(sendEraseNo);	
	}
}
