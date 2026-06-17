package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("""
                === SISTEMA DE CINE ===
                1) Crear cliente
                2) Ver cartelera
                3) Comprar entrada
                4) Ver entradas del cliente
                0) Salir
                Seleccione una opcion: """
            );

            try {
                opcion = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un numero entero.");
                scanner.next();
                continue;
            } finally {
                scanner.nextLine();
            }


            switch (opcion) {
                case 1 -> System.out.println("Opcion 1: Crear cliente (proximamente)");
                case 2 -> System.out.println("Opcion 2: Ver cartelera (proximamente)");
                case 3 -> System.out.println("Opcion 3: Comprar entrada (proximamente)");
                case 4 -> System.out.println("Opcion 4: Ver entradas del cliente (proximamente)");
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opcion invalida. Intente de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
