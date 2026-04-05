package com.google.zxing.qrcode.decoder;

import com.google.zxing.common.BitMatrix;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
abstract class DataMask {
    public static final DataMask DATA_MASK_000 = new AnonymousClass1("DATA_MASK_000", 0);
    public static final DataMask DATA_MASK_001 = new AnonymousClass2("DATA_MASK_001", 1);
    public static final DataMask DATA_MASK_010 = new AnonymousClass3("DATA_MASK_010", 2);
    public static final DataMask DATA_MASK_011 = new AnonymousClass4("DATA_MASK_011", 3);
    public static final DataMask DATA_MASK_100 = new AnonymousClass5("DATA_MASK_100", 4);
    public static final DataMask DATA_MASK_101 = new AnonymousClass6("DATA_MASK_101", 5);
    public static final DataMask DATA_MASK_110 = new AnonymousClass7("DATA_MASK_110", 6);
    public static final DataMask DATA_MASK_111 = new AnonymousClass8("DATA_MASK_111", 7);
    private static final /* synthetic */ DataMask[] $VALUES = $values();

    abstract boolean isMasked(int i, int i2);

    private static /* synthetic */ DataMask[] $values() {
        return new DataMask[]{DATA_MASK_000, DATA_MASK_001, DATA_MASK_010, DATA_MASK_011, DATA_MASK_100, DATA_MASK_101, DATA_MASK_110, DATA_MASK_111};
    }

    private DataMask(String str, int i) {
    }

    public static DataMask valueOf(String str) {
        return (DataMask) Enum.valueOf(DataMask.class, str);
    }

    public static DataMask[] values() {
        return (DataMask[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$1, reason: invalid class name */
    enum AnonymousClass1 extends DataMask {
        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }

        private AnonymousClass1(String str, int i) {
            super(str, i);
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$2, reason: invalid class name */
    enum AnonymousClass2 extends DataMask {
        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return (i & 1) == 0;
        }

        private AnonymousClass2(String str, int i) {
            super(str, i);
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$3, reason: invalid class name */
    enum AnonymousClass3 extends DataMask {
        private AnonymousClass3(String str, int i) {
            super(str, i);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return i2 % 3 == 0;
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$4, reason: invalid class name */
    enum AnonymousClass4 extends DataMask {
        private AnonymousClass4(String str, int i) {
            super(str, i);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return (i + i2) % 3 == 0;
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$5, reason: invalid class name */
    enum AnonymousClass5 extends DataMask {
        private AnonymousClass5(String str, int i) {
            super(str, i);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return (((i / 2) + (i2 / 3)) & 1) == 0;
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$6, reason: invalid class name */
    enum AnonymousClass6 extends DataMask {
        private AnonymousClass6(String str, int i) {
            super(str, i);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return (i * i2) % 6 == 0;
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$7, reason: invalid class name */
    enum AnonymousClass7 extends DataMask {
        private AnonymousClass7(String str, int i) {
            super(str, i);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return (i * i2) % 6 < 3;
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DataMask$8, reason: invalid class name */
    enum AnonymousClass8 extends DataMask {
        private AnonymousClass8(String str, int i) {
            super(str, i);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i, int i2) {
            return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
        }
    }

    final void unmaskBitMatrix(BitMatrix bitMatrix, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (isMasked(i2, i3)) {
                    bitMatrix.flip(i3, i2);
                }
            }
        }
    }
}
