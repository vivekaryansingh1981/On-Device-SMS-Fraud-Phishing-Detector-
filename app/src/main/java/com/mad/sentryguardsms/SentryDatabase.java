package com.mad.sentryguardsms;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {SmsLog.class}, version = 1, exportSchema = false)
public abstract class SentryDatabase extends RoomDatabase {

    // Link the DAO
    public abstract SmsDao smsDao();

    // Create a Singleton instance
    private static volatile SentryDatabase INSTANCE;

    public static SentryDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (SentryDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    SentryDatabase.class, "sentry_guard_db")
                            // Allowing main thread queries for simplicity in development.
                            // In a production app, database calls should be on a background thread!
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}