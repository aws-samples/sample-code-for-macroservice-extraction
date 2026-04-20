package com.company.app.paudbunl.business.model;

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
 * Data simplifier file Opfile1.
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
 * <p>About 'opfil1Rec' field, <br>uml entity: com.company.app.paudbunl.business.model.Opfil1Rec
 * <br></p>
 * 
 */
@Component("com.company.app.paudbunl.business.model.Opfile1")
@Lazy
@Scope("prototype")
public class Opfile1 extends RecordEntity {

	private final Group root = new Group(getData());
	private final Elementary opfil1Rec = new Elementary(root,new AlphanumericType(100));
	 
	/**
	 * Instantiate a new Opfile1.
	 * @param configuration the configuration
	 */
	public Opfile1(@Qualifier("PaudbunlContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
 
	/**
	 * Gets the reference for attribute opfil1Rec.
	 * @return the opfil1Rec attribute reference
	 */
	public ElementaryRangeReference getOpfil1RecReference() {
		return opfil1Rec.getReference();
	}

	/**
	 * Getter for opfil1Rec attribute.
	 * @return opfil1Rec attribute
	 */
	public String getOpfil1Rec() {
		return opfil1Rec.getValue();
	}

	/**
	 * Setter for opfil1Rec attribute.
	 * @param opfil1Rec the new value of opfil1Rec
	 */
	public void setOpfil1Rec(String opfil1Rec) {
		this.opfil1Rec.setValue(opfil1Rec);
	}
}
