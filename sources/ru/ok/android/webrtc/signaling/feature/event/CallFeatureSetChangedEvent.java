package ru.ok.android.webrtc.signaling.feature.event;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class CallFeatureSetChangedEvent {
    public final Set a;

    public CallFeatureSetChangedEvent(Set features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.a = features;
    }

    public final Set getFeatures() {
        return this.a;
    }
}
