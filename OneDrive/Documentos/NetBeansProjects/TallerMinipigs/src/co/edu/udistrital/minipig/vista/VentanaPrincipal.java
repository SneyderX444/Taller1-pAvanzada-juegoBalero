package co.edu.udistrital.minipig.vista;

import co.edu.udistrital.minipig.modelo.enums.Genero;
import co.edu.udistrital.minipig.modelo.enums.Raza;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

/**
 * VentanaPrincipal - Ventana principal de la aplicación de gestión de Minipigs.
 *
 * <p>Propósito: Definir y organizar ÚNICAMENTE los componentes visuales.
 * No contiene lógica de negocio, no usa objetos del modelo, no hace validaciones.
 * Expone componentes con getters para que {@link co.edu.udistrital.minipig.controller.ControlVentana}
 * asigne los listeners.
 * Principio SOLID: SRP - Solo construcción y layout de la interfaz.</p>
 *
 * <p>PROHIBIDO en esta clase: objetos Minipig, SQL, lógica de negocio, validaciones.</p>
 *
 * @author Grupo Programacion Avanzada
 * @version 1.0
 */
public class VentanaPrincipal extends JFrame {

    // ===== PALETA DE COLORES =====
    /** Color fondo principal. */
    public static final Color C_FONDO   = new Color(255, 245, 247);
    /** Color primario de botones. */
    public static final Color C_BOTON   = new Color(198, 79, 120);
    /** Color del encabezado. */
    public static final Color C_HEADER  = new Color(220, 80, 130);
    /** Color de borde de campos. */
    public static final Color C_BORDE   = new Color(220, 160, 180);
    /** Color de texto principal. */
    public static final Color C_TEXTO   = new Color(60, 30, 45);
    /** Color panel interno. */
    public static final Color C_PANEL   = Color.WHITE;

    // ===== CONSULTA =====
    private JTextField txtConsultaCodigo, txtConsultaMicrochip, txtConsultaRaza, txtConsultaNombre;
    private JButton btnConsultarCodigo, btnConsultarMicrochip, btnConsultarRaza, btnConsultarNombre;
    private JTextArea txtAreaResultados;
    private JLabel lblFotoConsulta;

    // ===== INSERTAR =====
    private JTextField txtInsertCodigo, txtInsertNombre, txtInsertMicrochip;
    private JTextField txtInsertColor, txtInsertPeso, txtInsertAltura;
    private JTextField txtInsertCarac1, txtInsertCarac2, txtInsertUrlFoto;
    private JComboBox<String> cmbInsertGenero, cmbInsertRaza;
    private JButton btnInsertar, btnSelecFotoInsert;
    private JButton btnSelecFotoModif;
    private JFileChooser fileChooser;
    private JLabel lblFotoInsertar;

    // ===== MODIFICAR =====
    private JTextField txtModifBuscar;
    private JTextField txtModifCodigo, txtModifMicrochip;   // solo lectura
    private JTextField txtModifNombre, txtModifColor, txtModifPeso;
    private JTextField txtModifAltura, txtModifCarac1, txtModifCarac2, txtModifUrlFoto;
    private JComboBox<String> cmbModifGenero, cmbModifRaza;
    private JButton btnModifBuscar, btnModifGuardar;

    // ===== ELIMINAR =====
    private JTextField txtElimCodigo, txtElimMicrochip;
    private JButton btnEliminarCodigo, btnEliminarMicrochip;
    private JLabel lblElimInfo;

    // ===== GENERALES =====
    private JComboBox<String> cmbMinipigs;
    private JButton btnLimpiar, btnSalir;
    private JLabel lblEstado;

    /**
     * Constructor. Inicializa y organiza todos los componentes.
     */
    public VentanaPrincipal() {
        inicializar();
        construirLayout();
        configurar();
    }

    /** Inicializa todos los componentes con sus propiedades visuales. */
    private void inicializar() {
        // Combos cargados desde enums (respeta OCP - no Strings quemados)
        String[] generos = new String[Genero.values().length];
        for (int i = 0; i < Genero.values().length; i++) generos[i] = Genero.values()[i].getEtiqueta();
        String[] razas = new String[Raza.values().length];
        for (int i = 0; i < Raza.values().length; i++) razas[i] = Raza.values()[i].getNombre();

        txtConsultaCodigo    = campo(); txtConsultaMicrochip = campo();
        txtConsultaRaza      = campo(); txtConsultaNombre    = campo();
        btnConsultarCodigo    = boton("Buscar");  btnConsultarMicrochip = boton("Buscar");
        btnConsultarRaza      = boton("Buscar");  btnConsultarNombre    = boton("Buscar");
        txtAreaResultados     = new JTextArea(8, 42);
        txtAreaResultados.setEditable(false);
        txtAreaResultados.setFont(new Font("Monospaced", Font.PLAIN, 12));
        lblFotoConsulta = fotoLabel();

        txtInsertCodigo = campo(); txtInsertNombre = campo(); txtInsertMicrochip = campo();
        txtInsertColor  = campo(); txtInsertPeso   = campo(); txtInsertAltura    = campo();
        txtInsertCarac1 = campo(); txtInsertCarac2 = campo(); txtInsertUrlFoto   = campoSoloLectura();
        cmbInsertGenero = combo(generos); cmbInsertRaza = combo(razas);
        btnInsertar         = boton("➕ Insertar Minipig");
        btnSelecFotoInsert  = boton("🖼 Seleccionar Foto");
        lblFotoInsertar     = fotoLabel();

        // JFileChooser - componente Swing, pertenece a la Vista (SRP)
        fileChooser = new JFileChooser("data/Imagenes_Cerditos");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Imágenes (jpg, png)", "jpg", "jpeg", "png"));
        fileChooser.setDialogTitle("Seleccionar foto del minipig");

        txtModifBuscar    = campo();
        txtModifCodigo    = campoSoloLectura(); txtModifMicrochip = campoSoloLectura();
        txtModifNombre    = campo(); txtModifColor  = campo(); txtModifPeso    = campo();
        txtModifAltura    = campo(); txtModifCarac1 = campo(); txtModifCarac2  = campo();
        txtModifUrlFoto   = campoSoloLectura();
        cmbModifGenero    = combo(generos); cmbModifRaza = combo(razas);
        btnModifBuscar      = boton("Cargar");
        btnModifGuardar     = boton("💾 Guardar Cambios");
        btnSelecFotoModif   = boton("🖼 Seleccionar Foto");

        txtElimCodigo    = campo(); txtElimMicrochip    = campo();
        btnEliminarCodigo    = boton("Eliminar"); btnEliminarMicrochip = boton("Eliminar");
        lblElimInfo = new JLabel("Ingrese código o microchip del minipig a eliminar");
        lblElimInfo.setFont(new Font("Arial", Font.ITALIC, 12));
        lblElimInfo.setForeground(C_TEXTO);

        cmbMinipigs = new JComboBox<>();
        cmbMinipigs.setFont(new Font("Arial", Font.PLAIN, 13));
        btnLimpiar  = boton("🧹 Limpiar");
        btnSalir    = botonSalir("🚪 Salir");
        lblEstado   = new JLabel("  Bienvenido al sistema de gestión de Minipigs");
        lblEstado.setFont(new Font("Arial", Font.PLAIN, 11));
        lblEstado.setForeground(new Color(100, 50, 70));
    }

    /** Construye el layout completo de la ventana. */
    private void construirLayout() {
        setLayout(new BorderLayout(5, 5));
        getContentPane().setBackground(C_FONDO);
        add(header(), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(5, 5));
        centro.setBackground(C_FONDO);
        centro.setBorder(new EmptyBorder(5, 10, 5, 10));
        centro.add(panelCombo(), BorderLayout.NORTH);
        centro.add(tabs(), BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);
        add(footer(), BorderLayout.SOUTH);
    }

    /** @return panel encabezado con título */
    private JPanel header() {
        JPanel p = new JPanel(new GridLayout(2,1,3,3));
        p.setBackground(C_HEADER);
        p.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel t = new JLabel("🐷  SISTEMA DE GESTIÓN DE MINIPIGS", SwingConstants.CENTER);
        t.setFont(new Font("Arial", Font.BOLD, 22));
        t.setForeground(Color.WHITE);
        JLabel s = new JLabel("Universidad Distrital Francisco José de Caldas · Programación Avanzada", SwingConstants.CENTER);
        s.setFont(new Font("Arial", Font.PLAIN, 12));
        s.setForeground(new Color(255, 220, 230));
        p.add(t); p.add(s);
        return p;
    }

    /** @return panel combo principal */
    private JPanel panelCombo() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        p.setBackground(C_FONDO);
        p.setBorder(titulo("Minipigs Registrados"));
        JLabel l = new JLabel("Seleccionar: ");
        l.setFont(new Font("Arial", Font.BOLD, 13));
        l.setForeground(C_TEXTO);
        cmbMinipigs.setPreferredSize(new Dimension(380, 30));
        p.add(l); p.add(cmbMinipigs);
        return p;
    }

    /** @return JTabbedPane con las 4 operaciones */
    private JTabbedPane tabs() {
        JTabbedPane t = new JTabbedPane();
        t.setFont(new Font("Arial", Font.BOLD, 13));
        t.addTab("🔍 Consultar",  tabConsultar());
        t.addTab("➕ Insertar",   tabInsertar());
        t.addTab("✏️ Modificar",  tabModificar());
        t.addTab("🗑️ Eliminar",   tabEliminar());
        return t;
    }

    /** @return pestaña Consultar */
    private JPanel tabConsultar() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBackground(C_FONDO);
        p.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel criterios = new JPanel(new GridBagLayout());
        criterios.setBackground(C_PANEL);
        criterios.setBorder(titulo("Criterios de Búsqueda"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        fila(criterios, g, 0, "Código:",    txtConsultaCodigo,    btnConsultarCodigo);
        fila(criterios, g, 1, "Microchip:", txtConsultaMicrochip, btnConsultarMicrochip);
        fila(criterios, g, 2, "Raza:",      txtConsultaRaza,      btnConsultarRaza);
        fila(criterios, g, 3, "Nombre:",    txtConsultaNombre,    btnConsultarNombre);

        JPanel panFoto = new JPanel(new BorderLayout(5, 5));
        panFoto.setBackground(C_PANEL);
        panFoto.setBorder(titulo("Foto"));
        panFoto.add(lblFotoConsulta, BorderLayout.CENTER);

        JPanel sup = new JPanel(new BorderLayout(8, 0));
        sup.setBackground(C_FONDO);
        sup.add(criterios, BorderLayout.CENTER);
        sup.add(panFoto, BorderLayout.EAST);

        JPanel res = new JPanel(new BorderLayout());
        res.setBackground(C_PANEL);
        res.setBorder(titulo("Resultados"));
        res.add(new JScrollPane(txtAreaResultados), BorderLayout.CENTER);

        p.add(sup, BorderLayout.NORTH);
        p.add(res, BorderLayout.CENTER);
        return p;
    }

    /** @return pestaña Insertar */
    private JPanel tabInsertar() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBackground(C_FONDO);
        p.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel f = new JPanel(new GridBagLayout());
        f.setBackground(C_PANEL);
        f.setBorder(titulo("Datos del Nuevo Minipig"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        String[] lbl = {"Código:","Nombre:","Género:","ID Microchip:","Raza:","Color:",
                         "Peso (kg):","Altura (cm):","Característica 1:","Característica 2:"};
        Component[] flds = {txtInsertCodigo,txtInsertNombre,cmbInsertGenero,txtInsertMicrochip,
                             cmbInsertRaza,txtInsertColor,txtInsertPeso,txtInsertAltura,
                             txtInsertCarac1,txtInsertCarac2};

        for (int i = 0; i < lbl.length; i++) {
            int col = (i < 5) ? 0 : 4, row = (i < 5) ? i : i - 5;
            g.gridx = col; g.gridy = row; g.weightx = 0; f.add(etiq(lbl[i]), g);
            g.gridx = col+1; g.weightx = 1; f.add(flds[i], g);
        }

        // Panel de foto con label y botón JFileChooser
        JPanel panFoto = new JPanel(new BorderLayout(4, 4));
        panFoto.setBackground(C_PANEL);
        panFoto.setBorder(titulo("Foto del Minipig"));
        panFoto.add(lblFotoInsertar, BorderLayout.CENTER);
        // URL foto (solo lectura, se llena automático o con JFileChooser)
        JPanel panUrlFoto = new JPanel(new BorderLayout(4, 4));
        panUrlFoto.setOpaque(false);
        panUrlFoto.add(txtInsertUrlFoto, BorderLayout.CENTER);
        panUrlFoto.add(btnSelecFotoInsert, BorderLayout.EAST);
        panFoto.add(panUrlFoto, BorderLayout.SOUTH);

        JPanel centro = new JPanel(new BorderLayout(8, 0));
        centro.setBackground(C_FONDO);
        centro.add(f, BorderLayout.CENTER);
        centro.add(panFoto, BorderLayout.EAST);

        JPanel bts = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bts.setBackground(C_FONDO);
        bts.add(btnInsertar);
        p.add(centro, BorderLayout.CENTER);
        p.add(bts, BorderLayout.SOUTH);
        return p;
    }

    /** @return pestaña Modificar */
    private JPanel tabModificar() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBackground(C_FONDO);
        p.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel busq = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        busq.setBackground(C_PANEL);
        busq.setBorder(titulo("Buscar por Código"));
        txtModifBuscar.setPreferredSize(new Dimension(200, 28));
        busq.add(etiq("Código:")); busq.add(txtModifBuscar); busq.add(btnModifBuscar);

        JPanel f = new JPanel(new GridBagLayout());
        f.setBackground(C_PANEL);
        f.setBorder(titulo("Datos (campos grises = no modificables)"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        String[] lbl = {"Código (*):", "Microchip (*):", "Nombre:", "Género:",
                          "Raza:", "Color:", "Peso (kg):", "Altura (cm):",
                          "Característica 1:", "Característica 2:", "URL Foto:"};
        Component[] flds = {txtModifCodigo,txtModifMicrochip,txtModifNombre,cmbModifGenero,
                              cmbModifRaza,txtModifColor,txtModifPeso,txtModifAltura,
                              txtModifCarac1,txtModifCarac2,txtModifUrlFoto};
        for (int i = 0; i < lbl.length; i++) {
            int col = (i < 6) ? 0 : 4, row = (i < 6) ? i : i - 6;
            g.gridx = col; g.gridy = row; g.weightx = 0; f.add(etiq(lbl[i]), g);
            g.gridx = col+1; g.weightx = 1; f.add(flds[i], g);
        }

        JPanel bts = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bts.setBackground(C_FONDO);
        bts.add(btnSelecFotoModif);
        bts.add(btnModifGuardar);

        p.add(busq, BorderLayout.NORTH);
        p.add(f, BorderLayout.CENTER);
        p.add(bts, BorderLayout.SOUTH);
        return p;
    }

    /** @return pestaña Eliminar */
    private JPanel tabEliminar() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(C_FONDO);

        JPanel f = new JPanel(new GridBagLayout());
        f.setBackground(C_PANEL);
        f.setBorder(titulo("Eliminar Minipig"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 15, 10, 15);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx=0; g.gridy=0; g.weightx=0; f.add(etiq("Código:"), g);
        g.gridx=1; g.weightx=1; f.add(txtElimCodigo, g);
        g.gridx=2; g.weightx=0; f.add(btnEliminarCodigo, g);

        g.gridx=0; g.gridy=1; g.weightx=0; f.add(etiq("ID Microchip:"), g);
        g.gridx=1; g.weightx=1; f.add(txtElimMicrochip, g);
        g.gridx=2; g.weightx=0; f.add(btnEliminarMicrochip, g);

        g.gridx=0; g.gridy=2; g.gridwidth=3; g.insets=new Insets(15,15,5,15);
        f.add(lblElimInfo, g);

        GridBagConstraints gp = new GridBagConstraints();
        gp.insets = new Insets(10, 15, 10, 15);
        p.add(f, gp);
        return p;
    }

    /** @return panel footer con botones y barra de estado */
    private JPanel footer() {
        JPanel f = new JPanel(new BorderLayout());
        f.setBackground(new Color(240, 220, 228));
        f.setBorder(new EmptyBorder(5, 10, 5, 10));
        JPanel bts = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 3));
        bts.setOpaque(false);
        bts.add(btnLimpiar); bts.add(btnSalir);
        f.add(lblEstado, BorderLayout.WEST);
        f.add(bts, BorderLayout.EAST);
        return f;
    }

    // ===== FÁBRICAS VISUALES =====

    /** Agrega fila con etiqueta, campo y botón al panel. */
    private void fila(JPanel p, GridBagConstraints g, int row, String lbl, JTextField txt, JButton btn) {
        g.gridx=0; g.gridy=row; g.weightx=0; p.add(etiq(lbl), g);
        g.gridx=1; g.weightx=1; txt.setPreferredSize(new Dimension(180,28)); p.add(txt, g);
        g.gridx=2; g.weightx=0; p.add(btn, g);
    }

    /** @return JTextField estilizado */
    private JTextField campo() {
        JTextField t = new JTextField();
        t.setFont(new Font("Arial", Font.PLAIN, 13));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(C_BORDE, 1, true), new EmptyBorder(3, 6, 3, 6)));
        return t;
    }

    /** @return JTextField solo lectura (gris) */
    private JTextField campoSoloLectura() {
        JTextField t = campo();
        t.setEditable(false);
        t.setBackground(new Color(245, 235, 240));
        return t;
    }

    /** @return JComboBox estilizado */
    private JComboBox<String> combo(String[] opciones) {
        JComboBox<String> c = new JComboBox<>(opciones);
        c.setFont(new Font("Arial", Font.PLAIN, 13));
        return c;
    }

    /** @return JButton con estilo principal */
    private JButton boton(String txt) {
        JButton b = new JButton(txt);
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setBackground(C_BOTON);
        b.setForeground(Color.WHITE);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(7, 14, 7, 14));
        return b;
    }

    /** @return JButton de salir (rojo oscuro) */
    private JButton botonSalir(String txt) {
        JButton b = boton(txt);
        b.setBackground(new Color(160, 50, 70));
        return b;
    }

    /** @return JLabel de etiqueta estilizado */
    private JLabel etiq(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("Arial", Font.BOLD, 12));
        l.setForeground(C_TEXTO);
        return l;
    }

    /** @return TitledBorder estilizado */
    private TitledBorder titulo(String txt) {
        TitledBorder b = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(C_BORDE, 1, true), txt);
        b.setTitleFont(new Font("Arial", Font.BOLD, 11));
        b.setTitleColor(C_BOTON);
        return b;
    }

    /** @return JLabel para mostrar foto */
    private JLabel fotoLabel() {
        JLabel l = new JLabel("", SwingConstants.CENTER);
        l.setPreferredSize(new Dimension(120, 120));
        l.setBorder(BorderFactory.createLineBorder(C_BORDE, 2));
        return l;
    }

    /** Configura propiedades generales de la ventana. */
    private void configurar() {
        setTitle("🐷 Gestión de Minipigs - Programación Avanzada UDFJC");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(900, 700));
        setPreferredSize(new Dimension(1050, 780));
        pack();
        setLocationRelativeTo(null);
    }

    // ===== GETTERS =====

    /** @return combo principal de minipigs */
    public JComboBox<String> getCmbMinipigs() { return cmbMinipigs; }
    /** @return botón limpiar */
    public JButton getBtnLimpiar() { return btnLimpiar; }
    /** @return botón salir */
    public JButton getBtnSalir() { return btnSalir; }
    /** @return label de estado */
    public JLabel getLblEstado() { return lblEstado; }
    // Consulta
    /** @return campo código consulta */
    public JTextField getTxtConsultaCodigo()    { return txtConsultaCodigo; }
    /** @return campo microchip consulta */
    public JTextField getTxtConsultaMicrochip() { return txtConsultaMicrochip; }
    /** @return campo raza consulta */
    public JTextField getTxtConsultaRaza()      { return txtConsultaRaza; }
    /** @return campo nombre consulta */
    public JTextField getTxtConsultaNombre()    { return txtConsultaNombre; }
    /** @return botón buscar por código */
    public JButton getBtnConsultarCodigo()    { return btnConsultarCodigo; }
    /** @return botón buscar por microchip */
    public JButton getBtnConsultarMicrochip() { return btnConsultarMicrochip; }
    /** @return botón buscar por raza */
    public JButton getBtnConsultarRaza()      { return btnConsultarRaza; }
    /** @return botón buscar por nombre */
    public JButton getBtnConsultarNombre()    { return btnConsultarNombre; }
    /** @return área de texto resultados */
    public JTextArea getTxtAreaResultados() { return txtAreaResultados; }
    /** @return label foto consulta */
    public JLabel getLblFotoConsulta() { return lblFotoConsulta; }
    // Insertar
    /** @return campo código insertar */
    public JTextField getTxtInsertCodigo()    { return txtInsertCodigo; }
    /** @return campo nombre insertar */
    public JTextField getTxtInsertNombre()    { return txtInsertNombre; }
    /** @return campo microchip insertar */
    public JTextField getTxtInsertMicrochip() { return txtInsertMicrochip; }
    /** @return campo color insertar */
    public JTextField getTxtInsertColor()     { return txtInsertColor; }
    /** @return campo peso insertar */
    public JTextField getTxtInsertPeso()      { return txtInsertPeso; }
    /** @return campo altura insertar */
    public JTextField getTxtInsertAltura()    { return txtInsertAltura; }
    /** @return campo caracteristica1 insertar */
    public JTextField getTxtInsertCarac1()    { return txtInsertCarac1; }
    /** @return campo caracteristica2 insertar */
    public JTextField getTxtInsertCarac2()    { return txtInsertCarac2; }
    /** @return campo url foto insertar */
    public JTextField getTxtInsertUrlFoto()   { return txtInsertUrlFoto; }
    /** @return combo género insertar */
    public JComboBox<String> getCmbInsertGenero() { return cmbInsertGenero; }
    /** @return combo raza insertar */
    public JComboBox<String> getCmbInsertRaza()   { return cmbInsertRaza; }
    /** @return botón insertar */
    public JButton getBtnInsertar() { return btnInsertar; }
    /** @return label foto insertar */
    public JLabel getLblFotoInsertar() { return lblFotoInsertar; }
    // Modificar
    /** @return campo búsqueda modificar */
    public JTextField getTxtModifBuscar()     { return txtModifBuscar; }
    /** @return campo código modificar (solo lectura) */
    public JTextField getTxtModifCodigo()     { return txtModifCodigo; }
    /** @return campo microchip modificar (solo lectura) */
    public JTextField getTxtModifMicrochip()  { return txtModifMicrochip; }
    /** @return campo nombre modificar */
    public JTextField getTxtModifNombre()     { return txtModifNombre; }
    /** @return campo color modificar */
    public JTextField getTxtModifColor()      { return txtModifColor; }
    /** @return campo peso modificar */
    public JTextField getTxtModifPeso()       { return txtModifPeso; }
    /** @return campo altura modificar */
    public JTextField getTxtModifAltura()     { return txtModifAltura; }
    /** @return campo caracteristica1 modificar */
    public JTextField getTxtModifCarac1()     { return txtModifCarac1; }
    /** @return campo caracteristica2 modificar */
    public JTextField getTxtModifCarac2()     { return txtModifCarac2; }
    /** @return campo url foto modificar */
    public JTextField getTxtModifUrlFoto()    { return txtModifUrlFoto; }
    /** @return combo género modificar */
    public JComboBox<String> getCmbModifGenero() { return cmbModifGenero; }
    /** @return combo raza modificar */
    public JComboBox<String> getCmbModifRaza()   { return cmbModifRaza; }
    /** @return botón buscar en modificar */
    public JButton getBtnModifBuscar()  { return btnModifBuscar; }
    /** @return botón guardar modificar */
    public JButton getBtnModifGuardar() { return btnModifGuardar; }
    // Eliminar
    /** @return campo código eliminar */
    public JTextField getTxtElimCodigo()    { return txtElimCodigo; }
    /** @return campo microchip eliminar */
    public JTextField getTxtElimMicrochip() { return txtElimMicrochip; }
    /** @return botón eliminar por código */
    public JButton getBtnEliminarCodigo()    { return btnEliminarCodigo; }
    /** @return botón eliminar por microchip */
    public JButton getBtnEliminarMicrochip() { return btnEliminarMicrochip; }
    /** @return label info eliminar */
    public JLabel getLblElimInfo() { return lblElimInfo; }

    /** @return botón seleccionar foto en insertar */
    public JButton getBtnSelecFotoInsert() { return btnSelecFotoInsert; }

    /** @return botón seleccionar foto en modificar */
    public JButton getBtnSelecFotoModif() { return btnSelecFotoModif; }

    /**
     * Abre el JFileChooser y retorna la ruta absoluta de la imagen seleccionada.
     * La Vista maneja el diálogo; el Controlador usa solo la ruta resultante (SRP).
     * @return ruta absoluta del archivo seleccionado, o null si se canceló
     */
    public String seleccionarRutaFoto() {
        int resultado = fileChooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            return fileChooser.getSelectedFile().getAbsolutePath();
        }
        return null;
    }

    /**
     * Muestra una imagen en el label de foto del formulario de inserción.
     * @param ruta ruta de la imagen a mostrar
     */
    public void mostrarFotoInsertar(String ruta) {
        cargarImagenEnLabel(ruta, lblFotoInsertar);
    }

    /**
     * Carga y escala una imagen en un JLabel dado.
     * @param ruta  ruta del archivo de imagen
     * @param label JLabel destino
     */
    private void cargarImagenEnLabel(String ruta, JLabel label) {
        if (ruta == null || ruta.isEmpty()) {
            label.setIcon(null);
            label.setText("Sin foto");
            return;
        }
        try {
            ImageIcon icon = new ImageIcon(ruta);
            if (icon.getIconWidth() > 0) {
                Image img = icon.getImage().getScaledInstance(115, 115, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(img));
                label.setText("");
            } else {
                label.setIcon(null);
                label.setText("No disponible");
            }
        } catch (Exception e) {
            label.setIcon(null);
            label.setText("No disponible");
        }
    }
}
