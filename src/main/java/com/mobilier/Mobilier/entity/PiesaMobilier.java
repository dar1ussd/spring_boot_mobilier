package com.mobilier.Mobilier.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "piese_mobilier")
public class PiesaMobilier {
	@Id
	private int cod_produs;
	private String denumire;
	private String material;
	private String culoare;
	
	public PiesaMobilier() {}
	
	public PiesaMobilier(int cod_produs, String denumire, String material, String culoare) {
		this.cod_produs = cod_produs;
		this.denumire = denumire;
		this.material = material;
		this.culoare = culoare;
	}

	public int getCod_produs() {
		return cod_produs;
	}

	public void setCod_produs(int cod_produs) {
		this.cod_produs = cod_produs;
	}

	public String getDenumire() {
		return denumire;
	}

	public void setDenumire(String denumire) {
		this.denumire = denumire;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getCuloare() {
		return culoare;
	}

	public void setCuloare(String culoare) {
		this.culoare = culoare;
	}
	
	
	@Override
	public String toString() {
		return "PiesaMobilier [cod_produs=" + cod_produs + ", denumire=" + denumire + ", material=" + material
				+ ", culoare=" + culoare + "]";}
}