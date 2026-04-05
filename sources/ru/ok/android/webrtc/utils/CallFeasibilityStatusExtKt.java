package ru.ok.android.webrtc.utils;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.CallFeasibilityStatus;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallFeasibilityStatusExtKt {
    public static final CallFeasibilityStatus safeValueOf(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        try {
            return CallFeasibilityStatus.valueOf(status);
        } catch (Exception unused) {
            return null;
        }
    }
}
