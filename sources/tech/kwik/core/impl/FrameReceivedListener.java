package tech.kwik.core.impl;

import j$.time.Instant;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: loaded from: classes5.dex */
public interface FrameReceivedListener {
    void received(QuicFrame quicFrame, PnSpace pnSpace, Instant instant);
}
