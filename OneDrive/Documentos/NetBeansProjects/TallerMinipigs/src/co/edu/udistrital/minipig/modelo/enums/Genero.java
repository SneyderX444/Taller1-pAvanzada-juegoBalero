package co.edu.udistrital.minipig.modelo.enums;



/**
 * Genero - Enumeración de géneros válidos para un minipig.
 *
 * <p>Propósito: Tipar los valores de género. Se comunica con: {@link co.edu.udistrital.minipig.model.Minipig}.
 * Principio SOLID: OCP - Abierto para extensión, cerrado para modificación.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public enum Genero {

    /** Género masculino. */
    MACHO("Macho"),
    /** Género femenino. */
    HEMBRA("Hembra");

    /** Etiqueta legible del género. */
    private final String etiqueta;

    /**
     * Constructor del enum.
     * @param etiqueta texto descriptivo
     */
    Genero(String etiqueta) { this.etiqueta = etiqueta; }

    /**
     * Obtiene la etiqueta legible.
     * @return etiqueta del género
     */
    public String getEtiqueta() { return etiqueta; }

    /** @return etiqueta como toString */
    @Override
    public String toString() { return etiqueta; }

    /**
     * Obtiene Genero desde texto (insensible a mayúsculas).
     * @param texto nombre del género
     * @return Genero correspondiente o null
     */
    public static Genero fromTexto(String texto) {
        for (Genero g : values()) {
            if (g.etiqueta.equalsIgnoreCase(texto)) return g;
        }
        return null;
    }
}
