package co.edu.udistrital.minipig.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * ConexionBD - Gestiona la única conexión a la base de datos MySQL (patrón Singleton).
 *
 * <p>Propósito: Proveer una única instancia de conexión JDBC durante toda la ejecución.
 * Se comunica con: {@link MinipigDAO} (único consumidor).
 * Principio SOLID: SRP - Solo gestiona la conexión a BD.
 * Patrón: Singleton thread-safe.</p>
 *
 * <p>Credenciales descritas en: data/db_info.txt</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class ConexionBD {

    /** Única instancia Singleton. */
    private static ConexionBD instancia;

    /** Objeto de conexión JDBC. */
    private Connection conexion;

    /** URL de conexión. Ajustar credenciales según data/db_info.txt */
    private static final String URL      = "jdbc:mysql://localhost:3306/minipigs?useSSL=false";
    /** Usuario de la BD. */
    private static final String USUARIO  = "root";
    /** Contraseña de la BD. */
    private static final String PASSWORD = "";

    /**
     * Constructor privado (Singleton). Carga el driver y establece conexión.
     * @throws SQLException si el driver no se encuentra o falla la conexión
     */
    private ConexionBD() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            this.conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL no encontrado. Añada mysql-connector-j.jar en lib/", e);
        }
    }

    /**
     * Retorna la única instancia de ConexionBD (Singleton thread-safe).
     * Crea nueva instancia si no existe o si la conexión está cerrada.
     * @return instancia única de ConexionBD
     * @throws SQLException si no se puede establecer conexión
     */
    public static synchronized ConexionBD getInstancia() throws SQLException {
        if (instancia == null || instancia.conexion.isClosed()) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    /**
     * Retorna el objeto Connection JDBC activo.
     * @return conexión JDBC
     */
    public Connection getConexion() {
        return conexion;
    }

    /**
     * Cierra la conexión de forma segura.
     * @throws SQLException si ocurre error al cerrar
     */
    public void cerrarConexion() throws SQLException {
        if (conexion != null && !conexion.isClosed()) {
            conexion.close();
        }
    }
}
