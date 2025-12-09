/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.controladores;

import java.util.ArrayList;
import mx.itson.terminalautobuses.entidades.PasajeroBD;
import mx.itson.terminalautobuses.modelos.PasajeroModel;

/**
 *
 * @author dag13
 */
public class PasajeroController {
    
    //Se crea nueva instancia de PasajeroModel
    PasajeroModel modelo = new PasajeroModel();
    
    
    
    //Métodos:
    public boolean crear(PasajeroBD pasajero){
        return modelo.crear(pasajero);
    }
    
    public boolean editar(PasajeroBD pasajero){
        System.out.println("PasajeroController - editar() - ID: " + pasajero.getId());
        return modelo.editar(pasajero);
    }
    
    public boolean eliminar(PasajeroBD pasajero){
        return modelo.eliminar(pasajero);
    }
    
    public ArrayList<PasajeroBD> listar(){
        ArrayList<PasajeroBD> lista = modelo.listar();
        return lista;
    }
    
    public PasajeroBD getForID(int id){
         return modelo.getForID(id);
    }
    
    public void ver(){}
}