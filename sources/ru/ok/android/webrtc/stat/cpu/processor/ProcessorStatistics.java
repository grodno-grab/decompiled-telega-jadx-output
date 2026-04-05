package ru.ok.android.webrtc.stat.cpu.processor;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.CloseableKt;
import kotlin.text.StringsKt;
import okcalls.s2;
import okcalls.t2;
import okcalls.u2;
import okcalls.v2;

/* JADX INFO: loaded from: classes5.dex */
public final class ProcessorStatistics {
    public final Lazy a = LazyKt.lazy(v2.a);
    public final Lazy b = LazyKt.lazy(u2.a);
    public final Lazy c = LazyKt.lazy(s2.a);
    public final Lazy d = LazyKt.lazy(t2.a);

    public final long getClockTickHz() {
        return ((Number) this.c.getValue()).longValue();
    }

    public final int getCountLogicalCpuCores() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final long getPageSizeKb() {
        return ((Number) this.b.getValue()).longValue();
    }

    public final ProcessorInfo getProcessorInfo() {
        String str;
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile("/proc/self/stat", "r");
        } catch (IOException unused) {
            str = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String line = randomAccessFile.readLine(); line != null; line = randomAccessFile.readLine()) {
                sb.append(line);
            }
            String string = sb.toString();
            CloseableKt.closeFinally(randomAccessFile, null);
            str = string;
            if (str == null) {
                return null;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
            if (listSplit$default.size() <= 24) {
                return null;
            }
            try {
                return new ProcessorInfo(Long.parseLong((String) listSplit$default.get(13)), Long.parseLong((String) listSplit$default.get(14)), Long.parseLong((String) listSplit$default.get(15)), Long.parseLong((String) listSplit$default.get(16)), Long.parseLong((String) listSplit$default.get(21)), Long.parseLong((String) listSplit$default.get(23)));
            } catch (NumberFormatException unused2) {
                return null;
            }
        } finally {
        }
    }

    public final long getProcessorNumber() {
        return ((Number) this.a.getValue()).longValue();
    }

    public final boolean sanityCheck() {
        return getClockTickHz() > 0 && getProcessorNumber() > 0;
    }
}
