package com.company.app.cbtrn01c.business.context;
import com.company.app.cbtrn01c.business.model.Abcode;
import com.company.app.cbtrn01c.business.model.AccountFile;
import com.company.app.cbtrn01c.business.model.AccountRecord;
import com.company.app.cbtrn01c.business.model.AcctfileStatus;
import com.company.app.cbtrn01c.business.model.ApplResult;
import com.company.app.cbtrn01c.business.model.CardFile;
import com.company.app.cbtrn01c.business.model.CardRecord;
import com.company.app.cbtrn01c.business.model.CardXrefRecord;
import com.company.app.cbtrn01c.business.model.CardfileStatus;
import com.company.app.cbtrn01c.business.model.CustfileStatus;
import com.company.app.cbtrn01c.business.model.CustomerFile;
import com.company.app.cbtrn01c.business.model.CustomerRecord;
import com.company.app.cbtrn01c.business.model.DalytranFile;
import com.company.app.cbtrn01c.business.model.DalytranRecord;
import com.company.app.cbtrn01c.business.model.DalytranStatus;
import com.company.app.cbtrn01c.business.model.EndOfDailyTransFile;
import com.company.app.cbtrn01c.business.model.Group1;
import com.company.app.cbtrn01c.business.model.IoStatus;
import com.company.app.cbtrn01c.business.model.IoStatus04;
import com.company.app.cbtrn01c.business.model.Timing;
import com.company.app.cbtrn01c.business.model.TranRecord;
import com.company.app.cbtrn01c.business.model.TranfileStatus;
import com.company.app.cbtrn01c.business.model.TransactFile;
import com.company.app.cbtrn01c.business.model.WsMiscVariables;
import com.company.app.cbtrn01c.business.model.XrefFile;
import com.company.app.cbtrn01c.business.model.XreffileStatus;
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
 * Data simplifier context Cbtrn01cContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'dalytranFile' file, <br>uml entity: com.company.app.cbtrn01c.business.model.DalytranFile
 * <br></p>
 * 
 * <p>About 'customerFile' file, <br>uml entity: com.company.app.cbtrn01c.business.model.CustomerFile
 * <br></p>
 * 
 * <p>About 'xrefFile' file, <br>uml entity: com.company.app.cbtrn01c.business.model.XrefFile
 * <br></p>
 * 
 * <p>About 'cardFile' file, <br>uml entity: com.company.app.cbtrn01c.business.model.CardFile
 * <br></p>
 * 
 * <p>About 'accountFile' file, <br>uml entity: com.company.app.cbtrn01c.business.model.AccountFile
 * <br></p>
 * 
 * <p>About 'transactFile' file, <br>uml entity: com.company.app.cbtrn01c.business.model.TransactFile
 * <br></p>
 * 
 * <p>About 'dalytranRecord' field, <br>uml entity: com.company.app.cbtrn01c.business.model.DalytranRecord
 * <br></p>
 * 
 * <p>About 'dalytranStatus' field, <br>uml entity: com.company.app.cbtrn01c.business.model.DalytranStatus
 * <br></p>
 * 
 * <p>About 'customerRecord' field, <br>uml entity: com.company.app.cbtrn01c.business.model.CustomerRecord
 * <br></p>
 * 
 * <p>About 'custfileStatus' field, <br>uml entity: com.company.app.cbtrn01c.business.model.CustfileStatus
 * <br></p>
 * 
 * <p>About 'cardXrefRecord' field, <br>uml entity: com.company.app.cbtrn01c.business.model.CardXrefRecord
 * <br></p>
 * 
 * <p>About 'xreffileStatus' field, <br>uml entity: com.company.app.cbtrn01c.business.model.XreffileStatus
 * <br></p>
 * 
 * <p>About 'cardRecord' field, <br>uml entity: com.company.app.cbtrn01c.business.model.CardRecord
 * <br></p>
 * 
 * <p>About 'cardfileStatus' field, <br>uml entity: com.company.app.cbtrn01c.business.model.CardfileStatus
 * <br></p>
 * 
 * <p>About 'accountRecord' field, <br>uml entity: com.company.app.cbtrn01c.business.model.AccountRecord
 * <br></p>
 * 
 * <p>About 'acctfileStatus' field, <br>uml entity: com.company.app.cbtrn01c.business.model.AcctfileStatus
 * <br></p>
 * 
 * <p>About 'tranRecord' field, <br>uml entity: com.company.app.cbtrn01c.business.model.TranRecord
 * <br></p>
 * 
 * <p>About 'tranfileStatus' field, <br>uml entity: com.company.app.cbtrn01c.business.model.TranfileStatus
 * <br></p>
 * 
 * <p>About 'ioStatus' field, <br>uml entity: com.company.app.cbtrn01c.business.model.IoStatus
 * <br></p>
 * 
 * <p>About 'group1' field, <br>uml entity: com.company.app.cbtrn01c.business.model.Group1
 * <br></p>
 * 
 * <p>About 'ioStatus04' field, <br>uml entity: com.company.app.cbtrn01c.business.model.IoStatus04
 * <br></p>
 * 
 * <p>About 'applResult' field, <br>uml entity: com.company.app.cbtrn01c.business.model.ApplResult
 * <br></p>
 * 
 * <p>About 'endOfDailyTransFile' field, <br>uml entity: com.company.app.cbtrn01c.business.model.EndOfDailyTransFile
 * <br></p>
 * 
 * <p>About 'abcode' field, <br>uml entity: com.company.app.cbtrn01c.business.model.Abcode
 * <br></p>
 * 
 * <p>About 'timing' field, <br>uml entity: com.company.app.cbtrn01c.business.model.Timing
 * <br></p>
 * 
 * <p>About 'wsMiscVariables' field, <br>uml entity: com.company.app.cbtrn01c.business.model.WsMiscVariables
 * <br></p>
 * 
 */
@Component("com.company.app.cbtrn01c.business.context.Cbtrn01cContext")
@Import({
	com.company.app.cbtrn01c.business.model.DalytranFile.class
,	com.company.app.cbtrn01c.business.model.CustomerFile.class
,	com.company.app.cbtrn01c.business.model.XrefFile.class
,	com.company.app.cbtrn01c.business.model.CardFile.class
,	com.company.app.cbtrn01c.business.model.AccountFile.class
,	com.company.app.cbtrn01c.business.model.TransactFile.class
})
@Lazy
@Scope("prototype")
public class Cbtrn01cContext extends JicsRuntimeContext {

	@Autowired
	private DalytranFile dalytranFile;

	@Autowired
	private CustomerFile customerFile;

	@Autowired
	private XrefFile xrefFile;

	@Autowired
	private CardFile cardFile;

	@Autowired
	private AccountFile accountFile;

	@Autowired
	private TransactFile transactFile;

	private SequentialFile dalytranFileFile;	

	private IndexedFile customerFileFile;	

	private IndexedFile xrefFileFile;	

	private IndexedFile cardFileFile;	

	private IndexedFile accountFileFile;	

	private IndexedFile transactFileFile;	
	
	private DalytranRecord dalytranRecord;
	private DalytranStatus dalytranStatus;
	private CustomerRecord customerRecord;
	private CustfileStatus custfileStatus;
	private CardXrefRecord cardXrefRecord;
	private XreffileStatus xreffileStatus;
	private CardRecord cardRecord;
	private CardfileStatus cardfileStatus;
	private AccountRecord accountRecord;
	private AcctfileStatus acctfileStatus;
	private TranRecord tranRecord;
	private TranfileStatus tranfileStatus;
	private IoStatus ioStatus;
	private Group1 group1;
	private IoStatus04 ioStatus04;
	private ApplResult applResult;
	private EndOfDailyTransFile endOfDailyTransFile;
	private Abcode abcode;
	private Timing timing;
	private WsMiscVariables wsMiscVariables;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public Cbtrn01cContext (@Qualifier("Cbtrn01cContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		
		initRecordEntities();
	}
	
	

	/**
	 * Getter for the file dalytranFile.
	 * @return the dalytranFile
	 */
	public DalytranFile getDalytranFile() {
		return this.dalytranFile;
	}
	
	/**
	 * Getter for the file handler dalytranFileFile.
	 * @param executionContext the execution context
	 * @return the dalytranFileFile
	 */
	public SequentialFile getDalytranFileHandler(ExecutionContext executionContext) {
		
		if(this.dalytranFileFile == null){
			this.dalytranFileFile = executionContext.getFileProvider().getFile(
				"DALYTRAN",
				new SequentialFileDescriptionBuilder()
					.fileStatus(this.getDalytranStatus())
					.accessMode(AccessMode.SEQUENTIAL)
					.build(),
				getConfiguration(), dalytranFile);
		}
		return this.dalytranFileFile;	
	}

	/**
	 * Getter for the file customerFile.
	 * @return the customerFile
	 */
	public CustomerFile getCustomerFile() {
		return this.customerFile;
	}
	
	/**
	 * Getter for the file handler customerFileFile.
	 * @param executionContext the execution context
	 * @return the customerFileFile
	 */
	public IndexedFile getCustomerFileHandler(ExecutionContext executionContext) {
		
		if(this.customerFileFile == null){
			this.customerFileFile = executionContext.getFileProvider().getFile(
				"CUSTFILE",
				new IndexedFileDescriptionBuilder()
					.fileStatus(this.getCustfileStatus())
					.accessMode(AccessMode.RANDOM)
					.primaryKey(this.getCustomerFile().getFdCustIdReference())
					.build(),
				getConfiguration(), customerFile);
		}
		return this.customerFileFile;	
	}

	/**
	 * Getter for the file xrefFile.
	 * @return the xrefFile
	 */
	public XrefFile getXrefFile() {
		return this.xrefFile;
	}
	
	/**
	 * Getter for the file handler xrefFileFile.
	 * @param executionContext the execution context
	 * @return the xrefFileFile
	 */
	public IndexedFile getXrefFileHandler(ExecutionContext executionContext) {
		
		if(this.xrefFileFile == null){
			this.xrefFileFile = executionContext.getFileProvider().getFile(
				"XREFFILE",
				new IndexedFileDescriptionBuilder()
					.fileStatus(this.getXreffileStatus())
					.accessMode(AccessMode.RANDOM)
					.primaryKey(this.getXrefFile().getFdXrefCardNumReference())
					.build(),
				getConfiguration(), xrefFile);
		}
		return this.xrefFileFile;	
	}

	/**
	 * Getter for the file cardFile.
	 * @return the cardFile
	 */
	public CardFile getCardFile() {
		return this.cardFile;
	}
	
	/**
	 * Getter for the file handler cardFileFile.
	 * @param executionContext the execution context
	 * @return the cardFileFile
	 */
	public IndexedFile getCardFileHandler(ExecutionContext executionContext) {
		
		if(this.cardFileFile == null){
			this.cardFileFile = executionContext.getFileProvider().getFile(
				"CARDFILE",
				new IndexedFileDescriptionBuilder()
					.fileStatus(this.getCardfileStatus())
					.accessMode(AccessMode.RANDOM)
					.primaryKey(this.getCardFile().getFdCardNumReference())
					.build(),
				getConfiguration(), cardFile);
		}
		return this.cardFileFile;	
	}

	/**
	 * Getter for the file accountFile.
	 * @return the accountFile
	 */
	public AccountFile getAccountFile() {
		return this.accountFile;
	}
	
	/**
	 * Getter for the file handler accountFileFile.
	 * @param executionContext the execution context
	 * @return the accountFileFile
	 */
	public IndexedFile getAccountFileHandler(ExecutionContext executionContext) {
		
		if(this.accountFileFile == null){
			this.accountFileFile = executionContext.getFileProvider().getFile(
				"ACCTFILE",
				new IndexedFileDescriptionBuilder()
					.fileStatus(this.getAcctfileStatus())
					.accessMode(AccessMode.RANDOM)
					.primaryKey(this.getAccountFile().getFdAcctIdReference())
					.build(),
				getConfiguration(), accountFile);
		}
		return this.accountFileFile;	
	}

	/**
	 * Getter for the file transactFile.
	 * @return the transactFile
	 */
	public TransactFile getTransactFile() {
		return this.transactFile;
	}
	
	/**
	 * Getter for the file handler transactFileFile.
	 * @param executionContext the execution context
	 * @return the transactFileFile
	 */
	public IndexedFile getTransactFileHandler(ExecutionContext executionContext) {
		
		if(this.transactFileFile == null){
			this.transactFileFile = executionContext.getFileProvider().getFile(
				"TRANFILE",
				new IndexedFileDescriptionBuilder()
					.fileStatus(this.getTranfileStatus())
					.accessMode(AccessMode.RANDOM)
					.primaryKey(this.getTransactFile().getFdTransIdReference())
					.build(),
				getConfiguration(), transactFile);
		}
		return this.transactFileFile;	
	}

	/**
	 * Getter for dalytranRecord.
	 * @return the dalytranRecord
	 */
	public DalytranRecord getDalytranRecord() {
		return this.dalytranRecord;
	}

	/**
	 * Setter for dalytranRecord.
	 * @param reference the new value for dalytranRecord
	 */
	public void setDalytranRecord(RangeReference reference) {
		this.dalytranRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for dalytranStatus.
	 * @return the dalytranStatus
	 */
	public DalytranStatus getDalytranStatus() {
		return this.dalytranStatus;
	}

	/**
	 * Setter for dalytranStatus.
	 * @param reference the new value for dalytranStatus
	 */
	public void setDalytranStatus(RangeReference reference) {
		this.dalytranStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for customerRecord.
	 * @return the customerRecord
	 */
	public CustomerRecord getCustomerRecord() {
		return this.customerRecord;
	}

	/**
	 * Setter for customerRecord.
	 * @param reference the new value for customerRecord
	 */
	public void setCustomerRecord(RangeReference reference) {
		this.customerRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for custfileStatus.
	 * @return the custfileStatus
	 */
	public CustfileStatus getCustfileStatus() {
		return this.custfileStatus;
	}

	/**
	 * Setter for custfileStatus.
	 * @param reference the new value for custfileStatus
	 */
	public void setCustfileStatus(RangeReference reference) {
		this.custfileStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cardXrefRecord.
	 * @return the cardXrefRecord
	 */
	public CardXrefRecord getCardXrefRecord() {
		return this.cardXrefRecord;
	}

	/**
	 * Setter for cardXrefRecord.
	 * @param reference the new value for cardXrefRecord
	 */
	public void setCardXrefRecord(RangeReference reference) {
		this.cardXrefRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for xreffileStatus.
	 * @return the xreffileStatus
	 */
	public XreffileStatus getXreffileStatus() {
		return this.xreffileStatus;
	}

	/**
	 * Setter for xreffileStatus.
	 * @param reference the new value for xreffileStatus
	 */
	public void setXreffileStatus(RangeReference reference) {
		this.xreffileStatus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cardRecord.
	 * @return the cardRecord
	 */
	public CardRecord getCardRecord() {
		return this.cardRecord;
	}

	/**
	 * Setter for cardRecord.
	 * @param reference the new value for cardRecord
	 */
	public void setCardRecord(RangeReference reference) {
		this.cardRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cardfileStatus.
	 * @return the cardfileStatus
	 */
	public CardfileStatus getCardfileStatus() {
		return this.cardfileStatus;
	}

	/**
	 * Setter for cardfileStatus.
	 * @param reference the new value for cardfileStatus
	 */
	public void setCardfileStatus(RangeReference reference) {
		this.cardfileStatus.setBytes(reference.getBytes());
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
	 * Getter for tranRecord.
	 * @return the tranRecord
	 */
	public TranRecord getTranRecord() {
		return this.tranRecord;
	}

	/**
	 * Setter for tranRecord.
	 * @param reference the new value for tranRecord
	 */
	public void setTranRecord(RangeReference reference) {
		this.tranRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for tranfileStatus.
	 * @return the tranfileStatus
	 */
	public TranfileStatus getTranfileStatus() {
		return this.tranfileStatus;
	}

	/**
	 * Setter for tranfileStatus.
	 * @param reference the new value for tranfileStatus
	 */
	public void setTranfileStatus(RangeReference reference) {
		this.tranfileStatus.setBytes(reference.getBytes());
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
	 * Getter for endOfDailyTransFile.
	 * @return the endOfDailyTransFile
	 */
	public EndOfDailyTransFile getEndOfDailyTransFile() {
		return this.endOfDailyTransFile;
	}

	/**
	 * Setter for endOfDailyTransFile.
	 * @param reference the new value for endOfDailyTransFile
	 */
	public void setEndOfDailyTransFile(RangeReference reference) {
		this.endOfDailyTransFile.setBytes(reference.getBytes());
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
	 * Getter for wsMiscVariables.
	 * @return the wsMiscVariables
	 */
	public WsMiscVariables getWsMiscVariables() {
		return this.wsMiscVariables;
	}

	/**
	 * Setter for wsMiscVariables.
	 * @param reference the new value for wsMiscVariables
	 */
	public void setWsMiscVariables(RangeReference reference) {
		this.wsMiscVariables.setBytes(reference.getBytes());
	}

	@Override 
	public void cleanUp(){
		if(this.dalytranFileFile !=null && this.dalytranFileFile.isOpen() && !this.dalytranFileFile.isShared()) {
			this.dalytranFileFile.close();
		}
		if(this.dalytranFileFile !=null && !this.dalytranFileFile.isShared()){
			this.dalytranFileFile = null;
		}
		if(this.customerFileFile !=null && this.customerFileFile.isOpen() && !this.customerFileFile.isShared()) {
			this.customerFileFile.close();
		}
		if(this.customerFileFile !=null && !this.customerFileFile.isShared()){
			this.customerFileFile = null;
		}
		if(this.xrefFileFile !=null && this.xrefFileFile.isOpen() && !this.xrefFileFile.isShared()) {
			this.xrefFileFile.close();
		}
		if(this.xrefFileFile !=null && !this.xrefFileFile.isShared()){
			this.xrefFileFile = null;
		}
		if(this.cardFileFile !=null && this.cardFileFile.isOpen() && !this.cardFileFile.isShared()) {
			this.cardFileFile.close();
		}
		if(this.cardFileFile !=null && !this.cardFileFile.isShared()){
			this.cardFileFile = null;
		}
		if(this.accountFileFile !=null && this.accountFileFile.isOpen() && !this.accountFileFile.isShared()) {
			this.accountFileFile.close();
		}
		if(this.accountFileFile !=null && !this.accountFileFile.isShared()){
			this.accountFileFile = null;
		}
		if(this.transactFileFile !=null && this.transactFileFile.isOpen() && !this.transactFileFile.isShared()) {
			this.transactFileFile.close();
		}
		if(this.transactFileFile !=null && !this.transactFileFile.isShared()){
			this.transactFileFile = null;
		}
	}

	@Override
	protected void doReset() {
		cleanUp();
		this.dalytranFile.reset();
		this.customerFile.reset();
		this.xrefFile.reset();
		this.cardFile.reset();
		this.accountFile.reset();
		this.transactFile.reset();
	    // reset the working
		recordEntities.stream().forEach(e -> e.reset());
	}

	
	private void initWorking(Configuration configuration) {
		dalytranRecord = new DalytranRecord(configuration);
		dalytranStatus = new DalytranStatus(configuration);
		customerRecord = new CustomerRecord(configuration);
		custfileStatus = new CustfileStatus(configuration);
		cardXrefRecord = new CardXrefRecord(configuration);
		xreffileStatus = new XreffileStatus(configuration);
		cardRecord = new CardRecord(configuration);
		cardfileStatus = new CardfileStatus(configuration);
		accountRecord = new AccountRecord(configuration);
		acctfileStatus = new AcctfileStatus(configuration);
		tranRecord = new TranRecord(configuration);
		tranfileStatus = new TranfileStatus(configuration);
		ioStatus = new IoStatus(configuration);
		group1 = new Group1(configuration);
		ioStatus04 = new IoStatus04(configuration);
		applResult = new ApplResult(configuration);
		endOfDailyTransFile = new EndOfDailyTransFile(configuration);
		abcode = new Abcode(configuration);
		timing = new Timing(configuration);
		wsMiscVariables = new WsMiscVariables(configuration);
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(dalytranRecord, dalytranStatus, customerRecord, custfileStatus, cardXrefRecord, xreffileStatus, cardRecord, cardfileStatus, accountRecord, acctfileStatus, tranRecord, tranfileStatus, ioStatus, group1, ioStatus04, applResult, endOfDailyTransFile, abcode, timing, wsMiscVariables);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCbtrn01cContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		return toSB.toString();
	}

}
