package com.company.app.cotrtlic.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.FixedArray;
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
 * <p>About 'ctrtliai' field, <br>uml entity: com.company.app.cotrtlic.business.model.Ctrtliai
 * <br></p>
 * 
 * <p>About 'ctrtliao' field, <br>uml entity: com.company.app.cotrtlic.business.model.Ctrtliao
 * <br></p>
 * 
 * <p>About 'entity' field, <br>uml entity: com.company.app.cotrtlic.business.model.Entity
 * <br></p>
 * 
 * <p>About 'entity_1' field, <br>uml entity: com.company.app.cotrtlic.business.model.Entity_1
 * <br></p>
 * 
 * @see RecordEntity
 */
public class Group1 extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Union union = new Union(root);
	
	/**
	 * 
	 * Ver: CardDemo_v1.0-15-g27d6c6f-68 Date: 2022-07-19 23:15:58 CDT
	 * 
	 * Credit Card List Screen Layout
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
	private final Group ctrtliai = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(ctrtliai,new AlphanumericType(12));
	private final Elementary trnnamel = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union1 = new Union(ctrtliai);
	private final Elementary trnnamef = new Elementary(union1,new AlphanumericType(1));
	private final Group group = new Group(union1);
	private final Elementary trnnamea = new Elementary(group,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trnnamei = new Elementary(ctrtliai,new AlphanumericType(4));
	private final Elementary title01l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union2 = new Union(ctrtliai);
	private final Elementary title01f = new Elementary(union2,new AlphanumericType(1));
	private final Group group1 = new Group(union2);
	private final Elementary title01a = new Elementary(group1,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary title01i = new Elementary(ctrtliai,new AlphanumericType(40));
	private final Elementary curdatel = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union3 = new Union(ctrtliai);
	private final Elementary curdatef = new Elementary(union3,new AlphanumericType(1));
	private final Group group2 = new Group(union3);
	private final Elementary curdatea = new Elementary(group2,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary curdatei = new Elementary(ctrtliai,new AlphanumericType(8));
	private final Elementary pgmnamel = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union4 = new Union(ctrtliai);
	private final Elementary pgmnamef = new Elementary(union4,new AlphanumericType(1));
	private final Group group3 = new Group(union4);
	private final Elementary pgmnamea = new Elementary(group3,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler4 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary pgmnamei = new Elementary(ctrtliai,new AlphanumericType(8));
	private final Elementary title02l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union5 = new Union(ctrtliai);
	private final Elementary title02f = new Elementary(union5,new AlphanumericType(1));
	private final Group group4 = new Group(union5);
	private final Elementary title02a = new Elementary(group4,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler5 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary title02i = new Elementary(ctrtliai,new AlphanumericType(40));
	private final Elementary curtimel = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union6 = new Union(ctrtliai);
	private final Elementary curtimef = new Elementary(union6,new AlphanumericType(1));
	private final Group group5 = new Group(union6);
	private final Elementary curtimea = new Elementary(group5,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler6 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary curtimei = new Elementary(ctrtliai,new AlphanumericType(8));
	private final Elementary pagenol = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union7 = new Union(ctrtliai);
	private final Elementary pagenof = new Elementary(union7,new AlphanumericType(1));
	private final Group group6 = new Group(union7);
	private final Elementary pagenoa = new Elementary(group6,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler7 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary pagenoi = new Elementary(ctrtliai,new AlphanumericType(3));
	private final Elementary trtypel = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union8 = new Union(ctrtliai);
	private final Elementary trtypef = new Elementary(union8,new AlphanumericType(1));
	private final Group group7 = new Group(union8);
	private final Elementary trtypea = new Elementary(group7,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler8 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypei = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trdescl = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union9 = new Union(ctrtliai);
	private final Elementary trdescf = new Elementary(union9,new AlphanumericType(1));
	private final Group group8 = new Group(union9);
	private final Elementary trdesca = new Elementary(group8,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler9 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trdesci = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtsel1l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union10 = new Union(ctrtliai);
	private final Elementary trtsel1f = new Elementary(union10,new AlphanumericType(1));
	private final Group group9 = new Group(union10);
	private final Elementary trtsel1a = new Elementary(group9,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler10 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtsel1i = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttyp1l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union11 = new Union(ctrtliai);
	private final Elementary trttyp1f = new Elementary(union11,new AlphanumericType(1));
	private final Group group10 = new Group(union11);
	private final Elementary trttyp1a = new Elementary(group10,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler11 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttyp1i = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtypd1l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union12 = new Union(ctrtliai);
	private final Elementary trtypd1f = new Elementary(union12,new AlphanumericType(1));
	private final Group group11 = new Group(union12);
	private final Elementary trtypd1a = new Elementary(group11,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler12 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypd1i = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtsel2l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union13 = new Union(ctrtliai);
	private final Elementary trtsel2f = new Elementary(union13,new AlphanumericType(1));
	private final Group group12 = new Group(union13);
	private final Elementary trtsel2a = new Elementary(group12,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler13 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtsel2i = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttyp2l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union14 = new Union(ctrtliai);
	private final Elementary trttyp2f = new Elementary(union14,new AlphanumericType(1));
	private final Group group13 = new Group(union14);
	private final Elementary trttyp2a = new Elementary(group13,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler14 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttyp2i = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtypd2l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union15 = new Union(ctrtliai);
	private final Elementary trtypd2f = new Elementary(union15,new AlphanumericType(1));
	private final Group group14 = new Group(union15);
	private final Elementary trtypd2a = new Elementary(group14,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler15 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypd2i = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtsel3l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union16 = new Union(ctrtliai);
	private final Elementary trtsel3f = new Elementary(union16,new AlphanumericType(1));
	private final Group group15 = new Group(union16);
	private final Elementary trtsel3a = new Elementary(group15,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler16 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtsel3i = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttyp3l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union17 = new Union(ctrtliai);
	private final Elementary trttyp3f = new Elementary(union17,new AlphanumericType(1));
	private final Group group16 = new Group(union17);
	private final Elementary trttyp3a = new Elementary(group16,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler17 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttyp3i = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtypd3l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union18 = new Union(ctrtliai);
	private final Elementary trtypd3f = new Elementary(union18,new AlphanumericType(1));
	private final Group group17 = new Group(union18);
	private final Elementary trtypd3a = new Elementary(group17,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler18 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypd3i = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtsel4l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union19 = new Union(ctrtliai);
	private final Elementary trtsel4f = new Elementary(union19,new AlphanumericType(1));
	private final Group group18 = new Group(union19);
	private final Elementary trtsel4a = new Elementary(group18,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler19 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtsel4i = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttyp4l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union20 = new Union(ctrtliai);
	private final Elementary trttyp4f = new Elementary(union20,new AlphanumericType(1));
	private final Group group19 = new Group(union20);
	private final Elementary trttyp4a = new Elementary(group19,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler20 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttyp4i = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtypd4l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union21 = new Union(ctrtliai);
	private final Elementary trtypd4f = new Elementary(union21,new AlphanumericType(1));
	private final Group group20 = new Group(union21);
	private final Elementary trtypd4a = new Elementary(group20,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler21 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypd4i = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtsel5l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union22 = new Union(ctrtliai);
	private final Elementary trtsel5f = new Elementary(union22,new AlphanumericType(1));
	private final Group group21 = new Group(union22);
	private final Elementary trtsel5a = new Elementary(group21,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler22 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtsel5i = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttyp5l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union23 = new Union(ctrtliai);
	private final Elementary trttyp5f = new Elementary(union23,new AlphanumericType(1));
	private final Group group22 = new Group(union23);
	private final Elementary trttyp5a = new Elementary(group22,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler23 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttyp5i = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtypd5l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union24 = new Union(ctrtliai);
	private final Elementary trtypd5f = new Elementary(union24,new AlphanumericType(1));
	private final Group group23 = new Group(union24);
	private final Elementary trtypd5a = new Elementary(group23,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler24 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypd5i = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtsel6l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union25 = new Union(ctrtliai);
	private final Elementary trtsel6f = new Elementary(union25,new AlphanumericType(1));
	private final Group group24 = new Group(union25);
	private final Elementary trtsel6a = new Elementary(group24,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler25 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtsel6i = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttyp6l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union26 = new Union(ctrtliai);
	private final Elementary trttyp6f = new Elementary(union26,new AlphanumericType(1));
	private final Group group25 = new Group(union26);
	private final Elementary trttyp6a = new Elementary(group25,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler26 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttyp6i = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtypd6l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union27 = new Union(ctrtliai);
	private final Elementary trtypd6f = new Elementary(union27,new AlphanumericType(1));
	private final Group group26 = new Group(union27);
	private final Elementary trtypd6a = new Elementary(group26,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler27 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypd6i = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtsel7l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union28 = new Union(ctrtliai);
	private final Elementary trtsel7f = new Elementary(union28,new AlphanumericType(1));
	private final Group group27 = new Group(union28);
	private final Elementary trtsel7a = new Elementary(group27,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler28 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtsel7i = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttyp7l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union29 = new Union(ctrtliai);
	private final Elementary trttyp7f = new Elementary(union29,new AlphanumericType(1));
	private final Group group28 = new Group(union29);
	private final Elementary trttyp7a = new Elementary(group28,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler29 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttyp7i = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtypd7l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union30 = new Union(ctrtliai);
	private final Elementary trtypd7f = new Elementary(union30,new AlphanumericType(1));
	private final Group group29 = new Group(union30);
	private final Elementary trtypd7a = new Elementary(group29,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler30 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtypd7i = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary trtselal = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union31 = new Union(ctrtliai);
	private final Elementary trtselaf = new Elementary(union31,new AlphanumericType(1));
	private final Group group30 = new Group(union31);
	private final Elementary trtselaa = new Elementary(group30,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler31 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtselai = new Elementary(ctrtliai,new AlphanumericType(1));
	private final Elementary trttypal = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union32 = new Union(ctrtliai);
	private final Elementary trttypaf = new Elementary(union32,new AlphanumericType(1));
	private final Group group31 = new Group(union32);
	private final Elementary trttypaa = new Elementary(group31,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler32 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trttypai = new Elementary(ctrtliai,new AlphanumericType(2));
	private final Elementary trtdscal = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union33 = new Union(ctrtliai);
	private final Elementary trtdscaf = new Elementary(union33,new AlphanumericType(1));
	private final Group group32 = new Group(union33);
	private final Elementary trtdscaa = new Elementary(group32,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler33 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary trtdscai = new Elementary(ctrtliai,new AlphanumericType(50));
	private final Elementary infomsgl = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union34 = new Union(ctrtliai);
	private final Elementary infomsgf = new Elementary(union34,new AlphanumericType(1));
	private final Group group33 = new Group(union34);
	private final Elementary infomsga = new Elementary(group33,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler34 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary infomsgi = new Elementary(ctrtliai,new AlphanumericType(45));
	private final Elementary errmsgl = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union35 = new Union(ctrtliai);
	private final Elementary errmsgf = new Elementary(union35,new AlphanumericType(1));
	private final Group group34 = new Group(union35);
	private final Elementary errmsga = new Elementary(group34,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler35 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary errmsgi = new Elementary(ctrtliai,new AlphanumericType(78));
	private final Elementary butnf02l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union36 = new Union(ctrtliai);
	private final Elementary butnf02f = new Elementary(union36,new AlphanumericType(1));
	private final Group group35 = new Group(union36);
	private final Elementary butnf02a = new Elementary(group35,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler36 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary butnf02i = new Elementary(ctrtliai,new AlphanumericType(7));
	private final Elementary butnf03l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union37 = new Union(ctrtliai);
	private final Elementary butnf03f = new Elementary(union37,new AlphanumericType(1));
	private final Group group36 = new Group(union37);
	private final Elementary butnf03a = new Elementary(group36,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler37 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary butnf03i = new Elementary(ctrtliai,new AlphanumericType(7));
	private final Elementary butnf07l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union38 = new Union(ctrtliai);
	private final Elementary butnf07f = new Elementary(union38,new AlphanumericType(1));
	private final Group group37 = new Group(union38);
	private final Elementary butnf07a = new Elementary(group37,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler38 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary butnf07i = new Elementary(ctrtliai,new AlphanumericType(10));
	private final Elementary butnf08l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union39 = new Union(ctrtliai);
	private final Elementary butnf08f = new Elementary(union39,new AlphanumericType(1));
	private final Group group38 = new Group(union39);
	private final Elementary butnf08a = new Elementary(group38,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler39 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary butnf08i = new Elementary(ctrtliai,new AlphanumericType(10));
	private final Elementary butnf10l = new Elementary(ctrtliai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union40 = new Union(ctrtliai);
	private final Elementary butnf10f = new Elementary(union40,new AlphanumericType(1));
	private final Group group39 = new Group(union40);
	private final Elementary butnf10a = new Elementary(group39,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler40 = new Filler(ctrtliai,new AlphanumericType(4));
	private final Elementary butnf10i = new Elementary(ctrtliai,new AlphanumericType(8));
	private final Group ctrtliao = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler41 = new Filler(ctrtliao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler42 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trnnamec = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trnnamep = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trnnameh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trnnamev = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trnnameo = new Elementary(ctrtliao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler43 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary title01c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title01p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title01h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title01v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title01o = new Elementary(ctrtliao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler44 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary curdatec = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curdatep = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curdateh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curdatev = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curdateo = new Elementary(ctrtliao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler45 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary pgmnamec = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pgmnamep = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pgmnameh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pgmnamev = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pgmnameo = new Elementary(ctrtliao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler46 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary title02c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title02p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title02h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title02v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary title02o = new Elementary(ctrtliao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler47 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary curtimec = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curtimep = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curtimeh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curtimev = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary curtimeo = new Elementary(ctrtliao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler48 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary pagenoc = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pagenop = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pagenoh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pagenov = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary pagenoo = new Elementary(ctrtliao,new AlphanumericType(3));
	@SuppressWarnings("unused")
	private final Filler filler49 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypec = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypep = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypeh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypev = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypeo = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler50 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trdescc = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trdescp = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trdesch = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trdescv = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trdesco = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler51 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtsel1c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel1p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel1h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel1v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel1o = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler52 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttyp1c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp1p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp1h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp1v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp1o = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler53 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypd1c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd1p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd1h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd1v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd1o = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler54 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtsel2c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel2p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel2h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel2v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel2o = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler55 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttyp2c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp2p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp2h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp2v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp2o = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler56 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypd2c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd2p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd2h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd2v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd2o = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler57 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtsel3c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel3p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel3h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel3v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel3o = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler58 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttyp3c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp3p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp3h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp3v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp3o = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler59 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypd3c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd3p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd3h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd3v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd3o = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler60 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtsel4c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel4p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel4h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel4v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel4o = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler61 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttyp4c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp4p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp4h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp4v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp4o = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler62 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypd4c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd4p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd4h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd4v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd4o = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler63 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtsel5c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel5p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel5h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel5v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel5o = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler64 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttyp5c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp5p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp5h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp5v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp5o = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler65 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypd5c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd5p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd5h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd5v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd5o = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler66 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtsel6c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel6p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel6h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel6v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel6o = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler67 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttyp6c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp6p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp6h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp6v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp6o = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler68 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypd6c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd6p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd6h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd6v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd6o = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler69 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtsel7c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel7p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel7h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel7v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtsel7o = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler70 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttyp7c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp7p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp7h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp7v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttyp7o = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler71 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtypd7c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd7p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd7h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd7v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtypd7o = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler72 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtselac = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtselap = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtselah = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtselav = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtselao = new Elementary(ctrtliao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler73 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trttypac = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttypap = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttypah = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttypav = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trttypao = new Elementary(ctrtliao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler74 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary trtdscac = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtdscap = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtdscah = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtdscav = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary trtdscao = new Elementary(ctrtliao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler75 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary infomsgc = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary infomsgp = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary infomsgh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary infomsgv = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary infomsgo = new Elementary(ctrtliao,new AlphanumericType(45));
	@SuppressWarnings("unused")
	private final Filler filler76 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary errmsgc = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary errmsgp = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary errmsgh = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary errmsgv = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary errmsgo = new Elementary(ctrtliao,new AlphanumericType(78));
	@SuppressWarnings("unused")
	private final Filler filler77 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary butnf02c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf02p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf02h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf02v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf02o = new Elementary(ctrtliao,new AlphanumericType(7));
	@SuppressWarnings("unused")
	private final Filler filler78 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary butnf03c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf03p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf03h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf03v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf03o = new Elementary(ctrtliao,new AlphanumericType(7));
	@SuppressWarnings("unused")
	private final Filler filler79 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary butnf07c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf07p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf07h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf07v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf07o = new Elementary(ctrtliao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler80 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary butnf08c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf08p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf08h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf08v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf08o = new Elementary(ctrtliao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler81 = new Filler(ctrtliao,new AlphanumericType(3));
	private final Elementary butnf10c = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf10p = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf10h = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf10v = new Elementary(ctrtliao,new AlphanumericType(1));
	private final Elementary butnf10o = new Elementary(ctrtliao,new AlphanumericType(8));
	private final Group entity = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler82 = new Filler(entity,new AlphanumericType(238));
	private final Group wsRowDatai = new Group(entity);
	private final Group eachRowi = new Group(wsRowDatai,new FixedArray(7));
	private final Elementary trtsell = new Elementary(eachRowi,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union41 = new Union(eachRowi);
	private final Elementary trtself = new Elementary(union41,new AlphanumericType(1));
	private final Group group40 = new Group(union41);
	private final Elementary trtsela = new Elementary(group40,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler83 = new Filler(eachRowi,new AlphanumericType(4));
	private final Elementary trtseli = new Elementary(eachRowi,new AlphanumericType(1));
	private final Elementary trttypl = new Elementary(eachRowi,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union42 = new Union(eachRowi);
	private final Elementary trttypf = new Elementary(union42,new AlphanumericType(1));
	private final Group group41 = new Group(union42);
	private final Elementary trttypa = new Elementary(group41,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler84 = new Filler(eachRowi,new AlphanumericType(4));
	private final Elementary trttypi = new Elementary(eachRowi,new AlphanumericType(2));
	private final Elementary trtypdl = new Elementary(eachRowi,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union43 = new Union(eachRowi);
	private final Elementary trtypdf = new Elementary(union43,new AlphanumericType(1));
	private final Group group42 = new Group(union43);
	private final Elementary trtypda = new Elementary(group42,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler85 = new Filler(eachRowi,new AlphanumericType(4));
	private final Elementary trtypdi = new Elementary(eachRowi,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler86 = new Filler(entity,new AlphanumericType(137));
	private final Group entity_1 = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler87 = new Filler(entity_1,new AlphanumericType(238));
	private final Group eachRowo = new Group(entity_1,new FixedArray(7));
	@SuppressWarnings("unused")
	private final Filler filler88 = new Filler(eachRowo,new AlphanumericType(3));
	private final Elementary trtselc = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtselp = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtselh = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtselv = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtselo = new Elementary(eachRowo,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler89 = new Filler(eachRowo,new AlphanumericType(3));
	private final Elementary trttypc = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trttypp = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trttyph = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trttypv = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trttypo = new Elementary(eachRowo,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler90 = new Filler(eachRowo,new AlphanumericType(3));
	private final Elementary trtypdc = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtypdp = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtypdh = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtypdv = new Elementary(eachRowo,new AlphanumericType(1));
	private final Elementary trtypdo = new Elementary(eachRowo,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler91 = new Filler(entity_1,new AlphanumericType(137));
	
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
	 * Gets the reference for attribute ctrtliai.
	 * @return the ctrtliai attribute reference
	 */
	public RangeReference getCtrtliaiReference() {
		return ctrtliai.getReference();
	}	
				
	/**
	 * Setter for ctrtliai .
	 */
   	public void setCtrtliai(RangeReference reference) {
       	ctrtliai.getReference().setBytes(reference.getBytes());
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
	 * Gets the reference for attribute pagenol.
	 * @return the pagenol attribute reference
	 */
	public ElementaryRangeReference getPagenolReference() {
		return pagenol.getReference();
	}

	/**
	 * Getter for pagenol attribute.
	 * @return pagenol attribute
	 */
	public int getPagenol() {
		return pagenol.getValue();
	}

	/**
	 * Setter for pagenol attribute.
	 * @param pagenol the new value of pagenol
	 */
	public void setPagenol(int pagenol) {
		this.pagenol.setValue(pagenol);
	}
	/**
	 * Gets the reference for attribute pagenof.
	 * @return the pagenof attribute reference
	 */
	public ElementaryRangeReference getPagenofReference() {
		return pagenof.getReference();
	}

	/**
	 * Getter for pagenof attribute.
	 * @return pagenof attribute
	 */
	public String getPagenof() {
		return pagenof.getValue();
	}

	/**
	 * Setter for pagenof attribute.
	 * @param pagenof the new value of pagenof
	 */
	public void setPagenof(String pagenof) {
		this.pagenof.setValue(pagenof);
	}
	/**
	 * Gets the reference for attribute pagenoa.
	 * @return the pagenoa attribute reference
	 */
	public ElementaryRangeReference getPagenoaReference() {
		return pagenoa.getReference();
	}

	/**
	 * Getter for pagenoa attribute.
	 * @return pagenoa attribute
	 */
	public String getPagenoa() {
		return pagenoa.getValue();
	}

	/**
	 * Setter for pagenoa attribute.
	 * @param pagenoa the new value of pagenoa
	 */
	public void setPagenoa(String pagenoa) {
		this.pagenoa.setValue(pagenoa);
	}
	/**
	 * Gets the reference for attribute pagenoi.
	 * @return the pagenoi attribute reference
	 */
	public ElementaryRangeReference getPagenoiReference() {
		return pagenoi.getReference();
	}

	/**
	 * Getter for pagenoi attribute.
	 * @return pagenoi attribute
	 */
	public String getPagenoi() {
		return pagenoi.getValue();
	}

	/**
	 * Setter for pagenoi attribute.
	 * @param pagenoi the new value of pagenoi
	 */
	public void setPagenoi(String pagenoi) {
		this.pagenoi.setValue(pagenoi);
	}
	/**
	 * Gets the reference for attribute trtypel.
	 * @return the trtypel attribute reference
	 */
	public ElementaryRangeReference getTrtypelReference() {
		return trtypel.getReference();
	}

	/**
	 * Getter for trtypel attribute.
	 * @return trtypel attribute
	 */
	public int getTrtypel() {
		return trtypel.getValue();
	}

	/**
	 * Setter for trtypel attribute.
	 * @param trtypel the new value of trtypel
	 */
	public void setTrtypel(int trtypel) {
		this.trtypel.setValue(trtypel);
	}
	/**
	 * Gets the reference for attribute trtypef.
	 * @return the trtypef attribute reference
	 */
	public ElementaryRangeReference getTrtypefReference() {
		return trtypef.getReference();
	}

	/**
	 * Getter for trtypef attribute.
	 * @return trtypef attribute
	 */
	public String getTrtypef() {
		return trtypef.getValue();
	}

	/**
	 * Setter for trtypef attribute.
	 * @param trtypef the new value of trtypef
	 */
	public void setTrtypef(String trtypef) {
		this.trtypef.setValue(trtypef);
	}
	/**
	 * Gets the reference for attribute trtypea.
	 * @return the trtypea attribute reference
	 */
	public ElementaryRangeReference getTrtypeaReference() {
		return trtypea.getReference();
	}

	/**
	 * Getter for trtypea attribute.
	 * @return trtypea attribute
	 */
	public String getTrtypea() {
		return trtypea.getValue();
	}

	/**
	 * Setter for trtypea attribute.
	 * @param trtypea the new value of trtypea
	 */
	public void setTrtypea(String trtypea) {
		this.trtypea.setValue(trtypea);
	}
	/**
	 * Gets the reference for attribute trtypei.
	 * @return the trtypei attribute reference
	 */
	public ElementaryRangeReference getTrtypeiReference() {
		return trtypei.getReference();
	}

	/**
	 * Getter for trtypei attribute.
	 * @return trtypei attribute
	 */
	public String getTrtypei() {
		return trtypei.getValue();
	}

	/**
	 * Setter for trtypei attribute.
	 * @param trtypei the new value of trtypei
	 */
	public void setTrtypei(String trtypei) {
		this.trtypei.setValue(trtypei);
	}
	/**
	 * Gets the reference for attribute trdescl.
	 * @return the trdescl attribute reference
	 */
	public ElementaryRangeReference getTrdesclReference() {
		return trdescl.getReference();
	}

	/**
	 * Getter for trdescl attribute.
	 * @return trdescl attribute
	 */
	public int getTrdescl() {
		return trdescl.getValue();
	}

	/**
	 * Setter for trdescl attribute.
	 * @param trdescl the new value of trdescl
	 */
	public void setTrdescl(int trdescl) {
		this.trdescl.setValue(trdescl);
	}
	/**
	 * Gets the reference for attribute trdescf.
	 * @return the trdescf attribute reference
	 */
	public ElementaryRangeReference getTrdescfReference() {
		return trdescf.getReference();
	}

	/**
	 * Getter for trdescf attribute.
	 * @return trdescf attribute
	 */
	public String getTrdescf() {
		return trdescf.getValue();
	}

	/**
	 * Setter for trdescf attribute.
	 * @param trdescf the new value of trdescf
	 */
	public void setTrdescf(String trdescf) {
		this.trdescf.setValue(trdescf);
	}
	/**
	 * Gets the reference for attribute trdesca.
	 * @return the trdesca attribute reference
	 */
	public ElementaryRangeReference getTrdescaReference() {
		return trdesca.getReference();
	}

	/**
	 * Getter for trdesca attribute.
	 * @return trdesca attribute
	 */
	public String getTrdesca() {
		return trdesca.getValue();
	}

	/**
	 * Setter for trdesca attribute.
	 * @param trdesca the new value of trdesca
	 */
	public void setTrdesca(String trdesca) {
		this.trdesca.setValue(trdesca);
	}
	/**
	 * Gets the reference for attribute trdesci.
	 * @return the trdesci attribute reference
	 */
	public ElementaryRangeReference getTrdesciReference() {
		return trdesci.getReference();
	}

	/**
	 * Getter for trdesci attribute.
	 * @return trdesci attribute
	 */
	public String getTrdesci() {
		return trdesci.getValue();
	}

	/**
	 * Setter for trdesci attribute.
	 * @param trdesci the new value of trdesci
	 */
	public void setTrdesci(String trdesci) {
		this.trdesci.setValue(trdesci);
	}
	/**
	 * Gets the reference for attribute trtsel1l.
	 * @return the trtsel1l attribute reference
	 */
	public ElementaryRangeReference getTrtsel1lReference() {
		return trtsel1l.getReference();
	}

	/**
	 * Getter for trtsel1l attribute.
	 * @return trtsel1l attribute
	 */
	public int getTrtsel1l() {
		return trtsel1l.getValue();
	}

	/**
	 * Setter for trtsel1l attribute.
	 * @param trtsel1l the new value of trtsel1l
	 */
	public void setTrtsel1l(int trtsel1l) {
		this.trtsel1l.setValue(trtsel1l);
	}
	/**
	 * Gets the reference for attribute trtsel1f.
	 * @return the trtsel1f attribute reference
	 */
	public ElementaryRangeReference getTrtsel1fReference() {
		return trtsel1f.getReference();
	}

	/**
	 * Getter for trtsel1f attribute.
	 * @return trtsel1f attribute
	 */
	public String getTrtsel1f() {
		return trtsel1f.getValue();
	}

	/**
	 * Setter for trtsel1f attribute.
	 * @param trtsel1f the new value of trtsel1f
	 */
	public void setTrtsel1f(String trtsel1f) {
		this.trtsel1f.setValue(trtsel1f);
	}
	/**
	 * Gets the reference for attribute trtsel1a.
	 * @return the trtsel1a attribute reference
	 */
	public ElementaryRangeReference getTrtsel1aReference() {
		return trtsel1a.getReference();
	}

	/**
	 * Getter for trtsel1a attribute.
	 * @return trtsel1a attribute
	 */
	public String getTrtsel1a() {
		return trtsel1a.getValue();
	}

	/**
	 * Setter for trtsel1a attribute.
	 * @param trtsel1a the new value of trtsel1a
	 */
	public void setTrtsel1a(String trtsel1a) {
		this.trtsel1a.setValue(trtsel1a);
	}
	/**
	 * Gets the reference for attribute trtsel1i.
	 * @return the trtsel1i attribute reference
	 */
	public ElementaryRangeReference getTrtsel1iReference() {
		return trtsel1i.getReference();
	}

	/**
	 * Getter for trtsel1i attribute.
	 * @return trtsel1i attribute
	 */
	public String getTrtsel1i() {
		return trtsel1i.getValue();
	}

	/**
	 * Setter for trtsel1i attribute.
	 * @param trtsel1i the new value of trtsel1i
	 */
	public void setTrtsel1i(String trtsel1i) {
		this.trtsel1i.setValue(trtsel1i);
	}
	/**
	 * Gets the reference for attribute trttyp1l.
	 * @return the trttyp1l attribute reference
	 */
	public ElementaryRangeReference getTrttyp1lReference() {
		return trttyp1l.getReference();
	}

	/**
	 * Getter for trttyp1l attribute.
	 * @return trttyp1l attribute
	 */
	public int getTrttyp1l() {
		return trttyp1l.getValue();
	}

	/**
	 * Setter for trttyp1l attribute.
	 * @param trttyp1l the new value of trttyp1l
	 */
	public void setTrttyp1l(int trttyp1l) {
		this.trttyp1l.setValue(trttyp1l);
	}
	/**
	 * Gets the reference for attribute trttyp1f.
	 * @return the trttyp1f attribute reference
	 */
	public ElementaryRangeReference getTrttyp1fReference() {
		return trttyp1f.getReference();
	}

	/**
	 * Getter for trttyp1f attribute.
	 * @return trttyp1f attribute
	 */
	public String getTrttyp1f() {
		return trttyp1f.getValue();
	}

	/**
	 * Setter for trttyp1f attribute.
	 * @param trttyp1f the new value of trttyp1f
	 */
	public void setTrttyp1f(String trttyp1f) {
		this.trttyp1f.setValue(trttyp1f);
	}
	/**
	 * Gets the reference for attribute trttyp1a.
	 * @return the trttyp1a attribute reference
	 */
	public ElementaryRangeReference getTrttyp1aReference() {
		return trttyp1a.getReference();
	}

	/**
	 * Getter for trttyp1a attribute.
	 * @return trttyp1a attribute
	 */
	public String getTrttyp1a() {
		return trttyp1a.getValue();
	}

	/**
	 * Setter for trttyp1a attribute.
	 * @param trttyp1a the new value of trttyp1a
	 */
	public void setTrttyp1a(String trttyp1a) {
		this.trttyp1a.setValue(trttyp1a);
	}
	/**
	 * Gets the reference for attribute trttyp1i.
	 * @return the trttyp1i attribute reference
	 */
	public ElementaryRangeReference getTrttyp1iReference() {
		return trttyp1i.getReference();
	}

	/**
	 * Getter for trttyp1i attribute.
	 * @return trttyp1i attribute
	 */
	public String getTrttyp1i() {
		return trttyp1i.getValue();
	}

	/**
	 * Setter for trttyp1i attribute.
	 * @param trttyp1i the new value of trttyp1i
	 */
	public void setTrttyp1i(String trttyp1i) {
		this.trttyp1i.setValue(trttyp1i);
	}
	/**
	 * Gets the reference for attribute trtypd1l.
	 * @return the trtypd1l attribute reference
	 */
	public ElementaryRangeReference getTrtypd1lReference() {
		return trtypd1l.getReference();
	}

	/**
	 * Getter for trtypd1l attribute.
	 * @return trtypd1l attribute
	 */
	public int getTrtypd1l() {
		return trtypd1l.getValue();
	}

	/**
	 * Setter for trtypd1l attribute.
	 * @param trtypd1l the new value of trtypd1l
	 */
	public void setTrtypd1l(int trtypd1l) {
		this.trtypd1l.setValue(trtypd1l);
	}
	/**
	 * Gets the reference for attribute trtypd1f.
	 * @return the trtypd1f attribute reference
	 */
	public ElementaryRangeReference getTrtypd1fReference() {
		return trtypd1f.getReference();
	}

	/**
	 * Getter for trtypd1f attribute.
	 * @return trtypd1f attribute
	 */
	public String getTrtypd1f() {
		return trtypd1f.getValue();
	}

	/**
	 * Setter for trtypd1f attribute.
	 * @param trtypd1f the new value of trtypd1f
	 */
	public void setTrtypd1f(String trtypd1f) {
		this.trtypd1f.setValue(trtypd1f);
	}
	/**
	 * Gets the reference for attribute trtypd1a.
	 * @return the trtypd1a attribute reference
	 */
	public ElementaryRangeReference getTrtypd1aReference() {
		return trtypd1a.getReference();
	}

	/**
	 * Getter for trtypd1a attribute.
	 * @return trtypd1a attribute
	 */
	public String getTrtypd1a() {
		return trtypd1a.getValue();
	}

	/**
	 * Setter for trtypd1a attribute.
	 * @param trtypd1a the new value of trtypd1a
	 */
	public void setTrtypd1a(String trtypd1a) {
		this.trtypd1a.setValue(trtypd1a);
	}
	/**
	 * Gets the reference for attribute trtypd1i.
	 * @return the trtypd1i attribute reference
	 */
	public ElementaryRangeReference getTrtypd1iReference() {
		return trtypd1i.getReference();
	}

	/**
	 * Getter for trtypd1i attribute.
	 * @return trtypd1i attribute
	 */
	public String getTrtypd1i() {
		return trtypd1i.getValue();
	}

	/**
	 * Setter for trtypd1i attribute.
	 * @param trtypd1i the new value of trtypd1i
	 */
	public void setTrtypd1i(String trtypd1i) {
		this.trtypd1i.setValue(trtypd1i);
	}
	/**
	 * Gets the reference for attribute trtsel2l.
	 * @return the trtsel2l attribute reference
	 */
	public ElementaryRangeReference getTrtsel2lReference() {
		return trtsel2l.getReference();
	}

	/**
	 * Getter for trtsel2l attribute.
	 * @return trtsel2l attribute
	 */
	public int getTrtsel2l() {
		return trtsel2l.getValue();
	}

	/**
	 * Setter for trtsel2l attribute.
	 * @param trtsel2l the new value of trtsel2l
	 */
	public void setTrtsel2l(int trtsel2l) {
		this.trtsel2l.setValue(trtsel2l);
	}
	/**
	 * Gets the reference for attribute trtsel2f.
	 * @return the trtsel2f attribute reference
	 */
	public ElementaryRangeReference getTrtsel2fReference() {
		return trtsel2f.getReference();
	}

	/**
	 * Getter for trtsel2f attribute.
	 * @return trtsel2f attribute
	 */
	public String getTrtsel2f() {
		return trtsel2f.getValue();
	}

	/**
	 * Setter for trtsel2f attribute.
	 * @param trtsel2f the new value of trtsel2f
	 */
	public void setTrtsel2f(String trtsel2f) {
		this.trtsel2f.setValue(trtsel2f);
	}
	/**
	 * Gets the reference for attribute trtsel2a.
	 * @return the trtsel2a attribute reference
	 */
	public ElementaryRangeReference getTrtsel2aReference() {
		return trtsel2a.getReference();
	}

	/**
	 * Getter for trtsel2a attribute.
	 * @return trtsel2a attribute
	 */
	public String getTrtsel2a() {
		return trtsel2a.getValue();
	}

	/**
	 * Setter for trtsel2a attribute.
	 * @param trtsel2a the new value of trtsel2a
	 */
	public void setTrtsel2a(String trtsel2a) {
		this.trtsel2a.setValue(trtsel2a);
	}
	/**
	 * Gets the reference for attribute trtsel2i.
	 * @return the trtsel2i attribute reference
	 */
	public ElementaryRangeReference getTrtsel2iReference() {
		return trtsel2i.getReference();
	}

	/**
	 * Getter for trtsel2i attribute.
	 * @return trtsel2i attribute
	 */
	public String getTrtsel2i() {
		return trtsel2i.getValue();
	}

	/**
	 * Setter for trtsel2i attribute.
	 * @param trtsel2i the new value of trtsel2i
	 */
	public void setTrtsel2i(String trtsel2i) {
		this.trtsel2i.setValue(trtsel2i);
	}
	/**
	 * Gets the reference for attribute trttyp2l.
	 * @return the trttyp2l attribute reference
	 */
	public ElementaryRangeReference getTrttyp2lReference() {
		return trttyp2l.getReference();
	}

	/**
	 * Getter for trttyp2l attribute.
	 * @return trttyp2l attribute
	 */
	public int getTrttyp2l() {
		return trttyp2l.getValue();
	}

	/**
	 * Setter for trttyp2l attribute.
	 * @param trttyp2l the new value of trttyp2l
	 */
	public void setTrttyp2l(int trttyp2l) {
		this.trttyp2l.setValue(trttyp2l);
	}
	/**
	 * Gets the reference for attribute trttyp2f.
	 * @return the trttyp2f attribute reference
	 */
	public ElementaryRangeReference getTrttyp2fReference() {
		return trttyp2f.getReference();
	}

	/**
	 * Getter for trttyp2f attribute.
	 * @return trttyp2f attribute
	 */
	public String getTrttyp2f() {
		return trttyp2f.getValue();
	}

	/**
	 * Setter for trttyp2f attribute.
	 * @param trttyp2f the new value of trttyp2f
	 */
	public void setTrttyp2f(String trttyp2f) {
		this.trttyp2f.setValue(trttyp2f);
	}
	/**
	 * Gets the reference for attribute trttyp2a.
	 * @return the trttyp2a attribute reference
	 */
	public ElementaryRangeReference getTrttyp2aReference() {
		return trttyp2a.getReference();
	}

	/**
	 * Getter for trttyp2a attribute.
	 * @return trttyp2a attribute
	 */
	public String getTrttyp2a() {
		return trttyp2a.getValue();
	}

	/**
	 * Setter for trttyp2a attribute.
	 * @param trttyp2a the new value of trttyp2a
	 */
	public void setTrttyp2a(String trttyp2a) {
		this.trttyp2a.setValue(trttyp2a);
	}
	/**
	 * Gets the reference for attribute trttyp2i.
	 * @return the trttyp2i attribute reference
	 */
	public ElementaryRangeReference getTrttyp2iReference() {
		return trttyp2i.getReference();
	}

	/**
	 * Getter for trttyp2i attribute.
	 * @return trttyp2i attribute
	 */
	public String getTrttyp2i() {
		return trttyp2i.getValue();
	}

	/**
	 * Setter for trttyp2i attribute.
	 * @param trttyp2i the new value of trttyp2i
	 */
	public void setTrttyp2i(String trttyp2i) {
		this.trttyp2i.setValue(trttyp2i);
	}
	/**
	 * Gets the reference for attribute trtypd2l.
	 * @return the trtypd2l attribute reference
	 */
	public ElementaryRangeReference getTrtypd2lReference() {
		return trtypd2l.getReference();
	}

	/**
	 * Getter for trtypd2l attribute.
	 * @return trtypd2l attribute
	 */
	public int getTrtypd2l() {
		return trtypd2l.getValue();
	}

	/**
	 * Setter for trtypd2l attribute.
	 * @param trtypd2l the new value of trtypd2l
	 */
	public void setTrtypd2l(int trtypd2l) {
		this.trtypd2l.setValue(trtypd2l);
	}
	/**
	 * Gets the reference for attribute trtypd2f.
	 * @return the trtypd2f attribute reference
	 */
	public ElementaryRangeReference getTrtypd2fReference() {
		return trtypd2f.getReference();
	}

	/**
	 * Getter for trtypd2f attribute.
	 * @return trtypd2f attribute
	 */
	public String getTrtypd2f() {
		return trtypd2f.getValue();
	}

	/**
	 * Setter for trtypd2f attribute.
	 * @param trtypd2f the new value of trtypd2f
	 */
	public void setTrtypd2f(String trtypd2f) {
		this.trtypd2f.setValue(trtypd2f);
	}
	/**
	 * Gets the reference for attribute trtypd2a.
	 * @return the trtypd2a attribute reference
	 */
	public ElementaryRangeReference getTrtypd2aReference() {
		return trtypd2a.getReference();
	}

	/**
	 * Getter for trtypd2a attribute.
	 * @return trtypd2a attribute
	 */
	public String getTrtypd2a() {
		return trtypd2a.getValue();
	}

	/**
	 * Setter for trtypd2a attribute.
	 * @param trtypd2a the new value of trtypd2a
	 */
	public void setTrtypd2a(String trtypd2a) {
		this.trtypd2a.setValue(trtypd2a);
	}
	/**
	 * Gets the reference for attribute trtypd2i.
	 * @return the trtypd2i attribute reference
	 */
	public ElementaryRangeReference getTrtypd2iReference() {
		return trtypd2i.getReference();
	}

	/**
	 * Getter for trtypd2i attribute.
	 * @return trtypd2i attribute
	 */
	public String getTrtypd2i() {
		return trtypd2i.getValue();
	}

	/**
	 * Setter for trtypd2i attribute.
	 * @param trtypd2i the new value of trtypd2i
	 */
	public void setTrtypd2i(String trtypd2i) {
		this.trtypd2i.setValue(trtypd2i);
	}
	/**
	 * Gets the reference for attribute trtsel3l.
	 * @return the trtsel3l attribute reference
	 */
	public ElementaryRangeReference getTrtsel3lReference() {
		return trtsel3l.getReference();
	}

	/**
	 * Getter for trtsel3l attribute.
	 * @return trtsel3l attribute
	 */
	public int getTrtsel3l() {
		return trtsel3l.getValue();
	}

	/**
	 * Setter for trtsel3l attribute.
	 * @param trtsel3l the new value of trtsel3l
	 */
	public void setTrtsel3l(int trtsel3l) {
		this.trtsel3l.setValue(trtsel3l);
	}
	/**
	 * Gets the reference for attribute trtsel3f.
	 * @return the trtsel3f attribute reference
	 */
	public ElementaryRangeReference getTrtsel3fReference() {
		return trtsel3f.getReference();
	}

	/**
	 * Getter for trtsel3f attribute.
	 * @return trtsel3f attribute
	 */
	public String getTrtsel3f() {
		return trtsel3f.getValue();
	}

	/**
	 * Setter for trtsel3f attribute.
	 * @param trtsel3f the new value of trtsel3f
	 */
	public void setTrtsel3f(String trtsel3f) {
		this.trtsel3f.setValue(trtsel3f);
	}
	/**
	 * Gets the reference for attribute trtsel3a.
	 * @return the trtsel3a attribute reference
	 */
	public ElementaryRangeReference getTrtsel3aReference() {
		return trtsel3a.getReference();
	}

	/**
	 * Getter for trtsel3a attribute.
	 * @return trtsel3a attribute
	 */
	public String getTrtsel3a() {
		return trtsel3a.getValue();
	}

	/**
	 * Setter for trtsel3a attribute.
	 * @param trtsel3a the new value of trtsel3a
	 */
	public void setTrtsel3a(String trtsel3a) {
		this.trtsel3a.setValue(trtsel3a);
	}
	/**
	 * Gets the reference for attribute trtsel3i.
	 * @return the trtsel3i attribute reference
	 */
	public ElementaryRangeReference getTrtsel3iReference() {
		return trtsel3i.getReference();
	}

	/**
	 * Getter for trtsel3i attribute.
	 * @return trtsel3i attribute
	 */
	public String getTrtsel3i() {
		return trtsel3i.getValue();
	}

	/**
	 * Setter for trtsel3i attribute.
	 * @param trtsel3i the new value of trtsel3i
	 */
	public void setTrtsel3i(String trtsel3i) {
		this.trtsel3i.setValue(trtsel3i);
	}
	/**
	 * Gets the reference for attribute trttyp3l.
	 * @return the trttyp3l attribute reference
	 */
	public ElementaryRangeReference getTrttyp3lReference() {
		return trttyp3l.getReference();
	}

	/**
	 * Getter for trttyp3l attribute.
	 * @return trttyp3l attribute
	 */
	public int getTrttyp3l() {
		return trttyp3l.getValue();
	}

	/**
	 * Setter for trttyp3l attribute.
	 * @param trttyp3l the new value of trttyp3l
	 */
	public void setTrttyp3l(int trttyp3l) {
		this.trttyp3l.setValue(trttyp3l);
	}
	/**
	 * Gets the reference for attribute trttyp3f.
	 * @return the trttyp3f attribute reference
	 */
	public ElementaryRangeReference getTrttyp3fReference() {
		return trttyp3f.getReference();
	}

	/**
	 * Getter for trttyp3f attribute.
	 * @return trttyp3f attribute
	 */
	public String getTrttyp3f() {
		return trttyp3f.getValue();
	}

	/**
	 * Setter for trttyp3f attribute.
	 * @param trttyp3f the new value of trttyp3f
	 */
	public void setTrttyp3f(String trttyp3f) {
		this.trttyp3f.setValue(trttyp3f);
	}
	/**
	 * Gets the reference for attribute trttyp3a.
	 * @return the trttyp3a attribute reference
	 */
	public ElementaryRangeReference getTrttyp3aReference() {
		return trttyp3a.getReference();
	}

	/**
	 * Getter for trttyp3a attribute.
	 * @return trttyp3a attribute
	 */
	public String getTrttyp3a() {
		return trttyp3a.getValue();
	}

	/**
	 * Setter for trttyp3a attribute.
	 * @param trttyp3a the new value of trttyp3a
	 */
	public void setTrttyp3a(String trttyp3a) {
		this.trttyp3a.setValue(trttyp3a);
	}
	/**
	 * Gets the reference for attribute trttyp3i.
	 * @return the trttyp3i attribute reference
	 */
	public ElementaryRangeReference getTrttyp3iReference() {
		return trttyp3i.getReference();
	}

	/**
	 * Getter for trttyp3i attribute.
	 * @return trttyp3i attribute
	 */
	public String getTrttyp3i() {
		return trttyp3i.getValue();
	}

	/**
	 * Setter for trttyp3i attribute.
	 * @param trttyp3i the new value of trttyp3i
	 */
	public void setTrttyp3i(String trttyp3i) {
		this.trttyp3i.setValue(trttyp3i);
	}
	/**
	 * Gets the reference for attribute trtypd3l.
	 * @return the trtypd3l attribute reference
	 */
	public ElementaryRangeReference getTrtypd3lReference() {
		return trtypd3l.getReference();
	}

	/**
	 * Getter for trtypd3l attribute.
	 * @return trtypd3l attribute
	 */
	public int getTrtypd3l() {
		return trtypd3l.getValue();
	}

	/**
	 * Setter for trtypd3l attribute.
	 * @param trtypd3l the new value of trtypd3l
	 */
	public void setTrtypd3l(int trtypd3l) {
		this.trtypd3l.setValue(trtypd3l);
	}
	/**
	 * Gets the reference for attribute trtypd3f.
	 * @return the trtypd3f attribute reference
	 */
	public ElementaryRangeReference getTrtypd3fReference() {
		return trtypd3f.getReference();
	}

	/**
	 * Getter for trtypd3f attribute.
	 * @return trtypd3f attribute
	 */
	public String getTrtypd3f() {
		return trtypd3f.getValue();
	}

	/**
	 * Setter for trtypd3f attribute.
	 * @param trtypd3f the new value of trtypd3f
	 */
	public void setTrtypd3f(String trtypd3f) {
		this.trtypd3f.setValue(trtypd3f);
	}
	/**
	 * Gets the reference for attribute trtypd3a.
	 * @return the trtypd3a attribute reference
	 */
	public ElementaryRangeReference getTrtypd3aReference() {
		return trtypd3a.getReference();
	}

	/**
	 * Getter for trtypd3a attribute.
	 * @return trtypd3a attribute
	 */
	public String getTrtypd3a() {
		return trtypd3a.getValue();
	}

	/**
	 * Setter for trtypd3a attribute.
	 * @param trtypd3a the new value of trtypd3a
	 */
	public void setTrtypd3a(String trtypd3a) {
		this.trtypd3a.setValue(trtypd3a);
	}
	/**
	 * Gets the reference for attribute trtypd3i.
	 * @return the trtypd3i attribute reference
	 */
	public ElementaryRangeReference getTrtypd3iReference() {
		return trtypd3i.getReference();
	}

	/**
	 * Getter for trtypd3i attribute.
	 * @return trtypd3i attribute
	 */
	public String getTrtypd3i() {
		return trtypd3i.getValue();
	}

	/**
	 * Setter for trtypd3i attribute.
	 * @param trtypd3i the new value of trtypd3i
	 */
	public void setTrtypd3i(String trtypd3i) {
		this.trtypd3i.setValue(trtypd3i);
	}
	/**
	 * Gets the reference for attribute trtsel4l.
	 * @return the trtsel4l attribute reference
	 */
	public ElementaryRangeReference getTrtsel4lReference() {
		return trtsel4l.getReference();
	}

	/**
	 * Getter for trtsel4l attribute.
	 * @return trtsel4l attribute
	 */
	public int getTrtsel4l() {
		return trtsel4l.getValue();
	}

	/**
	 * Setter for trtsel4l attribute.
	 * @param trtsel4l the new value of trtsel4l
	 */
	public void setTrtsel4l(int trtsel4l) {
		this.trtsel4l.setValue(trtsel4l);
	}
	/**
	 * Gets the reference for attribute trtsel4f.
	 * @return the trtsel4f attribute reference
	 */
	public ElementaryRangeReference getTrtsel4fReference() {
		return trtsel4f.getReference();
	}

	/**
	 * Getter for trtsel4f attribute.
	 * @return trtsel4f attribute
	 */
	public String getTrtsel4f() {
		return trtsel4f.getValue();
	}

	/**
	 * Setter for trtsel4f attribute.
	 * @param trtsel4f the new value of trtsel4f
	 */
	public void setTrtsel4f(String trtsel4f) {
		this.trtsel4f.setValue(trtsel4f);
	}
	/**
	 * Gets the reference for attribute trtsel4a.
	 * @return the trtsel4a attribute reference
	 */
	public ElementaryRangeReference getTrtsel4aReference() {
		return trtsel4a.getReference();
	}

	/**
	 * Getter for trtsel4a attribute.
	 * @return trtsel4a attribute
	 */
	public String getTrtsel4a() {
		return trtsel4a.getValue();
	}

	/**
	 * Setter for trtsel4a attribute.
	 * @param trtsel4a the new value of trtsel4a
	 */
	public void setTrtsel4a(String trtsel4a) {
		this.trtsel4a.setValue(trtsel4a);
	}
	/**
	 * Gets the reference for attribute trtsel4i.
	 * @return the trtsel4i attribute reference
	 */
	public ElementaryRangeReference getTrtsel4iReference() {
		return trtsel4i.getReference();
	}

	/**
	 * Getter for trtsel4i attribute.
	 * @return trtsel4i attribute
	 */
	public String getTrtsel4i() {
		return trtsel4i.getValue();
	}

	/**
	 * Setter for trtsel4i attribute.
	 * @param trtsel4i the new value of trtsel4i
	 */
	public void setTrtsel4i(String trtsel4i) {
		this.trtsel4i.setValue(trtsel4i);
	}
	/**
	 * Gets the reference for attribute trttyp4l.
	 * @return the trttyp4l attribute reference
	 */
	public ElementaryRangeReference getTrttyp4lReference() {
		return trttyp4l.getReference();
	}

	/**
	 * Getter for trttyp4l attribute.
	 * @return trttyp4l attribute
	 */
	public int getTrttyp4l() {
		return trttyp4l.getValue();
	}

	/**
	 * Setter for trttyp4l attribute.
	 * @param trttyp4l the new value of trttyp4l
	 */
	public void setTrttyp4l(int trttyp4l) {
		this.trttyp4l.setValue(trttyp4l);
	}
	/**
	 * Gets the reference for attribute trttyp4f.
	 * @return the trttyp4f attribute reference
	 */
	public ElementaryRangeReference getTrttyp4fReference() {
		return trttyp4f.getReference();
	}

	/**
	 * Getter for trttyp4f attribute.
	 * @return trttyp4f attribute
	 */
	public String getTrttyp4f() {
		return trttyp4f.getValue();
	}

	/**
	 * Setter for trttyp4f attribute.
	 * @param trttyp4f the new value of trttyp4f
	 */
	public void setTrttyp4f(String trttyp4f) {
		this.trttyp4f.setValue(trttyp4f);
	}
	/**
	 * Gets the reference for attribute trttyp4a.
	 * @return the trttyp4a attribute reference
	 */
	public ElementaryRangeReference getTrttyp4aReference() {
		return trttyp4a.getReference();
	}

	/**
	 * Getter for trttyp4a attribute.
	 * @return trttyp4a attribute
	 */
	public String getTrttyp4a() {
		return trttyp4a.getValue();
	}

	/**
	 * Setter for trttyp4a attribute.
	 * @param trttyp4a the new value of trttyp4a
	 */
	public void setTrttyp4a(String trttyp4a) {
		this.trttyp4a.setValue(trttyp4a);
	}
	/**
	 * Gets the reference for attribute trttyp4i.
	 * @return the trttyp4i attribute reference
	 */
	public ElementaryRangeReference getTrttyp4iReference() {
		return trttyp4i.getReference();
	}

	/**
	 * Getter for trttyp4i attribute.
	 * @return trttyp4i attribute
	 */
	public String getTrttyp4i() {
		return trttyp4i.getValue();
	}

	/**
	 * Setter for trttyp4i attribute.
	 * @param trttyp4i the new value of trttyp4i
	 */
	public void setTrttyp4i(String trttyp4i) {
		this.trttyp4i.setValue(trttyp4i);
	}
	/**
	 * Gets the reference for attribute trtypd4l.
	 * @return the trtypd4l attribute reference
	 */
	public ElementaryRangeReference getTrtypd4lReference() {
		return trtypd4l.getReference();
	}

	/**
	 * Getter for trtypd4l attribute.
	 * @return trtypd4l attribute
	 */
	public int getTrtypd4l() {
		return trtypd4l.getValue();
	}

	/**
	 * Setter for trtypd4l attribute.
	 * @param trtypd4l the new value of trtypd4l
	 */
	public void setTrtypd4l(int trtypd4l) {
		this.trtypd4l.setValue(trtypd4l);
	}
	/**
	 * Gets the reference for attribute trtypd4f.
	 * @return the trtypd4f attribute reference
	 */
	public ElementaryRangeReference getTrtypd4fReference() {
		return trtypd4f.getReference();
	}

	/**
	 * Getter for trtypd4f attribute.
	 * @return trtypd4f attribute
	 */
	public String getTrtypd4f() {
		return trtypd4f.getValue();
	}

	/**
	 * Setter for trtypd4f attribute.
	 * @param trtypd4f the new value of trtypd4f
	 */
	public void setTrtypd4f(String trtypd4f) {
		this.trtypd4f.setValue(trtypd4f);
	}
	/**
	 * Gets the reference for attribute trtypd4a.
	 * @return the trtypd4a attribute reference
	 */
	public ElementaryRangeReference getTrtypd4aReference() {
		return trtypd4a.getReference();
	}

	/**
	 * Getter for trtypd4a attribute.
	 * @return trtypd4a attribute
	 */
	public String getTrtypd4a() {
		return trtypd4a.getValue();
	}

	/**
	 * Setter for trtypd4a attribute.
	 * @param trtypd4a the new value of trtypd4a
	 */
	public void setTrtypd4a(String trtypd4a) {
		this.trtypd4a.setValue(trtypd4a);
	}
	/**
	 * Gets the reference for attribute trtypd4i.
	 * @return the trtypd4i attribute reference
	 */
	public ElementaryRangeReference getTrtypd4iReference() {
		return trtypd4i.getReference();
	}

	/**
	 * Getter for trtypd4i attribute.
	 * @return trtypd4i attribute
	 */
	public String getTrtypd4i() {
		return trtypd4i.getValue();
	}

	/**
	 * Setter for trtypd4i attribute.
	 * @param trtypd4i the new value of trtypd4i
	 */
	public void setTrtypd4i(String trtypd4i) {
		this.trtypd4i.setValue(trtypd4i);
	}
	/**
	 * Gets the reference for attribute trtsel5l.
	 * @return the trtsel5l attribute reference
	 */
	public ElementaryRangeReference getTrtsel5lReference() {
		return trtsel5l.getReference();
	}

	/**
	 * Getter for trtsel5l attribute.
	 * @return trtsel5l attribute
	 */
	public int getTrtsel5l() {
		return trtsel5l.getValue();
	}

	/**
	 * Setter for trtsel5l attribute.
	 * @param trtsel5l the new value of trtsel5l
	 */
	public void setTrtsel5l(int trtsel5l) {
		this.trtsel5l.setValue(trtsel5l);
	}
	/**
	 * Gets the reference for attribute trtsel5f.
	 * @return the trtsel5f attribute reference
	 */
	public ElementaryRangeReference getTrtsel5fReference() {
		return trtsel5f.getReference();
	}

	/**
	 * Getter for trtsel5f attribute.
	 * @return trtsel5f attribute
	 */
	public String getTrtsel5f() {
		return trtsel5f.getValue();
	}

	/**
	 * Setter for trtsel5f attribute.
	 * @param trtsel5f the new value of trtsel5f
	 */
	public void setTrtsel5f(String trtsel5f) {
		this.trtsel5f.setValue(trtsel5f);
	}
	/**
	 * Gets the reference for attribute trtsel5a.
	 * @return the trtsel5a attribute reference
	 */
	public ElementaryRangeReference getTrtsel5aReference() {
		return trtsel5a.getReference();
	}

	/**
	 * Getter for trtsel5a attribute.
	 * @return trtsel5a attribute
	 */
	public String getTrtsel5a() {
		return trtsel5a.getValue();
	}

	/**
	 * Setter for trtsel5a attribute.
	 * @param trtsel5a the new value of trtsel5a
	 */
	public void setTrtsel5a(String trtsel5a) {
		this.trtsel5a.setValue(trtsel5a);
	}
	/**
	 * Gets the reference for attribute trtsel5i.
	 * @return the trtsel5i attribute reference
	 */
	public ElementaryRangeReference getTrtsel5iReference() {
		return trtsel5i.getReference();
	}

	/**
	 * Getter for trtsel5i attribute.
	 * @return trtsel5i attribute
	 */
	public String getTrtsel5i() {
		return trtsel5i.getValue();
	}

	/**
	 * Setter for trtsel5i attribute.
	 * @param trtsel5i the new value of trtsel5i
	 */
	public void setTrtsel5i(String trtsel5i) {
		this.trtsel5i.setValue(trtsel5i);
	}
	/**
	 * Gets the reference for attribute trttyp5l.
	 * @return the trttyp5l attribute reference
	 */
	public ElementaryRangeReference getTrttyp5lReference() {
		return trttyp5l.getReference();
	}

	/**
	 * Getter for trttyp5l attribute.
	 * @return trttyp5l attribute
	 */
	public int getTrttyp5l() {
		return trttyp5l.getValue();
	}

	/**
	 * Setter for trttyp5l attribute.
	 * @param trttyp5l the new value of trttyp5l
	 */
	public void setTrttyp5l(int trttyp5l) {
		this.trttyp5l.setValue(trttyp5l);
	}
	/**
	 * Gets the reference for attribute trttyp5f.
	 * @return the trttyp5f attribute reference
	 */
	public ElementaryRangeReference getTrttyp5fReference() {
		return trttyp5f.getReference();
	}

	/**
	 * Getter for trttyp5f attribute.
	 * @return trttyp5f attribute
	 */
	public String getTrttyp5f() {
		return trttyp5f.getValue();
	}

	/**
	 * Setter for trttyp5f attribute.
	 * @param trttyp5f the new value of trttyp5f
	 */
	public void setTrttyp5f(String trttyp5f) {
		this.trttyp5f.setValue(trttyp5f);
	}
	/**
	 * Gets the reference for attribute trttyp5a.
	 * @return the trttyp5a attribute reference
	 */
	public ElementaryRangeReference getTrttyp5aReference() {
		return trttyp5a.getReference();
	}

	/**
	 * Getter for trttyp5a attribute.
	 * @return trttyp5a attribute
	 */
	public String getTrttyp5a() {
		return trttyp5a.getValue();
	}

	/**
	 * Setter for trttyp5a attribute.
	 * @param trttyp5a the new value of trttyp5a
	 */
	public void setTrttyp5a(String trttyp5a) {
		this.trttyp5a.setValue(trttyp5a);
	}
	/**
	 * Gets the reference for attribute trttyp5i.
	 * @return the trttyp5i attribute reference
	 */
	public ElementaryRangeReference getTrttyp5iReference() {
		return trttyp5i.getReference();
	}

	/**
	 * Getter for trttyp5i attribute.
	 * @return trttyp5i attribute
	 */
	public String getTrttyp5i() {
		return trttyp5i.getValue();
	}

	/**
	 * Setter for trttyp5i attribute.
	 * @param trttyp5i the new value of trttyp5i
	 */
	public void setTrttyp5i(String trttyp5i) {
		this.trttyp5i.setValue(trttyp5i);
	}
	/**
	 * Gets the reference for attribute trtypd5l.
	 * @return the trtypd5l attribute reference
	 */
	public ElementaryRangeReference getTrtypd5lReference() {
		return trtypd5l.getReference();
	}

	/**
	 * Getter for trtypd5l attribute.
	 * @return trtypd5l attribute
	 */
	public int getTrtypd5l() {
		return trtypd5l.getValue();
	}

	/**
	 * Setter for trtypd5l attribute.
	 * @param trtypd5l the new value of trtypd5l
	 */
	public void setTrtypd5l(int trtypd5l) {
		this.trtypd5l.setValue(trtypd5l);
	}
	/**
	 * Gets the reference for attribute trtypd5f.
	 * @return the trtypd5f attribute reference
	 */
	public ElementaryRangeReference getTrtypd5fReference() {
		return trtypd5f.getReference();
	}

	/**
	 * Getter for trtypd5f attribute.
	 * @return trtypd5f attribute
	 */
	public String getTrtypd5f() {
		return trtypd5f.getValue();
	}

	/**
	 * Setter for trtypd5f attribute.
	 * @param trtypd5f the new value of trtypd5f
	 */
	public void setTrtypd5f(String trtypd5f) {
		this.trtypd5f.setValue(trtypd5f);
	}
	/**
	 * Gets the reference for attribute trtypd5a.
	 * @return the trtypd5a attribute reference
	 */
	public ElementaryRangeReference getTrtypd5aReference() {
		return trtypd5a.getReference();
	}

	/**
	 * Getter for trtypd5a attribute.
	 * @return trtypd5a attribute
	 */
	public String getTrtypd5a() {
		return trtypd5a.getValue();
	}

	/**
	 * Setter for trtypd5a attribute.
	 * @param trtypd5a the new value of trtypd5a
	 */
	public void setTrtypd5a(String trtypd5a) {
		this.trtypd5a.setValue(trtypd5a);
	}
	/**
	 * Gets the reference for attribute trtypd5i.
	 * @return the trtypd5i attribute reference
	 */
	public ElementaryRangeReference getTrtypd5iReference() {
		return trtypd5i.getReference();
	}

	/**
	 * Getter for trtypd5i attribute.
	 * @return trtypd5i attribute
	 */
	public String getTrtypd5i() {
		return trtypd5i.getValue();
	}

	/**
	 * Setter for trtypd5i attribute.
	 * @param trtypd5i the new value of trtypd5i
	 */
	public void setTrtypd5i(String trtypd5i) {
		this.trtypd5i.setValue(trtypd5i);
	}
	/**
	 * Gets the reference for attribute trtsel6l.
	 * @return the trtsel6l attribute reference
	 */
	public ElementaryRangeReference getTrtsel6lReference() {
		return trtsel6l.getReference();
	}

	/**
	 * Getter for trtsel6l attribute.
	 * @return trtsel6l attribute
	 */
	public int getTrtsel6l() {
		return trtsel6l.getValue();
	}

	/**
	 * Setter for trtsel6l attribute.
	 * @param trtsel6l the new value of trtsel6l
	 */
	public void setTrtsel6l(int trtsel6l) {
		this.trtsel6l.setValue(trtsel6l);
	}
	/**
	 * Gets the reference for attribute trtsel6f.
	 * @return the trtsel6f attribute reference
	 */
	public ElementaryRangeReference getTrtsel6fReference() {
		return trtsel6f.getReference();
	}

	/**
	 * Getter for trtsel6f attribute.
	 * @return trtsel6f attribute
	 */
	public String getTrtsel6f() {
		return trtsel6f.getValue();
	}

	/**
	 * Setter for trtsel6f attribute.
	 * @param trtsel6f the new value of trtsel6f
	 */
	public void setTrtsel6f(String trtsel6f) {
		this.trtsel6f.setValue(trtsel6f);
	}
	/**
	 * Gets the reference for attribute trtsel6a.
	 * @return the trtsel6a attribute reference
	 */
	public ElementaryRangeReference getTrtsel6aReference() {
		return trtsel6a.getReference();
	}

	/**
	 * Getter for trtsel6a attribute.
	 * @return trtsel6a attribute
	 */
	public String getTrtsel6a() {
		return trtsel6a.getValue();
	}

	/**
	 * Setter for trtsel6a attribute.
	 * @param trtsel6a the new value of trtsel6a
	 */
	public void setTrtsel6a(String trtsel6a) {
		this.trtsel6a.setValue(trtsel6a);
	}
	/**
	 * Gets the reference for attribute trtsel6i.
	 * @return the trtsel6i attribute reference
	 */
	public ElementaryRangeReference getTrtsel6iReference() {
		return trtsel6i.getReference();
	}

	/**
	 * Getter for trtsel6i attribute.
	 * @return trtsel6i attribute
	 */
	public String getTrtsel6i() {
		return trtsel6i.getValue();
	}

	/**
	 * Setter for trtsel6i attribute.
	 * @param trtsel6i the new value of trtsel6i
	 */
	public void setTrtsel6i(String trtsel6i) {
		this.trtsel6i.setValue(trtsel6i);
	}
	/**
	 * Gets the reference for attribute trttyp6l.
	 * @return the trttyp6l attribute reference
	 */
	public ElementaryRangeReference getTrttyp6lReference() {
		return trttyp6l.getReference();
	}

	/**
	 * Getter for trttyp6l attribute.
	 * @return trttyp6l attribute
	 */
	public int getTrttyp6l() {
		return trttyp6l.getValue();
	}

	/**
	 * Setter for trttyp6l attribute.
	 * @param trttyp6l the new value of trttyp6l
	 */
	public void setTrttyp6l(int trttyp6l) {
		this.trttyp6l.setValue(trttyp6l);
	}
	/**
	 * Gets the reference for attribute trttyp6f.
	 * @return the trttyp6f attribute reference
	 */
	public ElementaryRangeReference getTrttyp6fReference() {
		return trttyp6f.getReference();
	}

	/**
	 * Getter for trttyp6f attribute.
	 * @return trttyp6f attribute
	 */
	public String getTrttyp6f() {
		return trttyp6f.getValue();
	}

	/**
	 * Setter for trttyp6f attribute.
	 * @param trttyp6f the new value of trttyp6f
	 */
	public void setTrttyp6f(String trttyp6f) {
		this.trttyp6f.setValue(trttyp6f);
	}
	/**
	 * Gets the reference for attribute trttyp6a.
	 * @return the trttyp6a attribute reference
	 */
	public ElementaryRangeReference getTrttyp6aReference() {
		return trttyp6a.getReference();
	}

	/**
	 * Getter for trttyp6a attribute.
	 * @return trttyp6a attribute
	 */
	public String getTrttyp6a() {
		return trttyp6a.getValue();
	}

	/**
	 * Setter for trttyp6a attribute.
	 * @param trttyp6a the new value of trttyp6a
	 */
	public void setTrttyp6a(String trttyp6a) {
		this.trttyp6a.setValue(trttyp6a);
	}
	/**
	 * Gets the reference for attribute trttyp6i.
	 * @return the trttyp6i attribute reference
	 */
	public ElementaryRangeReference getTrttyp6iReference() {
		return trttyp6i.getReference();
	}

	/**
	 * Getter for trttyp6i attribute.
	 * @return trttyp6i attribute
	 */
	public String getTrttyp6i() {
		return trttyp6i.getValue();
	}

	/**
	 * Setter for trttyp6i attribute.
	 * @param trttyp6i the new value of trttyp6i
	 */
	public void setTrttyp6i(String trttyp6i) {
		this.trttyp6i.setValue(trttyp6i);
	}
	/**
	 * Gets the reference for attribute trtypd6l.
	 * @return the trtypd6l attribute reference
	 */
	public ElementaryRangeReference getTrtypd6lReference() {
		return trtypd6l.getReference();
	}

	/**
	 * Getter for trtypd6l attribute.
	 * @return trtypd6l attribute
	 */
	public int getTrtypd6l() {
		return trtypd6l.getValue();
	}

	/**
	 * Setter for trtypd6l attribute.
	 * @param trtypd6l the new value of trtypd6l
	 */
	public void setTrtypd6l(int trtypd6l) {
		this.trtypd6l.setValue(trtypd6l);
	}
	/**
	 * Gets the reference for attribute trtypd6f.
	 * @return the trtypd6f attribute reference
	 */
	public ElementaryRangeReference getTrtypd6fReference() {
		return trtypd6f.getReference();
	}

	/**
	 * Getter for trtypd6f attribute.
	 * @return trtypd6f attribute
	 */
	public String getTrtypd6f() {
		return trtypd6f.getValue();
	}

	/**
	 * Setter for trtypd6f attribute.
	 * @param trtypd6f the new value of trtypd6f
	 */
	public void setTrtypd6f(String trtypd6f) {
		this.trtypd6f.setValue(trtypd6f);
	}
	/**
	 * Gets the reference for attribute trtypd6a.
	 * @return the trtypd6a attribute reference
	 */
	public ElementaryRangeReference getTrtypd6aReference() {
		return trtypd6a.getReference();
	}

	/**
	 * Getter for trtypd6a attribute.
	 * @return trtypd6a attribute
	 */
	public String getTrtypd6a() {
		return trtypd6a.getValue();
	}

	/**
	 * Setter for trtypd6a attribute.
	 * @param trtypd6a the new value of trtypd6a
	 */
	public void setTrtypd6a(String trtypd6a) {
		this.trtypd6a.setValue(trtypd6a);
	}
	/**
	 * Gets the reference for attribute trtypd6i.
	 * @return the trtypd6i attribute reference
	 */
	public ElementaryRangeReference getTrtypd6iReference() {
		return trtypd6i.getReference();
	}

	/**
	 * Getter for trtypd6i attribute.
	 * @return trtypd6i attribute
	 */
	public String getTrtypd6i() {
		return trtypd6i.getValue();
	}

	/**
	 * Setter for trtypd6i attribute.
	 * @param trtypd6i the new value of trtypd6i
	 */
	public void setTrtypd6i(String trtypd6i) {
		this.trtypd6i.setValue(trtypd6i);
	}
	/**
	 * Gets the reference for attribute trtsel7l.
	 * @return the trtsel7l attribute reference
	 */
	public ElementaryRangeReference getTrtsel7lReference() {
		return trtsel7l.getReference();
	}

	/**
	 * Getter for trtsel7l attribute.
	 * @return trtsel7l attribute
	 */
	public int getTrtsel7l() {
		return trtsel7l.getValue();
	}

	/**
	 * Setter for trtsel7l attribute.
	 * @param trtsel7l the new value of trtsel7l
	 */
	public void setTrtsel7l(int trtsel7l) {
		this.trtsel7l.setValue(trtsel7l);
	}
	/**
	 * Gets the reference for attribute trtsel7f.
	 * @return the trtsel7f attribute reference
	 */
	public ElementaryRangeReference getTrtsel7fReference() {
		return trtsel7f.getReference();
	}

	/**
	 * Getter for trtsel7f attribute.
	 * @return trtsel7f attribute
	 */
	public String getTrtsel7f() {
		return trtsel7f.getValue();
	}

	/**
	 * Setter for trtsel7f attribute.
	 * @param trtsel7f the new value of trtsel7f
	 */
	public void setTrtsel7f(String trtsel7f) {
		this.trtsel7f.setValue(trtsel7f);
	}
	/**
	 * Gets the reference for attribute trtsel7a.
	 * @return the trtsel7a attribute reference
	 */
	public ElementaryRangeReference getTrtsel7aReference() {
		return trtsel7a.getReference();
	}

	/**
	 * Getter for trtsel7a attribute.
	 * @return trtsel7a attribute
	 */
	public String getTrtsel7a() {
		return trtsel7a.getValue();
	}

	/**
	 * Setter for trtsel7a attribute.
	 * @param trtsel7a the new value of trtsel7a
	 */
	public void setTrtsel7a(String trtsel7a) {
		this.trtsel7a.setValue(trtsel7a);
	}
	/**
	 * Gets the reference for attribute trtsel7i.
	 * @return the trtsel7i attribute reference
	 */
	public ElementaryRangeReference getTrtsel7iReference() {
		return trtsel7i.getReference();
	}

	/**
	 * Getter for trtsel7i attribute.
	 * @return trtsel7i attribute
	 */
	public String getTrtsel7i() {
		return trtsel7i.getValue();
	}

	/**
	 * Setter for trtsel7i attribute.
	 * @param trtsel7i the new value of trtsel7i
	 */
	public void setTrtsel7i(String trtsel7i) {
		this.trtsel7i.setValue(trtsel7i);
	}
	/**
	 * Gets the reference for attribute trttyp7l.
	 * @return the trttyp7l attribute reference
	 */
	public ElementaryRangeReference getTrttyp7lReference() {
		return trttyp7l.getReference();
	}

	/**
	 * Getter for trttyp7l attribute.
	 * @return trttyp7l attribute
	 */
	public int getTrttyp7l() {
		return trttyp7l.getValue();
	}

	/**
	 * Setter for trttyp7l attribute.
	 * @param trttyp7l the new value of trttyp7l
	 */
	public void setTrttyp7l(int trttyp7l) {
		this.trttyp7l.setValue(trttyp7l);
	}
	/**
	 * Gets the reference for attribute trttyp7f.
	 * @return the trttyp7f attribute reference
	 */
	public ElementaryRangeReference getTrttyp7fReference() {
		return trttyp7f.getReference();
	}

	/**
	 * Getter for trttyp7f attribute.
	 * @return trttyp7f attribute
	 */
	public String getTrttyp7f() {
		return trttyp7f.getValue();
	}

	/**
	 * Setter for trttyp7f attribute.
	 * @param trttyp7f the new value of trttyp7f
	 */
	public void setTrttyp7f(String trttyp7f) {
		this.trttyp7f.setValue(trttyp7f);
	}
	/**
	 * Gets the reference for attribute trttyp7a.
	 * @return the trttyp7a attribute reference
	 */
	public ElementaryRangeReference getTrttyp7aReference() {
		return trttyp7a.getReference();
	}

	/**
	 * Getter for trttyp7a attribute.
	 * @return trttyp7a attribute
	 */
	public String getTrttyp7a() {
		return trttyp7a.getValue();
	}

	/**
	 * Setter for trttyp7a attribute.
	 * @param trttyp7a the new value of trttyp7a
	 */
	public void setTrttyp7a(String trttyp7a) {
		this.trttyp7a.setValue(trttyp7a);
	}
	/**
	 * Gets the reference for attribute trttyp7i.
	 * @return the trttyp7i attribute reference
	 */
	public ElementaryRangeReference getTrttyp7iReference() {
		return trttyp7i.getReference();
	}

	/**
	 * Getter for trttyp7i attribute.
	 * @return trttyp7i attribute
	 */
	public String getTrttyp7i() {
		return trttyp7i.getValue();
	}

	/**
	 * Setter for trttyp7i attribute.
	 * @param trttyp7i the new value of trttyp7i
	 */
	public void setTrttyp7i(String trttyp7i) {
		this.trttyp7i.setValue(trttyp7i);
	}
	/**
	 * Gets the reference for attribute trtypd7l.
	 * @return the trtypd7l attribute reference
	 */
	public ElementaryRangeReference getTrtypd7lReference() {
		return trtypd7l.getReference();
	}

	/**
	 * Getter for trtypd7l attribute.
	 * @return trtypd7l attribute
	 */
	public int getTrtypd7l() {
		return trtypd7l.getValue();
	}

	/**
	 * Setter for trtypd7l attribute.
	 * @param trtypd7l the new value of trtypd7l
	 */
	public void setTrtypd7l(int trtypd7l) {
		this.trtypd7l.setValue(trtypd7l);
	}
	/**
	 * Gets the reference for attribute trtypd7f.
	 * @return the trtypd7f attribute reference
	 */
	public ElementaryRangeReference getTrtypd7fReference() {
		return trtypd7f.getReference();
	}

	/**
	 * Getter for trtypd7f attribute.
	 * @return trtypd7f attribute
	 */
	public String getTrtypd7f() {
		return trtypd7f.getValue();
	}

	/**
	 * Setter for trtypd7f attribute.
	 * @param trtypd7f the new value of trtypd7f
	 */
	public void setTrtypd7f(String trtypd7f) {
		this.trtypd7f.setValue(trtypd7f);
	}
	/**
	 * Gets the reference for attribute trtypd7a.
	 * @return the trtypd7a attribute reference
	 */
	public ElementaryRangeReference getTrtypd7aReference() {
		return trtypd7a.getReference();
	}

	/**
	 * Getter for trtypd7a attribute.
	 * @return trtypd7a attribute
	 */
	public String getTrtypd7a() {
		return trtypd7a.getValue();
	}

	/**
	 * Setter for trtypd7a attribute.
	 * @param trtypd7a the new value of trtypd7a
	 */
	public void setTrtypd7a(String trtypd7a) {
		this.trtypd7a.setValue(trtypd7a);
	}
	/**
	 * Gets the reference for attribute trtypd7i.
	 * @return the trtypd7i attribute reference
	 */
	public ElementaryRangeReference getTrtypd7iReference() {
		return trtypd7i.getReference();
	}

	/**
	 * Getter for trtypd7i attribute.
	 * @return trtypd7i attribute
	 */
	public String getTrtypd7i() {
		return trtypd7i.getValue();
	}

	/**
	 * Setter for trtypd7i attribute.
	 * @param trtypd7i the new value of trtypd7i
	 */
	public void setTrtypd7i(String trtypd7i) {
		this.trtypd7i.setValue(trtypd7i);
	}
	/**
	 * Gets the reference for attribute trtselal.
	 * @return the trtselal attribute reference
	 */
	public ElementaryRangeReference getTrtselalReference() {
		return trtselal.getReference();
	}

	/**
	 * Getter for trtselal attribute.
	 * @return trtselal attribute
	 */
	public int getTrtselal() {
		return trtselal.getValue();
	}

	/**
	 * Setter for trtselal attribute.
	 * @param trtselal the new value of trtselal
	 */
	public void setTrtselal(int trtselal) {
		this.trtselal.setValue(trtselal);
	}
	/**
	 * Gets the reference for attribute trtselaf.
	 * @return the trtselaf attribute reference
	 */
	public ElementaryRangeReference getTrtselafReference() {
		return trtselaf.getReference();
	}

	/**
	 * Getter for trtselaf attribute.
	 * @return trtselaf attribute
	 */
	public String getTrtselaf() {
		return trtselaf.getValue();
	}

	/**
	 * Setter for trtselaf attribute.
	 * @param trtselaf the new value of trtselaf
	 */
	public void setTrtselaf(String trtselaf) {
		this.trtselaf.setValue(trtselaf);
	}
	/**
	 * Gets the reference for attribute trtselaa.
	 * @return the trtselaa attribute reference
	 */
	public ElementaryRangeReference getTrtselaaReference() {
		return trtselaa.getReference();
	}

	/**
	 * Getter for trtselaa attribute.
	 * @return trtselaa attribute
	 */
	public String getTrtselaa() {
		return trtselaa.getValue();
	}

	/**
	 * Setter for trtselaa attribute.
	 * @param trtselaa the new value of trtselaa
	 */
	public void setTrtselaa(String trtselaa) {
		this.trtselaa.setValue(trtselaa);
	}
	/**
	 * Gets the reference for attribute trtselai.
	 * @return the trtselai attribute reference
	 */
	public ElementaryRangeReference getTrtselaiReference() {
		return trtselai.getReference();
	}

	/**
	 * Getter for trtselai attribute.
	 * @return trtselai attribute
	 */
	public String getTrtselai() {
		return trtselai.getValue();
	}

	/**
	 * Setter for trtselai attribute.
	 * @param trtselai the new value of trtselai
	 */
	public void setTrtselai(String trtselai) {
		this.trtselai.setValue(trtselai);
	}
	/**
	 * Gets the reference for attribute trttypal.
	 * @return the trttypal attribute reference
	 */
	public ElementaryRangeReference getTrttypalReference() {
		return trttypal.getReference();
	}

	/**
	 * Getter for trttypal attribute.
	 * @return trttypal attribute
	 */
	public int getTrttypal() {
		return trttypal.getValue();
	}

	/**
	 * Setter for trttypal attribute.
	 * @param trttypal the new value of trttypal
	 */
	public void setTrttypal(int trttypal) {
		this.trttypal.setValue(trttypal);
	}
	/**
	 * Gets the reference for attribute trttypaf.
	 * @return the trttypaf attribute reference
	 */
	public ElementaryRangeReference getTrttypafReference() {
		return trttypaf.getReference();
	}

	/**
	 * Getter for trttypaf attribute.
	 * @return trttypaf attribute
	 */
	public String getTrttypaf() {
		return trttypaf.getValue();
	}

	/**
	 * Setter for trttypaf attribute.
	 * @param trttypaf the new value of trttypaf
	 */
	public void setTrttypaf(String trttypaf) {
		this.trttypaf.setValue(trttypaf);
	}
	/**
	 * Gets the reference for attribute trttypaa.
	 * @return the trttypaa attribute reference
	 */
	public ElementaryRangeReference getTrttypaaReference() {
		return trttypaa.getReference();
	}

	/**
	 * Getter for trttypaa attribute.
	 * @return trttypaa attribute
	 */
	public String getTrttypaa() {
		return trttypaa.getValue();
	}

	/**
	 * Setter for trttypaa attribute.
	 * @param trttypaa the new value of trttypaa
	 */
	public void setTrttypaa(String trttypaa) {
		this.trttypaa.setValue(trttypaa);
	}
	/**
	 * Gets the reference for attribute trttypai.
	 * @return the trttypai attribute reference
	 */
	public ElementaryRangeReference getTrttypaiReference() {
		return trttypai.getReference();
	}

	/**
	 * Getter for trttypai attribute.
	 * @return trttypai attribute
	 */
	public String getTrttypai() {
		return trttypai.getValue();
	}

	/**
	 * Setter for trttypai attribute.
	 * @param trttypai the new value of trttypai
	 */
	public void setTrttypai(String trttypai) {
		this.trttypai.setValue(trttypai);
	}
	/**
	 * Gets the reference for attribute trtdscal.
	 * @return the trtdscal attribute reference
	 */
	public ElementaryRangeReference getTrtdscalReference() {
		return trtdscal.getReference();
	}

	/**
	 * Getter for trtdscal attribute.
	 * @return trtdscal attribute
	 */
	public int getTrtdscal() {
		return trtdscal.getValue();
	}

	/**
	 * Setter for trtdscal attribute.
	 * @param trtdscal the new value of trtdscal
	 */
	public void setTrtdscal(int trtdscal) {
		this.trtdscal.setValue(trtdscal);
	}
	/**
	 * Gets the reference for attribute trtdscaf.
	 * @return the trtdscaf attribute reference
	 */
	public ElementaryRangeReference getTrtdscafReference() {
		return trtdscaf.getReference();
	}

	/**
	 * Getter for trtdscaf attribute.
	 * @return trtdscaf attribute
	 */
	public String getTrtdscaf() {
		return trtdscaf.getValue();
	}

	/**
	 * Setter for trtdscaf attribute.
	 * @param trtdscaf the new value of trtdscaf
	 */
	public void setTrtdscaf(String trtdscaf) {
		this.trtdscaf.setValue(trtdscaf);
	}
	/**
	 * Gets the reference for attribute trtdscaa.
	 * @return the trtdscaa attribute reference
	 */
	public ElementaryRangeReference getTrtdscaaReference() {
		return trtdscaa.getReference();
	}

	/**
	 * Getter for trtdscaa attribute.
	 * @return trtdscaa attribute
	 */
	public String getTrtdscaa() {
		return trtdscaa.getValue();
	}

	/**
	 * Setter for trtdscaa attribute.
	 * @param trtdscaa the new value of trtdscaa
	 */
	public void setTrtdscaa(String trtdscaa) {
		this.trtdscaa.setValue(trtdscaa);
	}
	/**
	 * Gets the reference for attribute trtdscai.
	 * @return the trtdscai attribute reference
	 */
	public ElementaryRangeReference getTrtdscaiReference() {
		return trtdscai.getReference();
	}

	/**
	 * Getter for trtdscai attribute.
	 * @return trtdscai attribute
	 */
	public String getTrtdscai() {
		return trtdscai.getValue();
	}

	/**
	 * Setter for trtdscai attribute.
	 * @param trtdscai the new value of trtdscai
	 */
	public void setTrtdscai(String trtdscai) {
		this.trtdscai.setValue(trtdscai);
	}
	/**
	 * Gets the reference for attribute infomsgl.
	 * @return the infomsgl attribute reference
	 */
	public ElementaryRangeReference getInfomsglReference() {
		return infomsgl.getReference();
	}

	/**
	 * Getter for infomsgl attribute.
	 * @return infomsgl attribute
	 */
	public int getInfomsgl() {
		return infomsgl.getValue();
	}

	/**
	 * Setter for infomsgl attribute.
	 * @param infomsgl the new value of infomsgl
	 */
	public void setInfomsgl(int infomsgl) {
		this.infomsgl.setValue(infomsgl);
	}
	/**
	 * Gets the reference for attribute infomsgf.
	 * @return the infomsgf attribute reference
	 */
	public ElementaryRangeReference getInfomsgfReference() {
		return infomsgf.getReference();
	}

	/**
	 * Getter for infomsgf attribute.
	 * @return infomsgf attribute
	 */
	public String getInfomsgf() {
		return infomsgf.getValue();
	}

	/**
	 * Setter for infomsgf attribute.
	 * @param infomsgf the new value of infomsgf
	 */
	public void setInfomsgf(String infomsgf) {
		this.infomsgf.setValue(infomsgf);
	}
	/**
	 * Gets the reference for attribute infomsga.
	 * @return the infomsga attribute reference
	 */
	public ElementaryRangeReference getInfomsgaReference() {
		return infomsga.getReference();
	}

	/**
	 * Getter for infomsga attribute.
	 * @return infomsga attribute
	 */
	public String getInfomsga() {
		return infomsga.getValue();
	}

	/**
	 * Setter for infomsga attribute.
	 * @param infomsga the new value of infomsga
	 */
	public void setInfomsga(String infomsga) {
		this.infomsga.setValue(infomsga);
	}
	/**
	 * Gets the reference for attribute infomsgi.
	 * @return the infomsgi attribute reference
	 */
	public ElementaryRangeReference getInfomsgiReference() {
		return infomsgi.getReference();
	}

	/**
	 * Getter for infomsgi attribute.
	 * @return infomsgi attribute
	 */
	public String getInfomsgi() {
		return infomsgi.getValue();
	}

	/**
	 * Setter for infomsgi attribute.
	 * @param infomsgi the new value of infomsgi
	 */
	public void setInfomsgi(String infomsgi) {
		this.infomsgi.setValue(infomsgi);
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
	 * Gets the reference for attribute butnf02l.
	 * @return the butnf02l attribute reference
	 */
	public ElementaryRangeReference getButnf02lReference() {
		return butnf02l.getReference();
	}

	/**
	 * Getter for butnf02l attribute.
	 * @return butnf02l attribute
	 */
	public int getButnf02l() {
		return butnf02l.getValue();
	}

	/**
	 * Setter for butnf02l attribute.
	 * @param butnf02l the new value of butnf02l
	 */
	public void setButnf02l(int butnf02l) {
		this.butnf02l.setValue(butnf02l);
	}
	/**
	 * Gets the reference for attribute butnf02f.
	 * @return the butnf02f attribute reference
	 */
	public ElementaryRangeReference getButnf02fReference() {
		return butnf02f.getReference();
	}

	/**
	 * Getter for butnf02f attribute.
	 * @return butnf02f attribute
	 */
	public String getButnf02f() {
		return butnf02f.getValue();
	}

	/**
	 * Setter for butnf02f attribute.
	 * @param butnf02f the new value of butnf02f
	 */
	public void setButnf02f(String butnf02f) {
		this.butnf02f.setValue(butnf02f);
	}
	/**
	 * Gets the reference for attribute butnf02a.
	 * @return the butnf02a attribute reference
	 */
	public ElementaryRangeReference getButnf02aReference() {
		return butnf02a.getReference();
	}

	/**
	 * Getter for butnf02a attribute.
	 * @return butnf02a attribute
	 */
	public String getButnf02a() {
		return butnf02a.getValue();
	}

	/**
	 * Setter for butnf02a attribute.
	 * @param butnf02a the new value of butnf02a
	 */
	public void setButnf02a(String butnf02a) {
		this.butnf02a.setValue(butnf02a);
	}
	/**
	 * Gets the reference for attribute butnf02i.
	 * @return the butnf02i attribute reference
	 */
	public ElementaryRangeReference getButnf02iReference() {
		return butnf02i.getReference();
	}

	/**
	 * Getter for butnf02i attribute.
	 * @return butnf02i attribute
	 */
	public String getButnf02i() {
		return butnf02i.getValue();
	}

	/**
	 * Setter for butnf02i attribute.
	 * @param butnf02i the new value of butnf02i
	 */
	public void setButnf02i(String butnf02i) {
		this.butnf02i.setValue(butnf02i);
	}
	/**
	 * Gets the reference for attribute butnf03l.
	 * @return the butnf03l attribute reference
	 */
	public ElementaryRangeReference getButnf03lReference() {
		return butnf03l.getReference();
	}

	/**
	 * Getter for butnf03l attribute.
	 * @return butnf03l attribute
	 */
	public int getButnf03l() {
		return butnf03l.getValue();
	}

	/**
	 * Setter for butnf03l attribute.
	 * @param butnf03l the new value of butnf03l
	 */
	public void setButnf03l(int butnf03l) {
		this.butnf03l.setValue(butnf03l);
	}
	/**
	 * Gets the reference for attribute butnf03f.
	 * @return the butnf03f attribute reference
	 */
	public ElementaryRangeReference getButnf03fReference() {
		return butnf03f.getReference();
	}

	/**
	 * Getter for butnf03f attribute.
	 * @return butnf03f attribute
	 */
	public String getButnf03f() {
		return butnf03f.getValue();
	}

	/**
	 * Setter for butnf03f attribute.
	 * @param butnf03f the new value of butnf03f
	 */
	public void setButnf03f(String butnf03f) {
		this.butnf03f.setValue(butnf03f);
	}
	/**
	 * Gets the reference for attribute butnf03a.
	 * @return the butnf03a attribute reference
	 */
	public ElementaryRangeReference getButnf03aReference() {
		return butnf03a.getReference();
	}

	/**
	 * Getter for butnf03a attribute.
	 * @return butnf03a attribute
	 */
	public String getButnf03a() {
		return butnf03a.getValue();
	}

	/**
	 * Setter for butnf03a attribute.
	 * @param butnf03a the new value of butnf03a
	 */
	public void setButnf03a(String butnf03a) {
		this.butnf03a.setValue(butnf03a);
	}
	/**
	 * Gets the reference for attribute butnf03i.
	 * @return the butnf03i attribute reference
	 */
	public ElementaryRangeReference getButnf03iReference() {
		return butnf03i.getReference();
	}

	/**
	 * Getter for butnf03i attribute.
	 * @return butnf03i attribute
	 */
	public String getButnf03i() {
		return butnf03i.getValue();
	}

	/**
	 * Setter for butnf03i attribute.
	 * @param butnf03i the new value of butnf03i
	 */
	public void setButnf03i(String butnf03i) {
		this.butnf03i.setValue(butnf03i);
	}
	/**
	 * Gets the reference for attribute butnf07l.
	 * @return the butnf07l attribute reference
	 */
	public ElementaryRangeReference getButnf07lReference() {
		return butnf07l.getReference();
	}

	/**
	 * Getter for butnf07l attribute.
	 * @return butnf07l attribute
	 */
	public int getButnf07l() {
		return butnf07l.getValue();
	}

	/**
	 * Setter for butnf07l attribute.
	 * @param butnf07l the new value of butnf07l
	 */
	public void setButnf07l(int butnf07l) {
		this.butnf07l.setValue(butnf07l);
	}
	/**
	 * Gets the reference for attribute butnf07f.
	 * @return the butnf07f attribute reference
	 */
	public ElementaryRangeReference getButnf07fReference() {
		return butnf07f.getReference();
	}

	/**
	 * Getter for butnf07f attribute.
	 * @return butnf07f attribute
	 */
	public String getButnf07f() {
		return butnf07f.getValue();
	}

	/**
	 * Setter for butnf07f attribute.
	 * @param butnf07f the new value of butnf07f
	 */
	public void setButnf07f(String butnf07f) {
		this.butnf07f.setValue(butnf07f);
	}
	/**
	 * Gets the reference for attribute butnf07a.
	 * @return the butnf07a attribute reference
	 */
	public ElementaryRangeReference getButnf07aReference() {
		return butnf07a.getReference();
	}

	/**
	 * Getter for butnf07a attribute.
	 * @return butnf07a attribute
	 */
	public String getButnf07a() {
		return butnf07a.getValue();
	}

	/**
	 * Setter for butnf07a attribute.
	 * @param butnf07a the new value of butnf07a
	 */
	public void setButnf07a(String butnf07a) {
		this.butnf07a.setValue(butnf07a);
	}
	/**
	 * Gets the reference for attribute butnf07i.
	 * @return the butnf07i attribute reference
	 */
	public ElementaryRangeReference getButnf07iReference() {
		return butnf07i.getReference();
	}

	/**
	 * Getter for butnf07i attribute.
	 * @return butnf07i attribute
	 */
	public String getButnf07i() {
		return butnf07i.getValue();
	}

	/**
	 * Setter for butnf07i attribute.
	 * @param butnf07i the new value of butnf07i
	 */
	public void setButnf07i(String butnf07i) {
		this.butnf07i.setValue(butnf07i);
	}
	/**
	 * Gets the reference for attribute butnf08l.
	 * @return the butnf08l attribute reference
	 */
	public ElementaryRangeReference getButnf08lReference() {
		return butnf08l.getReference();
	}

	/**
	 * Getter for butnf08l attribute.
	 * @return butnf08l attribute
	 */
	public int getButnf08l() {
		return butnf08l.getValue();
	}

	/**
	 * Setter for butnf08l attribute.
	 * @param butnf08l the new value of butnf08l
	 */
	public void setButnf08l(int butnf08l) {
		this.butnf08l.setValue(butnf08l);
	}
	/**
	 * Gets the reference for attribute butnf08f.
	 * @return the butnf08f attribute reference
	 */
	public ElementaryRangeReference getButnf08fReference() {
		return butnf08f.getReference();
	}

	/**
	 * Getter for butnf08f attribute.
	 * @return butnf08f attribute
	 */
	public String getButnf08f() {
		return butnf08f.getValue();
	}

	/**
	 * Setter for butnf08f attribute.
	 * @param butnf08f the new value of butnf08f
	 */
	public void setButnf08f(String butnf08f) {
		this.butnf08f.setValue(butnf08f);
	}
	/**
	 * Gets the reference for attribute butnf08a.
	 * @return the butnf08a attribute reference
	 */
	public ElementaryRangeReference getButnf08aReference() {
		return butnf08a.getReference();
	}

	/**
	 * Getter for butnf08a attribute.
	 * @return butnf08a attribute
	 */
	public String getButnf08a() {
		return butnf08a.getValue();
	}

	/**
	 * Setter for butnf08a attribute.
	 * @param butnf08a the new value of butnf08a
	 */
	public void setButnf08a(String butnf08a) {
		this.butnf08a.setValue(butnf08a);
	}
	/**
	 * Gets the reference for attribute butnf08i.
	 * @return the butnf08i attribute reference
	 */
	public ElementaryRangeReference getButnf08iReference() {
		return butnf08i.getReference();
	}

	/**
	 * Getter for butnf08i attribute.
	 * @return butnf08i attribute
	 */
	public String getButnf08i() {
		return butnf08i.getValue();
	}

	/**
	 * Setter for butnf08i attribute.
	 * @param butnf08i the new value of butnf08i
	 */
	public void setButnf08i(String butnf08i) {
		this.butnf08i.setValue(butnf08i);
	}
	/**
	 * Gets the reference for attribute butnf10l.
	 * @return the butnf10l attribute reference
	 */
	public ElementaryRangeReference getButnf10lReference() {
		return butnf10l.getReference();
	}

	/**
	 * Getter for butnf10l attribute.
	 * @return butnf10l attribute
	 */
	public int getButnf10l() {
		return butnf10l.getValue();
	}

	/**
	 * Setter for butnf10l attribute.
	 * @param butnf10l the new value of butnf10l
	 */
	public void setButnf10l(int butnf10l) {
		this.butnf10l.setValue(butnf10l);
	}
	/**
	 * Gets the reference for attribute butnf10f.
	 * @return the butnf10f attribute reference
	 */
	public ElementaryRangeReference getButnf10fReference() {
		return butnf10f.getReference();
	}

	/**
	 * Getter for butnf10f attribute.
	 * @return butnf10f attribute
	 */
	public String getButnf10f() {
		return butnf10f.getValue();
	}

	/**
	 * Setter for butnf10f attribute.
	 * @param butnf10f the new value of butnf10f
	 */
	public void setButnf10f(String butnf10f) {
		this.butnf10f.setValue(butnf10f);
	}
	/**
	 * Gets the reference for attribute butnf10a.
	 * @return the butnf10a attribute reference
	 */
	public ElementaryRangeReference getButnf10aReference() {
		return butnf10a.getReference();
	}

	/**
	 * Getter for butnf10a attribute.
	 * @return butnf10a attribute
	 */
	public String getButnf10a() {
		return butnf10a.getValue();
	}

	/**
	 * Setter for butnf10a attribute.
	 * @param butnf10a the new value of butnf10a
	 */
	public void setButnf10a(String butnf10a) {
		this.butnf10a.setValue(butnf10a);
	}
	/**
	 * Gets the reference for attribute butnf10i.
	 * @return the butnf10i attribute reference
	 */
	public ElementaryRangeReference getButnf10iReference() {
		return butnf10i.getReference();
	}

	/**
	 * Getter for butnf10i attribute.
	 * @return butnf10i attribute
	 */
	public String getButnf10i() {
		return butnf10i.getValue();
	}

	/**
	 * Setter for butnf10i attribute.
	 * @param butnf10i the new value of butnf10i
	 */
	public void setButnf10i(String butnf10i) {
		this.butnf10i.setValue(butnf10i);
	}
	
	/**
	 * Gets the reference for attribute ctrtliao.
	 * @return the ctrtliao attribute reference
	 */
	public RangeReference getCtrtliaoReference() {
		return ctrtliao.getReference();
	}	
				
	/**
	 * Setter for ctrtliao .
	 */
   	public void setCtrtliao(RangeReference reference) {
       	ctrtliao.getReference().setBytes(reference.getBytes());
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
	 * Gets the reference for attribute pagenoc.
	 * @return the pagenoc attribute reference
	 */
	public ElementaryRangeReference getPagenocReference() {
		return pagenoc.getReference();
	}

	/**
	 * Getter for pagenoc attribute.
	 * @return pagenoc attribute
	 */
	public String getPagenoc() {
		return pagenoc.getValue();
	}

	/**
	 * Setter for pagenoc attribute.
	 * @param pagenoc the new value of pagenoc
	 */
	public void setPagenoc(String pagenoc) {
		this.pagenoc.setValue(pagenoc);
	}
	/**
	 * Gets the reference for attribute pagenop.
	 * @return the pagenop attribute reference
	 */
	public ElementaryRangeReference getPagenopReference() {
		return pagenop.getReference();
	}

	/**
	 * Getter for pagenop attribute.
	 * @return pagenop attribute
	 */
	public String getPagenop() {
		return pagenop.getValue();
	}

	/**
	 * Setter for pagenop attribute.
	 * @param pagenop the new value of pagenop
	 */
	public void setPagenop(String pagenop) {
		this.pagenop.setValue(pagenop);
	}
	/**
	 * Gets the reference for attribute pagenoh.
	 * @return the pagenoh attribute reference
	 */
	public ElementaryRangeReference getPagenohReference() {
		return pagenoh.getReference();
	}

	/**
	 * Getter for pagenoh attribute.
	 * @return pagenoh attribute
	 */
	public String getPagenoh() {
		return pagenoh.getValue();
	}

	/**
	 * Setter for pagenoh attribute.
	 * @param pagenoh the new value of pagenoh
	 */
	public void setPagenoh(String pagenoh) {
		this.pagenoh.setValue(pagenoh);
	}
	/**
	 * Gets the reference for attribute pagenov.
	 * @return the pagenov attribute reference
	 */
	public ElementaryRangeReference getPagenovReference() {
		return pagenov.getReference();
	}

	/**
	 * Getter for pagenov attribute.
	 * @return pagenov attribute
	 */
	public String getPagenov() {
		return pagenov.getValue();
	}

	/**
	 * Setter for pagenov attribute.
	 * @param pagenov the new value of pagenov
	 */
	public void setPagenov(String pagenov) {
		this.pagenov.setValue(pagenov);
	}
	/**
	 * Gets the reference for attribute pagenoo.
	 * @return the pagenoo attribute reference
	 */
	public ElementaryRangeReference getPagenooReference() {
		return pagenoo.getReference();
	}

	/**
	 * Getter for pagenoo attribute.
	 * @return pagenoo attribute
	 */
	public String getPagenoo() {
		return pagenoo.getValue();
	}

	/**
	 * Setter for pagenoo attribute.
	 * @param pagenoo the new value of pagenoo
	 */
	public void setPagenoo(String pagenoo) {
		this.pagenoo.setValue(pagenoo);
	}
	/**
	 * Gets the reference for attribute trtypec.
	 * @return the trtypec attribute reference
	 */
	public ElementaryRangeReference getTrtypecReference() {
		return trtypec.getReference();
	}

	/**
	 * Getter for trtypec attribute.
	 * @return trtypec attribute
	 */
	public String getTrtypec() {
		return trtypec.getValue();
	}

	/**
	 * Setter for trtypec attribute.
	 * @param trtypec the new value of trtypec
	 */
	public void setTrtypec(String trtypec) {
		this.trtypec.setValue(trtypec);
	}
	/**
	 * Gets the reference for attribute trtypep.
	 * @return the trtypep attribute reference
	 */
	public ElementaryRangeReference getTrtypepReference() {
		return trtypep.getReference();
	}

	/**
	 * Getter for trtypep attribute.
	 * @return trtypep attribute
	 */
	public String getTrtypep() {
		return trtypep.getValue();
	}

	/**
	 * Setter for trtypep attribute.
	 * @param trtypep the new value of trtypep
	 */
	public void setTrtypep(String trtypep) {
		this.trtypep.setValue(trtypep);
	}
	/**
	 * Gets the reference for attribute trtypeh.
	 * @return the trtypeh attribute reference
	 */
	public ElementaryRangeReference getTrtypehReference() {
		return trtypeh.getReference();
	}

	/**
	 * Getter for trtypeh attribute.
	 * @return trtypeh attribute
	 */
	public String getTrtypeh() {
		return trtypeh.getValue();
	}

	/**
	 * Setter for trtypeh attribute.
	 * @param trtypeh the new value of trtypeh
	 */
	public void setTrtypeh(String trtypeh) {
		this.trtypeh.setValue(trtypeh);
	}
	/**
	 * Gets the reference for attribute trtypev.
	 * @return the trtypev attribute reference
	 */
	public ElementaryRangeReference getTrtypevReference() {
		return trtypev.getReference();
	}

	/**
	 * Getter for trtypev attribute.
	 * @return trtypev attribute
	 */
	public String getTrtypev() {
		return trtypev.getValue();
	}

	/**
	 * Setter for trtypev attribute.
	 * @param trtypev the new value of trtypev
	 */
	public void setTrtypev(String trtypev) {
		this.trtypev.setValue(trtypev);
	}
	/**
	 * Gets the reference for attribute trtypeo.
	 * @return the trtypeo attribute reference
	 */
	public ElementaryRangeReference getTrtypeoReference() {
		return trtypeo.getReference();
	}

	/**
	 * Getter for trtypeo attribute.
	 * @return trtypeo attribute
	 */
	public String getTrtypeo() {
		return trtypeo.getValue();
	}

	/**
	 * Setter for trtypeo attribute.
	 * @param trtypeo the new value of trtypeo
	 */
	public void setTrtypeo(String trtypeo) {
		this.trtypeo.setValue(trtypeo);
	}
	/**
	 * Gets the reference for attribute trdescc.
	 * @return the trdescc attribute reference
	 */
	public ElementaryRangeReference getTrdesccReference() {
		return trdescc.getReference();
	}

	/**
	 * Getter for trdescc attribute.
	 * @return trdescc attribute
	 */
	public String getTrdescc() {
		return trdescc.getValue();
	}

	/**
	 * Setter for trdescc attribute.
	 * @param trdescc the new value of trdescc
	 */
	public void setTrdescc(String trdescc) {
		this.trdescc.setValue(trdescc);
	}
	/**
	 * Gets the reference for attribute trdescp.
	 * @return the trdescp attribute reference
	 */
	public ElementaryRangeReference getTrdescpReference() {
		return trdescp.getReference();
	}

	/**
	 * Getter for trdescp attribute.
	 * @return trdescp attribute
	 */
	public String getTrdescp() {
		return trdescp.getValue();
	}

	/**
	 * Setter for trdescp attribute.
	 * @param trdescp the new value of trdescp
	 */
	public void setTrdescp(String trdescp) {
		this.trdescp.setValue(trdescp);
	}
	/**
	 * Gets the reference for attribute trdesch.
	 * @return the trdesch attribute reference
	 */
	public ElementaryRangeReference getTrdeschReference() {
		return trdesch.getReference();
	}

	/**
	 * Getter for trdesch attribute.
	 * @return trdesch attribute
	 */
	public String getTrdesch() {
		return trdesch.getValue();
	}

	/**
	 * Setter for trdesch attribute.
	 * @param trdesch the new value of trdesch
	 */
	public void setTrdesch(String trdesch) {
		this.trdesch.setValue(trdesch);
	}
	/**
	 * Gets the reference for attribute trdescv.
	 * @return the trdescv attribute reference
	 */
	public ElementaryRangeReference getTrdescvReference() {
		return trdescv.getReference();
	}

	/**
	 * Getter for trdescv attribute.
	 * @return trdescv attribute
	 */
	public String getTrdescv() {
		return trdescv.getValue();
	}

	/**
	 * Setter for trdescv attribute.
	 * @param trdescv the new value of trdescv
	 */
	public void setTrdescv(String trdescv) {
		this.trdescv.setValue(trdescv);
	}
	/**
	 * Gets the reference for attribute trdesco.
	 * @return the trdesco attribute reference
	 */
	public ElementaryRangeReference getTrdescoReference() {
		return trdesco.getReference();
	}

	/**
	 * Getter for trdesco attribute.
	 * @return trdesco attribute
	 */
	public String getTrdesco() {
		return trdesco.getValue();
	}

	/**
	 * Setter for trdesco attribute.
	 * @param trdesco the new value of trdesco
	 */
	public void setTrdesco(String trdesco) {
		this.trdesco.setValue(trdesco);
	}
	/**
	 * Gets the reference for attribute trtsel1c.
	 * @return the trtsel1c attribute reference
	 */
	public ElementaryRangeReference getTrtsel1cReference() {
		return trtsel1c.getReference();
	}

	/**
	 * Getter for trtsel1c attribute.
	 * @return trtsel1c attribute
	 */
	public String getTrtsel1c() {
		return trtsel1c.getValue();
	}

	/**
	 * Setter for trtsel1c attribute.
	 * @param trtsel1c the new value of trtsel1c
	 */
	public void setTrtsel1c(String trtsel1c) {
		this.trtsel1c.setValue(trtsel1c);
	}
	/**
	 * Gets the reference for attribute trtsel1p.
	 * @return the trtsel1p attribute reference
	 */
	public ElementaryRangeReference getTrtsel1pReference() {
		return trtsel1p.getReference();
	}

	/**
	 * Getter for trtsel1p attribute.
	 * @return trtsel1p attribute
	 */
	public String getTrtsel1p() {
		return trtsel1p.getValue();
	}

	/**
	 * Setter for trtsel1p attribute.
	 * @param trtsel1p the new value of trtsel1p
	 */
	public void setTrtsel1p(String trtsel1p) {
		this.trtsel1p.setValue(trtsel1p);
	}
	/**
	 * Gets the reference for attribute trtsel1h.
	 * @return the trtsel1h attribute reference
	 */
	public ElementaryRangeReference getTrtsel1hReference() {
		return trtsel1h.getReference();
	}

	/**
	 * Getter for trtsel1h attribute.
	 * @return trtsel1h attribute
	 */
	public String getTrtsel1h() {
		return trtsel1h.getValue();
	}

	/**
	 * Setter for trtsel1h attribute.
	 * @param trtsel1h the new value of trtsel1h
	 */
	public void setTrtsel1h(String trtsel1h) {
		this.trtsel1h.setValue(trtsel1h);
	}
	/**
	 * Gets the reference for attribute trtsel1v.
	 * @return the trtsel1v attribute reference
	 */
	public ElementaryRangeReference getTrtsel1vReference() {
		return trtsel1v.getReference();
	}

	/**
	 * Getter for trtsel1v attribute.
	 * @return trtsel1v attribute
	 */
	public String getTrtsel1v() {
		return trtsel1v.getValue();
	}

	/**
	 * Setter for trtsel1v attribute.
	 * @param trtsel1v the new value of trtsel1v
	 */
	public void setTrtsel1v(String trtsel1v) {
		this.trtsel1v.setValue(trtsel1v);
	}
	/**
	 * Gets the reference for attribute trtsel1o.
	 * @return the trtsel1o attribute reference
	 */
	public ElementaryRangeReference getTrtsel1oReference() {
		return trtsel1o.getReference();
	}

	/**
	 * Getter for trtsel1o attribute.
	 * @return trtsel1o attribute
	 */
	public String getTrtsel1o() {
		return trtsel1o.getValue();
	}

	/**
	 * Setter for trtsel1o attribute.
	 * @param trtsel1o the new value of trtsel1o
	 */
	public void setTrtsel1o(String trtsel1o) {
		this.trtsel1o.setValue(trtsel1o);
	}
	/**
	 * Gets the reference for attribute trttyp1c.
	 * @return the trttyp1c attribute reference
	 */
	public ElementaryRangeReference getTrttyp1cReference() {
		return trttyp1c.getReference();
	}

	/**
	 * Getter for trttyp1c attribute.
	 * @return trttyp1c attribute
	 */
	public String getTrttyp1c() {
		return trttyp1c.getValue();
	}

	/**
	 * Setter for trttyp1c attribute.
	 * @param trttyp1c the new value of trttyp1c
	 */
	public void setTrttyp1c(String trttyp1c) {
		this.trttyp1c.setValue(trttyp1c);
	}
	/**
	 * Gets the reference for attribute trttyp1p.
	 * @return the trttyp1p attribute reference
	 */
	public ElementaryRangeReference getTrttyp1pReference() {
		return trttyp1p.getReference();
	}

	/**
	 * Getter for trttyp1p attribute.
	 * @return trttyp1p attribute
	 */
	public String getTrttyp1p() {
		return trttyp1p.getValue();
	}

	/**
	 * Setter for trttyp1p attribute.
	 * @param trttyp1p the new value of trttyp1p
	 */
	public void setTrttyp1p(String trttyp1p) {
		this.trttyp1p.setValue(trttyp1p);
	}
	/**
	 * Gets the reference for attribute trttyp1h.
	 * @return the trttyp1h attribute reference
	 */
	public ElementaryRangeReference getTrttyp1hReference() {
		return trttyp1h.getReference();
	}

	/**
	 * Getter for trttyp1h attribute.
	 * @return trttyp1h attribute
	 */
	public String getTrttyp1h() {
		return trttyp1h.getValue();
	}

	/**
	 * Setter for trttyp1h attribute.
	 * @param trttyp1h the new value of trttyp1h
	 */
	public void setTrttyp1h(String trttyp1h) {
		this.trttyp1h.setValue(trttyp1h);
	}
	/**
	 * Gets the reference for attribute trttyp1v.
	 * @return the trttyp1v attribute reference
	 */
	public ElementaryRangeReference getTrttyp1vReference() {
		return trttyp1v.getReference();
	}

	/**
	 * Getter for trttyp1v attribute.
	 * @return trttyp1v attribute
	 */
	public String getTrttyp1v() {
		return trttyp1v.getValue();
	}

	/**
	 * Setter for trttyp1v attribute.
	 * @param trttyp1v the new value of trttyp1v
	 */
	public void setTrttyp1v(String trttyp1v) {
		this.trttyp1v.setValue(trttyp1v);
	}
	/**
	 * Gets the reference for attribute trttyp1o.
	 * @return the trttyp1o attribute reference
	 */
	public ElementaryRangeReference getTrttyp1oReference() {
		return trttyp1o.getReference();
	}

	/**
	 * Getter for trttyp1o attribute.
	 * @return trttyp1o attribute
	 */
	public String getTrttyp1o() {
		return trttyp1o.getValue();
	}

	/**
	 * Setter for trttyp1o attribute.
	 * @param trttyp1o the new value of trttyp1o
	 */
	public void setTrttyp1o(String trttyp1o) {
		this.trttyp1o.setValue(trttyp1o);
	}
	/**
	 * Gets the reference for attribute trtypd1c.
	 * @return the trtypd1c attribute reference
	 */
	public ElementaryRangeReference getTrtypd1cReference() {
		return trtypd1c.getReference();
	}

	/**
	 * Getter for trtypd1c attribute.
	 * @return trtypd1c attribute
	 */
	public String getTrtypd1c() {
		return trtypd1c.getValue();
	}

	/**
	 * Setter for trtypd1c attribute.
	 * @param trtypd1c the new value of trtypd1c
	 */
	public void setTrtypd1c(String trtypd1c) {
		this.trtypd1c.setValue(trtypd1c);
	}
	/**
	 * Gets the reference for attribute trtypd1p.
	 * @return the trtypd1p attribute reference
	 */
	public ElementaryRangeReference getTrtypd1pReference() {
		return trtypd1p.getReference();
	}

	/**
	 * Getter for trtypd1p attribute.
	 * @return trtypd1p attribute
	 */
	public String getTrtypd1p() {
		return trtypd1p.getValue();
	}

	/**
	 * Setter for trtypd1p attribute.
	 * @param trtypd1p the new value of trtypd1p
	 */
	public void setTrtypd1p(String trtypd1p) {
		this.trtypd1p.setValue(trtypd1p);
	}
	/**
	 * Gets the reference for attribute trtypd1h.
	 * @return the trtypd1h attribute reference
	 */
	public ElementaryRangeReference getTrtypd1hReference() {
		return trtypd1h.getReference();
	}

	/**
	 * Getter for trtypd1h attribute.
	 * @return trtypd1h attribute
	 */
	public String getTrtypd1h() {
		return trtypd1h.getValue();
	}

	/**
	 * Setter for trtypd1h attribute.
	 * @param trtypd1h the new value of trtypd1h
	 */
	public void setTrtypd1h(String trtypd1h) {
		this.trtypd1h.setValue(trtypd1h);
	}
	/**
	 * Gets the reference for attribute trtypd1v.
	 * @return the trtypd1v attribute reference
	 */
	public ElementaryRangeReference getTrtypd1vReference() {
		return trtypd1v.getReference();
	}

	/**
	 * Getter for trtypd1v attribute.
	 * @return trtypd1v attribute
	 */
	public String getTrtypd1v() {
		return trtypd1v.getValue();
	}

	/**
	 * Setter for trtypd1v attribute.
	 * @param trtypd1v the new value of trtypd1v
	 */
	public void setTrtypd1v(String trtypd1v) {
		this.trtypd1v.setValue(trtypd1v);
	}
	/**
	 * Gets the reference for attribute trtypd1o.
	 * @return the trtypd1o attribute reference
	 */
	public ElementaryRangeReference getTrtypd1oReference() {
		return trtypd1o.getReference();
	}

	/**
	 * Getter for trtypd1o attribute.
	 * @return trtypd1o attribute
	 */
	public String getTrtypd1o() {
		return trtypd1o.getValue();
	}

	/**
	 * Setter for trtypd1o attribute.
	 * @param trtypd1o the new value of trtypd1o
	 */
	public void setTrtypd1o(String trtypd1o) {
		this.trtypd1o.setValue(trtypd1o);
	}
	/**
	 * Gets the reference for attribute trtsel2c.
	 * @return the trtsel2c attribute reference
	 */
	public ElementaryRangeReference getTrtsel2cReference() {
		return trtsel2c.getReference();
	}

	/**
	 * Getter for trtsel2c attribute.
	 * @return trtsel2c attribute
	 */
	public String getTrtsel2c() {
		return trtsel2c.getValue();
	}

	/**
	 * Setter for trtsel2c attribute.
	 * @param trtsel2c the new value of trtsel2c
	 */
	public void setTrtsel2c(String trtsel2c) {
		this.trtsel2c.setValue(trtsel2c);
	}
	/**
	 * Gets the reference for attribute trtsel2p.
	 * @return the trtsel2p attribute reference
	 */
	public ElementaryRangeReference getTrtsel2pReference() {
		return trtsel2p.getReference();
	}

	/**
	 * Getter for trtsel2p attribute.
	 * @return trtsel2p attribute
	 */
	public String getTrtsel2p() {
		return trtsel2p.getValue();
	}

	/**
	 * Setter for trtsel2p attribute.
	 * @param trtsel2p the new value of trtsel2p
	 */
	public void setTrtsel2p(String trtsel2p) {
		this.trtsel2p.setValue(trtsel2p);
	}
	/**
	 * Gets the reference for attribute trtsel2h.
	 * @return the trtsel2h attribute reference
	 */
	public ElementaryRangeReference getTrtsel2hReference() {
		return trtsel2h.getReference();
	}

	/**
	 * Getter for trtsel2h attribute.
	 * @return trtsel2h attribute
	 */
	public String getTrtsel2h() {
		return trtsel2h.getValue();
	}

	/**
	 * Setter for trtsel2h attribute.
	 * @param trtsel2h the new value of trtsel2h
	 */
	public void setTrtsel2h(String trtsel2h) {
		this.trtsel2h.setValue(trtsel2h);
	}
	/**
	 * Gets the reference for attribute trtsel2v.
	 * @return the trtsel2v attribute reference
	 */
	public ElementaryRangeReference getTrtsel2vReference() {
		return trtsel2v.getReference();
	}

	/**
	 * Getter for trtsel2v attribute.
	 * @return trtsel2v attribute
	 */
	public String getTrtsel2v() {
		return trtsel2v.getValue();
	}

	/**
	 * Setter for trtsel2v attribute.
	 * @param trtsel2v the new value of trtsel2v
	 */
	public void setTrtsel2v(String trtsel2v) {
		this.trtsel2v.setValue(trtsel2v);
	}
	/**
	 * Gets the reference for attribute trtsel2o.
	 * @return the trtsel2o attribute reference
	 */
	public ElementaryRangeReference getTrtsel2oReference() {
		return trtsel2o.getReference();
	}

	/**
	 * Getter for trtsel2o attribute.
	 * @return trtsel2o attribute
	 */
	public String getTrtsel2o() {
		return trtsel2o.getValue();
	}

	/**
	 * Setter for trtsel2o attribute.
	 * @param trtsel2o the new value of trtsel2o
	 */
	public void setTrtsel2o(String trtsel2o) {
		this.trtsel2o.setValue(trtsel2o);
	}
	/**
	 * Gets the reference for attribute trttyp2c.
	 * @return the trttyp2c attribute reference
	 */
	public ElementaryRangeReference getTrttyp2cReference() {
		return trttyp2c.getReference();
	}

	/**
	 * Getter for trttyp2c attribute.
	 * @return trttyp2c attribute
	 */
	public String getTrttyp2c() {
		return trttyp2c.getValue();
	}

	/**
	 * Setter for trttyp2c attribute.
	 * @param trttyp2c the new value of trttyp2c
	 */
	public void setTrttyp2c(String trttyp2c) {
		this.trttyp2c.setValue(trttyp2c);
	}
	/**
	 * Gets the reference for attribute trttyp2p.
	 * @return the trttyp2p attribute reference
	 */
	public ElementaryRangeReference getTrttyp2pReference() {
		return trttyp2p.getReference();
	}

	/**
	 * Getter for trttyp2p attribute.
	 * @return trttyp2p attribute
	 */
	public String getTrttyp2p() {
		return trttyp2p.getValue();
	}

	/**
	 * Setter for trttyp2p attribute.
	 * @param trttyp2p the new value of trttyp2p
	 */
	public void setTrttyp2p(String trttyp2p) {
		this.trttyp2p.setValue(trttyp2p);
	}
	/**
	 * Gets the reference for attribute trttyp2h.
	 * @return the trttyp2h attribute reference
	 */
	public ElementaryRangeReference getTrttyp2hReference() {
		return trttyp2h.getReference();
	}

	/**
	 * Getter for trttyp2h attribute.
	 * @return trttyp2h attribute
	 */
	public String getTrttyp2h() {
		return trttyp2h.getValue();
	}

	/**
	 * Setter for trttyp2h attribute.
	 * @param trttyp2h the new value of trttyp2h
	 */
	public void setTrttyp2h(String trttyp2h) {
		this.trttyp2h.setValue(trttyp2h);
	}
	/**
	 * Gets the reference for attribute trttyp2v.
	 * @return the trttyp2v attribute reference
	 */
	public ElementaryRangeReference getTrttyp2vReference() {
		return trttyp2v.getReference();
	}

	/**
	 * Getter for trttyp2v attribute.
	 * @return trttyp2v attribute
	 */
	public String getTrttyp2v() {
		return trttyp2v.getValue();
	}

	/**
	 * Setter for trttyp2v attribute.
	 * @param trttyp2v the new value of trttyp2v
	 */
	public void setTrttyp2v(String trttyp2v) {
		this.trttyp2v.setValue(trttyp2v);
	}
	/**
	 * Gets the reference for attribute trttyp2o.
	 * @return the trttyp2o attribute reference
	 */
	public ElementaryRangeReference getTrttyp2oReference() {
		return trttyp2o.getReference();
	}

	/**
	 * Getter for trttyp2o attribute.
	 * @return trttyp2o attribute
	 */
	public String getTrttyp2o() {
		return trttyp2o.getValue();
	}

	/**
	 * Setter for trttyp2o attribute.
	 * @param trttyp2o the new value of trttyp2o
	 */
	public void setTrttyp2o(String trttyp2o) {
		this.trttyp2o.setValue(trttyp2o);
	}
	/**
	 * Gets the reference for attribute trtypd2c.
	 * @return the trtypd2c attribute reference
	 */
	public ElementaryRangeReference getTrtypd2cReference() {
		return trtypd2c.getReference();
	}

	/**
	 * Getter for trtypd2c attribute.
	 * @return trtypd2c attribute
	 */
	public String getTrtypd2c() {
		return trtypd2c.getValue();
	}

	/**
	 * Setter for trtypd2c attribute.
	 * @param trtypd2c the new value of trtypd2c
	 */
	public void setTrtypd2c(String trtypd2c) {
		this.trtypd2c.setValue(trtypd2c);
	}
	/**
	 * Gets the reference for attribute trtypd2p.
	 * @return the trtypd2p attribute reference
	 */
	public ElementaryRangeReference getTrtypd2pReference() {
		return trtypd2p.getReference();
	}

	/**
	 * Getter for trtypd2p attribute.
	 * @return trtypd2p attribute
	 */
	public String getTrtypd2p() {
		return trtypd2p.getValue();
	}

	/**
	 * Setter for trtypd2p attribute.
	 * @param trtypd2p the new value of trtypd2p
	 */
	public void setTrtypd2p(String trtypd2p) {
		this.trtypd2p.setValue(trtypd2p);
	}
	/**
	 * Gets the reference for attribute trtypd2h.
	 * @return the trtypd2h attribute reference
	 */
	public ElementaryRangeReference getTrtypd2hReference() {
		return trtypd2h.getReference();
	}

	/**
	 * Getter for trtypd2h attribute.
	 * @return trtypd2h attribute
	 */
	public String getTrtypd2h() {
		return trtypd2h.getValue();
	}

	/**
	 * Setter for trtypd2h attribute.
	 * @param trtypd2h the new value of trtypd2h
	 */
	public void setTrtypd2h(String trtypd2h) {
		this.trtypd2h.setValue(trtypd2h);
	}
	/**
	 * Gets the reference for attribute trtypd2v.
	 * @return the trtypd2v attribute reference
	 */
	public ElementaryRangeReference getTrtypd2vReference() {
		return trtypd2v.getReference();
	}

	/**
	 * Getter for trtypd2v attribute.
	 * @return trtypd2v attribute
	 */
	public String getTrtypd2v() {
		return trtypd2v.getValue();
	}

	/**
	 * Setter for trtypd2v attribute.
	 * @param trtypd2v the new value of trtypd2v
	 */
	public void setTrtypd2v(String trtypd2v) {
		this.trtypd2v.setValue(trtypd2v);
	}
	/**
	 * Gets the reference for attribute trtypd2o.
	 * @return the trtypd2o attribute reference
	 */
	public ElementaryRangeReference getTrtypd2oReference() {
		return trtypd2o.getReference();
	}

	/**
	 * Getter for trtypd2o attribute.
	 * @return trtypd2o attribute
	 */
	public String getTrtypd2o() {
		return trtypd2o.getValue();
	}

	/**
	 * Setter for trtypd2o attribute.
	 * @param trtypd2o the new value of trtypd2o
	 */
	public void setTrtypd2o(String trtypd2o) {
		this.trtypd2o.setValue(trtypd2o);
	}
	/**
	 * Gets the reference for attribute trtsel3c.
	 * @return the trtsel3c attribute reference
	 */
	public ElementaryRangeReference getTrtsel3cReference() {
		return trtsel3c.getReference();
	}

	/**
	 * Getter for trtsel3c attribute.
	 * @return trtsel3c attribute
	 */
	public String getTrtsel3c() {
		return trtsel3c.getValue();
	}

	/**
	 * Setter for trtsel3c attribute.
	 * @param trtsel3c the new value of trtsel3c
	 */
	public void setTrtsel3c(String trtsel3c) {
		this.trtsel3c.setValue(trtsel3c);
	}
	/**
	 * Gets the reference for attribute trtsel3p.
	 * @return the trtsel3p attribute reference
	 */
	public ElementaryRangeReference getTrtsel3pReference() {
		return trtsel3p.getReference();
	}

	/**
	 * Getter for trtsel3p attribute.
	 * @return trtsel3p attribute
	 */
	public String getTrtsel3p() {
		return trtsel3p.getValue();
	}

	/**
	 * Setter for trtsel3p attribute.
	 * @param trtsel3p the new value of trtsel3p
	 */
	public void setTrtsel3p(String trtsel3p) {
		this.trtsel3p.setValue(trtsel3p);
	}
	/**
	 * Gets the reference for attribute trtsel3h.
	 * @return the trtsel3h attribute reference
	 */
	public ElementaryRangeReference getTrtsel3hReference() {
		return trtsel3h.getReference();
	}

	/**
	 * Getter for trtsel3h attribute.
	 * @return trtsel3h attribute
	 */
	public String getTrtsel3h() {
		return trtsel3h.getValue();
	}

	/**
	 * Setter for trtsel3h attribute.
	 * @param trtsel3h the new value of trtsel3h
	 */
	public void setTrtsel3h(String trtsel3h) {
		this.trtsel3h.setValue(trtsel3h);
	}
	/**
	 * Gets the reference for attribute trtsel3v.
	 * @return the trtsel3v attribute reference
	 */
	public ElementaryRangeReference getTrtsel3vReference() {
		return trtsel3v.getReference();
	}

	/**
	 * Getter for trtsel3v attribute.
	 * @return trtsel3v attribute
	 */
	public String getTrtsel3v() {
		return trtsel3v.getValue();
	}

	/**
	 * Setter for trtsel3v attribute.
	 * @param trtsel3v the new value of trtsel3v
	 */
	public void setTrtsel3v(String trtsel3v) {
		this.trtsel3v.setValue(trtsel3v);
	}
	/**
	 * Gets the reference for attribute trtsel3o.
	 * @return the trtsel3o attribute reference
	 */
	public ElementaryRangeReference getTrtsel3oReference() {
		return trtsel3o.getReference();
	}

	/**
	 * Getter for trtsel3o attribute.
	 * @return trtsel3o attribute
	 */
	public String getTrtsel3o() {
		return trtsel3o.getValue();
	}

	/**
	 * Setter for trtsel3o attribute.
	 * @param trtsel3o the new value of trtsel3o
	 */
	public void setTrtsel3o(String trtsel3o) {
		this.trtsel3o.setValue(trtsel3o);
	}
	/**
	 * Gets the reference for attribute trttyp3c.
	 * @return the trttyp3c attribute reference
	 */
	public ElementaryRangeReference getTrttyp3cReference() {
		return trttyp3c.getReference();
	}

	/**
	 * Getter for trttyp3c attribute.
	 * @return trttyp3c attribute
	 */
	public String getTrttyp3c() {
		return trttyp3c.getValue();
	}

	/**
	 * Setter for trttyp3c attribute.
	 * @param trttyp3c the new value of trttyp3c
	 */
	public void setTrttyp3c(String trttyp3c) {
		this.trttyp3c.setValue(trttyp3c);
	}
	/**
	 * Gets the reference for attribute trttyp3p.
	 * @return the trttyp3p attribute reference
	 */
	public ElementaryRangeReference getTrttyp3pReference() {
		return trttyp3p.getReference();
	}

	/**
	 * Getter for trttyp3p attribute.
	 * @return trttyp3p attribute
	 */
	public String getTrttyp3p() {
		return trttyp3p.getValue();
	}

	/**
	 * Setter for trttyp3p attribute.
	 * @param trttyp3p the new value of trttyp3p
	 */
	public void setTrttyp3p(String trttyp3p) {
		this.trttyp3p.setValue(trttyp3p);
	}
	/**
	 * Gets the reference for attribute trttyp3h.
	 * @return the trttyp3h attribute reference
	 */
	public ElementaryRangeReference getTrttyp3hReference() {
		return trttyp3h.getReference();
	}

	/**
	 * Getter for trttyp3h attribute.
	 * @return trttyp3h attribute
	 */
	public String getTrttyp3h() {
		return trttyp3h.getValue();
	}

	/**
	 * Setter for trttyp3h attribute.
	 * @param trttyp3h the new value of trttyp3h
	 */
	public void setTrttyp3h(String trttyp3h) {
		this.trttyp3h.setValue(trttyp3h);
	}
	/**
	 * Gets the reference for attribute trttyp3v.
	 * @return the trttyp3v attribute reference
	 */
	public ElementaryRangeReference getTrttyp3vReference() {
		return trttyp3v.getReference();
	}

	/**
	 * Getter for trttyp3v attribute.
	 * @return trttyp3v attribute
	 */
	public String getTrttyp3v() {
		return trttyp3v.getValue();
	}

	/**
	 * Setter for trttyp3v attribute.
	 * @param trttyp3v the new value of trttyp3v
	 */
	public void setTrttyp3v(String trttyp3v) {
		this.trttyp3v.setValue(trttyp3v);
	}
	/**
	 * Gets the reference for attribute trttyp3o.
	 * @return the trttyp3o attribute reference
	 */
	public ElementaryRangeReference getTrttyp3oReference() {
		return trttyp3o.getReference();
	}

	/**
	 * Getter for trttyp3o attribute.
	 * @return trttyp3o attribute
	 */
	public String getTrttyp3o() {
		return trttyp3o.getValue();
	}

	/**
	 * Setter for trttyp3o attribute.
	 * @param trttyp3o the new value of trttyp3o
	 */
	public void setTrttyp3o(String trttyp3o) {
		this.trttyp3o.setValue(trttyp3o);
	}
	/**
	 * Gets the reference for attribute trtypd3c.
	 * @return the trtypd3c attribute reference
	 */
	public ElementaryRangeReference getTrtypd3cReference() {
		return trtypd3c.getReference();
	}

	/**
	 * Getter for trtypd3c attribute.
	 * @return trtypd3c attribute
	 */
	public String getTrtypd3c() {
		return trtypd3c.getValue();
	}

	/**
	 * Setter for trtypd3c attribute.
	 * @param trtypd3c the new value of trtypd3c
	 */
	public void setTrtypd3c(String trtypd3c) {
		this.trtypd3c.setValue(trtypd3c);
	}
	/**
	 * Gets the reference for attribute trtypd3p.
	 * @return the trtypd3p attribute reference
	 */
	public ElementaryRangeReference getTrtypd3pReference() {
		return trtypd3p.getReference();
	}

	/**
	 * Getter for trtypd3p attribute.
	 * @return trtypd3p attribute
	 */
	public String getTrtypd3p() {
		return trtypd3p.getValue();
	}

	/**
	 * Setter for trtypd3p attribute.
	 * @param trtypd3p the new value of trtypd3p
	 */
	public void setTrtypd3p(String trtypd3p) {
		this.trtypd3p.setValue(trtypd3p);
	}
	/**
	 * Gets the reference for attribute trtypd3h.
	 * @return the trtypd3h attribute reference
	 */
	public ElementaryRangeReference getTrtypd3hReference() {
		return trtypd3h.getReference();
	}

	/**
	 * Getter for trtypd3h attribute.
	 * @return trtypd3h attribute
	 */
	public String getTrtypd3h() {
		return trtypd3h.getValue();
	}

	/**
	 * Setter for trtypd3h attribute.
	 * @param trtypd3h the new value of trtypd3h
	 */
	public void setTrtypd3h(String trtypd3h) {
		this.trtypd3h.setValue(trtypd3h);
	}
	/**
	 * Gets the reference for attribute trtypd3v.
	 * @return the trtypd3v attribute reference
	 */
	public ElementaryRangeReference getTrtypd3vReference() {
		return trtypd3v.getReference();
	}

	/**
	 * Getter for trtypd3v attribute.
	 * @return trtypd3v attribute
	 */
	public String getTrtypd3v() {
		return trtypd3v.getValue();
	}

	/**
	 * Setter for trtypd3v attribute.
	 * @param trtypd3v the new value of trtypd3v
	 */
	public void setTrtypd3v(String trtypd3v) {
		this.trtypd3v.setValue(trtypd3v);
	}
	/**
	 * Gets the reference for attribute trtypd3o.
	 * @return the trtypd3o attribute reference
	 */
	public ElementaryRangeReference getTrtypd3oReference() {
		return trtypd3o.getReference();
	}

	/**
	 * Getter for trtypd3o attribute.
	 * @return trtypd3o attribute
	 */
	public String getTrtypd3o() {
		return trtypd3o.getValue();
	}

	/**
	 * Setter for trtypd3o attribute.
	 * @param trtypd3o the new value of trtypd3o
	 */
	public void setTrtypd3o(String trtypd3o) {
		this.trtypd3o.setValue(trtypd3o);
	}
	/**
	 * Gets the reference for attribute trtsel4c.
	 * @return the trtsel4c attribute reference
	 */
	public ElementaryRangeReference getTrtsel4cReference() {
		return trtsel4c.getReference();
	}

	/**
	 * Getter for trtsel4c attribute.
	 * @return trtsel4c attribute
	 */
	public String getTrtsel4c() {
		return trtsel4c.getValue();
	}

	/**
	 * Setter for trtsel4c attribute.
	 * @param trtsel4c the new value of trtsel4c
	 */
	public void setTrtsel4c(String trtsel4c) {
		this.trtsel4c.setValue(trtsel4c);
	}
	/**
	 * Gets the reference for attribute trtsel4p.
	 * @return the trtsel4p attribute reference
	 */
	public ElementaryRangeReference getTrtsel4pReference() {
		return trtsel4p.getReference();
	}

	/**
	 * Getter for trtsel4p attribute.
	 * @return trtsel4p attribute
	 */
	public String getTrtsel4p() {
		return trtsel4p.getValue();
	}

	/**
	 * Setter for trtsel4p attribute.
	 * @param trtsel4p the new value of trtsel4p
	 */
	public void setTrtsel4p(String trtsel4p) {
		this.trtsel4p.setValue(trtsel4p);
	}
	/**
	 * Gets the reference for attribute trtsel4h.
	 * @return the trtsel4h attribute reference
	 */
	public ElementaryRangeReference getTrtsel4hReference() {
		return trtsel4h.getReference();
	}

	/**
	 * Getter for trtsel4h attribute.
	 * @return trtsel4h attribute
	 */
	public String getTrtsel4h() {
		return trtsel4h.getValue();
	}

	/**
	 * Setter for trtsel4h attribute.
	 * @param trtsel4h the new value of trtsel4h
	 */
	public void setTrtsel4h(String trtsel4h) {
		this.trtsel4h.setValue(trtsel4h);
	}
	/**
	 * Gets the reference for attribute trtsel4v.
	 * @return the trtsel4v attribute reference
	 */
	public ElementaryRangeReference getTrtsel4vReference() {
		return trtsel4v.getReference();
	}

	/**
	 * Getter for trtsel4v attribute.
	 * @return trtsel4v attribute
	 */
	public String getTrtsel4v() {
		return trtsel4v.getValue();
	}

	/**
	 * Setter for trtsel4v attribute.
	 * @param trtsel4v the new value of trtsel4v
	 */
	public void setTrtsel4v(String trtsel4v) {
		this.trtsel4v.setValue(trtsel4v);
	}
	/**
	 * Gets the reference for attribute trtsel4o.
	 * @return the trtsel4o attribute reference
	 */
	public ElementaryRangeReference getTrtsel4oReference() {
		return trtsel4o.getReference();
	}

	/**
	 * Getter for trtsel4o attribute.
	 * @return trtsel4o attribute
	 */
	public String getTrtsel4o() {
		return trtsel4o.getValue();
	}

	/**
	 * Setter for trtsel4o attribute.
	 * @param trtsel4o the new value of trtsel4o
	 */
	public void setTrtsel4o(String trtsel4o) {
		this.trtsel4o.setValue(trtsel4o);
	}
	/**
	 * Gets the reference for attribute trttyp4c.
	 * @return the trttyp4c attribute reference
	 */
	public ElementaryRangeReference getTrttyp4cReference() {
		return trttyp4c.getReference();
	}

	/**
	 * Getter for trttyp4c attribute.
	 * @return trttyp4c attribute
	 */
	public String getTrttyp4c() {
		return trttyp4c.getValue();
	}

	/**
	 * Setter for trttyp4c attribute.
	 * @param trttyp4c the new value of trttyp4c
	 */
	public void setTrttyp4c(String trttyp4c) {
		this.trttyp4c.setValue(trttyp4c);
	}
	/**
	 * Gets the reference for attribute trttyp4p.
	 * @return the trttyp4p attribute reference
	 */
	public ElementaryRangeReference getTrttyp4pReference() {
		return trttyp4p.getReference();
	}

	/**
	 * Getter for trttyp4p attribute.
	 * @return trttyp4p attribute
	 */
	public String getTrttyp4p() {
		return trttyp4p.getValue();
	}

	/**
	 * Setter for trttyp4p attribute.
	 * @param trttyp4p the new value of trttyp4p
	 */
	public void setTrttyp4p(String trttyp4p) {
		this.trttyp4p.setValue(trttyp4p);
	}
	/**
	 * Gets the reference for attribute trttyp4h.
	 * @return the trttyp4h attribute reference
	 */
	public ElementaryRangeReference getTrttyp4hReference() {
		return trttyp4h.getReference();
	}

	/**
	 * Getter for trttyp4h attribute.
	 * @return trttyp4h attribute
	 */
	public String getTrttyp4h() {
		return trttyp4h.getValue();
	}

	/**
	 * Setter for trttyp4h attribute.
	 * @param trttyp4h the new value of trttyp4h
	 */
	public void setTrttyp4h(String trttyp4h) {
		this.trttyp4h.setValue(trttyp4h);
	}
	/**
	 * Gets the reference for attribute trttyp4v.
	 * @return the trttyp4v attribute reference
	 */
	public ElementaryRangeReference getTrttyp4vReference() {
		return trttyp4v.getReference();
	}

	/**
	 * Getter for trttyp4v attribute.
	 * @return trttyp4v attribute
	 */
	public String getTrttyp4v() {
		return trttyp4v.getValue();
	}

	/**
	 * Setter for trttyp4v attribute.
	 * @param trttyp4v the new value of trttyp4v
	 */
	public void setTrttyp4v(String trttyp4v) {
		this.trttyp4v.setValue(trttyp4v);
	}
	/**
	 * Gets the reference for attribute trttyp4o.
	 * @return the trttyp4o attribute reference
	 */
	public ElementaryRangeReference getTrttyp4oReference() {
		return trttyp4o.getReference();
	}

	/**
	 * Getter for trttyp4o attribute.
	 * @return trttyp4o attribute
	 */
	public String getTrttyp4o() {
		return trttyp4o.getValue();
	}

	/**
	 * Setter for trttyp4o attribute.
	 * @param trttyp4o the new value of trttyp4o
	 */
	public void setTrttyp4o(String trttyp4o) {
		this.trttyp4o.setValue(trttyp4o);
	}
	/**
	 * Gets the reference for attribute trtypd4c.
	 * @return the trtypd4c attribute reference
	 */
	public ElementaryRangeReference getTrtypd4cReference() {
		return trtypd4c.getReference();
	}

	/**
	 * Getter for trtypd4c attribute.
	 * @return trtypd4c attribute
	 */
	public String getTrtypd4c() {
		return trtypd4c.getValue();
	}

	/**
	 * Setter for trtypd4c attribute.
	 * @param trtypd4c the new value of trtypd4c
	 */
	public void setTrtypd4c(String trtypd4c) {
		this.trtypd4c.setValue(trtypd4c);
	}
	/**
	 * Gets the reference for attribute trtypd4p.
	 * @return the trtypd4p attribute reference
	 */
	public ElementaryRangeReference getTrtypd4pReference() {
		return trtypd4p.getReference();
	}

	/**
	 * Getter for trtypd4p attribute.
	 * @return trtypd4p attribute
	 */
	public String getTrtypd4p() {
		return trtypd4p.getValue();
	}

	/**
	 * Setter for trtypd4p attribute.
	 * @param trtypd4p the new value of trtypd4p
	 */
	public void setTrtypd4p(String trtypd4p) {
		this.trtypd4p.setValue(trtypd4p);
	}
	/**
	 * Gets the reference for attribute trtypd4h.
	 * @return the trtypd4h attribute reference
	 */
	public ElementaryRangeReference getTrtypd4hReference() {
		return trtypd4h.getReference();
	}

	/**
	 * Getter for trtypd4h attribute.
	 * @return trtypd4h attribute
	 */
	public String getTrtypd4h() {
		return trtypd4h.getValue();
	}

	/**
	 * Setter for trtypd4h attribute.
	 * @param trtypd4h the new value of trtypd4h
	 */
	public void setTrtypd4h(String trtypd4h) {
		this.trtypd4h.setValue(trtypd4h);
	}
	/**
	 * Gets the reference for attribute trtypd4v.
	 * @return the trtypd4v attribute reference
	 */
	public ElementaryRangeReference getTrtypd4vReference() {
		return trtypd4v.getReference();
	}

	/**
	 * Getter for trtypd4v attribute.
	 * @return trtypd4v attribute
	 */
	public String getTrtypd4v() {
		return trtypd4v.getValue();
	}

	/**
	 * Setter for trtypd4v attribute.
	 * @param trtypd4v the new value of trtypd4v
	 */
	public void setTrtypd4v(String trtypd4v) {
		this.trtypd4v.setValue(trtypd4v);
	}
	/**
	 * Gets the reference for attribute trtypd4o.
	 * @return the trtypd4o attribute reference
	 */
	public ElementaryRangeReference getTrtypd4oReference() {
		return trtypd4o.getReference();
	}

	/**
	 * Getter for trtypd4o attribute.
	 * @return trtypd4o attribute
	 */
	public String getTrtypd4o() {
		return trtypd4o.getValue();
	}

	/**
	 * Setter for trtypd4o attribute.
	 * @param trtypd4o the new value of trtypd4o
	 */
	public void setTrtypd4o(String trtypd4o) {
		this.trtypd4o.setValue(trtypd4o);
	}
	/**
	 * Gets the reference for attribute trtsel5c.
	 * @return the trtsel5c attribute reference
	 */
	public ElementaryRangeReference getTrtsel5cReference() {
		return trtsel5c.getReference();
	}

	/**
	 * Getter for trtsel5c attribute.
	 * @return trtsel5c attribute
	 */
	public String getTrtsel5c() {
		return trtsel5c.getValue();
	}

	/**
	 * Setter for trtsel5c attribute.
	 * @param trtsel5c the new value of trtsel5c
	 */
	public void setTrtsel5c(String trtsel5c) {
		this.trtsel5c.setValue(trtsel5c);
	}
	/**
	 * Gets the reference for attribute trtsel5p.
	 * @return the trtsel5p attribute reference
	 */
	public ElementaryRangeReference getTrtsel5pReference() {
		return trtsel5p.getReference();
	}

	/**
	 * Getter for trtsel5p attribute.
	 * @return trtsel5p attribute
	 */
	public String getTrtsel5p() {
		return trtsel5p.getValue();
	}

	/**
	 * Setter for trtsel5p attribute.
	 * @param trtsel5p the new value of trtsel5p
	 */
	public void setTrtsel5p(String trtsel5p) {
		this.trtsel5p.setValue(trtsel5p);
	}
	/**
	 * Gets the reference for attribute trtsel5h.
	 * @return the trtsel5h attribute reference
	 */
	public ElementaryRangeReference getTrtsel5hReference() {
		return trtsel5h.getReference();
	}

	/**
	 * Getter for trtsel5h attribute.
	 * @return trtsel5h attribute
	 */
	public String getTrtsel5h() {
		return trtsel5h.getValue();
	}

	/**
	 * Setter for trtsel5h attribute.
	 * @param trtsel5h the new value of trtsel5h
	 */
	public void setTrtsel5h(String trtsel5h) {
		this.trtsel5h.setValue(trtsel5h);
	}
	/**
	 * Gets the reference for attribute trtsel5v.
	 * @return the trtsel5v attribute reference
	 */
	public ElementaryRangeReference getTrtsel5vReference() {
		return trtsel5v.getReference();
	}

	/**
	 * Getter for trtsel5v attribute.
	 * @return trtsel5v attribute
	 */
	public String getTrtsel5v() {
		return trtsel5v.getValue();
	}

	/**
	 * Setter for trtsel5v attribute.
	 * @param trtsel5v the new value of trtsel5v
	 */
	public void setTrtsel5v(String trtsel5v) {
		this.trtsel5v.setValue(trtsel5v);
	}
	/**
	 * Gets the reference for attribute trtsel5o.
	 * @return the trtsel5o attribute reference
	 */
	public ElementaryRangeReference getTrtsel5oReference() {
		return trtsel5o.getReference();
	}

	/**
	 * Getter for trtsel5o attribute.
	 * @return trtsel5o attribute
	 */
	public String getTrtsel5o() {
		return trtsel5o.getValue();
	}

	/**
	 * Setter for trtsel5o attribute.
	 * @param trtsel5o the new value of trtsel5o
	 */
	public void setTrtsel5o(String trtsel5o) {
		this.trtsel5o.setValue(trtsel5o);
	}
	/**
	 * Gets the reference for attribute trttyp5c.
	 * @return the trttyp5c attribute reference
	 */
	public ElementaryRangeReference getTrttyp5cReference() {
		return trttyp5c.getReference();
	}

	/**
	 * Getter for trttyp5c attribute.
	 * @return trttyp5c attribute
	 */
	public String getTrttyp5c() {
		return trttyp5c.getValue();
	}

	/**
	 * Setter for trttyp5c attribute.
	 * @param trttyp5c the new value of trttyp5c
	 */
	public void setTrttyp5c(String trttyp5c) {
		this.trttyp5c.setValue(trttyp5c);
	}
	/**
	 * Gets the reference for attribute trttyp5p.
	 * @return the trttyp5p attribute reference
	 */
	public ElementaryRangeReference getTrttyp5pReference() {
		return trttyp5p.getReference();
	}

	/**
	 * Getter for trttyp5p attribute.
	 * @return trttyp5p attribute
	 */
	public String getTrttyp5p() {
		return trttyp5p.getValue();
	}

	/**
	 * Setter for trttyp5p attribute.
	 * @param trttyp5p the new value of trttyp5p
	 */
	public void setTrttyp5p(String trttyp5p) {
		this.trttyp5p.setValue(trttyp5p);
	}
	/**
	 * Gets the reference for attribute trttyp5h.
	 * @return the trttyp5h attribute reference
	 */
	public ElementaryRangeReference getTrttyp5hReference() {
		return trttyp5h.getReference();
	}

	/**
	 * Getter for trttyp5h attribute.
	 * @return trttyp5h attribute
	 */
	public String getTrttyp5h() {
		return trttyp5h.getValue();
	}

	/**
	 * Setter for trttyp5h attribute.
	 * @param trttyp5h the new value of trttyp5h
	 */
	public void setTrttyp5h(String trttyp5h) {
		this.trttyp5h.setValue(trttyp5h);
	}
	/**
	 * Gets the reference for attribute trttyp5v.
	 * @return the trttyp5v attribute reference
	 */
	public ElementaryRangeReference getTrttyp5vReference() {
		return trttyp5v.getReference();
	}

	/**
	 * Getter for trttyp5v attribute.
	 * @return trttyp5v attribute
	 */
	public String getTrttyp5v() {
		return trttyp5v.getValue();
	}

	/**
	 * Setter for trttyp5v attribute.
	 * @param trttyp5v the new value of trttyp5v
	 */
	public void setTrttyp5v(String trttyp5v) {
		this.trttyp5v.setValue(trttyp5v);
	}
	/**
	 * Gets the reference for attribute trttyp5o.
	 * @return the trttyp5o attribute reference
	 */
	public ElementaryRangeReference getTrttyp5oReference() {
		return trttyp5o.getReference();
	}

	/**
	 * Getter for trttyp5o attribute.
	 * @return trttyp5o attribute
	 */
	public String getTrttyp5o() {
		return trttyp5o.getValue();
	}

	/**
	 * Setter for trttyp5o attribute.
	 * @param trttyp5o the new value of trttyp5o
	 */
	public void setTrttyp5o(String trttyp5o) {
		this.trttyp5o.setValue(trttyp5o);
	}
	/**
	 * Gets the reference for attribute trtypd5c.
	 * @return the trtypd5c attribute reference
	 */
	public ElementaryRangeReference getTrtypd5cReference() {
		return trtypd5c.getReference();
	}

	/**
	 * Getter for trtypd5c attribute.
	 * @return trtypd5c attribute
	 */
	public String getTrtypd5c() {
		return trtypd5c.getValue();
	}

	/**
	 * Setter for trtypd5c attribute.
	 * @param trtypd5c the new value of trtypd5c
	 */
	public void setTrtypd5c(String trtypd5c) {
		this.trtypd5c.setValue(trtypd5c);
	}
	/**
	 * Gets the reference for attribute trtypd5p.
	 * @return the trtypd5p attribute reference
	 */
	public ElementaryRangeReference getTrtypd5pReference() {
		return trtypd5p.getReference();
	}

	/**
	 * Getter for trtypd5p attribute.
	 * @return trtypd5p attribute
	 */
	public String getTrtypd5p() {
		return trtypd5p.getValue();
	}

	/**
	 * Setter for trtypd5p attribute.
	 * @param trtypd5p the new value of trtypd5p
	 */
	public void setTrtypd5p(String trtypd5p) {
		this.trtypd5p.setValue(trtypd5p);
	}
	/**
	 * Gets the reference for attribute trtypd5h.
	 * @return the trtypd5h attribute reference
	 */
	public ElementaryRangeReference getTrtypd5hReference() {
		return trtypd5h.getReference();
	}

	/**
	 * Getter for trtypd5h attribute.
	 * @return trtypd5h attribute
	 */
	public String getTrtypd5h() {
		return trtypd5h.getValue();
	}

	/**
	 * Setter for trtypd5h attribute.
	 * @param trtypd5h the new value of trtypd5h
	 */
	public void setTrtypd5h(String trtypd5h) {
		this.trtypd5h.setValue(trtypd5h);
	}
	/**
	 * Gets the reference for attribute trtypd5v.
	 * @return the trtypd5v attribute reference
	 */
	public ElementaryRangeReference getTrtypd5vReference() {
		return trtypd5v.getReference();
	}

	/**
	 * Getter for trtypd5v attribute.
	 * @return trtypd5v attribute
	 */
	public String getTrtypd5v() {
		return trtypd5v.getValue();
	}

	/**
	 * Setter for trtypd5v attribute.
	 * @param trtypd5v the new value of trtypd5v
	 */
	public void setTrtypd5v(String trtypd5v) {
		this.trtypd5v.setValue(trtypd5v);
	}
	/**
	 * Gets the reference for attribute trtypd5o.
	 * @return the trtypd5o attribute reference
	 */
	public ElementaryRangeReference getTrtypd5oReference() {
		return trtypd5o.getReference();
	}

	/**
	 * Getter for trtypd5o attribute.
	 * @return trtypd5o attribute
	 */
	public String getTrtypd5o() {
		return trtypd5o.getValue();
	}

	/**
	 * Setter for trtypd5o attribute.
	 * @param trtypd5o the new value of trtypd5o
	 */
	public void setTrtypd5o(String trtypd5o) {
		this.trtypd5o.setValue(trtypd5o);
	}
	/**
	 * Gets the reference for attribute trtsel6c.
	 * @return the trtsel6c attribute reference
	 */
	public ElementaryRangeReference getTrtsel6cReference() {
		return trtsel6c.getReference();
	}

	/**
	 * Getter for trtsel6c attribute.
	 * @return trtsel6c attribute
	 */
	public String getTrtsel6c() {
		return trtsel6c.getValue();
	}

	/**
	 * Setter for trtsel6c attribute.
	 * @param trtsel6c the new value of trtsel6c
	 */
	public void setTrtsel6c(String trtsel6c) {
		this.trtsel6c.setValue(trtsel6c);
	}
	/**
	 * Gets the reference for attribute trtsel6p.
	 * @return the trtsel6p attribute reference
	 */
	public ElementaryRangeReference getTrtsel6pReference() {
		return trtsel6p.getReference();
	}

	/**
	 * Getter for trtsel6p attribute.
	 * @return trtsel6p attribute
	 */
	public String getTrtsel6p() {
		return trtsel6p.getValue();
	}

	/**
	 * Setter for trtsel6p attribute.
	 * @param trtsel6p the new value of trtsel6p
	 */
	public void setTrtsel6p(String trtsel6p) {
		this.trtsel6p.setValue(trtsel6p);
	}
	/**
	 * Gets the reference for attribute trtsel6h.
	 * @return the trtsel6h attribute reference
	 */
	public ElementaryRangeReference getTrtsel6hReference() {
		return trtsel6h.getReference();
	}

	/**
	 * Getter for trtsel6h attribute.
	 * @return trtsel6h attribute
	 */
	public String getTrtsel6h() {
		return trtsel6h.getValue();
	}

	/**
	 * Setter for trtsel6h attribute.
	 * @param trtsel6h the new value of trtsel6h
	 */
	public void setTrtsel6h(String trtsel6h) {
		this.trtsel6h.setValue(trtsel6h);
	}
	/**
	 * Gets the reference for attribute trtsel6v.
	 * @return the trtsel6v attribute reference
	 */
	public ElementaryRangeReference getTrtsel6vReference() {
		return trtsel6v.getReference();
	}

	/**
	 * Getter for trtsel6v attribute.
	 * @return trtsel6v attribute
	 */
	public String getTrtsel6v() {
		return trtsel6v.getValue();
	}

	/**
	 * Setter for trtsel6v attribute.
	 * @param trtsel6v the new value of trtsel6v
	 */
	public void setTrtsel6v(String trtsel6v) {
		this.trtsel6v.setValue(trtsel6v);
	}
	/**
	 * Gets the reference for attribute trtsel6o.
	 * @return the trtsel6o attribute reference
	 */
	public ElementaryRangeReference getTrtsel6oReference() {
		return trtsel6o.getReference();
	}

	/**
	 * Getter for trtsel6o attribute.
	 * @return trtsel6o attribute
	 */
	public String getTrtsel6o() {
		return trtsel6o.getValue();
	}

	/**
	 * Setter for trtsel6o attribute.
	 * @param trtsel6o the new value of trtsel6o
	 */
	public void setTrtsel6o(String trtsel6o) {
		this.trtsel6o.setValue(trtsel6o);
	}
	/**
	 * Gets the reference for attribute trttyp6c.
	 * @return the trttyp6c attribute reference
	 */
	public ElementaryRangeReference getTrttyp6cReference() {
		return trttyp6c.getReference();
	}

	/**
	 * Getter for trttyp6c attribute.
	 * @return trttyp6c attribute
	 */
	public String getTrttyp6c() {
		return trttyp6c.getValue();
	}

	/**
	 * Setter for trttyp6c attribute.
	 * @param trttyp6c the new value of trttyp6c
	 */
	public void setTrttyp6c(String trttyp6c) {
		this.trttyp6c.setValue(trttyp6c);
	}
	/**
	 * Gets the reference for attribute trttyp6p.
	 * @return the trttyp6p attribute reference
	 */
	public ElementaryRangeReference getTrttyp6pReference() {
		return trttyp6p.getReference();
	}

	/**
	 * Getter for trttyp6p attribute.
	 * @return trttyp6p attribute
	 */
	public String getTrttyp6p() {
		return trttyp6p.getValue();
	}

	/**
	 * Setter for trttyp6p attribute.
	 * @param trttyp6p the new value of trttyp6p
	 */
	public void setTrttyp6p(String trttyp6p) {
		this.trttyp6p.setValue(trttyp6p);
	}
	/**
	 * Gets the reference for attribute trttyp6h.
	 * @return the trttyp6h attribute reference
	 */
	public ElementaryRangeReference getTrttyp6hReference() {
		return trttyp6h.getReference();
	}

	/**
	 * Getter for trttyp6h attribute.
	 * @return trttyp6h attribute
	 */
	public String getTrttyp6h() {
		return trttyp6h.getValue();
	}

	/**
	 * Setter for trttyp6h attribute.
	 * @param trttyp6h the new value of trttyp6h
	 */
	public void setTrttyp6h(String trttyp6h) {
		this.trttyp6h.setValue(trttyp6h);
	}
	/**
	 * Gets the reference for attribute trttyp6v.
	 * @return the trttyp6v attribute reference
	 */
	public ElementaryRangeReference getTrttyp6vReference() {
		return trttyp6v.getReference();
	}

	/**
	 * Getter for trttyp6v attribute.
	 * @return trttyp6v attribute
	 */
	public String getTrttyp6v() {
		return trttyp6v.getValue();
	}

	/**
	 * Setter for trttyp6v attribute.
	 * @param trttyp6v the new value of trttyp6v
	 */
	public void setTrttyp6v(String trttyp6v) {
		this.trttyp6v.setValue(trttyp6v);
	}
	/**
	 * Gets the reference for attribute trttyp6o.
	 * @return the trttyp6o attribute reference
	 */
	public ElementaryRangeReference getTrttyp6oReference() {
		return trttyp6o.getReference();
	}

	/**
	 * Getter for trttyp6o attribute.
	 * @return trttyp6o attribute
	 */
	public String getTrttyp6o() {
		return trttyp6o.getValue();
	}

	/**
	 * Setter for trttyp6o attribute.
	 * @param trttyp6o the new value of trttyp6o
	 */
	public void setTrttyp6o(String trttyp6o) {
		this.trttyp6o.setValue(trttyp6o);
	}
	/**
	 * Gets the reference for attribute trtypd6c.
	 * @return the trtypd6c attribute reference
	 */
	public ElementaryRangeReference getTrtypd6cReference() {
		return trtypd6c.getReference();
	}

	/**
	 * Getter for trtypd6c attribute.
	 * @return trtypd6c attribute
	 */
	public String getTrtypd6c() {
		return trtypd6c.getValue();
	}

	/**
	 * Setter for trtypd6c attribute.
	 * @param trtypd6c the new value of trtypd6c
	 */
	public void setTrtypd6c(String trtypd6c) {
		this.trtypd6c.setValue(trtypd6c);
	}
	/**
	 * Gets the reference for attribute trtypd6p.
	 * @return the trtypd6p attribute reference
	 */
	public ElementaryRangeReference getTrtypd6pReference() {
		return trtypd6p.getReference();
	}

	/**
	 * Getter for trtypd6p attribute.
	 * @return trtypd6p attribute
	 */
	public String getTrtypd6p() {
		return trtypd6p.getValue();
	}

	/**
	 * Setter for trtypd6p attribute.
	 * @param trtypd6p the new value of trtypd6p
	 */
	public void setTrtypd6p(String trtypd6p) {
		this.trtypd6p.setValue(trtypd6p);
	}
	/**
	 * Gets the reference for attribute trtypd6h.
	 * @return the trtypd6h attribute reference
	 */
	public ElementaryRangeReference getTrtypd6hReference() {
		return trtypd6h.getReference();
	}

	/**
	 * Getter for trtypd6h attribute.
	 * @return trtypd6h attribute
	 */
	public String getTrtypd6h() {
		return trtypd6h.getValue();
	}

	/**
	 * Setter for trtypd6h attribute.
	 * @param trtypd6h the new value of trtypd6h
	 */
	public void setTrtypd6h(String trtypd6h) {
		this.trtypd6h.setValue(trtypd6h);
	}
	/**
	 * Gets the reference for attribute trtypd6v.
	 * @return the trtypd6v attribute reference
	 */
	public ElementaryRangeReference getTrtypd6vReference() {
		return trtypd6v.getReference();
	}

	/**
	 * Getter for trtypd6v attribute.
	 * @return trtypd6v attribute
	 */
	public String getTrtypd6v() {
		return trtypd6v.getValue();
	}

	/**
	 * Setter for trtypd6v attribute.
	 * @param trtypd6v the new value of trtypd6v
	 */
	public void setTrtypd6v(String trtypd6v) {
		this.trtypd6v.setValue(trtypd6v);
	}
	/**
	 * Gets the reference for attribute trtypd6o.
	 * @return the trtypd6o attribute reference
	 */
	public ElementaryRangeReference getTrtypd6oReference() {
		return trtypd6o.getReference();
	}

	/**
	 * Getter for trtypd6o attribute.
	 * @return trtypd6o attribute
	 */
	public String getTrtypd6o() {
		return trtypd6o.getValue();
	}

	/**
	 * Setter for trtypd6o attribute.
	 * @param trtypd6o the new value of trtypd6o
	 */
	public void setTrtypd6o(String trtypd6o) {
		this.trtypd6o.setValue(trtypd6o);
	}
	/**
	 * Gets the reference for attribute trtsel7c.
	 * @return the trtsel7c attribute reference
	 */
	public ElementaryRangeReference getTrtsel7cReference() {
		return trtsel7c.getReference();
	}

	/**
	 * Getter for trtsel7c attribute.
	 * @return trtsel7c attribute
	 */
	public String getTrtsel7c() {
		return trtsel7c.getValue();
	}

	/**
	 * Setter for trtsel7c attribute.
	 * @param trtsel7c the new value of trtsel7c
	 */
	public void setTrtsel7c(String trtsel7c) {
		this.trtsel7c.setValue(trtsel7c);
	}
	/**
	 * Gets the reference for attribute trtsel7p.
	 * @return the trtsel7p attribute reference
	 */
	public ElementaryRangeReference getTrtsel7pReference() {
		return trtsel7p.getReference();
	}

	/**
	 * Getter for trtsel7p attribute.
	 * @return trtsel7p attribute
	 */
	public String getTrtsel7p() {
		return trtsel7p.getValue();
	}

	/**
	 * Setter for trtsel7p attribute.
	 * @param trtsel7p the new value of trtsel7p
	 */
	public void setTrtsel7p(String trtsel7p) {
		this.trtsel7p.setValue(trtsel7p);
	}
	/**
	 * Gets the reference for attribute trtsel7h.
	 * @return the trtsel7h attribute reference
	 */
	public ElementaryRangeReference getTrtsel7hReference() {
		return trtsel7h.getReference();
	}

	/**
	 * Getter for trtsel7h attribute.
	 * @return trtsel7h attribute
	 */
	public String getTrtsel7h() {
		return trtsel7h.getValue();
	}

	/**
	 * Setter for trtsel7h attribute.
	 * @param trtsel7h the new value of trtsel7h
	 */
	public void setTrtsel7h(String trtsel7h) {
		this.trtsel7h.setValue(trtsel7h);
	}
	/**
	 * Gets the reference for attribute trtsel7v.
	 * @return the trtsel7v attribute reference
	 */
	public ElementaryRangeReference getTrtsel7vReference() {
		return trtsel7v.getReference();
	}

	/**
	 * Getter for trtsel7v attribute.
	 * @return trtsel7v attribute
	 */
	public String getTrtsel7v() {
		return trtsel7v.getValue();
	}

	/**
	 * Setter for trtsel7v attribute.
	 * @param trtsel7v the new value of trtsel7v
	 */
	public void setTrtsel7v(String trtsel7v) {
		this.trtsel7v.setValue(trtsel7v);
	}
	/**
	 * Gets the reference for attribute trtsel7o.
	 * @return the trtsel7o attribute reference
	 */
	public ElementaryRangeReference getTrtsel7oReference() {
		return trtsel7o.getReference();
	}

	/**
	 * Getter for trtsel7o attribute.
	 * @return trtsel7o attribute
	 */
	public String getTrtsel7o() {
		return trtsel7o.getValue();
	}

	/**
	 * Setter for trtsel7o attribute.
	 * @param trtsel7o the new value of trtsel7o
	 */
	public void setTrtsel7o(String trtsel7o) {
		this.trtsel7o.setValue(trtsel7o);
	}
	/**
	 * Gets the reference for attribute trttyp7c.
	 * @return the trttyp7c attribute reference
	 */
	public ElementaryRangeReference getTrttyp7cReference() {
		return trttyp7c.getReference();
	}

	/**
	 * Getter for trttyp7c attribute.
	 * @return trttyp7c attribute
	 */
	public String getTrttyp7c() {
		return trttyp7c.getValue();
	}

	/**
	 * Setter for trttyp7c attribute.
	 * @param trttyp7c the new value of trttyp7c
	 */
	public void setTrttyp7c(String trttyp7c) {
		this.trttyp7c.setValue(trttyp7c);
	}
	/**
	 * Gets the reference for attribute trttyp7p.
	 * @return the trttyp7p attribute reference
	 */
	public ElementaryRangeReference getTrttyp7pReference() {
		return trttyp7p.getReference();
	}

	/**
	 * Getter for trttyp7p attribute.
	 * @return trttyp7p attribute
	 */
	public String getTrttyp7p() {
		return trttyp7p.getValue();
	}

	/**
	 * Setter for trttyp7p attribute.
	 * @param trttyp7p the new value of trttyp7p
	 */
	public void setTrttyp7p(String trttyp7p) {
		this.trttyp7p.setValue(trttyp7p);
	}
	/**
	 * Gets the reference for attribute trttyp7h.
	 * @return the trttyp7h attribute reference
	 */
	public ElementaryRangeReference getTrttyp7hReference() {
		return trttyp7h.getReference();
	}

	/**
	 * Getter for trttyp7h attribute.
	 * @return trttyp7h attribute
	 */
	public String getTrttyp7h() {
		return trttyp7h.getValue();
	}

	/**
	 * Setter for trttyp7h attribute.
	 * @param trttyp7h the new value of trttyp7h
	 */
	public void setTrttyp7h(String trttyp7h) {
		this.trttyp7h.setValue(trttyp7h);
	}
	/**
	 * Gets the reference for attribute trttyp7v.
	 * @return the trttyp7v attribute reference
	 */
	public ElementaryRangeReference getTrttyp7vReference() {
		return trttyp7v.getReference();
	}

	/**
	 * Getter for trttyp7v attribute.
	 * @return trttyp7v attribute
	 */
	public String getTrttyp7v() {
		return trttyp7v.getValue();
	}

	/**
	 * Setter for trttyp7v attribute.
	 * @param trttyp7v the new value of trttyp7v
	 */
	public void setTrttyp7v(String trttyp7v) {
		this.trttyp7v.setValue(trttyp7v);
	}
	/**
	 * Gets the reference for attribute trttyp7o.
	 * @return the trttyp7o attribute reference
	 */
	public ElementaryRangeReference getTrttyp7oReference() {
		return trttyp7o.getReference();
	}

	/**
	 * Getter for trttyp7o attribute.
	 * @return trttyp7o attribute
	 */
	public String getTrttyp7o() {
		return trttyp7o.getValue();
	}

	/**
	 * Setter for trttyp7o attribute.
	 * @param trttyp7o the new value of trttyp7o
	 */
	public void setTrttyp7o(String trttyp7o) {
		this.trttyp7o.setValue(trttyp7o);
	}
	/**
	 * Gets the reference for attribute trtypd7c.
	 * @return the trtypd7c attribute reference
	 */
	public ElementaryRangeReference getTrtypd7cReference() {
		return trtypd7c.getReference();
	}

	/**
	 * Getter for trtypd7c attribute.
	 * @return trtypd7c attribute
	 */
	public String getTrtypd7c() {
		return trtypd7c.getValue();
	}

	/**
	 * Setter for trtypd7c attribute.
	 * @param trtypd7c the new value of trtypd7c
	 */
	public void setTrtypd7c(String trtypd7c) {
		this.trtypd7c.setValue(trtypd7c);
	}
	/**
	 * Gets the reference for attribute trtypd7p.
	 * @return the trtypd7p attribute reference
	 */
	public ElementaryRangeReference getTrtypd7pReference() {
		return trtypd7p.getReference();
	}

	/**
	 * Getter for trtypd7p attribute.
	 * @return trtypd7p attribute
	 */
	public String getTrtypd7p() {
		return trtypd7p.getValue();
	}

	/**
	 * Setter for trtypd7p attribute.
	 * @param trtypd7p the new value of trtypd7p
	 */
	public void setTrtypd7p(String trtypd7p) {
		this.trtypd7p.setValue(trtypd7p);
	}
	/**
	 * Gets the reference for attribute trtypd7h.
	 * @return the trtypd7h attribute reference
	 */
	public ElementaryRangeReference getTrtypd7hReference() {
		return trtypd7h.getReference();
	}

	/**
	 * Getter for trtypd7h attribute.
	 * @return trtypd7h attribute
	 */
	public String getTrtypd7h() {
		return trtypd7h.getValue();
	}

	/**
	 * Setter for trtypd7h attribute.
	 * @param trtypd7h the new value of trtypd7h
	 */
	public void setTrtypd7h(String trtypd7h) {
		this.trtypd7h.setValue(trtypd7h);
	}
	/**
	 * Gets the reference for attribute trtypd7v.
	 * @return the trtypd7v attribute reference
	 */
	public ElementaryRangeReference getTrtypd7vReference() {
		return trtypd7v.getReference();
	}

	/**
	 * Getter for trtypd7v attribute.
	 * @return trtypd7v attribute
	 */
	public String getTrtypd7v() {
		return trtypd7v.getValue();
	}

	/**
	 * Setter for trtypd7v attribute.
	 * @param trtypd7v the new value of trtypd7v
	 */
	public void setTrtypd7v(String trtypd7v) {
		this.trtypd7v.setValue(trtypd7v);
	}
	/**
	 * Gets the reference for attribute trtypd7o.
	 * @return the trtypd7o attribute reference
	 */
	public ElementaryRangeReference getTrtypd7oReference() {
		return trtypd7o.getReference();
	}

	/**
	 * Getter for trtypd7o attribute.
	 * @return trtypd7o attribute
	 */
	public String getTrtypd7o() {
		return trtypd7o.getValue();
	}

	/**
	 * Setter for trtypd7o attribute.
	 * @param trtypd7o the new value of trtypd7o
	 */
	public void setTrtypd7o(String trtypd7o) {
		this.trtypd7o.setValue(trtypd7o);
	}
	/**
	 * Gets the reference for attribute trtselac.
	 * @return the trtselac attribute reference
	 */
	public ElementaryRangeReference getTrtselacReference() {
		return trtselac.getReference();
	}

	/**
	 * Getter for trtselac attribute.
	 * @return trtselac attribute
	 */
	public String getTrtselac() {
		return trtselac.getValue();
	}

	/**
	 * Setter for trtselac attribute.
	 * @param trtselac the new value of trtselac
	 */
	public void setTrtselac(String trtselac) {
		this.trtselac.setValue(trtselac);
	}
	/**
	 * Gets the reference for attribute trtselap.
	 * @return the trtselap attribute reference
	 */
	public ElementaryRangeReference getTrtselapReference() {
		return trtselap.getReference();
	}

	/**
	 * Getter for trtselap attribute.
	 * @return trtselap attribute
	 */
	public String getTrtselap() {
		return trtselap.getValue();
	}

	/**
	 * Setter for trtselap attribute.
	 * @param trtselap the new value of trtselap
	 */
	public void setTrtselap(String trtselap) {
		this.trtselap.setValue(trtselap);
	}
	/**
	 * Gets the reference for attribute trtselah.
	 * @return the trtselah attribute reference
	 */
	public ElementaryRangeReference getTrtselahReference() {
		return trtselah.getReference();
	}

	/**
	 * Getter for trtselah attribute.
	 * @return trtselah attribute
	 */
	public String getTrtselah() {
		return trtselah.getValue();
	}

	/**
	 * Setter for trtselah attribute.
	 * @param trtselah the new value of trtselah
	 */
	public void setTrtselah(String trtselah) {
		this.trtselah.setValue(trtselah);
	}
	/**
	 * Gets the reference for attribute trtselav.
	 * @return the trtselav attribute reference
	 */
	public ElementaryRangeReference getTrtselavReference() {
		return trtselav.getReference();
	}

	/**
	 * Getter for trtselav attribute.
	 * @return trtselav attribute
	 */
	public String getTrtselav() {
		return trtselav.getValue();
	}

	/**
	 * Setter for trtselav attribute.
	 * @param trtselav the new value of trtselav
	 */
	public void setTrtselav(String trtselav) {
		this.trtselav.setValue(trtselav);
	}
	/**
	 * Gets the reference for attribute trtselao.
	 * @return the trtselao attribute reference
	 */
	public ElementaryRangeReference getTrtselaoReference() {
		return trtselao.getReference();
	}

	/**
	 * Getter for trtselao attribute.
	 * @return trtselao attribute
	 */
	public String getTrtselao() {
		return trtselao.getValue();
	}

	/**
	 * Setter for trtselao attribute.
	 * @param trtselao the new value of trtselao
	 */
	public void setTrtselao(String trtselao) {
		this.trtselao.setValue(trtselao);
	}
	/**
	 * Gets the reference for attribute trttypac.
	 * @return the trttypac attribute reference
	 */
	public ElementaryRangeReference getTrttypacReference() {
		return trttypac.getReference();
	}

	/**
	 * Getter for trttypac attribute.
	 * @return trttypac attribute
	 */
	public String getTrttypac() {
		return trttypac.getValue();
	}

	/**
	 * Setter for trttypac attribute.
	 * @param trttypac the new value of trttypac
	 */
	public void setTrttypac(String trttypac) {
		this.trttypac.setValue(trttypac);
	}
	/**
	 * Gets the reference for attribute trttypap.
	 * @return the trttypap attribute reference
	 */
	public ElementaryRangeReference getTrttypapReference() {
		return trttypap.getReference();
	}

	/**
	 * Getter for trttypap attribute.
	 * @return trttypap attribute
	 */
	public String getTrttypap() {
		return trttypap.getValue();
	}

	/**
	 * Setter for trttypap attribute.
	 * @param trttypap the new value of trttypap
	 */
	public void setTrttypap(String trttypap) {
		this.trttypap.setValue(trttypap);
	}
	/**
	 * Gets the reference for attribute trttypah.
	 * @return the trttypah attribute reference
	 */
	public ElementaryRangeReference getTrttypahReference() {
		return trttypah.getReference();
	}

	/**
	 * Getter for trttypah attribute.
	 * @return trttypah attribute
	 */
	public String getTrttypah() {
		return trttypah.getValue();
	}

	/**
	 * Setter for trttypah attribute.
	 * @param trttypah the new value of trttypah
	 */
	public void setTrttypah(String trttypah) {
		this.trttypah.setValue(trttypah);
	}
	/**
	 * Gets the reference for attribute trttypav.
	 * @return the trttypav attribute reference
	 */
	public ElementaryRangeReference getTrttypavReference() {
		return trttypav.getReference();
	}

	/**
	 * Getter for trttypav attribute.
	 * @return trttypav attribute
	 */
	public String getTrttypav() {
		return trttypav.getValue();
	}

	/**
	 * Setter for trttypav attribute.
	 * @param trttypav the new value of trttypav
	 */
	public void setTrttypav(String trttypav) {
		this.trttypav.setValue(trttypav);
	}
	/**
	 * Gets the reference for attribute trttypao.
	 * @return the trttypao attribute reference
	 */
	public ElementaryRangeReference getTrttypaoReference() {
		return trttypao.getReference();
	}

	/**
	 * Getter for trttypao attribute.
	 * @return trttypao attribute
	 */
	public String getTrttypao() {
		return trttypao.getValue();
	}

	/**
	 * Setter for trttypao attribute.
	 * @param trttypao the new value of trttypao
	 */
	public void setTrttypao(String trttypao) {
		this.trttypao.setValue(trttypao);
	}
	/**
	 * Gets the reference for attribute trtdscac.
	 * @return the trtdscac attribute reference
	 */
	public ElementaryRangeReference getTrtdscacReference() {
		return trtdscac.getReference();
	}

	/**
	 * Getter for trtdscac attribute.
	 * @return trtdscac attribute
	 */
	public String getTrtdscac() {
		return trtdscac.getValue();
	}

	/**
	 * Setter for trtdscac attribute.
	 * @param trtdscac the new value of trtdscac
	 */
	public void setTrtdscac(String trtdscac) {
		this.trtdscac.setValue(trtdscac);
	}
	/**
	 * Gets the reference for attribute trtdscap.
	 * @return the trtdscap attribute reference
	 */
	public ElementaryRangeReference getTrtdscapReference() {
		return trtdscap.getReference();
	}

	/**
	 * Getter for trtdscap attribute.
	 * @return trtdscap attribute
	 */
	public String getTrtdscap() {
		return trtdscap.getValue();
	}

	/**
	 * Setter for trtdscap attribute.
	 * @param trtdscap the new value of trtdscap
	 */
	public void setTrtdscap(String trtdscap) {
		this.trtdscap.setValue(trtdscap);
	}
	/**
	 * Gets the reference for attribute trtdscah.
	 * @return the trtdscah attribute reference
	 */
	public ElementaryRangeReference getTrtdscahReference() {
		return trtdscah.getReference();
	}

	/**
	 * Getter for trtdscah attribute.
	 * @return trtdscah attribute
	 */
	public String getTrtdscah() {
		return trtdscah.getValue();
	}

	/**
	 * Setter for trtdscah attribute.
	 * @param trtdscah the new value of trtdscah
	 */
	public void setTrtdscah(String trtdscah) {
		this.trtdscah.setValue(trtdscah);
	}
	/**
	 * Gets the reference for attribute trtdscav.
	 * @return the trtdscav attribute reference
	 */
	public ElementaryRangeReference getTrtdscavReference() {
		return trtdscav.getReference();
	}

	/**
	 * Getter for trtdscav attribute.
	 * @return trtdscav attribute
	 */
	public String getTrtdscav() {
		return trtdscav.getValue();
	}

	/**
	 * Setter for trtdscav attribute.
	 * @param trtdscav the new value of trtdscav
	 */
	public void setTrtdscav(String trtdscav) {
		this.trtdscav.setValue(trtdscav);
	}
	/**
	 * Gets the reference for attribute trtdscao.
	 * @return the trtdscao attribute reference
	 */
	public ElementaryRangeReference getTrtdscaoReference() {
		return trtdscao.getReference();
	}

	/**
	 * Getter for trtdscao attribute.
	 * @return trtdscao attribute
	 */
	public String getTrtdscao() {
		return trtdscao.getValue();
	}

	/**
	 * Setter for trtdscao attribute.
	 * @param trtdscao the new value of trtdscao
	 */
	public void setTrtdscao(String trtdscao) {
		this.trtdscao.setValue(trtdscao);
	}
	/**
	 * Gets the reference for attribute infomsgc.
	 * @return the infomsgc attribute reference
	 */
	public ElementaryRangeReference getInfomsgcReference() {
		return infomsgc.getReference();
	}

	/**
	 * Getter for infomsgc attribute.
	 * @return infomsgc attribute
	 */
	public String getInfomsgc() {
		return infomsgc.getValue();
	}

	/**
	 * Setter for infomsgc attribute.
	 * @param infomsgc the new value of infomsgc
	 */
	public void setInfomsgc(String infomsgc) {
		this.infomsgc.setValue(infomsgc);
	}
	/**
	 * Gets the reference for attribute infomsgp.
	 * @return the infomsgp attribute reference
	 */
	public ElementaryRangeReference getInfomsgpReference() {
		return infomsgp.getReference();
	}

	/**
	 * Getter for infomsgp attribute.
	 * @return infomsgp attribute
	 */
	public String getInfomsgp() {
		return infomsgp.getValue();
	}

	/**
	 * Setter for infomsgp attribute.
	 * @param infomsgp the new value of infomsgp
	 */
	public void setInfomsgp(String infomsgp) {
		this.infomsgp.setValue(infomsgp);
	}
	/**
	 * Gets the reference for attribute infomsgh.
	 * @return the infomsgh attribute reference
	 */
	public ElementaryRangeReference getInfomsghReference() {
		return infomsgh.getReference();
	}

	/**
	 * Getter for infomsgh attribute.
	 * @return infomsgh attribute
	 */
	public String getInfomsgh() {
		return infomsgh.getValue();
	}

	/**
	 * Setter for infomsgh attribute.
	 * @param infomsgh the new value of infomsgh
	 */
	public void setInfomsgh(String infomsgh) {
		this.infomsgh.setValue(infomsgh);
	}
	/**
	 * Gets the reference for attribute infomsgv.
	 * @return the infomsgv attribute reference
	 */
	public ElementaryRangeReference getInfomsgvReference() {
		return infomsgv.getReference();
	}

	/**
	 * Getter for infomsgv attribute.
	 * @return infomsgv attribute
	 */
	public String getInfomsgv() {
		return infomsgv.getValue();
	}

	/**
	 * Setter for infomsgv attribute.
	 * @param infomsgv the new value of infomsgv
	 */
	public void setInfomsgv(String infomsgv) {
		this.infomsgv.setValue(infomsgv);
	}
	/**
	 * Gets the reference for attribute infomsgo.
	 * @return the infomsgo attribute reference
	 */
	public ElementaryRangeReference getInfomsgoReference() {
		return infomsgo.getReference();
	}

	/**
	 * Getter for infomsgo attribute.
	 * @return infomsgo attribute
	 */
	public String getInfomsgo() {
		return infomsgo.getValue();
	}

	/**
	 * Setter for infomsgo attribute.
	 * @param infomsgo the new value of infomsgo
	 */
	public void setInfomsgo(String infomsgo) {
		this.infomsgo.setValue(infomsgo);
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
	/**
	 * Gets the reference for attribute butnf02c.
	 * @return the butnf02c attribute reference
	 */
	public ElementaryRangeReference getButnf02cReference() {
		return butnf02c.getReference();
	}

	/**
	 * Getter for butnf02c attribute.
	 * @return butnf02c attribute
	 */
	public String getButnf02c() {
		return butnf02c.getValue();
	}

	/**
	 * Setter for butnf02c attribute.
	 * @param butnf02c the new value of butnf02c
	 */
	public void setButnf02c(String butnf02c) {
		this.butnf02c.setValue(butnf02c);
	}
	/**
	 * Gets the reference for attribute butnf02p.
	 * @return the butnf02p attribute reference
	 */
	public ElementaryRangeReference getButnf02pReference() {
		return butnf02p.getReference();
	}

	/**
	 * Getter for butnf02p attribute.
	 * @return butnf02p attribute
	 */
	public String getButnf02p() {
		return butnf02p.getValue();
	}

	/**
	 * Setter for butnf02p attribute.
	 * @param butnf02p the new value of butnf02p
	 */
	public void setButnf02p(String butnf02p) {
		this.butnf02p.setValue(butnf02p);
	}
	/**
	 * Gets the reference for attribute butnf02h.
	 * @return the butnf02h attribute reference
	 */
	public ElementaryRangeReference getButnf02hReference() {
		return butnf02h.getReference();
	}

	/**
	 * Getter for butnf02h attribute.
	 * @return butnf02h attribute
	 */
	public String getButnf02h() {
		return butnf02h.getValue();
	}

	/**
	 * Setter for butnf02h attribute.
	 * @param butnf02h the new value of butnf02h
	 */
	public void setButnf02h(String butnf02h) {
		this.butnf02h.setValue(butnf02h);
	}
	/**
	 * Gets the reference for attribute butnf02v.
	 * @return the butnf02v attribute reference
	 */
	public ElementaryRangeReference getButnf02vReference() {
		return butnf02v.getReference();
	}

	/**
	 * Getter for butnf02v attribute.
	 * @return butnf02v attribute
	 */
	public String getButnf02v() {
		return butnf02v.getValue();
	}

	/**
	 * Setter for butnf02v attribute.
	 * @param butnf02v the new value of butnf02v
	 */
	public void setButnf02v(String butnf02v) {
		this.butnf02v.setValue(butnf02v);
	}
	/**
	 * Gets the reference for attribute butnf02o.
	 * @return the butnf02o attribute reference
	 */
	public ElementaryRangeReference getButnf02oReference() {
		return butnf02o.getReference();
	}

	/**
	 * Getter for butnf02o attribute.
	 * @return butnf02o attribute
	 */
	public String getButnf02o() {
		return butnf02o.getValue();
	}

	/**
	 * Setter for butnf02o attribute.
	 * @param butnf02o the new value of butnf02o
	 */
	public void setButnf02o(String butnf02o) {
		this.butnf02o.setValue(butnf02o);
	}
	/**
	 * Gets the reference for attribute butnf03c.
	 * @return the butnf03c attribute reference
	 */
	public ElementaryRangeReference getButnf03cReference() {
		return butnf03c.getReference();
	}

	/**
	 * Getter for butnf03c attribute.
	 * @return butnf03c attribute
	 */
	public String getButnf03c() {
		return butnf03c.getValue();
	}

	/**
	 * Setter for butnf03c attribute.
	 * @param butnf03c the new value of butnf03c
	 */
	public void setButnf03c(String butnf03c) {
		this.butnf03c.setValue(butnf03c);
	}
	/**
	 * Gets the reference for attribute butnf03p.
	 * @return the butnf03p attribute reference
	 */
	public ElementaryRangeReference getButnf03pReference() {
		return butnf03p.getReference();
	}

	/**
	 * Getter for butnf03p attribute.
	 * @return butnf03p attribute
	 */
	public String getButnf03p() {
		return butnf03p.getValue();
	}

	/**
	 * Setter for butnf03p attribute.
	 * @param butnf03p the new value of butnf03p
	 */
	public void setButnf03p(String butnf03p) {
		this.butnf03p.setValue(butnf03p);
	}
	/**
	 * Gets the reference for attribute butnf03h.
	 * @return the butnf03h attribute reference
	 */
	public ElementaryRangeReference getButnf03hReference() {
		return butnf03h.getReference();
	}

	/**
	 * Getter for butnf03h attribute.
	 * @return butnf03h attribute
	 */
	public String getButnf03h() {
		return butnf03h.getValue();
	}

	/**
	 * Setter for butnf03h attribute.
	 * @param butnf03h the new value of butnf03h
	 */
	public void setButnf03h(String butnf03h) {
		this.butnf03h.setValue(butnf03h);
	}
	/**
	 * Gets the reference for attribute butnf03v.
	 * @return the butnf03v attribute reference
	 */
	public ElementaryRangeReference getButnf03vReference() {
		return butnf03v.getReference();
	}

	/**
	 * Getter for butnf03v attribute.
	 * @return butnf03v attribute
	 */
	public String getButnf03v() {
		return butnf03v.getValue();
	}

	/**
	 * Setter for butnf03v attribute.
	 * @param butnf03v the new value of butnf03v
	 */
	public void setButnf03v(String butnf03v) {
		this.butnf03v.setValue(butnf03v);
	}
	/**
	 * Gets the reference for attribute butnf03o.
	 * @return the butnf03o attribute reference
	 */
	public ElementaryRangeReference getButnf03oReference() {
		return butnf03o.getReference();
	}

	/**
	 * Getter for butnf03o attribute.
	 * @return butnf03o attribute
	 */
	public String getButnf03o() {
		return butnf03o.getValue();
	}

	/**
	 * Setter for butnf03o attribute.
	 * @param butnf03o the new value of butnf03o
	 */
	public void setButnf03o(String butnf03o) {
		this.butnf03o.setValue(butnf03o);
	}
	/**
	 * Gets the reference for attribute butnf07c.
	 * @return the butnf07c attribute reference
	 */
	public ElementaryRangeReference getButnf07cReference() {
		return butnf07c.getReference();
	}

	/**
	 * Getter for butnf07c attribute.
	 * @return butnf07c attribute
	 */
	public String getButnf07c() {
		return butnf07c.getValue();
	}

	/**
	 * Setter for butnf07c attribute.
	 * @param butnf07c the new value of butnf07c
	 */
	public void setButnf07c(String butnf07c) {
		this.butnf07c.setValue(butnf07c);
	}
	/**
	 * Gets the reference for attribute butnf07p.
	 * @return the butnf07p attribute reference
	 */
	public ElementaryRangeReference getButnf07pReference() {
		return butnf07p.getReference();
	}

	/**
	 * Getter for butnf07p attribute.
	 * @return butnf07p attribute
	 */
	public String getButnf07p() {
		return butnf07p.getValue();
	}

	/**
	 * Setter for butnf07p attribute.
	 * @param butnf07p the new value of butnf07p
	 */
	public void setButnf07p(String butnf07p) {
		this.butnf07p.setValue(butnf07p);
	}
	/**
	 * Gets the reference for attribute butnf07h.
	 * @return the butnf07h attribute reference
	 */
	public ElementaryRangeReference getButnf07hReference() {
		return butnf07h.getReference();
	}

	/**
	 * Getter for butnf07h attribute.
	 * @return butnf07h attribute
	 */
	public String getButnf07h() {
		return butnf07h.getValue();
	}

	/**
	 * Setter for butnf07h attribute.
	 * @param butnf07h the new value of butnf07h
	 */
	public void setButnf07h(String butnf07h) {
		this.butnf07h.setValue(butnf07h);
	}
	/**
	 * Gets the reference for attribute butnf07v.
	 * @return the butnf07v attribute reference
	 */
	public ElementaryRangeReference getButnf07vReference() {
		return butnf07v.getReference();
	}

	/**
	 * Getter for butnf07v attribute.
	 * @return butnf07v attribute
	 */
	public String getButnf07v() {
		return butnf07v.getValue();
	}

	/**
	 * Setter for butnf07v attribute.
	 * @param butnf07v the new value of butnf07v
	 */
	public void setButnf07v(String butnf07v) {
		this.butnf07v.setValue(butnf07v);
	}
	/**
	 * Gets the reference for attribute butnf07o.
	 * @return the butnf07o attribute reference
	 */
	public ElementaryRangeReference getButnf07oReference() {
		return butnf07o.getReference();
	}

	/**
	 * Getter for butnf07o attribute.
	 * @return butnf07o attribute
	 */
	public String getButnf07o() {
		return butnf07o.getValue();
	}

	/**
	 * Setter for butnf07o attribute.
	 * @param butnf07o the new value of butnf07o
	 */
	public void setButnf07o(String butnf07o) {
		this.butnf07o.setValue(butnf07o);
	}
	/**
	 * Gets the reference for attribute butnf08c.
	 * @return the butnf08c attribute reference
	 */
	public ElementaryRangeReference getButnf08cReference() {
		return butnf08c.getReference();
	}

	/**
	 * Getter for butnf08c attribute.
	 * @return butnf08c attribute
	 */
	public String getButnf08c() {
		return butnf08c.getValue();
	}

	/**
	 * Setter for butnf08c attribute.
	 * @param butnf08c the new value of butnf08c
	 */
	public void setButnf08c(String butnf08c) {
		this.butnf08c.setValue(butnf08c);
	}
	/**
	 * Gets the reference for attribute butnf08p.
	 * @return the butnf08p attribute reference
	 */
	public ElementaryRangeReference getButnf08pReference() {
		return butnf08p.getReference();
	}

	/**
	 * Getter for butnf08p attribute.
	 * @return butnf08p attribute
	 */
	public String getButnf08p() {
		return butnf08p.getValue();
	}

	/**
	 * Setter for butnf08p attribute.
	 * @param butnf08p the new value of butnf08p
	 */
	public void setButnf08p(String butnf08p) {
		this.butnf08p.setValue(butnf08p);
	}
	/**
	 * Gets the reference for attribute butnf08h.
	 * @return the butnf08h attribute reference
	 */
	public ElementaryRangeReference getButnf08hReference() {
		return butnf08h.getReference();
	}

	/**
	 * Getter for butnf08h attribute.
	 * @return butnf08h attribute
	 */
	public String getButnf08h() {
		return butnf08h.getValue();
	}

	/**
	 * Setter for butnf08h attribute.
	 * @param butnf08h the new value of butnf08h
	 */
	public void setButnf08h(String butnf08h) {
		this.butnf08h.setValue(butnf08h);
	}
	/**
	 * Gets the reference for attribute butnf08v.
	 * @return the butnf08v attribute reference
	 */
	public ElementaryRangeReference getButnf08vReference() {
		return butnf08v.getReference();
	}

	/**
	 * Getter for butnf08v attribute.
	 * @return butnf08v attribute
	 */
	public String getButnf08v() {
		return butnf08v.getValue();
	}

	/**
	 * Setter for butnf08v attribute.
	 * @param butnf08v the new value of butnf08v
	 */
	public void setButnf08v(String butnf08v) {
		this.butnf08v.setValue(butnf08v);
	}
	/**
	 * Gets the reference for attribute butnf08o.
	 * @return the butnf08o attribute reference
	 */
	public ElementaryRangeReference getButnf08oReference() {
		return butnf08o.getReference();
	}

	/**
	 * Getter for butnf08o attribute.
	 * @return butnf08o attribute
	 */
	public String getButnf08o() {
		return butnf08o.getValue();
	}

	/**
	 * Setter for butnf08o attribute.
	 * @param butnf08o the new value of butnf08o
	 */
	public void setButnf08o(String butnf08o) {
		this.butnf08o.setValue(butnf08o);
	}
	/**
	 * Gets the reference for attribute butnf10c.
	 * @return the butnf10c attribute reference
	 */
	public ElementaryRangeReference getButnf10cReference() {
		return butnf10c.getReference();
	}

	/**
	 * Getter for butnf10c attribute.
	 * @return butnf10c attribute
	 */
	public String getButnf10c() {
		return butnf10c.getValue();
	}

	/**
	 * Setter for butnf10c attribute.
	 * @param butnf10c the new value of butnf10c
	 */
	public void setButnf10c(String butnf10c) {
		this.butnf10c.setValue(butnf10c);
	}
	/**
	 * Gets the reference for attribute butnf10p.
	 * @return the butnf10p attribute reference
	 */
	public ElementaryRangeReference getButnf10pReference() {
		return butnf10p.getReference();
	}

	/**
	 * Getter for butnf10p attribute.
	 * @return butnf10p attribute
	 */
	public String getButnf10p() {
		return butnf10p.getValue();
	}

	/**
	 * Setter for butnf10p attribute.
	 * @param butnf10p the new value of butnf10p
	 */
	public void setButnf10p(String butnf10p) {
		this.butnf10p.setValue(butnf10p);
	}
	/**
	 * Gets the reference for attribute butnf10h.
	 * @return the butnf10h attribute reference
	 */
	public ElementaryRangeReference getButnf10hReference() {
		return butnf10h.getReference();
	}

	/**
	 * Getter for butnf10h attribute.
	 * @return butnf10h attribute
	 */
	public String getButnf10h() {
		return butnf10h.getValue();
	}

	/**
	 * Setter for butnf10h attribute.
	 * @param butnf10h the new value of butnf10h
	 */
	public void setButnf10h(String butnf10h) {
		this.butnf10h.setValue(butnf10h);
	}
	/**
	 * Gets the reference for attribute butnf10v.
	 * @return the butnf10v attribute reference
	 */
	public ElementaryRangeReference getButnf10vReference() {
		return butnf10v.getReference();
	}

	/**
	 * Getter for butnf10v attribute.
	 * @return butnf10v attribute
	 */
	public String getButnf10v() {
		return butnf10v.getValue();
	}

	/**
	 * Setter for butnf10v attribute.
	 * @param butnf10v the new value of butnf10v
	 */
	public void setButnf10v(String butnf10v) {
		this.butnf10v.setValue(butnf10v);
	}
	/**
	 * Gets the reference for attribute butnf10o.
	 * @return the butnf10o attribute reference
	 */
	public ElementaryRangeReference getButnf10oReference() {
		return butnf10o.getReference();
	}

	/**
	 * Getter for butnf10o attribute.
	 * @return butnf10o attribute
	 */
	public String getButnf10o() {
		return butnf10o.getValue();
	}

	/**
	 * Setter for butnf10o attribute.
	 * @param butnf10o the new value of butnf10o
	 */
	public void setButnf10o(String butnf10o) {
		this.butnf10o.setValue(butnf10o);
	}
	
	/**
	 * Gets the reference for attribute entity.
	 * @return the entity attribute reference
	 */
	public RangeReference getEntityReference() {
		return entity.getReference();
	}	
				
	/**
	 * Setter for entity .
	 */
   	public void setEntity(RangeReference reference) {
       	entity.getReference().setBytes(reference.getBytes());
   	}
 
	
	/**
	 * Gets the reference for attribute wsRowDatai.
	 * @return the wsRowDatai attribute reference
	 */
	public RangeReference getWsRowDataiReference() {
		return wsRowDatai.getReference();
	}	
				
	/**
	 * Setter for wsRowDatai .
	 */
   	public void setWsRowDatai(RangeReference reference) {
       	wsRowDatai.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Indexed getter for group eachRowi attribute.
	 * @param indexes the indexes
	 * @return eachRowi attribute
	 */
	public RangeReference getItemFromEachRowiReference(Integer... indexes){
		return eachRowi.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group eachRowi attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromEachRowi( RangeReference rangeReference, Integer... indexes){
		eachRowi.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group eachRowi attribute.
	 * @return  the collection size for attribute eachRowi
	 */
	public int getEachRowiSize(){	
		return eachRowi.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute eachRowi.
	 * @return the eachRowi attribute reference
	 */
	public RangeReference getEachRowiReference() {
		return eachRowi.getReference();
	}			
	
	/**
	 * Indexed getter for trtsell attribute.
	 * @param indexes the indexes
	 * @return trtsell attribute
	 */
	public ElementaryRangeReference getItemFromTrtsellReference(Integer... indexes) {
		return trtsell.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtsell attribute.
	 * @param indexes the indexes
	 * @return trtsell attribute
	 */
	public int getItemFromTrtsell(Integer... indexes) {
		return trtsell.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtsell attribute.
	 * @param trtsell the new value of trtsell for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtsell(int trtsell,Integer... indexes) {
		this.trtsell.setIndexedValue(trtsell,indexes);
	}
	
	/**
	 * Collection size getter for trtsell attribute.
	 * @return  the collection size for attributetrtsell
	 */
	public int getTrtsellSize(){
		return trtsell.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtsell attribute.
	 * @param indexes the indexes
	 * @return trtsell attribute
	 */
	public ElementaryRangeReference getTrtsellReference() {
		return trtsell.getReference();
	}
	
	/**
	 * Indexed getter for trtsell attribute.
	 * @param indexes the indexes
	 * @return trtsell attribute
	 */
	public int getTrtsell() {
		return trtsell.getValue();
	}
	
	/**
	 * Indexed setter for trtsell attribute.
	 * @param trtsell the new value of trtsell for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtsell(int trtsell) {
		this.trtsell.setValue(trtsell);
	}
	
	/**
	 * Indexed getter for trtself attribute.
	 * @param indexes the indexes
	 * @return trtself attribute
	 */
	public ElementaryRangeReference getItemFromTrtselfReference(Integer... indexes) {
		return trtself.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtself attribute.
	 * @param indexes the indexes
	 * @return trtself attribute
	 */
	public String getItemFromTrtself(Integer... indexes) {
		return trtself.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtself attribute.
	 * @param trtself the new value of trtself for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtself(String trtself,Integer... indexes) {
		this.trtself.setIndexedValue(trtself,indexes);
	}
	
	/**
	 * Collection size getter for trtself attribute.
	 * @return  the collection size for attributetrtself
	 */
	public int getTrtselfSize(){
		return trtself.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtself attribute.
	 * @param indexes the indexes
	 * @return trtself attribute
	 */
	public ElementaryRangeReference getTrtselfReference() {
		return trtself.getReference();
	}
	
	/**
	 * Indexed getter for trtself attribute.
	 * @param indexes the indexes
	 * @return trtself attribute
	 */
	public String getTrtself() {
		return trtself.getValue();
	}
	
	/**
	 * Indexed setter for trtself attribute.
	 * @param trtself the new value of trtself for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtself(String trtself) {
		this.trtself.setValue(trtself);
	}
	
	/**
	 * Indexed getter for trtsela attribute.
	 * @param indexes the indexes
	 * @return trtsela attribute
	 */
	public ElementaryRangeReference getItemFromTrtselaReference(Integer... indexes) {
		return trtsela.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtsela attribute.
	 * @param indexes the indexes
	 * @return trtsela attribute
	 */
	public String getItemFromTrtsela(Integer... indexes) {
		return trtsela.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtsela attribute.
	 * @param trtsela the new value of trtsela for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtsela(String trtsela,Integer... indexes) {
		this.trtsela.setIndexedValue(trtsela,indexes);
	}
	
	/**
	 * Collection size getter for trtsela attribute.
	 * @return  the collection size for attributetrtsela
	 */
	public int getTrtselaSize(){
		return trtsela.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtsela attribute.
	 * @param indexes the indexes
	 * @return trtsela attribute
	 */
	public ElementaryRangeReference getTrtselaReference() {
		return trtsela.getReference();
	}
	
	/**
	 * Indexed getter for trtsela attribute.
	 * @param indexes the indexes
	 * @return trtsela attribute
	 */
	public String getTrtsela() {
		return trtsela.getValue();
	}
	
	/**
	 * Indexed setter for trtsela attribute.
	 * @param trtsela the new value of trtsela for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtsela(String trtsela) {
		this.trtsela.setValue(trtsela);
	}
	
	/**
	 * Indexed getter for trtseli attribute.
	 * @param indexes the indexes
	 * @return trtseli attribute
	 */
	public ElementaryRangeReference getItemFromTrtseliReference(Integer... indexes) {
		return trtseli.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtseli attribute.
	 * @param indexes the indexes
	 * @return trtseli attribute
	 */
	public String getItemFromTrtseli(Integer... indexes) {
		return trtseli.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtseli attribute.
	 * @param trtseli the new value of trtseli for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtseli(String trtseli,Integer... indexes) {
		this.trtseli.setIndexedValue(trtseli,indexes);
	}
	
	/**
	 * Collection size getter for trtseli attribute.
	 * @return  the collection size for attributetrtseli
	 */
	public int getTrtseliSize(){
		return trtseli.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtseli attribute.
	 * @param indexes the indexes
	 * @return trtseli attribute
	 */
	public ElementaryRangeReference getTrtseliReference() {
		return trtseli.getReference();
	}
	
	/**
	 * Indexed getter for trtseli attribute.
	 * @param indexes the indexes
	 * @return trtseli attribute
	 */
	public String getTrtseli() {
		return trtseli.getValue();
	}
	
	/**
	 * Indexed setter for trtseli attribute.
	 * @param trtseli the new value of trtseli for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtseli(String trtseli) {
		this.trtseli.setValue(trtseli);
	}
	
	/**
	 * Indexed getter for trttypl attribute.
	 * @param indexes the indexes
	 * @return trttypl attribute
	 */
	public ElementaryRangeReference getItemFromTrttyplReference(Integer... indexes) {
		return trttypl.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypl attribute.
	 * @param indexes the indexes
	 * @return trttypl attribute
	 */
	public int getItemFromTrttypl(Integer... indexes) {
		return trttypl.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypl attribute.
	 * @param trttypl the new value of trttypl for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypl(int trttypl,Integer... indexes) {
		this.trttypl.setIndexedValue(trttypl,indexes);
	}
	
	/**
	 * Collection size getter for trttypl attribute.
	 * @return  the collection size for attributetrttypl
	 */
	public int getTrttyplSize(){
		return trttypl.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypl attribute.
	 * @param indexes the indexes
	 * @return trttypl attribute
	 */
	public ElementaryRangeReference getTrttyplReference() {
		return trttypl.getReference();
	}
	
	/**
	 * Indexed getter for trttypl attribute.
	 * @param indexes the indexes
	 * @return trttypl attribute
	 */
	public int getTrttypl() {
		return trttypl.getValue();
	}
	
	/**
	 * Indexed setter for trttypl attribute.
	 * @param trttypl the new value of trttypl for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypl(int trttypl) {
		this.trttypl.setValue(trttypl);
	}
	
	/**
	 * Indexed getter for trttypf attribute.
	 * @param indexes the indexes
	 * @return trttypf attribute
	 */
	public ElementaryRangeReference getItemFromTrttypfReference(Integer... indexes) {
		return trttypf.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypf attribute.
	 * @param indexes the indexes
	 * @return trttypf attribute
	 */
	public String getItemFromTrttypf(Integer... indexes) {
		return trttypf.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypf attribute.
	 * @param trttypf the new value of trttypf for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypf(String trttypf,Integer... indexes) {
		this.trttypf.setIndexedValue(trttypf,indexes);
	}
	
	/**
	 * Collection size getter for trttypf attribute.
	 * @return  the collection size for attributetrttypf
	 */
	public int getTrttypfSize(){
		return trttypf.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypf attribute.
	 * @param indexes the indexes
	 * @return trttypf attribute
	 */
	public ElementaryRangeReference getTrttypfReference() {
		return trttypf.getReference();
	}
	
	/**
	 * Indexed getter for trttypf attribute.
	 * @param indexes the indexes
	 * @return trttypf attribute
	 */
	public String getTrttypf() {
		return trttypf.getValue();
	}
	
	/**
	 * Indexed setter for trttypf attribute.
	 * @param trttypf the new value of trttypf for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypf(String trttypf) {
		this.trttypf.setValue(trttypf);
	}
	
	/**
	 * Indexed getter for trttypa attribute.
	 * @param indexes the indexes
	 * @return trttypa attribute
	 */
	public ElementaryRangeReference getItemFromTrttypaReference(Integer... indexes) {
		return trttypa.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypa attribute.
	 * @param indexes the indexes
	 * @return trttypa attribute
	 */
	public String getItemFromTrttypa(Integer... indexes) {
		return trttypa.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypa attribute.
	 * @param trttypa the new value of trttypa for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypa(String trttypa,Integer... indexes) {
		this.trttypa.setIndexedValue(trttypa,indexes);
	}
	
	/**
	 * Collection size getter for trttypa attribute.
	 * @return  the collection size for attributetrttypa
	 */
	public int getTrttypaSize(){
		return trttypa.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypa attribute.
	 * @param indexes the indexes
	 * @return trttypa attribute
	 */
	public ElementaryRangeReference getTrttypaReference() {
		return trttypa.getReference();
	}
	
	/**
	 * Indexed getter for trttypa attribute.
	 * @param indexes the indexes
	 * @return trttypa attribute
	 */
	public String getTrttypa() {
		return trttypa.getValue();
	}
	
	/**
	 * Indexed setter for trttypa attribute.
	 * @param trttypa the new value of trttypa for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypa(String trttypa) {
		this.trttypa.setValue(trttypa);
	}
	
	/**
	 * Indexed getter for trttypi attribute.
	 * @param indexes the indexes
	 * @return trttypi attribute
	 */
	public ElementaryRangeReference getItemFromTrttypiReference(Integer... indexes) {
		return trttypi.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypi attribute.
	 * @param indexes the indexes
	 * @return trttypi attribute
	 */
	public String getItemFromTrttypi(Integer... indexes) {
		return trttypi.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypi attribute.
	 * @param trttypi the new value of trttypi for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypi(String trttypi,Integer... indexes) {
		this.trttypi.setIndexedValue(trttypi,indexes);
	}
	
	/**
	 * Collection size getter for trttypi attribute.
	 * @return  the collection size for attributetrttypi
	 */
	public int getTrttypiSize(){
		return trttypi.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypi attribute.
	 * @param indexes the indexes
	 * @return trttypi attribute
	 */
	public ElementaryRangeReference getTrttypiReference() {
		return trttypi.getReference();
	}
	
	/**
	 * Indexed getter for trttypi attribute.
	 * @param indexes the indexes
	 * @return trttypi attribute
	 */
	public String getTrttypi() {
		return trttypi.getValue();
	}
	
	/**
	 * Indexed setter for trttypi attribute.
	 * @param trttypi the new value of trttypi for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypi(String trttypi) {
		this.trttypi.setValue(trttypi);
	}
	
	/**
	 * Indexed getter for trtypdl attribute.
	 * @param indexes the indexes
	 * @return trtypdl attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdlReference(Integer... indexes) {
		return trtypdl.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdl attribute.
	 * @param indexes the indexes
	 * @return trtypdl attribute
	 */
	public int getItemFromTrtypdl(Integer... indexes) {
		return trtypdl.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdl attribute.
	 * @param trtypdl the new value of trtypdl for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdl(int trtypdl,Integer... indexes) {
		this.trtypdl.setIndexedValue(trtypdl,indexes);
	}
	
	/**
	 * Collection size getter for trtypdl attribute.
	 * @return  the collection size for attributetrtypdl
	 */
	public int getTrtypdlSize(){
		return trtypdl.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdl attribute.
	 * @param indexes the indexes
	 * @return trtypdl attribute
	 */
	public ElementaryRangeReference getTrtypdlReference() {
		return trtypdl.getReference();
	}
	
	/**
	 * Indexed getter for trtypdl attribute.
	 * @param indexes the indexes
	 * @return trtypdl attribute
	 */
	public int getTrtypdl() {
		return trtypdl.getValue();
	}
	
	/**
	 * Indexed setter for trtypdl attribute.
	 * @param trtypdl the new value of trtypdl for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdl(int trtypdl) {
		this.trtypdl.setValue(trtypdl);
	}
	
	/**
	 * Indexed getter for trtypdf attribute.
	 * @param indexes the indexes
	 * @return trtypdf attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdfReference(Integer... indexes) {
		return trtypdf.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdf attribute.
	 * @param indexes the indexes
	 * @return trtypdf attribute
	 */
	public String getItemFromTrtypdf(Integer... indexes) {
		return trtypdf.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdf attribute.
	 * @param trtypdf the new value of trtypdf for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdf(String trtypdf,Integer... indexes) {
		this.trtypdf.setIndexedValue(trtypdf,indexes);
	}
	
	/**
	 * Collection size getter for trtypdf attribute.
	 * @return  the collection size for attributetrtypdf
	 */
	public int getTrtypdfSize(){
		return trtypdf.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdf attribute.
	 * @param indexes the indexes
	 * @return trtypdf attribute
	 */
	public ElementaryRangeReference getTrtypdfReference() {
		return trtypdf.getReference();
	}
	
	/**
	 * Indexed getter for trtypdf attribute.
	 * @param indexes the indexes
	 * @return trtypdf attribute
	 */
	public String getTrtypdf() {
		return trtypdf.getValue();
	}
	
	/**
	 * Indexed setter for trtypdf attribute.
	 * @param trtypdf the new value of trtypdf for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdf(String trtypdf) {
		this.trtypdf.setValue(trtypdf);
	}
	
	/**
	 * Indexed getter for trtypda attribute.
	 * @param indexes the indexes
	 * @return trtypda attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdaReference(Integer... indexes) {
		return trtypda.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypda attribute.
	 * @param indexes the indexes
	 * @return trtypda attribute
	 */
	public String getItemFromTrtypda(Integer... indexes) {
		return trtypda.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypda attribute.
	 * @param trtypda the new value of trtypda for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypda(String trtypda,Integer... indexes) {
		this.trtypda.setIndexedValue(trtypda,indexes);
	}
	
	/**
	 * Collection size getter for trtypda attribute.
	 * @return  the collection size for attributetrtypda
	 */
	public int getTrtypdaSize(){
		return trtypda.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypda attribute.
	 * @param indexes the indexes
	 * @return trtypda attribute
	 */
	public ElementaryRangeReference getTrtypdaReference() {
		return trtypda.getReference();
	}
	
	/**
	 * Indexed getter for trtypda attribute.
	 * @param indexes the indexes
	 * @return trtypda attribute
	 */
	public String getTrtypda() {
		return trtypda.getValue();
	}
	
	/**
	 * Indexed setter for trtypda attribute.
	 * @param trtypda the new value of trtypda for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypda(String trtypda) {
		this.trtypda.setValue(trtypda);
	}
	
	/**
	 * Indexed getter for trtypdi attribute.
	 * @param indexes the indexes
	 * @return trtypdi attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdiReference(Integer... indexes) {
		return trtypdi.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdi attribute.
	 * @param indexes the indexes
	 * @return trtypdi attribute
	 */
	public String getItemFromTrtypdi(Integer... indexes) {
		return trtypdi.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdi attribute.
	 * @param trtypdi the new value of trtypdi for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdi(String trtypdi,Integer... indexes) {
		this.trtypdi.setIndexedValue(trtypdi,indexes);
	}
	
	/**
	 * Collection size getter for trtypdi attribute.
	 * @return  the collection size for attributetrtypdi
	 */
	public int getTrtypdiSize(){
		return trtypdi.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdi attribute.
	 * @param indexes the indexes
	 * @return trtypdi attribute
	 */
	public ElementaryRangeReference getTrtypdiReference() {
		return trtypdi.getReference();
	}
	
	/**
	 * Indexed getter for trtypdi attribute.
	 * @param indexes the indexes
	 * @return trtypdi attribute
	 */
	public String getTrtypdi() {
		return trtypdi.getValue();
	}
	
	/**
	 * Indexed setter for trtypdi attribute.
	 * @param trtypdi the new value of trtypdi for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdi(String trtypdi) {
		this.trtypdi.setValue(trtypdi);
	}
	
	
	/**
	 * Gets the reference for attribute entity_1.
	 * @return the entity_1 attribute reference
	 */
	public RangeReference getEntity_1Reference() {
		return entity_1.getReference();
	}	
				
	/**
	 * Setter for entity_1 .
	 */
   	public void setEntity_1(RangeReference reference) {
       	entity_1.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Indexed getter for group eachRowo attribute.
	 * @param indexes the indexes
	 * @return eachRowo attribute
	 */
	public RangeReference getItemFromEachRowoReference(Integer... indexes){
		return eachRowo.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed setter for group eachRowo attribute.
	 * @param RangeReference rangeReference to copy bytes from.
	 * @param indexes the indexes
	 */
	public void setItemFromEachRowo( RangeReference rangeReference, Integer... indexes){
		eachRowo.getIndexedReference(indexes).setBytes(rangeReference.getBytes());
	}

	/**
	 * Collection size getter for group eachRowo attribute.
	 * @return  the collection size for attribute eachRowo
	 */
	public int getEachRowoSize(){	
		return eachRowo.getRepetition().getCount();
	}	
	
	/**
	 * Gets the reference for attribute eachRowo.
	 * @return the eachRowo attribute reference
	 */
	public RangeReference getEachRowoReference() {
		return eachRowo.getReference();
	}			
	
	/**
	 * Indexed getter for trtselc attribute.
	 * @param indexes the indexes
	 * @return trtselc attribute
	 */
	public ElementaryRangeReference getItemFromTrtselcReference(Integer... indexes) {
		return trtselc.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtselc attribute.
	 * @param indexes the indexes
	 * @return trtselc attribute
	 */
	public String getItemFromTrtselc(Integer... indexes) {
		return trtselc.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtselc attribute.
	 * @param trtselc the new value of trtselc for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtselc(String trtselc,Integer... indexes) {
		this.trtselc.setIndexedValue(trtselc,indexes);
	}
	
	/**
	 * Collection size getter for trtselc attribute.
	 * @return  the collection size for attributetrtselc
	 */
	public int getTrtselcSize(){
		return trtselc.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtselc attribute.
	 * @param indexes the indexes
	 * @return trtselc attribute
	 */
	public ElementaryRangeReference getTrtselcReference() {
		return trtselc.getReference();
	}
	
	/**
	 * Indexed getter for trtselc attribute.
	 * @param indexes the indexes
	 * @return trtselc attribute
	 */
	public String getTrtselc() {
		return trtselc.getValue();
	}
	
	/**
	 * Indexed setter for trtselc attribute.
	 * @param trtselc the new value of trtselc for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtselc(String trtselc) {
		this.trtselc.setValue(trtselc);
	}
	
	/**
	 * Indexed getter for trtselp attribute.
	 * @param indexes the indexes
	 * @return trtselp attribute
	 */
	public ElementaryRangeReference getItemFromTrtselpReference(Integer... indexes) {
		return trtselp.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtselp attribute.
	 * @param indexes the indexes
	 * @return trtselp attribute
	 */
	public String getItemFromTrtselp(Integer... indexes) {
		return trtselp.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtselp attribute.
	 * @param trtselp the new value of trtselp for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtselp(String trtselp,Integer... indexes) {
		this.trtselp.setIndexedValue(trtselp,indexes);
	}
	
	/**
	 * Collection size getter for trtselp attribute.
	 * @return  the collection size for attributetrtselp
	 */
	public int getTrtselpSize(){
		return trtselp.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtselp attribute.
	 * @param indexes the indexes
	 * @return trtselp attribute
	 */
	public ElementaryRangeReference getTrtselpReference() {
		return trtselp.getReference();
	}
	
	/**
	 * Indexed getter for trtselp attribute.
	 * @param indexes the indexes
	 * @return trtselp attribute
	 */
	public String getTrtselp() {
		return trtselp.getValue();
	}
	
	/**
	 * Indexed setter for trtselp attribute.
	 * @param trtselp the new value of trtselp for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtselp(String trtselp) {
		this.trtselp.setValue(trtselp);
	}
	
	/**
	 * Indexed getter for trtselh attribute.
	 * @param indexes the indexes
	 * @return trtselh attribute
	 */
	public ElementaryRangeReference getItemFromTrtselhReference(Integer... indexes) {
		return trtselh.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtselh attribute.
	 * @param indexes the indexes
	 * @return trtselh attribute
	 */
	public String getItemFromTrtselh(Integer... indexes) {
		return trtselh.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtselh attribute.
	 * @param trtselh the new value of trtselh for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtselh(String trtselh,Integer... indexes) {
		this.trtselh.setIndexedValue(trtselh,indexes);
	}
	
	/**
	 * Collection size getter for trtselh attribute.
	 * @return  the collection size for attributetrtselh
	 */
	public int getTrtselhSize(){
		return trtselh.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtselh attribute.
	 * @param indexes the indexes
	 * @return trtselh attribute
	 */
	public ElementaryRangeReference getTrtselhReference() {
		return trtselh.getReference();
	}
	
	/**
	 * Indexed getter for trtselh attribute.
	 * @param indexes the indexes
	 * @return trtselh attribute
	 */
	public String getTrtselh() {
		return trtselh.getValue();
	}
	
	/**
	 * Indexed setter for trtselh attribute.
	 * @param trtselh the new value of trtselh for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtselh(String trtselh) {
		this.trtselh.setValue(trtselh);
	}
	
	/**
	 * Indexed getter for trtselv attribute.
	 * @param indexes the indexes
	 * @return trtselv attribute
	 */
	public ElementaryRangeReference getItemFromTrtselvReference(Integer... indexes) {
		return trtselv.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtselv attribute.
	 * @param indexes the indexes
	 * @return trtselv attribute
	 */
	public String getItemFromTrtselv(Integer... indexes) {
		return trtselv.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtselv attribute.
	 * @param trtselv the new value of trtselv for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtselv(String trtselv,Integer... indexes) {
		this.trtselv.setIndexedValue(trtselv,indexes);
	}
	
	/**
	 * Collection size getter for trtselv attribute.
	 * @return  the collection size for attributetrtselv
	 */
	public int getTrtselvSize(){
		return trtselv.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtselv attribute.
	 * @param indexes the indexes
	 * @return trtselv attribute
	 */
	public ElementaryRangeReference getTrtselvReference() {
		return trtselv.getReference();
	}
	
	/**
	 * Indexed getter for trtselv attribute.
	 * @param indexes the indexes
	 * @return trtselv attribute
	 */
	public String getTrtselv() {
		return trtselv.getValue();
	}
	
	/**
	 * Indexed setter for trtselv attribute.
	 * @param trtselv the new value of trtselv for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtselv(String trtselv) {
		this.trtselv.setValue(trtselv);
	}
	
	/**
	 * Indexed getter for trtselo attribute.
	 * @param indexes the indexes
	 * @return trtselo attribute
	 */
	public ElementaryRangeReference getItemFromTrtseloReference(Integer... indexes) {
		return trtselo.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtselo attribute.
	 * @param indexes the indexes
	 * @return trtselo attribute
	 */
	public String getItemFromTrtselo(Integer... indexes) {
		return trtselo.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtselo attribute.
	 * @param trtselo the new value of trtselo for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtselo(String trtselo,Integer... indexes) {
		this.trtselo.setIndexedValue(trtselo,indexes);
	}
	
	/**
	 * Collection size getter for trtselo attribute.
	 * @return  the collection size for attributetrtselo
	 */
	public int getTrtseloSize(){
		return trtselo.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtselo attribute.
	 * @param indexes the indexes
	 * @return trtselo attribute
	 */
	public ElementaryRangeReference getTrtseloReference() {
		return trtselo.getReference();
	}
	
	/**
	 * Indexed getter for trtselo attribute.
	 * @param indexes the indexes
	 * @return trtselo attribute
	 */
	public String getTrtselo() {
		return trtselo.getValue();
	}
	
	/**
	 * Indexed setter for trtselo attribute.
	 * @param trtselo the new value of trtselo for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtselo(String trtselo) {
		this.trtselo.setValue(trtselo);
	}
	
	/**
	 * Indexed getter for trttypc attribute.
	 * @param indexes the indexes
	 * @return trttypc attribute
	 */
	public ElementaryRangeReference getItemFromTrttypcReference(Integer... indexes) {
		return trttypc.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypc attribute.
	 * @param indexes the indexes
	 * @return trttypc attribute
	 */
	public String getItemFromTrttypc(Integer... indexes) {
		return trttypc.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypc attribute.
	 * @param trttypc the new value of trttypc for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypc(String trttypc,Integer... indexes) {
		this.trttypc.setIndexedValue(trttypc,indexes);
	}
	
	/**
	 * Collection size getter for trttypc attribute.
	 * @return  the collection size for attributetrttypc
	 */
	public int getTrttypcSize(){
		return trttypc.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypc attribute.
	 * @param indexes the indexes
	 * @return trttypc attribute
	 */
	public ElementaryRangeReference getTrttypcReference() {
		return trttypc.getReference();
	}
	
	/**
	 * Indexed getter for trttypc attribute.
	 * @param indexes the indexes
	 * @return trttypc attribute
	 */
	public String getTrttypc() {
		return trttypc.getValue();
	}
	
	/**
	 * Indexed setter for trttypc attribute.
	 * @param trttypc the new value of trttypc for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypc(String trttypc) {
		this.trttypc.setValue(trttypc);
	}
	
	/**
	 * Indexed getter for trttypp attribute.
	 * @param indexes the indexes
	 * @return trttypp attribute
	 */
	public ElementaryRangeReference getItemFromTrttyppReference(Integer... indexes) {
		return trttypp.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypp attribute.
	 * @param indexes the indexes
	 * @return trttypp attribute
	 */
	public String getItemFromTrttypp(Integer... indexes) {
		return trttypp.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypp attribute.
	 * @param trttypp the new value of trttypp for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypp(String trttypp,Integer... indexes) {
		this.trttypp.setIndexedValue(trttypp,indexes);
	}
	
	/**
	 * Collection size getter for trttypp attribute.
	 * @return  the collection size for attributetrttypp
	 */
	public int getTrttyppSize(){
		return trttypp.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypp attribute.
	 * @param indexes the indexes
	 * @return trttypp attribute
	 */
	public ElementaryRangeReference getTrttyppReference() {
		return trttypp.getReference();
	}
	
	/**
	 * Indexed getter for trttypp attribute.
	 * @param indexes the indexes
	 * @return trttypp attribute
	 */
	public String getTrttypp() {
		return trttypp.getValue();
	}
	
	/**
	 * Indexed setter for trttypp attribute.
	 * @param trttypp the new value of trttypp for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypp(String trttypp) {
		this.trttypp.setValue(trttypp);
	}
	
	/**
	 * Indexed getter for trttyph attribute.
	 * @param indexes the indexes
	 * @return trttyph attribute
	 */
	public ElementaryRangeReference getItemFromTrttyphReference(Integer... indexes) {
		return trttyph.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttyph attribute.
	 * @param indexes the indexes
	 * @return trttyph attribute
	 */
	public String getItemFromTrttyph(Integer... indexes) {
		return trttyph.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttyph attribute.
	 * @param trttyph the new value of trttyph for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttyph(String trttyph,Integer... indexes) {
		this.trttyph.setIndexedValue(trttyph,indexes);
	}
	
	/**
	 * Collection size getter for trttyph attribute.
	 * @return  the collection size for attributetrttyph
	 */
	public int getTrttyphSize(){
		return trttyph.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttyph attribute.
	 * @param indexes the indexes
	 * @return trttyph attribute
	 */
	public ElementaryRangeReference getTrttyphReference() {
		return trttyph.getReference();
	}
	
	/**
	 * Indexed getter for trttyph attribute.
	 * @param indexes the indexes
	 * @return trttyph attribute
	 */
	public String getTrttyph() {
		return trttyph.getValue();
	}
	
	/**
	 * Indexed setter for trttyph attribute.
	 * @param trttyph the new value of trttyph for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttyph(String trttyph) {
		this.trttyph.setValue(trttyph);
	}
	
	/**
	 * Indexed getter for trttypv attribute.
	 * @param indexes the indexes
	 * @return trttypv attribute
	 */
	public ElementaryRangeReference getItemFromTrttypvReference(Integer... indexes) {
		return trttypv.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypv attribute.
	 * @param indexes the indexes
	 * @return trttypv attribute
	 */
	public String getItemFromTrttypv(Integer... indexes) {
		return trttypv.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypv attribute.
	 * @param trttypv the new value of trttypv for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypv(String trttypv,Integer... indexes) {
		this.trttypv.setIndexedValue(trttypv,indexes);
	}
	
	/**
	 * Collection size getter for trttypv attribute.
	 * @return  the collection size for attributetrttypv
	 */
	public int getTrttypvSize(){
		return trttypv.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypv attribute.
	 * @param indexes the indexes
	 * @return trttypv attribute
	 */
	public ElementaryRangeReference getTrttypvReference() {
		return trttypv.getReference();
	}
	
	/**
	 * Indexed getter for trttypv attribute.
	 * @param indexes the indexes
	 * @return trttypv attribute
	 */
	public String getTrttypv() {
		return trttypv.getValue();
	}
	
	/**
	 * Indexed setter for trttypv attribute.
	 * @param trttypv the new value of trttypv for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypv(String trttypv) {
		this.trttypv.setValue(trttypv);
	}
	
	/**
	 * Indexed getter for trttypo attribute.
	 * @param indexes the indexes
	 * @return trttypo attribute
	 */
	public ElementaryRangeReference getItemFromTrttypoReference(Integer... indexes) {
		return trttypo.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trttypo attribute.
	 * @param indexes the indexes
	 * @return trttypo attribute
	 */
	public String getItemFromTrttypo(Integer... indexes) {
		return trttypo.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trttypo attribute.
	 * @param trttypo the new value of trttypo for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrttypo(String trttypo,Integer... indexes) {
		this.trttypo.setIndexedValue(trttypo,indexes);
	}
	
	/**
	 * Collection size getter for trttypo attribute.
	 * @return  the collection size for attributetrttypo
	 */
	public int getTrttypoSize(){
		return trttypo.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trttypo attribute.
	 * @param indexes the indexes
	 * @return trttypo attribute
	 */
	public ElementaryRangeReference getTrttypoReference() {
		return trttypo.getReference();
	}
	
	/**
	 * Indexed getter for trttypo attribute.
	 * @param indexes the indexes
	 * @return trttypo attribute
	 */
	public String getTrttypo() {
		return trttypo.getValue();
	}
	
	/**
	 * Indexed setter for trttypo attribute.
	 * @param trttypo the new value of trttypo for given indexes
	 * @param indexes the indexes
	 */
	public void setTrttypo(String trttypo) {
		this.trttypo.setValue(trttypo);
	}
	
	/**
	 * Indexed getter for trtypdc attribute.
	 * @param indexes the indexes
	 * @return trtypdc attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdcReference(Integer... indexes) {
		return trtypdc.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdc attribute.
	 * @param indexes the indexes
	 * @return trtypdc attribute
	 */
	public String getItemFromTrtypdc(Integer... indexes) {
		return trtypdc.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdc attribute.
	 * @param trtypdc the new value of trtypdc for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdc(String trtypdc,Integer... indexes) {
		this.trtypdc.setIndexedValue(trtypdc,indexes);
	}
	
	/**
	 * Collection size getter for trtypdc attribute.
	 * @return  the collection size for attributetrtypdc
	 */
	public int getTrtypdcSize(){
		return trtypdc.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdc attribute.
	 * @param indexes the indexes
	 * @return trtypdc attribute
	 */
	public ElementaryRangeReference getTrtypdcReference() {
		return trtypdc.getReference();
	}
	
	/**
	 * Indexed getter for trtypdc attribute.
	 * @param indexes the indexes
	 * @return trtypdc attribute
	 */
	public String getTrtypdc() {
		return trtypdc.getValue();
	}
	
	/**
	 * Indexed setter for trtypdc attribute.
	 * @param trtypdc the new value of trtypdc for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdc(String trtypdc) {
		this.trtypdc.setValue(trtypdc);
	}
	
	/**
	 * Indexed getter for trtypdp attribute.
	 * @param indexes the indexes
	 * @return trtypdp attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdpReference(Integer... indexes) {
		return trtypdp.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdp attribute.
	 * @param indexes the indexes
	 * @return trtypdp attribute
	 */
	public String getItemFromTrtypdp(Integer... indexes) {
		return trtypdp.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdp attribute.
	 * @param trtypdp the new value of trtypdp for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdp(String trtypdp,Integer... indexes) {
		this.trtypdp.setIndexedValue(trtypdp,indexes);
	}
	
	/**
	 * Collection size getter for trtypdp attribute.
	 * @return  the collection size for attributetrtypdp
	 */
	public int getTrtypdpSize(){
		return trtypdp.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdp attribute.
	 * @param indexes the indexes
	 * @return trtypdp attribute
	 */
	public ElementaryRangeReference getTrtypdpReference() {
		return trtypdp.getReference();
	}
	
	/**
	 * Indexed getter for trtypdp attribute.
	 * @param indexes the indexes
	 * @return trtypdp attribute
	 */
	public String getTrtypdp() {
		return trtypdp.getValue();
	}
	
	/**
	 * Indexed setter for trtypdp attribute.
	 * @param trtypdp the new value of trtypdp for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdp(String trtypdp) {
		this.trtypdp.setValue(trtypdp);
	}
	
	/**
	 * Indexed getter for trtypdh attribute.
	 * @param indexes the indexes
	 * @return trtypdh attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdhReference(Integer... indexes) {
		return trtypdh.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdh attribute.
	 * @param indexes the indexes
	 * @return trtypdh attribute
	 */
	public String getItemFromTrtypdh(Integer... indexes) {
		return trtypdh.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdh attribute.
	 * @param trtypdh the new value of trtypdh for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdh(String trtypdh,Integer... indexes) {
		this.trtypdh.setIndexedValue(trtypdh,indexes);
	}
	
	/**
	 * Collection size getter for trtypdh attribute.
	 * @return  the collection size for attributetrtypdh
	 */
	public int getTrtypdhSize(){
		return trtypdh.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdh attribute.
	 * @param indexes the indexes
	 * @return trtypdh attribute
	 */
	public ElementaryRangeReference getTrtypdhReference() {
		return trtypdh.getReference();
	}
	
	/**
	 * Indexed getter for trtypdh attribute.
	 * @param indexes the indexes
	 * @return trtypdh attribute
	 */
	public String getTrtypdh() {
		return trtypdh.getValue();
	}
	
	/**
	 * Indexed setter for trtypdh attribute.
	 * @param trtypdh the new value of trtypdh for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdh(String trtypdh) {
		this.trtypdh.setValue(trtypdh);
	}
	
	/**
	 * Indexed getter for trtypdv attribute.
	 * @param indexes the indexes
	 * @return trtypdv attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdvReference(Integer... indexes) {
		return trtypdv.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdv attribute.
	 * @param indexes the indexes
	 * @return trtypdv attribute
	 */
	public String getItemFromTrtypdv(Integer... indexes) {
		return trtypdv.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdv attribute.
	 * @param trtypdv the new value of trtypdv for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdv(String trtypdv,Integer... indexes) {
		this.trtypdv.setIndexedValue(trtypdv,indexes);
	}
	
	/**
	 * Collection size getter for trtypdv attribute.
	 * @return  the collection size for attributetrtypdv
	 */
	public int getTrtypdvSize(){
		return trtypdv.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdv attribute.
	 * @param indexes the indexes
	 * @return trtypdv attribute
	 */
	public ElementaryRangeReference getTrtypdvReference() {
		return trtypdv.getReference();
	}
	
	/**
	 * Indexed getter for trtypdv attribute.
	 * @param indexes the indexes
	 * @return trtypdv attribute
	 */
	public String getTrtypdv() {
		return trtypdv.getValue();
	}
	
	/**
	 * Indexed setter for trtypdv attribute.
	 * @param trtypdv the new value of trtypdv for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdv(String trtypdv) {
		this.trtypdv.setValue(trtypdv);
	}
	
	/**
	 * Indexed getter for trtypdo attribute.
	 * @param indexes the indexes
	 * @return trtypdo attribute
	 */
	public ElementaryRangeReference getItemFromTrtypdoReference(Integer... indexes) {
		return trtypdo.getIndexedReference(indexes);
	}
	
	/**
	 * Indexed getter for trtypdo attribute.
	 * @param indexes the indexes
	 * @return trtypdo attribute
	 */
	public String getItemFromTrtypdo(Integer... indexes) {
		return trtypdo.getIndexedValue(indexes);
	}
	
	/**
	 * Indexed setter for trtypdo attribute.
	 * @param trtypdo the new value of trtypdo for given indexes
	 * @param indexes the indexes
	 */
	public void setItemFromTrtypdo(String trtypdo,Integer... indexes) {
		this.trtypdo.setIndexedValue(trtypdo,indexes);
	}
	
	/**
	 * Collection size getter for trtypdo attribute.
	 * @return  the collection size for attributetrtypdo
	 */
	public int getTrtypdoSize(){
		return trtypdo.getRepetition().getCount();
	}
	
	/**
	 * Indexed getter for trtypdo attribute.
	 * @param indexes the indexes
	 * @return trtypdo attribute
	 */
	public ElementaryRangeReference getTrtypdoReference() {
		return trtypdo.getReference();
	}
	
	/**
	 * Indexed getter for trtypdo attribute.
	 * @param indexes the indexes
	 * @return trtypdo attribute
	 */
	public String getTrtypdo() {
		return trtypdo.getValue();
	}
	
	/**
	 * Indexed setter for trtypdo attribute.
	 * @param trtypdo the new value of trtypdo for given indexes
	 * @param indexes the indexes
	 */
	public void setTrtypdo(String trtypdo) {
		this.trtypdo.setValue(trtypdo);
	}
	
}
