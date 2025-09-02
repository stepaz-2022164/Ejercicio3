package org.sergiotepaz.view;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Entrenador;

/**
 * Vista para actualizar información de entrenadores
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaActualizarEntrenador extends JInternalFrame {
    
    private JComboBox<ComboItem<Entrenador>> cmbEntrenadores;
    private JTextField txtNombre;
    private JComboBox<String> cmbEspecialidad;
    private JButton btnBuscar;
    private JButton btnActualizar;
    private JButton btnLimpiar;
    
    private final ControlDeGimnasio controlador;
    private Entrenador entrenadorSeleccionado;
    
    public VistaActualizarEntrenador() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        cargarEntrenadores();
    }
    
    private void initComponents() {
        setTitle("Actualizar Entrenador");
        setClosable(true);
        setResizable(true);
        setSize(450, 300);
        setLocation(400, 100);
        
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Actualizar Información de Entrenador");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        panelPrincipal.add(lblTitulo, gbc);
        
        // Selección de entrenador
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Seleccionar Entrenador:"), gbc);
        gbc.gridx = 1;
        cmbEntrenadores = new JComboBox<>();
        panelPrincipal.add(cmbEntrenadores, gbc);
        
        // Botón buscar
        gbc.gridy = 2; gbc.gridx = 0; gbc.gridwidth = 2;
        btnBuscar = new JButton("Cargar Datos");
        btnBuscar.addActionListener(e -> cargarDatosEntrenador());
        panelPrincipal.add(btnBuscar, gbc);
        
        // Campos de edición
        gbc.gridwidth = 1; gbc.gridy = 3; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(15);
        txtNombre.setEnabled(false);
        panelPrincipal.add(txtNombre, gbc);
        
        gbc.gridy = 4; gbc.gridx = 0;
        panelPrincipal.add(new JLabel("Especialidad:"), gbc);
        gbc.gridx = 1;
        cmbEspecialidad = new JComboBox<>(new String[]{
            "Cardio", "Fuerza", "Yoga", "Pilates", "CrossFit", "Funcional", "Natación"
        });
        cmbEspecialidad.setEnabled(false);
        panelPrincipal.add(cmbEspecialidad, gbc);
        
        // Botones de acción
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnActualizar = new JButton("Actualizar");
        btnLimpiar = new JButton("Limpiar");
        
        btnActualizar.addActionListener(e -> actualizarEntrenador());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        btnActualizar.setEnabled(false);
        
        panelBotones.add(btnActualizar);
        panelBotones.add(btnLimpiar);
        panelPrincipal.add(panelBotones, gbc);
        
        add(panelPrincipal);
    }
    
    private void cargarEntrenadores() {
        cmbEntrenadores.removeAllItems();
        List<Entrenador> entrenadores = controlador.getControlEntrenadores().getListaDeEntrenadores();
        
        for (Entrenador entrenador : entrenadores) {
            ComboItem<Entrenador> item = new ComboItem<>(entrenador, 
                String.format("%s - %s (ID: %d)", entrenador.getNombre(), 
                             entrenador.getEspecialidad(), entrenador.getId()));
            cmbEntrenadores.addItem(item);
        }
    }
    
    private void cargarDatosEntrenador() {
        ComboItem<Entrenador> item = (ComboItem<Entrenador>) cmbEntrenadores.getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un entrenador", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        entrenadorSeleccionado = item.getObject();
        txtNombre.setText(entrenadorSeleccionado.getNombre());
        cmbEspecialidad.setSelectedItem(entrenadorSeleccionado.getEspecialidad());
        
        // Habilitar campos
        txtNombre.setEnabled(true);
        cmbEspecialidad.setEnabled(true);
        btnActualizar.setEnabled(true);
    }
    
    private void actualizarEntrenador() {
        if (entrenadorSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "No hay entrenador seleccionado", 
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
            
            // Crear entrenador actualizado
            Entrenador entrenadorActualizado = new Entrenador(
                entrenadorSeleccionado.getId(),
                nombre,
                (String) cmbEspecialidad.getSelectedItem()
            );
            
            // Mantener las relaciones existentes
            entrenadorActualizado.setClientesAsignados(entrenadorSeleccionado.getClientesAsignados());
            
            controlador.getControlEntrenadores().actualizarEntrenador(entrenadorSeleccionado, entrenadorActualizado);
            
            JOptionPane.showMessageDialog(this, "Entrenador actualizado exitosamente", 
                                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCampos();
            cargarEntrenadores();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al actualizar el entrenador: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        txtNombre.setEnabled(false);
        cmbEspecialidad.setSelectedIndex(0);
        cmbEspecialidad.setEnabled(false);
        btnActualizar.setEnabled(false);
        entrenadorSeleccionado = null;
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
