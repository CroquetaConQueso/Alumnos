package com.example.alumnos.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alumnos.R;
import com.example.alumnos.viewmodel.AlumnoViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/**
 * Muestra la lista de alumnos usando RecyclerView y observa el LiveData del ViewModel.
 */
public class ListadoAlumnos extends Fragment {

    private AlumnoViewModel alumnoViewModel;
    private AlumnoAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_listado_alumnos, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        FloatingActionButton fab = view.findViewById(R.id.irANuevoAlumno);

        alumnoViewModel = new ViewModelProvider(requireActivity())
                .get(AlumnoViewModel.class);

        adapter = new AlumnoAdapter(requireContext(), alumnoViewModel);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        // Observamos la lista de alumnos, cuando cambia, se actualiza el adapter
        alumnoViewModel.obtenerConClase().observe(
                getViewLifecycleOwner(),
                lista -> adapter.setDatos(lista)
        );


        // Navegar al fragment de nuevo alumno
        fab.setOnClickListener(v ->
                Navigation.findNavController(v)
                        .navigate(R.id.action_listadoAlumnos_to_nuevoAlumno)
        );
    }
}
