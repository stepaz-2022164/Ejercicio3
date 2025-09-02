package org.sergiotepaz.controller;
import java.util.ArrayList;
import java.util.List;
import org.sergiotepaz.model.Entrenador;

/**
 * Controlador para operaciones CRUD de Entrenador
 * @author Sergio Tepaz
 * @version 24
 */
public class ControlDeEntrenador {
    private List<Entrenador> listaDeEntrenadores;
    private static ControlDeEntrenador instancia;
    private int contadorId;

    private ControlDeEntrenador() {
        this.listaDeEntrenadores = new ArrayList<>();
        this.contadorId = 1;
    }

    public static ControlDeEntrenador getInstancia() {
        if (instancia == null) {
            instancia = new ControlDeEntrenador();
        }
        return instancia;
    }

    public Entrenador crearEntrenador(String nombre, String especialidad) {
        Entrenador entrenador = new Entrenador(contadorId++, nombre, especialidad);
        listaDeEntrenadores.add(entrenador);
        return entrenador;
    }

    public void agregarEntrenador(Entrenador entrenador) {
        if (entrenador != null) {
            listaDeEntrenadores.add(entrenador);
        }
    }

    public List<Entrenador> getListaDeEntrenadores() {
        return new ArrayList<>(listaDeEntrenadores);
    }

    public void eliminarEntrenador(Entrenador entrenador) {
        listaDeEntrenadores.remove(entrenador);
    }

    public Entrenador buscarEntrenador(int id) {
        return listaDeEntrenadores.stream()
                .filter(entrenador -> entrenador.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void actualizarEntrenador(Entrenador entrenadorAntiguo, Entrenador entrenadorActualizado) {
        int index = listaDeEntrenadores.indexOf(entrenadorAntiguo);
        if (index != -1) {
            listaDeEntrenadores.set(index, entrenadorActualizado);
        }
    }

    public int cantidadDeElementos() {
        return listaDeEntrenadores.size();
    }
}
