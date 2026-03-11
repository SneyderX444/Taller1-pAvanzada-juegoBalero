package co.edu.udistrital.minipig.modelo.dao;

import co.edu.udistrital.minipig.modelo.Minipig;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MinipigDAO - Implementación del patrón DAO + Singleton para la entidad Minipig.
 *
 * <p>Propósito: CENTRALIZAR todas las operaciones SQL del sistema. Ninguna otra
 * clase debe contener código SQL.
 * Se comunica con: {@link ConexionBD} (conexión) e implementa {@link IMinipigDAO}.
 * Principio SOLID: SRP - Solo persistencia CRUD de Minipig en BD.
 *                  DIP - Implementa la abstracción IMinipigDAO.
 * Patrón: DAO + Singleton.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class MinipigDAO implements IMinipigDAO {

    /** Única instancia Singleton del DAO. */
    private static MinipigDAO instancia;

    /** Nombre de la tabla en la base de datos. */
    private static final String TABLA = "informacion";

    /**
     * Constructor privado (Singleton).
     */
    private MinipigDAO() {}

    /**
     * Retorna la única instancia de MinipigDAO (Singleton thread-safe).
     * @return instancia única de MinipigDAO
     */
    public static synchronized MinipigDAO getInstancia() {
        if (instancia == null) {
            instancia = new MinipigDAO();
        }
        return instancia;
    }

    /** {@inheritDoc} */
    @Override
    public boolean insertar(Minipig m) throws SQLException {
        String sql = "INSERT INTO " + TABLA +
                " (codigo,nombre,genero,id_microchip,raza,color,peso,altura,caracteristica1,caracteristica2,url_foto)" +
                " VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, m.getCodigo());
            ps.setString(2, m.getNombre());
            ps.setString(3, m.getGenero());
            ps.setString(4, m.getIdMicrochip());
            ps.setString(5, m.getRaza());
            ps.setString(6, m.getColor());
            ps.setDouble(7, m.getPeso());
            ps.setDouble(8, m.getAltura());
            ps.setString(9, m.getCaracteristica1());
            ps.setString(10, m.getCaracteristica2());
            ps.setString(11, m.getUrlFoto());
            return ps.executeUpdate() > 0;
        }
    }

    /** {@inheritDoc} */
    @Override
    public Minipig consultarPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT * FROM " + TABLA + " WHERE codigo=?";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public Minipig consultarPorMicrochip(String idMicrochip) throws SQLException {
        String sql = "SELECT * FROM " + TABLA + " WHERE id_microchip=?";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, idMicrochip);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public List<Minipig> consultarPorRaza(String raza) throws SQLException {
        String sql = "SELECT * FROM " + TABLA + " WHERE raza=?";
        List<Minipig> lista = new ArrayList<>();
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, raza);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }

    /** {@inheritDoc} */
    @Override
    public List<Minipig> consultarPorNombre(String nombre) throws SQLException {
        String sql = "SELECT * FROM " + TABLA + " WHERE nombre LIKE ?";
        List<Minipig> lista = new ArrayList<>();
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }

    /** {@inheritDoc} */
    @Override
    public List<Minipig> consultarTodos() throws SQLException {
        String sql = "SELECT * FROM " + TABLA + " ORDER BY codigo";
        List<Minipig> lista = new ArrayList<>();
        try (Statement st = ConexionBD.getInstancia().getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    /** {@inheritDoc} */
    @Override
    public boolean actualizar(Minipig m) throws SQLException {
        String sql = "UPDATE " + TABLA +
                " SET nombre=?,genero=?,raza=?,color=?,peso=?,altura=?,caracteristica1=?,caracteristica2=?,url_foto=?" +
                " WHERE codigo=?";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getGenero());
            ps.setString(3, m.getRaza());
            ps.setString(4, m.getColor());
            ps.setDouble(5, m.getPeso());
            ps.setDouble(6, m.getAltura());
            ps.setString(7, m.getCaracteristica1());
            ps.setString(8, m.getCaracteristica2());
            ps.setString(9, m.getUrlFoto());
            ps.setString(10, m.getCodigo());
            return ps.executeUpdate() > 0;
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean eliminarPorCodigo(String codigo) throws SQLException {
        String sql = "DELETE FROM " + TABLA + " WHERE codigo=?";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean eliminarPorMicrochip(String idMicrochip) throws SQLException {
        String sql = "DELETE FROM " + TABLA + " WHERE id_microchip=?";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, idMicrochip);
            return ps.executeUpdate() > 0;
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean existe(String codigo, String idMicrochip) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + TABLA + " WHERE codigo=? OR id_microchip=?";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.setString(2, idMicrochip);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    /**
     * Mapea una fila del ResultSet a un objeto Minipig.
     * Método auxiliar privado reutilizado por todas las consultas.
     * @param rs ResultSet posicionado en la fila actual
     * @return objeto Minipig construido
     * @throws SQLException si ocurre error al leer el ResultSet
     */
    private Minipig mapear(ResultSet rs) throws SQLException {
        return new Minipig(
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getString("genero"),
                rs.getString("id_microchip"),
                rs.getString("raza"),
                rs.getString("color"),
                rs.getDouble("peso"),
                rs.getDouble("altura"),
                rs.getString("caracteristica1"),
                rs.getString("caracteristica2"),
                rs.getString("url_foto")
        );
    }
}
