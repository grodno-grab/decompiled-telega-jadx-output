package ru.ok.android.webrtc;

import android.media.projection.MediaProjection;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.webrtc.ContextUtils;
import org.webrtc.EglBase;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.audio.JavaAudioDeviceModule;
import ru.ok.android.external.sdk.MicSampleListener;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.PatchedVideoEncoderFactory;
import ru.ok.android.webrtc.mediaadaptation.NetworkConditionProvider;
import ru.ok.android.webrtc.mediarecord.AudioRecordCallback;
import ru.ok.android.webrtc.processing.MicListener;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class SharedPeerConnectionFactory {
    public final ExecutorService a;
    public final RTCLog b;
    public volatile String c;
    public volatile PeerConnectionFactory d;
    public final OKDefaultVideoDecoderFactory e;
    public MicListener f;
    public JavaAudioDeviceModule g;
    public EglBase h;
    public final NetworkConditionProvider i;
    public final PatchedVideoEncoderFactory j;
    public int k = 0;
    public volatile Disposable l;

    /* JADX INFO: renamed from: ru.ok.android.webrtc.SharedPeerConnectionFactory$1, reason: invalid class name */
    class AnonymousClass1 implements JavaAudioDeviceModule.AudioRecordErrorCallback {
        public final /* synthetic */ AudioRecordCallback a;
        public final /* synthetic */ RTCLog b;

        public AnonymousClass1(AudioRecordCallback audioRecordCallback, RTCLog rTCLog) {
            this.a = audioRecordCallback;
            this.b = rTCLog;
        }

        public final /* synthetic */ void a(String str) {
            SharedPeerConnectionFactory.this.a(str);
        }

        @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
        public void onWebRtcAudioRecordError(String str) {
            this.a.onWebRtcAudioRecordError(str);
            this.b.log("SharedPeerConnectionFac", "onWebRtcAudioRecordError: " + str);
            this.b.reportException("SharedPeerConnectionFac", "onWebRtcAudioRecordError", new Exception("onWebRtcAudioRecordError " + str));
        }

        @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
        public void onWebRtcAudioRecordInitError(String str) {
            this.a.onWebRtcAudioRecordInitError(str);
            this.b.log("SharedPeerConnectionFac", "onWebRtcAudioRecordInitError: " + str);
            this.b.reportException("SharedPeerConnectionFac", "onWebRtcAudioRecordInitError", new Exception("onWebRtcAudioRecordInitError " + str));
        }

        @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
        public void onWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, final String str) {
            this.a.onWebRtcAudioRecordStartError(audioRecordStartErrorCode, str);
            this.b.log("SharedPeerConnectionFac", "onWebRtcAudioRecordStartError: . " + str);
            SharedPeerConnectionFactory.this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(str);
                }
            });
        }
    }

    public SharedPeerConnectionFactory(ExecutorService executorService, final EglBase eglBase, final RTCLog rTCLog, final CallParams callParams, NetworkConditionProvider networkConditionProvider, CallEventualStatSender callEventualStatSender) {
        boolean z = false;
        this.a = executorService;
        this.b = rTCLog;
        this.i = networkConditionProvider;
        this.e = new OKDefaultVideoDecoderFactory(eglBase.getEglBaseContext(), rTCLog);
        EglBase.Context eglBaseContext = eglBase.getEglBaseContext();
        if (callParams.getMediaAdaptation() != null && ((callParams.getMediaAdaptation().getP2pCallSettings() != null && callParams.getMediaAdaptation().getP2pCallSettings().isEnabled()) || (callParams.getMediaAdaptation().getGroupCallSettings() != null && callParams.getMediaAdaptation().getGroupCallSettings().isEnabled()))) {
            z = true;
        }
        PatchedVideoEncoderFactory patchedVideoEncoderFactory = new PatchedVideoEncoderFactory(eglBaseContext, z, callEventualStatSender, callParams, rTCLog);
        this.j = patchedVideoEncoderFactory;
        if (networkConditionProvider != null) {
            networkConditionProvider.addEventListener(patchedVideoEncoderFactory);
        }
        executorService.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(eglBase, rTCLog, callParams);
            }
        });
    }

    public final void a(EglBase eglBase, RTCLog rTCLog, CallParams callParams) {
        CallParams.AudioRedundancyParams audioRedundancyParams = callParams.getAudioRedundancyParams();
        CallParams.AudioAdaptationParams audioAdaptationParams = callParams.getAudioAdaptationParams();
        String fieldTrials = callParams.getExperiments().getFieldTrials();
        this.h = eglBase;
        rTCLog.log("SharedPeerConnectionFac", "create");
        this.c = "H264";
        rTCLog.log("SharedPeerConnectionFac", "Preferred video codec: " + this.c);
        rTCLog.log("SharedPeerConnectionFac", "Create internal peer connection factory ...");
        AudioRecordCallback audioRecordCallback = new AudioRecordCallback(rTCLog);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(audioRecordCallback, rTCLog);
        JavaAudioDeviceModule.Builder builder = JavaAudioDeviceModule.builder(ContextUtils.getApplicationContext());
        MicListener micListener = new MicListener();
        this.f = micListener;
        this.g = builder.setAudioRecordSampleHook(micListener).setAudioRecordStateCallback(audioRecordCallback).setAudioRecordErrorCallback(anonymousClass1).setAudioTrackStateCallback(audioRecordCallback).setAudioTrackErrorCallback(audioRecordCallback).setUseSilenceProviderIfMutedOnInit(PeerConnectionClient.isEarlyAudioRecordingEnabled()).createAudioDeviceModule();
        if (PeerConnectionClient.isEarlyAudioRecordingEnabled()) {
            this.g.setMicrophoneMute(true);
        }
        String fieldTrials2 = PeerConnectionClient.getFieldTrials(audioRedundancyParams, audioAdaptationParams, fieldTrials);
        rTCLog.log("SharedPeerConnectionFac", "Field trials: " + fieldTrials2);
        PeerConnectionFactory.initializeFieldTrials(fieldTrials2);
        this.d = PeerConnectionFactory.builder().setVideoDecoderFactory(this.e).setVideoEncoderFactory(this.j).setAudioDeviceModule(this.g).createPeerConnectionFactory();
        if (this.d == null) {
            throw new IllegalStateException();
        }
        rTCLog.log("SharedPeerConnectionFac", MiscHelper.identity2(this.d) + " was created");
        StringBuilder sb = new StringBuilder("Is VIDEO HW acceleration enabled? ");
        sb.append(MiscHelper.toYesNo(Boolean.valueOf(MiscHelper.isVideoHwAccelerationEnabled())));
        rTCLog.log("SharedPeerConnectionFac", sb.toString());
        if (!MiscHelper.isVideoHwAccelerationEnabled() || eglBase == null) {
            return;
        }
        rTCLog.log("SharedPeerConnectionFac", "Enable video hardware acceleration options for " + MiscHelper.identity2(this.d));
    }

    public void addEncoderFactoryListener(PatchedVideoEncoderFactory.Listener listener) {
        PatchedVideoEncoderFactory patchedVideoEncoderFactory = this.j;
        if (patchedVideoEncoderFactory != null) {
            patchedVideoEncoderFactory.addListener(listener);
        }
    }

    public final /* synthetic */ void b(boolean z) {
        JavaAudioDeviceModule javaAudioDeviceModule = this.g;
        if (javaAudioDeviceModule != null) {
            javaAudioDeviceModule.setMicrophoneMute(z);
        }
    }

    public void disableHWVPX() {
        this.e.disableHWVPX();
    }

    public final void e(final boolean z) {
        this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(z);
            }
        });
    }

    public EglBase getEglBase() {
        return this.h;
    }

    public ExecutorService getExecutor() {
        return this.a;
    }

    public PeerConnectionFactory getFactory() {
        return this.d;
    }

    public String getLastSelectedEncoderName() {
        return this.j.getLastSelectedEncoderName();
    }

    public void release() {
        this.b.log("SharedPeerConnectionFac", "release");
        this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b();
            }
        });
    }

    public void removeEncoderFactoryListener(PatchedVideoEncoderFactory.Listener listener) {
        PatchedVideoEncoderFactory patchedVideoEncoderFactory = this.j;
        if (patchedVideoEncoderFactory != null) {
            patchedVideoEncoderFactory.removeListener(listener);
        }
    }

    public final void b(final SharedLocalMediaStreamSource sharedLocalMediaStreamSource, final MediaProjection mediaProjection) {
        this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(sharedLocalMediaStreamSource, mediaProjection);
            }
        });
    }

    public final void c() {
        this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        });
    }

    public final void b(final SharedLocalMediaStreamSource sharedLocalMediaStreamSource) {
        this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(sharedLocalMediaStreamSource);
            }
        });
    }

    public final void b(final MicSampleListener micSampleListener, final long j) {
        this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(micSampleListener, j);
            }
        });
    }

    public final void b(final MicSampleListener micSampleListener) {
        this.a.execute(new Runnable() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(micSampleListener);
            }
        });
    }

    public final void b() {
        this.b.log("SharedPeerConnectionFac", "releaseInternal");
        PeerConnectionFactory peerConnectionFactory = this.d;
        if (peerConnectionFactory != null) {
            NetworkConditionProvider networkConditionProvider = this.i;
            if (networkConditionProvider != null) {
                networkConditionProvider.removeEventListener(this.j);
            }
            peerConnectionFactory.dispose();
            this.b.log("SharedPeerConnectionFac", MiscHelper.identity2(peerConnectionFactory) + " was disposed.");
            this.d = null;
        }
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        JavaAudioDeviceModule javaAudioDeviceModule = this.g;
        if (javaAudioDeviceModule != null) {
            javaAudioDeviceModule.release();
            this.g = null;
        }
    }

    public final /* synthetic */ void a() {
        JavaAudioDeviceModule javaAudioDeviceModule = this.g;
        if (javaAudioDeviceModule != null) {
            javaAudioDeviceModule.restartAudioRecording(false);
        }
    }

    public final /* synthetic */ void a(SharedLocalMediaStreamSource sharedLocalMediaStreamSource, MediaProjection mediaProjection) {
        sharedLocalMediaStreamSource.setScreenShareAudioRecordEnabled(true);
        this.g.startDeviceAudioShare(mediaProjection);
    }

    public final /* synthetic */ void a(SharedLocalMediaStreamSource sharedLocalMediaStreamSource) {
        sharedLocalMediaStreamSource.setScreenShareAudioRecordEnabled(false);
        this.g.stopDeviceAudioShare();
    }

    public final /* synthetic */ void a(MicSampleListener micSampleListener, long j) {
        MicListener micListener = this.f;
        if (micListener != null) {
            micListener.registerCallback(micSampleListener, j);
        }
    }

    public final /* synthetic */ void a(MicSampleListener micSampleListener) {
        MicListener micListener = this.f;
        if (micListener != null) {
            micListener.removeCallback(micSampleListener);
        }
    }

    public final void a(final String str) {
        if (this.d == null) {
            this.b.log("SharedPeerConnectionFac", "Already released. Ignore audio restart request");
            return;
        }
        int i = this.k;
        if (i >= 3) {
            this.b.reportException("SharedPeerConnectionFac", "onWebRtcAudioRecordStartError", new Exception("onWebRtcAudioRecordStartError(" + this.k + " attempts done) " + str));
            return;
        }
        this.k = i + 1;
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        this.l = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(Schedulers.from(this.a)).subscribe(new Consumer() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda8
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.a(str, (Long) obj);
            }
        }, new Consumer() { // from class: ru.ok.android.webrtc.SharedPeerConnectionFactory$$ExternalSyntheticLambda9
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.a((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ void a(String str, Long l) {
        JavaAudioDeviceModule javaAudioDeviceModule = this.g;
        if (javaAudioDeviceModule == null) {
            return;
        }
        this.b.log("SharedPeerConnectionFac", "Restart audio recording after error: " + str);
        javaAudioDeviceModule.restartAudioRecording(true);
    }

    public final /* synthetic */ void a(Throwable th) {
        this.b.reportException("SharedPeerConnectionFac", "Can't restart audio on start error", new IllegalStateException("Audio restart failed", th));
    }
}
