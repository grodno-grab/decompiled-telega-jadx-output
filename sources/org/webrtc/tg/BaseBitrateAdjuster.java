package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
class BaseBitrateAdjuster implements BitrateAdjuster {
    protected int targetBitrateBps;
    protected double targetFramerateFps;

    @Override // org.webrtc.tg.BitrateAdjuster
    public void reportEncodedFrame(int i) {
    }

    BaseBitrateAdjuster() {
    }

    @Override // org.webrtc.tg.BitrateAdjuster
    public void setTargets(int i, double d) {
        this.targetBitrateBps = i;
        this.targetFramerateFps = d;
    }

    @Override // org.webrtc.tg.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return this.targetBitrateBps;
    }

    @Override // org.webrtc.tg.BitrateAdjuster
    public double getAdjustedFramerateFps() {
        return this.targetFramerateFps;
    }
}
