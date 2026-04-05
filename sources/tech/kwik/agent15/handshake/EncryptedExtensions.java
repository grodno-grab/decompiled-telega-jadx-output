package tech.kwik.agent15.handshake;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import org.telegram.tgnet.TLObject;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.extension.ExtensionParser;

/* JADX INFO: loaded from: classes5.dex */
public class EncryptedExtensions extends HandshakeMessage {
    private List extensions = Collections.emptyList();
    private byte[] raw;

    public EncryptedExtensions() {
        serialize();
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.encrypted_extensions;
    }

    private void serialize() {
        List list = (List) this.extensions.stream().map(new Function() { // from class: tech.kwik.agent15.handshake.EncryptedExtensions$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Extension) obj).getBytes();
            }
        }).collect(Collectors.toList());
        int iSum = list.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.handshake.EncryptedExtensions$$ExternalSyntheticLambda1
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return EncryptedExtensions.lambda$serialize$1((byte[]) obj);
            }
        }).sum();
        byte[] bArr = new byte[iSum + 6];
        this.raw = bArr;
        final ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putInt((iSum + 2) | TLObject.FLAG_27);
        byteBufferWrap.putShort((short) iSum);
        list.forEach(new Consumer() { // from class: tech.kwik.agent15.handshake.EncryptedExtensions$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                byteBufferWrap.put((byte[]) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$serialize$1(byte[] bArr) {
        return bArr.length;
    }

    public EncryptedExtensions parse(ByteBuffer byteBuffer, int i, ExtensionParser extensionParser) throws DecodeErrorException {
        if (byteBuffer.remaining() < 6) {
            throw new DecodeErrorException("Message too short");
        }
        int iPosition = byteBuffer.position();
        int i2 = byteBuffer.getInt() & 16777215;
        if (byteBuffer.remaining() < i2 || i2 < 2) {
            throw new DecodeErrorException("Incorrect message length");
        }
        this.extensions = HandshakeMessage.parseExtensions(byteBuffer, TlsConstants.HandshakeType.server_hello, extensionParser);
        this.raw = new byte[i];
        byteBuffer.get(this.raw);
        return this;
    }

    public List getExtensions() {
        return this.extensions;
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        return this.raw;
    }
}
