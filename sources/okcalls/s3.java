package okcalls;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s3 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public s3(String type, String addressWithPort, String address, String transport) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(addressWithPort, "addressWithPort");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(transport, "transport");
        this.a = type;
        this.b = addressWithPort;
        this.c = address;
        this.d = transport;
    }
}
