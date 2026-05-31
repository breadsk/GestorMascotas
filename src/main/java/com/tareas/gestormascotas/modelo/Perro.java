package com.tareas.gestormascotas.modelo;

public class Perro extends AnimalBase{

    private String raza;

    public Perro(String nombre,int edad,String raza){
        super(nombre,edad);
        this.raza = raza;
    }

    public String getRaza(){
        return this.raza;
    }

    public void setRaza(String raza){
        this.raza = raza;
    }

    @Override
    public void hacerSonido(){
        System.out.println(nombre+" dice: Guau guau!");
    }

    @Override
    public void mover(){
        System.out.println(nombre+ " está corriendo feliz");
    }

    public void moverCola(){
        System.out.println(nombre+ " está moviendo la cola");
    }

    @Override
    public String toString(){
        return String.format("Perro{nombre='%s', edad=%d, raza='%s'}", getNombre(), getEdad(), getRaza());
    }

}
