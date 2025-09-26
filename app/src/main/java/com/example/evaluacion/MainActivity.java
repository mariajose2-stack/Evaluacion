package com.example.evaluacion;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RatingBar ratingBar;
    private Spinner spinner;
    private RadioButton radioTrabajo, radioPersonal;
    private CheckBox checkBox;
    private Button button;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;

    private ArrayList<String> tareas = new ArrayList<>();
    private int progreso = 0;
    private TareaAdapter tareaAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vistas
        ratingBar = findViewById(R.id.ratingBar);
        spinner = findViewById(R.id.spinner);
        radioTrabajo = findViewById(R.id.radioButton2);
        radioPersonal = findViewById(R.id.radioButton3);
        checkBox = findViewById(R.id.checkBox);
        button = findViewById(R.id.button);
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        // ProgressBar
        progressBar.setMax(100);
        progressBar.setProgress(progreso);

        // Spinner
        String[] estados = {"Empezado", "Pendiente", "Terminado"};
        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, estados);
        spinner.setAdapter(adapterSpinner);

        // RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tareaAdapter = new TareaAdapter(tareas);
        recyclerView.setAdapter(tareaAdapter);

        // Categoría
        radioTrabajo.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    radioTrabajo.setChecked(!radioTrabajo.isChecked());
                }
                return true;
            }
        });

        radioPersonal.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    radioPersonal.setChecked(!radioPersonal.isChecked());
                }
                return true;
            }
        });

        // Botón Guardar
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int prioridad = (int) ratingBar.getRating();
                String estado = spinner.getSelectedItem().toString();

                String categoria;
                if (radioTrabajo.isChecked()) {
                    categoria = "Trabajo";
                } else if (radioPersonal.isChecked()) {
                    categoria = "Personal";
                } else {
                    categoria = "Sin categoría";
                }

                String completada = checkBox.isChecked() ? "✅" : "❌";

                String tareaTexto = "[" + completada + "] " + estado +
                        " - " + categoria + " (★" + prioridad + ")";

                tareas.add(tareaTexto);
                tareaAdapter.notifyDataSetChanged();

                // Actualizar progreso
                progreso += 10;
                if (progreso > 100) progreso = 100;
                progressBar.setProgress(progreso);
            }
        });
    }

    // RecyclerView ---
    private static class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TextViewHolder> {

        private ArrayList<String> tareas;

        public TareaAdapter(ArrayList<String> tareas) {
            this.tareas = tareas;
        }

        @Override
        public TextViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            TextView textView = new TextView(parent.getContext());
            textView.setTextSize(18f);
            return new TextViewHolder(textView);
        }

        @Override
        public void onBindViewHolder(TextViewHolder holder, int position) {
            holder.textView.setText(tareas.get(position));
        }

        @Override
        public int getItemCount() {
            return tareas.size();
        }

        static class TextViewHolder extends RecyclerView.ViewHolder {
            TextView textView;
            public TextViewHolder(TextView itemView) {
                super(itemView);
                textView = itemView;
            }
        }
    }
}