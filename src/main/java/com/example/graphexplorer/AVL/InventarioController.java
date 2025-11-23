package com.example.graphexplorer.AVL;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InventarioController {

    private static final String RUTA_CSV =
            "src/main/resources/com/example/graphexplorer/inventario.csv";

    @FXML private Label statusLabel;

    @FXML private TableView<Producto> table;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String>  colNombre;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private TableColumn<Producto, String>  colUbicacion;

    @FXML private StackPane avlContainer;

    @FXML private TextField  searchField;
    @FXML private ComboBox<String> traversalCombo;
    @FXML private TextArea  traversalArea;

    private final AvlTree avl = new AvlTree();
    private final InventarioCsvLoader loader = new InventarioCsvLoader();

    private final ObservableList<Producto> productosObservable =
            FXCollections.observableArrayList();

    private List<Producto> productosOriginales = new ArrayList<>();

    private AvlView avlView;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idProducto"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colUbicacion.setCellValueFactory(new PropertyValueFactory<>("ubicacion"));

        table.setItems(productosObservable);

        // vista del arbol
        avlView = new AvlView();
        avlView.setPrefSize(600, 400);
        avlContainer.getChildren().add(avlView);

        if (statusLabel != null) {
            statusLabel.setText("Inventario de almacén (AVL).");
        }

        if (traversalCombo != null) {
            traversalCombo.getItems().setAll("In-order", "Pre-order", "Post-order");
            traversalCombo.getSelectionModel().selectFirst();
        }

        //cargar el csv
        cargarDesdeRutaFija();
        actualizarTextoRecorrido();
    }

    // carga el csv desde ruta fija
    private void cargarDesdeRutaFija() {
        File file = new File(RUTA_CSV);

        if (!file.exists()) {
            if (statusLabel != null) {
                return;
            }
            return;
        }

        try {
            // csv sin modificar
            productosOriginales = loader.cargar(file);

            avl.clear();
            productosObservable.clear();

            //AVL
            for (Producto p : productosOriginales) {
                avl.insert(p);
            }

            // la tabla muestra el CSV en el orden original
            productosObservable.setAll(productosOriginales);

            // actualizar arbol y recorridos
            avlView.setTree(avl);

            if (statusLabel != null) {
                statusLabel.setText("Inventario cargado (" + productosOriginales.size() + " productos).");
            }

            actualizarTextoRecorrido();

        } catch (IOException ex) {
            ex.printStackTrace();
            if (statusLabel != null) {
                statusLabel.setText("Error al leer el archivo de inventario.");
            }
        } catch (NumberFormatException ex) {
            ex.printStackTrace();
            if (statusLabel != null) {
                statusLabel.setText("Error de formato numérico en el CSV.");
            }
        }
    }

    @FXML
    private void onSearchById() {
        if (searchField == null) return;

        String text = searchField.getText().trim();

        if (text.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Buscar", "Ingresa un ID de producto.");
            return;
        }

        int idBuscado;
        try {
            idBuscado = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "ID inválido", "El ID debe ser un número entero.");
            return;
        }

        //ruta que recorrio para encontrarlo
        List<Producto> camino = avl.pathToId(idBuscado);
        if (avlView != null) {
            avlView.highlightPath(camino);
        }

        // busqueda
        Producto p = avl.findById(idBuscado);

        if (p != null) {
            table.getSelectionModel().select(p);
            table.scrollTo(p);

            StringBuilder msg = new StringBuilder();
            msg.append("ID: ").append(p.getIdProducto())
                    .append("\nNombre: ").append(p.getNombre())
                    .append("\nStock: ").append(p.getStock())
                    .append("\nUbicación: ").append(p.getUbicacion());

            showAlert(Alert.AlertType.INFORMATION, "Producto encontrado", msg.toString());
        } else {
            showAlert(Alert.AlertType.INFORMATION, "No encontrado",
                    "No se encontró producto con ID " + idBuscado + ".");
        }
    }

    @FXML
    private void onTraversalChanged() {
        actualizarTextoRecorrido();
    }

    @FXML
    private void onSortById() {
        if (table.getItems() == null) return;

        table.getItems().sort(
                Comparator.comparingInt(Producto::getIdProducto)
        );
    }

    @FXML
    private void onResetTable() {
        // restaura el orden ORIGINAL del CSV
        if (productosOriginales != null && !productosOriginales.isEmpty()) {
            productosObservable.setAll(productosOriginales);
            table.sort();      // limpia el sort actual
            table.getSortOrder().clear();
            if (statusLabel != null) {
                statusLabel.setText("Tabla restablecida al orden original del CSV.");
            }
        }
    }

    private void actualizarTextoRecorrido() {
        if (traversalArea == null || traversalCombo == null) return;

        String tipo = traversalCombo.getSelectionModel().getSelectedItem();
        if (tipo == null) tipo = "In-order";

        List<Producto> lista;

        switch (tipo) {
            case "Pre-order":
                lista = avl.preOrder();
                break;
            case "Post-order":
                lista = avl.postOrder();
                break;
            case "In-order":
            default:
                lista = avl.inOrder();
                break;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(tipo).append(":\n\n");

        for (Producto p : lista) {
            sb.append(p.getIdProducto())
                    .append(" - ")
                    .append(p.getNombre())
                    .append("  [stock=")
                    .append(p.getStock())
                    .append(", ubicación=")
                    .append(p.getUbicacion())
                    .append("]\n");
        }

        traversalArea.setText(sb.toString());
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
