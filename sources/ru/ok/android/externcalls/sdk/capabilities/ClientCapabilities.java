package ru.ok.android.externcalls.sdk.capabilities;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClientCapabilities.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ClientCapabilities {
    public static final Companion Companion = new Companion(null);
    private final Set caps;

    public /* synthetic */ ClientCapabilities(Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(set);
    }

    public static final ClientCapabilities from(int i) {
        return Companion.from(i);
    }

    private ClientCapabilities(Set set) {
        this.caps = set;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientCapabilities(Capability... caps) {
        this(SetsKt.setOf(Arrays.copyOf(caps, caps.length)));
        Intrinsics.checkNotNullParameter(caps, "caps");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ClientCapabilities.kt */
    public static final class Capability {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Capability[] $VALUES;
        private final int bit;
        public static final Capability SCREEN_TRACK_PRODUCER = new Capability("SCREEN_TRACK_PRODUCER", 0, 0);
        public static final Capability VIDEO_TRACKS = new Capability("VIDEO_TRACKS", 1, 1);
        public static final Capability WAITING_HALL = new Capability("WAITING_HALL", 2, 2);
        public static final Capability FILTER_DEFAULTS = new Capability("FILTER_DEFAULTS", 3, 3);
        public static final Capability SCREEN_TRACK_CONSUMER = new Capability("SCREEN_TRACK_CONSUMER", 4, 4);
        public static final Capability ADMIN_MUTE_NOTIFY = new Capability("ADMIN_MUTE_NOTIFY", 5, 5);
        public static final Capability WATCH_MOVIE = new Capability("WATCH_MOVIE", 6, 6);
        public static final Capability SESSION_ROOMS = new Capability("SESSION_ROOMS", 7, 8);
        public static final Capability VMOJI = new Capability("VMOJI", 8, 9);
        public static final Capability CALL_TO_CONTACTS = new Capability("CALL_TO_CONTACTS", 9, 10);
        public static final Capability SESSION_STATE_UPDATES = new Capability("SESSION_STATE_UPDATES", 10, 14);
        public static final Capability AUDIENCE_MODE = new Capability("AUDIENCE_MODE", 11, 11);
        public static final Capability ADD_PARTICIPANT = new Capability("ADD_PARTICIPANT", 12, 15);
        public static final Capability USE_P2P_RELAY = new Capability("USE_P2P_RELAY", 13, 16);
        public static final Capability WAIT_FOR_ADMIN = new Capability("WAIT_FOR_ADMIN", 14, 17);

        private static final /* synthetic */ Capability[] $values() {
            return new Capability[]{SCREEN_TRACK_PRODUCER, VIDEO_TRACKS, WAITING_HALL, FILTER_DEFAULTS, SCREEN_TRACK_CONSUMER, ADMIN_MUTE_NOTIFY, WATCH_MOVIE, SESSION_ROOMS, VMOJI, CALL_TO_CONTACTS, SESSION_STATE_UPDATES, AUDIENCE_MODE, ADD_PARTICIPANT, USE_P2P_RELAY, WAIT_FOR_ADMIN};
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Capability valueOf(String str) {
            return (Capability) Enum.valueOf(Capability.class, str);
        }

        public static Capability[] values() {
            return (Capability[]) $VALUES.clone();
        }

        private Capability(String str, int i, int i2) {
            this.bit = i2;
        }

        public final int getBit$calls_sdk_release() {
            return this.bit;
        }

        static {
            Capability[] capabilityArr$values = $values();
            $VALUES = capabilityArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(capabilityArr$values);
        }
    }

    public final int getValue() {
        Iterator it = this.caps.iterator();
        int bit$calls_sdk_release = 0;
        while (it.hasNext()) {
            bit$calls_sdk_release |= 1 << ((Capability) it.next()).getBit$calls_sdk_release();
        }
        return bit$calls_sdk_release;
    }

    public final String getHexValueString() {
        String hexString = Integer.toHexString(getValue());
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public final ClientCapabilities set(Capability cap, boolean z) {
        Intrinsics.checkNotNullParameter(cap, "cap");
        if (!z || this.caps.contains(cap)) {
            return (z || !this.caps.contains(cap)) ? this : new ClientCapabilities(SetsKt.minus(this.caps, cap));
        }
        return new ClientCapabilities(SetsKt.plus(this.caps, cap));
    }

    public final boolean has(Capability cap) {
        Intrinsics.checkNotNullParameter(cap, "cap");
        return this.caps.contains(cap);
    }

    /* JADX INFO: compiled from: ClientCapabilities.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ClientCapabilities from(int i) {
            HashSet hashSet = new HashSet();
            for (Capability capability : Capability.getEntries()) {
                if (((1 << capability.getBit$calls_sdk_release()) & i) != 0) {
                    hashSet.add(capability);
                }
            }
            return new ClientCapabilities(hashSet, null);
        }
    }
}
