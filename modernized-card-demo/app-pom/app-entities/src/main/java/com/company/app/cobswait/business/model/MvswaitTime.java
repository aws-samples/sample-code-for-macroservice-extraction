package com.company.app.cobswait.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity MvswaitTime.
<pre>
 * 
 * Legacy Documentation:<br>
 *  *****************************************************************<br>
 *   PROGRAM     : COBSWAIT.CBL<br>
 *   Application : CardDemo<br>
 *   Type        : BATCH COBOL Program<br>
 *   FUNCTION    : UTILITY PROGRAM TO WAIT (PARM IN CENTISECONDS)<br>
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
 *  -----------------------------------------------------------------<br>
</pre>
 * 
 * <p>About 'mvswaitTime' field, <br>
 *  *****************************************************************<br>
 *   PROGRAM     : COBSWAIT.CBL<br>
 *   Application : CardDemo<br>
 *   Type        : BATCH COBOL Program<br>
 *   FUNCTION    : UTILITY PROGRAM TO WAIT (PARM IN CENTISECONDS)<br>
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
 *  -----------------------------------------------------------------<br></p>
 * 
 * @see RecordEntity
 */
public class MvswaitTime extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * *****************************************************************
	 * PROGRAM     : COBSWAIT.CBL
	 * Application : CardDemo
	 * Type        : BATCH COBOL Program
	 * FUNCTION    : UTILITY PROGRAM TO WAIT (PARM IN CENTISECONDS)
	 * *****************************************************************
	 * Copyright Amazon.com, Inc. or its affiliates.
	 * All Rights Reserved.
	 * 
	 * Licensed under the Apache License, Version 2.0 (the "License").
	 * You may not use this file except in compliance with the License.
	 * You may obtain a copy of the License at
	 * 
	 * http://www.apache.org/licenses/LICENSE-2.0
	 * 
	 * Unless required by applicable law or agreed to in writing,
	 * software distributed under the License is distributed on an
	 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
	 * either express or implied. See the License for the specific
	 * language governing permissions and limitations under the License
	 * *****************************************************************
	 * -----------------------------------------------------------------
	 */
	private final Elementary mvswaitTime = new Elementary(root,new BinaryType(8, 0, "STD", false));
	
	/**
	 * Instantiate a new MvswaitTime with a default record.
	 * @param configuration the configuration
	 */
	public MvswaitTime(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new MvswaitTime bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public MvswaitTime(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mvswaitTime.
	 * @return the mvswaitTime attribute reference
	 */
	public ElementaryRangeReference getMvswaitTimeReference() {
		return mvswaitTime.getReference();
	}

	/**
	 * Getter for mvswaitTime attribute.
	 * @return mvswaitTime attribute
	 */
	public int getMvswaitTime() {
		return mvswaitTime.getValue();
	}

	/**
	 * Setter for mvswaitTime attribute.
	 * @param mvswaitTime the new value of mvswaitTime
	 */
	public void setMvswaitTime(int mvswaitTime) {
		this.mvswaitTime.setValue(mvswaitTime);
	}
}
