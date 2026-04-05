package ru.dahl.messenger.dc;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import com.google.protobuf.InvalidProtocolBufferException;
import io.github.aakira.napier.Napier;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.dc.entity.DcConfiguration;
import ru.dahl.messenger.utils.Aead;

/* JADX INFO: compiled from: DCConfigSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DcConfigSerializer implements Serializer {
    public static final DcConfigSerializer INSTANCE = new DcConfigSerializer();
    private static final DcConfiguration defaultValue;

    private DcConfigSerializer() {
    }

    @Override // androidx.datastore.core.Serializer
    public /* bridge */ /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, Continuation continuation) {
        return writeTo((DcConfiguration) obj, outputStream, (Continuation<? super Unit>) continuation);
    }

    static {
        DcConfiguration defaultInstance = DcConfiguration.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        defaultValue = defaultInstance;
    }

    @Override // androidx.datastore.core.Serializer
    public DcConfiguration getDefaultValue() {
        return defaultValue;
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, Continuation<? super DcConfiguration> continuation) throws Exception {
        try {
            byte[] bytes = ByteStreamsKt.readBytes(inputStream);
            if (bytes.length == 0) {
                Napier.d$default(Napier.INSTANCE, "Empty input, returning default", null, null, 6, null);
                return getDefaultValue();
            }
            try {
                try {
                    DcConfiguration from = DcConfiguration.parseFrom(Aead.INSTANCE.decrypt(bytes));
                    Intrinsics.checkNotNull(from);
                    return from;
                } catch (InvalidProtocolBufferException e) {
                    Napier.e$default(Napier.INSTANCE, "Failed to parse protobuf", e, null, 4, null);
                    throw new CorruptionException("Cannot read proto after decryption", e);
                }
            } catch (GeneralSecurityException e2) {
                Napier.e$default(Napier.INSTANCE, "Decryption failed", e2, null, 4, null);
                throw new CorruptionException("Failed to decrypt DC configuration", e2);
            }
        } catch (Exception e3) {
            if (e3 instanceof CorruptionException) {
                throw e3;
            }
            Napier.e$default(Napier.INSTANCE, "Unexpected error during read", e3, null, 4, null);
            throw new CorruptionException("Failed to read DC configuration", e3);
        }
    }

    public Object writeTo(DcConfiguration dcConfiguration, OutputStream outputStream, Continuation<? super Unit> continuation) throws Exception {
        try {
            byte[] byteArray = dcConfiguration.toByteArray();
            try {
                Aead aead = Aead.INSTANCE;
                Intrinsics.checkNotNull(byteArray);
                outputStream.write(aead.encrypt(byteArray));
                return Unit.INSTANCE;
            } catch (GeneralSecurityException e) {
                Napier.e$default(Napier.INSTANCE, "Encryption failed", e, null, 4, null);
                throw new CorruptionException("Failed to encrypt DC configuration", e);
            }
        } catch (Exception e2) {
            if (e2 instanceof CorruptionException) {
                throw e2;
            }
            Napier.e$default(Napier.INSTANCE, "Unexpected error during write", e2, null, 4, null);
            throw new CorruptionException("Failed to write DC configuration", e2);
        }
    }
}
