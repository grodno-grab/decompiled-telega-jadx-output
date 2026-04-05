package ru.ok.android.webrtc;

import org.webrtc.AndroidVideoDecoder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class Call$$ExternalSyntheticLambda8 implements AndroidVideoDecoder.ErrorCallback {
    public final /* synthetic */ Call f$0;

    @Override // org.webrtc.AndroidVideoDecoder.ErrorCallback
    public final void error(Exception exc, String str) {
        this.f$0.a(exc, str);
    }
}
