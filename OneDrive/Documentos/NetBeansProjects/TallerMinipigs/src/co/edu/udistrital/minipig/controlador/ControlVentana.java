package co.edu.udistrital.minipig.controlador;


import co.edu.udistrital.minipig.modelo.Minipig;
import co.edu.udistrital.minipig.modelo.dao.ConexionBD;
import co.edu.udistrital.minipig.modelo.enums.Raza;
import co.edu.udistrital.minipig.vista.VentanaPrincipal;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * ControlVentana - Controlador de eventos de la interfaz gráfica.
 *
 * <p>Propósito: Mediar entre la vista ({@link VentanaPrincipal}) y la lógica de negocio
 * ({@link ControlMinipig}). Implementa ActionListener con separación OBLIGATORIA:</p>
 * <ul>
 *   <li>{@code asignarListeners()} - SOLO asigna listeners a botones.</li>
 *   <li>{@code actionPerformed()} - SOLO despacha al método handler correspondiente.</li>
 *   <li>Métodos {@code accion*()} - Lógica específica de cada operación.</li>
 * </ul>
 *
 * <p>Principio SOLID: SRP - Solo manejo de eventos de UI.
 * NO contiene SQL, ni crea objetos Minipig directamente, ni accede a BD.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class ControlVentana implements ActionListener {

    /** Referencia a la ventana principal (vista). */
    private final VentanaPrincipal ventana;

    /** Controlador de lógica de negocio. */
    private final ControlMinipig controlMinipig;

    /**
     * DTO en memoria para modificación.
     * La consulta carga aquí el minipig; la modificación actualiza este DTO y
     * LUEGO lo envía al DAO (nunca directo al DAO sin pasar por el DTO).
     */
    private Minipig dtoModificacion;

    /**
     * Constructor. Crea la ventana y el controlador de negocio.
     */
    public ControlVentana() {
        this.ventana        = new VentanaPrincipal();
        this.controlMinipig = new ControlMinipig();
        this.dtoModificacion = null;
    }

    /**
     * Inicia la aplicación: asigna listeners, carga datos y muestra la ventana.
     * Llamado solo desde el Launcher.
     */
    public void iniciar() {
        asignarListeners();
        cargarDatosIniciales();
        refrescarCombo();
        ventana.setVisible(true);
    }

    // ================== PASO 1: ASIGNAR LISTENERS ==================
    // Este método SOLO asigna. No contiene lógica de negocio.

    /**
     * Asigna ActionListeners a todos los botones de la interfaz y
     * WindowListener para el botón X de cierre.
     */
    private void asignarListeners() {
        // Consultar
        ventana.getBtnConsultarCodigo().addActionListener(this);
        ventana.getBtnConsultarMicrochip().addActionListener(this);
        ventana.getBtnConsultarRaza().addActionListener(this);
        ventana.getBtnConsultarNombre().addActionListener(this);
        // Insertar
        ventana.getBtnInsertar().addActionListener(this);
        ventana.getBtnSelecFotoInsert().addActionListener(this);
        ventana.getBtnSelecFotoModif().addActionListener(this);
        // Auto-foto al cambiar raza en insertar
        ventana.getCmbInsertRaza().addActionListener(this);
        // Modificar
        ventana.getBtnModifBuscar().addActionListener(this);
        ventana.getBtnModifGuardar().addActionListener(this);
        // Eliminar
        ventana.getBtnEliminarCodigo().addActionListener(this);
        ventana.getBtnEliminarMicrochip().addActionListener(this);
        // Generales
        ventana.getBtnLimpiar().addActionListener(this);
        ventana.getBtnSalir().addActionListener(this);
        ventana.getCmbMinipigs().addActionListener(this);

        // WindowListener para el botón X (cierre de la ventana)
        ventana.addWindowListener(new WindowAdapter() {
            /**
             * Intercepta el cierre con X y delega al handler de salir.
             * @param e evento de cierre
             */
            @Override
            public void windowClosing(WindowEvent e) {
                accionSalir();
            }
        });
    }

    // ================== PASO 2: DESPACHO DE EVENTOS ==================
    // Solo despacha. No contiene lógica de negocio.

    /**
     * Despacha el evento al método handler específico según la fuente del evento.
     * @param e evento de acción
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if      (src == ventana.getBtnConsultarCodigo())    accionConsultarPorCodigo();
        else if (src == ventana.getBtnConsultarMicrochip()) accionConsultarPorMicrochip();
        else if (src == ventana.getBtnConsultarRaza())      accionConsultarPorRaza();
        else if (src == ventana.getBtnConsultarNombre())    accionConsultarPorNombre();
        else if (src == ventana.getBtnInsertar())           accionInsertar();
        else if (src == ventana.getBtnSelecFotoInsert())    accionSeleccionarFotoInsert();
        else if (src == ventana.getBtnSelecFotoModif())     accionSeleccionarFotoModif();
        else if (src == ventana.getCmbInsertRaza())         accionAutoFotoPorRaza();
        else if (src == ventana.getBtnModifBuscar())        accionBuscarParaModificar();
        else if (src == ventana.getBtnModifGuardar())       accionGuardarModificacion();
        else if (src == ventana.getBtnEliminarCodigo())     accionEliminarPorCodigo();
        else if (src == ventana.getBtnEliminarMicrochip())  accionEliminarPorMicrochip();
        else if (src == ventana.getBtnLimpiar())            accionLimpiar();
        else if (src == ventana.getBtnSalir())              accionSalir();
        else if (src == ventana.getCmbMinipigs())           accionSeleccionarCombo();
    }

    // ================== PASO 3: HANDLERS DE CADA ACCIÓN ==================

    /**
     * Carga datos iniciales desde el archivo de propiedades.
     * Los registros incompletos se presentan al usuario para completarlos.
     */
    private void cargarDatosIniciales() {
        try {
            List<String[]> incompletos = controlMinipig.cargarDatosIniciales();
            for (String[] campos : incompletos) {
                completarRegistroIncompleto(campos);
            }
            mostrarEstado("Datos iniciales cargados.");
        } catch (IOException e) {
            mostrarEstado("Advertencia: " + e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error cargando datos iniciales: " + e.getMessage());
        }
    }

    /**
     * Solicita al usuario completar los campos nulos de un registro del properties.
     * @param campos arreglo con los datos del registro (algunos pueden ser null)
     */
    private void completarRegistroIncompleto(String[] campos) {
        List<Integer> nulos = controlMinipig.getControlPropiedades().obtenerIndicesNulos(campos);
        for (int idx : nulos) {
            String nombreCampo = controlMinipig.getControlPropiedades().nombreCampo(idx);
            String valor = JOptionPane.showInputDialog(ventana,
                    "Registro incompleto.\nIngrese el valor para: " + nombreCampo,
                    "Completar registro", JOptionPane.WARNING_MESSAGE);
            campos[idx] = (valor != null && !valor.trim().isEmpty()) ? valor.trim() : "N/A";
        }
        try {
            controlMinipig.completarEInsertar(campos);
        } catch (SQLException e) {
            mostrarError("Error al insertar registro completado: " + e.getMessage());
        }
    }

    /**
     * Consulta minipig por código y muestra sus datos con foto.
     */
    private void accionConsultarPorCodigo() {
        String codigo = ventana.getTxtConsultaCodigo().getText().trim();
        if (codigo.isEmpty()) { mostrarEstado("⚠ Ingrese un código."); return; }
        try {
            mostrarMinipig(controlMinipig.consultarPorCodigo(codigo));
        } catch (SQLException e) {
            mostrarError("Error en consulta: " + e.getMessage());
        }
    }

    /**
     * Consulta minipig por microchip y muestra sus datos con foto.
     */
    private void accionConsultarPorMicrochip() {
        String chip = ventana.getTxtConsultaMicrochip().getText().trim();
        if (chip.isEmpty()) { mostrarEstado("⚠ Ingrese un microchip."); return; }
        try {
            mostrarMinipig(controlMinipig.consultarPorMicrochip(chip));
        } catch (SQLException e) {
            mostrarError("Error en consulta: " + e.getMessage());
        }
    }

    /**
     * Consulta todos los minipigs de una raza y muestra la lista.
     */
    private void accionConsultarPorRaza() {
        String raza = ventana.getTxtConsultaRaza().getText().trim();
        if (raza.isEmpty()) { mostrarEstado("⚠ Ingrese una raza."); return; }
        try {
            mostrarLista(controlMinipig.consultarPorRaza(raza), "Raza: " + raza);
        } catch (SQLException e) {
            mostrarError("Error en consulta: " + e.getMessage());
        }
    }

    /**
     * Consulta minipigs por nombre (puede haber varios) y muestra la lista.
     */
    private void accionConsultarPorNombre() {
        String nombre = ventana.getTxtConsultaNombre().getText().trim();
        if (nombre.isEmpty()) { mostrarEstado("⚠ Ingrese un nombre."); return; }
        try {
            mostrarLista(controlMinipig.consultarPorNombre(nombre), "Nombre: " + nombre);
        } catch (SQLException e) {
            mostrarError("Error en consulta: " + e.getMessage());
        }
    }

    /**
     * Abre JFileChooser (en la Vista) y carga la ruta en el campo url_foto de insertar.
     * También previsualiza la foto seleccionada.
     */
    private void accionSeleccionarFotoInsert() {
        String ruta = ventana.seleccionarRutaFoto();
        if (ruta != null) {
            ventana.getTxtInsertUrlFoto().setText(ruta);
            ventana.mostrarFotoInsertar(ruta);
        }
    }

    /**
     * Abre JFileChooser (en la Vista) y actualiza la ruta de foto en modificar.
     */
    private void accionSeleccionarFotoModif() {
        String ruta = ventana.seleccionarRutaFoto();
        if (ruta != null) {
            ventana.getTxtModifUrlFoto().setText(ruta);
            if (dtoModificacion != null) dtoModificacion.setUrlFoto(ruta);
            cargarFoto(ruta);
        }
    }

    /**
     * Al cambiar la raza en el combo de insertar, auto-asigna la foto por defecto de esa raza.
     * El usuario puede sobreescribir con JFileChooser si lo desea.
     */
    private void accionAutoFotoPorRaza() {
        String razaSeleccionada = (String) ventana.getCmbInsertRaza().getSelectedItem();
        Raza raza = Raza.fromTexto(razaSeleccionada);
        if (raza != null && raza.getRutaImagen() != null) {
            ventana.getTxtInsertUrlFoto().setText(raza.getRutaImagen());
            ventana.mostrarFotoInsertar(raza.getRutaImagen());
        }
    }

    /**
     * Lee el formulario de inserción, construye un Minipig y lo inserta en la BD.
     */
    private void accionInsertar() {
        try {
            Minipig nuevo = leerFormInsert();
            if (nuevo == null) return;
            boolean ok = controlMinipig.insertar(nuevo);
            if (ok) {
                mostrarEstado("✅ Minipig '" + nuevo.getNombre() + "' insertado.");
                refrescarCombo();
                limpiarInsert();
            } else {
                mostrarError("El código o microchip ya existen en la base de datos.");
            }
        } catch (SQLException e) {
            mostrarError("Error al insertar: " + e.getMessage());
        }
    }

    /**
     * Busca el minipig a modificar y carga sus datos en el formulario.
     * Los datos se guardan en dtoModificacion (DTO en memoria).
     */
    private void accionBuscarParaModificar() {
        String codigo = ventana.getTxtModifBuscar().getText().trim();
        if (codigo.isEmpty()) { mostrarEstado("⚠ Ingrese el código a modificar."); return; }
        try {
            dtoModificacion = controlMinipig.consultarPorCodigo(codigo);
            if (dtoModificacion != null) {
                cargarEnFormModif(dtoModificacion);
                mostrarEstado("Minipig '" + dtoModificacion.getNombre() + "' cargado. Modifique y guarde.");
            } else {
                mostrarEstado("⚠ No se encontró minipig con código: " + codigo);
            }
        } catch (SQLException e) {
            mostrarError("Error al buscar: " + e.getMessage());
        }
    }

    /**
     * Actualiza el DTO en memoria con los nuevos datos del formulario,
     * luego envía el DTO al DAO para persistir. (NUNCA va directo al DAO).
     */
    private void accionGuardarModificacion() {
        if (dtoModificacion == null) {
            mostrarEstado("⚠ Primero busque el minipig a modificar.");
            return;
        }
        actualizarDTO();
        try {
            boolean ok = controlMinipig.actualizar(dtoModificacion);
            if (ok) {
                mostrarEstado("✅ Minipig actualizado correctamente.");
                refrescarCombo();
                dtoModificacion = null;
                limpiarModif();
            } else {
                mostrarError("No se pudo actualizar.");
            }
        } catch (SQLException e) {
            mostrarError("Error al actualizar: " + e.getMessage());
        }
    }

    /**
     * Elimina el minipig con el código indicado y refresca la lista.
     */
    private void accionEliminarPorCodigo() {
        String codigo = ventana.getTxtElimCodigo().getText().trim();
        if (codigo.isEmpty()) { mostrarEstado("⚠ Ingrese el código a eliminar."); return; }
        if (!confirmarEliminacion("código: " + codigo)) return;
        try {
            boolean ok = controlMinipig.eliminarPorCodigo(codigo);
            if (ok) { mostrarEstado("✅ Minipig eliminado."); refrescarCombo(); ventana.getTxtElimCodigo().setText(""); }
            else    { mostrarEstado("⚠ No se encontró minipig con código: " + codigo); }
        } catch (SQLException e) {
            mostrarError("Error al eliminar: " + e.getMessage());
        }
    }

    /**
     * Elimina el minipig con el microchip indicado y refresca la lista.
     */
    private void accionEliminarPorMicrochip() {
        String chip = ventana.getTxtElimMicrochip().getText().trim();
        if (chip.isEmpty()) { mostrarEstado("⚠ Ingrese el microchip a eliminar."); return; }
        if (!confirmarEliminacion("microchip: " + chip)) return;
        try {
            boolean ok = controlMinipig.eliminarPorMicrochip(chip);
            if (ok) { mostrarEstado("✅ Minipig eliminado."); refrescarCombo(); ventana.getTxtElimMicrochip().setText(""); }
            else    { mostrarEstado("⚠ No se encontró minipig con microchip: " + chip); }
        } catch (SQLException e) {
            mostrarError("Error al eliminar: " + e.getMessage());
        }
    }

    /**
     * Limpia todos los campos de texto de la interfaz.
     */
    private void accionLimpiar() {
        limpiarInsert();
        limpiarModif();
        ventana.getTxtConsultaCodigo().setText("");
        ventana.getTxtConsultaMicrochip().setText("");
        ventana.getTxtConsultaRaza().setText("");
        ventana.getTxtConsultaNombre().setText("");
        ventana.getTxtAreaResultados().setText("");
        ventana.getLblFotoConsulta().setIcon(null);
        ventana.getLblFotoConsulta().setText("");
        ventana.getTxtElimCodigo().setText("");
        ventana.getTxtElimMicrochip().setText("");
        dtoModificacion = null;
        mostrarEstado("Campos limpiados.");
    }

    /**
     * Cierra la aplicación. Antes imprime todos los minipigs en consola (MVC).
     * El texto lo genera el controlador; la consola es la "vista" de salida.
     */
    private void accionSalir() {
        int r = JOptionPane.showConfirmDialog(ventana, "¿Desea salir?", "Salir", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) return;
        try {
            // Controlador genera el texto; consola = vista de salida (respeta MVC)
            System.out.println(controlMinipig.obtenerResumenTodos());
            ConexionBD.getInstancia().cerrarConexion();
        } catch (SQLException e) {
            System.err.println("Error al cerrar BD: " + e.getMessage());
        }
        ventana.dispose();
        System.exit(0);
    }

    /**
     * Muestra los datos del minipig seleccionado en el ComboBox.
     */
    private void accionSeleccionarCombo() {
        String sel = (String) ventana.getCmbMinipigs().getSelectedItem();
        if (sel == null || sel.startsWith("--")) return;
        // Extraer código del formato "[CODIGO] Nombre (Raza)"
        String codigo = sel.replaceAll("\\[(.+?)\\].*", "$1").trim();
        try {
            mostrarMinipig(controlMinipig.consultarPorCodigo(codigo));
        } catch (SQLException e) {
            mostrarEstado("Error al cargar del combo: " + e.getMessage());
        }
    }

    // ================== MÉTODOS AUXILIARES ==================

    /**
     * Refresca el ComboBox principal con todos los minipigs de la BD.
     */
    private void refrescarCombo() {
        try {
            List<Minipig> todos = controlMinipig.consultarTodos();
            JComboBox<String> cmb = ventana.getCmbMinipigs();
            cmb.removeAllItems();
            cmb.addItem("-- Seleccione un minipig --");
            for (Minipig m : todos) cmb.addItem(m.toString());
        } catch (SQLException e) {
            mostrarEstado("Error al refrescar lista.");
        }
    }

    /**
     * Muestra los datos de un Minipig en el área de resultados y carga su foto.
     * @param m Minipig a mostrar, puede ser null
     */
    private void mostrarMinipig(Minipig m) {
        if (m == null) {
            ventana.getTxtAreaResultados().setText("No se encontró el minipig.");
            ventana.getLblFotoConsulta().setIcon(null);
            ventana.getLblFotoConsulta().setText("Sin foto");
            mostrarEstado("⚠ Minipig no encontrado.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("=== DATOS DEL MINIPIG ===\n");
        sb.append("Código:          ").append(m.getCodigo()).append("\n");
        sb.append("Nombre:          ").append(m.getNombre()).append("\n");
        sb.append("Género:          ").append(m.getGenero()).append("\n");
        sb.append("ID Microchip:    ").append(m.getIdMicrochip()).append("\n");
        sb.append("Raza:            ").append(m.getRaza()).append("\n");
        sb.append("Color:           ").append(m.getColor()).append("\n");
        sb.append("Peso:            ").append(m.getPeso()).append(" kg\n");
        sb.append("Altura:          ").append(m.getAltura()).append(" cm\n");
        sb.append("Característica 1:").append(m.getCaracteristica1()).append("\n");
        sb.append("Característica 2:").append(m.getCaracteristica2()).append("\n");
        sb.append("Foto:            ").append(m.getUrlFoto()).append("\n");
        ventana.getTxtAreaResultados().setText(sb.toString());
        cargarFoto(m.getUrlFoto());
        mostrarEstado("Minipig '" + m.getNombre() + "' encontrado.");
    }

    /**
     * Muestra una lista de minipigs en el área de resultados.
     * @param lista lista de minipigs
     * @param titulo encabezado de la búsqueda
     */
    private void mostrarLista(List<Minipig> lista, String titulo) {
        if (lista.isEmpty()) {
            ventana.getTxtAreaResultados().setText("Sin resultados para: " + titulo);
            mostrarEstado("⚠ Sin resultados.");
            return;
        }
        StringBuilder sb = new StringBuilder("Búsqueda por " + titulo + "\n");
        sb.append("─".repeat(50)).append("\n");
        for (Minipig m : lista) {
            sb.append("[").append(m.getCodigo()).append("] ")
              .append(m.getNombre()).append(" | ")
              .append(m.getRaza()).append(" | ")
              .append(m.getGenero()).append("\n");
        }
        sb.append("─".repeat(50)).append("\nTotal: ").append(lista.size()).append(" resultado(s).\n");
        ventana.getTxtAreaResultados().setText(sb.toString());
        mostrarEstado("Se encontraron " + lista.size() + " resultado(s).");
    }

    /**
     * Lee los campos del formulario de inserción y construye un Minipig.
     * @return Minipig construido, o null si hay campos inválidos
     */
    private Minipig leerFormInsert() {
        String codigo = ventana.getTxtInsertCodigo().getText().trim();
        String nombre = ventana.getTxtInsertNombre().getText().trim();
        String chip   = ventana.getTxtInsertMicrochip().getText().trim();
        if (codigo.isEmpty() || nombre.isEmpty() || chip.isEmpty()) {
            mostrarEstado("⚠ Código, nombre y microchip son obligatorios.");
            return null;
        }
        double peso = 0, altura = 0;
        try {
            String p = ventana.getTxtInsertPeso().getText().trim();
            String a = ventana.getTxtInsertAltura().getText().trim();
            if (!p.isEmpty()) peso   = Double.parseDouble(p);
            if (!a.isEmpty()) altura = Double.parseDouble(a);
        } catch (NumberFormatException e) {
            mostrarEstado("⚠ Peso y altura deben ser numéricos.");
            return null;
        }
        return new Minipig(
                codigo, nombre,
                (String) ventana.getCmbInsertGenero().getSelectedItem(),
                chip,
                (String) ventana.getCmbInsertRaza().getSelectedItem(),
                ventana.getTxtInsertColor().getText().trim(),
                peso, altura,
                ventana.getTxtInsertCarac1().getText().trim(),
                ventana.getTxtInsertCarac2().getText().trim(),
                ventana.getTxtInsertUrlFoto().getText().trim()
        );
    }

    /**
     * Carga los datos del Minipig en el formulario de modificación.
     * @param m Minipig a cargar
     */
    private void cargarEnFormModif(Minipig m) {
        ventana.getTxtModifCodigo().setText(m.getCodigo());
        ventana.getTxtModifMicrochip().setText(m.getIdMicrochip());
        ventana.getTxtModifNombre().setText(m.getNombre());
        ventana.getCmbModifGenero().setSelectedItem(m.getGenero());
        ventana.getCmbModifRaza().setSelectedItem(m.getRaza());
        ventana.getTxtModifColor().setText(m.getColor());
        ventana.getTxtModifPeso().setText(String.valueOf(m.getPeso()));
        ventana.getTxtModifAltura().setText(String.valueOf(m.getAltura()));
        ventana.getTxtModifCarac1().setText(m.getCaracteristica1());
        ventana.getTxtModifCarac2().setText(m.getCaracteristica2());
        ventana.getTxtModifUrlFoto().setText(m.getUrlFoto());
    }

    /**
     * Actualiza el DTO en memoria con los valores del formulario de modificación.
     * Solo modifica campos modificables (código y microchip quedan intactos).
     */
    private void actualizarDTO() {
        dtoModificacion.setNombre(ventana.getTxtModifNombre().getText().trim());
        dtoModificacion.setGenero((String) ventana.getCmbModifGenero().getSelectedItem());
        dtoModificacion.setRaza((String) ventana.getCmbModifRaza().getSelectedItem());
        dtoModificacion.setColor(ventana.getTxtModifColor().getText().trim());
        dtoModificacion.setCaracteristica1(ventana.getTxtModifCarac1().getText().trim());
        dtoModificacion.setCaracteristica2(ventana.getTxtModifCarac2().getText().trim());
        dtoModificacion.setUrlFoto(ventana.getTxtModifUrlFoto().getText().trim());
        try {
            String p = ventana.getTxtModifPeso().getText().trim();
            String a = ventana.getTxtModifAltura().getText().trim();
            if (!p.isEmpty()) dtoModificacion.setPeso(Double.parseDouble(p));
            if (!a.isEmpty()) dtoModificacion.setAltura(Double.parseDouble(a));
        } catch (NumberFormatException ignored) {}
    }

    /**
     * Carga y muestra una imagen desde la ruta dada en el label de foto.
     * @param ruta ruta o URL de la imagen
     */
    private void cargarFoto(String ruta) {
        if (ruta == null || ruta.isEmpty() || ruta.equals("N/A")) {
            ventana.getLblFotoConsulta().setIcon(null);
            ventana.getLblFotoConsulta().setText("Sin foto");
            return;
        }
        try {
            ImageIcon icon = new ImageIcon(ruta);
            if (icon.getIconWidth() > 0) {
                java.awt.Image img = icon.getImage().getScaledInstance(115, 115, java.awt.Image.SCALE_SMOOTH);
                ventana.getLblFotoConsulta().setIcon(new ImageIcon(img));
                ventana.getLblFotoConsulta().setText("");
            } else {
                ventana.getLblFotoConsulta().setIcon(null);
                ventana.getLblFotoConsulta().setText("No disponible");
            }
        } catch (Exception e) {
            ventana.getLblFotoConsulta().setText("No disponible");
        }
    }

    /**
     * Muestra diálogo de confirmación antes de eliminar.
     * @param descripcion texto descriptivo del elemento a eliminar
     * @return true si el usuario confirma
     */
    private boolean confirmarEliminacion(String descripcion) {
        return JOptionPane.showConfirmDialog(ventana,
                "¿Confirma eliminar el minipig con " + descripcion + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                == JOptionPane.YES_OPTION;
    }

    /** Limpia los campos del formulario de inserción. */
    private void limpiarInsert() {
        ventana.getTxtInsertCodigo().setText("");
        ventana.getTxtInsertNombre().setText("");
        ventana.getTxtInsertMicrochip().setText("");
        ventana.getTxtInsertColor().setText("");
        ventana.getTxtInsertPeso().setText("");
        ventana.getTxtInsertAltura().setText("");
        ventana.getTxtInsertCarac1().setText("");
        ventana.getTxtInsertCarac2().setText("");
        ventana.getTxtInsertUrlFoto().setText("");
    }

    /** Limpia los campos del formulario de modificación. */
    private void limpiarModif() {
        ventana.getTxtModifBuscar().setText("");
        ventana.getTxtModifCodigo().setText("");
        ventana.getTxtModifMicrochip().setText("");
        ventana.getTxtModifNombre().setText("");
        ventana.getTxtModifColor().setText("");
        ventana.getTxtModifPeso().setText("");
        ventana.getTxtModifAltura().setText("");
        ventana.getTxtModifCarac1().setText("");
        ventana.getTxtModifCarac2().setText("");
        ventana.getTxtModifUrlFoto().setText("");
    }

    /**
     * Actualiza la barra de estado de la ventana.
     * @param mensaje texto a mostrar
     */
    private void mostrarEstado(String mensaje) {
        ventana.getLblEstado().setText("  " + mensaje);
    }

    /**
     * Muestra un diálogo de error.
     * @param mensaje descripción del error
     */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(ventana, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
        mostrarEstado("❌ " + mensaje);
    }
}
