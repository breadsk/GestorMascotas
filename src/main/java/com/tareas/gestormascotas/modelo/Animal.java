package com.tareas.gestormascotas.modelo;

/**
 * Interface para hacer un contrato de metodos
 */
public interface Animal {
    void hacerSonido();
    void mover();
    int getEdad();
    String getNombre();
}
