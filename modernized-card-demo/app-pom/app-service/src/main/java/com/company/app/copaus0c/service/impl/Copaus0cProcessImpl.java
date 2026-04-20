
package com.company.app.copaus0c.service.impl;

import com.company.app.copaus0c.business.context.Copaus0cContext;
import com.company.app.copaus0c.service.Copaus0cProcess;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.jhdb.model.SSABuilder;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.jics.ResponseCode;
import com.netfective.bluage.gapwalk.rt.jics.bms.ReceiveMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.bms.SendMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.ReturnBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.XCTLBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsSyncpointBuilder;
import com.netfective.bluage.gapwalk.rt.jics.io.internal.JicsFileBuilder;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Copaus0cProcessImpl
 * 
 * Defines application services for Copaus0cProcess
 * @see Copaus0cProcess
 */
@Service("com.company.app.copaus0c.service.Copaus0cProcess")
@Lazy

public class Copaus0cProcessImpl implements Copaus0cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Copaus0cProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.COPAUS0C.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final Copaus0cContext ctx, final ExecutionController ctrl) {
		ctx.getDfheiblk().bind(ArgUtils.get(ctx, 0));
		ctx.getDfhcommarea().bind(ArgUtils.get(ctx, 1));
		
		/* 
		*****************************************************************
		Program     : COPAUS0C.CBL
		Application : CardDemo - Authorization Module
		Type        : CICS COBOL IMS BMS Program
		Function    : Summary View of Authoriation Messages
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
		No background transparency
		****************************************************************
		**************************************************************** */
		ctx.getWsSwitches().setErrFlgOff(true);
		ctx.getWsSwitches().setAuthsNotEof(true);
		ctx.getCarddemoCommarea().setNextPageNo(true);
		ctx.getWsSwitches().setSendEraseYes(true);
		DataUtils.setToBlank(ctx.getWsVariables().getWsMessageReference());
		DataUtils.setToBlank(ctx.getGroup1().getErrmsgoReference());
		ctx.getGroup1().setAcctidl(-1);
		if (ctx.getDfheiblk().getEibcalen() == 0) {
			ctx.getCarddemoCommarea().getField().initialize();
			ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthSmryReference());
			ctx.getCarddemoCommarea().setCdemoPgmReenter(true);
			ctx.getGroup1().getCopau0aoReference().setBytes(Record.LOW_VALUES);
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		} else {
			int len = ctx.getDfheiblk().getEibcalen();
			ctx.getCarddemoCommarea().setBytes(ctx.getDfhcommarea().getBytes(0, len));
			if (!(ctx.getCarddemoCommarea().isCdemoPgmReenter())) {
				ctx.getCarddemoCommarea().setCdemoPgmReenter(true);
				ctx.getGroup1().getCopau0aoReference().setBytes(Record.LOW_VALUES);
				if (DataUtils.isNumeric(ctx.getCarddemoCommarea().getCdemoAcctIdReference())) {
					ctx.getWsVariables().setWsAcctId(ctx.getCarddemoCommarea().getCdemoAcctIdReference().getValue(String.class));
					ctx.getGroup1().setAcctido(ctx.getCarddemoCommarea().getCdemoAcctIdReference().getValue(String.class));
				} else {
					DataUtils.setToBlank(ctx.getGroup1().getAcctidoReference());
					ctx.getWsVariables().getWsAcctIdReference().setBytes(Record.LOW_VALUES);
				}
				gatherDetails(ctx, ctrl);
				ctx.getWsSwitches().setSendEraseYes(true);
				sendPaulstScreen(ctx, ctrl);
			} else {
				receivePaulstScreen(ctx, ctrl);
				if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhenterReference()) == 0) {
					processEnterKey(ctx, ctrl);
					if (DataUtils.isLowValue(ctx.getWsVariables().getWsAcctIdReference())) {
						DataUtils.setToBlank(ctx.getGroup1().getAcctidoReference());
					} else {
						ctx.getGroup1().getAcctidoReference().setValue(ctx.getWsVariables().getWsAcctIdReference());
					}
					sendPaulstScreen(ctx, ctrl);
				} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf3Reference()) == 0) {
					ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getWsVariables().getWsPgmMenuReference());
					returnToPrevScreen(ctx, ctrl);
					sendPaulstScreen(ctx, ctrl);
				} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf7Reference()) == 0) {
					processPf7Key(ctx, ctrl);
					sendPaulstScreen(ctx, ctrl);
				} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf8Reference()) == 0) {
					processPf8Key(ctx, ctrl);
					sendPaulstScreen(ctx, ctrl);
				} else {
					ctx.getWsSwitches().setWsErrFlg("Y");
					ctx.getGroup1().setAcctidl(-1);
					ctx.getWsVariables().setWsMessage(ctx.getCcdaCommonMessages().getCcdaMsgInvalidKey());
					sendPaulstScreen(ctx, ctrl);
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
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void processEnterKey(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		if (DataUtils.isBlank(ctx.getGroup1().getAcctidiReference()) || DataUtils.isLowValue(ctx.getGroup1().getAcctidiReference())) {
			ctx.getWsVariables().getWsAcctIdReference().setBytes(Record.LOW_VALUES);
			ctx.getWsSwitches().setWsErrFlg("Y");
			ctx.getWsVariables().setWsMessage("Please enter Acct Id...");
			ctx.getGroup1().setAcctidl(-1);
		} else {
			if (!(DataUtils.isNumeric(ctx.getGroup1().getAcctidiReference()))) {
				ctx.getWsVariables().getWsAcctIdReference().setBytes(Record.LOW_VALUES);
				ctx.getWsSwitches().setWsErrFlg("Y");
				ctx.getWsVariables().setWsMessage("Acct Id must be Numeric ...");
				ctx.getGroup1().setAcctidl(-1);
			} else {
				ctx.getWsVariables().getWsAcctIdReference().setValue(ctx.getGroup1().getAcctidiReference());
				ctx.getCarddemoCommarea().setCdemoAcctId(NumberUtils.convert(ctx.getGroup1().getAcctidi()).longValue());
				if (!(DataUtils.isBlank(ctx.getGroup1().getSel0001iReference())) && !(DataUtils.isLowValue(ctx.getGroup1().getSel0001iReference()))) {
					ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference().setValue(ctx.getGroup1().getSel0001iReference());
					ctx.getCarddemoCommarea().setCdemoCpvsPauSelected(ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeys(0));
				} else if (!(DataUtils.isBlank(ctx.getGroup1().getSel0002iReference())) && !(DataUtils.isLowValue(ctx.getGroup1().getSel0002iReference()))) {
					ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference().setValue(ctx.getGroup1().getSel0002iReference());
					ctx.getCarddemoCommarea().setCdemoCpvsPauSelected(ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeys(1));
				} else if (!(DataUtils.isBlank(ctx.getGroup1().getSel0003iReference())) && !(DataUtils.isLowValue(ctx.getGroup1().getSel0003iReference()))) {
					ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference().setValue(ctx.getGroup1().getSel0003iReference());
					ctx.getCarddemoCommarea().setCdemoCpvsPauSelected(ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeys(2));
				} else if (!(DataUtils.isBlank(ctx.getGroup1().getSel0004iReference())) && !(DataUtils.isLowValue(ctx.getGroup1().getSel0004iReference()))) {
					ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference().setValue(ctx.getGroup1().getSel0004iReference());
					ctx.getCarddemoCommarea().setCdemoCpvsPauSelected(ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeys(3));
				} else if (!(DataUtils.isBlank(ctx.getGroup1().getSel0005iReference())) && !(DataUtils.isLowValue(ctx.getGroup1().getSel0005iReference()))) {
					ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference().setValue(ctx.getGroup1().getSel0005iReference());
					ctx.getCarddemoCommarea().setCdemoCpvsPauSelected(ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeys(4));
				} else {
					DataUtils.setToBlank(ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference());
					DataUtils.setToBlank(ctx.getCarddemoCommarea().getCdemoCpvsPauSelectedReference());
				}
				if (!(DataUtils.isBlank(ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference())) && !(DataUtils.isLowValue(ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference())) && !(DataUtils.isBlank(ctx.getCarddemoCommarea().getCdemoCpvsPauSelectedReference())) && !(DataUtils.isLowValue(ctx.getCarddemoCommarea().getCdemoCpvsPauSelectedReference()))) {
					if (DataUtils.compare(ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference(), "S") == 0 || DataUtils.compare(ctx.getCarddemoCommarea().getCdemoCpvsPauSelFlgReference(), "s") == 0) {
						ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthDtlReference());
						ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsVariables().getWsCicsTranidReference());
						ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthSmryReference());
						ctx.getCarddemoCommarea().setCdemoPgmContext(0);
						ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
						XCTLBuilder.newInstance(ctx.getJicsEiblk(), ctx).withProgram(ctx.getCarddemoCommarea().getCdemoToProgramReference()).withNonParentCommarea(ctx.getCarddemoCommarea()).execute().handleException();
					} else {
						ctx.getWsVariables().setWsMessage("Invalid selection. Valid value is S");
						ctx.getGroup1().setAcctidl(-1);
					}
				} 
			}
		}
		gatherDetails(ctx, ctrl);
	}

	/**
	 * Process operation gatherDetails.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void gatherDetails(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ctx.getGroup1().setAcctidl(-1);
		ctx.getCarddemoCommarea().setCdemoCpvsPageNum(0);
		if (!(DataUtils.isLowValue(ctx.getWsVariables().getWsAcctIdReference()))) {
			gatherAccountDetails(ctx, ctrl);
			initializeAuthData(ctx, ctrl);
			if (ctx.getWsSwitches().isFoundPautSmrySeg()) {
				processPageForward(ctx, ctrl);
			} 
		}
	}

	/**
	 * Process operation processPf7Key.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void processPf7Key(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		if (ctx.getCarddemoCommarea().getCdemoCpvsPageNum() > 1) {
			ctx.getCarddemoCommarea().setCdemoCpvsPageNum(ctx.getCarddemoCommarea().getCdemoCpvsPageNum() - 1);
			ctx.getWsVariables().setWsAuthKeySave(ctx.getCarddemoCommarea().getItemFromCdemoCpvsPaukeyPrevPg(ctx.getCarddemoCommarea().getCdemoCpvsPageNum() - 1));
			getAuthSummary(ctx, ctrl);
			ctx.getWsSwitches().setSendEraseNo(true);
			ctx.getCarddemoCommarea().setNextPageYes(true);
			ctx.getGroup1().setAcctidl(-1);
			initializeAuthData(ctx, ctrl);
			processPageForward(ctx, ctrl);
		} else {
			ctx.getWsVariables().setWsMessage("You are already at the top of the page...");
			ctx.getWsSwitches().setSendEraseNo(true);
		}
	}

	/**
	 * Process operation processPf8Key.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void processPf8Key(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		if (DataUtils.isBlank(ctx.getCarddemoCommarea().getCdemoCpvsPaukeyLastReference()) || DataUtils.isLowValue(ctx.getCarddemoCommarea().getCdemoCpvsPaukeyLastReference())) {
			ctx.getWsVariables().getWsAuthKeySaveReference().setBytes(Record.LOW_VALUES);
		} else {
			ctx.getWsVariables().getWsAuthKeySaveReference().setValue(ctx.getCarddemoCommarea().getCdemoCpvsPaukeyLastReference());
			getAuthSummary(ctx, ctrl);
			repositionAuthorizations(ctx, ctrl);
		}
		ctx.getGroup1().setAcctidl(-1);
		ctx.getWsSwitches().setSendEraseNo(true);
		if (ctx.getCarddemoCommarea().isNextPageYes()) {
			initializeAuthData(ctx, ctrl);
			processPageForward(ctx, ctrl);
		} else {
			ctx.getWsVariables().setWsMessage("You are already at the bottom of the page...");
		}
	}

	/**
	 * Process operation processPageForward.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void processPageForward(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		if (ctx.getWsSwitches().isErrFlgOff()) {
			ctx.getWsVariables().setWsIdx(1);
			ctx.getCarddemoCommarea().getCdemoCpvsPaukeyLastReference().setBytes(Record.LOW_VALUES);
			while (!(ctx.getWsVariables().getWsIdx() > 5 || ctx.getWsSwitches().isAuthsEof() || ctx.getWsSwitches().isErrFlgOn())) {
				if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf7Reference()) == 0 && ctx.getWsVariables().getWsIdx() == 1) {
					repositionAuthorizations(ctx, ctrl);
				} else {
					getAuthorizations(ctx, ctrl);
				}
				if (ctx.getWsSwitches().isAuthsNotEof() && ctx.getWsSwitches().isErrFlgOff()) {
					populateAuthList(ctx, ctrl);
					ctx.getWsVariables().setWsIdx(ctx.getWsVariables().getWsIdx() + 1);
					ctx.getCarddemoCommarea().getCdemoCpvsPaukeyLastReference().setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
					if (ctx.getWsVariables().getWsIdx() == 2) {
						ctx.getCarddemoCommarea().setCdemoCpvsPageNum(ctx.getCarddemoCommarea().getCdemoCpvsPageNum() + 1);
						ctx.getCarddemoCommarea().getItemFromCdemoCpvsPaukeyPrevPgReference(ctx.getCarddemoCommarea().getCdemoCpvsPageNum() - 1).setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
					} 
				} 
			}
			if (ctx.getWsSwitches().isAuthsNotEof() && ctx.getWsSwitches().isErrFlgOff()) {
				getAuthorizations(ctx, ctrl);
				if (ctx.getWsSwitches().isAuthsNotEof() && ctx.getWsSwitches().isErrFlgOff()) {
					ctx.getCarddemoCommarea().setNextPageYes(true);
				} else {
					ctx.getCarddemoCommarea().setNextPageNo(true);
				}
			} 
		}
	}

	/**
	 * Process operation getAuthorizations.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void getAuthorizations(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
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
			ctx.getWsSwitches().setAuthsNotEof(true);
		} else if (ctx.getWsImsVariables().isSegmentNotFound() || ctx.getWsImsVariables().isEndOfDb()) {
			ctx.getWsSwitches().setAuthsEof(true);
		} else {
			ctx.getWsSwitches().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while reading AUTH Details: Code:")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		}
	}

	/**
	 * Process operation repositionAuthorizations.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void repositionAuthorizations(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().setBytes(ctx.getWsVariables().getWsAuthKeySaveReference().getBytes());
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
			ctx.getWsSwitches().setAuthsNotEof(true);
		} else if (ctx.getWsImsVariables().isSegmentNotFound() || ctx.getWsImsVariables().isEndOfDb()) {
			ctx.getWsSwitches().setAuthsEof(true);
		} else {
			ctx.getWsSwitches().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while repos. AUTH Details: Code:")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		}
	}

	/**
	 * Process operation populateAuthList.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void populateAuthList(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ctx.getWsVariables().getWsAuthAmtReference().setValue(ctx.getPendingAuthDetails().getPaApprovedAmt());
		ctx.getWsVariables().getWsAuthTimeReference().setBytes(ctx.getPendingAuthDetails().getPaAuthOrigTimeReference().getBytes(0, 2), 0, 2);
		ctx.getWsVariables().getWsAuthTimeReference().setBytes(ctx.getPendingAuthDetails().getPaAuthOrigTimeReference().getBytes(2, 2), 3, 2);
		ctx.getWsVariables().getWsAuthTimeReference().setBytes(ctx.getPendingAuthDetails().getPaAuthOrigTimeReference().getBytes(4, 2), 6, 2);
		ctx.getWsDateTime().setWsCurdateYy(NumberUtils.convert(ctx.getPendingAuthDetails().getPaAuthOrigDateReference().getBytes(0, 2)).intValue());
		ctx.getWsDateTime().setWsCurdateMm(NumberUtils.convert(ctx.getPendingAuthDetails().getPaAuthOrigDateReference().getBytes(2, 2)).intValue());
		ctx.getWsDateTime().setWsCurdateDd(NumberUtils.convert(ctx.getPendingAuthDetails().getPaAuthOrigDateReference().getBytes(4, 2)).intValue());
		ctx.getWsVariables().getWsAuthDateReference().setBytes(ctx.getWsDateTime().getWsCurdateMmDdYyReference().getBytes());
		if (DataUtils.compare(ctx.getPendingAuthDetails().getPaAuthRespCodeReference(), "00") == 0) {
			ctx.getWsVariables().setWsAuthAprvStat("A");
		} else {
			ctx.getWsVariables().setWsAuthAprvStat("D");
		}
		if (ctx.getWsVariables().getWsIdx() == 1) {
			ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeysReference(0).setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
			ctx.getGroup1().setTrnid01i(ctx.getPendingAuthDetails().getPaTransactionId());
			ctx.getGroup1().getPdate01iReference().setValue(ctx.getWsVariables().getWsAuthDateReference());
			ctx.getGroup1().getPtime01iReference().setValue(ctx.getWsVariables().getWsAuthTimeReference());
			ctx.getGroup1().getPtype01iReference().setValue(ctx.getPendingAuthDetails().getPaAuthTypeReference());
			ctx.getGroup1().getPaprv01iReference().setValue(ctx.getWsVariables().getWsAuthAprvStatReference());
			ctx.getGroup1().getPstat01iReference().setValue(ctx.getPendingAuthDetails().getPaMatchStatusReference());
			ctx.getGroup1().setPamt001i(ctx.getWsVariables().getWsAuthAmt());
			ctx.getGroup1().getSel0001aReference().setValue(ctx.getDfhbmsca().getDfhbmunpReference());
		} else if (ctx.getWsVariables().getWsIdx() == 2) {
			ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeysReference(1).setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
			ctx.getGroup1().setTrnid02i(ctx.getPendingAuthDetails().getPaTransactionId());
			ctx.getGroup1().getPdate02iReference().setValue(ctx.getWsVariables().getWsAuthDateReference());
			ctx.getGroup1().getPtime02iReference().setValue(ctx.getWsVariables().getWsAuthTimeReference());
			ctx.getGroup1().getPtype02iReference().setValue(ctx.getPendingAuthDetails().getPaAuthTypeReference());
			ctx.getGroup1().getPaprv02iReference().setValue(ctx.getWsVariables().getWsAuthAprvStatReference());
			ctx.getGroup1().getPstat02iReference().setValue(ctx.getPendingAuthDetails().getPaMatchStatusReference());
			ctx.getGroup1().setPamt002i(ctx.getWsVariables().getWsAuthAmt());
			ctx.getGroup1().getSel0002aReference().setValue(ctx.getDfhbmsca().getDfhbmunpReference());
		} else if (ctx.getWsVariables().getWsIdx() == 3) {
			ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeysReference(2).setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
			ctx.getGroup1().setTrnid03i(ctx.getPendingAuthDetails().getPaTransactionId());
			ctx.getGroup1().getPdate03iReference().setValue(ctx.getWsVariables().getWsAuthDateReference());
			ctx.getGroup1().getPtime03iReference().setValue(ctx.getWsVariables().getWsAuthTimeReference());
			ctx.getGroup1().getPtype03iReference().setValue(ctx.getPendingAuthDetails().getPaAuthTypeReference());
			ctx.getGroup1().getPaprv03iReference().setValue(ctx.getWsVariables().getWsAuthAprvStatReference());
			ctx.getGroup1().getPstat03iReference().setValue(ctx.getPendingAuthDetails().getPaMatchStatusReference());
			ctx.getGroup1().setPamt003i(ctx.getWsVariables().getWsAuthAmt());
			ctx.getGroup1().getSel0003aReference().setValue(ctx.getDfhbmsca().getDfhbmunpReference());
		} else if (ctx.getWsVariables().getWsIdx() == 4) {
			ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeysReference(3).setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
			ctx.getGroup1().setTrnid04i(ctx.getPendingAuthDetails().getPaTransactionId());
			ctx.getGroup1().getPdate04iReference().setValue(ctx.getWsVariables().getWsAuthDateReference());
			ctx.getGroup1().getPtime04iReference().setValue(ctx.getWsVariables().getWsAuthTimeReference());
			ctx.getGroup1().getPtype04iReference().setValue(ctx.getPendingAuthDetails().getPaAuthTypeReference());
			ctx.getGroup1().getPaprv04iReference().setValue(ctx.getWsVariables().getWsAuthAprvStatReference());
			ctx.getGroup1().getPstat04iReference().setValue(ctx.getPendingAuthDetails().getPaMatchStatusReference());
			ctx.getGroup1().setPamt004i(ctx.getWsVariables().getWsAuthAmt());
			ctx.getGroup1().getSel0004aReference().setValue(ctx.getDfhbmsca().getDfhbmunpReference());
		} else if (ctx.getWsVariables().getWsIdx() == 5) {
			ctx.getCarddemoCommarea().getItemFromCdemoCpvsAuthKeysReference(4).setBytes(ctx.getPendingAuthDetails().getPaAuthorizationKeyReference().getBytes());
			ctx.getGroup1().setTrnid05i(ctx.getPendingAuthDetails().getPaTransactionId());
			ctx.getGroup1().getPdate05iReference().setValue(ctx.getWsVariables().getWsAuthDateReference());
			ctx.getGroup1().getPtime05iReference().setValue(ctx.getWsVariables().getWsAuthTimeReference());
			ctx.getGroup1().getPtype05iReference().setValue(ctx.getPendingAuthDetails().getPaAuthTypeReference());
			ctx.getGroup1().getPaprv05iReference().setValue(ctx.getWsVariables().getWsAuthAprvStatReference());
			ctx.getGroup1().getPstat05iReference().setValue(ctx.getPendingAuthDetails().getPaMatchStatusReference());
			ctx.getGroup1().setPamt005i(ctx.getWsVariables().getWsAuthAmt());
			ctx.getGroup1().getSel0005aReference().setValue(ctx.getDfhbmsca().getDfhbmunpReference());
		} else {
			
			/* 
			Do nothing */
		}
	}

	/**
	 * Process operation initializeAuthData.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void initializeAuthData(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ctx.getWsVariables().setWsIdx(1);
		while (ctx.getWsVariables().getWsIdx() <= 5) {
			if (ctx.getWsVariables().getWsIdx() == 1) {
				ctx.getGroup1().getSel0001aReference().setValue(ctx.getDfhbmsca().getDfhbmproReference());
				DataUtils.setToBlank(ctx.getGroup1().getTrnid01iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPdate01iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtime01iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtype01iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPaprv01iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPstat01iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPamt001iReference());
			} else if (ctx.getWsVariables().getWsIdx() == 2) {
				ctx.getGroup1().getSel0002aReference().setValue(ctx.getDfhbmsca().getDfhbmproReference());
				DataUtils.setToBlank(ctx.getGroup1().getTrnid02iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPdate02iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtime02iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtype02iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPaprv02iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPstat02iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPamt002iReference());
			} else if (ctx.getWsVariables().getWsIdx() == 3) {
				ctx.getGroup1().getSel0003aReference().setValue(ctx.getDfhbmsca().getDfhbmproReference());
				DataUtils.setToBlank(ctx.getGroup1().getTrnid03iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPdate03iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtime03iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtype03iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPaprv03iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPstat03iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPamt003iReference());
			} else if (ctx.getWsVariables().getWsIdx() == 4) {
				ctx.getGroup1().getSel0004aReference().setValue(ctx.getDfhbmsca().getDfhbmproReference());
				DataUtils.setToBlank(ctx.getGroup1().getTrnid04iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPdate04iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtime04iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtype04iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPaprv04iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPstat04iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPamt004iReference());
			} else if (ctx.getWsVariables().getWsIdx() == 5) {
				ctx.getGroup1().getSel0005aReference().setValue(ctx.getDfhbmsca().getDfhbmproReference());
				DataUtils.setToBlank(ctx.getGroup1().getTrnid05iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPdate05iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtime05iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPtype05iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPaprv05iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPstat05iReference());
				DataUtils.setToBlank(ctx.getGroup1().getPamt005iReference());
			} else {
				
				/* 
				Do nothing */
			}
			ctx.getWsVariables().setWsIdx(ctx.getWsVariables().getWsIdx() + 1);
		}
	}

	/**
	 * Process operation returnToPrevScreen.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void returnToPrevScreen(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		if (DataUtils.isLowValue(ctx.getCarddemoCommarea().getCdemoToProgramReference()) || DataUtils.isBlank(ctx.getCarddemoCommarea().getCdemoToProgramReference())) {
			ctx.getCarddemoCommarea().setCdemoToProgram("COSGN00C");
		} 
		ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsVariables().getWsCicsTranidReference());
		ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthSmryReference());
		DataUtils.setToZeroes(ctx.getCarddemoCommarea().getCdemoPgmContextReference());
		XCTLBuilder.newInstance(ctx.getJicsEiblk(), ctx).withProgram(ctx.getCarddemoCommarea().getCdemoToProgramReference()).withNonParentCommarea(ctx.getCarddemoCommarea()).execute().handleException();
	}

	/**
	 * Process operation sendPaulstScreen.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void sendPaulstScreen(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		if (ctx.getWsImsVariables().isImsPsbSchd()) {
			ctx.getWsImsVariables().setImsPsbNotSchd(true);
			JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.commit()
			.execute()
			.handleException();
		} 
		populateHeaderInfo(ctx, ctrl);
		ctx.getGroup1().setErrmsgo(ctx.getWsVariables().getWsMessage());
		if (ctx.getWsSwitches().isSendEraseYes()) {
			SendMapBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.withMap("COPAU0A")
			.withMapset("COPAU00")
			.withData(ctx.getGroup1().getCopau0aoReference())
			.withErase()
			.withCursor()
			.execute()
			.handleException();
		} else {
			SendMapBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.withMap("COPAU0A")
			.withMapset("COPAU00")
			.withData(ctx.getGroup1().getCopau0aoReference())
			.withCursor()
			.execute()
			.handleException();
		}
	}

	/**
	 * Process operation receivePaulstScreen.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void receivePaulstScreen(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ReceiveMapBuilder.newInstance(ctx.getJicsEiblk(), ctrl.getExecutionContext(), ctx)
		.withMap("COPAU0A")
		.withMapset("COPAU00")
		.into(ctx.getGroup1().getCopau0aiReference())
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsRespCd(ctx.getDfheiblk().getEibresp());
		
		/* 
		WARNING: assignment between EIBRESP2 [binary(8, 0)] and WS-REAS-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsReasCd(ctx.getDfheiblk().getEibresp2());
	}

	/**
	 * Process operation populateHeaderInfo.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void populateHeaderInfo(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ctx.getWsDateTime().getWsCurdateDataReference().setBytes(DataUtils.getBytes(DateHelper.getFormattedDate("yyyyMMddHHmmssSSZZZ")));
		ctx.getGroup1().getTitle01oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle01Reference());
		ctx.getGroup1().getTitle02oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle02Reference());
		ctx.getGroup1().getTrnnameoReference().setValue(ctx.getWsVariables().getWsCicsTranidReference());
		ctx.getGroup1().getPgmnameoReference().setValue(ctx.getWsVariables().getWsPgmAuthSmryReference());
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
	 * Process operation gatherAccountDetails.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void gatherAccountDetails(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		getcardxrefByacct(ctx, ctrl);
		getacctdataByacct(ctx, ctrl);
		getcustdataBycust(ctx, ctrl);
		ctx.getGroup1().setCustido(ctx.getCustomerRecord().getCustIdReference().getValue(String.class));
		StringConcatenationBuilder.newInstance(ctx.getGroup1().getCnameoReference())
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustFirstName()," ")
			.addDelimitedBySize(" ")
			.addDelimitedBySize(ctx.getCustomerRecord().getCustMiddleNameReference().getBytes(0, 1))
			.addDelimitedBySize(" ")
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustLastName()," ")
			.end();
		StringConcatenationBuilder.newInstance(ctx.getGroup1().getAddr001oReference())
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustAddrLine1(),"  ")
			.addDelimitedBySize(",")
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustAddrLine2(),"  ")
			.end();
		StringConcatenationBuilder.newInstance(ctx.getGroup1().getAddr002oReference())
			.addDelimitedByLiteral(ctx.getCustomerRecord().getCustAddrLine3(),"  ")
			.addDelimitedBySize(",")
			.addDelimitedBySize(ctx.getCustomerRecord().getCustAddrStateCdReference().getBytes())
			.addDelimitedBySize(",")
			.addDelimitedBySize(ctx.getCustomerRecord().getCustAddrZipReference().getBytes(0, 5))
			.end();
		ctx.getGroup1().setPhone1o(ctx.getCustomerRecord().getCustPhoneNum1());
		ctx.getWsVariables().getWsDisplayAmt12Reference().setValue(ctx.getAccountRecord().getAcctCreditLimit());
		ctx.getGroup1().setCredlimo(ctx.getWsVariables().getWsDisplayAmt12());
		ctx.getWsVariables().getWsDisplayAmt9Reference().setValue(ctx.getAccountRecord().getAcctCashCreditLimit());
		ctx.getGroup1().setCashlimo(ctx.getWsVariables().getWsDisplayAmt9());
		getAuthSummary(ctx, ctrl);
		if (ctx.getWsSwitches().isFoundPautSmrySeg()) {
			ctx.getWsVariables().setWsDisplayCount(ctx.getPendingAuthSummary().getPaApprovedAuthCnt());
			ctx.getGroup1().setApprcnto(ctx.getWsVariables().getWsDisplayCountReference().getValue(String.class));
			ctx.getWsVariables().setWsDisplayCount(ctx.getPendingAuthSummary().getPaDeclinedAuthCnt());
			ctx.getGroup1().setDeclcnto(ctx.getWsVariables().getWsDisplayCountReference().getValue(String.class));
			ctx.getWsVariables().getWsDisplayAmt12Reference().setValue(ctx.getPendingAuthSummary().getPaCreditBalance());
			ctx.getGroup1().setCredbalo(ctx.getWsVariables().getWsDisplayAmt12());
			ctx.getWsVariables().getWsDisplayAmt9Reference().setValue(ctx.getPendingAuthSummary().getPaCashBalance());
			ctx.getGroup1().setCashbalo(ctx.getWsVariables().getWsDisplayAmt9());
			ctx.getWsVariables().getWsDisplayAmt9Reference().setValue(ctx.getPendingAuthSummary().getPaApprovedAuthAmt());
			ctx.getGroup1().setAppramto(ctx.getWsVariables().getWsDisplayAmt9());
			ctx.getWsVariables().getWsDisplayAmt9Reference().setValue(ctx.getPendingAuthSummary().getPaDeclinedAuthAmt());
			ctx.getGroup1().setDeclamto(ctx.getWsVariables().getWsDisplayAmt9());
		} else {
			DataUtils.setToZeroes(ctx.getGroup1().getApprcntoReference());
			DataUtils.setToZeroes(ctx.getGroup1().getDeclcntoReference());
			DataUtils.setToZeroes(ctx.getGroup1().getCredbaloReference());
			DataUtils.setToZeroes(ctx.getGroup1().getCashbaloReference());
			DataUtils.setToZeroes(ctx.getGroup1().getAppramtoReference());
			DataUtils.setToZeroes(ctx.getGroup1().getDeclamtoReference());
		}
	}

	/**
	 * Process operation getcardxrefByacct.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void getcardxrefByacct(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		Read the Card file. Access via alternate index ACCTID
		**************************************************************** */
		ctx.getWsVariables().getWsCardRidAcctIdXReference().setValue(ctx.getWsVariables().getWsAcctIdReference());
		JicsFileBuilder.newInstance(ctx.getWsVariables().getWsCardxrefnameAcctPathReference(), ctx.getJicsEiblk(), ctx, ctrl.getExecutionContext())
		.read()
		.into(ctx.getCardXrefRecord())
		.length(ctx.getCardXrefRecord().getSize())
		.recordIndentificationField(ctx.getWsVariables().getWsCardRidAcctIdXReference())
		.keyLength(ctx.getWsVariables().getWsCardRidAcctIdXReference().getRecord().getSize(),false)
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsRespCd(ctx.getDfheiblk().getEibresp());
		
		/* 
		WARNING: assignment between EIBRESP2 [binary(8, 0)] and WS-REAS-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsReasCd(ctx.getDfheiblk().getEibresp2());
		if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NORMAL.getIntValue()) {
			ctx.getCarddemoCommarea().setCdemoCustId(ctx.getCardXrefRecord().getXrefCustId());
			ctx.getCarddemoCommarea().setCdemoCardNum(NumberUtils.convert(ctx.getCardXrefRecord().getXrefCardNum()).longValue());
		} else if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NOTFND.getIntValue()) {
			ctx.getWsVariables().setWsRespCdDis(ctx.getWsVariables().getWsRespCd());
			ctx.getWsVariables().setWsReasCdDis(ctx.getWsVariables().getWsReasCd());
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize("Account:")
				.addDelimitedBySize(ctx.getWsVariables().getWsAcctIdReference().getBytes())
				.addDelimitedBySize(" not found in XREF file. Resp:")
				.addDelimitedBySize(ctx.getWsVariables().getWsRespCdDisReference().getValue(String.class))
				.addDelimitedBySize(" Reas:")
				.addDelimitedBySize(ctx.getWsVariables().getWsReasCdDisReference().getValue(String.class))
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		} else {
			ctx.getWsSwitches().setWsErrFlg("Y");
			ctx.getWsVariables().setWsRespCdDis(ctx.getWsVariables().getWsRespCd());
			ctx.getWsVariables().setWsReasCdDis(ctx.getWsVariables().getWsReasCd());
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize("Account:")
				.addDelimitedBySize(ctx.getWsVariables().getWsCardRidAcctIdXReference().getBytes())
				.addDelimitedBySize(" System error while reading XREF file. Resp:")
				.addDelimitedBySize(ctx.getWsVariables().getWsRespCdDisReference().getValue(String.class))
				.addDelimitedBySize(" Reas:")
				.addDelimitedBySize(ctx.getWsVariables().getWsReasCdDisReference().getValue(String.class))
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		}
	}

	/**
	 * Process operation getacctdataByacct.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void getacctdataByacct(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ctx.getWsVariables().setWsCardRidAcctId(ctx.getCardXrefRecord().getXrefAcctId());
		JicsFileBuilder.newInstance(ctx.getWsVariables().getWsAcctfilenameReference(), ctx.getJicsEiblk(), ctx, ctrl.getExecutionContext())
		.read()
		.into(ctx.getAccountRecord())
		.length(ctx.getAccountRecord().getSize())
		.recordIndentificationField(ctx.getWsVariables().getWsCardRidAcctIdXReference())
		.keyLength(ctx.getWsVariables().getWsCardRidAcctIdXReference().getRecord().getSize(),false)
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsRespCd(ctx.getDfheiblk().getEibresp());
		
		/* 
		WARNING: assignment between EIBRESP2 [binary(8, 0)] and WS-REAS-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsReasCd(ctx.getDfheiblk().getEibresp2());
		if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NORMAL.getIntValue()) {
			
			/* 
			Do nothing */
		} else if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NOTFND.getIntValue()) {
			ctx.getWsVariables().setWsRespCdDis(ctx.getWsVariables().getWsRespCd());
			ctx.getWsVariables().setWsReasCdDis(ctx.getWsVariables().getWsReasCd());
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize("Account:")
				.addDelimitedBySize(ctx.getWsVariables().getWsCardRidAcctIdXReference().getBytes())
				.addDelimitedBySize(" not found in ACCT file. Resp:")
				.addDelimitedBySize(ctx.getWsVariables().getWsRespCdDisReference().getValue(String.class))
				.addDelimitedBySize(" Reas:")
				.addDelimitedBySize(ctx.getWsVariables().getWsReasCdDisReference().getValue(String.class))
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		} else {
			ctx.getWsSwitches().setWsErrFlg("Y");
			ctx.getWsVariables().setWsRespCdDis(ctx.getWsVariables().getWsRespCd());
			ctx.getWsVariables().setWsReasCdDis(ctx.getWsVariables().getWsReasCd());
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize("Account:")
				.addDelimitedBySize(ctx.getWsVariables().getWsCardRidAcctIdXReference().getBytes())
				.addDelimitedBySize(" System error while reading ACCT file. Resp:")
				.addDelimitedBySize(ctx.getWsVariables().getWsRespCdDisReference().getValue(String.class))
				.addDelimitedBySize(" Reas:")
				.addDelimitedBySize(ctx.getWsVariables().getWsReasCdDisReference().getValue(String.class))
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		}
	}

	/**
	 * Process operation getcustdataBycust.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void getcustdataBycust(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		ctx.getWsVariables().setWsCardRidCustId(ctx.getCardXrefRecord().getXrefCustId());
		JicsFileBuilder.newInstance(ctx.getWsVariables().getWsCustfilenameReference(), ctx.getJicsEiblk(), ctx, ctrl.getExecutionContext())
		.read()
		.into(ctx.getCustomerRecord())
		.length(ctx.getCustomerRecord().getSize())
		.recordIndentificationField(ctx.getWsVariables().getWsCardRidCustIdXReference())
		.keyLength(ctx.getWsVariables().getWsCardRidCustIdXReference().getRecord().getSize(),false)
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsRespCd(ctx.getDfheiblk().getEibresp());
		
		/* 
		WARNING: assignment between EIBRESP2 [binary(8, 0)] and WS-REAS-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsReasCd(ctx.getDfheiblk().getEibresp2());
		if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NORMAL.getIntValue()) {
			
			/* 
			Do nothing */
		} else if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NOTFND.getIntValue()) {
			ctx.getWsVariables().setWsRespCdDis(ctx.getWsVariables().getWsRespCd());
			ctx.getWsVariables().setWsReasCdDis(ctx.getWsVariables().getWsReasCd());
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize("Customer:")
				.addDelimitedBySize(ctx.getWsVariables().getWsCardRidCustIdXReference().getBytes())
				.addDelimitedBySize(" not found in CUST file. Resp:")
				.addDelimitedBySize(ctx.getWsVariables().getWsRespCdDisReference().getValue(String.class))
				.addDelimitedBySize(" Reas:")
				.addDelimitedBySize(ctx.getWsVariables().getWsReasCdDisReference().getValue(String.class))
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		} else {
			ctx.getWsSwitches().setWsErrFlg("Y");
			ctx.getWsVariables().setWsRespCdDis(ctx.getWsVariables().getWsRespCd());
			ctx.getWsVariables().setWsReasCdDis(ctx.getWsVariables().getWsReasCd());
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize("Customer:")
				.addDelimitedBySize(ctx.getWsVariables().getWsCardRidCustIdXReference().getBytes())
				.addDelimitedBySize(" System error while reading CUST file. Resp:")
				.addDelimitedBySize(ctx.getWsVariables().getWsRespCdDisReference().getValue(String.class))
				.addDelimitedBySize(" Reas:")
				.addDelimitedBySize(ctx.getWsVariables().getWsReasCdDisReference().getValue(String.class))
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		}
	}

	/**
	 * Process operation getAuthSummary.
	 * 
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void getAuthSummary(final Copaus0cContext ctx, final ExecutionController ctrl) {
		/* 
		**************************************************************** */
		schedulePsb(ctx, ctrl);
		ctx.getPendingAuthSummary().setPaAcctId(ctx.getCarddemoCommarea().getCdemoAcctId());
		
		/* 
		MOVE XREF-ACCT-ID                    TO PA-ACCT-ID */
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
			ctx.getWsSwitches().setFoundPautSmrySeg(true);
		} else if (ctx.getWsImsVariables().isSegmentNotFound()) {
			ctx.getWsSwitches().setNfoundPautSmrySeg(true);
		} else {
			ctx.getWsSwitches().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while reading AUTH Summary: Code:")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		}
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
	public void schedulePsb(final Copaus0cContext ctx, final ExecutionController ctrl) {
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
			ctx.getWsSwitches().setWsErrFlg("Y");
			StringConcatenationBuilder.newInstance(ctx.getWsVariables().getWsMessageReference())
				.addDelimitedBySize(" System error while scheduling PSB: Code:")
				.addDelimitedBySize(ctx.getWsImsVariables().getImsReturnCodeReference().getBytes())
				.end();
			ctx.getGroup1().setAcctidl(-1);
			sendPaulstScreen(ctx, ctrl);
		}
	}

}
