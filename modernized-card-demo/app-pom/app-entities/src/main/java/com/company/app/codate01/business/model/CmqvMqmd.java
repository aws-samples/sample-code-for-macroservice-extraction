package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqmd.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqmdStrucId' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQMD Structure<br>
 *  ****************************************************************<br>
 *  * Structure Identifier<br></p>
 * 
 * <p>About 'mqmdVersion1' field, <br>
 *  * Structure Version Number<br></p>
 * 
 * <p>About 'mqmdVersion2' field, <br>
 * </p>
 * 
 * <p>About 'mqmdCurrentVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqmdLength1' field, <br>
 *  * Structure Length<br></p>
 * 
 * <p>About 'mqmdLength2' field, <br>
 * </p>
 * 
 * <p>About 'mqmdCurrentLength' field, <br>
 * </p>
 * 
 * <p>About 'mqroException' field, <br>
 *  * Report Options<br></p>
 * 
 * <p>About 'mqroExceptionWithData' field, <br>
 * </p>
 * 
 * <p>About 'mqroExceptionWithFullData' field, <br>
 * </p>
 * 
 * <p>About 'mqroExpiration' field, <br>
 * </p>
 * 
 * <p>About 'mqroExpirationWithData' field, <br>
 * </p>
 * 
 * <p>About 'mqroExpirationWithFullData' field, <br>
 * </p>
 * 
 * <p>About 'mqroCoa' field, <br>
 * </p>
 * 
 * <p>About 'mqroCoaWithData' field, <br>
 * </p>
 * 
 * <p>About 'mqroCoaWithFullData' field, <br>
 * </p>
 * 
 * <p>About 'mqroCod' field, <br>
 * </p>
 * 
 * <p>About 'mqroCodWithData' field, <br>
 * </p>
 * 
 * <p>About 'mqroCodWithFullData' field, <br>
 * </p>
 * 
 * <p>About 'mqroPan' field, <br>
 * </p>
 * 
 * <p>About 'mqroNan' field, <br>
 * </p>
 * 
 * <p>About 'mqroActivity' field, <br>
 * </p>
 * 
 * <p>About 'mqroNewMsgId' field, <br>
 * </p>
 * 
 * <p>About 'mqroPassMsgId' field, <br>
 * </p>
 * 
 * <p>About 'mqroCopyMsgIdToCorrelId' field, <br>
 * </p>
 * 
 * <p>About 'mqroPassCorrelId' field, <br>
 * </p>
 * 
 * <p>About 'mqroDeadLetterQ' field, <br>
 * </p>
 * 
 * <p>About 'mqroDiscardMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqroPassDiscardAndExpiry' field, <br>
 * </p>
 * 
 * <p>About 'mqroNone' field, <br>
 * </p>
 * 
 * <p>About 'mqroRejectUnsupMask' field, <br>
 *  * Report Options Masks<br></p>
 * 
 * <p>About 'mqroAcceptUnsupMask' field, <br>
 * </p>
 * 
 * <p>About 'mqroAcceptUnsupIfXmitMask' field, <br>
 * </p>
 * 
 * <p>About 'mqmtSystemFirst' field, <br>
 *  * Message Types<br></p>
 * 
 * <p>About 'mqmtRequest' field, <br>
 * </p>
 * 
 * <p>About 'mqmtReply' field, <br>
 * </p>
 * 
 * <p>About 'mqmtDatagram' field, <br>
 * </p>
 * 
 * <p>About 'mqmtReport' field, <br>
 * </p>
 * 
 * <p>About 'mqmtMqeFieldsFromMqe' field, <br>
 * </p>
 * 
 * <p>About 'mqmtMqeFields' field, <br>
 * </p>
 * 
 * <p>About 'mqmtSystemLast' field, <br>
 * </p>
 * 
 * <p>About 'mqmtApplFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqmtApplLast' field, <br>
 * </p>
 * 
 * <p>About 'mqeiUnlimited' field, <br>
 *  * Expiry<br></p>
 * 
 * <p>About 'mqfbNone' field, <br>
 *  * Feedback Values<br></p>
 * 
 * <p>About 'mqfbSystemFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqfbQuit' field, <br>
 * </p>
 * 
 * <p>About 'mqfbExpiration' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCoa' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCod' field, <br>
 * </p>
 * 
 * <p>About 'mqfbChannelCompleted' field, <br>
 * </p>
 * 
 * <p>About 'mqfbChannelFailRetry' field, <br>
 * </p>
 * 
 * <p>About 'mqfbChannelFail' field, <br>
 * </p>
 * 
 * <p>About 'mqfbApplCannotBeStarted' field, <br>
 * </p>
 * 
 * <p>About 'mqfbTmError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbApplTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbStoppedByMsgExit' field, <br>
 * </p>
 * 
 * <p>About 'mqfbActivity' field, <br>
 * </p>
 * 
 * <p>About 'mqfbXmitQMsgError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbPan' field, <br>
 * </p>
 * 
 * <p>About 'mqfbNan' field, <br>
 * </p>
 * 
 * <p>About 'mqfbStoppedByChadExit' field, <br>
 * </p>
 * 
 * <p>About 'mqfbStoppedByPubsubExit' field, <br>
 * </p>
 * 
 * <p>About 'mqfbNotARepositoryMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqfbBindOpenClusrcvrDel' field, <br>
 * </p>
 * 
 * <p>About 'mqfbMaxActivities' field, <br>
 * </p>
 * 
 * <p>About 'mqfbNotForwarded' field, <br>
 * </p>
 * 
 * <p>About 'mqfbNotDelivered' field, <br>
 * </p>
 * 
 * <p>About 'mqfbUnsupportedForwarding' field, <br>
 * </p>
 * 
 * <p>About 'mqfbUnsupportedDelivery' field, <br>
 * </p>
 * 
 * <p>About 'mqfbDataLengthZero' field, <br>
 * </p>
 * 
 * <p>About 'mqfbDataLengthNegative' field, <br>
 * </p>
 * 
 * <p>About 'mqfbDataLengthTooBig' field, <br>
 * </p>
 * 
 * <p>About 'mqfbBufferOverflow' field, <br>
 * </p>
 * 
 * <p>About 'mqfbLengthOffByOne' field, <br>
 * </p>
 * 
 * <p>About 'mqfbIihError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbNotAuthorizedForIms' field, <br>
 * </p>
 * 
 * <p>About 'mqfbImsError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbImsFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqfbImsLast' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsInternalError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsNotAuthorized' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsBridgeFailure' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsCorrelIdError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsCcsidError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsEncodingError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsCihError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsUowError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsCommareaError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsApplNotStarted' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsApplAbended' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsDlqError' field, <br>
 * </p>
 * 
 * <p>About 'mqfbCicsUowBackedOut' field, <br>
 * </p>
 * 
 * <p>About 'mqfbPublicationsOnRequest' field, <br>
 * </p>
 * 
 * <p>About 'mqfbSubscriberIsPublisher' field, <br>
 * </p>
 * 
 * <p>About 'mqfbMsgScopeMismatch' field, <br>
 * </p>
 * 
 * <p>About 'mqfbSelectorMismatch' field, <br>
 * </p>
 * 
 * <p>About 'mqfbNotAGroupurMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqfbImsNack1aReasonFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqfbImsNack1aReasonLast' field, <br>
 * </p>
 * 
 * <p>About 'mqfbSystemLast' field, <br>
 * </p>
 * 
 * <p>About 'mqfbApplFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqfbApplLast' field, <br>
 * </p>
 * 
 * <p>About 'mqencNative' field, <br>
 *  * Encoding<br></p>
 * 
 * <p>About 'mqencIntegerMask' field, <br>
 *  * Encoding Masks<br></p>
 * 
 * <p>About 'mqencDecimalMask' field, <br>
 * </p>
 * 
 * <p>About 'mqencFloatMask' field, <br>
 * </p>
 * 
 * <p>About 'mqencReservedMask' field, <br>
 * </p>
 * 
 * <p>About 'mqencIntegerUndefined' field, <br>
 *  * Encodings for Binary Integers<br></p>
 * 
 * <p>About 'mqencIntegerNormal' field, <br>
 * </p>
 * 
 * <p>About 'mqencIntegerReversed' field, <br>
 * </p>
 * 
 * <p>About 'mqencDecimalUndefined' field, <br>
 *  * Encodings for Packed Decimal Integers<br></p>
 * 
 * <p>About 'mqencDecimalNormal' field, <br>
 * </p>
 * 
 * <p>About 'mqencDecimalReversed' field, <br>
 * </p>
 * 
 * <p>About 'mqencFloatUndefined' field, <br>
 *  * Encodings for Floating Point Numbers<br></p>
 * 
 * <p>About 'mqencFloatIeeeNormal' field, <br>
 * </p>
 * 
 * <p>About 'mqencFloatIeeeReversed' field, <br>
 * </p>
 * 
 * <p>About 'mqencFloatS390' field, <br>
 * </p>
 * 
 * <p>About 'mqencFloatTns' field, <br>
 * </p>
 * 
 * <p>About 'mqencNormal' field, <br>
 *  * Encodings for Multicast<br></p>
 * 
 * <p>About 'mqencReversed' field, <br>
 * </p>
 * 
 * <p>About 'mqencS390' field, <br>
 * </p>
 * 
 * <p>About 'mqencTns' field, <br>
 * </p>
 * 
 * <p>About 'mqencAsPublished' field, <br>
 * </p>
 * 
 * <p>About 'mqccsiUndefined' field, <br>
 *  * Coded Character Set Identifiers<br></p>
 * 
 * <p>About 'mqccsiDefault' field, <br>
 * </p>
 * 
 * <p>About 'mqccsiQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqccsiInherit' field, <br>
 * </p>
 * 
 * <p>About 'mqccsiEmbedded' field, <br>
 * </p>
 * 
 * <p>About 'mqccsiAppl' field, <br>
 * </p>
 * 
 * <p>About 'mqccsiAsPublished' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtNone' field, <br>
 *  * Formats<br></p>
 * 
 * <p>About 'mqfmtAdmin' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtAmqp' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtChannelCompleted' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtCics' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtCommand1' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtCommand2' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtDeadLetterHeader' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtDistHeader' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtEmbeddedPcf' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtIms' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtImsVarString' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtMdExtension' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtPcf' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtRefMsgHeader' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtRfHeader' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtRfHeader1' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtRfHeader2' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtString' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtTrigger' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtWorkInfoHeader' field, <br>
 * </p>
 * 
 * <p>About 'mqfmtXmitQHeader' field, <br>
 * </p>
 * 
 * <p>About 'mqpriPriorityAsQDef' field, <br>
 *  * Priority<br></p>
 * 
 * <p>About 'mqpriPriorityAsParent' field, <br>
 * </p>
 * 
 * <p>About 'mqpriPriorityAsPublished' field, <br>
 * </p>
 * 
 * <p>About 'mqpriPriorityAsTopicDef' field, <br>
 * </p>
 * 
 * <p>About 'mqperPersistenceAsParent' field, <br>
 *  * Persistence Values<br></p>
 * 
 * <p>About 'mqperNotPersistent' field, <br>
 * </p>
 * 
 * <p>About 'mqperPersistent' field, <br>
 * </p>
 * 
 * <p>About 'mqperPersistenceAsQDef' field, <br>
 * </p>
 * 
 * <p>About 'mqperPersistenceAsTopicDef' field, <br>
 * </p>
 * 
 * <p>About 'mqprtResponseAsParent' field, <br>
 *  * Put Response Values<br></p>
 * 
 * <p>About 'mqprtSyncResponse' field, <br>
 * </p>
 * 
 * <p>About 'mqprtAsyncResponse' field, <br>
 * </p>
 * 
 * <p>About 'mqmiNone' field, <br>
 *  * Message Identifier<br></p>
 * 
 * <p>About 'mqciNone' field, <br>
 *  * Correlation Identifier<br></p>
 * 
 * <p>About 'mqciNewSession' field, <br>
 * </p>
 * 
 * <p>About 'mqactNone' field, <br>
 *  * Accounting Token<br></p>
 * 
 * <p>About 'mqacttUnknown' field, <br>
 *  * Accounting Token Types<br></p>
 * 
 * <p>About 'mqacttCicsLuowId' field, <br>
 * </p>
 * 
 * <p>About 'mqacttOs2Default' field, <br>
 * </p>
 * 
 * <p>About 'mqacttDosDefault' field, <br>
 * </p>
 * 
 * <p>About 'mqacttUnixNumericId' field, <br>
 * </p>
 * 
 * <p>About 'mqacttOs400AccountToken' field, <br>
 * </p>
 * 
 * <p>About 'mqacttWindowsDefault' field, <br>
 * </p>
 * 
 * <p>About 'mqacttNtSecurityId' field, <br>
 * </p>
 * 
 * <p>About 'mqacttAzureadSecurityId' field, <br>
 * </p>
 * 
 * <p>About 'mqacttMsAccAuthSecurityId' field, <br>
 * </p>
 * 
 * <p>About 'mqacttUser' field, <br>
 * </p>
 * 
 * <p>About 'mqatUnknown' field, <br>
 *  * Put Application Types<br></p>
 * 
 * <p>About 'mqatNoContext' field, <br>
 * </p>
 * 
 * <p>About 'mqatCics' field, <br>
 * </p>
 * 
 * <p>About 'mqatMvs' field, <br>
 * </p>
 * 
 * <p>About 'mqatOs390' field, <br>
 * </p>
 * 
 * <p>About 'mqatZos' field, <br>
 * </p>
 * 
 * <p>About 'mqatIms' field, <br>
 * </p>
 * 
 * <p>About 'mqatOs2' field, <br>
 * </p>
 * 
 * <p>About 'mqatDos' field, <br>
 * </p>
 * 
 * <p>About 'mqatAix' field, <br>
 * </p>
 * 
 * <p>About 'mqatUnix' field, <br>
 * </p>
 * 
 * <p>About 'mqatQmgr' field, <br>
 * </p>
 * 
 * <p>About 'mqatOs400' field, <br>
 * </p>
 * 
 * <p>About 'mqatWindows' field, <br>
 * </p>
 * 
 * <p>About 'mqatCicsVse' field, <br>
 * </p>
 * 
 * <p>About 'mqatWindowsNt' field, <br>
 * </p>
 * 
 * <p>About 'mqatVms' field, <br>
 * </p>
 * 
 * <p>About 'mqatGuardian' field, <br>
 * </p>
 * 
 * <p>About 'mqatNsk' field, <br>
 * </p>
 * 
 * <p>About 'mqatVos' field, <br>
 * </p>
 * 
 * <p>About 'mqatOpenTp1' field, <br>
 * </p>
 * 
 * <p>About 'mqatVm' field, <br>
 * </p>
 * 
 * <p>About 'mqatImsBridge' field, <br>
 * </p>
 * 
 * <p>About 'mqatXcf' field, <br>
 * </p>
 * 
 * <p>About 'mqatCicsBridge' field, <br>
 * </p>
 * 
 * <p>About 'mqatNotesAgent' field, <br>
 * </p>
 * 
 * <p>About 'mqatTpf' field, <br>
 * </p>
 * 
 * <p>About 'mqatUser' field, <br>
 * </p>
 * 
 * <p>About 'mqatBroker' field, <br>
 * </p>
 * 
 * <p>About 'mqatQmgrPublish' field, <br>
 * </p>
 * 
 * <p>About 'mqatJava' field, <br>
 * </p>
 * 
 * <p>About 'mqatDqm' field, <br>
 * </p>
 * 
 * <p>About 'mqatChannelInitiator' field, <br>
 * </p>
 * 
 * <p>About 'mqatWlm' field, <br>
 * </p>
 * 
 * <p>About 'mqatBatch' field, <br>
 * </p>
 * 
 * <p>About 'mqatRrsBatch' field, <br>
 * </p>
 * 
 * <p>About 'mqatSib' field, <br>
 * </p>
 * 
 * <p>About 'mqatSystemExtension' field, <br>
 * </p>
 * 
 * <p>About 'mqatMcastPublish' field, <br>
 * </p>
 * 
 * <p>About 'mqatAmqp' field, <br>
 * </p>
 * 
 * <p>About 'mqatDefault' field, <br>
 * </p>
 * 
 * <p>About 'mqatUserFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqatUserLast' field, <br>
 * </p>
 * 
 * <p>About 'mqgiNone' field, <br>
 *  * Group Identifier<br></p>
 * 
 * <p>About 'mqmfSegmentationInhibited' field, <br>
 *  * Message Flags<br></p>
 * 
 * <p>About 'mqmfSegmentationAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqmfMsgInGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqmfLastMsgInGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqmfSegment' field, <br>
 * </p>
 * 
 * <p>About 'mqmfLastSegment' field, <br>
 * </p>
 * 
 * <p>About 'mqmfNone' field, <br>
 * </p>
 * 
 * <p>About 'mqmfRejectUnsupMask' field, <br>
 *  * Message Flags Masks<br></p>
 * 
 * <p>About 'mqmfAcceptUnsupMask' field, <br>
 * </p>
 * 
 * <p>About 'mqmfAcceptUnsupIfXmitMask' field, <br>
 * </p>
 * 
 * <p>About 'mqolUndefined' field, <br>
 *  * Original Length<br></p>
 * 
 * @see RecordEntity
 */
public class CmqvMqmd extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQMD Structure
	 * ****************************************************************
	 * * Structure Identifier
	 */
	private final Elementary mqmdStrucId = new Elementary(root,new AlphanumericType(4),"MD  ");
	
	/**
	 * * Structure Version Number
	 */
	private final Elementary mqmdVersion1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmdVersion2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqmdCurrentVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Structure Length
	 */
	private final Elementary mqmdLength1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("324"));
	private final Elementary mqmdLength2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("364"));
	private final Elementary mqmdCurrentLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("364"));
	
	/**
	 * * Report Options
	 */
	private final Elementary mqroException = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16777216"));
	private final Elementary mqroExceptionWithData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("50331648"));
	private final Elementary mqroExceptionWithFullData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("117440512"));
	private final Elementary mqroExpiration = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097152"));
	private final Elementary mqroExpirationWithData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6291456"));
	private final Elementary mqroExpirationWithFullData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("14680064"));
	private final Elementary mqroCoa = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqroCoaWithData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("768"));
	private final Elementary mqroCoaWithFullData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1792"));
	private final Elementary mqroCod = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqroCodWithData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6144"));
	private final Elementary mqroCodWithFullData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("14336"));
	private final Elementary mqroPan = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqroNan = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqroActivity = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqroNewMsgId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqroPassMsgId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqroCopyMsgIdToCorrelId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqroPassCorrelId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqroDeadLetterQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqroDiscardMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("134217728"));
	private final Elementary mqroPassDiscardAndExpiry = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16384"));
	private final Elementary mqroNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Report Options Masks
	 */
	private final Elementary mqroRejectUnsupMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("270270464"));
	private final Elementary mqroAcceptUnsupMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-270532353"));
	private final Elementary mqroAcceptUnsupIfXmitMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("261888"));
	
	/**
	 * * Message Types
	 */
	private final Elementary mqmtSystemFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmtRequest = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmtReply = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqmtDatagram = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqmtReport = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqmtMqeFieldsFromMqe = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("112"));
	private final Elementary mqmtMqeFields = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("113"));
	private final Elementary mqmtSystemLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65535"));
	private final Elementary mqmtApplFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqmtApplLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("999999999"));
	
	/**
	 * * Expiry
	 */
	private final Elementary mqeiUnlimited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Feedback Values
	 */
	private final Elementary mqfbNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqfbSystemFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqfbQuit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqfbExpiration = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("258"));
	private final Elementary mqfbCoa = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("259"));
	private final Elementary mqfbCod = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("260"));
	private final Elementary mqfbChannelCompleted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262"));
	private final Elementary mqfbChannelFailRetry = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("263"));
	private final Elementary mqfbChannelFail = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("264"));
	private final Elementary mqfbApplCannotBeStarted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("265"));
	private final Elementary mqfbTmError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("266"));
	private final Elementary mqfbApplTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("267"));
	private final Elementary mqfbStoppedByMsgExit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("268"));
	private final Elementary mqfbActivity = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("269"));
	private final Elementary mqfbXmitQMsgError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("271"));
	private final Elementary mqfbPan = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("275"));
	private final Elementary mqfbNan = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("276"));
	private final Elementary mqfbStoppedByChadExit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("277"));
	private final Elementary mqfbStoppedByPubsubExit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("279"));
	private final Elementary mqfbNotARepositoryMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("280"));
	private final Elementary mqfbBindOpenClusrcvrDel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("281"));
	private final Elementary mqfbMaxActivities = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("282"));
	private final Elementary mqfbNotForwarded = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("283"));
	private final Elementary mqfbNotDelivered = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("284"));
	private final Elementary mqfbUnsupportedForwarding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("285"));
	private final Elementary mqfbUnsupportedDelivery = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("286"));
	private final Elementary mqfbDataLengthZero = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("291"));
	private final Elementary mqfbDataLengthNegative = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("292"));
	private final Elementary mqfbDataLengthTooBig = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("293"));
	private final Elementary mqfbBufferOverflow = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("294"));
	private final Elementary mqfbLengthOffByOne = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("295"));
	private final Elementary mqfbIihError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("296"));
	private final Elementary mqfbNotAuthorizedForIms = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("298"));
	private final Elementary mqfbImsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("300"));
	private final Elementary mqfbImsFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("301"));
	private final Elementary mqfbImsLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("399"));
	private final Elementary mqfbCicsInternalError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("401"));
	private final Elementary mqfbCicsNotAuthorized = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("402"));
	private final Elementary mqfbCicsBridgeFailure = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("403"));
	private final Elementary mqfbCicsCorrelIdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("404"));
	private final Elementary mqfbCicsCcsidError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("405"));
	private final Elementary mqfbCicsEncodingError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("406"));
	private final Elementary mqfbCicsCihError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("407"));
	private final Elementary mqfbCicsUowError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("408"));
	private final Elementary mqfbCicsCommareaError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("409"));
	private final Elementary mqfbCicsApplNotStarted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("410"));
	private final Elementary mqfbCicsApplAbended = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("411"));
	private final Elementary mqfbCicsDlqError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("412"));
	private final Elementary mqfbCicsUowBackedOut = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("413"));
	private final Elementary mqfbPublicationsOnRequest = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("501"));
	private final Elementary mqfbSubscriberIsPublisher = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("502"));
	private final Elementary mqfbMsgScopeMismatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("503"));
	private final Elementary mqfbSelectorMismatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("504"));
	private final Elementary mqfbNotAGroupurMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("505"));
	private final Elementary mqfbImsNack1aReasonFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("600"));
	private final Elementary mqfbImsNack1aReasonLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("855"));
	private final Elementary mqfbSystemLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65535"));
	private final Elementary mqfbApplFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqfbApplLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("999999999"));
	
	/**
	 * * Encoding
	 */
	private final Elementary mqencNative = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("273"));
	
	/**
	 * * Encoding Masks
	 */
	private final Elementary mqencIntegerMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("15"));
	private final Elementary mqencDecimalMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("240"));
	private final Elementary mqencFloatMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3840"));
	private final Elementary mqencReservedMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-4096"));
	
	/**
	 * * Encodings for Binary Integers
	 */
	private final Elementary mqencIntegerUndefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqencIntegerNormal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqencIntegerReversed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Encodings for Packed Decimal Integers
	 */
	private final Elementary mqencDecimalUndefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqencDecimalNormal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqencDecimalReversed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	
	/**
	 * * Encodings for Floating Point Numbers
	 */
	private final Elementary mqencFloatUndefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqencFloatIeeeNormal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqencFloatIeeeReversed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("512"));
	private final Elementary mqencFloatS390 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("768"));
	private final Elementary mqencFloatTns = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	
	/**
	 * * Encodings for Multicast
	 */
	private final Elementary mqencNormal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("273"));
	private final Elementary mqencReversed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("546"));
	private final Elementary mqencS390 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("785"));
	private final Elementary mqencTns = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1041"));
	private final Elementary mqencAsPublished = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Coded Character Set Identifiers
	 */
	private final Elementary mqccsiUndefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqccsiDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqccsiQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqccsiInherit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-2"));
	private final Elementary mqccsiEmbedded = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqccsiAppl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	private final Elementary mqccsiAsPublished = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-4"));
	
	/**
	 * * Formats
	 */
	private final Elementary mqfmtNone = new Elementary(root,new AlphanumericType(8)," ");
	private final Elementary mqfmtAdmin = new Elementary(root,new AlphanumericType(8),"MQADMIN ");
	private final Elementary mqfmtAmqp = new Elementary(root,new AlphanumericType(8),"MQAMQP  ");
	private final Elementary mqfmtChannelCompleted = new Elementary(root,new AlphanumericType(8),"MQCHCOM ");
	private final Elementary mqfmtCics = new Elementary(root,new AlphanumericType(8),"MQCICS  ");
	private final Elementary mqfmtCommand1 = new Elementary(root,new AlphanumericType(8),"MQCMD1  ");
	private final Elementary mqfmtCommand2 = new Elementary(root,new AlphanumericType(8),"MQCMD2  ");
	private final Elementary mqfmtDeadLetterHeader = new Elementary(root,new AlphanumericType(8),"MQDEAD  ");
	private final Elementary mqfmtDistHeader = new Elementary(root,new AlphanumericType(8),"MQHDIST ");
	private final Elementary mqfmtEmbeddedPcf = new Elementary(root,new AlphanumericType(8),"MQHEPCF ");
	private final Elementary mqfmtEvent = new Elementary(root,new AlphanumericType(8),"MQEVENT ");
	private final Elementary mqfmtIms = new Elementary(root,new AlphanumericType(8),"MQIMS   ");
	private final Elementary mqfmtImsVarString = new Elementary(root,new AlphanumericType(8),"MQIMSVS ");
	private final Elementary mqfmtMdExtension = new Elementary(root,new AlphanumericType(8),"MQHMDE  ");
	private final Elementary mqfmtPcf = new Elementary(root,new AlphanumericType(8),"MQPCF   ");
	private final Elementary mqfmtRefMsgHeader = new Elementary(root,new AlphanumericType(8),"MQHREF  ");
	private final Elementary mqfmtRfHeader = new Elementary(root,new AlphanumericType(8),"MQHRF   ");
	private final Elementary mqfmtRfHeader1 = new Elementary(root,new AlphanumericType(8),"MQHRF   ");
	private final Elementary mqfmtRfHeader2 = new Elementary(root,new AlphanumericType(8),"MQHRF2  ");
	private final Elementary mqfmtString = new Elementary(root,new AlphanumericType(8),"MQSTR   ");
	private final Elementary mqfmtTrigger = new Elementary(root,new AlphanumericType(8),"MQTRIG  ");
	private final Elementary mqfmtWorkInfoHeader = new Elementary(root,new AlphanumericType(8),"MQHWIH  ");
	private final Elementary mqfmtXmitQHeader = new Elementary(root,new AlphanumericType(8),"MQXMIT  ");
	
	/**
	 * * Priority
	 */
	private final Elementary mqpriPriorityAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqpriPriorityAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-2"));
	private final Elementary mqpriPriorityAsPublished = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	private final Elementary mqpriPriorityAsTopicDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Persistence Values
	 */
	private final Elementary mqperPersistenceAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqperNotPersistent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqperPersistent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqperPersistenceAsQDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqperPersistenceAsTopicDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Put Response Values
	 */
	private final Elementary mqprtResponseAsParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqprtSyncResponse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqprtAsyncResponse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Message Identifier
	 */
	private final Elementary mqmiNone = new Elementary(root,new AlphanumericType(24),Record.LOW_VALUES);
	
	/**
	 * * Correlation Identifier
	 */
	private final Elementary mqciNone = new Elementary(root,new AlphanumericType(24),Record.LOW_VALUES);
	private final Elementary mqciNewSession = new Elementary(root,new AlphanumericType(24),hexBytes("414D51214E45575F53455353494F4E5F434F5252454C4944"));
	
	/**
	 * * Accounting Token
	 */
	private final Elementary mqactNone = new Elementary(root,new AlphanumericType(32),Record.LOW_VALUES);
	
	/**
	 * * Accounting Token Types
	 */
	private final Elementary mqacttUnknown = new Elementary(root,new AlphanumericType(1),Record.LOW_VALUES);
	private final Elementary mqacttCicsLuowId = new Elementary(root,new AlphanumericType(1),hexBytes("01"));
	private final Elementary mqacttOs2Default = new Elementary(root,new AlphanumericType(1),hexBytes("04"));
	private final Elementary mqacttDosDefault = new Elementary(root,new AlphanumericType(1),hexBytes("05"));
	private final Elementary mqacttUnixNumericId = new Elementary(root,new AlphanumericType(1),hexBytes("06"));
	private final Elementary mqacttOs400AccountToken = new Elementary(root,new AlphanumericType(1),hexBytes("08"));
	private final Elementary mqacttWindowsDefault = new Elementary(root,new AlphanumericType(1),hexBytes("09"));
	private final Elementary mqacttNtSecurityId = new Elementary(root,new AlphanumericType(1),hexBytes("0B"));
	private final Elementary mqacttAzureadSecurityId = new Elementary(root,new AlphanumericType(1),hexBytes("0C"));
	private final Elementary mqacttMsAccAuthSecurityId = new Elementary(root,new AlphanumericType(1),hexBytes("0D"));
	private final Elementary mqacttUser = new Elementary(root,new AlphanumericType(1),hexBytes("19"));
	
	/**
	 * * Put Application Types
	 */
	private final Elementary mqatUnknown = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqatNoContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqatCics = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqatMvs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqatOs390 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqatZos = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqatIms = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqatOs2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqatDos = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqatAix = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqatUnix = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqatQmgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	private final Elementary mqatOs400 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqatWindows = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("9"));
	private final Elementary mqatCicsVse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("10"));
	private final Elementary mqatWindowsNt = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("11"));
	private final Elementary mqatVms = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqatGuardian = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("13"));
	private final Elementary mqatNsk = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("13"));
	private final Elementary mqatVos = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("14"));
	private final Elementary mqatOpenTp1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("15"));
	private final Elementary mqatVm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("18"));
	private final Elementary mqatImsBridge = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("19"));
	private final Elementary mqatXcf = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqatCicsBridge = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("21"));
	private final Elementary mqatNotesAgent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("22"));
	private final Elementary mqatTpf = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("23"));
	private final Elementary mqatUser = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("25"));
	private final Elementary mqatBroker = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("26"));
	private final Elementary mqatQmgrPublish = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("26"));
	private final Elementary mqatJava = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("28"));
	private final Elementary mqatDqm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("29"));
	private final Elementary mqatChannelInitiator = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("30"));
	private final Elementary mqatWlm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("31"));
	private final Elementary mqatBatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqatRrsBatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("33"));
	private final Elementary mqatSib = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("34"));
	private final Elementary mqatSystemExtension = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("35"));
	private final Elementary mqatMcastPublish = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("36"));
	private final Elementary mqatAmqp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("37"));
	private final Elementary mqatDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqatUserFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65536"));
	private final Elementary mqatUserLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("999999999"));
	
	/**
	 * * Group Identifier
	 */
	private final Elementary mqgiNone = new Elementary(root,new AlphanumericType(24),Record.LOW_VALUES);
	
	/**
	 * * Message Flags
	 */
	private final Elementary mqmfSegmentationInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmfSegmentationAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmfMsgInGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqmfLastMsgInGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqmfSegment = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqmfLastSegment = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqmfNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Message Flags Masks
	 */
	private final Elementary mqmfRejectUnsupMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4095"));
	private final Elementary mqmfAcceptUnsupMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1048576"));
	private final Elementary mqmfAcceptUnsupIfXmitMask = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1044480"));
	
	/**
	 * * Original Length
	 */
	private final Elementary mqolUndefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * Instantiate a new CmqvMqmd with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqmd(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqmd bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqmd(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqmdStrucId.
	 * @return the mqmdStrucId attribute reference
	 */
	public ElementaryRangeReference getMqmdStrucIdReference() {
		return mqmdStrucId.getReference();
	}

	/**
	 * Getter for mqmdStrucId attribute.
	 * @return mqmdStrucId attribute
	 */
	public String getMqmdStrucId() {
		return mqmdStrucId.getValue();
	}

	/**
	 * Setter for mqmdStrucId attribute.
	 * @param mqmdStrucId the new value of mqmdStrucId
	 */
	public void setMqmdStrucId(String mqmdStrucId) {
		this.mqmdStrucId.setValue(mqmdStrucId);
	}
	/**
	 * Gets the reference for attribute mqmdVersion1.
	 * @return the mqmdVersion1 attribute reference
	 */
	public ElementaryRangeReference getMqmdVersion1Reference() {
		return mqmdVersion1.getReference();
	}

	/**
	 * Getter for mqmdVersion1 attribute.
	 * @return mqmdVersion1 attribute
	 */
	public int getMqmdVersion1() {
		return mqmdVersion1.getValue();
	}

	/**
	 * Setter for mqmdVersion1 attribute.
	 * @param mqmdVersion1 the new value of mqmdVersion1
	 */
	public void setMqmdVersion1(int mqmdVersion1) {
		this.mqmdVersion1.setValue(mqmdVersion1);
	}
	/**
	 * Gets the reference for attribute mqmdVersion2.
	 * @return the mqmdVersion2 attribute reference
	 */
	public ElementaryRangeReference getMqmdVersion2Reference() {
		return mqmdVersion2.getReference();
	}

	/**
	 * Getter for mqmdVersion2 attribute.
	 * @return mqmdVersion2 attribute
	 */
	public int getMqmdVersion2() {
		return mqmdVersion2.getValue();
	}

	/**
	 * Setter for mqmdVersion2 attribute.
	 * @param mqmdVersion2 the new value of mqmdVersion2
	 */
	public void setMqmdVersion2(int mqmdVersion2) {
		this.mqmdVersion2.setValue(mqmdVersion2);
	}
	/**
	 * Gets the reference for attribute mqmdCurrentVersion.
	 * @return the mqmdCurrentVersion attribute reference
	 */
	public ElementaryRangeReference getMqmdCurrentVersionReference() {
		return mqmdCurrentVersion.getReference();
	}

	/**
	 * Getter for mqmdCurrentVersion attribute.
	 * @return mqmdCurrentVersion attribute
	 */
	public int getMqmdCurrentVersion() {
		return mqmdCurrentVersion.getValue();
	}

	/**
	 * Setter for mqmdCurrentVersion attribute.
	 * @param mqmdCurrentVersion the new value of mqmdCurrentVersion
	 */
	public void setMqmdCurrentVersion(int mqmdCurrentVersion) {
		this.mqmdCurrentVersion.setValue(mqmdCurrentVersion);
	}
	/**
	 * Gets the reference for attribute mqmdLength1.
	 * @return the mqmdLength1 attribute reference
	 */
	public ElementaryRangeReference getMqmdLength1Reference() {
		return mqmdLength1.getReference();
	}

	/**
	 * Getter for mqmdLength1 attribute.
	 * @return mqmdLength1 attribute
	 */
	public int getMqmdLength1() {
		return mqmdLength1.getValue();
	}

	/**
	 * Setter for mqmdLength1 attribute.
	 * @param mqmdLength1 the new value of mqmdLength1
	 */
	public void setMqmdLength1(int mqmdLength1) {
		this.mqmdLength1.setValue(mqmdLength1);
	}
	/**
	 * Gets the reference for attribute mqmdLength2.
	 * @return the mqmdLength2 attribute reference
	 */
	public ElementaryRangeReference getMqmdLength2Reference() {
		return mqmdLength2.getReference();
	}

	/**
	 * Getter for mqmdLength2 attribute.
	 * @return mqmdLength2 attribute
	 */
	public int getMqmdLength2() {
		return mqmdLength2.getValue();
	}

	/**
	 * Setter for mqmdLength2 attribute.
	 * @param mqmdLength2 the new value of mqmdLength2
	 */
	public void setMqmdLength2(int mqmdLength2) {
		this.mqmdLength2.setValue(mqmdLength2);
	}
	/**
	 * Gets the reference for attribute mqmdCurrentLength.
	 * @return the mqmdCurrentLength attribute reference
	 */
	public ElementaryRangeReference getMqmdCurrentLengthReference() {
		return mqmdCurrentLength.getReference();
	}

	/**
	 * Getter for mqmdCurrentLength attribute.
	 * @return mqmdCurrentLength attribute
	 */
	public int getMqmdCurrentLength() {
		return mqmdCurrentLength.getValue();
	}

	/**
	 * Setter for mqmdCurrentLength attribute.
	 * @param mqmdCurrentLength the new value of mqmdCurrentLength
	 */
	public void setMqmdCurrentLength(int mqmdCurrentLength) {
		this.mqmdCurrentLength.setValue(mqmdCurrentLength);
	}
	/**
	 * Gets the reference for attribute mqroException.
	 * @return the mqroException attribute reference
	 */
	public ElementaryRangeReference getMqroExceptionReference() {
		return mqroException.getReference();
	}

	/**
	 * Getter for mqroException attribute.
	 * @return mqroException attribute
	 */
	public int getMqroException() {
		return mqroException.getValue();
	}

	/**
	 * Setter for mqroException attribute.
	 * @param mqroException the new value of mqroException
	 */
	public void setMqroException(int mqroException) {
		this.mqroException.setValue(mqroException);
	}
	/**
	 * Gets the reference for attribute mqroExceptionWithData.
	 * @return the mqroExceptionWithData attribute reference
	 */
	public ElementaryRangeReference getMqroExceptionWithDataReference() {
		return mqroExceptionWithData.getReference();
	}

	/**
	 * Getter for mqroExceptionWithData attribute.
	 * @return mqroExceptionWithData attribute
	 */
	public int getMqroExceptionWithData() {
		return mqroExceptionWithData.getValue();
	}

	/**
	 * Setter for mqroExceptionWithData attribute.
	 * @param mqroExceptionWithData the new value of mqroExceptionWithData
	 */
	public void setMqroExceptionWithData(int mqroExceptionWithData) {
		this.mqroExceptionWithData.setValue(mqroExceptionWithData);
	}
	/**
	 * Gets the reference for attribute mqroExceptionWithFullData.
	 * @return the mqroExceptionWithFullData attribute reference
	 */
	public ElementaryRangeReference getMqroExceptionWithFullDataReference() {
		return mqroExceptionWithFullData.getReference();
	}

	/**
	 * Getter for mqroExceptionWithFullData attribute.
	 * @return mqroExceptionWithFullData attribute
	 */
	public int getMqroExceptionWithFullData() {
		return mqroExceptionWithFullData.getValue();
	}

	/**
	 * Setter for mqroExceptionWithFullData attribute.
	 * @param mqroExceptionWithFullData the new value of mqroExceptionWithFullData
	 */
	public void setMqroExceptionWithFullData(int mqroExceptionWithFullData) {
		this.mqroExceptionWithFullData.setValue(mqroExceptionWithFullData);
	}
	/**
	 * Gets the reference for attribute mqroExpiration.
	 * @return the mqroExpiration attribute reference
	 */
	public ElementaryRangeReference getMqroExpirationReference() {
		return mqroExpiration.getReference();
	}

	/**
	 * Getter for mqroExpiration attribute.
	 * @return mqroExpiration attribute
	 */
	public int getMqroExpiration() {
		return mqroExpiration.getValue();
	}

	/**
	 * Setter for mqroExpiration attribute.
	 * @param mqroExpiration the new value of mqroExpiration
	 */
	public void setMqroExpiration(int mqroExpiration) {
		this.mqroExpiration.setValue(mqroExpiration);
	}
	/**
	 * Gets the reference for attribute mqroExpirationWithData.
	 * @return the mqroExpirationWithData attribute reference
	 */
	public ElementaryRangeReference getMqroExpirationWithDataReference() {
		return mqroExpirationWithData.getReference();
	}

	/**
	 * Getter for mqroExpirationWithData attribute.
	 * @return mqroExpirationWithData attribute
	 */
	public int getMqroExpirationWithData() {
		return mqroExpirationWithData.getValue();
	}

	/**
	 * Setter for mqroExpirationWithData attribute.
	 * @param mqroExpirationWithData the new value of mqroExpirationWithData
	 */
	public void setMqroExpirationWithData(int mqroExpirationWithData) {
		this.mqroExpirationWithData.setValue(mqroExpirationWithData);
	}
	/**
	 * Gets the reference for attribute mqroExpirationWithFullData.
	 * @return the mqroExpirationWithFullData attribute reference
	 */
	public ElementaryRangeReference getMqroExpirationWithFullDataReference() {
		return mqroExpirationWithFullData.getReference();
	}

	/**
	 * Getter for mqroExpirationWithFullData attribute.
	 * @return mqroExpirationWithFullData attribute
	 */
	public int getMqroExpirationWithFullData() {
		return mqroExpirationWithFullData.getValue();
	}

	/**
	 * Setter for mqroExpirationWithFullData attribute.
	 * @param mqroExpirationWithFullData the new value of mqroExpirationWithFullData
	 */
	public void setMqroExpirationWithFullData(int mqroExpirationWithFullData) {
		this.mqroExpirationWithFullData.setValue(mqroExpirationWithFullData);
	}
	/**
	 * Gets the reference for attribute mqroCoa.
	 * @return the mqroCoa attribute reference
	 */
	public ElementaryRangeReference getMqroCoaReference() {
		return mqroCoa.getReference();
	}

	/**
	 * Getter for mqroCoa attribute.
	 * @return mqroCoa attribute
	 */
	public int getMqroCoa() {
		return mqroCoa.getValue();
	}

	/**
	 * Setter for mqroCoa attribute.
	 * @param mqroCoa the new value of mqroCoa
	 */
	public void setMqroCoa(int mqroCoa) {
		this.mqroCoa.setValue(mqroCoa);
	}
	/**
	 * Gets the reference for attribute mqroCoaWithData.
	 * @return the mqroCoaWithData attribute reference
	 */
	public ElementaryRangeReference getMqroCoaWithDataReference() {
		return mqroCoaWithData.getReference();
	}

	/**
	 * Getter for mqroCoaWithData attribute.
	 * @return mqroCoaWithData attribute
	 */
	public int getMqroCoaWithData() {
		return mqroCoaWithData.getValue();
	}

	/**
	 * Setter for mqroCoaWithData attribute.
	 * @param mqroCoaWithData the new value of mqroCoaWithData
	 */
	public void setMqroCoaWithData(int mqroCoaWithData) {
		this.mqroCoaWithData.setValue(mqroCoaWithData);
	}
	/**
	 * Gets the reference for attribute mqroCoaWithFullData.
	 * @return the mqroCoaWithFullData attribute reference
	 */
	public ElementaryRangeReference getMqroCoaWithFullDataReference() {
		return mqroCoaWithFullData.getReference();
	}

	/**
	 * Getter for mqroCoaWithFullData attribute.
	 * @return mqroCoaWithFullData attribute
	 */
	public int getMqroCoaWithFullData() {
		return mqroCoaWithFullData.getValue();
	}

	/**
	 * Setter for mqroCoaWithFullData attribute.
	 * @param mqroCoaWithFullData the new value of mqroCoaWithFullData
	 */
	public void setMqroCoaWithFullData(int mqroCoaWithFullData) {
		this.mqroCoaWithFullData.setValue(mqroCoaWithFullData);
	}
	/**
	 * Gets the reference for attribute mqroCod.
	 * @return the mqroCod attribute reference
	 */
	public ElementaryRangeReference getMqroCodReference() {
		return mqroCod.getReference();
	}

	/**
	 * Getter for mqroCod attribute.
	 * @return mqroCod attribute
	 */
	public int getMqroCod() {
		return mqroCod.getValue();
	}

	/**
	 * Setter for mqroCod attribute.
	 * @param mqroCod the new value of mqroCod
	 */
	public void setMqroCod(int mqroCod) {
		this.mqroCod.setValue(mqroCod);
	}
	/**
	 * Gets the reference for attribute mqroCodWithData.
	 * @return the mqroCodWithData attribute reference
	 */
	public ElementaryRangeReference getMqroCodWithDataReference() {
		return mqroCodWithData.getReference();
	}

	/**
	 * Getter for mqroCodWithData attribute.
	 * @return mqroCodWithData attribute
	 */
	public int getMqroCodWithData() {
		return mqroCodWithData.getValue();
	}

	/**
	 * Setter for mqroCodWithData attribute.
	 * @param mqroCodWithData the new value of mqroCodWithData
	 */
	public void setMqroCodWithData(int mqroCodWithData) {
		this.mqroCodWithData.setValue(mqroCodWithData);
	}
	/**
	 * Gets the reference for attribute mqroCodWithFullData.
	 * @return the mqroCodWithFullData attribute reference
	 */
	public ElementaryRangeReference getMqroCodWithFullDataReference() {
		return mqroCodWithFullData.getReference();
	}

	/**
	 * Getter for mqroCodWithFullData attribute.
	 * @return mqroCodWithFullData attribute
	 */
	public int getMqroCodWithFullData() {
		return mqroCodWithFullData.getValue();
	}

	/**
	 * Setter for mqroCodWithFullData attribute.
	 * @param mqroCodWithFullData the new value of mqroCodWithFullData
	 */
	public void setMqroCodWithFullData(int mqroCodWithFullData) {
		this.mqroCodWithFullData.setValue(mqroCodWithFullData);
	}
	/**
	 * Gets the reference for attribute mqroPan.
	 * @return the mqroPan attribute reference
	 */
	public ElementaryRangeReference getMqroPanReference() {
		return mqroPan.getReference();
	}

	/**
	 * Getter for mqroPan attribute.
	 * @return mqroPan attribute
	 */
	public int getMqroPan() {
		return mqroPan.getValue();
	}

	/**
	 * Setter for mqroPan attribute.
	 * @param mqroPan the new value of mqroPan
	 */
	public void setMqroPan(int mqroPan) {
		this.mqroPan.setValue(mqroPan);
	}
	/**
	 * Gets the reference for attribute mqroNan.
	 * @return the mqroNan attribute reference
	 */
	public ElementaryRangeReference getMqroNanReference() {
		return mqroNan.getReference();
	}

	/**
	 * Getter for mqroNan attribute.
	 * @return mqroNan attribute
	 */
	public int getMqroNan() {
		return mqroNan.getValue();
	}

	/**
	 * Setter for mqroNan attribute.
	 * @param mqroNan the new value of mqroNan
	 */
	public void setMqroNan(int mqroNan) {
		this.mqroNan.setValue(mqroNan);
	}
	/**
	 * Gets the reference for attribute mqroActivity.
	 * @return the mqroActivity attribute reference
	 */
	public ElementaryRangeReference getMqroActivityReference() {
		return mqroActivity.getReference();
	}

	/**
	 * Getter for mqroActivity attribute.
	 * @return mqroActivity attribute
	 */
	public int getMqroActivity() {
		return mqroActivity.getValue();
	}

	/**
	 * Setter for mqroActivity attribute.
	 * @param mqroActivity the new value of mqroActivity
	 */
	public void setMqroActivity(int mqroActivity) {
		this.mqroActivity.setValue(mqroActivity);
	}
	/**
	 * Gets the reference for attribute mqroNewMsgId.
	 * @return the mqroNewMsgId attribute reference
	 */
	public ElementaryRangeReference getMqroNewMsgIdReference() {
		return mqroNewMsgId.getReference();
	}

	/**
	 * Getter for mqroNewMsgId attribute.
	 * @return mqroNewMsgId attribute
	 */
	public int getMqroNewMsgId() {
		return mqroNewMsgId.getValue();
	}

	/**
	 * Setter for mqroNewMsgId attribute.
	 * @param mqroNewMsgId the new value of mqroNewMsgId
	 */
	public void setMqroNewMsgId(int mqroNewMsgId) {
		this.mqroNewMsgId.setValue(mqroNewMsgId);
	}
	/**
	 * Gets the reference for attribute mqroPassMsgId.
	 * @return the mqroPassMsgId attribute reference
	 */
	public ElementaryRangeReference getMqroPassMsgIdReference() {
		return mqroPassMsgId.getReference();
	}

	/**
	 * Getter for mqroPassMsgId attribute.
	 * @return mqroPassMsgId attribute
	 */
	public int getMqroPassMsgId() {
		return mqroPassMsgId.getValue();
	}

	/**
	 * Setter for mqroPassMsgId attribute.
	 * @param mqroPassMsgId the new value of mqroPassMsgId
	 */
	public void setMqroPassMsgId(int mqroPassMsgId) {
		this.mqroPassMsgId.setValue(mqroPassMsgId);
	}
	/**
	 * Gets the reference for attribute mqroCopyMsgIdToCorrelId.
	 * @return the mqroCopyMsgIdToCorrelId attribute reference
	 */
	public ElementaryRangeReference getMqroCopyMsgIdToCorrelIdReference() {
		return mqroCopyMsgIdToCorrelId.getReference();
	}

	/**
	 * Getter for mqroCopyMsgIdToCorrelId attribute.
	 * @return mqroCopyMsgIdToCorrelId attribute
	 */
	public int getMqroCopyMsgIdToCorrelId() {
		return mqroCopyMsgIdToCorrelId.getValue();
	}

	/**
	 * Setter for mqroCopyMsgIdToCorrelId attribute.
	 * @param mqroCopyMsgIdToCorrelId the new value of mqroCopyMsgIdToCorrelId
	 */
	public void setMqroCopyMsgIdToCorrelId(int mqroCopyMsgIdToCorrelId) {
		this.mqroCopyMsgIdToCorrelId.setValue(mqroCopyMsgIdToCorrelId);
	}
	/**
	 * Gets the reference for attribute mqroPassCorrelId.
	 * @return the mqroPassCorrelId attribute reference
	 */
	public ElementaryRangeReference getMqroPassCorrelIdReference() {
		return mqroPassCorrelId.getReference();
	}

	/**
	 * Getter for mqroPassCorrelId attribute.
	 * @return mqroPassCorrelId attribute
	 */
	public int getMqroPassCorrelId() {
		return mqroPassCorrelId.getValue();
	}

	/**
	 * Setter for mqroPassCorrelId attribute.
	 * @param mqroPassCorrelId the new value of mqroPassCorrelId
	 */
	public void setMqroPassCorrelId(int mqroPassCorrelId) {
		this.mqroPassCorrelId.setValue(mqroPassCorrelId);
	}
	/**
	 * Gets the reference for attribute mqroDeadLetterQ.
	 * @return the mqroDeadLetterQ attribute reference
	 */
	public ElementaryRangeReference getMqroDeadLetterQReference() {
		return mqroDeadLetterQ.getReference();
	}

	/**
	 * Getter for mqroDeadLetterQ attribute.
	 * @return mqroDeadLetterQ attribute
	 */
	public int getMqroDeadLetterQ() {
		return mqroDeadLetterQ.getValue();
	}

	/**
	 * Setter for mqroDeadLetterQ attribute.
	 * @param mqroDeadLetterQ the new value of mqroDeadLetterQ
	 */
	public void setMqroDeadLetterQ(int mqroDeadLetterQ) {
		this.mqroDeadLetterQ.setValue(mqroDeadLetterQ);
	}
	/**
	 * Gets the reference for attribute mqroDiscardMsg.
	 * @return the mqroDiscardMsg attribute reference
	 */
	public ElementaryRangeReference getMqroDiscardMsgReference() {
		return mqroDiscardMsg.getReference();
	}

	/**
	 * Getter for mqroDiscardMsg attribute.
	 * @return mqroDiscardMsg attribute
	 */
	public int getMqroDiscardMsg() {
		return mqroDiscardMsg.getValue();
	}

	/**
	 * Setter for mqroDiscardMsg attribute.
	 * @param mqroDiscardMsg the new value of mqroDiscardMsg
	 */
	public void setMqroDiscardMsg(int mqroDiscardMsg) {
		this.mqroDiscardMsg.setValue(mqroDiscardMsg);
	}
	/**
	 * Gets the reference for attribute mqroPassDiscardAndExpiry.
	 * @return the mqroPassDiscardAndExpiry attribute reference
	 */
	public ElementaryRangeReference getMqroPassDiscardAndExpiryReference() {
		return mqroPassDiscardAndExpiry.getReference();
	}

	/**
	 * Getter for mqroPassDiscardAndExpiry attribute.
	 * @return mqroPassDiscardAndExpiry attribute
	 */
	public int getMqroPassDiscardAndExpiry() {
		return mqroPassDiscardAndExpiry.getValue();
	}

	/**
	 * Setter for mqroPassDiscardAndExpiry attribute.
	 * @param mqroPassDiscardAndExpiry the new value of mqroPassDiscardAndExpiry
	 */
	public void setMqroPassDiscardAndExpiry(int mqroPassDiscardAndExpiry) {
		this.mqroPassDiscardAndExpiry.setValue(mqroPassDiscardAndExpiry);
	}
	/**
	 * Gets the reference for attribute mqroNone.
	 * @return the mqroNone attribute reference
	 */
	public ElementaryRangeReference getMqroNoneReference() {
		return mqroNone.getReference();
	}

	/**
	 * Getter for mqroNone attribute.
	 * @return mqroNone attribute
	 */
	public int getMqroNone() {
		return mqroNone.getValue();
	}

	/**
	 * Setter for mqroNone attribute.
	 * @param mqroNone the new value of mqroNone
	 */
	public void setMqroNone(int mqroNone) {
		this.mqroNone.setValue(mqroNone);
	}
	/**
	 * Gets the reference for attribute mqroRejectUnsupMask.
	 * @return the mqroRejectUnsupMask attribute reference
	 */
	public ElementaryRangeReference getMqroRejectUnsupMaskReference() {
		return mqroRejectUnsupMask.getReference();
	}

	/**
	 * Getter for mqroRejectUnsupMask attribute.
	 * @return mqroRejectUnsupMask attribute
	 */
	public int getMqroRejectUnsupMask() {
		return mqroRejectUnsupMask.getValue();
	}

	/**
	 * Setter for mqroRejectUnsupMask attribute.
	 * @param mqroRejectUnsupMask the new value of mqroRejectUnsupMask
	 */
	public void setMqroRejectUnsupMask(int mqroRejectUnsupMask) {
		this.mqroRejectUnsupMask.setValue(mqroRejectUnsupMask);
	}
	/**
	 * Gets the reference for attribute mqroAcceptUnsupMask.
	 * @return the mqroAcceptUnsupMask attribute reference
	 */
	public ElementaryRangeReference getMqroAcceptUnsupMaskReference() {
		return mqroAcceptUnsupMask.getReference();
	}

	/**
	 * Getter for mqroAcceptUnsupMask attribute.
	 * @return mqroAcceptUnsupMask attribute
	 */
	public int getMqroAcceptUnsupMask() {
		return mqroAcceptUnsupMask.getValue();
	}

	/**
	 * Setter for mqroAcceptUnsupMask attribute.
	 * @param mqroAcceptUnsupMask the new value of mqroAcceptUnsupMask
	 */
	public void setMqroAcceptUnsupMask(int mqroAcceptUnsupMask) {
		this.mqroAcceptUnsupMask.setValue(mqroAcceptUnsupMask);
	}
	/**
	 * Gets the reference for attribute mqroAcceptUnsupIfXmitMask.
	 * @return the mqroAcceptUnsupIfXmitMask attribute reference
	 */
	public ElementaryRangeReference getMqroAcceptUnsupIfXmitMaskReference() {
		return mqroAcceptUnsupIfXmitMask.getReference();
	}

	/**
	 * Getter for mqroAcceptUnsupIfXmitMask attribute.
	 * @return mqroAcceptUnsupIfXmitMask attribute
	 */
	public int getMqroAcceptUnsupIfXmitMask() {
		return mqroAcceptUnsupIfXmitMask.getValue();
	}

	/**
	 * Setter for mqroAcceptUnsupIfXmitMask attribute.
	 * @param mqroAcceptUnsupIfXmitMask the new value of mqroAcceptUnsupIfXmitMask
	 */
	public void setMqroAcceptUnsupIfXmitMask(int mqroAcceptUnsupIfXmitMask) {
		this.mqroAcceptUnsupIfXmitMask.setValue(mqroAcceptUnsupIfXmitMask);
	}
	/**
	 * Gets the reference for attribute mqmtSystemFirst.
	 * @return the mqmtSystemFirst attribute reference
	 */
	public ElementaryRangeReference getMqmtSystemFirstReference() {
		return mqmtSystemFirst.getReference();
	}

	/**
	 * Getter for mqmtSystemFirst attribute.
	 * @return mqmtSystemFirst attribute
	 */
	public int getMqmtSystemFirst() {
		return mqmtSystemFirst.getValue();
	}

	/**
	 * Setter for mqmtSystemFirst attribute.
	 * @param mqmtSystemFirst the new value of mqmtSystemFirst
	 */
	public void setMqmtSystemFirst(int mqmtSystemFirst) {
		this.mqmtSystemFirst.setValue(mqmtSystemFirst);
	}
	/**
	 * Gets the reference for attribute mqmtRequest.
	 * @return the mqmtRequest attribute reference
	 */
	public ElementaryRangeReference getMqmtRequestReference() {
		return mqmtRequest.getReference();
	}

	/**
	 * Getter for mqmtRequest attribute.
	 * @return mqmtRequest attribute
	 */
	public int getMqmtRequest() {
		return mqmtRequest.getValue();
	}

	/**
	 * Setter for mqmtRequest attribute.
	 * @param mqmtRequest the new value of mqmtRequest
	 */
	public void setMqmtRequest(int mqmtRequest) {
		this.mqmtRequest.setValue(mqmtRequest);
	}
	/**
	 * Gets the reference for attribute mqmtReply.
	 * @return the mqmtReply attribute reference
	 */
	public ElementaryRangeReference getMqmtReplyReference() {
		return mqmtReply.getReference();
	}

	/**
	 * Getter for mqmtReply attribute.
	 * @return mqmtReply attribute
	 */
	public int getMqmtReply() {
		return mqmtReply.getValue();
	}

	/**
	 * Setter for mqmtReply attribute.
	 * @param mqmtReply the new value of mqmtReply
	 */
	public void setMqmtReply(int mqmtReply) {
		this.mqmtReply.setValue(mqmtReply);
	}
	/**
	 * Gets the reference for attribute mqmtDatagram.
	 * @return the mqmtDatagram attribute reference
	 */
	public ElementaryRangeReference getMqmtDatagramReference() {
		return mqmtDatagram.getReference();
	}

	/**
	 * Getter for mqmtDatagram attribute.
	 * @return mqmtDatagram attribute
	 */
	public int getMqmtDatagram() {
		return mqmtDatagram.getValue();
	}

	/**
	 * Setter for mqmtDatagram attribute.
	 * @param mqmtDatagram the new value of mqmtDatagram
	 */
	public void setMqmtDatagram(int mqmtDatagram) {
		this.mqmtDatagram.setValue(mqmtDatagram);
	}
	/**
	 * Gets the reference for attribute mqmtReport.
	 * @return the mqmtReport attribute reference
	 */
	public ElementaryRangeReference getMqmtReportReference() {
		return mqmtReport.getReference();
	}

	/**
	 * Getter for mqmtReport attribute.
	 * @return mqmtReport attribute
	 */
	public int getMqmtReport() {
		return mqmtReport.getValue();
	}

	/**
	 * Setter for mqmtReport attribute.
	 * @param mqmtReport the new value of mqmtReport
	 */
	public void setMqmtReport(int mqmtReport) {
		this.mqmtReport.setValue(mqmtReport);
	}
	/**
	 * Gets the reference for attribute mqmtMqeFieldsFromMqe.
	 * @return the mqmtMqeFieldsFromMqe attribute reference
	 */
	public ElementaryRangeReference getMqmtMqeFieldsFromMqeReference() {
		return mqmtMqeFieldsFromMqe.getReference();
	}

	/**
	 * Getter for mqmtMqeFieldsFromMqe attribute.
	 * @return mqmtMqeFieldsFromMqe attribute
	 */
	public int getMqmtMqeFieldsFromMqe() {
		return mqmtMqeFieldsFromMqe.getValue();
	}

	/**
	 * Setter for mqmtMqeFieldsFromMqe attribute.
	 * @param mqmtMqeFieldsFromMqe the new value of mqmtMqeFieldsFromMqe
	 */
	public void setMqmtMqeFieldsFromMqe(int mqmtMqeFieldsFromMqe) {
		this.mqmtMqeFieldsFromMqe.setValue(mqmtMqeFieldsFromMqe);
	}
	/**
	 * Gets the reference for attribute mqmtMqeFields.
	 * @return the mqmtMqeFields attribute reference
	 */
	public ElementaryRangeReference getMqmtMqeFieldsReference() {
		return mqmtMqeFields.getReference();
	}

	/**
	 * Getter for mqmtMqeFields attribute.
	 * @return mqmtMqeFields attribute
	 */
	public int getMqmtMqeFields() {
		return mqmtMqeFields.getValue();
	}

	/**
	 * Setter for mqmtMqeFields attribute.
	 * @param mqmtMqeFields the new value of mqmtMqeFields
	 */
	public void setMqmtMqeFields(int mqmtMqeFields) {
		this.mqmtMqeFields.setValue(mqmtMqeFields);
	}
	/**
	 * Gets the reference for attribute mqmtSystemLast.
	 * @return the mqmtSystemLast attribute reference
	 */
	public ElementaryRangeReference getMqmtSystemLastReference() {
		return mqmtSystemLast.getReference();
	}

	/**
	 * Getter for mqmtSystemLast attribute.
	 * @return mqmtSystemLast attribute
	 */
	public int getMqmtSystemLast() {
		return mqmtSystemLast.getValue();
	}

	/**
	 * Setter for mqmtSystemLast attribute.
	 * @param mqmtSystemLast the new value of mqmtSystemLast
	 */
	public void setMqmtSystemLast(int mqmtSystemLast) {
		this.mqmtSystemLast.setValue(mqmtSystemLast);
	}
	/**
	 * Gets the reference for attribute mqmtApplFirst.
	 * @return the mqmtApplFirst attribute reference
	 */
	public ElementaryRangeReference getMqmtApplFirstReference() {
		return mqmtApplFirst.getReference();
	}

	/**
	 * Getter for mqmtApplFirst attribute.
	 * @return mqmtApplFirst attribute
	 */
	public int getMqmtApplFirst() {
		return mqmtApplFirst.getValue();
	}

	/**
	 * Setter for mqmtApplFirst attribute.
	 * @param mqmtApplFirst the new value of mqmtApplFirst
	 */
	public void setMqmtApplFirst(int mqmtApplFirst) {
		this.mqmtApplFirst.setValue(mqmtApplFirst);
	}
	/**
	 * Gets the reference for attribute mqmtApplLast.
	 * @return the mqmtApplLast attribute reference
	 */
	public ElementaryRangeReference getMqmtApplLastReference() {
		return mqmtApplLast.getReference();
	}

	/**
	 * Getter for mqmtApplLast attribute.
	 * @return mqmtApplLast attribute
	 */
	public int getMqmtApplLast() {
		return mqmtApplLast.getValue();
	}

	/**
	 * Setter for mqmtApplLast attribute.
	 * @param mqmtApplLast the new value of mqmtApplLast
	 */
	public void setMqmtApplLast(int mqmtApplLast) {
		this.mqmtApplLast.setValue(mqmtApplLast);
	}
	/**
	 * Gets the reference for attribute mqeiUnlimited.
	 * @return the mqeiUnlimited attribute reference
	 */
	public ElementaryRangeReference getMqeiUnlimitedReference() {
		return mqeiUnlimited.getReference();
	}

	/**
	 * Getter for mqeiUnlimited attribute.
	 * @return mqeiUnlimited attribute
	 */
	public int getMqeiUnlimited() {
		return mqeiUnlimited.getValue();
	}

	/**
	 * Setter for mqeiUnlimited attribute.
	 * @param mqeiUnlimited the new value of mqeiUnlimited
	 */
	public void setMqeiUnlimited(int mqeiUnlimited) {
		this.mqeiUnlimited.setValue(mqeiUnlimited);
	}
	/**
	 * Gets the reference for attribute mqfbNone.
	 * @return the mqfbNone attribute reference
	 */
	public ElementaryRangeReference getMqfbNoneReference() {
		return mqfbNone.getReference();
	}

	/**
	 * Getter for mqfbNone attribute.
	 * @return mqfbNone attribute
	 */
	public int getMqfbNone() {
		return mqfbNone.getValue();
	}

	/**
	 * Setter for mqfbNone attribute.
	 * @param mqfbNone the new value of mqfbNone
	 */
	public void setMqfbNone(int mqfbNone) {
		this.mqfbNone.setValue(mqfbNone);
	}
	/**
	 * Gets the reference for attribute mqfbSystemFirst.
	 * @return the mqfbSystemFirst attribute reference
	 */
	public ElementaryRangeReference getMqfbSystemFirstReference() {
		return mqfbSystemFirst.getReference();
	}

	/**
	 * Getter for mqfbSystemFirst attribute.
	 * @return mqfbSystemFirst attribute
	 */
	public int getMqfbSystemFirst() {
		return mqfbSystemFirst.getValue();
	}

	/**
	 * Setter for mqfbSystemFirst attribute.
	 * @param mqfbSystemFirst the new value of mqfbSystemFirst
	 */
	public void setMqfbSystemFirst(int mqfbSystemFirst) {
		this.mqfbSystemFirst.setValue(mqfbSystemFirst);
	}
	/**
	 * Gets the reference for attribute mqfbQuit.
	 * @return the mqfbQuit attribute reference
	 */
	public ElementaryRangeReference getMqfbQuitReference() {
		return mqfbQuit.getReference();
	}

	/**
	 * Getter for mqfbQuit attribute.
	 * @return mqfbQuit attribute
	 */
	public int getMqfbQuit() {
		return mqfbQuit.getValue();
	}

	/**
	 * Setter for mqfbQuit attribute.
	 * @param mqfbQuit the new value of mqfbQuit
	 */
	public void setMqfbQuit(int mqfbQuit) {
		this.mqfbQuit.setValue(mqfbQuit);
	}
	/**
	 * Gets the reference for attribute mqfbExpiration.
	 * @return the mqfbExpiration attribute reference
	 */
	public ElementaryRangeReference getMqfbExpirationReference() {
		return mqfbExpiration.getReference();
	}

	/**
	 * Getter for mqfbExpiration attribute.
	 * @return mqfbExpiration attribute
	 */
	public int getMqfbExpiration() {
		return mqfbExpiration.getValue();
	}

	/**
	 * Setter for mqfbExpiration attribute.
	 * @param mqfbExpiration the new value of mqfbExpiration
	 */
	public void setMqfbExpiration(int mqfbExpiration) {
		this.mqfbExpiration.setValue(mqfbExpiration);
	}
	/**
	 * Gets the reference for attribute mqfbCoa.
	 * @return the mqfbCoa attribute reference
	 */
	public ElementaryRangeReference getMqfbCoaReference() {
		return mqfbCoa.getReference();
	}

	/**
	 * Getter for mqfbCoa attribute.
	 * @return mqfbCoa attribute
	 */
	public int getMqfbCoa() {
		return mqfbCoa.getValue();
	}

	/**
	 * Setter for mqfbCoa attribute.
	 * @param mqfbCoa the new value of mqfbCoa
	 */
	public void setMqfbCoa(int mqfbCoa) {
		this.mqfbCoa.setValue(mqfbCoa);
	}
	/**
	 * Gets the reference for attribute mqfbCod.
	 * @return the mqfbCod attribute reference
	 */
	public ElementaryRangeReference getMqfbCodReference() {
		return mqfbCod.getReference();
	}

	/**
	 * Getter for mqfbCod attribute.
	 * @return mqfbCod attribute
	 */
	public int getMqfbCod() {
		return mqfbCod.getValue();
	}

	/**
	 * Setter for mqfbCod attribute.
	 * @param mqfbCod the new value of mqfbCod
	 */
	public void setMqfbCod(int mqfbCod) {
		this.mqfbCod.setValue(mqfbCod);
	}
	/**
	 * Gets the reference for attribute mqfbChannelCompleted.
	 * @return the mqfbChannelCompleted attribute reference
	 */
	public ElementaryRangeReference getMqfbChannelCompletedReference() {
		return mqfbChannelCompleted.getReference();
	}

	/**
	 * Getter for mqfbChannelCompleted attribute.
	 * @return mqfbChannelCompleted attribute
	 */
	public int getMqfbChannelCompleted() {
		return mqfbChannelCompleted.getValue();
	}

	/**
	 * Setter for mqfbChannelCompleted attribute.
	 * @param mqfbChannelCompleted the new value of mqfbChannelCompleted
	 */
	public void setMqfbChannelCompleted(int mqfbChannelCompleted) {
		this.mqfbChannelCompleted.setValue(mqfbChannelCompleted);
	}
	/**
	 * Gets the reference for attribute mqfbChannelFailRetry.
	 * @return the mqfbChannelFailRetry attribute reference
	 */
	public ElementaryRangeReference getMqfbChannelFailRetryReference() {
		return mqfbChannelFailRetry.getReference();
	}

	/**
	 * Getter for mqfbChannelFailRetry attribute.
	 * @return mqfbChannelFailRetry attribute
	 */
	public int getMqfbChannelFailRetry() {
		return mqfbChannelFailRetry.getValue();
	}

	/**
	 * Setter for mqfbChannelFailRetry attribute.
	 * @param mqfbChannelFailRetry the new value of mqfbChannelFailRetry
	 */
	public void setMqfbChannelFailRetry(int mqfbChannelFailRetry) {
		this.mqfbChannelFailRetry.setValue(mqfbChannelFailRetry);
	}
	/**
	 * Gets the reference for attribute mqfbChannelFail.
	 * @return the mqfbChannelFail attribute reference
	 */
	public ElementaryRangeReference getMqfbChannelFailReference() {
		return mqfbChannelFail.getReference();
	}

	/**
	 * Getter for mqfbChannelFail attribute.
	 * @return mqfbChannelFail attribute
	 */
	public int getMqfbChannelFail() {
		return mqfbChannelFail.getValue();
	}

	/**
	 * Setter for mqfbChannelFail attribute.
	 * @param mqfbChannelFail the new value of mqfbChannelFail
	 */
	public void setMqfbChannelFail(int mqfbChannelFail) {
		this.mqfbChannelFail.setValue(mqfbChannelFail);
	}
	/**
	 * Gets the reference for attribute mqfbApplCannotBeStarted.
	 * @return the mqfbApplCannotBeStarted attribute reference
	 */
	public ElementaryRangeReference getMqfbApplCannotBeStartedReference() {
		return mqfbApplCannotBeStarted.getReference();
	}

	/**
	 * Getter for mqfbApplCannotBeStarted attribute.
	 * @return mqfbApplCannotBeStarted attribute
	 */
	public int getMqfbApplCannotBeStarted() {
		return mqfbApplCannotBeStarted.getValue();
	}

	/**
	 * Setter for mqfbApplCannotBeStarted attribute.
	 * @param mqfbApplCannotBeStarted the new value of mqfbApplCannotBeStarted
	 */
	public void setMqfbApplCannotBeStarted(int mqfbApplCannotBeStarted) {
		this.mqfbApplCannotBeStarted.setValue(mqfbApplCannotBeStarted);
	}
	/**
	 * Gets the reference for attribute mqfbTmError.
	 * @return the mqfbTmError attribute reference
	 */
	public ElementaryRangeReference getMqfbTmErrorReference() {
		return mqfbTmError.getReference();
	}

	/**
	 * Getter for mqfbTmError attribute.
	 * @return mqfbTmError attribute
	 */
	public int getMqfbTmError() {
		return mqfbTmError.getValue();
	}

	/**
	 * Setter for mqfbTmError attribute.
	 * @param mqfbTmError the new value of mqfbTmError
	 */
	public void setMqfbTmError(int mqfbTmError) {
		this.mqfbTmError.setValue(mqfbTmError);
	}
	/**
	 * Gets the reference for attribute mqfbApplTypeError.
	 * @return the mqfbApplTypeError attribute reference
	 */
	public ElementaryRangeReference getMqfbApplTypeErrorReference() {
		return mqfbApplTypeError.getReference();
	}

	/**
	 * Getter for mqfbApplTypeError attribute.
	 * @return mqfbApplTypeError attribute
	 */
	public int getMqfbApplTypeError() {
		return mqfbApplTypeError.getValue();
	}

	/**
	 * Setter for mqfbApplTypeError attribute.
	 * @param mqfbApplTypeError the new value of mqfbApplTypeError
	 */
	public void setMqfbApplTypeError(int mqfbApplTypeError) {
		this.mqfbApplTypeError.setValue(mqfbApplTypeError);
	}
	/**
	 * Gets the reference for attribute mqfbStoppedByMsgExit.
	 * @return the mqfbStoppedByMsgExit attribute reference
	 */
	public ElementaryRangeReference getMqfbStoppedByMsgExitReference() {
		return mqfbStoppedByMsgExit.getReference();
	}

	/**
	 * Getter for mqfbStoppedByMsgExit attribute.
	 * @return mqfbStoppedByMsgExit attribute
	 */
	public int getMqfbStoppedByMsgExit() {
		return mqfbStoppedByMsgExit.getValue();
	}

	/**
	 * Setter for mqfbStoppedByMsgExit attribute.
	 * @param mqfbStoppedByMsgExit the new value of mqfbStoppedByMsgExit
	 */
	public void setMqfbStoppedByMsgExit(int mqfbStoppedByMsgExit) {
		this.mqfbStoppedByMsgExit.setValue(mqfbStoppedByMsgExit);
	}
	/**
	 * Gets the reference for attribute mqfbActivity.
	 * @return the mqfbActivity attribute reference
	 */
	public ElementaryRangeReference getMqfbActivityReference() {
		return mqfbActivity.getReference();
	}

	/**
	 * Getter for mqfbActivity attribute.
	 * @return mqfbActivity attribute
	 */
	public int getMqfbActivity() {
		return mqfbActivity.getValue();
	}

	/**
	 * Setter for mqfbActivity attribute.
	 * @param mqfbActivity the new value of mqfbActivity
	 */
	public void setMqfbActivity(int mqfbActivity) {
		this.mqfbActivity.setValue(mqfbActivity);
	}
	/**
	 * Gets the reference for attribute mqfbXmitQMsgError.
	 * @return the mqfbXmitQMsgError attribute reference
	 */
	public ElementaryRangeReference getMqfbXmitQMsgErrorReference() {
		return mqfbXmitQMsgError.getReference();
	}

	/**
	 * Getter for mqfbXmitQMsgError attribute.
	 * @return mqfbXmitQMsgError attribute
	 */
	public int getMqfbXmitQMsgError() {
		return mqfbXmitQMsgError.getValue();
	}

	/**
	 * Setter for mqfbXmitQMsgError attribute.
	 * @param mqfbXmitQMsgError the new value of mqfbXmitQMsgError
	 */
	public void setMqfbXmitQMsgError(int mqfbXmitQMsgError) {
		this.mqfbXmitQMsgError.setValue(mqfbXmitQMsgError);
	}
	/**
	 * Gets the reference for attribute mqfbPan.
	 * @return the mqfbPan attribute reference
	 */
	public ElementaryRangeReference getMqfbPanReference() {
		return mqfbPan.getReference();
	}

	/**
	 * Getter for mqfbPan attribute.
	 * @return mqfbPan attribute
	 */
	public int getMqfbPan() {
		return mqfbPan.getValue();
	}

	/**
	 * Setter for mqfbPan attribute.
	 * @param mqfbPan the new value of mqfbPan
	 */
	public void setMqfbPan(int mqfbPan) {
		this.mqfbPan.setValue(mqfbPan);
	}
	/**
	 * Gets the reference for attribute mqfbNan.
	 * @return the mqfbNan attribute reference
	 */
	public ElementaryRangeReference getMqfbNanReference() {
		return mqfbNan.getReference();
	}

	/**
	 * Getter for mqfbNan attribute.
	 * @return mqfbNan attribute
	 */
	public int getMqfbNan() {
		return mqfbNan.getValue();
	}

	/**
	 * Setter for mqfbNan attribute.
	 * @param mqfbNan the new value of mqfbNan
	 */
	public void setMqfbNan(int mqfbNan) {
		this.mqfbNan.setValue(mqfbNan);
	}
	/**
	 * Gets the reference for attribute mqfbStoppedByChadExit.
	 * @return the mqfbStoppedByChadExit attribute reference
	 */
	public ElementaryRangeReference getMqfbStoppedByChadExitReference() {
		return mqfbStoppedByChadExit.getReference();
	}

	/**
	 * Getter for mqfbStoppedByChadExit attribute.
	 * @return mqfbStoppedByChadExit attribute
	 */
	public int getMqfbStoppedByChadExit() {
		return mqfbStoppedByChadExit.getValue();
	}

	/**
	 * Setter for mqfbStoppedByChadExit attribute.
	 * @param mqfbStoppedByChadExit the new value of mqfbStoppedByChadExit
	 */
	public void setMqfbStoppedByChadExit(int mqfbStoppedByChadExit) {
		this.mqfbStoppedByChadExit.setValue(mqfbStoppedByChadExit);
	}
	/**
	 * Gets the reference for attribute mqfbStoppedByPubsubExit.
	 * @return the mqfbStoppedByPubsubExit attribute reference
	 */
	public ElementaryRangeReference getMqfbStoppedByPubsubExitReference() {
		return mqfbStoppedByPubsubExit.getReference();
	}

	/**
	 * Getter for mqfbStoppedByPubsubExit attribute.
	 * @return mqfbStoppedByPubsubExit attribute
	 */
	public int getMqfbStoppedByPubsubExit() {
		return mqfbStoppedByPubsubExit.getValue();
	}

	/**
	 * Setter for mqfbStoppedByPubsubExit attribute.
	 * @param mqfbStoppedByPubsubExit the new value of mqfbStoppedByPubsubExit
	 */
	public void setMqfbStoppedByPubsubExit(int mqfbStoppedByPubsubExit) {
		this.mqfbStoppedByPubsubExit.setValue(mqfbStoppedByPubsubExit);
	}
	/**
	 * Gets the reference for attribute mqfbNotARepositoryMsg.
	 * @return the mqfbNotARepositoryMsg attribute reference
	 */
	public ElementaryRangeReference getMqfbNotARepositoryMsgReference() {
		return mqfbNotARepositoryMsg.getReference();
	}

	/**
	 * Getter for mqfbNotARepositoryMsg attribute.
	 * @return mqfbNotARepositoryMsg attribute
	 */
	public int getMqfbNotARepositoryMsg() {
		return mqfbNotARepositoryMsg.getValue();
	}

	/**
	 * Setter for mqfbNotARepositoryMsg attribute.
	 * @param mqfbNotARepositoryMsg the new value of mqfbNotARepositoryMsg
	 */
	public void setMqfbNotARepositoryMsg(int mqfbNotARepositoryMsg) {
		this.mqfbNotARepositoryMsg.setValue(mqfbNotARepositoryMsg);
	}
	/**
	 * Gets the reference for attribute mqfbBindOpenClusrcvrDel.
	 * @return the mqfbBindOpenClusrcvrDel attribute reference
	 */
	public ElementaryRangeReference getMqfbBindOpenClusrcvrDelReference() {
		return mqfbBindOpenClusrcvrDel.getReference();
	}

	/**
	 * Getter for mqfbBindOpenClusrcvrDel attribute.
	 * @return mqfbBindOpenClusrcvrDel attribute
	 */
	public int getMqfbBindOpenClusrcvrDel() {
		return mqfbBindOpenClusrcvrDel.getValue();
	}

	/**
	 * Setter for mqfbBindOpenClusrcvrDel attribute.
	 * @param mqfbBindOpenClusrcvrDel the new value of mqfbBindOpenClusrcvrDel
	 */
	public void setMqfbBindOpenClusrcvrDel(int mqfbBindOpenClusrcvrDel) {
		this.mqfbBindOpenClusrcvrDel.setValue(mqfbBindOpenClusrcvrDel);
	}
	/**
	 * Gets the reference for attribute mqfbMaxActivities.
	 * @return the mqfbMaxActivities attribute reference
	 */
	public ElementaryRangeReference getMqfbMaxActivitiesReference() {
		return mqfbMaxActivities.getReference();
	}

	/**
	 * Getter for mqfbMaxActivities attribute.
	 * @return mqfbMaxActivities attribute
	 */
	public int getMqfbMaxActivities() {
		return mqfbMaxActivities.getValue();
	}

	/**
	 * Setter for mqfbMaxActivities attribute.
	 * @param mqfbMaxActivities the new value of mqfbMaxActivities
	 */
	public void setMqfbMaxActivities(int mqfbMaxActivities) {
		this.mqfbMaxActivities.setValue(mqfbMaxActivities);
	}
	/**
	 * Gets the reference for attribute mqfbNotForwarded.
	 * @return the mqfbNotForwarded attribute reference
	 */
	public ElementaryRangeReference getMqfbNotForwardedReference() {
		return mqfbNotForwarded.getReference();
	}

	/**
	 * Getter for mqfbNotForwarded attribute.
	 * @return mqfbNotForwarded attribute
	 */
	public int getMqfbNotForwarded() {
		return mqfbNotForwarded.getValue();
	}

	/**
	 * Setter for mqfbNotForwarded attribute.
	 * @param mqfbNotForwarded the new value of mqfbNotForwarded
	 */
	public void setMqfbNotForwarded(int mqfbNotForwarded) {
		this.mqfbNotForwarded.setValue(mqfbNotForwarded);
	}
	/**
	 * Gets the reference for attribute mqfbNotDelivered.
	 * @return the mqfbNotDelivered attribute reference
	 */
	public ElementaryRangeReference getMqfbNotDeliveredReference() {
		return mqfbNotDelivered.getReference();
	}

	/**
	 * Getter for mqfbNotDelivered attribute.
	 * @return mqfbNotDelivered attribute
	 */
	public int getMqfbNotDelivered() {
		return mqfbNotDelivered.getValue();
	}

	/**
	 * Setter for mqfbNotDelivered attribute.
	 * @param mqfbNotDelivered the new value of mqfbNotDelivered
	 */
	public void setMqfbNotDelivered(int mqfbNotDelivered) {
		this.mqfbNotDelivered.setValue(mqfbNotDelivered);
	}
	/**
	 * Gets the reference for attribute mqfbUnsupportedForwarding.
	 * @return the mqfbUnsupportedForwarding attribute reference
	 */
	public ElementaryRangeReference getMqfbUnsupportedForwardingReference() {
		return mqfbUnsupportedForwarding.getReference();
	}

	/**
	 * Getter for mqfbUnsupportedForwarding attribute.
	 * @return mqfbUnsupportedForwarding attribute
	 */
	public int getMqfbUnsupportedForwarding() {
		return mqfbUnsupportedForwarding.getValue();
	}

	/**
	 * Setter for mqfbUnsupportedForwarding attribute.
	 * @param mqfbUnsupportedForwarding the new value of mqfbUnsupportedForwarding
	 */
	public void setMqfbUnsupportedForwarding(int mqfbUnsupportedForwarding) {
		this.mqfbUnsupportedForwarding.setValue(mqfbUnsupportedForwarding);
	}
	/**
	 * Gets the reference for attribute mqfbUnsupportedDelivery.
	 * @return the mqfbUnsupportedDelivery attribute reference
	 */
	public ElementaryRangeReference getMqfbUnsupportedDeliveryReference() {
		return mqfbUnsupportedDelivery.getReference();
	}

	/**
	 * Getter for mqfbUnsupportedDelivery attribute.
	 * @return mqfbUnsupportedDelivery attribute
	 */
	public int getMqfbUnsupportedDelivery() {
		return mqfbUnsupportedDelivery.getValue();
	}

	/**
	 * Setter for mqfbUnsupportedDelivery attribute.
	 * @param mqfbUnsupportedDelivery the new value of mqfbUnsupportedDelivery
	 */
	public void setMqfbUnsupportedDelivery(int mqfbUnsupportedDelivery) {
		this.mqfbUnsupportedDelivery.setValue(mqfbUnsupportedDelivery);
	}
	/**
	 * Gets the reference for attribute mqfbDataLengthZero.
	 * @return the mqfbDataLengthZero attribute reference
	 */
	public ElementaryRangeReference getMqfbDataLengthZeroReference() {
		return mqfbDataLengthZero.getReference();
	}

	/**
	 * Getter for mqfbDataLengthZero attribute.
	 * @return mqfbDataLengthZero attribute
	 */
	public int getMqfbDataLengthZero() {
		return mqfbDataLengthZero.getValue();
	}

	/**
	 * Setter for mqfbDataLengthZero attribute.
	 * @param mqfbDataLengthZero the new value of mqfbDataLengthZero
	 */
	public void setMqfbDataLengthZero(int mqfbDataLengthZero) {
		this.mqfbDataLengthZero.setValue(mqfbDataLengthZero);
	}
	/**
	 * Gets the reference for attribute mqfbDataLengthNegative.
	 * @return the mqfbDataLengthNegative attribute reference
	 */
	public ElementaryRangeReference getMqfbDataLengthNegativeReference() {
		return mqfbDataLengthNegative.getReference();
	}

	/**
	 * Getter for mqfbDataLengthNegative attribute.
	 * @return mqfbDataLengthNegative attribute
	 */
	public int getMqfbDataLengthNegative() {
		return mqfbDataLengthNegative.getValue();
	}

	/**
	 * Setter for mqfbDataLengthNegative attribute.
	 * @param mqfbDataLengthNegative the new value of mqfbDataLengthNegative
	 */
	public void setMqfbDataLengthNegative(int mqfbDataLengthNegative) {
		this.mqfbDataLengthNegative.setValue(mqfbDataLengthNegative);
	}
	/**
	 * Gets the reference for attribute mqfbDataLengthTooBig.
	 * @return the mqfbDataLengthTooBig attribute reference
	 */
	public ElementaryRangeReference getMqfbDataLengthTooBigReference() {
		return mqfbDataLengthTooBig.getReference();
	}

	/**
	 * Getter for mqfbDataLengthTooBig attribute.
	 * @return mqfbDataLengthTooBig attribute
	 */
	public int getMqfbDataLengthTooBig() {
		return mqfbDataLengthTooBig.getValue();
	}

	/**
	 * Setter for mqfbDataLengthTooBig attribute.
	 * @param mqfbDataLengthTooBig the new value of mqfbDataLengthTooBig
	 */
	public void setMqfbDataLengthTooBig(int mqfbDataLengthTooBig) {
		this.mqfbDataLengthTooBig.setValue(mqfbDataLengthTooBig);
	}
	/**
	 * Gets the reference for attribute mqfbBufferOverflow.
	 * @return the mqfbBufferOverflow attribute reference
	 */
	public ElementaryRangeReference getMqfbBufferOverflowReference() {
		return mqfbBufferOverflow.getReference();
	}

	/**
	 * Getter for mqfbBufferOverflow attribute.
	 * @return mqfbBufferOverflow attribute
	 */
	public int getMqfbBufferOverflow() {
		return mqfbBufferOverflow.getValue();
	}

	/**
	 * Setter for mqfbBufferOverflow attribute.
	 * @param mqfbBufferOverflow the new value of mqfbBufferOverflow
	 */
	public void setMqfbBufferOverflow(int mqfbBufferOverflow) {
		this.mqfbBufferOverflow.setValue(mqfbBufferOverflow);
	}
	/**
	 * Gets the reference for attribute mqfbLengthOffByOne.
	 * @return the mqfbLengthOffByOne attribute reference
	 */
	public ElementaryRangeReference getMqfbLengthOffByOneReference() {
		return mqfbLengthOffByOne.getReference();
	}

	/**
	 * Getter for mqfbLengthOffByOne attribute.
	 * @return mqfbLengthOffByOne attribute
	 */
	public int getMqfbLengthOffByOne() {
		return mqfbLengthOffByOne.getValue();
	}

	/**
	 * Setter for mqfbLengthOffByOne attribute.
	 * @param mqfbLengthOffByOne the new value of mqfbLengthOffByOne
	 */
	public void setMqfbLengthOffByOne(int mqfbLengthOffByOne) {
		this.mqfbLengthOffByOne.setValue(mqfbLengthOffByOne);
	}
	/**
	 * Gets the reference for attribute mqfbIihError.
	 * @return the mqfbIihError attribute reference
	 */
	public ElementaryRangeReference getMqfbIihErrorReference() {
		return mqfbIihError.getReference();
	}

	/**
	 * Getter for mqfbIihError attribute.
	 * @return mqfbIihError attribute
	 */
	public int getMqfbIihError() {
		return mqfbIihError.getValue();
	}

	/**
	 * Setter for mqfbIihError attribute.
	 * @param mqfbIihError the new value of mqfbIihError
	 */
	public void setMqfbIihError(int mqfbIihError) {
		this.mqfbIihError.setValue(mqfbIihError);
	}
	/**
	 * Gets the reference for attribute mqfbNotAuthorizedForIms.
	 * @return the mqfbNotAuthorizedForIms attribute reference
	 */
	public ElementaryRangeReference getMqfbNotAuthorizedForImsReference() {
		return mqfbNotAuthorizedForIms.getReference();
	}

	/**
	 * Getter for mqfbNotAuthorizedForIms attribute.
	 * @return mqfbNotAuthorizedForIms attribute
	 */
	public int getMqfbNotAuthorizedForIms() {
		return mqfbNotAuthorizedForIms.getValue();
	}

	/**
	 * Setter for mqfbNotAuthorizedForIms attribute.
	 * @param mqfbNotAuthorizedForIms the new value of mqfbNotAuthorizedForIms
	 */
	public void setMqfbNotAuthorizedForIms(int mqfbNotAuthorizedForIms) {
		this.mqfbNotAuthorizedForIms.setValue(mqfbNotAuthorizedForIms);
	}
	/**
	 * Gets the reference for attribute mqfbImsError.
	 * @return the mqfbImsError attribute reference
	 */
	public ElementaryRangeReference getMqfbImsErrorReference() {
		return mqfbImsError.getReference();
	}

	/**
	 * Getter for mqfbImsError attribute.
	 * @return mqfbImsError attribute
	 */
	public int getMqfbImsError() {
		return mqfbImsError.getValue();
	}

	/**
	 * Setter for mqfbImsError attribute.
	 * @param mqfbImsError the new value of mqfbImsError
	 */
	public void setMqfbImsError(int mqfbImsError) {
		this.mqfbImsError.setValue(mqfbImsError);
	}
	/**
	 * Gets the reference for attribute mqfbImsFirst.
	 * @return the mqfbImsFirst attribute reference
	 */
	public ElementaryRangeReference getMqfbImsFirstReference() {
		return mqfbImsFirst.getReference();
	}

	/**
	 * Getter for mqfbImsFirst attribute.
	 * @return mqfbImsFirst attribute
	 */
	public int getMqfbImsFirst() {
		return mqfbImsFirst.getValue();
	}

	/**
	 * Setter for mqfbImsFirst attribute.
	 * @param mqfbImsFirst the new value of mqfbImsFirst
	 */
	public void setMqfbImsFirst(int mqfbImsFirst) {
		this.mqfbImsFirst.setValue(mqfbImsFirst);
	}
	/**
	 * Gets the reference for attribute mqfbImsLast.
	 * @return the mqfbImsLast attribute reference
	 */
	public ElementaryRangeReference getMqfbImsLastReference() {
		return mqfbImsLast.getReference();
	}

	/**
	 * Getter for mqfbImsLast attribute.
	 * @return mqfbImsLast attribute
	 */
	public int getMqfbImsLast() {
		return mqfbImsLast.getValue();
	}

	/**
	 * Setter for mqfbImsLast attribute.
	 * @param mqfbImsLast the new value of mqfbImsLast
	 */
	public void setMqfbImsLast(int mqfbImsLast) {
		this.mqfbImsLast.setValue(mqfbImsLast);
	}
	/**
	 * Gets the reference for attribute mqfbCicsInternalError.
	 * @return the mqfbCicsInternalError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsInternalErrorReference() {
		return mqfbCicsInternalError.getReference();
	}

	/**
	 * Getter for mqfbCicsInternalError attribute.
	 * @return mqfbCicsInternalError attribute
	 */
	public int getMqfbCicsInternalError() {
		return mqfbCicsInternalError.getValue();
	}

	/**
	 * Setter for mqfbCicsInternalError attribute.
	 * @param mqfbCicsInternalError the new value of mqfbCicsInternalError
	 */
	public void setMqfbCicsInternalError(int mqfbCicsInternalError) {
		this.mqfbCicsInternalError.setValue(mqfbCicsInternalError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsNotAuthorized.
	 * @return the mqfbCicsNotAuthorized attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsNotAuthorizedReference() {
		return mqfbCicsNotAuthorized.getReference();
	}

	/**
	 * Getter for mqfbCicsNotAuthorized attribute.
	 * @return mqfbCicsNotAuthorized attribute
	 */
	public int getMqfbCicsNotAuthorized() {
		return mqfbCicsNotAuthorized.getValue();
	}

	/**
	 * Setter for mqfbCicsNotAuthorized attribute.
	 * @param mqfbCicsNotAuthorized the new value of mqfbCicsNotAuthorized
	 */
	public void setMqfbCicsNotAuthorized(int mqfbCicsNotAuthorized) {
		this.mqfbCicsNotAuthorized.setValue(mqfbCicsNotAuthorized);
	}
	/**
	 * Gets the reference for attribute mqfbCicsBridgeFailure.
	 * @return the mqfbCicsBridgeFailure attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsBridgeFailureReference() {
		return mqfbCicsBridgeFailure.getReference();
	}

	/**
	 * Getter for mqfbCicsBridgeFailure attribute.
	 * @return mqfbCicsBridgeFailure attribute
	 */
	public int getMqfbCicsBridgeFailure() {
		return mqfbCicsBridgeFailure.getValue();
	}

	/**
	 * Setter for mqfbCicsBridgeFailure attribute.
	 * @param mqfbCicsBridgeFailure the new value of mqfbCicsBridgeFailure
	 */
	public void setMqfbCicsBridgeFailure(int mqfbCicsBridgeFailure) {
		this.mqfbCicsBridgeFailure.setValue(mqfbCicsBridgeFailure);
	}
	/**
	 * Gets the reference for attribute mqfbCicsCorrelIdError.
	 * @return the mqfbCicsCorrelIdError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsCorrelIdErrorReference() {
		return mqfbCicsCorrelIdError.getReference();
	}

	/**
	 * Getter for mqfbCicsCorrelIdError attribute.
	 * @return mqfbCicsCorrelIdError attribute
	 */
	public int getMqfbCicsCorrelIdError() {
		return mqfbCicsCorrelIdError.getValue();
	}

	/**
	 * Setter for mqfbCicsCorrelIdError attribute.
	 * @param mqfbCicsCorrelIdError the new value of mqfbCicsCorrelIdError
	 */
	public void setMqfbCicsCorrelIdError(int mqfbCicsCorrelIdError) {
		this.mqfbCicsCorrelIdError.setValue(mqfbCicsCorrelIdError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsCcsidError.
	 * @return the mqfbCicsCcsidError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsCcsidErrorReference() {
		return mqfbCicsCcsidError.getReference();
	}

	/**
	 * Getter for mqfbCicsCcsidError attribute.
	 * @return mqfbCicsCcsidError attribute
	 */
	public int getMqfbCicsCcsidError() {
		return mqfbCicsCcsidError.getValue();
	}

	/**
	 * Setter for mqfbCicsCcsidError attribute.
	 * @param mqfbCicsCcsidError the new value of mqfbCicsCcsidError
	 */
	public void setMqfbCicsCcsidError(int mqfbCicsCcsidError) {
		this.mqfbCicsCcsidError.setValue(mqfbCicsCcsidError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsEncodingError.
	 * @return the mqfbCicsEncodingError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsEncodingErrorReference() {
		return mqfbCicsEncodingError.getReference();
	}

	/**
	 * Getter for mqfbCicsEncodingError attribute.
	 * @return mqfbCicsEncodingError attribute
	 */
	public int getMqfbCicsEncodingError() {
		return mqfbCicsEncodingError.getValue();
	}

	/**
	 * Setter for mqfbCicsEncodingError attribute.
	 * @param mqfbCicsEncodingError the new value of mqfbCicsEncodingError
	 */
	public void setMqfbCicsEncodingError(int mqfbCicsEncodingError) {
		this.mqfbCicsEncodingError.setValue(mqfbCicsEncodingError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsCihError.
	 * @return the mqfbCicsCihError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsCihErrorReference() {
		return mqfbCicsCihError.getReference();
	}

	/**
	 * Getter for mqfbCicsCihError attribute.
	 * @return mqfbCicsCihError attribute
	 */
	public int getMqfbCicsCihError() {
		return mqfbCicsCihError.getValue();
	}

	/**
	 * Setter for mqfbCicsCihError attribute.
	 * @param mqfbCicsCihError the new value of mqfbCicsCihError
	 */
	public void setMqfbCicsCihError(int mqfbCicsCihError) {
		this.mqfbCicsCihError.setValue(mqfbCicsCihError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsUowError.
	 * @return the mqfbCicsUowError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsUowErrorReference() {
		return mqfbCicsUowError.getReference();
	}

	/**
	 * Getter for mqfbCicsUowError attribute.
	 * @return mqfbCicsUowError attribute
	 */
	public int getMqfbCicsUowError() {
		return mqfbCicsUowError.getValue();
	}

	/**
	 * Setter for mqfbCicsUowError attribute.
	 * @param mqfbCicsUowError the new value of mqfbCicsUowError
	 */
	public void setMqfbCicsUowError(int mqfbCicsUowError) {
		this.mqfbCicsUowError.setValue(mqfbCicsUowError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsCommareaError.
	 * @return the mqfbCicsCommareaError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsCommareaErrorReference() {
		return mqfbCicsCommareaError.getReference();
	}

	/**
	 * Getter for mqfbCicsCommareaError attribute.
	 * @return mqfbCicsCommareaError attribute
	 */
	public int getMqfbCicsCommareaError() {
		return mqfbCicsCommareaError.getValue();
	}

	/**
	 * Setter for mqfbCicsCommareaError attribute.
	 * @param mqfbCicsCommareaError the new value of mqfbCicsCommareaError
	 */
	public void setMqfbCicsCommareaError(int mqfbCicsCommareaError) {
		this.mqfbCicsCommareaError.setValue(mqfbCicsCommareaError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsApplNotStarted.
	 * @return the mqfbCicsApplNotStarted attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsApplNotStartedReference() {
		return mqfbCicsApplNotStarted.getReference();
	}

	/**
	 * Getter for mqfbCicsApplNotStarted attribute.
	 * @return mqfbCicsApplNotStarted attribute
	 */
	public int getMqfbCicsApplNotStarted() {
		return mqfbCicsApplNotStarted.getValue();
	}

	/**
	 * Setter for mqfbCicsApplNotStarted attribute.
	 * @param mqfbCicsApplNotStarted the new value of mqfbCicsApplNotStarted
	 */
	public void setMqfbCicsApplNotStarted(int mqfbCicsApplNotStarted) {
		this.mqfbCicsApplNotStarted.setValue(mqfbCicsApplNotStarted);
	}
	/**
	 * Gets the reference for attribute mqfbCicsApplAbended.
	 * @return the mqfbCicsApplAbended attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsApplAbendedReference() {
		return mqfbCicsApplAbended.getReference();
	}

	/**
	 * Getter for mqfbCicsApplAbended attribute.
	 * @return mqfbCicsApplAbended attribute
	 */
	public int getMqfbCicsApplAbended() {
		return mqfbCicsApplAbended.getValue();
	}

	/**
	 * Setter for mqfbCicsApplAbended attribute.
	 * @param mqfbCicsApplAbended the new value of mqfbCicsApplAbended
	 */
	public void setMqfbCicsApplAbended(int mqfbCicsApplAbended) {
		this.mqfbCicsApplAbended.setValue(mqfbCicsApplAbended);
	}
	/**
	 * Gets the reference for attribute mqfbCicsDlqError.
	 * @return the mqfbCicsDlqError attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsDlqErrorReference() {
		return mqfbCicsDlqError.getReference();
	}

	/**
	 * Getter for mqfbCicsDlqError attribute.
	 * @return mqfbCicsDlqError attribute
	 */
	public int getMqfbCicsDlqError() {
		return mqfbCicsDlqError.getValue();
	}

	/**
	 * Setter for mqfbCicsDlqError attribute.
	 * @param mqfbCicsDlqError the new value of mqfbCicsDlqError
	 */
	public void setMqfbCicsDlqError(int mqfbCicsDlqError) {
		this.mqfbCicsDlqError.setValue(mqfbCicsDlqError);
	}
	/**
	 * Gets the reference for attribute mqfbCicsUowBackedOut.
	 * @return the mqfbCicsUowBackedOut attribute reference
	 */
	public ElementaryRangeReference getMqfbCicsUowBackedOutReference() {
		return mqfbCicsUowBackedOut.getReference();
	}

	/**
	 * Getter for mqfbCicsUowBackedOut attribute.
	 * @return mqfbCicsUowBackedOut attribute
	 */
	public int getMqfbCicsUowBackedOut() {
		return mqfbCicsUowBackedOut.getValue();
	}

	/**
	 * Setter for mqfbCicsUowBackedOut attribute.
	 * @param mqfbCicsUowBackedOut the new value of mqfbCicsUowBackedOut
	 */
	public void setMqfbCicsUowBackedOut(int mqfbCicsUowBackedOut) {
		this.mqfbCicsUowBackedOut.setValue(mqfbCicsUowBackedOut);
	}
	/**
	 * Gets the reference for attribute mqfbPublicationsOnRequest.
	 * @return the mqfbPublicationsOnRequest attribute reference
	 */
	public ElementaryRangeReference getMqfbPublicationsOnRequestReference() {
		return mqfbPublicationsOnRequest.getReference();
	}

	/**
	 * Getter for mqfbPublicationsOnRequest attribute.
	 * @return mqfbPublicationsOnRequest attribute
	 */
	public int getMqfbPublicationsOnRequest() {
		return mqfbPublicationsOnRequest.getValue();
	}

	/**
	 * Setter for mqfbPublicationsOnRequest attribute.
	 * @param mqfbPublicationsOnRequest the new value of mqfbPublicationsOnRequest
	 */
	public void setMqfbPublicationsOnRequest(int mqfbPublicationsOnRequest) {
		this.mqfbPublicationsOnRequest.setValue(mqfbPublicationsOnRequest);
	}
	/**
	 * Gets the reference for attribute mqfbSubscriberIsPublisher.
	 * @return the mqfbSubscriberIsPublisher attribute reference
	 */
	public ElementaryRangeReference getMqfbSubscriberIsPublisherReference() {
		return mqfbSubscriberIsPublisher.getReference();
	}

	/**
	 * Getter for mqfbSubscriberIsPublisher attribute.
	 * @return mqfbSubscriberIsPublisher attribute
	 */
	public int getMqfbSubscriberIsPublisher() {
		return mqfbSubscriberIsPublisher.getValue();
	}

	/**
	 * Setter for mqfbSubscriberIsPublisher attribute.
	 * @param mqfbSubscriberIsPublisher the new value of mqfbSubscriberIsPublisher
	 */
	public void setMqfbSubscriberIsPublisher(int mqfbSubscriberIsPublisher) {
		this.mqfbSubscriberIsPublisher.setValue(mqfbSubscriberIsPublisher);
	}
	/**
	 * Gets the reference for attribute mqfbMsgScopeMismatch.
	 * @return the mqfbMsgScopeMismatch attribute reference
	 */
	public ElementaryRangeReference getMqfbMsgScopeMismatchReference() {
		return mqfbMsgScopeMismatch.getReference();
	}

	/**
	 * Getter for mqfbMsgScopeMismatch attribute.
	 * @return mqfbMsgScopeMismatch attribute
	 */
	public int getMqfbMsgScopeMismatch() {
		return mqfbMsgScopeMismatch.getValue();
	}

	/**
	 * Setter for mqfbMsgScopeMismatch attribute.
	 * @param mqfbMsgScopeMismatch the new value of mqfbMsgScopeMismatch
	 */
	public void setMqfbMsgScopeMismatch(int mqfbMsgScopeMismatch) {
		this.mqfbMsgScopeMismatch.setValue(mqfbMsgScopeMismatch);
	}
	/**
	 * Gets the reference for attribute mqfbSelectorMismatch.
	 * @return the mqfbSelectorMismatch attribute reference
	 */
	public ElementaryRangeReference getMqfbSelectorMismatchReference() {
		return mqfbSelectorMismatch.getReference();
	}

	/**
	 * Getter for mqfbSelectorMismatch attribute.
	 * @return mqfbSelectorMismatch attribute
	 */
	public int getMqfbSelectorMismatch() {
		return mqfbSelectorMismatch.getValue();
	}

	/**
	 * Setter for mqfbSelectorMismatch attribute.
	 * @param mqfbSelectorMismatch the new value of mqfbSelectorMismatch
	 */
	public void setMqfbSelectorMismatch(int mqfbSelectorMismatch) {
		this.mqfbSelectorMismatch.setValue(mqfbSelectorMismatch);
	}
	/**
	 * Gets the reference for attribute mqfbNotAGroupurMsg.
	 * @return the mqfbNotAGroupurMsg attribute reference
	 */
	public ElementaryRangeReference getMqfbNotAGroupurMsgReference() {
		return mqfbNotAGroupurMsg.getReference();
	}

	/**
	 * Getter for mqfbNotAGroupurMsg attribute.
	 * @return mqfbNotAGroupurMsg attribute
	 */
	public int getMqfbNotAGroupurMsg() {
		return mqfbNotAGroupurMsg.getValue();
	}

	/**
	 * Setter for mqfbNotAGroupurMsg attribute.
	 * @param mqfbNotAGroupurMsg the new value of mqfbNotAGroupurMsg
	 */
	public void setMqfbNotAGroupurMsg(int mqfbNotAGroupurMsg) {
		this.mqfbNotAGroupurMsg.setValue(mqfbNotAGroupurMsg);
	}
	/**
	 * Gets the reference for attribute mqfbImsNack1aReasonFirst.
	 * @return the mqfbImsNack1aReasonFirst attribute reference
	 */
	public ElementaryRangeReference getMqfbImsNack1aReasonFirstReference() {
		return mqfbImsNack1aReasonFirst.getReference();
	}

	/**
	 * Getter for mqfbImsNack1aReasonFirst attribute.
	 * @return mqfbImsNack1aReasonFirst attribute
	 */
	public int getMqfbImsNack1aReasonFirst() {
		return mqfbImsNack1aReasonFirst.getValue();
	}

	/**
	 * Setter for mqfbImsNack1aReasonFirst attribute.
	 * @param mqfbImsNack1aReasonFirst the new value of mqfbImsNack1aReasonFirst
	 */
	public void setMqfbImsNack1aReasonFirst(int mqfbImsNack1aReasonFirst) {
		this.mqfbImsNack1aReasonFirst.setValue(mqfbImsNack1aReasonFirst);
	}
	/**
	 * Gets the reference for attribute mqfbImsNack1aReasonLast.
	 * @return the mqfbImsNack1aReasonLast attribute reference
	 */
	public ElementaryRangeReference getMqfbImsNack1aReasonLastReference() {
		return mqfbImsNack1aReasonLast.getReference();
	}

	/**
	 * Getter for mqfbImsNack1aReasonLast attribute.
	 * @return mqfbImsNack1aReasonLast attribute
	 */
	public int getMqfbImsNack1aReasonLast() {
		return mqfbImsNack1aReasonLast.getValue();
	}

	/**
	 * Setter for mqfbImsNack1aReasonLast attribute.
	 * @param mqfbImsNack1aReasonLast the new value of mqfbImsNack1aReasonLast
	 */
	public void setMqfbImsNack1aReasonLast(int mqfbImsNack1aReasonLast) {
		this.mqfbImsNack1aReasonLast.setValue(mqfbImsNack1aReasonLast);
	}
	/**
	 * Gets the reference for attribute mqfbSystemLast.
	 * @return the mqfbSystemLast attribute reference
	 */
	public ElementaryRangeReference getMqfbSystemLastReference() {
		return mqfbSystemLast.getReference();
	}

	/**
	 * Getter for mqfbSystemLast attribute.
	 * @return mqfbSystemLast attribute
	 */
	public int getMqfbSystemLast() {
		return mqfbSystemLast.getValue();
	}

	/**
	 * Setter for mqfbSystemLast attribute.
	 * @param mqfbSystemLast the new value of mqfbSystemLast
	 */
	public void setMqfbSystemLast(int mqfbSystemLast) {
		this.mqfbSystemLast.setValue(mqfbSystemLast);
	}
	/**
	 * Gets the reference for attribute mqfbApplFirst.
	 * @return the mqfbApplFirst attribute reference
	 */
	public ElementaryRangeReference getMqfbApplFirstReference() {
		return mqfbApplFirst.getReference();
	}

	/**
	 * Getter for mqfbApplFirst attribute.
	 * @return mqfbApplFirst attribute
	 */
	public int getMqfbApplFirst() {
		return mqfbApplFirst.getValue();
	}

	/**
	 * Setter for mqfbApplFirst attribute.
	 * @param mqfbApplFirst the new value of mqfbApplFirst
	 */
	public void setMqfbApplFirst(int mqfbApplFirst) {
		this.mqfbApplFirst.setValue(mqfbApplFirst);
	}
	/**
	 * Gets the reference for attribute mqfbApplLast.
	 * @return the mqfbApplLast attribute reference
	 */
	public ElementaryRangeReference getMqfbApplLastReference() {
		return mqfbApplLast.getReference();
	}

	/**
	 * Getter for mqfbApplLast attribute.
	 * @return mqfbApplLast attribute
	 */
	public int getMqfbApplLast() {
		return mqfbApplLast.getValue();
	}

	/**
	 * Setter for mqfbApplLast attribute.
	 * @param mqfbApplLast the new value of mqfbApplLast
	 */
	public void setMqfbApplLast(int mqfbApplLast) {
		this.mqfbApplLast.setValue(mqfbApplLast);
	}
	/**
	 * Gets the reference for attribute mqencNative.
	 * @return the mqencNative attribute reference
	 */
	public ElementaryRangeReference getMqencNativeReference() {
		return mqencNative.getReference();
	}

	/**
	 * Getter for mqencNative attribute.
	 * @return mqencNative attribute
	 */
	public int getMqencNative() {
		return mqencNative.getValue();
	}

	/**
	 * Setter for mqencNative attribute.
	 * @param mqencNative the new value of mqencNative
	 */
	public void setMqencNative(int mqencNative) {
		this.mqencNative.setValue(mqencNative);
	}
	/**
	 * Gets the reference for attribute mqencIntegerMask.
	 * @return the mqencIntegerMask attribute reference
	 */
	public ElementaryRangeReference getMqencIntegerMaskReference() {
		return mqencIntegerMask.getReference();
	}

	/**
	 * Getter for mqencIntegerMask attribute.
	 * @return mqencIntegerMask attribute
	 */
	public int getMqencIntegerMask() {
		return mqencIntegerMask.getValue();
	}

	/**
	 * Setter for mqencIntegerMask attribute.
	 * @param mqencIntegerMask the new value of mqencIntegerMask
	 */
	public void setMqencIntegerMask(int mqencIntegerMask) {
		this.mqencIntegerMask.setValue(mqencIntegerMask);
	}
	/**
	 * Gets the reference for attribute mqencDecimalMask.
	 * @return the mqencDecimalMask attribute reference
	 */
	public ElementaryRangeReference getMqencDecimalMaskReference() {
		return mqencDecimalMask.getReference();
	}

	/**
	 * Getter for mqencDecimalMask attribute.
	 * @return mqencDecimalMask attribute
	 */
	public int getMqencDecimalMask() {
		return mqencDecimalMask.getValue();
	}

	/**
	 * Setter for mqencDecimalMask attribute.
	 * @param mqencDecimalMask the new value of mqencDecimalMask
	 */
	public void setMqencDecimalMask(int mqencDecimalMask) {
		this.mqencDecimalMask.setValue(mqencDecimalMask);
	}
	/**
	 * Gets the reference for attribute mqencFloatMask.
	 * @return the mqencFloatMask attribute reference
	 */
	public ElementaryRangeReference getMqencFloatMaskReference() {
		return mqencFloatMask.getReference();
	}

	/**
	 * Getter for mqencFloatMask attribute.
	 * @return mqencFloatMask attribute
	 */
	public int getMqencFloatMask() {
		return mqencFloatMask.getValue();
	}

	/**
	 * Setter for mqencFloatMask attribute.
	 * @param mqencFloatMask the new value of mqencFloatMask
	 */
	public void setMqencFloatMask(int mqencFloatMask) {
		this.mqencFloatMask.setValue(mqencFloatMask);
	}
	/**
	 * Gets the reference for attribute mqencReservedMask.
	 * @return the mqencReservedMask attribute reference
	 */
	public ElementaryRangeReference getMqencReservedMaskReference() {
		return mqencReservedMask.getReference();
	}

	/**
	 * Getter for mqencReservedMask attribute.
	 * @return mqencReservedMask attribute
	 */
	public int getMqencReservedMask() {
		return mqencReservedMask.getValue();
	}

	/**
	 * Setter for mqencReservedMask attribute.
	 * @param mqencReservedMask the new value of mqencReservedMask
	 */
	public void setMqencReservedMask(int mqencReservedMask) {
		this.mqencReservedMask.setValue(mqencReservedMask);
	}
	/**
	 * Gets the reference for attribute mqencIntegerUndefined.
	 * @return the mqencIntegerUndefined attribute reference
	 */
	public ElementaryRangeReference getMqencIntegerUndefinedReference() {
		return mqencIntegerUndefined.getReference();
	}

	/**
	 * Getter for mqencIntegerUndefined attribute.
	 * @return mqencIntegerUndefined attribute
	 */
	public int getMqencIntegerUndefined() {
		return mqencIntegerUndefined.getValue();
	}

	/**
	 * Setter for mqencIntegerUndefined attribute.
	 * @param mqencIntegerUndefined the new value of mqencIntegerUndefined
	 */
	public void setMqencIntegerUndefined(int mqencIntegerUndefined) {
		this.mqencIntegerUndefined.setValue(mqencIntegerUndefined);
	}
	/**
	 * Gets the reference for attribute mqencIntegerNormal.
	 * @return the mqencIntegerNormal attribute reference
	 */
	public ElementaryRangeReference getMqencIntegerNormalReference() {
		return mqencIntegerNormal.getReference();
	}

	/**
	 * Getter for mqencIntegerNormal attribute.
	 * @return mqencIntegerNormal attribute
	 */
	public int getMqencIntegerNormal() {
		return mqencIntegerNormal.getValue();
	}

	/**
	 * Setter for mqencIntegerNormal attribute.
	 * @param mqencIntegerNormal the new value of mqencIntegerNormal
	 */
	public void setMqencIntegerNormal(int mqencIntegerNormal) {
		this.mqencIntegerNormal.setValue(mqencIntegerNormal);
	}
	/**
	 * Gets the reference for attribute mqencIntegerReversed.
	 * @return the mqencIntegerReversed attribute reference
	 */
	public ElementaryRangeReference getMqencIntegerReversedReference() {
		return mqencIntegerReversed.getReference();
	}

	/**
	 * Getter for mqencIntegerReversed attribute.
	 * @return mqencIntegerReversed attribute
	 */
	public int getMqencIntegerReversed() {
		return mqencIntegerReversed.getValue();
	}

	/**
	 * Setter for mqencIntegerReversed attribute.
	 * @param mqencIntegerReversed the new value of mqencIntegerReversed
	 */
	public void setMqencIntegerReversed(int mqencIntegerReversed) {
		this.mqencIntegerReversed.setValue(mqencIntegerReversed);
	}
	/**
	 * Gets the reference for attribute mqencDecimalUndefined.
	 * @return the mqencDecimalUndefined attribute reference
	 */
	public ElementaryRangeReference getMqencDecimalUndefinedReference() {
		return mqencDecimalUndefined.getReference();
	}

	/**
	 * Getter for mqencDecimalUndefined attribute.
	 * @return mqencDecimalUndefined attribute
	 */
	public int getMqencDecimalUndefined() {
		return mqencDecimalUndefined.getValue();
	}

	/**
	 * Setter for mqencDecimalUndefined attribute.
	 * @param mqencDecimalUndefined the new value of mqencDecimalUndefined
	 */
	public void setMqencDecimalUndefined(int mqencDecimalUndefined) {
		this.mqencDecimalUndefined.setValue(mqencDecimalUndefined);
	}
	/**
	 * Gets the reference for attribute mqencDecimalNormal.
	 * @return the mqencDecimalNormal attribute reference
	 */
	public ElementaryRangeReference getMqencDecimalNormalReference() {
		return mqencDecimalNormal.getReference();
	}

	/**
	 * Getter for mqencDecimalNormal attribute.
	 * @return mqencDecimalNormal attribute
	 */
	public int getMqencDecimalNormal() {
		return mqencDecimalNormal.getValue();
	}

	/**
	 * Setter for mqencDecimalNormal attribute.
	 * @param mqencDecimalNormal the new value of mqencDecimalNormal
	 */
	public void setMqencDecimalNormal(int mqencDecimalNormal) {
		this.mqencDecimalNormal.setValue(mqencDecimalNormal);
	}
	/**
	 * Gets the reference for attribute mqencDecimalReversed.
	 * @return the mqencDecimalReversed attribute reference
	 */
	public ElementaryRangeReference getMqencDecimalReversedReference() {
		return mqencDecimalReversed.getReference();
	}

	/**
	 * Getter for mqencDecimalReversed attribute.
	 * @return mqencDecimalReversed attribute
	 */
	public int getMqencDecimalReversed() {
		return mqencDecimalReversed.getValue();
	}

	/**
	 * Setter for mqencDecimalReversed attribute.
	 * @param mqencDecimalReversed the new value of mqencDecimalReversed
	 */
	public void setMqencDecimalReversed(int mqencDecimalReversed) {
		this.mqencDecimalReversed.setValue(mqencDecimalReversed);
	}
	/**
	 * Gets the reference for attribute mqencFloatUndefined.
	 * @return the mqencFloatUndefined attribute reference
	 */
	public ElementaryRangeReference getMqencFloatUndefinedReference() {
		return mqencFloatUndefined.getReference();
	}

	/**
	 * Getter for mqencFloatUndefined attribute.
	 * @return mqencFloatUndefined attribute
	 */
	public int getMqencFloatUndefined() {
		return mqencFloatUndefined.getValue();
	}

	/**
	 * Setter for mqencFloatUndefined attribute.
	 * @param mqencFloatUndefined the new value of mqencFloatUndefined
	 */
	public void setMqencFloatUndefined(int mqencFloatUndefined) {
		this.mqencFloatUndefined.setValue(mqencFloatUndefined);
	}
	/**
	 * Gets the reference for attribute mqencFloatIeeeNormal.
	 * @return the mqencFloatIeeeNormal attribute reference
	 */
	public ElementaryRangeReference getMqencFloatIeeeNormalReference() {
		return mqencFloatIeeeNormal.getReference();
	}

	/**
	 * Getter for mqencFloatIeeeNormal attribute.
	 * @return mqencFloatIeeeNormal attribute
	 */
	public int getMqencFloatIeeeNormal() {
		return mqencFloatIeeeNormal.getValue();
	}

	/**
	 * Setter for mqencFloatIeeeNormal attribute.
	 * @param mqencFloatIeeeNormal the new value of mqencFloatIeeeNormal
	 */
	public void setMqencFloatIeeeNormal(int mqencFloatIeeeNormal) {
		this.mqencFloatIeeeNormal.setValue(mqencFloatIeeeNormal);
	}
	/**
	 * Gets the reference for attribute mqencFloatIeeeReversed.
	 * @return the mqencFloatIeeeReversed attribute reference
	 */
	public ElementaryRangeReference getMqencFloatIeeeReversedReference() {
		return mqencFloatIeeeReversed.getReference();
	}

	/**
	 * Getter for mqencFloatIeeeReversed attribute.
	 * @return mqencFloatIeeeReversed attribute
	 */
	public int getMqencFloatIeeeReversed() {
		return mqencFloatIeeeReversed.getValue();
	}

	/**
	 * Setter for mqencFloatIeeeReversed attribute.
	 * @param mqencFloatIeeeReversed the new value of mqencFloatIeeeReversed
	 */
	public void setMqencFloatIeeeReversed(int mqencFloatIeeeReversed) {
		this.mqencFloatIeeeReversed.setValue(mqencFloatIeeeReversed);
	}
	/**
	 * Gets the reference for attribute mqencFloatS390.
	 * @return the mqencFloatS390 attribute reference
	 */
	public ElementaryRangeReference getMqencFloatS390Reference() {
		return mqencFloatS390.getReference();
	}

	/**
	 * Getter for mqencFloatS390 attribute.
	 * @return mqencFloatS390 attribute
	 */
	public int getMqencFloatS390() {
		return mqencFloatS390.getValue();
	}

	/**
	 * Setter for mqencFloatS390 attribute.
	 * @param mqencFloatS390 the new value of mqencFloatS390
	 */
	public void setMqencFloatS390(int mqencFloatS390) {
		this.mqencFloatS390.setValue(mqencFloatS390);
	}
	/**
	 * Gets the reference for attribute mqencFloatTns.
	 * @return the mqencFloatTns attribute reference
	 */
	public ElementaryRangeReference getMqencFloatTnsReference() {
		return mqencFloatTns.getReference();
	}

	/**
	 * Getter for mqencFloatTns attribute.
	 * @return mqencFloatTns attribute
	 */
	public int getMqencFloatTns() {
		return mqencFloatTns.getValue();
	}

	/**
	 * Setter for mqencFloatTns attribute.
	 * @param mqencFloatTns the new value of mqencFloatTns
	 */
	public void setMqencFloatTns(int mqencFloatTns) {
		this.mqencFloatTns.setValue(mqencFloatTns);
	}
	/**
	 * Gets the reference for attribute mqencNormal.
	 * @return the mqencNormal attribute reference
	 */
	public ElementaryRangeReference getMqencNormalReference() {
		return mqencNormal.getReference();
	}

	/**
	 * Getter for mqencNormal attribute.
	 * @return mqencNormal attribute
	 */
	public int getMqencNormal() {
		return mqencNormal.getValue();
	}

	/**
	 * Setter for mqencNormal attribute.
	 * @param mqencNormal the new value of mqencNormal
	 */
	public void setMqencNormal(int mqencNormal) {
		this.mqencNormal.setValue(mqencNormal);
	}
	/**
	 * Gets the reference for attribute mqencReversed.
	 * @return the mqencReversed attribute reference
	 */
	public ElementaryRangeReference getMqencReversedReference() {
		return mqencReversed.getReference();
	}

	/**
	 * Getter for mqencReversed attribute.
	 * @return mqencReversed attribute
	 */
	public int getMqencReversed() {
		return mqencReversed.getValue();
	}

	/**
	 * Setter for mqencReversed attribute.
	 * @param mqencReversed the new value of mqencReversed
	 */
	public void setMqencReversed(int mqencReversed) {
		this.mqencReversed.setValue(mqencReversed);
	}
	/**
	 * Gets the reference for attribute mqencS390.
	 * @return the mqencS390 attribute reference
	 */
	public ElementaryRangeReference getMqencS390Reference() {
		return mqencS390.getReference();
	}

	/**
	 * Getter for mqencS390 attribute.
	 * @return mqencS390 attribute
	 */
	public int getMqencS390() {
		return mqencS390.getValue();
	}

	/**
	 * Setter for mqencS390 attribute.
	 * @param mqencS390 the new value of mqencS390
	 */
	public void setMqencS390(int mqencS390) {
		this.mqencS390.setValue(mqencS390);
	}
	/**
	 * Gets the reference for attribute mqencTns.
	 * @return the mqencTns attribute reference
	 */
	public ElementaryRangeReference getMqencTnsReference() {
		return mqencTns.getReference();
	}

	/**
	 * Getter for mqencTns attribute.
	 * @return mqencTns attribute
	 */
	public int getMqencTns() {
		return mqencTns.getValue();
	}

	/**
	 * Setter for mqencTns attribute.
	 * @param mqencTns the new value of mqencTns
	 */
	public void setMqencTns(int mqencTns) {
		this.mqencTns.setValue(mqencTns);
	}
	/**
	 * Gets the reference for attribute mqencAsPublished.
	 * @return the mqencAsPublished attribute reference
	 */
	public ElementaryRangeReference getMqencAsPublishedReference() {
		return mqencAsPublished.getReference();
	}

	/**
	 * Getter for mqencAsPublished attribute.
	 * @return mqencAsPublished attribute
	 */
	public int getMqencAsPublished() {
		return mqencAsPublished.getValue();
	}

	/**
	 * Setter for mqencAsPublished attribute.
	 * @param mqencAsPublished the new value of mqencAsPublished
	 */
	public void setMqencAsPublished(int mqencAsPublished) {
		this.mqencAsPublished.setValue(mqencAsPublished);
	}
	/**
	 * Gets the reference for attribute mqccsiUndefined.
	 * @return the mqccsiUndefined attribute reference
	 */
	public ElementaryRangeReference getMqccsiUndefinedReference() {
		return mqccsiUndefined.getReference();
	}

	/**
	 * Getter for mqccsiUndefined attribute.
	 * @return mqccsiUndefined attribute
	 */
	public int getMqccsiUndefined() {
		return mqccsiUndefined.getValue();
	}

	/**
	 * Setter for mqccsiUndefined attribute.
	 * @param mqccsiUndefined the new value of mqccsiUndefined
	 */
	public void setMqccsiUndefined(int mqccsiUndefined) {
		this.mqccsiUndefined.setValue(mqccsiUndefined);
	}
	/**
	 * Gets the reference for attribute mqccsiDefault.
	 * @return the mqccsiDefault attribute reference
	 */
	public ElementaryRangeReference getMqccsiDefaultReference() {
		return mqccsiDefault.getReference();
	}

	/**
	 * Getter for mqccsiDefault attribute.
	 * @return mqccsiDefault attribute
	 */
	public int getMqccsiDefault() {
		return mqccsiDefault.getValue();
	}

	/**
	 * Setter for mqccsiDefault attribute.
	 * @param mqccsiDefault the new value of mqccsiDefault
	 */
	public void setMqccsiDefault(int mqccsiDefault) {
		this.mqccsiDefault.setValue(mqccsiDefault);
	}
	/**
	 * Gets the reference for attribute mqccsiQMgr.
	 * @return the mqccsiQMgr attribute reference
	 */
	public ElementaryRangeReference getMqccsiQMgrReference() {
		return mqccsiQMgr.getReference();
	}

	/**
	 * Getter for mqccsiQMgr attribute.
	 * @return mqccsiQMgr attribute
	 */
	public int getMqccsiQMgr() {
		return mqccsiQMgr.getValue();
	}

	/**
	 * Setter for mqccsiQMgr attribute.
	 * @param mqccsiQMgr the new value of mqccsiQMgr
	 */
	public void setMqccsiQMgr(int mqccsiQMgr) {
		this.mqccsiQMgr.setValue(mqccsiQMgr);
	}
	/**
	 * Gets the reference for attribute mqccsiInherit.
	 * @return the mqccsiInherit attribute reference
	 */
	public ElementaryRangeReference getMqccsiInheritReference() {
		return mqccsiInherit.getReference();
	}

	/**
	 * Getter for mqccsiInherit attribute.
	 * @return mqccsiInherit attribute
	 */
	public int getMqccsiInherit() {
		return mqccsiInherit.getValue();
	}

	/**
	 * Setter for mqccsiInherit attribute.
	 * @param mqccsiInherit the new value of mqccsiInherit
	 */
	public void setMqccsiInherit(int mqccsiInherit) {
		this.mqccsiInherit.setValue(mqccsiInherit);
	}
	/**
	 * Gets the reference for attribute mqccsiEmbedded.
	 * @return the mqccsiEmbedded attribute reference
	 */
	public ElementaryRangeReference getMqccsiEmbeddedReference() {
		return mqccsiEmbedded.getReference();
	}

	/**
	 * Getter for mqccsiEmbedded attribute.
	 * @return mqccsiEmbedded attribute
	 */
	public int getMqccsiEmbedded() {
		return mqccsiEmbedded.getValue();
	}

	/**
	 * Setter for mqccsiEmbedded attribute.
	 * @param mqccsiEmbedded the new value of mqccsiEmbedded
	 */
	public void setMqccsiEmbedded(int mqccsiEmbedded) {
		this.mqccsiEmbedded.setValue(mqccsiEmbedded);
	}
	/**
	 * Gets the reference for attribute mqccsiAppl.
	 * @return the mqccsiAppl attribute reference
	 */
	public ElementaryRangeReference getMqccsiApplReference() {
		return mqccsiAppl.getReference();
	}

	/**
	 * Getter for mqccsiAppl attribute.
	 * @return mqccsiAppl attribute
	 */
	public int getMqccsiAppl() {
		return mqccsiAppl.getValue();
	}

	/**
	 * Setter for mqccsiAppl attribute.
	 * @param mqccsiAppl the new value of mqccsiAppl
	 */
	public void setMqccsiAppl(int mqccsiAppl) {
		this.mqccsiAppl.setValue(mqccsiAppl);
	}
	/**
	 * Gets the reference for attribute mqccsiAsPublished.
	 * @return the mqccsiAsPublished attribute reference
	 */
	public ElementaryRangeReference getMqccsiAsPublishedReference() {
		return mqccsiAsPublished.getReference();
	}

	/**
	 * Getter for mqccsiAsPublished attribute.
	 * @return mqccsiAsPublished attribute
	 */
	public int getMqccsiAsPublished() {
		return mqccsiAsPublished.getValue();
	}

	/**
	 * Setter for mqccsiAsPublished attribute.
	 * @param mqccsiAsPublished the new value of mqccsiAsPublished
	 */
	public void setMqccsiAsPublished(int mqccsiAsPublished) {
		this.mqccsiAsPublished.setValue(mqccsiAsPublished);
	}
	/**
	 * Gets the reference for attribute mqfmtNone.
	 * @return the mqfmtNone attribute reference
	 */
	public ElementaryRangeReference getMqfmtNoneReference() {
		return mqfmtNone.getReference();
	}

	/**
	 * Getter for mqfmtNone attribute.
	 * @return mqfmtNone attribute
	 */
	public String getMqfmtNone() {
		return mqfmtNone.getValue();
	}

	/**
	 * Setter for mqfmtNone attribute.
	 * @param mqfmtNone the new value of mqfmtNone
	 */
	public void setMqfmtNone(String mqfmtNone) {
		this.mqfmtNone.setValue(mqfmtNone);
	}
	/**
	 * Gets the reference for attribute mqfmtAdmin.
	 * @return the mqfmtAdmin attribute reference
	 */
	public ElementaryRangeReference getMqfmtAdminReference() {
		return mqfmtAdmin.getReference();
	}

	/**
	 * Getter for mqfmtAdmin attribute.
	 * @return mqfmtAdmin attribute
	 */
	public String getMqfmtAdmin() {
		return mqfmtAdmin.getValue();
	}

	/**
	 * Setter for mqfmtAdmin attribute.
	 * @param mqfmtAdmin the new value of mqfmtAdmin
	 */
	public void setMqfmtAdmin(String mqfmtAdmin) {
		this.mqfmtAdmin.setValue(mqfmtAdmin);
	}
	/**
	 * Gets the reference for attribute mqfmtAmqp.
	 * @return the mqfmtAmqp attribute reference
	 */
	public ElementaryRangeReference getMqfmtAmqpReference() {
		return mqfmtAmqp.getReference();
	}

	/**
	 * Getter for mqfmtAmqp attribute.
	 * @return mqfmtAmqp attribute
	 */
	public String getMqfmtAmqp() {
		return mqfmtAmqp.getValue();
	}

	/**
	 * Setter for mqfmtAmqp attribute.
	 * @param mqfmtAmqp the new value of mqfmtAmqp
	 */
	public void setMqfmtAmqp(String mqfmtAmqp) {
		this.mqfmtAmqp.setValue(mqfmtAmqp);
	}
	/**
	 * Gets the reference for attribute mqfmtChannelCompleted.
	 * @return the mqfmtChannelCompleted attribute reference
	 */
	public ElementaryRangeReference getMqfmtChannelCompletedReference() {
		return mqfmtChannelCompleted.getReference();
	}

	/**
	 * Getter for mqfmtChannelCompleted attribute.
	 * @return mqfmtChannelCompleted attribute
	 */
	public String getMqfmtChannelCompleted() {
		return mqfmtChannelCompleted.getValue();
	}

	/**
	 * Setter for mqfmtChannelCompleted attribute.
	 * @param mqfmtChannelCompleted the new value of mqfmtChannelCompleted
	 */
	public void setMqfmtChannelCompleted(String mqfmtChannelCompleted) {
		this.mqfmtChannelCompleted.setValue(mqfmtChannelCompleted);
	}
	/**
	 * Gets the reference for attribute mqfmtCics.
	 * @return the mqfmtCics attribute reference
	 */
	public ElementaryRangeReference getMqfmtCicsReference() {
		return mqfmtCics.getReference();
	}

	/**
	 * Getter for mqfmtCics attribute.
	 * @return mqfmtCics attribute
	 */
	public String getMqfmtCics() {
		return mqfmtCics.getValue();
	}

	/**
	 * Setter for mqfmtCics attribute.
	 * @param mqfmtCics the new value of mqfmtCics
	 */
	public void setMqfmtCics(String mqfmtCics) {
		this.mqfmtCics.setValue(mqfmtCics);
	}
	/**
	 * Gets the reference for attribute mqfmtCommand1.
	 * @return the mqfmtCommand1 attribute reference
	 */
	public ElementaryRangeReference getMqfmtCommand1Reference() {
		return mqfmtCommand1.getReference();
	}

	/**
	 * Getter for mqfmtCommand1 attribute.
	 * @return mqfmtCommand1 attribute
	 */
	public String getMqfmtCommand1() {
		return mqfmtCommand1.getValue();
	}

	/**
	 * Setter for mqfmtCommand1 attribute.
	 * @param mqfmtCommand1 the new value of mqfmtCommand1
	 */
	public void setMqfmtCommand1(String mqfmtCommand1) {
		this.mqfmtCommand1.setValue(mqfmtCommand1);
	}
	/**
	 * Gets the reference for attribute mqfmtCommand2.
	 * @return the mqfmtCommand2 attribute reference
	 */
	public ElementaryRangeReference getMqfmtCommand2Reference() {
		return mqfmtCommand2.getReference();
	}

	/**
	 * Getter for mqfmtCommand2 attribute.
	 * @return mqfmtCommand2 attribute
	 */
	public String getMqfmtCommand2() {
		return mqfmtCommand2.getValue();
	}

	/**
	 * Setter for mqfmtCommand2 attribute.
	 * @param mqfmtCommand2 the new value of mqfmtCommand2
	 */
	public void setMqfmtCommand2(String mqfmtCommand2) {
		this.mqfmtCommand2.setValue(mqfmtCommand2);
	}
	/**
	 * Gets the reference for attribute mqfmtDeadLetterHeader.
	 * @return the mqfmtDeadLetterHeader attribute reference
	 */
	public ElementaryRangeReference getMqfmtDeadLetterHeaderReference() {
		return mqfmtDeadLetterHeader.getReference();
	}

	/**
	 * Getter for mqfmtDeadLetterHeader attribute.
	 * @return mqfmtDeadLetterHeader attribute
	 */
	public String getMqfmtDeadLetterHeader() {
		return mqfmtDeadLetterHeader.getValue();
	}

	/**
	 * Setter for mqfmtDeadLetterHeader attribute.
	 * @param mqfmtDeadLetterHeader the new value of mqfmtDeadLetterHeader
	 */
	public void setMqfmtDeadLetterHeader(String mqfmtDeadLetterHeader) {
		this.mqfmtDeadLetterHeader.setValue(mqfmtDeadLetterHeader);
	}
	/**
	 * Gets the reference for attribute mqfmtDistHeader.
	 * @return the mqfmtDistHeader attribute reference
	 */
	public ElementaryRangeReference getMqfmtDistHeaderReference() {
		return mqfmtDistHeader.getReference();
	}

	/**
	 * Getter for mqfmtDistHeader attribute.
	 * @return mqfmtDistHeader attribute
	 */
	public String getMqfmtDistHeader() {
		return mqfmtDistHeader.getValue();
	}

	/**
	 * Setter for mqfmtDistHeader attribute.
	 * @param mqfmtDistHeader the new value of mqfmtDistHeader
	 */
	public void setMqfmtDistHeader(String mqfmtDistHeader) {
		this.mqfmtDistHeader.setValue(mqfmtDistHeader);
	}
	/**
	 * Gets the reference for attribute mqfmtEmbeddedPcf.
	 * @return the mqfmtEmbeddedPcf attribute reference
	 */
	public ElementaryRangeReference getMqfmtEmbeddedPcfReference() {
		return mqfmtEmbeddedPcf.getReference();
	}

	/**
	 * Getter for mqfmtEmbeddedPcf attribute.
	 * @return mqfmtEmbeddedPcf attribute
	 */
	public String getMqfmtEmbeddedPcf() {
		return mqfmtEmbeddedPcf.getValue();
	}

	/**
	 * Setter for mqfmtEmbeddedPcf attribute.
	 * @param mqfmtEmbeddedPcf the new value of mqfmtEmbeddedPcf
	 */
	public void setMqfmtEmbeddedPcf(String mqfmtEmbeddedPcf) {
		this.mqfmtEmbeddedPcf.setValue(mqfmtEmbeddedPcf);
	}
	/**
	 * Gets the reference for attribute mqfmtEvent.
	 * @return the mqfmtEvent attribute reference
	 */
	public ElementaryRangeReference getMqfmtEventReference() {
		return mqfmtEvent.getReference();
	}

	/**
	 * Getter for mqfmtEvent attribute.
	 * @return mqfmtEvent attribute
	 */
	public String getMqfmtEvent() {
		return mqfmtEvent.getValue();
	}

	/**
	 * Setter for mqfmtEvent attribute.
	 * @param mqfmtEvent the new value of mqfmtEvent
	 */
	public void setMqfmtEvent(String mqfmtEvent) {
		this.mqfmtEvent.setValue(mqfmtEvent);
	}
	/**
	 * Gets the reference for attribute mqfmtIms.
	 * @return the mqfmtIms attribute reference
	 */
	public ElementaryRangeReference getMqfmtImsReference() {
		return mqfmtIms.getReference();
	}

	/**
	 * Getter for mqfmtIms attribute.
	 * @return mqfmtIms attribute
	 */
	public String getMqfmtIms() {
		return mqfmtIms.getValue();
	}

	/**
	 * Setter for mqfmtIms attribute.
	 * @param mqfmtIms the new value of mqfmtIms
	 */
	public void setMqfmtIms(String mqfmtIms) {
		this.mqfmtIms.setValue(mqfmtIms);
	}
	/**
	 * Gets the reference for attribute mqfmtImsVarString.
	 * @return the mqfmtImsVarString attribute reference
	 */
	public ElementaryRangeReference getMqfmtImsVarStringReference() {
		return mqfmtImsVarString.getReference();
	}

	/**
	 * Getter for mqfmtImsVarString attribute.
	 * @return mqfmtImsVarString attribute
	 */
	public String getMqfmtImsVarString() {
		return mqfmtImsVarString.getValue();
	}

	/**
	 * Setter for mqfmtImsVarString attribute.
	 * @param mqfmtImsVarString the new value of mqfmtImsVarString
	 */
	public void setMqfmtImsVarString(String mqfmtImsVarString) {
		this.mqfmtImsVarString.setValue(mqfmtImsVarString);
	}
	/**
	 * Gets the reference for attribute mqfmtMdExtension.
	 * @return the mqfmtMdExtension attribute reference
	 */
	public ElementaryRangeReference getMqfmtMdExtensionReference() {
		return mqfmtMdExtension.getReference();
	}

	/**
	 * Getter for mqfmtMdExtension attribute.
	 * @return mqfmtMdExtension attribute
	 */
	public String getMqfmtMdExtension() {
		return mqfmtMdExtension.getValue();
	}

	/**
	 * Setter for mqfmtMdExtension attribute.
	 * @param mqfmtMdExtension the new value of mqfmtMdExtension
	 */
	public void setMqfmtMdExtension(String mqfmtMdExtension) {
		this.mqfmtMdExtension.setValue(mqfmtMdExtension);
	}
	/**
	 * Gets the reference for attribute mqfmtPcf.
	 * @return the mqfmtPcf attribute reference
	 */
	public ElementaryRangeReference getMqfmtPcfReference() {
		return mqfmtPcf.getReference();
	}

	/**
	 * Getter for mqfmtPcf attribute.
	 * @return mqfmtPcf attribute
	 */
	public String getMqfmtPcf() {
		return mqfmtPcf.getValue();
	}

	/**
	 * Setter for mqfmtPcf attribute.
	 * @param mqfmtPcf the new value of mqfmtPcf
	 */
	public void setMqfmtPcf(String mqfmtPcf) {
		this.mqfmtPcf.setValue(mqfmtPcf);
	}
	/**
	 * Gets the reference for attribute mqfmtRefMsgHeader.
	 * @return the mqfmtRefMsgHeader attribute reference
	 */
	public ElementaryRangeReference getMqfmtRefMsgHeaderReference() {
		return mqfmtRefMsgHeader.getReference();
	}

	/**
	 * Getter for mqfmtRefMsgHeader attribute.
	 * @return mqfmtRefMsgHeader attribute
	 */
	public String getMqfmtRefMsgHeader() {
		return mqfmtRefMsgHeader.getValue();
	}

	/**
	 * Setter for mqfmtRefMsgHeader attribute.
	 * @param mqfmtRefMsgHeader the new value of mqfmtRefMsgHeader
	 */
	public void setMqfmtRefMsgHeader(String mqfmtRefMsgHeader) {
		this.mqfmtRefMsgHeader.setValue(mqfmtRefMsgHeader);
	}
	/**
	 * Gets the reference for attribute mqfmtRfHeader.
	 * @return the mqfmtRfHeader attribute reference
	 */
	public ElementaryRangeReference getMqfmtRfHeaderReference() {
		return mqfmtRfHeader.getReference();
	}

	/**
	 * Getter for mqfmtRfHeader attribute.
	 * @return mqfmtRfHeader attribute
	 */
	public String getMqfmtRfHeader() {
		return mqfmtRfHeader.getValue();
	}

	/**
	 * Setter for mqfmtRfHeader attribute.
	 * @param mqfmtRfHeader the new value of mqfmtRfHeader
	 */
	public void setMqfmtRfHeader(String mqfmtRfHeader) {
		this.mqfmtRfHeader.setValue(mqfmtRfHeader);
	}
	/**
	 * Gets the reference for attribute mqfmtRfHeader1.
	 * @return the mqfmtRfHeader1 attribute reference
	 */
	public ElementaryRangeReference getMqfmtRfHeader1Reference() {
		return mqfmtRfHeader1.getReference();
	}

	/**
	 * Getter for mqfmtRfHeader1 attribute.
	 * @return mqfmtRfHeader1 attribute
	 */
	public String getMqfmtRfHeader1() {
		return mqfmtRfHeader1.getValue();
	}

	/**
	 * Setter for mqfmtRfHeader1 attribute.
	 * @param mqfmtRfHeader1 the new value of mqfmtRfHeader1
	 */
	public void setMqfmtRfHeader1(String mqfmtRfHeader1) {
		this.mqfmtRfHeader1.setValue(mqfmtRfHeader1);
	}
	/**
	 * Gets the reference for attribute mqfmtRfHeader2.
	 * @return the mqfmtRfHeader2 attribute reference
	 */
	public ElementaryRangeReference getMqfmtRfHeader2Reference() {
		return mqfmtRfHeader2.getReference();
	}

	/**
	 * Getter for mqfmtRfHeader2 attribute.
	 * @return mqfmtRfHeader2 attribute
	 */
	public String getMqfmtRfHeader2() {
		return mqfmtRfHeader2.getValue();
	}

	/**
	 * Setter for mqfmtRfHeader2 attribute.
	 * @param mqfmtRfHeader2 the new value of mqfmtRfHeader2
	 */
	public void setMqfmtRfHeader2(String mqfmtRfHeader2) {
		this.mqfmtRfHeader2.setValue(mqfmtRfHeader2);
	}
	/**
	 * Gets the reference for attribute mqfmtString.
	 * @return the mqfmtString attribute reference
	 */
	public ElementaryRangeReference getMqfmtStringReference() {
		return mqfmtString.getReference();
	}

	/**
	 * Getter for mqfmtString attribute.
	 * @return mqfmtString attribute
	 */
	public String getMqfmtString() {
		return mqfmtString.getValue();
	}

	/**
	 * Setter for mqfmtString attribute.
	 * @param mqfmtString the new value of mqfmtString
	 */
	public void setMqfmtString(String mqfmtString) {
		this.mqfmtString.setValue(mqfmtString);
	}
	/**
	 * Gets the reference for attribute mqfmtTrigger.
	 * @return the mqfmtTrigger attribute reference
	 */
	public ElementaryRangeReference getMqfmtTriggerReference() {
		return mqfmtTrigger.getReference();
	}

	/**
	 * Getter for mqfmtTrigger attribute.
	 * @return mqfmtTrigger attribute
	 */
	public String getMqfmtTrigger() {
		return mqfmtTrigger.getValue();
	}

	/**
	 * Setter for mqfmtTrigger attribute.
	 * @param mqfmtTrigger the new value of mqfmtTrigger
	 */
	public void setMqfmtTrigger(String mqfmtTrigger) {
		this.mqfmtTrigger.setValue(mqfmtTrigger);
	}
	/**
	 * Gets the reference for attribute mqfmtWorkInfoHeader.
	 * @return the mqfmtWorkInfoHeader attribute reference
	 */
	public ElementaryRangeReference getMqfmtWorkInfoHeaderReference() {
		return mqfmtWorkInfoHeader.getReference();
	}

	/**
	 * Getter for mqfmtWorkInfoHeader attribute.
	 * @return mqfmtWorkInfoHeader attribute
	 */
	public String getMqfmtWorkInfoHeader() {
		return mqfmtWorkInfoHeader.getValue();
	}

	/**
	 * Setter for mqfmtWorkInfoHeader attribute.
	 * @param mqfmtWorkInfoHeader the new value of mqfmtWorkInfoHeader
	 */
	public void setMqfmtWorkInfoHeader(String mqfmtWorkInfoHeader) {
		this.mqfmtWorkInfoHeader.setValue(mqfmtWorkInfoHeader);
	}
	/**
	 * Gets the reference for attribute mqfmtXmitQHeader.
	 * @return the mqfmtXmitQHeader attribute reference
	 */
	public ElementaryRangeReference getMqfmtXmitQHeaderReference() {
		return mqfmtXmitQHeader.getReference();
	}

	/**
	 * Getter for mqfmtXmitQHeader attribute.
	 * @return mqfmtXmitQHeader attribute
	 */
	public String getMqfmtXmitQHeader() {
		return mqfmtXmitQHeader.getValue();
	}

	/**
	 * Setter for mqfmtXmitQHeader attribute.
	 * @param mqfmtXmitQHeader the new value of mqfmtXmitQHeader
	 */
	public void setMqfmtXmitQHeader(String mqfmtXmitQHeader) {
		this.mqfmtXmitQHeader.setValue(mqfmtXmitQHeader);
	}
	/**
	 * Gets the reference for attribute mqpriPriorityAsQDef.
	 * @return the mqpriPriorityAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqpriPriorityAsQDefReference() {
		return mqpriPriorityAsQDef.getReference();
	}

	/**
	 * Getter for mqpriPriorityAsQDef attribute.
	 * @return mqpriPriorityAsQDef attribute
	 */
	public int getMqpriPriorityAsQDef() {
		return mqpriPriorityAsQDef.getValue();
	}

	/**
	 * Setter for mqpriPriorityAsQDef attribute.
	 * @param mqpriPriorityAsQDef the new value of mqpriPriorityAsQDef
	 */
	public void setMqpriPriorityAsQDef(int mqpriPriorityAsQDef) {
		this.mqpriPriorityAsQDef.setValue(mqpriPriorityAsQDef);
	}
	/**
	 * Gets the reference for attribute mqpriPriorityAsParent.
	 * @return the mqpriPriorityAsParent attribute reference
	 */
	public ElementaryRangeReference getMqpriPriorityAsParentReference() {
		return mqpriPriorityAsParent.getReference();
	}

	/**
	 * Getter for mqpriPriorityAsParent attribute.
	 * @return mqpriPriorityAsParent attribute
	 */
	public int getMqpriPriorityAsParent() {
		return mqpriPriorityAsParent.getValue();
	}

	/**
	 * Setter for mqpriPriorityAsParent attribute.
	 * @param mqpriPriorityAsParent the new value of mqpriPriorityAsParent
	 */
	public void setMqpriPriorityAsParent(int mqpriPriorityAsParent) {
		this.mqpriPriorityAsParent.setValue(mqpriPriorityAsParent);
	}
	/**
	 * Gets the reference for attribute mqpriPriorityAsPublished.
	 * @return the mqpriPriorityAsPublished attribute reference
	 */
	public ElementaryRangeReference getMqpriPriorityAsPublishedReference() {
		return mqpriPriorityAsPublished.getReference();
	}

	/**
	 * Getter for mqpriPriorityAsPublished attribute.
	 * @return mqpriPriorityAsPublished attribute
	 */
	public int getMqpriPriorityAsPublished() {
		return mqpriPriorityAsPublished.getValue();
	}

	/**
	 * Setter for mqpriPriorityAsPublished attribute.
	 * @param mqpriPriorityAsPublished the new value of mqpriPriorityAsPublished
	 */
	public void setMqpriPriorityAsPublished(int mqpriPriorityAsPublished) {
		this.mqpriPriorityAsPublished.setValue(mqpriPriorityAsPublished);
	}
	/**
	 * Gets the reference for attribute mqpriPriorityAsTopicDef.
	 * @return the mqpriPriorityAsTopicDef attribute reference
	 */
	public ElementaryRangeReference getMqpriPriorityAsTopicDefReference() {
		return mqpriPriorityAsTopicDef.getReference();
	}

	/**
	 * Getter for mqpriPriorityAsTopicDef attribute.
	 * @return mqpriPriorityAsTopicDef attribute
	 */
	public int getMqpriPriorityAsTopicDef() {
		return mqpriPriorityAsTopicDef.getValue();
	}

	/**
	 * Setter for mqpriPriorityAsTopicDef attribute.
	 * @param mqpriPriorityAsTopicDef the new value of mqpriPriorityAsTopicDef
	 */
	public void setMqpriPriorityAsTopicDef(int mqpriPriorityAsTopicDef) {
		this.mqpriPriorityAsTopicDef.setValue(mqpriPriorityAsTopicDef);
	}
	/**
	 * Gets the reference for attribute mqperPersistenceAsParent.
	 * @return the mqperPersistenceAsParent attribute reference
	 */
	public ElementaryRangeReference getMqperPersistenceAsParentReference() {
		return mqperPersistenceAsParent.getReference();
	}

	/**
	 * Getter for mqperPersistenceAsParent attribute.
	 * @return mqperPersistenceAsParent attribute
	 */
	public int getMqperPersistenceAsParent() {
		return mqperPersistenceAsParent.getValue();
	}

	/**
	 * Setter for mqperPersistenceAsParent attribute.
	 * @param mqperPersistenceAsParent the new value of mqperPersistenceAsParent
	 */
	public void setMqperPersistenceAsParent(int mqperPersistenceAsParent) {
		this.mqperPersistenceAsParent.setValue(mqperPersistenceAsParent);
	}
	/**
	 * Gets the reference for attribute mqperNotPersistent.
	 * @return the mqperNotPersistent attribute reference
	 */
	public ElementaryRangeReference getMqperNotPersistentReference() {
		return mqperNotPersistent.getReference();
	}

	/**
	 * Getter for mqperNotPersistent attribute.
	 * @return mqperNotPersistent attribute
	 */
	public int getMqperNotPersistent() {
		return mqperNotPersistent.getValue();
	}

	/**
	 * Setter for mqperNotPersistent attribute.
	 * @param mqperNotPersistent the new value of mqperNotPersistent
	 */
	public void setMqperNotPersistent(int mqperNotPersistent) {
		this.mqperNotPersistent.setValue(mqperNotPersistent);
	}
	/**
	 * Gets the reference for attribute mqperPersistent.
	 * @return the mqperPersistent attribute reference
	 */
	public ElementaryRangeReference getMqperPersistentReference() {
		return mqperPersistent.getReference();
	}

	/**
	 * Getter for mqperPersistent attribute.
	 * @return mqperPersistent attribute
	 */
	public int getMqperPersistent() {
		return mqperPersistent.getValue();
	}

	/**
	 * Setter for mqperPersistent attribute.
	 * @param mqperPersistent the new value of mqperPersistent
	 */
	public void setMqperPersistent(int mqperPersistent) {
		this.mqperPersistent.setValue(mqperPersistent);
	}
	/**
	 * Gets the reference for attribute mqperPersistenceAsQDef.
	 * @return the mqperPersistenceAsQDef attribute reference
	 */
	public ElementaryRangeReference getMqperPersistenceAsQDefReference() {
		return mqperPersistenceAsQDef.getReference();
	}

	/**
	 * Getter for mqperPersistenceAsQDef attribute.
	 * @return mqperPersistenceAsQDef attribute
	 */
	public int getMqperPersistenceAsQDef() {
		return mqperPersistenceAsQDef.getValue();
	}

	/**
	 * Setter for mqperPersistenceAsQDef attribute.
	 * @param mqperPersistenceAsQDef the new value of mqperPersistenceAsQDef
	 */
	public void setMqperPersistenceAsQDef(int mqperPersistenceAsQDef) {
		this.mqperPersistenceAsQDef.setValue(mqperPersistenceAsQDef);
	}
	/**
	 * Gets the reference for attribute mqperPersistenceAsTopicDef.
	 * @return the mqperPersistenceAsTopicDef attribute reference
	 */
	public ElementaryRangeReference getMqperPersistenceAsTopicDefReference() {
		return mqperPersistenceAsTopicDef.getReference();
	}

	/**
	 * Getter for mqperPersistenceAsTopicDef attribute.
	 * @return mqperPersistenceAsTopicDef attribute
	 */
	public int getMqperPersistenceAsTopicDef() {
		return mqperPersistenceAsTopicDef.getValue();
	}

	/**
	 * Setter for mqperPersistenceAsTopicDef attribute.
	 * @param mqperPersistenceAsTopicDef the new value of mqperPersistenceAsTopicDef
	 */
	public void setMqperPersistenceAsTopicDef(int mqperPersistenceAsTopicDef) {
		this.mqperPersistenceAsTopicDef.setValue(mqperPersistenceAsTopicDef);
	}
	/**
	 * Gets the reference for attribute mqprtResponseAsParent.
	 * @return the mqprtResponseAsParent attribute reference
	 */
	public ElementaryRangeReference getMqprtResponseAsParentReference() {
		return mqprtResponseAsParent.getReference();
	}

	/**
	 * Getter for mqprtResponseAsParent attribute.
	 * @return mqprtResponseAsParent attribute
	 */
	public int getMqprtResponseAsParent() {
		return mqprtResponseAsParent.getValue();
	}

	/**
	 * Setter for mqprtResponseAsParent attribute.
	 * @param mqprtResponseAsParent the new value of mqprtResponseAsParent
	 */
	public void setMqprtResponseAsParent(int mqprtResponseAsParent) {
		this.mqprtResponseAsParent.setValue(mqprtResponseAsParent);
	}
	/**
	 * Gets the reference for attribute mqprtSyncResponse.
	 * @return the mqprtSyncResponse attribute reference
	 */
	public ElementaryRangeReference getMqprtSyncResponseReference() {
		return mqprtSyncResponse.getReference();
	}

	/**
	 * Getter for mqprtSyncResponse attribute.
	 * @return mqprtSyncResponse attribute
	 */
	public int getMqprtSyncResponse() {
		return mqprtSyncResponse.getValue();
	}

	/**
	 * Setter for mqprtSyncResponse attribute.
	 * @param mqprtSyncResponse the new value of mqprtSyncResponse
	 */
	public void setMqprtSyncResponse(int mqprtSyncResponse) {
		this.mqprtSyncResponse.setValue(mqprtSyncResponse);
	}
	/**
	 * Gets the reference for attribute mqprtAsyncResponse.
	 * @return the mqprtAsyncResponse attribute reference
	 */
	public ElementaryRangeReference getMqprtAsyncResponseReference() {
		return mqprtAsyncResponse.getReference();
	}

	/**
	 * Getter for mqprtAsyncResponse attribute.
	 * @return mqprtAsyncResponse attribute
	 */
	public int getMqprtAsyncResponse() {
		return mqprtAsyncResponse.getValue();
	}

	/**
	 * Setter for mqprtAsyncResponse attribute.
	 * @param mqprtAsyncResponse the new value of mqprtAsyncResponse
	 */
	public void setMqprtAsyncResponse(int mqprtAsyncResponse) {
		this.mqprtAsyncResponse.setValue(mqprtAsyncResponse);
	}
	/**
	 * Gets the reference for attribute mqmiNone.
	 * @return the mqmiNone attribute reference
	 */
	public ElementaryRangeReference getMqmiNoneReference() {
		return mqmiNone.getReference();
	}

	/**
	 * Getter for mqmiNone attribute.
	 * @return mqmiNone attribute
	 */
	public String getMqmiNone() {
		return mqmiNone.getValue();
	}

	/**
	 * Setter for mqmiNone attribute.
	 * @param mqmiNone the new value of mqmiNone
	 */
	public void setMqmiNone(String mqmiNone) {
		this.mqmiNone.setValue(mqmiNone);
	}
	/**
	 * Gets the reference for attribute mqciNone.
	 * @return the mqciNone attribute reference
	 */
	public ElementaryRangeReference getMqciNoneReference() {
		return mqciNone.getReference();
	}

	/**
	 * Getter for mqciNone attribute.
	 * @return mqciNone attribute
	 */
	public String getMqciNone() {
		return mqciNone.getValue();
	}

	/**
	 * Setter for mqciNone attribute.
	 * @param mqciNone the new value of mqciNone
	 */
	public void setMqciNone(String mqciNone) {
		this.mqciNone.setValue(mqciNone);
	}
	/**
	 * Gets the reference for attribute mqciNewSession.
	 * @return the mqciNewSession attribute reference
	 */
	public ElementaryRangeReference getMqciNewSessionReference() {
		return mqciNewSession.getReference();
	}

	/**
	 * Getter for mqciNewSession attribute.
	 * @return mqciNewSession attribute
	 */
	public String getMqciNewSession() {
		return mqciNewSession.getValue();
	}

	/**
	 * Setter for mqciNewSession attribute.
	 * @param mqciNewSession the new value of mqciNewSession
	 */
	public void setMqciNewSession(String mqciNewSession) {
		this.mqciNewSession.setValue(mqciNewSession);
	}
	/**
	 * Gets the reference for attribute mqactNone.
	 * @return the mqactNone attribute reference
	 */
	public ElementaryRangeReference getMqactNoneReference() {
		return mqactNone.getReference();
	}

	/**
	 * Getter for mqactNone attribute.
	 * @return mqactNone attribute
	 */
	public String getMqactNone() {
		return mqactNone.getValue();
	}

	/**
	 * Setter for mqactNone attribute.
	 * @param mqactNone the new value of mqactNone
	 */
	public void setMqactNone(String mqactNone) {
		this.mqactNone.setValue(mqactNone);
	}
	/**
	 * Gets the reference for attribute mqacttUnknown.
	 * @return the mqacttUnknown attribute reference
	 */
	public ElementaryRangeReference getMqacttUnknownReference() {
		return mqacttUnknown.getReference();
	}

	/**
	 * Getter for mqacttUnknown attribute.
	 * @return mqacttUnknown attribute
	 */
	public String getMqacttUnknown() {
		return mqacttUnknown.getValue();
	}

	/**
	 * Setter for mqacttUnknown attribute.
	 * @param mqacttUnknown the new value of mqacttUnknown
	 */
	public void setMqacttUnknown(String mqacttUnknown) {
		this.mqacttUnknown.setValue(mqacttUnknown);
	}
	/**
	 * Gets the reference for attribute mqacttCicsLuowId.
	 * @return the mqacttCicsLuowId attribute reference
	 */
	public ElementaryRangeReference getMqacttCicsLuowIdReference() {
		return mqacttCicsLuowId.getReference();
	}

	/**
	 * Getter for mqacttCicsLuowId attribute.
	 * @return mqacttCicsLuowId attribute
	 */
	public String getMqacttCicsLuowId() {
		return mqacttCicsLuowId.getValue();
	}

	/**
	 * Setter for mqacttCicsLuowId attribute.
	 * @param mqacttCicsLuowId the new value of mqacttCicsLuowId
	 */
	public void setMqacttCicsLuowId(String mqacttCicsLuowId) {
		this.mqacttCicsLuowId.setValue(mqacttCicsLuowId);
	}
	/**
	 * Gets the reference for attribute mqacttOs2Default.
	 * @return the mqacttOs2Default attribute reference
	 */
	public ElementaryRangeReference getMqacttOs2DefaultReference() {
		return mqacttOs2Default.getReference();
	}

	/**
	 * Getter for mqacttOs2Default attribute.
	 * @return mqacttOs2Default attribute
	 */
	public String getMqacttOs2Default() {
		return mqacttOs2Default.getValue();
	}

	/**
	 * Setter for mqacttOs2Default attribute.
	 * @param mqacttOs2Default the new value of mqacttOs2Default
	 */
	public void setMqacttOs2Default(String mqacttOs2Default) {
		this.mqacttOs2Default.setValue(mqacttOs2Default);
	}
	/**
	 * Gets the reference for attribute mqacttDosDefault.
	 * @return the mqacttDosDefault attribute reference
	 */
	public ElementaryRangeReference getMqacttDosDefaultReference() {
		return mqacttDosDefault.getReference();
	}

	/**
	 * Getter for mqacttDosDefault attribute.
	 * @return mqacttDosDefault attribute
	 */
	public String getMqacttDosDefault() {
		return mqacttDosDefault.getValue();
	}

	/**
	 * Setter for mqacttDosDefault attribute.
	 * @param mqacttDosDefault the new value of mqacttDosDefault
	 */
	public void setMqacttDosDefault(String mqacttDosDefault) {
		this.mqacttDosDefault.setValue(mqacttDosDefault);
	}
	/**
	 * Gets the reference for attribute mqacttUnixNumericId.
	 * @return the mqacttUnixNumericId attribute reference
	 */
	public ElementaryRangeReference getMqacttUnixNumericIdReference() {
		return mqacttUnixNumericId.getReference();
	}

	/**
	 * Getter for mqacttUnixNumericId attribute.
	 * @return mqacttUnixNumericId attribute
	 */
	public String getMqacttUnixNumericId() {
		return mqacttUnixNumericId.getValue();
	}

	/**
	 * Setter for mqacttUnixNumericId attribute.
	 * @param mqacttUnixNumericId the new value of mqacttUnixNumericId
	 */
	public void setMqacttUnixNumericId(String mqacttUnixNumericId) {
		this.mqacttUnixNumericId.setValue(mqacttUnixNumericId);
	}
	/**
	 * Gets the reference for attribute mqacttOs400AccountToken.
	 * @return the mqacttOs400AccountToken attribute reference
	 */
	public ElementaryRangeReference getMqacttOs400AccountTokenReference() {
		return mqacttOs400AccountToken.getReference();
	}

	/**
	 * Getter for mqacttOs400AccountToken attribute.
	 * @return mqacttOs400AccountToken attribute
	 */
	public String getMqacttOs400AccountToken() {
		return mqacttOs400AccountToken.getValue();
	}

	/**
	 * Setter for mqacttOs400AccountToken attribute.
	 * @param mqacttOs400AccountToken the new value of mqacttOs400AccountToken
	 */
	public void setMqacttOs400AccountToken(String mqacttOs400AccountToken) {
		this.mqacttOs400AccountToken.setValue(mqacttOs400AccountToken);
	}
	/**
	 * Gets the reference for attribute mqacttWindowsDefault.
	 * @return the mqacttWindowsDefault attribute reference
	 */
	public ElementaryRangeReference getMqacttWindowsDefaultReference() {
		return mqacttWindowsDefault.getReference();
	}

	/**
	 * Getter for mqacttWindowsDefault attribute.
	 * @return mqacttWindowsDefault attribute
	 */
	public String getMqacttWindowsDefault() {
		return mqacttWindowsDefault.getValue();
	}

	/**
	 * Setter for mqacttWindowsDefault attribute.
	 * @param mqacttWindowsDefault the new value of mqacttWindowsDefault
	 */
	public void setMqacttWindowsDefault(String mqacttWindowsDefault) {
		this.mqacttWindowsDefault.setValue(mqacttWindowsDefault);
	}
	/**
	 * Gets the reference for attribute mqacttNtSecurityId.
	 * @return the mqacttNtSecurityId attribute reference
	 */
	public ElementaryRangeReference getMqacttNtSecurityIdReference() {
		return mqacttNtSecurityId.getReference();
	}

	/**
	 * Getter for mqacttNtSecurityId attribute.
	 * @return mqacttNtSecurityId attribute
	 */
	public String getMqacttNtSecurityId() {
		return mqacttNtSecurityId.getValue();
	}

	/**
	 * Setter for mqacttNtSecurityId attribute.
	 * @param mqacttNtSecurityId the new value of mqacttNtSecurityId
	 */
	public void setMqacttNtSecurityId(String mqacttNtSecurityId) {
		this.mqacttNtSecurityId.setValue(mqacttNtSecurityId);
	}
	/**
	 * Gets the reference for attribute mqacttAzureadSecurityId.
	 * @return the mqacttAzureadSecurityId attribute reference
	 */
	public ElementaryRangeReference getMqacttAzureadSecurityIdReference() {
		return mqacttAzureadSecurityId.getReference();
	}

	/**
	 * Getter for mqacttAzureadSecurityId attribute.
	 * @return mqacttAzureadSecurityId attribute
	 */
	public String getMqacttAzureadSecurityId() {
		return mqacttAzureadSecurityId.getValue();
	}

	/**
	 * Setter for mqacttAzureadSecurityId attribute.
	 * @param mqacttAzureadSecurityId the new value of mqacttAzureadSecurityId
	 */
	public void setMqacttAzureadSecurityId(String mqacttAzureadSecurityId) {
		this.mqacttAzureadSecurityId.setValue(mqacttAzureadSecurityId);
	}
	/**
	 * Gets the reference for attribute mqacttMsAccAuthSecurityId.
	 * @return the mqacttMsAccAuthSecurityId attribute reference
	 */
	public ElementaryRangeReference getMqacttMsAccAuthSecurityIdReference() {
		return mqacttMsAccAuthSecurityId.getReference();
	}

	/**
	 * Getter for mqacttMsAccAuthSecurityId attribute.
	 * @return mqacttMsAccAuthSecurityId attribute
	 */
	public String getMqacttMsAccAuthSecurityId() {
		return mqacttMsAccAuthSecurityId.getValue();
	}

	/**
	 * Setter for mqacttMsAccAuthSecurityId attribute.
	 * @param mqacttMsAccAuthSecurityId the new value of mqacttMsAccAuthSecurityId
	 */
	public void setMqacttMsAccAuthSecurityId(String mqacttMsAccAuthSecurityId) {
		this.mqacttMsAccAuthSecurityId.setValue(mqacttMsAccAuthSecurityId);
	}
	/**
	 * Gets the reference for attribute mqacttUser.
	 * @return the mqacttUser attribute reference
	 */
	public ElementaryRangeReference getMqacttUserReference() {
		return mqacttUser.getReference();
	}

	/**
	 * Getter for mqacttUser attribute.
	 * @return mqacttUser attribute
	 */
	public String getMqacttUser() {
		return mqacttUser.getValue();
	}

	/**
	 * Setter for mqacttUser attribute.
	 * @param mqacttUser the new value of mqacttUser
	 */
	public void setMqacttUser(String mqacttUser) {
		this.mqacttUser.setValue(mqacttUser);
	}
	/**
	 * Gets the reference for attribute mqatUnknown.
	 * @return the mqatUnknown attribute reference
	 */
	public ElementaryRangeReference getMqatUnknownReference() {
		return mqatUnknown.getReference();
	}

	/**
	 * Getter for mqatUnknown attribute.
	 * @return mqatUnknown attribute
	 */
	public int getMqatUnknown() {
		return mqatUnknown.getValue();
	}

	/**
	 * Setter for mqatUnknown attribute.
	 * @param mqatUnknown the new value of mqatUnknown
	 */
	public void setMqatUnknown(int mqatUnknown) {
		this.mqatUnknown.setValue(mqatUnknown);
	}
	/**
	 * Gets the reference for attribute mqatNoContext.
	 * @return the mqatNoContext attribute reference
	 */
	public ElementaryRangeReference getMqatNoContextReference() {
		return mqatNoContext.getReference();
	}

	/**
	 * Getter for mqatNoContext attribute.
	 * @return mqatNoContext attribute
	 */
	public int getMqatNoContext() {
		return mqatNoContext.getValue();
	}

	/**
	 * Setter for mqatNoContext attribute.
	 * @param mqatNoContext the new value of mqatNoContext
	 */
	public void setMqatNoContext(int mqatNoContext) {
		this.mqatNoContext.setValue(mqatNoContext);
	}
	/**
	 * Gets the reference for attribute mqatCics.
	 * @return the mqatCics attribute reference
	 */
	public ElementaryRangeReference getMqatCicsReference() {
		return mqatCics.getReference();
	}

	/**
	 * Getter for mqatCics attribute.
	 * @return mqatCics attribute
	 */
	public int getMqatCics() {
		return mqatCics.getValue();
	}

	/**
	 * Setter for mqatCics attribute.
	 * @param mqatCics the new value of mqatCics
	 */
	public void setMqatCics(int mqatCics) {
		this.mqatCics.setValue(mqatCics);
	}
	/**
	 * Gets the reference for attribute mqatMvs.
	 * @return the mqatMvs attribute reference
	 */
	public ElementaryRangeReference getMqatMvsReference() {
		return mqatMvs.getReference();
	}

	/**
	 * Getter for mqatMvs attribute.
	 * @return mqatMvs attribute
	 */
	public int getMqatMvs() {
		return mqatMvs.getValue();
	}

	/**
	 * Setter for mqatMvs attribute.
	 * @param mqatMvs the new value of mqatMvs
	 */
	public void setMqatMvs(int mqatMvs) {
		this.mqatMvs.setValue(mqatMvs);
	}
	/**
	 * Gets the reference for attribute mqatOs390.
	 * @return the mqatOs390 attribute reference
	 */
	public ElementaryRangeReference getMqatOs390Reference() {
		return mqatOs390.getReference();
	}

	/**
	 * Getter for mqatOs390 attribute.
	 * @return mqatOs390 attribute
	 */
	public int getMqatOs390() {
		return mqatOs390.getValue();
	}

	/**
	 * Setter for mqatOs390 attribute.
	 * @param mqatOs390 the new value of mqatOs390
	 */
	public void setMqatOs390(int mqatOs390) {
		this.mqatOs390.setValue(mqatOs390);
	}
	/**
	 * Gets the reference for attribute mqatZos.
	 * @return the mqatZos attribute reference
	 */
	public ElementaryRangeReference getMqatZosReference() {
		return mqatZos.getReference();
	}

	/**
	 * Getter for mqatZos attribute.
	 * @return mqatZos attribute
	 */
	public int getMqatZos() {
		return mqatZos.getValue();
	}

	/**
	 * Setter for mqatZos attribute.
	 * @param mqatZos the new value of mqatZos
	 */
	public void setMqatZos(int mqatZos) {
		this.mqatZos.setValue(mqatZos);
	}
	/**
	 * Gets the reference for attribute mqatIms.
	 * @return the mqatIms attribute reference
	 */
	public ElementaryRangeReference getMqatImsReference() {
		return mqatIms.getReference();
	}

	/**
	 * Getter for mqatIms attribute.
	 * @return mqatIms attribute
	 */
	public int getMqatIms() {
		return mqatIms.getValue();
	}

	/**
	 * Setter for mqatIms attribute.
	 * @param mqatIms the new value of mqatIms
	 */
	public void setMqatIms(int mqatIms) {
		this.mqatIms.setValue(mqatIms);
	}
	/**
	 * Gets the reference for attribute mqatOs2.
	 * @return the mqatOs2 attribute reference
	 */
	public ElementaryRangeReference getMqatOs2Reference() {
		return mqatOs2.getReference();
	}

	/**
	 * Getter for mqatOs2 attribute.
	 * @return mqatOs2 attribute
	 */
	public int getMqatOs2() {
		return mqatOs2.getValue();
	}

	/**
	 * Setter for mqatOs2 attribute.
	 * @param mqatOs2 the new value of mqatOs2
	 */
	public void setMqatOs2(int mqatOs2) {
		this.mqatOs2.setValue(mqatOs2);
	}
	/**
	 * Gets the reference for attribute mqatDos.
	 * @return the mqatDos attribute reference
	 */
	public ElementaryRangeReference getMqatDosReference() {
		return mqatDos.getReference();
	}

	/**
	 * Getter for mqatDos attribute.
	 * @return mqatDos attribute
	 */
	public int getMqatDos() {
		return mqatDos.getValue();
	}

	/**
	 * Setter for mqatDos attribute.
	 * @param mqatDos the new value of mqatDos
	 */
	public void setMqatDos(int mqatDos) {
		this.mqatDos.setValue(mqatDos);
	}
	/**
	 * Gets the reference for attribute mqatAix.
	 * @return the mqatAix attribute reference
	 */
	public ElementaryRangeReference getMqatAixReference() {
		return mqatAix.getReference();
	}

	/**
	 * Getter for mqatAix attribute.
	 * @return mqatAix attribute
	 */
	public int getMqatAix() {
		return mqatAix.getValue();
	}

	/**
	 * Setter for mqatAix attribute.
	 * @param mqatAix the new value of mqatAix
	 */
	public void setMqatAix(int mqatAix) {
		this.mqatAix.setValue(mqatAix);
	}
	/**
	 * Gets the reference for attribute mqatUnix.
	 * @return the mqatUnix attribute reference
	 */
	public ElementaryRangeReference getMqatUnixReference() {
		return mqatUnix.getReference();
	}

	/**
	 * Getter for mqatUnix attribute.
	 * @return mqatUnix attribute
	 */
	public int getMqatUnix() {
		return mqatUnix.getValue();
	}

	/**
	 * Setter for mqatUnix attribute.
	 * @param mqatUnix the new value of mqatUnix
	 */
	public void setMqatUnix(int mqatUnix) {
		this.mqatUnix.setValue(mqatUnix);
	}
	/**
	 * Gets the reference for attribute mqatQmgr.
	 * @return the mqatQmgr attribute reference
	 */
	public ElementaryRangeReference getMqatQmgrReference() {
		return mqatQmgr.getReference();
	}

	/**
	 * Getter for mqatQmgr attribute.
	 * @return mqatQmgr attribute
	 */
	public int getMqatQmgr() {
		return mqatQmgr.getValue();
	}

	/**
	 * Setter for mqatQmgr attribute.
	 * @param mqatQmgr the new value of mqatQmgr
	 */
	public void setMqatQmgr(int mqatQmgr) {
		this.mqatQmgr.setValue(mqatQmgr);
	}
	/**
	 * Gets the reference for attribute mqatOs400.
	 * @return the mqatOs400 attribute reference
	 */
	public ElementaryRangeReference getMqatOs400Reference() {
		return mqatOs400.getReference();
	}

	/**
	 * Getter for mqatOs400 attribute.
	 * @return mqatOs400 attribute
	 */
	public int getMqatOs400() {
		return mqatOs400.getValue();
	}

	/**
	 * Setter for mqatOs400 attribute.
	 * @param mqatOs400 the new value of mqatOs400
	 */
	public void setMqatOs400(int mqatOs400) {
		this.mqatOs400.setValue(mqatOs400);
	}
	/**
	 * Gets the reference for attribute mqatWindows.
	 * @return the mqatWindows attribute reference
	 */
	public ElementaryRangeReference getMqatWindowsReference() {
		return mqatWindows.getReference();
	}

	/**
	 * Getter for mqatWindows attribute.
	 * @return mqatWindows attribute
	 */
	public int getMqatWindows() {
		return mqatWindows.getValue();
	}

	/**
	 * Setter for mqatWindows attribute.
	 * @param mqatWindows the new value of mqatWindows
	 */
	public void setMqatWindows(int mqatWindows) {
		this.mqatWindows.setValue(mqatWindows);
	}
	/**
	 * Gets the reference for attribute mqatCicsVse.
	 * @return the mqatCicsVse attribute reference
	 */
	public ElementaryRangeReference getMqatCicsVseReference() {
		return mqatCicsVse.getReference();
	}

	/**
	 * Getter for mqatCicsVse attribute.
	 * @return mqatCicsVse attribute
	 */
	public int getMqatCicsVse() {
		return mqatCicsVse.getValue();
	}

	/**
	 * Setter for mqatCicsVse attribute.
	 * @param mqatCicsVse the new value of mqatCicsVse
	 */
	public void setMqatCicsVse(int mqatCicsVse) {
		this.mqatCicsVse.setValue(mqatCicsVse);
	}
	/**
	 * Gets the reference for attribute mqatWindowsNt.
	 * @return the mqatWindowsNt attribute reference
	 */
	public ElementaryRangeReference getMqatWindowsNtReference() {
		return mqatWindowsNt.getReference();
	}

	/**
	 * Getter for mqatWindowsNt attribute.
	 * @return mqatWindowsNt attribute
	 */
	public int getMqatWindowsNt() {
		return mqatWindowsNt.getValue();
	}

	/**
	 * Setter for mqatWindowsNt attribute.
	 * @param mqatWindowsNt the new value of mqatWindowsNt
	 */
	public void setMqatWindowsNt(int mqatWindowsNt) {
		this.mqatWindowsNt.setValue(mqatWindowsNt);
	}
	/**
	 * Gets the reference for attribute mqatVms.
	 * @return the mqatVms attribute reference
	 */
	public ElementaryRangeReference getMqatVmsReference() {
		return mqatVms.getReference();
	}

	/**
	 * Getter for mqatVms attribute.
	 * @return mqatVms attribute
	 */
	public int getMqatVms() {
		return mqatVms.getValue();
	}

	/**
	 * Setter for mqatVms attribute.
	 * @param mqatVms the new value of mqatVms
	 */
	public void setMqatVms(int mqatVms) {
		this.mqatVms.setValue(mqatVms);
	}
	/**
	 * Gets the reference for attribute mqatGuardian.
	 * @return the mqatGuardian attribute reference
	 */
	public ElementaryRangeReference getMqatGuardianReference() {
		return mqatGuardian.getReference();
	}

	/**
	 * Getter for mqatGuardian attribute.
	 * @return mqatGuardian attribute
	 */
	public int getMqatGuardian() {
		return mqatGuardian.getValue();
	}

	/**
	 * Setter for mqatGuardian attribute.
	 * @param mqatGuardian the new value of mqatGuardian
	 */
	public void setMqatGuardian(int mqatGuardian) {
		this.mqatGuardian.setValue(mqatGuardian);
	}
	/**
	 * Gets the reference for attribute mqatNsk.
	 * @return the mqatNsk attribute reference
	 */
	public ElementaryRangeReference getMqatNskReference() {
		return mqatNsk.getReference();
	}

	/**
	 * Getter for mqatNsk attribute.
	 * @return mqatNsk attribute
	 */
	public int getMqatNsk() {
		return mqatNsk.getValue();
	}

	/**
	 * Setter for mqatNsk attribute.
	 * @param mqatNsk the new value of mqatNsk
	 */
	public void setMqatNsk(int mqatNsk) {
		this.mqatNsk.setValue(mqatNsk);
	}
	/**
	 * Gets the reference for attribute mqatVos.
	 * @return the mqatVos attribute reference
	 */
	public ElementaryRangeReference getMqatVosReference() {
		return mqatVos.getReference();
	}

	/**
	 * Getter for mqatVos attribute.
	 * @return mqatVos attribute
	 */
	public int getMqatVos() {
		return mqatVos.getValue();
	}

	/**
	 * Setter for mqatVos attribute.
	 * @param mqatVos the new value of mqatVos
	 */
	public void setMqatVos(int mqatVos) {
		this.mqatVos.setValue(mqatVos);
	}
	/**
	 * Gets the reference for attribute mqatOpenTp1.
	 * @return the mqatOpenTp1 attribute reference
	 */
	public ElementaryRangeReference getMqatOpenTp1Reference() {
		return mqatOpenTp1.getReference();
	}

	/**
	 * Getter for mqatOpenTp1 attribute.
	 * @return mqatOpenTp1 attribute
	 */
	public int getMqatOpenTp1() {
		return mqatOpenTp1.getValue();
	}

	/**
	 * Setter for mqatOpenTp1 attribute.
	 * @param mqatOpenTp1 the new value of mqatOpenTp1
	 */
	public void setMqatOpenTp1(int mqatOpenTp1) {
		this.mqatOpenTp1.setValue(mqatOpenTp1);
	}
	/**
	 * Gets the reference for attribute mqatVm.
	 * @return the mqatVm attribute reference
	 */
	public ElementaryRangeReference getMqatVmReference() {
		return mqatVm.getReference();
	}

	/**
	 * Getter for mqatVm attribute.
	 * @return mqatVm attribute
	 */
	public int getMqatVm() {
		return mqatVm.getValue();
	}

	/**
	 * Setter for mqatVm attribute.
	 * @param mqatVm the new value of mqatVm
	 */
	public void setMqatVm(int mqatVm) {
		this.mqatVm.setValue(mqatVm);
	}
	/**
	 * Gets the reference for attribute mqatImsBridge.
	 * @return the mqatImsBridge attribute reference
	 */
	public ElementaryRangeReference getMqatImsBridgeReference() {
		return mqatImsBridge.getReference();
	}

	/**
	 * Getter for mqatImsBridge attribute.
	 * @return mqatImsBridge attribute
	 */
	public int getMqatImsBridge() {
		return mqatImsBridge.getValue();
	}

	/**
	 * Setter for mqatImsBridge attribute.
	 * @param mqatImsBridge the new value of mqatImsBridge
	 */
	public void setMqatImsBridge(int mqatImsBridge) {
		this.mqatImsBridge.setValue(mqatImsBridge);
	}
	/**
	 * Gets the reference for attribute mqatXcf.
	 * @return the mqatXcf attribute reference
	 */
	public ElementaryRangeReference getMqatXcfReference() {
		return mqatXcf.getReference();
	}

	/**
	 * Getter for mqatXcf attribute.
	 * @return mqatXcf attribute
	 */
	public int getMqatXcf() {
		return mqatXcf.getValue();
	}

	/**
	 * Setter for mqatXcf attribute.
	 * @param mqatXcf the new value of mqatXcf
	 */
	public void setMqatXcf(int mqatXcf) {
		this.mqatXcf.setValue(mqatXcf);
	}
	/**
	 * Gets the reference for attribute mqatCicsBridge.
	 * @return the mqatCicsBridge attribute reference
	 */
	public ElementaryRangeReference getMqatCicsBridgeReference() {
		return mqatCicsBridge.getReference();
	}

	/**
	 * Getter for mqatCicsBridge attribute.
	 * @return mqatCicsBridge attribute
	 */
	public int getMqatCicsBridge() {
		return mqatCicsBridge.getValue();
	}

	/**
	 * Setter for mqatCicsBridge attribute.
	 * @param mqatCicsBridge the new value of mqatCicsBridge
	 */
	public void setMqatCicsBridge(int mqatCicsBridge) {
		this.mqatCicsBridge.setValue(mqatCicsBridge);
	}
	/**
	 * Gets the reference for attribute mqatNotesAgent.
	 * @return the mqatNotesAgent attribute reference
	 */
	public ElementaryRangeReference getMqatNotesAgentReference() {
		return mqatNotesAgent.getReference();
	}

	/**
	 * Getter for mqatNotesAgent attribute.
	 * @return mqatNotesAgent attribute
	 */
	public int getMqatNotesAgent() {
		return mqatNotesAgent.getValue();
	}

	/**
	 * Setter for mqatNotesAgent attribute.
	 * @param mqatNotesAgent the new value of mqatNotesAgent
	 */
	public void setMqatNotesAgent(int mqatNotesAgent) {
		this.mqatNotesAgent.setValue(mqatNotesAgent);
	}
	/**
	 * Gets the reference for attribute mqatTpf.
	 * @return the mqatTpf attribute reference
	 */
	public ElementaryRangeReference getMqatTpfReference() {
		return mqatTpf.getReference();
	}

	/**
	 * Getter for mqatTpf attribute.
	 * @return mqatTpf attribute
	 */
	public int getMqatTpf() {
		return mqatTpf.getValue();
	}

	/**
	 * Setter for mqatTpf attribute.
	 * @param mqatTpf the new value of mqatTpf
	 */
	public void setMqatTpf(int mqatTpf) {
		this.mqatTpf.setValue(mqatTpf);
	}
	/**
	 * Gets the reference for attribute mqatUser.
	 * @return the mqatUser attribute reference
	 */
	public ElementaryRangeReference getMqatUserReference() {
		return mqatUser.getReference();
	}

	/**
	 * Getter for mqatUser attribute.
	 * @return mqatUser attribute
	 */
	public int getMqatUser() {
		return mqatUser.getValue();
	}

	/**
	 * Setter for mqatUser attribute.
	 * @param mqatUser the new value of mqatUser
	 */
	public void setMqatUser(int mqatUser) {
		this.mqatUser.setValue(mqatUser);
	}
	/**
	 * Gets the reference for attribute mqatBroker.
	 * @return the mqatBroker attribute reference
	 */
	public ElementaryRangeReference getMqatBrokerReference() {
		return mqatBroker.getReference();
	}

	/**
	 * Getter for mqatBroker attribute.
	 * @return mqatBroker attribute
	 */
	public int getMqatBroker() {
		return mqatBroker.getValue();
	}

	/**
	 * Setter for mqatBroker attribute.
	 * @param mqatBroker the new value of mqatBroker
	 */
	public void setMqatBroker(int mqatBroker) {
		this.mqatBroker.setValue(mqatBroker);
	}
	/**
	 * Gets the reference for attribute mqatQmgrPublish.
	 * @return the mqatQmgrPublish attribute reference
	 */
	public ElementaryRangeReference getMqatQmgrPublishReference() {
		return mqatQmgrPublish.getReference();
	}

	/**
	 * Getter for mqatQmgrPublish attribute.
	 * @return mqatQmgrPublish attribute
	 */
	public int getMqatQmgrPublish() {
		return mqatQmgrPublish.getValue();
	}

	/**
	 * Setter for mqatQmgrPublish attribute.
	 * @param mqatQmgrPublish the new value of mqatQmgrPublish
	 */
	public void setMqatQmgrPublish(int mqatQmgrPublish) {
		this.mqatQmgrPublish.setValue(mqatQmgrPublish);
	}
	/**
	 * Gets the reference for attribute mqatJava.
	 * @return the mqatJava attribute reference
	 */
	public ElementaryRangeReference getMqatJavaReference() {
		return mqatJava.getReference();
	}

	/**
	 * Getter for mqatJava attribute.
	 * @return mqatJava attribute
	 */
	public int getMqatJava() {
		return mqatJava.getValue();
	}

	/**
	 * Setter for mqatJava attribute.
	 * @param mqatJava the new value of mqatJava
	 */
	public void setMqatJava(int mqatJava) {
		this.mqatJava.setValue(mqatJava);
	}
	/**
	 * Gets the reference for attribute mqatDqm.
	 * @return the mqatDqm attribute reference
	 */
	public ElementaryRangeReference getMqatDqmReference() {
		return mqatDqm.getReference();
	}

	/**
	 * Getter for mqatDqm attribute.
	 * @return mqatDqm attribute
	 */
	public int getMqatDqm() {
		return mqatDqm.getValue();
	}

	/**
	 * Setter for mqatDqm attribute.
	 * @param mqatDqm the new value of mqatDqm
	 */
	public void setMqatDqm(int mqatDqm) {
		this.mqatDqm.setValue(mqatDqm);
	}
	/**
	 * Gets the reference for attribute mqatChannelInitiator.
	 * @return the mqatChannelInitiator attribute reference
	 */
	public ElementaryRangeReference getMqatChannelInitiatorReference() {
		return mqatChannelInitiator.getReference();
	}

	/**
	 * Getter for mqatChannelInitiator attribute.
	 * @return mqatChannelInitiator attribute
	 */
	public int getMqatChannelInitiator() {
		return mqatChannelInitiator.getValue();
	}

	/**
	 * Setter for mqatChannelInitiator attribute.
	 * @param mqatChannelInitiator the new value of mqatChannelInitiator
	 */
	public void setMqatChannelInitiator(int mqatChannelInitiator) {
		this.mqatChannelInitiator.setValue(mqatChannelInitiator);
	}
	/**
	 * Gets the reference for attribute mqatWlm.
	 * @return the mqatWlm attribute reference
	 */
	public ElementaryRangeReference getMqatWlmReference() {
		return mqatWlm.getReference();
	}

	/**
	 * Getter for mqatWlm attribute.
	 * @return mqatWlm attribute
	 */
	public int getMqatWlm() {
		return mqatWlm.getValue();
	}

	/**
	 * Setter for mqatWlm attribute.
	 * @param mqatWlm the new value of mqatWlm
	 */
	public void setMqatWlm(int mqatWlm) {
		this.mqatWlm.setValue(mqatWlm);
	}
	/**
	 * Gets the reference for attribute mqatBatch.
	 * @return the mqatBatch attribute reference
	 */
	public ElementaryRangeReference getMqatBatchReference() {
		return mqatBatch.getReference();
	}

	/**
	 * Getter for mqatBatch attribute.
	 * @return mqatBatch attribute
	 */
	public int getMqatBatch() {
		return mqatBatch.getValue();
	}

	/**
	 * Setter for mqatBatch attribute.
	 * @param mqatBatch the new value of mqatBatch
	 */
	public void setMqatBatch(int mqatBatch) {
		this.mqatBatch.setValue(mqatBatch);
	}
	/**
	 * Gets the reference for attribute mqatRrsBatch.
	 * @return the mqatRrsBatch attribute reference
	 */
	public ElementaryRangeReference getMqatRrsBatchReference() {
		return mqatRrsBatch.getReference();
	}

	/**
	 * Getter for mqatRrsBatch attribute.
	 * @return mqatRrsBatch attribute
	 */
	public int getMqatRrsBatch() {
		return mqatRrsBatch.getValue();
	}

	/**
	 * Setter for mqatRrsBatch attribute.
	 * @param mqatRrsBatch the new value of mqatRrsBatch
	 */
	public void setMqatRrsBatch(int mqatRrsBatch) {
		this.mqatRrsBatch.setValue(mqatRrsBatch);
	}
	/**
	 * Gets the reference for attribute mqatSib.
	 * @return the mqatSib attribute reference
	 */
	public ElementaryRangeReference getMqatSibReference() {
		return mqatSib.getReference();
	}

	/**
	 * Getter for mqatSib attribute.
	 * @return mqatSib attribute
	 */
	public int getMqatSib() {
		return mqatSib.getValue();
	}

	/**
	 * Setter for mqatSib attribute.
	 * @param mqatSib the new value of mqatSib
	 */
	public void setMqatSib(int mqatSib) {
		this.mqatSib.setValue(mqatSib);
	}
	/**
	 * Gets the reference for attribute mqatSystemExtension.
	 * @return the mqatSystemExtension attribute reference
	 */
	public ElementaryRangeReference getMqatSystemExtensionReference() {
		return mqatSystemExtension.getReference();
	}

	/**
	 * Getter for mqatSystemExtension attribute.
	 * @return mqatSystemExtension attribute
	 */
	public int getMqatSystemExtension() {
		return mqatSystemExtension.getValue();
	}

	/**
	 * Setter for mqatSystemExtension attribute.
	 * @param mqatSystemExtension the new value of mqatSystemExtension
	 */
	public void setMqatSystemExtension(int mqatSystemExtension) {
		this.mqatSystemExtension.setValue(mqatSystemExtension);
	}
	/**
	 * Gets the reference for attribute mqatMcastPublish.
	 * @return the mqatMcastPublish attribute reference
	 */
	public ElementaryRangeReference getMqatMcastPublishReference() {
		return mqatMcastPublish.getReference();
	}

	/**
	 * Getter for mqatMcastPublish attribute.
	 * @return mqatMcastPublish attribute
	 */
	public int getMqatMcastPublish() {
		return mqatMcastPublish.getValue();
	}

	/**
	 * Setter for mqatMcastPublish attribute.
	 * @param mqatMcastPublish the new value of mqatMcastPublish
	 */
	public void setMqatMcastPublish(int mqatMcastPublish) {
		this.mqatMcastPublish.setValue(mqatMcastPublish);
	}
	/**
	 * Gets the reference for attribute mqatAmqp.
	 * @return the mqatAmqp attribute reference
	 */
	public ElementaryRangeReference getMqatAmqpReference() {
		return mqatAmqp.getReference();
	}

	/**
	 * Getter for mqatAmqp attribute.
	 * @return mqatAmqp attribute
	 */
	public int getMqatAmqp() {
		return mqatAmqp.getValue();
	}

	/**
	 * Setter for mqatAmqp attribute.
	 * @param mqatAmqp the new value of mqatAmqp
	 */
	public void setMqatAmqp(int mqatAmqp) {
		this.mqatAmqp.setValue(mqatAmqp);
	}
	/**
	 * Gets the reference for attribute mqatDefault.
	 * @return the mqatDefault attribute reference
	 */
	public ElementaryRangeReference getMqatDefaultReference() {
		return mqatDefault.getReference();
	}

	/**
	 * Getter for mqatDefault attribute.
	 * @return mqatDefault attribute
	 */
	public int getMqatDefault() {
		return mqatDefault.getValue();
	}

	/**
	 * Setter for mqatDefault attribute.
	 * @param mqatDefault the new value of mqatDefault
	 */
	public void setMqatDefault(int mqatDefault) {
		this.mqatDefault.setValue(mqatDefault);
	}
	/**
	 * Gets the reference for attribute mqatUserFirst.
	 * @return the mqatUserFirst attribute reference
	 */
	public ElementaryRangeReference getMqatUserFirstReference() {
		return mqatUserFirst.getReference();
	}

	/**
	 * Getter for mqatUserFirst attribute.
	 * @return mqatUserFirst attribute
	 */
	public int getMqatUserFirst() {
		return mqatUserFirst.getValue();
	}

	/**
	 * Setter for mqatUserFirst attribute.
	 * @param mqatUserFirst the new value of mqatUserFirst
	 */
	public void setMqatUserFirst(int mqatUserFirst) {
		this.mqatUserFirst.setValue(mqatUserFirst);
	}
	/**
	 * Gets the reference for attribute mqatUserLast.
	 * @return the mqatUserLast attribute reference
	 */
	public ElementaryRangeReference getMqatUserLastReference() {
		return mqatUserLast.getReference();
	}

	/**
	 * Getter for mqatUserLast attribute.
	 * @return mqatUserLast attribute
	 */
	public int getMqatUserLast() {
		return mqatUserLast.getValue();
	}

	/**
	 * Setter for mqatUserLast attribute.
	 * @param mqatUserLast the new value of mqatUserLast
	 */
	public void setMqatUserLast(int mqatUserLast) {
		this.mqatUserLast.setValue(mqatUserLast);
	}
	/**
	 * Gets the reference for attribute mqgiNone.
	 * @return the mqgiNone attribute reference
	 */
	public ElementaryRangeReference getMqgiNoneReference() {
		return mqgiNone.getReference();
	}

	/**
	 * Getter for mqgiNone attribute.
	 * @return mqgiNone attribute
	 */
	public String getMqgiNone() {
		return mqgiNone.getValue();
	}

	/**
	 * Setter for mqgiNone attribute.
	 * @param mqgiNone the new value of mqgiNone
	 */
	public void setMqgiNone(String mqgiNone) {
		this.mqgiNone.setValue(mqgiNone);
	}
	/**
	 * Gets the reference for attribute mqmfSegmentationInhibited.
	 * @return the mqmfSegmentationInhibited attribute reference
	 */
	public ElementaryRangeReference getMqmfSegmentationInhibitedReference() {
		return mqmfSegmentationInhibited.getReference();
	}

	/**
	 * Getter for mqmfSegmentationInhibited attribute.
	 * @return mqmfSegmentationInhibited attribute
	 */
	public int getMqmfSegmentationInhibited() {
		return mqmfSegmentationInhibited.getValue();
	}

	/**
	 * Setter for mqmfSegmentationInhibited attribute.
	 * @param mqmfSegmentationInhibited the new value of mqmfSegmentationInhibited
	 */
	public void setMqmfSegmentationInhibited(int mqmfSegmentationInhibited) {
		this.mqmfSegmentationInhibited.setValue(mqmfSegmentationInhibited);
	}
	/**
	 * Gets the reference for attribute mqmfSegmentationAllowed.
	 * @return the mqmfSegmentationAllowed attribute reference
	 */
	public ElementaryRangeReference getMqmfSegmentationAllowedReference() {
		return mqmfSegmentationAllowed.getReference();
	}

	/**
	 * Getter for mqmfSegmentationAllowed attribute.
	 * @return mqmfSegmentationAllowed attribute
	 */
	public int getMqmfSegmentationAllowed() {
		return mqmfSegmentationAllowed.getValue();
	}

	/**
	 * Setter for mqmfSegmentationAllowed attribute.
	 * @param mqmfSegmentationAllowed the new value of mqmfSegmentationAllowed
	 */
	public void setMqmfSegmentationAllowed(int mqmfSegmentationAllowed) {
		this.mqmfSegmentationAllowed.setValue(mqmfSegmentationAllowed);
	}
	/**
	 * Gets the reference for attribute mqmfMsgInGroup.
	 * @return the mqmfMsgInGroup attribute reference
	 */
	public ElementaryRangeReference getMqmfMsgInGroupReference() {
		return mqmfMsgInGroup.getReference();
	}

	/**
	 * Getter for mqmfMsgInGroup attribute.
	 * @return mqmfMsgInGroup attribute
	 */
	public int getMqmfMsgInGroup() {
		return mqmfMsgInGroup.getValue();
	}

	/**
	 * Setter for mqmfMsgInGroup attribute.
	 * @param mqmfMsgInGroup the new value of mqmfMsgInGroup
	 */
	public void setMqmfMsgInGroup(int mqmfMsgInGroup) {
		this.mqmfMsgInGroup.setValue(mqmfMsgInGroup);
	}
	/**
	 * Gets the reference for attribute mqmfLastMsgInGroup.
	 * @return the mqmfLastMsgInGroup attribute reference
	 */
	public ElementaryRangeReference getMqmfLastMsgInGroupReference() {
		return mqmfLastMsgInGroup.getReference();
	}

	/**
	 * Getter for mqmfLastMsgInGroup attribute.
	 * @return mqmfLastMsgInGroup attribute
	 */
	public int getMqmfLastMsgInGroup() {
		return mqmfLastMsgInGroup.getValue();
	}

	/**
	 * Setter for mqmfLastMsgInGroup attribute.
	 * @param mqmfLastMsgInGroup the new value of mqmfLastMsgInGroup
	 */
	public void setMqmfLastMsgInGroup(int mqmfLastMsgInGroup) {
		this.mqmfLastMsgInGroup.setValue(mqmfLastMsgInGroup);
	}
	/**
	 * Gets the reference for attribute mqmfSegment.
	 * @return the mqmfSegment attribute reference
	 */
	public ElementaryRangeReference getMqmfSegmentReference() {
		return mqmfSegment.getReference();
	}

	/**
	 * Getter for mqmfSegment attribute.
	 * @return mqmfSegment attribute
	 */
	public int getMqmfSegment() {
		return mqmfSegment.getValue();
	}

	/**
	 * Setter for mqmfSegment attribute.
	 * @param mqmfSegment the new value of mqmfSegment
	 */
	public void setMqmfSegment(int mqmfSegment) {
		this.mqmfSegment.setValue(mqmfSegment);
	}
	/**
	 * Gets the reference for attribute mqmfLastSegment.
	 * @return the mqmfLastSegment attribute reference
	 */
	public ElementaryRangeReference getMqmfLastSegmentReference() {
		return mqmfLastSegment.getReference();
	}

	/**
	 * Getter for mqmfLastSegment attribute.
	 * @return mqmfLastSegment attribute
	 */
	public int getMqmfLastSegment() {
		return mqmfLastSegment.getValue();
	}

	/**
	 * Setter for mqmfLastSegment attribute.
	 * @param mqmfLastSegment the new value of mqmfLastSegment
	 */
	public void setMqmfLastSegment(int mqmfLastSegment) {
		this.mqmfLastSegment.setValue(mqmfLastSegment);
	}
	/**
	 * Gets the reference for attribute mqmfNone.
	 * @return the mqmfNone attribute reference
	 */
	public ElementaryRangeReference getMqmfNoneReference() {
		return mqmfNone.getReference();
	}

	/**
	 * Getter for mqmfNone attribute.
	 * @return mqmfNone attribute
	 */
	public int getMqmfNone() {
		return mqmfNone.getValue();
	}

	/**
	 * Setter for mqmfNone attribute.
	 * @param mqmfNone the new value of mqmfNone
	 */
	public void setMqmfNone(int mqmfNone) {
		this.mqmfNone.setValue(mqmfNone);
	}
	/**
	 * Gets the reference for attribute mqmfRejectUnsupMask.
	 * @return the mqmfRejectUnsupMask attribute reference
	 */
	public ElementaryRangeReference getMqmfRejectUnsupMaskReference() {
		return mqmfRejectUnsupMask.getReference();
	}

	/**
	 * Getter for mqmfRejectUnsupMask attribute.
	 * @return mqmfRejectUnsupMask attribute
	 */
	public int getMqmfRejectUnsupMask() {
		return mqmfRejectUnsupMask.getValue();
	}

	/**
	 * Setter for mqmfRejectUnsupMask attribute.
	 * @param mqmfRejectUnsupMask the new value of mqmfRejectUnsupMask
	 */
	public void setMqmfRejectUnsupMask(int mqmfRejectUnsupMask) {
		this.mqmfRejectUnsupMask.setValue(mqmfRejectUnsupMask);
	}
	/**
	 * Gets the reference for attribute mqmfAcceptUnsupMask.
	 * @return the mqmfAcceptUnsupMask attribute reference
	 */
	public ElementaryRangeReference getMqmfAcceptUnsupMaskReference() {
		return mqmfAcceptUnsupMask.getReference();
	}

	/**
	 * Getter for mqmfAcceptUnsupMask attribute.
	 * @return mqmfAcceptUnsupMask attribute
	 */
	public int getMqmfAcceptUnsupMask() {
		return mqmfAcceptUnsupMask.getValue();
	}

	/**
	 * Setter for mqmfAcceptUnsupMask attribute.
	 * @param mqmfAcceptUnsupMask the new value of mqmfAcceptUnsupMask
	 */
	public void setMqmfAcceptUnsupMask(int mqmfAcceptUnsupMask) {
		this.mqmfAcceptUnsupMask.setValue(mqmfAcceptUnsupMask);
	}
	/**
	 * Gets the reference for attribute mqmfAcceptUnsupIfXmitMask.
	 * @return the mqmfAcceptUnsupIfXmitMask attribute reference
	 */
	public ElementaryRangeReference getMqmfAcceptUnsupIfXmitMaskReference() {
		return mqmfAcceptUnsupIfXmitMask.getReference();
	}

	/**
	 * Getter for mqmfAcceptUnsupIfXmitMask attribute.
	 * @return mqmfAcceptUnsupIfXmitMask attribute
	 */
	public int getMqmfAcceptUnsupIfXmitMask() {
		return mqmfAcceptUnsupIfXmitMask.getValue();
	}

	/**
	 * Setter for mqmfAcceptUnsupIfXmitMask attribute.
	 * @param mqmfAcceptUnsupIfXmitMask the new value of mqmfAcceptUnsupIfXmitMask
	 */
	public void setMqmfAcceptUnsupIfXmitMask(int mqmfAcceptUnsupIfXmitMask) {
		this.mqmfAcceptUnsupIfXmitMask.setValue(mqmfAcceptUnsupIfXmitMask);
	}
	/**
	 * Gets the reference for attribute mqolUndefined.
	 * @return the mqolUndefined attribute reference
	 */
	public ElementaryRangeReference getMqolUndefinedReference() {
		return mqolUndefined.getReference();
	}

	/**
	 * Getter for mqolUndefined attribute.
	 * @return mqolUndefined attribute
	 */
	public int getMqolUndefined() {
		return mqolUndefined.getValue();
	}

	/**
	 * Setter for mqolUndefined attribute.
	 * @param mqolUndefined the new value of mqolUndefined
	 */
	public void setMqolUndefined(int mqolUndefined) {
		this.mqolUndefined.setValue(mqolUndefined);
	}
}
