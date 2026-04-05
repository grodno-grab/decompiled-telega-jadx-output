package ru.ok.android.webrtc.stat.call.methods.eventual;

import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;

/* JADX INFO: loaded from: classes5.dex */
public interface CallEventualStatSender {
    static /* synthetic */ void send$default(CallEventualStatSender callEventualStatSender, String str, EventItemValue eventItemValue, EventItemsMap eventItemsMap, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: send");
        }
        if ((i & 2) != 0) {
            eventItemValue = null;
        }
        if ((i & 4) != 0) {
            eventItemsMap = new EventItemsMap();
        }
        callEventualStatSender.send(str, eventItemValue, eventItemsMap);
    }

    void notifyCallEnded();

    void send(String str, EventItemValue eventItemValue, EventItemsMap eventItemsMap);
}
