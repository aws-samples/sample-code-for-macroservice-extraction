package com.company.app.copaus1c.service;

import com.company.app.copaus1c.business.context.Copaus1cContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface Copaus1cProcess.
 * 
 * Defines application services for Copaus1cProcess
 */
public interface Copaus1cProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.COPAUS1C.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation processEnterKey.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void processEnterKey(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation markAuthFraud.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void markAuthFraud(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation processPf8Key.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void processPf8Key(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation populateAuthDetails.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void populateAuthDetails(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation returnToPrevScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void returnToPrevScreen(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation sendAuthviewScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void sendAuthviewScreen(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation receiveAuthviewScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void receiveAuthviewScreen(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation populateHeaderInfo.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void populateHeaderInfo(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation readAuthRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void readAuthRecord(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation readNextAuthRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void readNextAuthRecord(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation updateAuthDetails.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void updateAuthDetails(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation takeSyncpoint.
	 * 
	 * ****************************************************************
	 *  TAKE SYNCPOINT                                                *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void takeSyncpoint(final Copaus1cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation rollBack.
	 * 
	 * ****************************************************************
	 *  ROLLBACK THE DB CHANGES                                       *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void rollBack(final Copaus1cContext ctx, final ExecutionController ctrl);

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
	void schedulePsb(final Copaus1cContext ctx, final ExecutionController ctrl);

}
