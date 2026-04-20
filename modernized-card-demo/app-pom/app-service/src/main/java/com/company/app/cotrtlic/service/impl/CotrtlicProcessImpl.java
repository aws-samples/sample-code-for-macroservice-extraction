
package com.company.app.cotrtlic.service.impl;

import com.company.app.cotrtlic.business.context.CotrtlicContext;
import com.company.app.cotrtlic.service.CotrtlicProcess;
import com.netfective.bluage.gapwalk.database.support.central.ESQLAttribute;
import com.netfective.bluage.gapwalk.database.support.central.SQLExecutorBuilder;
import com.netfective.bluage.gapwalk.database.support.central.SQLParameterBuilder;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.StringUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.jics.bms.ReceiveMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.bms.SendMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.bms.SendTextBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.ReturnBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.XCTLBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsSyncpointBuilder;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.statements.InspectBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import java.math.BigDecimal;
import java.sql.JDBCType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import static com.netfective.bluage.gapwalk.datasimplifier.metadata.CobolScaleAdapter.scale;

/**
 * Class CotrtlicProcessImpl
 * 
 * Defines application services for CotrtlicProcess
 * @see CotrtlicProcess
 */
@Service("com.company.app.cotrtlic.service.CotrtlicProcess")
@Lazy

public class CotrtlicProcessImpl implements CotrtlicProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(CotrtlicProcessImpl.class);


	/**
	 * Process operation _0000Main.
	 * 
	 * PROGRAM-ID.COTRTLIC.
	 *  DATE-WRITTEN.
	 *      Jan 2023.
	 *  DATE-COMPILED.
	 *      Today.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0000Main(final CotrtlicContext ctx, final ExecutionController ctrl) {
		_0000Main1(ctx, ctrl);
		ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsConstants().getLitThistranidReference());
		ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsConstants().getLitThispgmReference());
		ctx.getCarddemoCommarea().getCdemoLastMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
		ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
		ctx.getWsCommarea().getWsCommareaReference().setBytes(ctx.getCarddemoCommarea().getBytes());
		int idx = ctx.getCarddemoCommarea().getSize() + 1 - 1;
		int len = ctx.getWsThisProgcommarea().getSize();
		ctx.getWsCommarea().getWsCommareaReference().setBytes(ctx.getWsThisProgcommarea().getBytes(), idx, len);
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.withTransID(ctx.getWsConstants().getLitThistranid())
		.withCommarea(ctx.getWsCommarea().getWsCommareaReference())
		.withLength(ctx.getWsCommarea().getWsCommareaReference().getRecord().getSize())
		.execute()
		.handleException();
	}

	/**
	 * Process operation _0000Main1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0000Main1(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.setAttribute(ESQLAttribute.FOR_READ_ONLY)
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsStartKeyReference()).type(JDBCType.CHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditTypeFlagReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsTypeCdFilterReference()).type(JDBCType.CHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditTypeFlagReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditDescFlagReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsTypeDescFilterReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditDescFlagReference()))
			.execute("COTRTLIC_1");
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.setAttribute(ESQLAttribute.FOR_READ_ONLY)
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsStartKeyReference()).type(JDBCType.CHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditTypeFlagReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsTypeCdFilterReference()).type(JDBCType.CHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditTypeFlagReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditDescFlagReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsTypeDescFilterReference()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditDescFlagReference()))
			.execute("COTRTLIC_2");
		ctx.getDfheiblk().bind(ArgUtils.get(ctx, 0));
		ctx.getDfhcommarea().bind(ArgUtils.get(ctx, 1));
		
		/* 
		****************************************************************
		Program:     COTRTLIC.CBL                                     *
		Layer:       Business logic                                   *
		Function:    List Transaction Type for updates and deletes    *
		Demonstrates paging with cursors in Db2          *
		and Simple, select, delete and update use cases  *
		****************************************************************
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
		THE NUMBER OF COLUMNS DESCRIBED BY THIS DECLARATION IS 2       *
		****************************************************************
		****************************************************************
		Cursor Declarations
		****************************************************************
		****************************************************************
		Commarea manipulations
		****************************************************************
		Application Commmarea Copybook
		****************************************************************
		Communication area for CardDemo application programs
		****************************************************************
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
		****************************************************************
		Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:16:00 CDT */
		ctx.getCcWorkAreas().getCcWorkAreaReference().getField().initialize();
		ctx.getWsMiscStorage().getField().initialize();
		DataUtils.initialize(ctx.getWsCommarea().getWsCommareaReference());
		
		/* 
		****************************************************************
		Store our context
		**************************************************************** */
		ctx.getWsMiscStorage().getWsTranidReference().setValue(ctx.getWsConstants().getLitThistranidReference());
		
		/* 
		****************************************************************
		Ensure error message is cleared                               *
		**************************************************************** */
		ctx.getWsMiscStorage().setWsReturnMsgOff(true);
		
		/* 
		****************************************************************
		Retrieve passed data if  any. Initialize them if first run.
		**************************************************************** */
		if (ctx.getDfheiblk().getEibcalen() == 0) {
			ctx.getCarddemoCommarea().getField().initialize();
			ctx.getWsThisProgcommarea().getField().initialize();
			ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsConstants().getLitThistranidReference());
			ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsConstants().getLitThispgmReference());
			ctx.getCarddemoCommarea().setCdemoUsrtypAdmin(true);
			ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
			ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
			ctx.getCarddemoCommarea().getCdemoLastMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
			ctx.getWsThisProgcommarea().setCaFirstPage(true);
			ctx.getWsThisProgcommarea().setCaLastPageNotShown(true);
		} else {
			int len = ctx.getCarddemoCommarea().getSize();
			ctx.getCarddemoCommarea().setBytes(ctx.getDfhcommarea().getBytes(0, len));
			int idx = ctx.getCarddemoCommarea().getSize() + 1 - 1;
			int len1 = ctx.getWsThisProgcommarea().getSize();
			ctx.getWsThisProgcommarea().setBytes(ctx.getDfhcommarea().getBytes(idx, len1));
		}
		
		/* 
		****************************************************************
		Remap PFkeys as needed.
		Store the Mapped PF Key
		**************************************************************** */
		yyyyStorePfkey(ctx, ctrl);
		
		/* 
		****************************************************************
		If coming in from menu. Lets forget the past and start afresh *
		**************************************************************** */
		if ((ctx.getCarddemoCommarea().isCdemoPgmEnter() && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) != 0) || (ctx.getCcWorkAreas().isCcardAidPfk03() && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromTranidReference(), ctx.getWsConstants().getLitAddttranidReference()) == 0)) {
			ctx.getWsThisProgcommarea().getField().initialize();
			ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
			ctx.getCcWorkAreas().setCcardAidEnter(true);
			ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
			ctx.getWsThisProgcommarea().setCaFirstPage(true);
			ctx.getWsThisProgcommarea().setCaLastPageNotShown(true);
		} 
		
		/* 
		****************************************************************
		If something is present in commarea
		and the from program is this program itself,
		read and edit the inputs given
		**************************************************************** */
		if (ctx.getDfheiblk().getEibcalen() > 0 && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) == 0) {
			_1000ReceiveMap(ctx, ctrl);
		} 
		
		/* 
		****************************************************************
		Check the mapped key  to see if its valid at this point       *
		F3    - Exit
		Enter - List of cards for current start key
		F8    - Page down
		F7    - Page up
		**************************************************************** */
		ctx.getWsMiscStorage().setPfkInvalid(true);
		if (ctx.getCcWorkAreas().isCcardAidEnter() || ctx.getCcWorkAreas().isCcardAidPfk02() || ctx.getCcWorkAreas().isCcardAidPfk03() || ctx.getCcWorkAreas().isCcardAidPfk07() || ctx.getCcWorkAreas().isCcardAidPfk08() || (ctx.getCcWorkAreas().isCcardAidPfk10() && ctx.getWsThisProgcommarea().isCaDeleteRequested()) || (ctx.getCcWorkAreas().isCcardAidPfk10() && ctx.getWsThisProgcommarea().isCaUpdateRequested())) {
			ctx.getWsMiscStorage().setPfkValid(true);
		} 
		if (ctx.getWsMiscStorage().isPfkInvalid()) {
			ctx.getCcWorkAreas().setCcardAidEnter(true);
		} 
		
		/* 
		****************************************************************
		If the user pressed PF3 go back to main menu
		**************************************************************** */
		if (ctx.getCcWorkAreas().isCcardAidPfk03()) {
			if (DataUtils.isLowValue(ctx.getCarddemoCommarea().getCdemoFromTranidReference()) || DataUtils.isBlank(ctx.getCarddemoCommarea().getCdemoFromTranidReference()) || DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromTranidReference(), ctx.getWsConstants().getLitThistranidReference()) == 0) {
				ctx.getCarddemoCommarea().getCdemoToTranidReference().setValue(ctx.getWsConstants().getLitAdmintranidReference());
			} else {
				ctx.getCarddemoCommarea().getCdemoToTranidReference().setValue(ctx.getCarddemoCommarea().getCdemoFromTranidReference());
			}
			if (DataUtils.isLowValue(ctx.getCarddemoCommarea().getCdemoFromProgramReference()) || DataUtils.isBlank(ctx.getCarddemoCommarea().getCdemoFromProgramReference()) || DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) == 0) {
				ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getWsConstants().getLitAdminpgmReference());
			} else {
				ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getCarddemoCommarea().getCdemoFromProgramReference());
			}
			ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsConstants().getLitThistranidReference());
			ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsConstants().getLitThispgmReference());
			ctx.getCarddemoCommarea().setCdemoUsrtypAdmin(true);
			ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
			ctx.getCarddemoCommarea().getCdemoLastMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
			ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
			JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.commit()
			.execute()
			.handleException();
			XCTLBuilder.newInstance(ctx.getJicsEiblk(), ctx).withProgram(ctx.getCarddemoCommarea().getCdemoToProgramReference()).withNonParentCommarea(ctx.getCarddemoCommarea()).execute().handleException();
		} 
		
		/* 
		****************************************************************
		If the user pressed PF2 transfer to add screen
		**************************************************************** */
		if (ctx.getCcWorkAreas().isCcardAidPfk02() && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) == 0) {
			ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsConstants().getLitThistranidReference());
			ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsConstants().getLitThispgmReference());
			ctx.getCarddemoCommarea().setCdemoUsrtypUser(true);
			ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
			ctx.getCarddemoCommarea().getCdemoLastMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
			ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
			ctx.getCarddemoCommarea().getCdemoToProgramReference().setValue(ctx.getWsConstants().getLitAddtpgmReference());
			ctx.getCcWorkAreas().getCcardNextMapsetReference().setValue(ctx.getWsConstants().getLitAddtmapsetReference());
			ctx.getCcWorkAreas().getCcardNextMapReference().setValue(ctx.getWsConstants().getLitAddtmapReference());
			ctx.getWsMiscStorage().setWsExitMessage(true);
			
			/* 
			CALL MENU PROGRAM */
			ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
			XCTLBuilder.newInstance(ctx.getJicsEiblk(), ctx).withProgram(ctx.getWsConstants().getLitAddtpgmReference()).withNonParentCommarea(ctx.getCarddemoCommarea()).execute().handleException();
		} 
		
		/* 
		****************************************************************
		If the user did not press PF8, lets reset the last page flag
		**************************************************************** */
		if (ctx.getCcWorkAreas().isCcardAidPfk08()) {
			
			/* 
			Do nothing */
		} else {
			ctx.getWsThisProgcommarea().setCaLastPageNotShown(true);
		}
		
		/* 
		****************************************************************
		If the user pressed F10 to confirm delete
		But changed some criteria on screen. Treat it as ENTER
		**************************************************************** */
		if (ctx.getCcWorkAreas().isCcardAidPfk10()) {
			if ((ctx.getWsThisProgcommarea().isCaDeleteRequested() || ctx.getWsThisProgcommarea().isCaUpdateRequested()) && ctx.getWsMiscStorage().isFlgTypefilterChangedNo() && ctx.getWsMiscStorage().isFlgDescfilterChangedNo() && ctx.getWsMiscStorage().isFlgRowSelectionChangedNo()) {
				
				/* 
				Do nothing */
			} else {
				ctx.getCcWorkAreas().setCcardAidEnter(true);
			}
		} else {
			
			/* 
			Do nothing */
		}
		
		/* 
		****************************************************************
		Check Db2 connectivity. Quit if no Access.
		**************************************************************** */
		_9998PrimingQuery(ctx, ctrl);
		if (ctx.getWsMiscStorage().isWsDb2Error()) {
			sendLongText(ctx, ctrl);
			return;
		} else {
			
			/* 
			****************************************************************
			Now we decide what to do
			**************************************************************** */
			if (ctx.getWsMiscStorage().isInputError()) {
				
				/* 
				****************************************************************
				ASK FOR CORRECTIONS TO INPUTS
				**************************************************************** */
				ctx.getCcWorkAreas().getCcardErrorMsgReference().setValue(ctx.getWsMiscStorage().getWsReturnMsgReference());
				ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsConstants().getLitThispgmReference());
				ctx.getCarddemoCommarea().getCdemoLastMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
				ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
				ctx.getCcWorkAreas().getCcardNextProgReference().setValue(ctx.getWsConstants().getLitThispgmReference());
				ctx.getCcWorkAreas().getCcardNextMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
				ctx.getCcWorkAreas().getCcardNextMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				if (!(ctx.getWsMiscStorage().isFlgTypefilterNotOk()) && !(ctx.getWsMiscStorage().isFlgDescfilterNotOk())) {
					_8000ReadForward(ctx, ctrl);
				} 
				_2000SendMap(ctx, ctrl);
				return;
			} else if ((ctx.getCcWorkAreas().isCcardAidPfk07() && ctx.getWsThisProgcommarea().isCaFirstPage()) || (ctx.getCcWorkAreas().isCcardAidPfk07() && ctx.getWsThisProgcommarea().isCaFirstPage())) {
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				_8000ReadForward(ctx, ctrl);
				_2000SendMap(ctx, ctrl);
				return;
			} else if (ctx.getCcWorkAreas().isCcardAidPfk03() || (ctx.getCarddemoCommarea().isCdemoPgmReenter() && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) != 0)) {
				ctx.getCarddemoCommarea().getField().initialize();
				ctx.getWsThisProgcommarea().getField().initialize();
				ctx.getWsMiscStorage().getField().initialize();
				ctx.getCarddemoCommarea().getCdemoFromTranidReference().setValue(ctx.getWsConstants().getLitThistranidReference());
				ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsConstants().getLitThispgmReference());
				ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
				ctx.getCarddemoCommarea().getCdemoLastMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
				ctx.getCarddemoCommarea().setCdemoUsrtypAdmin(true);
				ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
				ctx.getWsThisProgcommarea().setCaFirstPage(true);
				ctx.getWsThisProgcommarea().setCaLastPageNotShown(true);
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				_8000ReadForward(ctx, ctrl);
				_2000SendMap(ctx, ctrl);
				return;
			} else if (ctx.getCcWorkAreas().isCcardAidPfk08() && ctx.getWsThisProgcommarea().isCaNextPageExists()) {
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaLastTrCodeReference());
				ctx.getWsThisProgcommarea().setWsCaScreenNum(ctx.getWsThisProgcommarea().getWsCaScreenNum() + 1);
				_8000ReadForward(ctx, ctrl);
				DataUtils.initialize(ctx.getWsMiscStorage().getWsEditSelectFlagsReference());
				_2000SendMap(ctx, ctrl);
				return;
			} else if (ctx.getCcWorkAreas().isCcardAidPfk07() && !(ctx.getWsThisProgcommarea().isCaFirstPage())) {
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				ctx.getWsThisProgcommarea().setWsCaScreenNum(ctx.getWsThisProgcommarea().getWsCaScreenNum() - 1);
				_8100ReadBackwards(ctx, ctrl);
				DataUtils.initialize(ctx.getWsMiscStorage().getWsEditSelectFlagsReference());
				_2000SendMap(ctx, ctrl);
				return;
			} else if (ctx.getCcWorkAreas().isCcardAidEnter() && ctx.getWsMiscStorage().getWsDeletesRequested() > 0 && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) == 0) {
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				if (!(ctx.getWsMiscStorage().isFlgTypefilterNotOk()) && !(ctx.getWsMiscStorage().isFlgDescfilterNotOk())) {
					_8000ReadForward(ctx, ctrl);
				} 
				_2000SendMap(ctx, ctrl);
				return;
			} else if (ctx.getCcWorkAreas().isCcardAidPfk10() && ctx.getWsMiscStorage().getWsDeletesRequested() > 0 && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) == 0) {
				_9300DeleteRecord(ctx, ctrl);
				if (ctx.getWsThisProgcommarea().isCaDeleteSucceeded()) {
					ctx.getWsMiscStorage().setFlgDeletedYes(true);
				} else {
					ctx.getWsMiscStorage().setFlgDeletedNo(true);
				}
				_2000SendMap(ctx, ctrl);
				if (ctx.getWsMiscStorage().isFlgDeletedYes()) {
					ctx.getCarddemoCommarea().getField().initialize();
					ctx.getWsThisProgcommarea().getField().initialize();
					ctx.getWsMiscStorage().getField().initialize();
					ctx.getCarddemoCommarea().setCdemoPgmEnter(true);
					ctx.getWsThisProgcommarea().setCaFirstPage(true);
					ctx.getWsThisProgcommarea().setCaLastPageNotShown(true);
				} 
				return;
			} else if (ctx.getCcWorkAreas().isCcardAidEnter() && ctx.getWsMiscStorage().getWsUpdatesRequested() > 0 && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) == 0) {
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				if (!(ctx.getWsMiscStorage().isFlgTypefilterNotOk()) && !(ctx.getWsMiscStorage().isFlgDescfilterNotOk())) {
					_8000ReadForward(ctx, ctrl);
				} 
				_2000SendMap(ctx, ctrl);
				return;
			} else if (ctx.getCcWorkAreas().isCcardAidPfk10() && ctx.getWsMiscStorage().getWsUpdatesRequested() > 0 && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitThispgmReference()) == 0) {
				_9200UpdateRecord(ctx, ctrl);
				if (ctx.getWsThisProgcommarea().isCaUpdateSucceeded()) {
					ctx.getWsMiscStorage().setFlgUpdateCompleted(true);
				} 
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				_8000ReadForward(ctx, ctrl);
				_2000SendMap(ctx, ctrl);
				
				/* 
				If we had an error setup error message to display and return
				**************************************************************** */
				if (ctx.getWsMiscStorage().isInputError()) {
					ctx.getCcWorkAreas().getCcardErrorMsgReference().setValue(ctx.getWsMiscStorage().getWsReturnMsgReference());
					ctx.getCarddemoCommarea().getCdemoFromProgramReference().setValue(ctx.getWsConstants().getLitThispgmReference());
					ctx.getCarddemoCommarea().getCdemoLastMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
					ctx.getCarddemoCommarea().getCdemoLastMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
					ctx.getCcWorkAreas().getCcardNextProgReference().setValue(ctx.getWsConstants().getLitThispgmReference());
					ctx.getCcWorkAreas().getCcardNextMapsetReference().setValue(ctx.getWsConstants().getLitThismapsetReference());
					ctx.getCcWorkAreas().getCcardNextMapReference().setValue(ctx.getWsConstants().getLitThismapReference());
					return;
				} else {
					ctx.getCcWorkAreas().getCcardNextProgReference().setValue(ctx.getWsConstants().getLitThispgmReference());
				}
			} else {
				
				/* 
				**************************************************************** */
				ctx.getWsMiscStorage().getWsStartKeyReference().setValue(ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference());
				_8000ReadForward(ctx, ctrl);
				_2000SendMap(ctx, ctrl);
				return;
			}
		}
	}

	/**
	 * Process operation _1000ReceiveMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1000ReceiveMap(final CotrtlicContext ctx, final ExecutionController ctrl) {
		_1100ReceiveScreen(ctx, ctrl);
		_1200EditInputs(ctx, ctrl);
	}

	/**
	 * Process operation _1100ReceiveScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1100ReceiveScreen(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ReceiveMapBuilder.newInstance(ctx.getJicsEiblk(), ctrl.getExecutionContext(), ctx)
		.withMap(ctx.getWsConstants().getLitThismapReference())
		.withMapset(ctx.getWsConstants().getLitThismapsetReference())
		.into(ctx.getGroup1().getCtrtliaiReference())
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsMiscStorage().setWsRespCd(ctx.getDfheiblk().getEibresp());
		ctx.getWsMiscStorage().getWsInTypeCdReference().setValue(ctx.getGroup1().getTrtypeiReference());
		ctx.getWsMiscStorage().getWsInTypeDescReference().setValue(ctx.getGroup1().getTrdesciReference());
		ctx.getWsMiscStorage().setI(1);
		while (ctx.getWsMiscStorage().getI() <= ctx.getWsConstants().getWsMaxScreenLines()) {
			ctx.getWsMiscStorage().setItemFromWsEditSelect(ctx.getGroup1().getItemFromTrtseli(ctx.getWsMiscStorage().getI() - 1),ctx.getWsMiscStorage().getI() - 1);
			ctx.getWsMiscStorage().getItemFromWsRowTrCodeInReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getGroup1().getItemFromTrttypiReference(ctx.getWsMiscStorage().getI() - 1));
			ctx.getWsMiscStorage().getItemFromWsRowTrDescInReference(ctx.getWsMiscStorage().getI() - 1).setBytes(Record.LOW_VALUES);
			if (DataUtils.compare(ctx.getGroup1().getItemFromTrtypdiReference(ctx.getWsMiscStorage().getI() - 1), ctx.getWsConstants().getLitAsteriskReference()) == 0 || DataUtils.isBlank(ctx.getGroup1().getItemFromTrtypdiReference(ctx.getWsMiscStorage().getI() - 1))) {
				
				/* 
				Do nothing */
			} else {
				ctx.getWsMiscStorage().setItemFromWsRowTrDescIn(ctx.getGroup1().getItemFromTrtypdi(ctx.getWsMiscStorage().getI() - 1).trim(),ctx.getWsMiscStorage().getI() - 1);
			}
			ctx.getWsMiscStorage().setI(ctx.getWsMiscStorage().getI() + 1);
		}
	}

	/**
	 * Process operation _1200EditInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1200EditInputs(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setInputOk(true);
		ctx.getWsMiscStorage().setFlgProtectSelectRowsNo(true);
		_1210EditArray(ctx, ctrl);
		_1230EditDesc(ctx, ctrl);
		_1220EditTypecd(ctx, ctrl);
		_1290CrossEdits(ctx, ctrl);
	}

	/**
	 * Process operation _1210EditArray.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1210EditArray(final CotrtlicContext ctx, final ExecutionController ctrl) {
		DataUtils.setToZeroes(ctx.getWsMiscStorage().getWsActionsRequestedReference());
		DataUtils.setToZeroes(ctx.getWsMiscStorage().getWsNoActionsSelectedReference());
		DataUtils.setToZeroes(ctx.getWsMiscStorage().getWsDeletesRequestedReference());
		DataUtils.setToZeroes(ctx.getWsMiscStorage().getWsUpdatesRequestedReference());
		DataUtils.setToZeroes(ctx.getWsMiscStorage().getWsValidActionsSelectedReference());
		if (ctx.getWsMiscStorage().isFlgTypefilterChangedYes() || ctx.getWsMiscStorage().isFlgDescfilterChangedYes()) {
			DataUtils.initialize(ctx.getWsMiscStorage().getWsEditSelectFlagsReference());
			return;
		} else {
			InspectBuilder.newInstance(ctx.getWsMiscStorage().getWsEditSelectFlagsReference())
				.countInto(ctx.getWsMiscStorage().getWsNoActionsSelectedReference())
				.all(DataUtils.getBytes(" "),Record.LOW_VALUES)
				.countInto(ctx.getWsMiscStorage().getWsDeletesRequestedReference())
				.all(ctx.getWsConstants().getLitDeleteFlagReference())
				.countInto(ctx.getWsMiscStorage().getWsUpdatesRequestedReference())
				.all(ctx.getWsConstants().getLitUpdateFlagReference())
				.apply();
			ctx.getWsMiscStorage().setWsActionsRequested(ctx.getWsConstants().getWsMaxScreenLines() - ctx.getWsMiscStorage().getWsNoActionsSelected());
			ctx.getWsMiscStorage().setWsValidActionsSelected(ctx.getWsMiscStorage().getWsDeletesRequested() + ctx.getWsMiscStorage().getWsUpdatesRequested());
			DataUtils.setToZeroes(ctx.getWsMiscStorage().getISelectedReference());
			ctx.getWsMiscStorage().setFlgBadActionsSelectedNo(true);
			ctx.getWsMiscStorage().getIReference().setValue(ctx.getWsConstants().getWsMaxScreenLinesReference());
			while (ctx.getWsMiscStorage().getI() != 0) {
				if (ctx.getWsMiscStorage().isItemFromSelectOk(ctx.getWsMiscStorage().getI() - 1)) {
					ctx.getWsMiscStorage().getISelectedReference().setValue(ctx.getWsMiscStorage().getIReference());
					if (ctx.getWsMiscStorage().isWsMorethan1action()) {
						ctx.getWsMiscStorage().setItemFromWsRowTrtselectError("1",ctx.getWsMiscStorage().getI() - 1);
						ctx.getWsMiscStorage().setFlgBadActionsSelectedYes(true);
					} 
					if (ctx.getWsMiscStorage().isItemFromUpdateRequestedOn(ctx.getWsMiscStorage().getI() - 1)) {
						_1211EditArrayDesc(ctx, ctrl);
					} 
				} else if (ctx.getWsMiscStorage().isItemFromSelectBlank(ctx.getWsMiscStorage().getI() - 1)) {
					
					/* 
					Do nothing */
				} else {
					ctx.getWsMiscStorage().setInputError(true);
					ctx.getWsMiscStorage().setItemFromWsRowTrtselectError("1",ctx.getWsMiscStorage().getI() - 1);
					ctx.getWsMiscStorage().setFlgBadActionsSelectedYes(true);
					ctx.getWsMiscStorage().setWsMesgInvalidActionCode(true);
				}
				ctx.getWsMiscStorage().setI(ctx.getWsMiscStorage().getI() + -1);
			}
			if (ctx.getWsMiscStorage().getISelected() == ctx.getWsThisProgcommarea().getWsCaRowSelected()) {
				ctx.getWsMiscStorage().setFlgRowSelectionChangedNo(true);
			} else {
				ctx.getWsMiscStorage().setFlgRowSelectionChangedYes(true);
				ctx.getWsThisProgcommarea().getWsCaRowSelectedReference().setValue(ctx.getWsMiscStorage().getISelectedReference());
			}
			if (ctx.getWsMiscStorage().isWsMorethan1action()) {
				ctx.getWsMiscStorage().setInputError(true);
				ctx.getWsMiscStorage().setWsMesgMoreThan1Action(true);
			} 
			return;
		}
	}

	/**
	 * Process operation _1211EditArrayDesc.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1211EditArrayDesc(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setNoChangesFound(true);
		if (DataUtils.compare(StringUtils.upperCase(ctx.getWsMiscStorage().getItemFromWsRowTrDescIn(ctx.getWsMiscStorage().getI() - 1).trim()), StringUtils.upperCase(ctx.getWsThisProgcommarea().getItemFromWsCaRowTrDescOut(ctx.getWsMiscStorage().getI() - 1).trim())) == 0 && ctx.getWsMiscStorage().getItemFromWsRowTrDescIn(ctx.getWsMiscStorage().getI() - 1).trim().length() == ctx.getWsThisProgcommarea().getItemFromWsCaRowTrDescOut(ctx.getWsMiscStorage().getI() - 1).trim().length()) {
			ctx.getWsMiscStorage().setWsMesgNoChangesDetected(true);
			return;
		} else {
			ctx.getWsMiscStorage().setChangesHaveOccurred(true);
			ctx.getWsMiscStorage().setFlgRowDescriptionNotOk(true);
			
			/* 
			****************************************************************
			Edit Description
			**************************************************************** */
			ctx.getWsMiscStorage().setWsEditVariableName("Transaction Desc");
			ctx.getWsMiscStorage().setWsEditAlphanumOnly(ctx.getWsMiscStorage().getItemFromWsRowTrDescIn(ctx.getWsMiscStorage().getI() - 1));
			ctx.getWsMiscStorage().setWsEditAlphanumLength(50);
			_1240EditAlphanumReqd(ctx, ctrl);
			ctx.getWsMiscStorage().getWsArrayDescriptionFlgsReference().setValue(ctx.getWsMiscStorage().getWsEditAlphanumOnlyFlagsReference());
		}
	}

	/**
	 * Process operation _1220EditTypecd.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1220EditTypecd(final CotrtlicContext ctx, final ExecutionController ctrl) {
		_1220EditTypecd1(ctx, ctrl);
		if ((DataUtils.compare(ctx.getWsMiscStorage().getWsInTypeCdReference(), ctx.getWsThisProgcommarea().getWsCaTypeCdReference()) == 0 || ctx.getWsMiscStorage().isFlgTypefilterBlank()) && (DataUtils.isZero(ctx.getWsThisProgcommarea().getWsCaTypeCdReference()) || DataUtils.isLowValue(ctx.getWsThisProgcommarea().getWsCaTypeCdReference()) || DataUtils.isBlank(ctx.getWsThisProgcommarea().getWsCaTypeCdReference()))) {
			ctx.getWsMiscStorage().setFlgTypefilterChangedNo(true);
		} else {
			ctx.getWsThisProgcommarea().getWsCaPagingVariablesReference().getField().initialize();
			ctx.getWsThisProgcommarea().getWsCaTypeCdReference().setValue(ctx.getWsMiscStorage().getWsInTypeCdReference());
			ctx.getWsMiscStorage().setFlgTypefilterChangedYes(true);
		}
	}

	/**
	 * Process operation _1220EditTypecd1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1220EditTypecd1(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setFlgTypefilterBlank(true);
		
		/* 
		Not supplied */
		if (DataUtils.isLowValue(ctx.getWsMiscStorage().getWsInTypeCdReference()) || DataUtils.isBlank(ctx.getWsMiscStorage().getWsInTypeCdReference()) || DataUtils.isZero(ctx.getWsMiscStorage().getWsInTypeCdReference())) {
			ctx.getWsMiscStorage().setFlgTypefilterBlank(true);
			DataUtils.setToZeroes(ctx.getWsMiscStorage().getWsTypeCdFilterReference());
			return;
		} else {
			
			/* 
			Not numeric
			Not 2 characters */
			if (!(DataUtils.isNumeric(ctx.getWsMiscStorage().getWsInTypeCdReference()))) {
				ctx.getWsMiscStorage().setInputError(true);
				ctx.getWsMiscStorage().setFlgTypefilterNotOk(true);
				ctx.getWsMiscStorage().setFlgProtectSelectRowsYes(true);
				ctx.getWsMiscStorage().setWsReturnMsg("TYPE CODE FILTER,IF SUPPLIED MUST BE A 2 DIGIT NUMBER");
				return;
			} else {
				ctx.getWsMiscStorage().getWsTypeCdFilterReference().setValue(ctx.getWsMiscStorage().getWsInTypeCdReference());
				ctx.getWsMiscStorage().setFlgTypefilterIsvalid(true);
				return;
			}
		}
	}

	/**
	 * Process operation _1230EditDesc.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1230EditDesc(final CotrtlicContext ctx, final ExecutionController ctrl) {
		_1230EditDesc1(ctx, ctrl);
		if ((DataUtils.compare(ctx.getWsMiscStorage().getWsInTypeDescReference(), ctx.getWsThisProgcommarea().getWsCaTypeDescReference()) == 0 || ctx.getWsMiscStorage().isFlgDescfilterBlank()) && (DataUtils.isLowValue(ctx.getWsThisProgcommarea().getWsCaTypeDescReference()) || DataUtils.isBlank(ctx.getWsThisProgcommarea().getWsCaTypeDescReference()))) {
			ctx.getWsMiscStorage().setFlgDescfilterChangedNo(true);
		} else {
			ctx.getWsThisProgcommarea().getWsCaPagingVariablesReference().getField().initialize();
			ctx.getWsThisProgcommarea().getWsCaTypeDescReference().setValue(ctx.getWsMiscStorage().getWsInTypeDescReference());
			ctx.getWsMiscStorage().setFlgDescfilterChangedYes(true);
		}
	}

	/**
	 * Process operation _1230EditDesc1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1230EditDesc1(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setFlgDescfilterBlank(true);
		
		/* 
		Not supplied */
		if (DataUtils.isLowValue(ctx.getWsMiscStorage().getWsInTypeDescReference()) || DataUtils.isBlank(ctx.getWsMiscStorage().getWsInTypeDescReference())) {
			ctx.getWsMiscStorage().setFlgDescfilterBlank(true);
			return;
		} else {
			ctx.getWsMiscStorage().setFlgDescfilterIsvalid(true);
			if (ctx.getWsMiscStorage().isFlgDescfilterIsvalid()) {
				StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsTypeDescFilterReference())
					.addDelimitedBySize("%")
					.addDelimitedBySize(ctx.getWsMiscStorage().getWsInTypeDesc().trim())
					.addDelimitedBySize("%")
					.end();
			} 
		}
	}

	/**
	 * Process operation _1240EditAlphanumReqd.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1240EditAlphanumReqd(final CotrtlicContext ctx, final ExecutionController ctrl) {
		/* 
		Initialize */
		ctx.getWsMiscStorage().setFlgAlphnanumNotOk(true);
		
		/* 
		Not supplied */
		int len = ctx.getWsMiscStorage().getWsEditAlphanumLength();
		int len1 = ctx.getWsMiscStorage().getWsEditAlphanumLength();
		int len2 = ctx.getWsMiscStorage().getWsEditAlphanumLength();
		if (DataUtils.isLowValue(ctx.getWsMiscStorage().getWsEditAlphanumOnlyReference().getBytes(0, len)) || DataUtils.isBlank(ctx.getWsMiscStorage().getWsEditAlphanumOnlyReference().getBytes(0, len1)) || DataUtils.toString(ctx.getWsMiscStorage().getWsEditAlphanumOnlyReference().getBytes(0, len2)).trim().length() == 0) {
			ctx.getWsMiscStorage().setInputError(true);
			ctx.getWsMiscStorage().setFlgAlphnanumBlank(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
					.addDelimitedBySize(ctx.getWsMiscStorage().getWsEditVariableName().trim())
					.addDelimitedBySize(" must be supplied.")
					.end();
			} 
			return;
		} else {
			
			/* 
			Only Alphabets,numbers and space allowed */
			ctx.getLitAllAlphanumFrom().getLitAllAlphanumFromReference().setBytes(ctx.getWsConstants().getLitAllAlphanumFromXReference().getBytes());
			InspectBuilder.newInstance(ctx.getWsMiscStorage().getWsEditAlphanumOnlyReference(), 0, ctx.getWsMiscStorage().getWsEditAlphanumLength())
				.convert(ctx.getLitAllAlphanumFrom().getLitAllAlphanumFromReference())
				.to(ctx.getLitAlphanumSpacesTo().getLitAlphanumSpacesToReference())
				.apply();
			int len3 = ctx.getWsMiscStorage().getWsEditAlphanumLength();
			if (DataUtils.toString(ctx.getWsMiscStorage().getWsEditAlphanumOnlyReference().getBytes(0, len3)).trim().length() == 0) {
				
				/* 
				Do nothing */
				ctx.getWsMiscStorage().setFlgAlphnanumIsvalid(true);
			} else {
				ctx.getWsMiscStorage().setInputError(true);
				ctx.getWsMiscStorage().setFlgAlphnanumNotOk(true);
				if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
					StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
						.addDelimitedBySize(ctx.getWsMiscStorage().getWsEditVariableName().trim())
						.addDelimitedBySize(" can have numbers or alphabets only.")
						.end();
				} 
				return;
			}
		}
	}

	/**
	 * Process operation _1290CrossEdits.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1290CrossEdits(final CotrtlicContext ctx, final ExecutionController ctrl) {
		if (ctx.getWsMiscStorage().isFlgTypefilterIsvalid() || ctx.getWsMiscStorage().isFlgDescfilterIsvalid()) {
			
			/* 
			Do nothing */
			_9100CheckFilters(ctx, ctrl);
			if (ctx.getWsMiscStorage().getWsRecordsCount() == 0) {
				ctx.getWsMiscStorage().setInputError(true);
				if (ctx.getWsMiscStorage().isFlgTypefilterIsvalid()) {
					ctx.getWsMiscStorage().setFlgTypefilterNotOk(true);
				} 
				if (ctx.getWsMiscStorage().isFlgDescfilterIsvalid()) {
					ctx.getWsMiscStorage().setFlgDescfilterNotOk(true);
				} 
				ctx.getWsMiscStorage().setFlgProtectSelectRowsYes(true);
				ctx.getWsMiscStorage().setWsReturnMsg("No Records found for these filter conditions");
				return;
			} else {
				return;
			}
		} else {
			return;
		}
	}

	/**
	 * Process operation _2000SendMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2000SendMap(final CotrtlicContext ctx, final ExecutionController ctrl) {
		_2100ScreenInit(ctx, ctrl);
		_2200SetupArrayAttribs(ctx, ctrl);
		_2300ScreenArrayInit(ctx, ctrl);
		_2400SetupScreenAttrs(ctx, ctrl);
		_2500SetupMessage(ctx, ctrl);
		_2600SendScreen(ctx, ctrl);
	}

	/**
	 * Process operation _2100ScreenInit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2100ScreenInit(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getGroup1().getCtrtliaoReference().setBytes(Record.LOW_VALUES);
		ctx.getWsDateTime().getWsCurdateDataReference().setBytes(DataUtils.getBytes(DateHelper.getFormattedDate("yyyyMMddHHmmssSSZZZ")));
		ctx.getGroup1().getTitle01oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle01Reference());
		ctx.getGroup1().getTitle02oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle02Reference());
		ctx.getGroup1().getTrnnameoReference().setValue(ctx.getWsConstants().getLitThistranidReference());
		ctx.getGroup1().getPgmnameoReference().setValue(ctx.getWsConstants().getLitThispgmReference());
		ctx.getWsDateTime().getWsCurdateDataReference().setBytes(DataUtils.getBytes(DateHelper.getFormattedDate("yyyyMMddHHmmssSSZZZ")));
		ctx.getWsDateTime().setWsCurdateMm(ctx.getWsDateTime().getWsCurdateMonth());
		ctx.getWsDateTime().setWsCurdateDd(ctx.getWsDateTime().getWsCurdateDay());
		ctx.getWsDateTime().setWsCurdateYy(NumberUtils.convert(ctx.getWsDateTime().getWsCurdateYearReference().getBytes(2, 2)).intValue());
		ctx.getGroup1().getCurdateoReference().setBytes(ctx.getWsDateTime().getWsCurdateMmDdYyReference().getBytes());
		ctx.getWsDateTime().setWsCurtimeHh(ctx.getWsDateTime().getWsCurtimeHours());
		ctx.getWsDateTime().setWsCurtimeMm(ctx.getWsDateTime().getWsCurtimeMinute());
		ctx.getWsDateTime().setWsCurtimeSs(ctx.getWsDateTime().getWsCurtimeSecond());
		ctx.getGroup1().getCurtimeoReference().setBytes(ctx.getWsDateTime().getWsCurtimeHhMmSsReference().getBytes());
		
		/* 
		PAGE NUMBER */
		ctx.getGroup1().setPagenoo(ctx.getWsThisProgcommarea().getWsCaScreenNumReference().getValue(String.class));
		ctx.getWsMiscStorage().setWsNoInfoMessage(true);
		ctx.getGroup1().getInfomsgoReference().setValue(ctx.getWsMiscStorage().getWsInfoMsgReference());
		ctx.getGroup1().getInfomsgcReference().setValue(ctx.getDfhbmsca().getDfhbmdarReference());
	}

	/**
	 * Process operation _2200SetupArrayAttribs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2200SetupArrayAttribs(final CotrtlicContext ctx, final ExecutionController ctrl) {
		/* 
		REPLACE BMS GENERATED MAP WITH PROVIDED COPYBOOK
		AND CLEAN UP REPETITIVE CODE !! */
		ctx.getWsMiscStorage().getIReference().setValue(ctx.getWsConstants().getWsMaxScreenLinesReference());
		while (ctx.getWsMiscStorage().getI() != 0) {
			ctx.getGroup1().getItemFromTrtypdaReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhbmprfReference());
			if (DataUtils.isLowValue(ctx.getWsThisProgcommarea().getItemFromWsCaEachRowOutReference(ctx.getWsMiscStorage().getI() - 1)) || ctx.getWsMiscStorage().isFlgProtectSelectRowsYes()) {
				ctx.getGroup1().getItemFromTrtselaReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhbmproReference());
			} else {
				if (DataUtils.compare("1", ctx.getWsMiscStorage().getItemFromWsRowTrtselectErrorReference(ctx.getWsMiscStorage().getI() - 1)) == 0) {
					ctx.getGroup1().getItemFromTrtselcReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhredReference());
					ctx.getGroup1().setItemFromTrtsell(-1,ctx.getWsMiscStorage().getI() - 1);
				} 
				if (ctx.getWsMiscStorage().isItemFromDeleteRequestedOn(ctx.getWsMiscStorage().getI() - 1) && ctx.getWsMiscStorage().isWsOnly1ValidAction() && ctx.getWsMiscStorage().isFlgBadActionsSelectedNo()) {
					ctx.getGroup1().getItemFromTrttypcReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhneutrReference());
					ctx.getGroup1().getItemFromTrtypdcReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhneutrReference());
					ctx.getGroup1().setItemFromTrtsell(-1,ctx.getWsMiscStorage().getI() - 1);
				} 
				if (ctx.getWsMiscStorage().isItemFromUpdateRequestedOn(ctx.getWsMiscStorage().getI() - 1) && ctx.getWsMiscStorage().isWsOnly1ValidAction() && ctx.getWsMiscStorage().isFlgBadActionsSelectedNo()) {
					ctx.getGroup1().getItemFromTrttypcReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhneutrReference());
					if (ctx.getWsMiscStorage().isFlgUpdateCompleted()) {
						ctx.getGroup1().setItemFromTrtsell(-1,ctx.getWsMiscStorage().getI() - 1);
						ctx.getGroup1().getItemFromTrtypdcReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhneutrReference());
					} else {
						ctx.getGroup1().setItemFromTrtypdl(-1,ctx.getWsMiscStorage().getI() - 1);
						ctx.getGroup1().getItemFromTrtypdaReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhbmfseReference());
						if (!(ctx.getWsMiscStorage().isFlgRowDescriptionIsvalid())) {
							ctx.getGroup1().getItemFromTrtypdcReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhredReference());
						} 
					}
				} 
				ctx.getGroup1().getItemFromTrtselaReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getDfhbmsca().getDfhbmfseReference());
			}
			ctx.getWsMiscStorage().setI(ctx.getWsMiscStorage().getI() + -1);
		}
	}

	/**
	 * Process operation _2300ScreenArrayInit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2300ScreenArrayInit(final CotrtlicContext ctx, final ExecutionController ctrl) {
		/* 
		USING REDEFINES TO AVOID UP REPETITIVE CODE !! */
		ctx.getWsMiscStorage().setI(1);
		while (ctx.getWsMiscStorage().getI() <= ctx.getWsConstants().getWsMaxScreenLines()) {
			if (DataUtils.isLowValue(ctx.getWsThisProgcommarea().getItemFromWsCaEachRowOutReference(ctx.getWsMiscStorage().getI() - 1))) {
				
				/* 
				Do nothing */
			} else {
				if (ctx.getWsMiscStorage().isItemFromDeleteRequestedOn(ctx.getWsMiscStorage().getI() - 1) && ctx.getWsMiscStorage().isWsOnly1ValidAction() && ctx.getWsMiscStorage().isFlgBadActionsSelectedNo()) {
					if (ctx.getWsMiscStorage().isFlgDeletedYes()) {
						ctx.getWsMiscStorage().setItemFromSelectBlank(true,ctx.getWsMiscStorage().getI() - 1);
					} else {
						ctx.getWsThisProgcommarea().setCaDeleteRequested(true);
					}
				} 
				
				/* 
				Type code */
				ctx.getGroup1().getItemFromTrttypoReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getWsThisProgcommarea().getItemFromWsCaRowTrCodeOutReference(ctx.getWsMiscStorage().getI() - 1));
				
				/* 
				Type Description */
				if (ctx.getWsMiscStorage().isItemFromUpdateRequestedOn(ctx.getWsMiscStorage().getI() - 1) && ctx.getWsMiscStorage().isWsOnly1ValidAction() && ctx.getWsMiscStorage().isFlgBadActionsSelectedNo()) {
					if (ctx.getWsMiscStorage().isFlgUpdateCompleted()) {
						ctx.getWsMiscStorage().setItemFromSelectBlank(true,ctx.getWsMiscStorage().getI() - 1);
					} else {
						ctx.getWsThisProgcommarea().setCaUpdateRequested(true);
					}
					if (ctx.getWsMiscStorage().isChangesHaveOccurred()) {
						if (ctx.getWsMiscStorage().isFlgRowDescriptionBlank()) {
							ctx.getGroup1().setItemFromTrtypdo(ctx.getWsConstants().getLitAsterisk(),ctx.getWsMiscStorage().getI() - 1);
						} else {
							ctx.getGroup1().getItemFromTrtypdoReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getWsMiscStorage().getItemFromWsRowTrDescInReference(ctx.getWsMiscStorage().getI() - 1));
						}
					} else {
						ctx.getGroup1().getItemFromTrtypdoReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getWsThisProgcommarea().getItemFromWsCaRowTrDescOutReference(ctx.getWsMiscStorage().getI() - 1));
					}
				} else {
					ctx.getGroup1().getItemFromTrtypdoReference(ctx.getWsMiscStorage().getI() - 1).setValue(ctx.getWsThisProgcommarea().getItemFromWsCaRowTrDescOutReference(ctx.getWsMiscStorage().getI() - 1));
				}
				
				/* 
				Select flag because we may update it above */
				ctx.getGroup1().setItemFromTrtselo(ctx.getWsMiscStorage().getItemFromWsEditSelect(ctx.getWsMiscStorage().getI() - 1),ctx.getWsMiscStorage().getI() - 1);
			}
			ctx.getWsMiscStorage().setI(ctx.getWsMiscStorage().getI() + 1);
		}
	}

	/**
	 * Process operation _2400SetupScreenAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2400SetupScreenAttrs(final CotrtlicContext ctx, final ExecutionController ctrl) {
		/* 
		INITIALIZE SEARCH CRITERIA */
		if (ctx.getDfheiblk().getEibcalen() == 0 || (ctx.getCarddemoCommarea().isCdemoPgmEnter() && DataUtils.compare(ctx.getCarddemoCommarea().getCdemoFromProgramReference(), ctx.getWsConstants().getLitAdminpgmReference()) == 0)) {
			
			/* 
			Do nothing */
		} else {
			if (ctx.getWsMiscStorage().getWsActionsRequested() > 0) {
				ctx.getGroup1().getTrtypeoReference().setValue(ctx.getWsMiscStorage().getWsInTypeCdReference());
				ctx.getGroup1().getTrtypeaReference().setValue(ctx.getDfhbmsca().getDfhbmasfReference());
				ctx.getGroup1().getTrtypecReference().setValue(ctx.getDfhbmsca().getDfhblueReference());
			} else if (ctx.getWsMiscStorage().isFlgTypefilterIsvalid() || ctx.getWsMiscStorage().isFlgTypefilterNotOk()) {
				ctx.getGroup1().getTrtypeoReference().setValue(ctx.getWsMiscStorage().getWsInTypeCdReference());
				ctx.getGroup1().getTrtypeaReference().setValue(ctx.getDfhbmsca().getDfhbmfseReference());
			} else if (DataUtils.compare(ctx.getWsMiscStorage().getWsInTypeCdReference(), "0") == 0) {
				ctx.getGroup1().getTrtypeoReference().setBytes(Record.LOW_VALUES);
			} else {
				ctx.getGroup1().getTrtypeoReference().setBytes(Record.LOW_VALUES);
				ctx.getGroup1().getTrtypeaReference().setValue(ctx.getDfhbmsca().getDfhbmfseReference());
			}
			if (ctx.getWsMiscStorage().getWsActionsRequested() > 0) {
				ctx.getGroup1().getTrdescoReference().setValue(ctx.getWsMiscStorage().getWsInTypeDescReference());
				ctx.getGroup1().getTrdescaReference().setValue(ctx.getDfhbmsca().getDfhbmasfReference());
				ctx.getGroup1().getTrdesccReference().setValue(ctx.getDfhbmsca().getDfhblueReference());
			} else if (ctx.getWsMiscStorage().isFlgDescfilterIsvalid() || ctx.getWsMiscStorage().isFlgDescfilterNotOk()) {
				ctx.getGroup1().getTrdescoReference().setValue(ctx.getWsMiscStorage().getWsInTypeDescReference());
				ctx.getGroup1().getTrdescaReference().setValue(ctx.getDfhbmsca().getDfhbmfseReference());
			} else {
				ctx.getGroup1().getTrdescaReference().setValue(ctx.getDfhbmsca().getDfhbmfseReference());
			}
		}
		
		/* 
		POSITION CURSOR */
		if (ctx.getWsMiscStorage().isFlgTypefilterNotOk()) {
			ctx.getGroup1().getTrtypecReference().setValue(ctx.getDfhbmsca().getDfhredReference());
			ctx.getGroup1().setTrtypel(-1);
		} 
		if (ctx.getWsMiscStorage().isFlgDescfilterNotOk()) {
			ctx.getGroup1().getTrdesccReference().setValue(ctx.getDfhbmsca().getDfhredReference());
			ctx.getGroup1().setTrdescl(-1);
		} 
		
		/* 
		IF NO ERRORS POSITION CURSOR */
		if (ctx.getWsMiscStorage().isInputOk()) {
			if (ctx.getWsMiscStorage().getWsActionsRequested() > 0 && !(ctx.getCcWorkAreas().isCcardAidPfk07()) && !(ctx.getCcWorkAreas().isCcardAidPfk08())) {
				
				/* 
				Do nothing */
			} else {
				ctx.getGroup1().setTrtypel(-1);
			}
		}
	}

	/**
	 * Process operation _2500SetupMessage.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2500SetupMessage(final CotrtlicContext ctx, final ExecutionController ctrl) {
		/* 
		SETUP MESSAGE */
		if (ctx.getWsMiscStorage().isFlgDeletedYes()) {
			ctx.getWsMiscStorage().setWsInformDeleteSuccess(true);
		} else if (ctx.getWsMiscStorage().isFlgUpdateCompleted()) {
			ctx.getWsMiscStorage().setWsInformUpdateSuccess(true);
		} else if (ctx.getWsMiscStorage().isFlgTypefilterNotOk() || ctx.getWsMiscStorage().isFlgDescfilterNotOk()) {
			
			/* 
			Do nothing */
		} else if (ctx.getCcWorkAreas().isCcardAidEnter() && ctx.getWsMiscStorage().getWsDeletesRequested() > 0 && ctx.getWsMiscStorage().isWsOnly1Action() && ctx.getWsMiscStorage().isWsOnly1ValidAction()) {
			if (ctx.getWsMiscStorage().isWsNoInfoMessage() && ctx.getWsMiscStorage().isFlgTypefilterChangedNo() && ctx.getWsMiscStorage().isFlgDescfilterChangedNo()) {
				ctx.getWsMiscStorage().setWsInformDelete(true);
			} 
		} else if (ctx.getCcWorkAreas().isCcardAidEnter() && ctx.getWsMiscStorage().getWsUpdatesRequested() > 0 && ctx.getWsMiscStorage().isWsOnly1Action() && ctx.getWsMiscStorage().isWsOnly1ValidAction()) {
			if (ctx.getWsMiscStorage().isWsNoInfoMessage() && ctx.getWsMiscStorage().isFlgTypefilterChangedNo() && ctx.getWsMiscStorage().isFlgDescfilterChangedNo()) {
				ctx.getWsMiscStorage().setWsInformUpdate(true);
			} 
		} else if (ctx.getCcWorkAreas().isCcardAidPfk07() && ctx.getWsThisProgcommarea().isCaFirstPage()) {
			ctx.getWsMiscStorage().setWsReturnMsg("No previous pages to display");
		} else if (ctx.getCcWorkAreas().isCcardAidPfk08() && ctx.getWsThisProgcommarea().isCaNextPageNotExists() && ctx.getWsThisProgcommarea().isCaLastPageShown()) {
			ctx.getWsMiscStorage().setWsReturnMsg("No more pages to display");
		} else if (ctx.getCcWorkAreas().isCcardAidPfk08() && ctx.getWsThisProgcommarea().isCaNextPageNotExists()) {
			if (ctx.getWsMiscStorage().isWsNoInfoMessage()) {
				ctx.getWsMiscStorage().setWsInformRecActions(true);
			} 
			if (ctx.getWsThisProgcommarea().isCaLastPageNotShown() && ctx.getWsThisProgcommarea().isCaNextPageNotExists()) {
				ctx.getWsThisProgcommarea().setCaLastPageShown(true);
			} 
		} else if (ctx.getWsMiscStorage().isWsNoInfoMessage() || ctx.getWsThisProgcommarea().isCaNextPageExists()) {
			ctx.getWsMiscStorage().setWsInformRecActions(true);
		} else {
			ctx.getWsMiscStorage().setWsNoInfoMessage(true);
		}
		ctx.getGroup1().setErrmsgo(ctx.getWsMiscStorage().getWsReturnMsg());
		
		/* 
		Center justify the text */
		ctx.getWsMiscStorage().setWsStringLen(ctx.getWsMiscStorage().getWsInfoMsg().trim().length());
		ctx.getWsMiscStorage().setWsStringMid(scale(scale(new BigDecimal("45")).subtract(new BigDecimal(ctx.getWsMiscStorage().getWsStringLen())), ctx.getWsMiscStorage().getWsStringMidReference()).divide(new BigDecimal("2")).value().add(BigDecimal.ONE).intValue());
		int len1 = ctx.getWsMiscStorage().getWsStringLen();
		int idx = ctx.getWsMiscStorage().getWsStringMid() - 1;
		int len = ctx.getWsMiscStorage().getWsStringLen();
		ctx.getWsMiscStorage().getWsStringOutReference().setBytes(ctx.getWsMiscStorage().getWsInfoMsgReference().getBytes(0, len1), idx, len);
		if (!(ctx.getWsMiscStorage().isWsNoInfoMessage()) && !(ctx.getWsMiscStorage().isWsMesgNoRecordsFound())) {
			ctx.getGroup1().getInfomsgoReference().setValue(ctx.getWsMiscStorage().getWsStringOutReference());
			ctx.getGroup1().getInfomsgcReference().setValue(ctx.getDfhbmsca().getDfhneutrReference());
		}
	}

	/**
	 * Process operation _2600SendScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _2600SendScreen(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SendMapBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.withMap(ctx.getWsConstants().getLitThismapReference())
		.withMapset(ctx.getWsConstants().getLitThismapsetReference())
		.withData(ctx.getGroup1().getCtrtliaoReference())
		.withCursor()
		.withErase()
		.withFreeKB()
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsMiscStorage().setWsRespCd(ctx.getDfheiblk().getEibresp());
	}

	/**
	 * Process operation _8000ReadForward.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8000ReadForward(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getWsThisProgcommarea().getWsCaAllRowsOutReference().setBytes(Record.LOW_VALUES);
		
		/* 
		****************************************************************
		Start Reading
		**************************************************************** */
		_9400OpenForwardCursor(ctx, ctrl);
		if (ctx.getWsMiscStorage().isWsDb2Error()) {
			return;
		} else {
			
			/* 
			****************************************************************
			Loop through records and fetch max screen records
			**************************************************************** */
			DataUtils.setToZeroes(ctx.getWsMiscStorage().getWsRowNumberReference());
			ctx.getWsThisProgcommarea().setCaNextPageExists(true);
			ctx.getWsMiscStorage().setMoreRecordsToRead(true);
			while (!(ctx.getWsMiscStorage().isReadLoopExit())) {
				ctx.getDcltransactionType().getField().initialize();
				SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
					.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrTypeReference()))
					.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrDescriptionReference()))
					.execute("COTRTLIC_3");
				ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
				if (ctx.getSqlca().getSqlcode() == 0) {
					ctx.getWsMiscStorage().setWsRowNumber(ctx.getWsMiscStorage().getWsRowNumber() + 1);
					ctx.getWsThisProgcommarea().getItemFromWsCaRowTrCodeOutReference(ctx.getWsMiscStorage().getWsRowNumber() - 1).setValue(ctx.getDcltransactionType().getDclTrTypeReference());
					ctx.getWsThisProgcommarea().getItemFromWsCaRowTrDescOutReference(ctx.getWsMiscStorage().getWsRowNumber() - 1).setValue(ctx.getDcltransactionType().getDclTrDescriptionTextReference());
					if (ctx.getWsMiscStorage().getWsRowNumber() == 1) {
						ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference().setValue(ctx.getDcltransactionType().getDclTrTypeReference());
						if (NumberUtils.eq(ctx.getWsThisProgcommarea().getWsCaScreenNumReference(), 0)) {
							ctx.getWsThisProgcommarea().setWsCaScreenNum(ctx.getWsThisProgcommarea().getWsCaScreenNum() + 1);
						} else {
							
							/* 
							Do nothing */
						}
					} else {
						
						/* 
						Do nothing */
					}
					
					/* 
					****************************************************************
					Max Screen size
					**************************************************************** */
					if (ctx.getWsMiscStorage().getWsRowNumber() == ctx.getWsConstants().getWsMaxScreenLines()) {
						ctx.getWsMiscStorage().setReadLoopExit(true);
						ctx.getWsThisProgcommarea().getWsCaLastTrCodeReference().setValue(ctx.getDcltransactionType().getDclTrTypeReference());
						SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
							.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrTypeReference()))
							.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrDescriptionReference()))
							.execute("COTRTLIC_4");
						ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
						if (ctx.getSqlca().getSqlcode() == 0) {
							ctx.getWsThisProgcommarea().setCaNextPageExists(true);
							ctx.getWsThisProgcommarea().getWsCaLastTrCodeReference().setValue(ctx.getDcltransactionType().getDclTrTypeReference());
						} else if (ctx.getSqlca().getSqlcode() == 100) {
							ctx.getWsThisProgcommarea().setCaNextPageNotExists(true);
							if (ctx.getWsMiscStorage().isWsReturnMsgOff() && ctx.getCcWorkAreas().isCcardAidPfk08()) {
								ctx.getWsMiscStorage().setWsMesgNoMoreRecords(true);
							} 
						} else {
							
							/* 
							This is some kind of error. Close Cursor
							And exit */
							ctx.getWsMiscStorage().setReadLoopExit(true);
							if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
								ctx.getWsMiscStorage().setWsDb2CurrentAction("C-TR-TYPE-FORWARD fetch");
								_9999FormatDb2Message(ctx, ctrl);
							} 
						}
					} 
				} else if (ctx.getSqlca().getSqlcode() == 100) {
					ctx.getWsMiscStorage().setReadLoopExit(true);
					ctx.getWsThisProgcommarea().setCaNextPageNotExists(true);
					ctx.getWsThisProgcommarea().getWsCaLastTrCodeReference().setValue(ctx.getDcltransactionType().getDclTrTypeReference());
					if (ctx.getWsMiscStorage().isWsReturnMsgOff() && ctx.getCcWorkAreas().isCcardAidPfk08()) {
						ctx.getWsMiscStorage().setWsMesgNoMoreRecords(true);
					} 
					if (NumberUtils.eq(ctx.getWsThisProgcommarea().getWsCaScreenNumReference(), 1) && ctx.getWsMiscStorage().getWsRowNumber() == 0) {
						ctx.getWsMiscStorage().setWsMesgNoRecordsFound(true);
					} 
				} else {
					
					/* 
					This is some kind of error. Change to END BR
					And exit */
					ctx.getWsMiscStorage().setReadLoopExit(true);
					ctx.getWsMiscStorage().setWsDb2Error(true);
					if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
						ctx.getWsMiscStorage().setWsDb2CurrentAction("C-TR-TYPE-FORWARD close");
						_9999FormatDb2Message(ctx, ctrl);
					} 
				}
			}
			_9450CloseForwardCursor(ctx, ctrl);
		}
	}

	/**
	 * Process operation _8100ReadBackwards.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8100ReadBackwards(final CotrtlicContext ctx, final ExecutionController ctrl) {
		_8100ReadBackwards1(ctx, ctrl);
		_9550CloseBackCursor(ctx, ctrl);
	}

	/**
	 * Process operation _8100ReadBackwards1.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _8100ReadBackwards1(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getWsThisProgcommarea().getWsCaAllRowsOutReference().setBytes(Record.LOW_VALUES);
		ctx.getWsThisProgcommarea().getWsCaLastTtypekeyReference().setBytes(ctx.getWsThisProgcommarea().getWsCaFirstTtypekeyReference().getBytes());
		
		/* 
		****************************************************************
		Loop through records and fetch max screen records
		**************************************************************** */
		ctx.getWsMiscStorage().getWsRowNumberReference().setValue(ctx.getWsConstants().getWsMaxScreenLinesReference());
		ctx.getWsThisProgcommarea().setCaNextPageExists(true);
		ctx.getWsMiscStorage().setMoreRecordsToRead(true);
		
		/* 
		****************************************************************
		Now we show the records from previous set.
		****************************************************************
		Start Reading Backwards
		**************************************************************** */
		_9500OpenBackwardCursor(ctx, ctrl);
		while (!(ctx.getWsMiscStorage().isReadLoopExit())) {
			ctx.getDcltransactionType().getField().initialize();
			SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
				.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrTypeReference()))
				.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrDescriptionReference()))
				.execute("COTRTLIC_5");
			ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
			if (ctx.getSqlca().getSqlcode() == 0) {
				ctx.getWsThisProgcommarea().getItemFromWsCaRowTrCodeOutReference(ctx.getWsMiscStorage().getWsRowNumber() - 1).setValue(ctx.getDcltransactionType().getDclTrTypeReference());
				ctx.getWsThisProgcommarea().getItemFromWsCaRowTrDescOutReference(ctx.getWsMiscStorage().getWsRowNumber() - 1).setValue(ctx.getDcltransactionType().getDclTrDescriptionTextReference());
				ctx.getWsMiscStorage().setWsRowNumber(ctx.getWsMiscStorage().getWsRowNumber() - 1);
				if (ctx.getWsMiscStorage().getWsRowNumber() == 0) {
					ctx.getWsMiscStorage().setReadLoopExit(true);
					ctx.getWsThisProgcommarea().getWsCaFirstTrCodeReference().setValue(ctx.getDcltransactionType().getDclTrTypeReference());
				} else {
					
					/* 
					Do nothing */
				}
			} else {
				
				/* 
				This is some kind of error. Change to END BR
				And exit */
				ctx.getWsMiscStorage().setReadLoopExit(true);
				ctx.getWsMiscStorage().setWsDb2Error(true);
				if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
					ctx.getWsMiscStorage().setWsDb2CurrentAction("Error on fetch Cursor C-TR-TYPE-BACKWARD");
					_9999FormatDb2Message(ctx, ctrl);
				} 
			}
		}
	}

	/**
	 * Process operation _9100CheckFilters.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9100CheckFilters(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditTypeFlag()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsTypeCdFilter()).type(JDBCType.CHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditTypeFlag()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditDescFlag()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsTypeDescFilter()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsEditDescFlag()))
			.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsRecordsCountReference()))
			.execute("COTRTLIC_6");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			
			/* 
			Do nothing */
			return;
		} else {
			ctx.getWsMiscStorage().setInputError(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("Error reading TRANSACTION_TYPE table ");
				_9999FormatDb2Message(ctx, ctrl);
			} 
			return;
		}
	}

	/**
	 * Process operation _9200UpdateRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9200UpdateRecord(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getDcltransactionType().getDclTrTypeReference().setValue(ctx.getWsMiscStorage().getItemFromWsRowTrCodeInReference(ctx.getWsMiscStorage().getISelected() - 1));
		ctx.getDcltransactionType().setDclTrDescriptionText(ctx.getWsMiscStorage().getItemFromWsRowTrDescIn(ctx.getWsMiscStorage().getISelected() - 1).trim());
		ctx.getDcltransactionType().setDclTrDescriptionLen(50);
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrDescriptionReference()).type(JDBCType.VARCHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrType()).type(JDBCType.CHAR))
			.execute("COTRTLIC_7");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.commit()
			.execute()
			.handleException();
			ctx.getWsThisProgcommarea().setCaUpdateSucceeded(true);
			if (ctx.getWsMiscStorage().isWsNoInfoMessage()) {
				ctx.getWsMiscStorage().setWsInformUpdateSuccess(true);
			} 
		} else if (ctx.getSqlca().getSqlcode() == 100) {
			ctx.getWsThisProgcommarea().setCaUpdateRequested(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("Record not found. Deleted by others ? ");
				_9999FormatDb2Message(ctx, ctrl);
			} 
			return;
		} else if (ctx.getSqlca().getSqlcode() == -911) {
			ctx.getWsThisProgcommarea().setCaUpdateRequested(true);
			ctx.getWsMiscStorage().setInputError(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("Deadlock. Someone else updating ?");
				_9999FormatDb2Message(ctx, ctrl);
			} 
			return;
		} else if (ctx.getSqlca().getSqlcode() < 0) {
			ctx.getWsThisProgcommarea().setCaUpdateRequested(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("Update failed with");
				_9999FormatDb2Message(ctx, ctrl);
			} 
			return;
		}
	}

	/**
	 * Process operation _9300DeleteRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9300DeleteRecord(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getDcltransactionType().getDclTrTypeReference().setValue(ctx.getWsMiscStorage().getItemFromWsRowTrCodeInReference(ctx.getWsMiscStorage().getISelected() - 1));
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrType()).type(JDBCType.CHAR))
			.execute("COTRTLIC_8");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.commit()
			.execute()
			.handleException();
			ctx.getWsThisProgcommarea().setCaDeleteSucceeded(true);
			if (ctx.getWsMiscStorage().isWsNoInfoMessage()) {
				ctx.getWsMiscStorage().setWsInformDeleteSuccess(true);
			} 
			return;
		} else if (ctx.getSqlca().getSqlcode() == -532) {
			ctx.getWsThisProgcommarea().setCaDeleteRequested(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("Please delete associated child records first:");
				_9999FormatDb2Message(ctx, ctrl);
			} 
			return;
		} else {
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("Delete failed with message:");
				_9999FormatDb2Message(ctx, ctrl);
			} 
			return;
		}
	}

	/**
	 * Process operation _9400OpenForwardCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9400OpenForwardCursor(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.execute("COTRTLIC_9");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			
			/* 
			Do nothing */
		} else {
			
			/* 
			This is some kind of error. Close Cursor
			And exit */
			ctx.getWsMiscStorage().setWsDb2Error(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("C-TR-TYPE-FORWARD Open");
				_9999FormatDb2Message(ctx, ctrl);
			} 
		}
	}

	/**
	 * Process operation _9450CloseForwardCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9450CloseForwardCursor(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.execute("COTRTLIC_10");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			
			/* 
			Do nothing */
		} else {
			
			/* 
			This is some kind of error. Close Cursor
			And exit */
			ctx.getWsMiscStorage().setWsDb2Error(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("C-TR-TYPE-FORWARD close");
				_9999FormatDb2Message(ctx, ctrl);
			} 
		}
	}

	/**
	 * Process operation _9500OpenBackwardCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9500OpenBackwardCursor(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.execute("COTRTLIC_11");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			
			/* 
			Do nothing */
		} else {
			
			/* 
			This is some kind of error. Close Cursor
			And exit */
			ctx.getWsMiscStorage().setWsDb2Error(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("C-TR-TYPE-BACKWARD Open");
				_9999FormatDb2Message(ctx, ctrl);
			} 
		}
	}

	/**
	 * Process operation _9550CloseBackCursor.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9550CloseBackCursor(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.execute("COTRTLIC_12");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			
			/* 
			Do nothing */
		} else {
			
			/* 
			This is some kind of error. Close Cursor
			And exit */
			ctx.getWsMiscStorage().setWsDb2Error(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsDb2CurrentAction("C-TR-TYPE-BACKWARD close");
				_9999FormatDb2Message(ctx, ctrl);
			} 
		}
	}

	/**
	 * Process operation _9998PrimingQuery.
	 * 
	 * ****************************************************************
	 * Common Db2 routines
	 * ****************************************************************
	 * ****************************************************************
	 *  CardDemo - Common Procedures for Db2
	 * ****************************************************************
	 *  Copyright Amazon.com, Inc. or its affiliates.
	 *  All Rights Reserved.
	 *  Licensed under the Apache License, Version 2.0 (the \"License\").
	 *  You may not use this file except in compliance with the License.
	 *  You may obtain a copy of the License at
	 *     http://www.apache.org/licenses/LICENSE-2.0
	 *  Unless required by applicable law or agreed to in writing,
	 *  software distributed under the License is distributed on an
	 *  \"AS IS\" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
	 *  either express or implied. See the License for the specific
	 *  language governing permissions and limitations under the License
	 * ****************************************************************
	 *  Dummy call to verify connectivity to Db2                      *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9998PrimingQuery(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getWsMiscStorage().getWsDummyDb2IntReference()))
			.execute("COTRTLIC_13");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			
			/* 
			Do nothing */
		} else {
			
			/* 
			This is some kind of error. Format message and exit */
			ctx.getWsMiscStorage().setWsDb2Error(true);
			ctx.getWsMiscStorage().setWsDb2CurrentAction("Db2 access failure. ");
			_9999FormatDb2Message(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9999FormatDb2Message.
	 * 
	 * ****************************************************************
	 *  Construct formatted message using DSNTIAC utility             *
	 *  This is for Db2                                               *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9999FormatDb2Message(final CotrtlicContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setWsDsntiacLrecl(72);
		ctrl.callSubProgram(ctx.getWsConstants().getLitDsntiac(), CallBuilder.newInstance()
			.byReference(ctx.getDfheiblk())
			.byReference(ctx.getDfhcommarea())
			.byReference(ctx.getSqlca())
			.byReference(ctx.getWsMiscStorage().getWsDsntiacFormattedReference())
			.byReference(ctx.getWsMiscStorage().getWsDsntiacLreclReference())
			.getArguments(), ctx);
		ctx.getWsMiscStorage().setWsDsntiacErrCd(ctx.getReturnCode());
		if (NumberUtils.eq(ctx.getWsMiscStorage().getWsDsntiacErrCdReference(), 0)) {
			
			/* 
			Do nothing */
		} else {
			ctx.getWsMiscStorage().setWsDsntiacErrMsg("DSNTIAC CD: ");
			ctx.getWsMiscStorage().getWsDsntiacFmtdTextReference().setBytes(ctx.getWsMiscStorage().getWsDsntiacErrorReference().getBytes());
		}
		StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsLongMsgReference())
			.addDelimitedBySize(ctx.getWsMiscStorage().getWsDb2CurrentAction().trim())
			.addDelimitedBySize(" SQLCODE:")
			.addDelimitedBySize(ctx.getWsMiscStorage().getWsDispSqlcodeReference().getBytes())
			.addDelimitedBySize(" ")
			.addDelimitedBySize(ctx.getWsMiscStorage().getWsDsntiacFmtdTextReference().getBytes())
			.end();
		ctx.getWsMiscStorage().setWsReturnMsg(ctx.getWsMiscStorage().getWsLongMsg());
	}

	/**
	 * Process operation yyyyStorePfkey.
	 * 
	 * ****************************************************************
	 * Common code to store PFKey
	 * ****************************************************************
	 * ****************************************************************
	 *  Copyright Amazon.com, Inc. or its affiliates.
	 *  All Rights Reserved.
	 *  Licensed under the Apache License, Version 2.0 (the \"License\").
	 *  You may not use this file except in compliance with the License.
	 *  You may obtain a copy of the License at
	 *     http://www.apache.org/licenses/LICENSE-2.0
	 *  Unless required by applicable law or agreed to in writing,
	 *  software distributed under the License is distributed on an
	 *  \"AS IS\" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
	 *  either express or implied. See the License for the specific
	 *  language governing permissions and limitations under the License
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void yyyyStorePfkey(final CotrtlicContext ctx, final ExecutionController ctrl) {
		/* 
		Map AID to PFKey in COMMON Area
		****************************************************************
		**************************************************************** */
		if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhenterReference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidEnter(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhclearReference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidClear(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpa1Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPa1(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpa2Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPa2(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf1Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk01(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf2Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk02(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf3Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk03(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf4Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk04(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf5Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk05(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf6Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk06(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf7Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk07(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf8Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk08(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf9Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk09(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf10Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk10(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf11Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk11(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf12Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk12(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf13Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk01(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf14Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk02(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf15Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk03(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf16Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk04(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf17Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk05(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf18Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk06(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf19Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk07(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf20Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk08(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf21Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk09(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf22Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk10(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf23Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk11(true);
		} else if (DataUtils.compare(ctx.getDfheiblk().getEibaidReference(), ctx.getDfhaid().getDfhpf24Reference()) == 0) {
			ctx.getCcWorkAreas().setCcardAidPfk12(true);
		}
	}

	/**
	 * Process operation sendPlainText.
	 * 
	 *  Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:59 CDT
	 * ****************************************************************
	 *  Plain text exit - Dont use in production                      *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void sendPlainText(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SendTextBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.withData(ctx.getWsMiscStorage().getWsReturnMsgReference())
		.withLength(ctx.getWsMiscStorage().getWsReturnMsgReference().getRecord().getSize())
		.withErase()
		.withFreeKB()
		.execute()
		.handleException();
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.execute()
		.handleException();
	}

	/**
	 * Process operation sendLongText.
	 * 
	 * ****************************************************************
	 *  Display Long text and exit                                    *
	 *  This is primarily for debugging and should not be used in     *
	 *  regular course                                                *
	 * ****************************************************************
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void sendLongText(final CotrtlicContext ctx, final ExecutionController ctrl) {
		SendTextBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.withData(ctx.getWsMiscStorage().getWsLongMsgReference())
		.withLength(ctx.getWsMiscStorage().getWsLongMsgReference().getRecord().getSize())
		.withErase()
		.withFreeKB()
		.execute()
		.handleException();
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.execute()
		.handleException();
	}

}
