package com.example.alumnos.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alumnos.R;
import com.example.alumnos.data.Alumno;
import com.example.alumnos.viewmodel.AlumnoViewModel;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter del RecyclerView que muestra cada alumno y
 * permite modificarlo o borrarlo.
 */
public class AlumnoAdapter extends RecyclerView.Adapter<AlumnoAdapter.AlumnoViewHolder> {

    private final Context context;
    private final AlumnoViewModel alumnoViewModel;
    private List<Alumno> lista = new ArrayList<>();

    public AlumnoAdapter(Context context, AlumnoViewModel alumnoViewModel) {
        this.context = context;
        this.alumnoViewModel = alumnoViewModel;
    }

    public void setLista(List<Alumno> nuevos) {
        this.lista = nuevos;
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
        Alumno a = lista.get(position);

        holder.etNombre.setText(a.getNombre());
        holder.etNota.setText(String.valueOf(a.getNota()));

        // Boton Modificar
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

            alumnoViewModel.actualizar(a, nuevoNombre, nuevaNota);
            Toast.makeText(context,
                    "Alumno actualizado",
                    Toast.LENGTH_SHORT).show();
        });

        // Boton Borrar ,  dialogo de confirmacion
        holder.btBorrar.setOnClickListener(v -> showDeleteConfirmationDialog(context, a));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class AlumnoViewHolder extends RecyclerView.ViewHolder {

        EditText etNombre, etNota;
        Button btModificar, btBorrar;

        public AlumnoViewHolder(@NonNull View itemView) {
            super(itemView);
            etNombre = itemView.findViewById(R.id.etNombre);
            etNota = itemView.findViewById(R.id.etNota);
            btModificar = itemView.findViewById(R.id.btnModificar);
            btBorrar = itemView.findViewById(R.id.btnBorrar);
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
}
