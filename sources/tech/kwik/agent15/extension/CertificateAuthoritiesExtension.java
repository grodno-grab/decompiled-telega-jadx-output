package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import javax.security.auth.x500.X500Principal;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class CertificateAuthoritiesExtension extends Extension {
    private final List authorities = new ArrayList();

    public CertificateAuthoritiesExtension(ByteBuffer byteBuffer) throws DecodeErrorException {
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.certificate_authorities, 2);
        int i = byteBuffer.getShort();
        if (extensionHeader != i + 2) {
            throw new DecodeErrorException("inconsistent length fields");
        }
        while (i > 0) {
            if (i < 2) {
                throw new DecodeErrorException("inconsistent length fields");
            }
            int i2 = i - 2;
            int i3 = byteBuffer.getShort() & 65535;
            if (i3 > i2) {
                throw new DecodeErrorException("inconsistent length fields");
            }
            if (i3 <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i3];
                byteBuffer.get(bArr);
                i = i2 - i3;
                try {
                    this.authorities.add(new X500Principal(bArr));
                } catch (IllegalArgumentException unused) {
                    throw new DecodeErrorException("authority not in DER format");
                }
            } else {
                throw new DecodeErrorException("inconsistent length fields");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getBytes$0(X500Principal x500Principal) {
        return x500Principal.getEncoded().length;
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        int iSum = this.authorities.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.extension.CertificateAuthoritiesExtension$$ExternalSyntheticLambda0
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return CertificateAuthoritiesExtension.lambda$getBytes$0((X500Principal) obj);
            }
        }).sum() + (this.authorities.size() * 2);
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iSum + 6);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.certificate_authorities.value);
        byteBufferAllocate.putShort((short) (iSum + 2));
        byteBufferAllocate.putShort((short) iSum);
        this.authorities.stream().forEach(new Consumer() { // from class: tech.kwik.agent15.extension.CertificateAuthoritiesExtension$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                CertificateAuthoritiesExtension.lambda$getBytes$1(byteBufferAllocate, (X500Principal) obj);
            }
        });
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBytes$1(ByteBuffer byteBuffer, X500Principal x500Principal) {
        byteBuffer.putShort((short) x500Principal.getEncoded().length);
        byteBuffer.put(x500Principal.getEncoded());
    }

    public List getAuthorities() {
        return this.authorities;
    }
}
