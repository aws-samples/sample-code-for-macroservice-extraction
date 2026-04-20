package com.company.app.copaus1c.business.model;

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
 * <p>About 'copau1ai' field, <br>uml entity: com.company.app.copaus1c.business.model.Copau1ai
 * <br></p>
 * 
 * <p>About 'copau1ao' field, <br>uml entity: com.company.app.copaus1c.business.model.Copau1ao
 * <br></p>
 * 
 * @see RecordEntity
 */
public class Group1 extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Union union = new Union(root);
	
	/**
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
	private final Group copau1ai = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(copau1ai,new AlphanumericType(12));
	private final Elementary trnnamel = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union1 = new Union(copau1ai);
	private final Elementary trnnamef = new Elementary(union1,new AlphanumericType(1));
	private final Group group = new Group(union1);
	private final Elementary trnnamea = new Elementary(group,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary trnnamei = new Elementary(copau1ai,new AlphanumericType(4));
	private final Elementary title01l = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union2 = new Union(copau1ai);
	private final Elementary title01f = new Elementary(union2,new AlphanumericType(1));
	private final Group group1 = new Group(union2);
	private final Elementary title01a = new Elementary(group1,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary title01i = new Elementary(copau1ai,new AlphanumericType(40));
	private final Elementary curdatel = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union3 = new Union(copau1ai);
	private final Elementary curdatef = new Elementary(union3,new AlphanumericType(1));
	private final Group group2 = new Group(union3);
	private final Elementary curdatea = new Elementary(group2,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary curdatei = new Elementary(copau1ai,new AlphanumericType(8));
	private final Elementary pgmnamel = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union4 = new Union(copau1ai);
	private final Elementary pgmnamef = new Elementary(union4,new AlphanumericType(1));
	private final Group group3 = new Group(union4);
	private final Elementary pgmnamea = new Elementary(group3,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler4 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary pgmnamei = new Elementary(copau1ai,new AlphanumericType(8));
	private final Elementary title02l = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union5 = new Union(copau1ai);
	private final Elementary title02f = new Elementary(union5,new AlphanumericType(1));
	private final Group group4 = new Group(union5);
	private final Elementary title02a = new Elementary(group4,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler5 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary title02i = new Elementary(copau1ai,new AlphanumericType(40));
	private final Elementary curtimel = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union6 = new Union(copau1ai);
	private final Elementary curtimef = new Elementary(union6,new AlphanumericType(1));
	private final Group group5 = new Group(union6);
	private final Elementary curtimea = new Elementary(group5,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler6 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary curtimei = new Elementary(copau1ai,new AlphanumericType(8));
	private final Elementary cardnuml = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union7 = new Union(copau1ai);
	private final Elementary cardnumf = new Elementary(union7,new AlphanumericType(1));
	private final Group group6 = new Group(union7);
	private final Elementary cardnuma = new Elementary(group6,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler7 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary cardnumi = new Elementary(copau1ai,new AlphanumericType(16));
	private final Elementary authdtl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union8 = new Union(copau1ai);
	private final Elementary authdtf = new Elementary(union8,new AlphanumericType(1));
	private final Group group7 = new Group(union8);
	private final Elementary authdta = new Elementary(group7,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler8 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authdti = new Elementary(copau1ai,new AlphanumericType(10));
	private final Elementary authtml = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union9 = new Union(copau1ai);
	private final Elementary authtmf = new Elementary(union9,new AlphanumericType(1));
	private final Group group8 = new Group(union9);
	private final Elementary authtma = new Elementary(group8,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler9 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authtmi = new Elementary(copau1ai,new AlphanumericType(10));
	private final Elementary authrspl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union10 = new Union(copau1ai);
	private final Elementary authrspf = new Elementary(union10,new AlphanumericType(1));
	private final Group group9 = new Group(union10);
	private final Elementary authrspa = new Elementary(group9,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler10 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authrspi = new Elementary(copau1ai,new AlphanumericType(1));
	private final Elementary authrsnl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union11 = new Union(copau1ai);
	private final Elementary authrsnf = new Elementary(union11,new AlphanumericType(1));
	private final Group group10 = new Group(union11);
	private final Elementary authrsna = new Elementary(group10,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler11 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authrsni = new Elementary(copau1ai,new AlphanumericType(20));
	private final Elementary authcdl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union12 = new Union(copau1ai);
	private final Elementary authcdf = new Elementary(union12,new AlphanumericType(1));
	private final Group group11 = new Group(union12);
	private final Elementary authcda = new Elementary(group11,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler12 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authcdi = new Elementary(copau1ai,new AlphanumericType(6));
	private final Elementary authamtl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union13 = new Union(copau1ai);
	private final Elementary authamtf = new Elementary(union13,new AlphanumericType(1));
	private final Group group12 = new Group(union13);
	private final Elementary authamta = new Elementary(group12,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler13 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authamti = new Elementary(copau1ai,new AlphanumericType(12));
	private final Elementary posemdl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union14 = new Union(copau1ai);
	private final Elementary posemdf = new Elementary(union14,new AlphanumericType(1));
	private final Group group13 = new Group(union14);
	private final Elementary posemda = new Elementary(group13,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler14 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary posemdi = new Elementary(copau1ai,new AlphanumericType(4));
	private final Elementary authsrcl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union15 = new Union(copau1ai);
	private final Elementary authsrcf = new Elementary(union15,new AlphanumericType(1));
	private final Group group14 = new Group(union15);
	private final Elementary authsrca = new Elementary(group14,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler15 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authsrci = new Elementary(copau1ai,new AlphanumericType(10));
	private final Elementary mcccdl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union16 = new Union(copau1ai);
	private final Elementary mcccdf = new Elementary(union16,new AlphanumericType(1));
	private final Group group15 = new Group(union16);
	private final Elementary mcccda = new Elementary(group15,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler16 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary mcccdi = new Elementary(copau1ai,new AlphanumericType(4));
	private final Elementary crdexpl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union17 = new Union(copau1ai);
	private final Elementary crdexpf = new Elementary(union17,new AlphanumericType(1));
	private final Group group16 = new Group(union17);
	private final Elementary crdexpa = new Elementary(group16,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler17 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary crdexpi = new Elementary(copau1ai,new AlphanumericType(5));
	private final Elementary authtypl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union18 = new Union(copau1ai);
	private final Elementary authtypf = new Elementary(union18,new AlphanumericType(1));
	private final Group group17 = new Group(union18);
	private final Elementary authtypa = new Elementary(group17,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler18 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authtypi = new Elementary(copau1ai,new AlphanumericType(14));
	private final Elementary trnidl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union19 = new Union(copau1ai);
	private final Elementary trnidf = new Elementary(union19,new AlphanumericType(1));
	private final Group group18 = new Group(union19);
	private final Elementary trnida = new Elementary(group18,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler19 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary trnidi = new Elementary(copau1ai,new AlphanumericType(15));
	private final Elementary authmtcl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union20 = new Union(copau1ai);
	private final Elementary authmtcf = new Elementary(union20,new AlphanumericType(1));
	private final Group group19 = new Group(union20);
	private final Elementary authmtca = new Elementary(group19,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler20 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authmtci = new Elementary(copau1ai,new AlphanumericType(1));
	private final Elementary authfrdl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union21 = new Union(copau1ai);
	private final Elementary authfrdf = new Elementary(union21,new AlphanumericType(1));
	private final Group group20 = new Group(union21);
	private final Elementary authfrda = new Elementary(group20,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler21 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary authfrdi = new Elementary(copau1ai,new AlphanumericType(10));
	private final Elementary mernamel = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union22 = new Union(copau1ai);
	private final Elementary mernamef = new Elementary(union22,new AlphanumericType(1));
	private final Group group21 = new Group(union22);
	private final Elementary mernamea = new Elementary(group21,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler22 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary mernamei = new Elementary(copau1ai,new AlphanumericType(25));
	private final Elementary meridl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union23 = new Union(copau1ai);
	private final Elementary meridf = new Elementary(union23,new AlphanumericType(1));
	private final Group group22 = new Group(union23);
	private final Elementary merida = new Elementary(group22,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler23 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary meridi = new Elementary(copau1ai,new AlphanumericType(15));
	private final Elementary mercityl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union24 = new Union(copau1ai);
	private final Elementary mercityf = new Elementary(union24,new AlphanumericType(1));
	private final Group group23 = new Group(union24);
	private final Elementary mercitya = new Elementary(group23,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler24 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary mercityi = new Elementary(copau1ai,new AlphanumericType(25));
	private final Elementary merstl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union25 = new Union(copau1ai);
	private final Elementary merstf = new Elementary(union25,new AlphanumericType(1));
	private final Group group24 = new Group(union25);
	private final Elementary mersta = new Elementary(group24,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler25 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary mersti = new Elementary(copau1ai,new AlphanumericType(2));
	private final Elementary merzipl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union26 = new Union(copau1ai);
	private final Elementary merzipf = new Elementary(union26,new AlphanumericType(1));
	private final Group group25 = new Group(union26);
	private final Elementary merzipa = new Elementary(group25,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler26 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary merzipi = new Elementary(copau1ai,new AlphanumericType(10));
	private final Elementary errmsgl = new Elementary(copau1ai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union27 = new Union(copau1ai);
	private final Elementary errmsgf = new Elementary(union27,new AlphanumericType(1));
	private final Group group26 = new Group(union27);
	private final Elementary errmsga = new Elementary(group26,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler27 = new Filler(copau1ai,new AlphanumericType(4));
	private final Elementary errmsgi = new Elementary(copau1ai,new AlphanumericType(78));
	private final Group copau1ao = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler28 = new Filler(copau1ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler29 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary trnnamec = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnnamep = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnnameh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnnamev = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnnameo = new Elementary(copau1ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler30 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary title01c = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title01p = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title01h = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title01v = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title01o = new Elementary(copau1ao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler31 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary curdatec = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curdatep = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curdateh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curdatev = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curdateo = new Elementary(copau1ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler32 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary pgmnamec = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary pgmnamep = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary pgmnameh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary pgmnamev = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary pgmnameo = new Elementary(copau1ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler33 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary title02c = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title02p = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title02h = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title02v = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary title02o = new Elementary(copau1ao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler34 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary curtimec = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curtimep = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curtimeh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curtimev = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary curtimeo = new Elementary(copau1ao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler35 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary cardnumc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary cardnump = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary cardnumh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary cardnumv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary cardnumo = new Elementary(copau1ao,new AlphanumericType(16));
	@SuppressWarnings("unused")
	private final Filler filler36 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authdtc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authdtp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authdth = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authdtv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authdto = new Elementary(copau1ao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler37 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authtmc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtmp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtmh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtmv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtmo = new Elementary(copau1ao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler38 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authrspc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrspp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrsph = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrspv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrspo = new Elementary(copau1ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler39 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authrsnc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrsnp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrsnh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrsnv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authrsno = new Elementary(copau1ao,new AlphanumericType(20));
	@SuppressWarnings("unused")
	private final Filler filler40 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authcdc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authcdp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authcdh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authcdv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authcdo = new Elementary(copau1ao,new AlphanumericType(6));
	@SuppressWarnings("unused")
	private final Filler filler41 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authamtc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authamtp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authamth = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authamtv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authamto = new Elementary(copau1ao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler42 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary posemdc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary posemdp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary posemdh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary posemdv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary posemdo = new Elementary(copau1ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler43 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authsrcc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authsrcp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authsrch = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authsrcv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authsrco = new Elementary(copau1ao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler44 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary mcccdc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mcccdp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mcccdh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mcccdv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mcccdo = new Elementary(copau1ao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler45 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary crdexpc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary crdexpp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary crdexph = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary crdexpv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary crdexpo = new Elementary(copau1ao,new AlphanumericType(5));
	@SuppressWarnings("unused")
	private final Filler filler46 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authtypc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtypp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtyph = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtypv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authtypo = new Elementary(copau1ao,new AlphanumericType(14));
	@SuppressWarnings("unused")
	private final Filler filler47 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary trnidc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnidp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnidh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnidv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary trnido = new Elementary(copau1ao,new AlphanumericType(15));
	@SuppressWarnings("unused")
	private final Filler filler48 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authmtcc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authmtcp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authmtch = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authmtcv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authmtco = new Elementary(copau1ao,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler49 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary authfrdc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authfrdp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authfrdh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authfrdv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary authfrdo = new Elementary(copau1ao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler50 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary mernamec = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mernamep = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mernameh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mernamev = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mernameo = new Elementary(copau1ao,new AlphanumericType(25));
	@SuppressWarnings("unused")
	private final Filler filler51 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary meridc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary meridp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary meridh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary meridv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary merido = new Elementary(copau1ao,new AlphanumericType(15));
	@SuppressWarnings("unused")
	private final Filler filler52 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary mercityc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mercityp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mercityh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mercityv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mercityo = new Elementary(copau1ao,new AlphanumericType(25));
	@SuppressWarnings("unused")
	private final Filler filler53 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary merstc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary merstp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mersth = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary merstv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary mersto = new Elementary(copau1ao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler54 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary merzipc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary merzipp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary merziph = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary merzipv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary merzipo = new Elementary(copau1ao,new AlphanumericType(10));
	@SuppressWarnings("unused")
	private final Filler filler55 = new Filler(copau1ao,new AlphanumericType(3));
	private final Elementary errmsgc = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary errmsgp = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary errmsgh = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary errmsgv = new Elementary(copau1ao,new AlphanumericType(1));
	private final Elementary errmsgo = new Elementary(copau1ao,new AlphanumericType(78));
	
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
	 * Gets the reference for attribute copau1ai.
	 * @return the copau1ai attribute reference
	 */
	public RangeReference getCopau1aiReference() {
		return copau1ai.getReference();
	}	
				
	/**
	 * Setter for copau1ai .
	 */
   	public void setCopau1ai(RangeReference reference) {
       	copau1ai.getReference().setBytes(reference.getBytes());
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
	 * Gets the reference for attribute cardnuml.
	 * @return the cardnuml attribute reference
	 */
	public ElementaryRangeReference getCardnumlReference() {
		return cardnuml.getReference();
	}

	/**
	 * Getter for cardnuml attribute.
	 * @return cardnuml attribute
	 */
	public int getCardnuml() {
		return cardnuml.getValue();
	}

	/**
	 * Setter for cardnuml attribute.
	 * @param cardnuml the new value of cardnuml
	 */
	public void setCardnuml(int cardnuml) {
		this.cardnuml.setValue(cardnuml);
	}
	/**
	 * Gets the reference for attribute cardnumf.
	 * @return the cardnumf attribute reference
	 */
	public ElementaryRangeReference getCardnumfReference() {
		return cardnumf.getReference();
	}

	/**
	 * Getter for cardnumf attribute.
	 * @return cardnumf attribute
	 */
	public String getCardnumf() {
		return cardnumf.getValue();
	}

	/**
	 * Setter for cardnumf attribute.
	 * @param cardnumf the new value of cardnumf
	 */
	public void setCardnumf(String cardnumf) {
		this.cardnumf.setValue(cardnumf);
	}
	/**
	 * Gets the reference for attribute cardnuma.
	 * @return the cardnuma attribute reference
	 */
	public ElementaryRangeReference getCardnumaReference() {
		return cardnuma.getReference();
	}

	/**
	 * Getter for cardnuma attribute.
	 * @return cardnuma attribute
	 */
	public String getCardnuma() {
		return cardnuma.getValue();
	}

	/**
	 * Setter for cardnuma attribute.
	 * @param cardnuma the new value of cardnuma
	 */
	public void setCardnuma(String cardnuma) {
		this.cardnuma.setValue(cardnuma);
	}
	/**
	 * Gets the reference for attribute cardnumi.
	 * @return the cardnumi attribute reference
	 */
	public ElementaryRangeReference getCardnumiReference() {
		return cardnumi.getReference();
	}

	/**
	 * Getter for cardnumi attribute.
	 * @return cardnumi attribute
	 */
	public String getCardnumi() {
		return cardnumi.getValue();
	}

	/**
	 * Setter for cardnumi attribute.
	 * @param cardnumi the new value of cardnumi
	 */
	public void setCardnumi(String cardnumi) {
		this.cardnumi.setValue(cardnumi);
	}
	/**
	 * Gets the reference for attribute authdtl.
	 * @return the authdtl attribute reference
	 */
	public ElementaryRangeReference getAuthdtlReference() {
		return authdtl.getReference();
	}

	/**
	 * Getter for authdtl attribute.
	 * @return authdtl attribute
	 */
	public int getAuthdtl() {
		return authdtl.getValue();
	}

	/**
	 * Setter for authdtl attribute.
	 * @param authdtl the new value of authdtl
	 */
	public void setAuthdtl(int authdtl) {
		this.authdtl.setValue(authdtl);
	}
	/**
	 * Gets the reference for attribute authdtf.
	 * @return the authdtf attribute reference
	 */
	public ElementaryRangeReference getAuthdtfReference() {
		return authdtf.getReference();
	}

	/**
	 * Getter for authdtf attribute.
	 * @return authdtf attribute
	 */
	public String getAuthdtf() {
		return authdtf.getValue();
	}

	/**
	 * Setter for authdtf attribute.
	 * @param authdtf the new value of authdtf
	 */
	public void setAuthdtf(String authdtf) {
		this.authdtf.setValue(authdtf);
	}
	/**
	 * Gets the reference for attribute authdta.
	 * @return the authdta attribute reference
	 */
	public ElementaryRangeReference getAuthdtaReference() {
		return authdta.getReference();
	}

	/**
	 * Getter for authdta attribute.
	 * @return authdta attribute
	 */
	public String getAuthdta() {
		return authdta.getValue();
	}

	/**
	 * Setter for authdta attribute.
	 * @param authdta the new value of authdta
	 */
	public void setAuthdta(String authdta) {
		this.authdta.setValue(authdta);
	}
	/**
	 * Gets the reference for attribute authdti.
	 * @return the authdti attribute reference
	 */
	public ElementaryRangeReference getAuthdtiReference() {
		return authdti.getReference();
	}

	/**
	 * Getter for authdti attribute.
	 * @return authdti attribute
	 */
	public String getAuthdti() {
		return authdti.getValue();
	}

	/**
	 * Setter for authdti attribute.
	 * @param authdti the new value of authdti
	 */
	public void setAuthdti(String authdti) {
		this.authdti.setValue(authdti);
	}
	/**
	 * Gets the reference for attribute authtml.
	 * @return the authtml attribute reference
	 */
	public ElementaryRangeReference getAuthtmlReference() {
		return authtml.getReference();
	}

	/**
	 * Getter for authtml attribute.
	 * @return authtml attribute
	 */
	public int getAuthtml() {
		return authtml.getValue();
	}

	/**
	 * Setter for authtml attribute.
	 * @param authtml the new value of authtml
	 */
	public void setAuthtml(int authtml) {
		this.authtml.setValue(authtml);
	}
	/**
	 * Gets the reference for attribute authtmf.
	 * @return the authtmf attribute reference
	 */
	public ElementaryRangeReference getAuthtmfReference() {
		return authtmf.getReference();
	}

	/**
	 * Getter for authtmf attribute.
	 * @return authtmf attribute
	 */
	public String getAuthtmf() {
		return authtmf.getValue();
	}

	/**
	 * Setter for authtmf attribute.
	 * @param authtmf the new value of authtmf
	 */
	public void setAuthtmf(String authtmf) {
		this.authtmf.setValue(authtmf);
	}
	/**
	 * Gets the reference for attribute authtma.
	 * @return the authtma attribute reference
	 */
	public ElementaryRangeReference getAuthtmaReference() {
		return authtma.getReference();
	}

	/**
	 * Getter for authtma attribute.
	 * @return authtma attribute
	 */
	public String getAuthtma() {
		return authtma.getValue();
	}

	/**
	 * Setter for authtma attribute.
	 * @param authtma the new value of authtma
	 */
	public void setAuthtma(String authtma) {
		this.authtma.setValue(authtma);
	}
	/**
	 * Gets the reference for attribute authtmi.
	 * @return the authtmi attribute reference
	 */
	public ElementaryRangeReference getAuthtmiReference() {
		return authtmi.getReference();
	}

	/**
	 * Getter for authtmi attribute.
	 * @return authtmi attribute
	 */
	public String getAuthtmi() {
		return authtmi.getValue();
	}

	/**
	 * Setter for authtmi attribute.
	 * @param authtmi the new value of authtmi
	 */
	public void setAuthtmi(String authtmi) {
		this.authtmi.setValue(authtmi);
	}
	/**
	 * Gets the reference for attribute authrspl.
	 * @return the authrspl attribute reference
	 */
	public ElementaryRangeReference getAuthrsplReference() {
		return authrspl.getReference();
	}

	/**
	 * Getter for authrspl attribute.
	 * @return authrspl attribute
	 */
	public int getAuthrspl() {
		return authrspl.getValue();
	}

	/**
	 * Setter for authrspl attribute.
	 * @param authrspl the new value of authrspl
	 */
	public void setAuthrspl(int authrspl) {
		this.authrspl.setValue(authrspl);
	}
	/**
	 * Gets the reference for attribute authrspf.
	 * @return the authrspf attribute reference
	 */
	public ElementaryRangeReference getAuthrspfReference() {
		return authrspf.getReference();
	}

	/**
	 * Getter for authrspf attribute.
	 * @return authrspf attribute
	 */
	public String getAuthrspf() {
		return authrspf.getValue();
	}

	/**
	 * Setter for authrspf attribute.
	 * @param authrspf the new value of authrspf
	 */
	public void setAuthrspf(String authrspf) {
		this.authrspf.setValue(authrspf);
	}
	/**
	 * Gets the reference for attribute authrspa.
	 * @return the authrspa attribute reference
	 */
	public ElementaryRangeReference getAuthrspaReference() {
		return authrspa.getReference();
	}

	/**
	 * Getter for authrspa attribute.
	 * @return authrspa attribute
	 */
	public String getAuthrspa() {
		return authrspa.getValue();
	}

	/**
	 * Setter for authrspa attribute.
	 * @param authrspa the new value of authrspa
	 */
	public void setAuthrspa(String authrspa) {
		this.authrspa.setValue(authrspa);
	}
	/**
	 * Gets the reference for attribute authrspi.
	 * @return the authrspi attribute reference
	 */
	public ElementaryRangeReference getAuthrspiReference() {
		return authrspi.getReference();
	}

	/**
	 * Getter for authrspi attribute.
	 * @return authrspi attribute
	 */
	public String getAuthrspi() {
		return authrspi.getValue();
	}

	/**
	 * Setter for authrspi attribute.
	 * @param authrspi the new value of authrspi
	 */
	public void setAuthrspi(String authrspi) {
		this.authrspi.setValue(authrspi);
	}
	/**
	 * Gets the reference for attribute authrsnl.
	 * @return the authrsnl attribute reference
	 */
	public ElementaryRangeReference getAuthrsnlReference() {
		return authrsnl.getReference();
	}

	/**
	 * Getter for authrsnl attribute.
	 * @return authrsnl attribute
	 */
	public int getAuthrsnl() {
		return authrsnl.getValue();
	}

	/**
	 * Setter for authrsnl attribute.
	 * @param authrsnl the new value of authrsnl
	 */
	public void setAuthrsnl(int authrsnl) {
		this.authrsnl.setValue(authrsnl);
	}
	/**
	 * Gets the reference for attribute authrsnf.
	 * @return the authrsnf attribute reference
	 */
	public ElementaryRangeReference getAuthrsnfReference() {
		return authrsnf.getReference();
	}

	/**
	 * Getter for authrsnf attribute.
	 * @return authrsnf attribute
	 */
	public String getAuthrsnf() {
		return authrsnf.getValue();
	}

	/**
	 * Setter for authrsnf attribute.
	 * @param authrsnf the new value of authrsnf
	 */
	public void setAuthrsnf(String authrsnf) {
		this.authrsnf.setValue(authrsnf);
	}
	/**
	 * Gets the reference for attribute authrsna.
	 * @return the authrsna attribute reference
	 */
	public ElementaryRangeReference getAuthrsnaReference() {
		return authrsna.getReference();
	}

	/**
	 * Getter for authrsna attribute.
	 * @return authrsna attribute
	 */
	public String getAuthrsna() {
		return authrsna.getValue();
	}

	/**
	 * Setter for authrsna attribute.
	 * @param authrsna the new value of authrsna
	 */
	public void setAuthrsna(String authrsna) {
		this.authrsna.setValue(authrsna);
	}
	/**
	 * Gets the reference for attribute authrsni.
	 * @return the authrsni attribute reference
	 */
	public ElementaryRangeReference getAuthrsniReference() {
		return authrsni.getReference();
	}

	/**
	 * Getter for authrsni attribute.
	 * @return authrsni attribute
	 */
	public String getAuthrsni() {
		return authrsni.getValue();
	}

	/**
	 * Setter for authrsni attribute.
	 * @param authrsni the new value of authrsni
	 */
	public void setAuthrsni(String authrsni) {
		this.authrsni.setValue(authrsni);
	}
	/**
	 * Gets the reference for attribute authcdl.
	 * @return the authcdl attribute reference
	 */
	public ElementaryRangeReference getAuthcdlReference() {
		return authcdl.getReference();
	}

	/**
	 * Getter for authcdl attribute.
	 * @return authcdl attribute
	 */
	public int getAuthcdl() {
		return authcdl.getValue();
	}

	/**
	 * Setter for authcdl attribute.
	 * @param authcdl the new value of authcdl
	 */
	public void setAuthcdl(int authcdl) {
		this.authcdl.setValue(authcdl);
	}
	/**
	 * Gets the reference for attribute authcdf.
	 * @return the authcdf attribute reference
	 */
	public ElementaryRangeReference getAuthcdfReference() {
		return authcdf.getReference();
	}

	/**
	 * Getter for authcdf attribute.
	 * @return authcdf attribute
	 */
	public String getAuthcdf() {
		return authcdf.getValue();
	}

	/**
	 * Setter for authcdf attribute.
	 * @param authcdf the new value of authcdf
	 */
	public void setAuthcdf(String authcdf) {
		this.authcdf.setValue(authcdf);
	}
	/**
	 * Gets the reference for attribute authcda.
	 * @return the authcda attribute reference
	 */
	public ElementaryRangeReference getAuthcdaReference() {
		return authcda.getReference();
	}

	/**
	 * Getter for authcda attribute.
	 * @return authcda attribute
	 */
	public String getAuthcda() {
		return authcda.getValue();
	}

	/**
	 * Setter for authcda attribute.
	 * @param authcda the new value of authcda
	 */
	public void setAuthcda(String authcda) {
		this.authcda.setValue(authcda);
	}
	/**
	 * Gets the reference for attribute authcdi.
	 * @return the authcdi attribute reference
	 */
	public ElementaryRangeReference getAuthcdiReference() {
		return authcdi.getReference();
	}

	/**
	 * Getter for authcdi attribute.
	 * @return authcdi attribute
	 */
	public String getAuthcdi() {
		return authcdi.getValue();
	}

	/**
	 * Setter for authcdi attribute.
	 * @param authcdi the new value of authcdi
	 */
	public void setAuthcdi(String authcdi) {
		this.authcdi.setValue(authcdi);
	}
	/**
	 * Gets the reference for attribute authamtl.
	 * @return the authamtl attribute reference
	 */
	public ElementaryRangeReference getAuthamtlReference() {
		return authamtl.getReference();
	}

	/**
	 * Getter for authamtl attribute.
	 * @return authamtl attribute
	 */
	public int getAuthamtl() {
		return authamtl.getValue();
	}

	/**
	 * Setter for authamtl attribute.
	 * @param authamtl the new value of authamtl
	 */
	public void setAuthamtl(int authamtl) {
		this.authamtl.setValue(authamtl);
	}
	/**
	 * Gets the reference for attribute authamtf.
	 * @return the authamtf attribute reference
	 */
	public ElementaryRangeReference getAuthamtfReference() {
		return authamtf.getReference();
	}

	/**
	 * Getter for authamtf attribute.
	 * @return authamtf attribute
	 */
	public String getAuthamtf() {
		return authamtf.getValue();
	}

	/**
	 * Setter for authamtf attribute.
	 * @param authamtf the new value of authamtf
	 */
	public void setAuthamtf(String authamtf) {
		this.authamtf.setValue(authamtf);
	}
	/**
	 * Gets the reference for attribute authamta.
	 * @return the authamta attribute reference
	 */
	public ElementaryRangeReference getAuthamtaReference() {
		return authamta.getReference();
	}

	/**
	 * Getter for authamta attribute.
	 * @return authamta attribute
	 */
	public String getAuthamta() {
		return authamta.getValue();
	}

	/**
	 * Setter for authamta attribute.
	 * @param authamta the new value of authamta
	 */
	public void setAuthamta(String authamta) {
		this.authamta.setValue(authamta);
	}
	/**
	 * Gets the reference for attribute authamti.
	 * @return the authamti attribute reference
	 */
	public ElementaryRangeReference getAuthamtiReference() {
		return authamti.getReference();
	}

	/**
	 * Getter for authamti attribute.
	 * @return authamti attribute
	 */
	public String getAuthamti() {
		return authamti.getValue();
	}

	/**
	 * Setter for authamti attribute.
	 * @param authamti the new value of authamti
	 */
	public void setAuthamti(String authamti) {
		this.authamti.setValue(authamti);
	}
	/**
	 * Gets the reference for attribute posemdl.
	 * @return the posemdl attribute reference
	 */
	public ElementaryRangeReference getPosemdlReference() {
		return posemdl.getReference();
	}

	/**
	 * Getter for posemdl attribute.
	 * @return posemdl attribute
	 */
	public int getPosemdl() {
		return posemdl.getValue();
	}

	/**
	 * Setter for posemdl attribute.
	 * @param posemdl the new value of posemdl
	 */
	public void setPosemdl(int posemdl) {
		this.posemdl.setValue(posemdl);
	}
	/**
	 * Gets the reference for attribute posemdf.
	 * @return the posemdf attribute reference
	 */
	public ElementaryRangeReference getPosemdfReference() {
		return posemdf.getReference();
	}

	/**
	 * Getter for posemdf attribute.
	 * @return posemdf attribute
	 */
	public String getPosemdf() {
		return posemdf.getValue();
	}

	/**
	 * Setter for posemdf attribute.
	 * @param posemdf the new value of posemdf
	 */
	public void setPosemdf(String posemdf) {
		this.posemdf.setValue(posemdf);
	}
	/**
	 * Gets the reference for attribute posemda.
	 * @return the posemda attribute reference
	 */
	public ElementaryRangeReference getPosemdaReference() {
		return posemda.getReference();
	}

	/**
	 * Getter for posemda attribute.
	 * @return posemda attribute
	 */
	public String getPosemda() {
		return posemda.getValue();
	}

	/**
	 * Setter for posemda attribute.
	 * @param posemda the new value of posemda
	 */
	public void setPosemda(String posemda) {
		this.posemda.setValue(posemda);
	}
	/**
	 * Gets the reference for attribute posemdi.
	 * @return the posemdi attribute reference
	 */
	public ElementaryRangeReference getPosemdiReference() {
		return posemdi.getReference();
	}

	/**
	 * Getter for posemdi attribute.
	 * @return posemdi attribute
	 */
	public String getPosemdi() {
		return posemdi.getValue();
	}

	/**
	 * Setter for posemdi attribute.
	 * @param posemdi the new value of posemdi
	 */
	public void setPosemdi(String posemdi) {
		this.posemdi.setValue(posemdi);
	}
	/**
	 * Gets the reference for attribute authsrcl.
	 * @return the authsrcl attribute reference
	 */
	public ElementaryRangeReference getAuthsrclReference() {
		return authsrcl.getReference();
	}

	/**
	 * Getter for authsrcl attribute.
	 * @return authsrcl attribute
	 */
	public int getAuthsrcl() {
		return authsrcl.getValue();
	}

	/**
	 * Setter for authsrcl attribute.
	 * @param authsrcl the new value of authsrcl
	 */
	public void setAuthsrcl(int authsrcl) {
		this.authsrcl.setValue(authsrcl);
	}
	/**
	 * Gets the reference for attribute authsrcf.
	 * @return the authsrcf attribute reference
	 */
	public ElementaryRangeReference getAuthsrcfReference() {
		return authsrcf.getReference();
	}

	/**
	 * Getter for authsrcf attribute.
	 * @return authsrcf attribute
	 */
	public String getAuthsrcf() {
		return authsrcf.getValue();
	}

	/**
	 * Setter for authsrcf attribute.
	 * @param authsrcf the new value of authsrcf
	 */
	public void setAuthsrcf(String authsrcf) {
		this.authsrcf.setValue(authsrcf);
	}
	/**
	 * Gets the reference for attribute authsrca.
	 * @return the authsrca attribute reference
	 */
	public ElementaryRangeReference getAuthsrcaReference() {
		return authsrca.getReference();
	}

	/**
	 * Getter for authsrca attribute.
	 * @return authsrca attribute
	 */
	public String getAuthsrca() {
		return authsrca.getValue();
	}

	/**
	 * Setter for authsrca attribute.
	 * @param authsrca the new value of authsrca
	 */
	public void setAuthsrca(String authsrca) {
		this.authsrca.setValue(authsrca);
	}
	/**
	 * Gets the reference for attribute authsrci.
	 * @return the authsrci attribute reference
	 */
	public ElementaryRangeReference getAuthsrciReference() {
		return authsrci.getReference();
	}

	/**
	 * Getter for authsrci attribute.
	 * @return authsrci attribute
	 */
	public String getAuthsrci() {
		return authsrci.getValue();
	}

	/**
	 * Setter for authsrci attribute.
	 * @param authsrci the new value of authsrci
	 */
	public void setAuthsrci(String authsrci) {
		this.authsrci.setValue(authsrci);
	}
	/**
	 * Gets the reference for attribute mcccdl.
	 * @return the mcccdl attribute reference
	 */
	public ElementaryRangeReference getMcccdlReference() {
		return mcccdl.getReference();
	}

	/**
	 * Getter for mcccdl attribute.
	 * @return mcccdl attribute
	 */
	public int getMcccdl() {
		return mcccdl.getValue();
	}

	/**
	 * Setter for mcccdl attribute.
	 * @param mcccdl the new value of mcccdl
	 */
	public void setMcccdl(int mcccdl) {
		this.mcccdl.setValue(mcccdl);
	}
	/**
	 * Gets the reference for attribute mcccdf.
	 * @return the mcccdf attribute reference
	 */
	public ElementaryRangeReference getMcccdfReference() {
		return mcccdf.getReference();
	}

	/**
	 * Getter for mcccdf attribute.
	 * @return mcccdf attribute
	 */
	public String getMcccdf() {
		return mcccdf.getValue();
	}

	/**
	 * Setter for mcccdf attribute.
	 * @param mcccdf the new value of mcccdf
	 */
	public void setMcccdf(String mcccdf) {
		this.mcccdf.setValue(mcccdf);
	}
	/**
	 * Gets the reference for attribute mcccda.
	 * @return the mcccda attribute reference
	 */
	public ElementaryRangeReference getMcccdaReference() {
		return mcccda.getReference();
	}

	/**
	 * Getter for mcccda attribute.
	 * @return mcccda attribute
	 */
	public String getMcccda() {
		return mcccda.getValue();
	}

	/**
	 * Setter for mcccda attribute.
	 * @param mcccda the new value of mcccda
	 */
	public void setMcccda(String mcccda) {
		this.mcccda.setValue(mcccda);
	}
	/**
	 * Gets the reference for attribute mcccdi.
	 * @return the mcccdi attribute reference
	 */
	public ElementaryRangeReference getMcccdiReference() {
		return mcccdi.getReference();
	}

	/**
	 * Getter for mcccdi attribute.
	 * @return mcccdi attribute
	 */
	public String getMcccdi() {
		return mcccdi.getValue();
	}

	/**
	 * Setter for mcccdi attribute.
	 * @param mcccdi the new value of mcccdi
	 */
	public void setMcccdi(String mcccdi) {
		this.mcccdi.setValue(mcccdi);
	}
	/**
	 * Gets the reference for attribute crdexpl.
	 * @return the crdexpl attribute reference
	 */
	public ElementaryRangeReference getCrdexplReference() {
		return crdexpl.getReference();
	}

	/**
	 * Getter for crdexpl attribute.
	 * @return crdexpl attribute
	 */
	public int getCrdexpl() {
		return crdexpl.getValue();
	}

	/**
	 * Setter for crdexpl attribute.
	 * @param crdexpl the new value of crdexpl
	 */
	public void setCrdexpl(int crdexpl) {
		this.crdexpl.setValue(crdexpl);
	}
	/**
	 * Gets the reference for attribute crdexpf.
	 * @return the crdexpf attribute reference
	 */
	public ElementaryRangeReference getCrdexpfReference() {
		return crdexpf.getReference();
	}

	/**
	 * Getter for crdexpf attribute.
	 * @return crdexpf attribute
	 */
	public String getCrdexpf() {
		return crdexpf.getValue();
	}

	/**
	 * Setter for crdexpf attribute.
	 * @param crdexpf the new value of crdexpf
	 */
	public void setCrdexpf(String crdexpf) {
		this.crdexpf.setValue(crdexpf);
	}
	/**
	 * Gets the reference for attribute crdexpa.
	 * @return the crdexpa attribute reference
	 */
	public ElementaryRangeReference getCrdexpaReference() {
		return crdexpa.getReference();
	}

	/**
	 * Getter for crdexpa attribute.
	 * @return crdexpa attribute
	 */
	public String getCrdexpa() {
		return crdexpa.getValue();
	}

	/**
	 * Setter for crdexpa attribute.
	 * @param crdexpa the new value of crdexpa
	 */
	public void setCrdexpa(String crdexpa) {
		this.crdexpa.setValue(crdexpa);
	}
	/**
	 * Gets the reference for attribute crdexpi.
	 * @return the crdexpi attribute reference
	 */
	public ElementaryRangeReference getCrdexpiReference() {
		return crdexpi.getReference();
	}

	/**
	 * Getter for crdexpi attribute.
	 * @return crdexpi attribute
	 */
	public String getCrdexpi() {
		return crdexpi.getValue();
	}

	/**
	 * Setter for crdexpi attribute.
	 * @param crdexpi the new value of crdexpi
	 */
	public void setCrdexpi(String crdexpi) {
		this.crdexpi.setValue(crdexpi);
	}
	/**
	 * Gets the reference for attribute authtypl.
	 * @return the authtypl attribute reference
	 */
	public ElementaryRangeReference getAuthtyplReference() {
		return authtypl.getReference();
	}

	/**
	 * Getter for authtypl attribute.
	 * @return authtypl attribute
	 */
	public int getAuthtypl() {
		return authtypl.getValue();
	}

	/**
	 * Setter for authtypl attribute.
	 * @param authtypl the new value of authtypl
	 */
	public void setAuthtypl(int authtypl) {
		this.authtypl.setValue(authtypl);
	}
	/**
	 * Gets the reference for attribute authtypf.
	 * @return the authtypf attribute reference
	 */
	public ElementaryRangeReference getAuthtypfReference() {
		return authtypf.getReference();
	}

	/**
	 * Getter for authtypf attribute.
	 * @return authtypf attribute
	 */
	public String getAuthtypf() {
		return authtypf.getValue();
	}

	/**
	 * Setter for authtypf attribute.
	 * @param authtypf the new value of authtypf
	 */
	public void setAuthtypf(String authtypf) {
		this.authtypf.setValue(authtypf);
	}
	/**
	 * Gets the reference for attribute authtypa.
	 * @return the authtypa attribute reference
	 */
	public ElementaryRangeReference getAuthtypaReference() {
		return authtypa.getReference();
	}

	/**
	 * Getter for authtypa attribute.
	 * @return authtypa attribute
	 */
	public String getAuthtypa() {
		return authtypa.getValue();
	}

	/**
	 * Setter for authtypa attribute.
	 * @param authtypa the new value of authtypa
	 */
	public void setAuthtypa(String authtypa) {
		this.authtypa.setValue(authtypa);
	}
	/**
	 * Gets the reference for attribute authtypi.
	 * @return the authtypi attribute reference
	 */
	public ElementaryRangeReference getAuthtypiReference() {
		return authtypi.getReference();
	}

	/**
	 * Getter for authtypi attribute.
	 * @return authtypi attribute
	 */
	public String getAuthtypi() {
		return authtypi.getValue();
	}

	/**
	 * Setter for authtypi attribute.
	 * @param authtypi the new value of authtypi
	 */
	public void setAuthtypi(String authtypi) {
		this.authtypi.setValue(authtypi);
	}
	/**
	 * Gets the reference for attribute trnidl.
	 * @return the trnidl attribute reference
	 */
	public ElementaryRangeReference getTrnidlReference() {
		return trnidl.getReference();
	}

	/**
	 * Getter for trnidl attribute.
	 * @return trnidl attribute
	 */
	public int getTrnidl() {
		return trnidl.getValue();
	}

	/**
	 * Setter for trnidl attribute.
	 * @param trnidl the new value of trnidl
	 */
	public void setTrnidl(int trnidl) {
		this.trnidl.setValue(trnidl);
	}
	/**
	 * Gets the reference for attribute trnidf.
	 * @return the trnidf attribute reference
	 */
	public ElementaryRangeReference getTrnidfReference() {
		return trnidf.getReference();
	}

	/**
	 * Getter for trnidf attribute.
	 * @return trnidf attribute
	 */
	public String getTrnidf() {
		return trnidf.getValue();
	}

	/**
	 * Setter for trnidf attribute.
	 * @param trnidf the new value of trnidf
	 */
	public void setTrnidf(String trnidf) {
		this.trnidf.setValue(trnidf);
	}
	/**
	 * Gets the reference for attribute trnida.
	 * @return the trnida attribute reference
	 */
	public ElementaryRangeReference getTrnidaReference() {
		return trnida.getReference();
	}

	/**
	 * Getter for trnida attribute.
	 * @return trnida attribute
	 */
	public String getTrnida() {
		return trnida.getValue();
	}

	/**
	 * Setter for trnida attribute.
	 * @param trnida the new value of trnida
	 */
	public void setTrnida(String trnida) {
		this.trnida.setValue(trnida);
	}
	/**
	 * Gets the reference for attribute trnidi.
	 * @return the trnidi attribute reference
	 */
	public ElementaryRangeReference getTrnidiReference() {
		return trnidi.getReference();
	}

	/**
	 * Getter for trnidi attribute.
	 * @return trnidi attribute
	 */
	public String getTrnidi() {
		return trnidi.getValue();
	}

	/**
	 * Setter for trnidi attribute.
	 * @param trnidi the new value of trnidi
	 */
	public void setTrnidi(String trnidi) {
		this.trnidi.setValue(trnidi);
	}
	/**
	 * Gets the reference for attribute authmtcl.
	 * @return the authmtcl attribute reference
	 */
	public ElementaryRangeReference getAuthmtclReference() {
		return authmtcl.getReference();
	}

	/**
	 * Getter for authmtcl attribute.
	 * @return authmtcl attribute
	 */
	public int getAuthmtcl() {
		return authmtcl.getValue();
	}

	/**
	 * Setter for authmtcl attribute.
	 * @param authmtcl the new value of authmtcl
	 */
	public void setAuthmtcl(int authmtcl) {
		this.authmtcl.setValue(authmtcl);
	}
	/**
	 * Gets the reference for attribute authmtcf.
	 * @return the authmtcf attribute reference
	 */
	public ElementaryRangeReference getAuthmtcfReference() {
		return authmtcf.getReference();
	}

	/**
	 * Getter for authmtcf attribute.
	 * @return authmtcf attribute
	 */
	public String getAuthmtcf() {
		return authmtcf.getValue();
	}

	/**
	 * Setter for authmtcf attribute.
	 * @param authmtcf the new value of authmtcf
	 */
	public void setAuthmtcf(String authmtcf) {
		this.authmtcf.setValue(authmtcf);
	}
	/**
	 * Gets the reference for attribute authmtca.
	 * @return the authmtca attribute reference
	 */
	public ElementaryRangeReference getAuthmtcaReference() {
		return authmtca.getReference();
	}

	/**
	 * Getter for authmtca attribute.
	 * @return authmtca attribute
	 */
	public String getAuthmtca() {
		return authmtca.getValue();
	}

	/**
	 * Setter for authmtca attribute.
	 * @param authmtca the new value of authmtca
	 */
	public void setAuthmtca(String authmtca) {
		this.authmtca.setValue(authmtca);
	}
	/**
	 * Gets the reference for attribute authmtci.
	 * @return the authmtci attribute reference
	 */
	public ElementaryRangeReference getAuthmtciReference() {
		return authmtci.getReference();
	}

	/**
	 * Getter for authmtci attribute.
	 * @return authmtci attribute
	 */
	public String getAuthmtci() {
		return authmtci.getValue();
	}

	/**
	 * Setter for authmtci attribute.
	 * @param authmtci the new value of authmtci
	 */
	public void setAuthmtci(String authmtci) {
		this.authmtci.setValue(authmtci);
	}
	/**
	 * Gets the reference for attribute authfrdl.
	 * @return the authfrdl attribute reference
	 */
	public ElementaryRangeReference getAuthfrdlReference() {
		return authfrdl.getReference();
	}

	/**
	 * Getter for authfrdl attribute.
	 * @return authfrdl attribute
	 */
	public int getAuthfrdl() {
		return authfrdl.getValue();
	}

	/**
	 * Setter for authfrdl attribute.
	 * @param authfrdl the new value of authfrdl
	 */
	public void setAuthfrdl(int authfrdl) {
		this.authfrdl.setValue(authfrdl);
	}
	/**
	 * Gets the reference for attribute authfrdf.
	 * @return the authfrdf attribute reference
	 */
	public ElementaryRangeReference getAuthfrdfReference() {
		return authfrdf.getReference();
	}

	/**
	 * Getter for authfrdf attribute.
	 * @return authfrdf attribute
	 */
	public String getAuthfrdf() {
		return authfrdf.getValue();
	}

	/**
	 * Setter for authfrdf attribute.
	 * @param authfrdf the new value of authfrdf
	 */
	public void setAuthfrdf(String authfrdf) {
		this.authfrdf.setValue(authfrdf);
	}
	/**
	 * Gets the reference for attribute authfrda.
	 * @return the authfrda attribute reference
	 */
	public ElementaryRangeReference getAuthfrdaReference() {
		return authfrda.getReference();
	}

	/**
	 * Getter for authfrda attribute.
	 * @return authfrda attribute
	 */
	public String getAuthfrda() {
		return authfrda.getValue();
	}

	/**
	 * Setter for authfrda attribute.
	 * @param authfrda the new value of authfrda
	 */
	public void setAuthfrda(String authfrda) {
		this.authfrda.setValue(authfrda);
	}
	/**
	 * Gets the reference for attribute authfrdi.
	 * @return the authfrdi attribute reference
	 */
	public ElementaryRangeReference getAuthfrdiReference() {
		return authfrdi.getReference();
	}

	/**
	 * Getter for authfrdi attribute.
	 * @return authfrdi attribute
	 */
	public String getAuthfrdi() {
		return authfrdi.getValue();
	}

	/**
	 * Setter for authfrdi attribute.
	 * @param authfrdi the new value of authfrdi
	 */
	public void setAuthfrdi(String authfrdi) {
		this.authfrdi.setValue(authfrdi);
	}
	/**
	 * Gets the reference for attribute mernamel.
	 * @return the mernamel attribute reference
	 */
	public ElementaryRangeReference getMernamelReference() {
		return mernamel.getReference();
	}

	/**
	 * Getter for mernamel attribute.
	 * @return mernamel attribute
	 */
	public int getMernamel() {
		return mernamel.getValue();
	}

	/**
	 * Setter for mernamel attribute.
	 * @param mernamel the new value of mernamel
	 */
	public void setMernamel(int mernamel) {
		this.mernamel.setValue(mernamel);
	}
	/**
	 * Gets the reference for attribute mernamef.
	 * @return the mernamef attribute reference
	 */
	public ElementaryRangeReference getMernamefReference() {
		return mernamef.getReference();
	}

	/**
	 * Getter for mernamef attribute.
	 * @return mernamef attribute
	 */
	public String getMernamef() {
		return mernamef.getValue();
	}

	/**
	 * Setter for mernamef attribute.
	 * @param mernamef the new value of mernamef
	 */
	public void setMernamef(String mernamef) {
		this.mernamef.setValue(mernamef);
	}
	/**
	 * Gets the reference for attribute mernamea.
	 * @return the mernamea attribute reference
	 */
	public ElementaryRangeReference getMernameaReference() {
		return mernamea.getReference();
	}

	/**
	 * Getter for mernamea attribute.
	 * @return mernamea attribute
	 */
	public String getMernamea() {
		return mernamea.getValue();
	}

	/**
	 * Setter for mernamea attribute.
	 * @param mernamea the new value of mernamea
	 */
	public void setMernamea(String mernamea) {
		this.mernamea.setValue(mernamea);
	}
	/**
	 * Gets the reference for attribute mernamei.
	 * @return the mernamei attribute reference
	 */
	public ElementaryRangeReference getMernameiReference() {
		return mernamei.getReference();
	}

	/**
	 * Getter for mernamei attribute.
	 * @return mernamei attribute
	 */
	public String getMernamei() {
		return mernamei.getValue();
	}

	/**
	 * Setter for mernamei attribute.
	 * @param mernamei the new value of mernamei
	 */
	public void setMernamei(String mernamei) {
		this.mernamei.setValue(mernamei);
	}
	/**
	 * Gets the reference for attribute meridl.
	 * @return the meridl attribute reference
	 */
	public ElementaryRangeReference getMeridlReference() {
		return meridl.getReference();
	}

	/**
	 * Getter for meridl attribute.
	 * @return meridl attribute
	 */
	public int getMeridl() {
		return meridl.getValue();
	}

	/**
	 * Setter for meridl attribute.
	 * @param meridl the new value of meridl
	 */
	public void setMeridl(int meridl) {
		this.meridl.setValue(meridl);
	}
	/**
	 * Gets the reference for attribute meridf.
	 * @return the meridf attribute reference
	 */
	public ElementaryRangeReference getMeridfReference() {
		return meridf.getReference();
	}

	/**
	 * Getter for meridf attribute.
	 * @return meridf attribute
	 */
	public String getMeridf() {
		return meridf.getValue();
	}

	/**
	 * Setter for meridf attribute.
	 * @param meridf the new value of meridf
	 */
	public void setMeridf(String meridf) {
		this.meridf.setValue(meridf);
	}
	/**
	 * Gets the reference for attribute merida.
	 * @return the merida attribute reference
	 */
	public ElementaryRangeReference getMeridaReference() {
		return merida.getReference();
	}

	/**
	 * Getter for merida attribute.
	 * @return merida attribute
	 */
	public String getMerida() {
		return merida.getValue();
	}

	/**
	 * Setter for merida attribute.
	 * @param merida the new value of merida
	 */
	public void setMerida(String merida) {
		this.merida.setValue(merida);
	}
	/**
	 * Gets the reference for attribute meridi.
	 * @return the meridi attribute reference
	 */
	public ElementaryRangeReference getMeridiReference() {
		return meridi.getReference();
	}

	/**
	 * Getter for meridi attribute.
	 * @return meridi attribute
	 */
	public String getMeridi() {
		return meridi.getValue();
	}

	/**
	 * Setter for meridi attribute.
	 * @param meridi the new value of meridi
	 */
	public void setMeridi(String meridi) {
		this.meridi.setValue(meridi);
	}
	/**
	 * Gets the reference for attribute mercityl.
	 * @return the mercityl attribute reference
	 */
	public ElementaryRangeReference getMercitylReference() {
		return mercityl.getReference();
	}

	/**
	 * Getter for mercityl attribute.
	 * @return mercityl attribute
	 */
	public int getMercityl() {
		return mercityl.getValue();
	}

	/**
	 * Setter for mercityl attribute.
	 * @param mercityl the new value of mercityl
	 */
	public void setMercityl(int mercityl) {
		this.mercityl.setValue(mercityl);
	}
	/**
	 * Gets the reference for attribute mercityf.
	 * @return the mercityf attribute reference
	 */
	public ElementaryRangeReference getMercityfReference() {
		return mercityf.getReference();
	}

	/**
	 * Getter for mercityf attribute.
	 * @return mercityf attribute
	 */
	public String getMercityf() {
		return mercityf.getValue();
	}

	/**
	 * Setter for mercityf attribute.
	 * @param mercityf the new value of mercityf
	 */
	public void setMercityf(String mercityf) {
		this.mercityf.setValue(mercityf);
	}
	/**
	 * Gets the reference for attribute mercitya.
	 * @return the mercitya attribute reference
	 */
	public ElementaryRangeReference getMercityaReference() {
		return mercitya.getReference();
	}

	/**
	 * Getter for mercitya attribute.
	 * @return mercitya attribute
	 */
	public String getMercitya() {
		return mercitya.getValue();
	}

	/**
	 * Setter for mercitya attribute.
	 * @param mercitya the new value of mercitya
	 */
	public void setMercitya(String mercitya) {
		this.mercitya.setValue(mercitya);
	}
	/**
	 * Gets the reference for attribute mercityi.
	 * @return the mercityi attribute reference
	 */
	public ElementaryRangeReference getMercityiReference() {
		return mercityi.getReference();
	}

	/**
	 * Getter for mercityi attribute.
	 * @return mercityi attribute
	 */
	public String getMercityi() {
		return mercityi.getValue();
	}

	/**
	 * Setter for mercityi attribute.
	 * @param mercityi the new value of mercityi
	 */
	public void setMercityi(String mercityi) {
		this.mercityi.setValue(mercityi);
	}
	/**
	 * Gets the reference for attribute merstl.
	 * @return the merstl attribute reference
	 */
	public ElementaryRangeReference getMerstlReference() {
		return merstl.getReference();
	}

	/**
	 * Getter for merstl attribute.
	 * @return merstl attribute
	 */
	public int getMerstl() {
		return merstl.getValue();
	}

	/**
	 * Setter for merstl attribute.
	 * @param merstl the new value of merstl
	 */
	public void setMerstl(int merstl) {
		this.merstl.setValue(merstl);
	}
	/**
	 * Gets the reference for attribute merstf.
	 * @return the merstf attribute reference
	 */
	public ElementaryRangeReference getMerstfReference() {
		return merstf.getReference();
	}

	/**
	 * Getter for merstf attribute.
	 * @return merstf attribute
	 */
	public String getMerstf() {
		return merstf.getValue();
	}

	/**
	 * Setter for merstf attribute.
	 * @param merstf the new value of merstf
	 */
	public void setMerstf(String merstf) {
		this.merstf.setValue(merstf);
	}
	/**
	 * Gets the reference for attribute mersta.
	 * @return the mersta attribute reference
	 */
	public ElementaryRangeReference getMerstaReference() {
		return mersta.getReference();
	}

	/**
	 * Getter for mersta attribute.
	 * @return mersta attribute
	 */
	public String getMersta() {
		return mersta.getValue();
	}

	/**
	 * Setter for mersta attribute.
	 * @param mersta the new value of mersta
	 */
	public void setMersta(String mersta) {
		this.mersta.setValue(mersta);
	}
	/**
	 * Gets the reference for attribute mersti.
	 * @return the mersti attribute reference
	 */
	public ElementaryRangeReference getMerstiReference() {
		return mersti.getReference();
	}

	/**
	 * Getter for mersti attribute.
	 * @return mersti attribute
	 */
	public String getMersti() {
		return mersti.getValue();
	}

	/**
	 * Setter for mersti attribute.
	 * @param mersti the new value of mersti
	 */
	public void setMersti(String mersti) {
		this.mersti.setValue(mersti);
	}
	/**
	 * Gets the reference for attribute merzipl.
	 * @return the merzipl attribute reference
	 */
	public ElementaryRangeReference getMerziplReference() {
		return merzipl.getReference();
	}

	/**
	 * Getter for merzipl attribute.
	 * @return merzipl attribute
	 */
	public int getMerzipl() {
		return merzipl.getValue();
	}

	/**
	 * Setter for merzipl attribute.
	 * @param merzipl the new value of merzipl
	 */
	public void setMerzipl(int merzipl) {
		this.merzipl.setValue(merzipl);
	}
	/**
	 * Gets the reference for attribute merzipf.
	 * @return the merzipf attribute reference
	 */
	public ElementaryRangeReference getMerzipfReference() {
		return merzipf.getReference();
	}

	/**
	 * Getter for merzipf attribute.
	 * @return merzipf attribute
	 */
	public String getMerzipf() {
		return merzipf.getValue();
	}

	/**
	 * Setter for merzipf attribute.
	 * @param merzipf the new value of merzipf
	 */
	public void setMerzipf(String merzipf) {
		this.merzipf.setValue(merzipf);
	}
	/**
	 * Gets the reference for attribute merzipa.
	 * @return the merzipa attribute reference
	 */
	public ElementaryRangeReference getMerzipaReference() {
		return merzipa.getReference();
	}

	/**
	 * Getter for merzipa attribute.
	 * @return merzipa attribute
	 */
	public String getMerzipa() {
		return merzipa.getValue();
	}

	/**
	 * Setter for merzipa attribute.
	 * @param merzipa the new value of merzipa
	 */
	public void setMerzipa(String merzipa) {
		this.merzipa.setValue(merzipa);
	}
	/**
	 * Gets the reference for attribute merzipi.
	 * @return the merzipi attribute reference
	 */
	public ElementaryRangeReference getMerzipiReference() {
		return merzipi.getReference();
	}

	/**
	 * Getter for merzipi attribute.
	 * @return merzipi attribute
	 */
	public String getMerzipi() {
		return merzipi.getValue();
	}

	/**
	 * Setter for merzipi attribute.
	 * @param merzipi the new value of merzipi
	 */
	public void setMerzipi(String merzipi) {
		this.merzipi.setValue(merzipi);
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
	 * Gets the reference for attribute copau1ao.
	 * @return the copau1ao attribute reference
	 */
	public RangeReference getCopau1aoReference() {
		return copau1ao.getReference();
	}	
				
	/**
	 * Setter for copau1ao .
	 */
   	public void setCopau1ao(RangeReference reference) {
       	copau1ao.getReference().setBytes(reference.getBytes());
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
	 * Gets the reference for attribute cardnumc.
	 * @return the cardnumc attribute reference
	 */
	public ElementaryRangeReference getCardnumcReference() {
		return cardnumc.getReference();
	}

	/**
	 * Getter for cardnumc attribute.
	 * @return cardnumc attribute
	 */
	public String getCardnumc() {
		return cardnumc.getValue();
	}

	/**
	 * Setter for cardnumc attribute.
	 * @param cardnumc the new value of cardnumc
	 */
	public void setCardnumc(String cardnumc) {
		this.cardnumc.setValue(cardnumc);
	}
	/**
	 * Gets the reference for attribute cardnump.
	 * @return the cardnump attribute reference
	 */
	public ElementaryRangeReference getCardnumpReference() {
		return cardnump.getReference();
	}

	/**
	 * Getter for cardnump attribute.
	 * @return cardnump attribute
	 */
	public String getCardnump() {
		return cardnump.getValue();
	}

	/**
	 * Setter for cardnump attribute.
	 * @param cardnump the new value of cardnump
	 */
	public void setCardnump(String cardnump) {
		this.cardnump.setValue(cardnump);
	}
	/**
	 * Gets the reference for attribute cardnumh.
	 * @return the cardnumh attribute reference
	 */
	public ElementaryRangeReference getCardnumhReference() {
		return cardnumh.getReference();
	}

	/**
	 * Getter for cardnumh attribute.
	 * @return cardnumh attribute
	 */
	public String getCardnumh() {
		return cardnumh.getValue();
	}

	/**
	 * Setter for cardnumh attribute.
	 * @param cardnumh the new value of cardnumh
	 */
	public void setCardnumh(String cardnumh) {
		this.cardnumh.setValue(cardnumh);
	}
	/**
	 * Gets the reference for attribute cardnumv.
	 * @return the cardnumv attribute reference
	 */
	public ElementaryRangeReference getCardnumvReference() {
		return cardnumv.getReference();
	}

	/**
	 * Getter for cardnumv attribute.
	 * @return cardnumv attribute
	 */
	public String getCardnumv() {
		return cardnumv.getValue();
	}

	/**
	 * Setter for cardnumv attribute.
	 * @param cardnumv the new value of cardnumv
	 */
	public void setCardnumv(String cardnumv) {
		this.cardnumv.setValue(cardnumv);
	}
	/**
	 * Gets the reference for attribute cardnumo.
	 * @return the cardnumo attribute reference
	 */
	public ElementaryRangeReference getCardnumoReference() {
		return cardnumo.getReference();
	}

	/**
	 * Getter for cardnumo attribute.
	 * @return cardnumo attribute
	 */
	public String getCardnumo() {
		return cardnumo.getValue();
	}

	/**
	 * Setter for cardnumo attribute.
	 * @param cardnumo the new value of cardnumo
	 */
	public void setCardnumo(String cardnumo) {
		this.cardnumo.setValue(cardnumo);
	}
	/**
	 * Gets the reference for attribute authdtc.
	 * @return the authdtc attribute reference
	 */
	public ElementaryRangeReference getAuthdtcReference() {
		return authdtc.getReference();
	}

	/**
	 * Getter for authdtc attribute.
	 * @return authdtc attribute
	 */
	public String getAuthdtc() {
		return authdtc.getValue();
	}

	/**
	 * Setter for authdtc attribute.
	 * @param authdtc the new value of authdtc
	 */
	public void setAuthdtc(String authdtc) {
		this.authdtc.setValue(authdtc);
	}
	/**
	 * Gets the reference for attribute authdtp.
	 * @return the authdtp attribute reference
	 */
	public ElementaryRangeReference getAuthdtpReference() {
		return authdtp.getReference();
	}

	/**
	 * Getter for authdtp attribute.
	 * @return authdtp attribute
	 */
	public String getAuthdtp() {
		return authdtp.getValue();
	}

	/**
	 * Setter for authdtp attribute.
	 * @param authdtp the new value of authdtp
	 */
	public void setAuthdtp(String authdtp) {
		this.authdtp.setValue(authdtp);
	}
	/**
	 * Gets the reference for attribute authdth.
	 * @return the authdth attribute reference
	 */
	public ElementaryRangeReference getAuthdthReference() {
		return authdth.getReference();
	}

	/**
	 * Getter for authdth attribute.
	 * @return authdth attribute
	 */
	public String getAuthdth() {
		return authdth.getValue();
	}

	/**
	 * Setter for authdth attribute.
	 * @param authdth the new value of authdth
	 */
	public void setAuthdth(String authdth) {
		this.authdth.setValue(authdth);
	}
	/**
	 * Gets the reference for attribute authdtv.
	 * @return the authdtv attribute reference
	 */
	public ElementaryRangeReference getAuthdtvReference() {
		return authdtv.getReference();
	}

	/**
	 * Getter for authdtv attribute.
	 * @return authdtv attribute
	 */
	public String getAuthdtv() {
		return authdtv.getValue();
	}

	/**
	 * Setter for authdtv attribute.
	 * @param authdtv the new value of authdtv
	 */
	public void setAuthdtv(String authdtv) {
		this.authdtv.setValue(authdtv);
	}
	/**
	 * Gets the reference for attribute authdto.
	 * @return the authdto attribute reference
	 */
	public ElementaryRangeReference getAuthdtoReference() {
		return authdto.getReference();
	}

	/**
	 * Getter for authdto attribute.
	 * @return authdto attribute
	 */
	public String getAuthdto() {
		return authdto.getValue();
	}

	/**
	 * Setter for authdto attribute.
	 * @param authdto the new value of authdto
	 */
	public void setAuthdto(String authdto) {
		this.authdto.setValue(authdto);
	}
	/**
	 * Gets the reference for attribute authtmc.
	 * @return the authtmc attribute reference
	 */
	public ElementaryRangeReference getAuthtmcReference() {
		return authtmc.getReference();
	}

	/**
	 * Getter for authtmc attribute.
	 * @return authtmc attribute
	 */
	public String getAuthtmc() {
		return authtmc.getValue();
	}

	/**
	 * Setter for authtmc attribute.
	 * @param authtmc the new value of authtmc
	 */
	public void setAuthtmc(String authtmc) {
		this.authtmc.setValue(authtmc);
	}
	/**
	 * Gets the reference for attribute authtmp.
	 * @return the authtmp attribute reference
	 */
	public ElementaryRangeReference getAuthtmpReference() {
		return authtmp.getReference();
	}

	/**
	 * Getter for authtmp attribute.
	 * @return authtmp attribute
	 */
	public String getAuthtmp() {
		return authtmp.getValue();
	}

	/**
	 * Setter for authtmp attribute.
	 * @param authtmp the new value of authtmp
	 */
	public void setAuthtmp(String authtmp) {
		this.authtmp.setValue(authtmp);
	}
	/**
	 * Gets the reference for attribute authtmh.
	 * @return the authtmh attribute reference
	 */
	public ElementaryRangeReference getAuthtmhReference() {
		return authtmh.getReference();
	}

	/**
	 * Getter for authtmh attribute.
	 * @return authtmh attribute
	 */
	public String getAuthtmh() {
		return authtmh.getValue();
	}

	/**
	 * Setter for authtmh attribute.
	 * @param authtmh the new value of authtmh
	 */
	public void setAuthtmh(String authtmh) {
		this.authtmh.setValue(authtmh);
	}
	/**
	 * Gets the reference for attribute authtmv.
	 * @return the authtmv attribute reference
	 */
	public ElementaryRangeReference getAuthtmvReference() {
		return authtmv.getReference();
	}

	/**
	 * Getter for authtmv attribute.
	 * @return authtmv attribute
	 */
	public String getAuthtmv() {
		return authtmv.getValue();
	}

	/**
	 * Setter for authtmv attribute.
	 * @param authtmv the new value of authtmv
	 */
	public void setAuthtmv(String authtmv) {
		this.authtmv.setValue(authtmv);
	}
	/**
	 * Gets the reference for attribute authtmo.
	 * @return the authtmo attribute reference
	 */
	public ElementaryRangeReference getAuthtmoReference() {
		return authtmo.getReference();
	}

	/**
	 * Getter for authtmo attribute.
	 * @return authtmo attribute
	 */
	public String getAuthtmo() {
		return authtmo.getValue();
	}

	/**
	 * Setter for authtmo attribute.
	 * @param authtmo the new value of authtmo
	 */
	public void setAuthtmo(String authtmo) {
		this.authtmo.setValue(authtmo);
	}
	/**
	 * Gets the reference for attribute authrspc.
	 * @return the authrspc attribute reference
	 */
	public ElementaryRangeReference getAuthrspcReference() {
		return authrspc.getReference();
	}

	/**
	 * Getter for authrspc attribute.
	 * @return authrspc attribute
	 */
	public String getAuthrspc() {
		return authrspc.getValue();
	}

	/**
	 * Setter for authrspc attribute.
	 * @param authrspc the new value of authrspc
	 */
	public void setAuthrspc(String authrspc) {
		this.authrspc.setValue(authrspc);
	}
	/**
	 * Gets the reference for attribute authrspp.
	 * @return the authrspp attribute reference
	 */
	public ElementaryRangeReference getAuthrsppReference() {
		return authrspp.getReference();
	}

	/**
	 * Getter for authrspp attribute.
	 * @return authrspp attribute
	 */
	public String getAuthrspp() {
		return authrspp.getValue();
	}

	/**
	 * Setter for authrspp attribute.
	 * @param authrspp the new value of authrspp
	 */
	public void setAuthrspp(String authrspp) {
		this.authrspp.setValue(authrspp);
	}
	/**
	 * Gets the reference for attribute authrsph.
	 * @return the authrsph attribute reference
	 */
	public ElementaryRangeReference getAuthrsphReference() {
		return authrsph.getReference();
	}

	/**
	 * Getter for authrsph attribute.
	 * @return authrsph attribute
	 */
	public String getAuthrsph() {
		return authrsph.getValue();
	}

	/**
	 * Setter for authrsph attribute.
	 * @param authrsph the new value of authrsph
	 */
	public void setAuthrsph(String authrsph) {
		this.authrsph.setValue(authrsph);
	}
	/**
	 * Gets the reference for attribute authrspv.
	 * @return the authrspv attribute reference
	 */
	public ElementaryRangeReference getAuthrspvReference() {
		return authrspv.getReference();
	}

	/**
	 * Getter for authrspv attribute.
	 * @return authrspv attribute
	 */
	public String getAuthrspv() {
		return authrspv.getValue();
	}

	/**
	 * Setter for authrspv attribute.
	 * @param authrspv the new value of authrspv
	 */
	public void setAuthrspv(String authrspv) {
		this.authrspv.setValue(authrspv);
	}
	/**
	 * Gets the reference for attribute authrspo.
	 * @return the authrspo attribute reference
	 */
	public ElementaryRangeReference getAuthrspoReference() {
		return authrspo.getReference();
	}

	/**
	 * Getter for authrspo attribute.
	 * @return authrspo attribute
	 */
	public String getAuthrspo() {
		return authrspo.getValue();
	}

	/**
	 * Setter for authrspo attribute.
	 * @param authrspo the new value of authrspo
	 */
	public void setAuthrspo(String authrspo) {
		this.authrspo.setValue(authrspo);
	}
	/**
	 * Gets the reference for attribute authrsnc.
	 * @return the authrsnc attribute reference
	 */
	public ElementaryRangeReference getAuthrsncReference() {
		return authrsnc.getReference();
	}

	/**
	 * Getter for authrsnc attribute.
	 * @return authrsnc attribute
	 */
	public String getAuthrsnc() {
		return authrsnc.getValue();
	}

	/**
	 * Setter for authrsnc attribute.
	 * @param authrsnc the new value of authrsnc
	 */
	public void setAuthrsnc(String authrsnc) {
		this.authrsnc.setValue(authrsnc);
	}
	/**
	 * Gets the reference for attribute authrsnp.
	 * @return the authrsnp attribute reference
	 */
	public ElementaryRangeReference getAuthrsnpReference() {
		return authrsnp.getReference();
	}

	/**
	 * Getter for authrsnp attribute.
	 * @return authrsnp attribute
	 */
	public String getAuthrsnp() {
		return authrsnp.getValue();
	}

	/**
	 * Setter for authrsnp attribute.
	 * @param authrsnp the new value of authrsnp
	 */
	public void setAuthrsnp(String authrsnp) {
		this.authrsnp.setValue(authrsnp);
	}
	/**
	 * Gets the reference for attribute authrsnh.
	 * @return the authrsnh attribute reference
	 */
	public ElementaryRangeReference getAuthrsnhReference() {
		return authrsnh.getReference();
	}

	/**
	 * Getter for authrsnh attribute.
	 * @return authrsnh attribute
	 */
	public String getAuthrsnh() {
		return authrsnh.getValue();
	}

	/**
	 * Setter for authrsnh attribute.
	 * @param authrsnh the new value of authrsnh
	 */
	public void setAuthrsnh(String authrsnh) {
		this.authrsnh.setValue(authrsnh);
	}
	/**
	 * Gets the reference for attribute authrsnv.
	 * @return the authrsnv attribute reference
	 */
	public ElementaryRangeReference getAuthrsnvReference() {
		return authrsnv.getReference();
	}

	/**
	 * Getter for authrsnv attribute.
	 * @return authrsnv attribute
	 */
	public String getAuthrsnv() {
		return authrsnv.getValue();
	}

	/**
	 * Setter for authrsnv attribute.
	 * @param authrsnv the new value of authrsnv
	 */
	public void setAuthrsnv(String authrsnv) {
		this.authrsnv.setValue(authrsnv);
	}
	/**
	 * Gets the reference for attribute authrsno.
	 * @return the authrsno attribute reference
	 */
	public ElementaryRangeReference getAuthrsnoReference() {
		return authrsno.getReference();
	}

	/**
	 * Getter for authrsno attribute.
	 * @return authrsno attribute
	 */
	public String getAuthrsno() {
		return authrsno.getValue();
	}

	/**
	 * Setter for authrsno attribute.
	 * @param authrsno the new value of authrsno
	 */
	public void setAuthrsno(String authrsno) {
		this.authrsno.setValue(authrsno);
	}
	/**
	 * Gets the reference for attribute authcdc.
	 * @return the authcdc attribute reference
	 */
	public ElementaryRangeReference getAuthcdcReference() {
		return authcdc.getReference();
	}

	/**
	 * Getter for authcdc attribute.
	 * @return authcdc attribute
	 */
	public String getAuthcdc() {
		return authcdc.getValue();
	}

	/**
	 * Setter for authcdc attribute.
	 * @param authcdc the new value of authcdc
	 */
	public void setAuthcdc(String authcdc) {
		this.authcdc.setValue(authcdc);
	}
	/**
	 * Gets the reference for attribute authcdp.
	 * @return the authcdp attribute reference
	 */
	public ElementaryRangeReference getAuthcdpReference() {
		return authcdp.getReference();
	}

	/**
	 * Getter for authcdp attribute.
	 * @return authcdp attribute
	 */
	public String getAuthcdp() {
		return authcdp.getValue();
	}

	/**
	 * Setter for authcdp attribute.
	 * @param authcdp the new value of authcdp
	 */
	public void setAuthcdp(String authcdp) {
		this.authcdp.setValue(authcdp);
	}
	/**
	 * Gets the reference for attribute authcdh.
	 * @return the authcdh attribute reference
	 */
	public ElementaryRangeReference getAuthcdhReference() {
		return authcdh.getReference();
	}

	/**
	 * Getter for authcdh attribute.
	 * @return authcdh attribute
	 */
	public String getAuthcdh() {
		return authcdh.getValue();
	}

	/**
	 * Setter for authcdh attribute.
	 * @param authcdh the new value of authcdh
	 */
	public void setAuthcdh(String authcdh) {
		this.authcdh.setValue(authcdh);
	}
	/**
	 * Gets the reference for attribute authcdv.
	 * @return the authcdv attribute reference
	 */
	public ElementaryRangeReference getAuthcdvReference() {
		return authcdv.getReference();
	}

	/**
	 * Getter for authcdv attribute.
	 * @return authcdv attribute
	 */
	public String getAuthcdv() {
		return authcdv.getValue();
	}

	/**
	 * Setter for authcdv attribute.
	 * @param authcdv the new value of authcdv
	 */
	public void setAuthcdv(String authcdv) {
		this.authcdv.setValue(authcdv);
	}
	/**
	 * Gets the reference for attribute authcdo.
	 * @return the authcdo attribute reference
	 */
	public ElementaryRangeReference getAuthcdoReference() {
		return authcdo.getReference();
	}

	/**
	 * Getter for authcdo attribute.
	 * @return authcdo attribute
	 */
	public String getAuthcdo() {
		return authcdo.getValue();
	}

	/**
	 * Setter for authcdo attribute.
	 * @param authcdo the new value of authcdo
	 */
	public void setAuthcdo(String authcdo) {
		this.authcdo.setValue(authcdo);
	}
	/**
	 * Gets the reference for attribute authamtc.
	 * @return the authamtc attribute reference
	 */
	public ElementaryRangeReference getAuthamtcReference() {
		return authamtc.getReference();
	}

	/**
	 * Getter for authamtc attribute.
	 * @return authamtc attribute
	 */
	public String getAuthamtc() {
		return authamtc.getValue();
	}

	/**
	 * Setter for authamtc attribute.
	 * @param authamtc the new value of authamtc
	 */
	public void setAuthamtc(String authamtc) {
		this.authamtc.setValue(authamtc);
	}
	/**
	 * Gets the reference for attribute authamtp.
	 * @return the authamtp attribute reference
	 */
	public ElementaryRangeReference getAuthamtpReference() {
		return authamtp.getReference();
	}

	/**
	 * Getter for authamtp attribute.
	 * @return authamtp attribute
	 */
	public String getAuthamtp() {
		return authamtp.getValue();
	}

	/**
	 * Setter for authamtp attribute.
	 * @param authamtp the new value of authamtp
	 */
	public void setAuthamtp(String authamtp) {
		this.authamtp.setValue(authamtp);
	}
	/**
	 * Gets the reference for attribute authamth.
	 * @return the authamth attribute reference
	 */
	public ElementaryRangeReference getAuthamthReference() {
		return authamth.getReference();
	}

	/**
	 * Getter for authamth attribute.
	 * @return authamth attribute
	 */
	public String getAuthamth() {
		return authamth.getValue();
	}

	/**
	 * Setter for authamth attribute.
	 * @param authamth the new value of authamth
	 */
	public void setAuthamth(String authamth) {
		this.authamth.setValue(authamth);
	}
	/**
	 * Gets the reference for attribute authamtv.
	 * @return the authamtv attribute reference
	 */
	public ElementaryRangeReference getAuthamtvReference() {
		return authamtv.getReference();
	}

	/**
	 * Getter for authamtv attribute.
	 * @return authamtv attribute
	 */
	public String getAuthamtv() {
		return authamtv.getValue();
	}

	/**
	 * Setter for authamtv attribute.
	 * @param authamtv the new value of authamtv
	 */
	public void setAuthamtv(String authamtv) {
		this.authamtv.setValue(authamtv);
	}
	/**
	 * Gets the reference for attribute authamto.
	 * @return the authamto attribute reference
	 */
	public ElementaryRangeReference getAuthamtoReference() {
		return authamto.getReference();
	}

	/**
	 * Getter for authamto attribute.
	 * @return authamto attribute
	 */
	public String getAuthamto() {
		return authamto.getValue();
	}

	/**
	 * Setter for authamto attribute.
	 * @param authamto the new value of authamto
	 */
	public void setAuthamto(String authamto) {
		this.authamto.setValue(authamto);
	}
	/**
	 * Gets the reference for attribute posemdc.
	 * @return the posemdc attribute reference
	 */
	public ElementaryRangeReference getPosemdcReference() {
		return posemdc.getReference();
	}

	/**
	 * Getter for posemdc attribute.
	 * @return posemdc attribute
	 */
	public String getPosemdc() {
		return posemdc.getValue();
	}

	/**
	 * Setter for posemdc attribute.
	 * @param posemdc the new value of posemdc
	 */
	public void setPosemdc(String posemdc) {
		this.posemdc.setValue(posemdc);
	}
	/**
	 * Gets the reference for attribute posemdp.
	 * @return the posemdp attribute reference
	 */
	public ElementaryRangeReference getPosemdpReference() {
		return posemdp.getReference();
	}

	/**
	 * Getter for posemdp attribute.
	 * @return posemdp attribute
	 */
	public String getPosemdp() {
		return posemdp.getValue();
	}

	/**
	 * Setter for posemdp attribute.
	 * @param posemdp the new value of posemdp
	 */
	public void setPosemdp(String posemdp) {
		this.posemdp.setValue(posemdp);
	}
	/**
	 * Gets the reference for attribute posemdh.
	 * @return the posemdh attribute reference
	 */
	public ElementaryRangeReference getPosemdhReference() {
		return posemdh.getReference();
	}

	/**
	 * Getter for posemdh attribute.
	 * @return posemdh attribute
	 */
	public String getPosemdh() {
		return posemdh.getValue();
	}

	/**
	 * Setter for posemdh attribute.
	 * @param posemdh the new value of posemdh
	 */
	public void setPosemdh(String posemdh) {
		this.posemdh.setValue(posemdh);
	}
	/**
	 * Gets the reference for attribute posemdv.
	 * @return the posemdv attribute reference
	 */
	public ElementaryRangeReference getPosemdvReference() {
		return posemdv.getReference();
	}

	/**
	 * Getter for posemdv attribute.
	 * @return posemdv attribute
	 */
	public String getPosemdv() {
		return posemdv.getValue();
	}

	/**
	 * Setter for posemdv attribute.
	 * @param posemdv the new value of posemdv
	 */
	public void setPosemdv(String posemdv) {
		this.posemdv.setValue(posemdv);
	}
	/**
	 * Gets the reference for attribute posemdo.
	 * @return the posemdo attribute reference
	 */
	public ElementaryRangeReference getPosemdoReference() {
		return posemdo.getReference();
	}

	/**
	 * Getter for posemdo attribute.
	 * @return posemdo attribute
	 */
	public String getPosemdo() {
		return posemdo.getValue();
	}

	/**
	 * Setter for posemdo attribute.
	 * @param posemdo the new value of posemdo
	 */
	public void setPosemdo(String posemdo) {
		this.posemdo.setValue(posemdo);
	}
	/**
	 * Gets the reference for attribute authsrcc.
	 * @return the authsrcc attribute reference
	 */
	public ElementaryRangeReference getAuthsrccReference() {
		return authsrcc.getReference();
	}

	/**
	 * Getter for authsrcc attribute.
	 * @return authsrcc attribute
	 */
	public String getAuthsrcc() {
		return authsrcc.getValue();
	}

	/**
	 * Setter for authsrcc attribute.
	 * @param authsrcc the new value of authsrcc
	 */
	public void setAuthsrcc(String authsrcc) {
		this.authsrcc.setValue(authsrcc);
	}
	/**
	 * Gets the reference for attribute authsrcp.
	 * @return the authsrcp attribute reference
	 */
	public ElementaryRangeReference getAuthsrcpReference() {
		return authsrcp.getReference();
	}

	/**
	 * Getter for authsrcp attribute.
	 * @return authsrcp attribute
	 */
	public String getAuthsrcp() {
		return authsrcp.getValue();
	}

	/**
	 * Setter for authsrcp attribute.
	 * @param authsrcp the new value of authsrcp
	 */
	public void setAuthsrcp(String authsrcp) {
		this.authsrcp.setValue(authsrcp);
	}
	/**
	 * Gets the reference for attribute authsrch.
	 * @return the authsrch attribute reference
	 */
	public ElementaryRangeReference getAuthsrchReference() {
		return authsrch.getReference();
	}

	/**
	 * Getter for authsrch attribute.
	 * @return authsrch attribute
	 */
	public String getAuthsrch() {
		return authsrch.getValue();
	}

	/**
	 * Setter for authsrch attribute.
	 * @param authsrch the new value of authsrch
	 */
	public void setAuthsrch(String authsrch) {
		this.authsrch.setValue(authsrch);
	}
	/**
	 * Gets the reference for attribute authsrcv.
	 * @return the authsrcv attribute reference
	 */
	public ElementaryRangeReference getAuthsrcvReference() {
		return authsrcv.getReference();
	}

	/**
	 * Getter for authsrcv attribute.
	 * @return authsrcv attribute
	 */
	public String getAuthsrcv() {
		return authsrcv.getValue();
	}

	/**
	 * Setter for authsrcv attribute.
	 * @param authsrcv the new value of authsrcv
	 */
	public void setAuthsrcv(String authsrcv) {
		this.authsrcv.setValue(authsrcv);
	}
	/**
	 * Gets the reference for attribute authsrco.
	 * @return the authsrco attribute reference
	 */
	public ElementaryRangeReference getAuthsrcoReference() {
		return authsrco.getReference();
	}

	/**
	 * Getter for authsrco attribute.
	 * @return authsrco attribute
	 */
	public String getAuthsrco() {
		return authsrco.getValue();
	}

	/**
	 * Setter for authsrco attribute.
	 * @param authsrco the new value of authsrco
	 */
	public void setAuthsrco(String authsrco) {
		this.authsrco.setValue(authsrco);
	}
	/**
	 * Gets the reference for attribute mcccdc.
	 * @return the mcccdc attribute reference
	 */
	public ElementaryRangeReference getMcccdcReference() {
		return mcccdc.getReference();
	}

	/**
	 * Getter for mcccdc attribute.
	 * @return mcccdc attribute
	 */
	public String getMcccdc() {
		return mcccdc.getValue();
	}

	/**
	 * Setter for mcccdc attribute.
	 * @param mcccdc the new value of mcccdc
	 */
	public void setMcccdc(String mcccdc) {
		this.mcccdc.setValue(mcccdc);
	}
	/**
	 * Gets the reference for attribute mcccdp.
	 * @return the mcccdp attribute reference
	 */
	public ElementaryRangeReference getMcccdpReference() {
		return mcccdp.getReference();
	}

	/**
	 * Getter for mcccdp attribute.
	 * @return mcccdp attribute
	 */
	public String getMcccdp() {
		return mcccdp.getValue();
	}

	/**
	 * Setter for mcccdp attribute.
	 * @param mcccdp the new value of mcccdp
	 */
	public void setMcccdp(String mcccdp) {
		this.mcccdp.setValue(mcccdp);
	}
	/**
	 * Gets the reference for attribute mcccdh.
	 * @return the mcccdh attribute reference
	 */
	public ElementaryRangeReference getMcccdhReference() {
		return mcccdh.getReference();
	}

	/**
	 * Getter for mcccdh attribute.
	 * @return mcccdh attribute
	 */
	public String getMcccdh() {
		return mcccdh.getValue();
	}

	/**
	 * Setter for mcccdh attribute.
	 * @param mcccdh the new value of mcccdh
	 */
	public void setMcccdh(String mcccdh) {
		this.mcccdh.setValue(mcccdh);
	}
	/**
	 * Gets the reference for attribute mcccdv.
	 * @return the mcccdv attribute reference
	 */
	public ElementaryRangeReference getMcccdvReference() {
		return mcccdv.getReference();
	}

	/**
	 * Getter for mcccdv attribute.
	 * @return mcccdv attribute
	 */
	public String getMcccdv() {
		return mcccdv.getValue();
	}

	/**
	 * Setter for mcccdv attribute.
	 * @param mcccdv the new value of mcccdv
	 */
	public void setMcccdv(String mcccdv) {
		this.mcccdv.setValue(mcccdv);
	}
	/**
	 * Gets the reference for attribute mcccdo.
	 * @return the mcccdo attribute reference
	 */
	public ElementaryRangeReference getMcccdoReference() {
		return mcccdo.getReference();
	}

	/**
	 * Getter for mcccdo attribute.
	 * @return mcccdo attribute
	 */
	public String getMcccdo() {
		return mcccdo.getValue();
	}

	/**
	 * Setter for mcccdo attribute.
	 * @param mcccdo the new value of mcccdo
	 */
	public void setMcccdo(String mcccdo) {
		this.mcccdo.setValue(mcccdo);
	}
	/**
	 * Gets the reference for attribute crdexpc.
	 * @return the crdexpc attribute reference
	 */
	public ElementaryRangeReference getCrdexpcReference() {
		return crdexpc.getReference();
	}

	/**
	 * Getter for crdexpc attribute.
	 * @return crdexpc attribute
	 */
	public String getCrdexpc() {
		return crdexpc.getValue();
	}

	/**
	 * Setter for crdexpc attribute.
	 * @param crdexpc the new value of crdexpc
	 */
	public void setCrdexpc(String crdexpc) {
		this.crdexpc.setValue(crdexpc);
	}
	/**
	 * Gets the reference for attribute crdexpp.
	 * @return the crdexpp attribute reference
	 */
	public ElementaryRangeReference getCrdexppReference() {
		return crdexpp.getReference();
	}

	/**
	 * Getter for crdexpp attribute.
	 * @return crdexpp attribute
	 */
	public String getCrdexpp() {
		return crdexpp.getValue();
	}

	/**
	 * Setter for crdexpp attribute.
	 * @param crdexpp the new value of crdexpp
	 */
	public void setCrdexpp(String crdexpp) {
		this.crdexpp.setValue(crdexpp);
	}
	/**
	 * Gets the reference for attribute crdexph.
	 * @return the crdexph attribute reference
	 */
	public ElementaryRangeReference getCrdexphReference() {
		return crdexph.getReference();
	}

	/**
	 * Getter for crdexph attribute.
	 * @return crdexph attribute
	 */
	public String getCrdexph() {
		return crdexph.getValue();
	}

	/**
	 * Setter for crdexph attribute.
	 * @param crdexph the new value of crdexph
	 */
	public void setCrdexph(String crdexph) {
		this.crdexph.setValue(crdexph);
	}
	/**
	 * Gets the reference for attribute crdexpv.
	 * @return the crdexpv attribute reference
	 */
	public ElementaryRangeReference getCrdexpvReference() {
		return crdexpv.getReference();
	}

	/**
	 * Getter for crdexpv attribute.
	 * @return crdexpv attribute
	 */
	public String getCrdexpv() {
		return crdexpv.getValue();
	}

	/**
	 * Setter for crdexpv attribute.
	 * @param crdexpv the new value of crdexpv
	 */
	public void setCrdexpv(String crdexpv) {
		this.crdexpv.setValue(crdexpv);
	}
	/**
	 * Gets the reference for attribute crdexpo.
	 * @return the crdexpo attribute reference
	 */
	public ElementaryRangeReference getCrdexpoReference() {
		return crdexpo.getReference();
	}

	/**
	 * Getter for crdexpo attribute.
	 * @return crdexpo attribute
	 */
	public String getCrdexpo() {
		return crdexpo.getValue();
	}

	/**
	 * Setter for crdexpo attribute.
	 * @param crdexpo the new value of crdexpo
	 */
	public void setCrdexpo(String crdexpo) {
		this.crdexpo.setValue(crdexpo);
	}
	/**
	 * Gets the reference for attribute authtypc.
	 * @return the authtypc attribute reference
	 */
	public ElementaryRangeReference getAuthtypcReference() {
		return authtypc.getReference();
	}

	/**
	 * Getter for authtypc attribute.
	 * @return authtypc attribute
	 */
	public String getAuthtypc() {
		return authtypc.getValue();
	}

	/**
	 * Setter for authtypc attribute.
	 * @param authtypc the new value of authtypc
	 */
	public void setAuthtypc(String authtypc) {
		this.authtypc.setValue(authtypc);
	}
	/**
	 * Gets the reference for attribute authtypp.
	 * @return the authtypp attribute reference
	 */
	public ElementaryRangeReference getAuthtyppReference() {
		return authtypp.getReference();
	}

	/**
	 * Getter for authtypp attribute.
	 * @return authtypp attribute
	 */
	public String getAuthtypp() {
		return authtypp.getValue();
	}

	/**
	 * Setter for authtypp attribute.
	 * @param authtypp the new value of authtypp
	 */
	public void setAuthtypp(String authtypp) {
		this.authtypp.setValue(authtypp);
	}
	/**
	 * Gets the reference for attribute authtyph.
	 * @return the authtyph attribute reference
	 */
	public ElementaryRangeReference getAuthtyphReference() {
		return authtyph.getReference();
	}

	/**
	 * Getter for authtyph attribute.
	 * @return authtyph attribute
	 */
	public String getAuthtyph() {
		return authtyph.getValue();
	}

	/**
	 * Setter for authtyph attribute.
	 * @param authtyph the new value of authtyph
	 */
	public void setAuthtyph(String authtyph) {
		this.authtyph.setValue(authtyph);
	}
	/**
	 * Gets the reference for attribute authtypv.
	 * @return the authtypv attribute reference
	 */
	public ElementaryRangeReference getAuthtypvReference() {
		return authtypv.getReference();
	}

	/**
	 * Getter for authtypv attribute.
	 * @return authtypv attribute
	 */
	public String getAuthtypv() {
		return authtypv.getValue();
	}

	/**
	 * Setter for authtypv attribute.
	 * @param authtypv the new value of authtypv
	 */
	public void setAuthtypv(String authtypv) {
		this.authtypv.setValue(authtypv);
	}
	/**
	 * Gets the reference for attribute authtypo.
	 * @return the authtypo attribute reference
	 */
	public ElementaryRangeReference getAuthtypoReference() {
		return authtypo.getReference();
	}

	/**
	 * Getter for authtypo attribute.
	 * @return authtypo attribute
	 */
	public String getAuthtypo() {
		return authtypo.getValue();
	}

	/**
	 * Setter for authtypo attribute.
	 * @param authtypo the new value of authtypo
	 */
	public void setAuthtypo(String authtypo) {
		this.authtypo.setValue(authtypo);
	}
	/**
	 * Gets the reference for attribute trnidc.
	 * @return the trnidc attribute reference
	 */
	public ElementaryRangeReference getTrnidcReference() {
		return trnidc.getReference();
	}

	/**
	 * Getter for trnidc attribute.
	 * @return trnidc attribute
	 */
	public String getTrnidc() {
		return trnidc.getValue();
	}

	/**
	 * Setter for trnidc attribute.
	 * @param trnidc the new value of trnidc
	 */
	public void setTrnidc(String trnidc) {
		this.trnidc.setValue(trnidc);
	}
	/**
	 * Gets the reference for attribute trnidp.
	 * @return the trnidp attribute reference
	 */
	public ElementaryRangeReference getTrnidpReference() {
		return trnidp.getReference();
	}

	/**
	 * Getter for trnidp attribute.
	 * @return trnidp attribute
	 */
	public String getTrnidp() {
		return trnidp.getValue();
	}

	/**
	 * Setter for trnidp attribute.
	 * @param trnidp the new value of trnidp
	 */
	public void setTrnidp(String trnidp) {
		this.trnidp.setValue(trnidp);
	}
	/**
	 * Gets the reference for attribute trnidh.
	 * @return the trnidh attribute reference
	 */
	public ElementaryRangeReference getTrnidhReference() {
		return trnidh.getReference();
	}

	/**
	 * Getter for trnidh attribute.
	 * @return trnidh attribute
	 */
	public String getTrnidh() {
		return trnidh.getValue();
	}

	/**
	 * Setter for trnidh attribute.
	 * @param trnidh the new value of trnidh
	 */
	public void setTrnidh(String trnidh) {
		this.trnidh.setValue(trnidh);
	}
	/**
	 * Gets the reference for attribute trnidv.
	 * @return the trnidv attribute reference
	 */
	public ElementaryRangeReference getTrnidvReference() {
		return trnidv.getReference();
	}

	/**
	 * Getter for trnidv attribute.
	 * @return trnidv attribute
	 */
	public String getTrnidv() {
		return trnidv.getValue();
	}

	/**
	 * Setter for trnidv attribute.
	 * @param trnidv the new value of trnidv
	 */
	public void setTrnidv(String trnidv) {
		this.trnidv.setValue(trnidv);
	}
	/**
	 * Gets the reference for attribute trnido.
	 * @return the trnido attribute reference
	 */
	public ElementaryRangeReference getTrnidoReference() {
		return trnido.getReference();
	}

	/**
	 * Getter for trnido attribute.
	 * @return trnido attribute
	 */
	public String getTrnido() {
		return trnido.getValue();
	}

	/**
	 * Setter for trnido attribute.
	 * @param trnido the new value of trnido
	 */
	public void setTrnido(String trnido) {
		this.trnido.setValue(trnido);
	}
	/**
	 * Gets the reference for attribute authmtcc.
	 * @return the authmtcc attribute reference
	 */
	public ElementaryRangeReference getAuthmtccReference() {
		return authmtcc.getReference();
	}

	/**
	 * Getter for authmtcc attribute.
	 * @return authmtcc attribute
	 */
	public String getAuthmtcc() {
		return authmtcc.getValue();
	}

	/**
	 * Setter for authmtcc attribute.
	 * @param authmtcc the new value of authmtcc
	 */
	public void setAuthmtcc(String authmtcc) {
		this.authmtcc.setValue(authmtcc);
	}
	/**
	 * Gets the reference for attribute authmtcp.
	 * @return the authmtcp attribute reference
	 */
	public ElementaryRangeReference getAuthmtcpReference() {
		return authmtcp.getReference();
	}

	/**
	 * Getter for authmtcp attribute.
	 * @return authmtcp attribute
	 */
	public String getAuthmtcp() {
		return authmtcp.getValue();
	}

	/**
	 * Setter for authmtcp attribute.
	 * @param authmtcp the new value of authmtcp
	 */
	public void setAuthmtcp(String authmtcp) {
		this.authmtcp.setValue(authmtcp);
	}
	/**
	 * Gets the reference for attribute authmtch.
	 * @return the authmtch attribute reference
	 */
	public ElementaryRangeReference getAuthmtchReference() {
		return authmtch.getReference();
	}

	/**
	 * Getter for authmtch attribute.
	 * @return authmtch attribute
	 */
	public String getAuthmtch() {
		return authmtch.getValue();
	}

	/**
	 * Setter for authmtch attribute.
	 * @param authmtch the new value of authmtch
	 */
	public void setAuthmtch(String authmtch) {
		this.authmtch.setValue(authmtch);
	}
	/**
	 * Gets the reference for attribute authmtcv.
	 * @return the authmtcv attribute reference
	 */
	public ElementaryRangeReference getAuthmtcvReference() {
		return authmtcv.getReference();
	}

	/**
	 * Getter for authmtcv attribute.
	 * @return authmtcv attribute
	 */
	public String getAuthmtcv() {
		return authmtcv.getValue();
	}

	/**
	 * Setter for authmtcv attribute.
	 * @param authmtcv the new value of authmtcv
	 */
	public void setAuthmtcv(String authmtcv) {
		this.authmtcv.setValue(authmtcv);
	}
	/**
	 * Gets the reference for attribute authmtco.
	 * @return the authmtco attribute reference
	 */
	public ElementaryRangeReference getAuthmtcoReference() {
		return authmtco.getReference();
	}

	/**
	 * Getter for authmtco attribute.
	 * @return authmtco attribute
	 */
	public String getAuthmtco() {
		return authmtco.getValue();
	}

	/**
	 * Setter for authmtco attribute.
	 * @param authmtco the new value of authmtco
	 */
	public void setAuthmtco(String authmtco) {
		this.authmtco.setValue(authmtco);
	}
	/**
	 * Gets the reference for attribute authfrdc.
	 * @return the authfrdc attribute reference
	 */
	public ElementaryRangeReference getAuthfrdcReference() {
		return authfrdc.getReference();
	}

	/**
	 * Getter for authfrdc attribute.
	 * @return authfrdc attribute
	 */
	public String getAuthfrdc() {
		return authfrdc.getValue();
	}

	/**
	 * Setter for authfrdc attribute.
	 * @param authfrdc the new value of authfrdc
	 */
	public void setAuthfrdc(String authfrdc) {
		this.authfrdc.setValue(authfrdc);
	}
	/**
	 * Gets the reference for attribute authfrdp.
	 * @return the authfrdp attribute reference
	 */
	public ElementaryRangeReference getAuthfrdpReference() {
		return authfrdp.getReference();
	}

	/**
	 * Getter for authfrdp attribute.
	 * @return authfrdp attribute
	 */
	public String getAuthfrdp() {
		return authfrdp.getValue();
	}

	/**
	 * Setter for authfrdp attribute.
	 * @param authfrdp the new value of authfrdp
	 */
	public void setAuthfrdp(String authfrdp) {
		this.authfrdp.setValue(authfrdp);
	}
	/**
	 * Gets the reference for attribute authfrdh.
	 * @return the authfrdh attribute reference
	 */
	public ElementaryRangeReference getAuthfrdhReference() {
		return authfrdh.getReference();
	}

	/**
	 * Getter for authfrdh attribute.
	 * @return authfrdh attribute
	 */
	public String getAuthfrdh() {
		return authfrdh.getValue();
	}

	/**
	 * Setter for authfrdh attribute.
	 * @param authfrdh the new value of authfrdh
	 */
	public void setAuthfrdh(String authfrdh) {
		this.authfrdh.setValue(authfrdh);
	}
	/**
	 * Gets the reference for attribute authfrdv.
	 * @return the authfrdv attribute reference
	 */
	public ElementaryRangeReference getAuthfrdvReference() {
		return authfrdv.getReference();
	}

	/**
	 * Getter for authfrdv attribute.
	 * @return authfrdv attribute
	 */
	public String getAuthfrdv() {
		return authfrdv.getValue();
	}

	/**
	 * Setter for authfrdv attribute.
	 * @param authfrdv the new value of authfrdv
	 */
	public void setAuthfrdv(String authfrdv) {
		this.authfrdv.setValue(authfrdv);
	}
	/**
	 * Gets the reference for attribute authfrdo.
	 * @return the authfrdo attribute reference
	 */
	public ElementaryRangeReference getAuthfrdoReference() {
		return authfrdo.getReference();
	}

	/**
	 * Getter for authfrdo attribute.
	 * @return authfrdo attribute
	 */
	public String getAuthfrdo() {
		return authfrdo.getValue();
	}

	/**
	 * Setter for authfrdo attribute.
	 * @param authfrdo the new value of authfrdo
	 */
	public void setAuthfrdo(String authfrdo) {
		this.authfrdo.setValue(authfrdo);
	}
	/**
	 * Gets the reference for attribute mernamec.
	 * @return the mernamec attribute reference
	 */
	public ElementaryRangeReference getMernamecReference() {
		return mernamec.getReference();
	}

	/**
	 * Getter for mernamec attribute.
	 * @return mernamec attribute
	 */
	public String getMernamec() {
		return mernamec.getValue();
	}

	/**
	 * Setter for mernamec attribute.
	 * @param mernamec the new value of mernamec
	 */
	public void setMernamec(String mernamec) {
		this.mernamec.setValue(mernamec);
	}
	/**
	 * Gets the reference for attribute mernamep.
	 * @return the mernamep attribute reference
	 */
	public ElementaryRangeReference getMernamepReference() {
		return mernamep.getReference();
	}

	/**
	 * Getter for mernamep attribute.
	 * @return mernamep attribute
	 */
	public String getMernamep() {
		return mernamep.getValue();
	}

	/**
	 * Setter for mernamep attribute.
	 * @param mernamep the new value of mernamep
	 */
	public void setMernamep(String mernamep) {
		this.mernamep.setValue(mernamep);
	}
	/**
	 * Gets the reference for attribute mernameh.
	 * @return the mernameh attribute reference
	 */
	public ElementaryRangeReference getMernamehReference() {
		return mernameh.getReference();
	}

	/**
	 * Getter for mernameh attribute.
	 * @return mernameh attribute
	 */
	public String getMernameh() {
		return mernameh.getValue();
	}

	/**
	 * Setter for mernameh attribute.
	 * @param mernameh the new value of mernameh
	 */
	public void setMernameh(String mernameh) {
		this.mernameh.setValue(mernameh);
	}
	/**
	 * Gets the reference for attribute mernamev.
	 * @return the mernamev attribute reference
	 */
	public ElementaryRangeReference getMernamevReference() {
		return mernamev.getReference();
	}

	/**
	 * Getter for mernamev attribute.
	 * @return mernamev attribute
	 */
	public String getMernamev() {
		return mernamev.getValue();
	}

	/**
	 * Setter for mernamev attribute.
	 * @param mernamev the new value of mernamev
	 */
	public void setMernamev(String mernamev) {
		this.mernamev.setValue(mernamev);
	}
	/**
	 * Gets the reference for attribute mernameo.
	 * @return the mernameo attribute reference
	 */
	public ElementaryRangeReference getMernameoReference() {
		return mernameo.getReference();
	}

	/**
	 * Getter for mernameo attribute.
	 * @return mernameo attribute
	 */
	public String getMernameo() {
		return mernameo.getValue();
	}

	/**
	 * Setter for mernameo attribute.
	 * @param mernameo the new value of mernameo
	 */
	public void setMernameo(String mernameo) {
		this.mernameo.setValue(mernameo);
	}
	/**
	 * Gets the reference for attribute meridc.
	 * @return the meridc attribute reference
	 */
	public ElementaryRangeReference getMeridcReference() {
		return meridc.getReference();
	}

	/**
	 * Getter for meridc attribute.
	 * @return meridc attribute
	 */
	public String getMeridc() {
		return meridc.getValue();
	}

	/**
	 * Setter for meridc attribute.
	 * @param meridc the new value of meridc
	 */
	public void setMeridc(String meridc) {
		this.meridc.setValue(meridc);
	}
	/**
	 * Gets the reference for attribute meridp.
	 * @return the meridp attribute reference
	 */
	public ElementaryRangeReference getMeridpReference() {
		return meridp.getReference();
	}

	/**
	 * Getter for meridp attribute.
	 * @return meridp attribute
	 */
	public String getMeridp() {
		return meridp.getValue();
	}

	/**
	 * Setter for meridp attribute.
	 * @param meridp the new value of meridp
	 */
	public void setMeridp(String meridp) {
		this.meridp.setValue(meridp);
	}
	/**
	 * Gets the reference for attribute meridh.
	 * @return the meridh attribute reference
	 */
	public ElementaryRangeReference getMeridhReference() {
		return meridh.getReference();
	}

	/**
	 * Getter for meridh attribute.
	 * @return meridh attribute
	 */
	public String getMeridh() {
		return meridh.getValue();
	}

	/**
	 * Setter for meridh attribute.
	 * @param meridh the new value of meridh
	 */
	public void setMeridh(String meridh) {
		this.meridh.setValue(meridh);
	}
	/**
	 * Gets the reference for attribute meridv.
	 * @return the meridv attribute reference
	 */
	public ElementaryRangeReference getMeridvReference() {
		return meridv.getReference();
	}

	/**
	 * Getter for meridv attribute.
	 * @return meridv attribute
	 */
	public String getMeridv() {
		return meridv.getValue();
	}

	/**
	 * Setter for meridv attribute.
	 * @param meridv the new value of meridv
	 */
	public void setMeridv(String meridv) {
		this.meridv.setValue(meridv);
	}
	/**
	 * Gets the reference for attribute merido.
	 * @return the merido attribute reference
	 */
	public ElementaryRangeReference getMeridoReference() {
		return merido.getReference();
	}

	/**
	 * Getter for merido attribute.
	 * @return merido attribute
	 */
	public String getMerido() {
		return merido.getValue();
	}

	/**
	 * Setter for merido attribute.
	 * @param merido the new value of merido
	 */
	public void setMerido(String merido) {
		this.merido.setValue(merido);
	}
	/**
	 * Gets the reference for attribute mercityc.
	 * @return the mercityc attribute reference
	 */
	public ElementaryRangeReference getMercitycReference() {
		return mercityc.getReference();
	}

	/**
	 * Getter for mercityc attribute.
	 * @return mercityc attribute
	 */
	public String getMercityc() {
		return mercityc.getValue();
	}

	/**
	 * Setter for mercityc attribute.
	 * @param mercityc the new value of mercityc
	 */
	public void setMercityc(String mercityc) {
		this.mercityc.setValue(mercityc);
	}
	/**
	 * Gets the reference for attribute mercityp.
	 * @return the mercityp attribute reference
	 */
	public ElementaryRangeReference getMercitypReference() {
		return mercityp.getReference();
	}

	/**
	 * Getter for mercityp attribute.
	 * @return mercityp attribute
	 */
	public String getMercityp() {
		return mercityp.getValue();
	}

	/**
	 * Setter for mercityp attribute.
	 * @param mercityp the new value of mercityp
	 */
	public void setMercityp(String mercityp) {
		this.mercityp.setValue(mercityp);
	}
	/**
	 * Gets the reference for attribute mercityh.
	 * @return the mercityh attribute reference
	 */
	public ElementaryRangeReference getMercityhReference() {
		return mercityh.getReference();
	}

	/**
	 * Getter for mercityh attribute.
	 * @return mercityh attribute
	 */
	public String getMercityh() {
		return mercityh.getValue();
	}

	/**
	 * Setter for mercityh attribute.
	 * @param mercityh the new value of mercityh
	 */
	public void setMercityh(String mercityh) {
		this.mercityh.setValue(mercityh);
	}
	/**
	 * Gets the reference for attribute mercityv.
	 * @return the mercityv attribute reference
	 */
	public ElementaryRangeReference getMercityvReference() {
		return mercityv.getReference();
	}

	/**
	 * Getter for mercityv attribute.
	 * @return mercityv attribute
	 */
	public String getMercityv() {
		return mercityv.getValue();
	}

	/**
	 * Setter for mercityv attribute.
	 * @param mercityv the new value of mercityv
	 */
	public void setMercityv(String mercityv) {
		this.mercityv.setValue(mercityv);
	}
	/**
	 * Gets the reference for attribute mercityo.
	 * @return the mercityo attribute reference
	 */
	public ElementaryRangeReference getMercityoReference() {
		return mercityo.getReference();
	}

	/**
	 * Getter for mercityo attribute.
	 * @return mercityo attribute
	 */
	public String getMercityo() {
		return mercityo.getValue();
	}

	/**
	 * Setter for mercityo attribute.
	 * @param mercityo the new value of mercityo
	 */
	public void setMercityo(String mercityo) {
		this.mercityo.setValue(mercityo);
	}
	/**
	 * Gets the reference for attribute merstc.
	 * @return the merstc attribute reference
	 */
	public ElementaryRangeReference getMerstcReference() {
		return merstc.getReference();
	}

	/**
	 * Getter for merstc attribute.
	 * @return merstc attribute
	 */
	public String getMerstc() {
		return merstc.getValue();
	}

	/**
	 * Setter for merstc attribute.
	 * @param merstc the new value of merstc
	 */
	public void setMerstc(String merstc) {
		this.merstc.setValue(merstc);
	}
	/**
	 * Gets the reference for attribute merstp.
	 * @return the merstp attribute reference
	 */
	public ElementaryRangeReference getMerstpReference() {
		return merstp.getReference();
	}

	/**
	 * Getter for merstp attribute.
	 * @return merstp attribute
	 */
	public String getMerstp() {
		return merstp.getValue();
	}

	/**
	 * Setter for merstp attribute.
	 * @param merstp the new value of merstp
	 */
	public void setMerstp(String merstp) {
		this.merstp.setValue(merstp);
	}
	/**
	 * Gets the reference for attribute mersth.
	 * @return the mersth attribute reference
	 */
	public ElementaryRangeReference getMersthReference() {
		return mersth.getReference();
	}

	/**
	 * Getter for mersth attribute.
	 * @return mersth attribute
	 */
	public String getMersth() {
		return mersth.getValue();
	}

	/**
	 * Setter for mersth attribute.
	 * @param mersth the new value of mersth
	 */
	public void setMersth(String mersth) {
		this.mersth.setValue(mersth);
	}
	/**
	 * Gets the reference for attribute merstv.
	 * @return the merstv attribute reference
	 */
	public ElementaryRangeReference getMerstvReference() {
		return merstv.getReference();
	}

	/**
	 * Getter for merstv attribute.
	 * @return merstv attribute
	 */
	public String getMerstv() {
		return merstv.getValue();
	}

	/**
	 * Setter for merstv attribute.
	 * @param merstv the new value of merstv
	 */
	public void setMerstv(String merstv) {
		this.merstv.setValue(merstv);
	}
	/**
	 * Gets the reference for attribute mersto.
	 * @return the mersto attribute reference
	 */
	public ElementaryRangeReference getMerstoReference() {
		return mersto.getReference();
	}

	/**
	 * Getter for mersto attribute.
	 * @return mersto attribute
	 */
	public String getMersto() {
		return mersto.getValue();
	}

	/**
	 * Setter for mersto attribute.
	 * @param mersto the new value of mersto
	 */
	public void setMersto(String mersto) {
		this.mersto.setValue(mersto);
	}
	/**
	 * Gets the reference for attribute merzipc.
	 * @return the merzipc attribute reference
	 */
	public ElementaryRangeReference getMerzipcReference() {
		return merzipc.getReference();
	}

	/**
	 * Getter for merzipc attribute.
	 * @return merzipc attribute
	 */
	public String getMerzipc() {
		return merzipc.getValue();
	}

	/**
	 * Setter for merzipc attribute.
	 * @param merzipc the new value of merzipc
	 */
	public void setMerzipc(String merzipc) {
		this.merzipc.setValue(merzipc);
	}
	/**
	 * Gets the reference for attribute merzipp.
	 * @return the merzipp attribute reference
	 */
	public ElementaryRangeReference getMerzippReference() {
		return merzipp.getReference();
	}

	/**
	 * Getter for merzipp attribute.
	 * @return merzipp attribute
	 */
	public String getMerzipp() {
		return merzipp.getValue();
	}

	/**
	 * Setter for merzipp attribute.
	 * @param merzipp the new value of merzipp
	 */
	public void setMerzipp(String merzipp) {
		this.merzipp.setValue(merzipp);
	}
	/**
	 * Gets the reference for attribute merziph.
	 * @return the merziph attribute reference
	 */
	public ElementaryRangeReference getMerziphReference() {
		return merziph.getReference();
	}

	/**
	 * Getter for merziph attribute.
	 * @return merziph attribute
	 */
	public String getMerziph() {
		return merziph.getValue();
	}

	/**
	 * Setter for merziph attribute.
	 * @param merziph the new value of merziph
	 */
	public void setMerziph(String merziph) {
		this.merziph.setValue(merziph);
	}
	/**
	 * Gets the reference for attribute merzipv.
	 * @return the merzipv attribute reference
	 */
	public ElementaryRangeReference getMerzipvReference() {
		return merzipv.getReference();
	}

	/**
	 * Getter for merzipv attribute.
	 * @return merzipv attribute
	 */
	public String getMerzipv() {
		return merzipv.getValue();
	}

	/**
	 * Setter for merzipv attribute.
	 * @param merzipv the new value of merzipv
	 */
	public void setMerzipv(String merzipv) {
		this.merzipv.setValue(merzipv);
	}
	/**
	 * Gets the reference for attribute merzipo.
	 * @return the merzipo attribute reference
	 */
	public ElementaryRangeReference getMerzipoReference() {
		return merzipo.getReference();
	}

	/**
	 * Getter for merzipo attribute.
	 * @return merzipo attribute
	 */
	public String getMerzipo() {
		return merzipo.getValue();
	}

	/**
	 * Setter for merzipo attribute.
	 * @param merzipo the new value of merzipo
	 */
	public void setMerzipo(String merzipo) {
		this.merzipo.setValue(merzipo);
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
