package org.sergiotepaz.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de la clase Rutina
 * @author Sergio Tepaz
 * @version 24
 */
public class Rutina {
    private int id;
    private String nombre;
    private String descripcion;
    private String nivel;
    private boolean activa;
    private List<Miembro> miembrosPracticantes;

    // Constructores
    public Rutina() {
        this.miembrosPracticantes = new ArrayList<>();
        this.activa = true;
    }

    public Rutina(int id, String nombre, String descripcion, String nivel) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.activa = true;
        this.miembrosPracticantes = new ArrayList<>();
    }

    // Métodos de negocio
    public void agregarPracticante(Miembro miembro) {
        if (miembro != null && !miembrosPracticantes.contains(miembro) && activa) {
            miembrosPracticantes.add(miembro);
        }
    }

    public void removerPracticante(Miembro miembro) {
        if (miembro != null) {
            miembrosPracticantes.remove(miembro);
        }
    }

    public int getCantidadPracticantes() {
        return miembrosPracticantes.size();
    }

    public void activar() {
        this.activa = true;
    }

    public void desactivar() {
        this.activa = false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    public List<Miembro> getMiembrosPracticantes() { return new ArrayList<>(miembrosPracticantes); }
    public void setMiembrosPracticantes(List<Miembro> miembrosPracticantes) { 
        this.miembrosPracticantes = miembrosPracticantes != null ? miembrosPracticantes : new ArrayList<>(); 
    }

    @Override
    public String toString() {
        return String.format("Rutina{id=%d, nombre='%s', nivel='%s', activa=%s, practicantes=%d}", 
                            id, nombre, nivel, activa, miembrosPracticantes.size());
    }
}
