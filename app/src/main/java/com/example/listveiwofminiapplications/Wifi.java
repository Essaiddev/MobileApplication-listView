package com.example.listveiwofminiapplications;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.text.format.Formatter;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class Wifi extends AppCompatActivity {
    WifiManager wifiManager;
    Switch switchWifi;
    TextView textInfo;
    Button btnScan,btnBack;
    ListView wifiList;
    ArrayAdapter<String> adapter;
    ArrayList<String> arrayList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_wifi);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            finish();
        });
        switchWifi = findViewById(R.id.switchWifi);
        textInfo = findViewById(R.id.textInfo);
        btnScan = findViewById(R.id.btnScan);
        wifiList = findViewById(R.id.wifiList);

        wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
        checkWifiStatus();

        arrayList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, arrayList);
        wifiList.setAdapter(adapter);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
            }
        }

        switchWifi.setOnClickListener(v -> {
            if (wifiManager.isWifiEnabled()) {
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
                    wifiManager.setWifiEnabled(false);
                } else {
                    Toast.makeText(this, "Utilisez les paramètres du téléphone pour la désactivation (Android 10+)", Toast.LENGTH_SHORT).show();
                }
            } else {
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
                    wifiManager.setWifiEnabled(true);
                } else {
                    Toast.makeText(this, "Utilisez les paramètres du téléphone pour l'activation (Android 10+)", Toast.LENGTH_SHORT).show();
                }
            }
            checkWifiStatus();
        });

        btnScan.setOnClickListener(v -> {
            if (wifiManager.isWifiEnabled()) {
                scanWifi();
            } else {
                Toast.makeText(this, "activer le wifi pour le scan", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void checkWifiStatus() {
        if (wifiManager.isWifiEnabled()) {
            switchWifi.setChecked(true);
            switchWifi.setText("Wi-Fi: ON");

            WifiInfo info = wifiManager.getConnectionInfo();
            String ip = Formatter.formatIpAddress(info.getIpAddress());
            String ssid = info.getSSID();

            textInfo.setText("SSID: " + ssid + "\nIP: " + ip + "\nSpeed: " + info.getLinkSpeed() + " Mbps");
        } else {
            switchWifi.setChecked(false);
            switchWifi.setText("Wi-Fi: OFF");
            textInfo.setText("Wi-Fi Désactivé");
            arrayList.clear();
            adapter.notifyDataSetChanged();
        }
    }

    private void scanWifi() {
        Toast.makeText(this, "Scanning...", Toast.LENGTH_SHORT).show();
        registerReceiver(wifiReceiver, new IntentFilter(WifiManager.SCAN_RESULTS_AVAILABLE_ACTION));
        wifiManager.startScan();
    }

    BroadcastReceiver wifiReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            List<ScanResult> results = wifiManager.getScanResults();
            unregisterReceiver(this);

            arrayList.clear();
            for (ScanResult scanResult : results) {
                arrayList.add(scanResult.SSID + " (" + scanResult.level + " dBm)");
            }
            adapter.notifyDataSetChanged();
            Toast.makeText(context, "Scan Terminé: " + results.size() + " réseaux", Toast.LENGTH_SHORT).show();
        }
    };
}