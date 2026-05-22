package com.example.demo;

public class pc {
	
	String nome;
	String marca;
	String descrizione;
	double prezzo;
	int pezzi;
	public pc(String nome, String marca, String descrizione, double prezzo, int pezzi) {
		super();
		this.nome = nome;
		this.marca = marca;
		this.descrizione = descrizione;
		this.prezzo = prezzo;
		this.pezzi = pezzi;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	public double getPrezzo() {
		return prezzo;
	}
	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}
	public int getPezzi() {
		return pezzi;
	}
	public void setPezzi(int pezzi) {
		this.pezzi = pezzi;
	}
	@Override
	public String toString() {
		return "pc [nome=" + nome + ", marca=" + marca + ", descrizione=" + descrizione + ", prezzo=" + prezzo
				+ ", pezzi=" + pezzi + "]";
	}
	
	


}
