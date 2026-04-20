
package com.company.app.copaua0c.statemachine;

import com.company.app.copaua0c.business.context.Copaua0cContext;
import com.company.app.copaua0c.service.Copaua0cProcess;
import com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineController.Events;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.jhdb.model.SSABuilder;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.jics.ResponseCode;
import com.netfective.bluage.gapwalk.rt.jics.control.RetrieveBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.ReturnBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsSyncpointBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsTDQueueBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsTimeBuilder;
import com.netfective.bluage.gapwalk.rt.jics.io.internal.JicsFileBuilder;
import com.netfective.bluage.gapwalk.rt.statemachine.StateMachineControllerWithContinuation;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.MessageQueueBuilder;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Service class containing states process used to drive state machine "Copaua0cProcedureDivisionStateMachine".
 */
@Service("com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineService")
@Lazy
public class Copaua0cProcedureDivisionStateMachineService {
	
	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Copaua0cProcedureDivisionStateMachineService.class);

	/**
	 * The associated state machine controller.
	 */
	@Autowired
	@Qualifier("com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineController")	
	private StateMachineControllerWithContinuation<Events> instanceStateMachineController;
	
	
	/**
	 * Service used by the state machine.
	 */
	@Autowired
	@Qualifier("com.company.app.copaua0c.service.Copaua0cProcess")
	private Copaua0cProcess instanceCopaua0cProcess;
	
	
	

	/**
	 * State process operation mainPara.
	 * 
	 * PROGRAM-ID.COPAUA0C.
	 *  AUTHOR.     SOUMA GHOSH.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainPara(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getDfheiblk().bind(ArgUtils.get(ctx, 0));
		ctx.getDfhcommarea().bind(ArgUtils.get(ctx, 1));
		
		/* 
		*****************************************************************
		Program     : COPAUA0C.CBL
		Application : CardDemo - Authorization Module
		Type        : CICS COBOL IMS MQ Program
		Function    : Card Authorization Decision Program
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
		Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:16:00 CDT
		------------------------------------------------------------- *
		------------------------------------------------------------- *
		------------------------------------------------------------- * */
		instanceStateMachineController.addContinuationEvent(Events.TO_MAIN_PARA_POST__1000INITIALIZE_THRU__1000EXIT, "END_OF__1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT");
		instanceStateMachineController.sendEvent(Events.TO__1000_INITIALIZE);

	}
	/**
	 * State process operation _1000Initialize.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000Initialize(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		RetrieveBuilder.newInstance(ctx.getJicsEiblk().getRecord(), ctrl.getExecutionContext(), ctx)
		.into(ctx.getMqmTriggerData().getMqtmReference())
		.execute();
		if (ctx.getDfheiblk().getEibresp() == ResponseCode.NORMAL.getIntValue()) {
			ctx.getWsVariables().getWsRequestQnameReference().setValue(ctx.getMqmTriggerData().getMqtmQnameReference());
			ctx.getWsVariables().getWsTriggerDataReference().setValue(ctx.getMqmTriggerData().getMqtmTriggerdataReference());
		} 
		ctx.getWsVariables().setWsWaitInterval(5000);
		instanceStateMachineController.addContinuationEvent(Events.TO__1000_INITIALIZE_POST__1100OPENREQUESTQUEUE_THRU__1100EXIT, "END_OF__1100_OPEN_REQUEST_QUEUE_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__1100_OPEN_REQUEST_QUEUE);

	}
	/**
	 * State process operation _1100OpenRequestQueue.
	 * 
	 *  ------------------------------------------------------------- *
	 *   OPEN THE REQUEST QUEUE                                       *
	 *  ------------------------------------------_------------------ *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1100OpenRequestQueue(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getMqmOdRequest().getMqodObjecttypeReference().setValue(ctx.getCmqvMqod().getMqotQReference());
		ctx.getMqmOdRequest().getMqodObjectnameReference().setValue(ctx.getWsVariables().getWsRequestQnameReference());
		ctx.getWsVariables().getWsOptionsReference().setValue(ctx.getCmqvMqoo().getMqooInputSharedReference());
		MessageQueueBuilder.newInstance(ctx)
		.command("OPEN")
		.hConn(ctx.getW01HconnRequest().getW01HconnRequestReference())
		.objDesc(ctx.getMqmOdRequest())
		.options(ctx.getWsVariables().getWsOptionsReference())
		.hObj(ctx.getW01HobjRequest().getW01HobjRequestReference())
		.compCode(ctx.getWsVariables().getWsCompcodeReference())
		.reason(ctx.getWsVariables().getWsReasonReference())
		.execute();
		if (ctx.getWsVariables().getWsCompcode() == ctx.getCmqvMqhc().getMqccOk()) {
			ctx.getWsSwitches().setWsRequestMqOpen(true);
			instanceStateMachineController.sendEvent(Events.TO__1100_OPEN_REQUEST_QUEUE_POSTIF);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__1100_OPEN_REQUEST_QUEUE_ELSEBRANCH);
			return;
		}

	}
	/**
	 * State process operation _1200SchedulePsb.
	 * 
	 *  ------------------------------------------------------------- *
	 *  SCHEDULE PSB                                                  *
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1200SchedulePsb(Copaua0cContext ctx, ExecutionController ctrl) {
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
			instanceStateMachineController.sendEvent(Events.TO__1200_SCHEDULE_PSB_POSTIF);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__1200_SCHEDULE_PSB_ELSEBRANCH);
			return;
		}

	}
	/**
	 * State process operation _3100ReadRequestMq.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3100ReadRequestMq(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		ctx.getMqmGetMessageOptions().setMqgmoOptions(ctx.getCmqvMqgmo().getMqgmoNoSyncpoint() + ctx.getCmqvMqgmo().getMqgmoWait() + ctx.getCmqvMqgmo().getMqgmoConvert() + ctx.getCmqvMqgmo().getMqgmoFailIfQuiescing());
		ctx.getMqmGetMessageOptions().getMqgmoWaitintervalReference().setValue(ctx.getWsVariables().getWsWaitIntervalReference());
		ctx.getMqmMdRequest().getMqmdMsgidReference().setValue(ctx.getCmqvMqmd().getMqmiNoneReference());
		ctx.getMqmMdRequest().getMqmdCorrelidReference().setValue(ctx.getCmqvMqmd().getMqciNoneReference());
		ctx.getMqmMdRequest().getMqmdFormatReference().setValue(ctx.getCmqvMqmd().getMqfmtStringReference());
		ctx.getW01Bufflen().setW01Bufflen(ctx.getW01GetBuffer().getW01GetBufferReference().getRecord().getSize());
		MessageQueueBuilder.newInstance(ctx)
		.command("GET")
		.hConn(ctx.getW01HconnRequest().getW01HconnRequestReference())
		.hObj(ctx.getW01HobjRequest().getW01HobjRequestReference())
		.msgDesc(ctx.getMqmMdRequest())
		.getMsgOpts(ctx.getMqmGetMessageOptions())
		.bufferLength(ctx.getW01Bufflen().getW01Bufflen())
		.buffer(ctx.getW01GetBuffer().getW01GetBufferReference())
		.dataLength(ctx.getW01Datalen().getW01DatalenReference())
		.compCode(ctx.getWsVariables().getWsCompcodeReference())
		.reason(ctx.getWsVariables().getWsReasonReference())
		.execute();
		if (ctx.getWsVariables().getWsCompcode() == ctx.getCmqvMqhc().getMqccOk()) {
			ctx.getWsVariables().getWsSaveCorrelidReference().setValue(ctx.getMqmMdRequest().getMqmdCorrelidReference());
			ctx.getWsVariables().getWsReplyQnameReference().setValue(ctx.getMqmMdRequest().getMqmdReplytoqReference());
			instanceStateMachineController.sendEvent(Events.TO__3100_READ_REQUEST_MQ_POSTIF);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__3100_READ_REQUEST_MQ_ELSEBRANCH);
			return;
		}

	}
	/**
	 * State process operation _5000ProcessAuth.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuth(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		ctx.getWsSwitches().setApproveAuth(true);
		instanceStateMachineController.addContinuationEvent(Events.TO__5000_PROCESS_AUTH_POST__1200SCHEDULEPSB_THRU__1200EXIT, "END_OF__1200_SCHEDULE_PSB_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__1200_SCHEDULE_PSB);

	}
	/**
	 * State process operation _5100ReadXrefRecord.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5100ReadXrefRecord(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		ctx.getCardXrefRecord().getXrefCardNumReference().setValue(ctx.getPendingAuthRequest().getPaRqCardNumReference());
		JicsFileBuilder.newInstance(ctx.getWsVariables().getWsCcxrefFileReference(), ctx.getJicsEiblk(), ctx, ctrl.getExecutionContext())
		.read()
		.into(ctx.getCardXrefRecord())
		.length(ctx.getCardXrefRecord().getSize())
		.recordIndentificationField(ctx.getCardXrefRecord().getXrefCardNumReference())
		.keyLength(ctx.getCardXrefRecord().getXrefCardNumReference().getRecord().getSize(),false)
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsRespCd(ctx.getDfheiblk().getEibresp());
		
		/* 
		WARNING: assignment between EIBRESP2 [binary(8, 0)] and WS-REAS-CD [binary(9, 0)] */
		ctx.getWsVariables().setWsReasCd(ctx.getDfheiblk().getEibresp2());
		if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NORMAL.getIntValue()) {
			ctx.getWsSwitches().setCardFoundXref(true);
			instanceStateMachineController.sendEvent(Events.TO__5100_READ_XREF_RECORD_POSTIF);
		} else if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NOTFND.getIntValue()) {
			instanceStateMachineController.sendEvent(Events.TO__5100_READ_XREF_RECORD_CASEBRANCH);
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__5100_READ_XREF_RECORD_CASEBRANCH_1);
			return;
		}

	}
	/**
	 * State process operation _5200ReadAcctRecord.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5200ReadAcctRecord(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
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
			ctx.getWsSwitches().setFoundAcctInMstr(true);
			instanceStateMachineController.sendEvent(Events.TO__5200_READ_ACCT_RECORD_POSTIF);
		} else if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NOTFND.getIntValue()) {
			instanceStateMachineController.sendEvent(Events.TO__5200_READ_ACCT_RECORD_CASEBRANCH);
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__5200_READ_ACCT_RECORD_CASEBRANCH_1);
			return;
		}

	}
	/**
	 * State process operation _5300ReadCustRecord.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5300ReadCustRecord(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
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
			ctx.getWsSwitches().setFoundCustInMstr(true);
			instanceStateMachineController.sendEvent(Events.TO__5300_READ_CUST_RECORD_POSTIF);
		} else if (ctx.getWsVariables().getWsRespCd() == ResponseCode.NOTFND.getIntValue()) {
			instanceStateMachineController.sendEvent(Events.TO__5300_READ_CUST_RECORD_CASEBRANCH);
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__5300_READ_CUST_RECORD_CASEBRANCH_1);
			return;
		}

	}
	/**
	 * State process operation _5500ReadAuthSummry.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5500ReadAuthSummry(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		ctx.getPendingAuthSummary().setPaAcctId(ctx.getCardXrefRecord().getXrefAcctId());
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
			instanceStateMachineController.sendEvent(Events.TO__5500_READ_AUTH_SUMMRY_CASEBRANCH);
			return;
		}
		instanceStateMachineController.sendEvent(Events.TO__5500_READ_AUTH_SUMMRY_POSTIF);

	}
	/**
	 * State process operation _7100SendResponse.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _7100SendResponse(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		ctx.getMqmOdReply().getMqodObjecttypeReference().setValue(ctx.getCmqvMqod().getMqotQReference());
		ctx.getMqmOdReply().getMqodObjectnameReference().setValue(ctx.getWsVariables().getWsReplyQnameReference());
		ctx.getMqmMdReply().getMqmdMsgtypeReference().setValue(ctx.getCmqvMqmd().getMqmtReplyReference());
		ctx.getMqmMdReply().getMqmdCorrelidReference().setValue(ctx.getWsVariables().getWsSaveCorrelidReference());
		ctx.getMqmMdReply().getMqmdMsgidReference().setValue(ctx.getCmqvMqmd().getMqmiNoneReference());
		DataUtils.setToBlank(ctx.getMqmMdReply().getMqmdReplytoqReference());
		DataUtils.setToBlank(ctx.getMqmMdReply().getMqmdReplytoqmgrReference());
		ctx.getMqmMdReply().getMqmdPersistenceReference().setValue(ctx.getCmqvMqmd().getMqperNotPersistentReference());
		ctx.getMqmMdReply().setMqmdExpiry(50);
		ctx.getMqmMdReply().getMqmdFormatReference().setValue(ctx.getCmqvMqmd().getMqfmtStringReference());
		ctx.getMqmPutMessageOptions().setMqpmoOptions(ctx.getCmqvMqpmo().getMqpmoNoSyncpoint() + ctx.getCmqvMqpmo().getMqpmoDefaultContext());
		ctx.getW02Bufflen().setW02Bufflen(ctx.getWsVariables().getWsRespLength());
		MessageQueueBuilder.newInstance(ctx)
		.command("PUT1")
		.hConn(ctx.getW02HconnReply().getW02HconnReplyReference())
		.objDesc(ctx.getMqmOdReply())
		.msgDesc(ctx.getMqmMdReply())
		.putMsgOpts(ctx.getMqmPutMessageOptions())
		.bufferLength(ctx.getW02Bufflen().getW02Bufflen())
		.buffer(ctx.getW02PutBuffer().getW02PutBufferReference())
		.compCode(ctx.getWsVariables().getWsCompcodeReference())
		.reason(ctx.getWsVariables().getWsReasonReference())
		.execute();
		if (ctx.getWsVariables().getWsCompcode() != ctx.getCmqvMqhc().getMqccOk()) {
			instanceStateMachineController.sendEvent(Events.TO__7100_SEND_RESPONSE_THENBRANCH);
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__7100_SEND_RESPONSE_POSTIF);
		}

	}
	/**
	 * State process operation _8000WriteAuthToDb.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8000WriteAuthToDb(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		instanceStateMachineController.addContinuationEvent(Events.TO__8000_WRITE_AUTH_TO_DB_POST__8400UPDATESUMMARY_THRU__8400EXIT, "END_OF__8400_UPDATE_SUMMARY_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__8400_UPDATE_SUMMARY);

	}
	/**
	 * State process operation _8400UpdateSummary.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8400UpdateSummary(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		if (ctx.getWsSwitches().isNfoundPautSmrySeg()) {
			DataUtils.initializer(ctx.getPendingAuthSummary())
			.replacingNumeric(0)
			.initialize();
			ctx.getPendingAuthSummary().setPaAcctId(ctx.getCardXrefRecord().getXrefAcctId());
			ctx.getPendingAuthSummary().setPaCustId(ctx.getCardXrefRecord().getXrefCustId());
		} 
		ctx.getPendingAuthSummary().setPaCreditLimit(ctx.getAccountRecord().getAcctCreditLimit());
		ctx.getPendingAuthSummary().setPaCashLimit(ctx.getAccountRecord().getAcctCashCreditLimit());
		if (ctx.getWsSwitches().isAuthRespApproved()) {
			ctx.getPendingAuthSummary().setPaApprovedAuthCnt(ctx.getPendingAuthSummary().getPaApprovedAuthCnt() + 1);
			ctx.getPendingAuthSummary().setPaApprovedAuthAmt(ctx.getPendingAuthSummary().getPaApprovedAuthAmt().add(ctx.getWsVariables().getWsApprovedAmt()));
			ctx.getPendingAuthSummary().setPaCreditBalance(ctx.getPendingAuthSummary().getPaCreditBalance().add(ctx.getWsVariables().getWsApprovedAmt()));
			ctx.getPendingAuthSummary().setPaCashBalance(BigDecimal.ZERO);
		} else {
			ctx.getPendingAuthSummary().setPaDeclinedAuthCnt(ctx.getPendingAuthSummary().getPaDeclinedAuthCnt() + 1);
			ctx.getPendingAuthSummary().setPaDeclinedAuthAmt(ctx.getPendingAuthSummary().getPaDeclinedAuthAmt().add(ctx.getPendingAuthDetails().getPaTransactionAmt()));
		}
		if (ctx.getWsSwitches().isFoundPautSmrySeg()) {
			ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
				.byValue("1")
				.byValue("REPL")
				.byReference(ctx.getDibMask())
				.byReference(ctx.getPendingAuthSummary())
				.byValue(ctx.getWsImsVariables().getPautPcbNum())
				.byValue(SSABuilder.newInstance().segmentName("PAUTSUM0").build())
				.getArguments(), ctx);
		} else {
			ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
				.byValue("1")
				.byValue("ISRT")
				.byReference(ctx.getDibMask())
				.byReference(ctx.getPendingAuthSummary())
				.byValue(ctx.getWsImsVariables().getPautPcbNum())
				.byValue(SSABuilder.newInstance().segmentName("PAUTSUM0").build())
				.getArguments(), ctx);
		}
		ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
		if (ctx.getWsImsVariables().isStatusOk()) {
			
			/* 
			Do nothing */
			instanceStateMachineController.sendEvent(Events.TO__8400_UPDATE_SUMMARY_POSTIF);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__8400_UPDATE_SUMMARY_ELSEBRANCH);
			return;
		}

	}
	/**
	 * State process operation _8500InsertAuth.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8500InsertAuth(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		JicsTimeBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.askTime()
		.absoluteTime(ctx.getWsVariables().getWsAbsTimeReference())
		.execute();
		JicsTimeBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.formatTime()
		.milliseconds(ctx.getWsVariables().getWsCurTimeMsReference())
		.time(ctx.getWsVariables().getWsCurTimeX6Reference())
		.absoluteTime(ctx.getWsVariables().getWsAbsTimeReference())
		.formattedDate(ctx.getWsVariables().getWsCurDateX6Reference(),"YYDDD")
		.execute()
		.handleException();
		ctx.getWsVariables().setWsYyddd(NumberUtils.convert(ctx.getWsVariables().getWsCurDateX6Reference().getBytes(0, 5)).intValue());
		ctx.getWsVariables().setWsCurTimeN6(NumberUtils.convert(ctx.getWsVariables().getWsCurTimeX6()).intValue());
		ctx.getWsVariables().setWsTimeWithMs(ctx.getWsVariables().getWsCurTimeN6() * 1000 + ctx.getWsVariables().getWsCurTimeMs());
		ctx.getPendingAuthDetails().setPaAuthDate9c(99999 - ctx.getWsVariables().getWsYyddd());
		ctx.getPendingAuthDetails().setPaAuthTime9c(999999999 - ctx.getWsVariables().getWsTimeWithMs());
		ctx.getPendingAuthDetails().getPaAuthOrigDateReference().setValue(ctx.getPendingAuthRequest().getPaRqAuthDateReference());
		ctx.getPendingAuthDetails().getPaAuthOrigTimeReference().setValue(ctx.getPendingAuthRequest().getPaRqAuthTimeReference());
		ctx.getPendingAuthDetails().getPaCardNumReference().setValue(ctx.getPendingAuthRequest().getPaRqCardNumReference());
		ctx.getPendingAuthDetails().getPaAuthTypeReference().setValue(ctx.getPendingAuthRequest().getPaRqAuthTypeReference());
		ctx.getPendingAuthDetails().getPaCardExpiryDateReference().setValue(ctx.getPendingAuthRequest().getPaRqCardExpiryDateReference());
		ctx.getPendingAuthDetails().getPaMessageTypeReference().setValue(ctx.getPendingAuthRequest().getPaRqMessageTypeReference());
		ctx.getPendingAuthDetails().getPaMessageSourceReference().setValue(ctx.getPendingAuthRequest().getPaRqMessageSourceReference());
		ctx.getPendingAuthDetails().setPaProcessingCode(ctx.getPendingAuthRequest().getPaRqProcessingCode());
		ctx.getPendingAuthDetails().setPaTransactionAmt(NumberUtils.convert(ctx.getPendingAuthRequest().getPaRqTransactionAmtReference(), ctx.getConfiguration()));
		ctx.getPendingAuthDetails().getPaMerchantCatagoryCodeReference().setValue(ctx.getPendingAuthRequest().getPaRqMerchantCatagoryCodeReference());
		ctx.getPendingAuthDetails().getPaAcqrCountryCodeReference().setValue(ctx.getPendingAuthRequest().getPaRqAcqrCountryCodeReference());
		ctx.getPendingAuthDetails().setPaPosEntryMode(ctx.getPendingAuthRequest().getPaRqPosEntryMode());
		ctx.getPendingAuthDetails().getPaMerchantIdReference().setValue(ctx.getPendingAuthRequest().getPaRqMerchantIdReference());
		ctx.getPendingAuthDetails().getPaMerchantNameReference().setValue(ctx.getPendingAuthRequest().getPaRqMerchantNameReference());
		ctx.getPendingAuthDetails().getPaMerchantCityReference().setValue(ctx.getPendingAuthRequest().getPaRqMerchantCityReference());
		ctx.getPendingAuthDetails().getPaMerchantStateReference().setValue(ctx.getPendingAuthRequest().getPaRqMerchantStateReference());
		ctx.getPendingAuthDetails().getPaMerchantZipReference().setValue(ctx.getPendingAuthRequest().getPaRqMerchantZipReference());
		ctx.getPendingAuthDetails().getPaTransactionIdReference().setValue(ctx.getPendingAuthRequest().getPaRqTransactionIdReference());
		ctx.getPendingAuthDetails().getPaAuthIdCodeReference().setValue(ctx.getPendingAuthResponse().getPaRlAuthIdCodeReference());
		ctx.getPendingAuthDetails().getPaAuthRespCodeReference().setValue(ctx.getPendingAuthResponse().getPaRlAuthRespCodeReference());
		ctx.getPendingAuthDetails().getPaAuthRespReasonReference().setValue(ctx.getPendingAuthResponse().getPaRlAuthRespReasonReference());
		ctx.getPendingAuthDetails().setPaApprovedAmt(NumberUtils.convert(ctx.getPendingAuthResponse().getPaRlApprovedAmtReference(), ctx.getConfiguration()));
		if (ctx.getWsSwitches().isAuthRespApproved()) {
			ctx.getPendingAuthDetails().setPaMatchPending(true);
		} else {
			ctx.getPendingAuthDetails().setPaMatchAuthDeclined(true);
		}
		DataUtils.setToBlank(ctx.getPendingAuthDetails().getPaAuthFraudReference());
		DataUtils.setToBlank(ctx.getPendingAuthDetails().getPaFraudRptDateReference());
		ctx.getPendingAuthSummary().setPaAcctId(ctx.getCardXrefRecord().getXrefAcctId());
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("ISRT")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthDetails())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTSUM0").addWhereClause("ACCNTID", "=", ctx.getPendingAuthSummary().getPaAcctIdReference()).build())
			.byValue(SSABuilder.newInstance().segmentName("PAUTDTL1").segmentLength(ctx.getPendingAuthDetails().getSize()).build())
			.getArguments(), ctx);
		ctx.getWsImsVariables().getImsReturnCodeReference().setValue(ctx.getDibMask().getDibstatReference());
		if (ctx.getWsImsVariables().isStatusOk()) {
			
			/* 
			Do nothing */
			instanceStateMachineController.sendEvent(Events.TO__8500_INSERT_AUTH_POSTIF);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__8500_INSERT_AUTH_ELSEBRANCH);
			return;
		}

	}
	/**
	 * State process operation _9000Terminate.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9000Terminate(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------- * */
		if (ctx.getWsImsVariables().isImsPsbSchd()) {
			ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
				.byValue("1")
				.byValue("TERM")
				.byReference(ctx.getDibMask())
				.getArguments(), ctx);
		} 
		instanceStateMachineController.addContinuationEvent(Events.TO__9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT, "END_OF__9100_CLOSE_REQUEST_QUEUE_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__9100_CLOSE_REQUEST_QUEUE);

	}
	/**
	 * State process operation _9000Exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9000Exit(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__9000_EXIT");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _9100CloseRequestQueue.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100CloseRequestQueue(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------ * */
		if (ctx.getWsSwitches().isWsRequestMqOpen()) {
			instanceStateMachineController.sendEvent(Events.TO__9100_CLOSE_REQUEST_QUEUE_THENBRANCH);
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__9100_CLOSE_REQUEST_QUEUE_POSTIF);
		}

	}
	/**
	 * State process operation _9500LogError.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9500LogError(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		
		/* 
		------------------------------------------------------------ * */
		JicsTimeBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.askTime()
		.absoluteTime(ctx.getWsVariables().getWsAbsTimeReference())
		.execute();
		JicsTimeBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.formatTime()
		.time(ctx.getWsVariables().getWsCurTimeX6Reference())
		.absoluteTime(ctx.getWsVariables().getWsAbsTimeReference())
		.formattedDate(ctx.getWsVariables().getWsCurDateX6Reference(),"YYMMDD")
		.execute()
		.handleException();
		ctx.getErrorLogRecord().setErrApplication(ctx.getWsVariables().getWsCicsTranid());
		ctx.getErrorLogRecord().getErrProgramReference().setValue(ctx.getWsVariables().getWsPgmAuthReference());
		ctx.getErrorLogRecord().getErrDateReference().setValue(ctx.getWsVariables().getWsCurDateX6Reference());
		ctx.getErrorLogRecord().getErrTimeReference().setValue(ctx.getWsVariables().getWsCurTimeX6Reference());
		JicsTDQueueBuilder.newInstance("CSSL", ctx.getJicsEiblk(), ctx, ctrl.getExecutionContext())
		.writeQ()
		.from(ctx.getErrorLogRecord())
		.length(ctx.getErrorLogRecord().getSize())
		.execute();
		if (ctx.getErrorLogRecord().isErrCritical()) {
			instanceStateMachineController.sendEvent(Events.TO__9990_END_ROUTINE);
			return;
		} else {
			res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__9500_LOG_ERROR");
			if (res) {
				return;
			} 
		}

	}
	/**
	 * State process operation _9990EndRoutine.
	 * 
	 *  ------------------------------------------------------------- *
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9990EndRoutine(Copaua0cContext ctx, ExecutionController ctrl) {
		
		/* 
		------------------------------------------------------------ * */
		instanceStateMachineController.addContinuationEvent(Events.TO__9990_END_ROUTINE_POST__9000TERMINATE, "END_OF__9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT");
		instanceStateMachineController.sendEvent(Events.TO__9000_TERMINATE);

	}
	/**
	 * State process operation _1100OpenRequestQueuePostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1100OpenRequestQueuePostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__1100_OPEN_REQUEST_QUEUE_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _1100OpenRequestQueueElsebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1100OpenRequestQueueElsebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("M001");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrMq(true);
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsCompcode());
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsReason());
		ctx.getErrorLogRecord().setErrCode2(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getErrorLogRecord().setErrMessage("REQ MQ OPEN ERROR");
		instanceStateMachineController.addContinuationEvent(Events.TO__1100_OPEN_REQUEST_QUEUE_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _1200SchedulePsbPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1200SchedulePsbPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__1200_SCHEDULE_PSB_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _1200SchedulePsbElsebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1200SchedulePsbElsebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("I001");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrIms(true);
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsImsVariables().getImsReturnCode());
		ctx.getErrorLogRecord().setErrMessage("IMS SCHD FAILED");
		instanceStateMachineController.addContinuationEvent(Events.TO__1200_SCHEDULE_PSB_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _2000MainProcessPostloop.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000MainProcessPostloop(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__2000_MAIN_PROCESS_POSTLOOP");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _2000MainProcessLoop.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000MainProcessLoop(Copaua0cContext ctx, ExecutionController ctrl) {
		if (ctx.getWsSwitches().isNoMoreMsgAvailable() || ctx.getWsSwitches().isWsLoopEnd()) {
			instanceStateMachineController.sendEvent(Events.TO__2000_MAIN_PROCESS_POSTLOOP);
			return;
		} else {
			instanceCopaua0cProcess._2100ExtractRequestMsg(ctx, ctrl);
			instanceStateMachineController.addContinuationEvent(Events.TO__2000_MAIN_PROCESS_POST__5000PROCESSAUTH_THRU__5000EXIT, "END_OF__5000_PROCESS_AUTH_POSTIF_1");
			instanceStateMachineController.sendEvent(Events.TO__5000_PROCESS_AUTH);
		}

	}
	/**
	 * State process operation _2000MainProcessElsebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000MainProcessElsebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO__2000_MAIN_PROCESS_LOOP, "END_OF__3100_READ_REQUEST_MQ_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__3100_READ_REQUEST_MQ);

	}
	/**
	 * State process operation _3100ReadRequestMqPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3100ReadRequestMqPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__3100_READ_REQUEST_MQ_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _3100ReadRequestMqElsebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3100ReadRequestMqElsebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		if (ctx.getWsVariables().getWsReason() == ctx.getCmqvMqhc().getMqrcNoMsgAvailable()) {
			ctx.getWsSwitches().setNoMoreMsgAvailable(true);
			instanceStateMachineController.sendEvent(Events.TO__3100_READ_REQUEST_MQ_POSTIF);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__3100_READ_REQUEST_MQ_ELSEBRANCH_1);
			return;
		}

	}
	/**
	 * State process operation _5000ProcessAuthPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthPostif(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceCopaua0cProcess._6000MakeDecision(ctx, ctrl);
		instanceStateMachineController.addContinuationEvent(Events.TO__5000_PROCESS_AUTH_POST__7100SENDRESPONSE_THRU__7100EXIT, "END_OF__7100_SEND_RESPONSE_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__7100_SEND_RESPONSE);

	}
	/**
	 * State process operation _5000ProcessAuthThenbranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthThenbranch(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO__5000_PROCESS_AUTH_POST__5200READACCTRECORD_THRU__5200EXIT, "END_OF__5200_READ_ACCT_RECORD_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__5200_READ_ACCT_RECORD);

	}
	/**
	 * State process operation _5000ProcessAuthPostif1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthPostif1(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__5000_PROCESS_AUTH_POSTIF_1");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _5000ProcessAuthThenbranch1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthThenbranch1(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO__5000_PROCESS_AUTH_POSTIF_1, "END_OF__8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT");
		instanceStateMachineController.sendEvent(Events.TO__8000_WRITE_AUTH_TO_DB);

	}
	/**
	 * State process operation _5100ReadXrefRecordPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5100ReadXrefRecordPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__5100_READ_XREF_RECORD_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _5100ReadXrefRecordCasebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5100ReadXrefRecordCasebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getWsSwitches().setCardNfoundXref(true);
		ctx.getWsSwitches().setNfoundAcctInMstr(true);
		ctx.getErrorLogRecord().setErrLocation("A001");
		ctx.getErrorLogRecord().setErrWarning(true);
		ctx.getErrorLogRecord().setErrApp(true);
		ctx.getErrorLogRecord().setErrMessage("CARD NOT FOUND IN XREF");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getCardXrefRecord().getXrefCardNum());
		instanceStateMachineController.addContinuationEvent(Events.TO__5100_READ_XREF_RECORD_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _5100ReadXrefRecordCasebranch1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5100ReadXrefRecordCasebranch1(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("C001");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrCics(true);
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsRespCd());
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsReasCd());
		ctx.getErrorLogRecord().setErrCode2(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getErrorLogRecord().setErrMessage("FAILED TO READ XREF FILE");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getCardXrefRecord().getXrefCardNum());
		instanceStateMachineController.addContinuationEvent(Events.TO__5100_READ_XREF_RECORD_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _5200ReadAcctRecordPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5200ReadAcctRecordPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__5200_READ_ACCT_RECORD_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _5200ReadAcctRecordCasebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5200ReadAcctRecordCasebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getWsSwitches().setNfoundAcctInMstr(true);
		ctx.getErrorLogRecord().setErrLocation("A002");
		ctx.getErrorLogRecord().setErrWarning(true);
		ctx.getErrorLogRecord().setErrApp(true);
		ctx.getErrorLogRecord().setErrMessage("ACCT NOT FOUND IN XREF");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getWsVariables().getWsCardRidAcctIdX());
		instanceStateMachineController.addContinuationEvent(Events.TO__5200_READ_ACCT_RECORD_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _5200ReadAcctRecordCasebranch1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5200ReadAcctRecordCasebranch1(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("C002");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrCics(true);
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsRespCd());
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsReasCd());
		ctx.getErrorLogRecord().setErrCode2(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getErrorLogRecord().setErrMessage("FAILED TO READ ACCT FILE");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getWsVariables().getWsCardRidAcctIdX());
		instanceStateMachineController.addContinuationEvent(Events.TO__5200_READ_ACCT_RECORD_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _5300ReadCustRecordPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5300ReadCustRecordPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__5300_READ_CUST_RECORD_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _5300ReadCustRecordCasebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5300ReadCustRecordCasebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getWsSwitches().setNfoundCustInMstr(true);
		ctx.getErrorLogRecord().setErrLocation("A003");
		ctx.getErrorLogRecord().setErrWarning(true);
		ctx.getErrorLogRecord().setErrApp(true);
		ctx.getErrorLogRecord().setErrMessage("CUST NOT FOUND IN XREF");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getWsVariables().getWsCardRidCustIdReference().getValue(String.class));
		instanceStateMachineController.addContinuationEvent(Events.TO__5300_READ_CUST_RECORD_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _5300ReadCustRecordCasebranch1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5300ReadCustRecordCasebranch1(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("C003");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrCics(true);
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsRespCd());
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsReasCd());
		ctx.getErrorLogRecord().setErrCode2(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getErrorLogRecord().setErrMessage("FAILED TO READ CUST FILE");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getWsVariables().getWsCardRidCustIdReference().getValue(String.class));
		instanceStateMachineController.addContinuationEvent(Events.TO__5300_READ_CUST_RECORD_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _5500ReadAuthSummryPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5500ReadAuthSummryPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		instanceCopaua0cProcess._5500ReadAuthSummryPostif(ctx, ctrl);
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__5500_READ_AUTH_SUMMRY_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _5500ReadAuthSummryCasebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5500ReadAuthSummryCasebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("I002");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrIms(true);
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsImsVariables().getImsReturnCode());
		ctx.getErrorLogRecord().setErrMessage("IMS GET SUMMARY FAILED");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getPendingAuthDetails().getPaCardNum());
		instanceStateMachineController.addContinuationEvent(Events.TO__5500_READ_AUTH_SUMMRY_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _7100SendResponsePostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _7100SendResponsePostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__7100_SEND_RESPONSE_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _7100SendResponseThenbranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _7100SendResponseThenbranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("M004");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrMq(true);
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsCompcode());
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsReason());
		ctx.getErrorLogRecord().setErrCode2(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getErrorLogRecord().setErrMessage("FAILED TO PUT ON REPLY MQ");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getPendingAuthDetails().getPaCardNum());
		instanceStateMachineController.addContinuationEvent(Events.TO__7100_SEND_RESPONSE_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _8400UpdateSummaryPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8400UpdateSummaryPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__8400_UPDATE_SUMMARY_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _8400UpdateSummaryElsebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8400UpdateSummaryElsebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("I003");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrIms(true);
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsImsVariables().getImsReturnCode());
		ctx.getErrorLogRecord().setErrMessage("IMS UPDATE SUMRY FAILED");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getPendingAuthDetails().getPaCardNum());
		instanceStateMachineController.addContinuationEvent(Events.TO__8400_UPDATE_SUMMARY_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _8500InsertAuthPostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8500InsertAuthPostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__8500_INSERT_AUTH_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _8500InsertAuthElsebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8500InsertAuthElsebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("I004");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrIms(true);
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsImsVariables().getImsReturnCode());
		ctx.getErrorLogRecord().setErrMessage("IMS INSERT DETL FAILED");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getPendingAuthDetails().getPaCardNum());
		instanceStateMachineController.addContinuationEvent(Events.TO__8500_INSERT_AUTH_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _9100CloseRequestQueuePostif.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100CloseRequestQueuePostif(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__9100_CLOSE_REQUEST_QUEUE_POSTIF");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _9100CloseRequestQueueThenbranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100CloseRequestQueueThenbranch(Copaua0cContext ctx, ExecutionController ctrl) {
		MessageQueueBuilder.newInstance(ctx)
		.command("CLOSE")
		.hConn(ctx.getW01HconnRequest().getW01HconnRequestReference())
		.hObj(ctx.getW01HobjRequest().getW01HobjRequestReference())
		.options(ctx.getCmqvMqho().getMqcoNoneReference())
		.compCode(ctx.getWsVariables().getWsCompcodeReference())
		.reason(ctx.getWsVariables().getWsReasonReference())
		.execute();
		if (ctx.getWsVariables().getWsCompcode() == ctx.getCmqvMqhc().getMqccOk()) {
			ctx.getWsSwitches().setWsRequestMqClse(true);
			instanceStateMachineController.sendEvent(Events.TO__9100_CLOSE_REQUEST_QUEUE_POSTIF);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__9100_CLOSE_REQUEST_QUEUE_ELSEBRANCH);
			return;
		}

	}
	/**
	 * State process operation _3100ReadRequestMqElsebranch1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _3100ReadRequestMqElsebranch1(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("M003");
		ctx.getErrorLogRecord().setErrCritical(true);
		ctx.getErrorLogRecord().setErrCics(true);
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsCompcode());
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsReason());
		ctx.getErrorLogRecord().setErrCode2(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getErrorLogRecord().setErrMessage("FAILED TO READ REQUEST MQ");
		ctx.getErrorLogRecord().setErrEventKey(ctx.getPendingAuthDetails().getPaCardNum());
		instanceStateMachineController.addContinuationEvent(Events.TO__3100_READ_REQUEST_MQ_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation _9100CloseRequestQueueElsebranch.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9100CloseRequestQueueElsebranch(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getErrorLogRecord().setErrLocation("M005");
		ctx.getErrorLogRecord().setErrWarning(true);
		ctx.getErrorLogRecord().setErrMq(true);
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsCompcode());
		ctx.getErrorLogRecord().setErrCode1(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getWsVariables().setWsCodeDisplay(ctx.getWsVariables().getWsReason());
		ctx.getErrorLogRecord().setErrCode2(ctx.getWsVariables().getWsCodeDisplayReference().getValue(String.class));
		ctx.getErrorLogRecord().setErrMessage("FAILED TO CLOSE REQUEST MQ");
		instanceStateMachineController.addContinuationEvent(Events.TO__9100_CLOSE_REQUEST_QUEUE_POSTIF, "END_OF__9500_LOG_ERROR");
		instanceStateMachineController.sendEvent(Events.TO__9500_LOG_ERROR);

	}
	/**
	 * State process operation mainParaPost1000initializeThru1000exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainParaPost1000initializeThru1000exit(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO_MAIN_PARA_POST__2000MAINPROCESS_THRU__2000EXIT, "END_OF__2000_MAIN_PROCESS_POSTLOOP");
		instanceCopaua0cProcess._2000MainProcess(ctx, ctrl);
		instanceStateMachineController.sendEvent(Events.TO__2000_MAIN_PROCESS_LOOP);

	}
	/**
	 * State process operation mainParaPost2000mainprocessThru2000exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainParaPost2000mainprocessThru2000exit(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO_MAIN_PARA_POST__9000TERMINATE_THRU__9000EXIT, "END_OF__9000_EXIT");
		instanceStateMachineController.sendEvent(Events.TO__9000_TERMINATE);

	}
	/**
	 * State process operation mainParaPost9000terminateThru9000exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void mainParaPost9000terminateThru9000exit(Copaua0cContext ctx, ExecutionController ctrl) {
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.execute()
		.handleException();

	}
	/**
	 * State process operation _1000InitializePost1100openrequestqueueThru1100exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000InitializePost1100openrequestqueueThru1100exit(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO__1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT, "END_OF__3100_READ_REQUEST_MQ_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__3100_READ_REQUEST_MQ);

	}
	/**
	 * State process operation _1000InitializePost3100readrequestmqThru3100exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _1000InitializePost3100readrequestmqThru3100exit(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _2000MainProcessPost5000processauthThru5000exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _2000MainProcessPost5000processauthThru5000exit(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getWsVariables().setWsMsgProcessed(ctx.getWsVariables().getWsMsgProcessed() + 1);
		JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.commit()
		.execute()
		.handleException();
		ctx.getWsImsVariables().setImsPsbNotSchd(true);
		if (ctx.getWsVariables().getWsMsgProcessed() > ctx.getWsVariables().getWsReqstsProcessLimit()) {
			ctx.getWsSwitches().setWsLoopEnd(true);
			instanceStateMachineController.sendEvent(Events.TO__2000_MAIN_PROCESS_LOOP);
		} else {
			instanceStateMachineController.sendEvent(Events.TO__2000_MAIN_PROCESS_ELSEBRANCH);
			return;
		}

	}
	/**
	 * State process operation _5000ProcessAuthPost1200schedulepsbThru1200exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthPost1200schedulepsbThru1200exit(Copaua0cContext ctx, ExecutionController ctrl) {
		ctx.getWsSwitches().setCardFoundXref(true);
		ctx.getWsSwitches().setFoundAcctInMstr(true);
		instanceStateMachineController.addContinuationEvent(Events.TO__5000_PROCESS_AUTH_POST__5100READXREFRECORD_THRU__5100EXIT, "END_OF__5100_READ_XREF_RECORD_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__5100_READ_XREF_RECORD);

	}
	/**
	 * State process operation _5000ProcessAuthPost5100readxrefrecordThru5100exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthPost5100readxrefrecordThru5100exit(Copaua0cContext ctx, ExecutionController ctrl) {
		if (ctx.getWsSwitches().isCardFoundXref()) {
			instanceStateMachineController.sendEvent(Events.TO__5000_PROCESS_AUTH_THENBRANCH);
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__5000_PROCESS_AUTH_POSTIF);
		}

	}
	/**
	 * State process operation _5000ProcessAuthPost5200readacctrecordThru5200exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthPost5200readacctrecordThru5200exit(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO__5000_PROCESS_AUTH_POST__5300READCUSTRECORD_THRU__5300EXIT, "END_OF__5300_READ_CUST_RECORD_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__5300_READ_CUST_RECORD);

	}
	/**
	 * State process operation _5000ProcessAuthPost5300readcustrecordThru5300exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthPost5300readcustrecordThru5300exit(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO__5000_PROCESS_AUTH_POSTIF, "END_OF__5500_READ_AUTH_SUMMRY_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__5500_READ_AUTH_SUMMRY);

	}
	/**
	 * State process operation _5000ProcessAuthPost7100sendresponseThru7100exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _5000ProcessAuthPost7100sendresponseThru7100exit(Copaua0cContext ctx, ExecutionController ctrl) {
		if (ctx.getWsSwitches().isCardFoundXref()) {
			instanceStateMachineController.sendEvent(Events.TO__5000_PROCESS_AUTH_THENBRANCH_1);
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__5000_PROCESS_AUTH_POSTIF_1);
		}

	}
	/**
	 * State process operation _8000WriteAuthToDbPost8400updatesummaryThru8400exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8000WriteAuthToDbPost8400updatesummaryThru8400exit(Copaua0cContext ctx, ExecutionController ctrl) {
		instanceStateMachineController.addContinuationEvent(Events.TO__8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT, "END_OF__8500_INSERT_AUTH_POSTIF");
		instanceStateMachineController.sendEvent(Events.TO__8500_INSERT_AUTH);

	}
	/**
	 * State process operation _8000WriteAuthToDbPost8500insertauthThru8500exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _8000WriteAuthToDbPost8500insertauthThru8500exit(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT");
		if (res) {
			return;
		} 

	}
	/**
	 * State process operation _9000TerminatePost9100closerequestqueueThru9100exit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9000TerminatePost9100closerequestqueueThru9100exit(Copaua0cContext ctx, ExecutionController ctrl) {
				boolean res = false; 
		res = instanceStateMachineController.sendContinuationEventIfActive("END_OF__9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT");
		if (res) {
			return;
		} else {
			instanceStateMachineController.sendEvent(Events.TO__9000_EXIT);
		}

	}
	/**
	 * State process operation _9990EndRoutinePost9000terminate.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void _9990EndRoutinePost9000terminate(Copaua0cContext ctx, ExecutionController ctrl) {
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.execute()
		.handleException();

	}
}
