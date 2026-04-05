package ru.ok.android.webrtc.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class PreferencesHelper {
    public final SharedPreferences a;

    public PreferencesHelper(Context context) {
        this.a = context.getSharedPreferences("webrtc-android-sdk-pref", 0);
    }

    public boolean containsEstimatedPerfIndex() {
        return this.a.contains("estimatedPerformanceIndex");
    }

    public int getEstimatedPerfIndex() {
        return this.a.getInt("estimatedPerformanceIndex", 0);
    }

    public long getLong(String str) {
        return this.a.getLong(str, 0L);
    }

    public void putEstimatedPerfIndex(int i) {
        this.a.edit().putInt("estimatedPerformanceIndex", i).apply();
    }

    public void putLong(String str, long j) {
        this.a.edit().putLong(str, j).apply();
    }
}
