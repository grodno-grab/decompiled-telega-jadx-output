package ru.ok.android.webrtc.features;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class CallFeature {
    public static final CallFeature ADD_PARTICIPANT;
    public static final CallFeature ASR_RECORD;
    public static final CallFeature MOVIE_SHARE;
    public static final CallFeature RECORD;
    public static final /* synthetic */ CallFeature[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        CallFeature callFeature = new CallFeature("ADD_PARTICIPANT", 0);
        ADD_PARTICIPANT = callFeature;
        CallFeature callFeature2 = new CallFeature("RECORD", 1);
        RECORD = callFeature2;
        CallFeature callFeature3 = new CallFeature("MOVIE_SHARE", 2);
        MOVIE_SHARE = callFeature3;
        CallFeature callFeature4 = new CallFeature("ASR_RECORD", 3);
        ASR_RECORD = callFeature4;
        CallFeature[] callFeatureArr = {callFeature, callFeature2, callFeature3, callFeature4};
        a = callFeatureArr;
        b = EnumEntriesKt.enumEntries(callFeatureArr);
    }

    public CallFeature(String str, int i) {
    }

    public static CallFeature valueOf(String str) {
        return (CallFeature) Enum.valueOf(CallFeature.class, str);
    }

    public static CallFeature[] values() {
        return (CallFeature[]) a.clone();
    }
}
