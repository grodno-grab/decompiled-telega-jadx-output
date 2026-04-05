package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Z3 {
    public final String a;
    public final Integer b;
    public final String c;

    public Z3(String str, Integer num, String str2) {
        this.a = str;
        this.b = num;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Z3.class != obj.getClass()) {
            return false;
        }
        Z3 z3 = (Z3) obj;
        if (!this.a.equals(z3.a)) {
            return false;
        }
        Integer num = this.b;
        if (num == null ? z3.b != null : !num.equals(z3.b)) {
            return false;
        }
        String str = this.c;
        String str2 = z3.c;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }
}
