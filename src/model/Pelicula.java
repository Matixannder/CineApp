package model;

public class Pelicula {
    private String titulo;
    private int duracionEnMinutos;

    public Pelicula(String titulo, int duracion) {
        this.titulo = titulo;
        this.duracionEnMinutos = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }
}
