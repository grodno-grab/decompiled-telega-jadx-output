package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Ue implements Rc {
    public final Context a;
    public final String b;
    public final String c;

    public Ue(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    public final Ue a(Context context, String str, String str2) {
        return new Ue(context, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ue)) {
            return false;
        }
        Ue ue = (Ue) obj;
        return Intrinsics.areEqual(this.a, ue.a) && Intrinsics.areEqual(this.b, ue.b) && Intrinsics.areEqual(this.c, ue.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PreferencesBasedModuleEntryPoint(context=" + this.a + ", prefName=" + this.b + ", prefValueName=" + this.c + ')';
    }

    public static Ue a(Ue ue, Context context, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            context = ue.a;
        }
        if ((i & 2) != 0) {
            str = ue.b;
        }
        if ((i & 4) != 0) {
            str2 = ue.c;
        }
        ue.getClass();
        return new Ue(context, str, str2);
    }

    @Override // io.appmetrica.analytics.impl.Rc
    public final String a() {
        String string = this.a.getSharedPreferences(this.b, 0).getString(this.c, "");
        return string == null ? "" : string;
    }
}
