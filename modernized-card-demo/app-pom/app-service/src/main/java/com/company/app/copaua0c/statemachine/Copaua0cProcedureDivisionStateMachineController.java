package com.company.app.copaua0c.statemachine;

import com.company.app.copaua0c.business.context.Copaua0cContext;
import com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineController.Events;
import com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineController.States;
import com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineService;
import com.github.oxo42.stateless4j.StateMachineConfig;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.context.RuntimeContext;
import com.netfective.bluage.gapwalk.rt.statemachine.MultipleActiveContinuationController;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

/**
 * Controller managing the state machine "Copaua0cProcedureDivisionStateMachine" execution.
 */
@Component("com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineController")
@Import({
com.company.app.copaua0c.statemachine.Copaua0cProcedureDivisionStateMachineService.class
})
@Lazy
public class Copaua0cProcedureDivisionStateMachineController extends MultipleActiveContinuationController<States, Events> {
	
	/**
	 * State machine states.
	 */
	public enum States {
		MAIN_PARA, _1000_INITIALIZE, _1100_OPEN_REQUEST_QUEUE, _1200_SCHEDULE_PSB, _3100_READ_REQUEST_MQ, _5000_PROCESS_AUTH, _5100_READ_XREF_RECORD, _5200_READ_ACCT_RECORD, _5300_READ_CUST_RECORD, _5500_READ_AUTH_SUMMRY, _7100_SEND_RESPONSE, _8000_WRITE_AUTH_TO_DB, _8400_UPDATE_SUMMARY, _8500_INSERT_AUTH, _9000_TERMINATE, _9000_EXIT, _9100_CLOSE_REQUEST_QUEUE, _9500_LOG_ERROR, _9990_END_ROUTINE, _1100_OPEN_REQUEST_QUEUE_POSTIF, _1100_OPEN_REQUEST_QUEUE_ELSEBRANCH, _1200_SCHEDULE_PSB_POSTIF, _1200_SCHEDULE_PSB_ELSEBRANCH, _2000_MAIN_PROCESS_POSTLOOP, _2000_MAIN_PROCESS_LOOP, _2000_MAIN_PROCESS_ELSEBRANCH, _3100_READ_REQUEST_MQ_POSTIF, _3100_READ_REQUEST_MQ_ELSEBRANCH, _5000_PROCESS_AUTH_POSTIF, _5000_PROCESS_AUTH_THENBRANCH, _5000_PROCESS_AUTH_POSTIF_1, _5000_PROCESS_AUTH_THENBRANCH_1, _5100_READ_XREF_RECORD_POSTIF, _5100_READ_XREF_RECORD_CASEBRANCH, _5100_READ_XREF_RECORD_CASEBRANCH_1, _5200_READ_ACCT_RECORD_POSTIF, _5200_READ_ACCT_RECORD_CASEBRANCH, _5200_READ_ACCT_RECORD_CASEBRANCH_1, _5300_READ_CUST_RECORD_POSTIF, _5300_READ_CUST_RECORD_CASEBRANCH, _5300_READ_CUST_RECORD_CASEBRANCH_1, _5500_READ_AUTH_SUMMRY_POSTIF, _5500_READ_AUTH_SUMMRY_CASEBRANCH, _7100_SEND_RESPONSE_POSTIF, _7100_SEND_RESPONSE_THENBRANCH, _8400_UPDATE_SUMMARY_POSTIF, _8400_UPDATE_SUMMARY_ELSEBRANCH, _8500_INSERT_AUTH_POSTIF, _8500_INSERT_AUTH_ELSEBRANCH, _9100_CLOSE_REQUEST_QUEUE_POSTIF, _9100_CLOSE_REQUEST_QUEUE_THENBRANCH, _3100_READ_REQUEST_MQ_ELSEBRANCH_1, _9100_CLOSE_REQUEST_QUEUE_ELSEBRANCH, MAIN_PARA_POST__1000INITIALIZE_THRU__1000EXIT, MAIN_PARA_POST__2000MAINPROCESS_THRU__2000EXIT, MAIN_PARA_POST__9000TERMINATE_THRU__9000EXIT, _1000_INITIALIZE_POST__1100OPENREQUESTQUEUE_THRU__1100EXIT, _1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT, _2000_MAIN_PROCESS_POST__5000PROCESSAUTH_THRU__5000EXIT, _5000_PROCESS_AUTH_POST__1200SCHEDULEPSB_THRU__1200EXIT, _5000_PROCESS_AUTH_POST__5100READXREFRECORD_THRU__5100EXIT, _5000_PROCESS_AUTH_POST__5200READACCTRECORD_THRU__5200EXIT, _5000_PROCESS_AUTH_POST__5300READCUSTRECORD_THRU__5300EXIT, _5000_PROCESS_AUTH_POST__7100SENDRESPONSE_THRU__7100EXIT, _8000_WRITE_AUTH_TO_DB_POST__8400UPDATESUMMARY_THRU__8400EXIT, _8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT, _9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT, _9990_END_ROUTINE_POST__9000TERMINATE, FINAL
	}

	/**
	 * State machine events.
	 */
	public enum Events {
		TO_MAIN_PARA, TO__1000_INITIALIZE, TO__1100_OPEN_REQUEST_QUEUE, TO__1200_SCHEDULE_PSB, TO__3100_READ_REQUEST_MQ, TO__5000_PROCESS_AUTH, TO__5100_READ_XREF_RECORD, TO__5200_READ_ACCT_RECORD, TO__5300_READ_CUST_RECORD, TO__5500_READ_AUTH_SUMMRY, TO__7100_SEND_RESPONSE, TO__8000_WRITE_AUTH_TO_DB, TO__8400_UPDATE_SUMMARY, TO__8500_INSERT_AUTH, TO__9000_TERMINATE, TO__9000_EXIT, TO__9100_CLOSE_REQUEST_QUEUE, TO__9500_LOG_ERROR, TO__9990_END_ROUTINE, TO__1100_OPEN_REQUEST_QUEUE_POSTIF, TO__1100_OPEN_REQUEST_QUEUE_ELSEBRANCH, TO__1200_SCHEDULE_PSB_POSTIF, TO__1200_SCHEDULE_PSB_ELSEBRANCH, TO__2000_MAIN_PROCESS_POSTLOOP, TO__2000_MAIN_PROCESS_LOOP, TO__2000_MAIN_PROCESS_ELSEBRANCH, TO__3100_READ_REQUEST_MQ_POSTIF, TO__3100_READ_REQUEST_MQ_ELSEBRANCH, TO__5000_PROCESS_AUTH_POSTIF, TO__5000_PROCESS_AUTH_THENBRANCH, TO__5000_PROCESS_AUTH_POSTIF_1, TO__5000_PROCESS_AUTH_THENBRANCH_1, TO__5100_READ_XREF_RECORD_POSTIF, TO__5100_READ_XREF_RECORD_CASEBRANCH, TO__5100_READ_XREF_RECORD_CASEBRANCH_1, TO__5200_READ_ACCT_RECORD_POSTIF, TO__5200_READ_ACCT_RECORD_CASEBRANCH, TO__5200_READ_ACCT_RECORD_CASEBRANCH_1, TO__5300_READ_CUST_RECORD_POSTIF, TO__5300_READ_CUST_RECORD_CASEBRANCH, TO__5300_READ_CUST_RECORD_CASEBRANCH_1, TO__5500_READ_AUTH_SUMMRY_POSTIF, TO__5500_READ_AUTH_SUMMRY_CASEBRANCH, TO__7100_SEND_RESPONSE_POSTIF, TO__7100_SEND_RESPONSE_THENBRANCH, TO__8400_UPDATE_SUMMARY_POSTIF, TO__8400_UPDATE_SUMMARY_ELSEBRANCH, TO__8500_INSERT_AUTH_POSTIF, TO__8500_INSERT_AUTH_ELSEBRANCH, TO__9100_CLOSE_REQUEST_QUEUE_POSTIF, TO__9100_CLOSE_REQUEST_QUEUE_THENBRANCH, TO__3100_READ_REQUEST_MQ_ELSEBRANCH_1, TO__9100_CLOSE_REQUEST_QUEUE_ELSEBRANCH, TO_MAIN_PARA_POST__1000INITIALIZE_THRU__1000EXIT, TO_MAIN_PARA_POST__2000MAINPROCESS_THRU__2000EXIT, TO_MAIN_PARA_POST__9000TERMINATE_THRU__9000EXIT, TO__1000_INITIALIZE_POST__1100OPENREQUESTQUEUE_THRU__1100EXIT, TO__1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT, TO__2000_MAIN_PROCESS_POST__5000PROCESSAUTH_THRU__5000EXIT, TO__5000_PROCESS_AUTH_POST__1200SCHEDULEPSB_THRU__1200EXIT, TO__5000_PROCESS_AUTH_POST__5100READXREFRECORD_THRU__5100EXIT, TO__5000_PROCESS_AUTH_POST__5200READACCTRECORD_THRU__5200EXIT, TO__5000_PROCESS_AUTH_POST__5300READCUSTRECORD_THRU__5300EXIT, TO__5000_PROCESS_AUTH_POST__7100SENDRESPONSE_THRU__7100EXIT, TO__8000_WRITE_AUTH_TO_DB_POST__8400UPDATESUMMARY_THRU__8400EXIT, TO__8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT, TO__9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT, TO__9990_END_ROUTINE_POST__9000TERMINATE, TO_FINAL
	}

	/**
	 * State machine state process service provider.
	 */
	@Autowired
	@Lazy
	private Copaua0cProcedureDivisionStateMachineService stateProcess;
	
	/**
	 * State machine controller initialization.
	 */
	@PostConstruct
	private void init(){
		initStateMachineController();
	}
	
	@Override
	protected StateMachineConfig<States, Events> configureStateMachine() throws Exception {
		throw new UnsupportedOperationException("Please use the two arguments configureStateMachine method instead: configureStateMachine(RuntimeContext ctx, ExecutionController ctrl)");
	}
	
	@Override
	protected StateMachineConfig<States, Events> configureStateMachine(RuntimeContext ctx, ExecutionController ctrl) throws Exception {
		
		StateMachineConfig<States, Events> configurer = new StateMachineConfig<>();
		configureInitialEnd(States.MAIN_PARA,States.FINAL);
		Copaua0cContext lctx = (Copaua0cContext) ctx;
		configurer.configure(States.MAIN_PARA).onEntry(buildRunAction(() -> {stateProcess.mainPara(lctx, ctrl);}))
		.permit(Events.TO__1000_INITIALIZE, States._1000_INITIALIZE)
		;	
		configurer.configure(States._1000_INITIALIZE).onEntry(buildRunAction(() -> {stateProcess._1000Initialize(lctx, ctrl);}))
		.permit(Events.TO__1100_OPEN_REQUEST_QUEUE, States._1100_OPEN_REQUEST_QUEUE)
		;	
		configurer.configure(States._1100_OPEN_REQUEST_QUEUE).onEntry(buildRunAction(() -> {stateProcess._1100OpenRequestQueue(lctx, ctrl);}))
		.permit(Events.TO__1100_OPEN_REQUEST_QUEUE_ELSEBRANCH, States._1100_OPEN_REQUEST_QUEUE_ELSEBRANCH)
		.permit(Events.TO__1100_OPEN_REQUEST_QUEUE_POSTIF, States._1100_OPEN_REQUEST_QUEUE_POSTIF)
		;	
		configurer.configure(States._1200_SCHEDULE_PSB).onEntry(buildRunAction(() -> {stateProcess._1200SchedulePsb(lctx, ctrl);}))
		.permit(Events.TO__1200_SCHEDULE_PSB_ELSEBRANCH, States._1200_SCHEDULE_PSB_ELSEBRANCH)
		.permit(Events.TO__1200_SCHEDULE_PSB_POSTIF, States._1200_SCHEDULE_PSB_POSTIF)
		;	
		configurer.configure(States._3100_READ_REQUEST_MQ).onEntry(buildRunAction(() -> {stateProcess._3100ReadRequestMq(lctx, ctrl);}))
		.permit(Events.TO__3100_READ_REQUEST_MQ_ELSEBRANCH, States._3100_READ_REQUEST_MQ_ELSEBRANCH)
		.permit(Events.TO__3100_READ_REQUEST_MQ_POSTIF, States._3100_READ_REQUEST_MQ_POSTIF)
		;	
		configurer.configure(States._5000_PROCESS_AUTH).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuth(lctx, ctrl);}))
		.permit(Events.TO__1200_SCHEDULE_PSB, States._1200_SCHEDULE_PSB)
		;	
		configurer.configure(States._5100_READ_XREF_RECORD).onEntry(buildRunAction(() -> {stateProcess._5100ReadXrefRecord(lctx, ctrl);}))
		.permit(Events.TO__5100_READ_XREF_RECORD_CASEBRANCH, States._5100_READ_XREF_RECORD_CASEBRANCH)
		.permit(Events.TO__5100_READ_XREF_RECORD_CASEBRANCH_1, States._5100_READ_XREF_RECORD_CASEBRANCH_1)
		.permit(Events.TO__5100_READ_XREF_RECORD_POSTIF, States._5100_READ_XREF_RECORD_POSTIF)
		;	
		configurer.configure(States._5200_READ_ACCT_RECORD).onEntry(buildRunAction(() -> {stateProcess._5200ReadAcctRecord(lctx, ctrl);}))
		.permit(Events.TO__5200_READ_ACCT_RECORD_CASEBRANCH, States._5200_READ_ACCT_RECORD_CASEBRANCH)
		.permit(Events.TO__5200_READ_ACCT_RECORD_CASEBRANCH_1, States._5200_READ_ACCT_RECORD_CASEBRANCH_1)
		.permit(Events.TO__5200_READ_ACCT_RECORD_POSTIF, States._5200_READ_ACCT_RECORD_POSTIF)
		;	
		configurer.configure(States._5300_READ_CUST_RECORD).onEntry(buildRunAction(() -> {stateProcess._5300ReadCustRecord(lctx, ctrl);}))
		.permit(Events.TO__5300_READ_CUST_RECORD_CASEBRANCH, States._5300_READ_CUST_RECORD_CASEBRANCH)
		.permit(Events.TO__5300_READ_CUST_RECORD_CASEBRANCH_1, States._5300_READ_CUST_RECORD_CASEBRANCH_1)
		.permit(Events.TO__5300_READ_CUST_RECORD_POSTIF, States._5300_READ_CUST_RECORD_POSTIF)
		;	
		configurer.configure(States._5500_READ_AUTH_SUMMRY).onEntry(buildRunAction(() -> {stateProcess._5500ReadAuthSummry(lctx, ctrl);}))
		.permit(Events.TO__5500_READ_AUTH_SUMMRY_CASEBRANCH, States._5500_READ_AUTH_SUMMRY_CASEBRANCH)
		.permit(Events.TO__5500_READ_AUTH_SUMMRY_POSTIF, States._5500_READ_AUTH_SUMMRY_POSTIF)
		;	
		configurer.configure(States._7100_SEND_RESPONSE).onEntry(buildRunAction(() -> {stateProcess._7100SendResponse(lctx, ctrl);}))
		.permit(Events.TO__7100_SEND_RESPONSE_THENBRANCH, States._7100_SEND_RESPONSE_THENBRANCH)
		.permit(Events.TO__7100_SEND_RESPONSE_POSTIF, States._7100_SEND_RESPONSE_POSTIF)
		;	
		configurer.configure(States._8000_WRITE_AUTH_TO_DB).onEntry(buildRunAction(() -> {stateProcess._8000WriteAuthToDb(lctx, ctrl);}))
		.permit(Events.TO__8400_UPDATE_SUMMARY, States._8400_UPDATE_SUMMARY)
		;	
		configurer.configure(States._8400_UPDATE_SUMMARY).onEntry(buildRunAction(() -> {stateProcess._8400UpdateSummary(lctx, ctrl);}))
		.permit(Events.TO__8400_UPDATE_SUMMARY_ELSEBRANCH, States._8400_UPDATE_SUMMARY_ELSEBRANCH)
		.permit(Events.TO__8400_UPDATE_SUMMARY_POSTIF, States._8400_UPDATE_SUMMARY_POSTIF)
		;	
		configurer.configure(States._8500_INSERT_AUTH).onEntry(buildRunAction(() -> {stateProcess._8500InsertAuth(lctx, ctrl);}))
		.permit(Events.TO__8500_INSERT_AUTH_ELSEBRANCH, States._8500_INSERT_AUTH_ELSEBRANCH)
		.permit(Events.TO__8500_INSERT_AUTH_POSTIF, States._8500_INSERT_AUTH_POSTIF)
		;	
		configurer.configure(States._9000_TERMINATE).onEntry(buildRunAction(() -> {stateProcess._9000Terminate(lctx, ctrl);}))
		.permit(Events.TO__9100_CLOSE_REQUEST_QUEUE, States._9100_CLOSE_REQUEST_QUEUE)
		;	
		configurer.configure(States._9000_EXIT).onEntry(buildRunAction(() -> {stateProcess._9000Exit(lctx, ctrl);}))
		.permit(Events.TO_MAIN_PARA_POST__9000TERMINATE_THRU__9000EXIT, States.MAIN_PARA_POST__9000TERMINATE_THRU__9000EXIT)
		;	
		configurer.configure(States._9100_CLOSE_REQUEST_QUEUE).onEntry(buildRunAction(() -> {stateProcess._9100CloseRequestQueue(lctx, ctrl);}))
		.permit(Events.TO__9100_CLOSE_REQUEST_QUEUE_THENBRANCH, States._9100_CLOSE_REQUEST_QUEUE_THENBRANCH)
		.permit(Events.TO__9100_CLOSE_REQUEST_QUEUE_POSTIF, States._9100_CLOSE_REQUEST_QUEUE_POSTIF)
		;	
		configurer.configure(States._9500_LOG_ERROR).onEntry(buildRunAction(() -> {stateProcess._9500LogError(lctx, ctrl);}))
		.permit(Events.TO__9990_END_ROUTINE, States._9990_END_ROUTINE)
		.permit(Events.TO__1100_OPEN_REQUEST_QUEUE_POSTIF, States._1100_OPEN_REQUEST_QUEUE_POSTIF)
		.permit(Events.TO__1200_SCHEDULE_PSB_POSTIF, States._1200_SCHEDULE_PSB_POSTIF)
		.permit(Events.TO__3100_READ_REQUEST_MQ_POSTIF, States._3100_READ_REQUEST_MQ_POSTIF)
		.permit(Events.TO__5100_READ_XREF_RECORD_POSTIF, States._5100_READ_XREF_RECORD_POSTIF)
		.permit(Events.TO__5200_READ_ACCT_RECORD_POSTIF, States._5200_READ_ACCT_RECORD_POSTIF)
		.permit(Events.TO__5300_READ_CUST_RECORD_POSTIF, States._5300_READ_CUST_RECORD_POSTIF)
		.permit(Events.TO__5500_READ_AUTH_SUMMRY_POSTIF, States._5500_READ_AUTH_SUMMRY_POSTIF)
		.permit(Events.TO__7100_SEND_RESPONSE_POSTIF, States._7100_SEND_RESPONSE_POSTIF)
		.permit(Events.TO__8400_UPDATE_SUMMARY_POSTIF, States._8400_UPDATE_SUMMARY_POSTIF)
		.permit(Events.TO__8500_INSERT_AUTH_POSTIF, States._8500_INSERT_AUTH_POSTIF)
		.permit(Events.TO__9100_CLOSE_REQUEST_QUEUE_POSTIF, States._9100_CLOSE_REQUEST_QUEUE_POSTIF)
		;	
		configurer.configure(States._9990_END_ROUTINE).onEntry(buildRunAction(() -> {stateProcess._9990EndRoutine(lctx, ctrl);}))
		.permit(Events.TO__9000_TERMINATE, States._9000_TERMINATE)
		;	
		configurer.configure(States._1100_OPEN_REQUEST_QUEUE_POSTIF).onEntry(buildRunAction(() -> {stateProcess._1100OpenRequestQueuePostif(lctx, ctrl);}))
		.permit(Events.TO__1000_INITIALIZE_POST__1100OPENREQUESTQUEUE_THRU__1100EXIT, States._1000_INITIALIZE_POST__1100OPENREQUESTQUEUE_THRU__1100EXIT)
		;	
		configurer.configure(States._1100_OPEN_REQUEST_QUEUE_ELSEBRANCH).onEntry(buildRunAction(() -> {stateProcess._1100OpenRequestQueueElsebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._1200_SCHEDULE_PSB_POSTIF).onEntry(buildRunAction(() -> {stateProcess._1200SchedulePsbPostif(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_POST__1200SCHEDULEPSB_THRU__1200EXIT, States._5000_PROCESS_AUTH_POST__1200SCHEDULEPSB_THRU__1200EXIT)
		;	
		configurer.configure(States._1200_SCHEDULE_PSB_ELSEBRANCH).onEntry(buildRunAction(() -> {stateProcess._1200SchedulePsbElsebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._2000_MAIN_PROCESS_POSTLOOP).onEntry(buildRunAction(() -> {stateProcess._2000MainProcessPostloop(lctx, ctrl);}))
		.permit(Events.TO_MAIN_PARA_POST__2000MAINPROCESS_THRU__2000EXIT, States.MAIN_PARA_POST__2000MAINPROCESS_THRU__2000EXIT)
		;	
		configurer.configure(States._2000_MAIN_PROCESS_LOOP).onEntry(buildRunAction(() -> {stateProcess._2000MainProcessLoop(lctx, ctrl);}))
		.permit(Events.TO__2000_MAIN_PROCESS_POSTLOOP, States._2000_MAIN_PROCESS_POSTLOOP)
		.permit(Events.TO__5000_PROCESS_AUTH, States._5000_PROCESS_AUTH)
		;	
		configurer.configure(States._2000_MAIN_PROCESS_ELSEBRANCH).onEntry(buildRunAction(() -> {stateProcess._2000MainProcessElsebranch(lctx, ctrl);}))
		.permit(Events.TO__3100_READ_REQUEST_MQ, States._3100_READ_REQUEST_MQ)
		;	
		configurer.configure(States._3100_READ_REQUEST_MQ_POSTIF).onEntry(buildRunAction(() -> {stateProcess._3100ReadRequestMqPostif(lctx, ctrl);}))
		.permit(Events.TO__1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT, States._1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT)
		.permit(Events.TO__2000_MAIN_PROCESS_LOOP, States._2000_MAIN_PROCESS_LOOP)
		;	
		configurer.configure(States._3100_READ_REQUEST_MQ_ELSEBRANCH).onEntry(buildRunAction(() -> {stateProcess._3100ReadRequestMqElsebranch(lctx, ctrl);}))
		.permit(Events.TO__3100_READ_REQUEST_MQ_ELSEBRANCH_1, States._3100_READ_REQUEST_MQ_ELSEBRANCH_1)
		.permit(Events.TO__3100_READ_REQUEST_MQ_POSTIF, States._3100_READ_REQUEST_MQ_POSTIF)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_POSTIF).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthPostif(lctx, ctrl);}))
		.permit(Events.TO__7100_SEND_RESPONSE, States._7100_SEND_RESPONSE)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_THENBRANCH).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthThenbranch(lctx, ctrl);}))
		.permit(Events.TO__5200_READ_ACCT_RECORD, States._5200_READ_ACCT_RECORD)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_POSTIF_1).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthPostif1(lctx, ctrl);}))
		.permit(Events.TO__2000_MAIN_PROCESS_POST__5000PROCESSAUTH_THRU__5000EXIT, States._2000_MAIN_PROCESS_POST__5000PROCESSAUTH_THRU__5000EXIT)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_THENBRANCH_1).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthThenbranch1(lctx, ctrl);}))
		.permit(Events.TO__8000_WRITE_AUTH_TO_DB, States._8000_WRITE_AUTH_TO_DB)
		;	
		configurer.configure(States._5100_READ_XREF_RECORD_POSTIF).onEntry(buildRunAction(() -> {stateProcess._5100ReadXrefRecordPostif(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_POST__5100READXREFRECORD_THRU__5100EXIT, States._5000_PROCESS_AUTH_POST__5100READXREFRECORD_THRU__5100EXIT)
		;	
		configurer.configure(States._5100_READ_XREF_RECORD_CASEBRANCH).onEntry(buildRunAction(() -> {stateProcess._5100ReadXrefRecordCasebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._5100_READ_XREF_RECORD_CASEBRANCH_1).onEntry(buildRunAction(() -> {stateProcess._5100ReadXrefRecordCasebranch1(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._5200_READ_ACCT_RECORD_POSTIF).onEntry(buildRunAction(() -> {stateProcess._5200ReadAcctRecordPostif(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_POST__5200READACCTRECORD_THRU__5200EXIT, States._5000_PROCESS_AUTH_POST__5200READACCTRECORD_THRU__5200EXIT)
		;	
		configurer.configure(States._5200_READ_ACCT_RECORD_CASEBRANCH).onEntry(buildRunAction(() -> {stateProcess._5200ReadAcctRecordCasebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._5200_READ_ACCT_RECORD_CASEBRANCH_1).onEntry(buildRunAction(() -> {stateProcess._5200ReadAcctRecordCasebranch1(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._5300_READ_CUST_RECORD_POSTIF).onEntry(buildRunAction(() -> {stateProcess._5300ReadCustRecordPostif(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_POST__5300READCUSTRECORD_THRU__5300EXIT, States._5000_PROCESS_AUTH_POST__5300READCUSTRECORD_THRU__5300EXIT)
		;	
		configurer.configure(States._5300_READ_CUST_RECORD_CASEBRANCH).onEntry(buildRunAction(() -> {stateProcess._5300ReadCustRecordCasebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._5300_READ_CUST_RECORD_CASEBRANCH_1).onEntry(buildRunAction(() -> {stateProcess._5300ReadCustRecordCasebranch1(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._5500_READ_AUTH_SUMMRY_POSTIF).onEntry(buildRunAction(() -> {stateProcess._5500ReadAuthSummryPostif(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_POSTIF, States._5000_PROCESS_AUTH_POSTIF)
		;	
		configurer.configure(States._5500_READ_AUTH_SUMMRY_CASEBRANCH).onEntry(buildRunAction(() -> {stateProcess._5500ReadAuthSummryCasebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._7100_SEND_RESPONSE_POSTIF).onEntry(buildRunAction(() -> {stateProcess._7100SendResponsePostif(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_POST__7100SENDRESPONSE_THRU__7100EXIT, States._5000_PROCESS_AUTH_POST__7100SENDRESPONSE_THRU__7100EXIT)
		;	
		configurer.configure(States._7100_SEND_RESPONSE_THENBRANCH).onEntry(buildRunAction(() -> {stateProcess._7100SendResponseThenbranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._8400_UPDATE_SUMMARY_POSTIF).onEntry(buildRunAction(() -> {stateProcess._8400UpdateSummaryPostif(lctx, ctrl);}))
		.permit(Events.TO__8000_WRITE_AUTH_TO_DB_POST__8400UPDATESUMMARY_THRU__8400EXIT, States._8000_WRITE_AUTH_TO_DB_POST__8400UPDATESUMMARY_THRU__8400EXIT)
		;	
		configurer.configure(States._8400_UPDATE_SUMMARY_ELSEBRANCH).onEntry(buildRunAction(() -> {stateProcess._8400UpdateSummaryElsebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._8500_INSERT_AUTH_POSTIF).onEntry(buildRunAction(() -> {stateProcess._8500InsertAuthPostif(lctx, ctrl);}))
		.permit(Events.TO__8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT, States._8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT)
		;	
		configurer.configure(States._8500_INSERT_AUTH_ELSEBRANCH).onEntry(buildRunAction(() -> {stateProcess._8500InsertAuthElsebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._9100_CLOSE_REQUEST_QUEUE_POSTIF).onEntry(buildRunAction(() -> {stateProcess._9100CloseRequestQueuePostif(lctx, ctrl);}))
		.permit(Events.TO__9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT, States._9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT)
		;	
		configurer.configure(States._9100_CLOSE_REQUEST_QUEUE_THENBRANCH).onEntry(buildRunAction(() -> {stateProcess._9100CloseRequestQueueThenbranch(lctx, ctrl);}))
		.permit(Events.TO__9100_CLOSE_REQUEST_QUEUE_ELSEBRANCH, States._9100_CLOSE_REQUEST_QUEUE_ELSEBRANCH)
		.permit(Events.TO__9100_CLOSE_REQUEST_QUEUE_POSTIF, States._9100_CLOSE_REQUEST_QUEUE_POSTIF)
		;	
		configurer.configure(States._3100_READ_REQUEST_MQ_ELSEBRANCH_1).onEntry(buildRunAction(() -> {stateProcess._3100ReadRequestMqElsebranch1(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States._9100_CLOSE_REQUEST_QUEUE_ELSEBRANCH).onEntry(buildRunAction(() -> {stateProcess._9100CloseRequestQueueElsebranch(lctx, ctrl);}))
		.permit(Events.TO__9500_LOG_ERROR, States._9500_LOG_ERROR)
		;	
		configurer.configure(States.MAIN_PARA_POST__1000INITIALIZE_THRU__1000EXIT).onEntry(buildRunAction(() -> {stateProcess.mainParaPost1000initializeThru1000exit(lctx, ctrl);}))
		.permit(Events.TO__2000_MAIN_PROCESS_LOOP, States._2000_MAIN_PROCESS_LOOP)
		;	
		configurer.configure(States.MAIN_PARA_POST__2000MAINPROCESS_THRU__2000EXIT).onEntry(buildRunAction(() -> {stateProcess.mainParaPost2000mainprocessThru2000exit(lctx, ctrl);}))
		.permit(Events.TO__9000_TERMINATE, States._9000_TERMINATE)
		;	
		configurer.configure(States.MAIN_PARA_POST__9000TERMINATE_THRU__9000EXIT).onEntry(buildRunAction(() -> {stateProcess.mainParaPost9000terminateThru9000exit(lctx, ctrl);}))
		;	
		configurer.configure(States._1000_INITIALIZE_POST__1100OPENREQUESTQUEUE_THRU__1100EXIT).onEntry(buildRunAction(() -> {stateProcess._1000InitializePost1100openrequestqueueThru1100exit(lctx, ctrl);}))
		.permit(Events.TO__3100_READ_REQUEST_MQ, States._3100_READ_REQUEST_MQ)
		;	
		configurer.configure(States._1000_INITIALIZE_POST__3100READREQUESTMQ_THRU__3100EXIT).onEntry(buildRunAction(() -> {stateProcess._1000InitializePost3100readrequestmqThru3100exit(lctx, ctrl);}))
		.permit(Events.TO_MAIN_PARA_POST__1000INITIALIZE_THRU__1000EXIT, States.MAIN_PARA_POST__1000INITIALIZE_THRU__1000EXIT)
		;	
		configurer.configure(States._2000_MAIN_PROCESS_POST__5000PROCESSAUTH_THRU__5000EXIT).onEntry(buildRunAction(() -> {stateProcess._2000MainProcessPost5000processauthThru5000exit(lctx, ctrl);}))
		.permit(Events.TO__2000_MAIN_PROCESS_ELSEBRANCH, States._2000_MAIN_PROCESS_ELSEBRANCH)
		.permit(Events.TO__2000_MAIN_PROCESS_LOOP, States._2000_MAIN_PROCESS_LOOP)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_POST__1200SCHEDULEPSB_THRU__1200EXIT).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthPost1200schedulepsbThru1200exit(lctx, ctrl);}))
		.permit(Events.TO__5100_READ_XREF_RECORD, States._5100_READ_XREF_RECORD)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_POST__5100READXREFRECORD_THRU__5100EXIT).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthPost5100readxrefrecordThru5100exit(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_THENBRANCH, States._5000_PROCESS_AUTH_THENBRANCH)
		.permit(Events.TO__5000_PROCESS_AUTH_POSTIF, States._5000_PROCESS_AUTH_POSTIF)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_POST__5200READACCTRECORD_THRU__5200EXIT).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthPost5200readacctrecordThru5200exit(lctx, ctrl);}))
		.permit(Events.TO__5300_READ_CUST_RECORD, States._5300_READ_CUST_RECORD)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_POST__5300READCUSTRECORD_THRU__5300EXIT).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthPost5300readcustrecordThru5300exit(lctx, ctrl);}))
		.permit(Events.TO__5500_READ_AUTH_SUMMRY, States._5500_READ_AUTH_SUMMRY)
		;	
		configurer.configure(States._5000_PROCESS_AUTH_POST__7100SENDRESPONSE_THRU__7100EXIT).onEntry(buildRunAction(() -> {stateProcess._5000ProcessAuthPost7100sendresponseThru7100exit(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_THENBRANCH_1, States._5000_PROCESS_AUTH_THENBRANCH_1)
		.permit(Events.TO__5000_PROCESS_AUTH_POSTIF_1, States._5000_PROCESS_AUTH_POSTIF_1)
		;	
		configurer.configure(States._8000_WRITE_AUTH_TO_DB_POST__8400UPDATESUMMARY_THRU__8400EXIT).onEntry(buildRunAction(() -> {stateProcess._8000WriteAuthToDbPost8400updatesummaryThru8400exit(lctx, ctrl);}))
		.permit(Events.TO__8500_INSERT_AUTH, States._8500_INSERT_AUTH)
		;	
		configurer.configure(States._8000_WRITE_AUTH_TO_DB_POST__8500INSERTAUTH_THRU__8500EXIT).onEntry(buildRunAction(() -> {stateProcess._8000WriteAuthToDbPost8500insertauthThru8500exit(lctx, ctrl);}))
		.permit(Events.TO__5000_PROCESS_AUTH_POSTIF_1, States._5000_PROCESS_AUTH_POSTIF_1)
		;	
		configurer.configure(States._9000_TERMINATE_POST__9100CLOSEREQUESTQUEUE_THRU__9100EXIT).onEntry(buildRunAction(() -> {stateProcess._9000TerminatePost9100closerequestqueueThru9100exit(lctx, ctrl);}))
		.permit(Events.TO__9000_EXIT, States._9000_EXIT)
		.permit(Events.TO__9990_END_ROUTINE_POST__9000TERMINATE, States._9990_END_ROUTINE_POST__9000TERMINATE)
		;	
		configurer.configure(States._9990_END_ROUTINE_POST__9000TERMINATE).onEntry(buildRunAction(() -> {stateProcess._9990EndRoutinePost9000terminate(lctx, ctrl);}))
		;	
		return configurer;
	}
	
}
