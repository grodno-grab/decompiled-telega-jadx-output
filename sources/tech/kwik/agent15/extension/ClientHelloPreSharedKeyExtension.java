package tech.kwik.agent15.extension;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.ToIntFunction;
import tech.kwik.agent15.BinderCalculator;
import tech.kwik.agent15.NewSessionTicket;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.engine.impl.TlsEngineImpl;
import tech.kwik.agent15.extension.ClientHelloPreSharedKeyExtension;

/* JADX INFO: loaded from: classes5.dex */
public class ClientHelloPreSharedKeyExtension extends PreSharedKeyExtension {
    private static int MINIMUM_EXTENSION_DATA_SIZE = 44;
    private int binderPosition;
    private List binders;
    private List identities;

    public ClientHelloPreSharedKeyExtension(NewSessionTicket newSessionTicket) {
        Date ticketCreationDate = newSessionTicket.getTicketCreationDate();
        this.identities = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{new PskIdentity(newSessionTicket.getSessionTicketIdentity(), ((new Date().getTime() - ticketCreationDate.getTime()) + newSessionTicket.getTicketAgeAdd()) % 4294967296L)});
        ArrayList arrayList = new ArrayList();
        this.binders = arrayList;
        arrayList.add(new PskBinderEntry(new byte[TlsEngineImpl.hashLength(newSessionTicket.getCipher())]));
    }

    public ClientHelloPreSharedKeyExtension() {
    }

    public ClientHelloPreSharedKeyExtension parse(ByteBuffer byteBuffer) throws DecodeErrorException {
        int iPosition = byteBuffer.position();
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.pre_shared_key, MINIMUM_EXTENSION_DATA_SIZE);
        this.identities = new ArrayList();
        int i = byteBuffer.getShort() & 65535;
        int i2 = extensionHeader - 2;
        while (i > 0) {
            if (i2 < 2) {
                throw new DecodeErrorException("Incomplete psk identity");
            }
            int i3 = byteBuffer.getShort() & 65535;
            int i4 = i2 - 2;
            if (i3 > i4) {
                throw new DecodeErrorException("Incorrect identity length value");
            }
            byte[] bArr = new byte[i3];
            byteBuffer.get(bArr);
            int i5 = i4 - i3;
            if (i5 < 4) {
                throw new DecodeErrorException("Incomplete psk identity");
            }
            i2 = i5 - 4;
            this.identities.add(new PskIdentity(bArr, byteBuffer.getInt()));
            i -= i3 + 6;
        }
        if (i != 0) {
            throw new DecodeErrorException("Incorrect identities length value");
        }
        this.binderPosition = byteBuffer.position() - iPosition;
        this.binders = new ArrayList();
        if (i2 < 2) {
            throw new DecodeErrorException("Incomplete binders");
        }
        int i6 = byteBuffer.getShort() & 65535;
        int i7 = i2 - 2;
        while (i6 > 0) {
            if (i7 < 1) {
                throw new DecodeErrorException("Incorrect binder value");
            }
            int i8 = byteBuffer.get() & 255;
            int i9 = i7 - 1;
            if (i8 > i9) {
                throw new DecodeErrorException("Incorrect binder length value");
            }
            if (i8 < 32) {
                throw new DecodeErrorException("Invalid binder length");
            }
            byte[] bArr2 = new byte[i8];
            byteBuffer.get(bArr2);
            i7 = i9 - i8;
            this.binders.add(new PskBinderEntry(bArr2));
            i6 -= i8 + 1;
        }
        if (i6 != 0) {
            throw new DecodeErrorException("Incorrect binders length value");
        }
        if (i7 > 0) {
            throw new DecodeErrorException("Incorrect extension data length value");
        }
        if (this.identities.size() != this.binders.size()) {
            throw new DecodeErrorException("Inconsistent number of identities vs binders");
        }
        if (this.identities.size() != 0) {
            return this;
        }
        throw new DecodeErrorException("Empty OfferedPsks");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getBytes$0(PskIdentity pskIdentity) {
        return pskIdentity.identity.length + 6;
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        int iSum = this.identities.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.extension.ClientHelloPreSharedKeyExtension$$ExternalSyntheticLambda1
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ClientHelloPreSharedKeyExtension.lambda$getBytes$0((ClientHelloPreSharedKeyExtension.PskIdentity) obj);
            }
        }).sum();
        int iSum2 = this.binders.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.extension.ClientHelloPreSharedKeyExtension$$ExternalSyntheticLambda2
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ClientHelloPreSharedKeyExtension.lambda$getBytes$1((ClientHelloPreSharedKeyExtension.PskBinderEntry) obj);
            }
        }).sum();
        int i = iSum + 4 + iSum2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i + 4);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.pre_shared_key.value);
        byteBufferAllocate.putShort((short) i);
        byteBufferAllocate.putShort((short) iSum);
        for (PskIdentity pskIdentity : this.identities) {
            byteBufferAllocate.putShort((short) pskIdentity.identity.length);
            byteBufferAllocate.put(pskIdentity.identity);
            byteBufferAllocate.putInt((int) pskIdentity.obfuscatedTicketAge);
        }
        this.binderPosition = byteBufferAllocate.position();
        byteBufferAllocate.putShort((short) iSum2);
        for (PskBinderEntry pskBinderEntry : this.binders) {
            byteBufferAllocate.put((byte) pskBinderEntry.hmac.length);
            byteBufferAllocate.put(pskBinderEntry.hmac);
        }
        byte[] bArr = new byte[byteBufferAllocate.position()];
        byteBufferAllocate.get(bArr);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getBytes$1(PskBinderEntry pskBinderEntry) {
        return pskBinderEntry.hmac.length + 1;
    }

    public void calculateBinder(byte[] bArr, int i, BinderCalculator binderCalculator) {
        byte[] bArr2 = new byte[i + this.binderPosition];
        ByteBuffer.wrap(bArr).get(bArr2);
        this.binders.set(0, new PskBinderEntry(binderCalculator.computePskBinder(bArr2)));
    }

    public static class PskIdentity {
        byte[] identity;
        long obfuscatedTicketAge;

        public PskIdentity(byte[] bArr, long j) {
            this.identity = bArr;
            this.obfuscatedTicketAge = j;
        }
    }

    public static class PskBinderEntry {
        byte[] hmac;

        public PskBinderEntry(byte[] bArr) {
            this.hmac = bArr;
        }
    }
}
