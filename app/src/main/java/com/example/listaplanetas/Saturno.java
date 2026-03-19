package com.example.listaplanetas;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Saturno extends AppCompatActivity {

    private TextView textViewSaturno;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_saturno);

        textViewSaturno = findViewById(R.id.textoViewSaturno);
        textViewSaturno.setText("Saturno");
    }
}