package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqhc.
<pre>
 * 
 * Legacy Documentation:<br>
 *  *<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqhcDefHconn' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to All Functions<br>
 *  ****************************************************************<br>
 *  * Connection Handles<br></p>
 * 
 * <p>About 'mqhcUnusableHconn' field, <br>
 * </p>
 * 
 * <p>About 'mqhcUnassociatedHconn' field, <br>
 * </p>
 * 
 * <p>About 'mqOperatorMessageLength' field, <br>
 *  * String Lengths<br></p>
 * 
 * <p>About 'mqAbendCodeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAccountingTokenLength' field, <br>
 * </p>
 * 
 * <p>About 'mqApplDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqApplIdentityDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqApplNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqApplOriginDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqApplTagLength' field, <br>
 * </p>
 * 
 * <p>About 'mqArmSuffixLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAttentionIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAuthInfoConnNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAuthInfoDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAuthInfoNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAuthInfoOcspUrlLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAuthenticatorLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAutoReorgCatalogLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAutoReorgTimeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqBatchInterfaceIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqBridgeNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCancelCodeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCfStrucDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCfStrucNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqChannelDateLength' field, <br>
 * </p>
 * 
 * <p>About 'mqChannelDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqChannelNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqChannelTimeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqChinitServiceParmLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCicsFileNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqAmqpClientIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqClientIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqClientUserIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqClusterNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCommInfoDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCommInfoNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqConnNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqConnTagLength' field, <br>
 * </p>
 * 
 * <p>About 'mqConnectionIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCorrelIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCreationDateLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCreationTimeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCspPasswordLength' field, <br>
 * </p>
 * 
 * <p>About 'mqDateLength' field, <br>
 * </p>
 * 
 * <p>About 'mqDistinguishedNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqDnsGroupNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqExitDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqExitInfoNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqExitNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqExitPdAreaLength' field, <br>
 * </p>
 * 
 * <p>About 'mqExitUserAreaLength' field, <br>
 * </p>
 * 
 * <p>About 'mqFacilityLength' field, <br>
 * </p>
 * 
 * <p>About 'mqFacilityLikeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqFormatLength' field, <br>
 * </p>
 * 
 * <p>About 'mqFunctionLength' field, <br>
 * </p>
 * 
 * <p>About 'mqGroupIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqApplFunctionNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqInstallationDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqInstallationNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqInstallationPathLength' field, <br>
 * </p>
 * 
 * <p>About 'mqJaasConfigLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLdapPasswordLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLdapBaseDnLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLdapFieldLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLdapClassLength' field, <br>
 * </p>
 * 
 * <p>About 'mqListenerNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqListenerDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLocalAddressLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLtermOverrideLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLuNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLuwidLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMaxExitNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMaxMcaUserIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMaxLdapMcaUserIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMaxPropertyNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMaxUserIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMcaJobNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMcaNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMcaUserDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMcaUserIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqLdapMcaUserIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMfsMapNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqModeNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMsgHeaderLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMsgIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqMsgTokenLength' field, <br>
 * </p>
 * 
 * <p>About 'mqNamelistDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqNamelistNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqObjectInstanceIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqObjectNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqPassTicketApplLength' field, <br>
 * </p>
 * 
 * <p>About 'mqPasswordLength' field, <br>
 * </p>
 * 
 * <p>About 'mqProcessApplIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqProcessDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqProcessEnvDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqProcessNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqProcessUserDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqProgramNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqPutApplNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqPutDateLength' field, <br>
 * </p>
 * 
 * <p>About 'mqPutTimeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqQDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqQMgrDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqQMgrIdentifierLength' field, <br>
 * </p>
 * 
 * <p>About 'mqQMgrNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqQNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqQsgNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqRemoteSysIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSecurityIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSelectorLength' field, <br>
 * </p>
 * 
 * <p>About 'mqServiceArgsLength' field, <br>
 * </p>
 * 
 * <p>About 'mqServiceCommandLength' field, <br>
 * </p>
 * 
 * <p>About 'mqServiceDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqServiceNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqServicePathLength' field, <br>
 * </p>
 * 
 * <p>About 'mqServiceStepLength' field, <br>
 * </p>
 * 
 * <p>About 'mqShortConnNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqShortDnameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslCipherSpecLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslCipherSuiteLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslCryptoHardwareLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslHandshakeStageLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslKeyLibraryLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslKeyMemberLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslKeyRepositoryLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslPeerNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSslShortPeerNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqStartCodeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqStorageClassDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqStorageClassLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSubIdentityLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSubPointLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTcpNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTimeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTopicDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTopicNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTopicStrLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTotalExitDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTotalExitNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTpNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTpipeNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTranInstanceIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTransactionIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTriggerDataLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTriggerProgramNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTriggerTermIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqTriggerTransIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqUserIdLength' field, <br>
 * </p>
 * 
 * <p>About 'mqVersionLength' field, <br>
 * </p>
 * 
 * <p>About 'mqXcfGroupNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqXcfMemberNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSmdsNameLength' field, <br>
 * </p>
 * 
 * <p>About 'mqChlauthDescLength' field, <br>
 * </p>
 * 
 * <p>About 'mqCustomLength' field, <br>
 * </p>
 * 
 * <p>About 'mqSuiteBSize' field, <br>
 * </p>
 * 
 * <p>About 'mqCertLabelLength' field, <br>
 * </p>
 * 
 * <p>About 'mqccOk' field, <br>
 *  * Completion Codes<br></p>
 * 
 * <p>About 'mqccWarning' field, <br>
 * </p>
 * 
 * <p>About 'mqccFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqccUnknown' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNone' field, <br>
 *  * Reason Codes<br></p>
 * 
 * <p>About 'mqrcApplFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqrcApplLast' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAliasBaseQTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAlreadyConnected' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBackedOut' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBufferError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBufferLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCharAttrLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCharAttrsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCharAttrsTooShort' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionBroken' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDataLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDynamicQNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcEnvironmentError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcExpiryError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFeedbackError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGetInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHandleNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHconnError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHobjError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInhibitValueError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIntAttrCountError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIntAttrCountTooSmall' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIntAttrsArrayError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSyncpointLimitReached' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMaxConnsLimitReached' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMissingReplyToQ' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgTooBigForQ' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgTooBigForQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoMsgAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoMsgUnderCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotAuthorized' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForBrowse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForInput' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForInquire' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForOutput' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForSet' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectChanged' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOptionNotValidForType' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOptionsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPersistenceError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPersistentNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPriorityExceedsMaximum' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPriorityError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPutInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQDeleted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQFull' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQNotEmpty' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQSpaceNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQMgrNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQMgrNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReportOptionsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSecondMarkNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSecurityError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorCountError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorLimitExceeded' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorNotForType' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSignalOutstanding' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSignalRequestAccepted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStorageNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSyncpointNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTriggerControlError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTriggerDepthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTriggerMsgPriorityErr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTriggerTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTruncatedMsgAccepted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTruncatedMsgFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownAliasBaseQ' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownObjectName' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownObjectQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownRemoteQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcWaitIntervalError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcXmitQTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcXmitQUsageError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForPassAll' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForPassIdent' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForSetAll' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpenForSetIdent' field, <br>
 * </p>
 * 
 * <p>About 'mqrcContextHandleError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcContextNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSignal1Error' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectAlreadyExists' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectDamaged' field, <br>
 * </p>
 * 
 * <p>About 'mqrcResourceProblem' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAnotherQMgrConnected' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownReportOption' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStorageClassError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCodNotValidForXcfQ' field, <br>
 * </p>
 * 
 * <p>About 'mqrcXwaitCanceled' field, <br>
 * </p>
 * 
 * <p>About 'mqrcXwaitError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSuppressedByExit' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFormatError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSourceCcsidError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSourceIntegerEncError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSourceDecimalEncError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSourceFloatEncError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTargetCcsidError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTargetIntegerEncError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTargetDecimalEncError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTargetFloatEncError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotConverted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConvertedMsgTooBig' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTruncated' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoExternalParticipants' field, <br>
 * </p>
 * 
 * <p>About 'mqrcParticipantNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOutcomeMixed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOutcomePending' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBridgeStarted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBridgeStopped' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterStorageShortage' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUowInProgress' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterConnLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterServLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterDefsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterDefsLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterConvLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDhError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMultipleReasons' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOpenFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterDiscLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCnoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCicsWaitFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDlhError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHeaderError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSourceLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTargetLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSourceBufferError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTargetBufferError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIncompleteTransaction' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIihError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPcfError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDbcsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectQMgrNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRecsPresentError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectRecordsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcResponseRecordsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAsidMismatch' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPmoRecordFlagsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPutMsgRecordsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnIdInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQMgrQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQMgrStopping' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDuplicateRecovCoord' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPmoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcApiExitNotFound' field, <br>
 * </p>
 * 
 * <p>About 'mqrcApiExitLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRemoteQNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentPersistence' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGmoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCicsBridgeRestriction' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStoppedByClusterExit' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClusterResolutionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConvertedStringTooBig' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTmcError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStorageMediumFull' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPagesetFull' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPagesetError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNameNotValidForType' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnexpectedError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownXmitQ' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownDefXmitQ' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDefXmitQTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDefXmitQUsageError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgMarkedBrowseCoOp' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNameInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionQuiescing' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionStopping' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdapterNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgIdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCorrelIdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFileSystemError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoMsgLocked' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSoapDotnetError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSoapAxisError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSoapUrlError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFileNotAudited' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionNotAuthorized' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgTooBigForChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCallInProgress' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRmhError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQMgrActive' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQMgrNotActive' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQDepthHigh' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQDepthLow' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQServiceIntervalHigh' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQServiceIntervalOk' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhHeaderFieldError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRasPropertyError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnitOfWorkNotStarted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelAutoDefOk' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelAutoDefError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfhError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfilError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfinError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfslError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfstError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIncompleteGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIncompleteMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentCcsids' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentEncodings' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentUow' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInvalidMsgUnderCursor' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMatchOptionsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMdeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgFlagsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgSeqNumberError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOffsetError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOriginalLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSegmentLengthZero' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUowNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcWrongGmoVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqrcWrongMdVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGroupIdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentBrowse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcXqhError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSrcEnvError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSrcNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDestEnvError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDestNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTmError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClusterExitError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClusterExitLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClusterPutInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClusterResourceError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoDestinationsAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnTagInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPartiallyConverted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOptionEnvironmentError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClientConnError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelStoppedByUser' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHconfigError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFunctionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelStarted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelStopped' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelConvError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcServiceNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInitializationFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTerminationFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownQName' field, <br>
 * </p>
 * 
 * <p>About 'mqrcServiceError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQAlreadyExists' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUserIdNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownEntity' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownAuthEntity' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownRefObject' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelActivated' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelNotActivated' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUowCanceled' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFunctionNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCommandTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMultipleInstanceError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSystemItemNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBagConversionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorOutOfRange' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorNotUnique' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIndexNotPresent' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStringError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcEncodingNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorNotPresent' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOutSelectorError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStringTruncated' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorWrongType' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentItemType' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIndexError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSystemBagNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcItemCountError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFormatNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcItemValueError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHbagError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcParameterMissing' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCmdServerNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStringLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInquiryCommandError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNestedBagNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBagWrongType' field, <br>
 * </p>
 * 
 * <p>About 'mqrcItemTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSystemBagNotDeletable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSystemItemNotDeletable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCodedCharSetIdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgTokenError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMissingWih' field, <br>
 * </p>
 * 
 * <p>About 'mqrcWihError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhStringError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhCommandError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhParmError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhDuplicateParm' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhParmMissing' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCharConversionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUcs2ConversionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDb2NotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectNotUnique' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnTagNotReleased' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfStrucInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfStrucListHdrInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfStrucAuthFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfStrucError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnTagNotUsable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGlobalUowConflict' field, <br>
 * </p>
 * 
 * <p>About 'mqrcLocalUowConflict' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHandleInUseForUow' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUowEnlistmentError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUowMixNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcWxpError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCurrentRecordError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNextOffsetError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoRecordAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectLevelIncompatible' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNextRecordError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBackoutThresholdReached' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgNotMatched' field, <br>
 * </p>
 * 
 * <p>About 'mqrcJmsFormatError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSegmentsNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcWrongCfLevel' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConfigCreateObject' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConfigChangeObject' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConfigDeleteObject' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConfigRefreshObject' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelSslError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcParticipantNotDefined' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfStrucFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcApiExitError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcApiExitInitError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcApiExitTermError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcExitReasonError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReservedValueError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoDataAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcScoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcKeyRepositoryError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCryptoHardwareError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAuthInfoRecCountError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAuthInfoRecError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAirError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAuthInfoTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAuthInfoConnNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcLdapUserNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcLdapUserNameLengthErr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcLdapPasswordError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslAlreadyInitialized' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslConfigError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslInitializationError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQIndexTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfbsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcJsseError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslPeerNameMismatch' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslPeerNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnsupportedCipherSuite' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslCertificateRevoked' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslCertStoreError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClientExitLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClientExitError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUowCommitted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslKeyResetError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownComponentName' field, <br>
 * </p>
 * 
 * <p>About 'mqrcLoggerStatus' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCommandMqsc' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCommandPcf' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfifError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfsfError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfgrError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgNotAllowedInGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFilterOperatorError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNestedSelectorError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcEphError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhFormatError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCfbfError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcClientChannelConflict' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTopicStringError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoSubscription' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubscriptionInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStatTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubUserDataError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubAlreadyExists' field, <br>
 * </p>
 * 
 * <p>About 'mqrcIdentityMismatch' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAlterSubError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDurabilityNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoRetainedMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSroError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcObjectStringError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertyNameError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSegmentationNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCbdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCtloError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoCallbacksActive' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCallbackNotRegistered' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOptionsChanged' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReadAheadMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorSyntaxError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHmsgError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCmhoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDmhoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSmpoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcImpoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertyNameTooBig' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropValueNotConverted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropTypeNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertyValueTooBig' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropConvNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertyNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropNumberFormatError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertyTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertiesTooBig' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPutNotRetained' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAliasTargtypeChanged' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDmpoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCallbackTypeError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCbdOptionsError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMaxMsgLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCallbackRoutineError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCallbackLinkError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOperationError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBmhoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnsupportedProperty' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropNameNotConverted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGetEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqrcModuleNotFound' field, <br>
 * </p>
 * 
 * <p>About 'mqrcModuleInvalid' field, <br>
 * </p>
 * 
 * <p>About 'mqrcModuleEntryNotFound' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMixedContentNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgHandleInUse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHconnAsyncActive' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMhboError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPublicationFailure' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorAlwaysFalse' field, <br>
 * </p>
 * 
 * <p>About 'mqrcXepoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDurabilityNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcTopicNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSublevelNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertyNameLengthErr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDuplicateGroupSub' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGroupingNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorInvalidForType' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHobjQuiesced' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHobjQuiescedNoMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectionStringError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcResObjectStringError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionSuspended' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInvalidDestination' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInvalidSubscription' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectorNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRetainedMsgQError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRetainedNotDelivered' field, <br>
 * </p>
 * 
 * <p>About 'mqrcRfhRestrictedFormatErr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionStopped' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAsyncUowConflict' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAsyncXaConflict' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPubsubInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMsgHandleCopyFailure' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDestClassNotAlterable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOperationNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcActionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHostNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelConfigError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcUnknownChannelName' field, <br>
 * </p>
 * 
 * <p>About 'mqrcLoopingPublication' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAlreadyJoined' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStandbyQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReconnecting' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReconnected' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReconnectQmidMismatch' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReconnectIncompatible' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReconnectFailed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCallInterrupted' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoSubsMatched' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSelectionNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelSslWarning' field, <br>
 * </p>
 * 
 * <p>About 'mqrcOcspUrlError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcContentError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReconnectQMgrReqd' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReconnectTimedOut' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPublishExitError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcComminfoError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDefSyncpointInhibited' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMulticastOnly' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDataSetNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGroupingNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcGroupAddressError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMulticastConfigError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMulticastInterfaceError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMulticastSendError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMulticastInternalError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcConnectionNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSyncpointNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSslAltProviderRequired' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMcastPubStatus' field, <br>
 * </p>
 * 
 * <p>About 'mqrcMcastSubStatus' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPreconnExitLoadError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPreconnExitNotFound' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPreconnExitError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCdArrayError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelBlocked' field, <br>
 * </p>
 * 
 * <p>About 'mqrcChannelBlockedWarning' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubscriptionCreate' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubscriptionDelete' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubscriptionChange' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubscriptionRefresh' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInstallationMismatch' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotPrivileged' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPropertiesDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqrcHmsgNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcExitPropsNotSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInstallationMissing' field, <br>
 * </p>
 * 
 * <p>About 'mqrcFastpathNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCipherSpecNotSuiteB' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSuiteBError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCertValPolicyError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcPasswordProtectionError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCspError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCertLabelNotAllowed' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAdminTopicStringError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAmqpNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCcdtUrlError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcQMgrReconnectRequested' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReopenExclInputError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReopenInquireError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReopenSavedContextErr' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReopenTemporaryQError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcAttributeLocked' field, <br>
 * </p>
 * 
 * <p>About 'mqrcCursorNotValid' field, <br>
 * </p>
 * 
 * <p>About 'mqrcEncodingError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStrucIdError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNullPointer' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoConnectionReference' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNoBuffer' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBinaryDataLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcBufferNotAutomatic' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInsufficientBuffer' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInsufficientData' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDataTruncated' field, <br>
 * </p>
 * 
 * <p>About 'mqrcZeroLength' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNegativeLength' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNegativeOffset' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentFormat' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentObjectState' field, <br>
 * </p>
 * 
 * <p>About 'mqrcContextObjectNotValid' field, <br>
 * </p>
 * 
 * <p>About 'mqrcContextOpenError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcStrucLengthError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotConnected' field, <br>
 * </p>
 * 
 * <p>About 'mqrcNotOpen' field, <br>
 * </p>
 * 
 * <p>About 'mqrcDistributionListEmpty' field, <br>
 * </p>
 * 
 * <p>About 'mqrcInconsistentOpenOptions' field, <br>
 * </p>
 * 
 * <p>About 'mqrcWrongVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqrcReferenceError' field, <br>
 * </p>
 * 
 * <p>About 'mqrcXrNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqrcSubJoinNotAlterable' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqhc extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to All Functions
	 * ****************************************************************
	 * * Connection Handles
	 */
	private final Elementary mqhcDefHconn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqhcUnusableHconn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqhcUnassociatedHconn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	
	/**
	 * * String Lengths
	 */
	private final Elementary mqOperatorMessageLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqAbendCodeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqAccountingTokenLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqApplDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqApplIdentityDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqApplNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("28"));
	private final Elementary mqApplOriginDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqApplTagLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("28"));
	private final Elementary mqArmSuffixLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqAttentionIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqAuthInfoConnNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("264"));
	private final Elementary mqAuthInfoDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqAuthInfoNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqAuthInfoOcspUrlLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqAuthenticatorLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqAutoReorgCatalogLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("44"));
	private final Elementary mqAutoReorgTimeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqBatchInterfaceIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqBridgeNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqCancelCodeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqCfStrucDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqCfStrucNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqChannelDateLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqChannelDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqChannelNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqChannelTimeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqChinitServiceParmLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqCicsFileNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqAmqpClientIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqClientIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("23"));
	private final Elementary mqClientUserIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqClusterNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqCommInfoDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqCommInfoNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqConnNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("264"));
	private final Elementary mqConnTagLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqConnectionIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqCorrelIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqCreationDateLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqCreationTimeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqCspPasswordLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqDateLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqDistinguishedNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqDnsGroupNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("18"));
	private final Elementary mqExitDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqExitInfoNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqExitNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqExitPdAreaLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqExitUserAreaLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqFacilityLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqFacilityLikeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqFormatLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqFunctionLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqGroupIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqApplFunctionNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("10"));
	private final Elementary mqInstallationDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqInstallationNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqInstallationPathLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqJaasConfigLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqLdapPasswordLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqLdapBaseDnLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqLdapFieldLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqLdapClassLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqListenerNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqListenerDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqLocalAddressLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqLtermOverrideLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqLuNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqLuwidLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqMaxExitNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqMaxMcaUserIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqMaxLdapMcaUserIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqMaxPropertyNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4095"));
	private final Elementary mqMaxUserIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqMcaJobNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("28"));
	private final Elementary mqMcaNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqMcaUserDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqMcaUserIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqLdapMcaUserIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqMfsMapNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqModeNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqMsgHeaderLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4000"));
	private final Elementary mqMsgIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqMsgTokenLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqNamelistDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqNamelistNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqObjectInstanceIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqObjectNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqPassTicketApplLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqPasswordLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqProcessApplIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqProcessDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqProcessEnvDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqProcessNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqProcessUserDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqProgramNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqPutApplNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("28"));
	private final Elementary mqPutDateLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqPutTimeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqQDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqQMgrDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqQMgrIdentifierLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqQMgrNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqQNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqQsgNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqRemoteSysIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqSecurityIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("40"));
	private final Elementary mqSelectorLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("10240"));
	private final Elementary mqServiceArgsLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("255"));
	private final Elementary mqServiceCommandLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("255"));
	private final Elementary mqServiceDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqServiceNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqServicePathLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("255"));
	private final Elementary mqServiceStepLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqShortConnNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqShortDnameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqSslCipherSpecLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqSslCipherSuiteLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqSslCryptoHardwareLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqSslHandshakeStageLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqSslKeyLibraryLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("44"));
	private final Elementary mqSslKeyMemberLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqSslKeyRepositoryLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqSslPeerNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1024"));
	private final Elementary mqSslShortPeerNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqStartCodeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqStorageClassDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqStorageClassLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqSubIdentityLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqSubPointLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqTcpNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqTimeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqTopicDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqTopicNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqTopicStrLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("10240"));
	private final Elementary mqTotalExitDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("999"));
	private final Elementary mqTotalExitNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("999"));
	private final Elementary mqTpNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqTpipeNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqTranInstanceIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqTransactionIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqTriggerDataLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqTriggerProgramNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqTriggerTermIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqTriggerTransIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqUserIdLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqVersionLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqXcfGroupNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqXcfMemberNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqSmdsNameLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqChlauthDescLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqCustomLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqSuiteBSize = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqCertLabelLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	
	/**
	 * * Completion Codes
	 */
	private final Elementary mqccOk = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqccWarning = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqccFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqccUnknown = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Reason Codes
	 */
	private final Elementary mqrcNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqrcApplFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("900"));
	private final Elementary mqrcApplLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("999"));
	private final Elementary mqrcAliasBaseQTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2001"));
	private final Elementary mqrcAlreadyConnected = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2002"));
	private final Elementary mqrcBackedOut = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2003"));
	private final Elementary mqrcBufferError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2004"));
	private final Elementary mqrcBufferLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2005"));
	private final Elementary mqrcCharAttrLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2006"));
	private final Elementary mqrcCharAttrsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2007"));
	private final Elementary mqrcCharAttrsTooShort = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2008"));
	private final Elementary mqrcConnectionBroken = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2009"));
	private final Elementary mqrcDataLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2010"));
	private final Elementary mqrcDynamicQNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2011"));
	private final Elementary mqrcEnvironmentError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2012"));
	private final Elementary mqrcExpiryError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2013"));
	private final Elementary mqrcFeedbackError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2014"));
	private final Elementary mqrcGetInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2016"));
	private final Elementary mqrcHandleNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2017"));
	private final Elementary mqrcHconnError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2018"));
	private final Elementary mqrcHobjError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2019"));
	private final Elementary mqrcInhibitValueError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2020"));
	private final Elementary mqrcIntAttrCountError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2021"));
	private final Elementary mqrcIntAttrCountTooSmall = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2022"));
	private final Elementary mqrcIntAttrsArrayError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2023"));
	private final Elementary mqrcSyncpointLimitReached = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2024"));
	private final Elementary mqrcMaxConnsLimitReached = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2025"));
	private final Elementary mqrcMdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2026"));
	private final Elementary mqrcMissingReplyToQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2027"));
	private final Elementary mqrcMsgTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2029"));
	private final Elementary mqrcMsgTooBigForQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2030"));
	private final Elementary mqrcMsgTooBigForQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2031"));
	private final Elementary mqrcNoMsgAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2033"));
	private final Elementary mqrcNoMsgUnderCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2034"));
	private final Elementary mqrcNotAuthorized = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2035"));
	private final Elementary mqrcNotOpenForBrowse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2036"));
	private final Elementary mqrcNotOpenForInput = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2037"));
	private final Elementary mqrcNotOpenForInquire = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2038"));
	private final Elementary mqrcNotOpenForOutput = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2039"));
	private final Elementary mqrcNotOpenForSet = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2040"));
	private final Elementary mqrcObjectChanged = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2041"));
	private final Elementary mqrcObjectInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2042"));
	private final Elementary mqrcObjectTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2043"));
	private final Elementary mqrcOdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2044"));
	private final Elementary mqrcOptionNotValidForType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2045"));
	private final Elementary mqrcOptionsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2046"));
	private final Elementary mqrcPersistenceError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2047"));
	private final Elementary mqrcPersistentNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqrcPriorityExceedsMaximum = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2049"));
	private final Elementary mqrcPriorityError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2050"));
	private final Elementary mqrcPutInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2051"));
	private final Elementary mqrcQDeleted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2052"));
	private final Elementary mqrcQFull = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2053"));
	private final Elementary mqrcQNotEmpty = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2055"));
	private final Elementary mqrcQSpaceNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2056"));
	private final Elementary mqrcQTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2057"));
	private final Elementary mqrcQMgrNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2058"));
	private final Elementary mqrcQMgrNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2059"));
	private final Elementary mqrcReportOptionsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2061"));
	private final Elementary mqrcSecondMarkNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2062"));
	private final Elementary mqrcSecurityError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2063"));
	private final Elementary mqrcSelectorCountError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2065"));
	private final Elementary mqrcSelectorLimitExceeded = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2066"));
	private final Elementary mqrcSelectorError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2067"));
	private final Elementary mqrcSelectorNotForType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2068"));
	private final Elementary mqrcSignalOutstanding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2069"));
	private final Elementary mqrcSignalRequestAccepted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2070"));
	private final Elementary mqrcStorageNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2071"));
	private final Elementary mqrcSyncpointNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2072"));
	private final Elementary mqrcTriggerControlError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2075"));
	private final Elementary mqrcTriggerDepthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2076"));
	private final Elementary mqrcTriggerMsgPriorityErr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2077"));
	private final Elementary mqrcTriggerTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2078"));
	private final Elementary mqrcTruncatedMsgAccepted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2079"));
	private final Elementary mqrcTruncatedMsgFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2080"));
	private final Elementary mqrcUnknownAliasBaseQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2082"));
	private final Elementary mqrcUnknownObjectName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2085"));
	private final Elementary mqrcUnknownObjectQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2086"));
	private final Elementary mqrcUnknownRemoteQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2087"));
	private final Elementary mqrcWaitIntervalError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2090"));
	private final Elementary mqrcXmitQTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2091"));
	private final Elementary mqrcXmitQUsageError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2092"));
	private final Elementary mqrcNotOpenForPassAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2093"));
	private final Elementary mqrcNotOpenForPassIdent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2094"));
	private final Elementary mqrcNotOpenForSetAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2095"));
	private final Elementary mqrcNotOpenForSetIdent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2096"));
	private final Elementary mqrcContextHandleError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097"));
	private final Elementary mqrcContextNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2098"));
	private final Elementary mqrcSignal1Error = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2099"));
	private final Elementary mqrcObjectAlreadyExists = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2100"));
	private final Elementary mqrcObjectDamaged = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2101"));
	private final Elementary mqrcResourceProblem = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2102"));
	private final Elementary mqrcAnotherQMgrConnected = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2103"));
	private final Elementary mqrcUnknownReportOption = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2104"));
	private final Elementary mqrcStorageClassError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2105"));
	private final Elementary mqrcCodNotValidForXcfQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2106"));
	private final Elementary mqrcXwaitCanceled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2107"));
	private final Elementary mqrcXwaitError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2108"));
	private final Elementary mqrcSuppressedByExit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2109"));
	private final Elementary mqrcFormatError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2110"));
	private final Elementary mqrcSourceCcsidError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2111"));
	private final Elementary mqrcSourceIntegerEncError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2112"));
	private final Elementary mqrcSourceDecimalEncError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2113"));
	private final Elementary mqrcSourceFloatEncError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2114"));
	private final Elementary mqrcTargetCcsidError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2115"));
	private final Elementary mqrcTargetIntegerEncError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2116"));
	private final Elementary mqrcTargetDecimalEncError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2117"));
	private final Elementary mqrcTargetFloatEncError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2118"));
	private final Elementary mqrcNotConverted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2119"));
	private final Elementary mqrcConvertedMsgTooBig = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2120"));
	private final Elementary mqrcTruncated = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2120"));
	private final Elementary mqrcNoExternalParticipants = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2121"));
	private final Elementary mqrcParticipantNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2122"));
	private final Elementary mqrcOutcomeMixed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2123"));
	private final Elementary mqrcOutcomePending = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2124"));
	private final Elementary mqrcBridgeStarted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2125"));
	private final Elementary mqrcBridgeStopped = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2126"));
	private final Elementary mqrcAdapterStorageShortage = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2127"));
	private final Elementary mqrcUowInProgress = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2128"));
	private final Elementary mqrcAdapterConnLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2129"));
	private final Elementary mqrcAdapterServLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2130"));
	private final Elementary mqrcAdapterDefsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2131"));
	private final Elementary mqrcAdapterDefsLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2132"));
	private final Elementary mqrcAdapterConvLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2133"));
	private final Elementary mqrcBoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2134"));
	private final Elementary mqrcDhError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2135"));
	private final Elementary mqrcMultipleReasons = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2136"));
	private final Elementary mqrcOpenFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2137"));
	private final Elementary mqrcAdapterDiscLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2138"));
	private final Elementary mqrcCnoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2139"));
	private final Elementary mqrcCicsWaitFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2140"));
	private final Elementary mqrcDlhError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2141"));
	private final Elementary mqrcHeaderError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2142"));
	private final Elementary mqrcSourceLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2143"));
	private final Elementary mqrcTargetLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2144"));
	private final Elementary mqrcSourceBufferError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2145"));
	private final Elementary mqrcTargetBufferError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2146"));
	private final Elementary mqrcIncompleteTransaction = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2147"));
	private final Elementary mqrcIihError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2148"));
	private final Elementary mqrcPcfError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2149"));
	private final Elementary mqrcDbcsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2150"));
	private final Elementary mqrcObjectNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2152"));
	private final Elementary mqrcObjectQMgrNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2153"));
	private final Elementary mqrcRecsPresentError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2154"));
	private final Elementary mqrcObjectRecordsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2155"));
	private final Elementary mqrcResponseRecordsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2156"));
	private final Elementary mqrcAsidMismatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2157"));
	private final Elementary mqrcPmoRecordFlagsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2158"));
	private final Elementary mqrcPutMsgRecordsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2159"));
	private final Elementary mqrcConnIdInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2160"));
	private final Elementary mqrcQMgrQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2161"));
	private final Elementary mqrcQMgrStopping = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2162"));
	private final Elementary mqrcDuplicateRecovCoord = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2163"));
	private final Elementary mqrcPmoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2173"));
	private final Elementary mqrcApiExitNotFound = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2182"));
	private final Elementary mqrcApiExitLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2183"));
	private final Elementary mqrcRemoteQNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2184"));
	private final Elementary mqrcInconsistentPersistence = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2185"));
	private final Elementary mqrcGmoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2186"));
	private final Elementary mqrcCicsBridgeRestriction = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2187"));
	private final Elementary mqrcStoppedByClusterExit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2188"));
	private final Elementary mqrcClusterResolutionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2189"));
	private final Elementary mqrcConvertedStringTooBig = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2190"));
	private final Elementary mqrcTmcError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2191"));
	private final Elementary mqrcStorageMediumFull = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2192"));
	private final Elementary mqrcPagesetFull = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2192"));
	private final Elementary mqrcPagesetError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2193"));
	private final Elementary mqrcNameNotValidForType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2194"));
	private final Elementary mqrcUnexpectedError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2195"));
	private final Elementary mqrcUnknownXmitQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2196"));
	private final Elementary mqrcUnknownDefXmitQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2197"));
	private final Elementary mqrcDefXmitQTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2198"));
	private final Elementary mqrcDefXmitQUsageError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2199"));
	private final Elementary mqrcMsgMarkedBrowseCoOp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2200"));
	private final Elementary mqrcNameInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2201"));
	private final Elementary mqrcConnectionQuiescing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2202"));
	private final Elementary mqrcConnectionStopping = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2203"));
	private final Elementary mqrcAdapterNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2204"));
	private final Elementary mqrcMsgIdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2206"));
	private final Elementary mqrcCorrelIdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2207"));
	private final Elementary mqrcFileSystemError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2208"));
	private final Elementary mqrcNoMsgLocked = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2209"));
	private final Elementary mqrcSoapDotnetError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2210"));
	private final Elementary mqrcSoapAxisError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2211"));
	private final Elementary mqrcSoapUrlError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2212"));
	private final Elementary mqrcFileNotAudited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2216"));
	private final Elementary mqrcConnectionNotAuthorized = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2217"));
	private final Elementary mqrcMsgTooBigForChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2218"));
	private final Elementary mqrcCallInProgress = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2219"));
	private final Elementary mqrcRmhError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2220"));
	private final Elementary mqrcQMgrActive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2222"));
	private final Elementary mqrcQMgrNotActive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2223"));
	private final Elementary mqrcQDepthHigh = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2224"));
	private final Elementary mqrcQDepthLow = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2225"));
	private final Elementary mqrcQServiceIntervalHigh = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2226"));
	private final Elementary mqrcQServiceIntervalOk = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2227"));
	private final Elementary mqrcRfhHeaderFieldError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2228"));
	private final Elementary mqrcRasPropertyError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2229"));
	private final Elementary mqrcUnitOfWorkNotStarted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2232"));
	private final Elementary mqrcChannelAutoDefOk = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2233"));
	private final Elementary mqrcChannelAutoDefError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2234"));
	private final Elementary mqrcCfhError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2235"));
	private final Elementary mqrcCfilError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2236"));
	private final Elementary mqrcCfinError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2237"));
	private final Elementary mqrcCfslError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2238"));
	private final Elementary mqrcCfstError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2239"));
	private final Elementary mqrcIncompleteGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2241"));
	private final Elementary mqrcIncompleteMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2242"));
	private final Elementary mqrcInconsistentCcsids = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2243"));
	private final Elementary mqrcInconsistentEncodings = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2244"));
	private final Elementary mqrcInconsistentUow = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2245"));
	private final Elementary mqrcInvalidMsgUnderCursor = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2246"));
	private final Elementary mqrcMatchOptionsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2247"));
	private final Elementary mqrcMdeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2248"));
	private final Elementary mqrcMsgFlagsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2249"));
	private final Elementary mqrcMsgSeqNumberError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2250"));
	private final Elementary mqrcOffsetError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2251"));
	private final Elementary mqrcOriginalLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2252"));
	private final Elementary mqrcSegmentLengthZero = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2253"));
	private final Elementary mqrcUowNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2255"));
	private final Elementary mqrcWrongGmoVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2256"));
	private final Elementary mqrcWrongMdVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2257"));
	private final Elementary mqrcGroupIdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2258"));
	private final Elementary mqrcInconsistentBrowse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2259"));
	private final Elementary mqrcXqhError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2260"));
	private final Elementary mqrcSrcEnvError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2261"));
	private final Elementary mqrcSrcNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2262"));
	private final Elementary mqrcDestEnvError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2263"));
	private final Elementary mqrcDestNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2264"));
	private final Elementary mqrcTmError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2265"));
	private final Elementary mqrcClusterExitError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2266"));
	private final Elementary mqrcClusterExitLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2267"));
	private final Elementary mqrcClusterPutInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2268"));
	private final Elementary mqrcClusterResourceError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2269"));
	private final Elementary mqrcNoDestinationsAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2270"));
	private final Elementary mqrcConnTagInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2271"));
	private final Elementary mqrcPartiallyConverted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2272"));
	private final Elementary mqrcConnectionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2273"));
	private final Elementary mqrcOptionEnvironmentError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2274"));
	private final Elementary mqrcCdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2277"));
	private final Elementary mqrcClientConnError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2278"));
	private final Elementary mqrcChannelStoppedByUser = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2279"));
	private final Elementary mqrcHconfigError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2280"));
	private final Elementary mqrcFunctionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2281"));
	private final Elementary mqrcChannelStarted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2282"));
	private final Elementary mqrcChannelStopped = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2283"));
	private final Elementary mqrcChannelConvError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2284"));
	private final Elementary mqrcServiceNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2285"));
	private final Elementary mqrcInitializationFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2286"));
	private final Elementary mqrcTerminationFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2287"));
	private final Elementary mqrcUnknownQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2288"));
	private final Elementary mqrcServiceError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2289"));
	private final Elementary mqrcQAlreadyExists = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2290"));
	private final Elementary mqrcUserIdNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2291"));
	private final Elementary mqrcUnknownEntity = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2292"));
	private final Elementary mqrcUnknownAuthEntity = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2293"));
	private final Elementary mqrcUnknownRefObject = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2294"));
	private final Elementary mqrcChannelActivated = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2295"));
	private final Elementary mqrcChannelNotActivated = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2296"));
	private final Elementary mqrcUowCanceled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2297"));
	private final Elementary mqrcFunctionNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2298"));
	private final Elementary mqrcSelectorTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2299"));
	private final Elementary mqrcCommandTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2300"));
	private final Elementary mqrcMultipleInstanceError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2301"));
	private final Elementary mqrcSystemItemNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2302"));
	private final Elementary mqrcBagConversionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2303"));
	private final Elementary mqrcSelectorOutOfRange = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2304"));
	private final Elementary mqrcSelectorNotUnique = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2305"));
	private final Elementary mqrcIndexNotPresent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2306"));
	private final Elementary mqrcStringError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2307"));
	private final Elementary mqrcEncodingNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2308"));
	private final Elementary mqrcSelectorNotPresent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2309"));
	private final Elementary mqrcOutSelectorError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2310"));
	private final Elementary mqrcStringTruncated = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2311"));
	private final Elementary mqrcSelectorWrongType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2312"));
	private final Elementary mqrcInconsistentItemType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2313"));
	private final Elementary mqrcIndexError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2314"));
	private final Elementary mqrcSystemBagNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2315"));
	private final Elementary mqrcItemCountError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2316"));
	private final Elementary mqrcFormatNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2317"));
	private final Elementary mqrcSelectorNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2318"));
	private final Elementary mqrcItemValueError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2319"));
	private final Elementary mqrcHbagError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2320"));
	private final Elementary mqrcParameterMissing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2321"));
	private final Elementary mqrcCmdServerNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2322"));
	private final Elementary mqrcStringLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2323"));
	private final Elementary mqrcInquiryCommandError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2324"));
	private final Elementary mqrcNestedBagNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2325"));
	private final Elementary mqrcBagWrongType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2326"));
	private final Elementary mqrcItemTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2327"));
	private final Elementary mqrcSystemBagNotDeletable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2328"));
	private final Elementary mqrcSystemItemNotDeletable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2329"));
	private final Elementary mqrcCodedCharSetIdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2330"));
	private final Elementary mqrcMsgTokenError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2331"));
	private final Elementary mqrcMissingWih = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2332"));
	private final Elementary mqrcWihError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2333"));
	private final Elementary mqrcRfhError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2334"));
	private final Elementary mqrcRfhStringError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2335"));
	private final Elementary mqrcRfhCommandError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2336"));
	private final Elementary mqrcRfhParmError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2337"));
	private final Elementary mqrcRfhDuplicateParm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2338"));
	private final Elementary mqrcRfhParmMissing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2339"));
	private final Elementary mqrcCharConversionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2340"));
	private final Elementary mqrcUcs2ConversionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2341"));
	private final Elementary mqrcDb2NotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2342"));
	private final Elementary mqrcObjectNotUnique = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2343"));
	private final Elementary mqrcConnTagNotReleased = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2344"));
	private final Elementary mqrcCfNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2345"));
	private final Elementary mqrcCfStrucInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2346"));
	private final Elementary mqrcCfStrucListHdrInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2347"));
	private final Elementary mqrcCfStrucAuthFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2348"));
	private final Elementary mqrcCfStrucError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2349"));
	private final Elementary mqrcConnTagNotUsable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2350"));
	private final Elementary mqrcGlobalUowConflict = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2351"));
	private final Elementary mqrcLocalUowConflict = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2352"));
	private final Elementary mqrcHandleInUseForUow = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2353"));
	private final Elementary mqrcUowEnlistmentError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2354"));
	private final Elementary mqrcUowMixNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2355"));
	private final Elementary mqrcWxpError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2356"));
	private final Elementary mqrcCurrentRecordError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2357"));
	private final Elementary mqrcNextOffsetError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2358"));
	private final Elementary mqrcNoRecordAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2359"));
	private final Elementary mqrcObjectLevelIncompatible = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2360"));
	private final Elementary mqrcNextRecordError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2361"));
	private final Elementary mqrcBackoutThresholdReached = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2362"));
	private final Elementary mqrcMsgNotMatched = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2363"));
	private final Elementary mqrcJmsFormatError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2364"));
	private final Elementary mqrcSegmentsNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2365"));
	private final Elementary mqrcWrongCfLevel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2366"));
	private final Elementary mqrcConfigCreateObject = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2367"));
	private final Elementary mqrcConfigChangeObject = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2368"));
	private final Elementary mqrcConfigDeleteObject = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2369"));
	private final Elementary mqrcConfigRefreshObject = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2370"));
	private final Elementary mqrcChannelSslError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2371"));
	private final Elementary mqrcParticipantNotDefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2372"));
	private final Elementary mqrcCfStrucFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2373"));
	private final Elementary mqrcApiExitError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2374"));
	private final Elementary mqrcApiExitInitError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2375"));
	private final Elementary mqrcApiExitTermError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2376"));
	private final Elementary mqrcExitReasonError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2377"));
	private final Elementary mqrcReservedValueError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2378"));
	private final Elementary mqrcNoDataAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2379"));
	private final Elementary mqrcScoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2380"));
	private final Elementary mqrcKeyRepositoryError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2381"));
	private final Elementary mqrcCryptoHardwareError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2382"));
	private final Elementary mqrcAuthInfoRecCountError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2383"));
	private final Elementary mqrcAuthInfoRecError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2384"));
	private final Elementary mqrcAirError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2385"));
	private final Elementary mqrcAuthInfoTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2386"));
	private final Elementary mqrcAuthInfoConnNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2387"));
	private final Elementary mqrcLdapUserNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2388"));
	private final Elementary mqrcLdapUserNameLengthErr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2389"));
	private final Elementary mqrcLdapPasswordError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2390"));
	private final Elementary mqrcSslAlreadyInitialized = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2391"));
	private final Elementary mqrcSslConfigError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2392"));
	private final Elementary mqrcSslInitializationError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2393"));
	private final Elementary mqrcQIndexTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2394"));
	private final Elementary mqrcCfbsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2395"));
	private final Elementary mqrcSslNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2396"));
	private final Elementary mqrcJsseError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2397"));
	private final Elementary mqrcSslPeerNameMismatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2398"));
	private final Elementary mqrcSslPeerNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2399"));
	private final Elementary mqrcUnsupportedCipherSuite = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2400"));
	private final Elementary mqrcSslCertificateRevoked = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2401"));
	private final Elementary mqrcSslCertStoreError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2402"));
	private final Elementary mqrcClientExitLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2406"));
	private final Elementary mqrcClientExitError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2407"));
	private final Elementary mqrcUowCommitted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2408"));
	private final Elementary mqrcSslKeyResetError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2409"));
	private final Elementary mqrcUnknownComponentName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2410"));
	private final Elementary mqrcLoggerStatus = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2411"));
	private final Elementary mqrcCommandMqsc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2412"));
	private final Elementary mqrcCommandPcf = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2413"));
	private final Elementary mqrcCfifError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2414"));
	private final Elementary mqrcCfsfError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2415"));
	private final Elementary mqrcCfgrError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2416"));
	private final Elementary mqrcMsgNotAllowedInGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2417"));
	private final Elementary mqrcFilterOperatorError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2418"));
	private final Elementary mqrcNestedSelectorError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2419"));
	private final Elementary mqrcEphError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2420"));
	private final Elementary mqrcRfhFormatError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2421"));
	private final Elementary mqrcCfbfError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2422"));
	private final Elementary mqrcClientChannelConflict = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2423"));
	private final Elementary mqrcSdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2424"));
	private final Elementary mqrcTopicStringError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2425"));
	private final Elementary mqrcStsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2426"));
	private final Elementary mqrcNoSubscription = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2428"));
	private final Elementary mqrcSubscriptionInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2429"));
	private final Elementary mqrcStatTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2430"));
	private final Elementary mqrcSubUserDataError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2431"));
	private final Elementary mqrcSubAlreadyExists = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2432"));
	private final Elementary mqrcIdentityMismatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2434"));
	private final Elementary mqrcAlterSubError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2435"));
	private final Elementary mqrcDurabilityNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2436"));
	private final Elementary mqrcNoRetainedMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2437"));
	private final Elementary mqrcSroError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2438"));
	private final Elementary mqrcSubNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2440"));
	private final Elementary mqrcObjectStringError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2441"));
	private final Elementary mqrcPropertyNameError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2442"));
	private final Elementary mqrcSegmentationNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2443"));
	private final Elementary mqrcCbdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2444"));
	private final Elementary mqrcCtloError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2445"));
	private final Elementary mqrcNoCallbacksActive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2446"));
	private final Elementary mqrcCallbackNotRegistered = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2448"));
	private final Elementary mqrcOptionsChanged = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2457"));
	private final Elementary mqrcReadAheadMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2458"));
	private final Elementary mqrcSelectorSyntaxError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2459"));
	private final Elementary mqrcHmsgError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2460"));
	private final Elementary mqrcCmhoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2461"));
	private final Elementary mqrcDmhoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2462"));
	private final Elementary mqrcSmpoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2463"));
	private final Elementary mqrcImpoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2464"));
	private final Elementary mqrcPropertyNameTooBig = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2465"));
	private final Elementary mqrcPropValueNotConverted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2466"));
	private final Elementary mqrcPropTypeNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2467"));
	private final Elementary mqrcPropertyValueTooBig = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2469"));
	private final Elementary mqrcPropConvNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2470"));
	private final Elementary mqrcPropertyNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2471"));
	private final Elementary mqrcPropNumberFormatError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2472"));
	private final Elementary mqrcPropertyTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2473"));
	private final Elementary mqrcPropertiesTooBig = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2478"));
	private final Elementary mqrcPutNotRetained = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2479"));
	private final Elementary mqrcAliasTargtypeChanged = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2480"));
	private final Elementary mqrcDmpoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2481"));
	private final Elementary mqrcPdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2482"));
	private final Elementary mqrcCallbackTypeError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2483"));
	private final Elementary mqrcCbdOptionsError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2484"));
	private final Elementary mqrcMaxMsgLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2485"));
	private final Elementary mqrcCallbackRoutineError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2486"));
	private final Elementary mqrcCallbackLinkError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2487"));
	private final Elementary mqrcOperationError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2488"));
	private final Elementary mqrcBmhoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2489"));
	private final Elementary mqrcUnsupportedProperty = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2490"));
	private final Elementary mqrcPropNameNotConverted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2492"));
	private final Elementary mqrcGetEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2494"));
	private final Elementary mqrcModuleNotFound = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2495"));
	private final Elementary mqrcModuleInvalid = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2496"));
	private final Elementary mqrcModuleEntryNotFound = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2497"));
	private final Elementary mqrcMixedContentNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2498"));
	private final Elementary mqrcMsgHandleInUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2499"));
	private final Elementary mqrcHconnAsyncActive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2500"));
	private final Elementary mqrcMhboError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2501"));
	private final Elementary mqrcPublicationFailure = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2502"));
	private final Elementary mqrcSubInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2503"));
	private final Elementary mqrcSelectorAlwaysFalse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2504"));
	private final Elementary mqrcXepoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2507"));
	private final Elementary mqrcDurabilityNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2509"));
	private final Elementary mqrcTopicNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2510"));
	private final Elementary mqrcSublevelNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2512"));
	private final Elementary mqrcPropertyNameLengthErr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2513"));
	private final Elementary mqrcDuplicateGroupSub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2514"));
	private final Elementary mqrcGroupingNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2515"));
	private final Elementary mqrcSelectorInvalidForType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2516"));
	private final Elementary mqrcHobjQuiesced = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2517"));
	private final Elementary mqrcHobjQuiescedNoMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2518"));
	private final Elementary mqrcSelectionStringError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2519"));
	private final Elementary mqrcResObjectStringError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2520"));
	private final Elementary mqrcConnectionSuspended = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2521"));
	private final Elementary mqrcInvalidDestination = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2522"));
	private final Elementary mqrcInvalidSubscription = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2523"));
	private final Elementary mqrcSelectorNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2524"));
	private final Elementary mqrcRetainedMsgQError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2525"));
	private final Elementary mqrcRetainedNotDelivered = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2526"));
	private final Elementary mqrcRfhRestrictedFormatErr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2527"));
	private final Elementary mqrcConnectionStopped = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2528"));
	private final Elementary mqrcAsyncUowConflict = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2529"));
	private final Elementary mqrcAsyncXaConflict = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2530"));
	private final Elementary mqrcPubsubInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2531"));
	private final Elementary mqrcMsgHandleCopyFailure = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2532"));
	private final Elementary mqrcDestClassNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2533"));
	private final Elementary mqrcOperationNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2534"));
	private final Elementary mqrcActionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2535"));
	private final Elementary mqrcChannelNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2537"));
	private final Elementary mqrcHostNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2538"));
	private final Elementary mqrcChannelConfigError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2539"));
	private final Elementary mqrcUnknownChannelName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2540"));
	private final Elementary mqrcLoopingPublication = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2541"));
	private final Elementary mqrcAlreadyJoined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2542"));
	private final Elementary mqrcStandbyQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2543"));
	private final Elementary mqrcReconnecting = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2544"));
	private final Elementary mqrcReconnected = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2545"));
	private final Elementary mqrcReconnectQmidMismatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2546"));
	private final Elementary mqrcReconnectIncompatible = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2547"));
	private final Elementary mqrcReconnectFailed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2548"));
	private final Elementary mqrcCallInterrupted = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2549"));
	private final Elementary mqrcNoSubsMatched = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2550"));
	private final Elementary mqrcSelectionNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2551"));
	private final Elementary mqrcChannelSslWarning = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2552"));
	private final Elementary mqrcOcspUrlError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2553"));
	private final Elementary mqrcContentError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2554"));
	private final Elementary mqrcReconnectQMgrReqd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2555"));
	private final Elementary mqrcReconnectTimedOut = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2556"));
	private final Elementary mqrcPublishExitError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2557"));
	private final Elementary mqrcComminfoError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2558"));
	private final Elementary mqrcDefSyncpointInhibited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2559"));
	private final Elementary mqrcMulticastOnly = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2560"));
	private final Elementary mqrcDataSetNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2561"));
	private final Elementary mqrcGroupingNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2562"));
	private final Elementary mqrcGroupAddressError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2563"));
	private final Elementary mqrcMulticastConfigError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2564"));
	private final Elementary mqrcMulticastInterfaceError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2565"));
	private final Elementary mqrcMulticastSendError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2566"));
	private final Elementary mqrcMulticastInternalError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2567"));
	private final Elementary mqrcConnectionNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2568"));
	private final Elementary mqrcSyncpointNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2569"));
	private final Elementary mqrcSslAltProviderRequired = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2570"));
	private final Elementary mqrcMcastPubStatus = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2571"));
	private final Elementary mqrcMcastSubStatus = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2572"));
	private final Elementary mqrcPreconnExitLoadError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2573"));
	private final Elementary mqrcPreconnExitNotFound = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2574"));
	private final Elementary mqrcPreconnExitError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2575"));
	private final Elementary mqrcCdArrayError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2576"));
	private final Elementary mqrcChannelBlocked = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2577"));
	private final Elementary mqrcChannelBlockedWarning = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2578"));
	private final Elementary mqrcSubscriptionCreate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2579"));
	private final Elementary mqrcSubscriptionDelete = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2580"));
	private final Elementary mqrcSubscriptionChange = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2581"));
	private final Elementary mqrcSubscriptionRefresh = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2582"));
	private final Elementary mqrcInstallationMismatch = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2583"));
	private final Elementary mqrcNotPrivileged = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2584"));
	private final Elementary mqrcPropertiesDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2586"));
	private final Elementary mqrcHmsgNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2587"));
	private final Elementary mqrcExitPropsNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2588"));
	private final Elementary mqrcInstallationMissing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2589"));
	private final Elementary mqrcFastpathNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2590"));
	private final Elementary mqrcCipherSpecNotSuiteB = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2591"));
	private final Elementary mqrcSuiteBError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2592"));
	private final Elementary mqrcCertValPolicyError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2593"));
	private final Elementary mqrcPasswordProtectionError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2594"));
	private final Elementary mqrcCspError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2595"));
	private final Elementary mqrcCertLabelNotAllowed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2596"));
	private final Elementary mqrcAdminTopicStringError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2598"));
	private final Elementary mqrcAmqpNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2599"));
	private final Elementary mqrcCcdtUrlError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2600"));
	private final Elementary mqrcQMgrReconnectRequested = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2601"));
	private final Elementary mqrcReopenExclInputError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6100"));
	private final Elementary mqrcReopenInquireError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6101"));
	private final Elementary mqrcReopenSavedContextErr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6102"));
	private final Elementary mqrcReopenTemporaryQError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6103"));
	private final Elementary mqrcAttributeLocked = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6104"));
	private final Elementary mqrcCursorNotValid = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6105"));
	private final Elementary mqrcEncodingError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6106"));
	private final Elementary mqrcStrucIdError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6107"));
	private final Elementary mqrcNullPointer = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6108"));
	private final Elementary mqrcNoConnectionReference = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6109"));
	private final Elementary mqrcNoBuffer = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6110"));
	private final Elementary mqrcBinaryDataLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6111"));
	private final Elementary mqrcBufferNotAutomatic = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6112"));
	private final Elementary mqrcInsufficientBuffer = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6113"));
	private final Elementary mqrcInsufficientData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6114"));
	private final Elementary mqrcDataTruncated = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6115"));
	private final Elementary mqrcZeroLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6116"));
	private final Elementary mqrcNegativeLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6117"));
	private final Elementary mqrcNegativeOffset = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6118"));
	private final Elementary mqrcInconsistentFormat = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6119"));
	private final Elementary mqrcInconsistentObjectState = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6120"));
	private final Elementary mqrcContextObjectNotValid = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6121"));
	private final Elementary mqrcContextOpenError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6122"));
	private final Elementary mqrcStrucLengthError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6123"));
	private final Elementary mqrcNotConnected = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6124"));
	private final Elementary mqrcNotOpen = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6125"));
	private final Elementary mqrcDistributionListEmpty = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6126"));
	private final Elementary mqrcInconsistentOpenOptions = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6127"));
	private final Elementary mqrcWrongVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6128"));
	private final Elementary mqrcReferenceError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6129"));
	private final Elementary mqrcXrNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6130"));
	private final Elementary mqrcSubJoinNotAlterable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("29440"));
	
	/**
	 * Instantiate a new CmqvMqhc with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqhc(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqhc bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqhc(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqhcDefHconn.
	 * @return the mqhcDefHconn attribute reference
	 */
	public ElementaryRangeReference getMqhcDefHconnReference() {
		return mqhcDefHconn.getReference();
	}

	/**
	 * Getter for mqhcDefHconn attribute.
	 * @return mqhcDefHconn attribute
	 */
	public int getMqhcDefHconn() {
		return mqhcDefHconn.getValue();
	}

	/**
	 * Setter for mqhcDefHconn attribute.
	 * @param mqhcDefHconn the new value of mqhcDefHconn
	 */
	public void setMqhcDefHconn(int mqhcDefHconn) {
		this.mqhcDefHconn.setValue(mqhcDefHconn);
	}
	/**
	 * Gets the reference for attribute mqhcUnusableHconn.
	 * @return the mqhcUnusableHconn attribute reference
	 */
	public ElementaryRangeReference getMqhcUnusableHconnReference() {
		return mqhcUnusableHconn.getReference();
	}

	/**
	 * Getter for mqhcUnusableHconn attribute.
	 * @return mqhcUnusableHconn attribute
	 */
	public int getMqhcUnusableHconn() {
		return mqhcUnusableHconn.getValue();
	}

	/**
	 * Setter for mqhcUnusableHconn attribute.
	 * @param mqhcUnusableHconn the new value of mqhcUnusableHconn
	 */
	public void setMqhcUnusableHconn(int mqhcUnusableHconn) {
		this.mqhcUnusableHconn.setValue(mqhcUnusableHconn);
	}
	/**
	 * Gets the reference for attribute mqhcUnassociatedHconn.
	 * @return the mqhcUnassociatedHconn attribute reference
	 */
	public ElementaryRangeReference getMqhcUnassociatedHconnReference() {
		return mqhcUnassociatedHconn.getReference();
	}

	/**
	 * Getter for mqhcUnassociatedHconn attribute.
	 * @return mqhcUnassociatedHconn attribute
	 */
	public int getMqhcUnassociatedHconn() {
		return mqhcUnassociatedHconn.getValue();
	}

	/**
	 * Setter for mqhcUnassociatedHconn attribute.
	 * @param mqhcUnassociatedHconn the new value of mqhcUnassociatedHconn
	 */
	public void setMqhcUnassociatedHconn(int mqhcUnassociatedHconn) {
		this.mqhcUnassociatedHconn.setValue(mqhcUnassociatedHconn);
	}
	/**
	 * Gets the reference for attribute mqOperatorMessageLength.
	 * @return the mqOperatorMessageLength attribute reference
	 */
	public ElementaryRangeReference getMqOperatorMessageLengthReference() {
		return mqOperatorMessageLength.getReference();
	}

	/**
	 * Getter for mqOperatorMessageLength attribute.
	 * @return mqOperatorMessageLength attribute
	 */
	public int getMqOperatorMessageLength() {
		return mqOperatorMessageLength.getValue();
	}

	/**
	 * Setter for mqOperatorMessageLength attribute.
	 * @param mqOperatorMessageLength the new value of mqOperatorMessageLength
	 */
	public void setMqOperatorMessageLength(int mqOperatorMessageLength) {
		this.mqOperatorMessageLength.setValue(mqOperatorMessageLength);
	}
	/**
	 * Gets the reference for attribute mqAbendCodeLength.
	 * @return the mqAbendCodeLength attribute reference
	 */
	public ElementaryRangeReference getMqAbendCodeLengthReference() {
		return mqAbendCodeLength.getReference();
	}

	/**
	 * Getter for mqAbendCodeLength attribute.
	 * @return mqAbendCodeLength attribute
	 */
	public int getMqAbendCodeLength() {
		return mqAbendCodeLength.getValue();
	}

	/**
	 * Setter for mqAbendCodeLength attribute.
	 * @param mqAbendCodeLength the new value of mqAbendCodeLength
	 */
	public void setMqAbendCodeLength(int mqAbendCodeLength) {
		this.mqAbendCodeLength.setValue(mqAbendCodeLength);
	}
	/**
	 * Gets the reference for attribute mqAccountingTokenLength.
	 * @return the mqAccountingTokenLength attribute reference
	 */
	public ElementaryRangeReference getMqAccountingTokenLengthReference() {
		return mqAccountingTokenLength.getReference();
	}

	/**
	 * Getter for mqAccountingTokenLength attribute.
	 * @return mqAccountingTokenLength attribute
	 */
	public int getMqAccountingTokenLength() {
		return mqAccountingTokenLength.getValue();
	}

	/**
	 * Setter for mqAccountingTokenLength attribute.
	 * @param mqAccountingTokenLength the new value of mqAccountingTokenLength
	 */
	public void setMqAccountingTokenLength(int mqAccountingTokenLength) {
		this.mqAccountingTokenLength.setValue(mqAccountingTokenLength);
	}
	/**
	 * Gets the reference for attribute mqApplDescLength.
	 * @return the mqApplDescLength attribute reference
	 */
	public ElementaryRangeReference getMqApplDescLengthReference() {
		return mqApplDescLength.getReference();
	}

	/**
	 * Getter for mqApplDescLength attribute.
	 * @return mqApplDescLength attribute
	 */
	public int getMqApplDescLength() {
		return mqApplDescLength.getValue();
	}

	/**
	 * Setter for mqApplDescLength attribute.
	 * @param mqApplDescLength the new value of mqApplDescLength
	 */
	public void setMqApplDescLength(int mqApplDescLength) {
		this.mqApplDescLength.setValue(mqApplDescLength);
	}
	/**
	 * Gets the reference for attribute mqApplIdentityDataLength.
	 * @return the mqApplIdentityDataLength attribute reference
	 */
	public ElementaryRangeReference getMqApplIdentityDataLengthReference() {
		return mqApplIdentityDataLength.getReference();
	}

	/**
	 * Getter for mqApplIdentityDataLength attribute.
	 * @return mqApplIdentityDataLength attribute
	 */
	public int getMqApplIdentityDataLength() {
		return mqApplIdentityDataLength.getValue();
	}

	/**
	 * Setter for mqApplIdentityDataLength attribute.
	 * @param mqApplIdentityDataLength the new value of mqApplIdentityDataLength
	 */
	public void setMqApplIdentityDataLength(int mqApplIdentityDataLength) {
		this.mqApplIdentityDataLength.setValue(mqApplIdentityDataLength);
	}
	/**
	 * Gets the reference for attribute mqApplNameLength.
	 * @return the mqApplNameLength attribute reference
	 */
	public ElementaryRangeReference getMqApplNameLengthReference() {
		return mqApplNameLength.getReference();
	}

	/**
	 * Getter for mqApplNameLength attribute.
	 * @return mqApplNameLength attribute
	 */
	public int getMqApplNameLength() {
		return mqApplNameLength.getValue();
	}

	/**
	 * Setter for mqApplNameLength attribute.
	 * @param mqApplNameLength the new value of mqApplNameLength
	 */
	public void setMqApplNameLength(int mqApplNameLength) {
		this.mqApplNameLength.setValue(mqApplNameLength);
	}
	/**
	 * Gets the reference for attribute mqApplOriginDataLength.
	 * @return the mqApplOriginDataLength attribute reference
	 */
	public ElementaryRangeReference getMqApplOriginDataLengthReference() {
		return mqApplOriginDataLength.getReference();
	}

	/**
	 * Getter for mqApplOriginDataLength attribute.
	 * @return mqApplOriginDataLength attribute
	 */
	public int getMqApplOriginDataLength() {
		return mqApplOriginDataLength.getValue();
	}

	/**
	 * Setter for mqApplOriginDataLength attribute.
	 * @param mqApplOriginDataLength the new value of mqApplOriginDataLength
	 */
	public void setMqApplOriginDataLength(int mqApplOriginDataLength) {
		this.mqApplOriginDataLength.setValue(mqApplOriginDataLength);
	}
	/**
	 * Gets the reference for attribute mqApplTagLength.
	 * @return the mqApplTagLength attribute reference
	 */
	public ElementaryRangeReference getMqApplTagLengthReference() {
		return mqApplTagLength.getReference();
	}

	/**
	 * Getter for mqApplTagLength attribute.
	 * @return mqApplTagLength attribute
	 */
	public int getMqApplTagLength() {
		return mqApplTagLength.getValue();
	}

	/**
	 * Setter for mqApplTagLength attribute.
	 * @param mqApplTagLength the new value of mqApplTagLength
	 */
	public void setMqApplTagLength(int mqApplTagLength) {
		this.mqApplTagLength.setValue(mqApplTagLength);
	}
	/**
	 * Gets the reference for attribute mqArmSuffixLength.
	 * @return the mqArmSuffixLength attribute reference
	 */
	public ElementaryRangeReference getMqArmSuffixLengthReference() {
		return mqArmSuffixLength.getReference();
	}

	/**
	 * Getter for mqArmSuffixLength attribute.
	 * @return mqArmSuffixLength attribute
	 */
	public int getMqArmSuffixLength() {
		return mqArmSuffixLength.getValue();
	}

	/**
	 * Setter for mqArmSuffixLength attribute.
	 * @param mqArmSuffixLength the new value of mqArmSuffixLength
	 */
	public void setMqArmSuffixLength(int mqArmSuffixLength) {
		this.mqArmSuffixLength.setValue(mqArmSuffixLength);
	}
	/**
	 * Gets the reference for attribute mqAttentionIdLength.
	 * @return the mqAttentionIdLength attribute reference
	 */
	public ElementaryRangeReference getMqAttentionIdLengthReference() {
		return mqAttentionIdLength.getReference();
	}

	/**
	 * Getter for mqAttentionIdLength attribute.
	 * @return mqAttentionIdLength attribute
	 */
	public int getMqAttentionIdLength() {
		return mqAttentionIdLength.getValue();
	}

	/**
	 * Setter for mqAttentionIdLength attribute.
	 * @param mqAttentionIdLength the new value of mqAttentionIdLength
	 */
	public void setMqAttentionIdLength(int mqAttentionIdLength) {
		this.mqAttentionIdLength.setValue(mqAttentionIdLength);
	}
	/**
	 * Gets the reference for attribute mqAuthInfoConnNameLength.
	 * @return the mqAuthInfoConnNameLength attribute reference
	 */
	public ElementaryRangeReference getMqAuthInfoConnNameLengthReference() {
		return mqAuthInfoConnNameLength.getReference();
	}

	/**
	 * Getter for mqAuthInfoConnNameLength attribute.
	 * @return mqAuthInfoConnNameLength attribute
	 */
	public int getMqAuthInfoConnNameLength() {
		return mqAuthInfoConnNameLength.getValue();
	}

	/**
	 * Setter for mqAuthInfoConnNameLength attribute.
	 * @param mqAuthInfoConnNameLength the new value of mqAuthInfoConnNameLength
	 */
	public void setMqAuthInfoConnNameLength(int mqAuthInfoConnNameLength) {
		this.mqAuthInfoConnNameLength.setValue(mqAuthInfoConnNameLength);
	}
	/**
	 * Gets the reference for attribute mqAuthInfoDescLength.
	 * @return the mqAuthInfoDescLength attribute reference
	 */
	public ElementaryRangeReference getMqAuthInfoDescLengthReference() {
		return mqAuthInfoDescLength.getReference();
	}

	/**
	 * Getter for mqAuthInfoDescLength attribute.
	 * @return mqAuthInfoDescLength attribute
	 */
	public int getMqAuthInfoDescLength() {
		return mqAuthInfoDescLength.getValue();
	}

	/**
	 * Setter for mqAuthInfoDescLength attribute.
	 * @param mqAuthInfoDescLength the new value of mqAuthInfoDescLength
	 */
	public void setMqAuthInfoDescLength(int mqAuthInfoDescLength) {
		this.mqAuthInfoDescLength.setValue(mqAuthInfoDescLength);
	}
	/**
	 * Gets the reference for attribute mqAuthInfoNameLength.
	 * @return the mqAuthInfoNameLength attribute reference
	 */
	public ElementaryRangeReference getMqAuthInfoNameLengthReference() {
		return mqAuthInfoNameLength.getReference();
	}

	/**
	 * Getter for mqAuthInfoNameLength attribute.
	 * @return mqAuthInfoNameLength attribute
	 */
	public int getMqAuthInfoNameLength() {
		return mqAuthInfoNameLength.getValue();
	}

	/**
	 * Setter for mqAuthInfoNameLength attribute.
	 * @param mqAuthInfoNameLength the new value of mqAuthInfoNameLength
	 */
	public void setMqAuthInfoNameLength(int mqAuthInfoNameLength) {
		this.mqAuthInfoNameLength.setValue(mqAuthInfoNameLength);
	}
	/**
	 * Gets the reference for attribute mqAuthInfoOcspUrlLength.
	 * @return the mqAuthInfoOcspUrlLength attribute reference
	 */
	public ElementaryRangeReference getMqAuthInfoOcspUrlLengthReference() {
		return mqAuthInfoOcspUrlLength.getReference();
	}

	/**
	 * Getter for mqAuthInfoOcspUrlLength attribute.
	 * @return mqAuthInfoOcspUrlLength attribute
	 */
	public int getMqAuthInfoOcspUrlLength() {
		return mqAuthInfoOcspUrlLength.getValue();
	}

	/**
	 * Setter for mqAuthInfoOcspUrlLength attribute.
	 * @param mqAuthInfoOcspUrlLength the new value of mqAuthInfoOcspUrlLength
	 */
	public void setMqAuthInfoOcspUrlLength(int mqAuthInfoOcspUrlLength) {
		this.mqAuthInfoOcspUrlLength.setValue(mqAuthInfoOcspUrlLength);
	}
	/**
	 * Gets the reference for attribute mqAuthenticatorLength.
	 * @return the mqAuthenticatorLength attribute reference
	 */
	public ElementaryRangeReference getMqAuthenticatorLengthReference() {
		return mqAuthenticatorLength.getReference();
	}

	/**
	 * Getter for mqAuthenticatorLength attribute.
	 * @return mqAuthenticatorLength attribute
	 */
	public int getMqAuthenticatorLength() {
		return mqAuthenticatorLength.getValue();
	}

	/**
	 * Setter for mqAuthenticatorLength attribute.
	 * @param mqAuthenticatorLength the new value of mqAuthenticatorLength
	 */
	public void setMqAuthenticatorLength(int mqAuthenticatorLength) {
		this.mqAuthenticatorLength.setValue(mqAuthenticatorLength);
	}
	/**
	 * Gets the reference for attribute mqAutoReorgCatalogLength.
	 * @return the mqAutoReorgCatalogLength attribute reference
	 */
	public ElementaryRangeReference getMqAutoReorgCatalogLengthReference() {
		return mqAutoReorgCatalogLength.getReference();
	}

	/**
	 * Getter for mqAutoReorgCatalogLength attribute.
	 * @return mqAutoReorgCatalogLength attribute
	 */
	public int getMqAutoReorgCatalogLength() {
		return mqAutoReorgCatalogLength.getValue();
	}

	/**
	 * Setter for mqAutoReorgCatalogLength attribute.
	 * @param mqAutoReorgCatalogLength the new value of mqAutoReorgCatalogLength
	 */
	public void setMqAutoReorgCatalogLength(int mqAutoReorgCatalogLength) {
		this.mqAutoReorgCatalogLength.setValue(mqAutoReorgCatalogLength);
	}
	/**
	 * Gets the reference for attribute mqAutoReorgTimeLength.
	 * @return the mqAutoReorgTimeLength attribute reference
	 */
	public ElementaryRangeReference getMqAutoReorgTimeLengthReference() {
		return mqAutoReorgTimeLength.getReference();
	}

	/**
	 * Getter for mqAutoReorgTimeLength attribute.
	 * @return mqAutoReorgTimeLength attribute
	 */
	public int getMqAutoReorgTimeLength() {
		return mqAutoReorgTimeLength.getValue();
	}

	/**
	 * Setter for mqAutoReorgTimeLength attribute.
	 * @param mqAutoReorgTimeLength the new value of mqAutoReorgTimeLength
	 */
	public void setMqAutoReorgTimeLength(int mqAutoReorgTimeLength) {
		this.mqAutoReorgTimeLength.setValue(mqAutoReorgTimeLength);
	}
	/**
	 * Gets the reference for attribute mqBatchInterfaceIdLength.
	 * @return the mqBatchInterfaceIdLength attribute reference
	 */
	public ElementaryRangeReference getMqBatchInterfaceIdLengthReference() {
		return mqBatchInterfaceIdLength.getReference();
	}

	/**
	 * Getter for mqBatchInterfaceIdLength attribute.
	 * @return mqBatchInterfaceIdLength attribute
	 */
	public int getMqBatchInterfaceIdLength() {
		return mqBatchInterfaceIdLength.getValue();
	}

	/**
	 * Setter for mqBatchInterfaceIdLength attribute.
	 * @param mqBatchInterfaceIdLength the new value of mqBatchInterfaceIdLength
	 */
	public void setMqBatchInterfaceIdLength(int mqBatchInterfaceIdLength) {
		this.mqBatchInterfaceIdLength.setValue(mqBatchInterfaceIdLength);
	}
	/**
	 * Gets the reference for attribute mqBridgeNameLength.
	 * @return the mqBridgeNameLength attribute reference
	 */
	public ElementaryRangeReference getMqBridgeNameLengthReference() {
		return mqBridgeNameLength.getReference();
	}

	/**
	 * Getter for mqBridgeNameLength attribute.
	 * @return mqBridgeNameLength attribute
	 */
	public int getMqBridgeNameLength() {
		return mqBridgeNameLength.getValue();
	}

	/**
	 * Setter for mqBridgeNameLength attribute.
	 * @param mqBridgeNameLength the new value of mqBridgeNameLength
	 */
	public void setMqBridgeNameLength(int mqBridgeNameLength) {
		this.mqBridgeNameLength.setValue(mqBridgeNameLength);
	}
	/**
	 * Gets the reference for attribute mqCancelCodeLength.
	 * @return the mqCancelCodeLength attribute reference
	 */
	public ElementaryRangeReference getMqCancelCodeLengthReference() {
		return mqCancelCodeLength.getReference();
	}

	/**
	 * Getter for mqCancelCodeLength attribute.
	 * @return mqCancelCodeLength attribute
	 */
	public int getMqCancelCodeLength() {
		return mqCancelCodeLength.getValue();
	}

	/**
	 * Setter for mqCancelCodeLength attribute.
	 * @param mqCancelCodeLength the new value of mqCancelCodeLength
	 */
	public void setMqCancelCodeLength(int mqCancelCodeLength) {
		this.mqCancelCodeLength.setValue(mqCancelCodeLength);
	}
	/**
	 * Gets the reference for attribute mqCfStrucDescLength.
	 * @return the mqCfStrucDescLength attribute reference
	 */
	public ElementaryRangeReference getMqCfStrucDescLengthReference() {
		return mqCfStrucDescLength.getReference();
	}

	/**
	 * Getter for mqCfStrucDescLength attribute.
	 * @return mqCfStrucDescLength attribute
	 */
	public int getMqCfStrucDescLength() {
		return mqCfStrucDescLength.getValue();
	}

	/**
	 * Setter for mqCfStrucDescLength attribute.
	 * @param mqCfStrucDescLength the new value of mqCfStrucDescLength
	 */
	public void setMqCfStrucDescLength(int mqCfStrucDescLength) {
		this.mqCfStrucDescLength.setValue(mqCfStrucDescLength);
	}
	/**
	 * Gets the reference for attribute mqCfStrucNameLength.
	 * @return the mqCfStrucNameLength attribute reference
	 */
	public ElementaryRangeReference getMqCfStrucNameLengthReference() {
		return mqCfStrucNameLength.getReference();
	}

	/**
	 * Getter for mqCfStrucNameLength attribute.
	 * @return mqCfStrucNameLength attribute
	 */
	public int getMqCfStrucNameLength() {
		return mqCfStrucNameLength.getValue();
	}

	/**
	 * Setter for mqCfStrucNameLength attribute.
	 * @param mqCfStrucNameLength the new value of mqCfStrucNameLength
	 */
	public void setMqCfStrucNameLength(int mqCfStrucNameLength) {
		this.mqCfStrucNameLength.setValue(mqCfStrucNameLength);
	}
	/**
	 * Gets the reference for attribute mqChannelDateLength.
	 * @return the mqChannelDateLength attribute reference
	 */
	public ElementaryRangeReference getMqChannelDateLengthReference() {
		return mqChannelDateLength.getReference();
	}

	/**
	 * Getter for mqChannelDateLength attribute.
	 * @return mqChannelDateLength attribute
	 */
	public int getMqChannelDateLength() {
		return mqChannelDateLength.getValue();
	}

	/**
	 * Setter for mqChannelDateLength attribute.
	 * @param mqChannelDateLength the new value of mqChannelDateLength
	 */
	public void setMqChannelDateLength(int mqChannelDateLength) {
		this.mqChannelDateLength.setValue(mqChannelDateLength);
	}
	/**
	 * Gets the reference for attribute mqChannelDescLength.
	 * @return the mqChannelDescLength attribute reference
	 */
	public ElementaryRangeReference getMqChannelDescLengthReference() {
		return mqChannelDescLength.getReference();
	}

	/**
	 * Getter for mqChannelDescLength attribute.
	 * @return mqChannelDescLength attribute
	 */
	public int getMqChannelDescLength() {
		return mqChannelDescLength.getValue();
	}

	/**
	 * Setter for mqChannelDescLength attribute.
	 * @param mqChannelDescLength the new value of mqChannelDescLength
	 */
	public void setMqChannelDescLength(int mqChannelDescLength) {
		this.mqChannelDescLength.setValue(mqChannelDescLength);
	}
	/**
	 * Gets the reference for attribute mqChannelNameLength.
	 * @return the mqChannelNameLength attribute reference
	 */
	public ElementaryRangeReference getMqChannelNameLengthReference() {
		return mqChannelNameLength.getReference();
	}

	/**
	 * Getter for mqChannelNameLength attribute.
	 * @return mqChannelNameLength attribute
	 */
	public int getMqChannelNameLength() {
		return mqChannelNameLength.getValue();
	}

	/**
	 * Setter for mqChannelNameLength attribute.
	 * @param mqChannelNameLength the new value of mqChannelNameLength
	 */
	public void setMqChannelNameLength(int mqChannelNameLength) {
		this.mqChannelNameLength.setValue(mqChannelNameLength);
	}
	/**
	 * Gets the reference for attribute mqChannelTimeLength.
	 * @return the mqChannelTimeLength attribute reference
	 */
	public ElementaryRangeReference getMqChannelTimeLengthReference() {
		return mqChannelTimeLength.getReference();
	}

	/**
	 * Getter for mqChannelTimeLength attribute.
	 * @return mqChannelTimeLength attribute
	 */
	public int getMqChannelTimeLength() {
		return mqChannelTimeLength.getValue();
	}

	/**
	 * Setter for mqChannelTimeLength attribute.
	 * @param mqChannelTimeLength the new value of mqChannelTimeLength
	 */
	public void setMqChannelTimeLength(int mqChannelTimeLength) {
		this.mqChannelTimeLength.setValue(mqChannelTimeLength);
	}
	/**
	 * Gets the reference for attribute mqChinitServiceParmLength.
	 * @return the mqChinitServiceParmLength attribute reference
	 */
	public ElementaryRangeReference getMqChinitServiceParmLengthReference() {
		return mqChinitServiceParmLength.getReference();
	}

	/**
	 * Getter for mqChinitServiceParmLength attribute.
	 * @return mqChinitServiceParmLength attribute
	 */
	public int getMqChinitServiceParmLength() {
		return mqChinitServiceParmLength.getValue();
	}

	/**
	 * Setter for mqChinitServiceParmLength attribute.
	 * @param mqChinitServiceParmLength the new value of mqChinitServiceParmLength
	 */
	public void setMqChinitServiceParmLength(int mqChinitServiceParmLength) {
		this.mqChinitServiceParmLength.setValue(mqChinitServiceParmLength);
	}
	/**
	 * Gets the reference for attribute mqCicsFileNameLength.
	 * @return the mqCicsFileNameLength attribute reference
	 */
	public ElementaryRangeReference getMqCicsFileNameLengthReference() {
		return mqCicsFileNameLength.getReference();
	}

	/**
	 * Getter for mqCicsFileNameLength attribute.
	 * @return mqCicsFileNameLength attribute
	 */
	public int getMqCicsFileNameLength() {
		return mqCicsFileNameLength.getValue();
	}

	/**
	 * Setter for mqCicsFileNameLength attribute.
	 * @param mqCicsFileNameLength the new value of mqCicsFileNameLength
	 */
	public void setMqCicsFileNameLength(int mqCicsFileNameLength) {
		this.mqCicsFileNameLength.setValue(mqCicsFileNameLength);
	}
	/**
	 * Gets the reference for attribute mqAmqpClientIdLength.
	 * @return the mqAmqpClientIdLength attribute reference
	 */
	public ElementaryRangeReference getMqAmqpClientIdLengthReference() {
		return mqAmqpClientIdLength.getReference();
	}

	/**
	 * Getter for mqAmqpClientIdLength attribute.
	 * @return mqAmqpClientIdLength attribute
	 */
	public int getMqAmqpClientIdLength() {
		return mqAmqpClientIdLength.getValue();
	}

	/**
	 * Setter for mqAmqpClientIdLength attribute.
	 * @param mqAmqpClientIdLength the new value of mqAmqpClientIdLength
	 */
	public void setMqAmqpClientIdLength(int mqAmqpClientIdLength) {
		this.mqAmqpClientIdLength.setValue(mqAmqpClientIdLength);
	}
	/**
	 * Gets the reference for attribute mqClientIdLength.
	 * @return the mqClientIdLength attribute reference
	 */
	public ElementaryRangeReference getMqClientIdLengthReference() {
		return mqClientIdLength.getReference();
	}

	/**
	 * Getter for mqClientIdLength attribute.
	 * @return mqClientIdLength attribute
	 */
	public int getMqClientIdLength() {
		return mqClientIdLength.getValue();
	}

	/**
	 * Setter for mqClientIdLength attribute.
	 * @param mqClientIdLength the new value of mqClientIdLength
	 */
	public void setMqClientIdLength(int mqClientIdLength) {
		this.mqClientIdLength.setValue(mqClientIdLength);
	}
	/**
	 * Gets the reference for attribute mqClientUserIdLength.
	 * @return the mqClientUserIdLength attribute reference
	 */
	public ElementaryRangeReference getMqClientUserIdLengthReference() {
		return mqClientUserIdLength.getReference();
	}

	/**
	 * Getter for mqClientUserIdLength attribute.
	 * @return mqClientUserIdLength attribute
	 */
	public int getMqClientUserIdLength() {
		return mqClientUserIdLength.getValue();
	}

	/**
	 * Setter for mqClientUserIdLength attribute.
	 * @param mqClientUserIdLength the new value of mqClientUserIdLength
	 */
	public void setMqClientUserIdLength(int mqClientUserIdLength) {
		this.mqClientUserIdLength.setValue(mqClientUserIdLength);
	}
	/**
	 * Gets the reference for attribute mqClusterNameLength.
	 * @return the mqClusterNameLength attribute reference
	 */
	public ElementaryRangeReference getMqClusterNameLengthReference() {
		return mqClusterNameLength.getReference();
	}

	/**
	 * Getter for mqClusterNameLength attribute.
	 * @return mqClusterNameLength attribute
	 */
	public int getMqClusterNameLength() {
		return mqClusterNameLength.getValue();
	}

	/**
	 * Setter for mqClusterNameLength attribute.
	 * @param mqClusterNameLength the new value of mqClusterNameLength
	 */
	public void setMqClusterNameLength(int mqClusterNameLength) {
		this.mqClusterNameLength.setValue(mqClusterNameLength);
	}
	/**
	 * Gets the reference for attribute mqCommInfoDescLength.
	 * @return the mqCommInfoDescLength attribute reference
	 */
	public ElementaryRangeReference getMqCommInfoDescLengthReference() {
		return mqCommInfoDescLength.getReference();
	}

	/**
	 * Getter for mqCommInfoDescLength attribute.
	 * @return mqCommInfoDescLength attribute
	 */
	public int getMqCommInfoDescLength() {
		return mqCommInfoDescLength.getValue();
	}

	/**
	 * Setter for mqCommInfoDescLength attribute.
	 * @param mqCommInfoDescLength the new value of mqCommInfoDescLength
	 */
	public void setMqCommInfoDescLength(int mqCommInfoDescLength) {
		this.mqCommInfoDescLength.setValue(mqCommInfoDescLength);
	}
	/**
	 * Gets the reference for attribute mqCommInfoNameLength.
	 * @return the mqCommInfoNameLength attribute reference
	 */
	public ElementaryRangeReference getMqCommInfoNameLengthReference() {
		return mqCommInfoNameLength.getReference();
	}

	/**
	 * Getter for mqCommInfoNameLength attribute.
	 * @return mqCommInfoNameLength attribute
	 */
	public int getMqCommInfoNameLength() {
		return mqCommInfoNameLength.getValue();
	}

	/**
	 * Setter for mqCommInfoNameLength attribute.
	 * @param mqCommInfoNameLength the new value of mqCommInfoNameLength
	 */
	public void setMqCommInfoNameLength(int mqCommInfoNameLength) {
		this.mqCommInfoNameLength.setValue(mqCommInfoNameLength);
	}
	/**
	 * Gets the reference for attribute mqConnNameLength.
	 * @return the mqConnNameLength attribute reference
	 */
	public ElementaryRangeReference getMqConnNameLengthReference() {
		return mqConnNameLength.getReference();
	}

	/**
	 * Getter for mqConnNameLength attribute.
	 * @return mqConnNameLength attribute
	 */
	public int getMqConnNameLength() {
		return mqConnNameLength.getValue();
	}

	/**
	 * Setter for mqConnNameLength attribute.
	 * @param mqConnNameLength the new value of mqConnNameLength
	 */
	public void setMqConnNameLength(int mqConnNameLength) {
		this.mqConnNameLength.setValue(mqConnNameLength);
	}
	/**
	 * Gets the reference for attribute mqConnTagLength.
	 * @return the mqConnTagLength attribute reference
	 */
	public ElementaryRangeReference getMqConnTagLengthReference() {
		return mqConnTagLength.getReference();
	}

	/**
	 * Getter for mqConnTagLength attribute.
	 * @return mqConnTagLength attribute
	 */
	public int getMqConnTagLength() {
		return mqConnTagLength.getValue();
	}

	/**
	 * Setter for mqConnTagLength attribute.
	 * @param mqConnTagLength the new value of mqConnTagLength
	 */
	public void setMqConnTagLength(int mqConnTagLength) {
		this.mqConnTagLength.setValue(mqConnTagLength);
	}
	/**
	 * Gets the reference for attribute mqConnectionIdLength.
	 * @return the mqConnectionIdLength attribute reference
	 */
	public ElementaryRangeReference getMqConnectionIdLengthReference() {
		return mqConnectionIdLength.getReference();
	}

	/**
	 * Getter for mqConnectionIdLength attribute.
	 * @return mqConnectionIdLength attribute
	 */
	public int getMqConnectionIdLength() {
		return mqConnectionIdLength.getValue();
	}

	/**
	 * Setter for mqConnectionIdLength attribute.
	 * @param mqConnectionIdLength the new value of mqConnectionIdLength
	 */
	public void setMqConnectionIdLength(int mqConnectionIdLength) {
		this.mqConnectionIdLength.setValue(mqConnectionIdLength);
	}
	/**
	 * Gets the reference for attribute mqCorrelIdLength.
	 * @return the mqCorrelIdLength attribute reference
	 */
	public ElementaryRangeReference getMqCorrelIdLengthReference() {
		return mqCorrelIdLength.getReference();
	}

	/**
	 * Getter for mqCorrelIdLength attribute.
	 * @return mqCorrelIdLength attribute
	 */
	public int getMqCorrelIdLength() {
		return mqCorrelIdLength.getValue();
	}

	/**
	 * Setter for mqCorrelIdLength attribute.
	 * @param mqCorrelIdLength the new value of mqCorrelIdLength
	 */
	public void setMqCorrelIdLength(int mqCorrelIdLength) {
		this.mqCorrelIdLength.setValue(mqCorrelIdLength);
	}
	/**
	 * Gets the reference for attribute mqCreationDateLength.
	 * @return the mqCreationDateLength attribute reference
	 */
	public ElementaryRangeReference getMqCreationDateLengthReference() {
		return mqCreationDateLength.getReference();
	}

	/**
	 * Getter for mqCreationDateLength attribute.
	 * @return mqCreationDateLength attribute
	 */
	public int getMqCreationDateLength() {
		return mqCreationDateLength.getValue();
	}

	/**
	 * Setter for mqCreationDateLength attribute.
	 * @param mqCreationDateLength the new value of mqCreationDateLength
	 */
	public void setMqCreationDateLength(int mqCreationDateLength) {
		this.mqCreationDateLength.setValue(mqCreationDateLength);
	}
	/**
	 * Gets the reference for attribute mqCreationTimeLength.
	 * @return the mqCreationTimeLength attribute reference
	 */
	public ElementaryRangeReference getMqCreationTimeLengthReference() {
		return mqCreationTimeLength.getReference();
	}

	/**
	 * Getter for mqCreationTimeLength attribute.
	 * @return mqCreationTimeLength attribute
	 */
	public int getMqCreationTimeLength() {
		return mqCreationTimeLength.getValue();
	}

	/**
	 * Setter for mqCreationTimeLength attribute.
	 * @param mqCreationTimeLength the new value of mqCreationTimeLength
	 */
	public void setMqCreationTimeLength(int mqCreationTimeLength) {
		this.mqCreationTimeLength.setValue(mqCreationTimeLength);
	}
	/**
	 * Gets the reference for attribute mqCspPasswordLength.
	 * @return the mqCspPasswordLength attribute reference
	 */
	public ElementaryRangeReference getMqCspPasswordLengthReference() {
		return mqCspPasswordLength.getReference();
	}

	/**
	 * Getter for mqCspPasswordLength attribute.
	 * @return mqCspPasswordLength attribute
	 */
	public int getMqCspPasswordLength() {
		return mqCspPasswordLength.getValue();
	}

	/**
	 * Setter for mqCspPasswordLength attribute.
	 * @param mqCspPasswordLength the new value of mqCspPasswordLength
	 */
	public void setMqCspPasswordLength(int mqCspPasswordLength) {
		this.mqCspPasswordLength.setValue(mqCspPasswordLength);
	}
	/**
	 * Gets the reference for attribute mqDateLength.
	 * @return the mqDateLength attribute reference
	 */
	public ElementaryRangeReference getMqDateLengthReference() {
		return mqDateLength.getReference();
	}

	/**
	 * Getter for mqDateLength attribute.
	 * @return mqDateLength attribute
	 */
	public int getMqDateLength() {
		return mqDateLength.getValue();
	}

	/**
	 * Setter for mqDateLength attribute.
	 * @param mqDateLength the new value of mqDateLength
	 */
	public void setMqDateLength(int mqDateLength) {
		this.mqDateLength.setValue(mqDateLength);
	}
	/**
	 * Gets the reference for attribute mqDistinguishedNameLength.
	 * @return the mqDistinguishedNameLength attribute reference
	 */
	public ElementaryRangeReference getMqDistinguishedNameLengthReference() {
		return mqDistinguishedNameLength.getReference();
	}

	/**
	 * Getter for mqDistinguishedNameLength attribute.
	 * @return mqDistinguishedNameLength attribute
	 */
	public int getMqDistinguishedNameLength() {
		return mqDistinguishedNameLength.getValue();
	}

	/**
	 * Setter for mqDistinguishedNameLength attribute.
	 * @param mqDistinguishedNameLength the new value of mqDistinguishedNameLength
	 */
	public void setMqDistinguishedNameLength(int mqDistinguishedNameLength) {
		this.mqDistinguishedNameLength.setValue(mqDistinguishedNameLength);
	}
	/**
	 * Gets the reference for attribute mqDnsGroupNameLength.
	 * @return the mqDnsGroupNameLength attribute reference
	 */
	public ElementaryRangeReference getMqDnsGroupNameLengthReference() {
		return mqDnsGroupNameLength.getReference();
	}

	/**
	 * Getter for mqDnsGroupNameLength attribute.
	 * @return mqDnsGroupNameLength attribute
	 */
	public int getMqDnsGroupNameLength() {
		return mqDnsGroupNameLength.getValue();
	}

	/**
	 * Setter for mqDnsGroupNameLength attribute.
	 * @param mqDnsGroupNameLength the new value of mqDnsGroupNameLength
	 */
	public void setMqDnsGroupNameLength(int mqDnsGroupNameLength) {
		this.mqDnsGroupNameLength.setValue(mqDnsGroupNameLength);
	}
	/**
	 * Gets the reference for attribute mqExitDataLength.
	 * @return the mqExitDataLength attribute reference
	 */
	public ElementaryRangeReference getMqExitDataLengthReference() {
		return mqExitDataLength.getReference();
	}

	/**
	 * Getter for mqExitDataLength attribute.
	 * @return mqExitDataLength attribute
	 */
	public int getMqExitDataLength() {
		return mqExitDataLength.getValue();
	}

	/**
	 * Setter for mqExitDataLength attribute.
	 * @param mqExitDataLength the new value of mqExitDataLength
	 */
	public void setMqExitDataLength(int mqExitDataLength) {
		this.mqExitDataLength.setValue(mqExitDataLength);
	}
	/**
	 * Gets the reference for attribute mqExitInfoNameLength.
	 * @return the mqExitInfoNameLength attribute reference
	 */
	public ElementaryRangeReference getMqExitInfoNameLengthReference() {
		return mqExitInfoNameLength.getReference();
	}

	/**
	 * Getter for mqExitInfoNameLength attribute.
	 * @return mqExitInfoNameLength attribute
	 */
	public int getMqExitInfoNameLength() {
		return mqExitInfoNameLength.getValue();
	}

	/**
	 * Setter for mqExitInfoNameLength attribute.
	 * @param mqExitInfoNameLength the new value of mqExitInfoNameLength
	 */
	public void setMqExitInfoNameLength(int mqExitInfoNameLength) {
		this.mqExitInfoNameLength.setValue(mqExitInfoNameLength);
	}
	/**
	 * Gets the reference for attribute mqExitNameLength.
	 * @return the mqExitNameLength attribute reference
	 */
	public ElementaryRangeReference getMqExitNameLengthReference() {
		return mqExitNameLength.getReference();
	}

	/**
	 * Getter for mqExitNameLength attribute.
	 * @return mqExitNameLength attribute
	 */
	public int getMqExitNameLength() {
		return mqExitNameLength.getValue();
	}

	/**
	 * Setter for mqExitNameLength attribute.
	 * @param mqExitNameLength the new value of mqExitNameLength
	 */
	public void setMqExitNameLength(int mqExitNameLength) {
		this.mqExitNameLength.setValue(mqExitNameLength);
	}
	/**
	 * Gets the reference for attribute mqExitPdAreaLength.
	 * @return the mqExitPdAreaLength attribute reference
	 */
	public ElementaryRangeReference getMqExitPdAreaLengthReference() {
		return mqExitPdAreaLength.getReference();
	}

	/**
	 * Getter for mqExitPdAreaLength attribute.
	 * @return mqExitPdAreaLength attribute
	 */
	public int getMqExitPdAreaLength() {
		return mqExitPdAreaLength.getValue();
	}

	/**
	 * Setter for mqExitPdAreaLength attribute.
	 * @param mqExitPdAreaLength the new value of mqExitPdAreaLength
	 */
	public void setMqExitPdAreaLength(int mqExitPdAreaLength) {
		this.mqExitPdAreaLength.setValue(mqExitPdAreaLength);
	}
	/**
	 * Gets the reference for attribute mqExitUserAreaLength.
	 * @return the mqExitUserAreaLength attribute reference
	 */
	public ElementaryRangeReference getMqExitUserAreaLengthReference() {
		return mqExitUserAreaLength.getReference();
	}

	/**
	 * Getter for mqExitUserAreaLength attribute.
	 * @return mqExitUserAreaLength attribute
	 */
	public int getMqExitUserAreaLength() {
		return mqExitUserAreaLength.getValue();
	}

	/**
	 * Setter for mqExitUserAreaLength attribute.
	 * @param mqExitUserAreaLength the new value of mqExitUserAreaLength
	 */
	public void setMqExitUserAreaLength(int mqExitUserAreaLength) {
		this.mqExitUserAreaLength.setValue(mqExitUserAreaLength);
	}
	/**
	 * Gets the reference for attribute mqFacilityLength.
	 * @return the mqFacilityLength attribute reference
	 */
	public ElementaryRangeReference getMqFacilityLengthReference() {
		return mqFacilityLength.getReference();
	}

	/**
	 * Getter for mqFacilityLength attribute.
	 * @return mqFacilityLength attribute
	 */
	public int getMqFacilityLength() {
		return mqFacilityLength.getValue();
	}

	/**
	 * Setter for mqFacilityLength attribute.
	 * @param mqFacilityLength the new value of mqFacilityLength
	 */
	public void setMqFacilityLength(int mqFacilityLength) {
		this.mqFacilityLength.setValue(mqFacilityLength);
	}
	/**
	 * Gets the reference for attribute mqFacilityLikeLength.
	 * @return the mqFacilityLikeLength attribute reference
	 */
	public ElementaryRangeReference getMqFacilityLikeLengthReference() {
		return mqFacilityLikeLength.getReference();
	}

	/**
	 * Getter for mqFacilityLikeLength attribute.
	 * @return mqFacilityLikeLength attribute
	 */
	public int getMqFacilityLikeLength() {
		return mqFacilityLikeLength.getValue();
	}

	/**
	 * Setter for mqFacilityLikeLength attribute.
	 * @param mqFacilityLikeLength the new value of mqFacilityLikeLength
	 */
	public void setMqFacilityLikeLength(int mqFacilityLikeLength) {
		this.mqFacilityLikeLength.setValue(mqFacilityLikeLength);
	}
	/**
	 * Gets the reference for attribute mqFormatLength.
	 * @return the mqFormatLength attribute reference
	 */
	public ElementaryRangeReference getMqFormatLengthReference() {
		return mqFormatLength.getReference();
	}

	/**
	 * Getter for mqFormatLength attribute.
	 * @return mqFormatLength attribute
	 */
	public int getMqFormatLength() {
		return mqFormatLength.getValue();
	}

	/**
	 * Setter for mqFormatLength attribute.
	 * @param mqFormatLength the new value of mqFormatLength
	 */
	public void setMqFormatLength(int mqFormatLength) {
		this.mqFormatLength.setValue(mqFormatLength);
	}
	/**
	 * Gets the reference for attribute mqFunctionLength.
	 * @return the mqFunctionLength attribute reference
	 */
	public ElementaryRangeReference getMqFunctionLengthReference() {
		return mqFunctionLength.getReference();
	}

	/**
	 * Getter for mqFunctionLength attribute.
	 * @return mqFunctionLength attribute
	 */
	public int getMqFunctionLength() {
		return mqFunctionLength.getValue();
	}

	/**
	 * Setter for mqFunctionLength attribute.
	 * @param mqFunctionLength the new value of mqFunctionLength
	 */
	public void setMqFunctionLength(int mqFunctionLength) {
		this.mqFunctionLength.setValue(mqFunctionLength);
	}
	/**
	 * Gets the reference for attribute mqGroupIdLength.
	 * @return the mqGroupIdLength attribute reference
	 */
	public ElementaryRangeReference getMqGroupIdLengthReference() {
		return mqGroupIdLength.getReference();
	}

	/**
	 * Getter for mqGroupIdLength attribute.
	 * @return mqGroupIdLength attribute
	 */
	public int getMqGroupIdLength() {
		return mqGroupIdLength.getValue();
	}

	/**
	 * Setter for mqGroupIdLength attribute.
	 * @param mqGroupIdLength the new value of mqGroupIdLength
	 */
	public void setMqGroupIdLength(int mqGroupIdLength) {
		this.mqGroupIdLength.setValue(mqGroupIdLength);
	}
	/**
	 * Gets the reference for attribute mqApplFunctionNameLength.
	 * @return the mqApplFunctionNameLength attribute reference
	 */
	public ElementaryRangeReference getMqApplFunctionNameLengthReference() {
		return mqApplFunctionNameLength.getReference();
	}

	/**
	 * Getter for mqApplFunctionNameLength attribute.
	 * @return mqApplFunctionNameLength attribute
	 */
	public int getMqApplFunctionNameLength() {
		return mqApplFunctionNameLength.getValue();
	}

	/**
	 * Setter for mqApplFunctionNameLength attribute.
	 * @param mqApplFunctionNameLength the new value of mqApplFunctionNameLength
	 */
	public void setMqApplFunctionNameLength(int mqApplFunctionNameLength) {
		this.mqApplFunctionNameLength.setValue(mqApplFunctionNameLength);
	}
	/**
	 * Gets the reference for attribute mqInstallationDescLength.
	 * @return the mqInstallationDescLength attribute reference
	 */
	public ElementaryRangeReference getMqInstallationDescLengthReference() {
		return mqInstallationDescLength.getReference();
	}

	/**
	 * Getter for mqInstallationDescLength attribute.
	 * @return mqInstallationDescLength attribute
	 */
	public int getMqInstallationDescLength() {
		return mqInstallationDescLength.getValue();
	}

	/**
	 * Setter for mqInstallationDescLength attribute.
	 * @param mqInstallationDescLength the new value of mqInstallationDescLength
	 */
	public void setMqInstallationDescLength(int mqInstallationDescLength) {
		this.mqInstallationDescLength.setValue(mqInstallationDescLength);
	}
	/**
	 * Gets the reference for attribute mqInstallationNameLength.
	 * @return the mqInstallationNameLength attribute reference
	 */
	public ElementaryRangeReference getMqInstallationNameLengthReference() {
		return mqInstallationNameLength.getReference();
	}

	/**
	 * Getter for mqInstallationNameLength attribute.
	 * @return mqInstallationNameLength attribute
	 */
	public int getMqInstallationNameLength() {
		return mqInstallationNameLength.getValue();
	}

	/**
	 * Setter for mqInstallationNameLength attribute.
	 * @param mqInstallationNameLength the new value of mqInstallationNameLength
	 */
	public void setMqInstallationNameLength(int mqInstallationNameLength) {
		this.mqInstallationNameLength.setValue(mqInstallationNameLength);
	}
	/**
	 * Gets the reference for attribute mqInstallationPathLength.
	 * @return the mqInstallationPathLength attribute reference
	 */
	public ElementaryRangeReference getMqInstallationPathLengthReference() {
		return mqInstallationPathLength.getReference();
	}

	/**
	 * Getter for mqInstallationPathLength attribute.
	 * @return mqInstallationPathLength attribute
	 */
	public int getMqInstallationPathLength() {
		return mqInstallationPathLength.getValue();
	}

	/**
	 * Setter for mqInstallationPathLength attribute.
	 * @param mqInstallationPathLength the new value of mqInstallationPathLength
	 */
	public void setMqInstallationPathLength(int mqInstallationPathLength) {
		this.mqInstallationPathLength.setValue(mqInstallationPathLength);
	}
	/**
	 * Gets the reference for attribute mqJaasConfigLength.
	 * @return the mqJaasConfigLength attribute reference
	 */
	public ElementaryRangeReference getMqJaasConfigLengthReference() {
		return mqJaasConfigLength.getReference();
	}

	/**
	 * Getter for mqJaasConfigLength attribute.
	 * @return mqJaasConfigLength attribute
	 */
	public int getMqJaasConfigLength() {
		return mqJaasConfigLength.getValue();
	}

	/**
	 * Setter for mqJaasConfigLength attribute.
	 * @param mqJaasConfigLength the new value of mqJaasConfigLength
	 */
	public void setMqJaasConfigLength(int mqJaasConfigLength) {
		this.mqJaasConfigLength.setValue(mqJaasConfigLength);
	}
	/**
	 * Gets the reference for attribute mqLdapPasswordLength.
	 * @return the mqLdapPasswordLength attribute reference
	 */
	public ElementaryRangeReference getMqLdapPasswordLengthReference() {
		return mqLdapPasswordLength.getReference();
	}

	/**
	 * Getter for mqLdapPasswordLength attribute.
	 * @return mqLdapPasswordLength attribute
	 */
	public int getMqLdapPasswordLength() {
		return mqLdapPasswordLength.getValue();
	}

	/**
	 * Setter for mqLdapPasswordLength attribute.
	 * @param mqLdapPasswordLength the new value of mqLdapPasswordLength
	 */
	public void setMqLdapPasswordLength(int mqLdapPasswordLength) {
		this.mqLdapPasswordLength.setValue(mqLdapPasswordLength);
	}
	/**
	 * Gets the reference for attribute mqLdapBaseDnLength.
	 * @return the mqLdapBaseDnLength attribute reference
	 */
	public ElementaryRangeReference getMqLdapBaseDnLengthReference() {
		return mqLdapBaseDnLength.getReference();
	}

	/**
	 * Getter for mqLdapBaseDnLength attribute.
	 * @return mqLdapBaseDnLength attribute
	 */
	public int getMqLdapBaseDnLength() {
		return mqLdapBaseDnLength.getValue();
	}

	/**
	 * Setter for mqLdapBaseDnLength attribute.
	 * @param mqLdapBaseDnLength the new value of mqLdapBaseDnLength
	 */
	public void setMqLdapBaseDnLength(int mqLdapBaseDnLength) {
		this.mqLdapBaseDnLength.setValue(mqLdapBaseDnLength);
	}
	/**
	 * Gets the reference for attribute mqLdapFieldLength.
	 * @return the mqLdapFieldLength attribute reference
	 */
	public ElementaryRangeReference getMqLdapFieldLengthReference() {
		return mqLdapFieldLength.getReference();
	}

	/**
	 * Getter for mqLdapFieldLength attribute.
	 * @return mqLdapFieldLength attribute
	 */
	public int getMqLdapFieldLength() {
		return mqLdapFieldLength.getValue();
	}

	/**
	 * Setter for mqLdapFieldLength attribute.
	 * @param mqLdapFieldLength the new value of mqLdapFieldLength
	 */
	public void setMqLdapFieldLength(int mqLdapFieldLength) {
		this.mqLdapFieldLength.setValue(mqLdapFieldLength);
	}
	/**
	 * Gets the reference for attribute mqLdapClassLength.
	 * @return the mqLdapClassLength attribute reference
	 */
	public ElementaryRangeReference getMqLdapClassLengthReference() {
		return mqLdapClassLength.getReference();
	}

	/**
	 * Getter for mqLdapClassLength attribute.
	 * @return mqLdapClassLength attribute
	 */
	public int getMqLdapClassLength() {
		return mqLdapClassLength.getValue();
	}

	/**
	 * Setter for mqLdapClassLength attribute.
	 * @param mqLdapClassLength the new value of mqLdapClassLength
	 */
	public void setMqLdapClassLength(int mqLdapClassLength) {
		this.mqLdapClassLength.setValue(mqLdapClassLength);
	}
	/**
	 * Gets the reference for attribute mqListenerNameLength.
	 * @return the mqListenerNameLength attribute reference
	 */
	public ElementaryRangeReference getMqListenerNameLengthReference() {
		return mqListenerNameLength.getReference();
	}

	/**
	 * Getter for mqListenerNameLength attribute.
	 * @return mqListenerNameLength attribute
	 */
	public int getMqListenerNameLength() {
		return mqListenerNameLength.getValue();
	}

	/**
	 * Setter for mqListenerNameLength attribute.
	 * @param mqListenerNameLength the new value of mqListenerNameLength
	 */
	public void setMqListenerNameLength(int mqListenerNameLength) {
		this.mqListenerNameLength.setValue(mqListenerNameLength);
	}
	/**
	 * Gets the reference for attribute mqListenerDescLength.
	 * @return the mqListenerDescLength attribute reference
	 */
	public ElementaryRangeReference getMqListenerDescLengthReference() {
		return mqListenerDescLength.getReference();
	}

	/**
	 * Getter for mqListenerDescLength attribute.
	 * @return mqListenerDescLength attribute
	 */
	public int getMqListenerDescLength() {
		return mqListenerDescLength.getValue();
	}

	/**
	 * Setter for mqListenerDescLength attribute.
	 * @param mqListenerDescLength the new value of mqListenerDescLength
	 */
	public void setMqListenerDescLength(int mqListenerDescLength) {
		this.mqListenerDescLength.setValue(mqListenerDescLength);
	}
	/**
	 * Gets the reference for attribute mqLocalAddressLength.
	 * @return the mqLocalAddressLength attribute reference
	 */
	public ElementaryRangeReference getMqLocalAddressLengthReference() {
		return mqLocalAddressLength.getReference();
	}

	/**
	 * Getter for mqLocalAddressLength attribute.
	 * @return mqLocalAddressLength attribute
	 */
	public int getMqLocalAddressLength() {
		return mqLocalAddressLength.getValue();
	}

	/**
	 * Setter for mqLocalAddressLength attribute.
	 * @param mqLocalAddressLength the new value of mqLocalAddressLength
	 */
	public void setMqLocalAddressLength(int mqLocalAddressLength) {
		this.mqLocalAddressLength.setValue(mqLocalAddressLength);
	}
	/**
	 * Gets the reference for attribute mqLtermOverrideLength.
	 * @return the mqLtermOverrideLength attribute reference
	 */
	public ElementaryRangeReference getMqLtermOverrideLengthReference() {
		return mqLtermOverrideLength.getReference();
	}

	/**
	 * Getter for mqLtermOverrideLength attribute.
	 * @return mqLtermOverrideLength attribute
	 */
	public int getMqLtermOverrideLength() {
		return mqLtermOverrideLength.getValue();
	}

	/**
	 * Setter for mqLtermOverrideLength attribute.
	 * @param mqLtermOverrideLength the new value of mqLtermOverrideLength
	 */
	public void setMqLtermOverrideLength(int mqLtermOverrideLength) {
		this.mqLtermOverrideLength.setValue(mqLtermOverrideLength);
	}
	/**
	 * Gets the reference for attribute mqLuNameLength.
	 * @return the mqLuNameLength attribute reference
	 */
	public ElementaryRangeReference getMqLuNameLengthReference() {
		return mqLuNameLength.getReference();
	}

	/**
	 * Getter for mqLuNameLength attribute.
	 * @return mqLuNameLength attribute
	 */
	public int getMqLuNameLength() {
		return mqLuNameLength.getValue();
	}

	/**
	 * Setter for mqLuNameLength attribute.
	 * @param mqLuNameLength the new value of mqLuNameLength
	 */
	public void setMqLuNameLength(int mqLuNameLength) {
		this.mqLuNameLength.setValue(mqLuNameLength);
	}
	/**
	 * Gets the reference for attribute mqLuwidLength.
	 * @return the mqLuwidLength attribute reference
	 */
	public ElementaryRangeReference getMqLuwidLengthReference() {
		return mqLuwidLength.getReference();
	}

	/**
	 * Getter for mqLuwidLength attribute.
	 * @return mqLuwidLength attribute
	 */
	public int getMqLuwidLength() {
		return mqLuwidLength.getValue();
	}

	/**
	 * Setter for mqLuwidLength attribute.
	 * @param mqLuwidLength the new value of mqLuwidLength
	 */
	public void setMqLuwidLength(int mqLuwidLength) {
		this.mqLuwidLength.setValue(mqLuwidLength);
	}
	/**
	 * Gets the reference for attribute mqMaxExitNameLength.
	 * @return the mqMaxExitNameLength attribute reference
	 */
	public ElementaryRangeReference getMqMaxExitNameLengthReference() {
		return mqMaxExitNameLength.getReference();
	}

	/**
	 * Getter for mqMaxExitNameLength attribute.
	 * @return mqMaxExitNameLength attribute
	 */
	public int getMqMaxExitNameLength() {
		return mqMaxExitNameLength.getValue();
	}

	/**
	 * Setter for mqMaxExitNameLength attribute.
	 * @param mqMaxExitNameLength the new value of mqMaxExitNameLength
	 */
	public void setMqMaxExitNameLength(int mqMaxExitNameLength) {
		this.mqMaxExitNameLength.setValue(mqMaxExitNameLength);
	}
	/**
	 * Gets the reference for attribute mqMaxMcaUserIdLength.
	 * @return the mqMaxMcaUserIdLength attribute reference
	 */
	public ElementaryRangeReference getMqMaxMcaUserIdLengthReference() {
		return mqMaxMcaUserIdLength.getReference();
	}

	/**
	 * Getter for mqMaxMcaUserIdLength attribute.
	 * @return mqMaxMcaUserIdLength attribute
	 */
	public int getMqMaxMcaUserIdLength() {
		return mqMaxMcaUserIdLength.getValue();
	}

	/**
	 * Setter for mqMaxMcaUserIdLength attribute.
	 * @param mqMaxMcaUserIdLength the new value of mqMaxMcaUserIdLength
	 */
	public void setMqMaxMcaUserIdLength(int mqMaxMcaUserIdLength) {
		this.mqMaxMcaUserIdLength.setValue(mqMaxMcaUserIdLength);
	}
	/**
	 * Gets the reference for attribute mqMaxLdapMcaUserIdLength.
	 * @return the mqMaxLdapMcaUserIdLength attribute reference
	 */
	public ElementaryRangeReference getMqMaxLdapMcaUserIdLengthReference() {
		return mqMaxLdapMcaUserIdLength.getReference();
	}

	/**
	 * Getter for mqMaxLdapMcaUserIdLength attribute.
	 * @return mqMaxLdapMcaUserIdLength attribute
	 */
	public int getMqMaxLdapMcaUserIdLength() {
		return mqMaxLdapMcaUserIdLength.getValue();
	}

	/**
	 * Setter for mqMaxLdapMcaUserIdLength attribute.
	 * @param mqMaxLdapMcaUserIdLength the new value of mqMaxLdapMcaUserIdLength
	 */
	public void setMqMaxLdapMcaUserIdLength(int mqMaxLdapMcaUserIdLength) {
		this.mqMaxLdapMcaUserIdLength.setValue(mqMaxLdapMcaUserIdLength);
	}
	/**
	 * Gets the reference for attribute mqMaxPropertyNameLength.
	 * @return the mqMaxPropertyNameLength attribute reference
	 */
	public ElementaryRangeReference getMqMaxPropertyNameLengthReference() {
		return mqMaxPropertyNameLength.getReference();
	}

	/**
	 * Getter for mqMaxPropertyNameLength attribute.
	 * @return mqMaxPropertyNameLength attribute
	 */
	public int getMqMaxPropertyNameLength() {
		return mqMaxPropertyNameLength.getValue();
	}

	/**
	 * Setter for mqMaxPropertyNameLength attribute.
	 * @param mqMaxPropertyNameLength the new value of mqMaxPropertyNameLength
	 */
	public void setMqMaxPropertyNameLength(int mqMaxPropertyNameLength) {
		this.mqMaxPropertyNameLength.setValue(mqMaxPropertyNameLength);
	}
	/**
	 * Gets the reference for attribute mqMaxUserIdLength.
	 * @return the mqMaxUserIdLength attribute reference
	 */
	public ElementaryRangeReference getMqMaxUserIdLengthReference() {
		return mqMaxUserIdLength.getReference();
	}

	/**
	 * Getter for mqMaxUserIdLength attribute.
	 * @return mqMaxUserIdLength attribute
	 */
	public int getMqMaxUserIdLength() {
		return mqMaxUserIdLength.getValue();
	}

	/**
	 * Setter for mqMaxUserIdLength attribute.
	 * @param mqMaxUserIdLength the new value of mqMaxUserIdLength
	 */
	public void setMqMaxUserIdLength(int mqMaxUserIdLength) {
		this.mqMaxUserIdLength.setValue(mqMaxUserIdLength);
	}
	/**
	 * Gets the reference for attribute mqMcaJobNameLength.
	 * @return the mqMcaJobNameLength attribute reference
	 */
	public ElementaryRangeReference getMqMcaJobNameLengthReference() {
		return mqMcaJobNameLength.getReference();
	}

	/**
	 * Getter for mqMcaJobNameLength attribute.
	 * @return mqMcaJobNameLength attribute
	 */
	public int getMqMcaJobNameLength() {
		return mqMcaJobNameLength.getValue();
	}

	/**
	 * Setter for mqMcaJobNameLength attribute.
	 * @param mqMcaJobNameLength the new value of mqMcaJobNameLength
	 */
	public void setMqMcaJobNameLength(int mqMcaJobNameLength) {
		this.mqMcaJobNameLength.setValue(mqMcaJobNameLength);
	}
	/**
	 * Gets the reference for attribute mqMcaNameLength.
	 * @return the mqMcaNameLength attribute reference
	 */
	public ElementaryRangeReference getMqMcaNameLengthReference() {
		return mqMcaNameLength.getReference();
	}

	/**
	 * Getter for mqMcaNameLength attribute.
	 * @return mqMcaNameLength attribute
	 */
	public int getMqMcaNameLength() {
		return mqMcaNameLength.getValue();
	}

	/**
	 * Setter for mqMcaNameLength attribute.
	 * @param mqMcaNameLength the new value of mqMcaNameLength
	 */
	public void setMqMcaNameLength(int mqMcaNameLength) {
		this.mqMcaNameLength.setValue(mqMcaNameLength);
	}
	/**
	 * Gets the reference for attribute mqMcaUserDataLength.
	 * @return the mqMcaUserDataLength attribute reference
	 */
	public ElementaryRangeReference getMqMcaUserDataLengthReference() {
		return mqMcaUserDataLength.getReference();
	}

	/**
	 * Getter for mqMcaUserDataLength attribute.
	 * @return mqMcaUserDataLength attribute
	 */
	public int getMqMcaUserDataLength() {
		return mqMcaUserDataLength.getValue();
	}

	/**
	 * Setter for mqMcaUserDataLength attribute.
	 * @param mqMcaUserDataLength the new value of mqMcaUserDataLength
	 */
	public void setMqMcaUserDataLength(int mqMcaUserDataLength) {
		this.mqMcaUserDataLength.setValue(mqMcaUserDataLength);
	}
	/**
	 * Gets the reference for attribute mqMcaUserIdLength.
	 * @return the mqMcaUserIdLength attribute reference
	 */
	public ElementaryRangeReference getMqMcaUserIdLengthReference() {
		return mqMcaUserIdLength.getReference();
	}

	/**
	 * Getter for mqMcaUserIdLength attribute.
	 * @return mqMcaUserIdLength attribute
	 */
	public int getMqMcaUserIdLength() {
		return mqMcaUserIdLength.getValue();
	}

	/**
	 * Setter for mqMcaUserIdLength attribute.
	 * @param mqMcaUserIdLength the new value of mqMcaUserIdLength
	 */
	public void setMqMcaUserIdLength(int mqMcaUserIdLength) {
		this.mqMcaUserIdLength.setValue(mqMcaUserIdLength);
	}
	/**
	 * Gets the reference for attribute mqLdapMcaUserIdLength.
	 * @return the mqLdapMcaUserIdLength attribute reference
	 */
	public ElementaryRangeReference getMqLdapMcaUserIdLengthReference() {
		return mqLdapMcaUserIdLength.getReference();
	}

	/**
	 * Getter for mqLdapMcaUserIdLength attribute.
	 * @return mqLdapMcaUserIdLength attribute
	 */
	public int getMqLdapMcaUserIdLength() {
		return mqLdapMcaUserIdLength.getValue();
	}

	/**
	 * Setter for mqLdapMcaUserIdLength attribute.
	 * @param mqLdapMcaUserIdLength the new value of mqLdapMcaUserIdLength
	 */
	public void setMqLdapMcaUserIdLength(int mqLdapMcaUserIdLength) {
		this.mqLdapMcaUserIdLength.setValue(mqLdapMcaUserIdLength);
	}
	/**
	 * Gets the reference for attribute mqMfsMapNameLength.
	 * @return the mqMfsMapNameLength attribute reference
	 */
	public ElementaryRangeReference getMqMfsMapNameLengthReference() {
		return mqMfsMapNameLength.getReference();
	}

	/**
	 * Getter for mqMfsMapNameLength attribute.
	 * @return mqMfsMapNameLength attribute
	 */
	public int getMqMfsMapNameLength() {
		return mqMfsMapNameLength.getValue();
	}

	/**
	 * Setter for mqMfsMapNameLength attribute.
	 * @param mqMfsMapNameLength the new value of mqMfsMapNameLength
	 */
	public void setMqMfsMapNameLength(int mqMfsMapNameLength) {
		this.mqMfsMapNameLength.setValue(mqMfsMapNameLength);
	}
	/**
	 * Gets the reference for attribute mqModeNameLength.
	 * @return the mqModeNameLength attribute reference
	 */
	public ElementaryRangeReference getMqModeNameLengthReference() {
		return mqModeNameLength.getReference();
	}

	/**
	 * Getter for mqModeNameLength attribute.
	 * @return mqModeNameLength attribute
	 */
	public int getMqModeNameLength() {
		return mqModeNameLength.getValue();
	}

	/**
	 * Setter for mqModeNameLength attribute.
	 * @param mqModeNameLength the new value of mqModeNameLength
	 */
	public void setMqModeNameLength(int mqModeNameLength) {
		this.mqModeNameLength.setValue(mqModeNameLength);
	}
	/**
	 * Gets the reference for attribute mqMsgHeaderLength.
	 * @return the mqMsgHeaderLength attribute reference
	 */
	public ElementaryRangeReference getMqMsgHeaderLengthReference() {
		return mqMsgHeaderLength.getReference();
	}

	/**
	 * Getter for mqMsgHeaderLength attribute.
	 * @return mqMsgHeaderLength attribute
	 */
	public int getMqMsgHeaderLength() {
		return mqMsgHeaderLength.getValue();
	}

	/**
	 * Setter for mqMsgHeaderLength attribute.
	 * @param mqMsgHeaderLength the new value of mqMsgHeaderLength
	 */
	public void setMqMsgHeaderLength(int mqMsgHeaderLength) {
		this.mqMsgHeaderLength.setValue(mqMsgHeaderLength);
	}
	/**
	 * Gets the reference for attribute mqMsgIdLength.
	 * @return the mqMsgIdLength attribute reference
	 */
	public ElementaryRangeReference getMqMsgIdLengthReference() {
		return mqMsgIdLength.getReference();
	}

	/**
	 * Getter for mqMsgIdLength attribute.
	 * @return mqMsgIdLength attribute
	 */
	public int getMqMsgIdLength() {
		return mqMsgIdLength.getValue();
	}

	/**
	 * Setter for mqMsgIdLength attribute.
	 * @param mqMsgIdLength the new value of mqMsgIdLength
	 */
	public void setMqMsgIdLength(int mqMsgIdLength) {
		this.mqMsgIdLength.setValue(mqMsgIdLength);
	}
	/**
	 * Gets the reference for attribute mqMsgTokenLength.
	 * @return the mqMsgTokenLength attribute reference
	 */
	public ElementaryRangeReference getMqMsgTokenLengthReference() {
		return mqMsgTokenLength.getReference();
	}

	/**
	 * Getter for mqMsgTokenLength attribute.
	 * @return mqMsgTokenLength attribute
	 */
	public int getMqMsgTokenLength() {
		return mqMsgTokenLength.getValue();
	}

	/**
	 * Setter for mqMsgTokenLength attribute.
	 * @param mqMsgTokenLength the new value of mqMsgTokenLength
	 */
	public void setMqMsgTokenLength(int mqMsgTokenLength) {
		this.mqMsgTokenLength.setValue(mqMsgTokenLength);
	}
	/**
	 * Gets the reference for attribute mqNamelistDescLength.
	 * @return the mqNamelistDescLength attribute reference
	 */
	public ElementaryRangeReference getMqNamelistDescLengthReference() {
		return mqNamelistDescLength.getReference();
	}

	/**
	 * Getter for mqNamelistDescLength attribute.
	 * @return mqNamelistDescLength attribute
	 */
	public int getMqNamelistDescLength() {
		return mqNamelistDescLength.getValue();
	}

	/**
	 * Setter for mqNamelistDescLength attribute.
	 * @param mqNamelistDescLength the new value of mqNamelistDescLength
	 */
	public void setMqNamelistDescLength(int mqNamelistDescLength) {
		this.mqNamelistDescLength.setValue(mqNamelistDescLength);
	}
	/**
	 * Gets the reference for attribute mqNamelistNameLength.
	 * @return the mqNamelistNameLength attribute reference
	 */
	public ElementaryRangeReference getMqNamelistNameLengthReference() {
		return mqNamelistNameLength.getReference();
	}

	/**
	 * Getter for mqNamelistNameLength attribute.
	 * @return mqNamelistNameLength attribute
	 */
	public int getMqNamelistNameLength() {
		return mqNamelistNameLength.getValue();
	}

	/**
	 * Setter for mqNamelistNameLength attribute.
	 * @param mqNamelistNameLength the new value of mqNamelistNameLength
	 */
	public void setMqNamelistNameLength(int mqNamelistNameLength) {
		this.mqNamelistNameLength.setValue(mqNamelistNameLength);
	}
	/**
	 * Gets the reference for attribute mqObjectInstanceIdLength.
	 * @return the mqObjectInstanceIdLength attribute reference
	 */
	public ElementaryRangeReference getMqObjectInstanceIdLengthReference() {
		return mqObjectInstanceIdLength.getReference();
	}

	/**
	 * Getter for mqObjectInstanceIdLength attribute.
	 * @return mqObjectInstanceIdLength attribute
	 */
	public int getMqObjectInstanceIdLength() {
		return mqObjectInstanceIdLength.getValue();
	}

	/**
	 * Setter for mqObjectInstanceIdLength attribute.
	 * @param mqObjectInstanceIdLength the new value of mqObjectInstanceIdLength
	 */
	public void setMqObjectInstanceIdLength(int mqObjectInstanceIdLength) {
		this.mqObjectInstanceIdLength.setValue(mqObjectInstanceIdLength);
	}
	/**
	 * Gets the reference for attribute mqObjectNameLength.
	 * @return the mqObjectNameLength attribute reference
	 */
	public ElementaryRangeReference getMqObjectNameLengthReference() {
		return mqObjectNameLength.getReference();
	}

	/**
	 * Getter for mqObjectNameLength attribute.
	 * @return mqObjectNameLength attribute
	 */
	public int getMqObjectNameLength() {
		return mqObjectNameLength.getValue();
	}

	/**
	 * Setter for mqObjectNameLength attribute.
	 * @param mqObjectNameLength the new value of mqObjectNameLength
	 */
	public void setMqObjectNameLength(int mqObjectNameLength) {
		this.mqObjectNameLength.setValue(mqObjectNameLength);
	}
	/**
	 * Gets the reference for attribute mqPassTicketApplLength.
	 * @return the mqPassTicketApplLength attribute reference
	 */
	public ElementaryRangeReference getMqPassTicketApplLengthReference() {
		return mqPassTicketApplLength.getReference();
	}

	/**
	 * Getter for mqPassTicketApplLength attribute.
	 * @return mqPassTicketApplLength attribute
	 */
	public int getMqPassTicketApplLength() {
		return mqPassTicketApplLength.getValue();
	}

	/**
	 * Setter for mqPassTicketApplLength attribute.
	 * @param mqPassTicketApplLength the new value of mqPassTicketApplLength
	 */
	public void setMqPassTicketApplLength(int mqPassTicketApplLength) {
		this.mqPassTicketApplLength.setValue(mqPassTicketApplLength);
	}
	/**
	 * Gets the reference for attribute mqPasswordLength.
	 * @return the mqPasswordLength attribute reference
	 */
	public ElementaryRangeReference getMqPasswordLengthReference() {
		return mqPasswordLength.getReference();
	}

	/**
	 * Getter for mqPasswordLength attribute.
	 * @return mqPasswordLength attribute
	 */
	public int getMqPasswordLength() {
		return mqPasswordLength.getValue();
	}

	/**
	 * Setter for mqPasswordLength attribute.
	 * @param mqPasswordLength the new value of mqPasswordLength
	 */
	public void setMqPasswordLength(int mqPasswordLength) {
		this.mqPasswordLength.setValue(mqPasswordLength);
	}
	/**
	 * Gets the reference for attribute mqProcessApplIdLength.
	 * @return the mqProcessApplIdLength attribute reference
	 */
	public ElementaryRangeReference getMqProcessApplIdLengthReference() {
		return mqProcessApplIdLength.getReference();
	}

	/**
	 * Getter for mqProcessApplIdLength attribute.
	 * @return mqProcessApplIdLength attribute
	 */
	public int getMqProcessApplIdLength() {
		return mqProcessApplIdLength.getValue();
	}

	/**
	 * Setter for mqProcessApplIdLength attribute.
	 * @param mqProcessApplIdLength the new value of mqProcessApplIdLength
	 */
	public void setMqProcessApplIdLength(int mqProcessApplIdLength) {
		this.mqProcessApplIdLength.setValue(mqProcessApplIdLength);
	}
	/**
	 * Gets the reference for attribute mqProcessDescLength.
	 * @return the mqProcessDescLength attribute reference
	 */
	public ElementaryRangeReference getMqProcessDescLengthReference() {
		return mqProcessDescLength.getReference();
	}

	/**
	 * Getter for mqProcessDescLength attribute.
	 * @return mqProcessDescLength attribute
	 */
	public int getMqProcessDescLength() {
		return mqProcessDescLength.getValue();
	}

	/**
	 * Setter for mqProcessDescLength attribute.
	 * @param mqProcessDescLength the new value of mqProcessDescLength
	 */
	public void setMqProcessDescLength(int mqProcessDescLength) {
		this.mqProcessDescLength.setValue(mqProcessDescLength);
	}
	/**
	 * Gets the reference for attribute mqProcessEnvDataLength.
	 * @return the mqProcessEnvDataLength attribute reference
	 */
	public ElementaryRangeReference getMqProcessEnvDataLengthReference() {
		return mqProcessEnvDataLength.getReference();
	}

	/**
	 * Getter for mqProcessEnvDataLength attribute.
	 * @return mqProcessEnvDataLength attribute
	 */
	public int getMqProcessEnvDataLength() {
		return mqProcessEnvDataLength.getValue();
	}

	/**
	 * Setter for mqProcessEnvDataLength attribute.
	 * @param mqProcessEnvDataLength the new value of mqProcessEnvDataLength
	 */
	public void setMqProcessEnvDataLength(int mqProcessEnvDataLength) {
		this.mqProcessEnvDataLength.setValue(mqProcessEnvDataLength);
	}
	/**
	 * Gets the reference for attribute mqProcessNameLength.
	 * @return the mqProcessNameLength attribute reference
	 */
	public ElementaryRangeReference getMqProcessNameLengthReference() {
		return mqProcessNameLength.getReference();
	}

	/**
	 * Getter for mqProcessNameLength attribute.
	 * @return mqProcessNameLength attribute
	 */
	public int getMqProcessNameLength() {
		return mqProcessNameLength.getValue();
	}

	/**
	 * Setter for mqProcessNameLength attribute.
	 * @param mqProcessNameLength the new value of mqProcessNameLength
	 */
	public void setMqProcessNameLength(int mqProcessNameLength) {
		this.mqProcessNameLength.setValue(mqProcessNameLength);
	}
	/**
	 * Gets the reference for attribute mqProcessUserDataLength.
	 * @return the mqProcessUserDataLength attribute reference
	 */
	public ElementaryRangeReference getMqProcessUserDataLengthReference() {
		return mqProcessUserDataLength.getReference();
	}

	/**
	 * Getter for mqProcessUserDataLength attribute.
	 * @return mqProcessUserDataLength attribute
	 */
	public int getMqProcessUserDataLength() {
		return mqProcessUserDataLength.getValue();
	}

	/**
	 * Setter for mqProcessUserDataLength attribute.
	 * @param mqProcessUserDataLength the new value of mqProcessUserDataLength
	 */
	public void setMqProcessUserDataLength(int mqProcessUserDataLength) {
		this.mqProcessUserDataLength.setValue(mqProcessUserDataLength);
	}
	/**
	 * Gets the reference for attribute mqProgramNameLength.
	 * @return the mqProgramNameLength attribute reference
	 */
	public ElementaryRangeReference getMqProgramNameLengthReference() {
		return mqProgramNameLength.getReference();
	}

	/**
	 * Getter for mqProgramNameLength attribute.
	 * @return mqProgramNameLength attribute
	 */
	public int getMqProgramNameLength() {
		return mqProgramNameLength.getValue();
	}

	/**
	 * Setter for mqProgramNameLength attribute.
	 * @param mqProgramNameLength the new value of mqProgramNameLength
	 */
	public void setMqProgramNameLength(int mqProgramNameLength) {
		this.mqProgramNameLength.setValue(mqProgramNameLength);
	}
	/**
	 * Gets the reference for attribute mqPutApplNameLength.
	 * @return the mqPutApplNameLength attribute reference
	 */
	public ElementaryRangeReference getMqPutApplNameLengthReference() {
		return mqPutApplNameLength.getReference();
	}

	/**
	 * Getter for mqPutApplNameLength attribute.
	 * @return mqPutApplNameLength attribute
	 */
	public int getMqPutApplNameLength() {
		return mqPutApplNameLength.getValue();
	}

	/**
	 * Setter for mqPutApplNameLength attribute.
	 * @param mqPutApplNameLength the new value of mqPutApplNameLength
	 */
	public void setMqPutApplNameLength(int mqPutApplNameLength) {
		this.mqPutApplNameLength.setValue(mqPutApplNameLength);
	}
	/**
	 * Gets the reference for attribute mqPutDateLength.
	 * @return the mqPutDateLength attribute reference
	 */
	public ElementaryRangeReference getMqPutDateLengthReference() {
		return mqPutDateLength.getReference();
	}

	/**
	 * Getter for mqPutDateLength attribute.
	 * @return mqPutDateLength attribute
	 */
	public int getMqPutDateLength() {
		return mqPutDateLength.getValue();
	}

	/**
	 * Setter for mqPutDateLength attribute.
	 * @param mqPutDateLength the new value of mqPutDateLength
	 */
	public void setMqPutDateLength(int mqPutDateLength) {
		this.mqPutDateLength.setValue(mqPutDateLength);
	}
	/**
	 * Gets the reference for attribute mqPutTimeLength.
	 * @return the mqPutTimeLength attribute reference
	 */
	public ElementaryRangeReference getMqPutTimeLengthReference() {
		return mqPutTimeLength.getReference();
	}

	/**
	 * Getter for mqPutTimeLength attribute.
	 * @return mqPutTimeLength attribute
	 */
	public int getMqPutTimeLength() {
		return mqPutTimeLength.getValue();
	}

	/**
	 * Setter for mqPutTimeLength attribute.
	 * @param mqPutTimeLength the new value of mqPutTimeLength
	 */
	public void setMqPutTimeLength(int mqPutTimeLength) {
		this.mqPutTimeLength.setValue(mqPutTimeLength);
	}
	/**
	 * Gets the reference for attribute mqQDescLength.
	 * @return the mqQDescLength attribute reference
	 */
	public ElementaryRangeReference getMqQDescLengthReference() {
		return mqQDescLength.getReference();
	}

	/**
	 * Getter for mqQDescLength attribute.
	 * @return mqQDescLength attribute
	 */
	public int getMqQDescLength() {
		return mqQDescLength.getValue();
	}

	/**
	 * Setter for mqQDescLength attribute.
	 * @param mqQDescLength the new value of mqQDescLength
	 */
	public void setMqQDescLength(int mqQDescLength) {
		this.mqQDescLength.setValue(mqQDescLength);
	}
	/**
	 * Gets the reference for attribute mqQMgrDescLength.
	 * @return the mqQMgrDescLength attribute reference
	 */
	public ElementaryRangeReference getMqQMgrDescLengthReference() {
		return mqQMgrDescLength.getReference();
	}

	/**
	 * Getter for mqQMgrDescLength attribute.
	 * @return mqQMgrDescLength attribute
	 */
	public int getMqQMgrDescLength() {
		return mqQMgrDescLength.getValue();
	}

	/**
	 * Setter for mqQMgrDescLength attribute.
	 * @param mqQMgrDescLength the new value of mqQMgrDescLength
	 */
	public void setMqQMgrDescLength(int mqQMgrDescLength) {
		this.mqQMgrDescLength.setValue(mqQMgrDescLength);
	}
	/**
	 * Gets the reference for attribute mqQMgrIdentifierLength.
	 * @return the mqQMgrIdentifierLength attribute reference
	 */
	public ElementaryRangeReference getMqQMgrIdentifierLengthReference() {
		return mqQMgrIdentifierLength.getReference();
	}

	/**
	 * Getter for mqQMgrIdentifierLength attribute.
	 * @return mqQMgrIdentifierLength attribute
	 */
	public int getMqQMgrIdentifierLength() {
		return mqQMgrIdentifierLength.getValue();
	}

	/**
	 * Setter for mqQMgrIdentifierLength attribute.
	 * @param mqQMgrIdentifierLength the new value of mqQMgrIdentifierLength
	 */
	public void setMqQMgrIdentifierLength(int mqQMgrIdentifierLength) {
		this.mqQMgrIdentifierLength.setValue(mqQMgrIdentifierLength);
	}
	/**
	 * Gets the reference for attribute mqQMgrNameLength.
	 * @return the mqQMgrNameLength attribute reference
	 */
	public ElementaryRangeReference getMqQMgrNameLengthReference() {
		return mqQMgrNameLength.getReference();
	}

	/**
	 * Getter for mqQMgrNameLength attribute.
	 * @return mqQMgrNameLength attribute
	 */
	public int getMqQMgrNameLength() {
		return mqQMgrNameLength.getValue();
	}

	/**
	 * Setter for mqQMgrNameLength attribute.
	 * @param mqQMgrNameLength the new value of mqQMgrNameLength
	 */
	public void setMqQMgrNameLength(int mqQMgrNameLength) {
		this.mqQMgrNameLength.setValue(mqQMgrNameLength);
	}
	/**
	 * Gets the reference for attribute mqQNameLength.
	 * @return the mqQNameLength attribute reference
	 */
	public ElementaryRangeReference getMqQNameLengthReference() {
		return mqQNameLength.getReference();
	}

	/**
	 * Getter for mqQNameLength attribute.
	 * @return mqQNameLength attribute
	 */
	public int getMqQNameLength() {
		return mqQNameLength.getValue();
	}

	/**
	 * Setter for mqQNameLength attribute.
	 * @param mqQNameLength the new value of mqQNameLength
	 */
	public void setMqQNameLength(int mqQNameLength) {
		this.mqQNameLength.setValue(mqQNameLength);
	}
	/**
	 * Gets the reference for attribute mqQsgNameLength.
	 * @return the mqQsgNameLength attribute reference
	 */
	public ElementaryRangeReference getMqQsgNameLengthReference() {
		return mqQsgNameLength.getReference();
	}

	/**
	 * Getter for mqQsgNameLength attribute.
	 * @return mqQsgNameLength attribute
	 */
	public int getMqQsgNameLength() {
		return mqQsgNameLength.getValue();
	}

	/**
	 * Setter for mqQsgNameLength attribute.
	 * @param mqQsgNameLength the new value of mqQsgNameLength
	 */
	public void setMqQsgNameLength(int mqQsgNameLength) {
		this.mqQsgNameLength.setValue(mqQsgNameLength);
	}
	/**
	 * Gets the reference for attribute mqRemoteSysIdLength.
	 * @return the mqRemoteSysIdLength attribute reference
	 */
	public ElementaryRangeReference getMqRemoteSysIdLengthReference() {
		return mqRemoteSysIdLength.getReference();
	}

	/**
	 * Getter for mqRemoteSysIdLength attribute.
	 * @return mqRemoteSysIdLength attribute
	 */
	public int getMqRemoteSysIdLength() {
		return mqRemoteSysIdLength.getValue();
	}

	/**
	 * Setter for mqRemoteSysIdLength attribute.
	 * @param mqRemoteSysIdLength the new value of mqRemoteSysIdLength
	 */
	public void setMqRemoteSysIdLength(int mqRemoteSysIdLength) {
		this.mqRemoteSysIdLength.setValue(mqRemoteSysIdLength);
	}
	/**
	 * Gets the reference for attribute mqSecurityIdLength.
	 * @return the mqSecurityIdLength attribute reference
	 */
	public ElementaryRangeReference getMqSecurityIdLengthReference() {
		return mqSecurityIdLength.getReference();
	}

	/**
	 * Getter for mqSecurityIdLength attribute.
	 * @return mqSecurityIdLength attribute
	 */
	public int getMqSecurityIdLength() {
		return mqSecurityIdLength.getValue();
	}

	/**
	 * Setter for mqSecurityIdLength attribute.
	 * @param mqSecurityIdLength the new value of mqSecurityIdLength
	 */
	public void setMqSecurityIdLength(int mqSecurityIdLength) {
		this.mqSecurityIdLength.setValue(mqSecurityIdLength);
	}
	/**
	 * Gets the reference for attribute mqSelectorLength.
	 * @return the mqSelectorLength attribute reference
	 */
	public ElementaryRangeReference getMqSelectorLengthReference() {
		return mqSelectorLength.getReference();
	}

	/**
	 * Getter for mqSelectorLength attribute.
	 * @return mqSelectorLength attribute
	 */
	public int getMqSelectorLength() {
		return mqSelectorLength.getValue();
	}

	/**
	 * Setter for mqSelectorLength attribute.
	 * @param mqSelectorLength the new value of mqSelectorLength
	 */
	public void setMqSelectorLength(int mqSelectorLength) {
		this.mqSelectorLength.setValue(mqSelectorLength);
	}
	/**
	 * Gets the reference for attribute mqServiceArgsLength.
	 * @return the mqServiceArgsLength attribute reference
	 */
	public ElementaryRangeReference getMqServiceArgsLengthReference() {
		return mqServiceArgsLength.getReference();
	}

	/**
	 * Getter for mqServiceArgsLength attribute.
	 * @return mqServiceArgsLength attribute
	 */
	public int getMqServiceArgsLength() {
		return mqServiceArgsLength.getValue();
	}

	/**
	 * Setter for mqServiceArgsLength attribute.
	 * @param mqServiceArgsLength the new value of mqServiceArgsLength
	 */
	public void setMqServiceArgsLength(int mqServiceArgsLength) {
		this.mqServiceArgsLength.setValue(mqServiceArgsLength);
	}
	/**
	 * Gets the reference for attribute mqServiceCommandLength.
	 * @return the mqServiceCommandLength attribute reference
	 */
	public ElementaryRangeReference getMqServiceCommandLengthReference() {
		return mqServiceCommandLength.getReference();
	}

	/**
	 * Getter for mqServiceCommandLength attribute.
	 * @return mqServiceCommandLength attribute
	 */
	public int getMqServiceCommandLength() {
		return mqServiceCommandLength.getValue();
	}

	/**
	 * Setter for mqServiceCommandLength attribute.
	 * @param mqServiceCommandLength the new value of mqServiceCommandLength
	 */
	public void setMqServiceCommandLength(int mqServiceCommandLength) {
		this.mqServiceCommandLength.setValue(mqServiceCommandLength);
	}
	/**
	 * Gets the reference for attribute mqServiceDescLength.
	 * @return the mqServiceDescLength attribute reference
	 */
	public ElementaryRangeReference getMqServiceDescLengthReference() {
		return mqServiceDescLength.getReference();
	}

	/**
	 * Getter for mqServiceDescLength attribute.
	 * @return mqServiceDescLength attribute
	 */
	public int getMqServiceDescLength() {
		return mqServiceDescLength.getValue();
	}

	/**
	 * Setter for mqServiceDescLength attribute.
	 * @param mqServiceDescLength the new value of mqServiceDescLength
	 */
	public void setMqServiceDescLength(int mqServiceDescLength) {
		this.mqServiceDescLength.setValue(mqServiceDescLength);
	}
	/**
	 * Gets the reference for attribute mqServiceNameLength.
	 * @return the mqServiceNameLength attribute reference
	 */
	public ElementaryRangeReference getMqServiceNameLengthReference() {
		return mqServiceNameLength.getReference();
	}

	/**
	 * Getter for mqServiceNameLength attribute.
	 * @return mqServiceNameLength attribute
	 */
	public int getMqServiceNameLength() {
		return mqServiceNameLength.getValue();
	}

	/**
	 * Setter for mqServiceNameLength attribute.
	 * @param mqServiceNameLength the new value of mqServiceNameLength
	 */
	public void setMqServiceNameLength(int mqServiceNameLength) {
		this.mqServiceNameLength.setValue(mqServiceNameLength);
	}
	/**
	 * Gets the reference for attribute mqServicePathLength.
	 * @return the mqServicePathLength attribute reference
	 */
	public ElementaryRangeReference getMqServicePathLengthReference() {
		return mqServicePathLength.getReference();
	}

	/**
	 * Getter for mqServicePathLength attribute.
	 * @return mqServicePathLength attribute
	 */
	public int getMqServicePathLength() {
		return mqServicePathLength.getValue();
	}

	/**
	 * Setter for mqServicePathLength attribute.
	 * @param mqServicePathLength the new value of mqServicePathLength
	 */
	public void setMqServicePathLength(int mqServicePathLength) {
		this.mqServicePathLength.setValue(mqServicePathLength);
	}
	/**
	 * Gets the reference for attribute mqServiceStepLength.
	 * @return the mqServiceStepLength attribute reference
	 */
	public ElementaryRangeReference getMqServiceStepLengthReference() {
		return mqServiceStepLength.getReference();
	}

	/**
	 * Getter for mqServiceStepLength attribute.
	 * @return mqServiceStepLength attribute
	 */
	public int getMqServiceStepLength() {
		return mqServiceStepLength.getValue();
	}

	/**
	 * Setter for mqServiceStepLength attribute.
	 * @param mqServiceStepLength the new value of mqServiceStepLength
	 */
	public void setMqServiceStepLength(int mqServiceStepLength) {
		this.mqServiceStepLength.setValue(mqServiceStepLength);
	}
	/**
	 * Gets the reference for attribute mqShortConnNameLength.
	 * @return the mqShortConnNameLength attribute reference
	 */
	public ElementaryRangeReference getMqShortConnNameLengthReference() {
		return mqShortConnNameLength.getReference();
	}

	/**
	 * Getter for mqShortConnNameLength attribute.
	 * @return mqShortConnNameLength attribute
	 */
	public int getMqShortConnNameLength() {
		return mqShortConnNameLength.getValue();
	}

	/**
	 * Setter for mqShortConnNameLength attribute.
	 * @param mqShortConnNameLength the new value of mqShortConnNameLength
	 */
	public void setMqShortConnNameLength(int mqShortConnNameLength) {
		this.mqShortConnNameLength.setValue(mqShortConnNameLength);
	}
	/**
	 * Gets the reference for attribute mqShortDnameLength.
	 * @return the mqShortDnameLength attribute reference
	 */
	public ElementaryRangeReference getMqShortDnameLengthReference() {
		return mqShortDnameLength.getReference();
	}

	/**
	 * Getter for mqShortDnameLength attribute.
	 * @return mqShortDnameLength attribute
	 */
	public int getMqShortDnameLength() {
		return mqShortDnameLength.getValue();
	}

	/**
	 * Setter for mqShortDnameLength attribute.
	 * @param mqShortDnameLength the new value of mqShortDnameLength
	 */
	public void setMqShortDnameLength(int mqShortDnameLength) {
		this.mqShortDnameLength.setValue(mqShortDnameLength);
	}
	/**
	 * Gets the reference for attribute mqSslCipherSpecLength.
	 * @return the mqSslCipherSpecLength attribute reference
	 */
	public ElementaryRangeReference getMqSslCipherSpecLengthReference() {
		return mqSslCipherSpecLength.getReference();
	}

	/**
	 * Getter for mqSslCipherSpecLength attribute.
	 * @return mqSslCipherSpecLength attribute
	 */
	public int getMqSslCipherSpecLength() {
		return mqSslCipherSpecLength.getValue();
	}

	/**
	 * Setter for mqSslCipherSpecLength attribute.
	 * @param mqSslCipherSpecLength the new value of mqSslCipherSpecLength
	 */
	public void setMqSslCipherSpecLength(int mqSslCipherSpecLength) {
		this.mqSslCipherSpecLength.setValue(mqSslCipherSpecLength);
	}
	/**
	 * Gets the reference for attribute mqSslCipherSuiteLength.
	 * @return the mqSslCipherSuiteLength attribute reference
	 */
	public ElementaryRangeReference getMqSslCipherSuiteLengthReference() {
		return mqSslCipherSuiteLength.getReference();
	}

	/**
	 * Getter for mqSslCipherSuiteLength attribute.
	 * @return mqSslCipherSuiteLength attribute
	 */
	public int getMqSslCipherSuiteLength() {
		return mqSslCipherSuiteLength.getValue();
	}

	/**
	 * Setter for mqSslCipherSuiteLength attribute.
	 * @param mqSslCipherSuiteLength the new value of mqSslCipherSuiteLength
	 */
	public void setMqSslCipherSuiteLength(int mqSslCipherSuiteLength) {
		this.mqSslCipherSuiteLength.setValue(mqSslCipherSuiteLength);
	}
	/**
	 * Gets the reference for attribute mqSslCryptoHardwareLength.
	 * @return the mqSslCryptoHardwareLength attribute reference
	 */
	public ElementaryRangeReference getMqSslCryptoHardwareLengthReference() {
		return mqSslCryptoHardwareLength.getReference();
	}

	/**
	 * Getter for mqSslCryptoHardwareLength attribute.
	 * @return mqSslCryptoHardwareLength attribute
	 */
	public int getMqSslCryptoHardwareLength() {
		return mqSslCryptoHardwareLength.getValue();
	}

	/**
	 * Setter for mqSslCryptoHardwareLength attribute.
	 * @param mqSslCryptoHardwareLength the new value of mqSslCryptoHardwareLength
	 */
	public void setMqSslCryptoHardwareLength(int mqSslCryptoHardwareLength) {
		this.mqSslCryptoHardwareLength.setValue(mqSslCryptoHardwareLength);
	}
	/**
	 * Gets the reference for attribute mqSslHandshakeStageLength.
	 * @return the mqSslHandshakeStageLength attribute reference
	 */
	public ElementaryRangeReference getMqSslHandshakeStageLengthReference() {
		return mqSslHandshakeStageLength.getReference();
	}

	/**
	 * Getter for mqSslHandshakeStageLength attribute.
	 * @return mqSslHandshakeStageLength attribute
	 */
	public int getMqSslHandshakeStageLength() {
		return mqSslHandshakeStageLength.getValue();
	}

	/**
	 * Setter for mqSslHandshakeStageLength attribute.
	 * @param mqSslHandshakeStageLength the new value of mqSslHandshakeStageLength
	 */
	public void setMqSslHandshakeStageLength(int mqSslHandshakeStageLength) {
		this.mqSslHandshakeStageLength.setValue(mqSslHandshakeStageLength);
	}
	/**
	 * Gets the reference for attribute mqSslKeyLibraryLength.
	 * @return the mqSslKeyLibraryLength attribute reference
	 */
	public ElementaryRangeReference getMqSslKeyLibraryLengthReference() {
		return mqSslKeyLibraryLength.getReference();
	}

	/**
	 * Getter for mqSslKeyLibraryLength attribute.
	 * @return mqSslKeyLibraryLength attribute
	 */
	public int getMqSslKeyLibraryLength() {
		return mqSslKeyLibraryLength.getValue();
	}

	/**
	 * Setter for mqSslKeyLibraryLength attribute.
	 * @param mqSslKeyLibraryLength the new value of mqSslKeyLibraryLength
	 */
	public void setMqSslKeyLibraryLength(int mqSslKeyLibraryLength) {
		this.mqSslKeyLibraryLength.setValue(mqSslKeyLibraryLength);
	}
	/**
	 * Gets the reference for attribute mqSslKeyMemberLength.
	 * @return the mqSslKeyMemberLength attribute reference
	 */
	public ElementaryRangeReference getMqSslKeyMemberLengthReference() {
		return mqSslKeyMemberLength.getReference();
	}

	/**
	 * Getter for mqSslKeyMemberLength attribute.
	 * @return mqSslKeyMemberLength attribute
	 */
	public int getMqSslKeyMemberLength() {
		return mqSslKeyMemberLength.getValue();
	}

	/**
	 * Setter for mqSslKeyMemberLength attribute.
	 * @param mqSslKeyMemberLength the new value of mqSslKeyMemberLength
	 */
	public void setMqSslKeyMemberLength(int mqSslKeyMemberLength) {
		this.mqSslKeyMemberLength.setValue(mqSslKeyMemberLength);
	}
	/**
	 * Gets the reference for attribute mqSslKeyRepositoryLength.
	 * @return the mqSslKeyRepositoryLength attribute reference
	 */
	public ElementaryRangeReference getMqSslKeyRepositoryLengthReference() {
		return mqSslKeyRepositoryLength.getReference();
	}

	/**
	 * Getter for mqSslKeyRepositoryLength attribute.
	 * @return mqSslKeyRepositoryLength attribute
	 */
	public int getMqSslKeyRepositoryLength() {
		return mqSslKeyRepositoryLength.getValue();
	}

	/**
	 * Setter for mqSslKeyRepositoryLength attribute.
	 * @param mqSslKeyRepositoryLength the new value of mqSslKeyRepositoryLength
	 */
	public void setMqSslKeyRepositoryLength(int mqSslKeyRepositoryLength) {
		this.mqSslKeyRepositoryLength.setValue(mqSslKeyRepositoryLength);
	}
	/**
	 * Gets the reference for attribute mqSslPeerNameLength.
	 * @return the mqSslPeerNameLength attribute reference
	 */
	public ElementaryRangeReference getMqSslPeerNameLengthReference() {
		return mqSslPeerNameLength.getReference();
	}

	/**
	 * Getter for mqSslPeerNameLength attribute.
	 * @return mqSslPeerNameLength attribute
	 */
	public int getMqSslPeerNameLength() {
		return mqSslPeerNameLength.getValue();
	}

	/**
	 * Setter for mqSslPeerNameLength attribute.
	 * @param mqSslPeerNameLength the new value of mqSslPeerNameLength
	 */
	public void setMqSslPeerNameLength(int mqSslPeerNameLength) {
		this.mqSslPeerNameLength.setValue(mqSslPeerNameLength);
	}
	/**
	 * Gets the reference for attribute mqSslShortPeerNameLength.
	 * @return the mqSslShortPeerNameLength attribute reference
	 */
	public ElementaryRangeReference getMqSslShortPeerNameLengthReference() {
		return mqSslShortPeerNameLength.getReference();
	}

	/**
	 * Getter for mqSslShortPeerNameLength attribute.
	 * @return mqSslShortPeerNameLength attribute
	 */
	public int getMqSslShortPeerNameLength() {
		return mqSslShortPeerNameLength.getValue();
	}

	/**
	 * Setter for mqSslShortPeerNameLength attribute.
	 * @param mqSslShortPeerNameLength the new value of mqSslShortPeerNameLength
	 */
	public void setMqSslShortPeerNameLength(int mqSslShortPeerNameLength) {
		this.mqSslShortPeerNameLength.setValue(mqSslShortPeerNameLength);
	}
	/**
	 * Gets the reference for attribute mqStartCodeLength.
	 * @return the mqStartCodeLength attribute reference
	 */
	public ElementaryRangeReference getMqStartCodeLengthReference() {
		return mqStartCodeLength.getReference();
	}

	/**
	 * Getter for mqStartCodeLength attribute.
	 * @return mqStartCodeLength attribute
	 */
	public int getMqStartCodeLength() {
		return mqStartCodeLength.getValue();
	}

	/**
	 * Setter for mqStartCodeLength attribute.
	 * @param mqStartCodeLength the new value of mqStartCodeLength
	 */
	public void setMqStartCodeLength(int mqStartCodeLength) {
		this.mqStartCodeLength.setValue(mqStartCodeLength);
	}
	/**
	 * Gets the reference for attribute mqStorageClassDescLength.
	 * @return the mqStorageClassDescLength attribute reference
	 */
	public ElementaryRangeReference getMqStorageClassDescLengthReference() {
		return mqStorageClassDescLength.getReference();
	}

	/**
	 * Getter for mqStorageClassDescLength attribute.
	 * @return mqStorageClassDescLength attribute
	 */
	public int getMqStorageClassDescLength() {
		return mqStorageClassDescLength.getValue();
	}

	/**
	 * Setter for mqStorageClassDescLength attribute.
	 * @param mqStorageClassDescLength the new value of mqStorageClassDescLength
	 */
	public void setMqStorageClassDescLength(int mqStorageClassDescLength) {
		this.mqStorageClassDescLength.setValue(mqStorageClassDescLength);
	}
	/**
	 * Gets the reference for attribute mqStorageClassLength.
	 * @return the mqStorageClassLength attribute reference
	 */
	public ElementaryRangeReference getMqStorageClassLengthReference() {
		return mqStorageClassLength.getReference();
	}

	/**
	 * Getter for mqStorageClassLength attribute.
	 * @return mqStorageClassLength attribute
	 */
	public int getMqStorageClassLength() {
		return mqStorageClassLength.getValue();
	}

	/**
	 * Setter for mqStorageClassLength attribute.
	 * @param mqStorageClassLength the new value of mqStorageClassLength
	 */
	public void setMqStorageClassLength(int mqStorageClassLength) {
		this.mqStorageClassLength.setValue(mqStorageClassLength);
	}
	/**
	 * Gets the reference for attribute mqSubIdentityLength.
	 * @return the mqSubIdentityLength attribute reference
	 */
	public ElementaryRangeReference getMqSubIdentityLengthReference() {
		return mqSubIdentityLength.getReference();
	}

	/**
	 * Getter for mqSubIdentityLength attribute.
	 * @return mqSubIdentityLength attribute
	 */
	public int getMqSubIdentityLength() {
		return mqSubIdentityLength.getValue();
	}

	/**
	 * Setter for mqSubIdentityLength attribute.
	 * @param mqSubIdentityLength the new value of mqSubIdentityLength
	 */
	public void setMqSubIdentityLength(int mqSubIdentityLength) {
		this.mqSubIdentityLength.setValue(mqSubIdentityLength);
	}
	/**
	 * Gets the reference for attribute mqSubPointLength.
	 * @return the mqSubPointLength attribute reference
	 */
	public ElementaryRangeReference getMqSubPointLengthReference() {
		return mqSubPointLength.getReference();
	}

	/**
	 * Getter for mqSubPointLength attribute.
	 * @return mqSubPointLength attribute
	 */
	public int getMqSubPointLength() {
		return mqSubPointLength.getValue();
	}

	/**
	 * Setter for mqSubPointLength attribute.
	 * @param mqSubPointLength the new value of mqSubPointLength
	 */
	public void setMqSubPointLength(int mqSubPointLength) {
		this.mqSubPointLength.setValue(mqSubPointLength);
	}
	/**
	 * Gets the reference for attribute mqTcpNameLength.
	 * @return the mqTcpNameLength attribute reference
	 */
	public ElementaryRangeReference getMqTcpNameLengthReference() {
		return mqTcpNameLength.getReference();
	}

	/**
	 * Getter for mqTcpNameLength attribute.
	 * @return mqTcpNameLength attribute
	 */
	public int getMqTcpNameLength() {
		return mqTcpNameLength.getValue();
	}

	/**
	 * Setter for mqTcpNameLength attribute.
	 * @param mqTcpNameLength the new value of mqTcpNameLength
	 */
	public void setMqTcpNameLength(int mqTcpNameLength) {
		this.mqTcpNameLength.setValue(mqTcpNameLength);
	}
	/**
	 * Gets the reference for attribute mqTimeLength.
	 * @return the mqTimeLength attribute reference
	 */
	public ElementaryRangeReference getMqTimeLengthReference() {
		return mqTimeLength.getReference();
	}

	/**
	 * Getter for mqTimeLength attribute.
	 * @return mqTimeLength attribute
	 */
	public int getMqTimeLength() {
		return mqTimeLength.getValue();
	}

	/**
	 * Setter for mqTimeLength attribute.
	 * @param mqTimeLength the new value of mqTimeLength
	 */
	public void setMqTimeLength(int mqTimeLength) {
		this.mqTimeLength.setValue(mqTimeLength);
	}
	/**
	 * Gets the reference for attribute mqTopicDescLength.
	 * @return the mqTopicDescLength attribute reference
	 */
	public ElementaryRangeReference getMqTopicDescLengthReference() {
		return mqTopicDescLength.getReference();
	}

	/**
	 * Getter for mqTopicDescLength attribute.
	 * @return mqTopicDescLength attribute
	 */
	public int getMqTopicDescLength() {
		return mqTopicDescLength.getValue();
	}

	/**
	 * Setter for mqTopicDescLength attribute.
	 * @param mqTopicDescLength the new value of mqTopicDescLength
	 */
	public void setMqTopicDescLength(int mqTopicDescLength) {
		this.mqTopicDescLength.setValue(mqTopicDescLength);
	}
	/**
	 * Gets the reference for attribute mqTopicNameLength.
	 * @return the mqTopicNameLength attribute reference
	 */
	public ElementaryRangeReference getMqTopicNameLengthReference() {
		return mqTopicNameLength.getReference();
	}

	/**
	 * Getter for mqTopicNameLength attribute.
	 * @return mqTopicNameLength attribute
	 */
	public int getMqTopicNameLength() {
		return mqTopicNameLength.getValue();
	}

	/**
	 * Setter for mqTopicNameLength attribute.
	 * @param mqTopicNameLength the new value of mqTopicNameLength
	 */
	public void setMqTopicNameLength(int mqTopicNameLength) {
		this.mqTopicNameLength.setValue(mqTopicNameLength);
	}
	/**
	 * Gets the reference for attribute mqTopicStrLength.
	 * @return the mqTopicStrLength attribute reference
	 */
	public ElementaryRangeReference getMqTopicStrLengthReference() {
		return mqTopicStrLength.getReference();
	}

	/**
	 * Getter for mqTopicStrLength attribute.
	 * @return mqTopicStrLength attribute
	 */
	public int getMqTopicStrLength() {
		return mqTopicStrLength.getValue();
	}

	/**
	 * Setter for mqTopicStrLength attribute.
	 * @param mqTopicStrLength the new value of mqTopicStrLength
	 */
	public void setMqTopicStrLength(int mqTopicStrLength) {
		this.mqTopicStrLength.setValue(mqTopicStrLength);
	}
	/**
	 * Gets the reference for attribute mqTotalExitDataLength.
	 * @return the mqTotalExitDataLength attribute reference
	 */
	public ElementaryRangeReference getMqTotalExitDataLengthReference() {
		return mqTotalExitDataLength.getReference();
	}

	/**
	 * Getter for mqTotalExitDataLength attribute.
	 * @return mqTotalExitDataLength attribute
	 */
	public int getMqTotalExitDataLength() {
		return mqTotalExitDataLength.getValue();
	}

	/**
	 * Setter for mqTotalExitDataLength attribute.
	 * @param mqTotalExitDataLength the new value of mqTotalExitDataLength
	 */
	public void setMqTotalExitDataLength(int mqTotalExitDataLength) {
		this.mqTotalExitDataLength.setValue(mqTotalExitDataLength);
	}
	/**
	 * Gets the reference for attribute mqTotalExitNameLength.
	 * @return the mqTotalExitNameLength attribute reference
	 */
	public ElementaryRangeReference getMqTotalExitNameLengthReference() {
		return mqTotalExitNameLength.getReference();
	}

	/**
	 * Getter for mqTotalExitNameLength attribute.
	 * @return mqTotalExitNameLength attribute
	 */
	public int getMqTotalExitNameLength() {
		return mqTotalExitNameLength.getValue();
	}

	/**
	 * Setter for mqTotalExitNameLength attribute.
	 * @param mqTotalExitNameLength the new value of mqTotalExitNameLength
	 */
	public void setMqTotalExitNameLength(int mqTotalExitNameLength) {
		this.mqTotalExitNameLength.setValue(mqTotalExitNameLength);
	}
	/**
	 * Gets the reference for attribute mqTpNameLength.
	 * @return the mqTpNameLength attribute reference
	 */
	public ElementaryRangeReference getMqTpNameLengthReference() {
		return mqTpNameLength.getReference();
	}

	/**
	 * Getter for mqTpNameLength attribute.
	 * @return mqTpNameLength attribute
	 */
	public int getMqTpNameLength() {
		return mqTpNameLength.getValue();
	}

	/**
	 * Setter for mqTpNameLength attribute.
	 * @param mqTpNameLength the new value of mqTpNameLength
	 */
	public void setMqTpNameLength(int mqTpNameLength) {
		this.mqTpNameLength.setValue(mqTpNameLength);
	}
	/**
	 * Gets the reference for attribute mqTpipeNameLength.
	 * @return the mqTpipeNameLength attribute reference
	 */
	public ElementaryRangeReference getMqTpipeNameLengthReference() {
		return mqTpipeNameLength.getReference();
	}

	/**
	 * Getter for mqTpipeNameLength attribute.
	 * @return mqTpipeNameLength attribute
	 */
	public int getMqTpipeNameLength() {
		return mqTpipeNameLength.getValue();
	}

	/**
	 * Setter for mqTpipeNameLength attribute.
	 * @param mqTpipeNameLength the new value of mqTpipeNameLength
	 */
	public void setMqTpipeNameLength(int mqTpipeNameLength) {
		this.mqTpipeNameLength.setValue(mqTpipeNameLength);
	}
	/**
	 * Gets the reference for attribute mqTranInstanceIdLength.
	 * @return the mqTranInstanceIdLength attribute reference
	 */
	public ElementaryRangeReference getMqTranInstanceIdLengthReference() {
		return mqTranInstanceIdLength.getReference();
	}

	/**
	 * Getter for mqTranInstanceIdLength attribute.
	 * @return mqTranInstanceIdLength attribute
	 */
	public int getMqTranInstanceIdLength() {
		return mqTranInstanceIdLength.getValue();
	}

	/**
	 * Setter for mqTranInstanceIdLength attribute.
	 * @param mqTranInstanceIdLength the new value of mqTranInstanceIdLength
	 */
	public void setMqTranInstanceIdLength(int mqTranInstanceIdLength) {
		this.mqTranInstanceIdLength.setValue(mqTranInstanceIdLength);
	}
	/**
	 * Gets the reference for attribute mqTransactionIdLength.
	 * @return the mqTransactionIdLength attribute reference
	 */
	public ElementaryRangeReference getMqTransactionIdLengthReference() {
		return mqTransactionIdLength.getReference();
	}

	/**
	 * Getter for mqTransactionIdLength attribute.
	 * @return mqTransactionIdLength attribute
	 */
	public int getMqTransactionIdLength() {
		return mqTransactionIdLength.getValue();
	}

	/**
	 * Setter for mqTransactionIdLength attribute.
	 * @param mqTransactionIdLength the new value of mqTransactionIdLength
	 */
	public void setMqTransactionIdLength(int mqTransactionIdLength) {
		this.mqTransactionIdLength.setValue(mqTransactionIdLength);
	}
	/**
	 * Gets the reference for attribute mqTriggerDataLength.
	 * @return the mqTriggerDataLength attribute reference
	 */
	public ElementaryRangeReference getMqTriggerDataLengthReference() {
		return mqTriggerDataLength.getReference();
	}

	/**
	 * Getter for mqTriggerDataLength attribute.
	 * @return mqTriggerDataLength attribute
	 */
	public int getMqTriggerDataLength() {
		return mqTriggerDataLength.getValue();
	}

	/**
	 * Setter for mqTriggerDataLength attribute.
	 * @param mqTriggerDataLength the new value of mqTriggerDataLength
	 */
	public void setMqTriggerDataLength(int mqTriggerDataLength) {
		this.mqTriggerDataLength.setValue(mqTriggerDataLength);
	}
	/**
	 * Gets the reference for attribute mqTriggerProgramNameLength.
	 * @return the mqTriggerProgramNameLength attribute reference
	 */
	public ElementaryRangeReference getMqTriggerProgramNameLengthReference() {
		return mqTriggerProgramNameLength.getReference();
	}

	/**
	 * Getter for mqTriggerProgramNameLength attribute.
	 * @return mqTriggerProgramNameLength attribute
	 */
	public int getMqTriggerProgramNameLength() {
		return mqTriggerProgramNameLength.getValue();
	}

	/**
	 * Setter for mqTriggerProgramNameLength attribute.
	 * @param mqTriggerProgramNameLength the new value of mqTriggerProgramNameLength
	 */
	public void setMqTriggerProgramNameLength(int mqTriggerProgramNameLength) {
		this.mqTriggerProgramNameLength.setValue(mqTriggerProgramNameLength);
	}
	/**
	 * Gets the reference for attribute mqTriggerTermIdLength.
	 * @return the mqTriggerTermIdLength attribute reference
	 */
	public ElementaryRangeReference getMqTriggerTermIdLengthReference() {
		return mqTriggerTermIdLength.getReference();
	}

	/**
	 * Getter for mqTriggerTermIdLength attribute.
	 * @return mqTriggerTermIdLength attribute
	 */
	public int getMqTriggerTermIdLength() {
		return mqTriggerTermIdLength.getValue();
	}

	/**
	 * Setter for mqTriggerTermIdLength attribute.
	 * @param mqTriggerTermIdLength the new value of mqTriggerTermIdLength
	 */
	public void setMqTriggerTermIdLength(int mqTriggerTermIdLength) {
		this.mqTriggerTermIdLength.setValue(mqTriggerTermIdLength);
	}
	/**
	 * Gets the reference for attribute mqTriggerTransIdLength.
	 * @return the mqTriggerTransIdLength attribute reference
	 */
	public ElementaryRangeReference getMqTriggerTransIdLengthReference() {
		return mqTriggerTransIdLength.getReference();
	}

	/**
	 * Getter for mqTriggerTransIdLength attribute.
	 * @return mqTriggerTransIdLength attribute
	 */
	public int getMqTriggerTransIdLength() {
		return mqTriggerTransIdLength.getValue();
	}

	/**
	 * Setter for mqTriggerTransIdLength attribute.
	 * @param mqTriggerTransIdLength the new value of mqTriggerTransIdLength
	 */
	public void setMqTriggerTransIdLength(int mqTriggerTransIdLength) {
		this.mqTriggerTransIdLength.setValue(mqTriggerTransIdLength);
	}
	/**
	 * Gets the reference for attribute mqUserIdLength.
	 * @return the mqUserIdLength attribute reference
	 */
	public ElementaryRangeReference getMqUserIdLengthReference() {
		return mqUserIdLength.getReference();
	}

	/**
	 * Getter for mqUserIdLength attribute.
	 * @return mqUserIdLength attribute
	 */
	public int getMqUserIdLength() {
		return mqUserIdLength.getValue();
	}

	/**
	 * Setter for mqUserIdLength attribute.
	 * @param mqUserIdLength the new value of mqUserIdLength
	 */
	public void setMqUserIdLength(int mqUserIdLength) {
		this.mqUserIdLength.setValue(mqUserIdLength);
	}
	/**
	 * Gets the reference for attribute mqVersionLength.
	 * @return the mqVersionLength attribute reference
	 */
	public ElementaryRangeReference getMqVersionLengthReference() {
		return mqVersionLength.getReference();
	}

	/**
	 * Getter for mqVersionLength attribute.
	 * @return mqVersionLength attribute
	 */
	public int getMqVersionLength() {
		return mqVersionLength.getValue();
	}

	/**
	 * Setter for mqVersionLength attribute.
	 * @param mqVersionLength the new value of mqVersionLength
	 */
	public void setMqVersionLength(int mqVersionLength) {
		this.mqVersionLength.setValue(mqVersionLength);
	}
	/**
	 * Gets the reference for attribute mqXcfGroupNameLength.
	 * @return the mqXcfGroupNameLength attribute reference
	 */
	public ElementaryRangeReference getMqXcfGroupNameLengthReference() {
		return mqXcfGroupNameLength.getReference();
	}

	/**
	 * Getter for mqXcfGroupNameLength attribute.
	 * @return mqXcfGroupNameLength attribute
	 */
	public int getMqXcfGroupNameLength() {
		return mqXcfGroupNameLength.getValue();
	}

	/**
	 * Setter for mqXcfGroupNameLength attribute.
	 * @param mqXcfGroupNameLength the new value of mqXcfGroupNameLength
	 */
	public void setMqXcfGroupNameLength(int mqXcfGroupNameLength) {
		this.mqXcfGroupNameLength.setValue(mqXcfGroupNameLength);
	}
	/**
	 * Gets the reference for attribute mqXcfMemberNameLength.
	 * @return the mqXcfMemberNameLength attribute reference
	 */
	public ElementaryRangeReference getMqXcfMemberNameLengthReference() {
		return mqXcfMemberNameLength.getReference();
	}

	/**
	 * Getter for mqXcfMemberNameLength attribute.
	 * @return mqXcfMemberNameLength attribute
	 */
	public int getMqXcfMemberNameLength() {
		return mqXcfMemberNameLength.getValue();
	}

	/**
	 * Setter for mqXcfMemberNameLength attribute.
	 * @param mqXcfMemberNameLength the new value of mqXcfMemberNameLength
	 */
	public void setMqXcfMemberNameLength(int mqXcfMemberNameLength) {
		this.mqXcfMemberNameLength.setValue(mqXcfMemberNameLength);
	}
	/**
	 * Gets the reference for attribute mqSmdsNameLength.
	 * @return the mqSmdsNameLength attribute reference
	 */
	public ElementaryRangeReference getMqSmdsNameLengthReference() {
		return mqSmdsNameLength.getReference();
	}

	/**
	 * Getter for mqSmdsNameLength attribute.
	 * @return mqSmdsNameLength attribute
	 */
	public int getMqSmdsNameLength() {
		return mqSmdsNameLength.getValue();
	}

	/**
	 * Setter for mqSmdsNameLength attribute.
	 * @param mqSmdsNameLength the new value of mqSmdsNameLength
	 */
	public void setMqSmdsNameLength(int mqSmdsNameLength) {
		this.mqSmdsNameLength.setValue(mqSmdsNameLength);
	}
	/**
	 * Gets the reference for attribute mqChlauthDescLength.
	 * @return the mqChlauthDescLength attribute reference
	 */
	public ElementaryRangeReference getMqChlauthDescLengthReference() {
		return mqChlauthDescLength.getReference();
	}

	/**
	 * Getter for mqChlauthDescLength attribute.
	 * @return mqChlauthDescLength attribute
	 */
	public int getMqChlauthDescLength() {
		return mqChlauthDescLength.getValue();
	}

	/**
	 * Setter for mqChlauthDescLength attribute.
	 * @param mqChlauthDescLength the new value of mqChlauthDescLength
	 */
	public void setMqChlauthDescLength(int mqChlauthDescLength) {
		this.mqChlauthDescLength.setValue(mqChlauthDescLength);
	}
	/**
	 * Gets the reference for attribute mqCustomLength.
	 * @return the mqCustomLength attribute reference
	 */
	public ElementaryRangeReference getMqCustomLengthReference() {
		return mqCustomLength.getReference();
	}

	/**
	 * Getter for mqCustomLength attribute.
	 * @return mqCustomLength attribute
	 */
	public int getMqCustomLength() {
		return mqCustomLength.getValue();
	}

	/**
	 * Setter for mqCustomLength attribute.
	 * @param mqCustomLength the new value of mqCustomLength
	 */
	public void setMqCustomLength(int mqCustomLength) {
		this.mqCustomLength.setValue(mqCustomLength);
	}
	/**
	 * Gets the reference for attribute mqSuiteBSize.
	 * @return the mqSuiteBSize attribute reference
	 */
	public ElementaryRangeReference getMqSuiteBSizeReference() {
		return mqSuiteBSize.getReference();
	}

	/**
	 * Getter for mqSuiteBSize attribute.
	 * @return mqSuiteBSize attribute
	 */
	public int getMqSuiteBSize() {
		return mqSuiteBSize.getValue();
	}

	/**
	 * Setter for mqSuiteBSize attribute.
	 * @param mqSuiteBSize the new value of mqSuiteBSize
	 */
	public void setMqSuiteBSize(int mqSuiteBSize) {
		this.mqSuiteBSize.setValue(mqSuiteBSize);
	}
	/**
	 * Gets the reference for attribute mqCertLabelLength.
	 * @return the mqCertLabelLength attribute reference
	 */
	public ElementaryRangeReference getMqCertLabelLengthReference() {
		return mqCertLabelLength.getReference();
	}

	/**
	 * Getter for mqCertLabelLength attribute.
	 * @return mqCertLabelLength attribute
	 */
	public int getMqCertLabelLength() {
		return mqCertLabelLength.getValue();
	}

	/**
	 * Setter for mqCertLabelLength attribute.
	 * @param mqCertLabelLength the new value of mqCertLabelLength
	 */
	public void setMqCertLabelLength(int mqCertLabelLength) {
		this.mqCertLabelLength.setValue(mqCertLabelLength);
	}
	/**
	 * Gets the reference for attribute mqccOk.
	 * @return the mqccOk attribute reference
	 */
	public ElementaryRangeReference getMqccOkReference() {
		return mqccOk.getReference();
	}

	/**
	 * Getter for mqccOk attribute.
	 * @return mqccOk attribute
	 */
	public int getMqccOk() {
		return mqccOk.getValue();
	}

	/**
	 * Setter for mqccOk attribute.
	 * @param mqccOk the new value of mqccOk
	 */
	public void setMqccOk(int mqccOk) {
		this.mqccOk.setValue(mqccOk);
	}
	/**
	 * Gets the reference for attribute mqccWarning.
	 * @return the mqccWarning attribute reference
	 */
	public ElementaryRangeReference getMqccWarningReference() {
		return mqccWarning.getReference();
	}

	/**
	 * Getter for mqccWarning attribute.
	 * @return mqccWarning attribute
	 */
	public int getMqccWarning() {
		return mqccWarning.getValue();
	}

	/**
	 * Setter for mqccWarning attribute.
	 * @param mqccWarning the new value of mqccWarning
	 */
	public void setMqccWarning(int mqccWarning) {
		this.mqccWarning.setValue(mqccWarning);
	}
	/**
	 * Gets the reference for attribute mqccFailed.
	 * @return the mqccFailed attribute reference
	 */
	public ElementaryRangeReference getMqccFailedReference() {
		return mqccFailed.getReference();
	}

	/**
	 * Getter for mqccFailed attribute.
	 * @return mqccFailed attribute
	 */
	public int getMqccFailed() {
		return mqccFailed.getValue();
	}

	/**
	 * Setter for mqccFailed attribute.
	 * @param mqccFailed the new value of mqccFailed
	 */
	public void setMqccFailed(int mqccFailed) {
		this.mqccFailed.setValue(mqccFailed);
	}
	/**
	 * Gets the reference for attribute mqccUnknown.
	 * @return the mqccUnknown attribute reference
	 */
	public ElementaryRangeReference getMqccUnknownReference() {
		return mqccUnknown.getReference();
	}

	/**
	 * Getter for mqccUnknown attribute.
	 * @return mqccUnknown attribute
	 */
	public int getMqccUnknown() {
		return mqccUnknown.getValue();
	}

	/**
	 * Setter for mqccUnknown attribute.
	 * @param mqccUnknown the new value of mqccUnknown
	 */
	public void setMqccUnknown(int mqccUnknown) {
		this.mqccUnknown.setValue(mqccUnknown);
	}
	/**
	 * Gets the reference for attribute mqrcNone.
	 * @return the mqrcNone attribute reference
	 */
	public ElementaryRangeReference getMqrcNoneReference() {
		return mqrcNone.getReference();
	}

	/**
	 * Getter for mqrcNone attribute.
	 * @return mqrcNone attribute
	 */
	public int getMqrcNone() {
		return mqrcNone.getValue();
	}

	/**
	 * Setter for mqrcNone attribute.
	 * @param mqrcNone the new value of mqrcNone
	 */
	public void setMqrcNone(int mqrcNone) {
		this.mqrcNone.setValue(mqrcNone);
	}
	/**
	 * Gets the reference for attribute mqrcApplFirst.
	 * @return the mqrcApplFirst attribute reference
	 */
	public ElementaryRangeReference getMqrcApplFirstReference() {
		return mqrcApplFirst.getReference();
	}

	/**
	 * Getter for mqrcApplFirst attribute.
	 * @return mqrcApplFirst attribute
	 */
	public int getMqrcApplFirst() {
		return mqrcApplFirst.getValue();
	}

	/**
	 * Setter for mqrcApplFirst attribute.
	 * @param mqrcApplFirst the new value of mqrcApplFirst
	 */
	public void setMqrcApplFirst(int mqrcApplFirst) {
		this.mqrcApplFirst.setValue(mqrcApplFirst);
	}
	/**
	 * Gets the reference for attribute mqrcApplLast.
	 * @return the mqrcApplLast attribute reference
	 */
	public ElementaryRangeReference getMqrcApplLastReference() {
		return mqrcApplLast.getReference();
	}

	/**
	 * Getter for mqrcApplLast attribute.
	 * @return mqrcApplLast attribute
	 */
	public int getMqrcApplLast() {
		return mqrcApplLast.getValue();
	}

	/**
	 * Setter for mqrcApplLast attribute.
	 * @param mqrcApplLast the new value of mqrcApplLast
	 */
	public void setMqrcApplLast(int mqrcApplLast) {
		this.mqrcApplLast.setValue(mqrcApplLast);
	}
	/**
	 * Gets the reference for attribute mqrcAliasBaseQTypeError.
	 * @return the mqrcAliasBaseQTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcAliasBaseQTypeErrorReference() {
		return mqrcAliasBaseQTypeError.getReference();
	}

	/**
	 * Getter for mqrcAliasBaseQTypeError attribute.
	 * @return mqrcAliasBaseQTypeError attribute
	 */
	public int getMqrcAliasBaseQTypeError() {
		return mqrcAliasBaseQTypeError.getValue();
	}

	/**
	 * Setter for mqrcAliasBaseQTypeError attribute.
	 * @param mqrcAliasBaseQTypeError the new value of mqrcAliasBaseQTypeError
	 */
	public void setMqrcAliasBaseQTypeError(int mqrcAliasBaseQTypeError) {
		this.mqrcAliasBaseQTypeError.setValue(mqrcAliasBaseQTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcAlreadyConnected.
	 * @return the mqrcAlreadyConnected attribute reference
	 */
	public ElementaryRangeReference getMqrcAlreadyConnectedReference() {
		return mqrcAlreadyConnected.getReference();
	}

	/**
	 * Getter for mqrcAlreadyConnected attribute.
	 * @return mqrcAlreadyConnected attribute
	 */
	public int getMqrcAlreadyConnected() {
		return mqrcAlreadyConnected.getValue();
	}

	/**
	 * Setter for mqrcAlreadyConnected attribute.
	 * @param mqrcAlreadyConnected the new value of mqrcAlreadyConnected
	 */
	public void setMqrcAlreadyConnected(int mqrcAlreadyConnected) {
		this.mqrcAlreadyConnected.setValue(mqrcAlreadyConnected);
	}
	/**
	 * Gets the reference for attribute mqrcBackedOut.
	 * @return the mqrcBackedOut attribute reference
	 */
	public ElementaryRangeReference getMqrcBackedOutReference() {
		return mqrcBackedOut.getReference();
	}

	/**
	 * Getter for mqrcBackedOut attribute.
	 * @return mqrcBackedOut attribute
	 */
	public int getMqrcBackedOut() {
		return mqrcBackedOut.getValue();
	}

	/**
	 * Setter for mqrcBackedOut attribute.
	 * @param mqrcBackedOut the new value of mqrcBackedOut
	 */
	public void setMqrcBackedOut(int mqrcBackedOut) {
		this.mqrcBackedOut.setValue(mqrcBackedOut);
	}
	/**
	 * Gets the reference for attribute mqrcBufferError.
	 * @return the mqrcBufferError attribute reference
	 */
	public ElementaryRangeReference getMqrcBufferErrorReference() {
		return mqrcBufferError.getReference();
	}

	/**
	 * Getter for mqrcBufferError attribute.
	 * @return mqrcBufferError attribute
	 */
	public int getMqrcBufferError() {
		return mqrcBufferError.getValue();
	}

	/**
	 * Setter for mqrcBufferError attribute.
	 * @param mqrcBufferError the new value of mqrcBufferError
	 */
	public void setMqrcBufferError(int mqrcBufferError) {
		this.mqrcBufferError.setValue(mqrcBufferError);
	}
	/**
	 * Gets the reference for attribute mqrcBufferLengthError.
	 * @return the mqrcBufferLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcBufferLengthErrorReference() {
		return mqrcBufferLengthError.getReference();
	}

	/**
	 * Getter for mqrcBufferLengthError attribute.
	 * @return mqrcBufferLengthError attribute
	 */
	public int getMqrcBufferLengthError() {
		return mqrcBufferLengthError.getValue();
	}

	/**
	 * Setter for mqrcBufferLengthError attribute.
	 * @param mqrcBufferLengthError the new value of mqrcBufferLengthError
	 */
	public void setMqrcBufferLengthError(int mqrcBufferLengthError) {
		this.mqrcBufferLengthError.setValue(mqrcBufferLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcCharAttrLengthError.
	 * @return the mqrcCharAttrLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcCharAttrLengthErrorReference() {
		return mqrcCharAttrLengthError.getReference();
	}

	/**
	 * Getter for mqrcCharAttrLengthError attribute.
	 * @return mqrcCharAttrLengthError attribute
	 */
	public int getMqrcCharAttrLengthError() {
		return mqrcCharAttrLengthError.getValue();
	}

	/**
	 * Setter for mqrcCharAttrLengthError attribute.
	 * @param mqrcCharAttrLengthError the new value of mqrcCharAttrLengthError
	 */
	public void setMqrcCharAttrLengthError(int mqrcCharAttrLengthError) {
		this.mqrcCharAttrLengthError.setValue(mqrcCharAttrLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcCharAttrsError.
	 * @return the mqrcCharAttrsError attribute reference
	 */
	public ElementaryRangeReference getMqrcCharAttrsErrorReference() {
		return mqrcCharAttrsError.getReference();
	}

	/**
	 * Getter for mqrcCharAttrsError attribute.
	 * @return mqrcCharAttrsError attribute
	 */
	public int getMqrcCharAttrsError() {
		return mqrcCharAttrsError.getValue();
	}

	/**
	 * Setter for mqrcCharAttrsError attribute.
	 * @param mqrcCharAttrsError the new value of mqrcCharAttrsError
	 */
	public void setMqrcCharAttrsError(int mqrcCharAttrsError) {
		this.mqrcCharAttrsError.setValue(mqrcCharAttrsError);
	}
	/**
	 * Gets the reference for attribute mqrcCharAttrsTooShort.
	 * @return the mqrcCharAttrsTooShort attribute reference
	 */
	public ElementaryRangeReference getMqrcCharAttrsTooShortReference() {
		return mqrcCharAttrsTooShort.getReference();
	}

	/**
	 * Getter for mqrcCharAttrsTooShort attribute.
	 * @return mqrcCharAttrsTooShort attribute
	 */
	public int getMqrcCharAttrsTooShort() {
		return mqrcCharAttrsTooShort.getValue();
	}

	/**
	 * Setter for mqrcCharAttrsTooShort attribute.
	 * @param mqrcCharAttrsTooShort the new value of mqrcCharAttrsTooShort
	 */
	public void setMqrcCharAttrsTooShort(int mqrcCharAttrsTooShort) {
		this.mqrcCharAttrsTooShort.setValue(mqrcCharAttrsTooShort);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionBroken.
	 * @return the mqrcConnectionBroken attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionBrokenReference() {
		return mqrcConnectionBroken.getReference();
	}

	/**
	 * Getter for mqrcConnectionBroken attribute.
	 * @return mqrcConnectionBroken attribute
	 */
	public int getMqrcConnectionBroken() {
		return mqrcConnectionBroken.getValue();
	}

	/**
	 * Setter for mqrcConnectionBroken attribute.
	 * @param mqrcConnectionBroken the new value of mqrcConnectionBroken
	 */
	public void setMqrcConnectionBroken(int mqrcConnectionBroken) {
		this.mqrcConnectionBroken.setValue(mqrcConnectionBroken);
	}
	/**
	 * Gets the reference for attribute mqrcDataLengthError.
	 * @return the mqrcDataLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcDataLengthErrorReference() {
		return mqrcDataLengthError.getReference();
	}

	/**
	 * Getter for mqrcDataLengthError attribute.
	 * @return mqrcDataLengthError attribute
	 */
	public int getMqrcDataLengthError() {
		return mqrcDataLengthError.getValue();
	}

	/**
	 * Setter for mqrcDataLengthError attribute.
	 * @param mqrcDataLengthError the new value of mqrcDataLengthError
	 */
	public void setMqrcDataLengthError(int mqrcDataLengthError) {
		this.mqrcDataLengthError.setValue(mqrcDataLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcDynamicQNameError.
	 * @return the mqrcDynamicQNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcDynamicQNameErrorReference() {
		return mqrcDynamicQNameError.getReference();
	}

	/**
	 * Getter for mqrcDynamicQNameError attribute.
	 * @return mqrcDynamicQNameError attribute
	 */
	public int getMqrcDynamicQNameError() {
		return mqrcDynamicQNameError.getValue();
	}

	/**
	 * Setter for mqrcDynamicQNameError attribute.
	 * @param mqrcDynamicQNameError the new value of mqrcDynamicQNameError
	 */
	public void setMqrcDynamicQNameError(int mqrcDynamicQNameError) {
		this.mqrcDynamicQNameError.setValue(mqrcDynamicQNameError);
	}
	/**
	 * Gets the reference for attribute mqrcEnvironmentError.
	 * @return the mqrcEnvironmentError attribute reference
	 */
	public ElementaryRangeReference getMqrcEnvironmentErrorReference() {
		return mqrcEnvironmentError.getReference();
	}

	/**
	 * Getter for mqrcEnvironmentError attribute.
	 * @return mqrcEnvironmentError attribute
	 */
	public int getMqrcEnvironmentError() {
		return mqrcEnvironmentError.getValue();
	}

	/**
	 * Setter for mqrcEnvironmentError attribute.
	 * @param mqrcEnvironmentError the new value of mqrcEnvironmentError
	 */
	public void setMqrcEnvironmentError(int mqrcEnvironmentError) {
		this.mqrcEnvironmentError.setValue(mqrcEnvironmentError);
	}
	/**
	 * Gets the reference for attribute mqrcExpiryError.
	 * @return the mqrcExpiryError attribute reference
	 */
	public ElementaryRangeReference getMqrcExpiryErrorReference() {
		return mqrcExpiryError.getReference();
	}

	/**
	 * Getter for mqrcExpiryError attribute.
	 * @return mqrcExpiryError attribute
	 */
	public int getMqrcExpiryError() {
		return mqrcExpiryError.getValue();
	}

	/**
	 * Setter for mqrcExpiryError attribute.
	 * @param mqrcExpiryError the new value of mqrcExpiryError
	 */
	public void setMqrcExpiryError(int mqrcExpiryError) {
		this.mqrcExpiryError.setValue(mqrcExpiryError);
	}
	/**
	 * Gets the reference for attribute mqrcFeedbackError.
	 * @return the mqrcFeedbackError attribute reference
	 */
	public ElementaryRangeReference getMqrcFeedbackErrorReference() {
		return mqrcFeedbackError.getReference();
	}

	/**
	 * Getter for mqrcFeedbackError attribute.
	 * @return mqrcFeedbackError attribute
	 */
	public int getMqrcFeedbackError() {
		return mqrcFeedbackError.getValue();
	}

	/**
	 * Setter for mqrcFeedbackError attribute.
	 * @param mqrcFeedbackError the new value of mqrcFeedbackError
	 */
	public void setMqrcFeedbackError(int mqrcFeedbackError) {
		this.mqrcFeedbackError.setValue(mqrcFeedbackError);
	}
	/**
	 * Gets the reference for attribute mqrcGetInhibited.
	 * @return the mqrcGetInhibited attribute reference
	 */
	public ElementaryRangeReference getMqrcGetInhibitedReference() {
		return mqrcGetInhibited.getReference();
	}

	/**
	 * Getter for mqrcGetInhibited attribute.
	 * @return mqrcGetInhibited attribute
	 */
	public int getMqrcGetInhibited() {
		return mqrcGetInhibited.getValue();
	}

	/**
	 * Setter for mqrcGetInhibited attribute.
	 * @param mqrcGetInhibited the new value of mqrcGetInhibited
	 */
	public void setMqrcGetInhibited(int mqrcGetInhibited) {
		this.mqrcGetInhibited.setValue(mqrcGetInhibited);
	}
	/**
	 * Gets the reference for attribute mqrcHandleNotAvailable.
	 * @return the mqrcHandleNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcHandleNotAvailableReference() {
		return mqrcHandleNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcHandleNotAvailable attribute.
	 * @return mqrcHandleNotAvailable attribute
	 */
	public int getMqrcHandleNotAvailable() {
		return mqrcHandleNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcHandleNotAvailable attribute.
	 * @param mqrcHandleNotAvailable the new value of mqrcHandleNotAvailable
	 */
	public void setMqrcHandleNotAvailable(int mqrcHandleNotAvailable) {
		this.mqrcHandleNotAvailable.setValue(mqrcHandleNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcHconnError.
	 * @return the mqrcHconnError attribute reference
	 */
	public ElementaryRangeReference getMqrcHconnErrorReference() {
		return mqrcHconnError.getReference();
	}

	/**
	 * Getter for mqrcHconnError attribute.
	 * @return mqrcHconnError attribute
	 */
	public int getMqrcHconnError() {
		return mqrcHconnError.getValue();
	}

	/**
	 * Setter for mqrcHconnError attribute.
	 * @param mqrcHconnError the new value of mqrcHconnError
	 */
	public void setMqrcHconnError(int mqrcHconnError) {
		this.mqrcHconnError.setValue(mqrcHconnError);
	}
	/**
	 * Gets the reference for attribute mqrcHobjError.
	 * @return the mqrcHobjError attribute reference
	 */
	public ElementaryRangeReference getMqrcHobjErrorReference() {
		return mqrcHobjError.getReference();
	}

	/**
	 * Getter for mqrcHobjError attribute.
	 * @return mqrcHobjError attribute
	 */
	public int getMqrcHobjError() {
		return mqrcHobjError.getValue();
	}

	/**
	 * Setter for mqrcHobjError attribute.
	 * @param mqrcHobjError the new value of mqrcHobjError
	 */
	public void setMqrcHobjError(int mqrcHobjError) {
		this.mqrcHobjError.setValue(mqrcHobjError);
	}
	/**
	 * Gets the reference for attribute mqrcInhibitValueError.
	 * @return the mqrcInhibitValueError attribute reference
	 */
	public ElementaryRangeReference getMqrcInhibitValueErrorReference() {
		return mqrcInhibitValueError.getReference();
	}

	/**
	 * Getter for mqrcInhibitValueError attribute.
	 * @return mqrcInhibitValueError attribute
	 */
	public int getMqrcInhibitValueError() {
		return mqrcInhibitValueError.getValue();
	}

	/**
	 * Setter for mqrcInhibitValueError attribute.
	 * @param mqrcInhibitValueError the new value of mqrcInhibitValueError
	 */
	public void setMqrcInhibitValueError(int mqrcInhibitValueError) {
		this.mqrcInhibitValueError.setValue(mqrcInhibitValueError);
	}
	/**
	 * Gets the reference for attribute mqrcIntAttrCountError.
	 * @return the mqrcIntAttrCountError attribute reference
	 */
	public ElementaryRangeReference getMqrcIntAttrCountErrorReference() {
		return mqrcIntAttrCountError.getReference();
	}

	/**
	 * Getter for mqrcIntAttrCountError attribute.
	 * @return mqrcIntAttrCountError attribute
	 */
	public int getMqrcIntAttrCountError() {
		return mqrcIntAttrCountError.getValue();
	}

	/**
	 * Setter for mqrcIntAttrCountError attribute.
	 * @param mqrcIntAttrCountError the new value of mqrcIntAttrCountError
	 */
	public void setMqrcIntAttrCountError(int mqrcIntAttrCountError) {
		this.mqrcIntAttrCountError.setValue(mqrcIntAttrCountError);
	}
	/**
	 * Gets the reference for attribute mqrcIntAttrCountTooSmall.
	 * @return the mqrcIntAttrCountTooSmall attribute reference
	 */
	public ElementaryRangeReference getMqrcIntAttrCountTooSmallReference() {
		return mqrcIntAttrCountTooSmall.getReference();
	}

	/**
	 * Getter for mqrcIntAttrCountTooSmall attribute.
	 * @return mqrcIntAttrCountTooSmall attribute
	 */
	public int getMqrcIntAttrCountTooSmall() {
		return mqrcIntAttrCountTooSmall.getValue();
	}

	/**
	 * Setter for mqrcIntAttrCountTooSmall attribute.
	 * @param mqrcIntAttrCountTooSmall the new value of mqrcIntAttrCountTooSmall
	 */
	public void setMqrcIntAttrCountTooSmall(int mqrcIntAttrCountTooSmall) {
		this.mqrcIntAttrCountTooSmall.setValue(mqrcIntAttrCountTooSmall);
	}
	/**
	 * Gets the reference for attribute mqrcIntAttrsArrayError.
	 * @return the mqrcIntAttrsArrayError attribute reference
	 */
	public ElementaryRangeReference getMqrcIntAttrsArrayErrorReference() {
		return mqrcIntAttrsArrayError.getReference();
	}

	/**
	 * Getter for mqrcIntAttrsArrayError attribute.
	 * @return mqrcIntAttrsArrayError attribute
	 */
	public int getMqrcIntAttrsArrayError() {
		return mqrcIntAttrsArrayError.getValue();
	}

	/**
	 * Setter for mqrcIntAttrsArrayError attribute.
	 * @param mqrcIntAttrsArrayError the new value of mqrcIntAttrsArrayError
	 */
	public void setMqrcIntAttrsArrayError(int mqrcIntAttrsArrayError) {
		this.mqrcIntAttrsArrayError.setValue(mqrcIntAttrsArrayError);
	}
	/**
	 * Gets the reference for attribute mqrcSyncpointLimitReached.
	 * @return the mqrcSyncpointLimitReached attribute reference
	 */
	public ElementaryRangeReference getMqrcSyncpointLimitReachedReference() {
		return mqrcSyncpointLimitReached.getReference();
	}

	/**
	 * Getter for mqrcSyncpointLimitReached attribute.
	 * @return mqrcSyncpointLimitReached attribute
	 */
	public int getMqrcSyncpointLimitReached() {
		return mqrcSyncpointLimitReached.getValue();
	}

	/**
	 * Setter for mqrcSyncpointLimitReached attribute.
	 * @param mqrcSyncpointLimitReached the new value of mqrcSyncpointLimitReached
	 */
	public void setMqrcSyncpointLimitReached(int mqrcSyncpointLimitReached) {
		this.mqrcSyncpointLimitReached.setValue(mqrcSyncpointLimitReached);
	}
	/**
	 * Gets the reference for attribute mqrcMaxConnsLimitReached.
	 * @return the mqrcMaxConnsLimitReached attribute reference
	 */
	public ElementaryRangeReference getMqrcMaxConnsLimitReachedReference() {
		return mqrcMaxConnsLimitReached.getReference();
	}

	/**
	 * Getter for mqrcMaxConnsLimitReached attribute.
	 * @return mqrcMaxConnsLimitReached attribute
	 */
	public int getMqrcMaxConnsLimitReached() {
		return mqrcMaxConnsLimitReached.getValue();
	}

	/**
	 * Setter for mqrcMaxConnsLimitReached attribute.
	 * @param mqrcMaxConnsLimitReached the new value of mqrcMaxConnsLimitReached
	 */
	public void setMqrcMaxConnsLimitReached(int mqrcMaxConnsLimitReached) {
		this.mqrcMaxConnsLimitReached.setValue(mqrcMaxConnsLimitReached);
	}
	/**
	 * Gets the reference for attribute mqrcMdError.
	 * @return the mqrcMdError attribute reference
	 */
	public ElementaryRangeReference getMqrcMdErrorReference() {
		return mqrcMdError.getReference();
	}

	/**
	 * Getter for mqrcMdError attribute.
	 * @return mqrcMdError attribute
	 */
	public int getMqrcMdError() {
		return mqrcMdError.getValue();
	}

	/**
	 * Setter for mqrcMdError attribute.
	 * @param mqrcMdError the new value of mqrcMdError
	 */
	public void setMqrcMdError(int mqrcMdError) {
		this.mqrcMdError.setValue(mqrcMdError);
	}
	/**
	 * Gets the reference for attribute mqrcMissingReplyToQ.
	 * @return the mqrcMissingReplyToQ attribute reference
	 */
	public ElementaryRangeReference getMqrcMissingReplyToQReference() {
		return mqrcMissingReplyToQ.getReference();
	}

	/**
	 * Getter for mqrcMissingReplyToQ attribute.
	 * @return mqrcMissingReplyToQ attribute
	 */
	public int getMqrcMissingReplyToQ() {
		return mqrcMissingReplyToQ.getValue();
	}

	/**
	 * Setter for mqrcMissingReplyToQ attribute.
	 * @param mqrcMissingReplyToQ the new value of mqrcMissingReplyToQ
	 */
	public void setMqrcMissingReplyToQ(int mqrcMissingReplyToQ) {
		this.mqrcMissingReplyToQ.setValue(mqrcMissingReplyToQ);
	}
	/**
	 * Gets the reference for attribute mqrcMsgTypeError.
	 * @return the mqrcMsgTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgTypeErrorReference() {
		return mqrcMsgTypeError.getReference();
	}

	/**
	 * Getter for mqrcMsgTypeError attribute.
	 * @return mqrcMsgTypeError attribute
	 */
	public int getMqrcMsgTypeError() {
		return mqrcMsgTypeError.getValue();
	}

	/**
	 * Setter for mqrcMsgTypeError attribute.
	 * @param mqrcMsgTypeError the new value of mqrcMsgTypeError
	 */
	public void setMqrcMsgTypeError(int mqrcMsgTypeError) {
		this.mqrcMsgTypeError.setValue(mqrcMsgTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcMsgTooBigForQ.
	 * @return the mqrcMsgTooBigForQ attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgTooBigForQReference() {
		return mqrcMsgTooBigForQ.getReference();
	}

	/**
	 * Getter for mqrcMsgTooBigForQ attribute.
	 * @return mqrcMsgTooBigForQ attribute
	 */
	public int getMqrcMsgTooBigForQ() {
		return mqrcMsgTooBigForQ.getValue();
	}

	/**
	 * Setter for mqrcMsgTooBigForQ attribute.
	 * @param mqrcMsgTooBigForQ the new value of mqrcMsgTooBigForQ
	 */
	public void setMqrcMsgTooBigForQ(int mqrcMsgTooBigForQ) {
		this.mqrcMsgTooBigForQ.setValue(mqrcMsgTooBigForQ);
	}
	/**
	 * Gets the reference for attribute mqrcMsgTooBigForQMgr.
	 * @return the mqrcMsgTooBigForQMgr attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgTooBigForQMgrReference() {
		return mqrcMsgTooBigForQMgr.getReference();
	}

	/**
	 * Getter for mqrcMsgTooBigForQMgr attribute.
	 * @return mqrcMsgTooBigForQMgr attribute
	 */
	public int getMqrcMsgTooBigForQMgr() {
		return mqrcMsgTooBigForQMgr.getValue();
	}

	/**
	 * Setter for mqrcMsgTooBigForQMgr attribute.
	 * @param mqrcMsgTooBigForQMgr the new value of mqrcMsgTooBigForQMgr
	 */
	public void setMqrcMsgTooBigForQMgr(int mqrcMsgTooBigForQMgr) {
		this.mqrcMsgTooBigForQMgr.setValue(mqrcMsgTooBigForQMgr);
	}
	/**
	 * Gets the reference for attribute mqrcNoMsgAvailable.
	 * @return the mqrcNoMsgAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcNoMsgAvailableReference() {
		return mqrcNoMsgAvailable.getReference();
	}

	/**
	 * Getter for mqrcNoMsgAvailable attribute.
	 * @return mqrcNoMsgAvailable attribute
	 */
	public int getMqrcNoMsgAvailable() {
		return mqrcNoMsgAvailable.getValue();
	}

	/**
	 * Setter for mqrcNoMsgAvailable attribute.
	 * @param mqrcNoMsgAvailable the new value of mqrcNoMsgAvailable
	 */
	public void setMqrcNoMsgAvailable(int mqrcNoMsgAvailable) {
		this.mqrcNoMsgAvailable.setValue(mqrcNoMsgAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcNoMsgUnderCursor.
	 * @return the mqrcNoMsgUnderCursor attribute reference
	 */
	public ElementaryRangeReference getMqrcNoMsgUnderCursorReference() {
		return mqrcNoMsgUnderCursor.getReference();
	}

	/**
	 * Getter for mqrcNoMsgUnderCursor attribute.
	 * @return mqrcNoMsgUnderCursor attribute
	 */
	public int getMqrcNoMsgUnderCursor() {
		return mqrcNoMsgUnderCursor.getValue();
	}

	/**
	 * Setter for mqrcNoMsgUnderCursor attribute.
	 * @param mqrcNoMsgUnderCursor the new value of mqrcNoMsgUnderCursor
	 */
	public void setMqrcNoMsgUnderCursor(int mqrcNoMsgUnderCursor) {
		this.mqrcNoMsgUnderCursor.setValue(mqrcNoMsgUnderCursor);
	}
	/**
	 * Gets the reference for attribute mqrcNotAuthorized.
	 * @return the mqrcNotAuthorized attribute reference
	 */
	public ElementaryRangeReference getMqrcNotAuthorizedReference() {
		return mqrcNotAuthorized.getReference();
	}

	/**
	 * Getter for mqrcNotAuthorized attribute.
	 * @return mqrcNotAuthorized attribute
	 */
	public int getMqrcNotAuthorized() {
		return mqrcNotAuthorized.getValue();
	}

	/**
	 * Setter for mqrcNotAuthorized attribute.
	 * @param mqrcNotAuthorized the new value of mqrcNotAuthorized
	 */
	public void setMqrcNotAuthorized(int mqrcNotAuthorized) {
		this.mqrcNotAuthorized.setValue(mqrcNotAuthorized);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForBrowse.
	 * @return the mqrcNotOpenForBrowse attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForBrowseReference() {
		return mqrcNotOpenForBrowse.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForBrowse attribute.
	 * @return mqrcNotOpenForBrowse attribute
	 */
	public int getMqrcNotOpenForBrowse() {
		return mqrcNotOpenForBrowse.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForBrowse attribute.
	 * @param mqrcNotOpenForBrowse the new value of mqrcNotOpenForBrowse
	 */
	public void setMqrcNotOpenForBrowse(int mqrcNotOpenForBrowse) {
		this.mqrcNotOpenForBrowse.setValue(mqrcNotOpenForBrowse);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForInput.
	 * @return the mqrcNotOpenForInput attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForInputReference() {
		return mqrcNotOpenForInput.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForInput attribute.
	 * @return mqrcNotOpenForInput attribute
	 */
	public int getMqrcNotOpenForInput() {
		return mqrcNotOpenForInput.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForInput attribute.
	 * @param mqrcNotOpenForInput the new value of mqrcNotOpenForInput
	 */
	public void setMqrcNotOpenForInput(int mqrcNotOpenForInput) {
		this.mqrcNotOpenForInput.setValue(mqrcNotOpenForInput);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForInquire.
	 * @return the mqrcNotOpenForInquire attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForInquireReference() {
		return mqrcNotOpenForInquire.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForInquire attribute.
	 * @return mqrcNotOpenForInquire attribute
	 */
	public int getMqrcNotOpenForInquire() {
		return mqrcNotOpenForInquire.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForInquire attribute.
	 * @param mqrcNotOpenForInquire the new value of mqrcNotOpenForInquire
	 */
	public void setMqrcNotOpenForInquire(int mqrcNotOpenForInquire) {
		this.mqrcNotOpenForInquire.setValue(mqrcNotOpenForInquire);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForOutput.
	 * @return the mqrcNotOpenForOutput attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForOutputReference() {
		return mqrcNotOpenForOutput.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForOutput attribute.
	 * @return mqrcNotOpenForOutput attribute
	 */
	public int getMqrcNotOpenForOutput() {
		return mqrcNotOpenForOutput.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForOutput attribute.
	 * @param mqrcNotOpenForOutput the new value of mqrcNotOpenForOutput
	 */
	public void setMqrcNotOpenForOutput(int mqrcNotOpenForOutput) {
		this.mqrcNotOpenForOutput.setValue(mqrcNotOpenForOutput);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForSet.
	 * @return the mqrcNotOpenForSet attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForSetReference() {
		return mqrcNotOpenForSet.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForSet attribute.
	 * @return mqrcNotOpenForSet attribute
	 */
	public int getMqrcNotOpenForSet() {
		return mqrcNotOpenForSet.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForSet attribute.
	 * @param mqrcNotOpenForSet the new value of mqrcNotOpenForSet
	 */
	public void setMqrcNotOpenForSet(int mqrcNotOpenForSet) {
		this.mqrcNotOpenForSet.setValue(mqrcNotOpenForSet);
	}
	/**
	 * Gets the reference for attribute mqrcObjectChanged.
	 * @return the mqrcObjectChanged attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectChangedReference() {
		return mqrcObjectChanged.getReference();
	}

	/**
	 * Getter for mqrcObjectChanged attribute.
	 * @return mqrcObjectChanged attribute
	 */
	public int getMqrcObjectChanged() {
		return mqrcObjectChanged.getValue();
	}

	/**
	 * Setter for mqrcObjectChanged attribute.
	 * @param mqrcObjectChanged the new value of mqrcObjectChanged
	 */
	public void setMqrcObjectChanged(int mqrcObjectChanged) {
		this.mqrcObjectChanged.setValue(mqrcObjectChanged);
	}
	/**
	 * Gets the reference for attribute mqrcObjectInUse.
	 * @return the mqrcObjectInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectInUseReference() {
		return mqrcObjectInUse.getReference();
	}

	/**
	 * Getter for mqrcObjectInUse attribute.
	 * @return mqrcObjectInUse attribute
	 */
	public int getMqrcObjectInUse() {
		return mqrcObjectInUse.getValue();
	}

	/**
	 * Setter for mqrcObjectInUse attribute.
	 * @param mqrcObjectInUse the new value of mqrcObjectInUse
	 */
	public void setMqrcObjectInUse(int mqrcObjectInUse) {
		this.mqrcObjectInUse.setValue(mqrcObjectInUse);
	}
	/**
	 * Gets the reference for attribute mqrcObjectTypeError.
	 * @return the mqrcObjectTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectTypeErrorReference() {
		return mqrcObjectTypeError.getReference();
	}

	/**
	 * Getter for mqrcObjectTypeError attribute.
	 * @return mqrcObjectTypeError attribute
	 */
	public int getMqrcObjectTypeError() {
		return mqrcObjectTypeError.getValue();
	}

	/**
	 * Setter for mqrcObjectTypeError attribute.
	 * @param mqrcObjectTypeError the new value of mqrcObjectTypeError
	 */
	public void setMqrcObjectTypeError(int mqrcObjectTypeError) {
		this.mqrcObjectTypeError.setValue(mqrcObjectTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcOdError.
	 * @return the mqrcOdError attribute reference
	 */
	public ElementaryRangeReference getMqrcOdErrorReference() {
		return mqrcOdError.getReference();
	}

	/**
	 * Getter for mqrcOdError attribute.
	 * @return mqrcOdError attribute
	 */
	public int getMqrcOdError() {
		return mqrcOdError.getValue();
	}

	/**
	 * Setter for mqrcOdError attribute.
	 * @param mqrcOdError the new value of mqrcOdError
	 */
	public void setMqrcOdError(int mqrcOdError) {
		this.mqrcOdError.setValue(mqrcOdError);
	}
	/**
	 * Gets the reference for attribute mqrcOptionNotValidForType.
	 * @return the mqrcOptionNotValidForType attribute reference
	 */
	public ElementaryRangeReference getMqrcOptionNotValidForTypeReference() {
		return mqrcOptionNotValidForType.getReference();
	}

	/**
	 * Getter for mqrcOptionNotValidForType attribute.
	 * @return mqrcOptionNotValidForType attribute
	 */
	public int getMqrcOptionNotValidForType() {
		return mqrcOptionNotValidForType.getValue();
	}

	/**
	 * Setter for mqrcOptionNotValidForType attribute.
	 * @param mqrcOptionNotValidForType the new value of mqrcOptionNotValidForType
	 */
	public void setMqrcOptionNotValidForType(int mqrcOptionNotValidForType) {
		this.mqrcOptionNotValidForType.setValue(mqrcOptionNotValidForType);
	}
	/**
	 * Gets the reference for attribute mqrcOptionsError.
	 * @return the mqrcOptionsError attribute reference
	 */
	public ElementaryRangeReference getMqrcOptionsErrorReference() {
		return mqrcOptionsError.getReference();
	}

	/**
	 * Getter for mqrcOptionsError attribute.
	 * @return mqrcOptionsError attribute
	 */
	public int getMqrcOptionsError() {
		return mqrcOptionsError.getValue();
	}

	/**
	 * Setter for mqrcOptionsError attribute.
	 * @param mqrcOptionsError the new value of mqrcOptionsError
	 */
	public void setMqrcOptionsError(int mqrcOptionsError) {
		this.mqrcOptionsError.setValue(mqrcOptionsError);
	}
	/**
	 * Gets the reference for attribute mqrcPersistenceError.
	 * @return the mqrcPersistenceError attribute reference
	 */
	public ElementaryRangeReference getMqrcPersistenceErrorReference() {
		return mqrcPersistenceError.getReference();
	}

	/**
	 * Getter for mqrcPersistenceError attribute.
	 * @return mqrcPersistenceError attribute
	 */
	public int getMqrcPersistenceError() {
		return mqrcPersistenceError.getValue();
	}

	/**
	 * Setter for mqrcPersistenceError attribute.
	 * @param mqrcPersistenceError the new value of mqrcPersistenceError
	 */
	public void setMqrcPersistenceError(int mqrcPersistenceError) {
		this.mqrcPersistenceError.setValue(mqrcPersistenceError);
	}
	/**
	 * Gets the reference for attribute mqrcPersistentNotAllowed.
	 * @return the mqrcPersistentNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcPersistentNotAllowedReference() {
		return mqrcPersistentNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcPersistentNotAllowed attribute.
	 * @return mqrcPersistentNotAllowed attribute
	 */
	public int getMqrcPersistentNotAllowed() {
		return mqrcPersistentNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcPersistentNotAllowed attribute.
	 * @param mqrcPersistentNotAllowed the new value of mqrcPersistentNotAllowed
	 */
	public void setMqrcPersistentNotAllowed(int mqrcPersistentNotAllowed) {
		this.mqrcPersistentNotAllowed.setValue(mqrcPersistentNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcPriorityExceedsMaximum.
	 * @return the mqrcPriorityExceedsMaximum attribute reference
	 */
	public ElementaryRangeReference getMqrcPriorityExceedsMaximumReference() {
		return mqrcPriorityExceedsMaximum.getReference();
	}

	/**
	 * Getter for mqrcPriorityExceedsMaximum attribute.
	 * @return mqrcPriorityExceedsMaximum attribute
	 */
	public int getMqrcPriorityExceedsMaximum() {
		return mqrcPriorityExceedsMaximum.getValue();
	}

	/**
	 * Setter for mqrcPriorityExceedsMaximum attribute.
	 * @param mqrcPriorityExceedsMaximum the new value of mqrcPriorityExceedsMaximum
	 */
	public void setMqrcPriorityExceedsMaximum(int mqrcPriorityExceedsMaximum) {
		this.mqrcPriorityExceedsMaximum.setValue(mqrcPriorityExceedsMaximum);
	}
	/**
	 * Gets the reference for attribute mqrcPriorityError.
	 * @return the mqrcPriorityError attribute reference
	 */
	public ElementaryRangeReference getMqrcPriorityErrorReference() {
		return mqrcPriorityError.getReference();
	}

	/**
	 * Getter for mqrcPriorityError attribute.
	 * @return mqrcPriorityError attribute
	 */
	public int getMqrcPriorityError() {
		return mqrcPriorityError.getValue();
	}

	/**
	 * Setter for mqrcPriorityError attribute.
	 * @param mqrcPriorityError the new value of mqrcPriorityError
	 */
	public void setMqrcPriorityError(int mqrcPriorityError) {
		this.mqrcPriorityError.setValue(mqrcPriorityError);
	}
	/**
	 * Gets the reference for attribute mqrcPutInhibited.
	 * @return the mqrcPutInhibited attribute reference
	 */
	public ElementaryRangeReference getMqrcPutInhibitedReference() {
		return mqrcPutInhibited.getReference();
	}

	/**
	 * Getter for mqrcPutInhibited attribute.
	 * @return mqrcPutInhibited attribute
	 */
	public int getMqrcPutInhibited() {
		return mqrcPutInhibited.getValue();
	}

	/**
	 * Setter for mqrcPutInhibited attribute.
	 * @param mqrcPutInhibited the new value of mqrcPutInhibited
	 */
	public void setMqrcPutInhibited(int mqrcPutInhibited) {
		this.mqrcPutInhibited.setValue(mqrcPutInhibited);
	}
	/**
	 * Gets the reference for attribute mqrcQDeleted.
	 * @return the mqrcQDeleted attribute reference
	 */
	public ElementaryRangeReference getMqrcQDeletedReference() {
		return mqrcQDeleted.getReference();
	}

	/**
	 * Getter for mqrcQDeleted attribute.
	 * @return mqrcQDeleted attribute
	 */
	public int getMqrcQDeleted() {
		return mqrcQDeleted.getValue();
	}

	/**
	 * Setter for mqrcQDeleted attribute.
	 * @param mqrcQDeleted the new value of mqrcQDeleted
	 */
	public void setMqrcQDeleted(int mqrcQDeleted) {
		this.mqrcQDeleted.setValue(mqrcQDeleted);
	}
	/**
	 * Gets the reference for attribute mqrcQFull.
	 * @return the mqrcQFull attribute reference
	 */
	public ElementaryRangeReference getMqrcQFullReference() {
		return mqrcQFull.getReference();
	}

	/**
	 * Getter for mqrcQFull attribute.
	 * @return mqrcQFull attribute
	 */
	public int getMqrcQFull() {
		return mqrcQFull.getValue();
	}

	/**
	 * Setter for mqrcQFull attribute.
	 * @param mqrcQFull the new value of mqrcQFull
	 */
	public void setMqrcQFull(int mqrcQFull) {
		this.mqrcQFull.setValue(mqrcQFull);
	}
	/**
	 * Gets the reference for attribute mqrcQNotEmpty.
	 * @return the mqrcQNotEmpty attribute reference
	 */
	public ElementaryRangeReference getMqrcQNotEmptyReference() {
		return mqrcQNotEmpty.getReference();
	}

	/**
	 * Getter for mqrcQNotEmpty attribute.
	 * @return mqrcQNotEmpty attribute
	 */
	public int getMqrcQNotEmpty() {
		return mqrcQNotEmpty.getValue();
	}

	/**
	 * Setter for mqrcQNotEmpty attribute.
	 * @param mqrcQNotEmpty the new value of mqrcQNotEmpty
	 */
	public void setMqrcQNotEmpty(int mqrcQNotEmpty) {
		this.mqrcQNotEmpty.setValue(mqrcQNotEmpty);
	}
	/**
	 * Gets the reference for attribute mqrcQSpaceNotAvailable.
	 * @return the mqrcQSpaceNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcQSpaceNotAvailableReference() {
		return mqrcQSpaceNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcQSpaceNotAvailable attribute.
	 * @return mqrcQSpaceNotAvailable attribute
	 */
	public int getMqrcQSpaceNotAvailable() {
		return mqrcQSpaceNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcQSpaceNotAvailable attribute.
	 * @param mqrcQSpaceNotAvailable the new value of mqrcQSpaceNotAvailable
	 */
	public void setMqrcQSpaceNotAvailable(int mqrcQSpaceNotAvailable) {
		this.mqrcQSpaceNotAvailable.setValue(mqrcQSpaceNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcQTypeError.
	 * @return the mqrcQTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcQTypeErrorReference() {
		return mqrcQTypeError.getReference();
	}

	/**
	 * Getter for mqrcQTypeError attribute.
	 * @return mqrcQTypeError attribute
	 */
	public int getMqrcQTypeError() {
		return mqrcQTypeError.getValue();
	}

	/**
	 * Setter for mqrcQTypeError attribute.
	 * @param mqrcQTypeError the new value of mqrcQTypeError
	 */
	public void setMqrcQTypeError(int mqrcQTypeError) {
		this.mqrcQTypeError.setValue(mqrcQTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcQMgrNameError.
	 * @return the mqrcQMgrNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcQMgrNameErrorReference() {
		return mqrcQMgrNameError.getReference();
	}

	/**
	 * Getter for mqrcQMgrNameError attribute.
	 * @return mqrcQMgrNameError attribute
	 */
	public int getMqrcQMgrNameError() {
		return mqrcQMgrNameError.getValue();
	}

	/**
	 * Setter for mqrcQMgrNameError attribute.
	 * @param mqrcQMgrNameError the new value of mqrcQMgrNameError
	 */
	public void setMqrcQMgrNameError(int mqrcQMgrNameError) {
		this.mqrcQMgrNameError.setValue(mqrcQMgrNameError);
	}
	/**
	 * Gets the reference for attribute mqrcQMgrNotAvailable.
	 * @return the mqrcQMgrNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcQMgrNotAvailableReference() {
		return mqrcQMgrNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcQMgrNotAvailable attribute.
	 * @return mqrcQMgrNotAvailable attribute
	 */
	public int getMqrcQMgrNotAvailable() {
		return mqrcQMgrNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcQMgrNotAvailable attribute.
	 * @param mqrcQMgrNotAvailable the new value of mqrcQMgrNotAvailable
	 */
	public void setMqrcQMgrNotAvailable(int mqrcQMgrNotAvailable) {
		this.mqrcQMgrNotAvailable.setValue(mqrcQMgrNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcReportOptionsError.
	 * @return the mqrcReportOptionsError attribute reference
	 */
	public ElementaryRangeReference getMqrcReportOptionsErrorReference() {
		return mqrcReportOptionsError.getReference();
	}

	/**
	 * Getter for mqrcReportOptionsError attribute.
	 * @return mqrcReportOptionsError attribute
	 */
	public int getMqrcReportOptionsError() {
		return mqrcReportOptionsError.getValue();
	}

	/**
	 * Setter for mqrcReportOptionsError attribute.
	 * @param mqrcReportOptionsError the new value of mqrcReportOptionsError
	 */
	public void setMqrcReportOptionsError(int mqrcReportOptionsError) {
		this.mqrcReportOptionsError.setValue(mqrcReportOptionsError);
	}
	/**
	 * Gets the reference for attribute mqrcSecondMarkNotAllowed.
	 * @return the mqrcSecondMarkNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcSecondMarkNotAllowedReference() {
		return mqrcSecondMarkNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcSecondMarkNotAllowed attribute.
	 * @return mqrcSecondMarkNotAllowed attribute
	 */
	public int getMqrcSecondMarkNotAllowed() {
		return mqrcSecondMarkNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcSecondMarkNotAllowed attribute.
	 * @param mqrcSecondMarkNotAllowed the new value of mqrcSecondMarkNotAllowed
	 */
	public void setMqrcSecondMarkNotAllowed(int mqrcSecondMarkNotAllowed) {
		this.mqrcSecondMarkNotAllowed.setValue(mqrcSecondMarkNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcSecurityError.
	 * @return the mqrcSecurityError attribute reference
	 */
	public ElementaryRangeReference getMqrcSecurityErrorReference() {
		return mqrcSecurityError.getReference();
	}

	/**
	 * Getter for mqrcSecurityError attribute.
	 * @return mqrcSecurityError attribute
	 */
	public int getMqrcSecurityError() {
		return mqrcSecurityError.getValue();
	}

	/**
	 * Setter for mqrcSecurityError attribute.
	 * @param mqrcSecurityError the new value of mqrcSecurityError
	 */
	public void setMqrcSecurityError(int mqrcSecurityError) {
		this.mqrcSecurityError.setValue(mqrcSecurityError);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorCountError.
	 * @return the mqrcSelectorCountError attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorCountErrorReference() {
		return mqrcSelectorCountError.getReference();
	}

	/**
	 * Getter for mqrcSelectorCountError attribute.
	 * @return mqrcSelectorCountError attribute
	 */
	public int getMqrcSelectorCountError() {
		return mqrcSelectorCountError.getValue();
	}

	/**
	 * Setter for mqrcSelectorCountError attribute.
	 * @param mqrcSelectorCountError the new value of mqrcSelectorCountError
	 */
	public void setMqrcSelectorCountError(int mqrcSelectorCountError) {
		this.mqrcSelectorCountError.setValue(mqrcSelectorCountError);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorLimitExceeded.
	 * @return the mqrcSelectorLimitExceeded attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorLimitExceededReference() {
		return mqrcSelectorLimitExceeded.getReference();
	}

	/**
	 * Getter for mqrcSelectorLimitExceeded attribute.
	 * @return mqrcSelectorLimitExceeded attribute
	 */
	public int getMqrcSelectorLimitExceeded() {
		return mqrcSelectorLimitExceeded.getValue();
	}

	/**
	 * Setter for mqrcSelectorLimitExceeded attribute.
	 * @param mqrcSelectorLimitExceeded the new value of mqrcSelectorLimitExceeded
	 */
	public void setMqrcSelectorLimitExceeded(int mqrcSelectorLimitExceeded) {
		this.mqrcSelectorLimitExceeded.setValue(mqrcSelectorLimitExceeded);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorError.
	 * @return the mqrcSelectorError attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorErrorReference() {
		return mqrcSelectorError.getReference();
	}

	/**
	 * Getter for mqrcSelectorError attribute.
	 * @return mqrcSelectorError attribute
	 */
	public int getMqrcSelectorError() {
		return mqrcSelectorError.getValue();
	}

	/**
	 * Setter for mqrcSelectorError attribute.
	 * @param mqrcSelectorError the new value of mqrcSelectorError
	 */
	public void setMqrcSelectorError(int mqrcSelectorError) {
		this.mqrcSelectorError.setValue(mqrcSelectorError);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorNotForType.
	 * @return the mqrcSelectorNotForType attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorNotForTypeReference() {
		return mqrcSelectorNotForType.getReference();
	}

	/**
	 * Getter for mqrcSelectorNotForType attribute.
	 * @return mqrcSelectorNotForType attribute
	 */
	public int getMqrcSelectorNotForType() {
		return mqrcSelectorNotForType.getValue();
	}

	/**
	 * Setter for mqrcSelectorNotForType attribute.
	 * @param mqrcSelectorNotForType the new value of mqrcSelectorNotForType
	 */
	public void setMqrcSelectorNotForType(int mqrcSelectorNotForType) {
		this.mqrcSelectorNotForType.setValue(mqrcSelectorNotForType);
	}
	/**
	 * Gets the reference for attribute mqrcSignalOutstanding.
	 * @return the mqrcSignalOutstanding attribute reference
	 */
	public ElementaryRangeReference getMqrcSignalOutstandingReference() {
		return mqrcSignalOutstanding.getReference();
	}

	/**
	 * Getter for mqrcSignalOutstanding attribute.
	 * @return mqrcSignalOutstanding attribute
	 */
	public int getMqrcSignalOutstanding() {
		return mqrcSignalOutstanding.getValue();
	}

	/**
	 * Setter for mqrcSignalOutstanding attribute.
	 * @param mqrcSignalOutstanding the new value of mqrcSignalOutstanding
	 */
	public void setMqrcSignalOutstanding(int mqrcSignalOutstanding) {
		this.mqrcSignalOutstanding.setValue(mqrcSignalOutstanding);
	}
	/**
	 * Gets the reference for attribute mqrcSignalRequestAccepted.
	 * @return the mqrcSignalRequestAccepted attribute reference
	 */
	public ElementaryRangeReference getMqrcSignalRequestAcceptedReference() {
		return mqrcSignalRequestAccepted.getReference();
	}

	/**
	 * Getter for mqrcSignalRequestAccepted attribute.
	 * @return mqrcSignalRequestAccepted attribute
	 */
	public int getMqrcSignalRequestAccepted() {
		return mqrcSignalRequestAccepted.getValue();
	}

	/**
	 * Setter for mqrcSignalRequestAccepted attribute.
	 * @param mqrcSignalRequestAccepted the new value of mqrcSignalRequestAccepted
	 */
	public void setMqrcSignalRequestAccepted(int mqrcSignalRequestAccepted) {
		this.mqrcSignalRequestAccepted.setValue(mqrcSignalRequestAccepted);
	}
	/**
	 * Gets the reference for attribute mqrcStorageNotAvailable.
	 * @return the mqrcStorageNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcStorageNotAvailableReference() {
		return mqrcStorageNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcStorageNotAvailable attribute.
	 * @return mqrcStorageNotAvailable attribute
	 */
	public int getMqrcStorageNotAvailable() {
		return mqrcStorageNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcStorageNotAvailable attribute.
	 * @param mqrcStorageNotAvailable the new value of mqrcStorageNotAvailable
	 */
	public void setMqrcStorageNotAvailable(int mqrcStorageNotAvailable) {
		this.mqrcStorageNotAvailable.setValue(mqrcStorageNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcSyncpointNotAvailable.
	 * @return the mqrcSyncpointNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcSyncpointNotAvailableReference() {
		return mqrcSyncpointNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcSyncpointNotAvailable attribute.
	 * @return mqrcSyncpointNotAvailable attribute
	 */
	public int getMqrcSyncpointNotAvailable() {
		return mqrcSyncpointNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcSyncpointNotAvailable attribute.
	 * @param mqrcSyncpointNotAvailable the new value of mqrcSyncpointNotAvailable
	 */
	public void setMqrcSyncpointNotAvailable(int mqrcSyncpointNotAvailable) {
		this.mqrcSyncpointNotAvailable.setValue(mqrcSyncpointNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcTriggerControlError.
	 * @return the mqrcTriggerControlError attribute reference
	 */
	public ElementaryRangeReference getMqrcTriggerControlErrorReference() {
		return mqrcTriggerControlError.getReference();
	}

	/**
	 * Getter for mqrcTriggerControlError attribute.
	 * @return mqrcTriggerControlError attribute
	 */
	public int getMqrcTriggerControlError() {
		return mqrcTriggerControlError.getValue();
	}

	/**
	 * Setter for mqrcTriggerControlError attribute.
	 * @param mqrcTriggerControlError the new value of mqrcTriggerControlError
	 */
	public void setMqrcTriggerControlError(int mqrcTriggerControlError) {
		this.mqrcTriggerControlError.setValue(mqrcTriggerControlError);
	}
	/**
	 * Gets the reference for attribute mqrcTriggerDepthError.
	 * @return the mqrcTriggerDepthError attribute reference
	 */
	public ElementaryRangeReference getMqrcTriggerDepthErrorReference() {
		return mqrcTriggerDepthError.getReference();
	}

	/**
	 * Getter for mqrcTriggerDepthError attribute.
	 * @return mqrcTriggerDepthError attribute
	 */
	public int getMqrcTriggerDepthError() {
		return mqrcTriggerDepthError.getValue();
	}

	/**
	 * Setter for mqrcTriggerDepthError attribute.
	 * @param mqrcTriggerDepthError the new value of mqrcTriggerDepthError
	 */
	public void setMqrcTriggerDepthError(int mqrcTriggerDepthError) {
		this.mqrcTriggerDepthError.setValue(mqrcTriggerDepthError);
	}
	/**
	 * Gets the reference for attribute mqrcTriggerMsgPriorityErr.
	 * @return the mqrcTriggerMsgPriorityErr attribute reference
	 */
	public ElementaryRangeReference getMqrcTriggerMsgPriorityErrReference() {
		return mqrcTriggerMsgPriorityErr.getReference();
	}

	/**
	 * Getter for mqrcTriggerMsgPriorityErr attribute.
	 * @return mqrcTriggerMsgPriorityErr attribute
	 */
	public int getMqrcTriggerMsgPriorityErr() {
		return mqrcTriggerMsgPriorityErr.getValue();
	}

	/**
	 * Setter for mqrcTriggerMsgPriorityErr attribute.
	 * @param mqrcTriggerMsgPriorityErr the new value of mqrcTriggerMsgPriorityErr
	 */
	public void setMqrcTriggerMsgPriorityErr(int mqrcTriggerMsgPriorityErr) {
		this.mqrcTriggerMsgPriorityErr.setValue(mqrcTriggerMsgPriorityErr);
	}
	/**
	 * Gets the reference for attribute mqrcTriggerTypeError.
	 * @return the mqrcTriggerTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcTriggerTypeErrorReference() {
		return mqrcTriggerTypeError.getReference();
	}

	/**
	 * Getter for mqrcTriggerTypeError attribute.
	 * @return mqrcTriggerTypeError attribute
	 */
	public int getMqrcTriggerTypeError() {
		return mqrcTriggerTypeError.getValue();
	}

	/**
	 * Setter for mqrcTriggerTypeError attribute.
	 * @param mqrcTriggerTypeError the new value of mqrcTriggerTypeError
	 */
	public void setMqrcTriggerTypeError(int mqrcTriggerTypeError) {
		this.mqrcTriggerTypeError.setValue(mqrcTriggerTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcTruncatedMsgAccepted.
	 * @return the mqrcTruncatedMsgAccepted attribute reference
	 */
	public ElementaryRangeReference getMqrcTruncatedMsgAcceptedReference() {
		return mqrcTruncatedMsgAccepted.getReference();
	}

	/**
	 * Getter for mqrcTruncatedMsgAccepted attribute.
	 * @return mqrcTruncatedMsgAccepted attribute
	 */
	public int getMqrcTruncatedMsgAccepted() {
		return mqrcTruncatedMsgAccepted.getValue();
	}

	/**
	 * Setter for mqrcTruncatedMsgAccepted attribute.
	 * @param mqrcTruncatedMsgAccepted the new value of mqrcTruncatedMsgAccepted
	 */
	public void setMqrcTruncatedMsgAccepted(int mqrcTruncatedMsgAccepted) {
		this.mqrcTruncatedMsgAccepted.setValue(mqrcTruncatedMsgAccepted);
	}
	/**
	 * Gets the reference for attribute mqrcTruncatedMsgFailed.
	 * @return the mqrcTruncatedMsgFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcTruncatedMsgFailedReference() {
		return mqrcTruncatedMsgFailed.getReference();
	}

	/**
	 * Getter for mqrcTruncatedMsgFailed attribute.
	 * @return mqrcTruncatedMsgFailed attribute
	 */
	public int getMqrcTruncatedMsgFailed() {
		return mqrcTruncatedMsgFailed.getValue();
	}

	/**
	 * Setter for mqrcTruncatedMsgFailed attribute.
	 * @param mqrcTruncatedMsgFailed the new value of mqrcTruncatedMsgFailed
	 */
	public void setMqrcTruncatedMsgFailed(int mqrcTruncatedMsgFailed) {
		this.mqrcTruncatedMsgFailed.setValue(mqrcTruncatedMsgFailed);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownAliasBaseQ.
	 * @return the mqrcUnknownAliasBaseQ attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownAliasBaseQReference() {
		return mqrcUnknownAliasBaseQ.getReference();
	}

	/**
	 * Getter for mqrcUnknownAliasBaseQ attribute.
	 * @return mqrcUnknownAliasBaseQ attribute
	 */
	public int getMqrcUnknownAliasBaseQ() {
		return mqrcUnknownAliasBaseQ.getValue();
	}

	/**
	 * Setter for mqrcUnknownAliasBaseQ attribute.
	 * @param mqrcUnknownAliasBaseQ the new value of mqrcUnknownAliasBaseQ
	 */
	public void setMqrcUnknownAliasBaseQ(int mqrcUnknownAliasBaseQ) {
		this.mqrcUnknownAliasBaseQ.setValue(mqrcUnknownAliasBaseQ);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownObjectName.
	 * @return the mqrcUnknownObjectName attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownObjectNameReference() {
		return mqrcUnknownObjectName.getReference();
	}

	/**
	 * Getter for mqrcUnknownObjectName attribute.
	 * @return mqrcUnknownObjectName attribute
	 */
	public int getMqrcUnknownObjectName() {
		return mqrcUnknownObjectName.getValue();
	}

	/**
	 * Setter for mqrcUnknownObjectName attribute.
	 * @param mqrcUnknownObjectName the new value of mqrcUnknownObjectName
	 */
	public void setMqrcUnknownObjectName(int mqrcUnknownObjectName) {
		this.mqrcUnknownObjectName.setValue(mqrcUnknownObjectName);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownObjectQMgr.
	 * @return the mqrcUnknownObjectQMgr attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownObjectQMgrReference() {
		return mqrcUnknownObjectQMgr.getReference();
	}

	/**
	 * Getter for mqrcUnknownObjectQMgr attribute.
	 * @return mqrcUnknownObjectQMgr attribute
	 */
	public int getMqrcUnknownObjectQMgr() {
		return mqrcUnknownObjectQMgr.getValue();
	}

	/**
	 * Setter for mqrcUnknownObjectQMgr attribute.
	 * @param mqrcUnknownObjectQMgr the new value of mqrcUnknownObjectQMgr
	 */
	public void setMqrcUnknownObjectQMgr(int mqrcUnknownObjectQMgr) {
		this.mqrcUnknownObjectQMgr.setValue(mqrcUnknownObjectQMgr);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownRemoteQMgr.
	 * @return the mqrcUnknownRemoteQMgr attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownRemoteQMgrReference() {
		return mqrcUnknownRemoteQMgr.getReference();
	}

	/**
	 * Getter for mqrcUnknownRemoteQMgr attribute.
	 * @return mqrcUnknownRemoteQMgr attribute
	 */
	public int getMqrcUnknownRemoteQMgr() {
		return mqrcUnknownRemoteQMgr.getValue();
	}

	/**
	 * Setter for mqrcUnknownRemoteQMgr attribute.
	 * @param mqrcUnknownRemoteQMgr the new value of mqrcUnknownRemoteQMgr
	 */
	public void setMqrcUnknownRemoteQMgr(int mqrcUnknownRemoteQMgr) {
		this.mqrcUnknownRemoteQMgr.setValue(mqrcUnknownRemoteQMgr);
	}
	/**
	 * Gets the reference for attribute mqrcWaitIntervalError.
	 * @return the mqrcWaitIntervalError attribute reference
	 */
	public ElementaryRangeReference getMqrcWaitIntervalErrorReference() {
		return mqrcWaitIntervalError.getReference();
	}

	/**
	 * Getter for mqrcWaitIntervalError attribute.
	 * @return mqrcWaitIntervalError attribute
	 */
	public int getMqrcWaitIntervalError() {
		return mqrcWaitIntervalError.getValue();
	}

	/**
	 * Setter for mqrcWaitIntervalError attribute.
	 * @param mqrcWaitIntervalError the new value of mqrcWaitIntervalError
	 */
	public void setMqrcWaitIntervalError(int mqrcWaitIntervalError) {
		this.mqrcWaitIntervalError.setValue(mqrcWaitIntervalError);
	}
	/**
	 * Gets the reference for attribute mqrcXmitQTypeError.
	 * @return the mqrcXmitQTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcXmitQTypeErrorReference() {
		return mqrcXmitQTypeError.getReference();
	}

	/**
	 * Getter for mqrcXmitQTypeError attribute.
	 * @return mqrcXmitQTypeError attribute
	 */
	public int getMqrcXmitQTypeError() {
		return mqrcXmitQTypeError.getValue();
	}

	/**
	 * Setter for mqrcXmitQTypeError attribute.
	 * @param mqrcXmitQTypeError the new value of mqrcXmitQTypeError
	 */
	public void setMqrcXmitQTypeError(int mqrcXmitQTypeError) {
		this.mqrcXmitQTypeError.setValue(mqrcXmitQTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcXmitQUsageError.
	 * @return the mqrcXmitQUsageError attribute reference
	 */
	public ElementaryRangeReference getMqrcXmitQUsageErrorReference() {
		return mqrcXmitQUsageError.getReference();
	}

	/**
	 * Getter for mqrcXmitQUsageError attribute.
	 * @return mqrcXmitQUsageError attribute
	 */
	public int getMqrcXmitQUsageError() {
		return mqrcXmitQUsageError.getValue();
	}

	/**
	 * Setter for mqrcXmitQUsageError attribute.
	 * @param mqrcXmitQUsageError the new value of mqrcXmitQUsageError
	 */
	public void setMqrcXmitQUsageError(int mqrcXmitQUsageError) {
		this.mqrcXmitQUsageError.setValue(mqrcXmitQUsageError);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForPassAll.
	 * @return the mqrcNotOpenForPassAll attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForPassAllReference() {
		return mqrcNotOpenForPassAll.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForPassAll attribute.
	 * @return mqrcNotOpenForPassAll attribute
	 */
	public int getMqrcNotOpenForPassAll() {
		return mqrcNotOpenForPassAll.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForPassAll attribute.
	 * @param mqrcNotOpenForPassAll the new value of mqrcNotOpenForPassAll
	 */
	public void setMqrcNotOpenForPassAll(int mqrcNotOpenForPassAll) {
		this.mqrcNotOpenForPassAll.setValue(mqrcNotOpenForPassAll);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForPassIdent.
	 * @return the mqrcNotOpenForPassIdent attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForPassIdentReference() {
		return mqrcNotOpenForPassIdent.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForPassIdent attribute.
	 * @return mqrcNotOpenForPassIdent attribute
	 */
	public int getMqrcNotOpenForPassIdent() {
		return mqrcNotOpenForPassIdent.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForPassIdent attribute.
	 * @param mqrcNotOpenForPassIdent the new value of mqrcNotOpenForPassIdent
	 */
	public void setMqrcNotOpenForPassIdent(int mqrcNotOpenForPassIdent) {
		this.mqrcNotOpenForPassIdent.setValue(mqrcNotOpenForPassIdent);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForSetAll.
	 * @return the mqrcNotOpenForSetAll attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForSetAllReference() {
		return mqrcNotOpenForSetAll.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForSetAll attribute.
	 * @return mqrcNotOpenForSetAll attribute
	 */
	public int getMqrcNotOpenForSetAll() {
		return mqrcNotOpenForSetAll.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForSetAll attribute.
	 * @param mqrcNotOpenForSetAll the new value of mqrcNotOpenForSetAll
	 */
	public void setMqrcNotOpenForSetAll(int mqrcNotOpenForSetAll) {
		this.mqrcNotOpenForSetAll.setValue(mqrcNotOpenForSetAll);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpenForSetIdent.
	 * @return the mqrcNotOpenForSetIdent attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenForSetIdentReference() {
		return mqrcNotOpenForSetIdent.getReference();
	}

	/**
	 * Getter for mqrcNotOpenForSetIdent attribute.
	 * @return mqrcNotOpenForSetIdent attribute
	 */
	public int getMqrcNotOpenForSetIdent() {
		return mqrcNotOpenForSetIdent.getValue();
	}

	/**
	 * Setter for mqrcNotOpenForSetIdent attribute.
	 * @param mqrcNotOpenForSetIdent the new value of mqrcNotOpenForSetIdent
	 */
	public void setMqrcNotOpenForSetIdent(int mqrcNotOpenForSetIdent) {
		this.mqrcNotOpenForSetIdent.setValue(mqrcNotOpenForSetIdent);
	}
	/**
	 * Gets the reference for attribute mqrcContextHandleError.
	 * @return the mqrcContextHandleError attribute reference
	 */
	public ElementaryRangeReference getMqrcContextHandleErrorReference() {
		return mqrcContextHandleError.getReference();
	}

	/**
	 * Getter for mqrcContextHandleError attribute.
	 * @return mqrcContextHandleError attribute
	 */
	public int getMqrcContextHandleError() {
		return mqrcContextHandleError.getValue();
	}

	/**
	 * Setter for mqrcContextHandleError attribute.
	 * @param mqrcContextHandleError the new value of mqrcContextHandleError
	 */
	public void setMqrcContextHandleError(int mqrcContextHandleError) {
		this.mqrcContextHandleError.setValue(mqrcContextHandleError);
	}
	/**
	 * Gets the reference for attribute mqrcContextNotAvailable.
	 * @return the mqrcContextNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcContextNotAvailableReference() {
		return mqrcContextNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcContextNotAvailable attribute.
	 * @return mqrcContextNotAvailable attribute
	 */
	public int getMqrcContextNotAvailable() {
		return mqrcContextNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcContextNotAvailable attribute.
	 * @param mqrcContextNotAvailable the new value of mqrcContextNotAvailable
	 */
	public void setMqrcContextNotAvailable(int mqrcContextNotAvailable) {
		this.mqrcContextNotAvailable.setValue(mqrcContextNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcSignal1Error.
	 * @return the mqrcSignal1Error attribute reference
	 */
	public ElementaryRangeReference getMqrcSignal1ErrorReference() {
		return mqrcSignal1Error.getReference();
	}

	/**
	 * Getter for mqrcSignal1Error attribute.
	 * @return mqrcSignal1Error attribute
	 */
	public int getMqrcSignal1Error() {
		return mqrcSignal1Error.getValue();
	}

	/**
	 * Setter for mqrcSignal1Error attribute.
	 * @param mqrcSignal1Error the new value of mqrcSignal1Error
	 */
	public void setMqrcSignal1Error(int mqrcSignal1Error) {
		this.mqrcSignal1Error.setValue(mqrcSignal1Error);
	}
	/**
	 * Gets the reference for attribute mqrcObjectAlreadyExists.
	 * @return the mqrcObjectAlreadyExists attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectAlreadyExistsReference() {
		return mqrcObjectAlreadyExists.getReference();
	}

	/**
	 * Getter for mqrcObjectAlreadyExists attribute.
	 * @return mqrcObjectAlreadyExists attribute
	 */
	public int getMqrcObjectAlreadyExists() {
		return mqrcObjectAlreadyExists.getValue();
	}

	/**
	 * Setter for mqrcObjectAlreadyExists attribute.
	 * @param mqrcObjectAlreadyExists the new value of mqrcObjectAlreadyExists
	 */
	public void setMqrcObjectAlreadyExists(int mqrcObjectAlreadyExists) {
		this.mqrcObjectAlreadyExists.setValue(mqrcObjectAlreadyExists);
	}
	/**
	 * Gets the reference for attribute mqrcObjectDamaged.
	 * @return the mqrcObjectDamaged attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectDamagedReference() {
		return mqrcObjectDamaged.getReference();
	}

	/**
	 * Getter for mqrcObjectDamaged attribute.
	 * @return mqrcObjectDamaged attribute
	 */
	public int getMqrcObjectDamaged() {
		return mqrcObjectDamaged.getValue();
	}

	/**
	 * Setter for mqrcObjectDamaged attribute.
	 * @param mqrcObjectDamaged the new value of mqrcObjectDamaged
	 */
	public void setMqrcObjectDamaged(int mqrcObjectDamaged) {
		this.mqrcObjectDamaged.setValue(mqrcObjectDamaged);
	}
	/**
	 * Gets the reference for attribute mqrcResourceProblem.
	 * @return the mqrcResourceProblem attribute reference
	 */
	public ElementaryRangeReference getMqrcResourceProblemReference() {
		return mqrcResourceProblem.getReference();
	}

	/**
	 * Getter for mqrcResourceProblem attribute.
	 * @return mqrcResourceProblem attribute
	 */
	public int getMqrcResourceProblem() {
		return mqrcResourceProblem.getValue();
	}

	/**
	 * Setter for mqrcResourceProblem attribute.
	 * @param mqrcResourceProblem the new value of mqrcResourceProblem
	 */
	public void setMqrcResourceProblem(int mqrcResourceProblem) {
		this.mqrcResourceProblem.setValue(mqrcResourceProblem);
	}
	/**
	 * Gets the reference for attribute mqrcAnotherQMgrConnected.
	 * @return the mqrcAnotherQMgrConnected attribute reference
	 */
	public ElementaryRangeReference getMqrcAnotherQMgrConnectedReference() {
		return mqrcAnotherQMgrConnected.getReference();
	}

	/**
	 * Getter for mqrcAnotherQMgrConnected attribute.
	 * @return mqrcAnotherQMgrConnected attribute
	 */
	public int getMqrcAnotherQMgrConnected() {
		return mqrcAnotherQMgrConnected.getValue();
	}

	/**
	 * Setter for mqrcAnotherQMgrConnected attribute.
	 * @param mqrcAnotherQMgrConnected the new value of mqrcAnotherQMgrConnected
	 */
	public void setMqrcAnotherQMgrConnected(int mqrcAnotherQMgrConnected) {
		this.mqrcAnotherQMgrConnected.setValue(mqrcAnotherQMgrConnected);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownReportOption.
	 * @return the mqrcUnknownReportOption attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownReportOptionReference() {
		return mqrcUnknownReportOption.getReference();
	}

	/**
	 * Getter for mqrcUnknownReportOption attribute.
	 * @return mqrcUnknownReportOption attribute
	 */
	public int getMqrcUnknownReportOption() {
		return mqrcUnknownReportOption.getValue();
	}

	/**
	 * Setter for mqrcUnknownReportOption attribute.
	 * @param mqrcUnknownReportOption the new value of mqrcUnknownReportOption
	 */
	public void setMqrcUnknownReportOption(int mqrcUnknownReportOption) {
		this.mqrcUnknownReportOption.setValue(mqrcUnknownReportOption);
	}
	/**
	 * Gets the reference for attribute mqrcStorageClassError.
	 * @return the mqrcStorageClassError attribute reference
	 */
	public ElementaryRangeReference getMqrcStorageClassErrorReference() {
		return mqrcStorageClassError.getReference();
	}

	/**
	 * Getter for mqrcStorageClassError attribute.
	 * @return mqrcStorageClassError attribute
	 */
	public int getMqrcStorageClassError() {
		return mqrcStorageClassError.getValue();
	}

	/**
	 * Setter for mqrcStorageClassError attribute.
	 * @param mqrcStorageClassError the new value of mqrcStorageClassError
	 */
	public void setMqrcStorageClassError(int mqrcStorageClassError) {
		this.mqrcStorageClassError.setValue(mqrcStorageClassError);
	}
	/**
	 * Gets the reference for attribute mqrcCodNotValidForXcfQ.
	 * @return the mqrcCodNotValidForXcfQ attribute reference
	 */
	public ElementaryRangeReference getMqrcCodNotValidForXcfQReference() {
		return mqrcCodNotValidForXcfQ.getReference();
	}

	/**
	 * Getter for mqrcCodNotValidForXcfQ attribute.
	 * @return mqrcCodNotValidForXcfQ attribute
	 */
	public int getMqrcCodNotValidForXcfQ() {
		return mqrcCodNotValidForXcfQ.getValue();
	}

	/**
	 * Setter for mqrcCodNotValidForXcfQ attribute.
	 * @param mqrcCodNotValidForXcfQ the new value of mqrcCodNotValidForXcfQ
	 */
	public void setMqrcCodNotValidForXcfQ(int mqrcCodNotValidForXcfQ) {
		this.mqrcCodNotValidForXcfQ.setValue(mqrcCodNotValidForXcfQ);
	}
	/**
	 * Gets the reference for attribute mqrcXwaitCanceled.
	 * @return the mqrcXwaitCanceled attribute reference
	 */
	public ElementaryRangeReference getMqrcXwaitCanceledReference() {
		return mqrcXwaitCanceled.getReference();
	}

	/**
	 * Getter for mqrcXwaitCanceled attribute.
	 * @return mqrcXwaitCanceled attribute
	 */
	public int getMqrcXwaitCanceled() {
		return mqrcXwaitCanceled.getValue();
	}

	/**
	 * Setter for mqrcXwaitCanceled attribute.
	 * @param mqrcXwaitCanceled the new value of mqrcXwaitCanceled
	 */
	public void setMqrcXwaitCanceled(int mqrcXwaitCanceled) {
		this.mqrcXwaitCanceled.setValue(mqrcXwaitCanceled);
	}
	/**
	 * Gets the reference for attribute mqrcXwaitError.
	 * @return the mqrcXwaitError attribute reference
	 */
	public ElementaryRangeReference getMqrcXwaitErrorReference() {
		return mqrcXwaitError.getReference();
	}

	/**
	 * Getter for mqrcXwaitError attribute.
	 * @return mqrcXwaitError attribute
	 */
	public int getMqrcXwaitError() {
		return mqrcXwaitError.getValue();
	}

	/**
	 * Setter for mqrcXwaitError attribute.
	 * @param mqrcXwaitError the new value of mqrcXwaitError
	 */
	public void setMqrcXwaitError(int mqrcXwaitError) {
		this.mqrcXwaitError.setValue(mqrcXwaitError);
	}
	/**
	 * Gets the reference for attribute mqrcSuppressedByExit.
	 * @return the mqrcSuppressedByExit attribute reference
	 */
	public ElementaryRangeReference getMqrcSuppressedByExitReference() {
		return mqrcSuppressedByExit.getReference();
	}

	/**
	 * Getter for mqrcSuppressedByExit attribute.
	 * @return mqrcSuppressedByExit attribute
	 */
	public int getMqrcSuppressedByExit() {
		return mqrcSuppressedByExit.getValue();
	}

	/**
	 * Setter for mqrcSuppressedByExit attribute.
	 * @param mqrcSuppressedByExit the new value of mqrcSuppressedByExit
	 */
	public void setMqrcSuppressedByExit(int mqrcSuppressedByExit) {
		this.mqrcSuppressedByExit.setValue(mqrcSuppressedByExit);
	}
	/**
	 * Gets the reference for attribute mqrcFormatError.
	 * @return the mqrcFormatError attribute reference
	 */
	public ElementaryRangeReference getMqrcFormatErrorReference() {
		return mqrcFormatError.getReference();
	}

	/**
	 * Getter for mqrcFormatError attribute.
	 * @return mqrcFormatError attribute
	 */
	public int getMqrcFormatError() {
		return mqrcFormatError.getValue();
	}

	/**
	 * Setter for mqrcFormatError attribute.
	 * @param mqrcFormatError the new value of mqrcFormatError
	 */
	public void setMqrcFormatError(int mqrcFormatError) {
		this.mqrcFormatError.setValue(mqrcFormatError);
	}
	/**
	 * Gets the reference for attribute mqrcSourceCcsidError.
	 * @return the mqrcSourceCcsidError attribute reference
	 */
	public ElementaryRangeReference getMqrcSourceCcsidErrorReference() {
		return mqrcSourceCcsidError.getReference();
	}

	/**
	 * Getter for mqrcSourceCcsidError attribute.
	 * @return mqrcSourceCcsidError attribute
	 */
	public int getMqrcSourceCcsidError() {
		return mqrcSourceCcsidError.getValue();
	}

	/**
	 * Setter for mqrcSourceCcsidError attribute.
	 * @param mqrcSourceCcsidError the new value of mqrcSourceCcsidError
	 */
	public void setMqrcSourceCcsidError(int mqrcSourceCcsidError) {
		this.mqrcSourceCcsidError.setValue(mqrcSourceCcsidError);
	}
	/**
	 * Gets the reference for attribute mqrcSourceIntegerEncError.
	 * @return the mqrcSourceIntegerEncError attribute reference
	 */
	public ElementaryRangeReference getMqrcSourceIntegerEncErrorReference() {
		return mqrcSourceIntegerEncError.getReference();
	}

	/**
	 * Getter for mqrcSourceIntegerEncError attribute.
	 * @return mqrcSourceIntegerEncError attribute
	 */
	public int getMqrcSourceIntegerEncError() {
		return mqrcSourceIntegerEncError.getValue();
	}

	/**
	 * Setter for mqrcSourceIntegerEncError attribute.
	 * @param mqrcSourceIntegerEncError the new value of mqrcSourceIntegerEncError
	 */
	public void setMqrcSourceIntegerEncError(int mqrcSourceIntegerEncError) {
		this.mqrcSourceIntegerEncError.setValue(mqrcSourceIntegerEncError);
	}
	/**
	 * Gets the reference for attribute mqrcSourceDecimalEncError.
	 * @return the mqrcSourceDecimalEncError attribute reference
	 */
	public ElementaryRangeReference getMqrcSourceDecimalEncErrorReference() {
		return mqrcSourceDecimalEncError.getReference();
	}

	/**
	 * Getter for mqrcSourceDecimalEncError attribute.
	 * @return mqrcSourceDecimalEncError attribute
	 */
	public int getMqrcSourceDecimalEncError() {
		return mqrcSourceDecimalEncError.getValue();
	}

	/**
	 * Setter for mqrcSourceDecimalEncError attribute.
	 * @param mqrcSourceDecimalEncError the new value of mqrcSourceDecimalEncError
	 */
	public void setMqrcSourceDecimalEncError(int mqrcSourceDecimalEncError) {
		this.mqrcSourceDecimalEncError.setValue(mqrcSourceDecimalEncError);
	}
	/**
	 * Gets the reference for attribute mqrcSourceFloatEncError.
	 * @return the mqrcSourceFloatEncError attribute reference
	 */
	public ElementaryRangeReference getMqrcSourceFloatEncErrorReference() {
		return mqrcSourceFloatEncError.getReference();
	}

	/**
	 * Getter for mqrcSourceFloatEncError attribute.
	 * @return mqrcSourceFloatEncError attribute
	 */
	public int getMqrcSourceFloatEncError() {
		return mqrcSourceFloatEncError.getValue();
	}

	/**
	 * Setter for mqrcSourceFloatEncError attribute.
	 * @param mqrcSourceFloatEncError the new value of mqrcSourceFloatEncError
	 */
	public void setMqrcSourceFloatEncError(int mqrcSourceFloatEncError) {
		this.mqrcSourceFloatEncError.setValue(mqrcSourceFloatEncError);
	}
	/**
	 * Gets the reference for attribute mqrcTargetCcsidError.
	 * @return the mqrcTargetCcsidError attribute reference
	 */
	public ElementaryRangeReference getMqrcTargetCcsidErrorReference() {
		return mqrcTargetCcsidError.getReference();
	}

	/**
	 * Getter for mqrcTargetCcsidError attribute.
	 * @return mqrcTargetCcsidError attribute
	 */
	public int getMqrcTargetCcsidError() {
		return mqrcTargetCcsidError.getValue();
	}

	/**
	 * Setter for mqrcTargetCcsidError attribute.
	 * @param mqrcTargetCcsidError the new value of mqrcTargetCcsidError
	 */
	public void setMqrcTargetCcsidError(int mqrcTargetCcsidError) {
		this.mqrcTargetCcsidError.setValue(mqrcTargetCcsidError);
	}
	/**
	 * Gets the reference for attribute mqrcTargetIntegerEncError.
	 * @return the mqrcTargetIntegerEncError attribute reference
	 */
	public ElementaryRangeReference getMqrcTargetIntegerEncErrorReference() {
		return mqrcTargetIntegerEncError.getReference();
	}

	/**
	 * Getter for mqrcTargetIntegerEncError attribute.
	 * @return mqrcTargetIntegerEncError attribute
	 */
	public int getMqrcTargetIntegerEncError() {
		return mqrcTargetIntegerEncError.getValue();
	}

	/**
	 * Setter for mqrcTargetIntegerEncError attribute.
	 * @param mqrcTargetIntegerEncError the new value of mqrcTargetIntegerEncError
	 */
	public void setMqrcTargetIntegerEncError(int mqrcTargetIntegerEncError) {
		this.mqrcTargetIntegerEncError.setValue(mqrcTargetIntegerEncError);
	}
	/**
	 * Gets the reference for attribute mqrcTargetDecimalEncError.
	 * @return the mqrcTargetDecimalEncError attribute reference
	 */
	public ElementaryRangeReference getMqrcTargetDecimalEncErrorReference() {
		return mqrcTargetDecimalEncError.getReference();
	}

	/**
	 * Getter for mqrcTargetDecimalEncError attribute.
	 * @return mqrcTargetDecimalEncError attribute
	 */
	public int getMqrcTargetDecimalEncError() {
		return mqrcTargetDecimalEncError.getValue();
	}

	/**
	 * Setter for mqrcTargetDecimalEncError attribute.
	 * @param mqrcTargetDecimalEncError the new value of mqrcTargetDecimalEncError
	 */
	public void setMqrcTargetDecimalEncError(int mqrcTargetDecimalEncError) {
		this.mqrcTargetDecimalEncError.setValue(mqrcTargetDecimalEncError);
	}
	/**
	 * Gets the reference for attribute mqrcTargetFloatEncError.
	 * @return the mqrcTargetFloatEncError attribute reference
	 */
	public ElementaryRangeReference getMqrcTargetFloatEncErrorReference() {
		return mqrcTargetFloatEncError.getReference();
	}

	/**
	 * Getter for mqrcTargetFloatEncError attribute.
	 * @return mqrcTargetFloatEncError attribute
	 */
	public int getMqrcTargetFloatEncError() {
		return mqrcTargetFloatEncError.getValue();
	}

	/**
	 * Setter for mqrcTargetFloatEncError attribute.
	 * @param mqrcTargetFloatEncError the new value of mqrcTargetFloatEncError
	 */
	public void setMqrcTargetFloatEncError(int mqrcTargetFloatEncError) {
		this.mqrcTargetFloatEncError.setValue(mqrcTargetFloatEncError);
	}
	/**
	 * Gets the reference for attribute mqrcNotConverted.
	 * @return the mqrcNotConverted attribute reference
	 */
	public ElementaryRangeReference getMqrcNotConvertedReference() {
		return mqrcNotConverted.getReference();
	}

	/**
	 * Getter for mqrcNotConverted attribute.
	 * @return mqrcNotConverted attribute
	 */
	public int getMqrcNotConverted() {
		return mqrcNotConverted.getValue();
	}

	/**
	 * Setter for mqrcNotConverted attribute.
	 * @param mqrcNotConverted the new value of mqrcNotConverted
	 */
	public void setMqrcNotConverted(int mqrcNotConverted) {
		this.mqrcNotConverted.setValue(mqrcNotConverted);
	}
	/**
	 * Gets the reference for attribute mqrcConvertedMsgTooBig.
	 * @return the mqrcConvertedMsgTooBig attribute reference
	 */
	public ElementaryRangeReference getMqrcConvertedMsgTooBigReference() {
		return mqrcConvertedMsgTooBig.getReference();
	}

	/**
	 * Getter for mqrcConvertedMsgTooBig attribute.
	 * @return mqrcConvertedMsgTooBig attribute
	 */
	public int getMqrcConvertedMsgTooBig() {
		return mqrcConvertedMsgTooBig.getValue();
	}

	/**
	 * Setter for mqrcConvertedMsgTooBig attribute.
	 * @param mqrcConvertedMsgTooBig the new value of mqrcConvertedMsgTooBig
	 */
	public void setMqrcConvertedMsgTooBig(int mqrcConvertedMsgTooBig) {
		this.mqrcConvertedMsgTooBig.setValue(mqrcConvertedMsgTooBig);
	}
	/**
	 * Gets the reference for attribute mqrcTruncated.
	 * @return the mqrcTruncated attribute reference
	 */
	public ElementaryRangeReference getMqrcTruncatedReference() {
		return mqrcTruncated.getReference();
	}

	/**
	 * Getter for mqrcTruncated attribute.
	 * @return mqrcTruncated attribute
	 */
	public int getMqrcTruncated() {
		return mqrcTruncated.getValue();
	}

	/**
	 * Setter for mqrcTruncated attribute.
	 * @param mqrcTruncated the new value of mqrcTruncated
	 */
	public void setMqrcTruncated(int mqrcTruncated) {
		this.mqrcTruncated.setValue(mqrcTruncated);
	}
	/**
	 * Gets the reference for attribute mqrcNoExternalParticipants.
	 * @return the mqrcNoExternalParticipants attribute reference
	 */
	public ElementaryRangeReference getMqrcNoExternalParticipantsReference() {
		return mqrcNoExternalParticipants.getReference();
	}

	/**
	 * Getter for mqrcNoExternalParticipants attribute.
	 * @return mqrcNoExternalParticipants attribute
	 */
	public int getMqrcNoExternalParticipants() {
		return mqrcNoExternalParticipants.getValue();
	}

	/**
	 * Setter for mqrcNoExternalParticipants attribute.
	 * @param mqrcNoExternalParticipants the new value of mqrcNoExternalParticipants
	 */
	public void setMqrcNoExternalParticipants(int mqrcNoExternalParticipants) {
		this.mqrcNoExternalParticipants.setValue(mqrcNoExternalParticipants);
	}
	/**
	 * Gets the reference for attribute mqrcParticipantNotAvailable.
	 * @return the mqrcParticipantNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcParticipantNotAvailableReference() {
		return mqrcParticipantNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcParticipantNotAvailable attribute.
	 * @return mqrcParticipantNotAvailable attribute
	 */
	public int getMqrcParticipantNotAvailable() {
		return mqrcParticipantNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcParticipantNotAvailable attribute.
	 * @param mqrcParticipantNotAvailable the new value of mqrcParticipantNotAvailable
	 */
	public void setMqrcParticipantNotAvailable(int mqrcParticipantNotAvailable) {
		this.mqrcParticipantNotAvailable.setValue(mqrcParticipantNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcOutcomeMixed.
	 * @return the mqrcOutcomeMixed attribute reference
	 */
	public ElementaryRangeReference getMqrcOutcomeMixedReference() {
		return mqrcOutcomeMixed.getReference();
	}

	/**
	 * Getter for mqrcOutcomeMixed attribute.
	 * @return mqrcOutcomeMixed attribute
	 */
	public int getMqrcOutcomeMixed() {
		return mqrcOutcomeMixed.getValue();
	}

	/**
	 * Setter for mqrcOutcomeMixed attribute.
	 * @param mqrcOutcomeMixed the new value of mqrcOutcomeMixed
	 */
	public void setMqrcOutcomeMixed(int mqrcOutcomeMixed) {
		this.mqrcOutcomeMixed.setValue(mqrcOutcomeMixed);
	}
	/**
	 * Gets the reference for attribute mqrcOutcomePending.
	 * @return the mqrcOutcomePending attribute reference
	 */
	public ElementaryRangeReference getMqrcOutcomePendingReference() {
		return mqrcOutcomePending.getReference();
	}

	/**
	 * Getter for mqrcOutcomePending attribute.
	 * @return mqrcOutcomePending attribute
	 */
	public int getMqrcOutcomePending() {
		return mqrcOutcomePending.getValue();
	}

	/**
	 * Setter for mqrcOutcomePending attribute.
	 * @param mqrcOutcomePending the new value of mqrcOutcomePending
	 */
	public void setMqrcOutcomePending(int mqrcOutcomePending) {
		this.mqrcOutcomePending.setValue(mqrcOutcomePending);
	}
	/**
	 * Gets the reference for attribute mqrcBridgeStarted.
	 * @return the mqrcBridgeStarted attribute reference
	 */
	public ElementaryRangeReference getMqrcBridgeStartedReference() {
		return mqrcBridgeStarted.getReference();
	}

	/**
	 * Getter for mqrcBridgeStarted attribute.
	 * @return mqrcBridgeStarted attribute
	 */
	public int getMqrcBridgeStarted() {
		return mqrcBridgeStarted.getValue();
	}

	/**
	 * Setter for mqrcBridgeStarted attribute.
	 * @param mqrcBridgeStarted the new value of mqrcBridgeStarted
	 */
	public void setMqrcBridgeStarted(int mqrcBridgeStarted) {
		this.mqrcBridgeStarted.setValue(mqrcBridgeStarted);
	}
	/**
	 * Gets the reference for attribute mqrcBridgeStopped.
	 * @return the mqrcBridgeStopped attribute reference
	 */
	public ElementaryRangeReference getMqrcBridgeStoppedReference() {
		return mqrcBridgeStopped.getReference();
	}

	/**
	 * Getter for mqrcBridgeStopped attribute.
	 * @return mqrcBridgeStopped attribute
	 */
	public int getMqrcBridgeStopped() {
		return mqrcBridgeStopped.getValue();
	}

	/**
	 * Setter for mqrcBridgeStopped attribute.
	 * @param mqrcBridgeStopped the new value of mqrcBridgeStopped
	 */
	public void setMqrcBridgeStopped(int mqrcBridgeStopped) {
		this.mqrcBridgeStopped.setValue(mqrcBridgeStopped);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterStorageShortage.
	 * @return the mqrcAdapterStorageShortage attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterStorageShortageReference() {
		return mqrcAdapterStorageShortage.getReference();
	}

	/**
	 * Getter for mqrcAdapterStorageShortage attribute.
	 * @return mqrcAdapterStorageShortage attribute
	 */
	public int getMqrcAdapterStorageShortage() {
		return mqrcAdapterStorageShortage.getValue();
	}

	/**
	 * Setter for mqrcAdapterStorageShortage attribute.
	 * @param mqrcAdapterStorageShortage the new value of mqrcAdapterStorageShortage
	 */
	public void setMqrcAdapterStorageShortage(int mqrcAdapterStorageShortage) {
		this.mqrcAdapterStorageShortage.setValue(mqrcAdapterStorageShortage);
	}
	/**
	 * Gets the reference for attribute mqrcUowInProgress.
	 * @return the mqrcUowInProgress attribute reference
	 */
	public ElementaryRangeReference getMqrcUowInProgressReference() {
		return mqrcUowInProgress.getReference();
	}

	/**
	 * Getter for mqrcUowInProgress attribute.
	 * @return mqrcUowInProgress attribute
	 */
	public int getMqrcUowInProgress() {
		return mqrcUowInProgress.getValue();
	}

	/**
	 * Setter for mqrcUowInProgress attribute.
	 * @param mqrcUowInProgress the new value of mqrcUowInProgress
	 */
	public void setMqrcUowInProgress(int mqrcUowInProgress) {
		this.mqrcUowInProgress.setValue(mqrcUowInProgress);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterConnLoadError.
	 * @return the mqrcAdapterConnLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterConnLoadErrorReference() {
		return mqrcAdapterConnLoadError.getReference();
	}

	/**
	 * Getter for mqrcAdapterConnLoadError attribute.
	 * @return mqrcAdapterConnLoadError attribute
	 */
	public int getMqrcAdapterConnLoadError() {
		return mqrcAdapterConnLoadError.getValue();
	}

	/**
	 * Setter for mqrcAdapterConnLoadError attribute.
	 * @param mqrcAdapterConnLoadError the new value of mqrcAdapterConnLoadError
	 */
	public void setMqrcAdapterConnLoadError(int mqrcAdapterConnLoadError) {
		this.mqrcAdapterConnLoadError.setValue(mqrcAdapterConnLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterServLoadError.
	 * @return the mqrcAdapterServLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterServLoadErrorReference() {
		return mqrcAdapterServLoadError.getReference();
	}

	/**
	 * Getter for mqrcAdapterServLoadError attribute.
	 * @return mqrcAdapterServLoadError attribute
	 */
	public int getMqrcAdapterServLoadError() {
		return mqrcAdapterServLoadError.getValue();
	}

	/**
	 * Setter for mqrcAdapterServLoadError attribute.
	 * @param mqrcAdapterServLoadError the new value of mqrcAdapterServLoadError
	 */
	public void setMqrcAdapterServLoadError(int mqrcAdapterServLoadError) {
		this.mqrcAdapterServLoadError.setValue(mqrcAdapterServLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterDefsError.
	 * @return the mqrcAdapterDefsError attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterDefsErrorReference() {
		return mqrcAdapterDefsError.getReference();
	}

	/**
	 * Getter for mqrcAdapterDefsError attribute.
	 * @return mqrcAdapterDefsError attribute
	 */
	public int getMqrcAdapterDefsError() {
		return mqrcAdapterDefsError.getValue();
	}

	/**
	 * Setter for mqrcAdapterDefsError attribute.
	 * @param mqrcAdapterDefsError the new value of mqrcAdapterDefsError
	 */
	public void setMqrcAdapterDefsError(int mqrcAdapterDefsError) {
		this.mqrcAdapterDefsError.setValue(mqrcAdapterDefsError);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterDefsLoadError.
	 * @return the mqrcAdapterDefsLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterDefsLoadErrorReference() {
		return mqrcAdapterDefsLoadError.getReference();
	}

	/**
	 * Getter for mqrcAdapterDefsLoadError attribute.
	 * @return mqrcAdapterDefsLoadError attribute
	 */
	public int getMqrcAdapterDefsLoadError() {
		return mqrcAdapterDefsLoadError.getValue();
	}

	/**
	 * Setter for mqrcAdapterDefsLoadError attribute.
	 * @param mqrcAdapterDefsLoadError the new value of mqrcAdapterDefsLoadError
	 */
	public void setMqrcAdapterDefsLoadError(int mqrcAdapterDefsLoadError) {
		this.mqrcAdapterDefsLoadError.setValue(mqrcAdapterDefsLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterConvLoadError.
	 * @return the mqrcAdapterConvLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterConvLoadErrorReference() {
		return mqrcAdapterConvLoadError.getReference();
	}

	/**
	 * Getter for mqrcAdapterConvLoadError attribute.
	 * @return mqrcAdapterConvLoadError attribute
	 */
	public int getMqrcAdapterConvLoadError() {
		return mqrcAdapterConvLoadError.getValue();
	}

	/**
	 * Setter for mqrcAdapterConvLoadError attribute.
	 * @param mqrcAdapterConvLoadError the new value of mqrcAdapterConvLoadError
	 */
	public void setMqrcAdapterConvLoadError(int mqrcAdapterConvLoadError) {
		this.mqrcAdapterConvLoadError.setValue(mqrcAdapterConvLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcBoError.
	 * @return the mqrcBoError attribute reference
	 */
	public ElementaryRangeReference getMqrcBoErrorReference() {
		return mqrcBoError.getReference();
	}

	/**
	 * Getter for mqrcBoError attribute.
	 * @return mqrcBoError attribute
	 */
	public int getMqrcBoError() {
		return mqrcBoError.getValue();
	}

	/**
	 * Setter for mqrcBoError attribute.
	 * @param mqrcBoError the new value of mqrcBoError
	 */
	public void setMqrcBoError(int mqrcBoError) {
		this.mqrcBoError.setValue(mqrcBoError);
	}
	/**
	 * Gets the reference for attribute mqrcDhError.
	 * @return the mqrcDhError attribute reference
	 */
	public ElementaryRangeReference getMqrcDhErrorReference() {
		return mqrcDhError.getReference();
	}

	/**
	 * Getter for mqrcDhError attribute.
	 * @return mqrcDhError attribute
	 */
	public int getMqrcDhError() {
		return mqrcDhError.getValue();
	}

	/**
	 * Setter for mqrcDhError attribute.
	 * @param mqrcDhError the new value of mqrcDhError
	 */
	public void setMqrcDhError(int mqrcDhError) {
		this.mqrcDhError.setValue(mqrcDhError);
	}
	/**
	 * Gets the reference for attribute mqrcMultipleReasons.
	 * @return the mqrcMultipleReasons attribute reference
	 */
	public ElementaryRangeReference getMqrcMultipleReasonsReference() {
		return mqrcMultipleReasons.getReference();
	}

	/**
	 * Getter for mqrcMultipleReasons attribute.
	 * @return mqrcMultipleReasons attribute
	 */
	public int getMqrcMultipleReasons() {
		return mqrcMultipleReasons.getValue();
	}

	/**
	 * Setter for mqrcMultipleReasons attribute.
	 * @param mqrcMultipleReasons the new value of mqrcMultipleReasons
	 */
	public void setMqrcMultipleReasons(int mqrcMultipleReasons) {
		this.mqrcMultipleReasons.setValue(mqrcMultipleReasons);
	}
	/**
	 * Gets the reference for attribute mqrcOpenFailed.
	 * @return the mqrcOpenFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcOpenFailedReference() {
		return mqrcOpenFailed.getReference();
	}

	/**
	 * Getter for mqrcOpenFailed attribute.
	 * @return mqrcOpenFailed attribute
	 */
	public int getMqrcOpenFailed() {
		return mqrcOpenFailed.getValue();
	}

	/**
	 * Setter for mqrcOpenFailed attribute.
	 * @param mqrcOpenFailed the new value of mqrcOpenFailed
	 */
	public void setMqrcOpenFailed(int mqrcOpenFailed) {
		this.mqrcOpenFailed.setValue(mqrcOpenFailed);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterDiscLoadError.
	 * @return the mqrcAdapterDiscLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterDiscLoadErrorReference() {
		return mqrcAdapterDiscLoadError.getReference();
	}

	/**
	 * Getter for mqrcAdapterDiscLoadError attribute.
	 * @return mqrcAdapterDiscLoadError attribute
	 */
	public int getMqrcAdapterDiscLoadError() {
		return mqrcAdapterDiscLoadError.getValue();
	}

	/**
	 * Setter for mqrcAdapterDiscLoadError attribute.
	 * @param mqrcAdapterDiscLoadError the new value of mqrcAdapterDiscLoadError
	 */
	public void setMqrcAdapterDiscLoadError(int mqrcAdapterDiscLoadError) {
		this.mqrcAdapterDiscLoadError.setValue(mqrcAdapterDiscLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcCnoError.
	 * @return the mqrcCnoError attribute reference
	 */
	public ElementaryRangeReference getMqrcCnoErrorReference() {
		return mqrcCnoError.getReference();
	}

	/**
	 * Getter for mqrcCnoError attribute.
	 * @return mqrcCnoError attribute
	 */
	public int getMqrcCnoError() {
		return mqrcCnoError.getValue();
	}

	/**
	 * Setter for mqrcCnoError attribute.
	 * @param mqrcCnoError the new value of mqrcCnoError
	 */
	public void setMqrcCnoError(int mqrcCnoError) {
		this.mqrcCnoError.setValue(mqrcCnoError);
	}
	/**
	 * Gets the reference for attribute mqrcCicsWaitFailed.
	 * @return the mqrcCicsWaitFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcCicsWaitFailedReference() {
		return mqrcCicsWaitFailed.getReference();
	}

	/**
	 * Getter for mqrcCicsWaitFailed attribute.
	 * @return mqrcCicsWaitFailed attribute
	 */
	public int getMqrcCicsWaitFailed() {
		return mqrcCicsWaitFailed.getValue();
	}

	/**
	 * Setter for mqrcCicsWaitFailed attribute.
	 * @param mqrcCicsWaitFailed the new value of mqrcCicsWaitFailed
	 */
	public void setMqrcCicsWaitFailed(int mqrcCicsWaitFailed) {
		this.mqrcCicsWaitFailed.setValue(mqrcCicsWaitFailed);
	}
	/**
	 * Gets the reference for attribute mqrcDlhError.
	 * @return the mqrcDlhError attribute reference
	 */
	public ElementaryRangeReference getMqrcDlhErrorReference() {
		return mqrcDlhError.getReference();
	}

	/**
	 * Getter for mqrcDlhError attribute.
	 * @return mqrcDlhError attribute
	 */
	public int getMqrcDlhError() {
		return mqrcDlhError.getValue();
	}

	/**
	 * Setter for mqrcDlhError attribute.
	 * @param mqrcDlhError the new value of mqrcDlhError
	 */
	public void setMqrcDlhError(int mqrcDlhError) {
		this.mqrcDlhError.setValue(mqrcDlhError);
	}
	/**
	 * Gets the reference for attribute mqrcHeaderError.
	 * @return the mqrcHeaderError attribute reference
	 */
	public ElementaryRangeReference getMqrcHeaderErrorReference() {
		return mqrcHeaderError.getReference();
	}

	/**
	 * Getter for mqrcHeaderError attribute.
	 * @return mqrcHeaderError attribute
	 */
	public int getMqrcHeaderError() {
		return mqrcHeaderError.getValue();
	}

	/**
	 * Setter for mqrcHeaderError attribute.
	 * @param mqrcHeaderError the new value of mqrcHeaderError
	 */
	public void setMqrcHeaderError(int mqrcHeaderError) {
		this.mqrcHeaderError.setValue(mqrcHeaderError);
	}
	/**
	 * Gets the reference for attribute mqrcSourceLengthError.
	 * @return the mqrcSourceLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcSourceLengthErrorReference() {
		return mqrcSourceLengthError.getReference();
	}

	/**
	 * Getter for mqrcSourceLengthError attribute.
	 * @return mqrcSourceLengthError attribute
	 */
	public int getMqrcSourceLengthError() {
		return mqrcSourceLengthError.getValue();
	}

	/**
	 * Setter for mqrcSourceLengthError attribute.
	 * @param mqrcSourceLengthError the new value of mqrcSourceLengthError
	 */
	public void setMqrcSourceLengthError(int mqrcSourceLengthError) {
		this.mqrcSourceLengthError.setValue(mqrcSourceLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcTargetLengthError.
	 * @return the mqrcTargetLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcTargetLengthErrorReference() {
		return mqrcTargetLengthError.getReference();
	}

	/**
	 * Getter for mqrcTargetLengthError attribute.
	 * @return mqrcTargetLengthError attribute
	 */
	public int getMqrcTargetLengthError() {
		return mqrcTargetLengthError.getValue();
	}

	/**
	 * Setter for mqrcTargetLengthError attribute.
	 * @param mqrcTargetLengthError the new value of mqrcTargetLengthError
	 */
	public void setMqrcTargetLengthError(int mqrcTargetLengthError) {
		this.mqrcTargetLengthError.setValue(mqrcTargetLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcSourceBufferError.
	 * @return the mqrcSourceBufferError attribute reference
	 */
	public ElementaryRangeReference getMqrcSourceBufferErrorReference() {
		return mqrcSourceBufferError.getReference();
	}

	/**
	 * Getter for mqrcSourceBufferError attribute.
	 * @return mqrcSourceBufferError attribute
	 */
	public int getMqrcSourceBufferError() {
		return mqrcSourceBufferError.getValue();
	}

	/**
	 * Setter for mqrcSourceBufferError attribute.
	 * @param mqrcSourceBufferError the new value of mqrcSourceBufferError
	 */
	public void setMqrcSourceBufferError(int mqrcSourceBufferError) {
		this.mqrcSourceBufferError.setValue(mqrcSourceBufferError);
	}
	/**
	 * Gets the reference for attribute mqrcTargetBufferError.
	 * @return the mqrcTargetBufferError attribute reference
	 */
	public ElementaryRangeReference getMqrcTargetBufferErrorReference() {
		return mqrcTargetBufferError.getReference();
	}

	/**
	 * Getter for mqrcTargetBufferError attribute.
	 * @return mqrcTargetBufferError attribute
	 */
	public int getMqrcTargetBufferError() {
		return mqrcTargetBufferError.getValue();
	}

	/**
	 * Setter for mqrcTargetBufferError attribute.
	 * @param mqrcTargetBufferError the new value of mqrcTargetBufferError
	 */
	public void setMqrcTargetBufferError(int mqrcTargetBufferError) {
		this.mqrcTargetBufferError.setValue(mqrcTargetBufferError);
	}
	/**
	 * Gets the reference for attribute mqrcIncompleteTransaction.
	 * @return the mqrcIncompleteTransaction attribute reference
	 */
	public ElementaryRangeReference getMqrcIncompleteTransactionReference() {
		return mqrcIncompleteTransaction.getReference();
	}

	/**
	 * Getter for mqrcIncompleteTransaction attribute.
	 * @return mqrcIncompleteTransaction attribute
	 */
	public int getMqrcIncompleteTransaction() {
		return mqrcIncompleteTransaction.getValue();
	}

	/**
	 * Setter for mqrcIncompleteTransaction attribute.
	 * @param mqrcIncompleteTransaction the new value of mqrcIncompleteTransaction
	 */
	public void setMqrcIncompleteTransaction(int mqrcIncompleteTransaction) {
		this.mqrcIncompleteTransaction.setValue(mqrcIncompleteTransaction);
	}
	/**
	 * Gets the reference for attribute mqrcIihError.
	 * @return the mqrcIihError attribute reference
	 */
	public ElementaryRangeReference getMqrcIihErrorReference() {
		return mqrcIihError.getReference();
	}

	/**
	 * Getter for mqrcIihError attribute.
	 * @return mqrcIihError attribute
	 */
	public int getMqrcIihError() {
		return mqrcIihError.getValue();
	}

	/**
	 * Setter for mqrcIihError attribute.
	 * @param mqrcIihError the new value of mqrcIihError
	 */
	public void setMqrcIihError(int mqrcIihError) {
		this.mqrcIihError.setValue(mqrcIihError);
	}
	/**
	 * Gets the reference for attribute mqrcPcfError.
	 * @return the mqrcPcfError attribute reference
	 */
	public ElementaryRangeReference getMqrcPcfErrorReference() {
		return mqrcPcfError.getReference();
	}

	/**
	 * Getter for mqrcPcfError attribute.
	 * @return mqrcPcfError attribute
	 */
	public int getMqrcPcfError() {
		return mqrcPcfError.getValue();
	}

	/**
	 * Setter for mqrcPcfError attribute.
	 * @param mqrcPcfError the new value of mqrcPcfError
	 */
	public void setMqrcPcfError(int mqrcPcfError) {
		this.mqrcPcfError.setValue(mqrcPcfError);
	}
	/**
	 * Gets the reference for attribute mqrcDbcsError.
	 * @return the mqrcDbcsError attribute reference
	 */
	public ElementaryRangeReference getMqrcDbcsErrorReference() {
		return mqrcDbcsError.getReference();
	}

	/**
	 * Getter for mqrcDbcsError attribute.
	 * @return mqrcDbcsError attribute
	 */
	public int getMqrcDbcsError() {
		return mqrcDbcsError.getValue();
	}

	/**
	 * Setter for mqrcDbcsError attribute.
	 * @param mqrcDbcsError the new value of mqrcDbcsError
	 */
	public void setMqrcDbcsError(int mqrcDbcsError) {
		this.mqrcDbcsError.setValue(mqrcDbcsError);
	}
	/**
	 * Gets the reference for attribute mqrcObjectNameError.
	 * @return the mqrcObjectNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectNameErrorReference() {
		return mqrcObjectNameError.getReference();
	}

	/**
	 * Getter for mqrcObjectNameError attribute.
	 * @return mqrcObjectNameError attribute
	 */
	public int getMqrcObjectNameError() {
		return mqrcObjectNameError.getValue();
	}

	/**
	 * Setter for mqrcObjectNameError attribute.
	 * @param mqrcObjectNameError the new value of mqrcObjectNameError
	 */
	public void setMqrcObjectNameError(int mqrcObjectNameError) {
		this.mqrcObjectNameError.setValue(mqrcObjectNameError);
	}
	/**
	 * Gets the reference for attribute mqrcObjectQMgrNameError.
	 * @return the mqrcObjectQMgrNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectQMgrNameErrorReference() {
		return mqrcObjectQMgrNameError.getReference();
	}

	/**
	 * Getter for mqrcObjectQMgrNameError attribute.
	 * @return mqrcObjectQMgrNameError attribute
	 */
	public int getMqrcObjectQMgrNameError() {
		return mqrcObjectQMgrNameError.getValue();
	}

	/**
	 * Setter for mqrcObjectQMgrNameError attribute.
	 * @param mqrcObjectQMgrNameError the new value of mqrcObjectQMgrNameError
	 */
	public void setMqrcObjectQMgrNameError(int mqrcObjectQMgrNameError) {
		this.mqrcObjectQMgrNameError.setValue(mqrcObjectQMgrNameError);
	}
	/**
	 * Gets the reference for attribute mqrcRecsPresentError.
	 * @return the mqrcRecsPresentError attribute reference
	 */
	public ElementaryRangeReference getMqrcRecsPresentErrorReference() {
		return mqrcRecsPresentError.getReference();
	}

	/**
	 * Getter for mqrcRecsPresentError attribute.
	 * @return mqrcRecsPresentError attribute
	 */
	public int getMqrcRecsPresentError() {
		return mqrcRecsPresentError.getValue();
	}

	/**
	 * Setter for mqrcRecsPresentError attribute.
	 * @param mqrcRecsPresentError the new value of mqrcRecsPresentError
	 */
	public void setMqrcRecsPresentError(int mqrcRecsPresentError) {
		this.mqrcRecsPresentError.setValue(mqrcRecsPresentError);
	}
	/**
	 * Gets the reference for attribute mqrcObjectRecordsError.
	 * @return the mqrcObjectRecordsError attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectRecordsErrorReference() {
		return mqrcObjectRecordsError.getReference();
	}

	/**
	 * Getter for mqrcObjectRecordsError attribute.
	 * @return mqrcObjectRecordsError attribute
	 */
	public int getMqrcObjectRecordsError() {
		return mqrcObjectRecordsError.getValue();
	}

	/**
	 * Setter for mqrcObjectRecordsError attribute.
	 * @param mqrcObjectRecordsError the new value of mqrcObjectRecordsError
	 */
	public void setMqrcObjectRecordsError(int mqrcObjectRecordsError) {
		this.mqrcObjectRecordsError.setValue(mqrcObjectRecordsError);
	}
	/**
	 * Gets the reference for attribute mqrcResponseRecordsError.
	 * @return the mqrcResponseRecordsError attribute reference
	 */
	public ElementaryRangeReference getMqrcResponseRecordsErrorReference() {
		return mqrcResponseRecordsError.getReference();
	}

	/**
	 * Getter for mqrcResponseRecordsError attribute.
	 * @return mqrcResponseRecordsError attribute
	 */
	public int getMqrcResponseRecordsError() {
		return mqrcResponseRecordsError.getValue();
	}

	/**
	 * Setter for mqrcResponseRecordsError attribute.
	 * @param mqrcResponseRecordsError the new value of mqrcResponseRecordsError
	 */
	public void setMqrcResponseRecordsError(int mqrcResponseRecordsError) {
		this.mqrcResponseRecordsError.setValue(mqrcResponseRecordsError);
	}
	/**
	 * Gets the reference for attribute mqrcAsidMismatch.
	 * @return the mqrcAsidMismatch attribute reference
	 */
	public ElementaryRangeReference getMqrcAsidMismatchReference() {
		return mqrcAsidMismatch.getReference();
	}

	/**
	 * Getter for mqrcAsidMismatch attribute.
	 * @return mqrcAsidMismatch attribute
	 */
	public int getMqrcAsidMismatch() {
		return mqrcAsidMismatch.getValue();
	}

	/**
	 * Setter for mqrcAsidMismatch attribute.
	 * @param mqrcAsidMismatch the new value of mqrcAsidMismatch
	 */
	public void setMqrcAsidMismatch(int mqrcAsidMismatch) {
		this.mqrcAsidMismatch.setValue(mqrcAsidMismatch);
	}
	/**
	 * Gets the reference for attribute mqrcPmoRecordFlagsError.
	 * @return the mqrcPmoRecordFlagsError attribute reference
	 */
	public ElementaryRangeReference getMqrcPmoRecordFlagsErrorReference() {
		return mqrcPmoRecordFlagsError.getReference();
	}

	/**
	 * Getter for mqrcPmoRecordFlagsError attribute.
	 * @return mqrcPmoRecordFlagsError attribute
	 */
	public int getMqrcPmoRecordFlagsError() {
		return mqrcPmoRecordFlagsError.getValue();
	}

	/**
	 * Setter for mqrcPmoRecordFlagsError attribute.
	 * @param mqrcPmoRecordFlagsError the new value of mqrcPmoRecordFlagsError
	 */
	public void setMqrcPmoRecordFlagsError(int mqrcPmoRecordFlagsError) {
		this.mqrcPmoRecordFlagsError.setValue(mqrcPmoRecordFlagsError);
	}
	/**
	 * Gets the reference for attribute mqrcPutMsgRecordsError.
	 * @return the mqrcPutMsgRecordsError attribute reference
	 */
	public ElementaryRangeReference getMqrcPutMsgRecordsErrorReference() {
		return mqrcPutMsgRecordsError.getReference();
	}

	/**
	 * Getter for mqrcPutMsgRecordsError attribute.
	 * @return mqrcPutMsgRecordsError attribute
	 */
	public int getMqrcPutMsgRecordsError() {
		return mqrcPutMsgRecordsError.getValue();
	}

	/**
	 * Setter for mqrcPutMsgRecordsError attribute.
	 * @param mqrcPutMsgRecordsError the new value of mqrcPutMsgRecordsError
	 */
	public void setMqrcPutMsgRecordsError(int mqrcPutMsgRecordsError) {
		this.mqrcPutMsgRecordsError.setValue(mqrcPutMsgRecordsError);
	}
	/**
	 * Gets the reference for attribute mqrcConnIdInUse.
	 * @return the mqrcConnIdInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcConnIdInUseReference() {
		return mqrcConnIdInUse.getReference();
	}

	/**
	 * Getter for mqrcConnIdInUse attribute.
	 * @return mqrcConnIdInUse attribute
	 */
	public int getMqrcConnIdInUse() {
		return mqrcConnIdInUse.getValue();
	}

	/**
	 * Setter for mqrcConnIdInUse attribute.
	 * @param mqrcConnIdInUse the new value of mqrcConnIdInUse
	 */
	public void setMqrcConnIdInUse(int mqrcConnIdInUse) {
		this.mqrcConnIdInUse.setValue(mqrcConnIdInUse);
	}
	/**
	 * Gets the reference for attribute mqrcQMgrQuiescing.
	 * @return the mqrcQMgrQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqrcQMgrQuiescingReference() {
		return mqrcQMgrQuiescing.getReference();
	}

	/**
	 * Getter for mqrcQMgrQuiescing attribute.
	 * @return mqrcQMgrQuiescing attribute
	 */
	public int getMqrcQMgrQuiescing() {
		return mqrcQMgrQuiescing.getValue();
	}

	/**
	 * Setter for mqrcQMgrQuiescing attribute.
	 * @param mqrcQMgrQuiescing the new value of mqrcQMgrQuiescing
	 */
	public void setMqrcQMgrQuiescing(int mqrcQMgrQuiescing) {
		this.mqrcQMgrQuiescing.setValue(mqrcQMgrQuiescing);
	}
	/**
	 * Gets the reference for attribute mqrcQMgrStopping.
	 * @return the mqrcQMgrStopping attribute reference
	 */
	public ElementaryRangeReference getMqrcQMgrStoppingReference() {
		return mqrcQMgrStopping.getReference();
	}

	/**
	 * Getter for mqrcQMgrStopping attribute.
	 * @return mqrcQMgrStopping attribute
	 */
	public int getMqrcQMgrStopping() {
		return mqrcQMgrStopping.getValue();
	}

	/**
	 * Setter for mqrcQMgrStopping attribute.
	 * @param mqrcQMgrStopping the new value of mqrcQMgrStopping
	 */
	public void setMqrcQMgrStopping(int mqrcQMgrStopping) {
		this.mqrcQMgrStopping.setValue(mqrcQMgrStopping);
	}
	/**
	 * Gets the reference for attribute mqrcDuplicateRecovCoord.
	 * @return the mqrcDuplicateRecovCoord attribute reference
	 */
	public ElementaryRangeReference getMqrcDuplicateRecovCoordReference() {
		return mqrcDuplicateRecovCoord.getReference();
	}

	/**
	 * Getter for mqrcDuplicateRecovCoord attribute.
	 * @return mqrcDuplicateRecovCoord attribute
	 */
	public int getMqrcDuplicateRecovCoord() {
		return mqrcDuplicateRecovCoord.getValue();
	}

	/**
	 * Setter for mqrcDuplicateRecovCoord attribute.
	 * @param mqrcDuplicateRecovCoord the new value of mqrcDuplicateRecovCoord
	 */
	public void setMqrcDuplicateRecovCoord(int mqrcDuplicateRecovCoord) {
		this.mqrcDuplicateRecovCoord.setValue(mqrcDuplicateRecovCoord);
	}
	/**
	 * Gets the reference for attribute mqrcPmoError.
	 * @return the mqrcPmoError attribute reference
	 */
	public ElementaryRangeReference getMqrcPmoErrorReference() {
		return mqrcPmoError.getReference();
	}

	/**
	 * Getter for mqrcPmoError attribute.
	 * @return mqrcPmoError attribute
	 */
	public int getMqrcPmoError() {
		return mqrcPmoError.getValue();
	}

	/**
	 * Setter for mqrcPmoError attribute.
	 * @param mqrcPmoError the new value of mqrcPmoError
	 */
	public void setMqrcPmoError(int mqrcPmoError) {
		this.mqrcPmoError.setValue(mqrcPmoError);
	}
	/**
	 * Gets the reference for attribute mqrcApiExitNotFound.
	 * @return the mqrcApiExitNotFound attribute reference
	 */
	public ElementaryRangeReference getMqrcApiExitNotFoundReference() {
		return mqrcApiExitNotFound.getReference();
	}

	/**
	 * Getter for mqrcApiExitNotFound attribute.
	 * @return mqrcApiExitNotFound attribute
	 */
	public int getMqrcApiExitNotFound() {
		return mqrcApiExitNotFound.getValue();
	}

	/**
	 * Setter for mqrcApiExitNotFound attribute.
	 * @param mqrcApiExitNotFound the new value of mqrcApiExitNotFound
	 */
	public void setMqrcApiExitNotFound(int mqrcApiExitNotFound) {
		this.mqrcApiExitNotFound.setValue(mqrcApiExitNotFound);
	}
	/**
	 * Gets the reference for attribute mqrcApiExitLoadError.
	 * @return the mqrcApiExitLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcApiExitLoadErrorReference() {
		return mqrcApiExitLoadError.getReference();
	}

	/**
	 * Getter for mqrcApiExitLoadError attribute.
	 * @return mqrcApiExitLoadError attribute
	 */
	public int getMqrcApiExitLoadError() {
		return mqrcApiExitLoadError.getValue();
	}

	/**
	 * Setter for mqrcApiExitLoadError attribute.
	 * @param mqrcApiExitLoadError the new value of mqrcApiExitLoadError
	 */
	public void setMqrcApiExitLoadError(int mqrcApiExitLoadError) {
		this.mqrcApiExitLoadError.setValue(mqrcApiExitLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcRemoteQNameError.
	 * @return the mqrcRemoteQNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcRemoteQNameErrorReference() {
		return mqrcRemoteQNameError.getReference();
	}

	/**
	 * Getter for mqrcRemoteQNameError attribute.
	 * @return mqrcRemoteQNameError attribute
	 */
	public int getMqrcRemoteQNameError() {
		return mqrcRemoteQNameError.getValue();
	}

	/**
	 * Setter for mqrcRemoteQNameError attribute.
	 * @param mqrcRemoteQNameError the new value of mqrcRemoteQNameError
	 */
	public void setMqrcRemoteQNameError(int mqrcRemoteQNameError) {
		this.mqrcRemoteQNameError.setValue(mqrcRemoteQNameError);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentPersistence.
	 * @return the mqrcInconsistentPersistence attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentPersistenceReference() {
		return mqrcInconsistentPersistence.getReference();
	}

	/**
	 * Getter for mqrcInconsistentPersistence attribute.
	 * @return mqrcInconsistentPersistence attribute
	 */
	public int getMqrcInconsistentPersistence() {
		return mqrcInconsistentPersistence.getValue();
	}

	/**
	 * Setter for mqrcInconsistentPersistence attribute.
	 * @param mqrcInconsistentPersistence the new value of mqrcInconsistentPersistence
	 */
	public void setMqrcInconsistentPersistence(int mqrcInconsistentPersistence) {
		this.mqrcInconsistentPersistence.setValue(mqrcInconsistentPersistence);
	}
	/**
	 * Gets the reference for attribute mqrcGmoError.
	 * @return the mqrcGmoError attribute reference
	 */
	public ElementaryRangeReference getMqrcGmoErrorReference() {
		return mqrcGmoError.getReference();
	}

	/**
	 * Getter for mqrcGmoError attribute.
	 * @return mqrcGmoError attribute
	 */
	public int getMqrcGmoError() {
		return mqrcGmoError.getValue();
	}

	/**
	 * Setter for mqrcGmoError attribute.
	 * @param mqrcGmoError the new value of mqrcGmoError
	 */
	public void setMqrcGmoError(int mqrcGmoError) {
		this.mqrcGmoError.setValue(mqrcGmoError);
	}
	/**
	 * Gets the reference for attribute mqrcCicsBridgeRestriction.
	 * @return the mqrcCicsBridgeRestriction attribute reference
	 */
	public ElementaryRangeReference getMqrcCicsBridgeRestrictionReference() {
		return mqrcCicsBridgeRestriction.getReference();
	}

	/**
	 * Getter for mqrcCicsBridgeRestriction attribute.
	 * @return mqrcCicsBridgeRestriction attribute
	 */
	public int getMqrcCicsBridgeRestriction() {
		return mqrcCicsBridgeRestriction.getValue();
	}

	/**
	 * Setter for mqrcCicsBridgeRestriction attribute.
	 * @param mqrcCicsBridgeRestriction the new value of mqrcCicsBridgeRestriction
	 */
	public void setMqrcCicsBridgeRestriction(int mqrcCicsBridgeRestriction) {
		this.mqrcCicsBridgeRestriction.setValue(mqrcCicsBridgeRestriction);
	}
	/**
	 * Gets the reference for attribute mqrcStoppedByClusterExit.
	 * @return the mqrcStoppedByClusterExit attribute reference
	 */
	public ElementaryRangeReference getMqrcStoppedByClusterExitReference() {
		return mqrcStoppedByClusterExit.getReference();
	}

	/**
	 * Getter for mqrcStoppedByClusterExit attribute.
	 * @return mqrcStoppedByClusterExit attribute
	 */
	public int getMqrcStoppedByClusterExit() {
		return mqrcStoppedByClusterExit.getValue();
	}

	/**
	 * Setter for mqrcStoppedByClusterExit attribute.
	 * @param mqrcStoppedByClusterExit the new value of mqrcStoppedByClusterExit
	 */
	public void setMqrcStoppedByClusterExit(int mqrcStoppedByClusterExit) {
		this.mqrcStoppedByClusterExit.setValue(mqrcStoppedByClusterExit);
	}
	/**
	 * Gets the reference for attribute mqrcClusterResolutionError.
	 * @return the mqrcClusterResolutionError attribute reference
	 */
	public ElementaryRangeReference getMqrcClusterResolutionErrorReference() {
		return mqrcClusterResolutionError.getReference();
	}

	/**
	 * Getter for mqrcClusterResolutionError attribute.
	 * @return mqrcClusterResolutionError attribute
	 */
	public int getMqrcClusterResolutionError() {
		return mqrcClusterResolutionError.getValue();
	}

	/**
	 * Setter for mqrcClusterResolutionError attribute.
	 * @param mqrcClusterResolutionError the new value of mqrcClusterResolutionError
	 */
	public void setMqrcClusterResolutionError(int mqrcClusterResolutionError) {
		this.mqrcClusterResolutionError.setValue(mqrcClusterResolutionError);
	}
	/**
	 * Gets the reference for attribute mqrcConvertedStringTooBig.
	 * @return the mqrcConvertedStringTooBig attribute reference
	 */
	public ElementaryRangeReference getMqrcConvertedStringTooBigReference() {
		return mqrcConvertedStringTooBig.getReference();
	}

	/**
	 * Getter for mqrcConvertedStringTooBig attribute.
	 * @return mqrcConvertedStringTooBig attribute
	 */
	public int getMqrcConvertedStringTooBig() {
		return mqrcConvertedStringTooBig.getValue();
	}

	/**
	 * Setter for mqrcConvertedStringTooBig attribute.
	 * @param mqrcConvertedStringTooBig the new value of mqrcConvertedStringTooBig
	 */
	public void setMqrcConvertedStringTooBig(int mqrcConvertedStringTooBig) {
		this.mqrcConvertedStringTooBig.setValue(mqrcConvertedStringTooBig);
	}
	/**
	 * Gets the reference for attribute mqrcTmcError.
	 * @return the mqrcTmcError attribute reference
	 */
	public ElementaryRangeReference getMqrcTmcErrorReference() {
		return mqrcTmcError.getReference();
	}

	/**
	 * Getter for mqrcTmcError attribute.
	 * @return mqrcTmcError attribute
	 */
	public int getMqrcTmcError() {
		return mqrcTmcError.getValue();
	}

	/**
	 * Setter for mqrcTmcError attribute.
	 * @param mqrcTmcError the new value of mqrcTmcError
	 */
	public void setMqrcTmcError(int mqrcTmcError) {
		this.mqrcTmcError.setValue(mqrcTmcError);
	}
	/**
	 * Gets the reference for attribute mqrcStorageMediumFull.
	 * @return the mqrcStorageMediumFull attribute reference
	 */
	public ElementaryRangeReference getMqrcStorageMediumFullReference() {
		return mqrcStorageMediumFull.getReference();
	}

	/**
	 * Getter for mqrcStorageMediumFull attribute.
	 * @return mqrcStorageMediumFull attribute
	 */
	public int getMqrcStorageMediumFull() {
		return mqrcStorageMediumFull.getValue();
	}

	/**
	 * Setter for mqrcStorageMediumFull attribute.
	 * @param mqrcStorageMediumFull the new value of mqrcStorageMediumFull
	 */
	public void setMqrcStorageMediumFull(int mqrcStorageMediumFull) {
		this.mqrcStorageMediumFull.setValue(mqrcStorageMediumFull);
	}
	/**
	 * Gets the reference for attribute mqrcPagesetFull.
	 * @return the mqrcPagesetFull attribute reference
	 */
	public ElementaryRangeReference getMqrcPagesetFullReference() {
		return mqrcPagesetFull.getReference();
	}

	/**
	 * Getter for mqrcPagesetFull attribute.
	 * @return mqrcPagesetFull attribute
	 */
	public int getMqrcPagesetFull() {
		return mqrcPagesetFull.getValue();
	}

	/**
	 * Setter for mqrcPagesetFull attribute.
	 * @param mqrcPagesetFull the new value of mqrcPagesetFull
	 */
	public void setMqrcPagesetFull(int mqrcPagesetFull) {
		this.mqrcPagesetFull.setValue(mqrcPagesetFull);
	}
	/**
	 * Gets the reference for attribute mqrcPagesetError.
	 * @return the mqrcPagesetError attribute reference
	 */
	public ElementaryRangeReference getMqrcPagesetErrorReference() {
		return mqrcPagesetError.getReference();
	}

	/**
	 * Getter for mqrcPagesetError attribute.
	 * @return mqrcPagesetError attribute
	 */
	public int getMqrcPagesetError() {
		return mqrcPagesetError.getValue();
	}

	/**
	 * Setter for mqrcPagesetError attribute.
	 * @param mqrcPagesetError the new value of mqrcPagesetError
	 */
	public void setMqrcPagesetError(int mqrcPagesetError) {
		this.mqrcPagesetError.setValue(mqrcPagesetError);
	}
	/**
	 * Gets the reference for attribute mqrcNameNotValidForType.
	 * @return the mqrcNameNotValidForType attribute reference
	 */
	public ElementaryRangeReference getMqrcNameNotValidForTypeReference() {
		return mqrcNameNotValidForType.getReference();
	}

	/**
	 * Getter for mqrcNameNotValidForType attribute.
	 * @return mqrcNameNotValidForType attribute
	 */
	public int getMqrcNameNotValidForType() {
		return mqrcNameNotValidForType.getValue();
	}

	/**
	 * Setter for mqrcNameNotValidForType attribute.
	 * @param mqrcNameNotValidForType the new value of mqrcNameNotValidForType
	 */
	public void setMqrcNameNotValidForType(int mqrcNameNotValidForType) {
		this.mqrcNameNotValidForType.setValue(mqrcNameNotValidForType);
	}
	/**
	 * Gets the reference for attribute mqrcUnexpectedError.
	 * @return the mqrcUnexpectedError attribute reference
	 */
	public ElementaryRangeReference getMqrcUnexpectedErrorReference() {
		return mqrcUnexpectedError.getReference();
	}

	/**
	 * Getter for mqrcUnexpectedError attribute.
	 * @return mqrcUnexpectedError attribute
	 */
	public int getMqrcUnexpectedError() {
		return mqrcUnexpectedError.getValue();
	}

	/**
	 * Setter for mqrcUnexpectedError attribute.
	 * @param mqrcUnexpectedError the new value of mqrcUnexpectedError
	 */
	public void setMqrcUnexpectedError(int mqrcUnexpectedError) {
		this.mqrcUnexpectedError.setValue(mqrcUnexpectedError);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownXmitQ.
	 * @return the mqrcUnknownXmitQ attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownXmitQReference() {
		return mqrcUnknownXmitQ.getReference();
	}

	/**
	 * Getter for mqrcUnknownXmitQ attribute.
	 * @return mqrcUnknownXmitQ attribute
	 */
	public int getMqrcUnknownXmitQ() {
		return mqrcUnknownXmitQ.getValue();
	}

	/**
	 * Setter for mqrcUnknownXmitQ attribute.
	 * @param mqrcUnknownXmitQ the new value of mqrcUnknownXmitQ
	 */
	public void setMqrcUnknownXmitQ(int mqrcUnknownXmitQ) {
		this.mqrcUnknownXmitQ.setValue(mqrcUnknownXmitQ);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownDefXmitQ.
	 * @return the mqrcUnknownDefXmitQ attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownDefXmitQReference() {
		return mqrcUnknownDefXmitQ.getReference();
	}

	/**
	 * Getter for mqrcUnknownDefXmitQ attribute.
	 * @return mqrcUnknownDefXmitQ attribute
	 */
	public int getMqrcUnknownDefXmitQ() {
		return mqrcUnknownDefXmitQ.getValue();
	}

	/**
	 * Setter for mqrcUnknownDefXmitQ attribute.
	 * @param mqrcUnknownDefXmitQ the new value of mqrcUnknownDefXmitQ
	 */
	public void setMqrcUnknownDefXmitQ(int mqrcUnknownDefXmitQ) {
		this.mqrcUnknownDefXmitQ.setValue(mqrcUnknownDefXmitQ);
	}
	/**
	 * Gets the reference for attribute mqrcDefXmitQTypeError.
	 * @return the mqrcDefXmitQTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcDefXmitQTypeErrorReference() {
		return mqrcDefXmitQTypeError.getReference();
	}

	/**
	 * Getter for mqrcDefXmitQTypeError attribute.
	 * @return mqrcDefXmitQTypeError attribute
	 */
	public int getMqrcDefXmitQTypeError() {
		return mqrcDefXmitQTypeError.getValue();
	}

	/**
	 * Setter for mqrcDefXmitQTypeError attribute.
	 * @param mqrcDefXmitQTypeError the new value of mqrcDefXmitQTypeError
	 */
	public void setMqrcDefXmitQTypeError(int mqrcDefXmitQTypeError) {
		this.mqrcDefXmitQTypeError.setValue(mqrcDefXmitQTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcDefXmitQUsageError.
	 * @return the mqrcDefXmitQUsageError attribute reference
	 */
	public ElementaryRangeReference getMqrcDefXmitQUsageErrorReference() {
		return mqrcDefXmitQUsageError.getReference();
	}

	/**
	 * Getter for mqrcDefXmitQUsageError attribute.
	 * @return mqrcDefXmitQUsageError attribute
	 */
	public int getMqrcDefXmitQUsageError() {
		return mqrcDefXmitQUsageError.getValue();
	}

	/**
	 * Setter for mqrcDefXmitQUsageError attribute.
	 * @param mqrcDefXmitQUsageError the new value of mqrcDefXmitQUsageError
	 */
	public void setMqrcDefXmitQUsageError(int mqrcDefXmitQUsageError) {
		this.mqrcDefXmitQUsageError.setValue(mqrcDefXmitQUsageError);
	}
	/**
	 * Gets the reference for attribute mqrcMsgMarkedBrowseCoOp.
	 * @return the mqrcMsgMarkedBrowseCoOp attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgMarkedBrowseCoOpReference() {
		return mqrcMsgMarkedBrowseCoOp.getReference();
	}

	/**
	 * Getter for mqrcMsgMarkedBrowseCoOp attribute.
	 * @return mqrcMsgMarkedBrowseCoOp attribute
	 */
	public int getMqrcMsgMarkedBrowseCoOp() {
		return mqrcMsgMarkedBrowseCoOp.getValue();
	}

	/**
	 * Setter for mqrcMsgMarkedBrowseCoOp attribute.
	 * @param mqrcMsgMarkedBrowseCoOp the new value of mqrcMsgMarkedBrowseCoOp
	 */
	public void setMqrcMsgMarkedBrowseCoOp(int mqrcMsgMarkedBrowseCoOp) {
		this.mqrcMsgMarkedBrowseCoOp.setValue(mqrcMsgMarkedBrowseCoOp);
	}
	/**
	 * Gets the reference for attribute mqrcNameInUse.
	 * @return the mqrcNameInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcNameInUseReference() {
		return mqrcNameInUse.getReference();
	}

	/**
	 * Getter for mqrcNameInUse attribute.
	 * @return mqrcNameInUse attribute
	 */
	public int getMqrcNameInUse() {
		return mqrcNameInUse.getValue();
	}

	/**
	 * Setter for mqrcNameInUse attribute.
	 * @param mqrcNameInUse the new value of mqrcNameInUse
	 */
	public void setMqrcNameInUse(int mqrcNameInUse) {
		this.mqrcNameInUse.setValue(mqrcNameInUse);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionQuiescing.
	 * @return the mqrcConnectionQuiescing attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionQuiescingReference() {
		return mqrcConnectionQuiescing.getReference();
	}

	/**
	 * Getter for mqrcConnectionQuiescing attribute.
	 * @return mqrcConnectionQuiescing attribute
	 */
	public int getMqrcConnectionQuiescing() {
		return mqrcConnectionQuiescing.getValue();
	}

	/**
	 * Setter for mqrcConnectionQuiescing attribute.
	 * @param mqrcConnectionQuiescing the new value of mqrcConnectionQuiescing
	 */
	public void setMqrcConnectionQuiescing(int mqrcConnectionQuiescing) {
		this.mqrcConnectionQuiescing.setValue(mqrcConnectionQuiescing);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionStopping.
	 * @return the mqrcConnectionStopping attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionStoppingReference() {
		return mqrcConnectionStopping.getReference();
	}

	/**
	 * Getter for mqrcConnectionStopping attribute.
	 * @return mqrcConnectionStopping attribute
	 */
	public int getMqrcConnectionStopping() {
		return mqrcConnectionStopping.getValue();
	}

	/**
	 * Setter for mqrcConnectionStopping attribute.
	 * @param mqrcConnectionStopping the new value of mqrcConnectionStopping
	 */
	public void setMqrcConnectionStopping(int mqrcConnectionStopping) {
		this.mqrcConnectionStopping.setValue(mqrcConnectionStopping);
	}
	/**
	 * Gets the reference for attribute mqrcAdapterNotAvailable.
	 * @return the mqrcAdapterNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcAdapterNotAvailableReference() {
		return mqrcAdapterNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcAdapterNotAvailable attribute.
	 * @return mqrcAdapterNotAvailable attribute
	 */
	public int getMqrcAdapterNotAvailable() {
		return mqrcAdapterNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcAdapterNotAvailable attribute.
	 * @param mqrcAdapterNotAvailable the new value of mqrcAdapterNotAvailable
	 */
	public void setMqrcAdapterNotAvailable(int mqrcAdapterNotAvailable) {
		this.mqrcAdapterNotAvailable.setValue(mqrcAdapterNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcMsgIdError.
	 * @return the mqrcMsgIdError attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgIdErrorReference() {
		return mqrcMsgIdError.getReference();
	}

	/**
	 * Getter for mqrcMsgIdError attribute.
	 * @return mqrcMsgIdError attribute
	 */
	public int getMqrcMsgIdError() {
		return mqrcMsgIdError.getValue();
	}

	/**
	 * Setter for mqrcMsgIdError attribute.
	 * @param mqrcMsgIdError the new value of mqrcMsgIdError
	 */
	public void setMqrcMsgIdError(int mqrcMsgIdError) {
		this.mqrcMsgIdError.setValue(mqrcMsgIdError);
	}
	/**
	 * Gets the reference for attribute mqrcCorrelIdError.
	 * @return the mqrcCorrelIdError attribute reference
	 */
	public ElementaryRangeReference getMqrcCorrelIdErrorReference() {
		return mqrcCorrelIdError.getReference();
	}

	/**
	 * Getter for mqrcCorrelIdError attribute.
	 * @return mqrcCorrelIdError attribute
	 */
	public int getMqrcCorrelIdError() {
		return mqrcCorrelIdError.getValue();
	}

	/**
	 * Setter for mqrcCorrelIdError attribute.
	 * @param mqrcCorrelIdError the new value of mqrcCorrelIdError
	 */
	public void setMqrcCorrelIdError(int mqrcCorrelIdError) {
		this.mqrcCorrelIdError.setValue(mqrcCorrelIdError);
	}
	/**
	 * Gets the reference for attribute mqrcFileSystemError.
	 * @return the mqrcFileSystemError attribute reference
	 */
	public ElementaryRangeReference getMqrcFileSystemErrorReference() {
		return mqrcFileSystemError.getReference();
	}

	/**
	 * Getter for mqrcFileSystemError attribute.
	 * @return mqrcFileSystemError attribute
	 */
	public int getMqrcFileSystemError() {
		return mqrcFileSystemError.getValue();
	}

	/**
	 * Setter for mqrcFileSystemError attribute.
	 * @param mqrcFileSystemError the new value of mqrcFileSystemError
	 */
	public void setMqrcFileSystemError(int mqrcFileSystemError) {
		this.mqrcFileSystemError.setValue(mqrcFileSystemError);
	}
	/**
	 * Gets the reference for attribute mqrcNoMsgLocked.
	 * @return the mqrcNoMsgLocked attribute reference
	 */
	public ElementaryRangeReference getMqrcNoMsgLockedReference() {
		return mqrcNoMsgLocked.getReference();
	}

	/**
	 * Getter for mqrcNoMsgLocked attribute.
	 * @return mqrcNoMsgLocked attribute
	 */
	public int getMqrcNoMsgLocked() {
		return mqrcNoMsgLocked.getValue();
	}

	/**
	 * Setter for mqrcNoMsgLocked attribute.
	 * @param mqrcNoMsgLocked the new value of mqrcNoMsgLocked
	 */
	public void setMqrcNoMsgLocked(int mqrcNoMsgLocked) {
		this.mqrcNoMsgLocked.setValue(mqrcNoMsgLocked);
	}
	/**
	 * Gets the reference for attribute mqrcSoapDotnetError.
	 * @return the mqrcSoapDotnetError attribute reference
	 */
	public ElementaryRangeReference getMqrcSoapDotnetErrorReference() {
		return mqrcSoapDotnetError.getReference();
	}

	/**
	 * Getter for mqrcSoapDotnetError attribute.
	 * @return mqrcSoapDotnetError attribute
	 */
	public int getMqrcSoapDotnetError() {
		return mqrcSoapDotnetError.getValue();
	}

	/**
	 * Setter for mqrcSoapDotnetError attribute.
	 * @param mqrcSoapDotnetError the new value of mqrcSoapDotnetError
	 */
	public void setMqrcSoapDotnetError(int mqrcSoapDotnetError) {
		this.mqrcSoapDotnetError.setValue(mqrcSoapDotnetError);
	}
	/**
	 * Gets the reference for attribute mqrcSoapAxisError.
	 * @return the mqrcSoapAxisError attribute reference
	 */
	public ElementaryRangeReference getMqrcSoapAxisErrorReference() {
		return mqrcSoapAxisError.getReference();
	}

	/**
	 * Getter for mqrcSoapAxisError attribute.
	 * @return mqrcSoapAxisError attribute
	 */
	public int getMqrcSoapAxisError() {
		return mqrcSoapAxisError.getValue();
	}

	/**
	 * Setter for mqrcSoapAxisError attribute.
	 * @param mqrcSoapAxisError the new value of mqrcSoapAxisError
	 */
	public void setMqrcSoapAxisError(int mqrcSoapAxisError) {
		this.mqrcSoapAxisError.setValue(mqrcSoapAxisError);
	}
	/**
	 * Gets the reference for attribute mqrcSoapUrlError.
	 * @return the mqrcSoapUrlError attribute reference
	 */
	public ElementaryRangeReference getMqrcSoapUrlErrorReference() {
		return mqrcSoapUrlError.getReference();
	}

	/**
	 * Getter for mqrcSoapUrlError attribute.
	 * @return mqrcSoapUrlError attribute
	 */
	public int getMqrcSoapUrlError() {
		return mqrcSoapUrlError.getValue();
	}

	/**
	 * Setter for mqrcSoapUrlError attribute.
	 * @param mqrcSoapUrlError the new value of mqrcSoapUrlError
	 */
	public void setMqrcSoapUrlError(int mqrcSoapUrlError) {
		this.mqrcSoapUrlError.setValue(mqrcSoapUrlError);
	}
	/**
	 * Gets the reference for attribute mqrcFileNotAudited.
	 * @return the mqrcFileNotAudited attribute reference
	 */
	public ElementaryRangeReference getMqrcFileNotAuditedReference() {
		return mqrcFileNotAudited.getReference();
	}

	/**
	 * Getter for mqrcFileNotAudited attribute.
	 * @return mqrcFileNotAudited attribute
	 */
	public int getMqrcFileNotAudited() {
		return mqrcFileNotAudited.getValue();
	}

	/**
	 * Setter for mqrcFileNotAudited attribute.
	 * @param mqrcFileNotAudited the new value of mqrcFileNotAudited
	 */
	public void setMqrcFileNotAudited(int mqrcFileNotAudited) {
		this.mqrcFileNotAudited.setValue(mqrcFileNotAudited);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionNotAuthorized.
	 * @return the mqrcConnectionNotAuthorized attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionNotAuthorizedReference() {
		return mqrcConnectionNotAuthorized.getReference();
	}

	/**
	 * Getter for mqrcConnectionNotAuthorized attribute.
	 * @return mqrcConnectionNotAuthorized attribute
	 */
	public int getMqrcConnectionNotAuthorized() {
		return mqrcConnectionNotAuthorized.getValue();
	}

	/**
	 * Setter for mqrcConnectionNotAuthorized attribute.
	 * @param mqrcConnectionNotAuthorized the new value of mqrcConnectionNotAuthorized
	 */
	public void setMqrcConnectionNotAuthorized(int mqrcConnectionNotAuthorized) {
		this.mqrcConnectionNotAuthorized.setValue(mqrcConnectionNotAuthorized);
	}
	/**
	 * Gets the reference for attribute mqrcMsgTooBigForChannel.
	 * @return the mqrcMsgTooBigForChannel attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgTooBigForChannelReference() {
		return mqrcMsgTooBigForChannel.getReference();
	}

	/**
	 * Getter for mqrcMsgTooBigForChannel attribute.
	 * @return mqrcMsgTooBigForChannel attribute
	 */
	public int getMqrcMsgTooBigForChannel() {
		return mqrcMsgTooBigForChannel.getValue();
	}

	/**
	 * Setter for mqrcMsgTooBigForChannel attribute.
	 * @param mqrcMsgTooBigForChannel the new value of mqrcMsgTooBigForChannel
	 */
	public void setMqrcMsgTooBigForChannel(int mqrcMsgTooBigForChannel) {
		this.mqrcMsgTooBigForChannel.setValue(mqrcMsgTooBigForChannel);
	}
	/**
	 * Gets the reference for attribute mqrcCallInProgress.
	 * @return the mqrcCallInProgress attribute reference
	 */
	public ElementaryRangeReference getMqrcCallInProgressReference() {
		return mqrcCallInProgress.getReference();
	}

	/**
	 * Getter for mqrcCallInProgress attribute.
	 * @return mqrcCallInProgress attribute
	 */
	public int getMqrcCallInProgress() {
		return mqrcCallInProgress.getValue();
	}

	/**
	 * Setter for mqrcCallInProgress attribute.
	 * @param mqrcCallInProgress the new value of mqrcCallInProgress
	 */
	public void setMqrcCallInProgress(int mqrcCallInProgress) {
		this.mqrcCallInProgress.setValue(mqrcCallInProgress);
	}
	/**
	 * Gets the reference for attribute mqrcRmhError.
	 * @return the mqrcRmhError attribute reference
	 */
	public ElementaryRangeReference getMqrcRmhErrorReference() {
		return mqrcRmhError.getReference();
	}

	/**
	 * Getter for mqrcRmhError attribute.
	 * @return mqrcRmhError attribute
	 */
	public int getMqrcRmhError() {
		return mqrcRmhError.getValue();
	}

	/**
	 * Setter for mqrcRmhError attribute.
	 * @param mqrcRmhError the new value of mqrcRmhError
	 */
	public void setMqrcRmhError(int mqrcRmhError) {
		this.mqrcRmhError.setValue(mqrcRmhError);
	}
	/**
	 * Gets the reference for attribute mqrcQMgrActive.
	 * @return the mqrcQMgrActive attribute reference
	 */
	public ElementaryRangeReference getMqrcQMgrActiveReference() {
		return mqrcQMgrActive.getReference();
	}

	/**
	 * Getter for mqrcQMgrActive attribute.
	 * @return mqrcQMgrActive attribute
	 */
	public int getMqrcQMgrActive() {
		return mqrcQMgrActive.getValue();
	}

	/**
	 * Setter for mqrcQMgrActive attribute.
	 * @param mqrcQMgrActive the new value of mqrcQMgrActive
	 */
	public void setMqrcQMgrActive(int mqrcQMgrActive) {
		this.mqrcQMgrActive.setValue(mqrcQMgrActive);
	}
	/**
	 * Gets the reference for attribute mqrcQMgrNotActive.
	 * @return the mqrcQMgrNotActive attribute reference
	 */
	public ElementaryRangeReference getMqrcQMgrNotActiveReference() {
		return mqrcQMgrNotActive.getReference();
	}

	/**
	 * Getter for mqrcQMgrNotActive attribute.
	 * @return mqrcQMgrNotActive attribute
	 */
	public int getMqrcQMgrNotActive() {
		return mqrcQMgrNotActive.getValue();
	}

	/**
	 * Setter for mqrcQMgrNotActive attribute.
	 * @param mqrcQMgrNotActive the new value of mqrcQMgrNotActive
	 */
	public void setMqrcQMgrNotActive(int mqrcQMgrNotActive) {
		this.mqrcQMgrNotActive.setValue(mqrcQMgrNotActive);
	}
	/**
	 * Gets the reference for attribute mqrcQDepthHigh.
	 * @return the mqrcQDepthHigh attribute reference
	 */
	public ElementaryRangeReference getMqrcQDepthHighReference() {
		return mqrcQDepthHigh.getReference();
	}

	/**
	 * Getter for mqrcQDepthHigh attribute.
	 * @return mqrcQDepthHigh attribute
	 */
	public int getMqrcQDepthHigh() {
		return mqrcQDepthHigh.getValue();
	}

	/**
	 * Setter for mqrcQDepthHigh attribute.
	 * @param mqrcQDepthHigh the new value of mqrcQDepthHigh
	 */
	public void setMqrcQDepthHigh(int mqrcQDepthHigh) {
		this.mqrcQDepthHigh.setValue(mqrcQDepthHigh);
	}
	/**
	 * Gets the reference for attribute mqrcQDepthLow.
	 * @return the mqrcQDepthLow attribute reference
	 */
	public ElementaryRangeReference getMqrcQDepthLowReference() {
		return mqrcQDepthLow.getReference();
	}

	/**
	 * Getter for mqrcQDepthLow attribute.
	 * @return mqrcQDepthLow attribute
	 */
	public int getMqrcQDepthLow() {
		return mqrcQDepthLow.getValue();
	}

	/**
	 * Setter for mqrcQDepthLow attribute.
	 * @param mqrcQDepthLow the new value of mqrcQDepthLow
	 */
	public void setMqrcQDepthLow(int mqrcQDepthLow) {
		this.mqrcQDepthLow.setValue(mqrcQDepthLow);
	}
	/**
	 * Gets the reference for attribute mqrcQServiceIntervalHigh.
	 * @return the mqrcQServiceIntervalHigh attribute reference
	 */
	public ElementaryRangeReference getMqrcQServiceIntervalHighReference() {
		return mqrcQServiceIntervalHigh.getReference();
	}

	/**
	 * Getter for mqrcQServiceIntervalHigh attribute.
	 * @return mqrcQServiceIntervalHigh attribute
	 */
	public int getMqrcQServiceIntervalHigh() {
		return mqrcQServiceIntervalHigh.getValue();
	}

	/**
	 * Setter for mqrcQServiceIntervalHigh attribute.
	 * @param mqrcQServiceIntervalHigh the new value of mqrcQServiceIntervalHigh
	 */
	public void setMqrcQServiceIntervalHigh(int mqrcQServiceIntervalHigh) {
		this.mqrcQServiceIntervalHigh.setValue(mqrcQServiceIntervalHigh);
	}
	/**
	 * Gets the reference for attribute mqrcQServiceIntervalOk.
	 * @return the mqrcQServiceIntervalOk attribute reference
	 */
	public ElementaryRangeReference getMqrcQServiceIntervalOkReference() {
		return mqrcQServiceIntervalOk.getReference();
	}

	/**
	 * Getter for mqrcQServiceIntervalOk attribute.
	 * @return mqrcQServiceIntervalOk attribute
	 */
	public int getMqrcQServiceIntervalOk() {
		return mqrcQServiceIntervalOk.getValue();
	}

	/**
	 * Setter for mqrcQServiceIntervalOk attribute.
	 * @param mqrcQServiceIntervalOk the new value of mqrcQServiceIntervalOk
	 */
	public void setMqrcQServiceIntervalOk(int mqrcQServiceIntervalOk) {
		this.mqrcQServiceIntervalOk.setValue(mqrcQServiceIntervalOk);
	}
	/**
	 * Gets the reference for attribute mqrcRfhHeaderFieldError.
	 * @return the mqrcRfhHeaderFieldError attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhHeaderFieldErrorReference() {
		return mqrcRfhHeaderFieldError.getReference();
	}

	/**
	 * Getter for mqrcRfhHeaderFieldError attribute.
	 * @return mqrcRfhHeaderFieldError attribute
	 */
	public int getMqrcRfhHeaderFieldError() {
		return mqrcRfhHeaderFieldError.getValue();
	}

	/**
	 * Setter for mqrcRfhHeaderFieldError attribute.
	 * @param mqrcRfhHeaderFieldError the new value of mqrcRfhHeaderFieldError
	 */
	public void setMqrcRfhHeaderFieldError(int mqrcRfhHeaderFieldError) {
		this.mqrcRfhHeaderFieldError.setValue(mqrcRfhHeaderFieldError);
	}
	/**
	 * Gets the reference for attribute mqrcRasPropertyError.
	 * @return the mqrcRasPropertyError attribute reference
	 */
	public ElementaryRangeReference getMqrcRasPropertyErrorReference() {
		return mqrcRasPropertyError.getReference();
	}

	/**
	 * Getter for mqrcRasPropertyError attribute.
	 * @return mqrcRasPropertyError attribute
	 */
	public int getMqrcRasPropertyError() {
		return mqrcRasPropertyError.getValue();
	}

	/**
	 * Setter for mqrcRasPropertyError attribute.
	 * @param mqrcRasPropertyError the new value of mqrcRasPropertyError
	 */
	public void setMqrcRasPropertyError(int mqrcRasPropertyError) {
		this.mqrcRasPropertyError.setValue(mqrcRasPropertyError);
	}
	/**
	 * Gets the reference for attribute mqrcUnitOfWorkNotStarted.
	 * @return the mqrcUnitOfWorkNotStarted attribute reference
	 */
	public ElementaryRangeReference getMqrcUnitOfWorkNotStartedReference() {
		return mqrcUnitOfWorkNotStarted.getReference();
	}

	/**
	 * Getter for mqrcUnitOfWorkNotStarted attribute.
	 * @return mqrcUnitOfWorkNotStarted attribute
	 */
	public int getMqrcUnitOfWorkNotStarted() {
		return mqrcUnitOfWorkNotStarted.getValue();
	}

	/**
	 * Setter for mqrcUnitOfWorkNotStarted attribute.
	 * @param mqrcUnitOfWorkNotStarted the new value of mqrcUnitOfWorkNotStarted
	 */
	public void setMqrcUnitOfWorkNotStarted(int mqrcUnitOfWorkNotStarted) {
		this.mqrcUnitOfWorkNotStarted.setValue(mqrcUnitOfWorkNotStarted);
	}
	/**
	 * Gets the reference for attribute mqrcChannelAutoDefOk.
	 * @return the mqrcChannelAutoDefOk attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelAutoDefOkReference() {
		return mqrcChannelAutoDefOk.getReference();
	}

	/**
	 * Getter for mqrcChannelAutoDefOk attribute.
	 * @return mqrcChannelAutoDefOk attribute
	 */
	public int getMqrcChannelAutoDefOk() {
		return mqrcChannelAutoDefOk.getValue();
	}

	/**
	 * Setter for mqrcChannelAutoDefOk attribute.
	 * @param mqrcChannelAutoDefOk the new value of mqrcChannelAutoDefOk
	 */
	public void setMqrcChannelAutoDefOk(int mqrcChannelAutoDefOk) {
		this.mqrcChannelAutoDefOk.setValue(mqrcChannelAutoDefOk);
	}
	/**
	 * Gets the reference for attribute mqrcChannelAutoDefError.
	 * @return the mqrcChannelAutoDefError attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelAutoDefErrorReference() {
		return mqrcChannelAutoDefError.getReference();
	}

	/**
	 * Getter for mqrcChannelAutoDefError attribute.
	 * @return mqrcChannelAutoDefError attribute
	 */
	public int getMqrcChannelAutoDefError() {
		return mqrcChannelAutoDefError.getValue();
	}

	/**
	 * Setter for mqrcChannelAutoDefError attribute.
	 * @param mqrcChannelAutoDefError the new value of mqrcChannelAutoDefError
	 */
	public void setMqrcChannelAutoDefError(int mqrcChannelAutoDefError) {
		this.mqrcChannelAutoDefError.setValue(mqrcChannelAutoDefError);
	}
	/**
	 * Gets the reference for attribute mqrcCfhError.
	 * @return the mqrcCfhError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfhErrorReference() {
		return mqrcCfhError.getReference();
	}

	/**
	 * Getter for mqrcCfhError attribute.
	 * @return mqrcCfhError attribute
	 */
	public int getMqrcCfhError() {
		return mqrcCfhError.getValue();
	}

	/**
	 * Setter for mqrcCfhError attribute.
	 * @param mqrcCfhError the new value of mqrcCfhError
	 */
	public void setMqrcCfhError(int mqrcCfhError) {
		this.mqrcCfhError.setValue(mqrcCfhError);
	}
	/**
	 * Gets the reference for attribute mqrcCfilError.
	 * @return the mqrcCfilError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfilErrorReference() {
		return mqrcCfilError.getReference();
	}

	/**
	 * Getter for mqrcCfilError attribute.
	 * @return mqrcCfilError attribute
	 */
	public int getMqrcCfilError() {
		return mqrcCfilError.getValue();
	}

	/**
	 * Setter for mqrcCfilError attribute.
	 * @param mqrcCfilError the new value of mqrcCfilError
	 */
	public void setMqrcCfilError(int mqrcCfilError) {
		this.mqrcCfilError.setValue(mqrcCfilError);
	}
	/**
	 * Gets the reference for attribute mqrcCfinError.
	 * @return the mqrcCfinError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfinErrorReference() {
		return mqrcCfinError.getReference();
	}

	/**
	 * Getter for mqrcCfinError attribute.
	 * @return mqrcCfinError attribute
	 */
	public int getMqrcCfinError() {
		return mqrcCfinError.getValue();
	}

	/**
	 * Setter for mqrcCfinError attribute.
	 * @param mqrcCfinError the new value of mqrcCfinError
	 */
	public void setMqrcCfinError(int mqrcCfinError) {
		this.mqrcCfinError.setValue(mqrcCfinError);
	}
	/**
	 * Gets the reference for attribute mqrcCfslError.
	 * @return the mqrcCfslError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfslErrorReference() {
		return mqrcCfslError.getReference();
	}

	/**
	 * Getter for mqrcCfslError attribute.
	 * @return mqrcCfslError attribute
	 */
	public int getMqrcCfslError() {
		return mqrcCfslError.getValue();
	}

	/**
	 * Setter for mqrcCfslError attribute.
	 * @param mqrcCfslError the new value of mqrcCfslError
	 */
	public void setMqrcCfslError(int mqrcCfslError) {
		this.mqrcCfslError.setValue(mqrcCfslError);
	}
	/**
	 * Gets the reference for attribute mqrcCfstError.
	 * @return the mqrcCfstError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfstErrorReference() {
		return mqrcCfstError.getReference();
	}

	/**
	 * Getter for mqrcCfstError attribute.
	 * @return mqrcCfstError attribute
	 */
	public int getMqrcCfstError() {
		return mqrcCfstError.getValue();
	}

	/**
	 * Setter for mqrcCfstError attribute.
	 * @param mqrcCfstError the new value of mqrcCfstError
	 */
	public void setMqrcCfstError(int mqrcCfstError) {
		this.mqrcCfstError.setValue(mqrcCfstError);
	}
	/**
	 * Gets the reference for attribute mqrcIncompleteGroup.
	 * @return the mqrcIncompleteGroup attribute reference
	 */
	public ElementaryRangeReference getMqrcIncompleteGroupReference() {
		return mqrcIncompleteGroup.getReference();
	}

	/**
	 * Getter for mqrcIncompleteGroup attribute.
	 * @return mqrcIncompleteGroup attribute
	 */
	public int getMqrcIncompleteGroup() {
		return mqrcIncompleteGroup.getValue();
	}

	/**
	 * Setter for mqrcIncompleteGroup attribute.
	 * @param mqrcIncompleteGroup the new value of mqrcIncompleteGroup
	 */
	public void setMqrcIncompleteGroup(int mqrcIncompleteGroup) {
		this.mqrcIncompleteGroup.setValue(mqrcIncompleteGroup);
	}
	/**
	 * Gets the reference for attribute mqrcIncompleteMsg.
	 * @return the mqrcIncompleteMsg attribute reference
	 */
	public ElementaryRangeReference getMqrcIncompleteMsgReference() {
		return mqrcIncompleteMsg.getReference();
	}

	/**
	 * Getter for mqrcIncompleteMsg attribute.
	 * @return mqrcIncompleteMsg attribute
	 */
	public int getMqrcIncompleteMsg() {
		return mqrcIncompleteMsg.getValue();
	}

	/**
	 * Setter for mqrcIncompleteMsg attribute.
	 * @param mqrcIncompleteMsg the new value of mqrcIncompleteMsg
	 */
	public void setMqrcIncompleteMsg(int mqrcIncompleteMsg) {
		this.mqrcIncompleteMsg.setValue(mqrcIncompleteMsg);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentCcsids.
	 * @return the mqrcInconsistentCcsids attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentCcsidsReference() {
		return mqrcInconsistentCcsids.getReference();
	}

	/**
	 * Getter for mqrcInconsistentCcsids attribute.
	 * @return mqrcInconsistentCcsids attribute
	 */
	public int getMqrcInconsistentCcsids() {
		return mqrcInconsistentCcsids.getValue();
	}

	/**
	 * Setter for mqrcInconsistentCcsids attribute.
	 * @param mqrcInconsistentCcsids the new value of mqrcInconsistentCcsids
	 */
	public void setMqrcInconsistentCcsids(int mqrcInconsistentCcsids) {
		this.mqrcInconsistentCcsids.setValue(mqrcInconsistentCcsids);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentEncodings.
	 * @return the mqrcInconsistentEncodings attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentEncodingsReference() {
		return mqrcInconsistentEncodings.getReference();
	}

	/**
	 * Getter for mqrcInconsistentEncodings attribute.
	 * @return mqrcInconsistentEncodings attribute
	 */
	public int getMqrcInconsistentEncodings() {
		return mqrcInconsistentEncodings.getValue();
	}

	/**
	 * Setter for mqrcInconsistentEncodings attribute.
	 * @param mqrcInconsistentEncodings the new value of mqrcInconsistentEncodings
	 */
	public void setMqrcInconsistentEncodings(int mqrcInconsistentEncodings) {
		this.mqrcInconsistentEncodings.setValue(mqrcInconsistentEncodings);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentUow.
	 * @return the mqrcInconsistentUow attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentUowReference() {
		return mqrcInconsistentUow.getReference();
	}

	/**
	 * Getter for mqrcInconsistentUow attribute.
	 * @return mqrcInconsistentUow attribute
	 */
	public int getMqrcInconsistentUow() {
		return mqrcInconsistentUow.getValue();
	}

	/**
	 * Setter for mqrcInconsistentUow attribute.
	 * @param mqrcInconsistentUow the new value of mqrcInconsistentUow
	 */
	public void setMqrcInconsistentUow(int mqrcInconsistentUow) {
		this.mqrcInconsistentUow.setValue(mqrcInconsistentUow);
	}
	/**
	 * Gets the reference for attribute mqrcInvalidMsgUnderCursor.
	 * @return the mqrcInvalidMsgUnderCursor attribute reference
	 */
	public ElementaryRangeReference getMqrcInvalidMsgUnderCursorReference() {
		return mqrcInvalidMsgUnderCursor.getReference();
	}

	/**
	 * Getter for mqrcInvalidMsgUnderCursor attribute.
	 * @return mqrcInvalidMsgUnderCursor attribute
	 */
	public int getMqrcInvalidMsgUnderCursor() {
		return mqrcInvalidMsgUnderCursor.getValue();
	}

	/**
	 * Setter for mqrcInvalidMsgUnderCursor attribute.
	 * @param mqrcInvalidMsgUnderCursor the new value of mqrcInvalidMsgUnderCursor
	 */
	public void setMqrcInvalidMsgUnderCursor(int mqrcInvalidMsgUnderCursor) {
		this.mqrcInvalidMsgUnderCursor.setValue(mqrcInvalidMsgUnderCursor);
	}
	/**
	 * Gets the reference for attribute mqrcMatchOptionsError.
	 * @return the mqrcMatchOptionsError attribute reference
	 */
	public ElementaryRangeReference getMqrcMatchOptionsErrorReference() {
		return mqrcMatchOptionsError.getReference();
	}

	/**
	 * Getter for mqrcMatchOptionsError attribute.
	 * @return mqrcMatchOptionsError attribute
	 */
	public int getMqrcMatchOptionsError() {
		return mqrcMatchOptionsError.getValue();
	}

	/**
	 * Setter for mqrcMatchOptionsError attribute.
	 * @param mqrcMatchOptionsError the new value of mqrcMatchOptionsError
	 */
	public void setMqrcMatchOptionsError(int mqrcMatchOptionsError) {
		this.mqrcMatchOptionsError.setValue(mqrcMatchOptionsError);
	}
	/**
	 * Gets the reference for attribute mqrcMdeError.
	 * @return the mqrcMdeError attribute reference
	 */
	public ElementaryRangeReference getMqrcMdeErrorReference() {
		return mqrcMdeError.getReference();
	}

	/**
	 * Getter for mqrcMdeError attribute.
	 * @return mqrcMdeError attribute
	 */
	public int getMqrcMdeError() {
		return mqrcMdeError.getValue();
	}

	/**
	 * Setter for mqrcMdeError attribute.
	 * @param mqrcMdeError the new value of mqrcMdeError
	 */
	public void setMqrcMdeError(int mqrcMdeError) {
		this.mqrcMdeError.setValue(mqrcMdeError);
	}
	/**
	 * Gets the reference for attribute mqrcMsgFlagsError.
	 * @return the mqrcMsgFlagsError attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgFlagsErrorReference() {
		return mqrcMsgFlagsError.getReference();
	}

	/**
	 * Getter for mqrcMsgFlagsError attribute.
	 * @return mqrcMsgFlagsError attribute
	 */
	public int getMqrcMsgFlagsError() {
		return mqrcMsgFlagsError.getValue();
	}

	/**
	 * Setter for mqrcMsgFlagsError attribute.
	 * @param mqrcMsgFlagsError the new value of mqrcMsgFlagsError
	 */
	public void setMqrcMsgFlagsError(int mqrcMsgFlagsError) {
		this.mqrcMsgFlagsError.setValue(mqrcMsgFlagsError);
	}
	/**
	 * Gets the reference for attribute mqrcMsgSeqNumberError.
	 * @return the mqrcMsgSeqNumberError attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgSeqNumberErrorReference() {
		return mqrcMsgSeqNumberError.getReference();
	}

	/**
	 * Getter for mqrcMsgSeqNumberError attribute.
	 * @return mqrcMsgSeqNumberError attribute
	 */
	public int getMqrcMsgSeqNumberError() {
		return mqrcMsgSeqNumberError.getValue();
	}

	/**
	 * Setter for mqrcMsgSeqNumberError attribute.
	 * @param mqrcMsgSeqNumberError the new value of mqrcMsgSeqNumberError
	 */
	public void setMqrcMsgSeqNumberError(int mqrcMsgSeqNumberError) {
		this.mqrcMsgSeqNumberError.setValue(mqrcMsgSeqNumberError);
	}
	/**
	 * Gets the reference for attribute mqrcOffsetError.
	 * @return the mqrcOffsetError attribute reference
	 */
	public ElementaryRangeReference getMqrcOffsetErrorReference() {
		return mqrcOffsetError.getReference();
	}

	/**
	 * Getter for mqrcOffsetError attribute.
	 * @return mqrcOffsetError attribute
	 */
	public int getMqrcOffsetError() {
		return mqrcOffsetError.getValue();
	}

	/**
	 * Setter for mqrcOffsetError attribute.
	 * @param mqrcOffsetError the new value of mqrcOffsetError
	 */
	public void setMqrcOffsetError(int mqrcOffsetError) {
		this.mqrcOffsetError.setValue(mqrcOffsetError);
	}
	/**
	 * Gets the reference for attribute mqrcOriginalLengthError.
	 * @return the mqrcOriginalLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcOriginalLengthErrorReference() {
		return mqrcOriginalLengthError.getReference();
	}

	/**
	 * Getter for mqrcOriginalLengthError attribute.
	 * @return mqrcOriginalLengthError attribute
	 */
	public int getMqrcOriginalLengthError() {
		return mqrcOriginalLengthError.getValue();
	}

	/**
	 * Setter for mqrcOriginalLengthError attribute.
	 * @param mqrcOriginalLengthError the new value of mqrcOriginalLengthError
	 */
	public void setMqrcOriginalLengthError(int mqrcOriginalLengthError) {
		this.mqrcOriginalLengthError.setValue(mqrcOriginalLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcSegmentLengthZero.
	 * @return the mqrcSegmentLengthZero attribute reference
	 */
	public ElementaryRangeReference getMqrcSegmentLengthZeroReference() {
		return mqrcSegmentLengthZero.getReference();
	}

	/**
	 * Getter for mqrcSegmentLengthZero attribute.
	 * @return mqrcSegmentLengthZero attribute
	 */
	public int getMqrcSegmentLengthZero() {
		return mqrcSegmentLengthZero.getValue();
	}

	/**
	 * Setter for mqrcSegmentLengthZero attribute.
	 * @param mqrcSegmentLengthZero the new value of mqrcSegmentLengthZero
	 */
	public void setMqrcSegmentLengthZero(int mqrcSegmentLengthZero) {
		this.mqrcSegmentLengthZero.setValue(mqrcSegmentLengthZero);
	}
	/**
	 * Gets the reference for attribute mqrcUowNotAvailable.
	 * @return the mqrcUowNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcUowNotAvailableReference() {
		return mqrcUowNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcUowNotAvailable attribute.
	 * @return mqrcUowNotAvailable attribute
	 */
	public int getMqrcUowNotAvailable() {
		return mqrcUowNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcUowNotAvailable attribute.
	 * @param mqrcUowNotAvailable the new value of mqrcUowNotAvailable
	 */
	public void setMqrcUowNotAvailable(int mqrcUowNotAvailable) {
		this.mqrcUowNotAvailable.setValue(mqrcUowNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcWrongGmoVersion.
	 * @return the mqrcWrongGmoVersion attribute reference
	 */
	public ElementaryRangeReference getMqrcWrongGmoVersionReference() {
		return mqrcWrongGmoVersion.getReference();
	}

	/**
	 * Getter for mqrcWrongGmoVersion attribute.
	 * @return mqrcWrongGmoVersion attribute
	 */
	public int getMqrcWrongGmoVersion() {
		return mqrcWrongGmoVersion.getValue();
	}

	/**
	 * Setter for mqrcWrongGmoVersion attribute.
	 * @param mqrcWrongGmoVersion the new value of mqrcWrongGmoVersion
	 */
	public void setMqrcWrongGmoVersion(int mqrcWrongGmoVersion) {
		this.mqrcWrongGmoVersion.setValue(mqrcWrongGmoVersion);
	}
	/**
	 * Gets the reference for attribute mqrcWrongMdVersion.
	 * @return the mqrcWrongMdVersion attribute reference
	 */
	public ElementaryRangeReference getMqrcWrongMdVersionReference() {
		return mqrcWrongMdVersion.getReference();
	}

	/**
	 * Getter for mqrcWrongMdVersion attribute.
	 * @return mqrcWrongMdVersion attribute
	 */
	public int getMqrcWrongMdVersion() {
		return mqrcWrongMdVersion.getValue();
	}

	/**
	 * Setter for mqrcWrongMdVersion attribute.
	 * @param mqrcWrongMdVersion the new value of mqrcWrongMdVersion
	 */
	public void setMqrcWrongMdVersion(int mqrcWrongMdVersion) {
		this.mqrcWrongMdVersion.setValue(mqrcWrongMdVersion);
	}
	/**
	 * Gets the reference for attribute mqrcGroupIdError.
	 * @return the mqrcGroupIdError attribute reference
	 */
	public ElementaryRangeReference getMqrcGroupIdErrorReference() {
		return mqrcGroupIdError.getReference();
	}

	/**
	 * Getter for mqrcGroupIdError attribute.
	 * @return mqrcGroupIdError attribute
	 */
	public int getMqrcGroupIdError() {
		return mqrcGroupIdError.getValue();
	}

	/**
	 * Setter for mqrcGroupIdError attribute.
	 * @param mqrcGroupIdError the new value of mqrcGroupIdError
	 */
	public void setMqrcGroupIdError(int mqrcGroupIdError) {
		this.mqrcGroupIdError.setValue(mqrcGroupIdError);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentBrowse.
	 * @return the mqrcInconsistentBrowse attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentBrowseReference() {
		return mqrcInconsistentBrowse.getReference();
	}

	/**
	 * Getter for mqrcInconsistentBrowse attribute.
	 * @return mqrcInconsistentBrowse attribute
	 */
	public int getMqrcInconsistentBrowse() {
		return mqrcInconsistentBrowse.getValue();
	}

	/**
	 * Setter for mqrcInconsistentBrowse attribute.
	 * @param mqrcInconsistentBrowse the new value of mqrcInconsistentBrowse
	 */
	public void setMqrcInconsistentBrowse(int mqrcInconsistentBrowse) {
		this.mqrcInconsistentBrowse.setValue(mqrcInconsistentBrowse);
	}
	/**
	 * Gets the reference for attribute mqrcXqhError.
	 * @return the mqrcXqhError attribute reference
	 */
	public ElementaryRangeReference getMqrcXqhErrorReference() {
		return mqrcXqhError.getReference();
	}

	/**
	 * Getter for mqrcXqhError attribute.
	 * @return mqrcXqhError attribute
	 */
	public int getMqrcXqhError() {
		return mqrcXqhError.getValue();
	}

	/**
	 * Setter for mqrcXqhError attribute.
	 * @param mqrcXqhError the new value of mqrcXqhError
	 */
	public void setMqrcXqhError(int mqrcXqhError) {
		this.mqrcXqhError.setValue(mqrcXqhError);
	}
	/**
	 * Gets the reference for attribute mqrcSrcEnvError.
	 * @return the mqrcSrcEnvError attribute reference
	 */
	public ElementaryRangeReference getMqrcSrcEnvErrorReference() {
		return mqrcSrcEnvError.getReference();
	}

	/**
	 * Getter for mqrcSrcEnvError attribute.
	 * @return mqrcSrcEnvError attribute
	 */
	public int getMqrcSrcEnvError() {
		return mqrcSrcEnvError.getValue();
	}

	/**
	 * Setter for mqrcSrcEnvError attribute.
	 * @param mqrcSrcEnvError the new value of mqrcSrcEnvError
	 */
	public void setMqrcSrcEnvError(int mqrcSrcEnvError) {
		this.mqrcSrcEnvError.setValue(mqrcSrcEnvError);
	}
	/**
	 * Gets the reference for attribute mqrcSrcNameError.
	 * @return the mqrcSrcNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcSrcNameErrorReference() {
		return mqrcSrcNameError.getReference();
	}

	/**
	 * Getter for mqrcSrcNameError attribute.
	 * @return mqrcSrcNameError attribute
	 */
	public int getMqrcSrcNameError() {
		return mqrcSrcNameError.getValue();
	}

	/**
	 * Setter for mqrcSrcNameError attribute.
	 * @param mqrcSrcNameError the new value of mqrcSrcNameError
	 */
	public void setMqrcSrcNameError(int mqrcSrcNameError) {
		this.mqrcSrcNameError.setValue(mqrcSrcNameError);
	}
	/**
	 * Gets the reference for attribute mqrcDestEnvError.
	 * @return the mqrcDestEnvError attribute reference
	 */
	public ElementaryRangeReference getMqrcDestEnvErrorReference() {
		return mqrcDestEnvError.getReference();
	}

	/**
	 * Getter for mqrcDestEnvError attribute.
	 * @return mqrcDestEnvError attribute
	 */
	public int getMqrcDestEnvError() {
		return mqrcDestEnvError.getValue();
	}

	/**
	 * Setter for mqrcDestEnvError attribute.
	 * @param mqrcDestEnvError the new value of mqrcDestEnvError
	 */
	public void setMqrcDestEnvError(int mqrcDestEnvError) {
		this.mqrcDestEnvError.setValue(mqrcDestEnvError);
	}
	/**
	 * Gets the reference for attribute mqrcDestNameError.
	 * @return the mqrcDestNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcDestNameErrorReference() {
		return mqrcDestNameError.getReference();
	}

	/**
	 * Getter for mqrcDestNameError attribute.
	 * @return mqrcDestNameError attribute
	 */
	public int getMqrcDestNameError() {
		return mqrcDestNameError.getValue();
	}

	/**
	 * Setter for mqrcDestNameError attribute.
	 * @param mqrcDestNameError the new value of mqrcDestNameError
	 */
	public void setMqrcDestNameError(int mqrcDestNameError) {
		this.mqrcDestNameError.setValue(mqrcDestNameError);
	}
	/**
	 * Gets the reference for attribute mqrcTmError.
	 * @return the mqrcTmError attribute reference
	 */
	public ElementaryRangeReference getMqrcTmErrorReference() {
		return mqrcTmError.getReference();
	}

	/**
	 * Getter for mqrcTmError attribute.
	 * @return mqrcTmError attribute
	 */
	public int getMqrcTmError() {
		return mqrcTmError.getValue();
	}

	/**
	 * Setter for mqrcTmError attribute.
	 * @param mqrcTmError the new value of mqrcTmError
	 */
	public void setMqrcTmError(int mqrcTmError) {
		this.mqrcTmError.setValue(mqrcTmError);
	}
	/**
	 * Gets the reference for attribute mqrcClusterExitError.
	 * @return the mqrcClusterExitError attribute reference
	 */
	public ElementaryRangeReference getMqrcClusterExitErrorReference() {
		return mqrcClusterExitError.getReference();
	}

	/**
	 * Getter for mqrcClusterExitError attribute.
	 * @return mqrcClusterExitError attribute
	 */
	public int getMqrcClusterExitError() {
		return mqrcClusterExitError.getValue();
	}

	/**
	 * Setter for mqrcClusterExitError attribute.
	 * @param mqrcClusterExitError the new value of mqrcClusterExitError
	 */
	public void setMqrcClusterExitError(int mqrcClusterExitError) {
		this.mqrcClusterExitError.setValue(mqrcClusterExitError);
	}
	/**
	 * Gets the reference for attribute mqrcClusterExitLoadError.
	 * @return the mqrcClusterExitLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcClusterExitLoadErrorReference() {
		return mqrcClusterExitLoadError.getReference();
	}

	/**
	 * Getter for mqrcClusterExitLoadError attribute.
	 * @return mqrcClusterExitLoadError attribute
	 */
	public int getMqrcClusterExitLoadError() {
		return mqrcClusterExitLoadError.getValue();
	}

	/**
	 * Setter for mqrcClusterExitLoadError attribute.
	 * @param mqrcClusterExitLoadError the new value of mqrcClusterExitLoadError
	 */
	public void setMqrcClusterExitLoadError(int mqrcClusterExitLoadError) {
		this.mqrcClusterExitLoadError.setValue(mqrcClusterExitLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcClusterPutInhibited.
	 * @return the mqrcClusterPutInhibited attribute reference
	 */
	public ElementaryRangeReference getMqrcClusterPutInhibitedReference() {
		return mqrcClusterPutInhibited.getReference();
	}

	/**
	 * Getter for mqrcClusterPutInhibited attribute.
	 * @return mqrcClusterPutInhibited attribute
	 */
	public int getMqrcClusterPutInhibited() {
		return mqrcClusterPutInhibited.getValue();
	}

	/**
	 * Setter for mqrcClusterPutInhibited attribute.
	 * @param mqrcClusterPutInhibited the new value of mqrcClusterPutInhibited
	 */
	public void setMqrcClusterPutInhibited(int mqrcClusterPutInhibited) {
		this.mqrcClusterPutInhibited.setValue(mqrcClusterPutInhibited);
	}
	/**
	 * Gets the reference for attribute mqrcClusterResourceError.
	 * @return the mqrcClusterResourceError attribute reference
	 */
	public ElementaryRangeReference getMqrcClusterResourceErrorReference() {
		return mqrcClusterResourceError.getReference();
	}

	/**
	 * Getter for mqrcClusterResourceError attribute.
	 * @return mqrcClusterResourceError attribute
	 */
	public int getMqrcClusterResourceError() {
		return mqrcClusterResourceError.getValue();
	}

	/**
	 * Setter for mqrcClusterResourceError attribute.
	 * @param mqrcClusterResourceError the new value of mqrcClusterResourceError
	 */
	public void setMqrcClusterResourceError(int mqrcClusterResourceError) {
		this.mqrcClusterResourceError.setValue(mqrcClusterResourceError);
	}
	/**
	 * Gets the reference for attribute mqrcNoDestinationsAvailable.
	 * @return the mqrcNoDestinationsAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcNoDestinationsAvailableReference() {
		return mqrcNoDestinationsAvailable.getReference();
	}

	/**
	 * Getter for mqrcNoDestinationsAvailable attribute.
	 * @return mqrcNoDestinationsAvailable attribute
	 */
	public int getMqrcNoDestinationsAvailable() {
		return mqrcNoDestinationsAvailable.getValue();
	}

	/**
	 * Setter for mqrcNoDestinationsAvailable attribute.
	 * @param mqrcNoDestinationsAvailable the new value of mqrcNoDestinationsAvailable
	 */
	public void setMqrcNoDestinationsAvailable(int mqrcNoDestinationsAvailable) {
		this.mqrcNoDestinationsAvailable.setValue(mqrcNoDestinationsAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcConnTagInUse.
	 * @return the mqrcConnTagInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcConnTagInUseReference() {
		return mqrcConnTagInUse.getReference();
	}

	/**
	 * Getter for mqrcConnTagInUse attribute.
	 * @return mqrcConnTagInUse attribute
	 */
	public int getMqrcConnTagInUse() {
		return mqrcConnTagInUse.getValue();
	}

	/**
	 * Setter for mqrcConnTagInUse attribute.
	 * @param mqrcConnTagInUse the new value of mqrcConnTagInUse
	 */
	public void setMqrcConnTagInUse(int mqrcConnTagInUse) {
		this.mqrcConnTagInUse.setValue(mqrcConnTagInUse);
	}
	/**
	 * Gets the reference for attribute mqrcPartiallyConverted.
	 * @return the mqrcPartiallyConverted attribute reference
	 */
	public ElementaryRangeReference getMqrcPartiallyConvertedReference() {
		return mqrcPartiallyConverted.getReference();
	}

	/**
	 * Getter for mqrcPartiallyConverted attribute.
	 * @return mqrcPartiallyConverted attribute
	 */
	public int getMqrcPartiallyConverted() {
		return mqrcPartiallyConverted.getValue();
	}

	/**
	 * Setter for mqrcPartiallyConverted attribute.
	 * @param mqrcPartiallyConverted the new value of mqrcPartiallyConverted
	 */
	public void setMqrcPartiallyConverted(int mqrcPartiallyConverted) {
		this.mqrcPartiallyConverted.setValue(mqrcPartiallyConverted);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionError.
	 * @return the mqrcConnectionError attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionErrorReference() {
		return mqrcConnectionError.getReference();
	}

	/**
	 * Getter for mqrcConnectionError attribute.
	 * @return mqrcConnectionError attribute
	 */
	public int getMqrcConnectionError() {
		return mqrcConnectionError.getValue();
	}

	/**
	 * Setter for mqrcConnectionError attribute.
	 * @param mqrcConnectionError the new value of mqrcConnectionError
	 */
	public void setMqrcConnectionError(int mqrcConnectionError) {
		this.mqrcConnectionError.setValue(mqrcConnectionError);
	}
	/**
	 * Gets the reference for attribute mqrcOptionEnvironmentError.
	 * @return the mqrcOptionEnvironmentError attribute reference
	 */
	public ElementaryRangeReference getMqrcOptionEnvironmentErrorReference() {
		return mqrcOptionEnvironmentError.getReference();
	}

	/**
	 * Getter for mqrcOptionEnvironmentError attribute.
	 * @return mqrcOptionEnvironmentError attribute
	 */
	public int getMqrcOptionEnvironmentError() {
		return mqrcOptionEnvironmentError.getValue();
	}

	/**
	 * Setter for mqrcOptionEnvironmentError attribute.
	 * @param mqrcOptionEnvironmentError the new value of mqrcOptionEnvironmentError
	 */
	public void setMqrcOptionEnvironmentError(int mqrcOptionEnvironmentError) {
		this.mqrcOptionEnvironmentError.setValue(mqrcOptionEnvironmentError);
	}
	/**
	 * Gets the reference for attribute mqrcCdError.
	 * @return the mqrcCdError attribute reference
	 */
	public ElementaryRangeReference getMqrcCdErrorReference() {
		return mqrcCdError.getReference();
	}

	/**
	 * Getter for mqrcCdError attribute.
	 * @return mqrcCdError attribute
	 */
	public int getMqrcCdError() {
		return mqrcCdError.getValue();
	}

	/**
	 * Setter for mqrcCdError attribute.
	 * @param mqrcCdError the new value of mqrcCdError
	 */
	public void setMqrcCdError(int mqrcCdError) {
		this.mqrcCdError.setValue(mqrcCdError);
	}
	/**
	 * Gets the reference for attribute mqrcClientConnError.
	 * @return the mqrcClientConnError attribute reference
	 */
	public ElementaryRangeReference getMqrcClientConnErrorReference() {
		return mqrcClientConnError.getReference();
	}

	/**
	 * Getter for mqrcClientConnError attribute.
	 * @return mqrcClientConnError attribute
	 */
	public int getMqrcClientConnError() {
		return mqrcClientConnError.getValue();
	}

	/**
	 * Setter for mqrcClientConnError attribute.
	 * @param mqrcClientConnError the new value of mqrcClientConnError
	 */
	public void setMqrcClientConnError(int mqrcClientConnError) {
		this.mqrcClientConnError.setValue(mqrcClientConnError);
	}
	/**
	 * Gets the reference for attribute mqrcChannelStoppedByUser.
	 * @return the mqrcChannelStoppedByUser attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelStoppedByUserReference() {
		return mqrcChannelStoppedByUser.getReference();
	}

	/**
	 * Getter for mqrcChannelStoppedByUser attribute.
	 * @return mqrcChannelStoppedByUser attribute
	 */
	public int getMqrcChannelStoppedByUser() {
		return mqrcChannelStoppedByUser.getValue();
	}

	/**
	 * Setter for mqrcChannelStoppedByUser attribute.
	 * @param mqrcChannelStoppedByUser the new value of mqrcChannelStoppedByUser
	 */
	public void setMqrcChannelStoppedByUser(int mqrcChannelStoppedByUser) {
		this.mqrcChannelStoppedByUser.setValue(mqrcChannelStoppedByUser);
	}
	/**
	 * Gets the reference for attribute mqrcHconfigError.
	 * @return the mqrcHconfigError attribute reference
	 */
	public ElementaryRangeReference getMqrcHconfigErrorReference() {
		return mqrcHconfigError.getReference();
	}

	/**
	 * Getter for mqrcHconfigError attribute.
	 * @return mqrcHconfigError attribute
	 */
	public int getMqrcHconfigError() {
		return mqrcHconfigError.getValue();
	}

	/**
	 * Setter for mqrcHconfigError attribute.
	 * @param mqrcHconfigError the new value of mqrcHconfigError
	 */
	public void setMqrcHconfigError(int mqrcHconfigError) {
		this.mqrcHconfigError.setValue(mqrcHconfigError);
	}
	/**
	 * Gets the reference for attribute mqrcFunctionError.
	 * @return the mqrcFunctionError attribute reference
	 */
	public ElementaryRangeReference getMqrcFunctionErrorReference() {
		return mqrcFunctionError.getReference();
	}

	/**
	 * Getter for mqrcFunctionError attribute.
	 * @return mqrcFunctionError attribute
	 */
	public int getMqrcFunctionError() {
		return mqrcFunctionError.getValue();
	}

	/**
	 * Setter for mqrcFunctionError attribute.
	 * @param mqrcFunctionError the new value of mqrcFunctionError
	 */
	public void setMqrcFunctionError(int mqrcFunctionError) {
		this.mqrcFunctionError.setValue(mqrcFunctionError);
	}
	/**
	 * Gets the reference for attribute mqrcChannelStarted.
	 * @return the mqrcChannelStarted attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelStartedReference() {
		return mqrcChannelStarted.getReference();
	}

	/**
	 * Getter for mqrcChannelStarted attribute.
	 * @return mqrcChannelStarted attribute
	 */
	public int getMqrcChannelStarted() {
		return mqrcChannelStarted.getValue();
	}

	/**
	 * Setter for mqrcChannelStarted attribute.
	 * @param mqrcChannelStarted the new value of mqrcChannelStarted
	 */
	public void setMqrcChannelStarted(int mqrcChannelStarted) {
		this.mqrcChannelStarted.setValue(mqrcChannelStarted);
	}
	/**
	 * Gets the reference for attribute mqrcChannelStopped.
	 * @return the mqrcChannelStopped attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelStoppedReference() {
		return mqrcChannelStopped.getReference();
	}

	/**
	 * Getter for mqrcChannelStopped attribute.
	 * @return mqrcChannelStopped attribute
	 */
	public int getMqrcChannelStopped() {
		return mqrcChannelStopped.getValue();
	}

	/**
	 * Setter for mqrcChannelStopped attribute.
	 * @param mqrcChannelStopped the new value of mqrcChannelStopped
	 */
	public void setMqrcChannelStopped(int mqrcChannelStopped) {
		this.mqrcChannelStopped.setValue(mqrcChannelStopped);
	}
	/**
	 * Gets the reference for attribute mqrcChannelConvError.
	 * @return the mqrcChannelConvError attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelConvErrorReference() {
		return mqrcChannelConvError.getReference();
	}

	/**
	 * Getter for mqrcChannelConvError attribute.
	 * @return mqrcChannelConvError attribute
	 */
	public int getMqrcChannelConvError() {
		return mqrcChannelConvError.getValue();
	}

	/**
	 * Setter for mqrcChannelConvError attribute.
	 * @param mqrcChannelConvError the new value of mqrcChannelConvError
	 */
	public void setMqrcChannelConvError(int mqrcChannelConvError) {
		this.mqrcChannelConvError.setValue(mqrcChannelConvError);
	}
	/**
	 * Gets the reference for attribute mqrcServiceNotAvailable.
	 * @return the mqrcServiceNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcServiceNotAvailableReference() {
		return mqrcServiceNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcServiceNotAvailable attribute.
	 * @return mqrcServiceNotAvailable attribute
	 */
	public int getMqrcServiceNotAvailable() {
		return mqrcServiceNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcServiceNotAvailable attribute.
	 * @param mqrcServiceNotAvailable the new value of mqrcServiceNotAvailable
	 */
	public void setMqrcServiceNotAvailable(int mqrcServiceNotAvailable) {
		this.mqrcServiceNotAvailable.setValue(mqrcServiceNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcInitializationFailed.
	 * @return the mqrcInitializationFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcInitializationFailedReference() {
		return mqrcInitializationFailed.getReference();
	}

	/**
	 * Getter for mqrcInitializationFailed attribute.
	 * @return mqrcInitializationFailed attribute
	 */
	public int getMqrcInitializationFailed() {
		return mqrcInitializationFailed.getValue();
	}

	/**
	 * Setter for mqrcInitializationFailed attribute.
	 * @param mqrcInitializationFailed the new value of mqrcInitializationFailed
	 */
	public void setMqrcInitializationFailed(int mqrcInitializationFailed) {
		this.mqrcInitializationFailed.setValue(mqrcInitializationFailed);
	}
	/**
	 * Gets the reference for attribute mqrcTerminationFailed.
	 * @return the mqrcTerminationFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcTerminationFailedReference() {
		return mqrcTerminationFailed.getReference();
	}

	/**
	 * Getter for mqrcTerminationFailed attribute.
	 * @return mqrcTerminationFailed attribute
	 */
	public int getMqrcTerminationFailed() {
		return mqrcTerminationFailed.getValue();
	}

	/**
	 * Setter for mqrcTerminationFailed attribute.
	 * @param mqrcTerminationFailed the new value of mqrcTerminationFailed
	 */
	public void setMqrcTerminationFailed(int mqrcTerminationFailed) {
		this.mqrcTerminationFailed.setValue(mqrcTerminationFailed);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownQName.
	 * @return the mqrcUnknownQName attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownQNameReference() {
		return mqrcUnknownQName.getReference();
	}

	/**
	 * Getter for mqrcUnknownQName attribute.
	 * @return mqrcUnknownQName attribute
	 */
	public int getMqrcUnknownQName() {
		return mqrcUnknownQName.getValue();
	}

	/**
	 * Setter for mqrcUnknownQName attribute.
	 * @param mqrcUnknownQName the new value of mqrcUnknownQName
	 */
	public void setMqrcUnknownQName(int mqrcUnknownQName) {
		this.mqrcUnknownQName.setValue(mqrcUnknownQName);
	}
	/**
	 * Gets the reference for attribute mqrcServiceError.
	 * @return the mqrcServiceError attribute reference
	 */
	public ElementaryRangeReference getMqrcServiceErrorReference() {
		return mqrcServiceError.getReference();
	}

	/**
	 * Getter for mqrcServiceError attribute.
	 * @return mqrcServiceError attribute
	 */
	public int getMqrcServiceError() {
		return mqrcServiceError.getValue();
	}

	/**
	 * Setter for mqrcServiceError attribute.
	 * @param mqrcServiceError the new value of mqrcServiceError
	 */
	public void setMqrcServiceError(int mqrcServiceError) {
		this.mqrcServiceError.setValue(mqrcServiceError);
	}
	/**
	 * Gets the reference for attribute mqrcQAlreadyExists.
	 * @return the mqrcQAlreadyExists attribute reference
	 */
	public ElementaryRangeReference getMqrcQAlreadyExistsReference() {
		return mqrcQAlreadyExists.getReference();
	}

	/**
	 * Getter for mqrcQAlreadyExists attribute.
	 * @return mqrcQAlreadyExists attribute
	 */
	public int getMqrcQAlreadyExists() {
		return mqrcQAlreadyExists.getValue();
	}

	/**
	 * Setter for mqrcQAlreadyExists attribute.
	 * @param mqrcQAlreadyExists the new value of mqrcQAlreadyExists
	 */
	public void setMqrcQAlreadyExists(int mqrcQAlreadyExists) {
		this.mqrcQAlreadyExists.setValue(mqrcQAlreadyExists);
	}
	/**
	 * Gets the reference for attribute mqrcUserIdNotAvailable.
	 * @return the mqrcUserIdNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcUserIdNotAvailableReference() {
		return mqrcUserIdNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcUserIdNotAvailable attribute.
	 * @return mqrcUserIdNotAvailable attribute
	 */
	public int getMqrcUserIdNotAvailable() {
		return mqrcUserIdNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcUserIdNotAvailable attribute.
	 * @param mqrcUserIdNotAvailable the new value of mqrcUserIdNotAvailable
	 */
	public void setMqrcUserIdNotAvailable(int mqrcUserIdNotAvailable) {
		this.mqrcUserIdNotAvailable.setValue(mqrcUserIdNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownEntity.
	 * @return the mqrcUnknownEntity attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownEntityReference() {
		return mqrcUnknownEntity.getReference();
	}

	/**
	 * Getter for mqrcUnknownEntity attribute.
	 * @return mqrcUnknownEntity attribute
	 */
	public int getMqrcUnknownEntity() {
		return mqrcUnknownEntity.getValue();
	}

	/**
	 * Setter for mqrcUnknownEntity attribute.
	 * @param mqrcUnknownEntity the new value of mqrcUnknownEntity
	 */
	public void setMqrcUnknownEntity(int mqrcUnknownEntity) {
		this.mqrcUnknownEntity.setValue(mqrcUnknownEntity);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownAuthEntity.
	 * @return the mqrcUnknownAuthEntity attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownAuthEntityReference() {
		return mqrcUnknownAuthEntity.getReference();
	}

	/**
	 * Getter for mqrcUnknownAuthEntity attribute.
	 * @return mqrcUnknownAuthEntity attribute
	 */
	public int getMqrcUnknownAuthEntity() {
		return mqrcUnknownAuthEntity.getValue();
	}

	/**
	 * Setter for mqrcUnknownAuthEntity attribute.
	 * @param mqrcUnknownAuthEntity the new value of mqrcUnknownAuthEntity
	 */
	public void setMqrcUnknownAuthEntity(int mqrcUnknownAuthEntity) {
		this.mqrcUnknownAuthEntity.setValue(mqrcUnknownAuthEntity);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownRefObject.
	 * @return the mqrcUnknownRefObject attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownRefObjectReference() {
		return mqrcUnknownRefObject.getReference();
	}

	/**
	 * Getter for mqrcUnknownRefObject attribute.
	 * @return mqrcUnknownRefObject attribute
	 */
	public int getMqrcUnknownRefObject() {
		return mqrcUnknownRefObject.getValue();
	}

	/**
	 * Setter for mqrcUnknownRefObject attribute.
	 * @param mqrcUnknownRefObject the new value of mqrcUnknownRefObject
	 */
	public void setMqrcUnknownRefObject(int mqrcUnknownRefObject) {
		this.mqrcUnknownRefObject.setValue(mqrcUnknownRefObject);
	}
	/**
	 * Gets the reference for attribute mqrcChannelActivated.
	 * @return the mqrcChannelActivated attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelActivatedReference() {
		return mqrcChannelActivated.getReference();
	}

	/**
	 * Getter for mqrcChannelActivated attribute.
	 * @return mqrcChannelActivated attribute
	 */
	public int getMqrcChannelActivated() {
		return mqrcChannelActivated.getValue();
	}

	/**
	 * Setter for mqrcChannelActivated attribute.
	 * @param mqrcChannelActivated the new value of mqrcChannelActivated
	 */
	public void setMqrcChannelActivated(int mqrcChannelActivated) {
		this.mqrcChannelActivated.setValue(mqrcChannelActivated);
	}
	/**
	 * Gets the reference for attribute mqrcChannelNotActivated.
	 * @return the mqrcChannelNotActivated attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelNotActivatedReference() {
		return mqrcChannelNotActivated.getReference();
	}

	/**
	 * Getter for mqrcChannelNotActivated attribute.
	 * @return mqrcChannelNotActivated attribute
	 */
	public int getMqrcChannelNotActivated() {
		return mqrcChannelNotActivated.getValue();
	}

	/**
	 * Setter for mqrcChannelNotActivated attribute.
	 * @param mqrcChannelNotActivated the new value of mqrcChannelNotActivated
	 */
	public void setMqrcChannelNotActivated(int mqrcChannelNotActivated) {
		this.mqrcChannelNotActivated.setValue(mqrcChannelNotActivated);
	}
	/**
	 * Gets the reference for attribute mqrcUowCanceled.
	 * @return the mqrcUowCanceled attribute reference
	 */
	public ElementaryRangeReference getMqrcUowCanceledReference() {
		return mqrcUowCanceled.getReference();
	}

	/**
	 * Getter for mqrcUowCanceled attribute.
	 * @return mqrcUowCanceled attribute
	 */
	public int getMqrcUowCanceled() {
		return mqrcUowCanceled.getValue();
	}

	/**
	 * Setter for mqrcUowCanceled attribute.
	 * @param mqrcUowCanceled the new value of mqrcUowCanceled
	 */
	public void setMqrcUowCanceled(int mqrcUowCanceled) {
		this.mqrcUowCanceled.setValue(mqrcUowCanceled);
	}
	/**
	 * Gets the reference for attribute mqrcFunctionNotSupported.
	 * @return the mqrcFunctionNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcFunctionNotSupportedReference() {
		return mqrcFunctionNotSupported.getReference();
	}

	/**
	 * Getter for mqrcFunctionNotSupported attribute.
	 * @return mqrcFunctionNotSupported attribute
	 */
	public int getMqrcFunctionNotSupported() {
		return mqrcFunctionNotSupported.getValue();
	}

	/**
	 * Setter for mqrcFunctionNotSupported attribute.
	 * @param mqrcFunctionNotSupported the new value of mqrcFunctionNotSupported
	 */
	public void setMqrcFunctionNotSupported(int mqrcFunctionNotSupported) {
		this.mqrcFunctionNotSupported.setValue(mqrcFunctionNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorTypeError.
	 * @return the mqrcSelectorTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorTypeErrorReference() {
		return mqrcSelectorTypeError.getReference();
	}

	/**
	 * Getter for mqrcSelectorTypeError attribute.
	 * @return mqrcSelectorTypeError attribute
	 */
	public int getMqrcSelectorTypeError() {
		return mqrcSelectorTypeError.getValue();
	}

	/**
	 * Setter for mqrcSelectorTypeError attribute.
	 * @param mqrcSelectorTypeError the new value of mqrcSelectorTypeError
	 */
	public void setMqrcSelectorTypeError(int mqrcSelectorTypeError) {
		this.mqrcSelectorTypeError.setValue(mqrcSelectorTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcCommandTypeError.
	 * @return the mqrcCommandTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcCommandTypeErrorReference() {
		return mqrcCommandTypeError.getReference();
	}

	/**
	 * Getter for mqrcCommandTypeError attribute.
	 * @return mqrcCommandTypeError attribute
	 */
	public int getMqrcCommandTypeError() {
		return mqrcCommandTypeError.getValue();
	}

	/**
	 * Setter for mqrcCommandTypeError attribute.
	 * @param mqrcCommandTypeError the new value of mqrcCommandTypeError
	 */
	public void setMqrcCommandTypeError(int mqrcCommandTypeError) {
		this.mqrcCommandTypeError.setValue(mqrcCommandTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcMultipleInstanceError.
	 * @return the mqrcMultipleInstanceError attribute reference
	 */
	public ElementaryRangeReference getMqrcMultipleInstanceErrorReference() {
		return mqrcMultipleInstanceError.getReference();
	}

	/**
	 * Getter for mqrcMultipleInstanceError attribute.
	 * @return mqrcMultipleInstanceError attribute
	 */
	public int getMqrcMultipleInstanceError() {
		return mqrcMultipleInstanceError.getValue();
	}

	/**
	 * Setter for mqrcMultipleInstanceError attribute.
	 * @param mqrcMultipleInstanceError the new value of mqrcMultipleInstanceError
	 */
	public void setMqrcMultipleInstanceError(int mqrcMultipleInstanceError) {
		this.mqrcMultipleInstanceError.setValue(mqrcMultipleInstanceError);
	}
	/**
	 * Gets the reference for attribute mqrcSystemItemNotAlterable.
	 * @return the mqrcSystemItemNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcSystemItemNotAlterableReference() {
		return mqrcSystemItemNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcSystemItemNotAlterable attribute.
	 * @return mqrcSystemItemNotAlterable attribute
	 */
	public int getMqrcSystemItemNotAlterable() {
		return mqrcSystemItemNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcSystemItemNotAlterable attribute.
	 * @param mqrcSystemItemNotAlterable the new value of mqrcSystemItemNotAlterable
	 */
	public void setMqrcSystemItemNotAlterable(int mqrcSystemItemNotAlterable) {
		this.mqrcSystemItemNotAlterable.setValue(mqrcSystemItemNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcBagConversionError.
	 * @return the mqrcBagConversionError attribute reference
	 */
	public ElementaryRangeReference getMqrcBagConversionErrorReference() {
		return mqrcBagConversionError.getReference();
	}

	/**
	 * Getter for mqrcBagConversionError attribute.
	 * @return mqrcBagConversionError attribute
	 */
	public int getMqrcBagConversionError() {
		return mqrcBagConversionError.getValue();
	}

	/**
	 * Setter for mqrcBagConversionError attribute.
	 * @param mqrcBagConversionError the new value of mqrcBagConversionError
	 */
	public void setMqrcBagConversionError(int mqrcBagConversionError) {
		this.mqrcBagConversionError.setValue(mqrcBagConversionError);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorOutOfRange.
	 * @return the mqrcSelectorOutOfRange attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorOutOfRangeReference() {
		return mqrcSelectorOutOfRange.getReference();
	}

	/**
	 * Getter for mqrcSelectorOutOfRange attribute.
	 * @return mqrcSelectorOutOfRange attribute
	 */
	public int getMqrcSelectorOutOfRange() {
		return mqrcSelectorOutOfRange.getValue();
	}

	/**
	 * Setter for mqrcSelectorOutOfRange attribute.
	 * @param mqrcSelectorOutOfRange the new value of mqrcSelectorOutOfRange
	 */
	public void setMqrcSelectorOutOfRange(int mqrcSelectorOutOfRange) {
		this.mqrcSelectorOutOfRange.setValue(mqrcSelectorOutOfRange);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorNotUnique.
	 * @return the mqrcSelectorNotUnique attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorNotUniqueReference() {
		return mqrcSelectorNotUnique.getReference();
	}

	/**
	 * Getter for mqrcSelectorNotUnique attribute.
	 * @return mqrcSelectorNotUnique attribute
	 */
	public int getMqrcSelectorNotUnique() {
		return mqrcSelectorNotUnique.getValue();
	}

	/**
	 * Setter for mqrcSelectorNotUnique attribute.
	 * @param mqrcSelectorNotUnique the new value of mqrcSelectorNotUnique
	 */
	public void setMqrcSelectorNotUnique(int mqrcSelectorNotUnique) {
		this.mqrcSelectorNotUnique.setValue(mqrcSelectorNotUnique);
	}
	/**
	 * Gets the reference for attribute mqrcIndexNotPresent.
	 * @return the mqrcIndexNotPresent attribute reference
	 */
	public ElementaryRangeReference getMqrcIndexNotPresentReference() {
		return mqrcIndexNotPresent.getReference();
	}

	/**
	 * Getter for mqrcIndexNotPresent attribute.
	 * @return mqrcIndexNotPresent attribute
	 */
	public int getMqrcIndexNotPresent() {
		return mqrcIndexNotPresent.getValue();
	}

	/**
	 * Setter for mqrcIndexNotPresent attribute.
	 * @param mqrcIndexNotPresent the new value of mqrcIndexNotPresent
	 */
	public void setMqrcIndexNotPresent(int mqrcIndexNotPresent) {
		this.mqrcIndexNotPresent.setValue(mqrcIndexNotPresent);
	}
	/**
	 * Gets the reference for attribute mqrcStringError.
	 * @return the mqrcStringError attribute reference
	 */
	public ElementaryRangeReference getMqrcStringErrorReference() {
		return mqrcStringError.getReference();
	}

	/**
	 * Getter for mqrcStringError attribute.
	 * @return mqrcStringError attribute
	 */
	public int getMqrcStringError() {
		return mqrcStringError.getValue();
	}

	/**
	 * Setter for mqrcStringError attribute.
	 * @param mqrcStringError the new value of mqrcStringError
	 */
	public void setMqrcStringError(int mqrcStringError) {
		this.mqrcStringError.setValue(mqrcStringError);
	}
	/**
	 * Gets the reference for attribute mqrcEncodingNotSupported.
	 * @return the mqrcEncodingNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcEncodingNotSupportedReference() {
		return mqrcEncodingNotSupported.getReference();
	}

	/**
	 * Getter for mqrcEncodingNotSupported attribute.
	 * @return mqrcEncodingNotSupported attribute
	 */
	public int getMqrcEncodingNotSupported() {
		return mqrcEncodingNotSupported.getValue();
	}

	/**
	 * Setter for mqrcEncodingNotSupported attribute.
	 * @param mqrcEncodingNotSupported the new value of mqrcEncodingNotSupported
	 */
	public void setMqrcEncodingNotSupported(int mqrcEncodingNotSupported) {
		this.mqrcEncodingNotSupported.setValue(mqrcEncodingNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorNotPresent.
	 * @return the mqrcSelectorNotPresent attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorNotPresentReference() {
		return mqrcSelectorNotPresent.getReference();
	}

	/**
	 * Getter for mqrcSelectorNotPresent attribute.
	 * @return mqrcSelectorNotPresent attribute
	 */
	public int getMqrcSelectorNotPresent() {
		return mqrcSelectorNotPresent.getValue();
	}

	/**
	 * Setter for mqrcSelectorNotPresent attribute.
	 * @param mqrcSelectorNotPresent the new value of mqrcSelectorNotPresent
	 */
	public void setMqrcSelectorNotPresent(int mqrcSelectorNotPresent) {
		this.mqrcSelectorNotPresent.setValue(mqrcSelectorNotPresent);
	}
	/**
	 * Gets the reference for attribute mqrcOutSelectorError.
	 * @return the mqrcOutSelectorError attribute reference
	 */
	public ElementaryRangeReference getMqrcOutSelectorErrorReference() {
		return mqrcOutSelectorError.getReference();
	}

	/**
	 * Getter for mqrcOutSelectorError attribute.
	 * @return mqrcOutSelectorError attribute
	 */
	public int getMqrcOutSelectorError() {
		return mqrcOutSelectorError.getValue();
	}

	/**
	 * Setter for mqrcOutSelectorError attribute.
	 * @param mqrcOutSelectorError the new value of mqrcOutSelectorError
	 */
	public void setMqrcOutSelectorError(int mqrcOutSelectorError) {
		this.mqrcOutSelectorError.setValue(mqrcOutSelectorError);
	}
	/**
	 * Gets the reference for attribute mqrcStringTruncated.
	 * @return the mqrcStringTruncated attribute reference
	 */
	public ElementaryRangeReference getMqrcStringTruncatedReference() {
		return mqrcStringTruncated.getReference();
	}

	/**
	 * Getter for mqrcStringTruncated attribute.
	 * @return mqrcStringTruncated attribute
	 */
	public int getMqrcStringTruncated() {
		return mqrcStringTruncated.getValue();
	}

	/**
	 * Setter for mqrcStringTruncated attribute.
	 * @param mqrcStringTruncated the new value of mqrcStringTruncated
	 */
	public void setMqrcStringTruncated(int mqrcStringTruncated) {
		this.mqrcStringTruncated.setValue(mqrcStringTruncated);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorWrongType.
	 * @return the mqrcSelectorWrongType attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorWrongTypeReference() {
		return mqrcSelectorWrongType.getReference();
	}

	/**
	 * Getter for mqrcSelectorWrongType attribute.
	 * @return mqrcSelectorWrongType attribute
	 */
	public int getMqrcSelectorWrongType() {
		return mqrcSelectorWrongType.getValue();
	}

	/**
	 * Setter for mqrcSelectorWrongType attribute.
	 * @param mqrcSelectorWrongType the new value of mqrcSelectorWrongType
	 */
	public void setMqrcSelectorWrongType(int mqrcSelectorWrongType) {
		this.mqrcSelectorWrongType.setValue(mqrcSelectorWrongType);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentItemType.
	 * @return the mqrcInconsistentItemType attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentItemTypeReference() {
		return mqrcInconsistentItemType.getReference();
	}

	/**
	 * Getter for mqrcInconsistentItemType attribute.
	 * @return mqrcInconsistentItemType attribute
	 */
	public int getMqrcInconsistentItemType() {
		return mqrcInconsistentItemType.getValue();
	}

	/**
	 * Setter for mqrcInconsistentItemType attribute.
	 * @param mqrcInconsistentItemType the new value of mqrcInconsistentItemType
	 */
	public void setMqrcInconsistentItemType(int mqrcInconsistentItemType) {
		this.mqrcInconsistentItemType.setValue(mqrcInconsistentItemType);
	}
	/**
	 * Gets the reference for attribute mqrcIndexError.
	 * @return the mqrcIndexError attribute reference
	 */
	public ElementaryRangeReference getMqrcIndexErrorReference() {
		return mqrcIndexError.getReference();
	}

	/**
	 * Getter for mqrcIndexError attribute.
	 * @return mqrcIndexError attribute
	 */
	public int getMqrcIndexError() {
		return mqrcIndexError.getValue();
	}

	/**
	 * Setter for mqrcIndexError attribute.
	 * @param mqrcIndexError the new value of mqrcIndexError
	 */
	public void setMqrcIndexError(int mqrcIndexError) {
		this.mqrcIndexError.setValue(mqrcIndexError);
	}
	/**
	 * Gets the reference for attribute mqrcSystemBagNotAlterable.
	 * @return the mqrcSystemBagNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcSystemBagNotAlterableReference() {
		return mqrcSystemBagNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcSystemBagNotAlterable attribute.
	 * @return mqrcSystemBagNotAlterable attribute
	 */
	public int getMqrcSystemBagNotAlterable() {
		return mqrcSystemBagNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcSystemBagNotAlterable attribute.
	 * @param mqrcSystemBagNotAlterable the new value of mqrcSystemBagNotAlterable
	 */
	public void setMqrcSystemBagNotAlterable(int mqrcSystemBagNotAlterable) {
		this.mqrcSystemBagNotAlterable.setValue(mqrcSystemBagNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcItemCountError.
	 * @return the mqrcItemCountError attribute reference
	 */
	public ElementaryRangeReference getMqrcItemCountErrorReference() {
		return mqrcItemCountError.getReference();
	}

	/**
	 * Getter for mqrcItemCountError attribute.
	 * @return mqrcItemCountError attribute
	 */
	public int getMqrcItemCountError() {
		return mqrcItemCountError.getValue();
	}

	/**
	 * Setter for mqrcItemCountError attribute.
	 * @param mqrcItemCountError the new value of mqrcItemCountError
	 */
	public void setMqrcItemCountError(int mqrcItemCountError) {
		this.mqrcItemCountError.setValue(mqrcItemCountError);
	}
	/**
	 * Gets the reference for attribute mqrcFormatNotSupported.
	 * @return the mqrcFormatNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcFormatNotSupportedReference() {
		return mqrcFormatNotSupported.getReference();
	}

	/**
	 * Getter for mqrcFormatNotSupported attribute.
	 * @return mqrcFormatNotSupported attribute
	 */
	public int getMqrcFormatNotSupported() {
		return mqrcFormatNotSupported.getValue();
	}

	/**
	 * Setter for mqrcFormatNotSupported attribute.
	 * @param mqrcFormatNotSupported the new value of mqrcFormatNotSupported
	 */
	public void setMqrcFormatNotSupported(int mqrcFormatNotSupported) {
		this.mqrcFormatNotSupported.setValue(mqrcFormatNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorNotSupported.
	 * @return the mqrcSelectorNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorNotSupportedReference() {
		return mqrcSelectorNotSupported.getReference();
	}

	/**
	 * Getter for mqrcSelectorNotSupported attribute.
	 * @return mqrcSelectorNotSupported attribute
	 */
	public int getMqrcSelectorNotSupported() {
		return mqrcSelectorNotSupported.getValue();
	}

	/**
	 * Setter for mqrcSelectorNotSupported attribute.
	 * @param mqrcSelectorNotSupported the new value of mqrcSelectorNotSupported
	 */
	public void setMqrcSelectorNotSupported(int mqrcSelectorNotSupported) {
		this.mqrcSelectorNotSupported.setValue(mqrcSelectorNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcItemValueError.
	 * @return the mqrcItemValueError attribute reference
	 */
	public ElementaryRangeReference getMqrcItemValueErrorReference() {
		return mqrcItemValueError.getReference();
	}

	/**
	 * Getter for mqrcItemValueError attribute.
	 * @return mqrcItemValueError attribute
	 */
	public int getMqrcItemValueError() {
		return mqrcItemValueError.getValue();
	}

	/**
	 * Setter for mqrcItemValueError attribute.
	 * @param mqrcItemValueError the new value of mqrcItemValueError
	 */
	public void setMqrcItemValueError(int mqrcItemValueError) {
		this.mqrcItemValueError.setValue(mqrcItemValueError);
	}
	/**
	 * Gets the reference for attribute mqrcHbagError.
	 * @return the mqrcHbagError attribute reference
	 */
	public ElementaryRangeReference getMqrcHbagErrorReference() {
		return mqrcHbagError.getReference();
	}

	/**
	 * Getter for mqrcHbagError attribute.
	 * @return mqrcHbagError attribute
	 */
	public int getMqrcHbagError() {
		return mqrcHbagError.getValue();
	}

	/**
	 * Setter for mqrcHbagError attribute.
	 * @param mqrcHbagError the new value of mqrcHbagError
	 */
	public void setMqrcHbagError(int mqrcHbagError) {
		this.mqrcHbagError.setValue(mqrcHbagError);
	}
	/**
	 * Gets the reference for attribute mqrcParameterMissing.
	 * @return the mqrcParameterMissing attribute reference
	 */
	public ElementaryRangeReference getMqrcParameterMissingReference() {
		return mqrcParameterMissing.getReference();
	}

	/**
	 * Getter for mqrcParameterMissing attribute.
	 * @return mqrcParameterMissing attribute
	 */
	public int getMqrcParameterMissing() {
		return mqrcParameterMissing.getValue();
	}

	/**
	 * Setter for mqrcParameterMissing attribute.
	 * @param mqrcParameterMissing the new value of mqrcParameterMissing
	 */
	public void setMqrcParameterMissing(int mqrcParameterMissing) {
		this.mqrcParameterMissing.setValue(mqrcParameterMissing);
	}
	/**
	 * Gets the reference for attribute mqrcCmdServerNotAvailable.
	 * @return the mqrcCmdServerNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcCmdServerNotAvailableReference() {
		return mqrcCmdServerNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcCmdServerNotAvailable attribute.
	 * @return mqrcCmdServerNotAvailable attribute
	 */
	public int getMqrcCmdServerNotAvailable() {
		return mqrcCmdServerNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcCmdServerNotAvailable attribute.
	 * @param mqrcCmdServerNotAvailable the new value of mqrcCmdServerNotAvailable
	 */
	public void setMqrcCmdServerNotAvailable(int mqrcCmdServerNotAvailable) {
		this.mqrcCmdServerNotAvailable.setValue(mqrcCmdServerNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcStringLengthError.
	 * @return the mqrcStringLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcStringLengthErrorReference() {
		return mqrcStringLengthError.getReference();
	}

	/**
	 * Getter for mqrcStringLengthError attribute.
	 * @return mqrcStringLengthError attribute
	 */
	public int getMqrcStringLengthError() {
		return mqrcStringLengthError.getValue();
	}

	/**
	 * Setter for mqrcStringLengthError attribute.
	 * @param mqrcStringLengthError the new value of mqrcStringLengthError
	 */
	public void setMqrcStringLengthError(int mqrcStringLengthError) {
		this.mqrcStringLengthError.setValue(mqrcStringLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcInquiryCommandError.
	 * @return the mqrcInquiryCommandError attribute reference
	 */
	public ElementaryRangeReference getMqrcInquiryCommandErrorReference() {
		return mqrcInquiryCommandError.getReference();
	}

	/**
	 * Getter for mqrcInquiryCommandError attribute.
	 * @return mqrcInquiryCommandError attribute
	 */
	public int getMqrcInquiryCommandError() {
		return mqrcInquiryCommandError.getValue();
	}

	/**
	 * Setter for mqrcInquiryCommandError attribute.
	 * @param mqrcInquiryCommandError the new value of mqrcInquiryCommandError
	 */
	public void setMqrcInquiryCommandError(int mqrcInquiryCommandError) {
		this.mqrcInquiryCommandError.setValue(mqrcInquiryCommandError);
	}
	/**
	 * Gets the reference for attribute mqrcNestedBagNotSupported.
	 * @return the mqrcNestedBagNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcNestedBagNotSupportedReference() {
		return mqrcNestedBagNotSupported.getReference();
	}

	/**
	 * Getter for mqrcNestedBagNotSupported attribute.
	 * @return mqrcNestedBagNotSupported attribute
	 */
	public int getMqrcNestedBagNotSupported() {
		return mqrcNestedBagNotSupported.getValue();
	}

	/**
	 * Setter for mqrcNestedBagNotSupported attribute.
	 * @param mqrcNestedBagNotSupported the new value of mqrcNestedBagNotSupported
	 */
	public void setMqrcNestedBagNotSupported(int mqrcNestedBagNotSupported) {
		this.mqrcNestedBagNotSupported.setValue(mqrcNestedBagNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcBagWrongType.
	 * @return the mqrcBagWrongType attribute reference
	 */
	public ElementaryRangeReference getMqrcBagWrongTypeReference() {
		return mqrcBagWrongType.getReference();
	}

	/**
	 * Getter for mqrcBagWrongType attribute.
	 * @return mqrcBagWrongType attribute
	 */
	public int getMqrcBagWrongType() {
		return mqrcBagWrongType.getValue();
	}

	/**
	 * Setter for mqrcBagWrongType attribute.
	 * @param mqrcBagWrongType the new value of mqrcBagWrongType
	 */
	public void setMqrcBagWrongType(int mqrcBagWrongType) {
		this.mqrcBagWrongType.setValue(mqrcBagWrongType);
	}
	/**
	 * Gets the reference for attribute mqrcItemTypeError.
	 * @return the mqrcItemTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcItemTypeErrorReference() {
		return mqrcItemTypeError.getReference();
	}

	/**
	 * Getter for mqrcItemTypeError attribute.
	 * @return mqrcItemTypeError attribute
	 */
	public int getMqrcItemTypeError() {
		return mqrcItemTypeError.getValue();
	}

	/**
	 * Setter for mqrcItemTypeError attribute.
	 * @param mqrcItemTypeError the new value of mqrcItemTypeError
	 */
	public void setMqrcItemTypeError(int mqrcItemTypeError) {
		this.mqrcItemTypeError.setValue(mqrcItemTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcSystemBagNotDeletable.
	 * @return the mqrcSystemBagNotDeletable attribute reference
	 */
	public ElementaryRangeReference getMqrcSystemBagNotDeletableReference() {
		return mqrcSystemBagNotDeletable.getReference();
	}

	/**
	 * Getter for mqrcSystemBagNotDeletable attribute.
	 * @return mqrcSystemBagNotDeletable attribute
	 */
	public int getMqrcSystemBagNotDeletable() {
		return mqrcSystemBagNotDeletable.getValue();
	}

	/**
	 * Setter for mqrcSystemBagNotDeletable attribute.
	 * @param mqrcSystemBagNotDeletable the new value of mqrcSystemBagNotDeletable
	 */
	public void setMqrcSystemBagNotDeletable(int mqrcSystemBagNotDeletable) {
		this.mqrcSystemBagNotDeletable.setValue(mqrcSystemBagNotDeletable);
	}
	/**
	 * Gets the reference for attribute mqrcSystemItemNotDeletable.
	 * @return the mqrcSystemItemNotDeletable attribute reference
	 */
	public ElementaryRangeReference getMqrcSystemItemNotDeletableReference() {
		return mqrcSystemItemNotDeletable.getReference();
	}

	/**
	 * Getter for mqrcSystemItemNotDeletable attribute.
	 * @return mqrcSystemItemNotDeletable attribute
	 */
	public int getMqrcSystemItemNotDeletable() {
		return mqrcSystemItemNotDeletable.getValue();
	}

	/**
	 * Setter for mqrcSystemItemNotDeletable attribute.
	 * @param mqrcSystemItemNotDeletable the new value of mqrcSystemItemNotDeletable
	 */
	public void setMqrcSystemItemNotDeletable(int mqrcSystemItemNotDeletable) {
		this.mqrcSystemItemNotDeletable.setValue(mqrcSystemItemNotDeletable);
	}
	/**
	 * Gets the reference for attribute mqrcCodedCharSetIdError.
	 * @return the mqrcCodedCharSetIdError attribute reference
	 */
	public ElementaryRangeReference getMqrcCodedCharSetIdErrorReference() {
		return mqrcCodedCharSetIdError.getReference();
	}

	/**
	 * Getter for mqrcCodedCharSetIdError attribute.
	 * @return mqrcCodedCharSetIdError attribute
	 */
	public int getMqrcCodedCharSetIdError() {
		return mqrcCodedCharSetIdError.getValue();
	}

	/**
	 * Setter for mqrcCodedCharSetIdError attribute.
	 * @param mqrcCodedCharSetIdError the new value of mqrcCodedCharSetIdError
	 */
	public void setMqrcCodedCharSetIdError(int mqrcCodedCharSetIdError) {
		this.mqrcCodedCharSetIdError.setValue(mqrcCodedCharSetIdError);
	}
	/**
	 * Gets the reference for attribute mqrcMsgTokenError.
	 * @return the mqrcMsgTokenError attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgTokenErrorReference() {
		return mqrcMsgTokenError.getReference();
	}

	/**
	 * Getter for mqrcMsgTokenError attribute.
	 * @return mqrcMsgTokenError attribute
	 */
	public int getMqrcMsgTokenError() {
		return mqrcMsgTokenError.getValue();
	}

	/**
	 * Setter for mqrcMsgTokenError attribute.
	 * @param mqrcMsgTokenError the new value of mqrcMsgTokenError
	 */
	public void setMqrcMsgTokenError(int mqrcMsgTokenError) {
		this.mqrcMsgTokenError.setValue(mqrcMsgTokenError);
	}
	/**
	 * Gets the reference for attribute mqrcMissingWih.
	 * @return the mqrcMissingWih attribute reference
	 */
	public ElementaryRangeReference getMqrcMissingWihReference() {
		return mqrcMissingWih.getReference();
	}

	/**
	 * Getter for mqrcMissingWih attribute.
	 * @return mqrcMissingWih attribute
	 */
	public int getMqrcMissingWih() {
		return mqrcMissingWih.getValue();
	}

	/**
	 * Setter for mqrcMissingWih attribute.
	 * @param mqrcMissingWih the new value of mqrcMissingWih
	 */
	public void setMqrcMissingWih(int mqrcMissingWih) {
		this.mqrcMissingWih.setValue(mqrcMissingWih);
	}
	/**
	 * Gets the reference for attribute mqrcWihError.
	 * @return the mqrcWihError attribute reference
	 */
	public ElementaryRangeReference getMqrcWihErrorReference() {
		return mqrcWihError.getReference();
	}

	/**
	 * Getter for mqrcWihError attribute.
	 * @return mqrcWihError attribute
	 */
	public int getMqrcWihError() {
		return mqrcWihError.getValue();
	}

	/**
	 * Setter for mqrcWihError attribute.
	 * @param mqrcWihError the new value of mqrcWihError
	 */
	public void setMqrcWihError(int mqrcWihError) {
		this.mqrcWihError.setValue(mqrcWihError);
	}
	/**
	 * Gets the reference for attribute mqrcRfhError.
	 * @return the mqrcRfhError attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhErrorReference() {
		return mqrcRfhError.getReference();
	}

	/**
	 * Getter for mqrcRfhError attribute.
	 * @return mqrcRfhError attribute
	 */
	public int getMqrcRfhError() {
		return mqrcRfhError.getValue();
	}

	/**
	 * Setter for mqrcRfhError attribute.
	 * @param mqrcRfhError the new value of mqrcRfhError
	 */
	public void setMqrcRfhError(int mqrcRfhError) {
		this.mqrcRfhError.setValue(mqrcRfhError);
	}
	/**
	 * Gets the reference for attribute mqrcRfhStringError.
	 * @return the mqrcRfhStringError attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhStringErrorReference() {
		return mqrcRfhStringError.getReference();
	}

	/**
	 * Getter for mqrcRfhStringError attribute.
	 * @return mqrcRfhStringError attribute
	 */
	public int getMqrcRfhStringError() {
		return mqrcRfhStringError.getValue();
	}

	/**
	 * Setter for mqrcRfhStringError attribute.
	 * @param mqrcRfhStringError the new value of mqrcRfhStringError
	 */
	public void setMqrcRfhStringError(int mqrcRfhStringError) {
		this.mqrcRfhStringError.setValue(mqrcRfhStringError);
	}
	/**
	 * Gets the reference for attribute mqrcRfhCommandError.
	 * @return the mqrcRfhCommandError attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhCommandErrorReference() {
		return mqrcRfhCommandError.getReference();
	}

	/**
	 * Getter for mqrcRfhCommandError attribute.
	 * @return mqrcRfhCommandError attribute
	 */
	public int getMqrcRfhCommandError() {
		return mqrcRfhCommandError.getValue();
	}

	/**
	 * Setter for mqrcRfhCommandError attribute.
	 * @param mqrcRfhCommandError the new value of mqrcRfhCommandError
	 */
	public void setMqrcRfhCommandError(int mqrcRfhCommandError) {
		this.mqrcRfhCommandError.setValue(mqrcRfhCommandError);
	}
	/**
	 * Gets the reference for attribute mqrcRfhParmError.
	 * @return the mqrcRfhParmError attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhParmErrorReference() {
		return mqrcRfhParmError.getReference();
	}

	/**
	 * Getter for mqrcRfhParmError attribute.
	 * @return mqrcRfhParmError attribute
	 */
	public int getMqrcRfhParmError() {
		return mqrcRfhParmError.getValue();
	}

	/**
	 * Setter for mqrcRfhParmError attribute.
	 * @param mqrcRfhParmError the new value of mqrcRfhParmError
	 */
	public void setMqrcRfhParmError(int mqrcRfhParmError) {
		this.mqrcRfhParmError.setValue(mqrcRfhParmError);
	}
	/**
	 * Gets the reference for attribute mqrcRfhDuplicateParm.
	 * @return the mqrcRfhDuplicateParm attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhDuplicateParmReference() {
		return mqrcRfhDuplicateParm.getReference();
	}

	/**
	 * Getter for mqrcRfhDuplicateParm attribute.
	 * @return mqrcRfhDuplicateParm attribute
	 */
	public int getMqrcRfhDuplicateParm() {
		return mqrcRfhDuplicateParm.getValue();
	}

	/**
	 * Setter for mqrcRfhDuplicateParm attribute.
	 * @param mqrcRfhDuplicateParm the new value of mqrcRfhDuplicateParm
	 */
	public void setMqrcRfhDuplicateParm(int mqrcRfhDuplicateParm) {
		this.mqrcRfhDuplicateParm.setValue(mqrcRfhDuplicateParm);
	}
	/**
	 * Gets the reference for attribute mqrcRfhParmMissing.
	 * @return the mqrcRfhParmMissing attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhParmMissingReference() {
		return mqrcRfhParmMissing.getReference();
	}

	/**
	 * Getter for mqrcRfhParmMissing attribute.
	 * @return mqrcRfhParmMissing attribute
	 */
	public int getMqrcRfhParmMissing() {
		return mqrcRfhParmMissing.getValue();
	}

	/**
	 * Setter for mqrcRfhParmMissing attribute.
	 * @param mqrcRfhParmMissing the new value of mqrcRfhParmMissing
	 */
	public void setMqrcRfhParmMissing(int mqrcRfhParmMissing) {
		this.mqrcRfhParmMissing.setValue(mqrcRfhParmMissing);
	}
	/**
	 * Gets the reference for attribute mqrcCharConversionError.
	 * @return the mqrcCharConversionError attribute reference
	 */
	public ElementaryRangeReference getMqrcCharConversionErrorReference() {
		return mqrcCharConversionError.getReference();
	}

	/**
	 * Getter for mqrcCharConversionError attribute.
	 * @return mqrcCharConversionError attribute
	 */
	public int getMqrcCharConversionError() {
		return mqrcCharConversionError.getValue();
	}

	/**
	 * Setter for mqrcCharConversionError attribute.
	 * @param mqrcCharConversionError the new value of mqrcCharConversionError
	 */
	public void setMqrcCharConversionError(int mqrcCharConversionError) {
		this.mqrcCharConversionError.setValue(mqrcCharConversionError);
	}
	/**
	 * Gets the reference for attribute mqrcUcs2ConversionError.
	 * @return the mqrcUcs2ConversionError attribute reference
	 */
	public ElementaryRangeReference getMqrcUcs2ConversionErrorReference() {
		return mqrcUcs2ConversionError.getReference();
	}

	/**
	 * Getter for mqrcUcs2ConversionError attribute.
	 * @return mqrcUcs2ConversionError attribute
	 */
	public int getMqrcUcs2ConversionError() {
		return mqrcUcs2ConversionError.getValue();
	}

	/**
	 * Setter for mqrcUcs2ConversionError attribute.
	 * @param mqrcUcs2ConversionError the new value of mqrcUcs2ConversionError
	 */
	public void setMqrcUcs2ConversionError(int mqrcUcs2ConversionError) {
		this.mqrcUcs2ConversionError.setValue(mqrcUcs2ConversionError);
	}
	/**
	 * Gets the reference for attribute mqrcDb2NotAvailable.
	 * @return the mqrcDb2NotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcDb2NotAvailableReference() {
		return mqrcDb2NotAvailable.getReference();
	}

	/**
	 * Getter for mqrcDb2NotAvailable attribute.
	 * @return mqrcDb2NotAvailable attribute
	 */
	public int getMqrcDb2NotAvailable() {
		return mqrcDb2NotAvailable.getValue();
	}

	/**
	 * Setter for mqrcDb2NotAvailable attribute.
	 * @param mqrcDb2NotAvailable the new value of mqrcDb2NotAvailable
	 */
	public void setMqrcDb2NotAvailable(int mqrcDb2NotAvailable) {
		this.mqrcDb2NotAvailable.setValue(mqrcDb2NotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcObjectNotUnique.
	 * @return the mqrcObjectNotUnique attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectNotUniqueReference() {
		return mqrcObjectNotUnique.getReference();
	}

	/**
	 * Getter for mqrcObjectNotUnique attribute.
	 * @return mqrcObjectNotUnique attribute
	 */
	public int getMqrcObjectNotUnique() {
		return mqrcObjectNotUnique.getValue();
	}

	/**
	 * Setter for mqrcObjectNotUnique attribute.
	 * @param mqrcObjectNotUnique the new value of mqrcObjectNotUnique
	 */
	public void setMqrcObjectNotUnique(int mqrcObjectNotUnique) {
		this.mqrcObjectNotUnique.setValue(mqrcObjectNotUnique);
	}
	/**
	 * Gets the reference for attribute mqrcConnTagNotReleased.
	 * @return the mqrcConnTagNotReleased attribute reference
	 */
	public ElementaryRangeReference getMqrcConnTagNotReleasedReference() {
		return mqrcConnTagNotReleased.getReference();
	}

	/**
	 * Getter for mqrcConnTagNotReleased attribute.
	 * @return mqrcConnTagNotReleased attribute
	 */
	public int getMqrcConnTagNotReleased() {
		return mqrcConnTagNotReleased.getValue();
	}

	/**
	 * Setter for mqrcConnTagNotReleased attribute.
	 * @param mqrcConnTagNotReleased the new value of mqrcConnTagNotReleased
	 */
	public void setMqrcConnTagNotReleased(int mqrcConnTagNotReleased) {
		this.mqrcConnTagNotReleased.setValue(mqrcConnTagNotReleased);
	}
	/**
	 * Gets the reference for attribute mqrcCfNotAvailable.
	 * @return the mqrcCfNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcCfNotAvailableReference() {
		return mqrcCfNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcCfNotAvailable attribute.
	 * @return mqrcCfNotAvailable attribute
	 */
	public int getMqrcCfNotAvailable() {
		return mqrcCfNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcCfNotAvailable attribute.
	 * @param mqrcCfNotAvailable the new value of mqrcCfNotAvailable
	 */
	public void setMqrcCfNotAvailable(int mqrcCfNotAvailable) {
		this.mqrcCfNotAvailable.setValue(mqrcCfNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcCfStrucInUse.
	 * @return the mqrcCfStrucInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcCfStrucInUseReference() {
		return mqrcCfStrucInUse.getReference();
	}

	/**
	 * Getter for mqrcCfStrucInUse attribute.
	 * @return mqrcCfStrucInUse attribute
	 */
	public int getMqrcCfStrucInUse() {
		return mqrcCfStrucInUse.getValue();
	}

	/**
	 * Setter for mqrcCfStrucInUse attribute.
	 * @param mqrcCfStrucInUse the new value of mqrcCfStrucInUse
	 */
	public void setMqrcCfStrucInUse(int mqrcCfStrucInUse) {
		this.mqrcCfStrucInUse.setValue(mqrcCfStrucInUse);
	}
	/**
	 * Gets the reference for attribute mqrcCfStrucListHdrInUse.
	 * @return the mqrcCfStrucListHdrInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcCfStrucListHdrInUseReference() {
		return mqrcCfStrucListHdrInUse.getReference();
	}

	/**
	 * Getter for mqrcCfStrucListHdrInUse attribute.
	 * @return mqrcCfStrucListHdrInUse attribute
	 */
	public int getMqrcCfStrucListHdrInUse() {
		return mqrcCfStrucListHdrInUse.getValue();
	}

	/**
	 * Setter for mqrcCfStrucListHdrInUse attribute.
	 * @param mqrcCfStrucListHdrInUse the new value of mqrcCfStrucListHdrInUse
	 */
	public void setMqrcCfStrucListHdrInUse(int mqrcCfStrucListHdrInUse) {
		this.mqrcCfStrucListHdrInUse.setValue(mqrcCfStrucListHdrInUse);
	}
	/**
	 * Gets the reference for attribute mqrcCfStrucAuthFailed.
	 * @return the mqrcCfStrucAuthFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcCfStrucAuthFailedReference() {
		return mqrcCfStrucAuthFailed.getReference();
	}

	/**
	 * Getter for mqrcCfStrucAuthFailed attribute.
	 * @return mqrcCfStrucAuthFailed attribute
	 */
	public int getMqrcCfStrucAuthFailed() {
		return mqrcCfStrucAuthFailed.getValue();
	}

	/**
	 * Setter for mqrcCfStrucAuthFailed attribute.
	 * @param mqrcCfStrucAuthFailed the new value of mqrcCfStrucAuthFailed
	 */
	public void setMqrcCfStrucAuthFailed(int mqrcCfStrucAuthFailed) {
		this.mqrcCfStrucAuthFailed.setValue(mqrcCfStrucAuthFailed);
	}
	/**
	 * Gets the reference for attribute mqrcCfStrucError.
	 * @return the mqrcCfStrucError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfStrucErrorReference() {
		return mqrcCfStrucError.getReference();
	}

	/**
	 * Getter for mqrcCfStrucError attribute.
	 * @return mqrcCfStrucError attribute
	 */
	public int getMqrcCfStrucError() {
		return mqrcCfStrucError.getValue();
	}

	/**
	 * Setter for mqrcCfStrucError attribute.
	 * @param mqrcCfStrucError the new value of mqrcCfStrucError
	 */
	public void setMqrcCfStrucError(int mqrcCfStrucError) {
		this.mqrcCfStrucError.setValue(mqrcCfStrucError);
	}
	/**
	 * Gets the reference for attribute mqrcConnTagNotUsable.
	 * @return the mqrcConnTagNotUsable attribute reference
	 */
	public ElementaryRangeReference getMqrcConnTagNotUsableReference() {
		return mqrcConnTagNotUsable.getReference();
	}

	/**
	 * Getter for mqrcConnTagNotUsable attribute.
	 * @return mqrcConnTagNotUsable attribute
	 */
	public int getMqrcConnTagNotUsable() {
		return mqrcConnTagNotUsable.getValue();
	}

	/**
	 * Setter for mqrcConnTagNotUsable attribute.
	 * @param mqrcConnTagNotUsable the new value of mqrcConnTagNotUsable
	 */
	public void setMqrcConnTagNotUsable(int mqrcConnTagNotUsable) {
		this.mqrcConnTagNotUsable.setValue(mqrcConnTagNotUsable);
	}
	/**
	 * Gets the reference for attribute mqrcGlobalUowConflict.
	 * @return the mqrcGlobalUowConflict attribute reference
	 */
	public ElementaryRangeReference getMqrcGlobalUowConflictReference() {
		return mqrcGlobalUowConflict.getReference();
	}

	/**
	 * Getter for mqrcGlobalUowConflict attribute.
	 * @return mqrcGlobalUowConflict attribute
	 */
	public int getMqrcGlobalUowConflict() {
		return mqrcGlobalUowConflict.getValue();
	}

	/**
	 * Setter for mqrcGlobalUowConflict attribute.
	 * @param mqrcGlobalUowConflict the new value of mqrcGlobalUowConflict
	 */
	public void setMqrcGlobalUowConflict(int mqrcGlobalUowConflict) {
		this.mqrcGlobalUowConflict.setValue(mqrcGlobalUowConflict);
	}
	/**
	 * Gets the reference for attribute mqrcLocalUowConflict.
	 * @return the mqrcLocalUowConflict attribute reference
	 */
	public ElementaryRangeReference getMqrcLocalUowConflictReference() {
		return mqrcLocalUowConflict.getReference();
	}

	/**
	 * Getter for mqrcLocalUowConflict attribute.
	 * @return mqrcLocalUowConflict attribute
	 */
	public int getMqrcLocalUowConflict() {
		return mqrcLocalUowConflict.getValue();
	}

	/**
	 * Setter for mqrcLocalUowConflict attribute.
	 * @param mqrcLocalUowConflict the new value of mqrcLocalUowConflict
	 */
	public void setMqrcLocalUowConflict(int mqrcLocalUowConflict) {
		this.mqrcLocalUowConflict.setValue(mqrcLocalUowConflict);
	}
	/**
	 * Gets the reference for attribute mqrcHandleInUseForUow.
	 * @return the mqrcHandleInUseForUow attribute reference
	 */
	public ElementaryRangeReference getMqrcHandleInUseForUowReference() {
		return mqrcHandleInUseForUow.getReference();
	}

	/**
	 * Getter for mqrcHandleInUseForUow attribute.
	 * @return mqrcHandleInUseForUow attribute
	 */
	public int getMqrcHandleInUseForUow() {
		return mqrcHandleInUseForUow.getValue();
	}

	/**
	 * Setter for mqrcHandleInUseForUow attribute.
	 * @param mqrcHandleInUseForUow the new value of mqrcHandleInUseForUow
	 */
	public void setMqrcHandleInUseForUow(int mqrcHandleInUseForUow) {
		this.mqrcHandleInUseForUow.setValue(mqrcHandleInUseForUow);
	}
	/**
	 * Gets the reference for attribute mqrcUowEnlistmentError.
	 * @return the mqrcUowEnlistmentError attribute reference
	 */
	public ElementaryRangeReference getMqrcUowEnlistmentErrorReference() {
		return mqrcUowEnlistmentError.getReference();
	}

	/**
	 * Getter for mqrcUowEnlistmentError attribute.
	 * @return mqrcUowEnlistmentError attribute
	 */
	public int getMqrcUowEnlistmentError() {
		return mqrcUowEnlistmentError.getValue();
	}

	/**
	 * Setter for mqrcUowEnlistmentError attribute.
	 * @param mqrcUowEnlistmentError the new value of mqrcUowEnlistmentError
	 */
	public void setMqrcUowEnlistmentError(int mqrcUowEnlistmentError) {
		this.mqrcUowEnlistmentError.setValue(mqrcUowEnlistmentError);
	}
	/**
	 * Gets the reference for attribute mqrcUowMixNotSupported.
	 * @return the mqrcUowMixNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcUowMixNotSupportedReference() {
		return mqrcUowMixNotSupported.getReference();
	}

	/**
	 * Getter for mqrcUowMixNotSupported attribute.
	 * @return mqrcUowMixNotSupported attribute
	 */
	public int getMqrcUowMixNotSupported() {
		return mqrcUowMixNotSupported.getValue();
	}

	/**
	 * Setter for mqrcUowMixNotSupported attribute.
	 * @param mqrcUowMixNotSupported the new value of mqrcUowMixNotSupported
	 */
	public void setMqrcUowMixNotSupported(int mqrcUowMixNotSupported) {
		this.mqrcUowMixNotSupported.setValue(mqrcUowMixNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcWxpError.
	 * @return the mqrcWxpError attribute reference
	 */
	public ElementaryRangeReference getMqrcWxpErrorReference() {
		return mqrcWxpError.getReference();
	}

	/**
	 * Getter for mqrcWxpError attribute.
	 * @return mqrcWxpError attribute
	 */
	public int getMqrcWxpError() {
		return mqrcWxpError.getValue();
	}

	/**
	 * Setter for mqrcWxpError attribute.
	 * @param mqrcWxpError the new value of mqrcWxpError
	 */
	public void setMqrcWxpError(int mqrcWxpError) {
		this.mqrcWxpError.setValue(mqrcWxpError);
	}
	/**
	 * Gets the reference for attribute mqrcCurrentRecordError.
	 * @return the mqrcCurrentRecordError attribute reference
	 */
	public ElementaryRangeReference getMqrcCurrentRecordErrorReference() {
		return mqrcCurrentRecordError.getReference();
	}

	/**
	 * Getter for mqrcCurrentRecordError attribute.
	 * @return mqrcCurrentRecordError attribute
	 */
	public int getMqrcCurrentRecordError() {
		return mqrcCurrentRecordError.getValue();
	}

	/**
	 * Setter for mqrcCurrentRecordError attribute.
	 * @param mqrcCurrentRecordError the new value of mqrcCurrentRecordError
	 */
	public void setMqrcCurrentRecordError(int mqrcCurrentRecordError) {
		this.mqrcCurrentRecordError.setValue(mqrcCurrentRecordError);
	}
	/**
	 * Gets the reference for attribute mqrcNextOffsetError.
	 * @return the mqrcNextOffsetError attribute reference
	 */
	public ElementaryRangeReference getMqrcNextOffsetErrorReference() {
		return mqrcNextOffsetError.getReference();
	}

	/**
	 * Getter for mqrcNextOffsetError attribute.
	 * @return mqrcNextOffsetError attribute
	 */
	public int getMqrcNextOffsetError() {
		return mqrcNextOffsetError.getValue();
	}

	/**
	 * Setter for mqrcNextOffsetError attribute.
	 * @param mqrcNextOffsetError the new value of mqrcNextOffsetError
	 */
	public void setMqrcNextOffsetError(int mqrcNextOffsetError) {
		this.mqrcNextOffsetError.setValue(mqrcNextOffsetError);
	}
	/**
	 * Gets the reference for attribute mqrcNoRecordAvailable.
	 * @return the mqrcNoRecordAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcNoRecordAvailableReference() {
		return mqrcNoRecordAvailable.getReference();
	}

	/**
	 * Getter for mqrcNoRecordAvailable attribute.
	 * @return mqrcNoRecordAvailable attribute
	 */
	public int getMqrcNoRecordAvailable() {
		return mqrcNoRecordAvailable.getValue();
	}

	/**
	 * Setter for mqrcNoRecordAvailable attribute.
	 * @param mqrcNoRecordAvailable the new value of mqrcNoRecordAvailable
	 */
	public void setMqrcNoRecordAvailable(int mqrcNoRecordAvailable) {
		this.mqrcNoRecordAvailable.setValue(mqrcNoRecordAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcObjectLevelIncompatible.
	 * @return the mqrcObjectLevelIncompatible attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectLevelIncompatibleReference() {
		return mqrcObjectLevelIncompatible.getReference();
	}

	/**
	 * Getter for mqrcObjectLevelIncompatible attribute.
	 * @return mqrcObjectLevelIncompatible attribute
	 */
	public int getMqrcObjectLevelIncompatible() {
		return mqrcObjectLevelIncompatible.getValue();
	}

	/**
	 * Setter for mqrcObjectLevelIncompatible attribute.
	 * @param mqrcObjectLevelIncompatible the new value of mqrcObjectLevelIncompatible
	 */
	public void setMqrcObjectLevelIncompatible(int mqrcObjectLevelIncompatible) {
		this.mqrcObjectLevelIncompatible.setValue(mqrcObjectLevelIncompatible);
	}
	/**
	 * Gets the reference for attribute mqrcNextRecordError.
	 * @return the mqrcNextRecordError attribute reference
	 */
	public ElementaryRangeReference getMqrcNextRecordErrorReference() {
		return mqrcNextRecordError.getReference();
	}

	/**
	 * Getter for mqrcNextRecordError attribute.
	 * @return mqrcNextRecordError attribute
	 */
	public int getMqrcNextRecordError() {
		return mqrcNextRecordError.getValue();
	}

	/**
	 * Setter for mqrcNextRecordError attribute.
	 * @param mqrcNextRecordError the new value of mqrcNextRecordError
	 */
	public void setMqrcNextRecordError(int mqrcNextRecordError) {
		this.mqrcNextRecordError.setValue(mqrcNextRecordError);
	}
	/**
	 * Gets the reference for attribute mqrcBackoutThresholdReached.
	 * @return the mqrcBackoutThresholdReached attribute reference
	 */
	public ElementaryRangeReference getMqrcBackoutThresholdReachedReference() {
		return mqrcBackoutThresholdReached.getReference();
	}

	/**
	 * Getter for mqrcBackoutThresholdReached attribute.
	 * @return mqrcBackoutThresholdReached attribute
	 */
	public int getMqrcBackoutThresholdReached() {
		return mqrcBackoutThresholdReached.getValue();
	}

	/**
	 * Setter for mqrcBackoutThresholdReached attribute.
	 * @param mqrcBackoutThresholdReached the new value of mqrcBackoutThresholdReached
	 */
	public void setMqrcBackoutThresholdReached(int mqrcBackoutThresholdReached) {
		this.mqrcBackoutThresholdReached.setValue(mqrcBackoutThresholdReached);
	}
	/**
	 * Gets the reference for attribute mqrcMsgNotMatched.
	 * @return the mqrcMsgNotMatched attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgNotMatchedReference() {
		return mqrcMsgNotMatched.getReference();
	}

	/**
	 * Getter for mqrcMsgNotMatched attribute.
	 * @return mqrcMsgNotMatched attribute
	 */
	public int getMqrcMsgNotMatched() {
		return mqrcMsgNotMatched.getValue();
	}

	/**
	 * Setter for mqrcMsgNotMatched attribute.
	 * @param mqrcMsgNotMatched the new value of mqrcMsgNotMatched
	 */
	public void setMqrcMsgNotMatched(int mqrcMsgNotMatched) {
		this.mqrcMsgNotMatched.setValue(mqrcMsgNotMatched);
	}
	/**
	 * Gets the reference for attribute mqrcJmsFormatError.
	 * @return the mqrcJmsFormatError attribute reference
	 */
	public ElementaryRangeReference getMqrcJmsFormatErrorReference() {
		return mqrcJmsFormatError.getReference();
	}

	/**
	 * Getter for mqrcJmsFormatError attribute.
	 * @return mqrcJmsFormatError attribute
	 */
	public int getMqrcJmsFormatError() {
		return mqrcJmsFormatError.getValue();
	}

	/**
	 * Setter for mqrcJmsFormatError attribute.
	 * @param mqrcJmsFormatError the new value of mqrcJmsFormatError
	 */
	public void setMqrcJmsFormatError(int mqrcJmsFormatError) {
		this.mqrcJmsFormatError.setValue(mqrcJmsFormatError);
	}
	/**
	 * Gets the reference for attribute mqrcSegmentsNotSupported.
	 * @return the mqrcSegmentsNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcSegmentsNotSupportedReference() {
		return mqrcSegmentsNotSupported.getReference();
	}

	/**
	 * Getter for mqrcSegmentsNotSupported attribute.
	 * @return mqrcSegmentsNotSupported attribute
	 */
	public int getMqrcSegmentsNotSupported() {
		return mqrcSegmentsNotSupported.getValue();
	}

	/**
	 * Setter for mqrcSegmentsNotSupported attribute.
	 * @param mqrcSegmentsNotSupported the new value of mqrcSegmentsNotSupported
	 */
	public void setMqrcSegmentsNotSupported(int mqrcSegmentsNotSupported) {
		this.mqrcSegmentsNotSupported.setValue(mqrcSegmentsNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcWrongCfLevel.
	 * @return the mqrcWrongCfLevel attribute reference
	 */
	public ElementaryRangeReference getMqrcWrongCfLevelReference() {
		return mqrcWrongCfLevel.getReference();
	}

	/**
	 * Getter for mqrcWrongCfLevel attribute.
	 * @return mqrcWrongCfLevel attribute
	 */
	public int getMqrcWrongCfLevel() {
		return mqrcWrongCfLevel.getValue();
	}

	/**
	 * Setter for mqrcWrongCfLevel attribute.
	 * @param mqrcWrongCfLevel the new value of mqrcWrongCfLevel
	 */
	public void setMqrcWrongCfLevel(int mqrcWrongCfLevel) {
		this.mqrcWrongCfLevel.setValue(mqrcWrongCfLevel);
	}
	/**
	 * Gets the reference for attribute mqrcConfigCreateObject.
	 * @return the mqrcConfigCreateObject attribute reference
	 */
	public ElementaryRangeReference getMqrcConfigCreateObjectReference() {
		return mqrcConfigCreateObject.getReference();
	}

	/**
	 * Getter for mqrcConfigCreateObject attribute.
	 * @return mqrcConfigCreateObject attribute
	 */
	public int getMqrcConfigCreateObject() {
		return mqrcConfigCreateObject.getValue();
	}

	/**
	 * Setter for mqrcConfigCreateObject attribute.
	 * @param mqrcConfigCreateObject the new value of mqrcConfigCreateObject
	 */
	public void setMqrcConfigCreateObject(int mqrcConfigCreateObject) {
		this.mqrcConfigCreateObject.setValue(mqrcConfigCreateObject);
	}
	/**
	 * Gets the reference for attribute mqrcConfigChangeObject.
	 * @return the mqrcConfigChangeObject attribute reference
	 */
	public ElementaryRangeReference getMqrcConfigChangeObjectReference() {
		return mqrcConfigChangeObject.getReference();
	}

	/**
	 * Getter for mqrcConfigChangeObject attribute.
	 * @return mqrcConfigChangeObject attribute
	 */
	public int getMqrcConfigChangeObject() {
		return mqrcConfigChangeObject.getValue();
	}

	/**
	 * Setter for mqrcConfigChangeObject attribute.
	 * @param mqrcConfigChangeObject the new value of mqrcConfigChangeObject
	 */
	public void setMqrcConfigChangeObject(int mqrcConfigChangeObject) {
		this.mqrcConfigChangeObject.setValue(mqrcConfigChangeObject);
	}
	/**
	 * Gets the reference for attribute mqrcConfigDeleteObject.
	 * @return the mqrcConfigDeleteObject attribute reference
	 */
	public ElementaryRangeReference getMqrcConfigDeleteObjectReference() {
		return mqrcConfigDeleteObject.getReference();
	}

	/**
	 * Getter for mqrcConfigDeleteObject attribute.
	 * @return mqrcConfigDeleteObject attribute
	 */
	public int getMqrcConfigDeleteObject() {
		return mqrcConfigDeleteObject.getValue();
	}

	/**
	 * Setter for mqrcConfigDeleteObject attribute.
	 * @param mqrcConfigDeleteObject the new value of mqrcConfigDeleteObject
	 */
	public void setMqrcConfigDeleteObject(int mqrcConfigDeleteObject) {
		this.mqrcConfigDeleteObject.setValue(mqrcConfigDeleteObject);
	}
	/**
	 * Gets the reference for attribute mqrcConfigRefreshObject.
	 * @return the mqrcConfigRefreshObject attribute reference
	 */
	public ElementaryRangeReference getMqrcConfigRefreshObjectReference() {
		return mqrcConfigRefreshObject.getReference();
	}

	/**
	 * Getter for mqrcConfigRefreshObject attribute.
	 * @return mqrcConfigRefreshObject attribute
	 */
	public int getMqrcConfigRefreshObject() {
		return mqrcConfigRefreshObject.getValue();
	}

	/**
	 * Setter for mqrcConfigRefreshObject attribute.
	 * @param mqrcConfigRefreshObject the new value of mqrcConfigRefreshObject
	 */
	public void setMqrcConfigRefreshObject(int mqrcConfigRefreshObject) {
		this.mqrcConfigRefreshObject.setValue(mqrcConfigRefreshObject);
	}
	/**
	 * Gets the reference for attribute mqrcChannelSslError.
	 * @return the mqrcChannelSslError attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelSslErrorReference() {
		return mqrcChannelSslError.getReference();
	}

	/**
	 * Getter for mqrcChannelSslError attribute.
	 * @return mqrcChannelSslError attribute
	 */
	public int getMqrcChannelSslError() {
		return mqrcChannelSslError.getValue();
	}

	/**
	 * Setter for mqrcChannelSslError attribute.
	 * @param mqrcChannelSslError the new value of mqrcChannelSslError
	 */
	public void setMqrcChannelSslError(int mqrcChannelSslError) {
		this.mqrcChannelSslError.setValue(mqrcChannelSslError);
	}
	/**
	 * Gets the reference for attribute mqrcParticipantNotDefined.
	 * @return the mqrcParticipantNotDefined attribute reference
	 */
	public ElementaryRangeReference getMqrcParticipantNotDefinedReference() {
		return mqrcParticipantNotDefined.getReference();
	}

	/**
	 * Getter for mqrcParticipantNotDefined attribute.
	 * @return mqrcParticipantNotDefined attribute
	 */
	public int getMqrcParticipantNotDefined() {
		return mqrcParticipantNotDefined.getValue();
	}

	/**
	 * Setter for mqrcParticipantNotDefined attribute.
	 * @param mqrcParticipantNotDefined the new value of mqrcParticipantNotDefined
	 */
	public void setMqrcParticipantNotDefined(int mqrcParticipantNotDefined) {
		this.mqrcParticipantNotDefined.setValue(mqrcParticipantNotDefined);
	}
	/**
	 * Gets the reference for attribute mqrcCfStrucFailed.
	 * @return the mqrcCfStrucFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcCfStrucFailedReference() {
		return mqrcCfStrucFailed.getReference();
	}

	/**
	 * Getter for mqrcCfStrucFailed attribute.
	 * @return mqrcCfStrucFailed attribute
	 */
	public int getMqrcCfStrucFailed() {
		return mqrcCfStrucFailed.getValue();
	}

	/**
	 * Setter for mqrcCfStrucFailed attribute.
	 * @param mqrcCfStrucFailed the new value of mqrcCfStrucFailed
	 */
	public void setMqrcCfStrucFailed(int mqrcCfStrucFailed) {
		this.mqrcCfStrucFailed.setValue(mqrcCfStrucFailed);
	}
	/**
	 * Gets the reference for attribute mqrcApiExitError.
	 * @return the mqrcApiExitError attribute reference
	 */
	public ElementaryRangeReference getMqrcApiExitErrorReference() {
		return mqrcApiExitError.getReference();
	}

	/**
	 * Getter for mqrcApiExitError attribute.
	 * @return mqrcApiExitError attribute
	 */
	public int getMqrcApiExitError() {
		return mqrcApiExitError.getValue();
	}

	/**
	 * Setter for mqrcApiExitError attribute.
	 * @param mqrcApiExitError the new value of mqrcApiExitError
	 */
	public void setMqrcApiExitError(int mqrcApiExitError) {
		this.mqrcApiExitError.setValue(mqrcApiExitError);
	}
	/**
	 * Gets the reference for attribute mqrcApiExitInitError.
	 * @return the mqrcApiExitInitError attribute reference
	 */
	public ElementaryRangeReference getMqrcApiExitInitErrorReference() {
		return mqrcApiExitInitError.getReference();
	}

	/**
	 * Getter for mqrcApiExitInitError attribute.
	 * @return mqrcApiExitInitError attribute
	 */
	public int getMqrcApiExitInitError() {
		return mqrcApiExitInitError.getValue();
	}

	/**
	 * Setter for mqrcApiExitInitError attribute.
	 * @param mqrcApiExitInitError the new value of mqrcApiExitInitError
	 */
	public void setMqrcApiExitInitError(int mqrcApiExitInitError) {
		this.mqrcApiExitInitError.setValue(mqrcApiExitInitError);
	}
	/**
	 * Gets the reference for attribute mqrcApiExitTermError.
	 * @return the mqrcApiExitTermError attribute reference
	 */
	public ElementaryRangeReference getMqrcApiExitTermErrorReference() {
		return mqrcApiExitTermError.getReference();
	}

	/**
	 * Getter for mqrcApiExitTermError attribute.
	 * @return mqrcApiExitTermError attribute
	 */
	public int getMqrcApiExitTermError() {
		return mqrcApiExitTermError.getValue();
	}

	/**
	 * Setter for mqrcApiExitTermError attribute.
	 * @param mqrcApiExitTermError the new value of mqrcApiExitTermError
	 */
	public void setMqrcApiExitTermError(int mqrcApiExitTermError) {
		this.mqrcApiExitTermError.setValue(mqrcApiExitTermError);
	}
	/**
	 * Gets the reference for attribute mqrcExitReasonError.
	 * @return the mqrcExitReasonError attribute reference
	 */
	public ElementaryRangeReference getMqrcExitReasonErrorReference() {
		return mqrcExitReasonError.getReference();
	}

	/**
	 * Getter for mqrcExitReasonError attribute.
	 * @return mqrcExitReasonError attribute
	 */
	public int getMqrcExitReasonError() {
		return mqrcExitReasonError.getValue();
	}

	/**
	 * Setter for mqrcExitReasonError attribute.
	 * @param mqrcExitReasonError the new value of mqrcExitReasonError
	 */
	public void setMqrcExitReasonError(int mqrcExitReasonError) {
		this.mqrcExitReasonError.setValue(mqrcExitReasonError);
	}
	/**
	 * Gets the reference for attribute mqrcReservedValueError.
	 * @return the mqrcReservedValueError attribute reference
	 */
	public ElementaryRangeReference getMqrcReservedValueErrorReference() {
		return mqrcReservedValueError.getReference();
	}

	/**
	 * Getter for mqrcReservedValueError attribute.
	 * @return mqrcReservedValueError attribute
	 */
	public int getMqrcReservedValueError() {
		return mqrcReservedValueError.getValue();
	}

	/**
	 * Setter for mqrcReservedValueError attribute.
	 * @param mqrcReservedValueError the new value of mqrcReservedValueError
	 */
	public void setMqrcReservedValueError(int mqrcReservedValueError) {
		this.mqrcReservedValueError.setValue(mqrcReservedValueError);
	}
	/**
	 * Gets the reference for attribute mqrcNoDataAvailable.
	 * @return the mqrcNoDataAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcNoDataAvailableReference() {
		return mqrcNoDataAvailable.getReference();
	}

	/**
	 * Getter for mqrcNoDataAvailable attribute.
	 * @return mqrcNoDataAvailable attribute
	 */
	public int getMqrcNoDataAvailable() {
		return mqrcNoDataAvailable.getValue();
	}

	/**
	 * Setter for mqrcNoDataAvailable attribute.
	 * @param mqrcNoDataAvailable the new value of mqrcNoDataAvailable
	 */
	public void setMqrcNoDataAvailable(int mqrcNoDataAvailable) {
		this.mqrcNoDataAvailable.setValue(mqrcNoDataAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcScoError.
	 * @return the mqrcScoError attribute reference
	 */
	public ElementaryRangeReference getMqrcScoErrorReference() {
		return mqrcScoError.getReference();
	}

	/**
	 * Getter for mqrcScoError attribute.
	 * @return mqrcScoError attribute
	 */
	public int getMqrcScoError() {
		return mqrcScoError.getValue();
	}

	/**
	 * Setter for mqrcScoError attribute.
	 * @param mqrcScoError the new value of mqrcScoError
	 */
	public void setMqrcScoError(int mqrcScoError) {
		this.mqrcScoError.setValue(mqrcScoError);
	}
	/**
	 * Gets the reference for attribute mqrcKeyRepositoryError.
	 * @return the mqrcKeyRepositoryError attribute reference
	 */
	public ElementaryRangeReference getMqrcKeyRepositoryErrorReference() {
		return mqrcKeyRepositoryError.getReference();
	}

	/**
	 * Getter for mqrcKeyRepositoryError attribute.
	 * @return mqrcKeyRepositoryError attribute
	 */
	public int getMqrcKeyRepositoryError() {
		return mqrcKeyRepositoryError.getValue();
	}

	/**
	 * Setter for mqrcKeyRepositoryError attribute.
	 * @param mqrcKeyRepositoryError the new value of mqrcKeyRepositoryError
	 */
	public void setMqrcKeyRepositoryError(int mqrcKeyRepositoryError) {
		this.mqrcKeyRepositoryError.setValue(mqrcKeyRepositoryError);
	}
	/**
	 * Gets the reference for attribute mqrcCryptoHardwareError.
	 * @return the mqrcCryptoHardwareError attribute reference
	 */
	public ElementaryRangeReference getMqrcCryptoHardwareErrorReference() {
		return mqrcCryptoHardwareError.getReference();
	}

	/**
	 * Getter for mqrcCryptoHardwareError attribute.
	 * @return mqrcCryptoHardwareError attribute
	 */
	public int getMqrcCryptoHardwareError() {
		return mqrcCryptoHardwareError.getValue();
	}

	/**
	 * Setter for mqrcCryptoHardwareError attribute.
	 * @param mqrcCryptoHardwareError the new value of mqrcCryptoHardwareError
	 */
	public void setMqrcCryptoHardwareError(int mqrcCryptoHardwareError) {
		this.mqrcCryptoHardwareError.setValue(mqrcCryptoHardwareError);
	}
	/**
	 * Gets the reference for attribute mqrcAuthInfoRecCountError.
	 * @return the mqrcAuthInfoRecCountError attribute reference
	 */
	public ElementaryRangeReference getMqrcAuthInfoRecCountErrorReference() {
		return mqrcAuthInfoRecCountError.getReference();
	}

	/**
	 * Getter for mqrcAuthInfoRecCountError attribute.
	 * @return mqrcAuthInfoRecCountError attribute
	 */
	public int getMqrcAuthInfoRecCountError() {
		return mqrcAuthInfoRecCountError.getValue();
	}

	/**
	 * Setter for mqrcAuthInfoRecCountError attribute.
	 * @param mqrcAuthInfoRecCountError the new value of mqrcAuthInfoRecCountError
	 */
	public void setMqrcAuthInfoRecCountError(int mqrcAuthInfoRecCountError) {
		this.mqrcAuthInfoRecCountError.setValue(mqrcAuthInfoRecCountError);
	}
	/**
	 * Gets the reference for attribute mqrcAuthInfoRecError.
	 * @return the mqrcAuthInfoRecError attribute reference
	 */
	public ElementaryRangeReference getMqrcAuthInfoRecErrorReference() {
		return mqrcAuthInfoRecError.getReference();
	}

	/**
	 * Getter for mqrcAuthInfoRecError attribute.
	 * @return mqrcAuthInfoRecError attribute
	 */
	public int getMqrcAuthInfoRecError() {
		return mqrcAuthInfoRecError.getValue();
	}

	/**
	 * Setter for mqrcAuthInfoRecError attribute.
	 * @param mqrcAuthInfoRecError the new value of mqrcAuthInfoRecError
	 */
	public void setMqrcAuthInfoRecError(int mqrcAuthInfoRecError) {
		this.mqrcAuthInfoRecError.setValue(mqrcAuthInfoRecError);
	}
	/**
	 * Gets the reference for attribute mqrcAirError.
	 * @return the mqrcAirError attribute reference
	 */
	public ElementaryRangeReference getMqrcAirErrorReference() {
		return mqrcAirError.getReference();
	}

	/**
	 * Getter for mqrcAirError attribute.
	 * @return mqrcAirError attribute
	 */
	public int getMqrcAirError() {
		return mqrcAirError.getValue();
	}

	/**
	 * Setter for mqrcAirError attribute.
	 * @param mqrcAirError the new value of mqrcAirError
	 */
	public void setMqrcAirError(int mqrcAirError) {
		this.mqrcAirError.setValue(mqrcAirError);
	}
	/**
	 * Gets the reference for attribute mqrcAuthInfoTypeError.
	 * @return the mqrcAuthInfoTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcAuthInfoTypeErrorReference() {
		return mqrcAuthInfoTypeError.getReference();
	}

	/**
	 * Getter for mqrcAuthInfoTypeError attribute.
	 * @return mqrcAuthInfoTypeError attribute
	 */
	public int getMqrcAuthInfoTypeError() {
		return mqrcAuthInfoTypeError.getValue();
	}

	/**
	 * Setter for mqrcAuthInfoTypeError attribute.
	 * @param mqrcAuthInfoTypeError the new value of mqrcAuthInfoTypeError
	 */
	public void setMqrcAuthInfoTypeError(int mqrcAuthInfoTypeError) {
		this.mqrcAuthInfoTypeError.setValue(mqrcAuthInfoTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcAuthInfoConnNameError.
	 * @return the mqrcAuthInfoConnNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcAuthInfoConnNameErrorReference() {
		return mqrcAuthInfoConnNameError.getReference();
	}

	/**
	 * Getter for mqrcAuthInfoConnNameError attribute.
	 * @return mqrcAuthInfoConnNameError attribute
	 */
	public int getMqrcAuthInfoConnNameError() {
		return mqrcAuthInfoConnNameError.getValue();
	}

	/**
	 * Setter for mqrcAuthInfoConnNameError attribute.
	 * @param mqrcAuthInfoConnNameError the new value of mqrcAuthInfoConnNameError
	 */
	public void setMqrcAuthInfoConnNameError(int mqrcAuthInfoConnNameError) {
		this.mqrcAuthInfoConnNameError.setValue(mqrcAuthInfoConnNameError);
	}
	/**
	 * Gets the reference for attribute mqrcLdapUserNameError.
	 * @return the mqrcLdapUserNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcLdapUserNameErrorReference() {
		return mqrcLdapUserNameError.getReference();
	}

	/**
	 * Getter for mqrcLdapUserNameError attribute.
	 * @return mqrcLdapUserNameError attribute
	 */
	public int getMqrcLdapUserNameError() {
		return mqrcLdapUserNameError.getValue();
	}

	/**
	 * Setter for mqrcLdapUserNameError attribute.
	 * @param mqrcLdapUserNameError the new value of mqrcLdapUserNameError
	 */
	public void setMqrcLdapUserNameError(int mqrcLdapUserNameError) {
		this.mqrcLdapUserNameError.setValue(mqrcLdapUserNameError);
	}
	/**
	 * Gets the reference for attribute mqrcLdapUserNameLengthErr.
	 * @return the mqrcLdapUserNameLengthErr attribute reference
	 */
	public ElementaryRangeReference getMqrcLdapUserNameLengthErrReference() {
		return mqrcLdapUserNameLengthErr.getReference();
	}

	/**
	 * Getter for mqrcLdapUserNameLengthErr attribute.
	 * @return mqrcLdapUserNameLengthErr attribute
	 */
	public int getMqrcLdapUserNameLengthErr() {
		return mqrcLdapUserNameLengthErr.getValue();
	}

	/**
	 * Setter for mqrcLdapUserNameLengthErr attribute.
	 * @param mqrcLdapUserNameLengthErr the new value of mqrcLdapUserNameLengthErr
	 */
	public void setMqrcLdapUserNameLengthErr(int mqrcLdapUserNameLengthErr) {
		this.mqrcLdapUserNameLengthErr.setValue(mqrcLdapUserNameLengthErr);
	}
	/**
	 * Gets the reference for attribute mqrcLdapPasswordError.
	 * @return the mqrcLdapPasswordError attribute reference
	 */
	public ElementaryRangeReference getMqrcLdapPasswordErrorReference() {
		return mqrcLdapPasswordError.getReference();
	}

	/**
	 * Getter for mqrcLdapPasswordError attribute.
	 * @return mqrcLdapPasswordError attribute
	 */
	public int getMqrcLdapPasswordError() {
		return mqrcLdapPasswordError.getValue();
	}

	/**
	 * Setter for mqrcLdapPasswordError attribute.
	 * @param mqrcLdapPasswordError the new value of mqrcLdapPasswordError
	 */
	public void setMqrcLdapPasswordError(int mqrcLdapPasswordError) {
		this.mqrcLdapPasswordError.setValue(mqrcLdapPasswordError);
	}
	/**
	 * Gets the reference for attribute mqrcSslAlreadyInitialized.
	 * @return the mqrcSslAlreadyInitialized attribute reference
	 */
	public ElementaryRangeReference getMqrcSslAlreadyInitializedReference() {
		return mqrcSslAlreadyInitialized.getReference();
	}

	/**
	 * Getter for mqrcSslAlreadyInitialized attribute.
	 * @return mqrcSslAlreadyInitialized attribute
	 */
	public int getMqrcSslAlreadyInitialized() {
		return mqrcSslAlreadyInitialized.getValue();
	}

	/**
	 * Setter for mqrcSslAlreadyInitialized attribute.
	 * @param mqrcSslAlreadyInitialized the new value of mqrcSslAlreadyInitialized
	 */
	public void setMqrcSslAlreadyInitialized(int mqrcSslAlreadyInitialized) {
		this.mqrcSslAlreadyInitialized.setValue(mqrcSslAlreadyInitialized);
	}
	/**
	 * Gets the reference for attribute mqrcSslConfigError.
	 * @return the mqrcSslConfigError attribute reference
	 */
	public ElementaryRangeReference getMqrcSslConfigErrorReference() {
		return mqrcSslConfigError.getReference();
	}

	/**
	 * Getter for mqrcSslConfigError attribute.
	 * @return mqrcSslConfigError attribute
	 */
	public int getMqrcSslConfigError() {
		return mqrcSslConfigError.getValue();
	}

	/**
	 * Setter for mqrcSslConfigError attribute.
	 * @param mqrcSslConfigError the new value of mqrcSslConfigError
	 */
	public void setMqrcSslConfigError(int mqrcSslConfigError) {
		this.mqrcSslConfigError.setValue(mqrcSslConfigError);
	}
	/**
	 * Gets the reference for attribute mqrcSslInitializationError.
	 * @return the mqrcSslInitializationError attribute reference
	 */
	public ElementaryRangeReference getMqrcSslInitializationErrorReference() {
		return mqrcSslInitializationError.getReference();
	}

	/**
	 * Getter for mqrcSslInitializationError attribute.
	 * @return mqrcSslInitializationError attribute
	 */
	public int getMqrcSslInitializationError() {
		return mqrcSslInitializationError.getValue();
	}

	/**
	 * Setter for mqrcSslInitializationError attribute.
	 * @param mqrcSslInitializationError the new value of mqrcSslInitializationError
	 */
	public void setMqrcSslInitializationError(int mqrcSslInitializationError) {
		this.mqrcSslInitializationError.setValue(mqrcSslInitializationError);
	}
	/**
	 * Gets the reference for attribute mqrcQIndexTypeError.
	 * @return the mqrcQIndexTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcQIndexTypeErrorReference() {
		return mqrcQIndexTypeError.getReference();
	}

	/**
	 * Getter for mqrcQIndexTypeError attribute.
	 * @return mqrcQIndexTypeError attribute
	 */
	public int getMqrcQIndexTypeError() {
		return mqrcQIndexTypeError.getValue();
	}

	/**
	 * Setter for mqrcQIndexTypeError attribute.
	 * @param mqrcQIndexTypeError the new value of mqrcQIndexTypeError
	 */
	public void setMqrcQIndexTypeError(int mqrcQIndexTypeError) {
		this.mqrcQIndexTypeError.setValue(mqrcQIndexTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcCfbsError.
	 * @return the mqrcCfbsError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfbsErrorReference() {
		return mqrcCfbsError.getReference();
	}

	/**
	 * Getter for mqrcCfbsError attribute.
	 * @return mqrcCfbsError attribute
	 */
	public int getMqrcCfbsError() {
		return mqrcCfbsError.getValue();
	}

	/**
	 * Setter for mqrcCfbsError attribute.
	 * @param mqrcCfbsError the new value of mqrcCfbsError
	 */
	public void setMqrcCfbsError(int mqrcCfbsError) {
		this.mqrcCfbsError.setValue(mqrcCfbsError);
	}
	/**
	 * Gets the reference for attribute mqrcSslNotAllowed.
	 * @return the mqrcSslNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcSslNotAllowedReference() {
		return mqrcSslNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcSslNotAllowed attribute.
	 * @return mqrcSslNotAllowed attribute
	 */
	public int getMqrcSslNotAllowed() {
		return mqrcSslNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcSslNotAllowed attribute.
	 * @param mqrcSslNotAllowed the new value of mqrcSslNotAllowed
	 */
	public void setMqrcSslNotAllowed(int mqrcSslNotAllowed) {
		this.mqrcSslNotAllowed.setValue(mqrcSslNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcJsseError.
	 * @return the mqrcJsseError attribute reference
	 */
	public ElementaryRangeReference getMqrcJsseErrorReference() {
		return mqrcJsseError.getReference();
	}

	/**
	 * Getter for mqrcJsseError attribute.
	 * @return mqrcJsseError attribute
	 */
	public int getMqrcJsseError() {
		return mqrcJsseError.getValue();
	}

	/**
	 * Setter for mqrcJsseError attribute.
	 * @param mqrcJsseError the new value of mqrcJsseError
	 */
	public void setMqrcJsseError(int mqrcJsseError) {
		this.mqrcJsseError.setValue(mqrcJsseError);
	}
	/**
	 * Gets the reference for attribute mqrcSslPeerNameMismatch.
	 * @return the mqrcSslPeerNameMismatch attribute reference
	 */
	public ElementaryRangeReference getMqrcSslPeerNameMismatchReference() {
		return mqrcSslPeerNameMismatch.getReference();
	}

	/**
	 * Getter for mqrcSslPeerNameMismatch attribute.
	 * @return mqrcSslPeerNameMismatch attribute
	 */
	public int getMqrcSslPeerNameMismatch() {
		return mqrcSslPeerNameMismatch.getValue();
	}

	/**
	 * Setter for mqrcSslPeerNameMismatch attribute.
	 * @param mqrcSslPeerNameMismatch the new value of mqrcSslPeerNameMismatch
	 */
	public void setMqrcSslPeerNameMismatch(int mqrcSslPeerNameMismatch) {
		this.mqrcSslPeerNameMismatch.setValue(mqrcSslPeerNameMismatch);
	}
	/**
	 * Gets the reference for attribute mqrcSslPeerNameError.
	 * @return the mqrcSslPeerNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcSslPeerNameErrorReference() {
		return mqrcSslPeerNameError.getReference();
	}

	/**
	 * Getter for mqrcSslPeerNameError attribute.
	 * @return mqrcSslPeerNameError attribute
	 */
	public int getMqrcSslPeerNameError() {
		return mqrcSslPeerNameError.getValue();
	}

	/**
	 * Setter for mqrcSslPeerNameError attribute.
	 * @param mqrcSslPeerNameError the new value of mqrcSslPeerNameError
	 */
	public void setMqrcSslPeerNameError(int mqrcSslPeerNameError) {
		this.mqrcSslPeerNameError.setValue(mqrcSslPeerNameError);
	}
	/**
	 * Gets the reference for attribute mqrcUnsupportedCipherSuite.
	 * @return the mqrcUnsupportedCipherSuite attribute reference
	 */
	public ElementaryRangeReference getMqrcUnsupportedCipherSuiteReference() {
		return mqrcUnsupportedCipherSuite.getReference();
	}

	/**
	 * Getter for mqrcUnsupportedCipherSuite attribute.
	 * @return mqrcUnsupportedCipherSuite attribute
	 */
	public int getMqrcUnsupportedCipherSuite() {
		return mqrcUnsupportedCipherSuite.getValue();
	}

	/**
	 * Setter for mqrcUnsupportedCipherSuite attribute.
	 * @param mqrcUnsupportedCipherSuite the new value of mqrcUnsupportedCipherSuite
	 */
	public void setMqrcUnsupportedCipherSuite(int mqrcUnsupportedCipherSuite) {
		this.mqrcUnsupportedCipherSuite.setValue(mqrcUnsupportedCipherSuite);
	}
	/**
	 * Gets the reference for attribute mqrcSslCertificateRevoked.
	 * @return the mqrcSslCertificateRevoked attribute reference
	 */
	public ElementaryRangeReference getMqrcSslCertificateRevokedReference() {
		return mqrcSslCertificateRevoked.getReference();
	}

	/**
	 * Getter for mqrcSslCertificateRevoked attribute.
	 * @return mqrcSslCertificateRevoked attribute
	 */
	public int getMqrcSslCertificateRevoked() {
		return mqrcSslCertificateRevoked.getValue();
	}

	/**
	 * Setter for mqrcSslCertificateRevoked attribute.
	 * @param mqrcSslCertificateRevoked the new value of mqrcSslCertificateRevoked
	 */
	public void setMqrcSslCertificateRevoked(int mqrcSslCertificateRevoked) {
		this.mqrcSslCertificateRevoked.setValue(mqrcSslCertificateRevoked);
	}
	/**
	 * Gets the reference for attribute mqrcSslCertStoreError.
	 * @return the mqrcSslCertStoreError attribute reference
	 */
	public ElementaryRangeReference getMqrcSslCertStoreErrorReference() {
		return mqrcSslCertStoreError.getReference();
	}

	/**
	 * Getter for mqrcSslCertStoreError attribute.
	 * @return mqrcSslCertStoreError attribute
	 */
	public int getMqrcSslCertStoreError() {
		return mqrcSslCertStoreError.getValue();
	}

	/**
	 * Setter for mqrcSslCertStoreError attribute.
	 * @param mqrcSslCertStoreError the new value of mqrcSslCertStoreError
	 */
	public void setMqrcSslCertStoreError(int mqrcSslCertStoreError) {
		this.mqrcSslCertStoreError.setValue(mqrcSslCertStoreError);
	}
	/**
	 * Gets the reference for attribute mqrcClientExitLoadError.
	 * @return the mqrcClientExitLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcClientExitLoadErrorReference() {
		return mqrcClientExitLoadError.getReference();
	}

	/**
	 * Getter for mqrcClientExitLoadError attribute.
	 * @return mqrcClientExitLoadError attribute
	 */
	public int getMqrcClientExitLoadError() {
		return mqrcClientExitLoadError.getValue();
	}

	/**
	 * Setter for mqrcClientExitLoadError attribute.
	 * @param mqrcClientExitLoadError the new value of mqrcClientExitLoadError
	 */
	public void setMqrcClientExitLoadError(int mqrcClientExitLoadError) {
		this.mqrcClientExitLoadError.setValue(mqrcClientExitLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcClientExitError.
	 * @return the mqrcClientExitError attribute reference
	 */
	public ElementaryRangeReference getMqrcClientExitErrorReference() {
		return mqrcClientExitError.getReference();
	}

	/**
	 * Getter for mqrcClientExitError attribute.
	 * @return mqrcClientExitError attribute
	 */
	public int getMqrcClientExitError() {
		return mqrcClientExitError.getValue();
	}

	/**
	 * Setter for mqrcClientExitError attribute.
	 * @param mqrcClientExitError the new value of mqrcClientExitError
	 */
	public void setMqrcClientExitError(int mqrcClientExitError) {
		this.mqrcClientExitError.setValue(mqrcClientExitError);
	}
	/**
	 * Gets the reference for attribute mqrcUowCommitted.
	 * @return the mqrcUowCommitted attribute reference
	 */
	public ElementaryRangeReference getMqrcUowCommittedReference() {
		return mqrcUowCommitted.getReference();
	}

	/**
	 * Getter for mqrcUowCommitted attribute.
	 * @return mqrcUowCommitted attribute
	 */
	public int getMqrcUowCommitted() {
		return mqrcUowCommitted.getValue();
	}

	/**
	 * Setter for mqrcUowCommitted attribute.
	 * @param mqrcUowCommitted the new value of mqrcUowCommitted
	 */
	public void setMqrcUowCommitted(int mqrcUowCommitted) {
		this.mqrcUowCommitted.setValue(mqrcUowCommitted);
	}
	/**
	 * Gets the reference for attribute mqrcSslKeyResetError.
	 * @return the mqrcSslKeyResetError attribute reference
	 */
	public ElementaryRangeReference getMqrcSslKeyResetErrorReference() {
		return mqrcSslKeyResetError.getReference();
	}

	/**
	 * Getter for mqrcSslKeyResetError attribute.
	 * @return mqrcSslKeyResetError attribute
	 */
	public int getMqrcSslKeyResetError() {
		return mqrcSslKeyResetError.getValue();
	}

	/**
	 * Setter for mqrcSslKeyResetError attribute.
	 * @param mqrcSslKeyResetError the new value of mqrcSslKeyResetError
	 */
	public void setMqrcSslKeyResetError(int mqrcSslKeyResetError) {
		this.mqrcSslKeyResetError.setValue(mqrcSslKeyResetError);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownComponentName.
	 * @return the mqrcUnknownComponentName attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownComponentNameReference() {
		return mqrcUnknownComponentName.getReference();
	}

	/**
	 * Getter for mqrcUnknownComponentName attribute.
	 * @return mqrcUnknownComponentName attribute
	 */
	public int getMqrcUnknownComponentName() {
		return mqrcUnknownComponentName.getValue();
	}

	/**
	 * Setter for mqrcUnknownComponentName attribute.
	 * @param mqrcUnknownComponentName the new value of mqrcUnknownComponentName
	 */
	public void setMqrcUnknownComponentName(int mqrcUnknownComponentName) {
		this.mqrcUnknownComponentName.setValue(mqrcUnknownComponentName);
	}
	/**
	 * Gets the reference for attribute mqrcLoggerStatus.
	 * @return the mqrcLoggerStatus attribute reference
	 */
	public ElementaryRangeReference getMqrcLoggerStatusReference() {
		return mqrcLoggerStatus.getReference();
	}

	/**
	 * Getter for mqrcLoggerStatus attribute.
	 * @return mqrcLoggerStatus attribute
	 */
	public int getMqrcLoggerStatus() {
		return mqrcLoggerStatus.getValue();
	}

	/**
	 * Setter for mqrcLoggerStatus attribute.
	 * @param mqrcLoggerStatus the new value of mqrcLoggerStatus
	 */
	public void setMqrcLoggerStatus(int mqrcLoggerStatus) {
		this.mqrcLoggerStatus.setValue(mqrcLoggerStatus);
	}
	/**
	 * Gets the reference for attribute mqrcCommandMqsc.
	 * @return the mqrcCommandMqsc attribute reference
	 */
	public ElementaryRangeReference getMqrcCommandMqscReference() {
		return mqrcCommandMqsc.getReference();
	}

	/**
	 * Getter for mqrcCommandMqsc attribute.
	 * @return mqrcCommandMqsc attribute
	 */
	public int getMqrcCommandMqsc() {
		return mqrcCommandMqsc.getValue();
	}

	/**
	 * Setter for mqrcCommandMqsc attribute.
	 * @param mqrcCommandMqsc the new value of mqrcCommandMqsc
	 */
	public void setMqrcCommandMqsc(int mqrcCommandMqsc) {
		this.mqrcCommandMqsc.setValue(mqrcCommandMqsc);
	}
	/**
	 * Gets the reference for attribute mqrcCommandPcf.
	 * @return the mqrcCommandPcf attribute reference
	 */
	public ElementaryRangeReference getMqrcCommandPcfReference() {
		return mqrcCommandPcf.getReference();
	}

	/**
	 * Getter for mqrcCommandPcf attribute.
	 * @return mqrcCommandPcf attribute
	 */
	public int getMqrcCommandPcf() {
		return mqrcCommandPcf.getValue();
	}

	/**
	 * Setter for mqrcCommandPcf attribute.
	 * @param mqrcCommandPcf the new value of mqrcCommandPcf
	 */
	public void setMqrcCommandPcf(int mqrcCommandPcf) {
		this.mqrcCommandPcf.setValue(mqrcCommandPcf);
	}
	/**
	 * Gets the reference for attribute mqrcCfifError.
	 * @return the mqrcCfifError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfifErrorReference() {
		return mqrcCfifError.getReference();
	}

	/**
	 * Getter for mqrcCfifError attribute.
	 * @return mqrcCfifError attribute
	 */
	public int getMqrcCfifError() {
		return mqrcCfifError.getValue();
	}

	/**
	 * Setter for mqrcCfifError attribute.
	 * @param mqrcCfifError the new value of mqrcCfifError
	 */
	public void setMqrcCfifError(int mqrcCfifError) {
		this.mqrcCfifError.setValue(mqrcCfifError);
	}
	/**
	 * Gets the reference for attribute mqrcCfsfError.
	 * @return the mqrcCfsfError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfsfErrorReference() {
		return mqrcCfsfError.getReference();
	}

	/**
	 * Getter for mqrcCfsfError attribute.
	 * @return mqrcCfsfError attribute
	 */
	public int getMqrcCfsfError() {
		return mqrcCfsfError.getValue();
	}

	/**
	 * Setter for mqrcCfsfError attribute.
	 * @param mqrcCfsfError the new value of mqrcCfsfError
	 */
	public void setMqrcCfsfError(int mqrcCfsfError) {
		this.mqrcCfsfError.setValue(mqrcCfsfError);
	}
	/**
	 * Gets the reference for attribute mqrcCfgrError.
	 * @return the mqrcCfgrError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfgrErrorReference() {
		return mqrcCfgrError.getReference();
	}

	/**
	 * Getter for mqrcCfgrError attribute.
	 * @return mqrcCfgrError attribute
	 */
	public int getMqrcCfgrError() {
		return mqrcCfgrError.getValue();
	}

	/**
	 * Setter for mqrcCfgrError attribute.
	 * @param mqrcCfgrError the new value of mqrcCfgrError
	 */
	public void setMqrcCfgrError(int mqrcCfgrError) {
		this.mqrcCfgrError.setValue(mqrcCfgrError);
	}
	/**
	 * Gets the reference for attribute mqrcMsgNotAllowedInGroup.
	 * @return the mqrcMsgNotAllowedInGroup attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgNotAllowedInGroupReference() {
		return mqrcMsgNotAllowedInGroup.getReference();
	}

	/**
	 * Getter for mqrcMsgNotAllowedInGroup attribute.
	 * @return mqrcMsgNotAllowedInGroup attribute
	 */
	public int getMqrcMsgNotAllowedInGroup() {
		return mqrcMsgNotAllowedInGroup.getValue();
	}

	/**
	 * Setter for mqrcMsgNotAllowedInGroup attribute.
	 * @param mqrcMsgNotAllowedInGroup the new value of mqrcMsgNotAllowedInGroup
	 */
	public void setMqrcMsgNotAllowedInGroup(int mqrcMsgNotAllowedInGroup) {
		this.mqrcMsgNotAllowedInGroup.setValue(mqrcMsgNotAllowedInGroup);
	}
	/**
	 * Gets the reference for attribute mqrcFilterOperatorError.
	 * @return the mqrcFilterOperatorError attribute reference
	 */
	public ElementaryRangeReference getMqrcFilterOperatorErrorReference() {
		return mqrcFilterOperatorError.getReference();
	}

	/**
	 * Getter for mqrcFilterOperatorError attribute.
	 * @return mqrcFilterOperatorError attribute
	 */
	public int getMqrcFilterOperatorError() {
		return mqrcFilterOperatorError.getValue();
	}

	/**
	 * Setter for mqrcFilterOperatorError attribute.
	 * @param mqrcFilterOperatorError the new value of mqrcFilterOperatorError
	 */
	public void setMqrcFilterOperatorError(int mqrcFilterOperatorError) {
		this.mqrcFilterOperatorError.setValue(mqrcFilterOperatorError);
	}
	/**
	 * Gets the reference for attribute mqrcNestedSelectorError.
	 * @return the mqrcNestedSelectorError attribute reference
	 */
	public ElementaryRangeReference getMqrcNestedSelectorErrorReference() {
		return mqrcNestedSelectorError.getReference();
	}

	/**
	 * Getter for mqrcNestedSelectorError attribute.
	 * @return mqrcNestedSelectorError attribute
	 */
	public int getMqrcNestedSelectorError() {
		return mqrcNestedSelectorError.getValue();
	}

	/**
	 * Setter for mqrcNestedSelectorError attribute.
	 * @param mqrcNestedSelectorError the new value of mqrcNestedSelectorError
	 */
	public void setMqrcNestedSelectorError(int mqrcNestedSelectorError) {
		this.mqrcNestedSelectorError.setValue(mqrcNestedSelectorError);
	}
	/**
	 * Gets the reference for attribute mqrcEphError.
	 * @return the mqrcEphError attribute reference
	 */
	public ElementaryRangeReference getMqrcEphErrorReference() {
		return mqrcEphError.getReference();
	}

	/**
	 * Getter for mqrcEphError attribute.
	 * @return mqrcEphError attribute
	 */
	public int getMqrcEphError() {
		return mqrcEphError.getValue();
	}

	/**
	 * Setter for mqrcEphError attribute.
	 * @param mqrcEphError the new value of mqrcEphError
	 */
	public void setMqrcEphError(int mqrcEphError) {
		this.mqrcEphError.setValue(mqrcEphError);
	}
	/**
	 * Gets the reference for attribute mqrcRfhFormatError.
	 * @return the mqrcRfhFormatError attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhFormatErrorReference() {
		return mqrcRfhFormatError.getReference();
	}

	/**
	 * Getter for mqrcRfhFormatError attribute.
	 * @return mqrcRfhFormatError attribute
	 */
	public int getMqrcRfhFormatError() {
		return mqrcRfhFormatError.getValue();
	}

	/**
	 * Setter for mqrcRfhFormatError attribute.
	 * @param mqrcRfhFormatError the new value of mqrcRfhFormatError
	 */
	public void setMqrcRfhFormatError(int mqrcRfhFormatError) {
		this.mqrcRfhFormatError.setValue(mqrcRfhFormatError);
	}
	/**
	 * Gets the reference for attribute mqrcCfbfError.
	 * @return the mqrcCfbfError attribute reference
	 */
	public ElementaryRangeReference getMqrcCfbfErrorReference() {
		return mqrcCfbfError.getReference();
	}

	/**
	 * Getter for mqrcCfbfError attribute.
	 * @return mqrcCfbfError attribute
	 */
	public int getMqrcCfbfError() {
		return mqrcCfbfError.getValue();
	}

	/**
	 * Setter for mqrcCfbfError attribute.
	 * @param mqrcCfbfError the new value of mqrcCfbfError
	 */
	public void setMqrcCfbfError(int mqrcCfbfError) {
		this.mqrcCfbfError.setValue(mqrcCfbfError);
	}
	/**
	 * Gets the reference for attribute mqrcClientChannelConflict.
	 * @return the mqrcClientChannelConflict attribute reference
	 */
	public ElementaryRangeReference getMqrcClientChannelConflictReference() {
		return mqrcClientChannelConflict.getReference();
	}

	/**
	 * Getter for mqrcClientChannelConflict attribute.
	 * @return mqrcClientChannelConflict attribute
	 */
	public int getMqrcClientChannelConflict() {
		return mqrcClientChannelConflict.getValue();
	}

	/**
	 * Setter for mqrcClientChannelConflict attribute.
	 * @param mqrcClientChannelConflict the new value of mqrcClientChannelConflict
	 */
	public void setMqrcClientChannelConflict(int mqrcClientChannelConflict) {
		this.mqrcClientChannelConflict.setValue(mqrcClientChannelConflict);
	}
	/**
	 * Gets the reference for attribute mqrcSdError.
	 * @return the mqrcSdError attribute reference
	 */
	public ElementaryRangeReference getMqrcSdErrorReference() {
		return mqrcSdError.getReference();
	}

	/**
	 * Getter for mqrcSdError attribute.
	 * @return mqrcSdError attribute
	 */
	public int getMqrcSdError() {
		return mqrcSdError.getValue();
	}

	/**
	 * Setter for mqrcSdError attribute.
	 * @param mqrcSdError the new value of mqrcSdError
	 */
	public void setMqrcSdError(int mqrcSdError) {
		this.mqrcSdError.setValue(mqrcSdError);
	}
	/**
	 * Gets the reference for attribute mqrcTopicStringError.
	 * @return the mqrcTopicStringError attribute reference
	 */
	public ElementaryRangeReference getMqrcTopicStringErrorReference() {
		return mqrcTopicStringError.getReference();
	}

	/**
	 * Getter for mqrcTopicStringError attribute.
	 * @return mqrcTopicStringError attribute
	 */
	public int getMqrcTopicStringError() {
		return mqrcTopicStringError.getValue();
	}

	/**
	 * Setter for mqrcTopicStringError attribute.
	 * @param mqrcTopicStringError the new value of mqrcTopicStringError
	 */
	public void setMqrcTopicStringError(int mqrcTopicStringError) {
		this.mqrcTopicStringError.setValue(mqrcTopicStringError);
	}
	/**
	 * Gets the reference for attribute mqrcStsError.
	 * @return the mqrcStsError attribute reference
	 */
	public ElementaryRangeReference getMqrcStsErrorReference() {
		return mqrcStsError.getReference();
	}

	/**
	 * Getter for mqrcStsError attribute.
	 * @return mqrcStsError attribute
	 */
	public int getMqrcStsError() {
		return mqrcStsError.getValue();
	}

	/**
	 * Setter for mqrcStsError attribute.
	 * @param mqrcStsError the new value of mqrcStsError
	 */
	public void setMqrcStsError(int mqrcStsError) {
		this.mqrcStsError.setValue(mqrcStsError);
	}
	/**
	 * Gets the reference for attribute mqrcNoSubscription.
	 * @return the mqrcNoSubscription attribute reference
	 */
	public ElementaryRangeReference getMqrcNoSubscriptionReference() {
		return mqrcNoSubscription.getReference();
	}

	/**
	 * Getter for mqrcNoSubscription attribute.
	 * @return mqrcNoSubscription attribute
	 */
	public int getMqrcNoSubscription() {
		return mqrcNoSubscription.getValue();
	}

	/**
	 * Setter for mqrcNoSubscription attribute.
	 * @param mqrcNoSubscription the new value of mqrcNoSubscription
	 */
	public void setMqrcNoSubscription(int mqrcNoSubscription) {
		this.mqrcNoSubscription.setValue(mqrcNoSubscription);
	}
	/**
	 * Gets the reference for attribute mqrcSubscriptionInUse.
	 * @return the mqrcSubscriptionInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcSubscriptionInUseReference() {
		return mqrcSubscriptionInUse.getReference();
	}

	/**
	 * Getter for mqrcSubscriptionInUse attribute.
	 * @return mqrcSubscriptionInUse attribute
	 */
	public int getMqrcSubscriptionInUse() {
		return mqrcSubscriptionInUse.getValue();
	}

	/**
	 * Setter for mqrcSubscriptionInUse attribute.
	 * @param mqrcSubscriptionInUse the new value of mqrcSubscriptionInUse
	 */
	public void setMqrcSubscriptionInUse(int mqrcSubscriptionInUse) {
		this.mqrcSubscriptionInUse.setValue(mqrcSubscriptionInUse);
	}
	/**
	 * Gets the reference for attribute mqrcStatTypeError.
	 * @return the mqrcStatTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcStatTypeErrorReference() {
		return mqrcStatTypeError.getReference();
	}

	/**
	 * Getter for mqrcStatTypeError attribute.
	 * @return mqrcStatTypeError attribute
	 */
	public int getMqrcStatTypeError() {
		return mqrcStatTypeError.getValue();
	}

	/**
	 * Setter for mqrcStatTypeError attribute.
	 * @param mqrcStatTypeError the new value of mqrcStatTypeError
	 */
	public void setMqrcStatTypeError(int mqrcStatTypeError) {
		this.mqrcStatTypeError.setValue(mqrcStatTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcSubUserDataError.
	 * @return the mqrcSubUserDataError attribute reference
	 */
	public ElementaryRangeReference getMqrcSubUserDataErrorReference() {
		return mqrcSubUserDataError.getReference();
	}

	/**
	 * Getter for mqrcSubUserDataError attribute.
	 * @return mqrcSubUserDataError attribute
	 */
	public int getMqrcSubUserDataError() {
		return mqrcSubUserDataError.getValue();
	}

	/**
	 * Setter for mqrcSubUserDataError attribute.
	 * @param mqrcSubUserDataError the new value of mqrcSubUserDataError
	 */
	public void setMqrcSubUserDataError(int mqrcSubUserDataError) {
		this.mqrcSubUserDataError.setValue(mqrcSubUserDataError);
	}
	/**
	 * Gets the reference for attribute mqrcSubAlreadyExists.
	 * @return the mqrcSubAlreadyExists attribute reference
	 */
	public ElementaryRangeReference getMqrcSubAlreadyExistsReference() {
		return mqrcSubAlreadyExists.getReference();
	}

	/**
	 * Getter for mqrcSubAlreadyExists attribute.
	 * @return mqrcSubAlreadyExists attribute
	 */
	public int getMqrcSubAlreadyExists() {
		return mqrcSubAlreadyExists.getValue();
	}

	/**
	 * Setter for mqrcSubAlreadyExists attribute.
	 * @param mqrcSubAlreadyExists the new value of mqrcSubAlreadyExists
	 */
	public void setMqrcSubAlreadyExists(int mqrcSubAlreadyExists) {
		this.mqrcSubAlreadyExists.setValue(mqrcSubAlreadyExists);
	}
	/**
	 * Gets the reference for attribute mqrcIdentityMismatch.
	 * @return the mqrcIdentityMismatch attribute reference
	 */
	public ElementaryRangeReference getMqrcIdentityMismatchReference() {
		return mqrcIdentityMismatch.getReference();
	}

	/**
	 * Getter for mqrcIdentityMismatch attribute.
	 * @return mqrcIdentityMismatch attribute
	 */
	public int getMqrcIdentityMismatch() {
		return mqrcIdentityMismatch.getValue();
	}

	/**
	 * Setter for mqrcIdentityMismatch attribute.
	 * @param mqrcIdentityMismatch the new value of mqrcIdentityMismatch
	 */
	public void setMqrcIdentityMismatch(int mqrcIdentityMismatch) {
		this.mqrcIdentityMismatch.setValue(mqrcIdentityMismatch);
	}
	/**
	 * Gets the reference for attribute mqrcAlterSubError.
	 * @return the mqrcAlterSubError attribute reference
	 */
	public ElementaryRangeReference getMqrcAlterSubErrorReference() {
		return mqrcAlterSubError.getReference();
	}

	/**
	 * Getter for mqrcAlterSubError attribute.
	 * @return mqrcAlterSubError attribute
	 */
	public int getMqrcAlterSubError() {
		return mqrcAlterSubError.getValue();
	}

	/**
	 * Setter for mqrcAlterSubError attribute.
	 * @param mqrcAlterSubError the new value of mqrcAlterSubError
	 */
	public void setMqrcAlterSubError(int mqrcAlterSubError) {
		this.mqrcAlterSubError.setValue(mqrcAlterSubError);
	}
	/**
	 * Gets the reference for attribute mqrcDurabilityNotAllowed.
	 * @return the mqrcDurabilityNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcDurabilityNotAllowedReference() {
		return mqrcDurabilityNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcDurabilityNotAllowed attribute.
	 * @return mqrcDurabilityNotAllowed attribute
	 */
	public int getMqrcDurabilityNotAllowed() {
		return mqrcDurabilityNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcDurabilityNotAllowed attribute.
	 * @param mqrcDurabilityNotAllowed the new value of mqrcDurabilityNotAllowed
	 */
	public void setMqrcDurabilityNotAllowed(int mqrcDurabilityNotAllowed) {
		this.mqrcDurabilityNotAllowed.setValue(mqrcDurabilityNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcNoRetainedMsg.
	 * @return the mqrcNoRetainedMsg attribute reference
	 */
	public ElementaryRangeReference getMqrcNoRetainedMsgReference() {
		return mqrcNoRetainedMsg.getReference();
	}

	/**
	 * Getter for mqrcNoRetainedMsg attribute.
	 * @return mqrcNoRetainedMsg attribute
	 */
	public int getMqrcNoRetainedMsg() {
		return mqrcNoRetainedMsg.getValue();
	}

	/**
	 * Setter for mqrcNoRetainedMsg attribute.
	 * @param mqrcNoRetainedMsg the new value of mqrcNoRetainedMsg
	 */
	public void setMqrcNoRetainedMsg(int mqrcNoRetainedMsg) {
		this.mqrcNoRetainedMsg.setValue(mqrcNoRetainedMsg);
	}
	/**
	 * Gets the reference for attribute mqrcSroError.
	 * @return the mqrcSroError attribute reference
	 */
	public ElementaryRangeReference getMqrcSroErrorReference() {
		return mqrcSroError.getReference();
	}

	/**
	 * Getter for mqrcSroError attribute.
	 * @return mqrcSroError attribute
	 */
	public int getMqrcSroError() {
		return mqrcSroError.getValue();
	}

	/**
	 * Setter for mqrcSroError attribute.
	 * @param mqrcSroError the new value of mqrcSroError
	 */
	public void setMqrcSroError(int mqrcSroError) {
		this.mqrcSroError.setValue(mqrcSroError);
	}
	/**
	 * Gets the reference for attribute mqrcSubNameError.
	 * @return the mqrcSubNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcSubNameErrorReference() {
		return mqrcSubNameError.getReference();
	}

	/**
	 * Getter for mqrcSubNameError attribute.
	 * @return mqrcSubNameError attribute
	 */
	public int getMqrcSubNameError() {
		return mqrcSubNameError.getValue();
	}

	/**
	 * Setter for mqrcSubNameError attribute.
	 * @param mqrcSubNameError the new value of mqrcSubNameError
	 */
	public void setMqrcSubNameError(int mqrcSubNameError) {
		this.mqrcSubNameError.setValue(mqrcSubNameError);
	}
	/**
	 * Gets the reference for attribute mqrcObjectStringError.
	 * @return the mqrcObjectStringError attribute reference
	 */
	public ElementaryRangeReference getMqrcObjectStringErrorReference() {
		return mqrcObjectStringError.getReference();
	}

	/**
	 * Getter for mqrcObjectStringError attribute.
	 * @return mqrcObjectStringError attribute
	 */
	public int getMqrcObjectStringError() {
		return mqrcObjectStringError.getValue();
	}

	/**
	 * Setter for mqrcObjectStringError attribute.
	 * @param mqrcObjectStringError the new value of mqrcObjectStringError
	 */
	public void setMqrcObjectStringError(int mqrcObjectStringError) {
		this.mqrcObjectStringError.setValue(mqrcObjectStringError);
	}
	/**
	 * Gets the reference for attribute mqrcPropertyNameError.
	 * @return the mqrcPropertyNameError attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertyNameErrorReference() {
		return mqrcPropertyNameError.getReference();
	}

	/**
	 * Getter for mqrcPropertyNameError attribute.
	 * @return mqrcPropertyNameError attribute
	 */
	public int getMqrcPropertyNameError() {
		return mqrcPropertyNameError.getValue();
	}

	/**
	 * Setter for mqrcPropertyNameError attribute.
	 * @param mqrcPropertyNameError the new value of mqrcPropertyNameError
	 */
	public void setMqrcPropertyNameError(int mqrcPropertyNameError) {
		this.mqrcPropertyNameError.setValue(mqrcPropertyNameError);
	}
	/**
	 * Gets the reference for attribute mqrcSegmentationNotAllowed.
	 * @return the mqrcSegmentationNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcSegmentationNotAllowedReference() {
		return mqrcSegmentationNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcSegmentationNotAllowed attribute.
	 * @return mqrcSegmentationNotAllowed attribute
	 */
	public int getMqrcSegmentationNotAllowed() {
		return mqrcSegmentationNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcSegmentationNotAllowed attribute.
	 * @param mqrcSegmentationNotAllowed the new value of mqrcSegmentationNotAllowed
	 */
	public void setMqrcSegmentationNotAllowed(int mqrcSegmentationNotAllowed) {
		this.mqrcSegmentationNotAllowed.setValue(mqrcSegmentationNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcCbdError.
	 * @return the mqrcCbdError attribute reference
	 */
	public ElementaryRangeReference getMqrcCbdErrorReference() {
		return mqrcCbdError.getReference();
	}

	/**
	 * Getter for mqrcCbdError attribute.
	 * @return mqrcCbdError attribute
	 */
	public int getMqrcCbdError() {
		return mqrcCbdError.getValue();
	}

	/**
	 * Setter for mqrcCbdError attribute.
	 * @param mqrcCbdError the new value of mqrcCbdError
	 */
	public void setMqrcCbdError(int mqrcCbdError) {
		this.mqrcCbdError.setValue(mqrcCbdError);
	}
	/**
	 * Gets the reference for attribute mqrcCtloError.
	 * @return the mqrcCtloError attribute reference
	 */
	public ElementaryRangeReference getMqrcCtloErrorReference() {
		return mqrcCtloError.getReference();
	}

	/**
	 * Getter for mqrcCtloError attribute.
	 * @return mqrcCtloError attribute
	 */
	public int getMqrcCtloError() {
		return mqrcCtloError.getValue();
	}

	/**
	 * Setter for mqrcCtloError attribute.
	 * @param mqrcCtloError the new value of mqrcCtloError
	 */
	public void setMqrcCtloError(int mqrcCtloError) {
		this.mqrcCtloError.setValue(mqrcCtloError);
	}
	/**
	 * Gets the reference for attribute mqrcNoCallbacksActive.
	 * @return the mqrcNoCallbacksActive attribute reference
	 */
	public ElementaryRangeReference getMqrcNoCallbacksActiveReference() {
		return mqrcNoCallbacksActive.getReference();
	}

	/**
	 * Getter for mqrcNoCallbacksActive attribute.
	 * @return mqrcNoCallbacksActive attribute
	 */
	public int getMqrcNoCallbacksActive() {
		return mqrcNoCallbacksActive.getValue();
	}

	/**
	 * Setter for mqrcNoCallbacksActive attribute.
	 * @param mqrcNoCallbacksActive the new value of mqrcNoCallbacksActive
	 */
	public void setMqrcNoCallbacksActive(int mqrcNoCallbacksActive) {
		this.mqrcNoCallbacksActive.setValue(mqrcNoCallbacksActive);
	}
	/**
	 * Gets the reference for attribute mqrcCallbackNotRegistered.
	 * @return the mqrcCallbackNotRegistered attribute reference
	 */
	public ElementaryRangeReference getMqrcCallbackNotRegisteredReference() {
		return mqrcCallbackNotRegistered.getReference();
	}

	/**
	 * Getter for mqrcCallbackNotRegistered attribute.
	 * @return mqrcCallbackNotRegistered attribute
	 */
	public int getMqrcCallbackNotRegistered() {
		return mqrcCallbackNotRegistered.getValue();
	}

	/**
	 * Setter for mqrcCallbackNotRegistered attribute.
	 * @param mqrcCallbackNotRegistered the new value of mqrcCallbackNotRegistered
	 */
	public void setMqrcCallbackNotRegistered(int mqrcCallbackNotRegistered) {
		this.mqrcCallbackNotRegistered.setValue(mqrcCallbackNotRegistered);
	}
	/**
	 * Gets the reference for attribute mqrcOptionsChanged.
	 * @return the mqrcOptionsChanged attribute reference
	 */
	public ElementaryRangeReference getMqrcOptionsChangedReference() {
		return mqrcOptionsChanged.getReference();
	}

	/**
	 * Getter for mqrcOptionsChanged attribute.
	 * @return mqrcOptionsChanged attribute
	 */
	public int getMqrcOptionsChanged() {
		return mqrcOptionsChanged.getValue();
	}

	/**
	 * Setter for mqrcOptionsChanged attribute.
	 * @param mqrcOptionsChanged the new value of mqrcOptionsChanged
	 */
	public void setMqrcOptionsChanged(int mqrcOptionsChanged) {
		this.mqrcOptionsChanged.setValue(mqrcOptionsChanged);
	}
	/**
	 * Gets the reference for attribute mqrcReadAheadMsgs.
	 * @return the mqrcReadAheadMsgs attribute reference
	 */
	public ElementaryRangeReference getMqrcReadAheadMsgsReference() {
		return mqrcReadAheadMsgs.getReference();
	}

	/**
	 * Getter for mqrcReadAheadMsgs attribute.
	 * @return mqrcReadAheadMsgs attribute
	 */
	public int getMqrcReadAheadMsgs() {
		return mqrcReadAheadMsgs.getValue();
	}

	/**
	 * Setter for mqrcReadAheadMsgs attribute.
	 * @param mqrcReadAheadMsgs the new value of mqrcReadAheadMsgs
	 */
	public void setMqrcReadAheadMsgs(int mqrcReadAheadMsgs) {
		this.mqrcReadAheadMsgs.setValue(mqrcReadAheadMsgs);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorSyntaxError.
	 * @return the mqrcSelectorSyntaxError attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorSyntaxErrorReference() {
		return mqrcSelectorSyntaxError.getReference();
	}

	/**
	 * Getter for mqrcSelectorSyntaxError attribute.
	 * @return mqrcSelectorSyntaxError attribute
	 */
	public int getMqrcSelectorSyntaxError() {
		return mqrcSelectorSyntaxError.getValue();
	}

	/**
	 * Setter for mqrcSelectorSyntaxError attribute.
	 * @param mqrcSelectorSyntaxError the new value of mqrcSelectorSyntaxError
	 */
	public void setMqrcSelectorSyntaxError(int mqrcSelectorSyntaxError) {
		this.mqrcSelectorSyntaxError.setValue(mqrcSelectorSyntaxError);
	}
	/**
	 * Gets the reference for attribute mqrcHmsgError.
	 * @return the mqrcHmsgError attribute reference
	 */
	public ElementaryRangeReference getMqrcHmsgErrorReference() {
		return mqrcHmsgError.getReference();
	}

	/**
	 * Getter for mqrcHmsgError attribute.
	 * @return mqrcHmsgError attribute
	 */
	public int getMqrcHmsgError() {
		return mqrcHmsgError.getValue();
	}

	/**
	 * Setter for mqrcHmsgError attribute.
	 * @param mqrcHmsgError the new value of mqrcHmsgError
	 */
	public void setMqrcHmsgError(int mqrcHmsgError) {
		this.mqrcHmsgError.setValue(mqrcHmsgError);
	}
	/**
	 * Gets the reference for attribute mqrcCmhoError.
	 * @return the mqrcCmhoError attribute reference
	 */
	public ElementaryRangeReference getMqrcCmhoErrorReference() {
		return mqrcCmhoError.getReference();
	}

	/**
	 * Getter for mqrcCmhoError attribute.
	 * @return mqrcCmhoError attribute
	 */
	public int getMqrcCmhoError() {
		return mqrcCmhoError.getValue();
	}

	/**
	 * Setter for mqrcCmhoError attribute.
	 * @param mqrcCmhoError the new value of mqrcCmhoError
	 */
	public void setMqrcCmhoError(int mqrcCmhoError) {
		this.mqrcCmhoError.setValue(mqrcCmhoError);
	}
	/**
	 * Gets the reference for attribute mqrcDmhoError.
	 * @return the mqrcDmhoError attribute reference
	 */
	public ElementaryRangeReference getMqrcDmhoErrorReference() {
		return mqrcDmhoError.getReference();
	}

	/**
	 * Getter for mqrcDmhoError attribute.
	 * @return mqrcDmhoError attribute
	 */
	public int getMqrcDmhoError() {
		return mqrcDmhoError.getValue();
	}

	/**
	 * Setter for mqrcDmhoError attribute.
	 * @param mqrcDmhoError the new value of mqrcDmhoError
	 */
	public void setMqrcDmhoError(int mqrcDmhoError) {
		this.mqrcDmhoError.setValue(mqrcDmhoError);
	}
	/**
	 * Gets the reference for attribute mqrcSmpoError.
	 * @return the mqrcSmpoError attribute reference
	 */
	public ElementaryRangeReference getMqrcSmpoErrorReference() {
		return mqrcSmpoError.getReference();
	}

	/**
	 * Getter for mqrcSmpoError attribute.
	 * @return mqrcSmpoError attribute
	 */
	public int getMqrcSmpoError() {
		return mqrcSmpoError.getValue();
	}

	/**
	 * Setter for mqrcSmpoError attribute.
	 * @param mqrcSmpoError the new value of mqrcSmpoError
	 */
	public void setMqrcSmpoError(int mqrcSmpoError) {
		this.mqrcSmpoError.setValue(mqrcSmpoError);
	}
	/**
	 * Gets the reference for attribute mqrcImpoError.
	 * @return the mqrcImpoError attribute reference
	 */
	public ElementaryRangeReference getMqrcImpoErrorReference() {
		return mqrcImpoError.getReference();
	}

	/**
	 * Getter for mqrcImpoError attribute.
	 * @return mqrcImpoError attribute
	 */
	public int getMqrcImpoError() {
		return mqrcImpoError.getValue();
	}

	/**
	 * Setter for mqrcImpoError attribute.
	 * @param mqrcImpoError the new value of mqrcImpoError
	 */
	public void setMqrcImpoError(int mqrcImpoError) {
		this.mqrcImpoError.setValue(mqrcImpoError);
	}
	/**
	 * Gets the reference for attribute mqrcPropertyNameTooBig.
	 * @return the mqrcPropertyNameTooBig attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertyNameTooBigReference() {
		return mqrcPropertyNameTooBig.getReference();
	}

	/**
	 * Getter for mqrcPropertyNameTooBig attribute.
	 * @return mqrcPropertyNameTooBig attribute
	 */
	public int getMqrcPropertyNameTooBig() {
		return mqrcPropertyNameTooBig.getValue();
	}

	/**
	 * Setter for mqrcPropertyNameTooBig attribute.
	 * @param mqrcPropertyNameTooBig the new value of mqrcPropertyNameTooBig
	 */
	public void setMqrcPropertyNameTooBig(int mqrcPropertyNameTooBig) {
		this.mqrcPropertyNameTooBig.setValue(mqrcPropertyNameTooBig);
	}
	/**
	 * Gets the reference for attribute mqrcPropValueNotConverted.
	 * @return the mqrcPropValueNotConverted attribute reference
	 */
	public ElementaryRangeReference getMqrcPropValueNotConvertedReference() {
		return mqrcPropValueNotConverted.getReference();
	}

	/**
	 * Getter for mqrcPropValueNotConverted attribute.
	 * @return mqrcPropValueNotConverted attribute
	 */
	public int getMqrcPropValueNotConverted() {
		return mqrcPropValueNotConverted.getValue();
	}

	/**
	 * Setter for mqrcPropValueNotConverted attribute.
	 * @param mqrcPropValueNotConverted the new value of mqrcPropValueNotConverted
	 */
	public void setMqrcPropValueNotConverted(int mqrcPropValueNotConverted) {
		this.mqrcPropValueNotConverted.setValue(mqrcPropValueNotConverted);
	}
	/**
	 * Gets the reference for attribute mqrcPropTypeNotSupported.
	 * @return the mqrcPropTypeNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcPropTypeNotSupportedReference() {
		return mqrcPropTypeNotSupported.getReference();
	}

	/**
	 * Getter for mqrcPropTypeNotSupported attribute.
	 * @return mqrcPropTypeNotSupported attribute
	 */
	public int getMqrcPropTypeNotSupported() {
		return mqrcPropTypeNotSupported.getValue();
	}

	/**
	 * Setter for mqrcPropTypeNotSupported attribute.
	 * @param mqrcPropTypeNotSupported the new value of mqrcPropTypeNotSupported
	 */
	public void setMqrcPropTypeNotSupported(int mqrcPropTypeNotSupported) {
		this.mqrcPropTypeNotSupported.setValue(mqrcPropTypeNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcPropertyValueTooBig.
	 * @return the mqrcPropertyValueTooBig attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertyValueTooBigReference() {
		return mqrcPropertyValueTooBig.getReference();
	}

	/**
	 * Getter for mqrcPropertyValueTooBig attribute.
	 * @return mqrcPropertyValueTooBig attribute
	 */
	public int getMqrcPropertyValueTooBig() {
		return mqrcPropertyValueTooBig.getValue();
	}

	/**
	 * Setter for mqrcPropertyValueTooBig attribute.
	 * @param mqrcPropertyValueTooBig the new value of mqrcPropertyValueTooBig
	 */
	public void setMqrcPropertyValueTooBig(int mqrcPropertyValueTooBig) {
		this.mqrcPropertyValueTooBig.setValue(mqrcPropertyValueTooBig);
	}
	/**
	 * Gets the reference for attribute mqrcPropConvNotSupported.
	 * @return the mqrcPropConvNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcPropConvNotSupportedReference() {
		return mqrcPropConvNotSupported.getReference();
	}

	/**
	 * Getter for mqrcPropConvNotSupported attribute.
	 * @return mqrcPropConvNotSupported attribute
	 */
	public int getMqrcPropConvNotSupported() {
		return mqrcPropConvNotSupported.getValue();
	}

	/**
	 * Setter for mqrcPropConvNotSupported attribute.
	 * @param mqrcPropConvNotSupported the new value of mqrcPropConvNotSupported
	 */
	public void setMqrcPropConvNotSupported(int mqrcPropConvNotSupported) {
		this.mqrcPropConvNotSupported.setValue(mqrcPropConvNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcPropertyNotAvailable.
	 * @return the mqrcPropertyNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertyNotAvailableReference() {
		return mqrcPropertyNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcPropertyNotAvailable attribute.
	 * @return mqrcPropertyNotAvailable attribute
	 */
	public int getMqrcPropertyNotAvailable() {
		return mqrcPropertyNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcPropertyNotAvailable attribute.
	 * @param mqrcPropertyNotAvailable the new value of mqrcPropertyNotAvailable
	 */
	public void setMqrcPropertyNotAvailable(int mqrcPropertyNotAvailable) {
		this.mqrcPropertyNotAvailable.setValue(mqrcPropertyNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcPropNumberFormatError.
	 * @return the mqrcPropNumberFormatError attribute reference
	 */
	public ElementaryRangeReference getMqrcPropNumberFormatErrorReference() {
		return mqrcPropNumberFormatError.getReference();
	}

	/**
	 * Getter for mqrcPropNumberFormatError attribute.
	 * @return mqrcPropNumberFormatError attribute
	 */
	public int getMqrcPropNumberFormatError() {
		return mqrcPropNumberFormatError.getValue();
	}

	/**
	 * Setter for mqrcPropNumberFormatError attribute.
	 * @param mqrcPropNumberFormatError the new value of mqrcPropNumberFormatError
	 */
	public void setMqrcPropNumberFormatError(int mqrcPropNumberFormatError) {
		this.mqrcPropNumberFormatError.setValue(mqrcPropNumberFormatError);
	}
	/**
	 * Gets the reference for attribute mqrcPropertyTypeError.
	 * @return the mqrcPropertyTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertyTypeErrorReference() {
		return mqrcPropertyTypeError.getReference();
	}

	/**
	 * Getter for mqrcPropertyTypeError attribute.
	 * @return mqrcPropertyTypeError attribute
	 */
	public int getMqrcPropertyTypeError() {
		return mqrcPropertyTypeError.getValue();
	}

	/**
	 * Setter for mqrcPropertyTypeError attribute.
	 * @param mqrcPropertyTypeError the new value of mqrcPropertyTypeError
	 */
	public void setMqrcPropertyTypeError(int mqrcPropertyTypeError) {
		this.mqrcPropertyTypeError.setValue(mqrcPropertyTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcPropertiesTooBig.
	 * @return the mqrcPropertiesTooBig attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertiesTooBigReference() {
		return mqrcPropertiesTooBig.getReference();
	}

	/**
	 * Getter for mqrcPropertiesTooBig attribute.
	 * @return mqrcPropertiesTooBig attribute
	 */
	public int getMqrcPropertiesTooBig() {
		return mqrcPropertiesTooBig.getValue();
	}

	/**
	 * Setter for mqrcPropertiesTooBig attribute.
	 * @param mqrcPropertiesTooBig the new value of mqrcPropertiesTooBig
	 */
	public void setMqrcPropertiesTooBig(int mqrcPropertiesTooBig) {
		this.mqrcPropertiesTooBig.setValue(mqrcPropertiesTooBig);
	}
	/**
	 * Gets the reference for attribute mqrcPutNotRetained.
	 * @return the mqrcPutNotRetained attribute reference
	 */
	public ElementaryRangeReference getMqrcPutNotRetainedReference() {
		return mqrcPutNotRetained.getReference();
	}

	/**
	 * Getter for mqrcPutNotRetained attribute.
	 * @return mqrcPutNotRetained attribute
	 */
	public int getMqrcPutNotRetained() {
		return mqrcPutNotRetained.getValue();
	}

	/**
	 * Setter for mqrcPutNotRetained attribute.
	 * @param mqrcPutNotRetained the new value of mqrcPutNotRetained
	 */
	public void setMqrcPutNotRetained(int mqrcPutNotRetained) {
		this.mqrcPutNotRetained.setValue(mqrcPutNotRetained);
	}
	/**
	 * Gets the reference for attribute mqrcAliasTargtypeChanged.
	 * @return the mqrcAliasTargtypeChanged attribute reference
	 */
	public ElementaryRangeReference getMqrcAliasTargtypeChangedReference() {
		return mqrcAliasTargtypeChanged.getReference();
	}

	/**
	 * Getter for mqrcAliasTargtypeChanged attribute.
	 * @return mqrcAliasTargtypeChanged attribute
	 */
	public int getMqrcAliasTargtypeChanged() {
		return mqrcAliasTargtypeChanged.getValue();
	}

	/**
	 * Setter for mqrcAliasTargtypeChanged attribute.
	 * @param mqrcAliasTargtypeChanged the new value of mqrcAliasTargtypeChanged
	 */
	public void setMqrcAliasTargtypeChanged(int mqrcAliasTargtypeChanged) {
		this.mqrcAliasTargtypeChanged.setValue(mqrcAliasTargtypeChanged);
	}
	/**
	 * Gets the reference for attribute mqrcDmpoError.
	 * @return the mqrcDmpoError attribute reference
	 */
	public ElementaryRangeReference getMqrcDmpoErrorReference() {
		return mqrcDmpoError.getReference();
	}

	/**
	 * Getter for mqrcDmpoError attribute.
	 * @return mqrcDmpoError attribute
	 */
	public int getMqrcDmpoError() {
		return mqrcDmpoError.getValue();
	}

	/**
	 * Setter for mqrcDmpoError attribute.
	 * @param mqrcDmpoError the new value of mqrcDmpoError
	 */
	public void setMqrcDmpoError(int mqrcDmpoError) {
		this.mqrcDmpoError.setValue(mqrcDmpoError);
	}
	/**
	 * Gets the reference for attribute mqrcPdError.
	 * @return the mqrcPdError attribute reference
	 */
	public ElementaryRangeReference getMqrcPdErrorReference() {
		return mqrcPdError.getReference();
	}

	/**
	 * Getter for mqrcPdError attribute.
	 * @return mqrcPdError attribute
	 */
	public int getMqrcPdError() {
		return mqrcPdError.getValue();
	}

	/**
	 * Setter for mqrcPdError attribute.
	 * @param mqrcPdError the new value of mqrcPdError
	 */
	public void setMqrcPdError(int mqrcPdError) {
		this.mqrcPdError.setValue(mqrcPdError);
	}
	/**
	 * Gets the reference for attribute mqrcCallbackTypeError.
	 * @return the mqrcCallbackTypeError attribute reference
	 */
	public ElementaryRangeReference getMqrcCallbackTypeErrorReference() {
		return mqrcCallbackTypeError.getReference();
	}

	/**
	 * Getter for mqrcCallbackTypeError attribute.
	 * @return mqrcCallbackTypeError attribute
	 */
	public int getMqrcCallbackTypeError() {
		return mqrcCallbackTypeError.getValue();
	}

	/**
	 * Setter for mqrcCallbackTypeError attribute.
	 * @param mqrcCallbackTypeError the new value of mqrcCallbackTypeError
	 */
	public void setMqrcCallbackTypeError(int mqrcCallbackTypeError) {
		this.mqrcCallbackTypeError.setValue(mqrcCallbackTypeError);
	}
	/**
	 * Gets the reference for attribute mqrcCbdOptionsError.
	 * @return the mqrcCbdOptionsError attribute reference
	 */
	public ElementaryRangeReference getMqrcCbdOptionsErrorReference() {
		return mqrcCbdOptionsError.getReference();
	}

	/**
	 * Getter for mqrcCbdOptionsError attribute.
	 * @return mqrcCbdOptionsError attribute
	 */
	public int getMqrcCbdOptionsError() {
		return mqrcCbdOptionsError.getValue();
	}

	/**
	 * Setter for mqrcCbdOptionsError attribute.
	 * @param mqrcCbdOptionsError the new value of mqrcCbdOptionsError
	 */
	public void setMqrcCbdOptionsError(int mqrcCbdOptionsError) {
		this.mqrcCbdOptionsError.setValue(mqrcCbdOptionsError);
	}
	/**
	 * Gets the reference for attribute mqrcMaxMsgLengthError.
	 * @return the mqrcMaxMsgLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcMaxMsgLengthErrorReference() {
		return mqrcMaxMsgLengthError.getReference();
	}

	/**
	 * Getter for mqrcMaxMsgLengthError attribute.
	 * @return mqrcMaxMsgLengthError attribute
	 */
	public int getMqrcMaxMsgLengthError() {
		return mqrcMaxMsgLengthError.getValue();
	}

	/**
	 * Setter for mqrcMaxMsgLengthError attribute.
	 * @param mqrcMaxMsgLengthError the new value of mqrcMaxMsgLengthError
	 */
	public void setMqrcMaxMsgLengthError(int mqrcMaxMsgLengthError) {
		this.mqrcMaxMsgLengthError.setValue(mqrcMaxMsgLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcCallbackRoutineError.
	 * @return the mqrcCallbackRoutineError attribute reference
	 */
	public ElementaryRangeReference getMqrcCallbackRoutineErrorReference() {
		return mqrcCallbackRoutineError.getReference();
	}

	/**
	 * Getter for mqrcCallbackRoutineError attribute.
	 * @return mqrcCallbackRoutineError attribute
	 */
	public int getMqrcCallbackRoutineError() {
		return mqrcCallbackRoutineError.getValue();
	}

	/**
	 * Setter for mqrcCallbackRoutineError attribute.
	 * @param mqrcCallbackRoutineError the new value of mqrcCallbackRoutineError
	 */
	public void setMqrcCallbackRoutineError(int mqrcCallbackRoutineError) {
		this.mqrcCallbackRoutineError.setValue(mqrcCallbackRoutineError);
	}
	/**
	 * Gets the reference for attribute mqrcCallbackLinkError.
	 * @return the mqrcCallbackLinkError attribute reference
	 */
	public ElementaryRangeReference getMqrcCallbackLinkErrorReference() {
		return mqrcCallbackLinkError.getReference();
	}

	/**
	 * Getter for mqrcCallbackLinkError attribute.
	 * @return mqrcCallbackLinkError attribute
	 */
	public int getMqrcCallbackLinkError() {
		return mqrcCallbackLinkError.getValue();
	}

	/**
	 * Setter for mqrcCallbackLinkError attribute.
	 * @param mqrcCallbackLinkError the new value of mqrcCallbackLinkError
	 */
	public void setMqrcCallbackLinkError(int mqrcCallbackLinkError) {
		this.mqrcCallbackLinkError.setValue(mqrcCallbackLinkError);
	}
	/**
	 * Gets the reference for attribute mqrcOperationError.
	 * @return the mqrcOperationError attribute reference
	 */
	public ElementaryRangeReference getMqrcOperationErrorReference() {
		return mqrcOperationError.getReference();
	}

	/**
	 * Getter for mqrcOperationError attribute.
	 * @return mqrcOperationError attribute
	 */
	public int getMqrcOperationError() {
		return mqrcOperationError.getValue();
	}

	/**
	 * Setter for mqrcOperationError attribute.
	 * @param mqrcOperationError the new value of mqrcOperationError
	 */
	public void setMqrcOperationError(int mqrcOperationError) {
		this.mqrcOperationError.setValue(mqrcOperationError);
	}
	/**
	 * Gets the reference for attribute mqrcBmhoError.
	 * @return the mqrcBmhoError attribute reference
	 */
	public ElementaryRangeReference getMqrcBmhoErrorReference() {
		return mqrcBmhoError.getReference();
	}

	/**
	 * Getter for mqrcBmhoError attribute.
	 * @return mqrcBmhoError attribute
	 */
	public int getMqrcBmhoError() {
		return mqrcBmhoError.getValue();
	}

	/**
	 * Setter for mqrcBmhoError attribute.
	 * @param mqrcBmhoError the new value of mqrcBmhoError
	 */
	public void setMqrcBmhoError(int mqrcBmhoError) {
		this.mqrcBmhoError.setValue(mqrcBmhoError);
	}
	/**
	 * Gets the reference for attribute mqrcUnsupportedProperty.
	 * @return the mqrcUnsupportedProperty attribute reference
	 */
	public ElementaryRangeReference getMqrcUnsupportedPropertyReference() {
		return mqrcUnsupportedProperty.getReference();
	}

	/**
	 * Getter for mqrcUnsupportedProperty attribute.
	 * @return mqrcUnsupportedProperty attribute
	 */
	public int getMqrcUnsupportedProperty() {
		return mqrcUnsupportedProperty.getValue();
	}

	/**
	 * Setter for mqrcUnsupportedProperty attribute.
	 * @param mqrcUnsupportedProperty the new value of mqrcUnsupportedProperty
	 */
	public void setMqrcUnsupportedProperty(int mqrcUnsupportedProperty) {
		this.mqrcUnsupportedProperty.setValue(mqrcUnsupportedProperty);
	}
	/**
	 * Gets the reference for attribute mqrcPropNameNotConverted.
	 * @return the mqrcPropNameNotConverted attribute reference
	 */
	public ElementaryRangeReference getMqrcPropNameNotConvertedReference() {
		return mqrcPropNameNotConverted.getReference();
	}

	/**
	 * Getter for mqrcPropNameNotConverted attribute.
	 * @return mqrcPropNameNotConverted attribute
	 */
	public int getMqrcPropNameNotConverted() {
		return mqrcPropNameNotConverted.getValue();
	}

	/**
	 * Setter for mqrcPropNameNotConverted attribute.
	 * @param mqrcPropNameNotConverted the new value of mqrcPropNameNotConverted
	 */
	public void setMqrcPropNameNotConverted(int mqrcPropNameNotConverted) {
		this.mqrcPropNameNotConverted.setValue(mqrcPropNameNotConverted);
	}
	/**
	 * Gets the reference for attribute mqrcGetEnabled.
	 * @return the mqrcGetEnabled attribute reference
	 */
	public ElementaryRangeReference getMqrcGetEnabledReference() {
		return mqrcGetEnabled.getReference();
	}

	/**
	 * Getter for mqrcGetEnabled attribute.
	 * @return mqrcGetEnabled attribute
	 */
	public int getMqrcGetEnabled() {
		return mqrcGetEnabled.getValue();
	}

	/**
	 * Setter for mqrcGetEnabled attribute.
	 * @param mqrcGetEnabled the new value of mqrcGetEnabled
	 */
	public void setMqrcGetEnabled(int mqrcGetEnabled) {
		this.mqrcGetEnabled.setValue(mqrcGetEnabled);
	}
	/**
	 * Gets the reference for attribute mqrcModuleNotFound.
	 * @return the mqrcModuleNotFound attribute reference
	 */
	public ElementaryRangeReference getMqrcModuleNotFoundReference() {
		return mqrcModuleNotFound.getReference();
	}

	/**
	 * Getter for mqrcModuleNotFound attribute.
	 * @return mqrcModuleNotFound attribute
	 */
	public int getMqrcModuleNotFound() {
		return mqrcModuleNotFound.getValue();
	}

	/**
	 * Setter for mqrcModuleNotFound attribute.
	 * @param mqrcModuleNotFound the new value of mqrcModuleNotFound
	 */
	public void setMqrcModuleNotFound(int mqrcModuleNotFound) {
		this.mqrcModuleNotFound.setValue(mqrcModuleNotFound);
	}
	/**
	 * Gets the reference for attribute mqrcModuleInvalid.
	 * @return the mqrcModuleInvalid attribute reference
	 */
	public ElementaryRangeReference getMqrcModuleInvalidReference() {
		return mqrcModuleInvalid.getReference();
	}

	/**
	 * Getter for mqrcModuleInvalid attribute.
	 * @return mqrcModuleInvalid attribute
	 */
	public int getMqrcModuleInvalid() {
		return mqrcModuleInvalid.getValue();
	}

	/**
	 * Setter for mqrcModuleInvalid attribute.
	 * @param mqrcModuleInvalid the new value of mqrcModuleInvalid
	 */
	public void setMqrcModuleInvalid(int mqrcModuleInvalid) {
		this.mqrcModuleInvalid.setValue(mqrcModuleInvalid);
	}
	/**
	 * Gets the reference for attribute mqrcModuleEntryNotFound.
	 * @return the mqrcModuleEntryNotFound attribute reference
	 */
	public ElementaryRangeReference getMqrcModuleEntryNotFoundReference() {
		return mqrcModuleEntryNotFound.getReference();
	}

	/**
	 * Getter for mqrcModuleEntryNotFound attribute.
	 * @return mqrcModuleEntryNotFound attribute
	 */
	public int getMqrcModuleEntryNotFound() {
		return mqrcModuleEntryNotFound.getValue();
	}

	/**
	 * Setter for mqrcModuleEntryNotFound attribute.
	 * @param mqrcModuleEntryNotFound the new value of mqrcModuleEntryNotFound
	 */
	public void setMqrcModuleEntryNotFound(int mqrcModuleEntryNotFound) {
		this.mqrcModuleEntryNotFound.setValue(mqrcModuleEntryNotFound);
	}
	/**
	 * Gets the reference for attribute mqrcMixedContentNotAllowed.
	 * @return the mqrcMixedContentNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcMixedContentNotAllowedReference() {
		return mqrcMixedContentNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcMixedContentNotAllowed attribute.
	 * @return mqrcMixedContentNotAllowed attribute
	 */
	public int getMqrcMixedContentNotAllowed() {
		return mqrcMixedContentNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcMixedContentNotAllowed attribute.
	 * @param mqrcMixedContentNotAllowed the new value of mqrcMixedContentNotAllowed
	 */
	public void setMqrcMixedContentNotAllowed(int mqrcMixedContentNotAllowed) {
		this.mqrcMixedContentNotAllowed.setValue(mqrcMixedContentNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcMsgHandleInUse.
	 * @return the mqrcMsgHandleInUse attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgHandleInUseReference() {
		return mqrcMsgHandleInUse.getReference();
	}

	/**
	 * Getter for mqrcMsgHandleInUse attribute.
	 * @return mqrcMsgHandleInUse attribute
	 */
	public int getMqrcMsgHandleInUse() {
		return mqrcMsgHandleInUse.getValue();
	}

	/**
	 * Setter for mqrcMsgHandleInUse attribute.
	 * @param mqrcMsgHandleInUse the new value of mqrcMsgHandleInUse
	 */
	public void setMqrcMsgHandleInUse(int mqrcMsgHandleInUse) {
		this.mqrcMsgHandleInUse.setValue(mqrcMsgHandleInUse);
	}
	/**
	 * Gets the reference for attribute mqrcHconnAsyncActive.
	 * @return the mqrcHconnAsyncActive attribute reference
	 */
	public ElementaryRangeReference getMqrcHconnAsyncActiveReference() {
		return mqrcHconnAsyncActive.getReference();
	}

	/**
	 * Getter for mqrcHconnAsyncActive attribute.
	 * @return mqrcHconnAsyncActive attribute
	 */
	public int getMqrcHconnAsyncActive() {
		return mqrcHconnAsyncActive.getValue();
	}

	/**
	 * Setter for mqrcHconnAsyncActive attribute.
	 * @param mqrcHconnAsyncActive the new value of mqrcHconnAsyncActive
	 */
	public void setMqrcHconnAsyncActive(int mqrcHconnAsyncActive) {
		this.mqrcHconnAsyncActive.setValue(mqrcHconnAsyncActive);
	}
	/**
	 * Gets the reference for attribute mqrcMhboError.
	 * @return the mqrcMhboError attribute reference
	 */
	public ElementaryRangeReference getMqrcMhboErrorReference() {
		return mqrcMhboError.getReference();
	}

	/**
	 * Getter for mqrcMhboError attribute.
	 * @return mqrcMhboError attribute
	 */
	public int getMqrcMhboError() {
		return mqrcMhboError.getValue();
	}

	/**
	 * Setter for mqrcMhboError attribute.
	 * @param mqrcMhboError the new value of mqrcMhboError
	 */
	public void setMqrcMhboError(int mqrcMhboError) {
		this.mqrcMhboError.setValue(mqrcMhboError);
	}
	/**
	 * Gets the reference for attribute mqrcPublicationFailure.
	 * @return the mqrcPublicationFailure attribute reference
	 */
	public ElementaryRangeReference getMqrcPublicationFailureReference() {
		return mqrcPublicationFailure.getReference();
	}

	/**
	 * Getter for mqrcPublicationFailure attribute.
	 * @return mqrcPublicationFailure attribute
	 */
	public int getMqrcPublicationFailure() {
		return mqrcPublicationFailure.getValue();
	}

	/**
	 * Setter for mqrcPublicationFailure attribute.
	 * @param mqrcPublicationFailure the new value of mqrcPublicationFailure
	 */
	public void setMqrcPublicationFailure(int mqrcPublicationFailure) {
		this.mqrcPublicationFailure.setValue(mqrcPublicationFailure);
	}
	/**
	 * Gets the reference for attribute mqrcSubInhibited.
	 * @return the mqrcSubInhibited attribute reference
	 */
	public ElementaryRangeReference getMqrcSubInhibitedReference() {
		return mqrcSubInhibited.getReference();
	}

	/**
	 * Getter for mqrcSubInhibited attribute.
	 * @return mqrcSubInhibited attribute
	 */
	public int getMqrcSubInhibited() {
		return mqrcSubInhibited.getValue();
	}

	/**
	 * Setter for mqrcSubInhibited attribute.
	 * @param mqrcSubInhibited the new value of mqrcSubInhibited
	 */
	public void setMqrcSubInhibited(int mqrcSubInhibited) {
		this.mqrcSubInhibited.setValue(mqrcSubInhibited);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorAlwaysFalse.
	 * @return the mqrcSelectorAlwaysFalse attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorAlwaysFalseReference() {
		return mqrcSelectorAlwaysFalse.getReference();
	}

	/**
	 * Getter for mqrcSelectorAlwaysFalse attribute.
	 * @return mqrcSelectorAlwaysFalse attribute
	 */
	public int getMqrcSelectorAlwaysFalse() {
		return mqrcSelectorAlwaysFalse.getValue();
	}

	/**
	 * Setter for mqrcSelectorAlwaysFalse attribute.
	 * @param mqrcSelectorAlwaysFalse the new value of mqrcSelectorAlwaysFalse
	 */
	public void setMqrcSelectorAlwaysFalse(int mqrcSelectorAlwaysFalse) {
		this.mqrcSelectorAlwaysFalse.setValue(mqrcSelectorAlwaysFalse);
	}
	/**
	 * Gets the reference for attribute mqrcXepoError.
	 * @return the mqrcXepoError attribute reference
	 */
	public ElementaryRangeReference getMqrcXepoErrorReference() {
		return mqrcXepoError.getReference();
	}

	/**
	 * Getter for mqrcXepoError attribute.
	 * @return mqrcXepoError attribute
	 */
	public int getMqrcXepoError() {
		return mqrcXepoError.getValue();
	}

	/**
	 * Setter for mqrcXepoError attribute.
	 * @param mqrcXepoError the new value of mqrcXepoError
	 */
	public void setMqrcXepoError(int mqrcXepoError) {
		this.mqrcXepoError.setValue(mqrcXepoError);
	}
	/**
	 * Gets the reference for attribute mqrcDurabilityNotAlterable.
	 * @return the mqrcDurabilityNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcDurabilityNotAlterableReference() {
		return mqrcDurabilityNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcDurabilityNotAlterable attribute.
	 * @return mqrcDurabilityNotAlterable attribute
	 */
	public int getMqrcDurabilityNotAlterable() {
		return mqrcDurabilityNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcDurabilityNotAlterable attribute.
	 * @param mqrcDurabilityNotAlterable the new value of mqrcDurabilityNotAlterable
	 */
	public void setMqrcDurabilityNotAlterable(int mqrcDurabilityNotAlterable) {
		this.mqrcDurabilityNotAlterable.setValue(mqrcDurabilityNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcTopicNotAlterable.
	 * @return the mqrcTopicNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcTopicNotAlterableReference() {
		return mqrcTopicNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcTopicNotAlterable attribute.
	 * @return mqrcTopicNotAlterable attribute
	 */
	public int getMqrcTopicNotAlterable() {
		return mqrcTopicNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcTopicNotAlterable attribute.
	 * @param mqrcTopicNotAlterable the new value of mqrcTopicNotAlterable
	 */
	public void setMqrcTopicNotAlterable(int mqrcTopicNotAlterable) {
		this.mqrcTopicNotAlterable.setValue(mqrcTopicNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcSublevelNotAlterable.
	 * @return the mqrcSublevelNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcSublevelNotAlterableReference() {
		return mqrcSublevelNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcSublevelNotAlterable attribute.
	 * @return mqrcSublevelNotAlterable attribute
	 */
	public int getMqrcSublevelNotAlterable() {
		return mqrcSublevelNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcSublevelNotAlterable attribute.
	 * @param mqrcSublevelNotAlterable the new value of mqrcSublevelNotAlterable
	 */
	public void setMqrcSublevelNotAlterable(int mqrcSublevelNotAlterable) {
		this.mqrcSublevelNotAlterable.setValue(mqrcSublevelNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcPropertyNameLengthErr.
	 * @return the mqrcPropertyNameLengthErr attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertyNameLengthErrReference() {
		return mqrcPropertyNameLengthErr.getReference();
	}

	/**
	 * Getter for mqrcPropertyNameLengthErr attribute.
	 * @return mqrcPropertyNameLengthErr attribute
	 */
	public int getMqrcPropertyNameLengthErr() {
		return mqrcPropertyNameLengthErr.getValue();
	}

	/**
	 * Setter for mqrcPropertyNameLengthErr attribute.
	 * @param mqrcPropertyNameLengthErr the new value of mqrcPropertyNameLengthErr
	 */
	public void setMqrcPropertyNameLengthErr(int mqrcPropertyNameLengthErr) {
		this.mqrcPropertyNameLengthErr.setValue(mqrcPropertyNameLengthErr);
	}
	/**
	 * Gets the reference for attribute mqrcDuplicateGroupSub.
	 * @return the mqrcDuplicateGroupSub attribute reference
	 */
	public ElementaryRangeReference getMqrcDuplicateGroupSubReference() {
		return mqrcDuplicateGroupSub.getReference();
	}

	/**
	 * Getter for mqrcDuplicateGroupSub attribute.
	 * @return mqrcDuplicateGroupSub attribute
	 */
	public int getMqrcDuplicateGroupSub() {
		return mqrcDuplicateGroupSub.getValue();
	}

	/**
	 * Setter for mqrcDuplicateGroupSub attribute.
	 * @param mqrcDuplicateGroupSub the new value of mqrcDuplicateGroupSub
	 */
	public void setMqrcDuplicateGroupSub(int mqrcDuplicateGroupSub) {
		this.mqrcDuplicateGroupSub.setValue(mqrcDuplicateGroupSub);
	}
	/**
	 * Gets the reference for attribute mqrcGroupingNotAlterable.
	 * @return the mqrcGroupingNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcGroupingNotAlterableReference() {
		return mqrcGroupingNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcGroupingNotAlterable attribute.
	 * @return mqrcGroupingNotAlterable attribute
	 */
	public int getMqrcGroupingNotAlterable() {
		return mqrcGroupingNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcGroupingNotAlterable attribute.
	 * @param mqrcGroupingNotAlterable the new value of mqrcGroupingNotAlterable
	 */
	public void setMqrcGroupingNotAlterable(int mqrcGroupingNotAlterable) {
		this.mqrcGroupingNotAlterable.setValue(mqrcGroupingNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorInvalidForType.
	 * @return the mqrcSelectorInvalidForType attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorInvalidForTypeReference() {
		return mqrcSelectorInvalidForType.getReference();
	}

	/**
	 * Getter for mqrcSelectorInvalidForType attribute.
	 * @return mqrcSelectorInvalidForType attribute
	 */
	public int getMqrcSelectorInvalidForType() {
		return mqrcSelectorInvalidForType.getValue();
	}

	/**
	 * Setter for mqrcSelectorInvalidForType attribute.
	 * @param mqrcSelectorInvalidForType the new value of mqrcSelectorInvalidForType
	 */
	public void setMqrcSelectorInvalidForType(int mqrcSelectorInvalidForType) {
		this.mqrcSelectorInvalidForType.setValue(mqrcSelectorInvalidForType);
	}
	/**
	 * Gets the reference for attribute mqrcHobjQuiesced.
	 * @return the mqrcHobjQuiesced attribute reference
	 */
	public ElementaryRangeReference getMqrcHobjQuiescedReference() {
		return mqrcHobjQuiesced.getReference();
	}

	/**
	 * Getter for mqrcHobjQuiesced attribute.
	 * @return mqrcHobjQuiesced attribute
	 */
	public int getMqrcHobjQuiesced() {
		return mqrcHobjQuiesced.getValue();
	}

	/**
	 * Setter for mqrcHobjQuiesced attribute.
	 * @param mqrcHobjQuiesced the new value of mqrcHobjQuiesced
	 */
	public void setMqrcHobjQuiesced(int mqrcHobjQuiesced) {
		this.mqrcHobjQuiesced.setValue(mqrcHobjQuiesced);
	}
	/**
	 * Gets the reference for attribute mqrcHobjQuiescedNoMsgs.
	 * @return the mqrcHobjQuiescedNoMsgs attribute reference
	 */
	public ElementaryRangeReference getMqrcHobjQuiescedNoMsgsReference() {
		return mqrcHobjQuiescedNoMsgs.getReference();
	}

	/**
	 * Getter for mqrcHobjQuiescedNoMsgs attribute.
	 * @return mqrcHobjQuiescedNoMsgs attribute
	 */
	public int getMqrcHobjQuiescedNoMsgs() {
		return mqrcHobjQuiescedNoMsgs.getValue();
	}

	/**
	 * Setter for mqrcHobjQuiescedNoMsgs attribute.
	 * @param mqrcHobjQuiescedNoMsgs the new value of mqrcHobjQuiescedNoMsgs
	 */
	public void setMqrcHobjQuiescedNoMsgs(int mqrcHobjQuiescedNoMsgs) {
		this.mqrcHobjQuiescedNoMsgs.setValue(mqrcHobjQuiescedNoMsgs);
	}
	/**
	 * Gets the reference for attribute mqrcSelectionStringError.
	 * @return the mqrcSelectionStringError attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectionStringErrorReference() {
		return mqrcSelectionStringError.getReference();
	}

	/**
	 * Getter for mqrcSelectionStringError attribute.
	 * @return mqrcSelectionStringError attribute
	 */
	public int getMqrcSelectionStringError() {
		return mqrcSelectionStringError.getValue();
	}

	/**
	 * Setter for mqrcSelectionStringError attribute.
	 * @param mqrcSelectionStringError the new value of mqrcSelectionStringError
	 */
	public void setMqrcSelectionStringError(int mqrcSelectionStringError) {
		this.mqrcSelectionStringError.setValue(mqrcSelectionStringError);
	}
	/**
	 * Gets the reference for attribute mqrcResObjectStringError.
	 * @return the mqrcResObjectStringError attribute reference
	 */
	public ElementaryRangeReference getMqrcResObjectStringErrorReference() {
		return mqrcResObjectStringError.getReference();
	}

	/**
	 * Getter for mqrcResObjectStringError attribute.
	 * @return mqrcResObjectStringError attribute
	 */
	public int getMqrcResObjectStringError() {
		return mqrcResObjectStringError.getValue();
	}

	/**
	 * Setter for mqrcResObjectStringError attribute.
	 * @param mqrcResObjectStringError the new value of mqrcResObjectStringError
	 */
	public void setMqrcResObjectStringError(int mqrcResObjectStringError) {
		this.mqrcResObjectStringError.setValue(mqrcResObjectStringError);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionSuspended.
	 * @return the mqrcConnectionSuspended attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionSuspendedReference() {
		return mqrcConnectionSuspended.getReference();
	}

	/**
	 * Getter for mqrcConnectionSuspended attribute.
	 * @return mqrcConnectionSuspended attribute
	 */
	public int getMqrcConnectionSuspended() {
		return mqrcConnectionSuspended.getValue();
	}

	/**
	 * Setter for mqrcConnectionSuspended attribute.
	 * @param mqrcConnectionSuspended the new value of mqrcConnectionSuspended
	 */
	public void setMqrcConnectionSuspended(int mqrcConnectionSuspended) {
		this.mqrcConnectionSuspended.setValue(mqrcConnectionSuspended);
	}
	/**
	 * Gets the reference for attribute mqrcInvalidDestination.
	 * @return the mqrcInvalidDestination attribute reference
	 */
	public ElementaryRangeReference getMqrcInvalidDestinationReference() {
		return mqrcInvalidDestination.getReference();
	}

	/**
	 * Getter for mqrcInvalidDestination attribute.
	 * @return mqrcInvalidDestination attribute
	 */
	public int getMqrcInvalidDestination() {
		return mqrcInvalidDestination.getValue();
	}

	/**
	 * Setter for mqrcInvalidDestination attribute.
	 * @param mqrcInvalidDestination the new value of mqrcInvalidDestination
	 */
	public void setMqrcInvalidDestination(int mqrcInvalidDestination) {
		this.mqrcInvalidDestination.setValue(mqrcInvalidDestination);
	}
	/**
	 * Gets the reference for attribute mqrcInvalidSubscription.
	 * @return the mqrcInvalidSubscription attribute reference
	 */
	public ElementaryRangeReference getMqrcInvalidSubscriptionReference() {
		return mqrcInvalidSubscription.getReference();
	}

	/**
	 * Getter for mqrcInvalidSubscription attribute.
	 * @return mqrcInvalidSubscription attribute
	 */
	public int getMqrcInvalidSubscription() {
		return mqrcInvalidSubscription.getValue();
	}

	/**
	 * Setter for mqrcInvalidSubscription attribute.
	 * @param mqrcInvalidSubscription the new value of mqrcInvalidSubscription
	 */
	public void setMqrcInvalidSubscription(int mqrcInvalidSubscription) {
		this.mqrcInvalidSubscription.setValue(mqrcInvalidSubscription);
	}
	/**
	 * Gets the reference for attribute mqrcSelectorNotAlterable.
	 * @return the mqrcSelectorNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectorNotAlterableReference() {
		return mqrcSelectorNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcSelectorNotAlterable attribute.
	 * @return mqrcSelectorNotAlterable attribute
	 */
	public int getMqrcSelectorNotAlterable() {
		return mqrcSelectorNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcSelectorNotAlterable attribute.
	 * @param mqrcSelectorNotAlterable the new value of mqrcSelectorNotAlterable
	 */
	public void setMqrcSelectorNotAlterable(int mqrcSelectorNotAlterable) {
		this.mqrcSelectorNotAlterable.setValue(mqrcSelectorNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcRetainedMsgQError.
	 * @return the mqrcRetainedMsgQError attribute reference
	 */
	public ElementaryRangeReference getMqrcRetainedMsgQErrorReference() {
		return mqrcRetainedMsgQError.getReference();
	}

	/**
	 * Getter for mqrcRetainedMsgQError attribute.
	 * @return mqrcRetainedMsgQError attribute
	 */
	public int getMqrcRetainedMsgQError() {
		return mqrcRetainedMsgQError.getValue();
	}

	/**
	 * Setter for mqrcRetainedMsgQError attribute.
	 * @param mqrcRetainedMsgQError the new value of mqrcRetainedMsgQError
	 */
	public void setMqrcRetainedMsgQError(int mqrcRetainedMsgQError) {
		this.mqrcRetainedMsgQError.setValue(mqrcRetainedMsgQError);
	}
	/**
	 * Gets the reference for attribute mqrcRetainedNotDelivered.
	 * @return the mqrcRetainedNotDelivered attribute reference
	 */
	public ElementaryRangeReference getMqrcRetainedNotDeliveredReference() {
		return mqrcRetainedNotDelivered.getReference();
	}

	/**
	 * Getter for mqrcRetainedNotDelivered attribute.
	 * @return mqrcRetainedNotDelivered attribute
	 */
	public int getMqrcRetainedNotDelivered() {
		return mqrcRetainedNotDelivered.getValue();
	}

	/**
	 * Setter for mqrcRetainedNotDelivered attribute.
	 * @param mqrcRetainedNotDelivered the new value of mqrcRetainedNotDelivered
	 */
	public void setMqrcRetainedNotDelivered(int mqrcRetainedNotDelivered) {
		this.mqrcRetainedNotDelivered.setValue(mqrcRetainedNotDelivered);
	}
	/**
	 * Gets the reference for attribute mqrcRfhRestrictedFormatErr.
	 * @return the mqrcRfhRestrictedFormatErr attribute reference
	 */
	public ElementaryRangeReference getMqrcRfhRestrictedFormatErrReference() {
		return mqrcRfhRestrictedFormatErr.getReference();
	}

	/**
	 * Getter for mqrcRfhRestrictedFormatErr attribute.
	 * @return mqrcRfhRestrictedFormatErr attribute
	 */
	public int getMqrcRfhRestrictedFormatErr() {
		return mqrcRfhRestrictedFormatErr.getValue();
	}

	/**
	 * Setter for mqrcRfhRestrictedFormatErr attribute.
	 * @param mqrcRfhRestrictedFormatErr the new value of mqrcRfhRestrictedFormatErr
	 */
	public void setMqrcRfhRestrictedFormatErr(int mqrcRfhRestrictedFormatErr) {
		this.mqrcRfhRestrictedFormatErr.setValue(mqrcRfhRestrictedFormatErr);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionStopped.
	 * @return the mqrcConnectionStopped attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionStoppedReference() {
		return mqrcConnectionStopped.getReference();
	}

	/**
	 * Getter for mqrcConnectionStopped attribute.
	 * @return mqrcConnectionStopped attribute
	 */
	public int getMqrcConnectionStopped() {
		return mqrcConnectionStopped.getValue();
	}

	/**
	 * Setter for mqrcConnectionStopped attribute.
	 * @param mqrcConnectionStopped the new value of mqrcConnectionStopped
	 */
	public void setMqrcConnectionStopped(int mqrcConnectionStopped) {
		this.mqrcConnectionStopped.setValue(mqrcConnectionStopped);
	}
	/**
	 * Gets the reference for attribute mqrcAsyncUowConflict.
	 * @return the mqrcAsyncUowConflict attribute reference
	 */
	public ElementaryRangeReference getMqrcAsyncUowConflictReference() {
		return mqrcAsyncUowConflict.getReference();
	}

	/**
	 * Getter for mqrcAsyncUowConflict attribute.
	 * @return mqrcAsyncUowConflict attribute
	 */
	public int getMqrcAsyncUowConflict() {
		return mqrcAsyncUowConflict.getValue();
	}

	/**
	 * Setter for mqrcAsyncUowConflict attribute.
	 * @param mqrcAsyncUowConflict the new value of mqrcAsyncUowConflict
	 */
	public void setMqrcAsyncUowConflict(int mqrcAsyncUowConflict) {
		this.mqrcAsyncUowConflict.setValue(mqrcAsyncUowConflict);
	}
	/**
	 * Gets the reference for attribute mqrcAsyncXaConflict.
	 * @return the mqrcAsyncXaConflict attribute reference
	 */
	public ElementaryRangeReference getMqrcAsyncXaConflictReference() {
		return mqrcAsyncXaConflict.getReference();
	}

	/**
	 * Getter for mqrcAsyncXaConflict attribute.
	 * @return mqrcAsyncXaConflict attribute
	 */
	public int getMqrcAsyncXaConflict() {
		return mqrcAsyncXaConflict.getValue();
	}

	/**
	 * Setter for mqrcAsyncXaConflict attribute.
	 * @param mqrcAsyncXaConflict the new value of mqrcAsyncXaConflict
	 */
	public void setMqrcAsyncXaConflict(int mqrcAsyncXaConflict) {
		this.mqrcAsyncXaConflict.setValue(mqrcAsyncXaConflict);
	}
	/**
	 * Gets the reference for attribute mqrcPubsubInhibited.
	 * @return the mqrcPubsubInhibited attribute reference
	 */
	public ElementaryRangeReference getMqrcPubsubInhibitedReference() {
		return mqrcPubsubInhibited.getReference();
	}

	/**
	 * Getter for mqrcPubsubInhibited attribute.
	 * @return mqrcPubsubInhibited attribute
	 */
	public int getMqrcPubsubInhibited() {
		return mqrcPubsubInhibited.getValue();
	}

	/**
	 * Setter for mqrcPubsubInhibited attribute.
	 * @param mqrcPubsubInhibited the new value of mqrcPubsubInhibited
	 */
	public void setMqrcPubsubInhibited(int mqrcPubsubInhibited) {
		this.mqrcPubsubInhibited.setValue(mqrcPubsubInhibited);
	}
	/**
	 * Gets the reference for attribute mqrcMsgHandleCopyFailure.
	 * @return the mqrcMsgHandleCopyFailure attribute reference
	 */
	public ElementaryRangeReference getMqrcMsgHandleCopyFailureReference() {
		return mqrcMsgHandleCopyFailure.getReference();
	}

	/**
	 * Getter for mqrcMsgHandleCopyFailure attribute.
	 * @return mqrcMsgHandleCopyFailure attribute
	 */
	public int getMqrcMsgHandleCopyFailure() {
		return mqrcMsgHandleCopyFailure.getValue();
	}

	/**
	 * Setter for mqrcMsgHandleCopyFailure attribute.
	 * @param mqrcMsgHandleCopyFailure the new value of mqrcMsgHandleCopyFailure
	 */
	public void setMqrcMsgHandleCopyFailure(int mqrcMsgHandleCopyFailure) {
		this.mqrcMsgHandleCopyFailure.setValue(mqrcMsgHandleCopyFailure);
	}
	/**
	 * Gets the reference for attribute mqrcDestClassNotAlterable.
	 * @return the mqrcDestClassNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcDestClassNotAlterableReference() {
		return mqrcDestClassNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcDestClassNotAlterable attribute.
	 * @return mqrcDestClassNotAlterable attribute
	 */
	public int getMqrcDestClassNotAlterable() {
		return mqrcDestClassNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcDestClassNotAlterable attribute.
	 * @param mqrcDestClassNotAlterable the new value of mqrcDestClassNotAlterable
	 */
	public void setMqrcDestClassNotAlterable(int mqrcDestClassNotAlterable) {
		this.mqrcDestClassNotAlterable.setValue(mqrcDestClassNotAlterable);
	}
	/**
	 * Gets the reference for attribute mqrcOperationNotAllowed.
	 * @return the mqrcOperationNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcOperationNotAllowedReference() {
		return mqrcOperationNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcOperationNotAllowed attribute.
	 * @return mqrcOperationNotAllowed attribute
	 */
	public int getMqrcOperationNotAllowed() {
		return mqrcOperationNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcOperationNotAllowed attribute.
	 * @param mqrcOperationNotAllowed the new value of mqrcOperationNotAllowed
	 */
	public void setMqrcOperationNotAllowed(int mqrcOperationNotAllowed) {
		this.mqrcOperationNotAllowed.setValue(mqrcOperationNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcActionError.
	 * @return the mqrcActionError attribute reference
	 */
	public ElementaryRangeReference getMqrcActionErrorReference() {
		return mqrcActionError.getReference();
	}

	/**
	 * Getter for mqrcActionError attribute.
	 * @return mqrcActionError attribute
	 */
	public int getMqrcActionError() {
		return mqrcActionError.getValue();
	}

	/**
	 * Setter for mqrcActionError attribute.
	 * @param mqrcActionError the new value of mqrcActionError
	 */
	public void setMqrcActionError(int mqrcActionError) {
		this.mqrcActionError.setValue(mqrcActionError);
	}
	/**
	 * Gets the reference for attribute mqrcChannelNotAvailable.
	 * @return the mqrcChannelNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelNotAvailableReference() {
		return mqrcChannelNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcChannelNotAvailable attribute.
	 * @return mqrcChannelNotAvailable attribute
	 */
	public int getMqrcChannelNotAvailable() {
		return mqrcChannelNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcChannelNotAvailable attribute.
	 * @param mqrcChannelNotAvailable the new value of mqrcChannelNotAvailable
	 */
	public void setMqrcChannelNotAvailable(int mqrcChannelNotAvailable) {
		this.mqrcChannelNotAvailable.setValue(mqrcChannelNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcHostNotAvailable.
	 * @return the mqrcHostNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcHostNotAvailableReference() {
		return mqrcHostNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcHostNotAvailable attribute.
	 * @return mqrcHostNotAvailable attribute
	 */
	public int getMqrcHostNotAvailable() {
		return mqrcHostNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcHostNotAvailable attribute.
	 * @param mqrcHostNotAvailable the new value of mqrcHostNotAvailable
	 */
	public void setMqrcHostNotAvailable(int mqrcHostNotAvailable) {
		this.mqrcHostNotAvailable.setValue(mqrcHostNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcChannelConfigError.
	 * @return the mqrcChannelConfigError attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelConfigErrorReference() {
		return mqrcChannelConfigError.getReference();
	}

	/**
	 * Getter for mqrcChannelConfigError attribute.
	 * @return mqrcChannelConfigError attribute
	 */
	public int getMqrcChannelConfigError() {
		return mqrcChannelConfigError.getValue();
	}

	/**
	 * Setter for mqrcChannelConfigError attribute.
	 * @param mqrcChannelConfigError the new value of mqrcChannelConfigError
	 */
	public void setMqrcChannelConfigError(int mqrcChannelConfigError) {
		this.mqrcChannelConfigError.setValue(mqrcChannelConfigError);
	}
	/**
	 * Gets the reference for attribute mqrcUnknownChannelName.
	 * @return the mqrcUnknownChannelName attribute reference
	 */
	public ElementaryRangeReference getMqrcUnknownChannelNameReference() {
		return mqrcUnknownChannelName.getReference();
	}

	/**
	 * Getter for mqrcUnknownChannelName attribute.
	 * @return mqrcUnknownChannelName attribute
	 */
	public int getMqrcUnknownChannelName() {
		return mqrcUnknownChannelName.getValue();
	}

	/**
	 * Setter for mqrcUnknownChannelName attribute.
	 * @param mqrcUnknownChannelName the new value of mqrcUnknownChannelName
	 */
	public void setMqrcUnknownChannelName(int mqrcUnknownChannelName) {
		this.mqrcUnknownChannelName.setValue(mqrcUnknownChannelName);
	}
	/**
	 * Gets the reference for attribute mqrcLoopingPublication.
	 * @return the mqrcLoopingPublication attribute reference
	 */
	public ElementaryRangeReference getMqrcLoopingPublicationReference() {
		return mqrcLoopingPublication.getReference();
	}

	/**
	 * Getter for mqrcLoopingPublication attribute.
	 * @return mqrcLoopingPublication attribute
	 */
	public int getMqrcLoopingPublication() {
		return mqrcLoopingPublication.getValue();
	}

	/**
	 * Setter for mqrcLoopingPublication attribute.
	 * @param mqrcLoopingPublication the new value of mqrcLoopingPublication
	 */
	public void setMqrcLoopingPublication(int mqrcLoopingPublication) {
		this.mqrcLoopingPublication.setValue(mqrcLoopingPublication);
	}
	/**
	 * Gets the reference for attribute mqrcAlreadyJoined.
	 * @return the mqrcAlreadyJoined attribute reference
	 */
	public ElementaryRangeReference getMqrcAlreadyJoinedReference() {
		return mqrcAlreadyJoined.getReference();
	}

	/**
	 * Getter for mqrcAlreadyJoined attribute.
	 * @return mqrcAlreadyJoined attribute
	 */
	public int getMqrcAlreadyJoined() {
		return mqrcAlreadyJoined.getValue();
	}

	/**
	 * Setter for mqrcAlreadyJoined attribute.
	 * @param mqrcAlreadyJoined the new value of mqrcAlreadyJoined
	 */
	public void setMqrcAlreadyJoined(int mqrcAlreadyJoined) {
		this.mqrcAlreadyJoined.setValue(mqrcAlreadyJoined);
	}
	/**
	 * Gets the reference for attribute mqrcStandbyQMgr.
	 * @return the mqrcStandbyQMgr attribute reference
	 */
	public ElementaryRangeReference getMqrcStandbyQMgrReference() {
		return mqrcStandbyQMgr.getReference();
	}

	/**
	 * Getter for mqrcStandbyQMgr attribute.
	 * @return mqrcStandbyQMgr attribute
	 */
	public int getMqrcStandbyQMgr() {
		return mqrcStandbyQMgr.getValue();
	}

	/**
	 * Setter for mqrcStandbyQMgr attribute.
	 * @param mqrcStandbyQMgr the new value of mqrcStandbyQMgr
	 */
	public void setMqrcStandbyQMgr(int mqrcStandbyQMgr) {
		this.mqrcStandbyQMgr.setValue(mqrcStandbyQMgr);
	}
	/**
	 * Gets the reference for attribute mqrcReconnecting.
	 * @return the mqrcReconnecting attribute reference
	 */
	public ElementaryRangeReference getMqrcReconnectingReference() {
		return mqrcReconnecting.getReference();
	}

	/**
	 * Getter for mqrcReconnecting attribute.
	 * @return mqrcReconnecting attribute
	 */
	public int getMqrcReconnecting() {
		return mqrcReconnecting.getValue();
	}

	/**
	 * Setter for mqrcReconnecting attribute.
	 * @param mqrcReconnecting the new value of mqrcReconnecting
	 */
	public void setMqrcReconnecting(int mqrcReconnecting) {
		this.mqrcReconnecting.setValue(mqrcReconnecting);
	}
	/**
	 * Gets the reference for attribute mqrcReconnected.
	 * @return the mqrcReconnected attribute reference
	 */
	public ElementaryRangeReference getMqrcReconnectedReference() {
		return mqrcReconnected.getReference();
	}

	/**
	 * Getter for mqrcReconnected attribute.
	 * @return mqrcReconnected attribute
	 */
	public int getMqrcReconnected() {
		return mqrcReconnected.getValue();
	}

	/**
	 * Setter for mqrcReconnected attribute.
	 * @param mqrcReconnected the new value of mqrcReconnected
	 */
	public void setMqrcReconnected(int mqrcReconnected) {
		this.mqrcReconnected.setValue(mqrcReconnected);
	}
	/**
	 * Gets the reference for attribute mqrcReconnectQmidMismatch.
	 * @return the mqrcReconnectQmidMismatch attribute reference
	 */
	public ElementaryRangeReference getMqrcReconnectQmidMismatchReference() {
		return mqrcReconnectQmidMismatch.getReference();
	}

	/**
	 * Getter for mqrcReconnectQmidMismatch attribute.
	 * @return mqrcReconnectQmidMismatch attribute
	 */
	public int getMqrcReconnectQmidMismatch() {
		return mqrcReconnectQmidMismatch.getValue();
	}

	/**
	 * Setter for mqrcReconnectQmidMismatch attribute.
	 * @param mqrcReconnectQmidMismatch the new value of mqrcReconnectQmidMismatch
	 */
	public void setMqrcReconnectQmidMismatch(int mqrcReconnectQmidMismatch) {
		this.mqrcReconnectQmidMismatch.setValue(mqrcReconnectQmidMismatch);
	}
	/**
	 * Gets the reference for attribute mqrcReconnectIncompatible.
	 * @return the mqrcReconnectIncompatible attribute reference
	 */
	public ElementaryRangeReference getMqrcReconnectIncompatibleReference() {
		return mqrcReconnectIncompatible.getReference();
	}

	/**
	 * Getter for mqrcReconnectIncompatible attribute.
	 * @return mqrcReconnectIncompatible attribute
	 */
	public int getMqrcReconnectIncompatible() {
		return mqrcReconnectIncompatible.getValue();
	}

	/**
	 * Setter for mqrcReconnectIncompatible attribute.
	 * @param mqrcReconnectIncompatible the new value of mqrcReconnectIncompatible
	 */
	public void setMqrcReconnectIncompatible(int mqrcReconnectIncompatible) {
		this.mqrcReconnectIncompatible.setValue(mqrcReconnectIncompatible);
	}
	/**
	 * Gets the reference for attribute mqrcReconnectFailed.
	 * @return the mqrcReconnectFailed attribute reference
	 */
	public ElementaryRangeReference getMqrcReconnectFailedReference() {
		return mqrcReconnectFailed.getReference();
	}

	/**
	 * Getter for mqrcReconnectFailed attribute.
	 * @return mqrcReconnectFailed attribute
	 */
	public int getMqrcReconnectFailed() {
		return mqrcReconnectFailed.getValue();
	}

	/**
	 * Setter for mqrcReconnectFailed attribute.
	 * @param mqrcReconnectFailed the new value of mqrcReconnectFailed
	 */
	public void setMqrcReconnectFailed(int mqrcReconnectFailed) {
		this.mqrcReconnectFailed.setValue(mqrcReconnectFailed);
	}
	/**
	 * Gets the reference for attribute mqrcCallInterrupted.
	 * @return the mqrcCallInterrupted attribute reference
	 */
	public ElementaryRangeReference getMqrcCallInterruptedReference() {
		return mqrcCallInterrupted.getReference();
	}

	/**
	 * Getter for mqrcCallInterrupted attribute.
	 * @return mqrcCallInterrupted attribute
	 */
	public int getMqrcCallInterrupted() {
		return mqrcCallInterrupted.getValue();
	}

	/**
	 * Setter for mqrcCallInterrupted attribute.
	 * @param mqrcCallInterrupted the new value of mqrcCallInterrupted
	 */
	public void setMqrcCallInterrupted(int mqrcCallInterrupted) {
		this.mqrcCallInterrupted.setValue(mqrcCallInterrupted);
	}
	/**
	 * Gets the reference for attribute mqrcNoSubsMatched.
	 * @return the mqrcNoSubsMatched attribute reference
	 */
	public ElementaryRangeReference getMqrcNoSubsMatchedReference() {
		return mqrcNoSubsMatched.getReference();
	}

	/**
	 * Getter for mqrcNoSubsMatched attribute.
	 * @return mqrcNoSubsMatched attribute
	 */
	public int getMqrcNoSubsMatched() {
		return mqrcNoSubsMatched.getValue();
	}

	/**
	 * Setter for mqrcNoSubsMatched attribute.
	 * @param mqrcNoSubsMatched the new value of mqrcNoSubsMatched
	 */
	public void setMqrcNoSubsMatched(int mqrcNoSubsMatched) {
		this.mqrcNoSubsMatched.setValue(mqrcNoSubsMatched);
	}
	/**
	 * Gets the reference for attribute mqrcSelectionNotAvailable.
	 * @return the mqrcSelectionNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcSelectionNotAvailableReference() {
		return mqrcSelectionNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcSelectionNotAvailable attribute.
	 * @return mqrcSelectionNotAvailable attribute
	 */
	public int getMqrcSelectionNotAvailable() {
		return mqrcSelectionNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcSelectionNotAvailable attribute.
	 * @param mqrcSelectionNotAvailable the new value of mqrcSelectionNotAvailable
	 */
	public void setMqrcSelectionNotAvailable(int mqrcSelectionNotAvailable) {
		this.mqrcSelectionNotAvailable.setValue(mqrcSelectionNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcChannelSslWarning.
	 * @return the mqrcChannelSslWarning attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelSslWarningReference() {
		return mqrcChannelSslWarning.getReference();
	}

	/**
	 * Getter for mqrcChannelSslWarning attribute.
	 * @return mqrcChannelSslWarning attribute
	 */
	public int getMqrcChannelSslWarning() {
		return mqrcChannelSslWarning.getValue();
	}

	/**
	 * Setter for mqrcChannelSslWarning attribute.
	 * @param mqrcChannelSslWarning the new value of mqrcChannelSslWarning
	 */
	public void setMqrcChannelSslWarning(int mqrcChannelSslWarning) {
		this.mqrcChannelSslWarning.setValue(mqrcChannelSslWarning);
	}
	/**
	 * Gets the reference for attribute mqrcOcspUrlError.
	 * @return the mqrcOcspUrlError attribute reference
	 */
	public ElementaryRangeReference getMqrcOcspUrlErrorReference() {
		return mqrcOcspUrlError.getReference();
	}

	/**
	 * Getter for mqrcOcspUrlError attribute.
	 * @return mqrcOcspUrlError attribute
	 */
	public int getMqrcOcspUrlError() {
		return mqrcOcspUrlError.getValue();
	}

	/**
	 * Setter for mqrcOcspUrlError attribute.
	 * @param mqrcOcspUrlError the new value of mqrcOcspUrlError
	 */
	public void setMqrcOcspUrlError(int mqrcOcspUrlError) {
		this.mqrcOcspUrlError.setValue(mqrcOcspUrlError);
	}
	/**
	 * Gets the reference for attribute mqrcContentError.
	 * @return the mqrcContentError attribute reference
	 */
	public ElementaryRangeReference getMqrcContentErrorReference() {
		return mqrcContentError.getReference();
	}

	/**
	 * Getter for mqrcContentError attribute.
	 * @return mqrcContentError attribute
	 */
	public int getMqrcContentError() {
		return mqrcContentError.getValue();
	}

	/**
	 * Setter for mqrcContentError attribute.
	 * @param mqrcContentError the new value of mqrcContentError
	 */
	public void setMqrcContentError(int mqrcContentError) {
		this.mqrcContentError.setValue(mqrcContentError);
	}
	/**
	 * Gets the reference for attribute mqrcReconnectQMgrReqd.
	 * @return the mqrcReconnectQMgrReqd attribute reference
	 */
	public ElementaryRangeReference getMqrcReconnectQMgrReqdReference() {
		return mqrcReconnectQMgrReqd.getReference();
	}

	/**
	 * Getter for mqrcReconnectQMgrReqd attribute.
	 * @return mqrcReconnectQMgrReqd attribute
	 */
	public int getMqrcReconnectQMgrReqd() {
		return mqrcReconnectQMgrReqd.getValue();
	}

	/**
	 * Setter for mqrcReconnectQMgrReqd attribute.
	 * @param mqrcReconnectQMgrReqd the new value of mqrcReconnectQMgrReqd
	 */
	public void setMqrcReconnectQMgrReqd(int mqrcReconnectQMgrReqd) {
		this.mqrcReconnectQMgrReqd.setValue(mqrcReconnectQMgrReqd);
	}
	/**
	 * Gets the reference for attribute mqrcReconnectTimedOut.
	 * @return the mqrcReconnectTimedOut attribute reference
	 */
	public ElementaryRangeReference getMqrcReconnectTimedOutReference() {
		return mqrcReconnectTimedOut.getReference();
	}

	/**
	 * Getter for mqrcReconnectTimedOut attribute.
	 * @return mqrcReconnectTimedOut attribute
	 */
	public int getMqrcReconnectTimedOut() {
		return mqrcReconnectTimedOut.getValue();
	}

	/**
	 * Setter for mqrcReconnectTimedOut attribute.
	 * @param mqrcReconnectTimedOut the new value of mqrcReconnectTimedOut
	 */
	public void setMqrcReconnectTimedOut(int mqrcReconnectTimedOut) {
		this.mqrcReconnectTimedOut.setValue(mqrcReconnectTimedOut);
	}
	/**
	 * Gets the reference for attribute mqrcPublishExitError.
	 * @return the mqrcPublishExitError attribute reference
	 */
	public ElementaryRangeReference getMqrcPublishExitErrorReference() {
		return mqrcPublishExitError.getReference();
	}

	/**
	 * Getter for mqrcPublishExitError attribute.
	 * @return mqrcPublishExitError attribute
	 */
	public int getMqrcPublishExitError() {
		return mqrcPublishExitError.getValue();
	}

	/**
	 * Setter for mqrcPublishExitError attribute.
	 * @param mqrcPublishExitError the new value of mqrcPublishExitError
	 */
	public void setMqrcPublishExitError(int mqrcPublishExitError) {
		this.mqrcPublishExitError.setValue(mqrcPublishExitError);
	}
	/**
	 * Gets the reference for attribute mqrcComminfoError.
	 * @return the mqrcComminfoError attribute reference
	 */
	public ElementaryRangeReference getMqrcComminfoErrorReference() {
		return mqrcComminfoError.getReference();
	}

	/**
	 * Getter for mqrcComminfoError attribute.
	 * @return mqrcComminfoError attribute
	 */
	public int getMqrcComminfoError() {
		return mqrcComminfoError.getValue();
	}

	/**
	 * Setter for mqrcComminfoError attribute.
	 * @param mqrcComminfoError the new value of mqrcComminfoError
	 */
	public void setMqrcComminfoError(int mqrcComminfoError) {
		this.mqrcComminfoError.setValue(mqrcComminfoError);
	}
	/**
	 * Gets the reference for attribute mqrcDefSyncpointInhibited.
	 * @return the mqrcDefSyncpointInhibited attribute reference
	 */
	public ElementaryRangeReference getMqrcDefSyncpointInhibitedReference() {
		return mqrcDefSyncpointInhibited.getReference();
	}

	/**
	 * Getter for mqrcDefSyncpointInhibited attribute.
	 * @return mqrcDefSyncpointInhibited attribute
	 */
	public int getMqrcDefSyncpointInhibited() {
		return mqrcDefSyncpointInhibited.getValue();
	}

	/**
	 * Setter for mqrcDefSyncpointInhibited attribute.
	 * @param mqrcDefSyncpointInhibited the new value of mqrcDefSyncpointInhibited
	 */
	public void setMqrcDefSyncpointInhibited(int mqrcDefSyncpointInhibited) {
		this.mqrcDefSyncpointInhibited.setValue(mqrcDefSyncpointInhibited);
	}
	/**
	 * Gets the reference for attribute mqrcMulticastOnly.
	 * @return the mqrcMulticastOnly attribute reference
	 */
	public ElementaryRangeReference getMqrcMulticastOnlyReference() {
		return mqrcMulticastOnly.getReference();
	}

	/**
	 * Getter for mqrcMulticastOnly attribute.
	 * @return mqrcMulticastOnly attribute
	 */
	public int getMqrcMulticastOnly() {
		return mqrcMulticastOnly.getValue();
	}

	/**
	 * Setter for mqrcMulticastOnly attribute.
	 * @param mqrcMulticastOnly the new value of mqrcMulticastOnly
	 */
	public void setMqrcMulticastOnly(int mqrcMulticastOnly) {
		this.mqrcMulticastOnly.setValue(mqrcMulticastOnly);
	}
	/**
	 * Gets the reference for attribute mqrcDataSetNotAvailable.
	 * @return the mqrcDataSetNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcDataSetNotAvailableReference() {
		return mqrcDataSetNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcDataSetNotAvailable attribute.
	 * @return mqrcDataSetNotAvailable attribute
	 */
	public int getMqrcDataSetNotAvailable() {
		return mqrcDataSetNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcDataSetNotAvailable attribute.
	 * @param mqrcDataSetNotAvailable the new value of mqrcDataSetNotAvailable
	 */
	public void setMqrcDataSetNotAvailable(int mqrcDataSetNotAvailable) {
		this.mqrcDataSetNotAvailable.setValue(mqrcDataSetNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcGroupingNotAllowed.
	 * @return the mqrcGroupingNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcGroupingNotAllowedReference() {
		return mqrcGroupingNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcGroupingNotAllowed attribute.
	 * @return mqrcGroupingNotAllowed attribute
	 */
	public int getMqrcGroupingNotAllowed() {
		return mqrcGroupingNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcGroupingNotAllowed attribute.
	 * @param mqrcGroupingNotAllowed the new value of mqrcGroupingNotAllowed
	 */
	public void setMqrcGroupingNotAllowed(int mqrcGroupingNotAllowed) {
		this.mqrcGroupingNotAllowed.setValue(mqrcGroupingNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcGroupAddressError.
	 * @return the mqrcGroupAddressError attribute reference
	 */
	public ElementaryRangeReference getMqrcGroupAddressErrorReference() {
		return mqrcGroupAddressError.getReference();
	}

	/**
	 * Getter for mqrcGroupAddressError attribute.
	 * @return mqrcGroupAddressError attribute
	 */
	public int getMqrcGroupAddressError() {
		return mqrcGroupAddressError.getValue();
	}

	/**
	 * Setter for mqrcGroupAddressError attribute.
	 * @param mqrcGroupAddressError the new value of mqrcGroupAddressError
	 */
	public void setMqrcGroupAddressError(int mqrcGroupAddressError) {
		this.mqrcGroupAddressError.setValue(mqrcGroupAddressError);
	}
	/**
	 * Gets the reference for attribute mqrcMulticastConfigError.
	 * @return the mqrcMulticastConfigError attribute reference
	 */
	public ElementaryRangeReference getMqrcMulticastConfigErrorReference() {
		return mqrcMulticastConfigError.getReference();
	}

	/**
	 * Getter for mqrcMulticastConfigError attribute.
	 * @return mqrcMulticastConfigError attribute
	 */
	public int getMqrcMulticastConfigError() {
		return mqrcMulticastConfigError.getValue();
	}

	/**
	 * Setter for mqrcMulticastConfigError attribute.
	 * @param mqrcMulticastConfigError the new value of mqrcMulticastConfigError
	 */
	public void setMqrcMulticastConfigError(int mqrcMulticastConfigError) {
		this.mqrcMulticastConfigError.setValue(mqrcMulticastConfigError);
	}
	/**
	 * Gets the reference for attribute mqrcMulticastInterfaceError.
	 * @return the mqrcMulticastInterfaceError attribute reference
	 */
	public ElementaryRangeReference getMqrcMulticastInterfaceErrorReference() {
		return mqrcMulticastInterfaceError.getReference();
	}

	/**
	 * Getter for mqrcMulticastInterfaceError attribute.
	 * @return mqrcMulticastInterfaceError attribute
	 */
	public int getMqrcMulticastInterfaceError() {
		return mqrcMulticastInterfaceError.getValue();
	}

	/**
	 * Setter for mqrcMulticastInterfaceError attribute.
	 * @param mqrcMulticastInterfaceError the new value of mqrcMulticastInterfaceError
	 */
	public void setMqrcMulticastInterfaceError(int mqrcMulticastInterfaceError) {
		this.mqrcMulticastInterfaceError.setValue(mqrcMulticastInterfaceError);
	}
	/**
	 * Gets the reference for attribute mqrcMulticastSendError.
	 * @return the mqrcMulticastSendError attribute reference
	 */
	public ElementaryRangeReference getMqrcMulticastSendErrorReference() {
		return mqrcMulticastSendError.getReference();
	}

	/**
	 * Getter for mqrcMulticastSendError attribute.
	 * @return mqrcMulticastSendError attribute
	 */
	public int getMqrcMulticastSendError() {
		return mqrcMulticastSendError.getValue();
	}

	/**
	 * Setter for mqrcMulticastSendError attribute.
	 * @param mqrcMulticastSendError the new value of mqrcMulticastSendError
	 */
	public void setMqrcMulticastSendError(int mqrcMulticastSendError) {
		this.mqrcMulticastSendError.setValue(mqrcMulticastSendError);
	}
	/**
	 * Gets the reference for attribute mqrcMulticastInternalError.
	 * @return the mqrcMulticastInternalError attribute reference
	 */
	public ElementaryRangeReference getMqrcMulticastInternalErrorReference() {
		return mqrcMulticastInternalError.getReference();
	}

	/**
	 * Getter for mqrcMulticastInternalError attribute.
	 * @return mqrcMulticastInternalError attribute
	 */
	public int getMqrcMulticastInternalError() {
		return mqrcMulticastInternalError.getValue();
	}

	/**
	 * Setter for mqrcMulticastInternalError attribute.
	 * @param mqrcMulticastInternalError the new value of mqrcMulticastInternalError
	 */
	public void setMqrcMulticastInternalError(int mqrcMulticastInternalError) {
		this.mqrcMulticastInternalError.setValue(mqrcMulticastInternalError);
	}
	/**
	 * Gets the reference for attribute mqrcConnectionNotAvailable.
	 * @return the mqrcConnectionNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcConnectionNotAvailableReference() {
		return mqrcConnectionNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcConnectionNotAvailable attribute.
	 * @return mqrcConnectionNotAvailable attribute
	 */
	public int getMqrcConnectionNotAvailable() {
		return mqrcConnectionNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcConnectionNotAvailable attribute.
	 * @param mqrcConnectionNotAvailable the new value of mqrcConnectionNotAvailable
	 */
	public void setMqrcConnectionNotAvailable(int mqrcConnectionNotAvailable) {
		this.mqrcConnectionNotAvailable.setValue(mqrcConnectionNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcSyncpointNotAllowed.
	 * @return the mqrcSyncpointNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcSyncpointNotAllowedReference() {
		return mqrcSyncpointNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcSyncpointNotAllowed attribute.
	 * @return mqrcSyncpointNotAllowed attribute
	 */
	public int getMqrcSyncpointNotAllowed() {
		return mqrcSyncpointNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcSyncpointNotAllowed attribute.
	 * @param mqrcSyncpointNotAllowed the new value of mqrcSyncpointNotAllowed
	 */
	public void setMqrcSyncpointNotAllowed(int mqrcSyncpointNotAllowed) {
		this.mqrcSyncpointNotAllowed.setValue(mqrcSyncpointNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcSslAltProviderRequired.
	 * @return the mqrcSslAltProviderRequired attribute reference
	 */
	public ElementaryRangeReference getMqrcSslAltProviderRequiredReference() {
		return mqrcSslAltProviderRequired.getReference();
	}

	/**
	 * Getter for mqrcSslAltProviderRequired attribute.
	 * @return mqrcSslAltProviderRequired attribute
	 */
	public int getMqrcSslAltProviderRequired() {
		return mqrcSslAltProviderRequired.getValue();
	}

	/**
	 * Setter for mqrcSslAltProviderRequired attribute.
	 * @param mqrcSslAltProviderRequired the new value of mqrcSslAltProviderRequired
	 */
	public void setMqrcSslAltProviderRequired(int mqrcSslAltProviderRequired) {
		this.mqrcSslAltProviderRequired.setValue(mqrcSslAltProviderRequired);
	}
	/**
	 * Gets the reference for attribute mqrcMcastPubStatus.
	 * @return the mqrcMcastPubStatus attribute reference
	 */
	public ElementaryRangeReference getMqrcMcastPubStatusReference() {
		return mqrcMcastPubStatus.getReference();
	}

	/**
	 * Getter for mqrcMcastPubStatus attribute.
	 * @return mqrcMcastPubStatus attribute
	 */
	public int getMqrcMcastPubStatus() {
		return mqrcMcastPubStatus.getValue();
	}

	/**
	 * Setter for mqrcMcastPubStatus attribute.
	 * @param mqrcMcastPubStatus the new value of mqrcMcastPubStatus
	 */
	public void setMqrcMcastPubStatus(int mqrcMcastPubStatus) {
		this.mqrcMcastPubStatus.setValue(mqrcMcastPubStatus);
	}
	/**
	 * Gets the reference for attribute mqrcMcastSubStatus.
	 * @return the mqrcMcastSubStatus attribute reference
	 */
	public ElementaryRangeReference getMqrcMcastSubStatusReference() {
		return mqrcMcastSubStatus.getReference();
	}

	/**
	 * Getter for mqrcMcastSubStatus attribute.
	 * @return mqrcMcastSubStatus attribute
	 */
	public int getMqrcMcastSubStatus() {
		return mqrcMcastSubStatus.getValue();
	}

	/**
	 * Setter for mqrcMcastSubStatus attribute.
	 * @param mqrcMcastSubStatus the new value of mqrcMcastSubStatus
	 */
	public void setMqrcMcastSubStatus(int mqrcMcastSubStatus) {
		this.mqrcMcastSubStatus.setValue(mqrcMcastSubStatus);
	}
	/**
	 * Gets the reference for attribute mqrcPreconnExitLoadError.
	 * @return the mqrcPreconnExitLoadError attribute reference
	 */
	public ElementaryRangeReference getMqrcPreconnExitLoadErrorReference() {
		return mqrcPreconnExitLoadError.getReference();
	}

	/**
	 * Getter for mqrcPreconnExitLoadError attribute.
	 * @return mqrcPreconnExitLoadError attribute
	 */
	public int getMqrcPreconnExitLoadError() {
		return mqrcPreconnExitLoadError.getValue();
	}

	/**
	 * Setter for mqrcPreconnExitLoadError attribute.
	 * @param mqrcPreconnExitLoadError the new value of mqrcPreconnExitLoadError
	 */
	public void setMqrcPreconnExitLoadError(int mqrcPreconnExitLoadError) {
		this.mqrcPreconnExitLoadError.setValue(mqrcPreconnExitLoadError);
	}
	/**
	 * Gets the reference for attribute mqrcPreconnExitNotFound.
	 * @return the mqrcPreconnExitNotFound attribute reference
	 */
	public ElementaryRangeReference getMqrcPreconnExitNotFoundReference() {
		return mqrcPreconnExitNotFound.getReference();
	}

	/**
	 * Getter for mqrcPreconnExitNotFound attribute.
	 * @return mqrcPreconnExitNotFound attribute
	 */
	public int getMqrcPreconnExitNotFound() {
		return mqrcPreconnExitNotFound.getValue();
	}

	/**
	 * Setter for mqrcPreconnExitNotFound attribute.
	 * @param mqrcPreconnExitNotFound the new value of mqrcPreconnExitNotFound
	 */
	public void setMqrcPreconnExitNotFound(int mqrcPreconnExitNotFound) {
		this.mqrcPreconnExitNotFound.setValue(mqrcPreconnExitNotFound);
	}
	/**
	 * Gets the reference for attribute mqrcPreconnExitError.
	 * @return the mqrcPreconnExitError attribute reference
	 */
	public ElementaryRangeReference getMqrcPreconnExitErrorReference() {
		return mqrcPreconnExitError.getReference();
	}

	/**
	 * Getter for mqrcPreconnExitError attribute.
	 * @return mqrcPreconnExitError attribute
	 */
	public int getMqrcPreconnExitError() {
		return mqrcPreconnExitError.getValue();
	}

	/**
	 * Setter for mqrcPreconnExitError attribute.
	 * @param mqrcPreconnExitError the new value of mqrcPreconnExitError
	 */
	public void setMqrcPreconnExitError(int mqrcPreconnExitError) {
		this.mqrcPreconnExitError.setValue(mqrcPreconnExitError);
	}
	/**
	 * Gets the reference for attribute mqrcCdArrayError.
	 * @return the mqrcCdArrayError attribute reference
	 */
	public ElementaryRangeReference getMqrcCdArrayErrorReference() {
		return mqrcCdArrayError.getReference();
	}

	/**
	 * Getter for mqrcCdArrayError attribute.
	 * @return mqrcCdArrayError attribute
	 */
	public int getMqrcCdArrayError() {
		return mqrcCdArrayError.getValue();
	}

	/**
	 * Setter for mqrcCdArrayError attribute.
	 * @param mqrcCdArrayError the new value of mqrcCdArrayError
	 */
	public void setMqrcCdArrayError(int mqrcCdArrayError) {
		this.mqrcCdArrayError.setValue(mqrcCdArrayError);
	}
	/**
	 * Gets the reference for attribute mqrcChannelBlocked.
	 * @return the mqrcChannelBlocked attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelBlockedReference() {
		return mqrcChannelBlocked.getReference();
	}

	/**
	 * Getter for mqrcChannelBlocked attribute.
	 * @return mqrcChannelBlocked attribute
	 */
	public int getMqrcChannelBlocked() {
		return mqrcChannelBlocked.getValue();
	}

	/**
	 * Setter for mqrcChannelBlocked attribute.
	 * @param mqrcChannelBlocked the new value of mqrcChannelBlocked
	 */
	public void setMqrcChannelBlocked(int mqrcChannelBlocked) {
		this.mqrcChannelBlocked.setValue(mqrcChannelBlocked);
	}
	/**
	 * Gets the reference for attribute mqrcChannelBlockedWarning.
	 * @return the mqrcChannelBlockedWarning attribute reference
	 */
	public ElementaryRangeReference getMqrcChannelBlockedWarningReference() {
		return mqrcChannelBlockedWarning.getReference();
	}

	/**
	 * Getter for mqrcChannelBlockedWarning attribute.
	 * @return mqrcChannelBlockedWarning attribute
	 */
	public int getMqrcChannelBlockedWarning() {
		return mqrcChannelBlockedWarning.getValue();
	}

	/**
	 * Setter for mqrcChannelBlockedWarning attribute.
	 * @param mqrcChannelBlockedWarning the new value of mqrcChannelBlockedWarning
	 */
	public void setMqrcChannelBlockedWarning(int mqrcChannelBlockedWarning) {
		this.mqrcChannelBlockedWarning.setValue(mqrcChannelBlockedWarning);
	}
	/**
	 * Gets the reference for attribute mqrcSubscriptionCreate.
	 * @return the mqrcSubscriptionCreate attribute reference
	 */
	public ElementaryRangeReference getMqrcSubscriptionCreateReference() {
		return mqrcSubscriptionCreate.getReference();
	}

	/**
	 * Getter for mqrcSubscriptionCreate attribute.
	 * @return mqrcSubscriptionCreate attribute
	 */
	public int getMqrcSubscriptionCreate() {
		return mqrcSubscriptionCreate.getValue();
	}

	/**
	 * Setter for mqrcSubscriptionCreate attribute.
	 * @param mqrcSubscriptionCreate the new value of mqrcSubscriptionCreate
	 */
	public void setMqrcSubscriptionCreate(int mqrcSubscriptionCreate) {
		this.mqrcSubscriptionCreate.setValue(mqrcSubscriptionCreate);
	}
	/**
	 * Gets the reference for attribute mqrcSubscriptionDelete.
	 * @return the mqrcSubscriptionDelete attribute reference
	 */
	public ElementaryRangeReference getMqrcSubscriptionDeleteReference() {
		return mqrcSubscriptionDelete.getReference();
	}

	/**
	 * Getter for mqrcSubscriptionDelete attribute.
	 * @return mqrcSubscriptionDelete attribute
	 */
	public int getMqrcSubscriptionDelete() {
		return mqrcSubscriptionDelete.getValue();
	}

	/**
	 * Setter for mqrcSubscriptionDelete attribute.
	 * @param mqrcSubscriptionDelete the new value of mqrcSubscriptionDelete
	 */
	public void setMqrcSubscriptionDelete(int mqrcSubscriptionDelete) {
		this.mqrcSubscriptionDelete.setValue(mqrcSubscriptionDelete);
	}
	/**
	 * Gets the reference for attribute mqrcSubscriptionChange.
	 * @return the mqrcSubscriptionChange attribute reference
	 */
	public ElementaryRangeReference getMqrcSubscriptionChangeReference() {
		return mqrcSubscriptionChange.getReference();
	}

	/**
	 * Getter for mqrcSubscriptionChange attribute.
	 * @return mqrcSubscriptionChange attribute
	 */
	public int getMqrcSubscriptionChange() {
		return mqrcSubscriptionChange.getValue();
	}

	/**
	 * Setter for mqrcSubscriptionChange attribute.
	 * @param mqrcSubscriptionChange the new value of mqrcSubscriptionChange
	 */
	public void setMqrcSubscriptionChange(int mqrcSubscriptionChange) {
		this.mqrcSubscriptionChange.setValue(mqrcSubscriptionChange);
	}
	/**
	 * Gets the reference for attribute mqrcSubscriptionRefresh.
	 * @return the mqrcSubscriptionRefresh attribute reference
	 */
	public ElementaryRangeReference getMqrcSubscriptionRefreshReference() {
		return mqrcSubscriptionRefresh.getReference();
	}

	/**
	 * Getter for mqrcSubscriptionRefresh attribute.
	 * @return mqrcSubscriptionRefresh attribute
	 */
	public int getMqrcSubscriptionRefresh() {
		return mqrcSubscriptionRefresh.getValue();
	}

	/**
	 * Setter for mqrcSubscriptionRefresh attribute.
	 * @param mqrcSubscriptionRefresh the new value of mqrcSubscriptionRefresh
	 */
	public void setMqrcSubscriptionRefresh(int mqrcSubscriptionRefresh) {
		this.mqrcSubscriptionRefresh.setValue(mqrcSubscriptionRefresh);
	}
	/**
	 * Gets the reference for attribute mqrcInstallationMismatch.
	 * @return the mqrcInstallationMismatch attribute reference
	 */
	public ElementaryRangeReference getMqrcInstallationMismatchReference() {
		return mqrcInstallationMismatch.getReference();
	}

	/**
	 * Getter for mqrcInstallationMismatch attribute.
	 * @return mqrcInstallationMismatch attribute
	 */
	public int getMqrcInstallationMismatch() {
		return mqrcInstallationMismatch.getValue();
	}

	/**
	 * Setter for mqrcInstallationMismatch attribute.
	 * @param mqrcInstallationMismatch the new value of mqrcInstallationMismatch
	 */
	public void setMqrcInstallationMismatch(int mqrcInstallationMismatch) {
		this.mqrcInstallationMismatch.setValue(mqrcInstallationMismatch);
	}
	/**
	 * Gets the reference for attribute mqrcNotPrivileged.
	 * @return the mqrcNotPrivileged attribute reference
	 */
	public ElementaryRangeReference getMqrcNotPrivilegedReference() {
		return mqrcNotPrivileged.getReference();
	}

	/**
	 * Getter for mqrcNotPrivileged attribute.
	 * @return mqrcNotPrivileged attribute
	 */
	public int getMqrcNotPrivileged() {
		return mqrcNotPrivileged.getValue();
	}

	/**
	 * Setter for mqrcNotPrivileged attribute.
	 * @param mqrcNotPrivileged the new value of mqrcNotPrivileged
	 */
	public void setMqrcNotPrivileged(int mqrcNotPrivileged) {
		this.mqrcNotPrivileged.setValue(mqrcNotPrivileged);
	}
	/**
	 * Gets the reference for attribute mqrcPropertiesDisabled.
	 * @return the mqrcPropertiesDisabled attribute reference
	 */
	public ElementaryRangeReference getMqrcPropertiesDisabledReference() {
		return mqrcPropertiesDisabled.getReference();
	}

	/**
	 * Getter for mqrcPropertiesDisabled attribute.
	 * @return mqrcPropertiesDisabled attribute
	 */
	public int getMqrcPropertiesDisabled() {
		return mqrcPropertiesDisabled.getValue();
	}

	/**
	 * Setter for mqrcPropertiesDisabled attribute.
	 * @param mqrcPropertiesDisabled the new value of mqrcPropertiesDisabled
	 */
	public void setMqrcPropertiesDisabled(int mqrcPropertiesDisabled) {
		this.mqrcPropertiesDisabled.setValue(mqrcPropertiesDisabled);
	}
	/**
	 * Gets the reference for attribute mqrcHmsgNotAvailable.
	 * @return the mqrcHmsgNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcHmsgNotAvailableReference() {
		return mqrcHmsgNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcHmsgNotAvailable attribute.
	 * @return mqrcHmsgNotAvailable attribute
	 */
	public int getMqrcHmsgNotAvailable() {
		return mqrcHmsgNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcHmsgNotAvailable attribute.
	 * @param mqrcHmsgNotAvailable the new value of mqrcHmsgNotAvailable
	 */
	public void setMqrcHmsgNotAvailable(int mqrcHmsgNotAvailable) {
		this.mqrcHmsgNotAvailable.setValue(mqrcHmsgNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcExitPropsNotSupported.
	 * @return the mqrcExitPropsNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqrcExitPropsNotSupportedReference() {
		return mqrcExitPropsNotSupported.getReference();
	}

	/**
	 * Getter for mqrcExitPropsNotSupported attribute.
	 * @return mqrcExitPropsNotSupported attribute
	 */
	public int getMqrcExitPropsNotSupported() {
		return mqrcExitPropsNotSupported.getValue();
	}

	/**
	 * Setter for mqrcExitPropsNotSupported attribute.
	 * @param mqrcExitPropsNotSupported the new value of mqrcExitPropsNotSupported
	 */
	public void setMqrcExitPropsNotSupported(int mqrcExitPropsNotSupported) {
		this.mqrcExitPropsNotSupported.setValue(mqrcExitPropsNotSupported);
	}
	/**
	 * Gets the reference for attribute mqrcInstallationMissing.
	 * @return the mqrcInstallationMissing attribute reference
	 */
	public ElementaryRangeReference getMqrcInstallationMissingReference() {
		return mqrcInstallationMissing.getReference();
	}

	/**
	 * Getter for mqrcInstallationMissing attribute.
	 * @return mqrcInstallationMissing attribute
	 */
	public int getMqrcInstallationMissing() {
		return mqrcInstallationMissing.getValue();
	}

	/**
	 * Setter for mqrcInstallationMissing attribute.
	 * @param mqrcInstallationMissing the new value of mqrcInstallationMissing
	 */
	public void setMqrcInstallationMissing(int mqrcInstallationMissing) {
		this.mqrcInstallationMissing.setValue(mqrcInstallationMissing);
	}
	/**
	 * Gets the reference for attribute mqrcFastpathNotAvailable.
	 * @return the mqrcFastpathNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcFastpathNotAvailableReference() {
		return mqrcFastpathNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcFastpathNotAvailable attribute.
	 * @return mqrcFastpathNotAvailable attribute
	 */
	public int getMqrcFastpathNotAvailable() {
		return mqrcFastpathNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcFastpathNotAvailable attribute.
	 * @param mqrcFastpathNotAvailable the new value of mqrcFastpathNotAvailable
	 */
	public void setMqrcFastpathNotAvailable(int mqrcFastpathNotAvailable) {
		this.mqrcFastpathNotAvailable.setValue(mqrcFastpathNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcCipherSpecNotSuiteB.
	 * @return the mqrcCipherSpecNotSuiteB attribute reference
	 */
	public ElementaryRangeReference getMqrcCipherSpecNotSuiteBReference() {
		return mqrcCipherSpecNotSuiteB.getReference();
	}

	/**
	 * Getter for mqrcCipherSpecNotSuiteB attribute.
	 * @return mqrcCipherSpecNotSuiteB attribute
	 */
	public int getMqrcCipherSpecNotSuiteB() {
		return mqrcCipherSpecNotSuiteB.getValue();
	}

	/**
	 * Setter for mqrcCipherSpecNotSuiteB attribute.
	 * @param mqrcCipherSpecNotSuiteB the new value of mqrcCipherSpecNotSuiteB
	 */
	public void setMqrcCipherSpecNotSuiteB(int mqrcCipherSpecNotSuiteB) {
		this.mqrcCipherSpecNotSuiteB.setValue(mqrcCipherSpecNotSuiteB);
	}
	/**
	 * Gets the reference for attribute mqrcSuiteBError.
	 * @return the mqrcSuiteBError attribute reference
	 */
	public ElementaryRangeReference getMqrcSuiteBErrorReference() {
		return mqrcSuiteBError.getReference();
	}

	/**
	 * Getter for mqrcSuiteBError attribute.
	 * @return mqrcSuiteBError attribute
	 */
	public int getMqrcSuiteBError() {
		return mqrcSuiteBError.getValue();
	}

	/**
	 * Setter for mqrcSuiteBError attribute.
	 * @param mqrcSuiteBError the new value of mqrcSuiteBError
	 */
	public void setMqrcSuiteBError(int mqrcSuiteBError) {
		this.mqrcSuiteBError.setValue(mqrcSuiteBError);
	}
	/**
	 * Gets the reference for attribute mqrcCertValPolicyError.
	 * @return the mqrcCertValPolicyError attribute reference
	 */
	public ElementaryRangeReference getMqrcCertValPolicyErrorReference() {
		return mqrcCertValPolicyError.getReference();
	}

	/**
	 * Getter for mqrcCertValPolicyError attribute.
	 * @return mqrcCertValPolicyError attribute
	 */
	public int getMqrcCertValPolicyError() {
		return mqrcCertValPolicyError.getValue();
	}

	/**
	 * Setter for mqrcCertValPolicyError attribute.
	 * @param mqrcCertValPolicyError the new value of mqrcCertValPolicyError
	 */
	public void setMqrcCertValPolicyError(int mqrcCertValPolicyError) {
		this.mqrcCertValPolicyError.setValue(mqrcCertValPolicyError);
	}
	/**
	 * Gets the reference for attribute mqrcPasswordProtectionError.
	 * @return the mqrcPasswordProtectionError attribute reference
	 */
	public ElementaryRangeReference getMqrcPasswordProtectionErrorReference() {
		return mqrcPasswordProtectionError.getReference();
	}

	/**
	 * Getter for mqrcPasswordProtectionError attribute.
	 * @return mqrcPasswordProtectionError attribute
	 */
	public int getMqrcPasswordProtectionError() {
		return mqrcPasswordProtectionError.getValue();
	}

	/**
	 * Setter for mqrcPasswordProtectionError attribute.
	 * @param mqrcPasswordProtectionError the new value of mqrcPasswordProtectionError
	 */
	public void setMqrcPasswordProtectionError(int mqrcPasswordProtectionError) {
		this.mqrcPasswordProtectionError.setValue(mqrcPasswordProtectionError);
	}
	/**
	 * Gets the reference for attribute mqrcCspError.
	 * @return the mqrcCspError attribute reference
	 */
	public ElementaryRangeReference getMqrcCspErrorReference() {
		return mqrcCspError.getReference();
	}

	/**
	 * Getter for mqrcCspError attribute.
	 * @return mqrcCspError attribute
	 */
	public int getMqrcCspError() {
		return mqrcCspError.getValue();
	}

	/**
	 * Setter for mqrcCspError attribute.
	 * @param mqrcCspError the new value of mqrcCspError
	 */
	public void setMqrcCspError(int mqrcCspError) {
		this.mqrcCspError.setValue(mqrcCspError);
	}
	/**
	 * Gets the reference for attribute mqrcCertLabelNotAllowed.
	 * @return the mqrcCertLabelNotAllowed attribute reference
	 */
	public ElementaryRangeReference getMqrcCertLabelNotAllowedReference() {
		return mqrcCertLabelNotAllowed.getReference();
	}

	/**
	 * Getter for mqrcCertLabelNotAllowed attribute.
	 * @return mqrcCertLabelNotAllowed attribute
	 */
	public int getMqrcCertLabelNotAllowed() {
		return mqrcCertLabelNotAllowed.getValue();
	}

	/**
	 * Setter for mqrcCertLabelNotAllowed attribute.
	 * @param mqrcCertLabelNotAllowed the new value of mqrcCertLabelNotAllowed
	 */
	public void setMqrcCertLabelNotAllowed(int mqrcCertLabelNotAllowed) {
		this.mqrcCertLabelNotAllowed.setValue(mqrcCertLabelNotAllowed);
	}
	/**
	 * Gets the reference for attribute mqrcAdminTopicStringError.
	 * @return the mqrcAdminTopicStringError attribute reference
	 */
	public ElementaryRangeReference getMqrcAdminTopicStringErrorReference() {
		return mqrcAdminTopicStringError.getReference();
	}

	/**
	 * Getter for mqrcAdminTopicStringError attribute.
	 * @return mqrcAdminTopicStringError attribute
	 */
	public int getMqrcAdminTopicStringError() {
		return mqrcAdminTopicStringError.getValue();
	}

	/**
	 * Setter for mqrcAdminTopicStringError attribute.
	 * @param mqrcAdminTopicStringError the new value of mqrcAdminTopicStringError
	 */
	public void setMqrcAdminTopicStringError(int mqrcAdminTopicStringError) {
		this.mqrcAdminTopicStringError.setValue(mqrcAdminTopicStringError);
	}
	/**
	 * Gets the reference for attribute mqrcAmqpNotAvailable.
	 * @return the mqrcAmqpNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcAmqpNotAvailableReference() {
		return mqrcAmqpNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcAmqpNotAvailable attribute.
	 * @return mqrcAmqpNotAvailable attribute
	 */
	public int getMqrcAmqpNotAvailable() {
		return mqrcAmqpNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcAmqpNotAvailable attribute.
	 * @param mqrcAmqpNotAvailable the new value of mqrcAmqpNotAvailable
	 */
	public void setMqrcAmqpNotAvailable(int mqrcAmqpNotAvailable) {
		this.mqrcAmqpNotAvailable.setValue(mqrcAmqpNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcCcdtUrlError.
	 * @return the mqrcCcdtUrlError attribute reference
	 */
	public ElementaryRangeReference getMqrcCcdtUrlErrorReference() {
		return mqrcCcdtUrlError.getReference();
	}

	/**
	 * Getter for mqrcCcdtUrlError attribute.
	 * @return mqrcCcdtUrlError attribute
	 */
	public int getMqrcCcdtUrlError() {
		return mqrcCcdtUrlError.getValue();
	}

	/**
	 * Setter for mqrcCcdtUrlError attribute.
	 * @param mqrcCcdtUrlError the new value of mqrcCcdtUrlError
	 */
	public void setMqrcCcdtUrlError(int mqrcCcdtUrlError) {
		this.mqrcCcdtUrlError.setValue(mqrcCcdtUrlError);
	}
	/**
	 * Gets the reference for attribute mqrcQMgrReconnectRequested.
	 * @return the mqrcQMgrReconnectRequested attribute reference
	 */
	public ElementaryRangeReference getMqrcQMgrReconnectRequestedReference() {
		return mqrcQMgrReconnectRequested.getReference();
	}

	/**
	 * Getter for mqrcQMgrReconnectRequested attribute.
	 * @return mqrcQMgrReconnectRequested attribute
	 */
	public int getMqrcQMgrReconnectRequested() {
		return mqrcQMgrReconnectRequested.getValue();
	}

	/**
	 * Setter for mqrcQMgrReconnectRequested attribute.
	 * @param mqrcQMgrReconnectRequested the new value of mqrcQMgrReconnectRequested
	 */
	public void setMqrcQMgrReconnectRequested(int mqrcQMgrReconnectRequested) {
		this.mqrcQMgrReconnectRequested.setValue(mqrcQMgrReconnectRequested);
	}
	/**
	 * Gets the reference for attribute mqrcReopenExclInputError.
	 * @return the mqrcReopenExclInputError attribute reference
	 */
	public ElementaryRangeReference getMqrcReopenExclInputErrorReference() {
		return mqrcReopenExclInputError.getReference();
	}

	/**
	 * Getter for mqrcReopenExclInputError attribute.
	 * @return mqrcReopenExclInputError attribute
	 */
	public int getMqrcReopenExclInputError() {
		return mqrcReopenExclInputError.getValue();
	}

	/**
	 * Setter for mqrcReopenExclInputError attribute.
	 * @param mqrcReopenExclInputError the new value of mqrcReopenExclInputError
	 */
	public void setMqrcReopenExclInputError(int mqrcReopenExclInputError) {
		this.mqrcReopenExclInputError.setValue(mqrcReopenExclInputError);
	}
	/**
	 * Gets the reference for attribute mqrcReopenInquireError.
	 * @return the mqrcReopenInquireError attribute reference
	 */
	public ElementaryRangeReference getMqrcReopenInquireErrorReference() {
		return mqrcReopenInquireError.getReference();
	}

	/**
	 * Getter for mqrcReopenInquireError attribute.
	 * @return mqrcReopenInquireError attribute
	 */
	public int getMqrcReopenInquireError() {
		return mqrcReopenInquireError.getValue();
	}

	/**
	 * Setter for mqrcReopenInquireError attribute.
	 * @param mqrcReopenInquireError the new value of mqrcReopenInquireError
	 */
	public void setMqrcReopenInquireError(int mqrcReopenInquireError) {
		this.mqrcReopenInquireError.setValue(mqrcReopenInquireError);
	}
	/**
	 * Gets the reference for attribute mqrcReopenSavedContextErr.
	 * @return the mqrcReopenSavedContextErr attribute reference
	 */
	public ElementaryRangeReference getMqrcReopenSavedContextErrReference() {
		return mqrcReopenSavedContextErr.getReference();
	}

	/**
	 * Getter for mqrcReopenSavedContextErr attribute.
	 * @return mqrcReopenSavedContextErr attribute
	 */
	public int getMqrcReopenSavedContextErr() {
		return mqrcReopenSavedContextErr.getValue();
	}

	/**
	 * Setter for mqrcReopenSavedContextErr attribute.
	 * @param mqrcReopenSavedContextErr the new value of mqrcReopenSavedContextErr
	 */
	public void setMqrcReopenSavedContextErr(int mqrcReopenSavedContextErr) {
		this.mqrcReopenSavedContextErr.setValue(mqrcReopenSavedContextErr);
	}
	/**
	 * Gets the reference for attribute mqrcReopenTemporaryQError.
	 * @return the mqrcReopenTemporaryQError attribute reference
	 */
	public ElementaryRangeReference getMqrcReopenTemporaryQErrorReference() {
		return mqrcReopenTemporaryQError.getReference();
	}

	/**
	 * Getter for mqrcReopenTemporaryQError attribute.
	 * @return mqrcReopenTemporaryQError attribute
	 */
	public int getMqrcReopenTemporaryQError() {
		return mqrcReopenTemporaryQError.getValue();
	}

	/**
	 * Setter for mqrcReopenTemporaryQError attribute.
	 * @param mqrcReopenTemporaryQError the new value of mqrcReopenTemporaryQError
	 */
	public void setMqrcReopenTemporaryQError(int mqrcReopenTemporaryQError) {
		this.mqrcReopenTemporaryQError.setValue(mqrcReopenTemporaryQError);
	}
	/**
	 * Gets the reference for attribute mqrcAttributeLocked.
	 * @return the mqrcAttributeLocked attribute reference
	 */
	public ElementaryRangeReference getMqrcAttributeLockedReference() {
		return mqrcAttributeLocked.getReference();
	}

	/**
	 * Getter for mqrcAttributeLocked attribute.
	 * @return mqrcAttributeLocked attribute
	 */
	public int getMqrcAttributeLocked() {
		return mqrcAttributeLocked.getValue();
	}

	/**
	 * Setter for mqrcAttributeLocked attribute.
	 * @param mqrcAttributeLocked the new value of mqrcAttributeLocked
	 */
	public void setMqrcAttributeLocked(int mqrcAttributeLocked) {
		this.mqrcAttributeLocked.setValue(mqrcAttributeLocked);
	}
	/**
	 * Gets the reference for attribute mqrcCursorNotValid.
	 * @return the mqrcCursorNotValid attribute reference
	 */
	public ElementaryRangeReference getMqrcCursorNotValidReference() {
		return mqrcCursorNotValid.getReference();
	}

	/**
	 * Getter for mqrcCursorNotValid attribute.
	 * @return mqrcCursorNotValid attribute
	 */
	public int getMqrcCursorNotValid() {
		return mqrcCursorNotValid.getValue();
	}

	/**
	 * Setter for mqrcCursorNotValid attribute.
	 * @param mqrcCursorNotValid the new value of mqrcCursorNotValid
	 */
	public void setMqrcCursorNotValid(int mqrcCursorNotValid) {
		this.mqrcCursorNotValid.setValue(mqrcCursorNotValid);
	}
	/**
	 * Gets the reference for attribute mqrcEncodingError.
	 * @return the mqrcEncodingError attribute reference
	 */
	public ElementaryRangeReference getMqrcEncodingErrorReference() {
		return mqrcEncodingError.getReference();
	}

	/**
	 * Getter for mqrcEncodingError attribute.
	 * @return mqrcEncodingError attribute
	 */
	public int getMqrcEncodingError() {
		return mqrcEncodingError.getValue();
	}

	/**
	 * Setter for mqrcEncodingError attribute.
	 * @param mqrcEncodingError the new value of mqrcEncodingError
	 */
	public void setMqrcEncodingError(int mqrcEncodingError) {
		this.mqrcEncodingError.setValue(mqrcEncodingError);
	}
	/**
	 * Gets the reference for attribute mqrcStrucIdError.
	 * @return the mqrcStrucIdError attribute reference
	 */
	public ElementaryRangeReference getMqrcStrucIdErrorReference() {
		return mqrcStrucIdError.getReference();
	}

	/**
	 * Getter for mqrcStrucIdError attribute.
	 * @return mqrcStrucIdError attribute
	 */
	public int getMqrcStrucIdError() {
		return mqrcStrucIdError.getValue();
	}

	/**
	 * Setter for mqrcStrucIdError attribute.
	 * @param mqrcStrucIdError the new value of mqrcStrucIdError
	 */
	public void setMqrcStrucIdError(int mqrcStrucIdError) {
		this.mqrcStrucIdError.setValue(mqrcStrucIdError);
	}
	/**
	 * Gets the reference for attribute mqrcNullPointer.
	 * @return the mqrcNullPointer attribute reference
	 */
	public ElementaryRangeReference getMqrcNullPointerReference() {
		return mqrcNullPointer.getReference();
	}

	/**
	 * Getter for mqrcNullPointer attribute.
	 * @return mqrcNullPointer attribute
	 */
	public int getMqrcNullPointer() {
		return mqrcNullPointer.getValue();
	}

	/**
	 * Setter for mqrcNullPointer attribute.
	 * @param mqrcNullPointer the new value of mqrcNullPointer
	 */
	public void setMqrcNullPointer(int mqrcNullPointer) {
		this.mqrcNullPointer.setValue(mqrcNullPointer);
	}
	/**
	 * Gets the reference for attribute mqrcNoConnectionReference.
	 * @return the mqrcNoConnectionReference attribute reference
	 */
	public ElementaryRangeReference getMqrcNoConnectionReferenceReference() {
		return mqrcNoConnectionReference.getReference();
	}

	/**
	 * Getter for mqrcNoConnectionReference attribute.
	 * @return mqrcNoConnectionReference attribute
	 */
	public int getMqrcNoConnectionReference() {
		return mqrcNoConnectionReference.getValue();
	}

	/**
	 * Setter for mqrcNoConnectionReference attribute.
	 * @param mqrcNoConnectionReference the new value of mqrcNoConnectionReference
	 */
	public void setMqrcNoConnectionReference(int mqrcNoConnectionReference) {
		this.mqrcNoConnectionReference.setValue(mqrcNoConnectionReference);
	}
	/**
	 * Gets the reference for attribute mqrcNoBuffer.
	 * @return the mqrcNoBuffer attribute reference
	 */
	public ElementaryRangeReference getMqrcNoBufferReference() {
		return mqrcNoBuffer.getReference();
	}

	/**
	 * Getter for mqrcNoBuffer attribute.
	 * @return mqrcNoBuffer attribute
	 */
	public int getMqrcNoBuffer() {
		return mqrcNoBuffer.getValue();
	}

	/**
	 * Setter for mqrcNoBuffer attribute.
	 * @param mqrcNoBuffer the new value of mqrcNoBuffer
	 */
	public void setMqrcNoBuffer(int mqrcNoBuffer) {
		this.mqrcNoBuffer.setValue(mqrcNoBuffer);
	}
	/**
	 * Gets the reference for attribute mqrcBinaryDataLengthError.
	 * @return the mqrcBinaryDataLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcBinaryDataLengthErrorReference() {
		return mqrcBinaryDataLengthError.getReference();
	}

	/**
	 * Getter for mqrcBinaryDataLengthError attribute.
	 * @return mqrcBinaryDataLengthError attribute
	 */
	public int getMqrcBinaryDataLengthError() {
		return mqrcBinaryDataLengthError.getValue();
	}

	/**
	 * Setter for mqrcBinaryDataLengthError attribute.
	 * @param mqrcBinaryDataLengthError the new value of mqrcBinaryDataLengthError
	 */
	public void setMqrcBinaryDataLengthError(int mqrcBinaryDataLengthError) {
		this.mqrcBinaryDataLengthError.setValue(mqrcBinaryDataLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcBufferNotAutomatic.
	 * @return the mqrcBufferNotAutomatic attribute reference
	 */
	public ElementaryRangeReference getMqrcBufferNotAutomaticReference() {
		return mqrcBufferNotAutomatic.getReference();
	}

	/**
	 * Getter for mqrcBufferNotAutomatic attribute.
	 * @return mqrcBufferNotAutomatic attribute
	 */
	public int getMqrcBufferNotAutomatic() {
		return mqrcBufferNotAutomatic.getValue();
	}

	/**
	 * Setter for mqrcBufferNotAutomatic attribute.
	 * @param mqrcBufferNotAutomatic the new value of mqrcBufferNotAutomatic
	 */
	public void setMqrcBufferNotAutomatic(int mqrcBufferNotAutomatic) {
		this.mqrcBufferNotAutomatic.setValue(mqrcBufferNotAutomatic);
	}
	/**
	 * Gets the reference for attribute mqrcInsufficientBuffer.
	 * @return the mqrcInsufficientBuffer attribute reference
	 */
	public ElementaryRangeReference getMqrcInsufficientBufferReference() {
		return mqrcInsufficientBuffer.getReference();
	}

	/**
	 * Getter for mqrcInsufficientBuffer attribute.
	 * @return mqrcInsufficientBuffer attribute
	 */
	public int getMqrcInsufficientBuffer() {
		return mqrcInsufficientBuffer.getValue();
	}

	/**
	 * Setter for mqrcInsufficientBuffer attribute.
	 * @param mqrcInsufficientBuffer the new value of mqrcInsufficientBuffer
	 */
	public void setMqrcInsufficientBuffer(int mqrcInsufficientBuffer) {
		this.mqrcInsufficientBuffer.setValue(mqrcInsufficientBuffer);
	}
	/**
	 * Gets the reference for attribute mqrcInsufficientData.
	 * @return the mqrcInsufficientData attribute reference
	 */
	public ElementaryRangeReference getMqrcInsufficientDataReference() {
		return mqrcInsufficientData.getReference();
	}

	/**
	 * Getter for mqrcInsufficientData attribute.
	 * @return mqrcInsufficientData attribute
	 */
	public int getMqrcInsufficientData() {
		return mqrcInsufficientData.getValue();
	}

	/**
	 * Setter for mqrcInsufficientData attribute.
	 * @param mqrcInsufficientData the new value of mqrcInsufficientData
	 */
	public void setMqrcInsufficientData(int mqrcInsufficientData) {
		this.mqrcInsufficientData.setValue(mqrcInsufficientData);
	}
	/**
	 * Gets the reference for attribute mqrcDataTruncated.
	 * @return the mqrcDataTruncated attribute reference
	 */
	public ElementaryRangeReference getMqrcDataTruncatedReference() {
		return mqrcDataTruncated.getReference();
	}

	/**
	 * Getter for mqrcDataTruncated attribute.
	 * @return mqrcDataTruncated attribute
	 */
	public int getMqrcDataTruncated() {
		return mqrcDataTruncated.getValue();
	}

	/**
	 * Setter for mqrcDataTruncated attribute.
	 * @param mqrcDataTruncated the new value of mqrcDataTruncated
	 */
	public void setMqrcDataTruncated(int mqrcDataTruncated) {
		this.mqrcDataTruncated.setValue(mqrcDataTruncated);
	}
	/**
	 * Gets the reference for attribute mqrcZeroLength.
	 * @return the mqrcZeroLength attribute reference
	 */
	public ElementaryRangeReference getMqrcZeroLengthReference() {
		return mqrcZeroLength.getReference();
	}

	/**
	 * Getter for mqrcZeroLength attribute.
	 * @return mqrcZeroLength attribute
	 */
	public int getMqrcZeroLength() {
		return mqrcZeroLength.getValue();
	}

	/**
	 * Setter for mqrcZeroLength attribute.
	 * @param mqrcZeroLength the new value of mqrcZeroLength
	 */
	public void setMqrcZeroLength(int mqrcZeroLength) {
		this.mqrcZeroLength.setValue(mqrcZeroLength);
	}
	/**
	 * Gets the reference for attribute mqrcNegativeLength.
	 * @return the mqrcNegativeLength attribute reference
	 */
	public ElementaryRangeReference getMqrcNegativeLengthReference() {
		return mqrcNegativeLength.getReference();
	}

	/**
	 * Getter for mqrcNegativeLength attribute.
	 * @return mqrcNegativeLength attribute
	 */
	public int getMqrcNegativeLength() {
		return mqrcNegativeLength.getValue();
	}

	/**
	 * Setter for mqrcNegativeLength attribute.
	 * @param mqrcNegativeLength the new value of mqrcNegativeLength
	 */
	public void setMqrcNegativeLength(int mqrcNegativeLength) {
		this.mqrcNegativeLength.setValue(mqrcNegativeLength);
	}
	/**
	 * Gets the reference for attribute mqrcNegativeOffset.
	 * @return the mqrcNegativeOffset attribute reference
	 */
	public ElementaryRangeReference getMqrcNegativeOffsetReference() {
		return mqrcNegativeOffset.getReference();
	}

	/**
	 * Getter for mqrcNegativeOffset attribute.
	 * @return mqrcNegativeOffset attribute
	 */
	public int getMqrcNegativeOffset() {
		return mqrcNegativeOffset.getValue();
	}

	/**
	 * Setter for mqrcNegativeOffset attribute.
	 * @param mqrcNegativeOffset the new value of mqrcNegativeOffset
	 */
	public void setMqrcNegativeOffset(int mqrcNegativeOffset) {
		this.mqrcNegativeOffset.setValue(mqrcNegativeOffset);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentFormat.
	 * @return the mqrcInconsistentFormat attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentFormatReference() {
		return mqrcInconsistentFormat.getReference();
	}

	/**
	 * Getter for mqrcInconsistentFormat attribute.
	 * @return mqrcInconsistentFormat attribute
	 */
	public int getMqrcInconsistentFormat() {
		return mqrcInconsistentFormat.getValue();
	}

	/**
	 * Setter for mqrcInconsistentFormat attribute.
	 * @param mqrcInconsistentFormat the new value of mqrcInconsistentFormat
	 */
	public void setMqrcInconsistentFormat(int mqrcInconsistentFormat) {
		this.mqrcInconsistentFormat.setValue(mqrcInconsistentFormat);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentObjectState.
	 * @return the mqrcInconsistentObjectState attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentObjectStateReference() {
		return mqrcInconsistentObjectState.getReference();
	}

	/**
	 * Getter for mqrcInconsistentObjectState attribute.
	 * @return mqrcInconsistentObjectState attribute
	 */
	public int getMqrcInconsistentObjectState() {
		return mqrcInconsistentObjectState.getValue();
	}

	/**
	 * Setter for mqrcInconsistentObjectState attribute.
	 * @param mqrcInconsistentObjectState the new value of mqrcInconsistentObjectState
	 */
	public void setMqrcInconsistentObjectState(int mqrcInconsistentObjectState) {
		this.mqrcInconsistentObjectState.setValue(mqrcInconsistentObjectState);
	}
	/**
	 * Gets the reference for attribute mqrcContextObjectNotValid.
	 * @return the mqrcContextObjectNotValid attribute reference
	 */
	public ElementaryRangeReference getMqrcContextObjectNotValidReference() {
		return mqrcContextObjectNotValid.getReference();
	}

	/**
	 * Getter for mqrcContextObjectNotValid attribute.
	 * @return mqrcContextObjectNotValid attribute
	 */
	public int getMqrcContextObjectNotValid() {
		return mqrcContextObjectNotValid.getValue();
	}

	/**
	 * Setter for mqrcContextObjectNotValid attribute.
	 * @param mqrcContextObjectNotValid the new value of mqrcContextObjectNotValid
	 */
	public void setMqrcContextObjectNotValid(int mqrcContextObjectNotValid) {
		this.mqrcContextObjectNotValid.setValue(mqrcContextObjectNotValid);
	}
	/**
	 * Gets the reference for attribute mqrcContextOpenError.
	 * @return the mqrcContextOpenError attribute reference
	 */
	public ElementaryRangeReference getMqrcContextOpenErrorReference() {
		return mqrcContextOpenError.getReference();
	}

	/**
	 * Getter for mqrcContextOpenError attribute.
	 * @return mqrcContextOpenError attribute
	 */
	public int getMqrcContextOpenError() {
		return mqrcContextOpenError.getValue();
	}

	/**
	 * Setter for mqrcContextOpenError attribute.
	 * @param mqrcContextOpenError the new value of mqrcContextOpenError
	 */
	public void setMqrcContextOpenError(int mqrcContextOpenError) {
		this.mqrcContextOpenError.setValue(mqrcContextOpenError);
	}
	/**
	 * Gets the reference for attribute mqrcStrucLengthError.
	 * @return the mqrcStrucLengthError attribute reference
	 */
	public ElementaryRangeReference getMqrcStrucLengthErrorReference() {
		return mqrcStrucLengthError.getReference();
	}

	/**
	 * Getter for mqrcStrucLengthError attribute.
	 * @return mqrcStrucLengthError attribute
	 */
	public int getMqrcStrucLengthError() {
		return mqrcStrucLengthError.getValue();
	}

	/**
	 * Setter for mqrcStrucLengthError attribute.
	 * @param mqrcStrucLengthError the new value of mqrcStrucLengthError
	 */
	public void setMqrcStrucLengthError(int mqrcStrucLengthError) {
		this.mqrcStrucLengthError.setValue(mqrcStrucLengthError);
	}
	/**
	 * Gets the reference for attribute mqrcNotConnected.
	 * @return the mqrcNotConnected attribute reference
	 */
	public ElementaryRangeReference getMqrcNotConnectedReference() {
		return mqrcNotConnected.getReference();
	}

	/**
	 * Getter for mqrcNotConnected attribute.
	 * @return mqrcNotConnected attribute
	 */
	public int getMqrcNotConnected() {
		return mqrcNotConnected.getValue();
	}

	/**
	 * Setter for mqrcNotConnected attribute.
	 * @param mqrcNotConnected the new value of mqrcNotConnected
	 */
	public void setMqrcNotConnected(int mqrcNotConnected) {
		this.mqrcNotConnected.setValue(mqrcNotConnected);
	}
	/**
	 * Gets the reference for attribute mqrcNotOpen.
	 * @return the mqrcNotOpen attribute reference
	 */
	public ElementaryRangeReference getMqrcNotOpenReference() {
		return mqrcNotOpen.getReference();
	}

	/**
	 * Getter for mqrcNotOpen attribute.
	 * @return mqrcNotOpen attribute
	 */
	public int getMqrcNotOpen() {
		return mqrcNotOpen.getValue();
	}

	/**
	 * Setter for mqrcNotOpen attribute.
	 * @param mqrcNotOpen the new value of mqrcNotOpen
	 */
	public void setMqrcNotOpen(int mqrcNotOpen) {
		this.mqrcNotOpen.setValue(mqrcNotOpen);
	}
	/**
	 * Gets the reference for attribute mqrcDistributionListEmpty.
	 * @return the mqrcDistributionListEmpty attribute reference
	 */
	public ElementaryRangeReference getMqrcDistributionListEmptyReference() {
		return mqrcDistributionListEmpty.getReference();
	}

	/**
	 * Getter for mqrcDistributionListEmpty attribute.
	 * @return mqrcDistributionListEmpty attribute
	 */
	public int getMqrcDistributionListEmpty() {
		return mqrcDistributionListEmpty.getValue();
	}

	/**
	 * Setter for mqrcDistributionListEmpty attribute.
	 * @param mqrcDistributionListEmpty the new value of mqrcDistributionListEmpty
	 */
	public void setMqrcDistributionListEmpty(int mqrcDistributionListEmpty) {
		this.mqrcDistributionListEmpty.setValue(mqrcDistributionListEmpty);
	}
	/**
	 * Gets the reference for attribute mqrcInconsistentOpenOptions.
	 * @return the mqrcInconsistentOpenOptions attribute reference
	 */
	public ElementaryRangeReference getMqrcInconsistentOpenOptionsReference() {
		return mqrcInconsistentOpenOptions.getReference();
	}

	/**
	 * Getter for mqrcInconsistentOpenOptions attribute.
	 * @return mqrcInconsistentOpenOptions attribute
	 */
	public int getMqrcInconsistentOpenOptions() {
		return mqrcInconsistentOpenOptions.getValue();
	}

	/**
	 * Setter for mqrcInconsistentOpenOptions attribute.
	 * @param mqrcInconsistentOpenOptions the new value of mqrcInconsistentOpenOptions
	 */
	public void setMqrcInconsistentOpenOptions(int mqrcInconsistentOpenOptions) {
		this.mqrcInconsistentOpenOptions.setValue(mqrcInconsistentOpenOptions);
	}
	/**
	 * Gets the reference for attribute mqrcWrongVersion.
	 * @return the mqrcWrongVersion attribute reference
	 */
	public ElementaryRangeReference getMqrcWrongVersionReference() {
		return mqrcWrongVersion.getReference();
	}

	/**
	 * Getter for mqrcWrongVersion attribute.
	 * @return mqrcWrongVersion attribute
	 */
	public int getMqrcWrongVersion() {
		return mqrcWrongVersion.getValue();
	}

	/**
	 * Setter for mqrcWrongVersion attribute.
	 * @param mqrcWrongVersion the new value of mqrcWrongVersion
	 */
	public void setMqrcWrongVersion(int mqrcWrongVersion) {
		this.mqrcWrongVersion.setValue(mqrcWrongVersion);
	}
	/**
	 * Gets the reference for attribute mqrcReferenceError.
	 * @return the mqrcReferenceError attribute reference
	 */
	public ElementaryRangeReference getMqrcReferenceErrorReference() {
		return mqrcReferenceError.getReference();
	}

	/**
	 * Getter for mqrcReferenceError attribute.
	 * @return mqrcReferenceError attribute
	 */
	public int getMqrcReferenceError() {
		return mqrcReferenceError.getValue();
	}

	/**
	 * Setter for mqrcReferenceError attribute.
	 * @param mqrcReferenceError the new value of mqrcReferenceError
	 */
	public void setMqrcReferenceError(int mqrcReferenceError) {
		this.mqrcReferenceError.setValue(mqrcReferenceError);
	}
	/**
	 * Gets the reference for attribute mqrcXrNotAvailable.
	 * @return the mqrcXrNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqrcXrNotAvailableReference() {
		return mqrcXrNotAvailable.getReference();
	}

	/**
	 * Getter for mqrcXrNotAvailable attribute.
	 * @return mqrcXrNotAvailable attribute
	 */
	public int getMqrcXrNotAvailable() {
		return mqrcXrNotAvailable.getValue();
	}

	/**
	 * Setter for mqrcXrNotAvailable attribute.
	 * @param mqrcXrNotAvailable the new value of mqrcXrNotAvailable
	 */
	public void setMqrcXrNotAvailable(int mqrcXrNotAvailable) {
		this.mqrcXrNotAvailable.setValue(mqrcXrNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqrcSubJoinNotAlterable.
	 * @return the mqrcSubJoinNotAlterable attribute reference
	 */
	public ElementaryRangeReference getMqrcSubJoinNotAlterableReference() {
		return mqrcSubJoinNotAlterable.getReference();
	}

	/**
	 * Getter for mqrcSubJoinNotAlterable attribute.
	 * @return mqrcSubJoinNotAlterable attribute
	 */
	public int getMqrcSubJoinNotAlterable() {
		return mqrcSubJoinNotAlterable.getValue();
	}

	/**
	 * Setter for mqrcSubJoinNotAlterable attribute.
	 * @param mqrcSubJoinNotAlterable the new value of mqrcSubJoinNotAlterable
	 */
	public void setMqrcSubJoinNotAlterable(int mqrcSubJoinNotAlterable) {
		this.mqrcSubJoinNotAlterable.setValue(mqrcSubJoinNotAlterable);
	}
}
