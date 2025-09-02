package org.sergiotepaz.model;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de la clase Entrenador
 * @author Sergio Tepaz
 * @version 24
 */
public class Entrenador {
    private int id;
    private String nombre;
    private String especialidad;
    private List<Miembro> clientesAsignados;

    // Constructores
    public Entrenador() {
        this.clientesAsignados = new ArrayList<>();
    }

    public Entrenador(int id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.clientesAsignados = new ArrayList<>();
    }

    // Métodos de negocio
    public void asignarCliente(Miembro miembro) {
        if (miembro != null && !clientesAsignados.contains(miembro)) {
            clientesAsignados.add(miembro);
        }
    }

    public void removerCliente(Miembro miembro) {
        if (miembro != null) {
            clientesAsignados.remove(miembro);
        }
    }

    public int getCantidadClientes() {
        return clientesAsignados.size();
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public List<Miembro> getClientesAsignados() { return new ArrayList<>(clientesAsignados); }
    public void setClientesAsignados(List<Miembro> clientesAsignados) { 
        this.clientesAsignados = clientesAsignados != null ? clientesAsignados : new ArrayList<>(); 
    }

    @Override
    public String toString() {
        return String.format("Entrenador{id=%d, nombre='%s', especialidad='%s', clientes=%d}", 
                            id, nombre, especialidad, clientesAsignados.size());
    }
}