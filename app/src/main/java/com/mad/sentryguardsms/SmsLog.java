package com.mad.sentryguardsms;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sms_logs")
public class SmsLog {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String sender;
    public String messageBody;
    public long timestamp;
    public boolean isThreat; // true if flagged by our engine, false if safe
    public String threatType; // e.g., "Phishing", "Spam", "Safe"

    // Constructor
    public SmsLog(String sender, String messageBody, long timestamp, boolean isThreat, String threatType) {
        this.sender = sender;
        this.messageBody = messageBody;
        this.timestamp = timestamp;
        this.isThreat = isThreat;
        this.threatType = threatType;
    }
}