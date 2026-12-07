package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {

		
		Padre padre = new Padre(3, 5, 3);
		
		padre.ahorrar(10);
		
		System.out.println(padre);	
		
		
		
		Hija hija= new Hija(4, 2, 6);
		
		hija.ahorrar(10);
		
		System.out.println(hija);
		
		
		
		Hijo hijo = new Hijo(8, 3, 7);
		
		hijo.ahorrar(10);
		
		System.out.println(hijo);
		
	}

}
