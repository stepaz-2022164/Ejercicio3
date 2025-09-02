package org.sergiotepaz.view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Entrenador;

/**
 * Vista para visualizar los entrenadores registrados
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaVerEntrenador extends JInternalFrame {
    
    private JTable tablaEntrenadores;
    private DefaultTableModel modeloTabla;
    private JButton btnActualizar;
    private JButton btnEliminar;
    
    private final ControlDeGimnasio controlador;
    
    public VistaVerEntrenador() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        actualizarDatos();
    }
    
    private void initComponents() {
        setTitle("Lista de Entrenadores");
        setClosable(true);
        setResizable(true);
        setSize(600, 400);
        setLocation(150, 100);
        
        // Crear modelo de tabla
        String[] columnas = {"ID", "Nombre", "Especialidad", "Clientes Asignados"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaEntrenadores = new JTable(modeloTabla);
        tablaEntrenadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tablaEntrenadores);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnActualizar = new JButton("Actualizar Lista");
        btnEliminar = new JButton("Eliminar Seleccionado");
        
        btnActualizar.addActionListener(e -> actualizarDatos());
        btnEliminar.addActionListener(e -> eliminarEntrenadorSeleccionado());
        
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    public void actualizarDatos() {
        modeloTabla.setRowCount(0);
        List<Entrenador> entrenadores = controlador.getControlEntrenadores().getListaDeEntrenadores();
        
        for (Entrenador entrenador : entrenadores) {
            Object[] fila = {
                entrenador.getId(),
                entrenador.getNombre(),
                entrenador.getEspecialidad(),
                entrenador.getCantidadClientes()
            };
            modeloTabla.addRow(fila);
        }
    }
    
    private void eliminarEntrenadorSeleccionado() {
        int filaSeleccionada = tablaEntrenadores.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un entrenador para eliminar",
                                        "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar este entrenador?", "Confirmar",
            JOptionPane.YES_NO_OPTION);
            
        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
            Entrenador entrenador = controlador.getControlEntrenadores().buscarEntrenador(id);
            if (entrenador != null) {
                controlador.getControlEntrenadores().eliminarEntrenador(entrenador);
                actualizarDatos();
                JOptionPane.showMessageDialog(this, "Entrenador eliminado exitosamente");
            }
        }
    }
}