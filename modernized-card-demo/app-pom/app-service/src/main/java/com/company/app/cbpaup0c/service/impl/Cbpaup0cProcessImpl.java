
package com.company.app.cbpaup0c.service.impl;

import com.company.app.cbpaup0c.business.context.Cbpaup0cContext;
import com.company.app.cbpaup0c.service.Cbpaup0cProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.jhdb.model.SSABuilder;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.statements.InputDeviceHelper;
import com.netfective.bluage.gapwalk.runtime.tool.DisplayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class Cbpaup0cProcessImpl
 * 
 * Defines application services for Cbpaup0cProcess
 * @see Cbpaup0cProcess
 */
@Service("com.company.app.cbpaup0c.service.Cbpaup0cProcess")
@Lazy

public class Cbpaup0cProcessImpl implements Cbpaup0cProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(Cbpaup0cProcessImpl.class);


	/**
	 * Process operation mainPara.
	 * 
	 * PROGRAM-ID.CBPAUP0C.
	 *  AUTHOR.     AWS.
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void mainPara(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		ctx.getIoPcbMask().bind(ArgUtils.get(ctx, 0));
		ctx.getPgmPcbMask().bind(ArgUtils.get(ctx, 1));
		
		/* 
		*****************************************************************
		Program     : CBPAUP0C.CBL
		Application : CardDemo - Authorization Module
		Type        : BATCH COBOL IMS Program
		Function    : Delete Expired Pending Authoriation Messages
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
		----------------------------------------------------------------* */
		_1000Initialize(ctx, ctrl);
		_2000FindNextAuthSummary(ctx, ctrl);
		while (!(ctx.getWsVariables().isErrFlgOn() || ctx.getWsVariables().isEndOfAuthdb())) {
			_3000FindNextAuthDtl(ctx, ctrl);
			while (!(ctx.getWsVariables().isNoMoreAuths())) {
				_4000CheckIfExpired(ctx, ctrl);
				if (ctx.getWsVariables().isQualifiedForDelete()) {
					_5000DeleteAuthDtl(ctx, ctrl);
				} 
				_3000FindNextAuthDtl(ctx, ctrl);
			}
			if (ctx.getPendingAuthSummary().getPaApprovedAuthCnt() <= 0 && ctx.getPendingAuthSummary().getPaApprovedAuthCnt() <= 0) {
				_6000DeleteAuthSummary(ctx, ctrl);
			} 
			if (DataUtils.compareAlphInt(ctx.getWsVariables().getWsAuthSmryProcCntReference().getValue(String.class), ctx.getPrmInfo().getPChkpFreq()) > 0) {
				_9000TakeCheckpoint(ctx, ctrl);
				ctx.getWsVariables().setWsAuthSmryProcCnt(0);
			} 
			_2000FindNextAuthSummary(ctx, ctrl);
		}
		_9000TakeCheckpoint(ctx, ctrl);
		DisplayUtils.display(ctx, ctrl, LOGGER, " ");
		DisplayUtils.display(ctx, ctrl, LOGGER, "*-------------------------------------*");
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "# TOTAL SUMMARY READ  :" , ctx.getWsVariables().getWsNoSumryReadReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "# SUMMARY REC DELETED :" , ctx.getWsVariables().getWsNoSumryDeletedReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "# TOTAL DETAILS READ  :" , ctx.getWsVariables().getWsNoDtlReadReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "# DETAILS REC DELETED :" , ctx.getWsVariables().getWsNoDtlDeletedReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, "*-------------------------------------*");
		DisplayUtils.display(ctx, ctrl, LOGGER, " ");
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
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
	public void _1000Initialize(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		ctx.getWsVariables().setCurrentDate(NumberUtils.convert(DateHelper.getFormattedDate("yyMMdd")).intValue());
		ctx.getWsVariables().setCurrentYyddd(NumberUtils.convert(DateHelper.getFormattedDate("yyDDD")).intValue());
		InputDeviceHelper.writeInto(ctrl.getExecutionContext(), ctx, ctx.getPrmInfo());
		DisplayUtils.display(ctx, ctrl, LOGGER, "STARTING PROGRAM CBPAUP0C::");
		DisplayUtils.display(ctx, ctrl, LOGGER, "*-------------------------------------*");
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "CBPAUP0C PARM RECEIVED :" , DataUtils.toString(ctx.getPrmInfo().getBytes()));
		DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "TODAYS DATE            :" , ctx.getWsVariables().getCurrentYydddReference().getDisplayValue(String.class));
		DisplayUtils.display(ctx, ctrl, LOGGER, " ");
		if (DataUtils.isNumeric(ctx.getPrmInfo().getPExpiryDaysReference())) {
			ctx.getWsVariables().setWsExpiryDays(ctx.getPrmInfo().getPExpiryDays());
		} else {
			ctx.getWsVariables().setWsExpiryDays(5);
		}
		if (DataUtils.isBlank(ctx.getPrmInfo().getPChkpFreqReference()) || DataUtils.compare(ctx.getPrmInfo().getPChkpFreqReference(), "0") == 0 || DataUtils.isLowValue(ctx.getPrmInfo().getPChkpFreqReference())) {
			ctx.getPrmInfo().setPChkpFreq("5");
		} 
		if (DataUtils.isBlank(ctx.getPrmInfo().getPChkpDisFreqReference()) || DataUtils.compare(ctx.getPrmInfo().getPChkpDisFreqReference(), "0") == 0 || DataUtils.isLowValue(ctx.getPrmInfo().getPChkpDisFreqReference())) {
			ctx.getPrmInfo().setPChkpDisFreq("10");
		} 
		if (DataUtils.compare(ctx.getPrmInfo().getPDebugFlagReference(), "Y") != 0) {
			ctx.getPrmInfo().setPDebugFlag("N");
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
	public void _2000FindNextAuthSummary(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		if (ctx.getPrmInfo().isDebugOn()) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "DEBUG: AUTH SMRY READ : " , ctx.getWsVariables().getWsNoSumryReadReference().getDisplayValue(String.class));
		} 
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("GN  ")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthSummary())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTSUM0").segmentArea(ctx.getPendingAuthSummary()).build())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getDibMask().getDibstatReference(), "  ") == 0) {
			ctx.getWsVariables().setNotEndOfAuthdb(true);
			ctx.getWsVariables().setWsNoSumryRead(ctx.getWsVariables().getWsNoSumryRead() + 1);
			ctx.getWsVariables().setWsAuthSmryProcCnt(ctx.getWsVariables().getWsAuthSmryProcCnt() + 1);
			ctx.getWsVariables().setWsCurrAppId(ctx.getPendingAuthSummary().getPaAcctId());
		} else if (DataUtils.compare(ctx.getDibMask().getDibstatReference(), "GB") == 0) {
			ctx.getWsVariables().setEndOfAuthdb(true);
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "AUTH SUMMARY READ FAILED  :" , ctx.getDibMask().getDibstat());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "SUMMARY READ BEFORE ABEND :" , ctx.getWsVariables().getWsNoSumryReadReference().getDisplayValue(String.class));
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
	public void _3000FindNextAuthDtl(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		if (ctx.getPrmInfo().isDebugOn()) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "DEBUG: AUTH DTL READ : " , ctx.getWsVariables().getWsNoDtlReadReference().getDisplayValue(String.class));
		} 
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("GNP ")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthDetails())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTDTL1").segmentArea(ctx.getPendingAuthDetails()).build())
			.getArguments(), ctx);
		if (DataUtils.compare(ctx.getDibMask().getDibstatReference(), "  ") == 0) {
			ctx.getWsVariables().setMoreAuths(true);
			ctx.getWsVariables().setWsNoDtlRead(ctx.getWsVariables().getWsNoDtlRead() + 1);
		} else if (DataUtils.compare(ctx.getDibMask().getDibstatReference(), "GE") == 0 || DataUtils.compare(ctx.getDibMask().getDibstatReference(), "GB") == 0) {
			ctx.getWsVariables().setNoMoreAuths(true);
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "AUTH DETAIL READ FAILED  :" , ctx.getDibMask().getDibstat());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "SUMMARY AUTH APP ID      :" , ctx.getPendingAuthSummary().getPaAcctIdReference().getDisplayValue(String.class));
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "DETAIL READ BEFORE ABEND :" , ctx.getWsVariables().getWsNoDtlReadReference().getDisplayValue(String.class));
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _4000CheckIfExpired.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _4000CheckIfExpired(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		ctx.getWsVariables().setWsAuthDate(99999 - ctx.getPendingAuthDetails().getPaAuthDate9c());
		ctx.getWsVariables().setWsDayDiff(ctx.getWsVariables().getCurrentYyddd() - ctx.getWsVariables().getWsAuthDate());
		if (ctx.getWsVariables().getWsDayDiff() >= ctx.getWsVariables().getWsExpiryDays()) {
			ctx.getWsVariables().setQualifiedForDelete(true);
			if (DataUtils.compare(ctx.getPendingAuthDetails().getPaAuthRespCodeReference(), "00") == 0) {
				ctx.getPendingAuthSummary().setPaApprovedAuthCnt(ctx.getPendingAuthSummary().getPaApprovedAuthCnt() - 1);
				ctx.getPendingAuthSummary().setPaApprovedAuthAmt(ctx.getPendingAuthSummary().getPaApprovedAuthAmt().subtract(ctx.getPendingAuthDetails().getPaApprovedAmt()));
			} else {
				ctx.getPendingAuthSummary().setPaDeclinedAuthCnt(ctx.getPendingAuthSummary().getPaDeclinedAuthCnt() - 1);
				ctx.getPendingAuthSummary().setPaDeclinedAuthAmt(ctx.getPendingAuthSummary().getPaDeclinedAuthAmt().subtract(ctx.getPendingAuthDetails().getPaTransactionAmt()));
			}
		} else {
			ctx.getWsVariables().setNotQualifiedForDelete(true);
		}
	}

	/**
	 * Process operation _5000DeleteAuthDtl.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _5000DeleteAuthDtl(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		if (ctx.getPrmInfo().isDebugOn()) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "DEBUG: AUTH DTL DLET : " , ctx.getPendingAuthSummary().getPaAcctIdReference().getDisplayValue(String.class));
		} 
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("DLET")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthDetails())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTDTL1").build())
			.getArguments(), ctx);
		if (DataUtils.isBlank(ctx.getDibMask().getDibstatReference())) {
			ctx.getWsVariables().setWsNoDtlDeleted(ctx.getWsVariables().getWsNoDtlDeleted() + 1);
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "AUTH DETAIL DELETE FAILED :" , ctx.getDibMask().getDibstat());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "AUTH APP ID               :" , ctx.getPendingAuthSummary().getPaAcctIdReference().getDisplayValue(String.class));
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _6000DeleteAuthSummary.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _6000DeleteAuthSummary(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		if (ctx.getPrmInfo().isDebugOn()) {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "DEBUG: AUTH SMRY DLET : " , ctx.getPendingAuthSummary().getPaAcctIdReference().getDisplayValue(String.class));
		} 
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("DLET")
			.byReference(ctx.getDibMask())
			.byReference(ctx.getPendingAuthSummary())
			.byValue(ctx.getWsImsVariables().getPautPcbNum())
			.byValue(SSABuilder.newInstance().segmentName("PAUTSUM0").build())
			.getArguments(), ctx);
		if (DataUtils.isBlank(ctx.getDibMask().getDibstatReference())) {
			ctx.getWsVariables().setWsNoSumryDeleted(ctx.getWsVariables().getWsNoSumryDeleted() + 1);
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "AUTH SUMMARY DELETE FAILED :" , ctx.getDibMask().getDibstat());
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}" , "AUTH APP ID                :" , ctx.getPendingAuthSummary().getPaAcctIdReference().getDisplayValue(String.class));
			_9999Abend(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9000TakeCheckpoint.
	 * 
	 * ----------------------------------------------------------------*
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9000TakeCheckpoint(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		ctrl.callSubProgram("CBLTDLI", CallBuilder.newInstance()
			.byValue("1")
			.byValue("CHKP")
			.byReference(ctx.getDibMask())
			.byValue("WK-CHKPT-ID")
			.getArguments(), ctx);
		if (DataUtils.isBlank(ctx.getDibMask().getDibstatReference())) {
			ctx.getWsVariables().setWsNoChkp(ctx.getWsVariables().getWsNoChkp() + 1);
			if (DataUtils.compareAlphInt(ctx.getWsVariables().getWsNoChkpReference().getValue(String.class), ctx.getPrmInfo().getPChkpDisFreq()) >= 0) {
				ctx.getWsVariables().setWsNoChkp(0);
				DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}{}{}" , "CHKP SUCCESS: AUTH COUNT - " , ctx.getWsVariables().getWsNoSumryReadReference().getDisplayValue(String.class) , ", APP ID - " , ctx.getWsVariables().getWsCurrAppIdReference().getDisplayValue(String.class));
			} 
		} else {
			DisplayUtils.display(ctx, ctrl, LOGGER, "{}{}{}{}{}{}" , "CHKP FAILED: DIBSTAT - " , ctx.getDibMask().getDibstat() , ", REC COUNT - " , ctx.getWsVariables().getWsNoSumryReadReference().getDisplayValue(String.class) , ", APP ID - " , ctx.getWsVariables().getWsCurrAppIdReference().getDisplayValue(String.class));
			_9999Abend(ctx, ctrl);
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
	public void _9999Abend(final Cbpaup0cContext ctx, final ExecutionController ctrl) {
		/* 
		----------------------------------------------------------------* */
		DisplayUtils.display(ctx, ctrl, LOGGER, "CBPAUP0C ABENDING ...");
		ctx.setReturnCode(16);
		if (ctx.isMainProgram()) {
			ctrl.stopRunUnit();
		} 
		ctrl.stopProgram();
	}

}
