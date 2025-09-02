/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sergiotepaz.view;
import javax.swing.*;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ventana principal del sistema de gestión de gimnasio
 * @author Sergio Tepaz
 * @version 24
 */
public class VentanaPrincipalGimnasio extends JFrame {
    
    private JDesktopPane panelEscritorio;
    private JMenuBar barraMenu;
    
    // Instancias de ventanas internas
    private VistaAgregarMiembro vistaAgregarMiembro;
    private VistaVerMiembro vistaVerMiembro;
    private VistaActualizarMiembro vistaActualizarMiembro;
    
    private VistaAgregarEntrenador vistaAgregarEntrenador;
    private VistaVerEntrenador vistaVerEntrenador;
    private VistaActualizarEntrenador vistaActualizarEntrenador;
    
    private VistaAgregarRutina vistaAgregarRutina;
    private VistaVerRutina vistaVerRutina;
    private VistaActualizarRutina vistaActualizarRutina;
    
    private VistaAsignaciones vistaAsignaciones;
    private VistaReportes vistaReportes;
    
    // Variable para controlar la ventana activa
    private JInternalFrame ventanaActiva;
    
    public VentanaPrincipalGimnasio() {
        initComponents();
        configurarVentana();
    }
    
    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Sistema de Gestión de Gimnasio - Java 24");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Panel principal
        panelEscritorio = new JDesktopPane();
        panelEscritorio.setBackground(new Color(240, 248, 255));
        add(panelEscritorio, BorderLayout.CENTER);
        
        // Crear barra de menú
        crearBarraMenu();
        setJMenuBar(barraMenu);
    }
    
    private void configurarVentana() {
        // Configurar icono si existe
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Panel de bienvenida
        mostrarPanelBienvenida();
    }
    
    private void mostrarPanelBienvenida() {
        JInternalFrame frameBienvenida = new JInternalFrame("Bienvenido", false, true, false, false);
        frameBienvenida.setSize(500, 300);
        frameBienvenida.setLocation(350, 200);
        
        JPanel panelContenido = new JPanel(new BorderLayout());
        panelContenido.setBackground(Color.WHITE);
        
        JLabel lblTitulo = new JLabel("<html><h1 style='text-align: center; color: #2c3e50;'>" +
                                    "Sistema de Gestión de Gimnasio</h1></html>");
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        panelContenido.add(lblTitulo, BorderLayout.NORTH);
        
        JLabel lblInfo = new JLabel("<html><div style='text-align: center; padding: 20px;'>" +
                                  "<p>Bienvenido al sistema de gestión integral para gimnasios</p>" +
                                  "<p>Gestiona miembros, entrenadores, rutinas y genera reportes</p>" +
                                  "<p><i>Utiliza el menú superior para navegar</i></p>" +
                                  "</div></html>");
        lblInfo.setHorizontalAlignment(JLabel.CENTER);
        panelContenido.add(lblInfo, BorderLayout.CENTER);
        
        frameBienvenida.add(panelContenido);
        frameBienvenida.setVisible(true);
        panelEscritorio.add(frameBienvenida);
    }
    
    private void crearBarraMenu() {
        barraMenu = new JMenuBar();
        
        // Menú Miembros
        JMenu menuMiembros = new JMenu("Miembros");
        menuMiembros.add(crearMenuItem("Agregar Miembro", e -> mostrarAgregarMiembro()));
        menuMiembros.add(crearMenuItem("Ver Miembros", e -> mostrarVerMiembro()));
        menuMiembros.add(crearMenuItem("Actualizar Miembro", e -> mostrarActualizarMiembro()));
        barraMenu.add(menuMiembros);
        
        // Menú Entrenadores
        JMenu menuEntrenadores = new JMenu("Entrenadores");
        menuEntrenadores.add(crearMenuItem("Agregar Entrenador", e -> mostrarAgregarEntrenador()));
        menuEntrenadores.add(crearMenuItem("Ver Entrenadores", e -> mostrarVerEntrenador()));
        menuEntrenadores.add(crearMenuItem("Actualizar Entrenador", e -> mostrarActualizarEntrenador()));
        barraMenu.add(menuEntrenadores);
        
        // Menú Rutinas
        JMenu menuRutinas = new JMenu("Rutinas");
        menuRutinas.add(crearMenuItem("Agregar Rutina", e -> mostrarAgregarRutina()));
        menuRutinas.add(crearMenuItem("Ver Rutinas", e -> mostrarVerRutina()));
        menuRutinas.add(crearMenuItem("Actualizar Rutina", e -> mostrarActualizarRutina()));
        barraMenu.add(menuRutinas);
        
        // Menú Asignaciones
        JMenu menuAsignaciones = new JMenu("Asignaciones");
        menuAsignaciones.add(crearMenuItem("Gestionar Asignaciones", e -> mostrarAsignaciones()));
        barraMenu.add(menuAsignaciones);
        
        // Menú Reportes
        JMenu menuReportes = new JMenu("Reportes");
        menuReportes.add(crearMenuItem("Ver Estadísticas", e -> mostrarReportes()));
        barraMenu.add(menuReportes);
    }
    
    private JMenuItem crearMenuItem(String texto, ActionListener action) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(action);
        return item;
    }
    
    /**
     * Método para cerrar la ventana activa antes de abrir una nueva
     */
    private void cerrarVentanaActiva() {
        if (ventanaActiva != null && !ventanaActiva.isClosed()) {
            ventanaActiva.dispose();
        }
    }
    
    /**
     * Método para configurar una ventana interna con listeners de cierre
     */
    private void configurarVentanaInterna(JInternalFrame ventana) {
        ventana.addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosed(InternalFrameEvent e) {
                // Limpiar la referencia cuando se cierre la ventana
                JInternalFrame ventanaCerrada = e.getInternalFrame();
                limpiarReferenciaVentana(ventanaCerrada);
                if (ventanaActiva == ventanaCerrada) {
                    ventanaActiva = null;
                }
            }
        });
    }
    
    /**
     * Método para limpiar las referencias de ventanas cerradas
     */
    private void limpiarReferenciaVentana(JInternalFrame ventana) {
        if (ventana == vistaAgregarMiembro) vistaAgregarMiembro = null;
        else if (ventana == vistaVerMiembro) vistaVerMiembro = null;
        else if (ventana == vistaActualizarMiembro) vistaActualizarMiembro = null;
        else if (ventana == vistaAgregarEntrenador) vistaAgregarEntrenador = null;
        else if (ventana == vistaVerEntrenador) vistaVerEntrenador = null;
        else if (ventana == vistaActualizarEntrenador) vistaActualizarEntrenador = null;
        else if (ventana == vistaAgregarRutina) vistaAgregarRutina = null;
        else if (ventana == vistaVerRutina) vistaVerRutina = null;
        else if (ventana == vistaActualizarRutina) vistaActualizarRutina = null;
        else if (ventana == vistaAsignaciones) vistaAsignaciones = null;
        else if (ventana == vistaReportes) vistaReportes = null;
    }
    
    // Métodos para mostrar ventanas internas
    private void mostrarAgregarMiembro() {
        cerrarVentanaActiva();
        if (vistaAgregarMiembro == null || vistaAgregarMiembro.isClosed()) {
            vistaAgregarMiembro = new VistaAgregarMiembro();
            configurarVentanaInterna(vistaAgregarMiembro);
            panelEscritorio.add(vistaAgregarMiembro);
        }
        mostrarVentanaInterna(vistaAgregarMiembro);
    }
    
    private void mostrarVerMiembro() {
        cerrarVentanaActiva();
        if (vistaVerMiembro == null || vistaVerMiembro.isClosed()) {
            vistaVerMiembro = new VistaVerMiembro();
            configurarVentanaInterna(vistaVerMiembro);
            panelEscritorio.add(vistaVerMiembro);
        }
        vistaVerMiembro.actualizarDatos();
        mostrarVentanaInterna(vistaVerMiembro);
    }
    
    private void mostrarActualizarMiembro() {
        cerrarVentanaActiva();
        if (vistaActualizarMiembro == null || vistaActualizarMiembro.isClosed()) {
            vistaActualizarMiembro = new VistaActualizarMiembro();
            configurarVentanaInterna(vistaActualizarMiembro);
            panelEscritorio.add(vistaActualizarMiembro);
        }
        mostrarVentanaInterna(vistaActualizarMiembro);
    }
    
    private void mostrarAgregarEntrenador() {
        cerrarVentanaActiva();
        if (vistaAgregarEntrenador == null || vistaAgregarEntrenador.isClosed()) {
            vistaAgregarEntrenador = new VistaAgregarEntrenador();
            configurarVentanaInterna(vistaAgregarEntrenador);
            panelEscritorio.add(vistaAgregarEntrenador);
        }
        mostrarVentanaInterna(vistaAgregarEntrenador);
    }
    
    private void mostrarVerEntrenador() {
        cerrarVentanaActiva();
        if (vistaVerEntrenador == null || vistaVerEntrenador.isClosed()) {
            vistaVerEntrenador = new VistaVerEntrenador();
            configurarVentanaInterna(vistaVerEntrenador);
            panelEscritorio.add(vistaVerEntrenador);
        }
        vistaVerEntrenador.actualizarDatos();
        mostrarVentanaInterna(vistaVerEntrenador);
    }
    
    private void mostrarActualizarEntrenador() {
        cerrarVentanaActiva();
        if (vistaActualizarEntrenador == null || vistaActualizarEntrenador.isClosed()) {
            vistaActualizarEntrenador = new VistaActualizarEntrenador();
            configurarVentanaInterna(vistaActualizarEntrenador);
            panelEscritorio.add(vistaActualizarEntrenador);
        }
        mostrarVentanaInterna(vistaActualizarEntrenador);
    }
    
    private void mostrarAgregarRutina() {
        cerrarVentanaActiva();
        if (vistaAgregarRutina == null || vistaAgregarRutina.isClosed()) {
            vistaAgregarRutina = new VistaAgregarRutina();
            configurarVentanaInterna(vistaAgregarRutina);
            panelEscritorio.add(vistaAgregarRutina);
        }
        mostrarVentanaInterna(vistaAgregarRutina);
    }
    
    private void mostrarVerRutina() {
        cerrarVentanaActiva();
        if (vistaVerRutina == null || vistaVerRutina.isClosed()) {
            vistaVerRutina = new VistaVerRutina();
            configurarVentanaInterna(vistaVerRutina);
            panelEscritorio.add(vistaVerRutina);
        }
        vistaVerRutina.actualizarDatos();
        mostrarVentanaInterna(vistaVerRutina);
    }
    
    private void mostrarActualizarRutina() {
        cerrarVentanaActiva();
        if (vistaActualizarRutina == null || vistaActualizarRutina.isClosed()) {
            vistaActualizarRutina = new VistaActualizarRutina();
            configurarVentanaInterna(vistaActualizarRutina);
            panelEscritorio.add(vistaActualizarRutina);
        }
        mostrarVentanaInterna(vistaActualizarRutina);
    }
    
    private void mostrarAsignaciones() {
        cerrarVentanaActiva();
        if (vistaAsignaciones == null || vistaAsignaciones.isClosed()) {
            vistaAsignaciones = new VistaAsignaciones();
            configurarVentanaInterna(vistaAsignaciones);
            panelEscritorio.add(vistaAsignaciones);
        }
        vistaAsignaciones.actualizarDatos();
        mostrarVentanaInterna(vistaAsignaciones);
    }
    
    private void mostrarReportes() {
        cerrarVentanaActiva();
        if (vistaReportes == null || vistaReportes.isClosed()) {
            vistaReportes = new VistaReportes();
            configurarVentanaInterna(vistaReportes);
            panelEscritorio.add(vistaReportes);
        }
        vistaReportes.actualizarReportes();
        mostrarVentanaInterna(vistaReportes);
    }
    
    private void mostrarVentanaInterna(JInternalFrame ventana) {
        ventanaActiva = ventana;
        ventana.setVisible(true);
        ventana.toFront();
        try {
            ventana.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            // Ignorar excepción
        }
    }
}