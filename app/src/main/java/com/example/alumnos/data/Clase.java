package com.example.alumnos.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad Room que representa una clase/curso.
 * Cada Clase tiene un id autogenerado y un nombre.
 */
@Entity(tableName = "clase")
public class Clase {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    private int id;

    @NonNull
    private String nombre;

    public Clase(@NonNull String nombre) {
        this.nombre = nombre;
    }

    // GETTERS Y SETTERS

    @NonNull
    public int getId() {
        return id;
    }

    public void setId(@NonNull int id) {
        this.id = id;
    }

    @NonNull
    public String getNombre() {
        return nombre;
    }

    public void setNombre(@NonNull String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
