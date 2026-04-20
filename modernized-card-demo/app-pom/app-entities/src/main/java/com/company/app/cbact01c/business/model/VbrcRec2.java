package com.company.app.cbact01c.business.model;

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
 * Data simplifier entity VbrcRec2.
 * 
 * <p>About 'vb2AcctId' field, <br>
 * </p>
 * 
 * <p>About 'vb2AcctCurrBal' field, <br>
 * </p>
 * 
 * <p>About 'vb2AcctCreditLimit' field, <br>
 * </p>
 * 
 * <p>About 'vb2AcctReissueYyyy' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class VbrcRec2 extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary vb2AcctId = new Elementary(root,new ZonedType(11, 0, false));
	private final Elementary vb2AcctCurrBal = new Elementary(root,new ZonedType(10, 2, false, false, true));
	private final Elementary vb2AcctCreditLimit = new Elementary(root,new ZonedType(10, 2, false, false, true));
	private final Elementary vb2AcctReissueYyyy = new Elementary(root,new AlphanumericType(4));
	
	/**
	 * Instantiate a new VbrcRec2 with a default record.
	 * @param configuration the configuration
	 */
	public VbrcRec2(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new VbrcRec2 bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public VbrcRec2(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute vb2AcctId.
	 * @return the vb2AcctId attribute reference
	 */
	public ElementaryRangeReference getVb2AcctIdReference() {
		return vb2AcctId.getReference();
	}

	/**
	 * Getter for vb2AcctId attribute.
	 * @return vb2AcctId attribute
	 */
	public long getVb2AcctId() {
		return vb2AcctId.getValue();
	}

	/**
	 * Setter for vb2AcctId attribute.
	 * @param vb2AcctId the new value of vb2AcctId
	 */
	public void setVb2AcctId(long vb2AcctId) {
		this.vb2AcctId.setValue(vb2AcctId);
	}
	/**
	 * Gets the reference for attribute vb2AcctCurrBal.
	 * @return the vb2AcctCurrBal attribute reference
	 */
	public ElementaryRangeReference getVb2AcctCurrBalReference() {
		return vb2AcctCurrBal.getReference();
	}

	/**
	 * Getter for vb2AcctCurrBal attribute.
	 * @return vb2AcctCurrBal attribute
	 */
	public BigDecimal getVb2AcctCurrBal() {
		return vb2AcctCurrBal.getValue();
	}

	/**
	 * Setter for vb2AcctCurrBal attribute.
	 * @param vb2AcctCurrBal the new value of vb2AcctCurrBal
	 */
	public void setVb2AcctCurrBal(BigDecimal vb2AcctCurrBal) {
		this.vb2AcctCurrBal.setValue(vb2AcctCurrBal);
	}
	/**
	 * Gets the reference for attribute vb2AcctCreditLimit.
	 * @return the vb2AcctCreditLimit attribute reference
	 */
	public ElementaryRangeReference getVb2AcctCreditLimitReference() {
		return vb2AcctCreditLimit.getReference();
	}

	/**
	 * Getter for vb2AcctCreditLimit attribute.
	 * @return vb2AcctCreditLimit attribute
	 */
	public BigDecimal getVb2AcctCreditLimit() {
		return vb2AcctCreditLimit.getValue();
	}

	/**
	 * Setter for vb2AcctCreditLimit attribute.
	 * @param vb2AcctCreditLimit the new value of vb2AcctCreditLimit
	 */
	public void setVb2AcctCreditLimit(BigDecimal vb2AcctCreditLimit) {
		this.vb2AcctCreditLimit.setValue(vb2AcctCreditLimit);
	}
	/**
	 * Gets the reference for attribute vb2AcctReissueYyyy.
	 * @return the vb2AcctReissueYyyy attribute reference
	 */
	public ElementaryRangeReference getVb2AcctReissueYyyyReference() {
		return vb2AcctReissueYyyy.getReference();
	}

	/**
	 * Getter for vb2AcctReissueYyyy attribute.
	 * @return vb2AcctReissueYyyy attribute
	 */
	public String getVb2AcctReissueYyyy() {
		return vb2AcctReissueYyyy.getValue();
	}

	/**
	 * Setter for vb2AcctReissueYyyy attribute.
	 * @param vb2AcctReissueYyyy the new value of vb2AcctReissueYyyy
	 */
	public void setVb2AcctReissueYyyy(String vb2AcctReissueYyyy) {
		this.vb2AcctReissueYyyy.setValue(vb2AcctReissueYyyy);
	}
}
