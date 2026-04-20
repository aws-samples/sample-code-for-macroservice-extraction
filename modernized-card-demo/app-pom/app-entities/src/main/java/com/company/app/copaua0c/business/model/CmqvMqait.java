package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqait.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqaitAll' field, <br>
 *  * Authentication Information Type<br></p>
 * 
 * <p>About 'mqaitCrlLdap' field, <br>
 * </p>
 * 
 * <p>About 'mqaitOcsp' field, <br>
 * </p>
 * 
 * <p>About 'mqaitIdpwOs' field, <br>
 * </p>
 * 
 * <p>About 'mqaitIdpwLdap' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqait extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * * Authentication Information Type
	 */
	private final Elementary mqaitAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqaitCrlLdap = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqaitOcsp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqaitIdpwOs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqaitIdpwLdap = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * Instantiate a new CmqvMqait with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqait(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqait bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqait(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqaitAll.
	 * @return the mqaitAll attribute reference
	 */
	public ElementaryRangeReference getMqaitAllReference() {
		return mqaitAll.getReference();
	}

	/**
	 * Getter for mqaitAll attribute.
	 * @return mqaitAll attribute
	 */
	public int getMqaitAll() {
		return mqaitAll.getValue();
	}

	/**
	 * Setter for mqaitAll attribute.
	 * @param mqaitAll the new value of mqaitAll
	 */
	public void setMqaitAll(int mqaitAll) {
		this.mqaitAll.setValue(mqaitAll);
	}
	/**
	 * Gets the reference for attribute mqaitCrlLdap.
	 * @return the mqaitCrlLdap attribute reference
	 */
	public ElementaryRangeReference getMqaitCrlLdapReference() {
		return mqaitCrlLdap.getReference();
	}

	/**
	 * Getter for mqaitCrlLdap attribute.
	 * @return mqaitCrlLdap attribute
	 */
	public int getMqaitCrlLdap() {
		return mqaitCrlLdap.getValue();
	}

	/**
	 * Setter for mqaitCrlLdap attribute.
	 * @param mqaitCrlLdap the new value of mqaitCrlLdap
	 */
	public void setMqaitCrlLdap(int mqaitCrlLdap) {
		this.mqaitCrlLdap.setValue(mqaitCrlLdap);
	}
	/**
	 * Gets the reference for attribute mqaitOcsp.
	 * @return the mqaitOcsp attribute reference
	 */
	public ElementaryRangeReference getMqaitOcspReference() {
		return mqaitOcsp.getReference();
	}

	/**
	 * Getter for mqaitOcsp attribute.
	 * @return mqaitOcsp attribute
	 */
	public int getMqaitOcsp() {
		return mqaitOcsp.getValue();
	}

	/**
	 * Setter for mqaitOcsp attribute.
	 * @param mqaitOcsp the new value of mqaitOcsp
	 */
	public void setMqaitOcsp(int mqaitOcsp) {
		this.mqaitOcsp.setValue(mqaitOcsp);
	}
	/**
	 * Gets the reference for attribute mqaitIdpwOs.
	 * @return the mqaitIdpwOs attribute reference
	 */
	public ElementaryRangeReference getMqaitIdpwOsReference() {
		return mqaitIdpwOs.getReference();
	}

	/**
	 * Getter for mqaitIdpwOs attribute.
	 * @return mqaitIdpwOs attribute
	 */
	public int getMqaitIdpwOs() {
		return mqaitIdpwOs.getValue();
	}

	/**
	 * Setter for mqaitIdpwOs attribute.
	 * @param mqaitIdpwOs the new value of mqaitIdpwOs
	 */
	public void setMqaitIdpwOs(int mqaitIdpwOs) {
		this.mqaitIdpwOs.setValue(mqaitIdpwOs);
	}
	/**
	 * Gets the reference for attribute mqaitIdpwLdap.
	 * @return the mqaitIdpwLdap attribute reference
	 */
	public ElementaryRangeReference getMqaitIdpwLdapReference() {
		return mqaitIdpwLdap.getReference();
	}

	/**
	 * Getter for mqaitIdpwLdap attribute.
	 * @return mqaitIdpwLdap attribute
	 */
	public int getMqaitIdpwLdap() {
		return mqaitIdpwLdap.getValue();
	}

	/**
	 * Setter for mqaitIdpwLdap attribute.
	 * @param mqaitIdpwLdap the new value of mqaitIdpwLdap
	 */
	public void setMqaitIdpwLdap(int mqaitIdpwLdap) {
		this.mqaitIdpwLdap.setValue(mqaitIdpwLdap);
	}
}
