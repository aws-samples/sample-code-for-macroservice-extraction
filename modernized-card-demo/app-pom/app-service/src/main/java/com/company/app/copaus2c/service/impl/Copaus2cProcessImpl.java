
package com.company.app.copaus2c.service.impl;

import com.company.app.copaus2c.business.context.Copaus2cContext;
import com.company.app.copaus2c.service.Copaus2cProcess;
import com.netfective.bluage.gapwalk.database.support.central.SQLExecutorBuilder;
import com.netfective.bluage.gapwalk.database.support.central.SQLParameterBuilder;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.jics.control.ReturnBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsTimeBuilder;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import java.sql.JDBCType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Copaus2cProcessImpl
 * 
 * Defines application services for Copaus2cProcess
 * @see Copaus2cProcess
 */
@Service("com.company.app.copaus2c.service.Copaus2cProcess")
@Lazy

public class Copaus2cProcessImpl implements Copaus2cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Copaus2cProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.COPAUS2C.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final Copaus2cContext ctx, final ExecutionController ctrl) {
		ctx.getDfheiblk().bind(ArgUtils.get(ctx, 0));
		ctx.getDfhcommarea().bind(ArgUtils.get(ctx, 1));
		
		/* 
		*****************************************************************
		Program     : COPAUS2C.CBL
		Application : CardDemo - Authorization Module
		Type        : CICS COBOL IMS DB2 Program
		Function    : Mark Authorization Message Fraud
		*****************************************************************
		Copyright Amazon.com, Inc. or its affiliates.
		All Rights Reserved.
		Licensed under the Apache License, Version 2.0 (the \"License\").
		You may not use this file except in compliance with the License.
		You may obtain a copy of the License at
		http://www.apache.org/licenses/LICENSE-2.0
		Unless required by applicable law or agreed to in writing,
		software distributed under the License is distributed on an
		\"AS IS\" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
		either express or implied. See the License for the specific
		language governing permissions and limitations under the License
		*****************************************************************
		****************************************************************
		THE NUMBER OF COLUMNS DESCRIBED BY THIS DECLARATION IS 26      *
		**************************************************************** */
		JicsTimeBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.askTime()
		.absoluteTime(ctx.getWsVariables().getWsAbsTimeReference())
		.execute();
		JicsTimeBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.formatTime()
		.absoluteTime(ctx.getWsVariables().getWsAbsTimeReference())
		.formattedDate(ctx.getWsVariables().getWsCurDateReference(),"MMDDYY")
		.datesep()
		.execute();
		ctx.getDfhcommarea().getPaFraudRptDateReference().setValue(ctx.getWsVariables().getWsCurDateReference());
		ctx.getWsVariables().getWsAuthYyReference().setBytes(ctx.getDfhcommarea().getPaAuthOrigDateReference().getBytes(0, 2));
		ctx.getWsVariables().getWsAuthMmReference().setBytes(ctx.getDfhcommarea().getPaAuthOrigDateReference().getBytes(2, 2));
		ctx.getWsVariables().getWsAuthDdReference().setBytes(ctx.getDfhcommarea().getPaAuthOrigDateReference().getBytes(4, 2));
		ctx.getWsVariables().setWsAuthTime(999999999 - ctx.getDfhcommarea().getPaAuthTime9c());
		ctx.getWsVariables().getWsAuthHhReference().setBytes(ctx.getWsVariables().getWsAuthTimeAnReference().getBytes(0, 2));
		ctx.getWsVariables().getWsAuthMiReference().setBytes(ctx.getWsVariables().getWsAuthTimeAnReference().getBytes(2, 2));
		ctx.getWsVariables().getWsAuthSsReference().setBytes(ctx.getWsVariables().getWsAuthTimeAnReference().getBytes(4, 2));
		ctx.getWsVariables().getWsAuthSssReference().setBytes(ctx.getWsVariables().getWsAuthTimeAnReference().getBytes(6, 3));
		ctx.getDclauthfrds().getCardNumReference().setValue(ctx.getDfhcommarea().getPaCardNumReference());
		ctx.getDclauthfrds().getAuthTsReference().setBytes(ctx.getWsVariables().getWsAuthTsReference().getBytes());
		ctx.getDclauthfrds().getAuthTypeReference().setValue(ctx.getDfhcommarea().getPaAuthTypeReference());
		ctx.getDclauthfrds().getCardExpiryDateReference().setValue(ctx.getDfhcommarea().getPaCardExpiryDateReference());
		ctx.getDclauthfrds().getMessageTypeReference().setValue(ctx.getDfhcommarea().getPaMessageTypeReference());
		ctx.getDclauthfrds().getMessageSourceReference().setValue(ctx.getDfhcommarea().getPaMessageSourceReference());
		ctx.getDclauthfrds().getAuthIdCodeReference().setValue(ctx.getDfhcommarea().getPaAuthIdCodeReference());
		ctx.getDclauthfrds().getAuthRespCodeReference().setValue(ctx.getDfhcommarea().getPaAuthRespCodeReference());
		ctx.getDclauthfrds().getAuthRespReasonReference().setValue(ctx.getDfhcommarea().getPaAuthRespReasonReference());
		ctx.getDclauthfrds().setProcessingCode(ctx.getDfhcommarea().getPaProcessingCodeReference().getValue(String.class));
		ctx.getDclauthfrds().getTransactionAmtReference().setValue(ctx.getDfhcommarea().getPaTransactionAmtReference());
		ctx.getDclauthfrds().getApprovedAmtReference().setValue(ctx.getDfhcommarea().getPaApprovedAmtReference());
		ctx.getDclauthfrds().getMerchantCatagoryCodeReference().setValue(ctx.getDfhcommarea().getPaMerchantCatagoryCodeReference());
		ctx.getDclauthfrds().getAcqrCountryCodeReference().setValue(ctx.getDfhcommarea().getPaAcqrCountryCodeReference());
		ctx.getDclauthfrds().setPosEntryMode(ctx.getDfhcommarea().getPaPosEntryMode());
		ctx.getDclauthfrds().getMerchantIdReference().setValue(ctx.getDfhcommarea().getPaMerchantIdReference());
		ctx.getDclauthfrds().setMerchantNameLen(ctx.getDfhcommarea().getPaMerchantNameReference().getRecord().getSize());
		ctx.getDclauthfrds().getMerchantNameTextReference().setValue(ctx.getDfhcommarea().getPaMerchantNameReference());
		ctx.getDclauthfrds().getMerchantCityReference().setValue(ctx.getDfhcommarea().getPaMerchantCityReference());
		ctx.getDclauthfrds().getMerchantStateReference().setValue(ctx.getDfhcommarea().getPaMerchantStateReference());
		ctx.getDclauthfrds().getMerchantZipReference().setValue(ctx.getDfhcommarea().getPaMerchantZipReference());
		ctx.getDclauthfrds().getTransactionIdReference().setValue(ctx.getDfhcommarea().getPaTransactionIdReference());
		ctx.getDclauthfrds().getMatchStatusReference().setValue(ctx.getDfhcommarea().getPaMatchStatusReference());
		ctx.getDclauthfrds().getAuthFraudReference().setValue(ctx.getDfhcommarea().getWsFrdActionReference());
		ctx.getDclauthfrds().setAcctId(ctx.getDfhcommarea().getWsAcctId());
		ctx.getDclauthfrds().setCustId(ctx.getDfhcommarea().getWsCustId());
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getCardNum()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthTs()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthType()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getCardExpiryDate()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMessageType()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMessageSource()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthIdCode()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthRespCode()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthRespReason()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getProcessingCode()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getTransactionAmt()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getApprovedAmt()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMerchantCatagoryCode()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAcqrCountryCode()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getPosEntryMode()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMerchantId()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMerchantNameReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMerchantCity()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMerchantState()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMerchantZip()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getTransactionId()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getMatchStatus()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthFraud()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAcctId()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getCustId()))
			.execute("COPAUS2C_1");
		if (ctx.getSqlca().getSqlcode() == 0) {
			ctx.getDfhcommarea().setWsFrdUpdtSuccess(true);
			ctx.getDfhcommarea().setWsFrdActMsg("ADD SUCCESS");
		} else {
			if (ctx.getSqlca().getSqlcode() == -803) {
				fraudUpdate(ctx, ctrl);
			} else {
				ctx.getDfhcommarea().setWsFrdUpdtFailed(true);
				ctx.getWsVariables().getWsSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
				ctx.getWsVariables().setWsSqlstate(ctx.getSqlca().getSqlstate());
				StringConcatenationBuilder.newInstance(ctx.getDfhcommarea().getWsFrdActMsgReference())
					.addDelimitedBySize(" SYSTEM ERROR DB2: CODE:")
					.addDelimitedBySize(ctx.getWsVariables().getWsSqlcodeReference().getBytes())
					.addDelimitedBySize(", STATE: ")
					.addDelimitedBySize(ctx.getWsVariables().getWsSqlstateReference().getBytes())
					.end();
			}
		}
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.execute()
		.handleException();
	}

	/**
	 * Process operation fraudUpdate.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void fraudUpdate(final Copaus2cContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthFraud()).type(JDBCType.CHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getCardNum()).type(JDBCType.CHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDclauthfrds().getAuthTs()))
			.execute("COPAUS2C_2");
		if (ctx.getSqlca().getSqlcode() == 0) {
			ctx.getDfhcommarea().setWsFrdUpdtSuccess(true);
			ctx.getDfhcommarea().setWsFrdActMsg("UPDT SUCCESS");
		} else {
			ctx.getDfhcommarea().setWsFrdUpdtFailed(true);
			ctx.getWsVariables().getWsSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
			ctx.getWsVariables().setWsSqlstate(ctx.getSqlca().getSqlstate());
			StringConcatenationBuilder.newInstance(ctx.getDfhcommarea().getWsFrdActMsgReference())
				.addDelimitedBySize(" UPDT ERROR DB2: CODE:")
				.addDelimitedBySize(ctx.getWsVariables().getWsSqlcodeReference().getBytes())
				.addDelimitedBySize(", STATE: ")
				.addDelimitedBySize(ctx.getWsVariables().getWsSqlstateReference().getBytes())
				.end();
		}
	}

}
