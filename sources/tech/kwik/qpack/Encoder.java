package tech.kwik.qpack;

import java.nio.ByteBuffer;
import java.util.List;
import tech.kwik.qpack.impl.EncoderImpl;

/* JADX INFO: loaded from: classes5.dex */
public interface Encoder {

    public interface Builder {
        Encoder build();
    }

    ByteBuffer compressHeaders(List list);

    static Builder newBuilder() {
        return new Builder() { // from class: tech.kwik.qpack.Encoder.1
            @Override // tech.kwik.qpack.Encoder.Builder
            public Encoder build() {
                return new EncoderImpl();
            }
        };
    }
}
