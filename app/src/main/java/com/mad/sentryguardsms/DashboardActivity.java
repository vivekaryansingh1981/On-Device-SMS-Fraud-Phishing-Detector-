package com.mad.sentryguardsms;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private ImageView dashboardShield;
    private TextView textShieldedCount;
    private TextView textBlockedCount;
    private LinearLayout cardShielded, cardBlocked;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. Initialize Views
        dashboardShield = findViewById(R.id.dashboardShield);
        textShieldedCount = findViewById(R.id.textShieldedCount);
        textBlockedCount = findViewById(R.id.textBlockedCount);

        // Link the individual cards using the IDs from our updated XML
        cardShielded = findViewById(R.id.cardShieldedContainer);
        cardBlocked = findViewById(R.id.cardBlockedContainer);

        // 2. Start Animations
        startShieldAnimation();

        // 3. Set Click Listeners to navigate to Screen 4 (Threat Log)
        // We set it on both cards so clicking either side opens the log
        cardShielded.setOnClickListener(v -> openThreatLog());
        cardBlocked.setOnClickListener(v -> openThreatLog());
    }

    private void openThreatLog() {
        Intent intent = new Intent(DashboardActivity.this, ThreatLogActivity.class);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Always refresh numbers when returning to this screen
        updateLiveStats();
    }

    private void updateLiveStats() {
        // Run database queries
        SentryDatabase db = SentryDatabase.getInstance(this);
        int totalScanned = db.smsDao().getTotalScannedCount();
        int totalBlocked = db.smsDao().getBlockedThreatCount();

        // Update the UI text
        textShieldedCount.setText(String.valueOf(totalScanned));
        textBlockedCount.setText(String.valueOf(totalBlocked));
    }

    private void startShieldAnimation() {
        // Breathing effect logic
        PropertyValuesHolder scaleX = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.05f);
        PropertyValuesHolder scaleY = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.05f);
        PropertyValuesHolder alpha = PropertyValuesHolder.ofFloat("alpha", 0.7f, 1.0f);

        ObjectAnimator animator = ObjectAnimator.ofPropertyValuesHolder(dashboardShield, scaleX, scaleY, alpha);
        animator.setDuration(1500);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);
        animator.start();
    }
}