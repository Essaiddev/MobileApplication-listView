package com.example.listveiwofminiapplications;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConvertisseurActivity extends AppCompatActivity {

    EditText montant;
    TextView Usd, Euro, Dh;
    Button btnConvert, btnReset;

    final double dhToUsd = 0.10;
    final double dhToEuro = 0.092;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_convertisseur);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            finish();
        });
        montant = findViewById(R.id.montant);
        Usd = findViewById(R.id.usd);
        Euro = findViewById(R.id.euro);
        Dh = findViewById(R.id.dh);

        btnConvert = findViewById(R.id.btn_convert);
        btnReset = findViewById(R.id.btn_reset);

        btnConvert.setOnClickListener(v -> {
            String montantStr = montant.getText().toString();
            if (montantStr.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer un montant", Toast.LENGTH_SHORT).show();
                return;
            }
            double montantDh = Double.parseDouble(montantStr);
            double resultatUsd = montantDh * dhToUsd;
            double resultatEuro = montantDh * dhToEuro;
            Usd.setText("USD: " + String.format("%.2f $", resultatUsd));
            Euro.setText("Euro: " + String.format("%.2f €", resultatEuro));
            Dh.setText("Dirhams: " + String.format("%.2f DH", montantDh));
        });
        btnReset.setOnClickListener(v -> {
            montant.setText("");
            Usd.setText("USD: ");
            Euro.setText("Euro: ");
            Dh.setText("Dirhams: ");
        });
    }
}