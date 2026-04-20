package com.company.app.paudbunl.business.context;
import com.company.app.paudbunl.business.model.ChildUnqualSsa;
import com.company.app.paudbunl.business.model.FuncCodes;
import com.company.app.paudbunl.business.model.Opfile1;
import com.company.app.paudbunl.business.model.Opfile2;
import com.company.app.paudbunl.business.model.Pautbpcb;
import com.company.app.paudbunl.business.model.PendingAuthDetails;
import com.company.app.paudbunl.business.model.PendingAuthSummary;
import com.company.app.paudbunl.business.model.PrmInfo;
import com.company.app.paudbunl.business.model.RootUnqualSsa;
import com.company.app.paudbunl.business.model.WsImsVariables;
import com.company.app.paudbunl.business.model.WsVariables;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.io.metadata.builder.SequentialFileDescriptionBuilder;
import com.netfective.bluage.gapwalk.rt.io.AccessMode;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import com.netfective.bluage.gapwalk.rt.shared.ExecutionContext;
import com.netfective.bluage.gapwalk.rt.utils.EntityUtils;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context PaudbunlContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'opfile1' file, <br>uml entity: com.company.app.paudbunl.business.model.Opfile1
 * <br></p>
 * 
 * <p>About 'opfile2' file, <br>uml entity: com.company.app.paudbunl.business.model.Opfile2
 * <br></p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.paudbunl.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'wsImsVariables' field, <br>uml entity: com.company.app.paudbunl.business.model.WsImsVariables
 * <br></p>
 * 
 * <p>About 'rootUnqualSsa' field, <br>uml entity: com.company.app.paudbunl.business.model.RootUnqualSsa
 * <br></p>
 * 
 * <p>About 'childUnqualSsa' field, <br>uml entity: com.company.app.paudbunl.business.model.ChildUnqualSsa
 * <br></p>
 * 
 * <p>About 'prmInfo' field, <br>uml entity: com.company.app.paudbunl.business.model.PrmInfo
 * <br></p>
 * 
 * <p>About 'funcCodes' field, <br>uml entity: com.company.app.paudbunl.business.model.FuncCodes
 * <br></p>
 * 
 * <p>About 'pendingAuthSummary' field, <br>uml entity: com.company.app.paudbunl.business.model.PendingAuthSummary
 * <br></p>
 * 
 * <p>About 'pendingAuthDetails' field, <br>uml entity: com.company.app.paudbunl.business.model.PendingAuthDetails
 * <br></p>
 * 
 * <p>About 'pautbpcb' field, <br>uml entity: com.company.app.paudbunl.business.model.Pautbpcb
 * <br></p>
 * 
 */
@Component("com.company.app.paudbunl.business.context.PaudbunlContext")
@Import({
	com.company.app.paudbunl.business.model.Opfile1.class
,	com.company.app.paudbunl.business.model.Opfile2.class
})
@Lazy
@Scope("prototype")
public class PaudbunlContext extends JicsRuntimeContext {

	@Autowired
	private Opfile1 opfile1;

	@Autowired
	private Opfile2 opfile2;

	private SequentialFile opfile1File;	

	private SequentialFile opfile2File;	
	
	private WsVariables wsVariables;
	private WsImsVariables wsImsVariables;
	private RootUnqualSsa rootUnqualSsa;
	private ChildUnqualSsa childUnqualSsa;
	private PrmInfo prmInfo;
	private FuncCodes funcCodes;
	private PendingAuthSummary pendingAuthSummary;
	private PendingAuthDetails pendingAuthDetails;
	private Pautbpcb pautbpcb;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public PaudbunlContext (@Qualifier("PaudbunlContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
	}
	
	

	/**
	 * Getter for the file opfile1.
	 * @return the opfile1
	 */
	public Opfile1 getOpfile1() {
		return this.opfile1;
	}
	
	/**
	 * Getter for the file handler opfile1File.
	 * @param executionContext the execution context
	 * @return the opfile1File
	 */
	public SequentialFile getOpfile1Handler(ExecutionContext executionContext) {
		
		if(this.opfile1File == null){
			this.opfile1File = executionContext.getFileProvider().getFile(
				"OUTFIL1",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getWsVariables().getWsOutfl1StatusReference())
					.accessMode(AccessMode.SEQUENTIAL)
					.build(),
				getConfiguration(), opfile1);
		}
		return this.opfile1File;	
	}

	/**
	 * Getter for the file opfile2.
	 * @return the opfile2
	 */
	public Opfile2 getOpfile2() {
		return this.opfile2;
	}
	
	/**
	 * Getter for the file handler opfile2File.
	 * @param executionContext the execution context
	 * @return the opfile2File
	 */
	public SequentialFile getOpfile2Handler(ExecutionContext executionContext) {
		
		if(this.opfile2File == null){
			this.opfile2File = executionContext.getFileProvider().getFile(
				"OUTFIL2",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getWsVariables().getWsOutfl2StatusReference())
					.accessMode(AccessMode.SEQUENTIAL)
					.build(),
				getConfiguration(), opfile2);
		}
		return this.opfile2File;	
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

	@Override 
	public void cleanUp(){
		if(this.opfile1File !=null && this.opfile1File.isOpen() && !this.opfile1File.isShared()) {
			this.opfile1File.close();
		}
		if(this.opfile1File !=null && !this.opfile1File.isShared()){
			this.opfile1File = null;
		}
		if(this.opfile2File !=null && this.opfile2File.isOpen() && !this.opfile2File.isShared()) {
			this.opfile2File.close();
		}
		if(this.opfile2File !=null && !this.opfile2File.isShared()){
			this.opfile2File = null;
		}
	}

	@Override
	protected void doReset() {
		cleanUp();
		this.opfile1.reset();
		this.opfile2.reset();
	    // reset the working
		recordEntities.stream().forEach(e -> e.reset());
	}

	
	private void initWorking(Configuration configuration) {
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
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(wsVariables, wsImsVariables, rootUnqualSsa, childUnqualSsa, prmInfo, funcCodes, pendingAuthSummary, pendingAuthDetails);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nPaudbunlContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("Pautbpcb : [").append(pautbpcb.toString()).append("]\n");
		return toSB.toString();
	}

}
