package tech.kwik.agent15.engine;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.Principal;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import tech.kwik.agent15.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultHostnameVerifier implements HostnameVerifier {
    @Override // tech.kwik.agent15.engine.HostnameVerifier
    public boolean verify(String str, X509Certificate x509Certificate) {
        try {
            if (verifyHostname(str, x509Certificate.getSubjectAlternativeNames())) {
                return true;
            }
            return verifyHostname(str, x509Certificate.getSubjectDN());
        } catch (CertificateParsingException unused) {
            Logger.debug("Retrieving subject alternative names from certificate failed");
            return false;
        }
    }

    boolean verifyHostname(final String str, Collection collection) {
        if (collection == null) {
            return false;
        }
        return collection.stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.DefaultHostnameVerifier$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DefaultHostnameVerifier.lambda$verifyHostname$0((List) obj);
            }
        }).map(new Function() { // from class: tech.kwik.agent15.engine.DefaultHostnameVerifier$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DefaultHostnameVerifier.lambda$verifyHostname$1((List) obj);
            }
        }).anyMatch(new Predicate() { // from class: tech.kwik.agent15.engine.DefaultHostnameVerifier$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$verifyHostname$2(str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$verifyHostname$0(List list) {
        return list.get(0).equals(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$verifyHostname$1(List list) {
        return (String) list.get(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: serverNameMatchesDnsName, reason: merged with bridge method [inline-methods] */
    public boolean lambda$verifyHostname$2(String str, String str2) {
        if (str == null || str2 == null || str.trim().equals("") || str2.trim().equals("")) {
            throw new IllegalArgumentException("can't be null or empty");
        }
        if (str2.startsWith("*.")) {
            int iIndexOf = str.indexOf(".");
            return (iIndexOf > 0 && str.substring(iIndexOf + 1).equals(str2.substring(2))) || str.equals(str2.substring(2));
        }
        return str.equals(str2);
    }

    boolean verifyHostname(final String str, Principal principal) {
        return Arrays.stream(principal.getName().split(StringUtils.COMMA)).map(new Function() { // from class: tech.kwik.agent15.engine.DefaultHostnameVerifier$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((String) obj).trim();
            }
        }).filter(new Predicate() { // from class: tech.kwik.agent15.engine.DefaultHostnameVerifier$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DefaultHostnameVerifier.lambda$verifyHostname$4((String) obj);
            }
        }).map(new Function() { // from class: tech.kwik.agent15.engine.DefaultHostnameVerifier$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DefaultHostnameVerifier.lambda$verifyHostname$5((String) obj);
            }
        }).allMatch(new Predicate() { // from class: tech.kwik.agent15.engine.DefaultHostnameVerifier$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DefaultHostnameVerifier.lambda$verifyHostname$6(str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$verifyHostname$4(String str) {
        return str.startsWith("CN=");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$verifyHostname$5(String str) {
        return str.replace("CN=", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$verifyHostname$6(String str, String str2) {
        return str2.equals(str);
    }
}
