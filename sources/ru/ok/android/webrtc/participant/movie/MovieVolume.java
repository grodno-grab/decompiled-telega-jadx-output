package ru.ok.android.webrtc.participant.movie;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MovieVolume {
    public static final Companion Companion = new Companion(null);
    public static final float b = m18491constructorimpl(0.0f);
    public static final float c = m18491constructorimpl(1.0f);

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX INFO: renamed from: getMUTED-_pGdNCs, reason: not valid java name */
        public final float m18495getMUTED_pGdNCs() {
            return MovieVolume.b;
        }
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float m18491constructorimpl(float f) {
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException("Gain must be in range of 0f and 1f");
        }
        return f;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m18492equalsimpl0(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m18493hashCodeimpl(float f) {
        return Float.hashCode(f);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m18494toStringimpl(float f) {
        return "MovieVolume(value=" + f + ")";
    }
}
