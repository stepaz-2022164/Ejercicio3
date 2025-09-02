/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sergiotepaz.view;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Rutina;

/**
 * Vista para actualizar información de rutinas
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaActualizarRutina extends JInternalFrame {
    
    private JComboBox<ComboItem<Rutina>> cmbRutinas;
    private JTextField txtNombre;
    private JTextArea txtDescripcion;
    private JComboBox<String> cmbNivel;
    private JCheckBox chkActiva;
    private JButton btnBuscar;
    private JButton btnActualizar;
    private JButton btnLimpiar;
    
    private final ControlDeGimnasio controlador;
    private Rutina rutinaSeleccionada;
    
    public VistaActualizarRutina() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        cargarRutinas();
    }
    
    private void initComponents() {
        setTitle("Actualizar Rutina");
        setClosable(true);
        setResizable(true);
        setSize(500, 450);
        setLocation(450, 100);
        
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Actualizar Información de Rutina");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        panelPrincipal.add(lblTitulo, gbc);
        
        // Selección de rutina
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Seleccionar Rutina:"), gbc);
        gbc.gridx = 1;
        cmbRutinas = new JComboBox<>();
        panelPrincipal.add(cmbRutinas, gbc);
        
        // Botón buscar
        gbc.gridy = 2; gbc.gridx = 0; gbc.gridwidth = 2;
        btnBuscar = new JButton("Cargar Datos");
        btnBuscar.addActionListener(e -> cargarDatosRutina());
        panelPrincipal.add(btnBuscar, gbc);
        
        // Campos de edición
        gbc.gridwidth = 1; gbc.gridy = 3; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(20);
        txtNombre.setEnabled(false);
        panelPrincipal.add(txtNombre, gbc);
        
        // Descripción
        gbc.gridy = 4; gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panelPrincipal.add(new JLabel("Descripción:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
        txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setEnabled(false);
        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        panelPrincipal.add(scrollDescripcion, gbc);
        
        // Nivel
        gbc.gridy = 5; gbc.gridx = 0; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        panelPrincipal.add(new JLabel("Nivel:"), gbc);
        gbc.gridx = 1;
        cmbNivel = new JComboBox<>(new String[]{"Principiante", "Intermedio", "Avanzado"});
        cmbNivel.setEnabled(false);
        panelPrincipal.add(cmbNivel, gbc);
        
        // Estado activo
        gbc.gridy = 6; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        chkActiva = new JCheckBox("Rutina Activa");
        chkActiva.setEnabled(false);
        panelPrincipal.add(chkActiva, gbc);
        
        // Botones de acción
        gbc.gridy = 7; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnActualizar = new JButton("Actualizar");
        btnLimpiar = new JButton("Limpiar");
        
        btnActualizar.addActionListener(e -> actualizarRutina());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        btnActualizar.setEnabled(false);
        
        panelBotones.add(btnActualizar);
        panelBotones.add(btnLimpiar);
        panelPrincipal.add(panelBotones, gbc);
        
        add(panelPrincipal);
    }
    
    private void cargarRutinas() {
        cmbRutinas.removeAllItems();
        List<Rutina> rutinas = controlador.getControlRutinas().getListaDeRutinas();
        
        for (Rutina rutina : rutinas) {
            ComboItem<Rutina> item = new ComboItem<>(rutina, 
                String.format("%s - %s (ID: %d)", rutina.getNombre(), 
                             rutina.getNivel(), rutina.getId()));
            cmbRutinas.addItem(item);
        }
    }
    
    private void cargarDatosRutina() {
        ComboItem<Rutina> item = (ComboItem<Rutina>) cmbRutinas.getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una rutina", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        rutinaSeleccionada = item.getObject();
        txtNombre.setText(rutinaSeleccionada.getNombre());
        txtDescripcion.setText(rutinaSeleccionada.getDescripcion());
        cmbNivel.setSelectedItem(rutinaSeleccionada.getNivel());
        chkActiva.setSelected(rutinaSeleccionada.isActiva());
        
        // Habilitar campos
        txtNombre.setEnabled(true);
        txtDescripcion.setEnabled(true);
        cmbNivel.setEnabled(true);
        chkActiva.setEnabled(true);
        btnActualizar.setEnabled(true);
    }
    
    private void actualizarRutina() {
        if (rutinaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "No hay rutina seleccionada", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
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
            
            // Crear rutina actualizada
            Rutina rutinaActualizada = new Rutina(
                rutinaSeleccionada.getId(),
                nombre,
                descripcion,
                (String) cmbNivel.getSelectedItem()
            );
            
            rutinaActualizada.setActiva(chkActiva.isSelected());
            
            // Mantener las relaciones existentes
            rutinaActualizada.setMiembrosPracticantes(rutinaSeleccionada.getMiembrosPracticantes());
            
            controlador.getControlRutinas().actualizarRutina(rutinaSeleccionada, rutinaActualizada);
            
            JOptionPane.showMessageDialog(this, "Rutina actualizada exitosamente", 
                                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCampos();
            cargarRutinas();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al actualizar la rutina: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        txtNombre.setEnabled(false);
        txtDescripcion.setText("");
        txtDescripcion.setEnabled(false);
        cmbNivel.setSelectedIndex(0);
        cmbNivel.setEnabled(false);
        chkActiva.setSelected(true);
        chkActiva.setEnabled(false);
        btnActualizar.setEnabled(false);
        rutinaSeleccionada = null;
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
