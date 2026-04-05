package ru.ok.android.webrtc.video.qualityupdate;

import kotlin.jvm.internal.DefaultConstructorMarker;
import okcalls.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoQualityUpdate {
    public static final Companion Companion = new Companion(null);
    public final int a;
    public final int b;
    public final int c;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public VideoQualityUpdate(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoQualityUpdate)) {
            return false;
        }
        VideoQualityUpdate videoQualityUpdate = (VideoQualityUpdate) obj;
        return this.a == videoQualityUpdate.a && this.b == videoQualityUpdate.b && this.c == videoQualityUpdate.c;
    }

    public final int getMaxBitrate() {
        return this.a;
    }

    public final int getMaxDimension() {
        return this.b;
    }

    public final int getSource() {
        return this.c;
    }

    public int hashCode() {
        return Integer.hashCode(this.c) + x0.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final boolean isForCamera() {
        return this.c == 0;
    }

    public String toString() {
        return "VideoQualityUpdate(maxBitrate=" + this.a + ", maxDimension=" + this.b + ", source=" + this.c + ")";
    }
}
