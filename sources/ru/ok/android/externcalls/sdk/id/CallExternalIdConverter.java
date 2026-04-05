package ru.ok.android.externcalls.sdk.id;

import ru.ok.android.webrtc.participant.CallExternalId;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallExternalIdConverter {
    public static ParticipantId convert(CallExternalId callExternalId) {
        if (callExternalId == null) {
            return null;
        }
        return new ParticipantId(callExternalId.getId(), callExternalId.getType() == CallExternalId.Type.ANONYM, callExternalId.getDeviceIndex());
    }
}
