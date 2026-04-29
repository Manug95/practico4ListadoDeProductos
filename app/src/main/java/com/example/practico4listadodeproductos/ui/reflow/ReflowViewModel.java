package com.example.practico4listadodeproductos.ui.reflow;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.practico4listadodeproductos.R;
import com.example.practico4listadodeproductos.modelos.Producto;
import com.example.practico4listadodeproductos.modelos.RepositorioProducto;

public class ReflowViewModel extends AndroidViewModel {
    private final RepositorioProducto repo;
    private final MutableLiveData<String> mMensajeExito;
    private final MutableLiveData<String> mErrorCodigo;
    private final MutableLiveData<String> mErrorDescripcion;
    private final MutableLiveData<String> mErrorPrecio;

    public ReflowViewModel(@NonNull Application application) {
        super(application);
        repo = RepositorioProducto.getInstancia();
        mErrorCodigo = new MutableLiveData<>();
        mErrorDescripcion = new MutableLiveData<>();
        mErrorPrecio = new MutableLiveData<>();
        mMensajeExito = new MutableLiveData<>();
    }

    public LiveData<String> getmErrorCodigo() {
        return mErrorCodigo;
    }

    public LiveData<String> getmErrorDescripcion() {
        return mErrorDescripcion;
    }

    public LiveData<String> getmErrorPrecio() {
        return mErrorPrecio;
    }

    public LiveData<String> getmMensajeExito() {
        return mMensajeExito;
    }

    public void cargarProducto(String codigo, String descripcion, String precio) {
        if (validarCampos(codigo, descripcion, precio)) {
            if (repo.agregar(new Producto(codigo, Double.parseDouble(precio), descripcion))) {
                mMensajeExito.setValue(getApplication().getResources().getString(R.string.cargado_con_exito));
            }
            else{
                mErrorCodigo.setValue(getApplication().getResources().getString(R.string.err_val_codigo_existente));
            }
        }
    }

    private boolean validarCampos(String codigo, String descripcion, String precio) {
        boolean esValido = validarCodigo(codigo);
        esValido = validarDescripcion(descripcion) && esValido;
        esValido = validarPrecio(precio) && esValido;
        return esValido;
    }

    private boolean validarCodigo(String codigo) {
        switch (Producto.validarCodigo(codigo)){
            case CAMPO_VACIO:
                mErrorCodigo.setValue(getApplication().getString(R.string.err_val_codigo_campo_vacio));
                return false;
            case NO_ES_NUMERO:
                mErrorCodigo.setValue(getApplication().getString(R.string.err_val_codigo_no_es_numero));
                return false;
            case VALOR_NO_POSITIVO:
                mErrorCodigo.setValue(getApplication().getString(R.string.err_val_codigo_no_positivo));
                return false;
            default:
                return true;
        }
    }

    private boolean validarDescripcion(String descripcion) {
        switch (Producto.validarDescripcion(descripcion)) {
            case CAMPO_VACIO:
                mErrorDescripcion.setValue(getApplication().getString(R.string.err_val_descripcion_campo_vacio));
                return false;
            default:
                return true;
        }
    }

    private boolean validarPrecio(String precio) {
        switch (Producto.validarPrecio(precio)) {
            case CAMPO_VACIO:
                mErrorPrecio.setValue(getApplication().getString(R.string.err_val_precio_campo_vacio));
                return false;
            case NO_ES_NUMERO:
                mErrorPrecio.setValue(getApplication().getString(R.string.err_val_precio_no_es_numero));
                return false;
            case VALOR_NEGATIVO:
                mErrorPrecio.setValue(getApplication().getString(R.string.err_val_precio_negativo));
                return false;
            default:
                return true;
        }
    }
}