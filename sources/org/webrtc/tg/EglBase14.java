package org.webrtc.tg;

import android.opengl.EGLContext;
import org.webrtc.tg.EglBase;

/* JADX INFO: loaded from: classes5.dex */
public interface EglBase14 extends EglBase {

    public interface Context extends EglBase.Context {
        EGLContext getRawContext();
    }
}
