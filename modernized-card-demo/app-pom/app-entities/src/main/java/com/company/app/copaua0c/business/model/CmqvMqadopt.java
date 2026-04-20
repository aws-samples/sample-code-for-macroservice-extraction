package com.company.app.copaua0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity CmqvMqadopt.
<pre>
 * 
 * Legacy Documentation:<br>
 *   Blu Age Decomposition<br>
</pre>
 * 
 * <p>About 'mqadoptCheckNone' field, <br>
 *  ****************************************************************<br>
 *  *  Values Related to QueueManager Attributes<br>
 *  ****************************************************************<br>
 *  * Adopt New MCA Checks<br></p>
 * 
 * <p>About 'mqadoptCheckAll' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptCheckQMgrName' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptCheckNetAddr' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptCheckChannelName' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptTypeNo' field, <br>
 *  * Adopt New MCA Types<br></p>
 * 
 * <p>About 'mqadoptTypeAll' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptTypeSvr' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptTypeSdr' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptTypeRcvr' field, <br>
 * </p>
 * 
 * <p>About 'mqadoptTypeClusrcvr' field, <br>
 * </p>
 * 
 * <p>About 'mqautoStartNo' field, <br>
 *  * Autostart<br></p>
 * 
 * <p>About 'mqautoStartYes' field, <br>
 * </p>
 * 
 * <p>About 'mqchadDisabled' field, <br>
 *  * Channel Auto Definition<br></p>
 * 
 * <p>About 'mqchadEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqclwlUseqLocal' field, <br>
 *  * Cluster Workload<br></p>
 * 
 * <p>About 'mqclwlUseqAny' field, <br>
 * </p>
 * 
 * <p>About 'mqclwlUseqAsQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel1' field, <br>
 *  * Command Levels<br></p>
 * 
 * <p>About 'mqcmdlLevel101' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel110' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel114' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel120' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel200' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel201' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel210' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel211' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel220' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel221' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel230' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel320' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel420' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel500' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel510' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel520' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel530' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel531' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel600' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel700' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel701' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel710' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel711' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel750' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel800' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel801' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel802' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel900' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel901' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel902' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel903' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel904' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel905' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel910' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel911' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel912' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel913' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel914' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlLevel915' field, <br>
 * </p>
 * 
 * <p>About 'mqcmdlCurrentLevel' field, <br>
 * </p>
 * 
 * <p>About 'mqcsrvConvertNo' field, <br>
 *  * Command Server Options<br></p>
 * 
 * <p>About 'mqcsrvConvertYes' field, <br>
 * </p>
 * 
 * <p>About 'mqcsrvDlqNo' field, <br>
 * </p>
 * 
 * <p>About 'mqcsrvDlqYes' field, <br>
 * </p>
 * 
 * <p>About 'mqdnswlmNo' field, <br>
 *  * DNS WLM<br></p>
 * 
 * <p>About 'mqdnswlmYes' field, <br>
 * </p>
 * 
 * <p>About 'mqexpiOff' field, <br>
 *  * Expiration Scan Interval<br></p>
 * 
 * <p>About 'mqigqDisabled' field, <br>
 *  * Intra-Group Queuing<br></p>
 * 
 * <p>About 'mqigqEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqigqpaDefault' field, <br>
 *  * Intra-Group Queuing Put Authority<br></p>
 * 
 * <p>About 'mqigqpaContext' field, <br>
 * </p>
 * 
 * <p>About 'mqigqpaOnlyIgq' field, <br>
 * </p>
 * 
 * <p>About 'mqigqpaAlternateOrIgq' field, <br>
 * </p>
 * 
 * <p>About 'mqipaddrIpv4' field, <br>
 *  * IP Address Versions<br></p>
 * 
 * <p>About 'mqipaddrIpv6' field, <br>
 * </p>
 * 
 * <p>About 'mqmmbiUnlimited' field, <br>
 *  * Message Mark-Browse Interval<br></p>
 * 
 * <p>About 'mqmonNotAvailable' field, <br>
 *  * Monitoring Values<br></p>
 * 
 * <p>About 'mqmonNone' field, <br>
 * </p>
 * 
 * <p>About 'mqmonQMgr' field, <br>
 * </p>
 * 
 * <p>About 'mqmonOff' field, <br>
 * </p>
 * 
 * <p>About 'mqmonOn' field, <br>
 * </p>
 * 
 * <p>About 'mqmonDisabled' field, <br>
 * </p>
 * 
 * <p>About 'mqmonEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqmonLow' field, <br>
 * </p>
 * 
 * <p>About 'mqmonMedium' field, <br>
 * </p>
 * 
 * <p>About 'mqmonHigh' field, <br>
 * </p>
 * 
 * <p>About 'mqfunTypeUnknown' field, <br>
 *  * Application Function Types<br></p>
 * 
 * <p>About 'mqfunTypeJvm' field, <br>
 * </p>
 * 
 * <p>About 'mqfunTypeProgram' field, <br>
 * </p>
 * 
 * <p>About 'mqfunTypeProcedure' field, <br>
 * </p>
 * 
 * <p>About 'mqfunTypeUserdef' field, <br>
 * </p>
 * 
 * <p>About 'mqfunTypeCommand' field, <br>
 * </p>
 * 
 * <p>About 'mqactvDetailLow' field, <br>
 *  * Application Activity Trace Detail<br></p>
 * 
 * <p>About 'mqactvDetailMedium' field, <br>
 * </p>
 * 
 * <p>About 'mqactvDetailHigh' field, <br>
 * </p>
 * 
 * <p>About 'mqplMvs' field, <br>
 *  * Platforms<br></p>
 * 
 * <p>About 'mqplOs390' field, <br>
 * </p>
 * 
 * <p>About 'mqplZos' field, <br>
 * </p>
 * 
 * <p>About 'mqplOs2' field, <br>
 * </p>
 * 
 * <p>About 'mqplAix' field, <br>
 * </p>
 * 
 * <p>About 'mqplUnix' field, <br>
 * </p>
 * 
 * <p>About 'mqplOs400' field, <br>
 * </p>
 * 
 * <p>About 'mqplWindows' field, <br>
 * </p>
 * 
 * <p>About 'mqplWindowsNt' field, <br>
 * </p>
 * 
 * <p>About 'mqplVms' field, <br>
 * </p>
 * 
 * <p>About 'mqplNsk' field, <br>
 * </p>
 * 
 * <p>About 'mqplNss' field, <br>
 * </p>
 * 
 * <p>About 'mqplOpenTp1' field, <br>
 * </p>
 * 
 * <p>About 'mqplVm' field, <br>
 * </p>
 * 
 * <p>About 'mqplTpf' field, <br>
 * </p>
 * 
 * <p>About 'mqplVse' field, <br>
 * </p>
 * 
 * <p>About 'mqplAppliance' field, <br>
 * </p>
 * 
 * <p>About 'mqpropUnrestrictedLength' field, <br>
 *  * Maximum Properties Length<br></p>
 * 
 * <p>About 'mqpsmDisabled' field, <br>
 *  * Pub/Sub Mode<br></p>
 * 
 * <p>About 'mqpsmCompat' field, <br>
 * </p>
 * 
 * <p>About 'mqpsmEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqpsclusDisabled' field, <br>
 *  * Pub/Sub clusters<br></p>
 * 
 * <p>About 'mqpsclusEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqqmoptDisabled' field, <br>
 *  * Control Options<br></p>
 * 
 * <p>About 'mqqmoptEnabled' field, <br>
 * </p>
 * 
 * <p>About 'mqqmoptReply' field, <br>
 * </p>
 * 
 * <p>About 'mqrcvtimeMultiply' field, <br>
 *  * Receive Timeout Types<br></p>
 * 
 * <p>About 'mqrcvtimeAdd' field, <br>
 * </p>
 * 
 * <p>About 'mqrcvtimeEqual' field, <br>
 * </p>
 * 
 * <p>About 'mqrecordingDisabled' field, <br>
 *  * Recording Options<br></p>
 * 
 * <p>About 'mqrecordingQ' field, <br>
 * </p>
 * 
 * <p>About 'mqrecordingMsg' field, <br>
 * </p>
 * 
 * <p>About 'mqscycUpper' field, <br>
 *  * Security Case<br></p>
 * 
 * <p>About 'mqscycMixed' field, <br>
 * </p>
 * 
 * <p>About 'mqsqqmUse' field, <br>
 *  * Shared Queue Queue Manager Name<br></p>
 * 
 * <p>About 'mqsqqmIgnore' field, <br>
 * </p>
 * 
 * <p>About 'mqsslFipsNo' field, <br>
 *  * SSL FIPS Requirements<br></p>
 * 
 * <p>About 'mqsslFipsYes' field, <br>
 * </p>
 * 
 * <p>About 'mqspAvailable' field, <br>
 *  * Syncpoint Availability<br></p>
 * 
 * <p>About 'mqspNotAvailable' field, <br>
 * </p>
 * 
 * <p>About 'mqsvcControlQMgr' field, <br>
 *  * Service Controls<br></p>
 * 
 * <p>About 'mqsvcControlQMgrStart' field, <br>
 * </p>
 * 
 * <p>About 'mqsvcControlManual' field, <br>
 * </p>
 * 
 * <p>About 'mqsvcStatusStopped' field, <br>
 *  * Service Status<br></p>
 * 
 * <p>About 'mqsvcStatusStarting' field, <br>
 * </p>
 * 
 * <p>About 'mqsvcStatusRunning' field, <br>
 * </p>
 * 
 * <p>About 'mqsvcStatusStopping' field, <br>
 * </p>
 * 
 * <p>About 'mqsvcStatusRetrying' field, <br>
 * </p>
 * 
 * <p>About 'mqtcpkeepNo' field, <br>
 *  * TCP Keepalive<br></p>
 * 
 * <p>About 'mqtcpkeepYes' field, <br>
 * </p>
 * 
 * <p>About 'mqtcpstackSingle' field, <br>
 *  * TCP Stack Types<br></p>
 * 
 * <p>About 'mqtcpstackMultiple' field, <br>
 * </p>
 * 
 * <p>About 'mqtraxstrNo' field, <br>
 *  * Channel Initiator Trace Autostart<br></p>
 * 
 * <p>About 'mqtraxstrYes' field, <br>
 * </p>
 * 
 * <p>About 'mqcapNotSupported' field, <br>
 *  * Capability<br></p>
 * 
 * <p>About 'mqcapSupported' field, <br>
 * </p>
 * 
 * <p>About 'mqcapExpired' field, <br>
 * </p>
 * 
 * <p>About 'mqmedimgschedManual' field, <br>
 *  * Media Image Scheduling<br></p>
 * 
 * <p>About 'mqmedimgschedAuto' field, <br>
 * </p>
 * 
 * <p>About 'mqmedimgintvlOff' field, <br>
 *  * Automatic Media Image Interval<br></p>
 * 
 * <p>About 'mqmedimgloglnOff' field, <br>
 *  * Automatic Media Image Log Length<br></p>
 * 
 * <p>About 'mqimgrcovNo' field, <br>
 *  * Media Image Recoverability<br></p>
 * 
 * <p>About 'mqimgrcovYes' field, <br>
 * </p>
 * 
 * <p>About 'mqimgrcovAsQMgr' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class CmqvMqadopt extends RecordEntity {

	private final Group root = new Group(getData()); 
	
	/**
	 * ****************************************************************
	 * *  Values Related to QueueManager Attributes
	 * ****************************************************************
	 * * Adopt New MCA Checks
	 */
	private final Elementary mqadoptCheckNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqadoptCheckAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqadoptCheckQMgrName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqadoptCheckNetAddr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqadoptCheckChannelName = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	
	/**
	 * * Adopt New MCA Types
	 */
	private final Elementary mqadoptTypeNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqadoptTypeAll = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqadoptTypeSvr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqadoptTypeSdr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqadoptTypeRcvr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("8"));
	private final Elementary mqadoptTypeClusrcvr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("16"));
	
	/**
	 * * Autostart
	 */
	private final Elementary mqautoStartNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqautoStartYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Channel Auto Definition
	 */
	private final Elementary mqchadDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqchadEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Cluster Workload
	 */
	private final Elementary mqclwlUseqLocal = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqclwlUseqAny = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqclwlUseqAsQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	
	/**
	 * * Command Levels
	 */
	private final Elementary mqcmdlLevel1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("100"));
	private final Elementary mqcmdlLevel101 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("101"));
	private final Elementary mqcmdlLevel110 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("110"));
	private final Elementary mqcmdlLevel114 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("114"));
	private final Elementary mqcmdlLevel120 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("120"));
	private final Elementary mqcmdlLevel200 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("200"));
	private final Elementary mqcmdlLevel201 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("201"));
	private final Elementary mqcmdlLevel210 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("210"));
	private final Elementary mqcmdlLevel211 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("211"));
	private final Elementary mqcmdlLevel220 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("220"));
	private final Elementary mqcmdlLevel221 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("221"));
	private final Elementary mqcmdlLevel230 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("230"));
	private final Elementary mqcmdlLevel320 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("320"));
	private final Elementary mqcmdlLevel420 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("420"));
	private final Elementary mqcmdlLevel500 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("500"));
	private final Elementary mqcmdlLevel510 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("510"));
	private final Elementary mqcmdlLevel520 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("520"));
	private final Elementary mqcmdlLevel530 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("530"));
	private final Elementary mqcmdlLevel531 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("531"));
	private final Elementary mqcmdlLevel600 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("600"));
	private final Elementary mqcmdlLevel700 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("700"));
	private final Elementary mqcmdlLevel701 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("701"));
	private final Elementary mqcmdlLevel710 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("710"));
	private final Elementary mqcmdlLevel711 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("711"));
	private final Elementary mqcmdlLevel750 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("750"));
	private final Elementary mqcmdlLevel800 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("800"));
	private final Elementary mqcmdlLevel801 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("801"));
	private final Elementary mqcmdlLevel802 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("802"));
	private final Elementary mqcmdlLevel900 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("900"));
	private final Elementary mqcmdlLevel901 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("901"));
	private final Elementary mqcmdlLevel902 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("902"));
	private final Elementary mqcmdlLevel903 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("903"));
	private final Elementary mqcmdlLevel904 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("904"));
	private final Elementary mqcmdlLevel905 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("905"));
	private final Elementary mqcmdlLevel910 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("910"));
	private final Elementary mqcmdlLevel911 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("911"));
	private final Elementary mqcmdlLevel912 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("912"));
	private final Elementary mqcmdlLevel913 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("913"));
	private final Elementary mqcmdlLevel914 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("914"));
	private final Elementary mqcmdlLevel915 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("915"));
	private final Elementary mqcmdlCurrentLevel = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("915"));
	
	/**
	 * * Command Server Options
	 */
	private final Elementary mqcsrvConvertNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcsrvConvertYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcsrvDlqNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcsrvDlqYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * DNS WLM
	 */
	private final Elementary mqdnswlmNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqdnswlmYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Expiration Scan Interval
	 */
	private final Elementary mqexpiOff = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Intra-Group Queuing
	 */
	private final Elementary mqigqDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqigqEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Intra-Group Queuing Put Authority
	 */
	private final Elementary mqigqpaDefault = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqigqpaContext = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqigqpaOnlyIgq = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqigqpaAlternateOrIgq = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * IP Address Versions
	 */
	private final Elementary mqipaddrIpv4 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqipaddrIpv6 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Message Mark-Browse Interval
	 */
	private final Elementary mqmmbiUnlimited = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Monitoring Values
	 */
	private final Elementary mqmonNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqmonNone = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	private final Elementary mqmonQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-3"));
	private final Elementary mqmonOff = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmonOn = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmonDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmonEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqmonLow = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("17"));
	private final Elementary mqmonMedium = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("33"));
	private final Elementary mqmonHigh = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("65"));
	
	/**
	 * * Application Function Types
	 */
	private final Elementary mqfunTypeUnknown = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqfunTypeJvm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqfunTypeProgram = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqfunTypeProcedure = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqfunTypeUserdef = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqfunTypeCommand = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	
	/**
	 * * Application Activity Trace Detail
	 */
	private final Elementary mqactvDetailLow = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqactvDetailMedium = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqactvDetailHigh = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	
	/**
	 * * Platforms
	 */
	private final Elementary mqplMvs = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqplOs390 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqplZos = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqplOs2 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqplAix = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqplUnix = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqplOs400 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	private final Elementary mqplWindows = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("5"));
	private final Elementary mqplWindowsNt = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("11"));
	private final Elementary mqplVms = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("12"));
	private final Elementary mqplNsk = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("13"));
	private final Elementary mqplNss = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("13"));
	private final Elementary mqplOpenTp1 = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("15"));
	private final Elementary mqplVm = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("18"));
	private final Elementary mqplTpf = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("23"));
	private final Elementary mqplVse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("27"));
	private final Elementary mqplAppliance = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("28"));
	
	/**
	 * * Maximum Properties Length
	 */
	private final Elementary mqpropUnrestrictedLength = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("-1"));
	
	/**
	 * * Pub/Sub Mode
	 */
	private final Elementary mqpsmDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqpsmCompat = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqpsmEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Pub/Sub clusters
	 */
	private final Elementary mqpsclusDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqpsclusEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Control Options
	 */
	private final Elementary mqqmoptDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqqmoptEnabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqqmoptReply = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Receive Timeout Types
	 */
	private final Elementary mqrcvtimeMultiply = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqrcvtimeAdd = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqrcvtimeEqual = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Recording Options
	 */
	private final Elementary mqrecordingDisabled = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqrecordingQ = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqrecordingMsg = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Security Case
	 */
	private final Elementary mqscycUpper = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqscycMixed = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Shared Queue Queue Manager Name
	 */
	private final Elementary mqsqqmUse = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsqqmIgnore = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * SSL FIPS Requirements
	 */
	private final Elementary mqsslFipsNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsslFipsYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Syncpoint Availability
	 */
	private final Elementary mqspAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqspNotAvailable = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Service Controls
	 */
	private final Elementary mqsvcControlQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsvcControlQMgrStart = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsvcControlManual = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Service Status
	 */
	private final Elementary mqsvcStatusStopped = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqsvcStatusStarting = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqsvcStatusRunning = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	private final Elementary mqsvcStatusStopping = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("3"));
	private final Elementary mqsvcStatusRetrying = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("4"));
	
	/**
	 * * TCP Keepalive
	 */
	private final Elementary mqtcpkeepNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtcpkeepYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * TCP Stack Types
	 */
	private final Elementary mqtcpstackSingle = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtcpstackMultiple = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Channel Initiator Trace Autostart
	 */
	private final Elementary mqtraxstrNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqtraxstrYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Capability
	 */
	private final Elementary mqcapNotSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqcapSupported = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqcapExpired = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * * Media Image Scheduling
	 */
	private final Elementary mqmedimgschedManual = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqmedimgschedAuto = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	
	/**
	 * * Automatic Media Image Interval
	 */
	private final Elementary mqmedimgintvlOff = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Automatic Media Image Log Length
	 */
	private final Elementary mqmedimgloglnOff = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	
	/**
	 * * Media Image Recoverability
	 */
	private final Elementary mqimgrcovNo = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("0"));
	private final Elementary mqimgrcovYes = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("1"));
	private final Elementary mqimgrcovAsQMgr = new Elementary(root,new BinaryType(9, 0, "STD", false, false, true),Integer.valueOf("2"));
	
	/**
	 * Instantiate a new CmqvMqadopt with a default record.
	 * @param configuration the configuration
	 */
	public CmqvMqadopt(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new CmqvMqadopt bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public CmqvMqadopt(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute mqadoptCheckNone.
	 * @return the mqadoptCheckNone attribute reference
	 */
	public ElementaryRangeReference getMqadoptCheckNoneReference() {
		return mqadoptCheckNone.getReference();
	}

	/**
	 * Getter for mqadoptCheckNone attribute.
	 * @return mqadoptCheckNone attribute
	 */
	public int getMqadoptCheckNone() {
		return mqadoptCheckNone.getValue();
	}

	/**
	 * Setter for mqadoptCheckNone attribute.
	 * @param mqadoptCheckNone the new value of mqadoptCheckNone
	 */
	public void setMqadoptCheckNone(int mqadoptCheckNone) {
		this.mqadoptCheckNone.setValue(mqadoptCheckNone);
	}
	/**
	 * Gets the reference for attribute mqadoptCheckAll.
	 * @return the mqadoptCheckAll attribute reference
	 */
	public ElementaryRangeReference getMqadoptCheckAllReference() {
		return mqadoptCheckAll.getReference();
	}

	/**
	 * Getter for mqadoptCheckAll attribute.
	 * @return mqadoptCheckAll attribute
	 */
	public int getMqadoptCheckAll() {
		return mqadoptCheckAll.getValue();
	}

	/**
	 * Setter for mqadoptCheckAll attribute.
	 * @param mqadoptCheckAll the new value of mqadoptCheckAll
	 */
	public void setMqadoptCheckAll(int mqadoptCheckAll) {
		this.mqadoptCheckAll.setValue(mqadoptCheckAll);
	}
	/**
	 * Gets the reference for attribute mqadoptCheckQMgrName.
	 * @return the mqadoptCheckQMgrName attribute reference
	 */
	public ElementaryRangeReference getMqadoptCheckQMgrNameReference() {
		return mqadoptCheckQMgrName.getReference();
	}

	/**
	 * Getter for mqadoptCheckQMgrName attribute.
	 * @return mqadoptCheckQMgrName attribute
	 */
	public int getMqadoptCheckQMgrName() {
		return mqadoptCheckQMgrName.getValue();
	}

	/**
	 * Setter for mqadoptCheckQMgrName attribute.
	 * @param mqadoptCheckQMgrName the new value of mqadoptCheckQMgrName
	 */
	public void setMqadoptCheckQMgrName(int mqadoptCheckQMgrName) {
		this.mqadoptCheckQMgrName.setValue(mqadoptCheckQMgrName);
	}
	/**
	 * Gets the reference for attribute mqadoptCheckNetAddr.
	 * @return the mqadoptCheckNetAddr attribute reference
	 */
	public ElementaryRangeReference getMqadoptCheckNetAddrReference() {
		return mqadoptCheckNetAddr.getReference();
	}

	/**
	 * Getter for mqadoptCheckNetAddr attribute.
	 * @return mqadoptCheckNetAddr attribute
	 */
	public int getMqadoptCheckNetAddr() {
		return mqadoptCheckNetAddr.getValue();
	}

	/**
	 * Setter for mqadoptCheckNetAddr attribute.
	 * @param mqadoptCheckNetAddr the new value of mqadoptCheckNetAddr
	 */
	public void setMqadoptCheckNetAddr(int mqadoptCheckNetAddr) {
		this.mqadoptCheckNetAddr.setValue(mqadoptCheckNetAddr);
	}
	/**
	 * Gets the reference for attribute mqadoptCheckChannelName.
	 * @return the mqadoptCheckChannelName attribute reference
	 */
	public ElementaryRangeReference getMqadoptCheckChannelNameReference() {
		return mqadoptCheckChannelName.getReference();
	}

	/**
	 * Getter for mqadoptCheckChannelName attribute.
	 * @return mqadoptCheckChannelName attribute
	 */
	public int getMqadoptCheckChannelName() {
		return mqadoptCheckChannelName.getValue();
	}

	/**
	 * Setter for mqadoptCheckChannelName attribute.
	 * @param mqadoptCheckChannelName the new value of mqadoptCheckChannelName
	 */
	public void setMqadoptCheckChannelName(int mqadoptCheckChannelName) {
		this.mqadoptCheckChannelName.setValue(mqadoptCheckChannelName);
	}
	/**
	 * Gets the reference for attribute mqadoptTypeNo.
	 * @return the mqadoptTypeNo attribute reference
	 */
	public ElementaryRangeReference getMqadoptTypeNoReference() {
		return mqadoptTypeNo.getReference();
	}

	/**
	 * Getter for mqadoptTypeNo attribute.
	 * @return mqadoptTypeNo attribute
	 */
	public int getMqadoptTypeNo() {
		return mqadoptTypeNo.getValue();
	}

	/**
	 * Setter for mqadoptTypeNo attribute.
	 * @param mqadoptTypeNo the new value of mqadoptTypeNo
	 */
	public void setMqadoptTypeNo(int mqadoptTypeNo) {
		this.mqadoptTypeNo.setValue(mqadoptTypeNo);
	}
	/**
	 * Gets the reference for attribute mqadoptTypeAll.
	 * @return the mqadoptTypeAll attribute reference
	 */
	public ElementaryRangeReference getMqadoptTypeAllReference() {
		return mqadoptTypeAll.getReference();
	}

	/**
	 * Getter for mqadoptTypeAll attribute.
	 * @return mqadoptTypeAll attribute
	 */
	public int getMqadoptTypeAll() {
		return mqadoptTypeAll.getValue();
	}

	/**
	 * Setter for mqadoptTypeAll attribute.
	 * @param mqadoptTypeAll the new value of mqadoptTypeAll
	 */
	public void setMqadoptTypeAll(int mqadoptTypeAll) {
		this.mqadoptTypeAll.setValue(mqadoptTypeAll);
	}
	/**
	 * Gets the reference for attribute mqadoptTypeSvr.
	 * @return the mqadoptTypeSvr attribute reference
	 */
	public ElementaryRangeReference getMqadoptTypeSvrReference() {
		return mqadoptTypeSvr.getReference();
	}

	/**
	 * Getter for mqadoptTypeSvr attribute.
	 * @return mqadoptTypeSvr attribute
	 */
	public int getMqadoptTypeSvr() {
		return mqadoptTypeSvr.getValue();
	}

	/**
	 * Setter for mqadoptTypeSvr attribute.
	 * @param mqadoptTypeSvr the new value of mqadoptTypeSvr
	 */
	public void setMqadoptTypeSvr(int mqadoptTypeSvr) {
		this.mqadoptTypeSvr.setValue(mqadoptTypeSvr);
	}
	/**
	 * Gets the reference for attribute mqadoptTypeSdr.
	 * @return the mqadoptTypeSdr attribute reference
	 */
	public ElementaryRangeReference getMqadoptTypeSdrReference() {
		return mqadoptTypeSdr.getReference();
	}

	/**
	 * Getter for mqadoptTypeSdr attribute.
	 * @return mqadoptTypeSdr attribute
	 */
	public int getMqadoptTypeSdr() {
		return mqadoptTypeSdr.getValue();
	}

	/**
	 * Setter for mqadoptTypeSdr attribute.
	 * @param mqadoptTypeSdr the new value of mqadoptTypeSdr
	 */
	public void setMqadoptTypeSdr(int mqadoptTypeSdr) {
		this.mqadoptTypeSdr.setValue(mqadoptTypeSdr);
	}
	/**
	 * Gets the reference for attribute mqadoptTypeRcvr.
	 * @return the mqadoptTypeRcvr attribute reference
	 */
	public ElementaryRangeReference getMqadoptTypeRcvrReference() {
		return mqadoptTypeRcvr.getReference();
	}

	/**
	 * Getter for mqadoptTypeRcvr attribute.
	 * @return mqadoptTypeRcvr attribute
	 */
	public int getMqadoptTypeRcvr() {
		return mqadoptTypeRcvr.getValue();
	}

	/**
	 * Setter for mqadoptTypeRcvr attribute.
	 * @param mqadoptTypeRcvr the new value of mqadoptTypeRcvr
	 */
	public void setMqadoptTypeRcvr(int mqadoptTypeRcvr) {
		this.mqadoptTypeRcvr.setValue(mqadoptTypeRcvr);
	}
	/**
	 * Gets the reference for attribute mqadoptTypeClusrcvr.
	 * @return the mqadoptTypeClusrcvr attribute reference
	 */
	public ElementaryRangeReference getMqadoptTypeClusrcvrReference() {
		return mqadoptTypeClusrcvr.getReference();
	}

	/**
	 * Getter for mqadoptTypeClusrcvr attribute.
	 * @return mqadoptTypeClusrcvr attribute
	 */
	public int getMqadoptTypeClusrcvr() {
		return mqadoptTypeClusrcvr.getValue();
	}

	/**
	 * Setter for mqadoptTypeClusrcvr attribute.
	 * @param mqadoptTypeClusrcvr the new value of mqadoptTypeClusrcvr
	 */
	public void setMqadoptTypeClusrcvr(int mqadoptTypeClusrcvr) {
		this.mqadoptTypeClusrcvr.setValue(mqadoptTypeClusrcvr);
	}
	/**
	 * Gets the reference for attribute mqautoStartNo.
	 * @return the mqautoStartNo attribute reference
	 */
	public ElementaryRangeReference getMqautoStartNoReference() {
		return mqautoStartNo.getReference();
	}

	/**
	 * Getter for mqautoStartNo attribute.
	 * @return mqautoStartNo attribute
	 */
	public int getMqautoStartNo() {
		return mqautoStartNo.getValue();
	}

	/**
	 * Setter for mqautoStartNo attribute.
	 * @param mqautoStartNo the new value of mqautoStartNo
	 */
	public void setMqautoStartNo(int mqautoStartNo) {
		this.mqautoStartNo.setValue(mqautoStartNo);
	}
	/**
	 * Gets the reference for attribute mqautoStartYes.
	 * @return the mqautoStartYes attribute reference
	 */
	public ElementaryRangeReference getMqautoStartYesReference() {
		return mqautoStartYes.getReference();
	}

	/**
	 * Getter for mqautoStartYes attribute.
	 * @return mqautoStartYes attribute
	 */
	public int getMqautoStartYes() {
		return mqautoStartYes.getValue();
	}

	/**
	 * Setter for mqautoStartYes attribute.
	 * @param mqautoStartYes the new value of mqautoStartYes
	 */
	public void setMqautoStartYes(int mqautoStartYes) {
		this.mqautoStartYes.setValue(mqautoStartYes);
	}
	/**
	 * Gets the reference for attribute mqchadDisabled.
	 * @return the mqchadDisabled attribute reference
	 */
	public ElementaryRangeReference getMqchadDisabledReference() {
		return mqchadDisabled.getReference();
	}

	/**
	 * Getter for mqchadDisabled attribute.
	 * @return mqchadDisabled attribute
	 */
	public int getMqchadDisabled() {
		return mqchadDisabled.getValue();
	}

	/**
	 * Setter for mqchadDisabled attribute.
	 * @param mqchadDisabled the new value of mqchadDisabled
	 */
	public void setMqchadDisabled(int mqchadDisabled) {
		this.mqchadDisabled.setValue(mqchadDisabled);
	}
	/**
	 * Gets the reference for attribute mqchadEnabled.
	 * @return the mqchadEnabled attribute reference
	 */
	public ElementaryRangeReference getMqchadEnabledReference() {
		return mqchadEnabled.getReference();
	}

	/**
	 * Getter for mqchadEnabled attribute.
	 * @return mqchadEnabled attribute
	 */
	public int getMqchadEnabled() {
		return mqchadEnabled.getValue();
	}

	/**
	 * Setter for mqchadEnabled attribute.
	 * @param mqchadEnabled the new value of mqchadEnabled
	 */
	public void setMqchadEnabled(int mqchadEnabled) {
		this.mqchadEnabled.setValue(mqchadEnabled);
	}
	/**
	 * Gets the reference for attribute mqclwlUseqLocal.
	 * @return the mqclwlUseqLocal attribute reference
	 */
	public ElementaryRangeReference getMqclwlUseqLocalReference() {
		return mqclwlUseqLocal.getReference();
	}

	/**
	 * Getter for mqclwlUseqLocal attribute.
	 * @return mqclwlUseqLocal attribute
	 */
	public int getMqclwlUseqLocal() {
		return mqclwlUseqLocal.getValue();
	}

	/**
	 * Setter for mqclwlUseqLocal attribute.
	 * @param mqclwlUseqLocal the new value of mqclwlUseqLocal
	 */
	public void setMqclwlUseqLocal(int mqclwlUseqLocal) {
		this.mqclwlUseqLocal.setValue(mqclwlUseqLocal);
	}
	/**
	 * Gets the reference for attribute mqclwlUseqAny.
	 * @return the mqclwlUseqAny attribute reference
	 */
	public ElementaryRangeReference getMqclwlUseqAnyReference() {
		return mqclwlUseqAny.getReference();
	}

	/**
	 * Getter for mqclwlUseqAny attribute.
	 * @return mqclwlUseqAny attribute
	 */
	public int getMqclwlUseqAny() {
		return mqclwlUseqAny.getValue();
	}

	/**
	 * Setter for mqclwlUseqAny attribute.
	 * @param mqclwlUseqAny the new value of mqclwlUseqAny
	 */
	public void setMqclwlUseqAny(int mqclwlUseqAny) {
		this.mqclwlUseqAny.setValue(mqclwlUseqAny);
	}
	/**
	 * Gets the reference for attribute mqclwlUseqAsQMgr.
	 * @return the mqclwlUseqAsQMgr attribute reference
	 */
	public ElementaryRangeReference getMqclwlUseqAsQMgrReference() {
		return mqclwlUseqAsQMgr.getReference();
	}

	/**
	 * Getter for mqclwlUseqAsQMgr attribute.
	 * @return mqclwlUseqAsQMgr attribute
	 */
	public int getMqclwlUseqAsQMgr() {
		return mqclwlUseqAsQMgr.getValue();
	}

	/**
	 * Setter for mqclwlUseqAsQMgr attribute.
	 * @param mqclwlUseqAsQMgr the new value of mqclwlUseqAsQMgr
	 */
	public void setMqclwlUseqAsQMgr(int mqclwlUseqAsQMgr) {
		this.mqclwlUseqAsQMgr.setValue(mqclwlUseqAsQMgr);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel1.
	 * @return the mqcmdlLevel1 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel1Reference() {
		return mqcmdlLevel1.getReference();
	}

	/**
	 * Getter for mqcmdlLevel1 attribute.
	 * @return mqcmdlLevel1 attribute
	 */
	public int getMqcmdlLevel1() {
		return mqcmdlLevel1.getValue();
	}

	/**
	 * Setter for mqcmdlLevel1 attribute.
	 * @param mqcmdlLevel1 the new value of mqcmdlLevel1
	 */
	public void setMqcmdlLevel1(int mqcmdlLevel1) {
		this.mqcmdlLevel1.setValue(mqcmdlLevel1);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel101.
	 * @return the mqcmdlLevel101 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel101Reference() {
		return mqcmdlLevel101.getReference();
	}

	/**
	 * Getter for mqcmdlLevel101 attribute.
	 * @return mqcmdlLevel101 attribute
	 */
	public int getMqcmdlLevel101() {
		return mqcmdlLevel101.getValue();
	}

	/**
	 * Setter for mqcmdlLevel101 attribute.
	 * @param mqcmdlLevel101 the new value of mqcmdlLevel101
	 */
	public void setMqcmdlLevel101(int mqcmdlLevel101) {
		this.mqcmdlLevel101.setValue(mqcmdlLevel101);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel110.
	 * @return the mqcmdlLevel110 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel110Reference() {
		return mqcmdlLevel110.getReference();
	}

	/**
	 * Getter for mqcmdlLevel110 attribute.
	 * @return mqcmdlLevel110 attribute
	 */
	public int getMqcmdlLevel110() {
		return mqcmdlLevel110.getValue();
	}

	/**
	 * Setter for mqcmdlLevel110 attribute.
	 * @param mqcmdlLevel110 the new value of mqcmdlLevel110
	 */
	public void setMqcmdlLevel110(int mqcmdlLevel110) {
		this.mqcmdlLevel110.setValue(mqcmdlLevel110);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel114.
	 * @return the mqcmdlLevel114 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel114Reference() {
		return mqcmdlLevel114.getReference();
	}

	/**
	 * Getter for mqcmdlLevel114 attribute.
	 * @return mqcmdlLevel114 attribute
	 */
	public int getMqcmdlLevel114() {
		return mqcmdlLevel114.getValue();
	}

	/**
	 * Setter for mqcmdlLevel114 attribute.
	 * @param mqcmdlLevel114 the new value of mqcmdlLevel114
	 */
	public void setMqcmdlLevel114(int mqcmdlLevel114) {
		this.mqcmdlLevel114.setValue(mqcmdlLevel114);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel120.
	 * @return the mqcmdlLevel120 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel120Reference() {
		return mqcmdlLevel120.getReference();
	}

	/**
	 * Getter for mqcmdlLevel120 attribute.
	 * @return mqcmdlLevel120 attribute
	 */
	public int getMqcmdlLevel120() {
		return mqcmdlLevel120.getValue();
	}

	/**
	 * Setter for mqcmdlLevel120 attribute.
	 * @param mqcmdlLevel120 the new value of mqcmdlLevel120
	 */
	public void setMqcmdlLevel120(int mqcmdlLevel120) {
		this.mqcmdlLevel120.setValue(mqcmdlLevel120);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel200.
	 * @return the mqcmdlLevel200 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel200Reference() {
		return mqcmdlLevel200.getReference();
	}

	/**
	 * Getter for mqcmdlLevel200 attribute.
	 * @return mqcmdlLevel200 attribute
	 */
	public int getMqcmdlLevel200() {
		return mqcmdlLevel200.getValue();
	}

	/**
	 * Setter for mqcmdlLevel200 attribute.
	 * @param mqcmdlLevel200 the new value of mqcmdlLevel200
	 */
	public void setMqcmdlLevel200(int mqcmdlLevel200) {
		this.mqcmdlLevel200.setValue(mqcmdlLevel200);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel201.
	 * @return the mqcmdlLevel201 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel201Reference() {
		return mqcmdlLevel201.getReference();
	}

	/**
	 * Getter for mqcmdlLevel201 attribute.
	 * @return mqcmdlLevel201 attribute
	 */
	public int getMqcmdlLevel201() {
		return mqcmdlLevel201.getValue();
	}

	/**
	 * Setter for mqcmdlLevel201 attribute.
	 * @param mqcmdlLevel201 the new value of mqcmdlLevel201
	 */
	public void setMqcmdlLevel201(int mqcmdlLevel201) {
		this.mqcmdlLevel201.setValue(mqcmdlLevel201);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel210.
	 * @return the mqcmdlLevel210 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel210Reference() {
		return mqcmdlLevel210.getReference();
	}

	/**
	 * Getter for mqcmdlLevel210 attribute.
	 * @return mqcmdlLevel210 attribute
	 */
	public int getMqcmdlLevel210() {
		return mqcmdlLevel210.getValue();
	}

	/**
	 * Setter for mqcmdlLevel210 attribute.
	 * @param mqcmdlLevel210 the new value of mqcmdlLevel210
	 */
	public void setMqcmdlLevel210(int mqcmdlLevel210) {
		this.mqcmdlLevel210.setValue(mqcmdlLevel210);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel211.
	 * @return the mqcmdlLevel211 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel211Reference() {
		return mqcmdlLevel211.getReference();
	}

	/**
	 * Getter for mqcmdlLevel211 attribute.
	 * @return mqcmdlLevel211 attribute
	 */
	public int getMqcmdlLevel211() {
		return mqcmdlLevel211.getValue();
	}

	/**
	 * Setter for mqcmdlLevel211 attribute.
	 * @param mqcmdlLevel211 the new value of mqcmdlLevel211
	 */
	public void setMqcmdlLevel211(int mqcmdlLevel211) {
		this.mqcmdlLevel211.setValue(mqcmdlLevel211);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel220.
	 * @return the mqcmdlLevel220 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel220Reference() {
		return mqcmdlLevel220.getReference();
	}

	/**
	 * Getter for mqcmdlLevel220 attribute.
	 * @return mqcmdlLevel220 attribute
	 */
	public int getMqcmdlLevel220() {
		return mqcmdlLevel220.getValue();
	}

	/**
	 * Setter for mqcmdlLevel220 attribute.
	 * @param mqcmdlLevel220 the new value of mqcmdlLevel220
	 */
	public void setMqcmdlLevel220(int mqcmdlLevel220) {
		this.mqcmdlLevel220.setValue(mqcmdlLevel220);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel221.
	 * @return the mqcmdlLevel221 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel221Reference() {
		return mqcmdlLevel221.getReference();
	}

	/**
	 * Getter for mqcmdlLevel221 attribute.
	 * @return mqcmdlLevel221 attribute
	 */
	public int getMqcmdlLevel221() {
		return mqcmdlLevel221.getValue();
	}

	/**
	 * Setter for mqcmdlLevel221 attribute.
	 * @param mqcmdlLevel221 the new value of mqcmdlLevel221
	 */
	public void setMqcmdlLevel221(int mqcmdlLevel221) {
		this.mqcmdlLevel221.setValue(mqcmdlLevel221);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel230.
	 * @return the mqcmdlLevel230 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel230Reference() {
		return mqcmdlLevel230.getReference();
	}

	/**
	 * Getter for mqcmdlLevel230 attribute.
	 * @return mqcmdlLevel230 attribute
	 */
	public int getMqcmdlLevel230() {
		return mqcmdlLevel230.getValue();
	}

	/**
	 * Setter for mqcmdlLevel230 attribute.
	 * @param mqcmdlLevel230 the new value of mqcmdlLevel230
	 */
	public void setMqcmdlLevel230(int mqcmdlLevel230) {
		this.mqcmdlLevel230.setValue(mqcmdlLevel230);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel320.
	 * @return the mqcmdlLevel320 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel320Reference() {
		return mqcmdlLevel320.getReference();
	}

	/**
	 * Getter for mqcmdlLevel320 attribute.
	 * @return mqcmdlLevel320 attribute
	 */
	public int getMqcmdlLevel320() {
		return mqcmdlLevel320.getValue();
	}

	/**
	 * Setter for mqcmdlLevel320 attribute.
	 * @param mqcmdlLevel320 the new value of mqcmdlLevel320
	 */
	public void setMqcmdlLevel320(int mqcmdlLevel320) {
		this.mqcmdlLevel320.setValue(mqcmdlLevel320);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel420.
	 * @return the mqcmdlLevel420 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel420Reference() {
		return mqcmdlLevel420.getReference();
	}

	/**
	 * Getter for mqcmdlLevel420 attribute.
	 * @return mqcmdlLevel420 attribute
	 */
	public int getMqcmdlLevel420() {
		return mqcmdlLevel420.getValue();
	}

	/**
	 * Setter for mqcmdlLevel420 attribute.
	 * @param mqcmdlLevel420 the new value of mqcmdlLevel420
	 */
	public void setMqcmdlLevel420(int mqcmdlLevel420) {
		this.mqcmdlLevel420.setValue(mqcmdlLevel420);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel500.
	 * @return the mqcmdlLevel500 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel500Reference() {
		return mqcmdlLevel500.getReference();
	}

	/**
	 * Getter for mqcmdlLevel500 attribute.
	 * @return mqcmdlLevel500 attribute
	 */
	public int getMqcmdlLevel500() {
		return mqcmdlLevel500.getValue();
	}

	/**
	 * Setter for mqcmdlLevel500 attribute.
	 * @param mqcmdlLevel500 the new value of mqcmdlLevel500
	 */
	public void setMqcmdlLevel500(int mqcmdlLevel500) {
		this.mqcmdlLevel500.setValue(mqcmdlLevel500);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel510.
	 * @return the mqcmdlLevel510 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel510Reference() {
		return mqcmdlLevel510.getReference();
	}

	/**
	 * Getter for mqcmdlLevel510 attribute.
	 * @return mqcmdlLevel510 attribute
	 */
	public int getMqcmdlLevel510() {
		return mqcmdlLevel510.getValue();
	}

	/**
	 * Setter for mqcmdlLevel510 attribute.
	 * @param mqcmdlLevel510 the new value of mqcmdlLevel510
	 */
	public void setMqcmdlLevel510(int mqcmdlLevel510) {
		this.mqcmdlLevel510.setValue(mqcmdlLevel510);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel520.
	 * @return the mqcmdlLevel520 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel520Reference() {
		return mqcmdlLevel520.getReference();
	}

	/**
	 * Getter for mqcmdlLevel520 attribute.
	 * @return mqcmdlLevel520 attribute
	 */
	public int getMqcmdlLevel520() {
		return mqcmdlLevel520.getValue();
	}

	/**
	 * Setter for mqcmdlLevel520 attribute.
	 * @param mqcmdlLevel520 the new value of mqcmdlLevel520
	 */
	public void setMqcmdlLevel520(int mqcmdlLevel520) {
		this.mqcmdlLevel520.setValue(mqcmdlLevel520);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel530.
	 * @return the mqcmdlLevel530 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel530Reference() {
		return mqcmdlLevel530.getReference();
	}

	/**
	 * Getter for mqcmdlLevel530 attribute.
	 * @return mqcmdlLevel530 attribute
	 */
	public int getMqcmdlLevel530() {
		return mqcmdlLevel530.getValue();
	}

	/**
	 * Setter for mqcmdlLevel530 attribute.
	 * @param mqcmdlLevel530 the new value of mqcmdlLevel530
	 */
	public void setMqcmdlLevel530(int mqcmdlLevel530) {
		this.mqcmdlLevel530.setValue(mqcmdlLevel530);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel531.
	 * @return the mqcmdlLevel531 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel531Reference() {
		return mqcmdlLevel531.getReference();
	}

	/**
	 * Getter for mqcmdlLevel531 attribute.
	 * @return mqcmdlLevel531 attribute
	 */
	public int getMqcmdlLevel531() {
		return mqcmdlLevel531.getValue();
	}

	/**
	 * Setter for mqcmdlLevel531 attribute.
	 * @param mqcmdlLevel531 the new value of mqcmdlLevel531
	 */
	public void setMqcmdlLevel531(int mqcmdlLevel531) {
		this.mqcmdlLevel531.setValue(mqcmdlLevel531);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel600.
	 * @return the mqcmdlLevel600 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel600Reference() {
		return mqcmdlLevel600.getReference();
	}

	/**
	 * Getter for mqcmdlLevel600 attribute.
	 * @return mqcmdlLevel600 attribute
	 */
	public int getMqcmdlLevel600() {
		return mqcmdlLevel600.getValue();
	}

	/**
	 * Setter for mqcmdlLevel600 attribute.
	 * @param mqcmdlLevel600 the new value of mqcmdlLevel600
	 */
	public void setMqcmdlLevel600(int mqcmdlLevel600) {
		this.mqcmdlLevel600.setValue(mqcmdlLevel600);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel700.
	 * @return the mqcmdlLevel700 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel700Reference() {
		return mqcmdlLevel700.getReference();
	}

	/**
	 * Getter for mqcmdlLevel700 attribute.
	 * @return mqcmdlLevel700 attribute
	 */
	public int getMqcmdlLevel700() {
		return mqcmdlLevel700.getValue();
	}

	/**
	 * Setter for mqcmdlLevel700 attribute.
	 * @param mqcmdlLevel700 the new value of mqcmdlLevel700
	 */
	public void setMqcmdlLevel700(int mqcmdlLevel700) {
		this.mqcmdlLevel700.setValue(mqcmdlLevel700);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel701.
	 * @return the mqcmdlLevel701 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel701Reference() {
		return mqcmdlLevel701.getReference();
	}

	/**
	 * Getter for mqcmdlLevel701 attribute.
	 * @return mqcmdlLevel701 attribute
	 */
	public int getMqcmdlLevel701() {
		return mqcmdlLevel701.getValue();
	}

	/**
	 * Setter for mqcmdlLevel701 attribute.
	 * @param mqcmdlLevel701 the new value of mqcmdlLevel701
	 */
	public void setMqcmdlLevel701(int mqcmdlLevel701) {
		this.mqcmdlLevel701.setValue(mqcmdlLevel701);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel710.
	 * @return the mqcmdlLevel710 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel710Reference() {
		return mqcmdlLevel710.getReference();
	}

	/**
	 * Getter for mqcmdlLevel710 attribute.
	 * @return mqcmdlLevel710 attribute
	 */
	public int getMqcmdlLevel710() {
		return mqcmdlLevel710.getValue();
	}

	/**
	 * Setter for mqcmdlLevel710 attribute.
	 * @param mqcmdlLevel710 the new value of mqcmdlLevel710
	 */
	public void setMqcmdlLevel710(int mqcmdlLevel710) {
		this.mqcmdlLevel710.setValue(mqcmdlLevel710);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel711.
	 * @return the mqcmdlLevel711 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel711Reference() {
		return mqcmdlLevel711.getReference();
	}

	/**
	 * Getter for mqcmdlLevel711 attribute.
	 * @return mqcmdlLevel711 attribute
	 */
	public int getMqcmdlLevel711() {
		return mqcmdlLevel711.getValue();
	}

	/**
	 * Setter for mqcmdlLevel711 attribute.
	 * @param mqcmdlLevel711 the new value of mqcmdlLevel711
	 */
	public void setMqcmdlLevel711(int mqcmdlLevel711) {
		this.mqcmdlLevel711.setValue(mqcmdlLevel711);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel750.
	 * @return the mqcmdlLevel750 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel750Reference() {
		return mqcmdlLevel750.getReference();
	}

	/**
	 * Getter for mqcmdlLevel750 attribute.
	 * @return mqcmdlLevel750 attribute
	 */
	public int getMqcmdlLevel750() {
		return mqcmdlLevel750.getValue();
	}

	/**
	 * Setter for mqcmdlLevel750 attribute.
	 * @param mqcmdlLevel750 the new value of mqcmdlLevel750
	 */
	public void setMqcmdlLevel750(int mqcmdlLevel750) {
		this.mqcmdlLevel750.setValue(mqcmdlLevel750);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel800.
	 * @return the mqcmdlLevel800 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel800Reference() {
		return mqcmdlLevel800.getReference();
	}

	/**
	 * Getter for mqcmdlLevel800 attribute.
	 * @return mqcmdlLevel800 attribute
	 */
	public int getMqcmdlLevel800() {
		return mqcmdlLevel800.getValue();
	}

	/**
	 * Setter for mqcmdlLevel800 attribute.
	 * @param mqcmdlLevel800 the new value of mqcmdlLevel800
	 */
	public void setMqcmdlLevel800(int mqcmdlLevel800) {
		this.mqcmdlLevel800.setValue(mqcmdlLevel800);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel801.
	 * @return the mqcmdlLevel801 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel801Reference() {
		return mqcmdlLevel801.getReference();
	}

	/**
	 * Getter for mqcmdlLevel801 attribute.
	 * @return mqcmdlLevel801 attribute
	 */
	public int getMqcmdlLevel801() {
		return mqcmdlLevel801.getValue();
	}

	/**
	 * Setter for mqcmdlLevel801 attribute.
	 * @param mqcmdlLevel801 the new value of mqcmdlLevel801
	 */
	public void setMqcmdlLevel801(int mqcmdlLevel801) {
		this.mqcmdlLevel801.setValue(mqcmdlLevel801);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel802.
	 * @return the mqcmdlLevel802 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel802Reference() {
		return mqcmdlLevel802.getReference();
	}

	/**
	 * Getter for mqcmdlLevel802 attribute.
	 * @return mqcmdlLevel802 attribute
	 */
	public int getMqcmdlLevel802() {
		return mqcmdlLevel802.getValue();
	}

	/**
	 * Setter for mqcmdlLevel802 attribute.
	 * @param mqcmdlLevel802 the new value of mqcmdlLevel802
	 */
	public void setMqcmdlLevel802(int mqcmdlLevel802) {
		this.mqcmdlLevel802.setValue(mqcmdlLevel802);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel900.
	 * @return the mqcmdlLevel900 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel900Reference() {
		return mqcmdlLevel900.getReference();
	}

	/**
	 * Getter for mqcmdlLevel900 attribute.
	 * @return mqcmdlLevel900 attribute
	 */
	public int getMqcmdlLevel900() {
		return mqcmdlLevel900.getValue();
	}

	/**
	 * Setter for mqcmdlLevel900 attribute.
	 * @param mqcmdlLevel900 the new value of mqcmdlLevel900
	 */
	public void setMqcmdlLevel900(int mqcmdlLevel900) {
		this.mqcmdlLevel900.setValue(mqcmdlLevel900);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel901.
	 * @return the mqcmdlLevel901 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel901Reference() {
		return mqcmdlLevel901.getReference();
	}

	/**
	 * Getter for mqcmdlLevel901 attribute.
	 * @return mqcmdlLevel901 attribute
	 */
	public int getMqcmdlLevel901() {
		return mqcmdlLevel901.getValue();
	}

	/**
	 * Setter for mqcmdlLevel901 attribute.
	 * @param mqcmdlLevel901 the new value of mqcmdlLevel901
	 */
	public void setMqcmdlLevel901(int mqcmdlLevel901) {
		this.mqcmdlLevel901.setValue(mqcmdlLevel901);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel902.
	 * @return the mqcmdlLevel902 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel902Reference() {
		return mqcmdlLevel902.getReference();
	}

	/**
	 * Getter for mqcmdlLevel902 attribute.
	 * @return mqcmdlLevel902 attribute
	 */
	public int getMqcmdlLevel902() {
		return mqcmdlLevel902.getValue();
	}

	/**
	 * Setter for mqcmdlLevel902 attribute.
	 * @param mqcmdlLevel902 the new value of mqcmdlLevel902
	 */
	public void setMqcmdlLevel902(int mqcmdlLevel902) {
		this.mqcmdlLevel902.setValue(mqcmdlLevel902);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel903.
	 * @return the mqcmdlLevel903 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel903Reference() {
		return mqcmdlLevel903.getReference();
	}

	/**
	 * Getter for mqcmdlLevel903 attribute.
	 * @return mqcmdlLevel903 attribute
	 */
	public int getMqcmdlLevel903() {
		return mqcmdlLevel903.getValue();
	}

	/**
	 * Setter for mqcmdlLevel903 attribute.
	 * @param mqcmdlLevel903 the new value of mqcmdlLevel903
	 */
	public void setMqcmdlLevel903(int mqcmdlLevel903) {
		this.mqcmdlLevel903.setValue(mqcmdlLevel903);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel904.
	 * @return the mqcmdlLevel904 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel904Reference() {
		return mqcmdlLevel904.getReference();
	}

	/**
	 * Getter for mqcmdlLevel904 attribute.
	 * @return mqcmdlLevel904 attribute
	 */
	public int getMqcmdlLevel904() {
		return mqcmdlLevel904.getValue();
	}

	/**
	 * Setter for mqcmdlLevel904 attribute.
	 * @param mqcmdlLevel904 the new value of mqcmdlLevel904
	 */
	public void setMqcmdlLevel904(int mqcmdlLevel904) {
		this.mqcmdlLevel904.setValue(mqcmdlLevel904);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel905.
	 * @return the mqcmdlLevel905 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel905Reference() {
		return mqcmdlLevel905.getReference();
	}

	/**
	 * Getter for mqcmdlLevel905 attribute.
	 * @return mqcmdlLevel905 attribute
	 */
	public int getMqcmdlLevel905() {
		return mqcmdlLevel905.getValue();
	}

	/**
	 * Setter for mqcmdlLevel905 attribute.
	 * @param mqcmdlLevel905 the new value of mqcmdlLevel905
	 */
	public void setMqcmdlLevel905(int mqcmdlLevel905) {
		this.mqcmdlLevel905.setValue(mqcmdlLevel905);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel910.
	 * @return the mqcmdlLevel910 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel910Reference() {
		return mqcmdlLevel910.getReference();
	}

	/**
	 * Getter for mqcmdlLevel910 attribute.
	 * @return mqcmdlLevel910 attribute
	 */
	public int getMqcmdlLevel910() {
		return mqcmdlLevel910.getValue();
	}

	/**
	 * Setter for mqcmdlLevel910 attribute.
	 * @param mqcmdlLevel910 the new value of mqcmdlLevel910
	 */
	public void setMqcmdlLevel910(int mqcmdlLevel910) {
		this.mqcmdlLevel910.setValue(mqcmdlLevel910);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel911.
	 * @return the mqcmdlLevel911 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel911Reference() {
		return mqcmdlLevel911.getReference();
	}

	/**
	 * Getter for mqcmdlLevel911 attribute.
	 * @return mqcmdlLevel911 attribute
	 */
	public int getMqcmdlLevel911() {
		return mqcmdlLevel911.getValue();
	}

	/**
	 * Setter for mqcmdlLevel911 attribute.
	 * @param mqcmdlLevel911 the new value of mqcmdlLevel911
	 */
	public void setMqcmdlLevel911(int mqcmdlLevel911) {
		this.mqcmdlLevel911.setValue(mqcmdlLevel911);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel912.
	 * @return the mqcmdlLevel912 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel912Reference() {
		return mqcmdlLevel912.getReference();
	}

	/**
	 * Getter for mqcmdlLevel912 attribute.
	 * @return mqcmdlLevel912 attribute
	 */
	public int getMqcmdlLevel912() {
		return mqcmdlLevel912.getValue();
	}

	/**
	 * Setter for mqcmdlLevel912 attribute.
	 * @param mqcmdlLevel912 the new value of mqcmdlLevel912
	 */
	public void setMqcmdlLevel912(int mqcmdlLevel912) {
		this.mqcmdlLevel912.setValue(mqcmdlLevel912);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel913.
	 * @return the mqcmdlLevel913 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel913Reference() {
		return mqcmdlLevel913.getReference();
	}

	/**
	 * Getter for mqcmdlLevel913 attribute.
	 * @return mqcmdlLevel913 attribute
	 */
	public int getMqcmdlLevel913() {
		return mqcmdlLevel913.getValue();
	}

	/**
	 * Setter for mqcmdlLevel913 attribute.
	 * @param mqcmdlLevel913 the new value of mqcmdlLevel913
	 */
	public void setMqcmdlLevel913(int mqcmdlLevel913) {
		this.mqcmdlLevel913.setValue(mqcmdlLevel913);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel914.
	 * @return the mqcmdlLevel914 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel914Reference() {
		return mqcmdlLevel914.getReference();
	}

	/**
	 * Getter for mqcmdlLevel914 attribute.
	 * @return mqcmdlLevel914 attribute
	 */
	public int getMqcmdlLevel914() {
		return mqcmdlLevel914.getValue();
	}

	/**
	 * Setter for mqcmdlLevel914 attribute.
	 * @param mqcmdlLevel914 the new value of mqcmdlLevel914
	 */
	public void setMqcmdlLevel914(int mqcmdlLevel914) {
		this.mqcmdlLevel914.setValue(mqcmdlLevel914);
	}
	/**
	 * Gets the reference for attribute mqcmdlLevel915.
	 * @return the mqcmdlLevel915 attribute reference
	 */
	public ElementaryRangeReference getMqcmdlLevel915Reference() {
		return mqcmdlLevel915.getReference();
	}

	/**
	 * Getter for mqcmdlLevel915 attribute.
	 * @return mqcmdlLevel915 attribute
	 */
	public int getMqcmdlLevel915() {
		return mqcmdlLevel915.getValue();
	}

	/**
	 * Setter for mqcmdlLevel915 attribute.
	 * @param mqcmdlLevel915 the new value of mqcmdlLevel915
	 */
	public void setMqcmdlLevel915(int mqcmdlLevel915) {
		this.mqcmdlLevel915.setValue(mqcmdlLevel915);
	}
	/**
	 * Gets the reference for attribute mqcmdlCurrentLevel.
	 * @return the mqcmdlCurrentLevel attribute reference
	 */
	public ElementaryRangeReference getMqcmdlCurrentLevelReference() {
		return mqcmdlCurrentLevel.getReference();
	}

	/**
	 * Getter for mqcmdlCurrentLevel attribute.
	 * @return mqcmdlCurrentLevel attribute
	 */
	public int getMqcmdlCurrentLevel() {
		return mqcmdlCurrentLevel.getValue();
	}

	/**
	 * Setter for mqcmdlCurrentLevel attribute.
	 * @param mqcmdlCurrentLevel the new value of mqcmdlCurrentLevel
	 */
	public void setMqcmdlCurrentLevel(int mqcmdlCurrentLevel) {
		this.mqcmdlCurrentLevel.setValue(mqcmdlCurrentLevel);
	}
	/**
	 * Gets the reference for attribute mqcsrvConvertNo.
	 * @return the mqcsrvConvertNo attribute reference
	 */
	public ElementaryRangeReference getMqcsrvConvertNoReference() {
		return mqcsrvConvertNo.getReference();
	}

	/**
	 * Getter for mqcsrvConvertNo attribute.
	 * @return mqcsrvConvertNo attribute
	 */
	public int getMqcsrvConvertNo() {
		return mqcsrvConvertNo.getValue();
	}

	/**
	 * Setter for mqcsrvConvertNo attribute.
	 * @param mqcsrvConvertNo the new value of mqcsrvConvertNo
	 */
	public void setMqcsrvConvertNo(int mqcsrvConvertNo) {
		this.mqcsrvConvertNo.setValue(mqcsrvConvertNo);
	}
	/**
	 * Gets the reference for attribute mqcsrvConvertYes.
	 * @return the mqcsrvConvertYes attribute reference
	 */
	public ElementaryRangeReference getMqcsrvConvertYesReference() {
		return mqcsrvConvertYes.getReference();
	}

	/**
	 * Getter for mqcsrvConvertYes attribute.
	 * @return mqcsrvConvertYes attribute
	 */
	public int getMqcsrvConvertYes() {
		return mqcsrvConvertYes.getValue();
	}

	/**
	 * Setter for mqcsrvConvertYes attribute.
	 * @param mqcsrvConvertYes the new value of mqcsrvConvertYes
	 */
	public void setMqcsrvConvertYes(int mqcsrvConvertYes) {
		this.mqcsrvConvertYes.setValue(mqcsrvConvertYes);
	}
	/**
	 * Gets the reference for attribute mqcsrvDlqNo.
	 * @return the mqcsrvDlqNo attribute reference
	 */
	public ElementaryRangeReference getMqcsrvDlqNoReference() {
		return mqcsrvDlqNo.getReference();
	}

	/**
	 * Getter for mqcsrvDlqNo attribute.
	 * @return mqcsrvDlqNo attribute
	 */
	public int getMqcsrvDlqNo() {
		return mqcsrvDlqNo.getValue();
	}

	/**
	 * Setter for mqcsrvDlqNo attribute.
	 * @param mqcsrvDlqNo the new value of mqcsrvDlqNo
	 */
	public void setMqcsrvDlqNo(int mqcsrvDlqNo) {
		this.mqcsrvDlqNo.setValue(mqcsrvDlqNo);
	}
	/**
	 * Gets the reference for attribute mqcsrvDlqYes.
	 * @return the mqcsrvDlqYes attribute reference
	 */
	public ElementaryRangeReference getMqcsrvDlqYesReference() {
		return mqcsrvDlqYes.getReference();
	}

	/**
	 * Getter for mqcsrvDlqYes attribute.
	 * @return mqcsrvDlqYes attribute
	 */
	public int getMqcsrvDlqYes() {
		return mqcsrvDlqYes.getValue();
	}

	/**
	 * Setter for mqcsrvDlqYes attribute.
	 * @param mqcsrvDlqYes the new value of mqcsrvDlqYes
	 */
	public void setMqcsrvDlqYes(int mqcsrvDlqYes) {
		this.mqcsrvDlqYes.setValue(mqcsrvDlqYes);
	}
	/**
	 * Gets the reference for attribute mqdnswlmNo.
	 * @return the mqdnswlmNo attribute reference
	 */
	public ElementaryRangeReference getMqdnswlmNoReference() {
		return mqdnswlmNo.getReference();
	}

	/**
	 * Getter for mqdnswlmNo attribute.
	 * @return mqdnswlmNo attribute
	 */
	public int getMqdnswlmNo() {
		return mqdnswlmNo.getValue();
	}

	/**
	 * Setter for mqdnswlmNo attribute.
	 * @param mqdnswlmNo the new value of mqdnswlmNo
	 */
	public void setMqdnswlmNo(int mqdnswlmNo) {
		this.mqdnswlmNo.setValue(mqdnswlmNo);
	}
	/**
	 * Gets the reference for attribute mqdnswlmYes.
	 * @return the mqdnswlmYes attribute reference
	 */
	public ElementaryRangeReference getMqdnswlmYesReference() {
		return mqdnswlmYes.getReference();
	}

	/**
	 * Getter for mqdnswlmYes attribute.
	 * @return mqdnswlmYes attribute
	 */
	public int getMqdnswlmYes() {
		return mqdnswlmYes.getValue();
	}

	/**
	 * Setter for mqdnswlmYes attribute.
	 * @param mqdnswlmYes the new value of mqdnswlmYes
	 */
	public void setMqdnswlmYes(int mqdnswlmYes) {
		this.mqdnswlmYes.setValue(mqdnswlmYes);
	}
	/**
	 * Gets the reference for attribute mqexpiOff.
	 * @return the mqexpiOff attribute reference
	 */
	public ElementaryRangeReference getMqexpiOffReference() {
		return mqexpiOff.getReference();
	}

	/**
	 * Getter for mqexpiOff attribute.
	 * @return mqexpiOff attribute
	 */
	public int getMqexpiOff() {
		return mqexpiOff.getValue();
	}

	/**
	 * Setter for mqexpiOff attribute.
	 * @param mqexpiOff the new value of mqexpiOff
	 */
	public void setMqexpiOff(int mqexpiOff) {
		this.mqexpiOff.setValue(mqexpiOff);
	}
	/**
	 * Gets the reference for attribute mqigqDisabled.
	 * @return the mqigqDisabled attribute reference
	 */
	public ElementaryRangeReference getMqigqDisabledReference() {
		return mqigqDisabled.getReference();
	}

	/**
	 * Getter for mqigqDisabled attribute.
	 * @return mqigqDisabled attribute
	 */
	public int getMqigqDisabled() {
		return mqigqDisabled.getValue();
	}

	/**
	 * Setter for mqigqDisabled attribute.
	 * @param mqigqDisabled the new value of mqigqDisabled
	 */
	public void setMqigqDisabled(int mqigqDisabled) {
		this.mqigqDisabled.setValue(mqigqDisabled);
	}
	/**
	 * Gets the reference for attribute mqigqEnabled.
	 * @return the mqigqEnabled attribute reference
	 */
	public ElementaryRangeReference getMqigqEnabledReference() {
		return mqigqEnabled.getReference();
	}

	/**
	 * Getter for mqigqEnabled attribute.
	 * @return mqigqEnabled attribute
	 */
	public int getMqigqEnabled() {
		return mqigqEnabled.getValue();
	}

	/**
	 * Setter for mqigqEnabled attribute.
	 * @param mqigqEnabled the new value of mqigqEnabled
	 */
	public void setMqigqEnabled(int mqigqEnabled) {
		this.mqigqEnabled.setValue(mqigqEnabled);
	}
	/**
	 * Gets the reference for attribute mqigqpaDefault.
	 * @return the mqigqpaDefault attribute reference
	 */
	public ElementaryRangeReference getMqigqpaDefaultReference() {
		return mqigqpaDefault.getReference();
	}

	/**
	 * Getter for mqigqpaDefault attribute.
	 * @return mqigqpaDefault attribute
	 */
	public int getMqigqpaDefault() {
		return mqigqpaDefault.getValue();
	}

	/**
	 * Setter for mqigqpaDefault attribute.
	 * @param mqigqpaDefault the new value of mqigqpaDefault
	 */
	public void setMqigqpaDefault(int mqigqpaDefault) {
		this.mqigqpaDefault.setValue(mqigqpaDefault);
	}
	/**
	 * Gets the reference for attribute mqigqpaContext.
	 * @return the mqigqpaContext attribute reference
	 */
	public ElementaryRangeReference getMqigqpaContextReference() {
		return mqigqpaContext.getReference();
	}

	/**
	 * Getter for mqigqpaContext attribute.
	 * @return mqigqpaContext attribute
	 */
	public int getMqigqpaContext() {
		return mqigqpaContext.getValue();
	}

	/**
	 * Setter for mqigqpaContext attribute.
	 * @param mqigqpaContext the new value of mqigqpaContext
	 */
	public void setMqigqpaContext(int mqigqpaContext) {
		this.mqigqpaContext.setValue(mqigqpaContext);
	}
	/**
	 * Gets the reference for attribute mqigqpaOnlyIgq.
	 * @return the mqigqpaOnlyIgq attribute reference
	 */
	public ElementaryRangeReference getMqigqpaOnlyIgqReference() {
		return mqigqpaOnlyIgq.getReference();
	}

	/**
	 * Getter for mqigqpaOnlyIgq attribute.
	 * @return mqigqpaOnlyIgq attribute
	 */
	public int getMqigqpaOnlyIgq() {
		return mqigqpaOnlyIgq.getValue();
	}

	/**
	 * Setter for mqigqpaOnlyIgq attribute.
	 * @param mqigqpaOnlyIgq the new value of mqigqpaOnlyIgq
	 */
	public void setMqigqpaOnlyIgq(int mqigqpaOnlyIgq) {
		this.mqigqpaOnlyIgq.setValue(mqigqpaOnlyIgq);
	}
	/**
	 * Gets the reference for attribute mqigqpaAlternateOrIgq.
	 * @return the mqigqpaAlternateOrIgq attribute reference
	 */
	public ElementaryRangeReference getMqigqpaAlternateOrIgqReference() {
		return mqigqpaAlternateOrIgq.getReference();
	}

	/**
	 * Getter for mqigqpaAlternateOrIgq attribute.
	 * @return mqigqpaAlternateOrIgq attribute
	 */
	public int getMqigqpaAlternateOrIgq() {
		return mqigqpaAlternateOrIgq.getValue();
	}

	/**
	 * Setter for mqigqpaAlternateOrIgq attribute.
	 * @param mqigqpaAlternateOrIgq the new value of mqigqpaAlternateOrIgq
	 */
	public void setMqigqpaAlternateOrIgq(int mqigqpaAlternateOrIgq) {
		this.mqigqpaAlternateOrIgq.setValue(mqigqpaAlternateOrIgq);
	}
	/**
	 * Gets the reference for attribute mqipaddrIpv4.
	 * @return the mqipaddrIpv4 attribute reference
	 */
	public ElementaryRangeReference getMqipaddrIpv4Reference() {
		return mqipaddrIpv4.getReference();
	}

	/**
	 * Getter for mqipaddrIpv4 attribute.
	 * @return mqipaddrIpv4 attribute
	 */
	public int getMqipaddrIpv4() {
		return mqipaddrIpv4.getValue();
	}

	/**
	 * Setter for mqipaddrIpv4 attribute.
	 * @param mqipaddrIpv4 the new value of mqipaddrIpv4
	 */
	public void setMqipaddrIpv4(int mqipaddrIpv4) {
		this.mqipaddrIpv4.setValue(mqipaddrIpv4);
	}
	/**
	 * Gets the reference for attribute mqipaddrIpv6.
	 * @return the mqipaddrIpv6 attribute reference
	 */
	public ElementaryRangeReference getMqipaddrIpv6Reference() {
		return mqipaddrIpv6.getReference();
	}

	/**
	 * Getter for mqipaddrIpv6 attribute.
	 * @return mqipaddrIpv6 attribute
	 */
	public int getMqipaddrIpv6() {
		return mqipaddrIpv6.getValue();
	}

	/**
	 * Setter for mqipaddrIpv6 attribute.
	 * @param mqipaddrIpv6 the new value of mqipaddrIpv6
	 */
	public void setMqipaddrIpv6(int mqipaddrIpv6) {
		this.mqipaddrIpv6.setValue(mqipaddrIpv6);
	}
	/**
	 * Gets the reference for attribute mqmmbiUnlimited.
	 * @return the mqmmbiUnlimited attribute reference
	 */
	public ElementaryRangeReference getMqmmbiUnlimitedReference() {
		return mqmmbiUnlimited.getReference();
	}

	/**
	 * Getter for mqmmbiUnlimited attribute.
	 * @return mqmmbiUnlimited attribute
	 */
	public int getMqmmbiUnlimited() {
		return mqmmbiUnlimited.getValue();
	}

	/**
	 * Setter for mqmmbiUnlimited attribute.
	 * @param mqmmbiUnlimited the new value of mqmmbiUnlimited
	 */
	public void setMqmmbiUnlimited(int mqmmbiUnlimited) {
		this.mqmmbiUnlimited.setValue(mqmmbiUnlimited);
	}
	/**
	 * Gets the reference for attribute mqmonNotAvailable.
	 * @return the mqmonNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqmonNotAvailableReference() {
		return mqmonNotAvailable.getReference();
	}

	/**
	 * Getter for mqmonNotAvailable attribute.
	 * @return mqmonNotAvailable attribute
	 */
	public int getMqmonNotAvailable() {
		return mqmonNotAvailable.getValue();
	}

	/**
	 * Setter for mqmonNotAvailable attribute.
	 * @param mqmonNotAvailable the new value of mqmonNotAvailable
	 */
	public void setMqmonNotAvailable(int mqmonNotAvailable) {
		this.mqmonNotAvailable.setValue(mqmonNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqmonNone.
	 * @return the mqmonNone attribute reference
	 */
	public ElementaryRangeReference getMqmonNoneReference() {
		return mqmonNone.getReference();
	}

	/**
	 * Getter for mqmonNone attribute.
	 * @return mqmonNone attribute
	 */
	public int getMqmonNone() {
		return mqmonNone.getValue();
	}

	/**
	 * Setter for mqmonNone attribute.
	 * @param mqmonNone the new value of mqmonNone
	 */
	public void setMqmonNone(int mqmonNone) {
		this.mqmonNone.setValue(mqmonNone);
	}
	/**
	 * Gets the reference for attribute mqmonQMgr.
	 * @return the mqmonQMgr attribute reference
	 */
	public ElementaryRangeReference getMqmonQMgrReference() {
		return mqmonQMgr.getReference();
	}

	/**
	 * Getter for mqmonQMgr attribute.
	 * @return mqmonQMgr attribute
	 */
	public int getMqmonQMgr() {
		return mqmonQMgr.getValue();
	}

	/**
	 * Setter for mqmonQMgr attribute.
	 * @param mqmonQMgr the new value of mqmonQMgr
	 */
	public void setMqmonQMgr(int mqmonQMgr) {
		this.mqmonQMgr.setValue(mqmonQMgr);
	}
	/**
	 * Gets the reference for attribute mqmonOff.
	 * @return the mqmonOff attribute reference
	 */
	public ElementaryRangeReference getMqmonOffReference() {
		return mqmonOff.getReference();
	}

	/**
	 * Getter for mqmonOff attribute.
	 * @return mqmonOff attribute
	 */
	public int getMqmonOff() {
		return mqmonOff.getValue();
	}

	/**
	 * Setter for mqmonOff attribute.
	 * @param mqmonOff the new value of mqmonOff
	 */
	public void setMqmonOff(int mqmonOff) {
		this.mqmonOff.setValue(mqmonOff);
	}
	/**
	 * Gets the reference for attribute mqmonOn.
	 * @return the mqmonOn attribute reference
	 */
	public ElementaryRangeReference getMqmonOnReference() {
		return mqmonOn.getReference();
	}

	/**
	 * Getter for mqmonOn attribute.
	 * @return mqmonOn attribute
	 */
	public int getMqmonOn() {
		return mqmonOn.getValue();
	}

	/**
	 * Setter for mqmonOn attribute.
	 * @param mqmonOn the new value of mqmonOn
	 */
	public void setMqmonOn(int mqmonOn) {
		this.mqmonOn.setValue(mqmonOn);
	}
	/**
	 * Gets the reference for attribute mqmonDisabled.
	 * @return the mqmonDisabled attribute reference
	 */
	public ElementaryRangeReference getMqmonDisabledReference() {
		return mqmonDisabled.getReference();
	}

	/**
	 * Getter for mqmonDisabled attribute.
	 * @return mqmonDisabled attribute
	 */
	public int getMqmonDisabled() {
		return mqmonDisabled.getValue();
	}

	/**
	 * Setter for mqmonDisabled attribute.
	 * @param mqmonDisabled the new value of mqmonDisabled
	 */
	public void setMqmonDisabled(int mqmonDisabled) {
		this.mqmonDisabled.setValue(mqmonDisabled);
	}
	/**
	 * Gets the reference for attribute mqmonEnabled.
	 * @return the mqmonEnabled attribute reference
	 */
	public ElementaryRangeReference getMqmonEnabledReference() {
		return mqmonEnabled.getReference();
	}

	/**
	 * Getter for mqmonEnabled attribute.
	 * @return mqmonEnabled attribute
	 */
	public int getMqmonEnabled() {
		return mqmonEnabled.getValue();
	}

	/**
	 * Setter for mqmonEnabled attribute.
	 * @param mqmonEnabled the new value of mqmonEnabled
	 */
	public void setMqmonEnabled(int mqmonEnabled) {
		this.mqmonEnabled.setValue(mqmonEnabled);
	}
	/**
	 * Gets the reference for attribute mqmonLow.
	 * @return the mqmonLow attribute reference
	 */
	public ElementaryRangeReference getMqmonLowReference() {
		return mqmonLow.getReference();
	}

	/**
	 * Getter for mqmonLow attribute.
	 * @return mqmonLow attribute
	 */
	public int getMqmonLow() {
		return mqmonLow.getValue();
	}

	/**
	 * Setter for mqmonLow attribute.
	 * @param mqmonLow the new value of mqmonLow
	 */
	public void setMqmonLow(int mqmonLow) {
		this.mqmonLow.setValue(mqmonLow);
	}
	/**
	 * Gets the reference for attribute mqmonMedium.
	 * @return the mqmonMedium attribute reference
	 */
	public ElementaryRangeReference getMqmonMediumReference() {
		return mqmonMedium.getReference();
	}

	/**
	 * Getter for mqmonMedium attribute.
	 * @return mqmonMedium attribute
	 */
	public int getMqmonMedium() {
		return mqmonMedium.getValue();
	}

	/**
	 * Setter for mqmonMedium attribute.
	 * @param mqmonMedium the new value of mqmonMedium
	 */
	public void setMqmonMedium(int mqmonMedium) {
		this.mqmonMedium.setValue(mqmonMedium);
	}
	/**
	 * Gets the reference for attribute mqmonHigh.
	 * @return the mqmonHigh attribute reference
	 */
	public ElementaryRangeReference getMqmonHighReference() {
		return mqmonHigh.getReference();
	}

	/**
	 * Getter for mqmonHigh attribute.
	 * @return mqmonHigh attribute
	 */
	public int getMqmonHigh() {
		return mqmonHigh.getValue();
	}

	/**
	 * Setter for mqmonHigh attribute.
	 * @param mqmonHigh the new value of mqmonHigh
	 */
	public void setMqmonHigh(int mqmonHigh) {
		this.mqmonHigh.setValue(mqmonHigh);
	}
	/**
	 * Gets the reference for attribute mqfunTypeUnknown.
	 * @return the mqfunTypeUnknown attribute reference
	 */
	public ElementaryRangeReference getMqfunTypeUnknownReference() {
		return mqfunTypeUnknown.getReference();
	}

	/**
	 * Getter for mqfunTypeUnknown attribute.
	 * @return mqfunTypeUnknown attribute
	 */
	public int getMqfunTypeUnknown() {
		return mqfunTypeUnknown.getValue();
	}

	/**
	 * Setter for mqfunTypeUnknown attribute.
	 * @param mqfunTypeUnknown the new value of mqfunTypeUnknown
	 */
	public void setMqfunTypeUnknown(int mqfunTypeUnknown) {
		this.mqfunTypeUnknown.setValue(mqfunTypeUnknown);
	}
	/**
	 * Gets the reference for attribute mqfunTypeJvm.
	 * @return the mqfunTypeJvm attribute reference
	 */
	public ElementaryRangeReference getMqfunTypeJvmReference() {
		return mqfunTypeJvm.getReference();
	}

	/**
	 * Getter for mqfunTypeJvm attribute.
	 * @return mqfunTypeJvm attribute
	 */
	public int getMqfunTypeJvm() {
		return mqfunTypeJvm.getValue();
	}

	/**
	 * Setter for mqfunTypeJvm attribute.
	 * @param mqfunTypeJvm the new value of mqfunTypeJvm
	 */
	public void setMqfunTypeJvm(int mqfunTypeJvm) {
		this.mqfunTypeJvm.setValue(mqfunTypeJvm);
	}
	/**
	 * Gets the reference for attribute mqfunTypeProgram.
	 * @return the mqfunTypeProgram attribute reference
	 */
	public ElementaryRangeReference getMqfunTypeProgramReference() {
		return mqfunTypeProgram.getReference();
	}

	/**
	 * Getter for mqfunTypeProgram attribute.
	 * @return mqfunTypeProgram attribute
	 */
	public int getMqfunTypeProgram() {
		return mqfunTypeProgram.getValue();
	}

	/**
	 * Setter for mqfunTypeProgram attribute.
	 * @param mqfunTypeProgram the new value of mqfunTypeProgram
	 */
	public void setMqfunTypeProgram(int mqfunTypeProgram) {
		this.mqfunTypeProgram.setValue(mqfunTypeProgram);
	}
	/**
	 * Gets the reference for attribute mqfunTypeProcedure.
	 * @return the mqfunTypeProcedure attribute reference
	 */
	public ElementaryRangeReference getMqfunTypeProcedureReference() {
		return mqfunTypeProcedure.getReference();
	}

	/**
	 * Getter for mqfunTypeProcedure attribute.
	 * @return mqfunTypeProcedure attribute
	 */
	public int getMqfunTypeProcedure() {
		return mqfunTypeProcedure.getValue();
	}

	/**
	 * Setter for mqfunTypeProcedure attribute.
	 * @param mqfunTypeProcedure the new value of mqfunTypeProcedure
	 */
	public void setMqfunTypeProcedure(int mqfunTypeProcedure) {
		this.mqfunTypeProcedure.setValue(mqfunTypeProcedure);
	}
	/**
	 * Gets the reference for attribute mqfunTypeUserdef.
	 * @return the mqfunTypeUserdef attribute reference
	 */
	public ElementaryRangeReference getMqfunTypeUserdefReference() {
		return mqfunTypeUserdef.getReference();
	}

	/**
	 * Getter for mqfunTypeUserdef attribute.
	 * @return mqfunTypeUserdef attribute
	 */
	public int getMqfunTypeUserdef() {
		return mqfunTypeUserdef.getValue();
	}

	/**
	 * Setter for mqfunTypeUserdef attribute.
	 * @param mqfunTypeUserdef the new value of mqfunTypeUserdef
	 */
	public void setMqfunTypeUserdef(int mqfunTypeUserdef) {
		this.mqfunTypeUserdef.setValue(mqfunTypeUserdef);
	}
	/**
	 * Gets the reference for attribute mqfunTypeCommand.
	 * @return the mqfunTypeCommand attribute reference
	 */
	public ElementaryRangeReference getMqfunTypeCommandReference() {
		return mqfunTypeCommand.getReference();
	}

	/**
	 * Getter for mqfunTypeCommand attribute.
	 * @return mqfunTypeCommand attribute
	 */
	public int getMqfunTypeCommand() {
		return mqfunTypeCommand.getValue();
	}

	/**
	 * Setter for mqfunTypeCommand attribute.
	 * @param mqfunTypeCommand the new value of mqfunTypeCommand
	 */
	public void setMqfunTypeCommand(int mqfunTypeCommand) {
		this.mqfunTypeCommand.setValue(mqfunTypeCommand);
	}
	/**
	 * Gets the reference for attribute mqactvDetailLow.
	 * @return the mqactvDetailLow attribute reference
	 */
	public ElementaryRangeReference getMqactvDetailLowReference() {
		return mqactvDetailLow.getReference();
	}

	/**
	 * Getter for mqactvDetailLow attribute.
	 * @return mqactvDetailLow attribute
	 */
	public int getMqactvDetailLow() {
		return mqactvDetailLow.getValue();
	}

	/**
	 * Setter for mqactvDetailLow attribute.
	 * @param mqactvDetailLow the new value of mqactvDetailLow
	 */
	public void setMqactvDetailLow(int mqactvDetailLow) {
		this.mqactvDetailLow.setValue(mqactvDetailLow);
	}
	/**
	 * Gets the reference for attribute mqactvDetailMedium.
	 * @return the mqactvDetailMedium attribute reference
	 */
	public ElementaryRangeReference getMqactvDetailMediumReference() {
		return mqactvDetailMedium.getReference();
	}

	/**
	 * Getter for mqactvDetailMedium attribute.
	 * @return mqactvDetailMedium attribute
	 */
	public int getMqactvDetailMedium() {
		return mqactvDetailMedium.getValue();
	}

	/**
	 * Setter for mqactvDetailMedium attribute.
	 * @param mqactvDetailMedium the new value of mqactvDetailMedium
	 */
	public void setMqactvDetailMedium(int mqactvDetailMedium) {
		this.mqactvDetailMedium.setValue(mqactvDetailMedium);
	}
	/**
	 * Gets the reference for attribute mqactvDetailHigh.
	 * @return the mqactvDetailHigh attribute reference
	 */
	public ElementaryRangeReference getMqactvDetailHighReference() {
		return mqactvDetailHigh.getReference();
	}

	/**
	 * Getter for mqactvDetailHigh attribute.
	 * @return mqactvDetailHigh attribute
	 */
	public int getMqactvDetailHigh() {
		return mqactvDetailHigh.getValue();
	}

	/**
	 * Setter for mqactvDetailHigh attribute.
	 * @param mqactvDetailHigh the new value of mqactvDetailHigh
	 */
	public void setMqactvDetailHigh(int mqactvDetailHigh) {
		this.mqactvDetailHigh.setValue(mqactvDetailHigh);
	}
	/**
	 * Gets the reference for attribute mqplMvs.
	 * @return the mqplMvs attribute reference
	 */
	public ElementaryRangeReference getMqplMvsReference() {
		return mqplMvs.getReference();
	}

	/**
	 * Getter for mqplMvs attribute.
	 * @return mqplMvs attribute
	 */
	public int getMqplMvs() {
		return mqplMvs.getValue();
	}

	/**
	 * Setter for mqplMvs attribute.
	 * @param mqplMvs the new value of mqplMvs
	 */
	public void setMqplMvs(int mqplMvs) {
		this.mqplMvs.setValue(mqplMvs);
	}
	/**
	 * Gets the reference for attribute mqplOs390.
	 * @return the mqplOs390 attribute reference
	 */
	public ElementaryRangeReference getMqplOs390Reference() {
		return mqplOs390.getReference();
	}

	/**
	 * Getter for mqplOs390 attribute.
	 * @return mqplOs390 attribute
	 */
	public int getMqplOs390() {
		return mqplOs390.getValue();
	}

	/**
	 * Setter for mqplOs390 attribute.
	 * @param mqplOs390 the new value of mqplOs390
	 */
	public void setMqplOs390(int mqplOs390) {
		this.mqplOs390.setValue(mqplOs390);
	}
	/**
	 * Gets the reference for attribute mqplZos.
	 * @return the mqplZos attribute reference
	 */
	public ElementaryRangeReference getMqplZosReference() {
		return mqplZos.getReference();
	}

	/**
	 * Getter for mqplZos attribute.
	 * @return mqplZos attribute
	 */
	public int getMqplZos() {
		return mqplZos.getValue();
	}

	/**
	 * Setter for mqplZos attribute.
	 * @param mqplZos the new value of mqplZos
	 */
	public void setMqplZos(int mqplZos) {
		this.mqplZos.setValue(mqplZos);
	}
	/**
	 * Gets the reference for attribute mqplOs2.
	 * @return the mqplOs2 attribute reference
	 */
	public ElementaryRangeReference getMqplOs2Reference() {
		return mqplOs2.getReference();
	}

	/**
	 * Getter for mqplOs2 attribute.
	 * @return mqplOs2 attribute
	 */
	public int getMqplOs2() {
		return mqplOs2.getValue();
	}

	/**
	 * Setter for mqplOs2 attribute.
	 * @param mqplOs2 the new value of mqplOs2
	 */
	public void setMqplOs2(int mqplOs2) {
		this.mqplOs2.setValue(mqplOs2);
	}
	/**
	 * Gets the reference for attribute mqplAix.
	 * @return the mqplAix attribute reference
	 */
	public ElementaryRangeReference getMqplAixReference() {
		return mqplAix.getReference();
	}

	/**
	 * Getter for mqplAix attribute.
	 * @return mqplAix attribute
	 */
	public int getMqplAix() {
		return mqplAix.getValue();
	}

	/**
	 * Setter for mqplAix attribute.
	 * @param mqplAix the new value of mqplAix
	 */
	public void setMqplAix(int mqplAix) {
		this.mqplAix.setValue(mqplAix);
	}
	/**
	 * Gets the reference for attribute mqplUnix.
	 * @return the mqplUnix attribute reference
	 */
	public ElementaryRangeReference getMqplUnixReference() {
		return mqplUnix.getReference();
	}

	/**
	 * Getter for mqplUnix attribute.
	 * @return mqplUnix attribute
	 */
	public int getMqplUnix() {
		return mqplUnix.getValue();
	}

	/**
	 * Setter for mqplUnix attribute.
	 * @param mqplUnix the new value of mqplUnix
	 */
	public void setMqplUnix(int mqplUnix) {
		this.mqplUnix.setValue(mqplUnix);
	}
	/**
	 * Gets the reference for attribute mqplOs400.
	 * @return the mqplOs400 attribute reference
	 */
	public ElementaryRangeReference getMqplOs400Reference() {
		return mqplOs400.getReference();
	}

	/**
	 * Getter for mqplOs400 attribute.
	 * @return mqplOs400 attribute
	 */
	public int getMqplOs400() {
		return mqplOs400.getValue();
	}

	/**
	 * Setter for mqplOs400 attribute.
	 * @param mqplOs400 the new value of mqplOs400
	 */
	public void setMqplOs400(int mqplOs400) {
		this.mqplOs400.setValue(mqplOs400);
	}
	/**
	 * Gets the reference for attribute mqplWindows.
	 * @return the mqplWindows attribute reference
	 */
	public ElementaryRangeReference getMqplWindowsReference() {
		return mqplWindows.getReference();
	}

	/**
	 * Getter for mqplWindows attribute.
	 * @return mqplWindows attribute
	 */
	public int getMqplWindows() {
		return mqplWindows.getValue();
	}

	/**
	 * Setter for mqplWindows attribute.
	 * @param mqplWindows the new value of mqplWindows
	 */
	public void setMqplWindows(int mqplWindows) {
		this.mqplWindows.setValue(mqplWindows);
	}
	/**
	 * Gets the reference for attribute mqplWindowsNt.
	 * @return the mqplWindowsNt attribute reference
	 */
	public ElementaryRangeReference getMqplWindowsNtReference() {
		return mqplWindowsNt.getReference();
	}

	/**
	 * Getter for mqplWindowsNt attribute.
	 * @return mqplWindowsNt attribute
	 */
	public int getMqplWindowsNt() {
		return mqplWindowsNt.getValue();
	}

	/**
	 * Setter for mqplWindowsNt attribute.
	 * @param mqplWindowsNt the new value of mqplWindowsNt
	 */
	public void setMqplWindowsNt(int mqplWindowsNt) {
		this.mqplWindowsNt.setValue(mqplWindowsNt);
	}
	/**
	 * Gets the reference for attribute mqplVms.
	 * @return the mqplVms attribute reference
	 */
	public ElementaryRangeReference getMqplVmsReference() {
		return mqplVms.getReference();
	}

	/**
	 * Getter for mqplVms attribute.
	 * @return mqplVms attribute
	 */
	public int getMqplVms() {
		return mqplVms.getValue();
	}

	/**
	 * Setter for mqplVms attribute.
	 * @param mqplVms the new value of mqplVms
	 */
	public void setMqplVms(int mqplVms) {
		this.mqplVms.setValue(mqplVms);
	}
	/**
	 * Gets the reference for attribute mqplNsk.
	 * @return the mqplNsk attribute reference
	 */
	public ElementaryRangeReference getMqplNskReference() {
		return mqplNsk.getReference();
	}

	/**
	 * Getter for mqplNsk attribute.
	 * @return mqplNsk attribute
	 */
	public int getMqplNsk() {
		return mqplNsk.getValue();
	}

	/**
	 * Setter for mqplNsk attribute.
	 * @param mqplNsk the new value of mqplNsk
	 */
	public void setMqplNsk(int mqplNsk) {
		this.mqplNsk.setValue(mqplNsk);
	}
	/**
	 * Gets the reference for attribute mqplNss.
	 * @return the mqplNss attribute reference
	 */
	public ElementaryRangeReference getMqplNssReference() {
		return mqplNss.getReference();
	}

	/**
	 * Getter for mqplNss attribute.
	 * @return mqplNss attribute
	 */
	public int getMqplNss() {
		return mqplNss.getValue();
	}

	/**
	 * Setter for mqplNss attribute.
	 * @param mqplNss the new value of mqplNss
	 */
	public void setMqplNss(int mqplNss) {
		this.mqplNss.setValue(mqplNss);
	}
	/**
	 * Gets the reference for attribute mqplOpenTp1.
	 * @return the mqplOpenTp1 attribute reference
	 */
	public ElementaryRangeReference getMqplOpenTp1Reference() {
		return mqplOpenTp1.getReference();
	}

	/**
	 * Getter for mqplOpenTp1 attribute.
	 * @return mqplOpenTp1 attribute
	 */
	public int getMqplOpenTp1() {
		return mqplOpenTp1.getValue();
	}

	/**
	 * Setter for mqplOpenTp1 attribute.
	 * @param mqplOpenTp1 the new value of mqplOpenTp1
	 */
	public void setMqplOpenTp1(int mqplOpenTp1) {
		this.mqplOpenTp1.setValue(mqplOpenTp1);
	}
	/**
	 * Gets the reference for attribute mqplVm.
	 * @return the mqplVm attribute reference
	 */
	public ElementaryRangeReference getMqplVmReference() {
		return mqplVm.getReference();
	}

	/**
	 * Getter for mqplVm attribute.
	 * @return mqplVm attribute
	 */
	public int getMqplVm() {
		return mqplVm.getValue();
	}

	/**
	 * Setter for mqplVm attribute.
	 * @param mqplVm the new value of mqplVm
	 */
	public void setMqplVm(int mqplVm) {
		this.mqplVm.setValue(mqplVm);
	}
	/**
	 * Gets the reference for attribute mqplTpf.
	 * @return the mqplTpf attribute reference
	 */
	public ElementaryRangeReference getMqplTpfReference() {
		return mqplTpf.getReference();
	}

	/**
	 * Getter for mqplTpf attribute.
	 * @return mqplTpf attribute
	 */
	public int getMqplTpf() {
		return mqplTpf.getValue();
	}

	/**
	 * Setter for mqplTpf attribute.
	 * @param mqplTpf the new value of mqplTpf
	 */
	public void setMqplTpf(int mqplTpf) {
		this.mqplTpf.setValue(mqplTpf);
	}
	/**
	 * Gets the reference for attribute mqplVse.
	 * @return the mqplVse attribute reference
	 */
	public ElementaryRangeReference getMqplVseReference() {
		return mqplVse.getReference();
	}

	/**
	 * Getter for mqplVse attribute.
	 * @return mqplVse attribute
	 */
	public int getMqplVse() {
		return mqplVse.getValue();
	}

	/**
	 * Setter for mqplVse attribute.
	 * @param mqplVse the new value of mqplVse
	 */
	public void setMqplVse(int mqplVse) {
		this.mqplVse.setValue(mqplVse);
	}
	/**
	 * Gets the reference for attribute mqplAppliance.
	 * @return the mqplAppliance attribute reference
	 */
	public ElementaryRangeReference getMqplApplianceReference() {
		return mqplAppliance.getReference();
	}

	/**
	 * Getter for mqplAppliance attribute.
	 * @return mqplAppliance attribute
	 */
	public int getMqplAppliance() {
		return mqplAppliance.getValue();
	}

	/**
	 * Setter for mqplAppliance attribute.
	 * @param mqplAppliance the new value of mqplAppliance
	 */
	public void setMqplAppliance(int mqplAppliance) {
		this.mqplAppliance.setValue(mqplAppliance);
	}
	/**
	 * Gets the reference for attribute mqpropUnrestrictedLength.
	 * @return the mqpropUnrestrictedLength attribute reference
	 */
	public ElementaryRangeReference getMqpropUnrestrictedLengthReference() {
		return mqpropUnrestrictedLength.getReference();
	}

	/**
	 * Getter for mqpropUnrestrictedLength attribute.
	 * @return mqpropUnrestrictedLength attribute
	 */
	public int getMqpropUnrestrictedLength() {
		return mqpropUnrestrictedLength.getValue();
	}

	/**
	 * Setter for mqpropUnrestrictedLength attribute.
	 * @param mqpropUnrestrictedLength the new value of mqpropUnrestrictedLength
	 */
	public void setMqpropUnrestrictedLength(int mqpropUnrestrictedLength) {
		this.mqpropUnrestrictedLength.setValue(mqpropUnrestrictedLength);
	}
	/**
	 * Gets the reference for attribute mqpsmDisabled.
	 * @return the mqpsmDisabled attribute reference
	 */
	public ElementaryRangeReference getMqpsmDisabledReference() {
		return mqpsmDisabled.getReference();
	}

	/**
	 * Getter for mqpsmDisabled attribute.
	 * @return mqpsmDisabled attribute
	 */
	public int getMqpsmDisabled() {
		return mqpsmDisabled.getValue();
	}

	/**
	 * Setter for mqpsmDisabled attribute.
	 * @param mqpsmDisabled the new value of mqpsmDisabled
	 */
	public void setMqpsmDisabled(int mqpsmDisabled) {
		this.mqpsmDisabled.setValue(mqpsmDisabled);
	}
	/**
	 * Gets the reference for attribute mqpsmCompat.
	 * @return the mqpsmCompat attribute reference
	 */
	public ElementaryRangeReference getMqpsmCompatReference() {
		return mqpsmCompat.getReference();
	}

	/**
	 * Getter for mqpsmCompat attribute.
	 * @return mqpsmCompat attribute
	 */
	public int getMqpsmCompat() {
		return mqpsmCompat.getValue();
	}

	/**
	 * Setter for mqpsmCompat attribute.
	 * @param mqpsmCompat the new value of mqpsmCompat
	 */
	public void setMqpsmCompat(int mqpsmCompat) {
		this.mqpsmCompat.setValue(mqpsmCompat);
	}
	/**
	 * Gets the reference for attribute mqpsmEnabled.
	 * @return the mqpsmEnabled attribute reference
	 */
	public ElementaryRangeReference getMqpsmEnabledReference() {
		return mqpsmEnabled.getReference();
	}

	/**
	 * Getter for mqpsmEnabled attribute.
	 * @return mqpsmEnabled attribute
	 */
	public int getMqpsmEnabled() {
		return mqpsmEnabled.getValue();
	}

	/**
	 * Setter for mqpsmEnabled attribute.
	 * @param mqpsmEnabled the new value of mqpsmEnabled
	 */
	public void setMqpsmEnabled(int mqpsmEnabled) {
		this.mqpsmEnabled.setValue(mqpsmEnabled);
	}
	/**
	 * Gets the reference for attribute mqpsclusDisabled.
	 * @return the mqpsclusDisabled attribute reference
	 */
	public ElementaryRangeReference getMqpsclusDisabledReference() {
		return mqpsclusDisabled.getReference();
	}

	/**
	 * Getter for mqpsclusDisabled attribute.
	 * @return mqpsclusDisabled attribute
	 */
	public int getMqpsclusDisabled() {
		return mqpsclusDisabled.getValue();
	}

	/**
	 * Setter for mqpsclusDisabled attribute.
	 * @param mqpsclusDisabled the new value of mqpsclusDisabled
	 */
	public void setMqpsclusDisabled(int mqpsclusDisabled) {
		this.mqpsclusDisabled.setValue(mqpsclusDisabled);
	}
	/**
	 * Gets the reference for attribute mqpsclusEnabled.
	 * @return the mqpsclusEnabled attribute reference
	 */
	public ElementaryRangeReference getMqpsclusEnabledReference() {
		return mqpsclusEnabled.getReference();
	}

	/**
	 * Getter for mqpsclusEnabled attribute.
	 * @return mqpsclusEnabled attribute
	 */
	public int getMqpsclusEnabled() {
		return mqpsclusEnabled.getValue();
	}

	/**
	 * Setter for mqpsclusEnabled attribute.
	 * @param mqpsclusEnabled the new value of mqpsclusEnabled
	 */
	public void setMqpsclusEnabled(int mqpsclusEnabled) {
		this.mqpsclusEnabled.setValue(mqpsclusEnabled);
	}
	/**
	 * Gets the reference for attribute mqqmoptDisabled.
	 * @return the mqqmoptDisabled attribute reference
	 */
	public ElementaryRangeReference getMqqmoptDisabledReference() {
		return mqqmoptDisabled.getReference();
	}

	/**
	 * Getter for mqqmoptDisabled attribute.
	 * @return mqqmoptDisabled attribute
	 */
	public int getMqqmoptDisabled() {
		return mqqmoptDisabled.getValue();
	}

	/**
	 * Setter for mqqmoptDisabled attribute.
	 * @param mqqmoptDisabled the new value of mqqmoptDisabled
	 */
	public void setMqqmoptDisabled(int mqqmoptDisabled) {
		this.mqqmoptDisabled.setValue(mqqmoptDisabled);
	}
	/**
	 * Gets the reference for attribute mqqmoptEnabled.
	 * @return the mqqmoptEnabled attribute reference
	 */
	public ElementaryRangeReference getMqqmoptEnabledReference() {
		return mqqmoptEnabled.getReference();
	}

	/**
	 * Getter for mqqmoptEnabled attribute.
	 * @return mqqmoptEnabled attribute
	 */
	public int getMqqmoptEnabled() {
		return mqqmoptEnabled.getValue();
	}

	/**
	 * Setter for mqqmoptEnabled attribute.
	 * @param mqqmoptEnabled the new value of mqqmoptEnabled
	 */
	public void setMqqmoptEnabled(int mqqmoptEnabled) {
		this.mqqmoptEnabled.setValue(mqqmoptEnabled);
	}
	/**
	 * Gets the reference for attribute mqqmoptReply.
	 * @return the mqqmoptReply attribute reference
	 */
	public ElementaryRangeReference getMqqmoptReplyReference() {
		return mqqmoptReply.getReference();
	}

	/**
	 * Getter for mqqmoptReply attribute.
	 * @return mqqmoptReply attribute
	 */
	public int getMqqmoptReply() {
		return mqqmoptReply.getValue();
	}

	/**
	 * Setter for mqqmoptReply attribute.
	 * @param mqqmoptReply the new value of mqqmoptReply
	 */
	public void setMqqmoptReply(int mqqmoptReply) {
		this.mqqmoptReply.setValue(mqqmoptReply);
	}
	/**
	 * Gets the reference for attribute mqrcvtimeMultiply.
	 * @return the mqrcvtimeMultiply attribute reference
	 */
	public ElementaryRangeReference getMqrcvtimeMultiplyReference() {
		return mqrcvtimeMultiply.getReference();
	}

	/**
	 * Getter for mqrcvtimeMultiply attribute.
	 * @return mqrcvtimeMultiply attribute
	 */
	public int getMqrcvtimeMultiply() {
		return mqrcvtimeMultiply.getValue();
	}

	/**
	 * Setter for mqrcvtimeMultiply attribute.
	 * @param mqrcvtimeMultiply the new value of mqrcvtimeMultiply
	 */
	public void setMqrcvtimeMultiply(int mqrcvtimeMultiply) {
		this.mqrcvtimeMultiply.setValue(mqrcvtimeMultiply);
	}
	/**
	 * Gets the reference for attribute mqrcvtimeAdd.
	 * @return the mqrcvtimeAdd attribute reference
	 */
	public ElementaryRangeReference getMqrcvtimeAddReference() {
		return mqrcvtimeAdd.getReference();
	}

	/**
	 * Getter for mqrcvtimeAdd attribute.
	 * @return mqrcvtimeAdd attribute
	 */
	public int getMqrcvtimeAdd() {
		return mqrcvtimeAdd.getValue();
	}

	/**
	 * Setter for mqrcvtimeAdd attribute.
	 * @param mqrcvtimeAdd the new value of mqrcvtimeAdd
	 */
	public void setMqrcvtimeAdd(int mqrcvtimeAdd) {
		this.mqrcvtimeAdd.setValue(mqrcvtimeAdd);
	}
	/**
	 * Gets the reference for attribute mqrcvtimeEqual.
	 * @return the mqrcvtimeEqual attribute reference
	 */
	public ElementaryRangeReference getMqrcvtimeEqualReference() {
		return mqrcvtimeEqual.getReference();
	}

	/**
	 * Getter for mqrcvtimeEqual attribute.
	 * @return mqrcvtimeEqual attribute
	 */
	public int getMqrcvtimeEqual() {
		return mqrcvtimeEqual.getValue();
	}

	/**
	 * Setter for mqrcvtimeEqual attribute.
	 * @param mqrcvtimeEqual the new value of mqrcvtimeEqual
	 */
	public void setMqrcvtimeEqual(int mqrcvtimeEqual) {
		this.mqrcvtimeEqual.setValue(mqrcvtimeEqual);
	}
	/**
	 * Gets the reference for attribute mqrecordingDisabled.
	 * @return the mqrecordingDisabled attribute reference
	 */
	public ElementaryRangeReference getMqrecordingDisabledReference() {
		return mqrecordingDisabled.getReference();
	}

	/**
	 * Getter for mqrecordingDisabled attribute.
	 * @return mqrecordingDisabled attribute
	 */
	public int getMqrecordingDisabled() {
		return mqrecordingDisabled.getValue();
	}

	/**
	 * Setter for mqrecordingDisabled attribute.
	 * @param mqrecordingDisabled the new value of mqrecordingDisabled
	 */
	public void setMqrecordingDisabled(int mqrecordingDisabled) {
		this.mqrecordingDisabled.setValue(mqrecordingDisabled);
	}
	/**
	 * Gets the reference for attribute mqrecordingQ.
	 * @return the mqrecordingQ attribute reference
	 */
	public ElementaryRangeReference getMqrecordingQReference() {
		return mqrecordingQ.getReference();
	}

	/**
	 * Getter for mqrecordingQ attribute.
	 * @return mqrecordingQ attribute
	 */
	public int getMqrecordingQ() {
		return mqrecordingQ.getValue();
	}

	/**
	 * Setter for mqrecordingQ attribute.
	 * @param mqrecordingQ the new value of mqrecordingQ
	 */
	public void setMqrecordingQ(int mqrecordingQ) {
		this.mqrecordingQ.setValue(mqrecordingQ);
	}
	/**
	 * Gets the reference for attribute mqrecordingMsg.
	 * @return the mqrecordingMsg attribute reference
	 */
	public ElementaryRangeReference getMqrecordingMsgReference() {
		return mqrecordingMsg.getReference();
	}

	/**
	 * Getter for mqrecordingMsg attribute.
	 * @return mqrecordingMsg attribute
	 */
	public int getMqrecordingMsg() {
		return mqrecordingMsg.getValue();
	}

	/**
	 * Setter for mqrecordingMsg attribute.
	 * @param mqrecordingMsg the new value of mqrecordingMsg
	 */
	public void setMqrecordingMsg(int mqrecordingMsg) {
		this.mqrecordingMsg.setValue(mqrecordingMsg);
	}
	/**
	 * Gets the reference for attribute mqscycUpper.
	 * @return the mqscycUpper attribute reference
	 */
	public ElementaryRangeReference getMqscycUpperReference() {
		return mqscycUpper.getReference();
	}

	/**
	 * Getter for mqscycUpper attribute.
	 * @return mqscycUpper attribute
	 */
	public int getMqscycUpper() {
		return mqscycUpper.getValue();
	}

	/**
	 * Setter for mqscycUpper attribute.
	 * @param mqscycUpper the new value of mqscycUpper
	 */
	public void setMqscycUpper(int mqscycUpper) {
		this.mqscycUpper.setValue(mqscycUpper);
	}
	/**
	 * Gets the reference for attribute mqscycMixed.
	 * @return the mqscycMixed attribute reference
	 */
	public ElementaryRangeReference getMqscycMixedReference() {
		return mqscycMixed.getReference();
	}

	/**
	 * Getter for mqscycMixed attribute.
	 * @return mqscycMixed attribute
	 */
	public int getMqscycMixed() {
		return mqscycMixed.getValue();
	}

	/**
	 * Setter for mqscycMixed attribute.
	 * @param mqscycMixed the new value of mqscycMixed
	 */
	public void setMqscycMixed(int mqscycMixed) {
		this.mqscycMixed.setValue(mqscycMixed);
	}
	/**
	 * Gets the reference for attribute mqsqqmUse.
	 * @return the mqsqqmUse attribute reference
	 */
	public ElementaryRangeReference getMqsqqmUseReference() {
		return mqsqqmUse.getReference();
	}

	/**
	 * Getter for mqsqqmUse attribute.
	 * @return mqsqqmUse attribute
	 */
	public int getMqsqqmUse() {
		return mqsqqmUse.getValue();
	}

	/**
	 * Setter for mqsqqmUse attribute.
	 * @param mqsqqmUse the new value of mqsqqmUse
	 */
	public void setMqsqqmUse(int mqsqqmUse) {
		this.mqsqqmUse.setValue(mqsqqmUse);
	}
	/**
	 * Gets the reference for attribute mqsqqmIgnore.
	 * @return the mqsqqmIgnore attribute reference
	 */
	public ElementaryRangeReference getMqsqqmIgnoreReference() {
		return mqsqqmIgnore.getReference();
	}

	/**
	 * Getter for mqsqqmIgnore attribute.
	 * @return mqsqqmIgnore attribute
	 */
	public int getMqsqqmIgnore() {
		return mqsqqmIgnore.getValue();
	}

	/**
	 * Setter for mqsqqmIgnore attribute.
	 * @param mqsqqmIgnore the new value of mqsqqmIgnore
	 */
	public void setMqsqqmIgnore(int mqsqqmIgnore) {
		this.mqsqqmIgnore.setValue(mqsqqmIgnore);
	}
	/**
	 * Gets the reference for attribute mqsslFipsNo.
	 * @return the mqsslFipsNo attribute reference
	 */
	public ElementaryRangeReference getMqsslFipsNoReference() {
		return mqsslFipsNo.getReference();
	}

	/**
	 * Getter for mqsslFipsNo attribute.
	 * @return mqsslFipsNo attribute
	 */
	public int getMqsslFipsNo() {
		return mqsslFipsNo.getValue();
	}

	/**
	 * Setter for mqsslFipsNo attribute.
	 * @param mqsslFipsNo the new value of mqsslFipsNo
	 */
	public void setMqsslFipsNo(int mqsslFipsNo) {
		this.mqsslFipsNo.setValue(mqsslFipsNo);
	}
	/**
	 * Gets the reference for attribute mqsslFipsYes.
	 * @return the mqsslFipsYes attribute reference
	 */
	public ElementaryRangeReference getMqsslFipsYesReference() {
		return mqsslFipsYes.getReference();
	}

	/**
	 * Getter for mqsslFipsYes attribute.
	 * @return mqsslFipsYes attribute
	 */
	public int getMqsslFipsYes() {
		return mqsslFipsYes.getValue();
	}

	/**
	 * Setter for mqsslFipsYes attribute.
	 * @param mqsslFipsYes the new value of mqsslFipsYes
	 */
	public void setMqsslFipsYes(int mqsslFipsYes) {
		this.mqsslFipsYes.setValue(mqsslFipsYes);
	}
	/**
	 * Gets the reference for attribute mqspAvailable.
	 * @return the mqspAvailable attribute reference
	 */
	public ElementaryRangeReference getMqspAvailableReference() {
		return mqspAvailable.getReference();
	}

	/**
	 * Getter for mqspAvailable attribute.
	 * @return mqspAvailable attribute
	 */
	public int getMqspAvailable() {
		return mqspAvailable.getValue();
	}

	/**
	 * Setter for mqspAvailable attribute.
	 * @param mqspAvailable the new value of mqspAvailable
	 */
	public void setMqspAvailable(int mqspAvailable) {
		this.mqspAvailable.setValue(mqspAvailable);
	}
	/**
	 * Gets the reference for attribute mqspNotAvailable.
	 * @return the mqspNotAvailable attribute reference
	 */
	public ElementaryRangeReference getMqspNotAvailableReference() {
		return mqspNotAvailable.getReference();
	}

	/**
	 * Getter for mqspNotAvailable attribute.
	 * @return mqspNotAvailable attribute
	 */
	public int getMqspNotAvailable() {
		return mqspNotAvailable.getValue();
	}

	/**
	 * Setter for mqspNotAvailable attribute.
	 * @param mqspNotAvailable the new value of mqspNotAvailable
	 */
	public void setMqspNotAvailable(int mqspNotAvailable) {
		this.mqspNotAvailable.setValue(mqspNotAvailable);
	}
	/**
	 * Gets the reference for attribute mqsvcControlQMgr.
	 * @return the mqsvcControlQMgr attribute reference
	 */
	public ElementaryRangeReference getMqsvcControlQMgrReference() {
		return mqsvcControlQMgr.getReference();
	}

	/**
	 * Getter for mqsvcControlQMgr attribute.
	 * @return mqsvcControlQMgr attribute
	 */
	public int getMqsvcControlQMgr() {
		return mqsvcControlQMgr.getValue();
	}

	/**
	 * Setter for mqsvcControlQMgr attribute.
	 * @param mqsvcControlQMgr the new value of mqsvcControlQMgr
	 */
	public void setMqsvcControlQMgr(int mqsvcControlQMgr) {
		this.mqsvcControlQMgr.setValue(mqsvcControlQMgr);
	}
	/**
	 * Gets the reference for attribute mqsvcControlQMgrStart.
	 * @return the mqsvcControlQMgrStart attribute reference
	 */
	public ElementaryRangeReference getMqsvcControlQMgrStartReference() {
		return mqsvcControlQMgrStart.getReference();
	}

	/**
	 * Getter for mqsvcControlQMgrStart attribute.
	 * @return mqsvcControlQMgrStart attribute
	 */
	public int getMqsvcControlQMgrStart() {
		return mqsvcControlQMgrStart.getValue();
	}

	/**
	 * Setter for mqsvcControlQMgrStart attribute.
	 * @param mqsvcControlQMgrStart the new value of mqsvcControlQMgrStart
	 */
	public void setMqsvcControlQMgrStart(int mqsvcControlQMgrStart) {
		this.mqsvcControlQMgrStart.setValue(mqsvcControlQMgrStart);
	}
	/**
	 * Gets the reference for attribute mqsvcControlManual.
	 * @return the mqsvcControlManual attribute reference
	 */
	public ElementaryRangeReference getMqsvcControlManualReference() {
		return mqsvcControlManual.getReference();
	}

	/**
	 * Getter for mqsvcControlManual attribute.
	 * @return mqsvcControlManual attribute
	 */
	public int getMqsvcControlManual() {
		return mqsvcControlManual.getValue();
	}

	/**
	 * Setter for mqsvcControlManual attribute.
	 * @param mqsvcControlManual the new value of mqsvcControlManual
	 */
	public void setMqsvcControlManual(int mqsvcControlManual) {
		this.mqsvcControlManual.setValue(mqsvcControlManual);
	}
	/**
	 * Gets the reference for attribute mqsvcStatusStopped.
	 * @return the mqsvcStatusStopped attribute reference
	 */
	public ElementaryRangeReference getMqsvcStatusStoppedReference() {
		return mqsvcStatusStopped.getReference();
	}

	/**
	 * Getter for mqsvcStatusStopped attribute.
	 * @return mqsvcStatusStopped attribute
	 */
	public int getMqsvcStatusStopped() {
		return mqsvcStatusStopped.getValue();
	}

	/**
	 * Setter for mqsvcStatusStopped attribute.
	 * @param mqsvcStatusStopped the new value of mqsvcStatusStopped
	 */
	public void setMqsvcStatusStopped(int mqsvcStatusStopped) {
		this.mqsvcStatusStopped.setValue(mqsvcStatusStopped);
	}
	/**
	 * Gets the reference for attribute mqsvcStatusStarting.
	 * @return the mqsvcStatusStarting attribute reference
	 */
	public ElementaryRangeReference getMqsvcStatusStartingReference() {
		return mqsvcStatusStarting.getReference();
	}

	/**
	 * Getter for mqsvcStatusStarting attribute.
	 * @return mqsvcStatusStarting attribute
	 */
	public int getMqsvcStatusStarting() {
		return mqsvcStatusStarting.getValue();
	}

	/**
	 * Setter for mqsvcStatusStarting attribute.
	 * @param mqsvcStatusStarting the new value of mqsvcStatusStarting
	 */
	public void setMqsvcStatusStarting(int mqsvcStatusStarting) {
		this.mqsvcStatusStarting.setValue(mqsvcStatusStarting);
	}
	/**
	 * Gets the reference for attribute mqsvcStatusRunning.
	 * @return the mqsvcStatusRunning attribute reference
	 */
	public ElementaryRangeReference getMqsvcStatusRunningReference() {
		return mqsvcStatusRunning.getReference();
	}

	/**
	 * Getter for mqsvcStatusRunning attribute.
	 * @return mqsvcStatusRunning attribute
	 */
	public int getMqsvcStatusRunning() {
		return mqsvcStatusRunning.getValue();
	}

	/**
	 * Setter for mqsvcStatusRunning attribute.
	 * @param mqsvcStatusRunning the new value of mqsvcStatusRunning
	 */
	public void setMqsvcStatusRunning(int mqsvcStatusRunning) {
		this.mqsvcStatusRunning.setValue(mqsvcStatusRunning);
	}
	/**
	 * Gets the reference for attribute mqsvcStatusStopping.
	 * @return the mqsvcStatusStopping attribute reference
	 */
	public ElementaryRangeReference getMqsvcStatusStoppingReference() {
		return mqsvcStatusStopping.getReference();
	}

	/**
	 * Getter for mqsvcStatusStopping attribute.
	 * @return mqsvcStatusStopping attribute
	 */
	public int getMqsvcStatusStopping() {
		return mqsvcStatusStopping.getValue();
	}

	/**
	 * Setter for mqsvcStatusStopping attribute.
	 * @param mqsvcStatusStopping the new value of mqsvcStatusStopping
	 */
	public void setMqsvcStatusStopping(int mqsvcStatusStopping) {
		this.mqsvcStatusStopping.setValue(mqsvcStatusStopping);
	}
	/**
	 * Gets the reference for attribute mqsvcStatusRetrying.
	 * @return the mqsvcStatusRetrying attribute reference
	 */
	public ElementaryRangeReference getMqsvcStatusRetryingReference() {
		return mqsvcStatusRetrying.getReference();
	}

	/**
	 * Getter for mqsvcStatusRetrying attribute.
	 * @return mqsvcStatusRetrying attribute
	 */
	public int getMqsvcStatusRetrying() {
		return mqsvcStatusRetrying.getValue();
	}

	/**
	 * Setter for mqsvcStatusRetrying attribute.
	 * @param mqsvcStatusRetrying the new value of mqsvcStatusRetrying
	 */
	public void setMqsvcStatusRetrying(int mqsvcStatusRetrying) {
		this.mqsvcStatusRetrying.setValue(mqsvcStatusRetrying);
	}
	/**
	 * Gets the reference for attribute mqtcpkeepNo.
	 * @return the mqtcpkeepNo attribute reference
	 */
	public ElementaryRangeReference getMqtcpkeepNoReference() {
		return mqtcpkeepNo.getReference();
	}

	/**
	 * Getter for mqtcpkeepNo attribute.
	 * @return mqtcpkeepNo attribute
	 */
	public int getMqtcpkeepNo() {
		return mqtcpkeepNo.getValue();
	}

	/**
	 * Setter for mqtcpkeepNo attribute.
	 * @param mqtcpkeepNo the new value of mqtcpkeepNo
	 */
	public void setMqtcpkeepNo(int mqtcpkeepNo) {
		this.mqtcpkeepNo.setValue(mqtcpkeepNo);
	}
	/**
	 * Gets the reference for attribute mqtcpkeepYes.
	 * @return the mqtcpkeepYes attribute reference
	 */
	public ElementaryRangeReference getMqtcpkeepYesReference() {
		return mqtcpkeepYes.getReference();
	}

	/**
	 * Getter for mqtcpkeepYes attribute.
	 * @return mqtcpkeepYes attribute
	 */
	public int getMqtcpkeepYes() {
		return mqtcpkeepYes.getValue();
	}

	/**
	 * Setter for mqtcpkeepYes attribute.
	 * @param mqtcpkeepYes the new value of mqtcpkeepYes
	 */
	public void setMqtcpkeepYes(int mqtcpkeepYes) {
		this.mqtcpkeepYes.setValue(mqtcpkeepYes);
	}
	/**
	 * Gets the reference for attribute mqtcpstackSingle.
	 * @return the mqtcpstackSingle attribute reference
	 */
	public ElementaryRangeReference getMqtcpstackSingleReference() {
		return mqtcpstackSingle.getReference();
	}

	/**
	 * Getter for mqtcpstackSingle attribute.
	 * @return mqtcpstackSingle attribute
	 */
	public int getMqtcpstackSingle() {
		return mqtcpstackSingle.getValue();
	}

	/**
	 * Setter for mqtcpstackSingle attribute.
	 * @param mqtcpstackSingle the new value of mqtcpstackSingle
	 */
	public void setMqtcpstackSingle(int mqtcpstackSingle) {
		this.mqtcpstackSingle.setValue(mqtcpstackSingle);
	}
	/**
	 * Gets the reference for attribute mqtcpstackMultiple.
	 * @return the mqtcpstackMultiple attribute reference
	 */
	public ElementaryRangeReference getMqtcpstackMultipleReference() {
		return mqtcpstackMultiple.getReference();
	}

	/**
	 * Getter for mqtcpstackMultiple attribute.
	 * @return mqtcpstackMultiple attribute
	 */
	public int getMqtcpstackMultiple() {
		return mqtcpstackMultiple.getValue();
	}

	/**
	 * Setter for mqtcpstackMultiple attribute.
	 * @param mqtcpstackMultiple the new value of mqtcpstackMultiple
	 */
	public void setMqtcpstackMultiple(int mqtcpstackMultiple) {
		this.mqtcpstackMultiple.setValue(mqtcpstackMultiple);
	}
	/**
	 * Gets the reference for attribute mqtraxstrNo.
	 * @return the mqtraxstrNo attribute reference
	 */
	public ElementaryRangeReference getMqtraxstrNoReference() {
		return mqtraxstrNo.getReference();
	}

	/**
	 * Getter for mqtraxstrNo attribute.
	 * @return mqtraxstrNo attribute
	 */
	public int getMqtraxstrNo() {
		return mqtraxstrNo.getValue();
	}

	/**
	 * Setter for mqtraxstrNo attribute.
	 * @param mqtraxstrNo the new value of mqtraxstrNo
	 */
	public void setMqtraxstrNo(int mqtraxstrNo) {
		this.mqtraxstrNo.setValue(mqtraxstrNo);
	}
	/**
	 * Gets the reference for attribute mqtraxstrYes.
	 * @return the mqtraxstrYes attribute reference
	 */
	public ElementaryRangeReference getMqtraxstrYesReference() {
		return mqtraxstrYes.getReference();
	}

	/**
	 * Getter for mqtraxstrYes attribute.
	 * @return mqtraxstrYes attribute
	 */
	public int getMqtraxstrYes() {
		return mqtraxstrYes.getValue();
	}

	/**
	 * Setter for mqtraxstrYes attribute.
	 * @param mqtraxstrYes the new value of mqtraxstrYes
	 */
	public void setMqtraxstrYes(int mqtraxstrYes) {
		this.mqtraxstrYes.setValue(mqtraxstrYes);
	}
	/**
	 * Gets the reference for attribute mqcapNotSupported.
	 * @return the mqcapNotSupported attribute reference
	 */
	public ElementaryRangeReference getMqcapNotSupportedReference() {
		return mqcapNotSupported.getReference();
	}

	/**
	 * Getter for mqcapNotSupported attribute.
	 * @return mqcapNotSupported attribute
	 */
	public int getMqcapNotSupported() {
		return mqcapNotSupported.getValue();
	}

	/**
	 * Setter for mqcapNotSupported attribute.
	 * @param mqcapNotSupported the new value of mqcapNotSupported
	 */
	public void setMqcapNotSupported(int mqcapNotSupported) {
		this.mqcapNotSupported.setValue(mqcapNotSupported);
	}
	/**
	 * Gets the reference for attribute mqcapSupported.
	 * @return the mqcapSupported attribute reference
	 */
	public ElementaryRangeReference getMqcapSupportedReference() {
		return mqcapSupported.getReference();
	}

	/**
	 * Getter for mqcapSupported attribute.
	 * @return mqcapSupported attribute
	 */
	public int getMqcapSupported() {
		return mqcapSupported.getValue();
	}

	/**
	 * Setter for mqcapSupported attribute.
	 * @param mqcapSupported the new value of mqcapSupported
	 */
	public void setMqcapSupported(int mqcapSupported) {
		this.mqcapSupported.setValue(mqcapSupported);
	}
	/**
	 * Gets the reference for attribute mqcapExpired.
	 * @return the mqcapExpired attribute reference
	 */
	public ElementaryRangeReference getMqcapExpiredReference() {
		return mqcapExpired.getReference();
	}

	/**
	 * Getter for mqcapExpired attribute.
	 * @return mqcapExpired attribute
	 */
	public int getMqcapExpired() {
		return mqcapExpired.getValue();
	}

	/**
	 * Setter for mqcapExpired attribute.
	 * @param mqcapExpired the new value of mqcapExpired
	 */
	public void setMqcapExpired(int mqcapExpired) {
		this.mqcapExpired.setValue(mqcapExpired);
	}
	/**
	 * Gets the reference for attribute mqmedimgschedManual.
	 * @return the mqmedimgschedManual attribute reference
	 */
	public ElementaryRangeReference getMqmedimgschedManualReference() {
		return mqmedimgschedManual.getReference();
	}

	/**
	 * Getter for mqmedimgschedManual attribute.
	 * @return mqmedimgschedManual attribute
	 */
	public int getMqmedimgschedManual() {
		return mqmedimgschedManual.getValue();
	}

	/**
	 * Setter for mqmedimgschedManual attribute.
	 * @param mqmedimgschedManual the new value of mqmedimgschedManual
	 */
	public void setMqmedimgschedManual(int mqmedimgschedManual) {
		this.mqmedimgschedManual.setValue(mqmedimgschedManual);
	}
	/**
	 * Gets the reference for attribute mqmedimgschedAuto.
	 * @return the mqmedimgschedAuto attribute reference
	 */
	public ElementaryRangeReference getMqmedimgschedAutoReference() {
		return mqmedimgschedAuto.getReference();
	}

	/**
	 * Getter for mqmedimgschedAuto attribute.
	 * @return mqmedimgschedAuto attribute
	 */
	public int getMqmedimgschedAuto() {
		return mqmedimgschedAuto.getValue();
	}

	/**
	 * Setter for mqmedimgschedAuto attribute.
	 * @param mqmedimgschedAuto the new value of mqmedimgschedAuto
	 */
	public void setMqmedimgschedAuto(int mqmedimgschedAuto) {
		this.mqmedimgschedAuto.setValue(mqmedimgschedAuto);
	}
	/**
	 * Gets the reference for attribute mqmedimgintvlOff.
	 * @return the mqmedimgintvlOff attribute reference
	 */
	public ElementaryRangeReference getMqmedimgintvlOffReference() {
		return mqmedimgintvlOff.getReference();
	}

	/**
	 * Getter for mqmedimgintvlOff attribute.
	 * @return mqmedimgintvlOff attribute
	 */
	public int getMqmedimgintvlOff() {
		return mqmedimgintvlOff.getValue();
	}

	/**
	 * Setter for mqmedimgintvlOff attribute.
	 * @param mqmedimgintvlOff the new value of mqmedimgintvlOff
	 */
	public void setMqmedimgintvlOff(int mqmedimgintvlOff) {
		this.mqmedimgintvlOff.setValue(mqmedimgintvlOff);
	}
	/**
	 * Gets the reference for attribute mqmedimgloglnOff.
	 * @return the mqmedimgloglnOff attribute reference
	 */
	public ElementaryRangeReference getMqmedimgloglnOffReference() {
		return mqmedimgloglnOff.getReference();
	}

	/**
	 * Getter for mqmedimgloglnOff attribute.
	 * @return mqmedimgloglnOff attribute
	 */
	public int getMqmedimgloglnOff() {
		return mqmedimgloglnOff.getValue();
	}

	/**
	 * Setter for mqmedimgloglnOff attribute.
	 * @param mqmedimgloglnOff the new value of mqmedimgloglnOff
	 */
	public void setMqmedimgloglnOff(int mqmedimgloglnOff) {
		this.mqmedimgloglnOff.setValue(mqmedimgloglnOff);
	}
	/**
	 * Gets the reference for attribute mqimgrcovNo.
	 * @return the mqimgrcovNo attribute reference
	 */
	public ElementaryRangeReference getMqimgrcovNoReference() {
		return mqimgrcovNo.getReference();
	}

	/**
	 * Getter for mqimgrcovNo attribute.
	 * @return mqimgrcovNo attribute
	 */
	public int getMqimgrcovNo() {
		return mqimgrcovNo.getValue();
	}

	/**
	 * Setter for mqimgrcovNo attribute.
	 * @param mqimgrcovNo the new value of mqimgrcovNo
	 */
	public void setMqimgrcovNo(int mqimgrcovNo) {
		this.mqimgrcovNo.setValue(mqimgrcovNo);
	}
	/**
	 * Gets the reference for attribute mqimgrcovYes.
	 * @return the mqimgrcovYes attribute reference
	 */
	public ElementaryRangeReference getMqimgrcovYesReference() {
		return mqimgrcovYes.getReference();
	}

	/**
	 * Getter for mqimgrcovYes attribute.
	 * @return mqimgrcovYes attribute
	 */
	public int getMqimgrcovYes() {
		return mqimgrcovYes.getValue();
	}

	/**
	 * Setter for mqimgrcovYes attribute.
	 * @param mqimgrcovYes the new value of mqimgrcovYes
	 */
	public void setMqimgrcovYes(int mqimgrcovYes) {
		this.mqimgrcovYes.setValue(mqimgrcovYes);
	}
	/**
	 * Gets the reference for attribute mqimgrcovAsQMgr.
	 * @return the mqimgrcovAsQMgr attribute reference
	 */
	public ElementaryRangeReference getMqimgrcovAsQMgrReference() {
		return mqimgrcovAsQMgr.getReference();
	}

	/**
	 * Getter for mqimgrcovAsQMgr attribute.
	 * @return mqimgrcovAsQMgr attribute
	 */
	public int getMqimgrcovAsQMgr() {
		return mqimgrcovAsQMgr.getValue();
	}

	/**
	 * Setter for mqimgrcovAsQMgr attribute.
	 * @param mqimgrcovAsQMgr the new value of mqimgrcovAsQMgr
	 */
	public void setMqimgrcovAsQMgr(int mqimgrcovAsQMgr) {
		this.mqimgrcovAsQMgr.setValue(mqimgrcovAsQMgr);
	}
}
