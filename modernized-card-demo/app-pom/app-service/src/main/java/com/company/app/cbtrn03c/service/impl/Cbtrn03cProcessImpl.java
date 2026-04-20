
package com.company.app.cbtrn03c.service.impl;

import com.company.app.cbtrn03c.business.context.Cbtrn03cContext;
import com.company.app.cbtrn03c.service.Cbtrn03cProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.io.IndexedFile;
import com.netfective.bluage.gapwalk.rt.io.OpenMode;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Cbtrn03cProcessImpl
 * 
 * Defines application services for Cbtrn03cProcess
 * @see Cbtrn03cProcess
 */
@Service("com.company.app.cbtrn03c.service.Cbtrn03cProcess")
@Lazy

public class Cbtrn03cProcessImpl implements Cbtrn03cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Cbtrn03cProcessImpl.class);


	/**
	 * Process operation procedureDivision.
	 * 
	 * PROGRAM-ID.CBTRN03C.
	 *  AUTHOR.        AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void procedureDivision(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		procedureDivision1(ctx, ctrl);
		_9000TranfileClose(ctx, ctrl);
		_9100ReptfileClose(ctx, ctrl);
		_9200CardxrefClose(ctx, ctrl);
		_9300TrantypeClose(ctx, ctrl);
		_9400TrancatgClose(ctx, ctrl);
		_9500DateparmClose(ctx, ctrl);
		DisplayUtils.display(ctx, ctrl, LOGGER, "END OF EXECUTION OF PROGRAM CBTRN03C");
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		}
	}

	/**
	 * Process operation procedureDivision1.
	 * 
	 * *****************************************************************
	 *  Program     : CBTRN03C.CBL
	 *  Application : CardDemo
	 *  Type        : BATCH COBOL Program
	 *  Function    : Print the transaction detail report.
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
	public void procedureDivision1(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		DisplayUtils.display(ctx, ctrl, LOGGER, "START OF EXECUTION OF PROGRAM CBTRN03C");
		_0000TranfileOpen(ctx, ctrl);
		_0100ReptfileOpen(ctx, ctrl);
		_0200CardxrefOpen(ctx, ctrl);
		_0300TrantypeOpen(ctx, ctrl);
		_0400TrancatgOpen(ctx, ctrl);
		_0500DateparmOpen(ctx, ctrl);
		_0550DateparmRead(ctx, ctrl);
		while (DataUtils.compare(ctx.getEndOfFile().getEndOfFileReference(), "Y") != 0) {
			if (DataUtils.compare(ctx.getEndOfFile().getEndOfFileReference(), "N") == 0) {
				_1000TranfileGetNext(ctx, ctrl);
				if (DataUtils.compare(ctx.getTranRecord().getTranProcTsReference().getBytes(0, 10), ctx.getWsDateparmRecord().getWsStartDateReference()) >= 0 && DataUtils.compare(ctx.getTranRecord().getTranProcTsReference().getBytes(0, 10), ctx.getWsDateparmRecord().getWsEndDateReference()) <= 0) {
					
					/* 
					Do nothing */
					if (DataUtils.compare(ctx.getEndOfFile().getEndOfFileReference(), "N") == 0) {
						DisplayUtils.display(ctx, ctrl, LOGGER, "{}" , DataUtils.toString(ctx.getTranRecord().getBytes()));
						if (DataUtils.compare(ctx.getWsReportVars().getWsCurrCardNumReference(), ctx.getTranRecord().getTranCardNumReference()) != 0) {
							if (DataUtils.compare(ctx.getWsReportVars().getWsFirstTimeReference(), "N") == 0) {
								_1120WriteAccountTotals(ctx, ctrl);
							} 
							ctx.getWsReportVars().getWsCurrCardNumReference().setValue(ctx.getTranRecord().getTranCardNumReference());
							ctx.getXrefFile().getFdXrefCardNumReference().setValue(ctx.getTranRecord().getTranCardNumReference());
							_1500ALookupXref(ctx, ctrl);
						} 
						ctx.getTrantypeFile().getFdTranTypeReference().setValue(ctx.getTranRecord().getTranTypeCdReference());
						_1500BLookupTrantype(ctx, ctrl);
						ctx.getTrancatgFile().getFdTranTypeCdReference().setValue(ctx.getTranRecord().getTranTypeCdReference());
						ctx.getTrancatgFile().setFdTranCatCd(ctx.getTranRecord().getTranCatCd());
						_1500CLookupTrancatg(ctx, ctrl);
						_1100WriteTransactionReport(ctx, ctrl);
					} else {
						DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "TRAN-AMT " , ctx.getTranRecord().getTranAmtReference().getDisplayValue(String.class));
						DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "WS-PAGE-TOTAL" , ctx.getWsReportVars().getWsPageTotalReference().getDisplayValue(String.class));
						ctx.getWsReportVars().setWsPageTotal(ctx.getWsReportVars().getWsPageTotal().add(ctx.getTranRecord().getTranAmt()));
						ctx.getWsReportVars().setWsAccountTotal(ctx.getWsReportVars().getWsAccountTotal().add(ctx.getTranRecord().getTranAmt()));
						_1110WritePageTotals(ctx, ctrl);
						_1110WriteGrandTotals(ctx, ctrl);
					}
				} else {
					return;
				}
			} 
		}
	}

	/**
	 * Process operation _0550DateparmRead.
	 * 
	 *  Read the date parameter file.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0550DateparmRead(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile dateParmsFile = ctx.getDateParmsFileHandler(ctrl.getExecutionContext()); 
		boolean result = false; 
		result = dateParmsFile.read();
		if (result) {
			ctx.getWsDateparmRecord().setBytes(ctx.getDateParmsFile().getFdDateparmRecReference().getBytes());
		} 
		if (DataUtils.compare("00", ctx.getDateparmStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else if (DataUtils.compare("10", ctx.getDateparmStatus()) == 0) {
			ctx.getApplResult().setApplResult(16);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}{}{}" , "Reporting from " , ctx.getWsDateparmRecord().getWsStartDate() , " to " , ctx.getWsDateparmRecord().getWsEndDate());
		} else {
			if (ctx.getApplResult().isApplEof()) {
				ctx.getEndOfFile().setEndOfFile("Y");
			} else {
				DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING DATEPARM FILE");
				ctx.getIoStatus().setBytes(ctx.getDateparmStatus().getBytes());
				_9910DisplayIoStatus(ctx, ctrl);
				_9999AbendProgram(ctx, ctrl);
			}
		}
	}

	/**
	 * Process operation _1000TranfileGetNext.
	 * 
	 * ****************************************************************
	 *  I/O ROUTINES TO ACCESS A KSDS, VSAM DATA SET...               *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1000TranfileGetNext(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		boolean result = false; 
		SequentialFile transactFile = ctx.getTransactFileHandler(ctrl.getExecutionContext()); 
		result = transactFile.read();
		if (result) {
			ctx.getTranRecord().setBytes(ctx.getTransactFile().getFdTranfileRecReference().getBytes());
		} 
		if (DataUtils.compare("00", ctx.getTranfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else if (DataUtils.compare("10", ctx.getTranfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(16);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			if (ctx.getApplResult().isApplEof()) {
				ctx.getEndOfFile().setEndOfFile("Y");
			} else {
				DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING TRANSACTION FILE");
				ctx.getIoStatus().setBytes(ctx.getTranfileStatus().getBytes());
				_9910DisplayIoStatus(ctx, ctrl);
				_9999AbendProgram(ctx, ctrl);
			}
		}
	}

	/**
	 * Process operation _1100WriteTransactionReport.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1100WriteTransactionReport(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		if (DataUtils.compare(ctx.getWsReportVars().getWsFirstTimeReference(), "Y") == 0) {
			ctx.getWsReportVars().setWsFirstTime("N");
			ctx.getReportNameHeader().getReptStartDateReference().setValue(ctx.getWsDateparmRecord().getWsStartDateReference());
			ctx.getReportNameHeader().getReptEndDateReference().setValue(ctx.getWsDateparmRecord().getWsEndDateReference());
			_1120WriteHeaders(ctx, ctrl);
		} 
		if (NumberUtils.compare(NumberUtils.computeModulo(ctx.getWsReportVars().getWsLineCounter(), ctx.getWsReportVars().getWsPageSize()), 0) == 0) {
			_1110WritePageTotals(ctx, ctrl);
			_1120WriteHeaders(ctx, ctrl);
		} 
		ctx.getWsReportVars().setWsPageTotal(ctx.getWsReportVars().getWsPageTotal().add(ctx.getTranRecord().getTranAmt()));
		ctx.getWsReportVars().setWsAccountTotal(ctx.getWsReportVars().getWsAccountTotal().add(ctx.getTranRecord().getTranAmt()));
		_1120WriteDetail(ctx, ctrl);
	}

	/**
	 * Process operation _1110WritePageTotals.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1110WritePageTotals(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		ctx.getReportPageTotals().getReptPageTotalReference().setValue(ctx.getWsReportVars().getWsPageTotal());
		ctx.getReportFile().getFdReptfileRecReference().setBytes(ctx.getReportPageTotals().getBytes());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsGrandTotal(ctx.getWsReportVars().getWsGrandTotal().add(ctx.getWsReportVars().getWsPageTotal()));
		ctx.getWsReportVars().setWsPageTotal(BigDecimal.ZERO);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
		ctx.getReportFile().getFdReptfileRecReference().setValue(ctx.getTransactionHeader2().getTransactionHeader2Reference());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
	}

	/**
	 * Process operation _1120WriteAccountTotals.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1120WriteAccountTotals(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		ctx.getReportAccountTotals().getReptAccountTotalReference().setValue(ctx.getWsReportVars().getWsAccountTotal());
		ctx.getReportFile().getFdReptfileRecReference().setBytes(ctx.getReportAccountTotals().getBytes());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsAccountTotal(BigDecimal.ZERO);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
		ctx.getReportFile().getFdReptfileRecReference().setValue(ctx.getTransactionHeader2().getTransactionHeader2Reference());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
	}

	/**
	 * Process operation _1110WriteGrandTotals.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1110WriteGrandTotals(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		ctx.getReportGrandTotals().getReptGrandTotalReference().setValue(ctx.getWsReportVars().getWsGrandTotal());
		ctx.getReportFile().getFdReptfileRecReference().setBytes(ctx.getReportGrandTotals().getBytes());
		_1111WriteReportRec(ctx, ctrl);
	}

	/**
	 * Process operation _1120WriteHeaders.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1120WriteHeaders(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		ctx.getReportFile().getFdReptfileRecReference().setBytes(ctx.getReportNameHeader().getBytes());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
		ctx.getReportFile().getFdReptfileRecReference().setValue(ctx.getWsReportVars().getWsBlankLineReference());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
		ctx.getReportFile().getFdReptfileRecReference().setBytes(ctx.getTransactionHeader1().getBytes());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
		ctx.getReportFile().getFdReptfileRecReference().setValue(ctx.getTransactionHeader2().getTransactionHeader2Reference());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
	}

	/**
	 * Process operation _1111WriteReportRec.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1111WriteReportRec(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile reportFile = ctx.getReportFileHandler(ctrl.getExecutionContext()); 
		reportFile.write(ctx.getReportFile().getFdReptfileRecReference());
		if (DataUtils.compare("00", ctx.getTranreptStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR WRITING REPTFILE");
			ctx.getIoStatus().setBytes(ctx.getTranreptStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _1120WriteDetail.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1120WriteDetail(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		ctx.getTransactionDetailReport().getField().initialize();
		ctx.getTransactionDetailReport().getTranReportTransIdReference().setValue(ctx.getTranRecord().getTranIdReference());
		ctx.getTransactionDetailReport().setTranReportAccountId(ctx.getCardXrefRecord().getXrefAcctIdReference().getValue(String.class));
		ctx.getTransactionDetailReport().getTranReportTypeCdReference().setValue(ctx.getTranRecord().getTranTypeCdReference());
		ctx.getTransactionDetailReport().setTranReportTypeDesc(ctx.getTranTypeRecord().getTranTypeDesc());
		ctx.getTransactionDetailReport().setTranReportCatCd(ctx.getTranRecord().getTranCatCd());
		ctx.getTransactionDetailReport().setTranReportCatDesc(ctx.getTranCatRecord().getTranCatTypeDesc());
		ctx.getTransactionDetailReport().getTranReportSourceReference().setValue(ctx.getTranRecord().getTranSourceReference());
		ctx.getTransactionDetailReport().getTranReportAmtReference().setValue(ctx.getTranRecord().getTranAmt());
		ctx.getReportFile().getFdReptfileRecReference().setBytes(ctx.getTransactionDetailReport().getBytes());
		_1111WriteReportRec(ctx, ctrl);
		ctx.getWsReportVars().setWsLineCounter(ctx.getWsReportVars().getWsLineCounter() + 1);
	}

	/**
	 * Process operation _0000TranfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0000TranfileOpen(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile transactFile = ctx.getTransactFileHandler(ctrl.getExecutionContext()); 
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
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING TRANFILE");
			ctx.getIoStatus().setBytes(ctx.getTranfileStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0100ReptfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0100ReptfileOpen(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile reportFile = ctx.getReportFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		reportFile.open(OpenMode.OUTPUT);
		if (DataUtils.compare("00", ctx.getTranreptStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING REPTFILE");
			ctx.getIoStatus().setBytes(ctx.getTranreptStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0200CardxrefOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0200CardxrefOpen(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		IndexedFile xrefFile = ctx.getXrefFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		xrefFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getCardxrefStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING CROSS REF FILE");
			ctx.getIoStatus().setBytes(ctx.getCardxrefStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0300TrantypeOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0300TrantypeOpen(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		IndexedFile trantypeFile = ctx.getTrantypeFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		trantypeFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getTrantypeStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING TRANSACTION TYPE FILE");
			ctx.getIoStatus().setBytes(ctx.getTrantypeStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0400TrancatgOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0400TrancatgOpen(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		IndexedFile trancatgFile = ctx.getTrancatgFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		trancatgFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getTrancatgStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING TRANSACTION CATG FILE");
			ctx.getIoStatus().setBytes(ctx.getTrancatgStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _0500DateparmOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0500DateparmOpen(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile dateParmsFile = ctx.getDateParmsFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		dateParmsFile.open(OpenMode.INPUT);
		if (DataUtils.compare("00", ctx.getDateparmStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING DATE PARM FILE");
			ctx.getIoStatus().setBytes(ctx.getDateparmStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _1500ALookupXref.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1500ALookupXref(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		boolean invalidKey = false; 
		IndexedFile xrefFile = ctx.getXrefFileHandler(ctrl.getExecutionContext()); 
		xrefFile.read();
		invalidKey = xrefFile.isInvalidKey();
		if (invalidKey) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "INVALID CARD NUMBER : " , ctx.getXrefFile().getFdXrefCardNum());
			ctx.getIoStatus().setBytes(DataUtils.getBytes("23"));
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		} else {
			ctx.getCardXrefRecord().setBytes(ctx.getXrefFile().getFdCardxrefRecReference().getBytes());
		}
	}

	/**
	 * Process operation _1500BLookupTrantype.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1500BLookupTrantype(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		boolean invalidKey = false; 
		IndexedFile trantypeFile = ctx.getTrantypeFileHandler(ctrl.getExecutionContext()); 
		trantypeFile.read();
		invalidKey = trantypeFile.isInvalidKey();
		if (invalidKey) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "INVALID TRANSACTION TYPE : " , ctx.getTrantypeFile().getFdTranType());
			ctx.getIoStatus().setBytes(DataUtils.getBytes("23"));
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		} else {
			ctx.getTranTypeRecord().setBytes(ctx.getTrantypeFile().getFdTrantypeRecReference().getBytes());
		}
	}

	/**
	 * Process operation _1500CLookupTrancatg.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1500CLookupTrancatg(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		boolean invalidKey = false; 
		IndexedFile trancatgFile = ctx.getTrancatgFileHandler(ctrl.getExecutionContext()); 
		trancatgFile.read();
		invalidKey = trancatgFile.isInvalidKey();
		if (invalidKey) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "INVALID TRAN CATG KEY : " , DataUtils.toString(ctx.getTrancatgFile().getFdTranCatKeyReference().getBytes()));
			ctx.getIoStatus().setBytes(DataUtils.getBytes("23"));
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		} else {
			ctx.getTranCatRecord().setBytes(ctx.getTrancatgFile().getFdTranCatRecordReference().getBytes());
		}
	}

	/**
	 * Process operation _9000TranfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9000TranfileClose(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile transactFile = ctx.getTransactFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		transactFile.close();
		if (DataUtils.compare("00", ctx.getTranfileStatus()) == 0) {
			ctx.getApplResult().setApplResult(ctx.getApplResult().getApplResult() - ctx.getApplResult().getApplResult());
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING POSTED TRANSACTION FILE");
			ctx.getIoStatus().setBytes(ctx.getTranfileStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9100ReptfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9100ReptfileClose(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile reportFile = ctx.getReportFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		reportFile.close();
		if (DataUtils.compare("00", ctx.getTranreptStatus()) == 0) {
			ctx.getApplResult().setApplResult(ctx.getApplResult().getApplResult() - ctx.getApplResult().getApplResult());
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING REPORT FILE");
			ctx.getIoStatus().setBytes(ctx.getTranreptStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9200CardxrefClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9200CardxrefClose(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		IndexedFile xrefFile = ctx.getXrefFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		xrefFile.close();
		if (DataUtils.compare("00", ctx.getCardxrefStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING CROSS REF FILE");
			ctx.getIoStatus().setBytes(ctx.getCardxrefStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9300TrantypeClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9300TrantypeClose(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		IndexedFile trantypeFile = ctx.getTrantypeFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		trantypeFile.close();
		if (DataUtils.compare("00", ctx.getTrantypeStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING TRANSACTION TYPE FILE");
			ctx.getIoStatus().setBytes(ctx.getTrantypeStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9400TrancatgClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9400TrancatgClose(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		IndexedFile trancatgFile = ctx.getTrancatgFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		trancatgFile.close();
		if (DataUtils.compare("00", ctx.getTrancatgStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING TRANSACTION CATG FILE");
			ctx.getIoStatus().setBytes(ctx.getTrancatgStatus().getBytes());
			_9910DisplayIoStatus(ctx, ctrl);
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9500DateparmClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9500DateparmClose(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
		SequentialFile dateParmsFile = ctx.getDateParmsFileHandler(ctrl.getExecutionContext()); 
		ctx.getApplResult().setApplResult(8);
		dateParmsFile.close();
		if (DataUtils.compare("00", ctx.getDateparmStatus()) == 0) {
			ctx.getApplResult().setApplResult(0);
		} else {
			ctx.getApplResult().setApplResult(12);
		}
		if (ctx.getApplResult().isApplAok()) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING DATE PARM FILE");
			ctx.getIoStatus().setBytes(ctx.getDateparmStatus().getBytes());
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
	public void _9999AbendProgram(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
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
	public void _9910DisplayIoStatus(final Cbtrn03cContext ctx, final ExecutionController ctrl) {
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
		Ver: CardDemo_v2.0-25-gdb72e6b-235 Date: 2025-04-29 11:01:29 CDT */
		return;
	}

}
