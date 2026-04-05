package ru.ok.android.externcalls.sdk.ml.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AvailableMLFeatureInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MLFeatureType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MLFeatureType[] $VALUES;
    private final String prefsKey;
    private final String subDirName;
    public static final MLFeatureType WS = new MLFeatureType("WS", 0, "ws", "ws");
    public static final MLFeatureType NS = new MLFeatureType("NS", 1, "ns", "ns");

    private static final /* synthetic */ MLFeatureType[] $values() {
        return new MLFeatureType[]{WS, NS};
    }

    public static MLFeatureType valueOf(String str) {
        return (MLFeatureType) Enum.valueOf(MLFeatureType.class, str);
    }

    public static MLFeatureType[] values() {
        return (MLFeatureType[]) $VALUES.clone();
    }

    private MLFeatureType(String str, int i, String str2, String str3) {
        this.prefsKey = str2;
        this.subDirName = str3;
    }

    public final String getPrefsKey() {
        return this.prefsKey;
    }

    public final String getSubDirName() {
        return this.subDirName;
    }

    static {
        MLFeatureType[] mLFeatureTypeArr$values = $values();
        $VALUES = mLFeatureTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mLFeatureTypeArr$values);
    }
}
