package tech.kwik.core.cid;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Predicate;
import tech.kwik.core.log.Logger;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class SourceConnectionIdRegistry extends ConnectionIdRegistry {
    public SourceConnectionIdRegistry(Integer num, Logger logger) {
        super(num, logger);
    }

    public ConnectionIdInfo generateNew() {
        int iIntValue = ((Integer) this.connectionIds.keySet().stream().max(new SourceConnectionIdRegistry$$ExternalSyntheticLambda6()).get()).intValue() + 1;
        ConnectionIdInfo connectionIdInfo = new ConnectionIdInfo(iIntValue, generateConnectionId(), ConnectionIdStatus.NEW);
        this.connectionIds.put(Integer.valueOf(iIntValue), connectionIdInfo);
        return connectionIdInfo;
    }

    public boolean registerUsedConnectionId(byte[] bArr) {
        if (Arrays.equals(this.currentConnectionId, bArr)) {
            return false;
        }
        this.connectionIds.values().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.SourceConnectionIdRegistry$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$registerUsedConnectionId$0((ConnectionIdInfo) obj);
            }
        }).forEach(new Consumer() { // from class: tech.kwik.core.cid.SourceConnectionIdRegistry$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SourceConnectionIdRegistry.lambda$registerUsedConnectionId$1((ConnectionIdInfo) obj);
            }
        });
        this.currentConnectionId = bArr;
        boolean zAnyMatch = this.connectionIds.values().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.SourceConnectionIdRegistry$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$registerUsedConnectionId$2((ConnectionIdInfo) obj);
            }
        }).anyMatch(new Predicate() { // from class: tech.kwik.core.cid.SourceConnectionIdRegistry$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SourceConnectionIdRegistry.lambda$registerUsedConnectionId$3((ConnectionIdInfo) obj);
            }
        });
        this.connectionIds.values().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.SourceConnectionIdRegistry$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$registerUsedConnectionId$4((ConnectionIdInfo) obj);
            }
        }).forEach(new Consumer() { // from class: tech.kwik.core.cid.SourceConnectionIdRegistry$$ExternalSyntheticLambda5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SourceConnectionIdRegistry.lambda$registerUsedConnectionId$5((ConnectionIdInfo) obj);
            }
        });
        this.log.info("Peer has switched to connection id " + Bytes.bytesToHex(this.currentConnectionId));
        return zAnyMatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$registerUsedConnectionId$0(ConnectionIdInfo connectionIdInfo) {
        return Arrays.equals(connectionIdInfo.getConnectionId(), this.currentConnectionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerUsedConnectionId$1(ConnectionIdInfo connectionIdInfo) {
        connectionIdInfo.setStatus(ConnectionIdStatus.USED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$registerUsedConnectionId$2(ConnectionIdInfo connectionIdInfo) {
        return Arrays.equals(connectionIdInfo.getConnectionId(), this.currentConnectionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$registerUsedConnectionId$3(ConnectionIdInfo connectionIdInfo) {
        return connectionIdInfo.getConnectionIdStatus().equals(ConnectionIdStatus.NEW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$registerUsedConnectionId$4(ConnectionIdInfo connectionIdInfo) {
        return Arrays.equals(connectionIdInfo.getConnectionId(), this.currentConnectionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerUsedConnectionId$5(ConnectionIdInfo connectionIdInfo) {
        connectionIdInfo.setStatus(ConnectionIdStatus.IN_USE);
    }

    public int getMaxSequenceNr() {
        return ((Integer) this.connectionIds.keySet().stream().max(new SourceConnectionIdRegistry$$ExternalSyntheticLambda6()).get()).intValue();
    }

    public byte[] get(int i) {
        return ((ConnectionIdInfo) this.connectionIds.get(Integer.valueOf(i))).getConnectionId();
    }
}
