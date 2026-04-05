package ru.ok.android.externcalls.sdk.audio.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.Logger;

/* JADX INFO: compiled from: DeviceSwitchHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DeviceSwitchHelper {
    private final Function1 applyDevice;
    private final boolean isEnabled;
    private final String logTag;
    private final Logger logger;
    private Object ongoingAudioDevice;
    private Object pendingAudioDevice;

    public DeviceSwitchHelper(boolean z, Logger logger, String logTag, Function1 applyDevice) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(applyDevice, "applyDevice");
        this.isEnabled = z;
        this.logger = logger;
        this.logTag = logTag;
        this.applyDevice = applyDevice;
    }

    public final void onDeviceSwitchRequested(Object obj) {
        if (!this.isEnabled) {
            this.applyDevice.invoke(obj);
            return;
        }
        Object obj2 = this.pendingAudioDevice;
        if (obj2 != null) {
            Object obj3 = this.ongoingAudioDevice;
            if (obj3 != null) {
                if (Intrinsics.areEqual(obj3, obj)) {
                    this.logger.d(this.logTag, "Pending device " + obj2 + " is not the same as proposed one, but ongoing device " + obj3 + " is, ignore");
                    return;
                }
                if (Intrinsics.areEqual(obj2, obj)) {
                    this.logger.d(this.logTag, "Pending device " + obj2 + " is the same as proposed one, reset ongoing device " + obj3 + " to null");
                    this.ongoingAudioDevice = null;
                    return;
                }
                this.ongoingAudioDevice = obj;
                this.logger.d(this.logTag, "Pending device " + obj2 + " and ongoing device " + obj3 + " are both not the same as proposed one, replace ongoing device with " + obj);
                return;
            }
            if (Intrinsics.areEqual(obj2, obj)) {
                this.logger.d(this.logTag, "Pending device " + obj2 + " is the same with proposed one, ignore");
                return;
            }
            this.logger.d(this.logTag, "Pending device " + obj2 + " is not the same as proposed one - " + obj + ". Keep it as ongoing");
            this.ongoingAudioDevice = obj;
            return;
        }
        this.logger.d(this.logTag, "Pending device not yet present. Register " + obj + " as new one");
        this.pendingAudioDevice = obj;
        this.ongoingAudioDevice = null;
        this.applyDevice.invoke(obj);
    }

    public final void onDeviceSwitched() {
        if (this.isEnabled) {
            this.logger.d(this.logTag, "Pending device doesn't matter anymore. Reset");
            this.pendingAudioDevice = null;
            Object obj = this.ongoingAudioDevice;
            this.ongoingAudioDevice = null;
            if (obj != null) {
                this.logger.d(this.logTag, "Pending device reset done, but ongoing device found, start flow again for " + obj);
                onDeviceSwitchRequested(obj);
                return;
            }
            this.logger.d(this.logTag, "Pending device reset done, no ongoing device found");
        }
    }
}
