package com.example.alumnos.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.alumnos.R;
import com.example.alumnos.data.Alumno;
import com.example.alumnos.viewmodel.AlumnoViewModel;

/**
 * Pantalla para crear un nuevo alumno (nombre + nota).
 */
public class NuevoAlumno extends Fragment {

    private AlumnoViewModel alumnoViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_nuevo_alumno, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText etNombre = view.findViewById(R.id.texto_nombre);
        EditText etNota   = view.findViewById(R.id.texto_nota);
        Button btnGuardar = view.findViewById(R.id.boton_guardar);
        Button btnCancelar = view.findViewById(R.id.boton_cancelar);

        alumnoViewModel = new ViewModelProvider(requireActivity())
                .get(AlumnoViewModel.class);

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String textoNota = etNota.getText().toString().trim();

            if (TextUtils.isEmpty(nombre) || TextUtils.isEmpty(textoNota)) {
                Toast.makeText(requireContext(),
                        "Nombre y nota son obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            float nota;
            try {
                nota = Float.parseFloat(textoNota);
            } catch (NumberFormatException e) {
                Toast.makeText(requireContext(),
                        "La nota debe ser numérica", Toast.LENGTH_SHORT).show();
                return;
            }

            alumnoViewModel.insertar(new Alumno(nombre, nota));
            Toast.makeText(requireContext(),
                    "Alumno guardado", Toast.LENGTH_SHORT).show();

            Navigation.findNavController(v).navigateUp();
        });

        btnCancelar.setOnClickListener(v ->
                Navigation.findNavController(v).navigateUp()
        );
    }
}
