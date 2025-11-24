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

    // Obtener todos los alumnos sin filtrar
    @Query("SELECT * FROM alumno ORDER BY nombre ASC")
    LiveData<List<Alumno>> getAlumnos();

    // Obtener un alumno por id
    @Query("SELECT * FROM alumno WHERE id = :id LIMIT 1")
    Alumno getAlumnoById(int id);

    // Obtener alumnos por clase
    @Query("SELECT * FROM alumno WHERE claseId = :claseId ORDER BY nombre ASC")
    LiveData<List<Alumno>> getAlumnosByClase(int claseId);

    // Contar alumnos con un nombre en una clase
    @Query("SELECT COUNT(*) FROM alumno WHERE nombre = :nombre AND claseId = :claseId")
    int countByNombreAndClase(String nombre, int claseId);

    // Contar alumnos con ese nombre/clase
    @Query("SELECT COUNT(*) FROM alumno " +
            "WHERE nombre = :nombre AND claseId = :claseId AND id != :id")
    int countByNombreAndClaseExceptoId(String nombre, int claseId, int id);

    // Obtener alumnos
    @Query("SELECT a.*, c.nombre AS clase_nombre " +
            "FROM alumno a " +
            "INNER JOIN clase c ON a.claseId = c.id " +
            "ORDER BY a.nombre ASC")
    LiveData<List<AlumnoConClase>> getAlumnosConClase();

    // Actualizar solo la clase de un alumno
    @Query("UPDATE alumno SET claseId = :nuevaClaseId WHERE id = :alumnoId")
    void actualizarClase(int alumnoId, int nuevaClaseId);

    // INSERT
    @Insert
    void addAlumno(Alumno alumno);

    // DELETE
    @Delete
    void deleteAlumno(Alumno alumno);

    // UPDATE (nombre + nota, etc.)
    @Update
    void updateAlumno(Alumno alumno);
}
