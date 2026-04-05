package ru.ok.android.processing;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PCMWrapper {
    final byte[] rawData;
    private final int shift;
    public final int size;

    public abstract short get16(int i);

    /* JADX WARN: Multi-variable type inference failed */
    public static PCMWrapper wrap(int i, byte[] bArr, int i2, int i3) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i == 2) {
            return new PCM16(bArr, i2, i3);
        }
        if (i == 3) {
            return new PCM8(bArr, i2, i3);
        }
        if (i == 4) {
            return new PCMFloat(bArr, i2, i3);
        }
        throw new IllegalArgumentException("Audio format " + i + " is not supported. Please, use PCM 8 bit / 16 bit / float");
    }

    private PCMWrapper(byte[] bArr, int i, int i2) {
        this.rawData = bArr;
        this.size = i;
        this.shift = i2;
    }

    protected int ix(int i) {
        return i + this.shift;
    }

    private static class PCM8 extends PCMWrapper {
        private PCM8(byte[] bArr, int i, int i2) {
            super(bArr, i2, i);
        }

        public byte get8(int i) {
            return this.rawData[ix(i)];
        }

        @Override // ru.ok.android.processing.PCMWrapper
        public short get16(int i) {
            return (short) ((this.rawData[ix(i)] * 257) + 128);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PCM 8 bit (");
            sb.append(this.size);
            sb.append(") {");
            if (this.size > 0) {
                sb.append((int) get8(0));
                for (int i = 1; i < this.size; i++) {
                    sb.append(", ");
                    sb.append((int) get8(i));
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    private static class PCM16 extends PCMWrapper {
        private PCM16(byte[] bArr, int i, int i2) {
            super(bArr, i2 >> 1, i);
        }

        @Override // ru.ok.android.processing.PCMWrapper
        public short get16(int i) {
            int iIx = ix(i);
            byte[] bArr = this.rawData;
            return (short) (((bArr[iIx + 1] << 8) & 65280) + (bArr[iIx] & 255));
        }

        @Override // ru.ok.android.processing.PCMWrapper
        protected int ix(int i) {
            return super.ix(i << 1);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PCM 16 bit (");
            sb.append(this.size);
            sb.append(") {");
            if (this.size > 0) {
                sb.append((int) get16(0));
                for (int i = 1; i < this.size; i++) {
                    sb.append(", ");
                    sb.append((int) get16(i));
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    private static class PCMFloat extends PCMWrapper {
        private final ByteBuffer byteBuffer;

        @Override // ru.ok.android.processing.PCMWrapper
        protected int ix(int i) {
            return i << 2;
        }

        private PCMFloat(byte[] bArr, int i, int i2) {
            super(bArr, i2 >> 2, i);
            this.byteBuffer = ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN);
        }

        @Override // ru.ok.android.processing.PCMWrapper
        public short get16(int i) {
            return (short) (((int) ((((double) getF(i)) + 1.0d) * 32767.5d)) - 32768);
        }

        public float getF(int i) {
            return this.byteBuffer.getFloat(ix(i));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PCM float (");
            sb.append(this.size);
            sb.append(") {");
            if (this.size > 0) {
                sb.append(getF(0));
                for (int i = 1; i < this.size; i++) {
                    sb.append(", ");
                    sb.append(getF(i));
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }
}
