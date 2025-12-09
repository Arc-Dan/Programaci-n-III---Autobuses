/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.controladores;

import java.util.ArrayList;
import mx.itson.terminalautobuses.entidades.Autobus;
import mx.itson.terminalautobuses.modelos.AutobusModel;

/**
 *
 * @author dag13
 */
public class AutobusController {
    
    AutobusModel modelo = new AutobusModel();
    
    //Métodos:
    public boolean crear(Autobus autobus){
        return modelo.crear(autobus);
    }
    
    public boolean editar(Autobus autobus){
        return modelo.editar(autobus);
    }
    
    public boolean eliminar(Autobus autobus){
        return modelo.eliminar(autobus);
    }
    
    public ArrayList<Autobus> listar(){
        ArrayList<Autobus> lista = modelo.listar();
        return lista;
    }
    
    public Autobus getForID(int id){
         return modelo.getForID(id);
    }
}