package com.company.app.cbtrn01c.service;

import com.company.app.cbtrn01c.business.context.Cbtrn01cContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface Cbtrn01cProcess.
 * 
 * Defines application services for Cbtrn01cProcess
 */
public interface Cbtrn01cProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.CBTRN01C.
	 *  AUTHOR.        AWS.
	 * *****************************************************************
	 *  Program     : CBTRN01C.CBL
	 *  Application : CardDemo
	 *  Type        : BATCH COBOL Program
	 *  Function    : Post the records from daily transaction file.
	 * *****************************************************************
	 *  Copyright Amazon.com, Inc. or its affiliates.
	 *  All Rights Reserved.
	 *  Licensed under the Apache License, Version 2.0 (the \"License\").
	 *  You may not use this file except in compliance with the License.
	 *  You may obtain a copy of the License at
	 *     http://www.apache.org/licenses/LICENSE-2.0
	 *  Unless required by applicable law or agreed to in writing,
	 *  software distributed under the License is distributed on an
	 *  \"AS IS\" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
	 *  either express or implied. See the License for the specific
	 *  language governing permissions and limitations under the License
	 * *****************************************************************
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000DalytranGetNext.
	 * 
	 * ****************************************************************
	 *  READS FILE                                                    *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000DalytranGetNext(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000LookupXref.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000LookupXref(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3000ReadAccount.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3000ReadAccount(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0000DalytranOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0000DalytranOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0100CustfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0100CustfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0200XreffileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0200XreffileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0300CardfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0300CardfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0400AcctfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0400AcctfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0500TranfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0500TranfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9000DalytranClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9000DalytranClose(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9100CustfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100CustfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9200XreffileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9200XreffileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9300CardfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9300CardfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9400AcctfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9400AcctfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9500TranfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9500TranfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation zAbendProgram.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void zAbendProgram(final Cbtrn01cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation zDisplayIoStatus.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void zDisplayIoStatus(final Cbtrn01cContext ctx, final ExecutionController ctrl);

}
