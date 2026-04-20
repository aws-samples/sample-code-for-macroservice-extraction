
package com.company.app.copaus1c.service.impl;

import com.company.app.copaus1c.business.context.Copaus1cContext;
import com.company.app.copaus1c.service.Copaus1cProcess;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.jhdb.model.SSABuilder;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.jics.ResponseCode;
import com.netfective.bluage.gapwalk.rt.jics.bms.ReceiveMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.bms.SendMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.LinkBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.ReturnBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.XCTLBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsSyncpointBuilder;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import java.math.BigDecimal;
import java.math.MathContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Copaus1cProcessImpl
 * 
 * Defines application services for Copaus1cProcess
 * @see Copaus1cProcess
 */
@Service("com.company.app.copaus1c.service.Copaus1cProcess")
@Lazy

public class Copaus1cProcessImpl implements Copaus1cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Copaus1cProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.COPAUS1C.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctx.getDfheiblk().bind(ArgUtils.get(ctx, 0));
		ctx.getDfhcommarea().bind(ArgUtils.get(ctx, 1));
		
		/* 
		*****************************************************************
		Program     : COPAUS1C.CBL
		Application : CardDemo - Authorization Module
		Type        : CICS COBOL IMS BMS Program
		Function    : Detail View of Authorization Message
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
		No background transparency */
		ctx.getWsVariables().setErrFlgOff(true);
		ctx.getWsVariables().setSendEraseYes(true);
		DataUtils.setToBlank(ctx.getWsVariables().getWsMessageReference());
		DataUtils.setToBlank(ctx.getGroup1().getErrmsgoReference());
		if (ctx.getDfheiblk().getEibcalen() == 0) {
			ctx.getCarddemoCommarea().getField().initialize();
			ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthSmryReference());
			returnToPrevScreen(ctx, ctrl);
		} else {
			int len = ctx.getDfheiblk().getEibcalen();
			ctx.getCarddemoCommarea().setBytes(ctx.getDfhcommarea().getBytes(0, len));
			DataUtils.setToBlank(ctx.getCarddemoCommarea().getCdemoCpvdFraudDataReference());
			if (!(ctx.getCarddemoCommarea().isCdemoPgmReenter())) {
				ctx.getCarddemoCommarea().setCdemoPgmReenter(true);
				processEnterKey(ctx, ctrl);
				sendAuthviewScreen(ctx, ctrl);
			} else {
				receiveAuthviewScreen(ctx, ctrl);
				if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhenterReference()) == 0) {
					processEnterKey(ctx, ctrl);
					sendAuthviewScreen(ctx, ctrl);
				} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf3Reference()) == 0) {
					ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthSmryReference());
					returnToPrevScreen(ctx, ctrl);
				} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf5Reference()) == 0) {
					markAuthFraud(ctx, ctrl);
					sendAuthviewScreen(ctx, ctrl);
				} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf8Reference()) == 0) {
					processPf8Key(ctx, ctrl);
					sendAuthviewScreen(ctx, ctrl);
				} else {
					processEnterKey(ctx, ctrl);
					ctx.getWsVariables().setWsMessage(ctx.getCcdaCommonMessages().getCcdaMsgInvalidKey());
					sendAuthviewScreen(ctx, ctrl);
				}
			}
		}
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.withTransID(ctx.getWsVariables().getWsCicsTranid())
		.withCommarea(ctx.getCarddemoCommarea())
		.execute()
		.handleException();
	}

	/**
	 * Process operation processEnterKey.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void processEnterKey(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctx.getGroup1().getCopau1aoReference().setBytes(Record.LOW_VALUES);
		if (DataUtils.isNumeric(ctx.getCarddemoCommarea().getCdemoAcctIdReference()) && !(DataUtils.isBlank(ctx.getCarddemoCommarea().getCdemoCpvdPauSelectedReference())) && !(DataUtils.isLowValue(ctx.getCarddemoCommarea().getCdemoCpvdPauSelectedReference()))) {
			ctx.getWsVariables().setWsAcctId(ctx.getCarddemoCommarea().getCdemoAcctId());
			ctx.getWsVariables().getWsAuthKeyReference().setValue(ctx.getCarddemoCommarea().getCdemoCpvdPauSelectedReference());
			readAuthRecord(ctx, ctrl);
			if (ctx.getWsImsVariables().isImsPsbSchd()) {
				ctx.getWsImsVariables().setImsPsbNotSchd(true);
				takeSyncpoint(ctx, ctrl);
			} 
		} else {
			ctx.getWsVariables().setErrFlgOn(true);
		}
		populateAuthDetails(ctx, ctrl);
	}

	/**
	 * Process operation markAuthFraud.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void markAuthFraud(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctx.getWsVariables().setWsAcctId(ctx.getCarddemoCommarea().getCdemoAcctId());
		ctx.getWsVariables().getWsAuthKeyReference().setValue(ctx.getCarddemoCommarea().getCdemoCpvdPauSelectedReference());
		readAuthRecord(ctx, ctrl);
		if (ctx.getPendingAuthDetails().isPaFraudConfirmed()) {
			ctx.getPendingAuthDetails().setPaFraudRemoved(true);
			ctx.getWsFraudData().setWsRemoveFraud(true);
		} else {
			ctx.getPendingAuthDetails().setPaFraudConfirmed(true);
			ctx.getWsFraudData().setWsReportFraud(true);
		}
		ctx.getWsFraudData().getWsFraudAuthRecordReference().setBytes(ctx.getPendingAuthDetails().getBytes());
		ctx.getWsFraudData().setWsFrdAcctId(ctx.getCarddemoCommarea().getCdemoAcctId());
		ctx.getWsFraudData().setWsFrdCustId(ctx.getCarddemoCommarea().getCdemoCustId());
		LinkBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.withProgram(ctx.getWsVariables().getWsPgmAuthFraud())
			.withCommarea(ctx.getWsFraudData())
			.execute();
		if (ctx.getDfheiblk().getEibresp() == ResponseCode.NORMAL.getIntValue()) {
			if (ctx.getWsFraudData().isWsFrdUpdtSuccess()) {
				updateAuthDetails(ctx, ctrl);
			} else {
				ctx.getWsVariables().setWsMessage(ctx.getWsFraudData().getWsFrdActMsg());
				rollBack(ctx, ctrl);
			}
		} else {
			rollBack(ctx, ctrl);
		}
		ctx.getCarddemoCommarea().getCdemoCpvdPauSelectedReference().setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
		populateAuthDetails(ctx, ctrl);
	}

	/**
	 * Process operation processPf8Key.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void processPf8Key(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctx.getWsVariables().setWsAcctId(ctx.getCarddemoCommarea().getCdemoAcctId());
		ctx.getWsVariables().getWsAuthKeyReference().setValue(ctx.getCarddemoCommarea().getCdemoCpvdPauSelectedReference());
		readAuthRecord(ctx, ctrl);
		readNextAuthRecord(ctx, ctrl);
		if (ctx.getWsImsVariables().isImsPsbSchd()) {
			ctx.getWsImsVariables().setImsPsbNotSchd(true);
			takeSyncpoint(ctx, ctrl);
		} 
		if (ctx.getWsVariables().isAuthsEof()) {
			ctx.getWsVariables().setSendEraseNo(true);
			ctx.getWsVariables().setWsMessage("Already at the last Authorization...");
		} else {
			ctx.getCarddemoCommarea().getCdemoCpvdPauSelectedReference().setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
			populateAuthDetails(ctx, ctrl);
		}
	}

	/**
	 * Process operation populateAuthDetails.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void populateAuthDetails(final Copaus1cContext ctx, final ExecutionController ctrl) {
		if (ctx.getWsVariables().isErrFlgOff()) {
			ctx.getGroup1().getCardnumoReference().setValue(ctx.getPendingAuthDetails().getPaCardNumReference());
			ctx.getWsDateTime().setWsCurdateYy(NumberUtils.convert(ctx.getPendingAuthDetails().getPaAuthOrigDateReference().getBytes(0, 2)).intValue());
			ctx.getWsDateTime().setWsCurdateMm(NumberUtils.convert(ctx.getPendingAuthDetails().getPaAuthOrigDateReference().getBytes(2, 2)).intValue());
			ctx.getWsDateTime().setWsCurdateDd(NumberUtils.convert(ctx.getPendingAuthDetails().getPaAuthOrigDateReference().getBytes(4, 2)).intValue());
			ctx.getWsVariables().getWsAuthDateReference().setBytes(ctx.getWsDateTime().getWsCurdateMmDdYyReference().getBytes());
			ctx.getGroup1().setAuthdto(ctx.getWsVariables().getWsAuthDate());
			ctx.getWsVariables().getWsAuthTimeReference().setBytes(ctx.getPendingAuthDetails().getPaAuthOrigTimeReference().getBytes(0, 2), 0, 2);
			ctx.getWsVariables().getWsAuthTimeReference().setBytes(ctx.getPendingAuthDetails().getPaAuthOrigTimeReference().getBytes(2, 2), 3, 2);
			ctx.getWsVariables().getWsAuthTimeReference().setBytes(ctx.getPendingAuthDetails().getPaAuthOrigTimeReference().getBytes(4, 2), 6, 2);
			ctx.getGroup1().setAuthtmo(ctx.getWsVariables().getWsAuthTime());
			ctx.getWsVariables().getWsAuthAmtReference().setValue(ctx.getPendingAuthDetails().getPaApprovedAmt());
			ctx.getGroup1().setAuthamto(ctx.getWsVariables().getWsAuthAmt());
			if (DataUtils.compare(ctx.getPendingAuthDetails().getPaAuthRespCodeReference(), "00") == 0) {
				ctx.getGroup1().setAuthrspo("A");
				ctx.getGroup1().getAuthrspcReference().setValue(ctx.getDfhbmsca().getDfhgreenReference());
			} else {
				ctx.getGroup1().setAuthrspo("D");
				ctx.getGroup1().getAuthrspcReference().setValue(ctx.getDfhbmsca().getDfhredReference());
			}
			ctx.setWsDeclRsnIdxLower(1);
			ctx.setWsDeclRsnIdxHigher(10);
			ctx.setWsDeclRsnIdxFound(false);
			if (ctx.getWsDeclRsnIdxHigher() != 0) {
				do {
					ctx.setWsDeclRsnIdx((new BigDecimal(ctx.getWsDeclRsnIdxLower()).add(new BigDecimal(ctx.getWsDeclRsnIdxHigher()))).divide(new BigDecimal("2"), MathContext.DECIMAL128).intValue());
					ctx.setWsDeclRsnIdxFound(DataUtils.compare(ctx.getWsTables().getItemFromDeclCodeReference(ctx.getWsDeclRsnIdx() - 1), ctx.getPendingAuthDetails().getPaAuthRespReasonReference()) == 0);
					if (ctx.isWsDeclRsnIdxFound()) {
						ctx.getGroup1().setAuthrsno(ctx.getPendingAuthDetails().getPaAuthRespReason());
						ctx.getGroup1().getAuthrsnoReference().setBytes(DataUtils.getBytes("-"), 4, 1);
						ctx.getGroup1().getAuthrsnoReference().setBytes(ctx.getWsTables().getItemFromDeclDescReference(ctx.getWsDeclRsnIdx() - 1).getBytes(), 5);
					} else {
						if (DataUtils.compare(ctx.getWsTables().getItemFromDeclCodeReference(ctx.getWsDeclRsnIdx() - 1), ctx.getPendingAuthDetails().getPaAuthRespReasonReference()) < 0) {
							ctx.setWsDeclRsnIdxLower(ctx.getWsDeclRsnIdx() + 1);
						} else {
							ctx.setWsDeclRsnIdxHigher(ctx.getWsDeclRsnIdx() - 1);
						}
					}
				} while (!(ctx.isWsDeclRsnIdxFound()) && ctx.getWsDeclRsnIdxLower() <= ctx.getWsDeclRsnIdxHigher());
			} 
			if (!(ctx.isWsDeclRsnIdxFound())) {
				ctx.getGroup1().setAuthrsno("9999");
				ctx.getGroup1().getAuthrsnoReference().setBytes(DataUtils.getBytes("-"), 4, 1);
				ctx.getGroup1().getAuthrsnoReference().setBytes(DataUtils.getBytes("ERROR"), 5);
			} 
			ctx.getGroup1().setAuthcdo(ctx.getPendingAuthDetails().getPaProcessingCodeReference().getValue(String.class));
			ctx.getGroup1().setPosemdo(ctx.getPendingAuthDetails().getPaPosEntryModeReference().getValue(String.class));
			ctx.getGroup1().setAuthsrco(ctx.getPendingAuthDetails().getPaMessageSource());
			ctx.getGroup1().getMcccdoReference().setValue(ctx.getPendingAuthDetails().getPaMerchantCatagoryCodeReference());
			ctx.getGroup1().getCrdexpoReference().setBytes(ctx.getPendingAuthDetails().getPaCardExpiryDateReference().getBytes(0, 2), 0, 2);
			ctx.getGroup1().getCrdexpoReference().setBytes(DataUtils.getBytes("/"), 2, 1);
			ctx.getGroup1().getCrdexpoReference().setBytes(ctx.getPendingAuthDetails().getPaCardExpiryDateReference().getBytes(2, 2), 3, 2);
			ctx.getGroup1().setAuthtypo(ctx.getPendingAuthDetails().getPaAuthType());
			ctx.getGroup1().getTrnidoReference().setValue(ctx.getPendingAuthDetails().getPaTransactionIdReference());
			ctx.getGroup1().getAuthmtcoReference().setValue(ctx.getPendingAuthDetails().getPaMatchStatusReference());
			if (ctx.getPendingAuthDetails().isPaFraudConfirmed() || ctx.getPendingAuthDetails().isPaFraudRemoved()) {
				ctx.getGroup1().getAuthfrdoReference().setBytes(ctx.getPendingAuthDetails().getPaAuthFraudReference().getBytes(), 0, 1);
				ctx.getGroup1().getAuthfrdoReference().setBytes(DataUtils.getBytes("-"), 1, 1);
				ctx.getGroup1().getAuthfrdoReference().setBytes(ctx.getPendingAuthDetails().getPaFraudRptDateReference().getBytes(), 2);
			} else {
				ctx.getGroup1().setAuthfrdo("-");
			}
			ctx.getGroup1().setMernameo(ctx.getPendingAuthDetails().getPaMerchantName());
			ctx.getGroup1().getMeridoReference().setValue(ctx.getPendingAuthDetails().getPaMerchantIdReference());
			ctx.getGroup1().setMercityo(ctx.getPendingAuthDetails().getPaMerchantCity());
			ctx.getGroup1().getMerstoReference().setValue(ctx.getPendingAuthDetails().getPaMerchantStateReference());
			ctx.getGroup1().setMerzipo(ctx.getPendingAuthDetails().getPaMerchantZip());
		}
	}

	/**
	 * Process operation returnToPrevScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void returnToPrevScreen(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsVariables().getWsCicsTranidReference());
		ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthDtlReference());
		DataUtils.setToZeroes(ctx.getCarddemoCommarea().getCdemoPgmContextReference());
		ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
		XCTLBuilder.newInstance(ctx.getJicsEiblk(), ctx).withProgram(ctx.getCarddemoCommarea().getCdemoToProgramReference()).withNonParentCommarea(ctx.getCarddemoCommarea()).execute().handleException();
	}

	/**
	 * Process operation sendAuthviewScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void sendAuthviewScreen(final Copaus1cContext ctx, final ExecutionController ctrl) {
		populateHeaderInfo(ctx, ctrl);
		ctx.getGroup1().setErrmsgo(ctx.getWsVariables().getWsMessage());
		ctx.getGroup1().setCardnuml(-1);
		if (ctx.getWsVariables().isSendEraseYes()) {
			SendMapBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.withMap("COPAU1A")
			.withMapset("COPAU01")
			.withData(ctx.getGroup1().getCopau1aoReference())
			.withErase()
			.withCursor()
			.execute()
			.handleException();
		} else {
			SendMapBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.withMap("COPAU1A")
			.withMapset("COPAU01")
			.withData(ctx.getGroup1().getCopau1aoReference())
			.withCursor()
			.execute()
			.handleException();
		}
	}

	/**
	 * Process operation receiveAuthviewScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void receiveAuthviewScreen(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ReceiveMapBuilder.newInstance(ctx.getJicsEiblk(), ctrl.getExecutionContext(), ctx)
		.withMap("COPAU1A")
		.withMapset("COPAU01")
		.into(ctx.getGroup1().getCopau1aiReference())
		.execute();
	}

	/**
	 * Process operation populateHeaderInfo.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void populateHeaderInfo(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctx.getWsDateTime().getWsCurdateDataReference().setBytes(DataUtils.getBytes(DateHelper.getFormattedDate("yyyyMMddHHmmssSSZZZ")));
		ctx.getGroup1().getTitle01oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle01Reference());
		ctx.getGroup1().getTitle02oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle02Reference());
		ctx.getGroup1().getTrnnameoReference().setValue(ctx.getWsVariables().getWsCicsTranidReference());
		ctx.getGroup1().getPgmnameoReference().setValue(ctx.getWsVariables().getWsPgmAuthDtlReference());
		ctx.getWsDateTime().setWsCurdateMm(ctx.getWsDateTime().getWsCurdateMonth());
		ctx.getWsDateTime().setWsCurdateDd(ctx.getWsDateTime().getWsCurdateDay());
		ctx.getWsDateTime().setWsCurdateYy(NumberUtils.convert(ctx.getWsDateTime().getWsCurdateYearReference().getBytes(2, 2)).intValue());
		ctx.getGroup1().getCurdateoReference().setBytes(ctx.getWsDateTime().getWsCurdateMmDdYyReference().getBytes());
		ctx.getWsDateTime().setWsCurtimeHh(ctx.getWsDateTime().getWsCurtimeHours());
		ctx.getWsDateTime().setWsCurtimeMm(ctx.getWsDateTime().getWsCurtimeMinute());
		ctx.getWsDateTime().setWsCurtimeSs(ctx.getWsDateTime().getWsCurtimeSecond());
		ctx.getGroup1().getCurtimeoReference().setBytes(ctx.getWsDateTime().getWsCurtimeHhMmSsReference().getBytes());
	}

	/**
	 * Process operation readAuthRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void readAuthRecord(final Copaus1cContext ctx, final ExecutionController ctrl) {
		schedulePsb(ctx, ctrl);
		ctx.getPendingAuthSummary().setPaAcctId(ctx.getWsVariables().getWsAcctId());
		ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().setBytes(ctx.getWsVariables().getWsAuthKeyReference().getBytes());
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("GU  ")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthSummary())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTSUM0").addWhereClause("ACCNTID", "=", ctx.getPendingAuthSummary().getPaAcctIdReference()).segmentArea(ctx.getPendingAuthSummary()).build())
			.getArguments(), ctx);
		ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
		if (ctx.getWsImsVariables().isStatusOk()) {
			ctx.getWsVariables().setAuthsNotEof(true);
		} else if (ctx.getWsImsVariables().isSegmentNotFound() || ctx.getWsImsVariables().isEndOfDb()) {
			ctx.getWsVariables().setAuthsEof(true);
		} else {
			ctx.getWsVariables().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while reading Auth Summary: Code:")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			sendAuthviewScreen(ctx, ctrl);
		}
		if (ctx.getWsVariables().isAuthsNotEof()) {
			ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
				.byValue("1")
				.byValue("GNP ")
				.byReference(ctx.getDibMask())
				.byReference(ctx.getPendingAuthDetails())
				.byValue(ctx.getWsImsVariables().getPautPcbNum())
				.byValue(SSABuilder.newInstance().segmentName("PAUTDTL1").addWhereClause("PAUT9CTS", "=", ctx.getPendingAuthDetails().getPaAuthorizationKeyReference()).segmentArea(ctx.getPendingAuthDetails()).build())
				.getArguments(), ctx);
			ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
			if (ctx.getWsImsVariables().isStatusOk()) {
				ctx.getWsVariables().setAuthsNotEof(true);
			} else if (ctx.getWsImsVariables().isSegmentNotFound() || ctx.getWsImsVariables().isEndOfDb()) {
				ctx.getWsVariables().setAuthsEof(true);
			} else {
				ctx.getWsVariables().setWsErrFlg("Y");
				StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
					.addDelimitedBySize(" System error while reading Auth Details: Code:")
					.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
					.end();
				sendAuthviewScreen(ctx, ctrl);
			}
		}
	}

	/**
	 * Process operation readNextAuthRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void readNextAuthRecord(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("GNP ")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthDetails())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTDTL1").segmentArea(ctx.getPendingAuthDetails()).build())
			.getArguments(), ctx);
		ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
		if (ctx.getWsImsVariables().isStatusOk()) {
			ctx.getWsVariables().setAuthsNotEof(true);
		} else if (ctx.getWsImsVariables().isSegmentNotFound() || ctx.getWsImsVariables().isEndOfDb()) {
			ctx.getWsVariables().setAuthsEof(true);
		} else {
			ctx.getWsVariables().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while reading next Auth: Code:")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			sendAuthviewScreen(ctx, ctrl);
		}
	}

	/**
	 * Process operation updateAuthDetails.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void updateAuthDetails(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctx.getPendingAuthDetails().setBytes(ctx.getWsFraudData().getWsFraudAuthRecordReference().getBytes());
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "RPT DT: " , ctx.getPendingAuthDetails().getPaFraudRptDate());
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("REPL")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthDetails())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTDTL1").build())
			.getArguments(), ctx);
		ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
		if (ctx.getWsImsVariables().isStatusOk()) {
			takeSyncpoint(ctx, ctrl);
			if (ctx.getPendingAuthDetails().isPaFraudRemoved()) {
				ctx.getWsVariables().setWsMessage("AUTH FRAUD REMOVED...");
			} else {
				ctx.getWsVariables().setWsMessage("AUTH MARKED FRAUD...");
			}
		} else {
			rollBack(ctx, ctrl);
			ctx.getWsVariables().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while FRAUD Tagging, ROLLBACK||")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			sendAuthviewScreen(ctx, ctrl);
		}
	}

	/**
	 * Process operation takeSyncpoint.
	 * 
	 * ****************************************************************
	 *  TAKE SYNCPOINT                                                *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void takeSyncpoint(final Copaus1cContext ctx, final ExecutionController ctrl) {
		JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.commit()
		.execute()
		.handleException();
	}

	/**
	 * Process operation rollBack.
	 * 
	 * ****************************************************************
	 *  ROLLBACK THE DB CHANGES                                       *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void rollBack(final Copaus1cContext ctx, final ExecutionController ctrl) {
		JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.rollback()
		.execute()
		.handleException();
	}

	/**
	 * Process operation schedulePsb.
	 * 
	 * ****************************************************************
	 *  SCHEDULE PSB                                                  *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void schedulePsb(final Copaus1cContext ctx, final ExecutionController ctrl) {
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("SCHD")
			.byReference(ctx.getDibMask())
			.byValue(ctx.getWsImsVariables().getPsbNameReference().getBytes())
			.getArguments(), ctx);
		ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
		if (ctx.getWsImsVariables().isPsbScheduledMoreThanOnce()) {
			ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
				.byValue("1")
				.byValue("TERM")
				.byReference(ctx.getDibMask())
				.getArguments(), ctx);
			ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
				.byValue("1")
				.byValue("SCHD")
				.byReference(ctx.getDibMask())
				.byValue(ctx.getWsImsVariables().getPsbNameReference().getBytes())
				.getArguments(), ctx);
			ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
		} 
		if (ctx.getWsImsVariables().isStatusOk()) {
			ctx.getWsImsVariables().setImsPsbSchd(true);
		} else {
			ctx.getWsVariables().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while scheduling PSB: Code:")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			sendAuthviewScreen(ctx, ctrl);
		}
	}

}
