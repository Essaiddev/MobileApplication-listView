package com.example.listveiwofminiapplications;

import android.os.Bundle;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NumberPickerActivity extends AppCompatActivity {
    NumberPicker nbrPicker;
    Button backBtn , envoyerBtn;
    TextView choix;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_number_picker);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        nbrPicker = (NumberPicker) findViewById(R.id.nbrPicker);
        backBtn = (Button) findViewById(R.id.btnBack);
        envoyerBtn = (Button) findViewById(R.id.btnEnvoyer);
        choix = (TextView) findViewById(R.id.choix);
        backBtn.setOnClickListener(v->{
            finish();
        });
        nbrPicker.setMaxValue(10);
        nbrPicker.setMinValue(0);
        nbrPicker.setValue(5);
        nbrPicker.setWrapSelectorWheel(true);
        envoyerBtn.setOnClickListener(v->{
            choix.setText("Votre choix est " + nbrPicker.getValue());
        });
    }
}