package tech.kwik.core.stream;

/* JADX INFO: loaded from: classes5.dex */
public interface StreamElement extends Comparable {
    int getLength();

    long getOffset();

    byte[] getStreamData();

    long getUpToOffset();

    boolean isFinal();
}
