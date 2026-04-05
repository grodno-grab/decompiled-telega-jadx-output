package ru.dahl.messenger.voip;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: GroupCallEntryPoint.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GroupCallEntryPoint {
    public /* synthetic */ GroupCallEntryPoint(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: GroupCallEntryPoint.kt */
    public static final class Attach extends GroupCallEntryPoint {
        public static final Attach INSTANCE = new Attach();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Attach);
        }

        public int hashCode() {
            return -624902135;
        }

        public String toString() {
            return "Attach";
        }

        private Attach() {
            super(null);
        }
    }

    private GroupCallEntryPoint() {
    }

    /* JADX INFO: compiled from: GroupCallEntryPoint.kt */
    public static final class Profile extends GroupCallEntryPoint {
        public static final Profile INSTANCE = new Profile();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Profile);
        }

        public int hashCode() {
            return -1826164635;
        }

        public String toString() {
            return "Profile";
        }

        private Profile() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GroupCallEntryPoint.kt */
    public static final class Link extends GroupCallEntryPoint {
        private final boolean createNewCall;

        public Link() {
            this(false, 1, null);
        }

        public Link(boolean z) {
            super(null);
            this.createNewCall = z;
        }

        public /* synthetic */ Link(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getCreateNewCall() {
            return this.createNewCall;
        }
    }

    /* JADX INFO: compiled from: GroupCallEntryPoint.kt */
    public static final class CallLog extends GroupCallEntryPoint {
        public static final CallLog INSTANCE = new CallLog();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CallLog);
        }

        public int hashCode() {
            return -968125758;
        }

        public String toString() {
            return "CallLog";
        }

        private CallLog() {
            super(null);
        }
    }

    public final String getTrackerSource() {
        if (this instanceof Link) {
            return Tracker.CallsAnalyticsConstants.SOURCE_DEEP_LINK;
        }
        if (this instanceof Profile) {
            return Tracker.CallsAnalyticsConstants.SOURCE_GROUP_PROFILE;
        }
        if (this instanceof Attach) {
            return Tracker.CallsAnalyticsConstants.SOURCE_ATTACHMENT_MENU;
        }
        if (this instanceof CallLog) {
            return Tracker.CallsAnalyticsConstants.SOURCE_CALL_LOG;
        }
        throw new NoWhenBranchMatchedException();
    }
}
