package com.example.graphexplorer.AVL;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class InventarioCsvLoader {

    public List<Producto> cargar(File csvFile) throws IOException {
        List<Producto> productos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(csvFile, StandardCharsets.UTF_8))) {

            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);
                if (parts.length < 4) {
                    continue;
                }

                int id = Integer.parseInt(parts[0].trim());
                String nombre = parts[1].trim();
                int stock = Integer.parseInt(parts[2].trim());
                String ubicacion = parts[3].trim();

                Producto p = new Producto(id, nombre, stock, ubicacion);
                productos.add(p);
            }
        }

        return productos;
    }
}

