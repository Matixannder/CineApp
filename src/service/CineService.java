package service;

import model.Cliente;
import model.Entrada;
import model.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class CineService {
    private List<Cliente> clientes;
    private Scanner scanner;
    private List<Pelicula> peliculasDisponibles;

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
        System.out.println("(Proximamente)");
    }

    private void comprarEntrada() {
        System.out.println("(Proximamente)");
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
