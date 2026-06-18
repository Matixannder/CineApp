package service;

import model.Cliente;
import model.Entrada;
import model.Funcion;
import model.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class CineService {
    private List<Cliente> clientes;
    private Scanner scanner;
    private List<Pelicula> peliculasDisponibles;
    private List<Funcion> funciones;

    public CineService(Scanner scanner) {
        this.clientes = new ArrayList<>();
        this.scanner = scanner;
        this.peliculasDisponibles = List.of(
            new Pelicula("The Dark Knight", 152),
            new Pelicula("Fight Club", 139),
            new Pelicula("Kung Fu Panda", 92),
            new Pelicula("Inception", 148),
            new Pelicula("The Matrix", 136),
            new Pelicula("Interstellar", 169),
            new Pelicula("Pulp Fiction", 154),
            new Pelicula("Forrest Gump", 142),
            new Pelicula("The Shawshank Redemption", 142),
            new Pelicula("Parasite", 132),
            new Pelicula("Spirited Away", 125)
        );
        this.funciones = List.of(
            new Funcion(peliculasDisponibles.get(0), "14:30", 50),
            new Funcion(peliculasDisponibles.get(0), "19:00", 50),
            new Funcion(peliculasDisponibles.get(1), "16:00", 40),
            new Funcion(peliculasDisponibles.get(2), "15:00", 60),
            new Funcion(peliculasDisponibles.get(3), "20:00", 45),
            new Funcion(peliculasDisponibles.get(4), "18:30", 50),
            new Funcion(peliculasDisponibles.get(5), "21:00", 40),
            new Funcion(peliculasDisponibles.get(6), "17:00", 50),
            new Funcion(peliculasDisponibles.get(7), "14:00", 55),
            new Funcion(peliculasDisponibles.get(8), "22:00", 35),
            new Funcion(peliculasDisponibles.get(9), "19:30", 50),
            new Funcion(peliculasDisponibles.get(10), "16:30", 45)
        );
    }


    public void iniciar() {
        String option;

        mostrarMenu();
        while (true) {
            System.out.print("Seleccione una opción > ");
            option = this.scanner.nextLine();

            if (option.equals("/b")) {
                System.out.println("Saliendo...");
                break;
            }

            if (!option.matches("^[0-4]$")) {
                System.out.println("Opción inválida. Intente de nuevo.");
                continue;
            }

            switch (Integer.valueOf(option)) {
                case 1 -> crearCliente();
                case 2 -> verCartelera();
                case 3 -> comprarEntrada();
                case 4 -> verEntradasCliente();
                case 0 -> mostrarMenu();
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
        this.scanner.close();
    }

    private void crearCliente() {
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = this.scanner.nextLine();
        this.clientes.add(new Cliente(nombre));
        System.out.println("Cliente '" + nombre + "' creado exitosamente.");
    }

    private void verCartelera() {
        System.out.println("--- Cartelera ---");
        for (Funcion f : this.funciones) {
            System.out.printf("%s - %s (%d min) | Asientos: %d/%d\n",
                f.getPelicula().getTitulo(),
                f.getHorario(),
                f.getPelicula().getDuracionEnMinutos(),
                f.getAsientosDisponibles(),
                f.getCapacidad());
        }
    }

    private void comprarEntrada() {
        Cliente cliente = seleccionarCliente();
        if (cliente == null) return;

        Funcion funcion = seleccionarFuncion();
        if (funcion == null) return;

        if (funcion.getAsientosDisponibles() <= 0) {
            System.out.println("No hay asientos disponibles para esta función.");
            return;
        }

        System.out.print("Ingrese número de asiento (1-" + funcion.getCapacidad() + "): ");
        String input = this.scanner.nextLine();

        int asiento;
        try {
            asiento = Integer.parseInt(input);
            if (asiento < 1 || asiento > funcion.getCapacidad()) {
                System.out.println("Número de asiento inválido.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Número de asiento inválido.");
            return;
        }

        if (!funcion.venderAsiento(asiento)) {
            return;
        }

        Entrada entrada = new Entrada(cliente, funcion, asiento);
        cliente.addEntrada(entrada);
        System.out.println("Entrada comprada exitosamente: " + entrada);
    }

    private Funcion seleccionarFuncion() {
        System.out.println("--- Funciones disponibles ---");
        for (int i = 0; i < this.funciones.size(); i++) {
            Funcion f = this.funciones.get(i);
            System.out.printf("%d) %s - %s (%d asientos disponibles)\n",
                i + 1, f.getPelicula().getTitulo(), f.getHorario(), f.getAsientosDisponibles());
        }
        System.out.print("Seleccione función (o /b para volver): ");
        String input = this.scanner.nextLine();

        if (input.equals("/b")) return null;

        try {
            int index = Integer.parseInt(input) - 1;
            if (index >= 0 && index < this.funciones.size()) {
                return this.funciones.get(index);
            }
        } catch (NumberFormatException ignored) {}

        System.out.println("Función no encontrada.");
        return null;
    }

    private Cliente seleccionarCliente() {
        if (this.clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return null;
        }

        System.out.println("--- Clientes registrados ---");
        for (int i = 0; i < this.clientes.size(); i++) {
            System.out.printf("%d) %s\n", i + 1, this.clientes.get(i).getNombre());
        }
        System.out.print("Ingrese nombre o número del cliente: ");
        String input = this.scanner.nextLine();

        input = input.matches("\\d+") ? input : "";
        Predicate<Integer> isValidOptionNumber = (number) -> number < this.clientes.size() && number > -1;

        if (!input.isEmpty() && isValidOptionNumber.test(Integer.valueOf(input) - 1)) {
            return this.clientes.get(Integer.valueOf(input) - 1);
        }

        for (Cliente c : this.clientes) {
            if (c.getNombre().equalsIgnoreCase(input)) {
                return c;
            }
        }

        System.out.println("Cliente no encontrado.");
        return null;
    }

    private void verEntradasCliente() {
        Cliente cliente = seleccionarCliente();
        if (cliente == null) {
            return;
        }

        if (cliente.getEntradas().isEmpty()) {
            System.out.println("El cliente '" + cliente.getNombre() + "' no tiene entradas.");
            return;
        }

        System.out.println("--- Entradas de " + cliente.getNombre() + " ---");
        for (Entrada e : cliente.getEntradas()) {
            System.out.println(e);
        }
    }

    private void mostrarMenu() {
        System.out.print("""
            === SISTEMA DE CINE ===
            1) Crear cliente
            2) Ver cartelera
            3) Comprar entrada
            4) Ver entradas del cliente
            0) Mostrar el abanico de opciones otra vez
            (Presione 'Ctrl + C' para salir)
            """
        );
    }
}
