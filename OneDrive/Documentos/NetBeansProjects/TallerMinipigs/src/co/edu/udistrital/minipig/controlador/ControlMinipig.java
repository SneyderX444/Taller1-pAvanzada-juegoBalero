package co.edu.udistrital.minipig.controlador;

import co.edu.udistrital.minipig.modelo.Minipig;
import co.edu.udistrital.minipig.modelo.dao.IMinipigDAO;
import co.edu.udistrital.minipig.modelo.dao.MinipigDAO;


import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * ControlMinipig - Controlador de lógica de negocio para la entidad Minipig.
 *
 * <p>Propósito: Coordinar la lógica entre el DAO y la capa de presentación.
 * Es el ÚNICO que crea objetos Minipig a partir de datos crudos.
 * Se comunica con: {@link IMinipigDAO} (persistencia) y {@link ControlPropiedades} (propiedades).
 * Principio SOLID: SRP - Solo lógica de negocio de Minipig.
 *                  DIP - Depende de IMinipigDAO (abstracción), no de la implementación concreta.</p>
 *
 * <p>IMPORTANTE: NO debe contener código UI (JOptionPane, JFrame) ni SQL directo.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class ControlMinipig {

    /** DAO inyectado por interfaz (patrón DIP). */
    private final IMinipigDAO dao;

    /** Controlador del archivo de propiedades. */
    private final ControlPropiedades controlPropiedades;

    /** Ruta del archivo de propiedades con datos iniciales. */
    private static final String RUTA_PROPERTIES = "data/minipigs.properties";

    /**
     * Constructor. Usa MinipigDAO.getInstancia() para cumplir el patrón Singleton.
     */
    public ControlMinipig() {
        this.dao = MinipigDAO.getInstancia();
        this.controlPropiedades = new ControlPropiedades();
    }

    /**
     * Carga datos iniciales del archivo .properties a la BD.
     * Retorna los registros incompletos para que sean completados por el usuario.
     *
     * @return lista de String[] con registros que tienen campos null
     * @throws IOException  si no se puede leer el archivo
     * @throws SQLException si hay error de BD
     */
    public List<String[]> cargarDatosIniciales() throws IOException, SQLException {
        List<String[]> datosCrudos = controlPropiedades.cargarDatosCrudos(RUTA_PROPERTIES);
        List<String[]> incompletos = new ArrayList<>();

        for (String[] campos : datosCrudos) {
            if (controlPropiedades.tieneNulos(campos)) {
                incompletos.add(campos);
            } else {
                Minipig m = construirMinipig(campos);
                if (!dao.existe(m.getCodigo(), m.getIdMicrochip())) {
                    dao.insertar(m);
                }
            }
        }
        return incompletos;
    }

    /**
     * Completa e inserta un registro que tenía campos nulos del properties.
     * @param camposCompletos arreglo de 11 Strings ya completos
     * @return true si se insertó correctamente
     * @throws SQLException si hay error de BD
     */
    public boolean completarEInsertar(String[] camposCompletos) throws SQLException {
        Minipig m = construirMinipig(camposCompletos);
        if (!dao.existe(m.getCodigo(), m.getIdMicrochip())) {
            return dao.insertar(m);
        }
        return false;
    }

    /**
     * Inserta un nuevo minipig validando que no exista previamente.
     * @param minipig objeto a insertar
     * @return true si se insertó, false si ya existía
     * @throws SQLException si hay error de BD
     */
    public boolean insertar(Minipig minipig) throws SQLException {
        if (dao.existe(minipig.getCodigo(), minipig.getIdMicrochip())) return false;
        return dao.insertar(minipig);
    }

    /**
     * Consulta un minipig por código.
     * @param codigo código a buscar
     * @return Minipig encontrado o null
     * @throws SQLException si hay error de BD
     */
    public Minipig consultarPorCodigo(String codigo) throws SQLException {
        return dao.consultarPorCodigo(codigo);
    }

    /**
     * Consulta un minipig por ID de microchip.
     * @param idMicrochip microchip a buscar
     * @return Minipig encontrado o null
     * @throws SQLException si hay error de BD
     */
    public Minipig consultarPorMicrochip(String idMicrochip) throws SQLException {
        return dao.consultarPorMicrochip(idMicrochip);
    }

    /**
     * Consulta todos los minipigs de una raza.
     * @param raza nombre de la raza
     * @return lista de minipigs de esa raza
     * @throws SQLException si hay error de BD
     */
    public List<Minipig> consultarPorRaza(String raza) throws SQLException {
        return dao.consultarPorRaza(raza);
    }

    /**
     * Consulta minipigs por nombre (puede haber varios con el mismo nombre).
     * @param nombre nombre a buscar
     * @return lista de minipigs con ese nombre
     * @throws SQLException si hay error de BD
     */
    public List<Minipig> consultarPorNombre(String nombre) throws SQLException {
        return dao.consultarPorNombre(nombre);
    }

    /**
     * Retorna todos los minipigs de la BD.
     * @return lista completa de minipigs
     * @throws SQLException si hay error de BD
     */
    public List<Minipig> consultarTodos() throws SQLException {
        return dao.consultarTodos();
    }

    /**
     * Actualiza los datos modificables de un minipig (NO modifica código ni microchip).
     * @param minipig objeto con datos actualizados
     * @return true si fue exitoso
     * @throws SQLException si hay error de BD
     */
    public boolean actualizar(Minipig minipig) throws SQLException {
        return dao.actualizar(minipig);
    }

    /**
     * Elimina un minipig por código.
     * @param codigo código a eliminar
     * @return true si fue exitoso
     * @throws SQLException si hay error de BD
     */
    public boolean eliminarPorCodigo(String codigo) throws SQLException {
        return dao.eliminarPorCodigo(codigo);
    }

    /**
     * Elimina un minipig por ID de microchip.
     * @param idMicrochip microchip a eliminar
     * @return true si fue exitoso
     * @throws SQLException si hay error de BD
     */
    public boolean eliminarPorMicrochip(String idMicrochip) throws SQLException {
        return dao.eliminarPorMicrochip(idMicrochip);
    }

    /**
     * Genera texto con todos los minipigs para mostrar por consola al salir.
     * El controlador genera el texto; la vista (consola) solo lo imprime (MVC).
     * @return String con resumen de todos los minipigs
     * @throws SQLException si hay error de BD
     */
    public String obtenerResumenTodos() throws SQLException {
        List<Minipig> todos = dao.consultarTodos();
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== MINIPIGS REGISTRADOS ==========\n");
        for (Minipig m : todos) {
            sb.append("Cód: ").append(m.getCodigo())
              .append(" | Nombre: ").append(m.getNombre())
              .append(" | Raza: ").append(m.getRaza())
              .append(" | Género: ").append(m.getGenero())
              .append(" | Peso: ").append(m.getPeso()).append("kg")
              .append(" | Altura: ").append(m.getAltura()).append("cm\n");
        }
        sb.append("==========================================\n");
        sb.append("Total: ").append(todos.size()).append(" minipig(s)\n");
        return sb.toString();
    }

    /**
     * Retorna el controlador de propiedades para acceso externo (nombres de campos, etc.).
     * @return instancia de ControlPropiedades
     */
    public ControlPropiedades getControlPropiedades() {
        return controlPropiedades;
    }

    /**
     * Construye un objeto Minipig a partir de un arreglo de Strings.
     * Método privado auxiliar para centralizar la creación de objetos.
     *
     * @param c arreglo de 11 Strings: [codigo,nombre,genero,chip,raza,color,peso,altura,c1,c2,foto]
     * @return objeto Minipig construido
     */
    private Minipig construirMinipig(String[] c) {
        double peso = 0.0, altura = 0.0;
        try {
            if (c[6] != null) peso   = Double.parseDouble(c[6].replaceAll("[^0-9.]", ""));
            if (c[7] != null) altura = Double.parseDouble(c[7].replaceAll("[^0-9.]", ""));
        } catch (NumberFormatException ignored) {}

        return new Minipig(
                c[0], c[1], c[2], c[3], c[4], c[5],
                peso, altura, c[8], c[9], c[10]
        );
    }
}
