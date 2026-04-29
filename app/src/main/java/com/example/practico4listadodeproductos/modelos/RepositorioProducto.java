package com.example.practico4listadodeproductos.modelos;

import android.content.Context;

import java.util.ArrayList;

public final class RepositorioProducto implements IRepositorioProducto {
    private final ArrayList<Producto> lista;
    private static RepositorioProducto instancia;
    private Context context;

    private RepositorioProducto() {
        lista = new ArrayList<>();

        lista.add(new Producto("2", 200.0, "Producto M"));
        lista.add(new Producto("1", 100.0, "Producto A"));
        lista.add(new Producto("4", 400.0, "Producto H"));
        lista.add(new Producto("3", 300.0, "Producto C"));
    }

    public static RepositorioProducto getInstancia() {
        if (instancia == null)
            instancia = new RepositorioProducto(/*context*/);

        return instancia;
    }

    public ArrayList<Producto> listar() {
        return lista;
    }

    public boolean agregar(Producto producto) {
        return lista.add(producto);
    }

    public boolean eliminar(String codigo) {
        return lista.remove(buscarIndice(buscar(codigo))) != null;
    }

    /**
     * Elimina un producto de la lista de productos
     * @param producto
     * @return true si fue eliminado, false en caso contrario
     */
    public boolean eliminar(Producto producto) {
        return lista.remove(buscarIndice(producto)) != null;
    }

    public boolean modificar(String codigo, Producto producto) {
        Producto p = buscar(codigo);
        if (p != null) {
            int indice = buscarIndice(p);
            return lista.set(indice, producto) != null;
        } else {
            return false;
        }
    }

    public Producto buscar(String codigo) {
        for(Producto p : lista){
            if(p.getCodigo().equalsIgnoreCase(codigo)){
                return p;
            }
        }
        return null;
    }

    /**
     * Busca un producto por su índice en la lista de productos
     * @param producto
     * @return Índice si lo encuentra, -1 en caso contrario
     */
    private int buscarIndice(Producto producto) {
        return lista.indexOf(producto);
    }
}