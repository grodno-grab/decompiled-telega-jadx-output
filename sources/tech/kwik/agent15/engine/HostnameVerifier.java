package tech.kwik.agent15.engine;

import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
public interface HostnameVerifier {
    boolean verify(String str, X509Certificate x509Certificate);
}
