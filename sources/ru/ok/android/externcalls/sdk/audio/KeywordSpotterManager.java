package ru.ok.android.externcalls.sdk.audio;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeywordSpotterManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface KeywordSpotterManager {
    void setKeywordSpotterParams(KeywordSpotterParams keywordSpotterParams);

    /* JADX INFO: compiled from: KeywordSpotterManager.kt */
    public static final class KeywordSpotterConfig {
        private final Long turnOffInMs;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof KeywordSpotterConfig) && Intrinsics.areEqual(this.turnOffInMs, ((KeywordSpotterConfig) obj).turnOffInMs);
        }

        public int hashCode() {
            Long l = this.turnOffInMs;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        public String toString() {
            return "KeywordSpotterConfig(turnOffInMs=" + this.turnOffInMs + ")";
        }

        public KeywordSpotterConfig(Long l) {
            this.turnOffInMs = l;
        }

        public /* synthetic */ KeywordSpotterConfig(Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : l);
        }

        public final Long getTurnOffInMs() {
            return this.turnOffInMs;
        }
    }

    /* JADX INFO: compiled from: KeywordSpotterManager.kt */
    public static final class KeywordSpotterParams {
        private final String filePath;
        private final boolean isEnabled;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KeywordSpotterParams)) {
                return false;
            }
            KeywordSpotterParams keywordSpotterParams = (KeywordSpotterParams) obj;
            return this.isEnabled == keywordSpotterParams.isEnabled && Intrinsics.areEqual(this.filePath, keywordSpotterParams.filePath);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isEnabled) * 31;
            String str = this.filePath;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "KeywordSpotterParams(isEnabled=" + this.isEnabled + ", filePath=" + this.filePath + ")";
        }

        public KeywordSpotterParams(boolean z, String str) {
            this.isEnabled = z;
            this.filePath = str;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public final String getFilePath() {
            return this.filePath;
        }
    }
}
