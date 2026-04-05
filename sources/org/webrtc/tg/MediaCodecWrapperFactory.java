package org.webrtc.tg;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
interface MediaCodecWrapperFactory {
    MediaCodecWrapper createByCodecName(String str) throws IOException;
}
