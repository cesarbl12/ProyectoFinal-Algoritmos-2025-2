package com.example.graphexplorer.Dijkstra_FloydWarshall_Prim;

import java.util.ArrayList;

public class FloydWarshall {
    // Dato de tipo infinito
    private double infinite;

    // ArrayList de textos de rutas
    private ArrayList<String> mindistancesancesRoutes;

    // Inicializar objeto
    public FloydWarshall(){
        infinite = Double.POSITIVE_INFINITY;
        mindistancesancesRoutes = new ArrayList<>();
    }

    // Algoritmo de FLoyd - Warshall
    public double[][] floydWarshall(double[][] graph) {
        //Reemplazar 0's por ininite
        for(int i = 0; i < graph.length; i++){
            for(int j = 0; j < graph[0].length; j++){
                if (i != j && graph[i][j] == 0) {
                    graph[i][j] = infinite;
                }
            }
        }

        int n = graph.length;
        double[][] distances = new double[n][n];

        // Inicializar con valores de grafo
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                distances[i][j] = graph[i][j];
            }
        }

        // Algoritmo principal (Generacion de matriz de distancias)
        for(int k = 0; k < n; k++){
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    if(distances[i][k] != Double.POSITIVE_INFINITY && distances[k][j] != Double.POSITIVE_INFINITY && distances[i][k] + distances[k][j] < distances[i][j]){
                        distances[i][j] = distances[i][k] + distances[k][j];
                    }
                }
            }
        }

        return distances;
    }
}