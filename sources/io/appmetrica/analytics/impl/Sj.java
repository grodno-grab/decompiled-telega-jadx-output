package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Sj {
    public final String a;
    public final String b;

    public Sj(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String toString() {
        return "SelfReportingLazyEvent(eventName='" + this.a + "', eventValue='" + this.b + "')";
    }
}
