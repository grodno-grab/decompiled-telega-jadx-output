package tech.kwik.core.stream;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class StreamOutputStream extends OutputStream {
    abstract void abort();

    abstract void reset(long j);

    protected abstract void resetOutputStream();

    protected abstract void stopFlowControl();
}
