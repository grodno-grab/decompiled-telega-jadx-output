package ru.ok.tracer.manifest;

/* JADX INFO: loaded from: classes5.dex */
public interface BaseTracerManifest {
    String appToken();

    String buildUuid();

    String environment();

    boolean isDisabled();

    String namespace();

    String versionName();
}
