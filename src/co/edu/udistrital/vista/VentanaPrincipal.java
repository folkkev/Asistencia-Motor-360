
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

/**
 * Vista principal de Asistencia Motor 360, implementada con Java Swing. Presenta los formularios, tablas y acciones de navegación; delega las operaciones de negocio en el controlador de vista.
 */
public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Controlador al que se delegan las operaciones solicitadas desde la interfaz.
     */
    private final ControladorVista controladorVista;
    /**
     * Contenedor de los paneles de los módulos.
     */
    private JPanel panelContenido;
    /**
     * Administrador que alterna los paneles de contenido.
     */
    private CardLayout cardLayout;

    /**
     * Color de fondo de la ventana.
     */
    private final Color colorFondo = new Color(255, 253, 248);      
    /**
     * Color secundario de la interfaz.
     */
    private final Color colorSecundario = new Color(70, 26, 25);  
    /**
     * Color de acento para los controles.
     */
    private final Color colorAcento = new Color(27, 42, 74);
    
    /**
     * Botones de navegación entre los módulos.
     */
    private JButton[] botonesMenu;
    /**
     * Identificadores de las tarjetas asociadas a los botones de navegación.
     */
    private String[] tarjetasMenu;
    /**
     * Fuente tipográfica utilizada en los encabezados.
     */
    private Font fuenteHeader;
    /**
     * Fuente tipográfica utilizada en el contenido.
     */
    private Font fuenteBody;

    /**
     * Tabla de clientes registrados.
     */
    private JTable tablaClientes;
    /**
     * Tabla de técnicos registrados.
     */
    private JTable tablaTecnicos;
    /**
     * Tabla de unidades móviles.
     */
    private JTable tablaUnidades;
    /**
     * Tabla de solicitudes registradas.
     */
    private JTable tablaSolicitudes;
    /**
     * Tabla de solicitudes pendientes.
     */
    private JTable tablaPendientes;
    /**
     * Tabla de solicitudes atendidas.
     */
    private JTable tablaAtendidas;
    /**
     * Tabla de solicitudes solucionadas en el día.
     */
    private JTable tablaReportes;
    /**
     * Tabla de maletines pendientes de auditoría.
     */
    private JTable tablaAuditoriaMaletines;
    

    /**
     * Campo de entrada para la cédula del cliente.
     */
    private JTextField campoCC;
    /**
     * Campo de entrada para el nombre del cliente.
     */
    private JTextField campoNombreCliente;
    /**
     * Campo de entrada para el teléfono del cliente.
     */
    private JTextField campoTelefono;
    /**
     * Selector para el tipo de cliente.
     */
    private JComboBox<String> comboTipoCliente;

    /**
     * Campo de entrada para el identificador del técnico.
     */
    private JTextField campoIdTecnico;
    /**
     * Campo de entrada para el nombre del técnico.
     */
    private JTextField campoNombreTecnico;
    /**
     * Campo de entrada para la situación actual del técnico.
     */
    private JTextField campoSituacion;
    /**
     * Campo de entrada para el sector de patrullaje.
     */
    private JTextField campoSector;
    /**
     * Selector para la especialidad técnica.
     */
    private JComboBox<String> comboEspecialidad;
    /**
     * Selector para el estado administrativo del técnico.
     */
    private JComboBox<String> comboEstadoTecnico;
    /**
     * Selector para el resultado de la auditoría.
     */
    private JComboBox<String> comboEstadoAuditoria;
    /**
     * Selector para la categoría de la unidad.
     */
    private JComboBox<String> comboCategoriaUnidad;
    /**
     * Selector para el estado operativo de la unidad.
     */
    private JComboBox<String> comboEstadoUnidad;
    /**
     * Campo de entrada para la zona de operación de la unidad.
     */
    private JTextField campoZona;

    /**
     * Campo de entrada para la cédula del cliente asociado a la solicitud.
     */
    private JTextField campoCCSolicitud;
    /**
     * Campo de entrada para la ubicación de la incidencia.
     */
    private JTextField campoUbicacion;
    /**
     * Selector para el nivel de congestión vial.
     */
    private JComboBox<String> comboCongestion;
    /**
     * Selector para el nivel de riesgo.
     */
    private JComboBox<String> comboRiesgo;
    /**
     * Selector para la gravedad de la avería.
     */
    private JComboBox<String> comboGravedad;

    /**
     * Selector para la solicitud pendiente.
     */
    private JComboBox<String> comboSolicitud;
    /**
     * Selector para la unidad disponible.
     */
    private JComboBox<String> comboUnidad;
    /**
     * Selector para el técnico disponible.
     */
    private JComboBox<String> comboTecnico;
    
    /**
     * Tabla de repuestos preparados.
     */
    private JTable tablaRepuestos;
    /**
     * Tabla de repuestos despachados.
     */
    private JTable tablaRepuestosDespachados;
    /**
     * Campo de entrada para el nombre del repuesto.
     */
    private JTextField campoRepuesto;
    
    /**
     * Tabla de maletines auditados.
     */
    private JTable tablaMaletinesAuditados;
    /**
     * Tabla de códigos de maletines disponibles.
     */
    private JTable tablaMaletinesDisponibles;

    /**
     * Construye la ventana, carga las fuentes, configura los componentes y actualiza los datos visibles.
     * @param controladorVista controlador que comunica la vista con la lógica del sistema.
     */
    public VentanaPrincipal(ControladorVista controladorVista) {
    	this.controladorVista = controladorVista;
        cargarFuentes();
        configurarVentana();
        inicializarComponentes();
        actualizarTodo();
    }
    
    private void cargarFuentes() {
        fuenteHeader = cargarFuentePersonalizada("/fuentes/Poppins-Bold.ttf",
                Font.BOLD, 24f, "Poppins", Font.BOLD);
        fuenteBody = cargarFuentePersonalizada("/fuentes/NunitoSans-Regular.ttf",
                Font.PLAIN, 14f, "Nunito Sans", Font.PLAIN);
    }

    private Font cargarFuentePersonalizada(String rutaRecurso, int estiloCarga, float tamano, String nombreSistema, int estiloFallback) {
        try (java.io.InputStream is = getClass().getResourceAsStream(rutaRecurso)) {
            if (is != null) {
                Font base = Font.createFont(Font.TRUETYPE_FONT, is);
                java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(base);
                return base.deriveFont(estiloCarga, tamano);
            }
        } catch (Exception ignored) {
        }
        Font sistema = new Font(nombreSistema, estiloFallback, (int) tamano);
        if (!sistema.getFamily().equalsIgnoreCase("Dialog")) {
            return sistema;
        }
        return new Font(Font.SANS_SERIF, estiloFallback, (int) tamano);
    }

    private Font headerFont(int estilo, float tamano) {
        return fuenteHeader.deriveFont(estilo, tamano);
    }

    private Font bodyFont(int estilo, float tamano) {
        return fuenteBody.deriveFont(estilo, tamano);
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
        menu.setBackground(colorSecundario);

        tarjetasMenu = new String[]{
        	    "inicio", "clientes", "tecnicos", "unidades", "solicitudes",
        	    "asignaciones", "auditoria", "repuestos", "reportes"
        	};
        	String[] etiquetasMenu = {
        	    "Inicio", "Clientes", "Técnicos", "Unidades móviles", "Solicitudes",
        	    "Asignaciones", "Auditoría", "Repuestos", "Reportes"
        	};
            botonesMenu = new JButton[tarjetasMenu.length];

            JPanel opciones = new JPanel(new GridLayout(tarjetasMenu.length, 1, 0, 10));
            opciones.setBackground(colorSecundario);
            opciones.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

            for (int i = 0; i < tarjetasMenu.length; i++) {
                botonesMenu[i] = crearBotonMenu(etiquetasMenu[i], tarjetasMenu[i]);
                opciones.add(botonesMenu[i]);
            }

            marcarBotonActivo("inicio");

            menu.add(opciones, BorderLayout.CENTER);

            JButton deshacer = crearBotonSecundario("Deshacer última acción");
            deshacer.addActionListener(e -> deshacerUltimaAccion());
            JButton historial = crearBotonSecundario("Historial de acciones");
            historial.addActionListener(e -> mostrarHistorialDeshacer());
            JPanel accionesUndo = new JPanel(new GridLayout(2, 1, 0, 5));
            accionesUndo.setBackground(colorSecundario);
            accionesUndo.add(deshacer);
            accionesUndo.add(historial);
            menu.add(accionesUndo, BorderLayout.SOUTH);

            return menu;
        }
    

    private JButton crearBotonMenu(String texto, String tarjeta) {
        JButton boton = new JButton(texto);
               
        boton.setFont(bodyFont(Font.BOLD, 15f));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setPreferredSize(new Dimension(200, 45));

        boton.addActionListener(e -> navegarA(tarjeta));
        return boton;
    }

    private void navegarA(String tarjeta) {
        cardLayout.show(panelContenido, tarjeta);
        marcarBotonActivo(tarjeta);
        if (tarjeta.equals("asignaciones")) {
            actualizarDatosAsignaciones();
        }
        if (tarjeta.equals("reportes")) {
            actualizarReportes();
        }
    }

    private void marcarBotonActivo(String tarjetaActiva) {
        if (botonesMenu == null || tarjetasMenu == null) {
            return;
        }
        for (int i = 0; i < botonesMenu.length; i++) {
            boolean esActiva = tarjetasMenu[i].equals(tarjetaActiva);
            botonesMenu[i].setBackground(esActiva ? colorFondo : colorSecundario);
            botonesMenu[i].setForeground(esActiva ? colorAcento : colorFondo);
        }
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
        panelContenido.add(crearPanelAuditoriaMaletines(), "auditoria");
        panelContenido.add(crearPanelRepuestos(), "repuestos");

        return panelContenido;
    }

    private JPanel crearPanelBase(String titulo) {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(colorFondo);

        JLabel etiqueta = new JLabel(titulo, SwingConstants.CENTER);
        etiqueta.setFont(headerFont(Font.BOLD, 28f));
        etiqueta.setForeground(colorSecundario);

        panel.add(etiqueta, BorderLayout.NORTH);
        return panel;
    }

    private JPanel crearInicio() {
    		JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(colorFondo);

        JLabel etiqueta = new JLabel("Bienvenido a Asistencia Motor 360", SwingConstants.CENTER);
        etiqueta.setFont(headerFont(Font.BOLD, 28f));
        etiqueta.setForeground(colorAcento);

        panel.add(etiqueta, BorderLayout.NORTH);

        JPanel contenido = new JPanel(new GridLayout(4, 1, 0, 10));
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
        tarjeta.setBackground(colorFondo);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorFondo, 2),
            BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));

        JLabel etiqueta = new JLabel(titulo, SwingConstants.CENTER);
        etiqueta.setFont(headerFont(Font.BOLD, 18f));
        etiqueta.setForeground(colorAcento);

        JButton boton = new JButton("Ver módulo");
        boton.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        boton.setFont(bodyFont(Font.BOLD, 14f));
        boton.setBackground(colorAcento);
        boton.setForeground(colorFondo);
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
        boton.addActionListener(e -> navegarA(destino));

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

        tablaClientes = crearTabla( new String[]{"Cédula", "Nombre", "Tipo de cliente", "Teléfono"});
		JButton eliminar = crearBotonSecundario("Eliminar cliente seleccionado");
		eliminar.addActionListener(e -> eliminarClienteSeleccionado());
		
		JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
		acciones.setBackground(colorFondo);
		acciones.add(eliminar);
		
		JPanel centro = new JPanel(new BorderLayout(10, 10));
		centro.setBackground(colorFondo);
		centro.add(formulario, BorderLayout.NORTH);
		centro.add(crearScroll(tablaClientes), BorderLayout.CENTER);
		centro.add(acciones, BorderLayout.SOUTH);
		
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

        JPanel formulario = crearFormulario(new String[]{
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

		JButton eliminar = crearBotonSecundario("Eliminar técnico seleccionado");
		eliminar.addActionListener(e -> eliminarTecnicoSeleccionado());
		
		JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
		acciones.setBackground(colorFondo);
		acciones.add(eliminar);
		
		JPanel centro = new JPanel(new BorderLayout(10, 10));
		centro.setBackground(colorFondo);
		centro.add(formulario, BorderLayout.NORTH);
		centro.add(crearScroll(tablaTecnicos), BorderLayout.CENTER);
		centro.add(acciones, BorderLayout.SOUTH);
		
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
            limpiarCampos( campoIdTecnico, campoNombreTecnico, campoSituacion, campoSector);
            actualizarTecnicos();
            actualizarDatosAsignaciones();
            actualizarInicio();
        }
    }

    private JPanel crearPanelUnidades() {
        JPanel panel = crearPanelBase("Gestión de unidades móviles");

        comboCategoriaUnidad = new JComboBox<>( controladorVista.obtenerCategoriasUnidad());
        comboEstadoUnidad = new JComboBox<>(controladorVista.obtenerEstadosOperativos());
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

        tablaUnidades = crearTabla( new String[]{"UUID", "Categoría", "Estado operativo", "Zona"});

		JButton eliminar = crearBotonSecundario("Eliminar unidad seleccionada");
		eliminar.addActionListener(e -> eliminarUnidadSeleccionada());
		
		JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
		acciones.setBackground(colorFondo);
		acciones.add(eliminar);
        JButton cambiarEstado = crearBotonSecundario("Cambiar estado operativo");
        cambiarEstado.addActionListener(e -> cambiarEstadoUnidadSeleccionada());
        acciones.add(cambiarEstado);
		
		JPanel centro = new JPanel(new BorderLayout(10, 10));
		centro.setBackground(colorFondo);
		centro.add(formulario, BorderLayout.NORTH);
		centro.add(crearScroll(tablaUnidades), BorderLayout.CENTER);
		centro.add(acciones, BorderLayout.SOUTH);
		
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

        comboCongestion = new JComboBox<>(controladorVista.obtenerCongestiones());
        comboRiesgo = new JComboBox<>( controladorVista.obtenerNivelesRiesgo());
        comboGravedad = new JComboBox<>( controladorVista.obtenerGravedadesAveria());

        JPanel formulario = crearFormulario(new String[]{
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

        tablaSolicitudes = crearTabla(new String[]{ "ID", "Cédula cliente", "Ubicación", "Estado", "Prioridad","Puntaje" });
        tablaSolicitudes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarCondicionesSolicitudSeleccionada();
            }
        });
        
		JButton actualizar = crearBotonSecundario("Actualizar prioridad");
		actualizar.addActionListener(e -> actualizarPrioridadSeleccionada());
		
		JButton eliminar = crearBotonSecundario("Eliminar solicitud seleccionada");
		eliminar.addActionListener(e -> eliminarSolicitudSeleccionada());
		
		JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
		acciones.setBackground(colorFondo);
		acciones.add(actualizar);
		acciones.add(eliminar);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(crearScroll(tablaSolicitudes), BorderLayout.CENTER);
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

        fila = tablaSolicitudes.convertRowIndexToModel(fila);
        String estado = tablaSolicitudes.getValueAt(fila, 3).toString();

        if (!estado.equals("PENDIENTE")) {
            mostrarMensaje("Solo puedes modificar la prioridad de solicitudes pendientes.");
            return;
        }

        String id = tablaSolicitudes.getValueAt(fila, 0).toString();

        String congestion = comboCongestion.getSelectedItem().toString();
        String riesgo = comboRiesgo.getSelectedItem().toString();
        String gravedad = comboGravedad.getSelectedItem().toString();

        boolean resultado = controladorVista.actualizarPrioridadDesdeVista( id, congestion, riesgo, gravedad );
        mostrarResultado(resultado, "Condiciones y prioridad actualizadas correctamente.");

        if (resultado) {
            actualizarSolicitudes();
            actualizarDatosAsignaciones();
            actualizarInicio();
        }
    }
    
    private void cargarCondicionesSolicitudSeleccionada() {
        int fila = tablaSolicitudes.getSelectedRow();
        if (fila == -1) {
            return;
        }
        fila = tablaSolicitudes.convertRowIndexToModel(fila);
        String id = tablaSolicitudes.getValueAt(fila, 0).toString();
        String[] condiciones =  controladorVista.obtenerCondicionesSolicitud(id);
        if (condiciones == null) {
            return;
        }

        comboCongestion.setSelectedItem(condiciones[0]);
        comboRiesgo.setSelectedItem(condiciones[1]);
        comboGravedad.setSelectedItem(condiciones[2]);
    }
    

	private void eliminarClienteSeleccionado() {
	    int fila = tablaClientes.getSelectedRow();
	    if (fila == -1) {
	        mostrarMensaje("Selecciona un cliente de la tabla.");
	        return;
	    }
	
	    fila = tablaClientes.convertRowIndexToModel(fila);
	    String cc = tablaClientes.getValueAt(fila, 0).toString();
	
	    int confirmacion = JOptionPane.showConfirmDialog(
	        this,"¿Deseas eliminar el cliente con cédula " + cc + "?", "Confirmar eliminación",JOptionPane.YES_NO_OPTION );
	
	    if (confirmacion != JOptionPane.YES_OPTION) {
	        return;
	    }
	
	    boolean resultado = controladorVista.eliminarClienteDesdeVista(cc);
	    mostrarResultado(resultado, "Cliente eliminado correctamente.");
	    if (resultado) {
	        actualizarClientes();
	        actualizarInicio();
	    }
	}
	
	private void eliminarTecnicoSeleccionado() {
	    int fila = tablaTecnicos.getSelectedRow();
	    if (fila == -1) {
	        mostrarMensaje("Selecciona un técnico de la tabla.");
	        return;
	    }
	
	    fila = tablaTecnicos.convertRowIndexToModel(fila);
	    String id = tablaTecnicos.getValueAt(fila, 0).toString();
	
	    int confirmacion = JOptionPane.showConfirmDialog(
	        this,"¿Deseas eliminar al técnico con identificación " + id + "?", "Confirmar eliminación",JOptionPane.YES_NO_OPTION);
	
	    if (confirmacion != JOptionPane.YES_OPTION) {
	        return;
	    }
	
	    boolean resultado = controladorVista.eliminarTecnicoDesdeVista(id);
	    mostrarResultado(resultado, "Técnico eliminado correctamente.");
	
	    if (resultado) {
	        actualizarTecnicos();
	        actualizarDatosAsignaciones();
	        actualizarInicio();
	    }
	}
	
	private void eliminarUnidadSeleccionada() {
	    int fila = tablaUnidades.getSelectedRow();
	    if (fila == -1) {
	        mostrarMensaje("Selecciona una unidad móvil de la tabla.");
	        return;
	    }
	
	    fila = tablaUnidades.convertRowIndexToModel(fila);
	    String uuid = tablaUnidades.getValueAt(fila, 0).toString();
	
	    int confirmacion = JOptionPane.showConfirmDialog(
	        this, "¿Deseas eliminar esta unidad móvil?", "Confirmar eliminación",JOptionPane.YES_NO_OPTION );
	
	    if (confirmacion != JOptionPane.YES_OPTION) {
	        return;
	    }
	
	    boolean resultado = controladorVista.eliminarUnidadDesdeVista(uuid);
	    mostrarResultado(resultado, "Unidad móvil eliminada correctamente.");
	
	    if (resultado) {
	        actualizarUnidades();
	        actualizarDatosAsignaciones();
	        actualizarInicio();
	    }
	}
	
	private void eliminarSolicitudSeleccionada() {
	    int fila = tablaSolicitudes.getSelectedRow();
	    if (fila == -1) {
	        mostrarMensaje("Selecciona una solicitud de la tabla.");
	        return;
	    }
	
	    fila = tablaSolicitudes.convertRowIndexToModel(fila);
	    String id = tablaSolicitudes.getValueAt(fila, 0).toString();
	
	    int confirmacion = JOptionPane.showConfirmDialog(
	        this, "¿Deseas eliminar la solicitud número " + id + "?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
	
	    if (confirmacion != JOptionPane.YES_OPTION) {
	        return;
	    }
	
	    boolean resultado = controladorVista.eliminarSolicitudDesdeVista(id);
	    mostrarResultado(resultado, "Solicitud eliminada correctamente.");
	
	    if (resultado) {
	        actualizarSolicitudes();
	        actualizarDatosAsignaciones();
	        actualizarInicio();
	    }
	}


    private JPanel crearPanelAsignaciones() {
        JPanel panel = crearPanelBase("Asignación de recursos");

        comboSolicitud = new JComboBox<>();
        comboUnidad = new JComboBox<>();
        comboTecnico = new JComboBox<>();

        JPanel formulario = crearFormulario(new String[]{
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

        formulario.add(asignar);
        formulario.add(siguiente);

        tablaPendientes = crearTabla(
        	    new String[]{
        	        "ID",
        	        "Cédula cliente",
        	        "Ubicación",
        	        "Prioridad",
        	        "Estado"
        	    }
        	);

        	tablaAtendidas = crearTabla(
        	    new String[]{
        	        "ID",
        	        "Cédula cliente",
        	        "Ubicación",
        	        "Prioridad",
        	        "Estado",
        	        "Maletín"
        	    }
        	);

        	JPanel tablas = new JPanel(new GridLayout(2, 1, 10, 10));
        	tablas.setBackground(colorFondo);

        	JPanel panelPendientes = new JPanel(new BorderLayout(5, 5));
        	panelPendientes.setBackground(colorFondo);
        	panelPendientes.add(new JLabel("Solicitudes pendientes"), BorderLayout.NORTH);
        	panelPendientes.add(crearScroll(tablaPendientes), BorderLayout.CENTER);

        	JPanel panelAtendidas = new JPanel(new BorderLayout(5, 5));
        	panelAtendidas.setBackground(colorFondo);
        	panelAtendidas.add(new JLabel("Solicitudes atendidas - listas para solucionar"), BorderLayout.NORTH);
        	panelAtendidas.add(crearScroll(tablaAtendidas), BorderLayout.CENTER);
        	JButton finalizar = crearBotonSecundario("Finalizar servicio");
        	finalizar.addActionListener(e -> solucionarSolicitud());

        	JPanel accionesAtendidas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        	accionesAtendidas.setBackground(colorFondo);
        	accionesAtendidas.add(finalizar);
        	panelAtendidas.add(accionesAtendidas, BorderLayout.SOUTH);

        	tablas.add(panelPendientes);
        	tablas.add(panelAtendidas);

        	JPanel centro = new JPanel(new BorderLayout(10, 10));
        	centro.setBackground(colorFondo);
        	centro.add(formulario, BorderLayout.NORTH);
        	centro.add(tablas, BorderLayout.CENTER);

        	panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private void asignarSolicitud() {
        if (!controladorVista.hayMaletinesDisponibles()) {
            mostrarMensaje("No hay maletines disponibles. Registra uno o audita un maletín pendiente como REVISADO.");
            return;
        }
        if (comboSolicitud.getSelectedItem() == null|| comboUnidad.getSelectedItem() == null|| comboTecnico.getSelectedItem() == null) {
            mostrarMensaje("No hay suficientes recursos o solicitudes disponibles.");
            return;
        }

        String idSolicitud = obtenerIdentificador(comboSolicitud.getSelectedItem().toString() );
        String uuidUnidad = obtenerIdentificador(comboUnidad.getSelectedItem().toString());
        String idTecnico = obtenerIdentificador( comboTecnico.getSelectedItem().toString());

        boolean resultado = controladorVista.asignarSolicitudDesdeVista( idSolicitud, uuidUnidad, idTecnico);
        mostrarResultado(resultado, "Solicitud asignada correctamente.");
        if (resultado) {
            actualizarDespuesDeAsignacion();
        }
    }

    private void asignarSiguiente() {
        if (!controladorVista.hayMaletinesDisponibles()) {
            mostrarMensaje("No hay maletines disponibles. Registra uno o audita un maletín pendiente como REVISADO.");
            return;
        }
        if (comboUnidad.getSelectedItem() == null || comboTecnico.getSelectedItem() == null) {
            mostrarMensaje("No hay unidades o técnicos disponibles.");
            return;
        }

        String uuidUnidad = obtenerIdentificador( comboUnidad.getSelectedItem().toString() );
        String idTecnico = obtenerIdentificador(comboTecnico.getSelectedItem().toString());

        boolean resultado = controladorVista.asignarSiguienteSolicitudDesdeVista( uuidUnidad, idTecnico);
        mostrarResultado(resultado, "Siguiente solicitud asignada correctamente.");
        if (resultado) {
            actualizarDespuesDeAsignacion();
        }
    }
    
    
    private JPanel crearPanelAuditoriaMaletines() {
        JPanel panel = crearPanelBase("Auditoría de maletines");

        comboEstadoAuditoria = new JComboBox<>(controladorVista.obtenerEstadosAuditoriaMaletin());
        JPanel formulario = crearFormulario(
            new String[]{"Estado del maletin"},
            new java.awt.Component[]{comboEstadoAuditoria}
        );

        JButton auditarTope = crearBotonPrincipal("Auditar siguiente");
        auditarTope.addActionListener(e -> auditarSiguienteMaletin());
        formulario.add(auditarTope);
        JButton registrarMaletin = crearBotonSecundario("Registrar maletín");
        registrarMaletin.addActionListener(e -> registrarMaletin());
        formulario.add(registrarMaletin);

        tablaMaletinesDisponibles = crearTabla(new String[]{"Código", "Estado"});
        tablaMaletinesDisponibles.getColumnModel().getColumn(1)
                .setCellRenderer(crearRenderizadorEtiqueta());

        tablaAuditoriaMaletines = crearTabla(
                new String[]{"Código", "ID Solicitud", "Unidad móvil", "Técnico", "Estado"});
        tablaAuditoriaMaletines.getColumnModel().getColumn(4)
                .setCellRenderer(crearRenderizadorEtiqueta());

        tablaMaletinesAuditados = crearTabla(
                new String[]{"Código", "ID Solicitud", "Unidad móvil", "Técnico", "Estado"});
        tablaMaletinesAuditados.getColumnModel().getColumn(4)
                .setCellRenderer(crearRenderizadorEtiqueta());

        JPanel tablas = new JPanel(new GridLayout(3, 1, 0, 10));
        tablas.setBackground(colorFondo);
        tablas.add(crearSeccionTabla("Maletines disponibles", tablaMaletinesDisponibles));
        tablas.add(crearSeccionTabla("Maletines por auditar", tablaAuditoriaMaletines));
        tablas.add(crearSeccionTabla("Maletines auditados (historial)", tablaMaletinesAuditados));

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(tablas, BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel crearSeccionTabla(String titulo, JTable tabla) {
        JLabel etiqueta = new JLabel(titulo);
        etiqueta.setFont(bodyFont(Font.BOLD, 14f));
        etiqueta.setForeground(colorAcento);

        JPanel seccion = new JPanel(new BorderLayout(5, 5));
        seccion.setBackground(colorFondo);
        seccion.add(etiqueta, BorderLayout.NORTH);
        seccion.add(crearScroll(tabla), BorderLayout.CENTER);
        return seccion;
    }

    private javax.swing.table.DefaultTableCellRenderer crearRenderizadorEtiqueta() {
        return new javax.swing.table.DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public java.awt.Component getTableCellRendererComponent(JTable tabla, Object valor,
                    boolean seleccionado, boolean tieneFoco, int fila, int columna) {
                super.getTableCellRendererComponent(
                        tabla, valor, seleccionado, tieneFoco, fila, columna);

                boolean descartado = "DESCARTADO".equals(valor);
                setBackground(descartado ? colorSecundario : colorAcento);
                setForeground(colorFondo);
                setFont(bodyFont(Font.BOLD, 12f));
                setHorizontalAlignment(SwingConstants.CENTER);

                setBorder(BorderFactory.createMatteBorder(3, 20, 3, 20, colorFondo));
                return this;
            }
        };
    }

    private void auditarSiguienteMaletin() {
        if (comboEstadoAuditoria.getSelectedItem() == null) {
            return;
        }
        String dictamen = comboEstadoAuditoria.getSelectedItem().toString();
        boolean resultado = controladorVista.auditarSiguienteMaletinDesdeVista(dictamen);
        mostrarResultado(resultado, "Maletín del tope auditado como " + dictamen + ".");
        if (resultado) {
            actualizarAuditoriaMaletines();
        }
    }

    private void registrarMaletin() {
        int codigo = controladorVista.registrarMaletinDesdeVista();
        actualizarAuditoriaMaletines();
        mostrarMensaje("Maletín " + codigo + " registrado y disponible.");
    }

    private void actualizarAuditoriaMaletines() {
        if (tablaMaletinesDisponibles != null) {
            cargarTabla(tablaMaletinesDisponibles,
                    controladorVista.obtenerDatosMaletinesDisponibles());
        }
        if (tablaAuditoriaMaletines != null) {
            cargarTabla(tablaAuditoriaMaletines,
                    controladorVista.obtenerDatosMaletinesEnAuditoria());
        }
        if (tablaMaletinesAuditados != null) {
            cargarTabla(tablaMaletinesAuditados,
                    controladorVista.obtenerDatosMaletinesAuditados());
        }
    }

    private void solucionarSolicitud() {
        int fila = tablaAtendidas.getSelectedRow();
        if (fila == -1) {
            mostrarMensaje("Selecciona una solicitud atendida.");
            return;
        }

        fila = tablaAtendidas.convertRowIndexToModel(fila);
        String id = tablaAtendidas.getModel().getValueAt(fila, 0).toString();

        if (!controladorVista.hayRepuestosDisponibles()) {
            mostrarMensaje("No hay repuestos preparados. Prepara uno antes de finalizar el servicio.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Finalizar el servicio de la solicitud " + id + "?\n"
                + "El maletín utilizado pasará a auditoría y se despachará el último repuesto preparado.",
                "Finalizar servicio", JOptionPane.YES_NO_OPTION);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        boolean resultado = controladorVista.solucionarSolicitudDesdeVista(id);
        mostrarResultado(resultado, "Servicio finalizado, maletín enviado a auditoría y repuesto despachado.");
        if (resultado) {
            actualizarDespuesDeAsignacion();
            actualizarAuditoriaMaletines();
            actualizarRepuestos();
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
        JButton exportar = crearBotonSecundario("Exportar CSV");
        exportar.addActionListener(e -> exportarReporteCSV());
        superior.add(exportar);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(superior, BorderLayout.NORTH);
        centro.add(crearScroll(tablaReportes), BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearFormulario(String[] etiquetas, java.awt.Component[] campos) {
    	 JPanel formulario = new JPanel(new GridLayout(0, 2, 13, 13));
         formulario.setBorder(BorderFactory.createCompoundBorder(
         	    BorderFactory.createLineBorder(colorFondo, 2),
         	    BorderFactory.createEmptyBorder(15, 15, 15, 15)));
         formulario.setBackground(colorFondo);

         for (int i = 0; i < etiquetas.length; i++) {
             JLabel etiqueta = new JLabel(etiquetas[i]);
             etiqueta.setFont(bodyFont(Font.BOLD, 14f));
             etiqueta.setForeground(colorAcento);

             campos[i].setFont(bodyFont(Font.PLAIN, 14f));
             campos[i].setBackground(colorFondo);
             campos[i].setForeground(colorAcento);
             formulario.add(etiqueta);
             formulario.add(campos[i]);
             if (campos[i] instanceof JComboBox) {
                 estilizarCombo((JComboBox<?>) campos[i]);
             }
             
         }

         return formulario;
    }


    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(200, 30));
        campo.setFont(bodyFont(Font.PLAIN, 14f));
        campo.setCaretColor(colorAcento);
        campo.setBorder(BorderFactory.createCompoundBorder(
        	    BorderFactory.createMatteBorder(0, 0, 2, 0, colorAcento),
        	    BorderFactory.createEmptyBorder(2, 4, 2, 4)
        	));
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
        tabla.setRowHeight(26);
        tabla.setFont(bodyFont(Font.PLAIN, 13f));
        tabla.setBackground(colorFondo);
        tabla.setForeground(colorAcento);
        tabla.setGridColor(colorSecundario);
        tabla.setSelectionBackground(colorAcento);
        tabla.setSelectionForeground(colorFondo);
        tabla.getTableHeader().setFont(headerFont(Font.BOLD, 13f));
        tabla.getTableHeader().setBackground(colorSecundario);
        tabla.getTableHeader().setForeground(colorFondo);
        tabla.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBorder(BorderFactory.createLineBorder(colorFondo));

        return tabla;
    }

    private JScrollPane crearScroll(JTable tabla) {
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(colorFondo);
        scroll.setBorder(BorderFactory.createLineBorder(colorFondo, 2));
        return scroll;
    }

    private JButton crearBotonPrincipal(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorAcento);
        boton.setForeground(colorFondo);
        boton.setFont(bodyFont(Font.BOLD, 14f));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
        	    BorderFactory.createLineBorder(colorFondo),
        	    BorderFactory.createEmptyBorder(6, 14, 6, 14)	));
        return boton;
    }

    private JButton crearBotonSecundario(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorSecundario);
        boton.setForeground(colorFondo);
        boton.setFont(bodyFont(Font.BOLD, 13f));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
        	    BorderFactory.createLineBorder(colorFondo),
        	    BorderFactory.createEmptyBorder(6, 14, 6, 14)));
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
                this, "No se pudo realizar la operación. Verifica los datos y las reglas del sistema.",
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
        actualizarAuditoriaMaletines();
        actualizarDatosAsignaciones();
        actualizarReportes();
        actualizarInicio();
        actualizarRepuestos();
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
	    	    cargarTabla(tablaPendientes, controladorVista.obtenerSolicitudesPendientes());
	    	}
	    	if (tablaAtendidas != null) {
	    	    cargarTabla(tablaAtendidas, controladorVista.obtenerSolicitudesAtendidas());
	    	}

        if (comboSolicitud != null) {
            comboSolicitud.removeAllItems();

            String[][] solicitudes = controladorVista.obtenerSolicitudesPendientes();

            for (int i = 0; i < solicitudes.length; i++) {
                comboSolicitud.addItem(solicitudes[i][0] + " - " + solicitudes[i][2]);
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
                comboTecnico.addItem(tecnicos[i][0] + " - " + tecnicos[i][1]);
            }
        }
    }

    private void actualizarReportes() {
        if (tablaReportes == null) {
            return;
        }

        cargarTabla( tablaReportes, controladorVista.obtenerDatosSolicitudesSolucionadasHoy());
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
        actualizarAuditoriaMaletines();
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
    
    private JPanel crearPanelRepuestos() {
        JPanel panel = crearPanelBase("Repuestos de alta rotación");

        campoRepuesto = crearCampo();
        JPanel formulario = crearFormulario(
                new String[]{"Nombre del repuesto"},
                new java.awt.Component[]{campoRepuesto});

        JButton preparar = crearBotonPrincipal("Preparar repuesto");
        preparar.addActionListener(e -> prepararRepuesto());
        formulario.add(preparar);

        tablaRepuestos = crearTabla(new String[]{"Código", "Repuesto"});
        tablaRepuestosDespachados = crearTabla(new String[]{"Código", "Repuesto", "ID Solicitud", "Maletín"});

        JPanel tablas = new JPanel(new GridLayout(2, 1, 0, 10));
        tablas.setBackground(colorFondo);
        tablas.add(crearSeccionTabla("Repuestos preparados", tablaRepuestos));
        tablas.add(crearSeccionTabla("Repuestos despachados", tablaRepuestosDespachados));

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(colorFondo);
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(tablas, BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private void prepararRepuesto() {
        boolean resultado = controladorVista.prepararRepuestoDesdeVista(
                campoRepuesto.getText().trim());
        mostrarResultado(resultado, "Repuesto preparado.");
        if (resultado) {
            limpiarCampos(campoRepuesto);
            actualizarRepuestos();
        }
    }

    private void actualizarRepuestos() {
        if (tablaRepuestos != null) {
            cargarTabla(tablaRepuestos, controladorVista.obtenerDatosRepuestos());
        }
        if (tablaRepuestosDespachados != null) {
            cargarTabla(tablaRepuestosDespachados, controladorVista.obtenerDatosRepuestosDespachados());
        }
    }
    
    private void estilizarCombo(JComboBox<?> combo) {
        combo.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {

            @Override
            protected JButton createArrowButton() {
                JButton flecha = new JButton() {
                    private static final long serialVersionUID = 1L;

                    @Override
                    protected void paintComponent(java.awt.Graphics g) {
                        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                                java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                        g2.setColor(colorFondo);
                        g2.fillRect(0, 0, getWidth(), getHeight());

                        int x = getWidth() / 2;
                        int y = getHeight() / 2;
                        g2.setColor(colorAcento); 
                        g2.fillPolygon(
                                new int[]{x - 5, x + 5, x},
                                new int[]{y - 2, y - 2, y + 4},
                                3);
                        g2.dispose();
                    }
                };
                flecha.setBorder(BorderFactory.createEmptyBorder());
                flecha.setFocusable(false);
                return flecha;
            }

            @Override
            public void paintCurrentValue(java.awt.Graphics g,
                    java.awt.Rectangle limites, boolean tieneFoco) {
                super.paintCurrentValue(g, limites, false);
            }

            @Override
            public void paintCurrentValueBackground(java.awt.Graphics g,
                    java.awt.Rectangle limites, boolean tieneFoco) {
                g.setColor(colorFondo);
                g.fillRect(limites.x, limites.y, limites.width, limites.height);
            }

            @Override
            protected javax.swing.plaf.basic.ComboPopup createPopup() {
                javax.swing.plaf.basic.BasicComboPopup lista =
                        new javax.swing.plaf.basic.BasicComboPopup(comboBox);
                lista.setBorder(BorderFactory.createLineBorder(colorAcento));
                return lista;
            }
        });

        combo.setBackground(colorFondo);
        combo.setForeground(colorAcento);
        combo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, colorAcento));

        combo.setRenderer(new javax.swing.DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public java.awt.Component getListCellRendererComponent(
                    javax.swing.JList<?> lista, Object valor, int indice,
                    boolean seleccionado, boolean tieneFoco) {
                super.getListCellRendererComponent(
                        lista, valor, indice, seleccionado, tieneFoco);

                boolean resaltar = seleccionado && indice >= 0;
                setBackground(resaltar ? colorAcento : colorFondo);
                setForeground(resaltar ? colorFondo : colorAcento);
                setBorder(BorderFactory.createEmptyBorder(3, 4, 3, 4));
                return this;
            }
        });
    }


    private void deshacerUltimaAccion() {
        String[] historial = controladorVista.obtenerHistorialDeshacer();
        if (historial.length == 0) {
            mostrarMensaje("No hay acciones para deshacer.");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Deshacer: " + historial[0] + "?",
                "Deshacer", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        boolean resultado = controladorVista.deshacerUltimaAccionDesdeVista();
        if (resultado) {
            actualizarTodo();
        }
        mostrarResultado(resultado, "Acción deshecha: " + historial[0]);
    }

    private void mostrarHistorialDeshacer() {
        String[] historial = controladorVista.obtenerHistorialDeshacer();
        if (historial.length == 0) {
            mostrarMensaje("No hay acciones en el historial.");
            return;
        }
        String[][] datos = new String[historial.length][2];
        for (int i = 0; i < historial.length; i++) {
            datos[i][0] = String.valueOf(i + 1);
            datos[i][1] = historial[i];
        }
        JTable tabla = crearTabla(new String[]{"Orden de reversión", "Acción"});
        cargarTabla(tabla, datos);
        JScrollPane scroll = crearScroll(tabla);
        scroll.setPreferredSize(new Dimension(680, 320));
        JOptionPane.showMessageDialog(this, scroll, "Historial de acciones", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cambiarEstadoUnidadSeleccionada() {
        int fila = tablaUnidades.getSelectedRow();
        if (fila == -1) {
            mostrarMensaje("Selecciona una unidad de la tabla.");
            return;
        }
        String uuid = tablaUnidades.getValueAt(fila, 0).toString();
        String actual = tablaUnidades.getValueAt(fila, 2).toString();
        Object estado = JOptionPane.showInputDialog(this, "Nuevo estado operativo:", "Cambiar estado",
        		JOptionPane.QUESTION_MESSAGE, null, controladorVista.obtenerEstadosOperativos(), actual);
        if (estado != null) {
            boolean resultado = controladorVista.actualizarEstadoUnidadDesdeVista(uuid, estado.toString());
            if (resultado) {
                actualizarTodo();
            }
            mostrarResultado(resultado, "Estado operativo actualizado.");
        }
    }

    private void exportarReporteCSV() {
        actualizarReportes();
        javax.swing.JFileChooser selector = new javax.swing.JFileChooser();
        selector.setDialogTitle("Guardar reporte diario CSV");
        selector.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV", "csv"));
        selector.setSelectedFile(new java.io.File("reporte_" + java.time.LocalDate.now() + ".csv"));
        if (selector.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }
        java.io.File archivo = selector.getSelectedFile();
        if (!archivo.getName().toLowerCase(java.util.Locale.ROOT).endsWith(".csv")) {
            archivo = new java.io.File(archivo.getAbsolutePath() + ".csv");
        }
        if (archivo.exists() && JOptionPane.showConfirmDialog(this, "¿Reemplazar el archivo existente?",
        		"Confirmar reemplazo", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            int cantidad = controladorVista.exportarCSV(archivo);
            mostrarMensaje("Reporte exportado correctamente. Incidencias: " + cantidad + "\nArchivo: " + archivo.getAbsolutePath());
        } catch (java.io.IOException e) {
            mostrarMensaje("No se pudo exportar el reporte: " + e.getMessage());
        }
    }

}
