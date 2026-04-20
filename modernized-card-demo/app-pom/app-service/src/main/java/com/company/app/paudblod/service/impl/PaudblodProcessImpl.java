
package com.company.app.paudblod.service.impl;

import com.company.app.paudblod.business.context.PaudblodContext;
import com.company.app.paudblod.service.PaudblodProcess;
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
 * Class PaudblodProcessImpl
 * 
 * Defines application services for PaudblodProcess
 * @see PaudblodProcess
 */
@Service("com.company.app.paudblod.service.PaudblodProcess")
@Lazy

public class PaudblodProcessImpl implements PaudblodProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(PaudblodProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.PAUDBLOD.
	 *  AUTHOR.     AWS.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final PaudblodContext ctx, final ExecutionController ctrl) {
		mainPara1(ctx, ctrl);
		DisplayUtils.display(ctx, ctrl, LOGGER, "STARTING PAUDBLOD");
		_1000Initialize(ctx, ctrl);
		while (DataUtils.compare(ctx.getWsVariables().getEndRootSegFileReference(), "Y") != 0) {
			_2000ReadRootSegFile(ctx, ctrl);
		}
		while (DataUtils.compare(ctx.getWsVariables().getEndChildSegFileReference(), "Y") != 0) {
			_3000ReadChildSegFile(ctx, ctrl);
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
	public void mainPara1(final PaudblodContext ctx, final ExecutionController ctrl) {
		if (DataUtils.compare("DLITCBL", ctx.getUsedProgramIdentifier()) == 0) {
			ctx.getPautbpcb().bind(ArgUtils.get(ctx, 0));
			return;
		} else {
			ctx.getIoPcbMask().bind(ArgUtils.get(ctx, 0));
			ctx.getPautbpcb().bind(ArgUtils.get(ctx, 1));
			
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
			----------------------------------------------------------------*
			DISPLAY 'CHECK PROG PCB:' PAUTBPCB. */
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
	public void _1000Initialize(final PaudblodContext ctx, final ExecutionController ctrl) {
		SequentialFile infile1 = ctx.getInfile1Handler(ctrl.getExecutionContext()); 
		SequentialFile infile2 = ctx.getInfile2Handler(ctrl.getExecutionContext()); 
		/* 
		----------------------------------------------------------------* */
		ctx.getWsVariables().setCurrentDate(NumberUtils.convert(DateHelper.getFormattedDate("yyMMdd")).intValue());
		ctx.getWsVariables().setCurrentYyddd(NumberUtils.convert(DateHelper.getFormattedDate("yyDDD")).intValue());
		DisplayUtils.display(ctx, ctrl, LOGGER, "*-------------------------------------*");
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "TODAYS DATE            :" , ctx.getWsVariables().getCurrentDateReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, " ");
		infile1.open(OpenMode.INPUT);
		if (DataUtils.isBlank(ctx.getWsVariables().getWsInfil1StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsInfil1StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN OPENING INFILE1:" , ctx.getWsVariables().getWsInfil1Status());
			_9999Abend(ctx, ctrl);
		}
		infile2.open(OpenMode.INPUT);
		if (DataUtils.isBlank(ctx.getWsVariables().getWsInfil2StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsInfil2StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN OPENING INFILE2:" , ctx.getWsVariables().getWsInfil2Status());
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _2000ReadRootSegFile.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2000ReadRootSegFile(final PaudblodContext ctx, final ExecutionController ctrl) {
		SequentialFile infile1 = ctx.getInfile1Handler(ctrl.getExecutionContext()); 
		/* 
		DISPLAY 'IN 2000 READ ROOT SEG FILE PARA'
		----------------------------------------------------------------* */
		infile1.read();
		if (DataUtils.isBlank(ctx.getWsVariables().getWsInfil1StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsInfil1StatusReference(), "00") == 0) {
			ctx.getPendingAuthSummary().setBytes(ctx.getInfile1().getInfil1RecReference().getBytes());
			_2100InsertRootSeg(ctx, ctrl);
		} else {
			if (DataUtils.compare(ctx.getWsVariables().getWsInfil1StatusReference(), "10") == 0) {
				ctx.getWsVariables().setEndRootSegFile("Y");
			} else {
				DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING ROOT SEG INFILE");
			}
		}
	}

	/**
	 * Process operation _2100InsertRootSeg.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2100InsertRootSeg(final PaudblodContext ctx, final ExecutionController ctrl) {
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byReference(ctx.getFuncCodes().getFuncIsrtReference())
			.byReference(ctx.getPautbpcb())
			.byReference(ctx.getPendingAuthSummary())
			.byReference(ctx.getRootUnqualSsa())
			.getArguments(), ctx);
		DisplayUtils.display(ctx, ctrl, LOGGER, " *******************************");
		
		/* 
		DISPLAY ' AFTER THE ROOT SEG INSERT CALL '
		DISPLAY 'PCB STATU: ' PAUT-PCB-STATUS
		DISPLAY 'SEG NAME : ' PAUT-SEG-NAME */
		DisplayUtils.display(ctx, ctrl, LOGGER, " *******************************");
		if (DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ROOT INSERT SUCCESS    ");
		} 
		if (DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "II") == 0) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "ROOT SEGMENT ALREADY IN DB");
		} 
		if (!(DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) && DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "II") != 0) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ROOT INSERT FAILED  :" , ctx.getPautbpcb().getPautPcbStatus());
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _3000ReadChildSegFile.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3000ReadChildSegFile(final PaudblodContext ctx, final ExecutionController ctrl) {
		SequentialFile infile2 = ctx.getInfile2Handler(ctrl.getExecutionContext()); 
		/* 
		DISPLAY 'IN 3000 READ CHILD SEG FILE PARA'
		----------------------------------------------------------------* */
		infile2.read();
		if (DataUtils.isBlank(ctx.getWsVariables().getWsInfil2StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsInfil2StatusReference(), "00") == 0) {
			if (DataUtils.isNumeric(ctx.getInfile2().getRootSegKeyReference())) {
				
				/* 
				DISPLAY 'GNGTO ROOT SEG KEY' */
				ctx.getRootQualSsa().getQualSsaKeyValueReference().setValue(ctx.getInfile2().getRootSegKeyReference());
				
				/* 
				DISPLAY 'ROOT-SEG-KEY : '    QUAL-SSA-KEY-VALUE
				DISPLAY 'MOVED ROOT SEG KEY' */
				ctx.getPendingAuthDetails().setBytes(ctx.getInfile2().getChildSegRecReference().getBytes());
				_3100InsertChildSeg(ctx, ctrl);
			} 
		} else {
			if (DataUtils.compare(ctx.getWsVariables().getWsInfil2StatusReference(), "10") == 0) {
				ctx.getWsVariables().setEndChildSegFile("Y");
			} else {
				DisplayUtils.display(ctx, ctrl, LOGGER, "ERROR READING CHILD SEG INFILE");
			}
		}
	}

	/**
	 * Process operation _3100InsertChildSeg.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3100InsertChildSeg(final PaudblodContext ctx, final ExecutionController ctrl) {
		/* 
		DISPLAY 'IN 3100 INSERT CHILD SEG PARA' */
		DataUtils.initialize(ctx.getPautbpcb().getPautPcbStatusReference());
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byReference(ctx.getFuncCodes().getFuncGuReference())
			.byReference(ctx.getPautbpcb())
			.byReference(ctx.getPendingAuthSummary())
			.byReference(ctx.getRootQualSsa())
			.getArguments(), ctx);
		DisplayUtils.display(ctx, ctrl, LOGGER, "***************************");
		
		/* 
		DISPLAY ' AFTER ROOT SEG GU CALL    '
		DISPLAY 'PCB STATU: ' PAUT-PCB-STATUS
		DISPLAY 'SEG NAME : ' PAUT-SEG-NAME */
		DisplayUtils.display(ctx, ctrl, LOGGER, "***************************");
		if (DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "GU CALL TO ROOT SEG SUCCESS");
			
			/* 
			ADD 2 TO PA-AUTH-DATE-9C
			ADD 2 TO PA-AUTH-TIME-9C */
			_3200InsertImsCall(ctx, ctrl);
			if (!(DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) && DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "II") != 0) {
				DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ROOT GU CALL FAIL:" , ctx.getPautbpcb().getPautPcbStatus());
				DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "KFB AREA IN CHILD:" , ctx.getPautbpcb().getPautKeyfb());
				_9999Abend(ctx, ctrl);
			} 
		}
	}

	/**
	 * Process operation _3200InsertImsCall.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3200InsertImsCall(final PaudblodContext ctx, final ExecutionController ctrl) {
		/* 
		DISPLAY 'IN 3200 INSERT CALL' */
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byReference(ctx.getFuncCodes().getFuncIsrtReference())
			.byReference(ctx.getPautbpcb())
			.byReference(ctx.getPendingAuthDetails())
			.byReference(ctx.getChildUnqualSsa())
			.getArguments(), ctx);
		if (DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "CHILD SEGMENT INSERTED SUCCESS");
		} 
		if (DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "II") == 0) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "CHILD SEGMENT ALREADY IN DB");
		} 
		if (!(DataUtils.isBlank(ctx.getPautbpcb().getPautPcbStatusReference())) && DataUtils.compare(ctx.getPautbpcb().getPautPcbStatusReference(), "II") != 0) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "INSERT CALL FAIL FOR CHILD:" , ctx.getPautbpcb().getPautPcbStatus());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "KFB AREA IN CHILD:" , ctx.getPautbpcb().getPautKeyfb());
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
	public void _4000FileClose(final PaudblodContext ctx, final ExecutionController ctrl) {
		SequentialFile infile1 = ctx.getInfile1Handler(ctrl.getExecutionContext()); 
		SequentialFile infile2 = ctx.getInfile2Handler(ctrl.getExecutionContext()); 
		DisplayUtils.display(ctx, ctrl, LOGGER, "CLOSING THE FILE");
		infile1.close();
		if (DataUtils.isBlank(ctx.getWsVariables().getWsInfil1StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsInfil1StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN CLOSING 1ST FILE:" , ctx.getWsVariables().getWsInfil1Status());
		}
		infile2.close();
		if (DataUtils.isBlank(ctx.getWsVariables().getWsInfil2StatusReference()) || DataUtils.compare(ctx.getWsVariables().getWsInfil2StatusReference(), "00") == 0) {
			
			/* 
			Do nothing */
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "ERROR IN CLOSING 2ND FILE:" , ctx.getWsVariables().getWsInfil2Status());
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
	public void _9999Abend(final PaudblodContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		DisplayUtils.display(ctx, ctrl, LOGGER, "IMS LOAD ABENDING ...");
		ctx.setReturnCode(16);
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		} 
		ctrl.stopProgram();
	}

}
