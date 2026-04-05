package ru.ok.android.webrtc.signaling.sessionroom.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomsEventType {
    public static final SessionRoomsEventType ACTIVATE;
    public static final SessionRoomsEventType REMOVE;
    public static final SessionRoomsEventType TIMEOUT;
    public static final SessionRoomsEventType UPDATE;
    public static final /* synthetic */ SessionRoomsEventType[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        SessionRoomsEventType sessionRoomsEventType = new SessionRoomsEventType("UPDATE", 0);
        UPDATE = sessionRoomsEventType;
        SessionRoomsEventType sessionRoomsEventType2 = new SessionRoomsEventType("REMOVE", 1);
        REMOVE = sessionRoomsEventType2;
        SessionRoomsEventType sessionRoomsEventType3 = new SessionRoomsEventType("ACTIVATE", 2);
        ACTIVATE = sessionRoomsEventType3;
        SessionRoomsEventType sessionRoomsEventType4 = new SessionRoomsEventType("TIMEOUT", 3);
        TIMEOUT = sessionRoomsEventType4;
        SessionRoomsEventType[] sessionRoomsEventTypeArr = {sessionRoomsEventType, sessionRoomsEventType2, sessionRoomsEventType3, sessionRoomsEventType4};
        a = sessionRoomsEventTypeArr;
        b = EnumEntriesKt.enumEntries(sessionRoomsEventTypeArr);
    }

    public SessionRoomsEventType(String str, int i) {
    }

    public static SessionRoomsEventType valueOf(String str) {
        return (SessionRoomsEventType) Enum.valueOf(SessionRoomsEventType.class, str);
    }

    public static SessionRoomsEventType[] values() {
        return (SessionRoomsEventType[]) a.clone();
    }
}
