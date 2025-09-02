package org.sergiotepaz.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de la clase Miembro (Cliente del gimnasio)
 * @author Sergio Tepaz
 * @version 24
 */
public class Miembro {
    private int id;
    private String nombre;
    private int edad;
    private String tipoMembresia;
    private Entrenador entrenadorAsignado;
    private List<Rutina> rutinasAsignadas;

    // Constructores
    public Miembro() {
        this.rutinasAsignadas = new ArrayList<>();
    }

    public Miembro(int id, String nombre, int edad, String tipoMembresia) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.tipoMembresia = tipoMembresia;
        this.rutinasAsignadas = new ArrayList<>();
    }

    // Métodos de negocio
    public void asignarEntrenador(Entrenador entrenador) {
        this.entrenadorAsignado = entrenador;
        if (entrenador != null) {
            entrenador.asignarCliente(this);
        }
    }

    public void agregarRutina(Rutina rutina) {
        if (rutina != null && !rutinasAsignadas.contains(rutina)) {
            rutinasAsignadas.add(rutina);
            rutina.agregarPracticante(this);
        }
    }

    public void removerRutina(Rutina rutina) {
        if (rutina != null && rutinasAsignadas.contains(rutina)) {
            rutinasAsignadas.remove(rutina);
            rutina.removerPracticante(this);
        }
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getTipoMembresia() { return tipoMembresia; }
    public void setTipoMembresia(String tipoMembresia) { this.tipoMembresia = tipoMembresia; }

    public Entrenador getEntrenadorAsignado() { return entrenadorAsignado; }
    public void setEntrenadorAsignado(Entrenador entrenadorAsignado) { this.entrenadorAsignado = entrenadorAsignado; }

    public List<Rutina> getRutinasAsignadas() { return new ArrayList<>(rutinasAsignadas); }
    public void setRutinasAsignadas(List<Rutina> rutinasAsignadas) { 
        this.rutinasAsignadas = rutinasAsignadas != null ? rutinasAsignadas : new ArrayList<>(); 
    }

    @Override
    public String toString() {
        return String.format("Miembro{id=%d, nombre='%s', edad=%d, tipoMembresia='%s'}", 
                            id, nombre, edad, tipoMembresia);
    }
}
