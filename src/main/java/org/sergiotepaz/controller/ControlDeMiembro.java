package org.sergiotepaz.controller;
import java.util.ArrayList;
import java.util.List;
import org.sergiotepaz.model.Miembro;

/**
 * Controlador para operaciones CRUD de Miembro
 * @author Sergio Tepaz
 * @version 24
 */
public class ControlDeMiembro {
    private List<Miembro> listaDeMiembros;
    private static ControlDeMiembro instancia;
    private int contadorId;

    private ControlDeMiembro() {
        this.listaDeMiembros = new ArrayList<>();
        this.contadorId = 1;
    }

    /**
     * Singleton para obtener la instancia única
     * @return instancia única del controlador
     */
    public static ControlDeMiembro getInstancia() {
        if (instancia == null) {
            instancia = new ControlDeMiembro();
        }
        return instancia;
    }

    /**
     * Crea un nuevo miembro
     * @param nombre nombre del miembro
     * @param edad edad del miembro
     * @param tipoMembresia tipo de membresía
     * @return el miembro creado
     */
    public Miembro crearMiembro(String nombre, int edad, String tipoMembresia) {
        Miembro miembro = new Miembro(contadorId++, nombre, edad, tipoMembresia);
        listaDeMiembros.add(miembro);
        return miembro;
    }

    public void agregarMiembro(Miembro miembro) {
        if (miembro != null) {
            listaDeMiembros.add(miembro);
        }
    }

    public List<Miembro> getListaDeMiembros() {
        return new ArrayList<>(listaDeMiembros);
    }

    public void eliminarMiembro(Miembro miembro) {
        listaDeMiembros.remove(miembro);
    }

    public void eliminarMiembro(int posicion) {
        if (posicion >= 0 && posicion < listaDeMiembros.size()) {
            listaDeMiembros.remove(posicion);
        }
    }

    public Miembro buscarMiembro(int id) {
        return listaDeMiembros.stream()
                .filter(miembro -> miembro.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void actualizarMiembro(Miembro miembroAntiguo, Miembro miembroActualizado) {
        int index = listaDeMiembros.indexOf(miembroAntiguo);
        if (index != -1) {
            listaDeMiembros.set(index, miembroActualizado);
        }
    }

    public int cantidadDeElementos() {
        return listaDeMiembros.size();
    }
}