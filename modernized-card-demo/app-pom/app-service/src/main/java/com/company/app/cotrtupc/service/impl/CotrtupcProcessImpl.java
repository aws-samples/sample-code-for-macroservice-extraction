
package com.company.app.cotrtupc.service.impl;

import com.company.app.cotrtupc.business.context.CotrtupcContext;
import com.company.app.cotrtupc.service.CotrtupcProcess;
import com.company.app.cotrtupc.statemachine.CotrtupcProcedureDivisionStateMachineController;
import com.netfective.bluage.gapwalk.database.support.central.SQLExecutorBuilder;
import com.netfective.bluage.gapwalk.database.support.central.SQLParameterBuilder;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.StringUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.jics.bms.ReceiveMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.bms.SendMapBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.AbendBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.HandleAbendBuilder;
import com.netfective.bluage.gapwalk.rt.jics.control.ReturnBuilder;
import com.netfective.bluage.gapwalk.rt.jics.internal.JicsSyncpointBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.statements.InspectBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import java.math.BigDecimal;
import java.sql.JDBCType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import static com.netfective.bluage.gapwalk.datasimplifier.metadata.CobolScaleAdapter.scale;

/**
 * Class CotrtupcProcessImpl
 * 
 * Defines application services for CotrtupcProcess
 * @see CotrtupcProcess
 */
@Service("com.company.app.cotrtupc.service.CotrtupcProcess")
@Import({
com.company.app.cotrtupc.statemachine.CotrtupcProcedureDivisionStateMachineController.class 
}) 	
@Lazy

public class CotrtupcProcessImpl implements CotrtupcProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(CotrtupcProcessImpl.class);

	@Autowired
	private CotrtupcProcedureDivisionStateMachineController cotrtupcProcedureDivisionStateMachineRunner;


	/**
	 * Process operation cotrtupc.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void cotrtupc(final CotrtupcContext ctx, final ExecutionController ctrl) {
		cotrtupcProcedureDivisionStateMachineRunner.run(ctx,ctrl);
	}

	/**
	 * Process operation commonReturn.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void commonReturn(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getCcWorkAreas().getCcardErrorMsgReference().setValue(ctx.getWsMiscStorage().getWsReturnMsgReference());
		ctx.getWsCommarea().getWsCommareaReference().setBytes(ctx.getCarddemoCommarea().getBytes());
		int idx = ctx.getCarddemoCommarea().getSize() + 1 - 1;
		int len = ctx.getWsThisProgcommarea().getSize();
		ctx.getWsCommarea().getWsCommareaReference().setBytes(ctx.getWsThisProgcommarea().getBytes(), idx, len);
		ReturnBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.withTransID(ctx.getWsLiterals().getLitThistranid())
		.withCommarea(ctx.getWsCommarea().getWsCommareaReference())
		.withLength(ctx.getWsCommarea().getWsCommareaReference().getRecord().getSize())
		.execute()
		.handleException();
	}

	/**
	 * Process operation _0001CheckPfkeys.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _0001CheckPfkeys(final CotrtupcContext ctx, final ExecutionController ctrl) {
		/* 
		Should mirror logic in PFKey attribut para
		3391-PFKEY-ATTRS */
		if (ctx.getCcWorkAreas().isCcardAidPfk03() || (ctx.getCcWorkAreas().isCcardAidEnter() && !(ctx.getWsThisProgcommarea().isTtupConfirmDelete())) || (ctx.getCcWorkAreas().isCcardAidPfk04() && (ctx.getWsThisProgcommarea().isTtupShowDetails() || ctx.getWsThisProgcommarea().isTtupConfirmDelete())) || (ctx.getCcWorkAreas().isCcardAidPfk05() && (ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound() || ctx.getWsThisProgcommarea().isTtupDeleteInProgress())) || (ctx.getCcWorkAreas().isCcardAidPfk12() && (ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed() || ctx.getWsThisProgcommarea().isTtupShowDetails() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound() || ctx.getWsThisProgcommarea().isTtupConfirmDelete() || ctx.getWsThisProgcommarea().isTtupCreateNewRecord()))) {
			ctx.getWsMiscStorage().setPfkValid(true);
		} else {
			ctx.getWsMiscStorage().setPfkInvalid(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsInvalidKeyPressed(true);
			} 
		}
		
		/* 
		IF PFK-INVALID
		SET WS-INVALID-KEY  TO TRUE
		SET CCARD-AID-ENTER TO TRUE
		ELSE
		CONTINUE
		END-IF */
		return;
	}

	/**
	 * Process operation _1000ProcessInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1000ProcessInputs(final CotrtupcContext ctx, final ExecutionController ctrl) {
		_1100ReceiveMap(ctx, ctrl);
		_1150StoreMapInNew(ctx, ctrl);
		_1200EditMapInputs(ctx, ctrl);
		ctx.getCcWorkAreas().getCcardErrorMsgReference().setValue(ctx.getWsMiscStorage().getWsReturnMsgReference());
		ctx.getCcWorkAreas().getCcardNextProgReference().setValue(ctx.getWsLiterals().getLitThispgmReference());
		ctx.getCcWorkAreas().setCcardNextMapset(ctx.getWsLiterals().getLitThismapset());
		ctx.getCcWorkAreas().getCcardNextMapReference().setValue(ctx.getWsLiterals().getLitThismapReference());
	}

	/**
	 * Process operation _1100ReceiveMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1100ReceiveMap(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ReceiveMapBuilder.newInstance(ctx.getJicsEiblk(), ctrl.getExecutionContext(), ctx)
		.withMap(ctx.getWsLiterals().getLitThismapReference())
		.withMapset(ctx.getWsLiterals().getLitThismapsetReference())
		.into(ctx.getGroup1().getCtrtupaiReference())
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsMiscStorage().setWsRespCd(ctx.getDfheiblk().getEibresp());
		
		/* 
		WARNING: assignment between EIBRESP2 [binary(8, 0)] and WS-REAS-CD [binary(9, 0)] */
		ctx.getWsMiscStorage().setWsReasCd(ctx.getDfheiblk().getEibresp2());
	}

	/**
	 * Process operation _1150StoreMapInNew.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1150StoreMapInNew(final CotrtupcContext ctx, final ExecutionController ctrl) {
		if (ctx.getWsThisProgcommarea().isTtupDetailsNotFound() && !(ctx.getCcWorkAreas().isCcardAidPfk05()) && DataUtils.compare(ctx.getGroup1().getTrtypcdi().trim(), ctx.getWsThisProgcommarea().getTtupNewTtypTypeReference()) == 0) {
			return;
		} else {
			
			/* 
			Do nothing */
			ctx.getWsThisProgcommarea().getTtupNewDetailsReference().getField().initialize();
			
			/* 
			****************************************************************
			Transaction Type
			**************************************************************** */
			if (DataUtils.compare(ctx.getGroup1().getTrtypcdiReference(), "*") == 0 || DataUtils.isBlank(ctx.getGroup1().getTrtypcdiReference())) {
				ctx.getWsThisProgcommarea().getTtupNewTtypTypeReference().setBytes(Record.LOW_VALUES);
			} else {
				ctx.getWsThisProgcommarea().setTtupNewTtypType(ctx.getGroup1().getTrtypcdi().trim());
			}
			
			/* 
			****************************************************************
			Transaction Desc
			**************************************************************** */
			if (DataUtils.compare(ctx.getGroup1().getTrtydsciReference(), "*") == 0 || DataUtils.isBlank(ctx.getGroup1().getTrtydsciReference())) {
				ctx.getWsThisProgcommarea().getTtupNewTtypTypeDescReference().setBytes(Record.LOW_VALUES);
			} else {
				ctx.getWsThisProgcommarea().setTtupNewTtypTypeDesc(ctx.getGroup1().getTrtydsci().trim());
			}
		}
	}

	/**
	 * Process operation _1200EditMapInputs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1200EditMapInputs(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setInputOk(true);
		
		/* 
		****************************************************************
		VALIDATE THE SEARCH KEYS
		****************************************************************
		The key  was not in database. User sent the same key. So
		dont edit again. Set tran filter to valid and skip
		rest of edits */
		if (ctx.getWsThisProgcommarea().isTtupDetailsNotFound() && DataUtils.compare(ctx.getGroup1().getTrtypcdi().trim(), ctx.getWsThisProgcommarea().getTtupNewTtypTypeReference()) == 0) {
			if (ctx.getCcWorkAreas().isCcardAidPfk05()) {
				
				/* 
				Do nothing */
			} else {
				ctx.getWsThisProgcommarea().setTtupDetailsNotFetched(true);
			}
			ctx.getWsMiscStorage().setFlgTranfilterIsvalid(true);
			return;
		} else {
			
			/* 
			Do nothing */
			if (ctx.getWsThisProgcommarea().isTtupCreateNewRecord() || ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed()) {
				
				/* 
				Do nothing */
			} else {
				_1210EditTrantype(ctx, ctrl);
				
				/* 
				IF THE SEARCH CONDITIONS HAVE PROBLEMS FLAG THEM */
				if (ctx.getWsMiscStorage().isFlgTranfilterBlank()) {
					if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
						ctx.getWsMiscStorage().setNoSearchCriteriaReceived(true);
					} 
					ctx.getWsThisProgcommarea().setTtupDetailsNotFetched(true);
					return;
				} else {
					if (ctx.getWsMiscStorage().isFlgTranfilterNotOk()) {
						ctx.getWsThisProgcommarea().setTtupInvalidSearchKeys(true);
						ctx.getWsThisProgcommarea().setTtupDetailsNotFetched(true);
						return;
					} else {
						if (ctx.getWsThisProgcommarea().isTtupDetailsNotFetched()) {
							return;
						} 
					}
				}
			}
			
			/* 
			****************************************************************
			SEARCH KEYS ALREADY VALIDATED. CHECK OTHER INPUTS
			**************************************************************** */
			ctx.getWsMiscStorage().setFlgTranfilterIsvalid(true);
			_1205CompareOldNew(ctx, ctrl);
			if (ctx.getWsMiscStorage().isNoChangesFound() || ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed() || ctx.getWsThisProgcommarea().isTtupChangesOkayedAndDone()) {
				ctx.getWsMiscStorage().getWsNonKeyFlagsReference().setBytes(Record.LOW_VALUES);
				return;
			} else {
				ctx.getWsThisProgcommarea().setTtupChangesNotOk(true);
				
				/* 
				****************************************************************
				Edit Description
				**************************************************************** */
				ctx.getWsMiscStorage().setWsEditVariableName("Transaction Desc");
				ctx.getWsMiscStorage().setWsEditAlphanumOnly(ctx.getWsThisProgcommarea().getTtupNewTtypTypeDesc());
				ctx.getWsMiscStorage().setWsEditAlphanumLength(50);
				_1230EditAlphanumReqd(ctx, ctrl);
				ctx.getWsMiscStorage().getWsEditDescFlagsReference().setValue(ctx.getWsMiscStorage().getWsEditAlphanumOnlyFlagsReference());
				
				/* 
				Cross field edits begin here
				No cross edits in this program so far
				Set green light for confirmation if no errors found */
				if (ctx.getWsMiscStorage().isInputError()) {
					
					/* 
					Do nothing */
				} else {
					ctx.getWsThisProgcommarea().setTtupChangesOkNotConfirmed(true);
				}
			}
		}
	}

	/**
	 * Process operation _1205CompareOldNew.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1205CompareOldNew(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setNoChangesFound(true);
		if (DataUtils.compare(StringUtils.upperCase(ctx.getWsThisProgcommarea().getTtupNewTtypType()), StringUtils.upperCase(ctx.getWsThisProgcommarea().getTtupOldTtypType())) == 0 && DataUtils.compare(StringUtils.upperCase(ctx.getWsThisProgcommarea().getTtupNewTtypTypeDesc().trim()), StringUtils.upperCase(ctx.getWsThisProgcommarea().getTtupOldTtypTypeDesc().trim())) == 0 && ctx.getWsThisProgcommarea().getTtupNewTtypTypeDesc().trim().length() == ctx.getWsThisProgcommarea().getTtupOldTtypTypeDesc().trim().length()) {
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setNoChangesDetected(true);
			} else {
				
				/* 
				Do nothing */
			}
			return;
		} else {
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setChangeHasOccurred(true);
			} else {
				
				/* 
				Do nothing */
			}
			return;
		}
	}

	/**
	 * Process operation _1210EditTrantype.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1210EditTrantype(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().setFlgTranfilterNotOk(true);
		
		/* 
		****************************************************************
		Edit Tran Type code
		**************************************************************** */
		ctx.getWsMiscStorage().setWsEditVariableName("Tran Type code");
		ctx.getWsMiscStorage().setWsEditAlphanumOnly(ctx.getWsThisProgcommarea().getTtupNewTtypType());
		ctx.getWsMiscStorage().setWsEditAlphanumLength(2);
		_1245EditNumReqd(ctx, ctrl);
		ctx.getWsMiscStorage().getWsEditTtypFlagReference().setValue(ctx.getWsMiscStorage().getWsEditAlphanumOnlyFlagsReference());
		if (ctx.getWsMiscStorage().isFlgTranfilterIsvalid()) {
			ctx.getWsMiscStorage().setWsEditNumeric2(NumberUtils.convert(ctx.getWsThisProgcommarea().getTtupNewTtypType()).intValue());
			ctx.getWsMiscStorage().setWsEditAlphanumeric2(ctx.getWsMiscStorage().getWsEditNumeric2Reference().getValue(String.class));
			InspectBuilder.newInstance(ctx.getWsMiscStorage().getWsEditAlphanumeric2Reference())
				.replace()
				.all(" ")
				.by("0")
				.apply();
			ctx.getWsThisProgcommarea().getTtupNewTtypTypeReference().setValue(ctx.getWsMiscStorage().getWsEditAlphanumeric2Reference());
		}
	}

	/**
	 * Process operation _1230EditAlphanumReqd.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1230EditAlphanumReqd(final CotrtupcContext ctx, final ExecutionController ctrl) {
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
			ctx.getLitAllAlphanumFrom().getLitAllAlphanumFromReference().setBytes(ctx.getWsLiterals().getLitAllAlphanumFromXReference().getBytes());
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
	 * Process operation _1245EditNumReqd.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _1245EditNumReqd(final CotrtupcContext ctx, final ExecutionController ctrl) {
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
			Only all numeric allowed */
			int len3 = ctx.getWsMiscStorage().getWsEditAlphanumLength();
			if (DataUtils.compare(NumberUtils.testNumval(DataUtils.toString(ctx.getWsMiscStorage().getWsEditAlphanumOnlyReference().getBytes(0, len3))), 0) == 0) {
				
				/* 
				Must not be zero
				Do nothing */
				int len4 = ctx.getWsMiscStorage().getWsEditAlphanumLength();
				if (NumberUtils.compare(NumberUtils.convert(ctx.getWsMiscStorage().getWsEditAlphanumOnlyReference().getBytes(0, len4)), 0) == 0) {
					ctx.getWsMiscStorage().setInputError(true);
					ctx.getWsMiscStorage().setFlgAlphnanumNotOk(true);
					if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
						StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
							.addDelimitedBySize(ctx.getWsMiscStorage().getWsEditVariableName().trim())
							.addDelimitedBySize(" must not be zero.")
							.end();
					} 
					return;
				} else {
					
					/* 
					Do nothing */
					ctx.getWsMiscStorage().setFlgAlphnanumIsvalid(true);
				}
			} else {
				ctx.getWsMiscStorage().setInputError(true);
				ctx.getWsMiscStorage().setFlgAlphnanumNotOk(true);
				if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
					StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
						.addDelimitedBySize(ctx.getWsMiscStorage().getWsEditVariableName().trim())
						.addDelimitedBySize(" must be numeric.")
						.end();
				} 
				return;
			}
		}
	}

	/**
	 * Process operation _3000SendMap.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3000SendMap(final CotrtupcContext ctx, final ExecutionController ctrl) {
		_3100ScreenInit(ctx, ctrl);
		_3200SetupScreenVars(ctx, ctrl);
		_3250SetupInfomsg(ctx, ctrl);
		_3300SetupScreenAttrs(ctx, ctrl);
		_3390SetupInfomsgAttrs(ctx, ctrl);
		_3391SetupPfkeyAttrs(ctx, ctrl);
		_3400SendScreen(ctx, ctrl);
	}

	/**
	 * Process operation _3100ScreenInit.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3100ScreenInit(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getGroup1().getCtrtupaoReference().setBytes(Record.LOW_VALUES);
		ctx.getWsDateTime().getWsCurdateDataReference().setBytes(DataUtils.getBytes(DateHelper.getFormattedDate("yyyyMMddHHmmssSSZZZ")));
		ctx.getGroup1().getTitle01oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle01Reference());
		ctx.getGroup1().getTitle02oReference().setValue(ctx.getCcdaScreenTitle().getCcdaTitle02Reference());
		ctx.getGroup1().getTrnnameoReference().setValue(ctx.getWsLiterals().getLitThistranidReference());
		ctx.getGroup1().getPgmnameoReference().setValue(ctx.getWsLiterals().getLitThispgmReference());
		ctx.getWsDateTime().getWsCurdateDataReference().setBytes(DataUtils.getBytes(DateHelper.getFormattedDate("yyyyMMddHHmmssSSZZZ")));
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
	 * Process operation _3200SetupScreenVars.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3200SetupScreenVars(final CotrtupcContext ctx, final ExecutionController ctrl) {
		/* 
		INITIALIZE SEARCH CRITERIA */
		if (ctx.getCarddemoCommarea().isCdemoPgmEnter()) {
			
			/* 
			Do nothing */
		} else {
			if (ctx.getWsThisProgcommarea().isTtupDetailsNotFetched()) {
				_3201ShowInitialValues(ctx, ctrl);
			} else if (ctx.getWsThisProgcommarea().isTtupShowDetails() || ctx.getWsThisProgcommarea().isTtupConfirmDelete() || ctx.getWsThisProgcommarea().isTtupDeleteFailed() || ctx.getWsThisProgcommarea().isTtupDeleteDone() || ctx.getWsThisProgcommarea().isTtupChangesBackedOut()) {
				ctx.getWsThisProgcommarea().getTtupNewDetailsReference().getField().initialize();
				_3202ShowOriginalValues(ctx, ctrl);
			} else if (ctx.getWsThisProgcommarea().isTtupChangesMade() || ctx.getWsThisProgcommarea().isTtupChangesNotOk() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound() || ctx.getWsThisProgcommarea().isTtupInvalidSearchKeys() || ctx.getWsThisProgcommarea().isTtupCreateNewRecord() || ctx.getWsThisProgcommarea().isTtupChangesOkayedAndDone()) {
				_3203ShowUpdatedValues(ctx, ctrl);
			} else {
				ctx.getWsThisProgcommarea().getTtupNewDetailsReference().getField().initialize();
				_3202ShowOriginalValues(ctx, ctrl);
			}
		}
	}

	/**
	 * Process operation _3201ShowInitialValues.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3201ShowInitialValues(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getGroup1().getTrtypcdoReference().setBytes(Record.LOW_VALUES);
		ctx.getGroup1().getTrtypcdoReference().setBytes(Record.LOW_VALUES);
	}

	/**
	 * Process operation _3202ShowOriginalValues.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3202ShowOriginalValues(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getWsMiscStorage().getWsNonKeyFlagsReference().setBytes(Record.LOW_VALUES);
		ctx.getGroup1().getTrtypcdoReference().setValue(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference());
		ctx.getGroup1().getTrtydscoReference().setValue(ctx.getWsThisProgcommarea().getTtupOldTtypTypeDescReference());
	}

	/**
	 * Process operation _3203ShowUpdatedValues.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3203ShowUpdatedValues(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getGroup1().getTrtypcdoReference().setValue(ctx.getWsThisProgcommarea().getTtupNewTtypTypeReference());
		ctx.getGroup1().getTrtydscoReference().setValue(ctx.getWsThisProgcommarea().getTtupNewTtypTypeDescReference());
	}

	/**
	 * Process operation _3250SetupInfomsg.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3250SetupInfomsg(final CotrtupcContext ctx, final ExecutionController ctrl) {
		/* 
		SETUP INFORMATION MESSAGE */
		if (ctx.getCarddemoCommarea().isCdemoPgmEnter()) {
			ctx.getWsMiscStorage().setPromptForSearchKeys(true);
		} else if (ctx.getWsThisProgcommarea().isTtupDetailsNotFetched() || ctx.getWsThisProgcommarea().isTtupInvalidSearchKeys()) {
			ctx.getWsMiscStorage().setPromptForSearchKeys(true);
		} else if (ctx.getWsThisProgcommarea().isTtupDetailsNotFound()) {
			ctx.getWsMiscStorage().setPromptCreateNewRecord(true);
		} else if (ctx.getWsThisProgcommarea().isTtupShowDetails() || (ctx.getWsThisProgcommarea().isTtupChangesBackedOut() && (DataUtils.isLowValue(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference()) || DataUtils.isBlank(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference())))) {
			ctx.getWsMiscStorage().setPromptForSearchKeys(true);
		} else if (ctx.getWsThisProgcommarea().isTtupChangesBackedOut() || ctx.getWsThisProgcommarea().isTtupChangesNotOk()) {
			ctx.getWsMiscStorage().setPromptForChanges(true);
		} else if (ctx.getWsThisProgcommarea().isTtupConfirmDelete()) {
			ctx.getWsMiscStorage().setPromptDeleteConfirm(true);
		} else if (ctx.getWsThisProgcommarea().isTtupDeleteFailed()) {
			ctx.getWsMiscStorage().setInformFailure(true);
		} else if (ctx.getWsThisProgcommarea().isTtupDeleteDone()) {
			ctx.getWsMiscStorage().setConfirmDeleteSuccess(true);
		} else if (ctx.getWsThisProgcommarea().isTtupCreateNewRecord()) {
			ctx.getWsMiscStorage().setPromptForNewdata(true);
		} else if (ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed()) {
			ctx.getWsMiscStorage().setPromptForConfirmation(true);
		} else if (ctx.getWsThisProgcommarea().isTtupChangesOkayedAndDone()) {
			ctx.getWsMiscStorage().setConfirmUpdateSuccess(true);
		} else if (ctx.getWsThisProgcommarea().isTtupChangesOkayedLockError()) {
			ctx.getWsMiscStorage().setInformFailure(true);
		} else if (ctx.getWsThisProgcommarea().isTtupChangesOkayedButFailed()) {
			ctx.getWsMiscStorage().setInformFailure(true);
		} else if (ctx.getWsMiscStorage().isWsNoInfoMessage()) {
			ctx.getWsMiscStorage().setPromptForSearchKeys(true);
		} 
		
		/* 
		Center justify the text */
		ctx.getWsMiscStorage().setWsStringLen(ctx.getWsMiscStorage().getWsInfoMsg().trim().length());
		ctx.getWsMiscStorage().setWsStringMid(scale(scale(new BigDecimal("40")).subtract(new BigDecimal(ctx.getWsMiscStorage().getWsStringLen())), ctx.getWsMiscStorage().getWsStringMidReference()).divide(new BigDecimal("2")).value().add(BigDecimal.ONE).intValue());
		int len1 = ctx.getWsMiscStorage().getWsStringLen();
		int idx = ctx.getWsMiscStorage().getWsStringMid() - 1;
		int len = ctx.getWsMiscStorage().getWsStringLen();
		ctx.getWsMiscStorage().getWsStringOutReference().setBytes(ctx.getWsMiscStorage().getWsInfoMsgReference().getBytes(0, len1), idx, len);
		ctx.getGroup1().setInfomsgo(ctx.getWsMiscStorage().getWsStringOut());
		ctx.getGroup1().setErrmsgo(ctx.getWsMiscStorage().getWsReturnMsg());
	}

	/**
	 * Process operation _3300SetupScreenAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3300SetupScreenAttrs(final CotrtupcContext ctx, final ExecutionController ctrl) {
		/* 
		PROTECT ALL FIELDS */
		_3310ProtectAllAttrs(ctx, ctrl);
		
		/* 
		UNPROTECT BASED ON CONTEXT */
		if (ctx.getWsThisProgcommarea().isTtupDetailsNotFetched() || ctx.getWsThisProgcommarea().isTtupInvalidSearchKeys() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound() || (ctx.getWsThisProgcommarea().isTtupChangesBackedOut() && (DataUtils.isLowValue(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference()) || DataUtils.isBlank(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference())))) {
			
			/* 
			Make Search Keys editable */
			ctx.getGroup1().getTrtypcdaReference().setValue(ctx.getDfhbmsca().getDfhbmfseReference());
		} else if (ctx.getWsThisProgcommarea().isTtupShowDetails() || ctx.getWsThisProgcommarea().isTtupChangesNotOk() || ctx.getWsThisProgcommarea().isTtupCreateNewRecord() || ctx.getWsThisProgcommarea().isTtupChangesBackedOut()) {
			_3320UnprotectFewAttrs(ctx, ctrl);
		} else if (ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed() || ctx.getWsThisProgcommarea().isTtupChangesOkayedAndDone() || ctx.getWsThisProgcommarea().isTtupDeleteInProgress()) {
			
			/* 
			Keep all fields protected
			Do nothing */
		} else {
			ctx.getGroup1().getTrtypcdaReference().setValue(ctx.getDfhbmsca().getDfhbmfseReference());
		}
		
		/* 
		****************************************************************
		POSITION CURSOR - ORDER BASED ON SCREEN LOCATION
		**************************************************************** */
		if (ctx.getWsThisProgcommarea().isTtupDetailsNotFetched() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound() || ctx.getWsThisProgcommarea().isTtupInvalidSearchKeys() || ctx.getWsMiscStorage().isFlgTranfilterNotOk() || ctx.getWsMiscStorage().isFlgTranfilterBlank() || ctx.getWsThisProgcommarea().isTtupChangesOkayedAndDone() || (ctx.getWsThisProgcommarea().isTtupChangesBackedOut() && (DataUtils.isLowValue(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference()) || DataUtils.isBlank(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference())))) {
			ctx.getGroup1().setTrtypcdl(-1);
			
			/* 
			Description */
		} else if (ctx.getWsThisProgcommarea().isTtupCreateNewRecord() || ctx.getWsMiscStorage().isNoChangesDetected() || ctx.getWsMiscStorage().isFlgDescriptionNotOk() || ctx.getWsMiscStorage().isFlgDescriptionBlank() || ctx.getWsThisProgcommarea().isTtupChangesMade() || ctx.getWsThisProgcommarea().isTtupChangesBackedOut() || ctx.getWsThisProgcommarea().isTtupShowDetails()) {
			ctx.getGroup1().setTrtydscl(-1);
		} else {
			ctx.getGroup1().setTrtypcdl(-1);
		}
		
		/* 
		****************************************************************
		SETUP COLOR
		****************************************************************
		Transaction Type code filer */
		if (ctx.getWsMiscStorage().isFlgTranfilterNotOk() || ctx.getWsThisProgcommarea().isTtupDeleteFailed()) {
			ctx.getGroup1().getTrtypcdcReference().setValue(ctx.getDfhbmsca().getDfhredReference());
		} 
		if (ctx.getWsMiscStorage().isFlgTranfilterBlank() && ctx.getCarddemoCommarea().isCdemoPgmReenter()) {
			ctx.getGroup1().setTrtypcdo("*");
			ctx.getGroup1().getTrtypcdcReference().setValue(ctx.getDfhbmsca().getDfhredReference());
		} 
		if (ctx.getWsThisProgcommarea().isTtupDetailsNotFetched() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound() || ctx.getWsThisProgcommarea().isTtupInvalidSearchKeys() || ctx.getWsMiscStorage().isFlgTranfilterBlank() || ctx.getWsMiscStorage().isFlgTranfilterNotOk()) {
			return;
		} else {
			
			/* 
			****************************************************************
			Using Copy replacing to set attribs for remaining vars
			Write specific code only if rules differ
			****************************************************************
			Transaction Description Status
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
			Set DESCRIPTION to red if in error and * if blankACSHLIM
			Do nothing */
			if ((ctx.getWsMiscStorage().isFlgDescriptionNotOk() || ctx.getWsMiscStorage().isFlgDescriptionBlank()) && ctx.getCarddemoCommarea().isCdemoPgmReenter()) {
				ctx.getGroup1().getTrtydsccReference().setValue(ctx.getDfhbmsca().getDfhredReference());
				if (ctx.getWsMiscStorage().isFlgDescriptionBlank()) {
					ctx.getGroup1().setTrtydsco("*");
				} 
			} 
			
			/* 
			Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:58 CDT */
			return;
		}
	}

	/**
	 * Process operation _3310ProtectAllAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3310ProtectAllAttrs(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getGroup1().getTrtypcdaReference().setValue(ctx.getDfhbmsca().getDfhbmprfReference());
		ctx.getGroup1().getTrtydscaReference().setValue(ctx.getDfhbmsca().getDfhbmprfReference());
		ctx.getGroup1().getInfomsgaReference().setValue(ctx.getDfhbmsca().getDfhbmprfReference());
	}

	/**
	 * Process operation _3320UnprotectFewAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3320UnprotectFewAttrs(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getGroup1().getTrtydscaReference().setValue(ctx.getDfhbmsca().getDfhbmfseReference());
		ctx.getGroup1().getInfomsgaReference().setValue(ctx.getDfhbmsca().getDfhbmprfReference());
	}

	/**
	 * Process operation _3390SetupInfomsgAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3390SetupInfomsgAttrs(final CotrtupcContext ctx, final ExecutionController ctrl) {
		if (ctx.getWsMiscStorage().isWsNoInfoMessage()) {
			ctx.getGroup1().getInfomsgaReference().setValue(ctx.getDfhbmsca().getDfhbmdarReference());
		} else {
			ctx.getGroup1().getInfomsgaReference().setValue(ctx.getDfhbmsca().getDfhbmasbReference());
		}
	}

	/**
	 * Process operation _3391SetupPfkeyAttrs.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3391SetupPfkeyAttrs(final CotrtupcContext ctx, final ExecutionController ctrl) {
		/* 
		Should reflect in 0001-CHECK-PFKEYS
		Enter key */
		if (ctx.getWsThisProgcommarea().isTtupConfirmDelete()) {
			ctx.getGroup1().getFkeysaReference().setValue(ctx.getDfhbmsca().getDfhbmdarReference());
		} else {
			ctx.getGroup1().getFkeysaReference().setValue(ctx.getDfhbmsca().getDfhbmasbReference());
		}
		
		/* 
		F4 */
		if (ctx.getWsThisProgcommarea().isTtupShowDetails() || ctx.getWsThisProgcommarea().isTtupConfirmDelete()) {
			ctx.getGroup1().getFkey04aReference().setValue(ctx.getDfhbmsca().getDfhbmasbReference());
		} 
		
		/* 
		F5 */
		if (ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound()) {
			ctx.getGroup1().getFkey05aReference().setValue(ctx.getDfhbmsca().getDfhbmasbReference());
		} 
		
		/* 
		F12 */
		if (ctx.getWsThisProgcommarea().isTtupChangesOkNotConfirmed() || ctx.getWsThisProgcommarea().isTtupShowDetails() || ctx.getWsThisProgcommarea().isTtupDetailsNotFound() || ctx.getWsThisProgcommarea().isTtupConfirmDelete() || ctx.getWsThisProgcommarea().isTtupCreateNewRecord()) {
			ctx.getGroup1().getFkey12aReference().setValue(ctx.getDfhbmsca().getDfhbmasbReference());
		}
	}

	/**
	 * Process operation _3400SendScreen.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _3400SendScreen(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getCcWorkAreas().setCcardNextMapset(ctx.getWsLiterals().getLitThismapset());
		ctx.getCcWorkAreas().getCcardNextMapReference().setValue(ctx.getWsLiterals().getLitThismapReference());
		SendMapBuilder.newInstance(ctx.getJicsEiblk(), ctx)
		.withMap(ctx.getCcWorkAreas().getCcardNextMapReference())
		.withMapset(ctx.getCcWorkAreas().getCcardNextMapsetReference())
		.withData(ctx.getGroup1().getCtrtupaoReference())
		.withCursor()
		.withErase()
		.withFreeKB()
		.execute();
		
		/* 
		WARNING: assignment between EIBRESP [binary(8, 0)] and WS-RESP-CD [binary(9, 0)] */
		ctx.getWsMiscStorage().setWsRespCd(ctx.getDfheiblk().getEibresp());
	}

	/**
	 * Process operation _9000ReadTrantype.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9000ReadTrantype(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getWsThisProgcommarea().getTtupOldDetailsReference().getField().initialize();
		ctx.getWsMiscStorage().setWsNoInfoMessage(true);
		_9100GetTransactionType(ctx, ctrl);
		if (ctx.getWsMiscStorage().isFlgTranfilterNotOk()) {
			return;
		} else {
			_9500StoreFetchedData(ctx, ctrl);
		}
	}

	/**
	 * Process operation _9100GetTransactionType.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9100GetTransactionType(final CotrtupcContext ctx, final ExecutionController ctrl) {
		/* 
		Read the Card file. Access via alternate index ACCTID */
		ctx.getDcltransactionType().getDclTrTypeReference().setValue(ctx.getWsThisProgcommarea().getTtupNewTtypTypeReference());
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrType()).type(JDBCType.CHAR))
			.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrTypeReference()))
			.mapOutParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrDescriptionReference()))
			.execute("COTRTUPC_1");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			ctx.getWsMiscStorage().setFoundTrantypeInTable(true);
		} else if (ctx.getSqlca().getSqlcode() == 100) {
			ctx.getWsMiscStorage().setInputError(true);
			ctx.getWsMiscStorage().setFlgTranfilterNotOk(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setWsRecordNotFound(true);
			} 
		} else if (ctx.getSqlca().getSqlcode() < 0) {
			ctx.getWsMiscStorage().setInputError(true);
			ctx.getWsMiscStorage().setFlgTranfilterNotOk(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
					.addDelimitedBySize("Error accessing:")
					.addDelimitedBySize(" TRANSACTION_TYPE table. SQLCODE:")
					.addDelimitedBySize(ctx.getWsMiscStorage().getWsDispSqlcodeReference().getBytes())
					.addDelimitedBySize(":")
					.addDelimitedBySize(ctx.getSqlca().getSqlerrmReference().getBytes())
					.end();
			} 
		}
	}

	/**
	 * Process operation _9500StoreFetchedData.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9500StoreFetchedData(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getWsThisProgcommarea().getTtupOldDetailsReference().getField().initialize();
		
		/* 
		****************************************************************
		Transaction Type data
		**************************************************************** */
		ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference().setValue(ctx.getDcltransactionType().getDclTrTypeReference());
		int len = ctx.getDcltransactionType().getDclTrDescriptionLen();
		ctx.getWsThisProgcommarea().getTtupOldTtypTypeDescReference().setBytes(ctx.getDcltransactionType().getDclTrDescriptionTextReference().getBytes(0, len));
	}

	/**
	 * Process operation _9600WriteProcessing.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9600WriteProcessing(final CotrtupcContext ctx, final ExecutionController ctrl) {
		/* 
		****************************************************************
		Update Transaction Type *
		****************************************************************
		Issue Update */
		ctx.getDcltransactionType().getDclTrTypeReference().setValue(ctx.getWsThisProgcommarea().getTtupNewTtypTypeReference());
		ctx.getDcltransactionType().setDclTrDescriptionText(ctx.getWsThisProgcommarea().getTtupNewTtypTypeDesc().trim());
		ctx.getDcltransactionType().setDclTrDescriptionLen(50);
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrDescriptionReference()).type(JDBCType.VARCHAR))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrType()).type(JDBCType.CHAR))
			.execute("COTRTUPC_2");
		
		/* 
		****************************************************************
		Did Transaction Type update succeed ?  *
		**************************************************************** */
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.commit()
			.execute()
			.handleException();
		} else if (ctx.getSqlca().getSqlcode() == 100) {
			_9700InsertRecord(ctx, ctrl);
		} else if (ctx.getSqlca().getSqlcode() == -911) {
			ctx.getWsMiscStorage().setInputError(true);
			if (ctx.getWsMiscStorage().isWsReturnMsgOff()) {
				ctx.getWsMiscStorage().setCouldNotLockRecForUpdate(true);
			} 
		} else if (ctx.getSqlca().getSqlcode() < 0) {
			ctx.getWsMiscStorage().setTableUpdateFailed(true);
			StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
				.addDelimitedBySize("Error updating:")
				.addDelimitedBySize(" TRANSACTION_TYPE Table. SQLCODE:")
				.addDelimitedBySize(ctx.getWsMiscStorage().getWsDispSqlcodeReference().getBytes())
				.addDelimitedBySize(":")
				.addDelimitedBySize(ctx.getSqlca().getSqlerrmReference().getBytes())
				.end();
		} 
		if (ctx.getWsMiscStorage().isCouldNotLockRecForUpdate()) {
			ctx.getWsThisProgcommarea().setTtupChangesOkayedLockError(true);
		} else if (ctx.getWsMiscStorage().isTableUpdateFailed()) {
			ctx.getWsThisProgcommarea().setTtupChangesOkayedButFailed(true);
		} else if (ctx.getWsMiscStorage().isDataWasChangedBeforeUpdate()) {
			ctx.getWsThisProgcommarea().setTtupShowDetails(true);
		} else {
			ctx.getWsThisProgcommarea().setTtupChangesOkayedAndDone(true);
		}
	}

	/**
	 * Process operation _9700InsertRecord.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9700InsertRecord(final CotrtupcContext ctx, final ExecutionController ctrl) {
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrType()))
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrDescriptionReference()).type(JDBCType.VARCHAR))
			.execute("COTRTUPC_3");
		if (ctx.getSqlca().getSqlcode() == 0) {
			JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.commit()
			.execute()
			.handleException();
			return;
		} else {
			ctx.getWsMiscStorage().setTableUpdateFailed(true);
			StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
				.addDelimitedBySize("Error inserting record into:")
				.addDelimitedBySize(" TRANSACTION_TYPE Table. SQLCODE:")
				.addDelimitedBySize(ctx.getWsMiscStorage().getWsDispSqlcodeReference().getBytes())
				.addDelimitedBySize(":")
				.addDelimitedBySize(ctx.getSqlca().getSqlerrmReference().getBytes())
				.end();
			return;
		}
	}

	/**
	 * Process operation _9800DeleteProcessing.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void _9800DeleteProcessing(final CotrtupcContext ctx, final ExecutionController ctrl) {
		ctx.getDcltransactionType().getDclTrTypeReference().setValue(ctx.getWsThisProgcommarea().getTtupOldTtypTypeReference());
		SQLExecutorBuilder.newInstance(ctrl, ctx, ctx.getSqlca())
			.mapInParameter(SQLParameterBuilder.newInstance(ctx.getDcltransactionType().getDclTrType()).type(JDBCType.CHAR))
			.execute("COTRTUPC_4");
		ctx.getWsMiscStorage().getWsDispSqlcodeReference().setValue(ctx.getSqlca().getSqlcode());
		if (ctx.getSqlca().getSqlcode() == 0) {
			ctx.getWsThisProgcommarea().setTtupDeleteDone(true);
			JicsSyncpointBuilder.newInstance(ctx.getJicsEiblk(), ctx)
			.commit()
			.execute()
			.handleException();
		} else if (ctx.getSqlca().getSqlcode() == -532) {
			ctx.getWsMiscStorage().setRecordDeleteFailed(true);
			StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
				.addDelimitedBySize("Please delete associated child records first:")
				.addDelimitedBySize("SQLCODE :")
				.addDelimitedBySize(ctx.getWsMiscStorage().getWsDispSqlcodeReference().getBytes())
				.addDelimitedBySize(":")
				.addDelimitedBySize(ctx.getSqlca().getSqlerrmReference().getBytes())
				.addDelimitedBySize(ctx.getSqlca().getSqlerrmReference().getBytes())
				.end();
		} else {
			ctx.getWsMiscStorage().setRecordDeleteFailed(true);
			ctx.getWsThisProgcommarea().setTtupDeleteFailed(true);
			StringConcatenationBuilder.newInstance(ctx.getWsMiscStorage().getWsReturnMsgReference())
				.addDelimitedBySize("Delete failed with message:")
				.addDelimitedBySize("SQLCODE :")
				.addDelimitedBySize(ctx.getWsMiscStorage().getWsDispSqlcodeReference().getBytes())
				.addDelimitedBySize(":")
				.addDelimitedBySize(ctx.getSqlca().getSqlerrmReference().getBytes())
				.end();
		}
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
	public void yyyyStorePfkey(final CotrtupcContext ctx, final ExecutionController ctrl) {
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
	 * Process operation abendRoutine.
	 * 
	 *  Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:59 CDT
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void abendRoutine(final CotrtupcContext ctx, final ExecutionController ctrl) {
		if (DataUtils.isLowValue(ctx.getAbendData().getAbendMsgReference())) {
			ctx.getAbendData().setAbendMsg("UNEXPECTED ABEND OCCURRED.");
		} 
		ctx.getAbendData().getAbendCulpritReference().setValue(ctx.getWsLiterals().getLitThispgmReference());
		ctx.getAbendData().setAbendCode("9999");
		
		/* 
		Ignored CICS Command SEND */
		HandleAbendBuilder.newInstance(ctx.getJicsEiblk(), ctx).cancel().execute().handleException();
		AbendBuilder.newInstance(ctx.getJicsEiblk(), ctx).withAbendCode(ctx.getAbendData().getAbendCodeReference()).execute().handleException();
	}

}
