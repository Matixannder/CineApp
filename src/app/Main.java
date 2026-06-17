package app;

import java.util.Scanner;
import service.CineService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CineService service = new CineService(scanner);
        service.iniciar();
        scanner.close();
    }
}
