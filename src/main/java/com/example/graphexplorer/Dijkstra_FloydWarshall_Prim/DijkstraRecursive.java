package com.example.graphexplorer.Dijkstra_FloydWarshall_Prim;

import java.util.ArrayList;
import java.util.Arrays;

public class DijkstraRecursive {
    // Dato de tipo infinito
    private double infinite;

    // ArrayList de textos de rutas
    private ArrayList<String> minDistancesRoutes;

    //Inicializar objeto
    public DijkstraRecursive(){
        infinite = Double.POSITIVE_INFINITY;
        minDistancesRoutes = new ArrayList<>();
    }

    // Iniciar Algoritmo de Dijkstra
    public double[] dijkstra(double[][] graph, int start) {
        int n = graph.length;

        double[] distances = new double[n];
        boolean[] visited = new boolean[n];

        // Para reconstruccion de rutas
        int[] parent = new int[n];

        Arrays.fill(distances, infinite);
        Arrays.fill(parent, -1);

        distances[start] = 0.0;

        dijkstraRecursive(graph, distances, visited, parent, n);

        // Guardar rutas reconstruidas
        for(int i = 0; i < n; i++){
            String path = "→ " + i + ": " + distances[i] + "| Ruta: " + rebuildRoute(i, parent);
            minDistancesRoutes.add(path);
        }

        return distances;
    }

    // Algoritmo de Dijkstra recursivo
    private void dijkstraRecursive(double[][] graph, double[] distances, boolean[] visited, int[] parent, int n) {
        int u = minDistNode(distances, visited, n);
        if (u == -1) return;

        visited[u] = true;

        for(int v = 0; v < n; v++){
            if(!visited[v] && graph[u][v] != 0.0 && distances[u] != infinite){
                double newDist = distances[u] + graph[u][v];
                if (newDist < distances[v]) {
                    distances[v] = newDist;
                    parent[v] = u; // Guardar nodo previo
                }
            }
        }

        dijkstraRecursive(graph, distances, visited, parent, n);
    }

    // Obtener distancias minimas
    private int minDistNode(double[] distances, boolean[] visited, int n) {
        double min = infinite;
        int index = -1;

        for(int i = 0; i < n; i++){
            if(!visited[i] && distances[i] < min){
                min = distances[i];
                index = i;
            }
        }
        return index;
    }

    // Reconstruir ruta desde nodo 0 hasta los destinos
    private String rebuildRoute(int destiny, int[] parent) {
        // Nodo origen
        if(parent[destiny] == -1){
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

    //Devolver ArrayList de rutas
    public ArrayList<String> getMinDistancesRoutes() {
        return minDistancesRoutes;
    }
}