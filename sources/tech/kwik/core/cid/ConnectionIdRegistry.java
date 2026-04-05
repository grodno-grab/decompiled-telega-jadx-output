package tech.kwik.core.cid;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ConnectionIdRegistry {
    private final int connectionIdLength;
    protected final Map connectionIds;
    protected volatile byte[] currentConnectionId;
    protected final Logger log;
    private final SecureRandom randomGenerator;

    public ConnectionIdRegistry(Logger logger) {
        this(8, logger);
    }

    public ConnectionIdRegistry(Integer num, Logger logger) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.connectionIds = concurrentHashMap;
        this.connectionIdLength = num != null ? num.intValue() : 8;
        this.log = logger;
        this.randomGenerator = new SecureRandom();
        this.currentConnectionId = generateConnectionId();
        concurrentHashMap.put(0, new ConnectionIdInfo(0, this.currentConnectionId, ConnectionIdStatus.IN_USE));
    }

    public byte[] retireConnectionId(int i) {
        if (this.connectionIds.containsKey(Integer.valueOf(i))) {
            ConnectionIdInfo connectionIdInfo = (ConnectionIdInfo) this.connectionIds.get(Integer.valueOf(i));
            if (connectionIdInfo.getConnectionIdStatus().active()) {
                connectionIdInfo.setStatus(ConnectionIdStatus.RETIRED);
                return connectionIdInfo.getConnectionId();
            }
        }
        return null;
    }

    public byte[] getCurrent() {
        return this.currentConnectionId;
    }

    public byte[] getActive() {
        return (byte[]) this.connectionIds.entrySet().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.ConnectionIdRegistry$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ConnectionIdRegistry.lambda$getActive$0((Map.Entry) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.cid.ConnectionIdRegistry$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ConnectionIdRegistry.lambda$getActive$1((Map.Entry) obj);
            }
        }).findFirst().orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getActive$0(Map.Entry entry) {
        return ((ConnectionIdInfo) entry.getValue()).getConnectionIdStatus().active();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$getActive$1(Map.Entry entry) {
        return ((ConnectionIdInfo) entry.getValue()).getConnectionId();
    }

    protected int currentIndex() {
        return this.connectionIds.entrySet().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.ConnectionIdRegistry$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$currentIndex$2((Map.Entry) obj);
            }
        }).mapToInt(new ToIntFunction() { // from class: tech.kwik.core.cid.ConnectionIdRegistry$$ExternalSyntheticLambda5
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ConnectionIdRegistry.lambda$currentIndex$3((Map.Entry) obj);
            }
        }).findFirst().getAsInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$currentIndex$2(Map.Entry entry) {
        return Arrays.equals(((ConnectionIdInfo) entry.getValue()).getConnectionId(), this.currentConnectionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$currentIndex$3(Map.Entry entry) {
        return ((Integer) entry.getKey()).intValue();
    }

    protected byte[] generateConnectionId() {
        byte[] bArr = new byte[this.connectionIdLength];
        this.randomGenerator.nextBytes(bArr);
        return bArr;
    }

    public int getConnectionIdlength() {
        return this.connectionIdLength;
    }

    public List getActiveConnectionIds() {
        return (List) this.connectionIds.values().stream().filter(new Predicate() { // from class: tech.kwik.core.cid.ConnectionIdRegistry$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ConnectionIdRegistry.lambda$getActiveConnectionIds$4((ConnectionIdInfo) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.cid.ConnectionIdRegistry$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ConnectionIdInfo) obj).getConnectionId();
            }
        }).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getActiveConnectionIds$4(ConnectionIdInfo connectionIdInfo) {
        return connectionIdInfo.getConnectionIdStatus().active();
    }
}
