package org.sergiotepaz.controller;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.sergiotepaz.model.Miembro;
import org.sergiotepaz.model.Entrenador;
import org.sergiotepaz.model.Rutina;

/**
 * Controlador principal del gimnasio que coordina todas las operaciones
 * @author Sergio Tepaz
 * @version 24
 */
public class ControlDeGimnasio {
    private final ControlDeMiembro controlMiembros;
    private final ControlDeEntrenador controlEntrenadores;
    private final ControlDeRutina controlRutinas;
    private static ControlDeGimnasio instancia;

    private ControlDeGimnasio() {
        this.controlMiembros = ControlDeMiembro.getInstancia();
        this.controlEntrenadores = ControlDeEntrenador.getInstancia();
        this.controlRutinas = ControlDeRutina.getInstancia();
    }

    public static ControlDeGimnasio getInstancia() {
        if (instancia == null) {
            instancia = new ControlDeGimnasio();
        }
        return instancia;
    }

    // Métodos de integración
    public boolean asignarEntrenadorAMiembro(int idMiembro, int idEntrenador) {
        Miembro miembro = controlMiembros.buscarMiembro(idMiembro);
        Entrenador entrenador = controlEntrenadores.buscarEntrenador(idEntrenador);
        
        if (miembro != null && entrenador != null) {
            miembro.asignarEntrenador(entrenador);
            return true;
        }
        return false;
    }

    public boolean asignarRutinaAMiembro(int idMiembro, int idRutina) {
        Miembro miembro = controlMiembros.buscarMiembro(idMiembro);
        Rutina rutina = controlRutinas.buscarRutina(idRutina);
        
        if (miembro != null && rutina != null && rutina.isActiva()) {
            miembro.agregarRutina(rutina);
            return true;
        }
        return false;
    }

    // Métodos de reportes
    public Optional<Rutina> getRutinaMasPopular() {
        return controlRutinas.getListaDeRutinas().stream()
                .max(Comparator.comparingInt(Rutina::getCantidadPracticantes));
    }

    public Optional<Entrenador> getEntrenadorConMasClientes() {
        return controlEntrenadores.getListaDeEntrenadores().stream()
                .max(Comparator.comparingInt(Entrenador::getCantidadClientes));
    }

    public long contarRutinasActivas() {
        return controlRutinas.contarRutinasActivas();
    }

    public String generarReporteEstadisticas() {
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== ESTADÍSTICAS DEL GIMNASIO ===\n");
        reporte.append("Total de miembros: ").append(controlMiembros.cantidadDeElementos()).append("\n");
        reporte.append("Total de entrenadores: ").append(controlEntrenadores.cantidadDeElementos()).append("\n");
        reporte.append("Total de rutinas: ").append(controlRutinas.cantidadDeElementos()).append("\n");
        reporte.append("Rutinas activas: ").append(contarRutinasActivas()).append("\n");
        
        getRutinaMasPopular().ifPresentOrElse(
            rutina -> reporte.append("Rutina más popular: ").append(rutina.getNombre())
                            .append(" (").append(rutina.getCantidadPracticantes()).append(" practicantes)\n"),
            () -> reporte.append("No hay rutinas disponibles\n")
        );
        
        getEntrenadorConMasClientes().ifPresentOrElse(
            entrenador -> reporte.append("Entrenador con más clientes: ").append(entrenador.getNombre())
                               .append(" (").append(entrenador.getCantidadClientes()).append(" clientes)\n"),
            () -> reporte.append("No hay entrenadores disponibles\n")
        );
        
        return reporte.toString();
    }

    // Métodos de acceso a controladores
    public ControlDeMiembro getControlMiembros() { return controlMiembros; }
    public ControlDeEntrenador getControlEntrenadores() { return controlEntrenadores; }
    public ControlDeRutina getControlRutinas() { return controlRutinas; }
}