
package com.company.app.cbtrn01c.service.impl;

import com.company.app.cbtrn01c.business.context.Cbtrn01cContext;
import com.company.app.cbtrn01c.service.Cbtrn01cProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.io.IndexedFile;
import com.netfective.bluage.gapwalk.rt.io.OpenMode;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Cbtrn01cProcessImpl
 * 
 * Defines application services for Cbtrn01cProcess
 * @see Cbtrn01cProcess
 */
@Service("com.company.app.cbtrn01c.service.Cbtrn01cProcess")
@Lazy

public class Cbtrn01cProcessImpl implements Cbtrn01cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Cbtrn01cProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.CBTRN01C.
	 *  AUTHOR.        AWS.
	 * *****************************************************************
	 *  Program     : CBTRN01C.CBL
	 *  Application : CardDemo
	 *  Type        : BATCH COBOL Program
	 *  Function    : Post the records from daily transaction file.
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
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		DisplayUtils.display(ctx, ctrl, LOGGER, "START OF EXECUTION OF PROGRAM CBTRN01C");
		_0000DalytranOpen(ctx, ctrl);
		_0100CustfileOpen(ctx, ctrl);
		_0200XreffileOpen(ctx, ctrl);
		_0300CardfileOpen(ctx, ctrl);
		_0400AcctfileOpen(ctx, ctrl);
		_0500TranfileOpen(ctx, ctrl);
		while (DataUtils.compare(ctx.getEndOfDailyTransFile().getEndOfDailyTransFileReference(), "Y") != 0) {
			if (DataUtils.compare(ctx.getEndOfDailyTransFile().getEndOfDailyTransFileReference(), "N") == 0) {
				_1000DalytranGetNext(ctx, ctrl);
				if (DataUtils.compare(ctx.getEndOfDailyTransFile().getEndOfDailyTransFileReference(), "N") == 0) {
					DisplayUtils.display(ctx, ctrl, LOGGER, "{}" , DataUtils.toString(ctx.getDalytranRecord().getBytes()));
				} 
				ctx.getWsMiscVariables().setWsXrefReadStatus(0);
				ctx.getCardXrefRecord().getXrefCardNumReference().setValue(ctx.getDalytranRecord().getDalytranCardNumReference());
				_2000LookupXref(ctx, ctrl);
				if (NumberUtils.eq(ctx.getWsMiscVariables().getWsXrefReadStatusReference(), 0)) {
					ctx.getWsMiscVariables().setWsAcctReadStatus(0);
					ctx.getAccountRecord().setAcctId(ctx.getCardXrefRecord().getXrefAcctId());
					_3000ReadAccount(ctx, ctrl);
					if (NumberUtils.ne(ctx.getWsMiscVariables().getWsAcctReadStatusReference(), 0)) {
						DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}{}" , "ACCOUNT " , ctx.getAccountRecord().getAcctIdReference().getDisplayValue(String.class) , " NOT FOUND");
					} 
				} else {
					DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}{}{}" , "CARD NUMBER " , ctx.getDalytranRecord().getDalytranCardNum() , " COULD NOT BE VERIFIED. SKIPPING TRANSACTION ID-" , ctx.getDalytranRecord().getDalytranId());
				}
			} 
		}
		_9000DalytranClose(ctx, ctrl);
		_9100CustfileClose(ctx, ctrl);
		_9200XreffileClose(ctx, ctrl);
		_9300CardfileClose(ctx, ctrl);
		_9400AcctfileClose(ctx, ctrl);
		_9500TranfileClose(ctx, ctrl);
		DisplayUtils.display(ctx, ctrl, LOGGER, "END OF EXECUTION OF PROGRAM CBTRN01C");
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		}
	}

	/**
	 * Process operation _1000DalytranGetNext.
	 * 
	 * ****************************************************************
	 *  READS FILE                                                    *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1000DalytranGetNext(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		SequentialFile dalytranFile = ctx.getDalytranFileHandler(ctrl.getExecutionContext()); 
		boolean result = false; 
		result = dalytranFile.read();
		if (result) {
			ctx.getDalytranRecord().setBytes(ctx.getDalytranFile().getFdTranRecordReference().getBytes());
		} 
		if (DataUtils.compare("00", ctx.getDalytranStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			if (DataUtils.compare("10", ctx.getDalytranStatus()) == 0) {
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
				ctx.getEndOfDailyTransFile().setEndOfDailyTransFile("Y");
			} else {
				DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING DAILY TRANSACTION FILE");
				ctx.getIoStatus().setBytes(ctx.getDalytranStatus().getBytes());
				zDisplayIoStatus(ctx, ctrl);
				zAbendProgram(ctx, ctrl);
			}
		}
	}

	/**
	 * Process operation _2000LookupXref.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2000LookupXref(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		boolean invalidKey = false; 
		IndexedFile xrefFile = ctx.getXrefFileHandler(ctrl.getExecutionContext()); 
		ctx.getXrefFile().getFdXrefCardNumReference().setValue(ctx.getCardXrefRecord().getXrefCardNumReference());
		xrefFile.read(ctx.getXrefFile().getFdXrefCardNumReference());
		invalidKey = xrefFile.isInvalidKey();
		if (invalidKey) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "INVALID CARD NUMBER FOR XREF");
			ctx.getWsMiscVariables().setWsXrefReadStatus(4);
		} else {
			ctx.getCardXrefRecord().setBytes(ctx.getXrefFile().getFdXreffileRecReference().getBytes());
			DisplayUtils.display(ctx, ctrl, LOGGER, "SUCCESSFUL READ OF XREF");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "CARD NUMBER: " , ctx.getCardXrefRecord().getXrefCardNum());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ACCOUNT ID : " , ctx.getCardXrefRecord().getXrefAcctIdReference().getDisplayValue(String.class));
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "CUSTOMER ID: " , ctx.getCardXrefRecord().getXrefCustIdReference().getDisplayValue(String.class));
		}
	}

	/**
	 * Process operation _3000ReadAccount.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3000ReadAccount(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile accountFile = ctx.getAccountFileHandler(ctrl.getExecutionContext()); 
		boolean invalidKey = false; 
		ctx.getAccountFile().setFdAcctId(ctx.getAccountRecord().getAcctId());
		accountFile.read(ctx.getAccountFile().getFdAcctIdReference());
		invalidKey = accountFile.isInvalidKey();
		if (invalidKey) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "INVALID ACCOUNT NUMBER FOUND");
			ctx.getWsMiscVariables().setWsAcctReadStatus(4);
		} else {
			ctx.getAccountRecord().setBytes(ctx.getAccountFile().getFdAcctfileRecReference().getBytes());
			DisplayUtils.display(ctx, ctrl, LOGGER, "SUCCESSFUL READ OF ACCOUNT FILE");
		}
	}

	/**
	 * Process operation _0000DalytranOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0000DalytranOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		SequentialFile dalytranFile = ctx.getDalytranFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		dalytranFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getDalytranStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING DAILY TRANSACTION FILE");
			ctx.getIoStatus().setBytes(ctx.getDalytranStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0100CustfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0100CustfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile customerFile = ctx.getCustomerFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		customerFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getCustfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING CUSTOMER FILE");
			ctx.getIoStatus().setBytes(ctx.getCustfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0200XreffileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0200XreffileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile xrefFile = ctx.getXrefFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		xrefFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getXreffileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING CROSS REF FILE");
			ctx.getIoStatus().setBytes(ctx.getXreffileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0300CardfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0300CardfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile cardFile = ctx.getCardFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		cardFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getCardfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING CARD FILE");
			ctx.getIoStatus().setBytes(ctx.getCardfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0400AcctfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0400AcctfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile accountFile = ctx.getAccountFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		accountFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getAcctfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING ACCOUNT FILE");
			ctx.getIoStatus().setBytes(ctx.getAcctfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0500TranfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0500TranfileOpen(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile transactFile = ctx.getTransactFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		transactFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getTranfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING TRANSACTION FILE");
			ctx.getIoStatus().setBytes(ctx.getTranfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9000DalytranClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9000DalytranClose(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		SequentialFile dalytranFile = ctx.getDalytranFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		dalytranFile.close();
		if (DataUtils.compare("00", ctx.getDalytranStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING CUSTOMER FILE");
			ctx.getIoStatus().setBytes(ctx.getCustfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9100CustfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9100CustfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile customerFile = ctx.getCustomerFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		customerFile.close();
		if (DataUtils.compare("00", ctx.getCustfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING CUSTOMER FILE");
			ctx.getIoStatus().setBytes(ctx.getCustfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9200XreffileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9200XreffileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile xrefFile = ctx.getXrefFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		xrefFile.close();
		if (DataUtils.compare("00", ctx.getXreffileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING CROSS REF FILE");
			ctx.getIoStatus().setBytes(ctx.getXreffileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9300CardfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9300CardfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile cardFile = ctx.getCardFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		cardFile.close();
		if (DataUtils.compare("00", ctx.getCardfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING CARD FILE");
			ctx.getIoStatus().setBytes(ctx.getCardfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9400AcctfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9400AcctfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile accountFile = ctx.getAccountFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		accountFile.close();
		if (DataUtils.compare("00", ctx.getAcctfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING ACCOUNT FILE");
			ctx.getIoStatus().setBytes(ctx.getAcctfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9500TranfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9500TranfileClose(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		IndexedFile transactFile = ctx.getTransactFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		transactFile.close();
		if (DataUtils.compare("00", ctx.getTranfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING TRANSACTION FILE");
			ctx.getIoStatus().setBytes(ctx.getTranfileStatus().getBytes());
			zDisplayIoStatus(ctx, ctrl);
			zAbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation zAbendProgram.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void zAbendProgram(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
		DisplayUtils.display(ctx, ctrl, LOGGER, "ABENDING PROGRAM");
		ctx.getTiming().setTiming(0);
		ctx.getAbcode().setAbcode(999);
		ctrl.callSubProgram("CEE3ABD", CallBuilder.newInstance()
			.byReference(ctx.getAbcode().getAbcodeReference())
			.byReference(ctx.getTiming().getTimingReference())
			.getArguments(), ctx);
	}

	/**
	 * Process operation zDisplayIoStatus.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void zDisplayIoStatus(final Cbtrn01cContext ctx, final ExecutionController ctrl) {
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
		Ver: CardDemo_v2.0-25-gdb72e6b-235 Date: 2025-04-29 11:01:28 CDT */
		return;
	}

}
