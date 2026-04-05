package tech.kwik.qpack;

import java.io.InputStream;
import java.util.List;
import tech.kwik.qpack.impl.DecoderImpl;

/* JADX INFO: loaded from: classes5.dex */
public interface Decoder {

    public interface Builder {
        Decoder build();
    }

    List decodeStream(InputStream inputStream);

    static Builder newBuilder() {
        return new Builder() { // from class: tech.kwik.qpack.Decoder.1
            @Override // tech.kwik.qpack.Decoder.Builder
            public Decoder build() {
                return new DecoderImpl();
            }
        };
    }
}
