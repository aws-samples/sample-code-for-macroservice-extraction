package com.company.app.cotrtlic.business.context;
import com.company.app.cotrtlic.business.model.CardRecord;
import com.company.app.cotrtlic.business.model.CarddemoCommarea;
import com.company.app.cotrtlic.business.model.CcWorkAreas;
import com.company.app.cotrtlic.business.model.CcdaCommonMessages;
import com.company.app.cotrtlic.business.model.CcdaScreenTitle;
import com.company.app.cotrtlic.business.model.DcltransactionType;
import com.company.app.cotrtlic.business.model.Dfhaid;
import com.company.app.cotrtlic.business.model.Dfhbmsca;
import com.company.app.cotrtlic.business.model.Dfhcommarea;
import com.company.app.cotrtlic.business.model.Dfheiblk;
import com.company.app.cotrtlic.business.model.Group1;
import com.company.app.cotrtlic.business.model.LitAllAlphaFrom;
import com.company.app.cotrtlic.business.model.LitAllAlphanumFrom;
import com.company.app.cotrtlic.business.model.LitAllNumFrom;
import com.company.app.cotrtlic.business.model.LitAlphaSpacesTo;
import com.company.app.cotrtlic.business.model.LitAlphanumSpacesTo;
import com.company.app.cotrtlic.business.model.LitNumSpacesTo;
import com.company.app.cotrtlic.business.model.SecUserData;
import com.company.app.cotrtlic.business.model.Sqlca;
import com.company.app.cotrtlic.business.model.WsCommarea;
import com.company.app.cotrtlic.business.model.WsConstants;
import com.company.app.cotrtlic.business.model.WsDateTime;
import com.company.app.cotrtlic.business.model.WsMiscStorage;
import com.company.app.cotrtlic.business.model.WsThisProgcommarea;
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
 * Data simplifier context CotrtlicContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'wsConstants' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsConstants
 * <br></p>
 * 
 * <p>About 'litAllAlphaFrom' field, <br>uml entity: com.company.app.cotrtlic.business.model.LitAllAlphaFrom
 * <br></p>
 * 
 * <p>About 'litAllAlphanumFrom' field, <br>uml entity: com.company.app.cotrtlic.business.model.LitAllAlphanumFrom
 * <br></p>
 * 
 * <p>About 'litAllNumFrom' field, <br>uml entity: com.company.app.cotrtlic.business.model.LitAllNumFrom
 * <br></p>
 * 
 * <p>About 'litAlphaSpacesTo' field, <br>uml entity: com.company.app.cotrtlic.business.model.LitAlphaSpacesTo
 * <br></p>
 * 
 * <p>About 'litAlphanumSpacesTo' field, <br>uml entity: com.company.app.cotrtlic.business.model.LitAlphanumSpacesTo
 * <br></p>
 * 
 * <p>About 'litNumSpacesTo' field, <br>uml entity: com.company.app.cotrtlic.business.model.LitNumSpacesTo
 * <br></p>
 * 
 * <p>About 'wsMiscStorage' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsMiscStorage
 * <br></p>
 * 
 * <p>About 'ccWorkAreas' field, <br>uml entity: com.company.app.cotrtlic.business.model.CcWorkAreas
 * <br></p>
 * 
 * <p>About 'sqlca' field, <br>uml entity: com.company.app.cotrtlic.business.model.Sqlca
 * <br></p>
 * 
 * <p>About 'dcltransactionType' field, <br>uml entity: com.company.app.cotrtlic.business.model.DcltransactionType
 * <br></p>
 * 
 * <p>About 'carddemoCommarea' field, <br>uml entity: com.company.app.cotrtlic.business.model.CarddemoCommarea
 * <br></p>
 * 
 * <p>About 'wsThisProgcommarea' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsThisProgcommarea
 * <br></p>
 * 
 * <p>About 'wsCommarea' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsCommarea
 * <br></p>
 * 
 * <p>About 'dfhbmsca' field, <br>uml entity: com.company.app.cotrtlic.business.model.Dfhbmsca
 * <br></p>
 * 
 * <p>About 'dfhaid' field, <br>uml entity: com.company.app.cotrtlic.business.model.Dfhaid
 * <br></p>
 * 
 * <p>About 'ccdaScreenTitle' field, <br>uml entity: com.company.app.cotrtlic.business.model.CcdaScreenTitle
 * <br></p>
 * 
 * <p>About 'group1' field, <br>uml entity: com.company.app.cotrtlic.business.model.Group1
 * <br></p>
 * 
 * <p>About 'wsDateTime' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsDateTime
 * <br></p>
 * 
 * <p>About 'ccdaCommonMessages' field, <br>uml entity: com.company.app.cotrtlic.business.model.CcdaCommonMessages
 * <br></p>
 * 
 * <p>About 'secUserData' field, <br>uml entity: com.company.app.cotrtlic.business.model.SecUserData
 * <br></p>
 * 
 * <p>About 'cardRecord' field, <br>uml entity: com.company.app.cotrtlic.business.model.CardRecord
 * <br></p>
 * 
 * <p>About 'dfheiblk' field, <br>uml entity: com.company.app.cotrtlic.business.model.Dfheiblk
 * <br></p>
 * 
 * <p>About 'dfhcommarea' field, <br>uml entity: com.company.app.cotrtlic.business.model.Dfhcommarea
 * <br></p>
 * 
 */
@Component("com.company.app.cotrtlic.business.context.CotrtlicContext")
@Lazy
@Scope("prototype")
public class CotrtlicContext extends JicsRuntimeContext {
	
	private WsConstants wsConstants;
	private LitAllAlphaFrom litAllAlphaFrom;
	private LitAllAlphanumFrom litAllAlphanumFrom;
	private LitAllNumFrom litAllNumFrom;
	private LitAlphaSpacesTo litAlphaSpacesTo;
	private LitAlphanumSpacesTo litAlphanumSpacesTo;
	private LitNumSpacesTo litNumSpacesTo;
	private WsMiscStorage wsMiscStorage;
	private CcWorkAreas ccWorkAreas;
	private Sqlca sqlca;
	private DcltransactionType dcltransactionType;
	private CarddemoCommarea carddemoCommarea;
	private WsThisProgcommarea wsThisProgcommarea;
	private WsCommarea wsCommarea;
	private Dfhbmsca dfhbmsca;
	private Dfhaid dfhaid;
	private CcdaScreenTitle ccdaScreenTitle;
	private Group1 group1;
	private WsDateTime wsDateTime;
	private CcdaCommonMessages ccdaCommonMessages;
	private SecUserData secUserData;
	private CardRecord cardRecord;
	private Dfheiblk dfheiblk;
	private Dfhcommarea dfhcommarea;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public CotrtlicContext (@Qualifier("CotrtlicContextConfiguration") Configuration configuration) {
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
		dfhcommarea.setTableCountHolder(dfheiblk.getEibcalenReference());
	}
	

	/**
	 * Getter for wsConstants.
	 * @return the wsConstants
	 */
	public WsConstants getWsConstants() {
		return this.wsConstants;
	}

	/**
	 * Setter for wsConstants.
	 * @param reference the new value for wsConstants
	 */
	public void setWsConstants(RangeReference reference) {
		this.wsConstants.setBytes(reference.getBytes());
	}

	/**
	 * Getter for litAllAlphaFrom.
	 * @return the litAllAlphaFrom
	 */
	public LitAllAlphaFrom getLitAllAlphaFrom() {
		return this.litAllAlphaFrom;
	}

	/**
	 * Setter for litAllAlphaFrom.
	 * @param reference the new value for litAllAlphaFrom
	 */
	public void setLitAllAlphaFrom(RangeReference reference) {
		this.litAllAlphaFrom.setBytes(reference.getBytes());
	}

	/**
	 * Getter for litAllAlphanumFrom.
	 * @return the litAllAlphanumFrom
	 */
	public LitAllAlphanumFrom getLitAllAlphanumFrom() {
		return this.litAllAlphanumFrom;
	}

	/**
	 * Setter for litAllAlphanumFrom.
	 * @param reference the new value for litAllAlphanumFrom
	 */
	public void setLitAllAlphanumFrom(RangeReference reference) {
		this.litAllAlphanumFrom.setBytes(reference.getBytes());
	}

	/**
	 * Getter for litAllNumFrom.
	 * @return the litAllNumFrom
	 */
	public LitAllNumFrom getLitAllNumFrom() {
		return this.litAllNumFrom;
	}

	/**
	 * Setter for litAllNumFrom.
	 * @param reference the new value for litAllNumFrom
	 */
	public void setLitAllNumFrom(RangeReference reference) {
		this.litAllNumFrom.setBytes(reference.getBytes());
	}

	/**
	 * Getter for litAlphaSpacesTo.
	 * @return the litAlphaSpacesTo
	 */
	public LitAlphaSpacesTo getLitAlphaSpacesTo() {
		return this.litAlphaSpacesTo;
	}

	/**
	 * Setter for litAlphaSpacesTo.
	 * @param reference the new value for litAlphaSpacesTo
	 */
	public void setLitAlphaSpacesTo(RangeReference reference) {
		this.litAlphaSpacesTo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for litAlphanumSpacesTo.
	 * @return the litAlphanumSpacesTo
	 */
	public LitAlphanumSpacesTo getLitAlphanumSpacesTo() {
		return this.litAlphanumSpacesTo;
	}

	/**
	 * Setter for litAlphanumSpacesTo.
	 * @param reference the new value for litAlphanumSpacesTo
	 */
	public void setLitAlphanumSpacesTo(RangeReference reference) {
		this.litAlphanumSpacesTo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for litNumSpacesTo.
	 * @return the litNumSpacesTo
	 */
	public LitNumSpacesTo getLitNumSpacesTo() {
		return this.litNumSpacesTo;
	}

	/**
	 * Setter for litNumSpacesTo.
	 * @param reference the new value for litNumSpacesTo
	 */
	public void setLitNumSpacesTo(RangeReference reference) {
		this.litNumSpacesTo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsMiscStorage.
	 * @return the wsMiscStorage
	 */
	public WsMiscStorage getWsMiscStorage() {
		return this.wsMiscStorage;
	}

	/**
	 * Setter for wsMiscStorage.
	 * @param reference the new value for wsMiscStorage
	 */
	public void setWsMiscStorage(RangeReference reference) {
		this.wsMiscStorage.setBytes(reference.getBytes());
	}

	/**
	 * Getter for ccWorkAreas.
	 * @return the ccWorkAreas
	 */
	public CcWorkAreas getCcWorkAreas() {
		return this.ccWorkAreas;
	}

	/**
	 * Setter for ccWorkAreas.
	 * @param reference the new value for ccWorkAreas
	 */
	public void setCcWorkAreas(RangeReference reference) {
		this.ccWorkAreas.setBytes(reference.getBytes());
	}

	/**
	 * Getter for sqlca.
	 * @return the sqlca
	 */
	public Sqlca getSqlca() {
		return this.sqlca;
	}

	/**
	 * Setter for sqlca.
	 * @param reference the new value for sqlca
	 */
	public void setSqlca(RangeReference reference) {
		this.sqlca.setBytes(reference.getBytes());
	}

	/**
	 * Getter for dcltransactionType.
	 * @return the dcltransactionType
	 */
	public DcltransactionType getDcltransactionType() {
		return this.dcltransactionType;
	}

	/**
	 * Setter for dcltransactionType.
	 * @param reference the new value for dcltransactionType
	 */
	public void setDcltransactionType(RangeReference reference) {
		this.dcltransactionType.setBytes(reference.getBytes());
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
	 * Getter for wsThisProgcommarea.
	 * @return the wsThisProgcommarea
	 */
	public WsThisProgcommarea getWsThisProgcommarea() {
		return this.wsThisProgcommarea;
	}

	/**
	 * Setter for wsThisProgcommarea.
	 * @param reference the new value for wsThisProgcommarea
	 */
	public void setWsThisProgcommarea(RangeReference reference) {
		this.wsThisProgcommarea.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsCommarea.
	 * @return the wsCommarea
	 */
	public WsCommarea getWsCommarea() {
		return this.wsCommarea;
	}

	/**
	 * Setter for wsCommarea.
	 * @param reference the new value for wsCommarea
	 */
	public void setWsCommarea(RangeReference reference) {
		this.wsCommarea.setBytes(reference.getBytes());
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
	 * Getter for secUserData.
	 * @return the secUserData
	 */
	public SecUserData getSecUserData() {
		return this.secUserData;
	}

	/**
	 * Setter for secUserData.
	 * @param reference the new value for secUserData
	 */
	public void setSecUserData(RangeReference reference) {
		this.secUserData.setBytes(reference.getBytes());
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
		wsConstants = new WsConstants(configuration);
		litAllAlphaFrom = new LitAllAlphaFrom(configuration);
		litAllAlphanumFrom = new LitAllAlphanumFrom(configuration);
		litAllNumFrom = new LitAllNumFrom(configuration);
		litAlphaSpacesTo = new LitAlphaSpacesTo(configuration);
		litAlphanumSpacesTo = new LitAlphanumSpacesTo(configuration);
		litNumSpacesTo = new LitNumSpacesTo(configuration);
		wsMiscStorage = new WsMiscStorage(configuration);
		ccWorkAreas = new CcWorkAreas(configuration);
		sqlca = new Sqlca(configuration);
		dcltransactionType = new DcltransactionType(configuration);
		carddemoCommarea = new CarddemoCommarea(configuration);
		wsThisProgcommarea = new WsThisProgcommarea(configuration);
		wsCommarea = new WsCommarea(configuration);
		dfhbmsca = new Dfhbmsca(configuration);
		dfhaid = new Dfhaid(configuration);
		ccdaScreenTitle = new CcdaScreenTitle(configuration);
		group1 = new Group1(configuration);
		wsDateTime = new WsDateTime(configuration);
		ccdaCommonMessages = new CcdaCommonMessages(configuration);
		secUserData = new SecUserData(configuration);
		cardRecord = new CardRecord(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		dfheiblk = new Dfheiblk(configuration, EntityUtils.getUnlinkedRecord());
		dfhcommarea = new Dfhcommarea(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(wsConstants, litAllAlphaFrom, litAllAlphanumFrom, litAllNumFrom, litAlphaSpacesTo, litAlphanumSpacesTo, litNumSpacesTo, wsMiscStorage, ccWorkAreas, sqlca, dcltransactionType, carddemoCommarea, wsThisProgcommarea, wsCommarea, dfhbmsca, dfhaid, ccdaScreenTitle, group1, wsDateTime, ccdaCommonMessages, secUserData, cardRecord);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCotrtlicContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("Dfheiblk : [").append(dfheiblk.toString()).append("]\n");
		toSB.append("Dfhcommarea : [").append(dfhcommarea.toString()).append("]\n");
		return toSB.toString();
	}

}
