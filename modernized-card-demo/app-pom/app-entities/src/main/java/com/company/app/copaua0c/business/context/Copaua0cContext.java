package com.company.app.copaua0c.business.context;
import com.company.app.copaua0c.business.model.AccountRecord;
import com.company.app.copaua0c.business.model.CardXrefRecord;
import com.company.app.copaua0c.business.model.CmqvMq;
import com.company.app.copaua0c.business.model.CmqvMqadopt;
import com.company.app.copaua0c.business.model.CmqvMqait;
import com.company.app.copaua0c.business.model.CmqvMqba;
import com.company.app.copaua0c.business.model.CmqvMqbmho;
import com.company.app.copaua0c.business.model.CmqvMqbo;
import com.company.app.copaua0c.business.model.CmqvMqcbc;
import com.company.app.copaua0c.business.model.CmqvMqcbd;
import com.company.app.copaua0c.business.model.CmqvMqcfr;
import com.company.app.copaua0c.business.model.CmqvMqcih;
import com.company.app.copaua0c.business.model.CmqvMqcmho;
import com.company.app.copaua0c.business.model.CmqvMqcno;
import com.company.app.copaua0c.business.model.CmqvMqcsp;
import com.company.app.copaua0c.business.model.CmqvMqctlo;
import com.company.app.copaua0c.business.model.CmqvMqdc;
import com.company.app.copaua0c.business.model.CmqvMqdh;
import com.company.app.copaua0c.business.model.CmqvMqdlh;
import com.company.app.copaua0c.business.model.CmqvMqdlv;
import com.company.app.copaua0c.business.model.CmqvMqdmho;
import com.company.app.copaua0c.business.model.CmqvMqdmpo;
import com.company.app.copaua0c.business.model.CmqvMqgmo;
import com.company.app.copaua0c.business.model.CmqvMqhc;
import com.company.app.copaua0c.business.model.CmqvMqhm;
import com.company.app.copaua0c.business.model.CmqvMqho;
import com.company.app.copaua0c.business.model.CmqvMqiih;
import com.company.app.copaua0c.business.model.CmqvMqimpo;
import com.company.app.copaua0c.business.model.CmqvMqmd;
import com.company.app.copaua0c.business.model.CmqvMqmd1;
import com.company.app.copaua0c.business.model.CmqvMqmd2;
import com.company.app.copaua0c.business.model.CmqvMqmde;
import com.company.app.copaua0c.business.model.CmqvMqmhbo;
import com.company.app.copaua0c.business.model.CmqvMqnc;
import com.company.app.copaua0c.business.model.CmqvMqod;
import com.company.app.copaua0c.business.model.CmqvMqoo;
import com.company.app.copaua0c.business.model.CmqvMqop;
import com.company.app.copaua0c.business.model.CmqvMqpd;
import com.company.app.copaua0c.business.model.CmqvMqpmo;
import com.company.app.copaua0c.business.model.CmqvMqqt;
import com.company.app.copaua0c.business.model.CmqvMqrfh;
import com.company.app.copaua0c.business.model.CmqvMqrfh2;
import com.company.app.copaua0c.business.model.CmqvMqrmh;
import com.company.app.copaua0c.business.model.CmqvMqsco;
import com.company.app.copaua0c.business.model.CmqvMqsd;
import com.company.app.copaua0c.business.model.CmqvMqsmpo;
import com.company.app.copaua0c.business.model.CmqvMqso;
import com.company.app.copaua0c.business.model.CmqvMqsr;
import com.company.app.copaua0c.business.model.CmqvMqsro;
import com.company.app.copaua0c.business.model.CmqvMqstat;
import com.company.app.copaua0c.business.model.CmqvMqsts;
import com.company.app.copaua0c.business.model.CmqvMqsvc;
import com.company.app.copaua0c.business.model.CmqvMqtm;
import com.company.app.copaua0c.business.model.CmqvMqtmc;
import com.company.app.copaua0c.business.model.CmqvMqtype;
import com.company.app.copaua0c.business.model.CmqvMqusrc;
import com.company.app.copaua0c.business.model.CmqvMqvs;
import com.company.app.copaua0c.business.model.CmqvMqwih;
import com.company.app.copaua0c.business.model.CmqvMqxqh;
import com.company.app.copaua0c.business.model.CustomerRecord;
import com.company.app.copaua0c.business.model.Dfhcommarea;
import com.company.app.copaua0c.business.model.Dfheiblk;
import com.company.app.copaua0c.business.model.DibMask;
import com.company.app.copaua0c.business.model.ErrorLogRecord;
import com.company.app.copaua0c.business.model.MqmConstants;
import com.company.app.copaua0c.business.model.MqmGetMessageOptions;
import com.company.app.copaua0c.business.model.MqmMdReply;
import com.company.app.copaua0c.business.model.MqmMdRequest;
import com.company.app.copaua0c.business.model.MqmOdReply;
import com.company.app.copaua0c.business.model.MqmOdRequest;
import com.company.app.copaua0c.business.model.MqmPutMessageOptions;
import com.company.app.copaua0c.business.model.MqmTriggerData;
import com.company.app.copaua0c.business.model.PendingAuthDetails;
import com.company.app.copaua0c.business.model.PendingAuthRequest;
import com.company.app.copaua0c.business.model.PendingAuthResponse;
import com.company.app.copaua0c.business.model.PendingAuthSummary;
import com.company.app.copaua0c.business.model.W01Bufflen;
import com.company.app.copaua0c.business.model.W01Datalen;
import com.company.app.copaua0c.business.model.W01GetBuffer;
import com.company.app.copaua0c.business.model.W01HconnRequest;
import com.company.app.copaua0c.business.model.W01HobjRequest;
import com.company.app.copaua0c.business.model.W02Bufflen;
import com.company.app.copaua0c.business.model.W02Datalen;
import com.company.app.copaua0c.business.model.W02HconnReply;
import com.company.app.copaua0c.business.model.W02PutBuffer;
import com.company.app.copaua0c.business.model.WsImsVariables;
import com.company.app.copaua0c.business.model.WsSwitches;
import com.company.app.copaua0c.business.model.WsVariables;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import com.netfective.bluage.gapwalk.rt.utils.EntityUtils;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context Copaua0cContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'dibMask' field, <br>uml entity: com.company.app.copaua0c.business.model.DibMask
 * <br></p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.copaua0c.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'wsImsVariables' field, <br>uml entity: com.company.app.copaua0c.business.model.WsImsVariables
 * <br></p>
 * 
 * <p>About 'w01HconnRequest' field, <br>uml entity: com.company.app.copaua0c.business.model.W01HconnRequest
 * <br></p>
 * 
 * <p>About 'w01HobjRequest' field, <br>uml entity: com.company.app.copaua0c.business.model.W01HobjRequest
 * <br></p>
 * 
 * <p>About 'w01Bufflen' field, <br>uml entity: com.company.app.copaua0c.business.model.W01Bufflen
 * <br></p>
 * 
 * <p>About 'w01Datalen' field, <br>uml entity: com.company.app.copaua0c.business.model.W01Datalen
 * <br></p>
 * 
 * <p>About 'w01GetBuffer' field, <br>uml entity: com.company.app.copaua0c.business.model.W01GetBuffer
 * <br></p>
 * 
 * <p>About 'w02HconnReply' field, <br>uml entity: com.company.app.copaua0c.business.model.W02HconnReply
 * <br></p>
 * 
 * <p>About 'w02Bufflen' field, <br>uml entity: com.company.app.copaua0c.business.model.W02Bufflen
 * <br></p>
 * 
 * <p>About 'w02Datalen' field, <br>uml entity: com.company.app.copaua0c.business.model.W02Datalen
 * <br></p>
 * 
 * <p>About 'w02PutBuffer' field, <br>uml entity: com.company.app.copaua0c.business.model.W02PutBuffer
 * <br></p>
 * 
 * <p>About 'wsSwitches' field, <br>uml entity: com.company.app.copaua0c.business.model.WsSwitches
 * <br></p>
 * 
 * <p>About 'mqmOdRequest' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmOdRequest
 * <br></p>
 * 
 * <p>About 'mqmMdRequest' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmMdRequest
 * <br></p>
 * 
 * <p>About 'mqmOdReply' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmOdReply
 * <br></p>
 * 
 * <p>About 'mqmMdReply' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmMdReply
 * <br></p>
 * 
 * <p>About 'mqmConstants' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmConstants
 * <br></p>
 * 
 * <p>About 'cmqvMqait' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqait
 * <br></p>
 * 
 * <p>About 'cmqvMqbmho' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqbmho
 * <br></p>
 * 
 * <p>About 'cmqvMqbo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqbo
 * <br></p>
 * 
 * <p>About 'cmqvMqcbc' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqcbc
 * <br></p>
 * 
 * <p>About 'cmqvMqcbd' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqcbd
 * <br></p>
 * 
 * <p>About 'cmqvMqvs' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqvs
 * <br></p>
 * 
 * <p>About 'cmqvMqcih' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqcih
 * <br></p>
 * 
 * <p>About 'cmqvMqcmho' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqcmho
 * <br></p>
 * 
 * <p>About 'cmqvMqctlo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqctlo
 * <br></p>
 * 
 * <p>About 'cmqvMqsco' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqsco
 * <br></p>
 * 
 * <p>About 'cmqvMqcsp' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqcsp
 * <br></p>
 * 
 * <p>About 'cmqvMqcno' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqcno
 * <br></p>
 * 
 * <p>About 'cmqvMqdh' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqdh
 * <br></p>
 * 
 * <p>About 'cmqvMqdlh' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqdlh
 * <br></p>
 * 
 * <p>About 'cmqvMqdmho' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqdmho
 * <br></p>
 * 
 * <p>About 'cmqvMqdmpo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqdmpo
 * <br></p>
 * 
 * <p>About 'cmqvMqgmo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqgmo
 * <br></p>
 * 
 * <p>About 'cmqvMqiih' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqiih
 * <br></p>
 * 
 * <p>About 'cmqvMqimpo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqimpo
 * <br></p>
 * 
 * <p>About 'cmqvMqmd' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqmd
 * <br></p>
 * 
 * <p>About 'cmqvMqmde' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqmde
 * <br></p>
 * 
 * <p>About 'cmqvMqmd1' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqmd1
 * <br></p>
 * 
 * <p>About 'cmqvMqmd2' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqmd2
 * <br></p>
 * 
 * <p>About 'cmqvMqmhbo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqmhbo
 * <br></p>
 * 
 * <p>About 'cmqvMqod' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqod
 * <br></p>
 * 
 * <p>About 'cmqvMqpd' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqpd
 * <br></p>
 * 
 * <p>About 'cmqvMqpmo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqpmo
 * <br></p>
 * 
 * <p>About 'cmqvMqrfh' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqrfh
 * <br></p>
 * 
 * <p>About 'cmqvMqrfh2' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqrfh2
 * <br></p>
 * 
 * <p>About 'cmqvMqrmh' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqrmh
 * <br></p>
 * 
 * <p>About 'cmqvMqsd' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqsd
 * <br></p>
 * 
 * <p>About 'cmqvMqsmpo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqsmpo
 * <br></p>
 * 
 * <p>About 'cmqvMqsro' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqsro
 * <br></p>
 * 
 * <p>About 'cmqvMqsts' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqsts
 * <br></p>
 * 
 * <p>About 'cmqvMqtm' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqtm
 * <br></p>
 * 
 * <p>About 'cmqvMqtmc' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqtmc
 * <br></p>
 * 
 * <p>About 'cmqvMqwih' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqwih
 * <br></p>
 * 
 * <p>About 'cmqvMqxqh' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqxqh
 * <br></p>
 * 
 * <p>About 'cmqvMqhc' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqhc
 * <br></p>
 * 
 * <p>About 'cmqvMqqt' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqqt
 * <br></p>
 * 
 * <p>About 'cmqvMqnc' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqnc
 * <br></p>
 * 
 * <p>About 'cmqvMqcfr' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqcfr
 * <br></p>
 * 
 * <p>About 'cmqvMqsvc' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqsvc
 * <br></p>
 * 
 * <p>About 'cmqvMqadopt' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqadopt
 * <br></p>
 * 
 * <p>About 'cmqvMqdlv' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqdlv
 * <br></p>
 * 
 * <p>About 'cmqvMqdc' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqdc
 * <br></p>
 * 
 * <p>About 'cmqvMqusrc' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqusrc
 * <br></p>
 * 
 * <p>About 'cmqvMqho' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqho
 * <br></p>
 * 
 * <p>About 'cmqvMqop' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqop
 * <br></p>
 * 
 * <p>About 'cmqvMqhm' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqhm
 * <br></p>
 * 
 * <p>About 'cmqvMqba' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqba
 * <br></p>
 * 
 * <p>About 'cmqvMqoo' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqoo
 * <br></p>
 * 
 * <p>About 'cmqvMqtype' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqtype
 * <br></p>
 * 
 * <p>About 'cmqvMqstat' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqstat
 * <br></p>
 * 
 * <p>About 'cmqvMqso' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqso
 * <br></p>
 * 
 * <p>About 'cmqvMqsr' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMqsr
 * <br></p>
 * 
 * <p>About 'cmqvMq' field, <br>uml entity: com.company.app.copaua0c.business.model.CmqvMq
 * <br></p>
 * 
 * <p>About 'mqmTriggerData' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmTriggerData
 * <br></p>
 * 
 * <p>About 'mqmPutMessageOptions' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmPutMessageOptions
 * <br></p>
 * 
 * <p>About 'mqmGetMessageOptions' field, <br>uml entity: com.company.app.copaua0c.business.model.MqmGetMessageOptions
 * <br></p>
 * 
 * <p>About 'pendingAuthRequest' field, <br>uml entity: com.company.app.copaua0c.business.model.PendingAuthRequest
 * <br></p>
 * 
 * <p>About 'pendingAuthResponse' field, <br>uml entity: com.company.app.copaua0c.business.model.PendingAuthResponse
 * <br></p>
 * 
 * <p>About 'errorLogRecord' field, <br>uml entity: com.company.app.copaua0c.business.model.ErrorLogRecord
 * <br></p>
 * 
 * <p>About 'pendingAuthSummary' field, <br>uml entity: com.company.app.copaua0c.business.model.PendingAuthSummary
 * <br></p>
 * 
 * <p>About 'pendingAuthDetails' field, <br>uml entity: com.company.app.copaua0c.business.model.PendingAuthDetails
 * <br></p>
 * 
 * <p>About 'cardXrefRecord' field, <br>uml entity: com.company.app.copaua0c.business.model.CardXrefRecord
 * <br></p>
 * 
 * <p>About 'accountRecord' field, <br>uml entity: com.company.app.copaua0c.business.model.AccountRecord
 * <br></p>
 * 
 * <p>About 'customerRecord' field, <br>uml entity: com.company.app.copaua0c.business.model.CustomerRecord
 * <br></p>
 * 
 * <p>About 'dfheiblk' field, <br>uml entity: com.company.app.copaua0c.business.model.Dfheiblk
 * <br></p>
 * 
 * <p>About 'dfhcommarea' field, <br>uml entity: com.company.app.copaua0c.business.model.Dfhcommarea
 * <br></p>
 * 
 */
@Component("com.company.app.copaua0c.business.context.Copaua0cContext")
@Lazy
@Scope("prototype")
public class Copaua0cContext extends JicsRuntimeContext {
	
	private DibMask dibMask;
	private WsVariables wsVariables;
	private WsImsVariables wsImsVariables;
	private W01HconnRequest w01HconnRequest;
	private W01HobjRequest w01HobjRequest;
	private W01Bufflen w01Bufflen;
	private W01Datalen w01Datalen;
	private W01GetBuffer w01GetBuffer;
	private W02HconnReply w02HconnReply;
	private W02Bufflen w02Bufflen;
	private W02Datalen w02Datalen;
	private W02PutBuffer w02PutBuffer;
	private WsSwitches wsSwitches;
	private MqmOdRequest mqmOdRequest;
	private MqmMdRequest mqmMdRequest;
	private MqmOdReply mqmOdReply;
	private MqmMdReply mqmMdReply;
	private MqmConstants mqmConstants;
	private CmqvMqait cmqvMqait;
	private CmqvMqbmho cmqvMqbmho;
	private CmqvMqbo cmqvMqbo;
	private CmqvMqcbc cmqvMqcbc;
	private CmqvMqcbd cmqvMqcbd;
	private CmqvMqvs cmqvMqvs;
	private CmqvMqcih cmqvMqcih;
	private CmqvMqcmho cmqvMqcmho;
	private CmqvMqctlo cmqvMqctlo;
	private CmqvMqsco cmqvMqsco;
	private CmqvMqcsp cmqvMqcsp;
	private CmqvMqcno cmqvMqcno;
	private CmqvMqdh cmqvMqdh;
	private CmqvMqdlh cmqvMqdlh;
	private CmqvMqdmho cmqvMqdmho;
	private CmqvMqdmpo cmqvMqdmpo;
	private CmqvMqgmo cmqvMqgmo;
	private CmqvMqiih cmqvMqiih;
	private CmqvMqimpo cmqvMqimpo;
	private CmqvMqmd cmqvMqmd;
	private CmqvMqmde cmqvMqmde;
	private CmqvMqmd1 cmqvMqmd1;
	private CmqvMqmd2 cmqvMqmd2;
	private CmqvMqmhbo cmqvMqmhbo;
	private CmqvMqod cmqvMqod;
	private CmqvMqpd cmqvMqpd;
	private CmqvMqpmo cmqvMqpmo;
	private CmqvMqrfh cmqvMqrfh;
	private CmqvMqrfh2 cmqvMqrfh2;
	private CmqvMqrmh cmqvMqrmh;
	private CmqvMqsd cmqvMqsd;
	private CmqvMqsmpo cmqvMqsmpo;
	private CmqvMqsro cmqvMqsro;
	private CmqvMqsts cmqvMqsts;
	private CmqvMqtm cmqvMqtm;
	private CmqvMqtmc cmqvMqtmc;
	private CmqvMqwih cmqvMqwih;
	private CmqvMqxqh cmqvMqxqh;
	private CmqvMqhc cmqvMqhc;
	private CmqvMqqt cmqvMqqt;
	private CmqvMqnc cmqvMqnc;
	private CmqvMqcfr cmqvMqcfr;
	private CmqvMqsvc cmqvMqsvc;
	private CmqvMqadopt cmqvMqadopt;
	private CmqvMqdlv cmqvMqdlv;
	private CmqvMqdc cmqvMqdc;
	private CmqvMqusrc cmqvMqusrc;
	private CmqvMqho cmqvMqho;
	private CmqvMqop cmqvMqop;
	private CmqvMqhm cmqvMqhm;
	private CmqvMqba cmqvMqba;
	private CmqvMqoo cmqvMqoo;
	private CmqvMqtype cmqvMqtype;
	private CmqvMqstat cmqvMqstat;
	private CmqvMqso cmqvMqso;
	private CmqvMqsr cmqvMqsr;
	private CmqvMq cmqvMq;
	private MqmTriggerData mqmTriggerData;
	private MqmPutMessageOptions mqmPutMessageOptions;
	private MqmGetMessageOptions mqmGetMessageOptions;
	private PendingAuthRequest pendingAuthRequest;
	private PendingAuthResponse pendingAuthResponse;
	private ErrorLogRecord errorLogRecord;
	private PendingAuthSummary pendingAuthSummary;
	private PendingAuthDetails pendingAuthDetails;
	private CardXrefRecord cardXrefRecord;
	private AccountRecord accountRecord;
	private CustomerRecord customerRecord;
	private Dfheiblk dfheiblk;
	private Dfhcommarea dfhcommarea;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public Copaua0cContext (@Qualifier("Copaua0cContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
	}
	
	

	/**
	 * Getter for dibMask.
	 * @return the dibMask
	 */
	public DibMask getDibMask() {
		return this.dibMask;
	}

	/**
	 * Setter for dibMask.
	 * @param reference the new value for dibMask
	 */
	public void setDibMask(RangeReference reference) {
		this.dibMask.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsVariables.
	 * @return the wsVariables
	 */
	public WsVariables getWsVariables() {
		return this.wsVariables;
	}

	/**
	 * Setter for wsVariables.
	 * @param reference the new value for wsVariables
	 */
	public void setWsVariables(RangeReference reference) {
		this.wsVariables.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsImsVariables.
	 * @return the wsImsVariables
	 */
	public WsImsVariables getWsImsVariables() {
		return this.wsImsVariables;
	}

	/**
	 * Setter for wsImsVariables.
	 * @param reference the new value for wsImsVariables
	 */
	public void setWsImsVariables(RangeReference reference) {
		this.wsImsVariables.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w01HconnRequest.
	 * @return the w01HconnRequest
	 */
	public W01HconnRequest getW01HconnRequest() {
		return this.w01HconnRequest;
	}

	/**
	 * Setter for w01HconnRequest.
	 * @param reference the new value for w01HconnRequest
	 */
	public void setW01HconnRequest(RangeReference reference) {
		this.w01HconnRequest.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w01HobjRequest.
	 * @return the w01HobjRequest
	 */
	public W01HobjRequest getW01HobjRequest() {
		return this.w01HobjRequest;
	}

	/**
	 * Setter for w01HobjRequest.
	 * @param reference the new value for w01HobjRequest
	 */
	public void setW01HobjRequest(RangeReference reference) {
		this.w01HobjRequest.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w01Bufflen.
	 * @return the w01Bufflen
	 */
	public W01Bufflen getW01Bufflen() {
		return this.w01Bufflen;
	}

	/**
	 * Setter for w01Bufflen.
	 * @param reference the new value for w01Bufflen
	 */
	public void setW01Bufflen(RangeReference reference) {
		this.w01Bufflen.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w01Datalen.
	 * @return the w01Datalen
	 */
	public W01Datalen getW01Datalen() {
		return this.w01Datalen;
	}

	/**
	 * Setter for w01Datalen.
	 * @param reference the new value for w01Datalen
	 */
	public void setW01Datalen(RangeReference reference) {
		this.w01Datalen.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w01GetBuffer.
	 * @return the w01GetBuffer
	 */
	public W01GetBuffer getW01GetBuffer() {
		return this.w01GetBuffer;
	}

	/**
	 * Setter for w01GetBuffer.
	 * @param reference the new value for w01GetBuffer
	 */
	public void setW01GetBuffer(RangeReference reference) {
		this.w01GetBuffer.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w02HconnReply.
	 * @return the w02HconnReply
	 */
	public W02HconnReply getW02HconnReply() {
		return this.w02HconnReply;
	}

	/**
	 * Setter for w02HconnReply.
	 * @param reference the new value for w02HconnReply
	 */
	public void setW02HconnReply(RangeReference reference) {
		this.w02HconnReply.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w02Bufflen.
	 * @return the w02Bufflen
	 */
	public W02Bufflen getW02Bufflen() {
		return this.w02Bufflen;
	}

	/**
	 * Setter for w02Bufflen.
	 * @param reference the new value for w02Bufflen
	 */
	public void setW02Bufflen(RangeReference reference) {
		this.w02Bufflen.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w02Datalen.
	 * @return the w02Datalen
	 */
	public W02Datalen getW02Datalen() {
		return this.w02Datalen;
	}

	/**
	 * Setter for w02Datalen.
	 * @param reference the new value for w02Datalen
	 */
	public void setW02Datalen(RangeReference reference) {
		this.w02Datalen.setBytes(reference.getBytes());
	}

	/**
	 * Getter for w02PutBuffer.
	 * @return the w02PutBuffer
	 */
	public W02PutBuffer getW02PutBuffer() {
		return this.w02PutBuffer;
	}

	/**
	 * Setter for w02PutBuffer.
	 * @param reference the new value for w02PutBuffer
	 */
	public void setW02PutBuffer(RangeReference reference) {
		this.w02PutBuffer.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsSwitches.
	 * @return the wsSwitches
	 */
	public WsSwitches getWsSwitches() {
		return this.wsSwitches;
	}

	/**
	 * Setter for wsSwitches.
	 * @param reference the new value for wsSwitches
	 */
	public void setWsSwitches(RangeReference reference) {
		this.wsSwitches.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmOdRequest.
	 * @return the mqmOdRequest
	 */
	public MqmOdRequest getMqmOdRequest() {
		return this.mqmOdRequest;
	}

	/**
	 * Setter for mqmOdRequest.
	 * @param reference the new value for mqmOdRequest
	 */
	public void setMqmOdRequest(RangeReference reference) {
		this.mqmOdRequest.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmMdRequest.
	 * @return the mqmMdRequest
	 */
	public MqmMdRequest getMqmMdRequest() {
		return this.mqmMdRequest;
	}

	/**
	 * Setter for mqmMdRequest.
	 * @param reference the new value for mqmMdRequest
	 */
	public void setMqmMdRequest(RangeReference reference) {
		this.mqmMdRequest.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmOdReply.
	 * @return the mqmOdReply
	 */
	public MqmOdReply getMqmOdReply() {
		return this.mqmOdReply;
	}

	/**
	 * Setter for mqmOdReply.
	 * @param reference the new value for mqmOdReply
	 */
	public void setMqmOdReply(RangeReference reference) {
		this.mqmOdReply.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmMdReply.
	 * @return the mqmMdReply
	 */
	public MqmMdReply getMqmMdReply() {
		return this.mqmMdReply;
	}

	/**
	 * Setter for mqmMdReply.
	 * @param reference the new value for mqmMdReply
	 */
	public void setMqmMdReply(RangeReference reference) {
		this.mqmMdReply.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmConstants.
	 * @return the mqmConstants
	 */
	public MqmConstants getMqmConstants() {
		return this.mqmConstants;
	}

	/**
	 * Setter for mqmConstants.
	 * @param reference the new value for mqmConstants
	 */
	public void setMqmConstants(RangeReference reference) {
		this.mqmConstants.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqait.
	 * @return the cmqvMqait
	 */
	public CmqvMqait getCmqvMqait() {
		return this.cmqvMqait;
	}

	/**
	 * Setter for cmqvMqait.
	 * @param reference the new value for cmqvMqait
	 */
	public void setCmqvMqait(RangeReference reference) {
		this.cmqvMqait.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqbmho.
	 * @return the cmqvMqbmho
	 */
	public CmqvMqbmho getCmqvMqbmho() {
		return this.cmqvMqbmho;
	}

	/**
	 * Setter for cmqvMqbmho.
	 * @param reference the new value for cmqvMqbmho
	 */
	public void setCmqvMqbmho(RangeReference reference) {
		this.cmqvMqbmho.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqbo.
	 * @return the cmqvMqbo
	 */
	public CmqvMqbo getCmqvMqbo() {
		return this.cmqvMqbo;
	}

	/**
	 * Setter for cmqvMqbo.
	 * @param reference the new value for cmqvMqbo
	 */
	public void setCmqvMqbo(RangeReference reference) {
		this.cmqvMqbo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqcbc.
	 * @return the cmqvMqcbc
	 */
	public CmqvMqcbc getCmqvMqcbc() {
		return this.cmqvMqcbc;
	}

	/**
	 * Setter for cmqvMqcbc.
	 * @param reference the new value for cmqvMqcbc
	 */
	public void setCmqvMqcbc(RangeReference reference) {
		this.cmqvMqcbc.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqcbd.
	 * @return the cmqvMqcbd
	 */
	public CmqvMqcbd getCmqvMqcbd() {
		return this.cmqvMqcbd;
	}

	/**
	 * Setter for cmqvMqcbd.
	 * @param reference the new value for cmqvMqcbd
	 */
	public void setCmqvMqcbd(RangeReference reference) {
		this.cmqvMqcbd.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqvs.
	 * @return the cmqvMqvs
	 */
	public CmqvMqvs getCmqvMqvs() {
		return this.cmqvMqvs;
	}

	/**
	 * Setter for cmqvMqvs.
	 * @param reference the new value for cmqvMqvs
	 */
	public void setCmqvMqvs(RangeReference reference) {
		this.cmqvMqvs.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqcih.
	 * @return the cmqvMqcih
	 */
	public CmqvMqcih getCmqvMqcih() {
		return this.cmqvMqcih;
	}

	/**
	 * Setter for cmqvMqcih.
	 * @param reference the new value for cmqvMqcih
	 */
	public void setCmqvMqcih(RangeReference reference) {
		this.cmqvMqcih.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqcmho.
	 * @return the cmqvMqcmho
	 */
	public CmqvMqcmho getCmqvMqcmho() {
		return this.cmqvMqcmho;
	}

	/**
	 * Setter for cmqvMqcmho.
	 * @param reference the new value for cmqvMqcmho
	 */
	public void setCmqvMqcmho(RangeReference reference) {
		this.cmqvMqcmho.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqctlo.
	 * @return the cmqvMqctlo
	 */
	public CmqvMqctlo getCmqvMqctlo() {
		return this.cmqvMqctlo;
	}

	/**
	 * Setter for cmqvMqctlo.
	 * @param reference the new value for cmqvMqctlo
	 */
	public void setCmqvMqctlo(RangeReference reference) {
		this.cmqvMqctlo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqsco.
	 * @return the cmqvMqsco
	 */
	public CmqvMqsco getCmqvMqsco() {
		return this.cmqvMqsco;
	}

	/**
	 * Setter for cmqvMqsco.
	 * @param reference the new value for cmqvMqsco
	 */
	public void setCmqvMqsco(RangeReference reference) {
		this.cmqvMqsco.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqcsp.
	 * @return the cmqvMqcsp
	 */
	public CmqvMqcsp getCmqvMqcsp() {
		return this.cmqvMqcsp;
	}

	/**
	 * Setter for cmqvMqcsp.
	 * @param reference the new value for cmqvMqcsp
	 */
	public void setCmqvMqcsp(RangeReference reference) {
		this.cmqvMqcsp.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqcno.
	 * @return the cmqvMqcno
	 */
	public CmqvMqcno getCmqvMqcno() {
		return this.cmqvMqcno;
	}

	/**
	 * Setter for cmqvMqcno.
	 * @param reference the new value for cmqvMqcno
	 */
	public void setCmqvMqcno(RangeReference reference) {
		this.cmqvMqcno.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqdh.
	 * @return the cmqvMqdh
	 */
	public CmqvMqdh getCmqvMqdh() {
		return this.cmqvMqdh;
	}

	/**
	 * Setter for cmqvMqdh.
	 * @param reference the new value for cmqvMqdh
	 */
	public void setCmqvMqdh(RangeReference reference) {
		this.cmqvMqdh.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqdlh.
	 * @return the cmqvMqdlh
	 */
	public CmqvMqdlh getCmqvMqdlh() {
		return this.cmqvMqdlh;
	}

	/**
	 * Setter for cmqvMqdlh.
	 * @param reference the new value for cmqvMqdlh
	 */
	public void setCmqvMqdlh(RangeReference reference) {
		this.cmqvMqdlh.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqdmho.
	 * @return the cmqvMqdmho
	 */
	public CmqvMqdmho getCmqvMqdmho() {
		return this.cmqvMqdmho;
	}

	/**
	 * Setter for cmqvMqdmho.
	 * @param reference the new value for cmqvMqdmho
	 */
	public void setCmqvMqdmho(RangeReference reference) {
		this.cmqvMqdmho.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqdmpo.
	 * @return the cmqvMqdmpo
	 */
	public CmqvMqdmpo getCmqvMqdmpo() {
		return this.cmqvMqdmpo;
	}

	/**
	 * Setter for cmqvMqdmpo.
	 * @param reference the new value for cmqvMqdmpo
	 */
	public void setCmqvMqdmpo(RangeReference reference) {
		this.cmqvMqdmpo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqgmo.
	 * @return the cmqvMqgmo
	 */
	public CmqvMqgmo getCmqvMqgmo() {
		return this.cmqvMqgmo;
	}

	/**
	 * Setter for cmqvMqgmo.
	 * @param reference the new value for cmqvMqgmo
	 */
	public void setCmqvMqgmo(RangeReference reference) {
		this.cmqvMqgmo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqiih.
	 * @return the cmqvMqiih
	 */
	public CmqvMqiih getCmqvMqiih() {
		return this.cmqvMqiih;
	}

	/**
	 * Setter for cmqvMqiih.
	 * @param reference the new value for cmqvMqiih
	 */
	public void setCmqvMqiih(RangeReference reference) {
		this.cmqvMqiih.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqimpo.
	 * @return the cmqvMqimpo
	 */
	public CmqvMqimpo getCmqvMqimpo() {
		return this.cmqvMqimpo;
	}

	/**
	 * Setter for cmqvMqimpo.
	 * @param reference the new value for cmqvMqimpo
	 */
	public void setCmqvMqimpo(RangeReference reference) {
		this.cmqvMqimpo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqmd.
	 * @return the cmqvMqmd
	 */
	public CmqvMqmd getCmqvMqmd() {
		return this.cmqvMqmd;
	}

	/**
	 * Setter for cmqvMqmd.
	 * @param reference the new value for cmqvMqmd
	 */
	public void setCmqvMqmd(RangeReference reference) {
		this.cmqvMqmd.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqmde.
	 * @return the cmqvMqmde
	 */
	public CmqvMqmde getCmqvMqmde() {
		return this.cmqvMqmde;
	}

	/**
	 * Setter for cmqvMqmde.
	 * @param reference the new value for cmqvMqmde
	 */
	public void setCmqvMqmde(RangeReference reference) {
		this.cmqvMqmde.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqmd1.
	 * @return the cmqvMqmd1
	 */
	public CmqvMqmd1 getCmqvMqmd1() {
		return this.cmqvMqmd1;
	}

	/**
	 * Setter for cmqvMqmd1.
	 * @param reference the new value for cmqvMqmd1
	 */
	public void setCmqvMqmd1(RangeReference reference) {
		this.cmqvMqmd1.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqmd2.
	 * @return the cmqvMqmd2
	 */
	public CmqvMqmd2 getCmqvMqmd2() {
		return this.cmqvMqmd2;
	}

	/**
	 * Setter for cmqvMqmd2.
	 * @param reference the new value for cmqvMqmd2
	 */
	public void setCmqvMqmd2(RangeReference reference) {
		this.cmqvMqmd2.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqmhbo.
	 * @return the cmqvMqmhbo
	 */
	public CmqvMqmhbo getCmqvMqmhbo() {
		return this.cmqvMqmhbo;
	}

	/**
	 * Setter for cmqvMqmhbo.
	 * @param reference the new value for cmqvMqmhbo
	 */
	public void setCmqvMqmhbo(RangeReference reference) {
		this.cmqvMqmhbo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqod.
	 * @return the cmqvMqod
	 */
	public CmqvMqod getCmqvMqod() {
		return this.cmqvMqod;
	}

	/**
	 * Setter for cmqvMqod.
	 * @param reference the new value for cmqvMqod
	 */
	public void setCmqvMqod(RangeReference reference) {
		this.cmqvMqod.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqpd.
	 * @return the cmqvMqpd
	 */
	public CmqvMqpd getCmqvMqpd() {
		return this.cmqvMqpd;
	}

	/**
	 * Setter for cmqvMqpd.
	 * @param reference the new value for cmqvMqpd
	 */
	public void setCmqvMqpd(RangeReference reference) {
		this.cmqvMqpd.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqpmo.
	 * @return the cmqvMqpmo
	 */
	public CmqvMqpmo getCmqvMqpmo() {
		return this.cmqvMqpmo;
	}

	/**
	 * Setter for cmqvMqpmo.
	 * @param reference the new value for cmqvMqpmo
	 */
	public void setCmqvMqpmo(RangeReference reference) {
		this.cmqvMqpmo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqrfh.
	 * @return the cmqvMqrfh
	 */
	public CmqvMqrfh getCmqvMqrfh() {
		return this.cmqvMqrfh;
	}

	/**
	 * Setter for cmqvMqrfh.
	 * @param reference the new value for cmqvMqrfh
	 */
	public void setCmqvMqrfh(RangeReference reference) {
		this.cmqvMqrfh.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqrfh2.
	 * @return the cmqvMqrfh2
	 */
	public CmqvMqrfh2 getCmqvMqrfh2() {
		return this.cmqvMqrfh2;
	}

	/**
	 * Setter for cmqvMqrfh2.
	 * @param reference the new value for cmqvMqrfh2
	 */
	public void setCmqvMqrfh2(RangeReference reference) {
		this.cmqvMqrfh2.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqrmh.
	 * @return the cmqvMqrmh
	 */
	public CmqvMqrmh getCmqvMqrmh() {
		return this.cmqvMqrmh;
	}

	/**
	 * Setter for cmqvMqrmh.
	 * @param reference the new value for cmqvMqrmh
	 */
	public void setCmqvMqrmh(RangeReference reference) {
		this.cmqvMqrmh.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqsd.
	 * @return the cmqvMqsd
	 */
	public CmqvMqsd getCmqvMqsd() {
		return this.cmqvMqsd;
	}

	/**
	 * Setter for cmqvMqsd.
	 * @param reference the new value for cmqvMqsd
	 */
	public void setCmqvMqsd(RangeReference reference) {
		this.cmqvMqsd.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqsmpo.
	 * @return the cmqvMqsmpo
	 */
	public CmqvMqsmpo getCmqvMqsmpo() {
		return this.cmqvMqsmpo;
	}

	/**
	 * Setter for cmqvMqsmpo.
	 * @param reference the new value for cmqvMqsmpo
	 */
	public void setCmqvMqsmpo(RangeReference reference) {
		this.cmqvMqsmpo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqsro.
	 * @return the cmqvMqsro
	 */
	public CmqvMqsro getCmqvMqsro() {
		return this.cmqvMqsro;
	}

	/**
	 * Setter for cmqvMqsro.
	 * @param reference the new value for cmqvMqsro
	 */
	public void setCmqvMqsro(RangeReference reference) {
		this.cmqvMqsro.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqsts.
	 * @return the cmqvMqsts
	 */
	public CmqvMqsts getCmqvMqsts() {
		return this.cmqvMqsts;
	}

	/**
	 * Setter for cmqvMqsts.
	 * @param reference the new value for cmqvMqsts
	 */
	public void setCmqvMqsts(RangeReference reference) {
		this.cmqvMqsts.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqtm.
	 * @return the cmqvMqtm
	 */
	public CmqvMqtm getCmqvMqtm() {
		return this.cmqvMqtm;
	}

	/**
	 * Setter for cmqvMqtm.
	 * @param reference the new value for cmqvMqtm
	 */
	public void setCmqvMqtm(RangeReference reference) {
		this.cmqvMqtm.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqtmc.
	 * @return the cmqvMqtmc
	 */
	public CmqvMqtmc getCmqvMqtmc() {
		return this.cmqvMqtmc;
	}

	/**
	 * Setter for cmqvMqtmc.
	 * @param reference the new value for cmqvMqtmc
	 */
	public void setCmqvMqtmc(RangeReference reference) {
		this.cmqvMqtmc.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqwih.
	 * @return the cmqvMqwih
	 */
	public CmqvMqwih getCmqvMqwih() {
		return this.cmqvMqwih;
	}

	/**
	 * Setter for cmqvMqwih.
	 * @param reference the new value for cmqvMqwih
	 */
	public void setCmqvMqwih(RangeReference reference) {
		this.cmqvMqwih.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqxqh.
	 * @return the cmqvMqxqh
	 */
	public CmqvMqxqh getCmqvMqxqh() {
		return this.cmqvMqxqh;
	}

	/**
	 * Setter for cmqvMqxqh.
	 * @param reference the new value for cmqvMqxqh
	 */
	public void setCmqvMqxqh(RangeReference reference) {
		this.cmqvMqxqh.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqhc.
	 * @return the cmqvMqhc
	 */
	public CmqvMqhc getCmqvMqhc() {
		return this.cmqvMqhc;
	}

	/**
	 * Setter for cmqvMqhc.
	 * @param reference the new value for cmqvMqhc
	 */
	public void setCmqvMqhc(RangeReference reference) {
		this.cmqvMqhc.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqqt.
	 * @return the cmqvMqqt
	 */
	public CmqvMqqt getCmqvMqqt() {
		return this.cmqvMqqt;
	}

	/**
	 * Setter for cmqvMqqt.
	 * @param reference the new value for cmqvMqqt
	 */
	public void setCmqvMqqt(RangeReference reference) {
		this.cmqvMqqt.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqnc.
	 * @return the cmqvMqnc
	 */
	public CmqvMqnc getCmqvMqnc() {
		return this.cmqvMqnc;
	}

	/**
	 * Setter for cmqvMqnc.
	 * @param reference the new value for cmqvMqnc
	 */
	public void setCmqvMqnc(RangeReference reference) {
		this.cmqvMqnc.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqcfr.
	 * @return the cmqvMqcfr
	 */
	public CmqvMqcfr getCmqvMqcfr() {
		return this.cmqvMqcfr;
	}

	/**
	 * Setter for cmqvMqcfr.
	 * @param reference the new value for cmqvMqcfr
	 */
	public void setCmqvMqcfr(RangeReference reference) {
		this.cmqvMqcfr.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqsvc.
	 * @return the cmqvMqsvc
	 */
	public CmqvMqsvc getCmqvMqsvc() {
		return this.cmqvMqsvc;
	}

	/**
	 * Setter for cmqvMqsvc.
	 * @param reference the new value for cmqvMqsvc
	 */
	public void setCmqvMqsvc(RangeReference reference) {
		this.cmqvMqsvc.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqadopt.
	 * @return the cmqvMqadopt
	 */
	public CmqvMqadopt getCmqvMqadopt() {
		return this.cmqvMqadopt;
	}

	/**
	 * Setter for cmqvMqadopt.
	 * @param reference the new value for cmqvMqadopt
	 */
	public void setCmqvMqadopt(RangeReference reference) {
		this.cmqvMqadopt.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqdlv.
	 * @return the cmqvMqdlv
	 */
	public CmqvMqdlv getCmqvMqdlv() {
		return this.cmqvMqdlv;
	}

	/**
	 * Setter for cmqvMqdlv.
	 * @param reference the new value for cmqvMqdlv
	 */
	public void setCmqvMqdlv(RangeReference reference) {
		this.cmqvMqdlv.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqdc.
	 * @return the cmqvMqdc
	 */
	public CmqvMqdc getCmqvMqdc() {
		return this.cmqvMqdc;
	}

	/**
	 * Setter for cmqvMqdc.
	 * @param reference the new value for cmqvMqdc
	 */
	public void setCmqvMqdc(RangeReference reference) {
		this.cmqvMqdc.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqusrc.
	 * @return the cmqvMqusrc
	 */
	public CmqvMqusrc getCmqvMqusrc() {
		return this.cmqvMqusrc;
	}

	/**
	 * Setter for cmqvMqusrc.
	 * @param reference the new value for cmqvMqusrc
	 */
	public void setCmqvMqusrc(RangeReference reference) {
		this.cmqvMqusrc.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqho.
	 * @return the cmqvMqho
	 */
	public CmqvMqho getCmqvMqho() {
		return this.cmqvMqho;
	}

	/**
	 * Setter for cmqvMqho.
	 * @param reference the new value for cmqvMqho
	 */
	public void setCmqvMqho(RangeReference reference) {
		this.cmqvMqho.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqop.
	 * @return the cmqvMqop
	 */
	public CmqvMqop getCmqvMqop() {
		return this.cmqvMqop;
	}

	/**
	 * Setter for cmqvMqop.
	 * @param reference the new value for cmqvMqop
	 */
	public void setCmqvMqop(RangeReference reference) {
		this.cmqvMqop.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqhm.
	 * @return the cmqvMqhm
	 */
	public CmqvMqhm getCmqvMqhm() {
		return this.cmqvMqhm;
	}

	/**
	 * Setter for cmqvMqhm.
	 * @param reference the new value for cmqvMqhm
	 */
	public void setCmqvMqhm(RangeReference reference) {
		this.cmqvMqhm.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqba.
	 * @return the cmqvMqba
	 */
	public CmqvMqba getCmqvMqba() {
		return this.cmqvMqba;
	}

	/**
	 * Setter for cmqvMqba.
	 * @param reference the new value for cmqvMqba
	 */
	public void setCmqvMqba(RangeReference reference) {
		this.cmqvMqba.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqoo.
	 * @return the cmqvMqoo
	 */
	public CmqvMqoo getCmqvMqoo() {
		return this.cmqvMqoo;
	}

	/**
	 * Setter for cmqvMqoo.
	 * @param reference the new value for cmqvMqoo
	 */
	public void setCmqvMqoo(RangeReference reference) {
		this.cmqvMqoo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqtype.
	 * @return the cmqvMqtype
	 */
	public CmqvMqtype getCmqvMqtype() {
		return this.cmqvMqtype;
	}

	/**
	 * Setter for cmqvMqtype.
	 * @param reference the new value for cmqvMqtype
	 */
	public void setCmqvMqtype(RangeReference reference) {
		this.cmqvMqtype.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqstat.
	 * @return the cmqvMqstat
	 */
	public CmqvMqstat getCmqvMqstat() {
		return this.cmqvMqstat;
	}

	/**
	 * Setter for cmqvMqstat.
	 * @param reference the new value for cmqvMqstat
	 */
	public void setCmqvMqstat(RangeReference reference) {
		this.cmqvMqstat.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqso.
	 * @return the cmqvMqso
	 */
	public CmqvMqso getCmqvMqso() {
		return this.cmqvMqso;
	}

	/**
	 * Setter for cmqvMqso.
	 * @param reference the new value for cmqvMqso
	 */
	public void setCmqvMqso(RangeReference reference) {
		this.cmqvMqso.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMqsr.
	 * @return the cmqvMqsr
	 */
	public CmqvMqsr getCmqvMqsr() {
		return this.cmqvMqsr;
	}

	/**
	 * Setter for cmqvMqsr.
	 * @param reference the new value for cmqvMqsr
	 */
	public void setCmqvMqsr(RangeReference reference) {
		this.cmqvMqsr.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cmqvMq.
	 * @return the cmqvMq
	 */
	public CmqvMq getCmqvMq() {
		return this.cmqvMq;
	}

	/**
	 * Setter for cmqvMq.
	 * @param reference the new value for cmqvMq
	 */
	public void setCmqvMq(RangeReference reference) {
		this.cmqvMq.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmTriggerData.
	 * @return the mqmTriggerData
	 */
	public MqmTriggerData getMqmTriggerData() {
		return this.mqmTriggerData;
	}

	/**
	 * Setter for mqmTriggerData.
	 * @param reference the new value for mqmTriggerData
	 */
	public void setMqmTriggerData(RangeReference reference) {
		this.mqmTriggerData.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmPutMessageOptions.
	 * @return the mqmPutMessageOptions
	 */
	public MqmPutMessageOptions getMqmPutMessageOptions() {
		return this.mqmPutMessageOptions;
	}

	/**
	 * Setter for mqmPutMessageOptions.
	 * @param reference the new value for mqmPutMessageOptions
	 */
	public void setMqmPutMessageOptions(RangeReference reference) {
		this.mqmPutMessageOptions.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqmGetMessageOptions.
	 * @return the mqmGetMessageOptions
	 */
	public MqmGetMessageOptions getMqmGetMessageOptions() {
		return this.mqmGetMessageOptions;
	}

	/**
	 * Setter for mqmGetMessageOptions.
	 * @param reference the new value for mqmGetMessageOptions
	 */
	public void setMqmGetMessageOptions(RangeReference reference) {
		this.mqmGetMessageOptions.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pendingAuthRequest.
	 * @return the pendingAuthRequest
	 */
	public PendingAuthRequest getPendingAuthRequest() {
		return this.pendingAuthRequest;
	}

	/**
	 * Setter for pendingAuthRequest.
	 * @param reference the new value for pendingAuthRequest
	 */
	public void setPendingAuthRequest(RangeReference reference) {
		this.pendingAuthRequest.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pendingAuthResponse.
	 * @return the pendingAuthResponse
	 */
	public PendingAuthResponse getPendingAuthResponse() {
		return this.pendingAuthResponse;
	}

	/**
	 * Setter for pendingAuthResponse.
	 * @param reference the new value for pendingAuthResponse
	 */
	public void setPendingAuthResponse(RangeReference reference) {
		this.pendingAuthResponse.setBytes(reference.getBytes());
	}

	/**
	 * Getter for errorLogRecord.
	 * @return the errorLogRecord
	 */
	public ErrorLogRecord getErrorLogRecord() {
		return this.errorLogRecord;
	}

	/**
	 * Setter for errorLogRecord.
	 * @param reference the new value for errorLogRecord
	 */
	public void setErrorLogRecord(RangeReference reference) {
		this.errorLogRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pendingAuthSummary.
	 * @return the pendingAuthSummary
	 */
	public PendingAuthSummary getPendingAuthSummary() {
		return this.pendingAuthSummary;
	}

	/**
	 * Setter for pendingAuthSummary.
	 * @param reference the new value for pendingAuthSummary
	 */
	public void setPendingAuthSummary(RangeReference reference) {
		this.pendingAuthSummary.setBytes(reference.getBytes());
	}

	/**
	 * Getter for pendingAuthDetails.
	 * @return the pendingAuthDetails
	 */
	public PendingAuthDetails getPendingAuthDetails() {
		return this.pendingAuthDetails;
	}

	/**
	 * Setter for pendingAuthDetails.
	 * @param reference the new value for pendingAuthDetails
	 */
	public void setPendingAuthDetails(RangeReference reference) {
		this.pendingAuthDetails.setBytes(reference.getBytes());
	}

	/**
	 * Getter for cardXrefRecord.
	 * @return the cardXrefRecord
	 */
	public CardXrefRecord getCardXrefRecord() {
		return this.cardXrefRecord;
	}

	/**
	 * Setter for cardXrefRecord.
	 * @param reference the new value for cardXrefRecord
	 */
	public void setCardXrefRecord(RangeReference reference) {
		this.cardXrefRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for accountRecord.
	 * @return the accountRecord
	 */
	public AccountRecord getAccountRecord() {
		return this.accountRecord;
	}

	/**
	 * Setter for accountRecord.
	 * @param reference the new value for accountRecord
	 */
	public void setAccountRecord(RangeReference reference) {
		this.accountRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for customerRecord.
	 * @return the customerRecord
	 */
	public CustomerRecord getCustomerRecord() {
		return this.customerRecord;
	}

	/**
	 * Setter for customerRecord.
	 * @param reference the new value for customerRecord
	 */
	public void setCustomerRecord(RangeReference reference) {
		this.customerRecord.setBytes(reference.getBytes());
	}

	/**
	 * Getter for dfheiblk.
	 * @return the dfheiblk
	 */
	public Dfheiblk getDfheiblk() {
		return this.dfheiblk;
	}

	/**
	 * Setter for dfheiblk.
	 * @param reference the new value for dfheiblk
	 */
	public void setDfheiblk(RangeReference reference) {
		this.dfheiblk.setBytes(reference.getBytes());
	}

	/**
	 * Getter for dfhcommarea.
	 * @return the dfhcommarea
	 */
	public Dfhcommarea getDfhcommarea() {
		return this.dfhcommarea;
	}

	/**
	 * Setter for dfhcommarea.
	 * @param reference the new value for dfhcommarea
	 */
	public void setDfhcommarea(RangeReference reference) {
		this.dfhcommarea.setBytes(reference.getBytes());
	}

	/**
	 * Getter for Jics Exec Interface Block.
	 * @return the Jics Exec Interface Block
	 */
	public Dfheiblk getJicsEiblk() {
		return this.dfheiblk;
	}

	@Override 
	public void cleanUp(){
	}

	@Override
	protected void doReset() {
		cleanUp();
	    // reset the working
		recordEntities.stream().forEach(e -> e.reset());
	}

	
	private void initWorking(Configuration configuration) {
		dibMask = new DibMask(configuration);
		wsVariables = new WsVariables(configuration);
		wsImsVariables = new WsImsVariables(configuration);
		w01HconnRequest = new W01HconnRequest(configuration);
		w01HobjRequest = new W01HobjRequest(configuration);
		w01Bufflen = new W01Bufflen(configuration);
		w01Datalen = new W01Datalen(configuration);
		w01GetBuffer = new W01GetBuffer(configuration);
		w02HconnReply = new W02HconnReply(configuration);
		w02Bufflen = new W02Bufflen(configuration);
		w02Datalen = new W02Datalen(configuration);
		w02PutBuffer = new W02PutBuffer(configuration);
		wsSwitches = new WsSwitches(configuration);
		mqmOdRequest = new MqmOdRequest(configuration);
		mqmMdRequest = new MqmMdRequest(configuration);
		mqmOdReply = new MqmOdReply(configuration);
		mqmMdReply = new MqmMdReply(configuration);
		mqmConstants = new MqmConstants(configuration);
		cmqvMqait = new CmqvMqait(configuration);
		cmqvMqbmho = new CmqvMqbmho(configuration);
		cmqvMqbo = new CmqvMqbo(configuration);
		cmqvMqcbc = new CmqvMqcbc(configuration);
		cmqvMqcbd = new CmqvMqcbd(configuration);
		cmqvMqvs = new CmqvMqvs(configuration);
		cmqvMqcih = new CmqvMqcih(configuration);
		cmqvMqcmho = new CmqvMqcmho(configuration);
		cmqvMqctlo = new CmqvMqctlo(configuration);
		cmqvMqsco = new CmqvMqsco(configuration);
		cmqvMqcsp = new CmqvMqcsp(configuration);
		cmqvMqcno = new CmqvMqcno(configuration);
		cmqvMqdh = new CmqvMqdh(configuration);
		cmqvMqdlh = new CmqvMqdlh(configuration);
		cmqvMqdmho = new CmqvMqdmho(configuration);
		cmqvMqdmpo = new CmqvMqdmpo(configuration);
		cmqvMqgmo = new CmqvMqgmo(configuration);
		cmqvMqiih = new CmqvMqiih(configuration);
		cmqvMqimpo = new CmqvMqimpo(configuration);
		cmqvMqmd = new CmqvMqmd(configuration);
		cmqvMqmde = new CmqvMqmde(configuration);
		cmqvMqmd1 = new CmqvMqmd1(configuration);
		cmqvMqmd2 = new CmqvMqmd2(configuration);
		cmqvMqmhbo = new CmqvMqmhbo(configuration);
		cmqvMqod = new CmqvMqod(configuration);
		cmqvMqpd = new CmqvMqpd(configuration);
		cmqvMqpmo = new CmqvMqpmo(configuration);
		cmqvMqrfh = new CmqvMqrfh(configuration);
		cmqvMqrfh2 = new CmqvMqrfh2(configuration);
		cmqvMqrmh = new CmqvMqrmh(configuration);
		cmqvMqsd = new CmqvMqsd(configuration);
		cmqvMqsmpo = new CmqvMqsmpo(configuration);
		cmqvMqsro = new CmqvMqsro(configuration);
		cmqvMqsts = new CmqvMqsts(configuration);
		cmqvMqtm = new CmqvMqtm(configuration);
		cmqvMqtmc = new CmqvMqtmc(configuration);
		cmqvMqwih = new CmqvMqwih(configuration);
		cmqvMqxqh = new CmqvMqxqh(configuration);
		cmqvMqhc = new CmqvMqhc(configuration);
		cmqvMqqt = new CmqvMqqt(configuration);
		cmqvMqnc = new CmqvMqnc(configuration);
		cmqvMqcfr = new CmqvMqcfr(configuration);
		cmqvMqsvc = new CmqvMqsvc(configuration);
		cmqvMqadopt = new CmqvMqadopt(configuration);
		cmqvMqdlv = new CmqvMqdlv(configuration);
		cmqvMqdc = new CmqvMqdc(configuration);
		cmqvMqusrc = new CmqvMqusrc(configuration);
		cmqvMqho = new CmqvMqho(configuration);
		cmqvMqop = new CmqvMqop(configuration);
		cmqvMqhm = new CmqvMqhm(configuration);
		cmqvMqba = new CmqvMqba(configuration);
		cmqvMqoo = new CmqvMqoo(configuration);
		cmqvMqtype = new CmqvMqtype(configuration);
		cmqvMqstat = new CmqvMqstat(configuration);
		cmqvMqso = new CmqvMqso(configuration);
		cmqvMqsr = new CmqvMqsr(configuration);
		cmqvMq = new CmqvMq(configuration);
		mqmTriggerData = new MqmTriggerData(configuration);
		mqmPutMessageOptions = new MqmPutMessageOptions(configuration);
		mqmGetMessageOptions = new MqmGetMessageOptions(configuration);
		pendingAuthRequest = new PendingAuthRequest(configuration);
		pendingAuthResponse = new PendingAuthResponse(configuration);
		errorLogRecord = new ErrorLogRecord(configuration);
		pendingAuthSummary = new PendingAuthSummary(configuration);
		pendingAuthDetails = new PendingAuthDetails(configuration);
		cardXrefRecord = new CardXrefRecord(configuration);
		accountRecord = new AccountRecord(configuration);
		customerRecord = new CustomerRecord(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		dfheiblk = new Dfheiblk(configuration, EntityUtils.getUnlinkedRecord());
		dfhcommarea = new Dfhcommarea(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(dibMask, wsVariables, wsImsVariables, w01HconnRequest, w01HobjRequest, w01Bufflen, w01Datalen, w01GetBuffer, w02HconnReply, w02Bufflen, w02Datalen, w02PutBuffer, wsSwitches, mqmOdRequest, mqmMdRequest, mqmOdReply, mqmMdReply, mqmConstants, cmqvMqait, cmqvMqbmho, cmqvMqbo, cmqvMqcbc, cmqvMqcbd, cmqvMqvs, cmqvMqcih, cmqvMqcmho, cmqvMqctlo, cmqvMqsco, cmqvMqcsp, cmqvMqcno, cmqvMqdh, cmqvMqdlh, cmqvMqdmho, cmqvMqdmpo, cmqvMqgmo, cmqvMqiih, cmqvMqimpo, cmqvMqmd, cmqvMqmde, cmqvMqmd1, cmqvMqmd2, cmqvMqmhbo, cmqvMqod, cmqvMqpd, cmqvMqpmo, cmqvMqrfh, cmqvMqrfh2, cmqvMqrmh, cmqvMqsd, cmqvMqsmpo, cmqvMqsro, cmqvMqsts, cmqvMqtm, cmqvMqtmc, cmqvMqwih, cmqvMqxqh, cmqvMqhc, cmqvMqqt, cmqvMqnc, cmqvMqcfr, cmqvMqsvc, cmqvMqadopt, cmqvMqdlv, cmqvMqdc, cmqvMqusrc, cmqvMqho, cmqvMqop, cmqvMqhm, cmqvMqba, cmqvMqoo, cmqvMqtype, cmqvMqstat, cmqvMqso, cmqvMqsr, cmqvMq, mqmTriggerData, mqmPutMessageOptions, mqmGetMessageOptions, pendingAuthRequest, pendingAuthResponse, errorLogRecord, pendingAuthSummary, pendingAuthDetails, cardXrefRecord, accountRecord, customerRecord);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCopaua0cContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("Dfheiblk : [").append(dfheiblk.toString()).append("]\n");
		toSB.append("Dfhcommarea : [").append(dfhcommarea.toString()).append("]\n");
		return toSB.toString();
	}

}
