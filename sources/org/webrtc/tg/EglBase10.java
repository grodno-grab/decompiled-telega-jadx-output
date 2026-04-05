package org.webrtc.tg;

import javax.microedition.khronos.egl.EGLContext;
import org.webrtc.tg.EglBase;

/* JADX INFO: loaded from: classes5.dex */
public interface EglBase10 extends EglBase {

    public interface Context extends EglBase.Context {
        EGLContext getRawContext();
    }
}
