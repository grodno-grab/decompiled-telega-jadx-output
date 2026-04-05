package ru.ok.android.webrtc.signaling.feature;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.features.CallFeature;

/* JADX INFO: loaded from: classes5.dex */
public final class CallFeatureParser {
    public final CallFeature getFeatureFromValue(String feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        int iHashCode = feature.hashCode();
        if (iHashCode == -2105248304) {
            if (feature.equals("MOVIE_SHARE")) {
                return CallFeature.MOVIE_SHARE;
            }
            return null;
        }
        if (iHashCode == -1881579439) {
            if (feature.equals("RECORD")) {
                return CallFeature.RECORD;
            }
            return null;
        }
        if (iHashCode == -1284823979) {
            if (feature.equals("ADD_PARTICIPANT")) {
                return CallFeature.ADD_PARTICIPANT;
            }
            return null;
        }
        if (iHashCode == 65120 && feature.equals("ASR")) {
            return CallFeature.ASR_RECORD;
        }
        return null;
    }
}
