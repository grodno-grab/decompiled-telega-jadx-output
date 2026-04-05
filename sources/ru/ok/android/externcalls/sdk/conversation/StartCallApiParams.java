package ru.ok.android.externcalls.sdk.conversation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartCallApiParams.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StartCallApiParams {
    private final Long chatId;
    private final String clientType;
    private final String domainId;
    private final String hexCapability;
    private final boolean isMultipleDevicesEnabled;
    private final boolean isVideo;
    private final boolean isWaitForAdminEnabled;
    private final boolean isWatchTogetherEnabledForAll;
    private final String payload;

    public StartCallApiParams(String str, String str2, boolean z, boolean z2, String clientType, boolean z3, Long l, boolean z4, String hexCapability) {
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        Intrinsics.checkNotNullParameter(hexCapability, "hexCapability");
        this.domainId = str;
        this.payload = str2;
        this.isWatchTogetherEnabledForAll = z;
        this.isVideo = z2;
        this.clientType = clientType;
        this.isMultipleDevicesEnabled = z3;
        this.chatId = l;
        this.isWaitForAdminEnabled = z4;
        this.hexCapability = hexCapability;
    }

    public final String getDomainId() {
        return this.domainId;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final boolean isWatchTogetherEnabledForAll() {
        return this.isWatchTogetherEnabledForAll;
    }

    public final boolean isVideo() {
        return this.isVideo;
    }

    public final String getClientType() {
        return this.clientType;
    }

    public final boolean isMultipleDevicesEnabled() {
        return this.isMultipleDevicesEnabled;
    }

    public final Long getChatId() {
        return this.chatId;
    }

    public final boolean isWaitForAdminEnabled() {
        return this.isWaitForAdminEnabled;
    }

    public final String getHexCapability() {
        return this.hexCapability;
    }
}
