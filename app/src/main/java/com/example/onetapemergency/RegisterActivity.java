package com.example.onetapemergency;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class RegisterActivity extends AppCompatActivity {

    EditText etUserMobile, etEmergency1, etEmergency2, etEmergency3;
    Button btnRegister, btnSelectSound;

    MediaRecorder recorder;
    String filePath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Permission
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.RECORD_AUDIO},
                1);

        //  Link UI
        etUserMobile = findViewById(R.id.etUserMobile);
        etEmergency1 = findViewById(R.id.etEmergency1);
        etEmergency2 = findViewById(R.id.etEmergency2);
        etEmergency3 = findViewById(R.id.etEmergency3);
        btnRegister = findViewById(R.id.btnRegister);



        //  SharedPreferences
        SharedPreferences sp = getSharedPreferences("UserData", MODE_PRIVATE);

        //  If already registered → go to Main
        if (sp.getBoolean("isRegistered", false)) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }

        // Register Button
        btnRegister.setOnClickListener(v -> {

            String mobile = etUserMobile.getText().toString();
            String em1 = etEmergency1.getText().toString();
            String em2 = etEmergency2.getText().toString();
            String em3 = etEmergency3.getText().toString();

            if (mobile.isEmpty() || em1.isEmpty() || em2.isEmpty()) {
                Toast.makeText(this, "Fill all fields ", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences.Editor editor = sp.edit();
            editor.putString("mobile", mobile);
            editor.putString("emergency1", em1);
            editor.putString("emergency2", em2);
            editor.putString("emergency3", em3);
            editor.putBoolean("isRegistered", true);
            editor.apply();

            Toast.makeText(this, "Registered Successfully ", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, MainActivity.class));
            finish();
        });


    }
}