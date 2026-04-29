package com.example.practico4listadodeproductos.ui.reflow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.practico4listadodeproductos.R;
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

        viewModel.getMutableMensajeExito().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensaje) {
                binding.tvMensaje.setText(mensaje);
                binding.tvMensaje.setTextColor(getResources().getColor(R.color.green, null));
                vaciarCampos();
            }
        });

        viewModel.getMutableMensajeError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensajeError) {
                binding.tvMensaje.setText(mensajeError);
                binding.tvMensaje.setTextColor(getResources().getColor(R.color.error_red, null));
            }
        });

        binding.btnCargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                limpiarMensaje();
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
        limpiarMensaje();
    }

    private void vaciarCampos() {
        binding.etCodigo.setText("");
        binding.etDescripcion.setText("");
        binding.etPrecio.setText("");
    }

    private void limpiarMensaje() {
        binding.tvMensaje.setText("");
    }
}