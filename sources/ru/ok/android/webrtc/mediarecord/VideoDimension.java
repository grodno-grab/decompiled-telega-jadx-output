package ru.ok.android.webrtc.mediarecord;

import okcalls.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoDimension {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public VideoDimension(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDimension)) {
            return false;
        }
        VideoDimension videoDimension = (VideoDimension) obj;
        return this.a == videoDimension.a && this.b == videoDimension.b && this.c == videoDimension.c && this.d == videoDimension.d && this.e == videoDimension.e;
    }

    public final int getLandscapeHeight() {
        return this.b;
    }

    public final int getLandscapeWidth() {
        return this.a;
    }

    public final int getPortraitHeight() {
        return this.d;
    }

    public final int getPortraitWidth() {
        return this.c;
    }

    public int hashCode() {
        return Integer.hashCode(this.e) + x0.a(this.d, x0.a(this.c, x0.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public String toString() {
        return "VideoDimension(landscapeWidth=" + this.a + ", landscapeHeight=" + this.b + ", portraitWidth=" + this.c + ", portraitHeight=" + this.d + ", fps=" + this.e + ")";
    }
}
