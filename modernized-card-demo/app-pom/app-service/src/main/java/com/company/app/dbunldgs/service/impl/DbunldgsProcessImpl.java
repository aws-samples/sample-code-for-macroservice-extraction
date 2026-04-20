
package com.company.app.dbunldgs.service.impl;

import com.company.app.dbunldgs.business.context.DbunldgsContext;
import com.company.app.dbunldgs.service.DbunldgsProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class DbunldgsProcessImpl
 * 
 * Defines application services for DbunldgsProcess
 * @see DbunldgsProcess
 */
@Service("com.company.app.dbunldgs.service.DbunldgsProcess")
@Lazy

public class DbunldgsProcessImpl implements DbunldgsProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(DbunldgsProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.DBUNLDGS.
	 *  AUTHOR.     AWS.
	 *     SELECT OPFILE1 ASSIGN TO OUTFIL1
	 *     ORGANIZATION IS SEQUENTIAL
	 *     ACCESS MODE  IS SEQUENTIAL
	 *     FILE STATUS IS WS-OUTFL1-STATUS.
	 *     SELECT OPFILE2 ASSIGN TO OUTFIL2
	 *     ORGANIZATION IS SEQUENTIAL
	 *     ACCESS MODE  IS SEQUENTIAL
	 *     FILE STATUS IS WS-OUTFL2-STATUS.
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final DbunldgsContext ctx, final ExecutionController ctrl) {
		mainPara1(ctx, ctrl);
		_1000Initialize(ctx, ctrl);
		while (DataUtils.compare(ctx.getWsVariables().getWsEndOfRootSegReference(), "Y") != 0) {
			_2000FindNextAuthSummary(ctx, ctrl);
		}
		_4000FileClose(ctx, ctrl);
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		}
	}

	/**
	 * Process operation mainPara1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara1(final DbunldgsContext ctx, final ExecutionController ctrl) {
		if (DataUtils.compare("DLITCBL", ctx.getUsedProgramIdentifier()) == 0) {
			ctx.getPautbpcb().bind(ArgUtils.get(ctx, 0));
			ctx.getPasflpcb().bind(ArgUtils.get(ctx, 1));
			ctx.getPadflpcb().bind(ArgUtils.get(ctx, 2));
			return;
		} else {
			ctx.getPautbpcb().bind(ArgUtils.get(ctx, 0));
			ctx.getPasflpcb().bind(ArgUtils.get(ctx, 1));
			ctx.getPadflpcb().bind(ArgUtils.get(ctx, 2));
			
			/* 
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
			----------------------------------------------------------------*
			FILE SECTION.
			FD OPFILE1.
			01 OPFIL1-REC                    PIC X(100).
			FD OPFILE2.
			01 OPFIL2-REC.
			05 ROOT-SEG-KEY               PIC S9(11) COMP-3.
			05 CHILD-SEG-REC              PIC X(200).
			----------------------------------------------------------------*
			----------------------------------------------------------------*
			----------------------------------------------------------------*
			----------------------------------------------------------------* */
			return;
		}
	}

	/**
	 * Process operation _1000Initialize.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1000Initialize(final DbunldgsContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		ctx.getWsVariables().setCurrentDate(NumberUtils.convert(DateHelper.getFormattedDate("yyMMdd")).intValue());
		ctx.getWsVariables().setCurrentYyddd(NumberUtils.convert(DateHelper.getFormattedDate("yyDDD")).intValue());
		
		/* 
		ACCEPT PRM-INFO FROM SYSIN */
		DisplayUtils.display(ctx, ctrl, LOGGER, "STARTING PROGRAM DBUNLDGS::");
		DisplayUtils.display(ctx, ctrl, LOGGER, "*-------------------------------------*");
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "TODAYS DATE            :" , ctx.getWsVariables().getCurrentDateReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, " ");
		
		/* 
		OPEN OUTPUT OPFILE1
		IF WS-OUTFL1-STATUS =  SPACES OR '00'
		CONTINUE
		ELSE
		DISPLAY 'ERROR IN OPENING OPFILE1:' WS-OUTFL1-STATUS
		PERFORM 9999-ABEND
		END-IF
		OPEN OUTPUT OPFILE2
		IF WS-OUTFL2-STATUS =  SPACES OR '00'
		CONTINUE
		ELSE
		DISPLAY 'ERROR IN OPENING OPFILE2:' WS-OUTFL2-STATUS
		PERFORM 9999-ABEND
		END-IF. */
		return;
	}

	/**
	 * Process operation _2000FindNextAuthSummary.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2000FindNextAuthSummary(final DbunldgsContext ctx, final ExecutionController ctrl) {
		/* 
		DISPLAY 'IN 2000 READ ROOT SEGMENT PARA'
		PAUT-PCB-STATUS
		----------------------------------------------------------------* */
		DataUtils.initialize(ctx.getPautbpcb().getPautPcbStatusReference());
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byReference(ctx.getFuncCodes().getFuncGnReference())
			.byReference(ctx.getPautbpcb())
			.byReference(ctx.getPendingAuthSummary())
			.byReference(ctx.getRootUnqualSsa())
			.getArguments(), ctx);
		
		/* 
		DISPLAY ' *******************************'
		DISPLAY ' AFTER THE ROOT SEG IMS CALL    '
		DISPLAY 'SEG LEVEL: ' PAUT-SEG-LEVEL
		DISPLAY 'PCB STATU: ' PAUT-PCB-STATUS
		DISPLAY 'SEG NAME   : ' PAUT-SEG-NAME
		DISPLAY ' *******************************' */
		if (DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) {
			
			/* 
			SET NOT-END-OF-AUTHDB TO TRUE */
			ctx.getWsVariables().setWsNoSumryRead(ctx.getWsVariables().getWsNoSumryRead() + 1);
			ctx.getWsVariables().setWsAuthSmryProcCnt(ctx.getWsVariables().getWsAuthSmryProcCnt() + 1);
			ctx.getOpfil1Rec().getOpfil1RecReference().setBytes(ctx.getPendingAuthSummary().getBytes());
			DataUtils.initialize(ctx.getOpfil2Rec().getRootSegKeyReference());
			DataUtils.initialize(ctx.getOpfil2Rec().getChildSegRecReference());
			ctx.getOpfil2Rec().getRootSegKeyReference().setValue(ctx.getPendingAuthSummary().getPaAcctIdReference());
			
			/* 
			DISPLAY 'WRITING FIRST FILE' */
			if (DataUtils.isNumeric(ctx.getPendingAuthSummary().getPaAcctIdReference())) {
				
				/* 
				WRITE OPFIL1-REC */
				_3100InsertParentSegGsam(ctx, ctrl);
				DataUtils.initialize(ctx.getWsVariables().getWsEndOfChildSegReference());
				while (DataUtils.compare(ctx.getWsVariables().getWsEndOfChildSegReference(), "Y") != 0) {
					_3000FindNextAuthDtl(ctx, ctrl);
				}
			} 
		} 
		if (DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "GB") == 0) {
			ctx.getWsVariables().setEndOfAuthdb(true);
			ctx.getWsVariables().setWsEndOfRootSeg("Y");
		} 
		if (!(DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) && DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "GB") != 0) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "AUTH SUM  GN FAILED  :" , ctx.getPautbpcb().getPautPcbStatus());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "KEY FEEDBACK AREA    :" , ctx.getPautbpcb().getPautKeyfb());
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _3000FindNextAuthDtl.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3000FindNextAuthDtl(final DbunldgsContext ctx, final ExecutionController ctrl) {
		/* 
		DISPLAY 'IN 3000 READ CHILD SEGMENT PARA'
		----------------------------------------------------------------* */
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byReference(ctx.getFuncCodes().getFuncGnpReference())
			.byReference(ctx.getPautbpcb())
			.byReference(ctx.getPendingAuthDetails())
			.byReference(ctx.getChildUnqualSsa())
			.getArguments(), ctx);
		
		/* 
		DISPLAY '***************************'
		DISPLAY ' AFTER CHILD SEG IMS CALL  '
		DISPLAY 'PCB STATU: ' PAUT-PCB-STATUS
		DISPLAY 'SEG NAME   : ' PAUT-SEG-NAME
		DISPLAY '***************************' */
		if (DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) {
			ctx.getWsVariables().setMoreAuths(true);
			ctx.getWsVariables().setWsNoSumryRead(ctx.getWsVariables().getWsNoSumryRead() + 1);
			ctx.getWsVariables().setWsAuthSmryProcCnt(ctx.getWsVariables().getWsAuthSmryProcCnt() + 1);
			ctx.getOpfil2Rec().getChildSegRecReference().setBytes(ctx.getPendingAuthDetails().getBytes());
			
			/* 
			WRITE OPFIL2-REC */
			_3200InsertChildSegGsam(ctx, ctrl);
		} 
		if (DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "GE") == 0) {
			
			/* 
			SET NO-MORE-AUTHS    TO TRUE */
			ctx.getWsVariables().setWsEndOfChildSeg("Y");
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "CHILD SEG FLAG GE : " , ctx.getWsVariables().getWsEndOfChildSeg());
		} 
		if (!(DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) && DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "GE") != 0) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "GNP CALL FAILED  :" , ctx.getPautbpcb().getPautPcbStatus());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "KFB AREA IN CHILD:" , ctx.getPautbpcb().getPautKeyfb());
			_9999Abend(ctx, ctrl);
		} 
		DataUtils.initialize(ctx.getPautbpcb().getPautPcbStatusReference());
	}

	/**
	 * Process operation _3100InsertParentSegGsam.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3100InsertParentSegGsam(final DbunldgsContext ctx, final ExecutionController ctrl) {
		/* 
		DISPLAY 'IN 3100 INSERT-PARENT-SEG-GSAM' */
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byReference(ctx.getFuncCodes().getFuncIsrtReference())
			.byReference(ctx.getPasflpcb())
			.byReference(ctx.getPendingAuthSummary())
			.getArguments(), ctx);
		
		/* 
		DISPLAY '***************************'
		DISPLAY ' AFTER PARENT GSAM IMS CALL'
		DISPLAY ' PASFL-DBDNAME : ' PASFL-DBDNAME
		DISPLAY ' PASFL-PCB-PROCOPT : ' PASFL-PCB-PROCOPT
		DISPLAY 'PCB STATUS: ' PASFL-PCB-STATUS
		DISPLAY '***************************' */
		if (!(DataUtils.isBlank(ctx.getPasflpcb().getPasflPcbStatusReference()))) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "GSAM PARENT FAIL :" , ctx.getPasflpcb().getPasflPcbStatus());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "KFB AREA IN GSAM:" , ctx.getPasflpcb().getPasflKeyfb());
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _3200InsertChildSegGsam.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3200InsertChildSegGsam(final DbunldgsContext ctx, final ExecutionController ctrl) {
		/* 
		DISPLAY 'IN 3200 INSERT-CHILD-SEG-GSAM' */
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byReference(ctx.getFuncCodes().getFuncIsrtReference())
			.byReference(ctx.getPadflpcb())
			.byReference(ctx.getPendingAuthDetails())
			.getArguments(), ctx);
		
		/* 
		DISPLAY '***************************'
		DISPLAY ' AFTER CHILD GSAM IMS CALL'
		DISPLAY 'PADFL-DBDNAME : ' PADFL-DBDNAME
		DISPLAY 'PCB STATUS: ' PADFL-PCB-STATUS
		DISPLAY 'PADFL-PCB-PROCOPT : ' PADFL-PCB-PROCOPT
		DISPLAY '***************************' */
		if (!(DataUtils.isBlank(ctx.getPadflpcb().getPadflPcbStatusReference()))) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "GSAM PARENT FAIL :" , ctx.getPadflpcb().getPadflPcbStatus());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "KFB AREA IN GSAM:" , ctx.getPadflpcb().getPadflKeyfb());
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _4000FileClose.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _4000FileClose(final DbunldgsContext ctx, final ExecutionController ctrl) {
		DisplayUtils.display(ctx, ctrl, LOGGER, "CLOSING THE FILE");
		
		/* 
		CLOSE OPFILE1.
		IF WS-OUTFL1-STATUS =  SPACES OR '00'
		CONTINUE
		ELSE
		DISPLAY 'ERROR IN CLOSING 1ST FILE:'WS-OUTFL1-STATUS
		END-IF.
		CLOSE OPFILE2.
		IF WS-OUTFL2-STATUS =  SPACES OR '00'
		CONTINUE
		ELSE
		DISPLAY 'ERROR IN CLOSING 2ND FILE:'WS-OUTFL2-STATUS
		END-IF. */
		return;
	}

	/**
	 * Process operation _9999Abend.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9999Abend(final DbunldgsContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		DisplayUtils.display(ctx, ctrl, LOGGER, "DBUNLDGS ABENDING ...");
		ctx.setReturnCode(16);
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		} 
		ctrl.stopProgram();
	}

}
