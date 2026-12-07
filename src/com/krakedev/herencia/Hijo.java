package com.krakedev.herencia;

public class Hijo extends Padre{

	public Hijo(int defectos, int virtudes, int juguetes, String nombre) {
		super(defectos, virtudes, juguetes, nombre);
		// TODO Auto-generated constructor stub
	}
	
	
	@Override
	public void ahorrar(double monto) {
		
		double total = monto / 2;
		
		setTotalAhorrado(total);
	}
	
}


