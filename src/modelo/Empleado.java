package modelo;

import java.io.Serializable;

public class Empleado implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nombre;
    private int edad;
    private Cargo cargo;

    public Empleado(int id, String nombre, int edad, Cargo cargo) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.cargo = cargo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public Cargo getCargo() { return cargo; }

    @Override
    public String toString() {
        return "ID: " + id + " | " + nombre + " - " + edad + " años - " + cargo;
    }
}
