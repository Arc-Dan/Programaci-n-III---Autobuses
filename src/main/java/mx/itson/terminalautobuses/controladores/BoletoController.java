/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.controladores;

import java.util.ArrayList;
import mx.itson.terminalautobuses.entidades.Boleto;
import mx.itson.terminalautobuses.modelos.BoletoModel;

/**
 *
 * @author dag13
 */
public class BoletoController {
    
    BoletoModel modelo = new BoletoModel();
    
    //Métodos:
    public boolean crear(Boleto boleto){
        return modelo.crear(boleto);
    }
    
    public boolean editar(Boleto boleto){
        return modelo.editar(boleto);
    }
    
    public boolean eliminar(Boleto boleto){
        return modelo.eliminar(boleto);
    }
    
    public ArrayList<Boleto> listar(){
        ArrayList<Boleto> lista = modelo.listar();
        return lista;
    }
}