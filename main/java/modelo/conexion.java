package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    private static final String URL =
            "jdbc:mysql://gateway01.us-west-2.prod.aws.tidbcloud.com:4000/dexonefit?useSSL=true&requireSSL=true&enabledTLSProtocols=TLSv1.2,TLSv1.3&serverTimezone=UTC&characterEncoding=UTF-8";

    private static final String USUARIO = "4KqmgsRf6ue5E7b.root";
    private static final String CLAVE = "C0vujwNf26Js11H8";

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "No se encontró el controlador JDBC de MySQL. Verifica MySQL Connector/J.",
                    e
            );
        }

        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
