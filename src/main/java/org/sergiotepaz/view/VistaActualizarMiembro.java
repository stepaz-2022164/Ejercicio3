package org.sergiotepaz.view;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Miembro;

/**
 * Vista para actualizar información de miembros
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaActualizarMiembro extends JInternalFrame {
    
    private JComboBox<ComboItem<Miembro>> cmbMiembros;
    private JTextField txtNombre;
    private JSpinner spnEdad;
    private JComboBox<String> cmbTipoMembresia;
    private JButton btnBuscar;
    private JButton btnActualizar;
    private JButton btnLimpiar;
    
    private final ControlDeGimnasio controlador;
    private Miembro miembroSeleccionado;
    
    public VistaActualizarMiembro() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        cargarMiembros();
    }
    
    private void initComponents() {
        setTitle("Actualizar Miembro");
        setClosable(true);
        setResizable(true);
        setSize(450, 350);
        setLocation(350, 100);
        
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Actualizar Información de Miembro");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        panelPrincipal.add(lblTitulo, gbc);
        
        // Selección de miembro
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Seleccionar Miembro:"), gbc);
        gbc.gridx = 1;
        cmbMiembros = new JComboBox<>();
        panelPrincipal.add(cmbMiembros, gbc);
        
        // Botón buscar
        gbc.gridy = 2; gbc.gridx = 0; gbc.gridwidth = 2;
        btnBuscar = new JButton("Cargar Datos");
        btnBuscar.addActionListener(e -> cargarDatosMiembro());
        panelPrincipal.add(btnBuscar, gbc);
        
        // Campos de edición
        gbc.gridwidth = 1; gbc.gridy = 3; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(15);
        txtNombre.setEnabled(false);
        panelPrincipal.add(txtNombre, gbc);
        
        gbc.gridy = 4; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Edad:"), gbc);
        gbc.gridx = 1;
        spnEdad = new JSpinner(new SpinnerNumberModel(18, 16, 100, 1));
        spnEdad.setEnabled(false);
        panelPrincipal.add(spnEdad, gbc);
        
        gbc.gridy = 5; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Tipo de Membresía:"), gbc);
        gbc.gridx = 1;
        cmbTipoMembresia = new JComboBox<>(new String[]{"Básica", "Premium", "VIP"});
        cmbTipoMembresia.setEnabled(false);
        panelPrincipal.add(cmbTipoMembresia, gbc);
        
        // Botones de acción
        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnActualizar = new JButton("Actualizar");
        btnLimpiar = new JButton("Limpiar");
        
        btnActualizar.addActionListener(e -> actualizarMiembro());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        btnActualizar.setEnabled(false);
        
        panelBotones.add(btnActualizar);
        panelBotones.add(btnLimpiar);
        panelPrincipal.add(panelBotones, gbc);
        
        add(panelPrincipal);
    }
    
    private void cargarMiembros() {
        cmbMiembros.removeAllItems();
        List<Miembro> miembros = controlador.getControlMiembros().getListaDeMiembros();
        
        for (Miembro miembro : miembros) {
            ComboItem<Miembro> item = new ComboItem<>(miembro, 
                String.format("%s (ID: %d)", miembro.getNombre(), miembro.getId()));
            cmbMiembros.addItem(item);
        }
    }
    
    private void cargarDatosMiembro() {
        ComboItem<Miembro> item = (ComboItem<Miembro>) cmbMiembros.getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un miembro", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        miembroSeleccionado = item.getObject();
        txtNombre.setText(miembroSeleccionado.getNombre());
        spnEdad.setValue(miembroSeleccionado.getEdad());
        cmbTipoMembresia.setSelectedItem(miembroSeleccionado.getTipoMembresia());
        
        // Habilitar campos
        txtNombre.setEnabled(true);
        spnEdad.setEnabled(true);
        cmbTipoMembresia.setEnabled(true);
        btnActualizar.setEnabled(true);
    }
    
    private void actualizarMiembro() {
        if (miembroSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "No hay miembro seleccionado", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Crear miembro actualizado
            Miembro miembroActualizado = new Miembro(
                miembroSeleccionado.getId(),
                nombre,
                (Integer) spnEdad.getValue(),
                (String) cmbTipoMembresia.getSelectedItem()
            );
            
            // Mantener las relaciones existentes
            miembroActualizado.setEntrenadorAsignado(miembroSeleccionado.getEntrenadorAsignado());
            miembroActualizado.setRutinasAsignadas(miembroSeleccionado.getRutinasAsignadas());
            
            controlador.getControlMiembros().actualizarMiembro(miembroSeleccionado, miembroActualizado);
            
            JOptionPane.showMessageDialog(this, "Miembro actualizado exitosamente", 
                                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCampos();
            cargarMiembros();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al actualizar el miembro: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        txtNombre.setEnabled(false);
        spnEdad.setValue(18);
        spnEdad.setEnabled(false);
        cmbTipoMembresia.setSelectedIndex(0);
        cmbTipoMembresia.setEnabled(false);
        btnActualizar.setEnabled(false);
        miembroSeleccionado = null;
    }
    
    // Clase auxiliar para ComboBox
    private static class ComboItem<T> {
        private final T object;
        private final String displayText;
        
        public ComboItem(T object, String displayText) {
            this.object = object;
            this.displayText = displayText;
        }
        
        public T getObject() {
            return object;
        }
        
        @Override
        public String toString() {
            return displayText;
        }
    }
}

