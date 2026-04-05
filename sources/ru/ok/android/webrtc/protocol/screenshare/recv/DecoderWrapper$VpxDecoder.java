package ru.ok.android.webrtc.protocol.screenshare.recv;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import okcalls.k1;
import org.webrtc.EncodedImage;
import org.webrtc.JniCommon;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VpxDecoderWrapper;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.screenshare.Codec;
import ru.ok.android.webrtc.protocol.screenshare.DataChannelUtils;

/* JADX INFO: loaded from: classes5.dex */
class DecoderWrapper$VpxDecoder implements k1, VideoSink, VpxDecoderWrapper.ErrorCallback {
    public final DecoderWrapper$DecodedFrameCallback b;
    public final RTCLog c;
    public final HandlerThread d;
    public final Handler e;
    public final Codec f;
    public final /* synthetic */ c o;
    public volatile boolean g = false;
    public volatile boolean h = false;
    public volatile boolean i = true;
    public final AtomicInteger j = new AtomicInteger(0);
    public final AtomicInteger k = new AtomicInteger(0);
    public final AtomicInteger l = new AtomicInteger(-1);
    public final AtomicInteger m = new AtomicInteger(-1);
    public final AtomicInteger n = new AtomicInteger(-1);
    public final VpxDecoderWrapper a = new VpxDecoderWrapper();

    public DecoderWrapper$VpxDecoder(c cVar, final Codec codec, DecoderWrapper$DecodedFrameCallback decoderWrapper$DecodedFrameCallback, RTCLog rTCLog) {
        this.o = cVar;
        this.b = decoderWrapper$DecodedFrameCallback;
        this.c = rTCLog;
        HandlerThread handlerThread = new HandlerThread("DecoderWrapperVpxQueue");
        this.d = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.e = handler;
        this.f = codec;
        handler.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.screenshare.recv.DecoderWrapper$VpxDecoder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(codec);
            }
        });
    }

    public final /* synthetic */ void a(Codec codec) {
        this.a.init(VpxDecoderWrapper.DecoderKind.values()[codec.ordinal()]);
        this.a.setFrameHandler(this);
        this.a.setErrorCallback(this);
        this.a.setDesiredFps(10);
    }

    @Override // okcalls.k1
    public String codec() {
        return this.f.name();
    }

    @Override // okcalls.k1
    public int frameHeight() {
        return this.n.get();
    }

    @Override // okcalls.k1
    public int frameWidth() {
        return this.m.get();
    }

    @Override // okcalls.k1
    public void handleFrameDropStarted() {
        this.i = true;
        this.l.set(this.k.get());
    }

    @Override // okcalls.k1
    public String implName() {
        return "libvpx";
    }

    @Override // okcalls.k1
    public boolean isReleased() {
        return this.h;
    }

    @Override // org.webrtc.VpxDecoderWrapper.ErrorCallback
    public void onDecodeError(int i) {
        this.c.log("DecoderWrapper", "onDecodeError vpx_error_code:" + i + " System.identityHashCode: " + System.identityHashCode(this));
        this.o.y.fire();
        this.o.u.incrementAndGet();
        handleFrameDropStarted();
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        if (this.g) {
            return;
        }
        this.o.t.incrementAndGet();
        this.o.x.fire();
        if (SystemClock.elapsedRealtimeNanos() > c.E) {
            this.b.deliver(videoFrame);
        }
        this.m.set(videoFrame.getRotatedWidth());
        this.n.set(videoFrame.getRotatedHeight());
    }

    @Override // okcalls.k1
    public void release() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.c.log("DecoderWrapper", "releasing decoder " + System.identityHashCode(this));
        HandlerThread handlerThread = this.d;
        Handler handler = this.o.e;
        final VpxDecoderWrapper vpxDecoderWrapper = this.a;
        Objects.requireNonNull(vpxDecoderWrapper);
        DataChannelUtils.releaseHandlerThread(handlerThread, handler, new Runnable() { // from class: ru.ok.android.webrtc.protocol.screenshare.recv.DecoderWrapper$VpxDecoder$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                vpxDecoderWrapper.close();
            }
        });
        this.h = true;
    }

    @Override // okcalls.k1
    public void submitFrame(final EncodedImage encodedImage) {
        boolean z = encodedImage.frameType == EncodedImage.FrameType.VideoFrameKey;
        if (this.i && !z) {
            this.o.s.incrementAndGet();
            c cVar = this.o;
            ByteBuffer byteBuffer = encodedImage.buffer;
            cVar.z.decrementAndGet();
            byteBuffer.rewind();
            cVar.A.addAndGet(-byteBuffer.capacity());
            JniCommon.nativeFreeByteBuffer(byteBuffer);
            return;
        }
        int i = this.j.get();
        if (i <= 30 && (i <= 25 || z)) {
            this.i = false;
            if (z) {
                this.k.incrementAndGet();
            }
            final int i2 = this.k.get();
            this.j.incrementAndGet();
            this.e.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.screenshare.recv.DecoderWrapper$VpxDecoder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(encodedImage, i2);
                }
            });
            return;
        }
        this.o.s.incrementAndGet();
        c cVar2 = this.o;
        ByteBuffer byteBuffer2 = encodedImage.buffer;
        cVar2.z.decrementAndGet();
        byteBuffer2.rewind();
        cVar2.A.addAndGet(-byteBuffer2.capacity());
        JniCommon.nativeFreeByteBuffer(byteBuffer2);
        handleFrameDropStarted();
    }

    public final void a(EncodedImage encodedImage, int i) {
        this.j.decrementAndGet();
        ByteBuffer byteBuffer = encodedImage.buffer;
        if (i > this.l.get()) {
            this.a.decode(byteBuffer);
        }
        c cVar = this.o;
        cVar.z.decrementAndGet();
        byteBuffer.rewind();
        cVar.A.addAndGet(-byteBuffer.capacity());
        JniCommon.nativeFreeByteBuffer(byteBuffer);
    }
}
