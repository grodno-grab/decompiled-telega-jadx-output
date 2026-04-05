package tech.kwik.flupke.webtransport.impl;

import java.net.URI;
import java.util.Collections;
import java.util.function.BiPredicate;
import tech.kwik.flupke.httpclient.HttpHeaders;

/* JADX INFO: loaded from: classes5.dex */
public class WebTransportContext {
    private final String authority;
    private final HttpHeaders headers = HttpHeaders.of(Collections.emptyMap(), new BiPredicate() { // from class: tech.kwik.flupke.webtransport.impl.WebTransportContext$$ExternalSyntheticLambda0
        @Override // java.util.function.BiPredicate
        public final boolean test(Object obj, Object obj2) {
            return WebTransportContext.lambda$new$0((String) obj, (String) obj2);
        }
    });
    private final String pathAndQuery;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(String str, String str2) {
        return true;
    }

    public WebTransportContext(URI uri) {
        String str;
        this.authority = uri.getAuthority();
        String path = uri.getPath();
        if (uri.getQuery() != null) {
            str = "?" + uri.getQuery();
        } else {
            str = "";
        }
        this.pathAndQuery = path + str;
    }
}
