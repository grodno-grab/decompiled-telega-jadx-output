package ru.ok.android.webrtc.signaling.participant.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantListType {
    public static final ParticipantListType ADMIN;
    public static final ParticipantListType GRID;
    public static final ParticipantListType SIDE;
    public static final /* synthetic */ ParticipantListType[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        ParticipantListType participantListType = new ParticipantListType("GRID", 0);
        GRID = participantListType;
        ParticipantListType participantListType2 = new ParticipantListType("SIDE", 1);
        SIDE = participantListType2;
        ParticipantListType participantListType3 = new ParticipantListType("ADMIN", 2);
        ADMIN = participantListType3;
        ParticipantListType[] participantListTypeArr = {participantListType, participantListType2, participantListType3};
        a = participantListTypeArr;
        b = EnumEntriesKt.enumEntries(participantListTypeArr);
    }

    public ParticipantListType(String str, int i) {
    }

    public static ParticipantListType valueOf(String str) {
        return (ParticipantListType) Enum.valueOf(ParticipantListType.class, str);
    }

    public static ParticipantListType[] values() {
        return (ParticipantListType[]) a.clone();
    }
}
