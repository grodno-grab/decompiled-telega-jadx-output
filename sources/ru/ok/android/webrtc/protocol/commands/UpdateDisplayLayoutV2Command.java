package ru.ok.android.webrtc.protocol.commands;

import java.util.List;
import java.util.Objects;
import ru.ok.android.webrtc.protocol.RtcCommand;

/* JADX INFO: loaded from: classes5.dex */
public class UpdateDisplayLayoutV2Command implements RtcCommand {
    public final boolean isSnapshot;
    public final List layouts;

    public UpdateDisplayLayoutV2Command(List list, boolean z) {
        if (list == null) {
            throw new IllegalArgumentException("Illegal 'layouts' value: null");
        }
        this.layouts = list;
        this.isSnapshot = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UpdateDisplayLayoutV2Command updateDisplayLayoutV2Command = (UpdateDisplayLayoutV2Command) obj;
            if (this.isSnapshot == updateDisplayLayoutV2Command.isSnapshot && this.layouts.equals(updateDisplayLayoutV2Command.layouts)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.layouts, Boolean.valueOf(this.isSnapshot));
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommand
    public boolean isNotify() {
        return false;
    }

    public String toString() {
        return "UpdateDisplayLayoutV2Command{layouts=" + this.layouts + ", isSnapshot=" + this.isSnapshot + '}';
    }
}
