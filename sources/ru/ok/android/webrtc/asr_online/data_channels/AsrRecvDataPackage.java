package ru.ok.android.webrtc.asr_online.data_channels;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;

/* JADX INFO: loaded from: classes5.dex */
public final class AsrRecvDataPackage {
    public static final Companion Companion = new Companion(null);
    public final CallParticipant.ParticipantId a;
    public final String b;
    public final byte c;
    public final byte d;
    public final int e;
    public final long f;
    public final long g;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final AsrRecvDataPackage fromByteArray(byte[] source, MappingProcessor mappingProcessor) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(mappingProcessor, "mappingProcessor");
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(source);
            byte b = byteBufferWrap.get();
            byte b2 = byteBufferWrap.get();
            int i = byteBufferWrap.getShort() & 65535;
            int i2 = byteBufferWrap.getInt() & 268435455;
            long j = ((long) byteBufferWrap.getInt()) & 4294967295L;
            long j2 = ((long) byteBufferWrap.getInt()) & 4294967295L;
            String string = StandardCharsets.UTF_8.decode(byteBufferWrap.slice()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            mappingProcessor.query(i2);
            return new AsrRecvDataPackage(mappingProcessor.query(i2), string, b, b2, i, j, j2);
        }
    }

    public AsrRecvDataPackage(CallParticipant.ParticipantId participantId, String text, byte b, byte b2, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.a = participantId;
        this.b = text;
        this.c = b;
        this.d = b2;
        this.e = i;
        this.f = j;
        this.g = j2;
    }

    public static final AsrRecvDataPackage fromByteArray(byte[] bArr, MappingProcessor mappingProcessor) {
        return Companion.fromByteArray(bArr, mappingProcessor);
    }

    public final CallParticipant.ParticipantId getParticipantId() {
        return this.a;
    }

    public final String getText() {
        return this.b;
    }
}
