package com.example.alumnos.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * DAO de Room. Define las operaciones sobre la tabla "alumno".
 */
@Dao
public interface AlumnoDao {

    // Devuelve todos los alumnos envueltos en LiveData para observar cambios en la UI.
    @Query("SELECT * FROM alumno")
    LiveData<List<Alumno>> getAlumnos();

    // Ejemplo de consulta por id (no es LiveData porque se usa poco).
    @Query("SELECT * FROM alumno WHERE id LIKE :uuid")
    Alumno getAlumno(String uuid);

    // INSERT
    @Insert
    void addAlumno(Alumno alumno);

    // DELETE
    @Delete
    void deleteAlumno(Alumno alumno);

    // UPDATE
    @Update
    void updateAlumno(Alumno alumno);
}
