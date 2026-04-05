package ru.ok.android.api.core;

import com.fasterxml.jackson.core.JsonFactory;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.commons.http.HttpHeader;
import ru.ok.android.commons.http.HttpHeaders;

/* JADX INFO: compiled from: CookieHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface CookieHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    String getCookieString();

    void logSetCookie(String str);

    void reportProblem(Exception exc);

    void setCookieString(String str);

    /* JADX INFO: compiled from: CookieHelper.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final CookieHelper NONE = new CookieHelper() { // from class: ru.ok.android.api.core.CookieHelper$Companion$NONE$1
            @Override // ru.ok.android.api.core.CookieHelper
            public String getCookieString() {
                return null;
            }

            @Override // ru.ok.android.api.core.CookieHelper
            public void logSetCookie(String s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // ru.ok.android.api.core.CookieHelper
            public void reportProblem(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // ru.ok.android.api.core.CookieHelper
            public void setCookieString(String str) {
            }
        };

        private Companion() {
        }

        public final CookieHelper getNONE() {
            return NONE;
        }

        public final List parse(CookieHelper cookieHelper, String headerValue) {
            Intrinsics.checkNotNullParameter(cookieHelper, "<this>");
            Intrinsics.checkNotNullParameter(headerValue, "headerValue");
            try {
                List<HttpCookie> list = HttpCookie.parse(headerValue);
                Intrinsics.checkNotNullExpressionValue(list, "parse(headerValue)");
                return list;
            } catch (Exception e) {
                cookieHelper.reportProblem(e);
                return CollectionsKt.emptyList();
            }
        }

        public final String parse(CookieHelper cookieHelper, HttpHeaders headers) {
            Object next;
            Intrinsics.checkNotNullParameter(cookieHelper, "<this>");
            Intrinsics.checkNotNullParameter(headers, "headers");
            ArrayList arrayList = new ArrayList();
            for (Object obj : headers) {
                if ("Set-Cookie".equals(((HttpHeader) obj).getName())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add($$INSTANCE.parse(cookieHelper, ((HttpHeader) it.next()).getValue()));
            }
            List<HttpCookie> listFlatten = CollectionsKt.flatten(arrayList2);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFlatten, 10));
            for (HttpCookie httpCookie : listFlatten) {
                String string = httpCookie.toString();
                Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
                cookieHelper.logSetCookie(string);
                arrayList3.add(httpCookie);
            }
            Iterator it2 = arrayList3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if ("vdt".equals(((HttpCookie) next).getName())) {
                    break;
                }
            }
            HttpCookie httpCookie2 = (HttpCookie) next;
            if (httpCookie2 == null) {
                return null;
            }
            return httpCookie2.getName() + "=\"" + httpCookie2.getValue() + JsonFactory.DEFAULT_QUOTE_CHAR;
        }
    }
}
