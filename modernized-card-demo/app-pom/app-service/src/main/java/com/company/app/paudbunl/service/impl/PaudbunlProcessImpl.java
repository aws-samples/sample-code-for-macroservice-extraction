
package com.company.app.paudbunl.service.impl;

import com.company.app.paudbunl.business.context.PaudbunlContext;
import com.company.app.paudbunl.service.PaudbunlProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.io.OpenMode;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class PaudbunlProcessImpl
 * 
 * Defines application services for PaudbunlProcess
 * @see PaudbunlProcess
 */
@Service("com.company.app.paudbunl.service.PaudbunlProcess")
@Lazy

public class PaudbunlProcessImpl implements PaudbunlProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(PaudbunlProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.PAUDBUNL.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final PaudbunlContext ctx, final ExecutionController ctrl) {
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
	public void mainPara1(final PaudbunlContext ctx, final ExecutionController ctrl) {
		if (DataUtils.compare("DLITCBL", ctx.getUsedProgramIdentifier()) == 0) {
			ctx.getPautbpcb().bind(ArgUtils.get(ctx, 0));
			return;
		} else {
			ctx.getPautbpcb().bind(ArgUtils.get(ctx, 0));
			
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
			----------------------------------------------------------------*
			----------------------------------------------------------------*
			----------------------------------------------------------------*
			PGM-PCB-MASK.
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
	public void _1000Initialize(final PaudbunlContext ctx, final ExecutionController ctrl) {
		SequentialFile opfile1 = ctx.getOpfile1Handler(ctrl.getExecutionContext()); 
		SequentialFile opfile2 = ctx.getOpfile2Handler(ctrl.getExecutionContext()); 
		/* 
		----------------------------------------------------------------* */
		ctx.getWsVariables().setCurrentDate(NumberUtils.convert(DateHelper.getFormattedDate("yyMMdd")).intValue());
		ctx.getWsVariables().setCurrentYyddd(NumberUtils.convert(DateHelper.getFormattedDate("yyDDD")).intValue());
		
		/* 
		ACCEPT PRM-INFO FROM SYSIN */
		DisplayUtils.display(ctx, ctrl, LOGGER, "STARTING PROGRAM PAUDBUNL::");
		DisplayUtils.display(ctx, ctrl, LOGGER, "*-------------------------------------*");
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "TODAYS DATE            :" , ctx.getWsVariables().getCurrentDateReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, " ");
		opfile1.open(OpenMode.OUTPUT);
		if (DataUtils.isBlank(ctx.getWsVariables().getWsOutfl1StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsOutfl1StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN OPENING OPFILE1:" , ctx.getWsVariables().getWsOutfl1Status());
			_9999Abend(ctx, ctrl);
		}
		opfile2.open(OpenMode.OUTPUT);
		if (DataUtils.isBlank(ctx.getWsVariables().getWsOutfl2StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsOutfl2StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN OPENING OPFILE2:" , ctx.getWsVariables().getWsOutfl2Status());
			_9999Abend(ctx, ctrl);
		}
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
	public void _2000FindNextAuthSummary(final PaudbunlContext ctx, final ExecutionController ctrl) {
		SequentialFile opfile1 = ctx.getOpfile1Handler(ctrl.getExecutionContext()); 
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
			ctx.getOpfile1().getOpfil1RecReference().setBytes(ctx.getPendingAuthSummary().getBytes());
			DataUtils.initialize(ctx.getOpfile2().getRootSegKeyReference());
			DataUtils.initialize(ctx.getOpfile2().getChildSegRecReference());
			ctx.getOpfile2().getRootSegKeyReference().setValue(ctx.getPendingAuthSummary().getPaAcctIdReference());
			
			/* 
			DISPLAY 'WRITING FIRST FILE' */
			if (DataUtils.isNumeric(ctx.getPendingAuthSummary().getPaAcctIdReference())) {
				opfile1.write(ctx.getOpfile1().getOpfil1RecReference());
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
	public void _3000FindNextAuthDtl(final PaudbunlContext ctx, final ExecutionController ctrl) {
		SequentialFile opfile2 = ctx.getOpfile2Handler(ctrl.getExecutionContext()); 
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
			ctx.getOpfile2().getChildSegRecReference().setBytes(ctx.getPendingAuthDetails().getBytes());
			opfile2.write(ctx.getOpfile2().getOpfil2RecReference());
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
	 * Process operation _4000FileClose.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _4000FileClose(final PaudbunlContext ctx, final ExecutionController ctrl) {
		SequentialFile opfile1 = ctx.getOpfile1Handler(ctrl.getExecutionContext()); 
		SequentialFile opfile2 = ctx.getOpfile2Handler(ctrl.getExecutionContext()); 
		DisplayUtils.display(ctx, ctrl, LOGGER, "CLOSING THE FILE");
		opfile1.close();
		if (DataUtils.isBlank(ctx.getWsVariables().getWsOutfl1StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsOutfl1StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN CLOSING 1ST FILE:" , ctx.getWsVariables().getWsOutfl1Status());
		}
		opfile2.close();
		if (DataUtils.isBlank(ctx.getWsVariables().getWsOutfl2StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsOutfl2StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN CLOSING 2ND FILE:" , ctx.getWsVariables().getWsOutfl2Status());
		}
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
	public void _9999Abend(final PaudbunlContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		DisplayUtils.display(ctx, ctrl, LOGGER, "IMSUNLOD ABENDING ...");
		ctx.setReturnCode(16);
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		} 
		ctrl.stopProgram();
	}

}
