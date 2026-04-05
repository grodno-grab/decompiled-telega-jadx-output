package ru.dahl.messenger.data.serializer;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.data.entity.BlockedPeers;

/* JADX INFO: compiled from: BlockedPeersSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BlockedPeersSerializer implements Serializer {
    public static final BlockedPeersSerializer INSTANCE = new BlockedPeersSerializer();
    private static final BlockedPeers defaultValue;

    private BlockedPeersSerializer() {
    }

    @Override // androidx.datastore.core.Serializer
    public /* bridge */ /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, Continuation continuation) {
        return writeTo((BlockedPeers) obj, outputStream, (Continuation<? super Unit>) continuation);
    }

    static {
        BlockedPeers defaultInstance = BlockedPeers.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        defaultValue = defaultInstance;
    }

    @Override // androidx.datastore.core.Serializer
    public BlockedPeers getDefaultValue() {
        return defaultValue;
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, Continuation<? super BlockedPeers> continuation) throws IOException {
        try {
            BlockedPeers from = BlockedPeers.parseFrom(inputStream);
            Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
            return from;
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Cannot read proto.", e);
        }
    }

    public Object writeTo(BlockedPeers blockedPeers, OutputStream outputStream, Continuation<? super Unit> continuation) throws IOException {
        blockedPeers.writeTo(outputStream);
        return Unit.INSTANCE;
    }
}
