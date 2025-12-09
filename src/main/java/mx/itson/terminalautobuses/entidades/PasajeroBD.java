/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.entidades;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author dag13
 */
public class PasajeroBD {
    private int id;
    private String nombre;
    private String apellido;
    private int edad;

    //Constructores:
    public PasajeroBD(){}
    
    public PasajeroBD(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }
    
    public PasajeroBD(int id, String nombre, String apellido, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }
    
    //Constructor con ResultSet para asignar el ID de la base de datos
    public PasajeroBD(ResultSet rs) throws SQLException {
        this.id = rs.getInt("id");
        this.nombre = rs.getString("nombre");
        this.apellido = rs.getString("apellido");
        this.edad = rs.getInt("edad");
    }

    @Override
    public String toString() {
        return nombre+" "+apellido;
    }

    //Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}