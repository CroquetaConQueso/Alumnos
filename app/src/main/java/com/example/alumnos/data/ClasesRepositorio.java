package com.example.alumnos.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * Repositorio para acceder a los datos de Clase usando ClaseDao.
 */
public class ClasesRepositorio {

    private final ClaseDao claseDao;
    private final Executor executor = Executors.newSingleThreadExecutor();

    public ClasesRepositorio(Application application) {
        AlumnoDataBase db = AlumnoDataBase.obtenerInstancia(application);
        claseDao = db.getClaseDao();
    }

    // Obtener todas las clases
    public LiveData<List<Clase>> obtenerClases() {
        return claseDao.getClases();
    }

    // INSERT
    public void insertar(Clase clase) {
        executor.execute(() -> claseDao.addClase(clase));
    }

    // UPDATE
    public void actualizar(Clase clase, String nuevoNombre) {
        executor.execute(() -> {
            clase.setNombre(nuevoNombre);
            claseDao.updateClase(clase);
        });
    }

    // DELETE
    public void eliminar(Clase clase) {
        executor.execute(() -> claseDao.deleteClase(clase));
    }
}
