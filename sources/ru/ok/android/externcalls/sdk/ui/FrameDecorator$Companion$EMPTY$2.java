package ru.ok.android.externcalls.sdk.ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.webrtc.VideoFrame;

/* JADX INFO: compiled from: FrameDecorator.kt */
/* JADX INFO: loaded from: classes5.dex */
final class FrameDecorator$Companion$EMPTY$2 extends Lambda implements Function0 {
    public static final FrameDecorator$Companion$EMPTY$2 INSTANCE = new FrameDecorator$Companion$EMPTY$2();

    FrameDecorator$Companion$EMPTY$2() {
        super(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoFrame invoke$lambda$0(VideoFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return frame;
    }

    @Override // kotlin.jvm.functions.Function0
    public final FrameDecorator invoke() {
        return new FrameDecorator() { // from class: ru.ok.android.externcalls.sdk.ui.FrameDecorator$Companion$EMPTY$2$$ExternalSyntheticLambda0
            @Override // ru.ok.android.externcalls.sdk.ui.FrameDecorator
            public final VideoFrame apply(VideoFrame videoFrame) {
                return FrameDecorator$Companion$EMPTY$2.invoke$lambda$0(videoFrame);
            }
        };
    }
}
