package com.mon.supertest.test.service.impl;

import com.mon.supertest.common.business.file.support.dao.FileIds;
import com.mon.supertest.common.business.report.support.Ta0060p1P1det01;
import com.mon.supertest.common.business.report.support.Ta0060p1P1eor;
import com.mon.supertest.common.business.report.support.Ta0060p1P1hdg;
import com.mon.supertest.common.business.report.support.Ta0060p1P1noact;
import com.mon.supertest.common.business.report.support.Ta0060p1P1tot01;
import com.mon.supertest.common.business.report.support.Ta0060p2P2det01;
import com.mon.supertest.common.business.report.support.Ta0060p2P2eor;
import com.mon.supertest.common.business.report.support.Ta0060p2P2hdg;
import com.mon.supertest.common.business.report.support.Ta0060p2P2noact;
import com.mon.supertest.common.business.report.support.Ta0060p2P2tot01;
import com.mon.supertest.cq0400.business.context.Cq0400Context;
import com.mon.supertest.ta0060.business.SndOPRMsg.Apierror;
import com.mon.supertest.ta0060.business.SndOPRMsg.Message;
import com.mon.supertest.ta0060.business.SndOPRMsg.Msgdtalen;
import com.mon.supertest.ta0060.business.SndOPRMsg.Msgquelist;
import com.mon.supertest.ta0060.business.SndOPRMsg.Msgqueuenbr;
import com.mon.supertest.ta0060.business.SndOPRMsg.Qualmsgfile;
import com.mon.supertest.ta0060.business.SndOPRMsg.Rcvm0100;
import com.mon.supertest.ta0060.business.SndOPRMsg.Rrecvlen;
import com.mon.supertest.ta0060.business.SndOPRMsg.Rstackcnt;
import com.mon.supertest.ta0060.business.SndOPRMsg.Rwait;
import com.mon.supertest.ta0060.business.context.Ta0060Context;
import com.mon.supertest.ta0060.business.model.Ta0060Constant;
import com.mon.supertest.ta0060.service.DataHolderMapper;
import com.mon.supertest.ta0060.service.Ta0060Process;
import com.netfective.bluage.gapwalk.dataarea.support.DataAreaFactory;
import com.netfective.bluage.gapwalk.dataarea.support.LocalDataAreaHelper;
import com.netfective.bluage.gapwalk.datasimplifier.data.Record;
import com.netfective.bluage.gapwalk.datasimplifier.elementary.Alphanumeric;
import com.netfective.bluage.gapwalk.datasimplifier.elementary.Pointer;
import com.netfective.bluage.gapwalk.datasimplifier.elementary.ZonedDecimal;
import com.netfective.bluage.gapwalk.datasimplifier.utils.ByteArrayUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.StringUtils;
import com.netfective.bluage.gapwalk.rt.blu4iv.DAOCycleManager;
import com.netfective.bluage.gapwalk.rt.blu4iv.DAOManager;
import com.netfective.bluage.gapwalk.rt.blu4iv.EntityDao.EOpenMode;
import com.netfective.bluage.gapwalk.rt.blu4iv.ErrorContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.utils.EntityUtils;
import com.netfective.bluage.gapwalk.runtime.statements.CallHandler;
import com.netfective.bluage.gapwalk.runtime.statements.DataQueueBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.DateHelper;
import com.netfective.bluage.gapwalk.runtime.statements.MessageHandlingBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.PrintHandler;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.stereotype.Service;

/**
 * Class Ta0060ProcessImpl
 * 
 * Defines application services for Ta0060Process
 * @see Ta0060Process
 */
@Service("com.mon.supertest.ta0060.service.Ta0060Process")
@Import({
com.netfective.bluage.gapwalk.dataarea.support.DataAreaFactory.class,com.mon.supertest.ta0060.service.DataHolderMapper.class 
}) 	
@org.springframework.context.annotation.Lazy
public class Ta0060ProcessImpl implements Ta0060Process {

	/**
	 * The logger.
	 */
	private static final Logger always = LoggerFactory.getLogger(Ta0060ProcessImpl.class);

	@Autowired
	private DataAreaFactory dataAreaFactory;

	@Autowired
	private DataHolderMapper mapper;
	 private LocalDataAreaHelper localDataAreaHelper = new LocalDataAreaHelper();
	/**
	 * Process operation main.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void main(final Ta0060Context ctx, final ExecutionController ctrl) {
		/* 
		¬   TA0060 - Print Tran S