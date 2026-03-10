package co.edu.udistrital.minipig.model;

/**
 * Minipig - Entidad del dominio que representa un cerdo doméstico tipo minipig.
 *
 * <p>Propósito: Almacenar los datos de un minipig como POJO puro.
 * Se comunica con: {@link co.edu.udistrital.minipig.model.dao.IMinipigDAO} para persistencia
 * y {@link co.edu.udistrital.minipig.controller.ControlMinipig} para lógica de negocio.</p>
 *
 * <p>Principio SOLID: SRP - Única responsabilidad: representar los datos de un minipig.
 * No contiene lógica de negocio, ni acceso a BD, ni interacción con UI.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class Minipig {

    /** Código único identificador. No modificable. */
    private String codigo;
    /** Nombre dado por el propietario. */
    private String nombre;
    /** Género/sexo del minipig. */
    private String genero;
    /** ID único del microchip ICA. No modificable. */
    private String idMicrochip;
    /** Raza del minipig. */
    private String raza;
    /** Color del pelaje. */
    private String color;
    /** Peso en kilogramos. */
    private double peso;
    /** Altura en centímetros. */
    private double altura;
    /** Primera característica física. */
    private String caracteristica1;
    /** Segunda característica física. */
    private String caracteristica2;
    /** Ruta o URL de la foto del minipig. */
    private String urlFoto;

    /** Constructor vacío. */
    public Minipig() {}

    /**
     * Constructor completo.
     * @param codigo         código único
     * @param nombre         nombre del propietario
     * @param genero         género (Macho/Hembra)
     * @param idMicrochip    ID del microchip ICA
     * @param raza           raza del minipig
     * @param color          color del pelaje
     * @param peso           peso en kg
     * @param altura         altura en cm
     * @param caracteristica1 primera característica
     * @param caracteristica2 segunda característica
     * @param urlFoto        ruta o URL de la foto
     */
    public Minipig(String codigo, String nombre, String genero, String idMicrochip,
                   String raza, String color, double peso, double altura,
                   String caracteristica1, String caracteristica2, String urlFoto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.genero = genero;
        this.idMicrochip = idMicrochip;
        this.raza = raza;
        this.color = color;
        this.peso = peso;
        this.altura = altura;
        this.caracteristica1 = caracteristica1;
        this.caracteristica2 = caracteristica2;
        this.urlFoto = urlFoto;
    }

    /** @return código del minipig */
    public String getCodigo() { return codigo; }
    /** @param codigo nuevo código */
    public void setCodigo(String codigo) { this.codigo = codigo; }

    /** @return nombre del minipig */
    public String getNombre() { return nombre; }
    /** @param nombre nuevo nombre */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @return género (Macho/Hembra) */
    public String getGenero() { return genero; }
    /** @param genero nuevo género */
    public void setGenero(String genero) { this.genero = genero; }

    /** @return ID del microchip */
    public String getIdMicrochip() { return idMicrochip; }
    /** @param idMicrochip nuevo ID de microchip */
    public void setIdMicrochip(String idMicrochip) { this.idMicrochip = idMicrochip; }

    /** @return raza del minipig */
    public String getRaza() { return raza; }
    /** @param raza nueva raza */
    public void setRaza(String raza) { this.raza = raza; }

    /** @return color del pelaje */
    public String getColor() { return color; }
    /** @param color nuevo color */
    public void setColor(String color) { this.color = color; }

    /** @return peso en kg */
    public double getPeso() { return peso; }
    /** @param peso nuevo peso */
    public void setPeso(double peso) { this.peso = peso; }

    /** @return altura en cm */
    public double getAltura() { return altura; }
    /** @param altura nueva altura */
    public void setAltura(double altura) { this.altura = altura; }

    /** @return primera característica */
    public String getCaracteristica1() { return caracteristica1; }
    /** @param caracteristica1 nueva característica */
    public void setCaracteristica1(String caracteristica1) { this.caracteristica1 = caracteristica1; }

    /** @return segunda característica */
    public String getCaracteristica2() { return caracteristica2; }
    /** @param caracteristica2 nueva característica */
    public void setCaracteristica2(String caracteristica2) { this.caracteristica2 = caracteristica2; }

    /** @return URL de la foto */
    public String getUrlFoto() { return urlFoto; }
    /** @param urlFoto nueva URL de foto */
    public void setUrlFoto(String urlFoto) { this.urlFoto = urlFoto; }

    /**
     * Representación en texto para ComboBox.
     * @return código y nombre del minipig
     */
    @Override
    public String toString() {
        return "[" + codigo + "] " + nombre + " (" + raza + ")";
    }
}
