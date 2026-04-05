package tech.kwik.flupke.impl;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.flupke.httpclient.HttpHeaders;
import tech.kwik.flupke.httpclient.HttpHeaders$$ExternalSyntheticLambda5;
import tech.kwik.qpack.Decoder;
import tech.kwik.qpack.Encoder;

/* JADX INFO: loaded from: classes5.dex */
public class HeadersFrame extends Http3Frame {
    protected HttpHeaders httpHeaders;
    protected Map pseudoHeaders;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(String str, String str2) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$4(String str, String str2) {
        return true;
    }

    public HeadersFrame() {
        this.pseudoHeaders = new HashMap();
        this.httpHeaders = HttpHeaders.of(Collections.emptyMap(), new BiPredicate() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda4
            @Override // java.util.function.BiPredicate
            public final boolean test(Object obj, Object obj2) {
                return HeadersFrame.lambda$new$0((String) obj, (String) obj2);
            }
        });
    }

    public HeadersFrame(HttpHeaders httpHeaders, Map map) {
        if (map.keySet().stream().anyMatch(new Predicate() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda9
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HeadersFrame.lambda$new$3((String) obj);
            }
        })) {
            throw new IllegalArgumentException("Pseudo headers must start with ':'");
        }
        this.pseudoHeaders = map;
        if (httpHeaders != null) {
            this.httpHeaders = httpHeaders;
        } else {
            this.httpHeaders = HttpHeaders.of(Collections.emptyMap(), new BiPredicate() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda10
                @Override // java.util.function.BiPredicate
                public final boolean test(Object obj, Object obj2) {
                    return HeadersFrame.lambda$new$4((String) obj, (String) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$3(String str) {
        return !str.startsWith(StringUtils.PROCESS_POSTFIX_DELIMITER);
    }

    public byte[] toBytes(Encoder encoder) {
        ArrayList arrayList = new ArrayList();
        addPseudoHeaders(arrayList);
        addHeaders(arrayList);
        ByteBuffer byteBufferCompressHeaders = encoder.compressHeaders(arrayList);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        VariableLengthInteger.encode(byteBufferCompressHeaders.limit(), byteBufferAllocate);
        byte[] bArr = new byte[byteBufferAllocate.limit() + 1 + byteBufferCompressHeaders.limit()];
        bArr[0] = 1;
        byteBufferAllocate.get(bArr, 1, byteBufferAllocate.limit());
        byteBufferCompressHeaders.get(bArr, byteBufferAllocate.limit() + 1, byteBufferCompressHeaders.limit());
        return bArr;
    }

    public HeadersFrame parsePayload(byte[] bArr, Decoder decoder) {
        Map map = (Map) decoder.decodeStream(new ByteArrayInputStream(bArr)).stream().collect(Collectors.toMap(new HttpHeaders$$ExternalSyntheticLambda5(), new Function() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f$0.mapValue((Map.Entry) obj);
            }
        }, new BinaryOperator() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda2
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.f$0.mergeValues((List) obj, (List) obj2);
            }
        }));
        extractPseudoHeaders(map);
        this.httpHeaders = HttpHeaders.of(map, new BiPredicate() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda3
            @Override // java.util.function.BiPredicate
            public final boolean test(Object obj, Object obj2) {
                return HeadersFrame.lambda$parsePayload$5((String) obj, (String) obj2);
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$parsePayload$5(String str, String str2) {
        return !str.startsWith(StringUtils.PROCESS_POSTFIX_DELIMITER);
    }

    private void extractPseudoHeaders(Map map) {
        map.entrySet().stream().filter(new Predicate() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda5
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HeadersFrame.lambda$extractPseudoHeaders$6((Map.Entry) obj);
            }
        }).forEach(new Consumer() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda6
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$extractPseudoHeaders$7((Map.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$extractPseudoHeaders$6(Map.Entry entry) {
        return ((String) entry.getKey()).startsWith(StringUtils.PROCESS_POSTFIX_DELIMITER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extractPseudoHeaders$7(Map.Entry entry) {
        this.pseudoHeaders.put((String) entry.getKey(), (String) ((List) entry.getValue()).get(0));
    }

    private void addPseudoHeaders(final List list) {
        this.pseudoHeaders.entrySet().forEach(new Consumer() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda8
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                list.add((Map.Entry) obj);
            }
        });
    }

    private void addHeaders(final List list) {
        this.httpHeaders.map().entrySet().forEach(new Consumer() { // from class: tech.kwik.flupke.impl.HeadersFrame$$ExternalSyntheticLambda7
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                HeadersFrame.lambda$addHeaders$9(list, (Map.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addHeaders$9(List list, Map.Entry entry) {
        list.add(new AbstractMap.SimpleEntry(((String) entry.getKey()).toLowerCase(), (String) ((List) entry.getValue()).stream().collect(Collectors.joining(StringUtils.COMMA))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List mapValue(Map.Entry entry) {
        return TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{(String) entry.getValue()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List mergeValues(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(list2);
        return arrayList;
    }

    public String getPseudoHeader(String str) {
        return (String) this.pseudoHeaders.get(str);
    }

    public HttpHeaders headers() {
        return this.httpHeaders;
    }
}
