package ru.dahl.messenger.dc;

import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DCConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TransportType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransportType[] $VALUES;
    public static final Companion Companion;
    public static final TransportType INTERMEDIATE = new TransportType("INTERMEDIATE", 0, DCTransport.INTERMEDIATE);
    public static final TransportType PADDED = new TransportType("PADDED", 1, DCTransport.PADDED);
    private final String value;

    private static final /* synthetic */ TransportType[] $values() {
        return new TransportType[]{INTERMEDIATE, PADDED};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private TransportType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        TransportType[] transportTypeArr$values = $values();
        $VALUES = transportTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transportTypeArr$values);
        Companion = new Companion(null);
    }

    /* JADX INFO: compiled from: DCConfig.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TransportType fromString(String value) {
            Object next;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<E> it = TransportType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((TransportType) next).getValue(), value)) {
                    break;
                }
            }
            return (TransportType) next;
        }
    }

    public static TransportType valueOf(String str) {
        return (TransportType) Enum.valueOf(TransportType.class, str);
    }

    public static TransportType[] values() {
        return (TransportType[]) $VALUES.clone();
    }
}
