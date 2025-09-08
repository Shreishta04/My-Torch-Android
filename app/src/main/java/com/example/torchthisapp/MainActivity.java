package com.example.torchthisapp;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btn;
    private Boolean torchOn = false;
    private CameraManager cameraManager;
    private String cameraId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn = findViewById(R.id.Btn);
        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);

        if (cameraManager != null) {
            try {
                cameraId = cameraManager.getCameraIdList()[0];
            } catch (Exception e) {
                Toast.makeText(MainActivity.this,"Unable to access Flash", Toast.LENGTH_SHORT).show();
            }
        }

        btn.setOnClickListener(view -> torchControls());

    }

    private void torchControls() {
        try {
            torchOn = !torchOn;
            cameraManager.setTorchMode(cameraId, torchOn);

            if (torchOn) {
                btn.setText("Off Torch");
            } else {
                btn.setText("On Torch");
            }

        } catch (CameraAccessException e) {
            Toast.makeText(MainActivity.this,"Unable to access Flash", Toast.LENGTH_SHORT).show();
        }
    }
}