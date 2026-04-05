package j$.time.format;

import java.util.ArrayList;

/* JADX INFO: renamed from: j$.time.format.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
final class C0795e implements InterfaceC0796f {
    private final InterfaceC0796f[] a;
    private final boolean b;

    C0795e(ArrayList arrayList, boolean z) {
        this((InterfaceC0796f[]) arrayList.toArray(new InterfaceC0796f[arrayList.size()]), z);
    }

    C0795e(InterfaceC0796f[] interfaceC0796fArr, boolean z) {
        this.a = interfaceC0796fArr;
        this.b = z;
    }

    public final C0795e a() {
        return !this.b ? this : new C0795e(this.a, false);
    }

    @Override // j$.time.format.InterfaceC0796f
    public final boolean q(z zVar, StringBuilder sb) {
        int length = sb.length();
        boolean z = this.b;
        if (z) {
            zVar.g();
        }
        try {
            for (InterfaceC0796f interfaceC0796f : this.a) {
                if (!interfaceC0796f.q(zVar, sb)) {
                    sb.setLength(length);
                    return true;
                }
            }
            if (z) {
                zVar.a();
            }
            return true;
        } finally {
            if (z) {
                zVar.a();
            }
        }
    }

    @Override // j$.time.format.InterfaceC0796f
    public final int s(w wVar, CharSequence charSequence, int i) {
        boolean z = this.b;
        InterfaceC0796f[] interfaceC0796fArr = this.a;
        if (z) {
            wVar.r();
            int iS = i;
            for (InterfaceC0796f interfaceC0796f : interfaceC0796fArr) {
                iS = interfaceC0796f.s(wVar, charSequence, iS);
                if (iS < 0) {
                    wVar.f(false);
                    return i;
                }
            }
            wVar.f(true);
            return iS;
        }
        for (InterfaceC0796f interfaceC0796f2 : interfaceC0796fArr) {
            i = interfaceC0796f2.s(wVar, charSequence, i);
            if (i < 0) {
                break;
            }
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        InterfaceC0796f[] interfaceC0796fArr = this.a;
        if (interfaceC0796fArr != null) {
            boolean z = this.b;
            sb.append(z ? "[" : "(");
            for (InterfaceC0796f interfaceC0796f : interfaceC0796fArr) {
                sb.append(interfaceC0796f);
            }
            sb.append(z ? "]" : ")");
        }
        return sb.toString();
    }
}
