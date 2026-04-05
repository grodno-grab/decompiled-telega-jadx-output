package ru.ok.android.webrtc;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
public final class CameraToggles {
    public final boolean a;

    public CameraToggles() {
        this(false, 1, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CameraToggles) && this.a == ((CameraToggles) obj).a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final boolean isCrashOnCameraCloseRequired() {
        return this.a;
    }

    public String toString() {
        return "CameraToggles(isCrashOnCameraCloseRequired=" + this.a + ")";
    }

    public CameraToggles(boolean z) {
        this.a = z;
    }

    public /* synthetic */ CameraToggles(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
