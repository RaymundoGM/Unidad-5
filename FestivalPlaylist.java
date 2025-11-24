package com.mycompany.proyecto1_unidad_5;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class FestivalPlaylist {

   
    private List<String> nombres;
    private List<String> artistas;
    private List<Float> duraciones;
    private List<Integer> popularidades; 
    private Scanner scanner;

    public FestivalPlaylist() {
        this.nombres = new ArrayList<>();
        this.artistas = new ArrayList<>();
        this.duraciones = new ArrayList<>();
        this.popularidades = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    public void run() {
        int opcion;
        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 
                switch (opcion) {
                    case 1:
                        agregarCanciones();
                        break;
                    case 2:
                        generarReportes();
                        break;
                    case 3:
                        filtrarCanciones();
                        break;
                    case 4:
                        playlistRecomendada();
                        break;
                    case 5:
                        System.out.println("Fin del Programa");
                        break;
                    default:
                        System.out.println("Opcion invalida intente de nuevo");
                }
            } catch (InputMismatchException e) {
                System.out.println("Opcion invalida intente de nuevo");
                scanner.nextLine(); 
                opcion = 0; 
            }
        } while (opcion != 5);
        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("\n--- GESTOR DE PLAYLIST DEL FESTIVAL  ---");
        System.out.println("1. Agregar cancion");
        System.out.println("2. Ver reporte");
        System.out.println("3. Buscar cancion");
        System.out.println("4. Generar playlist recomendada");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private void agregarCanciones() {
        System.out.print("\n Cuantas canciones quieres agregar? ");
        int numCanciones = 0;
        try {
            numCanciones = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Opcion invalida debe de ser un numero entero");
            scanner.nextLine(); 
            return;
        }

        for (int i = 0; i < numCanciones; i++) {
            System.out.println("\n--- Cancion #" + (nombres.size() + 1) + " ---");
            
            System.out.print("Nombre de la cancion: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Artista: ");
            String artista = scanner.nextLine();
            
            float duracion = 0;
            boolean duracionValida = false;
            while (!duracionValida) {
                System.out.print("Duracion de la cancion: ");
                try {
                    duracion = Float.parseFloat(scanner.nextLine().replace(',', '.'));
                    if (duracion <= 0) {
                        System.out.println("La duracion que ingresaste no es valida");
                    } else {
                        duracionValida = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("La duracion que ingresaste no es valida");
                }
            }

            int popularidad = 0;
            boolean popValida = false;
            while (!popValida) {
                System.out.print("Popularidad (1-100): ");
                try {
                    popularidad = Integer.parseInt(scanner.nextLine());
                    if (popularidad < 1 || popularidad > 100) {
                        System.out.println("La popularidad que ingresastes debe estar entre 1 y 100");
                    } else {
                        popValida = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("La popularidad que ingresaste debe de ser un numero entero");
                }
            }


            nombres.add(nombre);
            artistas.add(artista);
            duraciones.add(duracion);
            popularidades.add(popularidad);
            System.out.println("Cancion '" + nombre + "' agregada");
        }
    }

    private void generarReportes() {
        if (nombres.isEmpty()) {
            System.out.println("No hay canciones registradas");
            return;
        }

        System.out.println("\n--- Reporte de Playlisy ---");
        
    
        int totalCanciones = nombres.size();
        System.out.println("Total de canciones: " + totalCanciones);
        

        float duracionTotal = 0;
        for (float duracion : duraciones) {
            duracionTotal += duracion;
        }
        System.out.printf("Duracion total: %.2f minutos\n", duracionTotal);

        double sumaPopularidades = 0;
        for (int pop : popularidades) {
            sumaPopularidades += pop;
        }
        double promedioPopularidad = sumaPopularidades / totalCanciones;
        System.out.printf("Promedio de popularidad: %.2f \n", promedioPopularidad);

        int maxPop = -1;
        int minPop = 101;
        int indexMax = -1;
        int indexMin = -1;

        for (int i = 0; i < totalCanciones; i++) {
            int pop = popularidades.get(i);
            if (pop > maxPop) {
                maxPop = pop;
                indexMax = i;
            }
            if (pop < minPop) {
                minPop = pop;
                indexMin = i;
            }
        }
        
        if (indexMax != -1) {
            System.out.println("Cancion mas popular (Pop: " + maxPop + "): " + 
                               nombres.get(indexMax) + " de " + artistas.get(indexMax));
        }
        if (indexMin != -1) {
            System.out.println("Cancion menos popular (Pop: " + minPop + "): " + 
                               nombres.get(indexMin) + " de " + artistas.get(indexMin));
        }
    }
    private void filtrarCanciones() {
        if (nombres.isEmpty()) {
            System.out.println("No hay canciones registradas");
            return;
        }
        
        System.out.println("\n--- Buscar Canciones ---");
        System.out.println("1. Buscar por artista");
        System.out.println("2. Buscar por rango de popularidad");
        System.out.print("Seleccione una opcion: ");
        
        int opcionFiltro;
        try {
            opcionFiltro = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Dato invalido");
            scanner.nextLine();
            return;
        }

        switch (opcionFiltro) {
            case 1:
                buscarPorArtista();
                break;
            case 2:
                buscarPorRangoPopularidad();
                break;
            default:
                System.out.println("Dato no valido");
        }
    }

    private void buscarPorArtista() {
        System.out.print("Ingrese el nombre del artista a buscar: ");
        String artistaBusqueda = scanner.nextLine().trim();
        List<Integer> indicesEncontrados = new ArrayList<>();

        for (int i = 0; i < artistas.size(); i++) {
            if (artistas.get(i).equalsIgnoreCase(artistaBusqueda)) {
                indicesEncontrados.add(i);
            }
        }

        mostrarResultadosFiltro(indicesEncontrados, "Artista: " + artistaBusqueda);
    }

    private void buscarPorRangoPopularidad() {
        System.out.print("Ingrese la popularidad Minima (1-100): ");
        int minPop = -1;
        try {
            minPop = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Dato no valido");
            scanner.nextLine();
            return;
        }
        
        System.out.print("Ingrese la popularidad Maxima (1-100): ");
        int maxPop = -1;
        try {
            maxPop = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Dato no valido");
            scanner.nextLine();
            return;
        }

        if (minPop < 1 || maxPop > 100 || minPop > maxPop) {
            System.out.println("Rango de popularidad");
            return;
        }
        
        List<Integer> indicesEncontrados = new ArrayList<>();
        for (int i = 0; i < popularidades.size(); i++) {
            int pop = popularidades.get(i);
            if (pop >= minPop && pop <= maxPop) {
                indicesEncontrados.add(i);
            }
        }

        mostrarResultadosFiltro(indicesEncontrados, "Rango de Popularidad: " + minPop + "-" + maxPop );
    }
    
    private void mostrarResultadosFiltro(List<Integer> indices, String criterio) {
        System.out.println("\n--- Resultados de busqueda por " + criterio + " ---");
        if (indices.isEmpty()) {
            System.out.println("No se encontraron canciones que coincidan");
            return;
        }
        
        for (int index : indices) {
            System.out.printf("**%s** | Artista: %s | Duracion: %.2f min | Pop: %d\n",
                    nombres.get(index), 
                    artistas.get(index), 
                    duraciones.get(index), 
                    popularidades.get(index));
        }
        System.out.println("Total de resultados: " + indices.size());
    }
    private void playlistRecomendada() {
        if (nombres.isEmpty()) {
            System.out.println("No hay canciones registradas");
            return;
        }

        double sumaPopularidades = 0;
        for (int pop : popularidades) {
            sumaPopularidades += pop;
        }
        double promedioPopularidad = sumaPopularidades / nombres.size();
        
        System.out.println("\n---  Playlist Recomendada  ---");
        System.out.printf("El promedio de popularidad actual es: %.2f \n", promedioPopularidad);
        System.out.println("Incluyendo solo canciones con popularidad superior a este promedio.");
        
        List<Integer> indicesRecomendados = new ArrayList<>();
        for (int i = 0; i < popularidades.size(); i++) {
            if (popularidades.get(i) > promedioPopularidad) {
                indicesRecomendados.add(i);
            }
        }

        if (indicesRecomendados.isEmpty()) {
            System.out.println("No se encontraron canciones con popularidad superior al promedio");
            return;
        }
        
        System.out.println("\nCanciones recomendadas:");
        for (int index : indicesRecomendados) {
            System.out.printf("**%s** | Artista: %s , Popularidad: %d\n",
                    nombres.get(index), 
                    artistas.get(index), 
                    popularidades.get(index));
        }
        System.out.println("Total de canciones en la recomendacion: " + indicesRecomendados.size());
    }

    public static void main(String[] args) {
        FestivalPlaylist programa = new FestivalPlaylist();
        programa.run();
    }
}
