package com.example.alumnos.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.alumnos.data.Alumno;
import com.example.alumnos.data.AlumnoConClase;
import com.example.alumnos.data.AlumnosRepositorio;

import java.util.List;

/**
 * ViewModel que sobrevive a cambios de configuración.
 * Habla con el Repositorio y expone datos a la UI.
 */
public class AlumnoViewModel extends AndroidViewModel {

    private final AlumnosRepositorio alumnosRepositorio;

    public AlumnoViewModel(@NonNull Application application) {
        super(application);
        alumnosRepositorio = new AlumnosRepositorio(application);
    }

    // Obtener todos los alumnos
    public LiveData<List<Alumno>> obtener() {
        return alumnosRepositorio.obtener();
    }

    // Obtener alumnos de una clase concreta
    public LiveData<List<Alumno>> obtenerPorClase(int claseId) {
        return alumnosRepositorio.obtenerPorClase(claseId);
    }

    // Alumnos y la clase
    public LiveData<List<AlumnoConClase>> obtenerConClase() {
        return alumnosRepositorio.obtenerAlumnosConClase();
    }

    // Contar alumnos con mismo nombre/clase
    public int contarPorNombreYClase(String nombre, int claseId) {
        return alumnosRepositorio.contarAlumnosPorNombreYClase(nombre, claseId);
    }

    // Alumnos por nombre y clase
    public int contarPorNombreYClaseExcepto(String nombre, int claseId, int id) {
        return alumnosRepositorio.contarAlumnosPorNombreYClaseExcepto(nombre, claseId, id);
    }

    // INSERT
    public void insertar(Alumno a) {
        alumnosRepositorio.insertar(a);
    }

    // DELETE
    public void eliminar(Alumno a) {
        alumnosRepositorio.eliminar(a);
    }

    // UPDATE nombre + nota
    public void actualizar(Alumno a, String nombre, float nota) {
        alumnosRepositorio.actualizar(a, nombre, nota);
    }

    public void actualizarClase(Alumno a, int nuevaClaseId) {
        alumnosRepositorio.actualizarClase(a, nuevaClaseId);
    }
}

