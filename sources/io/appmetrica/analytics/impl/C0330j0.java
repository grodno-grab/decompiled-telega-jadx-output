package io.appmetrica.analytics.impl;

import android.util.Pair;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0330j0 {
    public Fc a;
    public long b;
    public boolean c;
    public final C0551rl d;

    public C0330j0(String str, long j, C0551rl c0551rl) {
        this.b = j;
        try {
            this.a = new Fc(str);
        } catch (Throwable unused) {
            this.a = new Fc();
        }
        this.d = c0551rl;
    }

    public final synchronized void a(Pair pair) {
        if (this.d.b(this.a, (String) pair.first, (String) pair.second)) {
            this.c = true;
        }
    }

    public final synchronized String toString() {
        return "Map size " + this.a.size() + ". Is changed " + this.c + ". Current revision " + this.b;
    }

    public final synchronized C0305i0 a() {
        try {
            if (this.c) {
                this.b++;
                this.c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new C0305i0(AbstractC0264gb.b(this.a), this.b);
    }
}
