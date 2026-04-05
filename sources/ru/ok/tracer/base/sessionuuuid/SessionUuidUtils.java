package ru.ok.tracer.base.sessionuuuid;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionUuidUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SessionUuidUtils {
    public static final String getCurrentSessionUuid() {
        return SessionUuidHolder.INSTANCE.getSessionUuid();
    }

    public static final String createSessionUuid() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return string;
    }
}
