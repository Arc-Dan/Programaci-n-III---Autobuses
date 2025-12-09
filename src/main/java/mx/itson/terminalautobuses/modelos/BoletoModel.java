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
import mx.itson.terminalautobuses.controladores.AutobusController;
import mx.itson.terminalautobuses.controladores.PasajeroController;
import mx.itson.terminalautobuses.entidades.Boleto;

/**
 *
 * @author dag13
 */
public class BoletoModel {
    
    Conexion con = new Conexion();
    PasajeroController pasajeroController = new PasajeroController();
    AutobusController autobusController = new AutobusController();
    
    public boolean crear(Boleto boleto){
        try {
            con.query("INSERT INTO boletos(pasajero,autobus,precio,fecha_compra,origen,destino)"
            + " VALUES("+boleto.getPasajero().getId()+","+boleto.getAutobus().getId()+","+boleto.getPrecio()+",'"+boleto.getFechaCompra()+"','"+boleto.getOrigen()+"','"+boleto.getDestino()+"')"
            );
        return true;
        } catch (Exception e) { 
            return false;       
        }
    }
    
    public boolean editar(Boleto boleto){
        try{
            con.query("UPDATE boletos SET "
                    + "pasajero="+boleto.getPasajero().getId()+","
                    + "autobus="+boleto.getAutobus().getId()+","
                    + "precio="+boleto.getPrecio()+","
                    + "fecha_compra='"+boleto.getFechaCompra()+"',"
                    + "origen='"+boleto.getOrigen()+"',"
                    + "destino='"+boleto.getDestino()+"' "
                    + "WHERE id="+boleto.getId()
            );

            return true;
            
        }catch(Exception e){
            return false;
        }
    }
    
    public boolean eliminar(Boleto boleto){
        try {
          con.query("DELETE FROM boletos where id ="+boleto.getId());
          return true;
        } catch (Exception e) {
          return false;
        }
    }    
    public ArrayList<Boleto> listar(){
        ArrayList<Boleto> lista = new ArrayList<>(); 
        ResultSet rs = con.select( "SELECT * FROM boletos"); 
        try {
            while(rs.next()){ 
                lista.add(new Boleto(
                    rs.getInt("id"),
                    pasajeroController.getForID( rs.getInt("pasajero") ),
                    autobusController.getForID( rs.getInt("autobus") ),
                    rs.getDouble("precio"),
                    rs.getString("fecha_compra"),
                    rs.getString("origen"),
                    rs.getString("destino")
                    ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(BoletoModel.class.getName()).log(Level.SEVERE, null, ex);
        }        
        return lista;
    }    
}