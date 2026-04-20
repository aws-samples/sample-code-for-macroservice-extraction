
package com.company.app.cbstm03a.service.impl;

import com.company.app.cbstm03a.business.context.Cbstm03aContext;
import com.company.app.cbstm03a.service.Cbstm03aProcess;
import com.company.app.cbstm03a.statemachine.Cbstm03aProceduredivisionStateMachineController;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Cbstm03aProcessImpl
 * 
 * Defines application services for Cbstm03aProcess
 * @see Cbstm03aProcess
 */
@Service("com.company.app.cbstm03a.service.Cbstm03aProcess")
@Import({
com.company.app.cbstm03a.statemachine.Cbstm03aProceduredivisionStateMachineController.class 
}) 	
@Lazy

public class Cbstm03aProcessImpl implements Cbstm03aProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Cbstm03aProcessImpl.class);

	@Autowired
	private Cbstm03aProceduredivisionStateMachineController cbstm03aProceduredivisionStateMachineRunner;


	/**
	 * Process operation cbstm03a.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void cbstm03a(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		cbstm03aProceduredivisionStateMachineRunner.run(ctx,ctrl);
	}

	/**
	 * Process operation _9999Goback.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9999Goback(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		}
	}

	/**
	 * Process operation _1000XreffileGetNext.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1000XreffileGetNext(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("XREFFILE");
		ctx.getWsM03bArea().setM03bRead(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		DataUtils.setToBlank(ctx.getWsM03bArea().getWsM03bFldtReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "10") == 0) {
			ctx.getMiscVariables().setEndOfFile("Y");
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING XREFFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
		ctx.getCardXrefRecord().setBytes(ctx.getWsM03bArea().getWsM03bFldtReference().getBytes());
	}

	/**
	 * Process operation _2000CustfileGet.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2000CustfileGet(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("CUSTFILE");
		ctx.getWsM03bArea().setM03bReadK(true);
		ctx.getWsM03bArea().setWsM03bKey(ctx.getCardXrefRecord().getXrefCustIdReference().getValue(String.class));
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bKeyLnReference());
		ctx.getWsM03bArea().setWsM03bKeyLn(ctx.getCardXrefRecord().getXrefCustIdReference().getRecord().getSize());
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		DataUtils.setToBlank(ctx.getWsM03bArea().getWsM03bFldtReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING CUSTFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
		ctx.getCustomerRecord().setBytes(ctx.getWsM03bArea().getWsM03bFldtReference().getBytes());
	}

	/**
	 * Process operation _3000AcctfileGet.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3000AcctfileGet(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("ACCTFILE");
		ctx.getWsM03bArea().setM03bReadK(true);
		ctx.getWsM03bArea().setWsM03bKey(ctx.getCardXrefRecord().getXrefAcctIdReference().getValue(String.class));
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bKeyLnReference());
		ctx.getWsM03bArea().setWsM03bKeyLn(ctx.getCardXrefRecord().getXrefAcctIdReference().getRecord().getSize());
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		DataUtils.setToBlank(ctx.getWsM03bArea().getWsM03bFldtReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING ACCTFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
		ctx.getAccountRecord().setBytes(ctx.getWsM03bArea().getWsM03bFldtReference().getBytes());
	}

	/**
	 * Process operation _4000TrnxfileGet.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _4000TrnxfileGet(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		SequentialFile htmlFile = ctx.getHtmlFileHandler(ctrl.getExecutionContext()); 
		SequentialFile stmtFile = ctx.getStmtFileHandler(ctrl.getExecutionContext()); 
		ctx.getCompVariables().setCrJmp(1);
		while (!(ctx.getCompVariables().getCrJmp() > ctx.getCompVariables().getCrCnt() || DataUtils.compare(ctx.getWsTrnxTable().getItemFromWsCardNumReference(ctx.getCompVariables().getCrJmp() - 1), ctx.getCardXrefRecord().getXrefCardNumReference()) > 0)) {
			if (DataUtils.compare(ctx.getCardXrefRecord().getXrefCardNumReference(), ctx.getWsTrnxTable().getItemFromWsCardNumReference(ctx.getCompVariables().getCrJmp() - 1)) == 0) {
				ctx.getTrnxRecord().getTrnxCardNumReference().setValue(ctx.getWsTrnxTable().getItemFromWsCardNumReference(ctx.getCompVariables().getCrJmp() - 1));
				ctx.getCompVariables().setTrJmp(1);
				while (ctx.getCompVariables().getTrJmp() <= ctx.getWsTrnTblCntr().getItemFromWsTrct(ctx.getCompVariables().getCrJmp() - 1)) {
					ctx.getTrnxRecord().getTrnxIdReference().setValue(ctx.getWsTrnxTable().getItemFromWsTranNumReference(ctx.getCompVariables().getCrJmp() - 1,ctx.getCompVariables().getTrJmp() - 1));
					ctx.getTrnxRecord().getTrnxRestReference().setBytes(ctx.getWsTrnxTable().getItemFromWsTranRestReference(ctx.getCompVariables().getCrJmp() - 1,ctx.getCompVariables().getTrJmp() - 1).getBytes());
					_6000WriteTrans(ctx, ctrl);
					ctx.getComp3Variables().setWsTotalAmt(ctx.getComp3Variables().getWsTotalAmt().add(ctx.getTrnxRecord().getTrnxAmt()));
					ctx.getCompVariables().setTrJmp(ctx.getCompVariables().getTrJmp() + 1);
				}
			} 
			ctx.getCompVariables().setCrJmp(ctx.getCompVariables().getCrJmp() + 1);
		}
		ctx.getMiscVariables().setWsTrnAmt(ctx.getComp3Variables().getWsTotalAmt());
		ctx.getStatementLines().getStTotalTramtReference().setValue(ctx.getMiscVariables().getWsTrnAmt());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine12Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine14aReference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine15Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL10(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL75(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL78(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL79(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL80(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
	}

	/**
	 * Process operation _5000CreateStatement.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _5000CreateStatement(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		SequentialFile stmtFile = ctx.getStmtFileHandler(ctrl.getExecutionContext()); 
		ctx.getStatementLines().getField().initialize();
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine0Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		_5100WriteHtmlHeader(ctx, ctrl);
		StringConcatenationBuilder.newInstance(ctx.getStatementLines().getStNameReference())
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustFirstName()," ")
			.addDelimitedBySize(" ")
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustMiddleName()," ")
			.addDelimitedBySize(" ")
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustLastName()," ")
			.addDelimitedBySize(" ")
			.end();
		ctx.getStatementLines().getStAdd1Reference().setValue(ctx.getCustomerRecord().getCustAddrLine1Reference());
		ctx.getStatementLines().getStAdd2Reference().setValue(ctx.getCustomerRecord().getCustAddrLine2Reference());
		StringConcatenationBuilder.newInstance(ctx.getStatementLines().getStAdd3Reference())
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustAddrLine3()," ")
			.addDelimitedBySize(" ")
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustAddrStateCd()," ")
			.addDelimitedBySize(" ")
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustAddrCountryCd()," ")
			.addDelimitedBySize(" ")
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustAddrZip()," ")
			.addDelimitedBySize(" ")
			.end();
		ctx.getStatementLines().setStAcctId(ctx.getAccountRecord().getAcctIdReference().getValue(String.class));
		ctx.getStatementLines().getStCurrBalReference().setValue(ctx.getAccountRecord().getAcctCurrBal());
		ctx.getStatementLines().setStFicoScore(ctx.getCustomerRecord().getCustFicoCreditScoreReference().getValue(String.class));
		_5200WriteHtmlNmadbs(ctx, ctrl);
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine1Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine2Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine3Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine4Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine5Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine6Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine5Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine7Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine8Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine9Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine10Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine11Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine12Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine13Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine12Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
	}

	/**
	 * Process operation _5100WriteHtmlHeader.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _5100WriteHtmlHeader(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		SequentialFile htmlFile = ctx.getHtmlFileHandler(ctrl.getExecutionContext()); 
		ctx.getHtmlLines().setHtmlL01(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL02(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL03(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL04(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL05(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL06(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL07(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL08(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL10(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setL11Acct(ctx.getAccountRecord().getAcctIdReference().getValue(String.class));
		ctx.getHtmlFile().getFdHtmlfileRecReference().setBytes(ctx.getHtmlLines().getHtmlL11Reference().getBytes());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL15(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL16(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL17(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL18(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL2235(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
	}

	/**
	 * Process operation _5200WriteHtmlNmadbs.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _5200WriteHtmlNmadbs(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		SequentialFile htmlFile = ctx.getHtmlFileHandler(ctrl.getExecutionContext()); 
		ctx.getHtmlLines().setL23Name(ctx.getStatementLines().getStName());
		DataUtils.setToBlank(ctx.getHtmlFile().getFdHtmlfileRecReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlFile().getFdHtmlfileRecReference())
			.addDelimitedByLiteral("<p style=\"font-size:16px\">","*")
			.addDelimitedByLiteral(ctx.getHtmlLines().getL23Name(),"  ")
			.addDelimitedBySize("  ")
			.addDelimitedByLiteral("</p>","*")
			.end();
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlAddrLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlAddrLnReference())
			.addDelimitedByLiteral("<p>","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStAdd1(),"  ")
			.addDelimitedBySize("  ")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlAddrLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlAddrLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlAddrLnReference())
			.addDelimitedByLiteral("<p>","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStAdd2(),"  ")
			.addDelimitedBySize("  ")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlAddrLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlAddrLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlAddrLnReference())
			.addDelimitedByLiteral("<p>","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStAdd3(),"  ")
			.addDelimitedBySize("  ")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlAddrLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL3042(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL31(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL2235(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlBsicLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlBsicLnReference())
			.addDelimitedByLiteral("<p>Account ID         : ","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStAcctId(),"*")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlBsicLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlBsicLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlBsicLnReference())
			.addDelimitedByLiteral("<p>Current Balance    : ","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStCurrBal(),"*")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlBsicLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlBsicLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlBsicLnReference())
			.addDelimitedByLiteral("<p>FICO Score         : ","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStFicoScore(),"*")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlBsicLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL3042(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL43(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL47(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL48(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL50(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL51(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL53(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL54(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
	}

	/**
	 * Process operation _6000WriteTrans.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _6000WriteTrans(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		SequentialFile htmlFile = ctx.getHtmlFileHandler(ctrl.getExecutionContext()); 
		SequentialFile stmtFile = ctx.getStmtFileHandler(ctrl.getExecutionContext()); 
		ctx.getStatementLines().getStTranidReference().setValue(ctx.getTrnxRecord().getTrnxIdReference());
		ctx.getStatementLines().setStTrandt(ctx.getTrnxRecord().getTrnxDesc());
		ctx.getStatementLines().getStTranamtReference().setValue(ctx.getTrnxRecord().getTrnxAmt());
		ctx.getStmtFile().getFdStmtfileRecReference().setBytes(ctx.getStatementLines().getStLine14Reference().getBytes());
		stmtFile.write(ctx.getStmtFile().getFdStmtfileRecReference());
		ctx.getHtmlLines().setHtmlLtrs(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL58(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlTranLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlTranLnReference())
			.addDelimitedByLiteral("<p>","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStTranid(),"*")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlTranLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL61(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlTranLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlTranLnReference())
			.addDelimitedByLiteral("<p>","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStTrandt(),"*")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlTranLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlL64(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		DataUtils.setToBlank(ctx.getHtmlLines().getHtmlTranLnReference());
		StringConcatenationBuilder.newInstance(ctx.getHtmlLines().getHtmlTranLnReference())
			.addDelimitedByLiteral("<p>","*")
			.addDelimitedByLiteral(ctx.getStatementLines().getStTranamt(),"*")
			.addDelimitedByLiteral("</p>","*")
			.end();
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlTranLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtde(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
		ctx.getHtmlLines().setHtmlLtre(true);
		ctx.getHtmlFile().getFdHtmlfileRecReference().setValue(ctx.getHtmlLines().getHtmlFixedLnReference());
		htmlFile.write(ctx.getHtmlFile().getFdHtmlfileRecReference());
	}

	/**
	 * Process operation _8100TrnxfileOpen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8100TrnxfileOpen(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("TRNXFILE");
		ctx.getWsM03bArea().setM03bOpen(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING TRNXFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
		ctx.getWsM03bArea().setM03bRead(true);
		DataUtils.setToBlank(ctx.getWsM03bArea().getWsM03bFldtReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING TRNXFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
		ctx.getTrnxRecord().setBytes(ctx.getWsM03bArea().getWsM03bFldtReference().getBytes());
		ctx.getMiscVariables().getWsSaveCardReference().setValue(ctx.getTrnxRecord().getTrnxCardNumReference());
		ctx.getCompVariables().setCrCnt(1);
		ctx.getCompVariables().setTrCnt(0);
		ctx.getMiscVariables().setWsFlDd("READTRNX");
	}

	/**
	 * Process operation _8200XreffileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8200XreffileOpen(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("XREFFILE");
		ctx.getWsM03bArea().setM03bOpen(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING XREFFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
		ctx.getMiscVariables().setWsFlDd("CUSTFILE");
	}

	/**
	 * Process operation _8300CustfileOpen.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8300CustfileOpen(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("CUSTFILE");
		ctx.getWsM03bArea().setM03bOpen(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING CUSTFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
		ctx.getMiscVariables().setWsFlDd("ACCTFILE");
	}

	/**
	 * Process operation _8400AcctfileOpen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8400AcctfileOpen(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		SequentialFile htmlFile = ctx.getHtmlFileHandler(ctrl.getExecutionContext()); 
		SequentialFile stmtFile = ctx.getStmtFileHandler(ctrl.getExecutionContext()); 
		_8400AcctfileOpen1(ctx, ctrl);
		while (DataUtils.compare(ctx.getMiscVariables().getEndOfFileReference(), "Y") != 0) {
			if (DataUtils.compare(ctx.getMiscVariables().getEndOfFileReference(), "N") == 0) {
				_1000XreffileGetNext(ctx, ctrl);
				if (DataUtils.compare(ctx.getMiscVariables().getEndOfFileReference(), "N") == 0) {
					_2000CustfileGet(ctx, ctrl);
					_3000AcctfileGet(ctx, ctrl);
					_5000CreateStatement(ctx, ctrl);
					ctx.getCompVariables().setCrJmp(1);
					DataUtils.setToZeroes(ctx.getComp3Variables().getWsTotalAmtReference());
					_4000TrnxfileGet(ctx, ctrl);
				} 
			} 
		}
		_9100TrnxfileClose(ctx, ctrl);
		_9200XreffileClose(ctx, ctrl);
		_9300CustfileClose(ctx, ctrl);
		_9400AcctfileClose(ctx, ctrl);
		stmtFile.close();
		htmlFile.close();
	}

	/**
	 * Process operation _8400AcctfileOpen1.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8400AcctfileOpen1(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("ACCTFILE");
		ctx.getWsM03bArea().setM03bOpen(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR OPENING ACCTFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _8500ReadtrnxRead.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8500ReadtrnxRead(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		while (true) {
			if (DataUtils.compare(ctx.getMiscVariables().getWsSaveCardReference(), ctx.getTrnxRecord().getTrnxCardNumReference()) == 0) {
				ctx.getCompVariables().setTrCnt(ctx.getCompVariables().getTrCnt() + 1);
			} else {
				ctx.getWsTrnTblCntr().getItemFromWsTrctReference(ctx.getCompVariables().getCrCnt() - 1).setValue(ctx.getCompVariables().getTrCntReference());
				ctx.getCompVariables().setCrCnt(ctx.getCompVariables().getCrCnt() + 1);
				ctx.getCompVariables().setTrCnt(1);
			}
			ctx.getWsTrnxTable().getItemFromWsCardNumReference(ctx.getCompVariables().getCrCnt() - 1).setValue(ctx.getTrnxRecord().getTrnxCardNumReference());
			ctx.getWsTrnxTable().getItemFromWsTranNumReference(ctx.getCompVariables().getCrCnt() - 1,ctx.getCompVariables().getTrCnt() - 1).setValue(ctx.getTrnxRecord().getTrnxIdReference());
			ctx.getWsTrnxTable().getItemFromWsTranRestReference(ctx.getCompVariables().getCrCnt() - 1,ctx.getCompVariables().getTrCnt() - 1).setBytes(ctx.getTrnxRecord().getTrnxRestReference().getBytes());
			ctx.getMiscVariables().getWsSaveCardReference().setValue(ctx.getTrnxRecord().getTrnxCardNumReference());
			ctx.getWsM03bArea().setWsM03bDd("TRNXFILE");
			ctx.getWsM03bArea().setM03bRead(true);
			DataUtils.setToBlank(ctx.getWsM03bArea().getWsM03bFldtReference());
			ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
				.byReference(ctx.getWsM03bArea())
				.getArguments(), ctx);
			if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0) {
				ctx.getTrnxRecord().setBytes(ctx.getWsM03bArea().getWsM03bFldtReference().getBytes());
				continue;
			} else if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "10") == 0) {
				_8599Exit(ctx, ctrl);
				return;
			} else {
				DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING TRNXFILE");
				DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
				_9999AbendProgram(ctx, ctrl);
			}
		}
	}

	/**
	 * Process operation _8599Exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8599Exit(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsTrnTblCntr().getItemFromWsTrctReference(ctx.getCompVariables().getCrCnt() - 1).setValue(ctx.getCompVariables().getTrCntReference());
		ctx.getMiscVariables().setWsFlDd("XREFFILE");
	}

	/**
	 * Process operation _9100TrnxfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9100TrnxfileClose(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("TRNXFILE");
		ctx.getWsM03bArea().setM03bClose(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING TRNXFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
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
	public void _9200XreffileClose(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("XREFFILE");
		ctx.getWsM03bArea().setM03bClose(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING XREFFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9300CustfileClose.
	 * 
	 * ---------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9300CustfileClose(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("CUSTFILE");
		ctx.getWsM03bArea().setM03bClose(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING CUSTFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
			_9999AbendProgram(ctx, ctrl);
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
	public void _9400AcctfileClose(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		ctx.getWsM03bArea().setWsM03bDd("ACCTFILE");
		ctx.getWsM03bArea().setM03bClose(true);
		DataUtils.setToZeroes(ctx.getWsM03bArea().getWsM03bRcReference());
		ctrl.callSubProgram("CBSTM03B", CallBuilder.newInstance()
			.byReference(ctx.getWsM03bArea())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "00") == 0 || DataUtils.compare(ctx.getWsM03bArea().getWsM03bRcReference(), "04") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR CLOSING ACCTFILE");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RETURN CODE: " , ctx.getWsM03bArea().getWsM03bRc());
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
	public void _9999AbendProgram(final Cbstm03aContext ctx, final ExecutionController ctrl) {
		DisplayUtils.display(ctx, ctrl, LOGGER, "ABENDING PROGRAM");
		ctrl.callSubProgram("CEE3ABD", CallBuilder.newInstance()
			.getArguments(), ctx);
	}

}
