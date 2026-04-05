package ru.ok.android.externcalls.sdk.api;

import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: compiled from: CallInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallInfo {
    public static final Companion Companion;
    private static final JsonParser PARSER;
    public final String clientType;
    public final int deviceIndex;
    public final String endpoint;
    public final String id;
    public final boolean isConcurrent;
    public final boolean isP2PForbidden;
    public final String joinLink;
    public final List stunServer;
    public final String token;
    public final List turnServer;
    public final String wtEndpoint;

    public CallInfo(String str, String str2, String str3, String str4, String str5, String str6, boolean z, List turnServer, List stunServer, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(turnServer, "turnServer");
        Intrinsics.checkNotNullParameter(stunServer, "stunServer");
        this.endpoint = str;
        this.wtEndpoint = str2;
        this.id = str3;
        this.token = str4;
        this.clientType = str5;
        this.joinLink = str6;
        this.isConcurrent = z;
        this.turnServer = turnServer;
        this.stunServer = stunServer;
        this.isP2PForbidden = z2;
        this.deviceIndex = i;
    }

    public /* synthetic */ CallInfo(String str, String str2, String str3, String str4, String str5, String str6, boolean z, List list, List list2, boolean z2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) == 0 ? str6 : null, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list, (i2 & 256) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 512) != 0 ? false : z2, (i2 & 1024) == 0 ? i : 0);
    }

    public final ConversationParams toParams() {
        ConversationParams conversationParams = new ConversationParams();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.turnServer);
        linkedList.addAll(this.stunServer);
        conversationParams.id = this.id;
        conversationParams.clientType = this.clientType;
        conversationParams.endpoint = this.endpoint;
        conversationParams.token = this.token;
        conversationParams.stunTurnServers = linkedList;
        return conversationParams;
    }

    /* JADX INFO: compiled from: CallInfo.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JsonParser getPARSER() {
            return CallInfo.PARSER;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final CallInfo parse(JsonReader jsonReader) {
            List listEmptyList = CollectionsKt.emptyList();
            List listEmptyList2 = CollectionsKt.emptyList();
            jsonReader.beginObject();
            List turn = listEmptyList;
            List stun = listEmptyList2;
            String strStringValue = null;
            String strStringValue2 = null;
            String strStringValue3 = null;
            String strStringValue4 = null;
            String strStringValue5 = null;
            String strStringValue6 = null;
            boolean zBooleanValue = false;
            boolean zBooleanValue2 = false;
            int iIntValue = 0;
            while (jsonReader.hasNext()) {
                String strName = jsonReader.name();
                switch (strName.hashCode()) {
                    case -494324241:
                        if (!strName.equals("join_link")) {
                            jsonReader.skipValue();
                        } else {
                            strStringValue6 = jsonReader.stringValue();
                        }
                        break;
                    case -173671634:
                        if (!strName.equals("client_type")) {
                            jsonReader.skipValue();
                        } else {
                            strStringValue5 = jsonReader.stringValue();
                        }
                        break;
                    case -17633304:
                        if (!strName.equals("p2p_forbidden")) {
                            jsonReader.skipValue();
                        } else {
                            zBooleanValue2 = jsonReader.booleanValue();
                        }
                        break;
                    case 3355:
                        if (!strName.equals("id")) {
                            jsonReader.skipValue();
                        } else {
                            strStringValue3 = jsonReader.stringValue();
                        }
                        break;
                    case 110541305:
                        if (!strName.equals("token")) {
                            jsonReader.skipValue();
                        } else {
                            strStringValue4 = jsonReader.stringValue();
                        }
                        break;
                    case 781502804:
                        if (!strName.equals("device_idx")) {
                            jsonReader.skipValue();
                        } else {
                            iIntValue = jsonReader.intValue();
                        }
                        break;
                    case 828977132:
                        if (!strName.equals("is_concurrent")) {
                            jsonReader.skipValue();
                        } else {
                            zBooleanValue = jsonReader.booleanValue();
                        }
                        break;
                    case 836670789:
                        if (!strName.equals("turn_server")) {
                            jsonReader.skipValue();
                        } else {
                            turn = TurnStunParser.parseTurn(jsonReader);
                        }
                        break;
                    case 1422043319:
                        if (!strName.equals("wt_endpoint")) {
                            jsonReader.skipValue();
                        } else {
                            strStringValue2 = jsonReader.stringValue();
                        }
                        break;
                    case 1702739560:
                        if (!strName.equals("stun_server")) {
                            jsonReader.skipValue();
                        } else {
                            stun = TurnStunParser.parseStun(jsonReader);
                        }
                        break;
                    case 1741102485:
                        if (!strName.equals("endpoint")) {
                            jsonReader.skipValue();
                        } else {
                            strStringValue = jsonReader.stringValue();
                        }
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            return new CallInfo(strStringValue, strStringValue2, strStringValue3, strStringValue4, strStringValue5, strStringValue6, zBooleanValue, turn, stun, zBooleanValue2, iIntValue);
        }
    }

    static {
        final Companion companion = new Companion(null);
        Companion = companion;
        PARSER = new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.CallInfo$$ExternalSyntheticLambda0
            @Override // ru.ok.android.api.json.JsonParser
            public final Object parse(JsonReader jsonReader) {
                return companion.parse(jsonReader);
            }
        };
    }
}
