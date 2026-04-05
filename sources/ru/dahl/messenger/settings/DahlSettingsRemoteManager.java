package ru.dahl.messenger.settings;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.UserConfig;
import ru.dahl.messenger.data.entity.DahlSettingsObject;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.data.rest.SettingsService;

/* JADX INFO: compiled from: DahlSettingsRemoteManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlSettingsRemoteManager {
    public static final DahlSettingsRemoteManager INSTANCE = new DahlSettingsRemoteManager();

    private DahlSettingsRemoteManager() {
    }

    public final void getSettings(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ApiCallbackKt.enqueueWith(SettingsService.DefaultImpls.getSettings$default(RestClient.INSTANCE.getSettingsService(UserConfig.getInstance(UserConfig.selectedAccount).clientUserId), null, 1, null), callback);
    }

    public final void saveChange(DahlSettingsObject data, Function1 callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ApiCallbackKt.enqueueWith(RestClient.INSTANCE.getSettingsService(UserConfig.getInstance(UserConfig.selectedAccount).clientUserId).patchSettings(data), callback);
    }

    public final void reset(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ApiCallbackKt.enqueueWith(RestClient.INSTANCE.getSettingsService(UserConfig.getInstance(UserConfig.selectedAccount).clientUserId).resetSettings(), callback);
    }
}
