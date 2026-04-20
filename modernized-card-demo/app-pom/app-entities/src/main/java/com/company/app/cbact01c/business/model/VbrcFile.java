package com.company.app.cbact01c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file VbrcFile.
 * 
 * <p>About 'vbrRec' field, <br>uml entity: com.company.app.cbact01c.business.model.VbrRec
 * <br></p>
 * 
 */
@Component("com.company.app.cbact01c.business.model.VbrcFile")
@Lazy
@Scope("prototype")
public class VbrcFile extends RecordEntity {

	private final Group root = new Group(getData());
	private final Elementary vbrRec = new Elementary(root,new AlphanumericType(80));
	 
	/**
	 * Instantiate a new VbrcFile.
	 * @param configuration the configuration
	 */
	public VbrcFile(@Qualifier("Cbact01cContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
 
	/**
	 * Gets the reference for attribute vbrRec.
	 * @return the vbrRec attribute reference
	 */
	public ElementaryRangeReference getVbrRecReference() {
		return vbrRec.getReference();
	}

	/**
	 * Getter for vbrRec attribute.
	 * @return vbrRec attribute
	 */
	public String getVbrRec() {
		return vbrRec.getValue();
	}

	/**
	 * Setter for vbrRec attribute.
	 * @param vbrRec the new value of vbrRec
	 */
	public void setVbrRec(String vbrRec) {
		this.vbrRec.setValue(vbrRec);
	}
}
