package model;

import java.util.HashSet;
import java.util.Set;

public class Funcion {
    private Pelicula pelicula;
    private String horario;
    private int capacidad;
    private int vendidas;
    private Set<Integer> asientosUsados = new HashSet<>();

    public Funcion(Pelicula pelicula, String horario, int capacidad) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidad = capacidad;
        this.vendidas = 0;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getAsientosDisponibles() {
        return capacidad - vendidas;
    }

    public boolean venderAsiento(int numeroDeAsiento) {
        if (getAsientosDisponibles() <= 0) {
            return false;
        }

        if (this.asientosUsados.contains(numeroDeAsiento)) {
            System.out.println("Asiento seleccionado ya esta en uso, por favor seleccione otro");
            return false;
        }
        this.vendidas++;
        this.asientosUsados.add(numeroDeAsiento);
        return true;
    }
}
