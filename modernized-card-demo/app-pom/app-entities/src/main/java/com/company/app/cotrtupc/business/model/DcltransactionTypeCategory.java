package com.company.app.cotrtupc.business.model;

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
 * Data simplifier entity DcltransactionTypeCategory.
<pre>
 * 
 * Legacy Documentation:<br>
 *  ****************************************************************<br>
 *   COBOL DECLARATION FOR TABLE CARDDEMO.TRANSACTION_TYPE_CATEGORY *<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'dclTrcTypeCode' field, <br>
 *      *************************************************************<br>
 *                         TRC_TYPE_CODE<br></p>
 * 
 * <p>About 'dclTrcTypeCategory' field, <br>
 *      *************************************************************<br>
 *                         TRC_TYPE_CATEGORY<br></p>
 * 
 * <p>About 'dclTrcCatData' field, <br>uml entity: com.company.app.cotrtupc.business.model.DclTrcCatData
 * <br></p>
 * 
 * @see RecordEntity
 */
public class DcltransactionTypeCategory extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * *************************************************************
	 * TRC_TYPE_CODE
	 */
	private final Elementary dclTrcTypeCode = new Elementary(root,new AlphanumericType(2));
	
	/**
	 * *************************************************************
	 * TRC_TYPE_CATEGORY
	 */
	private final Elementary dclTrcTypeCategory = new Elementary(root,new AlphanumericType(4));
	
	/**
	 * *************************************************************
	 */
	private final Group dclTrcCatData = new Group(root);
	
	/**
	 * TRC_CAT_DATA LENGTH
	 */
	private final Elementary dclTrcCatDataLen = new Elementary(dclTrcCatData,new BinaryType(4, 0, "STD", false, false, true));
	
	/**
	 * TRC_CAT_DATA
	 */
	private final Elementary dclTrcCatDataText = new Elementary(dclTrcCatData,new AlphanumericType(50));
	
	/**
	 * Instantiate a new DcltransactionTypeCategory with a default record.
	 * @param configuration the configuration
	 */
	public DcltransactionTypeCategory(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new DcltransactionTypeCategory bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public DcltransactionTypeCategory(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute dclTrcTypeCode.
	 * @return the dclTrcTypeCode attribute reference
	 */
	public ElementaryRangeReference getDclTrcTypeCodeReference() {
		return dclTrcTypeCode.getReference();
	}

	/**
	 * Getter for dclTrcTypeCode attribute.
	 * @return dclTrcTypeCode attribute
	 */
	public String getDclTrcTypeCode() {
		return dclTrcTypeCode.getValue();
	}

	/**
	 * Setter for dclTrcTypeCode attribute.
	 * @param dclTrcTypeCode the new value of dclTrcTypeCode
	 */
	public void setDclTrcTypeCode(String dclTrcTypeCode) {
		this.dclTrcTypeCode.setValue(dclTrcTypeCode);
	}
	/**
	 * Gets the reference for attribute dclTrcTypeCategory.
	 * @return the dclTrcTypeCategory attribute reference
	 */
	public ElementaryRangeReference getDclTrcTypeCategoryReference() {
		return dclTrcTypeCategory.getReference();
	}

	/**
	 * Getter for dclTrcTypeCategory attribute.
	 * @return dclTrcTypeCategory attribute
	 */
	public String getDclTrcTypeCategory() {
		return dclTrcTypeCategory.getValue();
	}

	/**
	 * Setter for dclTrcTypeCategory attribute.
	 * @param dclTrcTypeCategory the new value of dclTrcTypeCategory
	 */
	public void setDclTrcTypeCategory(String dclTrcTypeCategory) {
		this.dclTrcTypeCategory.setValue(dclTrcTypeCategory);
	}
	
	/**
	 * Gets the reference for attribute dclTrcCatData.
	 * @return the dclTrcCatData attribute reference
	 */
	public RangeReference getDclTrcCatDataReference() {
		return dclTrcCatData.getReference();
	}	
				
	/**
	 * Setter for dclTrcCatData .
	 */
   	public void setDclTrcCatData(RangeReference reference) {
       	dclTrcCatData.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute dclTrcCatDataLen.
	 * @return the dclTrcCatDataLen attribute reference
	 */
	public ElementaryRangeReference getDclTrcCatDataLenReference() {
		return dclTrcCatDataLen.getReference();
	}

	/**
	 * Getter for dclTrcCatDataLen attribute.
	 * @return dclTrcCatDataLen attribute
	 */
	public int getDclTrcCatDataLen() {
		return dclTrcCatDataLen.getValue();
	}

	/**
	 * Setter for dclTrcCatDataLen attribute.
	 * @param dclTrcCatDataLen the new value of dclTrcCatDataLen
	 */
	public void setDclTrcCatDataLen(int dclTrcCatDataLen) {
		this.dclTrcCatDataLen.setValue(dclTrcCatDataLen);
	}
	/**
	 * Gets the reference for attribute dclTrcCatDataText.
	 * @return the dclTrcCatDataText attribute reference
	 */
	public ElementaryRangeReference getDclTrcCatDataTextReference() {
		return dclTrcCatDataText.getReference();
	}

	/**
	 * Getter for dclTrcCatDataText attribute.
	 * @return dclTrcCatDataText attribute
	 */
	public String getDclTrcCatDataText() {
		return dclTrcCatDataText.getValue();
	}

	/**
	 * Setter for dclTrcCatDataText attribute.
	 * @param dclTrcCatDataText the new value of dclTrcCatDataText
	 */
	public void setDclTrcCatDataText(String dclTrcCatDataText) {
		this.dclTrcCatDataText.setValue(dclTrcCatDataText);
	}
}
