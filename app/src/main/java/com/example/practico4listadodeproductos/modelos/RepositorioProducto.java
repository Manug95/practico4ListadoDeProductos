package com.example.practico4listadodeproductos.modelos;

import java.util.ArrayList;
import java.util.TreeSet;

public final class RepositorioProducto {
    private final TreeSet<Producto> productos;
    private static RepositorioProducto instancia;

    private RepositorioProducto() {
        productos = new TreeSet<>();

        productos.add(new Producto("2", 200.0, "Bananas"));
        productos.add(new Producto("1", 100.0, "Yerba"));
        productos.add(new Producto("4", 400.0, "Anteojos"));
        productos.add(new Producto("3", 300.0, "Mate"));
    }

    public static RepositorioProducto getInstancia() {
        if (instancia == null)
            instancia = new RepositorioProducto();

        return instancia;
    }

    /**
     * Obtiene la lista de productos
     * @return Lista de productos
     */
    public ArrayList<Producto> getLista() {
        return new ArrayList<>(productos);
    }

    /**
     * Agrega un producto a la lista de productos
     * @param producto el producto a agregar
     * @return true si fue agregado, false en caso contrario
     */
    public boolean agregar(Producto producto) {
        return productos.add(producto);
    }
}