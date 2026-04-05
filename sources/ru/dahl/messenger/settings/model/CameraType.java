package ru.dahl.messenger.settings.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.telegram.messenger.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CameraType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CameraType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CameraType[] $VALUES;
    public static final CameraType FRONT = new CameraType("FRONT", 0);
    public static final CameraType BACK = new CameraType("BACK", 1);
    public static final CameraType ALWAYS_ASK = new CameraType("ALWAYS_ASK", 2);

    /* JADX INFO: compiled from: CameraType.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraType.values().length];
            try {
                iArr[CameraType.ALWAYS_ASK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraType.FRONT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraType.BACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ CameraType[] $values() {
        return new CameraType[]{FRONT, BACK, ALWAYS_ASK};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private CameraType(String str, int i) {
    }

    static {
        CameraType[] cameraTypeArr$values = $values();
        $VALUES = cameraTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraTypeArr$values);
    }

    public final int getTitleLong() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return R.string.CameraAsk;
        }
        if (i == 2) {
            return R.string.CameraFront;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.CameraRear;
    }

    public final int getTitleShort() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return R.string.Ask;
        }
        if (i == 2) {
            return R.string.Front;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.Rear;
    }

    public static CameraType valueOf(String str) {
        return (CameraType) Enum.valueOf(CameraType.class, str);
    }

    public static CameraType[] values() {
        return (CameraType[]) $VALUES.clone();
    }
}
