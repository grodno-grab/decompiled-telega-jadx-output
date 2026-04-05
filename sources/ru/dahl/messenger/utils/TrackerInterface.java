package ru.dahl.messenger.utils;

import android.app.Application;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TrackerInterface.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface TrackerInterface {
    void initTracker(String str, Application application);

    void setUserId(String str);

    void trackEvent(String str);

    void trackEvent(String str, Map<String, String> map);

    void trackLoginEvent(String str);

    void trackMessageEvent(String str, int i, HashMap<String, String> map);
}
