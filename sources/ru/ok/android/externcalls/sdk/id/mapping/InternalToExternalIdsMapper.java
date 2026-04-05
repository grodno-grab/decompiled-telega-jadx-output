package ru.ok.android.externcalls.sdk.id.mapping;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.api.ExternalIdsResponse;
import ru.ok.android.externcalls.sdk.api.OkApiServiceInternal;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: compiled from: InternalToExternalIdsMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InternalToExternalIdsMapper implements IdsMapper {
    private static final Companion Companion = new Companion(null);
    private final OkApiServiceInternal okApiService;
    private final RTCLog rtcLog;

    public InternalToExternalIdsMapper(OkApiServiceInternal okApiService, RTCLog rtcLog) {
        Intrinsics.checkNotNullParameter(okApiService, "okApiService");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        this.okApiService = okApiService;
        this.rtcLog = rtcLog;
    }

    @Override // ru.ok.android.externcalls.sdk.id.mapping.IdsMapper
    public Map map(Collection from, MappingContext mappingContext) {
        LinkedHashMap linkedHashMap;
        Map mapping;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(mappingContext, "mappingContext");
        mappingContext.logContextIfNeeded();
        MiscHelper.throwIfNotBgThread();
        if (from.isEmpty()) {
            return MapsKt.emptyMap();
        }
        try {
            Object objBlockingGet = this.okApiService.getExternalIdsByOkIds(from).blockingGet();
            Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
            ArrayList arrayList = new ArrayList();
            for (ExternalIdsResponse externalIdsResponse : (Iterable) objBlockingGet) {
                if (externalIdsResponse == null || (mapping = externalIdsResponse.getMapping()) == null) {
                    linkedHashMap = null;
                } else {
                    Intrinsics.checkNotNull(mapping);
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : mapping.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (linkedHashMap != null) {
                    arrayList.add(linkedHashMap);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                linkedHashMap2.putAll((Map) it.next());
            }
            return linkedHashMap2;
        } catch (Throwable th) {
            this.rtcLog.logException("InternalToExternalIdsMapper", "Can't map internal ids to external", th);
            return MapsKt.emptyMap();
        }
    }

    /* JADX INFO: compiled from: InternalToExternalIdsMapper.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
