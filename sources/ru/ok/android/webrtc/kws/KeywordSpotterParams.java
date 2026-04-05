package ru.ok.android.webrtc.kws;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.NativeDoubleArrayConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final class KeywordSpotterParams {
    public final boolean a;
    public final String b;
    public final NativeDoubleArrayConsumer.Consumer c;

    public KeywordSpotterParams(boolean z, String str, NativeDoubleArrayConsumer.Consumer consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.a = z;
        this.b = str;
        this.c = consumer;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordSpotterParams)) {
            return false;
        }
        KeywordSpotterParams keywordSpotterParams = (KeywordSpotterParams) obj;
        return this.a == keywordSpotterParams.a && Intrinsics.areEqual(this.b, keywordSpotterParams.b) && Intrinsics.areEqual(this.c, keywordSpotterParams.c);
    }

    public final NativeDoubleArrayConsumer.Consumer getConsumer() {
        return this.c;
    }

    public final String getFilePath() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean isEnabled() {
        return this.a;
    }

    public String toString() {
        return "KeywordSpotterParams(isEnabled=" + this.a + ", filePath=" + this.b + ", consumer=" + this.c + ")";
    }
}
