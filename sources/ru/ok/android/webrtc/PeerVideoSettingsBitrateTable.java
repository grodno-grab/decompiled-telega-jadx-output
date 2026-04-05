package ru.ok.android.webrtc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.PeerVideoSettingsBitrateTable;

/* JADX INFO: loaded from: classes5.dex */
public final class PeerVideoSettingsBitrateTable {
    public static final Companion Companion = new Companion(null);
    public final Map a;

    public static final class Bitrate {
        public final int a;
        public final int b;

        public Bitrate(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bitrate)) {
                return false;
            }
            Bitrate bitrate = (Bitrate) obj;
            return this.a == bitrate.a && this.b == bitrate.b;
        }

        public final int getBitrate() {
            return this.b;
        }

        public final int getDimension() {
            return this.a;
        }

        public int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
        }

        public String toString() {
            return "Bitrate(dimension=" + this.a + ", bitrate=" + this.b + ")";
        }
    }

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final PeerVideoSettingsBitrateTable fromJson(JSONObject json) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONArray jSONArrayNames = json.names();
            if (jSONArrayNames == null) {
                jSONArrayNames = new JSONArray();
            }
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArrayNames.getString(i);
                JSONArray jSONArray = json.getJSONArray(string);
                ArrayList arrayList = new ArrayList();
                int length2 = jSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    if (jSONObject.has("dimension") && jSONObject.has("bitrate")) {
                        arrayList.add(new Bitrate(jSONObject.getInt("dimension"), jSONObject.getInt("bitrate")));
                    }
                }
                Intrinsics.checkNotNull(string);
                String lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                linkedHashMap.put(lowerCase, CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: ru.ok.android.webrtc.PeerVideoSettingsBitrateTable$Companion$fromJson$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((PeerVideoSettingsBitrateTable.Bitrate) obj).getBitrate()), Integer.valueOf(((PeerVideoSettingsBitrateTable.Bitrate) obj2).getBitrate()));
                    }
                }));
            }
            return new PeerVideoSettingsBitrateTable(linkedHashMap);
        }
    }

    public PeerVideoSettingsBitrateTable(Map bitrateTables) {
        Intrinsics.checkNotNullParameter(bitrateTables, "bitrateTables");
        this.a = bitrateTables;
    }

    public static final PeerVideoSettingsBitrateTable fromJson(JSONObject jSONObject) {
        return Companion.fromJson(jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PeerVideoSettingsBitrateTable) && Intrinsics.areEqual(this.a, ((PeerVideoSettingsBitrateTable) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "PeerVideoSettingsBitrateTable(bitrateTables=" + this.a + ")";
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getBitrate(int r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.PeerVideoSettingsBitrateTable.getBitrate(int, java.lang.String):int");
    }
}
