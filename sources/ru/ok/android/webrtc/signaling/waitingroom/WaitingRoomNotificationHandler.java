package ru.ok.android.webrtc.signaling.waitingroom;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.chatroom.CallWaitingRoomEvent;
import ru.ok.android.webrtc.listeners.CallWaitingRoomListener;

/* JADX INFO: loaded from: classes5.dex */
public final class WaitingRoomNotificationHandler {
    public final WaitingRoomNotificationParser a;
    public final CallWaitingRoomListener b;

    public WaitingRoomNotificationHandler(WaitingRoomNotificationParser waitingRoomNotificationParser, CallWaitingRoomListener waitingRoomListener) {
        Intrinsics.checkNotNullParameter(waitingRoomNotificationParser, "waitingRoomNotificationParser");
        Intrinsics.checkNotNullParameter(waitingRoomListener, "waitingRoomListener");
        this.a = waitingRoomNotificationParser;
        this.b = waitingRoomListener;
    }

    public final void handleChatRoomUpdated(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        CallWaitingRoomEvent chatRoomUpdated = this.a.parseChatRoomUpdated(notification);
        if (chatRoomUpdated != null) {
            if (chatRoomUpdated instanceof CallWaitingRoomEvent.Attendee) {
                this.b.onAttendee((CallWaitingRoomEvent.Attendee) chatRoomUpdated);
            } else if (chatRoomUpdated instanceof CallWaitingRoomEvent.Feedback) {
                this.b.onFeedback((CallWaitingRoomEvent.Feedback) chatRoomUpdated);
            } else if (chatRoomUpdated instanceof CallWaitingRoomEvent.HandUp) {
                this.b.onHandUp((CallWaitingRoomEvent.HandUp) chatRoomUpdated);
            }
        }
    }

    public final void handlePromotionApproved(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        CallWaitingRoomEvent.PromotionApproved promotionApproved = this.a.parsePromotionApproved(notification);
        if (promotionApproved != null) {
            this.b.onPromotionUpdated(promotionApproved);
        }
    }
}
