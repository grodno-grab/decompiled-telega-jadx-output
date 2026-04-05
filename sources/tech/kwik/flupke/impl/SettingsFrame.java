package tech.kwik.flupke.impl;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;

/* JADX INFO: loaded from: classes5.dex */
public class SettingsFrame extends Http3Frame {
    private int qpackBlockedStreams;
    private int qpackMaxTableCapacity;
    private Map settings;
    private boolean settingsEnableConnectProtocol;

    public SettingsFrame(int i, int i2, boolean z) {
        this.qpackMaxTableCapacity = i;
        this.qpackBlockedStreams = i2;
        this.settingsEnableConnectProtocol = z;
        HashMap map = new HashMap();
        this.settings = map;
        map.put(1L, Long.valueOf(i));
        this.settings.put(7L, Long.valueOf(i2));
        this.settings.put(8L, Long.valueOf(z ? 1L : 0L));
    }

    public SettingsFrame() {
        this(0, 0, false);
    }

    public SettingsFrame parsePayload(ByteBuffer byteBuffer) throws IOException {
        while (byteBuffer.remaining() > 0) {
            try {
                long j = VariableLengthInteger.parseLong(byteBuffer);
                long j2 = VariableLengthInteger.parseLong(byteBuffer);
                if (j == 1) {
                    this.qpackMaxTableCapacity = (int) j2;
                } else if (j == 7) {
                    this.qpackBlockedStreams = (int) j2;
                } else if (j == 8 && j2 == 1) {
                    this.settingsEnableConnectProtocol = true;
                }
                this.settings.put(Long.valueOf(j), Long.valueOf(j2));
            } catch (InvalidIntegerEncodingException e) {
                throw new IOException(e);
            }
        }
        return this;
    }

    public ByteBuffer getBytes() {
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.settings.size() * 16);
        this.settings.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(new Consumer() { // from class: tech.kwik.flupke.impl.SettingsFrame$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SettingsFrame.lambda$getBytes$0(byteBufferAllocate, (Map.Entry) obj);
            }
        });
        int iPosition = byteBufferAllocate.position();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(VariableLengthInteger.bytesNeeded(iPosition) + 1 + iPosition);
        byteBufferAllocate2.put((byte) 4);
        VariableLengthInteger.encode(iPosition, byteBufferAllocate2);
        byteBufferAllocate2.put(byteBufferAllocate.array(), 0, iPosition);
        return byteBufferAllocate2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBytes$0(ByteBuffer byteBuffer, Map.Entry entry) {
        if (((Long) entry.getKey()).longValue() != 8 || ((Long) entry.getValue()).longValue() == 1) {
            VariableLengthInteger.encode(((Long) entry.getKey()).longValue(), byteBuffer);
            VariableLengthInteger.encode(((Long) entry.getValue()).longValue(), byteBuffer);
        }
    }

    public int getQpackMaxTableCapacity() {
        return this.qpackMaxTableCapacity;
    }

    public int getQpackBlockedStreams() {
        return this.qpackBlockedStreams;
    }

    public void addParameters(Map map) {
        this.settings.putAll(map);
    }

    public Map getAllParameters() {
        return this.settings;
    }
}
