package org.sergiotepaz.view;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Rutina;
import org.sergiotepaz.model.Entrenador;
/**
 * Vista para mostrar reportes y estadísticas del gimnasio
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaReportes extends JInternalFrame {
    
    private JTextArea txtReporte;
    private JButton btnActualizar;
    private JButton btnRutinasPopulares;
    private JButton btnEntrenadorDestacado;
    
    private final ControlDeGimnasio controlador;
    
    public VistaReportes() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        actualizarReportes();
    }
    
    private void initComponents() {
        setTitle("Reportes y Estadísticas");
        setClosable(true);
        setResizable(true);
        setSize(600, 500);
        setLocation(300, 150);
        
        // Área de texto para mostrar reportes
        txtReporte = new JTextArea();
        txtReporte.setEditable(false);
        txtReporte.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        txtReporte.setBackground(new Color(248, 248, 255));
        
        JScrollPane scrollPane = new JScrollPane(txtReporte);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Estadísticas Generales"));
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnActualizar = new JButton("Actualizar");
        btnRutinasPopulares = new JButton("Rutina Más Popular");
        btnEntrenadorDestacado = new JButton("Entrenador Destacado");
        
        btnActualizar.addActionListener(e -> actualizarReportes());
        btnRutinasPopulares.addActionListener(e -> mostrarRutinaMasPopular());
        btnEntrenadorDestacado.addActionListener(e -> mostrarEntrenadorDestacado());
        
        panelBotones.add(btnActualizar);
        panelBotones.add(btnRutinasPopulares);
        panelBotones.add(btnEntrenadorDestacado);
        
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    public void actualizarReportes() {
        String reporte = controlador.generarReporteEstadisticas();
        txtReporte.setText(reporte);
        txtReporte.setCaretPosition(0);
    }
    
    private void mostrarRutinaMasPopular() {
        Optional<Rutina> rutinaMasPopular = controlador.getRutinaMasPopular();
        
        if (rutinaMasPopular.isPresent()) {
            Rutina rutina = rutinaMasPopular.get();
            String mensaje = String.format(
                "RUTINA MÁS POPULAR\n\n" +
                "Nombre: %s\n" +
                "Nivel: %s\n" +
                "Practicantes: %d\n" +
                "Estado: %s\n\n" +
                "Descripción:\n%s",
                rutina.getNombre(),
                rutina.getNivel(),
                rutina.getCantidadPracticantes(),
                rutina.isActiva() ? "Activa" : "Inactiva",
                rutina.getDescripcion()
            );
            
            JOptionPane.showMessageDialog(this, mensaje, "Rutina Más Popular", 
                                        JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No hay rutinas registradas", 
                                        "Sin Datos", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void mostrarEntrenadorDestacado() {
        Optional<Entrenador> entrenadorDestacado = controlador.getEntrenadorConMasClientes();
        
        if (entrenadorDestacado.isPresent()) {
            Entrenador entrenador = entrenadorDestacado.get();
            StringBuilder clientesInfo = new StringBuilder();
            
            entrenador.getClientesAsignados().forEach(miembro -> 
                clientesInfo.append("• ").append(miembro.getNombre()).append("\n")
            );
            
            String mensaje = String.format(
                "ENTRENADOR DESTACADO\n\n" +
                "Nombre: %s\n" +
                "Especialidad: %s\n" +
                "Clientes asignados: %d\n\n" +
                "Lista de clientes:\n%s",
                entrenador.getNombre(),
                entrenador.getEspecialidad(),
                entrenador.getCantidadClientes(),
                clientesInfo.toString()
            );
            
            JOptionPane.showMessageDialog(this, mensaje, "Entrenador Destacado", 
                                        JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No hay entrenadores registrados", 
                                        "Sin Datos", JOptionPane.WARNING_MESSAGE);
        }
    }
};