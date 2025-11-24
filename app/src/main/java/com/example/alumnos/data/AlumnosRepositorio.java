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
        AlumnoDataBase db = AlumnoDataBase.obtenerInstancia(application);
        alumnoDao = db.getAlumnoDao();
    }

    // Obtener todos los alumnos
    public LiveData<List<Alumno>> obtener() {
        return alumnoDao.getAlumnos();
    }

    // Obtener alumnos filtrados por clase
    public LiveData<List<Alumno>> obtenerPorClase(int claseId) {
        return alumnoDao.getAlumnosByClase(claseId);
    }

    // Obtener alumnos junto con nombre de la clase
    public LiveData<List<AlumnoConClase>> obtenerAlumnosConClase() {
        return alumnoDao.getAlumnosConClase();
    }

    // Contar alumnos con mismo nombre en la misma clase
    public int contarAlumnosPorNombreYClase(String nombre, int claseId) {
        return alumnoDao.countByNombreAndClase(nombre, claseId);
    }

    public int contarAlumnosPorNombreYClaseExcepto(String nombre, int claseId, int id) {
        return alumnoDao.countByNombreAndClaseExceptoId(nombre, claseId, id);
    }

    // INSERT
    public void insertar(Alumno alumno) {
        executor.execute(() -> alumnoDao.addAlumno(alumno));
    }

    // DELETE
    public void eliminar(Alumno alumno) {
        executor.execute(() -> alumnoDao.deleteAlumno(alumno));
    }

    // UPDATE nombre y nota
    public void actualizar(Alumno a, String nombre, float nota) {
        executor.execute(() -> {
            a.setNombre(nombre);
            a.setNota(nota);
            alumnoDao.updateAlumno(a);
        });
    }

    // Update de clase
    public void actualizarClase(Alumno a, int nuevaClaseId) {
        executor.execute(() -> {
            a.setClaseId(nuevaClaseId);
            alumnoDao.actualizarClase(a.getId(), nuevaClaseId);
        });
    }
}
