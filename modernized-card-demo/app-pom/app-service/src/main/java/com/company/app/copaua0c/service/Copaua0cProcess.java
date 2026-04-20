package com.company.app.copaua0c.service;

import com.company.app.copaua0c.business.context.Copaua0cContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface Copaua0cProcess.
 * 
 * Defines application services for Copaua0cProcess
 */
public interface Copaua0cProcess {

	/**
	 * Process operation copaua0c.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void copaua0c(final Copaua0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2000MainProcess.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000MainProcess(final Copaua0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _2100ExtractRequestMsg.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2100ExtractRequestMsg(final Copaua0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _5500ReadAuthSummryPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5500ReadAuthSummryPostif(final Copaua0cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation _6000MakeDecision.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _6000MakeDecision(final Copaua0cContext ctx, final ExecutionController ctrl);

}
