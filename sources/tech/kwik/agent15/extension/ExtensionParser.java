package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public interface ExtensionParser {
    Extension apply(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType);
}
