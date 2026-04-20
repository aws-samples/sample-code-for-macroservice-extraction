package com.company.app.cotrtupc.business.model;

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
 * <p>About 'ctrtupai' field, <br>uml entity: com.company.app.cotrtupc.business.model.Ctrtupai
 * <br></p>
 * 
 * <p>About 'ctrtupao' field, <br>uml entity: com.company.app.cotrtupc.business.model.Ctrtupao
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
	 * Transaction Type Update Screen Layout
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
	private final Group ctrtupai = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(ctrtupai,new AlphanumericType(12));
	private final Elementary trnnamel = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union1 = new Union(ctrtupai);
	private final Elementary trnnamef = new Elementary(union1,new AlphanumericType(1));
	private final Group group = new Group(union1);
	private final Elementary trnnamea = new Elementary(group,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary trnnamei = new Elementary(ctrtupai,new AlphanumericType(4));
	private final Elementary title01l = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union2 = new Union(ctrtupai);
	private final Elementary title01f = new Elementary(union2,new AlphanumericType(1));
	private final Group group1 = new Group(union2);
	private final Elementary title01a = new Elementary(group1,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary title01i = new Elementary(ctrtupai,new AlphanumericType(40));
	private final Elementary curdatel = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union3 = new Union(ctrtupai);
	private final Elementary curdatef = new Elementary(union3,new AlphanumericType(1));
	private final Group group2 = new Group(union3);
	private final Elementary curdatea = new Elementary(group2,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary curdatei = new Elementary(ctrtupai,new AlphanumericType(8));
	private final Elementary pgmnamel = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union4 = new Union(ctrtupai);
	private final Elementary pgmnamef = new Elementary(union4,new AlphanumericType(1));
	private final Group group3 = new Group(union4);
	private final Elementary pgmnamea = new Elementary(group3,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler4 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary pgmnamei = new Elementary(ctrtupai,new AlphanumericType(8));
	private final Elementary title02l = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union5 = new Union(ctrtupai);
	private final Elementary title02f = new Elementary(union5,new AlphanumericType(1));
	private final Group group4 = new Group(union5);
	private final Elementary title02a = new Elementary(group4,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler5 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary title02i = new Elementary(ctrtupai,new AlphanumericType(40));
	private final Elementary curtimel = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union6 = new Union(ctrtupai);
	private final Elementary curtimef = new Elementary(union6,new AlphanumericType(1));
	private final Group group5 = new Group(union6);
	private final Elementary curtimea = new Elementary(group5,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler6 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary curtimei = new Elementary(ctrtupai,new AlphanumericType(8));
	private final Elementary trtypcdl = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union7 = new Union(ctrtupai);
	private final Elementary trtypcdf = new Elementary(union7,new AlphanumericType(1));
	private final Group group6 = new Group(union7);
	private final Elementary trtypcda = new Elementary(group6,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler7 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary trtypcdi = new Elementary(ctrtupai,new AlphanumericType(2));
	private final Elementary trtydscl = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union8 = new Union(ctrtupai);
	private final Elementary trtydscf = new Elementary(union8,new AlphanumericType(1));
	private final Group group7 = new Group(union8);
	private final Elementary trtydsca = new Elementary(group7,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler8 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary trtydsci = new Elementary(ctrtupai,new AlphanumericType(50));
	private final Elementary infomsgl = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union9 = new Union(ctrtupai);
	private final Elementary infomsgf = new Elementary(union9,new AlphanumericType(1));
	private final Group group8 = new Group(union9);
	private final Elementary infomsga = new Elementary(group8,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler9 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary infomsgi = new Elementary(ctrtupai,new AlphanumericType(45));
	private final Elementary errmsgl = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union10 = new Union(ctrtupai);
	private final Elementary errmsgf = new Elementary(union10,new AlphanumericType(1));
	private final Group group9 = new Group(union10);
	private final Elementary errmsga = new Elementary(group9,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler10 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary errmsgi = new Elementary(ctrtupai,new AlphanumericType(78));
	private final Elementary fkeysl = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union11 = new Union(ctrtupai);
	private final Elementary fkeysf = new Elementary(union11,new AlphanumericType(1));
	private final Group group10 = new Group(union11);
	private final Elementary fkeysa = new Elementary(group10,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler11 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary fkeysi = new Elementary(ctrtupai,new AlphanumericType(21));
	private final Elementary fkey04l = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union12 = new Union(ctrtupai);
	private final Elementary fkey04f = new Elementary(union12,new AlphanumericType(1));
	private final Group group11 = new Group(union12);
	private final Elementary fkey04a = new Elementary(group11,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler12 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary fkey04i = new Elementary(ctrtupai,new AlphanumericType(9));
	private final Elementary fkey05l = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union13 = new Union(ctrtupai);
	private final Elementary fkey05f = new Elementary(union13,new AlphanumericType(1));
	private final Group group12 = new Group(union13);
	private final Elementary fkey05a = new Elementary(group12,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler13 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary fkey05i = new Elementary(ctrtupai,new AlphanumericType(8));
	private final Elementary fkey06l = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union14 = new Union(ctrtupai);
	private final Elementary fkey06f = new Elementary(union14,new AlphanumericType(1));
	private final Group group13 = new Group(union14);
	private final Elementary fkey06a = new Elementary(group13,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler14 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary fkey06i = new Elementary(ctrtupai,new AlphanumericType(6));
	private final Elementary fkey12l = new Elementary(ctrtupai,new BinaryType(4, 0, "STD", false, false, true));
	private final Union union15 = new Union(ctrtupai);
	private final Elementary fkey12f = new Elementary(union15,new AlphanumericType(1));
	private final Group group14 = new Group(union15);
	private final Elementary fkey12a = new Elementary(group14,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler15 = new Filler(ctrtupai,new AlphanumericType(4));
	private final Elementary fkey12i = new Elementary(ctrtupai,new AlphanumericType(10));
	private final Group ctrtupao = new Group(union);
	@SuppressWarnings("unused")
	private final Filler filler16 = new Filler(ctrtupao,new AlphanumericType(12));
	@SuppressWarnings("unused")
	private final Filler filler17 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary trnnamec = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trnnamep = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trnnameh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trnnamev = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trnnameo = new Elementary(ctrtupao,new AlphanumericType(4));
	@SuppressWarnings("unused")
	private final Filler filler18 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary title01c = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title01p = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title01h = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title01v = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title01o = new Elementary(ctrtupao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler19 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary curdatec = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curdatep = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curdateh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curdatev = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curdateo = new Elementary(ctrtupao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler20 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary pgmnamec = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary pgmnamep = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary pgmnameh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary pgmnamev = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary pgmnameo = new Elementary(ctrtupao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler21 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary title02c = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title02p = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title02h = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title02v = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary title02o = new Elementary(ctrtupao,new AlphanumericType(40));
	@SuppressWarnings("unused")
	private final Filler filler22 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary curtimec = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curtimep = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curtimeh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curtimev = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary curtimeo = new Elementary(ctrtupao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler23 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary trtypcdc = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtypcdp = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtypcdh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtypcdv = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtypcdo = new Elementary(ctrtupao,new AlphanumericType(2));
	@SuppressWarnings("unused")
	private final Filler filler24 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary trtydscc = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtydscp = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtydsch = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtydscv = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary trtydsco = new Elementary(ctrtupao,new AlphanumericType(50));
	@SuppressWarnings("unused")
	private final Filler filler25 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary infomsgc = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary infomsgp = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary infomsgh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary infomsgv = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary infomsgo = new Elementary(ctrtupao,new AlphanumericType(45));
	@SuppressWarnings("unused")
	private final Filler filler26 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary errmsgc = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary errmsgp = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary errmsgh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary errmsgv = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary errmsgo = new Elementary(ctrtupao,new AlphanumericType(78));
	@SuppressWarnings("unused")
	private final Filler filler27 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary fkeysc = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkeysp = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkeysh = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkeysv = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkeyso = new Elementary(ctrtupao,new AlphanumericType(21));
	@SuppressWarnings("unused")
	private final Filler filler28 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary fkey04c = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey04p = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey04h = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey04v = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey04o = new Elementary(ctrtupao,new AlphanumericType(9));
	@SuppressWarnings("unused")
	private final Filler filler29 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary fkey05c = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey05p = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey05h = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey05v = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey05o = new Elementary(ctrtupao,new AlphanumericType(8));
	@SuppressWarnings("unused")
	private final Filler filler30 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary fkey06c = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey06p = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey06h = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey06v = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey06o = new Elementary(ctrtupao,new AlphanumericType(6));
	@SuppressWarnings("unused")
	private final Filler filler31 = new Filler(ctrtupao,new AlphanumericType(3));
	private final Elementary fkey12c = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey12p = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey12h = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey12v = new Elementary(ctrtupao,new AlphanumericType(1));
	private final Elementary fkey12o = new Elementary(ctrtupao,new AlphanumericType(10));
	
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
	 * Gets the reference for attribute ctrtupai.
	 * @return the ctrtupai attribute reference
	 */
	public RangeReference getCtrtupaiReference() {
		return ctrtupai.getReference();
	}	
				
	/**
	 * Setter for ctrtupai .
	 */
   	public void setCtrtupai(RangeReference reference) {
       	ctrtupai.getReference().setBytes(reference.getBytes());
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
	 * Gets the reference for attribute trtypcdl.
	 * @return the trtypcdl attribute reference
	 */
	public ElementaryRangeReference getTrtypcdlReference() {
		return trtypcdl.getReference();
	}

	/**
	 * Getter for trtypcdl attribute.
	 * @return trtypcdl attribute
	 */
	public int getTrtypcdl() {
		return trtypcdl.getValue();
	}

	/**
	 * Setter for trtypcdl attribute.
	 * @param trtypcdl the new value of trtypcdl
	 */
	public void setTrtypcdl(int trtypcdl) {
		this.trtypcdl.setValue(trtypcdl);
	}
	/**
	 * Gets the reference for attribute trtypcdf.
	 * @return the trtypcdf attribute reference
	 */
	public ElementaryRangeReference getTrtypcdfReference() {
		return trtypcdf.getReference();
	}

	/**
	 * Getter for trtypcdf attribute.
	 * @return trtypcdf attribute
	 */
	public String getTrtypcdf() {
		return trtypcdf.getValue();
	}

	/**
	 * Setter for trtypcdf attribute.
	 * @param trtypcdf the new value of trtypcdf
	 */
	public void setTrtypcdf(String trtypcdf) {
		this.trtypcdf.setValue(trtypcdf);
	}
	/**
	 * Gets the reference for attribute trtypcda.
	 * @return the trtypcda attribute reference
	 */
	public ElementaryRangeReference getTrtypcdaReference() {
		return trtypcda.getReference();
	}

	/**
	 * Getter for trtypcda attribute.
	 * @return trtypcda attribute
	 */
	public String getTrtypcda() {
		return trtypcda.getValue();
	}

	/**
	 * Setter for trtypcda attribute.
	 * @param trtypcda the new value of trtypcda
	 */
	public void setTrtypcda(String trtypcda) {
		this.trtypcda.setValue(trtypcda);
	}
	/**
	 * Gets the reference for attribute trtypcdi.
	 * @return the trtypcdi attribute reference
	 */
	public ElementaryRangeReference getTrtypcdiReference() {
		return trtypcdi.getReference();
	}

	/**
	 * Getter for trtypcdi attribute.
	 * @return trtypcdi attribute
	 */
	public String getTrtypcdi() {
		return trtypcdi.getValue();
	}

	/**
	 * Setter for trtypcdi attribute.
	 * @param trtypcdi the new value of trtypcdi
	 */
	public void setTrtypcdi(String trtypcdi) {
		this.trtypcdi.setValue(trtypcdi);
	}
	/**
	 * Gets the reference for attribute trtydscl.
	 * @return the trtydscl attribute reference
	 */
	public ElementaryRangeReference getTrtydsclReference() {
		return trtydscl.getReference();
	}

	/**
	 * Getter for trtydscl attribute.
	 * @return trtydscl attribute
	 */
	public int getTrtydscl() {
		return trtydscl.getValue();
	}

	/**
	 * Setter for trtydscl attribute.
	 * @param trtydscl the new value of trtydscl
	 */
	public void setTrtydscl(int trtydscl) {
		this.trtydscl.setValue(trtydscl);
	}
	/**
	 * Gets the reference for attribute trtydscf.
	 * @return the trtydscf attribute reference
	 */
	public ElementaryRangeReference getTrtydscfReference() {
		return trtydscf.getReference();
	}

	/**
	 * Getter for trtydscf attribute.
	 * @return trtydscf attribute
	 */
	public String getTrtydscf() {
		return trtydscf.getValue();
	}

	/**
	 * Setter for trtydscf attribute.
	 * @param trtydscf the new value of trtydscf
	 */
	public void setTrtydscf(String trtydscf) {
		this.trtydscf.setValue(trtydscf);
	}
	/**
	 * Gets the reference for attribute trtydsca.
	 * @return the trtydsca attribute reference
	 */
	public ElementaryRangeReference getTrtydscaReference() {
		return trtydsca.getReference();
	}

	/**
	 * Getter for trtydsca attribute.
	 * @return trtydsca attribute
	 */
	public String getTrtydsca() {
		return trtydsca.getValue();
	}

	/**
	 * Setter for trtydsca attribute.
	 * @param trtydsca the new value of trtydsca
	 */
	public void setTrtydsca(String trtydsca) {
		this.trtydsca.setValue(trtydsca);
	}
	/**
	 * Gets the reference for attribute trtydsci.
	 * @return the trtydsci attribute reference
	 */
	public ElementaryRangeReference getTrtydsciReference() {
		return trtydsci.getReference();
	}

	/**
	 * Getter for trtydsci attribute.
	 * @return trtydsci attribute
	 */
	public String getTrtydsci() {
		return trtydsci.getValue();
	}

	/**
	 * Setter for trtydsci attribute.
	 * @param trtydsci the new value of trtydsci
	 */
	public void setTrtydsci(String trtydsci) {
		this.trtydsci.setValue(trtydsci);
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
	 * Gets the reference for attribute fkeysl.
	 * @return the fkeysl attribute reference
	 */
	public ElementaryRangeReference getFkeyslReference() {
		return fkeysl.getReference();
	}

	/**
	 * Getter for fkeysl attribute.
	 * @return fkeysl attribute
	 */
	public int getFkeysl() {
		return fkeysl.getValue();
	}

	/**
	 * Setter for fkeysl attribute.
	 * @param fkeysl the new value of fkeysl
	 */
	public void setFkeysl(int fkeysl) {
		this.fkeysl.setValue(fkeysl);
	}
	/**
	 * Gets the reference for attribute fkeysf.
	 * @return the fkeysf attribute reference
	 */
	public ElementaryRangeReference getFkeysfReference() {
		return fkeysf.getReference();
	}

	/**
	 * Getter for fkeysf attribute.
	 * @return fkeysf attribute
	 */
	public String getFkeysf() {
		return fkeysf.getValue();
	}

	/**
	 * Setter for fkeysf attribute.
	 * @param fkeysf the new value of fkeysf
	 */
	public void setFkeysf(String fkeysf) {
		this.fkeysf.setValue(fkeysf);
	}
	/**
	 * Gets the reference for attribute fkeysa.
	 * @return the fkeysa attribute reference
	 */
	public ElementaryRangeReference getFkeysaReference() {
		return fkeysa.getReference();
	}

	/**
	 * Getter for fkeysa attribute.
	 * @return fkeysa attribute
	 */
	public String getFkeysa() {
		return fkeysa.getValue();
	}

	/**
	 * Setter for fkeysa attribute.
	 * @param fkeysa the new value of fkeysa
	 */
	public void setFkeysa(String fkeysa) {
		this.fkeysa.setValue(fkeysa);
	}
	/**
	 * Gets the reference for attribute fkeysi.
	 * @return the fkeysi attribute reference
	 */
	public ElementaryRangeReference getFkeysiReference() {
		return fkeysi.getReference();
	}

	/**
	 * Getter for fkeysi attribute.
	 * @return fkeysi attribute
	 */
	public String getFkeysi() {
		return fkeysi.getValue();
	}

	/**
	 * Setter for fkeysi attribute.
	 * @param fkeysi the new value of fkeysi
	 */
	public void setFkeysi(String fkeysi) {
		this.fkeysi.setValue(fkeysi);
	}
	/**
	 * Gets the reference for attribute fkey04l.
	 * @return the fkey04l attribute reference
	 */
	public ElementaryRangeReference getFkey04lReference() {
		return fkey04l.getReference();
	}

	/**
	 * Getter for fkey04l attribute.
	 * @return fkey04l attribute
	 */
	public int getFkey04l() {
		return fkey04l.getValue();
	}

	/**
	 * Setter for fkey04l attribute.
	 * @param fkey04l the new value of fkey04l
	 */
	public void setFkey04l(int fkey04l) {
		this.fkey04l.setValue(fkey04l);
	}
	/**
	 * Gets the reference for attribute fkey04f.
	 * @return the fkey04f attribute reference
	 */
	public ElementaryRangeReference getFkey04fReference() {
		return fkey04f.getReference();
	}

	/**
	 * Getter for fkey04f attribute.
	 * @return fkey04f attribute
	 */
	public String getFkey04f() {
		return fkey04f.getValue();
	}

	/**
	 * Setter for fkey04f attribute.
	 * @param fkey04f the new value of fkey04f
	 */
	public void setFkey04f(String fkey04f) {
		this.fkey04f.setValue(fkey04f);
	}
	/**
	 * Gets the reference for attribute fkey04a.
	 * @return the fkey04a attribute reference
	 */
	public ElementaryRangeReference getFkey04aReference() {
		return fkey04a.getReference();
	}

	/**
	 * Getter for fkey04a attribute.
	 * @return fkey04a attribute
	 */
	public String getFkey04a() {
		return fkey04a.getValue();
	}

	/**
	 * Setter for fkey04a attribute.
	 * @param fkey04a the new value of fkey04a
	 */
	public void setFkey04a(String fkey04a) {
		this.fkey04a.setValue(fkey04a);
	}
	/**
	 * Gets the reference for attribute fkey04i.
	 * @return the fkey04i attribute reference
	 */
	public ElementaryRangeReference getFkey04iReference() {
		return fkey04i.getReference();
	}

	/**
	 * Getter for fkey04i attribute.
	 * @return fkey04i attribute
	 */
	public String getFkey04i() {
		return fkey04i.getValue();
	}

	/**
	 * Setter for fkey04i attribute.
	 * @param fkey04i the new value of fkey04i
	 */
	public void setFkey04i(String fkey04i) {
		this.fkey04i.setValue(fkey04i);
	}
	/**
	 * Gets the reference for attribute fkey05l.
	 * @return the fkey05l attribute reference
	 */
	public ElementaryRangeReference getFkey05lReference() {
		return fkey05l.getReference();
	}

	/**
	 * Getter for fkey05l attribute.
	 * @return fkey05l attribute
	 */
	public int getFkey05l() {
		return fkey05l.getValue();
	}

	/**
	 * Setter for fkey05l attribute.
	 * @param fkey05l the new value of fkey05l
	 */
	public void setFkey05l(int fkey05l) {
		this.fkey05l.setValue(fkey05l);
	}
	/**
	 * Gets the reference for attribute fkey05f.
	 * @return the fkey05f attribute reference
	 */
	public ElementaryRangeReference getFkey05fReference() {
		return fkey05f.getReference();
	}

	/**
	 * Getter for fkey05f attribute.
	 * @return fkey05f attribute
	 */
	public String getFkey05f() {
		return fkey05f.getValue();
	}

	/**
	 * Setter for fkey05f attribute.
	 * @param fkey05f the new value of fkey05f
	 */
	public void setFkey05f(String fkey05f) {
		this.fkey05f.setValue(fkey05f);
	}
	/**
	 * Gets the reference for attribute fkey05a.
	 * @return the fkey05a attribute reference
	 */
	public ElementaryRangeReference getFkey05aReference() {
		return fkey05a.getReference();
	}

	/**
	 * Getter for fkey05a attribute.
	 * @return fkey05a attribute
	 */
	public String getFkey05a() {
		return fkey05a.getValue();
	}

	/**
	 * Setter for fkey05a attribute.
	 * @param fkey05a the new value of fkey05a
	 */
	public void setFkey05a(String fkey05a) {
		this.fkey05a.setValue(fkey05a);
	}
	/**
	 * Gets the reference for attribute fkey05i.
	 * @return the fkey05i attribute reference
	 */
	public ElementaryRangeReference getFkey05iReference() {
		return fkey05i.getReference();
	}

	/**
	 * Getter for fkey05i attribute.
	 * @return fkey05i attribute
	 */
	public String getFkey05i() {
		return fkey05i.getValue();
	}

	/**
	 * Setter for fkey05i attribute.
	 * @param fkey05i the new value of fkey05i
	 */
	public void setFkey05i(String fkey05i) {
		this.fkey05i.setValue(fkey05i);
	}
	/**
	 * Gets the reference for attribute fkey06l.
	 * @return the fkey06l attribute reference
	 */
	public ElementaryRangeReference getFkey06lReference() {
		return fkey06l.getReference();
	}

	/**
	 * Getter for fkey06l attribute.
	 * @return fkey06l attribute
	 */
	public int getFkey06l() {
		return fkey06l.getValue();
	}

	/**
	 * Setter for fkey06l attribute.
	 * @param fkey06l the new value of fkey06l
	 */
	public void setFkey06l(int fkey06l) {
		this.fkey06l.setValue(fkey06l);
	}
	/**
	 * Gets the reference for attribute fkey06f.
	 * @return the fkey06f attribute reference
	 */
	public ElementaryRangeReference getFkey06fReference() {
		return fkey06f.getReference();
	}

	/**
	 * Getter for fkey06f attribute.
	 * @return fkey06f attribute
	 */
	public String getFkey06f() {
		return fkey06f.getValue();
	}

	/**
	 * Setter for fkey06f attribute.
	 * @param fkey06f the new value of fkey06f
	 */
	public void setFkey06f(String fkey06f) {
		this.fkey06f.setValue(fkey06f);
	}
	/**
	 * Gets the reference for attribute fkey06a.
	 * @return the fkey06a attribute reference
	 */
	public ElementaryRangeReference getFkey06aReference() {
		return fkey06a.getReference();
	}

	/**
	 * Getter for fkey06a attribute.
	 * @return fkey06a attribute
	 */
	public String getFkey06a() {
		return fkey06a.getValue();
	}

	/**
	 * Setter for fkey06a attribute.
	 * @param fkey06a the new value of fkey06a
	 */
	public void setFkey06a(String fkey06a) {
		this.fkey06a.setValue(fkey06a);
	}
	/**
	 * Gets the reference for attribute fkey06i.
	 * @return the fkey06i attribute reference
	 */
	public ElementaryRangeReference getFkey06iReference() {
		return fkey06i.getReference();
	}

	/**
	 * Getter for fkey06i attribute.
	 * @return fkey06i attribute
	 */
	public String getFkey06i() {
		return fkey06i.getValue();
	}

	/**
	 * Setter for fkey06i attribute.
	 * @param fkey06i the new value of fkey06i
	 */
	public void setFkey06i(String fkey06i) {
		this.fkey06i.setValue(fkey06i);
	}
	/**
	 * Gets the reference for attribute fkey12l.
	 * @return the fkey12l attribute reference
	 */
	public ElementaryRangeReference getFkey12lReference() {
		return fkey12l.getReference();
	}

	/**
	 * Getter for fkey12l attribute.
	 * @return fkey12l attribute
	 */
	public int getFkey12l() {
		return fkey12l.getValue();
	}

	/**
	 * Setter for fkey12l attribute.
	 * @param fkey12l the new value of fkey12l
	 */
	public void setFkey12l(int fkey12l) {
		this.fkey12l.setValue(fkey12l);
	}
	/**
	 * Gets the reference for attribute fkey12f.
	 * @return the fkey12f attribute reference
	 */
	public ElementaryRangeReference getFkey12fReference() {
		return fkey12f.getReference();
	}

	/**
	 * Getter for fkey12f attribute.
	 * @return fkey12f attribute
	 */
	public String getFkey12f() {
		return fkey12f.getValue();
	}

	/**
	 * Setter for fkey12f attribute.
	 * @param fkey12f the new value of fkey12f
	 */
	public void setFkey12f(String fkey12f) {
		this.fkey12f.setValue(fkey12f);
	}
	/**
	 * Gets the reference for attribute fkey12a.
	 * @return the fkey12a attribute reference
	 */
	public ElementaryRangeReference getFkey12aReference() {
		return fkey12a.getReference();
	}

	/**
	 * Getter for fkey12a attribute.
	 * @return fkey12a attribute
	 */
	public String getFkey12a() {
		return fkey12a.getValue();
	}

	/**
	 * Setter for fkey12a attribute.
	 * @param fkey12a the new value of fkey12a
	 */
	public void setFkey12a(String fkey12a) {
		this.fkey12a.setValue(fkey12a);
	}
	/**
	 * Gets the reference for attribute fkey12i.
	 * @return the fkey12i attribute reference
	 */
	public ElementaryRangeReference getFkey12iReference() {
		return fkey12i.getReference();
	}

	/**
	 * Getter for fkey12i attribute.
	 * @return fkey12i attribute
	 */
	public String getFkey12i() {
		return fkey12i.getValue();
	}

	/**
	 * Setter for fkey12i attribute.
	 * @param fkey12i the new value of fkey12i
	 */
	public void setFkey12i(String fkey12i) {
		this.fkey12i.setValue(fkey12i);
	}
	
	/**
	 * Gets the reference for attribute ctrtupao.
	 * @return the ctrtupao attribute reference
	 */
	public RangeReference getCtrtupaoReference() {
		return ctrtupao.getReference();
	}	
				
	/**
	 * Setter for ctrtupao .
	 */
   	public void setCtrtupao(RangeReference reference) {
       	ctrtupao.getReference().setBytes(reference.getBytes());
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
	 * Gets the reference for attribute trtypcdc.
	 * @return the trtypcdc attribute reference
	 */
	public ElementaryRangeReference getTrtypcdcReference() {
		return trtypcdc.getReference();
	}

	/**
	 * Getter for trtypcdc attribute.
	 * @return trtypcdc attribute
	 */
	public String getTrtypcdc() {
		return trtypcdc.getValue();
	}

	/**
	 * Setter for trtypcdc attribute.
	 * @param trtypcdc the new value of trtypcdc
	 */
	public void setTrtypcdc(String trtypcdc) {
		this.trtypcdc.setValue(trtypcdc);
	}
	/**
	 * Gets the reference for attribute trtypcdp.
	 * @return the trtypcdp attribute reference
	 */
	public ElementaryRangeReference getTrtypcdpReference() {
		return trtypcdp.getReference();
	}

	/**
	 * Getter for trtypcdp attribute.
	 * @return trtypcdp attribute
	 */
	public String getTrtypcdp() {
		return trtypcdp.getValue();
	}

	/**
	 * Setter for trtypcdp attribute.
	 * @param trtypcdp the new value of trtypcdp
	 */
	public void setTrtypcdp(String trtypcdp) {
		this.trtypcdp.setValue(trtypcdp);
	}
	/**
	 * Gets the reference for attribute trtypcdh.
	 * @return the trtypcdh attribute reference
	 */
	public ElementaryRangeReference getTrtypcdhReference() {
		return trtypcdh.getReference();
	}

	/**
	 * Getter for trtypcdh attribute.
	 * @return trtypcdh attribute
	 */
	public String getTrtypcdh() {
		return trtypcdh.getValue();
	}

	/**
	 * Setter for trtypcdh attribute.
	 * @param trtypcdh the new value of trtypcdh
	 */
	public void setTrtypcdh(String trtypcdh) {
		this.trtypcdh.setValue(trtypcdh);
	}
	/**
	 * Gets the reference for attribute trtypcdv.
	 * @return the trtypcdv attribute reference
	 */
	public ElementaryRangeReference getTrtypcdvReference() {
		return trtypcdv.getReference();
	}

	/**
	 * Getter for trtypcdv attribute.
	 * @return trtypcdv attribute
	 */
	public String getTrtypcdv() {
		return trtypcdv.getValue();
	}

	/**
	 * Setter for trtypcdv attribute.
	 * @param trtypcdv the new value of trtypcdv
	 */
	public void setTrtypcdv(String trtypcdv) {
		this.trtypcdv.setValue(trtypcdv);
	}
	/**
	 * Gets the reference for attribute trtypcdo.
	 * @return the trtypcdo attribute reference
	 */
	public ElementaryRangeReference getTrtypcdoReference() {
		return trtypcdo.getReference();
	}

	/**
	 * Getter for trtypcdo attribute.
	 * @return trtypcdo attribute
	 */
	public String getTrtypcdo() {
		return trtypcdo.getValue();
	}

	/**
	 * Setter for trtypcdo attribute.
	 * @param trtypcdo the new value of trtypcdo
	 */
	public void setTrtypcdo(String trtypcdo) {
		this.trtypcdo.setValue(trtypcdo);
	}
	/**
	 * Gets the reference for attribute trtydscc.
	 * @return the trtydscc attribute reference
	 */
	public ElementaryRangeReference getTrtydsccReference() {
		return trtydscc.getReference();
	}

	/**
	 * Getter for trtydscc attribute.
	 * @return trtydscc attribute
	 */
	public String getTrtydscc() {
		return trtydscc.getValue();
	}

	/**
	 * Setter for trtydscc attribute.
	 * @param trtydscc the new value of trtydscc
	 */
	public void setTrtydscc(String trtydscc) {
		this.trtydscc.setValue(trtydscc);
	}
	/**
	 * Gets the reference for attribute trtydscp.
	 * @return the trtydscp attribute reference
	 */
	public ElementaryRangeReference getTrtydscpReference() {
		return trtydscp.getReference();
	}

	/**
	 * Getter for trtydscp attribute.
	 * @return trtydscp attribute
	 */
	public String getTrtydscp() {
		return trtydscp.getValue();
	}

	/**
	 * Setter for trtydscp attribute.
	 * @param trtydscp the new value of trtydscp
	 */
	public void setTrtydscp(String trtydscp) {
		this.trtydscp.setValue(trtydscp);
	}
	/**
	 * Gets the reference for attribute trtydsch.
	 * @return the trtydsch attribute reference
	 */
	public ElementaryRangeReference getTrtydschReference() {
		return trtydsch.getReference();
	}

	/**
	 * Getter for trtydsch attribute.
	 * @return trtydsch attribute
	 */
	public String getTrtydsch() {
		return trtydsch.getValue();
	}

	/**
	 * Setter for trtydsch attribute.
	 * @param trtydsch the new value of trtydsch
	 */
	public void setTrtydsch(String trtydsch) {
		this.trtydsch.setValue(trtydsch);
	}
	/**
	 * Gets the reference for attribute trtydscv.
	 * @return the trtydscv attribute reference
	 */
	public ElementaryRangeReference getTrtydscvReference() {
		return trtydscv.getReference();
	}

	/**
	 * Getter for trtydscv attribute.
	 * @return trtydscv attribute
	 */
	public String getTrtydscv() {
		return trtydscv.getValue();
	}

	/**
	 * Setter for trtydscv attribute.
	 * @param trtydscv the new value of trtydscv
	 */
	public void setTrtydscv(String trtydscv) {
		this.trtydscv.setValue(trtydscv);
	}
	/**
	 * Gets the reference for attribute trtydsco.
	 * @return the trtydsco attribute reference
	 */
	public ElementaryRangeReference getTrtydscoReference() {
		return trtydsco.getReference();
	}

	/**
	 * Getter for trtydsco attribute.
	 * @return trtydsco attribute
	 */
	public String getTrtydsco() {
		return trtydsco.getValue();
	}

	/**
	 * Setter for trtydsco attribute.
	 * @param trtydsco the new value of trtydsco
	 */
	public void setTrtydsco(String trtydsco) {
		this.trtydsco.setValue(trtydsco);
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
	 * Gets the reference for attribute fkeysc.
	 * @return the fkeysc attribute reference
	 */
	public ElementaryRangeReference getFkeyscReference() {
		return fkeysc.getReference();
	}

	/**
	 * Getter for fkeysc attribute.
	 * @return fkeysc attribute
	 */
	public String getFkeysc() {
		return fkeysc.getValue();
	}

	/**
	 * Setter for fkeysc attribute.
	 * @param fkeysc the new value of fkeysc
	 */
	public void setFkeysc(String fkeysc) {
		this.fkeysc.setValue(fkeysc);
	}
	/**
	 * Gets the reference for attribute fkeysp.
	 * @return the fkeysp attribute reference
	 */
	public ElementaryRangeReference getFkeyspReference() {
		return fkeysp.getReference();
	}

	/**
	 * Getter for fkeysp attribute.
	 * @return fkeysp attribute
	 */
	public String getFkeysp() {
		return fkeysp.getValue();
	}

	/**
	 * Setter for fkeysp attribute.
	 * @param fkeysp the new value of fkeysp
	 */
	public void setFkeysp(String fkeysp) {
		this.fkeysp.setValue(fkeysp);
	}
	/**
	 * Gets the reference for attribute fkeysh.
	 * @return the fkeysh attribute reference
	 */
	public ElementaryRangeReference getFkeyshReference() {
		return fkeysh.getReference();
	}

	/**
	 * Getter for fkeysh attribute.
	 * @return fkeysh attribute
	 */
	public String getFkeysh() {
		return fkeysh.getValue();
	}

	/**
	 * Setter for fkeysh attribute.
	 * @param fkeysh the new value of fkeysh
	 */
	public void setFkeysh(String fkeysh) {
		this.fkeysh.setValue(fkeysh);
	}
	/**
	 * Gets the reference for attribute fkeysv.
	 * @return the fkeysv attribute reference
	 */
	public ElementaryRangeReference getFkeysvReference() {
		return fkeysv.getReference();
	}

	/**
	 * Getter for fkeysv attribute.
	 * @return fkeysv attribute
	 */
	public String getFkeysv() {
		return fkeysv.getValue();
	}

	/**
	 * Setter for fkeysv attribute.
	 * @param fkeysv the new value of fkeysv
	 */
	public void setFkeysv(String fkeysv) {
		this.fkeysv.setValue(fkeysv);
	}
	/**
	 * Gets the reference for attribute fkeyso.
	 * @return the fkeyso attribute reference
	 */
	public ElementaryRangeReference getFkeysoReference() {
		return fkeyso.getReference();
	}

	/**
	 * Getter for fkeyso attribute.
	 * @return fkeyso attribute
	 */
	public String getFkeyso() {
		return fkeyso.getValue();
	}

	/**
	 * Setter for fkeyso attribute.
	 * @param fkeyso the new value of fkeyso
	 */
	public void setFkeyso(String fkeyso) {
		this.fkeyso.setValue(fkeyso);
	}
	/**
	 * Gets the reference for attribute fkey04c.
	 * @return the fkey04c attribute reference
	 */
	public ElementaryRangeReference getFkey04cReference() {
		return fkey04c.getReference();
	}

	/**
	 * Getter for fkey04c attribute.
	 * @return fkey04c attribute
	 */
	public String getFkey04c() {
		return fkey04c.getValue();
	}

	/**
	 * Setter for fkey04c attribute.
	 * @param fkey04c the new value of fkey04c
	 */
	public void setFkey04c(String fkey04c) {
		this.fkey04c.setValue(fkey04c);
	}
	/**
	 * Gets the reference for attribute fkey04p.
	 * @return the fkey04p attribute reference
	 */
	public ElementaryRangeReference getFkey04pReference() {
		return fkey04p.getReference();
	}

	/**
	 * Getter for fkey04p attribute.
	 * @return fkey04p attribute
	 */
	public String getFkey04p() {
		return fkey04p.getValue();
	}

	/**
	 * Setter for fkey04p attribute.
	 * @param fkey04p the new value of fkey04p
	 */
	public void setFkey04p(String fkey04p) {
		this.fkey04p.setValue(fkey04p);
	}
	/**
	 * Gets the reference for attribute fkey04h.
	 * @return the fkey04h attribute reference
	 */
	public ElementaryRangeReference getFkey04hReference() {
		return fkey04h.getReference();
	}

	/**
	 * Getter for fkey04h attribute.
	 * @return fkey04h attribute
	 */
	public String getFkey04h() {
		return fkey04h.getValue();
	}

	/**
	 * Setter for fkey04h attribute.
	 * @param fkey04h the new value of fkey04h
	 */
	public void setFkey04h(String fkey04h) {
		this.fkey04h.setValue(fkey04h);
	}
	/**
	 * Gets the reference for attribute fkey04v.
	 * @return the fkey04v attribute reference
	 */
	public ElementaryRangeReference getFkey04vReference() {
		return fkey04v.getReference();
	}

	/**
	 * Getter for fkey04v attribute.
	 * @return fkey04v attribute
	 */
	public String getFkey04v() {
		return fkey04v.getValue();
	}

	/**
	 * Setter for fkey04v attribute.
	 * @param fkey04v the new value of fkey04v
	 */
	public void setFkey04v(String fkey04v) {
		this.fkey04v.setValue(fkey04v);
	}
	/**
	 * Gets the reference for attribute fkey04o.
	 * @return the fkey04o attribute reference
	 */
	public ElementaryRangeReference getFkey04oReference() {
		return fkey04o.getReference();
	}

	/**
	 * Getter for fkey04o attribute.
	 * @return fkey04o attribute
	 */
	public String getFkey04o() {
		return fkey04o.getValue();
	}

	/**
	 * Setter for fkey04o attribute.
	 * @param fkey04o the new value of fkey04o
	 */
	public void setFkey04o(String fkey04o) {
		this.fkey04o.setValue(fkey04o);
	}
	/**
	 * Gets the reference for attribute fkey05c.
	 * @return the fkey05c attribute reference
	 */
	public ElementaryRangeReference getFkey05cReference() {
		return fkey05c.getReference();
	}

	/**
	 * Getter for fkey05c attribute.
	 * @return fkey05c attribute
	 */
	public String getFkey05c() {
		return fkey05c.getValue();
	}

	/**
	 * Setter for fkey05c attribute.
	 * @param fkey05c the new value of fkey05c
	 */
	public void setFkey05c(String fkey05c) {
		this.fkey05c.setValue(fkey05c);
	}
	/**
	 * Gets the reference for attribute fkey05p.
	 * @return the fkey05p attribute reference
	 */
	public ElementaryRangeReference getFkey05pReference() {
		return fkey05p.getReference();
	}

	/**
	 * Getter for fkey05p attribute.
	 * @return fkey05p attribute
	 */
	public String getFkey05p() {
		return fkey05p.getValue();
	}

	/**
	 * Setter for fkey05p attribute.
	 * @param fkey05p the new value of fkey05p
	 */
	public void setFkey05p(String fkey05p) {
		this.fkey05p.setValue(fkey05p);
	}
	/**
	 * Gets the reference for attribute fkey05h.
	 * @return the fkey05h attribute reference
	 */
	public ElementaryRangeReference getFkey05hReference() {
		return fkey05h.getReference();
	}

	/**
	 * Getter for fkey05h attribute.
	 * @return fkey05h attribute
	 */
	public String getFkey05h() {
		return fkey05h.getValue();
	}

	/**
	 * Setter for fkey05h attribute.
	 * @param fkey05h the new value of fkey05h
	 */
	public void setFkey05h(String fkey05h) {
		this.fkey05h.setValue(fkey05h);
	}
	/**
	 * Gets the reference for attribute fkey05v.
	 * @return the fkey05v attribute reference
	 */
	public ElementaryRangeReference getFkey05vReference() {
		return fkey05v.getReference();
	}

	/**
	 * Getter for fkey05v attribute.
	 * @return fkey05v attribute
	 */
	public String getFkey05v() {
		return fkey05v.getValue();
	}

	/**
	 * Setter for fkey05v attribute.
	 * @param fkey05v the new value of fkey05v
	 */
	public void setFkey05v(String fkey05v) {
		this.fkey05v.setValue(fkey05v);
	}
	/**
	 * Gets the reference for attribute fkey05o.
	 * @return the fkey05o attribute reference
	 */
	public ElementaryRangeReference getFkey05oReference() {
		return fkey05o.getReference();
	}

	/**
	 * Getter for fkey05o attribute.
	 * @return fkey05o attribute
	 */
	public String getFkey05o() {
		return fkey05o.getValue();
	}

	/**
	 * Setter for fkey05o attribute.
	 * @param fkey05o the new value of fkey05o
	 */
	public void setFkey05o(String fkey05o) {
		this.fkey05o.setValue(fkey05o);
	}
	/**
	 * Gets the reference for attribute fkey06c.
	 * @return the fkey06c attribute reference
	 */
	public ElementaryRangeReference getFkey06cReference() {
		return fkey06c.getReference();
	}

	/**
	 * Getter for fkey06c attribute.
	 * @return fkey06c attribute
	 */
	public String getFkey06c() {
		return fkey06c.getValue();
	}

	/**
	 * Setter for fkey06c attribute.
	 * @param fkey06c the new value of fkey06c
	 */
	public void setFkey06c(String fkey06c) {
		this.fkey06c.setValue(fkey06c);
	}
	/**
	 * Gets the reference for attribute fkey06p.
	 * @return the fkey06p attribute reference
	 */
	public ElementaryRangeReference getFkey06pReference() {
		return fkey06p.getReference();
	}

	/**
	 * Getter for fkey06p attribute.
	 * @return fkey06p attribute
	 */
	public String getFkey06p() {
		return fkey06p.getValue();
	}

	/**
	 * Setter for fkey06p attribute.
	 * @param fkey06p the new value of fkey06p
	 */
	public void setFkey06p(String fkey06p) {
		this.fkey06p.setValue(fkey06p);
	}
	/**
	 * Gets the reference for attribute fkey06h.
	 * @return the fkey06h attribute reference
	 */
	public ElementaryRangeReference getFkey06hReference() {
		return fkey06h.getReference();
	}

	/**
	 * Getter for fkey06h attribute.
	 * @return fkey06h attribute
	 */
	public String getFkey06h() {
		return fkey06h.getValue();
	}

	/**
	 * Setter for fkey06h attribute.
	 * @param fkey06h the new value of fkey06h
	 */
	public void setFkey06h(String fkey06h) {
		this.fkey06h.setValue(fkey06h);
	}
	/**
	 * Gets the reference for attribute fkey06v.
	 * @return the fkey06v attribute reference
	 */
	public ElementaryRangeReference getFkey06vReference() {
		return fkey06v.getReference();
	}

	/**
	 * Getter for fkey06v attribute.
	 * @return fkey06v attribute
	 */
	public String getFkey06v() {
		return fkey06v.getValue();
	}

	/**
	 * Setter for fkey06v attribute.
	 * @param fkey06v the new value of fkey06v
	 */
	public void setFkey06v(String fkey06v) {
		this.fkey06v.setValue(fkey06v);
	}
	/**
	 * Gets the reference for attribute fkey06o.
	 * @return the fkey06o attribute reference
	 */
	public ElementaryRangeReference getFkey06oReference() {
		return fkey06o.getReference();
	}

	/**
	 * Getter for fkey06o attribute.
	 * @return fkey06o attribute
	 */
	public String getFkey06o() {
		return fkey06o.getValue();
	}

	/**
	 * Setter for fkey06o attribute.
	 * @param fkey06o the new value of fkey06o
	 */
	public void setFkey06o(String fkey06o) {
		this.fkey06o.setValue(fkey06o);
	}
	/**
	 * Gets the reference for attribute fkey12c.
	 * @return the fkey12c attribute reference
	 */
	public ElementaryRangeReference getFkey12cReference() {
		return fkey12c.getReference();
	}

	/**
	 * Getter for fkey12c attribute.
	 * @return fkey12c attribute
	 */
	public String getFkey12c() {
		return fkey12c.getValue();
	}

	/**
	 * Setter for fkey12c attribute.
	 * @param fkey12c the new value of fkey12c
	 */
	public void setFkey12c(String fkey12c) {
		this.fkey12c.setValue(fkey12c);
	}
	/**
	 * Gets the reference for attribute fkey12p.
	 * @return the fkey12p attribute reference
	 */
	public ElementaryRangeReference getFkey12pReference() {
		return fkey12p.getReference();
	}

	/**
	 * Getter for fkey12p attribute.
	 * @return fkey12p attribute
	 */
	public String getFkey12p() {
		return fkey12p.getValue();
	}

	/**
	 * Setter for fkey12p attribute.
	 * @param fkey12p the new value of fkey12p
	 */
	public void setFkey12p(String fkey12p) {
		this.fkey12p.setValue(fkey12p);
	}
	/**
	 * Gets the reference for attribute fkey12h.
	 * @return the fkey12h attribute reference
	 */
	public ElementaryRangeReference getFkey12hReference() {
		return fkey12h.getReference();
	}

	/**
	 * Getter for fkey12h attribute.
	 * @return fkey12h attribute
	 */
	public String getFkey12h() {
		return fkey12h.getValue();
	}

	/**
	 * Setter for fkey12h attribute.
	 * @param fkey12h the new value of fkey12h
	 */
	public void setFkey12h(String fkey12h) {
		this.fkey12h.setValue(fkey12h);
	}
	/**
	 * Gets the reference for attribute fkey12v.
	 * @return the fkey12v attribute reference
	 */
	public ElementaryRangeReference getFkey12vReference() {
		return fkey12v.getReference();
	}

	/**
	 * Getter for fkey12v attribute.
	 * @return fkey12v attribute
	 */
	public String getFkey12v() {
		return fkey12v.getValue();
	}

	/**
	 * Setter for fkey12v attribute.
	 * @param fkey12v the new value of fkey12v
	 */
	public void setFkey12v(String fkey12v) {
		this.fkey12v.setValue(fkey12v);
	}
	/**
	 * Gets the reference for attribute fkey12o.
	 * @return the fkey12o attribute reference
	 */
	public ElementaryRangeReference getFkey12oReference() {
		return fkey12o.getReference();
	}

	/**
	 * Getter for fkey12o attribute.
	 * @return fkey12o attribute
	 */
	public String getFkey12o() {
		return fkey12o.getValue();
	}

	/**
	 * Setter for fkey12o attribute.
	 * @param fkey12o the new value of fkey12o
	 */
	public void setFkey12o(String fkey12o) {
		this.fkey12o.setValue(fkey12o);
	}
}
