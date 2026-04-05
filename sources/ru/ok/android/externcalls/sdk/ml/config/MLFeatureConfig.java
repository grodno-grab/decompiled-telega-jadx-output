package ru.ok.android.externcalls.sdk.ml.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MLFeatureConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MLFeatureConfig {
    private final String checksum;
    private final boolean enabled;
    private final String url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MLFeatureConfig)) {
            return false;
        }
        MLFeatureConfig mLFeatureConfig = (MLFeatureConfig) obj;
        return Intrinsics.areEqual(this.url, mLFeatureConfig.url) && Intrinsics.areEqual(this.checksum, mLFeatureConfig.checksum) && this.enabled == mLFeatureConfig.enabled;
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + this.checksum.hashCode()) * 31) + Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return "MLFeatureConfig(url=" + this.url + ", checksum=" + this.checksum + ", enabled=" + this.enabled + ")";
    }

    public MLFeatureConfig(String url, String checksum, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(checksum, "checksum");
        this.url = url;
        this.checksum = checksum;
        this.enabled = z;
    }

    public /* synthetic */ MLFeatureConfig(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? true : z);
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getChecksum() {
        return this.checksum;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }
}
