package com.example.listveiwofminiapplications;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PerimetreActivity extends AppCompatActivity {
    Button btn , btnBack;
    EditText rayon;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_perimetre);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            finish();
        });
        btn = (Button) findViewById(R.id.calcule);
        rayon = (EditText) findViewById(R.id.rayon);
        btn.setOnClickListener(v -> {
           float ryn = Float.parseFloat(rayon.getText().toString());
           double perimetre = 2*3.14*ryn;
           Toast.makeText(this, "Le périmètre de cercle est : " + perimetre, Toast.LENGTH_LONG).show();
        });
    }
}