
package co.edu.udistrital.vista;

import co.edu.udistrital.controlador.ControladorVista;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private final ControladorVista controladorVista;
    private JPanel panelContenido;
    private CardLayout cardLayout;

    private final Color colorFondo = new Color(242, 245, 249);
    private final Color colorLateral = new Color(30, 41, 59);
    private final Color colorBoton = new Color(51, 65, 85);
    private final Color colorTexto = Color.WHITE;
    private final Color colorPrincipal = new Color(37, 99, 145);

    private JTable tablaClientes;
    private JTable tablaTecnicos;
    private JTable tablaUnidades;
    private JTable tablaSolicitudes;
    private JTable tablaPendientes;
    private JTable tablaReportes;

    private JTextField campoCC;
    private JTextField campoNombreCliente;
    private JTextField campoTelefono;
    private JComboBox<String> comboTipoCliente;

    private JTextField campoIdTecnico;
    private JTextField campoNombreTecnico;
    private JTextField campoSituacion;
    private JTextField campoSector;
    private JComboBox<String> comboEspecialidad;
    private JComboBox<String> comboEstadoTecnico;

    private JComboBox<String> comboCategoriaUnidad;
    private JComboBox<String> comboEstadoUnidad;
    private JTextField campoZona;

    private JTextField campoCCSolicitud;
    private JTextField campoUbicacion;
    private JComboBox<String> comboCongestion;
    private JComboBox<String> comboRiesgo;
    private JComboBox<String> comboGravedad;

    private JComboBox<String> comboSolicitud;
    private JComboBox<String> comboUnidad;
    private JComboBox<String> comboTecnico;

    public VentanaPrincipal(ControladorVista controladorVista) {
        this.controladorVista = controladorVista;
        configurarVentana();
        inicializarComponentes();
        actualizarTodo();
    }

    private void configurarVentana() {
        setTitle("ASISTENCIA MOTOR 360");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(colorFondo);

        panelPrincipal.add(crearMenuLateral(), BorderLayout.WEST);
        panelPrincipal.add(crearPanelContenido(), BorderLayout.CENTER);

        add(panelPrincipal, BorderLayout.CENTER);
    }

    private JPanel crearMenuLateral() {
        JPanel menu = new JPanel(new BorderLayout());
        menu.setPreferredSize(new Dimension(230, 0));
        menu.setBackground(colorLateral);

        JLabel titulo = new JLabel(
            "<html><center>ASISTENCIA<br>MOTOR 360</center></html>",
            SwingConstants.CENTER
        );

        titulo.setForeground(colorTexto);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        JPanel opciones = new JPanel(new GridLayout(7, 1, 0, 10));
        opciones.setBackground(colorLateral);
        opciones.setBorder(BorderFactory.createEmptyBorder(15, 12, 15, 12));

        agregarBoton(opciones, "Inicio", "inicio");
        agregarBoton(opciones, "Clientes", "clientes");
        agregarBoton(opciones, "Técnicos", "tecnicos");
        agregarBoton(opciones, "Unidades móviles", "unidades");
        agregarBoton(opciones, "Solicitudes", "solicitudes");
        agregarBoton(opciones, "Asignaciones", "asignaciones");
        agregarBoton(opciones, "Reportes", "reportes");

        menu.add(titulo, BorderLayout.NORTH);
        menu.add(opciones, BorderLayout.CENTER);

        return menu;
    }

    private void agregarBoton(JPanel panel, String texto, String tarjeta) {
        JButton boton = new JButton(texto);

        boton.setFont(new Font("Arial", Font.PLAIN, 15));
        boton.setForeground(colorTexto);
        boton.setBackground(colorBoton);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(200, 45));

        boton.addActionListener(e -> {
            cardLayout.show(panelContenido, tarjeta);

            if (tarjeta.equals("asignaciones")) {
                actualizarDatosAsignaciones();
            }

            if (tarjeta.equals("reportes")) {
                actualizarReportes();
            }
        });

        panel.add(boton);
    }

    private JPanel crearPanelContenido() {
        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(colorFondo);
        panelContenido.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        panelContenido.add(crearInicio(), "inicio");
        panelContenido.add(crearPanelClientes(), "clientes");
        panelContenido.add(crearPanelTecnicos(), "tecnicos");
        panelContenido.add(crearPanelUnidades(), "unidades");
        panelContenido.add(crearPanelSolicitudes(), "solicitudes");
        panelContenido.add(crearPanelAsignaciones(), "asignaciones");
        panelContenido.add(crearPanelReportes(), "reportes");

        return panelContenido;
    }

    private JPanel crearPanelBase(String titulo) {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(colorFondo);

        JLabel etiqueta = new JLabel(titulo);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 28));
        etiqueta.setForeground(colorLateral);

        panel.add(etiqueta, BorderLayout.NORTH);

        return panel;
    }

    private JPanel crearInicio() {
        JPanel panel = crearPanelBase("Bienvenido a Asistencia Motor 360");

        JPanel contenido = new JPanel(new GridLayout(2, 2, 15, 15));
        contenido.setBackground(colorFondo);

        contenido.add(crearTarjeta("Clientes registrados", "clientes"));
        contenido.add(crearTarjeta("Técnicos registrados", "tecnicos"));
        contenido.add(crearTarjeta("Unidades móviles", "unidades"));
        contenido.add(crearTarjeta("Solicitudes registradas", "solicitudes"));

        panel.add(contenido, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearTarjeta(String titulo, String destino) {
        JPanel tarjeta = new JPanel(new BorderLayout());
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 226, 235)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel etiqueta = new JLabel(titulo, SwingConstants.CENTER);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 18));
        etiqueta.setForeground(colorLateral);

        JButton boton = new JButton("Ver módulo");
        boton.setBackground(colorPrincipal);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.addActionListener(e -> cardLayout.show(panelContenido, destino));

        tarjeta.add(etiqueta, BorderLayout.CENTER);
        tarjeta.add(boton, BorderLayout.SOUTH);

        return tarjeta;
    }

    private JPanel crearPanelClientes() {
        JPanel panel = crearPanelBase("Gestión de clientes");

        campoCC = crearCampo();
        campoNombreCliente = crearCampo();
        campoTelefono = crearCampo();
        comboTipoCliente = new JComboBox<>(controladorVista.obtenerTiposCliente());

        JPanel formulario = crearFormulario(
            new String[]{"Cédula", "Nombre", "Tipo de cliente", "Teléfono"},
            new java.awt.Component[]{
                campoCC, campoNombreCliente, comboTipoCliente, campoTelefono
            }
        );

        JButton registrar = crearBotonPrincipal("Registrar cliente");
        registrar.addActionListener(e -> registrarCliente());

        formulario.add(registrar);

        tablaClientes = crearTabla(
            new String[]{"Cédula", "Nombre", "Tipo de cliente", "Teléfono"}
        );

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(tablaClientes), BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private void registrarCliente() {
        boolean resultado = controladorVista.registrarClienteDesdeVista(
            campoCC.getText().trim(),
            campoNombreCliente.getText().trim(),
            (String) comboTipoCliente.getSelectedItem(),
            campoTelefono.getText().trim()
        );

        mostrarResultado(resultado, "Cliente registrado correctamente.");

        if (resultado) {
            limpiarCampos(campoCC, campoNombreCliente, campoTelefono);
            actualizarClientes();
            actualizarInicio();
        }
    }

    private JPanel crearPanelTecnicos() {
        JPanel panel = crearPanelBase("Gestión de técnicos");

        campoIdTecnico = crearCampo();
        campoNombreTecnico = crearCampo();
        campoSituacion = crearCampo();
        campoSector = crearCampo();

        comboEspecialidad = new JComboBox<>(
            controladorVista.obtenerEspecialidades()
        );

        comboEstadoTecnico = new JComboBox<>(
            controladorVista.obtenerEstadosTecnico()
        );

        JPanel formulario = crearFormulario(
            new String[]{
                "Identificación",
                "Nombre",
                "Especialidad",
                "Situación actual",
                "Sector de patrullaje",
                "Estado"
            },
            new java.awt.Component[]{
                campoIdTecnico,
                campoNombreTecnico,
                comboEspecialidad,
                campoSituacion,
                campoSector,
                comboEstadoTecnico
            }
        );

        JButton registrar = crearBotonPrincipal("Registrar técnico");
        registrar.addActionListener(e -> registrarTecnico());

        formulario.add(registrar);

        tablaTecnicos = crearTabla(
            new String[]{
                "Identificación",
                "Nombre",
                "Especialidad",
                "Situación",
                "Sector",
                "Estado"
            }
        );

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(tablaTecnicos), BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private void registrarTecnico() {
        boolean resultado = controladorVista.registrarTecnicoDesdeVista(
            campoIdTecnico.getText().trim(),
            campoNombreTecnico.getText().trim(),
            (String) comboEspecialidad.getSelectedItem(),
            campoSituacion.getText().trim(),
            campoSector.getText().trim(),
            (String) comboEstadoTecnico.getSelectedItem()
        );

        mostrarResultado(resultado, "Técnico registrado correctamente.");

        if (resultado) {
            limpiarCampos(
                campoIdTecnico,
                campoNombreTecnico,
                campoSituacion,
                campoSector
            );
            actualizarTecnicos();
            actualizarDatosAsignaciones();
            actualizarInicio();
        }
    }

    private JPanel crearPanelUnidades() {
        JPanel panel = crearPanelBase("Gestión de unidades móviles");

        comboCategoriaUnidad = new JComboBox<>(
            controladorVista.obtenerCategoriasUnidad()
        );

        comboEstadoUnidad = new JComboBox<>(
            controladorVista.obtenerEstadosOperativos()
        );

        campoZona = crearCampo();

        JPanel formulario = crearFormulario(
            new String[]{"Categoría", "Estado operativo", "Zona de operación"},
            new java.awt.Component[]{
                comboCategoriaUnidad,
                comboEstadoUnidad,
                campoZona
            }
        );

        JButton registrar = crearBotonPrincipal("Registrar unidad");
        registrar.addActionListener(e -> registrarUnidad());

        formulario.add(registrar);

        tablaUnidades = crearTabla(
            new String[]{"UUID", "Categoría", "Estado operativo", "Zona"}
        );

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(tablaUnidades), BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private void registrarUnidad() {
        boolean resultado = controladorVista.registrarUnidadDesdeVista(
            (String) comboCategoriaUnidad.getSelectedItem(),
            (String) comboEstadoUnidad.getSelectedItem(),
            campoZona.getText().trim()
        );

        mostrarResultado(resultado, "Unidad móvil registrada correctamente.");

        if (resultado) {
            campoZona.setText("");
            actualizarUnidades();
            actualizarDatosAsignaciones();
            actualizarInicio();
        }
    }

    private JPanel crearPanelSolicitudes() {
        JPanel panel = crearPanelBase("Gestión de solicitudes");

        campoCCSolicitud = crearCampo();
        campoUbicacion = crearCampo();

        comboCongestion = new JComboBox<>(
            controladorVista.obtenerCongestiones()
        );

        comboRiesgo = new JComboBox<>(
            controladorVista.obtenerNivelesRiesgo()
        );

        comboGravedad = new JComboBox<>(
            controladorVista.obtenerGravedadesAveria()
        );

        JPanel formulario = crearFormulario(
            new String[]{
                "Cédula del cliente",
                "Ubicación",
                "Congestión vial",
                "Nivel de riesgo",
                "Gravedad de la avería"
            },
            new java.awt.Component[]{
                campoCCSolicitud,
                campoUbicacion,
                comboCongestion,
                comboRiesgo,
                comboGravedad
            }
        );

        JButton crear = crearBotonPrincipal("Crear solicitud");
        crear.addActionListener(e -> crearSolicitud());

        formulario.add(crear);

        tablaSolicitudes = crearTabla(
            new String[]{
                "ID",
                "Cédula cliente",
                "Ubicación",
                "Estado",
                "Prioridad",
                "Puntaje"
            }
        );

        JButton actualizar = crearBotonSecundario("Actualizar prioridad");
        actualizar.addActionListener(e -> actualizarPrioridadSeleccionada());

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        acciones.setBackground(colorFondo);
        acciones.add(actualizar);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(tablaSolicitudes), BorderLayout.CENTER);
        centro.add(acciones, BorderLayout.SOUTH);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private void crearSolicitud() {
        boolean resultado = controladorVista.crearSolicitudDesdeVista(
            campoCCSolicitud.getText().trim(),
            campoUbicacion.getText().trim(),
            (String) comboCongestion.getSelectedItem(),
            (String) comboRiesgo.getSelectedItem(),
            (String) comboGravedad.getSelectedItem()
        );

        mostrarResultado(resultado, "Solicitud creada correctamente.");

        if (resultado) {
            limpiarCampos(campoCCSolicitud, campoUbicacion);
            actualizarSolicitudes();
            actualizarDatosAsignaciones();
            actualizarInicio();
        }
    }

    private void actualizarPrioridadSeleccionada() {
        int fila = tablaSolicitudes.getSelectedRow();

        if (fila == -1) {
            mostrarMensaje("Selecciona una solicitud de la tabla.");
            return;
        }

        String id = tablaSolicitudes.getValueAt(fila, 0).toString();

        boolean resultado = controladorVista.actualizarPrioridadDesdeVista(id);

        mostrarResultado(resultado, "Prioridad actualizada correctamente.");

        if (resultado) {
            actualizarSolicitudes();
            actualizarDatosAsignaciones();
        }
    }

    private JPanel crearPanelAsignaciones() {
        JPanel panel = crearPanelBase("Asignación de recursos");

        comboSolicitud = new JComboBox<>();
        comboUnidad = new JComboBox<>();
        comboTecnico = new JComboBox<>();

        JPanel formulario = crearFormulario(
            new String[]{
                "Solicitud pendiente",
                "Unidad móvil disponible",
                "Técnico disponible"
            },
            new java.awt.Component[]{
                comboSolicitud,
                comboUnidad,
                comboTecnico
            }
        );

        JButton asignar = crearBotonPrincipal("Asignar solicitud seleccionada");
        asignar.addActionListener(e -> asignarSolicitud());

        JButton siguiente = crearBotonSecundario("Asignar siguiente por prioridad");
        siguiente.addActionListener(e -> asignarSiguiente());

        JButton solucionar = crearBotonSecundario("Marcar como solucionada");
        solucionar.addActionListener(e -> solucionarSolicitud());

        formulario.add(asignar);
        formulario.add(siguiente);
        formulario.add(solucionar);

        tablaPendientes = crearTabla(
            new String[]{
                "ID",
                "Cédula cliente",
                "Ubicación",
                "Prioridad",
                "Estado"
            }
        );

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(tablaPendientes), BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private void asignarSolicitud() {
        if (comboSolicitud.getSelectedItem() == null
                || comboUnidad.getSelectedItem() == null
                || comboTecnico.getSelectedItem() == null) {
            mostrarMensaje("No hay suficientes recursos o solicitudes disponibles.");
            return;
        }

        String idSolicitud = obtenerIdentificador(
            comboSolicitud.getSelectedItem().toString()
        );

        String uuidUnidad = obtenerIdentificador(
            comboUnidad.getSelectedItem().toString()
        );

        String idTecnico = obtenerIdentificador(
            comboTecnico.getSelectedItem().toString()
        );

        boolean resultado = controladorVista.asignarSolicitudDesdeVista(
            idSolicitud,
            uuidUnidad,
            idTecnico
        );

        mostrarResultado(resultado, "Solicitud asignada correctamente.");

        if (resultado) {
            actualizarDespuesDeAsignacion();
        }
    }

    private void asignarSiguiente() {
        if (comboUnidad.getSelectedItem() == null
                || comboTecnico.getSelectedItem() == null) {
            mostrarMensaje("No hay unidades o técnicos disponibles.");
            return;
        }

        String uuidUnidad = obtenerIdentificador(
            comboUnidad.getSelectedItem().toString()
        );

        String idTecnico = obtenerIdentificador(
            comboTecnico.getSelectedItem().toString()
        );

        boolean resultado = controladorVista.asignarSiguienteSolicitudDesdeVista(
            uuidUnidad,
            idTecnico
        );

        mostrarResultado(resultado, "Siguiente solicitud asignada correctamente.");

        if (resultado) {
            actualizarDespuesDeAsignacion();
        }
    }

    private void solucionarSolicitud() {
        int fila = tablaPendientes.getSelectedRow();

        if (fila == -1) {
            mostrarMensaje("Selecciona una solicitud de la tabla.");
            return;
        }

        String id = tablaPendientes.getValueAt(fila, 0).toString();

        boolean resultado = controladorVista.solucionarSolicitudDesdeVista(id);

        mostrarResultado(resultado, "Solicitud marcada como solucionada.");

        if (resultado) {
            actualizarDespuesDeAsignacion();
            actualizarReportes();
        }
    }

    private JPanel crearPanelReportes() {
        JPanel panel = crearPanelBase("Reportes de incidencias solucionadas");

        tablaReportes = crearTabla(
            new String[]{
                "ID solicitud",
                "Cédula cliente",
                "Ubicación",
                "Fecha de solución"
            }
        );

        JButton actualizar = crearBotonPrincipal("Actualizar reporte");
        actualizar.addActionListener(e -> actualizarReportes());

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        superior.setBackground(colorFondo);
        superior.add(actualizar);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(superior, BorderLayout.NORTH);
        centro.add(new JScrollPane(tablaReportes), BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearFormulario(String[] etiquetas, java.awt.Component[] campos) {
        JPanel formulario = new JPanel(new GridLayout(0, 2, 13, 13));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 226, 235)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        for (int i = 0; i < etiquetas.length; i++) {
            JLabel etiqueta = new JLabel(etiquetas[i]);
            etiqueta.setFont(new Font("Arial", Font.BOLD, 13));
            etiqueta.setForeground(colorLateral);

            formulario.add(etiqueta);
            formulario.add(campos[i]);
        }

        return formulario;
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(200, 30));
        return campo;
    }

    private JTable crearTabla(String[] columnas) {
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setFont(new Font("Arial", Font.PLAIN, 12));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabla.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        return tabla;
    }

    private JButton crearBotonPrincipal(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorPrincipal);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setFocusPainted(false);
        return boton;
    }

    private JButton crearBotonSecundario(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorBoton);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.PLAIN, 12));
        boton.setFocusPainted(false);
        return boton;
    }

    private void limpiarCampos(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }

    private void mostrarResultado(boolean resultado, String mensajeExito) {
        if (resultado) {
            JOptionPane.showMessageDialog(this, mensajeExito);
        } else {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo realizar la operación. Verifica los datos y las reglas del sistema.",
                "Operación no realizada",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    private String obtenerIdentificador(String texto) {
        int separador = texto.indexOf(" - ");

        if (separador == -1) {
            return texto;
        }

        return texto.substring(0, separador);
    }

    private void actualizarTodo() {
        actualizarClientes();
        actualizarTecnicos();
        actualizarUnidades();
        actualizarSolicitudes();
        actualizarDatosAsignaciones();
        actualizarReportes();
        actualizarInicio();
    }

    private void actualizarClientes() {
        if (tablaClientes != null) {
            cargarTabla(tablaClientes, controladorVista.obtenerDatosClientes());
        }
    }

    private void actualizarTecnicos() {
        if (tablaTecnicos != null) {
            cargarTabla(tablaTecnicos, controladorVista.obtenerDatosTecnicos());
        }
    }

    private void actualizarUnidades() {
        if (tablaUnidades != null) {
            cargarTabla(tablaUnidades, controladorVista.obtenerDatosUnidades());
        }
    }

    private void actualizarSolicitudes() {
        if (tablaSolicitudes != null) {
            cargarTabla(tablaSolicitudes, controladorVista.obtenerDatosSolicitudes());
        }
    }

    private void actualizarDatosAsignaciones() {
        if (tablaPendientes != null) {
            cargarTabla(
                tablaPendientes,
                controladorVista.obtenerSolicitudesPendientes()
            );
        }

        if (comboSolicitud != null) {
            comboSolicitud.removeAllItems();

            String[][] solicitudes = controladorVista.obtenerSolicitudesPendientes();

            for (int i = 0; i < solicitudes.length; i++) {
                comboSolicitud.addItem(
                    solicitudes[i][0] + " - " + solicitudes[i][2]
                );
            }
        }

        if (comboUnidad != null) {
            comboUnidad.removeAllItems();

            String[][] unidades = controladorVista.obtenerUnidadesDisponibles();

            for (int i = 0; i < unidades.length; i++) {
                comboUnidad.addItem(
                    unidades[i][0] + " - " + unidades[i][1]
                );
            }
        }

        if (comboTecnico != null) {
            comboTecnico.removeAllItems();

            String[][] tecnicos = controladorVista.obtenerTecnicosDisponibles();

            for (int i = 0; i < tecnicos.length; i++) {
                comboTecnico.addItem(
                    tecnicos[i][0] + " - " + tecnicos[i][1]
                );
            }
        }
    }

    private void actualizarReportes() {
        if (tablaReportes != null) {
            cargarTabla(
                tablaReportes,
                controladorVista.obtenerDatosSolicitudesSolucionadasHoy()
            );
        }
    }

    private void actualizarInicio() {
        if (panelContenido == null) {
            return;
        }

        JPanel inicio = (JPanel) panelContenido.getComponent(0);
        JPanel contenido = (JPanel) inicio.getComponent(1);

        String[] titulos = {
            "Clientes registrados: ",
            "Técnicos registrados: ",
            "Unidades móviles: ",
            "Solicitudes registradas: "
        };

        int[] cantidades = {
            controladorVista.obtenerDatosClientes().length,
            controladorVista.obtenerDatosTecnicos().length,
            controladorVista.obtenerDatosUnidades().length,
            controladorVista.obtenerDatosSolicitudes().length
        };

        for (int i = 0; i < contenido.getComponentCount(); i++) {
            JPanel tarjeta = (JPanel) contenido.getComponent(i);
            JLabel etiqueta = (JLabel) tarjeta.getComponent(0);
            etiqueta.setText(titulos[i] + cantidades[i]);
        }

        contenido.revalidate();
        contenido.repaint();
    }

    private void actualizarDespuesDeAsignacion() {
        actualizarSolicitudes();
        actualizarDatosAsignaciones();
        actualizarTecnicos();
        actualizarUnidades();
        actualizarInicio();
    }

    private void cargarTabla(JTable tabla, String[][] datos) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        for (int i = 0; i < datos.length; i++) {
            modelo.addRow(datos[i]);
        }
    }
}
