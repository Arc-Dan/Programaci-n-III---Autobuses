/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.modelos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.terminalautobuses.controladores.PasajeroController;
import mx.itson.terminalautobuses.entidades.PasajeroBD;

/**
 *
 * @author dag13
 */
public class PasajeroModel {
    
    //Se crea instancia para la Conexion
    Conexion con = new Conexion();
    
    //Se crea instancia de PasajeroController para asignar el ID de la base de datos al listar
    //PasajeroController pasajeroController = new PasajeroController();
    
    public boolean crear(PasajeroBD pasajero){
        try{
            //Se coloca la consulta para guardar los datos del pasajero en la tabla: pasajeros
            con.query(
                    "INSERT INTO pasajeros(nombre, apellido, edad)"
                    + " VALUES('"+pasajero.getNombre()+"', '"+pasajero.getApellido()+"', "+pasajero.getEdad()+")"
            );
            
            return true;
            
        }catch(Exception e){
            return false;
        }
    }
    
    public boolean editar(PasajeroBD pasajero){
        try{
            System.out.println("PasajeroModel - editar() - ID del Pasajero: "+pasajero.getId());
            con.query("UPDATE pasajeros SET "
                    + "nombre='"+pasajero.getNombre()+"',"
                    + "apellido='"+pasajero.getApellido()+"',"
                    + "edad="+pasajero.getEdad()+" "
                    + "WHERE id="+pasajero.getId()
            );
            System.out.println("PasajeroModel - editar() - RETURN");
            return true;
            
        }catch(Exception e){
            System.out.println("PasajeroModel - CATCH: Error al editar...");
            return false;
        }
    }
    
    public boolean eliminar(PasajeroBD pasajero){
        try{
            con.query("DELETE FROM pasajeros WHERE id = "+pasajero.getId());
            return true;
        }catch(Exception e){
            return false;
        }
    }
    
    public ArrayList<PasajeroBD> listar(){
        //Se declara lista vacía de pasajeros:
        ArrayList<PasajeroBD> lista = new ArrayList<>();
        
        //Se importa "ResultSelt" de librería SQL y se crea instancia de la clase:
        ResultSet rs = con.select("SELECT id,nombre,apellido,edad FROM pasajeros");
        
        try {
            while(rs.next()){
                //Para cada registro de la BD, agrega nuevo pasajero a la lista vacía:
                lista.add(new PasajeroBD(rs));
                
                //pasajeroController.getForID(rs.getInt("id")),
                /*
                lista.add(new PasajeroBD(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getInt("edad")
                ));
                */
            }
        } catch (SQLException ex) {
            Logger.getLogger(PasajeroModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        //Se retorna la lista
        return lista;
    }
    
    public PasajeroBD getForID(int id){
        PasajeroBD pasajero = null;
        ResultSet rs = con.select("SELECT * FROM pasajeros WHERE id = " + id);
        try {
            rs.next();
            pasajero = new PasajeroBD(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getInt("edad")
            );
        } catch (SQLException ex) {
            Logger.getLogger(PasajeroModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return pasajero;
    }
    
            /*
            //Se actualiza el valor del ID con el de la base de datos:
            ResultSet rs = con.select("SELECT LAST_INSERT_ID() AS id");
            int id = rs.getInt("id");
            pasajero.setId(id);
            */
}