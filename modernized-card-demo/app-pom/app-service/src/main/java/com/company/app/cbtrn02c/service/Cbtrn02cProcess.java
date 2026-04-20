package com.company.app.cbtrn02c.service;

import com.company.app.cbtrn02c.business.context.Cbtrn02cContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface Cbtrn02cProcess.
 * 
 * Defines application services for Cbtrn02cProcess
 */
public interface Cbtrn02cProcess {

	/**
	 * Process operation procedureDivision.
	 * 
	 * PROGRAM-ID.CBTRN02C.
	 *  AUTHOR.        AWS.
	 * *****************************************************************
	 *  Program     : CBTRN02C.CBL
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
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void procedureDivision(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0000DalytranOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0000DalytranOpen(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0100TranfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0100TranfileOpen(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0200XreffileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0200XreffileOpen(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0300DalyrejsOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0300DalyrejsOpen(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0400AcctfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0400AcctfileOpen(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0500TcatbalfOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0500TcatbalfOpen(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000DalytranGetNext.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000DalytranGetNext(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1500ValidateTran.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1500ValidateTran(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1500ALookupXref.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1500ALookupXref(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1500BLookupAcct.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1500BLookupAcct(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000PostTransaction.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000PostTransaction(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2500WriteRejectRec.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2500WriteRejectRec(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2700UpdateTcatbal.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2700UpdateTcatbal(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2700ACreateTcatbalRec.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2700ACreateTcatbalRec(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2700BUpdateTcatbalRec.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2700BUpdateTcatbalRec(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2800UpdateAccountRec.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2800UpdateAccountRec(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2900WriteTransactionFile.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2900WriteTransactionFile(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9000DalytranClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9000DalytranClose(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9100TranfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100TranfileClose(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9200XreffileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9200XreffileClose(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9300DalyrejsClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9300DalyrejsClose(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9400AcctfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9400AcctfileClose(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9500TcatbalfClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9500TcatbalfClose(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation zGetDb2FormatTimestamp.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void zGetDb2FormatTimestamp(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9999AbendProgram.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9999AbendProgram(final Cbtrn02cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9910DisplayIoStatus.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9910DisplayIoStatus(final Cbtrn02cContext ctx, final ExecutionController ctrl);

}
