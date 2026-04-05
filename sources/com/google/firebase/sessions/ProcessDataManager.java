package com.google.firebase.sessions;

import java.util.Map;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: ProcessDataManager.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface ProcessDataManager {
    Map generateProcessDataMap();

    String getMyProcessName();

    boolean isColdStart(Map map);

    boolean isMyProcessStale(Map map);

    void onSessionGenerated();

    Map updateProcessDataMap(Map map);

    /* JADX INFO: compiled from: ProcessDataManager.kt */
    public static final class DefaultImpls {
        public static Map generateProcessDataMap(ProcessDataManager processDataManager) {
            return processDataManager.updateProcessDataMap(MapsKt.emptyMap());
        }
    }
}
