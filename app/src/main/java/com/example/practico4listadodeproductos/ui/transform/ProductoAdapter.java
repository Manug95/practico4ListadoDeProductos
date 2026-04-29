package com.example.practico4listadodeproductos.ui.transform;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practico4listadodeproductos.databinding.ItemProductoBinding;
import com.example.practico4listadodeproductos.modelos.Producto;

import java.util.ArrayList;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {
    private ArrayList<Producto> lista;

    public ProductoAdapter(ArrayList<Producto> listaProductos) {
        this.lista = listaProductos;
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemProductoBinding binding = ItemProductoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ProductoViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        if (this.lista != null && getItemCount() > 0) {
            Producto producto = this.lista.get(position);
            holder.bind(producto);
        }
    }

    @Override
    public int getItemCount() {
        return this.lista == null ? 0 : this.lista.size();
    }

    public static class ProductoViewHolder extends RecyclerView.ViewHolder {
        private final ItemProductoBinding binding;

        public ProductoViewHolder(@NonNull ItemProductoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Producto producto) {
            if (producto != null) {
                String precio = "$ " + producto.getPrecio();

                binding.tvCodigo.setText(producto.getCodigo());
                binding.tvPrecio.setText(precio);
                binding.tvDescripcion.setText(producto.getDescripcion());
            } else {
                binding.tvCodigo.setText("Sin datos");
                binding.tvPrecio.setText("Sin datos");
                binding.tvDescripcion.setText("Sin datos");
            }
        }
    }
}
