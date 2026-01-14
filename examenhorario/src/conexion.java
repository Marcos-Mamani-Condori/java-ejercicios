

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class conexion {
    private Connection conex;
    private final String controlador;
    private final String usuario;
    private final String contraseña;
    private final String nombreBD;
    public conexion(){
        this.controlador = "com.mysql.cj.jdbc.Driver";
        this.usuario = "root";
        this.contraseña = "";
        this.nombreBD = "jdbc:mysql://localhost:3307/horario";
    }
    public Connection establecerConexion(){
        try {
            this.conex = DriverManager.getConnection(this.nombreBD,this.usuario,this.contraseña);
            if(this.conex != null){
                System.out.println("CONEXION ESTABLECIDA");
            }
           
        } catch (SQLException e) {
            System.out.println("ERROR AL CONECTAR" + e);
        }
        return this.conex;
    }
 
    public void desconectar(){
        try {
            this.conex.close();
            System.out.println("conexion cerrada");
        } catch (SQLException ex) {
            Logger.getLogger(conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public static void main(String [] args){
        conexion cn = new conexion();
        cn.establecerConexion();
       
    }
}
