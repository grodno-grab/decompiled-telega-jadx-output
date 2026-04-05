package tech.kwik.core.common;

/* JADX INFO: loaded from: classes5.dex */
public enum EncryptionLevel {
    Initial,
    ZeroRTT,
    Handshake,
    App;

    /* JADX INFO: renamed from: tech.kwik.core.common.EncryptionLevel$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$core$common$EncryptionLevel;

        static {
            int[] iArr = new int[EncryptionLevel.values().length];
            $SwitchMap$tech$kwik$core$common$EncryptionLevel = iArr;
            try {
                iArr[EncryptionLevel.ZeroRTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.Initial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.Handshake.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.App.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public PnSpace relatedPnSpace() {
        int i = AnonymousClass1.$SwitchMap$tech$kwik$core$common$EncryptionLevel[ordinal()];
        if (i == 1) {
            return PnSpace.App;
        }
        if (i == 2) {
            return PnSpace.Initial;
        }
        if (i == 3) {
            return PnSpace.Handshake;
        }
        if (i != 4) {
            return null;
        }
        return PnSpace.App;
    }
}
