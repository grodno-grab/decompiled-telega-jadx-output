package ru.ok.android.webrtc.protocol.screenshare.recv;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okcalls.j1;
import okcalls.k1;
import org.webrtc.EncodedImage;
import org.webrtc.JniCommon;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.screenshare.Codec;
import ru.ok.android.webrtc.protocol.screenshare.DataChannelUtils;
import ru.ok.android.webrtc.protocol.screenshare.recv.stat.FreezeStatEstimator;
import ru.ok.android.webrtc.utils.TimedEvent;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final long E;
    public static final String[] F;
    public static final long G;
    public final AtomicInteger A;
    public final FreezeStatEstimator B;
    public boolean C;
    public volatile boolean D;
    public final RTCLog a;
    public final DecoderWrapper$DecodedFrameCallback b;
    public final byte[] c = new byte[8192];
    public final HandlerThread d;
    public final Handler e;
    public b f;
    public k1 g;
    public Codec h;
    public final long i;
    public long j;
    public Integer k;
    public Integer l;
    public final AtomicInteger m;
    public final AtomicInteger n;
    public final AtomicInteger o;
    public final AtomicInteger p;
    public final AtomicInteger q;
    public final AtomicInteger r;
    public final AtomicInteger s;
    public final AtomicInteger t;
    public final AtomicInteger u;
    public final TimedEvent v;
    public final TimedEvent w;
    public final TimedEvent x;
    public final TimedEvent y;
    public final AtomicInteger z;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        E = timeUnit.toNanos(1L) / 10;
        F = new String[]{"OMX.google.", "OMX.SEC.", "c2.android"};
        G = timeUnit.toMillis(3L);
    }

    public c(RTCLog rTCLog, Future future, TimeProvider timeProvider, DecoderWrapper$DecodedFrameCallback decoderWrapper$DecodedFrameCallback) {
        HandlerThread handlerThread = new HandlerThread("DecoderWrapperControl");
        this.d = handlerThread;
        this.f = null;
        this.i = -1L;
        this.j = 0L;
        this.m = new AtomicInteger(0);
        this.n = new AtomicInteger(0);
        this.o = new AtomicInteger(0);
        this.p = new AtomicInteger(0);
        this.q = new AtomicInteger(0);
        this.r = new AtomicInteger(0);
        this.s = new AtomicInteger(0);
        this.t = new AtomicInteger(0);
        this.u = new AtomicInteger(0);
        this.v = new TimedEvent(0.3d);
        this.w = new TimedEvent(0.3d);
        this.x = new TimedEvent(0.3d);
        this.y = new TimedEvent(0.3d);
        this.z = new AtomicInteger(0);
        this.A = new AtomicInteger(0);
        this.C = false;
        this.a = rTCLog;
        this.b = decoderWrapper$DecodedFrameCallback;
        handlerThread.start();
        this.e = new Handler(handlerThread.getLooper());
        this.B = new FreezeStatEstimator(timeProvider, 1000L);
    }

    public static /* synthetic */ void c() {
    }

    public final void a(j1 j1Var) {
        k1 k1Var;
        this.m.incrementAndGet();
        this.v.fire();
        int i = j1Var.b;
        long j = i;
        long j2 = this.i;
        if (j != 1 + j2 && j2 != -1 && i != 0) {
            this.a.log("DecoderWrapper", "dropping " + j1Var.b + " due to seq (" + this.i + ")");
            this.o.incrementAndGet();
            return;
        }
        if (j1Var.isStart()) {
            this.B.onFrameStart();
            if (this.f != null) {
                this.a.log("DecoderWrapper", "received start @ seq " + j1Var.b + " queue: " + this.f.d);
                this.o.incrementAndGet();
            }
            this.n.incrementAndGet();
            f();
            this.f = new b(this, j1Var);
        } else {
            b bVar = this.f;
            if (bVar != null) {
                j1Var.isStart();
                j1Var.isEnd();
                j1Var.isEos();
                bVar.c |= j1Var.isKeyFrame();
                while (true) {
                    int iMin = Math.min(j1Var.e.remaining(), bVar.e.c.length);
                    if (iMin == 0) {
                        break;
                    }
                    j1Var.e.get(bVar.e.c, 0, iMin);
                    bVar.b.write(bVar.e.c, 0, iMin);
                }
                bVar.d++;
            }
        }
        if (j1Var.isEnd()) {
            this.p.incrementAndGet();
            this.w.fire();
            a();
            f();
        }
        if (!j1Var.isEos() || (k1Var = this.g) == null) {
            return;
        }
        k1Var.release();
        this.g = null;
        this.h = null;
    }

    public final void b(final j1 j1Var) {
        this.e.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.screenshare.recv.c$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(j1Var);
            }
        });
    }

    public final void d() {
        k1 k1Var = this.g;
        if (k1Var != null) {
            k1Var.release();
            this.g = null;
            this.h = null;
        }
        f();
    }

    public final void e() {
        if (this.D) {
            return;
        }
        this.D = true;
        DataChannelUtils.releaseHandlerThread(this.d, this.e, new Runnable() { // from class: ru.ok.android.webrtc.protocol.screenshare.recv.c$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        });
    }

    public final void f() {
        b bVar = this.f;
        if (bVar != null) {
            try {
                bVar.b.close();
            } catch (IOException unused) {
            }
        }
        this.f = null;
    }

    public final ScreenshareRecvStat b() {
        k1 k1Var = this.g;
        long j = this.m.get();
        long j2 = this.n.get();
        long j3 = this.o.get();
        long j4 = this.p.get();
        long j5 = this.q.get();
        long j6 = this.r.get();
        long j7 = this.s.get();
        long j8 = this.t.get();
        long j9 = this.u.get();
        long j10 = this.z.get();
        long j11 = this.A.get();
        TimedEvent timedEvent = this.v;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return new ScreenshareRecvStat(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, timedEvent.rate(timeUnit), this.w.rate(timeUnit), this.x.rate(timeUnit), this.y.rate(timeUnit), k1Var == null ? null : k1Var.codec(), k1Var != null ? k1Var.implName() : null, k1Var == null ? 0 : k1Var.frameWidth(), k1Var == null ? 0 : k1Var.frameHeight(), this.B.getFreezeStat());
    }

    public final void a() {
        String str;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo[] mediaCodecInfoArr;
        int i;
        k1 k1Var;
        b bVar = this.f;
        if (bVar == null) {
            this.a.log("DecoderWrapper", "unexpected: trying to deliver 0 packets as frame");
            return;
        }
        Codec codec = bVar.a;
        int i2 = 0;
        if (codec != this.h || (k1Var = this.g) == null || k1Var.isReleased()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.j;
            if (j == 0 || jElapsedRealtime - j >= G) {
                this.j = jElapsedRealtime;
                if (a.a[codec.ordinal()] != 1) {
                    str = "video/x-vnd.on2.vp8";
                } else {
                    str = "video/x-vnd.on2.vp9";
                }
                MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                int length = codecInfos.length;
                int i3 = 0;
                MediaCodecInfo mediaCodecInfo = null;
                MediaCodecInfo mediaCodecInfo2 = null;
                while (i3 < length) {
                    MediaCodecInfo mediaCodecInfo3 = codecInfos[i3];
                    if (!mediaCodecInfo3.isEncoder()) {
                        String[] supportedTypes = mediaCodecInfo3.getSupportedTypes();
                        int length2 = supportedTypes.length;
                        int i4 = i2;
                        while (i4 < length2) {
                            if (supportedTypes[i4].equalsIgnoreCase(str)) {
                                String name = mediaCodecInfo3.getName();
                                String[] strArr = F;
                                int length3 = strArr.length;
                                mediaCodecInfoArr = codecInfos;
                                int i5 = 0;
                                while (true) {
                                    if (i5 < length3) {
                                        i = length;
                                        if (name.startsWith(strArr[i5])) {
                                            break;
                                        }
                                        i5++;
                                        length = i;
                                    } else {
                                        i = length;
                                        if (mediaCodecInfo == null) {
                                            mediaCodecInfo = mediaCodecInfo3;
                                        }
                                    }
                                }
                                if (mediaCodecInfo2 == null) {
                                    mediaCodecInfo2 = mediaCodecInfo3;
                                }
                            } else {
                                mediaCodecInfoArr = codecInfos;
                                i = length;
                            }
                            i4++;
                            codecInfos = mediaCodecInfoArr;
                            length = i;
                        }
                    }
                    i3++;
                    codecInfos = codecInfos;
                    length = length;
                    i2 = 0;
                }
                if (mediaCodecInfo == null) {
                    mediaCodecInfo = mediaCodecInfo2;
                }
                if (mediaCodecInfo != null) {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                    if (capabilitiesForType != null && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null) {
                        this.a.log("DecoderWrapper", "selecting " + mediaCodecInfo.getName());
                        Integer num = (Integer) videoCapabilities.getSupportedWidths().getUpper();
                        int i6 = (Integer) videoCapabilities.getSupportedHeightsFor(num.intValue()).getUpper();
                        if (i6 == null) {
                            i6 = 240;
                        }
                        this.k = num;
                        this.l = i6;
                        this.a.log("DecoderWrapper", "supports up to " + num + "x" + i6);
                    }
                    k1 k1Var2 = this.g;
                    if (k1Var2 != null) {
                        k1Var2.release();
                        this.g = null;
                        this.h = null;
                    }
                    this.h = codec;
                    this.g = new DecoderWrapper$VpxDecoder(this, codec, this.b, this.a);
                }
            }
        }
        if (this.g == null) {
            return;
        }
        if (this.A.get() > 4000000) {
            this.g.handleFrameDropStarted();
            this.s.incrementAndGet();
            this.C = true;
            return;
        }
        b bVar2 = this.f;
        boolean z = bVar2.c;
        if (this.C && !z) {
            this.s.incrementAndGet();
            return;
        }
        this.C = false;
        byte[] byteArray = bVar2.b.toByteArray();
        ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(byteArray.length);
        byteBufferNativeAllocateByteBuffer.limit(byteArray.length);
        byteBufferNativeAllocateByteBuffer.put(byteArray);
        byteBufferNativeAllocateByteBuffer.rewind();
        this.z.incrementAndGet();
        this.A.addAndGet(byteBufferNativeAllocateByteBuffer.capacity());
        EncodedImage encodedImageCreateEncodedImage = EncodedImage.builder().setBuffer(byteBufferNativeAllocateByteBuffer, new Runnable() { // from class: ru.ok.android.webrtc.protocol.screenshare.recv.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                c.c();
            }
        }).setCaptureTimeNs(SystemClock.elapsedRealtimeNanos()).setEncodedWidth(this.k.intValue()).setEncodedHeight(this.l.intValue()).setFrameType(z ? EncodedImage.FrameType.VideoFrameKey : EncodedImage.FrameType.VideoFrameDelta).createEncodedImage();
        k1 k1Var3 = this.g;
        if (k1Var3 != null) {
            k1Var3.submitFrame(encodedImageCreateEncodedImage);
            if (encodedImageCreateEncodedImage.frameType == EncodedImage.FrameType.VideoFrameKey) {
                this.q.incrementAndGet();
            }
            if (encodedImageCreateEncodedImage.frameType == EncodedImage.FrameType.VideoFrameDelta) {
                this.r.incrementAndGet();
                return;
            }
            return;
        }
        this.z.decrementAndGet();
        byteBufferNativeAllocateByteBuffer.rewind();
        this.A.addAndGet(-byteBufferNativeAllocateByteBuffer.capacity());
        JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
        this.s.incrementAndGet();
    }
}
