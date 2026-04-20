package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import java.math.BigDecimal;
/**
 * Data simplifier entity WsDateTime.
<pre>
 * 
 * Legacy Documentation:<br>
 *  **********************************************<br>
 *  *             DATE FIELDS                   **<br>
 *  **********************************************<br>
</pre>
 * 
 * <p>About 'wsAbsTime' field, <br>
 * </p>
 * 
 * <p>About 'wsMmddyyyy' field, <br>
 * </p>
 * 
 * <p>About 'wsTime' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsDateTime extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsAbsTime = new Elementary(root,new PackedType(15, 0, false, false, true),new BigDecimal("0"));
	private final Elementary wsMmddyyyy = new Elementary(root,new AlphanumericType(10)," ");
	private final Elementary wsTime = new Elementary(root,new AlphanumericType(8)," ");
	
	/**
	 * Instantiate a new WsDateTime with a default record.
	 * @param configuration the configuration
	 */
	public WsDateTime(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsDateTime bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsDateTime(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsAbsTime.
	 * @return the wsAbsTime attribute reference
	 */
	public ElementaryRangeReference getWsAbsTimeReference() {
		return wsAbsTime.getReference();
	}

	/**
	 * Getter for wsAbsTime attribute.
	 * @return wsAbsTime attribute
	 */
	public long getWsAbsTime() {
		return wsAbsTime.getValue();
	}

	/**
	 * Setter for wsAbsTime attribute.
	 * @param wsAbsTime the new value of wsAbsTime
	 */
	public void setWsAbsTime(long wsAbsTime) {
		this.wsAbsTime.setValue(wsAbsTime);
	}
	/**
	 * Gets the reference for attribute wsMmddyyyy.
	 * @return the wsMmddyyyy attribute reference
	 */
	public ElementaryRangeReference getWsMmddyyyyReference() {
		return wsMmddyyyy.getReference();
	}

	/**
	 * Getter for wsMmddyyyy attribute.
	 * @return wsMmddyyyy attribute
	 */
	public String getWsMmddyyyy() {
		return wsMmddyyyy.getValue();
	}

	/**
	 * Setter for wsMmddyyyy attribute.
	 * @param wsMmddyyyy the new value of wsMmddyyyy
	 */
	public void setWsMmddyyyy(String wsMmddyyyy) {
		this.wsMmddyyyy.setValue(wsMmddyyyy);
	}
	/**
	 * Gets the reference for attribute wsTime.
	 * @return the wsTime attribute reference
	 */
	public ElementaryRangeReference getWsTimeReference() {
		return wsTime.getReference();
	}

	/**
	 * Getter for wsTime attribute.
	 * @return wsTime attribute
	 */
	public String getWsTime() {
		return wsTime.getValue();
	}

	/**
	 * Setter for wsTime attribute.
	 * @param wsTime the new value of wsTime
	 */
	public void setWsTime(String wsTime) {
		this.wsTime.setValue(wsTime);
	}
}
