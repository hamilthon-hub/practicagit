package proyectofinal;
import Conexion.CreateConection;
import java.sql.SQLException;
// librerias para manipular datos
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class MainPrincipal {
 public static void main(String[] args) throws SQLException {
    CreateConection  conexionPostgres = new CreateConection();
    Connection con= conexionPostgres.getConection();
      try{
          Statement smt = con.createStatement();
          String qry = "insert into cliente (nombre, apellido, limite_credito) values ('Hamilthon','Herrera','2500.25')";
          int filasInsertadas = smt.executeUpdate(qry);
          System.out.println("Total de Registros insertados "+filasInsertadas);
          smt.close();
          
      } catch (SQLException e){
          e.getMessage();
      }
    }

}
