package com.ifsc.projetolayout;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class ActivityFormularioConstraint extends AppCompatActivity {
    EditText edData;

    ImageButton imageButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_formulario_constraint);

        edData = findViewById(R.id.edData);
        imageButton = findViewById(R.id.imageButton);

        imageButton.setOnClickListener(v -> {
            Calendar calendario = Calendar.getInstance();

            int ano = calendario.get(Calendar.YEAR);
            int mes = calendario.get(Calendar.MONTH);
            int dia = calendario.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog =
                    new DatePickerDialog(
                            ActivityFormularioConstraint.this,
                            (view, year, month, dayOfMonth) -> {
                                String dataEscolhida = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                                edData.setText(dataEscolhida);
                            }, ano,mes,dia);
            datePickerDialog.show();

        });

    }
}