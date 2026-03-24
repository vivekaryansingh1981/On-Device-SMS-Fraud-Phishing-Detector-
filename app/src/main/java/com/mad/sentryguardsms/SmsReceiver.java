package com.mad.sentryguardsms;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.util.Log;
import android.widget.Toast;

public class SmsReceiver extends BroadcastReceiver {

    private static final String TAG = "SentryGuard_Engine";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION.equals(intent.getAction())) {
            SmsMessage[] messages = Telephony.Sms.Intents.getMessagesFromIntent(intent);

            if (messages != null) {
                for (SmsMessage sms : messages) {
                    String sender = sms.getDisplayOriginatingAddress();
                    String messageBody = sms.getDisplayMessageBody();

                    Log.d(TAG, "Intercepted SMS from: " + sender);

                    // Pass the context so we can access the database
                    analyzeAndSaveMessage(context, sender, messageBody);
                }
            }
        }
    }

    private void analyzeAndSaveMessage(Context context, String sender, String messageBody) {
        String lowerCaseMsg = messageBody.toLowerCase();

        // Phase 1: Basic Regex / Keyword Scouting
        boolean hasSuspiciousKeywords = lowerCaseMsg.contains("kyc") ||
                lowerCaseMsg.contains("suspended") ||
                lowerCaseMsg.contains("urgent") ||
                lowerCaseMsg.contains("http");

        boolean isSuspiciousSender = sender != null && sender.matches("^[a-zA-Z]+-[a-zA-Z]+$");

        boolean isThreat = false;
        String threatType = "Safe";

        if (hasSuspiciousKeywords || isSuspiciousSender) {
            isThreat = true;
            threatType = "Phishing/Spam";
            Log.w(TAG, "🚨 THREAT DETECTED from " + sender);
            Toast.makeText(context, "SentryGuard Blocked a Threat!", Toast.LENGTH_SHORT).show();
        } else {
            Log.d(TAG, "✅ Message looks safe.");
        }

        // --- NEW: Save to Local Database ---

        // 1. Create the log object
        SmsLog newLog = new SmsLog(
                sender,
                messageBody,
                System.currentTimeMillis(), // Current time timestamp
                isThreat,
                threatType
        );

        // 2. Get the database instance
        SentryDatabase db = SentryDatabase.getInstance(context);

        // 3. Insert the log into the database
        db.smsDao().insertLog(newLog);

        Log.d(TAG, "💾 Message saved to SentryGuard Database.");
    }
}