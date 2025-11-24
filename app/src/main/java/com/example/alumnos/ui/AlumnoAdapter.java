package com.example.alumnos.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alumnos.R;
import com.example.alumnos.data.Alumno;
import com.example.alumnos.data.AlumnoConClase;
import com.example.alumnos.data.AlumnoDataBase;
import com.example.alumnos.data.Clase;
import com.example.alumnos.data.ClaseDao;
import com.example.alumnos.viewmodel.AlumnoViewModel;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter del RecyclerView que muestra cada alumno y
 * permite modificarlo o borrarlo. Además muestra la clase
 * a la que pertenece usando AlumnoConClase.
 */
public class AlumnoAdapter extends RecyclerView.Adapter<AlumnoAdapter.AlumnoViewHolder> {

    private final Context context;
    private final AlumnoViewModel alumnoViewModel;

    private List<AlumnoConClase> lista = new ArrayList<>();

    public AlumnoAdapter(Context context, AlumnoViewModel alumnoViewModel) {
        this.context = context;
        this.alumnoViewModel = alumnoViewModel;
    }

    /**
     * Recibe la lista de alumnos con su clase (desde obtenerConClase()).
     */
    public void setDatos(List<AlumnoConClase> nuevos) {
        if (nuevos == null) {
            this.lista = new ArrayList<>();
        } else {
            this.lista = nuevos;
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AlumnoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.viewholder_alumno, parent, false);
        return new AlumnoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AlumnoViewHolder holder, int position) {
        AlumnoConClase item = lista.get(position);
        Alumno a = item.alumno;

        holder.etNombre.setText(a.getNombre());
        holder.etNota.setText(String.valueOf(a.getNota()));

        String nombreClase = (item.claseNombre != null) ? item.claseNombre : "-";
        holder.tvClase.setText("Clase: " + nombreClase);

        //Se modifica con validaciones
        holder.btModificar.setOnClickListener(v -> {
            String nuevoNombre = holder.etNombre.getText().toString().trim();
            String textoNota = holder.etNota.getText().toString().trim();

            if (nuevoNombre.isEmpty() || textoNota.isEmpty()) {
                Toast.makeText(context,
                        "Nombre y nota no pueden estar vacíos",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            float nuevaNota;
            try {
                nuevaNota = Float.parseFloat(textoNota);
            } catch (NumberFormatException e) {
                Toast.makeText(context,
                        "La nota debe ser numérica",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (nuevaNota < 0f || nuevaNota > 10f) {
                Toast.makeText(context,
                        "La nota debe estar entre 0 y 10.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            alumnoViewModel.actualizar(a, nuevoNombre, nuevaNota);
            Toast.makeText(context,
                    "Alumno actualizado",
                    Toast.LENGTH_SHORT).show();
        });

        // Boton borrar
        holder.btBorrar.setOnClickListener(v -> showDeleteConfirmationDialog(context, a));

        holder.tvClase.setOnClickListener(v ->
                mostrarDialogoCambiarClase(a)
        );
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class AlumnoViewHolder extends RecyclerView.ViewHolder {

        EditText etNombre, etNota;
        TextView tvClase;
        Button btModificar, btBorrar;

        public AlumnoViewHolder(@NonNull View itemView) {
            super(itemView);
            etNombre   = itemView.findViewById(R.id.etNombre);
            etNota     = itemView.findViewById(R.id.etNota);
            tvClase    = itemView.findViewById(R.id.tvClaseAlumno);
            btModificar= itemView.findViewById(R.id.btnModificar);
            btBorrar   = itemView.findViewById(R.id.btnBorrar);
        }
    }

    /**
     * Diálogo de confirmación antes de borrar un alumno.
     */
    private void showDeleteConfirmationDialog(Context context, Alumno a) {
        new AlertDialog.Builder(context)
                .setTitle("Confirmar borrado")
                .setMessage("¿Seguro que quieres borrar al alumno \"" +
                        a.getNombre() + "\"? Esta acción es irreversible.")
                .setPositiveButton("Sí, borrar", (dialog, which) -> {
                    alumnoViewModel.eliminar(a);
                    Toast.makeText(context,
                            "Alumno \"" + a.getNombre() + "\" eliminado.",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    /**
     * Muestra un diálogo para seleccionar una nueva clase para el alumno.
     * Solo permite escoger una de las clases existentes en la base de datos.
     */
    private void mostrarDialogoCambiarClase(Alumno alumno) {
        // Obtenemos la lista de clases de la BD
        ClaseDao claseDao = AlumnoDataBase.obtenerInstancia(context).getClaseDao();
        List<Clase> clases = claseDao.getClasesLista();

        if (clases == null || clases.isEmpty()) {
            Toast.makeText(context,
                    "No hay clases definidas en la base de datos.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Seleccion única
        String[] nombresClases = new String[clases.size()];
        int indiceSeleccionado = 0;

        for (int i = 0; i < clases.size(); i++) {
            Clase c = clases.get(i);
            nombresClases[i] = c.getNombre();
            if (c.getId() == alumno.getClaseId()) {
                indiceSeleccionado = i;
            }
        }

        final int[] indiceElegido = {indiceSeleccionado};

        new AlertDialog.Builder(context)
                .setTitle("Cambiar clase de " + alumno.getNombre())
                .setSingleChoiceItems(nombresClases, indiceSeleccionado,
                        (dialog, which) -> indiceElegido[0] = which)
                .setPositiveButton("Aceptar", (dialog, which) -> {
                    Clase claseSeleccionada = clases.get(indiceElegido[0]);
                    int nuevaClaseId = claseSeleccionada.getId();

                    if (nuevaClaseId == alumno.getClaseId()) {
                        Toast.makeText(context,
                                "El alumno ya está en esa clase.",
                                Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                        return;
                    }

                    // Validación en el caso de que tenga el mismo nombre en la nueva clase, pero sin contarse
                    // a si mismo
                    int repetidos = alumnoViewModel.contarPorNombreYClaseExcepto(
                            alumno.getNombre(),
                            nuevaClaseId,
                            alumno.getId()
                    );

                    if (repetidos > 0) {
                        Toast.makeText(context,
                                "Ya existe un alumno llamado \"" + alumno.getNombre() +
                                        "\" en la clase " + claseSeleccionada.getNombre() +
                                        ". Modifica el nombre antes de cambiar de clase.",
                                Toast.LENGTH_LONG).show();
                        dialog.dismiss();
                        return;
                    }

                    // Actualizo solo la clase
                    alumnoViewModel.actualizarClase(alumno, nuevaClaseId);
                    Toast.makeText(context,
                            "Clase actualizada a " + claseSeleccionada.getNombre(),
                            Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                })
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .show();
    }
}
