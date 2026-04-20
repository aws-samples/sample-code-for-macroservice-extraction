package com.company.app.cbpaup0c.service;

import com.company.app.cbpaup0c.business.context.Cbpaup0cContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface Cbpaup0cProcess.
 * 
 * Defines application services for Cbpaup0cProcess
 */
public interface Cbpaup0cProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.CBPAUP0C.
	 *  AUTHOR.     AWS.
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000Initialize.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000Initialize(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000FindNextAuthSummary.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000FindNextAuthSummary(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3000FindNextAuthDtl.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3000FindNextAuthDtl(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _4000CheckIfExpired.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _4000CheckIfExpired(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _5000DeleteAuthDtl.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000DeleteAuthDtl(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _6000DeleteAuthSummary.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _6000DeleteAuthSummary(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9000TakeCheckpoint.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9000TakeCheckpoint(final Cbpaup0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9999Abend.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9999Abend(final Cbpaup0cContext ctx, final ExecutionController ctrl);

}
