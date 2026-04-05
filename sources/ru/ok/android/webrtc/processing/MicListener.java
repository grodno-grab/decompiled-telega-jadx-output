package ru.ok.android.webrtc.processing;

import android.os.SystemClock;
import java.util.concurrent.CopyOnWriteArraySet;
import org.webrtc.audio.JavaAudioDeviceModule;
import ru.ok.android.external.sdk.MicSampleListener;
import ru.ok.android.processing.PCMWrapper;

/* JADX INFO: loaded from: classes5.dex */
public class MicListener implements JavaAudioDeviceModule.AudioRecordSampleHook {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordSampleHook
    public void onWebRtcAudioRecordSamplesReady(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PCMWrapper pCMWrapperWrap = PCMWrapper.wrap(i, bArr, i4, i5);
        for (a aVar : this.a) {
            if (aVar.c < jElapsedRealtime) {
                aVar.c = aVar.b + jElapsedRealtime;
                aVar.a.onSample(i, i2, i3, pCMWrapperWrap);
            }
        }
    }

    public void registerCallback(MicSampleListener micSampleListener, long j) {
        this.a.add(new a(micSampleListener, j));
    }

    public void removeCallback(MicSampleListener micSampleListener) {
        this.a.remove(new a(micSampleListener, 0L));
    }
}
