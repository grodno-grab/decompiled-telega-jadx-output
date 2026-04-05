package ru.ok.android.webrtc.animoji.stats;

import android.util.Size;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import okcalls.l;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiStatCollector implements AnimojiStatHandle {
    public final AtomicInteger a = new AtomicInteger(0);
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicInteger c = new AtomicInteger(0);
    public final AtomicInteger d = new AtomicInteger(0);
    public final AtomicInteger e = new AtomicInteger(0);
    public final AtomicInteger f = new AtomicInteger(0);
    public volatile Boolean g = Boolean.FALSE;
    public volatile String h = "";
    public final AtomicInteger i = new AtomicInteger(0);
    public final ConcurrentHashMap j = new ConcurrentHashMap();

    public final l a(CallParticipant.ParticipantId participantId) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.j;
        Object lVar = concurrentHashMap.get(participantId);
        if (lVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(participantId, (lVar = new l()))) != null) {
            lVar = objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(lVar, "getOrPut(...)");
        return (l) lVar;
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onDispatchBgColor(CallParticipant.ParticipantId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        a(id).b.incrementAndGet();
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onDispatchLandmarks(CallParticipant.ParticipantId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        a(id).c.incrementAndGet();
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onLandmarksSenderCreated() {
        this.a.set(0);
        this.b.set(0);
        this.c.set(0);
        this.d.set(0);
    }

    public void onMlLandmarks() {
        this.i.incrementAndGet();
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onMlParams(Boolean bool, String configFilePath) {
        Intrinsics.checkNotNullParameter(configFilePath, "configFilePath");
        this.g = bool;
        this.h = configFilePath;
        this.i.set(0);
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onReceiverBytesReceived(int i) {
        this.e.addAndGet(i);
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onReceiverCreated() {
        this.e.set(0);
        this.f.set(0);
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onReceiverPackageReceived() {
        this.f.incrementAndGet();
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onRenderResolutionChanged(CallParticipant.ParticipantId id, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        l lVarA = a(id);
        Size size = new Size(i, i2);
        Intrinsics.checkNotNullParameter(size, "<set-?>");
        lVarA.e = size;
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onSenderBytesSend(int i) {
        this.a.addAndGet(i);
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onSenderPackageDropped() {
        this.c.incrementAndGet();
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onSenderPackageQueued() {
        this.d.incrementAndGet();
    }

    @Override // ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle
    public void onSenderPackageSent() {
        this.b.incrementAndGet();
    }
}
