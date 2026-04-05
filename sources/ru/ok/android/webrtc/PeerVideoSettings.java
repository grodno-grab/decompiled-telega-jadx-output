package ru.ok.android.webrtc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class PeerVideoSettings {
    public static final Companion Companion = new Companion(null);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;
    public final PeerVideoSettingsBitrateTable f;
    public final int g;
    public final int h;
    public final String i;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PeerVideoSettings(int i, int i2, int i3, int i4, String str, PeerVideoSettingsBitrateTable peerVideoSettingsBitrateTable, int i5, int i6, String str2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str;
        this.f = peerVideoSettingsBitrateTable;
        this.g = i5;
        this.h = i6;
        this.i = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(PeerVideoSettings.class, obj.getClass())) {
            return false;
        }
        PeerVideoSettings peerVideoSettings = (PeerVideoSettings) obj;
        if (this.a == peerVideoSettings.a && this.b == peerVideoSettings.b && this.c == peerVideoSettings.c && this.d == peerVideoSettings.d && this.h == peerVideoSettings.h && Intrinsics.areEqual(this.i, peerVideoSettings.i) && Intrinsics.areEqual(this.f, peerVideoSettings.f) && this.g == peerVideoSettings.g) {
            return Intrinsics.areEqual(this.e, peerVideoSettings.e);
        }
        return false;
    }

    public final int getBitrateByVideoSize(int i, int i2) {
        return (int) (Math.min(((i * i2) / 256) * 533, this.c * 1024) / ((double) 1024));
    }

    public final PeerVideoSettingsBitrateTable getBitrateTable() {
        return this.f;
    }

    public final String getDegradationPreference() {
        return this.e;
    }

    public final int getInitialMaxDimension() {
        return this.b;
    }

    public final int getMaxBitrateK() {
        return this.c;
    }

    public final int getMaxDimension() {
        return this.a;
    }

    public final int getMaxDimensionForBitrateTableCalc() {
        return this.b / this.g;
    }

    public final int getMaxFrameRate() {
        return this.d;
    }

    public final String getSource() {
        return this.i;
    }

    public final int getTemporalLayersCount() {
        return this.h;
    }

    public int hashCode() {
        int i = ((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.h) * 31;
        String str = this.e;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        PeerVideoSettingsBitrateTable peerVideoSettingsBitrateTable = this.f;
        int iHashCode2 = (((iHashCode + (peerVideoSettingsBitrateTable != null ? peerVideoSettingsBitrateTable.hashCode() : 0)) * 31) + this.g) * 31;
        String str2 = this.i;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PeerVideoSettings{maxDimension=" + this.a + ", initialMaxDimension=" + this.b + ", maxBitrateK=" + this.c + ", maxFrameRate=" + this.d + ", temporalLayersCount=" + this.h + ", degradationPreference='" + this.e + "', bitrateTable=" + this.f + ", mediaAdaptationScale=" + this.g + ", source='" + this.i + "'}";
    }

    public PeerVideoSettings(int i, int i2, int i3, int i4, String str, PeerVideoSettingsBitrateTable peerVideoSettingsBitrateTable, int i5) {
        this(i, i2, i3, i4, str, peerVideoSettingsBitrateTable, i5, 0, "");
    }
}
