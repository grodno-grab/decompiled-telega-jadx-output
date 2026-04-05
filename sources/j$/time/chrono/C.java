package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
public final class C implements l {
    public static final C BEFORE_ROC;
    public static final C ROC;
    private static final /* synthetic */ C[] a;

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) a.clone();
    }

    static {
        C c = new C("BEFORE_ROC", 0);
        BEFORE_ROC = c;
        C c2 = new C("ROC", 1);
        ROC = c2;
        a = new C[]{c, c2};
    }

    @Override // j$.time.chrono.l
    public final int q() {
        return ordinal();
    }
}
