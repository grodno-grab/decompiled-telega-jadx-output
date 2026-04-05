package okcalls;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class r3 {
    public static final /* synthetic */ r3[] a;

    static {
        r3[] r3VarArr = {new r3("ATTENDEE", 0), new r3("HAND_UP", 1), new r3("FEEDBACK", 2)};
        a = r3VarArr;
        EnumEntriesKt.enumEntries(r3VarArr);
    }

    public r3(String str, int i) {
    }

    public static r3 valueOf(String str) {
        return (r3) Enum.valueOf(r3.class, str);
    }

    public static r3[] values() {
        return (r3[]) a.clone();
    }
}
