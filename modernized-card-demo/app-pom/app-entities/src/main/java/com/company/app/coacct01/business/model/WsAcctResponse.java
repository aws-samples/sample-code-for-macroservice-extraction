package com.company.app.coacct01.business.model;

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
 * Data simplifier entity WsAcctResponse.
 * 
 * <p>About 'wsAcctLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctId' field, <br>
 * </p>
 * 
 * <p>About 'wsStatusLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctActiveStatus' field, <br>
 * </p>
 * 
 * <p>About 'wsCurrBalLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctCurrBal' field, <br>
 * </p>
 * 
 * <p>About 'wsCrdtLmtLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctCreditLimit' field, <br>
 * </p>
 * 
 * <p>About 'wsCashLimitLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctCashCreditLimit' field, <br>
 * </p>
 * 
 * <p>About 'wsOpenDateLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctOpenDate' field, <br>
 * </p>
 * 
 * <p>About 'wsExprDateLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctExpiraionDate' field, <br>
 * </p>
 * 
 * <p>About 'wsReissueDtLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctReissueDate' field, <br>
 * </p>
 * 
 * <p>About 'wsCurrCycCreditLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctCurrCycCredit' field, <br>
 * </p>
 * 
 * <p>About 'wsCurrCycDebitLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctCurrCycDebit' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctGrpLbl' field, <br>
 * </p>
 * 
 * <p>About 'wsAcctGroupId' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsAcctResponse extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsAcctLbl = new Elementary(root,new AlphanumericType(13),"ACCOUNT ID : ");
	private final Elementary wsAcctId = new Elementary(root,new ZonedType(11, 0, false),new BigDecimal("0"));
	private final Elementary wsStatusLbl = new Elementary(root,new AlphanumericType(17),"ACCOUNT STATUS : ");
	private final Elementary wsAcctActiveStatus = new Elementary(root,new AlphanumericType(1)," ");
	private final Elementary wsCurrBalLbl = new Elementary(root,new AlphanumericType(10),"BALANCE : ");
	private final Elementary wsAcctCurrBal = new Elementary(root,new ZonedType(10, 2, false, false, true),new BigDecimal("0"));
	private final Elementary wsCrdtLmtLbl = new Elementary(root,new AlphanumericType(15),"CREDIT LIMIT : ");
	private final Elementary wsAcctCreditLimit = new Elementary(root,new ZonedType(10, 2, false, false, true),new BigDecimal("0"));
	private final Elementary wsCashLimitLbl = new Elementary(root,new AlphanumericType(13),"CASH LIMIT : ");
	private final Elementary wsAcctCashCreditLimit = new Elementary(root,new ZonedType(10, 2, false, false, true),new BigDecimal("0"));
	private final Elementary wsOpenDateLbl = new Elementary(root,new AlphanumericType(12),"OPEN DATE : ");
	private final Elementary wsAcctOpenDate = new Elementary(root,new AlphanumericType(10)," ");
	private final Elementary wsExprDateLbl = new Elementary(root,new AlphanumericType(12),"EXPR DATE : ");
	private final Elementary wsAcctExpiraionDate = new Elementary(root,new AlphanumericType(10)," ");
	private final Elementary wsReissueDtLbl = new Elementary(root,new AlphanumericType(12),"REIS DATE : ");
	private final Elementary wsAcctReissueDate = new Elementary(root,new AlphanumericType(10)," ");
	private final Elementary wsCurrCycCreditLbl = new Elementary(root,new AlphanumericType(13),"CREDIT BAL : ");
	private final Elementary wsAcctCurrCycCredit = new Elementary(root,new ZonedType(10, 2, false, false, true),new BigDecimal("0"));
	private final Elementary wsCurrCycDebitLbl = new Elementary(root,new AlphanumericType(12),"DEBIT BAL : ");
	private final Elementary wsAcctCurrCycDebit = new Elementary(root,new ZonedType(10, 2, false, false, true),new BigDecimal("0"));
	private final Elementary wsAcctGrpLbl = new Elementary(root,new AlphanumericType(11),"GROUP ID : ");
	private final Elementary wsAcctGroupId = new Elementary(root,new AlphanumericType(10)," ");
	
	/**
	 * Instantiate a new WsAcctResponse with a default record.
	 * @param configuration the configuration
	 */
	public WsAcctResponse(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsAcctResponse bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsAcctResponse(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsAcctLbl.
	 * @return the wsAcctLbl attribute reference
	 */
	public ElementaryRangeReference getWsAcctLblReference() {
		return wsAcctLbl.getReference();
	}

	/**
	 * Getter for wsAcctLbl attribute.
	 * @return wsAcctLbl attribute
	 */
	public String getWsAcctLbl() {
		return wsAcctLbl.getValue();
	}

	/**
	 * Setter for wsAcctLbl attribute.
	 * @param wsAcctLbl the new value of wsAcctLbl
	 */
	public void setWsAcctLbl(String wsAcctLbl) {
		this.wsAcctLbl.setValue(wsAcctLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctId.
	 * @return the wsAcctId attribute reference
	 */
	public ElementaryRangeReference getWsAcctIdReference() {
		return wsAcctId.getReference();
	}

	/**
	 * Getter for wsAcctId attribute.
	 * @return wsAcctId attribute
	 */
	public long getWsAcctId() {
		return wsAcctId.getValue();
	}

	/**
	 * Setter for wsAcctId attribute.
	 * @param wsAcctId the new value of wsAcctId
	 */
	public void setWsAcctId(long wsAcctId) {
		this.wsAcctId.setValue(wsAcctId);
	}
	/**
	 * Gets the reference for attribute wsStatusLbl.
	 * @return the wsStatusLbl attribute reference
	 */
	public ElementaryRangeReference getWsStatusLblReference() {
		return wsStatusLbl.getReference();
	}

	/**
	 * Getter for wsStatusLbl attribute.
	 * @return wsStatusLbl attribute
	 */
	public String getWsStatusLbl() {
		return wsStatusLbl.getValue();
	}

	/**
	 * Setter for wsStatusLbl attribute.
	 * @param wsStatusLbl the new value of wsStatusLbl
	 */
	public void setWsStatusLbl(String wsStatusLbl) {
		this.wsStatusLbl.setValue(wsStatusLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctActiveStatus.
	 * @return the wsAcctActiveStatus attribute reference
	 */
	public ElementaryRangeReference getWsAcctActiveStatusReference() {
		return wsAcctActiveStatus.getReference();
	}

	/**
	 * Getter for wsAcctActiveStatus attribute.
	 * @return wsAcctActiveStatus attribute
	 */
	public String getWsAcctActiveStatus() {
		return wsAcctActiveStatus.getValue();
	}

	/**
	 * Setter for wsAcctActiveStatus attribute.
	 * @param wsAcctActiveStatus the new value of wsAcctActiveStatus
	 */
	public void setWsAcctActiveStatus(String wsAcctActiveStatus) {
		this.wsAcctActiveStatus.setValue(wsAcctActiveStatus);
	}
	/**
	 * Gets the reference for attribute wsCurrBalLbl.
	 * @return the wsCurrBalLbl attribute reference
	 */
	public ElementaryRangeReference getWsCurrBalLblReference() {
		return wsCurrBalLbl.getReference();
	}

	/**
	 * Getter for wsCurrBalLbl attribute.
	 * @return wsCurrBalLbl attribute
	 */
	public String getWsCurrBalLbl() {
		return wsCurrBalLbl.getValue();
	}

	/**
	 * Setter for wsCurrBalLbl attribute.
	 * @param wsCurrBalLbl the new value of wsCurrBalLbl
	 */
	public void setWsCurrBalLbl(String wsCurrBalLbl) {
		this.wsCurrBalLbl.setValue(wsCurrBalLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctCurrBal.
	 * @return the wsAcctCurrBal attribute reference
	 */
	public ElementaryRangeReference getWsAcctCurrBalReference() {
		return wsAcctCurrBal.getReference();
	}

	/**
	 * Getter for wsAcctCurrBal attribute.
	 * @return wsAcctCurrBal attribute
	 */
	public BigDecimal getWsAcctCurrBal() {
		return wsAcctCurrBal.getValue();
	}

	/**
	 * Setter for wsAcctCurrBal attribute.
	 * @param wsAcctCurrBal the new value of wsAcctCurrBal
	 */
	public void setWsAcctCurrBal(BigDecimal wsAcctCurrBal) {
		this.wsAcctCurrBal.setValue(wsAcctCurrBal);
	}
	/**
	 * Gets the reference for attribute wsCrdtLmtLbl.
	 * @return the wsCrdtLmtLbl attribute reference
	 */
	public ElementaryRangeReference getWsCrdtLmtLblReference() {
		return wsCrdtLmtLbl.getReference();
	}

	/**
	 * Getter for wsCrdtLmtLbl attribute.
	 * @return wsCrdtLmtLbl attribute
	 */
	public String getWsCrdtLmtLbl() {
		return wsCrdtLmtLbl.getValue();
	}

	/**
	 * Setter for wsCrdtLmtLbl attribute.
	 * @param wsCrdtLmtLbl the new value of wsCrdtLmtLbl
	 */
	public void setWsCrdtLmtLbl(String wsCrdtLmtLbl) {
		this.wsCrdtLmtLbl.setValue(wsCrdtLmtLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctCreditLimit.
	 * @return the wsAcctCreditLimit attribute reference
	 */
	public ElementaryRangeReference getWsAcctCreditLimitReference() {
		return wsAcctCreditLimit.getReference();
	}

	/**
	 * Getter for wsAcctCreditLimit attribute.
	 * @return wsAcctCreditLimit attribute
	 */
	public BigDecimal getWsAcctCreditLimit() {
		return wsAcctCreditLimit.getValue();
	}

	/**
	 * Setter for wsAcctCreditLimit attribute.
	 * @param wsAcctCreditLimit the new value of wsAcctCreditLimit
	 */
	public void setWsAcctCreditLimit(BigDecimal wsAcctCreditLimit) {
		this.wsAcctCreditLimit.setValue(wsAcctCreditLimit);
	}
	/**
	 * Gets the reference for attribute wsCashLimitLbl.
	 * @return the wsCashLimitLbl attribute reference
	 */
	public ElementaryRangeReference getWsCashLimitLblReference() {
		return wsCashLimitLbl.getReference();
	}

	/**
	 * Getter for wsCashLimitLbl attribute.
	 * @return wsCashLimitLbl attribute
	 */
	public String getWsCashLimitLbl() {
		return wsCashLimitLbl.getValue();
	}

	/**
	 * Setter for wsCashLimitLbl attribute.
	 * @param wsCashLimitLbl the new value of wsCashLimitLbl
	 */
	public void setWsCashLimitLbl(String wsCashLimitLbl) {
		this.wsCashLimitLbl.setValue(wsCashLimitLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctCashCreditLimit.
	 * @return the wsAcctCashCreditLimit attribute reference
	 */
	public ElementaryRangeReference getWsAcctCashCreditLimitReference() {
		return wsAcctCashCreditLimit.getReference();
	}

	/**
	 * Getter for wsAcctCashCreditLimit attribute.
	 * @return wsAcctCashCreditLimit attribute
	 */
	public BigDecimal getWsAcctCashCreditLimit() {
		return wsAcctCashCreditLimit.getValue();
	}

	/**
	 * Setter for wsAcctCashCreditLimit attribute.
	 * @param wsAcctCashCreditLimit the new value of wsAcctCashCreditLimit
	 */
	public void setWsAcctCashCreditLimit(BigDecimal wsAcctCashCreditLimit) {
		this.wsAcctCashCreditLimit.setValue(wsAcctCashCreditLimit);
	}
	/**
	 * Gets the reference for attribute wsOpenDateLbl.
	 * @return the wsOpenDateLbl attribute reference
	 */
	public ElementaryRangeReference getWsOpenDateLblReference() {
		return wsOpenDateLbl.getReference();
	}

	/**
	 * Getter for wsOpenDateLbl attribute.
	 * @return wsOpenDateLbl attribute
	 */
	public String getWsOpenDateLbl() {
		return wsOpenDateLbl.getValue();
	}

	/**
	 * Setter for wsOpenDateLbl attribute.
	 * @param wsOpenDateLbl the new value of wsOpenDateLbl
	 */
	public void setWsOpenDateLbl(String wsOpenDateLbl) {
		this.wsOpenDateLbl.setValue(wsOpenDateLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctOpenDate.
	 * @return the wsAcctOpenDate attribute reference
	 */
	public ElementaryRangeReference getWsAcctOpenDateReference() {
		return wsAcctOpenDate.getReference();
	}

	/**
	 * Getter for wsAcctOpenDate attribute.
	 * @return wsAcctOpenDate attribute
	 */
	public String getWsAcctOpenDate() {
		return wsAcctOpenDate.getValue();
	}

	/**
	 * Setter for wsAcctOpenDate attribute.
	 * @param wsAcctOpenDate the new value of wsAcctOpenDate
	 */
	public void setWsAcctOpenDate(String wsAcctOpenDate) {
		this.wsAcctOpenDate.setValue(wsAcctOpenDate);
	}
	/**
	 * Gets the reference for attribute wsExprDateLbl.
	 * @return the wsExprDateLbl attribute reference
	 */
	public ElementaryRangeReference getWsExprDateLblReference() {
		return wsExprDateLbl.getReference();
	}

	/**
	 * Getter for wsExprDateLbl attribute.
	 * @return wsExprDateLbl attribute
	 */
	public String getWsExprDateLbl() {
		return wsExprDateLbl.getValue();
	}

	/**
	 * Setter for wsExprDateLbl attribute.
	 * @param wsExprDateLbl the new value of wsExprDateLbl
	 */
	public void setWsExprDateLbl(String wsExprDateLbl) {
		this.wsExprDateLbl.setValue(wsExprDateLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctExpiraionDate.
	 * @return the wsAcctExpiraionDate attribute reference
	 */
	public ElementaryRangeReference getWsAcctExpiraionDateReference() {
		return wsAcctExpiraionDate.getReference();
	}

	/**
	 * Getter for wsAcctExpiraionDate attribute.
	 * @return wsAcctExpiraionDate attribute
	 */
	public String getWsAcctExpiraionDate() {
		return wsAcctExpiraionDate.getValue();
	}

	/**
	 * Setter for wsAcctExpiraionDate attribute.
	 * @param wsAcctExpiraionDate the new value of wsAcctExpiraionDate
	 */
	public void setWsAcctExpiraionDate(String wsAcctExpiraionDate) {
		this.wsAcctExpiraionDate.setValue(wsAcctExpiraionDate);
	}
	/**
	 * Gets the reference for attribute wsReissueDtLbl.
	 * @return the wsReissueDtLbl attribute reference
	 */
	public ElementaryRangeReference getWsReissueDtLblReference() {
		return wsReissueDtLbl.getReference();
	}

	/**
	 * Getter for wsReissueDtLbl attribute.
	 * @return wsReissueDtLbl attribute
	 */
	public String getWsReissueDtLbl() {
		return wsReissueDtLbl.getValue();
	}

	/**
	 * Setter for wsReissueDtLbl attribute.
	 * @param wsReissueDtLbl the new value of wsReissueDtLbl
	 */
	public void setWsReissueDtLbl(String wsReissueDtLbl) {
		this.wsReissueDtLbl.setValue(wsReissueDtLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctReissueDate.
	 * @return the wsAcctReissueDate attribute reference
	 */
	public ElementaryRangeReference getWsAcctReissueDateReference() {
		return wsAcctReissueDate.getReference();
	}

	/**
	 * Getter for wsAcctReissueDate attribute.
	 * @return wsAcctReissueDate attribute
	 */
	public String getWsAcctReissueDate() {
		return wsAcctReissueDate.getValue();
	}

	/**
	 * Setter for wsAcctReissueDate attribute.
	 * @param wsAcctReissueDate the new value of wsAcctReissueDate
	 */
	public void setWsAcctReissueDate(String wsAcctReissueDate) {
		this.wsAcctReissueDate.setValue(wsAcctReissueDate);
	}
	/**
	 * Gets the reference for attribute wsCurrCycCreditLbl.
	 * @return the wsCurrCycCreditLbl attribute reference
	 */
	public ElementaryRangeReference getWsCurrCycCreditLblReference() {
		return wsCurrCycCreditLbl.getReference();
	}

	/**
	 * Getter for wsCurrCycCreditLbl attribute.
	 * @return wsCurrCycCreditLbl attribute
	 */
	public String getWsCurrCycCreditLbl() {
		return wsCurrCycCreditLbl.getValue();
	}

	/**
	 * Setter for wsCurrCycCreditLbl attribute.
	 * @param wsCurrCycCreditLbl the new value of wsCurrCycCreditLbl
	 */
	public void setWsCurrCycCreditLbl(String wsCurrCycCreditLbl) {
		this.wsCurrCycCreditLbl.setValue(wsCurrCycCreditLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctCurrCycCredit.
	 * @return the wsAcctCurrCycCredit attribute reference
	 */
	public ElementaryRangeReference getWsAcctCurrCycCreditReference() {
		return wsAcctCurrCycCredit.getReference();
	}

	/**
	 * Getter for wsAcctCurrCycCredit attribute.
	 * @return wsAcctCurrCycCredit attribute
	 */
	public BigDecimal getWsAcctCurrCycCredit() {
		return wsAcctCurrCycCredit.getValue();
	}

	/**
	 * Setter for wsAcctCurrCycCredit attribute.
	 * @param wsAcctCurrCycCredit the new value of wsAcctCurrCycCredit
	 */
	public void setWsAcctCurrCycCredit(BigDecimal wsAcctCurrCycCredit) {
		this.wsAcctCurrCycCredit.setValue(wsAcctCurrCycCredit);
	}
	/**
	 * Gets the reference for attribute wsCurrCycDebitLbl.
	 * @return the wsCurrCycDebitLbl attribute reference
	 */
	public ElementaryRangeReference getWsCurrCycDebitLblReference() {
		return wsCurrCycDebitLbl.getReference();
	}

	/**
	 * Getter for wsCurrCycDebitLbl attribute.
	 * @return wsCurrCycDebitLbl attribute
	 */
	public String getWsCurrCycDebitLbl() {
		return wsCurrCycDebitLbl.getValue();
	}

	/**
	 * Setter for wsCurrCycDebitLbl attribute.
	 * @param wsCurrCycDebitLbl the new value of wsCurrCycDebitLbl
	 */
	public void setWsCurrCycDebitLbl(String wsCurrCycDebitLbl) {
		this.wsCurrCycDebitLbl.setValue(wsCurrCycDebitLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctCurrCycDebit.
	 * @return the wsAcctCurrCycDebit attribute reference
	 */
	public ElementaryRangeReference getWsAcctCurrCycDebitReference() {
		return wsAcctCurrCycDebit.getReference();
	}

	/**
	 * Getter for wsAcctCurrCycDebit attribute.
	 * @return wsAcctCurrCycDebit attribute
	 */
	public BigDecimal getWsAcctCurrCycDebit() {
		return wsAcctCurrCycDebit.getValue();
	}

	/**
	 * Setter for wsAcctCurrCycDebit attribute.
	 * @param wsAcctCurrCycDebit the new value of wsAcctCurrCycDebit
	 */
	public void setWsAcctCurrCycDebit(BigDecimal wsAcctCurrCycDebit) {
		this.wsAcctCurrCycDebit.setValue(wsAcctCurrCycDebit);
	}
	/**
	 * Gets the reference for attribute wsAcctGrpLbl.
	 * @return the wsAcctGrpLbl attribute reference
	 */
	public ElementaryRangeReference getWsAcctGrpLblReference() {
		return wsAcctGrpLbl.getReference();
	}

	/**
	 * Getter for wsAcctGrpLbl attribute.
	 * @return wsAcctGrpLbl attribute
	 */
	public String getWsAcctGrpLbl() {
		return wsAcctGrpLbl.getValue();
	}

	/**
	 * Setter for wsAcctGrpLbl attribute.
	 * @param wsAcctGrpLbl the new value of wsAcctGrpLbl
	 */
	public void setWsAcctGrpLbl(String wsAcctGrpLbl) {
		this.wsAcctGrpLbl.setValue(wsAcctGrpLbl);
	}
	/**
	 * Gets the reference for attribute wsAcctGroupId.
	 * @return the wsAcctGroupId attribute reference
	 */
	public ElementaryRangeReference getWsAcctGroupIdReference() {
		return wsAcctGroupId.getReference();
	}

	/**
	 * Getter for wsAcctGroupId attribute.
	 * @return wsAcctGroupId attribute
	 */
	public String getWsAcctGroupId() {
		return wsAcctGroupId.getValue();
	}

	/**
	 * Setter for wsAcctGroupId attribute.
	 * @param wsAcctGroupId the new value of wsAcctGroupId
	 */
	public void setWsAcctGroupId(String wsAcctGroupId) {
		this.wsAcctGroupId.setValue(wsAcctGroupId);
	}
}
