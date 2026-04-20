package com.company.app.cocrdupc.service;

import com.company.app.cocrdupc.business.context.CocrdupcContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface CocrdupcProcess.
 * 
 * Defines application services for CocrdupcProcess
 */
public interface CocrdupcProcess {

	/**
	 * Process operation cocrdupc.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void cocrdupc(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation commonReturn.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void commonReturn(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000ProcessInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000ProcessInputs(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1100ReceiveMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1100ReceiveMap(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1200EditMapInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1200EditMapInputs(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1210EditAccount.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1210EditAccount(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1220EditCard.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1220EditCard(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1230EditName.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1230EditName(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1240EditCardstatus.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1240EditCardstatus(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1250EditExpiryMon.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1250EditExpiryMon(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1260EditExpiryYear.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1260EditExpiryYear(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3000SendMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3000SendMap(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3100ScreenInit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3100ScreenInit(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3200SetupScreenVars.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3200SetupScreenVars(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3250SetupInfomsg.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3250SetupInfomsg(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3300SetupScreenAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3300SetupScreenAttrs(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3400SendScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3400SendScreen(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9000ReadData.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9000ReadData(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9100GetcardByacctcard.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100GetcardByacctcard(final CocrdupcContext ctx, final ExecutionController ctrl);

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
	void yyyyStorePfkey(final CocrdupcContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation abendRoutine.
	 * 
	 *  Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:59 CDT
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void abendRoutine(final CocrdupcContext ctx, final ExecutionController ctrl);

}
