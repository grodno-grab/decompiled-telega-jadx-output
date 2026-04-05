package ru.dahl.messenger.dc;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DCConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class DcEvent {
    public /* synthetic */ DcEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: DCConfig.kt */
    public static final class UpdateVersion extends DcEvent {
        private final int dcVersion;
        private final boolean forceRelogin;

        public static /* synthetic */ UpdateVersion copy$default(UpdateVersion updateVersion, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = updateVersion.dcVersion;
            }
            if ((i2 & 2) != 0) {
                z = updateVersion.forceRelogin;
            }
            return updateVersion.copy(i, z);
        }

        public final int component1() {
            return this.dcVersion;
        }

        public final boolean component2() {
            return this.forceRelogin;
        }

        public final UpdateVersion copy(int i, boolean z) {
            return new UpdateVersion(i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateVersion)) {
                return false;
            }
            UpdateVersion updateVersion = (UpdateVersion) obj;
            return this.dcVersion == updateVersion.dcVersion && this.forceRelogin == updateVersion.forceRelogin;
        }

        public int hashCode() {
            return (Integer.hashCode(this.dcVersion) * 31) + Boolean.hashCode(this.forceRelogin);
        }

        public String toString() {
            return "UpdateVersion(dcVersion=" + this.dcVersion + ", forceRelogin=" + this.forceRelogin + ")";
        }

        public UpdateVersion(int i, boolean z) {
            super(null);
            this.dcVersion = i;
            this.forceRelogin = z;
        }

        public final int getDcVersion() {
            return this.dcVersion;
        }

        public final boolean getForceRelogin() {
            return this.forceRelogin;
        }
    }

    private DcEvent() {
    }

    /* JADX INFO: compiled from: DCConfig.kt */
    public static final class ForceSwitch extends DcEvent {
        private final boolean forceReconnect;

        public static /* synthetic */ ForceSwitch copy$default(ForceSwitch forceSwitch, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = forceSwitch.forceReconnect;
            }
            return forceSwitch.copy(z);
        }

        public final boolean component1() {
            return this.forceReconnect;
        }

        public final ForceSwitch copy(boolean z) {
            return new ForceSwitch(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ForceSwitch) && this.forceReconnect == ((ForceSwitch) obj).forceReconnect;
        }

        public int hashCode() {
            return Boolean.hashCode(this.forceReconnect);
        }

        public String toString() {
            return "ForceSwitch(forceReconnect=" + this.forceReconnect + ")";
        }

        public ForceSwitch(boolean z) {
            super(null);
            this.forceReconnect = z;
        }

        public final boolean getForceReconnect() {
            return this.forceReconnect;
        }
    }
}
