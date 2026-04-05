package ru.ok.android.commons.http;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: HttpHeaders.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpHeaders implements Iterable, KMappedMarker {
    public static final Companion Companion = new Companion(null);
    private final HttpHeader[] array;

    public /* synthetic */ HttpHeaders(HttpHeader[] httpHeaderArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpHeaderArr);
    }

    private HttpHeaders(HttpHeader[] httpHeaderArr) {
        this.array = httpHeaderArr;
    }

    public final boolean contains(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        for (HttpHeader httpHeader : this.array) {
            if (httpHeader.nameMatches(name)) {
                return true;
            }
        }
        return false;
    }

    public final String get(String name) {
        HttpHeader httpHeader;
        Intrinsics.checkNotNullParameter(name, "name");
        HttpHeader[] httpHeaderArr = this.array;
        int length = httpHeaderArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                httpHeader = null;
                break;
            }
            httpHeader = httpHeaderArr[i];
            if (httpHeader.nameMatches(name)) {
                break;
            }
            i++;
        }
        if (httpHeader != null) {
            return httpHeader.getValue();
        }
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return ArrayIteratorKt.iterator(this.array);
    }

    public String toString() {
        return '[' + ArraysKt.joinToString$default(this.array, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ']';
    }

    /* JADX INFO: compiled from: HttpHeaders.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HttpHeaders create(List list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new HttpHeaders((HttpHeader[]) list.toArray(new HttpHeader[0]), null);
        }
    }
}
