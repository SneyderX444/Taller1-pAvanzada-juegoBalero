package co.edu.udistrital.minipig.modelo.enums;


/**
 * Raza - Enumeración de razas de minipig reconocidas.
 *
 * <p>Propósito: Tipar los valores de raza. Se comunica con: {@link co.edu.udistrital.minipig.model.Minipig}.
 * Principio SOLID: OCP - Extensible con nuevas razas sin modificar código existente.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public enum Raza {

    /** Raza Juliana - esbelto y atlético, la más apetecida en Colombia. */
    JULIANA("Juliana", "Juliana.jpg"),
    /** Raza Göttingen - pequeño tamaño, buena salud. */
    GOTTINGEN("Göttingen", "Gotiingen.jpg"),
    /** Raza Vietnamita - la más conocida, cuerpo robusto. */
    VIETNAMITA("Vietnamita", "Vietnamita.jpg"),
    /** Raza Kunekune - originaria de Asia, cuerpo redondo. */
    KUNEKUNE("Kunekune", "Kunekune.jpg"),
    /** Raza Yucatán - sin pelo, color grisáceo. */
    YUCATAN("Yucatán", "Yucatan.jpg"),
    /** Raza Guinea Americano - desarrollada en EEUU. */
    GUINEA_AMERICANO("Guinea Americano", "Guinea_americano.jpg"),
    /** Raza Mulefoot. */
    MULEFOOT("Mulefoot", "Mulefoot.jpg"),
    /** Raza Ossabaw Island. */
    OSSABAW_ISLAND("Ossabaw Island", "Ossabaw_Island.jpg"),
    /** Raza Meishan. */
    MEISHAN("Meishan", "Meishan.jpg"),
    /** Raza Heanford. */
    HEANFORD("Heanford", "Heanford.jpg"),
    /** Otras razas no catalogadas. */
    OTRA("Otra", null);

    /** Nombre legible de la raza. */
    private final String nombre;
    /** Nombre del archivo de imagen correspondiente a la raza. */
    private final String archivoImagen;

    /** Prefijo de ruta base de las imágenes (respeta OCP: no quemado en lógica). */
    public static final String RUTA_BASE = "data/Imagenes_Cerditos/";

    /**
     * Constructor del enum.
     * @param nombre         nombre descriptivo de la raza
     * @param archivoImagen  nombre del archivo .jpg en Imagenes_Cerditos/
     */
    Raza(String nombre, String archivoImagen) {
        this.nombre         = nombre;
        this.archivoImagen  = archivoImagen;
    }

    /**
     * Obtiene el nombre legible.
     * @return nombre de la raza
     */
    public String getNombre() { return nombre; }

    /**
     * Obtiene la ruta completa de la imagen por defecto para esta raza.
     * @return ruta relativa al archivo de imagen, o null si no tiene imagen
     */
    public String getRutaImagen() {
        return archivoImagen != null ? RUTA_BASE + archivoImagen : null;
    }

    /** @return nombre como toString */
    @Override
    public String toString() { return nombre; }

    /**
     * Obtiene Raza desde texto (insensible a mayúsculas).
     * @param texto nombre de la raza
     * @return Raza correspondiente o OTRA si no se encuentra
     */
    public static Raza fromTexto(String texto) {
        if (texto == null) return OTRA;
        for (Raza r : values()) {
            if (r.nombre.equalsIgnoreCase(texto)) return r;
        }
        return OTRA;
    }
}
