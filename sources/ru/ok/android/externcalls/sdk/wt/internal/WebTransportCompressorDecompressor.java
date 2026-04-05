package ru.ok.android.externcalls.sdk.wt.internal;

import java.io.ByteArrayOutputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: WebTransportCompressorDecompressor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WebTransportCompressorDecompressor implements WebTransportSocket.CompressorDecompressor {
    public static final Companion Companion = new Companion(null);
    private final Deflater deflater;
    private final byte[] deflaterBuffer;
    private final ByteArrayOutputStream deflaterOutput;
    private final Inflater inflater;
    private final byte[] inflaterBuffer;
    private final ByteArrayOutputStream inflaterOutput;
    private final RTCLog log;

    public WebTransportCompressorDecompressor(RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.log = log;
        this.deflater = new Deflater(-1, true);
        this.deflaterOutput = new ByteArrayOutputStream();
        this.deflaterBuffer = new byte[512];
        this.inflater = new Inflater(true);
        this.inflaterOutput = new ByteArrayOutputStream();
        this.inflaterBuffer = new byte[512];
    }

    @Override // ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.CompressorDecompressor
    public byte[] compress(byte[] rawData, int i, int i2) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.deflater.reset();
        this.deflater.setInput(rawData, i, i2);
        this.deflater.finish();
        this.deflaterOutput.reset();
        while (!this.deflater.finished()) {
            this.deflaterOutput.write(this.deflaterBuffer, 0, this.deflater.deflate(this.deflaterBuffer));
        }
        byte[] byteArray = this.deflaterOutput.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @Override // ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.CompressorDecompressor
    public byte[] decompress(byte[] compressedData, int i, int i2) throws DataFormatException {
        Intrinsics.checkNotNullParameter(compressedData, "compressedData");
        this.inflater.reset();
        this.inflater.setInput(compressedData, i, i2);
        this.inflaterOutput.reset();
        while (!this.inflater.finished()) {
            this.inflaterOutput.write(this.inflaterBuffer, 0, this.inflater.inflate(this.inflaterBuffer));
        }
        byte[] byteArray = this.inflaterOutput.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @Override // ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.CompressorDecompressor
    public void release() {
        try {
            this.deflater.end();
            this.log.log("WebTransportCompressorDecompressor", "deflater released");
        } catch (Throwable th) {
            this.log.logException("WebTransportCompressorDecompressor", "Error finalizing deflater", th);
        }
        try {
            this.inflater.end();
            this.log.log("WebTransportCompressorDecompressor", "inflater released");
        } catch (Throwable th2) {
            this.log.logException("WebTransportCompressorDecompressor", "Error finalizing inflater", th2);
        }
    }

    /* JADX INFO: compiled from: WebTransportCompressorDecompressor.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
