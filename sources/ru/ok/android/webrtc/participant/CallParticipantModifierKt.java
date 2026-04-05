package ru.ok.android.webrtc.participant;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallParticipantModifierKt {
    public static final void invokeSetTalking(CallParticipant callParticipant, boolean z) {
        Intrinsics.checkNotNullParameter(callParticipant, "<this>");
        callParticipant.m = z;
    }
}
