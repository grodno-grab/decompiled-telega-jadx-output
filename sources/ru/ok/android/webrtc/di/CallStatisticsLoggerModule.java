package ru.ok.android.webrtc.di;

import ru.ok.android.webrtc.stat.call.CallStatisticsLogger;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: loaded from: classes5.dex */
public interface CallStatisticsLoggerModule {
    CallEventualStatSender getCallEventualStatSender();

    CallStatisticsLogger getCallStatisticsLogger();
}
