package com.company.app.codate01.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqba.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqbaFirst' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to MQINQ Function<br>
 *  ****************************************************************<br>
 *  * Byte Attribute Selectors<br></p>
 * 
 * <p>About 'mqbaLast' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAdminTopicName' field, <br>
 *  * Character Attribute Selectors<br></p>
 * 
 * <p>About 'mqcaAlterationDate' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAlterationTime' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAmqpSslCipherSuites' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAmqpVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcaApplId' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAuthInfoConnName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAuthInfoDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAuthInfoName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAuthInfoOcspUrl' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAutoReorgCatalog' field, <br>
 * </p>
 * 
 * <p>About 'mqcaAutoReorgStartTime' field, <br>
 * </p>
 * 
 * <p>About 'mqcaBackoutReqQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaBaseObjectName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaBaseQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaBatchInterfaceId' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCertLabel' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCfStrucDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCfStrucName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaChannelAutoDefExit' field, <br>
 * </p>
 * 
 * <p>About 'mqcaChild' field, <br>
 * </p>
 * 
 * <p>About 'mqcaChinitServiceParm' field, <br>
 * </p>
 * 
 * <p>About 'mqcaChlauthDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCicsFileName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusterDate' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusterName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusterNamelist' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusterQMgrName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusterTime' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusterWorkloadData' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusterWorkloadExit' field, <br>
 * </p>
 * 
 * <p>About 'mqcaClusChlName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCommandInputQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCommandReplyQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCommInfoDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCommInfoName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaConnAuth' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCreationDate' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCreationTime' field, <br>
 * </p>
 * 
 * <p>About 'mqcaCustom' field, <br>
 * </p>
 * 
 * <p>About 'mqcaDeadLetterQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaDefXmitQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaDnsGroup' field, <br>
 * </p>
 * 
 * <p>About 'mqcaEnvData' field, <br>
 * </p>
 * 
 * <p>About 'mqcaFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqcaIgqUserId' field, <br>
 * </p>
 * 
 * <p>About 'mqcaInitiationQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaInstallationDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaInstallationName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaInstallationPath' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLast' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLastUsed' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapBaseDnGroups' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapBaseDnUsers' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapFindGroupField' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapGroupAttrField' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapGroupObjectClass' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapPassword' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapShortUserField' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapUserAttrField' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapUserName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLdapUserObjectClass' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLu62ArmSuffix' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLuGroupName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaLuName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaModelDurableQ' field, <br>
 * </p>
 * 
 * <p>About 'mqcaModelNonDurableQ' field, <br>
 * </p>
 * 
 * <p>About 'mqcaMonitorQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaNamelistDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaNamelistName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaNames' field, <br>
 * </p>
 * 
 * <p>About 'mqcaParent' field, <br>
 * </p>
 * 
 * <p>About 'mqcaPassTicketAppl' field, <br>
 * </p>
 * 
 * <p>About 'mqcaPolicyName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaProcessDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaProcessName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaQsgCertLabel' field, <br>
 * </p>
 * 
 * <p>About 'mqcaQsgName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaQDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaQMgrDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaQMgrIdentifier' field, <br>
 * </p>
 * 
 * <p>About 'mqcaQMgrName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaRecipientDn' field, <br>
 * </p>
 * 
 * <p>About 'mqcaRemoteQMgrName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaRemoteQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaRepositoryName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaRepositoryNamelist' field, <br>
 * </p>
 * 
 * <p>About 'mqcaResumeDate' field, <br>
 * </p>
 * 
 * <p>About 'mqcaResumeTime' field, <br>
 * </p>
 * 
 * <p>About 'mqcaServiceDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaServiceName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaServiceStartArgs' field, <br>
 * </p>
 * 
 * <p>About 'mqcaServiceStartCommand' field, <br>
 * </p>
 * 
 * <p>About 'mqcaServiceStopArgs' field, <br>
 * </p>
 * 
 * <p>About 'mqcaServiceStopCommand' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSignerDn' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSslCertIssuerName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSslCrlNamelist' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSslCryptoHardware' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSslKeyLibrary' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSslKeyMember' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSslKeyRepository' field, <br>
 * </p>
 * 
 * <p>About 'mqcaStderrDestination' field, <br>
 * </p>
 * 
 * <p>About 'mqcaStdoutDestination' field, <br>
 * </p>
 * 
 * <p>About 'mqcaStorageClass' field, <br>
 * </p>
 * 
 * <p>About 'mqcaStorageClassDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaSystemLogQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTcpName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTopicDesc' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTopicName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTopicString' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTopicStringFilter' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTpipeName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTriggerChannelName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTriggerData' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTriggerProgramName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTriggerTermId' field, <br>
 * </p>
 * 
 * <p>About 'mqcaTriggerTransId' field, <br>
 * </p>
 * 
 * <p>About 'mqcaUserData' field, <br>
 * </p>
 * 
 * <p>About 'mqcaUserList' field, <br>
 * </p>
 * 
 * <p>About 'mqcaVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqcaXcfGroupName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaXcfMemberName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaXmitQName' field, <br>
 * </p>
 * 
 * <p>About 'mqcaXrSslCipherSuites' field, <br>
 * </p>
 * 
 * <p>About 'mqcaXrVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAccountingConnOverride' field, <br>
 *  * Integer Attribute Selectors<br></p>
 * 
 * <p>About 'mqiaAccountingInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAccountingMqi' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAccountingQ' field, <br>
 * </p>
 * 
 * <p>About 'mqiaActiveChannels' field, <br>
 * </p>
 * 
 * <p>About 'mqiaActivityConnOverride' field, <br>
 * </p>
 * 
 * <p>About 'mqiaActivityRecording' field, <br>
 * </p>
 * 
 * <p>About 'mqiaActivityTrace' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAdoptnewmcaCheck' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAdoptnewmcaInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAdoptnewmcaType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAdoptContext' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAdvancedCapability' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAmqpCapability' field, <br>
 * </p>
 * 
 * <p>About 'mqiaApplType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaArchive' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAuthenticationFailDelay' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAuthenticationMethod' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAuthorityEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAuthInfoType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAutoReorganization' field, <br>
 * </p>
 * 
 * <p>About 'mqiaAutoReorgInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaBackoutThreshold' field, <br>
 * </p>
 * 
 * <p>About 'mqiaBaseType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaBatchInterfaceAuto' field, <br>
 * </p>
 * 
 * <p>About 'mqiaBridgeEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCertValPolicy' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfCfconlos' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfLevel' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfOfflduse' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfOffload' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfOffloadThreshold1' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfOffloadThreshold2' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfOffloadThreshold3' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfRecauto' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfRecover' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCfSmdsBuffers' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChannelAutoDef' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChannelAutoDefEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChannelEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCheckClientBinding' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCheckLocalBinding' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChinitAdapters' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChinitControl' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChinitDispatchers' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChinitTraceAutoStart' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChinitTraceTableSize' field, <br>
 * </p>
 * 
 * <p>About 'mqiaChlauthRecords' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClusterObjectState' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClusterPubRoute' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClusterQType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClusterWorkloadLength' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClwlMruChannels' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClwlQPriority' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClwlQRank' field, <br>
 * </p>
 * 
 * <p>About 'mqiaClwlUseq' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCmdServerAuto' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCmdServerControl' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCmdServerConvertMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCmdServerDlqMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCodedCharSetId' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCommandEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCommandLevel' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCommEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCommInfoType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaConfigurationEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCpiLevel' field, <br>
 * </p>
 * 
 * <p>About 'mqiaCurrentQDepth' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefinitionType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefBind' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefClusterXmitQType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefInputOpenOption' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefPersistence' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefPriority' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefPutResponseType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDefReadAhead' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDisplayType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDistLists' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDnsWlm' field, <br>
 * </p>
 * 
 * <p>About 'mqiaDurableSub' field, <br>
 * </p>
 * 
 * <p>About 'mqiaEncryptionAlgorithm' field, <br>
 * </p>
 * 
 * <p>About 'mqiaExpiryInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaFirst' field, <br>
 * </p>
 * 
 * <p>About 'mqiaGroupUr' field, <br>
 * </p>
 * 
 * <p>About 'mqiaHardenGetBackout' field, <br>
 * </p>
 * 
 * <p>About 'mqiaHighQDepth' field, <br>
 * </p>
 * 
 * <p>About 'mqiaIgqPutAuthority' field, <br>
 * </p>
 * 
 * <p>About 'mqiaIndexType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaInhibitEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaInhibitGet' field, <br>
 * </p>
 * 
 * <p>About 'mqiaInhibitPub' field, <br>
 * </p>
 * 
 * <p>About 'mqiaInhibitPut' field, <br>
 * </p>
 * 
 * <p>About 'mqiaInhibitSub' field, <br>
 * </p>
 * 
 * <p>About 'mqiaIntraGroupQueuing' field, <br>
 * </p>
 * 
 * <p>About 'mqiaIpAddressVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqiaKeyReuseCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLast' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLastUsed' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLdapAuthormd' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLdapNestgrp' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLdapSecureComm' field, <br>
 * </p>
 * 
 * <p>About 'mqiaListenerPortNumber' field, <br>
 * </p>
 * 
 * <p>About 'mqiaListenerTimer' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLocalEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLoggerEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaLu62Channels' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMasterAdmin' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxChannels' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxClients' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxGlobalLocks' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxHandles' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxLocalLocks' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxMsgLength' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxOpenQ' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxPriority' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxPropertiesLength' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxQDepth' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxQFileSize' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxQTriggers' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxRecoveryTasks' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxResponses' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMaxUncommittedMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMcastBridge' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMediaImageInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMediaImageLogLength' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMediaImageRecoverObj' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMediaImageRecoverQ' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMediaImageScheduling' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMonitoringAutoClussdr' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMonitoringChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMonitoringQ' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMonitorInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMsgDeliverySequence' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMsgDeqCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMsgEnqCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMsgMarkBrowseInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaMulticast' field, <br>
 * </p>
 * 
 * <p>About 'mqiaNamelistType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaNameCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaNpmClass' field, <br>
 * </p>
 * 
 * <p>About 'mqiaNpmDelivery' field, <br>
 * </p>
 * 
 * <p>About 'mqiaOpenInputCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaOpenOutputCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaOutboundPortMax' field, <br>
 * </p>
 * 
 * <p>About 'mqiaOutboundPortMin' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPagesetId' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPerformanceEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPlatform' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPmDelivery' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPolicyVersion' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPropertyControl' field, <br>
 * </p>
 * 
 * <p>About 'mqiaProtPolicyCapability' field, <br>
 * </p>
 * 
 * <p>About 'mqiaProxySub' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubsubCluster' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubsubMaxmsgRetryCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubsubMode' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubsubNpMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubsubNpResp' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubsubSyncPt' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaPubScope' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmgrCfconlos' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptConsCommsMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptConsCriticalMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptConsErrorMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptConsInfoMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptConsReorgMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptConsSystemMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptConsWarningMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptCsmtOnError' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptInternalDump' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptLogCommsMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptLogCriticalMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptLogErrorMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptLogInfoMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptLogReorgMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptLogSystemMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptLogWarningMsgs' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptTraceComms' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptTraceConversion' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptTraceMqiCalls' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptTraceReorg' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQmoptTraceSystem' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQsgDisp' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQDepthHighEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQDepthHighLimit' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQDepthLowEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQDepthLowLimit' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQDepthMaxEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQServiceInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQServiceIntervalEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaQUsers' field, <br>
 * </p>
 * 
 * <p>About 'mqiaReadAhead' field, <br>
 * </p>
 * 
 * <p>About 'mqiaReceiveTimeout' field, <br>
 * </p>
 * 
 * <p>About 'mqiaReceiveTimeoutMin' field, <br>
 * </p>
 * 
 * <p>About 'mqiaReceiveTimeoutType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaRemoteEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaResponseRestartPoint' field, <br>
 * </p>
 * 
 * <p>About 'mqiaRetentionInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaReverseDnsLookup' field, <br>
 * </p>
 * 
 * <p>About 'mqiaScope' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSecurityCase' field, <br>
 * </p>
 * 
 * <p>About 'mqiaServiceControl' field, <br>
 * </p>
 * 
 * <p>About 'mqiaServiceType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaShareability' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSharedQQMgrName' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSignatureAlgorithm' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSslEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSslFipsRequired' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSslResetCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSslTasks' field, <br>
 * </p>
 * 
 * <p>About 'mqiaStartStopEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaStatisticsAutoClussdr' field, <br>
 * </p>
 * 
 * <p>About 'mqiaStatisticsChannel' field, <br>
 * </p>
 * 
 * <p>About 'mqiaStatisticsInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaStatisticsMqi' field, <br>
 * </p>
 * 
 * <p>About 'mqiaStatisticsQ' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSubConfigurationEvent' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSubCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSubScope' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSuiteBStrength' field, <br>
 * </p>
 * 
 * <p>About 'mqiaSyncpoint' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTcpChannels' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTcpKeepAlive' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTcpStackType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTimeSinceReset' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTolerateUnprotected' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTopicDefPersistence' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTopicNodeCount' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTopicType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTraceRouteRecording' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTreeLifeTime' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTriggerControl' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTriggerDepth' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTriggerInterval' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTriggerMsgPriority' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTriggerRestart' field, <br>
 * </p>
 * 
 * <p>About 'mqiaTriggerType' field, <br>
 * </p>
 * 
 * <p>About 'mqiaUrDisp' field, <br>
 * </p>
 * 
 * <p>About 'mqiaUsage' field, <br>
 * </p>
 * 
 * <p>About 'mqiaUserList' field, <br>
 * </p>
 * 
 * <p>About 'mqiaUseDeadLetterQ' field, <br>
 * </p>
 * 
 * <p>About 'mqiaWildcardOperation' field, <br>
 * </p>
 * 
 * <p>About 'mqiaXrCapability' field, <br>
 * </p>
 * 
 * <p>About 'mqiavNotApplicable' field, <br>
 *  * Integer Attribute Values<br></p>
 * 
 * <p>About 'mqiavUndefined' field, <br>
 * </p>
 * 
 * <p>About 'mqmcbDisabled' field, <br>
 *  * CommInfo Bridge<br></p>
 * 
 * <p>About 'mqmcbEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqkeyReuseDisabled' field, <br>
 *  * Key reuse count<br></p>
 * 
 * <p>About 'mqkeyReuseUnlimited' field, <br>
 * </p>
 * 
 * <p>About 'mqgaFirst' field, <br>
 *  * Group Attribute Selectors<br></p>
 * 
 * <p>About 'mqgaLast' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqba extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to MQINQ Function
	 * ****************************************************************
	 * * Byte Attribute Selectors
	 */
	private final Elementary mqbaFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6001"));
	private final Elementary mqbaLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8000"));
	
	/**
	 * * Character Attribute Selectors
	 */
	private final Elementary mqcaAdminTopicName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2105"));
	private final Elementary mqcaAlterationDate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2027"));
	private final Elementary mqcaAlterationTime = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2028"));
	private final Elementary mqcaAmqpSslCipherSuites = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2137"));
	private final Elementary mqcaAmqpVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2136"));
	private final Elementary mqcaApplId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2001"));
	private final Elementary mqcaAuthInfoConnName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2053"));
	private final Elementary mqcaAuthInfoDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2046"));
	private final Elementary mqcaAuthInfoName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2045"));
	private final Elementary mqcaAuthInfoOcspUrl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2109"));
	private final Elementary mqcaAutoReorgCatalog = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2091"));
	private final Elementary mqcaAutoReorgStartTime = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2090"));
	private final Elementary mqcaBackoutReqQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2019"));
	private final Elementary mqcaBaseObjectName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2002"));
	private final Elementary mqcaBaseQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2002"));
	private final Elementary mqcaBatchInterfaceId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2068"));
	private final Elementary mqcaCertLabel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2121"));
	private final Elementary mqcaCfStrucDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2052"));
	private final Elementary mqcaCfStrucName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2039"));
	private final Elementary mqcaChannelAutoDefExit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2026"));
	private final Elementary mqcaChild = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2101"));
	private final Elementary mqcaChinitServiceParm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2076"));
	private final Elementary mqcaChlauthDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2118"));
	private final Elementary mqcaCicsFileName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2060"));
	private final Elementary mqcaClusterDate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2037"));
	private final Elementary mqcaClusterName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2029"));
	private final Elementary mqcaClusterNamelist = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2030"));
	private final Elementary mqcaClusterQMgrName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2031"));
	private final Elementary mqcaClusterTime = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2038"));
	private final Elementary mqcaClusterWorkloadData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2034"));
	private final Elementary mqcaClusterWorkloadExit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2033"));
	private final Elementary mqcaClusChlName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2124"));
	private final Elementary mqcaCommandInputQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2003"));
	private final Elementary mqcaCommandReplyQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2067"));
	private final Elementary mqcaCommInfoDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2111"));
	private final Elementary mqcaCommInfoName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2110"));
	private final Elementary mqcaConnAuth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2125"));
	private final Elementary mqcaCreationDate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2004"));
	private final Elementary mqcaCreationTime = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2005"));
	private final Elementary mqcaCustom = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2119"));
	private final Elementary mqcaDeadLetterQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2006"));
	private final Elementary mqcaDefXmitQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2025"));
	private final Elementary mqcaDnsGroup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2071"));
	private final Elementary mqcaEnvData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2007"));
	private final Elementary mqcaFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2001"));
	private final Elementary mqcaIgqUserId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2041"));
	private final Elementary mqcaInitiationQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2008"));
	private final Elementary mqcaInstallationDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2115"));
	private final Elementary mqcaInstallationName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2116"));
	private final Elementary mqcaInstallationPath = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2117"));
	private final Elementary mqcaLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4000"));
	private final Elementary mqcaLastUsed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2137"));
	private final Elementary mqcaLdapBaseDnGroups = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2132"));
	private final Elementary mqcaLdapBaseDnUsers = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2126"));
	private final Elementary mqcaLdapFindGroupField = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2135"));
	private final Elementary mqcaLdapGroupAttrField = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2134"));
	private final Elementary mqcaLdapGroupObjectClass = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2133"));
	private final Elementary mqcaLdapPassword = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2048"));
	private final Elementary mqcaLdapShortUserField = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2127"));
	private final Elementary mqcaLdapUserAttrField = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2129"));
	private final Elementary mqcaLdapUserName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2047"));
	private final Elementary mqcaLdapUserObjectClass = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2128"));
	private final Elementary mqcaLu62ArmSuffix = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2074"));
	private final Elementary mqcaLuGroupName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2072"));
	private final Elementary mqcaLuName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2073"));
	private final Elementary mqcaModelDurableQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2096"));
	private final Elementary mqcaModelNonDurableQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2097"));
	private final Elementary mqcaMonitorQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2066"));
	private final Elementary mqcaNamelistDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2009"));
	private final Elementary mqcaNamelistName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2010"));
	private final Elementary mqcaNames = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2020"));
	private final Elementary mqcaParent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2102"));
	private final Elementary mqcaPassTicketAppl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2086"));
	private final Elementary mqcaPolicyName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2112"));
	private final Elementary mqcaProcessDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2011"));
	private final Elementary mqcaProcessName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2012"));
	private final Elementary mqcaQsgCertLabel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2131"));
	private final Elementary mqcaQsgName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2040"));
	private final Elementary mqcaQDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2013"));
	private final Elementary mqcaQMgrDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2014"));
	private final Elementary mqcaQMgrIdentifier = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2032"));
	private final Elementary mqcaQMgrName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2015"));
	private final Elementary mqcaQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2016"));
	private final Elementary mqcaRecipientDn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2114"));
	private final Elementary mqcaRemoteQMgrName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2017"));
	private final Elementary mqcaRemoteQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2018"));
	private final Elementary mqcaRepositoryName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2035"));
	private final Elementary mqcaRepositoryNamelist = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2036"));
	private final Elementary mqcaResumeDate = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2098"));
	private final Elementary mqcaResumeTime = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2099"));
	private final Elementary mqcaServiceDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2078"));
	private final Elementary mqcaServiceName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2077"));
	private final Elementary mqcaServiceStartArgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2080"));
	private final Elementary mqcaServiceStartCommand = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2079"));
	private final Elementary mqcaServiceStopArgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2082"));
	private final Elementary mqcaServiceStopCommand = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2081"));
	private final Elementary mqcaSignerDn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2113"));
	private final Elementary mqcaSslCertIssuerName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2130"));
	private final Elementary mqcaSslCrlNamelist = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2050"));
	private final Elementary mqcaSslCryptoHardware = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2051"));
	private final Elementary mqcaSslKeyLibrary = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2069"));
	private final Elementary mqcaSslKeyMember = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2070"));
	private final Elementary mqcaSslKeyRepository = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2049"));
	private final Elementary mqcaStderrDestination = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2084"));
	private final Elementary mqcaStdoutDestination = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2083"));
	private final Elementary mqcaStorageClass = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2022"));
	private final Elementary mqcaStorageClassDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2042"));
	private final Elementary mqcaSystemLogQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2065"));
	private final Elementary mqcaTcpName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2075"));
	private final Elementary mqcaTopicDesc = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2093"));
	private final Elementary mqcaTopicName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2092"));
	private final Elementary mqcaTopicString = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2094"));
	private final Elementary mqcaTopicStringFilter = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2108"));
	private final Elementary mqcaTpipeName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2085"));
	private final Elementary mqcaTriggerChannelName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2064"));
	private final Elementary mqcaTriggerData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2023"));
	private final Elementary mqcaTriggerProgramName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2062"));
	private final Elementary mqcaTriggerTermId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2063"));
	private final Elementary mqcaTriggerTransId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2061"));
	private final Elementary mqcaUserData = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2021"));
	private final Elementary mqcaUserList = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4000"));
	private final Elementary mqcaVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2120"));
	private final Elementary mqcaXcfGroupName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2043"));
	private final Elementary mqcaXcfMemberName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2044"));
	private final Elementary mqcaXmitQName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2024"));
	private final Elementary mqcaXrSslCipherSuites = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2123"));
	private final Elementary mqcaXrVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2122"));
	
	/**
	 * * Integer Attribute Selectors
	 */
	private final Elementary mqiaAccountingConnOverride = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("136"));
	private final Elementary mqiaAccountingInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("135"));
	private final Elementary mqiaAccountingMqi = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("133"));
	private final Elementary mqiaAccountingQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("134"));
	private final Elementary mqiaActiveChannels = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("100"));
	private final Elementary mqiaActivityConnOverride = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("239"));
	private final Elementary mqiaActivityRecording = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("138"));
	private final Elementary mqiaActivityTrace = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("240"));
	private final Elementary mqiaAdoptnewmcaCheck = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("102"));
	private final Elementary mqiaAdoptnewmcaInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("104"));
	private final Elementary mqiaAdoptnewmcaType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("103"));
	private final Elementary mqiaAdoptContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("260"));
	private final Elementary mqiaAdvancedCapability = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("273"));
	private final Elementary mqiaAmqpCapability = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("265"));
	private final Elementary mqiaApplType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqiaArchive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("60"));
	private final Elementary mqiaAuthenticationFailDelay = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("259"));
	private final Elementary mqiaAuthenticationMethod = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("266"));
	private final Elementary mqiaAuthorityEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("47"));
	private final Elementary mqiaAuthInfoType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("66"));
	private final Elementary mqiaAutoReorganization = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("173"));
	private final Elementary mqiaAutoReorgInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("174"));
	private final Elementary mqiaBackoutThreshold = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("22"));
	private final Elementary mqiaBaseType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("193"));
	private final Elementary mqiaBatchInterfaceAuto = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("86"));
	private final Elementary mqiaBridgeEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("74"));
	private final Elementary mqiaCertValPolicy = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("252"));
	private final Elementary mqiaCfCfconlos = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("246"));
	private final Elementary mqiaCfLevel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("70"));
	private final Elementary mqiaCfOfflduse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("229"));
	private final Elementary mqiaCfOffload = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("224"));
	private final Elementary mqiaCfOffloadThreshold1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("225"));
	private final Elementary mqiaCfOffloadThreshold2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("226"));
	private final Elementary mqiaCfOffloadThreshold3 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("227"));
	private final Elementary mqiaCfRecauto = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("244"));
	private final Elementary mqiaCfRecover = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("71"));
	private final Elementary mqiaCfSmdsBuffers = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("228"));
	private final Elementary mqiaChannelAutoDef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("55"));
	private final Elementary mqiaChannelAutoDefEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("56"));
	private final Elementary mqiaChannelEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("73"));
	private final Elementary mqiaCheckClientBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("258"));
	private final Elementary mqiaCheckLocalBinding = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("257"));
	private final Elementary mqiaChinitAdapters = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("101"));
	private final Elementary mqiaChinitControl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("119"));
	private final Elementary mqiaChinitDispatchers = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("105"));
	private final Elementary mqiaChinitTraceAutoStart = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("117"));
	private final Elementary mqiaChinitTraceTableSize = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("118"));
	private final Elementary mqiaChlauthRecords = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("248"));
	private final Elementary mqiaClusterObjectState = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("256"));
	private final Elementary mqiaClusterPubRoute = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("255"));
	private final Elementary mqiaClusterQType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("59"));
	private final Elementary mqiaClusterWorkloadLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("58"));
	private final Elementary mqiaClwlMruChannels = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("97"));
	private final Elementary mqiaClwlQPriority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("96"));
	private final Elementary mqiaClwlQRank = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("95"));
	private final Elementary mqiaClwlUseq = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("98"));
	private final Elementary mqiaCmdServerAuto = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("87"));
	private final Elementary mqiaCmdServerControl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("120"));
	private final Elementary mqiaCmdServerConvertMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("88"));
	private final Elementary mqiaCmdServerDlqMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("89"));
	private final Elementary mqiaCodedCharSetId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqiaCommandEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("99"));
	private final Elementary mqiaCommandLevel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("31"));
	private final Elementary mqiaCommEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("232"));
	private final Elementary mqiaCommInfoType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("223"));
	private final Elementary mqiaConfigurationEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("51"));
	private final Elementary mqiaCpiLevel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("27"));
	private final Elementary mqiaCurrentQDepth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqiaDefinitionType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("7"));
	private final Elementary mqiaDefBind = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("61"));
	private final Elementary mqiaDefClusterXmitQType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("250"));
	private final Elementary mqiaDefInputOpenOption = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqiaDefPersistence = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqiaDefPriority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("6"));
	private final Elementary mqiaDefPutResponseType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("184"));
	private final Elementary mqiaDefReadAhead = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("188"));
	private final Elementary mqiaDisplayType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("262"));
	private final Elementary mqiaDistLists = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("34"));
	private final Elementary mqiaDnsWlm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("106"));
	private final Elementary mqiaDurableSub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("175"));
	private final Elementary mqiaEncryptionAlgorithm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("237"));
	private final Elementary mqiaExpiryInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("39"));
	private final Elementary mqiaFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqiaGroupUr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("221"));
	private final Elementary mqiaHardenGetBackout = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqiaHighQDepth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("36"));
	private final Elementary mqiaIgqPutAuthority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65"));
	private final Elementary mqiaIndexType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("57"));
	private final Elementary mqiaInhibitEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("48"));
	private final Elementary mqiaInhibitGet = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("9"));
	private final Elementary mqiaInhibitPub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("181"));
	private final Elementary mqiaInhibitPut = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("10"));
	private final Elementary mqiaInhibitSub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("182"));
	private final Elementary mqiaIntraGroupQueuing = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("64"));
	private final Elementary mqiaIpAddressVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("93"));
	private final Elementary mqiaKeyReuseCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("267"));
	private final Elementary mqiaLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2000"));
	private final Elementary mqiaLastUsed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("274"));
	private final Elementary mqiaLdapAuthormd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("263"));
	private final Elementary mqiaLdapNestgrp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("264"));
	private final Elementary mqiaLdapSecureComm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("261"));
	private final Elementary mqiaListenerPortNumber = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("85"));
	private final Elementary mqiaListenerTimer = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("107"));
	private final Elementary mqiaLocalEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("49"));
	private final Elementary mqiaLoggerEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("94"));
	private final Elementary mqiaLu62Channels = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("108"));
	private final Elementary mqiaMasterAdmin = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("186"));
	private final Elementary mqiaMaxChannels = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("109"));
	private final Elementary mqiaMaxClients = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("172"));
	private final Elementary mqiaMaxGlobalLocks = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("83"));
	private final Elementary mqiaMaxHandles = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("11"));
	private final Elementary mqiaMaxLocalLocks = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("84"));
	private final Elementary mqiaMaxMsgLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("13"));
	private final Elementary mqiaMaxOpenQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("80"));
	private final Elementary mqiaMaxPriority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("14"));
	private final Elementary mqiaMaxPropertiesLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("192"));
	private final Elementary mqiaMaxQDepth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("15"));
	private final Elementary mqiaMaxQFileSize = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("274"));
	private final Elementary mqiaMaxQTriggers = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("90"));
	private final Elementary mqiaMaxRecoveryTasks = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("171"));
	private final Elementary mqiaMaxResponses = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("230"));
	private final Elementary mqiaMaxUncommittedMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("33"));
	private final Elementary mqiaMcastBridge = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("233"));
	private final Elementary mqiaMediaImageInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("269"));
	private final Elementary mqiaMediaImageLogLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("270"));
	private final Elementary mqiaMediaImageRecoverObj = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("271"));
	private final Elementary mqiaMediaImageRecoverQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("272"));
	private final Elementary mqiaMediaImageScheduling = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("268"));
	private final Elementary mqiaMonitoringAutoClussdr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("124"));
	private final Elementary mqiaMonitoringChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("122"));
	private final Elementary mqiaMonitoringQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("123"));
	private final Elementary mqiaMonitorInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("81"));
	private final Elementary mqiaMsgDeliverySequence = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	private final Elementary mqiaMsgDeqCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("38"));
	private final Elementary mqiaMsgEnqCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("37"));
	private final Elementary mqiaMsgMarkBrowseInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("68"));
	private final Elementary mqiaMulticast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("176"));
	private final Elementary mqiaNamelistType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("72"));
	private final Elementary mqiaNameCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("19"));
	private final Elementary mqiaNpmClass = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("78"));
	private final Elementary mqiaNpmDelivery = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("196"));
	private final Elementary mqiaOpenInputCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("17"));
	private final Elementary mqiaOpenOutputCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("18"));
	private final Elementary mqiaOutboundPortMax = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("140"));
	private final Elementary mqiaOutboundPortMin = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("110"));
	private final Elementary mqiaPagesetId = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("62"));
	private final Elementary mqiaPerformanceEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("53"));
	private final Elementary mqiaPlatform = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("32"));
	private final Elementary mqiaPmDelivery = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("195"));
	private final Elementary mqiaPolicyVersion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("238"));
	private final Elementary mqiaPropertyControl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("190"));
	private final Elementary mqiaProtPolicyCapability = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("251"));
	private final Elementary mqiaProxySub = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("199"));
	private final Elementary mqiaPubsubCluster = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("249"));
	private final Elementary mqiaPubsubMaxmsgRetryCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("206"));
	private final Elementary mqiaPubsubMode = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("187"));
	private final Elementary mqiaPubsubNpMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("203"));
	private final Elementary mqiaPubsubNpResp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("205"));
	private final Elementary mqiaPubsubSyncPt = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("207"));
	private final Elementary mqiaPubCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("215"));
	private final Elementary mqiaPubScope = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("219"));
	private final Elementary mqiaQmgrCfconlos = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("245"));
	private final Elementary mqiaQmoptConsCommsMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("155"));
	private final Elementary mqiaQmoptConsCriticalMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("154"));
	private final Elementary mqiaQmoptConsErrorMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("153"));
	private final Elementary mqiaQmoptConsInfoMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("151"));
	private final Elementary mqiaQmoptConsReorgMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("156"));
	private final Elementary mqiaQmoptConsSystemMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("157"));
	private final Elementary mqiaQmoptConsWarningMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("152"));
	private final Elementary mqiaQmoptCsmtOnError = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("150"));
	private final Elementary mqiaQmoptInternalDump = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("170"));
	private final Elementary mqiaQmoptLogCommsMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("162"));
	private final Elementary mqiaQmoptLogCriticalMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("161"));
	private final Elementary mqiaQmoptLogErrorMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("160"));
	private final Elementary mqiaQmoptLogInfoMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("158"));
	private final Elementary mqiaQmoptLogReorgMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("163"));
	private final Elementary mqiaQmoptLogSystemMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("164"));
	private final Elementary mqiaQmoptLogWarningMsgs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("159"));
	private final Elementary mqiaQmoptTraceComms = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("166"));
	private final Elementary mqiaQmoptTraceConversion = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("168"));
	private final Elementary mqiaQmoptTraceMqiCalls = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("165"));
	private final Elementary mqiaQmoptTraceReorg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("167"));
	private final Elementary mqiaQmoptTraceSystem = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("169"));
	private final Elementary mqiaQsgDisp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("63"));
	private final Elementary mqiaQDepthHighEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("43"));
	private final Elementary mqiaQDepthHighLimit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("40"));
	private final Elementary mqiaQDepthLowEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("44"));
	private final Elementary mqiaQDepthLowLimit = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("41"));
	private final Elementary mqiaQDepthMaxEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("42"));
	private final Elementary mqiaQServiceInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("54"));
	private final Elementary mqiaQServiceIntervalEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("46"));
	private final Elementary mqiaQType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("20"));
	private final Elementary mqiaQUsers = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("82"));
	private final Elementary mqiaReadAhead = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("189"));
	private final Elementary mqiaReceiveTimeout = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("111"));
	private final Elementary mqiaReceiveTimeoutMin = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("113"));
	private final Elementary mqiaReceiveTimeoutType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("112"));
	private final Elementary mqiaRemoteEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("50"));
	private final Elementary mqiaResponseRestartPoint = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("231"));
	private final Elementary mqiaRetentionInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("21"));
	private final Elementary mqiaReverseDnsLookup = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("254"));
	private final Elementary mqiaScope = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("45"));
	private final Elementary mqiaSecurityCase = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("141"));
	private final Elementary mqiaServiceControl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("139"));
	private final Elementary mqiaServiceType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("121"));
	private final Elementary mqiaShareability = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("23"));
	private final Elementary mqiaSharedQQMgrName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("77"));
	private final Elementary mqiaSignatureAlgorithm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("236"));
	private final Elementary mqiaSslEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("75"));
	private final Elementary mqiaSslFipsRequired = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("92"));
	private final Elementary mqiaSslResetCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("76"));
	private final Elementary mqiaSslTasks = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("69"));
	private final Elementary mqiaStartStopEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("52"));
	private final Elementary mqiaStatisticsAutoClussdr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("130"));
	private final Elementary mqiaStatisticsChannel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("129"));
	private final Elementary mqiaStatisticsInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("131"));
	private final Elementary mqiaStatisticsMqi = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("127"));
	private final Elementary mqiaStatisticsQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("128"));
	private final Elementary mqiaSubConfigurationEvent = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("242"));
	private final Elementary mqiaSubCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("204"));
	private final Elementary mqiaSubScope = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("218"));
	private final Elementary mqiaSuiteBStrength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("247"));
	private final Elementary mqiaSyncpoint = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("30"));
	private final Elementary mqiaTcpChannels = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("114"));
	private final Elementary mqiaTcpKeepAlive = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("115"));
	private final Elementary mqiaTcpStackType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("116"));
	private final Elementary mqiaTimeSinceReset = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("35"));
	private final Elementary mqiaTolerateUnprotected = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("235"));
	private final Elementary mqiaTopicDefPersistence = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("185"));
	private final Elementary mqiaTopicNodeCount = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("253"));
	private final Elementary mqiaTopicType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("208"));
	private final Elementary mqiaTraceRouteRecording = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("137"));
	private final Elementary mqiaTreeLifeTime = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("183"));
	private final Elementary mqiaTriggerControl = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("24"));
	private final Elementary mqiaTriggerDepth = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("29"));
	private final Elementary mqiaTriggerInterval = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("25"));
	private final Elementary mqiaTriggerMsgPriority = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("26"));
	private final Elementary mqiaTriggerRestart = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("91"));
	private final Elementary mqiaTriggerType = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("28"));
	private final Elementary mqiaUrDisp = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("222"));
	private final Elementary mqiaUsage = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqiaUserList = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2000"));
	private final Elementary mqiaUseDeadLetterQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("234"));
	private final Elementary mqiaWildcardOperation = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("216"));
	private final Elementary mqiaXrCapability = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("243"));
	
	/**
	 * * Integer Attribute Values
	 */
	private final Elementary mqiavNotApplicable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqiavUndefined = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-2"));
	
	/**
	 * * CommInfo Bridge
	 */
	private final Elementary mqmcbDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmcbEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Key reuse count
	 */
	private final Elementary mqkeyReuseDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqkeyReuseUnlimited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Group Attribute Selectors
	 */
	private final Elementary mqgaFirst = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8001"));
	private final Elementary mqgaLast = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("9000"));
	
	/**
	 * Instantiate a new CmqvMqba with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqba(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqba bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqba(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqbaFirst.
	 * @return the mqbaFirst attribute reference
	 */
	public ElementaryRangeReference getMqbaFirstReference() {
		return mqbaFirst.getReference();
	}

	/**
	 * Getter for mqbaFirst attribute.
	 * @return mqbaFirst attribute
	 */
	public int getMqbaFirst() {
		return mqbaFirst.getValue();
	}

	/**
	 * Setter for mqbaFirst attribute.
	 * @param mqbaFirst the new value of mqbaFirst
	 */
	public void setMqbaFirst(int mqbaFirst) {
		this.mqbaFirst.setValue(mqbaFirst);
	}
	/**
	 * Gets the reference for attribute mqbaLast.
	 * @return the mqbaLast attribute reference
	 */
	public ElementaryRangeReference getMqbaLastReference() {
		return mqbaLast.getReference();
	}

	/**
	 * Getter for mqbaLast attribute.
	 * @return mqbaLast attribute
	 */
	public int getMqbaLast() {
		return mqbaLast.getValue();
	}

	/**
	 * Setter for mqbaLast attribute.
	 * @param mqbaLast the new value of mqbaLast
	 */
	public void setMqbaLast(int mqbaLast) {
		this.mqbaLast.setValue(mqbaLast);
	}
	/**
	 * Gets the reference for attribute mqcaAdminTopicName.
	 * @return the mqcaAdminTopicName attribute reference
	 */
	public ElementaryRangeReference getMqcaAdminTopicNameReference() {
		return mqcaAdminTopicName.getReference();
	}

	/**
	 * Getter for mqcaAdminTopicName attribute.
	 * @return mqcaAdminTopicName attribute
	 */
	public int getMqcaAdminTopicName() {
		return mqcaAdminTopicName.getValue();
	}

	/**
	 * Setter for mqcaAdminTopicName attribute.
	 * @param mqcaAdminTopicName the new value of mqcaAdminTopicName
	 */
	public void setMqcaAdminTopicName(int mqcaAdminTopicName) {
		this.mqcaAdminTopicName.setValue(mqcaAdminTopicName);
	}
	/**
	 * Gets the reference for attribute mqcaAlterationDate.
	 * @return the mqcaAlterationDate attribute reference
	 */
	public ElementaryRangeReference getMqcaAlterationDateReference() {
		return mqcaAlterationDate.getReference();
	}

	/**
	 * Getter for mqcaAlterationDate attribute.
	 * @return mqcaAlterationDate attribute
	 */
	public int getMqcaAlterationDate() {
		return mqcaAlterationDate.getValue();
	}

	/**
	 * Setter for mqcaAlterationDate attribute.
	 * @param mqcaAlterationDate the new value of mqcaAlterationDate
	 */
	public void setMqcaAlterationDate(int mqcaAlterationDate) {
		this.mqcaAlterationDate.setValue(mqcaAlterationDate);
	}
	/**
	 * Gets the reference for attribute mqcaAlterationTime.
	 * @return the mqcaAlterationTime attribute reference
	 */
	public ElementaryRangeReference getMqcaAlterationTimeReference() {
		return mqcaAlterationTime.getReference();
	}

	/**
	 * Getter for mqcaAlterationTime attribute.
	 * @return mqcaAlterationTime attribute
	 */
	public int getMqcaAlterationTime() {
		return mqcaAlterationTime.getValue();
	}

	/**
	 * Setter for mqcaAlterationTime attribute.
	 * @param mqcaAlterationTime the new value of mqcaAlterationTime
	 */
	public void setMqcaAlterationTime(int mqcaAlterationTime) {
		this.mqcaAlterationTime.setValue(mqcaAlterationTime);
	}
	/**
	 * Gets the reference for attribute mqcaAmqpSslCipherSuites.
	 * @return the mqcaAmqpSslCipherSuites attribute reference
	 */
	public ElementaryRangeReference getMqcaAmqpSslCipherSuitesReference() {
		return mqcaAmqpSslCipherSuites.getReference();
	}

	/**
	 * Getter for mqcaAmqpSslCipherSuites attribute.
	 * @return mqcaAmqpSslCipherSuites attribute
	 */
	public int getMqcaAmqpSslCipherSuites() {
		return mqcaAmqpSslCipherSuites.getValue();
	}

	/**
	 * Setter for mqcaAmqpSslCipherSuites attribute.
	 * @param mqcaAmqpSslCipherSuites the new value of mqcaAmqpSslCipherSuites
	 */
	public void setMqcaAmqpSslCipherSuites(int mqcaAmqpSslCipherSuites) {
		this.mqcaAmqpSslCipherSuites.setValue(mqcaAmqpSslCipherSuites);
	}
	/**
	 * Gets the reference for attribute mqcaAmqpVersion.
	 * @return the mqcaAmqpVersion attribute reference
	 */
	public ElementaryRangeReference getMqcaAmqpVersionReference() {
		return mqcaAmqpVersion.getReference();
	}

	/**
	 * Getter for mqcaAmqpVersion attribute.
	 * @return mqcaAmqpVersion attribute
	 */
	public int getMqcaAmqpVersion() {
		return mqcaAmqpVersion.getValue();
	}

	/**
	 * Setter for mqcaAmqpVersion attribute.
	 * @param mqcaAmqpVersion the new value of mqcaAmqpVersion
	 */
	public void setMqcaAmqpVersion(int mqcaAmqpVersion) {
		this.mqcaAmqpVersion.setValue(mqcaAmqpVersion);
	}
	/**
	 * Gets the reference for attribute mqcaApplId.
	 * @return the mqcaApplId attribute reference
	 */
	public ElementaryRangeReference getMqcaApplIdReference() {
		return mqcaApplId.getReference();
	}

	/**
	 * Getter for mqcaApplId attribute.
	 * @return mqcaApplId attribute
	 */
	public int getMqcaApplId() {
		return mqcaApplId.getValue();
	}

	/**
	 * Setter for mqcaApplId attribute.
	 * @param mqcaApplId the new value of mqcaApplId
	 */
	public void setMqcaApplId(int mqcaApplId) {
		this.mqcaApplId.setValue(mqcaApplId);
	}
	/**
	 * Gets the reference for attribute mqcaAuthInfoConnName.
	 * @return the mqcaAuthInfoConnName attribute reference
	 */
	public ElementaryRangeReference getMqcaAuthInfoConnNameReference() {
		return mqcaAuthInfoConnName.getReference();
	}

	/**
	 * Getter for mqcaAuthInfoConnName attribute.
	 * @return mqcaAuthInfoConnName attribute
	 */
	public int getMqcaAuthInfoConnName() {
		return mqcaAuthInfoConnName.getValue();
	}

	/**
	 * Setter for mqcaAuthInfoConnName attribute.
	 * @param mqcaAuthInfoConnName the new value of mqcaAuthInfoConnName
	 */
	public void setMqcaAuthInfoConnName(int mqcaAuthInfoConnName) {
		this.mqcaAuthInfoConnName.setValue(mqcaAuthInfoConnName);
	}
	/**
	 * Gets the reference for attribute mqcaAuthInfoDesc.
	 * @return the mqcaAuthInfoDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaAuthInfoDescReference() {
		return mqcaAuthInfoDesc.getReference();
	}

	/**
	 * Getter for mqcaAuthInfoDesc attribute.
	 * @return mqcaAuthInfoDesc attribute
	 */
	public int getMqcaAuthInfoDesc() {
		return mqcaAuthInfoDesc.getValue();
	}

	/**
	 * Setter for mqcaAuthInfoDesc attribute.
	 * @param mqcaAuthInfoDesc the new value of mqcaAuthInfoDesc
	 */
	public void setMqcaAuthInfoDesc(int mqcaAuthInfoDesc) {
		this.mqcaAuthInfoDesc.setValue(mqcaAuthInfoDesc);
	}
	/**
	 * Gets the reference for attribute mqcaAuthInfoName.
	 * @return the mqcaAuthInfoName attribute reference
	 */
	public ElementaryRangeReference getMqcaAuthInfoNameReference() {
		return mqcaAuthInfoName.getReference();
	}

	/**
	 * Getter for mqcaAuthInfoName attribute.
	 * @return mqcaAuthInfoName attribute
	 */
	public int getMqcaAuthInfoName() {
		return mqcaAuthInfoName.getValue();
	}

	/**
	 * Setter for mqcaAuthInfoName attribute.
	 * @param mqcaAuthInfoName the new value of mqcaAuthInfoName
	 */
	public void setMqcaAuthInfoName(int mqcaAuthInfoName) {
		this.mqcaAuthInfoName.setValue(mqcaAuthInfoName);
	}
	/**
	 * Gets the reference for attribute mqcaAuthInfoOcspUrl.
	 * @return the mqcaAuthInfoOcspUrl attribute reference
	 */
	public ElementaryRangeReference getMqcaAuthInfoOcspUrlReference() {
		return mqcaAuthInfoOcspUrl.getReference();
	}

	/**
	 * Getter for mqcaAuthInfoOcspUrl attribute.
	 * @return mqcaAuthInfoOcspUrl attribute
	 */
	public int getMqcaAuthInfoOcspUrl() {
		return mqcaAuthInfoOcspUrl.getValue();
	}

	/**
	 * Setter for mqcaAuthInfoOcspUrl attribute.
	 * @param mqcaAuthInfoOcspUrl the new value of mqcaAuthInfoOcspUrl
	 */
	public void setMqcaAuthInfoOcspUrl(int mqcaAuthInfoOcspUrl) {
		this.mqcaAuthInfoOcspUrl.setValue(mqcaAuthInfoOcspUrl);
	}
	/**
	 * Gets the reference for attribute mqcaAutoReorgCatalog.
	 * @return the mqcaAutoReorgCatalog attribute reference
	 */
	public ElementaryRangeReference getMqcaAutoReorgCatalogReference() {
		return mqcaAutoReorgCatalog.getReference();
	}

	/**
	 * Getter for mqcaAutoReorgCatalog attribute.
	 * @return mqcaAutoReorgCatalog attribute
	 */
	public int getMqcaAutoReorgCatalog() {
		return mqcaAutoReorgCatalog.getValue();
	}

	/**
	 * Setter for mqcaAutoReorgCatalog attribute.
	 * @param mqcaAutoReorgCatalog the new value of mqcaAutoReorgCatalog
	 */
	public void setMqcaAutoReorgCatalog(int mqcaAutoReorgCatalog) {
		this.mqcaAutoReorgCatalog.setValue(mqcaAutoReorgCatalog);
	}
	/**
	 * Gets the reference for attribute mqcaAutoReorgStartTime.
	 * @return the mqcaAutoReorgStartTime attribute reference
	 */
	public ElementaryRangeReference getMqcaAutoReorgStartTimeReference() {
		return mqcaAutoReorgStartTime.getReference();
	}

	/**
	 * Getter for mqcaAutoReorgStartTime attribute.
	 * @return mqcaAutoReorgStartTime attribute
	 */
	public int getMqcaAutoReorgStartTime() {
		return mqcaAutoReorgStartTime.getValue();
	}

	/**
	 * Setter for mqcaAutoReorgStartTime attribute.
	 * @param mqcaAutoReorgStartTime the new value of mqcaAutoReorgStartTime
	 */
	public void setMqcaAutoReorgStartTime(int mqcaAutoReorgStartTime) {
		this.mqcaAutoReorgStartTime.setValue(mqcaAutoReorgStartTime);
	}
	/**
	 * Gets the reference for attribute mqcaBackoutReqQName.
	 * @return the mqcaBackoutReqQName attribute reference
	 */
	public ElementaryRangeReference getMqcaBackoutReqQNameReference() {
		return mqcaBackoutReqQName.getReference();
	}

	/**
	 * Getter for mqcaBackoutReqQName attribute.
	 * @return mqcaBackoutReqQName attribute
	 */
	public int getMqcaBackoutReqQName() {
		return mqcaBackoutReqQName.getValue();
	}

	/**
	 * Setter for mqcaBackoutReqQName attribute.
	 * @param mqcaBackoutReqQName the new value of mqcaBackoutReqQName
	 */
	public void setMqcaBackoutReqQName(int mqcaBackoutReqQName) {
		this.mqcaBackoutReqQName.setValue(mqcaBackoutReqQName);
	}
	/**
	 * Gets the reference for attribute mqcaBaseObjectName.
	 * @return the mqcaBaseObjectName attribute reference
	 */
	public ElementaryRangeReference getMqcaBaseObjectNameReference() {
		return mqcaBaseObjectName.getReference();
	}

	/**
	 * Getter for mqcaBaseObjectName attribute.
	 * @return mqcaBaseObjectName attribute
	 */
	public int getMqcaBaseObjectName() {
		return mqcaBaseObjectName.getValue();
	}

	/**
	 * Setter for mqcaBaseObjectName attribute.
	 * @param mqcaBaseObjectName the new value of mqcaBaseObjectName
	 */
	public void setMqcaBaseObjectName(int mqcaBaseObjectName) {
		this.mqcaBaseObjectName.setValue(mqcaBaseObjectName);
	}
	/**
	 * Gets the reference for attribute mqcaBaseQName.
	 * @return the mqcaBaseQName attribute reference
	 */
	public ElementaryRangeReference getMqcaBaseQNameReference() {
		return mqcaBaseQName.getReference();
	}

	/**
	 * Getter for mqcaBaseQName attribute.
	 * @return mqcaBaseQName attribute
	 */
	public int getMqcaBaseQName() {
		return mqcaBaseQName.getValue();
	}

	/**
	 * Setter for mqcaBaseQName attribute.
	 * @param mqcaBaseQName the new value of mqcaBaseQName
	 */
	public void setMqcaBaseQName(int mqcaBaseQName) {
		this.mqcaBaseQName.setValue(mqcaBaseQName);
	}
	/**
	 * Gets the reference for attribute mqcaBatchInterfaceId.
	 * @return the mqcaBatchInterfaceId attribute reference
	 */
	public ElementaryRangeReference getMqcaBatchInterfaceIdReference() {
		return mqcaBatchInterfaceId.getReference();
	}

	/**
	 * Getter for mqcaBatchInterfaceId attribute.
	 * @return mqcaBatchInterfaceId attribute
	 */
	public int getMqcaBatchInterfaceId() {
		return mqcaBatchInterfaceId.getValue();
	}

	/**
	 * Setter for mqcaBatchInterfaceId attribute.
	 * @param mqcaBatchInterfaceId the new value of mqcaBatchInterfaceId
	 */
	public void setMqcaBatchInterfaceId(int mqcaBatchInterfaceId) {
		this.mqcaBatchInterfaceId.setValue(mqcaBatchInterfaceId);
	}
	/**
	 * Gets the reference for attribute mqcaCertLabel.
	 * @return the mqcaCertLabel attribute reference
	 */
	public ElementaryRangeReference getMqcaCertLabelReference() {
		return mqcaCertLabel.getReference();
	}

	/**
	 * Getter for mqcaCertLabel attribute.
	 * @return mqcaCertLabel attribute
	 */
	public int getMqcaCertLabel() {
		return mqcaCertLabel.getValue();
	}

	/**
	 * Setter for mqcaCertLabel attribute.
	 * @param mqcaCertLabel the new value of mqcaCertLabel
	 */
	public void setMqcaCertLabel(int mqcaCertLabel) {
		this.mqcaCertLabel.setValue(mqcaCertLabel);
	}
	/**
	 * Gets the reference for attribute mqcaCfStrucDesc.
	 * @return the mqcaCfStrucDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaCfStrucDescReference() {
		return mqcaCfStrucDesc.getReference();
	}

	/**
	 * Getter for mqcaCfStrucDesc attribute.
	 * @return mqcaCfStrucDesc attribute
	 */
	public int getMqcaCfStrucDesc() {
		return mqcaCfStrucDesc.getValue();
	}

	/**
	 * Setter for mqcaCfStrucDesc attribute.
	 * @param mqcaCfStrucDesc the new value of mqcaCfStrucDesc
	 */
	public void setMqcaCfStrucDesc(int mqcaCfStrucDesc) {
		this.mqcaCfStrucDesc.setValue(mqcaCfStrucDesc);
	}
	/**
	 * Gets the reference for attribute mqcaCfStrucName.
	 * @return the mqcaCfStrucName attribute reference
	 */
	public ElementaryRangeReference getMqcaCfStrucNameReference() {
		return mqcaCfStrucName.getReference();
	}

	/**
	 * Getter for mqcaCfStrucName attribute.
	 * @return mqcaCfStrucName attribute
	 */
	public int getMqcaCfStrucName() {
		return mqcaCfStrucName.getValue();
	}

	/**
	 * Setter for mqcaCfStrucName attribute.
	 * @param mqcaCfStrucName the new value of mqcaCfStrucName
	 */
	public void setMqcaCfStrucName(int mqcaCfStrucName) {
		this.mqcaCfStrucName.setValue(mqcaCfStrucName);
	}
	/**
	 * Gets the reference for attribute mqcaChannelAutoDefExit.
	 * @return the mqcaChannelAutoDefExit attribute reference
	 */
	public ElementaryRangeReference getMqcaChannelAutoDefExitReference() {
		return mqcaChannelAutoDefExit.getReference();
	}

	/**
	 * Getter for mqcaChannelAutoDefExit attribute.
	 * @return mqcaChannelAutoDefExit attribute
	 */
	public int getMqcaChannelAutoDefExit() {
		return mqcaChannelAutoDefExit.getValue();
	}

	/**
	 * Setter for mqcaChannelAutoDefExit attribute.
	 * @param mqcaChannelAutoDefExit the new value of mqcaChannelAutoDefExit
	 */
	public void setMqcaChannelAutoDefExit(int mqcaChannelAutoDefExit) {
		this.mqcaChannelAutoDefExit.setValue(mqcaChannelAutoDefExit);
	}
	/**
	 * Gets the reference for attribute mqcaChild.
	 * @return the mqcaChild attribute reference
	 */
	public ElementaryRangeReference getMqcaChildReference() {
		return mqcaChild.getReference();
	}

	/**
	 * Getter for mqcaChild attribute.
	 * @return mqcaChild attribute
	 */
	public int getMqcaChild() {
		return mqcaChild.getValue();
	}

	/**
	 * Setter for mqcaChild attribute.
	 * @param mqcaChild the new value of mqcaChild
	 */
	public void setMqcaChild(int mqcaChild) {
		this.mqcaChild.setValue(mqcaChild);
	}
	/**
	 * Gets the reference for attribute mqcaChinitServiceParm.
	 * @return the mqcaChinitServiceParm attribute reference
	 */
	public ElementaryRangeReference getMqcaChinitServiceParmReference() {
		return mqcaChinitServiceParm.getReference();
	}

	/**
	 * Getter for mqcaChinitServiceParm attribute.
	 * @return mqcaChinitServiceParm attribute
	 */
	public int getMqcaChinitServiceParm() {
		return mqcaChinitServiceParm.getValue();
	}

	/**
	 * Setter for mqcaChinitServiceParm attribute.
	 * @param mqcaChinitServiceParm the new value of mqcaChinitServiceParm
	 */
	public void setMqcaChinitServiceParm(int mqcaChinitServiceParm) {
		this.mqcaChinitServiceParm.setValue(mqcaChinitServiceParm);
	}
	/**
	 * Gets the reference for attribute mqcaChlauthDesc.
	 * @return the mqcaChlauthDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaChlauthDescReference() {
		return mqcaChlauthDesc.getReference();
	}

	/**
	 * Getter for mqcaChlauthDesc attribute.
	 * @return mqcaChlauthDesc attribute
	 */
	public int getMqcaChlauthDesc() {
		return mqcaChlauthDesc.getValue();
	}

	/**
	 * Setter for mqcaChlauthDesc attribute.
	 * @param mqcaChlauthDesc the new value of mqcaChlauthDesc
	 */
	public void setMqcaChlauthDesc(int mqcaChlauthDesc) {
		this.mqcaChlauthDesc.setValue(mqcaChlauthDesc);
	}
	/**
	 * Gets the reference for attribute mqcaCicsFileName.
	 * @return the mqcaCicsFileName attribute reference
	 */
	public ElementaryRangeReference getMqcaCicsFileNameReference() {
		return mqcaCicsFileName.getReference();
	}

	/**
	 * Getter for mqcaCicsFileName attribute.
	 * @return mqcaCicsFileName attribute
	 */
	public int getMqcaCicsFileName() {
		return mqcaCicsFileName.getValue();
	}

	/**
	 * Setter for mqcaCicsFileName attribute.
	 * @param mqcaCicsFileName the new value of mqcaCicsFileName
	 */
	public void setMqcaCicsFileName(int mqcaCicsFileName) {
		this.mqcaCicsFileName.setValue(mqcaCicsFileName);
	}
	/**
	 * Gets the reference for attribute mqcaClusterDate.
	 * @return the mqcaClusterDate attribute reference
	 */
	public ElementaryRangeReference getMqcaClusterDateReference() {
		return mqcaClusterDate.getReference();
	}

	/**
	 * Getter for mqcaClusterDate attribute.
	 * @return mqcaClusterDate attribute
	 */
	public int getMqcaClusterDate() {
		return mqcaClusterDate.getValue();
	}

	/**
	 * Setter for mqcaClusterDate attribute.
	 * @param mqcaClusterDate the new value of mqcaClusterDate
	 */
	public void setMqcaClusterDate(int mqcaClusterDate) {
		this.mqcaClusterDate.setValue(mqcaClusterDate);
	}
	/**
	 * Gets the reference for attribute mqcaClusterName.
	 * @return the mqcaClusterName attribute reference
	 */
	public ElementaryRangeReference getMqcaClusterNameReference() {
		return mqcaClusterName.getReference();
	}

	/**
	 * Getter for mqcaClusterName attribute.
	 * @return mqcaClusterName attribute
	 */
	public int getMqcaClusterName() {
		return mqcaClusterName.getValue();
	}

	/**
	 * Setter for mqcaClusterName attribute.
	 * @param mqcaClusterName the new value of mqcaClusterName
	 */
	public void setMqcaClusterName(int mqcaClusterName) {
		this.mqcaClusterName.setValue(mqcaClusterName);
	}
	/**
	 * Gets the reference for attribute mqcaClusterNamelist.
	 * @return the mqcaClusterNamelist attribute reference
	 */
	public ElementaryRangeReference getMqcaClusterNamelistReference() {
		return mqcaClusterNamelist.getReference();
	}

	/**
	 * Getter for mqcaClusterNamelist attribute.
	 * @return mqcaClusterNamelist attribute
	 */
	public int getMqcaClusterNamelist() {
		return mqcaClusterNamelist.getValue();
	}

	/**
	 * Setter for mqcaClusterNamelist attribute.
	 * @param mqcaClusterNamelist the new value of mqcaClusterNamelist
	 */
	public void setMqcaClusterNamelist(int mqcaClusterNamelist) {
		this.mqcaClusterNamelist.setValue(mqcaClusterNamelist);
	}
	/**
	 * Gets the reference for attribute mqcaClusterQMgrName.
	 * @return the mqcaClusterQMgrName attribute reference
	 */
	public ElementaryRangeReference getMqcaClusterQMgrNameReference() {
		return mqcaClusterQMgrName.getReference();
	}

	/**
	 * Getter for mqcaClusterQMgrName attribute.
	 * @return mqcaClusterQMgrName attribute
	 */
	public int getMqcaClusterQMgrName() {
		return mqcaClusterQMgrName.getValue();
	}

	/**
	 * Setter for mqcaClusterQMgrName attribute.
	 * @param mqcaClusterQMgrName the new value of mqcaClusterQMgrName
	 */
	public void setMqcaClusterQMgrName(int mqcaClusterQMgrName) {
		this.mqcaClusterQMgrName.setValue(mqcaClusterQMgrName);
	}
	/**
	 * Gets the reference for attribute mqcaClusterTime.
	 * @return the mqcaClusterTime attribute reference
	 */
	public ElementaryRangeReference getMqcaClusterTimeReference() {
		return mqcaClusterTime.getReference();
	}

	/**
	 * Getter for mqcaClusterTime attribute.
	 * @return mqcaClusterTime attribute
	 */
	public int getMqcaClusterTime() {
		return mqcaClusterTime.getValue();
	}

	/**
	 * Setter for mqcaClusterTime attribute.
	 * @param mqcaClusterTime the new value of mqcaClusterTime
	 */
	public void setMqcaClusterTime(int mqcaClusterTime) {
		this.mqcaClusterTime.setValue(mqcaClusterTime);
	}
	/**
	 * Gets the reference for attribute mqcaClusterWorkloadData.
	 * @return the mqcaClusterWorkloadData attribute reference
	 */
	public ElementaryRangeReference getMqcaClusterWorkloadDataReference() {
		return mqcaClusterWorkloadData.getReference();
	}

	/**
	 * Getter for mqcaClusterWorkloadData attribute.
	 * @return mqcaClusterWorkloadData attribute
	 */
	public int getMqcaClusterWorkloadData() {
		return mqcaClusterWorkloadData.getValue();
	}

	/**
	 * Setter for mqcaClusterWorkloadData attribute.
	 * @param mqcaClusterWorkloadData the new value of mqcaClusterWorkloadData
	 */
	public void setMqcaClusterWorkloadData(int mqcaClusterWorkloadData) {
		this.mqcaClusterWorkloadData.setValue(mqcaClusterWorkloadData);
	}
	/**
	 * Gets the reference for attribute mqcaClusterWorkloadExit.
	 * @return the mqcaClusterWorkloadExit attribute reference
	 */
	public ElementaryRangeReference getMqcaClusterWorkloadExitReference() {
		return mqcaClusterWorkloadExit.getReference();
	}

	/**
	 * Getter for mqcaClusterWorkloadExit attribute.
	 * @return mqcaClusterWorkloadExit attribute
	 */
	public int getMqcaClusterWorkloadExit() {
		return mqcaClusterWorkloadExit.getValue();
	}

	/**
	 * Setter for mqcaClusterWorkloadExit attribute.
	 * @param mqcaClusterWorkloadExit the new value of mqcaClusterWorkloadExit
	 */
	public void setMqcaClusterWorkloadExit(int mqcaClusterWorkloadExit) {
		this.mqcaClusterWorkloadExit.setValue(mqcaClusterWorkloadExit);
	}
	/**
	 * Gets the reference for attribute mqcaClusChlName.
	 * @return the mqcaClusChlName attribute reference
	 */
	public ElementaryRangeReference getMqcaClusChlNameReference() {
		return mqcaClusChlName.getReference();
	}

	/**
	 * Getter for mqcaClusChlName attribute.
	 * @return mqcaClusChlName attribute
	 */
	public int getMqcaClusChlName() {
		return mqcaClusChlName.getValue();
	}

	/**
	 * Setter for mqcaClusChlName attribute.
	 * @param mqcaClusChlName the new value of mqcaClusChlName
	 */
	public void setMqcaClusChlName(int mqcaClusChlName) {
		this.mqcaClusChlName.setValue(mqcaClusChlName);
	}
	/**
	 * Gets the reference for attribute mqcaCommandInputQName.
	 * @return the mqcaCommandInputQName attribute reference
	 */
	public ElementaryRangeReference getMqcaCommandInputQNameReference() {
		return mqcaCommandInputQName.getReference();
	}

	/**
	 * Getter for mqcaCommandInputQName attribute.
	 * @return mqcaCommandInputQName attribute
	 */
	public int getMqcaCommandInputQName() {
		return mqcaCommandInputQName.getValue();
	}

	/**
	 * Setter for mqcaCommandInputQName attribute.
	 * @param mqcaCommandInputQName the new value of mqcaCommandInputQName
	 */
	public void setMqcaCommandInputQName(int mqcaCommandInputQName) {
		this.mqcaCommandInputQName.setValue(mqcaCommandInputQName);
	}
	/**
	 * Gets the reference for attribute mqcaCommandReplyQName.
	 * @return the mqcaCommandReplyQName attribute reference
	 */
	public ElementaryRangeReference getMqcaCommandReplyQNameReference() {
		return mqcaCommandReplyQName.getReference();
	}

	/**
	 * Getter for mqcaCommandReplyQName attribute.
	 * @return mqcaCommandReplyQName attribute
	 */
	public int getMqcaCommandReplyQName() {
		return mqcaCommandReplyQName.getValue();
	}

	/**
	 * Setter for mqcaCommandReplyQName attribute.
	 * @param mqcaCommandReplyQName the new value of mqcaCommandReplyQName
	 */
	public void setMqcaCommandReplyQName(int mqcaCommandReplyQName) {
		this.mqcaCommandReplyQName.setValue(mqcaCommandReplyQName);
	}
	/**
	 * Gets the reference for attribute mqcaCommInfoDesc.
	 * @return the mqcaCommInfoDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaCommInfoDescReference() {
		return mqcaCommInfoDesc.getReference();
	}

	/**
	 * Getter for mqcaCommInfoDesc attribute.
	 * @return mqcaCommInfoDesc attribute
	 */
	public int getMqcaCommInfoDesc() {
		return mqcaCommInfoDesc.getValue();
	}

	/**
	 * Setter for mqcaCommInfoDesc attribute.
	 * @param mqcaCommInfoDesc the new value of mqcaCommInfoDesc
	 */
	public void setMqcaCommInfoDesc(int mqcaCommInfoDesc) {
		this.mqcaCommInfoDesc.setValue(mqcaCommInfoDesc);
	}
	/**
	 * Gets the reference for attribute mqcaCommInfoName.
	 * @return the mqcaCommInfoName attribute reference
	 */
	public ElementaryRangeReference getMqcaCommInfoNameReference() {
		return mqcaCommInfoName.getReference();
	}

	/**
	 * Getter for mqcaCommInfoName attribute.
	 * @return mqcaCommInfoName attribute
	 */
	public int getMqcaCommInfoName() {
		return mqcaCommInfoName.getValue();
	}

	/**
	 * Setter for mqcaCommInfoName attribute.
	 * @param mqcaCommInfoName the new value of mqcaCommInfoName
	 */
	public void setMqcaCommInfoName(int mqcaCommInfoName) {
		this.mqcaCommInfoName.setValue(mqcaCommInfoName);
	}
	/**
	 * Gets the reference for attribute mqcaConnAuth.
	 * @return the mqcaConnAuth attribute reference
	 */
	public ElementaryRangeReference getMqcaConnAuthReference() {
		return mqcaConnAuth.getReference();
	}

	/**
	 * Getter for mqcaConnAuth attribute.
	 * @return mqcaConnAuth attribute
	 */
	public int getMqcaConnAuth() {
		return mqcaConnAuth.getValue();
	}

	/**
	 * Setter for mqcaConnAuth attribute.
	 * @param mqcaConnAuth the new value of mqcaConnAuth
	 */
	public void setMqcaConnAuth(int mqcaConnAuth) {
		this.mqcaConnAuth.setValue(mqcaConnAuth);
	}
	/**
	 * Gets the reference for attribute mqcaCreationDate.
	 * @return the mqcaCreationDate attribute reference
	 */
	public ElementaryRangeReference getMqcaCreationDateReference() {
		return mqcaCreationDate.getReference();
	}

	/**
	 * Getter for mqcaCreationDate attribute.
	 * @return mqcaCreationDate attribute
	 */
	public int getMqcaCreationDate() {
		return mqcaCreationDate.getValue();
	}

	/**
	 * Setter for mqcaCreationDate attribute.
	 * @param mqcaCreationDate the new value of mqcaCreationDate
	 */
	public void setMqcaCreationDate(int mqcaCreationDate) {
		this.mqcaCreationDate.setValue(mqcaCreationDate);
	}
	/**
	 * Gets the reference for attribute mqcaCreationTime.
	 * @return the mqcaCreationTime attribute reference
	 */
	public ElementaryRangeReference getMqcaCreationTimeReference() {
		return mqcaCreationTime.getReference();
	}

	/**
	 * Getter for mqcaCreationTime attribute.
	 * @return mqcaCreationTime attribute
	 */
	public int getMqcaCreationTime() {
		return mqcaCreationTime.getValue();
	}

	/**
	 * Setter for mqcaCreationTime attribute.
	 * @param mqcaCreationTime the new value of mqcaCreationTime
	 */
	public void setMqcaCreationTime(int mqcaCreationTime) {
		this.mqcaCreationTime.setValue(mqcaCreationTime);
	}
	/**
	 * Gets the reference for attribute mqcaCustom.
	 * @return the mqcaCustom attribute reference
	 */
	public ElementaryRangeReference getMqcaCustomReference() {
		return mqcaCustom.getReference();
	}

	/**
	 * Getter for mqcaCustom attribute.
	 * @return mqcaCustom attribute
	 */
	public int getMqcaCustom() {
		return mqcaCustom.getValue();
	}

	/**
	 * Setter for mqcaCustom attribute.
	 * @param mqcaCustom the new value of mqcaCustom
	 */
	public void setMqcaCustom(int mqcaCustom) {
		this.mqcaCustom.setValue(mqcaCustom);
	}
	/**
	 * Gets the reference for attribute mqcaDeadLetterQName.
	 * @return the mqcaDeadLetterQName attribute reference
	 */
	public ElementaryRangeReference getMqcaDeadLetterQNameReference() {
		return mqcaDeadLetterQName.getReference();
	}

	/**
	 * Getter for mqcaDeadLetterQName attribute.
	 * @return mqcaDeadLetterQName attribute
	 */
	public int getMqcaDeadLetterQName() {
		return mqcaDeadLetterQName.getValue();
	}

	/**
	 * Setter for mqcaDeadLetterQName attribute.
	 * @param mqcaDeadLetterQName the new value of mqcaDeadLetterQName
	 */
	public void setMqcaDeadLetterQName(int mqcaDeadLetterQName) {
		this.mqcaDeadLetterQName.setValue(mqcaDeadLetterQName);
	}
	/**
	 * Gets the reference for attribute mqcaDefXmitQName.
	 * @return the mqcaDefXmitQName attribute reference
	 */
	public ElementaryRangeReference getMqcaDefXmitQNameReference() {
		return mqcaDefXmitQName.getReference();
	}

	/**
	 * Getter for mqcaDefXmitQName attribute.
	 * @return mqcaDefXmitQName attribute
	 */
	public int getMqcaDefXmitQName() {
		return mqcaDefXmitQName.getValue();
	}

	/**
	 * Setter for mqcaDefXmitQName attribute.
	 * @param mqcaDefXmitQName the new value of mqcaDefXmitQName
	 */
	public void setMqcaDefXmitQName(int mqcaDefXmitQName) {
		this.mqcaDefXmitQName.setValue(mqcaDefXmitQName);
	}
	/**
	 * Gets the reference for attribute mqcaDnsGroup.
	 * @return the mqcaDnsGroup attribute reference
	 */
	public ElementaryRangeReference getMqcaDnsGroupReference() {
		return mqcaDnsGroup.getReference();
	}

	/**
	 * Getter for mqcaDnsGroup attribute.
	 * @return mqcaDnsGroup attribute
	 */
	public int getMqcaDnsGroup() {
		return mqcaDnsGroup.getValue();
	}

	/**
	 * Setter for mqcaDnsGroup attribute.
	 * @param mqcaDnsGroup the new value of mqcaDnsGroup
	 */
	public void setMqcaDnsGroup(int mqcaDnsGroup) {
		this.mqcaDnsGroup.setValue(mqcaDnsGroup);
	}
	/**
	 * Gets the reference for attribute mqcaEnvData.
	 * @return the mqcaEnvData attribute reference
	 */
	public ElementaryRangeReference getMqcaEnvDataReference() {
		return mqcaEnvData.getReference();
	}

	/**
	 * Getter for mqcaEnvData attribute.
	 * @return mqcaEnvData attribute
	 */
	public int getMqcaEnvData() {
		return mqcaEnvData.getValue();
	}

	/**
	 * Setter for mqcaEnvData attribute.
	 * @param mqcaEnvData the new value of mqcaEnvData
	 */
	public void setMqcaEnvData(int mqcaEnvData) {
		this.mqcaEnvData.setValue(mqcaEnvData);
	}
	/**
	 * Gets the reference for attribute mqcaFirst.
	 * @return the mqcaFirst attribute reference
	 */
	public ElementaryRangeReference getMqcaFirstReference() {
		return mqcaFirst.getReference();
	}

	/**
	 * Getter for mqcaFirst attribute.
	 * @return mqcaFirst attribute
	 */
	public int getMqcaFirst() {
		return mqcaFirst.getValue();
	}

	/**
	 * Setter for mqcaFirst attribute.
	 * @param mqcaFirst the new value of mqcaFirst
	 */
	public void setMqcaFirst(int mqcaFirst) {
		this.mqcaFirst.setValue(mqcaFirst);
	}
	/**
	 * Gets the reference for attribute mqcaIgqUserId.
	 * @return the mqcaIgqUserId attribute reference
	 */
	public ElementaryRangeReference getMqcaIgqUserIdReference() {
		return mqcaIgqUserId.getReference();
	}

	/**
	 * Getter for mqcaIgqUserId attribute.
	 * @return mqcaIgqUserId attribute
	 */
	public int getMqcaIgqUserId() {
		return mqcaIgqUserId.getValue();
	}

	/**
	 * Setter for mqcaIgqUserId attribute.
	 * @param mqcaIgqUserId the new value of mqcaIgqUserId
	 */
	public void setMqcaIgqUserId(int mqcaIgqUserId) {
		this.mqcaIgqUserId.setValue(mqcaIgqUserId);
	}
	/**
	 * Gets the reference for attribute mqcaInitiationQName.
	 * @return the mqcaInitiationQName attribute reference
	 */
	public ElementaryRangeReference getMqcaInitiationQNameReference() {
		return mqcaInitiationQName.getReference();
	}

	/**
	 * Getter for mqcaInitiationQName attribute.
	 * @return mqcaInitiationQName attribute
	 */
	public int getMqcaInitiationQName() {
		return mqcaInitiationQName.getValue();
	}

	/**
	 * Setter for mqcaInitiationQName attribute.
	 * @param mqcaInitiationQName the new value of mqcaInitiationQName
	 */
	public void setMqcaInitiationQName(int mqcaInitiationQName) {
		this.mqcaInitiationQName.setValue(mqcaInitiationQName);
	}
	/**
	 * Gets the reference for attribute mqcaInstallationDesc.
	 * @return the mqcaInstallationDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaInstallationDescReference() {
		return mqcaInstallationDesc.getReference();
	}

	/**
	 * Getter for mqcaInstallationDesc attribute.
	 * @return mqcaInstallationDesc attribute
	 */
	public int getMqcaInstallationDesc() {
		return mqcaInstallationDesc.getValue();
	}

	/**
	 * Setter for mqcaInstallationDesc attribute.
	 * @param mqcaInstallationDesc the new value of mqcaInstallationDesc
	 */
	public void setMqcaInstallationDesc(int mqcaInstallationDesc) {
		this.mqcaInstallationDesc.setValue(mqcaInstallationDesc);
	}
	/**
	 * Gets the reference for attribute mqcaInstallationName.
	 * @return the mqcaInstallationName attribute reference
	 */
	public ElementaryRangeReference getMqcaInstallationNameReference() {
		return mqcaInstallationName.getReference();
	}

	/**
	 * Getter for mqcaInstallationName attribute.
	 * @return mqcaInstallationName attribute
	 */
	public int getMqcaInstallationName() {
		return mqcaInstallationName.getValue();
	}

	/**
	 * Setter for mqcaInstallationName attribute.
	 * @param mqcaInstallationName the new value of mqcaInstallationName
	 */
	public void setMqcaInstallationName(int mqcaInstallationName) {
		this.mqcaInstallationName.setValue(mqcaInstallationName);
	}
	/**
	 * Gets the reference for attribute mqcaInstallationPath.
	 * @return the mqcaInstallationPath attribute reference
	 */
	public ElementaryRangeReference getMqcaInstallationPathReference() {
		return mqcaInstallationPath.getReference();
	}

	/**
	 * Getter for mqcaInstallationPath attribute.
	 * @return mqcaInstallationPath attribute
	 */
	public int getMqcaInstallationPath() {
		return mqcaInstallationPath.getValue();
	}

	/**
	 * Setter for mqcaInstallationPath attribute.
	 * @param mqcaInstallationPath the new value of mqcaInstallationPath
	 */
	public void setMqcaInstallationPath(int mqcaInstallationPath) {
		this.mqcaInstallationPath.setValue(mqcaInstallationPath);
	}
	/**
	 * Gets the reference for attribute mqcaLast.
	 * @return the mqcaLast attribute reference
	 */
	public ElementaryRangeReference getMqcaLastReference() {
		return mqcaLast.getReference();
	}

	/**
	 * Getter for mqcaLast attribute.
	 * @return mqcaLast attribute
	 */
	public int getMqcaLast() {
		return mqcaLast.getValue();
	}

	/**
	 * Setter for mqcaLast attribute.
	 * @param mqcaLast the new value of mqcaLast
	 */
	public void setMqcaLast(int mqcaLast) {
		this.mqcaLast.setValue(mqcaLast);
	}
	/**
	 * Gets the reference for attribute mqcaLastUsed.
	 * @return the mqcaLastUsed attribute reference
	 */
	public ElementaryRangeReference getMqcaLastUsedReference() {
		return mqcaLastUsed.getReference();
	}

	/**
	 * Getter for mqcaLastUsed attribute.
	 * @return mqcaLastUsed attribute
	 */
	public int getMqcaLastUsed() {
		return mqcaLastUsed.getValue();
	}

	/**
	 * Setter for mqcaLastUsed attribute.
	 * @param mqcaLastUsed the new value of mqcaLastUsed
	 */
	public void setMqcaLastUsed(int mqcaLastUsed) {
		this.mqcaLastUsed.setValue(mqcaLastUsed);
	}
	/**
	 * Gets the reference for attribute mqcaLdapBaseDnGroups.
	 * @return the mqcaLdapBaseDnGroups attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapBaseDnGroupsReference() {
		return mqcaLdapBaseDnGroups.getReference();
	}

	/**
	 * Getter for mqcaLdapBaseDnGroups attribute.
	 * @return mqcaLdapBaseDnGroups attribute
	 */
	public int getMqcaLdapBaseDnGroups() {
		return mqcaLdapBaseDnGroups.getValue();
	}

	/**
	 * Setter for mqcaLdapBaseDnGroups attribute.
	 * @param mqcaLdapBaseDnGroups the new value of mqcaLdapBaseDnGroups
	 */
	public void setMqcaLdapBaseDnGroups(int mqcaLdapBaseDnGroups) {
		this.mqcaLdapBaseDnGroups.setValue(mqcaLdapBaseDnGroups);
	}
	/**
	 * Gets the reference for attribute mqcaLdapBaseDnUsers.
	 * @return the mqcaLdapBaseDnUsers attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapBaseDnUsersReference() {
		return mqcaLdapBaseDnUsers.getReference();
	}

	/**
	 * Getter for mqcaLdapBaseDnUsers attribute.
	 * @return mqcaLdapBaseDnUsers attribute
	 */
	public int getMqcaLdapBaseDnUsers() {
		return mqcaLdapBaseDnUsers.getValue();
	}

	/**
	 * Setter for mqcaLdapBaseDnUsers attribute.
	 * @param mqcaLdapBaseDnUsers the new value of mqcaLdapBaseDnUsers
	 */
	public void setMqcaLdapBaseDnUsers(int mqcaLdapBaseDnUsers) {
		this.mqcaLdapBaseDnUsers.setValue(mqcaLdapBaseDnUsers);
	}
	/**
	 * Gets the reference for attribute mqcaLdapFindGroupField.
	 * @return the mqcaLdapFindGroupField attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapFindGroupFieldReference() {
		return mqcaLdapFindGroupField.getReference();
	}

	/**
	 * Getter for mqcaLdapFindGroupField attribute.
	 * @return mqcaLdapFindGroupField attribute
	 */
	public int getMqcaLdapFindGroupField() {
		return mqcaLdapFindGroupField.getValue();
	}

	/**
	 * Setter for mqcaLdapFindGroupField attribute.
	 * @param mqcaLdapFindGroupField the new value of mqcaLdapFindGroupField
	 */
	public void setMqcaLdapFindGroupField(int mqcaLdapFindGroupField) {
		this.mqcaLdapFindGroupField.setValue(mqcaLdapFindGroupField);
	}
	/**
	 * Gets the reference for attribute mqcaLdapGroupAttrField.
	 * @return the mqcaLdapGroupAttrField attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapGroupAttrFieldReference() {
		return mqcaLdapGroupAttrField.getReference();
	}

	/**
	 * Getter for mqcaLdapGroupAttrField attribute.
	 * @return mqcaLdapGroupAttrField attribute
	 */
	public int getMqcaLdapGroupAttrField() {
		return mqcaLdapGroupAttrField.getValue();
	}

	/**
	 * Setter for mqcaLdapGroupAttrField attribute.
	 * @param mqcaLdapGroupAttrField the new value of mqcaLdapGroupAttrField
	 */
	public void setMqcaLdapGroupAttrField(int mqcaLdapGroupAttrField) {
		this.mqcaLdapGroupAttrField.setValue(mqcaLdapGroupAttrField);
	}
	/**
	 * Gets the reference for attribute mqcaLdapGroupObjectClass.
	 * @return the mqcaLdapGroupObjectClass attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapGroupObjectClassReference() {
		return mqcaLdapGroupObjectClass.getReference();
	}

	/**
	 * Getter for mqcaLdapGroupObjectClass attribute.
	 * @return mqcaLdapGroupObjectClass attribute
	 */
	public int getMqcaLdapGroupObjectClass() {
		return mqcaLdapGroupObjectClass.getValue();
	}

	/**
	 * Setter for mqcaLdapGroupObjectClass attribute.
	 * @param mqcaLdapGroupObjectClass the new value of mqcaLdapGroupObjectClass
	 */
	public void setMqcaLdapGroupObjectClass(int mqcaLdapGroupObjectClass) {
		this.mqcaLdapGroupObjectClass.setValue(mqcaLdapGroupObjectClass);
	}
	/**
	 * Gets the reference for attribute mqcaLdapPassword.
	 * @return the mqcaLdapPassword attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapPasswordReference() {
		return mqcaLdapPassword.getReference();
	}

	/**
	 * Getter for mqcaLdapPassword attribute.
	 * @return mqcaLdapPassword attribute
	 */
	public int getMqcaLdapPassword() {
		return mqcaLdapPassword.getValue();
	}

	/**
	 * Setter for mqcaLdapPassword attribute.
	 * @param mqcaLdapPassword the new value of mqcaLdapPassword
	 */
	public void setMqcaLdapPassword(int mqcaLdapPassword) {
		this.mqcaLdapPassword.setValue(mqcaLdapPassword);
	}
	/**
	 * Gets the reference for attribute mqcaLdapShortUserField.
	 * @return the mqcaLdapShortUserField attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapShortUserFieldReference() {
		return mqcaLdapShortUserField.getReference();
	}

	/**
	 * Getter for mqcaLdapShortUserField attribute.
	 * @return mqcaLdapShortUserField attribute
	 */
	public int getMqcaLdapShortUserField() {
		return mqcaLdapShortUserField.getValue();
	}

	/**
	 * Setter for mqcaLdapShortUserField attribute.
	 * @param mqcaLdapShortUserField the new value of mqcaLdapShortUserField
	 */
	public void setMqcaLdapShortUserField(int mqcaLdapShortUserField) {
		this.mqcaLdapShortUserField.setValue(mqcaLdapShortUserField);
	}
	/**
	 * Gets the reference for attribute mqcaLdapUserAttrField.
	 * @return the mqcaLdapUserAttrField attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapUserAttrFieldReference() {
		return mqcaLdapUserAttrField.getReference();
	}

	/**
	 * Getter for mqcaLdapUserAttrField attribute.
	 * @return mqcaLdapUserAttrField attribute
	 */
	public int getMqcaLdapUserAttrField() {
		return mqcaLdapUserAttrField.getValue();
	}

	/**
	 * Setter for mqcaLdapUserAttrField attribute.
	 * @param mqcaLdapUserAttrField the new value of mqcaLdapUserAttrField
	 */
	public void setMqcaLdapUserAttrField(int mqcaLdapUserAttrField) {
		this.mqcaLdapUserAttrField.setValue(mqcaLdapUserAttrField);
	}
	/**
	 * Gets the reference for attribute mqcaLdapUserName.
	 * @return the mqcaLdapUserName attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapUserNameReference() {
		return mqcaLdapUserName.getReference();
	}

	/**
	 * Getter for mqcaLdapUserName attribute.
	 * @return mqcaLdapUserName attribute
	 */
	public int getMqcaLdapUserName() {
		return mqcaLdapUserName.getValue();
	}

	/**
	 * Setter for mqcaLdapUserName attribute.
	 * @param mqcaLdapUserName the new value of mqcaLdapUserName
	 */
	public void setMqcaLdapUserName(int mqcaLdapUserName) {
		this.mqcaLdapUserName.setValue(mqcaLdapUserName);
	}
	/**
	 * Gets the reference for attribute mqcaLdapUserObjectClass.
	 * @return the mqcaLdapUserObjectClass attribute reference
	 */
	public ElementaryRangeReference getMqcaLdapUserObjectClassReference() {
		return mqcaLdapUserObjectClass.getReference();
	}

	/**
	 * Getter for mqcaLdapUserObjectClass attribute.
	 * @return mqcaLdapUserObjectClass attribute
	 */
	public int getMqcaLdapUserObjectClass() {
		return mqcaLdapUserObjectClass.getValue();
	}

	/**
	 * Setter for mqcaLdapUserObjectClass attribute.
	 * @param mqcaLdapUserObjectClass the new value of mqcaLdapUserObjectClass
	 */
	public void setMqcaLdapUserObjectClass(int mqcaLdapUserObjectClass) {
		this.mqcaLdapUserObjectClass.setValue(mqcaLdapUserObjectClass);
	}
	/**
	 * Gets the reference for attribute mqcaLu62ArmSuffix.
	 * @return the mqcaLu62ArmSuffix attribute reference
	 */
	public ElementaryRangeReference getMqcaLu62ArmSuffixReference() {
		return mqcaLu62ArmSuffix.getReference();
	}

	/**
	 * Getter for mqcaLu62ArmSuffix attribute.
	 * @return mqcaLu62ArmSuffix attribute
	 */
	public int getMqcaLu62ArmSuffix() {
		return mqcaLu62ArmSuffix.getValue();
	}

	/**
	 * Setter for mqcaLu62ArmSuffix attribute.
	 * @param mqcaLu62ArmSuffix the new value of mqcaLu62ArmSuffix
	 */
	public void setMqcaLu62ArmSuffix(int mqcaLu62ArmSuffix) {
		this.mqcaLu62ArmSuffix.setValue(mqcaLu62ArmSuffix);
	}
	/**
	 * Gets the reference for attribute mqcaLuGroupName.
	 * @return the mqcaLuGroupName attribute reference
	 */
	public ElementaryRangeReference getMqcaLuGroupNameReference() {
		return mqcaLuGroupName.getReference();
	}

	/**
	 * Getter for mqcaLuGroupName attribute.
	 * @return mqcaLuGroupName attribute
	 */
	public int getMqcaLuGroupName() {
		return mqcaLuGroupName.getValue();
	}

	/**
	 * Setter for mqcaLuGroupName attribute.
	 * @param mqcaLuGroupName the new value of mqcaLuGroupName
	 */
	public void setMqcaLuGroupName(int mqcaLuGroupName) {
		this.mqcaLuGroupName.setValue(mqcaLuGroupName);
	}
	/**
	 * Gets the reference for attribute mqcaLuName.
	 * @return the mqcaLuName attribute reference
	 */
	public ElementaryRangeReference getMqcaLuNameReference() {
		return mqcaLuName.getReference();
	}

	/**
	 * Getter for mqcaLuName attribute.
	 * @return mqcaLuName attribute
	 */
	public int getMqcaLuName() {
		return mqcaLuName.getValue();
	}

	/**
	 * Setter for mqcaLuName attribute.
	 * @param mqcaLuName the new value of mqcaLuName
	 */
	public void setMqcaLuName(int mqcaLuName) {
		this.mqcaLuName.setValue(mqcaLuName);
	}
	/**
	 * Gets the reference for attribute mqcaModelDurableQ.
	 * @return the mqcaModelDurableQ attribute reference
	 */
	public ElementaryRangeReference getMqcaModelDurableQReference() {
		return mqcaModelDurableQ.getReference();
	}

	/**
	 * Getter for mqcaModelDurableQ attribute.
	 * @return mqcaModelDurableQ attribute
	 */
	public int getMqcaModelDurableQ() {
		return mqcaModelDurableQ.getValue();
	}

	/**
	 * Setter for mqcaModelDurableQ attribute.
	 * @param mqcaModelDurableQ the new value of mqcaModelDurableQ
	 */
	public void setMqcaModelDurableQ(int mqcaModelDurableQ) {
		this.mqcaModelDurableQ.setValue(mqcaModelDurableQ);
	}
	/**
	 * Gets the reference for attribute mqcaModelNonDurableQ.
	 * @return the mqcaModelNonDurableQ attribute reference
	 */
	public ElementaryRangeReference getMqcaModelNonDurableQReference() {
		return mqcaModelNonDurableQ.getReference();
	}

	/**
	 * Getter for mqcaModelNonDurableQ attribute.
	 * @return mqcaModelNonDurableQ attribute
	 */
	public int getMqcaModelNonDurableQ() {
		return mqcaModelNonDurableQ.getValue();
	}

	/**
	 * Setter for mqcaModelNonDurableQ attribute.
	 * @param mqcaModelNonDurableQ the new value of mqcaModelNonDurableQ
	 */
	public void setMqcaModelNonDurableQ(int mqcaModelNonDurableQ) {
		this.mqcaModelNonDurableQ.setValue(mqcaModelNonDurableQ);
	}
	/**
	 * Gets the reference for attribute mqcaMonitorQName.
	 * @return the mqcaMonitorQName attribute reference
	 */
	public ElementaryRangeReference getMqcaMonitorQNameReference() {
		return mqcaMonitorQName.getReference();
	}

	/**
	 * Getter for mqcaMonitorQName attribute.
	 * @return mqcaMonitorQName attribute
	 */
	public int getMqcaMonitorQName() {
		return mqcaMonitorQName.getValue();
	}

	/**
	 * Setter for mqcaMonitorQName attribute.
	 * @param mqcaMonitorQName the new value of mqcaMonitorQName
	 */
	public void setMqcaMonitorQName(int mqcaMonitorQName) {
		this.mqcaMonitorQName.setValue(mqcaMonitorQName);
	}
	/**
	 * Gets the reference for attribute mqcaNamelistDesc.
	 * @return the mqcaNamelistDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaNamelistDescReference() {
		return mqcaNamelistDesc.getReference();
	}

	/**
	 * Getter for mqcaNamelistDesc attribute.
	 * @return mqcaNamelistDesc attribute
	 */
	public int getMqcaNamelistDesc() {
		return mqcaNamelistDesc.getValue();
	}

	/**
	 * Setter for mqcaNamelistDesc attribute.
	 * @param mqcaNamelistDesc the new value of mqcaNamelistDesc
	 */
	public void setMqcaNamelistDesc(int mqcaNamelistDesc) {
		this.mqcaNamelistDesc.setValue(mqcaNamelistDesc);
	}
	/**
	 * Gets the reference for attribute mqcaNamelistName.
	 * @return the mqcaNamelistName attribute reference
	 */
	public ElementaryRangeReference getMqcaNamelistNameReference() {
		return mqcaNamelistName.getReference();
	}

	/**
	 * Getter for mqcaNamelistName attribute.
	 * @return mqcaNamelistName attribute
	 */
	public int getMqcaNamelistName() {
		return mqcaNamelistName.getValue();
	}

	/**
	 * Setter for mqcaNamelistName attribute.
	 * @param mqcaNamelistName the new value of mqcaNamelistName
	 */
	public void setMqcaNamelistName(int mqcaNamelistName) {
		this.mqcaNamelistName.setValue(mqcaNamelistName);
	}
	/**
	 * Gets the reference for attribute mqcaNames.
	 * @return the mqcaNames attribute reference
	 */
	public ElementaryRangeReference getMqcaNamesReference() {
		return mqcaNames.getReference();
	}

	/**
	 * Getter for mqcaNames attribute.
	 * @return mqcaNames attribute
	 */
	public int getMqcaNames() {
		return mqcaNames.getValue();
	}

	/**
	 * Setter for mqcaNames attribute.
	 * @param mqcaNames the new value of mqcaNames
	 */
	public void setMqcaNames(int mqcaNames) {
		this.mqcaNames.setValue(mqcaNames);
	}
	/**
	 * Gets the reference for attribute mqcaParent.
	 * @return the mqcaParent attribute reference
	 */
	public ElementaryRangeReference getMqcaParentReference() {
		return mqcaParent.getReference();
	}

	/**
	 * Getter for mqcaParent attribute.
	 * @return mqcaParent attribute
	 */
	public int getMqcaParent() {
		return mqcaParent.getValue();
	}

	/**
	 * Setter for mqcaParent attribute.
	 * @param mqcaParent the new value of mqcaParent
	 */
	public void setMqcaParent(int mqcaParent) {
		this.mqcaParent.setValue(mqcaParent);
	}
	/**
	 * Gets the reference for attribute mqcaPassTicketAppl.
	 * @return the mqcaPassTicketAppl attribute reference
	 */
	public ElementaryRangeReference getMqcaPassTicketApplReference() {
		return mqcaPassTicketAppl.getReference();
	}

	/**
	 * Getter for mqcaPassTicketAppl attribute.
	 * @return mqcaPassTicketAppl attribute
	 */
	public int getMqcaPassTicketAppl() {
		return mqcaPassTicketAppl.getValue();
	}

	/**
	 * Setter for mqcaPassTicketAppl attribute.
	 * @param mqcaPassTicketAppl the new value of mqcaPassTicketAppl
	 */
	public void setMqcaPassTicketAppl(int mqcaPassTicketAppl) {
		this.mqcaPassTicketAppl.setValue(mqcaPassTicketAppl);
	}
	/**
	 * Gets the reference for attribute mqcaPolicyName.
	 * @return the mqcaPolicyName attribute reference
	 */
	public ElementaryRangeReference getMqcaPolicyNameReference() {
		return mqcaPolicyName.getReference();
	}

	/**
	 * Getter for mqcaPolicyName attribute.
	 * @return mqcaPolicyName attribute
	 */
	public int getMqcaPolicyName() {
		return mqcaPolicyName.getValue();
	}

	/**
	 * Setter for mqcaPolicyName attribute.
	 * @param mqcaPolicyName the new value of mqcaPolicyName
	 */
	public void setMqcaPolicyName(int mqcaPolicyName) {
		this.mqcaPolicyName.setValue(mqcaPolicyName);
	}
	/**
	 * Gets the reference for attribute mqcaProcessDesc.
	 * @return the mqcaProcessDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaProcessDescReference() {
		return mqcaProcessDesc.getReference();
	}

	/**
	 * Getter for mqcaProcessDesc attribute.
	 * @return mqcaProcessDesc attribute
	 */
	public int getMqcaProcessDesc() {
		return mqcaProcessDesc.getValue();
	}

	/**
	 * Setter for mqcaProcessDesc attribute.
	 * @param mqcaProcessDesc the new value of mqcaProcessDesc
	 */
	public void setMqcaProcessDesc(int mqcaProcessDesc) {
		this.mqcaProcessDesc.setValue(mqcaProcessDesc);
	}
	/**
	 * Gets the reference for attribute mqcaProcessName.
	 * @return the mqcaProcessName attribute reference
	 */
	public ElementaryRangeReference getMqcaProcessNameReference() {
		return mqcaProcessName.getReference();
	}

	/**
	 * Getter for mqcaProcessName attribute.
	 * @return mqcaProcessName attribute
	 */
	public int getMqcaProcessName() {
		return mqcaProcessName.getValue();
	}

	/**
	 * Setter for mqcaProcessName attribute.
	 * @param mqcaProcessName the new value of mqcaProcessName
	 */
	public void setMqcaProcessName(int mqcaProcessName) {
		this.mqcaProcessName.setValue(mqcaProcessName);
	}
	/**
	 * Gets the reference for attribute mqcaQsgCertLabel.
	 * @return the mqcaQsgCertLabel attribute reference
	 */
	public ElementaryRangeReference getMqcaQsgCertLabelReference() {
		return mqcaQsgCertLabel.getReference();
	}

	/**
	 * Getter for mqcaQsgCertLabel attribute.
	 * @return mqcaQsgCertLabel attribute
	 */
	public int getMqcaQsgCertLabel() {
		return mqcaQsgCertLabel.getValue();
	}

	/**
	 * Setter for mqcaQsgCertLabel attribute.
	 * @param mqcaQsgCertLabel the new value of mqcaQsgCertLabel
	 */
	public void setMqcaQsgCertLabel(int mqcaQsgCertLabel) {
		this.mqcaQsgCertLabel.setValue(mqcaQsgCertLabel);
	}
	/**
	 * Gets the reference for attribute mqcaQsgName.
	 * @return the mqcaQsgName attribute reference
	 */
	public ElementaryRangeReference getMqcaQsgNameReference() {
		return mqcaQsgName.getReference();
	}

	/**
	 * Getter for mqcaQsgName attribute.
	 * @return mqcaQsgName attribute
	 */
	public int getMqcaQsgName() {
		return mqcaQsgName.getValue();
	}

	/**
	 * Setter for mqcaQsgName attribute.
	 * @param mqcaQsgName the new value of mqcaQsgName
	 */
	public void setMqcaQsgName(int mqcaQsgName) {
		this.mqcaQsgName.setValue(mqcaQsgName);
	}
	/**
	 * Gets the reference for attribute mqcaQDesc.
	 * @return the mqcaQDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaQDescReference() {
		return mqcaQDesc.getReference();
	}

	/**
	 * Getter for mqcaQDesc attribute.
	 * @return mqcaQDesc attribute
	 */
	public int getMqcaQDesc() {
		return mqcaQDesc.getValue();
	}

	/**
	 * Setter for mqcaQDesc attribute.
	 * @param mqcaQDesc the new value of mqcaQDesc
	 */
	public void setMqcaQDesc(int mqcaQDesc) {
		this.mqcaQDesc.setValue(mqcaQDesc);
	}
	/**
	 * Gets the reference for attribute mqcaQMgrDesc.
	 * @return the mqcaQMgrDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaQMgrDescReference() {
		return mqcaQMgrDesc.getReference();
	}

	/**
	 * Getter for mqcaQMgrDesc attribute.
	 * @return mqcaQMgrDesc attribute
	 */
	public int getMqcaQMgrDesc() {
		return mqcaQMgrDesc.getValue();
	}

	/**
	 * Setter for mqcaQMgrDesc attribute.
	 * @param mqcaQMgrDesc the new value of mqcaQMgrDesc
	 */
	public void setMqcaQMgrDesc(int mqcaQMgrDesc) {
		this.mqcaQMgrDesc.setValue(mqcaQMgrDesc);
	}
	/**
	 * Gets the reference for attribute mqcaQMgrIdentifier.
	 * @return the mqcaQMgrIdentifier attribute reference
	 */
	public ElementaryRangeReference getMqcaQMgrIdentifierReference() {
		return mqcaQMgrIdentifier.getReference();
	}

	/**
	 * Getter for mqcaQMgrIdentifier attribute.
	 * @return mqcaQMgrIdentifier attribute
	 */
	public int getMqcaQMgrIdentifier() {
		return mqcaQMgrIdentifier.getValue();
	}

	/**
	 * Setter for mqcaQMgrIdentifier attribute.
	 * @param mqcaQMgrIdentifier the new value of mqcaQMgrIdentifier
	 */
	public void setMqcaQMgrIdentifier(int mqcaQMgrIdentifier) {
		this.mqcaQMgrIdentifier.setValue(mqcaQMgrIdentifier);
	}
	/**
	 * Gets the reference for attribute mqcaQMgrName.
	 * @return the mqcaQMgrName attribute reference
	 */
	public ElementaryRangeReference getMqcaQMgrNameReference() {
		return mqcaQMgrName.getReference();
	}

	/**
	 * Getter for mqcaQMgrName attribute.
	 * @return mqcaQMgrName attribute
	 */
	public int getMqcaQMgrName() {
		return mqcaQMgrName.getValue();
	}

	/**
	 * Setter for mqcaQMgrName attribute.
	 * @param mqcaQMgrName the new value of mqcaQMgrName
	 */
	public void setMqcaQMgrName(int mqcaQMgrName) {
		this.mqcaQMgrName.setValue(mqcaQMgrName);
	}
	/**
	 * Gets the reference for attribute mqcaQName.
	 * @return the mqcaQName attribute reference
	 */
	public ElementaryRangeReference getMqcaQNameReference() {
		return mqcaQName.getReference();
	}

	/**
	 * Getter for mqcaQName attribute.
	 * @return mqcaQName attribute
	 */
	public int getMqcaQName() {
		return mqcaQName.getValue();
	}

	/**
	 * Setter for mqcaQName attribute.
	 * @param mqcaQName the new value of mqcaQName
	 */
	public void setMqcaQName(int mqcaQName) {
		this.mqcaQName.setValue(mqcaQName);
	}
	/**
	 * Gets the reference for attribute mqcaRecipientDn.
	 * @return the mqcaRecipientDn attribute reference
	 */
	public ElementaryRangeReference getMqcaRecipientDnReference() {
		return mqcaRecipientDn.getReference();
	}

	/**
	 * Getter for mqcaRecipientDn attribute.
	 * @return mqcaRecipientDn attribute
	 */
	public int getMqcaRecipientDn() {
		return mqcaRecipientDn.getValue();
	}

	/**
	 * Setter for mqcaRecipientDn attribute.
	 * @param mqcaRecipientDn the new value of mqcaRecipientDn
	 */
	public void setMqcaRecipientDn(int mqcaRecipientDn) {
		this.mqcaRecipientDn.setValue(mqcaRecipientDn);
	}
	/**
	 * Gets the reference for attribute mqcaRemoteQMgrName.
	 * @return the mqcaRemoteQMgrName attribute reference
	 */
	public ElementaryRangeReference getMqcaRemoteQMgrNameReference() {
		return mqcaRemoteQMgrName.getReference();
	}

	/**
	 * Getter for mqcaRemoteQMgrName attribute.
	 * @return mqcaRemoteQMgrName attribute
	 */
	public int getMqcaRemoteQMgrName() {
		return mqcaRemoteQMgrName.getValue();
	}

	/**
	 * Setter for mqcaRemoteQMgrName attribute.
	 * @param mqcaRemoteQMgrName the new value of mqcaRemoteQMgrName
	 */
	public void setMqcaRemoteQMgrName(int mqcaRemoteQMgrName) {
		this.mqcaRemoteQMgrName.setValue(mqcaRemoteQMgrName);
	}
	/**
	 * Gets the reference for attribute mqcaRemoteQName.
	 * @return the mqcaRemoteQName attribute reference
	 */
	public ElementaryRangeReference getMqcaRemoteQNameReference() {
		return mqcaRemoteQName.getReference();
	}

	/**
	 * Getter for mqcaRemoteQName attribute.
	 * @return mqcaRemoteQName attribute
	 */
	public int getMqcaRemoteQName() {
		return mqcaRemoteQName.getValue();
	}

	/**
	 * Setter for mqcaRemoteQName attribute.
	 * @param mqcaRemoteQName the new value of mqcaRemoteQName
	 */
	public void setMqcaRemoteQName(int mqcaRemoteQName) {
		this.mqcaRemoteQName.setValue(mqcaRemoteQName);
	}
	/**
	 * Gets the reference for attribute mqcaRepositoryName.
	 * @return the mqcaRepositoryName attribute reference
	 */
	public ElementaryRangeReference getMqcaRepositoryNameReference() {
		return mqcaRepositoryName.getReference();
	}

	/**
	 * Getter for mqcaRepositoryName attribute.
	 * @return mqcaRepositoryName attribute
	 */
	public int getMqcaRepositoryName() {
		return mqcaRepositoryName.getValue();
	}

	/**
	 * Setter for mqcaRepositoryName attribute.
	 * @param mqcaRepositoryName the new value of mqcaRepositoryName
	 */
	public void setMqcaRepositoryName(int mqcaRepositoryName) {
		this.mqcaRepositoryName.setValue(mqcaRepositoryName);
	}
	/**
	 * Gets the reference for attribute mqcaRepositoryNamelist.
	 * @return the mqcaRepositoryNamelist attribute reference
	 */
	public ElementaryRangeReference getMqcaRepositoryNamelistReference() {
		return mqcaRepositoryNamelist.getReference();
	}

	/**
	 * Getter for mqcaRepositoryNamelist attribute.
	 * @return mqcaRepositoryNamelist attribute
	 */
	public int getMqcaRepositoryNamelist() {
		return mqcaRepositoryNamelist.getValue();
	}

	/**
	 * Setter for mqcaRepositoryNamelist attribute.
	 * @param mqcaRepositoryNamelist the new value of mqcaRepositoryNamelist
	 */
	public void setMqcaRepositoryNamelist(int mqcaRepositoryNamelist) {
		this.mqcaRepositoryNamelist.setValue(mqcaRepositoryNamelist);
	}
	/**
	 * Gets the reference for attribute mqcaResumeDate.
	 * @return the mqcaResumeDate attribute reference
	 */
	public ElementaryRangeReference getMqcaResumeDateReference() {
		return mqcaResumeDate.getReference();
	}

	/**
	 * Getter for mqcaResumeDate attribute.
	 * @return mqcaResumeDate attribute
	 */
	public int getMqcaResumeDate() {
		return mqcaResumeDate.getValue();
	}

	/**
	 * Setter for mqcaResumeDate attribute.
	 * @param mqcaResumeDate the new value of mqcaResumeDate
	 */
	public void setMqcaResumeDate(int mqcaResumeDate) {
		this.mqcaResumeDate.setValue(mqcaResumeDate);
	}
	/**
	 * Gets the reference for attribute mqcaResumeTime.
	 * @return the mqcaResumeTime attribute reference
	 */
	public ElementaryRangeReference getMqcaResumeTimeReference() {
		return mqcaResumeTime.getReference();
	}

	/**
	 * Getter for mqcaResumeTime attribute.
	 * @return mqcaResumeTime attribute
	 */
	public int getMqcaResumeTime() {
		return mqcaResumeTime.getValue();
	}

	/**
	 * Setter for mqcaResumeTime attribute.
	 * @param mqcaResumeTime the new value of mqcaResumeTime
	 */
	public void setMqcaResumeTime(int mqcaResumeTime) {
		this.mqcaResumeTime.setValue(mqcaResumeTime);
	}
	/**
	 * Gets the reference for attribute mqcaServiceDesc.
	 * @return the mqcaServiceDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaServiceDescReference() {
		return mqcaServiceDesc.getReference();
	}

	/**
	 * Getter for mqcaServiceDesc attribute.
	 * @return mqcaServiceDesc attribute
	 */
	public int getMqcaServiceDesc() {
		return mqcaServiceDesc.getValue();
	}

	/**
	 * Setter for mqcaServiceDesc attribute.
	 * @param mqcaServiceDesc the new value of mqcaServiceDesc
	 */
	public void setMqcaServiceDesc(int mqcaServiceDesc) {
		this.mqcaServiceDesc.setValue(mqcaServiceDesc);
	}
	/**
	 * Gets the reference for attribute mqcaServiceName.
	 * @return the mqcaServiceName attribute reference
	 */
	public ElementaryRangeReference getMqcaServiceNameReference() {
		return mqcaServiceName.getReference();
	}

	/**
	 * Getter for mqcaServiceName attribute.
	 * @return mqcaServiceName attribute
	 */
	public int getMqcaServiceName() {
		return mqcaServiceName.getValue();
	}

	/**
	 * Setter for mqcaServiceName attribute.
	 * @param mqcaServiceName the new value of mqcaServiceName
	 */
	public void setMqcaServiceName(int mqcaServiceName) {
		this.mqcaServiceName.setValue(mqcaServiceName);
	}
	/**
	 * Gets the reference for attribute mqcaServiceStartArgs.
	 * @return the mqcaServiceStartArgs attribute reference
	 */
	public ElementaryRangeReference getMqcaServiceStartArgsReference() {
		return mqcaServiceStartArgs.getReference();
	}

	/**
	 * Getter for mqcaServiceStartArgs attribute.
	 * @return mqcaServiceStartArgs attribute
	 */
	public int getMqcaServiceStartArgs() {
		return mqcaServiceStartArgs.getValue();
	}

	/**
	 * Setter for mqcaServiceStartArgs attribute.
	 * @param mqcaServiceStartArgs the new value of mqcaServiceStartArgs
	 */
	public void setMqcaServiceStartArgs(int mqcaServiceStartArgs) {
		this.mqcaServiceStartArgs.setValue(mqcaServiceStartArgs);
	}
	/**
	 * Gets the reference for attribute mqcaServiceStartCommand.
	 * @return the mqcaServiceStartCommand attribute reference
	 */
	public ElementaryRangeReference getMqcaServiceStartCommandReference() {
		return mqcaServiceStartCommand.getReference();
	}

	/**
	 * Getter for mqcaServiceStartCommand attribute.
	 * @return mqcaServiceStartCommand attribute
	 */
	public int getMqcaServiceStartCommand() {
		return mqcaServiceStartCommand.getValue();
	}

	/**
	 * Setter for mqcaServiceStartCommand attribute.
	 * @param mqcaServiceStartCommand the new value of mqcaServiceStartCommand
	 */
	public void setMqcaServiceStartCommand(int mqcaServiceStartCommand) {
		this.mqcaServiceStartCommand.setValue(mqcaServiceStartCommand);
	}
	/**
	 * Gets the reference for attribute mqcaServiceStopArgs.
	 * @return the mqcaServiceStopArgs attribute reference
	 */
	public ElementaryRangeReference getMqcaServiceStopArgsReference() {
		return mqcaServiceStopArgs.getReference();
	}

	/**
	 * Getter for mqcaServiceStopArgs attribute.
	 * @return mqcaServiceStopArgs attribute
	 */
	public int getMqcaServiceStopArgs() {
		return mqcaServiceStopArgs.getValue();
	}

	/**
	 * Setter for mqcaServiceStopArgs attribute.
	 * @param mqcaServiceStopArgs the new value of mqcaServiceStopArgs
	 */
	public void setMqcaServiceStopArgs(int mqcaServiceStopArgs) {
		this.mqcaServiceStopArgs.setValue(mqcaServiceStopArgs);
	}
	/**
	 * Gets the reference for attribute mqcaServiceStopCommand.
	 * @return the mqcaServiceStopCommand attribute reference
	 */
	public ElementaryRangeReference getMqcaServiceStopCommandReference() {
		return mqcaServiceStopCommand.getReference();
	}

	/**
	 * Getter for mqcaServiceStopCommand attribute.
	 * @return mqcaServiceStopCommand attribute
	 */
	public int getMqcaServiceStopCommand() {
		return mqcaServiceStopCommand.getValue();
	}

	/**
	 * Setter for mqcaServiceStopCommand attribute.
	 * @param mqcaServiceStopCommand the new value of mqcaServiceStopCommand
	 */
	public void setMqcaServiceStopCommand(int mqcaServiceStopCommand) {
		this.mqcaServiceStopCommand.setValue(mqcaServiceStopCommand);
	}
	/**
	 * Gets the reference for attribute mqcaSignerDn.
	 * @return the mqcaSignerDn attribute reference
	 */
	public ElementaryRangeReference getMqcaSignerDnReference() {
		return mqcaSignerDn.getReference();
	}

	/**
	 * Getter for mqcaSignerDn attribute.
	 * @return mqcaSignerDn attribute
	 */
	public int getMqcaSignerDn() {
		return mqcaSignerDn.getValue();
	}

	/**
	 * Setter for mqcaSignerDn attribute.
	 * @param mqcaSignerDn the new value of mqcaSignerDn
	 */
	public void setMqcaSignerDn(int mqcaSignerDn) {
		this.mqcaSignerDn.setValue(mqcaSignerDn);
	}
	/**
	 * Gets the reference for attribute mqcaSslCertIssuerName.
	 * @return the mqcaSslCertIssuerName attribute reference
	 */
	public ElementaryRangeReference getMqcaSslCertIssuerNameReference() {
		return mqcaSslCertIssuerName.getReference();
	}

	/**
	 * Getter for mqcaSslCertIssuerName attribute.
	 * @return mqcaSslCertIssuerName attribute
	 */
	public int getMqcaSslCertIssuerName() {
		return mqcaSslCertIssuerName.getValue();
	}

	/**
	 * Setter for mqcaSslCertIssuerName attribute.
	 * @param mqcaSslCertIssuerName the new value of mqcaSslCertIssuerName
	 */
	public void setMqcaSslCertIssuerName(int mqcaSslCertIssuerName) {
		this.mqcaSslCertIssuerName.setValue(mqcaSslCertIssuerName);
	}
	/**
	 * Gets the reference for attribute mqcaSslCrlNamelist.
	 * @return the mqcaSslCrlNamelist attribute reference
	 */
	public ElementaryRangeReference getMqcaSslCrlNamelistReference() {
		return mqcaSslCrlNamelist.getReference();
	}

	/**
	 * Getter for mqcaSslCrlNamelist attribute.
	 * @return mqcaSslCrlNamelist attribute
	 */
	public int getMqcaSslCrlNamelist() {
		return mqcaSslCrlNamelist.getValue();
	}

	/**
	 * Setter for mqcaSslCrlNamelist attribute.
	 * @param mqcaSslCrlNamelist the new value of mqcaSslCrlNamelist
	 */
	public void setMqcaSslCrlNamelist(int mqcaSslCrlNamelist) {
		this.mqcaSslCrlNamelist.setValue(mqcaSslCrlNamelist);
	}
	/**
	 * Gets the reference for attribute mqcaSslCryptoHardware.
	 * @return the mqcaSslCryptoHardware attribute reference
	 */
	public ElementaryRangeReference getMqcaSslCryptoHardwareReference() {
		return mqcaSslCryptoHardware.getReference();
	}

	/**
	 * Getter for mqcaSslCryptoHardware attribute.
	 * @return mqcaSslCryptoHardware attribute
	 */
	public int getMqcaSslCryptoHardware() {
		return mqcaSslCryptoHardware.getValue();
	}

	/**
	 * Setter for mqcaSslCryptoHardware attribute.
	 * @param mqcaSslCryptoHardware the new value of mqcaSslCryptoHardware
	 */
	public void setMqcaSslCryptoHardware(int mqcaSslCryptoHardware) {
		this.mqcaSslCryptoHardware.setValue(mqcaSslCryptoHardware);
	}
	/**
	 * Gets the reference for attribute mqcaSslKeyLibrary.
	 * @return the mqcaSslKeyLibrary attribute reference
	 */
	public ElementaryRangeReference getMqcaSslKeyLibraryReference() {
		return mqcaSslKeyLibrary.getReference();
	}

	/**
	 * Getter for mqcaSslKeyLibrary attribute.
	 * @return mqcaSslKeyLibrary attribute
	 */
	public int getMqcaSslKeyLibrary() {
		return mqcaSslKeyLibrary.getValue();
	}

	/**
	 * Setter for mqcaSslKeyLibrary attribute.
	 * @param mqcaSslKeyLibrary the new value of mqcaSslKeyLibrary
	 */
	public void setMqcaSslKeyLibrary(int mqcaSslKeyLibrary) {
		this.mqcaSslKeyLibrary.setValue(mqcaSslKeyLibrary);
	}
	/**
	 * Gets the reference for attribute mqcaSslKeyMember.
	 * @return the mqcaSslKeyMember attribute reference
	 */
	public ElementaryRangeReference getMqcaSslKeyMemberReference() {
		return mqcaSslKeyMember.getReference();
	}

	/**
	 * Getter for mqcaSslKeyMember attribute.
	 * @return mqcaSslKeyMember attribute
	 */
	public int getMqcaSslKeyMember() {
		return mqcaSslKeyMember.getValue();
	}

	/**
	 * Setter for mqcaSslKeyMember attribute.
	 * @param mqcaSslKeyMember the new value of mqcaSslKeyMember
	 */
	public void setMqcaSslKeyMember(int mqcaSslKeyMember) {
		this.mqcaSslKeyMember.setValue(mqcaSslKeyMember);
	}
	/**
	 * Gets the reference for attribute mqcaSslKeyRepository.
	 * @return the mqcaSslKeyRepository attribute reference
	 */
	public ElementaryRangeReference getMqcaSslKeyRepositoryReference() {
		return mqcaSslKeyRepository.getReference();
	}

	/**
	 * Getter for mqcaSslKeyRepository attribute.
	 * @return mqcaSslKeyRepository attribute
	 */
	public int getMqcaSslKeyRepository() {
		return mqcaSslKeyRepository.getValue();
	}

	/**
	 * Setter for mqcaSslKeyRepository attribute.
	 * @param mqcaSslKeyRepository the new value of mqcaSslKeyRepository
	 */
	public void setMqcaSslKeyRepository(int mqcaSslKeyRepository) {
		this.mqcaSslKeyRepository.setValue(mqcaSslKeyRepository);
	}
	/**
	 * Gets the reference for attribute mqcaStderrDestination.
	 * @return the mqcaStderrDestination attribute reference
	 */
	public ElementaryRangeReference getMqcaStderrDestinationReference() {
		return mqcaStderrDestination.getReference();
	}

	/**
	 * Getter for mqcaStderrDestination attribute.
	 * @return mqcaStderrDestination attribute
	 */
	public int getMqcaStderrDestination() {
		return mqcaStderrDestination.getValue();
	}

	/**
	 * Setter for mqcaStderrDestination attribute.
	 * @param mqcaStderrDestination the new value of mqcaStderrDestination
	 */
	public void setMqcaStderrDestination(int mqcaStderrDestination) {
		this.mqcaStderrDestination.setValue(mqcaStderrDestination);
	}
	/**
	 * Gets the reference for attribute mqcaStdoutDestination.
	 * @return the mqcaStdoutDestination attribute reference
	 */
	public ElementaryRangeReference getMqcaStdoutDestinationReference() {
		return mqcaStdoutDestination.getReference();
	}

	/**
	 * Getter for mqcaStdoutDestination attribute.
	 * @return mqcaStdoutDestination attribute
	 */
	public int getMqcaStdoutDestination() {
		return mqcaStdoutDestination.getValue();
	}

	/**
	 * Setter for mqcaStdoutDestination attribute.
	 * @param mqcaStdoutDestination the new value of mqcaStdoutDestination
	 */
	public void setMqcaStdoutDestination(int mqcaStdoutDestination) {
		this.mqcaStdoutDestination.setValue(mqcaStdoutDestination);
	}
	/**
	 * Gets the reference for attribute mqcaStorageClass.
	 * @return the mqcaStorageClass attribute reference
	 */
	public ElementaryRangeReference getMqcaStorageClassReference() {
		return mqcaStorageClass.getReference();
	}

	/**
	 * Getter for mqcaStorageClass attribute.
	 * @return mqcaStorageClass attribute
	 */
	public int getMqcaStorageClass() {
		return mqcaStorageClass.getValue();
	}

	/**
	 * Setter for mqcaStorageClass attribute.
	 * @param mqcaStorageClass the new value of mqcaStorageClass
	 */
	public void setMqcaStorageClass(int mqcaStorageClass) {
		this.mqcaStorageClass.setValue(mqcaStorageClass);
	}
	/**
	 * Gets the reference for attribute mqcaStorageClassDesc.
	 * @return the mqcaStorageClassDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaStorageClassDescReference() {
		return mqcaStorageClassDesc.getReference();
	}

	/**
	 * Getter for mqcaStorageClassDesc attribute.
	 * @return mqcaStorageClassDesc attribute
	 */
	public int getMqcaStorageClassDesc() {
		return mqcaStorageClassDesc.getValue();
	}

	/**
	 * Setter for mqcaStorageClassDesc attribute.
	 * @param mqcaStorageClassDesc the new value of mqcaStorageClassDesc
	 */
	public void setMqcaStorageClassDesc(int mqcaStorageClassDesc) {
		this.mqcaStorageClassDesc.setValue(mqcaStorageClassDesc);
	}
	/**
	 * Gets the reference for attribute mqcaSystemLogQName.
	 * @return the mqcaSystemLogQName attribute reference
	 */
	public ElementaryRangeReference getMqcaSystemLogQNameReference() {
		return mqcaSystemLogQName.getReference();
	}

	/**
	 * Getter for mqcaSystemLogQName attribute.
	 * @return mqcaSystemLogQName attribute
	 */
	public int getMqcaSystemLogQName() {
		return mqcaSystemLogQName.getValue();
	}

	/**
	 * Setter for mqcaSystemLogQName attribute.
	 * @param mqcaSystemLogQName the new value of mqcaSystemLogQName
	 */
	public void setMqcaSystemLogQName(int mqcaSystemLogQName) {
		this.mqcaSystemLogQName.setValue(mqcaSystemLogQName);
	}
	/**
	 * Gets the reference for attribute mqcaTcpName.
	 * @return the mqcaTcpName attribute reference
	 */
	public ElementaryRangeReference getMqcaTcpNameReference() {
		return mqcaTcpName.getReference();
	}

	/**
	 * Getter for mqcaTcpName attribute.
	 * @return mqcaTcpName attribute
	 */
	public int getMqcaTcpName() {
		return mqcaTcpName.getValue();
	}

	/**
	 * Setter for mqcaTcpName attribute.
	 * @param mqcaTcpName the new value of mqcaTcpName
	 */
	public void setMqcaTcpName(int mqcaTcpName) {
		this.mqcaTcpName.setValue(mqcaTcpName);
	}
	/**
	 * Gets the reference for attribute mqcaTopicDesc.
	 * @return the mqcaTopicDesc attribute reference
	 */
	public ElementaryRangeReference getMqcaTopicDescReference() {
		return mqcaTopicDesc.getReference();
	}

	/**
	 * Getter for mqcaTopicDesc attribute.
	 * @return mqcaTopicDesc attribute
	 */
	public int getMqcaTopicDesc() {
		return mqcaTopicDesc.getValue();
	}

	/**
	 * Setter for mqcaTopicDesc attribute.
	 * @param mqcaTopicDesc the new value of mqcaTopicDesc
	 */
	public void setMqcaTopicDesc(int mqcaTopicDesc) {
		this.mqcaTopicDesc.setValue(mqcaTopicDesc);
	}
	/**
	 * Gets the reference for attribute mqcaTopicName.
	 * @return the mqcaTopicName attribute reference
	 */
	public ElementaryRangeReference getMqcaTopicNameReference() {
		return mqcaTopicName.getReference();
	}

	/**
	 * Getter for mqcaTopicName attribute.
	 * @return mqcaTopicName attribute
	 */
	public int getMqcaTopicName() {
		return mqcaTopicName.getValue();
	}

	/**
	 * Setter for mqcaTopicName attribute.
	 * @param mqcaTopicName the new value of mqcaTopicName
	 */
	public void setMqcaTopicName(int mqcaTopicName) {
		this.mqcaTopicName.setValue(mqcaTopicName);
	}
	/**
	 * Gets the reference for attribute mqcaTopicString.
	 * @return the mqcaTopicString attribute reference
	 */
	public ElementaryRangeReference getMqcaTopicStringReference() {
		return mqcaTopicString.getReference();
	}

	/**
	 * Getter for mqcaTopicString attribute.
	 * @return mqcaTopicString attribute
	 */
	public int getMqcaTopicString() {
		return mqcaTopicString.getValue();
	}

	/**
	 * Setter for mqcaTopicString attribute.
	 * @param mqcaTopicString the new value of mqcaTopicString
	 */
	public void setMqcaTopicString(int mqcaTopicString) {
		this.mqcaTopicString.setValue(mqcaTopicString);
	}
	/**
	 * Gets the reference for attribute mqcaTopicStringFilter.
	 * @return the mqcaTopicStringFilter attribute reference
	 */
	public ElementaryRangeReference getMqcaTopicStringFilterReference() {
		return mqcaTopicStringFilter.getReference();
	}

	/**
	 * Getter for mqcaTopicStringFilter attribute.
	 * @return mqcaTopicStringFilter attribute
	 */
	public int getMqcaTopicStringFilter() {
		return mqcaTopicStringFilter.getValue();
	}

	/**
	 * Setter for mqcaTopicStringFilter attribute.
	 * @param mqcaTopicStringFilter the new value of mqcaTopicStringFilter
	 */
	public void setMqcaTopicStringFilter(int mqcaTopicStringFilter) {
		this.mqcaTopicStringFilter.setValue(mqcaTopicStringFilter);
	}
	/**
	 * Gets the reference for attribute mqcaTpipeName.
	 * @return the mqcaTpipeName attribute reference
	 */
	public ElementaryRangeReference getMqcaTpipeNameReference() {
		return mqcaTpipeName.getReference();
	}

	/**
	 * Getter for mqcaTpipeName attribute.
	 * @return mqcaTpipeName attribute
	 */
	public int getMqcaTpipeName() {
		return mqcaTpipeName.getValue();
	}

	/**
	 * Setter for mqcaTpipeName attribute.
	 * @param mqcaTpipeName the new value of mqcaTpipeName
	 */
	public void setMqcaTpipeName(int mqcaTpipeName) {
		this.mqcaTpipeName.setValue(mqcaTpipeName);
	}
	/**
	 * Gets the reference for attribute mqcaTriggerChannelName.
	 * @return the mqcaTriggerChannelName attribute reference
	 */
	public ElementaryRangeReference getMqcaTriggerChannelNameReference() {
		return mqcaTriggerChannelName.getReference();
	}

	/**
	 * Getter for mqcaTriggerChannelName attribute.
	 * @return mqcaTriggerChannelName attribute
	 */
	public int getMqcaTriggerChannelName() {
		return mqcaTriggerChannelName.getValue();
	}

	/**
	 * Setter for mqcaTriggerChannelName attribute.
	 * @param mqcaTriggerChannelName the new value of mqcaTriggerChannelName
	 */
	public void setMqcaTriggerChannelName(int mqcaTriggerChannelName) {
		this.mqcaTriggerChannelName.setValue(mqcaTriggerChannelName);
	}
	/**
	 * Gets the reference for attribute mqcaTriggerData.
	 * @return the mqcaTriggerData attribute reference
	 */
	public ElementaryRangeReference getMqcaTriggerDataReference() {
		return mqcaTriggerData.getReference();
	}

	/**
	 * Getter for mqcaTriggerData attribute.
	 * @return mqcaTriggerData attribute
	 */
	public int getMqcaTriggerData() {
		return mqcaTriggerData.getValue();
	}

	/**
	 * Setter for mqcaTriggerData attribute.
	 * @param mqcaTriggerData the new value of mqcaTriggerData
	 */
	public void setMqcaTriggerData(int mqcaTriggerData) {
		this.mqcaTriggerData.setValue(mqcaTriggerData);
	}
	/**
	 * Gets the reference for attribute mqcaTriggerProgramName.
	 * @return the mqcaTriggerProgramName attribute reference
	 */
	public ElementaryRangeReference getMqcaTriggerProgramNameReference() {
		return mqcaTriggerProgramName.getReference();
	}

	/**
	 * Getter for mqcaTriggerProgramName attribute.
	 * @return mqcaTriggerProgramName attribute
	 */
	public int getMqcaTriggerProgramName() {
		return mqcaTriggerProgramName.getValue();
	}

	/**
	 * Setter for mqcaTriggerProgramName attribute.
	 * @param mqcaTriggerProgramName the new value of mqcaTriggerProgramName
	 */
	public void setMqcaTriggerProgramName(int mqcaTriggerProgramName) {
		this.mqcaTriggerProgramName.setValue(mqcaTriggerProgramName);
	}
	/**
	 * Gets the reference for attribute mqcaTriggerTermId.
	 * @return the mqcaTriggerTermId attribute reference
	 */
	public ElementaryRangeReference getMqcaTriggerTermIdReference() {
		return mqcaTriggerTermId.getReference();
	}

	/**
	 * Getter for mqcaTriggerTermId attribute.
	 * @return mqcaTriggerTermId attribute
	 */
	public int getMqcaTriggerTermId() {
		return mqcaTriggerTermId.getValue();
	}

	/**
	 * Setter for mqcaTriggerTermId attribute.
	 * @param mqcaTriggerTermId the new value of mqcaTriggerTermId
	 */
	public void setMqcaTriggerTermId(int mqcaTriggerTermId) {
		this.mqcaTriggerTermId.setValue(mqcaTriggerTermId);
	}
	/**
	 * Gets the reference for attribute mqcaTriggerTransId.
	 * @return the mqcaTriggerTransId attribute reference
	 */
	public ElementaryRangeReference getMqcaTriggerTransIdReference() {
		return mqcaTriggerTransId.getReference();
	}

	/**
	 * Getter for mqcaTriggerTransId attribute.
	 * @return mqcaTriggerTransId attribute
	 */
	public int getMqcaTriggerTransId() {
		return mqcaTriggerTransId.getValue();
	}

	/**
	 * Setter for mqcaTriggerTransId attribute.
	 * @param mqcaTriggerTransId the new value of mqcaTriggerTransId
	 */
	public void setMqcaTriggerTransId(int mqcaTriggerTransId) {
		this.mqcaTriggerTransId.setValue(mqcaTriggerTransId);
	}
	/**
	 * Gets the reference for attribute mqcaUserData.
	 * @return the mqcaUserData attribute reference
	 */
	public ElementaryRangeReference getMqcaUserDataReference() {
		return mqcaUserData.getReference();
	}

	/**
	 * Getter for mqcaUserData attribute.
	 * @return mqcaUserData attribute
	 */
	public int getMqcaUserData() {
		return mqcaUserData.getValue();
	}

	/**
	 * Setter for mqcaUserData attribute.
	 * @param mqcaUserData the new value of mqcaUserData
	 */
	public void setMqcaUserData(int mqcaUserData) {
		this.mqcaUserData.setValue(mqcaUserData);
	}
	/**
	 * Gets the reference for attribute mqcaUserList.
	 * @return the mqcaUserList attribute reference
	 */
	public ElementaryRangeReference getMqcaUserListReference() {
		return mqcaUserList.getReference();
	}

	/**
	 * Getter for mqcaUserList attribute.
	 * @return mqcaUserList attribute
	 */
	public int getMqcaUserList() {
		return mqcaUserList.getValue();
	}

	/**
	 * Setter for mqcaUserList attribute.
	 * @param mqcaUserList the new value of mqcaUserList
	 */
	public void setMqcaUserList(int mqcaUserList) {
		this.mqcaUserList.setValue(mqcaUserList);
	}
	/**
	 * Gets the reference for attribute mqcaVersion.
	 * @return the mqcaVersion attribute reference
	 */
	public ElementaryRangeReference getMqcaVersionReference() {
		return mqcaVersion.getReference();
	}

	/**
	 * Getter for mqcaVersion attribute.
	 * @return mqcaVersion attribute
	 */
	public int getMqcaVersion() {
		return mqcaVersion.getValue();
	}

	/**
	 * Setter for mqcaVersion attribute.
	 * @param mqcaVersion the new value of mqcaVersion
	 */
	public void setMqcaVersion(int mqcaVersion) {
		this.mqcaVersion.setValue(mqcaVersion);
	}
	/**
	 * Gets the reference for attribute mqcaXcfGroupName.
	 * @return the mqcaXcfGroupName attribute reference
	 */
	public ElementaryRangeReference getMqcaXcfGroupNameReference() {
		return mqcaXcfGroupName.getReference();
	}

	/**
	 * Getter for mqcaXcfGroupName attribute.
	 * @return mqcaXcfGroupName attribute
	 */
	public int getMqcaXcfGroupName() {
		return mqcaXcfGroupName.getValue();
	}

	/**
	 * Setter for mqcaXcfGroupName attribute.
	 * @param mqcaXcfGroupName the new value of mqcaXcfGroupName
	 */
	public void setMqcaXcfGroupName(int mqcaXcfGroupName) {
		this.mqcaXcfGroupName.setValue(mqcaXcfGroupName);
	}
	/**
	 * Gets the reference for attribute mqcaXcfMemberName.
	 * @return the mqcaXcfMemberName attribute reference
	 */
	public ElementaryRangeReference getMqcaXcfMemberNameReference() {
		return mqcaXcfMemberName.getReference();
	}

	/**
	 * Getter for mqcaXcfMemberName attribute.
	 * @return mqcaXcfMemberName attribute
	 */
	public int getMqcaXcfMemberName() {
		return mqcaXcfMemberName.getValue();
	}

	/**
	 * Setter for mqcaXcfMemberName attribute.
	 * @param mqcaXcfMemberName the new value of mqcaXcfMemberName
	 */
	public void setMqcaXcfMemberName(int mqcaXcfMemberName) {
		this.mqcaXcfMemberName.setValue(mqcaXcfMemberName);
	}
	/**
	 * Gets the reference for attribute mqcaXmitQName.
	 * @return the mqcaXmitQName attribute reference
	 */
	public ElementaryRangeReference getMqcaXmitQNameReference() {
		return mqcaXmitQName.getReference();
	}

	/**
	 * Getter for mqcaXmitQName attribute.
	 * @return mqcaXmitQName attribute
	 */
	public int getMqcaXmitQName() {
		return mqcaXmitQName.getValue();
	}

	/**
	 * Setter for mqcaXmitQName attribute.
	 * @param mqcaXmitQName the new value of mqcaXmitQName
	 */
	public void setMqcaXmitQName(int mqcaXmitQName) {
		this.mqcaXmitQName.setValue(mqcaXmitQName);
	}
	/**
	 * Gets the reference for attribute mqcaXrSslCipherSuites.
	 * @return the mqcaXrSslCipherSuites attribute reference
	 */
	public ElementaryRangeReference getMqcaXrSslCipherSuitesReference() {
		return mqcaXrSslCipherSuites.getReference();
	}

	/**
	 * Getter for mqcaXrSslCipherSuites attribute.
	 * @return mqcaXrSslCipherSuites attribute
	 */
	public int getMqcaXrSslCipherSuites() {
		return mqcaXrSslCipherSuites.getValue();
	}

	/**
	 * Setter for mqcaXrSslCipherSuites attribute.
	 * @param mqcaXrSslCipherSuites the new value of mqcaXrSslCipherSuites
	 */
	public void setMqcaXrSslCipherSuites(int mqcaXrSslCipherSuites) {
		this.mqcaXrSslCipherSuites.setValue(mqcaXrSslCipherSuites);
	}
	/**
	 * Gets the reference for attribute mqcaXrVersion.
	 * @return the mqcaXrVersion attribute reference
	 */
	public ElementaryRangeReference getMqcaXrVersionReference() {
		return mqcaXrVersion.getReference();
	}

	/**
	 * Getter for mqcaXrVersion attribute.
	 * @return mqcaXrVersion attribute
	 */
	public int getMqcaXrVersion() {
		return mqcaXrVersion.getValue();
	}

	/**
	 * Setter for mqcaXrVersion attribute.
	 * @param mqcaXrVersion the new value of mqcaXrVersion
	 */
	public void setMqcaXrVersion(int mqcaXrVersion) {
		this.mqcaXrVersion.setValue(mqcaXrVersion);
	}
	/**
	 * Gets the reference for attribute mqiaAccountingConnOverride.
	 * @return the mqiaAccountingConnOverride attribute reference
	 */
	public ElementaryRangeReference getMqiaAccountingConnOverrideReference() {
		return mqiaAccountingConnOverride.getReference();
	}

	/**
	 * Getter for mqiaAccountingConnOverride attribute.
	 * @return mqiaAccountingConnOverride attribute
	 */
	public int getMqiaAccountingConnOverride() {
		return mqiaAccountingConnOverride.getValue();
	}

	/**
	 * Setter for mqiaAccountingConnOverride attribute.
	 * @param mqiaAccountingConnOverride the new value of mqiaAccountingConnOverride
	 */
	public void setMqiaAccountingConnOverride(int mqiaAccountingConnOverride) {
		this.mqiaAccountingConnOverride.setValue(mqiaAccountingConnOverride);
	}
	/**
	 * Gets the reference for attribute mqiaAccountingInterval.
	 * @return the mqiaAccountingInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaAccountingIntervalReference() {
		return mqiaAccountingInterval.getReference();
	}

	/**
	 * Getter for mqiaAccountingInterval attribute.
	 * @return mqiaAccountingInterval attribute
	 */
	public int getMqiaAccountingInterval() {
		return mqiaAccountingInterval.getValue();
	}

	/**
	 * Setter for mqiaAccountingInterval attribute.
	 * @param mqiaAccountingInterval the new value of mqiaAccountingInterval
	 */
	public void setMqiaAccountingInterval(int mqiaAccountingInterval) {
		this.mqiaAccountingInterval.setValue(mqiaAccountingInterval);
	}
	/**
	 * Gets the reference for attribute mqiaAccountingMqi.
	 * @return the mqiaAccountingMqi attribute reference
	 */
	public ElementaryRangeReference getMqiaAccountingMqiReference() {
		return mqiaAccountingMqi.getReference();
	}

	/**
	 * Getter for mqiaAccountingMqi attribute.
	 * @return mqiaAccountingMqi attribute
	 */
	public int getMqiaAccountingMqi() {
		return mqiaAccountingMqi.getValue();
	}

	/**
	 * Setter for mqiaAccountingMqi attribute.
	 * @param mqiaAccountingMqi the new value of mqiaAccountingMqi
	 */
	public void setMqiaAccountingMqi(int mqiaAccountingMqi) {
		this.mqiaAccountingMqi.setValue(mqiaAccountingMqi);
	}
	/**
	 * Gets the reference for attribute mqiaAccountingQ.
	 * @return the mqiaAccountingQ attribute reference
	 */
	public ElementaryRangeReference getMqiaAccountingQReference() {
		return mqiaAccountingQ.getReference();
	}

	/**
	 * Getter for mqiaAccountingQ attribute.
	 * @return mqiaAccountingQ attribute
	 */
	public int getMqiaAccountingQ() {
		return mqiaAccountingQ.getValue();
	}

	/**
	 * Setter for mqiaAccountingQ attribute.
	 * @param mqiaAccountingQ the new value of mqiaAccountingQ
	 */
	public void setMqiaAccountingQ(int mqiaAccountingQ) {
		this.mqiaAccountingQ.setValue(mqiaAccountingQ);
	}
	/**
	 * Gets the reference for attribute mqiaActiveChannels.
	 * @return the mqiaActiveChannels attribute reference
	 */
	public ElementaryRangeReference getMqiaActiveChannelsReference() {
		return mqiaActiveChannels.getReference();
	}

	/**
	 * Getter for mqiaActiveChannels attribute.
	 * @return mqiaActiveChannels attribute
	 */
	public int getMqiaActiveChannels() {
		return mqiaActiveChannels.getValue();
	}

	/**
	 * Setter for mqiaActiveChannels attribute.
	 * @param mqiaActiveChannels the new value of mqiaActiveChannels
	 */
	public void setMqiaActiveChannels(int mqiaActiveChannels) {
		this.mqiaActiveChannels.setValue(mqiaActiveChannels);
	}
	/**
	 * Gets the reference for attribute mqiaActivityConnOverride.
	 * @return the mqiaActivityConnOverride attribute reference
	 */
	public ElementaryRangeReference getMqiaActivityConnOverrideReference() {
		return mqiaActivityConnOverride.getReference();
	}

	/**
	 * Getter for mqiaActivityConnOverride attribute.
	 * @return mqiaActivityConnOverride attribute
	 */
	public int getMqiaActivityConnOverride() {
		return mqiaActivityConnOverride.getValue();
	}

	/**
	 * Setter for mqiaActivityConnOverride attribute.
	 * @param mqiaActivityConnOverride the new value of mqiaActivityConnOverride
	 */
	public void setMqiaActivityConnOverride(int mqiaActivityConnOverride) {
		this.mqiaActivityConnOverride.setValue(mqiaActivityConnOverride);
	}
	/**
	 * Gets the reference for attribute mqiaActivityRecording.
	 * @return the mqiaActivityRecording attribute reference
	 */
	public ElementaryRangeReference getMqiaActivityRecordingReference() {
		return mqiaActivityRecording.getReference();
	}

	/**
	 * Getter for mqiaActivityRecording attribute.
	 * @return mqiaActivityRecording attribute
	 */
	public int getMqiaActivityRecording() {
		return mqiaActivityRecording.getValue();
	}

	/**
	 * Setter for mqiaActivityRecording attribute.
	 * @param mqiaActivityRecording the new value of mqiaActivityRecording
	 */
	public void setMqiaActivityRecording(int mqiaActivityRecording) {
		this.mqiaActivityRecording.setValue(mqiaActivityRecording);
	}
	/**
	 * Gets the reference for attribute mqiaActivityTrace.
	 * @return the mqiaActivityTrace attribute reference
	 */
	public ElementaryRangeReference getMqiaActivityTraceReference() {
		return mqiaActivityTrace.getReference();
	}

	/**
	 * Getter for mqiaActivityTrace attribute.
	 * @return mqiaActivityTrace attribute
	 */
	public int getMqiaActivityTrace() {
		return mqiaActivityTrace.getValue();
	}

	/**
	 * Setter for mqiaActivityTrace attribute.
	 * @param mqiaActivityTrace the new value of mqiaActivityTrace
	 */
	public void setMqiaActivityTrace(int mqiaActivityTrace) {
		this.mqiaActivityTrace.setValue(mqiaActivityTrace);
	}
	/**
	 * Gets the reference for attribute mqiaAdoptnewmcaCheck.
	 * @return the mqiaAdoptnewmcaCheck attribute reference
	 */
	public ElementaryRangeReference getMqiaAdoptnewmcaCheckReference() {
		return mqiaAdoptnewmcaCheck.getReference();
	}

	/**
	 * Getter for mqiaAdoptnewmcaCheck attribute.
	 * @return mqiaAdoptnewmcaCheck attribute
	 */
	public int getMqiaAdoptnewmcaCheck() {
		return mqiaAdoptnewmcaCheck.getValue();
	}

	/**
	 * Setter for mqiaAdoptnewmcaCheck attribute.
	 * @param mqiaAdoptnewmcaCheck the new value of mqiaAdoptnewmcaCheck
	 */
	public void setMqiaAdoptnewmcaCheck(int mqiaAdoptnewmcaCheck) {
		this.mqiaAdoptnewmcaCheck.setValue(mqiaAdoptnewmcaCheck);
	}
	/**
	 * Gets the reference for attribute mqiaAdoptnewmcaInterval.
	 * @return the mqiaAdoptnewmcaInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaAdoptnewmcaIntervalReference() {
		return mqiaAdoptnewmcaInterval.getReference();
	}

	/**
	 * Getter for mqiaAdoptnewmcaInterval attribute.
	 * @return mqiaAdoptnewmcaInterval attribute
	 */
	public int getMqiaAdoptnewmcaInterval() {
		return mqiaAdoptnewmcaInterval.getValue();
	}

	/**
	 * Setter for mqiaAdoptnewmcaInterval attribute.
	 * @param mqiaAdoptnewmcaInterval the new value of mqiaAdoptnewmcaInterval
	 */
	public void setMqiaAdoptnewmcaInterval(int mqiaAdoptnewmcaInterval) {
		this.mqiaAdoptnewmcaInterval.setValue(mqiaAdoptnewmcaInterval);
	}
	/**
	 * Gets the reference for attribute mqiaAdoptnewmcaType.
	 * @return the mqiaAdoptnewmcaType attribute reference
	 */
	public ElementaryRangeReference getMqiaAdoptnewmcaTypeReference() {
		return mqiaAdoptnewmcaType.getReference();
	}

	/**
	 * Getter for mqiaAdoptnewmcaType attribute.
	 * @return mqiaAdoptnewmcaType attribute
	 */
	public int getMqiaAdoptnewmcaType() {
		return mqiaAdoptnewmcaType.getValue();
	}

	/**
	 * Setter for mqiaAdoptnewmcaType attribute.
	 * @param mqiaAdoptnewmcaType the new value of mqiaAdoptnewmcaType
	 */
	public void setMqiaAdoptnewmcaType(int mqiaAdoptnewmcaType) {
		this.mqiaAdoptnewmcaType.setValue(mqiaAdoptnewmcaType);
	}
	/**
	 * Gets the reference for attribute mqiaAdoptContext.
	 * @return the mqiaAdoptContext attribute reference
	 */
	public ElementaryRangeReference getMqiaAdoptContextReference() {
		return mqiaAdoptContext.getReference();
	}

	/**
	 * Getter for mqiaAdoptContext attribute.
	 * @return mqiaAdoptContext attribute
	 */
	public int getMqiaAdoptContext() {
		return mqiaAdoptContext.getValue();
	}

	/**
	 * Setter for mqiaAdoptContext attribute.
	 * @param mqiaAdoptContext the new value of mqiaAdoptContext
	 */
	public void setMqiaAdoptContext(int mqiaAdoptContext) {
		this.mqiaAdoptContext.setValue(mqiaAdoptContext);
	}
	/**
	 * Gets the reference for attribute mqiaAdvancedCapability.
	 * @return the mqiaAdvancedCapability attribute reference
	 */
	public ElementaryRangeReference getMqiaAdvancedCapabilityReference() {
		return mqiaAdvancedCapability.getReference();
	}

	/**
	 * Getter for mqiaAdvancedCapability attribute.
	 * @return mqiaAdvancedCapability attribute
	 */
	public int getMqiaAdvancedCapability() {
		return mqiaAdvancedCapability.getValue();
	}

	/**
	 * Setter for mqiaAdvancedCapability attribute.
	 * @param mqiaAdvancedCapability the new value of mqiaAdvancedCapability
	 */
	public void setMqiaAdvancedCapability(int mqiaAdvancedCapability) {
		this.mqiaAdvancedCapability.setValue(mqiaAdvancedCapability);
	}
	/**
	 * Gets the reference for attribute mqiaAmqpCapability.
	 * @return the mqiaAmqpCapability attribute reference
	 */
	public ElementaryRangeReference getMqiaAmqpCapabilityReference() {
		return mqiaAmqpCapability.getReference();
	}

	/**
	 * Getter for mqiaAmqpCapability attribute.
	 * @return mqiaAmqpCapability attribute
	 */
	public int getMqiaAmqpCapability() {
		return mqiaAmqpCapability.getValue();
	}

	/**
	 * Setter for mqiaAmqpCapability attribute.
	 * @param mqiaAmqpCapability the new value of mqiaAmqpCapability
	 */
	public void setMqiaAmqpCapability(int mqiaAmqpCapability) {
		this.mqiaAmqpCapability.setValue(mqiaAmqpCapability);
	}
	/**
	 * Gets the reference for attribute mqiaApplType.
	 * @return the mqiaApplType attribute reference
	 */
	public ElementaryRangeReference getMqiaApplTypeReference() {
		return mqiaApplType.getReference();
	}

	/**
	 * Getter for mqiaApplType attribute.
	 * @return mqiaApplType attribute
	 */
	public int getMqiaApplType() {
		return mqiaApplType.getValue();
	}

	/**
	 * Setter for mqiaApplType attribute.
	 * @param mqiaApplType the new value of mqiaApplType
	 */
	public void setMqiaApplType(int mqiaApplType) {
		this.mqiaApplType.setValue(mqiaApplType);
	}
	/**
	 * Gets the reference for attribute mqiaArchive.
	 * @return the mqiaArchive attribute reference
	 */
	public ElementaryRangeReference getMqiaArchiveReference() {
		return mqiaArchive.getReference();
	}

	/**
	 * Getter for mqiaArchive attribute.
	 * @return mqiaArchive attribute
	 */
	public int getMqiaArchive() {
		return mqiaArchive.getValue();
	}

	/**
	 * Setter for mqiaArchive attribute.
	 * @param mqiaArchive the new value of mqiaArchive
	 */
	public void setMqiaArchive(int mqiaArchive) {
		this.mqiaArchive.setValue(mqiaArchive);
	}
	/**
	 * Gets the reference for attribute mqiaAuthenticationFailDelay.
	 * @return the mqiaAuthenticationFailDelay attribute reference
	 */
	public ElementaryRangeReference getMqiaAuthenticationFailDelayReference() {
		return mqiaAuthenticationFailDelay.getReference();
	}

	/**
	 * Getter for mqiaAuthenticationFailDelay attribute.
	 * @return mqiaAuthenticationFailDelay attribute
	 */
	public int getMqiaAuthenticationFailDelay() {
		return mqiaAuthenticationFailDelay.getValue();
	}

	/**
	 * Setter for mqiaAuthenticationFailDelay attribute.
	 * @param mqiaAuthenticationFailDelay the new value of mqiaAuthenticationFailDelay
	 */
	public void setMqiaAuthenticationFailDelay(int mqiaAuthenticationFailDelay) {
		this.mqiaAuthenticationFailDelay.setValue(mqiaAuthenticationFailDelay);
	}
	/**
	 * Gets the reference for attribute mqiaAuthenticationMethod.
	 * @return the mqiaAuthenticationMethod attribute reference
	 */
	public ElementaryRangeReference getMqiaAuthenticationMethodReference() {
		return mqiaAuthenticationMethod.getReference();
	}

	/**
	 * Getter for mqiaAuthenticationMethod attribute.
	 * @return mqiaAuthenticationMethod attribute
	 */
	public int getMqiaAuthenticationMethod() {
		return mqiaAuthenticationMethod.getValue();
	}

	/**
	 * Setter for mqiaAuthenticationMethod attribute.
	 * @param mqiaAuthenticationMethod the new value of mqiaAuthenticationMethod
	 */
	public void setMqiaAuthenticationMethod(int mqiaAuthenticationMethod) {
		this.mqiaAuthenticationMethod.setValue(mqiaAuthenticationMethod);
	}
	/**
	 * Gets the reference for attribute mqiaAuthorityEvent.
	 * @return the mqiaAuthorityEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaAuthorityEventReference() {
		return mqiaAuthorityEvent.getReference();
	}

	/**
	 * Getter for mqiaAuthorityEvent attribute.
	 * @return mqiaAuthorityEvent attribute
	 */
	public int getMqiaAuthorityEvent() {
		return mqiaAuthorityEvent.getValue();
	}

	/**
	 * Setter for mqiaAuthorityEvent attribute.
	 * @param mqiaAuthorityEvent the new value of mqiaAuthorityEvent
	 */
	public void setMqiaAuthorityEvent(int mqiaAuthorityEvent) {
		this.mqiaAuthorityEvent.setValue(mqiaAuthorityEvent);
	}
	/**
	 * Gets the reference for attribute mqiaAuthInfoType.
	 * @return the mqiaAuthInfoType attribute reference
	 */
	public ElementaryRangeReference getMqiaAuthInfoTypeReference() {
		return mqiaAuthInfoType.getReference();
	}

	/**
	 * Getter for mqiaAuthInfoType attribute.
	 * @return mqiaAuthInfoType attribute
	 */
	public int getMqiaAuthInfoType() {
		return mqiaAuthInfoType.getValue();
	}

	/**
	 * Setter for mqiaAuthInfoType attribute.
	 * @param mqiaAuthInfoType the new value of mqiaAuthInfoType
	 */
	public void setMqiaAuthInfoType(int mqiaAuthInfoType) {
		this.mqiaAuthInfoType.setValue(mqiaAuthInfoType);
	}
	/**
	 * Gets the reference for attribute mqiaAutoReorganization.
	 * @return the mqiaAutoReorganization attribute reference
	 */
	public ElementaryRangeReference getMqiaAutoReorganizationReference() {
		return mqiaAutoReorganization.getReference();
	}

	/**
	 * Getter for mqiaAutoReorganization attribute.
	 * @return mqiaAutoReorganization attribute
	 */
	public int getMqiaAutoReorganization() {
		return mqiaAutoReorganization.getValue();
	}

	/**
	 * Setter for mqiaAutoReorganization attribute.
	 * @param mqiaAutoReorganization the new value of mqiaAutoReorganization
	 */
	public void setMqiaAutoReorganization(int mqiaAutoReorganization) {
		this.mqiaAutoReorganization.setValue(mqiaAutoReorganization);
	}
	/**
	 * Gets the reference for attribute mqiaAutoReorgInterval.
	 * @return the mqiaAutoReorgInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaAutoReorgIntervalReference() {
		return mqiaAutoReorgInterval.getReference();
	}

	/**
	 * Getter for mqiaAutoReorgInterval attribute.
	 * @return mqiaAutoReorgInterval attribute
	 */
	public int getMqiaAutoReorgInterval() {
		return mqiaAutoReorgInterval.getValue();
	}

	/**
	 * Setter for mqiaAutoReorgInterval attribute.
	 * @param mqiaAutoReorgInterval the new value of mqiaAutoReorgInterval
	 */
	public void setMqiaAutoReorgInterval(int mqiaAutoReorgInterval) {
		this.mqiaAutoReorgInterval.setValue(mqiaAutoReorgInterval);
	}
	/**
	 * Gets the reference for attribute mqiaBackoutThreshold.
	 * @return the mqiaBackoutThreshold attribute reference
	 */
	public ElementaryRangeReference getMqiaBackoutThresholdReference() {
		return mqiaBackoutThreshold.getReference();
	}

	/**
	 * Getter for mqiaBackoutThreshold attribute.
	 * @return mqiaBackoutThreshold attribute
	 */
	public int getMqiaBackoutThreshold() {
		return mqiaBackoutThreshold.getValue();
	}

	/**
	 * Setter for mqiaBackoutThreshold attribute.
	 * @param mqiaBackoutThreshold the new value of mqiaBackoutThreshold
	 */
	public void setMqiaBackoutThreshold(int mqiaBackoutThreshold) {
		this.mqiaBackoutThreshold.setValue(mqiaBackoutThreshold);
	}
	/**
	 * Gets the reference for attribute mqiaBaseType.
	 * @return the mqiaBaseType attribute reference
	 */
	public ElementaryRangeReference getMqiaBaseTypeReference() {
		return mqiaBaseType.getReference();
	}

	/**
	 * Getter for mqiaBaseType attribute.
	 * @return mqiaBaseType attribute
	 */
	public int getMqiaBaseType() {
		return mqiaBaseType.getValue();
	}

	/**
	 * Setter for mqiaBaseType attribute.
	 * @param mqiaBaseType the new value of mqiaBaseType
	 */
	public void setMqiaBaseType(int mqiaBaseType) {
		this.mqiaBaseType.setValue(mqiaBaseType);
	}
	/**
	 * Gets the reference for attribute mqiaBatchInterfaceAuto.
	 * @return the mqiaBatchInterfaceAuto attribute reference
	 */
	public ElementaryRangeReference getMqiaBatchInterfaceAutoReference() {
		return mqiaBatchInterfaceAuto.getReference();
	}

	/**
	 * Getter for mqiaBatchInterfaceAuto attribute.
	 * @return mqiaBatchInterfaceAuto attribute
	 */
	public int getMqiaBatchInterfaceAuto() {
		return mqiaBatchInterfaceAuto.getValue();
	}

	/**
	 * Setter for mqiaBatchInterfaceAuto attribute.
	 * @param mqiaBatchInterfaceAuto the new value of mqiaBatchInterfaceAuto
	 */
	public void setMqiaBatchInterfaceAuto(int mqiaBatchInterfaceAuto) {
		this.mqiaBatchInterfaceAuto.setValue(mqiaBatchInterfaceAuto);
	}
	/**
	 * Gets the reference for attribute mqiaBridgeEvent.
	 * @return the mqiaBridgeEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaBridgeEventReference() {
		return mqiaBridgeEvent.getReference();
	}

	/**
	 * Getter for mqiaBridgeEvent attribute.
	 * @return mqiaBridgeEvent attribute
	 */
	public int getMqiaBridgeEvent() {
		return mqiaBridgeEvent.getValue();
	}

	/**
	 * Setter for mqiaBridgeEvent attribute.
	 * @param mqiaBridgeEvent the new value of mqiaBridgeEvent
	 */
	public void setMqiaBridgeEvent(int mqiaBridgeEvent) {
		this.mqiaBridgeEvent.setValue(mqiaBridgeEvent);
	}
	/**
	 * Gets the reference for attribute mqiaCertValPolicy.
	 * @return the mqiaCertValPolicy attribute reference
	 */
	public ElementaryRangeReference getMqiaCertValPolicyReference() {
		return mqiaCertValPolicy.getReference();
	}

	/**
	 * Getter for mqiaCertValPolicy attribute.
	 * @return mqiaCertValPolicy attribute
	 */
	public int getMqiaCertValPolicy() {
		return mqiaCertValPolicy.getValue();
	}

	/**
	 * Setter for mqiaCertValPolicy attribute.
	 * @param mqiaCertValPolicy the new value of mqiaCertValPolicy
	 */
	public void setMqiaCertValPolicy(int mqiaCertValPolicy) {
		this.mqiaCertValPolicy.setValue(mqiaCertValPolicy);
	}
	/**
	 * Gets the reference for attribute mqiaCfCfconlos.
	 * @return the mqiaCfCfconlos attribute reference
	 */
	public ElementaryRangeReference getMqiaCfCfconlosReference() {
		return mqiaCfCfconlos.getReference();
	}

	/**
	 * Getter for mqiaCfCfconlos attribute.
	 * @return mqiaCfCfconlos attribute
	 */
	public int getMqiaCfCfconlos() {
		return mqiaCfCfconlos.getValue();
	}

	/**
	 * Setter for mqiaCfCfconlos attribute.
	 * @param mqiaCfCfconlos the new value of mqiaCfCfconlos
	 */
	public void setMqiaCfCfconlos(int mqiaCfCfconlos) {
		this.mqiaCfCfconlos.setValue(mqiaCfCfconlos);
	}
	/**
	 * Gets the reference for attribute mqiaCfLevel.
	 * @return the mqiaCfLevel attribute reference
	 */
	public ElementaryRangeReference getMqiaCfLevelReference() {
		return mqiaCfLevel.getReference();
	}

	/**
	 * Getter for mqiaCfLevel attribute.
	 * @return mqiaCfLevel attribute
	 */
	public int getMqiaCfLevel() {
		return mqiaCfLevel.getValue();
	}

	/**
	 * Setter for mqiaCfLevel attribute.
	 * @param mqiaCfLevel the new value of mqiaCfLevel
	 */
	public void setMqiaCfLevel(int mqiaCfLevel) {
		this.mqiaCfLevel.setValue(mqiaCfLevel);
	}
	/**
	 * Gets the reference for attribute mqiaCfOfflduse.
	 * @return the mqiaCfOfflduse attribute reference
	 */
	public ElementaryRangeReference getMqiaCfOfflduseReference() {
		return mqiaCfOfflduse.getReference();
	}

	/**
	 * Getter for mqiaCfOfflduse attribute.
	 * @return mqiaCfOfflduse attribute
	 */
	public int getMqiaCfOfflduse() {
		return mqiaCfOfflduse.getValue();
	}

	/**
	 * Setter for mqiaCfOfflduse attribute.
	 * @param mqiaCfOfflduse the new value of mqiaCfOfflduse
	 */
	public void setMqiaCfOfflduse(int mqiaCfOfflduse) {
		this.mqiaCfOfflduse.setValue(mqiaCfOfflduse);
	}
	/**
	 * Gets the reference for attribute mqiaCfOffload.
	 * @return the mqiaCfOffload attribute reference
	 */
	public ElementaryRangeReference getMqiaCfOffloadReference() {
		return mqiaCfOffload.getReference();
	}

	/**
	 * Getter for mqiaCfOffload attribute.
	 * @return mqiaCfOffload attribute
	 */
	public int getMqiaCfOffload() {
		return mqiaCfOffload.getValue();
	}

	/**
	 * Setter for mqiaCfOffload attribute.
	 * @param mqiaCfOffload the new value of mqiaCfOffload
	 */
	public void setMqiaCfOffload(int mqiaCfOffload) {
		this.mqiaCfOffload.setValue(mqiaCfOffload);
	}
	/**
	 * Gets the reference for attribute mqiaCfOffloadThreshold1.
	 * @return the mqiaCfOffloadThreshold1 attribute reference
	 */
	public ElementaryRangeReference getMqiaCfOffloadThreshold1Reference() {
		return mqiaCfOffloadThreshold1.getReference();
	}

	/**
	 * Getter for mqiaCfOffloadThreshold1 attribute.
	 * @return mqiaCfOffloadThreshold1 attribute
	 */
	public int getMqiaCfOffloadThreshold1() {
		return mqiaCfOffloadThreshold1.getValue();
	}

	/**
	 * Setter for mqiaCfOffloadThreshold1 attribute.
	 * @param mqiaCfOffloadThreshold1 the new value of mqiaCfOffloadThreshold1
	 */
	public void setMqiaCfOffloadThreshold1(int mqiaCfOffloadThreshold1) {
		this.mqiaCfOffloadThreshold1.setValue(mqiaCfOffloadThreshold1);
	}
	/**
	 * Gets the reference for attribute mqiaCfOffloadThreshold2.
	 * @return the mqiaCfOffloadThreshold2 attribute reference
	 */
	public ElementaryRangeReference getMqiaCfOffloadThreshold2Reference() {
		return mqiaCfOffloadThreshold2.getReference();
	}

	/**
	 * Getter for mqiaCfOffloadThreshold2 attribute.
	 * @return mqiaCfOffloadThreshold2 attribute
	 */
	public int getMqiaCfOffloadThreshold2() {
		return mqiaCfOffloadThreshold2.getValue();
	}

	/**
	 * Setter for mqiaCfOffloadThreshold2 attribute.
	 * @param mqiaCfOffloadThreshold2 the new value of mqiaCfOffloadThreshold2
	 */
	public void setMqiaCfOffloadThreshold2(int mqiaCfOffloadThreshold2) {
		this.mqiaCfOffloadThreshold2.setValue(mqiaCfOffloadThreshold2);
	}
	/**
	 * Gets the reference for attribute mqiaCfOffloadThreshold3.
	 * @return the mqiaCfOffloadThreshold3 attribute reference
	 */
	public ElementaryRangeReference getMqiaCfOffloadThreshold3Reference() {
		return mqiaCfOffloadThreshold3.getReference();
	}

	/**
	 * Getter for mqiaCfOffloadThreshold3 attribute.
	 * @return mqiaCfOffloadThreshold3 attribute
	 */
	public int getMqiaCfOffloadThreshold3() {
		return mqiaCfOffloadThreshold3.getValue();
	}

	/**
	 * Setter for mqiaCfOffloadThreshold3 attribute.
	 * @param mqiaCfOffloadThreshold3 the new value of mqiaCfOffloadThreshold3
	 */
	public void setMqiaCfOffloadThreshold3(int mqiaCfOffloadThreshold3) {
		this.mqiaCfOffloadThreshold3.setValue(mqiaCfOffloadThreshold3);
	}
	/**
	 * Gets the reference for attribute mqiaCfRecauto.
	 * @return the mqiaCfRecauto attribute reference
	 */
	public ElementaryRangeReference getMqiaCfRecautoReference() {
		return mqiaCfRecauto.getReference();
	}

	/**
	 * Getter for mqiaCfRecauto attribute.
	 * @return mqiaCfRecauto attribute
	 */
	public int getMqiaCfRecauto() {
		return mqiaCfRecauto.getValue();
	}

	/**
	 * Setter for mqiaCfRecauto attribute.
	 * @param mqiaCfRecauto the new value of mqiaCfRecauto
	 */
	public void setMqiaCfRecauto(int mqiaCfRecauto) {
		this.mqiaCfRecauto.setValue(mqiaCfRecauto);
	}
	/**
	 * Gets the reference for attribute mqiaCfRecover.
	 * @return the mqiaCfRecover attribute reference
	 */
	public ElementaryRangeReference getMqiaCfRecoverReference() {
		return mqiaCfRecover.getReference();
	}

	/**
	 * Getter for mqiaCfRecover attribute.
	 * @return mqiaCfRecover attribute
	 */
	public int getMqiaCfRecover() {
		return mqiaCfRecover.getValue();
	}

	/**
	 * Setter for mqiaCfRecover attribute.
	 * @param mqiaCfRecover the new value of mqiaCfRecover
	 */
	public void setMqiaCfRecover(int mqiaCfRecover) {
		this.mqiaCfRecover.setValue(mqiaCfRecover);
	}
	/**
	 * Gets the reference for attribute mqiaCfSmdsBuffers.
	 * @return the mqiaCfSmdsBuffers attribute reference
	 */
	public ElementaryRangeReference getMqiaCfSmdsBuffersReference() {
		return mqiaCfSmdsBuffers.getReference();
	}

	/**
	 * Getter for mqiaCfSmdsBuffers attribute.
	 * @return mqiaCfSmdsBuffers attribute
	 */
	public int getMqiaCfSmdsBuffers() {
		return mqiaCfSmdsBuffers.getValue();
	}

	/**
	 * Setter for mqiaCfSmdsBuffers attribute.
	 * @param mqiaCfSmdsBuffers the new value of mqiaCfSmdsBuffers
	 */
	public void setMqiaCfSmdsBuffers(int mqiaCfSmdsBuffers) {
		this.mqiaCfSmdsBuffers.setValue(mqiaCfSmdsBuffers);
	}
	/**
	 * Gets the reference for attribute mqiaChannelAutoDef.
	 * @return the mqiaChannelAutoDef attribute reference
	 */
	public ElementaryRangeReference getMqiaChannelAutoDefReference() {
		return mqiaChannelAutoDef.getReference();
	}

	/**
	 * Getter for mqiaChannelAutoDef attribute.
	 * @return mqiaChannelAutoDef attribute
	 */
	public int getMqiaChannelAutoDef() {
		return mqiaChannelAutoDef.getValue();
	}

	/**
	 * Setter for mqiaChannelAutoDef attribute.
	 * @param mqiaChannelAutoDef the new value of mqiaChannelAutoDef
	 */
	public void setMqiaChannelAutoDef(int mqiaChannelAutoDef) {
		this.mqiaChannelAutoDef.setValue(mqiaChannelAutoDef);
	}
	/**
	 * Gets the reference for attribute mqiaChannelAutoDefEvent.
	 * @return the mqiaChannelAutoDefEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaChannelAutoDefEventReference() {
		return mqiaChannelAutoDefEvent.getReference();
	}

	/**
	 * Getter for mqiaChannelAutoDefEvent attribute.
	 * @return mqiaChannelAutoDefEvent attribute
	 */
	public int getMqiaChannelAutoDefEvent() {
		return mqiaChannelAutoDefEvent.getValue();
	}

	/**
	 * Setter for mqiaChannelAutoDefEvent attribute.
	 * @param mqiaChannelAutoDefEvent the new value of mqiaChannelAutoDefEvent
	 */
	public void setMqiaChannelAutoDefEvent(int mqiaChannelAutoDefEvent) {
		this.mqiaChannelAutoDefEvent.setValue(mqiaChannelAutoDefEvent);
	}
	/**
	 * Gets the reference for attribute mqiaChannelEvent.
	 * @return the mqiaChannelEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaChannelEventReference() {
		return mqiaChannelEvent.getReference();
	}

	/**
	 * Getter for mqiaChannelEvent attribute.
	 * @return mqiaChannelEvent attribute
	 */
	public int getMqiaChannelEvent() {
		return mqiaChannelEvent.getValue();
	}

	/**
	 * Setter for mqiaChannelEvent attribute.
	 * @param mqiaChannelEvent the new value of mqiaChannelEvent
	 */
	public void setMqiaChannelEvent(int mqiaChannelEvent) {
		this.mqiaChannelEvent.setValue(mqiaChannelEvent);
	}
	/**
	 * Gets the reference for attribute mqiaCheckClientBinding.
	 * @return the mqiaCheckClientBinding attribute reference
	 */
	public ElementaryRangeReference getMqiaCheckClientBindingReference() {
		return mqiaCheckClientBinding.getReference();
	}

	/**
	 * Getter for mqiaCheckClientBinding attribute.
	 * @return mqiaCheckClientBinding attribute
	 */
	public int getMqiaCheckClientBinding() {
		return mqiaCheckClientBinding.getValue();
	}

	/**
	 * Setter for mqiaCheckClientBinding attribute.
	 * @param mqiaCheckClientBinding the new value of mqiaCheckClientBinding
	 */
	public void setMqiaCheckClientBinding(int mqiaCheckClientBinding) {
		this.mqiaCheckClientBinding.setValue(mqiaCheckClientBinding);
	}
	/**
	 * Gets the reference for attribute mqiaCheckLocalBinding.
	 * @return the mqiaCheckLocalBinding attribute reference
	 */
	public ElementaryRangeReference getMqiaCheckLocalBindingReference() {
		return mqiaCheckLocalBinding.getReference();
	}

	/**
	 * Getter for mqiaCheckLocalBinding attribute.
	 * @return mqiaCheckLocalBinding attribute
	 */
	public int getMqiaCheckLocalBinding() {
		return mqiaCheckLocalBinding.getValue();
	}

	/**
	 * Setter for mqiaCheckLocalBinding attribute.
	 * @param mqiaCheckLocalBinding the new value of mqiaCheckLocalBinding
	 */
	public void setMqiaCheckLocalBinding(int mqiaCheckLocalBinding) {
		this.mqiaCheckLocalBinding.setValue(mqiaCheckLocalBinding);
	}
	/**
	 * Gets the reference for attribute mqiaChinitAdapters.
	 * @return the mqiaChinitAdapters attribute reference
	 */
	public ElementaryRangeReference getMqiaChinitAdaptersReference() {
		return mqiaChinitAdapters.getReference();
	}

	/**
	 * Getter for mqiaChinitAdapters attribute.
	 * @return mqiaChinitAdapters attribute
	 */
	public int getMqiaChinitAdapters() {
		return mqiaChinitAdapters.getValue();
	}

	/**
	 * Setter for mqiaChinitAdapters attribute.
	 * @param mqiaChinitAdapters the new value of mqiaChinitAdapters
	 */
	public void setMqiaChinitAdapters(int mqiaChinitAdapters) {
		this.mqiaChinitAdapters.setValue(mqiaChinitAdapters);
	}
	/**
	 * Gets the reference for attribute mqiaChinitControl.
	 * @return the mqiaChinitControl attribute reference
	 */
	public ElementaryRangeReference getMqiaChinitControlReference() {
		return mqiaChinitControl.getReference();
	}

	/**
	 * Getter for mqiaChinitControl attribute.
	 * @return mqiaChinitControl attribute
	 */
	public int getMqiaChinitControl() {
		return mqiaChinitControl.getValue();
	}

	/**
	 * Setter for mqiaChinitControl attribute.
	 * @param mqiaChinitControl the new value of mqiaChinitControl
	 */
	public void setMqiaChinitControl(int mqiaChinitControl) {
		this.mqiaChinitControl.setValue(mqiaChinitControl);
	}
	/**
	 * Gets the reference for attribute mqiaChinitDispatchers.
	 * @return the mqiaChinitDispatchers attribute reference
	 */
	public ElementaryRangeReference getMqiaChinitDispatchersReference() {
		return mqiaChinitDispatchers.getReference();
	}

	/**
	 * Getter for mqiaChinitDispatchers attribute.
	 * @return mqiaChinitDispatchers attribute
	 */
	public int getMqiaChinitDispatchers() {
		return mqiaChinitDispatchers.getValue();
	}

	/**
	 * Setter for mqiaChinitDispatchers attribute.
	 * @param mqiaChinitDispatchers the new value of mqiaChinitDispatchers
	 */
	public void setMqiaChinitDispatchers(int mqiaChinitDispatchers) {
		this.mqiaChinitDispatchers.setValue(mqiaChinitDispatchers);
	}
	/**
	 * Gets the reference for attribute mqiaChinitTraceAutoStart.
	 * @return the mqiaChinitTraceAutoStart attribute reference
	 */
	public ElementaryRangeReference getMqiaChinitTraceAutoStartReference() {
		return mqiaChinitTraceAutoStart.getReference();
	}

	/**
	 * Getter for mqiaChinitTraceAutoStart attribute.
	 * @return mqiaChinitTraceAutoStart attribute
	 */
	public int getMqiaChinitTraceAutoStart() {
		return mqiaChinitTraceAutoStart.getValue();
	}

	/**
	 * Setter for mqiaChinitTraceAutoStart attribute.
	 * @param mqiaChinitTraceAutoStart the new value of mqiaChinitTraceAutoStart
	 */
	public void setMqiaChinitTraceAutoStart(int mqiaChinitTraceAutoStart) {
		this.mqiaChinitTraceAutoStart.setValue(mqiaChinitTraceAutoStart);
	}
	/**
	 * Gets the reference for attribute mqiaChinitTraceTableSize.
	 * @return the mqiaChinitTraceTableSize attribute reference
	 */
	public ElementaryRangeReference getMqiaChinitTraceTableSizeReference() {
		return mqiaChinitTraceTableSize.getReference();
	}

	/**
	 * Getter for mqiaChinitTraceTableSize attribute.
	 * @return mqiaChinitTraceTableSize attribute
	 */
	public int getMqiaChinitTraceTableSize() {
		return mqiaChinitTraceTableSize.getValue();
	}

	/**
	 * Setter for mqiaChinitTraceTableSize attribute.
	 * @param mqiaChinitTraceTableSize the new value of mqiaChinitTraceTableSize
	 */
	public void setMqiaChinitTraceTableSize(int mqiaChinitTraceTableSize) {
		this.mqiaChinitTraceTableSize.setValue(mqiaChinitTraceTableSize);
	}
	/**
	 * Gets the reference for attribute mqiaChlauthRecords.
	 * @return the mqiaChlauthRecords attribute reference
	 */
	public ElementaryRangeReference getMqiaChlauthRecordsReference() {
		return mqiaChlauthRecords.getReference();
	}

	/**
	 * Getter for mqiaChlauthRecords attribute.
	 * @return mqiaChlauthRecords attribute
	 */
	public int getMqiaChlauthRecords() {
		return mqiaChlauthRecords.getValue();
	}

	/**
	 * Setter for mqiaChlauthRecords attribute.
	 * @param mqiaChlauthRecords the new value of mqiaChlauthRecords
	 */
	public void setMqiaChlauthRecords(int mqiaChlauthRecords) {
		this.mqiaChlauthRecords.setValue(mqiaChlauthRecords);
	}
	/**
	 * Gets the reference for attribute mqiaClusterObjectState.
	 * @return the mqiaClusterObjectState attribute reference
	 */
	public ElementaryRangeReference getMqiaClusterObjectStateReference() {
		return mqiaClusterObjectState.getReference();
	}

	/**
	 * Getter for mqiaClusterObjectState attribute.
	 * @return mqiaClusterObjectState attribute
	 */
	public int getMqiaClusterObjectState() {
		return mqiaClusterObjectState.getValue();
	}

	/**
	 * Setter for mqiaClusterObjectState attribute.
	 * @param mqiaClusterObjectState the new value of mqiaClusterObjectState
	 */
	public void setMqiaClusterObjectState(int mqiaClusterObjectState) {
		this.mqiaClusterObjectState.setValue(mqiaClusterObjectState);
	}
	/**
	 * Gets the reference for attribute mqiaClusterPubRoute.
	 * @return the mqiaClusterPubRoute attribute reference
	 */
	public ElementaryRangeReference getMqiaClusterPubRouteReference() {
		return mqiaClusterPubRoute.getReference();
	}

	/**
	 * Getter for mqiaClusterPubRoute attribute.
	 * @return mqiaClusterPubRoute attribute
	 */
	public int getMqiaClusterPubRoute() {
		return mqiaClusterPubRoute.getValue();
	}

	/**
	 * Setter for mqiaClusterPubRoute attribute.
	 * @param mqiaClusterPubRoute the new value of mqiaClusterPubRoute
	 */
	public void setMqiaClusterPubRoute(int mqiaClusterPubRoute) {
		this.mqiaClusterPubRoute.setValue(mqiaClusterPubRoute);
	}
	/**
	 * Gets the reference for attribute mqiaClusterQType.
	 * @return the mqiaClusterQType attribute reference
	 */
	public ElementaryRangeReference getMqiaClusterQTypeReference() {
		return mqiaClusterQType.getReference();
	}

	/**
	 * Getter for mqiaClusterQType attribute.
	 * @return mqiaClusterQType attribute
	 */
	public int getMqiaClusterQType() {
		return mqiaClusterQType.getValue();
	}

	/**
	 * Setter for mqiaClusterQType attribute.
	 * @param mqiaClusterQType the new value of mqiaClusterQType
	 */
	public void setMqiaClusterQType(int mqiaClusterQType) {
		this.mqiaClusterQType.setValue(mqiaClusterQType);
	}
	/**
	 * Gets the reference for attribute mqiaClusterWorkloadLength.
	 * @return the mqiaClusterWorkloadLength attribute reference
	 */
	public ElementaryRangeReference getMqiaClusterWorkloadLengthReference() {
		return mqiaClusterWorkloadLength.getReference();
	}

	/**
	 * Getter for mqiaClusterWorkloadLength attribute.
	 * @return mqiaClusterWorkloadLength attribute
	 */
	public int getMqiaClusterWorkloadLength() {
		return mqiaClusterWorkloadLength.getValue();
	}

	/**
	 * Setter for mqiaClusterWorkloadLength attribute.
	 * @param mqiaClusterWorkloadLength the new value of mqiaClusterWorkloadLength
	 */
	public void setMqiaClusterWorkloadLength(int mqiaClusterWorkloadLength) {
		this.mqiaClusterWorkloadLength.setValue(mqiaClusterWorkloadLength);
	}
	/**
	 * Gets the reference for attribute mqiaClwlMruChannels.
	 * @return the mqiaClwlMruChannels attribute reference
	 */
	public ElementaryRangeReference getMqiaClwlMruChannelsReference() {
		return mqiaClwlMruChannels.getReference();
	}

	/**
	 * Getter for mqiaClwlMruChannels attribute.
	 * @return mqiaClwlMruChannels attribute
	 */
	public int getMqiaClwlMruChannels() {
		return mqiaClwlMruChannels.getValue();
	}

	/**
	 * Setter for mqiaClwlMruChannels attribute.
	 * @param mqiaClwlMruChannels the new value of mqiaClwlMruChannels
	 */
	public void setMqiaClwlMruChannels(int mqiaClwlMruChannels) {
		this.mqiaClwlMruChannels.setValue(mqiaClwlMruChannels);
	}
	/**
	 * Gets the reference for attribute mqiaClwlQPriority.
	 * @return the mqiaClwlQPriority attribute reference
	 */
	public ElementaryRangeReference getMqiaClwlQPriorityReference() {
		return mqiaClwlQPriority.getReference();
	}

	/**
	 * Getter for mqiaClwlQPriority attribute.
	 * @return mqiaClwlQPriority attribute
	 */
	public int getMqiaClwlQPriority() {
		return mqiaClwlQPriority.getValue();
	}

	/**
	 * Setter for mqiaClwlQPriority attribute.
	 * @param mqiaClwlQPriority the new value of mqiaClwlQPriority
	 */
	public void setMqiaClwlQPriority(int mqiaClwlQPriority) {
		this.mqiaClwlQPriority.setValue(mqiaClwlQPriority);
	}
	/**
	 * Gets the reference for attribute mqiaClwlQRank.
	 * @return the mqiaClwlQRank attribute reference
	 */
	public ElementaryRangeReference getMqiaClwlQRankReference() {
		return mqiaClwlQRank.getReference();
	}

	/**
	 * Getter for mqiaClwlQRank attribute.
	 * @return mqiaClwlQRank attribute
	 */
	public int getMqiaClwlQRank() {
		return mqiaClwlQRank.getValue();
	}

	/**
	 * Setter for mqiaClwlQRank attribute.
	 * @param mqiaClwlQRank the new value of mqiaClwlQRank
	 */
	public void setMqiaClwlQRank(int mqiaClwlQRank) {
		this.mqiaClwlQRank.setValue(mqiaClwlQRank);
	}
	/**
	 * Gets the reference for attribute mqiaClwlUseq.
	 * @return the mqiaClwlUseq attribute reference
	 */
	public ElementaryRangeReference getMqiaClwlUseqReference() {
		return mqiaClwlUseq.getReference();
	}

	/**
	 * Getter for mqiaClwlUseq attribute.
	 * @return mqiaClwlUseq attribute
	 */
	public int getMqiaClwlUseq() {
		return mqiaClwlUseq.getValue();
	}

	/**
	 * Setter for mqiaClwlUseq attribute.
	 * @param mqiaClwlUseq the new value of mqiaClwlUseq
	 */
	public void setMqiaClwlUseq(int mqiaClwlUseq) {
		this.mqiaClwlUseq.setValue(mqiaClwlUseq);
	}
	/**
	 * Gets the reference for attribute mqiaCmdServerAuto.
	 * @return the mqiaCmdServerAuto attribute reference
	 */
	public ElementaryRangeReference getMqiaCmdServerAutoReference() {
		return mqiaCmdServerAuto.getReference();
	}

	/**
	 * Getter for mqiaCmdServerAuto attribute.
	 * @return mqiaCmdServerAuto attribute
	 */
	public int getMqiaCmdServerAuto() {
		return mqiaCmdServerAuto.getValue();
	}

	/**
	 * Setter for mqiaCmdServerAuto attribute.
	 * @param mqiaCmdServerAuto the new value of mqiaCmdServerAuto
	 */
	public void setMqiaCmdServerAuto(int mqiaCmdServerAuto) {
		this.mqiaCmdServerAuto.setValue(mqiaCmdServerAuto);
	}
	/**
	 * Gets the reference for attribute mqiaCmdServerControl.
	 * @return the mqiaCmdServerControl attribute reference
	 */
	public ElementaryRangeReference getMqiaCmdServerControlReference() {
		return mqiaCmdServerControl.getReference();
	}

	/**
	 * Getter for mqiaCmdServerControl attribute.
	 * @return mqiaCmdServerControl attribute
	 */
	public int getMqiaCmdServerControl() {
		return mqiaCmdServerControl.getValue();
	}

	/**
	 * Setter for mqiaCmdServerControl attribute.
	 * @param mqiaCmdServerControl the new value of mqiaCmdServerControl
	 */
	public void setMqiaCmdServerControl(int mqiaCmdServerControl) {
		this.mqiaCmdServerControl.setValue(mqiaCmdServerControl);
	}
	/**
	 * Gets the reference for attribute mqiaCmdServerConvertMsg.
	 * @return the mqiaCmdServerConvertMsg attribute reference
	 */
	public ElementaryRangeReference getMqiaCmdServerConvertMsgReference() {
		return mqiaCmdServerConvertMsg.getReference();
	}

	/**
	 * Getter for mqiaCmdServerConvertMsg attribute.
	 * @return mqiaCmdServerConvertMsg attribute
	 */
	public int getMqiaCmdServerConvertMsg() {
		return mqiaCmdServerConvertMsg.getValue();
	}

	/**
	 * Setter for mqiaCmdServerConvertMsg attribute.
	 * @param mqiaCmdServerConvertMsg the new value of mqiaCmdServerConvertMsg
	 */
	public void setMqiaCmdServerConvertMsg(int mqiaCmdServerConvertMsg) {
		this.mqiaCmdServerConvertMsg.setValue(mqiaCmdServerConvertMsg);
	}
	/**
	 * Gets the reference for attribute mqiaCmdServerDlqMsg.
	 * @return the mqiaCmdServerDlqMsg attribute reference
	 */
	public ElementaryRangeReference getMqiaCmdServerDlqMsgReference() {
		return mqiaCmdServerDlqMsg.getReference();
	}

	/**
	 * Getter for mqiaCmdServerDlqMsg attribute.
	 * @return mqiaCmdServerDlqMsg attribute
	 */
	public int getMqiaCmdServerDlqMsg() {
		return mqiaCmdServerDlqMsg.getValue();
	}

	/**
	 * Setter for mqiaCmdServerDlqMsg attribute.
	 * @param mqiaCmdServerDlqMsg the new value of mqiaCmdServerDlqMsg
	 */
	public void setMqiaCmdServerDlqMsg(int mqiaCmdServerDlqMsg) {
		this.mqiaCmdServerDlqMsg.setValue(mqiaCmdServerDlqMsg);
	}
	/**
	 * Gets the reference for attribute mqiaCodedCharSetId.
	 * @return the mqiaCodedCharSetId attribute reference
	 */
	public ElementaryRangeReference getMqiaCodedCharSetIdReference() {
		return mqiaCodedCharSetId.getReference();
	}

	/**
	 * Getter for mqiaCodedCharSetId attribute.
	 * @return mqiaCodedCharSetId attribute
	 */
	public int getMqiaCodedCharSetId() {
		return mqiaCodedCharSetId.getValue();
	}

	/**
	 * Setter for mqiaCodedCharSetId attribute.
	 * @param mqiaCodedCharSetId the new value of mqiaCodedCharSetId
	 */
	public void setMqiaCodedCharSetId(int mqiaCodedCharSetId) {
		this.mqiaCodedCharSetId.setValue(mqiaCodedCharSetId);
	}
	/**
	 * Gets the reference for attribute mqiaCommandEvent.
	 * @return the mqiaCommandEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaCommandEventReference() {
		return mqiaCommandEvent.getReference();
	}

	/**
	 * Getter for mqiaCommandEvent attribute.
	 * @return mqiaCommandEvent attribute
	 */
	public int getMqiaCommandEvent() {
		return mqiaCommandEvent.getValue();
	}

	/**
	 * Setter for mqiaCommandEvent attribute.
	 * @param mqiaCommandEvent the new value of mqiaCommandEvent
	 */
	public void setMqiaCommandEvent(int mqiaCommandEvent) {
		this.mqiaCommandEvent.setValue(mqiaCommandEvent);
	}
	/**
	 * Gets the reference for attribute mqiaCommandLevel.
	 * @return the mqiaCommandLevel attribute reference
	 */
	public ElementaryRangeReference getMqiaCommandLevelReference() {
		return mqiaCommandLevel.getReference();
	}

	/**
	 * Getter for mqiaCommandLevel attribute.
	 * @return mqiaCommandLevel attribute
	 */
	public int getMqiaCommandLevel() {
		return mqiaCommandLevel.getValue();
	}

	/**
	 * Setter for mqiaCommandLevel attribute.
	 * @param mqiaCommandLevel the new value of mqiaCommandLevel
	 */
	public void setMqiaCommandLevel(int mqiaCommandLevel) {
		this.mqiaCommandLevel.setValue(mqiaCommandLevel);
	}
	/**
	 * Gets the reference for attribute mqiaCommEvent.
	 * @return the mqiaCommEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaCommEventReference() {
		return mqiaCommEvent.getReference();
	}

	/**
	 * Getter for mqiaCommEvent attribute.
	 * @return mqiaCommEvent attribute
	 */
	public int getMqiaCommEvent() {
		return mqiaCommEvent.getValue();
	}

	/**
	 * Setter for mqiaCommEvent attribute.
	 * @param mqiaCommEvent the new value of mqiaCommEvent
	 */
	public void setMqiaCommEvent(int mqiaCommEvent) {
		this.mqiaCommEvent.setValue(mqiaCommEvent);
	}
	/**
	 * Gets the reference for attribute mqiaCommInfoType.
	 * @return the mqiaCommInfoType attribute reference
	 */
	public ElementaryRangeReference getMqiaCommInfoTypeReference() {
		return mqiaCommInfoType.getReference();
	}

	/**
	 * Getter for mqiaCommInfoType attribute.
	 * @return mqiaCommInfoType attribute
	 */
	public int getMqiaCommInfoType() {
		return mqiaCommInfoType.getValue();
	}

	/**
	 * Setter for mqiaCommInfoType attribute.
	 * @param mqiaCommInfoType the new value of mqiaCommInfoType
	 */
	public void setMqiaCommInfoType(int mqiaCommInfoType) {
		this.mqiaCommInfoType.setValue(mqiaCommInfoType);
	}
	/**
	 * Gets the reference for attribute mqiaConfigurationEvent.
	 * @return the mqiaConfigurationEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaConfigurationEventReference() {
		return mqiaConfigurationEvent.getReference();
	}

	/**
	 * Getter for mqiaConfigurationEvent attribute.
	 * @return mqiaConfigurationEvent attribute
	 */
	public int getMqiaConfigurationEvent() {
		return mqiaConfigurationEvent.getValue();
	}

	/**
	 * Setter for mqiaConfigurationEvent attribute.
	 * @param mqiaConfigurationEvent the new value of mqiaConfigurationEvent
	 */
	public void setMqiaConfigurationEvent(int mqiaConfigurationEvent) {
		this.mqiaConfigurationEvent.setValue(mqiaConfigurationEvent);
	}
	/**
	 * Gets the reference for attribute mqiaCpiLevel.
	 * @return the mqiaCpiLevel attribute reference
	 */
	public ElementaryRangeReference getMqiaCpiLevelReference() {
		return mqiaCpiLevel.getReference();
	}

	/**
	 * Getter for mqiaCpiLevel attribute.
	 * @return mqiaCpiLevel attribute
	 */
	public int getMqiaCpiLevel() {
		return mqiaCpiLevel.getValue();
	}

	/**
	 * Setter for mqiaCpiLevel attribute.
	 * @param mqiaCpiLevel the new value of mqiaCpiLevel
	 */
	public void setMqiaCpiLevel(int mqiaCpiLevel) {
		this.mqiaCpiLevel.setValue(mqiaCpiLevel);
	}
	/**
	 * Gets the reference for attribute mqiaCurrentQDepth.
	 * @return the mqiaCurrentQDepth attribute reference
	 */
	public ElementaryRangeReference getMqiaCurrentQDepthReference() {
		return mqiaCurrentQDepth.getReference();
	}

	/**
	 * Getter for mqiaCurrentQDepth attribute.
	 * @return mqiaCurrentQDepth attribute
	 */
	public int getMqiaCurrentQDepth() {
		return mqiaCurrentQDepth.getValue();
	}

	/**
	 * Setter for mqiaCurrentQDepth attribute.
	 * @param mqiaCurrentQDepth the new value of mqiaCurrentQDepth
	 */
	public void setMqiaCurrentQDepth(int mqiaCurrentQDepth) {
		this.mqiaCurrentQDepth.setValue(mqiaCurrentQDepth);
	}
	/**
	 * Gets the reference for attribute mqiaDefinitionType.
	 * @return the mqiaDefinitionType attribute reference
	 */
	public ElementaryRangeReference getMqiaDefinitionTypeReference() {
		return mqiaDefinitionType.getReference();
	}

	/**
	 * Getter for mqiaDefinitionType attribute.
	 * @return mqiaDefinitionType attribute
	 */
	public int getMqiaDefinitionType() {
		return mqiaDefinitionType.getValue();
	}

	/**
	 * Setter for mqiaDefinitionType attribute.
	 * @param mqiaDefinitionType the new value of mqiaDefinitionType
	 */
	public void setMqiaDefinitionType(int mqiaDefinitionType) {
		this.mqiaDefinitionType.setValue(mqiaDefinitionType);
	}
	/**
	 * Gets the reference for attribute mqiaDefBind.
	 * @return the mqiaDefBind attribute reference
	 */
	public ElementaryRangeReference getMqiaDefBindReference() {
		return mqiaDefBind.getReference();
	}

	/**
	 * Getter for mqiaDefBind attribute.
	 * @return mqiaDefBind attribute
	 */
	public int getMqiaDefBind() {
		return mqiaDefBind.getValue();
	}

	/**
	 * Setter for mqiaDefBind attribute.
	 * @param mqiaDefBind the new value of mqiaDefBind
	 */
	public void setMqiaDefBind(int mqiaDefBind) {
		this.mqiaDefBind.setValue(mqiaDefBind);
	}
	/**
	 * Gets the reference for attribute mqiaDefClusterXmitQType.
	 * @return the mqiaDefClusterXmitQType attribute reference
	 */
	public ElementaryRangeReference getMqiaDefClusterXmitQTypeReference() {
		return mqiaDefClusterXmitQType.getReference();
	}

	/**
	 * Getter for mqiaDefClusterXmitQType attribute.
	 * @return mqiaDefClusterXmitQType attribute
	 */
	public int getMqiaDefClusterXmitQType() {
		return mqiaDefClusterXmitQType.getValue();
	}

	/**
	 * Setter for mqiaDefClusterXmitQType attribute.
	 * @param mqiaDefClusterXmitQType the new value of mqiaDefClusterXmitQType
	 */
	public void setMqiaDefClusterXmitQType(int mqiaDefClusterXmitQType) {
		this.mqiaDefClusterXmitQType.setValue(mqiaDefClusterXmitQType);
	}
	/**
	 * Gets the reference for attribute mqiaDefInputOpenOption.
	 * @return the mqiaDefInputOpenOption attribute reference
	 */
	public ElementaryRangeReference getMqiaDefInputOpenOptionReference() {
		return mqiaDefInputOpenOption.getReference();
	}

	/**
	 * Getter for mqiaDefInputOpenOption attribute.
	 * @return mqiaDefInputOpenOption attribute
	 */
	public int getMqiaDefInputOpenOption() {
		return mqiaDefInputOpenOption.getValue();
	}

	/**
	 * Setter for mqiaDefInputOpenOption attribute.
	 * @param mqiaDefInputOpenOption the new value of mqiaDefInputOpenOption
	 */
	public void setMqiaDefInputOpenOption(int mqiaDefInputOpenOption) {
		this.mqiaDefInputOpenOption.setValue(mqiaDefInputOpenOption);
	}
	/**
	 * Gets the reference for attribute mqiaDefPersistence.
	 * @return the mqiaDefPersistence attribute reference
	 */
	public ElementaryRangeReference getMqiaDefPersistenceReference() {
		return mqiaDefPersistence.getReference();
	}

	/**
	 * Getter for mqiaDefPersistence attribute.
	 * @return mqiaDefPersistence attribute
	 */
	public int getMqiaDefPersistence() {
		return mqiaDefPersistence.getValue();
	}

	/**
	 * Setter for mqiaDefPersistence attribute.
	 * @param mqiaDefPersistence the new value of mqiaDefPersistence
	 */
	public void setMqiaDefPersistence(int mqiaDefPersistence) {
		this.mqiaDefPersistence.setValue(mqiaDefPersistence);
	}
	/**
	 * Gets the reference for attribute mqiaDefPriority.
	 * @return the mqiaDefPriority attribute reference
	 */
	public ElementaryRangeReference getMqiaDefPriorityReference() {
		return mqiaDefPriority.getReference();
	}

	/**
	 * Getter for mqiaDefPriority attribute.
	 * @return mqiaDefPriority attribute
	 */
	public int getMqiaDefPriority() {
		return mqiaDefPriority.getValue();
	}

	/**
	 * Setter for mqiaDefPriority attribute.
	 * @param mqiaDefPriority the new value of mqiaDefPriority
	 */
	public void setMqiaDefPriority(int mqiaDefPriority) {
		this.mqiaDefPriority.setValue(mqiaDefPriority);
	}
	/**
	 * Gets the reference for attribute mqiaDefPutResponseType.
	 * @return the mqiaDefPutResponseType attribute reference
	 */
	public ElementaryRangeReference getMqiaDefPutResponseTypeReference() {
		return mqiaDefPutResponseType.getReference();
	}

	/**
	 * Getter for mqiaDefPutResponseType attribute.
	 * @return mqiaDefPutResponseType attribute
	 */
	public int getMqiaDefPutResponseType() {
		return mqiaDefPutResponseType.getValue();
	}

	/**
	 * Setter for mqiaDefPutResponseType attribute.
	 * @param mqiaDefPutResponseType the new value of mqiaDefPutResponseType
	 */
	public void setMqiaDefPutResponseType(int mqiaDefPutResponseType) {
		this.mqiaDefPutResponseType.setValue(mqiaDefPutResponseType);
	}
	/**
	 * Gets the reference for attribute mqiaDefReadAhead.
	 * @return the mqiaDefReadAhead attribute reference
	 */
	public ElementaryRangeReference getMqiaDefReadAheadReference() {
		return mqiaDefReadAhead.getReference();
	}

	/**
	 * Getter for mqiaDefReadAhead attribute.
	 * @return mqiaDefReadAhead attribute
	 */
	public int getMqiaDefReadAhead() {
		return mqiaDefReadAhead.getValue();
	}

	/**
	 * Setter for mqiaDefReadAhead attribute.
	 * @param mqiaDefReadAhead the new value of mqiaDefReadAhead
	 */
	public void setMqiaDefReadAhead(int mqiaDefReadAhead) {
		this.mqiaDefReadAhead.setValue(mqiaDefReadAhead);
	}
	/**
	 * Gets the reference for attribute mqiaDisplayType.
	 * @return the mqiaDisplayType attribute reference
	 */
	public ElementaryRangeReference getMqiaDisplayTypeReference() {
		return mqiaDisplayType.getReference();
	}

	/**
	 * Getter for mqiaDisplayType attribute.
	 * @return mqiaDisplayType attribute
	 */
	public int getMqiaDisplayType() {
		return mqiaDisplayType.getValue();
	}

	/**
	 * Setter for mqiaDisplayType attribute.
	 * @param mqiaDisplayType the new value of mqiaDisplayType
	 */
	public void setMqiaDisplayType(int mqiaDisplayType) {
		this.mqiaDisplayType.setValue(mqiaDisplayType);
	}
	/**
	 * Gets the reference for attribute mqiaDistLists.
	 * @return the mqiaDistLists attribute reference
	 */
	public ElementaryRangeReference getMqiaDistListsReference() {
		return mqiaDistLists.getReference();
	}

	/**
	 * Getter for mqiaDistLists attribute.
	 * @return mqiaDistLists attribute
	 */
	public int getMqiaDistLists() {
		return mqiaDistLists.getValue();
	}

	/**
	 * Setter for mqiaDistLists attribute.
	 * @param mqiaDistLists the new value of mqiaDistLists
	 */
	public void setMqiaDistLists(int mqiaDistLists) {
		this.mqiaDistLists.setValue(mqiaDistLists);
	}
	/**
	 * Gets the reference for attribute mqiaDnsWlm.
	 * @return the mqiaDnsWlm attribute reference
	 */
	public ElementaryRangeReference getMqiaDnsWlmReference() {
		return mqiaDnsWlm.getReference();
	}

	/**
	 * Getter for mqiaDnsWlm attribute.
	 * @return mqiaDnsWlm attribute
	 */
	public int getMqiaDnsWlm() {
		return mqiaDnsWlm.getValue();
	}

	/**
	 * Setter for mqiaDnsWlm attribute.
	 * @param mqiaDnsWlm the new value of mqiaDnsWlm
	 */
	public void setMqiaDnsWlm(int mqiaDnsWlm) {
		this.mqiaDnsWlm.setValue(mqiaDnsWlm);
	}
	/**
	 * Gets the reference for attribute mqiaDurableSub.
	 * @return the mqiaDurableSub attribute reference
	 */
	public ElementaryRangeReference getMqiaDurableSubReference() {
		return mqiaDurableSub.getReference();
	}

	/**
	 * Getter for mqiaDurableSub attribute.
	 * @return mqiaDurableSub attribute
	 */
	public int getMqiaDurableSub() {
		return mqiaDurableSub.getValue();
	}

	/**
	 * Setter for mqiaDurableSub attribute.
	 * @param mqiaDurableSub the new value of mqiaDurableSub
	 */
	public void setMqiaDurableSub(int mqiaDurableSub) {
		this.mqiaDurableSub.setValue(mqiaDurableSub);
	}
	/**
	 * Gets the reference for attribute mqiaEncryptionAlgorithm.
	 * @return the mqiaEncryptionAlgorithm attribute reference
	 */
	public ElementaryRangeReference getMqiaEncryptionAlgorithmReference() {
		return mqiaEncryptionAlgorithm.getReference();
	}

	/**
	 * Getter for mqiaEncryptionAlgorithm attribute.
	 * @return mqiaEncryptionAlgorithm attribute
	 */
	public int getMqiaEncryptionAlgorithm() {
		return mqiaEncryptionAlgorithm.getValue();
	}

	/**
	 * Setter for mqiaEncryptionAlgorithm attribute.
	 * @param mqiaEncryptionAlgorithm the new value of mqiaEncryptionAlgorithm
	 */
	public void setMqiaEncryptionAlgorithm(int mqiaEncryptionAlgorithm) {
		this.mqiaEncryptionAlgorithm.setValue(mqiaEncryptionAlgorithm);
	}
	/**
	 * Gets the reference for attribute mqiaExpiryInterval.
	 * @return the mqiaExpiryInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaExpiryIntervalReference() {
		return mqiaExpiryInterval.getReference();
	}

	/**
	 * Getter for mqiaExpiryInterval attribute.
	 * @return mqiaExpiryInterval attribute
	 */
	public int getMqiaExpiryInterval() {
		return mqiaExpiryInterval.getValue();
	}

	/**
	 * Setter for mqiaExpiryInterval attribute.
	 * @param mqiaExpiryInterval the new value of mqiaExpiryInterval
	 */
	public void setMqiaExpiryInterval(int mqiaExpiryInterval) {
		this.mqiaExpiryInterval.setValue(mqiaExpiryInterval);
	}
	/**
	 * Gets the reference for attribute mqiaFirst.
	 * @return the mqiaFirst attribute reference
	 */
	public ElementaryRangeReference getMqiaFirstReference() {
		return mqiaFirst.getReference();
	}

	/**
	 * Getter for mqiaFirst attribute.
	 * @return mqiaFirst attribute
	 */
	public int getMqiaFirst() {
		return mqiaFirst.getValue();
	}

	/**
	 * Setter for mqiaFirst attribute.
	 * @param mqiaFirst the new value of mqiaFirst
	 */
	public void setMqiaFirst(int mqiaFirst) {
		this.mqiaFirst.setValue(mqiaFirst);
	}
	/**
	 * Gets the reference for attribute mqiaGroupUr.
	 * @return the mqiaGroupUr attribute reference
	 */
	public ElementaryRangeReference getMqiaGroupUrReference() {
		return mqiaGroupUr.getReference();
	}

	/**
	 * Getter for mqiaGroupUr attribute.
	 * @return mqiaGroupUr attribute
	 */
	public int getMqiaGroupUr() {
		return mqiaGroupUr.getValue();
	}

	/**
	 * Setter for mqiaGroupUr attribute.
	 * @param mqiaGroupUr the new value of mqiaGroupUr
	 */
	public void setMqiaGroupUr(int mqiaGroupUr) {
		this.mqiaGroupUr.setValue(mqiaGroupUr);
	}
	/**
	 * Gets the reference for attribute mqiaHardenGetBackout.
	 * @return the mqiaHardenGetBackout attribute reference
	 */
	public ElementaryRangeReference getMqiaHardenGetBackoutReference() {
		return mqiaHardenGetBackout.getReference();
	}

	/**
	 * Getter for mqiaHardenGetBackout attribute.
	 * @return mqiaHardenGetBackout attribute
	 */
	public int getMqiaHardenGetBackout() {
		return mqiaHardenGetBackout.getValue();
	}

	/**
	 * Setter for mqiaHardenGetBackout attribute.
	 * @param mqiaHardenGetBackout the new value of mqiaHardenGetBackout
	 */
	public void setMqiaHardenGetBackout(int mqiaHardenGetBackout) {
		this.mqiaHardenGetBackout.setValue(mqiaHardenGetBackout);
	}
	/**
	 * Gets the reference for attribute mqiaHighQDepth.
	 * @return the mqiaHighQDepth attribute reference
	 */
	public ElementaryRangeReference getMqiaHighQDepthReference() {
		return mqiaHighQDepth.getReference();
	}

	/**
	 * Getter for mqiaHighQDepth attribute.
	 * @return mqiaHighQDepth attribute
	 */
	public int getMqiaHighQDepth() {
		return mqiaHighQDepth.getValue();
	}

	/**
	 * Setter for mqiaHighQDepth attribute.
	 * @param mqiaHighQDepth the new value of mqiaHighQDepth
	 */
	public void setMqiaHighQDepth(int mqiaHighQDepth) {
		this.mqiaHighQDepth.setValue(mqiaHighQDepth);
	}
	/**
	 * Gets the reference for attribute mqiaIgqPutAuthority.
	 * @return the mqiaIgqPutAuthority attribute reference
	 */
	public ElementaryRangeReference getMqiaIgqPutAuthorityReference() {
		return mqiaIgqPutAuthority.getReference();
	}

	/**
	 * Getter for mqiaIgqPutAuthority attribute.
	 * @return mqiaIgqPutAuthority attribute
	 */
	public int getMqiaIgqPutAuthority() {
		return mqiaIgqPutAuthority.getValue();
	}

	/**
	 * Setter for mqiaIgqPutAuthority attribute.
	 * @param mqiaIgqPutAuthority the new value of mqiaIgqPutAuthority
	 */
	public void setMqiaIgqPutAuthority(int mqiaIgqPutAuthority) {
		this.mqiaIgqPutAuthority.setValue(mqiaIgqPutAuthority);
	}
	/**
	 * Gets the reference for attribute mqiaIndexType.
	 * @return the mqiaIndexType attribute reference
	 */
	public ElementaryRangeReference getMqiaIndexTypeReference() {
		return mqiaIndexType.getReference();
	}

	/**
	 * Getter for mqiaIndexType attribute.
	 * @return mqiaIndexType attribute
	 */
	public int getMqiaIndexType() {
		return mqiaIndexType.getValue();
	}

	/**
	 * Setter for mqiaIndexType attribute.
	 * @param mqiaIndexType the new value of mqiaIndexType
	 */
	public void setMqiaIndexType(int mqiaIndexType) {
		this.mqiaIndexType.setValue(mqiaIndexType);
	}
	/**
	 * Gets the reference for attribute mqiaInhibitEvent.
	 * @return the mqiaInhibitEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaInhibitEventReference() {
		return mqiaInhibitEvent.getReference();
	}

	/**
	 * Getter for mqiaInhibitEvent attribute.
	 * @return mqiaInhibitEvent attribute
	 */
	public int getMqiaInhibitEvent() {
		return mqiaInhibitEvent.getValue();
	}

	/**
	 * Setter for mqiaInhibitEvent attribute.
	 * @param mqiaInhibitEvent the new value of mqiaInhibitEvent
	 */
	public void setMqiaInhibitEvent(int mqiaInhibitEvent) {
		this.mqiaInhibitEvent.setValue(mqiaInhibitEvent);
	}
	/**
	 * Gets the reference for attribute mqiaInhibitGet.
	 * @return the mqiaInhibitGet attribute reference
	 */
	public ElementaryRangeReference getMqiaInhibitGetReference() {
		return mqiaInhibitGet.getReference();
	}

	/**
	 * Getter for mqiaInhibitGet attribute.
	 * @return mqiaInhibitGet attribute
	 */
	public int getMqiaInhibitGet() {
		return mqiaInhibitGet.getValue();
	}

	/**
	 * Setter for mqiaInhibitGet attribute.
	 * @param mqiaInhibitGet the new value of mqiaInhibitGet
	 */
	public void setMqiaInhibitGet(int mqiaInhibitGet) {
		this.mqiaInhibitGet.setValue(mqiaInhibitGet);
	}
	/**
	 * Gets the reference for attribute mqiaInhibitPub.
	 * @return the mqiaInhibitPub attribute reference
	 */
	public ElementaryRangeReference getMqiaInhibitPubReference() {
		return mqiaInhibitPub.getReference();
	}

	/**
	 * Getter for mqiaInhibitPub attribute.
	 * @return mqiaInhibitPub attribute
	 */
	public int getMqiaInhibitPub() {
		return mqiaInhibitPub.getValue();
	}

	/**
	 * Setter for mqiaInhibitPub attribute.
	 * @param mqiaInhibitPub the new value of mqiaInhibitPub
	 */
	public void setMqiaInhibitPub(int mqiaInhibitPub) {
		this.mqiaInhibitPub.setValue(mqiaInhibitPub);
	}
	/**
	 * Gets the reference for attribute mqiaInhibitPut.
	 * @return the mqiaInhibitPut attribute reference
	 */
	public ElementaryRangeReference getMqiaInhibitPutReference() {
		return mqiaInhibitPut.getReference();
	}

	/**
	 * Getter for mqiaInhibitPut attribute.
	 * @return mqiaInhibitPut attribute
	 */
	public int getMqiaInhibitPut() {
		return mqiaInhibitPut.getValue();
	}

	/**
	 * Setter for mqiaInhibitPut attribute.
	 * @param mqiaInhibitPut the new value of mqiaInhibitPut
	 */
	public void setMqiaInhibitPut(int mqiaInhibitPut) {
		this.mqiaInhibitPut.setValue(mqiaInhibitPut);
	}
	/**
	 * Gets the reference for attribute mqiaInhibitSub.
	 * @return the mqiaInhibitSub attribute reference
	 */
	public ElementaryRangeReference getMqiaInhibitSubReference() {
		return mqiaInhibitSub.getReference();
	}

	/**
	 * Getter for mqiaInhibitSub attribute.
	 * @return mqiaInhibitSub attribute
	 */
	public int getMqiaInhibitSub() {
		return mqiaInhibitSub.getValue();
	}

	/**
	 * Setter for mqiaInhibitSub attribute.
	 * @param mqiaInhibitSub the new value of mqiaInhibitSub
	 */
	public void setMqiaInhibitSub(int mqiaInhibitSub) {
		this.mqiaInhibitSub.setValue(mqiaInhibitSub);
	}
	/**
	 * Gets the reference for attribute mqiaIntraGroupQueuing.
	 * @return the mqiaIntraGroupQueuing attribute reference
	 */
	public ElementaryRangeReference getMqiaIntraGroupQueuingReference() {
		return mqiaIntraGroupQueuing.getReference();
	}

	/**
	 * Getter for mqiaIntraGroupQueuing attribute.
	 * @return mqiaIntraGroupQueuing attribute
	 */
	public int getMqiaIntraGroupQueuing() {
		return mqiaIntraGroupQueuing.getValue();
	}

	/**
	 * Setter for mqiaIntraGroupQueuing attribute.
	 * @param mqiaIntraGroupQueuing the new value of mqiaIntraGroupQueuing
	 */
	public void setMqiaIntraGroupQueuing(int mqiaIntraGroupQueuing) {
		this.mqiaIntraGroupQueuing.setValue(mqiaIntraGroupQueuing);
	}
	/**
	 * Gets the reference for attribute mqiaIpAddressVersion.
	 * @return the mqiaIpAddressVersion attribute reference
	 */
	public ElementaryRangeReference getMqiaIpAddressVersionReference() {
		return mqiaIpAddressVersion.getReference();
	}

	/**
	 * Getter for mqiaIpAddressVersion attribute.
	 * @return mqiaIpAddressVersion attribute
	 */
	public int getMqiaIpAddressVersion() {
		return mqiaIpAddressVersion.getValue();
	}

	/**
	 * Setter for mqiaIpAddressVersion attribute.
	 * @param mqiaIpAddressVersion the new value of mqiaIpAddressVersion
	 */
	public void setMqiaIpAddressVersion(int mqiaIpAddressVersion) {
		this.mqiaIpAddressVersion.setValue(mqiaIpAddressVersion);
	}
	/**
	 * Gets the reference for attribute mqiaKeyReuseCount.
	 * @return the mqiaKeyReuseCount attribute reference
	 */
	public ElementaryRangeReference getMqiaKeyReuseCountReference() {
		return mqiaKeyReuseCount.getReference();
	}

	/**
	 * Getter for mqiaKeyReuseCount attribute.
	 * @return mqiaKeyReuseCount attribute
	 */
	public int getMqiaKeyReuseCount() {
		return mqiaKeyReuseCount.getValue();
	}

	/**
	 * Setter for mqiaKeyReuseCount attribute.
	 * @param mqiaKeyReuseCount the new value of mqiaKeyReuseCount
	 */
	public void setMqiaKeyReuseCount(int mqiaKeyReuseCount) {
		this.mqiaKeyReuseCount.setValue(mqiaKeyReuseCount);
	}
	/**
	 * Gets the reference for attribute mqiaLast.
	 * @return the mqiaLast attribute reference
	 */
	public ElementaryRangeReference getMqiaLastReference() {
		return mqiaLast.getReference();
	}

	/**
	 * Getter for mqiaLast attribute.
	 * @return mqiaLast attribute
	 */
	public int getMqiaLast() {
		return mqiaLast.getValue();
	}

	/**
	 * Setter for mqiaLast attribute.
	 * @param mqiaLast the new value of mqiaLast
	 */
	public void setMqiaLast(int mqiaLast) {
		this.mqiaLast.setValue(mqiaLast);
	}
	/**
	 * Gets the reference for attribute mqiaLastUsed.
	 * @return the mqiaLastUsed attribute reference
	 */
	public ElementaryRangeReference getMqiaLastUsedReference() {
		return mqiaLastUsed.getReference();
	}

	/**
	 * Getter for mqiaLastUsed attribute.
	 * @return mqiaLastUsed attribute
	 */
	public int getMqiaLastUsed() {
		return mqiaLastUsed.getValue();
	}

	/**
	 * Setter for mqiaLastUsed attribute.
	 * @param mqiaLastUsed the new value of mqiaLastUsed
	 */
	public void setMqiaLastUsed(int mqiaLastUsed) {
		this.mqiaLastUsed.setValue(mqiaLastUsed);
	}
	/**
	 * Gets the reference for attribute mqiaLdapAuthormd.
	 * @return the mqiaLdapAuthormd attribute reference
	 */
	public ElementaryRangeReference getMqiaLdapAuthormdReference() {
		return mqiaLdapAuthormd.getReference();
	}

	/**
	 * Getter for mqiaLdapAuthormd attribute.
	 * @return mqiaLdapAuthormd attribute
	 */
	public int getMqiaLdapAuthormd() {
		return mqiaLdapAuthormd.getValue();
	}

	/**
	 * Setter for mqiaLdapAuthormd attribute.
	 * @param mqiaLdapAuthormd the new value of mqiaLdapAuthormd
	 */
	public void setMqiaLdapAuthormd(int mqiaLdapAuthormd) {
		this.mqiaLdapAuthormd.setValue(mqiaLdapAuthormd);
	}
	/**
	 * Gets the reference for attribute mqiaLdapNestgrp.
	 * @return the mqiaLdapNestgrp attribute reference
	 */
	public ElementaryRangeReference getMqiaLdapNestgrpReference() {
		return mqiaLdapNestgrp.getReference();
	}

	/**
	 * Getter for mqiaLdapNestgrp attribute.
	 * @return mqiaLdapNestgrp attribute
	 */
	public int getMqiaLdapNestgrp() {
		return mqiaLdapNestgrp.getValue();
	}

	/**
	 * Setter for mqiaLdapNestgrp attribute.
	 * @param mqiaLdapNestgrp the new value of mqiaLdapNestgrp
	 */
	public void setMqiaLdapNestgrp(int mqiaLdapNestgrp) {
		this.mqiaLdapNestgrp.setValue(mqiaLdapNestgrp);
	}
	/**
	 * Gets the reference for attribute mqiaLdapSecureComm.
	 * @return the mqiaLdapSecureComm attribute reference
	 */
	public ElementaryRangeReference getMqiaLdapSecureCommReference() {
		return mqiaLdapSecureComm.getReference();
	}

	/**
	 * Getter for mqiaLdapSecureComm attribute.
	 * @return mqiaLdapSecureComm attribute
	 */
	public int getMqiaLdapSecureComm() {
		return mqiaLdapSecureComm.getValue();
	}

	/**
	 * Setter for mqiaLdapSecureComm attribute.
	 * @param mqiaLdapSecureComm the new value of mqiaLdapSecureComm
	 */
	public void setMqiaLdapSecureComm(int mqiaLdapSecureComm) {
		this.mqiaLdapSecureComm.setValue(mqiaLdapSecureComm);
	}
	/**
	 * Gets the reference for attribute mqiaListenerPortNumber.
	 * @return the mqiaListenerPortNumber attribute reference
	 */
	public ElementaryRangeReference getMqiaListenerPortNumberReference() {
		return mqiaListenerPortNumber.getReference();
	}

	/**
	 * Getter for mqiaListenerPortNumber attribute.
	 * @return mqiaListenerPortNumber attribute
	 */
	public int getMqiaListenerPortNumber() {
		return mqiaListenerPortNumber.getValue();
	}

	/**
	 * Setter for mqiaListenerPortNumber attribute.
	 * @param mqiaListenerPortNumber the new value of mqiaListenerPortNumber
	 */
	public void setMqiaListenerPortNumber(int mqiaListenerPortNumber) {
		this.mqiaListenerPortNumber.setValue(mqiaListenerPortNumber);
	}
	/**
	 * Gets the reference for attribute mqiaListenerTimer.
	 * @return the mqiaListenerTimer attribute reference
	 */
	public ElementaryRangeReference getMqiaListenerTimerReference() {
		return mqiaListenerTimer.getReference();
	}

	/**
	 * Getter for mqiaListenerTimer attribute.
	 * @return mqiaListenerTimer attribute
	 */
	public int getMqiaListenerTimer() {
		return mqiaListenerTimer.getValue();
	}

	/**
	 * Setter for mqiaListenerTimer attribute.
	 * @param mqiaListenerTimer the new value of mqiaListenerTimer
	 */
	public void setMqiaListenerTimer(int mqiaListenerTimer) {
		this.mqiaListenerTimer.setValue(mqiaListenerTimer);
	}
	/**
	 * Gets the reference for attribute mqiaLocalEvent.
	 * @return the mqiaLocalEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaLocalEventReference() {
		return mqiaLocalEvent.getReference();
	}

	/**
	 * Getter for mqiaLocalEvent attribute.
	 * @return mqiaLocalEvent attribute
	 */
	public int getMqiaLocalEvent() {
		return mqiaLocalEvent.getValue();
	}

	/**
	 * Setter for mqiaLocalEvent attribute.
	 * @param mqiaLocalEvent the new value of mqiaLocalEvent
	 */
	public void setMqiaLocalEvent(int mqiaLocalEvent) {
		this.mqiaLocalEvent.setValue(mqiaLocalEvent);
	}
	/**
	 * Gets the reference for attribute mqiaLoggerEvent.
	 * @return the mqiaLoggerEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaLoggerEventReference() {
		return mqiaLoggerEvent.getReference();
	}

	/**
	 * Getter for mqiaLoggerEvent attribute.
	 * @return mqiaLoggerEvent attribute
	 */
	public int getMqiaLoggerEvent() {
		return mqiaLoggerEvent.getValue();
	}

	/**
	 * Setter for mqiaLoggerEvent attribute.
	 * @param mqiaLoggerEvent the new value of mqiaLoggerEvent
	 */
	public void setMqiaLoggerEvent(int mqiaLoggerEvent) {
		this.mqiaLoggerEvent.setValue(mqiaLoggerEvent);
	}
	/**
	 * Gets the reference for attribute mqiaLu62Channels.
	 * @return the mqiaLu62Channels attribute reference
	 */
	public ElementaryRangeReference getMqiaLu62ChannelsReference() {
		return mqiaLu62Channels.getReference();
	}

	/**
	 * Getter for mqiaLu62Channels attribute.
	 * @return mqiaLu62Channels attribute
	 */
	public int getMqiaLu62Channels() {
		return mqiaLu62Channels.getValue();
	}

	/**
	 * Setter for mqiaLu62Channels attribute.
	 * @param mqiaLu62Channels the new value of mqiaLu62Channels
	 */
	public void setMqiaLu62Channels(int mqiaLu62Channels) {
		this.mqiaLu62Channels.setValue(mqiaLu62Channels);
	}
	/**
	 * Gets the reference for attribute mqiaMasterAdmin.
	 * @return the mqiaMasterAdmin attribute reference
	 */
	public ElementaryRangeReference getMqiaMasterAdminReference() {
		return mqiaMasterAdmin.getReference();
	}

	/**
	 * Getter for mqiaMasterAdmin attribute.
	 * @return mqiaMasterAdmin attribute
	 */
	public int getMqiaMasterAdmin() {
		return mqiaMasterAdmin.getValue();
	}

	/**
	 * Setter for mqiaMasterAdmin attribute.
	 * @param mqiaMasterAdmin the new value of mqiaMasterAdmin
	 */
	public void setMqiaMasterAdmin(int mqiaMasterAdmin) {
		this.mqiaMasterAdmin.setValue(mqiaMasterAdmin);
	}
	/**
	 * Gets the reference for attribute mqiaMaxChannels.
	 * @return the mqiaMaxChannels attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxChannelsReference() {
		return mqiaMaxChannels.getReference();
	}

	/**
	 * Getter for mqiaMaxChannels attribute.
	 * @return mqiaMaxChannels attribute
	 */
	public int getMqiaMaxChannels() {
		return mqiaMaxChannels.getValue();
	}

	/**
	 * Setter for mqiaMaxChannels attribute.
	 * @param mqiaMaxChannels the new value of mqiaMaxChannels
	 */
	public void setMqiaMaxChannels(int mqiaMaxChannels) {
		this.mqiaMaxChannels.setValue(mqiaMaxChannels);
	}
	/**
	 * Gets the reference for attribute mqiaMaxClients.
	 * @return the mqiaMaxClients attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxClientsReference() {
		return mqiaMaxClients.getReference();
	}

	/**
	 * Getter for mqiaMaxClients attribute.
	 * @return mqiaMaxClients attribute
	 */
	public int getMqiaMaxClients() {
		return mqiaMaxClients.getValue();
	}

	/**
	 * Setter for mqiaMaxClients attribute.
	 * @param mqiaMaxClients the new value of mqiaMaxClients
	 */
	public void setMqiaMaxClients(int mqiaMaxClients) {
		this.mqiaMaxClients.setValue(mqiaMaxClients);
	}
	/**
	 * Gets the reference for attribute mqiaMaxGlobalLocks.
	 * @return the mqiaMaxGlobalLocks attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxGlobalLocksReference() {
		return mqiaMaxGlobalLocks.getReference();
	}

	/**
	 * Getter for mqiaMaxGlobalLocks attribute.
	 * @return mqiaMaxGlobalLocks attribute
	 */
	public int getMqiaMaxGlobalLocks() {
		return mqiaMaxGlobalLocks.getValue();
	}

	/**
	 * Setter for mqiaMaxGlobalLocks attribute.
	 * @param mqiaMaxGlobalLocks the new value of mqiaMaxGlobalLocks
	 */
	public void setMqiaMaxGlobalLocks(int mqiaMaxGlobalLocks) {
		this.mqiaMaxGlobalLocks.setValue(mqiaMaxGlobalLocks);
	}
	/**
	 * Gets the reference for attribute mqiaMaxHandles.
	 * @return the mqiaMaxHandles attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxHandlesReference() {
		return mqiaMaxHandles.getReference();
	}

	/**
	 * Getter for mqiaMaxHandles attribute.
	 * @return mqiaMaxHandles attribute
	 */
	public int getMqiaMaxHandles() {
		return mqiaMaxHandles.getValue();
	}

	/**
	 * Setter for mqiaMaxHandles attribute.
	 * @param mqiaMaxHandles the new value of mqiaMaxHandles
	 */
	public void setMqiaMaxHandles(int mqiaMaxHandles) {
		this.mqiaMaxHandles.setValue(mqiaMaxHandles);
	}
	/**
	 * Gets the reference for attribute mqiaMaxLocalLocks.
	 * @return the mqiaMaxLocalLocks attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxLocalLocksReference() {
		return mqiaMaxLocalLocks.getReference();
	}

	/**
	 * Getter for mqiaMaxLocalLocks attribute.
	 * @return mqiaMaxLocalLocks attribute
	 */
	public int getMqiaMaxLocalLocks() {
		return mqiaMaxLocalLocks.getValue();
	}

	/**
	 * Setter for mqiaMaxLocalLocks attribute.
	 * @param mqiaMaxLocalLocks the new value of mqiaMaxLocalLocks
	 */
	public void setMqiaMaxLocalLocks(int mqiaMaxLocalLocks) {
		this.mqiaMaxLocalLocks.setValue(mqiaMaxLocalLocks);
	}
	/**
	 * Gets the reference for attribute mqiaMaxMsgLength.
	 * @return the mqiaMaxMsgLength attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxMsgLengthReference() {
		return mqiaMaxMsgLength.getReference();
	}

	/**
	 * Getter for mqiaMaxMsgLength attribute.
	 * @return mqiaMaxMsgLength attribute
	 */
	public int getMqiaMaxMsgLength() {
		return mqiaMaxMsgLength.getValue();
	}

	/**
	 * Setter for mqiaMaxMsgLength attribute.
	 * @param mqiaMaxMsgLength the new value of mqiaMaxMsgLength
	 */
	public void setMqiaMaxMsgLength(int mqiaMaxMsgLength) {
		this.mqiaMaxMsgLength.setValue(mqiaMaxMsgLength);
	}
	/**
	 * Gets the reference for attribute mqiaMaxOpenQ.
	 * @return the mqiaMaxOpenQ attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxOpenQReference() {
		return mqiaMaxOpenQ.getReference();
	}

	/**
	 * Getter for mqiaMaxOpenQ attribute.
	 * @return mqiaMaxOpenQ attribute
	 */
	public int getMqiaMaxOpenQ() {
		return mqiaMaxOpenQ.getValue();
	}

	/**
	 * Setter for mqiaMaxOpenQ attribute.
	 * @param mqiaMaxOpenQ the new value of mqiaMaxOpenQ
	 */
	public void setMqiaMaxOpenQ(int mqiaMaxOpenQ) {
		this.mqiaMaxOpenQ.setValue(mqiaMaxOpenQ);
	}
	/**
	 * Gets the reference for attribute mqiaMaxPriority.
	 * @return the mqiaMaxPriority attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxPriorityReference() {
		return mqiaMaxPriority.getReference();
	}

	/**
	 * Getter for mqiaMaxPriority attribute.
	 * @return mqiaMaxPriority attribute
	 */
	public int getMqiaMaxPriority() {
		return mqiaMaxPriority.getValue();
	}

	/**
	 * Setter for mqiaMaxPriority attribute.
	 * @param mqiaMaxPriority the new value of mqiaMaxPriority
	 */
	public void setMqiaMaxPriority(int mqiaMaxPriority) {
		this.mqiaMaxPriority.setValue(mqiaMaxPriority);
	}
	/**
	 * Gets the reference for attribute mqiaMaxPropertiesLength.
	 * @return the mqiaMaxPropertiesLength attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxPropertiesLengthReference() {
		return mqiaMaxPropertiesLength.getReference();
	}

	/**
	 * Getter for mqiaMaxPropertiesLength attribute.
	 * @return mqiaMaxPropertiesLength attribute
	 */
	public int getMqiaMaxPropertiesLength() {
		return mqiaMaxPropertiesLength.getValue();
	}

	/**
	 * Setter for mqiaMaxPropertiesLength attribute.
	 * @param mqiaMaxPropertiesLength the new value of mqiaMaxPropertiesLength
	 */
	public void setMqiaMaxPropertiesLength(int mqiaMaxPropertiesLength) {
		this.mqiaMaxPropertiesLength.setValue(mqiaMaxPropertiesLength);
	}
	/**
	 * Gets the reference for attribute mqiaMaxQDepth.
	 * @return the mqiaMaxQDepth attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxQDepthReference() {
		return mqiaMaxQDepth.getReference();
	}

	/**
	 * Getter for mqiaMaxQDepth attribute.
	 * @return mqiaMaxQDepth attribute
	 */
	public int getMqiaMaxQDepth() {
		return mqiaMaxQDepth.getValue();
	}

	/**
	 * Setter for mqiaMaxQDepth attribute.
	 * @param mqiaMaxQDepth the new value of mqiaMaxQDepth
	 */
	public void setMqiaMaxQDepth(int mqiaMaxQDepth) {
		this.mqiaMaxQDepth.setValue(mqiaMaxQDepth);
	}
	/**
	 * Gets the reference for attribute mqiaMaxQFileSize.
	 * @return the mqiaMaxQFileSize attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxQFileSizeReference() {
		return mqiaMaxQFileSize.getReference();
	}

	/**
	 * Getter for mqiaMaxQFileSize attribute.
	 * @return mqiaMaxQFileSize attribute
	 */
	public int getMqiaMaxQFileSize() {
		return mqiaMaxQFileSize.getValue();
	}

	/**
	 * Setter for mqiaMaxQFileSize attribute.
	 * @param mqiaMaxQFileSize the new value of mqiaMaxQFileSize
	 */
	public void setMqiaMaxQFileSize(int mqiaMaxQFileSize) {
		this.mqiaMaxQFileSize.setValue(mqiaMaxQFileSize);
	}
	/**
	 * Gets the reference for attribute mqiaMaxQTriggers.
	 * @return the mqiaMaxQTriggers attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxQTriggersReference() {
		return mqiaMaxQTriggers.getReference();
	}

	/**
	 * Getter for mqiaMaxQTriggers attribute.
	 * @return mqiaMaxQTriggers attribute
	 */
	public int getMqiaMaxQTriggers() {
		return mqiaMaxQTriggers.getValue();
	}

	/**
	 * Setter for mqiaMaxQTriggers attribute.
	 * @param mqiaMaxQTriggers the new value of mqiaMaxQTriggers
	 */
	public void setMqiaMaxQTriggers(int mqiaMaxQTriggers) {
		this.mqiaMaxQTriggers.setValue(mqiaMaxQTriggers);
	}
	/**
	 * Gets the reference for attribute mqiaMaxRecoveryTasks.
	 * @return the mqiaMaxRecoveryTasks attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxRecoveryTasksReference() {
		return mqiaMaxRecoveryTasks.getReference();
	}

	/**
	 * Getter for mqiaMaxRecoveryTasks attribute.
	 * @return mqiaMaxRecoveryTasks attribute
	 */
	public int getMqiaMaxRecoveryTasks() {
		return mqiaMaxRecoveryTasks.getValue();
	}

	/**
	 * Setter for mqiaMaxRecoveryTasks attribute.
	 * @param mqiaMaxRecoveryTasks the new value of mqiaMaxRecoveryTasks
	 */
	public void setMqiaMaxRecoveryTasks(int mqiaMaxRecoveryTasks) {
		this.mqiaMaxRecoveryTasks.setValue(mqiaMaxRecoveryTasks);
	}
	/**
	 * Gets the reference for attribute mqiaMaxResponses.
	 * @return the mqiaMaxResponses attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxResponsesReference() {
		return mqiaMaxResponses.getReference();
	}

	/**
	 * Getter for mqiaMaxResponses attribute.
	 * @return mqiaMaxResponses attribute
	 */
	public int getMqiaMaxResponses() {
		return mqiaMaxResponses.getValue();
	}

	/**
	 * Setter for mqiaMaxResponses attribute.
	 * @param mqiaMaxResponses the new value of mqiaMaxResponses
	 */
	public void setMqiaMaxResponses(int mqiaMaxResponses) {
		this.mqiaMaxResponses.setValue(mqiaMaxResponses);
	}
	/**
	 * Gets the reference for attribute mqiaMaxUncommittedMsgs.
	 * @return the mqiaMaxUncommittedMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaMaxUncommittedMsgsReference() {
		return mqiaMaxUncommittedMsgs.getReference();
	}

	/**
	 * Getter for mqiaMaxUncommittedMsgs attribute.
	 * @return mqiaMaxUncommittedMsgs attribute
	 */
	public int getMqiaMaxUncommittedMsgs() {
		return mqiaMaxUncommittedMsgs.getValue();
	}

	/**
	 * Setter for mqiaMaxUncommittedMsgs attribute.
	 * @param mqiaMaxUncommittedMsgs the new value of mqiaMaxUncommittedMsgs
	 */
	public void setMqiaMaxUncommittedMsgs(int mqiaMaxUncommittedMsgs) {
		this.mqiaMaxUncommittedMsgs.setValue(mqiaMaxUncommittedMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaMcastBridge.
	 * @return the mqiaMcastBridge attribute reference
	 */
	public ElementaryRangeReference getMqiaMcastBridgeReference() {
		return mqiaMcastBridge.getReference();
	}

	/**
	 * Getter for mqiaMcastBridge attribute.
	 * @return mqiaMcastBridge attribute
	 */
	public int getMqiaMcastBridge() {
		return mqiaMcastBridge.getValue();
	}

	/**
	 * Setter for mqiaMcastBridge attribute.
	 * @param mqiaMcastBridge the new value of mqiaMcastBridge
	 */
	public void setMqiaMcastBridge(int mqiaMcastBridge) {
		this.mqiaMcastBridge.setValue(mqiaMcastBridge);
	}
	/**
	 * Gets the reference for attribute mqiaMediaImageInterval.
	 * @return the mqiaMediaImageInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaMediaImageIntervalReference() {
		return mqiaMediaImageInterval.getReference();
	}

	/**
	 * Getter for mqiaMediaImageInterval attribute.
	 * @return mqiaMediaImageInterval attribute
	 */
	public int getMqiaMediaImageInterval() {
		return mqiaMediaImageInterval.getValue();
	}

	/**
	 * Setter for mqiaMediaImageInterval attribute.
	 * @param mqiaMediaImageInterval the new value of mqiaMediaImageInterval
	 */
	public void setMqiaMediaImageInterval(int mqiaMediaImageInterval) {
		this.mqiaMediaImageInterval.setValue(mqiaMediaImageInterval);
	}
	/**
	 * Gets the reference for attribute mqiaMediaImageLogLength.
	 * @return the mqiaMediaImageLogLength attribute reference
	 */
	public ElementaryRangeReference getMqiaMediaImageLogLengthReference() {
		return mqiaMediaImageLogLength.getReference();
	}

	/**
	 * Getter for mqiaMediaImageLogLength attribute.
	 * @return mqiaMediaImageLogLength attribute
	 */
	public int getMqiaMediaImageLogLength() {
		return mqiaMediaImageLogLength.getValue();
	}

	/**
	 * Setter for mqiaMediaImageLogLength attribute.
	 * @param mqiaMediaImageLogLength the new value of mqiaMediaImageLogLength
	 */
	public void setMqiaMediaImageLogLength(int mqiaMediaImageLogLength) {
		this.mqiaMediaImageLogLength.setValue(mqiaMediaImageLogLength);
	}
	/**
	 * Gets the reference for attribute mqiaMediaImageRecoverObj.
	 * @return the mqiaMediaImageRecoverObj attribute reference
	 */
	public ElementaryRangeReference getMqiaMediaImageRecoverObjReference() {
		return mqiaMediaImageRecoverObj.getReference();
	}

	/**
	 * Getter for mqiaMediaImageRecoverObj attribute.
	 * @return mqiaMediaImageRecoverObj attribute
	 */
	public int getMqiaMediaImageRecoverObj() {
		return mqiaMediaImageRecoverObj.getValue();
	}

	/**
	 * Setter for mqiaMediaImageRecoverObj attribute.
	 * @param mqiaMediaImageRecoverObj the new value of mqiaMediaImageRecoverObj
	 */
	public void setMqiaMediaImageRecoverObj(int mqiaMediaImageRecoverObj) {
		this.mqiaMediaImageRecoverObj.setValue(mqiaMediaImageRecoverObj);
	}
	/**
	 * Gets the reference for attribute mqiaMediaImageRecoverQ.
	 * @return the mqiaMediaImageRecoverQ attribute reference
	 */
	public ElementaryRangeReference getMqiaMediaImageRecoverQReference() {
		return mqiaMediaImageRecoverQ.getReference();
	}

	/**
	 * Getter for mqiaMediaImageRecoverQ attribute.
	 * @return mqiaMediaImageRecoverQ attribute
	 */
	public int getMqiaMediaImageRecoverQ() {
		return mqiaMediaImageRecoverQ.getValue();
	}

	/**
	 * Setter for mqiaMediaImageRecoverQ attribute.
	 * @param mqiaMediaImageRecoverQ the new value of mqiaMediaImageRecoverQ
	 */
	public void setMqiaMediaImageRecoverQ(int mqiaMediaImageRecoverQ) {
		this.mqiaMediaImageRecoverQ.setValue(mqiaMediaImageRecoverQ);
	}
	/**
	 * Gets the reference for attribute mqiaMediaImageScheduling.
	 * @return the mqiaMediaImageScheduling attribute reference
	 */
	public ElementaryRangeReference getMqiaMediaImageSchedulingReference() {
		return mqiaMediaImageScheduling.getReference();
	}

	/**
	 * Getter for mqiaMediaImageScheduling attribute.
	 * @return mqiaMediaImageScheduling attribute
	 */
	public int getMqiaMediaImageScheduling() {
		return mqiaMediaImageScheduling.getValue();
	}

	/**
	 * Setter for mqiaMediaImageScheduling attribute.
	 * @param mqiaMediaImageScheduling the new value of mqiaMediaImageScheduling
	 */
	public void setMqiaMediaImageScheduling(int mqiaMediaImageScheduling) {
		this.mqiaMediaImageScheduling.setValue(mqiaMediaImageScheduling);
	}
	/**
	 * Gets the reference for attribute mqiaMonitoringAutoClussdr.
	 * @return the mqiaMonitoringAutoClussdr attribute reference
	 */
	public ElementaryRangeReference getMqiaMonitoringAutoClussdrReference() {
		return mqiaMonitoringAutoClussdr.getReference();
	}

	/**
	 * Getter for mqiaMonitoringAutoClussdr attribute.
	 * @return mqiaMonitoringAutoClussdr attribute
	 */
	public int getMqiaMonitoringAutoClussdr() {
		return mqiaMonitoringAutoClussdr.getValue();
	}

	/**
	 * Setter for mqiaMonitoringAutoClussdr attribute.
	 * @param mqiaMonitoringAutoClussdr the new value of mqiaMonitoringAutoClussdr
	 */
	public void setMqiaMonitoringAutoClussdr(int mqiaMonitoringAutoClussdr) {
		this.mqiaMonitoringAutoClussdr.setValue(mqiaMonitoringAutoClussdr);
	}
	/**
	 * Gets the reference for attribute mqiaMonitoringChannel.
	 * @return the mqiaMonitoringChannel attribute reference
	 */
	public ElementaryRangeReference getMqiaMonitoringChannelReference() {
		return mqiaMonitoringChannel.getReference();
	}

	/**
	 * Getter for mqiaMonitoringChannel attribute.
	 * @return mqiaMonitoringChannel attribute
	 */
	public int getMqiaMonitoringChannel() {
		return mqiaMonitoringChannel.getValue();
	}

	/**
	 * Setter for mqiaMonitoringChannel attribute.
	 * @param mqiaMonitoringChannel the new value of mqiaMonitoringChannel
	 */
	public void setMqiaMonitoringChannel(int mqiaMonitoringChannel) {
		this.mqiaMonitoringChannel.setValue(mqiaMonitoringChannel);
	}
	/**
	 * Gets the reference for attribute mqiaMonitoringQ.
	 * @return the mqiaMonitoringQ attribute reference
	 */
	public ElementaryRangeReference getMqiaMonitoringQReference() {
		return mqiaMonitoringQ.getReference();
	}

	/**
	 * Getter for mqiaMonitoringQ attribute.
	 * @return mqiaMonitoringQ attribute
	 */
	public int getMqiaMonitoringQ() {
		return mqiaMonitoringQ.getValue();
	}

	/**
	 * Setter for mqiaMonitoringQ attribute.
	 * @param mqiaMonitoringQ the new value of mqiaMonitoringQ
	 */
	public void setMqiaMonitoringQ(int mqiaMonitoringQ) {
		this.mqiaMonitoringQ.setValue(mqiaMonitoringQ);
	}
	/**
	 * Gets the reference for attribute mqiaMonitorInterval.
	 * @return the mqiaMonitorInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaMonitorIntervalReference() {
		return mqiaMonitorInterval.getReference();
	}

	/**
	 * Getter for mqiaMonitorInterval attribute.
	 * @return mqiaMonitorInterval attribute
	 */
	public int getMqiaMonitorInterval() {
		return mqiaMonitorInterval.getValue();
	}

	/**
	 * Setter for mqiaMonitorInterval attribute.
	 * @param mqiaMonitorInterval the new value of mqiaMonitorInterval
	 */
	public void setMqiaMonitorInterval(int mqiaMonitorInterval) {
		this.mqiaMonitorInterval.setValue(mqiaMonitorInterval);
	}
	/**
	 * Gets the reference for attribute mqiaMsgDeliverySequence.
	 * @return the mqiaMsgDeliverySequence attribute reference
	 */
	public ElementaryRangeReference getMqiaMsgDeliverySequenceReference() {
		return mqiaMsgDeliverySequence.getReference();
	}

	/**
	 * Getter for mqiaMsgDeliverySequence attribute.
	 * @return mqiaMsgDeliverySequence attribute
	 */
	public int getMqiaMsgDeliverySequence() {
		return mqiaMsgDeliverySequence.getValue();
	}

	/**
	 * Setter for mqiaMsgDeliverySequence attribute.
	 * @param mqiaMsgDeliverySequence the new value of mqiaMsgDeliverySequence
	 */
	public void setMqiaMsgDeliverySequence(int mqiaMsgDeliverySequence) {
		this.mqiaMsgDeliverySequence.setValue(mqiaMsgDeliverySequence);
	}
	/**
	 * Gets the reference for attribute mqiaMsgDeqCount.
	 * @return the mqiaMsgDeqCount attribute reference
	 */
	public ElementaryRangeReference getMqiaMsgDeqCountReference() {
		return mqiaMsgDeqCount.getReference();
	}

	/**
	 * Getter for mqiaMsgDeqCount attribute.
	 * @return mqiaMsgDeqCount attribute
	 */
	public int getMqiaMsgDeqCount() {
		return mqiaMsgDeqCount.getValue();
	}

	/**
	 * Setter for mqiaMsgDeqCount attribute.
	 * @param mqiaMsgDeqCount the new value of mqiaMsgDeqCount
	 */
	public void setMqiaMsgDeqCount(int mqiaMsgDeqCount) {
		this.mqiaMsgDeqCount.setValue(mqiaMsgDeqCount);
	}
	/**
	 * Gets the reference for attribute mqiaMsgEnqCount.
	 * @return the mqiaMsgEnqCount attribute reference
	 */
	public ElementaryRangeReference getMqiaMsgEnqCountReference() {
		return mqiaMsgEnqCount.getReference();
	}

	/**
	 * Getter for mqiaMsgEnqCount attribute.
	 * @return mqiaMsgEnqCount attribute
	 */
	public int getMqiaMsgEnqCount() {
		return mqiaMsgEnqCount.getValue();
	}

	/**
	 * Setter for mqiaMsgEnqCount attribute.
	 * @param mqiaMsgEnqCount the new value of mqiaMsgEnqCount
	 */
	public void setMqiaMsgEnqCount(int mqiaMsgEnqCount) {
		this.mqiaMsgEnqCount.setValue(mqiaMsgEnqCount);
	}
	/**
	 * Gets the reference for attribute mqiaMsgMarkBrowseInterval.
	 * @return the mqiaMsgMarkBrowseInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaMsgMarkBrowseIntervalReference() {
		return mqiaMsgMarkBrowseInterval.getReference();
	}

	/**
	 * Getter for mqiaMsgMarkBrowseInterval attribute.
	 * @return mqiaMsgMarkBrowseInterval attribute
	 */
	public int getMqiaMsgMarkBrowseInterval() {
		return mqiaMsgMarkBrowseInterval.getValue();
	}

	/**
	 * Setter for mqiaMsgMarkBrowseInterval attribute.
	 * @param mqiaMsgMarkBrowseInterval the new value of mqiaMsgMarkBrowseInterval
	 */
	public void setMqiaMsgMarkBrowseInterval(int mqiaMsgMarkBrowseInterval) {
		this.mqiaMsgMarkBrowseInterval.setValue(mqiaMsgMarkBrowseInterval);
	}
	/**
	 * Gets the reference for attribute mqiaMulticast.
	 * @return the mqiaMulticast attribute reference
	 */
	public ElementaryRangeReference getMqiaMulticastReference() {
		return mqiaMulticast.getReference();
	}

	/**
	 * Getter for mqiaMulticast attribute.
	 * @return mqiaMulticast attribute
	 */
	public int getMqiaMulticast() {
		return mqiaMulticast.getValue();
	}

	/**
	 * Setter for mqiaMulticast attribute.
	 * @param mqiaMulticast the new value of mqiaMulticast
	 */
	public void setMqiaMulticast(int mqiaMulticast) {
		this.mqiaMulticast.setValue(mqiaMulticast);
	}
	/**
	 * Gets the reference for attribute mqiaNamelistType.
	 * @return the mqiaNamelistType attribute reference
	 */
	public ElementaryRangeReference getMqiaNamelistTypeReference() {
		return mqiaNamelistType.getReference();
	}

	/**
	 * Getter for mqiaNamelistType attribute.
	 * @return mqiaNamelistType attribute
	 */
	public int getMqiaNamelistType() {
		return mqiaNamelistType.getValue();
	}

	/**
	 * Setter for mqiaNamelistType attribute.
	 * @param mqiaNamelistType the new value of mqiaNamelistType
	 */
	public void setMqiaNamelistType(int mqiaNamelistType) {
		this.mqiaNamelistType.setValue(mqiaNamelistType);
	}
	/**
	 * Gets the reference for attribute mqiaNameCount.
	 * @return the mqiaNameCount attribute reference
	 */
	public ElementaryRangeReference getMqiaNameCountReference() {
		return mqiaNameCount.getReference();
	}

	/**
	 * Getter for mqiaNameCount attribute.
	 * @return mqiaNameCount attribute
	 */
	public int getMqiaNameCount() {
		return mqiaNameCount.getValue();
	}

	/**
	 * Setter for mqiaNameCount attribute.
	 * @param mqiaNameCount the new value of mqiaNameCount
	 */
	public void setMqiaNameCount(int mqiaNameCount) {
		this.mqiaNameCount.setValue(mqiaNameCount);
	}
	/**
	 * Gets the reference for attribute mqiaNpmClass.
	 * @return the mqiaNpmClass attribute reference
	 */
	public ElementaryRangeReference getMqiaNpmClassReference() {
		return mqiaNpmClass.getReference();
	}

	/**
	 * Getter for mqiaNpmClass attribute.
	 * @return mqiaNpmClass attribute
	 */
	public int getMqiaNpmClass() {
		return mqiaNpmClass.getValue();
	}

	/**
	 * Setter for mqiaNpmClass attribute.
	 * @param mqiaNpmClass the new value of mqiaNpmClass
	 */
	public void setMqiaNpmClass(int mqiaNpmClass) {
		this.mqiaNpmClass.setValue(mqiaNpmClass);
	}
	/**
	 * Gets the reference for attribute mqiaNpmDelivery.
	 * @return the mqiaNpmDelivery attribute reference
	 */
	public ElementaryRangeReference getMqiaNpmDeliveryReference() {
		return mqiaNpmDelivery.getReference();
	}

	/**
	 * Getter for mqiaNpmDelivery attribute.
	 * @return mqiaNpmDelivery attribute
	 */
	public int getMqiaNpmDelivery() {
		return mqiaNpmDelivery.getValue();
	}

	/**
	 * Setter for mqiaNpmDelivery attribute.
	 * @param mqiaNpmDelivery the new value of mqiaNpmDelivery
	 */
	public void setMqiaNpmDelivery(int mqiaNpmDelivery) {
		this.mqiaNpmDelivery.setValue(mqiaNpmDelivery);
	}
	/**
	 * Gets the reference for attribute mqiaOpenInputCount.
	 * @return the mqiaOpenInputCount attribute reference
	 */
	public ElementaryRangeReference getMqiaOpenInputCountReference() {
		return mqiaOpenInputCount.getReference();
	}

	/**
	 * Getter for mqiaOpenInputCount attribute.
	 * @return mqiaOpenInputCount attribute
	 */
	public int getMqiaOpenInputCount() {
		return mqiaOpenInputCount.getValue();
	}

	/**
	 * Setter for mqiaOpenInputCount attribute.
	 * @param mqiaOpenInputCount the new value of mqiaOpenInputCount
	 */
	public void setMqiaOpenInputCount(int mqiaOpenInputCount) {
		this.mqiaOpenInputCount.setValue(mqiaOpenInputCount);
	}
	/**
	 * Gets the reference for attribute mqiaOpenOutputCount.
	 * @return the mqiaOpenOutputCount attribute reference
	 */
	public ElementaryRangeReference getMqiaOpenOutputCountReference() {
		return mqiaOpenOutputCount.getReference();
	}

	/**
	 * Getter for mqiaOpenOutputCount attribute.
	 * @return mqiaOpenOutputCount attribute
	 */
	public int getMqiaOpenOutputCount() {
		return mqiaOpenOutputCount.getValue();
	}

	/**
	 * Setter for mqiaOpenOutputCount attribute.
	 * @param mqiaOpenOutputCount the new value of mqiaOpenOutputCount
	 */
	public void setMqiaOpenOutputCount(int mqiaOpenOutputCount) {
		this.mqiaOpenOutputCount.setValue(mqiaOpenOutputCount);
	}
	/**
	 * Gets the reference for attribute mqiaOutboundPortMax.
	 * @return the mqiaOutboundPortMax attribute reference
	 */
	public ElementaryRangeReference getMqiaOutboundPortMaxReference() {
		return mqiaOutboundPortMax.getReference();
	}

	/**
	 * Getter for mqiaOutboundPortMax attribute.
	 * @return mqiaOutboundPortMax attribute
	 */
	public int getMqiaOutboundPortMax() {
		return mqiaOutboundPortMax.getValue();
	}

	/**
	 * Setter for mqiaOutboundPortMax attribute.
	 * @param mqiaOutboundPortMax the new value of mqiaOutboundPortMax
	 */
	public void setMqiaOutboundPortMax(int mqiaOutboundPortMax) {
		this.mqiaOutboundPortMax.setValue(mqiaOutboundPortMax);
	}
	/**
	 * Gets the reference for attribute mqiaOutboundPortMin.
	 * @return the mqiaOutboundPortMin attribute reference
	 */
	public ElementaryRangeReference getMqiaOutboundPortMinReference() {
		return mqiaOutboundPortMin.getReference();
	}

	/**
	 * Getter for mqiaOutboundPortMin attribute.
	 * @return mqiaOutboundPortMin attribute
	 */
	public int getMqiaOutboundPortMin() {
		return mqiaOutboundPortMin.getValue();
	}

	/**
	 * Setter for mqiaOutboundPortMin attribute.
	 * @param mqiaOutboundPortMin the new value of mqiaOutboundPortMin
	 */
	public void setMqiaOutboundPortMin(int mqiaOutboundPortMin) {
		this.mqiaOutboundPortMin.setValue(mqiaOutboundPortMin);
	}
	/**
	 * Gets the reference for attribute mqiaPagesetId.
	 * @return the mqiaPagesetId attribute reference
	 */
	public ElementaryRangeReference getMqiaPagesetIdReference() {
		return mqiaPagesetId.getReference();
	}

	/**
	 * Getter for mqiaPagesetId attribute.
	 * @return mqiaPagesetId attribute
	 */
	public int getMqiaPagesetId() {
		return mqiaPagesetId.getValue();
	}

	/**
	 * Setter for mqiaPagesetId attribute.
	 * @param mqiaPagesetId the new value of mqiaPagesetId
	 */
	public void setMqiaPagesetId(int mqiaPagesetId) {
		this.mqiaPagesetId.setValue(mqiaPagesetId);
	}
	/**
	 * Gets the reference for attribute mqiaPerformanceEvent.
	 * @return the mqiaPerformanceEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaPerformanceEventReference() {
		return mqiaPerformanceEvent.getReference();
	}

	/**
	 * Getter for mqiaPerformanceEvent attribute.
	 * @return mqiaPerformanceEvent attribute
	 */
	public int getMqiaPerformanceEvent() {
		return mqiaPerformanceEvent.getValue();
	}

	/**
	 * Setter for mqiaPerformanceEvent attribute.
	 * @param mqiaPerformanceEvent the new value of mqiaPerformanceEvent
	 */
	public void setMqiaPerformanceEvent(int mqiaPerformanceEvent) {
		this.mqiaPerformanceEvent.setValue(mqiaPerformanceEvent);
	}
	/**
	 * Gets the reference for attribute mqiaPlatform.
	 * @return the mqiaPlatform attribute reference
	 */
	public ElementaryRangeReference getMqiaPlatformReference() {
		return mqiaPlatform.getReference();
	}

	/**
	 * Getter for mqiaPlatform attribute.
	 * @return mqiaPlatform attribute
	 */
	public int getMqiaPlatform() {
		return mqiaPlatform.getValue();
	}

	/**
	 * Setter for mqiaPlatform attribute.
	 * @param mqiaPlatform the new value of mqiaPlatform
	 */
	public void setMqiaPlatform(int mqiaPlatform) {
		this.mqiaPlatform.setValue(mqiaPlatform);
	}
	/**
	 * Gets the reference for attribute mqiaPmDelivery.
	 * @return the mqiaPmDelivery attribute reference
	 */
	public ElementaryRangeReference getMqiaPmDeliveryReference() {
		return mqiaPmDelivery.getReference();
	}

	/**
	 * Getter for mqiaPmDelivery attribute.
	 * @return mqiaPmDelivery attribute
	 */
	public int getMqiaPmDelivery() {
		return mqiaPmDelivery.getValue();
	}

	/**
	 * Setter for mqiaPmDelivery attribute.
	 * @param mqiaPmDelivery the new value of mqiaPmDelivery
	 */
	public void setMqiaPmDelivery(int mqiaPmDelivery) {
		this.mqiaPmDelivery.setValue(mqiaPmDelivery);
	}
	/**
	 * Gets the reference for attribute mqiaPolicyVersion.
	 * @return the mqiaPolicyVersion attribute reference
	 */
	public ElementaryRangeReference getMqiaPolicyVersionReference() {
		return mqiaPolicyVersion.getReference();
	}

	/**
	 * Getter for mqiaPolicyVersion attribute.
	 * @return mqiaPolicyVersion attribute
	 */
	public int getMqiaPolicyVersion() {
		return mqiaPolicyVersion.getValue();
	}

	/**
	 * Setter for mqiaPolicyVersion attribute.
	 * @param mqiaPolicyVersion the new value of mqiaPolicyVersion
	 */
	public void setMqiaPolicyVersion(int mqiaPolicyVersion) {
		this.mqiaPolicyVersion.setValue(mqiaPolicyVersion);
	}
	/**
	 * Gets the reference for attribute mqiaPropertyControl.
	 * @return the mqiaPropertyControl attribute reference
	 */
	public ElementaryRangeReference getMqiaPropertyControlReference() {
		return mqiaPropertyControl.getReference();
	}

	/**
	 * Getter for mqiaPropertyControl attribute.
	 * @return mqiaPropertyControl attribute
	 */
	public int getMqiaPropertyControl() {
		return mqiaPropertyControl.getValue();
	}

	/**
	 * Setter for mqiaPropertyControl attribute.
	 * @param mqiaPropertyControl the new value of mqiaPropertyControl
	 */
	public void setMqiaPropertyControl(int mqiaPropertyControl) {
		this.mqiaPropertyControl.setValue(mqiaPropertyControl);
	}
	/**
	 * Gets the reference for attribute mqiaProtPolicyCapability.
	 * @return the mqiaProtPolicyCapability attribute reference
	 */
	public ElementaryRangeReference getMqiaProtPolicyCapabilityReference() {
		return mqiaProtPolicyCapability.getReference();
	}

	/**
	 * Getter for mqiaProtPolicyCapability attribute.
	 * @return mqiaProtPolicyCapability attribute
	 */
	public int getMqiaProtPolicyCapability() {
		return mqiaProtPolicyCapability.getValue();
	}

	/**
	 * Setter for mqiaProtPolicyCapability attribute.
	 * @param mqiaProtPolicyCapability the new value of mqiaProtPolicyCapability
	 */
	public void setMqiaProtPolicyCapability(int mqiaProtPolicyCapability) {
		this.mqiaProtPolicyCapability.setValue(mqiaProtPolicyCapability);
	}
	/**
	 * Gets the reference for attribute mqiaProxySub.
	 * @return the mqiaProxySub attribute reference
	 */
	public ElementaryRangeReference getMqiaProxySubReference() {
		return mqiaProxySub.getReference();
	}

	/**
	 * Getter for mqiaProxySub attribute.
	 * @return mqiaProxySub attribute
	 */
	public int getMqiaProxySub() {
		return mqiaProxySub.getValue();
	}

	/**
	 * Setter for mqiaProxySub attribute.
	 * @param mqiaProxySub the new value of mqiaProxySub
	 */
	public void setMqiaProxySub(int mqiaProxySub) {
		this.mqiaProxySub.setValue(mqiaProxySub);
	}
	/**
	 * Gets the reference for attribute mqiaPubsubCluster.
	 * @return the mqiaPubsubCluster attribute reference
	 */
	public ElementaryRangeReference getMqiaPubsubClusterReference() {
		return mqiaPubsubCluster.getReference();
	}

	/**
	 * Getter for mqiaPubsubCluster attribute.
	 * @return mqiaPubsubCluster attribute
	 */
	public int getMqiaPubsubCluster() {
		return mqiaPubsubCluster.getValue();
	}

	/**
	 * Setter for mqiaPubsubCluster attribute.
	 * @param mqiaPubsubCluster the new value of mqiaPubsubCluster
	 */
	public void setMqiaPubsubCluster(int mqiaPubsubCluster) {
		this.mqiaPubsubCluster.setValue(mqiaPubsubCluster);
	}
	/**
	 * Gets the reference for attribute mqiaPubsubMaxmsgRetryCount.
	 * @return the mqiaPubsubMaxmsgRetryCount attribute reference
	 */
	public ElementaryRangeReference getMqiaPubsubMaxmsgRetryCountReference() {
		return mqiaPubsubMaxmsgRetryCount.getReference();
	}

	/**
	 * Getter for mqiaPubsubMaxmsgRetryCount attribute.
	 * @return mqiaPubsubMaxmsgRetryCount attribute
	 */
	public int getMqiaPubsubMaxmsgRetryCount() {
		return mqiaPubsubMaxmsgRetryCount.getValue();
	}

	/**
	 * Setter for mqiaPubsubMaxmsgRetryCount attribute.
	 * @param mqiaPubsubMaxmsgRetryCount the new value of mqiaPubsubMaxmsgRetryCount
	 */
	public void setMqiaPubsubMaxmsgRetryCount(int mqiaPubsubMaxmsgRetryCount) {
		this.mqiaPubsubMaxmsgRetryCount.setValue(mqiaPubsubMaxmsgRetryCount);
	}
	/**
	 * Gets the reference for attribute mqiaPubsubMode.
	 * @return the mqiaPubsubMode attribute reference
	 */
	public ElementaryRangeReference getMqiaPubsubModeReference() {
		return mqiaPubsubMode.getReference();
	}

	/**
	 * Getter for mqiaPubsubMode attribute.
	 * @return mqiaPubsubMode attribute
	 */
	public int getMqiaPubsubMode() {
		return mqiaPubsubMode.getValue();
	}

	/**
	 * Setter for mqiaPubsubMode attribute.
	 * @param mqiaPubsubMode the new value of mqiaPubsubMode
	 */
	public void setMqiaPubsubMode(int mqiaPubsubMode) {
		this.mqiaPubsubMode.setValue(mqiaPubsubMode);
	}
	/**
	 * Gets the reference for attribute mqiaPubsubNpMsg.
	 * @return the mqiaPubsubNpMsg attribute reference
	 */
	public ElementaryRangeReference getMqiaPubsubNpMsgReference() {
		return mqiaPubsubNpMsg.getReference();
	}

	/**
	 * Getter for mqiaPubsubNpMsg attribute.
	 * @return mqiaPubsubNpMsg attribute
	 */
	public int getMqiaPubsubNpMsg() {
		return mqiaPubsubNpMsg.getValue();
	}

	/**
	 * Setter for mqiaPubsubNpMsg attribute.
	 * @param mqiaPubsubNpMsg the new value of mqiaPubsubNpMsg
	 */
	public void setMqiaPubsubNpMsg(int mqiaPubsubNpMsg) {
		this.mqiaPubsubNpMsg.setValue(mqiaPubsubNpMsg);
	}
	/**
	 * Gets the reference for attribute mqiaPubsubNpResp.
	 * @return the mqiaPubsubNpResp attribute reference
	 */
	public ElementaryRangeReference getMqiaPubsubNpRespReference() {
		return mqiaPubsubNpResp.getReference();
	}

	/**
	 * Getter for mqiaPubsubNpResp attribute.
	 * @return mqiaPubsubNpResp attribute
	 */
	public int getMqiaPubsubNpResp() {
		return mqiaPubsubNpResp.getValue();
	}

	/**
	 * Setter for mqiaPubsubNpResp attribute.
	 * @param mqiaPubsubNpResp the new value of mqiaPubsubNpResp
	 */
	public void setMqiaPubsubNpResp(int mqiaPubsubNpResp) {
		this.mqiaPubsubNpResp.setValue(mqiaPubsubNpResp);
	}
	/**
	 * Gets the reference for attribute mqiaPubsubSyncPt.
	 * @return the mqiaPubsubSyncPt attribute reference
	 */
	public ElementaryRangeReference getMqiaPubsubSyncPtReference() {
		return mqiaPubsubSyncPt.getReference();
	}

	/**
	 * Getter for mqiaPubsubSyncPt attribute.
	 * @return mqiaPubsubSyncPt attribute
	 */
	public int getMqiaPubsubSyncPt() {
		return mqiaPubsubSyncPt.getValue();
	}

	/**
	 * Setter for mqiaPubsubSyncPt attribute.
	 * @param mqiaPubsubSyncPt the new value of mqiaPubsubSyncPt
	 */
	public void setMqiaPubsubSyncPt(int mqiaPubsubSyncPt) {
		this.mqiaPubsubSyncPt.setValue(mqiaPubsubSyncPt);
	}
	/**
	 * Gets the reference for attribute mqiaPubCount.
	 * @return the mqiaPubCount attribute reference
	 */
	public ElementaryRangeReference getMqiaPubCountReference() {
		return mqiaPubCount.getReference();
	}

	/**
	 * Getter for mqiaPubCount attribute.
	 * @return mqiaPubCount attribute
	 */
	public int getMqiaPubCount() {
		return mqiaPubCount.getValue();
	}

	/**
	 * Setter for mqiaPubCount attribute.
	 * @param mqiaPubCount the new value of mqiaPubCount
	 */
	public void setMqiaPubCount(int mqiaPubCount) {
		this.mqiaPubCount.setValue(mqiaPubCount);
	}
	/**
	 * Gets the reference for attribute mqiaPubScope.
	 * @return the mqiaPubScope attribute reference
	 */
	public ElementaryRangeReference getMqiaPubScopeReference() {
		return mqiaPubScope.getReference();
	}

	/**
	 * Getter for mqiaPubScope attribute.
	 * @return mqiaPubScope attribute
	 */
	public int getMqiaPubScope() {
		return mqiaPubScope.getValue();
	}

	/**
	 * Setter for mqiaPubScope attribute.
	 * @param mqiaPubScope the new value of mqiaPubScope
	 */
	public void setMqiaPubScope(int mqiaPubScope) {
		this.mqiaPubScope.setValue(mqiaPubScope);
	}
	/**
	 * Gets the reference for attribute mqiaQmgrCfconlos.
	 * @return the mqiaQmgrCfconlos attribute reference
	 */
	public ElementaryRangeReference getMqiaQmgrCfconlosReference() {
		return mqiaQmgrCfconlos.getReference();
	}

	/**
	 * Getter for mqiaQmgrCfconlos attribute.
	 * @return mqiaQmgrCfconlos attribute
	 */
	public int getMqiaQmgrCfconlos() {
		return mqiaQmgrCfconlos.getValue();
	}

	/**
	 * Setter for mqiaQmgrCfconlos attribute.
	 * @param mqiaQmgrCfconlos the new value of mqiaQmgrCfconlos
	 */
	public void setMqiaQmgrCfconlos(int mqiaQmgrCfconlos) {
		this.mqiaQmgrCfconlos.setValue(mqiaQmgrCfconlos);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptConsCommsMsgs.
	 * @return the mqiaQmoptConsCommsMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptConsCommsMsgsReference() {
		return mqiaQmoptConsCommsMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptConsCommsMsgs attribute.
	 * @return mqiaQmoptConsCommsMsgs attribute
	 */
	public int getMqiaQmoptConsCommsMsgs() {
		return mqiaQmoptConsCommsMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptConsCommsMsgs attribute.
	 * @param mqiaQmoptConsCommsMsgs the new value of mqiaQmoptConsCommsMsgs
	 */
	public void setMqiaQmoptConsCommsMsgs(int mqiaQmoptConsCommsMsgs) {
		this.mqiaQmoptConsCommsMsgs.setValue(mqiaQmoptConsCommsMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptConsCriticalMsgs.
	 * @return the mqiaQmoptConsCriticalMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptConsCriticalMsgsReference() {
		return mqiaQmoptConsCriticalMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptConsCriticalMsgs attribute.
	 * @return mqiaQmoptConsCriticalMsgs attribute
	 */
	public int getMqiaQmoptConsCriticalMsgs() {
		return mqiaQmoptConsCriticalMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptConsCriticalMsgs attribute.
	 * @param mqiaQmoptConsCriticalMsgs the new value of mqiaQmoptConsCriticalMsgs
	 */
	public void setMqiaQmoptConsCriticalMsgs(int mqiaQmoptConsCriticalMsgs) {
		this.mqiaQmoptConsCriticalMsgs.setValue(mqiaQmoptConsCriticalMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptConsErrorMsgs.
	 * @return the mqiaQmoptConsErrorMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptConsErrorMsgsReference() {
		return mqiaQmoptConsErrorMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptConsErrorMsgs attribute.
	 * @return mqiaQmoptConsErrorMsgs attribute
	 */
	public int getMqiaQmoptConsErrorMsgs() {
		return mqiaQmoptConsErrorMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptConsErrorMsgs attribute.
	 * @param mqiaQmoptConsErrorMsgs the new value of mqiaQmoptConsErrorMsgs
	 */
	public void setMqiaQmoptConsErrorMsgs(int mqiaQmoptConsErrorMsgs) {
		this.mqiaQmoptConsErrorMsgs.setValue(mqiaQmoptConsErrorMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptConsInfoMsgs.
	 * @return the mqiaQmoptConsInfoMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptConsInfoMsgsReference() {
		return mqiaQmoptConsInfoMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptConsInfoMsgs attribute.
	 * @return mqiaQmoptConsInfoMsgs attribute
	 */
	public int getMqiaQmoptConsInfoMsgs() {
		return mqiaQmoptConsInfoMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptConsInfoMsgs attribute.
	 * @param mqiaQmoptConsInfoMsgs the new value of mqiaQmoptConsInfoMsgs
	 */
	public void setMqiaQmoptConsInfoMsgs(int mqiaQmoptConsInfoMsgs) {
		this.mqiaQmoptConsInfoMsgs.setValue(mqiaQmoptConsInfoMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptConsReorgMsgs.
	 * @return the mqiaQmoptConsReorgMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptConsReorgMsgsReference() {
		return mqiaQmoptConsReorgMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptConsReorgMsgs attribute.
	 * @return mqiaQmoptConsReorgMsgs attribute
	 */
	public int getMqiaQmoptConsReorgMsgs() {
		return mqiaQmoptConsReorgMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptConsReorgMsgs attribute.
	 * @param mqiaQmoptConsReorgMsgs the new value of mqiaQmoptConsReorgMsgs
	 */
	public void setMqiaQmoptConsReorgMsgs(int mqiaQmoptConsReorgMsgs) {
		this.mqiaQmoptConsReorgMsgs.setValue(mqiaQmoptConsReorgMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptConsSystemMsgs.
	 * @return the mqiaQmoptConsSystemMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptConsSystemMsgsReference() {
		return mqiaQmoptConsSystemMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptConsSystemMsgs attribute.
	 * @return mqiaQmoptConsSystemMsgs attribute
	 */
	public int getMqiaQmoptConsSystemMsgs() {
		return mqiaQmoptConsSystemMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptConsSystemMsgs attribute.
	 * @param mqiaQmoptConsSystemMsgs the new value of mqiaQmoptConsSystemMsgs
	 */
	public void setMqiaQmoptConsSystemMsgs(int mqiaQmoptConsSystemMsgs) {
		this.mqiaQmoptConsSystemMsgs.setValue(mqiaQmoptConsSystemMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptConsWarningMsgs.
	 * @return the mqiaQmoptConsWarningMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptConsWarningMsgsReference() {
		return mqiaQmoptConsWarningMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptConsWarningMsgs attribute.
	 * @return mqiaQmoptConsWarningMsgs attribute
	 */
	public int getMqiaQmoptConsWarningMsgs() {
		return mqiaQmoptConsWarningMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptConsWarningMsgs attribute.
	 * @param mqiaQmoptConsWarningMsgs the new value of mqiaQmoptConsWarningMsgs
	 */
	public void setMqiaQmoptConsWarningMsgs(int mqiaQmoptConsWarningMsgs) {
		this.mqiaQmoptConsWarningMsgs.setValue(mqiaQmoptConsWarningMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptCsmtOnError.
	 * @return the mqiaQmoptCsmtOnError attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptCsmtOnErrorReference() {
		return mqiaQmoptCsmtOnError.getReference();
	}

	/**
	 * Getter for mqiaQmoptCsmtOnError attribute.
	 * @return mqiaQmoptCsmtOnError attribute
	 */
	public int getMqiaQmoptCsmtOnError() {
		return mqiaQmoptCsmtOnError.getValue();
	}

	/**
	 * Setter for mqiaQmoptCsmtOnError attribute.
	 * @param mqiaQmoptCsmtOnError the new value of mqiaQmoptCsmtOnError
	 */
	public void setMqiaQmoptCsmtOnError(int mqiaQmoptCsmtOnError) {
		this.mqiaQmoptCsmtOnError.setValue(mqiaQmoptCsmtOnError);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptInternalDump.
	 * @return the mqiaQmoptInternalDump attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptInternalDumpReference() {
		return mqiaQmoptInternalDump.getReference();
	}

	/**
	 * Getter for mqiaQmoptInternalDump attribute.
	 * @return mqiaQmoptInternalDump attribute
	 */
	public int getMqiaQmoptInternalDump() {
		return mqiaQmoptInternalDump.getValue();
	}

	/**
	 * Setter for mqiaQmoptInternalDump attribute.
	 * @param mqiaQmoptInternalDump the new value of mqiaQmoptInternalDump
	 */
	public void setMqiaQmoptInternalDump(int mqiaQmoptInternalDump) {
		this.mqiaQmoptInternalDump.setValue(mqiaQmoptInternalDump);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptLogCommsMsgs.
	 * @return the mqiaQmoptLogCommsMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptLogCommsMsgsReference() {
		return mqiaQmoptLogCommsMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptLogCommsMsgs attribute.
	 * @return mqiaQmoptLogCommsMsgs attribute
	 */
	public int getMqiaQmoptLogCommsMsgs() {
		return mqiaQmoptLogCommsMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptLogCommsMsgs attribute.
	 * @param mqiaQmoptLogCommsMsgs the new value of mqiaQmoptLogCommsMsgs
	 */
	public void setMqiaQmoptLogCommsMsgs(int mqiaQmoptLogCommsMsgs) {
		this.mqiaQmoptLogCommsMsgs.setValue(mqiaQmoptLogCommsMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptLogCriticalMsgs.
	 * @return the mqiaQmoptLogCriticalMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptLogCriticalMsgsReference() {
		return mqiaQmoptLogCriticalMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptLogCriticalMsgs attribute.
	 * @return mqiaQmoptLogCriticalMsgs attribute
	 */
	public int getMqiaQmoptLogCriticalMsgs() {
		return mqiaQmoptLogCriticalMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptLogCriticalMsgs attribute.
	 * @param mqiaQmoptLogCriticalMsgs the new value of mqiaQmoptLogCriticalMsgs
	 */
	public void setMqiaQmoptLogCriticalMsgs(int mqiaQmoptLogCriticalMsgs) {
		this.mqiaQmoptLogCriticalMsgs.setValue(mqiaQmoptLogCriticalMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptLogErrorMsgs.
	 * @return the mqiaQmoptLogErrorMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptLogErrorMsgsReference() {
		return mqiaQmoptLogErrorMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptLogErrorMsgs attribute.
	 * @return mqiaQmoptLogErrorMsgs attribute
	 */
	public int getMqiaQmoptLogErrorMsgs() {
		return mqiaQmoptLogErrorMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptLogErrorMsgs attribute.
	 * @param mqiaQmoptLogErrorMsgs the new value of mqiaQmoptLogErrorMsgs
	 */
	public void setMqiaQmoptLogErrorMsgs(int mqiaQmoptLogErrorMsgs) {
		this.mqiaQmoptLogErrorMsgs.setValue(mqiaQmoptLogErrorMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptLogInfoMsgs.
	 * @return the mqiaQmoptLogInfoMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptLogInfoMsgsReference() {
		return mqiaQmoptLogInfoMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptLogInfoMsgs attribute.
	 * @return mqiaQmoptLogInfoMsgs attribute
	 */
	public int getMqiaQmoptLogInfoMsgs() {
		return mqiaQmoptLogInfoMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptLogInfoMsgs attribute.
	 * @param mqiaQmoptLogInfoMsgs the new value of mqiaQmoptLogInfoMsgs
	 */
	public void setMqiaQmoptLogInfoMsgs(int mqiaQmoptLogInfoMsgs) {
		this.mqiaQmoptLogInfoMsgs.setValue(mqiaQmoptLogInfoMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptLogReorgMsgs.
	 * @return the mqiaQmoptLogReorgMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptLogReorgMsgsReference() {
		return mqiaQmoptLogReorgMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptLogReorgMsgs attribute.
	 * @return mqiaQmoptLogReorgMsgs attribute
	 */
	public int getMqiaQmoptLogReorgMsgs() {
		return mqiaQmoptLogReorgMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptLogReorgMsgs attribute.
	 * @param mqiaQmoptLogReorgMsgs the new value of mqiaQmoptLogReorgMsgs
	 */
	public void setMqiaQmoptLogReorgMsgs(int mqiaQmoptLogReorgMsgs) {
		this.mqiaQmoptLogReorgMsgs.setValue(mqiaQmoptLogReorgMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptLogSystemMsgs.
	 * @return the mqiaQmoptLogSystemMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptLogSystemMsgsReference() {
		return mqiaQmoptLogSystemMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptLogSystemMsgs attribute.
	 * @return mqiaQmoptLogSystemMsgs attribute
	 */
	public int getMqiaQmoptLogSystemMsgs() {
		return mqiaQmoptLogSystemMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptLogSystemMsgs attribute.
	 * @param mqiaQmoptLogSystemMsgs the new value of mqiaQmoptLogSystemMsgs
	 */
	public void setMqiaQmoptLogSystemMsgs(int mqiaQmoptLogSystemMsgs) {
		this.mqiaQmoptLogSystemMsgs.setValue(mqiaQmoptLogSystemMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptLogWarningMsgs.
	 * @return the mqiaQmoptLogWarningMsgs attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptLogWarningMsgsReference() {
		return mqiaQmoptLogWarningMsgs.getReference();
	}

	/**
	 * Getter for mqiaQmoptLogWarningMsgs attribute.
	 * @return mqiaQmoptLogWarningMsgs attribute
	 */
	public int getMqiaQmoptLogWarningMsgs() {
		return mqiaQmoptLogWarningMsgs.getValue();
	}

	/**
	 * Setter for mqiaQmoptLogWarningMsgs attribute.
	 * @param mqiaQmoptLogWarningMsgs the new value of mqiaQmoptLogWarningMsgs
	 */
	public void setMqiaQmoptLogWarningMsgs(int mqiaQmoptLogWarningMsgs) {
		this.mqiaQmoptLogWarningMsgs.setValue(mqiaQmoptLogWarningMsgs);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptTraceComms.
	 * @return the mqiaQmoptTraceComms attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptTraceCommsReference() {
		return mqiaQmoptTraceComms.getReference();
	}

	/**
	 * Getter for mqiaQmoptTraceComms attribute.
	 * @return mqiaQmoptTraceComms attribute
	 */
	public int getMqiaQmoptTraceComms() {
		return mqiaQmoptTraceComms.getValue();
	}

	/**
	 * Setter for mqiaQmoptTraceComms attribute.
	 * @param mqiaQmoptTraceComms the new value of mqiaQmoptTraceComms
	 */
	public void setMqiaQmoptTraceComms(int mqiaQmoptTraceComms) {
		this.mqiaQmoptTraceComms.setValue(mqiaQmoptTraceComms);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptTraceConversion.
	 * @return the mqiaQmoptTraceConversion attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptTraceConversionReference() {
		return mqiaQmoptTraceConversion.getReference();
	}

	/**
	 * Getter for mqiaQmoptTraceConversion attribute.
	 * @return mqiaQmoptTraceConversion attribute
	 */
	public int getMqiaQmoptTraceConversion() {
		return mqiaQmoptTraceConversion.getValue();
	}

	/**
	 * Setter for mqiaQmoptTraceConversion attribute.
	 * @param mqiaQmoptTraceConversion the new value of mqiaQmoptTraceConversion
	 */
	public void setMqiaQmoptTraceConversion(int mqiaQmoptTraceConversion) {
		this.mqiaQmoptTraceConversion.setValue(mqiaQmoptTraceConversion);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptTraceMqiCalls.
	 * @return the mqiaQmoptTraceMqiCalls attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptTraceMqiCallsReference() {
		return mqiaQmoptTraceMqiCalls.getReference();
	}

	/**
	 * Getter for mqiaQmoptTraceMqiCalls attribute.
	 * @return mqiaQmoptTraceMqiCalls attribute
	 */
	public int getMqiaQmoptTraceMqiCalls() {
		return mqiaQmoptTraceMqiCalls.getValue();
	}

	/**
	 * Setter for mqiaQmoptTraceMqiCalls attribute.
	 * @param mqiaQmoptTraceMqiCalls the new value of mqiaQmoptTraceMqiCalls
	 */
	public void setMqiaQmoptTraceMqiCalls(int mqiaQmoptTraceMqiCalls) {
		this.mqiaQmoptTraceMqiCalls.setValue(mqiaQmoptTraceMqiCalls);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptTraceReorg.
	 * @return the mqiaQmoptTraceReorg attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptTraceReorgReference() {
		return mqiaQmoptTraceReorg.getReference();
	}

	/**
	 * Getter for mqiaQmoptTraceReorg attribute.
	 * @return mqiaQmoptTraceReorg attribute
	 */
	public int getMqiaQmoptTraceReorg() {
		return mqiaQmoptTraceReorg.getValue();
	}

	/**
	 * Setter for mqiaQmoptTraceReorg attribute.
	 * @param mqiaQmoptTraceReorg the new value of mqiaQmoptTraceReorg
	 */
	public void setMqiaQmoptTraceReorg(int mqiaQmoptTraceReorg) {
		this.mqiaQmoptTraceReorg.setValue(mqiaQmoptTraceReorg);
	}
	/**
	 * Gets the reference for attribute mqiaQmoptTraceSystem.
	 * @return the mqiaQmoptTraceSystem attribute reference
	 */
	public ElementaryRangeReference getMqiaQmoptTraceSystemReference() {
		return mqiaQmoptTraceSystem.getReference();
	}

	/**
	 * Getter for mqiaQmoptTraceSystem attribute.
	 * @return mqiaQmoptTraceSystem attribute
	 */
	public int getMqiaQmoptTraceSystem() {
		return mqiaQmoptTraceSystem.getValue();
	}

	/**
	 * Setter for mqiaQmoptTraceSystem attribute.
	 * @param mqiaQmoptTraceSystem the new value of mqiaQmoptTraceSystem
	 */
	public void setMqiaQmoptTraceSystem(int mqiaQmoptTraceSystem) {
		this.mqiaQmoptTraceSystem.setValue(mqiaQmoptTraceSystem);
	}
	/**
	 * Gets the reference for attribute mqiaQsgDisp.
	 * @return the mqiaQsgDisp attribute reference
	 */
	public ElementaryRangeReference getMqiaQsgDispReference() {
		return mqiaQsgDisp.getReference();
	}

	/**
	 * Getter for mqiaQsgDisp attribute.
	 * @return mqiaQsgDisp attribute
	 */
	public int getMqiaQsgDisp() {
		return mqiaQsgDisp.getValue();
	}

	/**
	 * Setter for mqiaQsgDisp attribute.
	 * @param mqiaQsgDisp the new value of mqiaQsgDisp
	 */
	public void setMqiaQsgDisp(int mqiaQsgDisp) {
		this.mqiaQsgDisp.setValue(mqiaQsgDisp);
	}
	/**
	 * Gets the reference for attribute mqiaQDepthHighEvent.
	 * @return the mqiaQDepthHighEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaQDepthHighEventReference() {
		return mqiaQDepthHighEvent.getReference();
	}

	/**
	 * Getter for mqiaQDepthHighEvent attribute.
	 * @return mqiaQDepthHighEvent attribute
	 */
	public int getMqiaQDepthHighEvent() {
		return mqiaQDepthHighEvent.getValue();
	}

	/**
	 * Setter for mqiaQDepthHighEvent attribute.
	 * @param mqiaQDepthHighEvent the new value of mqiaQDepthHighEvent
	 */
	public void setMqiaQDepthHighEvent(int mqiaQDepthHighEvent) {
		this.mqiaQDepthHighEvent.setValue(mqiaQDepthHighEvent);
	}
	/**
	 * Gets the reference for attribute mqiaQDepthHighLimit.
	 * @return the mqiaQDepthHighLimit attribute reference
	 */
	public ElementaryRangeReference getMqiaQDepthHighLimitReference() {
		return mqiaQDepthHighLimit.getReference();
	}

	/**
	 * Getter for mqiaQDepthHighLimit attribute.
	 * @return mqiaQDepthHighLimit attribute
	 */
	public int getMqiaQDepthHighLimit() {
		return mqiaQDepthHighLimit.getValue();
	}

	/**
	 * Setter for mqiaQDepthHighLimit attribute.
	 * @param mqiaQDepthHighLimit the new value of mqiaQDepthHighLimit
	 */
	public void setMqiaQDepthHighLimit(int mqiaQDepthHighLimit) {
		this.mqiaQDepthHighLimit.setValue(mqiaQDepthHighLimit);
	}
	/**
	 * Gets the reference for attribute mqiaQDepthLowEvent.
	 * @return the mqiaQDepthLowEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaQDepthLowEventReference() {
		return mqiaQDepthLowEvent.getReference();
	}

	/**
	 * Getter for mqiaQDepthLowEvent attribute.
	 * @return mqiaQDepthLowEvent attribute
	 */
	public int getMqiaQDepthLowEvent() {
		return mqiaQDepthLowEvent.getValue();
	}

	/**
	 * Setter for mqiaQDepthLowEvent attribute.
	 * @param mqiaQDepthLowEvent the new value of mqiaQDepthLowEvent
	 */
	public void setMqiaQDepthLowEvent(int mqiaQDepthLowEvent) {
		this.mqiaQDepthLowEvent.setValue(mqiaQDepthLowEvent);
	}
	/**
	 * Gets the reference for attribute mqiaQDepthLowLimit.
	 * @return the mqiaQDepthLowLimit attribute reference
	 */
	public ElementaryRangeReference getMqiaQDepthLowLimitReference() {
		return mqiaQDepthLowLimit.getReference();
	}

	/**
	 * Getter for mqiaQDepthLowLimit attribute.
	 * @return mqiaQDepthLowLimit attribute
	 */
	public int getMqiaQDepthLowLimit() {
		return mqiaQDepthLowLimit.getValue();
	}

	/**
	 * Setter for mqiaQDepthLowLimit attribute.
	 * @param mqiaQDepthLowLimit the new value of mqiaQDepthLowLimit
	 */
	public void setMqiaQDepthLowLimit(int mqiaQDepthLowLimit) {
		this.mqiaQDepthLowLimit.setValue(mqiaQDepthLowLimit);
	}
	/**
	 * Gets the reference for attribute mqiaQDepthMaxEvent.
	 * @return the mqiaQDepthMaxEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaQDepthMaxEventReference() {
		return mqiaQDepthMaxEvent.getReference();
	}

	/**
	 * Getter for mqiaQDepthMaxEvent attribute.
	 * @return mqiaQDepthMaxEvent attribute
	 */
	public int getMqiaQDepthMaxEvent() {
		return mqiaQDepthMaxEvent.getValue();
	}

	/**
	 * Setter for mqiaQDepthMaxEvent attribute.
	 * @param mqiaQDepthMaxEvent the new value of mqiaQDepthMaxEvent
	 */
	public void setMqiaQDepthMaxEvent(int mqiaQDepthMaxEvent) {
		this.mqiaQDepthMaxEvent.setValue(mqiaQDepthMaxEvent);
	}
	/**
	 * Gets the reference for attribute mqiaQServiceInterval.
	 * @return the mqiaQServiceInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaQServiceIntervalReference() {
		return mqiaQServiceInterval.getReference();
	}

	/**
	 * Getter for mqiaQServiceInterval attribute.
	 * @return mqiaQServiceInterval attribute
	 */
	public int getMqiaQServiceInterval() {
		return mqiaQServiceInterval.getValue();
	}

	/**
	 * Setter for mqiaQServiceInterval attribute.
	 * @param mqiaQServiceInterval the new value of mqiaQServiceInterval
	 */
	public void setMqiaQServiceInterval(int mqiaQServiceInterval) {
		this.mqiaQServiceInterval.setValue(mqiaQServiceInterval);
	}
	/**
	 * Gets the reference for attribute mqiaQServiceIntervalEvent.
	 * @return the mqiaQServiceIntervalEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaQServiceIntervalEventReference() {
		return mqiaQServiceIntervalEvent.getReference();
	}

	/**
	 * Getter for mqiaQServiceIntervalEvent attribute.
	 * @return mqiaQServiceIntervalEvent attribute
	 */
	public int getMqiaQServiceIntervalEvent() {
		return mqiaQServiceIntervalEvent.getValue();
	}

	/**
	 * Setter for mqiaQServiceIntervalEvent attribute.
	 * @param mqiaQServiceIntervalEvent the new value of mqiaQServiceIntervalEvent
	 */
	public void setMqiaQServiceIntervalEvent(int mqiaQServiceIntervalEvent) {
		this.mqiaQServiceIntervalEvent.setValue(mqiaQServiceIntervalEvent);
	}
	/**
	 * Gets the reference for attribute mqiaQType.
	 * @return the mqiaQType attribute reference
	 */
	public ElementaryRangeReference getMqiaQTypeReference() {
		return mqiaQType.getReference();
	}

	/**
	 * Getter for mqiaQType attribute.
	 * @return mqiaQType attribute
	 */
	public int getMqiaQType() {
		return mqiaQType.getValue();
	}

	/**
	 * Setter for mqiaQType attribute.
	 * @param mqiaQType the new value of mqiaQType
	 */
	public void setMqiaQType(int mqiaQType) {
		this.mqiaQType.setValue(mqiaQType);
	}
	/**
	 * Gets the reference for attribute mqiaQUsers.
	 * @return the mqiaQUsers attribute reference
	 */
	public ElementaryRangeReference getMqiaQUsersReference() {
		return mqiaQUsers.getReference();
	}

	/**
	 * Getter for mqiaQUsers attribute.
	 * @return mqiaQUsers attribute
	 */
	public int getMqiaQUsers() {
		return mqiaQUsers.getValue();
	}

	/**
	 * Setter for mqiaQUsers attribute.
	 * @param mqiaQUsers the new value of mqiaQUsers
	 */
	public void setMqiaQUsers(int mqiaQUsers) {
		this.mqiaQUsers.setValue(mqiaQUsers);
	}
	/**
	 * Gets the reference for attribute mqiaReadAhead.
	 * @return the mqiaReadAhead attribute reference
	 */
	public ElementaryRangeReference getMqiaReadAheadReference() {
		return mqiaReadAhead.getReference();
	}

	/**
	 * Getter for mqiaReadAhead attribute.
	 * @return mqiaReadAhead attribute
	 */
	public int getMqiaReadAhead() {
		return mqiaReadAhead.getValue();
	}

	/**
	 * Setter for mqiaReadAhead attribute.
	 * @param mqiaReadAhead the new value of mqiaReadAhead
	 */
	public void setMqiaReadAhead(int mqiaReadAhead) {
		this.mqiaReadAhead.setValue(mqiaReadAhead);
	}
	/**
	 * Gets the reference for attribute mqiaReceiveTimeout.
	 * @return the mqiaReceiveTimeout attribute reference
	 */
	public ElementaryRangeReference getMqiaReceiveTimeoutReference() {
		return mqiaReceiveTimeout.getReference();
	}

	/**
	 * Getter for mqiaReceiveTimeout attribute.
	 * @return mqiaReceiveTimeout attribute
	 */
	public int getMqiaReceiveTimeout() {
		return mqiaReceiveTimeout.getValue();
	}

	/**
	 * Setter for mqiaReceiveTimeout attribute.
	 * @param mqiaReceiveTimeout the new value of mqiaReceiveTimeout
	 */
	public void setMqiaReceiveTimeout(int mqiaReceiveTimeout) {
		this.mqiaReceiveTimeout.setValue(mqiaReceiveTimeout);
	}
	/**
	 * Gets the reference for attribute mqiaReceiveTimeoutMin.
	 * @return the mqiaReceiveTimeoutMin attribute reference
	 */
	public ElementaryRangeReference getMqiaReceiveTimeoutMinReference() {
		return mqiaReceiveTimeoutMin.getReference();
	}

	/**
	 * Getter for mqiaReceiveTimeoutMin attribute.
	 * @return mqiaReceiveTimeoutMin attribute
	 */
	public int getMqiaReceiveTimeoutMin() {
		return mqiaReceiveTimeoutMin.getValue();
	}

	/**
	 * Setter for mqiaReceiveTimeoutMin attribute.
	 * @param mqiaReceiveTimeoutMin the new value of mqiaReceiveTimeoutMin
	 */
	public void setMqiaReceiveTimeoutMin(int mqiaReceiveTimeoutMin) {
		this.mqiaReceiveTimeoutMin.setValue(mqiaReceiveTimeoutMin);
	}
	/**
	 * Gets the reference for attribute mqiaReceiveTimeoutType.
	 * @return the mqiaReceiveTimeoutType attribute reference
	 */
	public ElementaryRangeReference getMqiaReceiveTimeoutTypeReference() {
		return mqiaReceiveTimeoutType.getReference();
	}

	/**
	 * Getter for mqiaReceiveTimeoutType attribute.
	 * @return mqiaReceiveTimeoutType attribute
	 */
	public int getMqiaReceiveTimeoutType() {
		return mqiaReceiveTimeoutType.getValue();
	}

	/**
	 * Setter for mqiaReceiveTimeoutType attribute.
	 * @param mqiaReceiveTimeoutType the new value of mqiaReceiveTimeoutType
	 */
	public void setMqiaReceiveTimeoutType(int mqiaReceiveTimeoutType) {
		this.mqiaReceiveTimeoutType.setValue(mqiaReceiveTimeoutType);
	}
	/**
	 * Gets the reference for attribute mqiaRemoteEvent.
	 * @return the mqiaRemoteEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaRemoteEventReference() {
		return mqiaRemoteEvent.getReference();
	}

	/**
	 * Getter for mqiaRemoteEvent attribute.
	 * @return mqiaRemoteEvent attribute
	 */
	public int getMqiaRemoteEvent() {
		return mqiaRemoteEvent.getValue();
	}

	/**
	 * Setter for mqiaRemoteEvent attribute.
	 * @param mqiaRemoteEvent the new value of mqiaRemoteEvent
	 */
	public void setMqiaRemoteEvent(int mqiaRemoteEvent) {
		this.mqiaRemoteEvent.setValue(mqiaRemoteEvent);
	}
	/**
	 * Gets the reference for attribute mqiaResponseRestartPoint.
	 * @return the mqiaResponseRestartPoint attribute reference
	 */
	public ElementaryRangeReference getMqiaResponseRestartPointReference() {
		return mqiaResponseRestartPoint.getReference();
	}

	/**
	 * Getter for mqiaResponseRestartPoint attribute.
	 * @return mqiaResponseRestartPoint attribute
	 */
	public int getMqiaResponseRestartPoint() {
		return mqiaResponseRestartPoint.getValue();
	}

	/**
	 * Setter for mqiaResponseRestartPoint attribute.
	 * @param mqiaResponseRestartPoint the new value of mqiaResponseRestartPoint
	 */
	public void setMqiaResponseRestartPoint(int mqiaResponseRestartPoint) {
		this.mqiaResponseRestartPoint.setValue(mqiaResponseRestartPoint);
	}
	/**
	 * Gets the reference for attribute mqiaRetentionInterval.
	 * @return the mqiaRetentionInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaRetentionIntervalReference() {
		return mqiaRetentionInterval.getReference();
	}

	/**
	 * Getter for mqiaRetentionInterval attribute.
	 * @return mqiaRetentionInterval attribute
	 */
	public int getMqiaRetentionInterval() {
		return mqiaRetentionInterval.getValue();
	}

	/**
	 * Setter for mqiaRetentionInterval attribute.
	 * @param mqiaRetentionInterval the new value of mqiaRetentionInterval
	 */
	public void setMqiaRetentionInterval(int mqiaRetentionInterval) {
		this.mqiaRetentionInterval.setValue(mqiaRetentionInterval);
	}
	/**
	 * Gets the reference for attribute mqiaReverseDnsLookup.
	 * @return the mqiaReverseDnsLookup attribute reference
	 */
	public ElementaryRangeReference getMqiaReverseDnsLookupReference() {
		return mqiaReverseDnsLookup.getReference();
	}

	/**
	 * Getter for mqiaReverseDnsLookup attribute.
	 * @return mqiaReverseDnsLookup attribute
	 */
	public int getMqiaReverseDnsLookup() {
		return mqiaReverseDnsLookup.getValue();
	}

	/**
	 * Setter for mqiaReverseDnsLookup attribute.
	 * @param mqiaReverseDnsLookup the new value of mqiaReverseDnsLookup
	 */
	public void setMqiaReverseDnsLookup(int mqiaReverseDnsLookup) {
		this.mqiaReverseDnsLookup.setValue(mqiaReverseDnsLookup);
	}
	/**
	 * Gets the reference for attribute mqiaScope.
	 * @return the mqiaScope attribute reference
	 */
	public ElementaryRangeReference getMqiaScopeReference() {
		return mqiaScope.getReference();
	}

	/**
	 * Getter for mqiaScope attribute.
	 * @return mqiaScope attribute
	 */
	public int getMqiaScope() {
		return mqiaScope.getValue();
	}

	/**
	 * Setter for mqiaScope attribute.
	 * @param mqiaScope the new value of mqiaScope
	 */
	public void setMqiaScope(int mqiaScope) {
		this.mqiaScope.setValue(mqiaScope);
	}
	/**
	 * Gets the reference for attribute mqiaSecurityCase.
	 * @return the mqiaSecurityCase attribute reference
	 */
	public ElementaryRangeReference getMqiaSecurityCaseReference() {
		return mqiaSecurityCase.getReference();
	}

	/**
	 * Getter for mqiaSecurityCase attribute.
	 * @return mqiaSecurityCase attribute
	 */
	public int getMqiaSecurityCase() {
		return mqiaSecurityCase.getValue();
	}

	/**
	 * Setter for mqiaSecurityCase attribute.
	 * @param mqiaSecurityCase the new value of mqiaSecurityCase
	 */
	public void setMqiaSecurityCase(int mqiaSecurityCase) {
		this.mqiaSecurityCase.setValue(mqiaSecurityCase);
	}
	/**
	 * Gets the reference for attribute mqiaServiceControl.
	 * @return the mqiaServiceControl attribute reference
	 */
	public ElementaryRangeReference getMqiaServiceControlReference() {
		return mqiaServiceControl.getReference();
	}

	/**
	 * Getter for mqiaServiceControl attribute.
	 * @return mqiaServiceControl attribute
	 */
	public int getMqiaServiceControl() {
		return mqiaServiceControl.getValue();
	}

	/**
	 * Setter for mqiaServiceControl attribute.
	 * @param mqiaServiceControl the new value of mqiaServiceControl
	 */
	public void setMqiaServiceControl(int mqiaServiceControl) {
		this.mqiaServiceControl.setValue(mqiaServiceControl);
	}
	/**
	 * Gets the reference for attribute mqiaServiceType.
	 * @return the mqiaServiceType attribute reference
	 */
	public ElementaryRangeReference getMqiaServiceTypeReference() {
		return mqiaServiceType.getReference();
	}

	/**
	 * Getter for mqiaServiceType attribute.
	 * @return mqiaServiceType attribute
	 */
	public int getMqiaServiceType() {
		return mqiaServiceType.getValue();
	}

	/**
	 * Setter for mqiaServiceType attribute.
	 * @param mqiaServiceType the new value of mqiaServiceType
	 */
	public void setMqiaServiceType(int mqiaServiceType) {
		this.mqiaServiceType.setValue(mqiaServiceType);
	}
	/**
	 * Gets the reference for attribute mqiaShareability.
	 * @return the mqiaShareability attribute reference
	 */
	public ElementaryRangeReference getMqiaShareabilityReference() {
		return mqiaShareability.getReference();
	}

	/**
	 * Getter for mqiaShareability attribute.
	 * @return mqiaShareability attribute
	 */
	public int getMqiaShareability() {
		return mqiaShareability.getValue();
	}

	/**
	 * Setter for mqiaShareability attribute.
	 * @param mqiaShareability the new value of mqiaShareability
	 */
	public void setMqiaShareability(int mqiaShareability) {
		this.mqiaShareability.setValue(mqiaShareability);
	}
	/**
	 * Gets the reference for attribute mqiaSharedQQMgrName.
	 * @return the mqiaSharedQQMgrName attribute reference
	 */
	public ElementaryRangeReference getMqiaSharedQQMgrNameReference() {
		return mqiaSharedQQMgrName.getReference();
	}

	/**
	 * Getter for mqiaSharedQQMgrName attribute.
	 * @return mqiaSharedQQMgrName attribute
	 */
	public int getMqiaSharedQQMgrName() {
		return mqiaSharedQQMgrName.getValue();
	}

	/**
	 * Setter for mqiaSharedQQMgrName attribute.
	 * @param mqiaSharedQQMgrName the new value of mqiaSharedQQMgrName
	 */
	public void setMqiaSharedQQMgrName(int mqiaSharedQQMgrName) {
		this.mqiaSharedQQMgrName.setValue(mqiaSharedQQMgrName);
	}
	/**
	 * Gets the reference for attribute mqiaSignatureAlgorithm.
	 * @return the mqiaSignatureAlgorithm attribute reference
	 */
	public ElementaryRangeReference getMqiaSignatureAlgorithmReference() {
		return mqiaSignatureAlgorithm.getReference();
	}

	/**
	 * Getter for mqiaSignatureAlgorithm attribute.
	 * @return mqiaSignatureAlgorithm attribute
	 */
	public int getMqiaSignatureAlgorithm() {
		return mqiaSignatureAlgorithm.getValue();
	}

	/**
	 * Setter for mqiaSignatureAlgorithm attribute.
	 * @param mqiaSignatureAlgorithm the new value of mqiaSignatureAlgorithm
	 */
	public void setMqiaSignatureAlgorithm(int mqiaSignatureAlgorithm) {
		this.mqiaSignatureAlgorithm.setValue(mqiaSignatureAlgorithm);
	}
	/**
	 * Gets the reference for attribute mqiaSslEvent.
	 * @return the mqiaSslEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaSslEventReference() {
		return mqiaSslEvent.getReference();
	}

	/**
	 * Getter for mqiaSslEvent attribute.
	 * @return mqiaSslEvent attribute
	 */
	public int getMqiaSslEvent() {
		return mqiaSslEvent.getValue();
	}

	/**
	 * Setter for mqiaSslEvent attribute.
	 * @param mqiaSslEvent the new value of mqiaSslEvent
	 */
	public void setMqiaSslEvent(int mqiaSslEvent) {
		this.mqiaSslEvent.setValue(mqiaSslEvent);
	}
	/**
	 * Gets the reference for attribute mqiaSslFipsRequired.
	 * @return the mqiaSslFipsRequired attribute reference
	 */
	public ElementaryRangeReference getMqiaSslFipsRequiredReference() {
		return mqiaSslFipsRequired.getReference();
	}

	/**
	 * Getter for mqiaSslFipsRequired attribute.
	 * @return mqiaSslFipsRequired attribute
	 */
	public int getMqiaSslFipsRequired() {
		return mqiaSslFipsRequired.getValue();
	}

	/**
	 * Setter for mqiaSslFipsRequired attribute.
	 * @param mqiaSslFipsRequired the new value of mqiaSslFipsRequired
	 */
	public void setMqiaSslFipsRequired(int mqiaSslFipsRequired) {
		this.mqiaSslFipsRequired.setValue(mqiaSslFipsRequired);
	}
	/**
	 * Gets the reference for attribute mqiaSslResetCount.
	 * @return the mqiaSslResetCount attribute reference
	 */
	public ElementaryRangeReference getMqiaSslResetCountReference() {
		return mqiaSslResetCount.getReference();
	}

	/**
	 * Getter for mqiaSslResetCount attribute.
	 * @return mqiaSslResetCount attribute
	 */
	public int getMqiaSslResetCount() {
		return mqiaSslResetCount.getValue();
	}

	/**
	 * Setter for mqiaSslResetCount attribute.
	 * @param mqiaSslResetCount the new value of mqiaSslResetCount
	 */
	public void setMqiaSslResetCount(int mqiaSslResetCount) {
		this.mqiaSslResetCount.setValue(mqiaSslResetCount);
	}
	/**
	 * Gets the reference for attribute mqiaSslTasks.
	 * @return the mqiaSslTasks attribute reference
	 */
	public ElementaryRangeReference getMqiaSslTasksReference() {
		return mqiaSslTasks.getReference();
	}

	/**
	 * Getter for mqiaSslTasks attribute.
	 * @return mqiaSslTasks attribute
	 */
	public int getMqiaSslTasks() {
		return mqiaSslTasks.getValue();
	}

	/**
	 * Setter for mqiaSslTasks attribute.
	 * @param mqiaSslTasks the new value of mqiaSslTasks
	 */
	public void setMqiaSslTasks(int mqiaSslTasks) {
		this.mqiaSslTasks.setValue(mqiaSslTasks);
	}
	/**
	 * Gets the reference for attribute mqiaStartStopEvent.
	 * @return the mqiaStartStopEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaStartStopEventReference() {
		return mqiaStartStopEvent.getReference();
	}

	/**
	 * Getter for mqiaStartStopEvent attribute.
	 * @return mqiaStartStopEvent attribute
	 */
	public int getMqiaStartStopEvent() {
		return mqiaStartStopEvent.getValue();
	}

	/**
	 * Setter for mqiaStartStopEvent attribute.
	 * @param mqiaStartStopEvent the new value of mqiaStartStopEvent
	 */
	public void setMqiaStartStopEvent(int mqiaStartStopEvent) {
		this.mqiaStartStopEvent.setValue(mqiaStartStopEvent);
	}
	/**
	 * Gets the reference for attribute mqiaStatisticsAutoClussdr.
	 * @return the mqiaStatisticsAutoClussdr attribute reference
	 */
	public ElementaryRangeReference getMqiaStatisticsAutoClussdrReference() {
		return mqiaStatisticsAutoClussdr.getReference();
	}

	/**
	 * Getter for mqiaStatisticsAutoClussdr attribute.
	 * @return mqiaStatisticsAutoClussdr attribute
	 */
	public int getMqiaStatisticsAutoClussdr() {
		return mqiaStatisticsAutoClussdr.getValue();
	}

	/**
	 * Setter for mqiaStatisticsAutoClussdr attribute.
	 * @param mqiaStatisticsAutoClussdr the new value of mqiaStatisticsAutoClussdr
	 */
	public void setMqiaStatisticsAutoClussdr(int mqiaStatisticsAutoClussdr) {
		this.mqiaStatisticsAutoClussdr.setValue(mqiaStatisticsAutoClussdr);
	}
	/**
	 * Gets the reference for attribute mqiaStatisticsChannel.
	 * @return the mqiaStatisticsChannel attribute reference
	 */
	public ElementaryRangeReference getMqiaStatisticsChannelReference() {
		return mqiaStatisticsChannel.getReference();
	}

	/**
	 * Getter for mqiaStatisticsChannel attribute.
	 * @return mqiaStatisticsChannel attribute
	 */
	public int getMqiaStatisticsChannel() {
		return mqiaStatisticsChannel.getValue();
	}

	/**
	 * Setter for mqiaStatisticsChannel attribute.
	 * @param mqiaStatisticsChannel the new value of mqiaStatisticsChannel
	 */
	public void setMqiaStatisticsChannel(int mqiaStatisticsChannel) {
		this.mqiaStatisticsChannel.setValue(mqiaStatisticsChannel);
	}
	/**
	 * Gets the reference for attribute mqiaStatisticsInterval.
	 * @return the mqiaStatisticsInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaStatisticsIntervalReference() {
		return mqiaStatisticsInterval.getReference();
	}

	/**
	 * Getter for mqiaStatisticsInterval attribute.
	 * @return mqiaStatisticsInterval attribute
	 */
	public int getMqiaStatisticsInterval() {
		return mqiaStatisticsInterval.getValue();
	}

	/**
	 * Setter for mqiaStatisticsInterval attribute.
	 * @param mqiaStatisticsInterval the new value of mqiaStatisticsInterval
	 */
	public void setMqiaStatisticsInterval(int mqiaStatisticsInterval) {
		this.mqiaStatisticsInterval.setValue(mqiaStatisticsInterval);
	}
	/**
	 * Gets the reference for attribute mqiaStatisticsMqi.
	 * @return the mqiaStatisticsMqi attribute reference
	 */
	public ElementaryRangeReference getMqiaStatisticsMqiReference() {
		return mqiaStatisticsMqi.getReference();
	}

	/**
	 * Getter for mqiaStatisticsMqi attribute.
	 * @return mqiaStatisticsMqi attribute
	 */
	public int getMqiaStatisticsMqi() {
		return mqiaStatisticsMqi.getValue();
	}

	/**
	 * Setter for mqiaStatisticsMqi attribute.
	 * @param mqiaStatisticsMqi the new value of mqiaStatisticsMqi
	 */
	public void setMqiaStatisticsMqi(int mqiaStatisticsMqi) {
		this.mqiaStatisticsMqi.setValue(mqiaStatisticsMqi);
	}
	/**
	 * Gets the reference for attribute mqiaStatisticsQ.
	 * @return the mqiaStatisticsQ attribute reference
	 */
	public ElementaryRangeReference getMqiaStatisticsQReference() {
		return mqiaStatisticsQ.getReference();
	}

	/**
	 * Getter for mqiaStatisticsQ attribute.
	 * @return mqiaStatisticsQ attribute
	 */
	public int getMqiaStatisticsQ() {
		return mqiaStatisticsQ.getValue();
	}

	/**
	 * Setter for mqiaStatisticsQ attribute.
	 * @param mqiaStatisticsQ the new value of mqiaStatisticsQ
	 */
	public void setMqiaStatisticsQ(int mqiaStatisticsQ) {
		this.mqiaStatisticsQ.setValue(mqiaStatisticsQ);
	}
	/**
	 * Gets the reference for attribute mqiaSubConfigurationEvent.
	 * @return the mqiaSubConfigurationEvent attribute reference
	 */
	public ElementaryRangeReference getMqiaSubConfigurationEventReference() {
		return mqiaSubConfigurationEvent.getReference();
	}

	/**
	 * Getter for mqiaSubConfigurationEvent attribute.
	 * @return mqiaSubConfigurationEvent attribute
	 */
	public int getMqiaSubConfigurationEvent() {
		return mqiaSubConfigurationEvent.getValue();
	}

	/**
	 * Setter for mqiaSubConfigurationEvent attribute.
	 * @param mqiaSubConfigurationEvent the new value of mqiaSubConfigurationEvent
	 */
	public void setMqiaSubConfigurationEvent(int mqiaSubConfigurationEvent) {
		this.mqiaSubConfigurationEvent.setValue(mqiaSubConfigurationEvent);
	}
	/**
	 * Gets the reference for attribute mqiaSubCount.
	 * @return the mqiaSubCount attribute reference
	 */
	public ElementaryRangeReference getMqiaSubCountReference() {
		return mqiaSubCount.getReference();
	}

	/**
	 * Getter for mqiaSubCount attribute.
	 * @return mqiaSubCount attribute
	 */
	public int getMqiaSubCount() {
		return mqiaSubCount.getValue();
	}

	/**
	 * Setter for mqiaSubCount attribute.
	 * @param mqiaSubCount the new value of mqiaSubCount
	 */
	public void setMqiaSubCount(int mqiaSubCount) {
		this.mqiaSubCount.setValue(mqiaSubCount);
	}
	/**
	 * Gets the reference for attribute mqiaSubScope.
	 * @return the mqiaSubScope attribute reference
	 */
	public ElementaryRangeReference getMqiaSubScopeReference() {
		return mqiaSubScope.getReference();
	}

	/**
	 * Getter for mqiaSubScope attribute.
	 * @return mqiaSubScope attribute
	 */
	public int getMqiaSubScope() {
		return mqiaSubScope.getValue();
	}

	/**
	 * Setter for mqiaSubScope attribute.
	 * @param mqiaSubScope the new value of mqiaSubScope
	 */
	public void setMqiaSubScope(int mqiaSubScope) {
		this.mqiaSubScope.setValue(mqiaSubScope);
	}
	/**
	 * Gets the reference for attribute mqiaSuiteBStrength.
	 * @return the mqiaSuiteBStrength attribute reference
	 */
	public ElementaryRangeReference getMqiaSuiteBStrengthReference() {
		return mqiaSuiteBStrength.getReference();
	}

	/**
	 * Getter for mqiaSuiteBStrength attribute.
	 * @return mqiaSuiteBStrength attribute
	 */
	public int getMqiaSuiteBStrength() {
		return mqiaSuiteBStrength.getValue();
	}

	/**
	 * Setter for mqiaSuiteBStrength attribute.
	 * @param mqiaSuiteBStrength the new value of mqiaSuiteBStrength
	 */
	public void setMqiaSuiteBStrength(int mqiaSuiteBStrength) {
		this.mqiaSuiteBStrength.setValue(mqiaSuiteBStrength);
	}
	/**
	 * Gets the reference for attribute mqiaSyncpoint.
	 * @return the mqiaSyncpoint attribute reference
	 */
	public ElementaryRangeReference getMqiaSyncpointReference() {
		return mqiaSyncpoint.getReference();
	}

	/**
	 * Getter for mqiaSyncpoint attribute.
	 * @return mqiaSyncpoint attribute
	 */
	public int getMqiaSyncpoint() {
		return mqiaSyncpoint.getValue();
	}

	/**
	 * Setter for mqiaSyncpoint attribute.
	 * @param mqiaSyncpoint the new value of mqiaSyncpoint
	 */
	public void setMqiaSyncpoint(int mqiaSyncpoint) {
		this.mqiaSyncpoint.setValue(mqiaSyncpoint);
	}
	/**
	 * Gets the reference for attribute mqiaTcpChannels.
	 * @return the mqiaTcpChannels attribute reference
	 */
	public ElementaryRangeReference getMqiaTcpChannelsReference() {
		return mqiaTcpChannels.getReference();
	}

	/**
	 * Getter for mqiaTcpChannels attribute.
	 * @return mqiaTcpChannels attribute
	 */
	public int getMqiaTcpChannels() {
		return mqiaTcpChannels.getValue();
	}

	/**
	 * Setter for mqiaTcpChannels attribute.
	 * @param mqiaTcpChannels the new value of mqiaTcpChannels
	 */
	public void setMqiaTcpChannels(int mqiaTcpChannels) {
		this.mqiaTcpChannels.setValue(mqiaTcpChannels);
	}
	/**
	 * Gets the reference for attribute mqiaTcpKeepAlive.
	 * @return the mqiaTcpKeepAlive attribute reference
	 */
	public ElementaryRangeReference getMqiaTcpKeepAliveReference() {
		return mqiaTcpKeepAlive.getReference();
	}

	/**
	 * Getter for mqiaTcpKeepAlive attribute.
	 * @return mqiaTcpKeepAlive attribute
	 */
	public int getMqiaTcpKeepAlive() {
		return mqiaTcpKeepAlive.getValue();
	}

	/**
	 * Setter for mqiaTcpKeepAlive attribute.
	 * @param mqiaTcpKeepAlive the new value of mqiaTcpKeepAlive
	 */
	public void setMqiaTcpKeepAlive(int mqiaTcpKeepAlive) {
		this.mqiaTcpKeepAlive.setValue(mqiaTcpKeepAlive);
	}
	/**
	 * Gets the reference for attribute mqiaTcpStackType.
	 * @return the mqiaTcpStackType attribute reference
	 */
	public ElementaryRangeReference getMqiaTcpStackTypeReference() {
		return mqiaTcpStackType.getReference();
	}

	/**
	 * Getter for mqiaTcpStackType attribute.
	 * @return mqiaTcpStackType attribute
	 */
	public int getMqiaTcpStackType() {
		return mqiaTcpStackType.getValue();
	}

	/**
	 * Setter for mqiaTcpStackType attribute.
	 * @param mqiaTcpStackType the new value of mqiaTcpStackType
	 */
	public void setMqiaTcpStackType(int mqiaTcpStackType) {
		this.mqiaTcpStackType.setValue(mqiaTcpStackType);
	}
	/**
	 * Gets the reference for attribute mqiaTimeSinceReset.
	 * @return the mqiaTimeSinceReset attribute reference
	 */
	public ElementaryRangeReference getMqiaTimeSinceResetReference() {
		return mqiaTimeSinceReset.getReference();
	}

	/**
	 * Getter for mqiaTimeSinceReset attribute.
	 * @return mqiaTimeSinceReset attribute
	 */
	public int getMqiaTimeSinceReset() {
		return mqiaTimeSinceReset.getValue();
	}

	/**
	 * Setter for mqiaTimeSinceReset attribute.
	 * @param mqiaTimeSinceReset the new value of mqiaTimeSinceReset
	 */
	public void setMqiaTimeSinceReset(int mqiaTimeSinceReset) {
		this.mqiaTimeSinceReset.setValue(mqiaTimeSinceReset);
	}
	/**
	 * Gets the reference for attribute mqiaTolerateUnprotected.
	 * @return the mqiaTolerateUnprotected attribute reference
	 */
	public ElementaryRangeReference getMqiaTolerateUnprotectedReference() {
		return mqiaTolerateUnprotected.getReference();
	}

	/**
	 * Getter for mqiaTolerateUnprotected attribute.
	 * @return mqiaTolerateUnprotected attribute
	 */
	public int getMqiaTolerateUnprotected() {
		return mqiaTolerateUnprotected.getValue();
	}

	/**
	 * Setter for mqiaTolerateUnprotected attribute.
	 * @param mqiaTolerateUnprotected the new value of mqiaTolerateUnprotected
	 */
	public void setMqiaTolerateUnprotected(int mqiaTolerateUnprotected) {
		this.mqiaTolerateUnprotected.setValue(mqiaTolerateUnprotected);
	}
	/**
	 * Gets the reference for attribute mqiaTopicDefPersistence.
	 * @return the mqiaTopicDefPersistence attribute reference
	 */
	public ElementaryRangeReference getMqiaTopicDefPersistenceReference() {
		return mqiaTopicDefPersistence.getReference();
	}

	/**
	 * Getter for mqiaTopicDefPersistence attribute.
	 * @return mqiaTopicDefPersistence attribute
	 */
	public int getMqiaTopicDefPersistence() {
		return mqiaTopicDefPersistence.getValue();
	}

	/**
	 * Setter for mqiaTopicDefPersistence attribute.
	 * @param mqiaTopicDefPersistence the new value of mqiaTopicDefPersistence
	 */
	public void setMqiaTopicDefPersistence(int mqiaTopicDefPersistence) {
		this.mqiaTopicDefPersistence.setValue(mqiaTopicDefPersistence);
	}
	/**
	 * Gets the reference for attribute mqiaTopicNodeCount.
	 * @return the mqiaTopicNodeCount attribute reference
	 */
	public ElementaryRangeReference getMqiaTopicNodeCountReference() {
		return mqiaTopicNodeCount.getReference();
	}

	/**
	 * Getter for mqiaTopicNodeCount attribute.
	 * @return mqiaTopicNodeCount attribute
	 */
	public int getMqiaTopicNodeCount() {
		return mqiaTopicNodeCount.getValue();
	}

	/**
	 * Setter for mqiaTopicNodeCount attribute.
	 * @param mqiaTopicNodeCount the new value of mqiaTopicNodeCount
	 */
	public void setMqiaTopicNodeCount(int mqiaTopicNodeCount) {
		this.mqiaTopicNodeCount.setValue(mqiaTopicNodeCount);
	}
	/**
	 * Gets the reference for attribute mqiaTopicType.
	 * @return the mqiaTopicType attribute reference
	 */
	public ElementaryRangeReference getMqiaTopicTypeReference() {
		return mqiaTopicType.getReference();
	}

	/**
	 * Getter for mqiaTopicType attribute.
	 * @return mqiaTopicType attribute
	 */
	public int getMqiaTopicType() {
		return mqiaTopicType.getValue();
	}

	/**
	 * Setter for mqiaTopicType attribute.
	 * @param mqiaTopicType the new value of mqiaTopicType
	 */
	public void setMqiaTopicType(int mqiaTopicType) {
		this.mqiaTopicType.setValue(mqiaTopicType);
	}
	/**
	 * Gets the reference for attribute mqiaTraceRouteRecording.
	 * @return the mqiaTraceRouteRecording attribute reference
	 */
	public ElementaryRangeReference getMqiaTraceRouteRecordingReference() {
		return mqiaTraceRouteRecording.getReference();
	}

	/**
	 * Getter for mqiaTraceRouteRecording attribute.
	 * @return mqiaTraceRouteRecording attribute
	 */
	public int getMqiaTraceRouteRecording() {
		return mqiaTraceRouteRecording.getValue();
	}

	/**
	 * Setter for mqiaTraceRouteRecording attribute.
	 * @param mqiaTraceRouteRecording the new value of mqiaTraceRouteRecording
	 */
	public void setMqiaTraceRouteRecording(int mqiaTraceRouteRecording) {
		this.mqiaTraceRouteRecording.setValue(mqiaTraceRouteRecording);
	}
	/**
	 * Gets the reference for attribute mqiaTreeLifeTime.
	 * @return the mqiaTreeLifeTime attribute reference
	 */
	public ElementaryRangeReference getMqiaTreeLifeTimeReference() {
		return mqiaTreeLifeTime.getReference();
	}

	/**
	 * Getter for mqiaTreeLifeTime attribute.
	 * @return mqiaTreeLifeTime attribute
	 */
	public int getMqiaTreeLifeTime() {
		return mqiaTreeLifeTime.getValue();
	}

	/**
	 * Setter for mqiaTreeLifeTime attribute.
	 * @param mqiaTreeLifeTime the new value of mqiaTreeLifeTime
	 */
	public void setMqiaTreeLifeTime(int mqiaTreeLifeTime) {
		this.mqiaTreeLifeTime.setValue(mqiaTreeLifeTime);
	}
	/**
	 * Gets the reference for attribute mqiaTriggerControl.
	 * @return the mqiaTriggerControl attribute reference
	 */
	public ElementaryRangeReference getMqiaTriggerControlReference() {
		return mqiaTriggerControl.getReference();
	}

	/**
	 * Getter for mqiaTriggerControl attribute.
	 * @return mqiaTriggerControl attribute
	 */
	public int getMqiaTriggerControl() {
		return mqiaTriggerControl.getValue();
	}

	/**
	 * Setter for mqiaTriggerControl attribute.
	 * @param mqiaTriggerControl the new value of mqiaTriggerControl
	 */
	public void setMqiaTriggerControl(int mqiaTriggerControl) {
		this.mqiaTriggerControl.setValue(mqiaTriggerControl);
	}
	/**
	 * Gets the reference for attribute mqiaTriggerDepth.
	 * @return the mqiaTriggerDepth attribute reference
	 */
	public ElementaryRangeReference getMqiaTriggerDepthReference() {
		return mqiaTriggerDepth.getReference();
	}

	/**
	 * Getter for mqiaTriggerDepth attribute.
	 * @return mqiaTriggerDepth attribute
	 */
	public int getMqiaTriggerDepth() {
		return mqiaTriggerDepth.getValue();
	}

	/**
	 * Setter for mqiaTriggerDepth attribute.
	 * @param mqiaTriggerDepth the new value of mqiaTriggerDepth
	 */
	public void setMqiaTriggerDepth(int mqiaTriggerDepth) {
		this.mqiaTriggerDepth.setValue(mqiaTriggerDepth);
	}
	/**
	 * Gets the reference for attribute mqiaTriggerInterval.
	 * @return the mqiaTriggerInterval attribute reference
	 */
	public ElementaryRangeReference getMqiaTriggerIntervalReference() {
		return mqiaTriggerInterval.getReference();
	}

	/**
	 * Getter for mqiaTriggerInterval attribute.
	 * @return mqiaTriggerInterval attribute
	 */
	public int getMqiaTriggerInterval() {
		return mqiaTriggerInterval.getValue();
	}

	/**
	 * Setter for mqiaTriggerInterval attribute.
	 * @param mqiaTriggerInterval the new value of mqiaTriggerInterval
	 */
	public void setMqiaTriggerInterval(int mqiaTriggerInterval) {
		this.mqiaTriggerInterval.setValue(mqiaTriggerInterval);
	}
	/**
	 * Gets the reference for attribute mqiaTriggerMsgPriority.
	 * @return the mqiaTriggerMsgPriority attribute reference
	 */
	public ElementaryRangeReference getMqiaTriggerMsgPriorityReference() {
		return mqiaTriggerMsgPriority.getReference();
	}

	/**
	 * Getter for mqiaTriggerMsgPriority attribute.
	 * @return mqiaTriggerMsgPriority attribute
	 */
	public int getMqiaTriggerMsgPriority() {
		return mqiaTriggerMsgPriority.getValue();
	}

	/**
	 * Setter for mqiaTriggerMsgPriority attribute.
	 * @param mqiaTriggerMsgPriority the new value of mqiaTriggerMsgPriority
	 */
	public void setMqiaTriggerMsgPriority(int mqiaTriggerMsgPriority) {
		this.mqiaTriggerMsgPriority.setValue(mqiaTriggerMsgPriority);
	}
	/**
	 * Gets the reference for attribute mqiaTriggerRestart.
	 * @return the mqiaTriggerRestart attribute reference
	 */
	public ElementaryRangeReference getMqiaTriggerRestartReference() {
		return mqiaTriggerRestart.getReference();
	}

	/**
	 * Getter for mqiaTriggerRestart attribute.
	 * @return mqiaTriggerRestart attribute
	 */
	public int getMqiaTriggerRestart() {
		return mqiaTriggerRestart.getValue();
	}

	/**
	 * Setter for mqiaTriggerRestart attribute.
	 * @param mqiaTriggerRestart the new value of mqiaTriggerRestart
	 */
	public void setMqiaTriggerRestart(int mqiaTriggerRestart) {
		this.mqiaTriggerRestart.setValue(mqiaTriggerRestart);
	}
	/**
	 * Gets the reference for attribute mqiaTriggerType.
	 * @return the mqiaTriggerType attribute reference
	 */
	public ElementaryRangeReference getMqiaTriggerTypeReference() {
		return mqiaTriggerType.getReference();
	}

	/**
	 * Getter for mqiaTriggerType attribute.
	 * @return mqiaTriggerType attribute
	 */
	public int getMqiaTriggerType() {
		return mqiaTriggerType.getValue();
	}

	/**
	 * Setter for mqiaTriggerType attribute.
	 * @param mqiaTriggerType the new value of mqiaTriggerType
	 */
	public void setMqiaTriggerType(int mqiaTriggerType) {
		this.mqiaTriggerType.setValue(mqiaTriggerType);
	}
	/**
	 * Gets the reference for attribute mqiaUrDisp.
	 * @return the mqiaUrDisp attribute reference
	 */
	public ElementaryRangeReference getMqiaUrDispReference() {
		return mqiaUrDisp.getReference();
	}

	/**
	 * Getter for mqiaUrDisp attribute.
	 * @return mqiaUrDisp attribute
	 */
	public int getMqiaUrDisp() {
		return mqiaUrDisp.getValue();
	}

	/**
	 * Setter for mqiaUrDisp attribute.
	 * @param mqiaUrDisp the new value of mqiaUrDisp
	 */
	public void setMqiaUrDisp(int mqiaUrDisp) {
		this.mqiaUrDisp.setValue(mqiaUrDisp);
	}
	/**
	 * Gets the reference for attribute mqiaUsage.
	 * @return the mqiaUsage attribute reference
	 */
	public ElementaryRangeReference getMqiaUsageReference() {
		return mqiaUsage.getReference();
	}

	/**
	 * Getter for mqiaUsage attribute.
	 * @return mqiaUsage attribute
	 */
	public int getMqiaUsage() {
		return mqiaUsage.getValue();
	}

	/**
	 * Setter for mqiaUsage attribute.
	 * @param mqiaUsage the new value of mqiaUsage
	 */
	public void setMqiaUsage(int mqiaUsage) {
		this.mqiaUsage.setValue(mqiaUsage);
	}
	/**
	 * Gets the reference for attribute mqiaUserList.
	 * @return the mqiaUserList attribute reference
	 */
	public ElementaryRangeReference getMqiaUserListReference() {
		return mqiaUserList.getReference();
	}

	/**
	 * Getter for mqiaUserList attribute.
	 * @return mqiaUserList attribute
	 */
	public int getMqiaUserList() {
		return mqiaUserList.getValue();
	}

	/**
	 * Setter for mqiaUserList attribute.
	 * @param mqiaUserList the new value of mqiaUserList
	 */
	public void setMqiaUserList(int mqiaUserList) {
		this.mqiaUserList.setValue(mqiaUserList);
	}
	/**
	 * Gets the reference for attribute mqiaUseDeadLetterQ.
	 * @return the mqiaUseDeadLetterQ attribute reference
	 */
	public ElementaryRangeReference getMqiaUseDeadLetterQReference() {
		return mqiaUseDeadLetterQ.getReference();
	}

	/**
	 * Getter for mqiaUseDeadLetterQ attribute.
	 * @return mqiaUseDeadLetterQ attribute
	 */
	public int getMqiaUseDeadLetterQ() {
		return mqiaUseDeadLetterQ.getValue();
	}

	/**
	 * Setter for mqiaUseDeadLetterQ attribute.
	 * @param mqiaUseDeadLetterQ the new value of mqiaUseDeadLetterQ
	 */
	public void setMqiaUseDeadLetterQ(int mqiaUseDeadLetterQ) {
		this.mqiaUseDeadLetterQ.setValue(mqiaUseDeadLetterQ);
	}
	/**
	 * Gets the reference for attribute mqiaWildcardOperation.
	 * @return the mqiaWildcardOperation attribute reference
	 */
	public ElementaryRangeReference getMqiaWildcardOperationReference() {
		return mqiaWildcardOperation.getReference();
	}

	/**
	 * Getter for mqiaWildcardOperation attribute.
	 * @return mqiaWildcardOperation attribute
	 */
	public int getMqiaWildcardOperation() {
		return mqiaWildcardOperation.getValue();
	}

	/**
	 * Setter for mqiaWildcardOperation attribute.
	 * @param mqiaWildcardOperation the new value of mqiaWildcardOperation
	 */
	public void setMqiaWildcardOperation(int mqiaWildcardOperation) {
		this.mqiaWildcardOperation.setValue(mqiaWildcardOperation);
	}
	/**
	 * Gets the reference for attribute mqiaXrCapability.
	 * @return the mqiaXrCapability attribute reference
	 */
	public ElementaryRangeReference getMqiaXrCapabilityReference() {
		return mqiaXrCapability.getReference();
	}

	/**
	 * Getter for mqiaXrCapability attribute.
	 * @return mqiaXrCapability attribute
	 */
	public int getMqiaXrCapability() {
		return mqiaXrCapability.getValue();
	}

	/**
	 * Setter for mqiaXrCapability attribute.
	 * @param mqiaXrCapability the new value of mqiaXrCapability
	 */
	public void setMqiaXrCapability(int mqiaXrCapability) {
		this.mqiaXrCapability.setValue(mqiaXrCapability);
	}
	/**
	 * Gets the reference for attribute mqiavNotApplicable.
	 * @return the mqiavNotApplicable attribute reference
	 */
	public ElementaryRangeReference getMqiavNotApplicableReference() {
		return mqiavNotApplicable.getReference();
	}

	/**
	 * Getter for mqiavNotApplicable attribute.
	 * @return mqiavNotApplicable attribute
	 */
	public int getMqiavNotApplicable() {
		return mqiavNotApplicable.getValue();
	}

	/**
	 * Setter for mqiavNotApplicable attribute.
	 * @param mqiavNotApplicable the new value of mqiavNotApplicable
	 */
	public void setMqiavNotApplicable(int mqiavNotApplicable) {
		this.mqiavNotApplicable.setValue(mqiavNotApplicable);
	}
	/**
	 * Gets the reference for attribute mqiavUndefined.
	 * @return the mqiavUndefined attribute reference
	 */
	public ElementaryRangeReference getMqiavUndefinedReference() {
		return mqiavUndefined.getReference();
	}

	/**
	 * Getter for mqiavUndefined attribute.
	 * @return mqiavUndefined attribute
	 */
	public int getMqiavUndefined() {
		return mqiavUndefined.getValue();
	}

	/**
	 * Setter for mqiavUndefined attribute.
	 * @param mqiavUndefined the new value of mqiavUndefined
	 */
	public void setMqiavUndefined(int mqiavUndefined) {
		this.mqiavUndefined.setValue(mqiavUndefined);
	}
	/**
	 * Gets the reference for attribute mqmcbDisabled.
	 * @return the mqmcbDisabled attribute reference
	 */
	public ElementaryRangeReference getMqmcbDisabledReference() {
		return mqmcbDisabled.getReference();
	}

	/**
	 * Getter for mqmcbDisabled attribute.
	 * @return mqmcbDisabled attribute
	 */
	public int getMqmcbDisabled() {
		return mqmcbDisabled.getValue();
	}

	/**
	 * Setter for mqmcbDisabled attribute.
	 * @param mqmcbDisabled the new value of mqmcbDisabled
	 */
	public void setMqmcbDisabled(int mqmcbDisabled) {
		this.mqmcbDisabled.setValue(mqmcbDisabled);
	}
	/**
	 * Gets the reference for attribute mqmcbEnabled.
	 * @return the mqmcbEnabled attribute reference
	 */
	public ElementaryRangeReference getMqmcbEnabledReference() {
		return mqmcbEnabled.getReference();
	}

	/**
	 * Getter for mqmcbEnabled attribute.
	 * @return mqmcbEnabled attribute
	 */
	public int getMqmcbEnabled() {
		return mqmcbEnabled.getValue();
	}

	/**
	 * Setter for mqmcbEnabled attribute.
	 * @param mqmcbEnabled the new value of mqmcbEnabled
	 */
	public void setMqmcbEnabled(int mqmcbEnabled) {
		this.mqmcbEnabled.setValue(mqmcbEnabled);
	}
	/**
	 * Gets the reference for attribute mqkeyReuseDisabled.
	 * @return the mqkeyReuseDisabled attribute reference
	 */
	public ElementaryRangeReference getMqkeyReuseDisabledReference() {
		return mqkeyReuseDisabled.getReference();
	}

	/**
	 * Getter for mqkeyReuseDisabled attribute.
	 * @return mqkeyReuseDisabled attribute
	 */
	public int getMqkeyReuseDisabled() {
		return mqkeyReuseDisabled.getValue();
	}

	/**
	 * Setter for mqkeyReuseDisabled attribute.
	 * @param mqkeyReuseDisabled the new value of mqkeyReuseDisabled
	 */
	public void setMqkeyReuseDisabled(int mqkeyReuseDisabled) {
		this.mqkeyReuseDisabled.setValue(mqkeyReuseDisabled);
	}
	/**
	 * Gets the reference for attribute mqkeyReuseUnlimited.
	 * @return the mqkeyReuseUnlimited attribute reference
	 */
	public ElementaryRangeReference getMqkeyReuseUnlimitedReference() {
		return mqkeyReuseUnlimited.getReference();
	}

	/**
	 * Getter for mqkeyReuseUnlimited attribute.
	 * @return mqkeyReuseUnlimited attribute
	 */
	public int getMqkeyReuseUnlimited() {
		return mqkeyReuseUnlimited.getValue();
	}

	/**
	 * Setter for mqkeyReuseUnlimited attribute.
	 * @param mqkeyReuseUnlimited the new value of mqkeyReuseUnlimited
	 */
	public void setMqkeyReuseUnlimited(int mqkeyReuseUnlimited) {
		this.mqkeyReuseUnlimited.setValue(mqkeyReuseUnlimited);
	}
	/**
	 * Gets the reference for attribute mqgaFirst.
	 * @return the mqgaFirst attribute reference
	 */
	public ElementaryRangeReference getMqgaFirstReference() {
		return mqgaFirst.getReference();
	}

	/**
	 * Getter for mqgaFirst attribute.
	 * @return mqgaFirst attribute
	 */
	public int getMqgaFirst() {
		return mqgaFirst.getValue();
	}

	/**
	 * Setter for mqgaFirst attribute.
	 * @param mqgaFirst the new value of mqgaFirst
	 */
	public void setMqgaFirst(int mqgaFirst) {
		this.mqgaFirst.setValue(mqgaFirst);
	}
	/**
	 * Gets the reference for attribute mqgaLast.
	 * @return the mqgaLast attribute reference
	 */
	public ElementaryRangeReference getMqgaLastReference() {
		return mqgaLast.getReference();
	}

	/**
	 * Getter for mqgaLast attribute.
	 * @return mqgaLast attribute
	 */
	public int getMqgaLast() {
		return mqgaLast.getValue();
	}

	/**
	 * Setter for mqgaLast attribute.
	 * @param mqgaLast the new value of mqgaLast
	 */
	public void setMqgaLast(int mqgaLast) {
		this.mqgaLast.setValue(mqgaLast);
	}
}
