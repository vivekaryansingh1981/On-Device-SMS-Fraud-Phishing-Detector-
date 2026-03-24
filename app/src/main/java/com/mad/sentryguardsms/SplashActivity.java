package com.mad.sentryguardsms;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // 1. Install the modern Splash Screen API BEFORE super.onCreate()
        // This handles the seamless transition from the Android system
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);

        // 2. Link to the XML layout we created (activity_main.xml)
        setContentView(R.layout.activity_splash);

        // 3. Add the pulsing animation to the shield logo
        ImageView shieldLogo = findViewById(R.id.splashLogo);
        if (shieldLogo != null) {
            ObjectAnimator pulseAnim = ObjectAnimator.ofFloat(shieldLogo, "alpha", 0.5f, 1f);
            pulseAnim.setDuration(1000); // 1-second pulse duration
            pulseAnim.setRepeatCount(ValueAnimator.INFINITE);
            pulseAnim.setRepeatMode(ValueAnimator.REVERSE);
            pulseAnim.start();
        }

        // 4. Keep the splash overlay visible for 2 seconds, then transition
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Transition to Screen 2: The Permission Guide
                Intent intent = new Intent(SplashActivity.this, PermissionActivity.class);
                startActivity(intent);

                // Call finish() so the user cannot navigate back to the Splash Screen
                finish();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}