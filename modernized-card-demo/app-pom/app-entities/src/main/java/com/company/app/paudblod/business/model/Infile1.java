package com.company.app.paudblod.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file Infile1.
<pre>
 * 
 * Legacy Documentation:<br>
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
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
 *  <br>
</pre>
 * 
 * <p>About 'infil1Rec' field, <br>uml entity: com.company.app.paudblod.business.model.Infil1Rec
 * <br></p>
 * 
 */
@Component("com.company.app.paudblod.business.model.Infile1")
@Lazy
@Scope("prototype")
public class Infile1 extends RecordEntity {

	private final Group root = new Group(getData());
	private final Elementary infil1Rec = new Elementary(root,new AlphanumericType(100));
	 
	/**
	 * Instantiate a new Infile1.
	 * @param configuration the configuration
	 */
	public Infile1(@Qualifier("PaudblodContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
 
	/**
	 * Gets the reference for attribute infil1Rec.
	 * @return the infil1Rec attribute reference
	 */
	public ElementaryRangeReference getInfil1RecReference() {
		return infil1Rec.getReference();
	}

	/**
	 * Getter for infil1Rec attribute.
	 * @return infil1Rec attribute
	 */
	public String getInfil1Rec() {
		return infil1Rec.getValue();
	}

	/**
	 * Setter for infil1Rec attribute.
	 * @param infil1Rec the new value of infil1Rec
	 */
	public void setInfil1Rec(String infil1Rec) {
		this.infil1Rec.setValue(infil1Rec);
	}
}
