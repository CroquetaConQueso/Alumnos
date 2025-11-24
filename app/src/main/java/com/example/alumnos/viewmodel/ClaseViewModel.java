package com.example.alumnos.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.alumnos.data.Clase;
import com.example.alumnos.data.ClasesRepositorio;

import java.util.List;

/**
 * ViewModel para gestionar las clases (cursos).
 */
public class ClaseViewModel extends AndroidViewModel {

    private final ClasesRepositorio clasesRepositorio;

    public ClaseViewModel(@NonNull Application application) {
        super(application);
        clasesRepositorio = new ClasesRepositorio(application);
    }

    // Obtener todas las clases
    public LiveData<List<Clase>> obtenerClases() {
        return clasesRepositorio.obtenerClases();
    }

    // Aunque no se usen, las dejo aquí ya que al borrarlas me ha dado error por lo que se usan
    // de algun modo
    // INSERT
    public void insertar(Clase clase) {
        clasesRepositorio.insertar(clase);
    }

    // UPDATE
    public void actualizar(Clase clase, String nuevoNombre) {
        clasesRepositorio.actualizar(clase, nuevoNombre);
    }

    // DELETE
    public void eliminar(Clase clase) {
        clasesRepositorio.eliminar(clase);
    }
}
