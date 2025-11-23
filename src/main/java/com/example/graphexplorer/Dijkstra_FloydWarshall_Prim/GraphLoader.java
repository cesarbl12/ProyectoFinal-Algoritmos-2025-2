package com.example.graphexplorer.Dijkstra_FloydWarshall_Prim;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class GraphLoader {
    public static Graph parse(String filename) throws IOException {
        List<String[]> rawEdges = new ArrayList<>();
        Set<String> nodeSet = new LinkedHashSet<>(); 

        try (BufferedReader br = Files.newBufferedReader(Path.of(filename), StandardCharsets.UTF_8)) {
            String line = br.readLine();
            if (line == null) {
                throw new IOException("Archivo CSV vacío: " + filename);
            }

            /*
            Se asume que la primera línea es encabezado: Origen,Destino,Costo,
            Tipo_Ruta
            */

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length < 3) {
                    continue;
                }

                String origen  = parts[0].trim();
                String destino = parts[1].trim();
                String costoStr = parts[2].trim();

                rawEdges.add(new String[]{origen, destino, costoStr});
                nodeSet.add(origen);
                nodeSet.add(destino);
            }
        }

        if (nodeSet.isEmpty()) {
            throw new IOException("No se encontraron nodos/aristas en el CSV");
        }

        List<String> nodes = new ArrayList<>(nodeSet);
        int n = nodes.size();

        Map<String, Integer> index = new HashMap<>();
        for (int i = 0; i < n; i++) {
            index.put(nodes.get(i), i);
        }

        double[][] w = new double[n][n]; // por defecto 0 = sin arista

        for(String[] e : rawEdges){
            String origen  = e[0];
            String destino = e[1];
            double costo   = Double.parseDouble(e[2]);

            if (costo < 0) {
                throw new IOException("La matriz solo admite costos >= 0 (en CSV: " + origen + " -> " + destino + ")");
            }

            Integer i = index.get(origen);
            Integer j = index.get(destino);
            if (i != null && j != null) {
                w[i][j] = costo; // grafo dirigido
                // w[j][i] = costo; // si quieres grafo NO dirigido
            }
        }

        // 4) Crear y regresar el grafo (sin heurística)
        return new Graph(nodes, w);
    }
}
