package AVL;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvProductLoader {

    public static AvlTree loadToAvl(Path csvPath) throws IOException {
        AvlTree tree = new AvlTree();

        try (BufferedReader br = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line = br.readLine();
            if (line == null) {
                return tree; // archivo vacio
            }

            //validacion si primera fila son encabezados
            if (line.toLowerCase().startsWith("id_producto")) {
                //es encabezado y pasamos a la siguiente fila
            } else {
                //no es encabezado lo procesamos como dato
                processLine(line, tree);
            }

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                processLine(line, tree);
            }
        }

        return tree;
    }

    private static void processLine(String line, AvlTree tree) {
        // Formato: ID_Producto,Nombre,Stock,Ubicacion
        String[] parts = line.split(",", 4);
        if (parts.length < 4) return;

        int id       = Integer.parseInt(parts[0].trim());
        String name  = parts[1].trim();
        int stock    = Integer.parseInt(parts[2].trim());
        String loc   = parts[3].trim();

        Product p = new Product(id, name, stock, loc);
        tree.insert(p);
    }
}
