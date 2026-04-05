package org.webrtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.webrtc.CalledByNative;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import org.webrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes5.dex */
public class WebRtcAudioRecord {
    private static final int AUDIO_RECORD_START = 0;
    private static final int AUDIO_RECORD_STOP = 1;
    private static final long AUDIO_RECORD_THREAD_JOIN_TIMEOUT_MS = 2000;
    private static final int BUFFERS_PER_SECOND = 100;
    private static final int BUFFER_SIZE_FACTOR = 2;
    private static final int CALLBACK_BUFFER_SIZE_MS = 10;
    private static final int CHECK_REC_STATUS_DELAY_MS = 100;
    public static final int DEFAULT_AUDIO_FORMAT = 2;
    public static final int DEFAULT_AUDIO_SOURCE = 7;
    private static final String TAG = "WebRtcAudioRecordExternal";
    private static final AtomicInteger nextSchedulerId = new AtomicInteger(0);
    private final int audioFormat;
    private final AudioManager audioManager;
    private final JavaAudioDeviceModule.AudioRecordSampleHook audioRecordSampleHook;
    private final JavaAudioDeviceModule.SamplesReadyCallback audioSamplesReadyCallback;
    private final int audioSource;
    private final AtomicReference<Boolean> audioSourceMatchesRecordingSessionRef;
    private AudioRecordThread audioThread;
    private ByteBuffer byteBuffer;
    private final Context context;
    private volatile AudioRecord deviceAudioRecord;
    private ByteBuffer deviceByteBuffer;
    private final WebRtcAudioEffects effects;
    private byte[] emptyBytes;
    private final JavaAudioDeviceModule.AudioRecordErrorCallback errorCallback;
    private final ScheduledExecutorService executor;
    private ScheduledFuture<String> future;
    private volatile int initChannels;
    private volatile int initSampleRate;
    private final boolean isAcousticEchoCancelerSupported;
    private final boolean isNoiseSuppressorSupported;
    private MediaProjection mediaProjection;
    private volatile boolean microphoneMute;
    private long nativeAudioRecord;
    private AudioDeviceInfo preferredDevice;
    private volatile RecordState recordState;
    private final Object recordSwapLock;
    private volatile WebRtcSilenceProvider silenceProvider;
    private final JavaAudioDeviceModule.AudioRecordStateCallback stateCallback;
    private final boolean useSilenceProviderIfMutedOnInit;
    private volatile AudioRecord voiceAudioRecord;

    private enum RecordState {
        NONE,
        INITED,
        STARTED,
        STOPPED,
        RELEASED
    }

    private int channelCountToConfiguration(int i) {
        return i == 1 ? 16 : 12;
    }

    private native void nativeCacheDirectBufferAddress(long j, ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeDataIsRecorded(long j, int i, long j2);

    private native void nativeDeviceCacheDirectBufferAddress(long j, ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeDeviceDataIsRecorded(long j, int i, long j2);

    private class AudioRecordThread extends Thread {
        private volatile boolean keepAlive;
        private volatile boolean startReported;

        public AudioRecordThread(String str) {
            super(str);
            this.keepAlive = true;
            this.startReported = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            Logging.d(WebRtcAudioRecord.TAG, "AudioRecordThread" + WebRtcAudioUtils.getThreadInfo());
            synchronized (WebRtcAudioRecord.this.recordSwapLock) {
                try {
                    if (WebRtcAudioRecord.this.voiceAudioRecord == null && WebRtcAudioRecord.this.silenceProvider == null) {
                        return;
                    }
                    WebRtcAudioRecord.assertTrue(WebRtcAudioRecord.this.silenceProvider != null || (WebRtcAudioRecord.this.voiceAudioRecord != null && WebRtcAudioRecord.this.voiceAudioRecord.getRecordingState() == 3));
                    WebRtcAudioRecord.this.doAudioRecordStateCallback(0);
                    System.nanoTime();
                    AudioTimestamp audioTimestamp = new AudioTimestamp();
                    AudioTimestamp audioTimestamp2 = new AudioTimestamp();
                    while (this.keepAlive) {
                        if (WebRtcAudioRecord.this.voiceAudioRecord == null && WebRtcAudioRecord.this.silenceProvider == null) {
                            Logging.e(WebRtcAudioRecord.TAG, "AudioRecordThread: null record and silence provider");
                        } else {
                            trySendDeviceAudioSamples(audioTimestamp2);
                            trySendAudioSamples(audioTimestamp);
                        }
                    }
                    WebRtcAudioRecord.this.doAudioRecordStop(false);
                    WebRtcAudioRecord.this.doAudioRecordStop(true);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void trySendDeviceAudioSamples(AudioTimestamp audioTimestamp) {
            int i;
            long j;
            if (WebRtcAudioRecord.this.deviceAudioRecord != null && WebRtcAudioRecord.this.deviceAudioRecord.getRecordingState() == 3) {
                synchronized (WebRtcAudioRecord.this.recordSwapLock) {
                    if (WebRtcAudioRecord.this.deviceAudioRecord != null) {
                        WebRtcAudioRecord.this.deviceAudioRecord.getAudioFormat();
                        WebRtcAudioRecord.this.deviceAudioRecord.getChannelCount();
                        WebRtcAudioRecord.this.deviceAudioRecord.getSampleRate();
                        i = WebRtcAudioRecord.this.deviceAudioRecord.read(WebRtcAudioRecord.this.deviceByteBuffer, WebRtcAudioRecord.this.deviceByteBuffer.capacity());
                    } else {
                        i = -3;
                    }
                    j = 0;
                    try {
                        if (WebRtcAudioRecord.this.deviceAudioRecord != null && WebRtcAudioRecord.this.deviceAudioRecord.getTimestamp(audioTimestamp, 0) == 0) {
                            j = audioTimestamp.nanoTime;
                        }
                    } catch (IllegalStateException unused) {
                    }
                }
                if (i == WebRtcAudioRecord.this.deviceByteBuffer.capacity()) {
                    if (this.keepAlive) {
                        WebRtcAudioRecord webRtcAudioRecord = WebRtcAudioRecord.this;
                        webRtcAudioRecord.nativeDeviceDataIsRecorded(webRtcAudioRecord.nativeAudioRecord, i, j);
                        return;
                    }
                    return;
                }
                String str = "device AudioRecord.read failed: " + i;
                Logging.e(WebRtcAudioRecord.TAG, str);
                if (i == -3) {
                    WebRtcAudioRecord.this.reportWebRtcAudioRecordError(str);
                }
            }
        }

        private void trySendAudioSamples(AudioTimestamp audioTimestamp) {
            int i;
            int audioFormat;
            int channelCount;
            int sampleRate;
            long j;
            synchronized (WebRtcAudioRecord.this.recordSwapLock) {
                try {
                    if (WebRtcAudioRecord.this.voiceAudioRecord != null) {
                        audioFormat = WebRtcAudioRecord.this.voiceAudioRecord.getAudioFormat();
                        channelCount = WebRtcAudioRecord.this.voiceAudioRecord.getChannelCount();
                        sampleRate = WebRtcAudioRecord.this.voiceAudioRecord.getSampleRate();
                        i = WebRtcAudioRecord.this.voiceAudioRecord.read(WebRtcAudioRecord.this.byteBuffer, WebRtcAudioRecord.this.byteBuffer.capacity());
                    } else if (WebRtcAudioRecord.this.silenceProvider != null) {
                        audioFormat = WebRtcAudioRecord.this.silenceProvider.getAudioFormat();
                        channelCount = WebRtcAudioRecord.this.silenceProvider.getChannelCount();
                        sampleRate = WebRtcAudioRecord.this.silenceProvider.getSampleRate();
                        i = WebRtcAudioRecord.this.silenceProvider.read(WebRtcAudioRecord.this.byteBuffer, WebRtcAudioRecord.this.byteBuffer.capacity());
                    } else {
                        i = -3;
                        audioFormat = 0;
                        channelCount = 0;
                        sampleRate = 0;
                    }
                    long j2 = 0;
                    try {
                        if (WebRtcAudioRecord.this.voiceAudioRecord != null && WebRtcAudioRecord.this.voiceAudioRecord.getTimestamp(audioTimestamp, 0) == 0) {
                            j2 = audioTimestamp.nanoTime;
                        }
                    } catch (IllegalStateException unused) {
                    }
                    j = j2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i == WebRtcAudioRecord.this.byteBuffer.capacity()) {
                if (WebRtcAudioRecord.this.audioRecordSampleHook != null) {
                    WebRtcAudioRecord.this.audioRecordSampleHook.onWebRtcAudioRecordSamplesReady(audioFormat, channelCount, sampleRate, WebRtcAudioRecord.this.byteBuffer.array(), WebRtcAudioRecord.this.byteBuffer.arrayOffset(), i);
                }
                if (WebRtcAudioRecord.this.audioSamplesReadyCallback != null) {
                    WebRtcAudioRecord.this.audioSamplesReadyCallback.onWebRtcAudioRecordSamplesReady(new JavaAudioDeviceModule.AudioSamples(audioFormat, channelCount, sampleRate, Arrays.copyOfRange(WebRtcAudioRecord.this.byteBuffer.array(), WebRtcAudioRecord.this.byteBuffer.arrayOffset(), WebRtcAudioRecord.this.byteBuffer.capacity() + WebRtcAudioRecord.this.byteBuffer.arrayOffset())));
                }
                if (WebRtcAudioRecord.this.microphoneMute) {
                    WebRtcAudioRecord.this.byteBuffer.put(WebRtcAudioRecord.this.emptyBytes);
                }
                if (this.keepAlive) {
                    WebRtcAudioRecord webRtcAudioRecord = WebRtcAudioRecord.this;
                    webRtcAudioRecord.nativeDataIsRecorded(webRtcAudioRecord.nativeAudioRecord, i, j);
                    return;
                }
                return;
            }
            int i2 = i;
            String str = "AudioRecord.read failed: " + i2;
            Logging.e(WebRtcAudioRecord.TAG, str);
            if (i2 == -3) {
                this.keepAlive = false;
                WebRtcAudioRecord.this.reportWebRtcAudioRecordError(str);
            }
        }

        public void stopThread() {
            Logging.d(WebRtcAudioRecord.TAG, "stopThread");
            this.keepAlive = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030 A[Catch: all -> 0x0013, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:14:0x0030, B:15:0x0034, B:13:0x0016), top: B:19:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doAudioRecordStop(boolean r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.recordSwapLock
            monitor-enter(r0)
            android.media.AudioRecord r1 = r4.voiceAudioRecord     // Catch: java.lang.Throwable -> L13 java.lang.IllegalStateException -> L15
            if (r1 == 0) goto L30
            android.media.AudioRecord r1 = r4.voiceAudioRecord     // Catch: java.lang.Throwable -> L13 java.lang.IllegalStateException -> L15
            r1.stop()     // Catch: java.lang.Throwable -> L13 java.lang.IllegalStateException -> L15
            if (r5 != 0) goto L30
            r5 = 1
            r4.doAudioRecordStateCallback(r5)     // Catch: java.lang.Throwable -> L13 java.lang.IllegalStateException -> L15
            goto L30
        L13:
            r5 = move-exception
            goto L36
        L15:
            r5 = move-exception
            java.lang.String r1 = "WebRtcAudioRecordExternal"
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L13
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r2.<init>()     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = "AudioRecord.stop failed: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L13
            r2.append(r5)     // Catch: java.lang.Throwable -> L13
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L13
            org.webrtc.Logging.e(r1, r5)     // Catch: java.lang.Throwable -> L13
        L30:
            org.webrtc.audio.WebRtcAudioRecord$RecordState r5 = org.webrtc.audio.WebRtcAudioRecord.RecordState.STOPPED     // Catch: java.lang.Throwable -> L13
            r4.recordState = r5     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L36:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.audio.WebRtcAudioRecord.doAudioRecordStop(boolean):void");
    }

    @CalledByNative
    WebRtcAudioRecord(Context context, AudioManager audioManager) {
        this(context, newDefaultScheduler(), audioManager, 7, 2, null, null, null, null, WebRtcAudioEffects.isAcousticEchoCancelerSupported(), WebRtcAudioEffects.isNoiseSuppressorSupported(), false);
    }

    public WebRtcAudioRecord(Context context, ScheduledExecutorService scheduledExecutorService, AudioManager audioManager, int i, int i2, JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback, JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback, JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback, JavaAudioDeviceModule.AudioRecordSampleHook audioRecordSampleHook, boolean z, boolean z2, boolean z3) {
        this.effects = new WebRtcAudioEffects();
        this.audioSourceMatchesRecordingSessionRef = new AtomicReference<>();
        this.recordState = RecordState.NONE;
        this.recordSwapLock = new Object();
        if (z && !WebRtcAudioEffects.isAcousticEchoCancelerSupported()) {
            throw new IllegalArgumentException("HW AEC not supported");
        }
        if (z2 && !WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            throw new IllegalArgumentException("HW NS not supported");
        }
        this.context = context;
        this.executor = scheduledExecutorService;
        this.audioManager = audioManager;
        this.audioSource = i;
        this.audioFormat = i2;
        this.errorCallback = audioRecordErrorCallback;
        this.stateCallback = audioRecordStateCallback;
        this.audioSamplesReadyCallback = samplesReadyCallback;
        this.audioRecordSampleHook = audioRecordSampleHook;
        this.isAcousticEchoCancelerSupported = z;
        this.isNoiseSuppressorSupported = z2;
        this.useSilenceProviderIfMutedOnInit = z3;
        Logging.d(TAG, "ctor" + WebRtcAudioUtils.getThreadInfo());
    }

    @CalledByNative
    public void setNativeAudioRecord(long j) {
        this.nativeAudioRecord = j;
    }

    public void restartAudioRecording(boolean z) {
        synchronized (this.recordSwapLock) {
            try {
                if (this.voiceAudioRecord != null || this.silenceProvider == null) {
                    if (!z) {
                        Logging.d(TAG, "Audio record is initialized already (" + (this.voiceAudioRecord != null) + ") or silence provider was not created (" + (this.silenceProvider == null) + ")");
                        return;
                    }
                }
                Logging.d(TAG, "Try to restart audio recording (force=" + z + "). Target state is " + String.valueOf(this.recordState));
                synchronized (this.recordSwapLock) {
                    RecordState recordState = this.recordState;
                    stopAudioStuff();
                    startAudioStuff(recordState);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @CalledByNative
    boolean isAcousticEchoCancelerSupported() {
        return this.isAcousticEchoCancelerSupported;
    }

    @CalledByNative
    boolean isNoiseSuppressorSupported() {
        return this.isNoiseSuppressorSupported;
    }

    @CalledByNative
    boolean isAudioConfigVerified() {
        return this.audioSourceMatchesRecordingSessionRef.get() != null;
    }

    @CalledByNative
    boolean isAudioSourceMatchingRecordingSession() {
        Boolean bool = this.audioSourceMatchesRecordingSessionRef.get();
        if (bool == null) {
            Logging.w(TAG, "Audio configuration has not yet been verified");
            return false;
        }
        return bool.booleanValue();
    }

    @CalledByNative
    private boolean enableBuiltInAEC(boolean z) {
        Logging.d(TAG, "enableBuiltInAEC(" + z + ")");
        return this.effects.setAEC(z);
    }

    @CalledByNative
    private boolean enableBuiltInNS(boolean z) {
        Logging.d(TAG, "enableBuiltInNS(" + z + ")");
        return this.effects.setNS(z);
    }

    @CalledByNative
    private int initRecording(int i, int i2) {
        this.initSampleRate = i;
        this.initChannels = i2;
        Logging.d(TAG, "initRecording(sampleRate=" + i + ", channels=" + i2 + ")");
        if (this.voiceAudioRecord != null) {
            reportWebRtcAudioRecordInitError("InitRecording called twice without StopRecording.");
            return -1;
        }
        int i3 = i / 100;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(getBytesPerSample(this.audioFormat) * i2 * i3);
        this.byteBuffer = byteBufferAllocateDirect;
        if (!byteBufferAllocateDirect.hasArray()) {
            reportWebRtcAudioRecordInitError("ByteBuffer does not have backing array.");
            return -1;
        }
        Logging.d(TAG, "byteBuffer.capacity: " + this.byteBuffer.capacity());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.nativeAudioRecord, this.byteBuffer);
        this.silenceProvider = new WebRtcSilenceProvider(this.audioFormat, i, i2, i3, this.byteBuffer.capacity(), this.emptyBytes);
        if (this.microphoneMute && this.useSilenceProviderIfMutedOnInit) {
            Logging.d(TAG, "Avoid audio record initialization in muted-on-start mode");
            return i3;
        }
        if (doAudioRecordInit(i, i2)) {
            return -1;
        }
        logMainParameters(this.voiceAudioRecord);
        logMainParametersExtended(this.voiceAudioRecord);
        int iLogRecordingConfigurations = logRecordingConfigurations(this.voiceAudioRecord, false);
        if (iLogRecordingConfigurations != 0) {
            Logging.w(TAG, "Potential microphone conflict. Active sessions: " + iLogRecordingConfigurations);
        }
        if (this.mediaProjection != null && this.deviceAudioRecord == null) {
            initDeviceAudioRecord(this.mediaProjection);
        }
        return i3;
    }

    @TargetApi(29)
    public void initDeviceAudioRecord(MediaProjection mediaProjection) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.initChannels * getBytesPerSample(this.audioFormat) * (this.initSampleRate / 100));
        this.deviceByteBuffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        nativeDeviceCacheDirectBufferAddress(this.nativeAudioRecord, this.deviceByteBuffer);
        int iChannelCountToConfiguration = channelCountToConfiguration(this.initChannels);
        int minBufferSize = AudioRecord.getMinBufferSize(this.initSampleRate, iChannelCountToConfiguration, this.audioFormat);
        if (minBufferSize == -1 || minBufferSize == -2) {
            reportWebRtcAudioRecordInitError("AudioRecord.getMinBufferSize failed: " + minBufferSize);
            return;
        }
        int iMax = Math.max(minBufferSize * 2, this.deviceByteBuffer.capacity());
        try {
            WebRtcAudioRecord$$ExternalSyntheticApiModelOutline4.m();
            AudioPlaybackCaptureConfiguration.Builder builderM = WebRtcAudioRecord$$ExternalSyntheticApiModelOutline3.m(mediaProjection);
            builderM.addMatchingUsage(1);
            builderM.addMatchingUsage(14);
            AudioRecord.Builder builder = new AudioRecord.Builder();
            builder.setAudioPlaybackCaptureConfig(builderM.build());
            builder.setAudioFormat(new AudioFormat.Builder().setChannelMask(iChannelCountToConfiguration).setSampleRate(this.initSampleRate).setEncoding(2).build());
            builder.setBufferSizeInBytes(iMax);
            this.deviceAudioRecord = builder.build();
            this.mediaProjection = mediaProjection;
            if (this.deviceAudioRecord == null || this.deviceAudioRecord.getState() != 1) {
                reportWebRtcAudioRecordInitError("Failed to create a new device AudioRecord instance");
                releaseAudioResources(true);
                return;
            }
            try {
                this.deviceAudioRecord.startRecording();
                if (this.deviceAudioRecord.getRecordingState() != 3) {
                    reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH, "device AudioRecord.startRecording failed - incorrect state :" + this.deviceAudioRecord.getRecordingState());
                }
            } catch (IllegalStateException e) {
                reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION, "device AudioRecord.startRecording failed: " + e.getMessage());
            }
        } catch (Throwable th) {
            reportWebRtcAudioRecordInitError("device AudioRecord ctor error: " + th.getMessage());
            releaseAudioResources(true);
        }
    }

    @TargetApi(29)
    public void stopDeviceAudioRecord() {
        this.mediaProjection = null;
        if (this.deviceAudioRecord == null) {
            return;
        }
        try {
            this.deviceAudioRecord.stop();
        } catch (Throwable unused) {
            Logging.d(TAG, "error stopDeviceAudioRecord");
        }
        releaseAudioResources(true);
    }

    private boolean doAudioRecordInit(int i, int i2) {
        synchronized (this.recordSwapLock) {
            int iChannelCountToConfiguration = channelCountToConfiguration(i2);
            int minBufferSize = AudioRecord.getMinBufferSize(i, iChannelCountToConfiguration, this.audioFormat);
            if (minBufferSize != -1 && minBufferSize != -2) {
                Logging.d(TAG, "AudioRecord.getMinBufferSize: " + minBufferSize);
                int iMax = Math.max(minBufferSize * 2, this.byteBuffer.capacity());
                Logging.d(TAG, "bufferSizeInBytes: " + iMax);
                try {
                    this.voiceAudioRecord = createAudioRecordOnMOrHigher(this.audioSource, i, iChannelCountToConfiguration, this.audioFormat, iMax);
                    this.audioSourceMatchesRecordingSessionRef.set(null);
                    AudioDeviceInfo audioDeviceInfo = this.preferredDevice;
                    if (audioDeviceInfo != null) {
                        setPreferredDevice(audioDeviceInfo);
                    }
                } catch (IllegalArgumentException | UnsupportedOperationException e) {
                    if (this.silenceProvider == null) {
                        Logging.d(TAG, "Silence provider is null");
                        reportWebRtcAudioRecordInitError(e.getMessage());
                        releaseAudioResources(false);
                        return true;
                    }
                    releaseAudioResources(false);
                }
                if (this.voiceAudioRecord == null || this.voiceAudioRecord.getState() != 1) {
                    if (this.silenceProvider == null) {
                        Logging.d(TAG, "Silence provider is null");
                        reportWebRtcAudioRecordInitError("Creation or initialization of audio recorder failed.");
                        releaseAudioResources(false);
                        return true;
                    }
                    releaseAudioResources(false);
                } else {
                    this.effects.enable(this.voiceAudioRecord.getAudioSessionId());
                }
                this.recordState = RecordState.INITED;
                return false;
            }
            reportWebRtcAudioRecordInitError("AudioRecord.getMinBufferSize failed: " + minBufferSize);
            return true;
        }
    }

    @TargetApi(23)
    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        Logging.d(TAG, "setPreferredDevice " + (audioDeviceInfo != null ? Integer.valueOf(audioDeviceInfo.getId()) : null));
        this.preferredDevice = audioDeviceInfo;
        if (this.voiceAudioRecord == null || this.voiceAudioRecord.setPreferredDevice(audioDeviceInfo)) {
            return;
        }
        Logging.e(TAG, "setPreferredDevice failed");
    }

    @CalledByNative
    private boolean startRecording() {
        Logging.d(TAG, "startRecording");
        assertTrue((this.voiceAudioRecord == null && this.silenceProvider == null) ? false : true);
        assertTrue(this.audioThread == null);
        if (doAudioRecordStart()) {
            return false;
        }
        AudioRecordThread audioRecordThread = new AudioRecordThread("AudioRecordJavaThread");
        this.audioThread = audioRecordThread;
        audioRecordThread.start();
        scheduleLogRecordingConfigurationsTask(this.voiceAudioRecord);
        return true;
    }

    private boolean doAudioRecordStart() {
        synchronized (this.recordSwapLock) {
            try {
                if (doAudioRecordStartImpl(this.voiceAudioRecord) && this.silenceProvider == null) {
                    return true;
                }
                this.recordState = RecordState.STARTED;
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean doAudioRecordStartImpl(AudioRecord audioRecord) {
        if (audioRecord == null) {
            return true;
        }
        try {
            audioRecord.startRecording();
            if (audioRecord.getRecordingState() == 3) {
                return false;
            }
            reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH, "AudioRecord.startRecording failed - incorrect state: " + audioRecord.getRecordingState());
            return true;
        } catch (IllegalStateException e) {
            reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION, "AudioRecord.startRecording failed: " + e.getMessage());
            return true;
        }
    }

    @CalledByNative
    private boolean stopRecording() {
        Logging.d(TAG, "stopRecording");
        assertTrue(this.audioThread != null);
        ScheduledFuture<String> scheduledFuture = this.future;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isDone()) {
                this.future.cancel(true);
            }
            this.future = null;
        }
        this.audioThread.stopThread();
        if (!ThreadUtils.joinUninterruptibly(this.audioThread, AUDIO_RECORD_THREAD_JOIN_TIMEOUT_MS)) {
            Logging.e(TAG, "Join of AudioRecordJavaThread timed out");
            WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        }
        this.audioThread = null;
        doAudioRecordRelease();
        return true;
    }

    private void doAudioRecordRelease() {
        synchronized (this.recordSwapLock) {
            this.effects.release();
            releaseAudioResources(false);
            releaseAudioResources(true);
            this.recordState = RecordState.RELEASED;
        }
    }

    public void setOneAnnNoiseSuppressorEnabled(boolean z) {
        if (this.effects.nsEnabled() == z) {
            return;
        }
        synchronized (this.recordSwapLock) {
            RecordState recordState = this.recordState;
            stopAudioStuff();
            enableBuiltInNS(z);
            startAudioStuff(recordState);
        }
    }

    private void stopAudioStuff() {
        int iOrdinal = this.recordState.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                doAudioRecordStop(true);
            } else if (iOrdinal != 3) {
                return;
            }
        }
        doAudioRecordRelease();
    }

    private void startAudioStuff(RecordState recordState) {
        int iOrdinal = recordState.ordinal();
        if (iOrdinal == 1) {
            if (doAudioRecordInit(this.initSampleRate, this.initChannels)) {
                Logging.e(TAG, "init failed");
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            if (doAudioRecordInit(this.initSampleRate, this.initChannels)) {
                Logging.e(TAG, "init failed");
                return;
            } else {
                if (doAudioRecordStart()) {
                    Logging.e(TAG, "start failed");
                    return;
                }
                return;
            }
        }
        if (iOrdinal != 3) {
            return;
        }
        if (doAudioRecordInit(this.initSampleRate, this.initChannels)) {
            Logging.e(TAG, "init failed");
        } else if (doAudioRecordStart()) {
            Logging.e(TAG, "start failed");
        } else {
            doAudioRecordStop(false);
        }
    }

    @TargetApi(23)
    private static AudioRecord createAudioRecordOnMOrHigher(int i, int i2, int i3, int i4, int i5) {
        Logging.d(TAG, "createAudioRecordOnMOrHigher");
        return new AudioRecord.Builder().setAudioSource(i).setAudioFormat(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i2).setChannelMask(i3).build()).setBufferSizeInBytes(i5).build();
    }

    private static AudioRecord createAudioRecordOnLowerThanM(int i, int i2, int i3, int i4, int i5) {
        Logging.d(TAG, "createAudioRecordOnLowerThanM");
        return new AudioRecord(i, i2, i3, i4, i5);
    }

    private void logMainParameters(AudioRecord audioRecord) {
        if (audioRecord == null) {
            return;
        }
        Logging.d(TAG, "AudioRecord: session ID: " + audioRecord.getAudioSessionId() + ", channels: " + audioRecord.getChannelCount() + ", sample rate: " + audioRecord.getSampleRate());
    }

    @TargetApi(23)
    private void logMainParametersExtended(AudioRecord audioRecord) {
        if (audioRecord == null) {
            return;
        }
        Logging.d(TAG, "AudioRecord: buffer size in frames: " + audioRecord.getBufferSizeInFrames());
    }

    @TargetApi(24)
    private int logRecordingConfigurations(AudioRecord audioRecord, boolean z) {
        if (audioRecord == null) {
            return 0;
        }
        List<AudioRecordingConfiguration> activeRecordingConfigurations = this.audioManager.getActiveRecordingConfigurations();
        int size = activeRecordingConfigurations.size();
        Logging.d(TAG, "Number of active recording sessions: " + size);
        if (size > 0) {
            logActiveRecordingConfigs(audioRecord.getAudioSessionId(), activeRecordingConfigurations);
            if (z) {
                this.audioSourceMatchesRecordingSessionRef.set(Boolean.valueOf(verifyAudioConfig(audioRecord.getAudioSource(), audioRecord.getAudioSessionId(), audioRecord.getFormat(), audioRecord.getRoutedDevice(), activeRecordingConfigurations)));
            }
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    public void setMicrophoneMute(boolean z) {
        Logging.w(TAG, "setMicrophoneMute(" + z + ")");
        this.microphoneMute = z;
    }

    public boolean setNoiseSuppressorEnabled(boolean z) {
        if (!WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            Logging.e(TAG, "Noise suppressor is not supported.");
            return false;
        }
        Logging.w(TAG, "SetNoiseSuppressorEnabled(" + z + ")");
        return this.effects.toggleNS(z);
    }

    private void releaseAudioResources(boolean z) {
        Logging.d(TAG, "releaseAudioResources");
        if (z) {
            if (this.deviceAudioRecord != null) {
                this.deviceAudioRecord.release();
                this.deviceAudioRecord = null;
            }
        } else if (this.voiceAudioRecord != null) {
            this.voiceAudioRecord.release();
            this.voiceAudioRecord = null;
        }
        this.audioSourceMatchesRecordingSessionRef.set(null);
    }

    private void reportWebRtcAudioRecordInitError(String str) {
        Logging.e(TAG, "Init recording error: " + str);
        WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        logRecordingConfigurations(this.voiceAudioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordInitError(str);
        }
    }

    private void reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
        Logging.e(TAG, "Start recording error: " + String.valueOf(audioRecordStartErrorCode) + ". " + str);
        WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        logRecordingConfigurations(this.voiceAudioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordStartError(audioRecordStartErrorCode, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioRecordError(String str) {
        Logging.e(TAG, "Run-time recording error: " + str);
        WebRtcAudioUtils.logAudioState(TAG, this.context, this.audioManager);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAudioRecordStateCallback(int i) {
        Logging.d(TAG, "doAudioRecordStateCallback: " + audioStateToString(i));
        JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback = this.stateCallback;
        if (audioRecordStateCallback != null) {
            if (i == 0) {
                audioRecordStateCallback.onWebRtcAudioRecordStart();
            } else if (i == 1) {
                audioRecordStateCallback.onWebRtcAudioRecordStop();
            } else {
                Logging.e(TAG, "Invalid audio state");
            }
        }
    }

    private static int getBytesPerSample(int i) {
        int i2 = 1;
        if (i != 1 && i != 2) {
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    if (i != 13) {
                        throw new IllegalArgumentException("Bad audio format " + i);
                    }
                }
            }
            return i2;
        }
        return 2;
    }

    private void scheduleLogRecordingConfigurationsTask(final AudioRecord audioRecord) {
        if (audioRecord == null) {
            Logging.d(TAG, "scheduleLogRecordingConfigurationsTask: null audio record, ignore");
            return;
        }
        Logging.d(TAG, "scheduleLogRecordingConfigurationsTask");
        Callable callable = new Callable() { // from class: org.webrtc.audio.WebRtcAudioRecord$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$scheduleLogRecordingConfigurationsTask$0(audioRecord);
            }
        };
        ScheduledFuture<String> scheduledFuture = this.future;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.future.cancel(true);
        }
        this.future = this.executor.schedule(callable, 100L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$scheduleLogRecordingConfigurationsTask$0(AudioRecord audioRecord) throws Exception {
        if (this.voiceAudioRecord == audioRecord) {
            logRecordingConfigurations(audioRecord, true);
            return "Scheduled task is done";
        }
        Logging.d(TAG, "audio record has changed");
        return "Scheduled task is done";
    }

    @TargetApi(24)
    private static boolean logActiveRecordingConfigs(int i, List<AudioRecordingConfiguration> list) {
        assertTrue(!list.isEmpty());
        Logging.d(TAG, "AudioRecordingConfigurations: ");
        for (AudioRecordingConfiguration audioRecordingConfiguration : list) {
            StringBuilder sb = new StringBuilder();
            int clientAudioSource = audioRecordingConfiguration.getClientAudioSource();
            sb.append("  client audio source=");
            sb.append(WebRtcAudioUtils.audioSourceToString(clientAudioSource));
            sb.append(", client session id=");
            sb.append(audioRecordingConfiguration.getClientAudioSessionId());
            sb.append(" (");
            sb.append(i);
            sb.append(")");
            sb.append("\n");
            AudioFormat format = audioRecordingConfiguration.getFormat();
            sb.append("  Device AudioFormat: ");
            sb.append("channel count=");
            sb.append(format.getChannelCount());
            sb.append(", channel index mask=");
            sb.append(format.getChannelIndexMask());
            sb.append(", channel mask=");
            sb.append(WebRtcAudioUtils.channelMaskToString(format.getChannelMask()));
            sb.append(", encoding=");
            sb.append(WebRtcAudioUtils.audioEncodingToString(format.getEncoding()));
            sb.append(", sample rate=");
            sb.append(format.getSampleRate());
            sb.append("\n");
            AudioFormat clientFormat = audioRecordingConfiguration.getClientFormat();
            sb.append("  Client AudioFormat: ");
            sb.append("channel count=");
            sb.append(clientFormat.getChannelCount());
            sb.append(", channel index mask=");
            sb.append(clientFormat.getChannelIndexMask());
            sb.append(", channel mask=");
            sb.append(WebRtcAudioUtils.channelMaskToString(clientFormat.getChannelMask()));
            sb.append(", encoding=");
            sb.append(WebRtcAudioUtils.audioEncodingToString(clientFormat.getEncoding()));
            sb.append(", sample rate=");
            sb.append(clientFormat.getSampleRate());
            sb.append("\n");
            AudioDeviceInfo audioDevice = audioRecordingConfiguration.getAudioDevice();
            if (audioDevice != null) {
                assertTrue(audioDevice.isSource());
                sb.append("  AudioDevice: ");
                sb.append("type=");
                sb.append(WebRtcAudioUtils.deviceTypeToString(audioDevice.getType()));
                sb.append(", id=");
                sb.append(audioDevice.getId());
            }
            Logging.d(TAG, sb.toString());
        }
        return true;
    }

    @TargetApi(24)
    private static boolean verifyAudioConfig(int i, int i2, AudioFormat audioFormat, AudioDeviceInfo audioDeviceInfo, List<AudioRecordingConfiguration> list) {
        assertTrue(!list.isEmpty());
        for (AudioRecordingConfiguration audioRecordingConfiguration : list) {
            AudioDeviceInfo audioDevice = audioRecordingConfiguration.getAudioDevice();
            if (audioDevice != null && audioRecordingConfiguration.getClientAudioSource() == i && audioRecordingConfiguration.getClientAudioSessionId() == i2 && audioRecordingConfiguration.getClientFormat().getEncoding() == audioFormat.getEncoding() && audioRecordingConfiguration.getClientFormat().getSampleRate() == audioFormat.getSampleRate() && audioRecordingConfiguration.getClientFormat().getChannelMask() == audioFormat.getChannelMask() && audioRecordingConfiguration.getClientFormat().getChannelIndexMask() == audioFormat.getChannelIndexMask() && audioRecordingConfiguration.getFormat().getEncoding() != 0 && audioRecordingConfiguration.getFormat().getSampleRate() > 0 && (audioRecordingConfiguration.getFormat().getChannelMask() != 0 || audioRecordingConfiguration.getFormat().getChannelIndexMask() != 0)) {
                if (checkDeviceMatch(audioDevice, audioDeviceInfo)) {
                    Logging.d(TAG, "verifyAudioConfig: PASS");
                    return true;
                }
            }
        }
        Logging.e(TAG, "verifyAudioConfig: FAILED");
        return false;
    }

    @TargetApi(24)
    private static boolean checkDeviceMatch(AudioDeviceInfo audioDeviceInfo, AudioDeviceInfo audioDeviceInfo2) {
        return audioDeviceInfo.getId() == audioDeviceInfo2.getId() && audioDeviceInfo.getType() == audioDeviceInfo2.getType();
    }

    private static String audioStateToString(int i) {
        if (i == 0) {
            return "START";
        }
        if (i == 1) {
            return "STOP";
        }
        return "INVALID";
    }

    static ScheduledExecutorService newDefaultScheduler() {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        return Executors.newScheduledThreadPool(0, new ThreadFactory() { // from class: org.webrtc.audio.WebRtcAudioRecord.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName(String.format("WebRtcAudioRecordScheduler-%s-%s", Integer.valueOf(WebRtcAudioRecord.nextSchedulerId.getAndIncrement()), Integer.valueOf(atomicInteger.getAndIncrement())));
                return threadNewThread;
            }
        });
    }
}
