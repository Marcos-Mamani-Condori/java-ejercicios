/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package consultasMysql;

/**
 *
 * @author MARCOS
 */
public class consultarsql {
    public class consultarsql extends conexion.conectarMysql1{
        public void listartodo(){
            estudiante est;
            connection conn;
            PreparedStatement ps;
            ResultSet rs;
            String sql = "select * from estudiante";
            try {
                conn = establecerConexion();
                ps = conn.prepareStatement(sql);
                rs= ps.executeQuery();
                while(rs.next){
                    est = new estudiante();
                    est.setCodigo(rs.getInt("codigo"));
                    est.setApellidos(rs.getString("apellidos"));
                    est.setNombres(rs.getString("nombres"));
                    est.setEdad(rs.getI)
                }
            } catch (Exception e) {
            }
        }
    }
}
