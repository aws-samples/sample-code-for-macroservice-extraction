package com.company.app.paudblod.service;

import com.company.app.paudblod.business.context.PaudblodContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface PaudblodProcess.
 * 
 * Defines application services for PaudblodProcess
 */
public interface PaudblodProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.PAUDBLOD.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation mainPara1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara1(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000Initialize.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000Initialize(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000ReadRootSegFile.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000ReadRootSegFile(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2100InsertRootSeg.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2100InsertRootSeg(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3000ReadChildSegFile.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3000ReadChildSegFile(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3100InsertChildSeg.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3100InsertChildSeg(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3200InsertImsCall.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3200InsertImsCall(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _4000FileClose.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _4000FileClose(final PaudblodContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9999Abend.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9999Abend(final PaudblodContext ctx, final ExecutionController ctrl);

}
