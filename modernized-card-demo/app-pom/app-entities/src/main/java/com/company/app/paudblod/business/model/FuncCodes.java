package com.company.app.paudblod.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity FuncCodes.
<pre>
 * 
 * Legacy Documentation:<br>
 *  <br>
 *  <br>
 *  ****************************************************************<br>
 *   Copyright Amazon.com, Inc. or its affiliates.<br>
 *   All Rights Reserved.<br>
 *  <br>
 *   Licensed under the Apache License, Version 2.0 (the "License").<br>
 *   You may not use this file except in compliance with the License.<br>
 *   You may obtain a copy of the License at<br>
 *  <br>
 *      http://www.apache.org/licenses/LICENSE-2.0<br>
 *  <br>
 *   Unless required by applicable law or agreed to in writing,<br>
 *   software distributed under the License is distributed on an<br>
 *   "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,<br>
 *   either express or implied. See the License for the specific<br>
 *   language governing permissions and limitations under the License<br>
 *  ****************************************************************<br>
</pre>
 * 
 * <p>About 'funcGu' field, <br>
 * </p>
 * 
 * <p>About 'funcGhu' field, <br>
 * </p>
 * 
 * <p>About 'funcGn' field, <br>
 * </p>
 * 
 * <p>About 'funcGhn' field, <br>
 * </p>
 * 
 * <p>About 'funcGnp' field, <br>
 * </p>
 * 
 * <p>About 'funcGhnp' field, <br>
 * </p>
 * 
 * <p>About 'funcRepl' field, <br>
 * </p>
 * 
 * <p>About 'funcIsrt' field, <br>
 * </p>
 * 
 * <p>About 'funcDlet' field, <br>
 * </p>
 * 
 * <p>About 'parmcount' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class FuncCodes extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary funcGu = new Elementary(root,new AlphanumericType(4),"GU  ");
	private final Elementary funcGhu = new Elementary(root,new AlphanumericType(4),"GHU ");
	private final Elementary funcGn = new Elementary(root,new AlphanumericType(4),"GN  ");
	private final Elementary funcGhn = new Elementary(root,new AlphanumericType(4),"GHN ");
	private final Elementary funcGnp = new Elementary(root,new AlphanumericType(4),"GNP ");
	private final Elementary funcGhnp = new Elementary(root,new AlphanumericType(4),"GHNP");
	private final Elementary funcRepl = new Elementary(root,new AlphanumericType(4),"REPL");
	private final Elementary funcIsrt = new Elementary(root,new AlphanumericType(4),"ISRT");
	private final Elementary funcDlet = new Elementary(root,new AlphanumericType(4),"DLET");
	private final Elementary parmcount = new Elementary(root,new BinaryType(5, 0, "BIN", false, false, true),Integer.valueOf("4"));
	
	/**
	 * Instantiate a new FuncCodes with a default record.
	 * @param configuration the configuration
	 */
	public FuncCodes(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new FuncCodes bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public FuncCodes(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute funcGu.
	 * @return the funcGu attribute reference
	 */
	public ElementaryRangeReference getFuncGuReference() {
		return funcGu.getReference();
	}

	/**
	 * Getter for funcGu attribute.
	 * @return funcGu attribute
	 */
	public String getFuncGu() {
		return funcGu.getValue();
	}

	/**
	 * Setter for funcGu attribute.
	 * @param funcGu the new value of funcGu
	 */
	public void setFuncGu(String funcGu) {
		this.funcGu.setValue(funcGu);
	}
	/**
	 * Gets the reference for attribute funcGhu.
	 * @return the funcGhu attribute reference
	 */
	public ElementaryRangeReference getFuncGhuReference() {
		return funcGhu.getReference();
	}

	/**
	 * Getter for funcGhu attribute.
	 * @return funcGhu attribute
	 */
	public String getFuncGhu() {
		return funcGhu.getValue();
	}

	/**
	 * Setter for funcGhu attribute.
	 * @param funcGhu the new value of funcGhu
	 */
	public void setFuncGhu(String funcGhu) {
		this.funcGhu.setValue(funcGhu);
	}
	/**
	 * Gets the reference for attribute funcGn.
	 * @return the funcGn attribute reference
	 */
	public ElementaryRangeReference getFuncGnReference() {
		return funcGn.getReference();
	}

	/**
	 * Getter for funcGn attribute.
	 * @return funcGn attribute
	 */
	public String getFuncGn() {
		return funcGn.getValue();
	}

	/**
	 * Setter for funcGn attribute.
	 * @param funcGn the new value of funcGn
	 */
	public void setFuncGn(String funcGn) {
		this.funcGn.setValue(funcGn);
	}
	/**
	 * Gets the reference for attribute funcGhn.
	 * @return the funcGhn attribute reference
	 */
	public ElementaryRangeReference getFuncGhnReference() {
		return funcGhn.getReference();
	}

	/**
	 * Getter for funcGhn attribute.
	 * @return funcGhn attribute
	 */
	public String getFuncGhn() {
		return funcGhn.getValue();
	}

	/**
	 * Setter for funcGhn attribute.
	 * @param funcGhn the new value of funcGhn
	 */
	public void setFuncGhn(String funcGhn) {
		this.funcGhn.setValue(funcGhn);
	}
	/**
	 * Gets the reference for attribute funcGnp.
	 * @return the funcGnp attribute reference
	 */
	public ElementaryRangeReference getFuncGnpReference() {
		return funcGnp.getReference();
	}

	/**
	 * Getter for funcGnp attribute.
	 * @return funcGnp attribute
	 */
	public String getFuncGnp() {
		return funcGnp.getValue();
	}

	/**
	 * Setter for funcGnp attribute.
	 * @param funcGnp the new value of funcGnp
	 */
	public void setFuncGnp(String funcGnp) {
		this.funcGnp.setValue(funcGnp);
	}
	/**
	 * Gets the reference for attribute funcGhnp.
	 * @return the funcGhnp attribute reference
	 */
	public ElementaryRangeReference getFuncGhnpReference() {
		return funcGhnp.getReference();
	}

	/**
	 * Getter for funcGhnp attribute.
	 * @return funcGhnp attribute
	 */
	public String getFuncGhnp() {
		return funcGhnp.getValue();
	}

	/**
	 * Setter for funcGhnp attribute.
	 * @param funcGhnp the new value of funcGhnp
	 */
	public void setFuncGhnp(String funcGhnp) {
		this.funcGhnp.setValue(funcGhnp);
	}
	/**
	 * Gets the reference for attribute funcRepl.
	 * @return the funcRepl attribute reference
	 */
	public ElementaryRangeReference getFuncReplReference() {
		return funcRepl.getReference();
	}

	/**
	 * Getter for funcRepl attribute.
	 * @return funcRepl attribute
	 */
	public String getFuncRepl() {
		return funcRepl.getValue();
	}

	/**
	 * Setter for funcRepl attribute.
	 * @param funcRepl the new value of funcRepl
	 */
	public void setFuncRepl(String funcRepl) {
		this.funcRepl.setValue(funcRepl);
	}
	/**
	 * Gets the reference for attribute funcIsrt.
	 * @return the funcIsrt attribute reference
	 */
	public ElementaryRangeReference getFuncIsrtReference() {
		return funcIsrt.getReference();
	}

	/**
	 * Getter for funcIsrt attribute.
	 * @return funcIsrt attribute
	 */
	public String getFuncIsrt() {
		return funcIsrt.getValue();
	}

	/**
	 * Setter for funcIsrt attribute.
	 * @param funcIsrt the new value of funcIsrt
	 */
	public void setFuncIsrt(String funcIsrt) {
		this.funcIsrt.setValue(funcIsrt);
	}
	/**
	 * Gets the reference for attribute funcDlet.
	 * @return the funcDlet attribute reference
	 */
	public ElementaryRangeReference getFuncDletReference() {
		return funcDlet.getReference();
	}

	/**
	 * Getter for funcDlet attribute.
	 * @return funcDlet attribute
	 */
	public String getFuncDlet() {
		return funcDlet.getValue();
	}

	/**
	 * Setter for funcDlet attribute.
	 * @param funcDlet the new value of funcDlet
	 */
	public void setFuncDlet(String funcDlet) {
		this.funcDlet.setValue(funcDlet);
	}
	/**
	 * Gets the reference for attribute parmcount.
	 * @return the parmcount attribute reference
	 */
	public ElementaryRangeReference getParmcountReference() {
		return parmcount.getReference();
	}

	/**
	 * Getter for parmcount attribute.
	 * @return parmcount attribute
	 */
	public int getParmcount() {
		return parmcount.getValue();
	}

	/**
	 * Setter for parmcount attribute.
	 * @param parmcount the new value of parmcount
	 */
	public void setParmcount(int parmcount) {
		this.parmcount.setValue(parmcount);
	}
}
