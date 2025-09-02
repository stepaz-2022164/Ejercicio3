/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sergiotepaz.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import org.sergiotepaz.controller.ControlDeGimnasio;
import org.sergiotepaz.model.Miembro;
import org.sergiotepaz.model.Entrenador;
import org.sergiotepaz.model.Rutina;

/**
 * Vista para gestionar asignaciones entre miembros, entrenadores y rutinas
 * @author Sergio Tepaz
 * @version 24
 */
public class VistaAsignaciones extends JInternalFrame {
    
    private JTabbedPane tabbedPane;
    
    // Panel de asignar entrenador
    private JComboBox<ComboItem<Miembro>> cmbMiembros;
    private JComboBox<ComboItem<Entrenador>> cmbEntrenadores;
    private JButton btnAsignarEntrenador;
    
    // Panel de asignar rutina
    private JComboBox<ComboItem<Miembro>> cmbMiembrosRutina;
    private JComboBox<ComboItem<Rutina>> cmbRutinas;
    private JButton btnAsignarRutina;
    
    private final ControlDeGimnasio controlador;
    
    public VistaAsignaciones() {
        this.controlador = ControlDeGimnasio.getInstancia();
        initComponents();
        actualizarDatos();
    }
    
    private void initComponents() {
        setTitle("Gestión de Asignaciones");
        setClosable(true);
        setResizable(true);
        setSize(500, 300);
        setLocation(250, 150);
        
        tabbedPane = new JTabbedPane();
        
        // Panel para asignar entrenadores
        JPanel panelEntrenador = crearPanelAsignacionEntrenador();
        tabbedPane.addTab("Asignar Entrenador", panelEntrenador);
        
        // Panel para asignar rutinas
        JPanel panelRutina = crearPanelAsignacionRutina();
        tabbedPane.addTab("Asignar Rutina", panelRutina);
        
        add(tabbedPane);
    }
    
    private JPanel crearPanelAsignacionEntrenador() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Asignar Entrenador a Miembro");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        panel.add(lblTitulo, gbc);
        
        // Selección de miembro
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Miembro:"), gbc);
        gbc.gridx = 1;
        cmbMiembros = new JComboBox<>();
        panel.add(cmbMiembros, gbc);
        
        // Selección de entrenador
        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Entrenador:"), gbc);
        gbc.gridx = 1;
        cmbEntrenadores = new JComboBox<>();
        panel.add(cmbEntrenadores, gbc);
        
        // Botón
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        btnAsignarEntrenador = new JButton("Asignar Entrenador");
        btnAsignarEntrenador.addActionListener(this::asignarEntrenador);
        panel.add(btnAsignarEntrenador, gbc);
        
        return panel;
    }
    
    private JPanel crearPanelAsignacionRutina() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Asignar Rutina a Miembro");
        lblTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        panel.add(lblTitulo, gbc);
        
        // Selección de miembro
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Miembro:"), gbc);
        gbc.gridx = 1;
        cmbMiembrosRutina = new JComboBox<>();
        panel.add(cmbMiembrosRutina, gbc);
        
        // Selección de rutina
        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Rutina:"), gbc);
        gbc.gridx = 1;
        cmbRutinas = new JComboBox<>();
        panel.add(cmbRutinas, gbc);
        
        // Botón
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        btnAsignarRutina = new JButton("Asignar Rutina");
        btnAsignarRutina.addActionListener(this::asignarRutina);
        panel.add(btnAsignarRutina, gbc);
        
        return panel;
    }
    
    public void actualizarDatos() {
        actualizarComboMiembros();
        actualizarComboEntrenadores();
        actualizarComboRutinas();
    }
    
    private void actualizarComboMiembros() {
        cmbMiembros.removeAllItems();
        cmbMiembrosRutina.removeAllItems();
        
        List<Miembro> miembros = controlador.getControlMiembros().getListaDeMiembros();
        for (Miembro miembro : miembros) {
            ComboItem<Miembro> item = new ComboItem<>(miembro, miembro.getNombre());
            cmbMiembros.addItem(item);
            cmbMiembrosRutina.addItem(item);
        }
    }
    
    private void actualizarComboEntrenadores() {
        cmbEntrenadores.removeAllItems();
        
        List<Entrenador> entrenadores = controlador.getControlEntrenadores().getListaDeEntrenadores();
        for (Entrenador entrenador : entrenadores) {
            ComboItem<Entrenador> item = new ComboItem<>(entrenador, 
                entrenador.getNombre() + " (" + entrenador.getEspecialidad() + ")");
            cmbEntrenadores.addItem(item);
        }
    }
    
    private void actualizarComboRutinas() {
        cmbRutinas.removeAllItems();
        
        List<Rutina> rutinas = controlador.getControlRutinas().getRutinasActivas();
        for (Rutina rutina : rutinas) {
            ComboItem<Rutina> item = new ComboItem<>(rutina, 
                rutina.getNombre() + " (" + rutina.getNivel() + ")");
            cmbRutinas.addItem(item);
        }
    }
    
    private void asignarEntrenador(ActionEvent e) {
        ComboItem<Miembro> miembroItem = (ComboItem<Miembro>) cmbMiembros.getSelectedItem();
        ComboItem<Entrenador> entrenadorItem = (ComboItem<Entrenador>) cmbEntrenadores.getSelectedItem();
        
        if (miembroItem == null || entrenadorItem == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un miembro y un entrenador",
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        boolean exito = controlador.asignarEntrenadorAMiembro(
            miembroItem.getObject().getId(), 
            entrenadorItem.getObject().getId()
        );
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "Entrenador asignado exitosamente");
        } else {
            JOptionPane.showMessageDialog(this, "Error al asignar entrenador",
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void asignarRutina(ActionEvent e) {
        ComboItem<Miembro> miembroItem = (ComboItem<Miembro>) cmbMiembrosRutina.getSelectedItem();
        ComboItem<Rutina> rutinaItem = (ComboItem<Rutina>) cmbRutinas.getSelectedItem();
        
        if (miembroItem == null || rutinaItem == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un miembro y una rutina",
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        boolean exito = controlador.asignarRutinaAMiembro(
            miembroItem.getObject().getId(), 
            rutinaItem.getObject().getId()
        );
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "Rutina asignada exitosamente");
        } else {
            JOptionPane.showMessageDialog(this, "Error al asignar rutina",
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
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

