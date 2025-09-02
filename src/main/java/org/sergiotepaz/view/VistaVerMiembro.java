package org.sergiotepaz.view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Miembro;

/**
 * Vista para visualizar los miembros registrados
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaVerMiembro extends JInternalFrame {
    
    private JTable tablaMiembros;
    private DefaultTableModel modeloTabla;
    private JButton btnActualizar;
    private JButton btnEliminar;
    
    private final ControlDeGimnasio controlador;
    
    public VistaVerMiembro() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        actualizarDatos();
    }
    
    private void initComponents() {
        setTitle("Lista de Miembros");
        setClosable(true);
        setResizable(true);
        setSize(700, 400);
        setLocation(100, 100);
        
        // Crear modelo de tabla
        String[] columnas = {"ID", "Nombre", "Edad", "Tipo Membresía", "Entrenador", "Rutinas"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaMiembros = new JTable(modeloTabla);
        tablaMiembros.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tablaMiembros);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnActualizar = new JButton("Actualizar Lista");
        btnEliminar = new JButton("Eliminar Seleccionado");
        
        btnActualizar.addActionListener(e -> actualizarDatos());
        btnEliminar.addActionListener(e -> eliminarMiembroSeleccionado());
        
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    public void actualizarDatos() {
        modeloTabla.setRowCount(0);
        List<Miembro> miembros = controlador.getControlMiembros().getListaDeMiembros();
        
        for (Miembro miembro : miembros) {
            Object[] fila = {
                miembro.getId(),
                miembro.getNombre(),
                miembro.getEdad(),
                miembro.getTipoMembresia(),
                miembro.getEntrenadorAsignado() != null ? 
                    miembro.getEntrenadorAsignado().getNombre() : "Sin asignar",
                miembro.getRutinasAsignadas().size()
            };
            modeloTabla.addRow(fila);
        }
    }
    
    private void eliminarMiembroSeleccionado() {
        int filaSeleccionada = tablaMiembros.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un miembro para eliminar",
                                        "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar este miembro?", "Confirmar",
            JOptionPane.YES_NO_OPTION);
            
        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
            Miembro miembro = controlador.getControlMiembros().buscarMiembro(id);
            if (miembro != null) {
                controlador.getControlMiembros().eliminarMiembro(miembro);
                actualizarDatos();
                JOptionPane.showMessageDialog(this, "Miembro eliminado exitosamente");
            }
        }
    }
}
