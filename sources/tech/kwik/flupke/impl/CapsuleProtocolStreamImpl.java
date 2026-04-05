package tech.kwik.flupke.impl;

import java.io.IOException;
import java.io.PushbackInputStream;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.flupke.core.Capsule;
import tech.kwik.flupke.core.CapsuleProtocolStream;
import tech.kwik.flupke.core.GenericCapsule;
import tech.kwik.flupke.core.HttpStream;

/* JADX INFO: loaded from: classes5.dex */
public class CapsuleProtocolStreamImpl implements CapsuleProtocolStream {
    private Map capsuleParsers = new HashMap();
    private HttpStream httpStream;
    private PushbackInputStream inputStream;

    public CapsuleProtocolStreamImpl(HttpStream httpStream) {
        this.httpStream = httpStream;
        this.inputStream = new PushbackInputStream(httpStream.getInputStream(), 8);
    }

    @Override // tech.kwik.flupke.core.CapsuleProtocolStream
    public Capsule receive() throws IOException {
        long jPeekLong = VariableLengthIntegerUtil.peekLong(this.inputStream);
        if (this.capsuleParsers.containsKey(Long.valueOf(jPeekLong))) {
            try {
                return (Capsule) ((Function) this.capsuleParsers.get(Long.valueOf(jPeekLong))).apply(this.inputStream);
            } catch (UncheckedIOException e) {
                throw e.getCause();
            }
        }
        return parseGenericCapsule();
    }

    @Override // tech.kwik.flupke.core.CapsuleProtocolStream
    public void sendAndClose(Capsule capsule) throws IOException {
        capsule.write(this.httpStream.getOutputStream());
        this.httpStream.getOutputStream().close();
    }

    @Override // tech.kwik.flupke.core.CapsuleProtocolStream
    public void close() throws IOException {
        this.httpStream.getOutputStream().close();
    }

    @Override // tech.kwik.flupke.core.CapsuleProtocolStream
    public long getStreamId() {
        return this.httpStream.getStreamId();
    }

    @Override // tech.kwik.flupke.core.CapsuleProtocolStream
    public void registerCapsuleParser(long j, Function function) {
        this.capsuleParsers.put(Long.valueOf(j), function);
    }

    private Capsule parseGenericCapsule() throws IOException {
        long j = VariableLengthInteger.parseLong(this.inputStream);
        byte[] bArr = new byte[(int) VariableLengthInteger.parseLong(this.inputStream)];
        this.httpStream.getInputStream().read(bArr);
        return new GenericCapsule(j, bArr);
    }
}
