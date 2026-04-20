package com.company.app.dbunldgs.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity Opfil1Rec.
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
 *      SELECT OPFILE1 ASSIGN TO OUTFIL1<br>
 *      ORGANIZATION IS SEQUENTIAL<br>
 *      ACCESS MODE  IS SEQUENTIAL<br>
 *      FILE STATUS IS WS-OUTFL1-STATUS.<br>
 *  <br>
 *      SELECT OPFILE2 ASSIGN TO OUTFIL2<br>
 *      ORGANIZATION IS SEQUENTIAL<br>
 *      ACCESS MODE  IS SEQUENTIAL<br>
 *      FILE STATUS IS WS-OUTFL2-STATUS.<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
 *  <br>
 *  FILE SECTION.<br>
 *  FD OPFILE1.<br>
 *  01 OPFIL1-REC                    PIC X(100).<br>
 *  FD OPFILE2.<br>
 *  01 OPFIL2-REC.<br>
 *     05 ROOT-SEG-KEY               PIC S9(11) COMP-3.<br>
 *     05 CHILD-SEG-REC              PIC X(200).<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
</pre>
 * 
 * <p>About 'opfil1Rec' field, <br>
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
 *      SELECT OPFILE1 ASSIGN TO OUTFIL1<br>
 *      ORGANIZATION IS SEQUENTIAL<br>
 *      ACCESS MODE  IS SEQUENTIAL<br>
 *      FILE STATUS IS WS-OUTFL1-STATUS.<br>
 *  <br>
 *      SELECT OPFILE2 ASSIGN TO OUTFIL2<br>
 *      ORGANIZATION IS SEQUENTIAL<br>
 *      ACCESS MODE  IS SEQUENTIAL<br>
 *      FILE STATUS IS WS-OUTFL2-STATUS.<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br>
 *  <br>
 *  FILE SECTION.<br>
 *  FD OPFILE1.<br>
 *  01 OPFIL1-REC                    PIC X(100).<br>
 *  FD OPFILE2.<br>
 *  01 OPFIL2-REC.<br>
 *     05 ROOT-SEG-KEY               PIC S9(11) COMP-3.<br>
 *     05 CHILD-SEG-REC              PIC X(200).<br>
 *  <br>
 *  ----------------------------------------------------------------*<br>
 *  ----------------------------------------------------------------*<br></p>
 * 
 * @see RecordEntity
 */
public class Opfil1Rec extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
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
	 * SELECT OPFILE1 ASSIGN TO OUTFIL1
	 * ORGANIZATION IS SEQUENTIAL
	 * ACCESS MODE  IS SEQUENTIAL
	 * FILE STATUS IS WS-OUTFL1-STATUS.
	 * 
	 * SELECT OPFILE2 ASSIGN TO OUTFIL2
	 * ORGANIZATION IS SEQUENTIAL
	 * ACCESS MODE  IS SEQUENTIAL
	 * FILE STATUS IS WS-OUTFL2-STATUS.
	 * 
	 * ----------------------------------------------------------------*
	 * ----------------------------------------------------------------*
	 * 
	 * FILE SECTION.
	 * FD OPFILE1.
	 * 01 OPFIL1-REC                    PIC X(100).
	 * FD OPFILE2.
	 * 01 OPFIL2-REC.
	 * 05 ROOT-SEG-KEY               PIC S9(11) COMP-3.
	 * 05 CHILD-SEG-REC              PIC X(200).
	 * 
	 * ----------------------------------------------------------------*
	 * ----------------------------------------------------------------*
	 */
	private final Elementary opfil1Rec = new Elementary(root,new AlphanumericType(100));
	
	/**
	 * Instantiate a new Opfil1Rec with a default record.
	 * @param configuration the configuration
	 */
	public Opfil1Rec(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Opfil1Rec bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Opfil1Rec(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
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
