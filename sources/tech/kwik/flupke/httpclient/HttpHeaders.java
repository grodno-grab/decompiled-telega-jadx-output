package tech.kwik.flupke.httpclient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes5.dex */
public class HttpHeaders {
    private Map headerMap;

    public HttpHeaders(Map map) {
        this.headerMap = map;
    }

    public HttpHeaders() {
        this.headerMap = new HashMap();
    }

    public static HttpHeaders of(Map map, final BiPredicate biPredicate) {
        return new HttpHeaders((Map) map.entrySet().stream().map(new Function() { // from class: tech.kwik.flupke.httpclient.HttpHeaders$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return HttpHeaders.lambda$of$0(biPredicate, (Map.Entry) obj);
            }
        }).flatMap(new Function() { // from class: tech.kwik.flupke.httpclient.HttpHeaders$$ExternalSyntheticLambda4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return HttpHeaders$$ExternalSyntheticBackport1.m((Optional) obj);
            }
        }).collect(Collectors.toMap(new HttpHeaders$$ExternalSyntheticLambda5(), new Function() { // from class: tech.kwik.flupke.httpclient.HttpHeaders$$ExternalSyntheticLambda6
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (List) ((Map.Entry) obj).getValue();
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$of$0(BiPredicate biPredicate, Map.Entry entry) {
        return filterEntryValues(entry, biPredicate);
    }

    private static Optional filterEntryValues(final Map.Entry entry, final BiPredicate biPredicate) {
        List list = (List) ((List) entry.getValue()).stream().filter(new Predicate() { // from class: tech.kwik.flupke.httpclient.HttpHeaders$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HttpHeaders.lambda$filterEntryValues$1(biPredicate, entry, (String) obj);
            }
        }).collect(Collectors.toList());
        return list.isEmpty() ? Optional.empty() : Optional.of(HttpHeaders$$ExternalSyntheticBackport0.m((String) entry.getKey(), list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filterEntryValues$1(BiPredicate biPredicate, Map.Entry entry, String str) {
        return biPredicate.test((String) entry.getKey(), str);
    }

    public Map map() {
        return this.headerMap;
    }
}
