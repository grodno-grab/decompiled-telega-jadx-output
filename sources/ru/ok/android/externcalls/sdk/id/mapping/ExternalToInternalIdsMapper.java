package ru.ok.android.externcalls.sdk.id.mapping;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.api.BatchInternalIdResponse;
import ru.ok.android.externcalls.sdk.api.OkApiServiceInternal;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: compiled from: ExternalToInternalIdsMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExternalToInternalIdsMapper implements IdsMapper {
    public static final Companion Companion = new Companion(null);
    private final OkApiServiceInternal okApiService;
    private final RTCLog rtcLog;

    public ExternalToInternalIdsMapper(OkApiServiceInternal okApiService, RTCLog rtcLog) {
        Intrinsics.checkNotNullParameter(okApiService, "okApiService");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        this.okApiService = okApiService;
        this.rtcLog = rtcLog;
    }

    @Override // ru.ok.android.externcalls.sdk.id.mapping.IdsMapper
    public Map map(Collection from, MappingContext mappingContext) {
        LinkedHashMap linkedHashMap;
        Map map;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(mappingContext, "mappingContext");
        mappingContext.logContextIfNeeded();
        MiscHelper.throwIfNotBgThread();
        List listFilterEmptyParticipantIds = filterEmptyParticipantIds(from);
        if (listFilterEmptyParticipantIds.isEmpty()) {
            return MapsKt.emptyMap();
        }
        try {
            Object objBlockingGet = this.okApiService.getOkIdsByExternalIds(listFilterEmptyParticipantIds).blockingGet();
            Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
            ArrayList arrayList = new ArrayList();
            for (BatchInternalIdResponse batchInternalIdResponse : (Iterable) objBlockingGet) {
                if (batchInternalIdResponse == null || (map = batchInternalIdResponse.externalToInternalIdsMap) == null) {
                    linkedHashMap = null;
                } else {
                    Intrinsics.checkNotNull(map);
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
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
            this.rtcLog.logException("ExternalToInternalIdsMapper", "Can't map external ids to internal", th);
            return MapsKt.emptyMap();
        }
    }

    private final List filterEmptyParticipantIds(Collection collection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            ParticipantId participantId = (ParticipantId) obj;
            String id = participantId.id;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            if (id.length() == 0) {
                this.rtcLog.reportException("ExternalToInternalIdsMapper", "Empty participant id", new IllegalArgumentException("Empty participant id"));
            }
            String id2 = participantId.id;
            Intrinsics.checkNotNullExpressionValue(id2, "id");
            if (id2.length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: ExternalToInternalIdsMapper.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
