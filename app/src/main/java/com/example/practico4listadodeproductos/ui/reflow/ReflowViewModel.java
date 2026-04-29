package com.example.practico4listadodeproductos.ui.reflow;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.practico4listadodeproductos.R;
import com.example.practico4listadodeproductos.modelos.ErrorValidacion;
import com.example.practico4listadodeproductos.modelos.Producto;
import com.example.practico4listadodeproductos.modelos.RepositorioProducto;

import java.util.ArrayList;

public class ReflowViewModel extends AndroidViewModel {
    private RepositorioProducto repo;
    private MutableLiveData<String> mutableMensajeExito;
    private MutableLiveData<String> mutableMensajeError;

    public ReflowViewModel(@NonNull Application application) {
        super(application);
        repo = RepositorioProducto.getInstancia();
    }

    public LiveData<String> getMutableMensajeError() {
        if (mutableMensajeError == null) mutableMensajeError = new MutableLiveData<>();
        return mutableMensajeError;
    }

    public LiveData<String> getMutableMensajeExito() {
        if (mutableMensajeExito == null) mutableMensajeExito = new MutableLiveData<>();
        return mutableMensajeExito;
    }

    public void cargarProducto(String codigo, String descripcion, String precio) {
        ArrayList<Producto> listaProductos = repo.listar();

        if (validarCodigo(codigo) && validarPrecio(precio) && validarDescripcion(descripcion)) {
            Producto producto = new Producto(codigo, Double.parseDouble(precio), descripcion);
            if (listaProductos.contains(producto))
                mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_codigo_existente));
            else{
                listaProductos.add(producto);
                mutableMensajeExito.setValue(getApplication().getResources().getString(R.string.cargado_con_exito));
            }
        }
    }

    private boolean validarCampos(String codigo, String descripcion, String precio) {
        return validarCodigo(codigo) && validarDescripcion(descripcion) && validarPrecio(precio);
    }

    private boolean validarCodigo(String codigo) {
        if (Producto.validarCodigo(codigo) == ErrorValidacion.CAMPO_VACIO) {
            mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_codigo_campo_vacio));
            return false;
        }
        if (Producto.validarCodigo(codigo) == ErrorValidacion.NO_ES_NUMERO) {
            mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_precio_no_es_numero));
            return false;
        }
        if (Producto.validarCodigo(codigo) == ErrorValidacion.VALOR_NO_POSITIVO) {
            mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_codigo_no_positivo));
            return false;
        }

        return true;
    }

    private boolean validarDescripcion(String descripcion) {
        if (Producto.validarDescripcion(descripcion) == ErrorValidacion.CAMPO_VACIO) {
            mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_descripcion_campo_vacio));
            return false;
        }

        return true;
    }

    private boolean validarPrecio(String precio) {
        if (Producto.validarPrecio(precio) == ErrorValidacion.CAMPO_VACIO) {
            mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_precio_campo_vacio));
            return false;
        }
        if (Producto.validarPrecio(precio) == ErrorValidacion.NO_ES_NUMERO) {
            mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_precio_no_es_numero));
            return false;
        }
        if (Producto.validarPrecio(precio) == ErrorValidacion.VALOR_NEGATIVO) {
            mutableMensajeError.setValue(getApplication().getResources().getString(R.string.err_val_precio_negativo));
            return false;
        }

        return true;
    }
}