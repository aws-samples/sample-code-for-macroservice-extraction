package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqusrc.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqusrcMap' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to Channel Authentication Configuration<br>
 *  *        Attributes<br>
 *  ****************************************************************<br>
 *  * User Source Options<br></p>
 * 
 * <p>About 'mqusrcNoaccess' field, <br>
 * </p>
 * 
 * <p>About 'mqusrcChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqwarnYes' field, <br>
 *  * Warn Options<br></p>
 * 
 * <p>About 'mqwarnNo' field, <br>
 * </p>
 * 
 * <p>About 'mqdsbDefault' field, <br>
 *  * DSBlock Options<br></p>
 * 
 * <p>About 'mqdsb8k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb16k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb32k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb64k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb128k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb256k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb512k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb1024k' field, <br>
 * </p>
 * 
 * <p>About 'mqdsb1m' field, <br>
 * </p>
 * 
 * <p>About 'mqdseDefault' field, <br>
 *  * DSExpand Options<br></p>
 * 
 * <p>About 'mqdseYes' field, <br>
 * </p>
 * 
 * <p>About 'mqdseNo' field, <br>
 * </p>
 * 
 * <p>About 'mqcfoffldNone' field, <br>
 *  * OffldUse Options<br></p>
 * 
 * <p>About 'mqcfoffldSmds' field, <br>
 * </p>
 * 
 * <p>About 'mqcfoffldDb2' field, <br>
 * </p>
 * 
 * <p>About 'mqcfoffldBoth' field, <br>
 * </p>
 * 
 * <p>About 'mqusedlqAsParent' field, <br>
 *  * Use Dead Letter Queue Options<br></p>
 * 
 * <p>About 'mqusedlqNo' field, <br>
 * </p>
 * 
 * <p>About 'mqusedlqYes' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqusrc extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to Channel Authentication Configuration
	 * *        Attributes
	 * ****************************************************************
	 * * User Source Options
	 */
	private final Elementary mqusrcMap = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqusrcNoaccess = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqusrcChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Warn Options
	 */
	private final Elementary mqwarnYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqwarnNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * DSBlock Options
	 */
	private final Elementary mqdsbDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqdsb8k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdsb16k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqdsb32k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqdsb64k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqdsb128k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqdsb256k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqdsb512k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	private final Elementary mqdsb1024k = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqdsb1m = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	
	/**
	 * * DSExpand Options
	 */
	private final Elementary mqdseDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqdseYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqdseNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * OffldUse Options
	 */
	private final Elementary mqcfoffldNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcfoffldSmds = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcfoffldDb2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqcfoffldBoth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * Use Dead Letter Queue Options
	 */
	private final Elementary mqusedlqAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqusedlqNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqusedlqYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * Instantiate a new CmqvMqusrc with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqusrc(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqusrc bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqusrc(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqusrcMap.
	 * @return the mqusrcMap attribute reference
	 */
	public ElementaryRangeReference getMqusrcMapReference() {
		return mqusrcMap.getReference();
	}

	/**
	 * Getter for mqusrcMap attribute.
	 * @return mqusrcMap attribute
	 */
	public int getMqusrcMap() {
		return mqusrcMap.getValue();
	}

	/**
	 * Setter for mqusrcMap attribute.
	 * @param mqusrcMap the new value of mqusrcMap
	 */
	public void setMqusrcMap(int mqusrcMap) {
		this.mqusrcMap.setValue(mqusrcMap);
	}
	/**
	 * Gets the reference for attribute mqusrcNoaccess.
	 * @return the mqusrcNoaccess attribute reference
	 */
	public ElementaryRangeReference getMqusrcNoaccessReference() {
		return mqusrcNoaccess.getReference();
	}

	/**
	 * Getter for mqusrcNoaccess attribute.
	 * @return mqusrcNoaccess attribute
	 */
	public int getMqusrcNoaccess() {
		return mqusrcNoaccess.getValue();
	}

	/**
	 * Setter for mqusrcNoaccess attribute.
	 * @param mqusrcNoaccess the new value of mqusrcNoaccess
	 */
	public void setMqusrcNoaccess(int mqusrcNoaccess) {
		this.mqusrcNoaccess.setValue(mqusrcNoaccess);
	}
	/**
	 * Gets the reference for attribute mqusrcChannel.
	 * @return the mqusrcChannel attribute reference
	 */
	public ElementaryRangeReference getMqusrcChannelReference() {
		return mqusrcChannel.getReference();
	}

	/**
	 * Getter for mqusrcChannel attribute.
	 * @return mqusrcChannel attribute
	 */
	public int getMqusrcChannel() {
		return mqusrcChannel.getValue();
	}

	/**
	 * Setter for mqusrcChannel attribute.
	 * @param mqusrcChannel the new value of mqusrcChannel
	 */
	public void setMqusrcChannel(int mqusrcChannel) {
		this.mqusrcChannel.setValue(mqusrcChannel);
	}
	/**
	 * Gets the reference for attribute mqwarnYes.
	 * @return the mqwarnYes attribute reference
	 */
	public ElementaryRangeReference getMqwarnYesReference() {
		return mqwarnYes.getReference();
	}

	/**
	 * Getter for mqwarnYes attribute.
	 * @return mqwarnYes attribute
	 */
	public int getMqwarnYes() {
		return mqwarnYes.getValue();
	}

	/**
	 * Setter for mqwarnYes attribute.
	 * @param mqwarnYes the new value of mqwarnYes
	 */
	public void setMqwarnYes(int mqwarnYes) {
		this.mqwarnYes.setValue(mqwarnYes);
	}
	/**
	 * Gets the reference for attribute mqwarnNo.
	 * @return the mqwarnNo attribute reference
	 */
	public ElementaryRangeReference getMqwarnNoReference() {
		return mqwarnNo.getReference();
	}

	/**
	 * Getter for mqwarnNo attribute.
	 * @return mqwarnNo attribute
	 */
	public int getMqwarnNo() {
		return mqwarnNo.getValue();
	}

	/**
	 * Setter for mqwarnNo attribute.
	 * @param mqwarnNo the new value of mqwarnNo
	 */
	public void setMqwarnNo(int mqwarnNo) {
		this.mqwarnNo.setValue(mqwarnNo);
	}
	/**
	 * Gets the reference for attribute mqdsbDefault.
	 * @return the mqdsbDefault attribute reference
	 */
	public ElementaryRangeReference getMqdsbDefaultReference() {
		return mqdsbDefault.getReference();
	}

	/**
	 * Getter for mqdsbDefault attribute.
	 * @return mqdsbDefault attribute
	 */
	public int getMqdsbDefault() {
		return mqdsbDefault.getValue();
	}

	/**
	 * Setter for mqdsbDefault attribute.
	 * @param mqdsbDefault the new value of mqdsbDefault
	 */
	public void setMqdsbDefault(int mqdsbDefault) {
		this.mqdsbDefault.setValue(mqdsbDefault);
	}
	/**
	 * Gets the reference for attribute mqdsb8k.
	 * @return the mqdsb8k attribute reference
	 */
	public ElementaryRangeReference getMqdsb8kReference() {
		return mqdsb8k.getReference();
	}

	/**
	 * Getter for mqdsb8k attribute.
	 * @return mqdsb8k attribute
	 */
	public int getMqdsb8k() {
		return mqdsb8k.getValue();
	}

	/**
	 * Setter for mqdsb8k attribute.
	 * @param mqdsb8k the new value of mqdsb8k
	 */
	public void setMqdsb8k(int mqdsb8k) {
		this.mqdsb8k.setValue(mqdsb8k);
	}
	/**
	 * Gets the reference for attribute mqdsb16k.
	 * @return the mqdsb16k attribute reference
	 */
	public ElementaryRangeReference getMqdsb16kReference() {
		return mqdsb16k.getReference();
	}

	/**
	 * Getter for mqdsb16k attribute.
	 * @return mqdsb16k attribute
	 */
	public int getMqdsb16k() {
		return mqdsb16k.getValue();
	}

	/**
	 * Setter for mqdsb16k attribute.
	 * @param mqdsb16k the new value of mqdsb16k
	 */
	public void setMqdsb16k(int mqdsb16k) {
		this.mqdsb16k.setValue(mqdsb16k);
	}
	/**
	 * Gets the reference for attribute mqdsb32k.
	 * @return the mqdsb32k attribute reference
	 */
	public ElementaryRangeReference getMqdsb32kReference() {
		return mqdsb32k.getReference();
	}

	/**
	 * Getter for mqdsb32k attribute.
	 * @return mqdsb32k attribute
	 */
	public int getMqdsb32k() {
		return mqdsb32k.getValue();
	}

	/**
	 * Setter for mqdsb32k attribute.
	 * @param mqdsb32k the new value of mqdsb32k
	 */
	public void setMqdsb32k(int mqdsb32k) {
		this.mqdsb32k.setValue(mqdsb32k);
	}
	/**
	 * Gets the reference for attribute mqdsb64k.
	 * @return the mqdsb64k attribute reference
	 */
	public ElementaryRangeReference getMqdsb64kReference() {
		return mqdsb64k.getReference();
	}

	/**
	 * Getter for mqdsb64k attribute.
	 * @return mqdsb64k attribute
	 */
	public int getMqdsb64k() {
		return mqdsb64k.getValue();
	}

	/**
	 * Setter for mqdsb64k attribute.
	 * @param mqdsb64k the new value of mqdsb64k
	 */
	public void setMqdsb64k(int mqdsb64k) {
		this.mqdsb64k.setValue(mqdsb64k);
	}
	/**
	 * Gets the reference for attribute mqdsb128k.
	 * @return the mqdsb128k attribute reference
	 */
	public ElementaryRangeReference getMqdsb128kReference() {
		return mqdsb128k.getReference();
	}

	/**
	 * Getter for mqdsb128k attribute.
	 * @return mqdsb128k attribute
	 */
	public int getMqdsb128k() {
		return mqdsb128k.getValue();
	}

	/**
	 * Setter for mqdsb128k attribute.
	 * @param mqdsb128k the new value of mqdsb128k
	 */
	public void setMqdsb128k(int mqdsb128k) {
		this.mqdsb128k.setValue(mqdsb128k);
	}
	/**
	 * Gets the reference for attribute mqdsb256k.
	 * @return the mqdsb256k attribute reference
	 */
	public ElementaryRangeReference getMqdsb256kReference() {
		return mqdsb256k.getReference();
	}

	/**
	 * Getter for mqdsb256k attribute.
	 * @return mqdsb256k attribute
	 */
	public int getMqdsb256k() {
		return mqdsb256k.getValue();
	}

	/**
	 * Setter for mqdsb256k attribute.
	 * @param mqdsb256k the new value of mqdsb256k
	 */
	public void setMqdsb256k(int mqdsb256k) {
		this.mqdsb256k.setValue(mqdsb256k);
	}
	/**
	 * Gets the reference for attribute mqdsb512k.
	 * @return the mqdsb512k attribute reference
	 */
	public ElementaryRangeReference getMqdsb512kReference() {
		return mqdsb512k.getReference();
	}

	/**
	 * Getter for mqdsb512k attribute.
	 * @return mqdsb512k attribute
	 */
	public int getMqdsb512k() {
		return mqdsb512k.getValue();
	}

	/**
	 * Setter for mqdsb512k attribute.
	 * @param mqdsb512k the new value of mqdsb512k
	 */
	public void setMqdsb512k(int mqdsb512k) {
		this.mqdsb512k.setValue(mqdsb512k);
	}
	/**
	 * Gets the reference for attribute mqdsb1024k.
	 * @return the mqdsb1024k attribute reference
	 */
	public ElementaryRangeReference getMqdsb1024kReference() {
		return mqdsb1024k.getReference();
	}

	/**
	 * Getter for mqdsb1024k attribute.
	 * @return mqdsb1024k attribute
	 */
	public int getMqdsb1024k() {
		return mqdsb1024k.getValue();
	}

	/**
	 * Setter for mqdsb1024k attribute.
	 * @param mqdsb1024k the new value of mqdsb1024k
	 */
	public void setMqdsb1024k(int mqdsb1024k) {
		this.mqdsb1024k.setValue(mqdsb1024k);
	}
	/**
	 * Gets the reference for attribute mqdsb1m.
	 * @return the mqdsb1m attribute reference
	 */
	public ElementaryRangeReference getMqdsb1mReference() {
		return mqdsb1m.getReference();
	}

	/**
	 * Getter for mqdsb1m attribute.
	 * @return mqdsb1m attribute
	 */
	public int getMqdsb1m() {
		return mqdsb1m.getValue();
	}

	/**
	 * Setter for mqdsb1m attribute.
	 * @param mqdsb1m the new value of mqdsb1m
	 */
	public void setMqdsb1m(int mqdsb1m) {
		this.mqdsb1m.setValue(mqdsb1m);
	}
	/**
	 * Gets the reference for attribute mqdseDefault.
	 * @return the mqdseDefault attribute reference
	 */
	public ElementaryRangeReference getMqdseDefaultReference() {
		return mqdseDefault.getReference();
	}

	/**
	 * Getter for mqdseDefault attribute.
	 * @return mqdseDefault attribute
	 */
	public int getMqdseDefault() {
		return mqdseDefault.getValue();
	}

	/**
	 * Setter for mqdseDefault attribute.
	 * @param mqdseDefault the new value of mqdseDefault
	 */
	public void setMqdseDefault(int mqdseDefault) {
		this.mqdseDefault.setValue(mqdseDefault);
	}
	/**
	 * Gets the reference for attribute mqdseYes.
	 * @return the mqdseYes attribute reference
	 */
	public ElementaryRangeReference getMqdseYesReference() {
		return mqdseYes.getReference();
	}

	/**
	 * Getter for mqdseYes attribute.
	 * @return mqdseYes attribute
	 */
	public int getMqdseYes() {
		return mqdseYes.getValue();
	}

	/**
	 * Setter for mqdseYes attribute.
	 * @param mqdseYes the new value of mqdseYes
	 */
	public void setMqdseYes(int mqdseYes) {
		this.mqdseYes.setValue(mqdseYes);
	}
	/**
	 * Gets the reference for attribute mqdseNo.
	 * @return the mqdseNo attribute reference
	 */
	public ElementaryRangeReference getMqdseNoReference() {
		return mqdseNo.getReference();
	}

	/**
	 * Getter for mqdseNo attribute.
	 * @return mqdseNo attribute
	 */
	public int getMqdseNo() {
		return mqdseNo.getValue();
	}

	/**
	 * Setter for mqdseNo attribute.
	 * @param mqdseNo the new value of mqdseNo
	 */
	public void setMqdseNo(int mqdseNo) {
		this.mqdseNo.setValue(mqdseNo);
	}
	/**
	 * Gets the reference for attribute mqcfoffldNone.
	 * @return the mqcfoffldNone attribute reference
	 */
	public ElementaryRangeReference getMqcfoffldNoneReference() {
		return mqcfoffldNone.getReference();
	}

	/**
	 * Getter for mqcfoffldNone attribute.
	 * @return mqcfoffldNone attribute
	 */
	public int getMqcfoffldNone() {
		return mqcfoffldNone.getValue();
	}

	/**
	 * Setter for mqcfoffldNone attribute.
	 * @param mqcfoffldNone the new value of mqcfoffldNone
	 */
	public void setMqcfoffldNone(int mqcfoffldNone) {
		this.mqcfoffldNone.setValue(mqcfoffldNone);
	}
	/**
	 * Gets the reference for attribute mqcfoffldSmds.
	 * @return the mqcfoffldSmds attribute reference
	 */
	public ElementaryRangeReference getMqcfoffldSmdsReference() {
		return mqcfoffldSmds.getReference();
	}

	/**
	 * Getter for mqcfoffldSmds attribute.
	 * @return mqcfoffldSmds attribute
	 */
	public int getMqcfoffldSmds() {
		return mqcfoffldSmds.getValue();
	}

	/**
	 * Setter for mqcfoffldSmds attribute.
	 * @param mqcfoffldSmds the new value of mqcfoffldSmds
	 */
	public void setMqcfoffldSmds(int mqcfoffldSmds) {
		this.mqcfoffldSmds.setValue(mqcfoffldSmds);
	}
	/**
	 * Gets the reference for attribute mqcfoffldDb2.
	 * @return the mqcfoffldDb2 attribute reference
	 */
	public ElementaryRangeReference getMqcfoffldDb2Reference() {
		return mqcfoffldDb2.getReference();
	}

	/**
	 * Getter for mqcfoffldDb2 attribute.
	 * @return mqcfoffldDb2 attribute
	 */
	public int getMqcfoffldDb2() {
		return mqcfoffldDb2.getValue();
	}

	/**
	 * Setter for mqcfoffldDb2 attribute.
	 * @param mqcfoffldDb2 the new value of mqcfoffldDb2
	 */
	public void setMqcfoffldDb2(int mqcfoffldDb2) {
		this.mqcfoffldDb2.setValue(mqcfoffldDb2);
	}
	/**
	 * Gets the reference for attribute mqcfoffldBoth.
	 * @return the mqcfoffldBoth attribute reference
	 */
	public ElementaryRangeReference getMqcfoffldBothReference() {
		return mqcfoffldBoth.getReference();
	}

	/**
	 * Getter for mqcfoffldBoth attribute.
	 * @return mqcfoffldBoth attribute
	 */
	public int getMqcfoffldBoth() {
		return mqcfoffldBoth.getValue();
	}

	/**
	 * Setter for mqcfoffldBoth attribute.
	 * @param mqcfoffldBoth the new value of mqcfoffldBoth
	 */
	public void setMqcfoffldBoth(int mqcfoffldBoth) {
		this.mqcfoffldBoth.setValue(mqcfoffldBoth);
	}
	/**
	 * Gets the reference for attribute mqusedlqAsParent.
	 * @return the mqusedlqAsParent attribute reference
	 */
	public ElementaryRangeReference getMqusedlqAsParentReference() {
		return mqusedlqAsParent.getReference();
	}

	/**
	 * Getter for mqusedlqAsParent attribute.
	 * @return mqusedlqAsParent attribute
	 */
	public int getMqusedlqAsParent() {
		return mqusedlqAsParent.getValue();
	}

	/**
	 * Setter for mqusedlqAsParent attribute.
	 * @param mqusedlqAsParent the new value of mqusedlqAsParent
	 */
	public void setMqusedlqAsParent(int mqusedlqAsParent) {
		this.mqusedlqAsParent.setValue(mqusedlqAsParent);
	}
	/**
	 * Gets the reference for attribute mqusedlqNo.
	 * @return the mqusedlqNo attribute reference
	 */
	public ElementaryRangeReference getMqusedlqNoReference() {
		return mqusedlqNo.getReference();
	}

	/**
	 * Getter for mqusedlqNo attribute.
	 * @return mqusedlqNo attribute
	 */
	public int getMqusedlqNo() {
		return mqusedlqNo.getValue();
	}

	/**
	 * Setter for mqusedlqNo attribute.
	 * @param mqusedlqNo the new value of mqusedlqNo
	 */
	public void setMqusedlqNo(int mqusedlqNo) {
		this.mqusedlqNo.setValue(mqusedlqNo);
	}
	/**
	 * Gets the reference for attribute mqusedlqYes.
	 * @return the mqusedlqYes attribute reference
	 */
	public ElementaryRangeReference getMqusedlqYesReference() {
		return mqusedlqYes.getReference();
	}

	/**
	 * Getter for mqusedlqYes attribute.
	 * @return mqusedlqYes attribute
	 */
	public int getMqusedlqYes() {
		return mqusedlqYes.getValue();
	}

	/**
	 * Setter for mqusedlqYes attribute.
	 * @param mqusedlqYes the new value of mqusedlqYes
	 */
	public void setMqusedlqYes(int mqusedlqYes) {
		this.mqusedlqYes.setValue(mqusedlqYes);
	}
}
