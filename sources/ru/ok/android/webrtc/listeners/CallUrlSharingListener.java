package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.urlsharing.SignalingUrlSharingInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface CallUrlSharingListener {

    public static final class UrlSharingState {
        public final SessionRoomId a;
        public final SignalingUrlSharingInfo b;

        public UrlSharingState(SessionRoomId roomId, SignalingUrlSharingInfo signalingUrlSharingInfo) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            this.a = roomId;
            this.b = signalingUrlSharingInfo;
        }

        public final SignalingUrlSharingInfo getInfo() {
            return this.b;
        }

        public final SessionRoomId getRoomId() {
            return this.a;
        }
    }

    void onUrlSharingInfoUpdated(UrlSharingState urlSharingState);
}
