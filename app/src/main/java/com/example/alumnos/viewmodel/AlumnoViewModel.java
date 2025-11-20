package com.example.alumnos.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.alumnos.data.Alumno;
import com.example.alumnos.data.AlumnosRepositorio;

import java.util.List;

/**
 * ViewModel que sobrevive a cambios de configuración (giro de pantalla, etc.).
 * Habla con el Repositorio y expone datos (LiveData<List<Alumno>>) a la UI.
 */
public class AlumnoViewModel extends AndroidViewModel {

    private final AlumnosRepositorio alumnosRepositorio;

    public AlumnoViewModel(@NonNull Application application) {
        super(application);
        alumnosRepositorio = new AlumnosRepositorio(application);
    }

    // Devuelve la lista observable de alumnos
    public LiveData<List<Alumno>> obtener() {
        return alumnosRepositorio.obtener();
    }

    // INSERT
    public void insertar(Alumno a) {
        alumnosRepositorio.insertar(a);
    }

    // DELETE
    public void eliminar(Alumno a) {
        alumnosRepositorio.eliminar(a);
    }

    // UPDATE
    public void actualizar(Alumno a, String nombre, float nota) {
        alumnosRepositorio.actualizar(a, nombre, nota);
    }
}
