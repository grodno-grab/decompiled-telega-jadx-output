package ru.ok.android.webrtc.rotation;

import okcalls.e3;

/* JADX INFO: loaded from: classes5.dex */
public interface RotationProvider {
    public static final RotationProvider DISABLED = new e3();

    float currentRotation();
}
