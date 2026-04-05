package ru.ok.android.webrtc.di;

import ru.ok.android.webrtc.stat.data.FirstDataStat;
import ru.ok.android.webrtc.stat.data.FirstDataStatCallParticipantsListener;

/* JADX INFO: loaded from: classes5.dex */
public interface FirstDataStatModule {
    FirstDataStat getFirstDataStat();

    FirstDataStatCallParticipantsListener getFirstDataStatCallParticipantsListener();
}
