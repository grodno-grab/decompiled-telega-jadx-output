package ru.ok.android.webrtc.asr;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.listeners.CallAsrListener;
import ru.ok.android.webrtc.listeners.CallListeners;
import ru.ok.android.webrtc.listeners.CallSessionRoomAsrRecordListener;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.asr.AsrParser;
import ru.ok.android.webrtc.signaling.asr.CallAsrInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class CallAsrRecordManager implements CallSessionRoomAsrRecordListener {
    public final AsrParser a;
    public final CallListeners b;

    public CallAsrRecordManager(AsrParser asrParser, CallListeners callListeners) {
        Intrinsics.checkNotNullParameter(asrParser, "asrParser");
        Intrinsics.checkNotNullParameter(callListeners, "callListeners");
        this.a = asrParser;
        this.b = callListeners;
        callListeners.addSessionRoomAsrRecordInfoListener(this);
    }

    public final void handleAsrRecordInfoOnConnection(JSONObject conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        CallAsrInfo recordInfoFromParent$default = AsrParser.parseRecordInfoFromParent$default(this.a, conversation, null, 2, null);
        if (recordInfoFromParent$default == null) {
            return;
        }
        this.b.getAsrListenerProxy().onAsrRecordStarted(new CallAsrListener.AsrRecordStartInfo(SessionRoomId.MainCall.INSTANCE, recordInfoFromParent$default));
    }

    public final void handleStartAsrRecord(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        AsrParser.StartAsrRecord startNotification = this.a.parseStartNotification(notification);
        if (startNotification == null) {
            return;
        }
        this.b.getAsrListenerProxy().onAsrRecordStarted(new CallAsrListener.AsrRecordStartInfo(startNotification.component1(), startNotification.component2()));
    }

    public final void handleStopAsrRecord(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        AsrParser.StopAsrRecord stopNotification = this.a.parseStopNotification(notification);
        if (stopNotification == null) {
            return;
        }
        this.b.getAsrListenerProxy().onAsrRecordStopped(new CallAsrListener.AsrRecordStopInfo(stopNotification.component1()));
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomAsrRecordListener
    public void onSessionRoomAsrRecordInfo(CallSessionRoomAsrRecordListener.SessionRoomAsrRecordState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        CallAsrInfo callAsrInfo = state.getCallAsrInfo();
        if (callAsrInfo == null) {
            this.b.getAsrListenerProxy().onAsrRecordStopped(new CallAsrListener.AsrRecordStopInfo(state.getSessionRoomId()));
        } else {
            this.b.getAsrListenerProxy().onAsrRecordStarted(new CallAsrListener.AsrRecordStartInfo(state.getSessionRoomId(), callAsrInfo));
        }
    }
}
