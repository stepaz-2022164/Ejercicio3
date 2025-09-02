package org.sergiotepaz.view;
import javax.swing.*;
import java.awt.*;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Entrenador;

/**
 * Vista para agregar nuevos entrenadores
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaAgregarEntrenador extends JInternalFrame {
    
    private JTextField txtNombre;
    private JComboBox<String> cmbEspecialidad;
    private JButton btnGuardar;
    private JButton btnLimpiar;
    
    private final ControlDeGimnasio controlador;
    
    public VistaAgregarEntrenador() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Agregar Nuevo Entrenador");
        setClosable(true);
        setResizable(true);
        setSize(400, 250);
        setLocation(100, 50);
        
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Nuevo Entrenador");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        panelPrincipal.add(lblTitulo, gbc);
        
        // Nombre
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(15);
        panelPrincipal.add(txtNombre, gbc);
        
        // Especialidad
        gbc.gridy = 2; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Especialidad:"), gbc);
        gbc.gridx = 1;
        cmbEspecialidad = new JComboBox<>(new String[]{
            "Cardio", "Fuerza", "Yoga", "Pilates", "CrossFit", "Funcional", "Natación"
        });
        panelPrincipal.add(cmbEspecialidad, gbc);
        
        // Botones
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        
        btnGuardar.addActionListener(e -> guardarEntrenador());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelPrincipal.add(panelBotones, gbc);
        
        add(panelPrincipal);
    }
    
    private void guardarEntrenador() {
        try {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String especialidad = (String) cmbEspecialidad.getSelectedItem();
            
            Entrenador nuevoEntrenador = controlador.getControlEntrenadores().crearEntrenador(nombre, especialidad);
            
            JOptionPane.showMessageDialog(this, 
                "Entrenador creado exitosamente\nID: " + nuevoEntrenador.getId(),
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCampos();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al guardar el entrenador: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        cmbEspecialidad.setSelectedIndex(0);
    }
}