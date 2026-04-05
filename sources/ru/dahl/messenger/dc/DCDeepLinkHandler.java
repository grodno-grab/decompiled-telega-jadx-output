package ru.dahl.messenger.dc;

import android.net.Uri;
import io.github.aakira.napier.Napier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.dahl.messenger.dc.DcEvent;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: DCDeepLinkHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DCDeepLinkHandler {
    public static final DCDeepLinkHandler INSTANCE = new DCDeepLinkHandler();
    public static final String MIGRATION_LINK = "migration_onboarding";

    public static final void handleDeepLink(Uri uri) {
    }

    private DCDeepLinkHandler() {
    }

    public static final boolean isMigrationDeepLink(Uri uri) {
        return uri != null && (Intrinsics.areEqual(uri.getScheme(), "telega") || Intrinsics.areEqual(uri.getScheme(), "dahl")) && Intrinsics.areEqual(uri.getHost(), MIGRATION_LINK);
    }

    public static final boolean isDcEventDeepLink(Uri uri) {
        return uri != null && Intrinsics.areEqual(uri.getScheme(), "tg") && Intrinsics.areEqual(uri.getHost(), "dc_event");
    }

    private final void handleDcUpdateVersionDeepLink(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("dc_version");
            Integer intOrNull = queryParameter != null ? StringsKt.toIntOrNull(queryParameter) : null;
            String queryParameter2 = uri.getQueryParameter("force_relogin");
            boolean z = queryParameter2 != null ? Boolean.parseBoolean(queryParameter2) : false;
            if (intOrNull == null) {
                Napier.e$default(Napier.INSTANCE, "DC DeepLink: invalid dc_version", null, null, 6, null);
            } else {
                final DcEvent.UpdateVersion updateVersion = new DcEvent.UpdateVersion(intOrNull.intValue(), z);
                Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.dc.DCDeepLinkHandler$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DCDeepLinkHandler.handleDcUpdateVersionDeepLink$lambda$0(updateVersion);
                    }
                });
            }
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "DC DeepLink: error handling dc_update_version", e, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDcUpdateVersionDeepLink$lambda$0(DcEvent.UpdateVersion updateVersion) {
        DcEventHandler.INSTANCE.handleEvent(updateVersion);
    }

    private final void handleDcForceSwitchDeepLink(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("force_reconnect");
            final DcEvent.ForceSwitch forceSwitch = new DcEvent.ForceSwitch(queryParameter != null ? Boolean.parseBoolean(queryParameter) : false);
            Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.dc.DCDeepLinkHandler$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DCDeepLinkHandler.handleDcForceSwitchDeepLink$lambda$1(forceSwitch);
                }
            });
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "DC DeepLink: error handling dc_force_switch", e, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDcForceSwitchDeepLink$lambda$1(DcEvent.ForceSwitch forceSwitch) {
        DcEventHandler.INSTANCE.handleEvent(forceSwitch);
    }
}
