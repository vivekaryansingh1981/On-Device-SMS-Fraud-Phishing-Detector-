package com.mad.sentryguardsms;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface SmsDao {

    // Insert a newly intercepted message into the database
    @Insert
    void insertLog(SmsLog log);

    // Get all logs to display on the Threat Log Screen (Screen 4)
    // Order by newest first
    @Query("SELECT * FROM sms_logs ORDER BY timestamp DESC")
    List<SmsLog> getAllLogs();

    // Get a count of total threats blocked (for the Dashboard Screen 3)
    @Query("SELECT COUNT(*) FROM sms_logs WHERE isThreat = 1")
    int getBlockedThreatCount();

    // Get a count of total messages scanned (for the Dashboard Screen 3)
    @Query("SELECT COUNT(*) FROM sms_logs")
    int getTotalScannedCount();
}