package com.company.app.coacct01.business.context;
import com.company.app.coacct01.business.model.AccountRecord;
import com.company.app.coacct01.business.model.CmqvMq;
import com.company.app.coacct01.business.model.CmqvMqadopt;
import com.company.app.coacct01.business.model.CmqvMqait;
import com.company.app.coacct01.business.model.CmqvMqba;
import com.company.app.coacct01.business.model.CmqvMqbmho;
import com.company.app.coacct01.business.model.CmqvMqbo;
import com.company.app.coacct01.business.model.CmqvMqcbc;
import com.company.app.coacct01.business.model.CmqvMqcbd;
import com.company.app.coacct01.business.model.CmqvMqcfr;
import com.company.app.coacct01.business.model.CmqvMqcih;
import com.company.app.coacct01.business.model.CmqvMqcmho;
import com.company.app.coacct01.business.model.CmqvMqcno;
import com.company.app.coacct01.business.model.CmqvMqcsp;
import com.company.app.coacct01.business.model.CmqvMqctlo;
import com.company.app.coacct01.business.model.CmqvMqdc;
import com.company.app.coacct01.business.model.CmqvMqdh;
import com.company.app.coacct01.business.model.CmqvMqdlh;
import com.company.app.coacct01.business.model.CmqvMqdlv;
import com.company.app.coacct01.business.model.CmqvMqdmho;
import com.company.app.coacct01.business.model.CmqvMqdmpo;
import com.company.app.coacct01.business.model.CmqvMqgmo;
import com.company.app.coacct01.business.model.CmqvMqhc;
import com.company.app.coacct01.business.model.CmqvMqhm;
import com.company.app.coacct01.business.model.CmqvMqho;
import com.company.app.coacct01.business.model.CmqvMqiih;
import com.company.app.coacct01.business.model.CmqvMqimpo;
import com.company.app.coacct01.business.model.CmqvMqmd;
import com.company.app.coacct01.business.model.CmqvMqmd1;
import com.company.app.coacct01.business.model.CmqvMqmd2;
import com.company.app.coacct01.business.model.CmqvMqmde;
import com.company.app.coacct01.business.model.CmqvMqmhbo;
import com.company.app.coacct01.business.model.CmqvMqnc;
import com.company.app.coacct01.business.model.CmqvMqod;
import com.company.app.coacct01.business.model.CmqvMqoo;
import com.company.app.coacct01.business.model.CmqvMqop;
import com.company.app.coacct01.business.model.CmqvMqpd;
import com.company.app.coacct01.business.model.CmqvMqpmo;
import com.company.app.coacct01.business.model.CmqvMqqt;
import com.company.app.coacct01.business.model.CmqvMqrfh;
import com.company.app.coacct01.business.model.CmqvMqrfh2;
import com.company.app.coacct01.business.model.CmqvMqrmh;
import com.company.app.coacct01.business.model.CmqvMqsco;
import com.company.app.coacct01.business.model.CmqvMqsd;
import com.company.app.coacct01.business.model.CmqvMqsmpo;
import com.company.app.coacct01.business.model.CmqvMqso;
import com.company.app.coacct01.business.model.CmqvMqsr;
import com.company.app.coacct01.business.model.CmqvMqsro;
import com.company.app.coacct01.business.model.CmqvMqstat;
import com.company.app.coacct01.business.model.CmqvMqsts;
import com.company.app.coacct01.business.model.CmqvMqsvc;
import com.company.app.coacct01.business.model.CmqvMqtm;
import com.company.app.coacct01.business.model.CmqvMqtmc;
import com.company.app.coacct01.business.model.CmqvMqtype;
import com.company.app.coacct01.business.model.CmqvMqusrc;
import com.company.app.coacct01.business.model.CmqvMqvs;
import com.company.app.coacct01.business.model.CmqvMqwih;
import com.company.app.coacct01.business.model.CmqvMqxqh;
import com.company.app.coacct01.business.model.Dfhcommarea;
import com.company.app.coacct01.business.model.Dfheiblk;
import com.company.app.coacct01.business.model.ErrorMessage;
import com.company.app.coacct01.business.model.ErrorQueueHandle;
import com.company.app.coacct01.business.model.InputQueueHandle;
import com.company.app.coacct01.business.model.MqBuffer;
import com.company.app.coacct01.business.model.MqBufferLength;
import com.company.app.coacct01.business.model.MqConditionCode;
import com.company.app.coacct01.business.model.MqConstants;
import com.company.app.coacct01.business.model.MqCorrelid;
import com.company.app.coacct01.business.model.MqDataLength;
import com.company.app.coacct01.business.model.MqErrDisplay;
import com.company.app.coacct01.business.model.MqGetMessageOptions;
import com.company.app.coacct01.business.model.MqGetQueueMessage;
import com.company.app.coacct01.business.model.MqHconn;
import com.company.app.coacct01.business.model.MqHobj;
import com.company.app.coacct01.business.model.MqMessageDescriptor;
import com.company.app.coacct01.business.model.MqMsgCount;
import com.company.app.coacct01.business.model.MqMsgId;
import com.company.app.coacct01.business.model.MqObjectDescriptor;
import com.company.app.coacct01.business.model.MqOptions;
import com.company.app.coacct01.business.model.MqPutMessageOptions;
import com.company.app.coacct01.business.model.MqQueue;
import com.company.app.coacct01.business.model.MqQueueReply;
import com.company.app.coacct01.business.model.MqReasonCode;
import com.company.app.coacct01.business.model.OutputQueueHandle;
import com.company.app.coacct01.business.model.QmgrHandleConn;
import com.company.app.coacct01.business.model.QueueInfo;
import com.company.app.coacct01.business.model.QueueMessage;
import com.company.app.coacct01.business.model.ReplyMessage;
import com.company.app.coacct01.business.model.RequestMessage;
import com.company.app.coacct01.business.model.RequestMsgCopy;
import com.company.app.coacct01.business.model.SaveCorelid;
import com.company.app.coacct01.business.model.SaveMsgid;
import com.company.app.coacct01.business.model.SaveReply2q;
import com.company.app.coacct01.business.model.WsAcctResponse;
import com.company.app.coacct01.business.model.WsCicsRespCds;
import com.company.app.coacct01.business.model.WsDateTime;
import com.company.app.coacct01.business.model.WsErrQueueSts;
import com.company.app.coacct01.business.model.WsMqMsgFlag;
import com.company.app.coacct01.business.model.WsReplyQueueSts;
import com.company.app.coacct01.business.model.WsRespQueueSts;
import com.company.app.coacct01.business.model.WsVariables;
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
 * Data simplifier context Coacct01Context.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'wsMqMsgFlag' field, <br>uml entity: com.company.app.coacct01.business.model.WsMqMsgFlag
 * <br></p>
 * 
 * <p>About 'wsRespQueueSts' field, <br>uml entity: com.company.app.coacct01.business.model.WsRespQueueSts
 * <br></p>
 * 
 * <p>About 'wsErrQueueSts' field, <br>uml entity: com.company.app.coacct01.business.model.WsErrQueueSts
 * <br></p>
 * 
 * <p>About 'wsReplyQueueSts' field, <br>uml entity: com.company.app.coacct01.business.model.WsReplyQueueSts
 * <br></p>
 * 
 * <p>About 'wsCicsRespCds' field, <br>uml entity: com.company.app.coacct01.business.model.WsCicsRespCds
 * <br></p>
 * 
 * <p>About 'wsDateTime' field, <br>uml entity: com.company.app.coacct01.business.model.WsDateTime
 * <br></p>
 * 
 * <p>About 'mqQueue' field, <br>uml entity: com.company.app.coacct01.business.model.MqQueue
 * <br></p>
 * 
 * <p>About 'mqQueueReply' field, <br>uml entity: com.company.app.coacct01.business.model.MqQueueReply
 * <br></p>
 * 
 * <p>About 'mqHconn' field, <br>uml entity: com.company.app.coacct01.business.model.MqHconn
 * <br></p>
 * 
 * <p>About 'mqConditionCode' field, <br>uml entity: com.company.app.coacct01.business.model.MqConditionCode
 * <br></p>
 * 
 * <p>About 'mqReasonCode' field, <br>uml entity: com.company.app.coacct01.business.model.MqReasonCode
 * <br></p>
 * 
 * <p>About 'mqHobj' field, <br>uml entity: com.company.app.coacct01.business.model.MqHobj
 * <br></p>
 * 
 * <p>About 'mqOptions' field, <br>uml entity: com.company.app.coacct01.business.model.MqOptions
 * <br></p>
 * 
 * <p>About 'mqBufferLength' field, <br>uml entity: com.company.app.coacct01.business.model.MqBufferLength
 * <br></p>
 * 
 * <p>About 'mqBuffer' field, <br>uml entity: com.company.app.coacct01.business.model.MqBuffer
 * <br></p>
 * 
 * <p>About 'mqDataLength' field, <br>uml entity: com.company.app.coacct01.business.model.MqDataLength
 * <br></p>
 * 
 * <p>About 'mqCorrelid' field, <br>uml entity: com.company.app.coacct01.business.model.MqCorrelid
 * <br></p>
 * 
 * <p>About 'mqMsgId' field, <br>uml entity: com.company.app.coacct01.business.model.MqMsgId
 * <br></p>
 * 
 * <p>About 'mqMsgCount' field, <br>uml entity: com.company.app.coacct01.business.model.MqMsgCount
 * <br></p>
 * 
 * <p>About 'saveCorelid' field, <br>uml entity: com.company.app.coacct01.business.model.SaveCorelid
 * <br></p>
 * 
 * <p>About 'saveMsgid' field, <br>uml entity: com.company.app.coacct01.business.model.SaveMsgid
 * <br></p>
 * 
 * <p>About 'saveReply2q' field, <br>uml entity: com.company.app.coacct01.business.model.SaveReply2q
 * <br></p>
 * 
 * <p>About 'mqErrDisplay' field, <br>uml entity: com.company.app.coacct01.business.model.MqErrDisplay
 * <br></p>
 * 
 * <p>About 'mqGetMessageOptions' field, <br>uml entity: com.company.app.coacct01.business.model.MqGetMessageOptions
 * <br></p>
 * 
 * <p>About 'mqPutMessageOptions' field, <br>uml entity: com.company.app.coacct01.business.model.MqPutMessageOptions
 * <br></p>
 * 
 * <p>About 'mqMessageDescriptor' field, <br>uml entity: com.company.app.coacct01.business.model.MqMessageDescriptor
 * <br></p>
 * 
 * <p>About 'mqObjectDescriptor' field, <br>uml entity: com.company.app.coacct01.business.model.MqObjectDescriptor
 * <br></p>
 * 
 * <p>About 'mqConstants' field, <br>uml entity: com.company.app.coacct01.business.model.MqConstants
 * <br></p>
 * 
 * <p>About 'cmqvMqait' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqait
 * <br></p>
 * 
 * <p>About 'cmqvMqbmho' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqbmho
 * <br></p>
 * 
 * <p>About 'cmqvMqbo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqbo
 * <br></p>
 * 
 * <p>About 'cmqvMqcbc' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqcbc
 * <br></p>
 * 
 * <p>About 'cmqvMqcbd' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqcbd
 * <br></p>
 * 
 * <p>About 'cmqvMqvs' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqvs
 * <br></p>
 * 
 * <p>About 'cmqvMqcih' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqcih
 * <br></p>
 * 
 * <p>About 'cmqvMqcmho' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqcmho
 * <br></p>
 * 
 * <p>About 'cmqvMqctlo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqctlo
 * <br></p>
 * 
 * <p>About 'cmqvMqsco' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqsco
 * <br></p>
 * 
 * <p>About 'cmqvMqcsp' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqcsp
 * <br></p>
 * 
 * <p>About 'cmqvMqcno' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqcno
 * <br></p>
 * 
 * <p>About 'cmqvMqdh' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqdh
 * <br></p>
 * 
 * <p>About 'cmqvMqdlh' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqdlh
 * <br></p>
 * 
 * <p>About 'cmqvMqdmho' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqdmho
 * <br></p>
 * 
 * <p>About 'cmqvMqdmpo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqdmpo
 * <br></p>
 * 
 * <p>About 'cmqvMqgmo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqgmo
 * <br></p>
 * 
 * <p>About 'cmqvMqiih' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqiih
 * <br></p>
 * 
 * <p>About 'cmqvMqimpo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqimpo
 * <br></p>
 * 
 * <p>About 'cmqvMqmd' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqmd
 * <br></p>
 * 
 * <p>About 'cmqvMqmde' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqmde
 * <br></p>
 * 
 * <p>About 'cmqvMqmd1' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqmd1
 * <br></p>
 * 
 * <p>About 'cmqvMqmd2' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqmd2
 * <br></p>
 * 
 * <p>About 'cmqvMqmhbo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqmhbo
 * <br></p>
 * 
 * <p>About 'cmqvMqod' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqod
 * <br></p>
 * 
 * <p>About 'cmqvMqpd' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqpd
 * <br></p>
 * 
 * <p>About 'cmqvMqpmo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqpmo
 * <br></p>
 * 
 * <p>About 'cmqvMqrfh' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqrfh
 * <br></p>
 * 
 * <p>About 'cmqvMqrfh2' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqrfh2
 * <br></p>
 * 
 * <p>About 'cmqvMqrmh' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqrmh
 * <br></p>
 * 
 * <p>About 'cmqvMqsd' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqsd
 * <br></p>
 * 
 * <p>About 'cmqvMqsmpo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqsmpo
 * <br></p>
 * 
 * <p>About 'cmqvMqsro' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqsro
 * <br></p>
 * 
 * <p>About 'cmqvMqsts' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqsts
 * <br></p>
 * 
 * <p>About 'cmqvMqtm' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqtm
 * <br></p>
 * 
 * <p>About 'cmqvMqtmc' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqtmc
 * <br></p>
 * 
 * <p>About 'cmqvMqwih' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqwih
 * <br></p>
 * 
 * <p>About 'cmqvMqxqh' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqxqh
 * <br></p>
 * 
 * <p>About 'cmqvMqhc' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqhc
 * <br></p>
 * 
 * <p>About 'cmqvMqqt' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqqt
 * <br></p>
 * 
 * <p>About 'cmqvMqnc' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqnc
 * <br></p>
 * 
 * <p>About 'cmqvMqcfr' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqcfr
 * <br></p>
 * 
 * <p>About 'cmqvMqsvc' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqsvc
 * <br></p>
 * 
 * <p>About 'cmqvMqadopt' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqadopt
 * <br></p>
 * 
 * <p>About 'cmqvMqdlv' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqdlv
 * <br></p>
 * 
 * <p>About 'cmqvMqdc' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqdc
 * <br></p>
 * 
 * <p>About 'cmqvMqusrc' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqusrc
 * <br></p>
 * 
 * <p>About 'cmqvMqho' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqho
 * <br></p>
 * 
 * <p>About 'cmqvMqop' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqop
 * <br></p>
 * 
 * <p>About 'cmqvMqhm' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqhm
 * <br></p>
 * 
 * <p>About 'cmqvMqba' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqba
 * <br></p>
 * 
 * <p>About 'cmqvMqoo' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqoo
 * <br></p>
 * 
 * <p>About 'cmqvMqtype' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqtype
 * <br></p>
 * 
 * <p>About 'cmqvMqstat' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqstat
 * <br></p>
 * 
 * <p>About 'cmqvMqso' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqso
 * <br></p>
 * 
 * <p>About 'cmqvMqsr' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMqsr
 * <br></p>
 * 
 * <p>About 'cmqvMq' field, <br>uml entity: com.company.app.coacct01.business.model.CmqvMq
 * <br></p>
 * 
 * <p>About 'mqGetQueueMessage' field, <br>uml entity: com.company.app.coacct01.business.model.MqGetQueueMessage
 * <br></p>
 * 
 * <p>About 'queueInfo' field, <br>uml entity: com.company.app.coacct01.business.model.QueueInfo
 * <br></p>
 * 
 * <p>About 'inputQueueHandle' field, <br>uml entity: com.company.app.coacct01.business.model.InputQueueHandle
 * <br></p>
 * 
 * <p>About 'outputQueueHandle' field, <br>uml entity: com.company.app.coacct01.business.model.OutputQueueHandle
 * <br></p>
 * 
 * <p>About 'errorQueueHandle' field, <br>uml entity: com.company.app.coacct01.business.model.ErrorQueueHandle
 * <br></p>
 * 
 * <p>About 'qmgrHandleConn' field, <br>uml entity: com.company.app.coacct01.business.model.QmgrHandleConn
 * <br></p>
 * 
 * <p>About 'queueMessage' field, <br>uml entity: com.company.app.coacct01.business.model.QueueMessage
 * <br></p>
 * 
 * <p>About 'requestMessage' field, <br>uml entity: com.company.app.coacct01.business.model.RequestMessage
 * <br></p>
 * 
 * <p>About 'replyMessage' field, <br>uml entity: com.company.app.coacct01.business.model.ReplyMessage
 * <br></p>
 * 
 * <p>About 'errorMessage' field, <br>uml entity: com.company.app.coacct01.business.model.ErrorMessage
 * <br></p>
 * 
 * <p>About 'requestMsgCopy' field, <br>uml entity: com.company.app.coacct01.business.model.RequestMsgCopy
 * <br></p>
 * 
 * <p>About 'wsVariables' field, <br>uml entity: com.company.app.coacct01.business.model.WsVariables
 * <br></p>
 * 
 * <p>About 'wsAcctResponse' field, <br>uml entity: com.company.app.coacct01.business.model.WsAcctResponse
 * <br></p>
 * 
 * <p>About 'accountRecord' field, <br>uml entity: com.company.app.coacct01.business.model.AccountRecord
 * <br></p>
 * 
 * <p>About 'dfheiblk' field, <br>uml entity: com.company.app.coacct01.business.model.Dfheiblk
 * <br></p>
 * 
 * <p>About 'dfhcommarea' field, <br>uml entity: com.company.app.coacct01.business.model.Dfhcommarea
 * <br></p>
 * 
 */
@Component("com.company.app.coacct01.business.context.Coacct01Context")
@Lazy
@Scope("prototype")
public class Coacct01Context extends JicsRuntimeContext {
	
	private WsMqMsgFlag wsMqMsgFlag;
	private WsRespQueueSts wsRespQueueSts;
	private WsErrQueueSts wsErrQueueSts;
	private WsReplyQueueSts wsReplyQueueSts;
	private WsCicsRespCds wsCicsRespCds;
	private WsDateTime wsDateTime;
	private MqQueue mqQueue;
	private MqQueueReply mqQueueReply;
	private MqHconn mqHconn;
	private MqConditionCode mqConditionCode;
	private MqReasonCode mqReasonCode;
	private MqHobj mqHobj;
	private MqOptions mqOptions;
	private MqBufferLength mqBufferLength;
	private MqBuffer mqBuffer;
	private MqDataLength mqDataLength;
	private MqCorrelid mqCorrelid;
	private MqMsgId mqMsgId;
	private MqMsgCount mqMsgCount;
	private SaveCorelid saveCorelid;
	private SaveMsgid saveMsgid;
	private SaveReply2q saveReply2q;
	private MqErrDisplay mqErrDisplay;
	private MqGetMessageOptions mqGetMessageOptions;
	private MqPutMessageOptions mqPutMessageOptions;
	private MqMessageDescriptor mqMessageDescriptor;
	private MqObjectDescriptor mqObjectDescriptor;
	private MqConstants mqConstants;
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
	private MqGetQueueMessage mqGetQueueMessage;
	private QueueInfo queueInfo;
	private InputQueueHandle inputQueueHandle;
	private OutputQueueHandle outputQueueHandle;
	private ErrorQueueHandle errorQueueHandle;
	private QmgrHandleConn qmgrHandleConn;
	private QueueMessage queueMessage;
	private RequestMessage requestMessage;
	private ReplyMessage replyMessage;
	private ErrorMessage errorMessage;
	private RequestMsgCopy requestMsgCopy;
	private WsVariables wsVariables;
	private WsAcctResponse wsAcctResponse;
	private AccountRecord accountRecord;
	private Dfheiblk dfheiblk;
	private Dfhcommarea dfhcommarea;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public Coacct01Context (@Qualifier("Coacct01ContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		initLinkage(configuration);
		initRecordEntities();
	}
	
	

	/**
	 * Getter for wsMqMsgFlag.
	 * @return the wsMqMsgFlag
	 */
	public WsMqMsgFlag getWsMqMsgFlag() {
		return this.wsMqMsgFlag;
	}

	/**
	 * Setter for wsMqMsgFlag.
	 * @param reference the new value for wsMqMsgFlag
	 */
	public void setWsMqMsgFlag(RangeReference reference) {
		this.wsMqMsgFlag.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsRespQueueSts.
	 * @return the wsRespQueueSts
	 */
	public WsRespQueueSts getWsRespQueueSts() {
		return this.wsRespQueueSts;
	}

	/**
	 * Setter for wsRespQueueSts.
	 * @param reference the new value for wsRespQueueSts
	 */
	public void setWsRespQueueSts(RangeReference reference) {
		this.wsRespQueueSts.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsErrQueueSts.
	 * @return the wsErrQueueSts
	 */
	public WsErrQueueSts getWsErrQueueSts() {
		return this.wsErrQueueSts;
	}

	/**
	 * Setter for wsErrQueueSts.
	 * @param reference the new value for wsErrQueueSts
	 */
	public void setWsErrQueueSts(RangeReference reference) {
		this.wsErrQueueSts.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsReplyQueueSts.
	 * @return the wsReplyQueueSts
	 */
	public WsReplyQueueSts getWsReplyQueueSts() {
		return this.wsReplyQueueSts;
	}

	/**
	 * Setter for wsReplyQueueSts.
	 * @param reference the new value for wsReplyQueueSts
	 */
	public void setWsReplyQueueSts(RangeReference reference) {
		this.wsReplyQueueSts.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsCicsRespCds.
	 * @return the wsCicsRespCds
	 */
	public WsCicsRespCds getWsCicsRespCds() {
		return this.wsCicsRespCds;
	}

	/**
	 * Setter for wsCicsRespCds.
	 * @param reference the new value for wsCicsRespCds
	 */
	public void setWsCicsRespCds(RangeReference reference) {
		this.wsCicsRespCds.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsDateTime.
	 * @return the wsDateTime
	 */
	public WsDateTime getWsDateTime() {
		return this.wsDateTime;
	}

	/**
	 * Setter for wsDateTime.
	 * @param reference the new value for wsDateTime
	 */
	public void setWsDateTime(RangeReference reference) {
		this.wsDateTime.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqQueue.
	 * @return the mqQueue
	 */
	public MqQueue getMqQueue() {
		return this.mqQueue;
	}

	/**
	 * Setter for mqQueue.
	 * @param reference the new value for mqQueue
	 */
	public void setMqQueue(RangeReference reference) {
		this.mqQueue.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqQueueReply.
	 * @return the mqQueueReply
	 */
	public MqQueueReply getMqQueueReply() {
		return this.mqQueueReply;
	}

	/**
	 * Setter for mqQueueReply.
	 * @param reference the new value for mqQueueReply
	 */
	public void setMqQueueReply(RangeReference reference) {
		this.mqQueueReply.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqHconn.
	 * @return the mqHconn
	 */
	public MqHconn getMqHconn() {
		return this.mqHconn;
	}

	/**
	 * Setter for mqHconn.
	 * @param reference the new value for mqHconn
	 */
	public void setMqHconn(RangeReference reference) {
		this.mqHconn.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqConditionCode.
	 * @return the mqConditionCode
	 */
	public MqConditionCode getMqConditionCode() {
		return this.mqConditionCode;
	}

	/**
	 * Setter for mqConditionCode.
	 * @param reference the new value for mqConditionCode
	 */
	public void setMqConditionCode(RangeReference reference) {
		this.mqConditionCode.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqReasonCode.
	 * @return the mqReasonCode
	 */
	public MqReasonCode getMqReasonCode() {
		return this.mqReasonCode;
	}

	/**
	 * Setter for mqReasonCode.
	 * @param reference the new value for mqReasonCode
	 */
	public void setMqReasonCode(RangeReference reference) {
		this.mqReasonCode.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqHobj.
	 * @return the mqHobj
	 */
	public MqHobj getMqHobj() {
		return this.mqHobj;
	}

	/**
	 * Setter for mqHobj.
	 * @param reference the new value for mqHobj
	 */
	public void setMqHobj(RangeReference reference) {
		this.mqHobj.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqOptions.
	 * @return the mqOptions
	 */
	public MqOptions getMqOptions() {
		return this.mqOptions;
	}

	/**
	 * Setter for mqOptions.
	 * @param reference the new value for mqOptions
	 */
	public void setMqOptions(RangeReference reference) {
		this.mqOptions.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqBufferLength.
	 * @return the mqBufferLength
	 */
	public MqBufferLength getMqBufferLength() {
		return this.mqBufferLength;
	}

	/**
	 * Setter for mqBufferLength.
	 * @param reference the new value for mqBufferLength
	 */
	public void setMqBufferLength(RangeReference reference) {
		this.mqBufferLength.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqBuffer.
	 * @return the mqBuffer
	 */
	public MqBuffer getMqBuffer() {
		return this.mqBuffer;
	}

	/**
	 * Setter for mqBuffer.
	 * @param reference the new value for mqBuffer
	 */
	public void setMqBuffer(RangeReference reference) {
		this.mqBuffer.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqDataLength.
	 * @return the mqDataLength
	 */
	public MqDataLength getMqDataLength() {
		return this.mqDataLength;
	}

	/**
	 * Setter for mqDataLength.
	 * @param reference the new value for mqDataLength
	 */
	public void setMqDataLength(RangeReference reference) {
		this.mqDataLength.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqCorrelid.
	 * @return the mqCorrelid
	 */
	public MqCorrelid getMqCorrelid() {
		return this.mqCorrelid;
	}

	/**
	 * Setter for mqCorrelid.
	 * @param reference the new value for mqCorrelid
	 */
	public void setMqCorrelid(RangeReference reference) {
		this.mqCorrelid.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqMsgId.
	 * @return the mqMsgId
	 */
	public MqMsgId getMqMsgId() {
		return this.mqMsgId;
	}

	/**
	 * Setter for mqMsgId.
	 * @param reference the new value for mqMsgId
	 */
	public void setMqMsgId(RangeReference reference) {
		this.mqMsgId.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqMsgCount.
	 * @return the mqMsgCount
	 */
	public MqMsgCount getMqMsgCount() {
		return this.mqMsgCount;
	}

	/**
	 * Setter for mqMsgCount.
	 * @param reference the new value for mqMsgCount
	 */
	public void setMqMsgCount(RangeReference reference) {
		this.mqMsgCount.setBytes(reference.getBytes());
	}

	/**
	 * Getter for saveCorelid.
	 * @return the saveCorelid
	 */
	public SaveCorelid getSaveCorelid() {
		return this.saveCorelid;
	}

	/**
	 * Setter for saveCorelid.
	 * @param reference the new value for saveCorelid
	 */
	public void setSaveCorelid(RangeReference reference) {
		this.saveCorelid.setBytes(reference.getBytes());
	}

	/**
	 * Getter for saveMsgid.
	 * @return the saveMsgid
	 */
	public SaveMsgid getSaveMsgid() {
		return this.saveMsgid;
	}

	/**
	 * Setter for saveMsgid.
	 * @param reference the new value for saveMsgid
	 */
	public void setSaveMsgid(RangeReference reference) {
		this.saveMsgid.setBytes(reference.getBytes());
	}

	/**
	 * Getter for saveReply2q.
	 * @return the saveReply2q
	 */
	public SaveReply2q getSaveReply2q() {
		return this.saveReply2q;
	}

	/**
	 * Setter for saveReply2q.
	 * @param reference the new value for saveReply2q
	 */
	public void setSaveReply2q(RangeReference reference) {
		this.saveReply2q.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqErrDisplay.
	 * @return the mqErrDisplay
	 */
	public MqErrDisplay getMqErrDisplay() {
		return this.mqErrDisplay;
	}

	/**
	 * Setter for mqErrDisplay.
	 * @param reference the new value for mqErrDisplay
	 */
	public void setMqErrDisplay(RangeReference reference) {
		this.mqErrDisplay.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqGetMessageOptions.
	 * @return the mqGetMessageOptions
	 */
	public MqGetMessageOptions getMqGetMessageOptions() {
		return this.mqGetMessageOptions;
	}

	/**
	 * Setter for mqGetMessageOptions.
	 * @param reference the new value for mqGetMessageOptions
	 */
	public void setMqGetMessageOptions(RangeReference reference) {
		this.mqGetMessageOptions.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqPutMessageOptions.
	 * @return the mqPutMessageOptions
	 */
	public MqPutMessageOptions getMqPutMessageOptions() {
		return this.mqPutMessageOptions;
	}

	/**
	 * Setter for mqPutMessageOptions.
	 * @param reference the new value for mqPutMessageOptions
	 */
	public void setMqPutMessageOptions(RangeReference reference) {
		this.mqPutMessageOptions.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqMessageDescriptor.
	 * @return the mqMessageDescriptor
	 */
	public MqMessageDescriptor getMqMessageDescriptor() {
		return this.mqMessageDescriptor;
	}

	/**
	 * Setter for mqMessageDescriptor.
	 * @param reference the new value for mqMessageDescriptor
	 */
	public void setMqMessageDescriptor(RangeReference reference) {
		this.mqMessageDescriptor.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqObjectDescriptor.
	 * @return the mqObjectDescriptor
	 */
	public MqObjectDescriptor getMqObjectDescriptor() {
		return this.mqObjectDescriptor;
	}

	/**
	 * Setter for mqObjectDescriptor.
	 * @param reference the new value for mqObjectDescriptor
	 */
	public void setMqObjectDescriptor(RangeReference reference) {
		this.mqObjectDescriptor.setBytes(reference.getBytes());
	}

	/**
	 * Getter for mqConstants.
	 * @return the mqConstants
	 */
	public MqConstants getMqConstants() {
		return this.mqConstants;
	}

	/**
	 * Setter for mqConstants.
	 * @param reference the new value for mqConstants
	 */
	public void setMqConstants(RangeReference reference) {
		this.mqConstants.setBytes(reference.getBytes());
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
	 * Getter for mqGetQueueMessage.
	 * @return the mqGetQueueMessage
	 */
	public MqGetQueueMessage getMqGetQueueMessage() {
		return this.mqGetQueueMessage;
	}

	/**
	 * Setter for mqGetQueueMessage.
	 * @param reference the new value for mqGetQueueMessage
	 */
	public void setMqGetQueueMessage(RangeReference reference) {
		this.mqGetQueueMessage.setBytes(reference.getBytes());
	}

	/**
	 * Getter for queueInfo.
	 * @return the queueInfo
	 */
	public QueueInfo getQueueInfo() {
		return this.queueInfo;
	}

	/**
	 * Setter for queueInfo.
	 * @param reference the new value for queueInfo
	 */
	public void setQueueInfo(RangeReference reference) {
		this.queueInfo.setBytes(reference.getBytes());
	}

	/**
	 * Getter for inputQueueHandle.
	 * @return the inputQueueHandle
	 */
	public InputQueueHandle getInputQueueHandle() {
		return this.inputQueueHandle;
	}

	/**
	 * Setter for inputQueueHandle.
	 * @param reference the new value for inputQueueHandle
	 */
	public void setInputQueueHandle(RangeReference reference) {
		this.inputQueueHandle.setBytes(reference.getBytes());
	}

	/**
	 * Getter for outputQueueHandle.
	 * @return the outputQueueHandle
	 */
	public OutputQueueHandle getOutputQueueHandle() {
		return this.outputQueueHandle;
	}

	/**
	 * Setter for outputQueueHandle.
	 * @param reference the new value for outputQueueHandle
	 */
	public void setOutputQueueHandle(RangeReference reference) {
		this.outputQueueHandle.setBytes(reference.getBytes());
	}

	/**
	 * Getter for errorQueueHandle.
	 * @return the errorQueueHandle
	 */
	public ErrorQueueHandle getErrorQueueHandle() {
		return this.errorQueueHandle;
	}

	/**
	 * Setter for errorQueueHandle.
	 * @param reference the new value for errorQueueHandle
	 */
	public void setErrorQueueHandle(RangeReference reference) {
		this.errorQueueHandle.setBytes(reference.getBytes());
	}

	/**
	 * Getter for qmgrHandleConn.
	 * @return the qmgrHandleConn
	 */
	public QmgrHandleConn getQmgrHandleConn() {
		return this.qmgrHandleConn;
	}

	/**
	 * Setter for qmgrHandleConn.
	 * @param reference the new value for qmgrHandleConn
	 */
	public void setQmgrHandleConn(RangeReference reference) {
		this.qmgrHandleConn.setBytes(reference.getBytes());
	}

	/**
	 * Getter for queueMessage.
	 * @return the queueMessage
	 */
	public QueueMessage getQueueMessage() {
		return this.queueMessage;
	}

	/**
	 * Setter for queueMessage.
	 * @param reference the new value for queueMessage
	 */
	public void setQueueMessage(RangeReference reference) {
		this.queueMessage.setBytes(reference.getBytes());
	}

	/**
	 * Getter for requestMessage.
	 * @return the requestMessage
	 */
	public RequestMessage getRequestMessage() {
		return this.requestMessage;
	}

	/**
	 * Setter for requestMessage.
	 * @param reference the new value for requestMessage
	 */
	public void setRequestMessage(RangeReference reference) {
		this.requestMessage.setBytes(reference.getBytes());
	}

	/**
	 * Getter for replyMessage.
	 * @return the replyMessage
	 */
	public ReplyMessage getReplyMessage() {
		return this.replyMessage;
	}

	/**
	 * Setter for replyMessage.
	 * @param reference the new value for replyMessage
	 */
	public void setReplyMessage(RangeReference reference) {
		this.replyMessage.setBytes(reference.getBytes());
	}

	/**
	 * Getter for errorMessage.
	 * @return the errorMessage
	 */
	public ErrorMessage getErrorMessage() {
		return this.errorMessage;
	}

	/**
	 * Setter for errorMessage.
	 * @param reference the new value for errorMessage
	 */
	public void setErrorMessage(RangeReference reference) {
		this.errorMessage.setBytes(reference.getBytes());
	}

	/**
	 * Getter for requestMsgCopy.
	 * @return the requestMsgCopy
	 */
	public RequestMsgCopy getRequestMsgCopy() {
		return this.requestMsgCopy;
	}

	/**
	 * Setter for requestMsgCopy.
	 * @param reference the new value for requestMsgCopy
	 */
	public void setRequestMsgCopy(RangeReference reference) {
		this.requestMsgCopy.setBytes(reference.getBytes());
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
	 * Getter for wsAcctResponse.
	 * @return the wsAcctResponse
	 */
	public WsAcctResponse getWsAcctResponse() {
		return this.wsAcctResponse;
	}

	/**
	 * Setter for wsAcctResponse.
	 * @param reference the new value for wsAcctResponse
	 */
	public void setWsAcctResponse(RangeReference reference) {
		this.wsAcctResponse.setBytes(reference.getBytes());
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
		wsMqMsgFlag = new WsMqMsgFlag(configuration);
		wsRespQueueSts = new WsRespQueueSts(configuration);
		wsErrQueueSts = new WsErrQueueSts(configuration);
		wsReplyQueueSts = new WsReplyQueueSts(configuration);
		wsCicsRespCds = new WsCicsRespCds(configuration);
		wsDateTime = new WsDateTime(configuration);
		mqQueue = new MqQueue(configuration);
		mqQueueReply = new MqQueueReply(configuration);
		mqHconn = new MqHconn(configuration);
		mqConditionCode = new MqConditionCode(configuration);
		mqReasonCode = new MqReasonCode(configuration);
		mqHobj = new MqHobj(configuration);
		mqOptions = new MqOptions(configuration);
		mqBufferLength = new MqBufferLength(configuration);
		mqBuffer = new MqBuffer(configuration);
		mqDataLength = new MqDataLength(configuration);
		mqCorrelid = new MqCorrelid(configuration);
		mqMsgId = new MqMsgId(configuration);
		mqMsgCount = new MqMsgCount(configuration);
		saveCorelid = new SaveCorelid(configuration);
		saveMsgid = new SaveMsgid(configuration);
		saveReply2q = new SaveReply2q(configuration);
		mqErrDisplay = new MqErrDisplay(configuration);
		mqGetMessageOptions = new MqGetMessageOptions(configuration);
		mqPutMessageOptions = new MqPutMessageOptions(configuration);
		mqMessageDescriptor = new MqMessageDescriptor(configuration);
		mqObjectDescriptor = new MqObjectDescriptor(configuration);
		mqConstants = new MqConstants(configuration);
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
		mqGetQueueMessage = new MqGetQueueMessage(configuration);
		queueInfo = new QueueInfo(configuration);
		inputQueueHandle = new InputQueueHandle(configuration);
		outputQueueHandle = new OutputQueueHandle(configuration);
		errorQueueHandle = new ErrorQueueHandle(configuration);
		qmgrHandleConn = new QmgrHandleConn(configuration);
		queueMessage = new QueueMessage(configuration);
		requestMessage = new RequestMessage(configuration);
		replyMessage = new ReplyMessage(configuration);
		errorMessage = new ErrorMessage(configuration);
		requestMsgCopy = new RequestMsgCopy(configuration);
		wsVariables = new WsVariables(configuration);
		wsAcctResponse = new WsAcctResponse(configuration);
		accountRecord = new AccountRecord(configuration);
	}
	
	private void initLinkage(Configuration configuration) {
		dfheiblk = new Dfheiblk(configuration, EntityUtils.getUnlinkedRecord());
		dfhcommarea = new Dfhcommarea(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(wsMqMsgFlag, wsRespQueueSts, wsErrQueueSts, wsReplyQueueSts, wsCicsRespCds, wsDateTime, mqQueue, mqQueueReply, mqHconn, mqConditionCode, mqReasonCode, mqHobj, mqOptions, mqBufferLength, mqBuffer, mqDataLength, mqCorrelid, mqMsgId, mqMsgCount, saveCorelid, saveMsgid, saveReply2q, mqErrDisplay, mqGetMessageOptions, mqPutMessageOptions, mqMessageDescriptor, mqObjectDescriptor, mqConstants, cmqvMqait, cmqvMqbmho, cmqvMqbo, cmqvMqcbc, cmqvMqcbd, cmqvMqvs, cmqvMqcih, cmqvMqcmho, cmqvMqctlo, cmqvMqsco, cmqvMqcsp, cmqvMqcno, cmqvMqdh, cmqvMqdlh, cmqvMqdmho, cmqvMqdmpo, cmqvMqgmo, cmqvMqiih, cmqvMqimpo, cmqvMqmd, cmqvMqmde, cmqvMqmd1, cmqvMqmd2, cmqvMqmhbo, cmqvMqod, cmqvMqpd, cmqvMqpmo, cmqvMqrfh, cmqvMqrfh2, cmqvMqrmh, cmqvMqsd, cmqvMqsmpo, cmqvMqsro, cmqvMqsts, cmqvMqtm, cmqvMqtmc, cmqvMqwih, cmqvMqxqh, cmqvMqhc, cmqvMqqt, cmqvMqnc, cmqvMqcfr, cmqvMqsvc, cmqvMqadopt, cmqvMqdlv, cmqvMqdc, cmqvMqusrc, cmqvMqho, cmqvMqop, cmqvMqhm, cmqvMqba, cmqvMqoo, cmqvMqtype, cmqvMqstat, cmqvMqso, cmqvMqsr, cmqvMq, mqGetQueueMessage, queueInfo, inputQueueHandle, outputQueueHandle, errorQueueHandle, qmgrHandleConn, queueMessage, requestMessage, replyMessage, errorMessage, requestMsgCopy, wsVariables, wsAcctResponse, accountRecord);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCoacct01Context:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("Dfheiblk : [").append(dfheiblk.toString()).append("]\n");
		toSB.append("Dfhcommarea : [").append(dfhcommarea.toString()).append("]\n");
		return toSB.toString();
	}

}
