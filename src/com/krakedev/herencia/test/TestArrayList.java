package com.krakedev.herencia.test;

import java.util.ArrayList;

import com.krakedev.herencia.Hija;

public class TestArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Hija> ListaDeHijas = new ArrayList<Hija>();
		
		Hija hija1 = new Hija(3,3,3, "maria");
		
		hija1.setVirtudes(5);
		hija1.setDefectos(2);
		
		ListaDeHijas.add(hija1);
		
		
		Hija hija2 = new Hija(3,3,3, "maria");
		
		hija2.setVirtudes(5);
		hija2.setDefectos(2);
		
		ListaDeHijas.add(hija2);
		
		
		Hija hija3 = new Hija(3,3,3, "maria");
		
		hija3.setVirtudes(5);
		hija3.setDefectos(2);
		
		ListaDeHijas.add(hija3);
		
		
		System.out.println(ListaDeHijas);
		
	}

}
