package ru.ok.android.webrtc.signaling.contactcall;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.listeners.CallContactCallListener;
import ru.ok.android.webrtc.listeners.proxy.ContactCallListenerProxy;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.signaling.contactcall.event.SignalingDecorativeIdChangedEvent;

/* JADX INFO: loaded from: classes5.dex */
public final class ContactCallNotificationHandler {
    public final CallParticipants a;
    public final ContactCallParser b;
    public final ContactCallListenerProxy c;

    public ContactCallNotificationHandler(CallParticipants callParticipants, ContactCallParser contactCallParser, ContactCallListenerProxy contactCallListenerProxy) {
        Intrinsics.checkNotNullParameter(callParticipants, "callParticipants");
        Intrinsics.checkNotNullParameter(contactCallParser, "contactCallParser");
        Intrinsics.checkNotNullParameter(contactCallListenerProxy, "contactCallListenerProxy");
        this.a = callParticipants;
        this.b = contactCallParser;
        this.c = contactCallListenerProxy;
    }

    public final void onDecorativeIdChanged(JSONObject notification) {
        CallExternalId decorativeExternalParticipantId;
        Intrinsics.checkNotNullParameter(notification, "notification");
        SignalingDecorativeIdChangedEvent changedDecorativeId = this.b.parseChangedDecorativeId(notification);
        if (changedDecorativeId == null || (decorativeExternalParticipantId = changedDecorativeId.getDecorativeExternalParticipantId()) == null || this.a.getParticipant(changedDecorativeId.getParticipantId()) == null) {
            return;
        }
        this.a.deAnon(changedDecorativeId.getParticipantId(), changedDecorativeId.getDecorativeExternalParticipantId());
        this.c.onDecorativeParticipantIdChanged(new CallContactCallListener.DecorativeParticipantIdChanged(changedDecorativeId.getParticipantId(), decorativeExternalParticipantId));
    }
}
