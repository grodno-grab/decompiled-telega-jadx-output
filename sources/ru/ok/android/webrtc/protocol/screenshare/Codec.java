package ru.ok.android.webrtc.protocol.screenshare;

/* JADX INFO: loaded from: classes5.dex */
public enum Codec {
    VP8((byte) 0),
    VP9((byte) 1);

    public final byte encodedValue;

    Codec(byte b) {
        this.encodedValue = b;
    }

    public static Codec safeValueOf(int i) {
        for (Codec codec : values()) {
            if (codec.encodedValue == i) {
                return codec;
            }
        }
        return null;
    }
}
