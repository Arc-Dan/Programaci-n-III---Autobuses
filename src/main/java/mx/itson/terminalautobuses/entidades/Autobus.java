/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.entidades;

import java.util.List;
import mx.itson.terminalautobuses.enums.Ciudad;

/**
 *
 * @author dag13
 */
public class Autobus {
    
    //Atributos
    private int id;
    private String modelo;
    private String terminal;
    private List<Asiento> asientos;

    //Constructores
    public Autobus() {}
    
    public Autobus(int id, String modelo, String terminal) {
        this.id = id;
        this.modelo = modelo;
        this.terminal = terminal;
    }
    
    public Autobus(String modelo, String terminal) {
        this.modelo = modelo;
        this.terminal = terminal;
    }

    public Autobus(int id, String modelo, String terminal, List<Asiento> asientos) {
        this.id = id;
        this.modelo = modelo;
        this.terminal = terminal;
        this.asientos = asientos;
    }

    @Override
    public String toString() {
        return modelo;
    }

    //Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getTerminal() {
        return terminal;
    }
    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }
    public List<Asiento> getAsientos() {
        return asientos;
    }
    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos;
    }
}