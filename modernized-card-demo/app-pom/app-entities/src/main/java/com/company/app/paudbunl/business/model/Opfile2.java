package com.company.app.paudbunl.business.model;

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
 * Data simplifier file Opfile2.
 * 
 * <p>About 'opfil2Rec' field, <br>uml entity: com.company.app.paudbunl.business.model.Opfil2Rec
 * <br></p>
 * 
 */
@Component("com.company.app.paudbunl.business.model.Opfile2")
@Lazy
@Scope("prototype")
public class Opfile2 extends RecordEntity {

	private final Group root = new Group(getData());
	private final Group opfil2Rec = new Group(root);
	private final Elementary rootSegKey = new Elementary(opfil2Rec,new PackedType(11, 0, false, false, true));
	private final Elementary childSegRec = new Elementary(opfil2Rec,new AlphanumericType(200));
	 
	/**
	 * Instantiate a new Opfile2.
	 * @param configuration the configuration
	 */
	public Opfile2(@Qualifier("PaudbunlContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
	
	/**
	 * Gets the reference for attribute opfil2Rec.
	 * @return the opfil2Rec attribute reference
	 */
	public RangeReference getOpfil2RecReference() {
		return opfil2Rec.getReference();
	}	
				
	/**
	 * Setter for opfil2Rec .
	 */
   	public void setOpfil2Rec(RangeReference reference) {
       	opfil2Rec.getReference().setBytes(reference.getBytes());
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
