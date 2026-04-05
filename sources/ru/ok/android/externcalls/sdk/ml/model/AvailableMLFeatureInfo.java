package ru.ok.android.externcalls.sdk.ml.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvailableMLFeatureInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AvailableMLFeatureInfo implements Serializable {
    private final String path;
    private final MLFeatureType type;
    private final String version;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvailableMLFeatureInfo)) {
            return false;
        }
        AvailableMLFeatureInfo availableMLFeatureInfo = (AvailableMLFeatureInfo) obj;
        return this.type == availableMLFeatureInfo.type && Intrinsics.areEqual(this.version, availableMLFeatureInfo.version) && Intrinsics.areEqual(this.path, availableMLFeatureInfo.path);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.version.hashCode()) * 31) + this.path.hashCode();
    }

    public String toString() {
        return "AvailableMLFeatureInfo(type=" + this.type + ", version=" + this.version + ", path=" + this.path + ")";
    }

    public AvailableMLFeatureInfo(MLFeatureType type, String version, String path) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(path, "path");
        this.type = type;
        this.version = version;
        this.path = path;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getPath() {
        return this.path;
    }
}
