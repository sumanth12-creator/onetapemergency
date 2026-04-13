package com.example.onetapemergency;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private int callIndex = 0;
    private String[] numbers;


    Button btnSOS, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSOS = findViewById(R.id.btnSOS);
        btnProfile = findViewById(R.id.btnProfile);

        // Request permissions
        ActivityCompat.requestPermissions(this, new String[]{
                Manifest.permission.SEND_SMS,
                Manifest.permission.CALL_PHONE
        }, 1);

        btnProfile.setOnClickListener(v -> {
            Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        //  SOS button
        btnSOS.setOnClickListener(v -> triggerSOS());
    }

    //  SOS FUNCTION
    private void triggerSOS() {

        Toast.makeText(this, "HELP Activated ", Toast.LENGTH_SHORT).show();

        String location = getLocationLink();
        String message = "EMERGENCY,iam in danger! I need help. My location: " + location;

        sendSMS(message);
        makeCall();
    }

    private void sendSMS(String message) {

        SharedPreferences sp = getSharedPreferences("UserData", MODE_PRIVATE);

        String[] numbers = new String[]{
                sp.getString("emergency1", ""),
                sp.getString("emergency2", ""),
                sp.getString("emergency3", "")
        };

        try {
            SmsManager sms = SmsManager.getDefault();

            for (String number : numbers) {

                if (!number.isEmpty()) {
                    sms.sendTextMessage(number, null, message, null, null);
                }
            }

            Toast.makeText(this, "SMS sent to all contacts", Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            Toast.makeText(this, "SMS failed", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private void makeCall() {

        SharedPreferences sp = getSharedPreferences("UserData", MODE_PRIVATE);

        numbers = new String[]{
                sp.getString("emergency1", ""),
                sp.getString("emergency2", ""),
                sp.getString("emergency3", "")
        };

        callIndex = 0;
        callNextNumber();
    }
    private void callNextNumber() {

        if (callIndex >= numbers.length) {
            Toast.makeText(this, "All numbers tried", Toast.LENGTH_LONG).show();
            return;
        }

        String number = numbers[callIndex];

        if (number.isEmpty()) {
            callIndex++;
            callNextNumber();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + number));

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                == PackageManager.PERMISSION_GRANTED) {

            startActivity(intent);

            Toast.makeText(this, "Calling: " + number, Toast.LENGTH_SHORT).show();

            callIndex++;

            new android.os.Handler().postDelayed(() -> {
                callNextNumber();
            }, 20000);

        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CALL_PHONE},
                    1);
        }
    }


    // LOCATION LINK (SIMPLE)
    private String getLocationLink() {
        return "https://maps.google.com/?q=16.3067,80.4365"; // test location
    }
}