package com.company.app.cbact03c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file XreffileFile.
<pre>
 * 
 * Legacy Documentation:<br>
 *  *****************************************************************<br>
 *   Program     : CBACT03C.CBL<br>
 *   Application : CardDemo<br>
 *   Type        : BATCH COBOL Program<br>
 *   Function    : Read and print account cross reference data file.<br>
 *  *****************************************************************<br>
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
 *  *****************************************************************<br>
 *  <br>
</pre>
 * 
 * <p>About 'fdXreffileRec' field, <br>uml entity: com.company.app.cbact03c.business.model.FdXreffileRec
 * <br></p>
 * 
 */
@Component("com.company.app.cbact03c.business.model.XreffileFile")
@Lazy
@Scope("prototype")
public class XreffileFile extends RecordEntity {

	private final Group root = new Group(getData());
	private final Group fdXreffileRec = new Group(root);
	private final Elementary fdXrefCardNum = new Elementary(fdXreffileRec,new AlphanumericType(16));
	private final Elementary fdXrefData = new Elementary(fdXreffileRec,new AlphanumericType(34));
	 
	/**
	 * Instantiate a new XreffileFile.
	 * @param configuration the configuration
	 */
	public XreffileFile(@Qualifier("Cbact03cContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
	
	/**
	 * Gets the reference for attribute fdXreffileRec.
	 * @return the fdXreffileRec attribute reference
	 */
	public RangeReference getFdXreffileRecReference() {
		return fdXreffileRec.getReference();
	}	
				
	/**
	 * Setter for fdXreffileRec .
	 */
   	public void setFdXreffileRec(RangeReference reference) {
       	fdXreffileRec.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute fdXrefCardNum.
	 * @return the fdXrefCardNum attribute reference
	 */
	public ElementaryRangeReference getFdXrefCardNumReference() {
		return fdXrefCardNum.getReference();
	}

	/**
	 * Getter for fdXrefCardNum attribute.
	 * @return fdXrefCardNum attribute
	 */
	public String getFdXrefCardNum() {
		return fdXrefCardNum.getValue();
	}

	/**
	 * Setter for fdXrefCardNum attribute.
	 * @param fdXrefCardNum the new value of fdXrefCardNum
	 */
	public void setFdXrefCardNum(String fdXrefCardNum) {
		this.fdXrefCardNum.setValue(fdXrefCardNum);
	}
	/**
	 * Gets the reference for attribute fdXrefData.
	 * @return the fdXrefData attribute reference
	 */
	public ElementaryRangeReference getFdXrefDataReference() {
		return fdXrefData.getReference();
	}

	/**
	 * Getter for fdXrefData attribute.
	 * @return fdXrefData attribute
	 */
	public String getFdXrefData() {
		return fdXrefData.getValue();
	}

	/**
	 * Setter for fdXrefData attribute.
	 * @param fdXrefData the new value of fdXrefData
	 */
	public void setFdXrefData(String fdXrefData) {
		this.fdXrefData.setValue(fdXrefData);
	}
}
