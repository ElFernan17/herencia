package com.krakedev.herencia;

public class Hija extends Padre{

	public void escucharBadBonny() {
		
		System.out.println("escuchando musica");
		
		
	}

	@Override
	public String toString() {
		return "Defectos: " + getDefectos() + " Virtudes: " + getVirtudes();
	}
	
}
