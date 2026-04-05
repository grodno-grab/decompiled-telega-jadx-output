package tech.kwik.core.common;

/* JADX INFO: loaded from: classes5.dex */
public enum PnSpace {
    Initial,
    Handshake,
    App;

    /* JADX INFO: renamed from: tech.kwik.core.common.PnSpace$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$core$common$PnSpace;

        static {
            int[] iArr = new int[PnSpace.values().length];
            $SwitchMap$tech$kwik$core$common$PnSpace = iArr;
            try {
                iArr[PnSpace.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$PnSpace[PnSpace.Handshake.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$PnSpace[PnSpace.App.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public EncryptionLevel relatedEncryptionLevel() {
        int i = AnonymousClass1.$SwitchMap$tech$kwik$core$common$PnSpace[ordinal()];
        if (i == 1) {
            return EncryptionLevel.Initial;
        }
        if (i == 2) {
            return EncryptionLevel.Handshake;
        }
        if (i != 3) {
            return null;
        }
        return EncryptionLevel.App;
    }
}
