package app;

import modelo.FormatoFechaIncorrectoException;
import crud.GestorReservas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorReservas gestor = new GestorReservas();
        gestor.cargar();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt(sc, "Elige una opción: ");
            switch (opcion) {
                case 1 -> {
                    try {
                        System.out.print("Código: ");
                        String codigo = sc.nextLine();
                        System.out.print("Nombre cliente: ");
                        String nombre = sc.nextLine();
                        int hab = leerInt(sc, "Número de habitación: ");
                        System.out.print("Fecha entrada (dd/mm/aaaa): ");
                        String entrada = sc.nextLine();
                        System.out.print("Fecha salida (dd/mm/aaaa): ");
                        String salida = sc.nextLine();
                        gestor.anadirReserva(codigo, nombre, hab, entrada, salida);
                    } catch (FormatoFechaIncorrectoException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 2 -> {
                    System.out.print("Código a buscar: ");
                    String cod = sc.nextLine();
                    gestor.buscar(cod);
                }
                case 3 -> gestor.listar();
                case 4 -> {
                    System.out.print("Código a modificar: ");
                    String cod = sc.nextLine();
                    System.out.print("Nueva fecha de entrada (dd/mm/aaaa): ");
                    String entrada = sc.nextLine();
                    System.out.print("Nueva fecha de salida (dd/mm/aaaa): ");
                    String salida = sc.nextLine();
                    try {
                        gestor.modificar(cod, entrada, salida);
                    } catch (FormatoFechaIncorrectoException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 5 -> {
                    System.out.print("Código a eliminar: ");
                    String cod = sc.nextLine();
                    gestor.eliminar(cod);
                }
                case 6 -> gestor.guardar();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n==== MENÚ HOTEL ====");
        System.out.println("1. Añadir reserva");
        System.out.println("2. Buscar reserva");
        System.out.println("3. Listar reservas");
        System.out.println("4. Modificar reserva");
        System.out.println("5. Eliminar reserva");
        System.out.println("6. Guardar");
        System.out.println("0. Salir");
    }

    private static int leerInt(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int n = Integer.parseInt(sc.nextLine());
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
            }
        }
    }
}
