package ru.ok.android.webrtc.record;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.listeners.CallListeners;
import ru.ok.android.webrtc.listeners.CallRecordListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomRecordInfoListener;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.record.RecordInfoParser;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordInfo;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordStartEvent;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordStopEvent;

/* JADX INFO: loaded from: classes5.dex */
public final class CallRecordManager implements CallSessionRoomRecordInfoListener {
    public static final Companion Companion = new Companion(null);
    public final RecordInfoParser a;
    public final CallListeners b;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public CallRecordManager(RecordInfoParser recordInfoParser, CallListeners callListeners) {
        Intrinsics.checkNotNullParameter(recordInfoParser, "recordInfoParser");
        Intrinsics.checkNotNullParameter(callListeners, "callListeners");
        this.a = recordInfoParser;
        this.b = callListeners;
        callListeners.addSessionRoomRecordInfoListener(this);
    }

    public final void handleRecordInfoOnConnection(JSONObject conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        SignalingRecordInfo recordInfoFromParent$default = RecordInfoParser.parseRecordInfoFromParent$default(this.a, conversation, null, 2, null);
        if (recordInfoFromParent$default == null) {
            return;
        }
        this.b.getRecordProxy().onRecordStarted(new CallRecordListener.RecordStartInfo(SessionRoomId.MainCall.INSTANCE, CallRecordDescriptionKt.toCallRecordDescription(recordInfoFromParent$default)));
    }

    public final void handleStartRecord(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        SignalingRecordStartEvent startNotification = this.a.parseStartNotification(notification);
        if (startNotification == null) {
            return;
        }
        this.b.getRecordProxy().onRecordStarted(new CallRecordListener.RecordStartInfo(startNotification.getSessionRoomId(), CallRecordDescriptionKt.toCallRecordDescription(startNotification.getRecordInfo())));
    }

    public final void handleStopRecord(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        SignalingRecordStopEvent stopNotification = this.a.parseStopNotification(notification);
        if (stopNotification == null) {
            return;
        }
        this.b.getRecordProxy().onRecordStopped(new CallRecordListener.RecordStopInfo(stopNotification.getSessionRoomId(), stopNotification.getParticipant()));
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomRecordInfoListener
    public void onSessionRoomRecordInfo(CallSessionRoomRecordInfoListener.SessionRoomRecordInfoState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getRecordInfo() == null) {
            this.b.getRecordProxy().onRecordStopped(new CallRecordListener.RecordStopInfo(state.getSessionRoomId(), null));
        } else {
            this.b.getRecordProxy().onRecordStarted(new CallRecordListener.RecordStartInfo(state.getSessionRoomId(), CallRecordDescriptionKt.toCallRecordDescription(state.getRecordInfo())));
        }
    }
}
