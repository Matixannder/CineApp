package model;

public class Funcion {
    private Pelicula pelicula;
    private String horario;
    private int capacidad;
    private int vendidas;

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

    public boolean venderAsiento() {
        if (getAsientosDisponibles() <= 0) return false;
        vendidas++;
        return true;
    }
}
