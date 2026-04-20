package com.company.app.paudbunl.service;

import com.company.app.paudbunl.business.context.PaudbunlContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface PaudbunlProcess.
 * 
 * Defines application services for PaudbunlProcess
 */
public interface PaudbunlProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.PAUDBUNL.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final PaudbunlContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation mainPara1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara1(final PaudbunlContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000Initialize.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000Initialize(final PaudbunlContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000FindNextAuthSummary.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000FindNextAuthSummary(final PaudbunlContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3000FindNextAuthDtl.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3000FindNextAuthDtl(final PaudbunlContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _4000FileClose.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _4000FileClose(final PaudbunlContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9999Abend.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9999Abend(final PaudbunlContext ctx, final ExecutionController ctrl);

}
