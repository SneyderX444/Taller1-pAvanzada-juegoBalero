package co.edu.udistrital.minipig.modelo.dao;

import co.edu.udistrital.minipig.modelo.Minipig;
import java.sql.SQLException;
import java.util.List;

/**
 * IMinipigDAO - Interfaz del patrón DAO para la entidad Minipig.
 *
 * <p>Propósito: Definir el contrato de operaciones CRUD, desacoplando la lógica
 * de negocio de la implementación de persistencia.
 * Se comunica con: {@link MinipigDAO} (implementación) y
 * {@link co.edu.udistrital.minipig.controller.ControlMinipig} (consumidor).
 * Principio SOLID: DIP - Las capas superiores dependen de esta abstracción.
 *                  ISP - Interfaz específica para Minipig.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public interface IMinipigDAO {

    /**
     * Inserta un nuevo minipig en la base de datos.
     * @param minipig objeto a insertar
     * @return true si fue exitoso
     * @throws SQLException si ocurre error de BD
     */
    boolean insertar(Minipig minipig) throws SQLException;

    /**
     * Consulta un minipig por su código.
     * @param codigo código a buscar
     * @return Minipig encontrado o null
     * @throws SQLException si ocurre error de BD
     */
    Minipig consultarPorCodigo(String codigo) throws SQLException;

    /**
     * Consulta un minipig por ID de microchip.
     * @param idMicrochip microchip a buscar
     * @return Minipig encontrado o null
     * @throws SQLException si ocurre error de BD
     */
    Minipig consultarPorMicrochip(String idMicrochip) throws SQLException;

    /**
     * Consulta todos los minipigs de una raza.
     * @param raza nombre de la raza
     * @return lista de minipigs de esa raza
     * @throws SQLException si ocurre error de BD
     */
    List<Minipig> consultarPorRaza(String raza) throws SQLException;

    /**
     * Consulta todos los minipigs con un nombre dado.
     * @param nombre nombre a buscar (puede haber varios)
     * @return lista de minipigs con ese nombre
     * @throws SQLException si ocurre error de BD
     */
    List<Minipig> consultarPorNombre(String nombre) throws SQLException;

    /**
     * Retorna todos los minipigs almacenados.
     * @return lista completa de minipigs
     * @throws SQLException si ocurre error de BD
     */
    List<Minipig> consultarTodos() throws SQLException;

    /**
     * Actualiza los datos modificables de un minipig (NO modifica código ni microchip).
     * @param minipig objeto con datos actualizados
     * @return true si fue exitoso
     * @throws SQLException si ocurre error de BD
     */
    boolean actualizar(Minipig minipig) throws SQLException;

    /**
     * Elimina un minipig por código.
     * @param codigo código del minipig a eliminar
     * @return true si fue exitoso
     * @throws SQLException si ocurre error de BD
     */
    boolean eliminarPorCodigo(String codigo) throws SQLException;

    /**
     * Elimina un minipig por ID de microchip.
     * @param idMicrochip microchip del minipig a eliminar
     * @return true si fue exitoso
     * @throws SQLException si ocurre error de BD
     */
    boolean eliminarPorMicrochip(String idMicrochip) throws SQLException;

    /**
     * Verifica si ya existe un minipig con ese código o microchip.
     * @param codigo código a verificar
     * @param idMicrochip microchip a verificar
     * @return true si ya existe
     * @throws SQLException si ocurre error de BD
     */
    boolean existe(String codigo, String idMicrochip) throws SQLException;
}
