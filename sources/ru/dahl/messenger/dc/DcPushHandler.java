package ru.dahl.messenger.dc;

import io.github.aakira.napier.Napier;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.dahl.messenger.dc.DcEvent;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: DCPushHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DcPushHandler {
    public static final DcPushHandler INSTANCE = new DcPushHandler();
    private static final String KEY_DC_VERSION = "dc_version";
    private static final String KEY_FORCE_RECONNECT = "force_reconnect";
    private static final String KEY_FORCE_RELOGIN = "force_relogin";

    private DcPushHandler() {
    }

    public final void handleDcUpdateVersion(Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            String str = data.get(KEY_DC_VERSION);
            Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
            String str2 = data.get(KEY_FORCE_RELOGIN);
            boolean z = str2 != null ? Boolean.parseBoolean(str2) : false;
            if (intOrNull == null) {
                Napier.e$default(Napier.INSTANCE, "Invalid dc_version", null, null, 6, null);
            } else {
                final DcEvent.UpdateVersion updateVersion = new DcEvent.UpdateVersion(intOrNull.intValue(), z);
                Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.dc.DcPushHandler$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DcPushHandler.handleDcUpdateVersion$lambda$0(updateVersion);
                    }
                });
            }
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Error handling dc_update_version", e, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDcUpdateVersion$lambda$0(DcEvent.UpdateVersion updateVersion) {
        DcEventHandler.INSTANCE.handleEvent(updateVersion);
    }

    public final void handleDcForceSwitch(Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            String str = data.get(KEY_FORCE_RECONNECT);
            final DcEvent.ForceSwitch forceSwitch = new DcEvent.ForceSwitch(str != null ? Boolean.parseBoolean(str) : false);
            Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.dc.DcPushHandler$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    DcPushHandler.handleDcForceSwitch$lambda$1(forceSwitch);
                }
            });
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Error handling dc_force_switch", e, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDcForceSwitch$lambda$1(DcEvent.ForceSwitch forceSwitch) {
        DcEventHandler.INSTANCE.handleEvent(forceSwitch);
    }
}
