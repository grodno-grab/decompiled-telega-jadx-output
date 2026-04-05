package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C0101a3 implements InterfaceC0127b3 {
    public final int a;

    public C0101a3(int i) {
        this.a = i;
    }

    public static InterfaceC0127b3 a(InterfaceC0127b3... interfaceC0127b3Arr) {
        return new C0101a3(b(interfaceC0127b3Arr));
    }

    public static int b(InterfaceC0127b3... interfaceC0127b3Arr) {
        int bytesTruncated = 0;
        for (InterfaceC0127b3 interfaceC0127b3 : interfaceC0127b3Arr) {
            if (interfaceC0127b3 != null) {
                bytesTruncated = interfaceC0127b3.getBytesTruncated() + bytesTruncated;
            }
        }
        return bytesTruncated;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0127b3
    public final int getBytesTruncated() {
        return this.a;
    }

    public String toString() {
        return "BytesTruncatedInfo{bytesTruncated=" + this.a + '}';
    }
}
