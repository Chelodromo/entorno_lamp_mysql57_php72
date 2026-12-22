import java.sql.*;

public class ConMsSql {

static final String JDBC_DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
static final String DATABASE_URL = "jdbc:sqlserver://192.168.48.202;databaseName=SJSTOM";

public ConMsSql() {
}



 public static void  main(String[] args){


        conectar();

}




public static Connection conectar() {
	Connection conexion = null;


	try {
		Class.forName(JDBC_DRIVER);
	} catch (Exception e) {
	        System.out.println("Error al buscar la clase");
	        System.out.println(e.getMessage());
	}

	try {
	conexion = DriverManager.getConnection(DATABASE_URL, "sa", "unsta2020");
	System.out.println("Conexion exitosa");
	} catch (Exception e) {

	        System.out.println("Eror al hacer la conexion");
	        System.out.println(e.getMessage());

	}

	return conexion;

}

public static void HolaMundo() {

	System.out.println("HolaMUNDOOOOOOOO!!!!!");
}
}
