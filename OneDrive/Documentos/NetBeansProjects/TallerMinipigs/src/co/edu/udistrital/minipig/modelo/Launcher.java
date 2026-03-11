package co.edu.udistrital.minipig.modelo;

import co.edu.udistrital.minipig.controlador.ControlVentana;

import javax.swing.SwingUtilities;

/**
 * Launcher - Único punto de entrada de la aplicación.
 *
 * <p>Propósito: Iniciar la ejecución invocando únicamente el ControlVentana.
 * NO crea objetos del modelo, NO asigna valores, NO crea interfaces directamente,
 * NO contiene lógica de negocio alguna.
 * Principio SOLID: SRP - Solo ser el punto de entrada del sistema.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class Launcher {

    /**
     * Método principal. Inicia la aplicación en el hilo EDT de Swing.
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ControlVentana controlVentana = new ControlVentana();
            controlVentana.iniciar();
        });
    }
}
