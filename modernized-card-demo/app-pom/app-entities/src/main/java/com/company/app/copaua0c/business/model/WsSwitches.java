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
 * Data simplifier entity WsSwitches.
 * 
 * <p>About 'wsAuthRespFlg' field, <br>
 * </p>
 * 
 * <p>About 'authRespApproved' field, <br>
 * </p>
 * 
 * <p>About 'authRespDeclined' field, <br>
 * </p>
 * 
 * <p>About 'wsMsgLoopFlg' field, <br>
 * </p>
 * 
 * <p>About 'wsLoopEnd' field, <br>
 * </p>
 * 
 * <p>About 'wsMsgAvailableFlg' field, <br>
 * </p>
 * 
 * <p>About 'noMoreMsgAvailable' field, <br>
 * </p>
 * 
 * <p>About 'moreMsgAvailable' field, <br>
 * </p>
 * 
 * <p>About 'wsRequestMqFlg' field, <br>
 * </p>
 * 
 * <p>About 'wsRequestMqOpen' field, <br>
 * </p>
 * 
 * <p>About 'wsRequestMqClse' field, <br>
 * </p>
 * 
 * <p>About 'wsReplyMqFlg' field, <br>
 * </p>
 * 
 * <p>About 'wsReplyMqOpen' field, <br>
 * </p>
 * 
 * <p>About 'wsReplyMqClse' field, <br>
 * </p>
 * 
 * <p>About 'wsXrefReadFlg' field, <br>
 * </p>
 * 
 * <p>About 'cardNfoundXref' field, <br>
 * </p>
 * 
 * <p>About 'cardFoundXref' field, <br>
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
 * <p>About 'wsDeclineFlg' field, <br>
 * </p>
 * 
 * <p>About 'approveAuth' field, <br>
 * </p>
 * 
 * <p>About 'declineAuth' field, <br>
 * </p>
 * 
 * <p>About 'wsDeclineReasonFlg' field, <br>
 * </p>
 * 
 * <p>About 'insufficientFund' field, <br>
 * </p>
 * 
 * <p>About 'cardNotActive' field, <br>
 * </p>
 * 
 * <p>About 'accountClosed' field, <br>
 * </p>
 * 
 * <p>About 'cardFraud' field, <br>
 * </p>
 * 
 * <p>About 'merchantFraud' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsSwitches extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsAuthRespFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName authRespApproved=new ConditionName(wsAuthRespFlg,"A");
	private final ConditionName authRespDeclined=new ConditionName(wsAuthRespFlg,"D");
	private final Elementary wsMsgLoopFlg = new Elementary(root,new AlphanumericType(1),"N");
	private final ConditionName wsLoopEnd=new ConditionName(wsMsgLoopFlg,"E");
	private final Elementary wsMsgAvailableFlg = new Elementary(root,new AlphanumericType(1),"M");
	private final ConditionName noMoreMsgAvailable=new ConditionName(wsMsgAvailableFlg,"N");
	private final ConditionName moreMsgAvailable=new ConditionName(wsMsgAvailableFlg,"M");
	private final Elementary wsRequestMqFlg = new Elementary(root,new AlphanumericType(1),"C");
	private final ConditionName wsRequestMqOpen=new ConditionName(wsRequestMqFlg,"O");
	private final ConditionName wsRequestMqClse=new ConditionName(wsRequestMqFlg,"C");
	private final Elementary wsReplyMqFlg = new Elementary(root,new AlphanumericType(1),"C");
	private final ConditionName wsReplyMqOpen=new ConditionName(wsReplyMqFlg,"O");
	private final ConditionName wsReplyMqClse=new ConditionName(wsReplyMqFlg,"C");
	private final Elementary wsXrefReadFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName cardNfoundXref=new ConditionName(wsXrefReadFlg,"N");
	private final ConditionName cardFoundXref=new ConditionName(wsXrefReadFlg,"Y");
	private final Elementary wsAcctMasterReadFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName foundAcctInMstr=new ConditionName(wsAcctMasterReadFlg,"Y");
	private final ConditionName nfoundAcctInMstr=new ConditionName(wsAcctMasterReadFlg,"N");
	private final Elementary wsCustMasterReadFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName foundCustInMstr=new ConditionName(wsCustMasterReadFlg,"Y");
	private final ConditionName nfoundCustInMstr=new ConditionName(wsCustMasterReadFlg,"N");
	private final Elementary wsPautSmrySegFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName foundPautSmrySeg=new ConditionName(wsPautSmrySegFlg,"Y");
	private final ConditionName nfoundPautSmrySeg=new ConditionName(wsPautSmrySegFlg,"N");
	private final Elementary wsDeclineFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName approveAuth=new ConditionName(wsDeclineFlg,"A");
	private final ConditionName declineAuth=new ConditionName(wsDeclineFlg,"D");
	private final Elementary wsDeclineReasonFlg = new Elementary(root,new AlphanumericType(1));
	private final ConditionName insufficientFund=new ConditionName(wsDeclineReasonFlg,"I");
	private final ConditionName cardNotActive=new ConditionName(wsDeclineReasonFlg,"A");
	private final ConditionName accountClosed=new ConditionName(wsDeclineReasonFlg,"C");
	private final ConditionName cardFraud=new ConditionName(wsDeclineReasonFlg,"F");
	private final ConditionName merchantFraud=new ConditionName(wsDeclineReasonFlg,"M");
	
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
	 * Gets the reference for attribute wsAuthRespFlg.
	 * @return the wsAuthRespFlg attribute reference
	 */
	public ElementaryRangeReference getWsAuthRespFlgReference() {
		return wsAuthRespFlg.getReference();
	}

	/**
	 * Getter for wsAuthRespFlg attribute.
	 * @return wsAuthRespFlg attribute
	 */
	public String getWsAuthRespFlg() {
		return wsAuthRespFlg.getValue();
	}

	/**
	 * Setter for wsAuthRespFlg attribute.
	 * @param wsAuthRespFlg the new value of wsAuthRespFlg
	 */
	public void setWsAuthRespFlg(String wsAuthRespFlg) {
		this.wsAuthRespFlg.setValue(wsAuthRespFlg);
	}
	/**
	 * Gets the reference for attribute authRespApproved.
	 * @return the authRespApproved attribute reference
	 */
	public ConditionReference getAuthRespApprovedReference() {
		return wsAuthRespFlg.getCondition(authRespApproved);	
	}

	/**
	 * Getter for authRespApproved attribute.
	 * @return authRespApproved attribute
	 */
	public boolean isAuthRespApproved() {
		return getAuthRespApprovedReference().getValue();	
	}

	/**
	 * Setter for authRespApproved attribute.
	 * @param authRespApproved the new value of authRespApproved
	 */
	public void setAuthRespApproved(boolean authRespApproved) {
		getAuthRespApprovedReference().setValue(authRespApproved);	
	}
	/**
	 * Gets the reference for attribute authRespDeclined.
	 * @return the authRespDeclined attribute reference
	 */
	public ConditionReference getAuthRespDeclinedReference() {
		return wsAuthRespFlg.getCondition(authRespDeclined);	
	}

	/**
	 * Getter for authRespDeclined attribute.
	 * @return authRespDeclined attribute
	 */
	public boolean isAuthRespDeclined() {
		return getAuthRespDeclinedReference().getValue();	
	}

	/**
	 * Setter for authRespDeclined attribute.
	 * @param authRespDeclined the new value of authRespDeclined
	 */
	public void setAuthRespDeclined(boolean authRespDeclined) {
		getAuthRespDeclinedReference().setValue(authRespDeclined);	
	}
	/**
	 * Gets the reference for attribute wsMsgLoopFlg.
	 * @return the wsMsgLoopFlg attribute reference
	 */
	public ElementaryRangeReference getWsMsgLoopFlgReference() {
		return wsMsgLoopFlg.getReference();
	}

	/**
	 * Getter for wsMsgLoopFlg attribute.
	 * @return wsMsgLoopFlg attribute
	 */
	public String getWsMsgLoopFlg() {
		return wsMsgLoopFlg.getValue();
	}

	/**
	 * Setter for wsMsgLoopFlg attribute.
	 * @param wsMsgLoopFlg the new value of wsMsgLoopFlg
	 */
	public void setWsMsgLoopFlg(String wsMsgLoopFlg) {
		this.wsMsgLoopFlg.setValue(wsMsgLoopFlg);
	}
	/**
	 * Gets the reference for attribute wsLoopEnd.
	 * @return the wsLoopEnd attribute reference
	 */
	public ConditionReference getWsLoopEndReference() {
		return wsMsgLoopFlg.getCondition(wsLoopEnd);	
	}

	/**
	 * Getter for wsLoopEnd attribute.
	 * @return wsLoopEnd attribute
	 */
	public boolean isWsLoopEnd() {
		return getWsLoopEndReference().getValue();	
	}

	/**
	 * Setter for wsLoopEnd attribute.
	 * @param wsLoopEnd the new value of wsLoopEnd
	 */
	public void setWsLoopEnd(boolean wsLoopEnd) {
		getWsLoopEndReference().setValue(wsLoopEnd);	
	}
	/**
	 * Gets the reference for attribute wsMsgAvailableFlg.
	 * @return the wsMsgAvailableFlg attribute reference
	 */
	public ElementaryRangeReference getWsMsgAvailableFlgReference() {
		return wsMsgAvailableFlg.getReference();
	}

	/**
	 * Getter for wsMsgAvailableFlg attribute.
	 * @return wsMsgAvailableFlg attribute
	 */
	public String getWsMsgAvailableFlg() {
		return wsMsgAvailableFlg.getValue();
	}

	/**
	 * Setter for wsMsgAvailableFlg attribute.
	 * @param wsMsgAvailableFlg the new value of wsMsgAvailableFlg
	 */
	public void setWsMsgAvailableFlg(String wsMsgAvailableFlg) {
		this.wsMsgAvailableFlg.setValue(wsMsgAvailableFlg);
	}
	/**
	 * Gets the reference for attribute noMoreMsgAvailable.
	 * @return the noMoreMsgAvailable attribute reference
	 */
	public ConditionReference getNoMoreMsgAvailableReference() {
		return wsMsgAvailableFlg.getCondition(noMoreMsgAvailable);	
	}

	/**
	 * Getter for noMoreMsgAvailable attribute.
	 * @return noMoreMsgAvailable attribute
	 */
	public boolean isNoMoreMsgAvailable() {
		return getNoMoreMsgAvailableReference().getValue();	
	}

	/**
	 * Setter for noMoreMsgAvailable attribute.
	 * @param noMoreMsgAvailable the new value of noMoreMsgAvailable
	 */
	public void setNoMoreMsgAvailable(boolean noMoreMsgAvailable) {
		getNoMoreMsgAvailableReference().setValue(noMoreMsgAvailable);	
	}
	/**
	 * Gets the reference for attribute moreMsgAvailable.
	 * @return the moreMsgAvailable attribute reference
	 */
	public ConditionReference getMoreMsgAvailableReference() {
		return wsMsgAvailableFlg.getCondition(moreMsgAvailable);	
	}

	/**
	 * Getter for moreMsgAvailable attribute.
	 * @return moreMsgAvailable attribute
	 */
	public boolean isMoreMsgAvailable() {
		return getMoreMsgAvailableReference().getValue();	
	}

	/**
	 * Setter for moreMsgAvailable attribute.
	 * @param moreMsgAvailable the new value of moreMsgAvailable
	 */
	public void setMoreMsgAvailable(boolean moreMsgAvailable) {
		getMoreMsgAvailableReference().setValue(moreMsgAvailable);	
	}
	/**
	 * Gets the reference for attribute wsRequestMqFlg.
	 * @return the wsRequestMqFlg attribute reference
	 */
	public ElementaryRangeReference getWsRequestMqFlgReference() {
		return wsRequestMqFlg.getReference();
	}

	/**
	 * Getter for wsRequestMqFlg attribute.
	 * @return wsRequestMqFlg attribute
	 */
	public String getWsRequestMqFlg() {
		return wsRequestMqFlg.getValue();
	}

	/**
	 * Setter for wsRequestMqFlg attribute.
	 * @param wsRequestMqFlg the new value of wsRequestMqFlg
	 */
	public void setWsRequestMqFlg(String wsRequestMqFlg) {
		this.wsRequestMqFlg.setValue(wsRequestMqFlg);
	}
	/**
	 * Gets the reference for attribute wsRequestMqOpen.
	 * @return the wsRequestMqOpen attribute reference
	 */
	public ConditionReference getWsRequestMqOpenReference() {
		return wsRequestMqFlg.getCondition(wsRequestMqOpen);	
	}

	/**
	 * Getter for wsRequestMqOpen attribute.
	 * @return wsRequestMqOpen attribute
	 */
	public boolean isWsRequestMqOpen() {
		return getWsRequestMqOpenReference().getValue();	
	}

	/**
	 * Setter for wsRequestMqOpen attribute.
	 * @param wsRequestMqOpen the new value of wsRequestMqOpen
	 */
	public void setWsRequestMqOpen(boolean wsRequestMqOpen) {
		getWsRequestMqOpenReference().setValue(wsRequestMqOpen);	
	}
	/**
	 * Gets the reference for attribute wsRequestMqClse.
	 * @return the wsRequestMqClse attribute reference
	 */
	public ConditionReference getWsRequestMqClseReference() {
		return wsRequestMqFlg.getCondition(wsRequestMqClse);	
	}

	/**
	 * Getter for wsRequestMqClse attribute.
	 * @return wsRequestMqClse attribute
	 */
	public boolean isWsRequestMqClse() {
		return getWsRequestMqClseReference().getValue();	
	}

	/**
	 * Setter for wsRequestMqClse attribute.
	 * @param wsRequestMqClse the new value of wsRequestMqClse
	 */
	public void setWsRequestMqClse(boolean wsRequestMqClse) {
		getWsRequestMqClseReference().setValue(wsRequestMqClse);	
	}
	/**
	 * Gets the reference for attribute wsReplyMqFlg.
	 * @return the wsReplyMqFlg attribute reference
	 */
	public ElementaryRangeReference getWsReplyMqFlgReference() {
		return wsReplyMqFlg.getReference();
	}

	/**
	 * Getter for wsReplyMqFlg attribute.
	 * @return wsReplyMqFlg attribute
	 */
	public String getWsReplyMqFlg() {
		return wsReplyMqFlg.getValue();
	}

	/**
	 * Setter for wsReplyMqFlg attribute.
	 * @param wsReplyMqFlg the new value of wsReplyMqFlg
	 */
	public void setWsReplyMqFlg(String wsReplyMqFlg) {
		this.wsReplyMqFlg.setValue(wsReplyMqFlg);
	}
	/**
	 * Gets the reference for attribute wsReplyMqOpen.
	 * @return the wsReplyMqOpen attribute reference
	 */
	public ConditionReference getWsReplyMqOpenReference() {
		return wsReplyMqFlg.getCondition(wsReplyMqOpen);	
	}

	/**
	 * Getter for wsReplyMqOpen attribute.
	 * @return wsReplyMqOpen attribute
	 */
	public boolean isWsReplyMqOpen() {
		return getWsReplyMqOpenReference().getValue();	
	}

	/**
	 * Setter for wsReplyMqOpen attribute.
	 * @param wsReplyMqOpen the new value of wsReplyMqOpen
	 */
	public void setWsReplyMqOpen(boolean wsReplyMqOpen) {
		getWsReplyMqOpenReference().setValue(wsReplyMqOpen);	
	}
	/**
	 * Gets the reference for attribute wsReplyMqClse.
	 * @return the wsReplyMqClse attribute reference
	 */
	public ConditionReference getWsReplyMqClseReference() {
		return wsReplyMqFlg.getCondition(wsReplyMqClse);	
	}

	/**
	 * Getter for wsReplyMqClse attribute.
	 * @return wsReplyMqClse attribute
	 */
	public boolean isWsReplyMqClse() {
		return getWsReplyMqClseReference().getValue();	
	}

	/**
	 * Setter for wsReplyMqClse attribute.
	 * @param wsReplyMqClse the new value of wsReplyMqClse
	 */
	public void setWsReplyMqClse(boolean wsReplyMqClse) {
		getWsReplyMqClseReference().setValue(wsReplyMqClse);	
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
	 * Gets the reference for attribute cardNfoundXref.
	 * @return the cardNfoundXref attribute reference
	 */
	public ConditionReference getCardNfoundXrefReference() {
		return wsXrefReadFlg.getCondition(cardNfoundXref);	
	}

	/**
	 * Getter for cardNfoundXref attribute.
	 * @return cardNfoundXref attribute
	 */
	public boolean isCardNfoundXref() {
		return getCardNfoundXrefReference().getValue();	
	}

	/**
	 * Setter for cardNfoundXref attribute.
	 * @param cardNfoundXref the new value of cardNfoundXref
	 */
	public void setCardNfoundXref(boolean cardNfoundXref) {
		getCardNfoundXrefReference().setValue(cardNfoundXref);	
	}
	/**
	 * Gets the reference for attribute cardFoundXref.
	 * @return the cardFoundXref attribute reference
	 */
	public ConditionReference getCardFoundXrefReference() {
		return wsXrefReadFlg.getCondition(cardFoundXref);	
	}

	/**
	 * Getter for cardFoundXref attribute.
	 * @return cardFoundXref attribute
	 */
	public boolean isCardFoundXref() {
		return getCardFoundXrefReference().getValue();	
	}

	/**
	 * Setter for cardFoundXref attribute.
	 * @param cardFoundXref the new value of cardFoundXref
	 */
	public void setCardFoundXref(boolean cardFoundXref) {
		getCardFoundXrefReference().setValue(cardFoundXref);	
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
	 * Gets the reference for attribute wsDeclineFlg.
	 * @return the wsDeclineFlg attribute reference
	 */
	public ElementaryRangeReference getWsDeclineFlgReference() {
		return wsDeclineFlg.getReference();
	}

	/**
	 * Getter for wsDeclineFlg attribute.
	 * @return wsDeclineFlg attribute
	 */
	public String getWsDeclineFlg() {
		return wsDeclineFlg.getValue();
	}

	/**
	 * Setter for wsDeclineFlg attribute.
	 * @param wsDeclineFlg the new value of wsDeclineFlg
	 */
	public void setWsDeclineFlg(String wsDeclineFlg) {
		this.wsDeclineFlg.setValue(wsDeclineFlg);
	}
	/**
	 * Gets the reference for attribute approveAuth.
	 * @return the approveAuth attribute reference
	 */
	public ConditionReference getApproveAuthReference() {
		return wsDeclineFlg.getCondition(approveAuth);	
	}

	/**
	 * Getter for approveAuth attribute.
	 * @return approveAuth attribute
	 */
	public boolean isApproveAuth() {
		return getApproveAuthReference().getValue();	
	}

	/**
	 * Setter for approveAuth attribute.
	 * @param approveAuth the new value of approveAuth
	 */
	public void setApproveAuth(boolean approveAuth) {
		getApproveAuthReference().setValue(approveAuth);	
	}
	/**
	 * Gets the reference for attribute declineAuth.
	 * @return the declineAuth attribute reference
	 */
	public ConditionReference getDeclineAuthReference() {
		return wsDeclineFlg.getCondition(declineAuth);	
	}

	/**
	 * Getter for declineAuth attribute.
	 * @return declineAuth attribute
	 */
	public boolean isDeclineAuth() {
		return getDeclineAuthReference().getValue();	
	}

	/**
	 * Setter for declineAuth attribute.
	 * @param declineAuth the new value of declineAuth
	 */
	public void setDeclineAuth(boolean declineAuth) {
		getDeclineAuthReference().setValue(declineAuth);	
	}
	/**
	 * Gets the reference for attribute wsDeclineReasonFlg.
	 * @return the wsDeclineReasonFlg attribute reference
	 */
	public ElementaryRangeReference getWsDeclineReasonFlgReference() {
		return wsDeclineReasonFlg.getReference();
	}

	/**
	 * Getter for wsDeclineReasonFlg attribute.
	 * @return wsDeclineReasonFlg attribute
	 */
	public String getWsDeclineReasonFlg() {
		return wsDeclineReasonFlg.getValue();
	}

	/**
	 * Setter for wsDeclineReasonFlg attribute.
	 * @param wsDeclineReasonFlg the new value of wsDeclineReasonFlg
	 */
	public void setWsDeclineReasonFlg(String wsDeclineReasonFlg) {
		this.wsDeclineReasonFlg.setValue(wsDeclineReasonFlg);
	}
	/**
	 * Gets the reference for attribute insufficientFund.
	 * @return the insufficientFund attribute reference
	 */
	public ConditionReference getInsufficientFundReference() {
		return wsDeclineReasonFlg.getCondition(insufficientFund);	
	}

	/**
	 * Getter for insufficientFund attribute.
	 * @return insufficientFund attribute
	 */
	public boolean isInsufficientFund() {
		return getInsufficientFundReference().getValue();	
	}

	/**
	 * Setter for insufficientFund attribute.
	 * @param insufficientFund the new value of insufficientFund
	 */
	public void setInsufficientFund(boolean insufficientFund) {
		getInsufficientFundReference().setValue(insufficientFund);	
	}
	/**
	 * Gets the reference for attribute cardNotActive.
	 * @return the cardNotActive attribute reference
	 */
	public ConditionReference getCardNotActiveReference() {
		return wsDeclineReasonFlg.getCondition(cardNotActive);	
	}

	/**
	 * Getter for cardNotActive attribute.
	 * @return cardNotActive attribute
	 */
	public boolean isCardNotActive() {
		return getCardNotActiveReference().getValue();	
	}

	/**
	 * Setter for cardNotActive attribute.
	 * @param cardNotActive the new value of cardNotActive
	 */
	public void setCardNotActive(boolean cardNotActive) {
		getCardNotActiveReference().setValue(cardNotActive);	
	}
	/**
	 * Gets the reference for attribute accountClosed.
	 * @return the accountClosed attribute reference
	 */
	public ConditionReference getAccountClosedReference() {
		return wsDeclineReasonFlg.getCondition(accountClosed);	
	}

	/**
	 * Getter for accountClosed attribute.
	 * @return accountClosed attribute
	 */
	public boolean isAccountClosed() {
		return getAccountClosedReference().getValue();	
	}

	/**
	 * Setter for accountClosed attribute.
	 * @param accountClosed the new value of accountClosed
	 */
	public void setAccountClosed(boolean accountClosed) {
		getAccountClosedReference().setValue(accountClosed);	
	}
	/**
	 * Gets the reference for attribute cardFraud.
	 * @return the cardFraud attribute reference
	 */
	public ConditionReference getCardFraudReference() {
		return wsDeclineReasonFlg.getCondition(cardFraud);	
	}

	/**
	 * Getter for cardFraud attribute.
	 * @return cardFraud attribute
	 */
	public boolean isCardFraud() {
		return getCardFraudReference().getValue();	
	}

	/**
	 * Setter for cardFraud attribute.
	 * @param cardFraud the new value of cardFraud
	 */
	public void setCardFraud(boolean cardFraud) {
		getCardFraudReference().setValue(cardFraud);	
	}
	/**
	 * Gets the reference for attribute merchantFraud.
	 * @return the merchantFraud attribute reference
	 */
	public ConditionReference getMerchantFraudReference() {
		return wsDeclineReasonFlg.getCondition(merchantFraud);	
	}

	/**
	 * Getter for merchantFraud attribute.
	 * @return merchantFraud attribute
	 */
	public boolean isMerchantFraud() {
		return getMerchantFraudReference().getValue();	
	}

	/**
	 * Setter for merchantFraud attribute.
	 * @param merchantFraud the new value of merchantFraud
	 */
	public void setMerchantFraud(boolean merchantFraud) {
		getMerchantFraudReference().setValue(merchantFraud);	
	}
}
