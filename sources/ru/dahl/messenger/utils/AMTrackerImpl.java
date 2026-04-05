package ru.dahl.messenger.utils;

import android.app.Application;
import android.util.Log;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.AMTrackerImpl;

/* JADX INFO: compiled from: AMTrackerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AMTrackerImpl implements TrackerInterface {
    private final Set<String> trackedEvents = new LinkedHashSet();

    @Override // ru.dahl.messenger.utils.TrackerInterface
    public void initTracker(String sdkKey, Application application) {
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        Intrinsics.checkNotNullParameter(application, "application");
        AppMetricaConfig.Builder builderNewConfigBuilder = AppMetricaConfig.newConfigBuilder(sdkKey);
        Intrinsics.checkNotNullExpressionValue(builderNewConfigBuilder, "newConfigBuilder(...)");
        builderNewConfigBuilder.withDispatchPeriodSeconds(300);
        AppMetrica.activate(application, builderNewConfigBuilder.build());
        AppMetrica.enableActivityAutoTracking(application);
        AppMetrica.requestDeferredDeeplink(new DeferredDeeplinkListener() { // from class: ru.dahl.messenger.utils.AMTrackerImpl.initTracker.1
            @Override // io.appmetrica.analytics.DeferredDeeplinkListener
            public void onDeeplinkLoaded(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Log.d("Tracker", "trackAttribution: , " + p0);
            }

            @Override // io.appmetrica.analytics.DeferredDeeplinkListener
            public void onError(DeferredDeeplinkListener.Error p0, String str) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Log.d("Tracker", "trackAttribution: , " + p0 + " , " + str);
            }
        });
        AppMetrica.requestDeferredDeeplinkParameters(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.utils.AMTrackerImpl$initTracker$2, reason: invalid class name */
    /* JADX INFO: compiled from: AMTrackerImpl.kt */
    public static final class AnonymousClass2 implements DeferredDeeplinkParametersListener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence onParametersLoaded$lambda$0(Map.Entry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getKey() + "=" + it.getValue();
        }

        @Override // io.appmetrica.analytics.DeferredDeeplinkParametersListener
        public void onParametersLoaded(Map<String, String> parameters) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Log.d("Tracker", "trackAttribution: , " + CollectionsKt.joinToString$default(parameters.entrySet(), ", ", null, null, 0, null, new Function1() { // from class: ru.dahl.messenger.utils.AMTrackerImpl$initTracker$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AMTrackerImpl.AnonymousClass2.onParametersLoaded$lambda$0((Map.Entry) obj);
                }
            }, 30, null));
            for (String str : parameters.keySet()) {
                if (Intrinsics.areEqual(str, "referrer")) {
                    DahlSettings dahlSettings = DahlSettings.INSTANCE;
                    String str2 = parameters.get(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    dahlSettings.putString(Tracker.REF_DEEPLINK, str2);
                }
            }
        }

        @Override // io.appmetrica.analytics.DeferredDeeplinkParametersListener
        public void onError(DeferredDeeplinkParametersListener.Error error, String referrer) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(referrer, "referrer");
            Log.d("Tracker", "trackAttribution: , " + error + " , " + referrer);
        }
    }

    @Override // ru.dahl.messenger.utils.TrackerInterface
    public void trackLoginEvent(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        AppMetrica.reportEvent(Tracker.EVENT_AUTH_SUCCESS);
    }

    @Override // ru.dahl.messenger.utils.TrackerInterface
    public void setUserId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        AppMetrica.setUserProfileID(id);
    }

    @Override // ru.dahl.messenger.utils.TrackerInterface
    public void trackEvent(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AppMetrica.reportEvent(name);
    }

    @Override // ru.dahl.messenger.utils.TrackerInterface
    public void trackEvent(String name, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (map != null) {
            map.put(Tracker.PARAM_VPN_ENABLED, String.valueOf(DahlInitializer.INSTANCE.getBridge().isVpnEnabled()));
        }
        AppMetrica.reportEvent(name, (Map<String, Object>) (map != null ? MapsKt.toMap(map) : null));
    }

    @Override // ru.dahl.messenger.utils.TrackerInterface
    public void trackMessageEvent(String name, int i, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = name + i;
        if (this.trackedEvents.contains(str)) {
            return;
        }
        AppMetrica.reportEvent(name, (Map<String, Object>) (map != null ? MapsKt.toMap(map) : null));
        this.trackedEvents.add(str);
    }
}
