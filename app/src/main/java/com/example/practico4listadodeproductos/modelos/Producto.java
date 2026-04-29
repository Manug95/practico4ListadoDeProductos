package com.example.practico4listadodeproductos.modelos;

import androidx.annotation.Nullable;

import java.io.Serializable;

public class Producto implements Serializable, Comparable<Producto> {
    private String codigo;
    private double precio;
    private String descripcion;

    public Producto(String codigo, double precio, String descripcion) {
        this.codigo = codigo;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    // Getters y setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Producto)) return false;
        Producto p = (Producto) obj;
        return this.codigo.equals(p.getCodigo());
        //return  this.codigo.hashCode() == p.hashCode();
    }

    @Override
    public int hashCode() {
        return this.codigo.toLowerCase().hashCode();
    }


    @Override
    public int compareTo(Producto o) {
        return this.descripcion.compareToIgnoreCase(o.descripcion);
    }

    /**
     * Valida el código de un producto
     * @param precio Precio del producto
     * @return OK si es válido, caso contrario puede retorna CAMPO_VACIO, NO_ES_NUMERO o VALOR_NEGATIVO
     */
    public static ErrorValidacion validarPrecio(String precio) {
        if (precio == null)
            return ErrorValidacion.CAMPO_VACIO;
        if (precio.isEmpty())
            return ErrorValidacion.CAMPO_VACIO;

        try {
            if (Double.parseDouble(precio) < 0)
                return ErrorValidacion.VALOR_NEGATIVO;
        } catch (NumberFormatException e) {
            return ErrorValidacion.NO_ES_NUMERO;
        }

        return ErrorValidacion.OK;
    }

    /**
     * Valida el código de un producto
     * @param codigo Código del producto
     * @return OK si es válido, caso contrario puede retorna CAMPO_VACIO, NO_ES_NUMERO o VALOR_NO_POSITIVO
     */
    public static ErrorValidacion validarCodigo(String codigo) {
        if (codigo == null)
            return ErrorValidacion.CAMPO_VACIO;
        if (codigo.isEmpty())
            return ErrorValidacion.CAMPO_VACIO;

        try {
            if (Integer.parseInt(codigo) <= 0)
                return ErrorValidacion.VALOR_NO_POSITIVO;
        } catch (NumberFormatException e) {
            return ErrorValidacion.NO_ES_NUMERO;
        }

        return ErrorValidacion.OK;
    }

    /**
     * Valida la descripción de un producto
     * @param descripcion Descripción del producto
     * @return OK si es válido, caso contrario puede retorna CAMPO_VACIO
     */
    public static ErrorValidacion validarDescripcion(String descripcion) {
        if (descripcion == null)
            return ErrorValidacion.CAMPO_VACIO;
        if (descripcion.isEmpty())
            return ErrorValidacion.CAMPO_VACIO;
        return ErrorValidacion.OK;
    }
}