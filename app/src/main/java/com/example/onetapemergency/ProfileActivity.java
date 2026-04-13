package com.example.onetapemergency;

import android.Manifest;
import android.content.SharedPreferences;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class ProfileActivity extends AppCompatActivity {

    EditText etEmergency1, etEmergency2, etEmergency3;
    Button btnSave, btnChangeSound;

    MediaRecorder recorder;
    String filePath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        //  Permission
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.RECORD_AUDIO},
                1);

        //  Link UI
        etEmergency1 = findViewById(R.id.etEdit1);
        etEmergency2 = findViewById(R.id.etEdit2);
        etEmergency3 = findViewById(R.id.etEdit3);
        btnSave = findViewById(R.id.btnSave);

        //  Load saved data
        SharedPreferences sp = getSharedPreferences("UserData", MODE_PRIVATE);
        etEmergency1.setText(sp.getString("emergency1", ""));
        etEmergency2.setText(sp.getString("emergency2", ""));
        etEmergency3.setText(sp.getString("emergency3", ""));

        //  Save button
        btnSave.setOnClickListener(v -> {
            SharedPreferences.Editor editor = sp.edit();
            editor.putString("emergency1", etEmergency1.getText().toString());
            editor.putString("emergency2", etEmergency2.getText().toString());
            editor.putString("emergency3", etEmergency3.getText().toString());
            editor.apply();

            Toast.makeText(this, "Saved Successfully ", Toast.LENGTH_SHORT).show();
        });

    }
}