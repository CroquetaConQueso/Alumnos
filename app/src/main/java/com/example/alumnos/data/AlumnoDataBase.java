package com.example.alumnos.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

/**
 * Clase RoomDatabase.
 * Implementa el patrón Singleton: solo existirá una instancia de la BD "alumnos.db".
 */
@Database(
        entities = {Alumno.class, Clase.class},
        version = 3,
        exportSchema = false
)
public abstract class AlumnoDataBase extends RoomDatabase {

    private static volatile AlumnoDataBase INSTANCIA;

    public abstract AlumnoDao getAlumnoDao();
    public abstract ClaseDao getClaseDao();

    /**
     * Devuelve la instancia única de la base de datos.
     * Si no existe, la crea.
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
                            .fallbackToDestructiveMigration()
                            // Permitimos consultas sencillas en el hilo principal
                            .allowMainThreadQueries()
                            .addCallback(new RoomDatabase.Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);

                                    // Insertamos algunas CLASES por defecto
                                    db.execSQL("INSERT INTO clase (nombre) VALUES ('1º ESO A')");
                                    db.execSQL("INSERT INTO clase (nombre) VALUES ('1º ESO B')");
                                    db.execSQL("INSERT INTO clase (nombre) VALUES ('2º ESO A')");
                                    db.execSQL("INSERT INTO clase (nombre) VALUES ('2º ESO B')");
                                }
                            })
                            .build();
                }
            }
        }
        return INSTANCIA;
    }
}
