package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity QmgrHandleConn.
 * 
 * <p>About 'qmgrHandleConn' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class QmgrHandleConn extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary qmgrHandleConn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new QmgrHandleConn with a default record.
	 * @param configuration the configuration
	 */
	public QmgrHandleConn(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new QmgrHandleConn bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public QmgrHandleConn(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute qmgrHandleConn.
	 * @return the qmgrHandleConn attribute reference
	 */
	public ElementaryRangeReference getQmgrHandleConnReference() {
		return qmgrHandleConn.getReference();
	}

	/**
	 * Getter for qmgrHandleConn attribute.
	 * @return qmgrHandleConn attribute
	 */
	public int getQmgrHandleConn() {
		return qmgrHandleConn.getValue();
	}

	/**
	 * Setter for qmgrHandleConn attribute.
	 * @param qmgrHandleConn the new value of qmgrHandleConn
	 */
	public void setQmgrHandleConn(int qmgrHandleConn) {
		this.qmgrHandleConn.setValue(qmgrHandleConn);
	}
}
