package ru.ok.android.externcalls.sdk.feature.roles;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureRoles.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FeatureRoles {
    public static final Companion Companion = new Companion(null);

    public /* synthetic */ FeatureRoles(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FeatureRoles() {
    }

    /* JADX INFO: compiled from: FeatureRoles.kt */
    public static final class EnabledForAll extends FeatureRoles {
        public static final EnabledForAll INSTANCE = new EnabledForAll();

        private EnabledForAll() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FeatureRoles.kt */
    public static final class EnabledForRoles extends FeatureRoles {
        private final Set roles;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EnabledForRoles) && Intrinsics.areEqual(this.roles, ((EnabledForRoles) obj).roles);
        }

        public int hashCode() {
            return this.roles.hashCode();
        }

        public String toString() {
            return "EnabledForRoles(roles=" + this.roles + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnabledForRoles(Set roles) {
            super(null);
            Intrinsics.checkNotNullParameter(roles, "roles");
            this.roles = roles;
        }
    }

    /* JADX INFO: compiled from: FeatureRoles.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EnabledForRoles createDisabledForAll() {
            return new EnabledForRoles(SetsKt.emptySet());
        }
    }
}
