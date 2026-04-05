package tech.kwik.flupke.httpclient;

import java.util.Optional;
import java.util.stream.Stream;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class HttpHeaders$$ExternalSyntheticBackport1 {
    public static /* synthetic */ Stream m(Optional optional) {
        return optional.isPresent() ? Stream.of(optional.get()) : Stream.empty();
    }
}
