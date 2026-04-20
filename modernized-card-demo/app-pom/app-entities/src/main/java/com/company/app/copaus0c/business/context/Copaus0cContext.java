package com.company.app.copaus0c.business.context;
import com.company.app.copaus0c.business.model.AbendData;
import com.company.app.copaus0c.business.model.AccountRecord;
import com.company.app.copaus0c.business.model.CardRecord;
import com.company.app.copaus0c.business.model.CardXrefRecord;
import com.company.app.copaus0c.business.model.CarddemoCommarea;
import com.company.app.copaus0c.business.model.CcdaCommonMessages;
import com.company.app.copaus0c.business.model.CcdaScreenTitle;
import com.company.app.copaus0c.business.model.CustomerRecord;
import com.company.app.copaus0c.business.model.Dfhaid;
import com.company.app.copaus0c.business.model.Dfhbmsca;
import com.company.app.copaus0c.business.model.Dfhcommarea;
import com.company.app.copaus0c.business.model.Dfheiblk;
import com.company.app.copaus0c.business.model.DibMask;
import com.company.app.copaus0c.business.model.Group1;
import com.company.app.copaus0c.business.model.PendingAuthDetails;
import com.company.app.copaus0c.business.model.PendingAuthSummary;
import com.company.app.copaus0c.business.model.WsDateTime;
import com.company.app.copaus0c.business.model.WsImsVariables;
import com.company.app.copaus0c.business.model.WsSwitches;
import com.company.app.copaus0c.business.model.WsVariables;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import com.netfective.bluage.gapwalk.rt.utils.EntityUtils;
import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context Copaus0cContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'dibMask' field, <br>uml entity: com.company.app.copaus0c.business.model.DibMask
 * <br></p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.copaus0c.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'wsImsVariables' field, <br>uml entity: com.company.app.copaus0c.business.model.WsImsVariables
 * <br></p>
 * 
 * <p>About 'wsSwitches' field, <br>uml entity: com.company.app.copaus0c.business.model.WsSwitches
 * <br></p>
 * 
 * <p>About 'carddemoCommarea' field, <br>uml entity: com.company.app.copaus0c.business.model.CarddemoCommarea
 * <br></p>
 * 
 * <p>About 'group1' field, <br>uml entity: com.company.app.copaus0c.business.model.Group1
 * <br></p>
 * 
 * <p>About 'ccdaScreenTitle' field, <br>uml entity: com.company.app.copaus0c.business.model.CcdaScreenTitle
 * <br></p>
 * 
 * <p>About 'wsDateTime' field, <br>uml entity: com.company.app.copaus0c.business.model.WsDateTime
 * <br></p>
 * 
 * <p>About 'ccdaCommonMessages' field, <br>uml entity: com.company.app.copaus0c.business.model.CcdaCommonMessages
 * <br></p>
 * 
 * <p>About 'abendData' field, <br>uml entity: com.company.app.copaus0c.business.model.AbendData
 * <br></p>
 * 
 * <p>About 'accountRecord' field, <br>uml entity: com.company.app.copaus0c.business.model.AccountRecord
 * <br></p>
 * 
 * <p>About 'cardRecord' field, <br>uml entity: com.company.app.copaus0c.business.model.CardRecord
 * <br></p>
 * 
 * <p>About 'cardXrefRecord' field, <br>uml entity: com.company.app.copaus0c.business.model.CardXrefRecord
 * <br></p>
 * 
 * <p>About 'customerRecord' field, <br>uml entity: com.company.app.copaus0c.business.model.CustomerRecord
 * <br></p>
 * 
 * <p>About 'pendingAuthSummary' field, <br>uml entity: com.company.app.copaus0c.business.model.PendingAuthSummary
 * <br></p>
 * 
 * <p>About 'pendingAuthDetails' field, <br>uml entity: com.company.app.copaus0c.business.model.PendingAuthDetails
 * <br></p>
 * 
 * <p>About 'dfhaid' field, <br>uml entity: com.company.app.copaus0c.business.model.Dfhaid
 * <br></p>
 * 
 * <p>About 'dfhbmsca' field, <br>uml entity: com.company.app.copaus0c.business.model.Dfhbmsca
 * <br></p>
 * 
 * <p>About 'dfheiblk' field, <br>uml entity: com.company.app.copaus0c.business.model.Dfheiblk
 * <br></p>
 * 
 * <p>About 'dfhcommarea' field, <br>uml entity: com.company.app.copaus0c.business.model.Dfhcommarea
 * <br></p>
 * 
 */
@Component("com.company.app.copaus0c.business.context.Copaus0cContext")
@Lazy
@Scope("prototype")
public class Copaus0cContext extends JicsRuntimeContext {
	
	private DibMask dibMask;
	private WsVariables wsVariables;
	private WsImsVariables wsImsVariables;
	private WsSwitches wsSwitches;
	private CarddemoCommarea carddemoCommarea;
	private Group1 group1;
	private CcdaScreenTitle ccdaScreenTitle;
	private WsDateTime wsDateTime;
	private CcdaCommonMessages ccdaCommonMessages;
	private AbendData abendData;
	private AccountRecord accountRecord;
	private CardRecord cardRecord;
	private CardXrefRecord cardXrefRecord;
	private CustomerRecord customerRecord;
	private PendingAuthSummary pendingAuthSummary;
	private PendingAuthDetails pendingAuthDetails;
	private Dfhaid dfhaid;
	private Dfhbmsca dfhbmsca;
	private Dfheiblk dfheiblk;
	private Dfhcommarea dfhcommarea;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public Copaus0cContext (@Qualifier("Copaus0cContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
	}
	
	/**
	 * Add count holders:
	 * 
	 * Once all entities/files have been initialized, bind the
	 * elementary references that act as count holder for 
	 * variable size arrays.
	 */
	@PostConstruct
	public void addCountHolders(){
		dfhcommarea.setLkCommareaCountHolder(dfheiblk.getEibcalenReference());
	}
	

	/**
	 * Getter for dibMask.
	 * @return the dibMask
	 */
	public DibMask getDibMask() {
		return this.dibMask;
	}

	/**
	 * Setter for dibMask.
	 * @param reference the new value for dibMask
	 */
	public void setDibMask(RangeReference reference) {
		this.dibMask.setBytes(reference.getBytes());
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
	 * Getter for wsSwitches.
	 * @return the wsSwitches
	 */
	public WsSwitches getWsSwitches() {
		return this.wsSwitches;
	}

	/**
	 * Setter for wsSwitches.
	 * @param reference the new value for wsSwitches
	 */
	public void setWsSwitches(RangeReference reference) {
		this.wsSwitches.setBytes(reference.getBytes());
	}

	/**
	 * Getter for carddemoCommarea.
	 * @return the carddemoCommarea
	 */
	public CarddemoCommarea getCarddemoCommarea() {
		return this.carddemoCommarea;
	}

	/**
	 * Setter for carddemoCommarea.
	 * @param reference the new value for carddemoCommarea
	 */
	public void setCarddemoCommarea(RangeReference reference) {
		this.carddemoCommarea.setBytes(reference.getBytes());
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
	 * Getter for ccdaScreenTitle.
	 * @return the ccdaScreenTitle
	 */
	public CcdaScreenTitle getCcdaScreenTitle() {
		return this.ccdaScreenTitle;
	}

	/**
	 * Setter for ccdaScreenTitle.
	 * @param reference the new value for ccdaScreenTitle
	 */
	public void setCcdaScreenTitle(RangeReference reference) {
		this.ccdaScreenTitle.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsDateTime.
	 * @return the wsDateTime
	 */
	public WsDateTime getWsDateTime() {
		return this.wsDateTime;
	}

	/**
	 * Setter for wsDateTime.
	 * @param reference the new value for wsDateTime
	 */
	public void setWsDateTime(RangeReference reference) {
		this.wsDateTime.setBytes(reference.getBytes());
	}

	/**
	 * Getter for ccdaCommonMessages.
	 * @return the ccdaCommonMessages
	 */
	public CcdaCommonMessages getCcdaCommonMessages() {
		return this.ccdaCommonMessages;
	}

	/**
	 * Setter for ccdaCommonMessages.
	 * @param reference the new value for ccdaCommonMessages
	 */
	public void setCcdaCommonMessages(RangeReference reference) {
		this.ccdaCommonMessages.setBytes(reference.getBytes());
	}

	/**
	 * Getter for abendData.
	 * @return the abendData
	 */
	public AbendData getAbendData() {
		return this.abendData;
	}

	/**
	 * Setter for abendData.
	 * @param reference the new value for abendData
	 */
	public void setAbendData(RangeReference reference) {
		this.abendData.setBytes(reference.getBytes());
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
	 * Getter for dfhaid.
	 * @return the dfhaid
	 */
	public Dfhaid getDfhaid() {
		return this.dfhaid;
	}

	/**
	 * Setter for dfhaid.
	 * @param reference the new value for dfhaid
	 */
	public void setDfhaid(RangeReference reference) {
		this.dfhaid.setBytes(reference.getBytes());
	}

	/**
	 * Getter for dfhbmsca.
	 * @return the dfhbmsca
	 */
	public Dfhbmsca getDfhbmsca() {
		return this.dfhbmsca;
	}

	/**
	 * Setter for dfhbmsca.
	 * @param reference the new value for dfhbmsca
	 */
	public void setDfhbmsca(RangeReference reference) {
		this.dfhbmsca.setBytes(reference.getBytes());
	}

	/**
	 * Getter for dfheiblk.
	 * @return the dfheiblk
	 */
	public Dfheiblk getDfheiblk() {
		return this.dfheiblk;
	}

	/**
	 * Setter for dfheiblk.
	 * @param reference the new value for dfheiblk
	 */
	public void setDfheiblk(RangeReference reference) {
		this.dfheiblk.setBytes(reference.getBytes());
	}

	/**
	 * Getter for dfhcommarea.
	 * @return the dfhcommarea
	 */
	public Dfhcommarea getDfhcommarea() {
		return this.dfhcommarea;
	}

	/**
	 * Setter for dfhcommarea.
	 * @param reference the new value for dfhcommarea
	 */
	public void setDfhcommarea(RangeReference reference) {
		this.dfhcommarea.setBytes(reference.getBytes());
	}

	/**
	 * Getter for Jics Exec Interface Block.
	 * @return the Jics Exec Interface Block
	 */
	public Dfheiblk getJicsEiblk() {
		return this.dfheiblk;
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
		dibMask = new DibMask(configuration);
		wsVariables = new WsVariables(configuration);
		wsImsVariables = new WsImsVariables(configuration);
		wsSwitches = new WsSwitches(configuration);
		carddemoCommarea = new CarddemoCommarea(configuration);
		group1 = new Group1(configuration);
		ccdaScreenTitle = new CcdaScreenTitle(configuration);
		wsDateTime = new WsDateTime(configuration);
		ccdaCommonMessages = new CcdaCommonMessages(configuration);
		abendData = new AbendData(configuration);
		accountRecord = new AccountRecord(configuration);
		cardRecord = new CardRecord(configuration);
		cardXrefRecord = new CardXrefRecord(configuration);
		customerRecord = new CustomerRecord(configuration);
		pendingAuthSummary = new PendingAuthSummary(configuration);
		pendingAuthDetails = new PendingAuthDetails(configuration);
		dfhaid = new Dfhaid(configuration);
		dfhbmsca = new Dfhbmsca(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		dfheiblk = new Dfheiblk(configuration, EntityUtils.getUnlinkedRecord());
		dfhcommarea = new Dfhcommarea(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(dibMask, wsVariables, wsImsVariables, wsSwitches, carddemoCommarea, group1, ccdaScreenTitle, wsDateTime, ccdaCommonMessages, abendData, accountRecord, cardRecord, cardXrefRecord, customerRecord, pendingAuthSummary, pendingAuthDetails, dfhaid, dfhbmsca);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCopaus0cContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("Dfheiblk : [").append(dfheiblk.toString()).append("]\n");
		toSB.append("Dfhcommarea : [").append(dfhcommarea.toString()).append("]\n");
		return toSB.toString();
	}

}
