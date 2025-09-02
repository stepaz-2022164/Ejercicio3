package org.sergiotepaz.controller;
import java.util.ArrayList;
import java.util.List;
import org.sergiotepaz.model.Rutina;

/**
 * Controlador para operaciones CRUD de Rutina
 * @author Sergio Tepaz
 * @version 24
 */
public class ControlDeRutina {
    private List<Rutina> listaDeRutinas;
    private static ControlDeRutina instancia;
    private int contadorId;

    private ControlDeRutina() {
        this.listaDeRutinas = new ArrayList<>();
        this.contadorId = 1;
    }

    public static ControlDeRutina getInstancia() {
        if (instancia == null) {
            instancia = new ControlDeRutina();
        }
        return instancia;
    }

    public Rutina crearRutina(String nombre, String descripcion, String nivel) {
        Rutina rutina = new Rutina(contadorId++, nombre, descripcion, nivel);
        listaDeRutinas.add(rutina);
        return rutina;
    }

    public void agregarRutina(Rutina rutina) {
        if (rutina != null) {
            listaDeRutinas.add(rutina);
        }
    }

    public List<Rutina> getListaDeRutinas() {
        return new ArrayList<>(listaDeRutinas);
    }

    public void eliminarRutina(Rutina rutina) {
        listaDeRutinas.remove(rutina);
    }

    public Rutina buscarRutina(int id) {
        return listaDeRutinas.stream()
                .filter(rutina -> rutina.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void actualizarRutina(Rutina rutinaAntigua, Rutina rutinaActualizada) {
        int index = listaDeRutinas.indexOf(rutinaAntigua);
        if (index != -1) {
            listaDeRutinas.set(index, rutinaActualizada);
        }
    }

    public int cantidadDeElementos() {
        return listaDeRutinas.size();
    }

    public long contarRutinasActivas() {
        return listaDeRutinas.stream()
                .filter(Rutina::isActiva)
                .count();
    }

    public List<Rutina> getRutinasActivas() {
        return listaDeRutinas.stream()
                .filter(Rutina::isActiva)
                .toList();
    }
}