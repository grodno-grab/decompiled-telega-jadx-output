package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class PskKeyExchangeModesExtension extends Extension {
    private final List keyExchangeModes;

    public PskKeyExchangeModesExtension(TlsConstants.PskKeyExchangeMode pskKeyExchangeMode) {
        ArrayList arrayList = new ArrayList();
        this.keyExchangeModes = arrayList;
        arrayList.add(pskKeyExchangeMode);
    }

    public PskKeyExchangeModesExtension(TlsConstants.PskKeyExchangeMode... pskKeyExchangeModeArr) {
        this.keyExchangeModes = new ArrayList();
        for (TlsConstants.PskKeyExchangeMode pskKeyExchangeMode : pskKeyExchangeModeArr) {
            this.keyExchangeModes.add(pskKeyExchangeMode);
        }
    }

    public PskKeyExchangeModesExtension(ByteBuffer byteBuffer) throws DecodeErrorException {
        this.keyExchangeModes = new ArrayList();
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.psk_key_exchange_modes, 2);
        byte b = byteBuffer.get();
        if (extensionHeader != b + 1) {
            throw new DecodeErrorException("inconsistent length");
        }
        for (int i = 0; i < b; i++) {
            TlsConstants.decodePskKeyExchangeMode(byteBuffer.get()).ifPresent(new Consumer() { // from class: tech.kwik.agent15.extension.PskKeyExchangeModesExtension$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$new$0((TlsConstants.PskKeyExchangeMode) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(TlsConstants.PskKeyExchangeMode pskKeyExchangeMode) {
        this.keyExchangeModes.add(pskKeyExchangeMode);
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        short size = (short) (this.keyExchangeModes.size() + 1);
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.psk_key_exchange_modes.value);
        byteBufferAllocate.putShort(size);
        byteBufferAllocate.put((byte) this.keyExchangeModes.size());
        this.keyExchangeModes.forEach(new Consumer() { // from class: tech.kwik.agent15.extension.PskKeyExchangeModesExtension$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PskKeyExchangeModesExtension.lambda$getBytes$1(byteBufferAllocate, (TlsConstants.PskKeyExchangeMode) obj);
            }
        });
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBytes$1(ByteBuffer byteBuffer, TlsConstants.PskKeyExchangeMode pskKeyExchangeMode) {
        byteBuffer.put(pskKeyExchangeMode.value);
    }
}
