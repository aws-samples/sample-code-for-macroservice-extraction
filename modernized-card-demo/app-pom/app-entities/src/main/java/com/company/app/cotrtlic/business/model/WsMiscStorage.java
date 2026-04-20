package com.company.app.cotrtlic.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.FixedArray;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ConditionReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.ConditionName;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.NumericEditedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.PackedType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import java.math.BigDecimal;
import org.apache.commons.lang3.tuple.Pair;
/**
 * Data simplifier entity WsMiscStorage.
 * 
 * <p>About 'wsCicsProcessngVars' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsCicsProcessngVars
 * <br></p>
 * 
 * <p>About 'wsInputFlag' field, <br>
 *  ****************************************************************<br>
 *   Input edits<br>
 *  ****************************************************************<br></p>
 * 
 * <p>About 'inputOk' field, <br>
 * </p>
 * 
 * <p>About 'inputError' field, <br>
 * </p>
 * 
 * <p>About 'wsEditTypeFlag' field, <br>
 * </p>
 * 
 * <p>About 'flgTypefilterNotOk' field, <br>
 * </p>
 * 
 * <p>About 'flgTypefilterIsvalid' field, <br>
 * </p>
 * 
 * <p>About 'flgTypefilterBlank' field, <br>
 * </p>
 * 
 * <p>About 'wsEditDescFlag' field, <br>
 * </p>
 * 
 * <p>About 'flgDescfilterNotOk' field, <br>
 * </p>
 * 
 * <p>About 'flgDescfilterIsvalid' field, <br>
 * </p>
 * 
 * <p>About 'flgDescfilterBlank' field, <br>
 * </p>
 * 
 * <p>About 'wsTypefilterChanged' field, <br>
 * </p>
 * 
 * <p>About 'flgTypefilterChangedNo' field, <br>
 * </p>
 * 
 * <p>About 'flgTypefilterChangedYes' field, <br>
 * </p>
 * 
 * <p>About 'wsDescfilterChanged' field, <br>
 * </p>
 * 
 * <p>About 'flgDescfilterChangedNo' field, <br>
 * </p>
 * 
 * <p>About 'flgDescfilterChangedYes' field, <br>
 * </p>
 * 
 * <p>About 'flgRowDescrChangedNo' field, <br>
 * </p>
 * 
 * <p>About 'flgRowDescrChangedYes' field, <br>
 * </p>
 * 
 * <p>About 'wsRowRecordsChanged' field, <br>
 * </p>
 * 
 * <p>About 'wsDeleteStatus' field, <br>
 * </p>
 * 
 * <p>About 'flgDeletedNo' field, <br>
 * </p>
 * 
 * <p>About 'flgDeletedYes' field, <br>
 * </p>
 * 
 * <p>About 'wsUpdateStatus' field, <br>
 * </p>
 * 
 * <p>About 'flgUpdatedNo' field, <br>
 * </p>
 * 
 * <p>About 'flgUpdateCompleted' field, <br>
 * </p>
 * 
 * <p>About 'wsRowSelectionChanged' field, <br>
 * </p>
 * 
 * <p>About 'flgRowSelectionChangedNo' field, <br>
 * </p>
 * 
 * <p>About 'flgRowSelectionChangedYes' field, <br>
 * </p>
 * 
 * <p>About 'wsBadSelectionAction' field, <br>
 * </p>
 * 
 * <p>About 'flgBadActionsSelectedNo' field, <br>
 * </p>
 * 
 * <p>About 'flgBadActionsSelectedYes' field, <br>
 * </p>
 * 
 * <p>About 'wsArrayDescriptionFlgs' field, <br>
 * </p>
 * 
 * <p>About 'flgRowDescriptionIsvalid' field, <br>
 * </p>
 * 
 * <p>About 'flgRowDescriptionNotOk' field, <br>
 * </p>
 * 
 * <p>About 'flgRowDescriptionBlank' field, <br>
 * </p>
 * 
 * <p>About 'wsDatachangedFlag' field, <br>
 * </p>
 * 
 * <p>About 'noChangesFound' field, <br>
 * </p>
 * 
 * <p>About 'changesHaveOccurred' field, <br>
 * </p>
 * 
 * <p>About 'wsGenericEdits' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsGenericEdits
 * <br></p>
 * 
 * <p>About 'wsOtherEditVars' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsOtherEditVars
 * <br></p>
 * 
 * <p>About 'wsScreenDataIn' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsScreenDataIn
 * <br></p>
 * 
 * <p>About 'wsEditSelectCounter' field, <br>
 * </p>
 * 
 * <p>About 'wsEditSelectFlags' field, <br>
 * </p>
 * 
 * <p>About 'selectOk' field, <br>
 * </p>
 * 
 * <p>About 'deleteRequestedOn' field, <br>
 * </p>
 * 
 * <p>About 'updateRequestedOn' field, <br>
 * </p>
 * 
 * <p>About 'selectBlank' field, <br>
 * </p>
 * 
 * <p>About 'wsEditSelect' field, <br>
 * </p>
 * 
 * <p>About 'wsEditSelectErrorFlags' field, <br>
 * </p>
 * 
 * <p>About 'wsEditSelectErrors' field, <br>uml entity: com.company.app.cotrtlic.business.model.wsEditSelectErrors
 * <br></p>
 * 
 * <p>About 'wsSubscriptVars' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsSubscriptVars
 * <br></p>
 * 
 * <p>About 'wsActionsSelected' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsActionsSelected
 * <br></p>
 * 
 * <p>About 'wsValidActionsSelected' field, <br>
 * </p>
 * 
 * <p>About 'wsOnly1ValidAction' field, <br>
 * </p>
 * 
 * <p>About 'cicsOutputEditVars' field, <br>uml entity: com.company.app.cotrtlic.business.model.CicsOutputEditVars
 * <br></p>
 * 
 * <p>About 'wsLongMsg' field, <br>
 *  ****************************************************************<br>
 *   Output Message Construction<br>
 *  ****************************************************************<br></p>
 * 
 * <p>About 'wsInfoMsg' field, <br>
 * </p>
 * 
 * <p>About 'wsNoInfoMessage' field, <br>
 * </p>
 * 
 * <p>About 'wsInformRecActions' field, <br>
 * </p>
 * 
 * <p>About 'wsInformDelete' field, <br>
 * </p>
 * 
 * <p>About 'wsInformUpdate' field, <br>
 * </p>
 * 
 * <p>About 'wsInformDeleteSuccess' field, <br>
 * </p>
 * 
 * <p>About 'wsInformUpdateSuccess' field, <br>
 * </p>
 * 
 * <p>About 'wsReturnMsg' field, <br>
 * </p>
 * 
 * <p>About 'wsReturnMsgOff' field, <br>
 * </p>
 * 
 * <p>About 'wsExitMessage' field, <br>
 * </p>
 * 
 * <p>About 'wsMesgNoRecordsFound' field, <br>
 * </p>
 * 
 * <p>About 'wsMesgNoMoreRecords' field, <br>
 * </p>
 * 
 * <p>About 'wsMesgMoreThan1Action' field, <br>
 * </p>
 * 
 * <p>About 'wsMesgInvalidActionCode' field, <br>
 * </p>
 * 
 * <p>About 'wsMesgNoChangesDetected' field, <br>
 * </p>
 * 
 * <p>About 'wsPfkFlag' field, <br>
 * </p>
 * 
 * <p>About 'pfkValid' field, <br>
 * </p>
 * 
 * <p>About 'pfkInvalid' field, <br>
 * </p>
 * 
 * <p>About 'wsStringFormatVars' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsStringFormatVars
 * <br></p>
 * 
 * <p>About 'wsDataFilters' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsDataFilters
 * <br></p>
 * 
 * <p>About 'wsDb2CommonVars' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsDb2CommonVars
 * <br></p>
 * 
 * <p>About 'wsDsntiacFormatted' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsDsntiacFormatted
 * <br></p>
 * 
 * <p>About 'wsDsntiacLrecl' field, <br>
 * </p>
 * 
 * <p>About 'wsDsntiacError' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsDsntiacError
 * <br></p>
 * 
 * <p>About 'wsScreenEditVars' field, <br>uml entity: com.company.app.cotrtlic.business.model.WsScreenEditVars
 * <br></p>
 * 
 * <p>About 'wsRowNumber' field, <br>
 *  ****************************************************************<br>
 *   Screen Array Vars<br>
 *  ****************************************************************<br></p>
 * 
 * <p>About 'wsRecordsToProcessFlag' field, <br>
 * </p>
 * 
 * <p>About 'readLoopExit' field, <br>
 * </p>
 * 
 * <p>About 'moreRecordsToRead' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsMiscStorage extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * General CICS related
	 * ****************************************************************
	 */
	private final Group wsCicsProcessngVars = new Group(root);
	private final Elementary wsRespCd = new Elementary(wsCicsProcessngVars,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsReasCd = new Elementary(wsCicsProcessngVars,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary wsTranid = new Elementary(wsCicsProcessngVars,new AlphanumericType(4)," ");
	
	/**
	 * ****************************************************************
	 * Input edits
	 * ****************************************************************
	 */
	private final Elementary wsInputFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName inputOk=new ConditionName(wsInputFlag,"0",
	" ",
	Record.LOW_VALUES);
	private final ConditionName inputError=new ConditionName(wsInputFlag,"1");
	private final Elementary wsEditTypeFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgTypefilterNotOk=new ConditionName(wsEditTypeFlag,"0");
	private final ConditionName flgTypefilterIsvalid=new ConditionName(wsEditTypeFlag,"1");
	private final ConditionName flgTypefilterBlank=new ConditionName(wsEditTypeFlag," ");
	private final Elementary wsEditDescFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgDescfilterNotOk=new ConditionName(wsEditDescFlag,"0");
	private final ConditionName flgDescfilterIsvalid=new ConditionName(wsEditDescFlag,"1");
	private final ConditionName flgDescfilterBlank=new ConditionName(wsEditDescFlag," ");
	private final Elementary wsTypefilterChanged = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgTypefilterChangedNo=new ConditionName(wsTypefilterChanged,Record.LOW_VALUES);
	private final ConditionName flgTypefilterChangedYes=new ConditionName(wsTypefilterChanged,"Y");
	private final Elementary wsDescfilterChanged = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgDescfilterChangedNo=new ConditionName(wsDescfilterChanged,Record.LOW_VALUES);
	private final ConditionName flgDescfilterChangedYes=new ConditionName(wsDescfilterChanged,"Y");
	private final Elementary wsRowRecordsChanged = new Elementary(root,new FixedArray(7),new AlphanumericType(1));
	private final ConditionName flgRowDescrChangedNo=new ConditionName(wsRowRecordsChanged,Record.LOW_VALUES);
	private final ConditionName flgRowDescrChangedYes=new ConditionName(wsRowRecordsChanged,"Y");
	private final Elementary wsDeleteStatus = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgDeletedNo=new ConditionName(wsDeleteStatus,Record.LOW_VALUES);
	private final ConditionName flgDeletedYes=new ConditionName(wsDeleteStatus,"Y");
	private final Elementary wsUpdateStatus = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgUpdatedNo=new ConditionName(wsUpdateStatus,Record.LOW_VALUES);
	private final ConditionName flgUpdateCompleted=new ConditionName(wsUpdateStatus,"Y");
	private final Elementary wsRowSelectionChanged = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgRowSelectionChangedNo=new ConditionName(wsRowSelectionChanged,Record.LOW_VALUES);
	private final ConditionName flgRowSelectionChangedYes=new ConditionName(wsRowSelectionChanged,"Y");
	private final Elementary wsBadSelectionAction = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgBadActionsSelectedNo=new ConditionName(wsBadSelectionAction,Record.LOW_VALUES);
	private final ConditionName flgBadActionsSelectedYes=new ConditionName(wsBadSelectionAction,"Y");
	private final Elementary wsArrayDescriptionFlgs = new Elementary(root,new AlphanumericType(1));
	private final ConditionName flgRowDescriptionIsvalid=new ConditionName(wsArrayDescriptionFlgs,Record.LOW_VALUES,
	" ");
	private final ConditionName flgRowDescriptionNotOk=new ConditionName(wsArrayDescriptionFlgs,"0");
	private final ConditionName flgRowDescriptionBlank=new ConditionName(wsArrayDescriptionFlgs,"B");
	private final Elementary wsDatachangedFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName noChangesFound=new ConditionName(wsDatachangedFlag,"0");
	private final ConditionName changesHaveOccurred=new ConditionName(wsDatachangedFlag,"1");
	
	/**
	 * Generic Input Edits
	 */
	private final Group wsGenericEdits = new Group(root);
	private final Elementary wsEditVariableName = new Elementary(wsGenericEdits,new AlphanumericType(25));
	private final Elementary wsEditAlphanumOnly = new Elementary(wsGenericEdits,new AlphanumericType(256));
	private final Elementary wsEditAlphanumLength = new Elementary(wsGenericEdits,new PackedType(4, 0, false, false, true));
	private final Elementary wsEditAlphanumOnlyFlags = new Elementary(wsGenericEdits,new AlphanumericType(1));
	private final ConditionName flgAlphnanumIsvalid=new ConditionName(wsEditAlphanumOnlyFlags,Record.LOW_VALUES);
	private final ConditionName flgAlphnanumNotOk=new ConditionName(wsEditAlphanumOnlyFlags,"0");
	private final ConditionName flgAlphnanumBlank=new ConditionName(wsEditAlphanumOnlyFlags,"B");
	private final Group wsOtherEditVars = new Group(root);
	private final Elementary wsRecordsCount = new Elementary(wsOtherEditVars,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	
	/**
	 * ****************************************************************
	 * Input edits array variables
	 * ****************************************************************
	 * ****************************************************************
	 * Screen Data Array         52 CHARS X 7 ROWS = 364
	 * ****************************************************************
	 */
	private final Group wsScreenDataIn = new Group(root);
	private final Union union = new Union(wsScreenDataIn);
	private final Elementary wsAllRowsIn = new Elementary(union,new AlphanumericType(364));
	private final Group group = new Group(union);
	private final Group wsScreenRowsIn = new Group(group,new FixedArray(7));
	private final Group wsEachRowIn = new Group(wsScreenRowsIn);
	private final Group wsEachTtypIn = new Group(wsEachRowIn);
	private final Elementary wsRowTrCodeIn = new Elementary(wsEachTtypIn,new AlphanumericType(2));
	private final Elementary wsRowTrDescIn = new Elementary(wsEachTtypIn,new AlphanumericType(50));
	private final Elementary wsEditSelectCounter = new Elementary(root,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	private final Union union1 = new Union(root);
	private final Elementary wsEditSelectFlags = new Elementary(union1,new AlphanumericType(7),Record.LOW_VALUES);
	private final Group group1 = new Group(union1);
	private final Elementary wsEditSelect = new Elementary(group1,new FixedArray(7),new AlphanumericType(1));
	private final ConditionName selectOk=new ConditionName(wsEditSelect,"D",
	"U");
	private final ConditionName deleteRequestedOn=new ConditionName(wsEditSelect,"D");
	private final ConditionName updateRequestedOn=new ConditionName(wsEditSelect,"U");
	private final ConditionName selectBlank=new ConditionName(wsEditSelect," ",
	Record.LOW_VALUES);
	private final Union union2 = new Union(root);
	private final Elementary wsEditSelectErrorFlags = new Elementary(union2,new AlphanumericType(7),Record.LOW_VALUES);
	private final Group group2 = new Group(union2);
	private final Group wsEditSelectErrors = new Group(group2,new FixedArray(7));
	private final Elementary wsRowTrtselectError = new Elementary(wsEditSelectErrors,new AlphanumericType(1));
	private final ConditionName wsRowSelectError=new ConditionName(wsRowTrtselectError,"1");
	private final Group wsSubscriptVars = new Group(root);
	private final Elementary i = new Elementary(wsSubscriptVars,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Elementary iSelected = new Elementary(wsSubscriptVars,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Group wsActionsSelected = new Group(root);
	private final Elementary wsActionsRequested = new Elementary(wsActionsSelected,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	private final ConditionName wsOnly1Action=new ConditionName(wsActionsRequested,new BigDecimal("1"));
	private final ConditionName wsMorethan1action=new ConditionName(wsActionsRequested,Pair.of(new BigDecimal("2"),new BigDecimal("7")));
	private final Elementary wsDeletesRequested = new Elementary(wsActionsSelected,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	private final Elementary wsUpdatesRequested = new Elementary(wsActionsSelected,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	private final Elementary wsNoActionsSelected = new Elementary(wsActionsSelected,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	private final Elementary wsValidActionsSelected = new Elementary(root,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	private final ConditionName wsOnly1ValidAction=new ConditionName(wsValidActionsSelected,new BigDecimal("1"));
	
	/**
	 * ****************************************************************
	 * Output edits
	 * ****************************************************************
	 */
	private final Group cicsOutputEditVars = new Group(root);
	private final Union union3 = new Union(cicsOutputEditVars);
	private final Elementary tranTypeCdX = new Elementary(union3,new AlphanumericType(2));
	private final Elementary tranTypeCdN = new Elementary(union3,new ZonedType(2, 0, false));
	private final Elementary flgProtectSelectRows = new Elementary(cicsOutputEditVars,new AlphanumericType(1));
	private final ConditionName flgProtectSelectRowsNo=new ConditionName(flgProtectSelectRows,"0");
	private final ConditionName flgProtectSelectRowsYes=new ConditionName(flgProtectSelectRows,"1");
	
	/**
	 * ****************************************************************
	 * Output Message Construction
	 * ****************************************************************
	 */
	private final Elementary wsLongMsg = new Elementary(root,new AlphanumericType(800));
	private final Elementary wsInfoMsg = new Elementary(root,new AlphanumericType(45));
	private final ConditionName wsNoInfoMessage=new ConditionName(wsInfoMsg," ",
	Record.LOW_VALUES);
	private final ConditionName wsInformRecActions=new ConditionName(wsInfoMsg,"Type U to update, D to delete any record");
	private final ConditionName wsInformDelete=new ConditionName(wsInfoMsg,"Delete HIGHLIGHTED row ? Press F10 to confirm");
	private final ConditionName wsInformUpdate=new ConditionName(wsInfoMsg,"Update HIGHLIGHTED row. Press F10 to save");
	private final ConditionName wsInformDeleteSuccess=new ConditionName(wsInfoMsg,"HIGHLIGHTED row deleted.Hit Enter to continue");
	private final ConditionName wsInformUpdateSuccess=new ConditionName(wsInfoMsg,"HIGHLIGHTED row was updated");
	private final Elementary wsReturnMsg = new Elementary(root,new AlphanumericType(75));
	private final ConditionName wsReturnMsgOff=new ConditionName(wsReturnMsg," ");
	private final ConditionName wsExitMessage=new ConditionName(wsReturnMsg,"PF03 pressed. Exiting");
	private final ConditionName wsMesgNoRecordsFound=new ConditionName(wsReturnMsg,"No records found for this search condition.");
	private final ConditionName wsMesgNoMoreRecords=new ConditionName(wsReturnMsg,"No more pages for these search conditions");
	private final ConditionName wsMesgMoreThan1Action=new ConditionName(wsReturnMsg,"Please select only 1 action");
	private final ConditionName wsMesgInvalidActionCode=new ConditionName(wsReturnMsg,"Action code selected is invalid");
	private final ConditionName wsMesgNoChangesDetected=new ConditionName(wsReturnMsg,"No change detected with respect to database values.");
	private final Elementary wsPfkFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName pfkValid=new ConditionName(wsPfkFlag,"0");
	private final ConditionName pfkInvalid=new ConditionName(wsPfkFlag,"1");
	private final Group wsStringFormatVars = new Group(root);
	private final Elementary wsStringMid = new Elementary(wsStringFormatVars,new ZonedType(3, 0, false),Short.valueOf("0"));
	private final Elementary wsStringLen = new Elementary(wsStringFormatVars,new ZonedType(3, 0, false),Short.valueOf("0"));
	private final Elementary wsStringOut = new Elementary(wsStringFormatVars,new AlphanumericType(45));
	
	/**
	 * ****************************************************************
	 * Data Handling
	 * ****************************************************************
	 */
	private final Group wsDataFilters = new Group(root);
	private final Elementary wsStartKey = new Elementary(wsDataFilters,new AlphanumericType(2));
	private final Elementary wsTypeCdFilter = new Elementary(wsDataFilters,new AlphanumericType(2)," ");
	private final Elementary wsTypeDescFilter = new Elementary(wsDataFilters,new AlphanumericType(52));
	private final Group wsTypeCdDeleteFilter = new Group(wsDataFilters);
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(wsTypeCdDeleteFilter,new AlphanumericType(1),"(");
	private final Group wsTypeCdDeleteFilterX = new Group(wsTypeCdDeleteFilter);
	private final Group wsTypeCdDeleteKeys = new Group(wsTypeCdDeleteFilterX,new FixedArray(7));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(wsTypeCdDeleteKeys,new AlphanumericType(1),"\"");
	private final Elementary wsTypeCdDeleteKey = new Elementary(wsTypeCdDeleteKeys,new AlphanumericType(2)," ");
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(wsTypeCdDeleteKeys,new AlphanumericType(1),"\"");
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(wsTypeCdDeleteKeys,new AlphanumericType(1),",");
	private final Group wsDummy = new Group(wsTypeCdDeleteFilterX);
	@SuppressWarnings("unused")
	private final Filler filler4 = new Filler(wsDummy,new AlphanumericType(1),"\"");
	@SuppressWarnings("unused")
	private final Filler filler5 = new Filler(wsDummy,new AlphanumericType(1)," ");
	@SuppressWarnings("unused")
	private final Filler filler6 = new Filler(wsDummy,new AlphanumericType(1),"\"");
	@SuppressWarnings("unused")
	private final Filler filler7 = new Filler(wsTypeCdDeleteFilter,new AlphanumericType(1),")");
	
	/**
	 * ****************************************************************
	 * CardDemo - Common Working Storage for Db2
	 * ****************************************************************
	 * Copyright Amazon.com, Inc. or its affiliates.
	 * All Rights Reserved.
	 * 
	 * Licensed under the Apache License, Version 2.0 (the "License").
	 * You may not use this file except in compliance with the License.
	 * You may obtain a copy of the License at
	 * 
	 * http://www.apache.org/licenses/LICENSE-2.0
	 * 
	 * Unless required by applicable law or agreed to in writing,
	 * software distributed under the License is distributed on an
	 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
	 * either express or implied. See the License for the specific
	 * language governing permissions and limitations under the License
	 * ****************************************************************
	 * Db2 Common variables
	 * ****************************************************************
	 */
	private final Group wsDb2CommonVars = new Group(root);
	private final Elementary wsDispSqlcode = new Elementary(wsDb2CommonVars,new NumericEditedType("----9"));
	private final Elementary wsDummyDb2Int = new Elementary(wsDb2CommonVars,new PackedType(4, 0, false, false, true),Short.valueOf("0"));
	private final Elementary wsDb2ProcessingFlag = new Elementary(wsDb2CommonVars,new AlphanumericType(1));
	private final ConditionName wsDb2Ok=new ConditionName(wsDb2ProcessingFlag,"0");
	private final ConditionName wsDb2Error=new ConditionName(wsDb2ProcessingFlag,"1");
	private final Elementary wsDb2CurrentAction = new Elementary(wsDb2CommonVars,new AlphanumericType(72)," ");
	
	/**
	 * ****************************************************************
	 * Db2 DSNTIAC Message Construction
	 * ****************************************************************
	 */
	private final Group wsDsntiacFormatted = new Group(root);
	private final Elementary wsDsntiacMesgLen = new Elementary(wsDsntiacFormatted,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("720"));
	private final Group wsDsntiacFmtdText = new Group(wsDsntiacFormatted);
	private final Elementary wsDsntiacFmtdTextLine = new Elementary(wsDsntiacFmtdText,new FixedArray(10),new AlphanumericType(72)," ");
	private final Elementary wsDsntiacLrecl = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("72"));
	private final Group wsDsntiacError = new Group(root);
	private final Elementary wsDsntiacErrMsg = new Elementary(wsDsntiacError,new AlphanumericType(10),"DSNTIAC CD");
	private final Union union4 = new Union(wsDsntiacError);
	private final Elementary wsDsntiacErrCdX = new Elementary(union4,new AlphanumericType(2)," ");
	private final Elementary wsDsntiacErrCd = new Elementary(union4,new ZonedType(2, 0, false));
	
	/**
	 * ****************************************************************
	 * Screen Edit Vars
	 * ****************************************************************
	 */
	private final Group wsScreenEditVars = new Group(root);
	private final Union union5 = new Union(wsScreenEditVars);
	private final Elementary wsInTypeCd = new Elementary(union5,new AlphanumericType(2)," ");
	private final Elementary wsInTypeCdN = new Elementary(union5,new ZonedType(2, 0, false));
	private final Elementary wsInTypeDesc = new Elementary(wsScreenEditVars,new AlphanumericType(50));
	
	/**
	 * ****************************************************************
	 * Screen Array Vars
	 * ****************************************************************
	 */
	private final Elementary wsRowNumber = new Elementary(root,new BinaryType(4, 0, "STD", false, false, true),Short.valueOf("0"));
	private final Elementary wsRecordsToProcessFlag = new Elementary(root,new AlphanumericType(1));
	private final ConditionName readLoopExit=new ConditionName(wsRecordsToProcessFlag,"0");
	private final ConditionName moreRecordsToRead=new ConditionName(wsRecordsToProcessFlag,"1");
	
	/**
	 * Instantiate a new WsMiscStorage with a default record.
	 * @param configuration the configuration
	 */
	public WsMiscStorage(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsMiscStorage bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsMiscStorage(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute wsCicsProcessngVars.
	 * @return the wsCicsProcessngVars attribute reference
	 */
	public RangeReference getWsCicsProcessngVarsReference() {
		return wsCicsProcessngVars.getReference();
	}	
				
	/**
	 * Setter for wsCicsProcessngVars .
	 */
   	public void setWsCicsProcessngVars(RangeReference reference) {
       	wsCicsProcessngVars.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsRespCd.
	 * @return the wsRespCd attribute reference
	 */
	public ElementaryRangeReference getWsRespCdReference() {
		return wsRespCd.getReference();
	}

	/**
	 * Getter for wsRespCd attribute.
	 * @return wsRespCd attribute
	 */
	public int getWsRespCd() {
		return wsRespCd.getValue();
	}

	/**
	 * Setter for wsRespCd attribute.
	 * @param wsRespCd the new value of wsRespCd
	 */
	public void setWsRespCd(int wsRespCd) {
		this.wsRespCd.setValue(wsRespCd);
	}
	/**
	 * Gets the reference for attribute wsReasCd.
	 * @return the wsReasCd attribute reference
	 */
	public ElementaryRangeReference getWsReasCdReference() {
		return wsReasCd.getReference();
	}

	/**
	 * Getter for wsReasCd attribute.
	 * @return wsReasCd attribute
	 */
	public int getWsReasCd() {
		return wsReasCd.getValue();
	}

	/**
	 * Setter for wsReasCd attribute.
	 * @param wsReasCd the new value of wsReasCd
	 */
	public void setWsReasCd(int wsReasCd) {
		this.wsReasCd.setValue(wsReasCd);
	}
	/**
	 * Gets the reference for attribute wsTranid.
	 * @return the wsTranid attribute reference
	 */
	public ElementaryRangeReference getWsTranidReference() {
		return wsTranid.getReference();
	}

	/**
	 * Getter for wsTranid attribute.
	 * @return wsTranid attribute
	 */
	public String getWsTranid() {
		return wsTranid.getValue();
	}

	/**
	 * Setter for wsTranid attribute.
	 * @param wsTranid the new value of wsTranid
	 */
	public void setWsTranid(String wsTranid) {
		this.wsTranid.setValue(wsTranid);
	}
	/**
	 * Gets the reference for attribute wsInputFlag.
	 * @return the wsInputFlag attribute reference
	 */
	public ElementaryRangeReference getWsInputFlagReference() {
		return wsInputFlag.getReference();
	}

	/**
	 * Getter for wsInputFlag attribute.
	 * @return wsInputFlag attribute
	 */
	public String getWsInputFlag() {
		return wsInputFlag.getValue();
	}

	/**
	 * Setter for wsInputFlag attribute.
	 * @param wsInputFlag the new value of wsInputFlag
	 */
	public void setWsInputFlag(String wsInputFlag) {
		this.wsInputFlag.setValue(wsInputFlag);
	}
	/**
	 * Gets the reference for attribute inputOk.
	 * @return the inputOk attribute reference
	 */
	public ConditionReference getInputOkReference() {
		return wsInputFlag.getCondition(inputOk);	
	}

	/**
	 * Getter for inputOk attribute.
	 * @return inputOk attribute
	 */
	public boolean isInputOk() {
		return getInputOkReference().getValue();	
	}

	/**
	 * Setter for inputOk attribute.
	 * @param inputOk the new value of inputOk
	 */
	public void setInputOk(boolean inputOk) {
		getInputOkReference().setValue(inputOk);	
	}
	/**
	 * Gets the reference for attribute inputError.
	 * @return the inputError attribute reference
	 */
	public ConditionReference getInputErrorReference() {
		return wsInputFlag.getCondition(inputError);	
	}

	/**
	 * Getter for inputError attribute.
	 * @return inputError attribute
	 */
	public boolean isInputError() {
		return getInputErrorReference().getValue();	
	}

	/**
	 * Setter for inputError attribute.
	 * @param inputError the new value of inputError
	 */
	public void setInputError(boolean inputError) {
		getInputErrorReference().setValue(inputError);	
	}
	/**
	 * Gets the reference for attribute wsEditTypeFlag.
	 * @return the wsEditTypeFlag attribute reference
	 */
	public ElementaryRangeReference getWsEditTypeFlagReference() {
		return wsEditTypeFlag.getReference();
	}

	/**
	 * Getter for wsEditTypeFlag attribute.
	 * @return wsEditTypeFlag attribute
	 */
	public String getWsEditTypeFlag() {
		return wsEditTypeFlag.getValue();
	}

	/**
	 * Setter for wsEditTypeFlag attribute.
	 * @param wsEditTypeFlag the new value of wsEditTypeFlag
	 */
	public void setWsEditTypeFlag(String wsEditTypeFlag) {
		this.wsEditTypeFlag.setValue(wsEditTypeFlag);
	}
	/**
	 * Gets the reference for attribute flgTypefilterNotOk.
	 * @return the flgTypefilterNotOk attribute reference
	 */
	public ConditionReference getFlgTypefilterNotOkReference() {
		return wsEditTypeFlag.getCondition(flgTypefilterNotOk);	
	}

	/**
	 * Getter for flgTypefilterNotOk attribute.
	 * @return flgTypefilterNotOk attribute
	 */
	public boolean isFlgTypefilterNotOk() {
		return getFlgTypefilterNotOkReference().getValue();	
	}

	/**
	 * Setter for flgTypefilterNotOk attribute.
	 * @param flgTypefilterNotOk the new value of flgTypefilterNotOk
	 */
	public void setFlgTypefilterNotOk(boolean flgTypefilterNotOk) {
		getFlgTypefilterNotOkReference().setValue(flgTypefilterNotOk);	
	}
	/**
	 * Gets the reference for attribute flgTypefilterIsvalid.
	 * @return the flgTypefilterIsvalid attribute reference
	 */
	public ConditionReference getFlgTypefilterIsvalidReference() {
		return wsEditTypeFlag.getCondition(flgTypefilterIsvalid);	
	}

	/**
	 * Getter for flgTypefilterIsvalid attribute.
	 * @return flgTypefilterIsvalid attribute
	 */
	public boolean isFlgTypefilterIsvalid() {
		return getFlgTypefilterIsvalidReference().getValue();	
	}

	/**
	 * Setter for flgTypefilterIsvalid attribute.
	 * @param flgTypefilterIsvalid the new value of flgTypefilterIsvalid
	 */
	public void setFlgTypefilterIsvalid(boolean flgTypefilterIsvalid) {
		getFlgTypefilterIsvalidReference().setValue(flgTypefilterIsvalid);	
	}
	/**
	 * Gets the reference for attribute flgTypefilterBlank.
	 * @return the flgTypefilterBlank attribute reference
	 */
	public ConditionReference getFlgTypefilterBlankReference() {
		return wsEditTypeFlag.getCondition(flgTypefilterBlank);	
	}

	/**
	 * Getter for flgTypefilterBlank attribute.
	 * @return flgTypefilterBlank attribute
	 */
	public boolean isFlgTypefilterBlank() {
		return getFlgTypefilterBlankReference().getValue();	
	}

	/**
	 * Setter for flgTypefilterBlank attribute.
	 * @param flgTypefilterBlank the new value of flgTypefilterBlank
	 */
	public void setFlgTypefilterBlank(boolean flgTypefilterBlank) {
		getFlgTypefilterBlankReference().setValue(flgTypefilterBlank);	
	}
	/**
	 * Gets the reference for attribute wsEditDescFlag.
	 * @return the wsEditDescFlag attribute reference
	 */
	public ElementaryRangeReference getWsEditDescFlagReference() {
		return wsEditDescFlag.getReference();
	}

	/**
	 * Getter for wsEditDescFlag attribute.
	 * @return wsEditDescFlag attribute
	 */
	public String getWsEditDescFlag() {
		return wsEditDescFlag.getValue();
	}

	/**
	 * Setter for wsEditDescFlag attribute.
	 * @param wsEditDescFlag the new value of wsEditDescFlag
	 */
	public void setWsEditDescFlag(String wsEditDescFlag) {
		this.wsEditDescFlag.setValue(wsEditDescFlag);
	}
	/**
	 * Gets the reference for attribute flgDescfilterNotOk.
	 * @return the flgDescfilterNotOk attribute reference
	 */
	public ConditionReference getFlgDescfilterNotOkReference() {
		return wsEditDescFlag.getCondition(flgDescfilterNotOk);	
	}

	/**
	 * Getter for flgDescfilterNotOk attribute.
	 * @return flgDescfilterNotOk attribute
	 */
	public boolean isFlgDescfilterNotOk() {
		return getFlgDescfilterNotOkReference().getValue();	
	}

	/**
	 * Setter for flgDescfilterNotOk attribute.
	 * @param flgDescfilterNotOk the new value of flgDescfilterNotOk
	 */
	public void setFlgDescfilterNotOk(boolean flgDescfilterNotOk) {
		getFlgDescfilterNotOkReference().setValue(flgDescfilterNotOk);	
	}
	/**
	 * Gets the reference for attribute flgDescfilterIsvalid.
	 * @return the flgDescfilterIsvalid attribute reference
	 */
	public ConditionReference getFlgDescfilterIsvalidReference() {
		return wsEditDescFlag.getCondition(flgDescfilterIsvalid);	
	}

	/**
	 * Getter for flgDescfilterIsvalid attribute.
	 * @return flgDescfilterIsvalid attribute
	 */
	public boolean isFlgDescfilterIsvalid() {
		return getFlgDescfilterIsvalidReference().getValue();	
	}

	/**
	 * Setter for flgDescfilterIsvalid attribute.
	 * @param flgDescfilterIsvalid the new value of flgDescfilterIsvalid
	 */
	public void setFlgDescfilterIsvalid(boolean flgDescfilterIsvalid) {
		getFlgDescfilterIsvalidReference().setValue(flgDescfilterIsvalid);	
	}
	/**
	 * Gets the reference for attribute flgDescfilterBlank.
	 * @return the flgDescfilterBlank attribute reference
	 */
	public ConditionReference getFlgDescfilterBlankReference() {
		return wsEditDescFlag.getCondition(flgDescfilterBlank);	
	}

	/**
	 * Getter for flgDescfilterBlank attribute.
	 * @return flgDescfilterBlank attribute
	 */
	public boolean isFlgDescfilterBlank() {
		return getFlgDescfilterBlankReference().getValue();	
	}

	/**
	 * Setter for flgDescfilterBlank attribute.
	 * @param flgDescfilterBlank the new value of flgDescfilterBlank
	 */
	public void setFlgDescfilterBlank(boolean flgDescfilterBlank) {
		getFlgDescfilterBlankReference().setValue(flgDescfilterBlank);	
	}
	/**
	 * Gets the reference for attribute wsTypefilterChanged.
	 * @return the wsTypefilterChanged attribute reference
	 */
	public ElementaryRangeReference getWsTypefilterChangedReference() {
		return wsTypefilterChanged.getReference();
	}

	/**
	 * Getter for wsTypefilterChanged attribute.
	 * @return wsTypefilterChanged attribute
	 */
	public String getWsTypefilterChanged() {
		return wsTypefilterChanged.getValue();
	}

	/**
	 * Setter for wsTypefilterChanged attribute.
	 * @param wsTypefilterChanged the new value of wsTypefilterChanged
	 */
	public void setWsTypefilterChanged(String wsTypefilterChanged) {
		this.wsTypefilterChanged.setValue(wsTypefilterChanged);
	}
	/**
	 * Gets the reference for attribute flgTypefilterChangedNo.
	 * @return the flgTypefilterChangedNo attribute reference
	 */
	public ConditionReference getFlgTypefilterChangedNoReference() {
		return wsTypefilterChanged.getCondition(flgTypefilterChangedNo);	
	}

	/**
	 * Getter for flgTypefilterChangedNo attribute.
	 * @return flgTypefilterChangedNo attribute
	 */
	public boolean isFlgTypefilterChangedNo() {
		return getFlgTypefilterChangedNoReference().getValue();	
	}

	/**
	 * Setter for flgTypefilterChangedNo attribute.
	 * @param flgTypefilterChangedNo the new value of flgTypefilterChangedNo
	 */
	public void setFlgTypefilterChangedNo(boolean flgTypefilterChangedNo) {
		getFlgTypefilterChangedNoReference().setValue(flgTypefilterChangedNo);	
	}
	/**
	 * Gets the reference for attribute flgTypefilterChangedYes.
	 * @return the flgTypefilterChangedYes attribute reference
	 */
	public ConditionReference getFlgTypefilterChangedYesReference() {
		return wsTypefilterChanged.getCondition(flgTypefilterChangedYes);	
	}

	/**
	 * Getter for flgTypefilterChangedYes attribute.
	 * @return flgTypefilterChangedYes attribute
	 */
	public boolean isFlgTypefilterChangedYes() {
		return getFlgTypefilterChangedYesReference().getValue();	
	}

	/**
	 * Setter for flgTypefilterChangedYes attribute.
	 * @param flgTypefilterChangedYes the new value of flgTypefilterChangedYes
	 */
	public void setFlgTypefilterChangedYes(boolean flgTypefilterChangedYes) {
		getFlgTypefilterChangedYesReference().setValue(flgTypefilterChangedYes);	
	}
	/**
	 * Gets the reference for attribute wsDescfilterChanged.
	 * @return the wsDescfilterChanged attribute reference
	 */
	public ElementaryRangeReference getWsDescfilterChangedReference() {
		return wsDescfilterChanged.getReference();
	}

	/**
	 * Getter for wsDescfilterChanged attribute.
	 * @return wsDescfilterChanged attribute
	 */
	public String getWsDescfilterChanged() {
		return wsDescfilterChanged.getValue();
	}

	/**
	 * Setter for wsDescfilterChanged attribute.
	 * @param wsDescfilterChanged the new value of wsDescfilterChanged
	 */
	public void setWsDescfilterChanged(String wsDescfilterChanged) {
		this.wsDescfilterChanged.setValue(wsDescfilterChanged);
	}
	/**
	 * Gets the reference for attribute flgDescfilterChangedNo.
	 * @return the flgDescfilterChangedNo attribute reference
	 */
	public ConditionReference getFlgDescfilterChangedNoReference() {
		return wsDescfilterChanged.getCondition(flgDescfilterChangedNo);	
	}

	/**
	 * Getter for flgDescfilterChangedNo attribute.
	 * @return flgDescfilterChangedNo attribute
	 */
	public boolean isFlgDescfilterChangedNo() {
		return getFlgDescfilterChangedNoReference().getValue();	
	}

	/**
	 * Setter for flgDescfilterChangedNo attribute.
	 * @param flgDescfilterChangedNo the new value of flgDescfilterChangedNo
	 */
	public void setFlgDescfilterChangedNo(boolean flgDescfilterChangedNo) {
		getFlgDescfilterChangedNoReference().setValue(flgDescfilterChangedNo);	
	}
	/**
	 * Gets the reference for attribute flgDescfilterChangedYes.
	 * @return the flgDescfilterChangedYes attribute reference
	 */
	public ConditionReference getFlgDescfilterChangedYesReference() {
		return wsDescfilterChanged.getCondition(flgDescfilterChangedYes);	
	}

	/**
	 * Getter for flgDescfilterChangedYes attribute.
	 * @return flgDescfilterChangedYes attribute
	 */
	public boolean isFlgDescfilterChangedYes() {
		return getFlgDescfilterChangedYesReference().getValue();	
	}

	/**
	 * Setter for flgDescfilterChangedYes attribute.
	 * @param flgDescfilterChangedYes the new value of flgDescfilterChangedYes
	 */
	public void setFlgDescfilterChangedYes(boolean flgDescfilterChangedYes) {
		getFlgDescfilterChangedYesReference().setValue(flgDescfilterChangedYes);	
	}
	/**
	 * Getter for flgRowDescrChangedNo attribute.
	 * @param indexes the indexes
	 * @return flgRowDescrChangedNo attribute
	 */
	public ConditionReference getItemFromFlgRowDescrChangedNo(Integer... indexes) {
		return wsRowRecordsChanged.getIndexedConditionReference(flgRowDescrChangedNo, indexes);
	}
	
	/**
	 * Indexed getter for flgRowDescrChangedNo attribute.
	 * @param indexes the indexes
	 * @return flgRowDescrChangedNo attribute
	 */
	public Boolean isItemFromFlgRowDescrChangedNo(Integer... indexes) {
		return wsRowRecordsChanged.getIndexedConditionReference(flgRowDescrChangedNo, indexes).getValue();
	}
	
	/**
	 * Indexed setter for flgRowDescrChangedNo attribute.
	 * @param flgRowDescrChangedNoValue the new value of flgRowDescrChangedNo for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromFlgRowDescrChangedNo(Boolean flgRowDescrChangedNoValue, Integer... indexes) {
		wsRowRecordsChanged.getIndexedConditionReference(flgRowDescrChangedNo, indexes).setValue(flgRowDescrChangedNoValue);
	}
	
	/**
	 * Getter for flgRowDescrChangedYes attribute.
	 * @param indexes the indexes
	 * @return flgRowDescrChangedYes attribute
	 */
	public ConditionReference getItemFromFlgRowDescrChangedYes(Integer... indexes) {
		return wsRowRecordsChanged.getIndexedConditionReference(flgRowDescrChangedYes, indexes);
	}
	
	/**
	 * Indexed getter for flgRowDescrChangedYes attribute.
	 * @param indexes the indexes
	 * @return flgRowDescrChangedYes attribute
	 */
	public Boolean isItemFromFlgRowDescrChangedYes(Integer... indexes) {
		return wsRowRecordsChanged.getIndexedConditionReference(flgRowDescrChangedYes, indexes).getValue();
	}
	
	/**
	 * Indexed setter for flgRowDescrChangedYes attribute.
	 * @param flgRowDescrChangedYesValue the new value of flgRowDescrChangedYes for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromFlgRowDescrChangedYes(Boolean flgRowDescrChangedYesValue, Integer... indexes) {
		wsRowRecordsChanged.getIndexedConditionReference(flgRowDescrChangedYes, indexes).setValue(flgRowDescrChangedYesValue);
	}
	
	/**
	 * Indexed getter for wsRowRecordsChanged attribute.
	 * @param indexes the indexes
	 * @return wsRowRecordsChanged attribute
	 */
	public ElementaryRangeReference getItemFromWsRowRecordsChangedReference(Integer... indexes) {
		return wsRowRecordsChanged.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsRowRecordsChanged attribute.
	 * @param indexes the indexes
	 * @return wsRowRecordsChanged attribute
	 */
	public String getItemFromWsRowRecordsChanged(Integer... indexes) {
		return wsRowRecordsChanged.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsRowRecordsChanged attribute.
	 * @param wsRowRecordsChanged the new value of wsRowRecordsChanged for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsRowRecordsChanged(String wsRowRecordsChanged,Integer... indexes) {
		this.wsRowRecordsChanged.setIndexedValue(wsRowRecordsChanged,indexes);
	}
	
	/**
	 * Collection size getter for wsRowRecordsChanged attribute.
	 * @return  the collection size for attributewsRowRecordsChanged
	 */
	public int getWsRowRecordsChangedSize(){
		return wsRowRecordsChanged.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsRowRecordsChanged attribute.
	 * @param indexes the indexes
	 * @return wsRowRecordsChanged attribute
	 */
	public ElementaryRangeReference getWsRowRecordsChangedReference() {
		return wsRowRecordsChanged.getReference();
	}
	
	/**
	 * Indexed getter for wsRowRecordsChanged attribute.
	 * @param indexes the indexes
	 * @return wsRowRecordsChanged attribute
	 */
	public String getWsRowRecordsChanged() {
		return wsRowRecordsChanged.getValue();
	}
	
	/**
	 * Indexed setter for wsRowRecordsChanged attribute.
	 * @param wsRowRecordsChanged the new value of wsRowRecordsChanged for given indexes
	 * @param indexes the indexes
	 */
	public void setWsRowRecordsChanged(String wsRowRecordsChanged) {
		this.wsRowRecordsChanged.setValue(wsRowRecordsChanged);
	}
	
	/**
	 * Gets the reference for attribute wsDeleteStatus.
	 * @return the wsDeleteStatus attribute reference
	 */
	public ElementaryRangeReference getWsDeleteStatusReference() {
		return wsDeleteStatus.getReference();
	}

	/**
	 * Getter for wsDeleteStatus attribute.
	 * @return wsDeleteStatus attribute
	 */
	public String getWsDeleteStatus() {
		return wsDeleteStatus.getValue();
	}

	/**
	 * Setter for wsDeleteStatus attribute.
	 * @param wsDeleteStatus the new value of wsDeleteStatus
	 */
	public void setWsDeleteStatus(String wsDeleteStatus) {
		this.wsDeleteStatus.setValue(wsDeleteStatus);
	}
	/**
	 * Gets the reference for attribute flgDeletedNo.
	 * @return the flgDeletedNo attribute reference
	 */
	public ConditionReference getFlgDeletedNoReference() {
		return wsDeleteStatus.getCondition(flgDeletedNo);	
	}

	/**
	 * Getter for flgDeletedNo attribute.
	 * @return flgDeletedNo attribute
	 */
	public boolean isFlgDeletedNo() {
		return getFlgDeletedNoReference().getValue();	
	}

	/**
	 * Setter for flgDeletedNo attribute.
	 * @param flgDeletedNo the new value of flgDeletedNo
	 */
	public void setFlgDeletedNo(boolean flgDeletedNo) {
		getFlgDeletedNoReference().setValue(flgDeletedNo);	
	}
	/**
	 * Gets the reference for attribute flgDeletedYes.
	 * @return the flgDeletedYes attribute reference
	 */
	public ConditionReference getFlgDeletedYesReference() {
		return wsDeleteStatus.getCondition(flgDeletedYes);	
	}

	/**
	 * Getter for flgDeletedYes attribute.
	 * @return flgDeletedYes attribute
	 */
	public boolean isFlgDeletedYes() {
		return getFlgDeletedYesReference().getValue();	
	}

	/**
	 * Setter for flgDeletedYes attribute.
	 * @param flgDeletedYes the new value of flgDeletedYes
	 */
	public void setFlgDeletedYes(boolean flgDeletedYes) {
		getFlgDeletedYesReference().setValue(flgDeletedYes);	
	}
	/**
	 * Gets the reference for attribute wsUpdateStatus.
	 * @return the wsUpdateStatus attribute reference
	 */
	public ElementaryRangeReference getWsUpdateStatusReference() {
		return wsUpdateStatus.getReference();
	}

	/**
	 * Getter for wsUpdateStatus attribute.
	 * @return wsUpdateStatus attribute
	 */
	public String getWsUpdateStatus() {
		return wsUpdateStatus.getValue();
	}

	/**
	 * Setter for wsUpdateStatus attribute.
	 * @param wsUpdateStatus the new value of wsUpdateStatus
	 */
	public void setWsUpdateStatus(String wsUpdateStatus) {
		this.wsUpdateStatus.setValue(wsUpdateStatus);
	}
	/**
	 * Gets the reference for attribute flgUpdatedNo.
	 * @return the flgUpdatedNo attribute reference
	 */
	public ConditionReference getFlgUpdatedNoReference() {
		return wsUpdateStatus.getCondition(flgUpdatedNo);	
	}

	/**
	 * Getter for flgUpdatedNo attribute.
	 * @return flgUpdatedNo attribute
	 */
	public boolean isFlgUpdatedNo() {
		return getFlgUpdatedNoReference().getValue();	
	}

	/**
	 * Setter for flgUpdatedNo attribute.
	 * @param flgUpdatedNo the new value of flgUpdatedNo
	 */
	public void setFlgUpdatedNo(boolean flgUpdatedNo) {
		getFlgUpdatedNoReference().setValue(flgUpdatedNo);	
	}
	/**
	 * Gets the reference for attribute flgUpdateCompleted.
	 * @return the flgUpdateCompleted attribute reference
	 */
	public ConditionReference getFlgUpdateCompletedReference() {
		return wsUpdateStatus.getCondition(flgUpdateCompleted);	
	}

	/**
	 * Getter for flgUpdateCompleted attribute.
	 * @return flgUpdateCompleted attribute
	 */
	public boolean isFlgUpdateCompleted() {
		return getFlgUpdateCompletedReference().getValue();	
	}

	/**
	 * Setter for flgUpdateCompleted attribute.
	 * @param flgUpdateCompleted the new value of flgUpdateCompleted
	 */
	public void setFlgUpdateCompleted(boolean flgUpdateCompleted) {
		getFlgUpdateCompletedReference().setValue(flgUpdateCompleted);	
	}
	/**
	 * Gets the reference for attribute wsRowSelectionChanged.
	 * @return the wsRowSelectionChanged attribute reference
	 */
	public ElementaryRangeReference getWsRowSelectionChangedReference() {
		return wsRowSelectionChanged.getReference();
	}

	/**
	 * Getter for wsRowSelectionChanged attribute.
	 * @return wsRowSelectionChanged attribute
	 */
	public String getWsRowSelectionChanged() {
		return wsRowSelectionChanged.getValue();
	}

	/**
	 * Setter for wsRowSelectionChanged attribute.
	 * @param wsRowSelectionChanged the new value of wsRowSelectionChanged
	 */
	public void setWsRowSelectionChanged(String wsRowSelectionChanged) {
		this.wsRowSelectionChanged.setValue(wsRowSelectionChanged);
	}
	/**
	 * Gets the reference for attribute flgRowSelectionChangedNo.
	 * @return the flgRowSelectionChangedNo attribute reference
	 */
	public ConditionReference getFlgRowSelectionChangedNoReference() {
		return wsRowSelectionChanged.getCondition(flgRowSelectionChangedNo);	
	}

	/**
	 * Getter for flgRowSelectionChangedNo attribute.
	 * @return flgRowSelectionChangedNo attribute
	 */
	public boolean isFlgRowSelectionChangedNo() {
		return getFlgRowSelectionChangedNoReference().getValue();	
	}

	/**
	 * Setter for flgRowSelectionChangedNo attribute.
	 * @param flgRowSelectionChangedNo the new value of flgRowSelectionChangedNo
	 */
	public void setFlgRowSelectionChangedNo(boolean flgRowSelectionChangedNo) {
		getFlgRowSelectionChangedNoReference().setValue(flgRowSelectionChangedNo);	
	}
	/**
	 * Gets the reference for attribute flgRowSelectionChangedYes.
	 * @return the flgRowSelectionChangedYes attribute reference
	 */
	public ConditionReference getFlgRowSelectionChangedYesReference() {
		return wsRowSelectionChanged.getCondition(flgRowSelectionChangedYes);	
	}

	/**
	 * Getter for flgRowSelectionChangedYes attribute.
	 * @return flgRowSelectionChangedYes attribute
	 */
	public boolean isFlgRowSelectionChangedYes() {
		return getFlgRowSelectionChangedYesReference().getValue();	
	}

	/**
	 * Setter for flgRowSelectionChangedYes attribute.
	 * @param flgRowSelectionChangedYes the new value of flgRowSelectionChangedYes
	 */
	public void setFlgRowSelectionChangedYes(boolean flgRowSelectionChangedYes) {
		getFlgRowSelectionChangedYesReference().setValue(flgRowSelectionChangedYes);	
	}
	/**
	 * Gets the reference for attribute wsBadSelectionAction.
	 * @return the wsBadSelectionAction attribute reference
	 */
	public ElementaryRangeReference getWsBadSelectionActionReference() {
		return wsBadSelectionAction.getReference();
	}

	/**
	 * Getter for wsBadSelectionAction attribute.
	 * @return wsBadSelectionAction attribute
	 */
	public String getWsBadSelectionAction() {
		return wsBadSelectionAction.getValue();
	}

	/**
	 * Setter for wsBadSelectionAction attribute.
	 * @param wsBadSelectionAction the new value of wsBadSelectionAction
	 */
	public void setWsBadSelectionAction(String wsBadSelectionAction) {
		this.wsBadSelectionAction.setValue(wsBadSelectionAction);
	}
	/**
	 * Gets the reference for attribute flgBadActionsSelectedNo.
	 * @return the flgBadActionsSelectedNo attribute reference
	 */
	public ConditionReference getFlgBadActionsSelectedNoReference() {
		return wsBadSelectionAction.getCondition(flgBadActionsSelectedNo);	
	}

	/**
	 * Getter for flgBadActionsSelectedNo attribute.
	 * @return flgBadActionsSelectedNo attribute
	 */
	public boolean isFlgBadActionsSelectedNo() {
		return getFlgBadActionsSelectedNoReference().getValue();	
	}

	/**
	 * Setter for flgBadActionsSelectedNo attribute.
	 * @param flgBadActionsSelectedNo the new value of flgBadActionsSelectedNo
	 */
	public void setFlgBadActionsSelectedNo(boolean flgBadActionsSelectedNo) {
		getFlgBadActionsSelectedNoReference().setValue(flgBadActionsSelectedNo);	
	}
	/**
	 * Gets the reference for attribute flgBadActionsSelectedYes.
	 * @return the flgBadActionsSelectedYes attribute reference
	 */
	public ConditionReference getFlgBadActionsSelectedYesReference() {
		return wsBadSelectionAction.getCondition(flgBadActionsSelectedYes);	
	}

	/**
	 * Getter for flgBadActionsSelectedYes attribute.
	 * @return flgBadActionsSelectedYes attribute
	 */
	public boolean isFlgBadActionsSelectedYes() {
		return getFlgBadActionsSelectedYesReference().getValue();	
	}

	/**
	 * Setter for flgBadActionsSelectedYes attribute.
	 * @param flgBadActionsSelectedYes the new value of flgBadActionsSelectedYes
	 */
	public void setFlgBadActionsSelectedYes(boolean flgBadActionsSelectedYes) {
		getFlgBadActionsSelectedYesReference().setValue(flgBadActionsSelectedYes);	
	}
	/**
	 * Gets the reference for attribute wsArrayDescriptionFlgs.
	 * @return the wsArrayDescriptionFlgs attribute reference
	 */
	public ElementaryRangeReference getWsArrayDescriptionFlgsReference() {
		return wsArrayDescriptionFlgs.getReference();
	}

	/**
	 * Getter for wsArrayDescriptionFlgs attribute.
	 * @return wsArrayDescriptionFlgs attribute
	 */
	public String getWsArrayDescriptionFlgs() {
		return wsArrayDescriptionFlgs.getValue();
	}

	/**
	 * Setter for wsArrayDescriptionFlgs attribute.
	 * @param wsArrayDescriptionFlgs the new value of wsArrayDescriptionFlgs
	 */
	public void setWsArrayDescriptionFlgs(String wsArrayDescriptionFlgs) {
		this.wsArrayDescriptionFlgs.setValue(wsArrayDescriptionFlgs);
	}
	/**
	 * Gets the reference for attribute flgRowDescriptionIsvalid.
	 * @return the flgRowDescriptionIsvalid attribute reference
	 */
	public ConditionReference getFlgRowDescriptionIsvalidReference() {
		return wsArrayDescriptionFlgs.getCondition(flgRowDescriptionIsvalid);	
	}

	/**
	 * Getter for flgRowDescriptionIsvalid attribute.
	 * @return flgRowDescriptionIsvalid attribute
	 */
	public boolean isFlgRowDescriptionIsvalid() {
		return getFlgRowDescriptionIsvalidReference().getValue();	
	}

	/**
	 * Setter for flgRowDescriptionIsvalid attribute.
	 * @param flgRowDescriptionIsvalid the new value of flgRowDescriptionIsvalid
	 */
	public void setFlgRowDescriptionIsvalid(boolean flgRowDescriptionIsvalid) {
		getFlgRowDescriptionIsvalidReference().setValue(flgRowDescriptionIsvalid);	
	}
	/**
	 * Gets the reference for attribute flgRowDescriptionNotOk.
	 * @return the flgRowDescriptionNotOk attribute reference
	 */
	public ConditionReference getFlgRowDescriptionNotOkReference() {
		return wsArrayDescriptionFlgs.getCondition(flgRowDescriptionNotOk);	
	}

	/**
	 * Getter for flgRowDescriptionNotOk attribute.
	 * @return flgRowDescriptionNotOk attribute
	 */
	public boolean isFlgRowDescriptionNotOk() {
		return getFlgRowDescriptionNotOkReference().getValue();	
	}

	/**
	 * Setter for flgRowDescriptionNotOk attribute.
	 * @param flgRowDescriptionNotOk the new value of flgRowDescriptionNotOk
	 */
	public void setFlgRowDescriptionNotOk(boolean flgRowDescriptionNotOk) {
		getFlgRowDescriptionNotOkReference().setValue(flgRowDescriptionNotOk);	
	}
	/**
	 * Gets the reference for attribute flgRowDescriptionBlank.
	 * @return the flgRowDescriptionBlank attribute reference
	 */
	public ConditionReference getFlgRowDescriptionBlankReference() {
		return wsArrayDescriptionFlgs.getCondition(flgRowDescriptionBlank);	
	}

	/**
	 * Getter for flgRowDescriptionBlank attribute.
	 * @return flgRowDescriptionBlank attribute
	 */
	public boolean isFlgRowDescriptionBlank() {
		return getFlgRowDescriptionBlankReference().getValue();	
	}

	/**
	 * Setter for flgRowDescriptionBlank attribute.
	 * @param flgRowDescriptionBlank the new value of flgRowDescriptionBlank
	 */
	public void setFlgRowDescriptionBlank(boolean flgRowDescriptionBlank) {
		getFlgRowDescriptionBlankReference().setValue(flgRowDescriptionBlank);	
	}
	/**
	 * Gets the reference for attribute wsDatachangedFlag.
	 * @return the wsDatachangedFlag attribute reference
	 */
	public ElementaryRangeReference getWsDatachangedFlagReference() {
		return wsDatachangedFlag.getReference();
	}

	/**
	 * Getter for wsDatachangedFlag attribute.
	 * @return wsDatachangedFlag attribute
	 */
	public String getWsDatachangedFlag() {
		return wsDatachangedFlag.getValue();
	}

	/**
	 * Setter for wsDatachangedFlag attribute.
	 * @param wsDatachangedFlag the new value of wsDatachangedFlag
	 */
	public void setWsDatachangedFlag(String wsDatachangedFlag) {
		this.wsDatachangedFlag.setValue(wsDatachangedFlag);
	}
	/**
	 * Gets the reference for attribute noChangesFound.
	 * @return the noChangesFound attribute reference
	 */
	public ConditionReference getNoChangesFoundReference() {
		return wsDatachangedFlag.getCondition(noChangesFound);	
	}

	/**
	 * Getter for noChangesFound attribute.
	 * @return noChangesFound attribute
	 */
	public boolean isNoChangesFound() {
		return getNoChangesFoundReference().getValue();	
	}

	/**
	 * Setter for noChangesFound attribute.
	 * @param noChangesFound the new value of noChangesFound
	 */
	public void setNoChangesFound(boolean noChangesFound) {
		getNoChangesFoundReference().setValue(noChangesFound);	
	}
	/**
	 * Gets the reference for attribute changesHaveOccurred.
	 * @return the changesHaveOccurred attribute reference
	 */
	public ConditionReference getChangesHaveOccurredReference() {
		return wsDatachangedFlag.getCondition(changesHaveOccurred);	
	}

	/**
	 * Getter for changesHaveOccurred attribute.
	 * @return changesHaveOccurred attribute
	 */
	public boolean isChangesHaveOccurred() {
		return getChangesHaveOccurredReference().getValue();	
	}

	/**
	 * Setter for changesHaveOccurred attribute.
	 * @param changesHaveOccurred the new value of changesHaveOccurred
	 */
	public void setChangesHaveOccurred(boolean changesHaveOccurred) {
		getChangesHaveOccurredReference().setValue(changesHaveOccurred);	
	}
	
	/**
	 * Gets the reference for attribute wsGenericEdits.
	 * @return the wsGenericEdits attribute reference
	 */
	public RangeReference getWsGenericEditsReference() {
		return wsGenericEdits.getReference();
	}	
				
	/**
	 * Setter for wsGenericEdits .
	 */
   	public void setWsGenericEdits(RangeReference reference) {
       	wsGenericEdits.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsEditVariableName.
	 * @return the wsEditVariableName attribute reference
	 */
	public ElementaryRangeReference getWsEditVariableNameReference() {
		return wsEditVariableName.getReference();
	}

	/**
	 * Getter for wsEditVariableName attribute.
	 * @return wsEditVariableName attribute
	 */
	public String getWsEditVariableName() {
		return wsEditVariableName.getValue();
	}

	/**
	 * Setter for wsEditVariableName attribute.
	 * @param wsEditVariableName the new value of wsEditVariableName
	 */
	public void setWsEditVariableName(String wsEditVariableName) {
		this.wsEditVariableName.setValue(wsEditVariableName);
	}
	/**
	 * Gets the reference for attribute wsEditAlphanumOnly.
	 * @return the wsEditAlphanumOnly attribute reference
	 */
	public ElementaryRangeReference getWsEditAlphanumOnlyReference() {
		return wsEditAlphanumOnly.getReference();
	}

	/**
	 * Getter for wsEditAlphanumOnly attribute.
	 * @return wsEditAlphanumOnly attribute
	 */
	public String getWsEditAlphanumOnly() {
		return wsEditAlphanumOnly.getValue();
	}

	/**
	 * Setter for wsEditAlphanumOnly attribute.
	 * @param wsEditAlphanumOnly the new value of wsEditAlphanumOnly
	 */
	public void setWsEditAlphanumOnly(String wsEditAlphanumOnly) {
		this.wsEditAlphanumOnly.setValue(wsEditAlphanumOnly);
	}
	/**
	 * Gets the reference for attribute wsEditAlphanumLength.
	 * @return the wsEditAlphanumLength attribute reference
	 */
	public ElementaryRangeReference getWsEditAlphanumLengthReference() {
		return wsEditAlphanumLength.getReference();
	}

	/**
	 * Getter for wsEditAlphanumLength attribute.
	 * @return wsEditAlphanumLength attribute
	 */
	public int getWsEditAlphanumLength() {
		return wsEditAlphanumLength.getValue();
	}

	/**
	 * Setter for wsEditAlphanumLength attribute.
	 * @param wsEditAlphanumLength the new value of wsEditAlphanumLength
	 */
	public void setWsEditAlphanumLength(int wsEditAlphanumLength) {
		this.wsEditAlphanumLength.setValue(wsEditAlphanumLength);
	}
	/**
	 * Gets the reference for attribute wsEditAlphanumOnlyFlags.
	 * @return the wsEditAlphanumOnlyFlags attribute reference
	 */
	public ElementaryRangeReference getWsEditAlphanumOnlyFlagsReference() {
		return wsEditAlphanumOnlyFlags.getReference();
	}

	/**
	 * Getter for wsEditAlphanumOnlyFlags attribute.
	 * @return wsEditAlphanumOnlyFlags attribute
	 */
	public String getWsEditAlphanumOnlyFlags() {
		return wsEditAlphanumOnlyFlags.getValue();
	}

	/**
	 * Setter for wsEditAlphanumOnlyFlags attribute.
	 * @param wsEditAlphanumOnlyFlags the new value of wsEditAlphanumOnlyFlags
	 */
	public void setWsEditAlphanumOnlyFlags(String wsEditAlphanumOnlyFlags) {
		this.wsEditAlphanumOnlyFlags.setValue(wsEditAlphanumOnlyFlags);
	}
	/**
	 * Gets the reference for attribute flgAlphnanumIsvalid.
	 * @return the flgAlphnanumIsvalid attribute reference
	 */
	public ConditionReference getFlgAlphnanumIsvalidReference() {
		return wsEditAlphanumOnlyFlags.getCondition(flgAlphnanumIsvalid);	
	}

	/**
	 * Getter for flgAlphnanumIsvalid attribute.
	 * @return flgAlphnanumIsvalid attribute
	 */
	public boolean isFlgAlphnanumIsvalid() {
		return getFlgAlphnanumIsvalidReference().getValue();	
	}

	/**
	 * Setter for flgAlphnanumIsvalid attribute.
	 * @param flgAlphnanumIsvalid the new value of flgAlphnanumIsvalid
	 */
	public void setFlgAlphnanumIsvalid(boolean flgAlphnanumIsvalid) {
		getFlgAlphnanumIsvalidReference().setValue(flgAlphnanumIsvalid);	
	}
	/**
	 * Gets the reference for attribute flgAlphnanumNotOk.
	 * @return the flgAlphnanumNotOk attribute reference
	 */
	public ConditionReference getFlgAlphnanumNotOkReference() {
		return wsEditAlphanumOnlyFlags.getCondition(flgAlphnanumNotOk);	
	}

	/**
	 * Getter for flgAlphnanumNotOk attribute.
	 * @return flgAlphnanumNotOk attribute
	 */
	public boolean isFlgAlphnanumNotOk() {
		return getFlgAlphnanumNotOkReference().getValue();	
	}

	/**
	 * Setter for flgAlphnanumNotOk attribute.
	 * @param flgAlphnanumNotOk the new value of flgAlphnanumNotOk
	 */
	public void setFlgAlphnanumNotOk(boolean flgAlphnanumNotOk) {
		getFlgAlphnanumNotOkReference().setValue(flgAlphnanumNotOk);	
	}
	/**
	 * Gets the reference for attribute flgAlphnanumBlank.
	 * @return the flgAlphnanumBlank attribute reference
	 */
	public ConditionReference getFlgAlphnanumBlankReference() {
		return wsEditAlphanumOnlyFlags.getCondition(flgAlphnanumBlank);	
	}

	/**
	 * Getter for flgAlphnanumBlank attribute.
	 * @return flgAlphnanumBlank attribute
	 */
	public boolean isFlgAlphnanumBlank() {
		return getFlgAlphnanumBlankReference().getValue();	
	}

	/**
	 * Setter for flgAlphnanumBlank attribute.
	 * @param flgAlphnanumBlank the new value of flgAlphnanumBlank
	 */
	public void setFlgAlphnanumBlank(boolean flgAlphnanumBlank) {
		getFlgAlphnanumBlankReference().setValue(flgAlphnanumBlank);	
	}
	
	/**
	 * Gets the reference for attribute wsOtherEditVars.
	 * @return the wsOtherEditVars attribute reference
	 */
	public RangeReference getWsOtherEditVarsReference() {
		return wsOtherEditVars.getReference();
	}	
				
	/**
	 * Setter for wsOtherEditVars .
	 */
   	public void setWsOtherEditVars(RangeReference reference) {
       	wsOtherEditVars.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsRecordsCount.
	 * @return the wsRecordsCount attribute reference
	 */
	public ElementaryRangeReference getWsRecordsCountReference() {
		return wsRecordsCount.getReference();
	}

	/**
	 * Getter for wsRecordsCount attribute.
	 * @return wsRecordsCount attribute
	 */
	public int getWsRecordsCount() {
		return wsRecordsCount.getValue();
	}

	/**
	 * Setter for wsRecordsCount attribute.
	 * @param wsRecordsCount the new value of wsRecordsCount
	 */
	public void setWsRecordsCount(int wsRecordsCount) {
		this.wsRecordsCount.setValue(wsRecordsCount);
	}
	
	/**
	 * Gets the reference for attribute wsScreenDataIn.
	 * @return the wsScreenDataIn attribute reference
	 */
	public RangeReference getWsScreenDataInReference() {
		return wsScreenDataIn.getReference();
	}	
				
	/**
	 * Setter for wsScreenDataIn .
	 */
   	public void setWsScreenDataIn(RangeReference reference) {
       	wsScreenDataIn.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsAllRowsIn.
	 * @return the wsAllRowsIn attribute reference
	 */
	public ElementaryRangeReference getWsAllRowsInReference() {
		return wsAllRowsIn.getReference();
	}

	/**
	 * Getter for wsAllRowsIn attribute.
	 * @return wsAllRowsIn attribute
	 */
	public String getWsAllRowsIn() {
		return wsAllRowsIn.getValue();
	}

	/**
	 * Setter for wsAllRowsIn attribute.
	 * @param wsAllRowsIn the new value of wsAllRowsIn
	 */
	public void setWsAllRowsIn(String wsAllRowsIn) {
		this.wsAllRowsIn.setValue(wsAllRowsIn);
	}
	/**
	 * Indexed getter for group wsScreenRowsIn attribute.
	 * @param indexes the indexes
	 * @return wsScreenRowsIn attribute
	 */
	public RangeReference getItemFromWsScreenRowsInReference(Integer... indexes){
		return wsScreenRowsIn.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsScreenRowsIn attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsScreenRowsIn( RangeReference rangeReference, Integer... indexes){
		wsScreenRowsIn.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsScreenRowsIn attribute.
	 * @return  the collection size for attribute wsScreenRowsIn
	 */
	public int getWsScreenRowsInSize(){	
		return wsScreenRowsIn.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsScreenRowsIn.
	 * @return the wsScreenRowsIn attribute reference
	 */
	public RangeReference getWsScreenRowsInReference() {
		return wsScreenRowsIn.getReference();
	}			
	
	/**
	 * Indexed getter for group wsEachRowIn attribute.
	 * @param indexes the indexes
	 * @return wsEachRowIn attribute
	 */
	public RangeReference getItemFromWsEachRowInReference(Integer... indexes){
		return wsEachRowIn.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsEachRowIn attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsEachRowIn( RangeReference rangeReference, Integer... indexes){
		wsEachRowIn.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsEachRowIn attribute.
	 * @return  the collection size for attribute wsEachRowIn
	 */
	public int getWsEachRowInSize(){	
		return wsEachRowIn.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsEachRowIn.
	 * @return the wsEachRowIn attribute reference
	 */
	public RangeReference getWsEachRowInReference() {
		return wsEachRowIn.getReference();
	}			
	
	/**
	 * Indexed getter for group wsEachTtypIn attribute.
	 * @param indexes the indexes
	 * @return wsEachTtypIn attribute
	 */
	public RangeReference getItemFromWsEachTtypInReference(Integer... indexes){
		return wsEachTtypIn.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsEachTtypIn attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsEachTtypIn( RangeReference rangeReference, Integer... indexes){
		wsEachTtypIn.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsEachTtypIn attribute.
	 * @return  the collection size for attribute wsEachTtypIn
	 */
	public int getWsEachTtypInSize(){	
		return wsEachTtypIn.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsEachTtypIn.
	 * @return the wsEachTtypIn attribute reference
	 */
	public RangeReference getWsEachTtypInReference() {
		return wsEachTtypIn.getReference();
	}			
	
	/**
	 * Indexed getter for wsRowTrCodeIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrCodeIn attribute
	 */
	public ElementaryRangeReference getItemFromWsRowTrCodeInReference(Integer... indexes) {
		return wsRowTrCodeIn.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsRowTrCodeIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrCodeIn attribute
	 */
	public String getItemFromWsRowTrCodeIn(Integer... indexes) {
		return wsRowTrCodeIn.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsRowTrCodeIn attribute.
	 * @param wsRowTrCodeIn the new value of wsRowTrCodeIn for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsRowTrCodeIn(String wsRowTrCodeIn,Integer... indexes) {
		this.wsRowTrCodeIn.setIndexedValue(wsRowTrCodeIn,indexes);
	}
	
	/**
	 * Collection size getter for wsRowTrCodeIn attribute.
	 * @return  the collection size for attributewsRowTrCodeIn
	 */
	public int getWsRowTrCodeInSize(){
		return wsRowTrCodeIn.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsRowTrCodeIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrCodeIn attribute
	 */
	public ElementaryRangeReference getWsRowTrCodeInReference() {
		return wsRowTrCodeIn.getReference();
	}
	
	/**
	 * Indexed getter for wsRowTrCodeIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrCodeIn attribute
	 */
	public String getWsRowTrCodeIn() {
		return wsRowTrCodeIn.getValue();
	}
	
	/**
	 * Indexed setter for wsRowTrCodeIn attribute.
	 * @param wsRowTrCodeIn the new value of wsRowTrCodeIn for given indexes
	 * @param indexes the indexes
	 */
	public void setWsRowTrCodeIn(String wsRowTrCodeIn) {
		this.wsRowTrCodeIn.setValue(wsRowTrCodeIn);
	}
	
	/**
	 * Indexed getter for wsRowTrDescIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrDescIn attribute
	 */
	public ElementaryRangeReference getItemFromWsRowTrDescInReference(Integer... indexes) {
		return wsRowTrDescIn.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsRowTrDescIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrDescIn attribute
	 */
	public String getItemFromWsRowTrDescIn(Integer... indexes) {
		return wsRowTrDescIn.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsRowTrDescIn attribute.
	 * @param wsRowTrDescIn the new value of wsRowTrDescIn for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsRowTrDescIn(String wsRowTrDescIn,Integer... indexes) {
		this.wsRowTrDescIn.setIndexedValue(wsRowTrDescIn,indexes);
	}
	
	/**
	 * Collection size getter for wsRowTrDescIn attribute.
	 * @return  the collection size for attributewsRowTrDescIn
	 */
	public int getWsRowTrDescInSize(){
		return wsRowTrDescIn.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsRowTrDescIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrDescIn attribute
	 */
	public ElementaryRangeReference getWsRowTrDescInReference() {
		return wsRowTrDescIn.getReference();
	}
	
	/**
	 * Indexed getter for wsRowTrDescIn attribute.
	 * @param indexes the indexes
	 * @return wsRowTrDescIn attribute
	 */
	public String getWsRowTrDescIn() {
		return wsRowTrDescIn.getValue();
	}
	
	/**
	 * Indexed setter for wsRowTrDescIn attribute.
	 * @param wsRowTrDescIn the new value of wsRowTrDescIn for given indexes
	 * @param indexes the indexes
	 */
	public void setWsRowTrDescIn(String wsRowTrDescIn) {
		this.wsRowTrDescIn.setValue(wsRowTrDescIn);
	}
	
	/**
	 * Gets the reference for attribute wsEditSelectCounter.
	 * @return the wsEditSelectCounter attribute reference
	 */
	public ElementaryRangeReference getWsEditSelectCounterReference() {
		return wsEditSelectCounter.getReference();
	}

	/**
	 * Getter for wsEditSelectCounter attribute.
	 * @return wsEditSelectCounter attribute
	 */
	public int getWsEditSelectCounter() {
		return wsEditSelectCounter.getValue();
	}

	/**
	 * Setter for wsEditSelectCounter attribute.
	 * @param wsEditSelectCounter the new value of wsEditSelectCounter
	 */
	public void setWsEditSelectCounter(int wsEditSelectCounter) {
		this.wsEditSelectCounter.setValue(wsEditSelectCounter);
	}
	/**
	 * Gets the reference for attribute wsEditSelectFlags.
	 * @return the wsEditSelectFlags attribute reference
	 */
	public ElementaryRangeReference getWsEditSelectFlagsReference() {
		return wsEditSelectFlags.getReference();
	}

	/**
	 * Getter for wsEditSelectFlags attribute.
	 * @return wsEditSelectFlags attribute
	 */
	public String getWsEditSelectFlags() {
		return wsEditSelectFlags.getValue();
	}

	/**
	 * Setter for wsEditSelectFlags attribute.
	 * @param wsEditSelectFlags the new value of wsEditSelectFlags
	 */
	public void setWsEditSelectFlags(String wsEditSelectFlags) {
		this.wsEditSelectFlags.setValue(wsEditSelectFlags);
	}
	/**
	 * Getter for selectOk attribute.
	 * @param indexes the indexes
	 * @return selectOk attribute
	 */
	public ConditionReference getItemFromSelectOk(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(selectOk, indexes);
	}
	
	/**
	 * Indexed getter for selectOk attribute.
	 * @param indexes the indexes
	 * @return selectOk attribute
	 */
	public Boolean isItemFromSelectOk(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(selectOk, indexes).getValue();
	}
	
	/**
	 * Indexed setter for selectOk attribute.
	 * @param selectOkValue the new value of selectOk for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromSelectOk(Boolean selectOkValue, Integer... indexes) {
		wsEditSelect.getIndexedConditionReference(selectOk, indexes).setValue(selectOkValue);
	}
	
	/**
	 * Getter for deleteRequestedOn attribute.
	 * @param indexes the indexes
	 * @return deleteRequestedOn attribute
	 */
	public ConditionReference getItemFromDeleteRequestedOn(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(deleteRequestedOn, indexes);
	}
	
	/**
	 * Indexed getter for deleteRequestedOn attribute.
	 * @param indexes the indexes
	 * @return deleteRequestedOn attribute
	 */
	public Boolean isItemFromDeleteRequestedOn(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(deleteRequestedOn, indexes).getValue();
	}
	
	/**
	 * Indexed setter for deleteRequestedOn attribute.
	 * @param deleteRequestedOnValue the new value of deleteRequestedOn for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromDeleteRequestedOn(Boolean deleteRequestedOnValue, Integer... indexes) {
		wsEditSelect.getIndexedConditionReference(deleteRequestedOn, indexes).setValue(deleteRequestedOnValue);
	}
	
	/**
	 * Getter for updateRequestedOn attribute.
	 * @param indexes the indexes
	 * @return updateRequestedOn attribute
	 */
	public ConditionReference getItemFromUpdateRequestedOn(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(updateRequestedOn, indexes);
	}
	
	/**
	 * Indexed getter for updateRequestedOn attribute.
	 * @param indexes the indexes
	 * @return updateRequestedOn attribute
	 */
	public Boolean isItemFromUpdateRequestedOn(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(updateRequestedOn, indexes).getValue();
	}
	
	/**
	 * Indexed setter for updateRequestedOn attribute.
	 * @param updateRequestedOnValue the new value of updateRequestedOn for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromUpdateRequestedOn(Boolean updateRequestedOnValue, Integer... indexes) {
		wsEditSelect.getIndexedConditionReference(updateRequestedOn, indexes).setValue(updateRequestedOnValue);
	}
	
	/**
	 * Getter for selectBlank attribute.
	 * @param indexes the indexes
	 * @return selectBlank attribute
	 */
	public ConditionReference getItemFromSelectBlank(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(selectBlank, indexes);
	}
	
	/**
	 * Indexed getter for selectBlank attribute.
	 * @param indexes the indexes
	 * @return selectBlank attribute
	 */
	public Boolean isItemFromSelectBlank(Integer... indexes) {
		return wsEditSelect.getIndexedConditionReference(selectBlank, indexes).getValue();
	}
	
	/**
	 * Indexed setter for selectBlank attribute.
	 * @param selectBlankValue the new value of selectBlank for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromSelectBlank(Boolean selectBlankValue, Integer... indexes) {
		wsEditSelect.getIndexedConditionReference(selectBlank, indexes).setValue(selectBlankValue);
	}
	
	/**
	 * Indexed getter for wsEditSelect attribute.
	 * @param indexes the indexes
	 * @return wsEditSelect attribute
	 */
	public ElementaryRangeReference getItemFromWsEditSelectReference(Integer... indexes) {
		return wsEditSelect.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsEditSelect attribute.
	 * @param indexes the indexes
	 * @return wsEditSelect attribute
	 */
	public String getItemFromWsEditSelect(Integer... indexes) {
		return wsEditSelect.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsEditSelect attribute.
	 * @param wsEditSelect the new value of wsEditSelect for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsEditSelect(String wsEditSelect,Integer... indexes) {
		this.wsEditSelect.setIndexedValue(wsEditSelect,indexes);
	}
	
	/**
	 * Collection size getter for wsEditSelect attribute.
	 * @return  the collection size for attributewsEditSelect
	 */
	public int getWsEditSelectSize(){
		return wsEditSelect.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsEditSelect attribute.
	 * @param indexes the indexes
	 * @return wsEditSelect attribute
	 */
	public ElementaryRangeReference getWsEditSelectReference() {
		return wsEditSelect.getReference();
	}
	
	/**
	 * Indexed getter for wsEditSelect attribute.
	 * @param indexes the indexes
	 * @return wsEditSelect attribute
	 */
	public String getWsEditSelect() {
		return wsEditSelect.getValue();
	}
	
	/**
	 * Indexed setter for wsEditSelect attribute.
	 * @param wsEditSelect the new value of wsEditSelect for given indexes
	 * @param indexes the indexes
	 */
	public void setWsEditSelect(String wsEditSelect) {
		this.wsEditSelect.setValue(wsEditSelect);
	}
	
	/**
	 * Gets the reference for attribute wsEditSelectErrorFlags.
	 * @return the wsEditSelectErrorFlags attribute reference
	 */
	public ElementaryRangeReference getWsEditSelectErrorFlagsReference() {
		return wsEditSelectErrorFlags.getReference();
	}

	/**
	 * Getter for wsEditSelectErrorFlags attribute.
	 * @return wsEditSelectErrorFlags attribute
	 */
	public String getWsEditSelectErrorFlags() {
		return wsEditSelectErrorFlags.getValue();
	}

	/**
	 * Setter for wsEditSelectErrorFlags attribute.
	 * @param wsEditSelectErrorFlags the new value of wsEditSelectErrorFlags
	 */
	public void setWsEditSelectErrorFlags(String wsEditSelectErrorFlags) {
		this.wsEditSelectErrorFlags.setValue(wsEditSelectErrorFlags);
	}
	/**
	 * Indexed getter for group wsEditSelectErrors attribute.
	 * @param indexes the indexes
	 * @return wsEditSelectErrors attribute
	 */
	public RangeReference getItemFromWsEditSelectErrorsReference(Integer... indexes){
		return wsEditSelectErrors.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsEditSelectErrors attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsEditSelectErrors( RangeReference rangeReference, Integer... indexes){
		wsEditSelectErrors.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsEditSelectErrors attribute.
	 * @return  the collection size for attribute wsEditSelectErrors
	 */
	public int getWsEditSelectErrorsSize(){	
		return wsEditSelectErrors.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsEditSelectErrors.
	 * @return the wsEditSelectErrors attribute reference
	 */
	public RangeReference getWsEditSelectErrorsReference() {
		return wsEditSelectErrors.getReference();
	}			
	
	/**
	 * Indexed getter for wsRowTrtselectError attribute.
	 * @param indexes the indexes
	 * @return wsRowTrtselectError attribute
	 */
	public ElementaryRangeReference getItemFromWsRowTrtselectErrorReference(Integer... indexes) {
		return wsRowTrtselectError.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsRowTrtselectError attribute.
	 * @param indexes the indexes
	 * @return wsRowTrtselectError attribute
	 */
	public String getItemFromWsRowTrtselectError(Integer... indexes) {
		return wsRowTrtselectError.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsRowTrtselectError attribute.
	 * @param wsRowTrtselectError the new value of wsRowTrtselectError for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsRowTrtselectError(String wsRowTrtselectError,Integer... indexes) {
		this.wsRowTrtselectError.setIndexedValue(wsRowTrtselectError,indexes);
	}
	
	/**
	 * Collection size getter for wsRowTrtselectError attribute.
	 * @return  the collection size for attributewsRowTrtselectError
	 */
	public int getWsRowTrtselectErrorSize(){
		return wsRowTrtselectError.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsRowTrtselectError attribute.
	 * @param indexes the indexes
	 * @return wsRowTrtselectError attribute
	 */
	public ElementaryRangeReference getWsRowTrtselectErrorReference() {
		return wsRowTrtselectError.getReference();
	}
	
	/**
	 * Indexed getter for wsRowTrtselectError attribute.
	 * @param indexes the indexes
	 * @return wsRowTrtselectError attribute
	 */
	public String getWsRowTrtselectError() {
		return wsRowTrtselectError.getValue();
	}
	
	/**
	 * Indexed setter for wsRowTrtselectError attribute.
	 * @param wsRowTrtselectError the new value of wsRowTrtselectError for given indexes
	 * @param indexes the indexes
	 */
	public void setWsRowTrtselectError(String wsRowTrtselectError) {
		this.wsRowTrtselectError.setValue(wsRowTrtselectError);
	}
	
	/**
	 * Getter for wsRowSelectError attribute.
	 * @param indexes the indexes
	 * @return wsRowSelectError attribute
	 */
	public ConditionReference getItemFromWsRowSelectError(Integer... indexes) {
		return wsRowTrtselectError.getIndexedConditionReference(wsRowSelectError, indexes);
	}
	
	/**
	 * Indexed getter for wsRowSelectError attribute.
	 * @param indexes the indexes
	 * @return wsRowSelectError attribute
	 */
	public Boolean isItemFromWsRowSelectError(Integer... indexes) {
		return wsRowTrtselectError.getIndexedConditionReference(wsRowSelectError, indexes).getValue();
	}
	
	/**
	 * Indexed setter for wsRowSelectError attribute.
	 * @param wsRowSelectErrorValue the new value of wsRowSelectError for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsRowSelectError(Boolean wsRowSelectErrorValue, Integer... indexes) {
		wsRowTrtselectError.getIndexedConditionReference(wsRowSelectError, indexes).setValue(wsRowSelectErrorValue);
	}
	
	
	/**
	 * Gets the reference for attribute wsSubscriptVars.
	 * @return the wsSubscriptVars attribute reference
	 */
	public RangeReference getWsSubscriptVarsReference() {
		return wsSubscriptVars.getReference();
	}	
				
	/**
	 * Setter for wsSubscriptVars .
	 */
   	public void setWsSubscriptVars(RangeReference reference) {
       	wsSubscriptVars.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute i.
	 * @return the i attribute reference
	 */
	public ElementaryRangeReference getIReference() {
		return i.getReference();
	}

	/**
	 * Getter for i attribute.
	 * @return i attribute
	 */
	public int getI() {
		return i.getValue();
	}

	/**
	 * Setter for i attribute.
	 * @param i the new value of i
	 */
	public void setI(int i) {
		this.i.setValue(i);
	}
	/**
	 * Gets the reference for attribute iSelected.
	 * @return the iSelected attribute reference
	 */
	public ElementaryRangeReference getISelectedReference() {
		return iSelected.getReference();
	}

	/**
	 * Getter for iSelected attribute.
	 * @return iSelected attribute
	 */
	public int getISelected() {
		return iSelected.getValue();
	}

	/**
	 * Setter for iSelected attribute.
	 * @param iSelected the new value of iSelected
	 */
	public void setISelected(int iSelected) {
		this.iSelected.setValue(iSelected);
	}
	
	/**
	 * Gets the reference for attribute wsActionsSelected.
	 * @return the wsActionsSelected attribute reference
	 */
	public RangeReference getWsActionsSelectedReference() {
		return wsActionsSelected.getReference();
	}	
				
	/**
	 * Setter for wsActionsSelected .
	 */
   	public void setWsActionsSelected(RangeReference reference) {
       	wsActionsSelected.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsActionsRequested.
	 * @return the wsActionsRequested attribute reference
	 */
	public ElementaryRangeReference getWsActionsRequestedReference() {
		return wsActionsRequested.getReference();
	}

	/**
	 * Getter for wsActionsRequested attribute.
	 * @return wsActionsRequested attribute
	 */
	public int getWsActionsRequested() {
		return wsActionsRequested.getValue();
	}

	/**
	 * Setter for wsActionsRequested attribute.
	 * @param wsActionsRequested the new value of wsActionsRequested
	 */
	public void setWsActionsRequested(int wsActionsRequested) {
		this.wsActionsRequested.setValue(wsActionsRequested);
	}
	/**
	 * Gets the reference for attribute wsOnly1Action.
	 * @return the wsOnly1Action attribute reference
	 */
	public ConditionReference getWsOnly1ActionReference() {
		return wsActionsRequested.getCondition(wsOnly1Action);	
	}

	/**
	 * Getter for wsOnly1Action attribute.
	 * @return wsOnly1Action attribute
	 */
	public boolean isWsOnly1Action() {
		return getWsOnly1ActionReference().getValue();	
	}

	/**
	 * Setter for wsOnly1Action attribute.
	 * @param wsOnly1Action the new value of wsOnly1Action
	 */
	public void setWsOnly1Action(boolean wsOnly1Action) {
		getWsOnly1ActionReference().setValue(wsOnly1Action);	
	}
	/**
	 * Gets the reference for attribute wsMorethan1action.
	 * @return the wsMorethan1action attribute reference
	 */
	public ConditionReference getWsMorethan1actionReference() {
		return wsActionsRequested.getCondition(wsMorethan1action);	
	}

	/**
	 * Getter for wsMorethan1action attribute.
	 * @return wsMorethan1action attribute
	 */
	public boolean isWsMorethan1action() {
		return getWsMorethan1actionReference().getValue();	
	}

	/**
	 * Setter for wsMorethan1action attribute.
	 * @param wsMorethan1action the new value of wsMorethan1action
	 */
	public void setWsMorethan1action(boolean wsMorethan1action) {
		getWsMorethan1actionReference().setValue(wsMorethan1action);	
	}
	/**
	 * Gets the reference for attribute wsDeletesRequested.
	 * @return the wsDeletesRequested attribute reference
	 */
	public ElementaryRangeReference getWsDeletesRequestedReference() {
		return wsDeletesRequested.getReference();
	}

	/**
	 * Getter for wsDeletesRequested attribute.
	 * @return wsDeletesRequested attribute
	 */
	public int getWsDeletesRequested() {
		return wsDeletesRequested.getValue();
	}

	/**
	 * Setter for wsDeletesRequested attribute.
	 * @param wsDeletesRequested the new value of wsDeletesRequested
	 */
	public void setWsDeletesRequested(int wsDeletesRequested) {
		this.wsDeletesRequested.setValue(wsDeletesRequested);
	}
	/**
	 * Gets the reference for attribute wsUpdatesRequested.
	 * @return the wsUpdatesRequested attribute reference
	 */
	public ElementaryRangeReference getWsUpdatesRequestedReference() {
		return wsUpdatesRequested.getReference();
	}

	/**
	 * Getter for wsUpdatesRequested attribute.
	 * @return wsUpdatesRequested attribute
	 */
	public int getWsUpdatesRequested() {
		return wsUpdatesRequested.getValue();
	}

	/**
	 * Setter for wsUpdatesRequested attribute.
	 * @param wsUpdatesRequested the new value of wsUpdatesRequested
	 */
	public void setWsUpdatesRequested(int wsUpdatesRequested) {
		this.wsUpdatesRequested.setValue(wsUpdatesRequested);
	}
	/**
	 * Gets the reference for attribute wsNoActionsSelected.
	 * @return the wsNoActionsSelected attribute reference
	 */
	public ElementaryRangeReference getWsNoActionsSelectedReference() {
		return wsNoActionsSelected.getReference();
	}

	/**
	 * Getter for wsNoActionsSelected attribute.
	 * @return wsNoActionsSelected attribute
	 */
	public int getWsNoActionsSelected() {
		return wsNoActionsSelected.getValue();
	}

	/**
	 * Setter for wsNoActionsSelected attribute.
	 * @param wsNoActionsSelected the new value of wsNoActionsSelected
	 */
	public void setWsNoActionsSelected(int wsNoActionsSelected) {
		this.wsNoActionsSelected.setValue(wsNoActionsSelected);
	}
	/**
	 * Gets the reference for attribute wsValidActionsSelected.
	 * @return the wsValidActionsSelected attribute reference
	 */
	public ElementaryRangeReference getWsValidActionsSelectedReference() {
		return wsValidActionsSelected.getReference();
	}

	/**
	 * Getter for wsValidActionsSelected attribute.
	 * @return wsValidActionsSelected attribute
	 */
	public int getWsValidActionsSelected() {
		return wsValidActionsSelected.getValue();
	}

	/**
	 * Setter for wsValidActionsSelected attribute.
	 * @param wsValidActionsSelected the new value of wsValidActionsSelected
	 */
	public void setWsValidActionsSelected(int wsValidActionsSelected) {
		this.wsValidActionsSelected.setValue(wsValidActionsSelected);
	}
	/**
	 * Gets the reference for attribute wsOnly1ValidAction.
	 * @return the wsOnly1ValidAction attribute reference
	 */
	public ConditionReference getWsOnly1ValidActionReference() {
		return wsValidActionsSelected.getCondition(wsOnly1ValidAction);	
	}

	/**
	 * Getter for wsOnly1ValidAction attribute.
	 * @return wsOnly1ValidAction attribute
	 */
	public boolean isWsOnly1ValidAction() {
		return getWsOnly1ValidActionReference().getValue();	
	}

	/**
	 * Setter for wsOnly1ValidAction attribute.
	 * @param wsOnly1ValidAction the new value of wsOnly1ValidAction
	 */
	public void setWsOnly1ValidAction(boolean wsOnly1ValidAction) {
		getWsOnly1ValidActionReference().setValue(wsOnly1ValidAction);	
	}
	
	/**
	 * Gets the reference for attribute cicsOutputEditVars.
	 * @return the cicsOutputEditVars attribute reference
	 */
	public RangeReference getCicsOutputEditVarsReference() {
		return cicsOutputEditVars.getReference();
	}	
				
	/**
	 * Setter for cicsOutputEditVars .
	 */
   	public void setCicsOutputEditVars(RangeReference reference) {
       	cicsOutputEditVars.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute tranTypeCdX.
	 * @return the tranTypeCdX attribute reference
	 */
	public ElementaryRangeReference getTranTypeCdXReference() {
		return tranTypeCdX.getReference();
	}

	/**
	 * Getter for tranTypeCdX attribute.
	 * @return tranTypeCdX attribute
	 */
	public String getTranTypeCdX() {
		return tranTypeCdX.getValue();
	}

	/**
	 * Setter for tranTypeCdX attribute.
	 * @param tranTypeCdX the new value of tranTypeCdX
	 */
	public void setTranTypeCdX(String tranTypeCdX) {
		this.tranTypeCdX.setValue(tranTypeCdX);
	}
	/**
	 * Gets the reference for attribute tranTypeCdN.
	 * @return the tranTypeCdN attribute reference
	 */
	public ElementaryRangeReference getTranTypeCdNReference() {
		return tranTypeCdN.getReference();
	}

	/**
	 * Getter for tranTypeCdN attribute.
	 * @return tranTypeCdN attribute
	 */
	public int getTranTypeCdN() {
		return tranTypeCdN.getValue();
	}

	/**
	 * Setter for tranTypeCdN attribute.
	 * @param tranTypeCdN the new value of tranTypeCdN
	 */
	public void setTranTypeCdN(int tranTypeCdN) {
		this.tranTypeCdN.setValue(tranTypeCdN);
	}
	/**
	 * Gets the reference for attribute flgProtectSelectRows.
	 * @return the flgProtectSelectRows attribute reference
	 */
	public ElementaryRangeReference getFlgProtectSelectRowsReference() {
		return flgProtectSelectRows.getReference();
	}

	/**
	 * Getter for flgProtectSelectRows attribute.
	 * @return flgProtectSelectRows attribute
	 */
	public String getFlgProtectSelectRows() {
		return flgProtectSelectRows.getValue();
	}

	/**
	 * Setter for flgProtectSelectRows attribute.
	 * @param flgProtectSelectRows the new value of flgProtectSelectRows
	 */
	public void setFlgProtectSelectRows(String flgProtectSelectRows) {
		this.flgProtectSelectRows.setValue(flgProtectSelectRows);
	}
	/**
	 * Gets the reference for attribute flgProtectSelectRowsNo.
	 * @return the flgProtectSelectRowsNo attribute reference
	 */
	public ConditionReference getFlgProtectSelectRowsNoReference() {
		return flgProtectSelectRows.getCondition(flgProtectSelectRowsNo);	
	}

	/**
	 * Getter for flgProtectSelectRowsNo attribute.
	 * @return flgProtectSelectRowsNo attribute
	 */
	public boolean isFlgProtectSelectRowsNo() {
		return getFlgProtectSelectRowsNoReference().getValue();	
	}

	/**
	 * Setter for flgProtectSelectRowsNo attribute.
	 * @param flgProtectSelectRowsNo the new value of flgProtectSelectRowsNo
	 */
	public void setFlgProtectSelectRowsNo(boolean flgProtectSelectRowsNo) {
		getFlgProtectSelectRowsNoReference().setValue(flgProtectSelectRowsNo);	
	}
	/**
	 * Gets the reference for attribute flgProtectSelectRowsYes.
	 * @return the flgProtectSelectRowsYes attribute reference
	 */
	public ConditionReference getFlgProtectSelectRowsYesReference() {
		return flgProtectSelectRows.getCondition(flgProtectSelectRowsYes);	
	}

	/**
	 * Getter for flgProtectSelectRowsYes attribute.
	 * @return flgProtectSelectRowsYes attribute
	 */
	public boolean isFlgProtectSelectRowsYes() {
		return getFlgProtectSelectRowsYesReference().getValue();	
	}

	/**
	 * Setter for flgProtectSelectRowsYes attribute.
	 * @param flgProtectSelectRowsYes the new value of flgProtectSelectRowsYes
	 */
	public void setFlgProtectSelectRowsYes(boolean flgProtectSelectRowsYes) {
		getFlgProtectSelectRowsYesReference().setValue(flgProtectSelectRowsYes);	
	}
	/**
	 * Gets the reference for attribute wsLongMsg.
	 * @return the wsLongMsg attribute reference
	 */
	public ElementaryRangeReference getWsLongMsgReference() {
		return wsLongMsg.getReference();
	}

	/**
	 * Getter for wsLongMsg attribute.
	 * @return wsLongMsg attribute
	 */
	public String getWsLongMsg() {
		return wsLongMsg.getValue();
	}

	/**
	 * Setter for wsLongMsg attribute.
	 * @param wsLongMsg the new value of wsLongMsg
	 */
	public void setWsLongMsg(String wsLongMsg) {
		this.wsLongMsg.setValue(wsLongMsg);
	}
	/**
	 * Gets the reference for attribute wsInfoMsg.
	 * @return the wsInfoMsg attribute reference
	 */
	public ElementaryRangeReference getWsInfoMsgReference() {
		return wsInfoMsg.getReference();
	}

	/**
	 * Getter for wsInfoMsg attribute.
	 * @return wsInfoMsg attribute
	 */
	public String getWsInfoMsg() {
		return wsInfoMsg.getValue();
	}

	/**
	 * Setter for wsInfoMsg attribute.
	 * @param wsInfoMsg the new value of wsInfoMsg
	 */
	public void setWsInfoMsg(String wsInfoMsg) {
		this.wsInfoMsg.setValue(wsInfoMsg);
	}
	/**
	 * Gets the reference for attribute wsNoInfoMessage.
	 * @return the wsNoInfoMessage attribute reference
	 */
	public ConditionReference getWsNoInfoMessageReference() {
		return wsInfoMsg.getCondition(wsNoInfoMessage);	
	}

	/**
	 * Getter for wsNoInfoMessage attribute.
	 * @return wsNoInfoMessage attribute
	 */
	public boolean isWsNoInfoMessage() {
		return getWsNoInfoMessageReference().getValue();	
	}

	/**
	 * Setter for wsNoInfoMessage attribute.
	 * @param wsNoInfoMessage the new value of wsNoInfoMessage
	 */
	public void setWsNoInfoMessage(boolean wsNoInfoMessage) {
		getWsNoInfoMessageReference().setValue(wsNoInfoMessage);	
	}
	/**
	 * Gets the reference for attribute wsInformRecActions.
	 * @return the wsInformRecActions attribute reference
	 */
	public ConditionReference getWsInformRecActionsReference() {
		return wsInfoMsg.getCondition(wsInformRecActions);	
	}

	/**
	 * Getter for wsInformRecActions attribute.
	 * @return wsInformRecActions attribute
	 */
	public boolean isWsInformRecActions() {
		return getWsInformRecActionsReference().getValue();	
	}

	/**
	 * Setter for wsInformRecActions attribute.
	 * @param wsInformRecActions the new value of wsInformRecActions
	 */
	public void setWsInformRecActions(boolean wsInformRecActions) {
		getWsInformRecActionsReference().setValue(wsInformRecActions);	
	}
	/**
	 * Gets the reference for attribute wsInformDelete.
	 * @return the wsInformDelete attribute reference
	 */
	public ConditionReference getWsInformDeleteReference() {
		return wsInfoMsg.getCondition(wsInformDelete);	
	}

	/**
	 * Getter for wsInformDelete attribute.
	 * @return wsInformDelete attribute
	 */
	public boolean isWsInformDelete() {
		return getWsInformDeleteReference().getValue();	
	}

	/**
	 * Setter for wsInformDelete attribute.
	 * @param wsInformDelete the new value of wsInformDelete
	 */
	public void setWsInformDelete(boolean wsInformDelete) {
		getWsInformDeleteReference().setValue(wsInformDelete);	
	}
	/**
	 * Gets the reference for attribute wsInformUpdate.
	 * @return the wsInformUpdate attribute reference
	 */
	public ConditionReference getWsInformUpdateReference() {
		return wsInfoMsg.getCondition(wsInformUpdate);	
	}

	/**
	 * Getter for wsInformUpdate attribute.
	 * @return wsInformUpdate attribute
	 */
	public boolean isWsInformUpdate() {
		return getWsInformUpdateReference().getValue();	
	}

	/**
	 * Setter for wsInformUpdate attribute.
	 * @param wsInformUpdate the new value of wsInformUpdate
	 */
	public void setWsInformUpdate(boolean wsInformUpdate) {
		getWsInformUpdateReference().setValue(wsInformUpdate);	
	}
	/**
	 * Gets the reference for attribute wsInformDeleteSuccess.
	 * @return the wsInformDeleteSuccess attribute reference
	 */
	public ConditionReference getWsInformDeleteSuccessReference() {
		return wsInfoMsg.getCondition(wsInformDeleteSuccess);	
	}

	/**
	 * Getter for wsInformDeleteSuccess attribute.
	 * @return wsInformDeleteSuccess attribute
	 */
	public boolean isWsInformDeleteSuccess() {
		return getWsInformDeleteSuccessReference().getValue();	
	}

	/**
	 * Setter for wsInformDeleteSuccess attribute.
	 * @param wsInformDeleteSuccess the new value of wsInformDeleteSuccess
	 */
	public void setWsInformDeleteSuccess(boolean wsInformDeleteSuccess) {
		getWsInformDeleteSuccessReference().setValue(wsInformDeleteSuccess);	
	}
	/**
	 * Gets the reference for attribute wsInformUpdateSuccess.
	 * @return the wsInformUpdateSuccess attribute reference
	 */
	public ConditionReference getWsInformUpdateSuccessReference() {
		return wsInfoMsg.getCondition(wsInformUpdateSuccess);	
	}

	/**
	 * Getter for wsInformUpdateSuccess attribute.
	 * @return wsInformUpdateSuccess attribute
	 */
	public boolean isWsInformUpdateSuccess() {
		return getWsInformUpdateSuccessReference().getValue();	
	}

	/**
	 * Setter for wsInformUpdateSuccess attribute.
	 * @param wsInformUpdateSuccess the new value of wsInformUpdateSuccess
	 */
	public void setWsInformUpdateSuccess(boolean wsInformUpdateSuccess) {
		getWsInformUpdateSuccessReference().setValue(wsInformUpdateSuccess);	
	}
	/**
	 * Gets the reference for attribute wsReturnMsg.
	 * @return the wsReturnMsg attribute reference
	 */
	public ElementaryRangeReference getWsReturnMsgReference() {
		return wsReturnMsg.getReference();
	}

	/**
	 * Getter for wsReturnMsg attribute.
	 * @return wsReturnMsg attribute
	 */
	public String getWsReturnMsg() {
		return wsReturnMsg.getValue();
	}

	/**
	 * Setter for wsReturnMsg attribute.
	 * @param wsReturnMsg the new value of wsReturnMsg
	 */
	public void setWsReturnMsg(String wsReturnMsg) {
		this.wsReturnMsg.setValue(wsReturnMsg);
	}
	/**
	 * Gets the reference for attribute wsReturnMsgOff.
	 * @return the wsReturnMsgOff attribute reference
	 */
	public ConditionReference getWsReturnMsgOffReference() {
		return wsReturnMsg.getCondition(wsReturnMsgOff);	
	}

	/**
	 * Getter for wsReturnMsgOff attribute.
	 * @return wsReturnMsgOff attribute
	 */
	public boolean isWsReturnMsgOff() {
		return getWsReturnMsgOffReference().getValue();	
	}

	/**
	 * Setter for wsReturnMsgOff attribute.
	 * @param wsReturnMsgOff the new value of wsReturnMsgOff
	 */
	public void setWsReturnMsgOff(boolean wsReturnMsgOff) {
		getWsReturnMsgOffReference().setValue(wsReturnMsgOff);	
	}
	/**
	 * Gets the reference for attribute wsExitMessage.
	 * @return the wsExitMessage attribute reference
	 */
	public ConditionReference getWsExitMessageReference() {
		return wsReturnMsg.getCondition(wsExitMessage);	
	}

	/**
	 * Getter for wsExitMessage attribute.
	 * @return wsExitMessage attribute
	 */
	public boolean isWsExitMessage() {
		return getWsExitMessageReference().getValue();	
	}

	/**
	 * Setter for wsExitMessage attribute.
	 * @param wsExitMessage the new value of wsExitMessage
	 */
	public void setWsExitMessage(boolean wsExitMessage) {
		getWsExitMessageReference().setValue(wsExitMessage);	
	}
	/**
	 * Gets the reference for attribute wsMesgNoRecordsFound.
	 * @return the wsMesgNoRecordsFound attribute reference
	 */
	public ConditionReference getWsMesgNoRecordsFoundReference() {
		return wsReturnMsg.getCondition(wsMesgNoRecordsFound);	
	}

	/**
	 * Getter for wsMesgNoRecordsFound attribute.
	 * @return wsMesgNoRecordsFound attribute
	 */
	public boolean isWsMesgNoRecordsFound() {
		return getWsMesgNoRecordsFoundReference().getValue();	
	}

	/**
	 * Setter for wsMesgNoRecordsFound attribute.
	 * @param wsMesgNoRecordsFound the new value of wsMesgNoRecordsFound
	 */
	public void setWsMesgNoRecordsFound(boolean wsMesgNoRecordsFound) {
		getWsMesgNoRecordsFoundReference().setValue(wsMesgNoRecordsFound);	
	}
	/**
	 * Gets the reference for attribute wsMesgNoMoreRecords.
	 * @return the wsMesgNoMoreRecords attribute reference
	 */
	public ConditionReference getWsMesgNoMoreRecordsReference() {
		return wsReturnMsg.getCondition(wsMesgNoMoreRecords);	
	}

	/**
	 * Getter for wsMesgNoMoreRecords attribute.
	 * @return wsMesgNoMoreRecords attribute
	 */
	public boolean isWsMesgNoMoreRecords() {
		return getWsMesgNoMoreRecordsReference().getValue();	
	}

	/**
	 * Setter for wsMesgNoMoreRecords attribute.
	 * @param wsMesgNoMoreRecords the new value of wsMesgNoMoreRecords
	 */
	public void setWsMesgNoMoreRecords(boolean wsMesgNoMoreRecords) {
		getWsMesgNoMoreRecordsReference().setValue(wsMesgNoMoreRecords);	
	}
	/**
	 * Gets the reference for attribute wsMesgMoreThan1Action.
	 * @return the wsMesgMoreThan1Action attribute reference
	 */
	public ConditionReference getWsMesgMoreThan1ActionReference() {
		return wsReturnMsg.getCondition(wsMesgMoreThan1Action);	
	}

	/**
	 * Getter for wsMesgMoreThan1Action attribute.
	 * @return wsMesgMoreThan1Action attribute
	 */
	public boolean isWsMesgMoreThan1Action() {
		return getWsMesgMoreThan1ActionReference().getValue();	
	}

	/**
	 * Setter for wsMesgMoreThan1Action attribute.
	 * @param wsMesgMoreThan1Action the new value of wsMesgMoreThan1Action
	 */
	public void setWsMesgMoreThan1Action(boolean wsMesgMoreThan1Action) {
		getWsMesgMoreThan1ActionReference().setValue(wsMesgMoreThan1Action);	
	}
	/**
	 * Gets the reference for attribute wsMesgInvalidActionCode.
	 * @return the wsMesgInvalidActionCode attribute reference
	 */
	public ConditionReference getWsMesgInvalidActionCodeReference() {
		return wsReturnMsg.getCondition(wsMesgInvalidActionCode);	
	}

	/**
	 * Getter for wsMesgInvalidActionCode attribute.
	 * @return wsMesgInvalidActionCode attribute
	 */
	public boolean isWsMesgInvalidActionCode() {
		return getWsMesgInvalidActionCodeReference().getValue();	
	}

	/**
	 * Setter for wsMesgInvalidActionCode attribute.
	 * @param wsMesgInvalidActionCode the new value of wsMesgInvalidActionCode
	 */
	public void setWsMesgInvalidActionCode(boolean wsMesgInvalidActionCode) {
		getWsMesgInvalidActionCodeReference().setValue(wsMesgInvalidActionCode);	
	}
	/**
	 * Gets the reference for attribute wsMesgNoChangesDetected.
	 * @return the wsMesgNoChangesDetected attribute reference
	 */
	public ConditionReference getWsMesgNoChangesDetectedReference() {
		return wsReturnMsg.getCondition(wsMesgNoChangesDetected);	
	}

	/**
	 * Getter for wsMesgNoChangesDetected attribute.
	 * @return wsMesgNoChangesDetected attribute
	 */
	public boolean isWsMesgNoChangesDetected() {
		return getWsMesgNoChangesDetectedReference().getValue();	
	}

	/**
	 * Setter for wsMesgNoChangesDetected attribute.
	 * @param wsMesgNoChangesDetected the new value of wsMesgNoChangesDetected
	 */
	public void setWsMesgNoChangesDetected(boolean wsMesgNoChangesDetected) {
		getWsMesgNoChangesDetectedReference().setValue(wsMesgNoChangesDetected);	
	}
	/**
	 * Gets the reference for attribute wsPfkFlag.
	 * @return the wsPfkFlag attribute reference
	 */
	public ElementaryRangeReference getWsPfkFlagReference() {
		return wsPfkFlag.getReference();
	}

	/**
	 * Getter for wsPfkFlag attribute.
	 * @return wsPfkFlag attribute
	 */
	public String getWsPfkFlag() {
		return wsPfkFlag.getValue();
	}

	/**
	 * Setter for wsPfkFlag attribute.
	 * @param wsPfkFlag the new value of wsPfkFlag
	 */
	public void setWsPfkFlag(String wsPfkFlag) {
		this.wsPfkFlag.setValue(wsPfkFlag);
	}
	/**
	 * Gets the reference for attribute pfkValid.
	 * @return the pfkValid attribute reference
	 */
	public ConditionReference getPfkValidReference() {
		return wsPfkFlag.getCondition(pfkValid);	
	}

	/**
	 * Getter for pfkValid attribute.
	 * @return pfkValid attribute
	 */
	public boolean isPfkValid() {
		return getPfkValidReference().getValue();	
	}

	/**
	 * Setter for pfkValid attribute.
	 * @param pfkValid the new value of pfkValid
	 */
	public void setPfkValid(boolean pfkValid) {
		getPfkValidReference().setValue(pfkValid);	
	}
	/**
	 * Gets the reference for attribute pfkInvalid.
	 * @return the pfkInvalid attribute reference
	 */
	public ConditionReference getPfkInvalidReference() {
		return wsPfkFlag.getCondition(pfkInvalid);	
	}

	/**
	 * Getter for pfkInvalid attribute.
	 * @return pfkInvalid attribute
	 */
	public boolean isPfkInvalid() {
		return getPfkInvalidReference().getValue();	
	}

	/**
	 * Setter for pfkInvalid attribute.
	 * @param pfkInvalid the new value of pfkInvalid
	 */
	public void setPfkInvalid(boolean pfkInvalid) {
		getPfkInvalidReference().setValue(pfkInvalid);	
	}
	
	/**
	 * Gets the reference for attribute wsStringFormatVars.
	 * @return the wsStringFormatVars attribute reference
	 */
	public RangeReference getWsStringFormatVarsReference() {
		return wsStringFormatVars.getReference();
	}	
				
	/**
	 * Setter for wsStringFormatVars .
	 */
   	public void setWsStringFormatVars(RangeReference reference) {
       	wsStringFormatVars.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsStringMid.
	 * @return the wsStringMid attribute reference
	 */
	public ElementaryRangeReference getWsStringMidReference() {
		return wsStringMid.getReference();
	}

	/**
	 * Getter for wsStringMid attribute.
	 * @return wsStringMid attribute
	 */
	public int getWsStringMid() {
		return wsStringMid.getValue();
	}

	/**
	 * Setter for wsStringMid attribute.
	 * @param wsStringMid the new value of wsStringMid
	 */
	public void setWsStringMid(int wsStringMid) {
		this.wsStringMid.setValue(wsStringMid);
	}
	/**
	 * Gets the reference for attribute wsStringLen.
	 * @return the wsStringLen attribute reference
	 */
	public ElementaryRangeReference getWsStringLenReference() {
		return wsStringLen.getReference();
	}

	/**
	 * Getter for wsStringLen attribute.
	 * @return wsStringLen attribute
	 */
	public int getWsStringLen() {
		return wsStringLen.getValue();
	}

	/**
	 * Setter for wsStringLen attribute.
	 * @param wsStringLen the new value of wsStringLen
	 */
	public void setWsStringLen(int wsStringLen) {
		this.wsStringLen.setValue(wsStringLen);
	}
	/**
	 * Gets the reference for attribute wsStringOut.
	 * @return the wsStringOut attribute reference
	 */
	public ElementaryRangeReference getWsStringOutReference() {
		return wsStringOut.getReference();
	}

	/**
	 * Getter for wsStringOut attribute.
	 * @return wsStringOut attribute
	 */
	public String getWsStringOut() {
		return wsStringOut.getValue();
	}

	/**
	 * Setter for wsStringOut attribute.
	 * @param wsStringOut the new value of wsStringOut
	 */
	public void setWsStringOut(String wsStringOut) {
		this.wsStringOut.setValue(wsStringOut);
	}
	
	/**
	 * Gets the reference for attribute wsDataFilters.
	 * @return the wsDataFilters attribute reference
	 */
	public RangeReference getWsDataFiltersReference() {
		return wsDataFilters.getReference();
	}	
				
	/**
	 * Setter for wsDataFilters .
	 */
   	public void setWsDataFilters(RangeReference reference) {
       	wsDataFilters.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsStartKey.
	 * @return the wsStartKey attribute reference
	 */
	public ElementaryRangeReference getWsStartKeyReference() {
		return wsStartKey.getReference();
	}

	/**
	 * Getter for wsStartKey attribute.
	 * @return wsStartKey attribute
	 */
	public String getWsStartKey() {
		return wsStartKey.getValue();
	}

	/**
	 * Setter for wsStartKey attribute.
	 * @param wsStartKey the new value of wsStartKey
	 */
	public void setWsStartKey(String wsStartKey) {
		this.wsStartKey.setValue(wsStartKey);
	}
	/**
	 * Gets the reference for attribute wsTypeCdFilter.
	 * @return the wsTypeCdFilter attribute reference
	 */
	public ElementaryRangeReference getWsTypeCdFilterReference() {
		return wsTypeCdFilter.getReference();
	}

	/**
	 * Getter for wsTypeCdFilter attribute.
	 * @return wsTypeCdFilter attribute
	 */
	public String getWsTypeCdFilter() {
		return wsTypeCdFilter.getValue();
	}

	/**
	 * Setter for wsTypeCdFilter attribute.
	 * @param wsTypeCdFilter the new value of wsTypeCdFilter
	 */
	public void setWsTypeCdFilter(String wsTypeCdFilter) {
		this.wsTypeCdFilter.setValue(wsTypeCdFilter);
	}
	/**
	 * Gets the reference for attribute wsTypeDescFilter.
	 * @return the wsTypeDescFilter attribute reference
	 */
	public ElementaryRangeReference getWsTypeDescFilterReference() {
		return wsTypeDescFilter.getReference();
	}

	/**
	 * Getter for wsTypeDescFilter attribute.
	 * @return wsTypeDescFilter attribute
	 */
	public String getWsTypeDescFilter() {
		return wsTypeDescFilter.getValue();
	}

	/**
	 * Setter for wsTypeDescFilter attribute.
	 * @param wsTypeDescFilter the new value of wsTypeDescFilter
	 */
	public void setWsTypeDescFilter(String wsTypeDescFilter) {
		this.wsTypeDescFilter.setValue(wsTypeDescFilter);
	}
	
	/**
	 * Gets the reference for attribute wsTypeCdDeleteFilter.
	 * @return the wsTypeCdDeleteFilter attribute reference
	 */
	public RangeReference getWsTypeCdDeleteFilterReference() {
		return wsTypeCdDeleteFilter.getReference();
	}	
				
	/**
	 * Setter for wsTypeCdDeleteFilter .
	 */
   	public void setWsTypeCdDeleteFilter(RangeReference reference) {
       	wsTypeCdDeleteFilter.getReference().setBytes(reference.getBytes());
   	}
 
	
	/**
	 * Gets the reference for attribute wsTypeCdDeleteFilterX.
	 * @return the wsTypeCdDeleteFilterX attribute reference
	 */
	public RangeReference getWsTypeCdDeleteFilterXReference() {
		return wsTypeCdDeleteFilterX.getReference();
	}	
				
	/**
	 * Setter for wsTypeCdDeleteFilterX .
	 */
   	public void setWsTypeCdDeleteFilterX(RangeReference reference) {
       	wsTypeCdDeleteFilterX.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Indexed getter for group wsTypeCdDeleteKeys attribute.
	 * @param indexes the indexes
	 * @return wsTypeCdDeleteKeys attribute
	 */
	public RangeReference getItemFromWsTypeCdDeleteKeysReference(Integer... indexes){
		return wsTypeCdDeleteKeys.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group wsTypeCdDeleteKeys attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromWsTypeCdDeleteKeys( RangeReference rangeReference, Integer... indexes){
		wsTypeCdDeleteKeys.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group wsTypeCdDeleteKeys attribute.
	 * @return  the collection size for attribute wsTypeCdDeleteKeys
	 */
	public int getWsTypeCdDeleteKeysSize(){	
		return wsTypeCdDeleteKeys.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute wsTypeCdDeleteKeys.
	 * @return the wsTypeCdDeleteKeys attribute reference
	 */
	public RangeReference getWsTypeCdDeleteKeysReference() {
		return wsTypeCdDeleteKeys.getReference();
	}			
	
	/**
	 * Indexed getter for wsTypeCdDeleteKey attribute.
	 * @param indexes the indexes
	 * @return wsTypeCdDeleteKey attribute
	 */
	public ElementaryRangeReference getItemFromWsTypeCdDeleteKeyReference(Integer... indexes) {
		return wsTypeCdDeleteKey.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsTypeCdDeleteKey attribute.
	 * @param indexes the indexes
	 * @return wsTypeCdDeleteKey attribute
	 */
	public String getItemFromWsTypeCdDeleteKey(Integer... indexes) {
		return wsTypeCdDeleteKey.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsTypeCdDeleteKey attribute.
	 * @param wsTypeCdDeleteKey the new value of wsTypeCdDeleteKey for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsTypeCdDeleteKey(String wsTypeCdDeleteKey,Integer... indexes) {
		this.wsTypeCdDeleteKey.setIndexedValue(wsTypeCdDeleteKey,indexes);
	}
	
	/**
	 * Collection size getter for wsTypeCdDeleteKey attribute.
	 * @return  the collection size for attributewsTypeCdDeleteKey
	 */
	public int getWsTypeCdDeleteKeySize(){
		return wsTypeCdDeleteKey.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsTypeCdDeleteKey attribute.
	 * @param indexes the indexes
	 * @return wsTypeCdDeleteKey attribute
	 */
	public ElementaryRangeReference getWsTypeCdDeleteKeyReference() {
		return wsTypeCdDeleteKey.getReference();
	}
	
	/**
	 * Indexed getter for wsTypeCdDeleteKey attribute.
	 * @param indexes the indexes
	 * @return wsTypeCdDeleteKey attribute
	 */
	public String getWsTypeCdDeleteKey() {
		return wsTypeCdDeleteKey.getValue();
	}
	
	/**
	 * Indexed setter for wsTypeCdDeleteKey attribute.
	 * @param wsTypeCdDeleteKey the new value of wsTypeCdDeleteKey for given indexes
	 * @param indexes the indexes
	 */
	public void setWsTypeCdDeleteKey(String wsTypeCdDeleteKey) {
		this.wsTypeCdDeleteKey.setValue(wsTypeCdDeleteKey);
	}
	
	
	/**
	 * Gets the reference for attribute wsDummy.
	 * @return the wsDummy attribute reference
	 */
	public RangeReference getWsDummyReference() {
		return wsDummy.getReference();
	}	
				
	/**
	 * Setter for wsDummy .
	 */
   	public void setWsDummy(RangeReference reference) {
       	wsDummy.getReference().setBytes(reference.getBytes());
   	}
 
	
	/**
	 * Gets the reference for attribute wsDb2CommonVars.
	 * @return the wsDb2CommonVars attribute reference
	 */
	public RangeReference getWsDb2CommonVarsReference() {
		return wsDb2CommonVars.getReference();
	}	
				
	/**
	 * Setter for wsDb2CommonVars .
	 */
   	public void setWsDb2CommonVars(RangeReference reference) {
       	wsDb2CommonVars.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsDispSqlcode.
	 * @return the wsDispSqlcode attribute reference
	 */
	public ElementaryRangeReference getWsDispSqlcodeReference() {
		return wsDispSqlcode.getReference();
	}

	/**
	 * Getter for wsDispSqlcode attribute.
	 * @return wsDispSqlcode attribute
	 */
	public String getWsDispSqlcode() {
		return wsDispSqlcode.getValue();
	}

	/**
	 * Setter for wsDispSqlcode attribute.
	 * @param wsDispSqlcode the new value of wsDispSqlcode
	 */
	public void setWsDispSqlcode(String wsDispSqlcode) {
		this.wsDispSqlcode.setValue(wsDispSqlcode);
	}
	/**
	 * Gets the reference for attribute wsDummyDb2Int.
	 * @return the wsDummyDb2Int attribute reference
	 */
	public ElementaryRangeReference getWsDummyDb2IntReference() {
		return wsDummyDb2Int.getReference();
	}

	/**
	 * Getter for wsDummyDb2Int attribute.
	 * @return wsDummyDb2Int attribute
	 */
	public int getWsDummyDb2Int() {
		return wsDummyDb2Int.getValue();
	}

	/**
	 * Setter for wsDummyDb2Int attribute.
	 * @param wsDummyDb2Int the new value of wsDummyDb2Int
	 */
	public void setWsDummyDb2Int(int wsDummyDb2Int) {
		this.wsDummyDb2Int.setValue(wsDummyDb2Int);
	}
	/**
	 * Gets the reference for attribute wsDb2ProcessingFlag.
	 * @return the wsDb2ProcessingFlag attribute reference
	 */
	public ElementaryRangeReference getWsDb2ProcessingFlagReference() {
		return wsDb2ProcessingFlag.getReference();
	}

	/**
	 * Getter for wsDb2ProcessingFlag attribute.
	 * @return wsDb2ProcessingFlag attribute
	 */
	public String getWsDb2ProcessingFlag() {
		return wsDb2ProcessingFlag.getValue();
	}

	/**
	 * Setter for wsDb2ProcessingFlag attribute.
	 * @param wsDb2ProcessingFlag the new value of wsDb2ProcessingFlag
	 */
	public void setWsDb2ProcessingFlag(String wsDb2ProcessingFlag) {
		this.wsDb2ProcessingFlag.setValue(wsDb2ProcessingFlag);
	}
	/**
	 * Gets the reference for attribute wsDb2Ok.
	 * @return the wsDb2Ok attribute reference
	 */
	public ConditionReference getWsDb2OkReference() {
		return wsDb2ProcessingFlag.getCondition(wsDb2Ok);	
	}

	/**
	 * Getter for wsDb2Ok attribute.
	 * @return wsDb2Ok attribute
	 */
	public boolean isWsDb2Ok() {
		return getWsDb2OkReference().getValue();	
	}

	/**
	 * Setter for wsDb2Ok attribute.
	 * @param wsDb2Ok the new value of wsDb2Ok
	 */
	public void setWsDb2Ok(boolean wsDb2Ok) {
		getWsDb2OkReference().setValue(wsDb2Ok);	
	}
	/**
	 * Gets the reference for attribute wsDb2Error.
	 * @return the wsDb2Error attribute reference
	 */
	public ConditionReference getWsDb2ErrorReference() {
		return wsDb2ProcessingFlag.getCondition(wsDb2Error);	
	}

	/**
	 * Getter for wsDb2Error attribute.
	 * @return wsDb2Error attribute
	 */
	public boolean isWsDb2Error() {
		return getWsDb2ErrorReference().getValue();	
	}

	/**
	 * Setter for wsDb2Error attribute.
	 * @param wsDb2Error the new value of wsDb2Error
	 */
	public void setWsDb2Error(boolean wsDb2Error) {
		getWsDb2ErrorReference().setValue(wsDb2Error);	
	}
	/**
	 * Gets the reference for attribute wsDb2CurrentAction.
	 * @return the wsDb2CurrentAction attribute reference
	 */
	public ElementaryRangeReference getWsDb2CurrentActionReference() {
		return wsDb2CurrentAction.getReference();
	}

	/**
	 * Getter for wsDb2CurrentAction attribute.
	 * @return wsDb2CurrentAction attribute
	 */
	public String getWsDb2CurrentAction() {
		return wsDb2CurrentAction.getValue();
	}

	/**
	 * Setter for wsDb2CurrentAction attribute.
	 * @param wsDb2CurrentAction the new value of wsDb2CurrentAction
	 */
	public void setWsDb2CurrentAction(String wsDb2CurrentAction) {
		this.wsDb2CurrentAction.setValue(wsDb2CurrentAction);
	}
	
	/**
	 * Gets the reference for attribute wsDsntiacFormatted.
	 * @return the wsDsntiacFormatted attribute reference
	 */
	public RangeReference getWsDsntiacFormattedReference() {
		return wsDsntiacFormatted.getReference();
	}	
				
	/**
	 * Setter for wsDsntiacFormatted .
	 */
   	public void setWsDsntiacFormatted(RangeReference reference) {
       	wsDsntiacFormatted.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsDsntiacMesgLen.
	 * @return the wsDsntiacMesgLen attribute reference
	 */
	public ElementaryRangeReference getWsDsntiacMesgLenReference() {
		return wsDsntiacMesgLen.getReference();
	}

	/**
	 * Getter for wsDsntiacMesgLen attribute.
	 * @return wsDsntiacMesgLen attribute
	 */
	public int getWsDsntiacMesgLen() {
		return wsDsntiacMesgLen.getValue();
	}

	/**
	 * Setter for wsDsntiacMesgLen attribute.
	 * @param wsDsntiacMesgLen the new value of wsDsntiacMesgLen
	 */
	public void setWsDsntiacMesgLen(int wsDsntiacMesgLen) {
		this.wsDsntiacMesgLen.setValue(wsDsntiacMesgLen);
	}
	
	/**
	 * Gets the reference for attribute wsDsntiacFmtdText.
	 * @return the wsDsntiacFmtdText attribute reference
	 */
	public RangeReference getWsDsntiacFmtdTextReference() {
		return wsDsntiacFmtdText.getReference();
	}	
				
	/**
	 * Setter for wsDsntiacFmtdText .
	 */
   	public void setWsDsntiacFmtdText(RangeReference reference) {
       	wsDsntiacFmtdText.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Indexed getter for wsDsntiacFmtdTextLine attribute.
	 * @param indexes the indexes
	 * @return wsDsntiacFmtdTextLine attribute
	 */
	public ElementaryRangeReference getItemFromWsDsntiacFmtdTextLineReference(Integer... indexes) {
		return wsDsntiacFmtdTextLine.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for wsDsntiacFmtdTextLine attribute.
	 * @param indexes the indexes
	 * @return wsDsntiacFmtdTextLine attribute
	 */
	public String getItemFromWsDsntiacFmtdTextLine(Integer... indexes) {
		return wsDsntiacFmtdTextLine.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for wsDsntiacFmtdTextLine attribute.
	 * @param wsDsntiacFmtdTextLine the new value of wsDsntiacFmtdTextLine for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromWsDsntiacFmtdTextLine(String wsDsntiacFmtdTextLine,Integer... indexes) {
		this.wsDsntiacFmtdTextLine.setIndexedValue(wsDsntiacFmtdTextLine,indexes);
	}
	
	/**
	 * Collection size getter for wsDsntiacFmtdTextLine attribute.
	 * @return  the collection size for attributewsDsntiacFmtdTextLine
	 */
	public int getWsDsntiacFmtdTextLineSize(){
		return wsDsntiacFmtdTextLine.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for wsDsntiacFmtdTextLine attribute.
	 * @param indexes the indexes
	 * @return wsDsntiacFmtdTextLine attribute
	 */
	public ElementaryRangeReference getWsDsntiacFmtdTextLineReference() {
		return wsDsntiacFmtdTextLine.getReference();
	}
	
	/**
	 * Indexed getter for wsDsntiacFmtdTextLine attribute.
	 * @param indexes the indexes
	 * @return wsDsntiacFmtdTextLine attribute
	 */
	public String getWsDsntiacFmtdTextLine() {
		return wsDsntiacFmtdTextLine.getValue();
	}
	
	/**
	 * Indexed setter for wsDsntiacFmtdTextLine attribute.
	 * @param wsDsntiacFmtdTextLine the new value of wsDsntiacFmtdTextLine for given indexes
	 * @param indexes the indexes
	 */
	public void setWsDsntiacFmtdTextLine(String wsDsntiacFmtdTextLine) {
		this.wsDsntiacFmtdTextLine.setValue(wsDsntiacFmtdTextLine);
	}
	
	/**
	 * Gets the reference for attribute wsDsntiacLrecl.
	 * @return the wsDsntiacLrecl attribute reference
	 */
	public ElementaryRangeReference getWsDsntiacLreclReference() {
		return wsDsntiacLrecl.getReference();
	}

	/**
	 * Getter for wsDsntiacLrecl attribute.
	 * @return wsDsntiacLrecl attribute
	 */
	public int getWsDsntiacLrecl() {
		return wsDsntiacLrecl.getValue();
	}

	/**
	 * Setter for wsDsntiacLrecl attribute.
	 * @param wsDsntiacLrecl the new value of wsDsntiacLrecl
	 */
	public void setWsDsntiacLrecl(int wsDsntiacLrecl) {
		this.wsDsntiacLrecl.setValue(wsDsntiacLrecl);
	}
	
	/**
	 * Gets the reference for attribute wsDsntiacError.
	 * @return the wsDsntiacError attribute reference
	 */
	public RangeReference getWsDsntiacErrorReference() {
		return wsDsntiacError.getReference();
	}	
				
	/**
	 * Setter for wsDsntiacError .
	 */
   	public void setWsDsntiacError(RangeReference reference) {
       	wsDsntiacError.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsDsntiacErrMsg.
	 * @return the wsDsntiacErrMsg attribute reference
	 */
	public ElementaryRangeReference getWsDsntiacErrMsgReference() {
		return wsDsntiacErrMsg.getReference();
	}

	/**
	 * Getter for wsDsntiacErrMsg attribute.
	 * @return wsDsntiacErrMsg attribute
	 */
	public String getWsDsntiacErrMsg() {
		return wsDsntiacErrMsg.getValue();
	}

	/**
	 * Setter for wsDsntiacErrMsg attribute.
	 * @param wsDsntiacErrMsg the new value of wsDsntiacErrMsg
	 */
	public void setWsDsntiacErrMsg(String wsDsntiacErrMsg) {
		this.wsDsntiacErrMsg.setValue(wsDsntiacErrMsg);
	}
	/**
	 * Gets the reference for attribute wsDsntiacErrCdX.
	 * @return the wsDsntiacErrCdX attribute reference
	 */
	public ElementaryRangeReference getWsDsntiacErrCdXReference() {
		return wsDsntiacErrCdX.getReference();
	}

	/**
	 * Getter for wsDsntiacErrCdX attribute.
	 * @return wsDsntiacErrCdX attribute
	 */
	public String getWsDsntiacErrCdX() {
		return wsDsntiacErrCdX.getValue();
	}

	/**
	 * Setter for wsDsntiacErrCdX attribute.
	 * @param wsDsntiacErrCdX the new value of wsDsntiacErrCdX
	 */
	public void setWsDsntiacErrCdX(String wsDsntiacErrCdX) {
		this.wsDsntiacErrCdX.setValue(wsDsntiacErrCdX);
	}
	/**
	 * Gets the reference for attribute wsDsntiacErrCd.
	 * @return the wsDsntiacErrCd attribute reference
	 */
	public ElementaryRangeReference getWsDsntiacErrCdReference() {
		return wsDsntiacErrCd.getReference();
	}

	/**
	 * Getter for wsDsntiacErrCd attribute.
	 * @return wsDsntiacErrCd attribute
	 */
	public int getWsDsntiacErrCd() {
		return wsDsntiacErrCd.getValue();
	}

	/**
	 * Setter for wsDsntiacErrCd attribute.
	 * @param wsDsntiacErrCd the new value of wsDsntiacErrCd
	 */
	public void setWsDsntiacErrCd(int wsDsntiacErrCd) {
		this.wsDsntiacErrCd.setValue(wsDsntiacErrCd);
	}
	
	/**
	 * Gets the reference for attribute wsScreenEditVars.
	 * @return the wsScreenEditVars attribute reference
	 */
	public RangeReference getWsScreenEditVarsReference() {
		return wsScreenEditVars.getReference();
	}	
				
	/**
	 * Setter for wsScreenEditVars .
	 */
   	public void setWsScreenEditVars(RangeReference reference) {
       	wsScreenEditVars.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute wsInTypeCd.
	 * @return the wsInTypeCd attribute reference
	 */
	public ElementaryRangeReference getWsInTypeCdReference() {
		return wsInTypeCd.getReference();
	}

	/**
	 * Getter for wsInTypeCd attribute.
	 * @return wsInTypeCd attribute
	 */
	public String getWsInTypeCd() {
		return wsInTypeCd.getValue();
	}

	/**
	 * Setter for wsInTypeCd attribute.
	 * @param wsInTypeCd the new value of wsInTypeCd
	 */
	public void setWsInTypeCd(String wsInTypeCd) {
		this.wsInTypeCd.setValue(wsInTypeCd);
	}
	/**
	 * Gets the reference for attribute wsInTypeCdN.
	 * @return the wsInTypeCdN attribute reference
	 */
	public ElementaryRangeReference getWsInTypeCdNReference() {
		return wsInTypeCdN.getReference();
	}

	/**
	 * Getter for wsInTypeCdN attribute.
	 * @return wsInTypeCdN attribute
	 */
	public int getWsInTypeCdN() {
		return wsInTypeCdN.getValue();
	}

	/**
	 * Setter for wsInTypeCdN attribute.
	 * @param wsInTypeCdN the new value of wsInTypeCdN
	 */
	public void setWsInTypeCdN(int wsInTypeCdN) {
		this.wsInTypeCdN.setValue(wsInTypeCdN);
	}
	/**
	 * Gets the reference for attribute wsInTypeDesc.
	 * @return the wsInTypeDesc attribute reference
	 */
	public ElementaryRangeReference getWsInTypeDescReference() {
		return wsInTypeDesc.getReference();
	}

	/**
	 * Getter for wsInTypeDesc attribute.
	 * @return wsInTypeDesc attribute
	 */
	public String getWsInTypeDesc() {
		return wsInTypeDesc.getValue();
	}

	/**
	 * Setter for wsInTypeDesc attribute.
	 * @param wsInTypeDesc the new value of wsInTypeDesc
	 */
	public void setWsInTypeDesc(String wsInTypeDesc) {
		this.wsInTypeDesc.setValue(wsInTypeDesc);
	}
	/**
	 * Gets the reference for attribute wsRowNumber.
	 * @return the wsRowNumber attribute reference
	 */
	public ElementaryRangeReference getWsRowNumberReference() {
		return wsRowNumber.getReference();
	}

	/**
	 * Getter for wsRowNumber attribute.
	 * @return wsRowNumber attribute
	 */
	public int getWsRowNumber() {
		return wsRowNumber.getValue();
	}

	/**
	 * Setter for wsRowNumber attribute.
	 * @param wsRowNumber the new value of wsRowNumber
	 */
	public void setWsRowNumber(int wsRowNumber) {
		this.wsRowNumber.setValue(wsRowNumber);
	}
	/**
	 * Gets the reference for attribute wsRecordsToProcessFlag.
	 * @return the wsRecordsToProcessFlag attribute reference
	 */
	public ElementaryRangeReference getWsRecordsToProcessFlagReference() {
		return wsRecordsToProcessFlag.getReference();
	}

	/**
	 * Getter for wsRecordsToProcessFlag attribute.
	 * @return wsRecordsToProcessFlag attribute
	 */
	public String getWsRecordsToProcessFlag() {
		return wsRecordsToProcessFlag.getValue();
	}

	/**
	 * Setter for wsRecordsToProcessFlag attribute.
	 * @param wsRecordsToProcessFlag the new value of wsRecordsToProcessFlag
	 */
	public void setWsRecordsToProcessFlag(String wsRecordsToProcessFlag) {
		this.wsRecordsToProcessFlag.setValue(wsRecordsToProcessFlag);
	}
	/**
	 * Gets the reference for attribute readLoopExit.
	 * @return the readLoopExit attribute reference
	 */
	public ConditionReference getReadLoopExitReference() {
		return wsRecordsToProcessFlag.getCondition(readLoopExit);	
	}

	/**
	 * Getter for readLoopExit attribute.
	 * @return readLoopExit attribute
	 */
	public boolean isReadLoopExit() {
		return getReadLoopExitReference().getValue();	
	}

	/**
	 * Setter for readLoopExit attribute.
	 * @param readLoopExit the new value of readLoopExit
	 */
	public void setReadLoopExit(boolean readLoopExit) {
		getReadLoopExitReference().setValue(readLoopExit);	
	}
	/**
	 * Gets the reference for attribute moreRecordsToRead.
	 * @return the moreRecordsToRead attribute reference
	 */
	public ConditionReference getMoreRecordsToReadReference() {
		return wsRecordsToProcessFlag.getCondition(moreRecordsToRead);	
	}

	/**
	 * Getter for moreRecordsToRead attribute.
	 * @return moreRecordsToRead attribute
	 */
	public boolean isMoreRecordsToRead() {
		return getMoreRecordsToReadReference().getValue();	
	}

	/**
	 * Setter for moreRecordsToRead attribute.
	 * @param moreRecordsToRead the new value of moreRecordsToRead
	 */
	public void setMoreRecordsToRead(boolean moreRecordsToRead) {
		getMoreRecordsToReadReference().setValue(moreRecordsToRead);	
	}
}
