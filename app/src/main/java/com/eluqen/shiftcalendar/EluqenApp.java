package com.eluqen.shiftcalendar;

import android.app.Application;
import com.eluqen.shiftcalendar.data.StorageIdentity;
import com.eluqen.shiftcalendar.ui.AppTheme;

public final class EluqenApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        try {
            StorageIdentity.migrateLegacyStorage(this);
        } catch (Throwable ignored) {
            // Never crash app startup due to legacy migration issues.
        }
        try {
            com.eluqen.shiftcalendar.data.AppDatabase.get(this).ensureManaOnlyDefault();
        } catch (Throwable ignored) {
            // Keep app launch resilient; DB will still be usable.
        }
        AppTheme.apply(this);
    }
}
