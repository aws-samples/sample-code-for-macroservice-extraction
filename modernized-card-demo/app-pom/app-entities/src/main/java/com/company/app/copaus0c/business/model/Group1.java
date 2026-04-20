package com.company.app.copaus0c.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Union;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.BinaryType;
/**
 * Data simplifier entity Group1.
 * 
 * <p>About 'copau0ai' field, <br>uml entity: com.company.app.copaus0c.business.model.Copau0ai
 * <br></p>
 * 
 * <p>About 'copau0ao' field, <br>uml entity: com.company.app.copaus0c.business.model.Copau0ao
 * <br></p>
 * 
 * @see RecordEntity
 */
public class Group1 extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Union union = new Union(root);
	
	/**
	 * BMS Copybook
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
	 */
	private final Group copau0ai = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(copau0ai,new AlphanumericType(12));
	private final Elementary trnnamel = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union1 = new Union(copau0ai);
	private final Elementary trnnamef = new Elementary(union1,new AlphanumericType(1));
	private final Group group = new Group(union1);
	private final Elementary trnnamea = new Elementary(group,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary trnnamei = new Elementary(copau0ai,new AlphanumericType(4));
	private final Elementary title01l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union2 = new Union(copau0ai);
	private final Elementary title01f = new Elementary(union2,new AlphanumericType(1));
	private final Group group1 = new Group(union2);
	private final Elementary title01a = new Elementary(group1,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary title01i = new Elementary(copau0ai,new AlphanumericType(40));
	private final Elementary curdatel = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union3 = new Union(copau0ai);
	private final Elementary curdatef = new Elementary(union3,new AlphanumericType(1));
	private final Group group2 = new Group(union3);
	private final Elementary curdatea = new Elementary(group2,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary curdatei = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary pgmnamel = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union4 = new Union(copau0ai);
	private final Elementary pgmnamef = new Elementary(union4,new AlphanumericType(1));
	private final Group group3 = new Group(union4);
	private final Elementary pgmnamea = new Elementary(group3,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler4 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pgmnamei = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary title02l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union5 = new Union(copau0ai);
	private final Elementary title02f = new Elementary(union5,new AlphanumericType(1));
	private final Group group4 = new Group(union5);
	private final Elementary title02a = new Elementary(group4,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler5 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary title02i = new Elementary(copau0ai,new AlphanumericType(40));
	private final Elementary curtimel = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union6 = new Union(copau0ai);
	private final Elementary curtimef = new Elementary(union6,new AlphanumericType(1));
	private final Group group5 = new Group(union6);
	private final Elementary curtimea = new Elementary(group5,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler6 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary curtimei = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary acctidl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union7 = new Union(copau0ai);
	private final Elementary acctidf = new Elementary(union7,new AlphanumericType(1));
	private final Group group6 = new Group(union7);
	private final Elementary acctida = new Elementary(group6,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler7 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary acctidi = new Elementary(copau0ai,new AlphanumericType(11));
	private final Elementary cnamel = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union8 = new Union(copau0ai);
	private final Elementary cnamef = new Elementary(union8,new AlphanumericType(1));
	private final Group group7 = new Group(union8);
	private final Elementary cnamea = new Elementary(group7,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler8 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary cnamei = new Elementary(copau0ai,new AlphanumericType(25));
	private final Elementary custidl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union9 = new Union(copau0ai);
	private final Elementary custidf = new Elementary(union9,new AlphanumericType(1));
	private final Group group8 = new Group(union9);
	private final Elementary custida = new Elementary(group8,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler9 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary custidi = new Elementary(copau0ai,new AlphanumericType(9));
	private final Elementary addr001l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union10 = new Union(copau0ai);
	private final Elementary addr001f = new Elementary(union10,new AlphanumericType(1));
	private final Group group9 = new Group(union10);
	private final Elementary addr001a = new Elementary(group9,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler10 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary addr001i = new Elementary(copau0ai,new AlphanumericType(25));
	private final Elementary accstatl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union11 = new Union(copau0ai);
	private final Elementary accstatf = new Elementary(union11,new AlphanumericType(1));
	private final Group group10 = new Group(union11);
	private final Elementary accstata = new Elementary(group10,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler11 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary accstati = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary addr002l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union12 = new Union(copau0ai);
	private final Elementary addr002f = new Elementary(union12,new AlphanumericType(1));
	private final Group group11 = new Group(union12);
	private final Elementary addr002a = new Elementary(group11,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler12 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary addr002i = new Elementary(copau0ai,new AlphanumericType(25));
	private final Elementary phone1l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union13 = new Union(copau0ai);
	private final Elementary phone1f = new Elementary(union13,new AlphanumericType(1));
	private final Group group12 = new Group(union13);
	private final Elementary phone1a = new Elementary(group12,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler13 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary phone1i = new Elementary(copau0ai,new AlphanumericType(13));
	private final Elementary apprcntl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union14 = new Union(copau0ai);
	private final Elementary apprcntf = new Elementary(union14,new AlphanumericType(1));
	private final Group group13 = new Group(union14);
	private final Elementary apprcnta = new Elementary(group13,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler14 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary apprcnti = new Elementary(copau0ai,new AlphanumericType(3));
	private final Elementary declcntl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union15 = new Union(copau0ai);
	private final Elementary declcntf = new Elementary(union15,new AlphanumericType(1));
	private final Group group14 = new Group(union15);
	private final Elementary declcnta = new Elementary(group14,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler15 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary declcnti = new Elementary(copau0ai,new AlphanumericType(3));
	private final Elementary credliml = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union16 = new Union(copau0ai);
	private final Elementary credlimf = new Elementary(union16,new AlphanumericType(1));
	private final Group group15 = new Group(union16);
	private final Elementary credlima = new Elementary(group15,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler16 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary credlimi = new Elementary(copau0ai,new AlphanumericType(12));
	private final Elementary cashliml = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union17 = new Union(copau0ai);
	private final Elementary cashlimf = new Elementary(union17,new AlphanumericType(1));
	private final Group group16 = new Group(union17);
	private final Elementary cashlima = new Elementary(group16,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler17 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary cashlimi = new Elementary(copau0ai,new AlphanumericType(9));
	private final Elementary appramtl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union18 = new Union(copau0ai);
	private final Elementary appramtf = new Elementary(union18,new AlphanumericType(1));
	private final Group group17 = new Group(union18);
	private final Elementary appramta = new Elementary(group17,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler18 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary appramti = new Elementary(copau0ai,new AlphanumericType(10));
	private final Elementary credball = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union19 = new Union(copau0ai);
	private final Elementary credbalf = new Elementary(union19,new AlphanumericType(1));
	private final Group group18 = new Group(union19);
	private final Elementary credbala = new Elementary(group18,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler19 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary credbali = new Elementary(copau0ai,new AlphanumericType(12));
	private final Elementary cashball = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union20 = new Union(copau0ai);
	private final Elementary cashbalf = new Elementary(union20,new AlphanumericType(1));
	private final Group group19 = new Group(union20);
	private final Elementary cashbala = new Elementary(group19,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler20 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary cashbali = new Elementary(copau0ai,new AlphanumericType(9));
	private final Elementary declamtl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union21 = new Union(copau0ai);
	private final Elementary declamtf = new Elementary(union21,new AlphanumericType(1));
	private final Group group20 = new Group(union21);
	private final Elementary declamta = new Elementary(group20,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler21 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary declamti = new Elementary(copau0ai,new AlphanumericType(10));
	private final Elementary sel0001l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union22 = new Union(copau0ai);
	private final Elementary sel0001f = new Elementary(union22,new AlphanumericType(1));
	private final Group group21 = new Group(union22);
	private final Elementary sel0001a = new Elementary(group21,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler22 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary sel0001i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary trnid01l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union23 = new Union(copau0ai);
	private final Elementary trnid01f = new Elementary(union23,new AlphanumericType(1));
	private final Group group22 = new Group(union23);
	private final Elementary trnid01a = new Elementary(group22,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler23 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary trnid01i = new Elementary(copau0ai,new AlphanumericType(16));
	private final Elementary pdate01l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union24 = new Union(copau0ai);
	private final Elementary pdate01f = new Elementary(union24,new AlphanumericType(1));
	private final Group group23 = new Group(union24);
	private final Elementary pdate01a = new Elementary(group23,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler24 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pdate01i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptime01l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union25 = new Union(copau0ai);
	private final Elementary ptime01f = new Elementary(union25,new AlphanumericType(1));
	private final Group group24 = new Group(union25);
	private final Elementary ptime01a = new Elementary(group24,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler25 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptime01i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptype01l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union26 = new Union(copau0ai);
	private final Elementary ptype01f = new Elementary(union26,new AlphanumericType(1));
	private final Group group25 = new Group(union26);
	private final Elementary ptype01a = new Elementary(group25,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler26 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptype01i = new Elementary(copau0ai,new AlphanumericType(4));
	private final Elementary paprv01l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union27 = new Union(copau0ai);
	private final Elementary paprv01f = new Elementary(union27,new AlphanumericType(1));
	private final Group group26 = new Group(union27);
	private final Elementary paprv01a = new Elementary(group26,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler27 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary paprv01i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pstat01l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union28 = new Union(copau0ai);
	private final Elementary pstat01f = new Elementary(union28,new AlphanumericType(1));
	private final Group group27 = new Group(union28);
	private final Elementary pstat01a = new Elementary(group27,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler28 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pstat01i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pamt001l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union29 = new Union(copau0ai);
	private final Elementary pamt001f = new Elementary(union29,new AlphanumericType(1));
	private final Group group28 = new Group(union29);
	private final Elementary pamt001a = new Elementary(group28,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler29 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pamt001i = new Elementary(copau0ai,new AlphanumericType(12));
	private final Elementary sel0002l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union30 = new Union(copau0ai);
	private final Elementary sel0002f = new Elementary(union30,new AlphanumericType(1));
	private final Group group29 = new Group(union30);
	private final Elementary sel0002a = new Elementary(group29,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler30 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary sel0002i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary trnid02l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union31 = new Union(copau0ai);
	private final Elementary trnid02f = new Elementary(union31,new AlphanumericType(1));
	private final Group group30 = new Group(union31);
	private final Elementary trnid02a = new Elementary(group30,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler31 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary trnid02i = new Elementary(copau0ai,new AlphanumericType(16));
	private final Elementary pdate02l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union32 = new Union(copau0ai);
	private final Elementary pdate02f = new Elementary(union32,new AlphanumericType(1));
	private final Group group31 = new Group(union32);
	private final Elementary pdate02a = new Elementary(group31,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler32 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pdate02i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptime02l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union33 = new Union(copau0ai);
	private final Elementary ptime02f = new Elementary(union33,new AlphanumericType(1));
	private final Group group32 = new Group(union33);
	private final Elementary ptime02a = new Elementary(group32,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler33 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptime02i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptype02l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union34 = new Union(copau0ai);
	private final Elementary ptype02f = new Elementary(union34,new AlphanumericType(1));
	private final Group group33 = new Group(union34);
	private final Elementary ptype02a = new Elementary(group33,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler34 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptype02i = new Elementary(copau0ai,new AlphanumericType(4));
	private final Elementary paprv02l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union35 = new Union(copau0ai);
	private final Elementary paprv02f = new Elementary(union35,new AlphanumericType(1));
	private final Group group34 = new Group(union35);
	private final Elementary paprv02a = new Elementary(group34,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler35 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary paprv02i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pstat02l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union36 = new Union(copau0ai);
	private final Elementary pstat02f = new Elementary(union36,new AlphanumericType(1));
	private final Group group35 = new Group(union36);
	private final Elementary pstat02a = new Elementary(group35,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler36 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pstat02i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pamt002l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union37 = new Union(copau0ai);
	private final Elementary pamt002f = new Elementary(union37,new AlphanumericType(1));
	private final Group group36 = new Group(union37);
	private final Elementary pamt002a = new Elementary(group36,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler37 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pamt002i = new Elementary(copau0ai,new AlphanumericType(12));
	private final Elementary sel0003l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union38 = new Union(copau0ai);
	private final Elementary sel0003f = new Elementary(union38,new AlphanumericType(1));
	private final Group group37 = new Group(union38);
	private final Elementary sel0003a = new Elementary(group37,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler38 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary sel0003i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary trnid03l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union39 = new Union(copau0ai);
	private final Elementary trnid03f = new Elementary(union39,new AlphanumericType(1));
	private final Group group38 = new Group(union39);
	private final Elementary trnid03a = new Elementary(group38,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler39 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary trnid03i = new Elementary(copau0ai,new AlphanumericType(16));
	private final Elementary pdate03l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union40 = new Union(copau0ai);
	private final Elementary pdate03f = new Elementary(union40,new AlphanumericType(1));
	private final Group group39 = new Group(union40);
	private final Elementary pdate03a = new Elementary(group39,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler40 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pdate03i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptime03l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union41 = new Union(copau0ai);
	private final Elementary ptime03f = new Elementary(union41,new AlphanumericType(1));
	private final Group group40 = new Group(union41);
	private final Elementary ptime03a = new Elementary(group40,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler41 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptime03i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptype03l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union42 = new Union(copau0ai);
	private final Elementary ptype03f = new Elementary(union42,new AlphanumericType(1));
	private final Group group41 = new Group(union42);
	private final Elementary ptype03a = new Elementary(group41,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler42 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptype03i = new Elementary(copau0ai,new AlphanumericType(4));
	private final Elementary paprv03l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union43 = new Union(copau0ai);
	private final Elementary paprv03f = new Elementary(union43,new AlphanumericType(1));
	private final Group group42 = new Group(union43);
	private final Elementary paprv03a = new Elementary(group42,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler43 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary paprv03i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pstat03l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union44 = new Union(copau0ai);
	private final Elementary pstat03f = new Elementary(union44,new AlphanumericType(1));
	private final Group group43 = new Group(union44);
	private final Elementary pstat03a = new Elementary(group43,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler44 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pstat03i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pamt003l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union45 = new Union(copau0ai);
	private final Elementary pamt003f = new Elementary(union45,new AlphanumericType(1));
	private final Group group44 = new Group(union45);
	private final Elementary pamt003a = new Elementary(group44,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler45 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pamt003i = new Elementary(copau0ai,new AlphanumericType(12));
	private final Elementary sel0004l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union46 = new Union(copau0ai);
	private final Elementary sel0004f = new Elementary(union46,new AlphanumericType(1));
	private final Group group45 = new Group(union46);
	private final Elementary sel0004a = new Elementary(group45,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler46 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary sel0004i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary trnid04l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union47 = new Union(copau0ai);
	private final Elementary trnid04f = new Elementary(union47,new AlphanumericType(1));
	private final Group group46 = new Group(union47);
	private final Elementary trnid04a = new Elementary(group46,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler47 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary trnid04i = new Elementary(copau0ai,new AlphanumericType(16));
	private final Elementary pdate04l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union48 = new Union(copau0ai);
	private final Elementary pdate04f = new Elementary(union48,new AlphanumericType(1));
	private final Group group47 = new Group(union48);
	private final Elementary pdate04a = new Elementary(group47,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler48 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pdate04i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptime04l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union49 = new Union(copau0ai);
	private final Elementary ptime04f = new Elementary(union49,new AlphanumericType(1));
	private final Group group48 = new Group(union49);
	private final Elementary ptime04a = new Elementary(group48,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler49 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptime04i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptype04l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union50 = new Union(copau0ai);
	private final Elementary ptype04f = new Elementary(union50,new AlphanumericType(1));
	private final Group group49 = new Group(union50);
	private final Elementary ptype04a = new Elementary(group49,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler50 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptype04i = new Elementary(copau0ai,new AlphanumericType(4));
	private final Elementary paprv04l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union51 = new Union(copau0ai);
	private final Elementary paprv04f = new Elementary(union51,new AlphanumericType(1));
	private final Group group50 = new Group(union51);
	private final Elementary paprv04a = new Elementary(group50,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler51 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary paprv04i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pstat04l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union52 = new Union(copau0ai);
	private final Elementary pstat04f = new Elementary(union52,new AlphanumericType(1));
	private final Group group51 = new Group(union52);
	private final Elementary pstat04a = new Elementary(group51,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler52 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pstat04i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pamt004l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union53 = new Union(copau0ai);
	private final Elementary pamt004f = new Elementary(union53,new AlphanumericType(1));
	private final Group group52 = new Group(union53);
	private final Elementary pamt004a = new Elementary(group52,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler53 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pamt004i = new Elementary(copau0ai,new AlphanumericType(12));
	private final Elementary trnid05l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union54 = new Union(copau0ai);
	private final Elementary trnid05f = new Elementary(union54,new AlphanumericType(1));
	private final Group group53 = new Group(union54);
	private final Elementary trnid05a = new Elementary(group53,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler54 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary trnid05i = new Elementary(copau0ai,new AlphanumericType(16));
	private final Elementary pdate05l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union55 = new Union(copau0ai);
	private final Elementary pdate05f = new Elementary(union55,new AlphanumericType(1));
	private final Group group54 = new Group(union55);
	private final Elementary pdate05a = new Elementary(group54,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler55 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pdate05i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptime05l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union56 = new Union(copau0ai);
	private final Elementary ptime05f = new Elementary(union56,new AlphanumericType(1));
	private final Group group55 = new Group(union56);
	private final Elementary ptime05a = new Elementary(group55,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler56 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptime05i = new Elementary(copau0ai,new AlphanumericType(8));
	private final Elementary ptype05l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union57 = new Union(copau0ai);
	private final Elementary ptype05f = new Elementary(union57,new AlphanumericType(1));
	private final Group group56 = new Group(union57);
	private final Elementary ptype05a = new Elementary(group56,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler57 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary ptype05i = new Elementary(copau0ai,new AlphanumericType(4));
	private final Elementary paprv05l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union58 = new Union(copau0ai);
	private final Elementary paprv05f = new Elementary(union58,new AlphanumericType(1));
	private final Group group57 = new Group(union58);
	private final Elementary paprv05a = new Elementary(group57,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler58 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary paprv05i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pstat05l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union59 = new Union(copau0ai);
	private final Elementary pstat05f = new Elementary(union59,new AlphanumericType(1));
	private final Group group58 = new Group(union59);
	private final Elementary pstat05a = new Elementary(group58,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler59 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pstat05i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary pamt005l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union60 = new Union(copau0ai);
	private final Elementary pamt005f = new Elementary(union60,new AlphanumericType(1));
	private final Group group59 = new Group(union60);
	private final Elementary pamt005a = new Elementary(group59,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler60 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary pamt005i = new Elementary(copau0ai,new AlphanumericType(12));
	private final Elementary sel0005l = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union61 = new Union(copau0ai);
	private final Elementary sel0005f = new Elementary(union61,new AlphanumericType(1));
	private final Group group60 = new Group(union61);
	private final Elementary sel0005a = new Elementary(group60,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler61 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary sel0005i = new Elementary(copau0ai,new AlphanumericType(1));
	private final Elementary errmsgl = new Elementary(copau0ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union62 = new Union(copau0ai);
	private final Elementary errmsgf = new Elementary(union62,new AlphanumericType(1));
	private final Group group61 = new Group(union62);
	private final Elementary errmsga = new Elementary(group61,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler62 = new Filler(copau0ai,new AlphanumericType(4));
	private final Elementary errmsgi = new Elementary(copau0ai,new AlphanumericType(78));
	private final Group copau0ao = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler63 = new Filler(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler64 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary trnnamec = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnnamep = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnnameh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnnamev = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnnameo = new Elementary(copau0ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler65 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary title01c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title01p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title01h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title01v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title01o = new Elementary(copau0ao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler66 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary curdatec = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curdatep = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curdateh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curdatev = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curdateo = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler67 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pgmnamec = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pgmnamep = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pgmnameh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pgmnamev = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pgmnameo = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler68 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary title02c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title02p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title02h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title02v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary title02o = new Elementary(copau0ao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler69 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary curtimec = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curtimep = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curtimeh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curtimev = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary curtimeo = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler70 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary acctidc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary acctidp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary acctidh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary acctidv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary acctido = new Elementary(copau0ao,new AlphanumericType(11));
	@SuppressWarnings("unused")
	private final Filler filler71 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary cnamec = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cnamep = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cnameh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cnamev = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cnameo = new Elementary(copau0ao,new AlphanumericType(25));
	@SuppressWarnings("unused")
	private final Filler filler72 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary custidc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary custidp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary custidh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary custidv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary custido = new Elementary(copau0ao,new AlphanumericType(9));
	@SuppressWarnings("unused")
	private final Filler filler73 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary addr001c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr001p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr001h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr001v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr001o = new Elementary(copau0ao,new AlphanumericType(25));
	@SuppressWarnings("unused")
	private final Filler filler74 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary accstatc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary accstatp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary accstath = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary accstatv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary accstato = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler75 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary addr002c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr002p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr002h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr002v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary addr002o = new Elementary(copau0ao,new AlphanumericType(25));
	@SuppressWarnings("unused")
	private final Filler filler76 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary phone1c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary phone1p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary phone1h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary phone1v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary phone1o = new Elementary(copau0ao,new AlphanumericType(13));
	@SuppressWarnings("unused")
	private final Filler filler77 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary apprcntc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary apprcntp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary apprcnth = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary apprcntv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary apprcnto = new Elementary(copau0ao,new AlphanumericType(3));
	@SuppressWarnings("unused")
	private final Filler filler78 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary declcntc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declcntp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declcnth = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declcntv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declcnto = new Elementary(copau0ao,new AlphanumericType(3));
	@SuppressWarnings("unused")
	private final Filler filler79 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary credlimc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credlimp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credlimh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credlimv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credlimo = new Elementary(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler80 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary cashlimc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashlimp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashlimh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashlimv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashlimo = new Elementary(copau0ao,new AlphanumericType(9));
	@SuppressWarnings("unused")
	private final Filler filler81 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary appramtc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary appramtp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary appramth = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary appramtv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary appramto = new Elementary(copau0ao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler82 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary credbalc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credbalp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credbalh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credbalv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary credbalo = new Elementary(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler83 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary cashbalc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashbalp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashbalh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashbalv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary cashbalo = new Elementary(copau0ao,new AlphanumericType(9));
	@SuppressWarnings("unused")
	private final Filler filler84 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary declamtc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declamtp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declamth = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declamtv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary declamto = new Elementary(copau0ao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler85 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary sel0001c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0001p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0001h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0001v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0001o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler86 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary trnid01c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid01p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid01h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid01v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid01o = new Elementary(copau0ao,new AlphanumericType(16));
	@SuppressWarnings("unused")
	private final Filler filler87 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pdate01c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate01p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate01h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate01v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate01o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler88 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptime01c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime01p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime01h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime01v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime01o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler89 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptype01c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype01p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype01h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype01v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype01o = new Elementary(copau0ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler90 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary paprv01c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv01p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv01h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv01v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv01o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler91 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pstat01c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat01p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat01h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat01v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat01o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler92 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pamt001c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt001p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt001h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt001v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt001o = new Elementary(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler93 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary sel0002c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0002p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0002h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0002v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0002o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler94 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary trnid02c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid02p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid02h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid02v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid02o = new Elementary(copau0ao,new AlphanumericType(16));
	@SuppressWarnings("unused")
	private final Filler filler95 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pdate02c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate02p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate02h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate02v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate02o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler96 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptime02c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime02p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime02h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime02v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime02o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler97 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptype02c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype02p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype02h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype02v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype02o = new Elementary(copau0ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler98 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary paprv02c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv02p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv02h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv02v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv02o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler99 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pstat02c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat02p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat02h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat02v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat02o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler100 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pamt002c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt002p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt002h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt002v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt002o = new Elementary(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler101 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary sel0003c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0003p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0003h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0003v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0003o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler102 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary trnid03c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid03p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid03h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid03v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid03o = new Elementary(copau0ao,new AlphanumericType(16));
	@SuppressWarnings("unused")
	private final Filler filler103 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pdate03c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate03p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate03h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate03v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate03o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler104 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptime03c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime03p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime03h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime03v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime03o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler105 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptype03c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype03p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype03h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype03v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype03o = new Elementary(copau0ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler106 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary paprv03c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv03p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv03h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv03v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv03o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler107 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pstat03c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat03p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat03h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat03v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat03o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler108 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pamt003c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt003p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt003h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt003v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt003o = new Elementary(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler109 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary sel0004c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0004p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0004h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0004v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0004o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler110 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary trnid04c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid04p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid04h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid04v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid04o = new Elementary(copau0ao,new AlphanumericType(16));
	@SuppressWarnings("unused")
	private final Filler filler111 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pdate04c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate04p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate04h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate04v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate04o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler112 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptime04c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime04p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime04h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime04v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime04o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler113 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptype04c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype04p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype04h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype04v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype04o = new Elementary(copau0ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler114 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary paprv04c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv04p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv04h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv04v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv04o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler115 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pstat04c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat04p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat04h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat04v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat04o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler116 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pamt004c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt004p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt004h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt004v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt004o = new Elementary(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler117 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary trnid05c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid05p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid05h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid05v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary trnid05o = new Elementary(copau0ao,new AlphanumericType(16));
	@SuppressWarnings("unused")
	private final Filler filler118 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pdate05c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate05p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate05h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate05v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pdate05o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler119 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptime05c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime05p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime05h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime05v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptime05o = new Elementary(copau0ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler120 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary ptype05c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype05p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype05h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype05v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary ptype05o = new Elementary(copau0ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler121 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary paprv05c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv05p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv05h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv05v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary paprv05o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler122 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pstat05c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat05p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat05h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat05v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pstat05o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler123 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary pamt005c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt005p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt005h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt005v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary pamt005o = new Elementary(copau0ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler124 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary sel0005c = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0005p = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0005h = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0005v = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary sel0005o = new Elementary(copau0ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler125 = new Filler(copau0ao,new AlphanumericType(3));
	private final Elementary errmsgc = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary errmsgp = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary errmsgh = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary errmsgv = new Elementary(copau0ao,new AlphanumericType(1));
	private final Elementary errmsgo = new Elementary(copau0ao,new AlphanumericType(78));
	
	/**
	 * Instantiate a new Group1 with a default record.
	 * @param configuration the configuration
	 */
	public Group1(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Group1 bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Group1(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	
	/**
	 * Gets the reference for attribute copau0ai.
	 * @return the copau0ai attribute reference
	 */
	public RangeReference getCopau0aiReference() {
		return copau0ai.getReference();
	}	
				
	/**
	 * Setter for copau0ai .
	 */
   	public void setCopau0ai(RangeReference reference) {
       	copau0ai.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute trnnamel.
	 * @return the trnnamel attribute reference
	 */
	public ElementaryRangeReference getTrnnamelReference() {
		return trnnamel.getReference();
	}

	/**
	 * Getter for trnnamel attribute.
	 * @return trnnamel attribute
	 */
	public int getTrnnamel() {
		return trnnamel.getValue();
	}

	/**
	 * Setter for trnnamel attribute.
	 * @param trnnamel the new value of trnnamel
	 */
	public void setTrnnamel(int trnnamel) {
		this.trnnamel.setValue(trnnamel);
	}
	/**
	 * Gets the reference for attribute trnnamef.
	 * @return the trnnamef attribute reference
	 */
	public ElementaryRangeReference getTrnnamefReference() {
		return trnnamef.getReference();
	}

	/**
	 * Getter for trnnamef attribute.
	 * @return trnnamef attribute
	 */
	public String getTrnnamef() {
		return trnnamef.getValue();
	}

	/**
	 * Setter for trnnamef attribute.
	 * @param trnnamef the new value of trnnamef
	 */
	public void setTrnnamef(String trnnamef) {
		this.trnnamef.setValue(trnnamef);
	}
	/**
	 * Gets the reference for attribute trnnamea.
	 * @return the trnnamea attribute reference
	 */
	public ElementaryRangeReference getTrnnameaReference() {
		return trnnamea.getReference();
	}

	/**
	 * Getter for trnnamea attribute.
	 * @return trnnamea attribute
	 */
	public String getTrnnamea() {
		return trnnamea.getValue();
	}

	/**
	 * Setter for trnnamea attribute.
	 * @param trnnamea the new value of trnnamea
	 */
	public void setTrnnamea(String trnnamea) {
		this.trnnamea.setValue(trnnamea);
	}
	/**
	 * Gets the reference for attribute trnnamei.
	 * @return the trnnamei attribute reference
	 */
	public ElementaryRangeReference getTrnnameiReference() {
		return trnnamei.getReference();
	}

	/**
	 * Getter for trnnamei attribute.
	 * @return trnnamei attribute
	 */
	public String getTrnnamei() {
		return trnnamei.getValue();
	}

	/**
	 * Setter for trnnamei attribute.
	 * @param trnnamei the new value of trnnamei
	 */
	public void setTrnnamei(String trnnamei) {
		this.trnnamei.setValue(trnnamei);
	}
	/**
	 * Gets the reference for attribute title01l.
	 * @return the title01l attribute reference
	 */
	public ElementaryRangeReference getTitle01lReference() {
		return title01l.getReference();
	}

	/**
	 * Getter for title01l attribute.
	 * @return title01l attribute
	 */
	public int getTitle01l() {
		return title01l.getValue();
	}

	/**
	 * Setter for title01l attribute.
	 * @param title01l the new value of title01l
	 */
	public void setTitle01l(int title01l) {
		this.title01l.setValue(title01l);
	}
	/**
	 * Gets the reference for attribute title01f.
	 * @return the title01f attribute reference
	 */
	public ElementaryRangeReference getTitle01fReference() {
		return title01f.getReference();
	}

	/**
	 * Getter for title01f attribute.
	 * @return title01f attribute
	 */
	public String getTitle01f() {
		return title01f.getValue();
	}

	/**
	 * Setter for title01f attribute.
	 * @param title01f the new value of title01f
	 */
	public void setTitle01f(String title01f) {
		this.title01f.setValue(title01f);
	}
	/**
	 * Gets the reference for attribute title01a.
	 * @return the title01a attribute reference
	 */
	public ElementaryRangeReference getTitle01aReference() {
		return title01a.getReference();
	}

	/**
	 * Getter for title01a attribute.
	 * @return title01a attribute
	 */
	public String getTitle01a() {
		return title01a.getValue();
	}

	/**
	 * Setter for title01a attribute.
	 * @param title01a the new value of title01a
	 */
	public void setTitle01a(String title01a) {
		this.title01a.setValue(title01a);
	}
	/**
	 * Gets the reference for attribute title01i.
	 * @return the title01i attribute reference
	 */
	public ElementaryRangeReference getTitle01iReference() {
		return title01i.getReference();
	}

	/**
	 * Getter for title01i attribute.
	 * @return title01i attribute
	 */
	public String getTitle01i() {
		return title01i.getValue();
	}

	/**
	 * Setter for title01i attribute.
	 * @param title01i the new value of title01i
	 */
	public void setTitle01i(String title01i) {
		this.title01i.setValue(title01i);
	}
	/**
	 * Gets the reference for attribute curdatel.
	 * @return the curdatel attribute reference
	 */
	public ElementaryRangeReference getCurdatelReference() {
		return curdatel.getReference();
	}

	/**
	 * Getter for curdatel attribute.
	 * @return curdatel attribute
	 */
	public int getCurdatel() {
		return curdatel.getValue();
	}

	/**
	 * Setter for curdatel attribute.
	 * @param curdatel the new value of curdatel
	 */
	public void setCurdatel(int curdatel) {
		this.curdatel.setValue(curdatel);
	}
	/**
	 * Gets the reference for attribute curdatef.
	 * @return the curdatef attribute reference
	 */
	public ElementaryRangeReference getCurdatefReference() {
		return curdatef.getReference();
	}

	/**
	 * Getter for curdatef attribute.
	 * @return curdatef attribute
	 */
	public String getCurdatef() {
		return curdatef.getValue();
	}

	/**
	 * Setter for curdatef attribute.
	 * @param curdatef the new value of curdatef
	 */
	public void setCurdatef(String curdatef) {
		this.curdatef.setValue(curdatef);
	}
	/**
	 * Gets the reference for attribute curdatea.
	 * @return the curdatea attribute reference
	 */
	public ElementaryRangeReference getCurdateaReference() {
		return curdatea.getReference();
	}

	/**
	 * Getter for curdatea attribute.
	 * @return curdatea attribute
	 */
	public String getCurdatea() {
		return curdatea.getValue();
	}

	/**
	 * Setter for curdatea attribute.
	 * @param curdatea the new value of curdatea
	 */
	public void setCurdatea(String curdatea) {
		this.curdatea.setValue(curdatea);
	}
	/**
	 * Gets the reference for attribute curdatei.
	 * @return the curdatei attribute reference
	 */
	public ElementaryRangeReference getCurdateiReference() {
		return curdatei.getReference();
	}

	/**
	 * Getter for curdatei attribute.
	 * @return curdatei attribute
	 */
	public String getCurdatei() {
		return curdatei.getValue();
	}

	/**
	 * Setter for curdatei attribute.
	 * @param curdatei the new value of curdatei
	 */
	public void setCurdatei(String curdatei) {
		this.curdatei.setValue(curdatei);
	}
	/**
	 * Gets the reference for attribute pgmnamel.
	 * @return the pgmnamel attribute reference
	 */
	public ElementaryRangeReference getPgmnamelReference() {
		return pgmnamel.getReference();
	}

	/**
	 * Getter for pgmnamel attribute.
	 * @return pgmnamel attribute
	 */
	public int getPgmnamel() {
		return pgmnamel.getValue();
	}

	/**
	 * Setter for pgmnamel attribute.
	 * @param pgmnamel the new value of pgmnamel
	 */
	public void setPgmnamel(int pgmnamel) {
		this.pgmnamel.setValue(pgmnamel);
	}
	/**
	 * Gets the reference for attribute pgmnamef.
	 * @return the pgmnamef attribute reference
	 */
	public ElementaryRangeReference getPgmnamefReference() {
		return pgmnamef.getReference();
	}

	/**
	 * Getter for pgmnamef attribute.
	 * @return pgmnamef attribute
	 */
	public String getPgmnamef() {
		return pgmnamef.getValue();
	}

	/**
	 * Setter for pgmnamef attribute.
	 * @param pgmnamef the new value of pgmnamef
	 */
	public void setPgmnamef(String pgmnamef) {
		this.pgmnamef.setValue(pgmnamef);
	}
	/**
	 * Gets the reference for attribute pgmnamea.
	 * @return the pgmnamea attribute reference
	 */
	public ElementaryRangeReference getPgmnameaReference() {
		return pgmnamea.getReference();
	}

	/**
	 * Getter for pgmnamea attribute.
	 * @return pgmnamea attribute
	 */
	public String getPgmnamea() {
		return pgmnamea.getValue();
	}

	/**
	 * Setter for pgmnamea attribute.
	 * @param pgmnamea the new value of pgmnamea
	 */
	public void setPgmnamea(String pgmnamea) {
		this.pgmnamea.setValue(pgmnamea);
	}
	/**
	 * Gets the reference for attribute pgmnamei.
	 * @return the pgmnamei attribute reference
	 */
	public ElementaryRangeReference getPgmnameiReference() {
		return pgmnamei.getReference();
	}

	/**
	 * Getter for pgmnamei attribute.
	 * @return pgmnamei attribute
	 */
	public String getPgmnamei() {
		return pgmnamei.getValue();
	}

	/**
	 * Setter for pgmnamei attribute.
	 * @param pgmnamei the new value of pgmnamei
	 */
	public void setPgmnamei(String pgmnamei) {
		this.pgmnamei.setValue(pgmnamei);
	}
	/**
	 * Gets the reference for attribute title02l.
	 * @return the title02l attribute reference
	 */
	public ElementaryRangeReference getTitle02lReference() {
		return title02l.getReference();
	}

	/**
	 * Getter for title02l attribute.
	 * @return title02l attribute
	 */
	public int getTitle02l() {
		return title02l.getValue();
	}

	/**
	 * Setter for title02l attribute.
	 * @param title02l the new value of title02l
	 */
	public void setTitle02l(int title02l) {
		this.title02l.setValue(title02l);
	}
	/**
	 * Gets the reference for attribute title02f.
	 * @return the title02f attribute reference
	 */
	public ElementaryRangeReference getTitle02fReference() {
		return title02f.getReference();
	}

	/**
	 * Getter for title02f attribute.
	 * @return title02f attribute
	 */
	public String getTitle02f() {
		return title02f.getValue();
	}

	/**
	 * Setter for title02f attribute.
	 * @param title02f the new value of title02f
	 */
	public void setTitle02f(String title02f) {
		this.title02f.setValue(title02f);
	}
	/**
	 * Gets the reference for attribute title02a.
	 * @return the title02a attribute reference
	 */
	public ElementaryRangeReference getTitle02aReference() {
		return title02a.getReference();
	}

	/**
	 * Getter for title02a attribute.
	 * @return title02a attribute
	 */
	public String getTitle02a() {
		return title02a.getValue();
	}

	/**
	 * Setter for title02a attribute.
	 * @param title02a the new value of title02a
	 */
	public void setTitle02a(String title02a) {
		this.title02a.setValue(title02a);
	}
	/**
	 * Gets the reference for attribute title02i.
	 * @return the title02i attribute reference
	 */
	public ElementaryRangeReference getTitle02iReference() {
		return title02i.getReference();
	}

	/**
	 * Getter for title02i attribute.
	 * @return title02i attribute
	 */
	public String getTitle02i() {
		return title02i.getValue();
	}

	/**
	 * Setter for title02i attribute.
	 * @param title02i the new value of title02i
	 */
	public void setTitle02i(String title02i) {
		this.title02i.setValue(title02i);
	}
	/**
	 * Gets the reference for attribute curtimel.
	 * @return the curtimel attribute reference
	 */
	public ElementaryRangeReference getCurtimelReference() {
		return curtimel.getReference();
	}

	/**
	 * Getter for curtimel attribute.
	 * @return curtimel attribute
	 */
	public int getCurtimel() {
		return curtimel.getValue();
	}

	/**
	 * Setter for curtimel attribute.
	 * @param curtimel the new value of curtimel
	 */
	public void setCurtimel(int curtimel) {
		this.curtimel.setValue(curtimel);
	}
	/**
	 * Gets the reference for attribute curtimef.
	 * @return the curtimef attribute reference
	 */
	public ElementaryRangeReference getCurtimefReference() {
		return curtimef.getReference();
	}

	/**
	 * Getter for curtimef attribute.
	 * @return curtimef attribute
	 */
	public String getCurtimef() {
		return curtimef.getValue();
	}

	/**
	 * Setter for curtimef attribute.
	 * @param curtimef the new value of curtimef
	 */
	public void setCurtimef(String curtimef) {
		this.curtimef.setValue(curtimef);
	}
	/**
	 * Gets the reference for attribute curtimea.
	 * @return the curtimea attribute reference
	 */
	public ElementaryRangeReference getCurtimeaReference() {
		return curtimea.getReference();
	}

	/**
	 * Getter for curtimea attribute.
	 * @return curtimea attribute
	 */
	public String getCurtimea() {
		return curtimea.getValue();
	}

	/**
	 * Setter for curtimea attribute.
	 * @param curtimea the new value of curtimea
	 */
	public void setCurtimea(String curtimea) {
		this.curtimea.setValue(curtimea);
	}
	/**
	 * Gets the reference for attribute curtimei.
	 * @return the curtimei attribute reference
	 */
	public ElementaryRangeReference getCurtimeiReference() {
		return curtimei.getReference();
	}

	/**
	 * Getter for curtimei attribute.
	 * @return curtimei attribute
	 */
	public String getCurtimei() {
		return curtimei.getValue();
	}

	/**
	 * Setter for curtimei attribute.
	 * @param curtimei the new value of curtimei
	 */
	public void setCurtimei(String curtimei) {
		this.curtimei.setValue(curtimei);
	}
	/**
	 * Gets the reference for attribute acctidl.
	 * @return the acctidl attribute reference
	 */
	public ElementaryRangeReference getAcctidlReference() {
		return acctidl.getReference();
	}

	/**
	 * Getter for acctidl attribute.
	 * @return acctidl attribute
	 */
	public int getAcctidl() {
		return acctidl.getValue();
	}

	/**
	 * Setter for acctidl attribute.
	 * @param acctidl the new value of acctidl
	 */
	public void setAcctidl(int acctidl) {
		this.acctidl.setValue(acctidl);
	}
	/**
	 * Gets the reference for attribute acctidf.
	 * @return the acctidf attribute reference
	 */
	public ElementaryRangeReference getAcctidfReference() {
		return acctidf.getReference();
	}

	/**
	 * Getter for acctidf attribute.
	 * @return acctidf attribute
	 */
	public String getAcctidf() {
		return acctidf.getValue();
	}

	/**
	 * Setter for acctidf attribute.
	 * @param acctidf the new value of acctidf
	 */
	public void setAcctidf(String acctidf) {
		this.acctidf.setValue(acctidf);
	}
	/**
	 * Gets the reference for attribute acctida.
	 * @return the acctida attribute reference
	 */
	public ElementaryRangeReference getAcctidaReference() {
		return acctida.getReference();
	}

	/**
	 * Getter for acctida attribute.
	 * @return acctida attribute
	 */
	public String getAcctida() {
		return acctida.getValue();
	}

	/**
	 * Setter for acctida attribute.
	 * @param acctida the new value of acctida
	 */
	public void setAcctida(String acctida) {
		this.acctida.setValue(acctida);
	}
	/**
	 * Gets the reference for attribute acctidi.
	 * @return the acctidi attribute reference
	 */
	public ElementaryRangeReference getAcctidiReference() {
		return acctidi.getReference();
	}

	/**
	 * Getter for acctidi attribute.
	 * @return acctidi attribute
	 */
	public String getAcctidi() {
		return acctidi.getValue();
	}

	/**
	 * Setter for acctidi attribute.
	 * @param acctidi the new value of acctidi
	 */
	public void setAcctidi(String acctidi) {
		this.acctidi.setValue(acctidi);
	}
	/**
	 * Gets the reference for attribute cnamel.
	 * @return the cnamel attribute reference
	 */
	public ElementaryRangeReference getCnamelReference() {
		return cnamel.getReference();
	}

	/**
	 * Getter for cnamel attribute.
	 * @return cnamel attribute
	 */
	public int getCnamel() {
		return cnamel.getValue();
	}

	/**
	 * Setter for cnamel attribute.
	 * @param cnamel the new value of cnamel
	 */
	public void setCnamel(int cnamel) {
		this.cnamel.setValue(cnamel);
	}
	/**
	 * Gets the reference for attribute cnamef.
	 * @return the cnamef attribute reference
	 */
	public ElementaryRangeReference getCnamefReference() {
		return cnamef.getReference();
	}

	/**
	 * Getter for cnamef attribute.
	 * @return cnamef attribute
	 */
	public String getCnamef() {
		return cnamef.getValue();
	}

	/**
	 * Setter for cnamef attribute.
	 * @param cnamef the new value of cnamef
	 */
	public void setCnamef(String cnamef) {
		this.cnamef.setValue(cnamef);
	}
	/**
	 * Gets the reference for attribute cnamea.
	 * @return the cnamea attribute reference
	 */
	public ElementaryRangeReference getCnameaReference() {
		return cnamea.getReference();
	}

	/**
	 * Getter for cnamea attribute.
	 * @return cnamea attribute
	 */
	public String getCnamea() {
		return cnamea.getValue();
	}

	/**
	 * Setter for cnamea attribute.
	 * @param cnamea the new value of cnamea
	 */
	public void setCnamea(String cnamea) {
		this.cnamea.setValue(cnamea);
	}
	/**
	 * Gets the reference for attribute cnamei.
	 * @return the cnamei attribute reference
	 */
	public ElementaryRangeReference getCnameiReference() {
		return cnamei.getReference();
	}

	/**
	 * Getter for cnamei attribute.
	 * @return cnamei attribute
	 */
	public String getCnamei() {
		return cnamei.getValue();
	}

	/**
	 * Setter for cnamei attribute.
	 * @param cnamei the new value of cnamei
	 */
	public void setCnamei(String cnamei) {
		this.cnamei.setValue(cnamei);
	}
	/**
	 * Gets the reference for attribute custidl.
	 * @return the custidl attribute reference
	 */
	public ElementaryRangeReference getCustidlReference() {
		return custidl.getReference();
	}

	/**
	 * Getter for custidl attribute.
	 * @return custidl attribute
	 */
	public int getCustidl() {
		return custidl.getValue();
	}

	/**
	 * Setter for custidl attribute.
	 * @param custidl the new value of custidl
	 */
	public void setCustidl(int custidl) {
		this.custidl.setValue(custidl);
	}
	/**
	 * Gets the reference for attribute custidf.
	 * @return the custidf attribute reference
	 */
	public ElementaryRangeReference getCustidfReference() {
		return custidf.getReference();
	}

	/**
	 * Getter for custidf attribute.
	 * @return custidf attribute
	 */
	public String getCustidf() {
		return custidf.getValue();
	}

	/**
	 * Setter for custidf attribute.
	 * @param custidf the new value of custidf
	 */
	public void setCustidf(String custidf) {
		this.custidf.setValue(custidf);
	}
	/**
	 * Gets the reference for attribute custida.
	 * @return the custida attribute reference
	 */
	public ElementaryRangeReference getCustidaReference() {
		return custida.getReference();
	}

	/**
	 * Getter for custida attribute.
	 * @return custida attribute
	 */
	public String getCustida() {
		return custida.getValue();
	}

	/**
	 * Setter for custida attribute.
	 * @param custida the new value of custida
	 */
	public void setCustida(String custida) {
		this.custida.setValue(custida);
	}
	/**
	 * Gets the reference for attribute custidi.
	 * @return the custidi attribute reference
	 */
	public ElementaryRangeReference getCustidiReference() {
		return custidi.getReference();
	}

	/**
	 * Getter for custidi attribute.
	 * @return custidi attribute
	 */
	public String getCustidi() {
		return custidi.getValue();
	}

	/**
	 * Setter for custidi attribute.
	 * @param custidi the new value of custidi
	 */
	public void setCustidi(String custidi) {
		this.custidi.setValue(custidi);
	}
	/**
	 * Gets the reference for attribute addr001l.
	 * @return the addr001l attribute reference
	 */
	public ElementaryRangeReference getAddr001lReference() {
		return addr001l.getReference();
	}

	/**
	 * Getter for addr001l attribute.
	 * @return addr001l attribute
	 */
	public int getAddr001l() {
		return addr001l.getValue();
	}

	/**
	 * Setter for addr001l attribute.
	 * @param addr001l the new value of addr001l
	 */
	public void setAddr001l(int addr001l) {
		this.addr001l.setValue(addr001l);
	}
	/**
	 * Gets the reference for attribute addr001f.
	 * @return the addr001f attribute reference
	 */
	public ElementaryRangeReference getAddr001fReference() {
		return addr001f.getReference();
	}

	/**
	 * Getter for addr001f attribute.
	 * @return addr001f attribute
	 */
	public String getAddr001f() {
		return addr001f.getValue();
	}

	/**
	 * Setter for addr001f attribute.
	 * @param addr001f the new value of addr001f
	 */
	public void setAddr001f(String addr001f) {
		this.addr001f.setValue(addr001f);
	}
	/**
	 * Gets the reference for attribute addr001a.
	 * @return the addr001a attribute reference
	 */
	public ElementaryRangeReference getAddr001aReference() {
		return addr001a.getReference();
	}

	/**
	 * Getter for addr001a attribute.
	 * @return addr001a attribute
	 */
	public String getAddr001a() {
		return addr001a.getValue();
	}

	/**
	 * Setter for addr001a attribute.
	 * @param addr001a the new value of addr001a
	 */
	public void setAddr001a(String addr001a) {
		this.addr001a.setValue(addr001a);
	}
	/**
	 * Gets the reference for attribute addr001i.
	 * @return the addr001i attribute reference
	 */
	public ElementaryRangeReference getAddr001iReference() {
		return addr001i.getReference();
	}

	/**
	 * Getter for addr001i attribute.
	 * @return addr001i attribute
	 */
	public String getAddr001i() {
		return addr001i.getValue();
	}

	/**
	 * Setter for addr001i attribute.
	 * @param addr001i the new value of addr001i
	 */
	public void setAddr001i(String addr001i) {
		this.addr001i.setValue(addr001i);
	}
	/**
	 * Gets the reference for attribute accstatl.
	 * @return the accstatl attribute reference
	 */
	public ElementaryRangeReference getAccstatlReference() {
		return accstatl.getReference();
	}

	/**
	 * Getter for accstatl attribute.
	 * @return accstatl attribute
	 */
	public int getAccstatl() {
		return accstatl.getValue();
	}

	/**
	 * Setter for accstatl attribute.
	 * @param accstatl the new value of accstatl
	 */
	public void setAccstatl(int accstatl) {
		this.accstatl.setValue(accstatl);
	}
	/**
	 * Gets the reference for attribute accstatf.
	 * @return the accstatf attribute reference
	 */
	public ElementaryRangeReference getAccstatfReference() {
		return accstatf.getReference();
	}

	/**
	 * Getter for accstatf attribute.
	 * @return accstatf attribute
	 */
	public String getAccstatf() {
		return accstatf.getValue();
	}

	/**
	 * Setter for accstatf attribute.
	 * @param accstatf the new value of accstatf
	 */
	public void setAccstatf(String accstatf) {
		this.accstatf.setValue(accstatf);
	}
	/**
	 * Gets the reference for attribute accstata.
	 * @return the accstata attribute reference
	 */
	public ElementaryRangeReference getAccstataReference() {
		return accstata.getReference();
	}

	/**
	 * Getter for accstata attribute.
	 * @return accstata attribute
	 */
	public String getAccstata() {
		return accstata.getValue();
	}

	/**
	 * Setter for accstata attribute.
	 * @param accstata the new value of accstata
	 */
	public void setAccstata(String accstata) {
		this.accstata.setValue(accstata);
	}
	/**
	 * Gets the reference for attribute accstati.
	 * @return the accstati attribute reference
	 */
	public ElementaryRangeReference getAccstatiReference() {
		return accstati.getReference();
	}

	/**
	 * Getter for accstati attribute.
	 * @return accstati attribute
	 */
	public String getAccstati() {
		return accstati.getValue();
	}

	/**
	 * Setter for accstati attribute.
	 * @param accstati the new value of accstati
	 */
	public void setAccstati(String accstati) {
		this.accstati.setValue(accstati);
	}
	/**
	 * Gets the reference for attribute addr002l.
	 * @return the addr002l attribute reference
	 */
	public ElementaryRangeReference getAddr002lReference() {
		return addr002l.getReference();
	}

	/**
	 * Getter for addr002l attribute.
	 * @return addr002l attribute
	 */
	public int getAddr002l() {
		return addr002l.getValue();
	}

	/**
	 * Setter for addr002l attribute.
	 * @param addr002l the new value of addr002l
	 */
	public void setAddr002l(int addr002l) {
		this.addr002l.setValue(addr002l);
	}
	/**
	 * Gets the reference for attribute addr002f.
	 * @return the addr002f attribute reference
	 */
	public ElementaryRangeReference getAddr002fReference() {
		return addr002f.getReference();
	}

	/**
	 * Getter for addr002f attribute.
	 * @return addr002f attribute
	 */
	public String getAddr002f() {
		return addr002f.getValue();
	}

	/**
	 * Setter for addr002f attribute.
	 * @param addr002f the new value of addr002f
	 */
	public void setAddr002f(String addr002f) {
		this.addr002f.setValue(addr002f);
	}
	/**
	 * Gets the reference for attribute addr002a.
	 * @return the addr002a attribute reference
	 */
	public ElementaryRangeReference getAddr002aReference() {
		return addr002a.getReference();
	}

	/**
	 * Getter for addr002a attribute.
	 * @return addr002a attribute
	 */
	public String getAddr002a() {
		return addr002a.getValue();
	}

	/**
	 * Setter for addr002a attribute.
	 * @param addr002a the new value of addr002a
	 */
	public void setAddr002a(String addr002a) {
		this.addr002a.setValue(addr002a);
	}
	/**
	 * Gets the reference for attribute addr002i.
	 * @return the addr002i attribute reference
	 */
	public ElementaryRangeReference getAddr002iReference() {
		return addr002i.getReference();
	}

	/**
	 * Getter for addr002i attribute.
	 * @return addr002i attribute
	 */
	public String getAddr002i() {
		return addr002i.getValue();
	}

	/**
	 * Setter for addr002i attribute.
	 * @param addr002i the new value of addr002i
	 */
	public void setAddr002i(String addr002i) {
		this.addr002i.setValue(addr002i);
	}
	/**
	 * Gets the reference for attribute phone1l.
	 * @return the phone1l attribute reference
	 */
	public ElementaryRangeReference getPhone1lReference() {
		return phone1l.getReference();
	}

	/**
	 * Getter for phone1l attribute.
	 * @return phone1l attribute
	 */
	public int getPhone1l() {
		return phone1l.getValue();
	}

	/**
	 * Setter for phone1l attribute.
	 * @param phone1l the new value of phone1l
	 */
	public void setPhone1l(int phone1l) {
		this.phone1l.setValue(phone1l);
	}
	/**
	 * Gets the reference for attribute phone1f.
	 * @return the phone1f attribute reference
	 */
	public ElementaryRangeReference getPhone1fReference() {
		return phone1f.getReference();
	}

	/**
	 * Getter for phone1f attribute.
	 * @return phone1f attribute
	 */
	public String getPhone1f() {
		return phone1f.getValue();
	}

	/**
	 * Setter for phone1f attribute.
	 * @param phone1f the new value of phone1f
	 */
	public void setPhone1f(String phone1f) {
		this.phone1f.setValue(phone1f);
	}
	/**
	 * Gets the reference for attribute phone1a.
	 * @return the phone1a attribute reference
	 */
	public ElementaryRangeReference getPhone1aReference() {
		return phone1a.getReference();
	}

	/**
	 * Getter for phone1a attribute.
	 * @return phone1a attribute
	 */
	public String getPhone1a() {
		return phone1a.getValue();
	}

	/**
	 * Setter for phone1a attribute.
	 * @param phone1a the new value of phone1a
	 */
	public void setPhone1a(String phone1a) {
		this.phone1a.setValue(phone1a);
	}
	/**
	 * Gets the reference for attribute phone1i.
	 * @return the phone1i attribute reference
	 */
	public ElementaryRangeReference getPhone1iReference() {
		return phone1i.getReference();
	}

	/**
	 * Getter for phone1i attribute.
	 * @return phone1i attribute
	 */
	public String getPhone1i() {
		return phone1i.getValue();
	}

	/**
	 * Setter for phone1i attribute.
	 * @param phone1i the new value of phone1i
	 */
	public void setPhone1i(String phone1i) {
		this.phone1i.setValue(phone1i);
	}
	/**
	 * Gets the reference for attribute apprcntl.
	 * @return the apprcntl attribute reference
	 */
	public ElementaryRangeReference getApprcntlReference() {
		return apprcntl.getReference();
	}

	/**
	 * Getter for apprcntl attribute.
	 * @return apprcntl attribute
	 */
	public int getApprcntl() {
		return apprcntl.getValue();
	}

	/**
	 * Setter for apprcntl attribute.
	 * @param apprcntl the new value of apprcntl
	 */
	public void setApprcntl(int apprcntl) {
		this.apprcntl.setValue(apprcntl);
	}
	/**
	 * Gets the reference for attribute apprcntf.
	 * @return the apprcntf attribute reference
	 */
	public ElementaryRangeReference getApprcntfReference() {
		return apprcntf.getReference();
	}

	/**
	 * Getter for apprcntf attribute.
	 * @return apprcntf attribute
	 */
	public String getApprcntf() {
		return apprcntf.getValue();
	}

	/**
	 * Setter for apprcntf attribute.
	 * @param apprcntf the new value of apprcntf
	 */
	public void setApprcntf(String apprcntf) {
		this.apprcntf.setValue(apprcntf);
	}
	/**
	 * Gets the reference for attribute apprcnta.
	 * @return the apprcnta attribute reference
	 */
	public ElementaryRangeReference getApprcntaReference() {
		return apprcnta.getReference();
	}

	/**
	 * Getter for apprcnta attribute.
	 * @return apprcnta attribute
	 */
	public String getApprcnta() {
		return apprcnta.getValue();
	}

	/**
	 * Setter for apprcnta attribute.
	 * @param apprcnta the new value of apprcnta
	 */
	public void setApprcnta(String apprcnta) {
		this.apprcnta.setValue(apprcnta);
	}
	/**
	 * Gets the reference for attribute apprcnti.
	 * @return the apprcnti attribute reference
	 */
	public ElementaryRangeReference getApprcntiReference() {
		return apprcnti.getReference();
	}

	/**
	 * Getter for apprcnti attribute.
	 * @return apprcnti attribute
	 */
	public String getApprcnti() {
		return apprcnti.getValue();
	}

	/**
	 * Setter for apprcnti attribute.
	 * @param apprcnti the new value of apprcnti
	 */
	public void setApprcnti(String apprcnti) {
		this.apprcnti.setValue(apprcnti);
	}
	/**
	 * Gets the reference for attribute declcntl.
	 * @return the declcntl attribute reference
	 */
	public ElementaryRangeReference getDeclcntlReference() {
		return declcntl.getReference();
	}

	/**
	 * Getter for declcntl attribute.
	 * @return declcntl attribute
	 */
	public int getDeclcntl() {
		return declcntl.getValue();
	}

	/**
	 * Setter for declcntl attribute.
	 * @param declcntl the new value of declcntl
	 */
	public void setDeclcntl(int declcntl) {
		this.declcntl.setValue(declcntl);
	}
	/**
	 * Gets the reference for attribute declcntf.
	 * @return the declcntf attribute reference
	 */
	public ElementaryRangeReference getDeclcntfReference() {
		return declcntf.getReference();
	}

	/**
	 * Getter for declcntf attribute.
	 * @return declcntf attribute
	 */
	public String getDeclcntf() {
		return declcntf.getValue();
	}

	/**
	 * Setter for declcntf attribute.
	 * @param declcntf the new value of declcntf
	 */
	public void setDeclcntf(String declcntf) {
		this.declcntf.setValue(declcntf);
	}
	/**
	 * Gets the reference for attribute declcnta.
	 * @return the declcnta attribute reference
	 */
	public ElementaryRangeReference getDeclcntaReference() {
		return declcnta.getReference();
	}

	/**
	 * Getter for declcnta attribute.
	 * @return declcnta attribute
	 */
	public String getDeclcnta() {
		return declcnta.getValue();
	}

	/**
	 * Setter for declcnta attribute.
	 * @param declcnta the new value of declcnta
	 */
	public void setDeclcnta(String declcnta) {
		this.declcnta.setValue(declcnta);
	}
	/**
	 * Gets the reference for attribute declcnti.
	 * @return the declcnti attribute reference
	 */
	public ElementaryRangeReference getDeclcntiReference() {
		return declcnti.getReference();
	}

	/**
	 * Getter for declcnti attribute.
	 * @return declcnti attribute
	 */
	public String getDeclcnti() {
		return declcnti.getValue();
	}

	/**
	 * Setter for declcnti attribute.
	 * @param declcnti the new value of declcnti
	 */
	public void setDeclcnti(String declcnti) {
		this.declcnti.setValue(declcnti);
	}
	/**
	 * Gets the reference for attribute credliml.
	 * @return the credliml attribute reference
	 */
	public ElementaryRangeReference getCredlimlReference() {
		return credliml.getReference();
	}

	/**
	 * Getter for credliml attribute.
	 * @return credliml attribute
	 */
	public int getCredliml() {
		return credliml.getValue();
	}

	/**
	 * Setter for credliml attribute.
	 * @param credliml the new value of credliml
	 */
	public void setCredliml(int credliml) {
		this.credliml.setValue(credliml);
	}
	/**
	 * Gets the reference for attribute credlimf.
	 * @return the credlimf attribute reference
	 */
	public ElementaryRangeReference getCredlimfReference() {
		return credlimf.getReference();
	}

	/**
	 * Getter for credlimf attribute.
	 * @return credlimf attribute
	 */
	public String getCredlimf() {
		return credlimf.getValue();
	}

	/**
	 * Setter for credlimf attribute.
	 * @param credlimf the new value of credlimf
	 */
	public void setCredlimf(String credlimf) {
		this.credlimf.setValue(credlimf);
	}
	/**
	 * Gets the reference for attribute credlima.
	 * @return the credlima attribute reference
	 */
	public ElementaryRangeReference getCredlimaReference() {
		return credlima.getReference();
	}

	/**
	 * Getter for credlima attribute.
	 * @return credlima attribute
	 */
	public String getCredlima() {
		return credlima.getValue();
	}

	/**
	 * Setter for credlima attribute.
	 * @param credlima the new value of credlima
	 */
	public void setCredlima(String credlima) {
		this.credlima.setValue(credlima);
	}
	/**
	 * Gets the reference for attribute credlimi.
	 * @return the credlimi attribute reference
	 */
	public ElementaryRangeReference getCredlimiReference() {
		return credlimi.getReference();
	}

	/**
	 * Getter for credlimi attribute.
	 * @return credlimi attribute
	 */
	public String getCredlimi() {
		return credlimi.getValue();
	}

	/**
	 * Setter for credlimi attribute.
	 * @param credlimi the new value of credlimi
	 */
	public void setCredlimi(String credlimi) {
		this.credlimi.setValue(credlimi);
	}
	/**
	 * Gets the reference for attribute cashliml.
	 * @return the cashliml attribute reference
	 */
	public ElementaryRangeReference getCashlimlReference() {
		return cashliml.getReference();
	}

	/**
	 * Getter for cashliml attribute.
	 * @return cashliml attribute
	 */
	public int getCashliml() {
		return cashliml.getValue();
	}

	/**
	 * Setter for cashliml attribute.
	 * @param cashliml the new value of cashliml
	 */
	public void setCashliml(int cashliml) {
		this.cashliml.setValue(cashliml);
	}
	/**
	 * Gets the reference for attribute cashlimf.
	 * @return the cashlimf attribute reference
	 */
	public ElementaryRangeReference getCashlimfReference() {
		return cashlimf.getReference();
	}

	/**
	 * Getter for cashlimf attribute.
	 * @return cashlimf attribute
	 */
	public String getCashlimf() {
		return cashlimf.getValue();
	}

	/**
	 * Setter for cashlimf attribute.
	 * @param cashlimf the new value of cashlimf
	 */
	public void setCashlimf(String cashlimf) {
		this.cashlimf.setValue(cashlimf);
	}
	/**
	 * Gets the reference for attribute cashlima.
	 * @return the cashlima attribute reference
	 */
	public ElementaryRangeReference getCashlimaReference() {
		return cashlima.getReference();
	}

	/**
	 * Getter for cashlima attribute.
	 * @return cashlima attribute
	 */
	public String getCashlima() {
		return cashlima.getValue();
	}

	/**
	 * Setter for cashlima attribute.
	 * @param cashlima the new value of cashlima
	 */
	public void setCashlima(String cashlima) {
		this.cashlima.setValue(cashlima);
	}
	/**
	 * Gets the reference for attribute cashlimi.
	 * @return the cashlimi attribute reference
	 */
	public ElementaryRangeReference getCashlimiReference() {
		return cashlimi.getReference();
	}

	/**
	 * Getter for cashlimi attribute.
	 * @return cashlimi attribute
	 */
	public String getCashlimi() {
		return cashlimi.getValue();
	}

	/**
	 * Setter for cashlimi attribute.
	 * @param cashlimi the new value of cashlimi
	 */
	public void setCashlimi(String cashlimi) {
		this.cashlimi.setValue(cashlimi);
	}
	/**
	 * Gets the reference for attribute appramtl.
	 * @return the appramtl attribute reference
	 */
	public ElementaryRangeReference getAppramtlReference() {
		return appramtl.getReference();
	}

	/**
	 * Getter for appramtl attribute.
	 * @return appramtl attribute
	 */
	public int getAppramtl() {
		return appramtl.getValue();
	}

	/**
	 * Setter for appramtl attribute.
	 * @param appramtl the new value of appramtl
	 */
	public void setAppramtl(int appramtl) {
		this.appramtl.setValue(appramtl);
	}
	/**
	 * Gets the reference for attribute appramtf.
	 * @return the appramtf attribute reference
	 */
	public ElementaryRangeReference getAppramtfReference() {
		return appramtf.getReference();
	}

	/**
	 * Getter for appramtf attribute.
	 * @return appramtf attribute
	 */
	public String getAppramtf() {
		return appramtf.getValue();
	}

	/**
	 * Setter for appramtf attribute.
	 * @param appramtf the new value of appramtf
	 */
	public void setAppramtf(String appramtf) {
		this.appramtf.setValue(appramtf);
	}
	/**
	 * Gets the reference for attribute appramta.
	 * @return the appramta attribute reference
	 */
	public ElementaryRangeReference getAppramtaReference() {
		return appramta.getReference();
	}

	/**
	 * Getter for appramta attribute.
	 * @return appramta attribute
	 */
	public String getAppramta() {
		return appramta.getValue();
	}

	/**
	 * Setter for appramta attribute.
	 * @param appramta the new value of appramta
	 */
	public void setAppramta(String appramta) {
		this.appramta.setValue(appramta);
	}
	/**
	 * Gets the reference for attribute appramti.
	 * @return the appramti attribute reference
	 */
	public ElementaryRangeReference getAppramtiReference() {
		return appramti.getReference();
	}

	/**
	 * Getter for appramti attribute.
	 * @return appramti attribute
	 */
	public String getAppramti() {
		return appramti.getValue();
	}

	/**
	 * Setter for appramti attribute.
	 * @param appramti the new value of appramti
	 */
	public void setAppramti(String appramti) {
		this.appramti.setValue(appramti);
	}
	/**
	 * Gets the reference for attribute credball.
	 * @return the credball attribute reference
	 */
	public ElementaryRangeReference getCredballReference() {
		return credball.getReference();
	}

	/**
	 * Getter for credball attribute.
	 * @return credball attribute
	 */
	public int getCredball() {
		return credball.getValue();
	}

	/**
	 * Setter for credball attribute.
	 * @param credball the new value of credball
	 */
	public void setCredball(int credball) {
		this.credball.setValue(credball);
	}
	/**
	 * Gets the reference for attribute credbalf.
	 * @return the credbalf attribute reference
	 */
	public ElementaryRangeReference getCredbalfReference() {
		return credbalf.getReference();
	}

	/**
	 * Getter for credbalf attribute.
	 * @return credbalf attribute
	 */
	public String getCredbalf() {
		return credbalf.getValue();
	}

	/**
	 * Setter for credbalf attribute.
	 * @param credbalf the new value of credbalf
	 */
	public void setCredbalf(String credbalf) {
		this.credbalf.setValue(credbalf);
	}
	/**
	 * Gets the reference for attribute credbala.
	 * @return the credbala attribute reference
	 */
	public ElementaryRangeReference getCredbalaReference() {
		return credbala.getReference();
	}

	/**
	 * Getter for credbala attribute.
	 * @return credbala attribute
	 */
	public String getCredbala() {
		return credbala.getValue();
	}

	/**
	 * Setter for credbala attribute.
	 * @param credbala the new value of credbala
	 */
	public void setCredbala(String credbala) {
		this.credbala.setValue(credbala);
	}
	/**
	 * Gets the reference for attribute credbali.
	 * @return the credbali attribute reference
	 */
	public ElementaryRangeReference getCredbaliReference() {
		return credbali.getReference();
	}

	/**
	 * Getter for credbali attribute.
	 * @return credbali attribute
	 */
	public String getCredbali() {
		return credbali.getValue();
	}

	/**
	 * Setter for credbali attribute.
	 * @param credbali the new value of credbali
	 */
	public void setCredbali(String credbali) {
		this.credbali.setValue(credbali);
	}
	/**
	 * Gets the reference for attribute cashball.
	 * @return the cashball attribute reference
	 */
	public ElementaryRangeReference getCashballReference() {
		return cashball.getReference();
	}

	/**
	 * Getter for cashball attribute.
	 * @return cashball attribute
	 */
	public int getCashball() {
		return cashball.getValue();
	}

	/**
	 * Setter for cashball attribute.
	 * @param cashball the new value of cashball
	 */
	public void setCashball(int cashball) {
		this.cashball.setValue(cashball);
	}
	/**
	 * Gets the reference for attribute cashbalf.
	 * @return the cashbalf attribute reference
	 */
	public ElementaryRangeReference getCashbalfReference() {
		return cashbalf.getReference();
	}

	/**
	 * Getter for cashbalf attribute.
	 * @return cashbalf attribute
	 */
	public String getCashbalf() {
		return cashbalf.getValue();
	}

	/**
	 * Setter for cashbalf attribute.
	 * @param cashbalf the new value of cashbalf
	 */
	public void setCashbalf(String cashbalf) {
		this.cashbalf.setValue(cashbalf);
	}
	/**
	 * Gets the reference for attribute cashbala.
	 * @return the cashbala attribute reference
	 */
	public ElementaryRangeReference getCashbalaReference() {
		return cashbala.getReference();
	}

	/**
	 * Getter for cashbala attribute.
	 * @return cashbala attribute
	 */
	public String getCashbala() {
		return cashbala.getValue();
	}

	/**
	 * Setter for cashbala attribute.
	 * @param cashbala the new value of cashbala
	 */
	public void setCashbala(String cashbala) {
		this.cashbala.setValue(cashbala);
	}
	/**
	 * Gets the reference for attribute cashbali.
	 * @return the cashbali attribute reference
	 */
	public ElementaryRangeReference getCashbaliReference() {
		return cashbali.getReference();
	}

	/**
	 * Getter for cashbali attribute.
	 * @return cashbali attribute
	 */
	public String getCashbali() {
		return cashbali.getValue();
	}

	/**
	 * Setter for cashbali attribute.
	 * @param cashbali the new value of cashbali
	 */
	public void setCashbali(String cashbali) {
		this.cashbali.setValue(cashbali);
	}
	/**
	 * Gets the reference for attribute declamtl.
	 * @return the declamtl attribute reference
	 */
	public ElementaryRangeReference getDeclamtlReference() {
		return declamtl.getReference();
	}

	/**
	 * Getter for declamtl attribute.
	 * @return declamtl attribute
	 */
	public int getDeclamtl() {
		return declamtl.getValue();
	}

	/**
	 * Setter for declamtl attribute.
	 * @param declamtl the new value of declamtl
	 */
	public void setDeclamtl(int declamtl) {
		this.declamtl.setValue(declamtl);
	}
	/**
	 * Gets the reference for attribute declamtf.
	 * @return the declamtf attribute reference
	 */
	public ElementaryRangeReference getDeclamtfReference() {
		return declamtf.getReference();
	}

	/**
	 * Getter for declamtf attribute.
	 * @return declamtf attribute
	 */
	public String getDeclamtf() {
		return declamtf.getValue();
	}

	/**
	 * Setter for declamtf attribute.
	 * @param declamtf the new value of declamtf
	 */
	public void setDeclamtf(String declamtf) {
		this.declamtf.setValue(declamtf);
	}
	/**
	 * Gets the reference for attribute declamta.
	 * @return the declamta attribute reference
	 */
	public ElementaryRangeReference getDeclamtaReference() {
		return declamta.getReference();
	}

	/**
	 * Getter for declamta attribute.
	 * @return declamta attribute
	 */
	public String getDeclamta() {
		return declamta.getValue();
	}

	/**
	 * Setter for declamta attribute.
	 * @param declamta the new value of declamta
	 */
	public void setDeclamta(String declamta) {
		this.declamta.setValue(declamta);
	}
	/**
	 * Gets the reference for attribute declamti.
	 * @return the declamti attribute reference
	 */
	public ElementaryRangeReference getDeclamtiReference() {
		return declamti.getReference();
	}

	/**
	 * Getter for declamti attribute.
	 * @return declamti attribute
	 */
	public String getDeclamti() {
		return declamti.getValue();
	}

	/**
	 * Setter for declamti attribute.
	 * @param declamti the new value of declamti
	 */
	public void setDeclamti(String declamti) {
		this.declamti.setValue(declamti);
	}
	/**
	 * Gets the reference for attribute sel0001l.
	 * @return the sel0001l attribute reference
	 */
	public ElementaryRangeReference getSel0001lReference() {
		return sel0001l.getReference();
	}

	/**
	 * Getter for sel0001l attribute.
	 * @return sel0001l attribute
	 */
	public int getSel0001l() {
		return sel0001l.getValue();
	}

	/**
	 * Setter for sel0001l attribute.
	 * @param sel0001l the new value of sel0001l
	 */
	public void setSel0001l(int sel0001l) {
		this.sel0001l.setValue(sel0001l);
	}
	/**
	 * Gets the reference for attribute sel0001f.
	 * @return the sel0001f attribute reference
	 */
	public ElementaryRangeReference getSel0001fReference() {
		return sel0001f.getReference();
	}

	/**
	 * Getter for sel0001f attribute.
	 * @return sel0001f attribute
	 */
	public String getSel0001f() {
		return sel0001f.getValue();
	}

	/**
	 * Setter for sel0001f attribute.
	 * @param sel0001f the new value of sel0001f
	 */
	public void setSel0001f(String sel0001f) {
		this.sel0001f.setValue(sel0001f);
	}
	/**
	 * Gets the reference for attribute sel0001a.
	 * @return the sel0001a attribute reference
	 */
	public ElementaryRangeReference getSel0001aReference() {
		return sel0001a.getReference();
	}

	/**
	 * Getter for sel0001a attribute.
	 * @return sel0001a attribute
	 */
	public String getSel0001a() {
		return sel0001a.getValue();
	}

	/**
	 * Setter for sel0001a attribute.
	 * @param sel0001a the new value of sel0001a
	 */
	public void setSel0001a(String sel0001a) {
		this.sel0001a.setValue(sel0001a);
	}
	/**
	 * Gets the reference for attribute sel0001i.
	 * @return the sel0001i attribute reference
	 */
	public ElementaryRangeReference getSel0001iReference() {
		return sel0001i.getReference();
	}

	/**
	 * Getter for sel0001i attribute.
	 * @return sel0001i attribute
	 */
	public String getSel0001i() {
		return sel0001i.getValue();
	}

	/**
	 * Setter for sel0001i attribute.
	 * @param sel0001i the new value of sel0001i
	 */
	public void setSel0001i(String sel0001i) {
		this.sel0001i.setValue(sel0001i);
	}
	/**
	 * Gets the reference for attribute trnid01l.
	 * @return the trnid01l attribute reference
	 */
	public ElementaryRangeReference getTrnid01lReference() {
		return trnid01l.getReference();
	}

	/**
	 * Getter for trnid01l attribute.
	 * @return trnid01l attribute
	 */
	public int getTrnid01l() {
		return trnid01l.getValue();
	}

	/**
	 * Setter for trnid01l attribute.
	 * @param trnid01l the new value of trnid01l
	 */
	public void setTrnid01l(int trnid01l) {
		this.trnid01l.setValue(trnid01l);
	}
	/**
	 * Gets the reference for attribute trnid01f.
	 * @return the trnid01f attribute reference
	 */
	public ElementaryRangeReference getTrnid01fReference() {
		return trnid01f.getReference();
	}

	/**
	 * Getter for trnid01f attribute.
	 * @return trnid01f attribute
	 */
	public String getTrnid01f() {
		return trnid01f.getValue();
	}

	/**
	 * Setter for trnid01f attribute.
	 * @param trnid01f the new value of trnid01f
	 */
	public void setTrnid01f(String trnid01f) {
		this.trnid01f.setValue(trnid01f);
	}
	/**
	 * Gets the reference for attribute trnid01a.
	 * @return the trnid01a attribute reference
	 */
	public ElementaryRangeReference getTrnid01aReference() {
		return trnid01a.getReference();
	}

	/**
	 * Getter for trnid01a attribute.
	 * @return trnid01a attribute
	 */
	public String getTrnid01a() {
		return trnid01a.getValue();
	}

	/**
	 * Setter for trnid01a attribute.
	 * @param trnid01a the new value of trnid01a
	 */
	public void setTrnid01a(String trnid01a) {
		this.trnid01a.setValue(trnid01a);
	}
	/**
	 * Gets the reference for attribute trnid01i.
	 * @return the trnid01i attribute reference
	 */
	public ElementaryRangeReference getTrnid01iReference() {
		return trnid01i.getReference();
	}

	/**
	 * Getter for trnid01i attribute.
	 * @return trnid01i attribute
	 */
	public String getTrnid01i() {
		return trnid01i.getValue();
	}

	/**
	 * Setter for trnid01i attribute.
	 * @param trnid01i the new value of trnid01i
	 */
	public void setTrnid01i(String trnid01i) {
		this.trnid01i.setValue(trnid01i);
	}
	/**
	 * Gets the reference for attribute pdate01l.
	 * @return the pdate01l attribute reference
	 */
	public ElementaryRangeReference getPdate01lReference() {
		return pdate01l.getReference();
	}

	/**
	 * Getter for pdate01l attribute.
	 * @return pdate01l attribute
	 */
	public int getPdate01l() {
		return pdate01l.getValue();
	}

	/**
	 * Setter for pdate01l attribute.
	 * @param pdate01l the new value of pdate01l
	 */
	public void setPdate01l(int pdate01l) {
		this.pdate01l.setValue(pdate01l);
	}
	/**
	 * Gets the reference for attribute pdate01f.
	 * @return the pdate01f attribute reference
	 */
	public ElementaryRangeReference getPdate01fReference() {
		return pdate01f.getReference();
	}

	/**
	 * Getter for pdate01f attribute.
	 * @return pdate01f attribute
	 */
	public String getPdate01f() {
		return pdate01f.getValue();
	}

	/**
	 * Setter for pdate01f attribute.
	 * @param pdate01f the new value of pdate01f
	 */
	public void setPdate01f(String pdate01f) {
		this.pdate01f.setValue(pdate01f);
	}
	/**
	 * Gets the reference for attribute pdate01a.
	 * @return the pdate01a attribute reference
	 */
	public ElementaryRangeReference getPdate01aReference() {
		return pdate01a.getReference();
	}

	/**
	 * Getter for pdate01a attribute.
	 * @return pdate01a attribute
	 */
	public String getPdate01a() {
		return pdate01a.getValue();
	}

	/**
	 * Setter for pdate01a attribute.
	 * @param pdate01a the new value of pdate01a
	 */
	public void setPdate01a(String pdate01a) {
		this.pdate01a.setValue(pdate01a);
	}
	/**
	 * Gets the reference for attribute pdate01i.
	 * @return the pdate01i attribute reference
	 */
	public ElementaryRangeReference getPdate01iReference() {
		return pdate01i.getReference();
	}

	/**
	 * Getter for pdate01i attribute.
	 * @return pdate01i attribute
	 */
	public String getPdate01i() {
		return pdate01i.getValue();
	}

	/**
	 * Setter for pdate01i attribute.
	 * @param pdate01i the new value of pdate01i
	 */
	public void setPdate01i(String pdate01i) {
		this.pdate01i.setValue(pdate01i);
	}
	/**
	 * Gets the reference for attribute ptime01l.
	 * @return the ptime01l attribute reference
	 */
	public ElementaryRangeReference getPtime01lReference() {
		return ptime01l.getReference();
	}

	/**
	 * Getter for ptime01l attribute.
	 * @return ptime01l attribute
	 */
	public int getPtime01l() {
		return ptime01l.getValue();
	}

	/**
	 * Setter for ptime01l attribute.
	 * @param ptime01l the new value of ptime01l
	 */
	public void setPtime01l(int ptime01l) {
		this.ptime01l.setValue(ptime01l);
	}
	/**
	 * Gets the reference for attribute ptime01f.
	 * @return the ptime01f attribute reference
	 */
	public ElementaryRangeReference getPtime01fReference() {
		return ptime01f.getReference();
	}

	/**
	 * Getter for ptime01f attribute.
	 * @return ptime01f attribute
	 */
	public String getPtime01f() {
		return ptime01f.getValue();
	}

	/**
	 * Setter for ptime01f attribute.
	 * @param ptime01f the new value of ptime01f
	 */
	public void setPtime01f(String ptime01f) {
		this.ptime01f.setValue(ptime01f);
	}
	/**
	 * Gets the reference for attribute ptime01a.
	 * @return the ptime01a attribute reference
	 */
	public ElementaryRangeReference getPtime01aReference() {
		return ptime01a.getReference();
	}

	/**
	 * Getter for ptime01a attribute.
	 * @return ptime01a attribute
	 */
	public String getPtime01a() {
		return ptime01a.getValue();
	}

	/**
	 * Setter for ptime01a attribute.
	 * @param ptime01a the new value of ptime01a
	 */
	public void setPtime01a(String ptime01a) {
		this.ptime01a.setValue(ptime01a);
	}
	/**
	 * Gets the reference for attribute ptime01i.
	 * @return the ptime01i attribute reference
	 */
	public ElementaryRangeReference getPtime01iReference() {
		return ptime01i.getReference();
	}

	/**
	 * Getter for ptime01i attribute.
	 * @return ptime01i attribute
	 */
	public String getPtime01i() {
		return ptime01i.getValue();
	}

	/**
	 * Setter for ptime01i attribute.
	 * @param ptime01i the new value of ptime01i
	 */
	public void setPtime01i(String ptime01i) {
		this.ptime01i.setValue(ptime01i);
	}
	/**
	 * Gets the reference for attribute ptype01l.
	 * @return the ptype01l attribute reference
	 */
	public ElementaryRangeReference getPtype01lReference() {
		return ptype01l.getReference();
	}

	/**
	 * Getter for ptype01l attribute.
	 * @return ptype01l attribute
	 */
	public int getPtype01l() {
		return ptype01l.getValue();
	}

	/**
	 * Setter for ptype01l attribute.
	 * @param ptype01l the new value of ptype01l
	 */
	public void setPtype01l(int ptype01l) {
		this.ptype01l.setValue(ptype01l);
	}
	/**
	 * Gets the reference for attribute ptype01f.
	 * @return the ptype01f attribute reference
	 */
	public ElementaryRangeReference getPtype01fReference() {
		return ptype01f.getReference();
	}

	/**
	 * Getter for ptype01f attribute.
	 * @return ptype01f attribute
	 */
	public String getPtype01f() {
		return ptype01f.getValue();
	}

	/**
	 * Setter for ptype01f attribute.
	 * @param ptype01f the new value of ptype01f
	 */
	public void setPtype01f(String ptype01f) {
		this.ptype01f.setValue(ptype01f);
	}
	/**
	 * Gets the reference for attribute ptype01a.
	 * @return the ptype01a attribute reference
	 */
	public ElementaryRangeReference getPtype01aReference() {
		return ptype01a.getReference();
	}

	/**
	 * Getter for ptype01a attribute.
	 * @return ptype01a attribute
	 */
	public String getPtype01a() {
		return ptype01a.getValue();
	}

	/**
	 * Setter for ptype01a attribute.
	 * @param ptype01a the new value of ptype01a
	 */
	public void setPtype01a(String ptype01a) {
		this.ptype01a.setValue(ptype01a);
	}
	/**
	 * Gets the reference for attribute ptype01i.
	 * @return the ptype01i attribute reference
	 */
	public ElementaryRangeReference getPtype01iReference() {
		return ptype01i.getReference();
	}

	/**
	 * Getter for ptype01i attribute.
	 * @return ptype01i attribute
	 */
	public String getPtype01i() {
		return ptype01i.getValue();
	}

	/**
	 * Setter for ptype01i attribute.
	 * @param ptype01i the new value of ptype01i
	 */
	public void setPtype01i(String ptype01i) {
		this.ptype01i.setValue(ptype01i);
	}
	/**
	 * Gets the reference for attribute paprv01l.
	 * @return the paprv01l attribute reference
	 */
	public ElementaryRangeReference getPaprv01lReference() {
		return paprv01l.getReference();
	}

	/**
	 * Getter for paprv01l attribute.
	 * @return paprv01l attribute
	 */
	public int getPaprv01l() {
		return paprv01l.getValue();
	}

	/**
	 * Setter for paprv01l attribute.
	 * @param paprv01l the new value of paprv01l
	 */
	public void setPaprv01l(int paprv01l) {
		this.paprv01l.setValue(paprv01l);
	}
	/**
	 * Gets the reference for attribute paprv01f.
	 * @return the paprv01f attribute reference
	 */
	public ElementaryRangeReference getPaprv01fReference() {
		return paprv01f.getReference();
	}

	/**
	 * Getter for paprv01f attribute.
	 * @return paprv01f attribute
	 */
	public String getPaprv01f() {
		return paprv01f.getValue();
	}

	/**
	 * Setter for paprv01f attribute.
	 * @param paprv01f the new value of paprv01f
	 */
	public void setPaprv01f(String paprv01f) {
		this.paprv01f.setValue(paprv01f);
	}
	/**
	 * Gets the reference for attribute paprv01a.
	 * @return the paprv01a attribute reference
	 */
	public ElementaryRangeReference getPaprv01aReference() {
		return paprv01a.getReference();
	}

	/**
	 * Getter for paprv01a attribute.
	 * @return paprv01a attribute
	 */
	public String getPaprv01a() {
		return paprv01a.getValue();
	}

	/**
	 * Setter for paprv01a attribute.
	 * @param paprv01a the new value of paprv01a
	 */
	public void setPaprv01a(String paprv01a) {
		this.paprv01a.setValue(paprv01a);
	}
	/**
	 * Gets the reference for attribute paprv01i.
	 * @return the paprv01i attribute reference
	 */
	public ElementaryRangeReference getPaprv01iReference() {
		return paprv01i.getReference();
	}

	/**
	 * Getter for paprv01i attribute.
	 * @return paprv01i attribute
	 */
	public String getPaprv01i() {
		return paprv01i.getValue();
	}

	/**
	 * Setter for paprv01i attribute.
	 * @param paprv01i the new value of paprv01i
	 */
	public void setPaprv01i(String paprv01i) {
		this.paprv01i.setValue(paprv01i);
	}
	/**
	 * Gets the reference for attribute pstat01l.
	 * @return the pstat01l attribute reference
	 */
	public ElementaryRangeReference getPstat01lReference() {
		return pstat01l.getReference();
	}

	/**
	 * Getter for pstat01l attribute.
	 * @return pstat01l attribute
	 */
	public int getPstat01l() {
		return pstat01l.getValue();
	}

	/**
	 * Setter for pstat01l attribute.
	 * @param pstat01l the new value of pstat01l
	 */
	public void setPstat01l(int pstat01l) {
		this.pstat01l.setValue(pstat01l);
	}
	/**
	 * Gets the reference for attribute pstat01f.
	 * @return the pstat01f attribute reference
	 */
	public ElementaryRangeReference getPstat01fReference() {
		return pstat01f.getReference();
	}

	/**
	 * Getter for pstat01f attribute.
	 * @return pstat01f attribute
	 */
	public String getPstat01f() {
		return pstat01f.getValue();
	}

	/**
	 * Setter for pstat01f attribute.
	 * @param pstat01f the new value of pstat01f
	 */
	public void setPstat01f(String pstat01f) {
		this.pstat01f.setValue(pstat01f);
	}
	/**
	 * Gets the reference for attribute pstat01a.
	 * @return the pstat01a attribute reference
	 */
	public ElementaryRangeReference getPstat01aReference() {
		return pstat01a.getReference();
	}

	/**
	 * Getter for pstat01a attribute.
	 * @return pstat01a attribute
	 */
	public String getPstat01a() {
		return pstat01a.getValue();
	}

	/**
	 * Setter for pstat01a attribute.
	 * @param pstat01a the new value of pstat01a
	 */
	public void setPstat01a(String pstat01a) {
		this.pstat01a.setValue(pstat01a);
	}
	/**
	 * Gets the reference for attribute pstat01i.
	 * @return the pstat01i attribute reference
	 */
	public ElementaryRangeReference getPstat01iReference() {
		return pstat01i.getReference();
	}

	/**
	 * Getter for pstat01i attribute.
	 * @return pstat01i attribute
	 */
	public String getPstat01i() {
		return pstat01i.getValue();
	}

	/**
	 * Setter for pstat01i attribute.
	 * @param pstat01i the new value of pstat01i
	 */
	public void setPstat01i(String pstat01i) {
		this.pstat01i.setValue(pstat01i);
	}
	/**
	 * Gets the reference for attribute pamt001l.
	 * @return the pamt001l attribute reference
	 */
	public ElementaryRangeReference getPamt001lReference() {
		return pamt001l.getReference();
	}

	/**
	 * Getter for pamt001l attribute.
	 * @return pamt001l attribute
	 */
	public int getPamt001l() {
		return pamt001l.getValue();
	}

	/**
	 * Setter for pamt001l attribute.
	 * @param pamt001l the new value of pamt001l
	 */
	public void setPamt001l(int pamt001l) {
		this.pamt001l.setValue(pamt001l);
	}
	/**
	 * Gets the reference for attribute pamt001f.
	 * @return the pamt001f attribute reference
	 */
	public ElementaryRangeReference getPamt001fReference() {
		return pamt001f.getReference();
	}

	/**
	 * Getter for pamt001f attribute.
	 * @return pamt001f attribute
	 */
	public String getPamt001f() {
		return pamt001f.getValue();
	}

	/**
	 * Setter for pamt001f attribute.
	 * @param pamt001f the new value of pamt001f
	 */
	public void setPamt001f(String pamt001f) {
		this.pamt001f.setValue(pamt001f);
	}
	/**
	 * Gets the reference for attribute pamt001a.
	 * @return the pamt001a attribute reference
	 */
	public ElementaryRangeReference getPamt001aReference() {
		return pamt001a.getReference();
	}

	/**
	 * Getter for pamt001a attribute.
	 * @return pamt001a attribute
	 */
	public String getPamt001a() {
		return pamt001a.getValue();
	}

	/**
	 * Setter for pamt001a attribute.
	 * @param pamt001a the new value of pamt001a
	 */
	public void setPamt001a(String pamt001a) {
		this.pamt001a.setValue(pamt001a);
	}
	/**
	 * Gets the reference for attribute pamt001i.
	 * @return the pamt001i attribute reference
	 */
	public ElementaryRangeReference getPamt001iReference() {
		return pamt001i.getReference();
	}

	/**
	 * Getter for pamt001i attribute.
	 * @return pamt001i attribute
	 */
	public String getPamt001i() {
		return pamt001i.getValue();
	}

	/**
	 * Setter for pamt001i attribute.
	 * @param pamt001i the new value of pamt001i
	 */
	public void setPamt001i(String pamt001i) {
		this.pamt001i.setValue(pamt001i);
	}
	/**
	 * Gets the reference for attribute sel0002l.
	 * @return the sel0002l attribute reference
	 */
	public ElementaryRangeReference getSel0002lReference() {
		return sel0002l.getReference();
	}

	/**
	 * Getter for sel0002l attribute.
	 * @return sel0002l attribute
	 */
	public int getSel0002l() {
		return sel0002l.getValue();
	}

	/**
	 * Setter for sel0002l attribute.
	 * @param sel0002l the new value of sel0002l
	 */
	public void setSel0002l(int sel0002l) {
		this.sel0002l.setValue(sel0002l);
	}
	/**
	 * Gets the reference for attribute sel0002f.
	 * @return the sel0002f attribute reference
	 */
	public ElementaryRangeReference getSel0002fReference() {
		return sel0002f.getReference();
	}

	/**
	 * Getter for sel0002f attribute.
	 * @return sel0002f attribute
	 */
	public String getSel0002f() {
		return sel0002f.getValue();
	}

	/**
	 * Setter for sel0002f attribute.
	 * @param sel0002f the new value of sel0002f
	 */
	public void setSel0002f(String sel0002f) {
		this.sel0002f.setValue(sel0002f);
	}
	/**
	 * Gets the reference for attribute sel0002a.
	 * @return the sel0002a attribute reference
	 */
	public ElementaryRangeReference getSel0002aReference() {
		return sel0002a.getReference();
	}

	/**
	 * Getter for sel0002a attribute.
	 * @return sel0002a attribute
	 */
	public String getSel0002a() {
		return sel0002a.getValue();
	}

	/**
	 * Setter for sel0002a attribute.
	 * @param sel0002a the new value of sel0002a
	 */
	public void setSel0002a(String sel0002a) {
		this.sel0002a.setValue(sel0002a);
	}
	/**
	 * Gets the reference for attribute sel0002i.
	 * @return the sel0002i attribute reference
	 */
	public ElementaryRangeReference getSel0002iReference() {
		return sel0002i.getReference();
	}

	/**
	 * Getter for sel0002i attribute.
	 * @return sel0002i attribute
	 */
	public String getSel0002i() {
		return sel0002i.getValue();
	}

	/**
	 * Setter for sel0002i attribute.
	 * @param sel0002i the new value of sel0002i
	 */
	public void setSel0002i(String sel0002i) {
		this.sel0002i.setValue(sel0002i);
	}
	/**
	 * Gets the reference for attribute trnid02l.
	 * @return the trnid02l attribute reference
	 */
	public ElementaryRangeReference getTrnid02lReference() {
		return trnid02l.getReference();
	}

	/**
	 * Getter for trnid02l attribute.
	 * @return trnid02l attribute
	 */
	public int getTrnid02l() {
		return trnid02l.getValue();
	}

	/**
	 * Setter for trnid02l attribute.
	 * @param trnid02l the new value of trnid02l
	 */
	public void setTrnid02l(int trnid02l) {
		this.trnid02l.setValue(trnid02l);
	}
	/**
	 * Gets the reference for attribute trnid02f.
	 * @return the trnid02f attribute reference
	 */
	public ElementaryRangeReference getTrnid02fReference() {
		return trnid02f.getReference();
	}

	/**
	 * Getter for trnid02f attribute.
	 * @return trnid02f attribute
	 */
	public String getTrnid02f() {
		return trnid02f.getValue();
	}

	/**
	 * Setter for trnid02f attribute.
	 * @param trnid02f the new value of trnid02f
	 */
	public void setTrnid02f(String trnid02f) {
		this.trnid02f.setValue(trnid02f);
	}
	/**
	 * Gets the reference for attribute trnid02a.
	 * @return the trnid02a attribute reference
	 */
	public ElementaryRangeReference getTrnid02aReference() {
		return trnid02a.getReference();
	}

	/**
	 * Getter for trnid02a attribute.
	 * @return trnid02a attribute
	 */
	public String getTrnid02a() {
		return trnid02a.getValue();
	}

	/**
	 * Setter for trnid02a attribute.
	 * @param trnid02a the new value of trnid02a
	 */
	public void setTrnid02a(String trnid02a) {
		this.trnid02a.setValue(trnid02a);
	}
	/**
	 * Gets the reference for attribute trnid02i.
	 * @return the trnid02i attribute reference
	 */
	public ElementaryRangeReference getTrnid02iReference() {
		return trnid02i.getReference();
	}

	/**
	 * Getter for trnid02i attribute.
	 * @return trnid02i attribute
	 */
	public String getTrnid02i() {
		return trnid02i.getValue();
	}

	/**
	 * Setter for trnid02i attribute.
	 * @param trnid02i the new value of trnid02i
	 */
	public void setTrnid02i(String trnid02i) {
		this.trnid02i.setValue(trnid02i);
	}
	/**
	 * Gets the reference for attribute pdate02l.
	 * @return the pdate02l attribute reference
	 */
	public ElementaryRangeReference getPdate02lReference() {
		return pdate02l.getReference();
	}

	/**
	 * Getter for pdate02l attribute.
	 * @return pdate02l attribute
	 */
	public int getPdate02l() {
		return pdate02l.getValue();
	}

	/**
	 * Setter for pdate02l attribute.
	 * @param pdate02l the new value of pdate02l
	 */
	public void setPdate02l(int pdate02l) {
		this.pdate02l.setValue(pdate02l);
	}
	/**
	 * Gets the reference for attribute pdate02f.
	 * @return the pdate02f attribute reference
	 */
	public ElementaryRangeReference getPdate02fReference() {
		return pdate02f.getReference();
	}

	/**
	 * Getter for pdate02f attribute.
	 * @return pdate02f attribute
	 */
	public String getPdate02f() {
		return pdate02f.getValue();
	}

	/**
	 * Setter for pdate02f attribute.
	 * @param pdate02f the new value of pdate02f
	 */
	public void setPdate02f(String pdate02f) {
		this.pdate02f.setValue(pdate02f);
	}
	/**
	 * Gets the reference for attribute pdate02a.
	 * @return the pdate02a attribute reference
	 */
	public ElementaryRangeReference getPdate02aReference() {
		return pdate02a.getReference();
	}

	/**
	 * Getter for pdate02a attribute.
	 * @return pdate02a attribute
	 */
	public String getPdate02a() {
		return pdate02a.getValue();
	}

	/**
	 * Setter for pdate02a attribute.
	 * @param pdate02a the new value of pdate02a
	 */
	public void setPdate02a(String pdate02a) {
		this.pdate02a.setValue(pdate02a);
	}
	/**
	 * Gets the reference for attribute pdate02i.
	 * @return the pdate02i attribute reference
	 */
	public ElementaryRangeReference getPdate02iReference() {
		return pdate02i.getReference();
	}

	/**
	 * Getter for pdate02i attribute.
	 * @return pdate02i attribute
	 */
	public String getPdate02i() {
		return pdate02i.getValue();
	}

	/**
	 * Setter for pdate02i attribute.
	 * @param pdate02i the new value of pdate02i
	 */
	public void setPdate02i(String pdate02i) {
		this.pdate02i.setValue(pdate02i);
	}
	/**
	 * Gets the reference for attribute ptime02l.
	 * @return the ptime02l attribute reference
	 */
	public ElementaryRangeReference getPtime02lReference() {
		return ptime02l.getReference();
	}

	/**
	 * Getter for ptime02l attribute.
	 * @return ptime02l attribute
	 */
	public int getPtime02l() {
		return ptime02l.getValue();
	}

	/**
	 * Setter for ptime02l attribute.
	 * @param ptime02l the new value of ptime02l
	 */
	public void setPtime02l(int ptime02l) {
		this.ptime02l.setValue(ptime02l);
	}
	/**
	 * Gets the reference for attribute ptime02f.
	 * @return the ptime02f attribute reference
	 */
	public ElementaryRangeReference getPtime02fReference() {
		return ptime02f.getReference();
	}

	/**
	 * Getter for ptime02f attribute.
	 * @return ptime02f attribute
	 */
	public String getPtime02f() {
		return ptime02f.getValue();
	}

	/**
	 * Setter for ptime02f attribute.
	 * @param ptime02f the new value of ptime02f
	 */
	public void setPtime02f(String ptime02f) {
		this.ptime02f.setValue(ptime02f);
	}
	/**
	 * Gets the reference for attribute ptime02a.
	 * @return the ptime02a attribute reference
	 */
	public ElementaryRangeReference getPtime02aReference() {
		return ptime02a.getReference();
	}

	/**
	 * Getter for ptime02a attribute.
	 * @return ptime02a attribute
	 */
	public String getPtime02a() {
		return ptime02a.getValue();
	}

	/**
	 * Setter for ptime02a attribute.
	 * @param ptime02a the new value of ptime02a
	 */
	public void setPtime02a(String ptime02a) {
		this.ptime02a.setValue(ptime02a);
	}
	/**
	 * Gets the reference for attribute ptime02i.
	 * @return the ptime02i attribute reference
	 */
	public ElementaryRangeReference getPtime02iReference() {
		return ptime02i.getReference();
	}

	/**
	 * Getter for ptime02i attribute.
	 * @return ptime02i attribute
	 */
	public String getPtime02i() {
		return ptime02i.getValue();
	}

	/**
	 * Setter for ptime02i attribute.
	 * @param ptime02i the new value of ptime02i
	 */
	public void setPtime02i(String ptime02i) {
		this.ptime02i.setValue(ptime02i);
	}
	/**
	 * Gets the reference for attribute ptype02l.
	 * @return the ptype02l attribute reference
	 */
	public ElementaryRangeReference getPtype02lReference() {
		return ptype02l.getReference();
	}

	/**
	 * Getter for ptype02l attribute.
	 * @return ptype02l attribute
	 */
	public int getPtype02l() {
		return ptype02l.getValue();
	}

	/**
	 * Setter for ptype02l attribute.
	 * @param ptype02l the new value of ptype02l
	 */
	public void setPtype02l(int ptype02l) {
		this.ptype02l.setValue(ptype02l);
	}
	/**
	 * Gets the reference for attribute ptype02f.
	 * @return the ptype02f attribute reference
	 */
	public ElementaryRangeReference getPtype02fReference() {
		return ptype02f.getReference();
	}

	/**
	 * Getter for ptype02f attribute.
	 * @return ptype02f attribute
	 */
	public String getPtype02f() {
		return ptype02f.getValue();
	}

	/**
	 * Setter for ptype02f attribute.
	 * @param ptype02f the new value of ptype02f
	 */
	public void setPtype02f(String ptype02f) {
		this.ptype02f.setValue(ptype02f);
	}
	/**
	 * Gets the reference for attribute ptype02a.
	 * @return the ptype02a attribute reference
	 */
	public ElementaryRangeReference getPtype02aReference() {
		return ptype02a.getReference();
	}

	/**
	 * Getter for ptype02a attribute.
	 * @return ptype02a attribute
	 */
	public String getPtype02a() {
		return ptype02a.getValue();
	}

	/**
	 * Setter for ptype02a attribute.
	 * @param ptype02a the new value of ptype02a
	 */
	public void setPtype02a(String ptype02a) {
		this.ptype02a.setValue(ptype02a);
	}
	/**
	 * Gets the reference for attribute ptype02i.
	 * @return the ptype02i attribute reference
	 */
	public ElementaryRangeReference getPtype02iReference() {
		return ptype02i.getReference();
	}

	/**
	 * Getter for ptype02i attribute.
	 * @return ptype02i attribute
	 */
	public String getPtype02i() {
		return ptype02i.getValue();
	}

	/**
	 * Setter for ptype02i attribute.
	 * @param ptype02i the new value of ptype02i
	 */
	public void setPtype02i(String ptype02i) {
		this.ptype02i.setValue(ptype02i);
	}
	/**
	 * Gets the reference for attribute paprv02l.
	 * @return the paprv02l attribute reference
	 */
	public ElementaryRangeReference getPaprv02lReference() {
		return paprv02l.getReference();
	}

	/**
	 * Getter for paprv02l attribute.
	 * @return paprv02l attribute
	 */
	public int getPaprv02l() {
		return paprv02l.getValue();
	}

	/**
	 * Setter for paprv02l attribute.
	 * @param paprv02l the new value of paprv02l
	 */
	public void setPaprv02l(int paprv02l) {
		this.paprv02l.setValue(paprv02l);
	}
	/**
	 * Gets the reference for attribute paprv02f.
	 * @return the paprv02f attribute reference
	 */
	public ElementaryRangeReference getPaprv02fReference() {
		return paprv02f.getReference();
	}

	/**
	 * Getter for paprv02f attribute.
	 * @return paprv02f attribute
	 */
	public String getPaprv02f() {
		return paprv02f.getValue();
	}

	/**
	 * Setter for paprv02f attribute.
	 * @param paprv02f the new value of paprv02f
	 */
	public void setPaprv02f(String paprv02f) {
		this.paprv02f.setValue(paprv02f);
	}
	/**
	 * Gets the reference for attribute paprv02a.
	 * @return the paprv02a attribute reference
	 */
	public ElementaryRangeReference getPaprv02aReference() {
		return paprv02a.getReference();
	}

	/**
	 * Getter for paprv02a attribute.
	 * @return paprv02a attribute
	 */
	public String getPaprv02a() {
		return paprv02a.getValue();
	}

	/**
	 * Setter for paprv02a attribute.
	 * @param paprv02a the new value of paprv02a
	 */
	public void setPaprv02a(String paprv02a) {
		this.paprv02a.setValue(paprv02a);
	}
	/**
	 * Gets the reference for attribute paprv02i.
	 * @return the paprv02i attribute reference
	 */
	public ElementaryRangeReference getPaprv02iReference() {
		return paprv02i.getReference();
	}

	/**
	 * Getter for paprv02i attribute.
	 * @return paprv02i attribute
	 */
	public String getPaprv02i() {
		return paprv02i.getValue();
	}

	/**
	 * Setter for paprv02i attribute.
	 * @param paprv02i the new value of paprv02i
	 */
	public void setPaprv02i(String paprv02i) {
		this.paprv02i.setValue(paprv02i);
	}
	/**
	 * Gets the reference for attribute pstat02l.
	 * @return the pstat02l attribute reference
	 */
	public ElementaryRangeReference getPstat02lReference() {
		return pstat02l.getReference();
	}

	/**
	 * Getter for pstat02l attribute.
	 * @return pstat02l attribute
	 */
	public int getPstat02l() {
		return pstat02l.getValue();
	}

	/**
	 * Setter for pstat02l attribute.
	 * @param pstat02l the new value of pstat02l
	 */
	public void setPstat02l(int pstat02l) {
		this.pstat02l.setValue(pstat02l);
	}
	/**
	 * Gets the reference for attribute pstat02f.
	 * @return the pstat02f attribute reference
	 */
	public ElementaryRangeReference getPstat02fReference() {
		return pstat02f.getReference();
	}

	/**
	 * Getter for pstat02f attribute.
	 * @return pstat02f attribute
	 */
	public String getPstat02f() {
		return pstat02f.getValue();
	}

	/**
	 * Setter for pstat02f attribute.
	 * @param pstat02f the new value of pstat02f
	 */
	public void setPstat02f(String pstat02f) {
		this.pstat02f.setValue(pstat02f);
	}
	/**
	 * Gets the reference for attribute pstat02a.
	 * @return the pstat02a attribute reference
	 */
	public ElementaryRangeReference getPstat02aReference() {
		return pstat02a.getReference();
	}

	/**
	 * Getter for pstat02a attribute.
	 * @return pstat02a attribute
	 */
	public String getPstat02a() {
		return pstat02a.getValue();
	}

	/**
	 * Setter for pstat02a attribute.
	 * @param pstat02a the new value of pstat02a
	 */
	public void setPstat02a(String pstat02a) {
		this.pstat02a.setValue(pstat02a);
	}
	/**
	 * Gets the reference for attribute pstat02i.
	 * @return the pstat02i attribute reference
	 */
	public ElementaryRangeReference getPstat02iReference() {
		return pstat02i.getReference();
	}

	/**
	 * Getter for pstat02i attribute.
	 * @return pstat02i attribute
	 */
	public String getPstat02i() {
		return pstat02i.getValue();
	}

	/**
	 * Setter for pstat02i attribute.
	 * @param pstat02i the new value of pstat02i
	 */
	public void setPstat02i(String pstat02i) {
		this.pstat02i.setValue(pstat02i);
	}
	/**
	 * Gets the reference for attribute pamt002l.
	 * @return the pamt002l attribute reference
	 */
	public ElementaryRangeReference getPamt002lReference() {
		return pamt002l.getReference();
	}

	/**
	 * Getter for pamt002l attribute.
	 * @return pamt002l attribute
	 */
	public int getPamt002l() {
		return pamt002l.getValue();
	}

	/**
	 * Setter for pamt002l attribute.
	 * @param pamt002l the new value of pamt002l
	 */
	public void setPamt002l(int pamt002l) {
		this.pamt002l.setValue(pamt002l);
	}
	/**
	 * Gets the reference for attribute pamt002f.
	 * @return the pamt002f attribute reference
	 */
	public ElementaryRangeReference getPamt002fReference() {
		return pamt002f.getReference();
	}

	/**
	 * Getter for pamt002f attribute.
	 * @return pamt002f attribute
	 */
	public String getPamt002f() {
		return pamt002f.getValue();
	}

	/**
	 * Setter for pamt002f attribute.
	 * @param pamt002f the new value of pamt002f
	 */
	public void setPamt002f(String pamt002f) {
		this.pamt002f.setValue(pamt002f);
	}
	/**
	 * Gets the reference for attribute pamt002a.
	 * @return the pamt002a attribute reference
	 */
	public ElementaryRangeReference getPamt002aReference() {
		return pamt002a.getReference();
	}

	/**
	 * Getter for pamt002a attribute.
	 * @return pamt002a attribute
	 */
	public String getPamt002a() {
		return pamt002a.getValue();
	}

	/**
	 * Setter for pamt002a attribute.
	 * @param pamt002a the new value of pamt002a
	 */
	public void setPamt002a(String pamt002a) {
		this.pamt002a.setValue(pamt002a);
	}
	/**
	 * Gets the reference for attribute pamt002i.
	 * @return the pamt002i attribute reference
	 */
	public ElementaryRangeReference getPamt002iReference() {
		return pamt002i.getReference();
	}

	/**
	 * Getter for pamt002i attribute.
	 * @return pamt002i attribute
	 */
	public String getPamt002i() {
		return pamt002i.getValue();
	}

	/**
	 * Setter for pamt002i attribute.
	 * @param pamt002i the new value of pamt002i
	 */
	public void setPamt002i(String pamt002i) {
		this.pamt002i.setValue(pamt002i);
	}
	/**
	 * Gets the reference for attribute sel0003l.
	 * @return the sel0003l attribute reference
	 */
	public ElementaryRangeReference getSel0003lReference() {
		return sel0003l.getReference();
	}

	/**
	 * Getter for sel0003l attribute.
	 * @return sel0003l attribute
	 */
	public int getSel0003l() {
		return sel0003l.getValue();
	}

	/**
	 * Setter for sel0003l attribute.
	 * @param sel0003l the new value of sel0003l
	 */
	public void setSel0003l(int sel0003l) {
		this.sel0003l.setValue(sel0003l);
	}
	/**
	 * Gets the reference for attribute sel0003f.
	 * @return the sel0003f attribute reference
	 */
	public ElementaryRangeReference getSel0003fReference() {
		return sel0003f.getReference();
	}

	/**
	 * Getter for sel0003f attribute.
	 * @return sel0003f attribute
	 */
	public String getSel0003f() {
		return sel0003f.getValue();
	}

	/**
	 * Setter for sel0003f attribute.
	 * @param sel0003f the new value of sel0003f
	 */
	public void setSel0003f(String sel0003f) {
		this.sel0003f.setValue(sel0003f);
	}
	/**
	 * Gets the reference for attribute sel0003a.
	 * @return the sel0003a attribute reference
	 */
	public ElementaryRangeReference getSel0003aReference() {
		return sel0003a.getReference();
	}

	/**
	 * Getter for sel0003a attribute.
	 * @return sel0003a attribute
	 */
	public String getSel0003a() {
		return sel0003a.getValue();
	}

	/**
	 * Setter for sel0003a attribute.
	 * @param sel0003a the new value of sel0003a
	 */
	public void setSel0003a(String sel0003a) {
		this.sel0003a.setValue(sel0003a);
	}
	/**
	 * Gets the reference for attribute sel0003i.
	 * @return the sel0003i attribute reference
	 */
	public ElementaryRangeReference getSel0003iReference() {
		return sel0003i.getReference();
	}

	/**
	 * Getter for sel0003i attribute.
	 * @return sel0003i attribute
	 */
	public String getSel0003i() {
		return sel0003i.getValue();
	}

	/**
	 * Setter for sel0003i attribute.
	 * @param sel0003i the new value of sel0003i
	 */
	public void setSel0003i(String sel0003i) {
		this.sel0003i.setValue(sel0003i);
	}
	/**
	 * Gets the reference for attribute trnid03l.
	 * @return the trnid03l attribute reference
	 */
	public ElementaryRangeReference getTrnid03lReference() {
		return trnid03l.getReference();
	}

	/**
	 * Getter for trnid03l attribute.
	 * @return trnid03l attribute
	 */
	public int getTrnid03l() {
		return trnid03l.getValue();
	}

	/**
	 * Setter for trnid03l attribute.
	 * @param trnid03l the new value of trnid03l
	 */
	public void setTrnid03l(int trnid03l) {
		this.trnid03l.setValue(trnid03l);
	}
	/**
	 * Gets the reference for attribute trnid03f.
	 * @return the trnid03f attribute reference
	 */
	public ElementaryRangeReference getTrnid03fReference() {
		return trnid03f.getReference();
	}

	/**
	 * Getter for trnid03f attribute.
	 * @return trnid03f attribute
	 */
	public String getTrnid03f() {
		return trnid03f.getValue();
	}

	/**
	 * Setter for trnid03f attribute.
	 * @param trnid03f the new value of trnid03f
	 */
	public void setTrnid03f(String trnid03f) {
		this.trnid03f.setValue(trnid03f);
	}
	/**
	 * Gets the reference for attribute trnid03a.
	 * @return the trnid03a attribute reference
	 */
	public ElementaryRangeReference getTrnid03aReference() {
		return trnid03a.getReference();
	}

	/**
	 * Getter for trnid03a attribute.
	 * @return trnid03a attribute
	 */
	public String getTrnid03a() {
		return trnid03a.getValue();
	}

	/**
	 * Setter for trnid03a attribute.
	 * @param trnid03a the new value of trnid03a
	 */
	public void setTrnid03a(String trnid03a) {
		this.trnid03a.setValue(trnid03a);
	}
	/**
	 * Gets the reference for attribute trnid03i.
	 * @return the trnid03i attribute reference
	 */
	public ElementaryRangeReference getTrnid03iReference() {
		return trnid03i.getReference();
	}

	/**
	 * Getter for trnid03i attribute.
	 * @return trnid03i attribute
	 */
	public String getTrnid03i() {
		return trnid03i.getValue();
	}

	/**
	 * Setter for trnid03i attribute.
	 * @param trnid03i the new value of trnid03i
	 */
	public void setTrnid03i(String trnid03i) {
		this.trnid03i.setValue(trnid03i);
	}
	/**
	 * Gets the reference for attribute pdate03l.
	 * @return the pdate03l attribute reference
	 */
	public ElementaryRangeReference getPdate03lReference() {
		return pdate03l.getReference();
	}

	/**
	 * Getter for pdate03l attribute.
	 * @return pdate03l attribute
	 */
	public int getPdate03l() {
		return pdate03l.getValue();
	}

	/**
	 * Setter for pdate03l attribute.
	 * @param pdate03l the new value of pdate03l
	 */
	public void setPdate03l(int pdate03l) {
		this.pdate03l.setValue(pdate03l);
	}
	/**
	 * Gets the reference for attribute pdate03f.
	 * @return the pdate03f attribute reference
	 */
	public ElementaryRangeReference getPdate03fReference() {
		return pdate03f.getReference();
	}

	/**
	 * Getter for pdate03f attribute.
	 * @return pdate03f attribute
	 */
	public String getPdate03f() {
		return pdate03f.getValue();
	}

	/**
	 * Setter for pdate03f attribute.
	 * @param pdate03f the new value of pdate03f
	 */
	public void setPdate03f(String pdate03f) {
		this.pdate03f.setValue(pdate03f);
	}
	/**
	 * Gets the reference for attribute pdate03a.
	 * @return the pdate03a attribute reference
	 */
	public ElementaryRangeReference getPdate03aReference() {
		return pdate03a.getReference();
	}

	/**
	 * Getter for pdate03a attribute.
	 * @return pdate03a attribute
	 */
	public String getPdate03a() {
		return pdate03a.getValue();
	}

	/**
	 * Setter for pdate03a attribute.
	 * @param pdate03a the new value of pdate03a
	 */
	public void setPdate03a(String pdate03a) {
		this.pdate03a.setValue(pdate03a);
	}
	/**
	 * Gets the reference for attribute pdate03i.
	 * @return the pdate03i attribute reference
	 */
	public ElementaryRangeReference getPdate03iReference() {
		return pdate03i.getReference();
	}

	/**
	 * Getter for pdate03i attribute.
	 * @return pdate03i attribute
	 */
	public String getPdate03i() {
		return pdate03i.getValue();
	}

	/**
	 * Setter for pdate03i attribute.
	 * @param pdate03i the new value of pdate03i
	 */
	public void setPdate03i(String pdate03i) {
		this.pdate03i.setValue(pdate03i);
	}
	/**
	 * Gets the reference for attribute ptime03l.
	 * @return the ptime03l attribute reference
	 */
	public ElementaryRangeReference getPtime03lReference() {
		return ptime03l.getReference();
	}

	/**
	 * Getter for ptime03l attribute.
	 * @return ptime03l attribute
	 */
	public int getPtime03l() {
		return ptime03l.getValue();
	}

	/**
	 * Setter for ptime03l attribute.
	 * @param ptime03l the new value of ptime03l
	 */
	public void setPtime03l(int ptime03l) {
		this.ptime03l.setValue(ptime03l);
	}
	/**
	 * Gets the reference for attribute ptime03f.
	 * @return the ptime03f attribute reference
	 */
	public ElementaryRangeReference getPtime03fReference() {
		return ptime03f.getReference();
	}

	/**
	 * Getter for ptime03f attribute.
	 * @return ptime03f attribute
	 */
	public String getPtime03f() {
		return ptime03f.getValue();
	}

	/**
	 * Setter for ptime03f attribute.
	 * @param ptime03f the new value of ptime03f
	 */
	public void setPtime03f(String ptime03f) {
		this.ptime03f.setValue(ptime03f);
	}
	/**
	 * Gets the reference for attribute ptime03a.
	 * @return the ptime03a attribute reference
	 */
	public ElementaryRangeReference getPtime03aReference() {
		return ptime03a.getReference();
	}

	/**
	 * Getter for ptime03a attribute.
	 * @return ptime03a attribute
	 */
	public String getPtime03a() {
		return ptime03a.getValue();
	}

	/**
	 * Setter for ptime03a attribute.
	 * @param ptime03a the new value of ptime03a
	 */
	public void setPtime03a(String ptime03a) {
		this.ptime03a.setValue(ptime03a);
	}
	/**
	 * Gets the reference for attribute ptime03i.
	 * @return the ptime03i attribute reference
	 */
	public ElementaryRangeReference getPtime03iReference() {
		return ptime03i.getReference();
	}

	/**
	 * Getter for ptime03i attribute.
	 * @return ptime03i attribute
	 */
	public String getPtime03i() {
		return ptime03i.getValue();
	}

	/**
	 * Setter for ptime03i attribute.
	 * @param ptime03i the new value of ptime03i
	 */
	public void setPtime03i(String ptime03i) {
		this.ptime03i.setValue(ptime03i);
	}
	/**
	 * Gets the reference for attribute ptype03l.
	 * @return the ptype03l attribute reference
	 */
	public ElementaryRangeReference getPtype03lReference() {
		return ptype03l.getReference();
	}

	/**
	 * Getter for ptype03l attribute.
	 * @return ptype03l attribute
	 */
	public int getPtype03l() {
		return ptype03l.getValue();
	}

	/**
	 * Setter for ptype03l attribute.
	 * @param ptype03l the new value of ptype03l
	 */
	public void setPtype03l(int ptype03l) {
		this.ptype03l.setValue(ptype03l);
	}
	/**
	 * Gets the reference for attribute ptype03f.
	 * @return the ptype03f attribute reference
	 */
	public ElementaryRangeReference getPtype03fReference() {
		return ptype03f.getReference();
	}

	/**
	 * Getter for ptype03f attribute.
	 * @return ptype03f attribute
	 */
	public String getPtype03f() {
		return ptype03f.getValue();
	}

	/**
	 * Setter for ptype03f attribute.
	 * @param ptype03f the new value of ptype03f
	 */
	public void setPtype03f(String ptype03f) {
		this.ptype03f.setValue(ptype03f);
	}
	/**
	 * Gets the reference for attribute ptype03a.
	 * @return the ptype03a attribute reference
	 */
	public ElementaryRangeReference getPtype03aReference() {
		return ptype03a.getReference();
	}

	/**
	 * Getter for ptype03a attribute.
	 * @return ptype03a attribute
	 */
	public String getPtype03a() {
		return ptype03a.getValue();
	}

	/**
	 * Setter for ptype03a attribute.
	 * @param ptype03a the new value of ptype03a
	 */
	public void setPtype03a(String ptype03a) {
		this.ptype03a.setValue(ptype03a);
	}
	/**
	 * Gets the reference for attribute ptype03i.
	 * @return the ptype03i attribute reference
	 */
	public ElementaryRangeReference getPtype03iReference() {
		return ptype03i.getReference();
	}

	/**
	 * Getter for ptype03i attribute.
	 * @return ptype03i attribute
	 */
	public String getPtype03i() {
		return ptype03i.getValue();
	}

	/**
	 * Setter for ptype03i attribute.
	 * @param ptype03i the new value of ptype03i
	 */
	public void setPtype03i(String ptype03i) {
		this.ptype03i.setValue(ptype03i);
	}
	/**
	 * Gets the reference for attribute paprv03l.
	 * @return the paprv03l attribute reference
	 */
	public ElementaryRangeReference getPaprv03lReference() {
		return paprv03l.getReference();
	}

	/**
	 * Getter for paprv03l attribute.
	 * @return paprv03l attribute
	 */
	public int getPaprv03l() {
		return paprv03l.getValue();
	}

	/**
	 * Setter for paprv03l attribute.
	 * @param paprv03l the new value of paprv03l
	 */
	public void setPaprv03l(int paprv03l) {
		this.paprv03l.setValue(paprv03l);
	}
	/**
	 * Gets the reference for attribute paprv03f.
	 * @return the paprv03f attribute reference
	 */
	public ElementaryRangeReference getPaprv03fReference() {
		return paprv03f.getReference();
	}

	/**
	 * Getter for paprv03f attribute.
	 * @return paprv03f attribute
	 */
	public String getPaprv03f() {
		return paprv03f.getValue();
	}

	/**
	 * Setter for paprv03f attribute.
	 * @param paprv03f the new value of paprv03f
	 */
	public void setPaprv03f(String paprv03f) {
		this.paprv03f.setValue(paprv03f);
	}
	/**
	 * Gets the reference for attribute paprv03a.
	 * @return the paprv03a attribute reference
	 */
	public ElementaryRangeReference getPaprv03aReference() {
		return paprv03a.getReference();
	}

	/**
	 * Getter for paprv03a attribute.
	 * @return paprv03a attribute
	 */
	public String getPaprv03a() {
		return paprv03a.getValue();
	}

	/**
	 * Setter for paprv03a attribute.
	 * @param paprv03a the new value of paprv03a
	 */
	public void setPaprv03a(String paprv03a) {
		this.paprv03a.setValue(paprv03a);
	}
	/**
	 * Gets the reference for attribute paprv03i.
	 * @return the paprv03i attribute reference
	 */
	public ElementaryRangeReference getPaprv03iReference() {
		return paprv03i.getReference();
	}

	/**
	 * Getter for paprv03i attribute.
	 * @return paprv03i attribute
	 */
	public String getPaprv03i() {
		return paprv03i.getValue();
	}

	/**
	 * Setter for paprv03i attribute.
	 * @param paprv03i the new value of paprv03i
	 */
	public void setPaprv03i(String paprv03i) {
		this.paprv03i.setValue(paprv03i);
	}
	/**
	 * Gets the reference for attribute pstat03l.
	 * @return the pstat03l attribute reference
	 */
	public ElementaryRangeReference getPstat03lReference() {
		return pstat03l.getReference();
	}

	/**
	 * Getter for pstat03l attribute.
	 * @return pstat03l attribute
	 */
	public int getPstat03l() {
		return pstat03l.getValue();
	}

	/**
	 * Setter for pstat03l attribute.
	 * @param pstat03l the new value of pstat03l
	 */
	public void setPstat03l(int pstat03l) {
		this.pstat03l.setValue(pstat03l);
	}
	/**
	 * Gets the reference for attribute pstat03f.
	 * @return the pstat03f attribute reference
	 */
	public ElementaryRangeReference getPstat03fReference() {
		return pstat03f.getReference();
	}

	/**
	 * Getter for pstat03f attribute.
	 * @return pstat03f attribute
	 */
	public String getPstat03f() {
		return pstat03f.getValue();
	}

	/**
	 * Setter for pstat03f attribute.
	 * @param pstat03f the new value of pstat03f
	 */
	public void setPstat03f(String pstat03f) {
		this.pstat03f.setValue(pstat03f);
	}
	/**
	 * Gets the reference for attribute pstat03a.
	 * @return the pstat03a attribute reference
	 */
	public ElementaryRangeReference getPstat03aReference() {
		return pstat03a.getReference();
	}

	/**
	 * Getter for pstat03a attribute.
	 * @return pstat03a attribute
	 */
	public String getPstat03a() {
		return pstat03a.getValue();
	}

	/**
	 * Setter for pstat03a attribute.
	 * @param pstat03a the new value of pstat03a
	 */
	public void setPstat03a(String pstat03a) {
		this.pstat03a.setValue(pstat03a);
	}
	/**
	 * Gets the reference for attribute pstat03i.
	 * @return the pstat03i attribute reference
	 */
	public ElementaryRangeReference getPstat03iReference() {
		return pstat03i.getReference();
	}

	/**
	 * Getter for pstat03i attribute.
	 * @return pstat03i attribute
	 */
	public String getPstat03i() {
		return pstat03i.getValue();
	}

	/**
	 * Setter for pstat03i attribute.
	 * @param pstat03i the new value of pstat03i
	 */
	public void setPstat03i(String pstat03i) {
		this.pstat03i.setValue(pstat03i);
	}
	/**
	 * Gets the reference for attribute pamt003l.
	 * @return the pamt003l attribute reference
	 */
	public ElementaryRangeReference getPamt003lReference() {
		return pamt003l.getReference();
	}

	/**
	 * Getter for pamt003l attribute.
	 * @return pamt003l attribute
	 */
	public int getPamt003l() {
		return pamt003l.getValue();
	}

	/**
	 * Setter for pamt003l attribute.
	 * @param pamt003l the new value of pamt003l
	 */
	public void setPamt003l(int pamt003l) {
		this.pamt003l.setValue(pamt003l);
	}
	/**
	 * Gets the reference for attribute pamt003f.
	 * @return the pamt003f attribute reference
	 */
	public ElementaryRangeReference getPamt003fReference() {
		return pamt003f.getReference();
	}

	/**
	 * Getter for pamt003f attribute.
	 * @return pamt003f attribute
	 */
	public String getPamt003f() {
		return pamt003f.getValue();
	}

	/**
	 * Setter for pamt003f attribute.
	 * @param pamt003f the new value of pamt003f
	 */
	public void setPamt003f(String pamt003f) {
		this.pamt003f.setValue(pamt003f);
	}
	/**
	 * Gets the reference for attribute pamt003a.
	 * @return the pamt003a attribute reference
	 */
	public ElementaryRangeReference getPamt003aReference() {
		return pamt003a.getReference();
	}

	/**
	 * Getter for pamt003a attribute.
	 * @return pamt003a attribute
	 */
	public String getPamt003a() {
		return pamt003a.getValue();
	}

	/**
	 * Setter for pamt003a attribute.
	 * @param pamt003a the new value of pamt003a
	 */
	public void setPamt003a(String pamt003a) {
		this.pamt003a.setValue(pamt003a);
	}
	/**
	 * Gets the reference for attribute pamt003i.
	 * @return the pamt003i attribute reference
	 */
	public ElementaryRangeReference getPamt003iReference() {
		return pamt003i.getReference();
	}

	/**
	 * Getter for pamt003i attribute.
	 * @return pamt003i attribute
	 */
	public String getPamt003i() {
		return pamt003i.getValue();
	}

	/**
	 * Setter for pamt003i attribute.
	 * @param pamt003i the new value of pamt003i
	 */
	public void setPamt003i(String pamt003i) {
		this.pamt003i.setValue(pamt003i);
	}
	/**
	 * Gets the reference for attribute sel0004l.
	 * @return the sel0004l attribute reference
	 */
	public ElementaryRangeReference getSel0004lReference() {
		return sel0004l.getReference();
	}

	/**
	 * Getter for sel0004l attribute.
	 * @return sel0004l attribute
	 */
	public int getSel0004l() {
		return sel0004l.getValue();
	}

	/**
	 * Setter for sel0004l attribute.
	 * @param sel0004l the new value of sel0004l
	 */
	public void setSel0004l(int sel0004l) {
		this.sel0004l.setValue(sel0004l);
	}
	/**
	 * Gets the reference for attribute sel0004f.
	 * @return the sel0004f attribute reference
	 */
	public ElementaryRangeReference getSel0004fReference() {
		return sel0004f.getReference();
	}

	/**
	 * Getter for sel0004f attribute.
	 * @return sel0004f attribute
	 */
	public String getSel0004f() {
		return sel0004f.getValue();
	}

	/**
	 * Setter for sel0004f attribute.
	 * @param sel0004f the new value of sel0004f
	 */
	public void setSel0004f(String sel0004f) {
		this.sel0004f.setValue(sel0004f);
	}
	/**
	 * Gets the reference for attribute sel0004a.
	 * @return the sel0004a attribute reference
	 */
	public ElementaryRangeReference getSel0004aReference() {
		return sel0004a.getReference();
	}

	/**
	 * Getter for sel0004a attribute.
	 * @return sel0004a attribute
	 */
	public String getSel0004a() {
		return sel0004a.getValue();
	}

	/**
	 * Setter for sel0004a attribute.
	 * @param sel0004a the new value of sel0004a
	 */
	public void setSel0004a(String sel0004a) {
		this.sel0004a.setValue(sel0004a);
	}
	/**
	 * Gets the reference for attribute sel0004i.
	 * @return the sel0004i attribute reference
	 */
	public ElementaryRangeReference getSel0004iReference() {
		return sel0004i.getReference();
	}

	/**
	 * Getter for sel0004i attribute.
	 * @return sel0004i attribute
	 */
	public String getSel0004i() {
		return sel0004i.getValue();
	}

	/**
	 * Setter for sel0004i attribute.
	 * @param sel0004i the new value of sel0004i
	 */
	public void setSel0004i(String sel0004i) {
		this.sel0004i.setValue(sel0004i);
	}
	/**
	 * Gets the reference for attribute trnid04l.
	 * @return the trnid04l attribute reference
	 */
	public ElementaryRangeReference getTrnid04lReference() {
		return trnid04l.getReference();
	}

	/**
	 * Getter for trnid04l attribute.
	 * @return trnid04l attribute
	 */
	public int getTrnid04l() {
		return trnid04l.getValue();
	}

	/**
	 * Setter for trnid04l attribute.
	 * @param trnid04l the new value of trnid04l
	 */
	public void setTrnid04l(int trnid04l) {
		this.trnid04l.setValue(trnid04l);
	}
	/**
	 * Gets the reference for attribute trnid04f.
	 * @return the trnid04f attribute reference
	 */
	public ElementaryRangeReference getTrnid04fReference() {
		return trnid04f.getReference();
	}

	/**
	 * Getter for trnid04f attribute.
	 * @return trnid04f attribute
	 */
	public String getTrnid04f() {
		return trnid04f.getValue();
	}

	/**
	 * Setter for trnid04f attribute.
	 * @param trnid04f the new value of trnid04f
	 */
	public void setTrnid04f(String trnid04f) {
		this.trnid04f.setValue(trnid04f);
	}
	/**
	 * Gets the reference for attribute trnid04a.
	 * @return the trnid04a attribute reference
	 */
	public ElementaryRangeReference getTrnid04aReference() {
		return trnid04a.getReference();
	}

	/**
	 * Getter for trnid04a attribute.
	 * @return trnid04a attribute
	 */
	public String getTrnid04a() {
		return trnid04a.getValue();
	}

	/**
	 * Setter for trnid04a attribute.
	 * @param trnid04a the new value of trnid04a
	 */
	public void setTrnid04a(String trnid04a) {
		this.trnid04a.setValue(trnid04a);
	}
	/**
	 * Gets the reference for attribute trnid04i.
	 * @return the trnid04i attribute reference
	 */
	public ElementaryRangeReference getTrnid04iReference() {
		return trnid04i.getReference();
	}

	/**
	 * Getter for trnid04i attribute.
	 * @return trnid04i attribute
	 */
	public String getTrnid04i() {
		return trnid04i.getValue();
	}

	/**
	 * Setter for trnid04i attribute.
	 * @param trnid04i the new value of trnid04i
	 */
	public void setTrnid04i(String trnid04i) {
		this.trnid04i.setValue(trnid04i);
	}
	/**
	 * Gets the reference for attribute pdate04l.
	 * @return the pdate04l attribute reference
	 */
	public ElementaryRangeReference getPdate04lReference() {
		return pdate04l.getReference();
	}

	/**
	 * Getter for pdate04l attribute.
	 * @return pdate04l attribute
	 */
	public int getPdate04l() {
		return pdate04l.getValue();
	}

	/**
	 * Setter for pdate04l attribute.
	 * @param pdate04l the new value of pdate04l
	 */
	public void setPdate04l(int pdate04l) {
		this.pdate04l.setValue(pdate04l);
	}
	/**
	 * Gets the reference for attribute pdate04f.
	 * @return the pdate04f attribute reference
	 */
	public ElementaryRangeReference getPdate04fReference() {
		return pdate04f.getReference();
	}

	/**
	 * Getter for pdate04f attribute.
	 * @return pdate04f attribute
	 */
	public String getPdate04f() {
		return pdate04f.getValue();
	}

	/**
	 * Setter for pdate04f attribute.
	 * @param pdate04f the new value of pdate04f
	 */
	public void setPdate04f(String pdate04f) {
		this.pdate04f.setValue(pdate04f);
	}
	/**
	 * Gets the reference for attribute pdate04a.
	 * @return the pdate04a attribute reference
	 */
	public ElementaryRangeReference getPdate04aReference() {
		return pdate04a.getReference();
	}

	/**
	 * Getter for pdate04a attribute.
	 * @return pdate04a attribute
	 */
	public String getPdate04a() {
		return pdate04a.getValue();
	}

	/**
	 * Setter for pdate04a attribute.
	 * @param pdate04a the new value of pdate04a
	 */
	public void setPdate04a(String pdate04a) {
		this.pdate04a.setValue(pdate04a);
	}
	/**
	 * Gets the reference for attribute pdate04i.
	 * @return the pdate04i attribute reference
	 */
	public ElementaryRangeReference getPdate04iReference() {
		return pdate04i.getReference();
	}

	/**
	 * Getter for pdate04i attribute.
	 * @return pdate04i attribute
	 */
	public String getPdate04i() {
		return pdate04i.getValue();
	}

	/**
	 * Setter for pdate04i attribute.
	 * @param pdate04i the new value of pdate04i
	 */
	public void setPdate04i(String pdate04i) {
		this.pdate04i.setValue(pdate04i);
	}
	/**
	 * Gets the reference for attribute ptime04l.
	 * @return the ptime04l attribute reference
	 */
	public ElementaryRangeReference getPtime04lReference() {
		return ptime04l.getReference();
	}

	/**
	 * Getter for ptime04l attribute.
	 * @return ptime04l attribute
	 */
	public int getPtime04l() {
		return ptime04l.getValue();
	}

	/**
	 * Setter for ptime04l attribute.
	 * @param ptime04l the new value of ptime04l
	 */
	public void setPtime04l(int ptime04l) {
		this.ptime04l.setValue(ptime04l);
	}
	/**
	 * Gets the reference for attribute ptime04f.
	 * @return the ptime04f attribute reference
	 */
	public ElementaryRangeReference getPtime04fReference() {
		return ptime04f.getReference();
	}

	/**
	 * Getter for ptime04f attribute.
	 * @return ptime04f attribute
	 */
	public String getPtime04f() {
		return ptime04f.getValue();
	}

	/**
	 * Setter for ptime04f attribute.
	 * @param ptime04f the new value of ptime04f
	 */
	public void setPtime04f(String ptime04f) {
		this.ptime04f.setValue(ptime04f);
	}
	/**
	 * Gets the reference for attribute ptime04a.
	 * @return the ptime04a attribute reference
	 */
	public ElementaryRangeReference getPtime04aReference() {
		return ptime04a.getReference();
	}

	/**
	 * Getter for ptime04a attribute.
	 * @return ptime04a attribute
	 */
	public String getPtime04a() {
		return ptime04a.getValue();
	}

	/**
	 * Setter for ptime04a attribute.
	 * @param ptime04a the new value of ptime04a
	 */
	public void setPtime04a(String ptime04a) {
		this.ptime04a.setValue(ptime04a);
	}
	/**
	 * Gets the reference for attribute ptime04i.
	 * @return the ptime04i attribute reference
	 */
	public ElementaryRangeReference getPtime04iReference() {
		return ptime04i.getReference();
	}

	/**
	 * Getter for ptime04i attribute.
	 * @return ptime04i attribute
	 */
	public String getPtime04i() {
		return ptime04i.getValue();
	}

	/**
	 * Setter for ptime04i attribute.
	 * @param ptime04i the new value of ptime04i
	 */
	public void setPtime04i(String ptime04i) {
		this.ptime04i.setValue(ptime04i);
	}
	/**
	 * Gets the reference for attribute ptype04l.
	 * @return the ptype04l attribute reference
	 */
	public ElementaryRangeReference getPtype04lReference() {
		return ptype04l.getReference();
	}

	/**
	 * Getter for ptype04l attribute.
	 * @return ptype04l attribute
	 */
	public int getPtype04l() {
		return ptype04l.getValue();
	}

	/**
	 * Setter for ptype04l attribute.
	 * @param ptype04l the new value of ptype04l
	 */
	public void setPtype04l(int ptype04l) {
		this.ptype04l.setValue(ptype04l);
	}
	/**
	 * Gets the reference for attribute ptype04f.
	 * @return the ptype04f attribute reference
	 */
	public ElementaryRangeReference getPtype04fReference() {
		return ptype04f.getReference();
	}

	/**
	 * Getter for ptype04f attribute.
	 * @return ptype04f attribute
	 */
	public String getPtype04f() {
		return ptype04f.getValue();
	}

	/**
	 * Setter for ptype04f attribute.
	 * @param ptype04f the new value of ptype04f
	 */
	public void setPtype04f(String ptype04f) {
		this.ptype04f.setValue(ptype04f);
	}
	/**
	 * Gets the reference for attribute ptype04a.
	 * @return the ptype04a attribute reference
	 */
	public ElementaryRangeReference getPtype04aReference() {
		return ptype04a.getReference();
	}

	/**
	 * Getter for ptype04a attribute.
	 * @return ptype04a attribute
	 */
	public String getPtype04a() {
		return ptype04a.getValue();
	}

	/**
	 * Setter for ptype04a attribute.
	 * @param ptype04a the new value of ptype04a
	 */
	public void setPtype04a(String ptype04a) {
		this.ptype04a.setValue(ptype04a);
	}
	/**
	 * Gets the reference for attribute ptype04i.
	 * @return the ptype04i attribute reference
	 */
	public ElementaryRangeReference getPtype04iReference() {
		return ptype04i.getReference();
	}

	/**
	 * Getter for ptype04i attribute.
	 * @return ptype04i attribute
	 */
	public String getPtype04i() {
		return ptype04i.getValue();
	}

	/**
	 * Setter for ptype04i attribute.
	 * @param ptype04i the new value of ptype04i
	 */
	public void setPtype04i(String ptype04i) {
		this.ptype04i.setValue(ptype04i);
	}
	/**
	 * Gets the reference for attribute paprv04l.
	 * @return the paprv04l attribute reference
	 */
	public ElementaryRangeReference getPaprv04lReference() {
		return paprv04l.getReference();
	}

	/**
	 * Getter for paprv04l attribute.
	 * @return paprv04l attribute
	 */
	public int getPaprv04l() {
		return paprv04l.getValue();
	}

	/**
	 * Setter for paprv04l attribute.
	 * @param paprv04l the new value of paprv04l
	 */
	public void setPaprv04l(int paprv04l) {
		this.paprv04l.setValue(paprv04l);
	}
	/**
	 * Gets the reference for attribute paprv04f.
	 * @return the paprv04f attribute reference
	 */
	public ElementaryRangeReference getPaprv04fReference() {
		return paprv04f.getReference();
	}

	/**
	 * Getter for paprv04f attribute.
	 * @return paprv04f attribute
	 */
	public String getPaprv04f() {
		return paprv04f.getValue();
	}

	/**
	 * Setter for paprv04f attribute.
	 * @param paprv04f the new value of paprv04f
	 */
	public void setPaprv04f(String paprv04f) {
		this.paprv04f.setValue(paprv04f);
	}
	/**
	 * Gets the reference for attribute paprv04a.
	 * @return the paprv04a attribute reference
	 */
	public ElementaryRangeReference getPaprv04aReference() {
		return paprv04a.getReference();
	}

	/**
	 * Getter for paprv04a attribute.
	 * @return paprv04a attribute
	 */
	public String getPaprv04a() {
		return paprv04a.getValue();
	}

	/**
	 * Setter for paprv04a attribute.
	 * @param paprv04a the new value of paprv04a
	 */
	public void setPaprv04a(String paprv04a) {
		this.paprv04a.setValue(paprv04a);
	}
	/**
	 * Gets the reference for attribute paprv04i.
	 * @return the paprv04i attribute reference
	 */
	public ElementaryRangeReference getPaprv04iReference() {
		return paprv04i.getReference();
	}

	/**
	 * Getter for paprv04i attribute.
	 * @return paprv04i attribute
	 */
	public String getPaprv04i() {
		return paprv04i.getValue();
	}

	/**
	 * Setter for paprv04i attribute.
	 * @param paprv04i the new value of paprv04i
	 */
	public void setPaprv04i(String paprv04i) {
		this.paprv04i.setValue(paprv04i);
	}
	/**
	 * Gets the reference for attribute pstat04l.
	 * @return the pstat04l attribute reference
	 */
	public ElementaryRangeReference getPstat04lReference() {
		return pstat04l.getReference();
	}

	/**
	 * Getter for pstat04l attribute.
	 * @return pstat04l attribute
	 */
	public int getPstat04l() {
		return pstat04l.getValue();
	}

	/**
	 * Setter for pstat04l attribute.
	 * @param pstat04l the new value of pstat04l
	 */
	public void setPstat04l(int pstat04l) {
		this.pstat04l.setValue(pstat04l);
	}
	/**
	 * Gets the reference for attribute pstat04f.
	 * @return the pstat04f attribute reference
	 */
	public ElementaryRangeReference getPstat04fReference() {
		return pstat04f.getReference();
	}

	/**
	 * Getter for pstat04f attribute.
	 * @return pstat04f attribute
	 */
	public String getPstat04f() {
		return pstat04f.getValue();
	}

	/**
	 * Setter for pstat04f attribute.
	 * @param pstat04f the new value of pstat04f
	 */
	public void setPstat04f(String pstat04f) {
		this.pstat04f.setValue(pstat04f);
	}
	/**
	 * Gets the reference for attribute pstat04a.
	 * @return the pstat04a attribute reference
	 */
	public ElementaryRangeReference getPstat04aReference() {
		return pstat04a.getReference();
	}

	/**
	 * Getter for pstat04a attribute.
	 * @return pstat04a attribute
	 */
	public String getPstat04a() {
		return pstat04a.getValue();
	}

	/**
	 * Setter for pstat04a attribute.
	 * @param pstat04a the new value of pstat04a
	 */
	public void setPstat04a(String pstat04a) {
		this.pstat04a.setValue(pstat04a);
	}
	/**
	 * Gets the reference for attribute pstat04i.
	 * @return the pstat04i attribute reference
	 */
	public ElementaryRangeReference getPstat04iReference() {
		return pstat04i.getReference();
	}

	/**
	 * Getter for pstat04i attribute.
	 * @return pstat04i attribute
	 */
	public String getPstat04i() {
		return pstat04i.getValue();
	}

	/**
	 * Setter for pstat04i attribute.
	 * @param pstat04i the new value of pstat04i
	 */
	public void setPstat04i(String pstat04i) {
		this.pstat04i.setValue(pstat04i);
	}
	/**
	 * Gets the reference for attribute pamt004l.
	 * @return the pamt004l attribute reference
	 */
	public ElementaryRangeReference getPamt004lReference() {
		return pamt004l.getReference();
	}

	/**
	 * Getter for pamt004l attribute.
	 * @return pamt004l attribute
	 */
	public int getPamt004l() {
		return pamt004l.getValue();
	}

	/**
	 * Setter for pamt004l attribute.
	 * @param pamt004l the new value of pamt004l
	 */
	public void setPamt004l(int pamt004l) {
		this.pamt004l.setValue(pamt004l);
	}
	/**
	 * Gets the reference for attribute pamt004f.
	 * @return the pamt004f attribute reference
	 */
	public ElementaryRangeReference getPamt004fReference() {
		return pamt004f.getReference();
	}

	/**
	 * Getter for pamt004f attribute.
	 * @return pamt004f attribute
	 */
	public String getPamt004f() {
		return pamt004f.getValue();
	}

	/**
	 * Setter for pamt004f attribute.
	 * @param pamt004f the new value of pamt004f
	 */
	public void setPamt004f(String pamt004f) {
		this.pamt004f.setValue(pamt004f);
	}
	/**
	 * Gets the reference for attribute pamt004a.
	 * @return the pamt004a attribute reference
	 */
	public ElementaryRangeReference getPamt004aReference() {
		return pamt004a.getReference();
	}

	/**
	 * Getter for pamt004a attribute.
	 * @return pamt004a attribute
	 */
	public String getPamt004a() {
		return pamt004a.getValue();
	}

	/**
	 * Setter for pamt004a attribute.
	 * @param pamt004a the new value of pamt004a
	 */
	public void setPamt004a(String pamt004a) {
		this.pamt004a.setValue(pamt004a);
	}
	/**
	 * Gets the reference for attribute pamt004i.
	 * @return the pamt004i attribute reference
	 */
	public ElementaryRangeReference getPamt004iReference() {
		return pamt004i.getReference();
	}

	/**
	 * Getter for pamt004i attribute.
	 * @return pamt004i attribute
	 */
	public String getPamt004i() {
		return pamt004i.getValue();
	}

	/**
	 * Setter for pamt004i attribute.
	 * @param pamt004i the new value of pamt004i
	 */
	public void setPamt004i(String pamt004i) {
		this.pamt004i.setValue(pamt004i);
	}
	/**
	 * Gets the reference for attribute trnid05l.
	 * @return the trnid05l attribute reference
	 */
	public ElementaryRangeReference getTrnid05lReference() {
		return trnid05l.getReference();
	}

	/**
	 * Getter for trnid05l attribute.
	 * @return trnid05l attribute
	 */
	public int getTrnid05l() {
		return trnid05l.getValue();
	}

	/**
	 * Setter for trnid05l attribute.
	 * @param trnid05l the new value of trnid05l
	 */
	public void setTrnid05l(int trnid05l) {
		this.trnid05l.setValue(trnid05l);
	}
	/**
	 * Gets the reference for attribute trnid05f.
	 * @return the trnid05f attribute reference
	 */
	public ElementaryRangeReference getTrnid05fReference() {
		return trnid05f.getReference();
	}

	/**
	 * Getter for trnid05f attribute.
	 * @return trnid05f attribute
	 */
	public String getTrnid05f() {
		return trnid05f.getValue();
	}

	/**
	 * Setter for trnid05f attribute.
	 * @param trnid05f the new value of trnid05f
	 */
	public void setTrnid05f(String trnid05f) {
		this.trnid05f.setValue(trnid05f);
	}
	/**
	 * Gets the reference for attribute trnid05a.
	 * @return the trnid05a attribute reference
	 */
	public ElementaryRangeReference getTrnid05aReference() {
		return trnid05a.getReference();
	}

	/**
	 * Getter for trnid05a attribute.
	 * @return trnid05a attribute
	 */
	public String getTrnid05a() {
		return trnid05a.getValue();
	}

	/**
	 * Setter for trnid05a attribute.
	 * @param trnid05a the new value of trnid05a
	 */
	public void setTrnid05a(String trnid05a) {
		this.trnid05a.setValue(trnid05a);
	}
	/**
	 * Gets the reference for attribute trnid05i.
	 * @return the trnid05i attribute reference
	 */
	public ElementaryRangeReference getTrnid05iReference() {
		return trnid05i.getReference();
	}

	/**
	 * Getter for trnid05i attribute.
	 * @return trnid05i attribute
	 */
	public String getTrnid05i() {
		return trnid05i.getValue();
	}

	/**
	 * Setter for trnid05i attribute.
	 * @param trnid05i the new value of trnid05i
	 */
	public void setTrnid05i(String trnid05i) {
		this.trnid05i.setValue(trnid05i);
	}
	/**
	 * Gets the reference for attribute pdate05l.
	 * @return the pdate05l attribute reference
	 */
	public ElementaryRangeReference getPdate05lReference() {
		return pdate05l.getReference();
	}

	/**
	 * Getter for pdate05l attribute.
	 * @return pdate05l attribute
	 */
	public int getPdate05l() {
		return pdate05l.getValue();
	}

	/**
	 * Setter for pdate05l attribute.
	 * @param pdate05l the new value of pdate05l
	 */
	public void setPdate05l(int pdate05l) {
		this.pdate05l.setValue(pdate05l);
	}
	/**
	 * Gets the reference for attribute pdate05f.
	 * @return the pdate05f attribute reference
	 */
	public ElementaryRangeReference getPdate05fReference() {
		return pdate05f.getReference();
	}

	/**
	 * Getter for pdate05f attribute.
	 * @return pdate05f attribute
	 */
	public String getPdate05f() {
		return pdate05f.getValue();
	}

	/**
	 * Setter for pdate05f attribute.
	 * @param pdate05f the new value of pdate05f
	 */
	public void setPdate05f(String pdate05f) {
		this.pdate05f.setValue(pdate05f);
	}
	/**
	 * Gets the reference for attribute pdate05a.
	 * @return the pdate05a attribute reference
	 */
	public ElementaryRangeReference getPdate05aReference() {
		return pdate05a.getReference();
	}

	/**
	 * Getter for pdate05a attribute.
	 * @return pdate05a attribute
	 */
	public String getPdate05a() {
		return pdate05a.getValue();
	}

	/**
	 * Setter for pdate05a attribute.
	 * @param pdate05a the new value of pdate05a
	 */
	public void setPdate05a(String pdate05a) {
		this.pdate05a.setValue(pdate05a);
	}
	/**
	 * Gets the reference for attribute pdate05i.
	 * @return the pdate05i attribute reference
	 */
	public ElementaryRangeReference getPdate05iReference() {
		return pdate05i.getReference();
	}

	/**
	 * Getter for pdate05i attribute.
	 * @return pdate05i attribute
	 */
	public String getPdate05i() {
		return pdate05i.getValue();
	}

	/**
	 * Setter for pdate05i attribute.
	 * @param pdate05i the new value of pdate05i
	 */
	public void setPdate05i(String pdate05i) {
		this.pdate05i.setValue(pdate05i);
	}
	/**
	 * Gets the reference for attribute ptime05l.
	 * @return the ptime05l attribute reference
	 */
	public ElementaryRangeReference getPtime05lReference() {
		return ptime05l.getReference();
	}

	/**
	 * Getter for ptime05l attribute.
	 * @return ptime05l attribute
	 */
	public int getPtime05l() {
		return ptime05l.getValue();
	}

	/**
	 * Setter for ptime05l attribute.
	 * @param ptime05l the new value of ptime05l
	 */
	public void setPtime05l(int ptime05l) {
		this.ptime05l.setValue(ptime05l);
	}
	/**
	 * Gets the reference for attribute ptime05f.
	 * @return the ptime05f attribute reference
	 */
	public ElementaryRangeReference getPtime05fReference() {
		return ptime05f.getReference();
	}

	/**
	 * Getter for ptime05f attribute.
	 * @return ptime05f attribute
	 */
	public String getPtime05f() {
		return ptime05f.getValue();
	}

	/**
	 * Setter for ptime05f attribute.
	 * @param ptime05f the new value of ptime05f
	 */
	public void setPtime05f(String ptime05f) {
		this.ptime05f.setValue(ptime05f);
	}
	/**
	 * Gets the reference for attribute ptime05a.
	 * @return the ptime05a attribute reference
	 */
	public ElementaryRangeReference getPtime05aReference() {
		return ptime05a.getReference();
	}

	/**
	 * Getter for ptime05a attribute.
	 * @return ptime05a attribute
	 */
	public String getPtime05a() {
		return ptime05a.getValue();
	}

	/**
	 * Setter for ptime05a attribute.
	 * @param ptime05a the new value of ptime05a
	 */
	public void setPtime05a(String ptime05a) {
		this.ptime05a.setValue(ptime05a);
	}
	/**
	 * Gets the reference for attribute ptime05i.
	 * @return the ptime05i attribute reference
	 */
	public ElementaryRangeReference getPtime05iReference() {
		return ptime05i.getReference();
	}

	/**
	 * Getter for ptime05i attribute.
	 * @return ptime05i attribute
	 */
	public String getPtime05i() {
		return ptime05i.getValue();
	}

	/**
	 * Setter for ptime05i attribute.
	 * @param ptime05i the new value of ptime05i
	 */
	public void setPtime05i(String ptime05i) {
		this.ptime05i.setValue(ptime05i);
	}
	/**
	 * Gets the reference for attribute ptype05l.
	 * @return the ptype05l attribute reference
	 */
	public ElementaryRangeReference getPtype05lReference() {
		return ptype05l.getReference();
	}

	/**
	 * Getter for ptype05l attribute.
	 * @return ptype05l attribute
	 */
	public int getPtype05l() {
		return ptype05l.getValue();
	}

	/**
	 * Setter for ptype05l attribute.
	 * @param ptype05l the new value of ptype05l
	 */
	public void setPtype05l(int ptype05l) {
		this.ptype05l.setValue(ptype05l);
	}
	/**
	 * Gets the reference for attribute ptype05f.
	 * @return the ptype05f attribute reference
	 */
	public ElementaryRangeReference getPtype05fReference() {
		return ptype05f.getReference();
	}

	/**
	 * Getter for ptype05f attribute.
	 * @return ptype05f attribute
	 */
	public String getPtype05f() {
		return ptype05f.getValue();
	}

	/**
	 * Setter for ptype05f attribute.
	 * @param ptype05f the new value of ptype05f
	 */
	public void setPtype05f(String ptype05f) {
		this.ptype05f.setValue(ptype05f);
	}
	/**
	 * Gets the reference for attribute ptype05a.
	 * @return the ptype05a attribute reference
	 */
	public ElementaryRangeReference getPtype05aReference() {
		return ptype05a.getReference();
	}

	/**
	 * Getter for ptype05a attribute.
	 * @return ptype05a attribute
	 */
	public String getPtype05a() {
		return ptype05a.getValue();
	}

	/**
	 * Setter for ptype05a attribute.
	 * @param ptype05a the new value of ptype05a
	 */
	public void setPtype05a(String ptype05a) {
		this.ptype05a.setValue(ptype05a);
	}
	/**
	 * Gets the reference for attribute ptype05i.
	 * @return the ptype05i attribute reference
	 */
	public ElementaryRangeReference getPtype05iReference() {
		return ptype05i.getReference();
	}

	/**
	 * Getter for ptype05i attribute.
	 * @return ptype05i attribute
	 */
	public String getPtype05i() {
		return ptype05i.getValue();
	}

	/**
	 * Setter for ptype05i attribute.
	 * @param ptype05i the new value of ptype05i
	 */
	public void setPtype05i(String ptype05i) {
		this.ptype05i.setValue(ptype05i);
	}
	/**
	 * Gets the reference for attribute paprv05l.
	 * @return the paprv05l attribute reference
	 */
	public ElementaryRangeReference getPaprv05lReference() {
		return paprv05l.getReference();
	}

	/**
	 * Getter for paprv05l attribute.
	 * @return paprv05l attribute
	 */
	public int getPaprv05l() {
		return paprv05l.getValue();
	}

	/**
	 * Setter for paprv05l attribute.
	 * @param paprv05l the new value of paprv05l
	 */
	public void setPaprv05l(int paprv05l) {
		this.paprv05l.setValue(paprv05l);
	}
	/**
	 * Gets the reference for attribute paprv05f.
	 * @return the paprv05f attribute reference
	 */
	public ElementaryRangeReference getPaprv05fReference() {
		return paprv05f.getReference();
	}

	/**
	 * Getter for paprv05f attribute.
	 * @return paprv05f attribute
	 */
	public String getPaprv05f() {
		return paprv05f.getValue();
	}

	/**
	 * Setter for paprv05f attribute.
	 * @param paprv05f the new value of paprv05f
	 */
	public void setPaprv05f(String paprv05f) {
		this.paprv05f.setValue(paprv05f);
	}
	/**
	 * Gets the reference for attribute paprv05a.
	 * @return the paprv05a attribute reference
	 */
	public ElementaryRangeReference getPaprv05aReference() {
		return paprv05a.getReference();
	}

	/**
	 * Getter for paprv05a attribute.
	 * @return paprv05a attribute
	 */
	public String getPaprv05a() {
		return paprv05a.getValue();
	}

	/**
	 * Setter for paprv05a attribute.
	 * @param paprv05a the new value of paprv05a
	 */
	public void setPaprv05a(String paprv05a) {
		this.paprv05a.setValue(paprv05a);
	}
	/**
	 * Gets the reference for attribute paprv05i.
	 * @return the paprv05i attribute reference
	 */
	public ElementaryRangeReference getPaprv05iReference() {
		return paprv05i.getReference();
	}

	/**
	 * Getter for paprv05i attribute.
	 * @return paprv05i attribute
	 */
	public String getPaprv05i() {
		return paprv05i.getValue();
	}

	/**
	 * Setter for paprv05i attribute.
	 * @param paprv05i the new value of paprv05i
	 */
	public void setPaprv05i(String paprv05i) {
		this.paprv05i.setValue(paprv05i);
	}
	/**
	 * Gets the reference for attribute pstat05l.
	 * @return the pstat05l attribute reference
	 */
	public ElementaryRangeReference getPstat05lReference() {
		return pstat05l.getReference();
	}

	/**
	 * Getter for pstat05l attribute.
	 * @return pstat05l attribute
	 */
	public int getPstat05l() {
		return pstat05l.getValue();
	}

	/**
	 * Setter for pstat05l attribute.
	 * @param pstat05l the new value of pstat05l
	 */
	public void setPstat05l(int pstat05l) {
		this.pstat05l.setValue(pstat05l);
	}
	/**
	 * Gets the reference for attribute pstat05f.
	 * @return the pstat05f attribute reference
	 */
	public ElementaryRangeReference getPstat05fReference() {
		return pstat05f.getReference();
	}

	/**
	 * Getter for pstat05f attribute.
	 * @return pstat05f attribute
	 */
	public String getPstat05f() {
		return pstat05f.getValue();
	}

	/**
	 * Setter for pstat05f attribute.
	 * @param pstat05f the new value of pstat05f
	 */
	public void setPstat05f(String pstat05f) {
		this.pstat05f.setValue(pstat05f);
	}
	/**
	 * Gets the reference for attribute pstat05a.
	 * @return the pstat05a attribute reference
	 */
	public ElementaryRangeReference getPstat05aReference() {
		return pstat05a.getReference();
	}

	/**
	 * Getter for pstat05a attribute.
	 * @return pstat05a attribute
	 */
	public String getPstat05a() {
		return pstat05a.getValue();
	}

	/**
	 * Setter for pstat05a attribute.
	 * @param pstat05a the new value of pstat05a
	 */
	public void setPstat05a(String pstat05a) {
		this.pstat05a.setValue(pstat05a);
	}
	/**
	 * Gets the reference for attribute pstat05i.
	 * @return the pstat05i attribute reference
	 */
	public ElementaryRangeReference getPstat05iReference() {
		return pstat05i.getReference();
	}

	/**
	 * Getter for pstat05i attribute.
	 * @return pstat05i attribute
	 */
	public String getPstat05i() {
		return pstat05i.getValue();
	}

	/**
	 * Setter for pstat05i attribute.
	 * @param pstat05i the new value of pstat05i
	 */
	public void setPstat05i(String pstat05i) {
		this.pstat05i.setValue(pstat05i);
	}
	/**
	 * Gets the reference for attribute pamt005l.
	 * @return the pamt005l attribute reference
	 */
	public ElementaryRangeReference getPamt005lReference() {
		return pamt005l.getReference();
	}

	/**
	 * Getter for pamt005l attribute.
	 * @return pamt005l attribute
	 */
	public int getPamt005l() {
		return pamt005l.getValue();
	}

	/**
	 * Setter for pamt005l attribute.
	 * @param pamt005l the new value of pamt005l
	 */
	public void setPamt005l(int pamt005l) {
		this.pamt005l.setValue(pamt005l);
	}
	/**
	 * Gets the reference for attribute pamt005f.
	 * @return the pamt005f attribute reference
	 */
	public ElementaryRangeReference getPamt005fReference() {
		return pamt005f.getReference();
	}

	/**
	 * Getter for pamt005f attribute.
	 * @return pamt005f attribute
	 */
	public String getPamt005f() {
		return pamt005f.getValue();
	}

	/**
	 * Setter for pamt005f attribute.
	 * @param pamt005f the new value of pamt005f
	 */
	public void setPamt005f(String pamt005f) {
		this.pamt005f.setValue(pamt005f);
	}
	/**
	 * Gets the reference for attribute pamt005a.
	 * @return the pamt005a attribute reference
	 */
	public ElementaryRangeReference getPamt005aReference() {
		return pamt005a.getReference();
	}

	/**
	 * Getter for pamt005a attribute.
	 * @return pamt005a attribute
	 */
	public String getPamt005a() {
		return pamt005a.getValue();
	}

	/**
	 * Setter for pamt005a attribute.
	 * @param pamt005a the new value of pamt005a
	 */
	public void setPamt005a(String pamt005a) {
		this.pamt005a.setValue(pamt005a);
	}
	/**
	 * Gets the reference for attribute pamt005i.
	 * @return the pamt005i attribute reference
	 */
	public ElementaryRangeReference getPamt005iReference() {
		return pamt005i.getReference();
	}

	/**
	 * Getter for pamt005i attribute.
	 * @return pamt005i attribute
	 */
	public String getPamt005i() {
		return pamt005i.getValue();
	}

	/**
	 * Setter for pamt005i attribute.
	 * @param pamt005i the new value of pamt005i
	 */
	public void setPamt005i(String pamt005i) {
		this.pamt005i.setValue(pamt005i);
	}
	/**
	 * Gets the reference for attribute sel0005l.
	 * @return the sel0005l attribute reference
	 */
	public ElementaryRangeReference getSel0005lReference() {
		return sel0005l.getReference();
	}

	/**
	 * Getter for sel0005l attribute.
	 * @return sel0005l attribute
	 */
	public int getSel0005l() {
		return sel0005l.getValue();
	}

	/**
	 * Setter for sel0005l attribute.
	 * @param sel0005l the new value of sel0005l
	 */
	public void setSel0005l(int sel0005l) {
		this.sel0005l.setValue(sel0005l);
	}
	/**
	 * Gets the reference for attribute sel0005f.
	 * @return the sel0005f attribute reference
	 */
	public ElementaryRangeReference getSel0005fReference() {
		return sel0005f.getReference();
	}

	/**
	 * Getter for sel0005f attribute.
	 * @return sel0005f attribute
	 */
	public String getSel0005f() {
		return sel0005f.getValue();
	}

	/**
	 * Setter for sel0005f attribute.
	 * @param sel0005f the new value of sel0005f
	 */
	public void setSel0005f(String sel0005f) {
		this.sel0005f.setValue(sel0005f);
	}
	/**
	 * Gets the reference for attribute sel0005a.
	 * @return the sel0005a attribute reference
	 */
	public ElementaryRangeReference getSel0005aReference() {
		return sel0005a.getReference();
	}

	/**
	 * Getter for sel0005a attribute.
	 * @return sel0005a attribute
	 */
	public String getSel0005a() {
		return sel0005a.getValue();
	}

	/**
	 * Setter for sel0005a attribute.
	 * @param sel0005a the new value of sel0005a
	 */
	public void setSel0005a(String sel0005a) {
		this.sel0005a.setValue(sel0005a);
	}
	/**
	 * Gets the reference for attribute sel0005i.
	 * @return the sel0005i attribute reference
	 */
	public ElementaryRangeReference getSel0005iReference() {
		return sel0005i.getReference();
	}

	/**
	 * Getter for sel0005i attribute.
	 * @return sel0005i attribute
	 */
	public String getSel0005i() {
		return sel0005i.getValue();
	}

	/**
	 * Setter for sel0005i attribute.
	 * @param sel0005i the new value of sel0005i
	 */
	public void setSel0005i(String sel0005i) {
		this.sel0005i.setValue(sel0005i);
	}
	/**
	 * Gets the reference for attribute errmsgl.
	 * @return the errmsgl attribute reference
	 */
	public ElementaryRangeReference getErrmsglReference() {
		return errmsgl.getReference();
	}

	/**
	 * Getter for errmsgl attribute.
	 * @return errmsgl attribute
	 */
	public int getErrmsgl() {
		return errmsgl.getValue();
	}

	/**
	 * Setter for errmsgl attribute.
	 * @param errmsgl the new value of errmsgl
	 */
	public void setErrmsgl(int errmsgl) {
		this.errmsgl.setValue(errmsgl);
	}
	/**
	 * Gets the reference for attribute errmsgf.
	 * @return the errmsgf attribute reference
	 */
	public ElementaryRangeReference getErrmsgfReference() {
		return errmsgf.getReference();
	}

	/**
	 * Getter for errmsgf attribute.
	 * @return errmsgf attribute
	 */
	public String getErrmsgf() {
		return errmsgf.getValue();
	}

	/**
	 * Setter for errmsgf attribute.
	 * @param errmsgf the new value of errmsgf
	 */
	public void setErrmsgf(String errmsgf) {
		this.errmsgf.setValue(errmsgf);
	}
	/**
	 * Gets the reference for attribute errmsga.
	 * @return the errmsga attribute reference
	 */
	public ElementaryRangeReference getErrmsgaReference() {
		return errmsga.getReference();
	}

	/**
	 * Getter for errmsga attribute.
	 * @return errmsga attribute
	 */
	public String getErrmsga() {
		return errmsga.getValue();
	}

	/**
	 * Setter for errmsga attribute.
	 * @param errmsga the new value of errmsga
	 */
	public void setErrmsga(String errmsga) {
		this.errmsga.setValue(errmsga);
	}
	/**
	 * Gets the reference for attribute errmsgi.
	 * @return the errmsgi attribute reference
	 */
	public ElementaryRangeReference getErrmsgiReference() {
		return errmsgi.getReference();
	}

	/**
	 * Getter for errmsgi attribute.
	 * @return errmsgi attribute
	 */
	public String getErrmsgi() {
		return errmsgi.getValue();
	}

	/**
	 * Setter for errmsgi attribute.
	 * @param errmsgi the new value of errmsgi
	 */
	public void setErrmsgi(String errmsgi) {
		this.errmsgi.setValue(errmsgi);
	}
	
	/**
	 * Gets the reference for attribute copau0ao.
	 * @return the copau0ao attribute reference
	 */
	public RangeReference getCopau0aoReference() {
		return copau0ao.getReference();
	}	
				
	/**
	 * Setter for copau0ao .
	 */
   	public void setCopau0ao(RangeReference reference) {
       	copau0ao.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute trnnamec.
	 * @return the trnnamec attribute reference
	 */
	public ElementaryRangeReference getTrnnamecReference() {
		return trnnamec.getReference();
	}

	/**
	 * Getter for trnnamec attribute.
	 * @return trnnamec attribute
	 */
	public String getTrnnamec() {
		return trnnamec.getValue();
	}

	/**
	 * Setter for trnnamec attribute.
	 * @param trnnamec the new value of trnnamec
	 */
	public void setTrnnamec(String trnnamec) {
		this.trnnamec.setValue(trnnamec);
	}
	/**
	 * Gets the reference for attribute trnnamep.
	 * @return the trnnamep attribute reference
	 */
	public ElementaryRangeReference getTrnnamepReference() {
		return trnnamep.getReference();
	}

	/**
	 * Getter for trnnamep attribute.
	 * @return trnnamep attribute
	 */
	public String getTrnnamep() {
		return trnnamep.getValue();
	}

	/**
	 * Setter for trnnamep attribute.
	 * @param trnnamep the new value of trnnamep
	 */
	public void setTrnnamep(String trnnamep) {
		this.trnnamep.setValue(trnnamep);
	}
	/**
	 * Gets the reference for attribute trnnameh.
	 * @return the trnnameh attribute reference
	 */
	public ElementaryRangeReference getTrnnamehReference() {
		return trnnameh.getReference();
	}

	/**
	 * Getter for trnnameh attribute.
	 * @return trnnameh attribute
	 */
	public String getTrnnameh() {
		return trnnameh.getValue();
	}

	/**
	 * Setter for trnnameh attribute.
	 * @param trnnameh the new value of trnnameh
	 */
	public void setTrnnameh(String trnnameh) {
		this.trnnameh.setValue(trnnameh);
	}
	/**
	 * Gets the reference for attribute trnnamev.
	 * @return the trnnamev attribute reference
	 */
	public ElementaryRangeReference getTrnnamevReference() {
		return trnnamev.getReference();
	}

	/**
	 * Getter for trnnamev attribute.
	 * @return trnnamev attribute
	 */
	public String getTrnnamev() {
		return trnnamev.getValue();
	}

	/**
	 * Setter for trnnamev attribute.
	 * @param trnnamev the new value of trnnamev
	 */
	public void setTrnnamev(String trnnamev) {
		this.trnnamev.setValue(trnnamev);
	}
	/**
	 * Gets the reference for attribute trnnameo.
	 * @return the trnnameo attribute reference
	 */
	public ElementaryRangeReference getTrnnameoReference() {
		return trnnameo.getReference();
	}

	/**
	 * Getter for trnnameo attribute.
	 * @return trnnameo attribute
	 */
	public String getTrnnameo() {
		return trnnameo.getValue();
	}

	/**
	 * Setter for trnnameo attribute.
	 * @param trnnameo the new value of trnnameo
	 */
	public void setTrnnameo(String trnnameo) {
		this.trnnameo.setValue(trnnameo);
	}
	/**
	 * Gets the reference for attribute title01c.
	 * @return the title01c attribute reference
	 */
	public ElementaryRangeReference getTitle01cReference() {
		return title01c.getReference();
	}

	/**
	 * Getter for title01c attribute.
	 * @return title01c attribute
	 */
	public String getTitle01c() {
		return title01c.getValue();
	}

	/**
	 * Setter for title01c attribute.
	 * @param title01c the new value of title01c
	 */
	public void setTitle01c(String title01c) {
		this.title01c.setValue(title01c);
	}
	/**
	 * Gets the reference for attribute title01p.
	 * @return the title01p attribute reference
	 */
	public ElementaryRangeReference getTitle01pReference() {
		return title01p.getReference();
	}

	/**
	 * Getter for title01p attribute.
	 * @return title01p attribute
	 */
	public String getTitle01p() {
		return title01p.getValue();
	}

	/**
	 * Setter for title01p attribute.
	 * @param title01p the new value of title01p
	 */
	public void setTitle01p(String title01p) {
		this.title01p.setValue(title01p);
	}
	/**
	 * Gets the reference for attribute title01h.
	 * @return the title01h attribute reference
	 */
	public ElementaryRangeReference getTitle01hReference() {
		return title01h.getReference();
	}

	/**
	 * Getter for title01h attribute.
	 * @return title01h attribute
	 */
	public String getTitle01h() {
		return title01h.getValue();
	}

	/**
	 * Setter for title01h attribute.
	 * @param title01h the new value of title01h
	 */
	public void setTitle01h(String title01h) {
		this.title01h.setValue(title01h);
	}
	/**
	 * Gets the reference for attribute title01v.
	 * @return the title01v attribute reference
	 */
	public ElementaryRangeReference getTitle01vReference() {
		return title01v.getReference();
	}

	/**
	 * Getter for title01v attribute.
	 * @return title01v attribute
	 */
	public String getTitle01v() {
		return title01v.getValue();
	}

	/**
	 * Setter for title01v attribute.
	 * @param title01v the new value of title01v
	 */
	public void setTitle01v(String title01v) {
		this.title01v.setValue(title01v);
	}
	/**
	 * Gets the reference for attribute title01o.
	 * @return the title01o attribute reference
	 */
	public ElementaryRangeReference getTitle01oReference() {
		return title01o.getReference();
	}

	/**
	 * Getter for title01o attribute.
	 * @return title01o attribute
	 */
	public String getTitle01o() {
		return title01o.getValue();
	}

	/**
	 * Setter for title01o attribute.
	 * @param title01o the new value of title01o
	 */
	public void setTitle01o(String title01o) {
		this.title01o.setValue(title01o);
	}
	/**
	 * Gets the reference for attribute curdatec.
	 * @return the curdatec attribute reference
	 */
	public ElementaryRangeReference getCurdatecReference() {
		return curdatec.getReference();
	}

	/**
	 * Getter for curdatec attribute.
	 * @return curdatec attribute
	 */
	public String getCurdatec() {
		return curdatec.getValue();
	}

	/**
	 * Setter for curdatec attribute.
	 * @param curdatec the new value of curdatec
	 */
	public void setCurdatec(String curdatec) {
		this.curdatec.setValue(curdatec);
	}
	/**
	 * Gets the reference for attribute curdatep.
	 * @return the curdatep attribute reference
	 */
	public ElementaryRangeReference getCurdatepReference() {
		return curdatep.getReference();
	}

	/**
	 * Getter for curdatep attribute.
	 * @return curdatep attribute
	 */
	public String getCurdatep() {
		return curdatep.getValue();
	}

	/**
	 * Setter for curdatep attribute.
	 * @param curdatep the new value of curdatep
	 */
	public void setCurdatep(String curdatep) {
		this.curdatep.setValue(curdatep);
	}
	/**
	 * Gets the reference for attribute curdateh.
	 * @return the curdateh attribute reference
	 */
	public ElementaryRangeReference getCurdatehReference() {
		return curdateh.getReference();
	}

	/**
	 * Getter for curdateh attribute.
	 * @return curdateh attribute
	 */
	public String getCurdateh() {
		return curdateh.getValue();
	}

	/**
	 * Setter for curdateh attribute.
	 * @param curdateh the new value of curdateh
	 */
	public void setCurdateh(String curdateh) {
		this.curdateh.setValue(curdateh);
	}
	/**
	 * Gets the reference for attribute curdatev.
	 * @return the curdatev attribute reference
	 */
	public ElementaryRangeReference getCurdatevReference() {
		return curdatev.getReference();
	}

	/**
	 * Getter for curdatev attribute.
	 * @return curdatev attribute
	 */
	public String getCurdatev() {
		return curdatev.getValue();
	}

	/**
	 * Setter for curdatev attribute.
	 * @param curdatev the new value of curdatev
	 */
	public void setCurdatev(String curdatev) {
		this.curdatev.setValue(curdatev);
	}
	/**
	 * Gets the reference for attribute curdateo.
	 * @return the curdateo attribute reference
	 */
	public ElementaryRangeReference getCurdateoReference() {
		return curdateo.getReference();
	}

	/**
	 * Getter for curdateo attribute.
	 * @return curdateo attribute
	 */
	public String getCurdateo() {
		return curdateo.getValue();
	}

	/**
	 * Setter for curdateo attribute.
	 * @param curdateo the new value of curdateo
	 */
	public void setCurdateo(String curdateo) {
		this.curdateo.setValue(curdateo);
	}
	/**
	 * Gets the reference for attribute pgmnamec.
	 * @return the pgmnamec attribute reference
	 */
	public ElementaryRangeReference getPgmnamecReference() {
		return pgmnamec.getReference();
	}

	/**
	 * Getter for pgmnamec attribute.
	 * @return pgmnamec attribute
	 */
	public String getPgmnamec() {
		return pgmnamec.getValue();
	}

	/**
	 * Setter for pgmnamec attribute.
	 * @param pgmnamec the new value of pgmnamec
	 */
	public void setPgmnamec(String pgmnamec) {
		this.pgmnamec.setValue(pgmnamec);
	}
	/**
	 * Gets the reference for attribute pgmnamep.
	 * @return the pgmnamep attribute reference
	 */
	public ElementaryRangeReference getPgmnamepReference() {
		return pgmnamep.getReference();
	}

	/**
	 * Getter for pgmnamep attribute.
	 * @return pgmnamep attribute
	 */
	public String getPgmnamep() {
		return pgmnamep.getValue();
	}

	/**
	 * Setter for pgmnamep attribute.
	 * @param pgmnamep the new value of pgmnamep
	 */
	public void setPgmnamep(String pgmnamep) {
		this.pgmnamep.setValue(pgmnamep);
	}
	/**
	 * Gets the reference for attribute pgmnameh.
	 * @return the pgmnameh attribute reference
	 */
	public ElementaryRangeReference getPgmnamehReference() {
		return pgmnameh.getReference();
	}

	/**
	 * Getter for pgmnameh attribute.
	 * @return pgmnameh attribute
	 */
	public String getPgmnameh() {
		return pgmnameh.getValue();
	}

	/**
	 * Setter for pgmnameh attribute.
	 * @param pgmnameh the new value of pgmnameh
	 */
	public void setPgmnameh(String pgmnameh) {
		this.pgmnameh.setValue(pgmnameh);
	}
	/**
	 * Gets the reference for attribute pgmnamev.
	 * @return the pgmnamev attribute reference
	 */
	public ElementaryRangeReference getPgmnamevReference() {
		return pgmnamev.getReference();
	}

	/**
	 * Getter for pgmnamev attribute.
	 * @return pgmnamev attribute
	 */
	public String getPgmnamev() {
		return pgmnamev.getValue();
	}

	/**
	 * Setter for pgmnamev attribute.
	 * @param pgmnamev the new value of pgmnamev
	 */
	public void setPgmnamev(String pgmnamev) {
		this.pgmnamev.setValue(pgmnamev);
	}
	/**
	 * Gets the reference for attribute pgmnameo.
	 * @return the pgmnameo attribute reference
	 */
	public ElementaryRangeReference getPgmnameoReference() {
		return pgmnameo.getReference();
	}

	/**
	 * Getter for pgmnameo attribute.
	 * @return pgmnameo attribute
	 */
	public String getPgmnameo() {
		return pgmnameo.getValue();
	}

	/**
	 * Setter for pgmnameo attribute.
	 * @param pgmnameo the new value of pgmnameo
	 */
	public void setPgmnameo(String pgmnameo) {
		this.pgmnameo.setValue(pgmnameo);
	}
	/**
	 * Gets the reference for attribute title02c.
	 * @return the title02c attribute reference
	 */
	public ElementaryRangeReference getTitle02cReference() {
		return title02c.getReference();
	}

	/**
	 * Getter for title02c attribute.
	 * @return title02c attribute
	 */
	public String getTitle02c() {
		return title02c.getValue();
	}

	/**
	 * Setter for title02c attribute.
	 * @param title02c the new value of title02c
	 */
	public void setTitle02c(String title02c) {
		this.title02c.setValue(title02c);
	}
	/**
	 * Gets the reference for attribute title02p.
	 * @return the title02p attribute reference
	 */
	public ElementaryRangeReference getTitle02pReference() {
		return title02p.getReference();
	}

	/**
	 * Getter for title02p attribute.
	 * @return title02p attribute
	 */
	public String getTitle02p() {
		return title02p.getValue();
	}

	/**
	 * Setter for title02p attribute.
	 * @param title02p the new value of title02p
	 */
	public void setTitle02p(String title02p) {
		this.title02p.setValue(title02p);
	}
	/**
	 * Gets the reference for attribute title02h.
	 * @return the title02h attribute reference
	 */
	public ElementaryRangeReference getTitle02hReference() {
		return title02h.getReference();
	}

	/**
	 * Getter for title02h attribute.
	 * @return title02h attribute
	 */
	public String getTitle02h() {
		return title02h.getValue();
	}

	/**
	 * Setter for title02h attribute.
	 * @param title02h the new value of title02h
	 */
	public void setTitle02h(String title02h) {
		this.title02h.setValue(title02h);
	}
	/**
	 * Gets the reference for attribute title02v.
	 * @return the title02v attribute reference
	 */
	public ElementaryRangeReference getTitle02vReference() {
		return title02v.getReference();
	}

	/**
	 * Getter for title02v attribute.
	 * @return title02v attribute
	 */
	public String getTitle02v() {
		return title02v.getValue();
	}

	/**
	 * Setter for title02v attribute.
	 * @param title02v the new value of title02v
	 */
	public void setTitle02v(String title02v) {
		this.title02v.setValue(title02v);
	}
	/**
	 * Gets the reference for attribute title02o.
	 * @return the title02o attribute reference
	 */
	public ElementaryRangeReference getTitle02oReference() {
		return title02o.getReference();
	}

	/**
	 * Getter for title02o attribute.
	 * @return title02o attribute
	 */
	public String getTitle02o() {
		return title02o.getValue();
	}

	/**
	 * Setter for title02o attribute.
	 * @param title02o the new value of title02o
	 */
	public void setTitle02o(String title02o) {
		this.title02o.setValue(title02o);
	}
	/**
	 * Gets the reference for attribute curtimec.
	 * @return the curtimec attribute reference
	 */
	public ElementaryRangeReference getCurtimecReference() {
		return curtimec.getReference();
	}

	/**
	 * Getter for curtimec attribute.
	 * @return curtimec attribute
	 */
	public String getCurtimec() {
		return curtimec.getValue();
	}

	/**
	 * Setter for curtimec attribute.
	 * @param curtimec the new value of curtimec
	 */
	public void setCurtimec(String curtimec) {
		this.curtimec.setValue(curtimec);
	}
	/**
	 * Gets the reference for attribute curtimep.
	 * @return the curtimep attribute reference
	 */
	public ElementaryRangeReference getCurtimepReference() {
		return curtimep.getReference();
	}

	/**
	 * Getter for curtimep attribute.
	 * @return curtimep attribute
	 */
	public String getCurtimep() {
		return curtimep.getValue();
	}

	/**
	 * Setter for curtimep attribute.
	 * @param curtimep the new value of curtimep
	 */
	public void setCurtimep(String curtimep) {
		this.curtimep.setValue(curtimep);
	}
	/**
	 * Gets the reference for attribute curtimeh.
	 * @return the curtimeh attribute reference
	 */
	public ElementaryRangeReference getCurtimehReference() {
		return curtimeh.getReference();
	}

	/**
	 * Getter for curtimeh attribute.
	 * @return curtimeh attribute
	 */
	public String getCurtimeh() {
		return curtimeh.getValue();
	}

	/**
	 * Setter for curtimeh attribute.
	 * @param curtimeh the new value of curtimeh
	 */
	public void setCurtimeh(String curtimeh) {
		this.curtimeh.setValue(curtimeh);
	}
	/**
	 * Gets the reference for attribute curtimev.
	 * @return the curtimev attribute reference
	 */
	public ElementaryRangeReference getCurtimevReference() {
		return curtimev.getReference();
	}

	/**
	 * Getter for curtimev attribute.
	 * @return curtimev attribute
	 */
	public String getCurtimev() {
		return curtimev.getValue();
	}

	/**
	 * Setter for curtimev attribute.
	 * @param curtimev the new value of curtimev
	 */
	public void setCurtimev(String curtimev) {
		this.curtimev.setValue(curtimev);
	}
	/**
	 * Gets the reference for attribute curtimeo.
	 * @return the curtimeo attribute reference
	 */
	public ElementaryRangeReference getCurtimeoReference() {
		return curtimeo.getReference();
	}

	/**
	 * Getter for curtimeo attribute.
	 * @return curtimeo attribute
	 */
	public String getCurtimeo() {
		return curtimeo.getValue();
	}

	/**
	 * Setter for curtimeo attribute.
	 * @param curtimeo the new value of curtimeo
	 */
	public void setCurtimeo(String curtimeo) {
		this.curtimeo.setValue(curtimeo);
	}
	/**
	 * Gets the reference for attribute acctidc.
	 * @return the acctidc attribute reference
	 */
	public ElementaryRangeReference getAcctidcReference() {
		return acctidc.getReference();
	}

	/**
	 * Getter for acctidc attribute.
	 * @return acctidc attribute
	 */
	public String getAcctidc() {
		return acctidc.getValue();
	}

	/**
	 * Setter for acctidc attribute.
	 * @param acctidc the new value of acctidc
	 */
	public void setAcctidc(String acctidc) {
		this.acctidc.setValue(acctidc);
	}
	/**
	 * Gets the reference for attribute acctidp.
	 * @return the acctidp attribute reference
	 */
	public ElementaryRangeReference getAcctidpReference() {
		return acctidp.getReference();
	}

	/**
	 * Getter for acctidp attribute.
	 * @return acctidp attribute
	 */
	public String getAcctidp() {
		return acctidp.getValue();
	}

	/**
	 * Setter for acctidp attribute.
	 * @param acctidp the new value of acctidp
	 */
	public void setAcctidp(String acctidp) {
		this.acctidp.setValue(acctidp);
	}
	/**
	 * Gets the reference for attribute acctidh.
	 * @return the acctidh attribute reference
	 */
	public ElementaryRangeReference getAcctidhReference() {
		return acctidh.getReference();
	}

	/**
	 * Getter for acctidh attribute.
	 * @return acctidh attribute
	 */
	public String getAcctidh() {
		return acctidh.getValue();
	}

	/**
	 * Setter for acctidh attribute.
	 * @param acctidh the new value of acctidh
	 */
	public void setAcctidh(String acctidh) {
		this.acctidh.setValue(acctidh);
	}
	/**
	 * Gets the reference for attribute acctidv.
	 * @return the acctidv attribute reference
	 */
	public ElementaryRangeReference getAcctidvReference() {
		return acctidv.getReference();
	}

	/**
	 * Getter for acctidv attribute.
	 * @return acctidv attribute
	 */
	public String getAcctidv() {
		return acctidv.getValue();
	}

	/**
	 * Setter for acctidv attribute.
	 * @param acctidv the new value of acctidv
	 */
	public void setAcctidv(String acctidv) {
		this.acctidv.setValue(acctidv);
	}
	/**
	 * Gets the reference for attribute acctido.
	 * @return the acctido attribute reference
	 */
	public ElementaryRangeReference getAcctidoReference() {
		return acctido.getReference();
	}

	/**
	 * Getter for acctido attribute.
	 * @return acctido attribute
	 */
	public String getAcctido() {
		return acctido.getValue();
	}

	/**
	 * Setter for acctido attribute.
	 * @param acctido the new value of acctido
	 */
	public void setAcctido(String acctido) {
		this.acctido.setValue(acctido);
	}
	/**
	 * Gets the reference for attribute cnamec.
	 * @return the cnamec attribute reference
	 */
	public ElementaryRangeReference getCnamecReference() {
		return cnamec.getReference();
	}

	/**
	 * Getter for cnamec attribute.
	 * @return cnamec attribute
	 */
	public String getCnamec() {
		return cnamec.getValue();
	}

	/**
	 * Setter for cnamec attribute.
	 * @param cnamec the new value of cnamec
	 */
	public void setCnamec(String cnamec) {
		this.cnamec.setValue(cnamec);
	}
	/**
	 * Gets the reference for attribute cnamep.
	 * @return the cnamep attribute reference
	 */
	public ElementaryRangeReference getCnamepReference() {
		return cnamep.getReference();
	}

	/**
	 * Getter for cnamep attribute.
	 * @return cnamep attribute
	 */
	public String getCnamep() {
		return cnamep.getValue();
	}

	/**
	 * Setter for cnamep attribute.
	 * @param cnamep the new value of cnamep
	 */
	public void setCnamep(String cnamep) {
		this.cnamep.setValue(cnamep);
	}
	/**
	 * Gets the reference for attribute cnameh.
	 * @return the cnameh attribute reference
	 */
	public ElementaryRangeReference getCnamehReference() {
		return cnameh.getReference();
	}

	/**
	 * Getter for cnameh attribute.
	 * @return cnameh attribute
	 */
	public String getCnameh() {
		return cnameh.getValue();
	}

	/**
	 * Setter for cnameh attribute.
	 * @param cnameh the new value of cnameh
	 */
	public void setCnameh(String cnameh) {
		this.cnameh.setValue(cnameh);
	}
	/**
	 * Gets the reference for attribute cnamev.
	 * @return the cnamev attribute reference
	 */
	public ElementaryRangeReference getCnamevReference() {
		return cnamev.getReference();
	}

	/**
	 * Getter for cnamev attribute.
	 * @return cnamev attribute
	 */
	public String getCnamev() {
		return cnamev.getValue();
	}

	/**
	 * Setter for cnamev attribute.
	 * @param cnamev the new value of cnamev
	 */
	public void setCnamev(String cnamev) {
		this.cnamev.setValue(cnamev);
	}
	/**
	 * Gets the reference for attribute cnameo.
	 * @return the cnameo attribute reference
	 */
	public ElementaryRangeReference getCnameoReference() {
		return cnameo.getReference();
	}

	/**
	 * Getter for cnameo attribute.
	 * @return cnameo attribute
	 */
	public String getCnameo() {
		return cnameo.getValue();
	}

	/**
	 * Setter for cnameo attribute.
	 * @param cnameo the new value of cnameo
	 */
	public void setCnameo(String cnameo) {
		this.cnameo.setValue(cnameo);
	}
	/**
	 * Gets the reference for attribute custidc.
	 * @return the custidc attribute reference
	 */
	public ElementaryRangeReference getCustidcReference() {
		return custidc.getReference();
	}

	/**
	 * Getter for custidc attribute.
	 * @return custidc attribute
	 */
	public String getCustidc() {
		return custidc.getValue();
	}

	/**
	 * Setter for custidc attribute.
	 * @param custidc the new value of custidc
	 */
	public void setCustidc(String custidc) {
		this.custidc.setValue(custidc);
	}
	/**
	 * Gets the reference for attribute custidp.
	 * @return the custidp attribute reference
	 */
	public ElementaryRangeReference getCustidpReference() {
		return custidp.getReference();
	}

	/**
	 * Getter for custidp attribute.
	 * @return custidp attribute
	 */
	public String getCustidp() {
		return custidp.getValue();
	}

	/**
	 * Setter for custidp attribute.
	 * @param custidp the new value of custidp
	 */
	public void setCustidp(String custidp) {
		this.custidp.setValue(custidp);
	}
	/**
	 * Gets the reference for attribute custidh.
	 * @return the custidh attribute reference
	 */
	public ElementaryRangeReference getCustidhReference() {
		return custidh.getReference();
	}

	/**
	 * Getter for custidh attribute.
	 * @return custidh attribute
	 */
	public String getCustidh() {
		return custidh.getValue();
	}

	/**
	 * Setter for custidh attribute.
	 * @param custidh the new value of custidh
	 */
	public void setCustidh(String custidh) {
		this.custidh.setValue(custidh);
	}
	/**
	 * Gets the reference for attribute custidv.
	 * @return the custidv attribute reference
	 */
	public ElementaryRangeReference getCustidvReference() {
		return custidv.getReference();
	}

	/**
	 * Getter for custidv attribute.
	 * @return custidv attribute
	 */
	public String getCustidv() {
		return custidv.getValue();
	}

	/**
	 * Setter for custidv attribute.
	 * @param custidv the new value of custidv
	 */
	public void setCustidv(String custidv) {
		this.custidv.setValue(custidv);
	}
	/**
	 * Gets the reference for attribute custido.
	 * @return the custido attribute reference
	 */
	public ElementaryRangeReference getCustidoReference() {
		return custido.getReference();
	}

	/**
	 * Getter for custido attribute.
	 * @return custido attribute
	 */
	public String getCustido() {
		return custido.getValue();
	}

	/**
	 * Setter for custido attribute.
	 * @param custido the new value of custido
	 */
	public void setCustido(String custido) {
		this.custido.setValue(custido);
	}
	/**
	 * Gets the reference for attribute addr001c.
	 * @return the addr001c attribute reference
	 */
	public ElementaryRangeReference getAddr001cReference() {
		return addr001c.getReference();
	}

	/**
	 * Getter for addr001c attribute.
	 * @return addr001c attribute
	 */
	public String getAddr001c() {
		return addr001c.getValue();
	}

	/**
	 * Setter for addr001c attribute.
	 * @param addr001c the new value of addr001c
	 */
	public void setAddr001c(String addr001c) {
		this.addr001c.setValue(addr001c);
	}
	/**
	 * Gets the reference for attribute addr001p.
	 * @return the addr001p attribute reference
	 */
	public ElementaryRangeReference getAddr001pReference() {
		return addr001p.getReference();
	}

	/**
	 * Getter for addr001p attribute.
	 * @return addr001p attribute
	 */
	public String getAddr001p() {
		return addr001p.getValue();
	}

	/**
	 * Setter for addr001p attribute.
	 * @param addr001p the new value of addr001p
	 */
	public void setAddr001p(String addr001p) {
		this.addr001p.setValue(addr001p);
	}
	/**
	 * Gets the reference for attribute addr001h.
	 * @return the addr001h attribute reference
	 */
	public ElementaryRangeReference getAddr001hReference() {
		return addr001h.getReference();
	}

	/**
	 * Getter for addr001h attribute.
	 * @return addr001h attribute
	 */
	public String getAddr001h() {
		return addr001h.getValue();
	}

	/**
	 * Setter for addr001h attribute.
	 * @param addr001h the new value of addr001h
	 */
	public void setAddr001h(String addr001h) {
		this.addr001h.setValue(addr001h);
	}
	/**
	 * Gets the reference for attribute addr001v.
	 * @return the addr001v attribute reference
	 */
	public ElementaryRangeReference getAddr001vReference() {
		return addr001v.getReference();
	}

	/**
	 * Getter for addr001v attribute.
	 * @return addr001v attribute
	 */
	public String getAddr001v() {
		return addr001v.getValue();
	}

	/**
	 * Setter for addr001v attribute.
	 * @param addr001v the new value of addr001v
	 */
	public void setAddr001v(String addr001v) {
		this.addr001v.setValue(addr001v);
	}
	/**
	 * Gets the reference for attribute addr001o.
	 * @return the addr001o attribute reference
	 */
	public ElementaryRangeReference getAddr001oReference() {
		return addr001o.getReference();
	}

	/**
	 * Getter for addr001o attribute.
	 * @return addr001o attribute
	 */
	public String getAddr001o() {
		return addr001o.getValue();
	}

	/**
	 * Setter for addr001o attribute.
	 * @param addr001o the new value of addr001o
	 */
	public void setAddr001o(String addr001o) {
		this.addr001o.setValue(addr001o);
	}
	/**
	 * Gets the reference for attribute accstatc.
	 * @return the accstatc attribute reference
	 */
	public ElementaryRangeReference getAccstatcReference() {
		return accstatc.getReference();
	}

	/**
	 * Getter for accstatc attribute.
	 * @return accstatc attribute
	 */
	public String getAccstatc() {
		return accstatc.getValue();
	}

	/**
	 * Setter for accstatc attribute.
	 * @param accstatc the new value of accstatc
	 */
	public void setAccstatc(String accstatc) {
		this.accstatc.setValue(accstatc);
	}
	/**
	 * Gets the reference for attribute accstatp.
	 * @return the accstatp attribute reference
	 */
	public ElementaryRangeReference getAccstatpReference() {
		return accstatp.getReference();
	}

	/**
	 * Getter for accstatp attribute.
	 * @return accstatp attribute
	 */
	public String getAccstatp() {
		return accstatp.getValue();
	}

	/**
	 * Setter for accstatp attribute.
	 * @param accstatp the new value of accstatp
	 */
	public void setAccstatp(String accstatp) {
		this.accstatp.setValue(accstatp);
	}
	/**
	 * Gets the reference for attribute accstath.
	 * @return the accstath attribute reference
	 */
	public ElementaryRangeReference getAccstathReference() {
		return accstath.getReference();
	}

	/**
	 * Getter for accstath attribute.
	 * @return accstath attribute
	 */
	public String getAccstath() {
		return accstath.getValue();
	}

	/**
	 * Setter for accstath attribute.
	 * @param accstath the new value of accstath
	 */
	public void setAccstath(String accstath) {
		this.accstath.setValue(accstath);
	}
	/**
	 * Gets the reference for attribute accstatv.
	 * @return the accstatv attribute reference
	 */
	public ElementaryRangeReference getAccstatvReference() {
		return accstatv.getReference();
	}

	/**
	 * Getter for accstatv attribute.
	 * @return accstatv attribute
	 */
	public String getAccstatv() {
		return accstatv.getValue();
	}

	/**
	 * Setter for accstatv attribute.
	 * @param accstatv the new value of accstatv
	 */
	public void setAccstatv(String accstatv) {
		this.accstatv.setValue(accstatv);
	}
	/**
	 * Gets the reference for attribute accstato.
	 * @return the accstato attribute reference
	 */
	public ElementaryRangeReference getAccstatoReference() {
		return accstato.getReference();
	}

	/**
	 * Getter for accstato attribute.
	 * @return accstato attribute
	 */
	public String getAccstato() {
		return accstato.getValue();
	}

	/**
	 * Setter for accstato attribute.
	 * @param accstato the new value of accstato
	 */
	public void setAccstato(String accstato) {
		this.accstato.setValue(accstato);
	}
	/**
	 * Gets the reference for attribute addr002c.
	 * @return the addr002c attribute reference
	 */
	public ElementaryRangeReference getAddr002cReference() {
		return addr002c.getReference();
	}

	/**
	 * Getter for addr002c attribute.
	 * @return addr002c attribute
	 */
	public String getAddr002c() {
		return addr002c.getValue();
	}

	/**
	 * Setter for addr002c attribute.
	 * @param addr002c the new value of addr002c
	 */
	public void setAddr002c(String addr002c) {
		this.addr002c.setValue(addr002c);
	}
	/**
	 * Gets the reference for attribute addr002p.
	 * @return the addr002p attribute reference
	 */
	public ElementaryRangeReference getAddr002pReference() {
		return addr002p.getReference();
	}

	/**
	 * Getter for addr002p attribute.
	 * @return addr002p attribute
	 */
	public String getAddr002p() {
		return addr002p.getValue();
	}

	/**
	 * Setter for addr002p attribute.
	 * @param addr002p the new value of addr002p
	 */
	public void setAddr002p(String addr002p) {
		this.addr002p.setValue(addr002p);
	}
	/**
	 * Gets the reference for attribute addr002h.
	 * @return the addr002h attribute reference
	 */
	public ElementaryRangeReference getAddr002hReference() {
		return addr002h.getReference();
	}

	/**
	 * Getter for addr002h attribute.
	 * @return addr002h attribute
	 */
	public String getAddr002h() {
		return addr002h.getValue();
	}

	/**
	 * Setter for addr002h attribute.
	 * @param addr002h the new value of addr002h
	 */
	public void setAddr002h(String addr002h) {
		this.addr002h.setValue(addr002h);
	}
	/**
	 * Gets the reference for attribute addr002v.
	 * @return the addr002v attribute reference
	 */
	public ElementaryRangeReference getAddr002vReference() {
		return addr002v.getReference();
	}

	/**
	 * Getter for addr002v attribute.
	 * @return addr002v attribute
	 */
	public String getAddr002v() {
		return addr002v.getValue();
	}

	/**
	 * Setter for addr002v attribute.
	 * @param addr002v the new value of addr002v
	 */
	public void setAddr002v(String addr002v) {
		this.addr002v.setValue(addr002v);
	}
	/**
	 * Gets the reference for attribute addr002o.
	 * @return the addr002o attribute reference
	 */
	public ElementaryRangeReference getAddr002oReference() {
		return addr002o.getReference();
	}

	/**
	 * Getter for addr002o attribute.
	 * @return addr002o attribute
	 */
	public String getAddr002o() {
		return addr002o.getValue();
	}

	/**
	 * Setter for addr002o attribute.
	 * @param addr002o the new value of addr002o
	 */
	public void setAddr002o(String addr002o) {
		this.addr002o.setValue(addr002o);
	}
	/**
	 * Gets the reference for attribute phone1c.
	 * @return the phone1c attribute reference
	 */
	public ElementaryRangeReference getPhone1cReference() {
		return phone1c.getReference();
	}

	/**
	 * Getter for phone1c attribute.
	 * @return phone1c attribute
	 */
	public String getPhone1c() {
		return phone1c.getValue();
	}

	/**
	 * Setter for phone1c attribute.
	 * @param phone1c the new value of phone1c
	 */
	public void setPhone1c(String phone1c) {
		this.phone1c.setValue(phone1c);
	}
	/**
	 * Gets the reference for attribute phone1p.
	 * @return the phone1p attribute reference
	 */
	public ElementaryRangeReference getPhone1pReference() {
		return phone1p.getReference();
	}

	/**
	 * Getter for phone1p attribute.
	 * @return phone1p attribute
	 */
	public String getPhone1p() {
		return phone1p.getValue();
	}

	/**
	 * Setter for phone1p attribute.
	 * @param phone1p the new value of phone1p
	 */
	public void setPhone1p(String phone1p) {
		this.phone1p.setValue(phone1p);
	}
	/**
	 * Gets the reference for attribute phone1h.
	 * @return the phone1h attribute reference
	 */
	public ElementaryRangeReference getPhone1hReference() {
		return phone1h.getReference();
	}

	/**
	 * Getter for phone1h attribute.
	 * @return phone1h attribute
	 */
	public String getPhone1h() {
		return phone1h.getValue();
	}

	/**
	 * Setter for phone1h attribute.
	 * @param phone1h the new value of phone1h
	 */
	public void setPhone1h(String phone1h) {
		this.phone1h.setValue(phone1h);
	}
	/**
	 * Gets the reference for attribute phone1v.
	 * @return the phone1v attribute reference
	 */
	public ElementaryRangeReference getPhone1vReference() {
		return phone1v.getReference();
	}

	/**
	 * Getter for phone1v attribute.
	 * @return phone1v attribute
	 */
	public String getPhone1v() {
		return phone1v.getValue();
	}

	/**
	 * Setter for phone1v attribute.
	 * @param phone1v the new value of phone1v
	 */
	public void setPhone1v(String phone1v) {
		this.phone1v.setValue(phone1v);
	}
	/**
	 * Gets the reference for attribute phone1o.
	 * @return the phone1o attribute reference
	 */
	public ElementaryRangeReference getPhone1oReference() {
		return phone1o.getReference();
	}

	/**
	 * Getter for phone1o attribute.
	 * @return phone1o attribute
	 */
	public String getPhone1o() {
		return phone1o.getValue();
	}

	/**
	 * Setter for phone1o attribute.
	 * @param phone1o the new value of phone1o
	 */
	public void setPhone1o(String phone1o) {
		this.phone1o.setValue(phone1o);
	}
	/**
	 * Gets the reference for attribute apprcntc.
	 * @return the apprcntc attribute reference
	 */
	public ElementaryRangeReference getApprcntcReference() {
		return apprcntc.getReference();
	}

	/**
	 * Getter for apprcntc attribute.
	 * @return apprcntc attribute
	 */
	public String getApprcntc() {
		return apprcntc.getValue();
	}

	/**
	 * Setter for apprcntc attribute.
	 * @param apprcntc the new value of apprcntc
	 */
	public void setApprcntc(String apprcntc) {
		this.apprcntc.setValue(apprcntc);
	}
	/**
	 * Gets the reference for attribute apprcntp.
	 * @return the apprcntp attribute reference
	 */
	public ElementaryRangeReference getApprcntpReference() {
		return apprcntp.getReference();
	}

	/**
	 * Getter for apprcntp attribute.
	 * @return apprcntp attribute
	 */
	public String getApprcntp() {
		return apprcntp.getValue();
	}

	/**
	 * Setter for apprcntp attribute.
	 * @param apprcntp the new value of apprcntp
	 */
	public void setApprcntp(String apprcntp) {
		this.apprcntp.setValue(apprcntp);
	}
	/**
	 * Gets the reference for attribute apprcnth.
	 * @return the apprcnth attribute reference
	 */
	public ElementaryRangeReference getApprcnthReference() {
		return apprcnth.getReference();
	}

	/**
	 * Getter for apprcnth attribute.
	 * @return apprcnth attribute
	 */
	public String getApprcnth() {
		return apprcnth.getValue();
	}

	/**
	 * Setter for apprcnth attribute.
	 * @param apprcnth the new value of apprcnth
	 */
	public void setApprcnth(String apprcnth) {
		this.apprcnth.setValue(apprcnth);
	}
	/**
	 * Gets the reference for attribute apprcntv.
	 * @return the apprcntv attribute reference
	 */
	public ElementaryRangeReference getApprcntvReference() {
		return apprcntv.getReference();
	}

	/**
	 * Getter for apprcntv attribute.
	 * @return apprcntv attribute
	 */
	public String getApprcntv() {
		return apprcntv.getValue();
	}

	/**
	 * Setter for apprcntv attribute.
	 * @param apprcntv the new value of apprcntv
	 */
	public void setApprcntv(String apprcntv) {
		this.apprcntv.setValue(apprcntv);
	}
	/**
	 * Gets the reference for attribute apprcnto.
	 * @return the apprcnto attribute reference
	 */
	public ElementaryRangeReference getApprcntoReference() {
		return apprcnto.getReference();
	}

	/**
	 * Getter for apprcnto attribute.
	 * @return apprcnto attribute
	 */
	public String getApprcnto() {
		return apprcnto.getValue();
	}

	/**
	 * Setter for apprcnto attribute.
	 * @param apprcnto the new value of apprcnto
	 */
	public void setApprcnto(String apprcnto) {
		this.apprcnto.setValue(apprcnto);
	}
	/**
	 * Gets the reference for attribute declcntc.
	 * @return the declcntc attribute reference
	 */
	public ElementaryRangeReference getDeclcntcReference() {
		return declcntc.getReference();
	}

	/**
	 * Getter for declcntc attribute.
	 * @return declcntc attribute
	 */
	public String getDeclcntc() {
		return declcntc.getValue();
	}

	/**
	 * Setter for declcntc attribute.
	 * @param declcntc the new value of declcntc
	 */
	public void setDeclcntc(String declcntc) {
		this.declcntc.setValue(declcntc);
	}
	/**
	 * Gets the reference for attribute declcntp.
	 * @return the declcntp attribute reference
	 */
	public ElementaryRangeReference getDeclcntpReference() {
		return declcntp.getReference();
	}

	/**
	 * Getter for declcntp attribute.
	 * @return declcntp attribute
	 */
	public String getDeclcntp() {
		return declcntp.getValue();
	}

	/**
	 * Setter for declcntp attribute.
	 * @param declcntp the new value of declcntp
	 */
	public void setDeclcntp(String declcntp) {
		this.declcntp.setValue(declcntp);
	}
	/**
	 * Gets the reference for attribute declcnth.
	 * @return the declcnth attribute reference
	 */
	public ElementaryRangeReference getDeclcnthReference() {
		return declcnth.getReference();
	}

	/**
	 * Getter for declcnth attribute.
	 * @return declcnth attribute
	 */
	public String getDeclcnth() {
		return declcnth.getValue();
	}

	/**
	 * Setter for declcnth attribute.
	 * @param declcnth the new value of declcnth
	 */
	public void setDeclcnth(String declcnth) {
		this.declcnth.setValue(declcnth);
	}
	/**
	 * Gets the reference for attribute declcntv.
	 * @return the declcntv attribute reference
	 */
	public ElementaryRangeReference getDeclcntvReference() {
		return declcntv.getReference();
	}

	/**
	 * Getter for declcntv attribute.
	 * @return declcntv attribute
	 */
	public String getDeclcntv() {
		return declcntv.getValue();
	}

	/**
	 * Setter for declcntv attribute.
	 * @param declcntv the new value of declcntv
	 */
	public void setDeclcntv(String declcntv) {
		this.declcntv.setValue(declcntv);
	}
	/**
	 * Gets the reference for attribute declcnto.
	 * @return the declcnto attribute reference
	 */
	public ElementaryRangeReference getDeclcntoReference() {
		return declcnto.getReference();
	}

	/**
	 * Getter for declcnto attribute.
	 * @return declcnto attribute
	 */
	public String getDeclcnto() {
		return declcnto.getValue();
	}

	/**
	 * Setter for declcnto attribute.
	 * @param declcnto the new value of declcnto
	 */
	public void setDeclcnto(String declcnto) {
		this.declcnto.setValue(declcnto);
	}
	/**
	 * Gets the reference for attribute credlimc.
	 * @return the credlimc attribute reference
	 */
	public ElementaryRangeReference getCredlimcReference() {
		return credlimc.getReference();
	}

	/**
	 * Getter for credlimc attribute.
	 * @return credlimc attribute
	 */
	public String getCredlimc() {
		return credlimc.getValue();
	}

	/**
	 * Setter for credlimc attribute.
	 * @param credlimc the new value of credlimc
	 */
	public void setCredlimc(String credlimc) {
		this.credlimc.setValue(credlimc);
	}
	/**
	 * Gets the reference for attribute credlimp.
	 * @return the credlimp attribute reference
	 */
	public ElementaryRangeReference getCredlimpReference() {
		return credlimp.getReference();
	}

	/**
	 * Getter for credlimp attribute.
	 * @return credlimp attribute
	 */
	public String getCredlimp() {
		return credlimp.getValue();
	}

	/**
	 * Setter for credlimp attribute.
	 * @param credlimp the new value of credlimp
	 */
	public void setCredlimp(String credlimp) {
		this.credlimp.setValue(credlimp);
	}
	/**
	 * Gets the reference for attribute credlimh.
	 * @return the credlimh attribute reference
	 */
	public ElementaryRangeReference getCredlimhReference() {
		return credlimh.getReference();
	}

	/**
	 * Getter for credlimh attribute.
	 * @return credlimh attribute
	 */
	public String getCredlimh() {
		return credlimh.getValue();
	}

	/**
	 * Setter for credlimh attribute.
	 * @param credlimh the new value of credlimh
	 */
	public void setCredlimh(String credlimh) {
		this.credlimh.setValue(credlimh);
	}
	/**
	 * Gets the reference for attribute credlimv.
	 * @return the credlimv attribute reference
	 */
	public ElementaryRangeReference getCredlimvReference() {
		return credlimv.getReference();
	}

	/**
	 * Getter for credlimv attribute.
	 * @return credlimv attribute
	 */
	public String getCredlimv() {
		return credlimv.getValue();
	}

	/**
	 * Setter for credlimv attribute.
	 * @param credlimv the new value of credlimv
	 */
	public void setCredlimv(String credlimv) {
		this.credlimv.setValue(credlimv);
	}
	/**
	 * Gets the reference for attribute credlimo.
	 * @return the credlimo attribute reference
	 */
	public ElementaryRangeReference getCredlimoReference() {
		return credlimo.getReference();
	}

	/**
	 * Getter for credlimo attribute.
	 * @return credlimo attribute
	 */
	public String getCredlimo() {
		return credlimo.getValue();
	}

	/**
	 * Setter for credlimo attribute.
	 * @param credlimo the new value of credlimo
	 */
	public void setCredlimo(String credlimo) {
		this.credlimo.setValue(credlimo);
	}
	/**
	 * Gets the reference for attribute cashlimc.
	 * @return the cashlimc attribute reference
	 */
	public ElementaryRangeReference getCashlimcReference() {
		return cashlimc.getReference();
	}

	/**
	 * Getter for cashlimc attribute.
	 * @return cashlimc attribute
	 */
	public String getCashlimc() {
		return cashlimc.getValue();
	}

	/**
	 * Setter for cashlimc attribute.
	 * @param cashlimc the new value of cashlimc
	 */
	public void setCashlimc(String cashlimc) {
		this.cashlimc.setValue(cashlimc);
	}
	/**
	 * Gets the reference for attribute cashlimp.
	 * @return the cashlimp attribute reference
	 */
	public ElementaryRangeReference getCashlimpReference() {
		return cashlimp.getReference();
	}

	/**
	 * Getter for cashlimp attribute.
	 * @return cashlimp attribute
	 */
	public String getCashlimp() {
		return cashlimp.getValue();
	}

	/**
	 * Setter for cashlimp attribute.
	 * @param cashlimp the new value of cashlimp
	 */
	public void setCashlimp(String cashlimp) {
		this.cashlimp.setValue(cashlimp);
	}
	/**
	 * Gets the reference for attribute cashlimh.
	 * @return the cashlimh attribute reference
	 */
	public ElementaryRangeReference getCashlimhReference() {
		return cashlimh.getReference();
	}

	/**
	 * Getter for cashlimh attribute.
	 * @return cashlimh attribute
	 */
	public String getCashlimh() {
		return cashlimh.getValue();
	}

	/**
	 * Setter for cashlimh attribute.
	 * @param cashlimh the new value of cashlimh
	 */
	public void setCashlimh(String cashlimh) {
		this.cashlimh.setValue(cashlimh);
	}
	/**
	 * Gets the reference for attribute cashlimv.
	 * @return the cashlimv attribute reference
	 */
	public ElementaryRangeReference getCashlimvReference() {
		return cashlimv.getReference();
	}

	/**
	 * Getter for cashlimv attribute.
	 * @return cashlimv attribute
	 */
	public String getCashlimv() {
		return cashlimv.getValue();
	}

	/**
	 * Setter for cashlimv attribute.
	 * @param cashlimv the new value of cashlimv
	 */
	public void setCashlimv(String cashlimv) {
		this.cashlimv.setValue(cashlimv);
	}
	/**
	 * Gets the reference for attribute cashlimo.
	 * @return the cashlimo attribute reference
	 */
	public ElementaryRangeReference getCashlimoReference() {
		return cashlimo.getReference();
	}

	/**
	 * Getter for cashlimo attribute.
	 * @return cashlimo attribute
	 */
	public String getCashlimo() {
		return cashlimo.getValue();
	}

	/**
	 * Setter for cashlimo attribute.
	 * @param cashlimo the new value of cashlimo
	 */
	public void setCashlimo(String cashlimo) {
		this.cashlimo.setValue(cashlimo);
	}
	/**
	 * Gets the reference for attribute appramtc.
	 * @return the appramtc attribute reference
	 */
	public ElementaryRangeReference getAppramtcReference() {
		return appramtc.getReference();
	}

	/**
	 * Getter for appramtc attribute.
	 * @return appramtc attribute
	 */
	public String getAppramtc() {
		return appramtc.getValue();
	}

	/**
	 * Setter for appramtc attribute.
	 * @param appramtc the new value of appramtc
	 */
	public void setAppramtc(String appramtc) {
		this.appramtc.setValue(appramtc);
	}
	/**
	 * Gets the reference for attribute appramtp.
	 * @return the appramtp attribute reference
	 */
	public ElementaryRangeReference getAppramtpReference() {
		return appramtp.getReference();
	}

	/**
	 * Getter for appramtp attribute.
	 * @return appramtp attribute
	 */
	public String getAppramtp() {
		return appramtp.getValue();
	}

	/**
	 * Setter for appramtp attribute.
	 * @param appramtp the new value of appramtp
	 */
	public void setAppramtp(String appramtp) {
		this.appramtp.setValue(appramtp);
	}
	/**
	 * Gets the reference for attribute appramth.
	 * @return the appramth attribute reference
	 */
	public ElementaryRangeReference getAppramthReference() {
		return appramth.getReference();
	}

	/**
	 * Getter for appramth attribute.
	 * @return appramth attribute
	 */
	public String getAppramth() {
		return appramth.getValue();
	}

	/**
	 * Setter for appramth attribute.
	 * @param appramth the new value of appramth
	 */
	public void setAppramth(String appramth) {
		this.appramth.setValue(appramth);
	}
	/**
	 * Gets the reference for attribute appramtv.
	 * @return the appramtv attribute reference
	 */
	public ElementaryRangeReference getAppramtvReference() {
		return appramtv.getReference();
	}

	/**
	 * Getter for appramtv attribute.
	 * @return appramtv attribute
	 */
	public String getAppramtv() {
		return appramtv.getValue();
	}

	/**
	 * Setter for appramtv attribute.
	 * @param appramtv the new value of appramtv
	 */
	public void setAppramtv(String appramtv) {
		this.appramtv.setValue(appramtv);
	}
	/**
	 * Gets the reference for attribute appramto.
	 * @return the appramto attribute reference
	 */
	public ElementaryRangeReference getAppramtoReference() {
		return appramto.getReference();
	}

	/**
	 * Getter for appramto attribute.
	 * @return appramto attribute
	 */
	public String getAppramto() {
		return appramto.getValue();
	}

	/**
	 * Setter for appramto attribute.
	 * @param appramto the new value of appramto
	 */
	public void setAppramto(String appramto) {
		this.appramto.setValue(appramto);
	}
	/**
	 * Gets the reference for attribute credbalc.
	 * @return the credbalc attribute reference
	 */
	public ElementaryRangeReference getCredbalcReference() {
		return credbalc.getReference();
	}

	/**
	 * Getter for credbalc attribute.
	 * @return credbalc attribute
	 */
	public String getCredbalc() {
		return credbalc.getValue();
	}

	/**
	 * Setter for credbalc attribute.
	 * @param credbalc the new value of credbalc
	 */
	public void setCredbalc(String credbalc) {
		this.credbalc.setValue(credbalc);
	}
	/**
	 * Gets the reference for attribute credbalp.
	 * @return the credbalp attribute reference
	 */
	public ElementaryRangeReference getCredbalpReference() {
		return credbalp.getReference();
	}

	/**
	 * Getter for credbalp attribute.
	 * @return credbalp attribute
	 */
	public String getCredbalp() {
		return credbalp.getValue();
	}

	/**
	 * Setter for credbalp attribute.
	 * @param credbalp the new value of credbalp
	 */
	public void setCredbalp(String credbalp) {
		this.credbalp.setValue(credbalp);
	}
	/**
	 * Gets the reference for attribute credbalh.
	 * @return the credbalh attribute reference
	 */
	public ElementaryRangeReference getCredbalhReference() {
		return credbalh.getReference();
	}

	/**
	 * Getter for credbalh attribute.
	 * @return credbalh attribute
	 */
	public String getCredbalh() {
		return credbalh.getValue();
	}

	/**
	 * Setter for credbalh attribute.
	 * @param credbalh the new value of credbalh
	 */
	public void setCredbalh(String credbalh) {
		this.credbalh.setValue(credbalh);
	}
	/**
	 * Gets the reference for attribute credbalv.
	 * @return the credbalv attribute reference
	 */
	public ElementaryRangeReference getCredbalvReference() {
		return credbalv.getReference();
	}

	/**
	 * Getter for credbalv attribute.
	 * @return credbalv attribute
	 */
	public String getCredbalv() {
		return credbalv.getValue();
	}

	/**
	 * Setter for credbalv attribute.
	 * @param credbalv the new value of credbalv
	 */
	public void setCredbalv(String credbalv) {
		this.credbalv.setValue(credbalv);
	}
	/**
	 * Gets the reference for attribute credbalo.
	 * @return the credbalo attribute reference
	 */
	public ElementaryRangeReference getCredbaloReference() {
		return credbalo.getReference();
	}

	/**
	 * Getter for credbalo attribute.
	 * @return credbalo attribute
	 */
	public String getCredbalo() {
		return credbalo.getValue();
	}

	/**
	 * Setter for credbalo attribute.
	 * @param credbalo the new value of credbalo
	 */
	public void setCredbalo(String credbalo) {
		this.credbalo.setValue(credbalo);
	}
	/**
	 * Gets the reference for attribute cashbalc.
	 * @return the cashbalc attribute reference
	 */
	public ElementaryRangeReference getCashbalcReference() {
		return cashbalc.getReference();
	}

	/**
	 * Getter for cashbalc attribute.
	 * @return cashbalc attribute
	 */
	public String getCashbalc() {
		return cashbalc.getValue();
	}

	/**
	 * Setter for cashbalc attribute.
	 * @param cashbalc the new value of cashbalc
	 */
	public void setCashbalc(String cashbalc) {
		this.cashbalc.setValue(cashbalc);
	}
	/**
	 * Gets the reference for attribute cashbalp.
	 * @return the cashbalp attribute reference
	 */
	public ElementaryRangeReference getCashbalpReference() {
		return cashbalp.getReference();
	}

	/**
	 * Getter for cashbalp attribute.
	 * @return cashbalp attribute
	 */
	public String getCashbalp() {
		return cashbalp.getValue();
	}

	/**
	 * Setter for cashbalp attribute.
	 * @param cashbalp the new value of cashbalp
	 */
	public void setCashbalp(String cashbalp) {
		this.cashbalp.setValue(cashbalp);
	}
	/**
	 * Gets the reference for attribute cashbalh.
	 * @return the cashbalh attribute reference
	 */
	public ElementaryRangeReference getCashbalhReference() {
		return cashbalh.getReference();
	}

	/**
	 * Getter for cashbalh attribute.
	 * @return cashbalh attribute
	 */
	public String getCashbalh() {
		return cashbalh.getValue();
	}

	/**
	 * Setter for cashbalh attribute.
	 * @param cashbalh the new value of cashbalh
	 */
	public void setCashbalh(String cashbalh) {
		this.cashbalh.setValue(cashbalh);
	}
	/**
	 * Gets the reference for attribute cashbalv.
	 * @return the cashbalv attribute reference
	 */
	public ElementaryRangeReference getCashbalvReference() {
		return cashbalv.getReference();
	}

	/**
	 * Getter for cashbalv attribute.
	 * @return cashbalv attribute
	 */
	public String getCashbalv() {
		return cashbalv.getValue();
	}

	/**
	 * Setter for cashbalv attribute.
	 * @param cashbalv the new value of cashbalv
	 */
	public void setCashbalv(String cashbalv) {
		this.cashbalv.setValue(cashbalv);
	}
	/**
	 * Gets the reference for attribute cashbalo.
	 * @return the cashbalo attribute reference
	 */
	public ElementaryRangeReference getCashbaloReference() {
		return cashbalo.getReference();
	}

	/**
	 * Getter for cashbalo attribute.
	 * @return cashbalo attribute
	 */
	public String getCashbalo() {
		return cashbalo.getValue();
	}

	/**
	 * Setter for cashbalo attribute.
	 * @param cashbalo the new value of cashbalo
	 */
	public void setCashbalo(String cashbalo) {
		this.cashbalo.setValue(cashbalo);
	}
	/**
	 * Gets the reference for attribute declamtc.
	 * @return the declamtc attribute reference
	 */
	public ElementaryRangeReference getDeclamtcReference() {
		return declamtc.getReference();
	}

	/**
	 * Getter for declamtc attribute.
	 * @return declamtc attribute
	 */
	public String getDeclamtc() {
		return declamtc.getValue();
	}

	/**
	 * Setter for declamtc attribute.
	 * @param declamtc the new value of declamtc
	 */
	public void setDeclamtc(String declamtc) {
		this.declamtc.setValue(declamtc);
	}
	/**
	 * Gets the reference for attribute declamtp.
	 * @return the declamtp attribute reference
	 */
	public ElementaryRangeReference getDeclamtpReference() {
		return declamtp.getReference();
	}

	/**
	 * Getter for declamtp attribute.
	 * @return declamtp attribute
	 */
	public String getDeclamtp() {
		return declamtp.getValue();
	}

	/**
	 * Setter for declamtp attribute.
	 * @param declamtp the new value of declamtp
	 */
	public void setDeclamtp(String declamtp) {
		this.declamtp.setValue(declamtp);
	}
	/**
	 * Gets the reference for attribute declamth.
	 * @return the declamth attribute reference
	 */
	public ElementaryRangeReference getDeclamthReference() {
		return declamth.getReference();
	}

	/**
	 * Getter for declamth attribute.
	 * @return declamth attribute
	 */
	public String getDeclamth() {
		return declamth.getValue();
	}

	/**
	 * Setter for declamth attribute.
	 * @param declamth the new value of declamth
	 */
	public void setDeclamth(String declamth) {
		this.declamth.setValue(declamth);
	}
	/**
	 * Gets the reference for attribute declamtv.
	 * @return the declamtv attribute reference
	 */
	public ElementaryRangeReference getDeclamtvReference() {
		return declamtv.getReference();
	}

	/**
	 * Getter for declamtv attribute.
	 * @return declamtv attribute
	 */
	public String getDeclamtv() {
		return declamtv.getValue();
	}

	/**
	 * Setter for declamtv attribute.
	 * @param declamtv the new value of declamtv
	 */
	public void setDeclamtv(String declamtv) {
		this.declamtv.setValue(declamtv);
	}
	/**
	 * Gets the reference for attribute declamto.
	 * @return the declamto attribute reference
	 */
	public ElementaryRangeReference getDeclamtoReference() {
		return declamto.getReference();
	}

	/**
	 * Getter for declamto attribute.
	 * @return declamto attribute
	 */
	public String getDeclamto() {
		return declamto.getValue();
	}

	/**
	 * Setter for declamto attribute.
	 * @param declamto the new value of declamto
	 */
	public void setDeclamto(String declamto) {
		this.declamto.setValue(declamto);
	}
	/**
	 * Gets the reference for attribute sel0001c.
	 * @return the sel0001c attribute reference
	 */
	public ElementaryRangeReference getSel0001cReference() {
		return sel0001c.getReference();
	}

	/**
	 * Getter for sel0001c attribute.
	 * @return sel0001c attribute
	 */
	public String getSel0001c() {
		return sel0001c.getValue();
	}

	/**
	 * Setter for sel0001c attribute.
	 * @param sel0001c the new value of sel0001c
	 */
	public void setSel0001c(String sel0001c) {
		this.sel0001c.setValue(sel0001c);
	}
	/**
	 * Gets the reference for attribute sel0001p.
	 * @return the sel0001p attribute reference
	 */
	public ElementaryRangeReference getSel0001pReference() {
		return sel0001p.getReference();
	}

	/**
	 * Getter for sel0001p attribute.
	 * @return sel0001p attribute
	 */
	public String getSel0001p() {
		return sel0001p.getValue();
	}

	/**
	 * Setter for sel0001p attribute.
	 * @param sel0001p the new value of sel0001p
	 */
	public void setSel0001p(String sel0001p) {
		this.sel0001p.setValue(sel0001p);
	}
	/**
	 * Gets the reference for attribute sel0001h.
	 * @return the sel0001h attribute reference
	 */
	public ElementaryRangeReference getSel0001hReference() {
		return sel0001h.getReference();
	}

	/**
	 * Getter for sel0001h attribute.
	 * @return sel0001h attribute
	 */
	public String getSel0001h() {
		return sel0001h.getValue();
	}

	/**
	 * Setter for sel0001h attribute.
	 * @param sel0001h the new value of sel0001h
	 */
	public void setSel0001h(String sel0001h) {
		this.sel0001h.setValue(sel0001h);
	}
	/**
	 * Gets the reference for attribute sel0001v.
	 * @return the sel0001v attribute reference
	 */
	public ElementaryRangeReference getSel0001vReference() {
		return sel0001v.getReference();
	}

	/**
	 * Getter for sel0001v attribute.
	 * @return sel0001v attribute
	 */
	public String getSel0001v() {
		return sel0001v.getValue();
	}

	/**
	 * Setter for sel0001v attribute.
	 * @param sel0001v the new value of sel0001v
	 */
	public void setSel0001v(String sel0001v) {
		this.sel0001v.setValue(sel0001v);
	}
	/**
	 * Gets the reference for attribute sel0001o.
	 * @return the sel0001o attribute reference
	 */
	public ElementaryRangeReference getSel0001oReference() {
		return sel0001o.getReference();
	}

	/**
	 * Getter for sel0001o attribute.
	 * @return sel0001o attribute
	 */
	public String getSel0001o() {
		return sel0001o.getValue();
	}

	/**
	 * Setter for sel0001o attribute.
	 * @param sel0001o the new value of sel0001o
	 */
	public void setSel0001o(String sel0001o) {
		this.sel0001o.setValue(sel0001o);
	}
	/**
	 * Gets the reference for attribute trnid01c.
	 * @return the trnid01c attribute reference
	 */
	public ElementaryRangeReference getTrnid01cReference() {
		return trnid01c.getReference();
	}

	/**
	 * Getter for trnid01c attribute.
	 * @return trnid01c attribute
	 */
	public String getTrnid01c() {
		return trnid01c.getValue();
	}

	/**
	 * Setter for trnid01c attribute.
	 * @param trnid01c the new value of trnid01c
	 */
	public void setTrnid01c(String trnid01c) {
		this.trnid01c.setValue(trnid01c);
	}
	/**
	 * Gets the reference for attribute trnid01p.
	 * @return the trnid01p attribute reference
	 */
	public ElementaryRangeReference getTrnid01pReference() {
		return trnid01p.getReference();
	}

	/**
	 * Getter for trnid01p attribute.
	 * @return trnid01p attribute
	 */
	public String getTrnid01p() {
		return trnid01p.getValue();
	}

	/**
	 * Setter for trnid01p attribute.
	 * @param trnid01p the new value of trnid01p
	 */
	public void setTrnid01p(String trnid01p) {
		this.trnid01p.setValue(trnid01p);
	}
	/**
	 * Gets the reference for attribute trnid01h.
	 * @return the trnid01h attribute reference
	 */
	public ElementaryRangeReference getTrnid01hReference() {
		return trnid01h.getReference();
	}

	/**
	 * Getter for trnid01h attribute.
	 * @return trnid01h attribute
	 */
	public String getTrnid01h() {
		return trnid01h.getValue();
	}

	/**
	 * Setter for trnid01h attribute.
	 * @param trnid01h the new value of trnid01h
	 */
	public void setTrnid01h(String trnid01h) {
		this.trnid01h.setValue(trnid01h);
	}
	/**
	 * Gets the reference for attribute trnid01v.
	 * @return the trnid01v attribute reference
	 */
	public ElementaryRangeReference getTrnid01vReference() {
		return trnid01v.getReference();
	}

	/**
	 * Getter for trnid01v attribute.
	 * @return trnid01v attribute
	 */
	public String getTrnid01v() {
		return trnid01v.getValue();
	}

	/**
	 * Setter for trnid01v attribute.
	 * @param trnid01v the new value of trnid01v
	 */
	public void setTrnid01v(String trnid01v) {
		this.trnid01v.setValue(trnid01v);
	}
	/**
	 * Gets the reference for attribute trnid01o.
	 * @return the trnid01o attribute reference
	 */
	public ElementaryRangeReference getTrnid01oReference() {
		return trnid01o.getReference();
	}

	/**
	 * Getter for trnid01o attribute.
	 * @return trnid01o attribute
	 */
	public String getTrnid01o() {
		return trnid01o.getValue();
	}

	/**
	 * Setter for trnid01o attribute.
	 * @param trnid01o the new value of trnid01o
	 */
	public void setTrnid01o(String trnid01o) {
		this.trnid01o.setValue(trnid01o);
	}
	/**
	 * Gets the reference for attribute pdate01c.
	 * @return the pdate01c attribute reference
	 */
	public ElementaryRangeReference getPdate01cReference() {
		return pdate01c.getReference();
	}

	/**
	 * Getter for pdate01c attribute.
	 * @return pdate01c attribute
	 */
	public String getPdate01c() {
		return pdate01c.getValue();
	}

	/**
	 * Setter for pdate01c attribute.
	 * @param pdate01c the new value of pdate01c
	 */
	public void setPdate01c(String pdate01c) {
		this.pdate01c.setValue(pdate01c);
	}
	/**
	 * Gets the reference for attribute pdate01p.
	 * @return the pdate01p attribute reference
	 */
	public ElementaryRangeReference getPdate01pReference() {
		return pdate01p.getReference();
	}

	/**
	 * Getter for pdate01p attribute.
	 * @return pdate01p attribute
	 */
	public String getPdate01p() {
		return pdate01p.getValue();
	}

	/**
	 * Setter for pdate01p attribute.
	 * @param pdate01p the new value of pdate01p
	 */
	public void setPdate01p(String pdate01p) {
		this.pdate01p.setValue(pdate01p);
	}
	/**
	 * Gets the reference for attribute pdate01h.
	 * @return the pdate01h attribute reference
	 */
	public ElementaryRangeReference getPdate01hReference() {
		return pdate01h.getReference();
	}

	/**
	 * Getter for pdate01h attribute.
	 * @return pdate01h attribute
	 */
	public String getPdate01h() {
		return pdate01h.getValue();
	}

	/**
	 * Setter for pdate01h attribute.
	 * @param pdate01h the new value of pdate01h
	 */
	public void setPdate01h(String pdate01h) {
		this.pdate01h.setValue(pdate01h);
	}
	/**
	 * Gets the reference for attribute pdate01v.
	 * @return the pdate01v attribute reference
	 */
	public ElementaryRangeReference getPdate01vReference() {
		return pdate01v.getReference();
	}

	/**
	 * Getter for pdate01v attribute.
	 * @return pdate01v attribute
	 */
	public String getPdate01v() {
		return pdate01v.getValue();
	}

	/**
	 * Setter for pdate01v attribute.
	 * @param pdate01v the new value of pdate01v
	 */
	public void setPdate01v(String pdate01v) {
		this.pdate01v.setValue(pdate01v);
	}
	/**
	 * Gets the reference for attribute pdate01o.
	 * @return the pdate01o attribute reference
	 */
	public ElementaryRangeReference getPdate01oReference() {
		return pdate01o.getReference();
	}

	/**
	 * Getter for pdate01o attribute.
	 * @return pdate01o attribute
	 */
	public String getPdate01o() {
		return pdate01o.getValue();
	}

	/**
	 * Setter for pdate01o attribute.
	 * @param pdate01o the new value of pdate01o
	 */
	public void setPdate01o(String pdate01o) {
		this.pdate01o.setValue(pdate01o);
	}
	/**
	 * Gets the reference for attribute ptime01c.
	 * @return the ptime01c attribute reference
	 */
	public ElementaryRangeReference getPtime01cReference() {
		return ptime01c.getReference();
	}

	/**
	 * Getter for ptime01c attribute.
	 * @return ptime01c attribute
	 */
	public String getPtime01c() {
		return ptime01c.getValue();
	}

	/**
	 * Setter for ptime01c attribute.
	 * @param ptime01c the new value of ptime01c
	 */
	public void setPtime01c(String ptime01c) {
		this.ptime01c.setValue(ptime01c);
	}
	/**
	 * Gets the reference for attribute ptime01p.
	 * @return the ptime01p attribute reference
	 */
	public ElementaryRangeReference getPtime01pReference() {
		return ptime01p.getReference();
	}

	/**
	 * Getter for ptime01p attribute.
	 * @return ptime01p attribute
	 */
	public String getPtime01p() {
		return ptime01p.getValue();
	}

	/**
	 * Setter for ptime01p attribute.
	 * @param ptime01p the new value of ptime01p
	 */
	public void setPtime01p(String ptime01p) {
		this.ptime01p.setValue(ptime01p);
	}
	/**
	 * Gets the reference for attribute ptime01h.
	 * @return the ptime01h attribute reference
	 */
	public ElementaryRangeReference getPtime01hReference() {
		return ptime01h.getReference();
	}

	/**
	 * Getter for ptime01h attribute.
	 * @return ptime01h attribute
	 */
	public String getPtime01h() {
		return ptime01h.getValue();
	}

	/**
	 * Setter for ptime01h attribute.
	 * @param ptime01h the new value of ptime01h
	 */
	public void setPtime01h(String ptime01h) {
		this.ptime01h.setValue(ptime01h);
	}
	/**
	 * Gets the reference for attribute ptime01v.
	 * @return the ptime01v attribute reference
	 */
	public ElementaryRangeReference getPtime01vReference() {
		return ptime01v.getReference();
	}

	/**
	 * Getter for ptime01v attribute.
	 * @return ptime01v attribute
	 */
	public String getPtime01v() {
		return ptime01v.getValue();
	}

	/**
	 * Setter for ptime01v attribute.
	 * @param ptime01v the new value of ptime01v
	 */
	public void setPtime01v(String ptime01v) {
		this.ptime01v.setValue(ptime01v);
	}
	/**
	 * Gets the reference for attribute ptime01o.
	 * @return the ptime01o attribute reference
	 */
	public ElementaryRangeReference getPtime01oReference() {
		return ptime01o.getReference();
	}

	/**
	 * Getter for ptime01o attribute.
	 * @return ptime01o attribute
	 */
	public String getPtime01o() {
		return ptime01o.getValue();
	}

	/**
	 * Setter for ptime01o attribute.
	 * @param ptime01o the new value of ptime01o
	 */
	public void setPtime01o(String ptime01o) {
		this.ptime01o.setValue(ptime01o);
	}
	/**
	 * Gets the reference for attribute ptype01c.
	 * @return the ptype01c attribute reference
	 */
	public ElementaryRangeReference getPtype01cReference() {
		return ptype01c.getReference();
	}

	/**
	 * Getter for ptype01c attribute.
	 * @return ptype01c attribute
	 */
	public String getPtype01c() {
		return ptype01c.getValue();
	}

	/**
	 * Setter for ptype01c attribute.
	 * @param ptype01c the new value of ptype01c
	 */
	public void setPtype01c(String ptype01c) {
		this.ptype01c.setValue(ptype01c);
	}
	/**
	 * Gets the reference for attribute ptype01p.
	 * @return the ptype01p attribute reference
	 */
	public ElementaryRangeReference getPtype01pReference() {
		return ptype01p.getReference();
	}

	/**
	 * Getter for ptype01p attribute.
	 * @return ptype01p attribute
	 */
	public String getPtype01p() {
		return ptype01p.getValue();
	}

	/**
	 * Setter for ptype01p attribute.
	 * @param ptype01p the new value of ptype01p
	 */
	public void setPtype01p(String ptype01p) {
		this.ptype01p.setValue(ptype01p);
	}
	/**
	 * Gets the reference for attribute ptype01h.
	 * @return the ptype01h attribute reference
	 */
	public ElementaryRangeReference getPtype01hReference() {
		return ptype01h.getReference();
	}

	/**
	 * Getter for ptype01h attribute.
	 * @return ptype01h attribute
	 */
	public String getPtype01h() {
		return ptype01h.getValue();
	}

	/**
	 * Setter for ptype01h attribute.
	 * @param ptype01h the new value of ptype01h
	 */
	public void setPtype01h(String ptype01h) {
		this.ptype01h.setValue(ptype01h);
	}
	/**
	 * Gets the reference for attribute ptype01v.
	 * @return the ptype01v attribute reference
	 */
	public ElementaryRangeReference getPtype01vReference() {
		return ptype01v.getReference();
	}

	/**
	 * Getter for ptype01v attribute.
	 * @return ptype01v attribute
	 */
	public String getPtype01v() {
		return ptype01v.getValue();
	}

	/**
	 * Setter for ptype01v attribute.
	 * @param ptype01v the new value of ptype01v
	 */
	public void setPtype01v(String ptype01v) {
		this.ptype01v.setValue(ptype01v);
	}
	/**
	 * Gets the reference for attribute ptype01o.
	 * @return the ptype01o attribute reference
	 */
	public ElementaryRangeReference getPtype01oReference() {
		return ptype01o.getReference();
	}

	/**
	 * Getter for ptype01o attribute.
	 * @return ptype01o attribute
	 */
	public String getPtype01o() {
		return ptype01o.getValue();
	}

	/**
	 * Setter for ptype01o attribute.
	 * @param ptype01o the new value of ptype01o
	 */
	public void setPtype01o(String ptype01o) {
		this.ptype01o.setValue(ptype01o);
	}
	/**
	 * Gets the reference for attribute paprv01c.
	 * @return the paprv01c attribute reference
	 */
	public ElementaryRangeReference getPaprv01cReference() {
		return paprv01c.getReference();
	}

	/**
	 * Getter for paprv01c attribute.
	 * @return paprv01c attribute
	 */
	public String getPaprv01c() {
		return paprv01c.getValue();
	}

	/**
	 * Setter for paprv01c attribute.
	 * @param paprv01c the new value of paprv01c
	 */
	public void setPaprv01c(String paprv01c) {
		this.paprv01c.setValue(paprv01c);
	}
	/**
	 * Gets the reference for attribute paprv01p.
	 * @return the paprv01p attribute reference
	 */
	public ElementaryRangeReference getPaprv01pReference() {
		return paprv01p.getReference();
	}

	/**
	 * Getter for paprv01p attribute.
	 * @return paprv01p attribute
	 */
	public String getPaprv01p() {
		return paprv01p.getValue();
	}

	/**
	 * Setter for paprv01p attribute.
	 * @param paprv01p the new value of paprv01p
	 */
	public void setPaprv01p(String paprv01p) {
		this.paprv01p.setValue(paprv01p);
	}
	/**
	 * Gets the reference for attribute paprv01h.
	 * @return the paprv01h attribute reference
	 */
	public ElementaryRangeReference getPaprv01hReference() {
		return paprv01h.getReference();
	}

	/**
	 * Getter for paprv01h attribute.
	 * @return paprv01h attribute
	 */
	public String getPaprv01h() {
		return paprv01h.getValue();
	}

	/**
	 * Setter for paprv01h attribute.
	 * @param paprv01h the new value of paprv01h
	 */
	public void setPaprv01h(String paprv01h) {
		this.paprv01h.setValue(paprv01h);
	}
	/**
	 * Gets the reference for attribute paprv01v.
	 * @return the paprv01v attribute reference
	 */
	public ElementaryRangeReference getPaprv01vReference() {
		return paprv01v.getReference();
	}

	/**
	 * Getter for paprv01v attribute.
	 * @return paprv01v attribute
	 */
	public String getPaprv01v() {
		return paprv01v.getValue();
	}

	/**
	 * Setter for paprv01v attribute.
	 * @param paprv01v the new value of paprv01v
	 */
	public void setPaprv01v(String paprv01v) {
		this.paprv01v.setValue(paprv01v);
	}
	/**
	 * Gets the reference for attribute paprv01o.
	 * @return the paprv01o attribute reference
	 */
	public ElementaryRangeReference getPaprv01oReference() {
		return paprv01o.getReference();
	}

	/**
	 * Getter for paprv01o attribute.
	 * @return paprv01o attribute
	 */
	public String getPaprv01o() {
		return paprv01o.getValue();
	}

	/**
	 * Setter for paprv01o attribute.
	 * @param paprv01o the new value of paprv01o
	 */
	public void setPaprv01o(String paprv01o) {
		this.paprv01o.setValue(paprv01o);
	}
	/**
	 * Gets the reference for attribute pstat01c.
	 * @return the pstat01c attribute reference
	 */
	public ElementaryRangeReference getPstat01cReference() {
		return pstat01c.getReference();
	}

	/**
	 * Getter for pstat01c attribute.
	 * @return pstat01c attribute
	 */
	public String getPstat01c() {
		return pstat01c.getValue();
	}

	/**
	 * Setter for pstat01c attribute.
	 * @param pstat01c the new value of pstat01c
	 */
	public void setPstat01c(String pstat01c) {
		this.pstat01c.setValue(pstat01c);
	}
	/**
	 * Gets the reference for attribute pstat01p.
	 * @return the pstat01p attribute reference
	 */
	public ElementaryRangeReference getPstat01pReference() {
		return pstat01p.getReference();
	}

	/**
	 * Getter for pstat01p attribute.
	 * @return pstat01p attribute
	 */
	public String getPstat01p() {
		return pstat01p.getValue();
	}

	/**
	 * Setter for pstat01p attribute.
	 * @param pstat01p the new value of pstat01p
	 */
	public void setPstat01p(String pstat01p) {
		this.pstat01p.setValue(pstat01p);
	}
	/**
	 * Gets the reference for attribute pstat01h.
	 * @return the pstat01h attribute reference
	 */
	public ElementaryRangeReference getPstat01hReference() {
		return pstat01h.getReference();
	}

	/**
	 * Getter for pstat01h attribute.
	 * @return pstat01h attribute
	 */
	public String getPstat01h() {
		return pstat01h.getValue();
	}

	/**
	 * Setter for pstat01h attribute.
	 * @param pstat01h the new value of pstat01h
	 */
	public void setPstat01h(String pstat01h) {
		this.pstat01h.setValue(pstat01h);
	}
	/**
	 * Gets the reference for attribute pstat01v.
	 * @return the pstat01v attribute reference
	 */
	public ElementaryRangeReference getPstat01vReference() {
		return pstat01v.getReference();
	}

	/**
	 * Getter for pstat01v attribute.
	 * @return pstat01v attribute
	 */
	public String getPstat01v() {
		return pstat01v.getValue();
	}

	/**
	 * Setter for pstat01v attribute.
	 * @param pstat01v the new value of pstat01v
	 */
	public void setPstat01v(String pstat01v) {
		this.pstat01v.setValue(pstat01v);
	}
	/**
	 * Gets the reference for attribute pstat01o.
	 * @return the pstat01o attribute reference
	 */
	public ElementaryRangeReference getPstat01oReference() {
		return pstat01o.getReference();
	}

	/**
	 * Getter for pstat01o attribute.
	 * @return pstat01o attribute
	 */
	public String getPstat01o() {
		return pstat01o.getValue();
	}

	/**
	 * Setter for pstat01o attribute.
	 * @param pstat01o the new value of pstat01o
	 */
	public void setPstat01o(String pstat01o) {
		this.pstat01o.setValue(pstat01o);
	}
	/**
	 * Gets the reference for attribute pamt001c.
	 * @return the pamt001c attribute reference
	 */
	public ElementaryRangeReference getPamt001cReference() {
		return pamt001c.getReference();
	}

	/**
	 * Getter for pamt001c attribute.
	 * @return pamt001c attribute
	 */
	public String getPamt001c() {
		return pamt001c.getValue();
	}

	/**
	 * Setter for pamt001c attribute.
	 * @param pamt001c the new value of pamt001c
	 */
	public void setPamt001c(String pamt001c) {
		this.pamt001c.setValue(pamt001c);
	}
	/**
	 * Gets the reference for attribute pamt001p.
	 * @return the pamt001p attribute reference
	 */
	public ElementaryRangeReference getPamt001pReference() {
		return pamt001p.getReference();
	}

	/**
	 * Getter for pamt001p attribute.
	 * @return pamt001p attribute
	 */
	public String getPamt001p() {
		return pamt001p.getValue();
	}

	/**
	 * Setter for pamt001p attribute.
	 * @param pamt001p the new value of pamt001p
	 */
	public void setPamt001p(String pamt001p) {
		this.pamt001p.setValue(pamt001p);
	}
	/**
	 * Gets the reference for attribute pamt001h.
	 * @return the pamt001h attribute reference
	 */
	public ElementaryRangeReference getPamt001hReference() {
		return pamt001h.getReference();
	}

	/**
	 * Getter for pamt001h attribute.
	 * @return pamt001h attribute
	 */
	public String getPamt001h() {
		return pamt001h.getValue();
	}

	/**
	 * Setter for pamt001h attribute.
	 * @param pamt001h the new value of pamt001h
	 */
	public void setPamt001h(String pamt001h) {
		this.pamt001h.setValue(pamt001h);
	}
	/**
	 * Gets the reference for attribute pamt001v.
	 * @return the pamt001v attribute reference
	 */
	public ElementaryRangeReference getPamt001vReference() {
		return pamt001v.getReference();
	}

	/**
	 * Getter for pamt001v attribute.
	 * @return pamt001v attribute
	 */
	public String getPamt001v() {
		return pamt001v.getValue();
	}

	/**
	 * Setter for pamt001v attribute.
	 * @param pamt001v the new value of pamt001v
	 */
	public void setPamt001v(String pamt001v) {
		this.pamt001v.setValue(pamt001v);
	}
	/**
	 * Gets the reference for attribute pamt001o.
	 * @return the pamt001o attribute reference
	 */
	public ElementaryRangeReference getPamt001oReference() {
		return pamt001o.getReference();
	}

	/**
	 * Getter for pamt001o attribute.
	 * @return pamt001o attribute
	 */
	public String getPamt001o() {
		return pamt001o.getValue();
	}

	/**
	 * Setter for pamt001o attribute.
	 * @param pamt001o the new value of pamt001o
	 */
	public void setPamt001o(String pamt001o) {
		this.pamt001o.setValue(pamt001o);
	}
	/**
	 * Gets the reference for attribute sel0002c.
	 * @return the sel0002c attribute reference
	 */
	public ElementaryRangeReference getSel0002cReference() {
		return sel0002c.getReference();
	}

	/**
	 * Getter for sel0002c attribute.
	 * @return sel0002c attribute
	 */
	public String getSel0002c() {
		return sel0002c.getValue();
	}

	/**
	 * Setter for sel0002c attribute.
	 * @param sel0002c the new value of sel0002c
	 */
	public void setSel0002c(String sel0002c) {
		this.sel0002c.setValue(sel0002c);
	}
	/**
	 * Gets the reference for attribute sel0002p.
	 * @return the sel0002p attribute reference
	 */
	public ElementaryRangeReference getSel0002pReference() {
		return sel0002p.getReference();
	}

	/**
	 * Getter for sel0002p attribute.
	 * @return sel0002p attribute
	 */
	public String getSel0002p() {
		return sel0002p.getValue();
	}

	/**
	 * Setter for sel0002p attribute.
	 * @param sel0002p the new value of sel0002p
	 */
	public void setSel0002p(String sel0002p) {
		this.sel0002p.setValue(sel0002p);
	}
	/**
	 * Gets the reference for attribute sel0002h.
	 * @return the sel0002h attribute reference
	 */
	public ElementaryRangeReference getSel0002hReference() {
		return sel0002h.getReference();
	}

	/**
	 * Getter for sel0002h attribute.
	 * @return sel0002h attribute
	 */
	public String getSel0002h() {
		return sel0002h.getValue();
	}

	/**
	 * Setter for sel0002h attribute.
	 * @param sel0002h the new value of sel0002h
	 */
	public void setSel0002h(String sel0002h) {
		this.sel0002h.setValue(sel0002h);
	}
	/**
	 * Gets the reference for attribute sel0002v.
	 * @return the sel0002v attribute reference
	 */
	public ElementaryRangeReference getSel0002vReference() {
		return sel0002v.getReference();
	}

	/**
	 * Getter for sel0002v attribute.
	 * @return sel0002v attribute
	 */
	public String getSel0002v() {
		return sel0002v.getValue();
	}

	/**
	 * Setter for sel0002v attribute.
	 * @param sel0002v the new value of sel0002v
	 */
	public void setSel0002v(String sel0002v) {
		this.sel0002v.setValue(sel0002v);
	}
	/**
	 * Gets the reference for attribute sel0002o.
	 * @return the sel0002o attribute reference
	 */
	public ElementaryRangeReference getSel0002oReference() {
		return sel0002o.getReference();
	}

	/**
	 * Getter for sel0002o attribute.
	 * @return sel0002o attribute
	 */
	public String getSel0002o() {
		return sel0002o.getValue();
	}

	/**
	 * Setter for sel0002o attribute.
	 * @param sel0002o the new value of sel0002o
	 */
	public void setSel0002o(String sel0002o) {
		this.sel0002o.setValue(sel0002o);
	}
	/**
	 * Gets the reference for attribute trnid02c.
	 * @return the trnid02c attribute reference
	 */
	public ElementaryRangeReference getTrnid02cReference() {
		return trnid02c.getReference();
	}

	/**
	 * Getter for trnid02c attribute.
	 * @return trnid02c attribute
	 */
	public String getTrnid02c() {
		return trnid02c.getValue();
	}

	/**
	 * Setter for trnid02c attribute.
	 * @param trnid02c the new value of trnid02c
	 */
	public void setTrnid02c(String trnid02c) {
		this.trnid02c.setValue(trnid02c);
	}
	/**
	 * Gets the reference for attribute trnid02p.
	 * @return the trnid02p attribute reference
	 */
	public ElementaryRangeReference getTrnid02pReference() {
		return trnid02p.getReference();
	}

	/**
	 * Getter for trnid02p attribute.
	 * @return trnid02p attribute
	 */
	public String getTrnid02p() {
		return trnid02p.getValue();
	}

	/**
	 * Setter for trnid02p attribute.
	 * @param trnid02p the new value of trnid02p
	 */
	public void setTrnid02p(String trnid02p) {
		this.trnid02p.setValue(trnid02p);
	}
	/**
	 * Gets the reference for attribute trnid02h.
	 * @return the trnid02h attribute reference
	 */
	public ElementaryRangeReference getTrnid02hReference() {
		return trnid02h.getReference();
	}

	/**
	 * Getter for trnid02h attribute.
	 * @return trnid02h attribute
	 */
	public String getTrnid02h() {
		return trnid02h.getValue();
	}

	/**
	 * Setter for trnid02h attribute.
	 * @param trnid02h the new value of trnid02h
	 */
	public void setTrnid02h(String trnid02h) {
		this.trnid02h.setValue(trnid02h);
	}
	/**
	 * Gets the reference for attribute trnid02v.
	 * @return the trnid02v attribute reference
	 */
	public ElementaryRangeReference getTrnid02vReference() {
		return trnid02v.getReference();
	}

	/**
	 * Getter for trnid02v attribute.
	 * @return trnid02v attribute
	 */
	public String getTrnid02v() {
		return trnid02v.getValue();
	}

	/**
	 * Setter for trnid02v attribute.
	 * @param trnid02v the new value of trnid02v
	 */
	public void setTrnid02v(String trnid02v) {
		this.trnid02v.setValue(trnid02v);
	}
	/**
	 * Gets the reference for attribute trnid02o.
	 * @return the trnid02o attribute reference
	 */
	public ElementaryRangeReference getTrnid02oReference() {
		return trnid02o.getReference();
	}

	/**
	 * Getter for trnid02o attribute.
	 * @return trnid02o attribute
	 */
	public String getTrnid02o() {
		return trnid02o.getValue();
	}

	/**
	 * Setter for trnid02o attribute.
	 * @param trnid02o the new value of trnid02o
	 */
	public void setTrnid02o(String trnid02o) {
		this.trnid02o.setValue(trnid02o);
	}
	/**
	 * Gets the reference for attribute pdate02c.
	 * @return the pdate02c attribute reference
	 */
	public ElementaryRangeReference getPdate02cReference() {
		return pdate02c.getReference();
	}

	/**
	 * Getter for pdate02c attribute.
	 * @return pdate02c attribute
	 */
	public String getPdate02c() {
		return pdate02c.getValue();
	}

	/**
	 * Setter for pdate02c attribute.
	 * @param pdate02c the new value of pdate02c
	 */
	public void setPdate02c(String pdate02c) {
		this.pdate02c.setValue(pdate02c);
	}
	/**
	 * Gets the reference for attribute pdate02p.
	 * @return the pdate02p attribute reference
	 */
	public ElementaryRangeReference getPdate02pReference() {
		return pdate02p.getReference();
	}

	/**
	 * Getter for pdate02p attribute.
	 * @return pdate02p attribute
	 */
	public String getPdate02p() {
		return pdate02p.getValue();
	}

	/**
	 * Setter for pdate02p attribute.
	 * @param pdate02p the new value of pdate02p
	 */
	public void setPdate02p(String pdate02p) {
		this.pdate02p.setValue(pdate02p);
	}
	/**
	 * Gets the reference for attribute pdate02h.
	 * @return the pdate02h attribute reference
	 */
	public ElementaryRangeReference getPdate02hReference() {
		return pdate02h.getReference();
	}

	/**
	 * Getter for pdate02h attribute.
	 * @return pdate02h attribute
	 */
	public String getPdate02h() {
		return pdate02h.getValue();
	}

	/**
	 * Setter for pdate02h attribute.
	 * @param pdate02h the new value of pdate02h
	 */
	public void setPdate02h(String pdate02h) {
		this.pdate02h.setValue(pdate02h);
	}
	/**
	 * Gets the reference for attribute pdate02v.
	 * @return the pdate02v attribute reference
	 */
	public ElementaryRangeReference getPdate02vReference() {
		return pdate02v.getReference();
	}

	/**
	 * Getter for pdate02v attribute.
	 * @return pdate02v attribute
	 */
	public String getPdate02v() {
		return pdate02v.getValue();
	}

	/**
	 * Setter for pdate02v attribute.
	 * @param pdate02v the new value of pdate02v
	 */
	public void setPdate02v(String pdate02v) {
		this.pdate02v.setValue(pdate02v);
	}
	/**
	 * Gets the reference for attribute pdate02o.
	 * @return the pdate02o attribute reference
	 */
	public ElementaryRangeReference getPdate02oReference() {
		return pdate02o.getReference();
	}

	/**
	 * Getter for pdate02o attribute.
	 * @return pdate02o attribute
	 */
	public String getPdate02o() {
		return pdate02o.getValue();
	}

	/**
	 * Setter for pdate02o attribute.
	 * @param pdate02o the new value of pdate02o
	 */
	public void setPdate02o(String pdate02o) {
		this.pdate02o.setValue(pdate02o);
	}
	/**
	 * Gets the reference for attribute ptime02c.
	 * @return the ptime02c attribute reference
	 */
	public ElementaryRangeReference getPtime02cReference() {
		return ptime02c.getReference();
	}

	/**
	 * Getter for ptime02c attribute.
	 * @return ptime02c attribute
	 */
	public String getPtime02c() {
		return ptime02c.getValue();
	}

	/**
	 * Setter for ptime02c attribute.
	 * @param ptime02c the new value of ptime02c
	 */
	public void setPtime02c(String ptime02c) {
		this.ptime02c.setValue(ptime02c);
	}
	/**
	 * Gets the reference for attribute ptime02p.
	 * @return the ptime02p attribute reference
	 */
	public ElementaryRangeReference getPtime02pReference() {
		return ptime02p.getReference();
	}

	/**
	 * Getter for ptime02p attribute.
	 * @return ptime02p attribute
	 */
	public String getPtime02p() {
		return ptime02p.getValue();
	}

	/**
	 * Setter for ptime02p attribute.
	 * @param ptime02p the new value of ptime02p
	 */
	public void setPtime02p(String ptime02p) {
		this.ptime02p.setValue(ptime02p);
	}
	/**
	 * Gets the reference for attribute ptime02h.
	 * @return the ptime02h attribute reference
	 */
	public ElementaryRangeReference getPtime02hReference() {
		return ptime02h.getReference();
	}

	/**
	 * Getter for ptime02h attribute.
	 * @return ptime02h attribute
	 */
	public String getPtime02h() {
		return ptime02h.getValue();
	}

	/**
	 * Setter for ptime02h attribute.
	 * @param ptime02h the new value of ptime02h
	 */
	public void setPtime02h(String ptime02h) {
		this.ptime02h.setValue(ptime02h);
	}
	/**
	 * Gets the reference for attribute ptime02v.
	 * @return the ptime02v attribute reference
	 */
	public ElementaryRangeReference getPtime02vReference() {
		return ptime02v.getReference();
	}

	/**
	 * Getter for ptime02v attribute.
	 * @return ptime02v attribute
	 */
	public String getPtime02v() {
		return ptime02v.getValue();
	}

	/**
	 * Setter for ptime02v attribute.
	 * @param ptime02v the new value of ptime02v
	 */
	public void setPtime02v(String ptime02v) {
		this.ptime02v.setValue(ptime02v);
	}
	/**
	 * Gets the reference for attribute ptime02o.
	 * @return the ptime02o attribute reference
	 */
	public ElementaryRangeReference getPtime02oReference() {
		return ptime02o.getReference();
	}

	/**
	 * Getter for ptime02o attribute.
	 * @return ptime02o attribute
	 */
	public String getPtime02o() {
		return ptime02o.getValue();
	}

	/**
	 * Setter for ptime02o attribute.
	 * @param ptime02o the new value of ptime02o
	 */
	public void setPtime02o(String ptime02o) {
		this.ptime02o.setValue(ptime02o);
	}
	/**
	 * Gets the reference for attribute ptype02c.
	 * @return the ptype02c attribute reference
	 */
	public ElementaryRangeReference getPtype02cReference() {
		return ptype02c.getReference();
	}

	/**
	 * Getter for ptype02c attribute.
	 * @return ptype02c attribute
	 */
	public String getPtype02c() {
		return ptype02c.getValue();
	}

	/**
	 * Setter for ptype02c attribute.
	 * @param ptype02c the new value of ptype02c
	 */
	public void setPtype02c(String ptype02c) {
		this.ptype02c.setValue(ptype02c);
	}
	/**
	 * Gets the reference for attribute ptype02p.
	 * @return the ptype02p attribute reference
	 */
	public ElementaryRangeReference getPtype02pReference() {
		return ptype02p.getReference();
	}

	/**
	 * Getter for ptype02p attribute.
	 * @return ptype02p attribute
	 */
	public String getPtype02p() {
		return ptype02p.getValue();
	}

	/**
	 * Setter for ptype02p attribute.
	 * @param ptype02p the new value of ptype02p
	 */
	public void setPtype02p(String ptype02p) {
		this.ptype02p.setValue(ptype02p);
	}
	/**
	 * Gets the reference for attribute ptype02h.
	 * @return the ptype02h attribute reference
	 */
	public ElementaryRangeReference getPtype02hReference() {
		return ptype02h.getReference();
	}

	/**
	 * Getter for ptype02h attribute.
	 * @return ptype02h attribute
	 */
	public String getPtype02h() {
		return ptype02h.getValue();
	}

	/**
	 * Setter for ptype02h attribute.
	 * @param ptype02h the new value of ptype02h
	 */
	public void setPtype02h(String ptype02h) {
		this.ptype02h.setValue(ptype02h);
	}
	/**
	 * Gets the reference for attribute ptype02v.
	 * @return the ptype02v attribute reference
	 */
	public ElementaryRangeReference getPtype02vReference() {
		return ptype02v.getReference();
	}

	/**
	 * Getter for ptype02v attribute.
	 * @return ptype02v attribute
	 */
	public String getPtype02v() {
		return ptype02v.getValue();
	}

	/**
	 * Setter for ptype02v attribute.
	 * @param ptype02v the new value of ptype02v
	 */
	public void setPtype02v(String ptype02v) {
		this.ptype02v.setValue(ptype02v);
	}
	/**
	 * Gets the reference for attribute ptype02o.
	 * @return the ptype02o attribute reference
	 */
	public ElementaryRangeReference getPtype02oReference() {
		return ptype02o.getReference();
	}

	/**
	 * Getter for ptype02o attribute.
	 * @return ptype02o attribute
	 */
	public String getPtype02o() {
		return ptype02o.getValue();
	}

	/**
	 * Setter for ptype02o attribute.
	 * @param ptype02o the new value of ptype02o
	 */
	public void setPtype02o(String ptype02o) {
		this.ptype02o.setValue(ptype02o);
	}
	/**
	 * Gets the reference for attribute paprv02c.
	 * @return the paprv02c attribute reference
	 */
	public ElementaryRangeReference getPaprv02cReference() {
		return paprv02c.getReference();
	}

	/**
	 * Getter for paprv02c attribute.
	 * @return paprv02c attribute
	 */
	public String getPaprv02c() {
		return paprv02c.getValue();
	}

	/**
	 * Setter for paprv02c attribute.
	 * @param paprv02c the new value of paprv02c
	 */
	public void setPaprv02c(String paprv02c) {
		this.paprv02c.setValue(paprv02c);
	}
	/**
	 * Gets the reference for attribute paprv02p.
	 * @return the paprv02p attribute reference
	 */
	public ElementaryRangeReference getPaprv02pReference() {
		return paprv02p.getReference();
	}

	/**
	 * Getter for paprv02p attribute.
	 * @return paprv02p attribute
	 */
	public String getPaprv02p() {
		return paprv02p.getValue();
	}

	/**
	 * Setter for paprv02p attribute.
	 * @param paprv02p the new value of paprv02p
	 */
	public void setPaprv02p(String paprv02p) {
		this.paprv02p.setValue(paprv02p);
	}
	/**
	 * Gets the reference for attribute paprv02h.
	 * @return the paprv02h attribute reference
	 */
	public ElementaryRangeReference getPaprv02hReference() {
		return paprv02h.getReference();
	}

	/**
	 * Getter for paprv02h attribute.
	 * @return paprv02h attribute
	 */
	public String getPaprv02h() {
		return paprv02h.getValue();
	}

	/**
	 * Setter for paprv02h attribute.
	 * @param paprv02h the new value of paprv02h
	 */
	public void setPaprv02h(String paprv02h) {
		this.paprv02h.setValue(paprv02h);
	}
	/**
	 * Gets the reference for attribute paprv02v.
	 * @return the paprv02v attribute reference
	 */
	public ElementaryRangeReference getPaprv02vReference() {
		return paprv02v.getReference();
	}

	/**
	 * Getter for paprv02v attribute.
	 * @return paprv02v attribute
	 */
	public String getPaprv02v() {
		return paprv02v.getValue();
	}

	/**
	 * Setter for paprv02v attribute.
	 * @param paprv02v the new value of paprv02v
	 */
	public void setPaprv02v(String paprv02v) {
		this.paprv02v.setValue(paprv02v);
	}
	/**
	 * Gets the reference for attribute paprv02o.
	 * @return the paprv02o attribute reference
	 */
	public ElementaryRangeReference getPaprv02oReference() {
		return paprv02o.getReference();
	}

	/**
	 * Getter for paprv02o attribute.
	 * @return paprv02o attribute
	 */
	public String getPaprv02o() {
		return paprv02o.getValue();
	}

	/**
	 * Setter for paprv02o attribute.
	 * @param paprv02o the new value of paprv02o
	 */
	public void setPaprv02o(String paprv02o) {
		this.paprv02o.setValue(paprv02o);
	}
	/**
	 * Gets the reference for attribute pstat02c.
	 * @return the pstat02c attribute reference
	 */
	public ElementaryRangeReference getPstat02cReference() {
		return pstat02c.getReference();
	}

	/**
	 * Getter for pstat02c attribute.
	 * @return pstat02c attribute
	 */
	public String getPstat02c() {
		return pstat02c.getValue();
	}

	/**
	 * Setter for pstat02c attribute.
	 * @param pstat02c the new value of pstat02c
	 */
	public void setPstat02c(String pstat02c) {
		this.pstat02c.setValue(pstat02c);
	}
	/**
	 * Gets the reference for attribute pstat02p.
	 * @return the pstat02p attribute reference
	 */
	public ElementaryRangeReference getPstat02pReference() {
		return pstat02p.getReference();
	}

	/**
	 * Getter for pstat02p attribute.
	 * @return pstat02p attribute
	 */
	public String getPstat02p() {
		return pstat02p.getValue();
	}

	/**
	 * Setter for pstat02p attribute.
	 * @param pstat02p the new value of pstat02p
	 */
	public void setPstat02p(String pstat02p) {
		this.pstat02p.setValue(pstat02p);
	}
	/**
	 * Gets the reference for attribute pstat02h.
	 * @return the pstat02h attribute reference
	 */
	public ElementaryRangeReference getPstat02hReference() {
		return pstat02h.getReference();
	}

	/**
	 * Getter for pstat02h attribute.
	 * @return pstat02h attribute
	 */
	public String getPstat02h() {
		return pstat02h.getValue();
	}

	/**
	 * Setter for pstat02h attribute.
	 * @param pstat02h the new value of pstat02h
	 */
	public void setPstat02h(String pstat02h) {
		this.pstat02h.setValue(pstat02h);
	}
	/**
	 * Gets the reference for attribute pstat02v.
	 * @return the pstat02v attribute reference
	 */
	public ElementaryRangeReference getPstat02vReference() {
		return pstat02v.getReference();
	}

	/**
	 * Getter for pstat02v attribute.
	 * @return pstat02v attribute
	 */
	public String getPstat02v() {
		return pstat02v.getValue();
	}

	/**
	 * Setter for pstat02v attribute.
	 * @param pstat02v the new value of pstat02v
	 */
	public void setPstat02v(String pstat02v) {
		this.pstat02v.setValue(pstat02v);
	}
	/**
	 * Gets the reference for attribute pstat02o.
	 * @return the pstat02o attribute reference
	 */
	public ElementaryRangeReference getPstat02oReference() {
		return pstat02o.getReference();
	}

	/**
	 * Getter for pstat02o attribute.
	 * @return pstat02o attribute
	 */
	public String getPstat02o() {
		return pstat02o.getValue();
	}

	/**
	 * Setter for pstat02o attribute.
	 * @param pstat02o the new value of pstat02o
	 */
	public void setPstat02o(String pstat02o) {
		this.pstat02o.setValue(pstat02o);
	}
	/**
	 * Gets the reference for attribute pamt002c.
	 * @return the pamt002c attribute reference
	 */
	public ElementaryRangeReference getPamt002cReference() {
		return pamt002c.getReference();
	}

	/**
	 * Getter for pamt002c attribute.
	 * @return pamt002c attribute
	 */
	public String getPamt002c() {
		return pamt002c.getValue();
	}

	/**
	 * Setter for pamt002c attribute.
	 * @param pamt002c the new value of pamt002c
	 */
	public void setPamt002c(String pamt002c) {
		this.pamt002c.setValue(pamt002c);
	}
	/**
	 * Gets the reference for attribute pamt002p.
	 * @return the pamt002p attribute reference
	 */
	public ElementaryRangeReference getPamt002pReference() {
		return pamt002p.getReference();
	}

	/**
	 * Getter for pamt002p attribute.
	 * @return pamt002p attribute
	 */
	public String getPamt002p() {
		return pamt002p.getValue();
	}

	/**
	 * Setter for pamt002p attribute.
	 * @param pamt002p the new value of pamt002p
	 */
	public void setPamt002p(String pamt002p) {
		this.pamt002p.setValue(pamt002p);
	}
	/**
	 * Gets the reference for attribute pamt002h.
	 * @return the pamt002h attribute reference
	 */
	public ElementaryRangeReference getPamt002hReference() {
		return pamt002h.getReference();
	}

	/**
	 * Getter for pamt002h attribute.
	 * @return pamt002h attribute
	 */
	public String getPamt002h() {
		return pamt002h.getValue();
	}

	/**
	 * Setter for pamt002h attribute.
	 * @param pamt002h the new value of pamt002h
	 */
	public void setPamt002h(String pamt002h) {
		this.pamt002h.setValue(pamt002h);
	}
	/**
	 * Gets the reference for attribute pamt002v.
	 * @return the pamt002v attribute reference
	 */
	public ElementaryRangeReference getPamt002vReference() {
		return pamt002v.getReference();
	}

	/**
	 * Getter for pamt002v attribute.
	 * @return pamt002v attribute
	 */
	public String getPamt002v() {
		return pamt002v.getValue();
	}

	/**
	 * Setter for pamt002v attribute.
	 * @param pamt002v the new value of pamt002v
	 */
	public void setPamt002v(String pamt002v) {
		this.pamt002v.setValue(pamt002v);
	}
	/**
	 * Gets the reference for attribute pamt002o.
	 * @return the pamt002o attribute reference
	 */
	public ElementaryRangeReference getPamt002oReference() {
		return pamt002o.getReference();
	}

	/**
	 * Getter for pamt002o attribute.
	 * @return pamt002o attribute
	 */
	public String getPamt002o() {
		return pamt002o.getValue();
	}

	/**
	 * Setter for pamt002o attribute.
	 * @param pamt002o the new value of pamt002o
	 */
	public void setPamt002o(String pamt002o) {
		this.pamt002o.setValue(pamt002o);
	}
	/**
	 * Gets the reference for attribute sel0003c.
	 * @return the sel0003c attribute reference
	 */
	public ElementaryRangeReference getSel0003cReference() {
		return sel0003c.getReference();
	}

	/**
	 * Getter for sel0003c attribute.
	 * @return sel0003c attribute
	 */
	public String getSel0003c() {
		return sel0003c.getValue();
	}

	/**
	 * Setter for sel0003c attribute.
	 * @param sel0003c the new value of sel0003c
	 */
	public void setSel0003c(String sel0003c) {
		this.sel0003c.setValue(sel0003c);
	}
	/**
	 * Gets the reference for attribute sel0003p.
	 * @return the sel0003p attribute reference
	 */
	public ElementaryRangeReference getSel0003pReference() {
		return sel0003p.getReference();
	}

	/**
	 * Getter for sel0003p attribute.
	 * @return sel0003p attribute
	 */
	public String getSel0003p() {
		return sel0003p.getValue();
	}

	/**
	 * Setter for sel0003p attribute.
	 * @param sel0003p the new value of sel0003p
	 */
	public void setSel0003p(String sel0003p) {
		this.sel0003p.setValue(sel0003p);
	}
	/**
	 * Gets the reference for attribute sel0003h.
	 * @return the sel0003h attribute reference
	 */
	public ElementaryRangeReference getSel0003hReference() {
		return sel0003h.getReference();
	}

	/**
	 * Getter for sel0003h attribute.
	 * @return sel0003h attribute
	 */
	public String getSel0003h() {
		return sel0003h.getValue();
	}

	/**
	 * Setter for sel0003h attribute.
	 * @param sel0003h the new value of sel0003h
	 */
	public void setSel0003h(String sel0003h) {
		this.sel0003h.setValue(sel0003h);
	}
	/**
	 * Gets the reference for attribute sel0003v.
	 * @return the sel0003v attribute reference
	 */
	public ElementaryRangeReference getSel0003vReference() {
		return sel0003v.getReference();
	}

	/**
	 * Getter for sel0003v attribute.
	 * @return sel0003v attribute
	 */
	public String getSel0003v() {
		return sel0003v.getValue();
	}

	/**
	 * Setter for sel0003v attribute.
	 * @param sel0003v the new value of sel0003v
	 */
	public void setSel0003v(String sel0003v) {
		this.sel0003v.setValue(sel0003v);
	}
	/**
	 * Gets the reference for attribute sel0003o.
	 * @return the sel0003o attribute reference
	 */
	public ElementaryRangeReference getSel0003oReference() {
		return sel0003o.getReference();
	}

	/**
	 * Getter for sel0003o attribute.
	 * @return sel0003o attribute
	 */
	public String getSel0003o() {
		return sel0003o.getValue();
	}

	/**
	 * Setter for sel0003o attribute.
	 * @param sel0003o the new value of sel0003o
	 */
	public void setSel0003o(String sel0003o) {
		this.sel0003o.setValue(sel0003o);
	}
	/**
	 * Gets the reference for attribute trnid03c.
	 * @return the trnid03c attribute reference
	 */
	public ElementaryRangeReference getTrnid03cReference() {
		return trnid03c.getReference();
	}

	/**
	 * Getter for trnid03c attribute.
	 * @return trnid03c attribute
	 */
	public String getTrnid03c() {
		return trnid03c.getValue();
	}

	/**
	 * Setter for trnid03c attribute.
	 * @param trnid03c the new value of trnid03c
	 */
	public void setTrnid03c(String trnid03c) {
		this.trnid03c.setValue(trnid03c);
	}
	/**
	 * Gets the reference for attribute trnid03p.
	 * @return the trnid03p attribute reference
	 */
	public ElementaryRangeReference getTrnid03pReference() {
		return trnid03p.getReference();
	}

	/**
	 * Getter for trnid03p attribute.
	 * @return trnid03p attribute
	 */
	public String getTrnid03p() {
		return trnid03p.getValue();
	}

	/**
	 * Setter for trnid03p attribute.
	 * @param trnid03p the new value of trnid03p
	 */
	public void setTrnid03p(String trnid03p) {
		this.trnid03p.setValue(trnid03p);
	}
	/**
	 * Gets the reference for attribute trnid03h.
	 * @return the trnid03h attribute reference
	 */
	public ElementaryRangeReference getTrnid03hReference() {
		return trnid03h.getReference();
	}

	/**
	 * Getter for trnid03h attribute.
	 * @return trnid03h attribute
	 */
	public String getTrnid03h() {
		return trnid03h.getValue();
	}

	/**
	 * Setter for trnid03h attribute.
	 * @param trnid03h the new value of trnid03h
	 */
	public void setTrnid03h(String trnid03h) {
		this.trnid03h.setValue(trnid03h);
	}
	/**
	 * Gets the reference for attribute trnid03v.
	 * @return the trnid03v attribute reference
	 */
	public ElementaryRangeReference getTrnid03vReference() {
		return trnid03v.getReference();
	}

	/**
	 * Getter for trnid03v attribute.
	 * @return trnid03v attribute
	 */
	public String getTrnid03v() {
		return trnid03v.getValue();
	}

	/**
	 * Setter for trnid03v attribute.
	 * @param trnid03v the new value of trnid03v
	 */
	public void setTrnid03v(String trnid03v) {
		this.trnid03v.setValue(trnid03v);
	}
	/**
	 * Gets the reference for attribute trnid03o.
	 * @return the trnid03o attribute reference
	 */
	public ElementaryRangeReference getTrnid03oReference() {
		return trnid03o.getReference();
	}

	/**
	 * Getter for trnid03o attribute.
	 * @return trnid03o attribute
	 */
	public String getTrnid03o() {
		return trnid03o.getValue();
	}

	/**
	 * Setter for trnid03o attribute.
	 * @param trnid03o the new value of trnid03o
	 */
	public void setTrnid03o(String trnid03o) {
		this.trnid03o.setValue(trnid03o);
	}
	/**
	 * Gets the reference for attribute pdate03c.
	 * @return the pdate03c attribute reference
	 */
	public ElementaryRangeReference getPdate03cReference() {
		return pdate03c.getReference();
	}

	/**
	 * Getter for pdate03c attribute.
	 * @return pdate03c attribute
	 */
	public String getPdate03c() {
		return pdate03c.getValue();
	}

	/**
	 * Setter for pdate03c attribute.
	 * @param pdate03c the new value of pdate03c
	 */
	public void setPdate03c(String pdate03c) {
		this.pdate03c.setValue(pdate03c);
	}
	/**
	 * Gets the reference for attribute pdate03p.
	 * @return the pdate03p attribute reference
	 */
	public ElementaryRangeReference getPdate03pReference() {
		return pdate03p.getReference();
	}

	/**
	 * Getter for pdate03p attribute.
	 * @return pdate03p attribute
	 */
	public String getPdate03p() {
		return pdate03p.getValue();
	}

	/**
	 * Setter for pdate03p attribute.
	 * @param pdate03p the new value of pdate03p
	 */
	public void setPdate03p(String pdate03p) {
		this.pdate03p.setValue(pdate03p);
	}
	/**
	 * Gets the reference for attribute pdate03h.
	 * @return the pdate03h attribute reference
	 */
	public ElementaryRangeReference getPdate03hReference() {
		return pdate03h.getReference();
	}

	/**
	 * Getter for pdate03h attribute.
	 * @return pdate03h attribute
	 */
	public String getPdate03h() {
		return pdate03h.getValue();
	}

	/**
	 * Setter for pdate03h attribute.
	 * @param pdate03h the new value of pdate03h
	 */
	public void setPdate03h(String pdate03h) {
		this.pdate03h.setValue(pdate03h);
	}
	/**
	 * Gets the reference for attribute pdate03v.
	 * @return the pdate03v attribute reference
	 */
	public ElementaryRangeReference getPdate03vReference() {
		return pdate03v.getReference();
	}

	/**
	 * Getter for pdate03v attribute.
	 * @return pdate03v attribute
	 */
	public String getPdate03v() {
		return pdate03v.getValue();
	}

	/**
	 * Setter for pdate03v attribute.
	 * @param pdate03v the new value of pdate03v
	 */
	public void setPdate03v(String pdate03v) {
		this.pdate03v.setValue(pdate03v);
	}
	/**
	 * Gets the reference for attribute pdate03o.
	 * @return the pdate03o attribute reference
	 */
	public ElementaryRangeReference getPdate03oReference() {
		return pdate03o.getReference();
	}

	/**
	 * Getter for pdate03o attribute.
	 * @return pdate03o attribute
	 */
	public String getPdate03o() {
		return pdate03o.getValue();
	}

	/**
	 * Setter for pdate03o attribute.
	 * @param pdate03o the new value of pdate03o
	 */
	public void setPdate03o(String pdate03o) {
		this.pdate03o.setValue(pdate03o);
	}
	/**
	 * Gets the reference for attribute ptime03c.
	 * @return the ptime03c attribute reference
	 */
	public ElementaryRangeReference getPtime03cReference() {
		return ptime03c.getReference();
	}

	/**
	 * Getter for ptime03c attribute.
	 * @return ptime03c attribute
	 */
	public String getPtime03c() {
		return ptime03c.getValue();
	}

	/**
	 * Setter for ptime03c attribute.
	 * @param ptime03c the new value of ptime03c
	 */
	public void setPtime03c(String ptime03c) {
		this.ptime03c.setValue(ptime03c);
	}
	/**
	 * Gets the reference for attribute ptime03p.
	 * @return the ptime03p attribute reference
	 */
	public ElementaryRangeReference getPtime03pReference() {
		return ptime03p.getReference();
	}

	/**
	 * Getter for ptime03p attribute.
	 * @return ptime03p attribute
	 */
	public String getPtime03p() {
		return ptime03p.getValue();
	}

	/**
	 * Setter for ptime03p attribute.
	 * @param ptime03p the new value of ptime03p
	 */
	public void setPtime03p(String ptime03p) {
		this.ptime03p.setValue(ptime03p);
	}
	/**
	 * Gets the reference for attribute ptime03h.
	 * @return the ptime03h attribute reference
	 */
	public ElementaryRangeReference getPtime03hReference() {
		return ptime03h.getReference();
	}

	/**
	 * Getter for ptime03h attribute.
	 * @return ptime03h attribute
	 */
	public String getPtime03h() {
		return ptime03h.getValue();
	}

	/**
	 * Setter for ptime03h attribute.
	 * @param ptime03h the new value of ptime03h
	 */
	public void setPtime03h(String ptime03h) {
		this.ptime03h.setValue(ptime03h);
	}
	/**
	 * Gets the reference for attribute ptime03v.
	 * @return the ptime03v attribute reference
	 */
	public ElementaryRangeReference getPtime03vReference() {
		return ptime03v.getReference();
	}

	/**
	 * Getter for ptime03v attribute.
	 * @return ptime03v attribute
	 */
	public String getPtime03v() {
		return ptime03v.getValue();
	}

	/**
	 * Setter for ptime03v attribute.
	 * @param ptime03v the new value of ptime03v
	 */
	public void setPtime03v(String ptime03v) {
		this.ptime03v.setValue(ptime03v);
	}
	/**
	 * Gets the reference for attribute ptime03o.
	 * @return the ptime03o attribute reference
	 */
	public ElementaryRangeReference getPtime03oReference() {
		return ptime03o.getReference();
	}

	/**
	 * Getter for ptime03o attribute.
	 * @return ptime03o attribute
	 */
	public String getPtime03o() {
		return ptime03o.getValue();
	}

	/**
	 * Setter for ptime03o attribute.
	 * @param ptime03o the new value of ptime03o
	 */
	public void setPtime03o(String ptime03o) {
		this.ptime03o.setValue(ptime03o);
	}
	/**
	 * Gets the reference for attribute ptype03c.
	 * @return the ptype03c attribute reference
	 */
	public ElementaryRangeReference getPtype03cReference() {
		return ptype03c.getReference();
	}

	/**
	 * Getter for ptype03c attribute.
	 * @return ptype03c attribute
	 */
	public String getPtype03c() {
		return ptype03c.getValue();
	}

	/**
	 * Setter for ptype03c attribute.
	 * @param ptype03c the new value of ptype03c
	 */
	public void setPtype03c(String ptype03c) {
		this.ptype03c.setValue(ptype03c);
	}
	/**
	 * Gets the reference for attribute ptype03p.
	 * @return the ptype03p attribute reference
	 */
	public ElementaryRangeReference getPtype03pReference() {
		return ptype03p.getReference();
	}

	/**
	 * Getter for ptype03p attribute.
	 * @return ptype03p attribute
	 */
	public String getPtype03p() {
		return ptype03p.getValue();
	}

	/**
	 * Setter for ptype03p attribute.
	 * @param ptype03p the new value of ptype03p
	 */
	public void setPtype03p(String ptype03p) {
		this.ptype03p.setValue(ptype03p);
	}
	/**
	 * Gets the reference for attribute ptype03h.
	 * @return the ptype03h attribute reference
	 */
	public ElementaryRangeReference getPtype03hReference() {
		return ptype03h.getReference();
	}

	/**
	 * Getter for ptype03h attribute.
	 * @return ptype03h attribute
	 */
	public String getPtype03h() {
		return ptype03h.getValue();
	}

	/**
	 * Setter for ptype03h attribute.
	 * @param ptype03h the new value of ptype03h
	 */
	public void setPtype03h(String ptype03h) {
		this.ptype03h.setValue(ptype03h);
	}
	/**
	 * Gets the reference for attribute ptype03v.
	 * @return the ptype03v attribute reference
	 */
	public ElementaryRangeReference getPtype03vReference() {
		return ptype03v.getReference();
	}

	/**
	 * Getter for ptype03v attribute.
	 * @return ptype03v attribute
	 */
	public String getPtype03v() {
		return ptype03v.getValue();
	}

	/**
	 * Setter for ptype03v attribute.
	 * @param ptype03v the new value of ptype03v
	 */
	public void setPtype03v(String ptype03v) {
		this.ptype03v.setValue(ptype03v);
	}
	/**
	 * Gets the reference for attribute ptype03o.
	 * @return the ptype03o attribute reference
	 */
	public ElementaryRangeReference getPtype03oReference() {
		return ptype03o.getReference();
	}

	/**
	 * Getter for ptype03o attribute.
	 * @return ptype03o attribute
	 */
	public String getPtype03o() {
		return ptype03o.getValue();
	}

	/**
	 * Setter for ptype03o attribute.
	 * @param ptype03o the new value of ptype03o
	 */
	public void setPtype03o(String ptype03o) {
		this.ptype03o.setValue(ptype03o);
	}
	/**
	 * Gets the reference for attribute paprv03c.
	 * @return the paprv03c attribute reference
	 */
	public ElementaryRangeReference getPaprv03cReference() {
		return paprv03c.getReference();
	}

	/**
	 * Getter for paprv03c attribute.
	 * @return paprv03c attribute
	 */
	public String getPaprv03c() {
		return paprv03c.getValue();
	}

	/**
	 * Setter for paprv03c attribute.
	 * @param paprv03c the new value of paprv03c
	 */
	public void setPaprv03c(String paprv03c) {
		this.paprv03c.setValue(paprv03c);
	}
	/**
	 * Gets the reference for attribute paprv03p.
	 * @return the paprv03p attribute reference
	 */
	public ElementaryRangeReference getPaprv03pReference() {
		return paprv03p.getReference();
	}

	/**
	 * Getter for paprv03p attribute.
	 * @return paprv03p attribute
	 */
	public String getPaprv03p() {
		return paprv03p.getValue();
	}

	/**
	 * Setter for paprv03p attribute.
	 * @param paprv03p the new value of paprv03p
	 */
	public void setPaprv03p(String paprv03p) {
		this.paprv03p.setValue(paprv03p);
	}
	/**
	 * Gets the reference for attribute paprv03h.
	 * @return the paprv03h attribute reference
	 */
	public ElementaryRangeReference getPaprv03hReference() {
		return paprv03h.getReference();
	}

	/**
	 * Getter for paprv03h attribute.
	 * @return paprv03h attribute
	 */
	public String getPaprv03h() {
		return paprv03h.getValue();
	}

	/**
	 * Setter for paprv03h attribute.
	 * @param paprv03h the new value of paprv03h
	 */
	public void setPaprv03h(String paprv03h) {
		this.paprv03h.setValue(paprv03h);
	}
	/**
	 * Gets the reference for attribute paprv03v.
	 * @return the paprv03v attribute reference
	 */
	public ElementaryRangeReference getPaprv03vReference() {
		return paprv03v.getReference();
	}

	/**
	 * Getter for paprv03v attribute.
	 * @return paprv03v attribute
	 */
	public String getPaprv03v() {
		return paprv03v.getValue();
	}

	/**
	 * Setter for paprv03v attribute.
	 * @param paprv03v the new value of paprv03v
	 */
	public void setPaprv03v(String paprv03v) {
		this.paprv03v.setValue(paprv03v);
	}
	/**
	 * Gets the reference for attribute paprv03o.
	 * @return the paprv03o attribute reference
	 */
	public ElementaryRangeReference getPaprv03oReference() {
		return paprv03o.getReference();
	}

	/**
	 * Getter for paprv03o attribute.
	 * @return paprv03o attribute
	 */
	public String getPaprv03o() {
		return paprv03o.getValue();
	}

	/**
	 * Setter for paprv03o attribute.
	 * @param paprv03o the new value of paprv03o
	 */
	public void setPaprv03o(String paprv03o) {
		this.paprv03o.setValue(paprv03o);
	}
	/**
	 * Gets the reference for attribute pstat03c.
	 * @return the pstat03c attribute reference
	 */
	public ElementaryRangeReference getPstat03cReference() {
		return pstat03c.getReference();
	}

	/**
	 * Getter for pstat03c attribute.
	 * @return pstat03c attribute
	 */
	public String getPstat03c() {
		return pstat03c.getValue();
	}

	/**
	 * Setter for pstat03c attribute.
	 * @param pstat03c the new value of pstat03c
	 */
	public void setPstat03c(String pstat03c) {
		this.pstat03c.setValue(pstat03c);
	}
	/**
	 * Gets the reference for attribute pstat03p.
	 * @return the pstat03p attribute reference
	 */
	public ElementaryRangeReference getPstat03pReference() {
		return pstat03p.getReference();
	}

	/**
	 * Getter for pstat03p attribute.
	 * @return pstat03p attribute
	 */
	public String getPstat03p() {
		return pstat03p.getValue();
	}

	/**
	 * Setter for pstat03p attribute.
	 * @param pstat03p the new value of pstat03p
	 */
	public void setPstat03p(String pstat03p) {
		this.pstat03p.setValue(pstat03p);
	}
	/**
	 * Gets the reference for attribute pstat03h.
	 * @return the pstat03h attribute reference
	 */
	public ElementaryRangeReference getPstat03hReference() {
		return pstat03h.getReference();
	}

	/**
	 * Getter for pstat03h attribute.
	 * @return pstat03h attribute
	 */
	public String getPstat03h() {
		return pstat03h.getValue();
	}

	/**
	 * Setter for pstat03h attribute.
	 * @param pstat03h the new value of pstat03h
	 */
	public void setPstat03h(String pstat03h) {
		this.pstat03h.setValue(pstat03h);
	}
	/**
	 * Gets the reference for attribute pstat03v.
	 * @return the pstat03v attribute reference
	 */
	public ElementaryRangeReference getPstat03vReference() {
		return pstat03v.getReference();
	}

	/**
	 * Getter for pstat03v attribute.
	 * @return pstat03v attribute
	 */
	public String getPstat03v() {
		return pstat03v.getValue();
	}

	/**
	 * Setter for pstat03v attribute.
	 * @param pstat03v the new value of pstat03v
	 */
	public void setPstat03v(String pstat03v) {
		this.pstat03v.setValue(pstat03v);
	}
	/**
	 * Gets the reference for attribute pstat03o.
	 * @return the pstat03o attribute reference
	 */
	public ElementaryRangeReference getPstat03oReference() {
		return pstat03o.getReference();
	}

	/**
	 * Getter for pstat03o attribute.
	 * @return pstat03o attribute
	 */
	public String getPstat03o() {
		return pstat03o.getValue();
	}

	/**
	 * Setter for pstat03o attribute.
	 * @param pstat03o the new value of pstat03o
	 */
	public void setPstat03o(String pstat03o) {
		this.pstat03o.setValue(pstat03o);
	}
	/**
	 * Gets the reference for attribute pamt003c.
	 * @return the pamt003c attribute reference
	 */
	public ElementaryRangeReference getPamt003cReference() {
		return pamt003c.getReference();
	}

	/**
	 * Getter for pamt003c attribute.
	 * @return pamt003c attribute
	 */
	public String getPamt003c() {
		return pamt003c.getValue();
	}

	/**
	 * Setter for pamt003c attribute.
	 * @param pamt003c the new value of pamt003c
	 */
	public void setPamt003c(String pamt003c) {
		this.pamt003c.setValue(pamt003c);
	}
	/**
	 * Gets the reference for attribute pamt003p.
	 * @return the pamt003p attribute reference
	 */
	public ElementaryRangeReference getPamt003pReference() {
		return pamt003p.getReference();
	}

	/**
	 * Getter for pamt003p attribute.
	 * @return pamt003p attribute
	 */
	public String getPamt003p() {
		return pamt003p.getValue();
	}

	/**
	 * Setter for pamt003p attribute.
	 * @param pamt003p the new value of pamt003p
	 */
	public void setPamt003p(String pamt003p) {
		this.pamt003p.setValue(pamt003p);
	}
	/**
	 * Gets the reference for attribute pamt003h.
	 * @return the pamt003h attribute reference
	 */
	public ElementaryRangeReference getPamt003hReference() {
		return pamt003h.getReference();
	}

	/**
	 * Getter for pamt003h attribute.
	 * @return pamt003h attribute
	 */
	public String getPamt003h() {
		return pamt003h.getValue();
	}

	/**
	 * Setter for pamt003h attribute.
	 * @param pamt003h the new value of pamt003h
	 */
	public void setPamt003h(String pamt003h) {
		this.pamt003h.setValue(pamt003h);
	}
	/**
	 * Gets the reference for attribute pamt003v.
	 * @return the pamt003v attribute reference
	 */
	public ElementaryRangeReference getPamt003vReference() {
		return pamt003v.getReference();
	}

	/**
	 * Getter for pamt003v attribute.
	 * @return pamt003v attribute
	 */
	public String getPamt003v() {
		return pamt003v.getValue();
	}

	/**
	 * Setter for pamt003v attribute.
	 * @param pamt003v the new value of pamt003v
	 */
	public void setPamt003v(String pamt003v) {
		this.pamt003v.setValue(pamt003v);
	}
	/**
	 * Gets the reference for attribute pamt003o.
	 * @return the pamt003o attribute reference
	 */
	public ElementaryRangeReference getPamt003oReference() {
		return pamt003o.getReference();
	}

	/**
	 * Getter for pamt003o attribute.
	 * @return pamt003o attribute
	 */
	public String getPamt003o() {
		return pamt003o.getValue();
	}

	/**
	 * Setter for pamt003o attribute.
	 * @param pamt003o the new value of pamt003o
	 */
	public void setPamt003o(String pamt003o) {
		this.pamt003o.setValue(pamt003o);
	}
	/**
	 * Gets the reference for attribute sel0004c.
	 * @return the sel0004c attribute reference
	 */
	public ElementaryRangeReference getSel0004cReference() {
		return sel0004c.getReference();
	}

	/**
	 * Getter for sel0004c attribute.
	 * @return sel0004c attribute
	 */
	public String getSel0004c() {
		return sel0004c.getValue();
	}

	/**
	 * Setter for sel0004c attribute.
	 * @param sel0004c the new value of sel0004c
	 */
	public void setSel0004c(String sel0004c) {
		this.sel0004c.setValue(sel0004c);
	}
	/**
	 * Gets the reference for attribute sel0004p.
	 * @return the sel0004p attribute reference
	 */
	public ElementaryRangeReference getSel0004pReference() {
		return sel0004p.getReference();
	}

	/**
	 * Getter for sel0004p attribute.
	 * @return sel0004p attribute
	 */
	public String getSel0004p() {
		return sel0004p.getValue();
	}

	/**
	 * Setter for sel0004p attribute.
	 * @param sel0004p the new value of sel0004p
	 */
	public void setSel0004p(String sel0004p) {
		this.sel0004p.setValue(sel0004p);
	}
	/**
	 * Gets the reference for attribute sel0004h.
	 * @return the sel0004h attribute reference
	 */
	public ElementaryRangeReference getSel0004hReference() {
		return sel0004h.getReference();
	}

	/**
	 * Getter for sel0004h attribute.
	 * @return sel0004h attribute
	 */
	public String getSel0004h() {
		return sel0004h.getValue();
	}

	/**
	 * Setter for sel0004h attribute.
	 * @param sel0004h the new value of sel0004h
	 */
	public void setSel0004h(String sel0004h) {
		this.sel0004h.setValue(sel0004h);
	}
	/**
	 * Gets the reference for attribute sel0004v.
	 * @return the sel0004v attribute reference
	 */
	public ElementaryRangeReference getSel0004vReference() {
		return sel0004v.getReference();
	}

	/**
	 * Getter for sel0004v attribute.
	 * @return sel0004v attribute
	 */
	public String getSel0004v() {
		return sel0004v.getValue();
	}

	/**
	 * Setter for sel0004v attribute.
	 * @param sel0004v the new value of sel0004v
	 */
	public void setSel0004v(String sel0004v) {
		this.sel0004v.setValue(sel0004v);
	}
	/**
	 * Gets the reference for attribute sel0004o.
	 * @return the sel0004o attribute reference
	 */
	public ElementaryRangeReference getSel0004oReference() {
		return sel0004o.getReference();
	}

	/**
	 * Getter for sel0004o attribute.
	 * @return sel0004o attribute
	 */
	public String getSel0004o() {
		return sel0004o.getValue();
	}

	/**
	 * Setter for sel0004o attribute.
	 * @param sel0004o the new value of sel0004o
	 */
	public void setSel0004o(String sel0004o) {
		this.sel0004o.setValue(sel0004o);
	}
	/**
	 * Gets the reference for attribute trnid04c.
	 * @return the trnid04c attribute reference
	 */
	public ElementaryRangeReference getTrnid04cReference() {
		return trnid04c.getReference();
	}

	/**
	 * Getter for trnid04c attribute.
	 * @return trnid04c attribute
	 */
	public String getTrnid04c() {
		return trnid04c.getValue();
	}

	/**
	 * Setter for trnid04c attribute.
	 * @param trnid04c the new value of trnid04c
	 */
	public void setTrnid04c(String trnid04c) {
		this.trnid04c.setValue(trnid04c);
	}
	/**
	 * Gets the reference for attribute trnid04p.
	 * @return the trnid04p attribute reference
	 */
	public ElementaryRangeReference getTrnid04pReference() {
		return trnid04p.getReference();
	}

	/**
	 * Getter for trnid04p attribute.
	 * @return trnid04p attribute
	 */
	public String getTrnid04p() {
		return trnid04p.getValue();
	}

	/**
	 * Setter for trnid04p attribute.
	 * @param trnid04p the new value of trnid04p
	 */
	public void setTrnid04p(String trnid04p) {
		this.trnid04p.setValue(trnid04p);
	}
	/**
	 * Gets the reference for attribute trnid04h.
	 * @return the trnid04h attribute reference
	 */
	public ElementaryRangeReference getTrnid04hReference() {
		return trnid04h.getReference();
	}

	/**
	 * Getter for trnid04h attribute.
	 * @return trnid04h attribute
	 */
	public String getTrnid04h() {
		return trnid04h.getValue();
	}

	/**
	 * Setter for trnid04h attribute.
	 * @param trnid04h the new value of trnid04h
	 */
	public void setTrnid04h(String trnid04h) {
		this.trnid04h.setValue(trnid04h);
	}
	/**
	 * Gets the reference for attribute trnid04v.
	 * @return the trnid04v attribute reference
	 */
	public ElementaryRangeReference getTrnid04vReference() {
		return trnid04v.getReference();
	}

	/**
	 * Getter for trnid04v attribute.
	 * @return trnid04v attribute
	 */
	public String getTrnid04v() {
		return trnid04v.getValue();
	}

	/**
	 * Setter for trnid04v attribute.
	 * @param trnid04v the new value of trnid04v
	 */
	public void setTrnid04v(String trnid04v) {
		this.trnid04v.setValue(trnid04v);
	}
	/**
	 * Gets the reference for attribute trnid04o.
	 * @return the trnid04o attribute reference
	 */
	public ElementaryRangeReference getTrnid04oReference() {
		return trnid04o.getReference();
	}

	/**
	 * Getter for trnid04o attribute.
	 * @return trnid04o attribute
	 */
	public String getTrnid04o() {
		return trnid04o.getValue();
	}

	/**
	 * Setter for trnid04o attribute.
	 * @param trnid04o the new value of trnid04o
	 */
	public void setTrnid04o(String trnid04o) {
		this.trnid04o.setValue(trnid04o);
	}
	/**
	 * Gets the reference for attribute pdate04c.
	 * @return the pdate04c attribute reference
	 */
	public ElementaryRangeReference getPdate04cReference() {
		return pdate04c.getReference();
	}

	/**
	 * Getter for pdate04c attribute.
	 * @return pdate04c attribute
	 */
	public String getPdate04c() {
		return pdate04c.getValue();
	}

	/**
	 * Setter for pdate04c attribute.
	 * @param pdate04c the new value of pdate04c
	 */
	public void setPdate04c(String pdate04c) {
		this.pdate04c.setValue(pdate04c);
	}
	/**
	 * Gets the reference for attribute pdate04p.
	 * @return the pdate04p attribute reference
	 */
	public ElementaryRangeReference getPdate04pReference() {
		return pdate04p.getReference();
	}

	/**
	 * Getter for pdate04p attribute.
	 * @return pdate04p attribute
	 */
	public String getPdate04p() {
		return pdate04p.getValue();
	}

	/**
	 * Setter for pdate04p attribute.
	 * @param pdate04p the new value of pdate04p
	 */
	public void setPdate04p(String pdate04p) {
		this.pdate04p.setValue(pdate04p);
	}
	/**
	 * Gets the reference for attribute pdate04h.
	 * @return the pdate04h attribute reference
	 */
	public ElementaryRangeReference getPdate04hReference() {
		return pdate04h.getReference();
	}

	/**
	 * Getter for pdate04h attribute.
	 * @return pdate04h attribute
	 */
	public String getPdate04h() {
		return pdate04h.getValue();
	}

	/**
	 * Setter for pdate04h attribute.
	 * @param pdate04h the new value of pdate04h
	 */
	public void setPdate04h(String pdate04h) {
		this.pdate04h.setValue(pdate04h);
	}
	/**
	 * Gets the reference for attribute pdate04v.
	 * @return the pdate04v attribute reference
	 */
	public ElementaryRangeReference getPdate04vReference() {
		return pdate04v.getReference();
	}

	/**
	 * Getter for pdate04v attribute.
	 * @return pdate04v attribute
	 */
	public String getPdate04v() {
		return pdate04v.getValue();
	}

	/**
	 * Setter for pdate04v attribute.
	 * @param pdate04v the new value of pdate04v
	 */
	public void setPdate04v(String pdate04v) {
		this.pdate04v.setValue(pdate04v);
	}
	/**
	 * Gets the reference for attribute pdate04o.
	 * @return the pdate04o attribute reference
	 */
	public ElementaryRangeReference getPdate04oReference() {
		return pdate04o.getReference();
	}

	/**
	 * Getter for pdate04o attribute.
	 * @return pdate04o attribute
	 */
	public String getPdate04o() {
		return pdate04o.getValue();
	}

	/**
	 * Setter for pdate04o attribute.
	 * @param pdate04o the new value of pdate04o
	 */
	public void setPdate04o(String pdate04o) {
		this.pdate04o.setValue(pdate04o);
	}
	/**
	 * Gets the reference for attribute ptime04c.
	 * @return the ptime04c attribute reference
	 */
	public ElementaryRangeReference getPtime04cReference() {
		return ptime04c.getReference();
	}

	/**
	 * Getter for ptime04c attribute.
	 * @return ptime04c attribute
	 */
	public String getPtime04c() {
		return ptime04c.getValue();
	}

	/**
	 * Setter for ptime04c attribute.
	 * @param ptime04c the new value of ptime04c
	 */
	public void setPtime04c(String ptime04c) {
		this.ptime04c.setValue(ptime04c);
	}
	/**
	 * Gets the reference for attribute ptime04p.
	 * @return the ptime04p attribute reference
	 */
	public ElementaryRangeReference getPtime04pReference() {
		return ptime04p.getReference();
	}

	/**
	 * Getter for ptime04p attribute.
	 * @return ptime04p attribute
	 */
	public String getPtime04p() {
		return ptime04p.getValue();
	}

	/**
	 * Setter for ptime04p attribute.
	 * @param ptime04p the new value of ptime04p
	 */
	public void setPtime04p(String ptime04p) {
		this.ptime04p.setValue(ptime04p);
	}
	/**
	 * Gets the reference for attribute ptime04h.
	 * @return the ptime04h attribute reference
	 */
	public ElementaryRangeReference getPtime04hReference() {
		return ptime04h.getReference();
	}

	/**
	 * Getter for ptime04h attribute.
	 * @return ptime04h attribute
	 */
	public String getPtime04h() {
		return ptime04h.getValue();
	}

	/**
	 * Setter for ptime04h attribute.
	 * @param ptime04h the new value of ptime04h
	 */
	public void setPtime04h(String ptime04h) {
		this.ptime04h.setValue(ptime04h);
	}
	/**
	 * Gets the reference for attribute ptime04v.
	 * @return the ptime04v attribute reference
	 */
	public ElementaryRangeReference getPtime04vReference() {
		return ptime04v.getReference();
	}

	/**
	 * Getter for ptime04v attribute.
	 * @return ptime04v attribute
	 */
	public String getPtime04v() {
		return ptime04v.getValue();
	}

	/**
	 * Setter for ptime04v attribute.
	 * @param ptime04v the new value of ptime04v
	 */
	public void setPtime04v(String ptime04v) {
		this.ptime04v.setValue(ptime04v);
	}
	/**
	 * Gets the reference for attribute ptime04o.
	 * @return the ptime04o attribute reference
	 */
	public ElementaryRangeReference getPtime04oReference() {
		return ptime04o.getReference();
	}

	/**
	 * Getter for ptime04o attribute.
	 * @return ptime04o attribute
	 */
	public String getPtime04o() {
		return ptime04o.getValue();
	}

	/**
	 * Setter for ptime04o attribute.
	 * @param ptime04o the new value of ptime04o
	 */
	public void setPtime04o(String ptime04o) {
		this.ptime04o.setValue(ptime04o);
	}
	/**
	 * Gets the reference for attribute ptype04c.
	 * @return the ptype04c attribute reference
	 */
	public ElementaryRangeReference getPtype04cReference() {
		return ptype04c.getReference();
	}

	/**
	 * Getter for ptype04c attribute.
	 * @return ptype04c attribute
	 */
	public String getPtype04c() {
		return ptype04c.getValue();
	}

	/**
	 * Setter for ptype04c attribute.
	 * @param ptype04c the new value of ptype04c
	 */
	public void setPtype04c(String ptype04c) {
		this.ptype04c.setValue(ptype04c);
	}
	/**
	 * Gets the reference for attribute ptype04p.
	 * @return the ptype04p attribute reference
	 */
	public ElementaryRangeReference getPtype04pReference() {
		return ptype04p.getReference();
	}

	/**
	 * Getter for ptype04p attribute.
	 * @return ptype04p attribute
	 */
	public String getPtype04p() {
		return ptype04p.getValue();
	}

	/**
	 * Setter for ptype04p attribute.
	 * @param ptype04p the new value of ptype04p
	 */
	public void setPtype04p(String ptype04p) {
		this.ptype04p.setValue(ptype04p);
	}
	/**
	 * Gets the reference for attribute ptype04h.
	 * @return the ptype04h attribute reference
	 */
	public ElementaryRangeReference getPtype04hReference() {
		return ptype04h.getReference();
	}

	/**
	 * Getter for ptype04h attribute.
	 * @return ptype04h attribute
	 */
	public String getPtype04h() {
		return ptype04h.getValue();
	}

	/**
	 * Setter for ptype04h attribute.
	 * @param ptype04h the new value of ptype04h
	 */
	public void setPtype04h(String ptype04h) {
		this.ptype04h.setValue(ptype04h);
	}
	/**
	 * Gets the reference for attribute ptype04v.
	 * @return the ptype04v attribute reference
	 */
	public ElementaryRangeReference getPtype04vReference() {
		return ptype04v.getReference();
	}

	/**
	 * Getter for ptype04v attribute.
	 * @return ptype04v attribute
	 */
	public String getPtype04v() {
		return ptype04v.getValue();
	}

	/**
	 * Setter for ptype04v attribute.
	 * @param ptype04v the new value of ptype04v
	 */
	public void setPtype04v(String ptype04v) {
		this.ptype04v.setValue(ptype04v);
	}
	/**
	 * Gets the reference for attribute ptype04o.
	 * @return the ptype04o attribute reference
	 */
	public ElementaryRangeReference getPtype04oReference() {
		return ptype04o.getReference();
	}

	/**
	 * Getter for ptype04o attribute.
	 * @return ptype04o attribute
	 */
	public String getPtype04o() {
		return ptype04o.getValue();
	}

	/**
	 * Setter for ptype04o attribute.
	 * @param ptype04o the new value of ptype04o
	 */
	public void setPtype04o(String ptype04o) {
		this.ptype04o.setValue(ptype04o);
	}
	/**
	 * Gets the reference for attribute paprv04c.
	 * @return the paprv04c attribute reference
	 */
	public ElementaryRangeReference getPaprv04cReference() {
		return paprv04c.getReference();
	}

	/**
	 * Getter for paprv04c attribute.
	 * @return paprv04c attribute
	 */
	public String getPaprv04c() {
		return paprv04c.getValue();
	}

	/**
	 * Setter for paprv04c attribute.
	 * @param paprv04c the new value of paprv04c
	 */
	public void setPaprv04c(String paprv04c) {
		this.paprv04c.setValue(paprv04c);
	}
	/**
	 * Gets the reference for attribute paprv04p.
	 * @return the paprv04p attribute reference
	 */
	public ElementaryRangeReference getPaprv04pReference() {
		return paprv04p.getReference();
	}

	/**
	 * Getter for paprv04p attribute.
	 * @return paprv04p attribute
	 */
	public String getPaprv04p() {
		return paprv04p.getValue();
	}

	/**
	 * Setter for paprv04p attribute.
	 * @param paprv04p the new value of paprv04p
	 */
	public void setPaprv04p(String paprv04p) {
		this.paprv04p.setValue(paprv04p);
	}
	/**
	 * Gets the reference for attribute paprv04h.
	 * @return the paprv04h attribute reference
	 */
	public ElementaryRangeReference getPaprv04hReference() {
		return paprv04h.getReference();
	}

	/**
	 * Getter for paprv04h attribute.
	 * @return paprv04h attribute
	 */
	public String getPaprv04h() {
		return paprv04h.getValue();
	}

	/**
	 * Setter for paprv04h attribute.
	 * @param paprv04h the new value of paprv04h
	 */
	public void setPaprv04h(String paprv04h) {
		this.paprv04h.setValue(paprv04h);
	}
	/**
	 * Gets the reference for attribute paprv04v.
	 * @return the paprv04v attribute reference
	 */
	public ElementaryRangeReference getPaprv04vReference() {
		return paprv04v.getReference();
	}

	/**
	 * Getter for paprv04v attribute.
	 * @return paprv04v attribute
	 */
	public String getPaprv04v() {
		return paprv04v.getValue();
	}

	/**
	 * Setter for paprv04v attribute.
	 * @param paprv04v the new value of paprv04v
	 */
	public void setPaprv04v(String paprv04v) {
		this.paprv04v.setValue(paprv04v);
	}
	/**
	 * Gets the reference for attribute paprv04o.
	 * @return the paprv04o attribute reference
	 */
	public ElementaryRangeReference getPaprv04oReference() {
		return paprv04o.getReference();
	}

	/**
	 * Getter for paprv04o attribute.
	 * @return paprv04o attribute
	 */
	public String getPaprv04o() {
		return paprv04o.getValue();
	}

	/**
	 * Setter for paprv04o attribute.
	 * @param paprv04o the new value of paprv04o
	 */
	public void setPaprv04o(String paprv04o) {
		this.paprv04o.setValue(paprv04o);
	}
	/**
	 * Gets the reference for attribute pstat04c.
	 * @return the pstat04c attribute reference
	 */
	public ElementaryRangeReference getPstat04cReference() {
		return pstat04c.getReference();
	}

	/**
	 * Getter for pstat04c attribute.
	 * @return pstat04c attribute
	 */
	public String getPstat04c() {
		return pstat04c.getValue();
	}

	/**
	 * Setter for pstat04c attribute.
	 * @param pstat04c the new value of pstat04c
	 */
	public void setPstat04c(String pstat04c) {
		this.pstat04c.setValue(pstat04c);
	}
	/**
	 * Gets the reference for attribute pstat04p.
	 * @return the pstat04p attribute reference
	 */
	public ElementaryRangeReference getPstat04pReference() {
		return pstat04p.getReference();
	}

	/**
	 * Getter for pstat04p attribute.
	 * @return pstat04p attribute
	 */
	public String getPstat04p() {
		return pstat04p.getValue();
	}

	/**
	 * Setter for pstat04p attribute.
	 * @param pstat04p the new value of pstat04p
	 */
	public void setPstat04p(String pstat04p) {
		this.pstat04p.setValue(pstat04p);
	}
	/**
	 * Gets the reference for attribute pstat04h.
	 * @return the pstat04h attribute reference
	 */
	public ElementaryRangeReference getPstat04hReference() {
		return pstat04h.getReference();
	}

	/**
	 * Getter for pstat04h attribute.
	 * @return pstat04h attribute
	 */
	public String getPstat04h() {
		return pstat04h.getValue();
	}

	/**
	 * Setter for pstat04h attribute.
	 * @param pstat04h the new value of pstat04h
	 */
	public void setPstat04h(String pstat04h) {
		this.pstat04h.setValue(pstat04h);
	}
	/**
	 * Gets the reference for attribute pstat04v.
	 * @return the pstat04v attribute reference
	 */
	public ElementaryRangeReference getPstat04vReference() {
		return pstat04v.getReference();
	}

	/**
	 * Getter for pstat04v attribute.
	 * @return pstat04v attribute
	 */
	public String getPstat04v() {
		return pstat04v.getValue();
	}

	/**
	 * Setter for pstat04v attribute.
	 * @param pstat04v the new value of pstat04v
	 */
	public void setPstat04v(String pstat04v) {
		this.pstat04v.setValue(pstat04v);
	}
	/**
	 * Gets the reference for attribute pstat04o.
	 * @return the pstat04o attribute reference
	 */
	public ElementaryRangeReference getPstat04oReference() {
		return pstat04o.getReference();
	}

	/**
	 * Getter for pstat04o attribute.
	 * @return pstat04o attribute
	 */
	public String getPstat04o() {
		return pstat04o.getValue();
	}

	/**
	 * Setter for pstat04o attribute.
	 * @param pstat04o the new value of pstat04o
	 */
	public void setPstat04o(String pstat04o) {
		this.pstat04o.setValue(pstat04o);
	}
	/**
	 * Gets the reference for attribute pamt004c.
	 * @return the pamt004c attribute reference
	 */
	public ElementaryRangeReference getPamt004cReference() {
		return pamt004c.getReference();
	}

	/**
	 * Getter for pamt004c attribute.
	 * @return pamt004c attribute
	 */
	public String getPamt004c() {
		return pamt004c.getValue();
	}

	/**
	 * Setter for pamt004c attribute.
	 * @param pamt004c the new value of pamt004c
	 */
	public void setPamt004c(String pamt004c) {
		this.pamt004c.setValue(pamt004c);
	}
	/**
	 * Gets the reference for attribute pamt004p.
	 * @return the pamt004p attribute reference
	 */
	public ElementaryRangeReference getPamt004pReference() {
		return pamt004p.getReference();
	}

	/**
	 * Getter for pamt004p attribute.
	 * @return pamt004p attribute
	 */
	public String getPamt004p() {
		return pamt004p.getValue();
	}

	/**
	 * Setter for pamt004p attribute.
	 * @param pamt004p the new value of pamt004p
	 */
	public void setPamt004p(String pamt004p) {
		this.pamt004p.setValue(pamt004p);
	}
	/**
	 * Gets the reference for attribute pamt004h.
	 * @return the pamt004h attribute reference
	 */
	public ElementaryRangeReference getPamt004hReference() {
		return pamt004h.getReference();
	}

	/**
	 * Getter for pamt004h attribute.
	 * @return pamt004h attribute
	 */
	public String getPamt004h() {
		return pamt004h.getValue();
	}

	/**
	 * Setter for pamt004h attribute.
	 * @param pamt004h the new value of pamt004h
	 */
	public void setPamt004h(String pamt004h) {
		this.pamt004h.setValue(pamt004h);
	}
	/**
	 * Gets the reference for attribute pamt004v.
	 * @return the pamt004v attribute reference
	 */
	public ElementaryRangeReference getPamt004vReference() {
		return pamt004v.getReference();
	}

	/**
	 * Getter for pamt004v attribute.
	 * @return pamt004v attribute
	 */
	public String getPamt004v() {
		return pamt004v.getValue();
	}

	/**
	 * Setter for pamt004v attribute.
	 * @param pamt004v the new value of pamt004v
	 */
	public void setPamt004v(String pamt004v) {
		this.pamt004v.setValue(pamt004v);
	}
	/**
	 * Gets the reference for attribute pamt004o.
	 * @return the pamt004o attribute reference
	 */
	public ElementaryRangeReference getPamt004oReference() {
		return pamt004o.getReference();
	}

	/**
	 * Getter for pamt004o attribute.
	 * @return pamt004o attribute
	 */
	public String getPamt004o() {
		return pamt004o.getValue();
	}

	/**
	 * Setter for pamt004o attribute.
	 * @param pamt004o the new value of pamt004o
	 */
	public void setPamt004o(String pamt004o) {
		this.pamt004o.setValue(pamt004o);
	}
	/**
	 * Gets the reference for attribute trnid05c.
	 * @return the trnid05c attribute reference
	 */
	public ElementaryRangeReference getTrnid05cReference() {
		return trnid05c.getReference();
	}

	/**
	 * Getter for trnid05c attribute.
	 * @return trnid05c attribute
	 */
	public String getTrnid05c() {
		return trnid05c.getValue();
	}

	/**
	 * Setter for trnid05c attribute.
	 * @param trnid05c the new value of trnid05c
	 */
	public void setTrnid05c(String trnid05c) {
		this.trnid05c.setValue(trnid05c);
	}
	/**
	 * Gets the reference for attribute trnid05p.
	 * @return the trnid05p attribute reference
	 */
	public ElementaryRangeReference getTrnid05pReference() {
		return trnid05p.getReference();
	}

	/**
	 * Getter for trnid05p attribute.
	 * @return trnid05p attribute
	 */
	public String getTrnid05p() {
		return trnid05p.getValue();
	}

	/**
	 * Setter for trnid05p attribute.
	 * @param trnid05p the new value of trnid05p
	 */
	public void setTrnid05p(String trnid05p) {
		this.trnid05p.setValue(trnid05p);
	}
	/**
	 * Gets the reference for attribute trnid05h.
	 * @return the trnid05h attribute reference
	 */
	public ElementaryRangeReference getTrnid05hReference() {
		return trnid05h.getReference();
	}

	/**
	 * Getter for trnid05h attribute.
	 * @return trnid05h attribute
	 */
	public String getTrnid05h() {
		return trnid05h.getValue();
	}

	/**
	 * Setter for trnid05h attribute.
	 * @param trnid05h the new value of trnid05h
	 */
	public void setTrnid05h(String trnid05h) {
		this.trnid05h.setValue(trnid05h);
	}
	/**
	 * Gets the reference for attribute trnid05v.
	 * @return the trnid05v attribute reference
	 */
	public ElementaryRangeReference getTrnid05vReference() {
		return trnid05v.getReference();
	}

	/**
	 * Getter for trnid05v attribute.
	 * @return trnid05v attribute
	 */
	public String getTrnid05v() {
		return trnid05v.getValue();
	}

	/**
	 * Setter for trnid05v attribute.
	 * @param trnid05v the new value of trnid05v
	 */
	public void setTrnid05v(String trnid05v) {
		this.trnid05v.setValue(trnid05v);
	}
	/**
	 * Gets the reference for attribute trnid05o.
	 * @return the trnid05o attribute reference
	 */
	public ElementaryRangeReference getTrnid05oReference() {
		return trnid05o.getReference();
	}

	/**
	 * Getter for trnid05o attribute.
	 * @return trnid05o attribute
	 */
	public String getTrnid05o() {
		return trnid05o.getValue();
	}

	/**
	 * Setter for trnid05o attribute.
	 * @param trnid05o the new value of trnid05o
	 */
	public void setTrnid05o(String trnid05o) {
		this.trnid05o.setValue(trnid05o);
	}
	/**
	 * Gets the reference for attribute pdate05c.
	 * @return the pdate05c attribute reference
	 */
	public ElementaryRangeReference getPdate05cReference() {
		return pdate05c.getReference();
	}

	/**
	 * Getter for pdate05c attribute.
	 * @return pdate05c attribute
	 */
	public String getPdate05c() {
		return pdate05c.getValue();
	}

	/**
	 * Setter for pdate05c attribute.
	 * @param pdate05c the new value of pdate05c
	 */
	public void setPdate05c(String pdate05c) {
		this.pdate05c.setValue(pdate05c);
	}
	/**
	 * Gets the reference for attribute pdate05p.
	 * @return the pdate05p attribute reference
	 */
	public ElementaryRangeReference getPdate05pReference() {
		return pdate05p.getReference();
	}

	/**
	 * Getter for pdate05p attribute.
	 * @return pdate05p attribute
	 */
	public String getPdate05p() {
		return pdate05p.getValue();
	}

	/**
	 * Setter for pdate05p attribute.
	 * @param pdate05p the new value of pdate05p
	 */
	public void setPdate05p(String pdate05p) {
		this.pdate05p.setValue(pdate05p);
	}
	/**
	 * Gets the reference for attribute pdate05h.
	 * @return the pdate05h attribute reference
	 */
	public ElementaryRangeReference getPdate05hReference() {
		return pdate05h.getReference();
	}

	/**
	 * Getter for pdate05h attribute.
	 * @return pdate05h attribute
	 */
	public String getPdate05h() {
		return pdate05h.getValue();
	}

	/**
	 * Setter for pdate05h attribute.
	 * @param pdate05h the new value of pdate05h
	 */
	public void setPdate05h(String pdate05h) {
		this.pdate05h.setValue(pdate05h);
	}
	/**
	 * Gets the reference for attribute pdate05v.
	 * @return the pdate05v attribute reference
	 */
	public ElementaryRangeReference getPdate05vReference() {
		return pdate05v.getReference();
	}

	/**
	 * Getter for pdate05v attribute.
	 * @return pdate05v attribute
	 */
	public String getPdate05v() {
		return pdate05v.getValue();
	}

	/**
	 * Setter for pdate05v attribute.
	 * @param pdate05v the new value of pdate05v
	 */
	public void setPdate05v(String pdate05v) {
		this.pdate05v.setValue(pdate05v);
	}
	/**
	 * Gets the reference for attribute pdate05o.
	 * @return the pdate05o attribute reference
	 */
	public ElementaryRangeReference getPdate05oReference() {
		return pdate05o.getReference();
	}

	/**
	 * Getter for pdate05o attribute.
	 * @return pdate05o attribute
	 */
	public String getPdate05o() {
		return pdate05o.getValue();
	}

	/**
	 * Setter for pdate05o attribute.
	 * @param pdate05o the new value of pdate05o
	 */
	public void setPdate05o(String pdate05o) {
		this.pdate05o.setValue(pdate05o);
	}
	/**
	 * Gets the reference for attribute ptime05c.
	 * @return the ptime05c attribute reference
	 */
	public ElementaryRangeReference getPtime05cReference() {
		return ptime05c.getReference();
	}

	/**
	 * Getter for ptime05c attribute.
	 * @return ptime05c attribute
	 */
	public String getPtime05c() {
		return ptime05c.getValue();
	}

	/**
	 * Setter for ptime05c attribute.
	 * @param ptime05c the new value of ptime05c
	 */
	public void setPtime05c(String ptime05c) {
		this.ptime05c.setValue(ptime05c);
	}
	/**
	 * Gets the reference for attribute ptime05p.
	 * @return the ptime05p attribute reference
	 */
	public ElementaryRangeReference getPtime05pReference() {
		return ptime05p.getReference();
	}

	/**
	 * Getter for ptime05p attribute.
	 * @return ptime05p attribute
	 */
	public String getPtime05p() {
		return ptime05p.getValue();
	}

	/**
	 * Setter for ptime05p attribute.
	 * @param ptime05p the new value of ptime05p
	 */
	public void setPtime05p(String ptime05p) {
		this.ptime05p.setValue(ptime05p);
	}
	/**
	 * Gets the reference for attribute ptime05h.
	 * @return the ptime05h attribute reference
	 */
	public ElementaryRangeReference getPtime05hReference() {
		return ptime05h.getReference();
	}

	/**
	 * Getter for ptime05h attribute.
	 * @return ptime05h attribute
	 */
	public String getPtime05h() {
		return ptime05h.getValue();
	}

	/**
	 * Setter for ptime05h attribute.
	 * @param ptime05h the new value of ptime05h
	 */
	public void setPtime05h(String ptime05h) {
		this.ptime05h.setValue(ptime05h);
	}
	/**
	 * Gets the reference for attribute ptime05v.
	 * @return the ptime05v attribute reference
	 */
	public ElementaryRangeReference getPtime05vReference() {
		return ptime05v.getReference();
	}

	/**
	 * Getter for ptime05v attribute.
	 * @return ptime05v attribute
	 */
	public String getPtime05v() {
		return ptime05v.getValue();
	}

	/**
	 * Setter for ptime05v attribute.
	 * @param ptime05v the new value of ptime05v
	 */
	public void setPtime05v(String ptime05v) {
		this.ptime05v.setValue(ptime05v);
	}
	/**
	 * Gets the reference for attribute ptime05o.
	 * @return the ptime05o attribute reference
	 */
	public ElementaryRangeReference getPtime05oReference() {
		return ptime05o.getReference();
	}

	/**
	 * Getter for ptime05o attribute.
	 * @return ptime05o attribute
	 */
	public String getPtime05o() {
		return ptime05o.getValue();
	}

	/**
	 * Setter for ptime05o attribute.
	 * @param ptime05o the new value of ptime05o
	 */
	public void setPtime05o(String ptime05o) {
		this.ptime05o.setValue(ptime05o);
	}
	/**
	 * Gets the reference for attribute ptype05c.
	 * @return the ptype05c attribute reference
	 */
	public ElementaryRangeReference getPtype05cReference() {
		return ptype05c.getReference();
	}

	/**
	 * Getter for ptype05c attribute.
	 * @return ptype05c attribute
	 */
	public String getPtype05c() {
		return ptype05c.getValue();
	}

	/**
	 * Setter for ptype05c attribute.
	 * @param ptype05c the new value of ptype05c
	 */
	public void setPtype05c(String ptype05c) {
		this.ptype05c.setValue(ptype05c);
	}
	/**
	 * Gets the reference for attribute ptype05p.
	 * @return the ptype05p attribute reference
	 */
	public ElementaryRangeReference getPtype05pReference() {
		return ptype05p.getReference();
	}

	/**
	 * Getter for ptype05p attribute.
	 * @return ptype05p attribute
	 */
	public String getPtype05p() {
		return ptype05p.getValue();
	}

	/**
	 * Setter for ptype05p attribute.
	 * @param ptype05p the new value of ptype05p
	 */
	public void setPtype05p(String ptype05p) {
		this.ptype05p.setValue(ptype05p);
	}
	/**
	 * Gets the reference for attribute ptype05h.
	 * @return the ptype05h attribute reference
	 */
	public ElementaryRangeReference getPtype05hReference() {
		return ptype05h.getReference();
	}

	/**
	 * Getter for ptype05h attribute.
	 * @return ptype05h attribute
	 */
	public String getPtype05h() {
		return ptype05h.getValue();
	}

	/**
	 * Setter for ptype05h attribute.
	 * @param ptype05h the new value of ptype05h
	 */
	public void setPtype05h(String ptype05h) {
		this.ptype05h.setValue(ptype05h);
	}
	/**
	 * Gets the reference for attribute ptype05v.
	 * @return the ptype05v attribute reference
	 */
	public ElementaryRangeReference getPtype05vReference() {
		return ptype05v.getReference();
	}

	/**
	 * Getter for ptype05v attribute.
	 * @return ptype05v attribute
	 */
	public String getPtype05v() {
		return ptype05v.getValue();
	}

	/**
	 * Setter for ptype05v attribute.
	 * @param ptype05v the new value of ptype05v
	 */
	public void setPtype05v(String ptype05v) {
		this.ptype05v.setValue(ptype05v);
	}
	/**
	 * Gets the reference for attribute ptype05o.
	 * @return the ptype05o attribute reference
	 */
	public ElementaryRangeReference getPtype05oReference() {
		return ptype05o.getReference();
	}

	/**
	 * Getter for ptype05o attribute.
	 * @return ptype05o attribute
	 */
	public String getPtype05o() {
		return ptype05o.getValue();
	}

	/**
	 * Setter for ptype05o attribute.
	 * @param ptype05o the new value of ptype05o
	 */
	public void setPtype05o(String ptype05o) {
		this.ptype05o.setValue(ptype05o);
	}
	/**
	 * Gets the reference for attribute paprv05c.
	 * @return the paprv05c attribute reference
	 */
	public ElementaryRangeReference getPaprv05cReference() {
		return paprv05c.getReference();
	}

	/**
	 * Getter for paprv05c attribute.
	 * @return paprv05c attribute
	 */
	public String getPaprv05c() {
		return paprv05c.getValue();
	}

	/**
	 * Setter for paprv05c attribute.
	 * @param paprv05c the new value of paprv05c
	 */
	public void setPaprv05c(String paprv05c) {
		this.paprv05c.setValue(paprv05c);
	}
	/**
	 * Gets the reference for attribute paprv05p.
	 * @return the paprv05p attribute reference
	 */
	public ElementaryRangeReference getPaprv05pReference() {
		return paprv05p.getReference();
	}

	/**
	 * Getter for paprv05p attribute.
	 * @return paprv05p attribute
	 */
	public String getPaprv05p() {
		return paprv05p.getValue();
	}

	/**
	 * Setter for paprv05p attribute.
	 * @param paprv05p the new value of paprv05p
	 */
	public void setPaprv05p(String paprv05p) {
		this.paprv05p.setValue(paprv05p);
	}
	/**
	 * Gets the reference for attribute paprv05h.
	 * @return the paprv05h attribute reference
	 */
	public ElementaryRangeReference getPaprv05hReference() {
		return paprv05h.getReference();
	}

	/**
	 * Getter for paprv05h attribute.
	 * @return paprv05h attribute
	 */
	public String getPaprv05h() {
		return paprv05h.getValue();
	}

	/**
	 * Setter for paprv05h attribute.
	 * @param paprv05h the new value of paprv05h
	 */
	public void setPaprv05h(String paprv05h) {
		this.paprv05h.setValue(paprv05h);
	}
	/**
	 * Gets the reference for attribute paprv05v.
	 * @return the paprv05v attribute reference
	 */
	public ElementaryRangeReference getPaprv05vReference() {
		return paprv05v.getReference();
	}

	/**
	 * Getter for paprv05v attribute.
	 * @return paprv05v attribute
	 */
	public String getPaprv05v() {
		return paprv05v.getValue();
	}

	/**
	 * Setter for paprv05v attribute.
	 * @param paprv05v the new value of paprv05v
	 */
	public void setPaprv05v(String paprv05v) {
		this.paprv05v.setValue(paprv05v);
	}
	/**
	 * Gets the reference for attribute paprv05o.
	 * @return the paprv05o attribute reference
	 */
	public ElementaryRangeReference getPaprv05oReference() {
		return paprv05o.getReference();
	}

	/**
	 * Getter for paprv05o attribute.
	 * @return paprv05o attribute
	 */
	public String getPaprv05o() {
		return paprv05o.getValue();
	}

	/**
	 * Setter for paprv05o attribute.
	 * @param paprv05o the new value of paprv05o
	 */
	public void setPaprv05o(String paprv05o) {
		this.paprv05o.setValue(paprv05o);
	}
	/**
	 * Gets the reference for attribute pstat05c.
	 * @return the pstat05c attribute reference
	 */
	public ElementaryRangeReference getPstat05cReference() {
		return pstat05c.getReference();
	}

	/**
	 * Getter for pstat05c attribute.
	 * @return pstat05c attribute
	 */
	public String getPstat05c() {
		return pstat05c.getValue();
	}

	/**
	 * Setter for pstat05c attribute.
	 * @param pstat05c the new value of pstat05c
	 */
	public void setPstat05c(String pstat05c) {
		this.pstat05c.setValue(pstat05c);
	}
	/**
	 * Gets the reference for attribute pstat05p.
	 * @return the pstat05p attribute reference
	 */
	public ElementaryRangeReference getPstat05pReference() {
		return pstat05p.getReference();
	}

	/**
	 * Getter for pstat05p attribute.
	 * @return pstat05p attribute
	 */
	public String getPstat05p() {
		return pstat05p.getValue();
	}

	/**
	 * Setter for pstat05p attribute.
	 * @param pstat05p the new value of pstat05p
	 */
	public void setPstat05p(String pstat05p) {
		this.pstat05p.setValue(pstat05p);
	}
	/**
	 * Gets the reference for attribute pstat05h.
	 * @return the pstat05h attribute reference
	 */
	public ElementaryRangeReference getPstat05hReference() {
		return pstat05h.getReference();
	}

	/**
	 * Getter for pstat05h attribute.
	 * @return pstat05h attribute
	 */
	public String getPstat05h() {
		return pstat05h.getValue();
	}

	/**
	 * Setter for pstat05h attribute.
	 * @param pstat05h the new value of pstat05h
	 */
	public void setPstat05h(String pstat05h) {
		this.pstat05h.setValue(pstat05h);
	}
	/**
	 * Gets the reference for attribute pstat05v.
	 * @return the pstat05v attribute reference
	 */
	public ElementaryRangeReference getPstat05vReference() {
		return pstat05v.getReference();
	}

	/**
	 * Getter for pstat05v attribute.
	 * @return pstat05v attribute
	 */
	public String getPstat05v() {
		return pstat05v.getValue();
	}

	/**
	 * Setter for pstat05v attribute.
	 * @param pstat05v the new value of pstat05v
	 */
	public void setPstat05v(String pstat05v) {
		this.pstat05v.setValue(pstat05v);
	}
	/**
	 * Gets the reference for attribute pstat05o.
	 * @return the pstat05o attribute reference
	 */
	public ElementaryRangeReference getPstat05oReference() {
		return pstat05o.getReference();
	}

	/**
	 * Getter for pstat05o attribute.
	 * @return pstat05o attribute
	 */
	public String getPstat05o() {
		return pstat05o.getValue();
	}

	/**
	 * Setter for pstat05o attribute.
	 * @param pstat05o the new value of pstat05o
	 */
	public void setPstat05o(String pstat05o) {
		this.pstat05o.setValue(pstat05o);
	}
	/**
	 * Gets the reference for attribute pamt005c.
	 * @return the pamt005c attribute reference
	 */
	public ElementaryRangeReference getPamt005cReference() {
		return pamt005c.getReference();
	}

	/**
	 * Getter for pamt005c attribute.
	 * @return pamt005c attribute
	 */
	public String getPamt005c() {
		return pamt005c.getValue();
	}

	/**
	 * Setter for pamt005c attribute.
	 * @param pamt005c the new value of pamt005c
	 */
	public void setPamt005c(String pamt005c) {
		this.pamt005c.setValue(pamt005c);
	}
	/**
	 * Gets the reference for attribute pamt005p.
	 * @return the pamt005p attribute reference
	 */
	public ElementaryRangeReference getPamt005pReference() {
		return pamt005p.getReference();
	}

	/**
	 * Getter for pamt005p attribute.
	 * @return pamt005p attribute
	 */
	public String getPamt005p() {
		return pamt005p.getValue();
	}

	/**
	 * Setter for pamt005p attribute.
	 * @param pamt005p the new value of pamt005p
	 */
	public void setPamt005p(String pamt005p) {
		this.pamt005p.setValue(pamt005p);
	}
	/**
	 * Gets the reference for attribute pamt005h.
	 * @return the pamt005h attribute reference
	 */
	public ElementaryRangeReference getPamt005hReference() {
		return pamt005h.getReference();
	}

	/**
	 * Getter for pamt005h attribute.
	 * @return pamt005h attribute
	 */
	public String getPamt005h() {
		return pamt005h.getValue();
	}

	/**
	 * Setter for pamt005h attribute.
	 * @param pamt005h the new value of pamt005h
	 */
	public void setPamt005h(String pamt005h) {
		this.pamt005h.setValue(pamt005h);
	}
	/**
	 * Gets the reference for attribute pamt005v.
	 * @return the pamt005v attribute reference
	 */
	public ElementaryRangeReference getPamt005vReference() {
		return pamt005v.getReference();
	}

	/**
	 * Getter for pamt005v attribute.
	 * @return pamt005v attribute
	 */
	public String getPamt005v() {
		return pamt005v.getValue();
	}

	/**
	 * Setter for pamt005v attribute.
	 * @param pamt005v the new value of pamt005v
	 */
	public void setPamt005v(String pamt005v) {
		this.pamt005v.setValue(pamt005v);
	}
	/**
	 * Gets the reference for attribute pamt005o.
	 * @return the pamt005o attribute reference
	 */
	public ElementaryRangeReference getPamt005oReference() {
		return pamt005o.getReference();
	}

	/**
	 * Getter for pamt005o attribute.
	 * @return pamt005o attribute
	 */
	public String getPamt005o() {
		return pamt005o.getValue();
	}

	/**
	 * Setter for pamt005o attribute.
	 * @param pamt005o the new value of pamt005o
	 */
	public void setPamt005o(String pamt005o) {
		this.pamt005o.setValue(pamt005o);
	}
	/**
	 * Gets the reference for attribute sel0005c.
	 * @return the sel0005c attribute reference
	 */
	public ElementaryRangeReference getSel0005cReference() {
		return sel0005c.getReference();
	}

	/**
	 * Getter for sel0005c attribute.
	 * @return sel0005c attribute
	 */
	public String getSel0005c() {
		return sel0005c.getValue();
	}

	/**
	 * Setter for sel0005c attribute.
	 * @param sel0005c the new value of sel0005c
	 */
	public void setSel0005c(String sel0005c) {
		this.sel0005c.setValue(sel0005c);
	}
	/**
	 * Gets the reference for attribute sel0005p.
	 * @return the sel0005p attribute reference
	 */
	public ElementaryRangeReference getSel0005pReference() {
		return sel0005p.getReference();
	}

	/**
	 * Getter for sel0005p attribute.
	 * @return sel0005p attribute
	 */
	public String getSel0005p() {
		return sel0005p.getValue();
	}

	/**
	 * Setter for sel0005p attribute.
	 * @param sel0005p the new value of sel0005p
	 */
	public void setSel0005p(String sel0005p) {
		this.sel0005p.setValue(sel0005p);
	}
	/**
	 * Gets the reference for attribute sel0005h.
	 * @return the sel0005h attribute reference
	 */
	public ElementaryRangeReference getSel0005hReference() {
		return sel0005h.getReference();
	}

	/**
	 * Getter for sel0005h attribute.
	 * @return sel0005h attribute
	 */
	public String getSel0005h() {
		return sel0005h.getValue();
	}

	/**
	 * Setter for sel0005h attribute.
	 * @param sel0005h the new value of sel0005h
	 */
	public void setSel0005h(String sel0005h) {
		this.sel0005h.setValue(sel0005h);
	}
	/**
	 * Gets the reference for attribute sel0005v.
	 * @return the sel0005v attribute reference
	 */
	public ElementaryRangeReference getSel0005vReference() {
		return sel0005v.getReference();
	}

	/**
	 * Getter for sel0005v attribute.
	 * @return sel0005v attribute
	 */
	public String getSel0005v() {
		return sel0005v.getValue();
	}

	/**
	 * Setter for sel0005v attribute.
	 * @param sel0005v the new value of sel0005v
	 */
	public void setSel0005v(String sel0005v) {
		this.sel0005v.setValue(sel0005v);
	}
	/**
	 * Gets the reference for attribute sel0005o.
	 * @return the sel0005o attribute reference
	 */
	public ElementaryRangeReference getSel0005oReference() {
		return sel0005o.getReference();
	}

	/**
	 * Getter for sel0005o attribute.
	 * @return sel0005o attribute
	 */
	public String getSel0005o() {
		return sel0005o.getValue();
	}

	/**
	 * Setter for sel0005o attribute.
	 * @param sel0005o the new value of sel0005o
	 */
	public void setSel0005o(String sel0005o) {
		this.sel0005o.setValue(sel0005o);
	}
	/**
	 * Gets the reference for attribute errmsgc.
	 * @return the errmsgc attribute reference
	 */
	public ElementaryRangeReference getErrmsgcReference() {
		return errmsgc.getReference();
	}

	/**
	 * Getter for errmsgc attribute.
	 * @return errmsgc attribute
	 */
	public String getErrmsgc() {
		return errmsgc.getValue();
	}

	/**
	 * Setter for errmsgc attribute.
	 * @param errmsgc the new value of errmsgc
	 */
	public void setErrmsgc(String errmsgc) {
		this.errmsgc.setValue(errmsgc);
	}
	/**
	 * Gets the reference for attribute errmsgp.
	 * @return the errmsgp attribute reference
	 */
	public ElementaryRangeReference getErrmsgpReference() {
		return errmsgp.getReference();
	}

	/**
	 * Getter for errmsgp attribute.
	 * @return errmsgp attribute
	 */
	public String getErrmsgp() {
		return errmsgp.getValue();
	}

	/**
	 * Setter for errmsgp attribute.
	 * @param errmsgp the new value of errmsgp
	 */
	public void setErrmsgp(String errmsgp) {
		this.errmsgp.setValue(errmsgp);
	}
	/**
	 * Gets the reference for attribute errmsgh.
	 * @return the errmsgh attribute reference
	 */
	public ElementaryRangeReference getErrmsghReference() {
		return errmsgh.getReference();
	}

	/**
	 * Getter for errmsgh attribute.
	 * @return errmsgh attribute
	 */
	public String getErrmsgh() {
		return errmsgh.getValue();
	}

	/**
	 * Setter for errmsgh attribute.
	 * @param errmsgh the new value of errmsgh
	 */
	public void setErrmsgh(String errmsgh) {
		this.errmsgh.setValue(errmsgh);
	}
	/**
	 * Gets the reference for attribute errmsgv.
	 * @return the errmsgv attribute reference
	 */
	public ElementaryRangeReference getErrmsgvReference() {
		return errmsgv.getReference();
	}

	/**
	 * Getter for errmsgv attribute.
	 * @return errmsgv attribute
	 */
	public String getErrmsgv() {
		return errmsgv.getValue();
	}

	/**
	 * Setter for errmsgv attribute.
	 * @param errmsgv the new value of errmsgv
	 */
	public void setErrmsgv(String errmsgv) {
		this.errmsgv.setValue(errmsgv);
	}
	/**
	 * Gets the reference for attribute errmsgo.
	 * @return the errmsgo attribute reference
	 */
	public ElementaryRangeReference getErrmsgoReference() {
		return errmsgo.getReference();
	}

	/**
	 * Getter for errmsgo attribute.
	 * @return errmsgo attribute
	 */
	public String getErrmsgo() {
		return errmsgo.getValue();
	}

	/**
	 * Setter for errmsgo attribute.
	 * @param errmsgo the new value of errmsgo
	 */
	public void setErrmsgo(String errmsgo) {
		this.errmsgo.setValue(errmsgo);
	}
}
