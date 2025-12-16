package com.example.listveiwofminiapplications;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatriceActivity extends AppCompatActivity {
    EditText ecran;
    double chiffre1 = 0;
    String operation = "";
    boolean isNewOp = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculatrice);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            finish();
        });
        ecran = findViewById(R.id.resultat);
        int[] numberIds = {R.id.button0,R.id.button1,R.id.button2,R.id.button3,R.id.button4,R.id.button5,R.id.button6,
                R.id.button7,R.id.button8,R.id.button9,R.id.buttonPoint};

        for (int id : numberIds) {
            setNumberListener(id);
        };

        int[] opIds = {
                R.id.buttonPlus, R.id.buttonMoins, R.id.buttonMul, R.id.buttonDiv
        };

        for(int id : opIds){
            setOperationListener(id);
        };

        Button btnEgal = findViewById(R.id.ButtonEgal);
        btnEgal.setOnClickListener(v -> {
            calculer();
        });

        Button btnC = findViewById(R.id.buttonC);
        btnC.setOnClickListener(v->{
            ecran.setText("");
            chiffre1 = 0;
            operation = "";
            isNewOp = true;
        });
    }
    private void setNumberListener(int id){
        Button btn = findViewById(id);
        btn.setOnClickListener(v->{
            if(isNewOp){
                ecran.setText("");
            }
            isNewOp = false;
            String chiffreActuel = ((Button) v).getText().toString();
            String ecranText = ecran.getText().toString();
            if(chiffreActuel.equals(".")){
                if(ecranText.contains(".")){
                    return;
                }
            }
            ecran.setText(ecranText + chiffreActuel);
        });
    }
    private void setOperationListener(int id){
        Button btn = findViewById(id);
        btn.setOnClickListener(v -> {
            String text = ecran.getText().toString();
            if(!text.isEmpty()){
                chiffre1 = Double.parseDouble(text);
            }
            operation = ((Button) v).getText().toString();
            isNewOp = true;
        });
    }
    private void calculer(){
        String text = ecran.getText().toString();
        if(text.isEmpty()){
            return;
        }
        double chiffre2 = Double.parseDouble(text);
        double resultat = 0;
        switch (operation){
            case "+" :
                resultat = chiffre1 + chiffre2;
                break;
            case "-" :
                resultat = chiffre1 - chiffre2;
                break;
            case "*" :
                resultat = chiffre1 * chiffre2;
                break;
            case "/" :
                if(chiffre2 != 0) {
                    resultat = chiffre1 / chiffre2;
                }else{
                    ecran.setText("Math error");
                    return;
                }
                break;
            default:
                break;
        }
        ecran.setText(String.valueOf(resultat));
        isNewOp = true;
    }
}