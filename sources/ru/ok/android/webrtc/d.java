package ru.ok.android.webrtc;

import ru.ok.android.webrtc.Call;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[Call.HandleParticipantAddedResult.values().length];
        b = iArr;
        try {
            iArr[Call.HandleParticipantAddedResult.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[Call.HandleParticipantAddedResult.ERROR_STATE_ACCEPTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[Call.Option.values().length];
        a = iArr2;
        try {
            iArr2[Call.Option.REQUIRE_AUTH_TO_JOIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Call.Option.RECURRING.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[Call.Option.FEEDBACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[Call.Option.ASR.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[Call.Option.WAITING_HALL.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[Call.Option.WAIT_FOR_ADMIN.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[Call.Option.ADMIN_IS_HERE.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
