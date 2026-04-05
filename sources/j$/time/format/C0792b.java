package j$.time.format;

import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: j$.time.format.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
final class C0792b extends C {
    final /* synthetic */ B e;

    C0792b(B b) {
        this.e = b;
    }

    @Override // j$.time.format.C
    public final String d(j$.time.chrono.k kVar, j$.time.temporal.p pVar, long j, TextStyle textStyle, Locale locale) {
        return this.e.a(j, textStyle);
    }

    @Override // j$.time.format.C
    public final String e(j$.time.temporal.p pVar, long j, TextStyle textStyle, Locale locale) {
        return this.e.a(j, textStyle);
    }

    @Override // j$.time.format.C
    public final Iterator f(j$.time.chrono.k kVar, j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        return this.e.b(textStyle);
    }

    @Override // j$.time.format.C
    public final Iterator g(j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        return this.e.b(textStyle);
    }
}
