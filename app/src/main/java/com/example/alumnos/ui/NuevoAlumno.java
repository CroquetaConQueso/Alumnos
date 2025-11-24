package com.example.alumnos.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.alumnos.R;
import com.example.alumnos.data.Alumno;
import com.example.alumnos.data.Clase;
import com.example.alumnos.viewmodel.AlumnoViewModel;
import com.example.alumnos.viewmodel.ClaseViewModel;

import java.util.ArrayList;
import java.util.List;

/**
 * Pantalla para crear un nuevo alumno (nombre + nota + clase).
 * Usa un Spinner para elegir la clase a la que pertenece.
 */
public class NuevoAlumno extends Fragment {

    private AlumnoViewModel alumnoViewModel;
    private ClaseViewModel claseViewModel;

    private Spinner spinnerClases;
    private ArrayAdapter<Clase> clasesAdapter;
    private TextView tvClaseSeleccionada;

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

        EditText etNombre     = view.findViewById(R.id.texto_nombre);
        EditText etNota       = view.findViewById(R.id.texto_nota);
        Button btnLimpiar     = view.findViewById(R.id.boton_limpiar);
        Button btnGuardar     = view.findViewById(R.id.boton_guardar);
        Button btnCancelar    = view.findViewById(R.id.boton_cancelar);
        spinnerClases         = view.findViewById(R.id.spinner_clases);
        tvClaseSeleccionada   = view.findViewById(R.id.texto_clase_seleccionada);

        alumnoViewModel = new ViewModelProvider(requireActivity())
                .get(AlumnoViewModel.class);
        claseViewModel = new ViewModelProvider(requireActivity())
                .get(ClaseViewModel.class);

        // Adapter del Spinner de clases usando layouts personalizados
        clasesAdapter = new ArrayAdapter<>(
                requireContext(),
                R.layout.spinner_item_clase,             // ítem seleccionado
                new ArrayList<>()
        );
        clasesAdapter.setDropDownViewResource(
                R.layout.spinner_dropdown_item_clase     // elementos del desplegable
        );
        spinnerClases.setAdapter(clasesAdapter);

        // Mostramos la clase seleccionada el View, acordarse de no meter el pojo Clase en Alumno
        spinnerClases.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int position, long id) {
                Clase c = (Clase) parent.getItemAtPosition(position);
                if (c != null) {
                    tvClaseSeleccionada.setText("Clase seleccionada: " + c.getNombre());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tvClaseSeleccionada.setText("Clase seleccionada: -");
            }
        });

        // Observa la lista de clases desde el ViewModel
        claseViewModel.obtenerClases().observe(
                getViewLifecycleOwner(),
                this::actualizarClasesEnSpinner
        );

        btnLimpiar.setOnClickListener(v -> {
            etNombre.setText("");
            etNota.setText("");
            if (clasesAdapter.getCount() > 0) {
                spinnerClases.setSelection(0);
            }
            etNombre.requestFocus();
            Toast.makeText(requireContext(),
                    "Campos limpiados",
                    Toast.LENGTH_SHORT).show();
        });

        // Guardamos y validamos datos por clase ID
        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String textoNota = etNota.getText().toString().trim();

            if (TextUtils.isEmpty(nombre) || TextUtils.isEmpty(textoNota)) {
                Toast.makeText(requireContext(),
                        "Nombre, nota y clase son obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            if (clasesAdapter.getCount() == 0) {
                Toast.makeText(requireContext(),
                        "Debes crear primero una clase antes de añadir alumnos.",
                        Toast.LENGTH_LONG).show();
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

            if (nota < 0f || nota > 10f) {
                Toast.makeText(requireContext(),
                        "La nota debe estar entre 0 y 10.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Clase claseSeleccionada = (Clase) spinnerClases.getSelectedItem();
            if (claseSeleccionada == null) {
                Toast.makeText(requireContext(),
                        "Selecciona una clase válida.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int claseId = claseSeleccionada.getId();

            // Validacion para comprobar que un alumno con el mismo nombre no existe en la base de datos
            int repetidos = alumnoViewModel.contarPorNombreYClase(nombre, claseId);
            if (repetidos > 0) {
                Toast.makeText(requireContext(),
                        "Ya existe un alumno llamado \"" + nombre +
                                "\" en la clase " + claseSeleccionada.getNombre() +
                                ". Añade apellidos o modifica el nombre.",
                        Toast.LENGTH_LONG).show();
                return;
            }

            // Crear e insertar el alumno
            Alumno nuevo = new Alumno(nombre, nota, claseId);
            alumnoViewModel.insertar(nuevo);

            Toast.makeText(requireContext(),
                    "Alumno guardado en la clase " + claseSeleccionada.getNombre(),
                    Toast.LENGTH_SHORT).show();

            Navigation.findNavController(v).navigateUp();
        });

        // Boton cancelar para dar al usuario una opción de volver atras
        btnCancelar.setOnClickListener(v ->
                Navigation.findNavController(v).navigateUp()
        );
    }

    /**
     * Rellena el Spinner con la lista de clases recibida del ViewModel.
     */
    private void actualizarClasesEnSpinner(List<Clase> clases) {
        clasesAdapter.clear();
        if (clases != null) {
            clasesAdapter.addAll(clases);
        }
        clasesAdapter.notifyDataSetChanged();
        if (clasesAdapter.getCount() > 0) {
            spinnerClases.setSelection(0);
        }
    }
}
