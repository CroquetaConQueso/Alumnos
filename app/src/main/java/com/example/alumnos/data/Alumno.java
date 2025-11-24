package com.example.alumnos.data;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * Entidad Room que representa una fila de la tabla "alumno".
 * Ahora cada alumno pertenece a una Clase (claseId).
 */
@Entity(
        tableName = "alumno",
        foreignKeys = @ForeignKey(
                entity = Clase.class,
                parentColumns = "id",
                childColumns = "claseId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("claseId")}
)
public class Alumno {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    private int id;

    @ColumnInfo(name = "nombre")
    private String nombre;

    private float nota;

    @ColumnInfo(name = "claseId")
    private int claseId;

    // Constructor principal usado al crear nuevos alumnos
    public Alumno(String nombre, float nota, int claseId) {
        this.nombre = nombre;
        this.nota = nota;
        this.claseId = claseId;
    }

    // GETTERS Y SETTERS

    @NonNull
    public int getId() {
        return id;
    }

    public void setId(@NonNull int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getNota() {
        return nota;
    }

    public void setNota(float nota) {
        this.nota = nota;
    }

    public int getClaseId() {
        return claseId;
    }

    public void setClaseId(int claseId) {
        this.claseId = claseId;
    }
}
