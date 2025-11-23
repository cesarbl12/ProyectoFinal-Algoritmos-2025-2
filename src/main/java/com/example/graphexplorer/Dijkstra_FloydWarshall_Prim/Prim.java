package com.example.graphexplorer.Dijkstra_FloydWarshall_Prim;

import java.util.ArrayList;
import java.util.Arrays;

public class Prim {
    // Rutas almacenadas como String
    private ArrayList<String> minRoutes;

    public Prim(){
        minRoutes = new ArrayList<>();
    }

    // Convertir matriz dirigida a no dirigida
    public double[][] convertMatrix(double ogMatrix[][]) {
        int n = ogMatrix.length;
        double newMatrix[][] = new double[n][n];

        // Inicializar matriz no dirigia en 0's
        for(int i = 0; i < n; i++){
            Arrays.fill(newMatrix[i], 0.0);
        }

        // Recorrer matriz original
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(ogMatrix[i][j] != 0.0 || ogMatrix[j][i] != 0.0){
                    // Suma de ambos lados para hacerla no dirigida
                    newMatrix[i][j] = newMatrix[j][i] = ogMatrix[i][j] + ogMatrix[j][i];
                }
            }
        }

        return newMatrix;
    }

    // Algoritmo de Prim (retorna el costo total del MST)
    public double primMST(double graph[][]){
        int n = graph.length;
        double key[] = new double[n]; // Valores clave para elegir la mínima arista
        boolean mstSet[] = new boolean[n]; // True si el vértice está incluido en MST
        int parent[] = new int[n]; // Almacenar el MST

        // Inicializar claves como infinitas
        for(int i = 0; i < n; i++){
            key[i] = Double.MAX_VALUE;
            mstSet[i] = false;
        }

        key[0] = 0; // Empezar desde el primer nodo
        parent[0] = -1; // Primer nodo es la raíz del MST

        // El MST tendrá n-1 aristas
        for(int count = 0; count < n - 1; count++){
            int u = minIndex(key, mstSet);
            mstSet[u] = true;

            // Actualizar valores clave y padres de los vértices adyacentes
            for(int v = 0; v < n; v++){
                if(graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]){
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
            }
        }

        // Calcular el costo total del MST (y sus rutas)
        double totalCost = 0;
        for(int i = 1; i < n; i++){
            String route = parent[i] + " - " + i + " : " + graph[i][parent[i]];
            minRoutes.add(route);

            totalCost += graph[i][parent[i]];
        }

        return totalCost;
    }

    // Encontrar el índice del nodo con la clave mínima que no está incluido en el MST
    private int minIndex(double[] key, boolean[] mstSet) {
        int minIndex = -1;
        double min = Double.MAX_VALUE;

        for(int v = 0; v < key.length; v++){
            if(!mstSet[v] && key[v] < min){
                min = key[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    // Recuperar rtas
    public ArrayList<String> getMinRoutes(){
        return minRoutes;
    }
}