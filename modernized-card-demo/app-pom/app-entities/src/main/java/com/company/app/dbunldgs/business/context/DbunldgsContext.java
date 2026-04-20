package com.company.app.dbunldgs.business.context;
import com.company.app.dbunldgs.business.model.ChildUnqualSsa;
import com.company.app.dbunldgs.business.model.FuncCodes;
import com.company.app.dbunldgs.business.model.Opfil1Rec;
import com.company.app.dbunldgs.business.model.Opfil2Rec;
import com.company.app.dbunldgs.business.model.Padflpcb;
import com.company.app.dbunldgs.business.model.Pasflpcb;
import com.company.app.dbunldgs.business.model.Pautbpcb;
import com.company.app.dbunldgs.business.model.PendingAuthDetails;
import com.company.app.dbunldgs.business.model.PendingAuthSummary;
import com.company.app.dbunldgs.business.model.PrmInfo;
import com.company.app.dbunldgs.business.model.RootUnqualSsa;
import com.company.app.dbunldgs.business.model.WsImsVariables;
import com.company.app.dbunldgs.business.model.WsVariables;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import com.netfective.bluage.gapwalk.rt.utils.EntityUtils;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context DbunldgsContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'opfil1Rec' field, <br>uml entity: com.company.app.dbunldgs.business.model.Opfil1Rec
 * <br></p>
 * 
 * <p>About 'opfil2Rec' field, <br>uml entity: com.company.app.dbunldgs.business.model.Opfil2Rec
 * <br></p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.dbunldgs.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'wsImsVariables' field, <br>uml entity: com.company.app.dbunldgs.business.model.WsImsVariables
 * <br></p>
 * 
 * <p>About 'rootUnqualSsa' field, <br>uml entity: com.company.app.dbunldgs.business.model.RootUnqualSsa
 * <br></p>
 * 
 * <p>About 'childUnqualSsa' field, <br>uml entity: com.company.app.dbunldgs.business.model.ChildUnqualSsa
 * <br></p>
 * 
 * <p>About 'prmInfo' field, <br>uml entity: com.company.app.dbunldgs.business.model.PrmInfo
 * <br></p>
 * 
 * <p>About 'funcCodes' field, <br>uml entity: com.company.app.dbunldgs.business.model.FuncCodes
 * <br></p>
 * 
 * <p>About 'pendingAuthSummary' field, <br>uml entity: com.company.app.dbunldgs.business.model.PendingAuthSummary
 * <br></p>
 * 
 * <p>About 'pendingAuthDetails' field, <br>uml entity: com.company.app.dbunldgs.business.model.PendingAuthDetails
 * <br></p>
 * 
 * <p>About 'pautbpcb' field, <br>uml entity: com.company.app.dbunldgs.business.model.Pautbpcb
 * <br></p>
 * 
 * <p>About 'pasflpcb' field, <br>uml entity: com.company.app.dbunldgs.business.model.Pasflpcb
 * <br></p>
 * 
 * <p>About 'padflpcb' field, <br>uml entity: com.company.app.dbunldgs.business.model.Padflpcb
 * <br></p>
 * 
 */
@Component("com.company.app.dbunldgs.business.context.DbunldgsContext")
@Lazy
@Scope("prototype")
public class DbunldgsContext extends JicsRuntimeContext {
	
	private Opfil1Rec opfil1Rec;
	private Opfil2Rec opfil2Rec;
	private WsVariables wsVariables;
	private WsImsVariables wsImsVariables;
	private RootUnqualSsa rootUnqualSsa;
	private ChildUnqualSsa childUnqualSsa;
	private PrmInfo prmInfo;
	private FuncCodes funcCodes;
	private PendingAuthSummary pendingAuthSummary;
	private PendingAuthDetails pendingAuthDetails;
	private Pautbpcb pautbpcb;
	private Pasflpcb pasflpcb;
	private Padflpcb padflpcb;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public DbunldgsContext (@Qualifier("DbunldgsContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
	}
	
	

	/**
	 * Getter for opfil1Rec.
	 * @return the opfil1Rec
	 */
	public Opfil1Rec getOpfil1Rec() {
		return this.opfil1Rec;
	}

	/**
	 * Setter for opfil1Rec.
	 * @param reference the new value for opfil1Rec
	 */
	public void setOpfil1Rec(RangeReference reference) {
		this.opfil1Rec.setBytes(reference.getBytes());
	}

	/**
	 * Getter for opfil2Rec.
	 * @return the opfil2Rec
	 */
	public Opfil2Rec getOpfil2Rec() {
		return this.opfil2Rec;
	}

	/**
	 * Setter for opfil2Rec.
	 * @param reference the new value for opfil2Rec
	 */
	public void setOpfil2Rec(RangeReference reference) {
		this.opfil2Rec.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsVariables.
	 * @return the wsVariables
	 */
	public WsVariables getWsVariables() {
		return this.wsVariables;
	}

	/**
	 * Setter for wsVariables.
	 * @param reference the new value for wsVariables
	 */
	public void setWsVariables(RangeReference reference) {
		this.wsVariables.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsImsVariables.
	 * @return the wsImsVariables
	 */
	public WsImsVariables getWsImsVariables() {
		return this.wsImsVariables;
	}

	/**
	 * Setter for wsImsVariables.
	 * @param reference the new value for wsImsVariables
	 */
	public void setWsImsVariables(RangeReference reference) {
		this.wsImsVariables.setBytes(reference.getBytes());
	}

	/**
	 * Getter for rootUnqualSsa.
	 * @return the rootUnqualSsa
	 */
	public RootUnqualSsa getRootUnqualSsa() {
		return this.rootUnqualSsa;
	}

	/**
	 * Setter for rootUnqualSsa.
	 * @param reference the new value for rootUnqualSsa
	 */
	public void setRootUnqualSsa(RangeReference reference) {
		this.rootUnqualSsa.setBytes(reference.getBytes());
	}

	/**
	 * Getter for childUnqualSsa.
	 * @return the childUnqualSsa
	 */
	public ChildUnqualSsa getChildUnqualSsa() {
		return this.childUnqualSsa;
	}

	/**
	 * Setter for childUnqualSsa.
	 * @param reference the new value for childUnqualSsa
	 */
	public void setChildUnqualSsa(RangeReference reference) {
		this.childUnqualSsa.setBytes(reference.getBytes());
	}

	/**
	 * Getter for prmInfo.
	 * @return the prmInfo
	 */
	public PrmInfo getPrmInfo() {
		return this.prmInfo;
	}

	/**
	 * Setter for prmInfo.
	 * @param reference the new value for prmInfo
	 */
	public void setPrmInfo(RangeReference reference) {
		this.prmInfo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for funcCodes.
	 * @return the funcCodes
	 */
	public FuncCodes getFuncCodes() {
		return this.funcCodes;
	}

	/**
	 * Setter for funcCodes.
	 * @param reference the new value for funcCodes
	 */
	public void setFuncCodes(RangeReference reference) {
		this.funcCodes.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pendingAuthSummary.
	 * @return the pendingAuthSummary
	 */
	public PendingAuthSummary getPendingAuthSummary() {
		return this.pendingAuthSummary;
	}

	/**
	 * Setter for pendingAuthSummary.
	 * @param reference the new value for pendingAuthSummary
	 */
	public void setPendingAuthSummary(RangeReference reference) {
		this.pendingAuthSummary.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pendingAuthDetails.
	 * @return the pendingAuthDetails
	 */
	public PendingAuthDetails getPendingAuthDetails() {
		return this.pendingAuthDetails;
	}

	/**
	 * Setter for pendingAuthDetails.
	 * @param reference the new value for pendingAuthDetails
	 */
	public void setPendingAuthDetails(RangeReference reference) {
		this.pendingAuthDetails.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pautbpcb.
	 * @return the pautbpcb
	 */
	public Pautbpcb getPautbpcb() {
		return this.pautbpcb;
	}

	/**
	 * Setter for pautbpcb.
	 * @param reference the new value for pautbpcb
	 */
	public void setPautbpcb(RangeReference reference) {
		this.pautbpcb.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pasflpcb.
	 * @return the pasflpcb
	 */
	public Pasflpcb getPasflpcb() {
		return this.pasflpcb;
	}

	/**
	 * Setter for pasflpcb.
	 * @param reference the new value for pasflpcb
	 */
	public void setPasflpcb(RangeReference reference) {
		this.pasflpcb.setBytes(reference.getBytes());
	}

	/**
	 * Getter for padflpcb.
	 * @return the padflpcb
	 */
	public Padflpcb getPadflpcb() {
		return this.padflpcb;
	}

	/**
	 * Setter for padflpcb.
	 * @param reference the new value for padflpcb
	 */
	public void setPadflpcb(RangeReference reference) {
		this.padflpcb.setBytes(reference.getBytes());
	}

	@Override 
	public void cleanUp(){
	}

	@Override
	protected void doReset() {
		cleanUp();
	    // reset the working
		recordEntities.stream().forEach(e -> e.reset());
	}

	
	private void initWorking(Configuration configuration) {
		opfil1Rec = new Opfil1Rec(configuration);
		opfil2Rec = new Opfil2Rec(configuration);
		wsVariables = new WsVariables(configuration);
		wsImsVariables = new WsImsVariables(configuration);
		rootUnqualSsa = new RootUnqualSsa(configuration);
		childUnqualSsa = new ChildUnqualSsa(configuration);
		prmInfo = new PrmInfo(configuration);
		funcCodes = new FuncCodes(configuration);
		pendingAuthSummary = new PendingAuthSummary(configuration);
		pendingAuthDetails = new PendingAuthDetails(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		pautbpcb = new Pautbpcb(configuration, EntityUtils.getUnlinkedRecord());
		pasflpcb = new Pasflpcb(configuration, EntityUtils.getUnlinkedRecord());
		padflpcb = new Padflpcb(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(opfil1Rec, opfil2Rec, wsVariables, wsImsVariables, rootUnqualSsa, childUnqualSsa, prmInfo, funcCodes, pendingAuthSummary, pendingAuthDetails);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nDbunldgsContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("Pautbpcb : [").append(pautbpcb.toString()).append("]\n");
		toSB.append("Pasflpcb : [").append(pasflpcb.toString()).append("]\n");
		toSB.append("Padflpcb : [").append(padflpcb.toString()).append("]\n");
		return toSB.toString();
	}

}
