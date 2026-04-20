package com.company.app.cbpaup0c.business.context;
import com.company.app.cbpaup0c.business.model.DibMask;
import com.company.app.cbpaup0c.business.model.IoPcbMask;
import com.company.app.cbpaup0c.business.model.PendingAuthDetails;
import com.company.app.cbpaup0c.business.model.PendingAuthSummary;
import com.company.app.cbpaup0c.business.model.PgmPcbMask;
import com.company.app.cbpaup0c.business.model.PrmInfo;
import com.company.app.cbpaup0c.business.model.WsImsVariables;
import com.company.app.cbpaup0c.business.model.WsVariables;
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
 * Data simplifier context Cbpaup0cContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'dibMask' field, <br>uml entity: com.company.app.cbpaup0c.business.model.DibMask
 * <br></p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.cbpaup0c.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'wsImsVariables' field, <br>uml entity: com.company.app.cbpaup0c.business.model.WsImsVariables
 * <br></p>
 * 
 * <p>About 'prmInfo' field, <br>uml entity: com.company.app.cbpaup0c.business.model.PrmInfo
 * <br></p>
 * 
 * <p>About 'pendingAuthSummary' field, <br>uml entity: com.company.app.cbpaup0c.business.model.PendingAuthSummary
 * <br></p>
 * 
 * <p>About 'pendingAuthDetails' field, <br>uml entity: com.company.app.cbpaup0c.business.model.PendingAuthDetails
 * <br></p>
 * 
 * <p>About 'ioPcbMask' field, <br>uml entity: com.company.app.cbpaup0c.business.model.IoPcbMask
 * <br></p>
 * 
 * <p>About 'pgmPcbMask' field, <br>uml entity: com.company.app.cbpaup0c.business.model.PgmPcbMask
 * <br></p>
 * 
 */
@Component("com.company.app.cbpaup0c.business.context.Cbpaup0cContext")
@Lazy
@Scope("prototype")
public class Cbpaup0cContext extends JicsRuntimeContext {
	
	private DibMask dibMask;
	private WsVariables wsVariables;
	private WsImsVariables wsImsVariables;
	private PrmInfo prmInfo;
	private PendingAuthSummary pendingAuthSummary;
	private PendingAuthDetails pendingAuthDetails;
	private IoPcbMask ioPcbMask;
	private PgmPcbMask pgmPcbMask;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public Cbpaup0cContext (@Qualifier("Cbpaup0cContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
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
	 * Getter for pgmPcbMask.
	 * @return the pgmPcbMask
	 */
	public PgmPcbMask getPgmPcbMask() {
		return this.pgmPcbMask;
	}

	/**
	 * Setter for pgmPcbMask.
	 * @param reference the new value for pgmPcbMask
	 */
	public void setPgmPcbMask(RangeReference reference) {
		this.pgmPcbMask.setBytes(reference.getBytes());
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
		prmInfo = new PrmInfo(configuration);
		pendingAuthSummary = new PendingAuthSummary(configuration);
		pendingAuthDetails = new PendingAuthDetails(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		ioPcbMask = new IoPcbMask(configuration, EntityUtils.getUnlinkedRecord());
		pgmPcbMask = new PgmPcbMask(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(dibMask, wsVariables, wsImsVariables, prmInfo, pendingAuthSummary, pendingAuthDetails);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCbpaup0cContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("IoPcbMask : [").append(ioPcbMask.toString()).append("]\n");
		toSB.append("PgmPcbMask : [").append(pgmPcbMask.toString()).append("]\n");
		return toSB.toString();
	}

}
