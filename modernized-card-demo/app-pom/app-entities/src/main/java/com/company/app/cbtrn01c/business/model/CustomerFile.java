package com.company.app.cbtrn01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file CustomerFile.
 * 
 * <p>About 'fdCustfileRec' field, <br>uml entity: com.company.app.cbtrn01c.business.model.FdCustfileRec
 * <br></p>
 * 
 */
@Component("com.company.app.cbtrn01c.business.model.CustomerFile")
@Lazy
@Scope("prototype")
public class CustomerFile extends RecordEntity {

	private final Group root = new Group(getData());
	private final Group fdCustfileRec = new Group(root);
	private final Elementary fdCustId = new Elementary(fdCustfileRec,new ZonedType(9, 0, false));
	private final Elementary fdCustData = new Elementary(fdCustfileRec,new AlphanumericType(491));
	 
	/**
	 * Instantiate a new CustomerFile.
	 * @param configuration the configuration
	 */
	public CustomerFile(@Qualifier("Cbtrn01cContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
	
	/**
	 * Gets the reference for attribute fdCustfileRec.
	 * @return the fdCustfileRec attribute reference
	 */
	public RangeReference getFdCustfileRecReference() {
		return fdCustfileRec.getReference();
	}	
				
	/**
	 * Setter for fdCustfileRec .
	 */
   	public void setFdCustfileRec(RangeReference reference) {
       	fdCustfileRec.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute fdCustId.
	 * @return the fdCustId attribute reference
	 */
	public ElementaryRangeReference getFdCustIdReference() {
		return fdCustId.getReference();
	}

	/**
	 * Getter for fdCustId attribute.
	 * @return fdCustId attribute
	 */
	public int getFdCustId() {
		return fdCustId.getValue();
	}

	/**
	 * Setter for fdCustId attribute.
	 * @param fdCustId the new value of fdCustId
	 */
	public void setFdCustId(int fdCustId) {
		this.fdCustId.setValue(fdCustId);
	}
	/**
	 * Gets the reference for attribute fdCustData.
	 * @return the fdCustData attribute reference
	 */
	public ElementaryRangeReference getFdCustDataReference() {
		return fdCustData.getReference();
	}

	/**
	 * Getter for fdCustData attribute.
	 * @return fdCustData attribute
	 */
	public String getFdCustData() {
		return fdCustData.getValue();
	}

	/**
	 * Setter for fdCustData attribute.
	 * @param fdCustData the new value of fdCustData
	 */
	public void setFdCustData(String fdCustData) {
		this.fdCustData.setValue(fdCustData);
	}
}
