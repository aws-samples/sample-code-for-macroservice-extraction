
package com.company.app.cbact03c.service.impl;

import com.company.app.cbact03c.business.context.Cbact03cContext;
import com.company.app.cbact03c.service.Cbact03cProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.io.IndexedFile;
import com.netfective.bluage.gapwalk.rt.io.OpenMode;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Cbact03cProcessImpl
 * 
 * Defines application services for Cbact03cProcess
 * @see Cbact03cProcess
 */
@Service("com.company.app.cbact03c.service.Cbact03cProcess")
@Lazy

public class Cbact03cProcessImpl implements Cbact03cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Cbact03cProcessImpl.class);


	/**
	 * Process operation procedureDivision.
	 * 
	 * PROGRAM-ID.CBACT03C.
	 *  AUTHOR.        AWS.
	 * *****************************************************************
	 *  Program     : CBACT03C.CBL
	 *  Application : CardDemo
	 *  Type        : BATCH COBOL Program
	 *  Function    : Read and print account cross reference data file.
	 * *****************************************************************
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
	 * *****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void procedureDivision(final Cbact03cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		DisplayUtils.display(ctx, ctrl, LOGGER, "START OF EXECUTION OF PROGRAM CBACT03C");
		_0000XreffileOpen(ctx, ctrl);
		while (DataUtils.compare(ctx.getEndOfFile().getEndOfFileReference(), "Y") != 0) {
			if (DataUtils.compare(ctx.getEndOfFile().getEndOfFileReference(), "N") == 0) {
				_1000XreffileGetNext(ctx, ctrl);
				if (DataUtils.compare(ctx.getEndOfFile().getEndOfFileReference(), "N") == 0) {
					DisplayUtils.display(ctx, ctrl, LOGGER, "{}" , DataUtils.toString(ctx.getCardXrefRecord().getBytes()));
				} 
			} 
		}
		_9000XreffileClose(ctx, ctrl);
		DisplayUtils.display(ctx, ctrl, LOGGER, "END OF EXECUTION OF PROGRAM CBACT03C");
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		}
	}

	/**
	 * Process operation _1000XreffileGetNext.
	 * 
	 * ****************************************************************
	 *  I/O ROUTINES TO ACCESS A KSDS, VSAM DATA SET...               *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1000XreffileGetNext(final Cbact03cContext ctx, final ExecutionController ctrl) {
		boolean result = false; 
		IndexedFile xreffileFile = ctx.getXreffileFileHandler(ctrl.getExecutionContext()); 
		result = xreffileFile.read();
		if (result) {
			ctx.getCardXrefRecord().setBytes(ctx.getXreffileFile().getFdXreffileRecReference().getBytes());
		} 
		if (DataUtils.compare("00", ctx.getXreffileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}" , DataUtils.toString(ctx.getCardXrefRecord().getBytes()));
		} else {
			if (DataUtils.compare("10", ctx.getXreffileStatus()) == 0) {
				ctx.getApplResult().setApplResult(16);
			} else {
				ctx.getApplResult().setApplResult(12);
			}
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			if (ctx.getApplResult().isApplEof()) {
				ctx.getEndOfFile().setEndOfFile("Y");
			} else {
				DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING XREFFILE");
				ctx.getIoStatus().setBytes(ctx.getXreffileStatus().getBytes());
				_9910DisplayIoStatus(ctx, ctrl);
				_9999AbendProgram(ctx, ctrl);
			}
		}
	}

	/**
	 * Process operation _0000XreffileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0000XreffileOpen(final Cbact03cContext ctx, final ExecutionController ctrl) {
		IndexedFile xreffileFile = ctx.getXreffileFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		xreffileFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getXreffileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING XREFFILE");
			ctx.getIoStatus().setBytes(ctx.getXreffileStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9000XreffileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9000XreffileClose(final Cbact03cContext ctx, final ExecutionController ctrl) {
		IndexedFile xreffileFile = ctx.getXreffileFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		xreffileFile.close();
		if (DataUtils.compare("00", ctx.getXreffileStatus()) == 0) {
			ctx.getApplResult().setApplResult(ctx.getApplResult().getApplResult() - ctx.getApplResult().getApplResult());
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING XREFFILE");
			ctx.getIoStatus().setBytes(ctx.getXreffileStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9999AbendProgram.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9999AbendProgram(final Cbact03cContext ctx, final ExecutionController ctrl) {
		DisplayUtils.display(ctx, ctrl, LOGGER, "ABENDING PROGRAM");
		ctx.getTiming().setTiming(0);
		ctx.getAbcode().setAbcode(999);
		ctrl.callSubProgram("CEE3ABD", CallBuilder.newInstance()
			.byReference(ctx.getAbcode().getAbcodeReference())
			.byReference(ctx.getTiming().getTimingReference())
			.getArguments(), ctx);
	}

	/**
	 * Process operation _9910DisplayIoStatus.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9910DisplayIoStatus(final Cbact03cContext ctx, final ExecutionController ctrl) {
		if (!(DataUtils.isNumeric(ctx.getIoStatus())) || DataUtils.compare(ctx.getIoStatus().getIoStat1Reference(), "9") == 0) {
			ctx.getIoStatus04().setBytes(ctx.getIoStatus().getIoStat1Reference().getBytes(), 0, 1);
			ctx.getGroup1().setTwoBytesBinary(0);
			ctx.getGroup1().getTwoBytesRightReference().setValue(ctx.getIoStatus().getIoStat2Reference());
			ctx.getIoStatus04().setIoStatus0403(ctx.getGroup1().getTwoBytesBinary());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "FILE STATUS IS: NNNN" , DataUtils.toString(ctx.getIoStatus04().getBytes()));
		} else {
			ctx.getIoStatus04().setBytes(DataUtils.getBytes("0000"));
			ctx.getIoStatus04().setBytes(ctx.getIoStatus().getBytes(), 2, 2);
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "FILE STATUS IS: NNNN" , DataUtils.toString(ctx.getIoStatus04().getBytes()));
		}
		
		/* 
		Ver: CardDemo_v2.0-25-gdb72e6b-235 Date: 2025-04-29 11:01:27 CDT */
		return;
	}

}
