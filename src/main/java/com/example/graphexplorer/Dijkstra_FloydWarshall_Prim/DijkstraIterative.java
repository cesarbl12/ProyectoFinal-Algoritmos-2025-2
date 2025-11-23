package com.example.graphexplorer.Dijkstra_FloydWarshall_Prim;

import java.util.ArrayList;
import java.util.Arrays;

public class DijkstraIterative {
    // Dato de tipo infinito
    private double infinite;

    // ArrayList de textos de rutas
    private ArrayList<String> minDistancesRoutes;

    // Inicializar objeto
    public DijkstraIterative(){
        infinite = Double.POSITIVE_INFINITY;
        minDistancesRoutes = new ArrayList<>();
    }

    // Algoritmo de Dijkstra iterativo
    public double[] dijkstra(double[][] graph, int start){
        int n = graph.length;

        double[] distances = new double[n];
        boolean[] visited = new boolean[n];

        // Para reconstruccion de rutas
        int[] parent = new int[n];

        Arrays.fill(distances, infinite);
        Arrays.fill(parent, -1);

        distances[start] = 0.0;

        // Repetir n - 1 veces
        for(int count = 0; count < n - 1; count++){
            // Seleccionar nodo con la menor distancia no visitado
            int u = minDistNode(distances, visited);
            if (u == -1) break; // No hay nodos alcanzables

            visited[u] = true;

            // Relajar las distancias de sus vecinos
            for(int v = 0; v < n; v++){
                if (!visited[v] && graph[u][v] != 0.0 && distances[u] != infinite && distances[u] + graph[u][v] < distances[v]){
                    distances[v] = distances[u] + graph[u][v];
                    parent[v] = u; // Registrar nodo previo
                }
            }
        }

        // Guardar rutas reconstruidas
        for(int i = 0; i < n; i++){
            String path = "→ " + i + ": " + distances[i] + "  | Ruta: " + rebuildRoute(i, parent);
            minDistancesRoutes.add(path);
        }

        return distances;
    }

    // Obtener distancia minima
    private int minDistNode(double[] distances, boolean[] visited) {
        double min = infinite;
        int index = -1;

        for(int i = 0; i < distances.length; i++){
            if(!visited[i] && distances[i] <= min){
                min = distances[i];
                index = i;
            }
        }
        return index;
    }

    // Reconstruir ruta con recursividad
    private String rebuildRoute(int destiny, int[] parent) {
        //Nodo origen
        if(parent[destiny] == -1) {
            return String.valueOf(destiny);
        }

        StringBuilder sb = new StringBuilder();
        rebuildRecursive(destiny, parent, sb);
        return sb.toString();
    }

    // Reconstruir ruta recursivamente
    private void rebuildRecursive(int node, int[] parent, StringBuilder sb) {
        if(parent[node] == -1){
            sb.append(node);
            return;
        }
        rebuildRecursive(parent[node], parent, sb);
        sb.append(" -> ").append(node);
    }

    // Devolver ArrayList de rutas
    public ArrayList<String> getMinDistancesRoutes(){
        return minDistancesRoutes;
    }
}