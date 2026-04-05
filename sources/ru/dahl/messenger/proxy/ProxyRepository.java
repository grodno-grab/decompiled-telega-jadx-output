package ru.dahl.messenger.proxy;

import android.os.SystemClock;
import com.google.gson.reflect.TypeToken;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.github.aakira.napier.Napier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.ApiError;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Json;
import ru.dahl.messenger.utils.ResultCompat;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: ProxyRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProxyRepository {
    private static final int ConnectionStateConnected = 3;
    private static final int ConnectionStateConnectingToProxy = 4;
    public static Bridge bridge;
    private static TProxyInfo lastSentConnectedProxy;
    private static TProxyInfo lastSentFailedProxy;
    public static final ProxyRepository INSTANCE = new ProxyRepository();
    private static final AtomicBoolean isCurrentlyChecking = new AtomicBoolean(false);
    private static final AtomicBoolean isFetching = new AtomicBoolean(false);
    private static final Lazy proxyList$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProxyRepository.proxyList_delegate$lambda$1();
        }
    });
    private static final Runnable checkProxyAndSwitchRunnable = new Runnable() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            ProxyRepository.checkProxyAndSwitchRunnable$lambda$5();
        }
    };
    private static final Comparator<TProxyInfo> proxiesComparator = new Comparator() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ProxyRepository.proxiesComparator$lambda$17((TProxyInfo) obj, (TProxyInfo) obj2);
        }
    };

    /* JADX INFO: compiled from: ProxyRepository.kt */
    public interface Bridge {
        boolean checkHostForPunycode(String str);

        long checkProxy(TProxyInfo tProxyInfo, Function1 function1);

        TProxyInfo getCurrentProxy();

        long getCurrentUserId();

        TProxyInfo getFallbackProxy();

        boolean isProxySettingsEnabled();

        boolean isStableCallsEnabled(long j);

        boolean isTelegaMode();

        void removeFromSharedConfig(TProxyInfo tProxyInfo);

        void setCurrentProxy(TProxyInfo tProxyInfo);

        void setProxySettingsEnabled(boolean z);

        void startToObserveConnectionState(Function1 function1);

        void stopToObserveConnectionState();
    }

    public static /* synthetic */ void getCurrentProxy$annotations() {
    }

    public static /* synthetic */ void isProxyEnabled$annotations() {
    }

    private ProxyRepository() {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final ru.dahl.messenger.proxy.TProxyInfo parseProxy(java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.proxy.ProxyRepository.parseProxy(java.lang.String):ru.dahl.messenger.proxy.TProxyInfo");
    }

    public final Bridge getBridge() {
        Bridge bridge2 = bridge;
        if (bridge2 != null) {
            return bridge2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bridge");
        return null;
    }

    public final void setBridge(Bridge bridge2) {
        Intrinsics.checkNotNullParameter(bridge2, "<set-?>");
        bridge = bridge2;
    }

    private final List<TProxyInfo> getCachedProxies() {
        try {
            Object objFromJson = Json.INSTANCE.getGson().fromJson(DahlSettings.INSTANCE.getString("telega_cached_proxies", ""), new TypeToken<List<? extends TProxyInfo>>() { // from class: ru.dahl.messenger.proxy.ProxyRepository$special$$inlined$listFromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Exception e) {
            Napier.w$default(Napier.INSTANCE, "Cached proxies parsing  error!", e, null, 4, null);
            return CollectionsKt.emptyList();
        }
    }

    private final void setCachedProxies(List<TProxyInfo> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((TProxyInfo) obj).isTheSame(INSTANCE.getBridge().getFallbackProxy())) {
                    arrayList.add(obj);
                }
            }
            String json = Json.INSTANCE.getGson().toJson(arrayList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            DahlSettings.INSTANCE.putString("telega_cached_proxies", json);
        } catch (Exception e) {
            Napier.w$default(Napier.INSTANCE, "Put proxies to cache error!", e, null, 4, null);
        }
    }

    private final List<TProxyInfo> getProxyList() {
        return (List) proxyList$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List proxyList_delegate$lambda$1() {
        ArrayList arrayList = new ArrayList();
        ProxyRepository proxyRepository = INSTANCE;
        arrayList.addAll(proxyRepository.getCachedProxies());
        if (arrayList.isEmpty()) {
            arrayList.add(proxyRepository.getBridge().getFallbackProxy());
        }
        return arrayList;
    }

    private final long getLastFetchingErrorTime() {
        return DahlSettings.INSTANCE.getLong("telega_proxy_last_fetching_error_time", 0L);
    }

    private final void setLastFetchingErrorTime(long j) {
        DahlSettings.INSTANCE.putLong("telega_proxy_last_fetching_error_time", j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkProxyAndSwitchRunnable$lambda$5() {
        isCurrentlyChecking.set(true);
        ProxyRepository proxyRepository = INSTANCE;
        TProxyInfo currentProxy = proxyRepository.getBridge().getCurrentProxy();
        if (currentProxy != null) {
            proxyRepository.sendStatus(currentProxy, false);
        }
        boolean z = false;
        for (final TProxyInfo tProxyInfo : proxyRepository.getProxyList()) {
            if (!tProxyInfo.getChecking() && SystemClock.elapsedRealtime() - tProxyInfo.getAvailableCheckTime() >= 120000) {
                tProxyInfo.setChecking(true);
                tProxyInfo.setProxyCheckPingId(INSTANCE.getBridge().checkProxy(tProxyInfo, new Function1() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProxyRepository.checkProxyAndSwitchRunnable$lambda$5$lambda$4(tProxyInfo, ((Long) obj).longValue());
                    }
                }));
                z = true;
            }
        }
        if (z) {
            return;
        }
        INSTANCE.switchToAvailable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkProxyAndSwitchRunnable$lambda$5$lambda$4(final TProxyInfo tProxyInfo, final long j) {
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                ProxyRepository.checkProxyAndSwitchRunnable$lambda$5$lambda$4$lambda$3(tProxyInfo, j);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkProxyAndSwitchRunnable$lambda$5$lambda$4$lambda$3(TProxyInfo tProxyInfo, long j) {
        tProxyInfo.setAvailableCheckTime(SystemClock.elapsedRealtime());
        tProxyInfo.setChecking(false);
        if (j == -1) {
            tProxyInfo.setAvailable(false);
            tProxyInfo.setPing(0L);
        } else {
            tProxyInfo.setPing(j);
            tProxyInfo.setAvailable(true);
        }
        ProxyRepository proxyRepository = INSTANCE;
        proxyRepository.switchToAvailable(false);
        proxyRepository.sendPing(tProxyInfo.getAddress(), j);
    }

    public static final void initialize(Bridge bridge2) {
        Intrinsics.checkNotNullParameter(bridge2, "bridge");
        ProxyRepository proxyRepository = INSTANCE;
        proxyRepository.setBridge(bridge2);
        fixSharedConfigProxyList();
        if (FeatureManager.Companion.currentInstance().isNoVPNModeEnabled()) {
            bridge2.startToObserveConnectionState(new Function1() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProxyRepository.initialize$lambda$6(((Integer) obj).intValue());
                }
            });
            if (proxyRepository.getCachedProxies().isEmpty()) {
                fetchProxyList();
            } else if (bridge2.isProxySettingsEnabled() && bridge2.getCurrentProxy() == null) {
                proxyRepository.switchToAvailable(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialize$lambda$6(int i) {
        INSTANCE.handleConnectionState(i);
        return Unit.INSTANCE;
    }

    public static final void dispose() {
        Utils.INSTANCE.cancelRunOnUiThread(checkProxyAndSwitchRunnable);
        INSTANCE.getBridge().stopToObserveConnectionState();
    }

    public static final boolean isProxyEnabled() {
        TProxyInfo currentProxy;
        Object next;
        ProxyRepository proxyRepository = INSTANCE;
        if (!proxyRepository.getBridge().isProxySettingsEnabled() || (currentProxy = proxyRepository.getBridge().getCurrentProxy()) == null) {
            return false;
        }
        Iterator<T> it = proxyRepository.getProxyList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TProxyInfo) next).isTheSame(currentProxy)) {
                break;
            }
        }
        return next != null;
    }

    public static final void setProxyEnabled(boolean z) {
        if (z) {
            INSTANCE.switchToAvailable(true);
        } else {
            INSTANCE.getBridge().setProxySettingsEnabled(false);
        }
    }

    public static final TProxyInfo getCurrentProxy() {
        ProxyRepository proxyRepository = INSTANCE;
        TProxyInfo tProxyInfo = (TProxyInfo) CollectionsKt.firstOrNull((List) proxyRepository.getProxyList());
        return tProxyInfo == null ? proxyRepository.getBridge().getFallbackProxy() : tProxyInfo;
    }

    public final void disable() {
        setProxyEnabled(false);
        setCachedProxies(CollectionsKt.emptyList());
        getProxyList().clear();
    }

    public static final void fixSharedConfigProxyList() {
        TProxyInfo currentProxy;
        boolean zIsNoVPNModeEnabled = FeatureManager.Companion.currentInstance().isNoVPNModeEnabled();
        for (TProxyInfo tProxyInfo : INSTANCE.getProxyList()) {
            ProxyRepository proxyRepository = INSTANCE;
            proxyRepository.getBridge().removeFromSharedConfig(tProxyInfo);
            if (!zIsNoVPNModeEnabled && (currentProxy = proxyRepository.getBridge().getCurrentProxy()) != null && true == currentProxy.isTheSame(tProxyInfo)) {
                proxyRepository.getBridge().setCurrentProxy(null);
            }
        }
    }

    public static final void fetchProxyList() {
        Napier napier = Napier.INSTANCE;
        ProxyRepository proxyRepository = INSTANCE;
        Napier.d$default(napier, "fetch proxylist, isTelegaMode: " + proxyRepository.getBridge().isTelegaMode(), null, null, 6, null);
        if (proxyRepository.getBridge().isTelegaMode() || SystemClock.elapsedRealtime() - proxyRepository.getLastFetchingErrorTime() < 300000 || isFetching.getAndSet(true)) {
            return;
        }
        ApiCallbackKt.enqueueWith(ProxyRestClient.INSTANCE.getRestService(proxyRepository.getBridge().getCurrentUserId()).getProxyList(), new Function1() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProxyRepository.fetchProxyList$lambda$9((ProxyList) obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProxyRepository.fetchProxyList$lambda$10((ApiError) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchProxyList$lambda$9(ProxyList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Napier napier = Napier.INSTANCE;
        ProxyRepository proxyRepository = INSTANCE;
        Napier.d$default(napier, "fetch proxylist, save list, isTelegaMode: " + proxyRepository.getBridge().isTelegaMode(), null, null, 6, null);
        if (proxyRepository.getBridge().isTelegaMode()) {
            return Unit.INSTANCE;
        }
        List<String> proxies = list.getProxies();
        List<TProxyInfo> arrayList = new ArrayList<>();
        Iterator<T> it = proxies.iterator();
        while (it.hasNext()) {
            TProxyInfo proxy = INSTANCE.parseProxy((String) it.next());
            if (proxy != null) {
                arrayList.add(proxy);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = CollectionsKt.listOf(INSTANCE.getBridge().getFallbackProxy());
        }
        ProxyRepository proxyRepository2 = INSTANCE;
        proxyRepository2.updateList(arrayList);
        proxyRepository2.setLastFetchingErrorTime(0L);
        isFetching.set(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchProxyList$lambda$10(ApiError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Napier.w$default(Napier.INSTANCE, "Fetch proxy list error!", new Throwable(error.getMessage()), null, 4, null);
        if (error.getStatusCode() > 299) {
            INSTANCE.setLastFetchingErrorTime(SystemClock.elapsedRealtime());
        }
        isFetching.set(false);
        return Unit.INSTANCE;
    }

    private final void updateList(List<TProxyInfo> list) {
        Object next;
        Napier.d$default(Napier.INSTANCE, "update list, isTelegaMode: " + getBridge().isTelegaMode(), null, null, 6, null);
        if (getBridge().isTelegaMode()) {
            return;
        }
        fixSharedConfigProxyList();
        boolean zIsProxyEnabled = isProxyEnabled();
        Iterator it = CollectionsKt.toList(getProxyList()).iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            TProxyInfo tProxyInfo = (TProxyInfo) it.next();
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((TProxyInfo) next2).isTheSame(tProxyInfo)) {
                    obj = next2;
                    break;
                }
            }
            if (((TProxyInfo) obj) == null) {
                getProxyList().remove(tProxyInfo);
            }
        }
        for (TProxyInfo tProxyInfo2 : list) {
            Iterator<T> it3 = getProxyList().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (((TProxyInfo) next).isTheSame(tProxyInfo2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (((TProxyInfo) next) == null) {
                getProxyList().add(tProxyInfo2);
            }
        }
        CollectionsKt.sortWith(getProxyList(), proxiesComparator);
        setCachedProxies(getProxyList());
        if (zIsProxyEnabled && !isProxyEnabled()) {
            getBridge().setCurrentProxy((TProxyInfo) CollectionsKt.firstOrNull((List) getProxyList()));
        }
        if (isCurrentlyChecking.get() || !zIsProxyEnabled) {
            return;
        }
        Utils.INSTANCE.runOnUiThread(checkProxyAndSwitchRunnable);
    }

    private final void switchToAvailable(boolean z) {
        if (getBridge().isTelegaMode()) {
            return;
        }
        isCurrentlyChecking.set(false);
        if (z || isProxyEnabled()) {
            boolean z2 = false;
            for (final TProxyInfo tProxyInfo : CollectionsKt.sortedWith(getProxyList(), proxiesComparator)) {
                if (tProxyInfo.getChecking()) {
                    z2 = true;
                } else if (tProxyInfo.getAvailable()) {
                    List<TProxyInfo> proxyList = getProxyList();
                    final Function1 function1 = new Function1() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ProxyRepository.switchToAvailable$lambda$13(tProxyInfo, (TProxyInfo) obj));
                        }
                    };
                    proxyList.removeIf(new Predicate() { // from class: ru.dahl.messenger.proxy.ProxyRepository$$ExternalSyntheticLambda9
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ProxyRepository.switchToAvailable$lambda$14(function1, obj);
                        }
                    });
                    getProxyList().add(0, tProxyInfo);
                    setCachedProxies(getProxyList());
                    if (!z && !tProxyInfo.isTheSame(getBridge().getCurrentProxy())) {
                        Napier.d$default(Napier.INSTANCE, "Auto switched to Telega proxy, address = " + tProxyInfo.getAddress() + ", ping = " + tProxyInfo.getPing(), null, null, 6, null);
                    }
                    getBridge().setCurrentProxy(tProxyInfo);
                    return;
                }
            }
            if (z) {
                Bridge bridge2 = getBridge();
                TProxyInfo fallbackProxy = (TProxyInfo) CollectionsKt.firstOrNull((List) getProxyList());
                if (fallbackProxy == null) {
                    fallbackProxy = getBridge().getFallbackProxy();
                }
                bridge2.setCurrentProxy(fallbackProxy);
            }
            if (z2) {
                return;
            }
            fetchProxyList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchToAvailable$lambda$13(TProxyInfo tProxyInfo, TProxyInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isTheSame(tProxyInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchToAvailable$lambda$14(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void handleConnectionState(int i) {
        TProxyInfo currentProxy;
        Napier.d$default(Napier.INSTANCE, "handleConnectionState, isTelegaMode: " + getBridge().isTelegaMode(), null, null, 6, null);
        if (getBridge().isTelegaMode() || !isProxyEnabled()) {
            return;
        }
        if (i == 3 && (currentProxy = getBridge().getCurrentProxy()) != null) {
            INSTANCE.sendStatus(currentProxy, true);
        }
        if (getProxyList().size() <= 1) {
            return;
        }
        if (i == 4) {
            if (isCurrentlyChecking.get()) {
                return;
            }
            Utils.INSTANCE.runOnUiThreadDelayed(checkProxyAndSwitchRunnable, 10000L);
            return;
        }
        Utils.INSTANCE.cancelRunOnUiThread(checkProxyAndSwitchRunnable);
    }

    public static final void getTURNCreds(long j, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!INSTANCE.getBridge().isStableCallsEnabled(j)) {
            callback.invoke(ResultCompat.Companion.success(CollectionsKt.emptyList()));
        } else {
            ApiCallbackKt.enqueueWith(ProxyRestClient.INSTANCE.getRestService(j).getTURNCreds(), callback);
        }
    }

    private final void sendStatus(TProxyInfo tProxyInfo, boolean z) {
        if (getBridge().getCurrentUserId() == 0) {
            return;
        }
        if (z) {
            if (Intrinsics.areEqual(lastSentConnectedProxy, tProxyInfo)) {
                return;
            } else {
                lastSentConnectedProxy = tProxyInfo;
            }
        } else if (Intrinsics.areEqual(lastSentFailedProxy, tProxyInfo)) {
            return;
        } else {
            lastSentFailedProxy = tProxyInfo;
        }
        ProxyRestClient.INSTANCE.getStatsRestService(getBridge().getCurrentUserId()).sendProxyStatus(MapsKt.mapOf(TuplesKt.to(tProxyInfo.getAddress(), z ? "connected" : "failed"))).enqueue(new Callback() { // from class: ru.dahl.messenger.proxy.ProxyRepository.sendStatus.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    return;
                }
                Napier.w$default(Napier.INSTANCE, "Proxy status sending error!", new Exception(response.code() + " " + response.message()), null, 4, null);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable error) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(error, "error");
                Napier.w$default(Napier.INSTANCE, "Proxy status sending error!", error, null, 4, null);
            }
        });
    }

    private final void sendPing(String str, long j) {
        if (getBridge().getCurrentUserId() == 0) {
            return;
        }
        ProxyRestClient.INSTANCE.getStatsRestService(getBridge().getCurrentUserId()).sendProxyPingInfo(MapsKt.mapOf(TuplesKt.to(str, Long.valueOf(j)))).enqueue(new Callback() { // from class: ru.dahl.messenger.proxy.ProxyRepository.sendPing.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    return;
                }
                Napier.w$default(Napier.INSTANCE, "Proxy ping info sending error!", new Exception(response.code() + " " + response.message()), null, 4, null);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable error) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(error, "error");
                Napier.w$default(Napier.INSTANCE, "Proxy ping info sending error!", error, null, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int proxiesComparator$lambda$17(TProxyInfo tProxyInfo, TProxyInfo tProxyInfo2) {
        long ping = tProxyInfo.getPing();
        if (tProxyInfo.getPing() <= 0) {
            ping += (long) AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND;
        }
        long ping2 = tProxyInfo2.getPing();
        if (!tProxyInfo2.getAvailable()) {
            ping2 += (long) AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND;
        }
        return Intrinsics.compare(ping, ping2);
    }
}
