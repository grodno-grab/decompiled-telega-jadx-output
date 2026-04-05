package org.webrtc.tg;

import android.content.Context;
import org.webrtc.tg.NetworkChangeDetector;

/* JADX INFO: loaded from: classes5.dex */
public interface NetworkChangeDetectorFactory {
    NetworkChangeDetector create(NetworkChangeDetector.Observer observer, Context context);
}
