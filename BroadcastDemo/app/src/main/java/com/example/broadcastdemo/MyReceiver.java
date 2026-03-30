package com.example.broadcastdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String action = intent.getAction();

        if (action.equals(Intent.ACTION_POWER_CONNECTED)) {
            Toast.makeText(context,
                    "Power Connected!",
                    Toast.LENGTH_LONG).show();
        } else if (action.equals(Intent.ACTION_POWER_DISCONNECTED)) {
            Toast.makeText(context,
                    "Power Disconnected!",
                    Toast.LENGTH_LONG).show();
        } else if (action.equals("com.example.broadcastdemo.CUSTOM_BROADCAST")) {
            Toast.makeText(context,
                    "Custom Broadcast Received!",
                    Toast.LENGTH_LONG).show();
        }
    }
}