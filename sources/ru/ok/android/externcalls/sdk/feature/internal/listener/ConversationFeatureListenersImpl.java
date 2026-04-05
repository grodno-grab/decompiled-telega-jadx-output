package ru.ok.android.externcalls.sdk.feature.internal.listener;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.feature.roles.FeatureRoles;
import ru.ok.android.webrtc.features.CallFeature;
import ru.ok.android.webrtc.signaling.feature.event.CallFeatureSetChangedEvent;
import ru.ok.android.webrtc.signaling.feature.event.CallFeaturesPerRoleChangedEvent;

/* JADX INFO: compiled from: ConversationFeatureListenersImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationFeatureListenersImpl implements ConversationFeatureListeners {
    private final EnumMap listenersMap = new EnumMap(CallFeature.class);
    private Set enabledFeatureSet = SetsKt.emptySet();
    private Map featureRolesMap = MapsKt.emptyMap();

    public final void onFeatureSetChanged(CallFeatureSetChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Set features = event.getFeatures();
        notifyListenersWithNewEnabledFeatures(this.enabledFeatureSet, features);
        this.enabledFeatureSet = features;
    }

    public final void onFeaturesPerRoleChanged(CallFeaturesPerRoleChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map featuresRolesMap = getFeaturesRolesMap(event);
        notifyListenersWithNewFeaturesRoles(this.featureRolesMap, featuresRolesMap);
        this.featureRolesMap = featuresRolesMap;
    }

    private final Map getFeaturesRolesMap(CallFeaturesPerRoleChangedEvent callFeaturesPerRoleChangedEvent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (CallFeature callFeature : CallFeature.values()) {
            Set set = (Set) callFeaturesPerRoleChangedEvent.getFeaturesPerRole().get(callFeature);
            if (set == null || set.isEmpty()) {
                linkedHashMap.put(callFeature, FeatureRoles.EnabledForAll.INSTANCE);
            } else {
                linkedHashMap.put(callFeature, new FeatureRoles.EnabledForRoles(set));
            }
        }
        return linkedHashMap;
    }

    private final void notifyListenersWithNewEnabledFeatures(Set set, Set set2) {
        Iterator it = SetsKt.minus(set, (Iterable) set2).iterator();
        while (it.hasNext()) {
            Set set3 = (Set) this.listenersMap.get((CallFeature) it.next());
            if (set3 != null) {
                Intrinsics.checkNotNull(set3);
                Iterator it2 = set3.iterator();
                if (it2.hasNext()) {
                    WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it2.next());
                    throw null;
                }
            }
        }
        Iterator it3 = SetsKt.minus(set2, (Iterable) set).iterator();
        while (it3.hasNext()) {
            Set set4 = (Set) this.listenersMap.get((CallFeature) it3.next());
            if (set4 != null) {
                Intrinsics.checkNotNull(set4);
                Iterator it4 = set4.iterator();
                if (it4.hasNext()) {
                    WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it4.next());
                    throw null;
                }
            }
        }
    }

    private final void notifyListenersWithNewFeaturesRoles(Map map, Map map2) {
        Set set;
        for (CallFeature callFeature : SetsKt.plus(map.keySet(), (Iterable) map2.keySet())) {
            if (!Intrinsics.areEqual(map.get(callFeature), map2.get(callFeature)) && (set = (Set) this.listenersMap.get(callFeature)) != null) {
                Iterator it = set.iterator();
                if (it.hasNext()) {
                    WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                    FeatureRoles.Companion companion = FeatureRoles.Companion;
                    Object objCreateDisabledForAll = map2.get(callFeature);
                    if (objCreateDisabledForAll == null) {
                        objCreateDisabledForAll = companion.createDisabledForAll();
                    }
                    throw null;
                }
            }
        }
    }
}
