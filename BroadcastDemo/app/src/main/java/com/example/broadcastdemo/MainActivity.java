package com.example.broadcastdemo;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnSendBroadcast, btnRegister, btnUnregister;
    MyReceiver myReceiver;
    boolean isRegistered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myReceiver = new MyReceiver();

        // Auto register when app starts
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_POWER_CONNECTED);
        filter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        filter.addAction("com.example.broadcastdemo.CUSTOM_BROADCAST");
        registerReceiver(myReceiver, filter, Context.RECEIVER_EXPORTED);
        isRegistered = true;
        Toast.makeText(this, "Receiver Registered", Toast.LENGTH_SHORT).show();

        btnSendBroadcast = findViewById(R.id.btnSendBroadcast);
        btnRegister = findViewById(R.id.btnRegister);
        btnUnregister = findViewById(R.id.btnUnregister);

        // Send Custom Broadcast
        btnSendBroadcast.setOnClickListener(v -> {
            Intent intent = new Intent("com.example.broadcastdemo.CUSTOM_BROADCAST");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
        });

        // Register Receiver manually
        btnRegister.setOnClickListener(v -> {
            if (!isRegistered) {
                IntentFilter filter2 = new IntentFilter();
                filter2.addAction(Intent.ACTION_POWER_CONNECTED);
                filter2.addAction(Intent.ACTION_POWER_DISCONNECTED);
                filter2.addAction("com.example.broadcastdemo.CUSTOM_BROADCAST");
                registerReceiver(myReceiver, filter2, Context.RECEIVER_EXPORTED);
                isRegistered = true;
                Toast.makeText(this, "Receiver Registered", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Already Registered", Toast.LENGTH_SHORT).show();
            }
        });

        // Unregister Receiver
        btnUnregister.setOnClickListener(v -> {
            if (isRegistered) {
                unregisterReceiver(myReceiver);
                isRegistered = false;
                Toast.makeText(this, "Receiver Unregistered", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Not Registered Yet", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isRegistered) {
            unregisterReceiver(myReceiver);
        }
    }
}