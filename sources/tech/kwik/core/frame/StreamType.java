package tech.kwik.core.frame;

/* JADX INFO: loaded from: classes5.dex */
enum StreamType {
    ClientInitiatedBidirectional(0, "CIB"),
    ServerInitiatedBidirectional(1, "SIB"),
    ClientInitiatedUnidirectional(2, "CIU"),
    ServerInitiatedUnidirectional(3, "SIU");

    public final String abbrev;
    public final int value;

    StreamType(int i, String str) {
        this.value = i;
        this.abbrev = str;
    }
}
