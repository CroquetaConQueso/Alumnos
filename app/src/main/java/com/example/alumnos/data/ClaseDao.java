package com.example.alumnos.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * DAO de Room para la tabla "clase".
 */
@Dao
public interface ClaseDao {

    // LiveData con todas las clases para el spinner
    @Query("SELECT * FROM clase ORDER BY nombre ASC")
    LiveData<List<Clase>> getClases();

    // Listar
    @Query("SELECT * FROM clase ORDER BY nombre ASC")
    List<Clase> getClasesLista();

    @Insert
    void addClase(Clase clase);

    @Delete
    void deleteClase(Clase clase);

    @Update
    void updateClase(Clase clase);
}
