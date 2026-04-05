package ru.ok.android.externcalls.sdk.api;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.PeerConnection;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: compiled from: TurnStunParser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TurnStunParser {
    public static final TurnStunParser INSTANCE = new TurnStunParser();

    private TurnStunParser() {
    }

    public static final List parseTurn(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        ArrayList<String> arrayList = new ArrayList();
        reader.beginObject();
        String strNullableStringValue = null;
        String strNullableStringValue2 = null;
        while (reader.hasNext()) {
            String strName = reader.name();
            int iHashCode = strName.hashCode();
            if (iHashCode != -683415465) {
                if (iHashCode != -265713450) {
                    if (iHashCode == 3598564 && strName.equals("urls")) {
                        reader.beginArray();
                        while (reader.hasNext()) {
                            String strStringValue = reader.stringValue();
                            Intrinsics.checkNotNullExpressionValue(strStringValue, "stringValue(...)");
                            arrayList.add(strStringValue);
                        }
                        reader.endArray();
                    } else {
                        reader.skipValue();
                    }
                } else if (strName.equals("username")) {
                    strNullableStringValue2 = reader.nullableStringValue();
                } else {
                    reader.skipValue();
                }
            } else if (strName.equals("credential")) {
                strNullableStringValue = reader.nullableStringValue();
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            if (str.length() != 0) {
                arrayList2.add(PeerConnection.IceServer.builder(str).setUsername(strNullableStringValue2).setPassword(strNullableStringValue).setTlsCertPolicy(PeerConnection.TlsCertPolicy.TLS_CERT_POLICY_SECURE).createIceServer());
            }
        }
        return arrayList2;
    }

    public static final List parseStun(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        ArrayList<String> arrayList = new ArrayList();
        reader.beginObject();
        while (reader.hasNext()) {
            String strName = reader.name();
            if (strName.hashCode() == 3598564 && strName.equals("urls")) {
                reader.beginArray();
                while (reader.hasNext()) {
                    String strStringValue = reader.stringValue();
                    Intrinsics.checkNotNullExpressionValue(strStringValue, "stringValue(...)");
                    arrayList.add(strStringValue);
                }
                reader.endArray();
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            if (str.length() != 0) {
                arrayList2.add(PeerConnection.IceServer.builder(str).createIceServer());
            }
        }
        return arrayList2;
    }
}
