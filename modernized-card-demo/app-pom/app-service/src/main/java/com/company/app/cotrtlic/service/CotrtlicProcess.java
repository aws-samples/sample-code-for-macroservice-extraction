package com.company.app.cotrtlic.service;

import com.company.app.cotrtlic.business.context.CotrtlicContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface CotrtlicProcess.
 * 
 * Defines application services for CotrtlicProcess
 */
public interface CotrtlicProcess {

	/**
	 * Process operation _0000Main.
	 * 
	 * PROGRAM-ID.COTRTLIC.
	 *  DATE-WRITTEN.
	 *      Jan 2023.
	 *  DATE-COMPILED.
	 *      Today.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0000Main(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _0000Main1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _0000Main1(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000ReceiveMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000ReceiveMap(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1100ReceiveScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1100ReceiveScreen(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1200EditInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1200EditInputs(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1210EditArray.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1210EditArray(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1211EditArrayDesc.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1211EditArrayDesc(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1220EditTypecd.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1220EditTypecd(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1220EditTypecd1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1220EditTypecd1(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1230EditDesc.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1230EditDesc(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1230EditDesc1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1230EditDesc1(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1240EditAlphanumReqd.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1240EditAlphanumReqd(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1290CrossEdits.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1290CrossEdits(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000SendMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000SendMap(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2100ScreenInit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2100ScreenInit(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2200SetupArrayAttribs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2200SetupArrayAttribs(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2300ScreenArrayInit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2300ScreenArrayInit(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2400SetupScreenAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2400SetupScreenAttrs(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2500SetupMessage.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2500SetupMessage(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2600SendScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2600SendScreen(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _8000ReadForward.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8000ReadForward(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _8100ReadBackwards.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8100ReadBackwards(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _8100ReadBackwards1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8100ReadBackwards1(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9100CheckFilters.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100CheckFilters(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9200UpdateRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9200UpdateRecord(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9300DeleteRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9300DeleteRecord(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9400OpenForwardCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9400OpenForwardCursor(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9450CloseForwardCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9450CloseForwardCursor(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9500OpenBackwardCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9500OpenBackwardCursor(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9550CloseBackCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9550CloseBackCursor(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9998PrimingQuery.
	 * 
	 * ****************************************************************
	 * Common Db2 routines
	 * ****************************************************************
	 * ****************************************************************
	 *  CardDemo - Common Procedures for Db2
	 * ****************************************************************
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
	 * ****************************************************************
	 *  Dummy call to verify connectivity to Db2                      *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9998PrimingQuery(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9999FormatDb2Message.
	 * 
	 * ****************************************************************
	 *  Construct formatted message using DSNTIAC utility             *
	 *  This is for Db2                                               *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9999FormatDb2Message(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation yyyyStorePfkey.
	 * 
	 * ****************************************************************
	 * Common code to store PFKey
	 * ****************************************************************
	 * ****************************************************************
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
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void yyyyStorePfkey(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation sendPlainText.
	 * 
	 *  Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:59 CDT
	 * ****************************************************************
	 *  Plain text exit - Dont use in production                      *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void sendPlainText(final CotrtlicContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation sendLongText.
	 * 
	 * ****************************************************************
	 *  Display Long text and exit                                    *
	 *  This is primarily for debugging and should not be used in     *
	 *  regular course                                                *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void sendLongText(final CotrtlicContext ctx, final ExecutionController ctrl);

}
