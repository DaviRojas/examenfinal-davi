package com.uisrael.vault_integration.models;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "Descuentos")
public class Descuentos {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String estado;
    private String observacion;
    private double descuento;
    
	public Long getIdDescuento() {
		return id;
	}
	public void setIdDescuento(Long id) {
		this.id = id;
	}
	
	public double getdescuento() {
		return descuento;
	}
	public void setdescuento(double descuento) {
		this.descuento = descuento;
	}
	public String getEstado() {
		return estado;
		
	}
	public void setEstado(String estado) {
		
	}
	
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
    
}
    
    