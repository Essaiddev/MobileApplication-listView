package com.example.listveiwofminiapplications;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    ListView mylistView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mylistView = findViewById(R.id.MylistView);
        ArrayList<HashMap<String,String>> listItem = new ArrayList<>();
        HashMap<String,String> map = new HashMap<>();
        map.put("titre","calculatrice");
        map.put("desc","simple perfomante calculatrice");
        map.put("img",String.valueOf(R.drawable.calcu_icon));
        listItem.add(map);
        map = new HashMap<>();
        map.put("titre","conertisseur");
        map.put("desc","simple convertisseur de dh vers euro et dollar");
        map.put("img",String.valueOf(R.drawable.convertisseur));
        listItem.add(map);
        map = new HashMap<>();
        map.put("titre","EnvoyerSms");
        map.put("desc","envoyer votre message facilement");
        map.put("img",String.valueOf(R.drawable.sms));
        listItem.add(map);
        map = new HashMap<>();
        map.put("titre","Calcule de périmètre");
        map.put("desc","Calculez le périmètre de cercle facilement");
        map.put("img",String.valueOf(R.drawable.perimetre));
        listItem.add(map);
        map = new HashMap<>();
        map.put("titre","Popup Menu");
        map.put("desc","simple popup menu");
        map.put("img",String.valueOf(R.drawable.popup));
        listItem.add(map);
        map = new HashMap<>();
        map.put("titre","Wifi");
        map.put("desc","Wifi information");
        map.put("img",String.valueOf(R.drawable.wifi2));
        listItem.add(map);
        map = new HashMap<>();
        map.put("titre","NumberPicker");
        map.put("desc","NumberPicker Menu");
        map.put("img",String.valueOf(R.drawable.nbrpicker));
        listItem.add(map);
        map = new HashMap<>();
        map.put("titre","ActionBar");
        map.put("desc","Simple actionBar");
        map.put("img",String.valueOf(R.drawable.actionbar));
        listItem.add(map);
        map.put("titre","Bleutooth");
        map.put("desc","Simple Bleutooth");

        listItem.add(map);
        SimpleAdapter adapter = new SimpleAdapter(this.getBaseContext()
                ,listItem
                ,R.layout.list_item
                ,new String[] {"img","titre","desc"}
                ,new int[] {R.id.img,R.id.titre,R.id.desc});
        mylistView.setAdapter(adapter);
        mylistView.setOnItemClickListener((parent,view,position,id)->{
            Intent intent = null;
            switch (position){
                case 0 :
                    intent = new Intent(MainActivity.this,CalculatriceActivity.class);
                    break;
                case 1 :
                    intent = new Intent(MainActivity.this,ConvertisseurActivity.class);
                    break;
                case 2 :
                    intent = new Intent(MainActivity.this, SmsActivity.class);
                    break;
                case 3 :
                    intent = new Intent(MainActivity.this,PerimetreActivity.class);
                    break;
                case 4 :
                    intent = new Intent(MainActivity.this,PopupMenuActivity.class);
                    break;
                case 5 :
                    intent = new Intent(MainActivity.this, Wifi.class);
                    break;
                case 6 :
                    intent = new Intent(MainActivity.this,NumberPickerActivity.class);
                    break;
                case 7 :
                    intent = new Intent(MainActivity.this,BarMenu.class);
                    break;
                case 8 :
                    intent = new Intent(MainActivity.this,Bluetooth.class);
                    break;
                default:
                    break;
            }
            if(intent != null){
                startActivity(intent);
            }
        });
    }
}