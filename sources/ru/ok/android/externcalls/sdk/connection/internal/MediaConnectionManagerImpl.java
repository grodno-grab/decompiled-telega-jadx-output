package ru.ok.android.externcalls.sdk.connection.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.external.sdk.TopologyChangedListener;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionListener$ConnectedInfo;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionListener$DisconnectedInfo;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.listeners.CallStatsListener;

/* JADX INFO: compiled from: MediaConnectionManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaConnectionManagerImpl implements CallStatsListener, TopologyChangedListener {
    private static final Companion Companion = new Companion(null);
    private final Runnable disconnectRunnable;
    private final Handler handler;
    private final Function0 isConversationEnded;
    private boolean isDataConnected;
    private boolean isFirstConnection;
    private boolean isIceConnected;
    private MediaConnectionListener$ConnectedInfo lastConnectedInfo;
    private MediaConnectionListener$DisconnectedInfo lastDisconnectedInfo;
    private final CopyOnWriteArrayList listeners;
    private final RTCLog log;
    private final Runnable noDataRunnable;
    private State reportedState;
    private final MediaConnectionSettings settings;

    /* JADX INFO: compiled from: MediaConnectionManagerImpl.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.DISCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MediaConnectionManagerImpl(RTCLog log, Function0 isConversationEnded, MediaConnectionSettings settings) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(isConversationEnded, "isConversationEnded");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.log = log;
        this.isConversationEnded = isConversationEnded;
        this.settings = settings;
        this.listeners = new CopyOnWriteArrayList();
        this.handler = new Handler(Looper.getMainLooper());
        this.isFirstConnection = true;
        this.reportedState = State.DISCONNECTED;
        this.disconnectRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.connection.internal.MediaConnectionManagerImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MediaConnectionManagerImpl.disconnectRunnable$lambda$0(this.f$0);
            }
        };
        this.noDataRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.connection.internal.MediaConnectionManagerImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MediaConnectionManagerImpl.noDataRunnable$lambda$1(this.f$0);
            }
        };
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MediaConnectionManagerImpl.kt */
    private static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State NONE = new State("NONE", 0);
        public static final State CONNECTED = new State("CONNECTED", 1);
        public static final State DISCONNECTED = new State("DISCONNECTED", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{NONE, CONNECTED, DISCONNECTED};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i) {
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void disconnectRunnable$lambda$0(MediaConnectionManagerImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.disconnectConfirmedCheck();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void noDataRunnable$lambda$1(MediaConnectionManagerImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.noDataCallbackTimeout();
    }

    @Override // ru.ok.android.external.sdk.TopologyChangedListener
    public void onTopologyUpdated(Topology oldTopology, Topology newTopology) {
        Intrinsics.checkNotNullParameter(oldTopology, "oldTopology");
        Intrinsics.checkNotNullParameter(newTopology, "newTopology");
        this.log.log("MediaConnectionManager", "topology changed: oldTopology=" + oldTopology + " newTopology=" + newTopology);
    }

    @Override // ru.ok.android.webrtc.listeners.CallStatsListener
    public void onMediaDataReceived(long j) {
        boolean z = this.isDataConnected;
        boolean z2 = j < this.settings.getNoMediaReportTimeoutMs();
        this.isDataConnected = z2;
        if (z != z2) {
            this.log.log("MediaConnectionManager", "isDataConnected=" + z2 + " timeSinceBytesReceivedMs=" + j);
        }
        reportNewStateIfNeeded();
        this.handler.removeCallbacks(this.noDataRunnable);
        this.handler.postDelayed(this.noDataRunnable, this.settings.getNoMediaReportTimeoutMs());
    }

    public final void onIceConnected() {
        this.log.log("MediaConnectionManager", "onIceConnected");
        this.isIceConnected = true;
        this.handler.removeCallbacks(this.disconnectRunnable);
        reportNewStateIfNeeded();
    }

    public final void onIceDisconnected() {
        this.log.log("MediaConnectionManager", "onIceDisconnected");
        this.handler.postDelayed(this.disconnectRunnable, this.settings.getNoIceConnectionReportTimeoutMs());
    }

    public final void release() {
        this.handler.removeCallbacksAndMessages(null);
    }

    private final void disconnectConfirmedCheck() {
        this.log.log("MediaConnectionManager", "onIceDisconnected after timeout");
        this.isIceConnected = false;
        reportNewStateIfNeeded();
    }

    private final void noDataCallbackTimeout() {
        this.log.log("MediaConnectionManager", "noDataCallbackTimeout after timeout");
        this.isDataConnected = false;
        reportNewStateIfNeeded();
    }

    private final void reportNewStateIfNeeded() {
        State state;
        State state2 = this.reportedState;
        boolean z = this.isIceConnected;
        if (z || this.isDataConnected) {
            state = State.CONNECTED;
        } else {
            state = State.NONE;
            if (state2 != state) {
                state = State.DISCONNECTED;
            }
        }
        if (state2 != state) {
            this.log.log("MediaConnectionManager", "new state: " + state + " isIceConnected=" + z + " isDataConnected=" + this.isDataConnected);
            reportNewState(state);
            this.isFirstConnection = false;
            this.reportedState = state;
        }
    }

    private final void reportNewState(State state) {
        if (shouldReport()) {
            int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i == 1) {
                this.lastConnectedInfo = createConnectedInfo();
                Iterator it = this.listeners.iterator();
                if (it.hasNext()) {
                    WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                    throw null;
                }
                return;
            }
            if (i != 2) {
                return;
            }
            this.lastDisconnectedInfo = createDisconnectedInfo();
            Iterator it2 = this.listeners.iterator();
            if (it2.hasNext()) {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it2.next());
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ru.ok.android.externcalls.sdk.connection.MediaConnectionListener$ConnectedInfo] */
    private final MediaConnectionListener$ConnectedInfo createConnectedInfo() {
        final boolean z = this.isFirstConnection;
        return new Object(z) { // from class: ru.ok.android.externcalls.sdk.connection.MediaConnectionListener$ConnectedInfo
            private final boolean isFirstConnection;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MediaConnectionListener$ConnectedInfo) && this.isFirstConnection == ((MediaConnectionListener$ConnectedInfo) obj).isFirstConnection;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isFirstConnection);
            }

            public String toString() {
                return "ConnectedInfo(isFirstConnection=" + this.isFirstConnection + ")";
            }

            {
                this.isFirstConnection = z;
            }
        };
    }

    private final MediaConnectionListener$DisconnectedInfo createDisconnectedInfo() {
        return MediaConnectionListener$DisconnectedInfo.INSTANCE;
    }

    private final boolean shouldReport() {
        return !((Boolean) this.isConversationEnded.invoke()).booleanValue();
    }

    /* JADX INFO: compiled from: MediaConnectionManagerImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
