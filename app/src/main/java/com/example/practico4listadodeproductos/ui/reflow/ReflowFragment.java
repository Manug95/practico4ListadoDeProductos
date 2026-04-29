package com.example.practico4listadodeproductos.ui.reflow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.practico4listadodeproductos.databinding.FragmentReflowBinding;

public class ReflowFragment extends Fragment {
    private ReflowViewModel viewModel;
    private FragmentReflowBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState)
    {
        binding = FragmentReflowBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(ReflowViewModel.class);

        viewModel.getmMensajeExito().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensaje) {
                binding.tvMensaje.setText(mensaje);
                vaciarCampos();
            }
        });

        viewModel.getmErrorCodigo().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensajeError) {
                binding.tvErrorCodigo.setText(mensajeError);
            }
        });
        viewModel.getmErrorDescripcion().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensajeError) {
                binding.tvErrorDescripcion.setText(mensajeError);
            }
        });
        viewModel.getmErrorPrecio().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensajeError) {
                binding.tvErrorPrecio.setText(mensajeError);
            }
        });

        binding.btnCargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                limpiarMensajes();
                String codigo = binding.etCodigo.getText().toString();
                String descripcion = binding.etDescripcion.getText().toString();
                String precio = binding.etPrecio.getText().toString();
                viewModel.cargarProducto(codigo, descripcion, precio);
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onResume() {
        super.onResume();
        limpiarMensajes();
    }

    private void vaciarCampos() {
        binding.etCodigo.setText("");
        binding.etDescripcion.setText("");
        binding.etPrecio.setText("");
    }

    private void limpiarMensajes() {
        binding.tvMensaje.setText("");
        binding.tvErrorCodigo.setText("");
        binding.tvErrorDescripcion.setText("");
        binding.tvErrorPrecio.setText("");
    }
}