package tech.kwik.qpack.impl;

import java.nio.ByteBuffer;
import kotlin.KotlinVersion;

/* JADX INFO: loaded from: classes5.dex */
public class BitBuffer {
    private int bitsInHead;
    private final ByteBuffer data;
    private int head;
    private int unsetInHead;

    public BitBuffer(byte[] bArr) {
        this.data = ByteBuffer.wrap(bArr);
        for (int i = 0; i < 4; i++) {
            if (i < bArr.length) {
                this.head = (this.head << 8) | (this.data.get() & 255);
                this.bitsInHead += 8;
            } else {
                this.head = (this.head << 8) | KotlinVersion.MAX_COMPONENT_VALUE;
            }
        }
    }

    byte peek() {
        return (byte) ((this.head & (-16777216)) >> 24);
    }

    public void shift(int i) {
        int i2 = this.unsetInHead;
        if (i2 + i >= 8) {
            this.head <<= 8 - i2;
            if (this.data.remaining() > 0) {
                this.head |= this.data.get() & 255;
                this.bitsInHead += 8;
            } else {
                this.head |= KotlinVersion.MAX_COMPONENT_VALUE;
            }
            int i3 = i - (8 - this.unsetInHead);
            this.head <<= i3;
            this.bitsInHead -= i;
            this.unsetInHead = i3;
            return;
        }
        this.head <<= i;
        this.bitsInHead -= i;
        this.unsetInHead = i2 + i;
    }

    public boolean hasRemaining() {
        return this.bitsInHead > 0;
    }

    public int remaining() {
        int i = this.bitsInHead;
        if (i > 0) {
            return i;
        }
        return 0;
    }
}
