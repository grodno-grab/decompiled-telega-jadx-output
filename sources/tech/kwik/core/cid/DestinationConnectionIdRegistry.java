package tech.kwik.core.cid;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class DestinationConnectionIdRegistry extends ConnectionIdRegistry {
    private volatile int notRetiredThreshold;

    public DestinationConnectionIdRegistry(byte[] bArr, Logger logger) {
        super(logger);
        this.currentConnectionId = bArr;
        this.connectionIds.put(0, new ConnectionIdInfo(0, bArr, ConnectionIdStatus.IN_USE));
    }

    public void replaceInitialConnectionId(byte[] bArr) {
        this.connectionIds.put(0, new ConnectionIdInfo(0, bArr, ConnectionIdStatus.IN_USE));
        this.currentConnectionId = bArr;
    }

    public boolean registerNewConnectionId(int i, byte[] bArr, byte[] bArr2) {
        if (i >= this.notRetiredThreshold) {
            this.connectionIds.put(Integer.valueOf(i), new ConnectionIdInfo(i, bArr, ConnectionIdStatus.NEW, bArr2));
            return true;
        }
        this.connectionIds.put(Integer.valueOf(i), new ConnectionIdInfo(i, bArr, ConnectionIdStatus.RETIRED, bArr2));
        return false;
    }

    public List retireAllBefore(final int i) {
        this.notRetiredThreshold = i;
        int iCurrentIndex = currentIndex();
        List list = (List) this.connectionIds.entrySet().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DestinationConnectionIdRegistry.lambda$retireAllBefore$0(i, (Map.Entry) obj);
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DestinationConnectionIdRegistry.lambda$retireAllBefore$1((Map.Entry) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DestinationConnectionIdRegistry.lambda$retireAllBefore$2((Map.Entry) obj);
            }
        }).collect(Collectors.toList());
        list.forEach(new Consumer() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$retireAllBefore$3((Integer) obj);
            }
        });
        if (((ConnectionIdInfo) this.connectionIds.get(Integer.valueOf(iCurrentIndex))).getConnectionIdStatus().equals(ConnectionIdStatus.RETIRED)) {
            ConnectionIdInfo connectionIdInfo = (ConnectionIdInfo) this.connectionIds.values().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda6
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return DestinationConnectionIdRegistry.lambda$retireAllBefore$4((ConnectionIdInfo) obj);
                }
            }).findFirst().orElseThrow(new Supplier() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda7
                @Override // java.util.function.Supplier
                public final Object get() {
                    return DestinationConnectionIdRegistry.lambda$retireAllBefore$5();
                }
            });
            connectionIdInfo.setStatus(ConnectionIdStatus.IN_USE);
            this.currentConnectionId = connectionIdInfo.getConnectionId();
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$retireAllBefore$0(int i, Map.Entry entry) {
        return ((Integer) entry.getKey()).intValue() < i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$retireAllBefore$1(Map.Entry entry) {
        return !((ConnectionIdInfo) entry.getValue()).getConnectionIdStatus().equals(ConnectionIdStatus.RETIRED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$retireAllBefore$2(Map.Entry entry) {
        return (Integer) entry.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$retireAllBefore$3(Integer num) {
        retireConnectionId(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$retireAllBefore$4(ConnectionIdInfo connectionIdInfo) {
        return !connectionIdInfo.getConnectionIdStatus().equals(ConnectionIdStatus.RETIRED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException lambda$retireAllBefore$5() {
        return new IllegalStateException("Can't find connection id that is not retired");
    }

    public void setInitialStatelessResetToken(byte[] bArr) {
        this.connectionIds.put(0, ((ConnectionIdInfo) this.connectionIds.get(0)).addStatelessResetToken(bArr));
    }

    public boolean isStatelessResetToken(final byte[] bArr) {
        return this.connectionIds.values().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DestinationConnectionIdRegistry.lambda$isStatelessResetToken$6((ConnectionIdInfo) obj);
            }
        }).anyMatch(new Predicate() { // from class: tech.kwik.core.cid.DestinationConnectionIdRegistry$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DestinationConnectionIdRegistry.lambda$isStatelessResetToken$7(bArr, (ConnectionIdInfo) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isStatelessResetToken$6(ConnectionIdInfo connectionIdInfo) {
        return connectionIdInfo.getConnectionIdStatus().notUnusedOrRetired();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isStatelessResetToken$7(byte[] bArr, ConnectionIdInfo connectionIdInfo) {
        return Arrays.equals(connectionIdInfo.getStatelessResetToken(), bArr);
    }
}
