package ru.ok.android.webrtc.mediaadaptation;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class DelegatingNetworkConditionProvider implements NetworkConditionProvider {
    public final RTCLog a;
    public volatile NetworkConditionProvider b;
    public final CopyOnWriteArrayList c;
    public MediaAdaptation$NetworkConditionChange d;
    public final MediaAdaptation$EventListener e;

    public DelegatingNetworkConditionProvider(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
        this.c = new CopyOnWriteArrayList();
        this.d = new MediaAdaptation$NetworkConditionChange(MediaAdaptation$NetworkCondition.GOOD, new MediaAdaptation$NetworkState(0.0d, 0.0d), null, true);
        this.e = new MediaAdaptation$EventListener() { // from class: ru.ok.android.webrtc.mediaadaptation.DelegatingNetworkConditionProvider$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$EventListener
            public final void onNetworkConditionChanged(MediaAdaptation$NetworkConditionChange mediaAdaptation$NetworkConditionChange) {
                DelegatingNetworkConditionProvider.a(this.f$0, mediaAdaptation$NetworkConditionChange);
            }
        };
    }

    public static final void a(DelegatingNetworkConditionProvider this$0, MediaAdaptation$NetworkConditionChange change) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(change, "change");
        this$0.d = change;
        Iterator it = this$0.c.iterator();
        while (it.hasNext()) {
            ((MediaAdaptation$EventListener) it.next()).onNetworkConditionChanged(change);
        }
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkConditionProvider
    public void addEventListener(MediaAdaptation$EventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.c.contains(listener)) {
            return;
        }
        this.c.add(listener);
        listener.onNetworkConditionChanged(this.d);
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkConditionProvider
    public void removeEventListener(MediaAdaptation$EventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.remove(listener);
    }

    public final void setSourceProvider(NetworkConditionProvider networkConditionProvider) {
        this.a.log("MediaAdaptation", "Set new condition provider source. Is null = " + (networkConditionProvider == null));
        NetworkConditionProvider networkConditionProvider2 = this.b;
        if (networkConditionProvider2 != null) {
            networkConditionProvider2.removeEventListener(this.e);
        }
        this.b = networkConditionProvider;
        if (networkConditionProvider != null) {
            networkConditionProvider.addEventListener(this.e);
            return;
        }
        MediaAdaptation$NetworkConditionChange mediaAdaptation$NetworkConditionChange = new MediaAdaptation$NetworkConditionChange(MediaAdaptation$NetworkCondition.GOOD, new MediaAdaptation$NetworkState(0.0d, 0.0d), null, true);
        this.a.log("MediaAdaptation", "Since there are no new provider, trigger state change to " + mediaAdaptation$NetworkConditionChange);
        this.e.onNetworkConditionChanged(mediaAdaptation$NetworkConditionChange);
    }
}
