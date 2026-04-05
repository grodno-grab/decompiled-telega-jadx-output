package tech.kwik.agent15.handshake;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import java.io.ByteArrayInputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.BadCertificateAlert;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class CertificateMessage extends HandshakeMessage {
    private List certificateChain;
    private X509Certificate endEntityCertificate;
    private byte[] raw;
    private byte[] requestContext;

    public CertificateMessage(X509Certificate x509Certificate) {
        this.certificateChain = new ArrayList();
        this.requestContext = new byte[0];
        this.endEntityCertificate = x509Certificate;
        if (x509Certificate != null) {
            this.certificateChain = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{x509Certificate});
        } else {
            this.certificateChain = Collections.emptyList();
        }
        serialize();
    }

    public CertificateMessage() {
        this.certificateChain = new ArrayList();
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.certificate;
    }

    public CertificateMessage parse(ByteBuffer byteBuffer) throws BadCertificateAlert, DecodeErrorException {
        int iPosition = byteBuffer.position();
        int handshakeHeader = parseHandshakeHeader(byteBuffer, TlsConstants.HandshakeType.certificate, 13);
        try {
            int i = byteBuffer.get() & 255;
            if (i > 0) {
                byte[] bArr = new byte[i];
                this.requestContext = bArr;
                byteBuffer.get(bArr);
            } else {
                this.requestContext = new byte[0];
            }
            parseCertificateEntries(byteBuffer);
            this.raw = new byte[handshakeHeader + 4];
            byteBuffer.get(this.raw);
            return this;
        } catch (BufferUnderflowException unused) {
            throw new DecodeErrorException("message underflow");
        }
    }

    private int parseCertificateEntries(ByteBuffer byteBuffer) throws BadCertificateAlert {
        int i = ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
        int i2 = 0;
        while (i > 0) {
            int i3 = ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
            byte[] bArr = new byte[i3];
            byteBuffer.get(bArr);
            if (i3 > 0) {
                try {
                    X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
                    if (i2 == 0) {
                        this.endEntityCertificate = x509Certificate;
                    }
                    this.certificateChain.add(x509Certificate);
                } catch (CertificateException unused) {
                    throw new BadCertificateAlert("could not parse certificate");
                }
            }
            int i4 = i - (i3 + 3);
            i2++;
            int i5 = byteBuffer.getShort() & 65535;
            byteBuffer.get(new byte[i5]);
            i = i4 - (i5 + 2);
        }
        return i2;
    }

    private void serialize() {
        int size = this.certificateChain.size();
        List list = (List) this.certificateChain.stream().map(new Function() { // from class: tech.kwik.agent15.handshake.CertificateMessage$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f$0.lambda$serialize$0((X509Certificate) obj);
            }
        }).collect(Collectors.toList());
        int iSum = (size * 5) + 8 + list.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.handshake.CertificateMessage$$ExternalSyntheticLambda2
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return CertificateMessage.lambda$serialize$1((byte[]) obj);
            }
        }).sum();
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iSum);
        byteBufferAllocate.putInt((TlsConstants.HandshakeType.certificate.value << 24) | (iSum - 4));
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.putShort((short) (iSum - 8));
        list.forEach(new Consumer() { // from class: tech.kwik.agent15.handshake.CertificateMessage$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                CertificateMessage.lambda$serialize$2(byteBufferAllocate, (byte[]) obj);
            }
        });
        this.raw = byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$serialize$1(byte[] bArr) {
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$2(ByteBuffer byteBuffer, byte[] bArr) {
        if (bArr.length > 65520) {
            throw new RuntimeException("Certificate size not supported");
        }
        byteBuffer.put((byte) 0);
        byteBuffer.putShort((short) bArr.length);
        byteBuffer.put(bArr);
        byteBuffer.putShort((short) 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: encode, reason: merged with bridge method [inline-methods] */
    public byte[] lambda$serialize$0(X509Certificate x509Certificate) {
        try {
            return x509Certificate.getEncoded();
        } catch (CertificateEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        return this.raw;
    }

    public byte[] getRequestContext() {
        return this.requestContext;
    }

    public X509Certificate getEndEntityCertificate() {
        return this.endEntityCertificate;
    }

    public List getCertificateChain() {
        return this.certificateChain;
    }
}
