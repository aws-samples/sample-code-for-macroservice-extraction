package com.company.app.cobswait.business.context;
import com.company.app.cobswait.business.model.MvswaitTime;
import com.company.app.cobswait.business.model.ParmValue;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context CobswaitContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'mvswaitTime' field, <br>uml entity: com.company.app.cobswait.business.model.MvswaitTime
 * <br></p>
 * 
 * <p>About 'parmValue' field, <br>uml entity: com.company.app.cobswait.business.model.ParmValue
 * <br></p>
 * 
 */
@Component("com.company.app.cobswait.business.context.CobswaitContext")
@Lazy
@Scope("prototype")
public class CobswaitContext extends JicsRuntimeContext {
	
	private MvswaitTime mvswaitTime;
	private ParmValue parmValue;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public CobswaitContext (@Qualifier("CobswaitContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		
		initRecordEntities();
	}
	
	

	/**
	 * Getter for mvswaitTime.
	 * @return the mvswaitTime
	 */
	public MvswaitTime getMvswaitTime() {
		return this.mvswaitTime;
	}

	/**
	 * Setter for mvswaitTime.
	 * @param reference the new value for mvswaitTime
	 */
	public void setMvswaitTime(RangeReference reference) {
		this.mvswaitTime.setBytes(reference.getBytes());
	}

	/**
	 * Getter for parmValue.
	 * @return the parmValue
	 */
	public ParmValue getParmValue() {
		return this.parmValue;
	}

	/**
	 * Setter for parmValue.
	 * @param reference the new value for parmValue
	 */
	public void setParmValue(RangeReference reference) {
		this.parmValue.setBytes(reference.getBytes());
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
		mvswaitTime = new MvswaitTime(configuration);
		parmValue = new ParmValue(configuration);
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(mvswaitTime, parmValue);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCobswaitContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		return toSB.toString();
	}

}
