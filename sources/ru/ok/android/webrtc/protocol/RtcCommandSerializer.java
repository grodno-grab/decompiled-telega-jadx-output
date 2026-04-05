package ru.ok.android.webrtc.protocol;

/* JADX INFO: loaded from: classes5.dex */
public interface RtcCommandSerializer {

    public static final class DeserializeResult {
        public final long commandId;
        public final RtcResponse commandResponse;

        public DeserializeResult(long j, RtcResponse rtcResponse) {
            if (rtcResponse == null) {
                throw new IllegalArgumentException("Illegal 'commandResponse' value: null");
            }
            this.commandId = j;
            this.commandResponse = rtcResponse;
        }
    }

    public static final class SerializeResult {
        public final RtcFormat format;
        public final byte[] value;

        public SerializeResult(byte[] bArr, RtcFormat rtcFormat) {
            if (bArr == null) {
                throw new IllegalArgumentException("Illegal 'value' value: null");
            }
            if (rtcFormat == null) {
                throw new IllegalArgumentException("Illegal 'format' value: null");
            }
            this.value = bArr;
            this.format = rtcFormat;
        }
    }

    DeserializeResult deserialize(byte[] bArr, RtcFormat rtcFormat);

    SerializeResult serialize(long j, RtcCommand rtcCommand);
}
