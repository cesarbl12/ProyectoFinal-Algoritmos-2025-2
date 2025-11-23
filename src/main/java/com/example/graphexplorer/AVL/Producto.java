package com.example.graphexplorer.AVL;

public class Producto {

    private final int idProducto;
    private final String nombre;
    private final int stock;
    private final String ubicacion;

    public Producto(int idProducto, String nombre, int stock, String ubicacion) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.stock = stock;
        this.ubicacion = ubicacion;
    }

    public int getIdProducto() {
                return idProducto;
    }

    public String getNombre() {
                return nombre;
    }

    public int getStock() {
                return stock;
    }

    public String getUbicacion() {
                return ubicacion;
    }

    @Override
    public String toString() {
        return idProducto + " - " + nombre + " (" + stock + ") " + ubicacion;
    }
}
