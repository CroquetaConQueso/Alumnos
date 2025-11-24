package com.example.alumnos.data;

import androidx.room.ColumnInfo;
import androidx.room.Embedded;

/**
 * POJO que une Alumno con el nombre de su Clase.
 * Se rellena con un JOIN en AlumnoDao.
 */
public class AlumnoConClase {

    @Embedded
    public Alumno alumno;   // Todos los campos de Alumno (id, nombre, nota, claseId)

    @ColumnInfo(name = "clase_nombre")
    public String claseNombre;   // Nombre de la clase (columna calculada en el JOIN)
}
