package ru.ok.android.webrtc.animoji.render;

import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import okcalls.b;
import okcalls.c;
import okcalls.d;
import org.webrtc.EglBase;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.animoji.recv.AnimojiRecvDataPackage;
import ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle;
import ru.ok.android.webrtc.animoji.util.AnimojiDataPackagePayload;
import ru.ok.android.webrtc.animoji.util.ParticipantResolver;
import ru.ok.android.webrtc.layout.CallDisplayLayoutItem;
import ru.ok.android.webrtc.layout.VideoDisplayLayout;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.utils.ColorUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiRenderDispatch {
    public final AnimojiCore a;
    public final ParticipantResolver b;
    public final AnimojiDataSupplierInterface c;
    public final AnimojiStatHandle d;
    public final Function1 e;
    public final HandlerThread f;
    public final Handler g;
    public final HandlerThread h;
    public final Handler i;
    public final HashMap j;
    public final ConcurrentHashMap k;
    public HashMap l;
    public final HashMap m;
    public final LinkedHashSet n;
    public final Point o;
    public final RTCLog p;
    public final CallOpenGLRenderer q;
    public volatile boolean r;

    public AnimojiRenderDispatch(AnimojiCore animojiCore, ParticipantResolver resolver, AnimojiDataSupplierInterface dataSupplier, EglBase rootEglBase, AnimojiStatHandle statHandle, Function1 participantRenderFilter) {
        Intrinsics.checkNotNullParameter(animojiCore, "animojiCore");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(dataSupplier, "dataSupplier");
        Intrinsics.checkNotNullParameter(rootEglBase, "rootEglBase");
        Intrinsics.checkNotNullParameter(statHandle, "statHandle");
        Intrinsics.checkNotNullParameter(participantRenderFilter, "participantRenderFilter");
        this.a = animojiCore;
        this.b = resolver;
        this.c = dataSupplier;
        this.d = statHandle;
        this.e = participantRenderFilter;
        HandlerThread handlerThread = new HandlerThread("AniRDControl");
        this.f = handlerThread;
        HandlerThread handlerThread2 = new HandlerThread("AniRDOutput");
        this.h = handlerThread2;
        this.j = new HashMap();
        this.k = new ConcurrentHashMap();
        this.m = new HashMap();
        this.n = new LinkedHashSet();
        this.o = new Point();
        RTCLog logger$webrtc_android_sdk_release = animojiCore.getLogger$webrtc_android_sdk_release();
        this.p = logger$webrtc_android_sdk_release;
        EglBase.Context eglBaseContext = rootEglBase.getEglBaseContext();
        Intrinsics.checkNotNullExpressionValue(eglBaseContext, "getEglBaseContext(...)");
        int[] CONFIG_PLAIN = EglBase.CONFIG_PLAIN;
        Intrinsics.checkNotNullExpressionValue(CONFIG_PLAIN, "CONFIG_PLAIN");
        this.q = new CallOpenGLRenderer(logger$webrtc_android_sdk_release, eglBaseContext, CONFIG_PLAIN, "CallOpenGLAnimoji");
        handlerThread.start();
        this.g = new Handler(handlerThread.getLooper());
        handlerThread2.start();
        this.i = new Handler(handlerThread2.getLooper());
    }

    public final void applyDisplayLayouts(List layouts) {
        Intrinsics.checkNotNullParameter(layouts, "layouts");
        final Point point = new Point();
        final HashMap map = new HashMap();
        for (CallDisplayLayoutItem callDisplayLayoutItem : SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(layouts), new b(this)), new c(point))) {
            CallParticipant.ParticipantId participantId = callDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId();
            CallDisplayLayoutItem callDisplayLayoutItem2 = (CallDisplayLayoutItem) map.get(callDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId());
            if (callDisplayLayoutItem2 != null) {
                VideoDisplayLayout layout = callDisplayLayoutItem2.getLayout();
                Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
                VideoDisplayLayout layout2 = callDisplayLayoutItem.getLayout();
                Intrinsics.checkNotNullExpressionValue(layout2, "getLayout(...)");
                if (layout.getHeight() * layout.getWidth() > layout2.getHeight() * layout2.getWidth()) {
                    callDisplayLayoutItem = callDisplayLayoutItem2;
                }
            }
            map.put(participantId, callDisplayLayoutItem);
        }
        StringBuilder sb = new StringBuilder("layouts: {");
        for (Map.Entry entry : map.entrySet()) {
            sb.append(((CallParticipant.ParticipantId) entry.getKey()).id);
            sb.append(" -> ");
            sb.append(((CallDisplayLayoutItem) entry.getValue()).getLayout().getWidth());
            sb.append('x');
            sb.append(((CallDisplayLayoutItem) entry.getValue()).getLayout().getHeight());
            sb.append(" , ");
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.p.log("AniRenderDispatch", string);
        this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderDispatch.a(this.f$0, map, point);
            }
        });
    }

    public final void b(CallParticipant.ParticipantId participantId) {
        if (this.r) {
            return;
        }
        this.p.log("AniRenderDispatch", "Renderer for " + participantId + " can not be created right now, postpone creation for a while");
        this.n.add(participantId);
    }

    public final AnimojiRenderWrapper c(CallParticipant.ParticipantId participantId) {
        AnimojiRenderWrapper animojiRenderWrapper = (AnimojiRenderWrapper) this.j.get(participantId);
        if (animojiRenderWrapper != null) {
            return animojiRenderWrapper;
        }
        boolean z = false;
        if (this.c.enabled()) {
            HashMap map = this.l;
            if ((map != null ? map.containsKey(participantId) : false) && this.c.requestResolveParticipantIdFromInternal(participantId)) {
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        this.p.log("AniRenderDispatch", "creating renderer for: " + participantId);
        AnimojiRenderWrapperImpl animojiRenderWrapperImplA = a(participantId);
        if (animojiRenderWrapperImplA == null) {
            return null;
        }
        this.j.put(participantId, animojiRenderWrapperImplA);
        this.p.log("AniRenderDispatch", "created renderer for: " + participantId);
        animojiRenderWrapperImplA.startDrawing();
        return animojiRenderWrapperImplA;
    }

    public final void d(CallParticipant.ParticipantId participantId) {
        if (this.r) {
            return;
        }
        this.p.log("AniRenderDispatch", "Postponed renderer for " + participantId + " is no longer needed, remove it from waiting list");
        this.n.remove(participantId);
    }

    public final void dispatchLocalBgColor$webrtc_android_sdk_release(final int i, final CallParticipant.ParticipantId localParticipant) {
        Intrinsics.checkNotNullParameter(localParticipant, "localParticipant");
        this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderDispatch.a(this.f$0, localParticipant, i);
            }
        });
    }

    public final void dispatchLocalLandmarks$webrtc_android_sdk_release(final float[] landmarks, final CallParticipant.ParticipantId localParticipant) {
        Intrinsics.checkNotNullParameter(landmarks, "landmarks");
        Intrinsics.checkNotNullParameter(localParticipant, "localParticipant");
        this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderDispatch.a(this.f$0, localParticipant, landmarks);
            }
        });
    }

    public final void handleAnimojiChanged(final CallParticipant.ParticipantId participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderDispatch.a(this.f$0, participant);
            }
        });
    }

    public final void onPackage(final AnimojiRecvDataPackage pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (this.r) {
            return;
        }
        this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderDispatch.a(this.f$0, pkg);
            }
        });
    }

    public final void onParticipantAnimojiStateChanged(CallParticipant participant, final boolean z) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        final CallParticipant.ParticipantId participantId = participant.getParticipantId();
        if (participantId == null) {
            return;
        }
        this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderDispatch.a(z, this, participantId);
            }
        });
    }

    public final void release() {
        if (this.r) {
            return;
        }
        this.r = true;
        this.g.removeCallbacksAndMessages(null);
        this.g.postAtFrontOfQueue(new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderDispatch.a(this.f$0);
            }
        });
        this.q.release();
        this.f.quitSafely();
        this.k.clear();
        this.h.quitSafely();
        this.c.release();
    }

    public final void setVideoSinks(CallParticipant.ParticipantId key, List renderers) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(renderers, "renderers");
        ConcurrentHashMap concurrentHashMap = this.k;
        Object copyOnWriteArraySet = concurrentHashMap.get(key);
        if (copyOnWriteArraySet == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(key, (copyOnWriteArraySet = new CopyOnWriteArraySet()))) != null) {
            copyOnWriteArraySet = objPutIfAbsent;
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) copyOnWriteArraySet;
        copyOnWriteArraySet2.clear();
        copyOnWriteArraySet2.addAll(renderers);
    }

    public static final void a(AnimojiRenderDispatch this$0, AnimojiRecvDataPackage pkg) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(pkg, "$pkg");
        this$0.a(pkg);
    }

    public final void a(Integer num, CallParticipant.ParticipantId participantId, int i) {
        AnimojiRenderWrapper animojiRenderWrapperC = participantId != null ? c(participantId) : null;
        if (animojiRenderWrapperC == null) {
            this.p.log("AniRenderDispatch", "renderer is not ready to process background color (" + ColorUtils.INSTANCE.colorToHex(i) + ") for ssrc:participant (" + num + StringUtils.PROCESS_POSTFIX_DELIMITER + participantId + ")");
            this.m.put(num, Integer.valueOf(i));
            return;
        }
        this.m.remove(num);
        animojiRenderWrapperC.onBgColor(i);
        this.d.onDispatchBgColor(participantId);
    }

    public final void a(Integer num, CallParticipant.ParticipantId participantId, float[] fArr) {
        Integer num2;
        AnimojiRenderWrapper animojiRenderWrapperC = participantId != null ? c(participantId) : null;
        if (animojiRenderWrapperC != null) {
            if (!this.m.isEmpty() && (num2 = (Integer) this.m.get(num)) != null) {
                RTCLog rTCLog = this.p;
                ColorUtils colorUtils = ColorUtils.INSTANCE;
                Intrinsics.checkNotNull(num2);
                rTCLog.log("AniRenderDispatch", "renderer processes pending background color (" + colorUtils.colorToHex(num2.intValue()) + ") for ssrc:participant (" + num + StringUtils.PROCESS_POSTFIX_DELIMITER + participantId + ")");
                this.m.remove(num);
                animojiRenderWrapperC.onBgColor(num2.intValue());
                this.d.onDispatchBgColor(participantId);
            }
            animojiRenderWrapperC.onLandmarks(fArr);
            this.d.onDispatchLandmarks(participantId);
        }
    }

    public final void a(AnimojiRecvDataPackage animojiRecvDataPackage) {
        CallParticipant.ParticipantId participantIdResolve = this.b.resolve(animojiRecvDataPackage.getSsrc());
        if (participantIdResolve == null) {
            this.a.getLogger$webrtc_android_sdk_release().log("AniRenderDispatch", "unknown ssrc: " + animojiRecvDataPackage.getSsrc());
        }
        AnimojiDataPackagePayload payload = animojiRecvDataPackage.getPayload();
        if (payload instanceof AnimojiDataPackagePayload.AnimojiData) {
            a(Integer.valueOf(animojiRecvDataPackage.getSsrc()), participantIdResolve, ((AnimojiDataPackagePayload.AnimojiData) animojiRecvDataPackage.getPayload()).getData());
            return;
        }
        if (payload instanceof AnimojiDataPackagePayload.BgColor) {
            a(Integer.valueOf(animojiRecvDataPackage.getSsrc()), participantIdResolve, ((AnimojiDataPackagePayload.BgColor) animojiRecvDataPackage.getPayload()).getColor());
            return;
        }
        if ((payload instanceof AnimojiDataPackagePayload.EOS) || !(payload instanceof AnimojiDataPackagePayload.Unknown)) {
            return;
        }
        Throwable th = new Throwable("Unknown animoji message type");
        RTCLog rTCLog = this.p;
        String message = th.getMessage();
        if (message == null) {
            message = "animoji error";
        }
        rTCLog.reportException("AniRenderDispatch", message, th);
    }

    public static final void a(AnimojiRenderDispatch this$0, CallParticipant.ParticipantId localParticipant, float[] landmarks) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(localParticipant, "$localParticipant");
        Intrinsics.checkNotNullParameter(landmarks, "$landmarks");
        this$0.a((Integer) null, localParticipant, landmarks);
    }

    public static final void a(AnimojiRenderDispatch this$0, CallParticipant.ParticipantId localParticipant, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(localParticipant, "$localParticipant");
        this$0.a((Integer) null, localParticipant, i);
    }

    public final AnimojiRenderWrapperImpl a(CallParticipant.ParticipantId participantId) {
        CallDisplayLayoutItem callDisplayLayoutItem;
        AnimojiRenderWrapper.AntiAlias antiAlias;
        String resourcePackPath = this.c.getResourcePackPath();
        try {
            this.c.getSvg(participantId);
            this.n.remove(participantId);
            AnimojiRenderWrapperImpl animojiRenderWrapperImpl = new AnimojiRenderWrapperImpl(this, participantId, this.p, this.q, new d(this.c), resourcePackPath, null, this.d);
            HashMap map = this.l;
            if (map != null && (callDisplayLayoutItem = (CallDisplayLayoutItem) map.get(participantId)) != null) {
                int width = callDisplayLayoutItem.getLayout().getWidth();
                int height = callDisplayLayoutItem.getLayout().getHeight();
                int width2 = callDisplayLayoutItem.getLayout().getWidth();
                int height2 = callDisplayLayoutItem.getLayout().getHeight();
                Point point = this.o;
                if (width2 >= point.x && height2 >= point.y) {
                    antiAlias = AnimojiRenderWrapper.AntiAlias.PRIMARY;
                } else {
                    antiAlias = AnimojiRenderWrapper.AntiAlias.LIGHT;
                }
                animojiRenderWrapperImpl.onSetFrameSize(width, height, antiAlias);
            }
            return animojiRenderWrapperImpl;
        } catch (Exception e) {
            this.p.log("AniRenderDispatch", "failed to create wrapper for " + participantId + ": " + e);
            return null;
        }
    }

    public static final void a(boolean z, AnimojiRenderDispatch this$0, CallParticipant.ParticipantId key) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        if (z) {
            if (this$0.c(key) == null) {
                this$0.b(key);
            }
        } else {
            this$0.d(key);
            AnimojiRenderWrapper animojiRenderWrapper = (AnimojiRenderWrapper) this$0.j.get(key);
            if (animojiRenderWrapper != null) {
                animojiRenderWrapper.stopDrawing();
            }
        }
    }

    public static final void a(AnimojiRenderDispatch this$0, HashMap latestLayoutMap, Point newMaxSize) {
        AnimojiRenderWrapper.AntiAlias antiAlias;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(latestLayoutMap, "$latestLayoutMap");
        Intrinsics.checkNotNullParameter(newMaxSize, "$newMaxSize");
        this$0.l = latestLayoutMap;
        Point point = this$0.o;
        point.x = newMaxSize.x;
        point.y = newMaxSize.y;
        Iterator it = this$0.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            CallDisplayLayoutItem callDisplayLayoutItem = (CallDisplayLayoutItem) latestLayoutMap.get(entry.getKey());
            AnimojiRenderWrapper animojiRenderWrapper = (AnimojiRenderWrapper) entry.getValue();
            if (callDisplayLayoutItem == null) {
                animojiRenderWrapper.release();
                it.remove();
            } else {
                int width = callDisplayLayoutItem.getLayout().getWidth();
                int height = callDisplayLayoutItem.getLayout().getHeight();
                Point point2 = this$0.o;
                if (width >= point2.x && height >= point2.y) {
                    antiAlias = AnimojiRenderWrapper.AntiAlias.PRIMARY;
                } else {
                    antiAlias = AnimojiRenderWrapper.AntiAlias.LIGHT;
                }
                animojiRenderWrapper.onSetFrameSize(callDisplayLayoutItem.getLayout().getWidth(), callDisplayLayoutItem.getLayout().getHeight(), antiAlias);
            }
        }
        this$0.a();
    }

    public static final void a(AnimojiRenderDispatch this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.n.clear();
        Iterator it = this$0.j.entrySet().iterator();
        while (it.hasNext()) {
            ((AnimojiRenderWrapper) ((Map.Entry) it.next()).getValue()).release();
        }
        this$0.j.clear();
        this$0.k.clear();
    }

    public static final void a(AnimojiRenderDispatch this$0, CallParticipant.ParticipantId participant) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(participant, "$participant");
        AnimojiRenderWrapper animojiRenderWrapper = (AnimojiRenderWrapper) this$0.j.get(participant);
        if (animojiRenderWrapper != null) {
            animojiRenderWrapper.notifyAnimojiChanged();
        }
    }

    public final void a() {
        if (this.r || this.n.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.n);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) obj;
            Intrinsics.checkNotNull(participantId);
            if (c(participantId) == null) {
                this.p.log("AniRenderDispatch", "Postponed renderer for " + participantId + " still can not be created");
            }
        }
    }
}
