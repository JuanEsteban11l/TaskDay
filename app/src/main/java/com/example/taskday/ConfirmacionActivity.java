package com.example.taskday;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmacionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacion);

        String tarea        = getIntent().getStringExtra("tarea");
        String descripcion  = getIntent().getStringExtra("descripcion");
        String fecha        = getIntent().getStringExtra("fecha");
        String hora         = getIntent().getStringExtra("hora");
        String categoria    = getIntent().getStringExtra("categoria");
        String prioridad    = getIntent().getStringExtra("prioridad");
        String recordatorio = getIntent().getStringExtra("recordatorio");

        TextView tvResumen = findViewById(R.id.tvResumen);
        tvResumen.setText(
                        "Tarea:  " + tarea        + "\n\n" +
                        "Descripción:   " + descripcion  + "\n\n" +
                        "Fecha límite:  " + fecha        + "\n\n" +
                        "Hora límite:   " + hora         + "\n\n" +
                        "Categoría:     " + categoria    + "\n\n" +
                        "Prioridad:     " + prioridad    + "\n\n" +
                        "Recordatorio:  " + recordatorio
        );

        Button btnNuevaTarea = findViewById(R.id.btnNuevaTarea);
        btnNuevaTarea.setOnClickListener(v -> {
            Intent intent = new Intent(ConfirmacionActivity.this, FormularioActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        Button btnSalirFinal = findViewById(R.id.btnSalirFinal);
        btnSalirFinal.setOnClickListener(v -> {
            finishAffinity();
            System.exit(0);
        });
    }
}