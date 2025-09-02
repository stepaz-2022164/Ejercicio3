/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.sergiotepaz.system;
import org.sergiotepaz.view.VentanaPrincipalGimnasio;
/**
 * Clase principal del sistema de gestión de gimnasio
 * @author Sergio Tepaz
 * @version 24
 */
public class SistemaGimnasio {
    
    /**
     * Método principal para iniciar la aplicación
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        // Configurar Look and Feel
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si no se puede configurar, usar el predeterminado
            System.err.println("No se pudo configurar el Look and Feel: " + e.getMessage());
        }
        
        // Iniciar la aplicación en el Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            VentanaPrincipalGimnasio ventanaPrincipal = new VentanaPrincipalGimnasio();
            ventanaPrincipal.setVisible(true);
        });
    }
}
