package com.mycompany.proyecto2_unidad_5;
import java.util.InputMismatchException;
import java.util.Scanner;
public class GestorAsientosCine {
    private char[][] asientos;
    private int filas;
    private int columnas;
    private Scanner scanner;
    public GestorAsientosCine() {
        this.scanner = new Scanner(System.in);
    }
    private void inicializarSala() {
        System.out.println("--- Sala ---");

        this.filas = pedirDimension("Numero de filas (minimo 1): ");
        this.columnas = pedirDimension("Numero de columnas (minimo 1): ");

        this.asientos = new char[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                asientos[i][j] = 'L';
            }
        }
        System.out.println("La Ssala de cine cuenta con: " + filas + " filas y " + columnas + " columnas");
    }
    
    private int pedirDimension(String mensaje) {
        int dimension = 0;
        while (dimension <= 0) {
            try {
                System.out.print(mensaje);
                dimension = scanner.nextInt();
                if (dimension <= 0) {
                    System.out.println("️La dimension de la sala debe ser positiva");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un numero entero");
                scanner.nextLine();
            }
        }
        return dimension;
    }

   
    public void ejecutar() {
        inicializarSala();
        int opcion;

        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1:
                        mostrarSala();
                        break;
                    case 2:
                        reservarAsiento();
                        break;
                    case 3:
                        liberarAsiento();
                        break;
                    case 4:
                        mostrarEstadisticas();
                        break;
                    case 5:
                        System.out.println("Saliendo del sistema");
                        break;
                    default:
                        System.out.println("Intente de nuevo");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un numero del menu");
                scanner.nextLine(); 
                opcion = 0; 
            }
        } while (opcion != 5);
        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("--- ️ Menu del cine ️ ---");
        System.out.println("1. Mostrar sala");
        System.out.println("2. Reservar asiento");
        System.out.println("3. Liberar asiento");
        System.out.println("4. Contar asientos ocupados y libres");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private void mostrarSala() {
        System.out.println("\n---  Estado de la sala  ---");

        System.out.print("Fila\\Col ");
        for (int j = 0; j < columnas; j++) {
            System.out.printf("%2d ", j + 1); 
        }

        for (int i = 0; i < filas; i++) {
            System.out.printf(" %2d | ", i + 1);
            for (int j = 0; j < columnas; j++) {
                String colorCode = (asientos[i][j] == 'L') ? "\u001B[32m" : "\u001B[31m";
                System.out.print(colorCode + asientos[i][j] + "\u001B[0m" + "  "); 
            }
            System.out.println();
        }
    }

    private int[] pedirYValidarCoordenadas(String accion) {
        int fila = -1, columna = -1;
        
        try {
            System.out.print("Ingrese el numero de fila" + accion + " (1 a " + filas + "): ");
            fila = scanner.nextInt();
            System.out.print("Ingrese el numero de columna" + accion + " (1 a " + columnas + "): ");
            columna = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ingrese numeros enteros para la fila y la columna");
            scanner.nextLine(); 
            return null;
        }

        if (fila < 1 || fila > filas || columna < 1 || columna > columnas) {
            System.out.println("Asiento no existe debes de elejir una fila de entre 1 y " + filas + " y la columna  1 y " + columnas);
            return null;
        }


        return new int[]{fila - 1, columna - 1};
    }
    
    private void reservarAsiento() {
        System.out.println("\n--- Reservar Asiento ---");
        int[] coords = pedirYValidarCoordenadas("reservar");
        if (coords == null) return;
        
        int f = coords[0];
        int c = coords[1];

        if (asientos[f][c] == 'X') {
            System.out.println("El asiento de la Fila " + (f + 1) + " y columna " + (c + 1) + " ya esta ocupado (X)");
        } else {
            asientos[f][c] = 'X'; 
            System.out.println("El asiento de la fila " + (f + 1) + " y columna " + (c + 1) + " ahora esta ocupado (X)");
        }
    }

    private void liberarAsiento() {
        System.out.println("\n---  LIBERAR ASIENTO ---");
        int[] coords = pedirYValidarCoordenadas("liberar");
        if (coords == null) return;
        
        int f = coords[0];
        int c = coords[1];

        if (asientos[f][c] == 'L') {
            System.out.println("El asiento de la fila " + (f + 1) + " y columna " + (c + 1) + " ya esta libre (L)");
        } else {
            asientos[f][c] = 'L'; 
            System.out.println("El asiento de la fila " + (f + 1) + " y columna " + (c + 1) + " ahora esta libre (L).");
        }
    }

    private void mostrarEstadisticas() {
        int libres = 0;
        int ocupados = 0;
        int total = filas * columnas;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (asientos[i][j] == 'L') {
                    libres++;
                } else {
                    ocupados++;
                }
            }
        }
        
        System.out.println("\n--- Informacion de la sala  ---");
        System.out.println("Total de asientos: " + total );
        System.out.println("Asientos libres (L): " + libres );
        System.out.println("Asientos ocupados (X): " + ocupados );
    }

    public static void main(String[] args) {
        GestorAsientosCine programa = new GestorAsientosCine();
        programa.ejecutar();
    }
}









