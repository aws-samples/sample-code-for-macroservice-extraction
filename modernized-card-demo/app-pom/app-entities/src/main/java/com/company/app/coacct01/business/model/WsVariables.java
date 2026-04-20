package com.company.app.coacct01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsVariables.
 * 
 * <p>About 'litAcctfilename' field, <br>
 * </p>
 * 
 * <p>About 'wsRespCd' field, <br>
 * </p>
 * 
 * <p>About 'wsReasCd' field, <br>
 * </p>
 * 
 * <p>About 'wsXrefRid' field, <br>uml entity: com.company.app.coacct01.business.model.WsXrefRid
 * <br></p>
 * 
 * @see RecordEntity
 */
public class WsVariables extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary litAcctfilename = new Elementary(root,new AlphanumericType(8),"ACCTDAT ");
	private final Elementary wsRespCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsReasCd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Group wsXrefRid = new Group(root);
	private final Elementary wsCardRidCardnum = new Elementary(wsXrefRid,new AlphanumericType(16));
	private final Union union = new Union(wsXrefRid);
	private final Elementary wsCardRidCustId = new Elementary(union,new ZonedType(9, 0, false));
	private final Elementary wsCardRidCustIdX = new Elementary(union,new AlphanumericType(9));
	private final Union union1 = new Union(wsXrefRid);
	private final Elementary wsCardRidAcctId = new Elementary(union1,new ZonedType(11, 0, false));
	private final Elementary wsCardRidAcctIdX = new Elementary(union1,new AlphanumericType(11));
	
	/**
	 * Instantiate a new WsVariables with a default record.
	 * @param configuration the configuration
	 */
	public WsVariables(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsVariables bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsVariables(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute litAcctfilename.
	 * @return the litAcctfilename attribute reference
	 */
	public ElementaryRangeReference getLitAcctfilenameReference() {
		return litAcctfilename.getReference();
	}

	/**
	 * Getter for litAcctfilename attribute.
	 * @return litAcctfilename attribute
	 */
	public String getLitAcctfilename() {
		return litAcctfilename.getValue();
	}

	/**
	 * Setter for litAcctfilename attribute.
	 * @param litAcctfilename the new value of litAcctfilename
	 */
	public void setLitAcctfilename(String litAcctfilename) {
		this.litAcctfilename.setValue(litAcctfilename);
	}
	/**
	 * Gets the reference for attribute wsRespCd.
	 * @return the wsRespCd attribute reference
	 */
	public ElementaryRangeReference getWsRespCdReference() {
		return wsRespCd.getReference();
	}

	/**
	 * Getter for wsRespCd attribute.
	 * @return wsRespCd attribute
	 */
	public int getWsRespCd() {
		return wsRespCd.getValue();
	}

	/**
	 * Setter for wsRespCd attribute.
	 * @param wsRespCd the new value of wsRespCd
	 */
	public void setWsRespCd(int wsRespCd) {
		this.wsRespCd.setValue(wsRespCd);
	}
	/**
	 * Gets the reference for attribute wsReasCd.
	 * @return the wsReasCd attribute reference
	 */
	public ElementaryRangeReference getWsReasCdReference() {
		return wsReasCd.getReference();
	}

	/**
	 * Getter for wsReasCd attribute.
	 * @return wsReasCd attribute
	 */
	public int getWsReasCd() {
		return wsReasCd.getValue();
	}

	/**
	 * Setter for wsReasCd attribute.
	 * @param wsReasCd the new value of wsReasCd
	 */
	public void setWsReasCd(int wsReasCd) {
		this.wsReasCd.setValue(wsReasCd);
	}
	
	/**
	 * Gets the reference for attribute wsXrefRid.
	 * @return the wsXrefRid attribute reference
	 */
	public RangeReference getWsXrefRidReference() {
		return wsXrefRid.getReference();
	}	
				
	/**
	 * Setter for wsXrefRid .
	 */
   	public void setWsXrefRid(RangeReference reference) {
       	wsXrefRid.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsCardRidCardnum.
	 * @return the wsCardRidCardnum attribute reference
	 */
	public ElementaryRangeReference getWsCardRidCardnumReference() {
		return wsCardRidCardnum.getReference();
	}

	/**
	 * Getter for wsCardRidCardnum attribute.
	 * @return wsCardRidCardnum attribute
	 */
	public String getWsCardRidCardnum() {
		return wsCardRidCardnum.getValue();
	}

	/**
	 * Setter for wsCardRidCardnum attribute.
	 * @param wsCardRidCardnum the new value of wsCardRidCardnum
	 */
	public void setWsCardRidCardnum(String wsCardRidCardnum) {
		this.wsCardRidCardnum.setValue(wsCardRidCardnum);
	}
	/**
	 * Gets the reference for attribute wsCardRidCustId.
	 * @return the wsCardRidCustId attribute reference
	 */
	public ElementaryRangeReference getWsCardRidCustIdReference() {
		return wsCardRidCustId.getReference();
	}

	/**
	 * Getter for wsCardRidCustId attribute.
	 * @return wsCardRidCustId attribute
	 */
	public int getWsCardRidCustId() {
		return wsCardRidCustId.getValue();
	}

	/**
	 * Setter for wsCardRidCustId attribute.
	 * @param wsCardRidCustId the new value of wsCardRidCustId
	 */
	public void setWsCardRidCustId(int wsCardRidCustId) {
		this.wsCardRidCustId.setValue(wsCardRidCustId);
	}
	/**
	 * Gets the reference for attribute wsCardRidCustIdX.
	 * @return the wsCardRidCustIdX attribute reference
	 */
	public ElementaryRangeReference getWsCardRidCustIdXReference() {
		return wsCardRidCustIdX.getReference();
	}

	/**
	 * Getter for wsCardRidCustIdX attribute.
	 * @return wsCardRidCustIdX attribute
	 */
	public String getWsCardRidCustIdX() {
		return wsCardRidCustIdX.getValue();
	}

	/**
	 * Setter for wsCardRidCustIdX attribute.
	 * @param wsCardRidCustIdX the new value of wsCardRidCustIdX
	 */
	public void setWsCardRidCustIdX(String wsCardRidCustIdX) {
		this.wsCardRidCustIdX.setValue(wsCardRidCustIdX);
	}
	/**
	 * Gets the reference for attribute wsCardRidAcctId.
	 * @return the wsCardRidAcctId attribute reference
	 */
	public ElementaryRangeReference getWsCardRidAcctIdReference() {
		return wsCardRidAcctId.getReference();
	}

	/**
	 * Getter for wsCardRidAcctId attribute.
	 * @return wsCardRidAcctId attribute
	 */
	public long getWsCardRidAcctId() {
		return wsCardRidAcctId.getValue();
	}

	/**
	 * Setter for wsCardRidAcctId attribute.
	 * @param wsCardRidAcctId the new value of wsCardRidAcctId
	 */
	public void setWsCardRidAcctId(long wsCardRidAcctId) {
		this.wsCardRidAcctId.setValue(wsCardRidAcctId);
	}
	/**
	 * Gets the reference for attribute wsCardRidAcctIdX.
	 * @return the wsCardRidAcctIdX attribute reference
	 */
	public ElementaryRangeReference getWsCardRidAcctIdXReference() {
		return wsCardRidAcctIdX.getReference();
	}

	/**
	 * Getter for wsCardRidAcctIdX attribute.
	 * @return wsCardRidAcctIdX attribute
	 */
	public String getWsCardRidAcctIdX() {
		return wsCardRidAcctIdX.getValue();
	}

	/**
	 * Setter for wsCardRidAcctIdX attribute.
	 * @param wsCardRidAcctIdX the new value of wsCardRidAcctIdX
	 */
	public void setWsCardRidAcctIdX(String wsCardRidAcctIdX) {
		this.wsCardRidAcctIdX.setValue(wsCardRidAcctIdX);
	}
}
