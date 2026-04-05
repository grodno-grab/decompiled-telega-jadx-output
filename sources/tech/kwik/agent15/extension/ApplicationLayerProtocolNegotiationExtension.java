package tech.kwik.agent15.extension;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class ApplicationLayerProtocolNegotiationExtension extends Extension {
    private final List protocols;

    public ApplicationLayerProtocolNegotiationExtension(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("protocol cannot be empty");
        }
        this.protocols = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{str});
    }

    public ApplicationLayerProtocolNegotiationExtension(ByteBuffer byteBuffer) throws DecodeErrorException {
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.application_layer_protocol_negotiation.value, 3);
        int i = byteBuffer.getShort();
        if (i != extensionHeader - 2) {
            throw new DecodeErrorException("inconsistent lengths");
        }
        this.protocols = new ArrayList();
        while (i > 0) {
            int i2 = byteBuffer.get() & 255;
            if (i2 > i - 1) {
                throw new DecodeErrorException("incorrect length");
            }
            byte[] bArr = new byte[i2];
            byteBuffer.get(bArr);
            this.protocols.add(new String(bArr));
            i -= i2 + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getBytes$1(String str) {
        return str.getBytes(Charset.forName("UTF-8")).length;
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        int size = this.protocols.size() + 6 + this.protocols.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.extension.ApplicationLayerProtocolNegotiationExtension$$ExternalSyntheticLambda1
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ApplicationLayerProtocolNegotiationExtension.lambda$getBytes$1((String) obj);
            }
        }).sum();
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.application_layer_protocol_negotiation.value);
        byteBufferAllocate.putShort((short) (size - 4));
        byteBufferAllocate.putShort((short) (size - 6));
        this.protocols.forEach(new Consumer() { // from class: tech.kwik.agent15.extension.ApplicationLayerProtocolNegotiationExtension$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ApplicationLayerProtocolNegotiationExtension.lambda$getBytes$2(byteBufferAllocate, (String) obj);
            }
        });
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBytes$2(ByteBuffer byteBuffer, String str) {
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        byteBuffer.put((byte) bytes.length);
        byteBuffer.put(bytes);
    }

    public String toString() {
        return "AlpnExtension " + this.protocols;
    }
}
