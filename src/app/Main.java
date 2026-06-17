package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String option;

        showOptions();
        while (true) {
            System.out.print("Seleccione una opción > ");
            option = scanner.nextLine();

            boolean invalidInput = !option.matches("^(?:[0-4]|/b)$");
            if (invalidInput) {
                System.out.println("Opción inválida. Intente de nuevo.");
                continue;
            }

            switch (Integer.valueOf(option)) {
                case 1 -> System.out.println("Opcion 1: Crear cliente (proximamente)");
                case 2 -> System.out.println("Opcion 2: Ver cartelera (proximamente)");
                case 3 -> System.out.println("Opcion 3: Comprar entrada (proximamente)");
                case 4 -> System.out.println("Opcion 4: Ver entradas del cliente (proximamente)");
                case 0 -> showOptions();
                default -> System.out.println("Opcion invalida. Intente de nuevo.");
            }
        }
    }

    private static void showOptions() {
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
