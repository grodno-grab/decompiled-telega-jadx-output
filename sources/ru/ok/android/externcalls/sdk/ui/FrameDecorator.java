package ru.ok.android.externcalls.sdk.ui;

import kotlin.Lazy;
import kotlin.LazyKt;
import org.webrtc.VideoFrame;

/* JADX INFO: compiled from: FrameDecorator.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface FrameDecorator {
    public static final Companion Companion = Companion.$$INSTANCE;

    VideoFrame apply(VideoFrame videoFrame);

    /* JADX INFO: compiled from: FrameDecorator.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Lazy EMPTY$delegate = LazyKt.lazy(FrameDecorator$Companion$EMPTY$2.INSTANCE);

        private Companion() {
        }

        public final FrameDecorator getEMPTY() {
            return (FrameDecorator) EMPTY$delegate.getValue();
        }
    }
}
