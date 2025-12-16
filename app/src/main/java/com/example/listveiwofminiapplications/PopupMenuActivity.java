package com.example.listveiwofminiapplications;

import android.os.Bundle;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PopupMenuActivity extends AppCompatActivity {
    Button backBtn , showBtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_popup_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        backBtn = findViewById(R.id.btnBack);
        backBtn.setOnClickListener(v->{
            finish();
        });
        showBtn = findViewById(R.id.btnShowPopup);
        showBtn.setOnClickListener(v->{
            PopupMenu popup = new PopupMenu(this,v);
            popup.getMenu().add(0, 1, 0, "afficher");
            popup.getMenu().add(0, 2, 1, "setting");

            popup.setOnMenuItemClickListener(item->{
                String choice = item.getTitle().toString();
                Toast.makeText(this,"Votre choix est : " + choice, Toast.LENGTH_LONG).show();
                return true;
            });
            popup.show();
        });
    }
}