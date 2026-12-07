package com.krakedev.herencia;

public class Padre {

	private int defectos;
	private int virtudes;
	private int juguetes;
	private double totalAhorrado;
	private String nombre;

	public Padre(int defectos, int virtudes, int juguetes, String nombre) {

		this.defectos = defectos;
		this.virtudes = virtudes;
		this.juguetes = juguetes;
		this.nombre = nombre;

	}

	public String toString() {

		return "Defectos: " + defectos + " Virtudes: " + virtudes + " Juguetes: " + juguetes + " Total Ahorrado: "
				+ totalAhorrado + " Nombre: " + nombre;
	}

	public int getJuguetes() {
		return juguetes;
	}

	public void setJuguetes(int juguetes) {
		this.juguetes = juguetes;
	}

	public double getTotalAhorrado() {
		return totalAhorrado;
	}

	public void setTotalAhorrado(double totalAhorrado) {
		this.totalAhorrado = totalAhorrado;
	}

	public int getDefectos() {
		return defectos;
	}

	public void setDefectos(int defectos) {
		this.defectos = defectos;
	}

	public int getVirtudes() {
		return virtudes;
	}

	public void setVirtudes(int virtudes) {
		this.virtudes = virtudes;
	}

	public void imprimir() {

		System.out.println("Virtudes: " + virtudes);
		System.out.println("Defectos: " + defectos);

	}

	public void guardarSecreto() {

		System.out.println("Esto no se hereda");

	}

	public void ahorrar(double monto) {

		totalAhorrado += monto;

	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}
