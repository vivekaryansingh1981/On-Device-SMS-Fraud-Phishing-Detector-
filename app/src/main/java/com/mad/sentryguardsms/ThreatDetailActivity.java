package com.mad.sentryguardsms;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ThreatDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_threat_detail);

        TextView senderTv = findViewById(R.id.detailSender);
        TextView bodyTv = findViewById(R.id.detailBody);
        TextView analysisTv = findViewById(R.id.analysisText);
        Button dismissBtn = findViewById(R.id.btnDismiss);

        // Get data from the Intent
        String sender = getIntent().getStringExtra("sender");
        String body = getIntent().getStringExtra("body");
        boolean isThreat = getIntent().getBooleanExtra("isThreat", false);

        senderTv.setText(sender);
        bodyTv.setText(body);

        if (!isThreat) {
            analysisTv.setText("This message was analyzed and found to be safe.");
            dismissBtn.setText("BACK TO LOG");
            dismissBtn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.primary_teal)));
        }

        dismissBtn.setOnClickListener(v -> finish());
    }
}