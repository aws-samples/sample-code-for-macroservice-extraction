package com.company.app.cbact01c.business.context;
import com.company.app.cbact01c.business.model.Abcode;
import com.company.app.cbact01c.business.model.AccountRecord;
import com.company.app.cbact01c.business.model.AcctfileFile;
import com.company.app.cbact01c.business.model.AcctfileStatus;
import com.company.app.cbact01c.business.model.ApplResult;
import com.company.app.cbact01c.business.model.ArryFile;
import com.company.app.cbact01c.business.model.ArryfileStatus;
import com.company.app.cbact01c.business.model.CodatecnRec;
import com.company.app.cbact01c.business.model.EndOfFile;
import com.company.app.cbact01c.business.model.Group1;
import com.company.app.cbact01c.business.model.Group2;
import com.company.app.cbact01c.business.model.IoStatus;
import com.company.app.cbact01c.business.model.IoStatus04;
import com.company.app.cbact01c.business.model.OutFile;
import com.company.app.cbact01c.business.model.OutfileStatus;
import com.company.app.cbact01c.business.model.Timing;
import com.company.app.cbact01c.business.model.VbrcFile;
import com.company.app.cbact01c.business.model.VbrcRec1;
import com.company.app.cbact01c.business.model.VbrcRec2;
import com.company.app.cbact01c.business.model.VbrcfileStatus;
import com.company.app.cbact01c.business.model.WsRecdLen;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.io.metadata.builder.IndexedFileDescriptionBuilder;
import com.netfective.bluage.gapwalk.io.metadata.builder.SequentialFileDescriptionBuilder;
import com.netfective.bluage.gapwalk.rt.io.AccessMode;
import com.netfective.bluage.gapwalk.rt.io.IndexedFile;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import com.netfective.bluage.gapwalk.rt.shared.ExecutionContext;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context Cbact01cContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'acctfileFile' file, <br>uml entity: com.company.app.cbact01c.business.model.AcctfileFile
 * <br></p>
 * 
 * <p>About 'outFile' file, <br>uml entity: com.company.app.cbact01c.business.model.OutFile
 * <br></p>
 * 
 * <p>About 'arryFile' file, <br>uml entity: com.company.app.cbact01c.business.model.ArryFile
 * <br></p>
 * 
 * <p>About 'vbrcFile' file, <br>uml entity: com.company.app.cbact01c.business.model.VbrcFile
 * <br></p>
 * 
 * <p>About 'accountRecord' field, <br>uml entity: com.company.app.cbact01c.business.model.AccountRecord
 * <br></p>
 * 
 * <p>About 'codatecnRec' field, <br>uml entity: com.company.app.cbact01c.business.model.CodatecnRec
 * <br></p>
 * 
 * <p>About 'acctfileStatus' field, <br>uml entity: com.company.app.cbact01c.business.model.AcctfileStatus
 * <br></p>
 * 
 * <p>About 'outfileStatus' field, <br>uml entity: com.company.app.cbact01c.business.model.OutfileStatus
 * <br></p>
 * 
 * <p>About 'arryfileStatus' field, <br>uml entity: com.company.app.cbact01c.business.model.ArryfileStatus
 * <br></p>
 * 
 * <p>About 'vbrcfileStatus' field, <br>uml entity: com.company.app.cbact01c.business.model.VbrcfileStatus
 * <br></p>
 * 
 * <p>About 'ioStatus' field, <br>uml entity: com.company.app.cbact01c.business.model.IoStatus
 * <br></p>
 * 
 * <p>About 'group1' field, <br>uml entity: com.company.app.cbact01c.business.model.Group1
 * <br></p>
 * 
 * <p>About 'ioStatus04' field, <br>uml entity: com.company.app.cbact01c.business.model.IoStatus04
 * <br></p>
 * 
 * <p>About 'applResult' field, <br>uml entity: com.company.app.cbact01c.business.model.ApplResult
 * <br></p>
 * 
 * <p>About 'endOfFile' field, <br>uml entity: com.company.app.cbact01c.business.model.EndOfFile
 * <br></p>
 * 
 * <p>About 'abcode' field, <br>uml entity: com.company.app.cbact01c.business.model.Abcode
 * <br></p>
 * 
 * <p>About 'timing' field, <br>uml entity: com.company.app.cbact01c.business.model.Timing
 * <br></p>
 * 
 * <p>About 'wsRecdLen' field, <br>uml entity: com.company.app.cbact01c.business.model.WsRecdLen
 * <br></p>
 * 
 * <p>About 'vbrcRec1' field, <br>uml entity: com.company.app.cbact01c.business.model.VbrcRec1
 * <br></p>
 * 
 * <p>About 'vbrcRec2' field, <br>uml entity: com.company.app.cbact01c.business.model.VbrcRec2
 * <br></p>
 * 
 * <p>About 'group2' field, <br>uml entity: com.company.app.cbact01c.business.model.Group2
 * <br></p>
 * 
 */
@Component("com.company.app.cbact01c.business.context.Cbact01cContext")
@Import({
	com.company.app.cbact01c.business.model.AcctfileFile.class
,	com.company.app.cbact01c.business.model.OutFile.class
,	com.company.app.cbact01c.business.model.ArryFile.class
,	com.company.app.cbact01c.business.model.VbrcFile.class
})
@Lazy
@Scope("prototype")
public class Cbact01cContext extends JicsRuntimeContext {

	@Autowired
	private AcctfileFile acctfileFile;

	@Autowired
	private OutFile outFile;

	@Autowired
	private ArryFile arryFile;

	@Autowired
	private VbrcFile vbrcFile;

	private IndexedFile acctfileFileFile;	

	private SequentialFile outFileFile;	

	private SequentialFile arryFileFile;	

	private SequentialFile vbrcFileFile;	
	
	private AccountRecord accountRecord;
	private CodatecnRec codatecnRec;
	private AcctfileStatus acctfileStatus;
	private OutfileStatus outfileStatus;
	private ArryfileStatus arryfileStatus;
	private VbrcfileStatus vbrcfileStatus;
	private IoStatus ioStatus;
	private Group1 group1;
	private IoStatus04 ioStatus04;
	private ApplResult applResult;
	private EndOfFile endOfFile;
	private Abcode abcode;
	private Timing timing;
	private WsRecdLen wsRecdLen;
	private VbrcRec1 vbrcRec1;
	private VbrcRec2 vbrcRec2;
	private Group2 group2;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public Cbact01cContext (@Qualifier("Cbact01cContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		
		initRecordEntities();
	}
	
	

	/**
	 * Getter for the file acctfileFile.
	 * @return the acctfileFile
	 */
	public AcctfileFile getAcctfileFile() {
		return this.acctfileFile;
	}
	
	/**
	 * Getter for the file handler acctfileFileFile.
	 * @param executionContext the execution context
	 * @return the acctfileFileFile
	 */
	public IndexedFile getAcctfileFileHandler(ExecutionContext executionContext) {
		
		if(this.acctfileFileFile == null){
			this.acctfileFileFile = executionContext.getFileProvider().getFile(
				"ACCTFILE",
				new IndexedFileDescriptionBuilder()
					.fileStatus(this.getAcctfileStatus())
					.accessMode(AccessMode.SEQUENTIAL)
					.primaryKey(this.getAcctfileFile().getFdAcctIdReference())
					.build(),
				getConfiguration(), acctfileFile);
		}
		return this.acctfileFileFile;	
	}

	/**
	 * Getter for the file outFile.
	 * @return the outFile
	 */
	public OutFile getOutFile() {
		return this.outFile;
	}
	
	/**
	 * Getter for the file handler outFileFile.
	 * @param executionContext the execution context
	 * @return the outFileFile
	 */
	public SequentialFile getOutFileHandler(ExecutionContext executionContext) {
		
		if(this.outFileFile == null){
			this.outFileFile = executionContext.getFileProvider().getFile(
				"OUTFILE",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getOutfileStatus())
					.accessMode(AccessMode.SEQUENTIAL)
					.build(),
				getConfiguration(), outFile);
		}
		return this.outFileFile;	
	}

	/**
	 * Getter for the file arryFile.
	 * @return the arryFile
	 */
	public ArryFile getArryFile() {
		return this.arryFile;
	}
	
	/**
	 * Getter for the file handler arryFileFile.
	 * @param executionContext the execution context
	 * @return the arryFileFile
	 */
	public SequentialFile getArryFileHandler(ExecutionContext executionContext) {
		
		if(this.arryFileFile == null){
			this.arryFileFile = executionContext.getFileProvider().getFile(
				"ARRYFILE",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getArryfileStatus())
					.accessMode(AccessMode.SEQUENTIAL)
					.build(),
				getConfiguration(), arryFile);
		}
		return this.arryFileFile;	
	}

	/**
	 * Getter for the file vbrcFile.
	 * @return the vbrcFile
	 */
	public VbrcFile getVbrcFile() {
		return this.vbrcFile;
	}
	
	/**
	 * Getter for the file handler vbrcFileFile.
	 * @param executionContext the execution context
	 * @return the vbrcFileFile
	 */
	public SequentialFile getVbrcFileHandler(ExecutionContext executionContext) {
		
		if(this.vbrcFileFile == null){
			this.vbrcFileFile = executionContext.getFileProvider().getFile(
				"VBRCFILE",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getVbrcfileStatus())
					.dependingOnField(this.getWsRecdLen().getWsRecdLenReference())
					.accessMode(AccessMode.SEQUENTIAL)
					.maximumRecordSize(80)
					.minimumRecordSize(10)
					.build(),
				getConfiguration(), vbrcFile);
		}
		return this.vbrcFileFile;	
	}

	/**
	 * Getter for accountRecord.
	 * @return the accountRecord
	 */
	public AccountRecord getAccountRecord() {
		return this.accountRecord;
	}

	/**
	 * Setter for accountRecord.
	 * @param reference the new value for accountRecord
	 */
	public void setAccountRecord(RangeReference reference) {
		this.accountRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for codatecnRec.
	 * @return the codatecnRec
	 */
	public CodatecnRec getCodatecnRec() {
		return this.codatecnRec;
	}

	/**
	 * Setter for codatecnRec.
	 * @param reference the new value for codatecnRec
	 */
	public void setCodatecnRec(RangeReference reference) {
		this.codatecnRec.setBytes(reference.getBytes());
	}

	/**
	 * Getter for acctfileStatus.
	 * @return the acctfileStatus
	 */
	public AcctfileStatus getAcctfileStatus() {
		return this.acctfileStatus;
	}

	/**
	 * Setter for acctfileStatus.
	 * @param reference the new value for acctfileStatus
	 */
	public void setAcctfileStatus(RangeReference reference) {
		this.acctfileStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for outfileStatus.
	 * @return the outfileStatus
	 */
	public OutfileStatus getOutfileStatus() {
		return this.outfileStatus;
	}

	/**
	 * Setter for outfileStatus.
	 * @param reference the new value for outfileStatus
	 */
	public void setOutfileStatus(RangeReference reference) {
		this.outfileStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for arryfileStatus.
	 * @return the arryfileStatus
	 */
	public ArryfileStatus getArryfileStatus() {
		return this.arryfileStatus;
	}

	/**
	 * Setter for arryfileStatus.
	 * @param reference the new value for arryfileStatus
	 */
	public void setArryfileStatus(RangeReference reference) {
		this.arryfileStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for vbrcfileStatus.
	 * @return the vbrcfileStatus
	 */
	public VbrcfileStatus getVbrcfileStatus() {
		return this.vbrcfileStatus;
	}

	/**
	 * Setter for vbrcfileStatus.
	 * @param reference the new value for vbrcfileStatus
	 */
	public void setVbrcfileStatus(RangeReference reference) {
		this.vbrcfileStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for ioStatus.
	 * @return the ioStatus
	 */
	public IoStatus getIoStatus() {
		return this.ioStatus;
	}

	/**
	 * Setter for ioStatus.
	 * @param reference the new value for ioStatus
	 */
	public void setIoStatus(RangeReference reference) {
		this.ioStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for group1.
	 * @return the group1
	 */
	public Group1 getGroup1() {
		return this.group1;
	}

	/**
	 * Setter for group1.
	 * @param reference the new value for group1
	 */
	public void setGroup1(RangeReference reference) {
		this.group1.setBytes(reference.getBytes());
	}

	/**
	 * Getter for ioStatus04.
	 * @return the ioStatus04
	 */
	public IoStatus04 getIoStatus04() {
		return this.ioStatus04;
	}

	/**
	 * Setter for ioStatus04.
	 * @param reference the new value for ioStatus04
	 */
	public void setIoStatus04(RangeReference reference) {
		this.ioStatus04.setBytes(reference.getBytes());
	}

	/**
	 * Getter for applResult.
	 * @return the applResult
	 */
	public ApplResult getApplResult() {
		return this.applResult;
	}

	/**
	 * Setter for applResult.
	 * @param reference the new value for applResult
	 */
	public void setApplResult(RangeReference reference) {
		this.applResult.setBytes(reference.getBytes());
	}

	/**
	 * Getter for endOfFile.
	 * @return the endOfFile
	 */
	public EndOfFile getEndOfFile() {
		return this.endOfFile;
	}

	/**
	 * Setter for endOfFile.
	 * @param reference the new value for endOfFile
	 */
	public void setEndOfFile(RangeReference reference) {
		this.endOfFile.setBytes(reference.getBytes());
	}

	/**
	 * Getter for abcode.
	 * @return the abcode
	 */
	public Abcode getAbcode() {
		return this.abcode;
	}

	/**
	 * Setter for abcode.
	 * @param reference the new value for abcode
	 */
	public void setAbcode(RangeReference reference) {
		this.abcode.setBytes(reference.getBytes());
	}

	/**
	 * Getter for timing.
	 * @return the timing
	 */
	public Timing getTiming() {
		return this.timing;
	}

	/**
	 * Setter for timing.
	 * @param reference the new value for timing
	 */
	public void setTiming(RangeReference reference) {
		this.timing.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsRecdLen.
	 * @return the wsRecdLen
	 */
	public WsRecdLen getWsRecdLen() {
		return this.wsRecdLen;
	}

	/**
	 * Setter for wsRecdLen.
	 * @param reference the new value for wsRecdLen
	 */
	public void setWsRecdLen(RangeReference reference) {
		this.wsRecdLen.setBytes(reference.getBytes());
	}

	/**
	 * Getter for vbrcRec1.
	 * @return the vbrcRec1
	 */
	public VbrcRec1 getVbrcRec1() {
		return this.vbrcRec1;
	}

	/**
	 * Setter for vbrcRec1.
	 * @param reference the new value for vbrcRec1
	 */
	public void setVbrcRec1(RangeReference reference) {
		this.vbrcRec1.setBytes(reference.getBytes());
	}

	/**
	 * Getter for vbrcRec2.
	 * @return the vbrcRec2
	 */
	public VbrcRec2 getVbrcRec2() {
		return this.vbrcRec2;
	}

	/**
	 * Setter for vbrcRec2.
	 * @param reference the new value for vbrcRec2
	 */
	public void setVbrcRec2(RangeReference reference) {
		this.vbrcRec2.setBytes(reference.getBytes());
	}

	/**
	 * Getter for group2.
	 * @return the group2
	 */
	public Group2 getGroup2() {
		return this.group2;
	}

	/**
	 * Setter for group2.
	 * @param reference the new value for group2
	 */
	public void setGroup2(RangeReference reference) {
		this.group2.setBytes(reference.getBytes());
	}

	@Override 
	public void cleanUp(){
		if(this.acctfileFileFile !=null && this.acctfileFileFile.isOpen() && !this.acctfileFileFile.isShared()) {
			this.acctfileFileFile.close();
		}
		if(this.acctfileFileFile !=null && !this.acctfileFileFile.isShared()){
			this.acctfileFileFile = null;
		}
		if(this.outFileFile !=null && this.outFileFile.isOpen() && !this.outFileFile.isShared()) {
			this.outFileFile.close();
		}
		if(this.outFileFile !=null && !this.outFileFile.isShared()){
			this.outFileFile = null;
		}
		if(this.arryFileFile !=null && this.arryFileFile.isOpen() && !this.arryFileFile.isShared()) {
			this.arryFileFile.close();
		}
		if(this.arryFileFile !=null && !this.arryFileFile.isShared()){
			this.arryFileFile = null;
		}
		if(this.vbrcFileFile !=null && this.vbrcFileFile.isOpen() && !this.vbrcFileFile.isShared()) {
			this.vbrcFileFile.close();
		}
		if(this.vbrcFileFile !=null && !this.vbrcFileFile.isShared()){
			this.vbrcFileFile = null;
		}
	}

	@Override
	protected void doReset() {
		cleanUp();
		this.acctfileFile.reset();
		this.outFile.reset();
		this.arryFile.reset();
		this.vbrcFile.reset();
	    // reset the working
		recordEntities.stream().forEach(e -> e.reset());
	}

	
	private void initWorking(Configuration configuration) {
		accountRecord = new AccountRecord(configuration);
		codatecnRec = new CodatecnRec(configuration);
		acctfileStatus = new AcctfileStatus(configuration);
		outfileStatus = new OutfileStatus(configuration);
		arryfileStatus = new ArryfileStatus(configuration);
		vbrcfileStatus = new VbrcfileStatus(configuration);
		ioStatus = new IoStatus(configuration);
		group1 = new Group1(configuration);
		ioStatus04 = new IoStatus04(configuration);
		applResult = new ApplResult(configuration);
		endOfFile = new EndOfFile(configuration);
		abcode = new Abcode(configuration);
		timing = new Timing(configuration);
		wsRecdLen = new WsRecdLen(configuration);
		vbrcRec1 = new VbrcRec1(configuration);
		vbrcRec2 = new VbrcRec2(configuration);
		group2 = new Group2(configuration);
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(accountRecord, codatecnRec, acctfileStatus, outfileStatus, arryfileStatus, vbrcfileStatus, ioStatus, group1, ioStatus04, applResult, endOfFile, abcode, timing, wsRecdLen, vbrcRec1, vbrcRec2, group2);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCbact01cContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		return toSB.toString();
	}

}
