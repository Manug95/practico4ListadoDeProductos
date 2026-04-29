package com.example.practico4listadodeproductos.modelos;

import java.util.ArrayList;

public interface IRepositorioProducto {
    /**
     * Obtiene la lista de productos
     * @return Lista de productos
     */
    public ArrayList<Producto> listar();

    /**
     * Busca un producto por su código
     * @param codigo el codigo del producto
     * @return Producto si lo encuentra, null en caso contrario
     */
    public Producto buscar(String codigo);

    /**
     * Agrega un producto a la lista de productos
     * @param producto el producto a agregar
     * @return true si fue agregado, false en caso contrario
     */
    public boolean agregar(Producto producto);

    /**
     * Modifica un producto de la lista de productos
     * @param codigo el codigo del producto
     * @param producto el producto modificado
     * @return true si fue modificado, false en caso contrario
     */
    public boolean modificar(String codigo, Producto producto);

    /**
     * Elimina un producto de la lista de productos
     * @param codigo el codigo del producto
     * @return true si fue eliminado, false en caso contrario
     */
    public boolean eliminar(String codigo);
}
