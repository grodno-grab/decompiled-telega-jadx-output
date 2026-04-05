package ru.ok.android.externcalls.sdk.api.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: compiled from: JoinConversation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class JoinConversation$Response {
    public static final Companion Companion = new Companion(null);
    private static final JsonParser PARSER = new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.request.JoinConversation$Response$$ExternalSyntheticLambda0
        @Override // ru.ok.android.api.json.JsonParser
        public final Object parse(JsonReader jsonReader) {
            return JoinConversation$Response.PARSER$lambda$0(jsonReader);
        }
    };
    private final int deviceIndex;
    private final String endpoint;
    private final boolean p2pForbidden;
    private final String wtEndpoint;

    public JoinConversation$Response(boolean z, String endpoint, String wtEndpoint, int i) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(wtEndpoint, "wtEndpoint");
        this.p2pForbidden = z;
        this.endpoint = endpoint;
        this.wtEndpoint = wtEndpoint;
        this.deviceIndex = i;
    }

    public final boolean getP2pForbidden() {
        return this.p2pForbidden;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getWtEndpoint() {
        return this.wtEndpoint;
    }

    /* JADX INFO: compiled from: JoinConversation.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JsonParser getPARSER() {
            return JoinConversation$Response.PARSER;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final JoinConversation$Response PARSER$lambda$0(JsonReader it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.beginObject();
        boolean zBooleanValue = false;
        String strStringValue = "";
        String strStringValue2 = strStringValue;
        int iIntValue = 0;
        while (it.hasNext()) {
            String strName = it.name();
            switch (strName.hashCode()) {
                case -17633304:
                    if (!strName.equals("p2p_forbidden")) {
                        it.stringValue();
                    } else {
                        zBooleanValue = it.booleanValue();
                    }
                    break;
                case 781502804:
                    if (!strName.equals("device_idx")) {
                        it.stringValue();
                    } else {
                        iIntValue = it.intValue();
                    }
                    break;
                case 1422043319:
                    if (!strName.equals("wt_endpoint")) {
                        it.stringValue();
                    } else {
                        strStringValue2 = it.stringValue();
                        Intrinsics.checkNotNullExpressionValue(strStringValue2, "stringValue(...)");
                    }
                    break;
                case 1741102485:
                    if (!strName.equals("endpoint")) {
                        it.stringValue();
                    } else {
                        strStringValue = it.stringValue();
                        Intrinsics.checkNotNullExpressionValue(strStringValue, "stringValue(...)");
                    }
                    break;
                default:
                    it.stringValue();
                    break;
            }
        }
        it.endObject();
        return new JoinConversation$Response(zBooleanValue, strStringValue, strStringValue2, iIntValue);
    }
}
