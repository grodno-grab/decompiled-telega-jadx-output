package tech.kwik.core.impl;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class VersionHolder {
    private volatile Version version;

    public VersionHolder(Version version) {
        Objects.requireNonNull(version);
        this.version = version;
    }

    public Version getVersion() {
        return this.version;
    }

    public void setVersion(Version version) {
        Objects.requireNonNull(version);
        this.version = version;
    }

    public String toString() {
        return this.version.toString();
    }
}
