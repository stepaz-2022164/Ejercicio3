/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sergiotepaz.view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Rutina;

/**
 * Vista para visualizar las rutinas registradas
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaVerRutina extends JInternalFrame {
    
    private JTable tablaRutinas;
    private DefaultTableModel modeloTabla;
    private JButton btnActualizar;
    private JButton btnActivarDesactivar;
    private JButton btnEliminar;
    
    private final ControlDeGimnasio controlador;
    
    public VistaVerRutina() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        actualizarDatos();
    }
    
    private void initComponents() {
        setTitle("Lista de Rutinas");
        setClosable(true);
        setResizable(true);
        setSize(800, 500);
        setLocation(200, 100);
        
        // Crear modelo de tabla
        String[] columnas = {"ID", "Nombre", "Nivel", "Estado", "Practicantes", "Descripción"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaRutinas = new JTable(modeloTabla);
        tablaRutinas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaRutinas.getColumnModel().getColumn(5).setPreferredWidth(200);
        
        JScrollPane scrollPane = new JScrollPane(tablaRutinas);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnActualizar = new JButton("Actualizar Lista");
        btnActivarDesactivar = new JButton("Activar/Desactivar");
        btnEliminar = new JButton("Eliminar Seleccionado");
        
        btnActualizar.addActionListener(e -> actualizarDatos());
        btnActivarDesactivar.addActionListener(e -> cambiarEstadoRutina());
        btnEliminar.addActionListener(e -> eliminarRutinaSeleccionada());
        
        panelBotones.add(btnActualizar);
        panelBotones.add(btnActivarDesactivar);
        panelBotones.add(btnEliminar);
        
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    public void actualizarDatos() {
        modeloTabla.setRowCount(0);
        List<Rutina> rutinas = controlador.getControlRutinas().getListaDeRutinas();
        
        for (Rutina rutina : rutinas) {
            Object[] fila = {
                rutina.getId(),
                rutina.getNombre(),
                rutina.getNivel(),
                rutina.isActiva() ? "Activa" : "Inactiva",
                rutina.getCantidadPracticantes(),
                rutina.getDescripcion().length() > 50 ? 
                    rutina.getDescripcion().substring(0, 47) + "..." : 
                    rutina.getDescripcion()
            };
            modeloTabla.addRow(fila);
        }
    }
    
    private void cambiarEstadoRutina() {
        int filaSeleccionada = tablaRutinas.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una rutina",
                                        "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int id = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
        Rutina rutina = controlador.getControlRutinas().buscarRutina(id);
        if (rutina != null) {
            if (rutina.isActiva()) {
                rutina.desactivar();
                JOptionPane.showMessageDialog(this, "Rutina desactivada");
            } else {
                rutina.activar();
                JOptionPane.showMessageDialog(this, "Rutina activada");
            }
            actualizarDatos();
        }
    }
    
    private void eliminarRutinaSeleccionada() {
        int filaSeleccionada = tablaRutinas.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una rutina para eliminar",
                                        "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar esta rutina?", "Confirmar",
            JOptionPane.YES_NO_OPTION);
            
        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
            Rutina rutina = controlador.getControlRutinas().buscarRutina(id);
            if (rutina != null) {
                controlador.getControlRutinas().eliminarRutina(rutina);
                actualizarDatos();
                JOptionPane.showMessageDialog(this, "Rutina eliminada exitosamente");
            }
        }
    }
}
