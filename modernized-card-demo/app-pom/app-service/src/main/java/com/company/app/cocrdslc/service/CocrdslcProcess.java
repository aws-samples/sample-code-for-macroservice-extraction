package com.company.app.cocrdslc.service;

import com.company.app.cocrdslc.business.context.CocrdslcContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface CocrdslcProcess.
 * 
 * Defines application services for CocrdslcProcess
 */
public interface CocrdslcProcess {

	/**
	 * Process operation cocrdslc.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void cocrdslc(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation commonReturn.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void commonReturn(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000SendMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000SendMap(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1100ScreenInit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1100ScreenInit(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1200SetupScreenVars.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1200SetupScreenVars(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1300SetupScreenAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1300SetupScreenAttrs(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1400SendScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1400SendScreen(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000ProcessInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000ProcessInputs(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2100ReceiveMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2100ReceiveMap(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2200EditMapInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2200EditMapInputs(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2210EditAccount.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2210EditAccount(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2220EditCard.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2220EditCard(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9100GetcardByacctcard.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100GetcardByacctcard(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9150GetcardByacct.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9150GetcardByacct(final CocrdslcContext ctx, final ExecutionController ctrl);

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
	void sendLongText(final CocrdslcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation sendPlainText.
	 * 
	 * ****************************************************************
	 *  Plain text exit - Dont use in production                      *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void sendPlainText(final CocrdslcContext ctx, final ExecutionController ctrl);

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
	void yyyyStorePfkey(final CocrdslcContext ctx, final ExecutionController ctrl);

}
