package j$.time.temporal;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m implements l {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ m(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // j$.time.temporal.l
    public final Temporal d(Temporal temporal) {
        switch (this.a) {
            case 0:
                int iJ = temporal.j(a.DAY_OF_WEEK);
                int i = this.b;
                if (iJ == i) {
                    return temporal;
                }
                return temporal.b(iJ - i >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            default:
                int iJ2 = temporal.j(a.DAY_OF_WEEK);
                int i2 = this.b;
                if (iJ2 == i2) {
                    return temporal;
                }
                return temporal.f(i2 - iJ2 >= 0 ? 7 - r1 : -r1, ChronoUnit.DAYS);
        }
    }
}
