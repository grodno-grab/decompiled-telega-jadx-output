package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class SignatureAlgorithmsExtension extends Extension {
    private List algorithms;

    public SignatureAlgorithmsExtension(List list) {
        new ArrayList();
        this.algorithms = list;
    }

    public SignatureAlgorithmsExtension(ByteBuffer byteBuffer) throws DecodeErrorException {
        this.algorithms = new ArrayList();
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.signature_algorithms, 4);
        short s = byteBuffer.getShort();
        if (extensionHeader != s + 2) {
            throw new DecodeErrorException("inconsistent length");
        }
        if (s % 2 != 0) {
            throw new DecodeErrorException("invalid group length");
        }
        for (int i = 0; i < s; i += 2) {
            TlsConstants.decodeSignatureScheme(byteBuffer.getShort() % 65535).ifPresent(new Consumer() { // from class: tech.kwik.agent15.extension.SignatureAlgorithmsExtension$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$new$0((TlsConstants.SignatureScheme) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(TlsConstants.SignatureScheme signatureScheme) {
        this.algorithms.add(signatureScheme);
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        int size = this.algorithms.size() * 2;
        int i = size + 2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 6);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.signature_algorithms.value);
        byteBufferAllocate.putShort((short) i);
        byteBufferAllocate.putShort((short) (this.algorithms.size() * 2));
        Iterator it = this.algorithms.iterator();
        while (it.hasNext()) {
            byteBufferAllocate.putShort(((TlsConstants.SignatureScheme) it.next()).value);
        }
        return byteBufferAllocate.array();
    }

    public List getSignatureAlgorithms() {
        return this.algorithms;
    }
}
