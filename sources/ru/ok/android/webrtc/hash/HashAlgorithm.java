package ru.ok.android.webrtc.hash;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class HashAlgorithm {
    public static final HashAlgorithm MD5;
    public static final HashAlgorithm SHA1;
    public static final HashAlgorithm SHA256;
    public static final /* synthetic */ HashAlgorithm[] b;
    public static final /* synthetic */ EnumEntries c;
    public final String a;

    static {
        HashAlgorithm hashAlgorithm = new HashAlgorithm("MD5", 0, "MD5");
        MD5 = hashAlgorithm;
        HashAlgorithm hashAlgorithm2 = new HashAlgorithm("SHA1", 1, "SHA-1");
        SHA1 = hashAlgorithm2;
        HashAlgorithm hashAlgorithm3 = new HashAlgorithm("SHA256", 2, "SHA-256");
        SHA256 = hashAlgorithm3;
        HashAlgorithm[] hashAlgorithmArr = {hashAlgorithm, hashAlgorithm2, hashAlgorithm3};
        b = hashAlgorithmArr;
        c = EnumEntriesKt.enumEntries(hashAlgorithmArr);
    }

    public HashAlgorithm(String str, int i, String str2) {
        this.a = str2;
    }

    public static HashAlgorithm valueOf(String str) {
        return (HashAlgorithm) Enum.valueOf(HashAlgorithm.class, str);
    }

    public static HashAlgorithm[] values() {
        return (HashAlgorithm[]) b.clone();
    }

    public final String getStringValue() {
        return this.a;
    }
}
