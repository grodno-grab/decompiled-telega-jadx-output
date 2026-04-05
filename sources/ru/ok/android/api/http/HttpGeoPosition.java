package ru.ok.android.api.http;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpGeoPosition.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface HttpGeoPosition {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final HttpGeoPosition NONE = new None();

    /* JADX INFO: compiled from: HttpGeoPosition.kt */
    public static final class None implements HttpGeoPosition {
        @Override // ru.ok.android.api.http.HttpGeoPosition
        public String getGeoPosition() {
            return null;
        }

        @Override // ru.ok.android.api.http.HttpGeoPosition
        public void sentGeoPosition(String position) {
            Intrinsics.checkNotNullParameter(position, "position");
        }
    }

    String getGeoPosition();

    void sentGeoPosition(String str);

    /* JADX INFO: compiled from: HttpGeoPosition.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
