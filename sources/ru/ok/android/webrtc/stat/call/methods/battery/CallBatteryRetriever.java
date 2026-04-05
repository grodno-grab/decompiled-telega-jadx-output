package ru.ok.android.webrtc.stat.call.methods.battery;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryRetriever;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallBatteryRetriever {
    public final Context a;
    public final RTCLog b;
    public final TimeProvider c;
    public Listener d;
    public final CallBatteryRetriever$receiver$1 e;

    public static final class BatteryInfo {
        public final boolean a;
        public final long b;
        public final int c;

        public BatteryInfo(boolean z, long j, int i) {
            this.a = z;
            this.b = j;
            this.c = i;
        }

        public final int getLevel() {
            return this.c;
        }

        public final long getTimestamp() {
            return this.b;
        }

        public final boolean isCharging() {
            return this.a;
        }
    }

    public interface Listener {
        void onInfoUpdated(BatteryInfo batteryInfo);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryRetriever$receiver$1] */
    public CallBatteryRetriever(Context context, RTCLog logger, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = context;
        this.b = logger;
        this.c = timeProvider;
        this.e = new BroadcastReceiver() { // from class: ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryRetriever$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                CallBatteryRetriever.Listener listener = this.a.d;
                if (listener != null) {
                    listener.onInfoUpdated(CallBatteryRetriever.access$parse(this.a, intent));
                }
            }
        };
    }

    public static final BatteryInfo access$parse(CallBatteryRetriever callBatteryRetriever, Intent intent) {
        callBatteryRetriever.getClass();
        int intExtra = intent.getIntExtra("level", 0);
        long msSinceBoot = callBatteryRetriever.c.getMsSinceBoot();
        int intExtra2 = intent.getIntExtra("status", -1);
        return new BatteryInfo(intExtra2 == 2 || intExtra2 == 5, msSinceBoot, intExtra);
    }

    public final BatteryInfo startListening(Listener l) {
        Intent intentRegisterReceiver;
        Intrinsics.checkNotNullParameter(l, "l");
        this.d = l;
        try {
            intentRegisterReceiver = this.a.registerReceiver(this.e, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception e) {
            this.b.log("CallBatteryRetriever", "Can't register BroadcastReceiver: " + e.getMessage());
            intentRegisterReceiver = null;
        }
        if (intentRegisterReceiver == null) {
            return null;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("level", 0);
        long msSinceBoot = this.c.getMsSinceBoot();
        int intExtra2 = intentRegisterReceiver.getIntExtra("status", -1);
        return new BatteryInfo(intExtra2 == 2 || intExtra2 == 5, msSinceBoot, intExtra);
    }

    public final void stopListening() {
        this.d = null;
        try {
            this.a.unregisterReceiver(this.e);
        } catch (Exception e) {
            this.b.log("CallBatteryRetriever", "Can't unregister BroadcastReceiver: " + e.getMessage());
        }
    }
}
