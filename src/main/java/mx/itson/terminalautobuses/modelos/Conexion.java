/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.modelos;

import java.sql.*; 
import java.util.logging.Level;
import java.util.logging.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author dag13
 */
public class Conexion {
    String usuario ="root";
    String clave = "admin";
    String url = "jdbc:mysql://localhost:3306/autobuses?useSSL=false&serverTimezone=UTC";
    Connection con;
    Statement stmt;
    ResultSet rs;

//    String url ="jdbc:mysql://pitalla.mx/db3b3p76lp779g?serverTimezone=UTC";
//    String url ="jdbc:mysql://localhost:3306/autobuses?useSSL=false&serverTimezone=UTC";


    public Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            con = DriverManager.getConnection(url,usuario,clave);
            stmt = con.createStatement(); 
        
        
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int query(String consulta){
        try {
           return stmt.executeUpdate(consulta);
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        return 0;
        }
    }
    
    public ResultSet select(String consulta){
        try {
            rs = stmt.executeQuery(consulta);
           
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return rs;
    }
      
  /*
  public static void main(String[] args){  
     
            Conexion test = new Conexion();
            
          //  test.insert("INSERT INTO pasajeros (nombre, apellido, edad) VALUES ('Jesús', 'García', '21');");
       
            test.query("INSERT INTO pasajeros(nombre,apellido,edad)"
                    + " values ('Jesús', 'García', '21');");
           
            ResultSet rs = test.select( "SELECT * FROM pasajeros");
       try {      
            while(rs.next()){
                System.out.println(rs.getString("id")+" "+rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
  
  }
*/
}
