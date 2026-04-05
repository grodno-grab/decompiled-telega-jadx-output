package ru.ok.android.webrtc.mediarecord;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a extends FunctionReferenceImpl implements Function1 {
    public a(VideoRecord videoRecord) {
        super(1, videoRecord, VideoRecord.class, "logBufferTransform", "logBufferTransform(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String p0 = (String) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((VideoRecord) this.receiver).getLog().log("VideoRecord_BufferTransform", p0);
        return Unit.INSTANCE;
    }
}
