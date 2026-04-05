package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public interface SSLCertificateVerifier {
    @CalledByNative
    boolean verify(byte[] bArr);
}
