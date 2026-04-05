package ru.dahl.messenger.dc;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AppStartupResult {
    public /* synthetic */ AppStartupResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: DCRepository.kt */
    public static final class TelegramMode extends AppStartupResult {
        public static final TelegramMode INSTANCE = new TelegramMode();

        private TelegramMode() {
            super(null);
        }
    }

    private AppStartupResult() {
    }

    /* JADX INFO: compiled from: DCRepository.kt */
    public static final class TelegaMode extends AppStartupResult {
        private final List<ru.dahl.messenger.dc.entity.Datacenter> dcs;
        private final boolean forced;
        private final ru.dahl.messenger.dc.entity.DcOptions options;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TelegaMode copy$default(TelegaMode telegaMode, List list, ru.dahl.messenger.dc.entity.DcOptions dcOptions, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = telegaMode.dcs;
            }
            if ((i & 2) != 0) {
                dcOptions = telegaMode.options;
            }
            if ((i & 4) != 0) {
                z = telegaMode.forced;
            }
            return telegaMode.copy(list, dcOptions, z);
        }

        public final List<ru.dahl.messenger.dc.entity.Datacenter> component1() {
            return this.dcs;
        }

        public final ru.dahl.messenger.dc.entity.DcOptions component2() {
            return this.options;
        }

        public final boolean component3() {
            return this.forced;
        }

        public final TelegaMode copy(List<ru.dahl.messenger.dc.entity.Datacenter> dcs, ru.dahl.messenger.dc.entity.DcOptions dcOptions, boolean z) {
            Intrinsics.checkNotNullParameter(dcs, "dcs");
            return new TelegaMode(dcs, dcOptions, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TelegaMode)) {
                return false;
            }
            TelegaMode telegaMode = (TelegaMode) obj;
            return Intrinsics.areEqual(this.dcs, telegaMode.dcs) && Intrinsics.areEqual(this.options, telegaMode.options) && this.forced == telegaMode.forced;
        }

        public int hashCode() {
            int iHashCode = this.dcs.hashCode() * 31;
            ru.dahl.messenger.dc.entity.DcOptions dcOptions = this.options;
            return ((iHashCode + (dcOptions == null ? 0 : dcOptions.hashCode())) * 31) + Boolean.hashCode(this.forced);
        }

        public String toString() {
            return "TelegaMode(dcs=" + this.dcs + ", options=" + this.options + ", forced=" + this.forced + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TelegaMode(List<ru.dahl.messenger.dc.entity.Datacenter> dcs, ru.dahl.messenger.dc.entity.DcOptions dcOptions, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(dcs, "dcs");
            this.dcs = dcs;
            this.options = dcOptions;
            this.forced = z;
        }

        public final List<ru.dahl.messenger.dc.entity.Datacenter> getDcs() {
            return this.dcs;
        }

        public final boolean getForced() {
            return this.forced;
        }

        public final ru.dahl.messenger.dc.entity.DcOptions getOptions() {
            return this.options;
        }
    }

    /* JADX INFO: compiled from: DCRepository.kt */
    public static final class Error extends AppStartupResult {
        private final String message;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        public final String component1() {
            return this.message;
        }

        public final Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && Intrinsics.areEqual(this.message, ((Error) obj).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }
}
