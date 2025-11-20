package com.example.alumnos.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * Clase RoomDatabase.
 * Implementa el patrón Singleton: solo existirá una instancia de la BD "alumnos.db".
 */
@Database(entities = {Alumno.class}, version = 1)
public abstract class AlumnoDataBase extends RoomDatabase {

    private static volatile AlumnoDataBase INSTANCIA;

    // Room implementará este método para obtener el DAO
    public abstract AlumnoDao getAlumnoDao();

    /**
     * Devuelve la única instancia de la base de datos, creandola
     */
    public static AlumnoDataBase obtenerInstancia(final Context context) {
        if (INSTANCIA == null) {
            synchronized (AlumnoDataBase.class) {
                if (INSTANCIA == null) {
                    INSTANCIA = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AlumnoDataBase.class,
                                    "alumnos.db"
                            )
                            // Si cambias la versión y no quieres migración, borra y recrea
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCIA;
    }
}
