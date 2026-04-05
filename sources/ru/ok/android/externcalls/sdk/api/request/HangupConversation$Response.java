package ru.ok.android.externcalls.sdk.api.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: compiled from: HangupConversation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HangupConversation$Response {
    public static final Companion Companion = new Companion(null);
    private static final JsonParser PARSER = new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.request.HangupConversation$Response$$ExternalSyntheticLambda0
        @Override // ru.ok.android.api.json.JsonParser
        public final Object parse(JsonReader jsonReader) {
            return HangupConversation$Response.PARSER$lambda$0(jsonReader);
        }
    };

    /* JADX INFO: compiled from: HangupConversation.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JsonParser getPARSER() {
            return HangupConversation$Response.PARSER;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HangupConversation$Response PARSER$lambda$0(JsonReader it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new HangupConversation$Response();
    }
}
