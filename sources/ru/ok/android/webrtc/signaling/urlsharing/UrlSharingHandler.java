package ru.ok.android.webrtc.signaling.urlsharing;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.listeners.CallUrlSharingListener;
import ru.ok.android.webrtc.listeners.proxy.UrlSharingListenerProxy;

/* JADX INFO: loaded from: classes5.dex */
public final class UrlSharingHandler {
    public final UrlSharingListenerProxy a;
    public final UrlSharingParser b;

    public UrlSharingHandler(UrlSharingListenerProxy urlSharingListenerProxy, UrlSharingParser parser) {
        Intrinsics.checkNotNullParameter(urlSharingListenerProxy, "urlSharingListenerProxy");
        Intrinsics.checkNotNullParameter(parser, "parser");
        this.a = urlSharingListenerProxy;
        this.b = parser;
    }

    public final void handleUrlSharingInfoFromObject(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        RoomSignalingUrlSharingInfo roomUrlSharingInfoFromParent = this.b.parseRoomUrlSharingInfoFromParent(json);
        if (roomUrlSharingInfoFromParent == null) {
            return;
        }
        this.a.onUrlSharingInfoUpdated(new CallUrlSharingListener.UrlSharingState(roomUrlSharingInfoFromParent.getRoomId(), roomUrlSharingInfoFromParent.getUrl() != null ? new SignalingUrlSharingInfo(roomUrlSharingInfoFromParent.getInitiator(), roomUrlSharingInfoFromParent.getUrl()) : null));
    }

    public final void onInfoUpdated(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        RoomSignalingUrlSharingInfo roomUrlSharingInfo = this.b.parseRoomUrlSharingInfo(notification);
        if (roomUrlSharingInfo == null) {
            return;
        }
        this.a.onUrlSharingInfoUpdated(new CallUrlSharingListener.UrlSharingState(roomUrlSharingInfo.getRoomId(), roomUrlSharingInfo.getUrl() != null ? new SignalingUrlSharingInfo(roomUrlSharingInfo.getInitiator(), roomUrlSharingInfo.getUrl()) : null));
    }
}
