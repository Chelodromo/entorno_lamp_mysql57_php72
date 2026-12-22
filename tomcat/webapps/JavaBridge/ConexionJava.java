//package ConexionSQL;

import java.sql.*;

public class ConexionJava {


public ConexionJava() {
}




//      private static Connection conexion;
//	static final String JDBC_DRIVER = "org.gjt.mm.mysql.Driver";
	static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
	static final String DATABASE_URL = "jdbc:mysql://lamp_symfony_db:3306/eUNSTAv3?useSSL=false&autoReconnect=true&noAccessToProcedureBodies=true";

/*      public static void setConexion(Connection con) {
                this.conexion = con;
                
        }

        public static Connection getConexion() {
                return this.conexion;

        }*/


 public static void  main(String[] args){
	

	conectar();

}


 public static Connection conectar() {
                Connection conexion = null;


                try {
//                      Class.forName("com.mysql.jdbc.Driver");
			Class.forName(JDBC_DRIVER);
                } catch (Exception e) {
                        System.out.println("Error al buscar la clase");
                        System.out.println(e.getMessage());
                }

                try {
//                        conexion = DriverManager.getConnection("jdbc:mysql://10.0.0.200","arancelario_user","arancelario@2011");
		conexion = DriverManager.getConnection(DATABASE_URL, "javabridge", "xX3JxXv4hHKH1H45sCbl8MX6bkGy");
                Class.forName("com.mysql.jdbc.Driver"); 
		System.out.println("Conexion exitosa");
                } catch (Exception e) {

                        System.out.println("Error al hacer la conexion");
                        System.out.println(e.getMessage());

               }
                return conexion;

        }
}

//        public static void HolaMundo() {
//
//                System.out.println("HolaMUNDOOOOOOOO!!!!!");
//        }

