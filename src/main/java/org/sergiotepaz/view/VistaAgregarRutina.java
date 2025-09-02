/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sergiotepaz.view;
import javax.swing.*;
import java.awt.*;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Rutina;

/**
 * Vista para agregar nuevas rutinas
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaAgregarRutina extends JInternalFrame {
    
    private JTextField txtNombre;
    private JTextArea txtDescripcion;
    private JComboBox<String> cmbNivel;
    private JButton btnGuardar;
    private JButton btnLimpiar;
    
    private final ControlDeGimnasio controlador;
    
    public VistaAgregarRutina() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Agregar Nueva Rutina");
        setClosable(true);
        setResizable(true);
        setSize(500, 400);
        setLocation(200, 50);
        
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Nueva Rutina");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        panelPrincipal.add(lblTitulo, gbc);
        
        // Nombre
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(20);
        panelPrincipal.add(txtNombre, gbc);
        
        // Descripción
        gbc.gridy = 2; gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panelPrincipal.add(new JLabel("Descripción:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
        txtDescripcion = new JTextArea(5, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        panelPrincipal.add(scrollDescripcion, gbc);
        
        // Nivel
        gbc.gridy = 3; gbc.gridx = 0; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        panelPrincipal.add(new JLabel("Nivel:"), gbc);
        gbc.gridx = 1;
        cmbNivel = new JComboBox<>(new String[]{"Principiante", "Intermedio", "Avanzado"});
        panelPrincipal.add(cmbNivel, gbc);
        
        // Botones
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        
        btnGuardar.addActionListener(e -> guardarRutina());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelPrincipal.add(panelBotones, gbc);
        
        add(panelPrincipal);
    }
    
    private void guardarRutina() {
        try {
            String nombre = txtNombre.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (descripcion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "La descripción no puede estar vacía", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String nivel = (String) cmbNivel.getSelectedItem();
            
            Rutina nuevaRutina = controlador.getControlRutinas().crearRutina(nombre, descripcion, nivel);
            
            JOptionPane.showMessageDialog(this, 
                "Rutina creada exitosamente\nID: " + nuevaRutina.getId(),
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCampos();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al guardar la rutina: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        cmbNivel.setSelectedIndex(0);
    }
}
