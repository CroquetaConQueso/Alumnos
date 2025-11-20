package com.example.alumnos.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * Capa de acceso a datos usada por el ViewModel.
 * Utiliza AlumnoDao y ejecuta insert/update/delete en un hilo en segundo plano.
 */
public class AlumnosRepositorio {

    private final AlumnoDao alumnoDao;
    private final Executor executor = Executors.newSingleThreadExecutor();

    public AlumnosRepositorio(Application application) {
        alumnoDao = AlumnoDataBase
                .obtenerInstancia(application)
                .getAlumnoDao();
    }

    // SELECT -> LiveData observado desde la Vista (Fragment)
    public LiveData<List<Alumno>> obtener() {
        return alumnoDao.getAlumnos();
    }

    // INSERT
    public void insertar(Alumno alumno) {
        executor.execute(() -> alumnoDao.addAlumno(alumno));
    }

    // DELETE
    public void eliminar(Alumno alumno) {
        executor.execute(() -> alumnoDao.deleteAlumno(alumno));
    }

    // UPDATE
    public void actualizar(Alumno a, String nombre, float nota) {
        executor.execute(() -> {
            a.setNombre(nombre);
            a.setNota(nota);
            alumnoDao.updateAlumno(a);
        });
    }
}
