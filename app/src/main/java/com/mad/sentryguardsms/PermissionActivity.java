package com.mad.sentryguardsms;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class PermissionActivity extends AppCompatActivity {

    private Button btnGrantPermissions;

    // Modern way to request multiple permissions
    private final ActivityResultLauncher<String[]> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
                Boolean receiveGranted = result.getOrDefault(Manifest.permission.RECEIVE_SMS, false);
                Boolean readGranted = result.getOrDefault(Manifest.permission.READ_SMS, false);

                if (receiveGranted != null && receiveGranted && readGranted != null && readGranted) {
                    // Both permissions granted! Move to Dashboard
                    navigateToDashboard();
                } else {
                    // Permission denied by user
                    Toast.makeText(this, "Permissions are required to protect your device.", Toast.LENGTH_LONG).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Check if we already have permissions before rendering the screen
        if (hasPermissions()) {
            navigateToDashboard();
            return; // Stop rendering this activity
        }

        // 2. If no permissions, set up the UI
        setContentView(R.layout.activity_permission);

        btnGrantPermissions = findViewById(R.id.btnGrantPermissions);

        // 3. Handle button click
        btnGrantPermissions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Launch the system permission dialog for both permissions
                requestPermissionLauncher.launch(new String[]{
                        Manifest.permission.RECEIVE_SMS,
                        Manifest.permission.READ_SMS
                });
            }
        });
    }

    // Helper method to check current permission status
    private boolean hasPermissions() {
        boolean hasReceiveSms = ContextCompat.checkSelfPermission(
                this, Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED;
        boolean hasReadSms = ContextCompat.checkSelfPermission(
                this, Manifest.permission.READ_SMS) == PackageManager.PERMISSION_GRANTED;

        return hasReceiveSms && hasReadSms;
    }

    // Helper method to navigate to the next screen
    private void navigateToDashboard() {
        Intent intent = new Intent(PermissionActivity.this, DashboardActivity.class);
        startActivity(intent);
        finish(); // Remove PermissionActivity from backstack
    }
}