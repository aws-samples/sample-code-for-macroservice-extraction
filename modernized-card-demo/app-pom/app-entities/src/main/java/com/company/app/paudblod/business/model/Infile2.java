package com.company.app.paudblod.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file Infile2.
 * 
 * <p>About 'infil2Rec' field, <br>uml entity: com.company.app.paudblod.business.model.Infil2Rec
 * <br></p>
 * 
 */
@Component("com.company.app.paudblod.business.model.Infile2")
@Lazy
@Scope("prototype")
public class Infile2 extends RecordEntity {

	private final Group root = new Group(getData());
	private final Group infil2Rec = new Group(root);
	private final Elementary rootSegKey = new Elementary(infil2Rec,new PackedType(11, 0, false, false, true));
	private final Elementary childSegRec = new Elementary(infil2Rec,new AlphanumericType(200));
	 
	/**
	 * Instantiate a new Infile2.
	 * @param configuration the configuration
	 */
	public Infile2(@Qualifier("PaudblodContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
	
	/**
	 * Gets the reference for attribute infil2Rec.
	 * @return the infil2Rec attribute reference
	 */
	public RangeReference getInfil2RecReference() {
		return infil2Rec.getReference();
	}	
				
	/**
	 * Setter for infil2Rec .
	 */
   	public void setInfil2Rec(RangeReference reference) {
       	infil2Rec.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute rootSegKey.
	 * @return the rootSegKey attribute reference
	 */
	public ElementaryRangeReference getRootSegKeyReference() {
		return rootSegKey.getReference();
	}

	/**
	 * Getter for rootSegKey attribute.
	 * @return rootSegKey attribute
	 */
	public long getRootSegKey() {
		return rootSegKey.getValue();
	}

	/**
	 * Setter for rootSegKey attribute.
	 * @param rootSegKey the new value of rootSegKey
	 */
	public void setRootSegKey(long rootSegKey) {
		this.rootSegKey.setValue(rootSegKey);
	}
	/**
	 * Gets the reference for attribute childSegRec.
	 * @return the childSegRec attribute reference
	 */
	public ElementaryRangeReference getChildSegRecReference() {
		return childSegRec.getReference();
	}

	/**
	 * Getter for childSegRec attribute.
	 * @return childSegRec attribute
	 */
	public String getChildSegRec() {
		return childSegRec.getValue();
	}

	/**
	 * Setter for childSegRec attribute.
	 * @param childSegRec the new value of childSegRec
	 */
	public void setChildSegRec(String childSegRec) {
		this.childSegRec.setValue(childSegRec);
	}
}
