package ru.dahl.messenger.promo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.data.entity.GroupedPromo;
import ru.dahl.messenger.data.entity.Position;
import ru.dahl.messenger.data.entity.PromoClickType;
import ru.dahl.messenger.data.entity.PromoData;
import ru.dahl.messenger.data.entity.PromoResponse;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.utils.ResultCompat;

/* JADX INFO: compiled from: PromoRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PromoRepository {
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, PromoRepository> instances = new ConcurrentHashMap<>();
    private final HashMap<Position.Type, Boolean> shouldSyncRemote;
    private final long userId;

    public static final PromoRepository currentInstance() {
        return Companion.currentInstance();
    }

    public static final PromoRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public PromoRepository(long j) {
        this.userId = j;
        Position.Type type = Position.Type.STICKY;
        Boolean bool = Boolean.TRUE;
        Pair pair = TuplesKt.to(type, bool);
        Position.Type type2 = Position.Type.PINNED_CHATS;
        Boolean bool2 = Boolean.FALSE;
        this.shouldSyncRemote = MapsKt.hashMapOf(pair, TuplesKt.to(type2, bool2), TuplesKt.to(Position.Type.UNPINNED_CHATS, bool2), TuplesKt.to(Position.Type.FULLSCREEN, bool));
    }

    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: compiled from: PromoRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PromoRepository currentInstance() {
            return getInstance(DahlInitializer.INSTANCE.getBridge().getCurrentUserId());
        }

        public final PromoRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = PromoRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object promoRepository = concurrentHashMap.get(lValueOf);
            if (promoRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (promoRepository = new PromoRepository(j)))) != null) {
                promoRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(promoRepository, "getOrPut(...)");
            return (PromoRepository) promoRepository;
        }
    }

    public final List<GroupedPromo> getCurrentPromo(Position.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Boolean bool = this.shouldSyncRemote.get(type);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (!bool.booleanValue()) {
            return null;
        }
        Map<String, PromoData> adsLocal = getAdsLocal(type);
        if (adsLocal == null || adsLocal.isEmpty()) {
            getAdsRemote(type);
            return null;
        }
        if (Intrinsics.areEqual(this.shouldSyncRemote.get(type), Boolean.TRUE)) {
            this.shouldSyncRemote.put(type, Boolean.FALSE);
            getAdsRemote(type);
        }
        return getNextPromo(adsLocal, type);
    }

    private final List<GroupedPromo> getNextPromo(Map<String, PromoData> map, Position.Type type) {
        GroupedPromo.Single single;
        int lastPromoPriority = DahlInitializer.INSTANCE.getBridge().getLastPromoPriority(type);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, PromoData> entry : map.entrySet()) {
            arrayList.add(new GroupedPromo.Single(entry.getKey(), entry.getValue()));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: ru.dahl.messenger.promo.PromoRepository$getNextPromo$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((GroupedPromo.Single) t2).getData().getPosition().getPriority()), Integer.valueOf(((GroupedPromo.Single) t).getData().getPosition().getPriority()));
            }
        });
        if (listSortedWith.isEmpty()) {
            DahlInitializer.INSTANCE.getBridge().setLastPromoPriority(type, -1);
            return null;
        }
        if (lastPromoPriority == -1) {
            single = (GroupedPromo.Single) CollectionsKt.first(listSortedWith);
        } else {
            try {
                for (Object obj : listSortedWith) {
                    if (((GroupedPromo.Single) obj).getData().getPosition().getPriority() < lastPromoPriority) {
                        single = (GroupedPromo.Single) obj;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            } catch (Exception unused) {
                single = (GroupedPromo.Single) CollectionsKt.first(listSortedWith);
            }
        }
        DahlInitializer.INSTANCE.getBridge().setLastPromoPriority(type, single.getData().getPosition().getPriority());
        return CollectionsKt.listOf(single);
    }

    public final void clickPromo(String promoId, PromoClickType clickType) {
        Intrinsics.checkNotNullParameter(promoId, "promoId");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        ApiCallbackKt.enqueueWith(PromoRestClient.INSTANCE.getAdsRestService(this.userId).registerClick(promoId, clickType.getValue()), new Function1() { // from class: ru.dahl.messenger.promo.PromoRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromoRepository.clickPromo$lambda$4((ResultCompat) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clickPromo$lambda$4(ResultCompat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void dismissPromo(String promoId, Position.Type type) {
        Intrinsics.checkNotNullParameter(promoId, "promoId");
        Intrinsics.checkNotNullParameter(type, "type");
        DahlInitializer.INSTANCE.getBridge().clearPromo(promoId, type);
        ApiCallbackKt.enqueueWith(PromoRestClient.INSTANCE.getAdsRestService(this.userId).dismiss(promoId), new Function1() { // from class: ru.dahl.messenger.promo.PromoRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromoRepository.dismissPromo$lambda$5((ResultCompat) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dismissPromo$lambda$5(ResultCompat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private final void getAdsRemote(final Position.Type type) {
        ApiCallbackKt.enqueueWith(PromoRestClient.INSTANCE.getAdsRestService(this.userId).getAds(type.getValue()), new Function1() { // from class: ru.dahl.messenger.promo.PromoRepository$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromoRepository.getAdsRemote$lambda$8(this.f$0, type, (ResultCompat) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAdsRemote$lambda$8(PromoRepository promoRepository, Position.Type type, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Object objM18302getResultd1pmJ48 = result.m18302getResultd1pmJ48();
        if (Result.m834isSuccessimpl(objM18302getResultd1pmJ48)) {
            HashMap map = new HashMap();
            for (PromoResponse promoResponse : (List) objM18302getResultd1pmJ48) {
                map.put(promoResponse.getPromoId(), promoResponse.getData());
            }
            promoRepository.saveRemoteData(map, type);
        }
        return Unit.INSTANCE;
    }

    private final void saveRemoteData(Map<String, PromoData> map, Position.Type type) {
        DahlInitializer.INSTANCE.getBridge().savePromo(map, type);
    }

    private final Map<String, PromoData> getAdsLocal(Position.Type type) {
        try {
            return DahlInitializer.INSTANCE.getBridge().getPromo(type);
        } catch (Exception unused) {
            return null;
        }
    }

    private final List<GroupedPromo> groupPromos(Map<String, PromoData> map) {
        GroupedPromo multiple;
        Set<Map.Entry<String, PromoData>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : setEntrySet) {
            Integer offset = ((PromoData) ((Map.Entry) obj).getValue()).getPosition().getOffset();
            Integer numValueOf = Integer.valueOf(offset != null ? offset.intValue() : 0);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                multiple = new GroupedPromo.Single((String) ((Map.Entry) CollectionsKt.first(list)).getKey(), (PromoData) ((Map.Entry) CollectionsKt.first(list)).getValue());
                multiple.setOffset(iIntValue);
            } else {
                List<Map.Entry> list2 = list;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (Map.Entry entry2 : list2) {
                    arrayList3.add(new Pair(entry2.getKey(), entry2.getValue()));
                }
                multiple = new GroupedPromo.Multiple(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: ru.dahl.messenger.promo.PromoRepository$groupPromos$lambda$14$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((PromoData) ((Pair) t2).getSecond()).getPosition().getPriority()), Integer.valueOf(((PromoData) ((Pair) t).getSecond()).getPosition().getPriority()));
                    }
                }));
                multiple.setOffset(iIntValue);
            }
            arrayList2.add(multiple);
        }
        return arrayList2;
    }
}
