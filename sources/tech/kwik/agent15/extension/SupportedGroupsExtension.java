package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class SupportedGroupsExtension extends Extension {
    private final List namedGroups;

    public SupportedGroupsExtension(TlsConstants.NamedGroup namedGroup) {
        ArrayList arrayList = new ArrayList();
        this.namedGroups = arrayList;
        arrayList.add(namedGroup);
    }

    public SupportedGroupsExtension(ByteBuffer byteBuffer) throws DecodeErrorException {
        this.namedGroups = new ArrayList();
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.supported_groups, 4);
        short s = byteBuffer.getShort();
        if (extensionHeader != s + 2) {
            throw new DecodeErrorException("inconsistent length");
        }
        if (s % 2 != 0) {
            throw new DecodeErrorException("invalid group length");
        }
        for (int i = 0; i < s; i += 2) {
            TlsConstants.decodeNamedGroup(byteBuffer.getShort() % 65535).ifPresent(new Consumer() { // from class: tech.kwik.agent15.extension.SupportedGroupsExtension$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$new$0((TlsConstants.NamedGroup) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(TlsConstants.NamedGroup namedGroup) {
        this.namedGroups.add(namedGroup);
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        int size = this.namedGroups.size() * 2;
        int i = size + 2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 6);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.supported_groups.value);
        byteBufferAllocate.putShort((short) i);
        byteBufferAllocate.putShort((short) (this.namedGroups.size() * 2));
        Iterator it = this.namedGroups.iterator();
        while (it.hasNext()) {
            byteBufferAllocate.putShort(((TlsConstants.NamedGroup) it.next()).value);
        }
        return byteBufferAllocate.array();
    }

    public String toString() {
        return "SupportedGroupsExtension" + this.namedGroups;
    }
}
