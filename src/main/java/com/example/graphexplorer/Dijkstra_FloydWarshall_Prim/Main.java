package com.example.graphexplorer.Dijkstra_FloydWarshall_Prim;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Parte 1 - Dijkstra y Floyd Warshall");

        //Ruta a archivo CSV
        String filePath = "src/main/resources/com/example/graphexplorer/rutas.csv";

        // Obtener matriz de adyaciencia
        double graphA[][] = GraphLoader.parse(filePath).getGraph();

        // Procesos con algoritmo de Dijkstra
        DijkstraIterative dijkstraI = new DijkstraIterative();
        double w[] = dijkstraI.dijkstra(graphA, 0);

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
        double graphB[][] = GraphLoader.parse(filePath).getGraph();
        FloydWarshall fw = new FloydWarshall();
        double minimum[][] = fw.floydWarshall(graphB);

        System.out.println("\n");
        for (int i = 0; i < minimum.length; i++) {
            for (int j = 0; j < minimum[0].length; j++) {
                System.out.print(minimum[i][j] + " ");
            }
            System.out.println();
        }

        // Punto 2 - Algoritmo de Prim
        System.out.println("\nParte 2 - Arbol de expansion minima (Algoritmo de Prim)");
        double graphC[][] = GraphLoader.parse(filePath).getGraph();
        Prim prim = new Prim();

        // Obtener grafo no dirigido ponderado
        double graphCND[][] = prim.convertMatrix(graphC);

        //Obtener ruta mas corta que conecta a todos
        double minCostRute = prim.primMST(graphCND);
        System.out.println("-) Ruta de costo minimo: " + minCostRute);

        ArrayList<String> routes = prim.getMinRoutes();
        for(int i = 0; i < routes.size(); i++){
            System.out.println(routes.get(i));
        }
    }
}