package com.example.practico4listadodeproductos.ui.transform;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.practico4listadodeproductos.modelos.Producto;
import com.example.practico4listadodeproductos.modelos.RepositorioProducto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class TransformViewModel extends AndroidViewModel {
    private final RepositorioProducto repo;
    private final MutableLiveData<ArrayList<Producto>> mProductos;

    public TransformViewModel(@NonNull Application application) {
        super(application);
        this.mProductos = new MutableLiveData<>();
        this.repo = RepositorioProducto.getInstancia();
    }

    public void iniciarLista() {
        ArrayList<Producto> lista = repo.getLista();

        lista.sort(new Comparator<Producto>() {
            @Override
            public int compare(Producto producto, Producto t1) {
                return producto.getDescripcion().compareToIgnoreCase(t1.getDescripcion());
            }
        });

        mProductos.setValue(lista);
    }

    public LiveData<ArrayList<Producto>> getMProductos() {
        return mProductos;
    }
}