package conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
public class conectarAcces {
    //atributos
    private Connection conexion;
    private final String nombreBD;
    private final String controlador;
    //constructor
    public conectarAcces (){
        this.nombreBD="D:\\bdprueba\\prueba1.accdb";
        this.controlador = "sun.jdbc.odbc.JdbcodbcDriver";
        }
        //establecer concexion
        public Connection establecerConexion(){
            try {
                this.conexion = DriverManager.getConnection("jdbc:ucanacces://");
                if (this.conexion != null)
                    System.out.println("CONEXION ESTABLECIDA");
            }
            catch (SQLException e){
                System.out.println("ERROR DE CONEXION " +e);
            }
            return this.conexion;
        }
        //desconectar conexion
        public void desconectar(){
        try {
            this.conexion.close();
        } catch (SQLException ex) {
            Logger.getLogger(conectarAcces.class.getName()).log(Level.SEVERE, null, ex);
        }
            System.out.println("CONEXION CERRADA");
        }
        //probar conexion
        public static void main (String [] args){
        conectarAcces ca = new conectarAcces();
        ca.establecerConexion();
        ca.desconectar();}
}
