package ru.ok.android.webrtc.utils;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class HangupInfo {
    public final Set errorSet;
    public final String explanationHtml;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HangupError {
        public static final HangupError ONE_VIDEO_TIMEOUT;
        public static final /* synthetic */ HangupError[] a;

        static {
            HangupError hangupError = new HangupError();
            ONE_VIDEO_TIMEOUT = hangupError;
            a = new HangupError[]{hangupError};
        }

        public static HangupError fromCode(int i) {
            for (HangupError hangupError : values()) {
                hangupError.getClass();
                if (i == 1) {
                    return hangupError;
                }
            }
            return null;
        }

        public static HangupError valueOf(String str) {
            return (HangupError) Enum.valueOf(HangupError.class, str);
        }

        public static HangupError[] values() {
            return (HangupError[]) a.clone();
        }
    }

    public boolean shouldSuggestReconnect() {
        return this.errorSet.contains(HangupError.ONE_VIDEO_TIMEOUT);
    }

    public HangupInfo(Set set, String str) {
        this.errorSet = set == null ? Collections.EMPTY_SET : set;
        this.explanationHtml = str;
    }
}
