package com.company.app.paudblod.business.context;
import com.company.app.paudblod.business.model.ChildUnqualSsa;
import com.company.app.paudblod.business.model.FuncCodes;
import com.company.app.paudblod.business.model.Infile1;
import com.company.app.paudblod.business.model.Infile2;
import com.company.app.paudblod.business.model.IoPcbMask;
import com.company.app.paudblod.business.model.Pautbpcb;
import com.company.app.paudblod.business.model.PendingAuthDetails;
import com.company.app.paudblod.business.model.PendingAuthSummary;
import com.company.app.paudblod.business.model.PrmInfo;
import com.company.app.paudblod.business.model.RootQualSsa;
import com.company.app.paudblod.business.model.RootUnqualSsa;
import com.company.app.paudblod.business.model.WsImsVariables;
import com.company.app.paudblod.business.model.WsVariables;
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
 * Data simplifier context PaudblodContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'infile1' file, <br>uml entity: com.company.app.paudblod.business.model.Infile1
 * <br></p>
 * 
 * <p>About 'infile2' file, <br>uml entity: com.company.app.paudblod.business.model.Infile2
 * <br></p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.paudblod.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'wsImsVariables' field, <br>uml entity: com.company.app.paudblod.business.model.WsImsVariables
 * <br></p>
 * 
 * <p>About 'rootQualSsa' field, <br>uml entity: com.company.app.paudblod.business.model.RootQualSsa
 * <br></p>
 * 
 * <p>About 'rootUnqualSsa' field, <br>uml entity: com.company.app.paudblod.business.model.RootUnqualSsa
 * <br></p>
 * 
 * <p>About 'childUnqualSsa' field, <br>uml entity: com.company.app.paudblod.business.model.ChildUnqualSsa
 * <br></p>
 * 
 * <p>About 'prmInfo' field, <br>uml entity: com.company.app.paudblod.business.model.PrmInfo
 * <br></p>
 * 
 * <p>About 'funcCodes' field, <br>uml entity: com.company.app.paudblod.business.model.FuncCodes
 * <br></p>
 * 
 * <p>About 'pendingAuthSummary' field, <br>uml entity: com.company.app.paudblod.business.model.PendingAuthSummary
 * <br></p>
 * 
 * <p>About 'pendingAuthDetails' field, <br>uml entity: com.company.app.paudblod.business.model.PendingAuthDetails
 * <br></p>
 * 
 * <p>About 'ioPcbMask' field, <br>uml entity: com.company.app.paudblod.business.model.IoPcbMask
 * <br></p>
 * 
 * <p>About 'pautbpcb' field, <br>uml entity: com.company.app.paudblod.business.model.Pautbpcb
 * <br></p>
 * 
 */
@Component("com.company.app.paudblod.business.context.PaudblodContext")
@Import({
	com.company.app.paudblod.business.model.Infile1.class
,	com.company.app.paudblod.business.model.Infile2.class
})
@Lazy
@Scope("prototype")
public class PaudblodContext extends JicsRuntimeContext {

	@Autowired
	private Infile1 infile1;

	@Autowired
	private Infile2 infile2;

	private SequentialFile infile1File;	

	private SequentialFile infile2File;	
	
	private WsVariables wsVariables;
	private WsImsVariables wsImsVariables;
	private RootQualSsa rootQualSsa;
	private RootUnqualSsa rootUnqualSsa;
	private ChildUnqualSsa childUnqualSsa;
	private PrmInfo prmInfo;
	private FuncCodes funcCodes;
	private PendingAuthSummary pendingAuthSummary;
	private PendingAuthDetails pendingAuthDetails;
	private IoPcbMask ioPcbMask;
	private Pautbpcb pautbpcb;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public PaudblodContext (@Qualifier("PaudblodContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
	}
	
	

	/**
	 * Getter for the file infile1.
	 * @return the infile1
	 */
	public Infile1 getInfile1() {
		return this.infile1;
	}
	
	/**
	 * Getter for the file handler infile1File.
	 * @param executionContext the execution context
	 * @return the infile1File
	 */
	public SequentialFile getInfile1Handler(ExecutionContext executionContext) {
		
		if(this.infile1File == null){
			this.infile1File = executionContext.getFileProvider().getFile(
				"INFILE1",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getWsVariables().getWsInfil1StatusReference())
					.accessMode(AccessMode.SEQUENTIAL)
					.build(),
				getConfiguration(), infile1);
		}
		return this.infile1File;	
	}

	/**
	 * Getter for the file infile2.
	 * @return the infile2
	 */
	public Infile2 getInfile2() {
		return this.infile2;
	}
	
	/**
	 * Getter for the file handler infile2File.
	 * @param executionContext the execution context
	 * @return the infile2File
	 */
	public SequentialFile getInfile2Handler(ExecutionContext executionContext) {
		
		if(this.infile2File == null){
			this.infile2File = executionContext.getFileProvider().getFile(
				"INFILE2",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getWsVariables().getWsInfil2StatusReference())
					.accessMode(AccessMode.SEQUENTIAL)
					.build(),
				getConfiguration(), infile2);
		}
		return this.infile2File;	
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
	 * Getter for rootQualSsa.
	 * @return the rootQualSsa
	 */
	public RootQualSsa getRootQualSsa() {
		return this.rootQualSsa;
	}

	/**
	 * Setter for rootQualSsa.
	 * @param reference the new value for rootQualSsa
	 */
	public void setRootQualSsa(RangeReference reference) {
		this.rootQualSsa.setBytes(reference.getBytes());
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
	 * Getter for ioPcbMask.
	 * @return the ioPcbMask
	 */
	public IoPcbMask getIoPcbMask() {
		return this.ioPcbMask;
	}

	/**
	 * Setter for ioPcbMask.
	 * @param reference the new value for ioPcbMask
	 */
	public void setIoPcbMask(RangeReference reference) {
		this.ioPcbMask.setBytes(reference.getBytes());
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
		if(this.infile1File !=null && this.infile1File.isOpen() && !this.infile1File.isShared()) {
			this.infile1File.close();
		}
		if(this.infile1File !=null && !this.infile1File.isShared()){
			this.infile1File = null;
		}
		if(this.infile2File !=null && this.infile2File.isOpen() && !this.infile2File.isShared()) {
			this.infile2File.close();
		}
		if(this.infile2File !=null && !this.infile2File.isShared()){
			this.infile2File = null;
		}
	}

	@Override
	protected void doReset() {
		cleanUp();
		this.infile1.reset();
		this.infile2.reset();
	    // reset the working
		recordEntities.stream().forEach(e -> e.reset());
	}

	
	private void initWorking(Configuration configuration) {
		wsVariables = new WsVariables(configuration);
		wsImsVariables = new WsImsVariables(configuration);
		rootQualSsa = new RootQualSsa(configuration);
		rootUnqualSsa = new RootUnqualSsa(configuration);
		childUnqualSsa = new ChildUnqualSsa(configuration);
		prmInfo = new PrmInfo(configuration);
		funcCodes = new FuncCodes(configuration);
		pendingAuthSummary = new PendingAuthSummary(configuration);
		pendingAuthDetails = new PendingAuthDetails(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		ioPcbMask = new IoPcbMask(configuration, EntityUtils.getUnlinkedRecord());
		pautbpcb = new Pautbpcb(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(wsVariables, wsImsVariables, rootQualSsa, rootUnqualSsa, childUnqualSsa, prmInfo, funcCodes, pendingAuthSummary, pendingAuthDetails);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nPaudblodContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("IoPcbMask : [").append(ioPcbMask.toString()).append("]\n");
		toSB.append("Pautbpcb : [").append(pautbpcb.toString()).append("]\n");
		return toSB.toString();
	}

}
