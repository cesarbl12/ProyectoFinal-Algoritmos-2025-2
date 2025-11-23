package com.example.graphexplorer.Dijkstra_FloydWarshall;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Parte 1 - Proyecto");

        //Ruta a archivo CSV
        String filePath = "src/main/resources/com/example/graphexplorer/rutas.csv";

        // Obtener matriz de adyaciencia
        double graph[][] = GraphLoader.parse(filePath).getGraph();

        // Procesos con algoritmo de Dijkstra
        DijkstraIterative dijkstraI = new DijkstraIterative();
        double w[] = dijkstraI.dijkstra(graph, 0);

        // Arreglo con las distancias minimas
        for (int i = 0; i < w.length; i++) {
            System.out.print(w[i] + ", ");
        }

        System.out.println("\n");

        // Arreglo con las rutas mas cortas reconstruidas
        ArrayList<String> distances = dijkstraI.getMinDistancesRoutes();
        System.out.println("Rutas mas cortas");
        for (int i = 0; i < distances.size(); i++) {
            System.out.println(distances.get(i) + " ");
        }

        // Matriz de distancias minimas
        FloydWarshall fw = new FloydWarshall();
        double minimum[][] = fw.floydWarshall(graph);

        System.out.println("\n");

        for (int i = 0; i < minimum.length; i++) {
            for (int j = 0; j < minimum[0].length; j++) {
                System.out.print(minimum[i][j] + " ");
            }
            System.out.println();
        }
    }
}