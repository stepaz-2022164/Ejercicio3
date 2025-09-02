package org.sergiotepaz.view;
import javax.swing.*;
import java.awt.*;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Miembro;

/**
 * Vista para agregar nuevos miembros
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaAgregarMiembro extends JInternalFrame {
    
    private JTextField txtNombre;
    private JSpinner spnEdad;
    private JComboBox<String> cmbTipoMembresia;
    private JButton btnGuardar;
    private JButton btnLimpiar;
    
    private final ControlDeGimnasio controlador;
    
    public VistaAgregarMiembro() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Agregar Nuevo Miembro");
        setClosable(true);
        setResizable(true);
        setSize(400, 300);
        setLocation(50, 50);
        
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Nuevo Miembro");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        panelPrincipal.add(lblTitulo, gbc);
        
        // Nombre
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(15);
        panelPrincipal.add(txtNombre, gbc);
        
        // Edad
        gbc.gridy = 2; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Edad:"), gbc);
        gbc.gridx = 1;
        spnEdad = new JSpinner(new SpinnerNumberModel(18, 16, 100, 1));
        panelPrincipal.add(spnEdad, gbc);
        
        // Tipo de Membresía
        gbc.gridy = 3; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Tipo de Membresía:"), gbc);
        gbc.gridx = 1;
        cmbTipoMembresia = new JComboBox<>(new String[]{"Básica", "Premium", "VIP"});
        panelPrincipal.add(cmbTipoMembresia, gbc);
        
        // Botones
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        
        btnGuardar.addActionListener(e -> guardarMiembro());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelPrincipal.add(panelBotones, gbc);
        
        add(panelPrincipal);
    }
    
    private void guardarMiembro() {
        try {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int edad = (Integer) spnEdad.getValue();
            String tipoMembresia = (String) cmbTipoMembresia.getSelectedItem();
            
            Miembro nuevoMiembro = controlador.getControlMiembros().crearMiembro(nombre, edad, tipoMembresia);
            
            JOptionPane.showMessageDialog(this, 
                "Miembro creado exitosamente\nID: " + nuevoMiembro.getId(),
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCampos();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al guardar el miembro: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        spnEdad.setValue(18);
        cmbTipoMembresia.setSelectedIndex(0);
    }
}
