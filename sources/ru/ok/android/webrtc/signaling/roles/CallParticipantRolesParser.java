package ru.ok.android.webrtc.signaling.roles;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class CallParticipantRolesParser {
    public final CallParticipant.Role parseRole(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int iHashCode = value.hashCode();
        if (iHashCode == -1290540065) {
            if (value.equals("SPEAKER")) {
                return CallParticipant.Role.SPEAKER;
            }
            return null;
        }
        if (iHashCode == 62130991) {
            if (value.equals("ADMIN")) {
                return CallParticipant.Role.ADMIN;
            }
            return null;
        }
        if (iHashCode == 1746537484 && value.equals("CREATOR")) {
            return CallParticipant.Role.CREATOR;
        }
        return null;
    }
}
