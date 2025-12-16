package com.example.listveiwofminiapplications;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class Bluetooth extends AppCompatActivity {

    BluetoothAdapter bluetoothAdapter;
    TextView txtStatus;
    Button btnToggle, btnScan;
    ListView listDevices;

    ArrayList<String> deviceList;
    ArrayAdapter<String> adapter;

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bluetooth);

        txtStatus = findViewById(R.id.txtStatus);
        btnToggle = findViewById(R.id.btnToggle);
        btnScan = findViewById(R.id.btnScan);
        listDevices = findViewById(R.id.listDevices);

        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

        deviceList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, deviceList);
        listDevices.setAdapter(adapter);

        if (bluetoothAdapter == null) {
            txtStatus.setText("Bluetooth non disponible");
            return;
        }

        updateStatus();

        // ON / OFF
        btnToggle.setOnClickListener(v -> {
            if (bluetoothAdapter.isEnabled()) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                    return;
                }
                bluetoothAdapter.disable();
            } else {
                startActivity(new Intent(
                        BluetoothAdapter.ACTION_REQUEST_ENABLE));
            }
            updateStatus();
        });

        // SCAN
        btnScan.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.BLUETOOTH_SCAN)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.BLUETOOTH_SCAN},
                        1);
                return;
            }

            deviceList.clear();
            adapter.notifyDataSetChanged();

            bluetoothAdapter.startDiscovery();
            Toast.makeText(this,
                    "Scan en cours...", Toast.LENGTH_SHORT).show();
        });

        // Receiver
        registerReceiver(receiver,
                new IntentFilter(BluetoothDevice.ACTION_FOUND));
    }

    private void updateStatus() {
        txtStatus.setText(
                bluetoothAdapter.isEnabled()
                        ? "Bluetooth : ACTIVÉ"
                        : "Bluetooth : DÉSACTIVÉ"
        );
    }

    BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (BluetoothDevice.ACTION_FOUND.equals(intent.getAction())) {

                if (ActivityCompat.checkSelfPermission(
                        context, Manifest.permission.BLUETOOTH_CONNECT)
                        != PackageManager.PERMISSION_GRANTED) {
                    return;
                }

                BluetoothDevice device =
                        intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);

                assert device != null;
                String name = device.getName();
                if (name == null) name = "Appareil inconnu";

                deviceList.add(name);
                adapter.notifyDataSetChanged();
            }
        }
    };


    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(receiver);
    }
}
