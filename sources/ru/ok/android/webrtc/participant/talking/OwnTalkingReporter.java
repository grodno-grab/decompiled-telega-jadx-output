package ru.ok.android.webrtc.participant.talking;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okcalls.k2;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class OwnTalkingReporter {
    public final RTCLog a;
    public final Function0 b;
    public final PublishSubject c;
    public final Disposable d;
    public Listener e;
    public boolean f;

    public interface Listener {
        void onTalking(boolean z);
    }

    public OwnTalkingReporter(RTCLog logger, Function0 isTalkingReportAllowed) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(isTalkingReportAllowed, "isTalkingReportAllowed");
        this.a = logger;
        this.b = isTalkingReportAllowed;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
        Disposable disposableForEach = publishSubjectCreate.debounce(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).forEach(new k2(this));
        Intrinsics.checkNotNullExpressionValue(disposableForEach, "forEach(...)");
        this.d = disposableForEach;
    }

    public static final void access$onVoiceStopped(OwnTalkingReporter ownTalkingReporter) {
        if (ownTalkingReporter.f) {
            ownTalkingReporter.a.log("OwnTalkingReporter", "on voice stop detected and reported");
            Listener listener = ownTalkingReporter.e;
            if (listener != null) {
                listener.onTalking(false);
            }
            ownTalkingReporter.f = false;
        }
    }

    public final void onVoiceDetected() {
        if (((Boolean) this.b.invoke()).booleanValue()) {
            if (!this.f) {
                this.a.log("OwnTalkingReporter", "on voice start detected and reported");
                Listener listener = this.e;
                if (listener != null) {
                    listener.onTalking(true);
                }
                this.f = true;
            }
            this.c.onNext(Unit.INSTANCE);
        }
    }

    public final void release() {
        this.d.dispose();
    }

    public final void setListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }
}
