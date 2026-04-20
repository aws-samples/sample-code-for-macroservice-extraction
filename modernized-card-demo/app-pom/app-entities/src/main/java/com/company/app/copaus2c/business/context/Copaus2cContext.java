package com.company.app.copaus2c.business.context;
import com.company.app.copaus2c.business.model.Dclauthfrds;
import com.company.app.copaus2c.business.model.Dfhcommarea;
import com.company.app.copaus2c.business.model.Dfheiblk;
import com.company.app.copaus2c.business.model.Sqlca;
import com.company.app.copaus2c.business.model.WsVariables;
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
 * Data simplifier context Copaus2cContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.copaus2c.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'sqlca' field, <br>uml entity: com.company.app.copaus2c.business.model.Sqlca
 * <br></p>
 * 
 * <p>About 'dclauthfrds' field, <br>uml entity: com.company.app.copaus2c.business.model.Dclauthfrds
 * <br></p>
 * 
 * <p>About 'dfheiblk' field, <br>uml entity: com.company.app.copaus2c.business.model.Dfheiblk
 * <br></p>
 * 
 * <p>About 'dfhcommarea' field, <br>uml entity: com.company.app.copaus2c.business.model.Dfhcommarea
 * <br></p>
 * 
 */
@Component("com.company.app.copaus2c.business.context.Copaus2cContext")
@Lazy
@Scope("prototype")
public class Copaus2cContext extends JicsRuntimeContext {
	
	private WsVariables wsVariables;
	private Sqlca sqlca;
	private Dclauthfrds dclauthfrds;
	private Dfheiblk dfheiblk;
	private Dfhcommarea dfhcommarea;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public Copaus2cContext (@Qualifier("Copaus2cContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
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
	 * Getter for dclauthfrds.
	 * @return the dclauthfrds
	 */
	public Dclauthfrds getDclauthfrds() {
		return this.dclauthfrds;
	}

	/**
	 * Setter for dclauthfrds.
	 * @param reference the new value for dclauthfrds
	 */
	public void setDclauthfrds(RangeReference reference) {
		this.dclauthfrds.setBytes(reference.getBytes());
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
		wsVariables = new WsVariables(configuration);
		sqlca = new Sqlca(configuration);
		dclauthfrds = new Dclauthfrds(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		dfheiblk = new Dfheiblk(configuration, EntityUtils.getUnlinkedRecord());
		dfhcommarea = new Dfhcommarea(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(wsVariables, sqlca, dclauthfrds);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCopaus2cContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("Dfheiblk : [").append(dfheiblk.toString()).append("]\n");
		toSB.append("Dfhcommarea : [").append(dfhcommarea.toString()).append("]\n");
		return toSB.toString();
	}

}
