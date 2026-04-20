package com.company.app.copaus0c.service;

import com.company.app.copaus0c.business.context.Copaus0cContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface Copaus0cProcess.
 * 
 * Defines application services for Copaus0cProcess
 */
public interface Copaus0cProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.COPAUS0C.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation processEnterKey.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void processEnterKey(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation gatherDetails.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void gatherDetails(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation processPf7Key.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void processPf7Key(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation processPf8Key.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void processPf8Key(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation processPageForward.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void processPageForward(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation getAuthorizations.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void getAuthorizations(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation repositionAuthorizations.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void repositionAuthorizations(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation populateAuthList.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void populateAuthList(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation initializeAuthData.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void initializeAuthData(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation returnToPrevScreen.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void returnToPrevScreen(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation sendPaulstScreen.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void sendPaulstScreen(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation receivePaulstScreen.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void receivePaulstScreen(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation populateHeaderInfo.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void populateHeaderInfo(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation gatherAccountDetails.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void gatherAccountDetails(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation getcardxrefByacct.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void getcardxrefByacct(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation getacctdataByacct.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void getacctdataByacct(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation getcustdataBycust.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void getcustdataBycust(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation getAuthSummary.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void getAuthSummary(final Copaus0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation schedulePsb.
	 * 
	 * ****************************************************************
	 *  SCHEDULE PSB                                                  *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void schedulePsb(final Copaus0cContext ctx, final ExecutionController ctrl);

}
