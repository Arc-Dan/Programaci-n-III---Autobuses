/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.modelos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
//import mx.itson.terminalautobuses.controladores.TerminalController;
import mx.itson.terminalautobuses.entidades.Autobus;
import mx.itson.terminalautobuses.enums.Ciudad;

/**
 *
 * @author dag13
 */
public class AutobusModel {
    Conexion con = new Conexion();
    //TerminalController controlador = new TerminalController();

    public boolean crear(Autobus autobus){
        try {
            con.query("INSERT INTO autobuses(modelo, terminal)"
            + " VALUES('"+autobus.getModelo()+"','"+autobus.getTerminal()+"')"
            );
        return true;
        } catch (Exception e) { 
            return false;       
        }
    }
    
    public boolean editar(Autobus autobus){
        try{
            con.query("UPDATE autobuses SET "
                    + "modelo='"+autobus.getModelo()+"',"
                    + "terminal='"+autobus.getTerminal()+"' "
                    + "WHERE id="+autobus.getId()
            );

            return true;
            
        }catch(Exception e){
            return false;
        }
    }
    
    public boolean eliminar(Autobus autobus){
        try {
          int r=con.query("DELETE FROM autobuses where id ="+autobus.getId());
            System.out.println(r);
          return true;
        } catch (Exception e) {
          return false;
        }
    }
    
    public ArrayList<Autobus> listar(){
            ArrayList<Autobus> lista = new ArrayList<>(); 
            ResultSet rs = con.select( "SELECT * FROM autobuses"); 
            try {
                while(rs.next()){ 
                    lista.add(new Autobus(
                            rs.getInt("id"),
                            rs.getString("modelo"),
                            rs.getString("terminal")
                    ));
                }
            } catch (SQLException ex) {
                Logger.getLogger(AutobusModel.class.getName()).log(Level.SEVERE, null, ex);
            }        
            return lista;        
        }
    
    public Autobus getForID(int id){
        Autobus pasajero = null;
        ResultSet rs = con.select("SELECT * FROM autobuses WHERE id = " + id);
        try {
            rs.next();
            pasajero = new Autobus(
                rs.getInt("id"),
                rs.getString("modelo"),
                rs.getString("terminal")
            );
        } catch (SQLException ex) {
            Logger.getLogger(PasajeroModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return pasajero;
    }    
}