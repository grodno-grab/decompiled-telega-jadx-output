package ru.ok.android.webrtc.signaling.feature.event;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class CallFeaturesPerRoleChangedEvent {
    public final Map a;

    public CallFeaturesPerRoleChangedEvent(Map featuresPerRole) {
        Intrinsics.checkNotNullParameter(featuresPerRole, "featuresPerRole");
        this.a = featuresPerRole;
    }

    public final Map getFeaturesPerRole() {
        return this.a;
    }
}
