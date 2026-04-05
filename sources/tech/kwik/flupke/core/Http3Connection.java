package tech.kwik.flupke.core;

import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public interface Http3Connection {
    void addSettingsParameter(long j, long j2);

    HttpStream createBidirectionalStream();

    Optional getPeerSettingsParameter(long j);

    void registerUnidirectionalStreamType(long j, Consumer consumer);
}
