package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file OutFile.
 * 
 * <p>About 'outAcctRec' field, <br>uml entity: com.company.app.cbact01c.business.model.OutAcctRec
 * <br></p>
 * 
 */
@Component("com.company.app.cbact01c.business.model.OutFile")
@Lazy
@Scope("prototype")
public class OutFile extends RecordEntity {

	private final Group root = new Group(getData());
	private final Group outAcctRec = new Group(root);
	private final Elementary outAcctId = new Elementary(outAcctRec,new ZonedType(11, 0, false));
	private final Elementary outAcctActiveStatus = new Elementary(outAcctRec,new AlphanumericType(1));
	private final Elementary outAcctCurrBal = new Elementary(outAcctRec,new ZonedType(10, 2, false, false, true));
	private final Elementary outAcctCreditLimit = new Elementary(outAcctRec,new ZonedType(10, 2, false, false, true));
	private final Elementary outAcctCashCreditLimit = new Elementary(outAcctRec,new ZonedType(10, 2, false, false, true));
	private final Elementary outAcctOpenDate = new Elementary(outAcctRec,new AlphanumericType(10));
	private final Elementary outAcctExpiraionDate = new Elementary(outAcctRec,new AlphanumericType(10));
	private final Elementary outAcctReissueDate = new Elementary(outAcctRec,new AlphanumericType(10));
	private final Elementary outAcctCurrCycCredit = new Elementary(outAcctRec,new ZonedType(10, 2, false, false, true));
	private final Elementary outAcctCurrCycDebit = new Elementary(outAcctRec,new PackedType(10, 2, false, false, true));
	private final Elementary outAcctGroupId = new Elementary(outAcctRec,new AlphanumericType(10));
	 
	/**
	 * Instantiate a new OutFile.
	 * @param configuration the configuration
	 */
	public OutFile(@Qualifier("Cbact01cContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
	
	/**
	 * Gets the reference for attribute outAcctRec.
	 * @return the outAcctRec attribute reference
	 */
	public RangeReference getOutAcctRecReference() {
		return outAcctRec.getReference();
	}	
				
	/**
	 * Setter for outAcctRec .
	 */
   	public void setOutAcctRec(RangeReference reference) {
       	outAcctRec.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute outAcctId.
	 * @return the outAcctId attribute reference
	 */
	public ElementaryRangeReference getOutAcctIdReference() {
		return outAcctId.getReference();
	}

	/**
	 * Getter for outAcctId attribute.
	 * @return outAcctId attribute
	 */
	public long getOutAcctId() {
		return outAcctId.getValue();
	}

	/**
	 * Setter for outAcctId attribute.
	 * @param outAcctId the new value of outAcctId
	 */
	public void setOutAcctId(long outAcctId) {
		this.outAcctId.setValue(outAcctId);
	}
	/**
	 * Gets the reference for attribute outAcctActiveStatus.
	 * @return the outAcctActiveStatus attribute reference
	 */
	public ElementaryRangeReference getOutAcctActiveStatusReference() {
		return outAcctActiveStatus.getReference();
	}

	/**
	 * Getter for outAcctActiveStatus attribute.
	 * @return outAcctActiveStatus attribute
	 */
	public String getOutAcctActiveStatus() {
		return outAcctActiveStatus.getValue();
	}

	/**
	 * Setter for outAcctActiveStatus attribute.
	 * @param outAcctActiveStatus the new value of outAcctActiveStatus
	 */
	public void setOutAcctActiveStatus(String outAcctActiveStatus) {
		this.outAcctActiveStatus.setValue(outAcctActiveStatus);
	}
	/**
	 * Gets the reference for attribute outAcctCurrBal.
	 * @return the outAcctCurrBal attribute reference
	 */
	public ElementaryRangeReference getOutAcctCurrBalReference() {
		return outAcctCurrBal.getReference();
	}

	/**
	 * Getter for outAcctCurrBal attribute.
	 * @return outAcctCurrBal attribute
	 */
	public BigDecimal getOutAcctCurrBal() {
		return outAcctCurrBal.getValue();
	}

	/**
	 * Setter for outAcctCurrBal attribute.
	 * @param outAcctCurrBal the new value of outAcctCurrBal
	 */
	public void setOutAcctCurrBal(BigDecimal outAcctCurrBal) {
		this.outAcctCurrBal.setValue(outAcctCurrBal);
	}
	/**
	 * Gets the reference for attribute outAcctCreditLimit.
	 * @return the outAcctCreditLimit attribute reference
	 */
	public ElementaryRangeReference getOutAcctCreditLimitReference() {
		return outAcctCreditLimit.getReference();
	}

	/**
	 * Getter for outAcctCreditLimit attribute.
	 * @return outAcctCreditLimit attribute
	 */
	public BigDecimal getOutAcctCreditLimit() {
		return outAcctCreditLimit.getValue();
	}

	/**
	 * Setter for outAcctCreditLimit attribute.
	 * @param outAcctCreditLimit the new value of outAcctCreditLimit
	 */
	public void setOutAcctCreditLimit(BigDecimal outAcctCreditLimit) {
		this.outAcctCreditLimit.setValue(outAcctCreditLimit);
	}
	/**
	 * Gets the reference for attribute outAcctCashCreditLimit.
	 * @return the outAcctCashCreditLimit attribute reference
	 */
	public ElementaryRangeReference getOutAcctCashCreditLimitReference() {
		return outAcctCashCreditLimit.getReference();
	}

	/**
	 * Getter for outAcctCashCreditLimit attribute.
	 * @return outAcctCashCreditLimit attribute
	 */
	public BigDecimal getOutAcctCashCreditLimit() {
		return outAcctCashCreditLimit.getValue();
	}

	/**
	 * Setter for outAcctCashCreditLimit attribute.
	 * @param outAcctCashCreditLimit the new value of outAcctCashCreditLimit
	 */
	public void setOutAcctCashCreditLimit(BigDecimal outAcctCashCreditLimit) {
		this.outAcctCashCreditLimit.setValue(outAcctCashCreditLimit);
	}
	/**
	 * Gets the reference for attribute outAcctOpenDate.
	 * @return the outAcctOpenDate attribute reference
	 */
	public ElementaryRangeReference getOutAcctOpenDateReference() {
		return outAcctOpenDate.getReference();
	}

	/**
	 * Getter for outAcctOpenDate attribute.
	 * @return outAcctOpenDate attribute
	 */
	public String getOutAcctOpenDate() {
		return outAcctOpenDate.getValue();
	}

	/**
	 * Setter for outAcctOpenDate attribute.
	 * @param outAcctOpenDate the new value of outAcctOpenDate
	 */
	public void setOutAcctOpenDate(String outAcctOpenDate) {
		this.outAcctOpenDate.setValue(outAcctOpenDate);
	}
	/**
	 * Gets the reference for attribute outAcctExpiraionDate.
	 * @return the outAcctExpiraionDate attribute reference
	 */
	public ElementaryRangeReference getOutAcctExpiraionDateReference() {
		return outAcctExpiraionDate.getReference();
	}

	/**
	 * Getter for outAcctExpiraionDate attribute.
	 * @return outAcctExpiraionDate attribute
	 */
	public String getOutAcctExpiraionDate() {
		return outAcctExpiraionDate.getValue();
	}

	/**
	 * Setter for outAcctExpiraionDate attribute.
	 * @param outAcctExpiraionDate the new value of outAcctExpiraionDate
	 */
	public void setOutAcctExpiraionDate(String outAcctExpiraionDate) {
		this.outAcctExpiraionDate.setValue(outAcctExpiraionDate);
	}
	/**
	 * Gets the reference for attribute outAcctReissueDate.
	 * @return the outAcctReissueDate attribute reference
	 */
	public ElementaryRangeReference getOutAcctReissueDateReference() {
		return outAcctReissueDate.getReference();
	}

	/**
	 * Getter for outAcctReissueDate attribute.
	 * @return outAcctReissueDate attribute
	 */
	public String getOutAcctReissueDate() {
		return outAcctReissueDate.getValue();
	}

	/**
	 * Setter for outAcctReissueDate attribute.
	 * @param outAcctReissueDate the new value of outAcctReissueDate
	 */
	public void setOutAcctReissueDate(String outAcctReissueDate) {
		this.outAcctReissueDate.setValue(outAcctReissueDate);
	}
	/**
	 * Gets the reference for attribute outAcctCurrCycCredit.
	 * @return the outAcctCurrCycCredit attribute reference
	 */
	public ElementaryRangeReference getOutAcctCurrCycCreditReference() {
		return outAcctCurrCycCredit.getReference();
	}

	/**
	 * Getter for outAcctCurrCycCredit attribute.
	 * @return outAcctCurrCycCredit attribute
	 */
	public BigDecimal getOutAcctCurrCycCredit() {
		return outAcctCurrCycCredit.getValue();
	}

	/**
	 * Setter for outAcctCurrCycCredit attribute.
	 * @param outAcctCurrCycCredit the new value of outAcctCurrCycCredit
	 */
	public void setOutAcctCurrCycCredit(BigDecimal outAcctCurrCycCredit) {
		this.outAcctCurrCycCredit.setValue(outAcctCurrCycCredit);
	}
	/**
	 * Gets the reference for attribute outAcctCurrCycDebit.
	 * @return the outAcctCurrCycDebit attribute reference
	 */
	public ElementaryRangeReference getOutAcctCurrCycDebitReference() {
		return outAcctCurrCycDebit.getReference();
	}

	/**
	 * Getter for outAcctCurrCycDebit attribute.
	 * @return outAcctCurrCycDebit attribute
	 */
	public BigDecimal getOutAcctCurrCycDebit() {
		return outAcctCurrCycDebit.getValue();
	}

	/**
	 * Setter for outAcctCurrCycDebit attribute.
	 * @param outAcctCurrCycDebit the new value of outAcctCurrCycDebit
	 */
	public void setOutAcctCurrCycDebit(BigDecimal outAcctCurrCycDebit) {
		this.outAcctCurrCycDebit.setValue(outAcctCurrCycDebit);
	}
	/**
	 * Gets the reference for attribute outAcctGroupId.
	 * @return the outAcctGroupId attribute reference
	 */
	public ElementaryRangeReference getOutAcctGroupIdReference() {
		return outAcctGroupId.getReference();
	}

	/**
	 * Getter for outAcctGroupId attribute.
	 * @return outAcctGroupId attribute
	 */
	public String getOutAcctGroupId() {
		return outAcctGroupId.getValue();
	}

	/**
	 * Setter for outAcctGroupId attribute.
	 * @param outAcctGroupId the new value of outAcctGroupId
	 */
	public void setOutAcctGroupId(String outAcctGroupId) {
		this.outAcctGroupId.setValue(outAcctGroupId);
	}
}
