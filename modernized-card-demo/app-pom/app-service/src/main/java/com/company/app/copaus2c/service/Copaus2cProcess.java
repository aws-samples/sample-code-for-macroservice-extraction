package com.company.app.copaus2c.service;

import com.company.app.copaus2c.business.context.Copaus2cContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface Copaus2cProcess.
 * 
 * Defines application services for Copaus2cProcess
 */
public interface Copaus2cProcess {

	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.COPAUS2C.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(final Copaus2cContext ctx, final ExecutionController ctrl);

	/**
	 * Process operation fraudUpdate.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void fraudUpdate(final Copaus2cContext ctx, final ExecutionController ctrl);

}
