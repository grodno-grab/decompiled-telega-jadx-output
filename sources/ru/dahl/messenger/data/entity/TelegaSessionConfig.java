package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelegaSessionConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TelegaSessionConfig {

    @SerializedName("is_default")
    private final boolean isDefault;

    @SerializedName("config")
    private final DahlSettingsObject settings;

    /* JADX WARN: Multi-variable type inference failed */
    public TelegaSessionConfig() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TelegaSessionConfig copy$default(TelegaSessionConfig telegaSessionConfig, DahlSettingsObject dahlSettingsObject, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            dahlSettingsObject = telegaSessionConfig.settings;
        }
        if ((i & 2) != 0) {
            z = telegaSessionConfig.isDefault;
        }
        return telegaSessionConfig.copy(dahlSettingsObject, z);
    }

    public final DahlSettingsObject component1() {
        return this.settings;
    }

    public final boolean component2() {
        return this.isDefault;
    }

    public final TelegaSessionConfig copy(DahlSettingsObject settings, boolean z) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new TelegaSessionConfig(settings, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TelegaSessionConfig)) {
            return false;
        }
        TelegaSessionConfig telegaSessionConfig = (TelegaSessionConfig) obj;
        return Intrinsics.areEqual(this.settings, telegaSessionConfig.settings) && this.isDefault == telegaSessionConfig.isDefault;
    }

    public int hashCode() {
        return (this.settings.hashCode() * 31) + Boolean.hashCode(this.isDefault);
    }

    public String toString() {
        return "TelegaSessionConfig(settings=" + this.settings + ", isDefault=" + this.isDefault + ")";
    }

    public TelegaSessionConfig(DahlSettingsObject settings, boolean z) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.settings = settings;
        this.isDefault = z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ TelegaSessionConfig(ru.dahl.messenger.data.entity.DahlSettingsObject r45, boolean r46, int r47, kotlin.jvm.internal.DefaultConstructorMarker r48) {
        /*
            r44 = this;
            r0 = r47 & 1
            if (r0 == 0) goto L51
            ru.dahl.messenger.data.entity.DahlSettingsObject r0 = new ru.dahl.messenger.data.entity.DahlSettingsObject
            r1 = r0
            r42 = 127(0x7f, float:1.78E-43)
            r43 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = -1
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43)
            goto L53
        L51:
            r0 = r45
        L53:
            r1 = r47 & 2
            if (r1 == 0) goto L5b
            r1 = 1
            r2 = r44
            goto L5f
        L5b:
            r2 = r44
            r1 = r46
        L5f:
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.data.entity.TelegaSessionConfig.<init>(ru.dahl.messenger.data.entity.DahlSettingsObject, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final DahlSettingsObject getSettings() {
        return this.settings;
    }

    public final boolean isDefault() {
        return this.isDefault;
    }
}
