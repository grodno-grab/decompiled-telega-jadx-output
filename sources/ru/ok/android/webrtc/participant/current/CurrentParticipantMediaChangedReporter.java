package ru.ok.android.webrtc.participant.current;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.MutableMediaSettings;

/* JADX INFO: loaded from: classes5.dex */
public final class CurrentParticipantMediaChangedReporter implements MutableMediaSettings.EventListener {
    public final Listener a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public Boolean e;

    public interface Listener {
        void onCurrentUserChanged();
    }

    public CurrentParticipantMediaChangedReporter(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // ru.ok.android.webrtc.MutableMediaSettings.EventListener
    public void onMediaSettingsChanged(MutableMediaSettings mediaSettings) {
        Intrinsics.checkNotNullParameter(mediaSettings, "mediaSettings");
        boolean z = (Intrinsics.areEqual(this.b, Boolean.valueOf(mediaSettings.isAudioEnabled())) && Intrinsics.areEqual(this.c, Boolean.valueOf(mediaSettings.isVideoEnabled())) && Intrinsics.areEqual(this.d, Boolean.valueOf(mediaSettings.isAnimojiEnabled())) && Intrinsics.areEqual(this.e, Boolean.valueOf(mediaSettings.isScreenCaptureEnabled()))) ? false : true;
        this.b = Boolean.valueOf(mediaSettings.isAudioEnabled());
        this.c = Boolean.valueOf(mediaSettings.isVideoEnabled());
        this.d = Boolean.valueOf(mediaSettings.isAnimojiEnabled());
        this.e = Boolean.valueOf(mediaSettings.isScreenCaptureEnabled());
        if (z) {
            this.a.onCurrentUserChanged();
        }
    }
}
