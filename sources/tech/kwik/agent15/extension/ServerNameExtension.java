package tech.kwik.agent15.extension;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class ServerNameExtension extends Extension {
    private String serverName;

    public ServerNameExtension(String str) {
        this.serverName = str;
    }

    public ServerNameExtension(ByteBuffer byteBuffer) throws DecodeErrorException {
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.server_name, 0);
        if (extensionHeader <= 0) {
            this.serverName = null;
            return;
        }
        if (extensionHeader < 2) {
            throw new DecodeErrorException("incorrect extension length");
        }
        int serverName = byteBuffer.getShort();
        if (extensionHeader != serverName + 2) {
            throw new DecodeErrorException("inconsistent length");
        }
        while (serverName > 0) {
            serverName -= parseServerName(byteBuffer);
        }
        if (serverName < 0) {
            throw new DecodeErrorException("inconsistent length");
        }
    }

    private int parseServerName(ByteBuffer byteBuffer) throws DecodeErrorException {
        int i;
        checkMinRemaining(byteBuffer, 1);
        if (byteBuffer.get() == 0) {
            checkMinRemaining(byteBuffer, 2);
            i = byteBuffer.getShort() & 65535;
            checkMinRemaining(byteBuffer, i);
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            this.serverName = new String(bArr, Charset.forName("ASCII"));
        } else {
            checkMinRemaining(byteBuffer, 2);
            i = byteBuffer.getShort() & 65535;
            checkMinRemaining(byteBuffer, i);
            if (i > byteBuffer.remaining()) {
                throw new DecodeErrorException("extension underflow");
            }
            byteBuffer.get(new byte[i]);
        }
        return i + 3;
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        short length = (short) this.serverName.length();
        short s = (short) (length + 5);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(s + 4);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.server_name.value);
        byteBufferAllocate.putShort(s);
        byteBufferAllocate.putShort((short) (length + 3));
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.putShort(length);
        byteBufferAllocate.put(this.serverName.getBytes(Charset.forName("ASCII")));
        return byteBufferAllocate.array();
    }

    private void checkMinRemaining(Buffer buffer, int i) throws DecodeErrorException {
        if (buffer.remaining() < i) {
            throw new DecodeErrorException("extension underflow");
        }
    }
}
