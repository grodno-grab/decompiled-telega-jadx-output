package ru.ok.android.webrtc.protocol.commands;

import java.util.Objects;
import ru.ok.android.webrtc.protocol.RtcCommand;

/* JADX INFO: loaded from: classes5.dex */
public class RequestAsrCommand implements RtcCommand {
    public final boolean start;

    public RequestAsrCommand(boolean z) {
        this.start = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.start == ((RequestAsrCommand) obj).start;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.start));
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommand
    public boolean isNotify() {
        return true;
    }

    public String toString() {
        return "RequestAsr{isEnabled=" + this.start + '}';
    }
}
