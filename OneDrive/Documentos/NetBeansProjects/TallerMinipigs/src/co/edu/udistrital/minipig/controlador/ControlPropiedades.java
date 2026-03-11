package co.edu.udistrital.minipig.controlador;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * ControlPropiedades - Lee y parsea el archivo .properties de datos iniciales.
 *
 * <p>Propósito: ÚNICA responsabilidad de leer el archivo y retornar datos crudos
 * como arreglos de String[]. NO crea objetos Minipig (eso es responsabilidad de
 * {@link ControlMinipig}).
 * Principio SOLID: SRP - Solo lee y parsea el archivo de propiedades.
 *                  OCP - No requiere modificación si cambia el modelo Minipig.</p>
 *
 * <p>IMPORTANTE: Esta clase NO debe crear objetos Minipig ni contener lógica de negocio.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class ControlPropiedades {

    /** Separador de campos en cada registro. */
    private static final String SEPARADOR = ",";

    /** Número de campos esperados por registro. */
    private static final int CAMPOS = 11;

    /** Nombres de los campos para mensajes al usuario. */
    private static final String[] NOMBRES_CAMPOS = {
        "Código","Nombre","Género","ID Microchip","Raza",
        "Color","Peso","Altura","Característica 1","Característica 2","URL Foto"
    };

    /** Constructor de ControlPropiedades. */
    public ControlPropiedades() {}

    /**
     * Carga el archivo de propiedades y retorna listas de arreglos de Strings crudos.
     * Los campos con valor "null" se retornan como null en el arreglo.
     *
     * @param rutaArchivo ruta al archivo .properties
     * @return lista de String[] con los datos de cada minipig
     * @throws IOException si el archivo no se puede leer
     */
    public List<String[]> cargarDatosCrudos(String rutaArchivo) throws IOException {
        Properties props = new Properties();
        List<String[]> resultado = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(rutaArchivo)) {
            props.load(fis);
        }

        for (String clave : props.stringPropertyNames()) {
            if (clave.toLowerCase().startsWith("minipig")) {
                String[] campos = parsearRegistro(props.getProperty(clave));
                if (campos != null) resultado.add(campos);
            }
        }
        return resultado;
    }

    /**
     * Verifica si algún campo del arreglo es null.
     * @param datos arreglo de campos
     * @return true si hay algún campo null
     */
    public boolean tieneNulos(String[] datos) {
        if (datos == null) return true;
        for (String campo : datos) {
            if (campo == null) return true;
        }
        return false;
    }

    /**
     * Retorna los índices de campos nulos en el arreglo.
     * @param datos arreglo de campos
     * @return lista de índices donde el campo es null
     */
    public List<Integer> obtenerIndicesNulos(String[] datos) {
        List<Integer> indices = new ArrayList<>();
        if (datos == null) return indices;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == null) indices.add(i);
        }
        return indices;
    }

    /**
     * Retorna el nombre legible de un campo por su índice.
     * @param indice índice del campo (0-10)
     * @return nombre legible del campo
     */
    public String nombreCampo(int indice) {
        if (indice >= 0 && indice < NOMBRES_CAMPOS.length) {
            return NOMBRES_CAMPOS[indice];
        }
        return "Campo " + indice;
    }

    /**
     * Parsea una línea del archivo de propiedades en un arreglo de campos.
     * Convierte "null" a null Java.
     *
     * @param registro línea de texto con campos separados por coma
     * @return arreglo de Strings o null si el registro es inválido
     */
    private String[] parsearRegistro(String registro) {
        if (registro == null || registro.trim().isEmpty()) return null;

        String[] partes = registro.split(SEPARADOR, -1);
        String[] campos = new String[CAMPOS];

        for (int i = 0; i < CAMPOS; i++) {
            if (i < partes.length) {
                String valor = partes[i].trim();
                campos[i] = "null".equalsIgnoreCase(valor) ? null : valor;
            } else {
                campos[i] = null;
            }
        }
        return campos;
    }
}
