package com.example.graphexplorer.Dijkstra_FloydWarshall_Prim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
Este clase esta preparada para utilizar heuristicas pero
como para lo que se hara no es necesario solo lo comente
*/
public class Graph {
    private final List<String> nodes;
    private final Map<String, Integer> index;   // label -> idx
    private final double[][] w;                 // matriz de costos (0 = sin arista)
    //private final Map<String, Double> h;        // heurística h(n) al objetivo

    public Graph(List<String> nodes, double[][] w) {
        this.nodes = List.copyOf(nodes);
        this.index = new HashMap<>();
        for (int i = 0; i < nodes.size(); i++) index.put(nodes.get(i), i);
        this.w = w;
        //this.h = h;
    }

    public double[][] getGraph(){return w;};

    public List<String> getNodes() { return nodes; }
    public boolean containsNode(String u) { return index.containsKey(u); }
    //public double heuristic(String u) { return h.getOrDefault(u, 0.0); }

    public List<Edge> neighbors(String u) {
        List<Edge> out = new ArrayList<>();
        Integer i = index.get(u);
        if (i == null) return out;
        for (int j = 0; j < nodes.size(); j++) {
            double cost = w[i][j];
            if (cost > 0) {
                out.add(new Edge(nodes.get(j), cost));
            }
        }
        return out;
    }
}
