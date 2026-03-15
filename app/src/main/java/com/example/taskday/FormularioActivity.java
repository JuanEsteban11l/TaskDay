package com.example.taskday;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class FormularioActivity extends AppCompatActivity {

    String fechaSeleccionada = "No definida";
    String horaSeleccionada  = "No definida";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        EditText etTarea        = findViewById(R.id.etTarea);
        EditText etDescripcion  = findViewById(R.id.etDescripcion);
        RadioGroup rgCategoria  = findViewById(R.id.rgCategoria);
        RadioGroup rgPrioridad  = findViewById(R.id.rgPrioridad);
        CheckBox cbRecordatorio = findViewById(R.id.cbRecordatorio);
        Button btnFecha         = findViewById(R.id.btnFecha);
        Button btnHora          = findViewById(R.id.btnHora);
        Button btnRegistrar     = findViewById(R.id.btnRegistrar);

        // Botón fecha
        btnFecha.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this,
                    (view, y, m, d) -> {
                        fechaSeleccionada = d + "/" + (m + 1) + "/" + y;
                        btnFecha.setText(fechaSeleccionada);
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // Botón hora
        btnHora.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new TimePickerDialog(this,
                    (view, h, min) -> {
                        horaSeleccionada = String.format("%02d:%02d", h, min);
                        btnHora.setText(horaSeleccionada);
                    },
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    true
            ).show();
        });

        // Botón registrar
        btnRegistrar.setOnClickListener(v -> {

            String tarea       = etTarea.getText().toString().trim();
            String descripcion = etDescripcion.getText().toString().trim();

            if (tarea.isEmpty()) {
                Toast.makeText(this, "El nombre de la tarea es obligatorio", Toast.LENGTH_SHORT).show();
                return;
            }

            if (rgCategoria.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Selecciona una categoría", Toast.LENGTH_SHORT).show();
                return;
            }

            if (rgPrioridad.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Selecciona una prioridad", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rbCat = findViewById(rgCategoria.getCheckedRadioButtonId());
            String categoria  = rbCat.getText().toString();

            RadioButton rbPri = findViewById(rgPrioridad.getCheckedRadioButtonId());
            String prioridad  = rbPri.getText().toString();

            String recordatorio = cbRecordatorio.isChecked() ? "Sí" : "No";
            if (descripcion.isEmpty()) descripcion = "Sin descripción";

            Intent intent = new Intent(FormularioActivity.this, ConfirmacionActivity.class);
            intent.putExtra("tarea",        tarea);
            intent.putExtra("descripcion",  descripcion);
            intent.putExtra("fecha",        fechaSeleccionada);
            intent.putExtra("hora",         horaSeleccionada);
            intent.putExtra("categoria",    categoria);
            intent.putExtra("prioridad",    prioridad);
            intent.putExtra("recordatorio", recordatorio);
            startActivity(intent);
        });
    }
}