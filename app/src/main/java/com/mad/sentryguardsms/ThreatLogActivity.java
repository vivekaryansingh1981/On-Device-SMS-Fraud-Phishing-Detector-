package com.mad.sentryguardsms;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ThreatLogActivity extends AppCompatActivity {

    private RecyclerView recyclerViewLogs;
    private SmsLogAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_threat_log);

        recyclerViewLogs = findViewById(R.id.recyclerViewLogs);
        recyclerViewLogs.setLayoutManager(new LinearLayoutManager(this));

        // 1. Fetch the data from the Room Database
        SentryDatabase db = SentryDatabase.getInstance(this);
        List<SmsLog> allLogs = db.smsDao().getAllLogs();

        // 2. Set up the adapter with the data
        adapter = new SmsLogAdapter(allLogs);
        recyclerViewLogs.setAdapter(adapter);
    }
}