package service;

import model.Cliente;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CineService {
    private List<Cliente> clientes;
    private Scanner scanner;

    public CineService(Scanner scanner) {
        this.clientes = new ArrayList<>();
        this.scanner = scanner;
    }

    public void iniciar() {
        String option;

        mostrarMenu();
        while (true) {
            System.out.print("Seleccione una opción > ");
            option = scanner.nextLine();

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
    }

    private void crearCliente() {
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = scanner.nextLine();
        clientes.add(new Cliente(nombre));
        System.out.println("Cliente '" + nombre + "' creado exitosamente.");
    }

    private void verCartelera() {
        System.out.println("(Proximamente)");
    }

    private void comprarEntrada() {
        System.out.println("(Proximamente)");
    }

    private void verEntradasCliente() {
        System.out.println("(Proximamente)");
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
