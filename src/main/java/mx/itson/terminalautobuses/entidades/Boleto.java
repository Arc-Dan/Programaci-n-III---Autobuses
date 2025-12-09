/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.entidades;

import mx.itson.terminalautobuses.enums.Ciudad;

/**
 *
 * @author dag13
 */
public class Boleto {
    
    //Atributos
    private int id;
    private PasajeroBD pasajero;
    private Autobus autobus;
    private double precio;
    private String fechaCompra;
    private String asiento;
    private String origen;
    private String destino;

    //Constructores
    public Boleto() {}

    public Boleto(PasajeroBD pasajero, Autobus autobus, String origen, String destino) {
        this.pasajero = pasajero;
        this.autobus = autobus;
        this.origen = origen;
        this.destino = destino;
    }
        
    public Boleto(PasajeroBD pasajero, Autobus autobus, double precio, String origen, String destino) {
        this.pasajero = pasajero;
        this.autobus = autobus;
        this.precio = precio;
        this.origen = origen;
        this.destino = destino;
    }
    
    public Boleto(int id, PasajeroBD pasajero, Autobus autobus, double precio, String fechaCompra, String origen, String destino) {
        this.id = id;
        this.pasajero = pasajero;
        this.autobus = autobus;
        this.precio = precio;
        this.fechaCompra = fechaCompra;
        this.origen = origen;
        this.destino = destino;
    }
    
    public Boleto(PasajeroBD pasajero, Autobus autobus, double precio, String fechaCompra, String origen, String destino) {
        this.pasajero = pasajero;
        this.autobus = autobus;
        this.precio = precio;
        this.fechaCompra = fechaCompra;
        this.origen = origen;
        this.destino = destino;
    }
    
    public Boleto(int id, PasajeroBD pasajero, Autobus autobus, String origen, String destino) {
        this.id = id;
        this.pasajero = pasajero;
        this.autobus = autobus;
        this.origen = origen;
        this.destino = destino;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Boleto{");
        sb.append("id=").append(id);
        sb.append(", pasajero=").append(pasajero);
        sb.append(", autobus=").append(autobus);
        sb.append(", precio=").append(precio);
        sb.append(", fechaCompra=").append(fechaCompra);
        sb.append(", asiento=").append(asiento);
        sb.append(", origen=").append(origen);
        sb.append(", destino=").append(destino);
        sb.append('}');
        return sb.toString();
    }

    //Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public PasajeroBD getPasajero() {
        return pasajero;
    }

    public void setPasajero(PasajeroBD pasajero) {
        this.pasajero = pasajero;
    }

    public Autobus getAutobus() {
        return autobus;
    }

    public void setAutobus(Autobus autobus) {
        this.autobus = autobus;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public String getAsiento() {
        return asiento;
    }

    public void setAsiento(String asiento) {
        this.asiento = asiento;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
    
}