package com.company.app.dbunldgs.service;

import com.company.app.dbunldgs.business.context.DbunldgsContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface DbunldgsProcess.
 * 
 * Defines application services for DbunldgsProcess
 */
public interface DbunldgsProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.DBUNLDGS.
	 *  AUTHOR.     AWS.
	 *     SELECT OPFILE1 ASSIGN TO OUTFIL1
	 *     ORGANIZATION IS SEQUENTIAL
	 *     ACCESS MODE  IS SEQUENTIAL
	 *     FILE STATUS IS WS-OUTFL1-STATUS.
	 *     SELECT OPFILE2 ASSIGN TO OUTFIL2
	 *     ORGANIZATION IS SEQUENTIAL
	 *     ACCESS MODE  IS SEQUENTIAL
	 *     FILE STATUS IS WS-OUTFL2-STATUS.
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation mainPara1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara1(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _1000Initialize.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000Initialize(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000FindNextAuthSummary.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000FindNextAuthSummary(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3000FindNextAuthDtl.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3000FindNextAuthDtl(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3100InsertParentSegGsam.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3100InsertParentSegGsam(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _3200InsertChildSegGsam.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3200InsertChildSegGsam(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _4000FileClose.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _4000FileClose(final DbunldgsContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _9999Abend.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9999Abend(final DbunldgsContext ctx, final ExecutionController ctrl);

}
