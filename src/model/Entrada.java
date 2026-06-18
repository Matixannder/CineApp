package model;

public class Entrada {
    private Cliente cliente;
    private Funcion funcion;
    private int asiento;

    public Entrada(Cliente cliente, Funcion funcion, int asiento) {
        this.cliente = cliente;
        this.funcion = funcion;
        this.asiento = asiento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public int getAsiento() {
        return asiento;
    }

    @Override
    public String toString() {
        return String.format("Entrada de %s | %s - %s | Asiento %d",
            cliente.getNombre(), funcion.getPelicula().getTitulo(),
            funcion.getHorario(), asiento);
    }
}
