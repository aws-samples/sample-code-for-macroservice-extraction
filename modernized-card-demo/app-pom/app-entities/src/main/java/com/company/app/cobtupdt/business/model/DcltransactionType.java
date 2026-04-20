package com.company.app.cobtupdt.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity DcltransactionType.
<pre>
 * 
 * Legacy Documentation:<br>
 *  ****************************************************************<br>
 *   COBOL DECLARATION FOR TABLE CARDDEMO.TRANSACTION_TYPE          *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'dclTrType' field, <br>
 *      *************************************************************<br>
 *                         TR_TYPE<br></p>
 * 
 * <p>About 'dclTrDescription' field, <br>uml entity: com.company.app.cobtupdt.business.model.DclTrDescription
 * <br></p>
 * 
 * @see RecordEntity
 */
public class DcltransactionType extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * *************************************************************
	 * TR_TYPE
	 */
	private final Elementary dclTrType = new Elementary(root,new AlphanumericType(2));
	
	/**
	 * *************************************************************
	 */
	private final Group dclTrDescription = new Group(root);
	
	/**
	 * TR_DESCRIPTION LENGTH
	 */
	private final Elementary dclTrDescriptionLen = new Elementary(dclTrDescription,new BinaryType(4, 0, "STD", false, false, true));
	
	/**
	 * TR_DESCRIPTION
	 */
	private final Elementary dclTrDescriptionText = new Elementary(dclTrDescription,new AlphanumericType(50));
	
	/**
	 * Instantiate a new DcltransactionType with a default record.
	 * @param configuration the configuration
	 */
	public DcltransactionType(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new DcltransactionType bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public DcltransactionType(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute dclTrType.
	 * @return the dclTrType attribute reference
	 */
	public ElementaryRangeReference getDclTrTypeReference() {
		return dclTrType.getReference();
	}

	/**
	 * Getter for dclTrType attribute.
	 * @return dclTrType attribute
	 */
	public String getDclTrType() {
		return dclTrType.getValue();
	}

	/**
	 * Setter for dclTrType attribute.
	 * @param dclTrType the new value of dclTrType
	 */
	public void setDclTrType(String dclTrType) {
		this.dclTrType.setValue(dclTrType);
	}
	
	/**
	 * Gets the reference for attribute dclTrDescription.
	 * @return the dclTrDescription attribute reference
	 */
	public RangeReference getDclTrDescriptionReference() {
		return dclTrDescription.getReference();
	}	
				
	/**
	 * Setter for dclTrDescription .
	 */
   	public void setDclTrDescription(RangeReference reference) {
       	dclTrDescription.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute dclTrDescriptionLen.
	 * @return the dclTrDescriptionLen attribute reference
	 */
	public ElementaryRangeReference getDclTrDescriptionLenReference() {
		return dclTrDescriptionLen.getReference();
	}

	/**
	 * Getter for dclTrDescriptionLen attribute.
	 * @return dclTrDescriptionLen attribute
	 */
	public int getDclTrDescriptionLen() {
		return dclTrDescriptionLen.getValue();
	}

	/**
	 * Setter for dclTrDescriptionLen attribute.
	 * @param dclTrDescriptionLen the new value of dclTrDescriptionLen
	 */
	public void setDclTrDescriptionLen(int dclTrDescriptionLen) {
		this.dclTrDescriptionLen.setValue(dclTrDescriptionLen);
	}
	/**
	 * Gets the reference for attribute dclTrDescriptionText.
	 * @return the dclTrDescriptionText attribute reference
	 */
	public ElementaryRangeReference getDclTrDescriptionTextReference() {
		return dclTrDescriptionText.getReference();
	}

	/**
	 * Getter for dclTrDescriptionText attribute.
	 * @return dclTrDescriptionText attribute
	 */
	public String getDclTrDescriptionText() {
		return dclTrDescriptionText.getValue();
	}

	/**
	 * Setter for dclTrDescriptionText attribute.
	 * @param dclTrDescriptionText the new value of dclTrDescriptionText
	 */
	public void setDclTrDescriptionText(String dclTrDescriptionText) {
		this.dclTrDescriptionText.setValue(dclTrDescriptionText);
	}
}
