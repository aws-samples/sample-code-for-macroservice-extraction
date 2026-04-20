
package com.company.app.copaua0c.service.impl;

import com.company.app.copaua0c.business.context.Copaua0cContext;
import com.company.app.copaua0c.service.Copaua0cProcess;
import com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineController;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.UnstringSlicerBuilder;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Copaua0cProcessImpl
 * 
 * Defines application services for Copaua0cProcess
 * @see Copaua0cProcess
 */
@Service("com.company.app.copaua0c.service.Copaua0cProcess")
@Import({
com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineController.class 
}) 	
@Lazy

public class Copaua0cProcessImpl implements Copaua0cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Copaua0cProcessImpl.class);

	@Autowired
	private Copaua0cProcedureDivisionStateMachineController copaua0cProcedureDivisionStateMachineRunner;


	/**
	 * Process operation copaua0c.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void copaua0c(final Copaua0cContext ctx, final ExecutionController ctrl) {
		copaua0cProcedureDivisionStateMachineRunner.run(ctx,ctrl);
	}

	/**
	 * Process operation _2000MainProcess.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2000MainProcess(final Copaua0cContext ctx, final ExecutionController ctrl) {
		/* 
		------------------------------------------------------------- * */
		return;
	}

	/**
	 * Process operation _2100ExtractRequestMsg.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2100ExtractRequestMsg(final Copaua0cContext ctx, final ExecutionController ctrl) {
		/* 
		------------------------------------------------------------- * */
		int len = ctx.getW01Datalen().getW01Datalen();
		UnstringSlicerBuilder.newInstance(ctx.getW01GetBuffer().getW01GetBufferReference().getBytes(0, len)).delimitedBy(",").into(ctx.getPendingAuthRequest().getPaRqAuthDateReference()).into(ctx.getPendingAuthRequest().getPaRqAuthTimeReference()).into(ctx.getPendingAuthRequest().getPaRqCardNumReference()).into(ctx.getPendingAuthRequest().getPaRqAuthTypeReference()).into(ctx.getPendingAuthRequest().getPaRqCardExpiryDateReference()).into(ctx.getPendingAuthRequest().getPaRqMessageTypeReference()).into(ctx.getPendingAuthRequest().getPaRqMessageSourceReference()).into(ctx.getPendingAuthRequest().getPaRqProcessingCodeReference()).into(ctx.getWsVariables().getWsTransactionAmtAnReference()).into(ctx.getPendingAuthRequest().getPaRqMerchantCatagoryCodeReference()).into(ctx.getPendingAuthRequest().getPaRqAcqrCountryCodeReference()).into(ctx.getPendingAuthRequest().getPaRqPosEntryModeReference()).into(ctx.getPendingAuthRequest().getPaRqMerchantIdReference()).into(ctx.getPendingAuthRequest().getPaRqMerchantNameReference()).into(ctx.getPendingAuthRequest().getPaRqMerchantCityReference()).into(ctx.getPendingAuthRequest().getPaRqMerchantStateReference()).into(ctx.getPendingAuthRequest().getPaRqMerchantZipReference()).into(ctx.getPendingAuthRequest().getPaRqTransactionIdReference()).end();
		ctx.getPendingAuthRequest().getPaRqTransactionAmtReference().setValue(NumberUtils.convert(ctx.getWsVariables().getWsTransactionAmtAn()));
		ctx.getWsVariables().setWsTransactionAmt(NumberUtils.convert(ctx.getPendingAuthRequest().getPaRqTransactionAmtReference(), ctx.getConfiguration()));
	}

	/**
	 * Process operation _5500ReadAuthSummryPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _5500ReadAuthSummryPostif(final Copaua0cContext ctx, final ExecutionController ctrl) {
		/* 
		------------------------------------------------------------- *
		------------------------------------------------------------- *
		Do nothing */
		return;
	}

	/**
	 * Process operation _6000MakeDecision.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _6000MakeDecision(final Copaua0cContext ctx, final ExecutionController ctrl) {
		/* 
		------------------------------------------------------------- * */
		ctx.getPendingAuthResponse().getPaRlCardNumReference().setValue(ctx.getPendingAuthRequest().getPaRqCardNumReference());
		ctx.getPendingAuthResponse().getPaRlTransactionIdReference().setValue(ctx.getPendingAuthRequest().getPaRqTransactionIdReference());
		ctx.getPendingAuthResponse().getPaRlAuthIdCodeReference().setValue(ctx.getPendingAuthRequest().getPaRqAuthTimeReference());
		
		/* 
		-   Decline Auth if Above Limit; If no AUTH summary, use ACT data */
		if (ctx.getWsSwitches().isFoundPautSmrySeg()) {
			ctx.getWsVariables().setWsAvailableAmt(ctx.getPendingAuthSummary().getPaCreditLimit().subtract(ctx.getPendingAuthSummary().getPaCreditBalance()));
			if (NumberUtils.gt(ctx.getWsVariables().getWsTransactionAmtReference(), ctx.getWsVariables().getWsAvailableAmtReference())) {
				ctx.getWsSwitches().setDeclineAuth(true);
				ctx.getWsSwitches().setInsufficientFund(true);
			} 
		} else {
			if (ctx.getWsSwitches().isFoundAcctInMstr()) {
				ctx.getWsVariables().setWsAvailableAmt(ctx.getAccountRecord().getAcctCreditLimit().subtract(ctx.getAccountRecord().getAcctCurrBal()));
				if (NumberUtils.gt(ctx.getWsVariables().getWsTransactionAmtReference(), ctx.getWsVariables().getWsAvailableAmtReference())) {
					ctx.getWsSwitches().setDeclineAuth(true);
					ctx.getWsSwitches().setInsufficientFund(true);
				} 
			} else {
				ctx.getWsSwitches().setDeclineAuth(true);
			}
		}
		if (ctx.getWsSwitches().isDeclineAuth()) {
			ctx.getWsSwitches().setAuthRespDeclined(true);
			ctx.getPendingAuthResponse().setPaRlAuthRespCode("05");
			ctx.getPendingAuthResponse().getPaRlApprovedAmtReference().setValue(0);
			ctx.getWsVariables().setWsApprovedAmt(BigDecimal.ZERO);
		} else {
			ctx.getWsSwitches().setAuthRespApproved(true);
			ctx.getPendingAuthResponse().setPaRlAuthRespCode("00");
			ctx.getPendingAuthResponse().setPaRlApprovedAmt(ctx.getPendingAuthRequest().getPaRqTransactionAmt());
			ctx.getWsVariables().setWsApprovedAmt(NumberUtils.convert(ctx.getPendingAuthRequest().getPaRqTransactionAmtReference(), ctx.getConfiguration()));
		}
		ctx.getPendingAuthResponse().setPaRlAuthRespReason("0000");
		if (ctx.getWsSwitches().isAuthRespDeclined()) {
			if (ctx.getWsSwitches().isCardNfoundXref() || ctx.getWsSwitches().isNfoundAcctInMstr() || ctx.getWsSwitches().isNfoundCustInMstr()) {
				ctx.getPendingAuthResponse().setPaRlAuthRespReason("3100");
			} else if (ctx.getWsSwitches().isInsufficientFund()) {
				ctx.getPendingAuthResponse().setPaRlAuthRespReason("4100");
			} else if (ctx.getWsSwitches().isCardNotActive()) {
				ctx.getPendingAuthResponse().setPaRlAuthRespReason("4200");
			} else if (ctx.getWsSwitches().isAccountClosed()) {
				ctx.getPendingAuthResponse().setPaRlAuthRespReason("4300");
			} else if (ctx.getWsSwitches().isCardFraud()) {
				ctx.getPendingAuthResponse().setPaRlAuthRespReason("5100");
			} else if (ctx.getWsSwitches().isMerchantFraud()) {
				ctx.getPendingAuthResponse().setPaRlAuthRespReason("5200");
			} else {
				ctx.getPendingAuthResponse().setPaRlAuthRespReason("9000");
			}
		} 
		ctx.getWsVariables().getWsApprovedAmtDisReference().setValue(ctx.getWsVariables().getWsApprovedAmt());
		StringConcatenationBuilder.newInstance(ctx.getW02PutBuffer().getW02PutBufferReference())
			.addDelimitedBySize(ctx.getPendingAuthResponse().getPaRlCardNumReference().getBytes())
			.addDelimitedBySize(",")
			.addDelimitedBySize(ctx.getPendingAuthResponse().getPaRlTransactionIdReference().getBytes())
			.addDelimitedBySize(",")
			.addDelimitedBySize(ctx.getPendingAuthResponse().getPaRlAuthIdCodeReference().getBytes())
			.addDelimitedBySize(",")
			.addDelimitedBySize(ctx.getPendingAuthResponse().getPaRlAuthRespCodeReference().getBytes())
			.addDelimitedBySize(",")
			.addDelimitedBySize(ctx.getPendingAuthResponse().getPaRlAuthRespReasonReference().getBytes())
			.addDelimitedBySize(",")
			.addDelimitedBySize(ctx.getWsVariables().getWsApprovedAmtDisReference().getBytes())
			.addDelimitedBySize(",")
			.withPointer(ctx.getWsVariables().getWsRespLengthReference())
			.end();
	}

}
